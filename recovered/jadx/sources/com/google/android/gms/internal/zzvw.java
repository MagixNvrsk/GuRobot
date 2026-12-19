package com.google.android.gms.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class zzvw {

    /* JADX INFO: renamed from: AK */
    private final String f942AK;

    /* JADX INFO: renamed from: AM */
    private final String f943AM;
    private WorkSource aaW;
    private final PowerManager.WakeLock aug;
    private final int auh;
    private final String aui;
    private boolean auj;
    private int auk;
    private int aul;
    private final Context mContext;
    private static String TAG = "WakeLock";
    private static String auf = "*gcore*:";
    private static boolean DEBUG = false;

    public zzvw(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzvw(Context context, int i, String str, String str2, String str3) {
        this(context, i, str, str2, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzvw(Context context, int i, String str, String str2, String str3, String str4) {
        this.auj = true;
        com.google.android.gms.common.internal.zzab.zzh(str, "Wake lock name can NOT be empty");
        this.auh = i;
        this.aui = str2;
        this.f943AM = str4;
        this.mContext = context.getApplicationContext();
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f942AK = str;
        } else {
            String strValueOf = String.valueOf(auf);
            String strValueOf2 = String.valueOf(str);
            this.f942AK = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        this.aug = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (com.google.android.gms.common.util.zzz.zzco(this.mContext)) {
            this.aaW = com.google.android.gms.common.util.zzz.zzr(context, com.google.android.gms.common.util.zzw.zzib(str3) ? context.getPackageName() : str3);
            zzc(this.aaW);
        }
    }

    private void zzd(WorkSource workSource) {
        try {
            this.aug.setWorkSource(workSource);
        } catch (IllegalArgumentException e) {
            Log.wtf(TAG, e.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x001f, B:14:0x0042, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x001f, B:14:0x0042, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    private void zzl(String str, long j) {
        boolean zZznz = zznz(str);
        String strZzp = zzp(str, zZznz);
        synchronized (this) {
            if (this.auj) {
                int i = this.auk;
                this.auk = i + 1;
                if (i == 0 || zZznz) {
                    com.google.android.gms.common.stats.zzh.zzavi().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aug, strZzp), 7, this.f942AK, strZzp, this.f943AM, this.auh, com.google.android.gms.common.util.zzz.zzb(this.aaW), j);
                    this.aul++;
                } else if (!this.auj && this.aul == 0) {
                    com.google.android.gms.common.stats.zzh.zzavi().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aug, strZzp), 7, this.f942AK, strZzp, this.f943AM, this.auh, com.google.android.gms.common.util.zzz.zzb(this.aaW), j);
                    this.aul++;
                }
            } else if (!this.auj) {
                com.google.android.gms.common.stats.zzh.zzavi().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aug, strZzp), 7, this.f942AK, strZzp, this.f943AM, this.auh, com.google.android.gms.common.util.zzz.zzb(this.aaW), j);
                this.aul++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x0020, B:14:0x0043, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x0020, B:14:0x0043, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    private void zzny(String str) {
        boolean zZznz = zznz(str);
        String strZzp = zzp(str, zZznz);
        synchronized (this) {
            if (this.auj) {
                int i = this.auk - 1;
                this.auk = i;
                if (i == 0 || zZznz) {
                    com.google.android.gms.common.stats.zzh.zzavi().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aug, strZzp), 8, this.f942AK, strZzp, this.f943AM, this.auh, com.google.android.gms.common.util.zzz.zzb(this.aaW));
                    this.aul--;
                } else if (!this.auj && this.aul == 1) {
                    com.google.android.gms.common.stats.zzh.zzavi().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aug, strZzp), 8, this.f942AK, strZzp, this.f943AM, this.auh, com.google.android.gms.common.util.zzz.zzb(this.aaW));
                    this.aul--;
                }
            } else if (!this.auj) {
                com.google.android.gms.common.stats.zzh.zzavi().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aug, strZzp), 8, this.f942AK, strZzp, this.f943AM, this.auh, com.google.android.gms.common.util.zzz.zzb(this.aaW));
                this.aul--;
            }
        }
    }

    private boolean zznz(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.aui)) ? false : true;
    }

    private String zzp(String str, boolean z) {
        return (this.auj && z) ? str : this.aui;
    }

    public void acquire(long j) {
        if (!com.google.android.gms.common.util.zzs.zzavq() && this.auj) {
            String str = TAG;
            String strValueOf = String.valueOf(this.f942AK);
            Log.wtf(str, strValueOf.length() != 0 ? "Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: ".concat(strValueOf) : new String("Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: "));
        }
        zzl(null, j);
        this.aug.acquire(j);
    }

    public boolean isHeld() {
        return this.aug.isHeld();
    }

    public void release() {
        zzny(null);
        this.aug.release();
    }

    public void setReferenceCounted(boolean z) {
        this.aug.setReferenceCounted(z);
        this.auj = z;
    }

    public void zzc(WorkSource workSource) {
        if (workSource == null || !com.google.android.gms.common.util.zzz.zzco(this.mContext)) {
            return;
        }
        if (this.aaW != null) {
            this.aaW.add(workSource);
        } else {
            this.aaW = workSource;
        }
        zzd(this.aaW);
    }
}
