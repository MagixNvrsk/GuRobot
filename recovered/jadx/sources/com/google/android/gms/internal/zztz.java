package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
public final class zztz {

    /* JADX INFO: renamed from: OT */
    private static zztz f928OT;

    /* JADX INFO: renamed from: OU */
    private final zztw f929OU = new zztw();

    /* JADX INFO: renamed from: OV */
    private final zztx f930OV = new zztx();

    static {
        zza(new zztz());
    }

    private zztz() {
    }

    protected static void zza(zztz zztzVar) {
        synchronized (zztz.class) {
            f928OT = zztzVar;
        }
    }

    private static zztz zzbes() {
        zztz zztzVar;
        synchronized (zztz.class) {
            zztzVar = f928OT;
        }
        return zztzVar;
    }

    public static zztw zzbet() {
        return zzbes().f929OU;
    }

    public static zztx zzbeu() {
        return zzbes().f930OV;
    }
}
