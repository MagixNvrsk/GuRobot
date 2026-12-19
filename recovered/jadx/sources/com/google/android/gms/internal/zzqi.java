package com.google.android.gms.internal;

import android.app.Activity;
import android.support.v4.app.FragmentActivity;

/* JADX INFO: loaded from: classes.dex */
public class zzqi {

    /* JADX INFO: renamed from: vl */
    private final Object f840vl;

    public zzqi(Activity activity) {
        com.google.android.gms.common.internal.zzab.zzb(activity, "Activity must not be null");
        com.google.android.gms.common.internal.zzab.zzb(com.google.android.gms.common.util.zzs.zzavn() || (activity instanceof FragmentActivity), "This Activity is not supported before platform version 11 (3.0 Honeycomb). Please use FragmentActivity instead.");
        this.f840vl = activity;
    }

    public boolean zzaqq() {
        return this.f840vl instanceof FragmentActivity;
    }

    public Activity zzaqr() {
        return (Activity) this.f840vl;
    }

    public FragmentActivity zzaqs() {
        return (FragmentActivity) this.f840vl;
    }
}
