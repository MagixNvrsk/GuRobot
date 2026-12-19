package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
abstract class zzf {
    private static volatile Handler zzczf;
    private final zzx ahD;
    private boolean aiu;
    private volatile long zzczg;
    private final Runnable zzw;

    zzf(zzx zzxVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzxVar);
        this.ahD = zzxVar;
        this.aiu = true;
        this.zzw = new Runnable() { // from class: com.google.android.gms.measurement.internal.zzf.1
            @Override // java.lang.Runnable
            public void run() {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    zzf.this.ahD.zzbsc().zzm(this);
                    return;
                }
                boolean zZzfc = zzf.this.zzfc();
                zzf.this.zzczg = 0L;
                if (zZzfc && zzf.this.aiu) {
                    zzf.this.run();
                }
            }
        };
    }

    private Handler getHandler() {
        Handler handler;
        if (zzczf != null) {
            return zzczf;
        }
        synchronized (zzf.class) {
            if (zzczf == null) {
                zzczf = new Handler(this.ahD.getContext().getMainLooper());
            }
            handler = zzczf;
        }
        return handler;
    }

    public void cancel() {
        this.zzczg = 0L;
        getHandler().removeCallbacks(this.zzw);
    }

    public abstract void run();

    public boolean zzfc() {
        return this.zzczg != 0;
    }

    public void zzv(long j) {
        cancel();
        if (j >= 0) {
            this.zzczg = this.ahD.zzyw().currentTimeMillis();
            if (getHandler().postDelayed(this.zzw, j)) {
                return;
            }
            this.ahD.zzbsd().zzbsv().zzj("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }
}
