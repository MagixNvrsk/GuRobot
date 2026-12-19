package com.google.android.gms.internal;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public class zzpp implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* JADX INFO: renamed from: pN */
    public final Api<?> f680pN;

    /* JADX INFO: renamed from: tf */
    private final int f681tf;

    /* JADX INFO: renamed from: tg */
    private zzqa f682tg;

    public zzpp(Api<?> api, int i) {
        this.f680pN = api;
        this.f681tf = i;
    }

    private void zzapa() {
        com.google.android.gms.common.internal.zzab.zzb(this.f682tg, "Callbacks must be attached to a GoogleApiClient instance before connecting the client.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(@Nullable Bundle bundle) {
        zzapa();
        this.f682tg.onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzapa();
        this.f682tg.zza(connectionResult, this.f680pN, this.f681tf);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        zzapa();
        this.f682tg.onConnectionSuspended(i);
    }

    public void zza(zzqa zzqaVar) {
        this.f682tg = zzqaVar;
    }
}
