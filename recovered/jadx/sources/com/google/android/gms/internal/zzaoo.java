package com.google.android.gms.internal;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class zzaoo implements Closeable, Flushable {
    private static final String[] bhA = new String[128];
    private static final String[] bhB;
    private boolean bdS;
    private boolean bdT;
    private String bhC;
    private String bhD;
    private boolean bhd;
    private int[] bhl = new int[32];
    private int bhm = 0;
    private final Writer out;
    private String separator;

    static {
        for (int i = 0; i <= 31; i++) {
            bhA[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        bhA[34] = "\\\"";
        bhA[92] = "\\\\";
        bhA[9] = "\\t";
        bhA[8] = "\\b";
        bhA[10] = "\\n";
        bhA[13] = "\\r";
        bhA[12] = "\\f";
        bhB = (String[]) bhA.clone();
        bhB[60] = "\\u003c";
        bhB[62] = "\\u003e";
        bhB[38] = "\\u0026";
        bhB[61] = "\\u003d";
        bhB[39] = "\\u0027";
    }

    public zzaoo(Writer writer) {
        zzafl(6);
        this.separator = ":";
        this.bdS = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.out = writer;
    }

    /* JADX INFO: renamed from: A */
    private void m137A() throws IOException {
        if (this.bhD != null) {
            m139C();
            zztv(this.bhD);
            this.bhD = null;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m138B() throws IOException {
        if (this.bhC == null) {
            return;
        }
        this.out.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        int i = this.bhm;
        for (int i2 = 1; i2 < i; i2++) {
            this.out.write(this.bhC);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m139C() throws IOException {
        int iM140z = m140z();
        if (iM140z == 5) {
            this.out.write(44);
        } else if (iM140z != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m138B();
        zzafn(4);
    }

    /* JADX INFO: renamed from: z */
    private int m140z() {
        if (this.bhm == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.bhl[this.bhm - 1];
    }

    private void zzafl(int i) {
        if (this.bhm == this.bhl.length) {
            int[] iArr = new int[this.bhm * 2];
            System.arraycopy(this.bhl, 0, iArr, 0, this.bhm);
            this.bhl = iArr;
        }
        int[] iArr2 = this.bhl;
        int i2 = this.bhm;
        this.bhm = i2 + 1;
        iArr2[i2] = i;
    }

    private void zzafn(int i) {
        this.bhl[this.bhm - 1] = i;
    }

    private zzaoo zzc(int i, int i2, String str) throws IOException {
        int iM140z = m140z();
        if (iM140z != i2 && iM140z != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.bhD != null) {
            String strValueOf = String.valueOf(this.bhD);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Dangling name: ".concat(strValueOf) : new String("Dangling name: "));
        }
        this.bhm--;
        if (iM140z == i2) {
            m138B();
        }
        this.out.write(str);
        return this;
    }

    private void zzde(boolean z) throws IOException {
        switch (m140z()) {
            case 1:
                zzafn(2);
                m138B();
                return;
            case 2:
                this.out.append(',');
                m138B();
                return;
            case 3:
            case 5:
            default:
                throw new IllegalStateException("Nesting problem.");
            case 4:
                this.out.append((CharSequence) this.separator);
                zzafn(5);
                return;
            case 6:
                break;
            case 7:
                if (!this.bhd) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
                break;
        }
        if (!this.bhd && !z) {
            throw new IllegalStateException("JSON must start with an array or an object.");
        }
        zzafn(7);
    }

    private zzaoo zzq(int i, String str) throws IOException {
        zzde(true);
        zzafl(i);
        this.out.write(str);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    private void zztv(String str) throws IOException {
        String str2;
        int i = 0;
        String[] strArr = this.bdT ? bhB : bhA;
        this.out.write("\"");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.out.write(str, i, i2 - i);
                    }
                    this.out.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.out.write(str, i, i2 - i);
                }
                this.out.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.out.write(str, i, length - i);
        }
        this.out.write("\"");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int i = this.bhm;
        if (i > 1 || (i == 1 && this.bhl[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.bhm = 0;
    }

    public void flush() throws IOException {
        if (this.bhm == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.out.flush();
    }

    /* JADX INFO: renamed from: h */
    public zzaoo mo121h() throws IOException {
        m137A();
        return zzq(1, "[");
    }

    /* JADX INFO: renamed from: i */
    public zzaoo mo122i() throws IOException {
        return zzc(1, 2, "]");
    }

    public boolean isLenient() {
        return this.bhd;
    }

    /* JADX INFO: renamed from: j */
    public zzaoo mo123j() throws IOException {
        m137A();
        return zzq(3, "{");
    }

    /* JADX INFO: renamed from: k */
    public zzaoo mo124k() throws IOException {
        return zzc(3, 5, "}");
    }

    /* JADX INFO: renamed from: l */
    public zzaoo mo125l() throws IOException {
        if (this.bhD == null) {
            zzde(false);
            this.out.write("null");
        } else if (this.bdS) {
            m137A();
            zzde(false);
            this.out.write("null");
        } else {
            this.bhD = null;
        }
        return this;
    }

    public final void setIndent(String str) {
        if (str.length() == 0) {
            this.bhC = null;
            this.separator = ":";
        } else {
            this.bhC = str;
            this.separator = ": ";
        }
    }

    public final void setLenient(boolean z) {
        this.bhd = z;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m141x() {
        return this.bdT;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m142y() {
        return this.bdS;
    }

    public zzaoo zza(Number number) throws IOException {
        if (number == null) {
            return mo125l();
        }
        m137A();
        String string = number.toString();
        if (!this.bhd && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            String strValueOf = String.valueOf(number);
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 39).append("Numeric values must be finite, but was ").append(strValueOf).toString());
        }
        zzde(false);
        this.out.append((CharSequence) string);
        return this;
    }

    public zzaoo zzcr(long j) throws IOException {
        m137A();
        zzde(false);
        this.out.write(Long.toString(j));
        return this;
    }

    public zzaoo zzda(boolean z) throws IOException {
        m137A();
        zzde(false);
        this.out.write(z ? "true" : "false");
        return this;
    }

    public final void zzdc(boolean z) {
        this.bdT = z;
    }

    public final void zzdd(boolean z) {
        this.bdS = z;
    }

    public zzaoo zztr(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.bhD != null) {
            throw new IllegalStateException();
        }
        if (this.bhm == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.bhD = str;
        return this;
    }

    public zzaoo zzts(String str) throws IOException {
        if (str == null) {
            return mo125l();
        }
        m137A();
        zzde(false);
        zztv(str);
        return this;
    }
}
