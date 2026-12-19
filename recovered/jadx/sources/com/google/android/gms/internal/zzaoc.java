package com.google.android.gms.internal;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzaoc extends zzaom {
    private final List<Object> bfB;
    private static final Reader bfz = new Reader() { // from class: com.google.android.gms.internal.zzaoc.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object bfA = new Object();

    public zzaoc(zzamv zzamvVar) {
        super(bfz);
        this.bfB = new ArrayList();
        this.bfB.add(zzamvVar);
    }

    /* JADX INFO: renamed from: c */
    private Object m115c() {
        return this.bfB.get(this.bfB.size() - 1);
    }

    /* JADX INFO: renamed from: d */
    private Object m116d() {
        return this.bfB.remove(this.bfB.size() - 1);
    }

    private void zza(zzaon zzaonVar) throws IOException {
        if (mo117b() != zzaonVar) {
            String strValueOf = String.valueOf(zzaonVar);
            String strValueOf2 = String.valueOf(mo117b());
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
        }
    }

    @Override // com.google.android.gms.internal.zzaom
    /* JADX INFO: renamed from: b */
    public zzaon mo117b() throws IOException {
        if (this.bfB.isEmpty()) {
            return zzaon.END_DOCUMENT;
        }
        Object objM115c = m115c();
        if (objM115c instanceof Iterator) {
            boolean z = this.bfB.get(this.bfB.size() - 2) instanceof zzamy;
            Iterator it = (Iterator) objM115c;
            if (!it.hasNext()) {
                return z ? zzaon.END_OBJECT : zzaon.END_ARRAY;
            }
            if (z) {
                return zzaon.NAME;
            }
            this.bfB.add(it.next());
            return mo117b();
        }
        if (objM115c instanceof zzamy) {
            return zzaon.BEGIN_OBJECT;
        }
        if (objM115c instanceof zzams) {
            return zzaon.BEGIN_ARRAY;
        }
        if (!(objM115c instanceof zzanb)) {
            if (objM115c instanceof zzamx) {
                return zzaon.NULL;
            }
            if (objM115c == bfA) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        zzanb zzanbVar = (zzanb) objM115c;
        if (zzanbVar.zzczq()) {
            return zzaon.STRING;
        }
        if (zzanbVar.zzczo()) {
            return zzaon.BOOLEAN;
        }
        if (zzanbVar.zzczp()) {
            return zzaon.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // com.google.android.gms.internal.zzaom
    public void beginArray() throws IOException {
        zza(zzaon.BEGIN_ARRAY);
        this.bfB.add(((zzams) m115c()).iterator());
    }

    @Override // com.google.android.gms.internal.zzaom
    public void beginObject() throws IOException {
        zza(zzaon.BEGIN_OBJECT);
        this.bfB.add(((zzamy) m115c()).entrySet().iterator());
    }

    @Override // com.google.android.gms.internal.zzaom, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.bfB.clear();
        this.bfB.add(bfA);
    }

    /* JADX INFO: renamed from: e */
    public void m118e() throws IOException {
        zza(zzaon.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m115c()).next();
        this.bfB.add(entry.getValue());
        this.bfB.add(new zzanb((String) entry.getKey()));
    }

    @Override // com.google.android.gms.internal.zzaom
    public void endArray() throws IOException {
        zza(zzaon.END_ARRAY);
        m116d();
        m116d();
    }

    @Override // com.google.android.gms.internal.zzaom
    public void endObject() throws IOException {
        zza(zzaon.END_OBJECT);
        m116d();
        m116d();
    }

    @Override // com.google.android.gms.internal.zzaom
    public boolean hasNext() throws IOException {
        zzaon zzaonVarMo117b = mo117b();
        return (zzaonVarMo117b == zzaon.END_OBJECT || zzaonVarMo117b == zzaon.END_ARRAY) ? false : true;
    }

    @Override // com.google.android.gms.internal.zzaom
    public boolean nextBoolean() throws IOException {
        zza(zzaon.BOOLEAN);
        return ((zzanb) m116d()).getAsBoolean();
    }

    @Override // com.google.android.gms.internal.zzaom
    public double nextDouble() throws IOException {
        zzaon zzaonVarMo117b = mo117b();
        if (zzaonVarMo117b != zzaon.NUMBER && zzaonVarMo117b != zzaon.STRING) {
            String strValueOf = String.valueOf(zzaon.NUMBER);
            String strValueOf2 = String.valueOf(zzaonVarMo117b);
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
        }
        double asDouble = ((zzanb) m115c()).getAsDouble();
        if (!isLenient() && (Double.isNaN(asDouble) || Double.isInfinite(asDouble))) {
            throw new NumberFormatException(new StringBuilder(57).append("JSON forbids NaN and infinities: ").append(asDouble).toString());
        }
        m116d();
        return asDouble;
    }

    @Override // com.google.android.gms.internal.zzaom
    public int nextInt() throws IOException {
        zzaon zzaonVarMo117b = mo117b();
        if (zzaonVarMo117b == zzaon.NUMBER || zzaonVarMo117b == zzaon.STRING) {
            int asInt = ((zzanb) m115c()).getAsInt();
            m116d();
            return asInt;
        }
        String strValueOf = String.valueOf(zzaon.NUMBER);
        String strValueOf2 = String.valueOf(zzaonVarMo117b);
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
    }

    @Override // com.google.android.gms.internal.zzaom
    public long nextLong() throws IOException {
        zzaon zzaonVarMo117b = mo117b();
        if (zzaonVarMo117b == zzaon.NUMBER || zzaonVarMo117b == zzaon.STRING) {
            long asLong = ((zzanb) m115c()).getAsLong();
            m116d();
            return asLong;
        }
        String strValueOf = String.valueOf(zzaon.NUMBER);
        String strValueOf2 = String.valueOf(zzaonVarMo117b);
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
    }

    @Override // com.google.android.gms.internal.zzaom
    public String nextName() throws IOException {
        zza(zzaon.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m115c()).next();
        this.bfB.add(entry.getValue());
        return (String) entry.getKey();
    }

    @Override // com.google.android.gms.internal.zzaom
    public void nextNull() throws IOException {
        zza(zzaon.NULL);
        m116d();
    }

    @Override // com.google.android.gms.internal.zzaom
    public String nextString() throws IOException {
        zzaon zzaonVarMo117b = mo117b();
        if (zzaonVarMo117b == zzaon.STRING || zzaonVarMo117b == zzaon.NUMBER) {
            return ((zzanb) m116d()).zzczf();
        }
        String strValueOf = String.valueOf(zzaon.STRING);
        String strValueOf2 = String.valueOf(zzaonVarMo117b);
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
    }

    @Override // com.google.android.gms.internal.zzaom
    public void skipValue() throws IOException {
        if (mo117b() == zzaon.NAME) {
            nextName();
        } else {
            m116d();
        }
    }

    @Override // com.google.android.gms.internal.zzaom
    public String toString() {
        return getClass().getSimpleName();
    }
}
