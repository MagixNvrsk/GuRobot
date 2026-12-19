package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class zzvt {

    /* JADX INFO: renamed from: bJ */
    public static final Api.zzf<com.google.android.gms.signin.internal.zzg> f934bJ = new Api.zzf<>();
    public static final Api.zzf<com.google.android.gms.signin.internal.zzg> atP = new Api.zzf<>();

    /* JADX INFO: renamed from: bK */
    public static final Api.zza<com.google.android.gms.signin.internal.zzg, zzvv> f935bK = new Api.zza<com.google.android.gms.signin.internal.zzg, zzvv>() { // from class: com.google.android.gms.internal.zzvt.1
        @Override // com.google.android.gms.common.api.Api.zza
        public com.google.android.gms.signin.internal.zzg zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zzvv zzvvVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new com.google.android.gms.signin.internal.zzg(context, looper, true, zzgVar, zzvvVar == null ? zzvv.atR : zzvvVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    static final Api.zza<com.google.android.gms.signin.internal.zzg, zza> atQ = new Api.zza<com.google.android.gms.signin.internal.zzg, zza>() { // from class: com.google.android.gms.internal.zzvt.2
        @Override // com.google.android.gms.common.api.Api.zza
        public com.google.android.gms.signin.internal.zzg zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zza zzaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new com.google.android.gms.signin.internal.zzg(context, looper, false, zzgVar, zzaVar.zzbzn(), connectionCallbacks, onConnectionFailedListener);
        }
    };

    /* JADX INFO: renamed from: dK */
    public static final Scope f936dK = new Scope(Scopes.PROFILE);

    /* JADX INFO: renamed from: dL */
    public static final Scope f937dL = new Scope("email");
    public static final Api<zzvv> API = new Api<>("SignIn.API", f935bK, f934bJ);

    /* JADX INFO: renamed from: Dz */
    public static final Api<zza> f933Dz = new Api<>("SignIn.INTERNAL_API", atQ, atP);

    public static class zza implements Api.ApiOptions.HasOptions {
        public Bundle zzbzn() {
            return null;
        }
    }
}
