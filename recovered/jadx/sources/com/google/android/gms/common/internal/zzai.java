package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.C0716R;

/* JADX INFO: loaded from: classes.dex */
public class zzai {

    /* JADX INFO: renamed from: zo */
    private final Resources f325zo;

    /* JADX INFO: renamed from: zp */
    private final String f326zp;

    public zzai(Context context) {
        zzab.zzy(context);
        this.f325zo = context.getResources();
        this.f326zp = this.f325zo.getResourcePackageName(C0716R.string.common_google_play_services_unknown_issue);
    }

    public String getString(String str) {
        int identifier = this.f325zo.getIdentifier(str, "string", this.f326zp);
        if (identifier == 0) {
            return null;
        }
        return this.f325zo.getString(identifier);
    }
}
