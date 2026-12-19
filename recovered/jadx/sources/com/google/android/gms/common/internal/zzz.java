package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.zzrp;

/* JADX INFO: loaded from: classes.dex */
public class zzz {

    /* JADX INFO: renamed from: ze */
    private static String f430ze;

    /* JADX INFO: renamed from: zf */
    private static int f431zf;
    private static Object zzamr = new Object();
    private static boolean zzbyu;

    public static String zzcf(Context context) {
        zzch(context);
        return f430ze;
    }

    public static int zzcg(Context context) {
        zzch(context);
        return f431zf;
    }

    private static void zzch(Context context) {
        synchronized (zzamr) {
            if (zzbyu) {
                return;
            }
            zzbyu = true;
            try {
                Bundle bundle = zzrp.zzcq(context).getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                f430ze = bundle.getString("com.google.app.id");
                f431zf = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("MetadataValueReader", "This should never happen.", e);
            }
        }
    }
}
