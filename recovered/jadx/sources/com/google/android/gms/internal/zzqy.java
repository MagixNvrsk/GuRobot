package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class zzqy {

    /* JADX INFO: renamed from: vF */
    private static final zzpm.zza<?, ?>[] f871vF = new zzpm.zza[0];

    /* JADX INFO: renamed from: ui */
    private final Map<Api.zzc<?>, Api.zze> f872ui;

    /* JADX INFO: renamed from: vG */
    final Set<zzpm.zza<?, ?>> f873vG;

    /* JADX INFO: renamed from: vH */
    private final zzb f874vH;

    /* JADX INFO: renamed from: vI */
    private zzc f875vI;

    private static class zza implements IBinder.DeathRecipient, zzb {

        /* JADX INFO: renamed from: vK */
        private final WeakReference<zzpm.zza<?, ?>> f877vK;

        /* JADX INFO: renamed from: vL */
        private final WeakReference<com.google.android.gms.common.api.zzd> f878vL;

        /* JADX INFO: renamed from: vM */
        private final WeakReference<IBinder> f879vM;

        private zza(zzpm.zza<?, ?> zzaVar, com.google.android.gms.common.api.zzd zzdVar, IBinder iBinder) {
            this.f878vL = new WeakReference<>(zzdVar);
            this.f877vK = new WeakReference<>(zzaVar);
            this.f879vM = new WeakReference<>(iBinder);
        }

        private void zzaqg() {
            zzpm.zza<?, ?> zzaVar = this.f877vK.get();
            com.google.android.gms.common.api.zzd zzdVar = this.f878vL.get();
            if (zzdVar != null && zzaVar != null) {
                zzdVar.remove(zzaVar.zzaoj().intValue());
            }
            IBinder iBinder = this.f879vM.get();
            if (this.f879vM != null) {
                iBinder.unlinkToDeath(this, 0);
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            zzaqg();
        }

        @Override // com.google.android.gms.internal.zzqy.zzb
        public void zzh(zzpm.zza<?, ?> zzaVar) {
            zzaqg();
        }
    }

    interface zzb {
        void zzh(zzpm.zza<?, ?> zzaVar);
    }

    interface zzc {
        void zzaqn();
    }

    public zzqy(Api.zzc<?> zzcVar, Api.zze zzeVar) {
        this.f873vG = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.f874vH = new zzb() { // from class: com.google.android.gms.internal.zzqy.1
            @Override // com.google.android.gms.internal.zzqy.zzb
            public void zzh(zzpm.zza<?, ?> zzaVar) {
                zzqy.this.f873vG.remove(zzaVar);
                if (zzaVar.zzaoj() != null && zzqy.zza(zzqy.this) != null) {
                    zzqy.zza(zzqy.this).remove(zzaVar.zzaoj().intValue());
                }
                if (zzqy.this.f875vI == null || !zzqy.this.f873vG.isEmpty()) {
                    return;
                }
                zzqy.this.f875vI.zzaqn();
            }
        };
        this.f875vI = null;
        this.f872ui = new ArrayMap();
        this.f872ui.put(zzcVar, zzeVar);
    }

    public zzqy(Map<Api.zzc<?>, Api.zze> map) {
        this.f873vG = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.f874vH = new zzb() { // from class: com.google.android.gms.internal.zzqy.1
            @Override // com.google.android.gms.internal.zzqy.zzb
            public void zzh(zzpm.zza<?, ?> zzaVar) {
                zzqy.this.f873vG.remove(zzaVar);
                if (zzaVar.zzaoj() != null && zzqy.zza(zzqy.this) != null) {
                    zzqy.zza(zzqy.this).remove(zzaVar.zzaoj().intValue());
                }
                if (zzqy.this.f875vI == null || !zzqy.this.f873vG.isEmpty()) {
                    return;
                }
                zzqy.this.f875vI.zzaqn();
            }
        };
        this.f875vI = null;
        this.f872ui = map;
    }

    static /* synthetic */ com.google.android.gms.common.api.zzd zza(zzqy zzqyVar) {
        return null;
    }

    private static void zza(zzpm.zza<?, ?> zzaVar, com.google.android.gms.common.api.zzd zzdVar, IBinder iBinder) {
        if (zzaVar.isReady()) {
            zzaVar.zza(new zza(zzaVar, zzdVar, iBinder));
            return;
        }
        if (iBinder == null || !iBinder.isBinderAlive()) {
            zzaVar.zza((zzb) null);
            zzaVar.cancel();
            zzdVar.remove(zzaVar.zzaoj().intValue());
        } else {
            zza zzaVar2 = new zza(zzaVar, zzdVar, iBinder);
            zzaVar.zza(zzaVar2);
            try {
                iBinder.linkToDeath(zzaVar2, 0);
            } catch (RemoteException e) {
                zzaVar.cancel();
                zzdVar.remove(zzaVar.zzaoj().intValue());
            }
        }
    }

    public void dump(PrintWriter printWriter) {
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f873vG.size());
    }

    public void release() {
        for (zzpm.zza zzaVar : (zzpm.zza[]) this.f873vG.toArray(f871vF)) {
            zzaVar.zza((zzb) null);
            if (zzaVar.zzaoj() != null) {
                zzaVar.zzaor();
                zza(zzaVar, null, this.f872ui.get(zzaVar.zzans()).zzanv());
                this.f873vG.remove(zzaVar);
            } else if (zzaVar.zzaov()) {
                this.f873vG.remove(zzaVar);
            }
        }
    }

    public void zza(zzc zzcVar) {
        if (this.f873vG.isEmpty()) {
            zzcVar.zzaqn();
        }
        this.f875vI = zzcVar;
    }

    public void zzaqz() {
        for (zzpm.zza zzaVar : (zzpm.zza[]) this.f873vG.toArray(f871vF)) {
            zzaVar.zzaa(new Status(8, "The connection to Google Play services was lost"));
        }
    }

    public boolean zzara() {
        for (zzpm.zza zzaVar : (zzpm.zza[]) this.f873vG.toArray(f871vF)) {
            if (!zzaVar.isReady()) {
                return true;
            }
        }
        return false;
    }

    <A extends Api.zzb> void zzg(zzpm.zza<? extends Result, A> zzaVar) {
        this.f873vG.add(zzaVar);
        zzaVar.zza(this.f874vH);
    }
}
