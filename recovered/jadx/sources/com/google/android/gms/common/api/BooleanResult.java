package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.zzab;

/* JADX INFO: loaded from: classes.dex */
public class BooleanResult implements Result {

    /* JADX INFO: renamed from: bY */
    private final Status f184bY;

    /* JADX INFO: renamed from: rN */
    private final boolean f185rN;

    public BooleanResult(Status status, boolean z) {
        this.f184bY = (Status) zzab.zzb(status, "Status must not be null");
        this.f185rN = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BooleanResult)) {
            return false;
        }
        BooleanResult booleanResult = (BooleanResult) obj;
        return this.f184bY.equals(booleanResult.f184bY) && this.f185rN == booleanResult.f185rN;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.f184bY;
    }

    public boolean getValue() {
        return this.f185rN;
    }

    public final int hashCode() {
        return (this.f185rN ? 1 : 0) + ((this.f184bY.hashCode() + 527) * 31);
    }
}
