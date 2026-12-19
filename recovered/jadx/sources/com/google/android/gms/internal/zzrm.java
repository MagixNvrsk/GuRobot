package com.google.android.gms.internal;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class zzrm implements ThreadFactory {

    /* JADX INFO: renamed from: Br */
    private final String f910Br;

    /* JADX INFO: renamed from: Bs */
    private final AtomicInteger f911Bs;

    /* JADX INFO: renamed from: Bt */
    private final ThreadFactory f912Bt;
    private final int mPriority;

    public zzrm(String str) {
        this(str, 0);
    }

    public zzrm(String str, int i) {
        this.f911Bs = new AtomicInteger();
        this.f912Bt = Executors.defaultThreadFactory();
        this.f910Br = (String) com.google.android.gms.common.internal.zzab.zzb(str, "Name must not be null");
        this.mPriority = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f912Bt.newThread(new zzrn(runnable, this.mPriority));
        String str = this.f910Br;
        threadNewThread.setName(new StringBuilder(String.valueOf(str).length() + 13).append(str).append("[").append(this.f911Bs.getAndIncrement()).append("]").toString());
        return threadNewThread;
    }
}
