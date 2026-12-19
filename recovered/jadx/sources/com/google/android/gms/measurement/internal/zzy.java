package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.os.Process;
import android.support.annotation.BinderThread;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class zzy extends zzm.zza {
    private final zzx ahD;
    private final boolean alt;

    public zzy(zzx zzxVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzxVar);
        this.ahD = zzxVar;
        this.alt = false;
    }

    public zzy(zzx zzxVar, boolean z) {
        com.google.android.gms.common.internal.zzab.zzy(zzxVar);
        this.ahD = zzxVar;
        this.alt = z;
    }

    @BinderThread
    private void zzf(AppMetadata appMetadata) {
        com.google.android.gms.common.internal.zzab.zzy(appMetadata);
        zzmf(appMetadata.packageName);
        this.ahD.zzbrz().zzmq(appMetadata.aic);
    }

    @BinderThread
    private void zzmf(String str) throws SecurityException {
        if (TextUtils.isEmpty(str)) {
            this.ahD.zzbsd().zzbsv().log("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        try {
            zzmg(str);
        } catch (SecurityException e) {
            this.ahD.zzbsd().zzbsv().zzj("Measurement Service called with invalid calling package", str);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public List<UserAttributeParcel> zza(final AppMetadata appMetadata, boolean z) {
        zzf(appMetadata);
        try {
            List<zzak> list = (List) this.ahD.zzbsc().zzd(new Callable<List<zzak>>() { // from class: com.google.android.gms.measurement.internal.zzy.7
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: zzbuk, reason: merged with bridge method [inline-methods] */
                public List<zzak> call() throws Exception {
                    zzy.this.ahD.zzbuh();
                    return zzy.this.ahD.zzbry().zzlm(appMetadata.packageName);
                }
            }).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzak zzakVar : list) {
                if (z || !zzal.zzmt(zzakVar.mName)) {
                    arrayList.add(new UserAttributeParcel(zzakVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.ahD.zzbsd().zzbsv().zzj("Failed to get user attributes", e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public void zza(final AppMetadata appMetadata) {
        zzf(appMetadata);
        this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzy.8
            @Override // java.lang.Runnable
            public void run() {
                zzy.this.ahD.zzbuh();
                zzy.this.zzme(appMetadata.aig);
                zzy.this.ahD.zzd(appMetadata);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public void zza(final EventParcel eventParcel, final AppMetadata appMetadata) {
        com.google.android.gms.common.internal.zzab.zzy(eventParcel);
        zzf(appMetadata);
        this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzy.2
            @Override // java.lang.Runnable
            public void run() {
                zzy.this.ahD.zzbuh();
                zzy.this.zzme(appMetadata.aig);
                zzy.this.ahD.zzb(eventParcel, appMetadata);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public void zza(final EventParcel eventParcel, final String str, final String str2) {
        com.google.android.gms.common.internal.zzab.zzy(eventParcel);
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzmf(str);
        this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzy.3
            @Override // java.lang.Runnable
            public void run() {
                zzy.this.ahD.zzbuh();
                zzy.this.zzme(str2);
                zzy.this.ahD.zzb(eventParcel, str);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public void zza(final UserAttributeParcel userAttributeParcel, final AppMetadata appMetadata) {
        com.google.android.gms.common.internal.zzab.zzy(userAttributeParcel);
        zzf(appMetadata);
        if (userAttributeParcel.getValue() == null) {
            this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzy.5
                @Override // java.lang.Runnable
                public void run() {
                    zzy.this.ahD.zzbuh();
                    zzy.this.zzme(appMetadata.aig);
                    zzy.this.ahD.zzc(userAttributeParcel, appMetadata);
                }
            });
        } else {
            this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzy.6
                @Override // java.lang.Runnable
                public void run() {
                    zzy.this.ahD.zzbuh();
                    zzy.this.zzme(appMetadata.aig);
                    zzy.this.ahD.zzb(userAttributeParcel, appMetadata);
                }
            });
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public byte[] zza(final EventParcel eventParcel, final String str) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(eventParcel);
        zzmf(str);
        this.ahD.zzbsd().zzbtb().zzj("Log and bundle. event", eventParcel.name);
        long jNanoTime = this.ahD.zzyw().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.ahD.zzbsc().zze(new Callable<byte[]>() { // from class: com.google.android.gms.measurement.internal.zzy.4
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: zzbuj, reason: merged with bridge method [inline-methods] */
                public byte[] call() throws Exception {
                    zzy.this.ahD.zzbuh();
                    return zzy.this.ahD.zza(eventParcel, str);
                }
            }).get();
            if (bArr == null) {
                this.ahD.zzbsd().zzbsv().log("Log and bundle returned null");
                bArr = new byte[0];
            }
            this.ahD.zzbsd().zzbtb().zzd("Log and bundle processed. event, size, time_ms", eventParcel.name, Integer.valueOf(bArr.length), Long.valueOf((this.ahD.zzyw().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.ahD.zzbsd().zzbsv().zze("Failed to log and bundle. event, error", eventParcel.name, e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzm
    @BinderThread
    public void zzb(final AppMetadata appMetadata) {
        zzf(appMetadata);
        this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzy.1
            @Override // java.lang.Runnable
            public void run() {
                zzy.this.ahD.zzbuh();
                zzy.this.zzme(appMetadata.aig);
                zzy.this.ahD.zzc(appMetadata);
            }
        });
    }

    @WorkerThread
    void zzme(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(":", 2);
        if (strArrSplit.length == 2) {
            try {
                long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
                if (jLongValue > 0) {
                    this.ahD.zzbse().ajX.zzh(strArrSplit[1], jLongValue);
                } else {
                    this.ahD.zzbsd().zzbsx().zzj("Combining sample with a non-positive weight", Long.valueOf(jLongValue));
                }
            } catch (NumberFormatException e) {
                this.ahD.zzbsd().zzbsx().zzj("Combining sample with a non-number weight", strArrSplit[0]);
            }
        }
    }

    protected void zzmg(String str) throws SecurityException {
        int iMyUid = this.alt ? Process.myUid() : Binder.getCallingUid();
        if (com.google.android.gms.common.util.zzy.zzb(this.ahD.getContext(), iMyUid, str)) {
            return;
        }
        if (!com.google.android.gms.common.util.zzy.zze(this.ahD.getContext(), iMyUid) || this.ahD.zzbty()) {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }
}
