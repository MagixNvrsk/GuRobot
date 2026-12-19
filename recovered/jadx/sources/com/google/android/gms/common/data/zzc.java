package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzab;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzc {

    /* JADX INFO: renamed from: tu */
    protected final DataHolder f252tu;

    /* JADX INFO: renamed from: vX */
    protected int f253vX;

    /* JADX INFO: renamed from: vY */
    private int f254vY;

    public zzc(DataHolder dataHolder, int i) {
        this.f252tu = (DataHolder) zzab.zzy(dataHolder);
        zzfq(i);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return zzaa.equal(Integer.valueOf(zzcVar.f253vX), Integer.valueOf(this.f253vX)) && zzaa.equal(Integer.valueOf(zzcVar.f254vY), Integer.valueOf(this.f254vY)) && zzcVar.f252tu == this.f252tu;
    }

    protected boolean getBoolean(String str) {
        return this.f252tu.zze(str, this.f253vX, this.f254vY);
    }

    protected byte[] getByteArray(String str) {
        return this.f252tu.zzg(str, this.f253vX, this.f254vY);
    }

    protected float getFloat(String str) {
        return this.f252tu.zzf(str, this.f253vX, this.f254vY);
    }

    protected int getInteger(String str) {
        return this.f252tu.zzc(str, this.f253vX, this.f254vY);
    }

    protected long getLong(String str) {
        return this.f252tu.zzb(str, this.f253vX, this.f254vY);
    }

    protected String getString(String str) {
        return this.f252tu.zzd(str, this.f253vX, this.f254vY);
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.f253vX), Integer.valueOf(this.f254vY), this.f252tu);
    }

    public boolean isDataValid() {
        return !this.f252tu.isClosed();
    }

    protected void zza(String str, CharArrayBuffer charArrayBuffer) {
        this.f252tu.zza(str, this.f253vX, this.f254vY, charArrayBuffer);
    }

    protected int zzarf() {
        return this.f253vX;
    }

    protected void zzfq(int i) {
        zzab.zzbn(i >= 0 && i < this.f252tu.getCount());
        this.f253vX = i;
        this.f254vY = this.f252tu.zzfs(this.f253vX);
    }

    public boolean zzhe(String str) {
        return this.f252tu.zzhe(str);
    }

    protected Uri zzhf(String str) {
        return this.f252tu.zzh(str, this.f253vX, this.f254vY);
    }

    protected boolean zzhg(String str) {
        return this.f252tu.zzi(str, this.f253vX, this.f254vY);
    }
}
