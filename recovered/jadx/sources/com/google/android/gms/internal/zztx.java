package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.flags.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public class zztx {
    private boolean zzamt = false;

    /* JADX INFO: renamed from: OS */
    private zzty f927OS = null;

    public void initialize(Context context) {
        synchronized (this) {
            if (this.zzamt) {
                return;
            }
            try {
                this.f927OS = zzty.zza.asInterface(zzsb.zza(context, zzsb.f917KI, ModuleDescriptor.MODULE_ID).zziu("com.google.android.gms.flags.impl.FlagProviderImpl"));
                this.f927OS.init(com.google.android.gms.dynamic.zze.zzac(context));
                this.zzamt = true;
            } catch (RemoteException | zzsb.zza e) {
                Log.w("FlagValueProvider", "Failed to initialize flags module.", e);
            }
        }
    }

    public <T> T zzb(zztv<T> zztvVar) {
        synchronized (this) {
            if (this.zzamt) {
                return zztvVar.zza(this.f927OS);
            }
            return zztvVar.zzjw();
        }
    }
}
