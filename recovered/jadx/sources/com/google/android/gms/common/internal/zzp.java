package com.google.android.gms.common.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class zzp {

    /* JADX INFO: renamed from: za */
    public static final int f426za = 23 - " PII_LOG".length();

    /* JADX INFO: renamed from: zb */
    private static final String f427zb = null;

    /* JADX INFO: renamed from: zc */
    private final String f428zc;

    /* JADX INFO: renamed from: zd */
    private final String f429zd;

    public zzp(String str) {
        this(str, null);
    }

    public zzp(String str, String str2) {
        zzab.zzb(str, "log tag cannot be null");
        zzab.zzb(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f428zc = str;
        if (str2 == null || str2.length() <= 0) {
            this.f429zd = null;
        } else {
            this.f429zd = str2;
        }
    }

    private String zzhp(String str) {
        return this.f429zd == null ? str : this.f429zd.concat(str);
    }

    public void zzae(String str, String str2) {
        if (zzgg(3)) {
            Log.d(str, zzhp(str2));
        }
    }

    public void zzaf(String str, String str2) {
        if (zzgg(5)) {
            Log.w(str, zzhp(str2));
        }
    }

    public void zzag(String str, String str2) {
        if (zzgg(6)) {
            Log.e(str, zzhp(str2));
        }
    }

    public void zzb(String str, String str2, Throwable th) {
        if (zzgg(4)) {
            Log.i(str, zzhp(str2), th);
        }
    }

    public void zzc(String str, String str2, Throwable th) {
        if (zzgg(5)) {
            Log.w(str, zzhp(str2), th);
        }
    }

    public void zzd(String str, String str2, Throwable th) {
        if (zzgg(6)) {
            Log.e(str, zzhp(str2), th);
        }
    }

    public void zze(String str, String str2, Throwable th) {
        if (zzgg(7)) {
            Log.e(str, zzhp(str2), th);
            Log.wtf(str, zzhp(str2), th);
        }
    }

    public boolean zzgg(int i) {
        return Log.isLoggable(this.f428zc, i);
    }
}
