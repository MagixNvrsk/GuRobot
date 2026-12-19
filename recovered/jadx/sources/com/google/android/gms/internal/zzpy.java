package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class zzpy extends GoogleApiClient implements zzqh.zza {
    private final Context mContext;

    /* JADX INFO: renamed from: sf */
    private final int f745sf;

    /* JADX INFO: renamed from: sh */
    private final GoogleApiAvailability f746sh;

    /* JADX INFO: renamed from: si */
    final Api.zza<? extends zzvu, zzvv> f747si;

    /* JADX INFO: renamed from: tN */
    final com.google.android.gms.common.internal.zzg f748tN;

    /* JADX INFO: renamed from: tO */
    final Map<Api<?>, Integer> f749tO;

    /* JADX INFO: renamed from: tr */
    private final Lock f750tr;

    /* JADX INFO: renamed from: ua */
    private final com.google.android.gms.common.internal.zzl f751ua;

    /* JADX INFO: renamed from: ud */
    private volatile boolean f754ud;

    /* JADX INFO: renamed from: ug */
    private final zza f757ug;

    /* JADX INFO: renamed from: uh */
    zzqe f758uh;

    /* JADX INFO: renamed from: ui */
    final Map<Api.zzc<?>, Api.zze> f759ui;

    /* JADX INFO: renamed from: ul */
    private final ArrayList<zzpp> f762ul;

    /* JADX INFO: renamed from: um */
    private Integer f763um;

    /* JADX INFO: renamed from: uo */
    final zzqy f765uo;
    private final Looper zzahv;

    /* JADX INFO: renamed from: ub */
    private zzqh f752ub = null;

    /* JADX INFO: renamed from: uc */
    final Queue<zzpm.zza<?, ?>> f753uc = new LinkedList();

    /* JADX INFO: renamed from: ue */
    private long f755ue = 120000;

    /* JADX INFO: renamed from: uf */
    private long f756uf = 5000;

    /* JADX INFO: renamed from: uj */
    Set<Scope> f760uj = new HashSet();

    /* JADX INFO: renamed from: uk */
    private final zzqo f761uk = new zzqo();

    /* JADX INFO: renamed from: un */
    Set<zzqx> f764un = null;

    /* JADX INFO: renamed from: up */
    private final com.google.android.gms.common.internal.zzl.zza f766up = new com.google.android.gms.common.internal.zzl.zza() { // from class: com.google.android.gms.internal.zzpy.1
        @Override // com.google.android.gms.common.internal.zzl.zza
        public boolean isConnected() {
            return zzpy.this.isConnected();
        }

        @Override // com.google.android.gms.common.internal.zzl.zza
        public Bundle zzamh() {
            return null;
        }
    };

    final class zza extends Handler {
        zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    zzpy.this.zzapu();
                    break;
                case 2:
                    zzpy.this.resume();
                    break;
                default:
                    Log.w("GoogleApiClientImpl", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                    break;
            }
        }
    }

    static class zzb extends zzqe.zza {

        /* JADX INFO: renamed from: uu */
        private WeakReference<zzpy> f778uu;

        zzb(zzpy zzpyVar) {
            this.f778uu = new WeakReference<>(zzpyVar);
        }

        @Override // com.google.android.gms.internal.zzqe.zza
        public void zzaou() {
            zzpy zzpyVar = this.f778uu.get();
            if (zzpyVar == null) {
                return;
            }
            zzpyVar.resume();
        }
    }

    public zzpy(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiAvailability googleApiAvailability, Api.zza<? extends zzvu, zzvv> zzaVar, Map<Api<?>, Integer> map, List<GoogleApiClient.ConnectionCallbacks> list, List<GoogleApiClient.OnConnectionFailedListener> list2, Map<Api.zzc<?>, Api.zze> map2, int i, int i2, ArrayList<zzpp> arrayList) {
        this.f763um = null;
        this.mContext = context;
        this.f750tr = lock;
        this.f751ua = new com.google.android.gms.common.internal.zzl(looper, this.f766up);
        this.zzahv = looper;
        this.f757ug = new zza(looper);
        this.f746sh = googleApiAvailability;
        this.f745sf = i;
        if (this.f745sf >= 0) {
            this.f763um = Integer.valueOf(i2);
        }
        this.f749tO = map;
        this.f759ui = map2;
        this.f762ul = arrayList;
        this.f765uo = new zzqy(this.f759ui);
        Iterator<GoogleApiClient.ConnectionCallbacks> it = list.iterator();
        while (it.hasNext()) {
            this.f751ua.registerConnectionCallbacks(it.next());
        }
        Iterator<GoogleApiClient.OnConnectionFailedListener> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.f751ua.registerConnectionFailedListener(it2.next());
        }
        this.f748tN = zzgVar;
        this.f747si = zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resume() {
        this.f750tr.lock();
        try {
            if (isResuming()) {
                zzapt();
            }
        } finally {
            this.f750tr.unlock();
        }
    }

    public static int zza(Iterable<Api.zze> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (Api.zze zzeVar : iterable) {
            if (zzeVar.zzafk()) {
                z3 = true;
            }
            z2 = zzeVar.zzafz() ? true : z2;
        }
        if (z3) {
            return (z2 && z) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(final GoogleApiClient googleApiClient, final zzqu zzquVar, final boolean z) {
        zzre.f905zt.zzg(googleApiClient).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.gms.internal.zzpy.4
            @Override // com.google.android.gms.common.api.ResultCallback
            /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
            public void onResult(@NonNull Status status) {
                com.google.android.gms.auth.api.signin.internal.zzk.zzbc(zzpy.this.mContext).zzagl();
                if (status.isSuccess() && zzpy.this.isConnected()) {
                    zzpy.this.reconnect();
                }
                zzquVar.zzc(status);
                if (z) {
                    googleApiClient.disconnect();
                }
            }
        });
    }

    private void zzapt() {
        this.f751ua.zzasx();
        this.f752ub.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzapu() {
        this.f750tr.lock();
        try {
            if (zzapw()) {
                zzapt();
            }
        } finally {
            this.f750tr.unlock();
        }
    }

    private void zzb(@NonNull zzqi zzqiVar) {
        if (this.f745sf < 0) {
            throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
        }
        zzpk.zza(zzqiVar).zzfh(this.f745sf);
    }

    private void zzfk(int i) {
        if (this.f763um == null) {
            this.f763um = Integer.valueOf(i);
        } else if (this.f763um.intValue() != i) {
            String strValueOf = String.valueOf(zzfl(i));
            String strValueOf2 = String.valueOf(zzfl(this.f763um.intValue()));
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(strValueOf2).length()).append("Cannot use sign-in mode: ").append(strValueOf).append(". Mode was already set to ").append(strValueOf2).toString());
        }
        if (this.f752ub != null) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (Api.zze zzeVar : this.f759ui.values()) {
            if (zzeVar.zzafk()) {
                z2 = true;
            }
            z = zzeVar.zzafz() ? true : z;
        }
        switch (this.f763um.intValue()) {
            case 1:
                if (!z2) {
                    throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                }
                if (z) {
                    throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
                break;
            case 2:
                if (z2) {
                    this.f752ub = zzpq.zza(this.mContext, this, this.f750tr, this.zzahv, this.f746sh, this.f759ui, this.f748tN, this.f749tO, this.f747si, this.f762ul);
                    return;
                }
                break;
        }
        this.f752ub = new zzqa(this.mContext, this, this.f750tr, this.zzahv, this.f746sh, this.f759ui, this.f748tN, this.f749tO, this.f747si, this.f762ul, this);
    }

    static String zzfl(int i) {
        switch (i) {
            case 1:
                return "SIGN_IN_MODE_REQUIRED";
            case 2:
                return "SIGN_IN_MODE_OPTIONAL";
            case 3:
                return "SIGN_IN_MODE_NONE";
            default:
                return "UNKNOWN";
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect() {
        com.google.android.gms.common.internal.zzab.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.f750tr.lock();
        try {
            if (this.f745sf >= 0) {
                com.google.android.gms.common.internal.zzab.zza(this.f763um != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.f763um == null) {
                this.f763um = Integer.valueOf(zza(this.f759ui.values(), false));
            } else if (this.f763um.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzfk(this.f763um.intValue());
            this.f751ua.zzasx();
            ConnectionResult connectionResultBlockingConnect = this.f752ub.blockingConnect();
            this.f750tr.unlock();
            return connectionResultBlockingConnect;
        } catch (Throwable th) {
            this.f750tr.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzab.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        com.google.android.gms.common.internal.zzab.zzb(timeUnit, "TimeUnit must not be null");
        this.f750tr.lock();
        try {
            if (this.f763um == null) {
                this.f763um = Integer.valueOf(zza(this.f759ui.values(), false));
            } else if (this.f763um.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzfk(this.f763um.intValue());
            this.f751ua.zzasx();
            ConnectionResult connectionResultBlockingConnect = this.f752ub.blockingConnect(j, timeUnit);
            this.f750tr.unlock();
            return connectionResultBlockingConnect;
        } catch (Throwable th) {
            this.f750tr.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public PendingResult<Status> clearDefaultAccountAndReconnect() {
        com.google.android.gms.common.internal.zzab.zza(isConnected(), "GoogleApiClient is not connected yet.");
        com.google.android.gms.common.internal.zzab.zza(this.f763um.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        final zzqu zzquVar = new zzqu(this);
        if (this.f759ui.containsKey(zzre.f903bJ)) {
            zza(this, zzquVar, false);
        } else {
            final AtomicReference atomicReference = new AtomicReference();
            GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(this.mContext).addApi(zzre.API).addConnectionCallbacks(new GoogleApiClient.ConnectionCallbacks() { // from class: com.google.android.gms.internal.zzpy.2
                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnected(Bundle bundle) {
                    zzpy.this.zza((GoogleApiClient) atomicReference.get(), zzquVar, true);
                }

                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnectionSuspended(int i) {
                }
            }).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.google.android.gms.internal.zzpy.3
                @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
                public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
                    zzquVar.zzc(new Status(8));
                }
            }).setHandler(this.f757ug).build();
            atomicReference.set(googleApiClientBuild);
            googleApiClientBuild.connect();
        }
        return zzquVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void connect() {
        this.f750tr.lock();
        try {
            if (this.f745sf >= 0) {
                com.google.android.gms.common.internal.zzab.zza(this.f763um != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.f763um == null) {
                this.f763um = Integer.valueOf(zza(this.f759ui.values(), false));
            } else if (this.f763um.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            connect(this.f763um.intValue());
            this.f750tr.unlock();
        } catch (Throwable th) {
            this.f750tr.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void connect(int i) {
        boolean z = true;
        this.f750tr.lock();
        if (i != 3 && i != 1 && i != 2) {
            z = false;
        }
        try {
            com.google.android.gms.common.internal.zzab.zzb(z, new StringBuilder(33).append("Illegal sign-in mode: ").append(i).toString());
            zzfk(i);
            zzapt();
        } finally {
            this.f750tr.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void disconnect() {
        this.f750tr.lock();
        try {
            this.f765uo.release();
            if (this.f752ub != null) {
                this.f752ub.disconnect();
            }
            this.f761uk.release();
            for (zzpm.zza<?, ?> zzaVar : this.f753uc) {
                zzaVar.zza((zzqy.zzb) null);
                zzaVar.cancel();
            }
            this.f753uc.clear();
            if (this.f752ub == null) {
                return;
            }
            zzapw();
            this.f751ua.zzasw();
        } finally {
            this.f750tr.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.mContext);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f754ud);
        printWriter.append(" mWorkQueue.size()=").print(this.f753uc.size());
        this.f765uo.dump(printWriter);
        if (this.f752ub != null) {
            this.f752ub.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @NonNull
    public ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        this.f750tr.lock();
        try {
            if (!isConnected() && !isResuming()) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (!this.f759ui.containsKey(api.zzans())) {
                throw new IllegalArgumentException(String.valueOf(api.getName()).concat(" was never registered with GoogleApiClient"));
            }
            ConnectionResult connectionResult = this.f752ub.getConnectionResult(api);
            if (connectionResult != null) {
                this.f750tr.unlock();
            } else if (isResuming()) {
                connectionResult = ConnectionResult.f161rb;
                this.f750tr.unlock();
            } else {
                Log.w("GoogleApiClientImpl", zzapy());
                Log.wtf("GoogleApiClientImpl", String.valueOf(api.getName()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map"), new Exception());
                connectionResult = new ConnectionResult(8, null);
                this.f750tr.unlock();
            }
            return connectionResult;
        } catch (Throwable th) {
            this.f750tr.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Looper getLooper() {
        return this.zzahv;
    }

    public int getSessionId() {
        return System.identityHashCode(this);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean hasConnectedApi(@NonNull Api<?> api) {
        Api.zze zzeVar = this.f759ui.get(api.zzans());
        return zzeVar != null && zzeVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnected() {
        return this.f752ub != null && this.f752ub.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnecting() {
        return this.f752ub != null && this.f752ub.isConnecting();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnectionCallbacksRegistered(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        return this.f751ua.isConnectionCallbacksRegistered(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnectionFailedListenerRegistered(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        return this.f751ua.isConnectionFailedListenerRegistered(onConnectionFailedListener);
    }

    boolean isResuming() {
        return this.f754ud;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void reconnect() {
        disconnect();
        connect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.f751ua.registerConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f751ua.registerConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void stopAutoManage(@NonNull FragmentActivity fragmentActivity) {
        zzb(new zzqi(fragmentActivity));
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.f751ua.unregisterConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f751ua.unregisterConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @NonNull
    public <C extends Api.zze> C zza(@NonNull Api.zzc<C> zzcVar) {
        C c = (C) this.f759ui.get(zzcVar);
        com.google.android.gms.common.internal.zzab.zzb(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zza(zzqx zzqxVar) {
        this.f750tr.lock();
        try {
            if (this.f764un == null) {
                this.f764un = new HashSet();
            }
            this.f764un.add(zzqxVar);
        } finally {
            this.f750tr.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean zza(@NonNull Api<?> api) {
        return this.f759ui.containsKey(api.zzans());
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean zza(zzqt zzqtVar) {
        return this.f752ub != null && this.f752ub.zza(zzqtVar);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzaof() {
        if (this.f752ub != null) {
            this.f752ub.zzaof();
        }
    }

    void zzapv() {
        if (isResuming()) {
            return;
        }
        this.f754ud = true;
        if (this.f758uh == null) {
            this.f758uh = this.f746sh.zza(this.mContext.getApplicationContext(), new zzb(this));
        }
        this.f757ug.sendMessageDelayed(this.f757ug.obtainMessage(1), this.f755ue);
        this.f757ug.sendMessageDelayed(this.f757ug.obtainMessage(2), this.f756uf);
    }

    boolean zzapw() {
        if (!isResuming()) {
            return false;
        }
        this.f754ud = false;
        this.f757ug.removeMessages(2);
        this.f757ug.removeMessages(1);
        if (this.f758uh != null) {
            this.f758uh.unregister();
            this.f758uh = null;
        }
        return true;
    }

    boolean zzapx() {
        boolean z = false;
        this.f750tr.lock();
        try {
            if (this.f764un != null) {
                z = this.f764un.isEmpty() ? false : true;
            }
            return z;
        } finally {
            this.f750tr.unlock();
        }
    }

    String zzapy() {
        StringWriter stringWriter = new StringWriter();
        dump("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    <C extends Api.zze> C zzb(Api.zzc<?> zzcVar) {
        C c = (C) this.f759ui.get(zzcVar);
        com.google.android.gms.common.internal.zzab.zzb(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzb(zzqx zzqxVar) {
        this.f750tr.lock();
        try {
            if (this.f764un == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (!this.f764un.remove(zzqxVar)) {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            } else if (!zzapx()) {
                this.f752ub.zzapb();
            }
        } finally {
            this.f750tr.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(@NonNull T t) {
        com.google.android.gms.common.internal.zzab.zzb(t.zzans() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean zContainsKey = this.f759ui.containsKey(t.zzans());
        String name = t.zzanz() != null ? t.zzanz().getName() : "the API";
        com.google.android.gms.common.internal.zzab.zzb(zContainsKey, new StringBuilder(String.valueOf(name).length() + 65).append("GoogleApiClient is not configured to use ").append(name).append(" required for this call.").toString());
        this.f750tr.lock();
        try {
            if (this.f752ub == null) {
                this.f753uc.add(t);
            } else {
                t = (T) this.f752ub.zzc(t);
            }
            return t;
        } finally {
            this.f750tr.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqh.zza
    public void zzc(int i, boolean z) {
        if (i == 1 && !z) {
            zzapv();
        }
        this.f765uo.zzaqz();
        this.f751ua.zzgf(i);
        this.f751ua.zzasw();
        if (i == 2) {
            zzapt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(@NonNull T t) {
        com.google.android.gms.common.internal.zzab.zzb(t.zzans() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean zContainsKey = this.f759ui.containsKey(t.zzans());
        String name = t.zzanz() != null ? t.zzanz().getName() : "the API";
        com.google.android.gms.common.internal.zzab.zzb(zContainsKey, new StringBuilder(String.valueOf(name).length() + 65).append("GoogleApiClient is not configured to use ").append(name).append(" required for this call.").toString());
        this.f750tr.lock();
        try {
            if (this.f752ub == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (isResuming()) {
                this.f753uc.add(t);
                while (!this.f753uc.isEmpty()) {
                    zzpm.zza<?, ?> zzaVarRemove = this.f753uc.remove();
                    this.f765uo.zzg(zzaVarRemove);
                    zzaVarRemove.zzz(Status.f210ss);
                }
                this.f750tr.unlock();
            } else {
                t = (T) this.f752ub.zzd(t);
                this.f750tr.unlock();
            }
            return t;
        } catch (Throwable th) {
            this.f750tr.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.zzqh.zza
    public void zzd(ConnectionResult connectionResult) {
        if (!this.f746sh.zzc(this.mContext, connectionResult.getErrorCode())) {
            zzapw();
        }
        if (isResuming()) {
            return;
        }
        this.f751ua.zzm(connectionResult);
        this.f751ua.zzasw();
    }

    @Override // com.google.android.gms.internal.zzqh.zza
    public void zzm(Bundle bundle) {
        while (!this.f753uc.isEmpty()) {
            zzd(this.f753uc.remove());
        }
        this.f751ua.zzo(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <L> zzqn<L> zzs(@NonNull L l) {
        this.f750tr.lock();
        try {
            return this.f761uk.zzb(l, this.zzahv);
        } finally {
            this.f750tr.unlock();
        }
    }
}
