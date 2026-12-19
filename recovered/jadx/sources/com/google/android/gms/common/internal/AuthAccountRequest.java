package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new zzc();
    final int mVersionCode;

    /* JADX INFO: renamed from: ry */
    final Scope[] f289ry;

    /* JADX INFO: renamed from: xj */
    final IBinder f290xj;

    /* JADX INFO: renamed from: xk */
    Integer f291xk;

    /* JADX INFO: renamed from: xl */
    Integer f292xl;

    AuthAccountRequest(int i, IBinder iBinder, Scope[] scopeArr, Integer num, Integer num2) {
        this.mVersionCode = i;
        this.f290xj = iBinder;
        this.f289ry = scopeArr;
        this.f291xk = num;
        this.f292xl = num2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
