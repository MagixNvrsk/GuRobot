package com.learnium.RNDeviceInfo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class RNDeviceReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action.equals("com.android.vending.INSTALL_REFERRER")) {
            SharedPreferences sharedPref = context.getSharedPreferences("react-native-device-info", 0);
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putString("installReferrer", intent.getStringExtra("referrer"));
            editor.commit();
        }
    }
}
