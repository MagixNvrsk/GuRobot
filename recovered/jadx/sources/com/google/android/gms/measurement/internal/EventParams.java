package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class EventParams extends AbstractSafeParcelable implements Iterable<String> {
    public static final zzj CREATOR = new zzj();
    private final Bundle aiF;
    public final int versionCode;

    EventParams(int i, Bundle bundle) {
        this.versionCode = i;
        this.aiF = bundle;
    }

    EventParams(Bundle bundle) {
        com.google.android.gms.common.internal.zzab.zzy(bundle);
        this.aiF = bundle;
        this.versionCode = 1;
    }

    Object get(String str) {
        return this.aiF.get(str);
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return new Iterator<String>() { // from class: com.google.android.gms.measurement.internal.EventParams.1
            Iterator<String> aiG;

            {
                this.aiG = EventParams.this.aiF.keySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.aiG.hasNext();
            }

            @Override // java.util.Iterator
            public String next() {
                return this.aiG.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Remove not supported");
            }
        };
    }

    public int size() {
        return this.aiF.size();
    }

    public String toString() {
        return this.aiF.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzj.zza(this, parcel, i);
    }

    public Bundle zzbss() {
        return new Bundle(this.aiF);
    }
}
