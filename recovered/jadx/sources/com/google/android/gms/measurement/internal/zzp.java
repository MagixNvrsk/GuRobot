package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.measurement.AppMeasurement;

/* JADX INFO: loaded from: classes.dex */
public class zzp extends zzaa {
    private final long ahR;
    private final char ajp;
    private final zza ajq;
    private final zza ajr;
    private final zza ajs;
    private final zza ajt;
    private final zza aju;
    private final zza ajv;
    private final zza ajw;
    private final zza ajx;
    private final zza ajy;

    /* JADX INFO: renamed from: zc */
    private final String f950zc;

    public class zza {
        private final boolean ajB;
        private final boolean ajC;
        private final int mPriority;

        zza(int i, boolean z, boolean z2) {
            this.mPriority = i;
            this.ajB = z;
            this.ajC = z2;
        }

        public void log(String str) {
            zzp.this.zza(this.mPriority, this.ajB, this.ajC, str, null, null, null);
        }

        public void zzd(String str, Object obj, Object obj2, Object obj3) {
            zzp.this.zza(this.mPriority, this.ajB, this.ajC, str, obj, obj2, obj3);
        }

        public void zze(String str, Object obj, Object obj2) {
            zzp.this.zza(this.mPriority, this.ajB, this.ajC, str, obj, obj2, null);
        }

        public void zzj(String str, Object obj) {
            zzp.this.zza(this.mPriority, this.ajB, this.ajC, str, obj, null, null);
        }
    }

    zzp(zzx zzxVar) {
        super(zzxVar);
        this.f950zc = zzbsf().zzbql();
        this.ahR = zzbsf().zzbpz();
        if (zzbsf().zzabd()) {
            this.ajp = zzbsf().zzabc() ? 'P' : 'C';
        } else {
            this.ajp = zzbsf().zzabc() ? 'p' : 'c';
        }
        this.ajq = new zza(6, false, false);
        this.ajr = new zza(6, true, false);
        this.ajs = new zza(6, false, true);
        this.ajt = new zza(5, false, false);
        this.aju = new zza(5, true, false);
        this.ajv = new zza(5, false, true);
        this.ajw = new zza(4, false, false);
        this.ajx = new zza(3, false, false);
        this.ajy = new zza(2, false, false);
    }

    static String zza(boolean z, String str, Object obj, Object obj2, Object obj3) {
        if (str == null) {
            str = "";
        }
        String strZzc = zzc(z, obj);
        String strZzc2 = zzc(z, obj2);
        String strZzc3 = zzc(z, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(strZzc)) {
            sb.append(str2);
            sb.append(strZzc);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(strZzc2)) {
            sb.append(str2);
            sb.append(strZzc2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(strZzc3)) {
            sb.append(str2);
            sb.append(strZzc3);
        }
        return sb.toString();
    }

    static String zzc(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        Object objValueOf = obj instanceof Integer ? Long.valueOf(((Integer) obj).intValue()) : obj;
        if (objValueOf instanceof Long) {
            if (z && Math.abs(((Long) objValueOf).longValue()) >= 100) {
                String str = String.valueOf(objValueOf).charAt(0) == '-' ? "-" : "";
                String strValueOf = String.valueOf(Math.abs(((Long) objValueOf).longValue()));
                return new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(str).length()).append(str).append(Math.round(Math.pow(10.0d, strValueOf.length() - 1))).append("...").append(str).append(Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d)).toString();
            }
            return String.valueOf(objValueOf);
        }
        if (objValueOf instanceof Boolean) {
            return String.valueOf(objValueOf);
        }
        if (!(objValueOf instanceof Throwable)) {
            return z ? "-" : String.valueOf(objValueOf);
        }
        Throwable th = (Throwable) objValueOf;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strZzlw = zzlw(AppMeasurement.class.getCanonicalName());
        String strZzlw2 = zzlw(zzx.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                String strZzlw3 = zzlw(className);
                if (strZzlw3.equals(strZzlw) || strZzlw3.equals(strZzlw2)) {
                    sb.append(": ");
                    sb.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb.toString();
    }

    private static String zzlw(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : str;
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    protected void zza(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && zzaz(i)) {
            zzo(i, zza(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        zzb(i, str, obj, obj2, obj3);
    }

    protected boolean zzaz(int i) {
        return Log.isLoggable(this.f950zc, i);
    }

    public void zzb(int i, String str, Object obj, Object obj2, Object obj3) {
        com.google.android.gms.common.internal.zzab.zzy(str);
        zzw zzwVarZzbtq = this.ahD.zzbtq();
        if (zzwVarZzbtq == null) {
            zzo(6, "Scheduler not set. Not logging error/warn.");
            return;
        }
        if (!zzwVarZzbtq.isInitialized()) {
            zzo(6, "Scheduler not initialized. Not logging error/warn.");
            return;
        }
        if (zzwVarZzbtq.zzbul()) {
            zzo(6, "Scheduler shutdown. Not logging error/warn.");
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i >= "01VDIWEA?".length()) {
            i = "01VDIWEA?".length() - 1;
        }
        String strValueOf = String.valueOf("1");
        char cCharAt = "01VDIWEA?".charAt(i);
        char c = this.ajp;
        long j = this.ahR;
        String strValueOf2 = String.valueOf(zza(true, str, obj, obj2, obj3));
        final String string = new StringBuilder(String.valueOf(strValueOf).length() + 23 + String.valueOf(strValueOf2).length()).append(strValueOf).append(cCharAt).append(c).append(j).append(":").append(strValueOf2).toString();
        if (string.length() > 1024) {
            string = str.substring(0, 1024);
        }
        zzwVarZzbtq.zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzp.1
            @Override // java.lang.Runnable
            public void run() {
                zzt zztVarZzbse = zzp.this.ahD.zzbse();
                if (!zztVarZzbse.isInitialized() || zztVarZzbse.zzbul()) {
                    zzp.this.zzo(6, "Persisted config not initialized . Not logging error/warn.");
                } else {
                    zztVarZzbse.ajX.zzev(string);
                }
            }
        });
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

    public zza zzbsv() {
        return this.ajq;
    }

    public zza zzbsw() {
        return this.ajr;
    }

    public zza zzbsx() {
        return this.ajt;
    }

    public zza zzbsy() {
        return this.aju;
    }

    public zza zzbsz() {
        return this.ajv;
    }

    public zza zzbta() {
        return this.ajw;
    }

    public zza zzbtb() {
        return this.ajx;
    }

    public zza zzbtc() {
        return this.ajy;
    }

    public String zzbtd() {
        Pair<String, Long> pairZzadv = zzbse().ajX.zzadv();
        if (pairZzadv == null || pairZzadv == zzt.ajW) {
            return null;
        }
        String strValueOf = String.valueOf(String.valueOf(pairZzadv.second));
        String str = (String) pairZzadv.first;
        return new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length()).append(strValueOf).append(":").append(str).toString();
    }

    protected void zzo(int i, String str) {
        Log.println(i, this.f950zc, str);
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
