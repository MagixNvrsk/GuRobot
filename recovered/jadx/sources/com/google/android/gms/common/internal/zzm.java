package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzm {

    /* JADX INFO: renamed from: yL */
    private static final Object f409yL = new Object();

    /* JADX INFO: renamed from: yM */
    private static zzm f410yM;

    public static zzm zzce(Context context) {
        synchronized (f409yL) {
            if (f410yM == null) {
                f410yM = new zzn(context.getApplicationContext());
            }
        }
        return f410yM;
    }

    public abstract boolean zza(ComponentName componentName, ServiceConnection serviceConnection, String str);

    public abstract boolean zza(String str, String str2, ServiceConnection serviceConnection, String str3);

    public abstract void zzb(ComponentName componentName, ServiceConnection serviceConnection, String str);

    public abstract void zzb(String str, String str2, ServiceConnection serviceConnection, String str3);
}
