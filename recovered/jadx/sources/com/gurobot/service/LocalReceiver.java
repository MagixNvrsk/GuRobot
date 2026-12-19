package com.gurobot.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class LocalReceiver extends BroadcastReceiver {
    public static final String ACTION = LocalReceiver.class.getName();
    private Callback mCallback;

    public interface Callback {
        void onMessage(String str, String str2, int i);
    }

    public LocalReceiver(Callback callback) {
        this.mCallback = callback;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(ACTION)) {
            String uuid = intent.getStringExtra("uuid");
            String fromNickName = intent.getStringExtra("from_nick_name");
            int fromUserId = intent.getIntExtra("from_user_id", 0);
            this.mCallback.onMessage(uuid, fromNickName, fromUserId);
        }
    }
}
