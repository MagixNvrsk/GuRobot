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
