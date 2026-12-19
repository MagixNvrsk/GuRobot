package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
public final class zzann {
    public static void zzbo(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T zzy(T t) {
        if (t == null) {
            throw new NullPointerException();
        }
        return t;
    }
}
