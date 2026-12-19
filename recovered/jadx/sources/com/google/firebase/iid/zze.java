package com.google.firebase.iid;

import android.support.annotation.Nullable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class zze {
    private static final Object zzamr = new Object();
    private final zzg baH;

    zze(zzg zzgVar) {
        this.baH = zzgVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b A[Catch: all -> 0x002d, DONT_GENERATE, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0014, B:8:0x001d, B:10:0x0026, B:11:0x0029, B:13:0x002b), top: B:18:0x0005 }] */
    @Nullable
    String zzcxa() {
        String str = null;
        synchronized (zzamr) {
            String string = this.baH.zzcxb().getString("topic_operaion_queue", null);
            if (string != null) {
                String[] strArrSplit = string.split(",");
                if (strArrSplit.length > 1 && !TextUtils.isEmpty(strArrSplit[1])) {
                    str = strArrSplit[1];
                }
            }
        }
        return str;
    }

    void zzsv(String str) {
        synchronized (zzamr) {
            String string = this.baH.zzcxb().getString("topic_operaion_queue", "");
            String strValueOf = String.valueOf(",");
            this.baH.zzcxb().edit().putString("topic_operaion_queue", new StringBuilder(String.valueOf(string).length() + 0 + String.valueOf(strValueOf).length() + String.valueOf(str).length()).append(string).append(strValueOf).append(str).toString()).apply();
        }
    }

    boolean zzsz(String str) {
        boolean z;
        synchronized (zzamr) {
            String string = this.baH.zzcxb().getString("topic_operaion_queue", "");
            String strValueOf = String.valueOf(",");
            String strValueOf2 = String.valueOf(str);
            if (string.startsWith(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf))) {
                String strValueOf3 = String.valueOf(",");
                String strValueOf4 = String.valueOf(str);
                this.baH.zzcxb().edit().putString("topic_operaion_queue", string.substring((strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)).length())).apply();
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
