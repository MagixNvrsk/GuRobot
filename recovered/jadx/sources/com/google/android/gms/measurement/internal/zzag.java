package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.zzuf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class zzag {
    final boolean ajV;
    final int amo;
    final boolean amp;
    final String amq;
    final List<String> amr;
    final String ams;

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    public zzag(zzuf.zzf zzfVar) {
        boolean z;
        boolean z2 = false;
        com.google.android.gms.common.internal.zzab.zzy(zzfVar);
        if (zzfVar.amV == null || zzfVar.amV.intValue() == 0) {
            z = false;
        } else if (zzfVar.amV.intValue() == 6) {
            if (zzfVar.amY == null || zzfVar.amY.length == 0) {
                z = false;
            } else {
                z = true;
            }
        } else if (zzfVar.amW == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.amo = zzfVar.amV.intValue();
            if (zzfVar.amX != null && zzfVar.amX.booleanValue()) {
                z2 = true;
            }
            this.amp = z2;
            if (this.amp || this.amo == 1 || this.amo == 6) {
                this.amq = zzfVar.amW;
            } else {
                this.amq = zzfVar.amW.toUpperCase(Locale.ENGLISH);
            }
            this.amr = zzfVar.amY == null ? null : zza(zzfVar.amY, this.amp);
            if (this.amo == 1) {
                this.ams = this.amq;
            } else {
                this.ams = null;
            }
        } else {
            this.amo = 0;
            this.amp = false;
            this.amq = null;
            this.amr = null;
            this.ams = null;
        }
        this.ajV = z;
    }

    private List<String> zza(String[] strArr, boolean z) {
        if (z) {
            return Arrays.asList(strArr);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str.toUpperCase(Locale.ENGLISH));
        }
        return arrayList;
    }

    public Boolean zzmi(String str) {
        if (!this.ajV || str == null) {
            return null;
        }
        if (!this.amp && this.amo != 1) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (this.amo) {
            case 1:
                return Boolean.valueOf(Pattern.compile(this.ams, this.amp ? 0 : 66).matcher(str).matches());
            case 2:
                return Boolean.valueOf(str.startsWith(this.amq));
            case 3:
                return Boolean.valueOf(str.endsWith(this.amq));
            case 4:
                return Boolean.valueOf(str.contains(this.amq));
            case 5:
                return Boolean.valueOf(str.equals(this.amq));
            case 6:
                return Boolean.valueOf(this.amr.contains(str));
            default:
                return null;
        }
    }
}
