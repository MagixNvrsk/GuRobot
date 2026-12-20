

### Isolated acoustic JNI fixture tool added — 2026-12-20

- Added a separate Android app module at `android/acoustic-fixture`; it is not a dependency of or packaged into the production GuRobot app.
- It uses the original `com.gurobot.AudioSound.initSound(String,String,String)` JNI signature and the original ARMv7 `libsound.so` plus `libgnustl_shared.so` only.
- The tool uses fixed dummy credentials only, writes the native WAV to app-private external storage, and displays its path, byte size and SHA-256. It does not play audio or connect to the robot.
- The dedicated GitHub Actions workflow is `.github/workflows/build-acoustic-fixture.yml`; its build result is pending. The app has not yet been executed on physical ARMv7 hardware.
- See `tools/ACOUSTIC_FIXTURE_TOOL.md` for install, extraction and safety instructions.
- Next: build the fixture APK, run it on a compatible 32-bit ARM device, retrieve the generated WAV, inspect its PCM format and use it as the golden reference. Do not enter real Wi-Fi credentials: the legacy native library logs its input strings.
