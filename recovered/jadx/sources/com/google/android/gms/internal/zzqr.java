package com.google.android.gms.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzqr {

    /* JADX INFO: renamed from: uE */
    private static final ExecutorService f852uE = new ThreadPoolExecutor(0, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzrm("GAC_Transform"));

    public static ExecutorService zzaqc() {
        return f852uE;
    }
}
