package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class zzo extends com.google.android.gms.common.internal.zzd<zzm> {
    public zzo(Context context, Looper looper, com.google.android.gms.common.internal.zzd.zzb zzbVar, com.google.android.gms.common.internal.zzd.zzc zzcVar) {
        super(context, looper, 93, zzbVar, zzcVar, null);
    }

    @Override // com.google.android.gms.common.internal.zzd
    /* JADX INFO: renamed from: zzjg, reason: merged with bridge method [inline-methods] */
    public zzm zzbb(IBinder iBinder) {
        return zzm.zza.zzjf(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzd
    protected String zzqz() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // com.google.android.gms.common.internal.zzd
    protected String zzra() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }
}
