package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
class zzi {
    final long aiC;
    final long aiD;
    final long aiE;
    final String mName;
    final String zzcjf;

    zzi(String str, String str2, long j, long j2, long j3) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        com.google.android.gms.common.internal.zzab.zzbo(j >= 0);
        com.google.android.gms.common.internal.zzab.zzbo(j2 >= 0);
        this.zzcjf = str;
        this.mName = str2;
        this.aiC = j;
        this.aiD = j2;
        this.aiE = j3;
    }

    zzi zzbj(long j) {
        return new zzi(this.zzcjf, this.mName, this.aiC, this.aiD, j);
    }

    zzi zzbsr() {
        return new zzi(this.zzcjf, this.mName, this.aiC + 1, this.aiD + 1, this.aiE);
    }
}
