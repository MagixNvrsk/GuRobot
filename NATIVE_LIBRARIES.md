# GuRobot native libraries and Android bridge inventory

## Original APK native ABI inventory

The APK includes native libraries under `recovered/apktool/lib/`:

| ABI | Count | Notes |
|---|---:|---|
| `armeabi-v7a` | 14 | Full-looking application runtime set |
| `x86` | 14 | Full-looking application runtime set |
| `armeabi` | 3 | Partial legacy set |
| `mips` | 3 | Partial obsolete set |
| `arm64-v8a` | 0 | No 64-bit ARM libraries in original APK |
| `x86_64` | 0 | No 64-bit x86 libraries in original APK |

The 14-library sets in ARMv7 and x86 contain:

- `libRSSupport.so`
- `libfb.so`
- `libfolly_json.so`
- `libglog.so`
- `libglog_init.so`
- `libgnustl_shared.so`
- `libicu_common.so`
- `libimagepipeline.so`
- `libjsc.so`
- `libprivatedata.so`
- `libreactnativejni.so`
- `librsjni.so`
- `libsound.so`
- `libyoga.so`

Partial legacy sets: `armeabi` contains `libicu_common.so`, `libimagepipeline.so`, `libsound.so`; `mips` contains `libRSSupport.so`, `librsjni.so`, `libsound.so`.

## Custom JNI and Java modules

### Acoustic sound library

- Java wrapper: `com.gurobot.AudioSound`.
- JNI entry point: `Java_com_gurobot_AudioSound_initSound`.
- Loads `libsound.so`.
- Method signature: `initSound(String ssid, String password, String outputPath)`.
- The original JS bridge calls this to generate a WAV file for sound-based Wi-Fi provisioning.

Recovered native symbols include encoder routines (`encoder_create`, `encoder_setinput`, `encoder_getpcm`, `encoder_getoutsize`, `encoder_to_pcm`, `encoder_destroy`, `encoder_reset`), SSID encoders (`encodessid`, `encodessid1`), Reed–Solomon routines (`init_rs_char`, `encode_rs_char`, `decode_rs_char`), and Kiss FFT routines (`kiss_fft_alloc`, `kiss_fft_stride`, `kiss_fft`). Full structure layout and byte-to-tone mapping are not yet fully documented.

Recovered audio format and constants are summarized in [SOUND_LIBRARY_DISASSEMBLY.md](recovered/reports/SOUND_LIBRARY_DISASSEMBLY.md). Do not treat partial disassembly as a complete reimplementation specification.

### Other custom Android modules

| Module | Responsibility |
|---|---|
| `YxgWifiListModule` | Registers scan receiver, starts Wi-Fi scan, returns JSON scan results |
| `YxgUdpManagerModule` | Binds UDP socket to requested port and emits `YxgReceiveUdpData` |
| `NativeHttpModule` / `Http` | Asynchronous JSON POST via OkHttp |
| `YxgOpenSettingsModule` | Opens network/location settings and queries location-provider state |
| `YxgToolsModule` | Product flavor, UUID/preferences, sound init, app/file helpers |
| Firebase services | Push token and notification/invitation handling |

## Third-party native integrations

The original `MainApplication` registers React Native packages for internationalization, device information, exception handling, splash screen, sound playback/recording, filesystem access, network information, gradients, vector icons, blur view and custom GuRobot modules. See `recovered/jadx/sources/com/gurobot/MainApplication.java` and `RECONSTRUCTION_NOTES.md`.

## Compatibility implications

- The original APK has no ARM64 native payload. Current devices such as the user's POCO X7 Pro require a modern 64-bit-compatible build path; the legacy .so files cannot be renamed or repackaged as ARM64.
- Rebuild retained native modules from source for each ABI, or replace them with maintained equivalents.
- React Native/JSC/Yoga libraries from the original APK are not suitable for blind copying into a modern RN build.
- The sound library is the critical proprietary/opaque component. It needs full reverse engineering, a clean-room compatible implementation, or a supported alternative proven against the physical robot.
- Preserve JNI method signatures only when compatibility requires them; modern modules should have explicit lifecycle/error handling and automated tests.

## Known original implementation weaknesses

- UDP module starts an unmanaged thread and uses a mutable cancellation flag; modern implementation must close sockets deterministically and stop the worker on lifecycle changes.
- Wi-Fi scanner sleeps synchronously for two seconds and depends on a receiver; modern implementation should be asynchronous and permission-aware.
- Original HTTP bridge installs a permissive trust manager and logs response bodies; modern implementation must use platform TLS validation and redact sensitive data.


## Acoustic JNI pipeline — additional findings

The ARMv7 JNI entry point obtains SSID, password and output path strings, then calls `init_sound`. The native pipeline packs credentials into 10-byte text chunks (with a 30-byte output-record stride), converts each record to PCM via `encoder_to_pcm`, concatenates the PCM buffers, and writes a mono 32-kHz/16-bit WAV file. The observed encoder configuration is `[128, 32000, 1, 13, 0, 0]`, which disables the library's optional Reed–Solomon stage.

The original native entry point logs SSID/password values. This behavior is unsafe and must not be reproduced in the modern app or its diagnostic export. Full evidence: [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


The 32-kHz/mode-1 path converts RS-coded bytes into 4-bit symbols, low nibble first, then indexes the second 16-entry frequency bank. Each tone block is 2048 mono 16-bit samples (4096 bytes), corresponding to 64 ms at 32 kHz. See [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


**RS clarification:** although the native library exports generic Reed–Solomon functions, the observed provisioning wrapper passes `[128,32000,1,13,0,0]`; its zero RS-enable/configuration word bypasses both RS initialization and RS encoding. Treat RS as an optional library capability, not part of the traced active provisioning stream.


## Recovered credential serialization

The native string packer uses four exact format strings: `%02lx%s%s`, `%01x%01x%s`, `%01x%s`, and `%s%02hhx`. These produce a source text containing SSID-length hex + SSID + password, a two-nibble header (constant 1 and chunk-count-minus-one), then 10-byte chunks encoded as index + chunk + two-digit one's-complement checksum. Full records are 13 bytes (including raw Modified-UTF-8 bytes where needed); the 30-byte stride is only the output-slot spacing. See [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


The encoder also emits a two-block fixed-frequency lead-in before the credential symbols. In mode 1 this uses freq_point[1] = 2213 Hz twice (about 128 ms total at 64 ms per block), then switches to the 16-tone mode-1 data bank. This likely serves synchronization, but the receiver-side meaning and any relationship to sync_word=0x0F0F remain unverified. Details: [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).
