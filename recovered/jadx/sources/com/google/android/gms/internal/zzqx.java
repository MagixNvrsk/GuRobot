package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class zzqx<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {

    /* JADX INFO: renamed from: sV */
    private final WeakReference<GoogleApiClient> f860sV;

    /* JADX INFO: renamed from: vB */
    private final zza f862vB;

    /* JADX INFO: renamed from: vw */
    private ResultTransform<? super R, ? extends Result> f864vw = null;

    /* JADX INFO: renamed from: vx */
    private zzqx<? extends Result> f865vx = null;

    /* JADX INFO: renamed from: vy */
    private volatile ResultCallbacks<? super R> f866vy = null;

    /* JADX INFO: renamed from: vz */
    private PendingResult<R> f867vz = null;

    /* JADX INFO: renamed from: sT */
    private final Object f859sT = new Object();

    /* JADX INFO: renamed from: vA */
    private Status f861vA = null;

    /* JADX INFO: renamed from: vC */
    private boolean f863vC = false;

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    PendingResult<?> pendingResult = (PendingResult) message.obj;
                    synchronized (zzqx.this.f859sT) {
                        try {
                            if (pendingResult == null) {
                                zzqx.this.f865vx.zzac(new Status(13, "Transform returned null"));
                            } else if (pendingResult instanceof zzqs) {
                                zzqx.this.f865vx.zzac(((zzqs) pendingResult).getStatus());
                            } else {
                                zzqx.this.f865vx.zza(pendingResult);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                case 1:
                    RuntimeException runtimeException = (RuntimeException) message.obj;
                    String strValueOf = String.valueOf(runtimeException.getMessage());
                    Log.e("TransformedResultImpl", strValueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(strValueOf) : new String("Runtime exception on the transformation worker thread: "));
                    throw runtimeException;
                default:
                    Log.e("TransformedResultImpl", new StringBuilder(70).append("TransformationResultHandler received unknown message type: ").append(message.what).toString());
                    return;
            }
        }
    }

    public zzqx(WeakReference<GoogleApiClient> weakReference) {
        com.google.android.gms.common.internal.zzab.zzb(weakReference, "GoogleApiClient reference must not be null");
        this.f860sV = weakReference;
        GoogleApiClient googleApiClient = this.f860sV.get();
        this.f862vB = new zza(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzac(Status status) {
        synchronized (this.f859sT) {
            this.f861vA = status;
            zzad(this.f861vA);
        }
    }

    private void zzad(Status status) {
        synchronized (this.f859sT) {
            if (this.f864vw != null) {
                Status statusOnFailure = this.f864vw.onFailure(status);
                com.google.android.gms.common.internal.zzab.zzb(statusOnFailure, "onFailure must not return null");
                this.f865vx.zzac(statusOnFailure);
            } else if (zzaqy()) {
                this.f866vy.onFailure(status);
            }
        }
    }

    private void zzaqw() {
        if (this.f864vw == null && this.f866vy == null) {
            return;
        }
        GoogleApiClient googleApiClient = this.f860sV.get();
        if (!this.f863vC && this.f864vw != null && googleApiClient != null) {
            googleApiClient.zza(this);
            this.f863vC = true;
        }
        if (this.f861vA != null) {
            zzad(this.f861vA);
        } else if (this.f867vz != null) {
            this.f867vz.setResultCallback(this);
        }
    }

    private boolean zzaqy() {
        return (this.f866vy == null || this.f860sV.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zze(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(result);
                Log.w("TransformedResultImpl", new StringBuilder(String.valueOf(strValueOf).length() + 18).append("Unable to release ").append(strValueOf).toString(), e);
            }
        }
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    public void andFinally(@NonNull ResultCallbacks<? super R> resultCallbacks) {
        synchronized (this.f859sT) {
            com.google.android.gms.common.internal.zzab.zza(this.f866vy == null, "Cannot call andFinally() twice.");
            com.google.android.gms.common.internal.zzab.zza(this.f864vw == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f866vy = resultCallbacks;
            zzaqw();
        }
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public void onResult(final R r) {
        synchronized (this.f859sT) {
            if (!r.getStatus().isSuccess()) {
                zzac(r.getStatus());
                zze(r);
            } else if (this.f864vw != null) {
                zzqr.zzaqc().submit(new Runnable() { // from class: com.google.android.gms.internal.zzqx.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    @WorkerThread
                    public void run() {
                        try {
                            zzpo.f666sS.set(true);
                            zzqx.this.f862vB.sendMessage(zzqx.this.f862vB.obtainMessage(0, zzqx.this.f864vw.onSuccess(r)));
                        } catch (RuntimeException e) {
                            zzqx.this.f862vB.sendMessage(zzqx.this.f862vB.obtainMessage(1, e));
                        } finally {
                            zzpo.f666sS.set(false);
                            zzqx.this.zze(r);
                            GoogleApiClient googleApiClient = (GoogleApiClient) zzqx.this.f860sV.get();
                            if (googleApiClient != null) {
                                googleApiClient.zzb(zzqx.this);
                            }
                        }
                    }
                });
            } else if (zzaqy()) {
                this.f866vy.onSuccess(r);
            }
        }
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    @NonNull
    public <S extends Result> TransformedResult<S> then(@NonNull ResultTransform<? super R, ? extends S> resultTransform) {
        zzqx<? extends Result> zzqxVar;
        synchronized (this.f859sT) {
            com.google.android.gms.common.internal.zzab.zza(this.f864vw == null, "Cannot call then() twice.");
            com.google.android.gms.common.internal.zzab.zza(this.f866vy == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f864vw = resultTransform;
            zzqxVar = new zzqx<>(this.f860sV);
            this.f865vx = zzqxVar;
            zzaqw();
        }
        return zzqxVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zza(PendingResult<?> pendingResult) {
        synchronized (this.f859sT) {
            this.f867vz = pendingResult;
            zzaqw();
        }
    }

    void zzaqx() {
        this.f866vy = null;
    }
}
