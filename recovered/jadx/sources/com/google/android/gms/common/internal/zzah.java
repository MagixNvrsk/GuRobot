package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public class zzah<T extends IInterface> extends zzk<T> {

    /* JADX INFO: renamed from: zn */
    private final Api.zzg<T> f324zn;

    public zzah(Context context, Looper looper, int i, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, zzg zzgVar, Api.zzg<T> zzgVar2) {
        super(context, looper, i, zzgVar, connectionCallbacks, onConnectionFailedListener);
        this.f324zn = zzgVar2;
    }

    public Api.zzg<T> zzatn() {
        return this.f324zn;
    }

    @Override // com.google.android.gms.common.internal.zzd
    protected T zzbb(IBinder iBinder) {
        return (T) this.f324zn.zzbb(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzd
    protected void zzc(int i, T t) {
        this.f324zn.zza(i, t);
    }

    @Override // com.google.android.gms.common.internal.zzd
    protected String zzqz() {
        return this.f324zn.zzqz();
    }

    @Override // com.google.android.gms.common.internal.zzd
    protected String zzra() {
        return this.f324zn.zzra();
    }
}
