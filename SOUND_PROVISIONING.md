# GuRobot acoustic Wi-Fi provisioning

## Evidence recovered from the original APK

The original application exposes `YxgTools.initSound(ssid, password, callback)`.
The recovered app map associates this native method with generating a WAV file
for the sound-binding flow. The application includes a `SoundBind` screen and
a native `AudioSound` class that loads `libsound.so`.

This is evidence that the original product supports an acoustic provisioning
path: the phone encodes Wi-Fi credentials into a sound signal and a compatible
device receives that signal through its microphone. The phone can therefore
provision a device before it joins the home Wi-Fi network, provided the exact
device model and firmware support this protocol and are in provisioning mode.

## Reconstructed onboarding sequence

1. Scan nearby Wi-Fi networks using the Android Wi-Fi scan bridge.
2. Let the user select an SSID and enter its password.
3. Reproduce the original credential-to-audio encoding algorithm.
4. Play the generated provisioning audio at a suitable volume.
5. Wait for the device to join the router.
6. Discover the device on the local network using UDP/12476.
7. Confirm its UUID and complete authenticated account binding through HTTPS.

## Current implementation status

- Wi-Fi scanning is implemented in `GuRobotWifiModule.kt` and exposed through
  `modern/src/services/wifiNetworks.ts`.
- The Device tab now has a Wi-Fi scan panel.
- The original `libsound.so` is available only for legacy ABIs in the APK
  extraction. It is not safe to assume it can be loaded by the modern
  multi-ABI application.
- The old Java wrapper `AudioSound.initSound(String, String, String)` only
  declares the JNI entry point; the actual codec/protocol is inside the native
  library. The new implementation does not yet generate or play provisioning
  audio.

## Reverse-engineering and validation requirements

1. Inspect the old library's exported JNI symbols and disassembly.
2. Trace the JS call sites to determine generated WAV path, callback contract,
   sample rate, duration, and playback sequence.
3. Determine whether the audio protocol includes product/model identifiers,
   checksums, retries, or encryption.
4. Reimplement the encoder in portable Kotlin/C++ or another maintainable
   component; do not copy opaque ABI-specific binaries into the modern app.
5. Test against a physical device in factory/provisioning mode and verify that
   incorrect passwords and interrupted playback fail safely.

Do not invent an acoustic packet format. A generated WAV file that merely
contains audible tones is not equivalent to a compatible provisioning signal.


## Native library symbol analysis

The ELF dynamic symbol table is not fully stripped. The JNI entry point
`Java_com_gurobot_AudioSound_initSound` is present, along with internal
symbols that expose a useful processing pipeline:

- `encodessid` and `encodessid1` — SSID/password encoding stages;
- `encoder_create`, `encoder_setinput`, `encoder_getpcm`,
  `encoder_getoutsize`, `encoder_to_pcm`, `encoder_destroy`;
- `pcmToWav`, `combine_pcm`, `amplifyPCMData`;
- `checkSum8`;
- `init_rs_char`, `encode_rs_char`, `decode_rs_char` — Reed–Solomon
  error-correction routines;
- `kiss_fft_alloc`, `kiss_fft_stride`, `kiss_fft` — FFT implementation;
- configuration symbols `sync_word`, `freq_point`, `freq_lag`,
  `freq_delta`, `freq_cutoff`, and `filter_type`.

This strongly suggests a frequency-based acoustic modem with framing,
checksumming and error correction. These names reveal the structure but not
the exact wire format, frequency table, timing, sample rate or bit ordering.
Those parameters still need disassembly and physical-device validation.

The JNI entry point was confirmed in the extracted `armeabi`,
`armeabi-v7a`, `x86` and `mips` variants. The APK does not include
`arm64-v8a` or `x86_64` variants, so the old binaries cannot be the
multi-ABI implementation strategy for the modern app.


## WAV container parameters recovered from Thumb disassembly

The ARMv5/ARMv7 native code can now be disassembled in Thumb mode. The
`pcmToWav` function writes a standard RIFF/WAVE PCM header. The constants
written into the header establish:

- audio format: PCM (`1`);
- channels: mono (`1`);
- sample rate: 32,000 Hz (`0x7d00`);
- byte rate: 64,000 bytes/second;
- block alignment: 2 bytes;
- sample depth: 16 bits;
- header size: 44 bytes before PCM data.

These are confirmed WAV container properties, not the acoustic modem's
symbol frequencies or bit timing. The encoder configuration also contains
values `32000`, `128`, `1`, and `13`; their exact struct-field meanings
still require tracing the encoder's configuration layout.

The analysis script and reproducible GitHub workflow are:
- `tools/analyze_sound_library.sh`
- `.github/workflows/analyze-sound-library.yml`
- generated report: `recovered/reports/SOUND_LIBRARY_DISASSEMBLY.md`

The report is generated with LLVM's architecture-aware disassembler. ARM
libraries must be disassembled in Thumb mode; a default ARM-mode disassembly
produces misleading instructions and must not be used to infer protocol logic.


## Acoustic modem constants recovered from ELF data

The ARMv7 ELF data section contains the following initialized values:

- `sync_word = 3855 = 0x0F0F`;
- `freq_point` contains 48 values, arranged in three groups:

  - 2104, 2213, 2328, 2449, 2577, 2711, 2852, 3000, 3156, 3320, 3493, 3674, 3865, 4066, 4278, 4500
  - 8662, 8827, 8996, 9167, 9342, 9520, 9702, 9887, 10075, 10268, 10463, 10663, 10866, 11074, 11285, 11500
  - 12500, 12707, 12918, 13133, 13351, 13572, 13797, 14206, 14259, 14496, 14736, 14981, 15229, 15482, 15739, 16000

- `freq_delta = [109, 165, 207]`;
- `freq_lag = [1719, 7734, 11703]`;
- `freq_cutoff = [6000, 7000, 10000]`;
- `filter_type = [0, 1, 1]`.

The 48 `freq_point` values appear to be tone frequencies in Hz: they sit below
the 16 kHz Nyquist limit of the confirmed 32 kHz PCM stream and form three
separated bands. This is a strong working hypothesis, not yet a complete
modulation specification. The mapping from input bits/bytes to these tones,
symbol duration, framing, and the role of each filter parameter still need
to be traced through the encoder routines and checked against a device.


## Expanded encoder disassembly (analysis workflow run #4)

The expanded Thumb report now includes `init_sound`, `encodessid1`,
`encoder_create`, `encoder_setinput`, `encoder_getpcm`,
`encoder_getoutsize` and `encoder_reset`.

Additional conclusions from the ARMv7 control flow:

- `encoder_getpcm` extracts a 4-bit value (a nibble, masked with `0x0F`)
  from the input bitstream and uses it as an index into a 16-entry frequency
  table. The encoder therefore uses a **16-symbol tone alphabet** at this
  stage, rather than a simple two-frequency bit-at-a-time scheme.
- The table lookup selects a 64-byte group based on an encoder mode field,
  then indexes one of 16 32-bit frequency entries. This matches the three
  16-frequency groups recovered from `freq_point`.
- Both `str2pcm` and `encoder_to_pcm` construct an encoder configuration
  with values `[128, 32000, 1, 13, 0, 0]`. The field at offset +8 is passed
  through as the table-group/mode selector; its value is `1` in these paths.
  Therefore the second frequency group (8,662–11,500 Hz) is selected in
  those paths. The meanings of the other configuration fields still need
  confirmation from the full call graph.
- `init_sound` and `encodessid1` advance their output pointer in 30-byte
  increments while processing chunks. This is a confirmed internal chunk
  stride, but it is not yet enough to define the complete over-the-air frame
  format.
- The WAV path remains mono 16-bit PCM at 32 kHz. The 16-entry lookup and
  frequency-group selection are codec facts; they do not establish symbol
  duration, preamble layout, checksum placement, Reed–Solomon block sizes,
  or how the receiver synchronizes.

This supports describing the native codec as a 16-tone / 4-bit-symbol
frequency-based acoustic modem. Avoid claiming a fully recovered 16-FSK
wire protocol until symbol timing, tone transitions, frame layout and
receiver compatibility have been verified.

## Relationship to other onboarding paths

The acoustic path is only one of the original app's three setup/binding
options. The Wi-Fi selection screen routes either to the SoftAP path
(`WifiSettings`) or the acoustic path (`SoundBind`). A third path,
`VoiceCodeBind`, accepts a five-digit code spoken by the robot and binds
the device through the cloud; it does not transmit the home Wi-Fi password.
See `INITIAL_DEVICE_PROVISIONING.md`.


## Original SoundBind UI lifecycle — additional exact findings

The recovered `SoundBind` screen:

- starts a UDP listener on port `12476` when mounted;
- subscribes to native event `YxgReceiveUdpData`;
- generates the WAV only on the first play action by calling `YxgTools.initSound(ssid,password,callback)`;
- plays the generated file five times in a nested callback sequence, then releases the player;
- accepts a JSON payload containing a non-empty `uuid` only while its state indicates that provisioning audio is playing;
- releases audio and advances to the UUID/bind confirmation state when a valid UUID arrives;
- closes the UDP server and removes the event listener when the screen unmounts.

This means a random UDP packet containing a `uuid` field should not be considered sufficient evidence outside the active provisioning window. The modern app should additionally validate sender/network context and require explicit confirmation before binding.


## Additional low-level findings (Thumb disassembly review)

The next pass over the ARMv7 Thumb listing confirms a few details that can be stated more precisely:

- `checkSum8` is an additive checksum: it accumulates input bytes and returns the low 8 bits (`sum(bytes) & 0xFF`). It is not CRC-8. The listing alone does not establish which exact payload fields are covered or where the checksum is placed.
- `encodessid` and `encodessid1` both process data in records whose output pointer advances by `0x1E` (30) bytes. `encodessid1` advances the caller-provided output pointer by 30 bytes per record. This is a memory-layout/chunk-stride observation, not proof that 30 bytes are transmitted as one radio/acoustic frame.
- Both routines construct temporary per-record buffers, derive a count from a string-like input using a base-10 conversion helper, and conditionally process a trailing record. The exact text format and the meaning of the two input strings remain unresolved without tracing the helper routines and JNI argument construction.
- `encoder_create` allocates a 0x4C-byte state object and branches on the configuration mode at offset +8. Mode values 0, 1 and 2 have distinct initialization paths. This supports a configurable encoder, but the complete field map is not yet established.
- `encoder_to_pcm` repeatedly drains encoder output and writes PCM samples into the caller's buffer while updating the output-length pointer. This confirms it is a streaming conversion/drain routine; it does not by itself reveal the duration of one acoustic symbol.
- The previously observed 4-bit extraction and 16-entry tone lookup remain the strongest evidence for a 16-symbol alphabet. The 48 frequency constants are arranged as three 16-entry tables; the exact relationship between all modes and those tables still needs a complete call-site trace.

### What is still not proven

No byte-level credential packet, field order, Reed–Solomon parameters/block layout, preamble, symbol duration, or receiver-side acceptance rule is considered recovered yet. In particular, do not infer a 30-byte on-air packet from the 30-byte pointer stride, and do not implement a transmitter based only on the frequency table. A compatible encoder still requires resolving the helper functions/data tables and testing generated audio against a physical robot in provisioning mode.

The modern application therefore continues to treat acoustic provisioning as **research in progress**; it does not transmit the Wi-Fi password acoustically yet.
 

## Confirmed JNI-to-WAV pipeline (ARMv7)

The native bridge takes three Java strings: SSID, password, and output WAV path. `init_sound` calls `encodessid(ssid,password,...)`, processes the returned records with `encoder_to_pcm` at a 30-byte input stride, stores each PCM chunk, concatenates the chunks with `combine_pcm`, and writes a WAV file through `pcmToWav`. The string packer visibly divides its formatted credential text into 10-byte chunks, computes a one's-complement byte sum for each generated record, and stores each output record in a 30-byte slot. The exact format strings and complete record serialization remain unresolved.

The observed `encoder_to_pcm` configuration is `[128, 32000, 1, 13, 0, 0]`. The zero RS-enable word disables Reed–Solomon initialization and encoding in this path. The library's optional RS branch uses `symsize=8`, `gfpoly=0x11D`, `fcr=1`, and `prim=1`, but is not active here. WAV output is mono, 32000 Hz, 16-bit PCM (64000 bytes/s).

**Security warning:** the original JNI/native entry point logs SSID and password. The modern app must not do this. Its diagnostics must never store credentials, encoded credential records, or complete sensitive request payloads.

See [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md) for instruction-level evidence and remaining unknowns.


## Tone generation details (ARMv7, 32-kHz wrapper path)

The encoder consumes the buffered credential-record byte stream (without Reed–Solomon coding in this configuration) as 4-bit symbols, starting with the low nibble of the first byte and advancing four bits per symbol. Each nibble selects one of 16 frequencies in the bank indexed by encoder mode. The wrapper configures mode 1, which selects the second 16-frequency bank (8662–11500 Hz in the recovered table). At 32 kHz the output block is 4096 bytes = 2048 signed 16-bit samples, giving **64 ms per tone**.

This timing and bank selection are static-disassembly findings; the exact sync/end framing and physical receiver compatibility still need hardware validation. See [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


## Correction — Reed–Solomon is not active in the observed provisioning path

The library contains generic Reed–Solomon routines, but the observed `encoder_to_pcm` call passes configuration `[128,32000,1,13,0,0]`. The constructor's RS initialization is conditional on configuration word 4 (offset 16) being nonzero. It is zero here, so neither `init_rs_char` nor the conditional `encode_rs_char` path runs for this provisioning call. Do not add RS encoding to a compatible implementation of this particular mode unless physical evidence contradicts the static trace. The polynomial and other RS parameters documented above describe the optional library path, not the active path.


## Recovered credential record format

The ARMv7 read-only data dump reveals the packer's format strings. The observed serializer builds source text as:

- SSID length in lowercase hexadecimal, minimum width two;
- SSID text;
- password text.

It then prepends two one-digit hexadecimal fields: constant 1 and the final block index/count-minus-one. The resulting text is split into blocks of up to 10 bytes. Each output record contains a one-digit hexadecimal block index, the 10-byte block (or shorter final block), and a two-digit lowercase hexadecimal one's-complement checksum of the preceding record text. A full record is therefore 13 bytes (hex index + up to 10 raw Modified-UTF-8 credential bytes + two hex checksum digits), plus its NUL terminator. Records are stored at 30-byte offsets in the output buffer; 30 is not the serialized record length.

This record layout is inferred from exact .rodata format strings and the corresponding sprintf arguments. Receiver interpretation and end-of-message behavior still require physical-device validation. Full trace: [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


The encoder also emits a two-block fixed-frequency lead-in before the credential symbols. In mode 1 this uses freq_point[1] = 2213 Hz twice (about 128 ms total at 64 ms per block), then switches to the 16-tone mode-1 data bank. This likely serves synchronization, but the receiver-side meaning and any relationship to sync_word=0x0F0F remain unverified. Details: [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


## Original JavaScript SoundBind playback and state machine (recovered 2026-12-20)

The formatted original bundle at `recovered/javascript/index.android.bundle` contains the complete `SoundBind` screen logic (module containing `YxgTools.initSound`). This confirms the app-side sequence more precisely than the native JNI wrapper alone:

1. On mount, call `YxgUdpManager.createUDPServer(12476, callback)`.
2. Subscribe to `YxgReceiveUdpData`.
3. Initial UI state is `{ audioUrl: "", uuid: "", action: 0 }`.
4. The user taps Continue. `playSoundAudio()` obtains the selected SSID/password from navigation parameters and calls `YxgTools.initSound(ssid, password, callback)`.
5. If the callback returns an empty path, show the original make-audio failure toast. Otherwise store the returned WAV path and load it using the original React Native sound player.
6. Set playback volume to 1. Once loaded, call `continuePlay()`.
7. `continuePlay()` invokes `sound.play()` five times in sequence. The first completion sets `action: 1`; after the fifth playback the sound object is released.
8. While `action === 1`, a UDP event containing JSON with a `uuid` field is accepted. The app releases playback and changes state to `{uuid, action: 2}`.
9. The next UI action calls `bindDeviceByUuid(userInfo.user_id, uuid, callback)`. On success, the app updates the stored user UUID, emits the MQTT reset event, navigates to the top screen, and persists the UUID using `YxgTools.setDeviceUuid`.
10. On unmount, release sound playback, remove the UDP event listener and close the UDP server.

### Consequences for the reconstruction

- The acoustic screen must start UDP listening **before** the first playback.
- The sound is replayed five times, not merely once.
- UDP UUID acceptance is gated by the playback state (`action === 1`); packets arriving before playback or after leaving that state are ignored.
- Receiving a valid UUID stops/releases the sound and advances to an explicit bind step. Discovery itself does not bind the device.
- The bind action uses the currently authenticated `user_id` and the received UUID. Do not silently auto-bind on UDP receipt.
- Preserve the original user-facing failure cases: WAV generation failed, sound load/play failed, no UUID received, and bind failed.
- The original sound file is generated to the legacy external-storage path returned by `FileManager.getApkDownExternalStoragePath()`. The modern app should use app-private cache/storage and should not log the path if it could reveal user data.
- The original playback volume is set to 1.0; modern implementation should provide a clear volume warning and respect Android audio focus/output routing.

### Verified source locations

- `recovered/javascript/index.android.bundle`: SoundBind component, including `componentDidMount`, `addUUID`, `playSoundAudio`, `initSound`, `continuePlay`, `bindDevice`, and `componentWillUnmount`.
- `recovered/jadx/sources/com/gurobot/tool/YxgToolsModule.java`: JNI WAV generation wrapper.
- `recovered/jadx/sources/com/gurobot/AudioSound.java`: native `initSound(ssid, password, outputPath)` declaration.

These are original-APK facts. The exact acoustic PCM encoder still requires instruction-faithful reconstruction and physical validation before enabling transmission to the GU101 board.


## Modern Android playback bridge (2026-12-20)

The modernization branch now includes a native Android WAV playback bridge:

- GuRobotAudioModule.kt exposes playWav(path), stopPlayback() and isPlaying().
- acousticAudio.ts provides the TypeScript facade.
- The module validates that the file is readable and begins with a RIFF/WAVE header before playback.
- Playback completion resolves the promise; explicit stop resolves the active playback as stopped; replacement and lifecycle teardown reject the previous request.
- The bridge is registered in MainApplication.

This is playback infrastructure only. It does not generate credential audio, does not call the incomplete forensic TypeScript codec, and must not be used to play a guessed tone sequence. The production flow remains gated until a sample-exact encoder is compared against a WAV generated by the original libsound.so and then accepted by the physical GU101 robot.

Next codec milestone: create a controlled native golden-WAV fixture from the original ARMv7 library using known non-secret test SSID/password values, extract PCM, and compare the modern encoder sample-for-sample. Never commit real Wi-Fi credentials or generated audio containing them.


## Modern WAV playback bridge and verified build (2026-12-20)

The `android-modernization` branch now has a native Android playback module
(`GuRobotAudioModule.kt`) and TypeScript facade
(`modern/src/services/acousticAudio.ts`). Before playback, the native module
parses RIFF chunks and checks the exact recovered WAV properties: PCM format
1, mono, 32,000 Hz, 64,000 bytes/second, 2-byte block alignment, and 16-bit
samples. It also checks RIFF chunk bounds and non-empty even-sized audio data.
The bridge does not synthesize credentials or enable the unfinished encoder.

Build #104 completed successfully for commit
`93b338d9a063b7b0f6cff7dc2875ca86cebe01e2`. CI passed localization checks,
Jest tests, TypeScript validation, Android Gradle assembly, and APK artifact
upload. This verifies compilation and the current test suite; it does not
verify the acoustic waveform against the original native library or prove
that a GU101 robot accepts it.

The next validation milestone is a **native golden-WAV fixture** generated by
the original `libsound.so` with deterministic dummy credentials only. The
fixture must be compared as signed 16-bit PCM samples, not merely by WAV
header, duration, or audible similarity. The modern encoder must remain
disconnected from the provisioning UI until that comparison is exact and a
physical GU101 test succeeds. Never use or commit real Wi-Fi credentials for
this fixture.
