package com.google.android.gms.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.C0716R;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzqf {

    /* JADX INFO: renamed from: vd */
    private static zzqf f832vd;
    private static Object zzamr = new Object();

    /* JADX INFO: renamed from: ve */
    private final String f833ve;

    /* JADX INFO: renamed from: vf */
    private final Status f834vf;

    /* JADX INFO: renamed from: vg */
    private final String f835vg;

    /* JADX INFO: renamed from: vh */
    private final String f836vh;

    /* JADX INFO: renamed from: vi */
    private final String f837vi;

    /* JADX INFO: renamed from: vj */
    private final boolean f838vj;

    /* JADX INFO: renamed from: vk */
    private final boolean f839vk;
    private final String zzcjf;

    zzqf(Context context) {
        boolean z = true;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(C0716R.string.common_google_play_services_unknown_issue));
        if (identifier != 0) {
            boolean z2 = resources.getInteger(identifier) != 0;
            this.f839vk = z2 ? false : true;
            z = z2;
        } else {
            this.f839vk = false;
        }
        this.f838vj = z;
        com.google.android.gms.common.internal.zzai zzaiVar = new com.google.android.gms.common.internal.zzai(context);
        this.f835vg = zzaiVar.getString("firebase_database_url");
        this.f837vi = zzaiVar.getString("google_storage_bucket");
        this.f836vh = zzaiVar.getString("gcm_defaultSenderId");
        this.f833ve = zzaiVar.getString("google_api_key");
        String strZzcf = com.google.android.gms.common.internal.zzz.zzcf(context);
        strZzcf = strZzcf == null ? zzaiVar.getString("google_app_id") : strZzcf;
        if (TextUtils.isEmpty(strZzcf)) {
            this.f834vf = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.zzcjf = null;
        } else {
            this.zzcjf = strZzcf;
            this.f834vf = Status.f208sq;
        }
    }

    zzqf(String str, boolean z) {
        this(str, z, null, null, null);
    }

    zzqf(String str, boolean z, String str2, String str3, String str4) {
        this.zzcjf = str;
        this.f833ve = null;
        this.f834vf = Status.f208sq;
        this.f838vj = z;
        this.f839vk = !z;
        this.f835vg = str2;
        this.f836vh = str4;
        this.f837vi = str3;
    }

    public static String zzaqo() {
        return zzgx("getGoogleAppId").zzcjf;
    }

    public static boolean zzaqp() {
        return zzgx("isMeasurementExplicitlyDisabled").f839vk;
    }

    public static Status zzc(Context context, String str, boolean z) {
        Status statusZzgw;
        com.google.android.gms.common.internal.zzab.zzb(context, "Context must not be null.");
        com.google.android.gms.common.internal.zzab.zzh(str, "App ID must be nonempty.");
        synchronized (zzamr) {
            if (f832vd != null) {
                statusZzgw = f832vd.zzgw(str);
            } else {
                f832vd = new zzqf(str, z);
                statusZzgw = f832vd.f834vf;
            }
        }
        return statusZzgw;
    }

    public static Status zzcb(Context context) {
        Status status;
        com.google.android.gms.common.internal.zzab.zzb(context, "Context must not be null.");
        synchronized (zzamr) {
            if (f832vd == null) {
                f832vd = new zzqf(context);
            }
            status = f832vd.f834vf;
        }
        return status;
    }

    private static zzqf zzgx(String str) {
        zzqf zzqfVar;
        synchronized (zzamr) {
            if (f832vd == null) {
                throw new IllegalStateException(new StringBuilder(String.valueOf(str).length() + 34).append("Initialize must be called before ").append(str).append(".").toString());
            }
            zzqfVar = f832vd;
        }
        return zzqfVar;
    }

    Status zzgw(String str) {
        if (this.zzcjf == null || this.zzcjf.equals(str)) {
            return Status.f208sq;
        }
        String str2 = this.zzcjf;
        return new Status(10, new StringBuilder(String.valueOf(str2).length() + 97).append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '").append(str2).append("'.").toString());
    }
}
