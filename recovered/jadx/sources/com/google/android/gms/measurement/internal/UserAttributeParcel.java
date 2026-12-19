package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class UserAttributeParcel extends AbstractSafeParcelable {
    public static final zzaj CREATOR = new zzaj();
    public final String aiJ;
    public final long amt;
    public final Long amu;
    public final Float amv;
    public final Double amw;
    public final String name;
    public final int versionCode;

    /* JADX INFO: renamed from: zD */
    public final String f944zD;

    UserAttributeParcel(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.versionCode = i;
        this.name = str;
        this.amt = j;
        this.amu = l;
        this.amv = null;
        if (i == 1) {
            this.amw = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.amw = d;
        }
        this.f944zD = str2;
        this.aiJ = str3;
    }

    UserAttributeParcel(zzak zzakVar) {
        this(zzakVar.mName, zzakVar.amx, zzakVar.zzcnn, zzakVar.zzcjf);
    }

    UserAttributeParcel(String str, long j, Object obj, String str2) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        this.versionCode = 2;
        this.name = str;
        this.amt = j;
        this.aiJ = str2;
        if (obj == null) {
            this.amu = null;
            this.amv = null;
            this.amw = null;
            this.f944zD = null;
            return;
        }
        if (obj instanceof Long) {
            this.amu = (Long) obj;
            this.amv = null;
            this.amw = null;
            this.f944zD = null;
            return;
        }
        if (obj instanceof String) {
            this.amu = null;
            this.amv = null;
            this.amw = null;
            this.f944zD = (String) obj;
            return;
        }
        if (!(obj instanceof Double)) {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
        this.amu = null;
        this.amv = null;
        this.amw = (Double) obj;
        this.f944zD = null;
    }

    public Object getValue() {
        if (this.amu != null) {
            return this.amu;
        }
        if (this.amw != null) {
            return this.amw;
        }
        if (this.f944zD != null) {
            return this.f944zD;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaj.zza(this, parcel, i);
    }
}
