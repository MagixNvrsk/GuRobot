

## Isolated original JNI fixture app (2026-12-20)

A separate Android application module now exists at
`modern/android/acoustic-fixture`. It is not included in the production
`com.gurobot` APK. It packages only the original ARMv7 `libsound.so` and
its `libgnustl_shared.so` runtime, and declares the exact JNI contract
`com.gurobot.AudioSound.initSound(String,String,String)`.

The fixture has no credential-entry screen. It uses only fixed dummy values
(`GUROBOT_FIXTURE` / `fixture-pass-1234`), because the original native
library logs its input strings. It writes the resulting WAV to app-private
external storage and displays its path, byte size and SHA-256. It does not
play the WAV or contact the robot. Build and extraction instructions are in
`tools/ACOUSTIC_FIXTURE_TOOL.md`.

The dedicated workflow is
`.github/workflows/build-acoustic-fixture.yml`. A successful CI build will
prove packaging only; execution on a compatible ARMv7 Android device is still
required to prove that JNI invocation works and creates the reference WAV.
The modern encoder and pairing UI remain gated until PCM sample comparison
and physical GU101 validation are complete.
