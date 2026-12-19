package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ResolveAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountRequest> CREATOR = new zzac();

    /* JADX INFO: renamed from: aL */
    private final Account f306aL;
    final int mVersionCode;

    /* JADX INFO: renamed from: zh */
    private final int f307zh;

    /* JADX INFO: renamed from: zi */
    private final GoogleSignInAccount f308zi;

    ResolveAccountRequest(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.mVersionCode = i;
        this.f306aL = account;
        this.f307zh = i2;
        this.f308zi = googleSignInAccount;
    }

    public ResolveAccountRequest(Account account, int i, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i, googleSignInAccount);
    }

    public Account getAccount() {
        return this.f306aL;
    }

    public int getSessionId() {
        return this.f307zh;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzac.zza(this, parcel, i);
    }

    @Nullable
    public GoogleSignInAccount zzatf() {
        return this.f308zi;
    }
}
