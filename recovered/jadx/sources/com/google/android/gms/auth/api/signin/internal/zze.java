package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: loaded from: classes.dex */
public class zze {

    /* JADX INFO: renamed from: ef */
    static int f155ef = 31;

    /* JADX INFO: renamed from: eg */
    private int f156eg = 1;

    public int zzagc() {
        return this.f156eg;
    }

    public zze zzba(boolean z) {
        this.f156eg = (z ? 1 : 0) + (this.f156eg * f155ef);
        return this;
    }

    public zze zzq(Object obj) {
        this.f156eg = (obj == null ? 0 : obj.hashCode()) + (this.f156eg * f155ef);
        return this;
    }
}
