package com.google.android.gms.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class zzaps implements Cloneable {
    private zzapq<?, ?> bjD;
    private List<zzapx> bjE = new ArrayList();
    private Object value;

    zzaps() {
    }

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzx()];
        zza(zzapo.zzbe(bArr));
        return bArr;
    }

    /* JADX INFO: renamed from: aD, reason: merged with bridge method [inline-methods] */
    public final zzaps clone() {
        int i = 0;
        zzaps zzapsVar = new zzaps();
        try {
            zzapsVar.bjD = this.bjD;
            if (this.bjE == null) {
                zzapsVar.bjE = null;
            } else {
                zzapsVar.bjE.addAll(this.bjE);
            }
            if (this.value != null) {
                if (this.value instanceof zzapv) {
                    zzapsVar.value = (zzapv) ((zzapv) this.value).clone();
                } else if (this.value instanceof byte[]) {
                    zzapsVar.value = ((byte[]) this.value).clone();
                } else if (this.value instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) this.value;
                    byte[][] bArr2 = new byte[bArr.length][];
                    zzapsVar.value = bArr2;
                    for (int i2 = 0; i2 < bArr.length; i2++) {
                        bArr2[i2] = (byte[]) bArr[i2].clone();
                    }
                } else if (this.value instanceof boolean[]) {
                    zzapsVar.value = ((boolean[]) this.value).clone();
                } else if (this.value instanceof int[]) {
                    zzapsVar.value = ((int[]) this.value).clone();
                } else if (this.value instanceof long[]) {
                    zzapsVar.value = ((long[]) this.value).clone();
                } else if (this.value instanceof float[]) {
                    zzapsVar.value = ((float[]) this.value).clone();
                } else if (this.value instanceof double[]) {
                    zzapsVar.value = ((double[]) this.value).clone();
                } else if (this.value instanceof zzapv[]) {
                    zzapv[] zzapvVarArr = (zzapv[]) this.value;
                    zzapv[] zzapvVarArr2 = new zzapv[zzapvVarArr.length];
                    zzapsVar.value = zzapvVarArr2;
                    while (true) {
                        int i3 = i;
                        if (i3 >= zzapvVarArr.length) {
                            break;
                        }
                        zzapvVarArr2[i3] = (zzapv) zzapvVarArr[i3].clone();
                        i = i3 + 1;
                    }
                }
            }
            return zzapsVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaps)) {
            return false;
        }
        zzaps zzapsVar = (zzaps) obj;
        if (this.value == null || zzapsVar.value == null) {
            if (this.bjE != null && zzapsVar.bjE != null) {
                return this.bjE.equals(zzapsVar.bjE);
            }
            try {
                return Arrays.equals(toByteArray(), zzapsVar.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        if (this.bjD != zzapsVar.bjD) {
            return false;
        }
        if (!this.bjD.baj.isArray()) {
            return this.value.equals(zzapsVar.value);
        }
        if (this.value instanceof byte[]) {
            return Arrays.equals((byte[]) this.value, (byte[]) zzapsVar.value);
        }
        if (this.value instanceof int[]) {
            return Arrays.equals((int[]) this.value, (int[]) zzapsVar.value);
        }
        if (this.value instanceof long[]) {
            return Arrays.equals((long[]) this.value, (long[]) zzapsVar.value);
        }
        if (this.value instanceof float[]) {
            return Arrays.equals((float[]) this.value, (float[]) zzapsVar.value);
        }
        if (this.value instanceof double[]) {
            return Arrays.equals((double[]) this.value, (double[]) zzapsVar.value);
        }
        return this.value instanceof boolean[] ? Arrays.equals((boolean[]) this.value, (boolean[]) zzapsVar.value) : Arrays.deepEquals((Object[]) this.value, (Object[]) zzapsVar.value);
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    void zza(zzapo zzapoVar) throws IOException {
        if (this.value != null) {
            this.bjD.zza(this.value, zzapoVar);
            return;
        }
        Iterator<zzapx> it = this.bjE.iterator();
        while (it.hasNext()) {
            it.next().zza(zzapoVar);
        }
    }

    void zza(zzapx zzapxVar) {
        this.bjE.add(zzapxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> T zzb(zzapq<?, T> zzapqVar) {
        if (this.value == null) {
            this.bjD = zzapqVar;
            this.value = zzapqVar.zzav(this.bjE);
            this.bjE = null;
        } else if (!this.bjD.equals(zzapqVar)) {
            throw new IllegalStateException("Tried to getExtension with a different Extension.");
        }
        return (T) this.value;
    }

    int zzx() {
        int iZzx = 0;
        if (this.value != null) {
            return this.bjD.zzcp(this.value);
        }
        Iterator<zzapx> it = this.bjE.iterator();
        while (true) {
            int i = iZzx;
            if (!it.hasNext()) {
                return i;
            }
            iZzx = it.next().zzx() + i;
        }
    }
}
