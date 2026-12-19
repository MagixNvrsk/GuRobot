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

1. Run the repository workflow `.github/workflows/inspect-apk.yml` to obtain AAPT's decoded badging, permission list, and manifest tree.
2. Use the resulting package/version/SDK/component metadata to identify the original app and search for a legitimate source distribution.
3. Identify the exact React Native and native-module versions from DEX metadata and dependency/resource fingerprints.
4. Only then choose between restoring the original project and a documented clean-room reconstruction.
5. Build and test ARM64 and supported 32-bit variants on Android 14–16. Verify app behavior, not just installation.

## Limitations

This report does not claim the APK runs on Android 14, 15, or 16. No emulator/device launch, network/API exercise, signing validation, or functional test has yet been performed.
