package com.facebook.imagepipeline.memory;

import com.facebook.infer.annotation.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
public class BitmapCounterProvider {

    /* JADX INFO: renamed from: KB */
    private static final long f107KB = 1024;
    public static final int MAX_BITMAP_COUNT = 384;
    public static final int MAX_BITMAP_TOTAL_SIZE = getMaxSizeHardCap();

    /* JADX INFO: renamed from: MB */
    private static final long f108MB = 1048576;
    private static volatile BitmapCounter sBitmapCounter;

    private static int getMaxSizeHardCap() {
        int maxMemory = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) maxMemory) > 16777216 ? (maxMemory / 4) * 3 : maxMemory / 2;
    }

    @ThreadSafe
    public static BitmapCounter get() {
        if (sBitmapCounter == null) {
            synchronized (BitmapCounterProvider.class) {
                if (sBitmapCounter == null) {
                    sBitmapCounter = new BitmapCounter(MAX_BITMAP_COUNT, MAX_BITMAP_TOTAL_SIZE);
                }
            }
        }
        return sBitmapCounter;
    }
}
