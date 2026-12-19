package com.google.android.gms.common.stats;

import android.os.SystemClock;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class zze {

    /* JADX INFO: renamed from: AH */
    private final long f511AH;

    /* JADX INFO: renamed from: AI */
    private final int f512AI;

    /* JADX INFO: renamed from: AJ */
    private final SimpleArrayMap<String, Long> f513AJ;

    public zze() {
        this.f511AH = 60000L;
        this.f512AI = 10;
        this.f513AJ = new SimpleArrayMap<>(10);
    }

    public zze(int i, long j) {
        this.f511AH = j;
        this.f512AI = i;
        this.f513AJ = new SimpleArrayMap<>();
    }

    private void zze(long j, long j2) {
        for (int size = this.f513AJ.size() - 1; size >= 0; size--) {
            if (j2 - this.f513AJ.valueAt(size).longValue() > j) {
                this.f513AJ.removeAt(size);
            }
        }
    }

    public Long zzhx(String str) {
        Long lPut;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f511AH;
        synchronized (this) {
            while (this.f513AJ.size() >= this.f512AI) {
                zze(j, jElapsedRealtime);
                j /= 2;
                Log.w("ConnectionTracker", new StringBuilder(94).append("The max capacity ").append(this.f512AI).append(" is not enough. Current durationThreshold is: ").append(j).toString());
            }
            lPut = this.f513AJ.put(str, Long.valueOf(jElapsedRealtime));
        }
        return lPut;
    }

    public boolean zzhy(String str) {
        boolean z;
        synchronized (this) {
            z = this.f513AJ.remove(str) != null;
        }
        return z;
    }
}
