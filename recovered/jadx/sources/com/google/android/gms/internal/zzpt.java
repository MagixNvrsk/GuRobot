package com.google.android.gms.internal;

import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzpt implements Releasable, Result {

    /* JADX INFO: renamed from: bY */
    protected final Status f699bY;

    /* JADX INFO: renamed from: tu */
    protected final DataHolder f700tu;

    protected zzpt(DataHolder dataHolder, Status status) {
        this.f699bY = status;
        this.f700tu = dataHolder;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.f699bY;
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
        if (this.f700tu != null) {
            this.f700tu.close();
        }
    }
}
