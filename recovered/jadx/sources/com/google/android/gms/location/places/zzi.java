package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes.dex */
public class zzi implements Parcelable.Creator<PlaceReport> {
    static void zza(PlaceReport placeReport, Parcel parcel, int i) {
        int iZzcn = zzb.zzcn(parcel);
        zzb.zzc(parcel, 1, placeReport.mVersionCode);
        zzb.zza(parcel, 2, placeReport.getPlaceId(), false);
        zzb.zza(parcel, 3, placeReport.getTag(), false);
        zzb.zza(parcel, 4, placeReport.getSource(), false);
        zzb.zzaj(parcel, iZzcn);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzni, reason: merged with bridge method [inline-methods] */
    public PlaceReport createFromParcel(Parcel parcel) {
        String strZzq = null;
        int iZzcm = zza.zzcm(parcel);
        int iZzg = 0;
        String strZzq2 = null;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzcm) {
            int iZzcl = zza.zzcl(parcel);
            switch (zza.zzgm(iZzcl)) {
                case 1:
                    iZzg = zza.zzg(parcel, iZzcl);
                    break;
                case 2:
                    strZzq3 = zza.zzq(parcel, iZzcl);
                    break;
                case 3:
                    strZzq2 = zza.zzq(parcel, iZzcl);
                    break;
                case 4:
                    strZzq = zza.zzq(parcel, iZzcl);
                    break;
                default:
                    zza.zzb(parcel, iZzcl);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcm) {
            throw new zza.C1043zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcm).toString(), parcel);
        }
        return new PlaceReport(iZzg, strZzq3, strZzq2, strZzq);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzua, reason: merged with bridge method [inline-methods] */
    public PlaceReport[] newArray(int i) {
        return new PlaceReport[i];
    }
}
