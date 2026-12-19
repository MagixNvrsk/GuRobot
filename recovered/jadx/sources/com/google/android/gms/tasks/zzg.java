package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
class zzg<TResult> {
    private Queue<zzf<TResult>> aDr;
    private boolean aDs;
    private final Object zzail = new Object();

    zzg() {
    }

    public void zza(@NonNull Task<TResult> task) {
        zzf<TResult> zzfVarPoll;
        synchronized (this.zzail) {
            if (this.aDr == null || this.aDs) {
                return;
            }
            this.aDs = true;
            while (true) {
                synchronized (this.zzail) {
                    zzfVarPoll = this.aDr.poll();
                    if (zzfVarPoll == null) {
                        this.aDs = false;
                        return;
                    }
                }
                zzfVarPoll.onComplete(task);
            }
        }
    }

    public void zza(@NonNull zzf<TResult> zzfVar) {
        synchronized (this.zzail) {
            if (this.aDr == null) {
                this.aDr = new ArrayDeque();
            }
            this.aDr.add(zzfVar);
        }
    }
}
