package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
final class zzpq implements zzqh {
    private final Context mContext;

    /* JADX INFO: renamed from: th */
    private final zzpy f683th;

    /* JADX INFO: renamed from: ti */
    private final zzqa f684ti;

    /* JADX INFO: renamed from: tj */
    private final zzqa f685tj;

    /* JADX INFO: renamed from: tk */
    private final Map<Api.zzc<?>, zzqa> f686tk;

    /* JADX INFO: renamed from: tm */
    private final Api.zze f688tm;

    /* JADX INFO: renamed from: tn */
    private Bundle f689tn;

    /* JADX INFO: renamed from: tr */
    private final Lock f693tr;
    private final Looper zzahv;

    /* JADX INFO: renamed from: tl */
    private final Set<zzqt> f687tl = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: to */
    private ConnectionResult f690to = null;

    /* JADX INFO: renamed from: tp */
    private ConnectionResult f691tp = null;

    /* JADX INFO: renamed from: tq */
    private boolean f692tq = false;

    /* JADX INFO: renamed from: ts */
    private int f694ts = 0;

    private class zza implements zzqh.zza {
        private zza() {
        }

        @Override // com.google.android.gms.internal.zzqh.zza
        public void zzc(int i, boolean z) {
            zzpq.this.f693tr.lock();
            try {
                if (zzpq.this.f692tq || zzpq.this.f691tp == null || !zzpq.this.f691tp.isSuccess()) {
                    zzpq.this.f692tq = false;
                    zzpq.this.zzb(i, z);
                } else {
                    zzpq.this.f692tq = true;
                    zzpq.this.f685tj.onConnectionSuspended(i);
                }
            } finally {
                zzpq.this.f693tr.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqh.zza
        public void zzd(@NonNull ConnectionResult connectionResult) {
            zzpq.this.f693tr.lock();
            try {
                zzpq.this.f690to = connectionResult;
                zzpq.this.zzape();
            } finally {
                zzpq.this.f693tr.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqh.zza
        public void zzm(@Nullable Bundle bundle) {
            zzpq.this.f693tr.lock();
            try {
                zzpq.this.zzl(bundle);
                zzpq.this.f690to = ConnectionResult.f161rb;
                zzpq.this.zzape();
            } finally {
                zzpq.this.f693tr.unlock();
            }
        }
    }

    private class zzb implements zzqh.zza {
        private zzb() {
        }

        @Override // com.google.android.gms.internal.zzqh.zza
        public void zzc(int i, boolean z) {
            zzpq.this.f693tr.lock();
            try {
                if (zzpq.this.f692tq) {
                    zzpq.this.f692tq = false;
                    zzpq.this.zzb(i, z);
                } else {
                    zzpq.this.f692tq = true;
                    zzpq.this.f684ti.onConnectionSuspended(i);
                }
            } finally {
                zzpq.this.f693tr.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqh.zza
        public void zzd(@NonNull ConnectionResult connectionResult) {
            zzpq.this.f693tr.lock();
            try {
                zzpq.this.f691tp = connectionResult;
                zzpq.this.zzape();
            } finally {
                zzpq.this.f693tr.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqh.zza
        public void zzm(@Nullable Bundle bundle) {
            zzpq.this.f693tr.lock();
            try {
                zzpq.this.f691tp = ConnectionResult.f161rb;
                zzpq.this.zzape();
            } finally {
                zzpq.this.f693tr.unlock();
            }
        }
    }

    private zzpq(Context context, zzpy zzpyVar, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, Map<Api.zzc<?>, Api.zze> map2, com.google.android.gms.common.internal.zzg zzgVar, Api.zza<? extends zzvu, zzvv> zzaVar, Api.zze zzeVar, ArrayList<zzpp> arrayList, ArrayList<zzpp> arrayList2, Map<Api<?>, Integer> map3, Map<Api<?>, Integer> map4) {
        this.mContext = context;
        this.f683th = zzpyVar;
        this.f693tr = lock;
        this.zzahv = looper;
        this.f688tm = zzeVar;
        this.f684ti = new zzqa(context, this.f683th, lock, looper, zzcVar, map2, null, map4, null, arrayList2, new zza());
        this.f685tj = new zzqa(context, this.f683th, lock, looper, zzcVar, map, zzgVar, map3, zzaVar, arrayList, new zzb());
        ArrayMap arrayMap = new ArrayMap();
        Iterator<Api.zzc<?>> it = map2.keySet().iterator();
        while (it.hasNext()) {
            arrayMap.put(it.next(), this.f684ti);
        }
        Iterator<Api.zzc<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            arrayMap.put(it2.next(), this.f685tj);
        }
        this.f686tk = Collections.unmodifiableMap(arrayMap);
    }

    public static zzpq zza(Context context, zzpy zzpyVar, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Integer> map2, Api.zza<? extends zzvu, zzvv> zzaVar, ArrayList<zzpp> arrayList) {
        Api.zze zzeVar = null;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api.zze value = entry.getValue();
            if (value.zzafz()) {
                zzeVar = value;
            }
            if (value.zzafk()) {
                arrayMap.put(entry.getKey(), value);
            } else {
                arrayMap2.put(entry.getKey(), value);
            }
        }
        com.google.android.gms.common.internal.zzab.zza(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api<?> api : map2.keySet()) {
            Api.zzc<?> zzcVarZzans = api.zzans();
            if (arrayMap.containsKey(zzcVarZzans)) {
                arrayMap3.put(api, map2.get(api));
            } else {
                if (!arrayMap2.containsKey(zzcVarZzans)) {
                    throw new IllegalStateException("Each API in the apiTypeMap must have a corresponding client in the clients map.");
                }
                arrayMap4.put(api, map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (zzpp zzppVar : arrayList) {
            if (arrayMap3.containsKey(zzppVar.f680pN)) {
                arrayList2.add(zzppVar);
            } else {
                if (!arrayMap4.containsKey(zzppVar.f680pN)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the apiTypeMap");
                }
                arrayList3.add(zzppVar);
            }
        }
        return new zzpq(context, zzpyVar, lock, looper, zzcVar, arrayMap, arrayMap2, zzgVar, zzaVar, zzeVar, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    private void zzapd() {
        this.f691tp = null;
        this.f690to = null;
        this.f684ti.connect();
        this.f685tj.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzape() {
        if (zzc(this.f690to)) {
            if (zzc(this.f691tp) || zzaph()) {
                zzapf();
                return;
            }
            if (this.f691tp != null) {
                if (this.f694ts == 1) {
                    zzapg();
                    return;
                } else {
                    zzb(this.f691tp);
                    this.f684ti.disconnect();
                    return;
                }
            }
            return;
        }
        if (this.f690to != null && zzc(this.f691tp)) {
            this.f685tj.disconnect();
            zzb(this.f690to);
        } else {
            if (this.f690to == null || this.f691tp == null) {
                return;
            }
            ConnectionResult connectionResult = this.f690to;
            if (this.f685tj.f785uA < this.f684ti.f785uA) {
                connectionResult = this.f691tp;
            }
            zzb(connectionResult);
        }
    }

    private void zzapf() {
        switch (this.f694ts) {
            case 2:
                this.f683th.zzm(this.f689tn);
            case 1:
                zzapg();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                break;
        }
        this.f694ts = 0;
    }

    private void zzapg() {
        Iterator<zzqt> it = this.f687tl.iterator();
        while (it.hasNext()) {
            it.next().zzafy();
        }
        this.f687tl.clear();
    }

    private boolean zzaph() {
        return this.f691tp != null && this.f691tp.getErrorCode() == 4;
    }

    @Nullable
    private PendingIntent zzapi() {
        if (this.f688tm == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, this.f683th.getSessionId(), this.f688tm.zzaga(), 134217728);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(int i, boolean z) {
        this.f683th.zzc(i, z);
        this.f691tp = null;
        this.f690to = null;
    }

    private void zzb(ConnectionResult connectionResult) {
        switch (this.f694ts) {
            case 2:
                this.f683th.zzd(connectionResult);
            case 1:
                zzapg();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                break;
        }
        this.f694ts = 0;
    }

    private static boolean zzc(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    private boolean zze(zzpm.zza<? extends Result, ? extends Api.zzb> zzaVar) {
        Object objZzans = zzaVar.zzans();
        com.google.android.gms.common.internal.zzab.zzb(this.f686tk.containsKey(objZzans), "GoogleApiClient is not configured to use the API required for this call.");
        return this.f686tk.get(objZzans).equals(this.f685tj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzl(Bundle bundle) {
        if (this.f689tn == null) {
            this.f689tn = bundle;
        } else if (bundle != null) {
            this.f689tn.putAll(bundle);
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.zzqh
    public ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.zzqh
    public void connect() {
        this.f694ts = 2;
        this.f692tq = false;
        zzapd();
    }

    @Override // com.google.android.gms.internal.zzqh
    public void disconnect() {
        this.f691tp = null;
        this.f690to = null;
        this.f694ts = 0;
        this.f684ti.disconnect();
        this.f685tj.disconnect();
        zzapg();
    }

    @Override // com.google.android.gms.internal.zzqh
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f685tj.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f684ti.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // com.google.android.gms.internal.zzqh
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        if (this.f686tk.get(api.zzans()).equals(this.f685tj)) {
            return zzaph() ? new ConnectionResult(4, zzapi()) : this.f685tj.getConnectionResult(api);
        }
        return this.f684ti.getConnectionResult(api);
    }

    @Override // com.google.android.gms.internal.zzqh
    public boolean isConnected() {
        boolean z = true;
        this.f693tr.lock();
        try {
            if (!this.f684ti.isConnected() || (!zzapc() && !zzaph() && this.f694ts != 1)) {
                z = false;
            }
            return z;
        } finally {
            this.f693tr.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public boolean isConnecting() {
        this.f693tr.lock();
        try {
            return this.f694ts == 2;
        } finally {
            this.f693tr.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public boolean zza(zzqt zzqtVar) {
        this.f693tr.lock();
        try {
            if ((!isConnecting() && !isConnected()) || zzapc()) {
                return false;
            }
            this.f687tl.add(zzqtVar);
            if (this.f694ts == 0) {
                this.f694ts = 1;
            }
            this.f691tp = null;
            this.f685tj.connect();
            return true;
        } finally {
            this.f693tr.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public void zzaof() {
        this.f693tr.lock();
        try {
            boolean zIsConnecting = isConnecting();
            this.f685tj.disconnect();
            this.f691tp = new ConnectionResult(4);
            if (zIsConnecting) {
                new Handler(this.zzahv).post(new Runnable() { // from class: com.google.android.gms.internal.zzpq.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zzpq.this.f693tr.lock();
                        try {
                            zzpq.this.zzape();
                        } finally {
                            zzpq.this.f693tr.unlock();
                        }
                    }
                });
            } else {
                zzapg();
            }
        } finally {
            this.f693tr.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqh
    public void zzapb() {
        this.f684ti.zzapb();
        this.f685tj.zzapb();
    }

    public boolean zzapc() {
        return this.f685tj.isConnected();
    }

    @Override // com.google.android.gms.internal.zzqh
    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(@NonNull T t) {
        if (!zze((zzpm.zza<? extends Result, ? extends Api.zzb>) t)) {
            return (T) this.f684ti.zzc(t);
        }
        if (!zzaph()) {
            return (T) this.f685tj.zzc(t);
        }
        t.zzz(new Status(4, null, zzapi()));
        return t;
    }

    @Override // com.google.android.gms.internal.zzqh
    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(@NonNull T t) {
        if (!zze((zzpm.zza<? extends Result, ? extends Api.zzb>) t)) {
            return (T) this.f684ti.zzd(t);
        }
        if (!zzaph()) {
            return (T) this.f685tj.zzd(t);
        }
        t.zzz(new Status(4, null, zzapi()));
        return t;
    }
}
