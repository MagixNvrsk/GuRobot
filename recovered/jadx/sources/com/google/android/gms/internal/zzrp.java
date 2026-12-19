package com.google.android.gms.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class zzrp {

    /* JADX INFO: renamed from: Bv */
    private static zzrp f913Bv = new zzrp();

    /* JADX INFO: renamed from: Bu */
    private zzro f914Bu = null;

    public static zzro zzcq(Context context) {
        return f913Bv.zzcp(context);
    }

    public synchronized zzro zzcp(Context context) {
        if (this.f914Bu == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f914Bu = new zzro(context);
        }
        return this.f914Bu;
    }
}
