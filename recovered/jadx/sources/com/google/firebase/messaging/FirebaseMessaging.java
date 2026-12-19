package com.google.firebase.messaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.zzf;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final Pattern baO = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    private static FirebaseMessaging baP;
    private PendingIntent baQ;
    private final FirebaseInstanceId bas;

    private FirebaseMessaging(FirebaseInstanceId firebaseInstanceId) {
        this.bas = firebaseInstanceId;
    }

    public static synchronized FirebaseMessaging getInstance() {
        if (baP == null) {
            baP = new FirebaseMessaging(FirebaseInstanceId.getInstance());
        }
        return baP;
    }

    private synchronized void zzk(Context context, Intent intent) {
        if (this.baQ == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.baQ = PendingIntent.getBroadcast(context, 0, intent2, 0);
        }
        intent.putExtra("app", this.baQ);
    }

    public void send(RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.getTo())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Context applicationContext = FirebaseApp.getInstance().getApplicationContext();
        String strZzdi = zzf.zzdi(applicationContext);
        if (strZzdi == null) {
            Log.e("FirebaseMessaging", "Google Play services package is missing. Impossible to send message");
            return;
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        zzk(applicationContext, intent);
        intent.setPackage(strZzdi);
        remoteMessage.zzaf(intent);
        applicationContext.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void subscribeToTopic(String str) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in subscribeToTopic.");
            str = str.substring("/topics/".length());
        }
        if (str == null || !baO.matcher(str).matches()) {
            String strValueOf = String.valueOf("[a-zA-Z0-9-_.~%]{1,900}");
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 55 + String.valueOf(strValueOf).length()).append("Invalid topic name: ").append(str).append(" does not match the allowed format ").append(strValueOf).toString());
        }
        FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance();
        String strValueOf2 = String.valueOf("S!");
        String strValueOf3 = String.valueOf(str);
        firebaseInstanceId.zzsv(strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2));
    }

    public void unsubscribeFromTopic(String str) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in unsubscribeFromTopic.");
            str = str.substring("/topics/".length());
        }
        if (str == null || !baO.matcher(str).matches()) {
            String strValueOf = String.valueOf("[a-zA-Z0-9-_.~%]{1,900}");
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 55 + String.valueOf(strValueOf).length()).append("Invalid topic name: ").append(str).append(" does not match the allowed format ").append(strValueOf).toString());
        }
        FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance();
        String strValueOf2 = String.valueOf("U!");
        String strValueOf3 = String.valueOf(str);
        firebaseInstanceId.zzsv(strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2));
    }
}
