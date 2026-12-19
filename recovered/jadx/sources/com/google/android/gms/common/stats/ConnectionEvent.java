package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionEvent extends StatsEvent {
    public static final Parcelable.Creator<ConnectionEvent> CREATOR = new zza();

    /* JADX INFO: renamed from: Aa */
    private final String f460Aa;

    /* JADX INFO: renamed from: Ab */
    private final String f461Ab;

    /* JADX INFO: renamed from: Ac */
    private final String f462Ac;

    /* JADX INFO: renamed from: Ad */
    private final String f463Ad;

    /* JADX INFO: renamed from: Ae */
    private final String f464Ae;

    /* JADX INFO: renamed from: Af */
    private final String f465Af;

    /* JADX INFO: renamed from: Ag */
    private final long f466Ag;

    /* JADX INFO: renamed from: Ah */
    private final long f467Ah;

    /* JADX INFO: renamed from: Ai */
    private long f468Ai;
    final int mVersionCode;

    /* JADX INFO: renamed from: zY */
    private final long f469zY;

    /* JADX INFO: renamed from: zZ */
    private int f470zZ;

    ConnectionEvent(int i, long j, int i2, String str, String str2, String str3, String str4, String str5, String str6, long j2, long j3) {
        this.mVersionCode = i;
        this.f469zY = j;
        this.f470zZ = i2;
        this.f460Aa = str;
        this.f461Ab = str2;
        this.f462Ac = str3;
        this.f463Ad = str4;
        this.f468Ai = -1L;
        this.f464Ae = str5;
        this.f465Af = str6;
        this.f466Ag = j2;
        this.f467Ah = j3;
    }

    public ConnectionEvent(long j, int i, String str, String str2, String str3, String str4, String str5, String str6, long j2, long j3) {
        this(1, j, i, str, str2, str3, str4, str5, str6, j2, j3);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public int getEventType() {
        return this.f470zZ;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getTimeMillis() {
        return this.f469zY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    public String zzaun() {
        return this.f460Aa;
    }

    public String zzauo() {
        return this.f461Ab;
    }

    public String zzaup() {
        return this.f462Ac;
    }

    public String zzauq() {
        return this.f463Ad;
    }

    public String zzaur() {
        return this.f464Ae;
    }

    public String zzaus() {
        return this.f465Af;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long zzaut() {
        return this.f468Ai;
    }

    public long zzauu() {
        return this.f467Ah;
    }

    public long zzauv() {
        return this.f466Ag;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String zzauw() {
        String strValueOf = String.valueOf("\t");
        String strValueOf2 = String.valueOf(zzaun());
        String strValueOf3 = String.valueOf(zzauo());
        String strValueOf4 = String.valueOf("\t");
        String strValueOf5 = String.valueOf(zzaup());
        String strValueOf6 = String.valueOf(zzauq());
        String strValueOf7 = String.valueOf("\t");
        String str = this.f464Ae == null ? "" : this.f464Ae;
        String strValueOf8 = String.valueOf("\t");
        return new StringBuilder(String.valueOf(strValueOf).length() + 22 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strValueOf7).length() + String.valueOf(str).length() + String.valueOf(strValueOf8).length()).append(strValueOf).append(strValueOf2).append("/").append(strValueOf3).append(strValueOf4).append(strValueOf5).append("/").append(strValueOf6).append(strValueOf7).append(str).append(strValueOf8).append(zzauu()).toString();
    }
}
