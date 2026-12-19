package com.google.android.gms.common.data;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzf<T> extends AbstractDataBuffer<T> {

    /* JADX INFO: renamed from: wo */
    private boolean f257wo;

    /* JADX INFO: renamed from: wp */
    private ArrayList<Integer> f258wp;

    protected zzf(DataHolder dataHolder) {
        super(dataHolder);
        this.f257wo = false;
    }

    private void zzarl() {
        synchronized (this) {
            if (!this.f257wo) {
                int count = this.f229tu.getCount();
                this.f258wp = new ArrayList<>();
                if (count > 0) {
                    this.f258wp.add(0);
                    String strZzark = zzark();
                    String strZzd = this.f229tu.zzd(strZzark, 0, this.f229tu.zzfs(0));
                    int i = 1;
                    while (i < count) {
                        int iZzfs = this.f229tu.zzfs(i);
                        String strZzd2 = this.f229tu.zzd(strZzark, i, iZzfs);
                        if (strZzd2 == null) {
                            throw new NullPointerException(new StringBuilder(String.valueOf(strZzark).length() + 78).append("Missing value for markerColumn: ").append(strZzark).append(", at row: ").append(i).append(", for window: ").append(iZzfs).toString());
                        }
                        if (strZzd2.equals(strZzd)) {
                            strZzd2 = strZzd;
                        } else {
                            this.f258wp.add(Integer.valueOf(i));
                        }
                        i++;
                        strZzd = strZzd2;
                    }
                }
                this.f257wo = true;
            }
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final T get(int i) {
        zzarl();
        return zzl(zzfw(i), zzfx(i));
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        zzarl();
        return this.f258wp.size();
    }

    protected abstract String zzark();

    protected String zzarm() {
        return null;
    }

    int zzfw(int i) {
        if (i < 0 || i >= this.f258wp.size()) {
            throw new IllegalArgumentException(new StringBuilder(53).append("Position ").append(i).append(" is out of bounds for this buffer").toString());
        }
        return this.f258wp.get(i).intValue();
    }

    protected int zzfx(int i) {
        if (i < 0 || i == this.f258wp.size()) {
            return 0;
        }
        int count = i == this.f258wp.size() + (-1) ? this.f229tu.getCount() - this.f258wp.get(i).intValue() : this.f258wp.get(i + 1).intValue() - this.f258wp.get(i).intValue();
        if (count != 1) {
            return count;
        }
        int iZzfw = zzfw(i);
        int iZzfs = this.f229tu.zzfs(iZzfw);
        String strZzarm = zzarm();
        if (strZzarm == null || this.f229tu.zzd(strZzarm, iZzfw, iZzfs) != null) {
            return count;
        }
        return 0;
    }

    protected abstract T zzl(int i, int i2);
}
