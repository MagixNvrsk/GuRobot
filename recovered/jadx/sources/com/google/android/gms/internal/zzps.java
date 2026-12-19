package com.google.android.gms.internal;

import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzps<L> implements zzqn.zzb<L> {

    /* JADX INFO: renamed from: tu */
    private final DataHolder f698tu;

    protected zzps(DataHolder dataHolder) {
        this.f698tu = dataHolder;
    }

    protected abstract void zza(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.internal.zzqn.zzb
    public void zzapj() {
        if (this.f698tu != null) {
            this.f698tu.close();
        }
    }

    @Override // com.google.android.gms.internal.zzqn.zzb
    public final void zzt(L l) {
        zza(l, this.f698tu);
    }
}
