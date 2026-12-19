package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Size;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.zzapo;
import com.google.android.gms.internal.zzug;
import com.google.android.gms.internal.zzuh;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzx {
    private static volatile zzx akP;
    private final zzd akQ;
    private final zzt akR;
    private final zzp akS;
    private final zzw akT;
    private final zzaf akU;
    private final zzv akV;
    private final AppMeasurement akW;
    private final zzal akX;
    private final zze akY;
    private final zzq akZ;
    private final zzad ala;
    private final zzg alb;
    private final zzac alc;
    private final zzn ald;
    private final zzr ale;
    private final zzai alf;
    private final zzc alg;
    public final FirebaseAnalytics alh;
    private boolean ali;
    private Boolean alj;
    private FileLock alk;
    private FileChannel all;
    private List<Long> alm;
    private int aln;
    private int alo;
    private final Context mContext;
    private final com.google.android.gms.common.util.zze zzaoc;
    private final boolean zzcwq;

    private class zza implements zze.zzb {
        zzuh.zze alq;
        List<Long> alr;
        long als;
        List<zzuh.zzb> zzalc;

        private zza() {
        }

        private long zza(zzuh.zzb zzbVar) {
            return ((zzbVar.ano.longValue() / 1000) / 60) / 60;
        }

        boolean isEmpty() {
            return this.zzalc == null || this.zzalc.isEmpty();
        }

        @Override // com.google.android.gms.measurement.internal.zze.zzb
        public boolean zza(long j, zzuh.zzb zzbVar) {
            com.google.android.gms.common.internal.zzab.zzy(zzbVar);
            if (this.zzalc == null) {
                this.zzalc = new ArrayList();
            }
            if (this.alr == null) {
                this.alr = new ArrayList();
            }
            if (this.zzalc.size() > 0 && zza(this.zzalc.get(0)) != zza(zzbVar)) {
                return false;
            }
            long jAM = this.als + ((long) zzbVar.m174aM());
            if (jAM >= zzx.this.zzbsf().zzbri()) {
                return false;
            }
            this.als = jAM;
            this.zzalc.add(zzbVar);
            this.alr.add(Long.valueOf(j));
            return this.zzalc.size() < zzx.this.zzbsf().zzbrj();
        }

        @Override // com.google.android.gms.measurement.internal.zze.zzb
        public void zzc(zzuh.zze zzeVar) {
            com.google.android.gms.common.internal.zzab.zzy(zzeVar);
            this.alq = zzeVar;
        }
    }

    zzx(zzab zzabVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzabVar);
        this.mContext = zzabVar.mContext;
        this.zzaoc = zzabVar.zzl(this);
        this.akQ = zzabVar.zza(this);
        zzt zztVarZzb = zzabVar.zzb(this);
        zztVarZzb.initialize();
        this.akR = zztVarZzb;
        zzp zzpVarZzc = zzabVar.zzc(this);
        zzpVarZzc.initialize();
        this.akS = zzpVarZzc;
        zzbsd().zzbta().zzj("App measurement is starting up, version", Long.valueOf(zzbsf().zzbpz()));
        zzbsd().zzbta().log("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        zzbsd().zzbtb().log("Debug logging enabled");
        zzbsd().zzbtb().zzj("AppMeasurement singleton hash", Integer.valueOf(System.identityHashCode(this)));
        this.akX = zzabVar.zzi(this);
        zzg zzgVarZzn = zzabVar.zzn(this);
        zzgVarZzn.initialize();
        this.alb = zzgVarZzn;
        zzn zznVarZzo = zzabVar.zzo(this);
        zznVarZzo.initialize();
        this.ald = zznVarZzo;
        zze zzeVarZzj = zzabVar.zzj(this);
        zzeVarZzj.initialize();
        this.akY = zzeVarZzj;
        zzc zzcVarZzr = zzabVar.zzr(this);
        zzcVarZzr.initialize();
        this.alg = zzcVarZzr;
        zzq zzqVarZzk = zzabVar.zzk(this);
        zzqVarZzk.initialize();
        this.akZ = zzqVarZzk;
        zzad zzadVarZzm = zzabVar.zzm(this);
        zzadVarZzm.initialize();
        this.ala = zzadVarZzm;
        zzac zzacVarZzh = zzabVar.zzh(this);
        zzacVarZzh.initialize();
        this.alc = zzacVarZzh;
        zzai zzaiVarZzq = zzabVar.zzq(this);
        zzaiVarZzq.initialize();
        this.alf = zzaiVarZzq;
        this.ale = zzabVar.zzp(this);
        this.akW = zzabVar.zzg(this);
        this.alh = new FirebaseAnalytics(this);
        zzaf zzafVarZze = zzabVar.zze(this);
        zzafVarZze.initialize();
        this.akU = zzafVarZze;
        zzv zzvVarZzf = zzabVar.zzf(this);
        zzvVarZzf.initialize();
        this.akV = zzvVarZzf;
        zzw zzwVarZzd = zzabVar.zzd(this);
        zzwVarZzd.initialize();
        this.akT = zzwVarZzd;
        if (this.aln != this.alo) {
            zzbsd().zzbsv().zze("Not all components initialized", Integer.valueOf(this.aln), Integer.valueOf(this.alo));
        }
        this.zzcwq = true;
        if (!this.akQ.zzabc() && !zzbty()) {
            if (!(this.mContext.getApplicationContext() instanceof Application)) {
                zzbsd().zzbsx().log("Application context is not an Application");
            } else if (Build.VERSION.SDK_INT >= 14) {
                zzbru().zzbun();
            } else {
                zzbsd().zzbtb().log("Not tracking deep linking pre-ICS");
            }
        }
        this.akT.zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzx.1
            @Override // java.lang.Runnable
            public void run() {
                zzx.this.start();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void zza(int i, Throwable th, byte[] bArr) {
        zzwu();
        zzzg();
        if (bArr == null) {
            bArr = new byte[0];
        }
        List<Long> list = this.alm;
        this.alm = null;
        if ((i != 200 && i != 204) || th != null) {
            zzbsd().zzbtc().zze("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            zzbse().ajZ.set(zzyw().currentTimeMillis());
            if (i == 503 || i == 429) {
                zzbse().aka.set(zzyw().currentTimeMillis());
            }
            zzbue();
            return;
        }
        zzbse().ajY.set(zzyw().currentTimeMillis());
        zzbse().ajZ.set(0L);
        zzbue();
        zzbsd().zzbtc().zze("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
        zzbry().beginTransaction();
        try {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                zzbry().zzbh(it.next().longValue());
            }
            zzbry().setTransactionSuccessful();
            zzbry().endTransaction();
            if (zzbts().zzadj() && zzbud()) {
                zzbuc();
            } else {
                zzbue();
            }
        } catch (Throwable th2) {
            zzbry().endTransaction();
            throw th2;
        }
    }

    private void zza(zzaa zzaaVar) {
        if (zzaaVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!zzaaVar.isInitialized()) {
            throw new IllegalStateException("Component not initialized");
        }
    }

    private void zza(zzz zzzVar) {
        if (zzzVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private zzuh.zza[] zza(String str, zzuh.zzg[] zzgVarArr, zzuh.zzb[] zzbVarArr) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        return zzbrt().zza(str, zzbVarArr, zzgVarArr);
    }

    private void zzad(List<Long> list) {
        com.google.android.gms.common.internal.zzab.zzbo(!list.isEmpty());
        if (this.alm != null) {
            zzbsd().zzbsv().log("Set uploading progress before finishing the previous upload");
        } else {
            this.alm = new ArrayList(list);
        }
    }

    @WorkerThread
    private boolean zzbub() {
        zzwu();
        return this.alm != null;
    }

    private boolean zzbud() {
        zzwu();
        zzzg();
        return zzbry().zzbsl() || !TextUtils.isEmpty(zzbry().zzbsg());
    }

    @WorkerThread
    private void zzbue() {
        zzwu();
        zzzg();
        if (zzbui()) {
            if (!zzbto() || !zzbud()) {
                zzbtt().unregister();
                zzbtu().cancel();
                return;
            }
            long jZzbuf = zzbuf();
            if (jZzbuf == 0) {
                zzbtt().unregister();
                zzbtu().cancel();
                return;
            }
            if (!zzbts().zzadj()) {
                zzbtt().zzadg();
                zzbtu().cancel();
                return;
            }
            long j = zzbse().aka.get();
            long jZzbrm = zzbsf().zzbrm();
            if (!zzbrz().zzg(j, jZzbrm)) {
                jZzbuf = Math.max(jZzbuf, j + jZzbrm);
            }
            zzbtt().unregister();
            long jCurrentTimeMillis = jZzbuf - zzyw().currentTimeMillis();
            if (jCurrentTimeMillis <= 0) {
                zzbtu().zzv(1L);
            } else {
                zzbsd().zzbtc().zzj("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis));
                zzbtu().zzv(jCurrentTimeMillis);
            }
        }
    }

    private long zzbuf() {
        long jCurrentTimeMillis = zzyw().currentTimeMillis();
        long jZzbrp = zzbsf().zzbrp();
        long jZzbrn = zzbsf().zzbrn();
        long j = zzbse().ajY.get();
        long j2 = zzbse().ajZ.get();
        long jMax = Math.max(zzbry().zzbsj(), zzbry().zzbsk());
        if (jMax == 0) {
            return 0L;
        }
        long jAbs = jCurrentTimeMillis - Math.abs(jMax - jCurrentTimeMillis);
        long jAbs2 = jCurrentTimeMillis - Math.abs(j - jCurrentTimeMillis);
        long jAbs3 = jCurrentTimeMillis - Math.abs(j2 - jCurrentTimeMillis);
        long jMax2 = Math.max(jAbs2, jAbs3);
        long jZzbrq = jZzbrp + jAbs;
        if (!zzbrz().zzg(jMax2, jZzbrn)) {
            jZzbrq = jMax2 + jZzbrn;
        }
        if (jAbs3 == 0 || jAbs3 < jAbs) {
            return jZzbrq;
        }
        for (int i = 0; i < zzbsf().zzbrr(); i++) {
            jZzbrq += ((long) (1 << i)) * zzbsf().zzbrq();
            if (jZzbrq > jAbs3) {
                return jZzbrq;
            }
        }
        return 0L;
    }

    public static zzx zzdo(Context context) {
        com.google.android.gms.common.internal.zzab.zzy(context);
        com.google.android.gms.common.internal.zzab.zzy(context.getApplicationContext());
        if (akP == null) {
            synchronized (zzx.class) {
                if (akP == null) {
                    akP = new zzab(context).zzbum();
                }
            }
        }
        return akP;
    }

    @WorkerThread
    private void zze(AppMetadata appMetadata) {
        boolean z = true;
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(appMetadata);
        com.google.android.gms.common.internal.zzab.zzhr(appMetadata.packageName);
        com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(appMetadata.packageName);
        String strZzly = zzbse().zzly(appMetadata.packageName);
        boolean z2 = false;
        if (zzaVarZzln == null) {
            com.google.android.gms.measurement.internal.zza zzaVar = new com.google.android.gms.measurement.internal.zza(this, appMetadata.packageName);
            zzaVar.zzky(zzbse().zzbtf());
            zzaVar.zzla(strZzly);
            zzaVarZzln = zzaVar;
            z2 = true;
        } else if (!strZzly.equals(zzaVarZzln.zzbpt())) {
            zzaVarZzln.zzla(strZzly);
            zzaVarZzln.zzky(zzbse().zzbtf());
            z2 = true;
        }
        if (!TextUtils.isEmpty(appMetadata.aic) && !appMetadata.aic.equals(zzaVarZzln.zzbps())) {
            zzaVarZzln.zzkz(appMetadata.aic);
            z2 = true;
        }
        if (!TextUtils.isEmpty(appMetadata.aik) && !appMetadata.aik.equals(zzaVarZzln.zzbpu())) {
            zzaVarZzln.zzlb(appMetadata.aik);
            z2 = true;
        }
        if (appMetadata.aie != 0 && appMetadata.aie != zzaVarZzln.zzbpz()) {
            zzaVarZzln.zzax(appMetadata.aie);
            z2 = true;
        }
        if (!TextUtils.isEmpty(appMetadata.aav) && !appMetadata.aav.equals(zzaVarZzln.zzxc())) {
            zzaVarZzln.setAppVersion(appMetadata.aav);
            z2 = true;
        }
        if (appMetadata.aij != zzaVarZzln.zzbpx()) {
            zzaVarZzln.zzaw(appMetadata.aij);
            z2 = true;
        }
        if (!TextUtils.isEmpty(appMetadata.aid) && !appMetadata.aid.equals(zzaVarZzln.zzbpy())) {
            zzaVarZzln.zzlc(appMetadata.aid);
            z2 = true;
        }
        if (appMetadata.aif != zzaVarZzln.zzbqa()) {
            zzaVarZzln.zzay(appMetadata.aif);
            z2 = true;
        }
        if (appMetadata.aih != zzaVarZzln.zzbqb()) {
            zzaVarZzln.setMeasurementEnabled(appMetadata.aih);
        } else {
            z = z2;
        }
        if (z) {
            zzbry().zza(zzaVarZzln);
        }
    }

    private boolean zzi(String str, long j) {
        zze zzeVarZzbry;
        int i;
        boolean z;
        int i2;
        boolean z2;
        zzbry().beginTransaction();
        try {
            zza zzaVar = new zza();
            zzbry().zza(str, j, zzaVar);
            if (zzaVar.isEmpty()) {
                zzbry().setTransactionSuccessful();
                return false;
            }
            zzuh.zze zzeVar = zzaVar.alq;
            zzeVar.anv = new zzuh.zzb[zzaVar.zzalc.size()];
            int i3 = 0;
            int i4 = 0;
            while (i4 < zzaVar.zzalc.size()) {
                if (zzbsa().zzax(zzaVar.alq.zzck, zzaVar.zzalc.get(i4).name)) {
                    zzbsd().zzbsx().zzj("Dropping blacklisted raw event", zzaVar.zzalc.get(i4).name);
                    zzbrz().zze(11, "_ev", zzaVar.zzalc.get(i4).name);
                    i = i3;
                } else {
                    if (zzbsa().zzay(zzaVar.alq.zzck, zzaVar.zzalc.get(i4).name)) {
                        if (zzaVar.zzalc.get(i4).ann == null) {
                            zzaVar.zzalc.get(i4).ann = new zzuh.zzc[0];
                        }
                        zzuh.zzc[] zzcVarArr = zzaVar.zzalc.get(i4).ann;
                        int length = zzcVarArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                z = false;
                                break;
                            }
                            zzuh.zzc zzcVar = zzcVarArr[i5];
                            if ("_c".equals(zzcVar.name)) {
                                zzcVar.anr = 1L;
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            zzbsd().zzbtc().zzj("Marking event as conversion", zzaVar.zzalc.get(i4).name);
                            zzuh.zzc[] zzcVarArr2 = (zzuh.zzc[]) Arrays.copyOf(zzaVar.zzalc.get(i4).ann, zzaVar.zzalc.get(i4).ann.length + 1);
                            zzuh.zzc zzcVar2 = new zzuh.zzc();
                            zzcVar2.name = "_c";
                            zzcVar2.anr = 1L;
                            zzcVarArr2[zzcVarArr2.length - 1] = zzcVar2;
                            zzaVar.zzalc.get(i4).ann = zzcVarArr2;
                        }
                        boolean zZzmj = zzal.zzmj(zzaVar.zzalc.get(i4).name);
                        if (zZzmj && zzbry().zza(zzbtz(), zzaVar.alq.zzck, false, zZzmj, false).air - ((long) zzbsf().zzlf(zzaVar.alq.zzck)) > 0) {
                            zzbsd().zzbsx().log("Too many conversions. Not logging as conversion.");
                            zzuh.zzb zzbVar = zzaVar.zzalc.get(i4);
                            boolean z3 = false;
                            zzuh.zzc zzcVar3 = null;
                            zzuh.zzc[] zzcVarArr3 = zzaVar.zzalc.get(i4).ann;
                            int length2 = zzcVarArr3.length;
                            int i6 = 0;
                            while (i6 < length2) {
                                zzuh.zzc zzcVar4 = zzcVarArr3[i6];
                                if ("_c".equals(zzcVar4.name)) {
                                    z2 = z3;
                                } else if ("_err".equals(zzcVar4.name)) {
                                    zzuh.zzc zzcVar5 = zzcVar3;
                                    z2 = true;
                                    zzcVar4 = zzcVar5;
                                } else {
                                    zzcVar4 = zzcVar3;
                                    z2 = z3;
                                }
                                i6++;
                                z3 = z2;
                                zzcVar3 = zzcVar4;
                            }
                            if (z3 && zzcVar3 != null) {
                                zzuh.zzc[] zzcVarArr4 = new zzuh.zzc[zzbVar.ann.length - 1];
                                int i7 = 0;
                                zzuh.zzc[] zzcVarArr5 = zzbVar.ann;
                                int length3 = zzcVarArr5.length;
                                int i8 = 0;
                                while (i8 < length3) {
                                    zzuh.zzc zzcVar6 = zzcVarArr5[i8];
                                    if (zzcVar6 != zzcVar3) {
                                        i2 = i7 + 1;
                                        zzcVarArr4[i7] = zzcVar6;
                                    } else {
                                        i2 = i7;
                                    }
                                    i8++;
                                    i7 = i2;
                                }
                                zzaVar.zzalc.get(i4).ann = zzcVarArr4;
                            } else if (zzcVar3 != null) {
                                zzcVar3.name = "_err";
                                zzcVar3.anr = 10L;
                            } else {
                                zzbsd().zzbsv().log("Did not find conversion parameter. Error not tracked");
                            }
                        }
                    }
                    zzeVar.anv[i3] = zzaVar.zzalc.get(i4);
                    i = i3 + 1;
                }
                i4++;
                i3 = i;
            }
            if (i3 < zzaVar.zzalc.size()) {
                zzeVar.anv = (zzuh.zzb[]) Arrays.copyOf(zzeVar.anv, i3);
            }
            zzeVar.anO = zza(zzaVar.alq.zzck, zzaVar.alq.anw, zzeVar.anv);
            zzeVar.any = zzeVar.anv[0].ano;
            zzeVar.anz = zzeVar.anv[0].ano;
            for (int i9 = 1; i9 < zzeVar.anv.length; i9++) {
                zzuh.zzb zzbVar2 = zzeVar.anv[i9];
                if (zzbVar2.ano.longValue() < zzeVar.any.longValue()) {
                    zzeVar.any = zzbVar2.ano;
                }
                if (zzbVar2.ano.longValue() > zzeVar.anz.longValue()) {
                    zzeVar.anz = zzbVar2.ano;
                }
            }
            String str2 = zzaVar.alq.zzck;
            com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(str2);
            if (zzaVarZzln == null) {
                zzbsd().zzbsv().log("Bundling raw events w/o app info");
            } else {
                long jZzbpw = zzaVarZzln.zzbpw();
                zzeVar.anB = jZzbpw != 0 ? Long.valueOf(jZzbpw) : null;
                long jZzbpv = zzaVarZzln.zzbpv();
                if (jZzbpv != 0) {
                    jZzbpw = jZzbpv;
                }
                zzeVar.anA = jZzbpw != 0 ? Long.valueOf(jZzbpw) : null;
                zzaVarZzln.zzbqf();
                zzeVar.anM = Integer.valueOf((int) zzaVarZzln.zzbqc());
                zzaVarZzln.zzau(zzeVar.any.longValue());
                zzaVarZzln.zzav(zzeVar.anz.longValue());
                zzbry().zza(zzaVarZzln);
            }
            zzeVar.aig = zzbsd().zzbtd();
            zzbry().zza(zzeVar);
            zzbry().zzac(zzaVar.alr);
            zzbry().zzlt(str2);
            zzbry().setTransactionSuccessful();
            return true;
        } finally {
            zzbry().endTransaction();
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    @WorkerThread
    public boolean isEnabled() {
        boolean zBooleanValue = false;
        zzwu();
        zzzg();
        if (zzbsf().zzbrd()) {
            return false;
        }
        Boolean boolZzbre = zzbsf().zzbre();
        if (boolZzbre != null) {
            zBooleanValue = boolZzbre.booleanValue();
        } else if (!zzbsf().zzaqp()) {
            zBooleanValue = true;
        }
        return zzbse().zzcc(zBooleanValue);
    }

    @WorkerThread
    protected void start() {
        zzwu();
        if (zzbty() && (!this.akT.isInitialized() || this.akT.zzbul())) {
            zzbsd().zzbsv().log("Scheduler shutting down before Scion.start() called");
            return;
        }
        zzbry().zzbsh();
        if (zzbto()) {
            if (!zzbsf().zzabc() && !TextUtils.isEmpty(zzbrv().zzbps())) {
                String strZzbti = zzbse().zzbti();
                if (strZzbti == null) {
                    zzbse().zzlz(zzbrv().zzbps());
                } else if (!strZzbti.equals(zzbrv().zzbps())) {
                    zzbsd().zzbta().log("Rechecking which service to use due to a GMP App Id change");
                    zzbse().zzbtk();
                    this.ala.disconnect();
                    this.ala.zzaai();
                    zzbse().zzlz(zzbrv().zzbps());
                }
            }
            if (!zzbsf().zzabc() && !zzbty() && !TextUtils.isEmpty(zzbrv().zzbps())) {
                zzbru().zzbuo();
            }
        } else if (isEnabled()) {
            if (!zzbrz().zzeo("android.permission.INTERNET")) {
                zzbsd().zzbsv().log("App is missing INTERNET permission");
            }
            if (!zzbrz().zzeo("android.permission.ACCESS_NETWORK_STATE")) {
                zzbsd().zzbsv().log("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!zzu.zzav(getContext())) {
                zzbsd().zzbsv().log("AppMeasurementReceiver not registered/enabled");
            }
            if (!zzae.zzaw(getContext())) {
                zzbsd().zzbsv().log("AppMeasurementService not registered/enabled");
            }
            zzbsd().zzbsv().log("Uploading is not possible. App measurement disabled");
        }
        zzbue();
    }

    @WorkerThread
    int zza(FileChannel fileChannel) {
        int i = 0;
        zzwu();
        if (fileChannel == null || !fileChannel.isOpen()) {
            zzbsd().zzbsv().log("Bad chanel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i2 = fileChannel.read(byteBufferAllocate);
                if (i2 != 4) {
                    zzbsd().zzbsx().zzj("Unexpected data length or empty data in channel. Bytes read", Integer.valueOf(i2));
                } else {
                    byteBufferAllocate.flip();
                    i = byteBufferAllocate.getInt();
                }
            } catch (IOException e) {
                zzbsd().zzbsv().zzj("Failed to read from channel", e);
            }
        }
        return i;
    }

    @WorkerThread
    void zza(AppMetadata appMetadata, long j) {
        com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(appMetadata.packageName);
        if (zzaVarZzln != null && zzaVarZzln.zzbps() != null && !zzaVarZzln.zzbps().equals(appMetadata.aic)) {
            zzbsd().zzbsx().log("New GMP App Id passed in. Removing cached database data.");
            zzbry().zzls(zzaVarZzln.zzsh());
            zzaVarZzln = null;
        }
        if (zzaVarZzln == null || zzaVarZzln.zzxc() == null || zzaVarZzln.zzxc().equals(appMetadata.aav)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_pv", zzaVarZzln.zzxc());
        zzb(new EventParcel("_au", new EventParams(bundle), "auto", j), appMetadata);
    }

    void zza(zzh zzhVar, AppMetadata appMetadata) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(zzhVar);
        com.google.android.gms.common.internal.zzab.zzy(appMetadata);
        com.google.android.gms.common.internal.zzab.zzhr(zzhVar.zzcjf);
        com.google.android.gms.common.internal.zzab.zzbo(zzhVar.zzcjf.equals(appMetadata.packageName));
        zzuh.zze zzeVar = new zzuh.zze();
        zzeVar.anu = 1;
        zzeVar.anC = "android";
        zzeVar.zzck = appMetadata.packageName;
        zzeVar.aid = appMetadata.aid;
        zzeVar.aav = appMetadata.aav;
        zzeVar.anP = Integer.valueOf((int) appMetadata.aij);
        zzeVar.anG = Long.valueOf(appMetadata.aie);
        zzeVar.aic = appMetadata.aic;
        zzeVar.anL = appMetadata.aif == 0 ? null : Long.valueOf(appMetadata.aif);
        Pair<String, Boolean> pairZzlx = zzbse().zzlx(appMetadata.packageName);
        if (pairZzlx != null && !TextUtils.isEmpty((CharSequence) pairZzlx.first)) {
            zzeVar.anI = (String) pairZzlx.first;
            zzeVar.anJ = (Boolean) pairZzlx.second;
        } else if (!zzbrw().zzdn(this.mContext)) {
            String string = Settings.Secure.getString(this.mContext.getContentResolver(), "android_id");
            if (string == null) {
                zzbsd().zzbsx().log("null secure ID");
                string = "null";
            } else if (string.isEmpty()) {
                zzbsd().zzbsx().log("empty secure ID");
            }
            zzeVar.anS = string;
        }
        zzeVar.anD = zzbrw().zztg();
        zzeVar.zzct = zzbrw().zzbso();
        zzeVar.anF = Integer.valueOf((int) zzbrw().zzbsp());
        zzeVar.anE = zzbrw().zzbsq();
        zzeVar.anH = null;
        zzeVar.anx = null;
        zzeVar.any = null;
        zzeVar.anz = null;
        com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(appMetadata.packageName);
        if (zzaVarZzln == null) {
            zzaVarZzln = new com.google.android.gms.measurement.internal.zza(this, appMetadata.packageName);
            zzaVarZzln.zzky(zzbse().zzbtf());
            zzaVarZzln.zzlb(appMetadata.aik);
            zzaVarZzln.zzkz(appMetadata.aic);
            zzaVarZzln.zzla(zzbse().zzly(appMetadata.packageName));
            zzaVarZzln.zzaz(0L);
            zzaVarZzln.zzau(0L);
            zzaVarZzln.zzav(0L);
            zzaVarZzln.setAppVersion(appMetadata.aav);
            zzaVarZzln.zzaw(appMetadata.aij);
            zzaVarZzln.zzlc(appMetadata.aid);
            zzaVarZzln.zzax(appMetadata.aie);
            zzaVarZzln.zzay(appMetadata.aif);
            zzaVarZzln.setMeasurementEnabled(appMetadata.aih);
            zzbry().zza(zzaVarZzln);
        }
        zzeVar.anK = zzaVarZzln.zzawo();
        zzeVar.aik = zzaVarZzln.zzbpu();
        List<zzak> listZzlm = zzbry().zzlm(appMetadata.packageName);
        zzeVar.anw = new zzuh.zzg[listZzlm.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= listZzlm.size()) {
                try {
                    zzbry().zza(zzhVar, zzbry().zzb(zzeVar));
                    return;
                } catch (IOException e) {
                    zzbsd().zzbsv().zzj("Data loss. Failed to insert raw event metadata", e);
                    return;
                }
            }
            zzuh.zzg zzgVar = new zzuh.zzg();
            zzeVar.anw[i2] = zzgVar;
            zzgVar.name = listZzlm.get(i2).mName;
            zzgVar.anW = Long.valueOf(listZzlm.get(i2).amx);
            zzbrz().zza(zzgVar, listZzlm.get(i2).zzcnn);
            i = i2 + 1;
        }
    }

    @WorkerThread
    boolean zza(int i, FileChannel fileChannel) {
        zzwu();
        if (fileChannel == null || !fileChannel.isOpen()) {
            zzbsd().zzbsv().log("Bad chanel to read from");
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.flip();
        try {
            fileChannel.truncate(0L);
            fileChannel.write(byteBufferAllocate);
            fileChannel.force(true);
            if (fileChannel.size() == 4) {
                return true;
            }
            zzbsd().zzbsv().zzj("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            return true;
        } catch (IOException e) {
            zzbsd().zzbsv().zzj("Failed to write to channel", e);
            return false;
        }
    }

    @WorkerThread
    public byte[] zza(@NonNull EventParcel eventParcel, @Size(min = 1) String str) {
        long j;
        zzzg();
        zzwu();
        zzbua();
        com.google.android.gms.common.internal.zzab.zzy(eventParcel);
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzuh.zzd zzdVar = new zzuh.zzd();
        zzbry().beginTransaction();
        try {
            com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(str);
            if (zzaVarZzln == null) {
                zzbsd().zzbtb().zzj("Log and bundle not available. package_name", str);
                byte[] bArr = new byte[0];
                zzbry().endTransaction();
                return bArr;
            }
            if (!zzaVarZzln.zzbqb()) {
                zzbsd().zzbtb().zzj("Log and bundle disabled. package_name", str);
                byte[] bArr2 = new byte[0];
                zzbry().endTransaction();
                return bArr2;
            }
            zzuh.zze zzeVar = new zzuh.zze();
            zzdVar.ans = new zzuh.zze[]{zzeVar};
            zzeVar.anu = 1;
            zzeVar.anC = "android";
            zzeVar.zzck = zzaVarZzln.zzsh();
            zzeVar.aid = zzaVarZzln.zzbpy();
            zzeVar.aav = zzaVarZzln.zzxc();
            zzeVar.anP = Integer.valueOf((int) zzaVarZzln.zzbpx());
            zzeVar.anG = Long.valueOf(zzaVarZzln.zzbpz());
            zzeVar.aic = zzaVarZzln.zzbps();
            zzeVar.anL = Long.valueOf(zzaVarZzln.zzbqa());
            Pair<String, Boolean> pairZzlx = zzbse().zzlx(zzaVarZzln.zzsh());
            if (pairZzlx != null && !TextUtils.isEmpty((CharSequence) pairZzlx.first)) {
                zzeVar.anI = (String) pairZzlx.first;
                zzeVar.anJ = (Boolean) pairZzlx.second;
            }
            zzeVar.anD = zzbrw().zztg();
            zzeVar.zzct = zzbrw().zzbso();
            zzeVar.anF = Integer.valueOf((int) zzbrw().zzbsp());
            zzeVar.anE = zzbrw().zzbsq();
            zzeVar.anK = zzaVarZzln.zzawo();
            zzeVar.aik = zzaVarZzln.zzbpu();
            List<zzak> listZzlm = zzbry().zzlm(zzaVarZzln.zzsh());
            zzeVar.anw = new zzuh.zzg[listZzlm.size()];
            for (int i = 0; i < listZzlm.size(); i++) {
                zzuh.zzg zzgVar = new zzuh.zzg();
                zzeVar.anw[i] = zzgVar;
                zzgVar.name = listZzlm.get(i).mName;
                zzgVar.anW = Long.valueOf(listZzlm.get(i).amx);
                zzbrz().zza(zzgVar, listZzlm.get(i).zzcnn);
            }
            Bundle bundleZzbss = eventParcel.aiI.zzbss();
            if ("_iap".equals(eventParcel.name)) {
                bundleZzbss.putLong("_c", 1L);
            }
            bundleZzbss.putString("_o", eventParcel.aiJ);
            zzi zziVarZzaq = zzbry().zzaq(str, eventParcel.name);
            if (zziVarZzaq == null) {
                zzbry().zza(new zzi(str, eventParcel.name, 1L, 0L, eventParcel.aiK));
                j = 0;
            } else {
                j = zziVarZzaq.aiE;
                zzbry().zza(zziVarZzaq.zzbj(eventParcel.aiK).zzbsr());
            }
            zzh zzhVar = new zzh(this, eventParcel.aiJ, str, eventParcel.name, eventParcel.aiK, j, bundleZzbss);
            zzuh.zzb zzbVar = new zzuh.zzb();
            zzeVar.anv = new zzuh.zzb[]{zzbVar};
            zzbVar.ano = Long.valueOf(zzhVar.f947pJ);
            zzbVar.name = zzhVar.mName;
            zzbVar.anp = Long.valueOf(zzhVar.aiA);
            zzbVar.ann = new zzuh.zzc[zzhVar.aiB.size()];
            int i2 = 0;
            for (String str2 : zzhVar.aiB) {
                zzuh.zzc zzcVar = new zzuh.zzc();
                zzbVar.ann[i2] = zzcVar;
                zzcVar.name = str2;
                zzbrz().zza(zzcVar, zzhVar.aiB.get(str2));
                i2++;
            }
            zzeVar.anO = zza(zzaVarZzln.zzsh(), zzeVar.anw, zzeVar.anv);
            zzeVar.any = zzbVar.ano;
            zzeVar.anz = zzbVar.ano;
            long jZzbpw = zzaVarZzln.zzbpw();
            zzeVar.anB = jZzbpw != 0 ? Long.valueOf(jZzbpw) : null;
            long jZzbpv = zzaVarZzln.zzbpv();
            if (jZzbpv != 0) {
                jZzbpw = jZzbpv;
            }
            zzeVar.anA = jZzbpw != 0 ? Long.valueOf(jZzbpw) : null;
            zzaVarZzln.zzbqf();
            zzeVar.anM = Integer.valueOf((int) zzaVarZzln.zzbqc());
            zzeVar.anH = Long.valueOf(zzbsf().zzbpz());
            zzeVar.anx = Long.valueOf(zzyw().currentTimeMillis());
            zzeVar.anN = Boolean.TRUE;
            zzaVarZzln.zzau(zzeVar.any.longValue());
            zzaVarZzln.zzav(zzeVar.anz.longValue());
            zzbry().zza(zzaVarZzln);
            zzbry().setTransactionSuccessful();
            zzbry().endTransaction();
            try {
                byte[] bArr3 = new byte[zzdVar.m174aM()];
                zzapo zzapoVarZzbe = zzapo.zzbe(bArr3);
                zzdVar.zza(zzapoVarZzbe);
                zzapoVarZzbe.m161az();
                return zzbrz().zzj(bArr3);
            } catch (IOException e) {
                zzbsd().zzbsv().zzj("Data loss. Failed to bundle and serialize", e);
                return null;
            }
        } catch (Throwable th) {
            zzbry().endTransaction();
            throw th;
        }
    }

    public void zzas(boolean z) {
        zzbue();
    }

    @WorkerThread
    void zzb(AppMetadata appMetadata, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("_c", 1L);
        zzb(new EventParcel("_f", new EventParams(bundle), "auto", j), appMetadata);
    }

    @WorkerThread
    void zzb(EventParcel eventParcel, AppMetadata appMetadata) {
        long jRound;
        zzak zzakVar;
        zzi zziVarZzbj;
        long jNanoTime = System.nanoTime();
        zzwu();
        zzzg();
        String str = appMetadata.packageName;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        if (TextUtils.isEmpty(appMetadata.aic)) {
            return;
        }
        if (!appMetadata.aih) {
            zze(appMetadata);
            return;
        }
        if (zzbsa().zzax(str, eventParcel.name)) {
            zzbsd().zzbsx().zzj("Dropping blacklisted event", eventParcel.name);
            zzbrz().zze(11, "_ev", eventParcel.name);
            return;
        }
        if (zzbsd().zzaz(2)) {
            zzbsd().zzbtc().zzj("Logging event", eventParcel);
        }
        zzbry().beginTransaction();
        try {
            Bundle bundleZzbss = eventParcel.aiI.zzbss();
            zze(appMetadata);
            if ("_iap".equals(eventParcel.name) || FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(eventParcel.name)) {
                String string = bundleZzbss.getString(FirebaseAnalytics.Param.CURRENCY);
                if (FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(eventParcel.name)) {
                    double d = bundleZzbss.getDouble(FirebaseAnalytics.Param.VALUE) * 1000000.0d;
                    if (d == 0.0d) {
                        d = bundleZzbss.getLong(FirebaseAnalytics.Param.VALUE) * 1000000.0d;
                    }
                    if (d > 9.223372036854776E18d || d < -9.223372036854776E18d) {
                        zzbsd().zzbsx().zzj("Data lost. Currency value is too big", Double.valueOf(d));
                        zzbry().setTransactionSuccessful();
                        zzbry().endTransaction();
                        return;
                    }
                    jRound = Math.round(d);
                } else {
                    jRound = bundleZzbss.getLong(FirebaseAnalytics.Param.VALUE);
                }
                if (!TextUtils.isEmpty(string)) {
                    String upperCase = string.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        String strValueOf = String.valueOf("_ltv_");
                        String strValueOf2 = String.valueOf(upperCase);
                        String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                        zzak zzakVarZzas = zzbry().zzas(str, strConcat);
                        if (zzakVarZzas == null || !(zzakVarZzas.zzcnn instanceof Long)) {
                            zzbry().zzy(str, zzbsf().zzlh(str) - 1);
                            zzakVar = new zzak(str, strConcat, zzyw().currentTimeMillis(), Long.valueOf(jRound));
                        } else {
                            zzakVar = new zzak(str, strConcat, zzyw().currentTimeMillis(), Long.valueOf(jRound + ((Long) zzakVarZzas.zzcnn).longValue()));
                        }
                        if (!zzbry().zza(zzakVar)) {
                            zzbsd().zzbsv().zze("Too many unique user properties are set. Ignoring user property.", zzakVar.mName, zzakVar.zzcnn);
                            zzbrz().zze(9, null, null);
                        }
                    }
                }
            }
            boolean zZzmj = zzal.zzmj(eventParcel.name);
            zzal.zzam(bundleZzbss);
            boolean zEquals = "_err".equals(eventParcel.name);
            zze.zza zzaVarZza = zzbry().zza(zzbtz(), str, zZzmj, false, zEquals);
            long jZzbqv = zzaVarZza.aiq - zzbsf().zzbqv();
            if (jZzbqv > 0) {
                if (jZzbqv % 1000 == 1) {
                    zzbsd().zzbsv().zzj("Data loss. Too many events logged. count", Long.valueOf(zzaVarZza.aiq));
                }
                zzbrz().zze(16, "_ev", eventParcel.name);
                zzbry().setTransactionSuccessful();
                zzbry().endTransaction();
                return;
            }
            if (zZzmj) {
                long jZzbqw = zzaVarZza.aip - zzbsf().zzbqw();
                if (jZzbqw > 0) {
                    if (jZzbqw % 1000 == 1) {
                        zzbsd().zzbsv().zzj("Data loss. Too many public events logged. count", Long.valueOf(zzaVarZza.aip));
                    }
                    zzbrz().zze(16, "_ev", eventParcel.name);
                    zzbry().setTransactionSuccessful();
                    zzbry().endTransaction();
                    return;
                }
            }
            if (zEquals) {
                long jZzbqx = zzaVarZza.ais - zzbsf().zzbqx();
                if (jZzbqx > 0) {
                    if (jZzbqx == 1) {
                        zzbsd().zzbsv().zzj("Too many error events logged. count", Long.valueOf(zzaVarZza.ais));
                    }
                    zzbry().setTransactionSuccessful();
                    zzbry().endTransaction();
                    return;
                }
            }
            zzbrz().zza(bundleZzbss, "_o", eventParcel.aiJ);
            long jZzlo = zzbry().zzlo(str);
            if (jZzlo > 0) {
                zzbsd().zzbsx().zzj("Data lost. Too many events stored on disk, deleted", Long.valueOf(jZzlo));
            }
            zzh zzhVar = new zzh(this, eventParcel.aiJ, str, eventParcel.name, eventParcel.aiK, 0L, bundleZzbss);
            zzi zziVarZzaq = zzbry().zzaq(str, zzhVar.mName);
            if (zziVarZzaq != null) {
                zzhVar = zzhVar.zza(this, zziVarZzaq.aiE);
                zziVarZzbj = zziVarZzaq.zzbj(zzhVar.f947pJ);
            } else {
                if (zzbry().zzlu(str) >= zzbsf().zzbqu()) {
                    zzbsd().zzbsv().zze("Too many event names used, ignoring event. name, supported count", zzhVar.mName, Integer.valueOf(zzbsf().zzbqu()));
                    zzbrz().zze(8, null, null);
                    zzbry().endTransaction();
                    return;
                }
                zziVarZzbj = new zzi(str, zzhVar.mName, 0L, 0L, zzhVar.f947pJ);
            }
            zzbry().zza(zziVarZzbj);
            zza(zzhVar, appMetadata);
            zzbry().setTransactionSuccessful();
            if (zzbsd().zzaz(2)) {
                zzbsd().zzbtc().zzj("Event recorded", zzhVar);
            }
            zzbry().endTransaction();
            zzbue();
            zzbsd().zzbtc().zzj("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
        } catch (Throwable th) {
            zzbry().endTransaction();
            throw th;
        }
    }

    @WorkerThread
    void zzb(EventParcel eventParcel, String str) {
        com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(str);
        if (zzaVarZzln == null || TextUtils.isEmpty(zzaVarZzln.zzxc())) {
            zzbsd().zzbtb().zzj("No app data available; dropping event", str);
            return;
        }
        try {
            String str2 = getContext().getPackageManager().getPackageInfo(str, 0).versionName;
            if (zzaVarZzln.zzxc() != null && !zzaVarZzln.zzxc().equals(str2)) {
                zzbsd().zzbsx().zzj("App version does not match; dropping event", str);
                return;
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (!"_ui".equals(eventParcel.name)) {
                zzbsd().zzbsx().zzj("Could not find package", str);
            }
        }
        zzb(eventParcel, new AppMetadata(str, zzaVarZzln.zzbps(), zzaVarZzln.zzxc(), zzaVarZzln.zzbpx(), zzaVarZzln.zzbpy(), zzaVarZzln.zzbpz(), zzaVarZzln.zzbqa(), null, zzaVarZzln.zzbqb(), false, zzaVarZzln.zzbpu()));
    }

    @WorkerThread
    void zzb(UserAttributeParcel userAttributeParcel, AppMetadata appMetadata) {
        zzwu();
        zzzg();
        if (TextUtils.isEmpty(appMetadata.aic)) {
            return;
        }
        if (!appMetadata.aih) {
            zze(appMetadata);
            return;
        }
        int iZzmn = zzbrz().zzmn(userAttributeParcel.name);
        if (iZzmn != 0) {
            zzbrz().zze(iZzmn, "_ev", zzbrz().zza(userAttributeParcel.name, zzbsf().zzbqo(), true));
            return;
        }
        int iZzm = zzbrz().zzm(userAttributeParcel.name, userAttributeParcel.getValue());
        if (iZzm != 0) {
            zzbrz().zze(iZzm, "_ev", zzbrz().zza(userAttributeParcel.name, zzbsf().zzbqo(), true));
            return;
        }
        Object objZzn = zzbrz().zzn(userAttributeParcel.name, userAttributeParcel.getValue());
        if (objZzn != null) {
            zzak zzakVar = new zzak(appMetadata.packageName, userAttributeParcel.name, userAttributeParcel.amt, objZzn);
            zzbsd().zzbtb().zze("Setting user property", zzakVar.mName, objZzn);
            zzbry().beginTransaction();
            try {
                zze(appMetadata);
                boolean zZza = zzbry().zza(zzakVar);
                zzbry().setTransactionSuccessful();
                if (zZza) {
                    zzbsd().zzbtb().zze("User property set", zzakVar.mName, zzakVar.zzcnn);
                } else {
                    zzbsd().zzbsv().zze("Too many unique user properties are set. Ignoring user property.", zzakVar.mName, zzakVar.zzcnn);
                    zzbrz().zze(9, null, null);
                }
            } finally {
                zzbry().endTransaction();
            }
        }
    }

    void zzb(zzaa zzaaVar) {
        this.aln++;
    }

    @WorkerThread
    void zzb(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        if (bArr == null) {
            bArr = new byte[0];
        }
        zzbry().beginTransaction();
        try {
            com.google.android.gms.measurement.internal.zza zzaVarZzln = zzbry().zzln(str);
            boolean z = (i == 200 || i == 204 || i == 304) && th == null;
            if (zzaVarZzln == null) {
                zzbsd().zzbsx().zzj("App does not exist in onConfigFetched", str);
            } else if (z || i == 404) {
                List<String> list = map != null ? map.get("Last-Modified") : null;
                String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                if (i == 404 || i == 304) {
                    if (zzbsa().zzmb(str) == null && !zzbsa().zzb(str, null, null)) {
                        return;
                    }
                } else if (!zzbsa().zzb(str, bArr, str2)) {
                    return;
                }
                zzaVarZzln.zzba(zzyw().currentTimeMillis());
                zzbry().zza(zzaVarZzln);
                if (i == 404) {
                    zzbsd().zzbsx().log("Config not found. Using empty config");
                } else {
                    zzbsd().zzbtc().zze("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                }
                if (zzbts().zzadj() && zzbud()) {
                    zzbuc();
                } else {
                    zzbue();
                }
            } else {
                zzaVarZzln.zzbb(zzyw().currentTimeMillis());
                zzbry().zza(zzaVarZzln);
                zzbsd().zzbtc().zze("Fetching config failed. code, error", Integer.valueOf(i), th);
                zzbsa().zzmd(str);
                zzbse().ajZ.set(zzyw().currentTimeMillis());
                if (i == 503 || i == 429) {
                    zzbse().aka.set(zzyw().currentTimeMillis());
                }
                zzbue();
            }
            zzbry().setTransactionSuccessful();
        } finally {
            zzbry().endTransaction();
        }
    }

    boolean zzbl(long j) {
        return zzi(null, j);
    }

    public zzc zzbrt() {
        zza((zzaa) this.alg);
        return this.alg;
    }

    public zzac zzbru() {
        zza((zzaa) this.alc);
        return this.alc;
    }

    public zzn zzbrv() {
        zza((zzaa) this.ald);
        return this.ald;
    }

    public zzg zzbrw() {
        zza((zzaa) this.alb);
        return this.alb;
    }

    public zzad zzbrx() {
        zza((zzaa) this.ala);
        return this.ala;
    }

    public zze zzbry() {
        zza((zzaa) this.akY);
        return this.akY;
    }

    public zzal zzbrz() {
        zza(this.akX);
        return this.akX;
    }

    public zzv zzbsa() {
        zza((zzaa) this.akV);
        return this.akV;
    }

    public zzaf zzbsb() {
        zza((zzaa) this.akU);
        return this.akU;
    }

    public zzw zzbsc() {
        zza((zzaa) this.akT);
        return this.akT;
    }

    public zzp zzbsd() {
        zza((zzaa) this.akS);
        return this.akS;
    }

    public zzt zzbse() {
        zza((zzz) this.akR);
        return this.akR;
    }

    public zzd zzbsf() {
        return this.akQ;
    }

    @WorkerThread
    protected boolean zzbto() {
        zzzg();
        zzwu();
        if (this.alj == null) {
            this.alj = Boolean.valueOf(zzbrz().zzeo("android.permission.INTERNET") && zzbrz().zzeo("android.permission.ACCESS_NETWORK_STATE") && zzu.zzav(getContext()) && zzae.zzaw(getContext()));
            if (this.alj.booleanValue() && !zzbsf().zzabc()) {
                this.alj = Boolean.valueOf(zzbrz().zzmq(zzbrv().zzbps()));
            }
        }
        return this.alj.booleanValue();
    }

    public zzp zzbtp() {
        if (this.akS == null || !this.akS.isInitialized()) {
            return null;
        }
        return this.akS;
    }

    zzw zzbtq() {
        return this.akT;
    }

    public AppMeasurement zzbtr() {
        return this.akW;
    }

    public zzq zzbts() {
        zza((zzaa) this.akZ);
        return this.akZ;
    }

    public zzr zzbtt() {
        if (this.ale == null) {
            throw new IllegalStateException("Network broadcast receiver not created");
        }
        return this.ale;
    }

    public zzai zzbtu() {
        zza((zzaa) this.alf);
        return this.alf;
    }

    FileChannel zzbtv() {
        return this.all;
    }

    @WorkerThread
    void zzbtw() {
        zzwu();
        zzzg();
        if (zzbui() && zzbtx()) {
            zzu(zza(zzbtv()), zzbrv().zzbst());
        }
    }

    @WorkerThread
    boolean zzbtx() {
        zzwu();
        try {
            this.all = new RandomAccessFile(new File(getContext().getFilesDir(), this.akY.zzaab()), "rw").getChannel();
            this.alk = this.all.tryLock();
            if (this.alk != null) {
                zzbsd().zzbtc().log("Storage concurrent access okay");
                return true;
            }
            zzbsd().zzbsv().log("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            zzbsd().zzbsv().zzj("Failed to acquire storage lock", e);
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Failed to access storage lock file", e2);
        }
    }

    protected boolean zzbty() {
        return false;
    }

    long zzbtz() {
        return ((((zzyw().currentTimeMillis() + zzbse().zzbtg()) / 1000) / 60) / 60) / 24;
    }

    void zzbua() {
        if (!zzbsf().zzabc()) {
            throw new IllegalStateException("Unexpected call on client side");
        }
    }

    @WorkerThread
    public void zzbuc() {
        com.google.android.gms.measurement.internal.zza zzaVarZzln;
        String str;
        List<Pair<zzuh.zze, Long>> listSubList;
        ArrayMap arrayMap = null;
        zzwu();
        zzzg();
        if (!zzbsf().zzabc()) {
            Boolean boolZzbtj = zzbse().zzbtj();
            if (boolZzbtj == null) {
                zzbsd().zzbsx().log("Upload data called on the client side before use of service was decided");
                return;
            } else if (boolZzbtj.booleanValue()) {
                zzbsd().zzbsv().log("Upload called in the client side when service should be used");
                return;
            }
        }
        if (zzbub()) {
            zzbsd().zzbsx().log("Uploading requested multiple times");
            return;
        }
        if (!zzbts().zzadj()) {
            zzbsd().zzbsx().log("Network not connected, ignoring upload request");
            zzbue();
            return;
        }
        long jCurrentTimeMillis = zzyw().currentTimeMillis();
        zzbl(jCurrentTimeMillis - zzbsf().zzbrl());
        long j = zzbse().ajY.get();
        if (j != 0) {
            zzbsd().zzbtb().zzj("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - j)));
        }
        String strZzbsg = zzbry().zzbsg();
        if (TextUtils.isEmpty(strZzbsg)) {
            String strZzbi = zzbry().zzbi(jCurrentTimeMillis - zzbsf().zzbrl());
            if (TextUtils.isEmpty(strZzbi) || (zzaVarZzln = zzbry().zzln(strZzbi)) == null) {
                return;
            }
            String strZzap = zzbsf().zzap(zzaVarZzln.zzbps(), zzaVarZzln.zzawo());
            try {
                URL url = new URL(strZzap);
                zzbsd().zzbtc().zzj("Fetching remote configuration", zzaVarZzln.zzsh());
                zzug.zzb zzbVarZzmb = zzbsa().zzmb(zzaVarZzln.zzsh());
                String strZzmc = zzbsa().zzmc(zzaVarZzln.zzsh());
                if (zzbVarZzmb != null && !TextUtils.isEmpty(strZzmc)) {
                    arrayMap = new ArrayMap();
                    arrayMap.put("If-Modified-Since", strZzmc);
                }
                zzbts().zza(strZzbi, url, arrayMap, new zzq.zza() { // from class: com.google.android.gms.measurement.internal.zzx.3
                    @Override // com.google.android.gms.measurement.internal.zzq.zza
                    public void zza(String str2, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
                        zzx.this.zzb(str2, i, th, bArr, map);
                    }
                });
                return;
            } catch (MalformedURLException e) {
                zzbsd().zzbsv().zzj("Failed to parse config URL. Not fetching", strZzap);
                return;
            }
        }
        List<Pair<zzuh.zze, Long>> listZzn = zzbry().zzn(strZzbsg, zzbsf().zzlj(strZzbsg), zzbsf().zzlk(strZzbsg));
        if (listZzn.isEmpty()) {
            return;
        }
        Iterator<Pair<zzuh.zze, Long>> it = listZzn.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            zzuh.zze zzeVar = (zzuh.zze) it.next().first;
            if (!TextUtils.isEmpty(zzeVar.anI)) {
                str = zzeVar.anI;
                break;
            }
        }
        if (str == null) {
            listSubList = listZzn;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= listZzn.size()) {
                listSubList = listZzn;
                break;
            }
            zzuh.zze zzeVar2 = (zzuh.zze) listZzn.get(i).first;
            if (!TextUtils.isEmpty(zzeVar2.anI) && !zzeVar2.anI.equals(str)) {
                listSubList = listZzn.subList(0, i);
                break;
            }
            i++;
        }
        zzuh.zzd zzdVar = new zzuh.zzd();
        zzdVar.ans = new zzuh.zze[listSubList.size()];
        ArrayList arrayList = new ArrayList(listSubList.size());
        for (int i2 = 0; i2 < zzdVar.ans.length; i2++) {
            zzdVar.ans[i2] = (zzuh.zze) listSubList.get(i2).first;
            arrayList.add((Long) listSubList.get(i2).second);
            zzdVar.ans[i2].anH = Long.valueOf(zzbsf().zzbpz());
            zzdVar.ans[i2].anx = Long.valueOf(jCurrentTimeMillis);
            zzdVar.ans[i2].anN = Boolean.valueOf(zzbsf().zzabc());
        }
        String strZzb = zzbsd().zzaz(2) ? zzal.zzb(zzdVar) : null;
        byte[] bArrZza = zzbrz().zza(zzdVar);
        String strZzbrk = zzbsf().zzbrk();
        try {
            URL url2 = new URL(strZzbrk);
            zzad(arrayList);
            zzbse().ajZ.set(jCurrentTimeMillis);
            zzbsd().zzbtc().zzd("Uploading data. app, uncompressed size, data", zzdVar.ans.length > 0 ? zzdVar.ans[0].zzck : "?", Integer.valueOf(bArrZza.length), strZzb);
            zzbts().zza(strZzbsg, url2, bArrZza, null, new zzq.zza() { // from class: com.google.android.gms.measurement.internal.zzx.2
                @Override // com.google.android.gms.measurement.internal.zzq.zza
                public void zza(String str2, int i3, Throwable th, byte[] bArr, Map<String, List<String>> map) {
                    zzx.this.zza(i3, th, bArr);
                }
            });
        } catch (MalformedURLException e2) {
            zzbsd().zzbsv().zzj("Failed to parse upload URL. Not uploading", strZzbrk);
        }
    }

    void zzbug() {
        this.alo++;
    }

    @WorkerThread
    void zzbuh() {
        zzwu();
        zzzg();
        if (!this.ali) {
            zzbsd().zzbta().log("This instance being marked as an uploader");
            zzbtw();
        }
        this.ali = true;
    }

    @WorkerThread
    boolean zzbui() {
        zzwu();
        zzzg();
        return this.ali || zzbty();
    }

    void zzc(AppMetadata appMetadata) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzhr(appMetadata.packageName);
        zze(appMetadata);
    }

    @WorkerThread
    void zzc(AppMetadata appMetadata, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("_et", 1L);
        zzb(new EventParcel("_e", new EventParams(bundle), "auto", j), appMetadata);
    }

    @WorkerThread
    void zzc(UserAttributeParcel userAttributeParcel, AppMetadata appMetadata) {
        zzwu();
        zzzg();
        if (TextUtils.isEmpty(appMetadata.aic)) {
            return;
        }
        if (!appMetadata.aih) {
            zze(appMetadata);
            return;
        }
        zzbsd().zzbtb().zzj("Removing user property", userAttributeParcel.name);
        zzbry().beginTransaction();
        try {
            zze(appMetadata);
            zzbry().zzar(appMetadata.packageName, userAttributeParcel.name);
            zzbry().setTransactionSuccessful();
            zzbsd().zzbtb().zzj("User property removed", userAttributeParcel.name);
        } finally {
            zzbry().endTransaction();
        }
    }

    @WorkerThread
    public void zzd(AppMetadata appMetadata) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(appMetadata);
        com.google.android.gms.common.internal.zzab.zzhr(appMetadata.packageName);
        if (TextUtils.isEmpty(appMetadata.aic)) {
            return;
        }
        if (!appMetadata.aih) {
            zze(appMetadata);
            return;
        }
        long jCurrentTimeMillis = zzyw().currentTimeMillis();
        zzbry().beginTransaction();
        try {
            zza(appMetadata, jCurrentTimeMillis);
            zze(appMetadata);
            if (zzbry().zzaq(appMetadata.packageName, "_f") == null) {
                zzb(new UserAttributeParcel("_fot", jCurrentTimeMillis, Long.valueOf((1 + (jCurrentTimeMillis / 3600000)) * 3600000), "auto"), appMetadata);
                zzb(appMetadata, jCurrentTimeMillis);
                zzc(appMetadata, jCurrentTimeMillis);
            } else if (appMetadata.aii) {
                zzd(appMetadata, jCurrentTimeMillis);
            }
            zzbry().setTransactionSuccessful();
        } finally {
            zzbry().endTransaction();
        }
    }

    @WorkerThread
    void zzd(AppMetadata appMetadata, long j) {
        zzb(new EventParcel("_cd", new EventParams(new Bundle()), "auto", j), appMetadata);
    }

    @WorkerThread
    boolean zzu(int i, int i2) {
        zzwu();
        if (i > i2) {
            zzbsd().zzbsv().zze("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(i2));
            return false;
        }
        if (i < i2) {
            if (!zza(i2, zzbtv())) {
                zzbsd().zzbsv().zze("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(i2));
                return false;
            }
            zzbsd().zzbtc().zze("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(i2));
        }
        return true;
    }

    @WorkerThread
    public void zzwu() {
        zzbsc().zzwu();
    }

    void zzyv() {
        if (zzbsf().zzabc()) {
            throw new IllegalStateException("Unexpected call on package side");
        }
    }

    public com.google.android.gms.common.util.zze zzyw() {
        return this.zzaoc;
    }

    void zzzg() {
        if (!this.zzcwq) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
    }
}
