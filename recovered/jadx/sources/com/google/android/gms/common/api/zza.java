package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.zzpj;

/* JADX INFO: loaded from: classes.dex */
public class zza extends zzb {

    /* JADX INFO: renamed from: rF */
    private final ConnectionResult f217rF;

    public zza(Status status, ArrayMap<zzpj<?>, ConnectionResult> arrayMap) {
        super(status, arrayMap);
        this.f217rF = arrayMap.get(arrayMap.keyAt(0));
    }
}
