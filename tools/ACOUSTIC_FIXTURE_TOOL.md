# GuRobot Acoustic Fixture Tool

This is a separate diagnostic Android application. It is not part of the modern
GuRobot production APK and must never be merged into that application's runtime.

## Purpose

Invoke the original JNI method from the original ARMv7 native library:

- Java class: `com.gurobot.AudioSound`
- Native method: `initSound(String ssid, String password, String outputPath)`
- Library: original `libsound.so`
- C++ runtime: original `libgnustl_shared.so`

The package, class, method name, and argument order intentionally match the
recovered original APK contract.

## Safety

The app has no credential-entry UI. It uses only these fixed dummy values:

- SSID: `GUROBOT_FIXTURE`
- Password: `fixture-pass-1234`

The original native library is known to log its input strings, so using real
Wi-Fi credentials here would expose them in Android logs. Never change the
fixture to use a real network password. The generated WAV is not played
automatically and is not sent to the robot.

## Android compatibility

The diagnostic app now uses Java (not Kotlin), declares `minSdkVersion 24` (Android 7.0) and `targetSdkVersion 36`, and packages
only the original ARMv7 codec and its C++ runtime. It is intended for modern
Android devices and is not designed for Android 4.0.3. The original JNI library
still requires a compatible 32-bit ARM userspace; an ARM64-only device without
32-bit app support cannot run this fixture.

This APK is independent of the modern React Native app's minSdk 24 and does
not add the old native library to the production APK.

## Build

From `modern/android`:

```bash
./gradlew :acoustic-fixture:assembleDebug
```

The APK targets Android 7.0+ (API 24+) and packages ARMv7 native libraries only.

## Output

Tap **Создать эталонный WAV**. The app writes
`gurobot-native-fixture.wav` into its app-private external files directory,
then displays the absolute path, byte length, and SHA-256 digest. The file
can be copied from the device with:

```bash
adb pull /sdcard/Android/data/com.gurobot.acousticfixture/files/gurobot-native-fixture.wav .
```

If the device uses a different external-storage mount path, use the exact path
shown by the app.

## Validation boundary

A successful APK build proves only that the diagnostic app packages. A
successful fixture run on a compatible ARMv7 device proves that the original
JNI method executed and wrote a WAV. The WAV must still be inspected and
compared sample-for-sample against the modern encoder. A physical GU101
acceptance test remains a separate requirement.
