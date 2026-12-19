package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.zzpj;

/* JADX INFO: loaded from: classes.dex */
public class zzb implements Result {

    /* JADX INFO: renamed from: bY */
    private final Status f218bY;

    /* JADX INFO: renamed from: rG */
    private final ArrayMap<zzpj<?>, ConnectionResult> f219rG;

    public zzb(Status status, ArrayMap<zzpj<?>, ConnectionResult> arrayMap) {
        this.f218bY = status;
        this.f219rG = arrayMap;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.f218bY;
    }
}
