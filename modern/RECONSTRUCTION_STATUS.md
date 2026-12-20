

### Isolated acoustic JNI fixture tool added — 2026-12-20

- Added a separate Android app module at `android/acoustic-fixture`; it is not a dependency of or packaged into the production GuRobot app.
- It uses the original `com.gurobot.AudioSound.initSound(String,String,String)` JNI signature and the original ARMv7 `libsound.so` plus `libgnustl_shared.so` only.
- The tool uses fixed dummy credentials only, writes the native WAV to app-private external storage, and displays its path, byte size and SHA-256. It does not play audio or connect to the robot.
- The dedicated GitHub Actions workflow is `.github/workflows/build-acoustic-fixture.yml`; its build result is pending. The app has not yet been executed on physical ARMv7 hardware.
- See `tools/ACOUSTIC_FIXTURE_TOOL.md` for install, extraction and safety instructions.
- Next: build the fixture APK, run it on a compatible 32-bit ARM device, retrieve the generated WAV, inspect its PCM format and use it as the golden reference. Do not enter real Wi-Fi credentials: the legacy native library logs its input strings.

### Acoustic session orchestration added — 2026-12-20

- Added `modern/src/services/acousticProvisioningSession.ts` as a gated orchestration layer for the recovered legacy sequence: subscribe to UDP discovery first, start the listener on port 12476, play an already-generated WAV up to five times, and return the first discovered UUID.
- The session has a bounded discovery timeout and always removes the event subscription, stops UDP listening, and stops audio during cleanup.
- Added Jest coverage for listener-before-playback ordering, early discovery, five-playback limit, and missing native capabilities.
- This module is intentionally not called by `App.tsx` and does not generate credentials or WAV files. It must remain disconnected from the pairing UI until the sine polynomial is ported instruction-for-instruction, compared against native PCM, and tested with the physical GU101.
- Main app CI run #119 is pending for commit `21538ca5e59340093fb0388b13d8355c47fed414`.
