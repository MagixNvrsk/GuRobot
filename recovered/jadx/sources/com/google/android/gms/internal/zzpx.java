package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class zzpx implements zzpz {

    /* JADX INFO: renamed from: tw */
    private final zzqa f744tw;

    public zzpx(zzqa zzqaVar) {
        this.f744tw = zzqaVar;
    }

    @Override // com.google.android.gms.internal.zzpz
    public void begin() {
        this.f744tw.zzaqb();
        this.f744tw.f782th.f760uj = Collections.emptySet();
    }

    @Override // com.google.android.gms.internal.zzpz
    public void connect() {
        this.f744tw.zzapz();
    }

    @Override // com.google.android.gms.internal.zzpz
    public boolean disconnect() {
        return true;
    }

    @Override // com.google.android.gms.internal.zzpz
    public void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.zzpz
    public void onConnectionSuspended(int i) {
    }

    @Override // com.google.android.gms.internal.zzpz
    public void zza(ConnectionResult connectionResult, Api<?> api, int i) {
    }

    @Override // com.google.android.gms.internal.zzpz
    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(T t) {
        this.f744tw.f782th.f753uc.add(t);
        return t;
    }

    @Override // com.google.android.gms.internal.zzpz
    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
