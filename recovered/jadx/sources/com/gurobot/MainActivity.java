package com.gurobot;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import android.support.v4.view.ViewCompat;
import android.util.Log;
import android.view.View;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.iid.FirebaseInstanceId;
import com.gurobot.service.LocalReceiver;
import com.gurobot.service.YxgFirebaseMessagingService;
import org.devio.p006rn.splashscreen.SplashScreen;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends ReactActivity {
    private static final String TAG = MainActivity.class.getSimpleName();
    private IntentFilter mIntentFilter;
    private LocalBroadcastManager mLocalBroadcastManager;
    private LocalReceiver mLocalReceiver;

    @Override // com.facebook.react.ReactActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.show(this);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 21) {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(1792);
            getWindow().setNavigationBarColor(ViewCompat.MEASURED_STATE_MASK);
            getWindow().setStatusBarColor(0);
        }
        String token = FirebaseInstanceId.getInstance().getToken();
        Log.d(YxgFirebaseMessagingService.TAG, "token:" + token);
        this.mLocalBroadcastManager = LocalBroadcastManager.getInstance(this);
        registerReceiver();
    }

    private void registerReceiver() {
        this.mIntentFilter = new IntentFilter(LocalReceiver.ACTION);
        this.mLocalReceiver = new LocalReceiver(new LocalReceiver.Callback() { // from class: com.gurobot.MainActivity.1
            @Override // com.gurobot.service.LocalReceiver.Callback
            public void onMessage(String uuid, String fromNickName, int fromUserId) {
                Log.d(MainActivity.TAG, "uuid:" + uuid + "fromNickName:" + fromNickName + ", fromUserId:" + fromUserId);
                WritableMap params = Arguments.createMap();
                params.putString("uuid", uuid);
                params.putString("from_nick_name", fromNickName);
                params.putString("from_user_id", String.valueOf(fromUserId));
                YxgPushMessage.sendPushMessage(params);
            }
        });
        this.mLocalBroadcastManager.registerReceiver(this.mLocalReceiver, this.mIntentFilter);
    }

    @Override // com.facebook.react.ReactActivity
    protected String getMainComponentName() {
        return "gurobot";
    }

    @Override // com.facebook.react.ReactActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        MainApplication.setIsAppRunningFront(true);
    }

    @Override // com.facebook.react.ReactActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MainApplication.setIsAppRunningFront(false);
    }

    @Override // android.app.Activity
    protected void onStop() {
        SplashScreen.hide(this);
        super.onStop();
    }

    @Override // com.facebook.react.ReactActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mLocalBroadcastManager.unregisterReceiver(this.mLocalReceiver);
    }
}
