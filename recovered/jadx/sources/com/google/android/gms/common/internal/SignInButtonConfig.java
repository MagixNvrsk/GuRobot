package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class SignInButtonConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInButtonConfig> CREATOR = new zzae();
    final int mVersionCode;

    /* JADX INFO: renamed from: ry */
    private final Scope[] f313ry;

    /* JADX INFO: renamed from: zk */
    private final int f314zk;

    /* JADX INFO: renamed from: zl */
    private final int f315zl;

    SignInButtonConfig(int i, int i2, int i3, Scope[] scopeArr) {
        this.mVersionCode = i;
        this.f314zk = i2;
        this.f315zl = i3;
        this.f313ry = scopeArr;
    }

    public SignInButtonConfig(int i, int i2, Scope[] scopeArr) {
        this(1, i, i2, scopeArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzae.zza(this, parcel, i);
    }

    public int zzatk() {
        return this.f314zk;
    }

    public int zzatl() {
        return this.f315zl;
    }

    public Scope[] zzatm() {
        return this.f313ry;
    }
}
