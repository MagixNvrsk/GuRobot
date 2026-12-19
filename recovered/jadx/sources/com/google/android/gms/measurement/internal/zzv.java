package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.internal.zzapn;
import com.google.android.gms.internal.zzapo;
import com.google.android.gms.internal.zzug;
import com.google.android.gms.measurement.AppMeasurement;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzv extends zzaa {
    private final Map<String, Map<String, String>> aku;
    private final Map<String, Map<String, Boolean>> akv;
    private final Map<String, Map<String, Boolean>> akw;
    private final Map<String, zzug.zzb> akx;
    private final Map<String, String> aky;

    zzv(zzx zzxVar) {
        super(zzxVar);
        this.aku = new ArrayMap();
        this.akv = new ArrayMap();
        this.akw = new ArrayMap();
        this.akx = new ArrayMap();
        this.aky = new ArrayMap();
    }

    private Map<String, String> zza(zzug.zzb zzbVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzbVar != null && zzbVar.ane != null) {
            for (zzug.zzc zzcVar : zzbVar.ane) {
                if (zzcVar != null) {
                    arrayMap.put(zzcVar.zzcb, zzcVar.value);
                }
            }
        }
        return arrayMap;
    }

    private void zza(String str, zzug.zzb zzbVar) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        if (zzbVar != null && zzbVar.anf != null) {
            for (zzug.zza zzaVar : zzbVar.anf) {
                if (zzaVar != null) {
                    String str2 = AppMeasurement.zza.ahE.get(zzaVar.name);
                    if (str2 != null) {
                        zzaVar.name = str2;
                    }
                    arrayMap.put(zzaVar.name, zzaVar.ana);
                    arrayMap2.put(zzaVar.name, zzaVar.anb);
                }
            }
        }
        this.akv.put(str, arrayMap);
        this.akw.put(str, arrayMap2);
    }

    @WorkerThread
    private zzug.zzb zze(String str, byte[] bArr) {
        if (bArr == null) {
            return new zzug.zzb();
        }
        zzapn zzapnVarZzbd = zzapn.zzbd(bArr);
        zzug.zzb zzbVar = new zzug.zzb();
        try {
            zzbsd().zzbtc().zze("Parsed config. version, gmp_app_id", zzbVar.anc, zzbVar.aic);
            return zzbVar;
        } catch (IOException e) {
            zzbsd().zzbsx().zze("Unable to merge remote config", str, e);
            return null;
        }
    }

    @WorkerThread
    private void zzma(String str) throws Throwable {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        if (this.akx.containsKey(str)) {
            return;
        }
        byte[] bArrZzlp = zzbry().zzlp(str);
        if (bArrZzlp == null) {
            this.aku.put(str, null);
            this.akv.put(str, null);
            this.akw.put(str, null);
            this.akx.put(str, null);
            this.aky.put(str, null);
            return;
        }
        zzug.zzb zzbVarZze = zze(str, bArrZzlp);
        this.aku.put(str, zza(zzbVarZze));
        zza(str, zzbVarZze);
        this.akx.put(str, zzbVarZze);
        this.aky.put(str, null);
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @WorkerThread
    String zzaw(String str, String str2) {
        zzwu();
        zzma(str);
        Map<String, String> map = this.aku.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @WorkerThread
    boolean zzax(String str, String str2) throws Throwable {
        Boolean bool;
        zzwu();
        zzma(str);
        Map<String, Boolean> map = this.akv.get(str);
        if (map != null && (bool = map.get(str2)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @WorkerThread
    boolean zzay(String str, String str2) throws Throwable {
        Boolean bool;
        zzwu();
        zzma(str);
        Map<String, Boolean> map = this.akw.get(str);
        if (map != null && (bool = map.get(str2)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @WorkerThread
    protected boolean zzb(String str, byte[] bArr, String str2) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzug.zzb zzbVarZze = zze(str, bArr);
        if (zzbVarZze == null) {
            return false;
        }
        zza(str, zzbVarZze);
        this.akx.put(str, zzbVarZze);
        this.aky.put(str, str2);
        this.aku.put(str, zza(zzbVarZze));
        zzbrt().zza(str, zzbVarZze.ang);
        try {
            zzbVarZze.ang = null;
            byte[] bArr2 = new byte[zzbVarZze.m174aM()];
            zzbVarZze.zza(zzapo.zzbe(bArr2));
            bArr = bArr2;
        } catch (IOException e) {
            zzbsd().zzbsx().zzj("Unable to serialize reduced-size config.  Storing full config instead.", e);
        }
        zzbry().zzd(str, bArr);
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzbrs() {
        super.zzbrs();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzc zzbrt() {
        return super.zzbrt();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzac zzbru() {
        return super.zzbru();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzn zzbrv() {
        return super.zzbrv();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzg zzbrw() {
        return super.zzbrw();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzad zzbrx() {
        return super.zzbrx();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zze zzbry() {
        return super.zzbry();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzal zzbrz() {
        return super.zzbrz();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzv zzbsa() {
        return super.zzbsa();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzaf zzbsb() {
        return super.zzbsb();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzw zzbsc() {
        return super.zzbsc();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzp zzbsd() {
        return super.zzbsd();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzt zzbse() {
        return super.zzbse();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzd zzbsf() {
        return super.zzbsf();
    }

    @WorkerThread
    protected zzug.zzb zzmb(String str) throws Throwable {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzma(str);
        return this.akx.get(str);
    }

    @WorkerThread
    protected String zzmc(String str) {
        zzwu();
        return this.aky.get(str);
    }

    @WorkerThread
    protected void zzmd(String str) {
        zzwu();
        this.aky.put(str, null);
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzwu() {
        super.zzwu();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    protected void zzwv() {
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzyv() {
        super.zzyv();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ com.google.android.gms.common.util.zze zzyw() {
        return super.zzyw();
    }
}
