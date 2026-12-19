package com.gurobot.http;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes.dex */
public class NativeHttpModule extends ReactContextBaseJavaModule {
    public NativeHttpModule(ReactApplicationContext reactContext) {
        super(reactContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeHttp";
    }

    @ReactMethod
    public void postHttp(String url, String json, final Callback cb) {
        try {
            Http http = new Http();
            http.startRequest(url, json, new Http.HttpCallback() { // from class: com.gurobot.http.NativeHttpModule.1
                @Override // com.gurobot.http.Http.HttpCallback
                public void onSuccess(String result) {
                    cb.invoke(0, result);
                }

                @Override // com.gurobot.http.Http.HttpCallback
                public void onFailed(int errCode, String errMsg) {
                    cb.invoke(Integer.valueOf(errCode), errMsg);
                }
            });
        } catch (Exception e) {
            cb.invoke(-1, e.getMessage());
        }
    }
}
