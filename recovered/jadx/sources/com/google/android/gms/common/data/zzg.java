package com.google.android.gms.common.data;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class zzg<T> extends zzb<T> {

    /* JADX INFO: renamed from: wq */
    private T f259wq;

    public zzg(DataBuffer<T> dataBuffer) {
        super(dataBuffer);
    }

    @Override // com.google.android.gms.common.data.zzb, java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException(new StringBuilder(46).append("Cannot advance the iterator beyond ").append(this.f251vV).toString());
        }
        this.f251vV++;
        if (this.f251vV == 0) {
            this.f259wq = this.f250vU.get(0);
            if (!(this.f259wq instanceof zzc)) {
                String strValueOf = String.valueOf(this.f259wq.getClass());
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 44).append("DataBuffer reference of type ").append(strValueOf).append(" is not movable").toString());
            }
        } else {
            ((zzc) this.f259wq).zzfq(this.f251vV);
        }
        return this.f259wq;
    }
}
