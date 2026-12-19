package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zze();

    /* JADX INFO: renamed from: wi */
    private static final zza f235wi = new zza(new String[0], null) { // from class: com.google.android.gms.common.data.DataHolder.1
        @Override // com.google.android.gms.common.data.DataHolder.zza
        public zza zza(ContentValues contentValues) {
            throw new UnsupportedOperationException("Cannot add data to empty builder");
        }

        @Override // com.google.android.gms.common.data.DataHolder.zza
        public zza zza(HashMap<String, Object> map) {
            throw new UnsupportedOperationException("Cannot add data to empty builder");
        }
    };
    boolean mClosed;
    private final int mVersionCode;

    /* JADX INFO: renamed from: ok */
    private final int f236ok;

    /* JADX INFO: renamed from: wb */
    private final String[] f237wb;

    /* JADX INFO: renamed from: wc */
    Bundle f238wc;

    /* JADX INFO: renamed from: wd */
    private final CursorWindow[] f239wd;

    /* JADX INFO: renamed from: we */
    private final Bundle f240we;

    /* JADX INFO: renamed from: wf */
    int[] f241wf;

    /* JADX INFO: renamed from: wg */
    int f242wg;

    /* JADX INFO: renamed from: wh */
    private boolean f243wh;

    public static class zza {

        /* JADX INFO: renamed from: wb */
        private final String[] f244wb;

        /* JADX INFO: renamed from: wj */
        private final ArrayList<HashMap<String, Object>> f245wj;

        /* JADX INFO: renamed from: wk */
        private final String f246wk;

        /* JADX INFO: renamed from: wl */
        private final HashMap<Object, Integer> f247wl;

        /* JADX INFO: renamed from: wm */
        private boolean f248wm;

        /* JADX INFO: renamed from: wn */
        private String f249wn;

        private zza(String[] strArr, String str) {
            this.f244wb = (String[]) zzab.zzy(strArr);
            this.f245wj = new ArrayList<>();
            this.f246wk = str;
            this.f247wl = new HashMap<>();
            this.f248wm = false;
            this.f249wn = null;
        }

        private int zzb(HashMap<String, Object> map) {
            Object obj;
            if (this.f246wk != null && (obj = map.get(this.f246wk)) != null) {
                Integer num = this.f247wl.get(obj);
                if (num != null) {
                    return num.intValue();
                }
                this.f247wl.put(obj, Integer.valueOf(this.f245wj.size()));
                return -1;
            }
            return -1;
        }

        public zza zza(ContentValues contentValues) {
            com.google.android.gms.common.internal.zzb.zzu(contentValues);
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return zza(map);
        }

        public zza zza(HashMap<String, Object> map) {
            com.google.android.gms.common.internal.zzb.zzu(map);
            int iZzb = zzb(map);
            if (iZzb == -1) {
                this.f245wj.add(map);
            } else {
                this.f245wj.remove(iZzb);
                this.f245wj.add(iZzb, map);
            }
            this.f248wm = false;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder zzfu(int i) {
            return new DataHolder(this, i, (Bundle) null);
        }
    }

    public static class zzb extends RuntimeException {
        public zzb(String str) {
            super(str);
        }
    }

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.mClosed = false;
        this.f243wh = true;
        this.mVersionCode = i;
        this.f237wb = strArr;
        this.f239wd = cursorWindowArr;
        this.f236ok = i2;
        this.f240we = bundle;
    }

    private DataHolder(zza zzaVar, int i, Bundle bundle) {
        this(zzaVar.f244wb, zza(zzaVar, -1), i, bundle);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.mClosed = false;
        this.f243wh = true;
        this.mVersionCode = 1;
        this.f237wb = (String[]) zzab.zzy(strArr);
        this.f239wd = (CursorWindow[]) zzab.zzy(cursorWindowArr);
        this.f236ok = i;
        this.f240we = bundle;
        zzarh();
    }

    public static DataHolder zza(int i, Bundle bundle) {
        return new DataHolder(f235wi, i, bundle);
    }

    private static CursorWindow[] zza(zza zzaVar, int i) {
        int i2;
        boolean z;
        CursorWindow cursorWindow;
        if (zzaVar.f244wb.length == 0) {
            return new CursorWindow[0];
        }
        List listSubList = (i < 0 || i >= zzaVar.f245wj.size()) ? zzaVar.f245wj : zzaVar.f245wj.subList(0, i);
        int size = listSubList.size();
        CursorWindow cursorWindow2 = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow2);
        cursorWindow2.setNumColumns(zzaVar.f244wb.length);
        int i3 = 0;
        boolean z2 = false;
        while (i3 < size) {
            try {
                if (!cursorWindow2.allocRow()) {
                    Log.d("DataHolder", new StringBuilder(72).append("Allocating additional cursor window for large data set (row ").append(i3).append(")").toString());
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i3);
                    cursorWindow2.setNumColumns(zzaVar.f244wb.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) listSubList.get(i3);
                boolean zPutDouble = true;
                for (int i4 = 0; i4 < zzaVar.f244wb.length && zPutDouble; i4++) {
                    String str = zzaVar.f244wb[i4];
                    Object obj = map.get(str);
                    if (obj == null) {
                        zPutDouble = cursorWindow2.putNull(i3, i4);
                    } else if (obj instanceof String) {
                        zPutDouble = cursorWindow2.putString((String) obj, i3, i4);
                    } else if (obj instanceof Long) {
                        zPutDouble = cursorWindow2.putLong(((Long) obj).longValue(), i3, i4);
                    } else if (obj instanceof Integer) {
                        zPutDouble = cursorWindow2.putLong(((Integer) obj).intValue(), i3, i4);
                    } else if (obj instanceof Boolean) {
                        zPutDouble = cursorWindow2.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i3, i4);
                    } else if (obj instanceof byte[]) {
                        zPutDouble = cursorWindow2.putBlob((byte[]) obj, i3, i4);
                    } else if (obj instanceof Double) {
                        zPutDouble = cursorWindow2.putDouble(((Double) obj).doubleValue(), i3, i4);
                    } else {
                        if (!(obj instanceof Float)) {
                            String strValueOf = String.valueOf(obj);
                            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(strValueOf).length()).append("Unsupported object for column ").append(str).append(": ").append(strValueOf).toString());
                        }
                        zPutDouble = cursorWindow2.putDouble(((Float) obj).floatValue(), i3, i4);
                    }
                }
                if (zPutDouble) {
                    i2 = i3;
                    z = false;
                    cursorWindow = cursorWindow2;
                } else {
                    if (z2) {
                        throw new zzb("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                    }
                    Log.d("DataHolder", new StringBuilder(74).append("Couldn't populate window data for row ").append(i3).append(" - allocating new window.").toString());
                    cursorWindow2.freeLastRow();
                    CursorWindow cursorWindow3 = new CursorWindow(false);
                    cursorWindow3.setStartPosition(i3);
                    cursorWindow3.setNumColumns(zzaVar.f244wb.length);
                    arrayList.add(cursorWindow3);
                    i2 = i3 - 1;
                    cursorWindow = cursorWindow3;
                    z = true;
                }
                z2 = z;
                cursorWindow2 = cursorWindow;
                i3 = i2 + 1;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((CursorWindow) arrayList.get(i5)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zza zzb(String[] strArr) {
        return new zza(strArr, null);
    }

    public static DataHolder zzft(int i) {
        return zza(i, (Bundle) null);
    }

    private void zzh(String str, int i) {
        if (this.f238wc == null || !this.f238wc.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "No such column: ".concat(strValueOf) : new String("No such column: "));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i < 0 || i >= this.f242wg) {
            throw new CursorIndexOutOfBoundsException(i, this.f242wg);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                for (int i = 0; i < this.f239wd.length; i++) {
                    this.f239wd[i].close();
                }
            }
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.f243wh && this.f239wd.length > 0 && !isClosed()) {
                close();
                String strValueOf = String.valueOf(toString());
                Log.e("DataBuffer", new StringBuilder(String.valueOf(strValueOf).length() + Opcodes.GETSTATIC).append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ").append(strValueOf).append(")").toString());
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.f242wg;
    }

    public int getStatusCode() {
        return this.f236ok;
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.mClosed;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public void zza(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        zzh(str, i);
        this.f239wd[i2].copyStringToBuffer(i, this.f238wc.getInt(str), charArrayBuffer);
    }

    public Bundle zzarc() {
        return this.f240we;
    }

    public void zzarh() {
        this.f238wc = new Bundle();
        for (int i = 0; i < this.f237wb.length; i++) {
            this.f238wc.putInt(this.f237wb[i], i);
        }
        this.f241wf = new int[this.f239wd.length];
        int numRows = 0;
        for (int i2 = 0; i2 < this.f239wd.length; i2++) {
            this.f241wf[i2] = numRows;
            numRows += this.f239wd[i2].getNumRows() - (numRows - this.f239wd[i2].getStartPosition());
        }
        this.f242wg = numRows;
    }

    String[] zzari() {
        return this.f237wb;
    }

    CursorWindow[] zzarj() {
        return this.f239wd;
    }

    public long zzb(String str, int i, int i2) {
        zzh(str, i);
        return this.f239wd[i2].getLong(i, this.f238wc.getInt(str));
    }

    public int zzc(String str, int i, int i2) {
        zzh(str, i);
        return this.f239wd[i2].getInt(i, this.f238wc.getInt(str));
    }

    public String zzd(String str, int i, int i2) {
        zzh(str, i);
        return this.f239wd[i2].getString(i, this.f238wc.getInt(str));
    }

    public boolean zze(String str, int i, int i2) {
        zzh(str, i);
        return Long.valueOf(this.f239wd[i2].getLong(i, this.f238wc.getInt(str))).longValue() == 1;
    }

    public float zzf(String str, int i, int i2) {
        zzh(str, i);
        return this.f239wd[i2].getFloat(i, this.f238wc.getInt(str));
    }

    public int zzfs(int i) {
        int i2 = 0;
        zzab.zzbn(i >= 0 && i < this.f242wg);
        while (i2 < this.f241wf.length) {
            if (i < this.f241wf[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == this.f241wf.length ? i2 - 1 : i2;
    }

    public byte[] zzg(String str, int i, int i2) {
        zzh(str, i);
        return this.f239wd[i2].getBlob(i, this.f238wc.getInt(str));
    }

    public Uri zzh(String str, int i, int i2) {
        String strZzd = zzd(str, i, i2);
        if (strZzd == null) {
            return null;
        }
        return Uri.parse(strZzd);
    }

    public boolean zzhe(String str) {
        return this.f238wc.containsKey(str);
    }

    public boolean zzi(String str, int i, int i2) {
        zzh(str, i);
        return this.f239wd[i2].isNull(i, this.f238wc.getInt(str));
    }
}
