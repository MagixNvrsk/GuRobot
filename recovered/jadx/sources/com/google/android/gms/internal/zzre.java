package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public final class zzre {

    /* JADX INFO: renamed from: bJ */
    public static final Api.zzf<zzri> f903bJ = new Api.zzf<>();

    /* JADX INFO: renamed from: bK */
    private static final Api.zza<zzri, Api.ApiOptions.NoOptions> f904bK = new Api.zza<zzri, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzre.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public zzri zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzri(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Common.API", f904bK, f903bJ);

    /* JADX INFO: renamed from: zt */
    public static final zzrf f905zt = new zzrg();
}
