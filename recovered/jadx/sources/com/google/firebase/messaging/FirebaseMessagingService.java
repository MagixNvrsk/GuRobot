package com.google.firebase.messaging;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.google.firebase.iid.FirebaseInstanceIdInternalReceiver;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingService extends com.google.firebase.iid.zzb {
    static void zzab(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith("google.c.")) {
                it.remove();
            }
        }
    }

    private void zzae(Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException e) {
                Log.e("FirebaseMessaging", "Notification pending intent canceled");
            }
        }
        if (zzav(intent.getExtras())) {
            zzb.zzm(this, intent);
        }
    }

    static boolean zzav(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    private void zzn(Intent intent) {
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = GoogleCloudMessaging.MESSAGE_TYPE_MESSAGE;
        }
        switch (stringExtra) {
            case "gcm":
                if (zzav(intent.getExtras())) {
                    zzb.zzl(this, intent);
                }
                zzo(intent);
                break;
            case "deleted_messages":
                onDeletedMessages();
                break;
            case "send_event":
                onMessageSent(intent.getStringExtra("google.message_id"));
                break;
            case "send_error":
                onSendError(zzp(intent), new SendException(intent.getStringExtra("error")));
                break;
            default:
                String strValueOf = String.valueOf(stringExtra);
                Log.w("FirebaseMessaging", strValueOf.length() != 0 ? "Received message with unknown type: ".concat(strValueOf) : new String("Received message with unknown type: "));
                break;
        }
    }

    private void zzo(Intent intent) {
        Bundle extras = intent.getExtras();
        extras.remove("android.support.content.wakelockid");
        if (zza.zzac(extras)) {
            if (!zza.zzdc(this)) {
                zza.zzer(this).zzas(extras);
                return;
            } else if (zzav(extras)) {
                zzb.zzo(this, intent);
            }
        }
        onMessageReceived(new RemoteMessage(extras));
    }

    private String zzp(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    @WorkerThread
    public void onDeletedMessages() {
    }

    @WorkerThread
    public void onMessageReceived(RemoteMessage remoteMessage) {
    }

    @WorkerThread
    public void onMessageSent(String str) {
    }

    @WorkerThread
    public void onSendError(String str, Exception exc) {
    }

    @Override // com.google.firebase.iid.zzb
    protected Intent zzaa(Intent intent) {
        return FirebaseInstanceIdInternalReceiver.zzcwx();
    }

    @Override // com.google.firebase.iid.zzb
    protected int zzab(Intent intent) {
        if (!"com.google.firebase.messaging.NOTIFICATION_OPEN".equals(intent.getAction())) {
            return super.zzab(intent);
        }
        zzae(intent);
        zzble();
        FirebaseInstanceIdReceiver.completeWakefulIntent(intent);
        return 3;
    }

    @Override // com.google.firebase.iid.zzb
    public void zzm(Intent intent) {
        try {
            switch (intent.getAction()) {
                case "com.google.android.c2dm.intent.RECEIVE":
                    zzn(intent);
                    break;
                case "com.google.firebase.messaging.NOTIFICATION_DISMISS":
                    if (zzav(intent.getExtras())) {
                        zzb.zzn(this, intent);
                        break;
                    }
                    break;
                default:
                    String strValueOf = String.valueOf(intent.getAction());
                    Log.d("FirebaseMessaging", strValueOf.length() != 0 ? "Unknown intent action: ".concat(strValueOf) : new String("Unknown intent action: "));
                    break;
            }
            zzble();
        } finally {
            FirebaseInstanceIdReceiver.completeWakefulIntent(intent);
        }
    }
}
