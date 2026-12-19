package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
class zzah {
    private final com.google.android.gms.common.util.zze zzaoc;
    private long zzbou;

    public zzah(com.google.android.gms.common.util.zze zzeVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzeVar);
        this.zzaoc = zzeVar;
    }

    public void clear() {
        this.zzbou = 0L;
    }

    public void start() {
        this.zzbou = this.zzaoc.elapsedRealtime();
    }

    public boolean zzx(long j) {
        return this.zzbou == 0 || this.zzaoc.elapsedRealtime() - this.zzbou >= j;
    }
}
