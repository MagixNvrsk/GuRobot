# Modern GuRobot project

- Package name: com.gurobot (preserved from the APK).
- React Native: 0.89.1.
- Android compile/target SDK: 36 (stable Android 16 toolchain; API 37 is still on the SDK preview channel).
- Original APK baseline: 1.0.1, minSdk 16, targetSdk 26.
- The initial UI is only a navigation/route inventory shell. It is not a feature-complete restoration.
- Recovered JavaScript bundle, API endpoints, MQTT message IDs, and native bridge contracts are documented one directory above in APP_RECONSTRUCTION_MAP.md.

## Porting priorities

1. Rebuild API authentication without the static token embedded in the old bundle.
2. Implement secure HTTP transport with certificate validation.
3. Rebuild Wi-Fi discovery and device binding.
4. Rebuild UDP discovery on port 12476 with lifecycle-safe socket management.
5. Replace the old sound-provisioning JNI library with a 64-bit implementation.
6. Restore media, voicemail, family, alarms, child-lock and OTA flows.
- The debug build uses the generated Android debug key. It cannot update the APKPure-installed app in place because the signing identity differs; uninstall the old app before installing this debug build. A production release requires the original signing key or a new, securely managed release key.


## UDP discovery implementation (in progress)

- Added the Android native UDP listener in `GuRobotUdpModule.kt`.
- Registered it through `GuRobotUdpPackage` in `MainApplication`.
- Added the TypeScript service `src/services/udpDiscovery.ts`.
- Added a discovery panel to the Device tab. It listens on UDP/12476, displays UUID/address pairs and de-duplicates repeated announcements by UUID.
- Documented the recovered contract and security boundaries in the repository-level `UDP_DISCOVERY.md`.
- The implementation accepts UTF-8 JSON packets with a non-empty `uuid`; it does not yet send a probe/broadcast because the original request format has not been recovered.
- Build/CI and physical-device packet validation are still required. Discovery is not authentication; account/API binding must confirm the device.



## Wi-Fi onboarding implementation (in progress)

- Added `GuRobotWifiModule.kt` and `GuRobotWifiPackage.kt`, registered in the modern React Native host.
- Added Android Wi-Fi scan permissions and a TypeScript service that requests runtime location permission before scanning.
- Added a Wi-Fi scan panel to the Device tab. It lists SSID, BSSID, frequency, signal level and security capabilities.
- The scanner uses Android's scan-results broadcast and falls back to cached results when the OS throttles a scan.
- Added `SOUND_PROVISIONING.md`: recovered evidence shows the original app uses `YxgTools.initSound(ssid, password, callback)` and `libsound.so` to generate an acoustic Wi-Fi provisioning WAV. The actual codec is not yet reconstructed.
- UDP bridge now preserves the legacy raw `YxgReceiveUdpData` string event and also emits a modern enriched device event containing sender IP/port.

### Remaining onboarding work

- Add SSID selection and password entry.
- Recover/reimplement the acoustic encoder and playback path; validate with a physical device.
- Verify Android Wi-Fi scan permission and location-services behavior across supported OS versions.
- Confirm UDP announcement format and the full authenticated binding API contract.


## Secure API transport (in progress)

- Added `modern/src/services/apiClient.ts` with HTTPS-only JSON POST requests, caller-supplied access token, timeout handling and structured HTTP errors.
- The legacy static API token and permissive TLS trust manager are not copied.
- Endpoint names are recorded from the recovered bundle, but authentication headers, query parameter names and request/response payloads remain unverified. The client therefore leaves query parameters caller-supplied and does not yet invoke device binding.
- Added `SECURE_API_CLIENT.md` documenting the security boundary and remaining contract-recovery work.

## CI coverage

- Updated `.github/workflows/build-modern.yml` to watch `modern/src/**` as well as native Android files.
- Added a TypeScript validation step before Gradle assembly.
- A new workflow run is queued for the current implementation; successful compilation has not yet been confirmed.


- Combined onboarding specification: see `DEVICE_ONBOARDING_FLOW.md`.
- Acoustic provisioning evidence and reverse-engineering tasks: see `SOUND_PROVISIONING.md`.
- UDP listener now acquires/releases an Android Wi-Fi multicast lock while active and declares `CHANGE_WIFI_MULTICAST_STATE`.
- The legacy raw UDP event remains available; the modern UI consumes a second enriched event with sender address and port.


- Added a reproducible native-library analysis workflow. The generated report is `recovered/reports/SOUND_LIBRARY_DISASSEMBLY.md`; it includes architecture-aware Thumb disassembly and recovered codec symbols/constants.
- The sound module's WAV writer was confirmed to emit mono 16-bit PCM at 32 kHz. A 48-entry frequency table and sync/filter constants were recovered; the exact bit-to-tone mapping is still under analysis.
- The first TypeScript CI check exposed two RN 0.89 typing issues (StatusBar prop and native event callback). Both were corrected; the subsequent TypeScript validation step passed. Android Gradle assembly is still running for the newer revision.


## Acoustic serializer reference implementation (forensic only)

- Added `src/services/acousticCredentialRecords.ts`, a pure TypeScript reconstruction of the native credential-record formatter, including JNI Modified UTF-8 byte handling.
- Added Jest coverage for single/multi-record splitting, one's-complement checksum, Modified UTF-8 NUL/supplementary characters, and the ten-record native capacity.
- The function returns sensitive credential bytes. It is not connected to the UI, audio playback, diagnostic logs, or network transport. Do not log or persist its output.
- This does not yet generate PCM audio and has not been validated against a physical robot. The original native implementation remains the compatibility reference until hardware testing is completed.


### Acoustic PCM generator investigation
- Traced both ARM `encoder_getpcm` call sites into the internal PCM synthesis routine and documented its four-argument call contract: destination buffer, selected frequency, sample count, and sample rate.
- Confirmed observed values for the active wrapper: 2048 signed 16-bit samples per block at 32000 Hz, with frequency selected either from the fixed lead-in entry or the mode-1 symbol bank.
- At the time of the initial trace, the internal waveform formula was unresolved. The newer ARMv7 trace below now establishes the outer phase and amplitude-window structure; the local sine/division helpers and bit-exact output validation remain outstanding. No approximate oscillator has been connected to the provisioning flow.
- Evidence and limitations: `recovered/reports/ACOUSTIC_CODEC_FINDINGS.md`.

- Deeper ARMv7 inspection recovered the outer PCM amplitude equation: a Q15 tone sine multiplied by a raised-cosine-like block window (`0x451f - roundQ15(windowCos * 0x3ae1)`), with a non-zero edge floor of about 0.0805 and a centre peak near 1.0. The phase accumulator resets at each synthesis call and advances by the selected frequency per sample. The local sine helper (`0x3706`) now has identified fifth-order Q15 polynomial coefficients (`-5460` for x³ and `273` for x⁵), but its angle reduction and intermediate integer rounding, plus the angle-scaling helper, still need bit-exact ports; no PCM generator is connected to provisioning. A focused ARMv7 local-code dump is now explicitly generated by `tools/analyze_sound_library.sh`.


- The ARMv7 angle-scaling helper at `0x39DC` is now decoded as signed 64-bit division. The two synthesis call sites compute `truncTowardZero(sampleIndex * 205888 / (sampleCount - 1))` for the block-position angle and `truncTowardZero(phaseAccumulator * 205888 / sampleRate)` for the tone phase. This closes the static-disassembly gap for angle scaling; it does not establish bit-exact PCM compatibility.
- Remaining acoustic PCM work: implement the recovered integer operations in an isolated reference module, add deterministic arithmetic tests, and compare sample-for-sample against a WAV/PCM fixture generated by the original native library. Keep the serializer and any future PCM generator disconnected from provisioning UI and credential transmission until that validation passes.

- Added isolated `src/services/acousticFixedPoint.ts` with the recovered `0x32440` angle scale, signed division truncation toward zero, and separate block-position/tone-angle functions. It rejects zero divisors and inputs outside JavaScript's exact-integer range; for the observed 2048-sample / 32 kHz configuration, the products are exactly representable.
- Added `__tests__/acousticFixedPoint.test.ts` covering block endpoints, representative position and tone angles, signed truncation, invalid ranges, and divide-by-zero handling. This is arithmetic-only reference code; it is not connected to the UI, audio output, credential records, or device provisioning.
- Remaining: port and test the complete sine/quadrant helper and Q15 multiply/round sequence, then compare generated PCM against a native-library fixture. Static call-site reconstruction and these unit tests do not establish bit-exact PCM compatibility.

- Added isolated `src/services/acousticPcmMath.ts`: signed Q15 multiply with the native `+0x4000` then arithmetic `>>15` rounding order, the recovered non-zero-edge raised-cosine window (`0x451F - roundQ15(cosine * 0x3AE1)`), final tone/window multiply, and signed-16-bit saturation.
- Added `__tests__/acousticPcmMath.test.ts` for positive/negative rounding, window endpoints and centre, final multiply, saturation, and invalid inputs. These tests are arithmetic checks only; they do not prove sample-for-sample equivalence with the native encoder.
- Updated `.github/workflows/build-modern.yml` path filters so edits to `modern/__tests__/**` and `modern/tsconfig.json` trigger CI. Earlier build #72 began before the new tests were committed, so its successful test step did not cover these newly added Q15 tests.
- Remaining: port the exact ARMv7 sine/quadrant helper at `0x3706` (including reciprocal-based range reduction, intermediate 64-bit products and rounding), then validate the assembled PCM against a WAV/PCM fixture generated by the original `libsound.so`.

### Acoustic reverse-engineering audit

CI run #78 passed after adding `acousticSineRange.ts` and its tests. The next disassembly review found an important verification constraint: `SOUND_LIBRARY_DISASSEMBLY.md` contains separate ABI address spaces. Never interpret a MIPS instruction at a numeric address as the body of an ARM call target at that same address. The current sine range reducer remains a tested hypothesis; the ARM helper's exact multiply/round implementation and the polynomial have not yet been confirmed against a clean ARM-only function listing. No bit-exact PCM claim is made.


### Build #80 — focused ARM disassembly correction

Build #80 passed on `android-modernization` (commit `cdd6494eb033725b77e5c194fd6117a04ed3d695`). It uploaded both the debug APK and the focused ARM disassembly artifact. The new Thumb dump establishes that `0x3706` is a call site inside `encoder_getpcm`; the separate helper starts at `0x3790`. That routine uses the `0x32440` period constant, calls a signed-division helper through an ARM interworking veneer, folds the remainder using constants including `0x19220` and `0xC911`, and then performs a multi-step fixed-point polynomial.

This corrects the earlier tentative attribution of the reducer to `0x3706` and leaves the reciprocal constant `0xA2F96525` unverified. Keep `acousticSineRange.ts` isolated and treat it as a hypothesis until its algorithm is reconciled with the `0x3790` body. The next reverse-engineering step is to decode the ARM arithmetic helper targets and polynomial operations precisely, then compare against native-generated PCM. Build #80 success validates the Android project/tests/build, not acoustic bit identity.


### Build #80 — arithmetic helper targets decoded

The ARM veneers in the `armeabi` image resolve as follows: Thumb calls through `0x6594` reach `0x4A0C` (low-64-bit unsigned 64×64 multiply, implemented with `UMULL + MUL + MLA`); calls through `0x65A4` reach `0x49B8` (signed 64-bit division entry, delegating to `0x4A28`); calls through `0x63F4` reach `0x3A44` (signed 32-bit division wrapper). These are direct disassembly findings, not inferred from other ABIs.

The 64-bit multiply helper computes `(A*B) mod 2^64` for register pairs `A=(r1:r0)` and `B=(r3:r2)`. The 64-bit division path checks zero divisor and signed overflow before the long-division core. Next: transcribe every call site in the Thumb polynomial, including the scaling of both operand pairs and the exact rounding/carry sequence; then validate against PCM generated by the original library. No bit-exact compatibility claim is made yet.


## Build #80 — ARM sine range-reduction correction

A direct reread of the `armeabi` Thumb routine at `0x3790` disproved the old reciprocal-multiply implementation hypothesis. The native code calls the signed 32-bit division helper through `0x63F4`, normalizes a negative remainder by adding period `0x32440`, folds values above `0x19220`, and reflects at `+0xC911) / `-0xC910`. The TypeScript range-reduction module and its tests now follow this recovered division-based sequence.

This correction removes the unverified `0xA2F96525` reciprocal from executable code. It does not finish the sine helper: the sequence of 64-bit multiplies at `0x3790` still requires exact operand/carry analysis, followed by a native PCM fixture comparison. Keep the module isolated from provisioning.


## ARM sine polynomial body and CI follow-up

The Build #80 `armeabi/libsound.so` Thumb listing at `0x3790` reveals Q15 polynomial coefficients `+273` (`0x0111), `-5460` (`0xFFFFEAAC)), and the `0x4000` rounding bias on the coefficient multiplies. The recovered mathematical form is consistent with `x - x³/6 + x⁵/120`; the function then applies the quadrant sign and saturates to signed 16-bit output. The low-64-bit multiply and carry sequence is still not ported as a bit-exact implementation, so this is a mathematical reconstruction, not PCM equivalence.

CI run #82 failed one test because JavaScript represented the zero quotient of a negative input as `-0`. The range reducer now normalizes zero to `0`. Localization and the other five test suites passed in that failed run. Await the fresh run before treating the correction as verified.



### Thumb carry propagation audit — Build #80 ARM disassembly

A further trace of `0x37E4–0x3878` confirms that the low-64-bit multiply helper at `0x4A0C` and its veneer preserve CPSR flags: the helper uses non-flag-setting `UMULL`, `MUL`, `MLA`, `MOV`, and `ADD`. Caller-side `ADCS` instructions therefore consume carry values set by earlier shifts/additions, not by the multiply itself. In particular, the first `ADCS` at `0x37FE` consumes carry from `LSLS r0,r1,#17` at `0x37EC`; later stages have their own distinct carry producers and consumers.

The detailed instruction/carry trace is recorded in `recovered/reports/ACOUSTIC_CODEC_FINDINGS.md`. This rules out a generic implementation that independently rounds every polynomial multiply. Exact sine output remains unimplemented pending full register-pair transcription and comparison against native PCM. Acoustic provisioning remains disabled.

CI run #83: localization, unit tests, and TypeScript validation passed; Android debug APK build is still running. No artifact is declared available until the workflow and uploaded APK are verified.



### Build #83 — successful APK and expanded ARM carry audit

CI run #83 (`50515694554`, source commit `5956195d0f64fcfbff15d0b00ca4bf4f0d3fd11d`) completed successfully. Localization, unit tests, TypeScript validation, Android debug APK build, and artifact upload all passed. The uploaded artifact contains standalone APKs for `arm64-v8a`, `armeabi-v7a`, `x86`, and `x86_64`. The `arm64-v8a` APK is 38,948,336 bytes and includes `assets/index.android.bundle`; SHA-256: `6e119e2474056abba42efc3e9188fbea7c21937c97f917eb29a56547096291d9`. This is the build suitable for the user's POCO X7 Pro.

The Build #83 ARM disassembly artifact was also re-opened and the carry-flow map for the polynomial body was expanded through `0x385A`. The full address-by-address map is in `recovered/reports/ACOUSTIC_CODEC_FINDINGS.md`. This remains reverse-engineering evidence, not proof of bit-exact PCM; a native-generated golden PCM fixture is still required. Provisioning stays disabled pending that comparison and physical robot testing.

### Build #83 — current acoustic reconstruction boundary

The current ARM authority is the consolidated “Build #83 — consolidated correction and register-pair audit” section in `recovered/reports/ACOUSTIC_CODEC_FINDINGS.md`. It explicitly supersedes older historical text in that report which attributed the sine helper to `0x3706` or described reciprocal-based range reduction. The actual helper begins at `0x3790`, uses signed division through `0x63F4 -> 0x3A44`, and calls the low-64-bit multiply helper through `0x6594 -> 0x4A0C`.

The carry-flow map and coefficient-stage bias additions are now documented through the final clamp, but the complete intermediate register-pair algebra has not yet been validated by an instruction-level emulator. No original-library golden PCM fixture is present in the repository. Therefore the isolated TypeScript modules are analysis/reference components only; they are not a bit-exact audio encoder and must remain disconnected from credential provisioning. The next valid milestone is a register-accurate emulator plus sample-for-sample comparison against PCM generated by the original native library.

### Cross-ABI acoustic confirmation

A separate audit of the x86 `encoder_getpcm` disassembly independently confirms the polynomial coefficients (`0xFFFFEAAC`, `0x111`), angle-fold constants, signed-16-bit saturation, and the `0x451F - roundQ15(cosine * 0x3AE1)` envelope structure. Important ABI distinction: x86 performs reciprocal-based angle reduction with `0xA2F96525`; the ARMv5/ARMv7 routine at `0x3790` uses signed division through `0x63F4 -> 0x3A44`. The reciprocal must not be transplanted into the ARM implementation. This cross-ABI comparison strengthens the mathematical reconstruction but is not a PCM golden test.


### 2026-12-20 — acoustic codec roadmap saved

The complete staged plan and consolidated latest findings are now recorded in `recovered/reports/ACOUSTIC_CODEC_ROADMAP.md` and linked from the repository root `ROADMAP.md`. It covers ARM register-pair/CPSR emulation, x86 cross-check, native golden PCM generation, sample-exact CI validation, staged app integration, security gates, and the verified Build #83 APK metadata. No claim of bit-exact PCM has been made; acoustic provisioning remains disabled pending native comparison and physical hardware validation.


## Physical target confirmed: KAQIMAO unit with GUROBOT GU101 (2026-12-20)

The owner identifies the processor marking on the uploaded mainboard photograph as **GUROBOT GU101**. The retail packaging says KAQIMAO (卡奇猫), but the GUROBOT GU101 board marking is the stronger platform-level lead. This physical target should drive compatibility work; V829-specific instructions remain out of scope unless independently matched.

**Owner requirement:** complete the existing GuRobot Android application so this robot can be commissioned without WeChat registration. WeChat QR onboarding is not a prerequisite and must not be made a blocker.

### Current implementation reality

The modern app is not yet a complete restored client. It is a reconstruction shell with:
- Wi-Fi scanning and SSID inspection;
- SoftAP connection guidance and GuRobot SSID detection;
- UDP/12476 listener and device UUID parsing;
- diagnostics export;
- isolated forensic acoustic credential-record serialization.

It still lacks the end-to-end Wi-Fi provisioning and binding flows. In particular, the SoftAP credential transfer, exact acoustic PCM generation/playback, confirmed UDP device response, cloud binding, and usable login/session flow must be completed. Most other original routes are placeholders.

### Required work sequence for this physical unit

1. Extract/record all IC markings from the mainboard photographs, distinguishing GU101 processor from any separate Wi-Fi/RF module.
2. Recover the original app's supported login/account path (including email authentication where present); do not assume WeChat registration is required.
3. Finish the SoftAP flow with the recovered local HTTP contract and redacted diagnostics.
4. Finish the exact acoustic encoder and connect it to audio playback; never substitute a generic tone or spoken prompt.
5. Validate UDP/12476 discovery against the GU101 unit and preserve the actual UUID response format.
6. Restore cloud binding with the recovered request/response contract and a supported user session.
7. Test complete first-time setup on the GU101 robot and POCO X7 Pro before declaring success.
8. Restore remaining app functions after the device can be reliably configured and bound.

No Wi-Fi credentials, account secrets, access tokens, QR secrets, UUIDs or MAC addresses may be committed to GitHub or diagnostics.


## Newly recovered original SoundBind state machine (2026-12-20)

A direct inspection of the original formatted JS bundle now recovers the complete screen sequence (see `SOUND_PROVISIONING.md`):

- Open UDP/12476 listener on screen mount.
- Generate WAV from selected SSID/password after Continue.
- Load WAV in the original sound player at volume 1.
- Play it five times in sequence.
- Only while the playback state is active, accept UDP JSON containing `uuid`.
- On UUID, stop/release playback and show the bind state.
- Explicit bind button calls `bindDeviceByUuid(user_id, uuid)`; successful binding updates user UUID, resets MQTT state and navigates home.
- On screen exit, release audio, remove event listener and close UDP server.

This reveals a missing functional integration in the modern app: there is no native audio playback module or complete SoundBind screen yet. The modern implementation must reproduce the ordering and state gates above, but must not transmit until the native encoder output is instruction-faithful and validated on the physical GU101 unit.


## Account path clarification (2026-12-20)

The original bundle has a first-party email registration/login flow: `Login`, `RegEmail`, `RegName`, `RegPwd`, and `EmailAuth` routes; validation strings specify email, password (8–32 chars), account name (3–16 chars), and mailbox verification. API methods are documented in `LEGACY_ACCOUNT_API.md`. This is the preferred account path to restore; WeChat is not a prerequisite. Backend signup and verification delivery still need live validation with the owner's explicit approval.


## Email verification contract recovered — 2026-12-20

A focused inspection of the original `recovered/apktool/assets/index.android.bundle` recovered the exact verification calls:

- `POST /mobile/user/email/code` with `{email: userInfo.account}`.
- The original verification component receives `data`, parses it as an integer, and compares it with a five-digit numeric input.
- `POST /mobile/user/email/auth` with `{email, code: Number(input)}`.
- On `errCode === 0`, the original client sets `auth_status = 1`.

The modern account service now implements both endpoints and tests their request contracts. The original bundle logs the code in its verification UI; the modern reconstruction deliberately does not. This contract recovery does not prove that the current service will deliver mail or accept a real verification code.

CI note: run #87 failed at TypeScript validation because the test used the Node-only `global` identifier, while this React Native TypeScript project does not declare Node globals. The tests now use `globalThis.fetch`. A follow-up CI run is in progress; the full APK build must remain unclaimed until that run passes.



### Android Keystore session vault added — 2026-12-20

- Added AES-256-GCM encryption of runtime session access tokens using a
  non-exportable Android Keystore key.
- Added native `getAccessToken`, `setAccessToken`, and `clearAccessToken`
  methods to `GuRobotPreferences`, without storing plaintext credentials in
  SharedPreferences.
- Added the TypeScript facade `src/services/sessionVault.ts`.
- Decryption errors fail closed and clear the unusable ciphertext.
- This is storage plumbing only. Token issuance/refresh remains unknown;
  the exposed static token from the original APK is not used. No account
  login or signup flow is enabled until a legitimate token source is found.
- Next: CI verification, then trace the original token bootstrap path and
  determine whether the API issues app/session credentials by a supported
  mechanism. Do not test mutations with synthetic credentials.


### Acoustic provisioning — native playback groundwork (2026-12-20)

Added and registered GuRobotAudioModule with a TypeScript facade (src/services/acousticAudio.ts). It can play a validated RIFF/WAVE file, stop playback, and report playback state. This closes the missing Android audio-output plumbing needed by the recovered SoundBind lifecycle.

Important boundary: there is still no production credential WAV generator and no end-to-end SoundBind UI. The forensic credential-record and fixed-point/sine modules remain isolated reference code. No sound is sent to the robot until the modern encoder is bit-exact against a golden PCM fixture produced by the original native library and subsequently verified on the GU101 hardware.


## Acoustic playback bridge — build #104 (2026-12-20)

- Added and registered `GuRobotAudioModule.kt`, with a TypeScript adapter in `src/services/acousticAudio.ts`.
- The bridge accepts only readable RIFF/WAVE PCM files with mono, 16-bit, 32-kHz audio and validates chunk boundaries before playback.
- Build #104 passed: localization check, all Jest suites, TypeScript validation, standalone debug APK assembly and artifact upload. Source commit: `93b338d9a063b7b0f6cff7dc2875ca86cebe01e2`.
- APK artifact: [GuRobot-modern-debug](https://github.com/MagixNvrsk/GuRobot/actions/runs/50607390136).
- This is a build verification only. The encoder is not yet bit-exact and the GU101 acoustic handshake has not been validated on hardware.
- Next gate: produce a native reference WAV from the original ARMv7 `libsound.so` using non-secret fixture credentials, then compare the PCM samples against a portable implementation. Do not connect credential serialization or WAV generation to the pairing UI until exact comparison and a physical GU101 acceptance test pass.
