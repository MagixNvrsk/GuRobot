# Decompiled APK metadata

- Package: `com.gurobot`
- Version code: `6`
- Version name: `1.0.1`
- Build flavor: `yunxigu_gurobot`
- minSdk (Apktool metadata): `not recovered`
- targetSdk (Apktool metadata): `not recovered`
- Note: the decoded manifest has no explicit `uses-sdk` element; values above come from Apktool's decoded APK metadata.
- Application class: `com.gurobot.MainApplication`

## Permissions

- `android.permission.ACCESS_FINE_LOCATION`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.ACCESS_WIFI_STATE`
- `android.permission.CHANGE_WIFI_STATE`
- `android.permission.INTERNET`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.READ_PHONE_STATE`
- `android.permission.RECORD_AUDIO`
- `android.permission.SYSTEM_ALERT_WINDOW`
- `android.permission.WAKE_LOCK`
- `android.permission.WRITE_EXTERNAL_STORAGE`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.gurobot.permission.C2D_MESSAGE`

## Application

- label: `@string/app_name`
- theme: `@style/AppTheme`
- allowBackup: `false`

### Activity declarations

- `com.gurobot.MainActivity` exported=`implicit`
- `com.facebook.react.devsupport.DevSettingsActivity` exported=`implicit`
- `com.masteratul.exceptionhandler.DefaultErrorScreen` exported=`implicit`
- `com.google.android.gms.common.api.GoogleApiActivity` exported=`false`

### Service declarations

- `com.gurobot.service.YxgFirebaseInstanceIDService` exported=`implicit`
- `com.gurobot.service.YxgFirebaseMessagingService` exported=`implicit`
- `com.google.firebase.messaging.FirebaseMessagingService` exported=`true`
- `com.google.android.gms.measurement.AppMeasurementService` exported=`false`
- `com.google.firebase.iid.FirebaseInstanceIdService` exported=`true`

### Receiver declarations

- `com.learnium.RNDeviceInfo.RNDeviceReceiver` exported=`true`
- `com.google.android.gms.measurement.AppMeasurementReceiver` exported=`implicit`
- `com.google.firebase.iid.FirebaseInstanceIdReceiver` exported=`true`
- `com.google.firebase.iid.FirebaseInstanceIdInternalReceiver` exported=`false`

### Provider declarations

- `android.support.v4.content.FileProvider` exported=`false`
- `com.google.firebase.provider.FirebaseInitProvider` exported=`false`
