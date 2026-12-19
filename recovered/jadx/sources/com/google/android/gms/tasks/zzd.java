package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class zzd<TResult> implements zzf<TResult> {
    private OnFailureListener aDn;
    private final Executor avv;
    private final Object zzail = new Object();

    public zzd(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.avv = executor;
        this.aDn = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.zzf
    public void cancel() {
        synchronized (this.zzail) {
            this.aDn = null;
        }
    }

    @Override // com.google.android.gms.tasks.zzf
    public void onComplete(@NonNull final Task<TResult> task) {
        if (task.isSuccessful()) {
            return;
        }
        synchronized (this.zzail) {
            if (this.aDn != null) {
                this.avv.execute(new Runnable() { // from class: com.google.android.gms.tasks.zzd.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (zzd.this.zzail) {
                            if (zzd.this.aDn != null) {
                                zzd.this.aDn.onFailure(task.getException());
                            }
                        }
                    }
                });
            }
        }
    }
}
