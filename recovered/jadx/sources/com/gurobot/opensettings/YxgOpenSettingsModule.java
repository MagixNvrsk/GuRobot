package com.gurobot.opensettings;

import android.app.Activity;
import android.content.Intent;
import android.location.LocationManager;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes.dex */
public class YxgOpenSettingsModule extends ReactContextBaseJavaModule {
    private static final String PLUGIN_NAME = "YxgOpenSettings";

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return PLUGIN_NAME;
    }

    @ReactMethod
    public void openNetworkSettings(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            cb.invoke(false);
            return;
        }
        try {
            currentActivity.startActivity(new Intent("android.settings.SETTINGS"));
            cb.invoke(true);
        } catch (Exception e) {
            cb.invoke(e.getMessage());
        }
    }

    @ReactMethod
    public void openLocationSettings(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            cb.invoke(false);
            return;
        }
        try {
            currentActivity.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            cb.invoke(true);
        } catch (Exception e) {
            cb.invoke(e.getMessage());
        }
    }

    @ReactMethod
    public void openLocServiceEnable(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            cb.invoke(false);
            return;
        }
        try {
            LocationManager locationManager = (LocationManager) currentActivity.getSystemService(FirebaseAnalytics.Param.LOCATION);
            boolean gps = locationManager.isProviderEnabled("gps");
            boolean network = locationManager.isProviderEnabled("network");
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(gps || network);
            cb.invoke(objArr);
        } catch (Exception e) {
            cb.invoke(e.getMessage());
        }
    }

    public YxgOpenSettingsModule(ReactApplicationContext reactContext) {
        super(reactContext);
    }
}
