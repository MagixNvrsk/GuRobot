package com.gurobot.tool;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.v4.content.FileProvider;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.gurobot.AudioSound;
import com.gurobot.service.YxgFirebaseMessagingService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class YxgToolsModule extends ReactContextBaseJavaModule {
    private static final String PLUGIN_NAME = "YxgTools";

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return PLUGIN_NAME;
    }

    @ReactMethod
    public void exit(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            try {
                currentActivity.finish();
            } catch (Exception e) {
                cb.invoke(e.getMessage());
                return;
            }
        }
        System.exit(0);
        cb.invoke(true);
    }

    @ReactMethod
    public void setLoginStatus(boolean isLogin, Callback cb) {
        try {
            SpUtils.putBoolean("login_status", isLogin);
            cb.invoke(true);
        } catch (Exception e) {
            cb.invoke(false);
        }
    }

    @ReactMethod
    public void getDeviceToken(Callback cb) {
        try {
            String refreshedToken = SpUtils.getString("device_token", "");
            cb.invoke(refreshedToken);
        } catch (Exception e) {
            cb.invoke("");
        }
    }

    @ReactMethod
    public void setDeviceUuid(String uuid, Callback cb) {
        try {
            SpUtils.putString("device_uuid", uuid);
            cb.invoke(true);
        } catch (Exception e) {
            cb.invoke(false);
        }
    }

    @ReactMethod
    public void initSound(String ssid, String password, Callback cb) {
        try {
            AudioSound audioSound = new AudioSound();
            String soundFilePath = FileManager.getApkDownExternalStoragePath();
            Log.d(YxgFirebaseMessagingService.TAG, "soundFilePath:" + soundFilePath);
            audioSound.initSound(ssid, password, soundFilePath);
            File file = new File(soundFilePath);
            if (file.exists()) {
                Log.d(YxgFirebaseMessagingService.TAG, "文件大小:" + file.length());
                cb.invoke(soundFilePath);
            } else {
                Log.e(YxgFirebaseMessagingService.TAG, "文件不存在");
                cb.invoke("");
            }
        } catch (Exception e) {
            cb.invoke("");
        }
    }

    @ReactMethod
    public void installApk(String filePath) {
        try {
            File targetFile = new File(filePath);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            Activity currentActivity = getCurrentActivity();
            if (Build.VERSION.SDK_INT >= 24) {
                intent.setFlags(1);
                Uri contentUri = FileProvider.getUriForFile(currentActivity.getBaseContext(), "com.gurobot.fileprovider", targetFile);
                intent.setDataAndType(contentUri, "application/vnd.android.package-archive");
            } else {
                intent.setDataAndType(Uri.fromFile(targetFile), "application/vnd.android.package-archive");
            }
            currentActivity.startActivity(intent);
        } catch (Exception e) {
            Log.d("cyan", "installApk err:" + e.getMessage());
        }
    }

    @ReactMethod
    public void getProduct(Callback cb) {
        try {
            String product = SpUtils.getString("product", "");
            cb.invoke(product);
        } catch (Exception e) {
            cb.invoke("");
        }
    }

    public YxgToolsModule(ReactApplicationContext reactContext) {
        super(reactContext);
    }
}
