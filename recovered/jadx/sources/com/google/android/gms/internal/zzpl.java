package com.google.android.gms.internal;

import android.support.v4.util.SimpleArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzpl extends zzpo<com.google.android.gms.common.api.zzb> {

    /* JADX INFO: renamed from: sH */
    private int f653sH;

    /* JADX INFO: renamed from: sI */
    private boolean f654sI;

    private void zza(ConnectionResult connectionResult) {
        SimpleArrayMap simpleArrayMap = null;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= simpleArrayMap.size()) {
                return;
            }
            zza((zzpj) simpleArrayMap.keyAt(i2), connectionResult);
            i = i2 + 1;
        }
    }

    public void zza(zzpj<?> zzpjVar, ConnectionResult connectionResult) {
        Object obj = null;
        synchronized (obj) {
            SimpleArrayMap simpleArrayMap = null;
            try {
                simpleArrayMap.put(zzpjVar, connectionResult);
                this.f653sH--;
                if (!connectionResult.isSuccess()) {
                    this.f654sI = true;
                }
                if (this.f653sH == 0) {
                    Status status = this.f654sI ? new Status(13) : Status.f208sq;
                    SimpleArrayMap simpleArrayMap2 = null;
                    zzc(simpleArrayMap2.size() == 1 ? new com.google.android.gms.common.api.zza(status, null) : new com.google.android.gms.common.api.zzb(status, null));
                }
                Object obj2 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Set<zzpj<?>> zzaoq() {
        Map map = null;
        return map.keySet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzpo
    /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.common.api.zzb zzc(Status status) {
        Object obj = null;
        synchronized (obj) {
            try {
                zza(new ConnectionResult(8));
                SimpleArrayMap simpleArrayMap = null;
                com.google.android.gms.common.api.zzb zzaVar = simpleArrayMap.size() == 1 ? new com.google.android.gms.common.api.zza(status, null) : new com.google.android.gms.common.api.zzb(status, null);
                Object obj2 = null;
                return zzaVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
