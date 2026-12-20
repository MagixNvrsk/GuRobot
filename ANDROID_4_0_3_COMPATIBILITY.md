# Android 4.0.3 compatibility investigation

Date: 2026-12-20
Branch: `android-modernization`

## Executive summary

There are two separate targets and they must not be conflated:

1. **Original GuRobot 1.0.1 APK** — declares `minSdkVersion=16` (Android 4.1 / API 16) and `targetSdkVersion=26`. Android 4.0.3 is API 15, so Package Manager rejects the APK before app code starts. A test copy with only the minimum SDK lowered to 15 may install, but launch and feature compatibility are not yet established.
2. **Modern reconstruction under `modern/`** — currently uses React Native 0.89.1 and declares `minSdkVersion=24` in `modern/android/build.gradle` (Android 7.0). It is not a candidate for an API-15 manifest-only patch. Supporting Android 4.0.3 would require a separate legacy implementation/toolchain and major compatibility work.

## Verified original APK metadata

Source: `recovered/apktool/apktool.yml`

- Package: `com.gurobot`
- Version: `1.0.1`
- Version code: `6`
- Minimum SDK: `16` (Android 4.1)
- Target SDK: `26` (Android 8.0)

The decoded manifest includes legacy Android Support Library 26.1.0, Firebase/Google Play Services components, React Native classes and native modules. These dependencies and their runtime API calls must be checked before claiming API 15 compatibility.

## Verified modern reconstruction metadata

Sources:
- `modern/package.json`: React Native `0.89.1`
- `modern/android/build.gradle`: `minSdkVersion = 24`
- `modern/android/app/build.gradle`: app uses the root minSdk value.

This is Android 7.0+ and is intentionally not being lowered to API 15. React Native 0.89 and the current Android/Gradle toolchain are far newer than Android 4.0.3.

## Minimal experiment for the original APK

A separate experimental copy can be tested without modifying the archived original:

1. Rebuild the decoded APK with only `minSdkVersion=15`.
2. Sign the rebuilt APK with a test key (the original signature cannot be preserved after rebuilding).
3. Install on an actual Android 4.0.3 / API 15 device or emulator.
4. Record whether installation succeeds and capture the first launch failure, if any.
5. If it launches, test screens and native modules incrementally: account screens, network requests/TLS, Wi-Fi scanning/configuration, UDP discovery, audio playback/recording, and cloud content.

Important limitations:

- Changing only the minimum SDK metadata removes the Package Manager's first rejection; it does not add missing Android APIs or downgrade incompatible libraries.
- Re-signing changes the APK signature. It will not install as an update over a copy signed with a different key; uninstall the old copy first or use a distinct package name for the experiment.
- The APK's native libraries must be inspected for ABI compatibility with the test device. The device's CPU/ABI and Android release both matter.
- TLS/certificate support on Android 4.0.3 may prevent access to current HTTPS endpoints even if the UI launches. This must be tested separately.
- Google Play Services/Firebase components may be unavailable or incompatible on a device this old.
- The original APK contains an embedded shared app token; this does not solve TLS, API, or server compatibility.

## Native ABI inventory (decoded APK)

The decoded original APK contains a full React Native/native stack for:

- `armeabi-v7a` — includes `libreactnativejni.so`, `libjsc.so`, `libyoga.so`, `libfb.so`, `libfolly_json.so`, `libglog.so`, `libgnustl_shared.so`, `libimagepipeline.so`, `libprivatedata.so`, `librsjni.so`, and `libsound.so`.
- `x86` — corresponding full native stack is present.

The legacy `armeabi` directory contains only `libicu_common.so`, `libimagepipeline.so`, and `libsound.so`; it does **not** contain the React Native JNI/JSC/Yoga libraries. The `mips` directory is also partial. No `arm64-v8a` directory is present in this APK.

Implication: a 32-bit ARMv7 device is the most plausible old-device test target. An ARMv5/ARMv6-only device is unlikely to run the original React Native runtime because the required native runtime libraries are absent for generic `armeabi`. The actual device ABI must be checked before interpreting an installation or launch failure.

## Decision

Do not change the archived original APK or the modern reconstruction's minimum SDK in place. First create a reproducible, separately named patched test APK from the decoded original and test it on API 15. If it fails, fix only the concrete blocker demonstrated by logs. Maintain the modern app as a separate Android 7.0+ line unless the user explicitly requests a dedicated legacy rewrite.

## Status

- [x] Confirm original APK minSdk 16 / targetSdk 26.
- [x] Confirm modern reconstruction minSdk 24 / React Native 0.89.1.
- [ ] Inspect original DEX/native libraries for API-16-only calls and ABI requirements.
- [ ] Build a separately signed API-15 experimental APK.
- [ ] Test installation and first launch on Android 4.0.3.
- [ ] Test network/TLS and provisioning paths on the old device.
