package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class zzi {

    /* JADX INFO: renamed from: AX */
    private static Boolean f518AX;

    /* JADX INFO: renamed from: AY */
    private static Boolean f519AY;

    /* JADX INFO: renamed from: AZ */
    private static Boolean f520AZ;

    /* JADX INFO: renamed from: Ba */
    private static Boolean f521Ba;

    public static boolean zzb(Resources resources) {
        if (resources == null) {
            return false;
        }
        if (f518AX == null) {
            f518AX = Boolean.valueOf((zzs.zzavn() && ((resources.getConfiguration().screenLayout & 15) > 3)) || zzc(resources));
        }
        return f518AX.booleanValue();
    }

    @TargetApi(13)
    private static boolean zzc(Resources resources) {
        if (f519AY == null) {
            Configuration configuration = resources.getConfiguration();
            f519AY = Boolean.valueOf(zzs.zzavp() && (configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600);
        }
        return f519AY.booleanValue();
    }

    @TargetApi(20)
    public static boolean zzck(Context context) {
        if (f520AZ == null) {
            f520AZ = Boolean.valueOf(zzs.zzavv() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return f520AZ.booleanValue();
    }

    @TargetApi(21)
    public static boolean zzcl(Context context) {
        if (f521Ba == null) {
            f521Ba = Boolean.valueOf(zzs.zzavx() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f521Ba.booleanValue();
    }
}
