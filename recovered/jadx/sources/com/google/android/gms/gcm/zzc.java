package com.google.android.gms.gcm;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class zzc {

    /* JADX INFO: renamed from: ZC */
    public static final zzc f631ZC = new zzc(0, 30, 3600);

    /* JADX INFO: renamed from: ZD */
    public static final zzc f632ZD = new zzc(1, 30, 3600);

    /* JADX INFO: renamed from: ZE */
    private final int f633ZE;

    /* JADX INFO: renamed from: ZF */
    private final int f634ZF;

    /* JADX INFO: renamed from: ZG */
    private final int f635ZG;

    private zzc(int i, int i2, int i3) {
        this.f633ZE = i;
        this.f634ZF = i2;
        this.f635ZG = i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return zzcVar.f633ZE == this.f633ZE && zzcVar.f634ZF == this.f634ZF && zzcVar.f635ZG == this.f635ZG;
    }

    public int hashCode() {
        return (((((this.f633ZE + 1) ^ 1000003) * 1000003) ^ this.f634ZF) * 1000003) ^ this.f635ZG;
    }

    public String toString() {
        int i = this.f633ZE;
        int i2 = this.f634ZF;
        return new StringBuilder(74).append("policy=").append(i).append(" initial_backoff=").append(i2).append(" maximum_backoff=").append(this.f635ZG).toString();
    }

    public Bundle zzai(Bundle bundle) {
        bundle.putInt("retry_policy", this.f633ZE);
        bundle.putInt("initial_backoff_seconds", this.f634ZF);
        bundle.putInt("maximum_backoff_seconds", this.f635ZG);
        return bundle;
    }

    public int zzblj() {
        return this.f633ZE;
    }

    public int zzblk() {
        return this.f634ZF;
    }

    public int zzbll() {
        return this.f635ZG;
    }
}
