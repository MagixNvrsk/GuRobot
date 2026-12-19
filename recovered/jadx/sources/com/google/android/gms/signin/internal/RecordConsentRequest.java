package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class RecordConsentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RecordConsentRequest> CREATOR = new zzf();

    /* JADX INFO: renamed from: aL */
    private final Account f962aL;
    private final Scope[] aua;

    /* JADX INFO: renamed from: dR */
    private final String f963dR;
    final int mVersionCode;

    RecordConsentRequest(int i, Account account, Scope[] scopeArr, String str) {
        this.mVersionCode = i;
        this.f962aL = account;
        this.aua = scopeArr;
        this.f963dR = str;
    }

    public Account getAccount() {
        return this.f962aL;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }

    public String zzafu() {
        return this.f963dR;
    }

    public Scope[] zzbzw() {
        return this.aua;
    }
}
