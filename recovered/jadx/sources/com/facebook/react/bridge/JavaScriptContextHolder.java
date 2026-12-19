package com.facebook.react.bridge;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public class JavaScriptContextHolder {

    @GuardedBy("this")
    private long mContext;

    public JavaScriptContextHolder(long context) {
        this.mContext = context;
    }

    @GuardedBy("this")
    public long get() {
        return this.mContext;
    }

    public synchronized void clear() {
        this.mContext = 0L;
    }
}
