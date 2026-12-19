package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzpo<R extends Result> extends PendingResult<R> {

    /* JADX INFO: renamed from: sS */
    static final ThreadLocal<Boolean> f666sS = new ThreadLocal<Boolean>() { // from class: com.google.android.gms.internal.zzpo.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: zzaoy, reason: merged with bridge method [inline-methods] */
        public Boolean initialValue() {
            return false;
        }
    };

    /* JADX INFO: renamed from: sT */
    private final Object f667sT;

    /* JADX INFO: renamed from: sU */
    protected final zza<R> f668sU;

    /* JADX INFO: renamed from: sV */
    protected final WeakReference<GoogleApiClient> f669sV;

    /* JADX INFO: renamed from: sW */
    private final ArrayList<PendingResult.zza> f670sW;

    /* JADX INFO: renamed from: sX */
    private ResultCallback<? super R> f671sX;

    /* JADX INFO: renamed from: sY */
    private zzb f672sY;

    /* JADX INFO: renamed from: sZ */
    private volatile boolean f673sZ;

    /* JADX INFO: renamed from: sm */
    private R f674sm;

    /* JADX INFO: renamed from: ta */
    private boolean f675ta;

    /* JADX INFO: renamed from: tb */
    private com.google.android.gms.common.internal.zzr f676tb;

    /* JADX INFO: renamed from: tc */
    private volatile zzqx<R> f677tc;

    /* JADX INFO: renamed from: td */
    private boolean f678td;
    private boolean zzak;
    private final CountDownLatch zzale;

    public static class zza<R extends Result> extends Handler {
        public zza() {
            this(Looper.getMainLooper());
        }

        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Pair pair = (Pair) message.obj;
                    zzb((ResultCallback) pair.first, (Result) pair.second);
                    break;
                case 2:
                    ((zzpo) message.obj).zzaa(Status.f211st);
                    break;
                default:
                    Log.wtf("BasePendingResult", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
                    break;
            }
        }

        public void zza(ResultCallback<? super R> resultCallback, R r) {
            sendMessage(obtainMessage(1, new Pair(resultCallback, r)));
        }

        public void zza(zzpo<R> zzpoVar, long j) {
            sendMessageDelayed(obtainMessage(2, zzpoVar), j);
        }

        public void zzaoz() {
            removeMessages(2);
        }

        protected void zzb(ResultCallback<? super R> resultCallback, R r) {
            try {
                resultCallback.onResult(r);
            } catch (RuntimeException e) {
                zzpo.zze(r);
                throw e;
            }
        }
    }

    private final class zzb {
        private zzb() {
        }

        protected void finalize() throws Throwable {
            zzpo.zze(zzpo.this.f674sm);
            super.finalize();
        }
    }

    @Deprecated
    zzpo() {
        this.f667sT = new Object();
        this.zzale = new CountDownLatch(1);
        this.f670sW = new ArrayList<>();
        this.f678td = false;
        this.f668sU = new zza<>(Looper.getMainLooper());
        this.f669sV = new WeakReference<>(null);
    }

    @Deprecated
    protected zzpo(Looper looper) {
        this.f667sT = new Object();
        this.zzale = new CountDownLatch(1);
        this.f670sW = new ArrayList<>();
        this.f678td = false;
        this.f668sU = new zza<>(looper);
        this.f669sV = new WeakReference<>(null);
    }

    protected zzpo(GoogleApiClient googleApiClient) {
        this.f667sT = new Object();
        this.zzale = new CountDownLatch(1);
        this.f670sW = new ArrayList<>();
        this.f678td = false;
        this.f668sU = new zza<>(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
        this.f669sV = new WeakReference<>(googleApiClient);
    }

    private R get() {
        R r;
        synchronized (this.f667sT) {
            com.google.android.gms.common.internal.zzab.zza(this.f673sZ ? false : true, "Result has already been consumed.");
            com.google.android.gms.common.internal.zzab.zza(isReady(), "Result is not ready.");
            r = this.f674sm;
            this.f674sm = null;
            this.f671sX = null;
            this.f673sZ = true;
        }
        zzaos();
        return r;
    }

    private void zzd(R r) {
        this.f674sm = r;
        this.f676tb = null;
        this.zzale.countDown();
        Status status = this.f674sm.getStatus();
        if (this.zzak) {
            this.f671sX = null;
        } else if (this.f671sX != null) {
            this.f668sU.zzaoz();
            this.f668sU.zza(this.f671sX, get());
        } else if (this.f674sm instanceof Releasable) {
            this.f672sY = new zzb();
        }
        Iterator<PendingResult.zza> it = this.f670sW.iterator();
        while (it.hasNext()) {
            it.next().zzv(status);
        }
        this.f670sW.clear();
    }

    public static void zze(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(result);
                Log.w("BasePendingResult", new StringBuilder(String.valueOf(strValueOf).length() + 18).append("Unable to release ").append(strValueOf).toString(), e);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final R await() {
        com.google.android.gms.common.internal.zzab.zza(Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread");
        com.google.android.gms.common.internal.zzab.zza(!this.f673sZ, "Result has already been consumed");
        com.google.android.gms.common.internal.zzab.zza(this.f677tc == null, "Cannot await if then() has been called.");
        try {
            this.zzale.await();
        } catch (InterruptedException e) {
            zzaa(Status.f209sr);
        }
        com.google.android.gms.common.internal.zzab.zza(isReady(), "Result is not ready.");
        return (R) get();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final R await(long j, TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzab.zza(j <= 0 || Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread when time is greater than zero.");
        com.google.android.gms.common.internal.zzab.zza(!this.f673sZ, "Result has already been consumed.");
        com.google.android.gms.common.internal.zzab.zza(this.f677tc == null, "Cannot await if then() has been called.");
        try {
            if (!this.zzale.await(j, timeUnit)) {
                zzaa(Status.f211st);
            }
        } catch (InterruptedException e) {
            zzaa(Status.f209sr);
        }
        com.google.android.gms.common.internal.zzab.zza(isReady(), "Result is not ready.");
        return (R) get();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public void cancel() {
        synchronized (this.f667sT) {
            if (this.zzak || this.f673sZ) {
                return;
            }
            if (this.f676tb != null) {
                try {
                    this.f676tb.cancel();
                } catch (RemoteException e) {
                }
            }
            zze(this.f674sm);
            this.zzak = true;
            zzd(zzc(Status.f212su));
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public boolean isCanceled() {
        boolean z;
        synchronized (this.f667sT) {
            z = this.zzak;
        }
        return z;
    }

    public final boolean isReady() {
        return this.zzale.getCount() == 0;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback<? super R> resultCallback) {
        synchronized (this.f667sT) {
            try {
                if (resultCallback == null) {
                    this.f671sX = null;
                    return;
                }
                com.google.android.gms.common.internal.zzab.zza(!this.f673sZ, "Result has already been consumed.");
                com.google.android.gms.common.internal.zzab.zza(this.f677tc == null, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.f668sU.zza(resultCallback, get());
                } else {
                    this.f671sX = resultCallback;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback<? super R> resultCallback, long j, TimeUnit timeUnit) {
        synchronized (this.f667sT) {
            try {
                if (resultCallback == null) {
                    this.f671sX = null;
                    return;
                }
                com.google.android.gms.common.internal.zzab.zza(!this.f673sZ, "Result has already been consumed.");
                com.google.android.gms.common.internal.zzab.zza(this.f677tc == null, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.f668sU.zza(resultCallback, get());
                } else {
                    this.f671sX = resultCallback;
                    this.f668sU.zza(this, timeUnit.toMillis(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> resultTransform) {
        TransformedResult<S> transformedResultThen;
        com.google.android.gms.common.internal.zzab.zza(!this.f673sZ, "Result has already been consumed.");
        synchronized (this.f667sT) {
            com.google.android.gms.common.internal.zzab.zza(this.f677tc == null, "Cannot call then() twice.");
            com.google.android.gms.common.internal.zzab.zza(this.f671sX == null, "Cannot call then() if callbacks are set.");
            this.f678td = true;
            this.f677tc = new zzqx<>(this.f669sV);
            transformedResultThen = this.f677tc.then(resultTransform);
            if (isReady()) {
                this.f668sU.zza(this.f677tc, get());
            } else {
                this.f671sX = this.f677tc;
            }
        }
        return transformedResultThen;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void zza(PendingResult.zza zzaVar) {
        com.google.android.gms.common.internal.zzab.zza(!this.f673sZ, "Result has already been consumed.");
        com.google.android.gms.common.internal.zzab.zzb(zzaVar != null, "Callback cannot be null.");
        synchronized (this.f667sT) {
            if (isReady()) {
                zzaVar.zzv(this.f674sm.getStatus());
            } else {
                this.f670sW.add(zzaVar);
            }
        }
    }

    protected final void zza(com.google.android.gms.common.internal.zzr zzrVar) {
        synchronized (this.f667sT) {
            this.f676tb = zzrVar;
        }
    }

    public final void zzaa(Status status) {
        synchronized (this.f667sT) {
            if (!isReady()) {
                zzc(zzc(status));
                this.f675ta = true;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public Integer zzaoj() {
        return null;
    }

    protected void zzaos() {
    }

    public boolean zzaov() {
        boolean zIsCanceled;
        synchronized (this.f667sT) {
            if (this.f669sV.get() == null || !this.f678td) {
                cancel();
            }
            zIsCanceled = isCanceled();
        }
        return zIsCanceled;
    }

    public void zzaow() {
        this.f678td = this.f678td || f666sS.get().booleanValue();
    }

    boolean zzaox() {
        return false;
    }

    protected abstract R zzc(Status status);

    public final void zzc(R r) {
        synchronized (this.f667sT) {
            if (this.f675ta || this.zzak || (isReady() && zzaox())) {
                zze(r);
                return;
            }
            com.google.android.gms.common.internal.zzab.zza(!isReady(), "Results have already been set");
            com.google.android.gms.common.internal.zzab.zza(this.f673sZ ? false : true, "Result has already been consumed");
            zzd(r);
        }
    }
}
