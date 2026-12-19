package com.learnium.RNDeviceInfo;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.UiModeManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.os.EnvironmentCompat;
import android.telephony.TelephonyManager;
import android.text.format.DateFormat;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.google.android.gms.iid.InstanceID;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.math.BigInteger;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class RNDeviceModule extends ReactContextBaseJavaModule {
    DeviceType deviceType;
    ReactApplicationContext reactContext;
    WifiInfo wifiInfo;

    public RNDeviceModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.reactContext = reactContext;
        this.deviceType = getDeviceType(reactContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNDeviceInfo";
    }

    private WifiInfo getWifiInfo() {
        if (this.wifiInfo == null) {
            WifiManager manager = (WifiManager) this.reactContext.getApplicationContext().getSystemService("wifi");
            this.wifiInfo = manager.getConnectionInfo();
        }
        return this.wifiInfo;
    }

    private String getCurrentLanguage() {
        Locale current;
        if (Build.VERSION.SDK_INT >= 24) {
            current = getReactApplicationContext().getResources().getConfiguration().getLocales().get(0);
        } else {
            current = getReactApplicationContext().getResources().getConfiguration().locale;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return current.toLanguageTag();
        }
        StringBuilder builder = new StringBuilder();
        builder.append(current.getLanguage());
        if (current.getCountry() != null) {
            builder.append("-");
            builder.append(current.getCountry());
        }
        return builder.toString();
    }

    private String getCurrentCountry() {
        Locale current;
        if (Build.VERSION.SDK_INT >= 24) {
            current = getReactApplicationContext().getResources().getConfiguration().getLocales().get(0);
        } else {
            current = getReactApplicationContext().getResources().getConfiguration().locale;
        }
        return current.getCountry();
    }

    private Boolean isEmulator() {
        return Boolean.valueOf(Build.FINGERPRINT.startsWith("generic") || Build.FINGERPRINT.startsWith(EnvironmentCompat.MEDIA_UNKNOWN) || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MODEL.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT));
    }

    private Boolean isTablet() {
        return Boolean.valueOf(this.deviceType == DeviceType.TABLET);
    }

    private static DeviceType getDeviceType(ReactApplicationContext reactContext) {
        if (reactContext.getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
            return DeviceType.TV;
        }
        UiModeManager uiManager = (UiModeManager) reactContext.getSystemService("uimode");
        if (uiManager != null && uiManager.getCurrentModeType() == 4) {
            return DeviceType.TV;
        }
        WindowManager windowManager = (WindowManager) reactContext.getSystemService("window");
        if (windowManager == null) {
            return DeviceType.UNKNOWN;
        }
        DisplayMetrics metrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealMetrics(metrics);
        } else {
            windowManager.getDefaultDisplay().getMetrics(metrics);
        }
        double widthInches = ((double) metrics.widthPixels) / ((double) metrics.xdpi);
        double heightInches = ((double) metrics.heightPixels) / ((double) metrics.ydpi);
        double diagonalSizeInches = Math.sqrt(Math.pow(widthInches, 2.0d) + Math.pow(heightInches, 2.0d));
        if (diagonalSizeInches >= 3.0d && diagonalSizeInches <= 6.9d) {
            return DeviceType.HANDSET;
        }
        if (diagonalSizeInches > 6.9d && diagonalSizeInches <= 18.0d) {
            return DeviceType.TABLET;
        }
        return DeviceType.UNKNOWN;
    }

    private float fontScale() {
        return getReactApplicationContext().getResources().getConfiguration().fontScale;
    }

    private Boolean is24Hour() {
        return Boolean.valueOf(DateFormat.is24HourFormat(this.reactContext.getApplicationContext()));
    }

    @ReactMethod
    public void isPinOrFingerprintSet(Callback callback) {
        KeyguardManager keyguardManager = (KeyguardManager) this.reactContext.getApplicationContext().getSystemService("keyguard");
        callback.invoke(Boolean.valueOf(keyguardManager.isKeyguardSecure()));
    }

    @ReactMethod
    public void getIpAddress(Promise p) {
        String ipAddress = Formatter.formatIpAddress(getWifiInfo().getIpAddress());
        p.resolve(ipAddress);
    }

    @ReactMethod
    public void getMacAddress(Promise p) {
        String macAddress = getWifiInfo().getMacAddress();
        int res = this.reactContext.checkCallingOrSelfPermission("android.permission.INTERNET");
        if (res == 0) {
            try {
                List<NetworkInterface> all = Collections.list(NetworkInterface.getNetworkInterfaces());
                for (NetworkInterface nif : all) {
                    if (nif.getName().equalsIgnoreCase("wlan0")) {
                        byte[] macBytes = nif.getHardwareAddress();
                        if (macBytes == null) {
                            macAddress = "";
                        } else {
                            StringBuilder res1 = new StringBuilder();
                            for (byte b : macBytes) {
                                res1.append(String.format("%02X:", Byte.valueOf(b)));
                            }
                            if (res1.length() > 0) {
                                res1.deleteCharAt(res1.length() - 1);
                            }
                            macAddress = res1.toString();
                        }
                    }
                }
            } catch (Exception e) {
            }
        }
        p.resolve(macAddress);
    }

    @ReactMethod
    public String getCarrier() {
        TelephonyManager telMgr = (TelephonyManager) this.reactContext.getSystemService("phone");
        return telMgr.getNetworkOperatorName();
    }

    @ReactMethod
    public BigInteger getTotalDiskCapacity() {
        try {
            StatFs root = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            return BigInteger.valueOf(root.getBlockCount()).multiply(BigInteger.valueOf(root.getBlockSize()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @ReactMethod
    public BigInteger getFreeDiskStorage() {
        try {
            StatFs external = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            return BigInteger.valueOf(external.getAvailableBlocks()).multiply(BigInteger.valueOf(external.getBlockSize()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @ReactMethod
    public void getBatteryLevel(Promise p) {
        Intent batteryIntent = this.reactContext.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int level = batteryIntent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
        int scale = batteryIntent.getIntExtra("scale", -1);
        float batteryLevel = level / scale;
        p.resolve(Float.valueOf(batteryLevel));
    }

    @ReactMethod
    public void isAirPlaneMode(Promise p) {
        boolean isAirPlaneMode = true;
        if (Build.VERSION.SDK_INT < 17) {
            if (Settings.System.getInt(this.reactContext.getContentResolver(), "airplane_mode_on", 0) == 0) {
                isAirPlaneMode = false;
            }
        } else if (Settings.Global.getInt(this.reactContext.getContentResolver(), "airplane_mode_on", 0) == 0) {
            isAirPlaneMode = false;
        }
        p.resolve(Boolean.valueOf(isAirPlaneMode));
    }

    public String getInstallReferrer() {
        SharedPreferences sharedPref = getReactApplicationContext().getSharedPreferences("react-native-device-info", 0);
        return sharedPref.getString("installReferrer", null);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        HashMap<String, Object> constants = new HashMap<>();
        PackageManager packageManager = this.reactContext.getPackageManager();
        String packageName = this.reactContext.getPackageName();
        constants.put("appVersion", "not available");
        constants.put("appName", "not available");
        constants.put("buildVersion", "not available");
        constants.put("buildNumber", 0);
        try {
            packageManager.getPackageInfo(packageName, 0);
            PackageInfo info = packageManager.getPackageInfo(packageName, 0);
            String applicationName = this.reactContext.getApplicationInfo().loadLabel(this.reactContext.getPackageManager()).toString();
            constants.put("appVersion", info.versionName);
            constants.put("buildNumber", Integer.valueOf(info.versionCode));
            constants.put("firstInstallTime", Long.valueOf(info.firstInstallTime));
            constants.put("lastUpdateTime", Long.valueOf(info.lastUpdateTime));
            constants.put("appName", applicationName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        String deviceName = "Unknown";
        int res = this.reactContext.checkCallingOrSelfPermission("android.permission.BLUETOOTH");
        if (res == 0) {
            try {
                BluetoothAdapter myDevice = BluetoothAdapter.getDefaultAdapter();
                if (myDevice != null) {
                    deviceName = myDevice.getName();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            if (Class.forName("com.google.android.gms.iid.InstanceID") != null) {
                constants.put("instanceId", InstanceID.getInstance(this.reactContext).getId());
            }
        } catch (ClassNotFoundException e3) {
            constants.put("instanceId", "N/A: Add com.google.android.gms:play-services-gcm to your project.");
        }
        constants.put("serialNumber", Build.SERIAL);
        constants.put("deviceName", deviceName);
        constants.put("systemName", "Android");
        constants.put("systemVersion", Build.VERSION.RELEASE);
        constants.put("model", Build.MODEL);
        constants.put("brand", Build.BRAND);
        constants.put("deviceId", Build.BOARD);
        constants.put("apiLevel", Integer.valueOf(Build.VERSION.SDK_INT));
        constants.put("deviceLocale", getCurrentLanguage());
        constants.put("deviceCountry", getCurrentCountry());
        constants.put("uniqueId", Settings.Secure.getString(this.reactContext.getContentResolver(), "android_id"));
        constants.put("systemManufacturer", Build.MANUFACTURER);
        constants.put("bundleId", packageName);
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                constants.put("userAgent", WebSettings.getDefaultUserAgent(this.reactContext));
            } catch (RuntimeException e4) {
                constants.put("userAgent", System.getProperty("http.agent"));
            }
        }
        constants.put("timezone", TimeZone.getDefault().getID());
        constants.put("isEmulator", isEmulator());
        constants.put("isTablet", isTablet());
        constants.put("fontScale", Float.valueOf(fontScale()));
        constants.put("is24Hour", is24Hour());
        if (getCurrentActivity() != null && (getCurrentActivity().checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 || getCurrentActivity().checkCallingOrSelfPermission("android.permission.READ_SMS") == 0 || getCurrentActivity().checkCallingOrSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0)) {
            TelephonyManager telMgr = (TelephonyManager) this.reactContext.getApplicationContext().getSystemService("phone");
            constants.put("phoneNumber", telMgr.getLine1Number());
        }
        constants.put("carrier", getCarrier());
        constants.put("totalDiskCapacity", getTotalDiskCapacity());
        constants.put("freeDiskStorage", getFreeDiskStorage());
        constants.put("installReferrer", getInstallReferrer());
        Runtime rt = Runtime.getRuntime();
        constants.put("maxMemory", Long.valueOf(rt.maxMemory()));
        ActivityManager actMgr = (ActivityManager) this.reactContext.getSystemService("activity");
        ActivityManager.MemoryInfo memInfo = new ActivityManager.MemoryInfo();
        actMgr.getMemoryInfo(memInfo);
        constants.put("totalMemory", Long.valueOf(memInfo.totalMem));
        constants.put("deviceType", this.deviceType.getValue());
        return constants;
    }
}
