# GuRobot 1.0.1 APK — static inventory

This report describes the binary stored at `main/GuRobot_1.0.1_APKPure.apk`. It is a container-level inspection only; it is not a full Android manifest decode, DEX decompilation, malware assessment, or runtime test.

## Artifact

| Property | Result |
|---|---:|
| File | `GuRobot_1.0.1_APKPure.apk` |
| Size | 14,706,720 bytes |
| ZIP entries | 768 |
| DEX files | 1 |
| DEX uncompressed size | 6,495,556 bytes |
| Android binary manifest | Present, 10,536 bytes uncompressed |
| Resource table | Present, 437,728 bytes |

## Native ABI inventory

| ABI directory | Native libraries | Assessment |
|---|---:|---|
| `armeabi-v7a` | 14 | Full-looking application native set |
| `x86` | 14 | Full-looking application native set |
| `armeabi` | 3 | Partial legacy set |
| `mips` | 3 | Partial obsolete set |
| `arm64-v8a` | 0 | Not present |
| `x86_64` | 0 | Not present |

The 14-library sets in `armeabi-v7a` and `x86` are:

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

The partial `armeabi` set contains `libicu_common.so`, `libimagepipeline.so`, and `libsound.so`. The partial `mips` set contains `libRSSupport.so`, `librsjni.so`, and `libsound.so`.

## What this tells us

- The library names strongly suggest a React Native application using JavaScriptCore (JSC), Yoga layout, and Facebook/React Native native infrastructure.
- This is evidence for the framework family, not a confirmed React Native version.
- There is no 64-bit ABI payload. This is a material compatibility limitation for current Android devices that do not support 32-bit apps. It also prevents treating this APK as a ready-to-publish modern Play Store build.
- The legacy `mips` payload is not useful for modern Android device support.
- Rebuilding for ARM64 requires the original native-module sources or replacement libraries that are ABI-compatible; copying or renaming 32-bit .so files cannot solve this.
- The DEX and binary manifest still need semantic inspection to establish package metadata, SDK levels, permissions, components, and app-specific dependencies.

## Next technical steps

1. Inspect the formatted JavaScript bundle and recover screen/navigation/business-flow structure.
2. Establish the exact React Native and third-party package versions; the native package registrations are known, but their original Gradle/npm versions are not yet confirmed.
3. Reconstruct a Gradle project and modern implementations of custom native modules.
4. Replace/rebuild native dependencies for arm64-v8a and x86_64.
5. Build and test on supported current Android versions, then compare core workflows against the original APK.

## Limitations

This report does not claim the APK runs on Android 14, 15, or 16. No emulator/device launch, network/API exercise, signing validation, or functional test has yet been performed.

## Decompilation results (2026-12-19)

A reproducible workflow now decodes the APK using Apktool and JADX. The recovered files are preserved under `recovered/` on branch `android-modernization`.

- Package: `com.gurobot`
- Version: `1.0.1`, version code `6`
- Build flavor: `yunxigu_gurobot`
- Application class: `com.gurobot.MainApplication`
- Launcher activity: `com.gurobot.MainActivity`
- React Native root component: `gurobot`
- Platform build metadata: Android API/build platform 26, name 8.0.0.
- The decoded manifest has no explicit `uses-sdk` element; Apktool's `apktool.yml` records minSdk 16 and targetSdk 26. Platform build metadata is API 26 / Android 8.0.0.
- JADX produced 2,689 Java source files.
- Apktool decoded the Android manifest, resources and assets. The application JavaScript bundle is `assets/index.android.bundle` (1,934,240 bytes).

The React Native host registers standard modules for device information, i18n, filesystem, network information, audio/sound, vector icons, gradients, blur, splash screen, and exception handling. It also registers custom packages for settings, UDP, utilities, HTTP and Wi-Fi scanning.

### Important findings

- The custom HTTP client uses a trust manager whose certificate-validation methods are empty. This disables TLS certificate validation and must not be copied into a reconstructed app.
- Wi-Fi scanning relies on legacy `WifiManager.startScan()` and scan-result broadcasts.
- UDP uses a manually managed thread and `DatagramSocket`.
- Sound provisioning calls JNI `AudioSound.initSound()` from the bundled `libsound.so`.
- The app uses legacy Firebase Instance ID / messaging services.
- Storage and APK installation flows use pre-scoped-storage and legacy VIEW-intent patterns.
- No arm64-v8a or x86_64 native libraries exist in the original APK.

Detailed architecture and modernization plan: [RECONSTRUCTION_NOTES.md](RECONSTRUCTION_NOTES.md).

Static recovery is complete and a fresh React Native 0.89.1 Gradle project scaffold now exists under `modern/` (minSdk 24, targetSdk 36, app ID `com.gurobot`). The initial UI is only a route-inventory shell; the first CI debug build is being validated. No modern-device runtime test has been completed.
