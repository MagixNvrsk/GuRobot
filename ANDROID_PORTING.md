# GuRobot — modern Android adaptation

## Current repository state

- Default branch: `main`.
- The repository contains only `GuRobot_1.0.1_APKPure.apk` (14,706,720 bytes, approximately 14.0 MiB).
- No original Android source project, Gradle files, or Gradle wrapper is present. The binary manifest and DEX have been decoded; CI workflows now automate APK inspection and reconstruction.
- The original APK is preserved unchanged on `main`.

## Goal

Restore or obtain the application's source project and produce a maintainable Android build compatible with modern Android devices (initial target: Android 14–16; final minimum/target SDK must be selected after inspecting the original app and its dependencies).

## APK inventory — completed

Detailed ABI and container findings: [APK_INVENTORY.md](APK_INVENTORY.md).

The APK was fetched through the GitHub file API and its ZIP central directory was inspected without modifying the repository artifact.

- ZIP entries: 768.
- `AndroidManifest.xml`: decoded by Apktool. Package is `com.gurobot`; version is `1.0.1` (code 6); Apktool metadata records minSdk 16 and targetSdk 26. Permissions and components are documented in `recovered/reports/APK_METADATA.md`.
- `classes.dex`: one DEX file, 6,495,556 bytes uncompressed.
- Native libraries are present for `armeabi-v7a`, `armeabi`, `x86`, and legacy `mips`.
- No `arm64-v8a` native-library directory was found in the APK inventory.
- The native library names include `libreactnativejni.so`, `libjsc.so`, `libyoga.so`, `libfb.so`, `libfolly_json.so`, and image-pipeline libraries. The JS bundle confirms React Native `0.56.0` and React `16.4.1`.
- The APK includes legacy 32-bit native ABIs and a MIPS payload. This is a significant modernization risk: modern Android devices are commonly 64-bit, and some current devices/platform images do not support 32-bit applications.
- The APK includes `resources.arsc` and Google Play signing metadata. No conclusion about original signing identity or update compatibility has been made.

### Consequences

1. Repackaging this APK or changing only its target SDK is not a proper modernization path.
2. A source project is strongly preferred, especially because the app appears to bundle React Native and multiple native modules.
3. If source cannot be obtained, reconstruction must include an explicit inventory of screens, assets, APIs, native modules, and runtime behavior. Decompiled output is not equivalent to the original source project.
4. ARM64 support cannot be assumed. It must be supplied by compatible native dependencies or by replacing/rebuilding those dependencies from source.
5. The original APK should be retained as a behavioral reference and regression baseline.

## Required discovery before implementation

1. [x] Decode the manifest and record package/version/SDK/permissions/components.
2. [x] Decompile DEX and enumerate the React Native host, native package registrations, and custom Java modules.
3. Inspect the recovered JavaScript bundle and resources to identify screens, navigation, app APIs, and exact dependency versions.
4. Launch and exercise the original APK on a modern Android emulator/device; record crashes, blocked permissions, background execution issues, and UI problems.
5. Reconstruct the Gradle project and native integrations around verified behavior. Decompiled output is a reconstruction baseline, not the original maintainable source.

## Adaptation work

- [x] Inventory APK container structure, DEX size, native library ABIs, and key native library names.
- [x] Decode and document manifest metadata and component declarations.
- [x] User authorized reconstruction from the existing APK; decompilation workflow added.
- [x] Inspect recovered Java sources, assets and resources; map screens, app flows and native integrations (`APP_RECONSTRUCTION_MAP.md`).
- [ ] Identify React Native version and native-module dependency versions.
- [ ] Choose a supported Android toolchain and Gradle/Android Gradle Plugin versions.
- [ ] Update obsolete Android APIs and dependencies.
- [ ] Review runtime permissions and scoped storage behavior.
- [ ] Review foreground/background services, notifications, and battery restrictions.
- [ ] Adapt layouts, edge-to-edge/insets, orientation, and different screen sizes.
- [ ] Validate networking, TLS, and cleartext traffic requirements if the app uses networking.
- [ ] Add reproducible Gradle build and GitHub Actions APK workflow.
- [ ] Test installation, launch, core features, upgrade path, and uninstall on Android 14, 15, and 16.
- [ ] Publish debug APK as a CI artifact; prepare signed release only with an explicitly configured signing key.

## Important constraints

- Do not overwrite or delete the original APK on `main`.
- Work on `android-modernization` until the adapted build is verified.
- Do not invent package metadata, SDK levels, permissions, or application behavior before inspecting the APK.
- A successful CI build is not proof of runtime compatibility; emulator/device testing is required.

## Current status

**Static recovery completed.** Apktool decoded the manifest/resources, JADX recovered 2,689 Java files, and the Metro bundle has been formatted and checked. The screen/navigation map, API paths, MQTT message IDs and native bridge contracts are documented in `APP_RECONSTRUCTION_MAP.md`. The JS bundle confirms React Native `0.56.0` and React `16.4.1`; exact npm package versions for the remaining native integrations still need confirmation. A clean React Native 0.89.1 project scaffold now exists in `modern/` (minSdk 24, compileSdk/targetSdk 36, app ID `com.gurobot`, version code 7). The debug build workflow is being validated; the UI is currently only a route-inventory shell.

## Next action

Implement the recovered screen/navigation structure and replace the old native bridge modules in `modern/`, then complete the Android 16 (API 36) debug build and functional tests. The original source APK remains unchanged on `main`. The decoded manifest has no explicit `uses-sdk` element, but Apktool metadata records minSdk 16 and targetSdk 26. Do not copy incompatible 32-bit native libraries into an ARM64 build. See `RECONSTRUCTION_NOTES.md` for the recovered architecture and security findings.
