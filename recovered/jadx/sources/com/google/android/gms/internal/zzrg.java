package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class zzrg implements zzrf {

    private static class zza extends zzrd {

        /* JADX INFO: renamed from: zv */
        private final zzpm.zzb<Status> f907zv;

        public zza(zzpm.zzb<Status> zzbVar) {
            this.f907zv = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzrd, com.google.android.gms.internal.zzrj
        public void zzgn(int i) throws RemoteException {
            this.f907zv.setResult(new Status(i));
        }
    }

    @Override // com.google.android.gms.internal.zzrf
    public PendingResult<Status> zzg(GoogleApiClient googleApiClient) {
        return googleApiClient.zzd(new zzrh.zza(googleApiClient) { // from class: com.google.android.gms.internal.zzrg.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzpm.zza
            public void zza(zzri zzriVar) throws RemoteException {
                ((zzrk) zzriVar.zzasa()).zza(new zza(this));
            }
        });
    }
}
