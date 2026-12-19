package com.google.android.gms.common.api;

import com.google.android.gms.internal.zzpo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Batch extends zzpo<BatchResult> {

    /* JADX INFO: renamed from: rH */
    private int f175rH;

    /* JADX INFO: renamed from: rI */
    private boolean f176rI;

    /* JADX INFO: renamed from: rJ */
    private boolean f177rJ;

    /* JADX INFO: renamed from: rK */
    private final PendingResult<?>[] f178rK;
    private final Object zzail;

    public static final class Builder {

        /* JADX INFO: renamed from: gY */
        private GoogleApiClient f180gY;

        /* JADX INFO: renamed from: rM */
        private List<PendingResult<?>> f181rM = new ArrayList();

        public Builder(GoogleApiClient googleApiClient) {
            this.f180gY = googleApiClient;
        }

        public <R extends Result> BatchResultToken<R> add(PendingResult<R> pendingResult) {
            BatchResultToken<R> batchResultToken = new BatchResultToken<>(this.f181rM.size());
            this.f181rM.add(pendingResult);
            return batchResultToken;
        }

        public Batch build() {
            return new Batch(this.f181rM, this.f180gY);
        }
    }

    private Batch(List<PendingResult<?>> list, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.zzail = new Object();
        this.f175rH = list.size();
        this.f178rK = new PendingResult[this.f175rH];
        if (list.isEmpty()) {
            zzc(new BatchResult(Status.f208sq, this.f178rK));
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return;
            }
            PendingResult<?> pendingResult = list.get(i2);
            this.f178rK[i2] = pendingResult;
            pendingResult.zza(new PendingResult.zza() { // from class: com.google.android.gms.common.api.Batch.1
                @Override // com.google.android.gms.common.api.PendingResult.zza
                public void zzv(Status status) {
                    synchronized (Batch.this.zzail) {
                        if (Batch.this.isCanceled()) {
                            return;
                        }
                        if (status.isCanceled()) {
                            Batch.this.f177rJ = true;
                        } else if (!status.isSuccess()) {
                            Batch.this.f176rI = true;
                        }
                        Batch.zzb(Batch.this);
                        if (Batch.this.f175rH == 0) {
                            if (Batch.this.f177rJ) {
                                Batch.super.cancel();
                            } else {
                                Batch.this.zzc(new BatchResult(Batch.this.f176rI ? new Status(13) : Status.f208sq, Batch.this.f178rK));
                            }
                        }
                    }
                }
            });
            i = i2 + 1;
        }
    }

    static /* synthetic */ int zzb(Batch batch) {
        int i = batch.f175rH;
        batch.f175rH = i - 1;
        return i;
    }

    @Override // com.google.android.gms.internal.zzpo, com.google.android.gms.common.api.PendingResult
    public void cancel() {
        super.cancel();
        for (PendingResult<?> pendingResult : this.f178rK) {
            pendingResult.cancel();
        }
    }

    @Override // com.google.android.gms.internal.zzpo
    /* JADX INFO: renamed from: createFailedResult, reason: merged with bridge method [inline-methods] */
    public BatchResult zzc(Status status) {
        return new BatchResult(status, this.f178rK);
    }
}
