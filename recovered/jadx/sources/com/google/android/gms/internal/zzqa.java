package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public class zzqa implements zzqh {
    private final Context mContext;

    /* JADX INFO: renamed from: si */
    final Api.zza<? extends zzvu, zzvv> f779si;

    /* JADX INFO: renamed from: tN */
    final com.google.android.gms.common.internal.zzg f780tN;

    /* JADX INFO: renamed from: tO */
    final Map<Api<?>, Integer> f781tO;

    /* JADX INFO: renamed from: th */
    final zzpy f782th;

    /* JADX INFO: renamed from: tr */
    private final Lock f783tr;

    /* JADX INFO: renamed from: tz */
    private final com.google.android.gms.common.zzc f784tz;

    /* JADX INFO: renamed from: uA */
    int f785uA;

    /* JADX INFO: renamed from: uB */
    final zzqh.zza f786uB;

    /* JADX INFO: renamed from: ui */
    final Map<Api.zzc<?>, Api.zze> f787ui;

    /* JADX INFO: renamed from: uv */
    private final Condition f788uv;

    /* JADX INFO: renamed from: uw */
    private final zzb f789uw;

    /* JADX INFO: renamed from: uy */
    private volatile zzpz f791uy;

    /* JADX INFO: renamed from: ux */
    final Map<Api.zzc<?>, ConnectionResult> f790ux = new HashMap();

    /* JADX INFO: renamed from: uz */
    private ConnectionResult f792uz = null;

    static abstract class zza {

        /* JADX INFO: renamed from: uC */
        private final zzpz f793uC;

        protected zza(zzpz zzpzVar) {
            this.f793uC = zzpzVar;
        }

        protected abstract void zzapl();

        public final void zzd(zzqa zzqaVar) {
            zzqaVar.f783tr.lock();
            try {
                if (zzqaVar.f791uy != this.f793uC) {
                    return;
                }
                zzapl();
            } finally {
                zzqaVar.f783tr.unlock();
            }
        }
    }

    final class zzb extends Handler {
        zzb(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    ((zza) message.obj).zzd(zzqa.this);
                    return;
                case 2:
                    throw ((RuntimeException) message.obj);
                default:
                    Log.w("GACStateManager", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                    return;
            }
        }
    }

    public zzqa(Context context, zzpy zzpyVar, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Integer> map2, Api.zza<? extends zzvu, zzvv> zzaVar, ArrayList<zzpp> arrayList, zzqh.zza zzaVar2) {
        this.mContext = context;
        this.f783tr = lock;
        this.f784tz = zzcVar;
        this.f787ui = map;
        this.f780tN = zzgVar;
        this.f781tO = map2;
        this.f779si = zzaVar;
        this.f782th = zzpyVar;
        this.f786uB = zzaVar2;
        Iterator<zzpp> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().zza(this);
        }
        this.f789uw = new zzb(looper);
        this.f788uv = lock.newCondition();
        this.f791uy = new zzpx(this);
    }

    @Override // com.google.android.gms.internal.zzqh
    public ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.f788uv.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (isConnected()) {
            return ConnectionResult.f161rb;
        }
        return this.f792uz != null ? this.f792uz : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzqh
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (isConnecting()) {
            if (nanos <= 0) {
                disconnect();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.f788uv.awaitNanos(nanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (isConnected()) {
            return ConnectionResult.f161rb;
        }
        return this.f792uz != null ? this.f792uz : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzqh
    public void connect() {
        this.f791uy.connect();
    }

    @Override // com.google.android.gms.internal.zzqh
    public void disconnect() {
        if (this.f791uy.disconnect()) {
            this.f790ux.clear();
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.f791uy);
        for (Api<?> api : this.f781tO.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) api.getName()).println(":");
            this.f787ui.get(api.zzans()).dump(strConcat, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        Api.zzc<?> zzcVarZzans = api.zzans();
        if (this.f787ui.containsKey(zzcVarZzans)) {
            if (this.f787ui.get(zzcVarZzans).isConnected()) {
                return ConnectionResult.f161rb;
            }
            if (this.f790ux.containsKey(zzcVarZzans)) {
                return this.f790ux.get(zzcVarZzans);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzqh
    public boolean isConnected() {
        return this.f791uy instanceof zzpv;
    }

    @Override // com.google.android.gms.internal.zzqh
    public boolean isConnecting() {
        return this.f791uy instanceof zzpw;
    }

    public void onConnected(@Nullable Bundle bundle) {
        this.f783tr.lock();
        try {
            this.f791uy.onConnected(bundle);
        } finally {
            this.f783tr.unlock();
        }
    }

    public void onConnectionSuspended(int i) {
        this.f783tr.lock();
        try {
            this.f791uy.onConnectionSuspended(i);
        } finally {
            this.f783tr.unlock();
        }
    }

    public void zza(@NonNull ConnectionResult connectionResult, @NonNull Api<?> api, int i) {
        this.f783tr.lock();
        try {
            this.f791uy.zza(connectionResult, api, i);
        } finally {
            this.f783tr.unlock();
        }
    }

    void zza(zza zzaVar) {
        this.f789uw.sendMessage(this.f789uw.obtainMessage(1, zzaVar));
    }

    void zza(RuntimeException runtimeException) {
        this.f789uw.sendMessage(this.f789uw.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.internal.zzqh
    public boolean zza(zzqt zzqtVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.zzqh
    public void zzaof() {
    }

    @Override // com.google.android.gms.internal.zzqh
    public void zzapb() {
        if (isConnected()) {
            ((zzpv) this.f791uy).zzapk();
        }
    }

    void zzapz() {
        this.f783tr.lock();
        try {
            this.f791uy = new zzpw(this, this.f780tN, this.f781tO, this.f784tz, this.f779si, this.f783tr, this.mContext);
            this.f791uy.begin();
            this.f788uv.signalAll();
        } finally {
            this.f783tr.unlock();
        }
    }

    void zzaqa() {
        this.f783tr.lock();
        try {
            this.f782th.zzapw();
            this.f791uy = new zzpv(this);
            this.f791uy.begin();
            this.f788uv.signalAll();
        } finally {
            this.f783tr.unlock();
        }
    }

    void zzaqb() {
        Iterator<Api.zze> it = this.f787ui.values().iterator();
        while (it.hasNext()) {
            it.next().disconnect();
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(@NonNull T t) {
        t.zzaow();
        return (T) this.f791uy.zzc(t);
    }

    @Override // com.google.android.gms.internal.zzqh
    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(@NonNull T t) {
        t.zzaow();
        return (T) this.f791uy.zzd(t);
    }

    void zzi(ConnectionResult connectionResult) {
        this.f783tr.lock();
        try {
            this.f792uz = connectionResult;
            this.f791uy = new zzpx(this);
            this.f791uy.begin();
            this.f788uv.signalAll();
        } finally {
            this.f783tr.unlock();
        }
    }
}
