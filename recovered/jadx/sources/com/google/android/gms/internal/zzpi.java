package com.google.android.gms.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.util.SparseArray;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzpi {

    /* JADX INFO: renamed from: iq */
    public final int f640iq;

    /* JADX INFO: renamed from: sx */
    public final int f641sx;

    public static final class zza extends zzpi {

        /* JADX INFO: renamed from: sy */
        public final zzpm.zza<? extends Result, Api.zzb> f642sy;

        public zza(int i, int i2, zzpm.zza<? extends Result, Api.zzb> zzaVar) {
            super(i, i2);
            this.f642sy = zzaVar;
        }

        @Override // com.google.android.gms.internal.zzpi
        public boolean cancel() {
            return this.f642sy.zzaov();
        }

        @Override // com.google.android.gms.internal.zzpi
        public void zza(SparseArray<zzqy> sparseArray) {
            zzqy zzqyVar = sparseArray.get(this.f641sx);
            if (zzqyVar != null) {
                zzqyVar.zzg(this.f642sy);
            }
        }

        @Override // com.google.android.gms.internal.zzpi
        public void zzb(Api.zzb zzbVar) throws DeadObjectException {
            this.f642sy.zzb(zzbVar);
        }

        @Override // com.google.android.gms.internal.zzpi
        public void zzx(@NonNull Status status) {
            this.f642sy.zzz(status);
        }
    }

    public static final class zzb<TResult> extends zzpi {

        /* JADX INFO: renamed from: sB */
        private static final Status f643sB = new Status(8, "Connection to Google Play services was lost while executing the API call.");

        /* JADX INFO: renamed from: sA */
        private final TaskCompletionSource<TResult> f644sA;

        /* JADX INFO: renamed from: sz */
        private final zzqw<Api.zzb, TResult> f645sz;

        public zzb(int i, int i2, zzqw<Api.zzb, TResult> zzqwVar, TaskCompletionSource<TResult> taskCompletionSource) {
            super(i, i2);
            this.f644sA = taskCompletionSource;
            this.f645sz = zzqwVar;
        }

        @Override // com.google.android.gms.internal.zzpi
        public void zzb(Api.zzb zzbVar) throws DeadObjectException {
            try {
                this.f645sz.zza(zzbVar, this.f644sA);
            } catch (DeadObjectException e) {
                zzx(f643sB);
                throw e;
            } catch (RemoteException e2) {
                zzx(f643sB);
            }
        }

        @Override // com.google.android.gms.internal.zzpi
        public void zzx(@NonNull Status status) {
            if (status.getStatusCode() == 8) {
                this.f644sA.setException(new FirebaseException(status.getStatusMessage()));
            } else {
                this.f644sA.setException(new FirebaseApiNotAvailableException(status.getStatusMessage()));
            }
        }
    }

    public zzpi(int i, int i2) {
        this.f641sx = i;
        this.f640iq = i2;
    }

    public boolean cancel() {
        return true;
    }

    public void zza(SparseArray<zzqy> sparseArray) {
    }

    public abstract void zzb(Api.zzb zzbVar) throws DeadObjectException;

    public abstract void zzx(@NonNull Status status);
}
