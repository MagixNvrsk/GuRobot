package com.gurobot.wifi;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import com.alibaba.fastjson.JSON;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class YxgWifiListModule extends ReactContextBaseJavaModule {
    private static final String PLUGIN_NAME = "YxgWifiList";
    private BroadcastReceiver mBroadcastReceiver;
    private List<ScanResult> mScanResults;
    private WifiManager mWifiManager;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return PLUGIN_NAME;
    }

    public YxgWifiListModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.gurobot.wifi.YxgWifiListModule.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                List<ScanResult> scanResults;
                if (YxgWifiListModule.this.mWifiManager == null) {
                    YxgWifiListModule.this.mWifiManager = (WifiManager) context.getSystemService("wifi");
                }
                if (intent.getAction().equals("android.net.wifi.SCAN_RESULTS") && (scanResults = YxgWifiListModule.this.mWifiManager.getScanResults()) != null) {
                    YxgWifiListModule.this.mScanResults = scanResults;
                }
            }
        };
    }

    @ReactMethod
    public void registerReceiver(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        IntentFilter filter = new IntentFilter("android.net.wifi.SCAN_RESULTS");
        currentActivity.registerReceiver(this.mBroadcastReceiver, filter);
        cb.invoke(true);
    }

    @ReactMethod
    public void unregisterReceiver(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        currentActivity.unregisterReceiver(this.mBroadcastReceiver);
        if (this.mScanResults != null) {
            this.mScanResults.clear();
        }
        cb.invoke(true);
    }

    @ReactMethod
    public void getWifiList(Callback cb) {
        Activity currentActivity = getCurrentActivity();
        if (this.mWifiManager == null) {
            this.mWifiManager = (WifiManager) currentActivity.getApplicationContext().getSystemService("wifi");
        }
        this.mWifiManager.startScan();
        try {
            try {
                Thread.sleep(2000L);
                String wifiJson = "";
                if (this.mScanResults != null) {
                    wifiJson = JSON.toJSONString(this.mScanResults);
                }
                cb.invoke(wifiJson);
            } catch (InterruptedException e) {
                e.printStackTrace();
                String wifiJson2 = "";
                if (this.mScanResults != null) {
                    wifiJson2 = JSON.toJSONString(this.mScanResults);
                }
                cb.invoke(wifiJson2);
            }
        } catch (Throwable th) {
            String wifiJson3 = this.mScanResults != null ? JSON.toJSONString(this.mScanResults) : "";
            cb.invoke(wifiJson3);
            throw th;
        }
    }
}
