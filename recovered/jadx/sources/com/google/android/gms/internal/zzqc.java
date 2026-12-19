package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class zzqc implements Handler.Callback {

    /* JADX INFO: renamed from: uG */
    private static zzqc f796uG;
    private static final Object zzamr = new Object();
    private final Context mContext;
    private final Handler mHandler;

    /* JADX INFO: renamed from: sh */
    private final GoogleApiAvailability f797sh;

    /* JADX INFO: renamed from: uF */
    private long f798uF;

    /* JADX INFO: renamed from: uH */
    private int f799uH;

    /* JADX INFO: renamed from: uI */
    private final AtomicInteger f800uI;

    /* JADX INFO: renamed from: uJ */
    private final SparseArray<zzc<?>> f801uJ;

    /* JADX INFO: renamed from: uK */
    private final Map<zzpj<?>, zzc<?>> f802uK;

    /* JADX INFO: renamed from: uL */
    private zzpr f803uL;

    /* JADX INFO: renamed from: uM */
    private final Set<zzpj<?>> f804uM;

    /* JADX INFO: renamed from: uN */
    private final ReferenceQueue<com.google.android.gms.common.api.zzc<?>> f805uN;

    /* JADX INFO: renamed from: uO */
    private final SparseArray<zza> f806uO;

    /* JADX INFO: renamed from: uP */
    private zzb f807uP;

    /* JADX INFO: renamed from: ue */
    private long f808ue;

    /* JADX INFO: renamed from: uf */
    private long f809uf;

    private final class zza extends PhantomReference<com.google.android.gms.common.api.zzc<?>> {

        /* JADX INFO: renamed from: sx */
        private final int f810sx;

        public zza(com.google.android.gms.common.api.zzc zzcVar, int i, ReferenceQueue<com.google.android.gms.common.api.zzc<?>> referenceQueue) {
            super(zzcVar, referenceQueue);
            this.f810sx = i;
        }

        public void zzaqg() {
            zzqc.this.mHandler.sendMessage(zzqc.this.mHandler.obtainMessage(2, this.f810sx, 2));
        }
    }

    private static final class zzb extends Thread {

        /* JADX INFO: renamed from: uN */
        private final ReferenceQueue<com.google.android.gms.common.api.zzc<?>> f812uN;

        /* JADX INFO: renamed from: uO */
        private final SparseArray<zza> f813uO;

        /* JADX INFO: renamed from: uR */
        private final AtomicBoolean f814uR;

        public zzb(ReferenceQueue<com.google.android.gms.common.api.zzc<?>> referenceQueue, SparseArray<zza> sparseArray) {
            super("GoogleApiCleanup");
            this.f814uR = new AtomicBoolean();
            this.f812uN = referenceQueue;
            this.f813uO = sparseArray;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f814uR.set(true);
            Process.setThreadPriority(10);
            while (this.f814uR.get()) {
                try {
                    zza zzaVar = (zza) this.f812uN.remove();
                    this.f813uO.remove(zzaVar.f810sx);
                    zzaVar.zzaqg();
                } catch (InterruptedException e) {
                    this.f814uR.set(false);
                    return;
                } catch (Throwable th) {
                    this.f814uR.set(false);
                    throw th;
                }
            }
            this.f814uR.set(false);
        }
    }

    private class zzc<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

        /* JADX INFO: renamed from: rQ */
        private final zzpj<O> f815rQ;

        /* JADX INFO: renamed from: uT */
        private final Api.zze f818uT;

        /* JADX INFO: renamed from: uU */
        private final Api.zzb f819uU;

        /* JADX INFO: renamed from: ud */
        private boolean f824ud;

        /* JADX INFO: renamed from: uS */
        private final Queue<zzpi> f817uS = new LinkedList();

        /* JADX INFO: renamed from: uV */
        private final SparseArray<zzqy> f820uV = new SparseArray<>();

        /* JADX INFO: renamed from: uW */
        private final Set<zzpl> f821uW = new HashSet();

        /* JADX INFO: renamed from: uX */
        private final SparseArray<Map<Object, zzpm.zza>> f822uX = new SparseArray<>();

        /* JADX INFO: renamed from: uY */
        private ConnectionResult f823uY = null;

        @WorkerThread
        public zzc(com.google.android.gms.common.api.zzc<O> zzcVar) {
            this.f818uT = zzb(zzcVar);
            if (this.f818uT instanceof com.google.android.gms.common.internal.zzah) {
                this.f819uU = ((com.google.android.gms.common.internal.zzah) this.f818uT).zzatn();
            } else {
                this.f819uU = this.f818uT;
            }
            this.f815rQ = zzcVar.zzaob();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void connect() {
            if (this.f818uT.isConnected() || this.f818uT.isConnecting()) {
                return;
            }
            if (this.f818uT.zzanu() && zzqc.this.f799uH != 0) {
                zzqc.this.f799uH = zzqc.this.f797sh.isGooglePlayServicesAvailable(zzqc.this.mContext);
                if (zzqc.this.f799uH != 0) {
                    onConnectionFailed(new ConnectionResult(zzqc.this.f799uH, null));
                    return;
                }
            }
            this.f818uT.zza(zzqc.this.new zzd(this.f818uT, this.f815rQ));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void resume() {
            if (this.f824ud) {
                connect();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void zzab(Status status) {
            Iterator<zzpi> it = this.f817uS.iterator();
            while (it.hasNext()) {
                it.next().zzx(status);
            }
            this.f817uS.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void zzapu() {
            if (this.f824ud) {
                zzaqk();
                zzab(zzqc.this.f797sh.isGooglePlayServicesAvailable(zzqc.this.mContext) == 18 ? new Status(8, "Connection timed out while waiting for Google Play services update to complete.") : new Status(8, "API failed to connect while resuming due to an unknown error."));
                this.f818uT.disconnect();
            }
        }

        @WorkerThread
        private void zzaqk() {
            if (this.f824ud) {
                zzqc.this.mHandler.removeMessages(9, this.f815rQ);
                zzqc.this.mHandler.removeMessages(8, this.f815rQ);
                this.f824ud = false;
            }
        }

        private void zzaql() {
            zzqc.this.mHandler.removeMessages(10, this.f815rQ);
            zzqc.this.mHandler.sendMessageDelayed(zzqc.this.mHandler.obtainMessage(10, this.f815rQ), zzqc.this.f798uF);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zzaqm() {
            if (!this.f818uT.isConnected() || this.f822uX.size() != 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= this.f820uV.size()) {
                    this.f818uT.disconnect();
                    return;
                } else {
                    if (this.f820uV.get(this.f820uV.keyAt(i2)).zzara()) {
                        zzaql();
                        return;
                    }
                    i = i2 + 1;
                }
            }
        }

        @WorkerThread
        private Api.zze zzb(com.google.android.gms.common.api.zzc zzcVar) {
            Api<O> apiZzanz = zzcVar.zzanz();
            if (!apiZzanz.zzant()) {
                return zzcVar.zzanz().zzanq().zza(zzcVar.getApplicationContext(), zzqc.this.mHandler.getLooper(), com.google.android.gms.common.internal.zzg.zzcd(zzcVar.getApplicationContext()), zzcVar.zzaoa(), this, this);
            }
            Api.zzh<?, O> zzhVarZzanr = apiZzanz.zzanr();
            return new com.google.android.gms.common.internal.zzah(zzcVar.getApplicationContext(), zzqc.this.mHandler.getLooper(), zzhVarZzanr.zzanw(), this, this, com.google.android.gms.common.internal.zzg.zzcd(zzcVar.getApplicationContext()), zzhVarZzanr.zzr(zzcVar.zzaoa()));
        }

        @WorkerThread
        private void zzc(zzpi zzpiVar) {
            Map map;
            zzpiVar.zza(this.f820uV);
            if (zzpiVar.f640iq == 3) {
                try {
                    Map<Object, zzpm.zza> map2 = this.f822uX.get(zzpiVar.f641sx);
                    if (map2 == null) {
                        ArrayMap arrayMap = new ArrayMap(1);
                        this.f822uX.put(zzpiVar.f641sx, arrayMap);
                        map = arrayMap;
                    } else {
                        map = map2;
                    }
                    Object obj = ((zzpi.zza) zzpiVar).f642sy;
                    map.put(((zzqm) obj).zzaqu(), obj);
                } catch (ClassCastException e) {
                    throw new IllegalStateException("Listener registration methods must implement ListenerApiMethod");
                }
            } else if (zzpiVar.f640iq == 4) {
                try {
                    Map<Object, zzpm.zza> map3 = this.f822uX.get(zzpiVar.f641sx);
                    zzqm zzqmVar = (zzqm) ((zzpi.zza) zzpiVar).f642sy;
                    if (map3 != null) {
                        map3.remove(zzqmVar.zzaqu());
                    } else {
                        Log.w("GoogleApiManager", "Received call to unregister a listener without a matching registration call.");
                    }
                } catch (ClassCastException e2) {
                    throw new IllegalStateException("Listener unregistration methods must implement ListenerApiMethod");
                }
            }
            try {
                zzpiVar.zzb(this.f819uU);
            } catch (DeadObjectException e3) {
                this.f818uT.disconnect();
                onConnectionSuspended(1);
            }
        }

        @WorkerThread
        private void zzj(ConnectionResult connectionResult) {
            Iterator<zzpl> it = this.f821uW.iterator();
            while (it.hasNext()) {
                it.next().zza(this.f815rQ, connectionResult);
            }
            this.f821uW.clear();
        }

        boolean isConnected() {
            return this.f818uT.isConnected();
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        @WorkerThread
        public void onConnected(@Nullable Bundle bundle) {
            zzaqi();
            zzj(ConnectionResult.f161rb);
            zzaqk();
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= this.f822uX.size()) {
                    zzaqh();
                    zzaql();
                    return;
                }
                Iterator<zzpm.zza> it = this.f822uX.get(this.f822uX.keyAt(i2)).values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().zzb(this.f819uU);
                    } catch (DeadObjectException e) {
                        this.f818uT.disconnect();
                        onConnectionSuspended(1);
                    }
                }
                i = i2 + 1;
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        @WorkerThread
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            zzaqi();
            zzqc.this.f799uH = -1;
            zzj(connectionResult);
            int iKeyAt = this.f820uV.keyAt(0);
            if (this.f817uS.isEmpty()) {
                this.f823uY = connectionResult;
                return;
            }
            synchronized (zzqc.zzamr) {
                if (zzqc.zzd(zzqc.this) != null && zzqc.this.f804uM.contains(this.f815rQ)) {
                    zzqc.zzd(zzqc.this).zzb(connectionResult, iKeyAt);
                } else if (!zzqc.this.zzc(connectionResult, iKeyAt)) {
                    if (connectionResult.getErrorCode() == 18) {
                        this.f824ud = true;
                    }
                    if (this.f824ud) {
                        zzqc.this.mHandler.sendMessageDelayed(Message.obtain(zzqc.this.mHandler, 8, this.f815rQ), zzqc.this.f809uf);
                    } else {
                        String strValueOf = String.valueOf(this.f815rQ.zzaon());
                        zzab(new Status(17, new StringBuilder(String.valueOf(strValueOf).length() + 38).append("API: ").append(strValueOf).append(" is not available on this device.").toString()));
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        @WorkerThread
        public void onConnectionSuspended(int i) {
            zzaqi();
            this.f824ud = true;
            zzqc.this.mHandler.sendMessageDelayed(Message.obtain(zzqc.this.mHandler, 8, this.f815rQ), zzqc.this.f809uf);
            zzqc.this.mHandler.sendMessageDelayed(Message.obtain(zzqc.this.mHandler, 9, this.f815rQ), zzqc.this.f808ue);
            zzqc.this.f799uH = -1;
        }

        @WorkerThread
        public void zzaqh() {
            while (this.f818uT.isConnected() && !this.f817uS.isEmpty()) {
                zzc(this.f817uS.remove());
            }
        }

        @WorkerThread
        public void zzaqi() {
            this.f823uY = null;
        }

        ConnectionResult zzaqj() {
            return this.f823uY;
        }

        @WorkerThread
        public void zzb(zzpi zzpiVar) {
            if (this.f818uT.isConnected()) {
                zzc(zzpiVar);
                zzaql();
                return;
            }
            this.f817uS.add(zzpiVar);
            if (this.f823uY == null || !this.f823uY.hasResolution()) {
                connect();
            } else {
                onConnectionFailed(this.f823uY);
            }
        }

        @WorkerThread
        public void zzb(zzpl zzplVar) {
            this.f821uW.add(zzplVar);
        }

        @WorkerThread
        public void zzf(int i, boolean z) {
            Iterator<zzpi> it = this.f817uS.iterator();
            while (it.hasNext()) {
                zzpi next = it.next();
                if (next.f641sx == i && next.f640iq != 1 && next.cancel()) {
                    it.remove();
                }
            }
            this.f820uV.get(i).release();
            this.f822uX.delete(i);
            if (z) {
                return;
            }
            this.f820uV.remove(i);
            zzqc.this.f806uO.remove(i);
            if (this.f820uV.size() == 0 && this.f817uS.isEmpty()) {
                zzaqk();
                this.f818uT.disconnect();
                zzqc.this.f802uK.remove(this.f815rQ);
                synchronized (zzqc.zzamr) {
                    zzqc.this.f804uM.remove(this.f815rQ);
                }
            }
        }

        @WorkerThread
        public void zzfn(int i) {
            this.f820uV.put(i, new zzqy(this.f815rQ.zzans(), this.f818uT));
        }

        @WorkerThread
        public void zzfo(final int i) {
            this.f820uV.get(i).zza(new zzqy.zzc() { // from class: com.google.android.gms.internal.zzqc.zzc.1
                @Override // com.google.android.gms.internal.zzqy.zzc
                public void zzaqn() {
                    if (zzc.this.f817uS.isEmpty()) {
                        zzc.this.zzf(i, false);
                    }
                }
            });
        }
    }

    private class zzd implements com.google.android.gms.common.internal.zzd.zzf {

        /* JADX INFO: renamed from: rQ */
        private final zzpj<?> f827rQ;

        /* JADX INFO: renamed from: uT */
        private final Api.zze f829uT;

        public zzd(Api.zze zzeVar, zzpj<?> zzpjVar) {
            this.f829uT = zzeVar;
            this.f827rQ = zzpjVar;
        }

        @Override // com.google.android.gms.common.internal.zzd.zzf
        @WorkerThread
        public void zzh(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                this.f829uT.zza(null, Collections.emptySet());
            } else {
                ((zzc) zzqc.this.f802uK.get(this.f827rQ)).onConnectionFailed(connectionResult);
            }
        }
    }

    private zzqc(Context context) {
        this(context, GoogleApiAvailability.getInstance());
    }

    private zzqc(Context context, GoogleApiAvailability googleApiAvailability) {
        this.f809uf = 5000L;
        this.f808ue = 120000L;
        this.f798uF = 10000L;
        this.f799uH = -1;
        this.f800uI = new AtomicInteger(1);
        this.f801uJ = new SparseArray<>();
        this.f802uK = new ConcurrentHashMap(5, 0.75f, 1);
        this.f803uL = null;
        this.f804uM = new com.google.android.gms.common.util.zza();
        this.f805uN = new ReferenceQueue<>();
        this.f806uO = new SparseArray<>();
        this.mContext = context;
        HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper(), this);
        this.f797sh = googleApiAvailability;
    }

    private int zza(com.google.android.gms.common.api.zzc<?> zzcVar) {
        int andIncrement = this.f800uI.getAndIncrement();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(6, andIncrement, 0, zzcVar));
        return andIncrement;
    }

    public static Pair<zzqc, Integer> zza(Context context, com.google.android.gms.common.api.zzc<?> zzcVar) {
        Pair<zzqc, Integer> pairCreate;
        synchronized (zzamr) {
            if (f796uG == null) {
                f796uG = new zzqc(context.getApplicationContext());
            }
            pairCreate = Pair.create(f796uG, Integer.valueOf(f796uG.zza(zzcVar)));
        }
        return pairCreate;
    }

    @WorkerThread
    private void zza(com.google.android.gms.common.api.zzc<?> zzcVar, int i) {
        Object objZzaob = zzcVar.zzaob();
        if (!this.f802uK.containsKey(objZzaob)) {
            this.f802uK.put((zzpj<?>) objZzaob, new zzc<>(zzcVar));
        }
        zzc<?> zzcVar2 = this.f802uK.get(objZzaob);
        zzcVar2.zzfn(i);
        this.f801uJ.put(i, zzcVar2);
        zzcVar2.connect();
        this.f806uO.put(i, new zza(zzcVar, i, this.f805uN));
        if (this.f807uP == null || !this.f807uP.f814uR.get()) {
            this.f807uP = new zzb(this.f805uN, this.f806uO);
            this.f807uP.start();
        }
    }

    @WorkerThread
    private void zza(zzpi zzpiVar) {
        this.f801uJ.get(zzpiVar.f641sx).zzb(zzpiVar);
    }

    public static zzqc zzaqd() {
        zzqc zzqcVar;
        synchronized (zzamr) {
            zzqcVar = f796uG;
        }
        return zzqcVar;
    }

    @WorkerThread
    private void zzaqe() {
        for (zzc<?> zzcVar : this.f802uK.values()) {
            zzcVar.zzaqi();
            zzcVar.connect();
        }
    }

    static /* synthetic */ zzpr zzd(zzqc zzqcVar) {
        return null;
    }

    @WorkerThread
    private void zze(int i, boolean z) {
        zzc<?> zzcVar = this.f801uJ.get(i);
        if (zzcVar == null) {
            Log.wtf("GoogleApiManager", new StringBuilder(52).append("onRelease received for unknown instance: ").append(i).toString(), new Exception());
            return;
        }
        if (!z) {
            this.f801uJ.delete(i);
        }
        zzcVar.zzf(i, z);
    }

    @WorkerThread
    private void zzfm(int i) {
        zzc<?> zzcVar = this.f801uJ.get(i);
        if (zzcVar == null) {
            Log.wtf("GoogleApiManager", new StringBuilder(64).append("onCleanupLeakInternal received for unknown instance: ").append(i).toString(), new Exception());
        } else {
            this.f801uJ.delete(i);
            zzcVar.zzfo(i);
        }
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                zza((zzpl) message.obj);
                break;
            case 2:
                zzfm(message.arg1);
                break;
            case 3:
                zzaqe();
                break;
            case 4:
                zza((zzpi) message.obj);
                break;
            case 5:
                if (this.f801uJ.get(message.arg1) != null) {
                    this.f801uJ.get(message.arg1).zzab(new Status(17, "Error resolution was canceled by the user."));
                }
                break;
            case 6:
                zza((com.google.android.gms.common.api.zzc<?>) message.obj, message.arg1);
                break;
            case 7:
                zze(message.arg1, message.arg2 == 1);
                break;
            case 8:
                if (this.f802uK.containsKey(message.obj)) {
                    this.f802uK.get(message.obj).resume();
                }
                break;
            case 9:
                if (this.f802uK.containsKey(message.obj)) {
                    this.f802uK.get(message.obj).zzapu();
                }
                break;
            case 10:
                if (this.f802uK.containsKey(message.obj)) {
                    this.f802uK.get(message.obj).zzaqm();
                }
                break;
            default:
                Log.w("GoogleApiManager", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                return false;
        }
        return true;
    }

    public void zza(ConnectionResult connectionResult, int i) {
        if (zzc(connectionResult, i)) {
            return;
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i, 0));
    }

    public <O extends Api.ApiOptions> void zza(com.google.android.gms.common.api.zzc<O> zzcVar, int i, zzpm.zza<? extends Result, Api.zzb> zzaVar) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, new zzpi.zza(zzcVar.getInstanceId(), i, zzaVar)));
    }

    public <O extends Api.ApiOptions, TResult> void zza(com.google.android.gms.common.api.zzc<O> zzcVar, int i, zzqw<Api.zzb, TResult> zzqwVar, TaskCompletionSource<TResult> taskCompletionSource) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, new zzpi.zzb(zzcVar.getInstanceId(), i, zzqwVar, taskCompletionSource)));
    }

    @WorkerThread
    public void zza(zzpl zzplVar) {
        for (zzpj<?> zzpjVar : zzplVar.zzaoq()) {
            zzc<?> zzcVar = this.f802uK.get(zzpjVar);
            if (zzcVar == null) {
                zzplVar.cancel();
                return;
            } else if (zzcVar.isConnected()) {
                zzplVar.zza(zzpjVar, ConnectionResult.f161rb);
            } else if (zzcVar.zzaqj() != null) {
                zzplVar.zza(zzpjVar, zzcVar.zzaqj());
            } else {
                zzcVar.zzb(zzplVar);
            }
        }
    }

    public void zza(zzpr zzprVar) {
        synchronized (zzamr) {
            if (zzprVar == null) {
                this.f803uL = null;
                this.f804uM.clear();
            }
        }
    }

    public void zzaoo() {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3));
    }

    boolean zzc(ConnectionResult connectionResult, int i) {
        if (!connectionResult.hasResolution() && !this.f797sh.isUserResolvableError(connectionResult.getErrorCode())) {
            return false;
        }
        this.f797sh.zza(this.mContext, connectionResult, i);
        return true;
    }

    public void zzd(int i, boolean z) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(7, i, z ? 1 : 2));
    }
}
