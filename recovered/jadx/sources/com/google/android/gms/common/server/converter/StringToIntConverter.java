package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.zza<String, Integer> {
    public static final zzb CREATOR = new zzb();
    private final int mVersionCode;

    /* JADX INFO: renamed from: zA */
    private final HashMap<String, Integer> f435zA;

    /* JADX INFO: renamed from: zB */
    private final SparseArray<String> f436zB;

    /* JADX INFO: renamed from: zC */
    private final ArrayList<Entry> f437zC;

    public static final class Entry extends AbstractSafeParcelable {
        public static final zzc CREATOR = new zzc();
        final int versionCode;

        /* JADX INFO: renamed from: zD */
        final String f438zD;

        /* JADX INFO: renamed from: zE */
        final int f439zE;

        Entry(int i, String str, int i2) {
            this.versionCode = i;
            this.f438zD = str;
            this.f439zE = i2;
        }

        Entry(String str, int i) {
            this.versionCode = 1;
            this.f438zD = str;
            this.f439zE = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzc zzcVar = CREATOR;
            zzc.zza(this, parcel, i);
        }
    }

    public StringToIntConverter() {
        this.mVersionCode = 1;
        this.f435zA = new HashMap<>();
        this.f436zB = new SparseArray<>();
        this.f437zC = null;
    }

    StringToIntConverter(int i, ArrayList<Entry> arrayList) {
        this.mVersionCode = i;
        this.f435zA = new HashMap<>();
        this.f436zB = new SparseArray<>();
        this.f437zC = null;
        zzh(arrayList);
    }

    private void zzh(ArrayList<Entry> arrayList) {
        for (Entry entry : arrayList) {
            zzi(entry.f438zD, entry.f439zE);
        }
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb zzbVar = CREATOR;
        zzb.zza(this, parcel, i);
    }

    ArrayList<Entry> zzats() {
        ArrayList<Entry> arrayList = new ArrayList<>();
        for (String str : this.f435zA.keySet()) {
            arrayList.add(new Entry(str, this.f435zA.get(str).intValue()));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.zza
    public int zzatt() {
        return 7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.zza
    public int zzatu() {
        return 0;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.zza
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public String convertBack(Integer num) {
        String str = this.f436zB.get(num.intValue());
        return (str == null && this.f435zA.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public StringToIntConverter zzi(String str, int i) {
        this.f435zA.put(str, Integer.valueOf(i));
        this.f436zB.put(i, str);
        return this;
    }
}
