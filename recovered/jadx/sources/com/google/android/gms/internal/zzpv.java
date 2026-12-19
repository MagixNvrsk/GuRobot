package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class zzpv implements zzpz {

    /* JADX INFO: renamed from: tw */
    private final zzqa f702tw;

    /* JADX INFO: renamed from: tx */
    private boolean f703tx = false;

    public zzpv(zzqa zzqaVar) {
        this.f702tw = zzqaVar;
    }

    private <A extends Api.zzb> void zzf(zzpm.zza<? extends Result, A> zzaVar) throws DeadObjectException {
        this.f702tw.f782th.f765uo.zzg(zzaVar);
        Api.zze zzeVarZzb = this.f702tw.f782th.zzb((Api.zzc<?>) zzaVar.zzans());
        if (!zzeVarZzb.isConnected() && this.f702tw.f790ux.containsKey(zzaVar.zzans())) {
            zzaVar.zzz(new Status(17));
            return;
        }
        boolean z = zzeVarZzb instanceof com.google.android.gms.common.internal.zzah;
        Object objZzatn = zzeVarZzb;
        if (z) {
            objZzatn = ((com.google.android.gms.common.internal.zzah) zzeVarZzb).zzatn();
        }
        zzaVar.zzb(objZzatn);
    }

    @Override // com.google.android.gms.internal.zzpz
    public void begin() {
    }

    @Override // com.google.android.gms.internal.zzpz
    public void connect() {
        if (this.f703tx) {
            this.f703tx = false;
            this.f702tw.zza(new zzqa.zza(this) { // from class: com.google.android.gms.internal.zzpv.2
                @Override // com.google.android.gms.internal.zzqa.zza
                public void zzapl() {
                    zzpv.this.f702tw.f786uB.zzm(null);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.zzpz
    public boolean disconnect() {
        if (this.f703tx) {
            return false;
        }
        if (!this.f702tw.f782th.zzapx()) {
            this.f702tw.zzi(null);
            return true;
        }
        this.f703tx = true;
        Iterator<zzqx> it = this.f702tw.f782th.f764un.iterator();
        while (it.hasNext()) {
            it.next().zzaqx();
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzpz
    public void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.zzpz
    public void onConnectionSuspended(int i) {
        this.f702tw.zzi(null);
        this.f702tw.f786uB.zzc(i, this.f703tx);
    }

    @Override // com.google.android.gms.internal.zzpz
    public void zza(ConnectionResult connectionResult, Api<?> api, int i) {
    }

    void zzapk() {
        if (this.f703tx) {
            this.f703tx = false;
            this.f702tw.f782th.f765uo.release();
            disconnect();
        }
    }

    @Override // com.google.android.gms.internal.zzpz
    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(T t) {
        return (T) zzd(t);
    }

    @Override // com.google.android.gms.internal.zzpz
    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(T t) {
        try {
            zzf(t);
        } catch (DeadObjectException e) {
            this.f702tw.zza(new zzqa.zza(this) { // from class: com.google.android.gms.internal.zzpv.1
                @Override // com.google.android.gms.internal.zzqa.zza
                public void zzapl() {
                    zzpv.this.onConnectionSuspended(1);
                }
            });
        }
        return t;
    }
}
