package com.google.android.gms.internal;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class zztw {
    private final Collection<zztv> zzaxr = new ArrayList();
    private final Collection<zztv.zzd> zzaxs = new ArrayList();
    private final Collection<zztv.zzd> zzaxt = new ArrayList();

    public static void initialize(Context context) {
        zztz.zzbeu().initialize(context);
    }

    public void zza(zztv zztvVar) {
        this.zzaxr.add(zztvVar);
    }
}
