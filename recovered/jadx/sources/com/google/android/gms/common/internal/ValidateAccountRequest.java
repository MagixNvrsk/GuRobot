package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ValidateAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ValidateAccountRequest> CREATOR = new zzaj();
    final int mVersionCode;

    /* JADX INFO: renamed from: ry */
    private final Scope[] f316ry;

    /* JADX INFO: renamed from: xj */
    final IBinder f317xj;

    /* JADX INFO: renamed from: zq */
    private final int f318zq;

    /* JADX INFO: renamed from: zr */
    private final Bundle f319zr;

    /* JADX INFO: renamed from: zs */
    private final String f320zs;

    ValidateAccountRequest(int i, int i2, IBinder iBinder, Scope[] scopeArr, Bundle bundle, String str) {
        this.mVersionCode = i;
        this.f318zq = i2;
        this.f317xj = iBinder;
        this.f316ry = scopeArr;
        this.f319zr = bundle;
        this.f320zs = str;
    }

    public String getCallingPackage() {
        return this.f320zs;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaj.zza(this, parcel, i);
    }

    public Scope[] zzatm() {
        return this.f316ry;
    }

    public int zzato() {
        return this.f318zq;
    }

    public Bundle zzatp() {
        return this.f319zr;
    }
}
