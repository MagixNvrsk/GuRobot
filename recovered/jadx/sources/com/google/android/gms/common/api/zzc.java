package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.util.Pair;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.internal.zzpj;
import com.google.android.gms.internal.zzpm;
import com.google.android.gms.internal.zzqc;
import com.google.android.gms.internal.zzqd;
import com.google.android.gms.internal.zzqo;
import com.google.android.gms.internal.zzqw;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzc<O extends Api.ApiOptions> {
    private final Context mContext;
    private final int mId;

    /* JADX INFO: renamed from: pN */
    private final Api<O> f220pN;

    /* JADX INFO: renamed from: rO */
    private final zzqo f221rO;

    /* JADX INFO: renamed from: rP */
    private final O f222rP;

    /* JADX INFO: renamed from: rQ */
    private final zzpj<O> f223rQ;

    /* JADX INFO: renamed from: rR */
    private final zzqc f224rR;

    /* JADX INFO: renamed from: rS */
    private final GoogleApiClient f225rS;

    /* JADX INFO: renamed from: rT */
    private final AtomicBoolean f226rT;

    /* JADX INFO: renamed from: rU */
    private final AtomicInteger f227rU;
    private final Looper zzahv;

    public zzc(@NonNull Context context, Api<O> api, O o) {
        this(context, api, o, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
    }

    public zzc(@NonNull Context context, Api<O> api, O o, Looper looper) {
        this.f226rT = new AtomicBoolean(false);
        this.f227rU = new AtomicInteger(0);
        zzab.zzb(context, "Null context is not permitted.");
        zzab.zzb(api, "Api must not be null.");
        zzab.zzb(looper, "Looper must not be null.");
        this.mContext = context.getApplicationContext();
        this.f220pN = api;
        this.f222rP = o;
        this.zzahv = looper;
        this.f221rO = new zzqo();
        this.f223rQ = new zzpj<>(this.f220pN, this.f222rP);
        this.f225rS = new zzqd(this);
        Pair<zzqc, Integer> pairZza = zzqc.zza(this.mContext, (zzc<?>) this);
        this.f224rR = (zzqc) pairZza.first;
        this.mId = ((Integer) pairZza.second).intValue();
    }

    private <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zza(int i, @NonNull T t) {
        t.zzaow();
        this.f224rR.zza(this, i, t);
        return t;
    }

    private <TResult, A extends Api.zzb> Task<TResult> zza(int i, @NonNull zzqw<A, TResult> zzqwVar) {
        TaskCompletionSource<TResult> taskCompletionSource = new TaskCompletionSource<>();
        this.f224rR.zza(this, i, zzqwVar, taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public Context getApplicationContext() {
        return this.mContext;
    }

    public int getInstanceId() {
        return this.mId;
    }

    public Looper getLooper() {
        return this.zzahv;
    }

    public void release() {
        if (this.f226rT.getAndSet(true)) {
            return;
        }
        this.f221rO.release();
        this.f224rR.zzd(this.mId, this.f227rU.get() > 0);
    }

    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zza(@NonNull T t) {
        return (T) zza(0, t);
    }

    public <TResult, A extends Api.zzb> Task<TResult> zza(zzqw<A, TResult> zzqwVar) {
        return zza(0, zzqwVar);
    }

    public void zzanx() {
        this.f227rU.incrementAndGet();
    }

    public void zzany() {
        if (this.f227rU.decrementAndGet() == 0 && this.f226rT.get()) {
            this.f224rR.zzd(this.mId, false);
        }
    }

    public Api<O> zzanz() {
        return this.f220pN;
    }

    public O zzaoa() {
        return this.f222rP;
    }

    public zzpj<O> zzaob() {
        return this.f223rQ;
    }

    public GoogleApiClient zzaoc() {
        return this.f225rS;
    }

    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzb(@NonNull T t) {
        return (T) zza(1, t);
    }

    public <TResult, A extends Api.zzb> Task<TResult> zzb(zzqw<A, TResult> zzqwVar) {
        return zza(1, zzqwVar);
    }
}
