# Original GuRobot 1.0.1 — Android 4.0.3 experiment

Branch: `original-1.0.1-android-4.0.3`

This branch isolates a minimal compatibility experiment for the original
`GuRobot_1.0.1_APKPure.apk`. It does not change `main` or
`android-modernization`.

## Experiment design

- Source APK: repository-root `GuRobot_1.0.1_APKPure.apk`.
- Recovered Apktool project: `recovered/apktool/`.
- Manifest metadata change in the temporary build: `minSdkVersion 16 → 15`.
- The recovered resource tree contains one JPEG image stored with a `.png` filename. The build script converts that image to a valid PNG in its temporary copy only, because Apktool cannot rebuild the mislabeled file; the checked-in source tree and original APK remain untouched.
- `targetSdkVersion 26` remains unchanged.
- The checked-in decoded project and original APK are never edited by the build
  script; the workflow copies the decoded project into a temporary directory.
- Output is separately signed with a disposable test key. The signature is
  therefore different from the original APK signature.
- Artifact name: `GuRobot-1.0.1-android-4.0.3-test`.

## Build

GitHub Actions workflow: `.github/workflows/build-original-api15.yml`.
It runs on pushes to this branch when the build inputs change, and can also be
started manually with **Actions → Build original GuRobot 1.0.1 API-15 test APK
→ Run workflow**.

The build verifies that the final APK reports min SDK 15 and target SDK 26,
then verifies its APK signature. A successful CI build proves packaging and
metadata only; it does not prove installation or runtime compatibility.

## Huawei MediaPad 7 Lite test

Before interpreting the result, record the exact model and device software:

1. Settings → About tablet: model number and Android version.
2. Settings → About tablet → Status (or Hardware information): CPU/processor
   details if available.
3. Enable USB debugging if ADB testing is practical.

Install the test APK only after preserving any existing app data. Because the
test build is re-signed, it cannot update the original app in place. If the
original app is installed under the same package name, uninstalling it may
remove its local data; back up anything important first. The test APK retains
the original package name `com.gurobot`.

Capture:
- whether Package Installer accepts the APK;
- whether the launcher icon appears;
- whether the app reaches its first screen or crashes;
- `adb logcat -d` output immediately after a failure, if ADB is available.

Do not enter real account passwords or Wi-Fi credentials during initial
compatibility tests. Redact personal data before sharing logs.

## Current limitations

A successful API-15 install does not guarantee that React Native, native
libraries, Firebase/Google Play Services, TLS, or device provisioning work on
Android 4.0.3. Those are separate test gates. In particular, verify the tablet's
CPU ABI: the original APK has a complete native React Native stack for
`armeabi-v7a` and `x86`, but only a partial `armeabi` set and no
`arm64-v8a` libraries.

## Status

- [x] Created an isolated experiment branch from `android-modernization`.
- [x] Confirmed original APK and decoded Apktool project are present in repo.
- [x] Added a reproducible isolated API-15 build script.
- [x] Added CI packaging and APK metadata/signature verification.
- [x] Identified and handled the mislabeled JPEG resource in the temporary build copy.
- [ ] CI build completed successfully.
- [ ] APK installed on Huawei MediaPad 7 Lite.
- [ ] First launch verified.
- [ ] Core screens and network/native features tested.
