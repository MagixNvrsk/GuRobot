# Acoustic codec reverse-engineering — findings pass 2

Branch: `android-modernization`

## Confirmed from ARMv7 Thumb listing

1. **Checksum primitive.** `checkSum8` sums each input byte and returns the result modulo 256 (`sum(bytes) & 0xFF`). This is an additive 8-bit checksum, not CRC-8. The call-site coverage/range and serialized position are not yet established.
2. **Chunk stride.** `encodessid1` advances its destination pointer by `0x1E` (30) bytes per iteration. `encodessid` also calculates destination offsets as `index * 0x1E`. This is a confirmed in-memory record stride only; it is not evidence of a 30-byte over-the-air frame.
3. **Input handling.** Both string encoding functions call length/conversion helpers, allocate temporary per-record buffers, and have a conditional trailing-record path. The exact textual input grammar and relationship to SSID/password are not fully resolved from these functions alone.
4. **Encoder state.** `encoder_create` allocates a 0x4C-byte state object and branches on a mode field at configuration offset +8. Mode values 0, 1, and 2 have different initialization paths. The complete config structure has not yet been mapped.
5. **PCM draining.** `encoder_to_pcm` drains encoded output in repeated chunks into the caller's PCM buffer and updates the output-length pointer. This confirms streaming output behavior but does not establish acoustic symbol timing.
6. **Tone alphabet.** The earlier analysis of `encoder_getpcm` shows extraction of a 4-bit symbol and lookup in a 16-entry frequency table. The ELF data contains 48 frequency values in three groups of 16. The exact selection rules across all modes remain under investigation.

## Safe conclusions

- The library is a configurable audio modem pipeline with a 16-entry tone alphabet in the observed path.
- WAV output is mono, 16-bit PCM at 32 kHz.
- An additive 8-bit checksum primitive exists.
- Per-record buffer stride is 30 bytes.

## Not established

- Credential serialization, field order, delimiters, escaping, or encryption.
- Whether the 30-byte record is a protocol frame.
- Reed–Solomon parameters, message/parity sizes, and where RS coding is applied.
- Preamble/synchronization layout, symbol duration, tone transition rules, and complete frequency-mode mapping.
- Receiver-side validation and physical robot compatibility.

## Next analysis

1. Trace JNI argument preparation and all call sites of `encodessid`/`encodessid1`.
2. Recover the helper functions called for string length, base-10 conversion, buffer copy/formatting, and per-record transformation.
3. Map the encoder config offsets and the mode-specific frequency table selection.
4. Trace Reed–Solomon initialization parameters and the exact caller that applies `encode_rs_char`.
5. Recover symbol duration/sample count and framing from `encoder_getpcm` and the receiver-side routines.
6. Only after these steps, implement a portable reference encoder and test it against a physical device. Never log SSID/password or generated credential payloads.

## Product status

The modern Android app does not yet generate or play compatible acoustic provisioning audio. The findings here are static reverse-engineering evidence, not an end-to-end provisioning test.


## Call-chain reconstruction from JNI through WAV output (ARMv7)

The ARMv7 listing provides a much stronger end-to-end view of the native audio-generation path:

1. `Java_com_gurobot_AudioSound_initSound` obtains three Java strings and passes them to `init_sound`. From the JNI argument positions and the JavaScript/native bridge contract, these are SSID, password, and output-file path. The native entry point also logs a formatted message containing the SSID and password. This is a confirmed privacy flaw in the original library; the modern app must never copy that logging behavior.
2. `init_sound` copies the SSID and password into native buffers, calls `encodessid(ssid, password, output_buffer)`, and uses the returned record count. It then calls `encoder_to_pcm` once for each record, advancing the input pointer by exactly 30 bytes per record. The resulting PCM chunks and their individual lengths are stored in arrays.
3. `combine_pcm` concatenates the non-null PCM chunks (up to ten slots in this implementation) and returns the combined byte length.
4. `pcmToWav` wraps the combined PCM in a RIFF/WAVE PCM file and writes it to the supplied path.

### Credential-string chunking details

The ARMv7 `encodessid` and `encodessid1` functions:

- call `strlen` on the first input string and pass the first string, its length, and the second input string as arguments to a formatting operation;
- calculate the number of records using a divisor of 10, including a possible final partial record;
- copy/process exactly 10 bytes for each full record (the listing copies 8 bytes and then 2 bytes);
- calculate a one-byte one's-complement of the sum of the generated per-record text bytes (the loop excludes the terminating NUL) and pass it to another formatting operation;
- write each resulting record at a 30-byte destination stride. The final partial record has a separate path.

This confirms **10-byte text chunks inside a 30-byte output-record stride**, but not the exact serialized text: the format-string literals are referenced through PC-relative data and are not reliably decoded in the current listing. It is not yet safe to claim the exact prefix, index representation, checksum textual representation, or wire framing.

The exported `checkSum8` function is a separate primitive that returns the ordinary sum of the requested bytes modulo 256. The per-record path visible in `encodessid`/`encodessid1` performs a one's-complement of its own accumulated sum; do not conflate these two operations.

### Encoder configuration and Reed–Solomon setup

The wrapper `encoder_to_pcm` creates an encoder with this six-word configuration on the observed path:

- first parameter: 128;
- sample rate: 32000 Hz;
- mode: 1;
- next parameter: 13;
- two remaining words: zero.

The encoder constructor selects a mode-specific path for the 32000-Hz sample rate. The generic optional Reed–Solomon setup uses `symsize=8`, `gfpoly=0x11D`, `fcr=1`, and `prim=1`; its remaining roots/padding arguments are state-derived. However, the actual wrapper passes `[128,32000,1,13,0,0]`, so the RS-enable field is zero and this setup is skipped in the observed provisioning invocation.

### WAV output

The native WAV writer sets PCM format 1, mono channel count 1, 32000 samples/second, 64000 bytes/second, block alignment 2, and 16 bits/sample. The header is written with the concatenated PCM payload. This independently confirms the mono 32-kHz signed 16-bit PCM format used by the acoustic encoder.

### Security implication

The original native entry point prints SSID and password values to Android logging. Modern diagnostics must redact these values and must never persist credentials or generated credential records to the Downloads log file. Only non-sensitive state, timings, error codes, record counts, and output-file metadata may be logged.


## Symbol extraction, frequency-bank selection and tone duration

A focused trace of `encoder_getpcm` resolves the next layer of the modem:

- The encoded byte stream is consumed as 4-bit symbols. The state starts with the bit offset at zero, and the first symbol is obtained from the low nibble of the current byte; the bit offset advances by four, combining the next byte when a nibble crosses a byte boundary.
- The symbol is masked with `0x0F`, then used as an index into a 16-entry frequency bank. The bank base is selected by the encoder mode: `freq_point + mode * 16` entries. Thus the 48-entry table is three selectable 16-tone banks, not one 48-symbol alphabet.
- The observed wrapper sets mode 1, so it selects the **second bank** (the 16 values previously recorded from 8662 to 11500 Hz).
- For the 32000-Hz configuration, the constructor sets the PCM output block size to 4096 bytes. `encoder_getoutsize` returns this byte count; `encoder_getpcm` passes half that value (2048) to the sample generator, which writes 2048 signed 16-bit samples. One generated tone block is therefore 2048 / 32000 = **0.064 seconds (64 ms)**, or 4096 bytes.
- `encoder_getpcm` invokes `encode_rs_char` only when the optional RS state is enabled. That condition is false for the observed provisioning configuration; its 4-bit symbols are taken from the buffered credential-record bytes without RS coding.

This establishes a concrete per-symbol timing and the active frequency bank for the wrapper's 32-kHz/mode-1 path. It does not yet establish the exact initial sync framing, the complete RS roots/padding values, whether a special end marker is emitted, or the full waveform phase/reset behavior.


## Correction: Reed–Solomon is present but disabled in the observed wrapper configuration

The constructor's call to `init_rs_char` is conditional. In `encoder_create`, the state field at offset `+0x18` (copied from configuration word 4, byte offset 16) is checked before the RS setup path. The observed `encoder_to_pcm` wrapper initializes its six-word config as `[128, 32000, 1, 13, 0, 0]`; therefore that field is zero, the RS setup branch is skipped, and `encoder_getpcm` also skips its conditional `encode_rs_char` call. Consequently **the actual SSID/password-to-WAV path traced here does not apply Reed–Solomon coding**. The library contains a generic RS implementation and a conditional RS path for other configurations, but it is not active in this observed provisioning mode. The earlier section describing the RS initializer arguments applies only to that optional path, not to the observed provisioning invocation.


## Format strings recovered from read-only data — credential record layout

The updated native-analysis workflow now dumps the read-only data section and reports string file offsets. This exposed the four format strings used by the ARM credential packer:

- %02lx%s%s
- %01x%01x%s
- %01x%s
- %s%02hhx

Matching these formats to the argument registers/stack slots at the sprintf call sites reconstructs the active encodessid layout:

1. Build one source text string as %02lx%s%s: the first argument is the SSID byte length formatted as at least two lowercase hexadecimal digits, followed by the SSID and then the password.
2. Add a two-character header with %01x%01x%s: constant nibble 1 (protocol meaning unknown), then the final-chunk index/count-minus-one nibble, then the source text. The string is split into 10-byte blocks; the code computes the block count from the source length plus these two header characters.
3. For each block, form %01x%s: one hexadecimal block index followed by up to 10 bytes from the header+credential text.
4. Calculate the one's-complement of the sum of those record-text bytes (excluding the C NUL terminator), then append it using %s%02hhx. Thus a full block becomes a 13-byte record: 1 ASCII hex index + 10 raw credential-text bytes (JNI Modified UTF-8 where applicable) + 2 ASCII hex checksum digits. The final partial record is shorter. Each record is placed in a 30-byte output slot; the 30-byte stride is allocation/index spacing, not the record's transmitted string length.

The native init_sound path calls encodessid, so this is the relevant serializer for the observed WAV-generation flow. encodessid1 contains the same four-format pattern as an alternate entry point.

This reconstructs the byte-level record layout from format strings and call-site arguments. It still does not prove how the robot receiver interprets the type/count nibbles, checksum failures, timing gaps, or end-of-message behavior. A software encoder can now be implemented against this inferred format, but it must be validated against a physical robot before being treated as compatible.


The four format strings occur contiguously in both recovered ARM read-only data sections: at file offset 0x6830 in armeabi and 0x56c0 in armeabi-v7a. The updated analysis workflow records these offsets and the section bytes in SOUND_LIBRARY_DISASSEMBLY.md.


## Initial fixed-tone sequence before credential symbols

The state-machine branch at the start of ARMv7 encoder_getpcm is separate from the nibble-to-frequency path. While the encoder state flag is zero, it selects freq_point[mode] directly and emits a complete PCM tone block. The constructor initializes the repeat counter to zero and the repeat limit to one; the getpcm comparison is against repeat_limit * 2, so this initial block is emitted twice before the state switches to normal 4-bit symbol processing.

For the observed mode 1, the selected entry is freq_point[1] = 2213 Hz (the second entry of the first frequency bank). At 64 ms per block, this is a **two-tone fixed-frequency lead-in of approximately 128 ms**, followed by the data symbols drawn from the mode-1 bank (8662–11500 Hz). This is consistent with a synchronization/preamble function, but the receiver-side meaning is not proven. The exported sync_word object (0x0F0F) is present in the library; this trace does not yet prove that the two lead-in tones encode that word.


## PCM synthesis call contract — ARM/Thumb call-site trace

A further pass over the ARM `armeabi` implementation narrows down the PCM generator interface, without claiming to have recovered its internal waveform formula.

At the two call sites in `encoder_getpcm`:

- `r0` is the destination PCM buffer (the caller's output pointer).
- `r1` is the selected tone frequency. In the preamble branch this is loaded directly from `freq_point[mode]`; in the data branch it is loaded from `freq_point[mode * 16 + symbol]`.
- `r2` is the number of samples for this block. It is derived from the configured output byte count divided by two, because the output is signed 16-bit PCM. For the observed 4096-byte block this is 2048 samples.
- `r3` is the configured sample rate, loaded from the encoder state field at offset `+0x0c`; the wrapper config sets it to 32000 Hz.

The call target at ARM address `0x36dc` is not exported as a separate symbol and the generated report labels it as an offset inside `encoder_getpcm`. The available disassembly shows a substantial fixed-point/integer implementation, but the current report does not provide a reliable, complete instruction-level reconstruction of that routine. In particular, it is not yet safe to assert whether it uses a lookup table, a phase accumulator, a polynomial approximation, or another oscillator formulation, nor to state its phase initialization, amplitude envelope, or block-boundary continuity.

Consequently the defensible output of this pass is the **four-argument synthesis contract and its exact observed values**, not a substitute waveform implementation. A candidate TypeScript/Java/Kotlin oscillator must not be connected to provisioning until it is compared sample-for-sample against PCM emitted by the original native library for known frequencies and sample-rate settings. Such a comparison also needs to check whether phase is continuous across calls and whether clipping/saturation occurs.

### Evidence boundary

- The ARM call-site register setup at `0x363a–0x3652` (fixed-tone branch) and `0x3682–0x36a2` (symbol branch) supports the argument mapping above.
- The 32-kHz wrapper configuration and 4096-byte output block are established in the earlier sections of this report.
- The optional Reed–Solomon branch is separate and disabled for the observed wrapper configuration; its large helper path must not be mistaken for normal tone generation.
- The native routine's exact sample formula remains **unresolved**. No frequency-only sine approximation is being represented as bit-compatible.


## ARMv7 PCM oscillator — fixed-point sine path partially recovered

The `armeabi-v7a` build preserves a much clearer local-code sequence after the exported `encoder_getpcm` symbol. The synthesis routine begins at `0x3660`; a local helper at `0x3706` performs angle reduction/quadrant handling and a fixed-point polynomial calculation, then clamps its result to signed 16-bit limits. This is strong evidence that the observed path uses a software fixed-point sine approximation rather than a table lookup or floating-point `sin()` call.

The outer sample loop provides these observations:

- A phase accumulator starts at zero and is advanced by the selected frequency once per output sample.
- The accumulated phase is scaled by the reciprocal of the sample rate before being passed to the sine helper. This is consistent with the standard discrete-time phase relation \(2\pi f n/F_s\).
- The helper's angle-reduction constant is `0x00032440` (205888), numerically matching \(2\pi \times 32768\) to fixed-point rounding. The quarter-turn constant `0x0000c910` (51472) matches \((\pi/2) \times 32768\).
- A second angle is derived from the sample index and block length, passed through the same helper, and combined with the tone result before the final signed-16-bit sample is stored.
- The final path uses integer multiply/rounding and saturates to the signed 16-bit range.

The final multiply can now be reconstructed from the ARMv7 instructions at `0x36c0–0x36f0`. The two trigonometric terms have distinct roles:

- The tone term is the fixed-point sine of the phase accumulator. The accumulator is initialized to zero at routine entry and advanced by the selected frequency once per sample. Its angle is scaled by `0x32440 / sampleRate`, so the phase restarts for each call to the synthesis routine.
- The block-position term is `sin(0xc910 - positionAngle)`, where `positionAngle` is derived from the current sample index over the block span. Since `0xc910` is the Q15 quarter-turn constant, this is a cosine-shaped window over the block.

The instructions at `0x36d0–0x36f0` implement the following Q15 structure (the exact integer rounding order matters):

```text
positionAngle = angle_from_sample_position(n, sampleCount - 1)
windowQ15     = sinQ15(0xc910 - positionAngle)
toneQ15       = sinQ15(phaseAccumulator * 0x32440 / sampleRate)

windowScaleQ15 = 0x451f - roundQ15(windowQ15 * 0x3ae1)
sampleQ15      = roundQ15(toneQ15 * windowScaleQ15)
output[n]      = signed_16_bit(sampleQ15)
phaseAccumulator += frequency
```

Here `roundQ15(x)` follows the native multiply-accumulate sequence: add `0x4000`, then take the signed 64-bit product shifted right by 15. The native code uses `SMLAL` and explicit high/low-word reconstruction; a port must preserve its overflow and signed-shift behavior rather than substituting floating-point arithmetic.

The constants show the intended window shape. `0x451f` is about 0.5405 in Q15 and `0x3ae1` is about 0.4600. Thus the multiplier is approximately `0.5405 - 0.4600*cos(2πn/(N-1))`: it is around 0.0805 at the block edges and reaches approximately 1.0 at the centre. This is a raised-cosine-like amplitude window with a non-zero edge floor, not a simple fade to zero.

The polynomial portion of the helper at `0x3706` is now identifiable from its fixed-point multiply-accumulate constants. After reducing the angle to the interval around zero, it evaluates the odd fifth-order approximation:

```text
sinQ15(x) ≈ x
          - roundQ15(x^3 * 5460)
          + roundQ15(x^5 * 273)
```

The constants are `-0x1554` (−5460) and `0x0111` (273), which approximate the Taylor coefficients `−1/6` and `1/120` in Q15. The instruction sequence builds the cubic and fifth-power terms with 64-bit integer multiplies, adds the Q15 rounding bias `0x4000`, applies the sign selected by quadrant folding, and clamps to the signed 16-bit range. This explains the fixed-point sine path without relying on a floating-point `sin()` implementation.

The angle-reduction path uses a reciprocal-based quotient estimate, subtracts whole turns using `0x32440`, folds the result into the central half-turn, then reflects angles outside ±π/2 and tracks the sign separately. The exact quotient and intermediate rounding should be transcribed instruction-for-instruction in a port; the polynomial coefficients alone are not sufficient for bit identity.

The outer envelope equation is now understood, and the sine approximation's polynomial has been identified. **The complete PCM generator is not yet bit-compatible**: the angle-scaling and outer Q15 window/multiply stages now have isolated TypeScript reference implementations, but the sine/quadrant helper still needs an instruction-faithful port and all stages need sample-for-sample validation against PCM emitted by the original native library.

### Compatibility implications

Do not connect this analysis to the provisioning UI or transmit credentials yet. The next safe step is a standalone fixed-point reference implementation plus deterministic tests for known sample rates, frequencies and block lengths. A native-generated reference WAV/PCM fixture is still required to prove exact compatibility, including phase reset between consecutive tone blocks and the final signed-16-bit saturation.


### ARMv7 signed 64-bit angle scaling — helper `0x39DC`

The focused ARM-state disassembly generated by analysis workflow #9 resolves the previously open angle-scaling helper. The Thumb PCM loop calls `0x39DC` through `BLX`; the target is ARM state. The wrapper:

- accepts a signed 64-bit numerator in `r0:r1` and signed 64-bit divisor in `r2:r3`;
- checks the divisor for zero and routes that case to the ARM EABI divide-by-zero handler (`raise(8)`);
- delegates the quotient calculation to the internal 64-bit division routine at `0x4FC4`;
- returns the signed 64-bit quotient in `r0:r1` (the internal worker also computes/stores the remainder).

The two call sites in the synthesis loop now identify the exact operands:

- `0x3692–0x369E`: numerator is signed `sampleIndex * 0x32440`; divisor is `sampleCount - 1`. Thus `positionAngle = truncTowardZero(sampleIndex * 205888 / (sampleCount - 1))`.
- `0x36A4–0x36B4`: numerator is signed `phaseAccumulator * 0x32440`; divisor is the configured sample rate. Thus `toneAngle = truncTowardZero(phaseAccumulator * 205888 / sampleRate)`.

The 64-bit products are formed with `UMULL` plus `MLA` sign correction before the division call. `sampleIndex` is the loop counter; `phaseAccumulator` starts at zero and is incremented by the selected frequency once per sample. For the observed configuration, the divisor in the second expression is 32000 and the block contains 2048 samples.

This resolves the integer angle-scaling operation at the call sites, including the signed 64-bit division semantics. The angle arithmetic and outer Q15 window/multiply stages now have isolated TypeScript reference code with unit tests. The sine helper, its exact reciprocal-based range reduction, and the complete assembled PCM output still require an instruction-faithful port and comparison with a PCM fixture emitted by the original native library. Do not enable credential transmission or acoustic provisioning based on static disassembly alone.

### Executable Q15 outer PCM stages

The outer sample-combination stages from `0x36D0–0x36F0` are now represented in `modern/src/services/acousticPcmMath.ts`:

- `multiplyQ15Rounded(a,b)` mirrors the native `SMLAL` accumulator initialized with `0x4000`, followed by arithmetic shift right by 15. The implementation uses `Math.floor((a*b + 0x4000) / 32768)` so negative intermediate values follow arithmetic-shift rounding rather than truncation toward zero.
- `calculateAcousticWindowScaleQ15(cosineQ15)` computes `0x451F - roundQ15(cosineQ15 * 0x3AE1)`.
- `applyAcousticWindowQ15(toneQ15, windowScaleQ15)` applies the final Q15 multiply with the same rounding bias.
- `saturateAcousticPcm16(sample)` clamps to `[-32768,32767]` before PCM storage.

Deterministic tests cover positive and negative multiply rounding, the edge/centre window coefficients, final multiply, saturation, and invalid input domains. The code remains isolated from UI, audio I/O, and provisioning. These tests validate the reconstructed arithmetic stage, not end-to-end waveform compatibility.

CI was also updated so changes under `modern/__tests__/**` and `modern/tsconfig.json` trigger the Android build/test workflow; previously the path filter omitted test-only changes.

### Sine helper range reduction — instruction-level control flow

Further reading of the Thumb helper at `0x3706` clarifies the branch thresholds after the initial whole-turn reduction:

1. Estimate the whole-turn quotient from the signed input using the reciprocal constant `0xA2F96525`; the helper then corrects the quotient sign toward truncation semantics, subtracts `quotient * 0x32440`, and normalizes a negative remainder by adding `0x32440`.
2. For a normalized remainder above `0x19220` (102944, the Q15 π constant), subtract `0x32440` to obtain the signed half-turn interval.
3. If the result is at least `0xC911` (51473), subtract `0x19220` (π) and set the output sign flag.
4. Otherwise, if the result is below `0xFFFF36F0` (−51472), add `0x19220` (π) and set the output sign flag.
5. The polynomial stage therefore receives an angle folded into the central interval around zero; the sign flag is applied after the polynomial calculation.

The reciprocal multiply is not interchangeable with a generic floating-point modulo when bit identity matters: its exact signed high-word multiply and quotient correction must be retained. The polynomial constants remain `−0x1554` (−5460) and `0x0111` (273), with the native 64-bit multiply/round sequence still to be transcribed instruction-for-instruction.

### ARMv7 sine helper reciprocal reduction — executable reference

The helper at `0x3706` now has an isolated TypeScript range-reduction implementation in `modern/src/services/acousticSineRange.ts`. The initial `SMMLA` uses the signed constant whose bit pattern is `0xA2F96525`; its result is combined with the original signed input, then shifted by 17 with the ARM sign correction equivalent to division truncated toward zero. The resulting turn count is multiplied by `0x32440` and removed with 32-bit `MLS` semantics. The implementation uses BigInt for the signed high-word product and explicitly restores 32-bit wraparound for the remainder.

The subsequent native folds are represented literally: normalize a negative remainder by adding `0x32440`; fold values above `0x19220` by subtracting one period; then apply the asymmetric quadrant thresholds `>= 0xC911` and `< -0xC910`, adjusting by `0x19220` and returning a separate negate flag. Tests cover full-turn boundaries, both quadrant thresholds, signed turns, large signed-32-bit inputs, and invalid domains.

This closes the range-reduction/control-flow portion of the sine helper, not the polynomial itself. The 64-bit polynomial multiply/round sequence and sign application still need instruction-level transcription. No PCM generation or provisioning connection has been enabled; bit-exact compatibility still requires a native-generated PCM fixture.


### Disassembly audit: keep ABI address spaces separate

A follow-up audit of `SOUND_LIBRARY_DISASSEMBLY.md` confirmed that the report concatenates separate ELF disassemblies for `armeabi`, `armeabi-v7a`, `x86`, and `mips`. Addresses are meaningful only inside their own ABI image. In particular, the MIPS listing around `0x6594` must not be used as if it were the implementation of a call target at the same numeric address in the ARM image. The ARM listing around the referenced helper target is not currently presented with a clean function boundary, so the exact 64-bit helper semantics remain unverified.

The sine range-reduction TypeScript module is therefore an executable reconstruction hypothesis based on the ARM call-site arithmetic and constants, not yet a certified instruction-for-instruction port. Before extending the polynomial, regenerate focused disassembly for each ARM ELF separately, with Thumb mode and function boundaries checked against ELF symbols/relocations. Keep MIPS/x86 implementations as cross-checks only after matching the same logical routine by call graph and behavior, never by raw address.


### Focused ARMv5/ARMv7 ELF review — correction to helper attribution

Build #80 (commit `cdd6494eb033725b77e5c194fd6117a04ed3d695`) produced a focused disassembly from the actual `armeabi/libsound.so` ELF. The Thumb listing establishes that `0x3706` is **inside the sample-generation loop in `encoder_getpcm`**, not the start of the sine/range-reduction function. The loop calls a separate Thumb routine at `0x3790`; that routine calls through ARM interworking veneers in the same ELF. The veneers resolve to ARM helper bodies at `0x3A44`, `0x4A0C`, and `0x49B8` (the latter two are arithmetic helpers used by the 64-bit path).

The Thumb routine at `0x3790` loads the period constant `0x32440` and invokes the signed division helper at `0x3A44`. Its subsequent instructions normalize/fold the remainder and execute a multi-step fixed-point polynomial using 64-bit arithmetic helpers. Literal-pool values visible in this routine include `0x19220`, `0xC911`, `0xFFFF36F0`, `0xFFFF8000`, and `0x7FFF`. This is direct ARM-ELF evidence for the function boundary and the range/fold constants.

**Correction:** the previously documented reciprocal constant `0xA2F96525` and attribution of the range reducer to address `0x3706` are not confirmed by this focused ARM listing. The actual `0x3706` instructions are loop setup/call-site code; the range/fold routine begins at `0x3790`. Do not treat the current `acousticSineRange.ts` reciprocal implementation as a verified port. It remains isolated and must be reconciled with the newly identified routine before it is used. Also, the polynomial's exact multiply/round sequence is not yet certified; the arithmetic helper bodies need an ARM-mode/ABI-aware decode and then a native PCM fixture comparison.

The Thumb-mode window decodes the helper body coherently; the separate ARM-mode decode of the same addresses is intentionally not used to interpret Thumb instructions. The ARM veneers and target bodies are read from the same `armeabi` ELF, not from similarly numbered addresses in another ABI image.


### ARM arithmetic veneers resolved — 64-bit multiply and divide

The Build #80 ARM disassembly resolves the indirect veneer targets used by the Thumb synthesis code. The veneer at `0x6594` loads a PC-relative displacement and branches to `0x4A0C`; the veneer at `0x65A4` branches to `0x49B8`; and the veneer at `0x63F4` branches to `0x3A44`. These targets are all in the same `armeabi/libsound.so` image.

- `0x4A0C` is a low-64-bit unsigned 64×64 multiply helper. Its instructions decode as `UMULL r4,r5,r2,r0`, `MUL r2,r1,r2`, `MLA r1,r3,r0,r2`, then return low word `r0=r4` and high word `r1=r1+r5`. With input pairs `A=(r1:r0)`, `B=(r3:r2)`, it returns `(A*B) mod 2^64`.
- `0x49B8` is the signed 64-bit division entry. It checks a zero 64-bit divisor and signed overflow cases, then delegates the normal path to `0x4A28`, which is the long-division core. The veneer at `0x65A4` therefore exposes signed 64-bit division to the Thumb code.
- `0x3A44` is a signed 32-bit division wrapper: it checks divisor zero, saves the operands, calls the unsigned magnitude division routine at `0x3970`, then restores the signed quotient. The veneer at `0x63F4` exposes this helper to Thumb code.

This confirms the helper *semantics* at these call boundaries. It does not by itself prove the exact fixed-point polynomial result: each Thumb call's register-pair scaling, intermediate carry/rounding sequence, and final saturation still must be transcribed and tested. Keep the existing TypeScript modules isolated until that instruction-order port and native PCM fixture comparison are complete.


### Build #80 ARMv5/ARMv7 sine reducer — reciprocal hypothesis removed

A fresh instruction-by-instruction read of the actual `armeabi/libsound.so` Thumb listing at `0x3790` resolves the range-reduction algorithm and invalidates the earlier reciprocal-based TypeScript hypothesis.

The routine begins with the literal period `0x32440` and calls the signed 32-bit division veneer `0x63F4` (target `0x3A44`). The helper returns the quotient in `r0` and signed remainder in `r1`. The caller then performs the following operations:

1. `turns = truncTowardZero(inputAngle / 0x32440)`.
2. Compute the signed remainder from the division result; if it is negative, add `0x32440` to normalize it into the non-negative period.
3. If the normalized remainder is greater than `0x19220`, subtract `0x32440` to obtain the signed half-turn interval.
4. If the resulting angle is at least `0xC911`, subtract `0x19220` and set the negate flag.
5. Otherwise, if the angle is below `-0xC910`, add `0x19220` and set the negate flag.

This is ordinary signed division and remainder normalization, not reciprocal multiplication, `SMMLA`, or quotient estimation. The constants and branch thresholds agree with the prior observations, but the algorithm that produces the turn count is now directly confirmed.

The isolated TypeScript module `modern/src/services/acousticSineRange.ts` was corrected to mirror this control flow. The unsupported reciprocal constant and address attribution to `0x3706` were removed. Tests now include both signed 32-bit extremes and the asymmetric quadrant thresholds. These tests validate the recovered range-reduction stage only; they do not establish polynomial or PCM bit identity.

**Important boundary:** the helper at `0x3790` calls the low-64-bit multiply helper repeatedly. Its operand construction, carry propagation, polynomial evaluation, and final sign/saturation path still need a separate exact transcription. No acoustic provisioning is enabled.


### Polynomial body at 0x3790 — coefficient and output-path recovery

The complete Thumb listing in the Build #80 disassembly artifact exposes the polynomial constants in the literal pool:

- `0x00000111` = 273, used as the positive Q15 coefficient (approximately `+1/120`).
- `0xFFFFEAAC` = -5460, used as the negative Q15 coefficient (approximately `-1/6`).
- `0x00004000` is added before the two coefficient multiplies are shifted right by 15, establishing a round-to-nearest-style Q15 coefficient multiply at those stages.
- `0xFFFF8000` and `0x00007FFF` are the final signed-16-bit saturation bounds.

The instruction/data flow is consistent with the fifth-order sine approximation in Q15:

`sin(x) ≈ x + x³ × (-5460 / 32768 + x² × (273 / 32768))`

which is the fixed-point form of `x - x³/6 + x⁵/120`. The angle is first reduced to the principal interval, then reflected around the ±π/2 thresholds with a separate sign flag. The polynomial result is conditionally negated and clamped to signed 16-bit range before return.

This identifies the mathematical polynomial and its two coefficients, but it does **not** yet certify bit-exact output. The implementation contains a chain of 64-bit low-word multiplies and explicit carry propagation; the carry-in at the first multiply and every intermediate truncation must be reproduced instruction-for-instruction. In particular, do not infer that every multiply uses the same rounding rule merely because the coefficient multiplies add `0x4000`.

### CI correction

Build #82 exposed one JavaScript-only edge case in the new range-reducer tests: negative division by a positive period produced `-0`, while the native integer quotient is simply zero. The reducer now canonicalizes a zero quotient to positive `0`. The failed run's other checks passed: localization (67 matching RU/EN top-level keys) and five of six test suites. A fresh CI run is required to validate this correction.



### Thumb polynomial: carry-flag trace across 64-bit multiply helper

A register/flag trace of the Thumb body at `0x37E4–0x3878` narrows the fixed-point arithmetic further. The ARM helper reached through veneer `0x6594` (target `0x4A0C`) performs the low-64-bit product using `UMULL`, `MUL`, `MLA`, and non-flag-setting `ADD`. None of those helper instructions updates CPSR condition flags. The veneer also uses non-flag-setting instructions. Therefore, a carry consumed by a caller-side `ADCS` can survive the helper call and originate in an earlier Thumb instruction.

Confirmed examples in this routine:

- At `0x37EC`, `LSLS r0,r1,#17` sets the carry flag from the bit shifted out of the signed angle. The intervening stores, register moves, veneer, and multiply helper do not overwrite that flag. The `ADCS r4,r5` at `0x37FE` consumes it when forming the high word of the first intermediate product.
- The next sign-extension operation `ASRS r3,r4,#31` at `0x3800` updates carry. The following helper call preserves it, and `ADCS r6,r5` at `0x3810` consumes that carry.
- The third product is reconstructed with `LSRS r2,r0,#15`, `LSLS r0,r1,#17`, `ORRS`, then `ADCS r0,r5` at `0x3826`. The carry consumed here comes from the immediately preceding left shift, not from the multiply helper.
- The coefficient stages similarly reconstruct shifted 64-bit results using explicit low/high words, `ADDS`/`ADCS`, and logical shifts. The positive coefficient literal is `0x111`; the negative coefficient is `0xFFFFEAAC`. The rounding/bit-discard behavior is consequently stage-specific and cannot safely be replaced by one generic `roundQ15` operation at every multiply.

This is a material constraint for a portable port: model the helper as a low-64-bit multiply **without changing carry**, then reproduce every caller instruction that sets or consumes carry in its original order. A high-level polynomial expression or a sequence of independently rounded Q15 multiplies is not bit-exact evidence. The mathematical approximation remains `x - x^3/6 + x^5/120`; exact output still requires a full instruction-level transcription and comparison with PCM emitted by the original library.




### Expanded carry map for the Thumb polynomial (Build #83 disassembly artifact)

The fresh Build #83 focused listing reproduces the same ARM ELF code and permits a more complete flag-lifetime audit. For this trace, the important architectural rule is that Thumb `MOVS`/register moves, loads/stores, `ORRS` without a shifted operand, and `BL` do not replace the carry flag; the ARM multiply helper and its veneer also do not set flags.

The carry-producing/consuming sequence in the polynomial body is:

| Address | Instruction | Carry significance |
|---|---|---|
| `0x37EC` | `LSLS r0,r1,#17` | Sets C from bit 15 of the original low word; this survives the call and feeds the first `ADCS`. |
| `0x37FE` | `ADCS r4,r5` | Consumes the carry from `0x37EC` while completing the high word of the first product. |
| `0x3800` | `ASRS r3,r4,#31` | Sets C from bit 30 of `r4`; survives the next helper call. |
| `0x3810` | `ADCS r6,r5` | Consumes the carry from `0x3800`. |
| `0x3812` | `ASRS r3,r6,#31` | Sets carry for the following 64-bit shift/reconstruction sequence. |
| `0x3820` | `LSRS r2,r0,#15` | Sets C from bit 14 of `r0`. |
| `0x3822` | `LSLS r0,r1,#17` | Replaces C with bit 15 of `r1`; this is the carry consumed next. |
| `0x3826` | `ADCS r0,r5` | Consumes carry from `0x3822` when forming the shifted low word. |
| `0x3828` | `ASRS r1,r0,#31` | Sets sign-extension carry for the next product. |
| `0x3836` | `ADDS r0,r0,r2` | Sets the carry consumed by `0x3838`. |
| `0x3838` | `ADCS r1,r5` | Completes the high-word addition after the rounding-bias addition. |
| `0x383A` | `LSLS r1,r1,#17` | Sets C, but the following `LSRS` replaces it. |
| `0x383C` | `LSRS r4,r0,#15` | Sets the carry retained through `ORRS`, moves, and the multiply helper. |
| `0x384C` | `ADDS r0,r0,r2` | Sets the carry consumed by `0x3850`. |
| `0x3850` | `ADCS r1,r5` | Completes the high-word rounding-bias addition. |
| `0x3852` | `LSLS r1,r1,#17` | Sets C, then the following `LSRS` replaces it. |
| `0x3854` | `LSRS r0,r0,#15` | Sets the carry retained through `ORRS`. |
| `0x385A` | `ADDS r0,r1` | Starts final integer assembly; subsequent `ADDS`/negation set their own flags. |

The trace distinguishes two kinds of rounding reconstruction. The coefficient multiplies explicitly add the Q15 bias `0x4000` to the low word and propagate its carry into the high word (the pairs around `0x3836–0x3838` and `0x384C–0x3850`), then reconstruct a signed arithmetic shift by 15 from the two result words. The earlier cubic/quadratic products use their own cross-word shifts and carry-in points; they are not equivalent to simply applying a standalone rounded Q15 multiply to each factor.

This table is a flag-flow map, not yet a full algebraic transcription of every register pair. It should be used as a checklist when writing an instruction-faithful emulator. The source artifact is the Build #83 uploaded file `GuRobot-ARM-acoustic-disassembly-build83.zip`; the relevant Thumb window is `armeabi-acoustic-helper-window.txt`. No native PCM golden fixture is included in this artifact, so bit-exactness remains unproven.

### Build #83 — consolidated correction and register-pair audit

This section is the current authority where earlier paragraphs in this report conflict with it.

**Superseded statements:** the earlier subsection titled “ARMv7 PCM oscillator — fixed-point sine path partially recovered” incorrectly attributes the helper to `0x3706` and describes reciprocal-based range reduction. The later Build #80/Build #83 corrections establish that `0x3706` is inside the sample loop and the sine helper begins at Thumb address `0x3790`. That helper uses signed 32-bit division through veneer `0x63F4` (target `0x3A44`), not the reciprocal constant `0xA2F96525`. Any historical mention of that reciprocal or of `0x3706` as the helper entry is retained only as an audit trail and must not be used as implementation guidance.

**Confirmed helper call contract.** The veneer `0x6594` reaches the ARM helper at `0x4A0C`. It returns the low 64 bits of the unsigned product of the two 64-bit register pairs: input A=`(r1:r0)`, input B=`(r3:r2)`, output `(r1:r0)=(A*B) mod 2^64`. Its `UMULL`, `MUL`, `MLA`, `MOV`, and `ADD` instructions do not update CPSR flags. Consequently, caller carry survives both the veneer and helper call.

**Register-pair reconstruction checkpoints.** The following are instruction-level facts from `0x37E4–0x3878`; they are not yet a complete algebraic polynomial transcription:

- `0x37E4–0x37EC` constructs a two-word shifted representation from the signed input angle. The carry set by `LSLS r0,r1,#17` at `0x37EC` survives the first multiply call and is consumed by `ADCS r4,r5` at `0x37FE`.
- `0x3800` derives a sign word from the intermediate high word and sets carry; that carry survives the next multiply and is consumed at `0x3810`.
- `0x3816–0x3828` forms another low/high product and reconstructs a signed shift by 15. The carry consumed at `0x3826` is set by `LSLS r0,r1,#17` at `0x3822`, not by the multiply helper.
- `0x382A–0x383E` multiplies the reconstructed intermediate by the positive literal `0x111`, adds `0x4000` to the 64-bit result, propagates carry into the high word, and reconstructs an arithmetic right shift by 15.
- `0x3840–0x3856` multiplies the other intermediate by signed coefficient `0xFFFFEAAC`, then performs the same explicit 64-bit bias addition and shift reconstruction.
- `0x3858–0x3876` combines the original angle and both coefficient terms, conditionally negates, and clamps to `[-32768,32767]`.

The coefficient-stage bias additions are directly visible at `0x3836–0x3838` and `0x384C–0x3850`. The earlier intermediate products use separate carry/shift reconstruction sequences. Therefore a port that applies a generic rounded Q15 multiply at every stage is not justified by this listing.

**What remains unresolved.** Although the helper boundary, coefficients, carry lifetimes, and output clamp are established, the complete algebraic meaning of each intermediate pair has not yet been independently verified by an instruction-level emulator. More importantly, the repository does not contain a golden PCM fixture produced by the original `libsound.so`. Do not describe the current TypeScript angle reducer or Q15 utility functions as a bit-exact sine/PCM implementation. Keep the provisioning path disconnected until an emulator reproduces the complete instruction sequence and its output is compared sample-for-sample against native PCM from the original library.

### Cross-ABI cross-check — x86 encoder_getpcm contains a different angle-reduction implementation

A review of the separately labelled `## ABI: x86` section in `recovered/reports/SOUND_LIBRARY_DISASSEMBLY.md` finds the reciprocal constant `0xA2F96525` inside x86 `encoder_getpcm` (for example at `0x4FF3` and `0x5088`). This does **not** contradict the ARM correction: the ARMv5/ARMv7 Thumb helper at `0x3790` calls signed division through `0x63F4 -> 0x3A44`, while the x86 implementation uses a reciprocal multiply and quotient correction inline. The reciprocal is therefore a real cross-ABI implementation detail, but it must not be attributed to the ARM helper or copied into `acousticSineRange.ts`.

The x86 sample loop provides an independent structural cross-check of the polynomial and envelope:

- The angle is folded around the same constants `0x32440`, `0x19220`, `0xC911`, and `0xFFFF36F0`.
- The polynomial uses the same signed coefficient `0xFFFFEAAC` and positive coefficient `0x111`, with explicit `0x4000` bias additions and 64-bit `IMUL`/`MUL`/`SHLD` reconstruction.
- The final sign selection and signed-16-bit clamp use the same bounds `0xFFFF8000` and `0x7FFF`.
- The x86 loop then multiplies by `0x3AE1`, subtracts from `0x451F`, and applies the resulting envelope to the tone sample before storing a 16-bit output.

This is useful independent evidence that the recovered coefficients, fold constants, saturation, and raised-cosine-like envelope are not artifacts of the ARM disassembler. It also shows why the quotient implementation must be kept ABI-specific: x86's reciprocal sequence and ARM's signed-division sequence may be mathematically equivalent while having different edge rounding for some inputs. No PCM fixture is available to settle sample-level equivalence, so the x86 listing is a cross-check, not a golden output.
