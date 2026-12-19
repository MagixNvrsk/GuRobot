package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.zzab;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class zzb<T> implements Iterator<T> {

    /* JADX INFO: renamed from: vU */
    protected final DataBuffer<T> f250vU;

    /* JADX INFO: renamed from: vV */
    protected int f251vV = -1;

    public zzb(DataBuffer<T> dataBuffer) {
        this.f250vU = (DataBuffer) zzab.zzy(dataBuffer);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f251vV < this.f250vU.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException(new StringBuilder(46).append("Cannot advance the iterator beyond ").append(this.f251vV).toString());
        }
        DataBuffer<T> dataBuffer = this.f250vU;
        int i = this.f251vV + 1;
        this.f251vV = i;
        return dataBuffer.get(i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
