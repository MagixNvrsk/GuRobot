package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes.dex */
public final class zzj {

    /* JADX INFO: renamed from: Bc */
    private static long f523Bc;

    /* JADX INFO: renamed from: Bb */
    private static IntentFilter f522Bb = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    /* JADX INFO: renamed from: Bd */
    private static float f524Bd = Float.NaN;

    @TargetApi(20)
    public static boolean zzb(PowerManager powerManager) {
        return zzs.zzavv() ? powerManager.isInteractive() : powerManager.isScreenOn();
    }

    @TargetApi(20)
    public static int zzcm(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, f522Bb);
        boolean z = ((intentRegisterReceiver == null ? 0 : intentRegisterReceiver.getIntExtra("plugged", 0)) & 7) != 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ((zzb(powerManager) ? 1 : 0) << 1) | (z ? 1 : 0);
    }

    public static synchronized float zzcn(Context context) {
        float f;
        if (SystemClock.elapsedRealtime() - f523Bc >= 60000 || Float.isNaN(f524Bd)) {
            Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, f522Bb);
            if (intentRegisterReceiver != null) {
                f524Bd = intentRegisterReceiver.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            }
            f523Bc = SystemClock.elapsedRealtime();
            f = f524Bd;
        } else {
            f = f524Bd;
        }
        return f;
    }
}
