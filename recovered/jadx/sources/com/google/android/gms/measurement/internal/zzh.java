package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class zzh {
    final long aiA;
    final EventParams aiB;
    final String aiz;
    final String mName;

    /* JADX INFO: renamed from: pJ */
    final long f947pJ;
    final String zzcjf;

    zzh(zzx zzxVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        com.google.android.gms.common.internal.zzab.zzhr(str3);
        this.zzcjf = str2;
        this.mName = str3;
        this.aiz = TextUtils.isEmpty(str) ? null : str;
        this.f947pJ = j;
        this.aiA = j2;
        if (this.aiA != 0 && this.aiA > this.f947pJ) {
            zzxVar.zzbsd().zzbsx().log("Event created with reverse previous/current timestamps");
        }
        this.aiB = zza(zzxVar, bundle);
    }

    private zzh(zzx zzxVar, String str, String str2, String str3, long j, long j2, EventParams eventParams) {
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        com.google.android.gms.common.internal.zzab.zzhr(str3);
        com.google.android.gms.common.internal.zzab.zzy(eventParams);
        this.zzcjf = str2;
        this.mName = str3;
        this.aiz = TextUtils.isEmpty(str) ? null : str;
        this.f947pJ = j;
        this.aiA = j2;
        if (this.aiA != 0 && this.aiA > this.f947pJ) {
            zzxVar.zzbsd().zzbsx().log("Event created with reverse previous/current timestamps");
        }
        this.aiB = eventParams;
    }

    public String toString() {
        String str = this.zzcjf;
        String str2 = this.mName;
        String strValueOf = String.valueOf(this.aiB);
        return new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(str2).length() + String.valueOf(strValueOf).length()).append("Event{appId='").append(str).append("'").append(", name='").append(str2).append("'").append(", params=").append(strValueOf).append("}").toString();
    }

    EventParams zza(zzx zzxVar, Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return new EventParams(new Bundle());
        }
        Bundle bundle2 = new Bundle(bundle);
        Iterator<String> it = bundle2.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next == null) {
                zzxVar.zzbsd().zzbsv().log("Param name can't be null");
                it.remove();
            } else {
                Object objZzl = zzxVar.zzbrz().zzl(next, bundle2.get(next));
                if (objZzl == null) {
                    zzxVar.zzbsd().zzbsx().zzj("Param value can't be null", next);
                    it.remove();
                } else {
                    zzxVar.zzbrz().zza(bundle2, next, objZzl);
                }
            }
        }
        return new EventParams(bundle2);
    }

    zzh zza(zzx zzxVar, long j) {
        return new zzh(zzxVar, this.aiz, this.zzcjf, this.mName, this.f947pJ, j, this.aiB);
    }
}
