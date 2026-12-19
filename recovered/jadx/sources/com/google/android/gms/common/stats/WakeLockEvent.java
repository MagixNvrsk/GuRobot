package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zzg();

    /* JADX INFO: renamed from: AK */
    private final String f471AK;

    /* JADX INFO: renamed from: AL */
    private final String f472AL;

    /* JADX INFO: renamed from: AM */
    private final String f473AM;

    /* JADX INFO: renamed from: AN */
    private final int f474AN;

    /* JADX INFO: renamed from: AO */
    private final List<String> f475AO;

    /* JADX INFO: renamed from: AP */
    private final String f476AP;

    /* JADX INFO: renamed from: AQ */
    private int f477AQ;

    /* JADX INFO: renamed from: AR */
    private final String f478AR;

    /* JADX INFO: renamed from: AS */
    private final float f479AS;

    /* JADX INFO: renamed from: Ag */
    private final long f480Ag;

    /* JADX INFO: renamed from: Ai */
    private long f481Ai;
    private final long mTimeout;
    final int mVersionCode;

    /* JADX INFO: renamed from: zY */
    private final long f482zY;

    /* JADX INFO: renamed from: zZ */
    private int f483zZ;

    WakeLockEvent(int i, long j, int i2, String str, int i3, List<String> list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5) {
        this.mVersionCode = i;
        this.f482zY = j;
        this.f483zZ = i2;
        this.f471AK = str;
        this.f472AL = str3;
        this.f473AM = str5;
        this.f474AN = i3;
        this.f481Ai = -1L;
        this.f475AO = list;
        this.f476AP = str2;
        this.f480Ag = j2;
        this.f477AQ = i4;
        this.f478AR = str4;
        this.f479AS = f;
        this.mTimeout = j3;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public int getEventType() {
        return this.f483zZ;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getTimeMillis() {
        return this.f482zY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public String zzaus() {
        return this.f476AP;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long zzaut() {
        return this.f481Ai;
    }

    public long zzauv() {
        return this.f480Ag;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String zzauw() {
        String strValueOf = String.valueOf("\t");
        String strValueOf2 = String.valueOf(zzauz());
        String strValueOf3 = String.valueOf("\t");
        int iZzavc = zzavc();
        String strValueOf4 = String.valueOf("\t");
        String strJoin = zzavd() == null ? "" : TextUtils.join(",", zzavd());
        String strValueOf5 = String.valueOf("\t");
        int iZzave = zzave();
        String strValueOf6 = String.valueOf("\t");
        String strZzava = zzava() == null ? "" : zzava();
        String strValueOf7 = String.valueOf("\t");
        String strZzavf = zzavf() == null ? "" : zzavf();
        String strValueOf8 = String.valueOf("\t");
        float fZzavg = zzavg();
        String strValueOf9 = String.valueOf("\t");
        String strZzavb = zzavb() == null ? "" : zzavb();
        return new StringBuilder(String.valueOf(strValueOf).length() + 37 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strJoin).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strZzava).length() + String.valueOf(strValueOf7).length() + String.valueOf(strZzavf).length() + String.valueOf(strValueOf8).length() + String.valueOf(strValueOf9).length() + String.valueOf(strZzavb).length()).append(strValueOf).append(strValueOf2).append(strValueOf3).append(iZzavc).append(strValueOf4).append(strJoin).append(strValueOf5).append(iZzave).append(strValueOf6).append(strZzava).append(strValueOf7).append(strZzavf).append(strValueOf8).append(fZzavg).append(strValueOf9).append(strZzavb).toString();
    }

    public String zzauz() {
        return this.f471AK;
    }

    public String zzava() {
        return this.f472AL;
    }

    public String zzavb() {
        return this.f473AM;
    }

    public int zzavc() {
        return this.f474AN;
    }

    public List<String> zzavd() {
        return this.f475AO;
    }

    public int zzave() {
        return this.f477AQ;
    }

    public String zzavf() {
        return this.f478AR;
    }

    public float zzavg() {
        return this.f479AS;
    }

    public long zzavh() {
        return this.mTimeout;
    }
}
