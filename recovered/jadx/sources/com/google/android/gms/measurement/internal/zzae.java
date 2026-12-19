package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.support.annotation.MainThread;
import com.google.android.gms.internal.zzvw;

/* JADX INFO: loaded from: classes.dex */
public final class zzae {
    private static Boolean zzcry;
    private final zza amc;
    private final Context mContext;
    private final Handler mHandler;

    public interface zza {
        boolean callServiceStopSelfResult(int i);

        Context getContext();
    }

    public zzae(zza zzaVar) {
        this.mContext = zzaVar.getContext();
        com.google.android.gms.common.internal.zzab.zzy(this.mContext);
        this.amc = zzaVar;
        this.mHandler = new Handler();
    }

    public static boolean zzaw(Context context) {
        com.google.android.gms.common.internal.zzab.zzy(context);
        if (zzcry != null) {
            return zzcry.booleanValue();
        }
        boolean zZzj = zzal.zzj(context, "com.google.android.gms.measurement.AppMeasurementService");
        zzcry = Boolean.valueOf(zZzj);
        return zZzj;
    }

    private zzp zzbsd() {
        return zzx.zzdo(this.mContext).zzbsd();
    }

    private void zzvw() {
        try {
            synchronized (zzu.zzamr) {
                try {
                    zzvw zzvwVar = zzu.zzcrw;
                    if (zzvwVar != null && zzvwVar.isHeld()) {
                        zzvwVar.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (SecurityException e) {
        }
    }

    @MainThread
    public IBinder onBind(Intent intent) {
        if (intent == null) {
            zzbsd().zzbsv().log("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzy(zzx.zzdo(this.mContext));
        }
        zzbsd().zzbsx().zzj("onBind received unknown action", action);
        return null;
    }

    @MainThread
    public void onCreate() {
        zzx zzxVarZzdo = zzx.zzdo(this.mContext);
        zzp zzpVarZzbsd = zzxVarZzdo.zzbsd();
        if (zzxVarZzdo.zzbsf().zzabc()) {
            zzpVarZzbsd.zzbtc().log("Device AppMeasurementService is starting up");
        } else {
            zzpVarZzbsd.zzbtc().log("Local AppMeasurementService is starting up");
        }
    }

    @MainThread
    public void onDestroy() {
        zzx zzxVarZzdo = zzx.zzdo(this.mContext);
        zzp zzpVarZzbsd = zzxVarZzdo.zzbsd();
        if (zzxVarZzdo.zzbsf().zzabc()) {
            zzpVarZzbsd.zzbtc().log("Device AppMeasurementService is shutting down");
        } else {
            zzpVarZzbsd.zzbtc().log("Local AppMeasurementService is shutting down");
        }
    }

    @MainThread
    public void onRebind(Intent intent) {
        if (intent == null) {
            zzbsd().zzbsv().log("onRebind called with null intent");
        } else {
            zzbsd().zzbtc().zzj("onRebind called. action", intent.getAction());
        }
    }

    @MainThread
    public int onStartCommand(Intent intent, int i, final int i2) {
        zzvw();
        final zzx zzxVarZzdo = zzx.zzdo(this.mContext);
        final zzp zzpVarZzbsd = zzxVarZzdo.zzbsd();
        if (intent == null) {
            zzpVarZzbsd.zzbsx().log("AppMeasurementService started with null intent");
        } else {
            String action = intent.getAction();
            if (zzxVarZzdo.zzbsf().zzabc()) {
                zzpVarZzbsd.zzbtc().zze("Device AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
            } else {
                zzpVarZzbsd.zzbtc().zze("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
            }
            if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
                zzxVarZzdo.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzae.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zzxVarZzdo.zzbuh();
                        zzxVarZzdo.zzbuc();
                        zzae.this.mHandler.post(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzae.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (zzae.this.amc.callServiceStopSelfResult(i2)) {
                                    if (zzxVarZzdo.zzbsf().zzabc()) {
                                        zzpVarZzbsd.zzbtc().log("Device AppMeasurementService processed last upload request");
                                    } else {
                                        zzpVarZzbsd.zzbtc().log("Local AppMeasurementService processed last upload request");
                                    }
                                }
                            }
                        });
                    }
                });
            }
        }
        return 2;
    }

    @MainThread
    public boolean onUnbind(Intent intent) {
        if (intent == null) {
            zzbsd().zzbsv().log("onUnbind called with null intent");
        } else {
            zzbsd().zzbtc().zzj("onUnbind called for intent. action", intent.getAction());
        }
        return true;
    }
}
