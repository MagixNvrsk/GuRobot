# GuRobot — modern Android reconstruction

This is the new maintainable project generated from the recovered APK baseline.

## Project configuration

- Android application ID: com.gurobot
- React Native: 0.89.1
- React: 19.3.0
- minSdk: 24
- compileSdk / targetSdk: 36 (Android 16 stable)
- Version code/name: 7 / 1.1.0
- JavaScript engine: Hermes
- Native architecture: New Architecture enabled
- ABIs configured by the template: armeabi-v7a, arm64-v8a, x86, x86_64

## Current state

The initial App.tsx is a navigation/route inventory shell showing the recovered Home, Voicemail and Device tabs. It is not yet a full implementation of the original app. The original bundle and the detailed reconstruction map are kept separately at repository root.

See [RECONSTRUCTION_STATUS.md](RECONSTRUCTION_STATUS.md) and [APP_RECONSTRUCTION_MAP.md](../APP_RECONSTRUCTION_MAP.md).

## Local build

From this directory:

```bash
npm install
npm run android
```

For a standalone debug APK:

```bash
cd android
./gradlew assembleDebug
```

The GitHub Actions workflow builds and uploads the debug APK as an artifact.
