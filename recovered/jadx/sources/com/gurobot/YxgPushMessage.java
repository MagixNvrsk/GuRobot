package com.gurobot;

import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;

/* JADX INFO: loaded from: classes.dex */
public class YxgPushMessage {
    private static final String EVENT_NAME = "YxgMessage";
    private static final String TAG = "YxgPushMessage";
    public static ReactContext mReactContext;

    public static void sendPushMessage(WritableMap params) {
        if (mReactContext == null) {
            Log.e(TAG, "ReactContext is null");
        } else {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(EVENT_NAME, params);
        }
    }
}
