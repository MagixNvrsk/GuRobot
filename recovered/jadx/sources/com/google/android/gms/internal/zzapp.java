package com.google.android.gms.internal;

import com.google.android.gms.internal.zzapp;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzapp<M extends zzapp<M>> extends zzapv {
    protected zzapr bjx;

    @Override // com.google.android.gms.internal.zzapv
    /* JADX INFO: renamed from: aA, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        zzapt.zza(this, m);
        return m;
    }

    @Override // com.google.android.gms.internal.zzapv
    /* JADX INFO: renamed from: aB */
    public /* synthetic */ zzapv clone() throws CloneNotSupportedException {
        return (zzapp) clone();
    }

    public final <T> T zza(zzapq<M, T> zzapqVar) {
        zzaps zzapsVarZzagf;
        if (this.bjx == null || (zzapsVarZzagf = this.bjx.zzagf(zzapy.zzagj(zzapqVar.tag))) == null) {
            return null;
        }
        return (T) zzapsVarZzagf.zzb(zzapqVar);
    }

    @Override // com.google.android.gms.internal.zzapv
    public void zza(zzapo zzapoVar) throws IOException {
        if (this.bjx == null) {
            return;
        }
        for (int i = 0; i < this.bjx.size(); i++) {
            this.bjx.zzagg(i).zza(zzapoVar);
        }
    }

    protected final boolean zza(zzapn zzapnVar, int i) throws IOException {
        int position = zzapnVar.getPosition();
        if (!zzapnVar.zzafp(i)) {
            return false;
        }
        int iZzagj = zzapy.zzagj(i);
        zzapx zzapxVar = new zzapx(i, zzapnVar.zzad(position, zzapnVar.getPosition() - position));
        zzaps zzapsVarZzagf = null;
        if (this.bjx == null) {
            this.bjx = new zzapr();
        } else {
            zzapsVarZzagf = this.bjx.zzagf(iZzagj);
        }
        if (zzapsVarZzagf == null) {
            zzapsVarZzagf = new zzaps();
            this.bjx.zza(iZzagj, zzapsVarZzagf);
        }
        zzapsVarZzagf.zza(zzapxVar);
        return true;
    }

    @Override // com.google.android.gms.internal.zzapv
    protected int zzx() {
        if (this.bjx == null) {
            return 0;
        }
        int iZzx = 0;
        for (int i = 0; i < this.bjx.size(); i++) {
            iZzx += this.bjx.zzagg(i).zzx();
        }
        return iZzx;
    }
}
