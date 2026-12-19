package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzb implements Parcelable.Creator<AppMetadata> {
    static void zza(AppMetadata appMetadata, Parcel parcel, int i) {
        int iZzcn = com.google.android.gms.common.internal.safeparcel.zzb.zzcn(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, appMetadata.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, appMetadata.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, appMetadata.aic, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, appMetadata.aav, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, appMetadata.aid, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, appMetadata.aie);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, appMetadata.aif);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, appMetadata.aig, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, appMetadata.aih);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, appMetadata.aii);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, appMetadata.aij);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, appMetadata.aik, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcn);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzon, reason: merged with bridge method [inline-methods] */
    public AppMetadata createFromParcel(Parcel parcel) {
        int iZzcm = com.google.android.gms.common.internal.safeparcel.zza.zzcm(parcel);
        int iZzg = 0;
        String strZzq = null;
        String strZzq2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        long jZzi = 0;
        long jZzi2 = 0;
        String strZzq5 = null;
        boolean zZzc = false;
        boolean zZzc2 = false;
        long jZzi3 = 0;
        String strZzq6 = null;
        while (parcel.dataPosition() < iZzcm) {
            int iZzcl = com.google.android.gms.common.internal.safeparcel.zza.zzcl(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgm(iZzcl)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcl);
                    break;
                case 2:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 3:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 4:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 5:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 6:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzcl);
                    break;
                case 7:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzcl);
                    break;
                case 8:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                case 9:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcl);
                    break;
                case 10:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcl);
                    break;
                case 11:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzcl);
                    break;
                case 12:
                    strZzq6 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcl);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcl);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcm) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C1043zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcm).toString(), parcel);
        }
        return new AppMetadata(iZzg, strZzq, strZzq2, strZzq3, strZzq4, jZzi, jZzi2, strZzq5, zZzc, zZzc2, jZzi3, strZzq6);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzvi, reason: merged with bridge method [inline-methods] */
    public AppMetadata[] newArray(int i) {
        return new AppMetadata[i];
    }
}
