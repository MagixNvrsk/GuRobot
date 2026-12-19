# GuRobot APK reconstruction notes

## Source of truth

- Original artifact: `GuRobot_1.0.1_APKPure.apk`
- Package: `com.gurobot`
- Application version: `1.0.1` (version code `6`)
- Build flavor: `yunxigu_gurobot`
- Application class: `com.gurobot.MainApplication`
- Launcher activity: `com.gurobot.MainActivity`
- React Native root component name: `gurobot`
- Android platform build metadata: build platform `26`, name `8.0.0` (Android 8.0-era toolchain)
- Decoded manifest has no explicit `<uses-sdk>` element, but Apktool's decoded `apktool.yml` records minSdk 16 and targetSdk 26. Platform build metadata is API 26 / Android 8.0.0. These are distinct fields.
- Recovered source snapshot: 2,689 Java files across JADX source/resource outputs (2,658 in `sources/`), Apktool-decoded resources/manifest, and a readable Prettier-formatted Metro bundle.

## Recovered application architecture

The APK is a React Native application. `MainApplication` registers the standard React Native package and the following native integrations:

- `RNI18nPackage`
- `RNDeviceInfo`
- `ReactNativeExceptionHandlerPackage`
- `SplashScreenReactPackage`
- `RNSoundPackage`
- `ReactNativeAudioPackage`
- `RNFSPackage`
- `RNNetworkInfoPackage`
- `LinearGradientPackage`
- `VectorIconsPackage`
- `BlurViewPackage`
- `YxgOpenSettingsPackage` (custom)
- `YxgUdpManagerPackage` (custom)
- `YxgToolsPackage` (custom)
- `NativeHttpPackage` (custom)
- `YxgWifiListPackage` (custom)

The application is not a simple WebView. The JavaScript bundle drives the UI and business flow, while custom Java/native modules expose Android-specific functions.

## Confirmed native behavior

- Wi-Fi scanning via `WifiManager.startScan()`, a scan-results broadcast receiver, and JSON serialization.
- UDP server: binds a DatagramSocket to a supplied port, receives datagrams, and emits `YxgReceiveUdpData` events to JavaScript.
- Custom HTTP POST bridge: sends JSON using OkHttp with five-second connect/read timeouts.
- System settings intents: opens general network/system settings and location settings; checks whether GPS/network location providers are enabled.
- Device/application utilities: stores login state and device UUID, reads Firebase device token, exposes product flavor, exits the app, and launches an APK installation intent using FileProvider on Android 7+.
- Acoustic provisioning: JNI method `AudioSound.initSound(ssid, password, path)` loads `libsound.so` and writes/creates `Download/sound.wav`.
- Firebase Cloud Messaging: handles voice and invitation messages; when the app is foregrounded, invite data is sent into React Native as `YxgMessage`.
- Main activity uses a splash screen, portrait orientation, and custom status/navigation bar handling.

## High-priority modernization findings

1. **TLS validation is disabled in the original custom HTTP bridge.** `X509TrustManagerImpl.checkServerTrusted()` and `checkClientTrusted()` are empty. The reconstructed implementation must use normal platform trust validation and hostname verification. Do not carry this behavior forward.
2. **Legacy storage access:** the APK requests READ/WRITE external storage and writes to the public Download directory. Modern Android requires a scoped-storage redesign (MediaStore or app-specific storage depending on the intended sharing behavior).
3. **Wi-Fi scan restrictions:** background/foreground scan throttling, location permission requirements, and Android version differences must be handled explicitly. The old synchronous sleep-based callback should be replaced by asynchronous state/event handling.
4. **UDP lifecycle:** the current native module starts an unmanaged thread and uses a mutable cancellation flag. The replacement needs deterministic socket shutdown, thread/executor ownership, error events, and lifecycle cleanup.
5. **Firebase components are from the legacy Instance ID / messaging API generation.** Replace them with supported Firebase Messaging APIs and notification channels while preserving message payload semantics.
6. **APK installation:** modern package installation requires PackageInstaller flows and user-granted unknown-source permission; legacy VIEW intents are not sufficient.
7. **Native ABI gap:** original bundled native libraries have no arm64-v8a or x86_64 payload. Every retained native module must be rebuilt or replaced with 64-bit-capable versions; 32-bit libraries cannot be renamed or reused as 64-bit libraries.
8. **Credentials/configuration:** Firebase/Google service identifiers and an API key are embedded in decoded resources, as is common in APKs. Do not copy these values into new source files or logs. Verify ownership and restrictions, rotate/restrict exposed keys where appropriate, and use app-specific Firebase configuration.
9. **Manifest compatibility:** the decoded manifest has no explicit uses-sdk declaration, but Apktool metadata records minSdk 16 and targetSdk 26. The modernization build must raise targetSdk after API compatibility work.

## JavaScript reconstruction findings

- The bundle embeds `reactNativeVersion = { major: 0, minor: 56, patch: 0 }`, confirming React Native `0.56.0`; the bundled React runtime reports `16.4.1`.
- Readable bundle and screen/API map: [APP_RECONSTRUCTION_MAP.md](APP_RECONSTRUCTION_MAP.md).
- The main tabs are Home, Voicemail and Device. The bundle registers screens for albums/stories, Wi-Fi setup, device binding, sound/voice binding, OTA upgrades, family sharing, voice recordings, alarms, child lock, language and region selection, and messaging.
- The API surface and MQTT message identifiers have been enumerated from the bundle. This is enough to start building service-contract tests, but payload schemas/topics still require full call-site tracing and backend verification.
- The bundle contains a static API access token. It is not reproduced in the notes or new code; treat it as exposed and rotate/revoke it before rebuilding.

## Reconstruction strategy

1. Preserve `recovered/apktool` and `recovered/jadx` as forensic outputs; do not edit them as if they were original source.
2. Recover and inspect the JavaScript bundle, identify the root component, screens, navigation, API endpoints, persistent state, and native bridge call sites.
3. Build a clean, reproducible React Native Android project around the verified JavaScript behavior and a supported React Native version. Do not copy all decompiled third-party Java sources blindly into the app module.
4. Reimplement custom native modules one by one with modern Android APIs, tests, and explicit JS contracts.
5. Replace obsolete third-party packages and rebuild all retained native code for arm64-v8a (and x86_64 for emulator testing).
6. Add Gradle wrapper, dependency locking/version catalog as appropriate, CI build, static checks, and emulator smoke tests.
7. Compare screens and critical workflows against the original APK before calling the reconstruction complete.

## Current status

- [x] Apktool resource and manifest decode.
- [x] JADX DEX decompilation (2,689 Java files).
- [x] Initial application metadata and native module inventory.
- [x] User authorization to reconstruct from the APK.
- [x] Readable JavaScript bundle recovery and initial navigation/API/native-bridge map.
- [ ] Determine React Native and third-party package versions.
- [x] Generate a clean React Native 0.89.1 project scaffold with package com.gurobot, minSdk 24, compileSdk/targetSdk 36, Hermes and New Architecture.
- [ ] Implement the recovered screens and modern native module replacements.
- [ ] Complete CI debug build and test on current Android versions and 64-bit ABIs.
