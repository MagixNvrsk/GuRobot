package com.google.android.gms.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class zzpm {

    public static abstract class zza<R extends Result, A extends Api.zzb> extends zzpo<R> implements zzb<R> {

        /* JADX INFO: renamed from: pN */
        private final Api<?> f655pN;

        /* JADX INFO: renamed from: sJ */
        private final Api.zzc<A> f656sJ;

        /* JADX INFO: renamed from: sK */
        private AtomicReference<zzqy.zzb> f657sK;

        @Deprecated
        protected zza(Api.zzc<A> zzcVar, GoogleApiClient googleApiClient) {
            super((GoogleApiClient) com.google.android.gms.common.internal.zzab.zzb(googleApiClient, "GoogleApiClient must not be null"));
            this.f657sK = new AtomicReference<>();
            this.f656sJ = (Api.zzc) com.google.android.gms.common.internal.zzab.zzy(zzcVar);
            this.f655pN = null;
        }

        protected zza(Api<?> api, GoogleApiClient googleApiClient) {
            super((GoogleApiClient) com.google.android.gms.common.internal.zzab.zzb(googleApiClient, "GoogleApiClient must not be null"));
            this.f657sK = new AtomicReference<>();
            this.f656sJ = (Api.zzc<A>) api.zzans();
            this.f655pN = api;
        }

        private void zza(RemoteException remoteException) {
            zzz(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        @Override // com.google.android.gms.internal.zzpm.zzb
        public /* synthetic */ void setResult(Object obj) {
            super.zzc((Result) obj);
        }

        protected abstract void zza(A a) throws RemoteException;

        public void zza(zzqy.zzb zzbVar) {
            this.f657sK.set(zzbVar);
        }

        public final Api.zzc<A> zzans() {
            return this.f656sJ;
        }

        public final Api<?> zzanz() {
            return this.f655pN;
        }

        public void zzaor() {
            setResultCallback(null);
        }

        @Override // com.google.android.gms.internal.zzpo
        protected void zzaos() {
            zzqy.zzb andSet = this.f657sK.getAndSet(null);
            if (andSet != null) {
                andSet.zzh(this);
            }
        }

        public final void zzb(A a) throws DeadObjectException {
            try {
                zza(a);
            } catch (DeadObjectException e) {
                zza(e);
                throw e;
            } catch (RemoteException e2) {
                zza(e2);
            }
        }

        protected void zzb(R r) {
        }

        @Override // com.google.android.gms.internal.zzpm.zzb
        public final void zzz(Status status) {
            com.google.android.gms.common.internal.zzab.zzb(!status.isSuccess(), "Failed result must not be success");
            R rZzc = zzc(status);
            zzc(rZzc);
            zzb(rZzc);
        }
    }

    public interface zzb<R> {
        void setResult(R r);

        void zzz(Status status);
    }
}
