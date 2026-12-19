# GuRobot — modern Android adaptation

## Current repository state

- Default branch: `main`.
- The repository currently contains only `GuRobot_1.0.1_APKPure.apk` (about 14 MB).
- No Android source project, Gradle files, wrapper, manifest source, or CI workflow is present.
- The original APK is preserved unchanged on `main`.

## Goal

Restore or obtain the application's source project and produce a maintainable Android build compatible with modern Android devices (initial target: Android 14–16; final minimum/target SDK must be selected after inspecting the original app and its dependencies).

## Required discovery before implementation

1. Inspect the APK package name, version, minSdk, targetSdk, permissions, activities, services, receivers, native ABIs, and bundled libraries.
2. Launch and exercise the original APK on a modern Android emulator/device; record crashes, blocked permissions, background execution issues, and UI problems.
3. Determine whether source code is available from the original author/vendor or another trusted project location.
4. If source is unavailable, assess whether a legally and technically viable reconstruction is possible. Do not claim that decompilation restores the original maintainable source.

## Adaptation work (pending)

- [ ] Obtain original source project or approve a reconstruction approach.
- [ ] Record APK metadata and dependency inventory.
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

**Blocked pending source recovery or APK inspection.** The repository currently supplies only a prebuilt APK. No application code has been changed and no adapted APK has been built yet.
