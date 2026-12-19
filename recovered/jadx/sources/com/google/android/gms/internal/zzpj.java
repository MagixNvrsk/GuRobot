package com.google.android.gms.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;

/* JADX INFO: loaded from: classes.dex */
public final class zzpj<O extends Api.ApiOptions> {

    /* JADX INFO: renamed from: pN */
    private final Api<O> f646pN;

    /* JADX INFO: renamed from: rP */
    private final O f647rP;

    public zzpj(Api<O> api, O o) {
        this.f646pN = api;
        this.f647rP = o;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzpj)) {
            return false;
        }
        zzpj zzpjVar = (zzpj) obj;
        return com.google.android.gms.common.internal.zzaa.equal(this.f646pN, zzpjVar.f646pN) && com.google.android.gms.common.internal.zzaa.equal(this.f647rP, zzpjVar.f647rP);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.f646pN, this.f647rP);
    }

    public Api.zzc<?> zzans() {
        return this.f646pN.zzans();
    }

    public String zzaon() {
        return this.f646pN.getName();
    }
}
