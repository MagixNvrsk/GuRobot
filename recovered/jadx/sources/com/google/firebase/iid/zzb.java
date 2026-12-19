package com.google.firebase.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.VisibleForTesting;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Log;
import com.google.android.gms.iid.MessengerCompat;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzb extends Service {

    /* JADX INFO: renamed from: YZ */
    private int f979YZ;
    MessengerCompat aaw = new MessengerCompat(new Handler(Looper.getMainLooper()) { // from class: com.google.firebase.iid.zzb.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iZzc = MessengerCompat.zzc(message);
            zzf.zzdi(zzb.this);
            zzb.this.getPackageManager();
            if (iZzc == zzf.aaI || iZzc == zzf.aaH) {
                zzb.this.zzm((Intent) message.obj);
                return;
            }
            int i = zzf.aaH;
            Log.w("FirebaseInstanceId", new StringBuilder(77).append("Message from unexpected caller ").append(iZzc).append(" mine=").append(i).append(" appid=").append(zzf.aaI).toString());
        }
    });

    @VisibleForTesting
    final ExecutorService axl = Executors.newSingleThreadExecutor();
    private final Object zzail = new Object();

    /* JADX INFO: renamed from: Za */
    private int f980Za = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent == null || !"com.google.firebase.INSTANCE_ID_EVENT".equals(intent.getAction())) {
            return null;
        }
        return this.aaw.getBinder();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.zzail) {
            this.f979YZ = i2;
            this.f980Za++;
        }
        Intent intentZzaa = zzaa(intent);
        if (intentZzaa == null) {
            zzble();
            return 2;
        }
        try {
            int iZzab = zzab(intentZzaa);
        } finally {
            if (intentZzaa.getStringExtra("from") != null) {
                WakefulBroadcastReceiver.completeWakefulIntent(intentZzaa);
            }
        }
    }

    protected abstract Intent zzaa(Intent intent);

    protected int zzab(final Intent intent) {
        this.axl.execute(new Runnable() { // from class: com.google.firebase.iid.zzb.2
            @Override // java.lang.Runnable
            public void run() {
                zzb.this.zzm(intent);
                zzb.this.zzble();
            }
        });
        return 3;
    }

    protected void zzble() {
        synchronized (this.zzail) {
            this.f980Za--;
            if (this.f980Za == 0) {
                zzsl(this.f979YZ);
            }
        }
    }

    public abstract void zzm(Intent intent);

    boolean zzsl(int i) {
        return stopSelfResult(i);
    }
}
