package com.gurobot.service;

import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdService;
import com.gurobot.tool.SpUtils;

/* JADX INFO: loaded from: classes.dex */
public class YxgFirebaseInstanceIDService extends FirebaseInstanceIdService {
    private static final String TAG = "CYAN";

    @Override // com.google.firebase.iid.FirebaseInstanceIdService
    public void onTokenRefresh() {
        super.onTokenRefresh();
        String refreshedToken = FirebaseInstanceId.getInstance().getToken();
        Log.d("CYAN", "Refreshed token: " + refreshedToken);
        SpUtils.putString("device_token", refreshedToken);
    }
}
