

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

### Native sine helper trace recorded — 2026-12-20

- Added `recovered/reports/SINE_HELPER_TRACE.md` with the original Thumb instruction prefix at `0x3790`, corrected helper boundary, known multiply/divide veneers, surrounding PCM structure, and explicit validation gates.
- The listing confirms that the helper's polynomial is built from a sequence of 64-bit multiplies with carry propagation and Q15 rounding. The coefficient literal loads and intermediate signed register-pair interpretation are not yet fully transcribed; no guessed sine implementation was added.
- This is a reverse-engineering/documentation change only. Acoustic credential generation remains disabled pending golden-WAV sample-by-sample comparison.


### Native sine helper ported instruction-for-instruction — 2026-12-21

- Transcribed the complete Thumb body at 0x3790–0x387a, including the literal pool and the ARM multiply helper reached through 0x6594.
- Added `modern/src/services/acousticSinePolynomial.ts`: a register-level TypeScript port using 32-bit wrapping, BigInt low-64 multiplication, explicit ARM carry propagation, Q15 rounding, quadrant sign and signed-16 saturation.
- Added deterministic unit vectors in `modern/__tests__/acousticSinePolynomial.test.ts`.
- This is a static instruction-faithful port; no native golden WAV has yet been produced. Do not describe it as sample-verified or enable credential generation/pairing until it matches original native PCM sample-for-sample and is tested with the physical GU101.
- Main modernization build #119 succeeded for commit `21538ca5e59340093fb0388b13d8355c47fed414`. These sine-port changes are subsequent and require their own CI run.
- Android 4.0.3 experiment remains paused and untouched.
