package com.facebook.react.modules.systeminfo;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AndroidInfoHelpers {
    private static final int DEBUG_SERVER_HOST_PORT = 8081;
    public static final String DEVICE_LOCALHOST = "localhost";
    public static final String EMULATOR_LOCALHOST = "10.0.2.2";
    public static final String GENYMOTION_LOCALHOST = "10.0.3.2";
    private static final int INSPECTOR_PROXY_PORT = 8082;

    private static boolean isRunningOnGenymotion() {
        return Build.FINGERPRINT.contains("vbox");
    }

    private static boolean isRunningOnStockEmulator() {
        return Build.FINGERPRINT.contains("generic");
    }

    public static String getServerHost() {
        return getServerIpAddress(DEBUG_SERVER_HOST_PORT);
    }

    public static String getInspectorProxyHost() {
        return getServerIpAddress(INSPECTOR_PROXY_PORT);
    }

    public static String getFriendlyDeviceName() {
        return isRunningOnGenymotion() ? Build.MODEL : Build.MODEL + " - " + Build.VERSION.RELEASE + " - API " + Build.VERSION.SDK_INT;
    }

    private static String getServerIpAddress(int port) {
        String ipAddress;
        if (isRunningOnGenymotion()) {
            ipAddress = GENYMOTION_LOCALHOST;
        } else if (isRunningOnStockEmulator()) {
            ipAddress = EMULATOR_LOCALHOST;
        } else {
            ipAddress = DEVICE_LOCALHOST;
        }
        return String.format(Locale.US, "%s:%d", ipAddress, Integer.valueOf(port));
    }
}
