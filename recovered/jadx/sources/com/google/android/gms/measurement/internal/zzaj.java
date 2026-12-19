package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzaj implements Parcelable.Creator<UserAttributeParcel> {
    static void zza(UserAttributeParcel userAttributeParcel, Parcel parcel, int i) {
        int iZzcn = com.google.android.gms.common.internal.safeparcel.zzb.zzcn(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, userAttributeParcel.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, userAttributeParcel.name, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, userAttributeParcel.amt);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, userAttributeParcel.amu, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, userAttributeParcel.amv, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, userAttributeParcel.f944zD, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, userAttributeParcel.aiJ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, userAttributeParcel.amw, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcn);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzoq, reason: merged with bridge method [inline-methods] */
    public UserAttributeParcel createFromParcel(Parcel parcel) {
        Double dZzo = null;
        int iZzcm = com.google.android.gms.common.internal.safeparcel.zza.zzcm(parcel);
        int iZzg = 0;
        long jZzi = 0;
        String strZzq = null;
        String strZzq2 = null;
        Float fZzm = null;
        Long lZzj = null;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzcm) {
            int iZzcl = com.google.android.gms.common.internal.safeparcel.zza.zzcl(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgm(iZzcl)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcl);
                    break;
                case 2:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 3:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzcl);
                    break;
                case 4:
                    lZzj = com.google.android.gms.common.internal.safeparcel.zza.zzj(parcel, iZzcl);
                    break;
                case 5:
                    fZzm = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzcl);
                    break;
                case 6:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 7:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 8:
                    dZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzcl);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcl);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcm) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C1043zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcm).toString(), parcel);
        }
        return new UserAttributeParcel(iZzg, strZzq3, jZzi, lZzj, fZzm, strZzq2, strZzq, dZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzvl, reason: merged with bridge method [inline-methods] */
    public UserAttributeParcel[] newArray(int i) {
        return new UserAttributeParcel[i];
    }
}
