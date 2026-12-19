package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.common.time.Clock;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class zzt extends zzaa {
    static final Pair<String, Long> ajW = new Pair<>("", 0L);

    /* JADX INFO: renamed from: ah */
    private SharedPreferences f956ah;
    public final zzc ajX;
    public final zzb ajY;
    public final zzb ajZ;
    public final zzb aka;
    public final zzb akb;
    public final zzb akc;
    private String akd;
    private boolean ake;
    private long akf;
    private SecureRandom akg;
    public final zzb akh;
    public final zzb aki;
    public final zza akj;
    public final zzb akk;
    public final zzb akl;
    public boolean akm;

    public final class zza {
        private final boolean akn;
        private boolean ako;

        /* JADX INFO: renamed from: rN */
        private boolean f957rN;
        private final String zzaxp;

        public zza(String str, boolean z) {
            com.google.android.gms.common.internal.zzab.zzhr(str);
            this.zzaxp = str;
            this.akn = z;
        }

        @WorkerThread
        private void zzbtm() {
            if (this.ako) {
                return;
            }
            this.ako = true;
            this.f957rN = zzt.this.f956ah.getBoolean(this.zzaxp, this.akn);
        }

        @WorkerThread
        public boolean get() {
            zzbtm();
            return this.f957rN;
        }

        @WorkerThread
        public void set(boolean z) {
            SharedPreferences.Editor editorEdit = zzt.this.f956ah.edit();
            editorEdit.putBoolean(this.zzaxp, z);
            editorEdit.apply();
            this.f957rN = z;
        }
    }

    public final class zzb {
        private boolean ako;
        private final long akq;
        private final String zzaxp;
        private long zzcve;

        public zzb(String str, long j) {
            com.google.android.gms.common.internal.zzab.zzhr(str);
            this.zzaxp = str;
            this.akq = j;
        }

        @WorkerThread
        private void zzbtm() {
            if (this.ako) {
                return;
            }
            this.ako = true;
            this.zzcve = zzt.this.f956ah.getLong(this.zzaxp, this.akq);
        }

        @WorkerThread
        public long get() {
            zzbtm();
            return this.zzcve;
        }

        @WorkerThread
        public void set(long j) {
            SharedPreferences.Editor editorEdit = zzt.this.f956ah.edit();
            editorEdit.putLong(this.zzaxp, j);
            editorEdit.apply();
            this.zzcve = j;
        }
    }

    public final class zzc {
        final String akr;
        private final String aks;
        private final String akt;

        /* JADX INFO: renamed from: al */
        private final long f958al;

        private zzc(String str, long j) {
            com.google.android.gms.common.internal.zzab.zzhr(str);
            com.google.android.gms.common.internal.zzab.zzbo(j > 0);
            this.akr = String.valueOf(str).concat(":start");
            this.aks = String.valueOf(str).concat(":count");
            this.akt = String.valueOf(str).concat(":value");
            this.f958al = j;
        }

        @WorkerThread
        private void zzadt() {
            zzt.this.zzwu();
            long jCurrentTimeMillis = zzt.this.zzyw().currentTimeMillis();
            SharedPreferences.Editor editorEdit = zzt.this.f956ah.edit();
            editorEdit.remove(this.aks);
            editorEdit.remove(this.akt);
            editorEdit.putLong(this.akr, jCurrentTimeMillis);
            editorEdit.apply();
        }

        @WorkerThread
        private long zzadu() {
            zzt.this.zzwu();
            long jZzadw = zzadw();
            if (jZzadw != 0) {
                return Math.abs(jZzadw - zzt.this.zzyw().currentTimeMillis());
            }
            zzadt();
            return 0L;
        }

        @WorkerThread
        private long zzadw() {
            return zzt.this.zzbth().getLong(this.akr, 0L);
        }

        @WorkerThread
        public Pair<String, Long> zzadv() {
            zzt.this.zzwu();
            long jZzadu = zzadu();
            if (jZzadu < this.f958al) {
                return null;
            }
            if (jZzadu > this.f958al * 2) {
                zzadt();
                return null;
            }
            String string = zzt.this.zzbth().getString(this.akt, null);
            long j = zzt.this.zzbth().getLong(this.aks, 0L);
            zzadt();
            return (string == null || j <= 0) ? zzt.ajW : new Pair<>(string, Long.valueOf(j));
        }

        @WorkerThread
        public void zzev(String str) {
            zzh(str, 1L);
        }

        @WorkerThread
        public void zzh(String str, long j) {
            zzt.this.zzwu();
            if (zzadw() == 0) {
                zzadt();
            }
            if (str == null) {
                str = "";
            }
            long j2 = zzt.this.f956ah.getLong(this.aks, 0L);
            if (j2 <= 0) {
                SharedPreferences.Editor editorEdit = zzt.this.f956ah.edit();
                editorEdit.putString(this.akt, str);
                editorEdit.putLong(this.aks, j);
                editorEdit.apply();
                return;
            }
            boolean z = (zzt.this.zzbte().nextLong() & Clock.MAX_TIME) < (Clock.MAX_TIME / (j2 + j)) * j;
            SharedPreferences.Editor editorEdit2 = zzt.this.f956ah.edit();
            if (z) {
                editorEdit2.putString(this.akt, str);
            }
            editorEdit2.putLong(this.aks, j2 + j);
            editorEdit2.apply();
        }
    }

    zzt(zzx zzxVar) {
        super(zzxVar);
        this.ajX = new zzc("health_monitor", zzbsf().zzaci());
        this.ajY = new zzb("last_upload", 0L);
        this.ajZ = new zzb("last_upload_attempt", 0L);
        this.aka = new zzb("backoff", 0L);
        this.akb = new zzb("last_delete_stale", 0L);
        this.akh = new zzb("time_before_start", 10000L);
        this.aki = new zzb("session_timeout", 1800000L);
        this.akj = new zza("start_new_session", true);
        this.akk = new zzb("last_pause_time", 0L);
        this.akl = new zzb("time_active", 0L);
        this.akc = new zzb("midnight_offset", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public SecureRandom zzbte() {
        zzwu();
        if (this.akg == null) {
            this.akg = new SecureRandom();
        }
        return this.akg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public SharedPreferences zzbth() {
        zzwu();
        zzzg();
        return this.f956ah;
    }

    @WorkerThread
    void setMeasurementEnabled(boolean z) {
        zzwu();
        zzbsd().zzbtc().zzj("Setting measurementEnabled", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = zzbth().edit();
        editorEdit.putBoolean("measurement_enabled", z);
        editorEdit.apply();
    }

    @WorkerThread
    String zzbpu() {
        zzwu();
        return com.google.firebase.iid.zzc.zzcwr().getId();
    }

    @WorkerThread
    String zzbtf() {
        byte[] bArr = new byte[16];
        zzbte().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    @WorkerThread
    long zzbtg() {
        zzzg();
        zzwu();
        long j = this.akc.get();
        if (j != 0) {
            return j;
        }
        long jNextInt = zzbte().nextInt(86400000) + 1;
        this.akc.set(jNextInt);
        return jNextInt;
    }

    @WorkerThread
    String zzbti() {
        zzwu();
        return zzbth().getString("gmp_app_id", null);
    }

    @WorkerThread
    Boolean zzbtj() {
        zzwu();
        if (zzbth().contains("use_service")) {
            return Boolean.valueOf(zzbth().getBoolean("use_service", false));
        }
        return null;
    }

    @WorkerThread
    void zzbtk() {
        zzwu();
        zzbsd().zzbtc().log("Clearing collection preferences.");
        boolean zContains = zzbth().contains("measurement_enabled");
        boolean zZzcc = zContains ? zzcc(true) : true;
        SharedPreferences.Editor editorEdit = zzbth().edit();
        editorEdit.clear();
        editorEdit.apply();
        if (zContains) {
            setMeasurementEnabled(zZzcc);
        }
    }

    @WorkerThread
    protected String zzbtl() {
        zzwu();
        String string = zzbth().getString("previous_os_version", null);
        String strZzbso = zzbrw().zzbso();
        if (!TextUtils.isEmpty(strZzbso) && !strZzbso.equals(string)) {
            SharedPreferences.Editor editorEdit = zzbth().edit();
            editorEdit.putString("previous_os_version", strZzbso);
            editorEdit.apply();
        }
        return string;
    }

    @WorkerThread
    void zzcb(boolean z) {
        zzwu();
        zzbsd().zzbtc().zzj("Setting useService", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = zzbth().edit();
        editorEdit.putBoolean("use_service", z);
        editorEdit.apply();
    }

    @WorkerThread
    boolean zzcc(boolean z) {
        zzwu();
        return zzbth().getBoolean("measurement_enabled", z);
    }

    @WorkerThread
    @NonNull
    Pair<String, Boolean> zzlx(String str) {
        zzwu();
        long jElapsedRealtime = zzyw().elapsedRealtime();
        if (this.akd != null && jElapsedRealtime < this.akf) {
            return new Pair<>(this.akd, Boolean.valueOf(this.ake));
        }
        this.akf = jElapsedRealtime + zzbsf().zzlg(str);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(getContext());
            this.akd = advertisingIdInfo.getId();
            if (this.akd == null) {
                this.akd = "";
            }
            this.ake = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Throwable th) {
            zzbsd().zzbtb().zzj("Unable to get advertising id", th);
            this.akd = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(this.akd, Boolean.valueOf(this.ake));
    }

    String zzly(String str) {
        String str2 = (String) zzlx(str).first;
        MessageDigest messageDigestZzfa = zzal.zzfa("MD5");
        if (messageDigestZzfa == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZzfa.digest(str2.getBytes())));
    }

    @WorkerThread
    void zzlz(String str) {
        zzwu();
        SharedPreferences.Editor editorEdit = zzbth().edit();
        editorEdit.putString("gmp_app_id", str);
        editorEdit.apply();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    protected void zzwv() {
        this.f956ah = getContext().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.akm = this.f956ah.getBoolean("has_been_opened", false);
        if (this.akm) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f956ah.edit();
        editorEdit.putBoolean("has_been_opened", true);
        editorEdit.apply();
    }
}
