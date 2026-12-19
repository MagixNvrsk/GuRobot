package com.google.android.gms.common.internal;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzn extends zzm implements Handler.Callback {
    private final Handler mHandler;

    /* JADX INFO: renamed from: yN */
    private final HashMap<zza, zzb> f411yN = new HashMap<>();

    /* JADX INFO: renamed from: yO */
    private final com.google.android.gms.common.stats.zzb f412yO = com.google.android.gms.common.stats.zzb.zzaux();

    /* JADX INFO: renamed from: yP */
    private final long f413yP = 5000;
    private final Context zzaql;

    private static final class zza {

        /* JADX INFO: renamed from: yQ */
        private final String f414yQ;

        /* JADX INFO: renamed from: yR */
        private final ComponentName f415yR;
        private final String zzcvc;

        public zza(ComponentName componentName) {
            this.zzcvc = null;
            this.f414yQ = null;
            this.f415yR = (ComponentName) zzab.zzy(componentName);
        }

        public zza(String str, String str2) {
            this.zzcvc = zzab.zzhr(str);
            this.f414yQ = zzab.zzhr(str2);
            this.f415yR = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return zzaa.equal(this.zzcvc, zzaVar.zzcvc) && zzaa.equal(this.f415yR, zzaVar.f415yR);
        }

        public int hashCode() {
            return zzaa.hashCode(this.zzcvc, this.f415yR);
        }

        public String toString() {
            return this.zzcvc == null ? this.f415yR.flattenToString() : this.zzcvc;
        }

        public Intent zzasy() {
            return this.zzcvc != null ? new Intent(this.zzcvc).setPackage(this.f414yQ) : new Intent().setComponent(this.f415yR);
        }
    }

    private final class zzb {

        /* JADX INFO: renamed from: xL */
        private IBinder f416xL;

        /* JADX INFO: renamed from: yR */
        private ComponentName f417yR;

        /* JADX INFO: renamed from: yU */
        private boolean f420yU;

        /* JADX INFO: renamed from: yV */
        private final zza f421yV;

        /* JADX INFO: renamed from: yS */
        private final zza f418yS = new zza();

        /* JADX INFO: renamed from: yT */
        private final Set<ServiceConnection> f419yT = new HashSet();
        private int mState = 2;

        public class zza implements ServiceConnection {
            public zza() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (zzn.this.f411yN) {
                    zzb.this.f416xL = iBinder;
                    zzb.this.f417yR = componentName;
                    Iterator it = zzb.this.f419yT.iterator();
                    while (it.hasNext()) {
                        ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                    }
                    zzb.this.mState = 1;
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                synchronized (zzn.this.f411yN) {
                    zzb.this.f416xL = null;
                    zzb.this.f417yR = componentName;
                    Iterator it = zzb.this.f419yT.iterator();
                    while (it.hasNext()) {
                        ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                    }
                    zzb.this.mState = 2;
                }
            }
        }

        public zzb(zza zzaVar) {
            this.f421yV = zzaVar;
        }

        public IBinder getBinder() {
            return this.f416xL;
        }

        public ComponentName getComponentName() {
            return this.f417yR;
        }

        public int getState() {
            return this.mState;
        }

        public boolean isBound() {
            return this.f420yU;
        }

        public void zza(ServiceConnection serviceConnection, String str) {
            zzn.this.f412yO.zza(zzn.this.zzaql, serviceConnection, str, this.f421yV.zzasy());
            this.f419yT.add(serviceConnection);
        }

        public boolean zza(ServiceConnection serviceConnection) {
            return this.f419yT.contains(serviceConnection);
        }

        public boolean zzasz() {
            return this.f419yT.isEmpty();
        }

        public void zzb(ServiceConnection serviceConnection, String str) {
            zzn.this.f412yO.zzb(zzn.this.zzaql, serviceConnection);
            this.f419yT.remove(serviceConnection);
        }

        @TargetApi(14)
        public void zzhm(String str) {
            this.mState = 3;
            this.f420yU = zzn.this.f412yO.zza(zzn.this.zzaql, str, this.f421yV.zzasy(), this.f418yS, 129);
            if (this.f420yU) {
                return;
            }
            this.mState = 2;
            try {
                zzn.this.f412yO.zza(zzn.this.zzaql, this.f418yS);
            } catch (IllegalArgumentException e) {
            }
        }

        public void zzhn(String str) {
            zzn.this.f412yO.zza(zzn.this.zzaql, this.f418yS);
            this.f420yU = false;
            this.mState = 2;
        }
    }

    zzn(Context context) {
        this.zzaql = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
    }

    private boolean zza(zza zzaVar, ServiceConnection serviceConnection, String str) {
        boolean zIsBound;
        zzab.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f411yN) {
            zzb zzbVar = this.f411yN.get(zzaVar);
            if (zzbVar != null) {
                this.mHandler.removeMessages(0, zzbVar);
                if (!zzbVar.zza(serviceConnection)) {
                    zzbVar.zza(serviceConnection, str);
                    switch (zzbVar.getState()) {
                        case 1:
                            serviceConnection.onServiceConnected(zzbVar.getComponentName(), zzbVar.getBinder());
                            break;
                        case 2:
                            zzbVar.zzhm(str);
                            break;
                    }
                } else {
                    String strValueOf = String.valueOf(zzaVar);
                    throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 81).append("Trying to bind a GmsServiceConnection that was already connected before.  config=").append(strValueOf).toString());
                }
            } else {
                zzbVar = new zzb(zzaVar);
                zzbVar.zza(serviceConnection, str);
                zzbVar.zzhm(str);
                this.f411yN.put(zzaVar, zzbVar);
            }
            zIsBound = zzbVar.isBound();
        }
        return zIsBound;
    }

    private void zzb(zza zzaVar, ServiceConnection serviceConnection, String str) {
        zzab.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f411yN) {
            zzb zzbVar = this.f411yN.get(zzaVar);
            if (zzbVar == null) {
                String strValueOf = String.valueOf(zzaVar);
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 50).append("Nonexistent connection status for service config: ").append(strValueOf).toString());
            }
            if (!zzbVar.zza(serviceConnection)) {
                String strValueOf2 = String.valueOf(zzaVar);
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf2).length() + 76).append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=").append(strValueOf2).toString());
            }
            zzbVar.zzb(serviceConnection, str);
            if (zzbVar.zzasz()) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzbVar), this.f413yP);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                zzb zzbVar = (zzb) message.obj;
                synchronized (this.f411yN) {
                    if (zzbVar.zzasz()) {
                        if (zzbVar.isBound()) {
                            zzbVar.zzhn("GmsClientSupervisor");
                        }
                        this.f411yN.remove(zzbVar.f421yV);
                    }
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.common.internal.zzm
    public boolean zza(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return zza(new zza(componentName), serviceConnection, str);
    }

    @Override // com.google.android.gms.common.internal.zzm
    public boolean zza(String str, String str2, ServiceConnection serviceConnection, String str3) {
        return zza(new zza(str, str2), serviceConnection, str3);
    }

    @Override // com.google.android.gms.common.internal.zzm
    public void zzb(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        zzb(new zza(componentName), serviceConnection, str);
    }

    @Override // com.google.android.gms.common.internal.zzm
    public void zzb(String str, String str2, ServiceConnection serviceConnection, String str3) {
        zzb(new zza(str, str2), serviceConnection, str3);
    }
}
