package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new zzad();
    final int mVersionCode;

    /* JADX INFO: renamed from: rF */
    private ConnectionResult f309rF;

    /* JADX INFO: renamed from: tL */
    private boolean f310tL;

    /* JADX INFO: renamed from: xj */
    IBinder f311xj;

    /* JADX INFO: renamed from: zj */
    private boolean f312zj;

    ResolveAccountResponse(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.f311xj = iBinder;
        this.f309rF = connectionResult;
        this.f310tL = z;
        this.f312zj = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        return this.f309rF.equals(resolveAccountResponse.f309rF) && zzatg().equals(resolveAccountResponse.zzatg());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzad.zza(this, parcel, i);
    }

    public zzq zzatg() {
        return zzq.zza.zzdp(this.f311xj);
    }

    public ConnectionResult zzath() {
        return this.f309rF;
    }

    public boolean zzati() {
        return this.f310tL;
    }

    public boolean zzatj() {
        return this.f312zj;
    }
}
