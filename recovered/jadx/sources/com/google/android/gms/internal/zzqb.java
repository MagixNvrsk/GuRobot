package com.google.android.gms.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzqb {

    /* JADX INFO: renamed from: uE */
    private static final ExecutorService f795uE = Executors.newFixedThreadPool(2, new zzrm("GAC_Executor"));

    public static ExecutorService zzaqc() {
        return f795uE;
    }
}
