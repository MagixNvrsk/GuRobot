package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzj implements Parcelable.Creator<EventParams> {
    static void zza(EventParams eventParams, Parcel parcel, int i) {
        int iZzcn = com.google.android.gms.common.internal.safeparcel.zzb.zzcn(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, eventParams.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, eventParams.zzbss(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcn);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzoo, reason: merged with bridge method [inline-methods] */
    public EventParams createFromParcel(Parcel parcel) {
        int iZzcm = com.google.android.gms.common.internal.safeparcel.zza.zzcm(parcel);
        int iZzg = 0;
        Bundle bundleZzs = null;
        while (parcel.dataPosition() < iZzcm) {
            int iZzcl = com.google.android.gms.common.internal.safeparcel.zza.zzcl(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgm(iZzcl)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcl);
                    break;
                case 2:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zza.zzs(parcel, iZzcl);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcl);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcm) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C1043zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcm).toString(), parcel);
        }
        return new EventParams(iZzg, bundleZzs);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzvj, reason: merged with bridge method [inline-methods] */
    public EventParams[] newArray(int i) {
        return new EventParams[i];
    }
}
