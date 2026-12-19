package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.MainThread;
import com.google.android.gms.internal.zzvw;

/* JADX INFO: loaded from: classes.dex */
public final class zzu {
    static final Object zzamr = new Object();
    static zzvw zzcrw;
    static Boolean zzcrx;

    public static boolean zzav(Context context) {
        com.google.android.gms.common.internal.zzab.zzy(context);
        if (zzcrx != null) {
            return zzcrx.booleanValue();
        }
        boolean zZzb = zzal.zzb(context, "com.google.android.gms.measurement.AppMeasurementReceiver", false);
        zzcrx = Boolean.valueOf(zZzb);
        return zZzb;
    }

    @MainThread
    public void onReceive(Context context, Intent intent) {
        zzx zzxVarZzdo = zzx.zzdo(context);
        zzp zzpVarZzbsd = zzxVarZzdo.zzbsd();
        if (intent == null) {
            zzpVarZzbsd.zzbsx().log("AppMeasurementReceiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (zzxVarZzdo.zzbsf().zzabc()) {
            zzpVarZzbsd.zzbtc().zzj("Device AppMeasurementReceiver got", action);
        } else {
            zzpVarZzbsd.zzbtc().zzj("Local AppMeasurementReceiver got", action);
        }
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            boolean zZzaw = zzae.zzaw(context);
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            synchronized (zzamr) {
                context.startService(className);
                if (zZzaw) {
                    try {
                        if (zzcrw == null) {
                            zzcrw = new zzvw(context, 1, "AppMeasurement WakeLock");
                            zzcrw.setReferenceCounted(false);
                        }
                        zzcrw.acquire(1000L);
                    } catch (SecurityException e) {
                        zzpVarZzbsd.zzbsx().log("AppMeasurementService at risk of not starting. For more reliable app measurements, add the WAKE_LOCK permission to your manifest.");
                    }
                }
            }
        }
    }
}
