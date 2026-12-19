package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.zzab;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class BatchResult implements Result {

    /* JADX INFO: renamed from: bY */
    private final Status f182bY;

    /* JADX INFO: renamed from: rK */
    private final PendingResult<?>[] f183rK;

    BatchResult(Status status, PendingResult<?>[] pendingResultArr) {
        this.f182bY = status;
        this.f183rK = pendingResultArr;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.f182bY;
    }

    public <R extends Result> R take(BatchResultToken<R> batchResultToken) {
        zzab.zzb(batchResultToken.mId < this.f183rK.length, "The result token does not belong to this batch");
        return (R) this.f183rK[batchResultToken.mId].await(0L, TimeUnit.MILLISECONDS);
    }
}
