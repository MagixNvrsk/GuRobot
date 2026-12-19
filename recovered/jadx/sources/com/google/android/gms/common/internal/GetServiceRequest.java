package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new zzj();
    final int version;

    /* JADX INFO: renamed from: yA */
    Account f298yA;

    /* JADX INFO: renamed from: yB */
    long f299yB;

    /* JADX INFO: renamed from: yu */
    final int f300yu;

    /* JADX INFO: renamed from: yv */
    int f301yv;

    /* JADX INFO: renamed from: yw */
    String f302yw;

    /* JADX INFO: renamed from: yx */
    IBinder f303yx;

    /* JADX INFO: renamed from: yy */
    Scope[] f304yy;

    /* JADX INFO: renamed from: yz */
    Bundle f305yz;

    public GetServiceRequest(int i) {
        this.version = 3;
        this.f301yv = com.google.android.gms.common.zzc.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        this.f300yu = i;
    }

    GetServiceRequest(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, long j) {
        this.version = i;
        this.f300yu = i2;
        this.f301yv = i3;
        this.f302yw = str;
        if (i < 2) {
            this.f298yA = zzdo(iBinder);
        } else {
            this.f303yx = iBinder;
            this.f298yA = account;
        }
        this.f304yy = scopeArr;
        this.f305yz = bundle;
        this.f299yB = j;
    }

    private Account zzdo(IBinder iBinder) {
        if (iBinder != null) {
            return zza.zza(zzq.zza.zzdp(iBinder));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzj.zza(this, parcel, i);
    }

    public GetServiceRequest zzb(zzq zzqVar) {
        if (zzqVar != null) {
            this.f303yx = zzqVar.asBinder();
        }
        return this;
    }

    public GetServiceRequest zzd(Account account) {
        this.f298yA = account;
        return this;
    }

    public GetServiceRequest zzf(Collection<Scope> collection) {
        this.f304yy = (Scope[]) collection.toArray(new Scope[collection.size()]);
        return this;
    }

    public GetServiceRequest zzhl(String str) {
        this.f302yw = str;
        return this;
    }

    public GetServiceRequest zzn(Bundle bundle) {
        this.f305yz = bundle;
        return this;
    }
}
