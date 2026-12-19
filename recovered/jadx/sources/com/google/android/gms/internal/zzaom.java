package com.google.android.gms.internal;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public class zzaom implements Closeable {
    private static final char[] bhc = ")]}'\n".toCharArray();
    private long bhi;
    private int bhj;
    private String bhk;
    private int bhm;
    private String[] bhn;
    private int[] bho;

    /* JADX INFO: renamed from: in */
    private final Reader f639in;
    private boolean bhd = false;
    private final char[] bhe = new char[1024];
    private int pos = 0;
    private int limit = 0;
    private int bhf = 0;
    private int bhg = 0;
    private int bhh = 0;
    private int[] bhl = new int[32];

    static {
        zzanr.beV = new zzanr() { // from class: com.google.android.gms.internal.zzaom.1
            @Override // com.google.android.gms.internal.zzanr
            public void zzi(zzaom zzaomVar) throws IOException {
                if (zzaomVar instanceof zzaoc) {
                    ((zzaoc) zzaomVar).m118e();
                    return;
                }
                int iM128o = zzaomVar.bhh;
                if (iM128o == 0) {
                    iM128o = zzaomVar.m128o();
                }
                if (iM128o == 13) {
                    zzaomVar.bhh = 9;
                    return;
                }
                if (iM128o == 12) {
                    zzaomVar.bhh = 8;
                    return;
                }
                if (iM128o == 14) {
                    zzaomVar.bhh = 10;
                    return;
                }
                String strValueOf = String.valueOf(zzaomVar.mo117b());
                int lineNumber = zzaomVar.getLineNumber();
                int columnNumber = zzaomVar.getColumnNumber();
                String path = zzaomVar.getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 70 + String.valueOf(path).length()).append("Expected a name but was ").append(strValueOf).append(" ").append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
        };
    }

    public zzaom(Reader reader) {
        this.bhm = 0;
        int[] iArr = this.bhl;
        int i = this.bhm;
        this.bhm = i + 1;
        iArr[i] = 6;
        this.bhn = new String[32];
        this.bho = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f639in = reader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getColumnNumber() {
        return (this.pos - this.bhg) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLineNumber() {
        return this.bhf + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public int m128o() throws IOException {
        int i = this.bhl[this.bhm - 1];
        if (i == 1) {
            this.bhl[this.bhm - 1] = 2;
        } else if (i == 2) {
            switch (zzdb(true)) {
                case 44:
                    break;
                case 59:
                    m133t();
                    break;
                case 93:
                    this.bhh = 4;
                    return 4;
                default:
                    throw zztu("Unterminated array");
            }
        } else {
            if (i == 3 || i == 5) {
                this.bhl[this.bhm - 1] = 4;
                if (i == 5) {
                    switch (zzdb(true)) {
                        case 44:
                            break;
                        case 59:
                            m133t();
                            break;
                        case 125:
                            this.bhh = 2;
                            return 2;
                        default:
                            throw zztu("Unterminated object");
                    }
                }
                int iZzdb = zzdb(true);
                switch (iZzdb) {
                    case 34:
                        this.bhh = 13;
                        return 13;
                    case 39:
                        m133t();
                        this.bhh = 12;
                        return 12;
                    case 125:
                        if (i == 5) {
                            throw zztu("Expected name");
                        }
                        this.bhh = 2;
                        return 2;
                    default:
                        m133t();
                        this.pos--;
                        if (!zze((char) iZzdb)) {
                            throw zztu("Expected name");
                        }
                        this.bhh = 14;
                        return 14;
                }
            }
            if (i == 4) {
                this.bhl[this.bhm - 1] = 5;
                switch (zzdb(true)) {
                    case 58:
                        break;
                    case 59:
                    case 60:
                    default:
                        throw zztu("Expected ':'");
                    case 61:
                        m133t();
                        if ((this.pos < this.limit || zzafm(1)) && this.bhe[this.pos] == '>') {
                            this.pos++;
                        }
                        break;
                }
            } else if (i == 6) {
                if (this.bhd) {
                    m136w();
                }
                this.bhl[this.bhm - 1] = 7;
            } else if (i == 7) {
                if (zzdb(false) == -1) {
                    this.bhh = 17;
                    return 17;
                }
                m133t();
                this.pos--;
            } else if (i == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        switch (zzdb(true)) {
            case 34:
                if (this.bhm == 1) {
                    m133t();
                }
                this.bhh = 9;
                return 9;
            case 39:
                m133t();
                this.bhh = 8;
                return 8;
            case 44:
            case 59:
                break;
            case 91:
                this.bhh = 3;
                return 3;
            case 93:
                if (i == 1) {
                    this.bhh = 4;
                    return 4;
                }
                break;
            case 123:
                this.bhh = 1;
                return 1;
            default:
                this.pos--;
                if (this.bhm == 1) {
                    m133t();
                }
                int iM129p = m129p();
                if (iM129p != 0) {
                    return iM129p;
                }
                int iM130q = m130q();
                if (iM130q != 0) {
                    return iM130q;
                }
                if (!zze(this.bhe[this.pos])) {
                    throw zztu("Expected value");
                }
                m133t();
                this.bhh = 10;
                return 10;
        }
        if (i != 1 && i != 2) {
            throw zztu("Unexpected value");
        }
        m133t();
        this.pos--;
        this.bhh = 7;
        return 7;
    }

    /* JADX INFO: renamed from: p */
    private int m129p() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.bhe[this.pos];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.pos + i2 >= this.limit && !zzafm(i2 + 1)) {
                return 0;
            }
            char c2 = this.bhe[this.pos + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || zzafm(length + 1)) && zze(this.bhe[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.bhh = i;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:90:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0089 A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    private int m130q() throws IOException {
        char c;
        char c2;
        boolean z;
        boolean z2;
        char[] cArr = this.bhe;
        int i = this.pos;
        long j = 0;
        boolean z3 = false;
        boolean z4 = true;
        char c3 = 0;
        int i2 = 0;
        int i3 = this.limit;
        int i4 = i;
        while (true) {
            if (i4 + i2 != i3) {
                c = cArr[i4 + i2];
                switch (c) {
                    case '+':
                        if (c3 == 5) {
                            return 0;
                        }
                        c2 = 6;
                        z = z4;
                        z2 = z3;
                        continue;
                        continue;
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                        break;
                    case '-':
                        if (c3 == 0) {
                            c2 = 1;
                            boolean z5 = z4;
                            z2 = true;
                            z = z5;
                            continue;
                            continue;
                        } else {
                            if (c3 == 5) {
                                return 0;
                            }
                            c2 = 6;
                            z = z4;
                            z2 = z3;
                        }
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                    case '.':
                        if (c3 == 2) {
                            return 0;
                        }
                        c2 = 3;
                        z = z4;
                        z2 = z3;
                        continue;
                        continue;
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                        break;
                    case 'E':
                    case 'e':
                        if (c3 == 2 && c3 != 4) {
                            return 0;
                        }
                        c2 = 5;
                        z = z4;
                        z2 = z3;
                        continue;
                        continue;
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                        break;
                    default:
                        if (c < '0' && c <= '9') {
                            if (c3 == 1 || c3 == 0) {
                                j = -(c - '0');
                                c2 = 2;
                                z = z4;
                                z2 = z3;
                            } else if (c3 == 2) {
                                if (j == 0) {
                                    return 0;
                                }
                                long j2 = (10 * j) - ((long) (c - '0'));
                                boolean z6 = (j > -922337203685477580L || (j == -922337203685477580L && j2 < j)) & z4;
                                z2 = z3;
                                j = j2;
                                char c4 = c3;
                                z = z6;
                                c2 = c4;
                            } else if (c3 == 3) {
                                c2 = 4;
                                z = z4;
                                z2 = z3;
                            } else if (c3 == 5 || c3 == 6) {
                                c2 = 7;
                                z = z4;
                                z2 = z3;
                            } else {
                                c2 = c3;
                                z = z4;
                                z2 = z3;
                            }
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                        } else if (zze(c)) {
                            return 0;
                        }
                        break;
                }
            } else {
                if (i2 == cArr.length) {
                    return 0;
                }
                if (zzafm(i2 + 1)) {
                    i4 = this.pos;
                    i3 = this.limit;
                    c = cArr[i4 + i2];
                    switch (c) {
                        case '+':
                            if (c3 == 5) {
                                return 0;
                            }
                            c2 = 6;
                            z = z4;
                            z2 = z3;
                            continue;
                            continue;
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                            break;
                        case '-':
                            if (c3 == 0) {
                                c2 = 1;
                                boolean z7 = z4;
                                z2 = true;
                                z = z7;
                                continue;
                                continue;
                            } else {
                                if (c3 == 5) {
                                    return 0;
                                }
                                c2 = 6;
                                z = z4;
                                z2 = z3;
                            }
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                        case '.':
                            if (c3 == 2) {
                                return 0;
                            }
                            c2 = 3;
                            z = z4;
                            z2 = z3;
                            continue;
                            continue;
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                            break;
                        case 'E':
                        case 'e':
                            if (c3 == 2) {
                            }
                            c2 = 5;
                            z = z4;
                            z2 = z3;
                            continue;
                            continue;
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                        default:
                            if (c < '0') {
                            }
                            if (zze(c)) {
                                return 0;
                            }
                            break;
                    }
                }
            }
        }
        if (c3 == 2 && z4 && (j != Long.MIN_VALUE || z3)) {
            if (!z3) {
                j = -j;
            }
            this.bhi = j;
            this.pos += i2;
            this.bhh = 15;
            return 15;
        }
        if (c3 != 2 && c3 != 4 && c3 != 7) {
            return 0;
        }
        this.bhj = i2;
        this.bhh = 16;
        return 16;
    }

    /* JADX INFO: renamed from: r */
    private String m131r() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            if (this.pos + i < this.limit) {
                switch (this.bhe[this.pos + i]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case '{':
                    case '}':
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        m133t();
                        break;
                    default:
                        i++;
                        continue;
                }
            } else if (i >= this.bhe.length) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(this.bhe, this.pos, i);
                this.pos = i + this.pos;
                if (zzafm(1)) {
                    i = 0;
                } else {
                    i = 0;
                }
            } else if (zzafm(i + 1)) {
            }
        }
        if (sb == null) {
            string = new String(this.bhe, this.pos, i);
        } else {
            sb.append(this.bhe, this.pos, i);
            string = sb.toString();
        }
        this.pos = i + this.pos;
        return string;
    }

    /* JADX INFO: renamed from: s */
    private void m132s() throws IOException {
        do {
            int i = 0;
            while (this.pos + i < this.limit) {
                switch (this.bhe[this.pos + i]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case '{':
                    case '}':
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        m133t();
                        break;
                    default:
                        i++;
                        break;
                }
                this.pos = i + this.pos;
                return;
            }
            this.pos = i + this.pos;
        } while (zzafm(1));
    }

    /* JADX INFO: renamed from: t */
    private void m133t() throws IOException {
        if (!this.bhd) {
            throw zztu("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: u */
    private void m134u() throws IOException {
        char c;
        do {
            if (this.pos >= this.limit && !zzafm(1)) {
                return;
            }
            char[] cArr = this.bhe;
            int i = this.pos;
            this.pos = i + 1;
            c = cArr[i];
            if (c == '\n') {
                this.bhf++;
                this.bhg = this.pos;
                return;
            }
        } while (c != '\r');
    }

    /* JADX INFO: renamed from: v */
    private char m135v() throws IOException {
        int i;
        if (this.pos == this.limit && !zzafm(1)) {
            throw zztu("Unterminated escape sequence");
        }
        char[] cArr = this.bhe;
        int i2 = this.pos;
        this.pos = i2 + 1;
        char c = cArr[i2];
        switch (c) {
            case '\n':
                this.bhf++;
                this.bhg = this.pos;
                return c;
            case 'b':
                return '\b';
            case 'f':
                return '\f';
            case 'n':
                return '\n';
            case 'r':
                return '\r';
            case 't':
                return '\t';
            case 'u':
                if (this.pos + 4 > this.limit && !zzafm(4)) {
                    throw zztu("Unterminated escape sequence");
                }
                int i3 = this.pos;
                int i4 = i3 + 4;
                char c2 = 0;
                for (int i5 = i3; i5 < i4; i5++) {
                    char c3 = this.bhe[i5];
                    char c4 = (char) (c2 << 4);
                    if (c3 >= '0' && c3 <= '9') {
                        i = c3 - '0';
                    } else if (c3 >= 'a' && c3 <= 'f') {
                        i = (c3 - 'a') + 10;
                    } else {
                        if (c3 < 'A' || c3 > 'F') {
                            String strValueOf = String.valueOf(new String(this.bhe, this.pos, 4));
                            throw new NumberFormatException(strValueOf.length() != 0 ? "\\u".concat(strValueOf) : new String("\\u"));
                        }
                        i = (c3 - 'A') + 10;
                    }
                    c2 = (char) (c4 + i);
                }
                this.pos += 4;
                return c2;
            default:
                return c;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m136w() throws IOException {
        zzdb(true);
        this.pos--;
        if (this.pos + bhc.length <= this.limit || zzafm(bhc.length)) {
            for (int i = 0; i < bhc.length; i++) {
                if (this.bhe[this.pos + i] != bhc[i]) {
                    return;
                }
            }
            this.pos += bhc.length;
        }
    }

    private void zzafl(int i) {
        if (this.bhm == this.bhl.length) {
            int[] iArr = new int[this.bhm * 2];
            int[] iArr2 = new int[this.bhm * 2];
            String[] strArr = new String[this.bhm * 2];
            System.arraycopy(this.bhl, 0, iArr, 0, this.bhm);
            System.arraycopy(this.bho, 0, iArr2, 0, this.bhm);
            System.arraycopy(this.bhn, 0, strArr, 0, this.bhm);
            this.bhl = iArr;
            this.bho = iArr2;
            this.bhn = strArr;
        }
        int[] iArr3 = this.bhl;
        int i2 = this.bhm;
        this.bhm = i2 + 1;
        iArr3[i2] = i;
    }

    private boolean zzafm(int i) throws IOException {
        char[] cArr = this.bhe;
        this.bhg -= this.pos;
        if (this.limit != this.pos) {
            this.limit -= this.pos;
            System.arraycopy(cArr, this.pos, cArr, 0, this.limit);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            int i2 = this.f639in.read(cArr, this.limit, cArr.length - this.limit);
            if (i2 == -1) {
                return false;
            }
            this.limit = i2 + this.limit;
            if (this.bhf == 0 && this.bhg == 0 && this.limit > 0 && cArr[0] == 65279) {
                this.pos++;
                this.bhg++;
                i++;
            }
        } while (this.limit < i);
        return true;
    }

    private int zzdb(boolean z) throws IOException {
        char[] cArr = this.bhe;
        int i = this.pos;
        int i2 = this.limit;
        while (true) {
            if (i == i2) {
                this.pos = i;
                if (!zzafm(1)) {
                    if (!z) {
                        return -1;
                    }
                    String strValueOf = String.valueOf("End of input at line ");
                    throw new EOFException(new StringBuilder(String.valueOf(strValueOf).length() + 30).append(strValueOf).append(getLineNumber()).append(" column ").append(getColumnNumber()).toString());
                }
                i = this.pos;
                i2 = this.limit;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.bhf++;
                this.bhg = i3;
                i = i3;
            } else if (c == ' ' || c == '\r') {
                i = i3;
            } else if (c == '\t') {
                i = i3;
            } else if (c == '/') {
                this.pos = i3;
                if (i3 == i2) {
                    this.pos--;
                    boolean zZzafm = zzafm(2);
                    this.pos++;
                    if (!zZzafm) {
                        return c;
                    }
                }
                m133t();
                switch (cArr[this.pos]) {
                    case '*':
                        this.pos++;
                        if (!zztt("*/")) {
                            throw zztu("Unterminated comment");
                        }
                        i = this.pos + 2;
                        i2 = this.limit;
                        break;
                        break;
                    case '/':
                        this.pos++;
                        m134u();
                        i = this.pos;
                        i2 = this.limit;
                        break;
                    default:
                        return c;
                }
            } else {
                if (c != '#') {
                    this.pos = i3;
                    return c;
                }
                this.pos = i3;
                m133t();
                m134u();
                i = this.pos;
                i2 = this.limit;
            }
        }
    }

    private boolean zze(char c) throws IOException {
        switch (c) {
            case '#':
            case '/':
            case ';':
            case '=':
            case '\\':
                m133t();
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
            case ',':
            case ':':
            case '[':
            case ']':
            case '{':
            case '}':
                return false;
            default:
                return true;
        }
    }

    private String zzf(char c) throws IOException {
        char[] cArr = this.bhe;
        StringBuilder sb = new StringBuilder();
        do {
            int i = this.pos;
            int i2 = this.limit;
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char c2 = cArr[i3];
                if (c2 == c) {
                    this.pos = i4;
                    sb.append(cArr, i, (i4 - i) - 1);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    this.pos = i4;
                    sb.append(cArr, i, (i4 - i) - 1);
                    sb.append(m135v());
                    i = this.pos;
                    i2 = this.limit;
                    i4 = i;
                } else if (c2 == '\n') {
                    this.bhf++;
                    this.bhg = i4;
                }
                i3 = i4;
            }
            sb.append(cArr, i, i3 - i);
            this.pos = i3;
        } while (zzafm(1));
        throw zztu("Unterminated string");
    }

    private void zzg(char c) throws IOException {
        char[] cArr = this.bhe;
        do {
            int i = this.pos;
            int i2 = this.limit;
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char c2 = cArr[i3];
                if (c2 == c) {
                    this.pos = i4;
                    return;
                }
                if (c2 == '\\') {
                    this.pos = i4;
                    m135v();
                    i4 = this.pos;
                    i2 = this.limit;
                } else if (c2 == '\n') {
                    this.bhf++;
                    this.bhg = i4;
                }
                i3 = i4;
            }
            this.pos = i3;
        } while (zzafm(1));
        throw zztu("Unterminated string");
    }

    private boolean zztt(String str) throws IOException {
        while (true) {
            if (this.pos + str.length() > this.limit && !zzafm(str.length())) {
                return false;
            }
            if (this.bhe[this.pos] != '\n') {
                for (int i = 0; i < str.length(); i++) {
                    if (this.bhe[this.pos + i] == str.charAt(i)) {
                    }
                }
                return true;
            }
            this.bhf++;
            this.bhg = this.pos + 1;
            this.pos++;
        }
    }

    private IOException zztu(String str) throws IOException {
        int lineNumber = getLineNumber();
        int columnNumber = getColumnNumber();
        String path = getPath();
        throw new zzaop(new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(path).length()).append(str).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
    }

    /* JADX INFO: renamed from: b */
    public zzaon mo117b() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        switch (iM128o) {
            case 1:
                return zzaon.BEGIN_OBJECT;
            case 2:
                return zzaon.END_OBJECT;
            case 3:
                return zzaon.BEGIN_ARRAY;
            case 4:
                return zzaon.END_ARRAY;
            case 5:
            case 6:
                return zzaon.BOOLEAN;
            case 7:
                return zzaon.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return zzaon.STRING;
            case 12:
            case 13:
            case 14:
                return zzaon.NAME;
            case 15:
            case 16:
                return zzaon.NUMBER;
            case 17:
                return zzaon.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public void beginArray() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 3) {
            zzafl(1);
            this.bho[this.bhm - 1] = 0;
            this.bhh = 0;
        } else {
            String strValueOf = String.valueOf(mo117b());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 74 + String.valueOf(path).length()).append("Expected BEGIN_ARRAY but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
    }

    public void beginObject() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 1) {
            zzafl(3);
            this.bhh = 0;
        } else {
            String strValueOf = String.valueOf(mo117b());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 75 + String.valueOf(path).length()).append("Expected BEGIN_OBJECT but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.bhh = 0;
        this.bhl[0] = 8;
        this.bhm = 1;
        this.f639in.close();
    }

    public void endArray() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o != 4) {
            String strValueOf = String.valueOf(mo117b());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 72 + String.valueOf(path).length()).append("Expected END_ARRAY but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
        this.bhm--;
        int[] iArr = this.bho;
        int i = this.bhm - 1;
        iArr[i] = iArr[i] + 1;
        this.bhh = 0;
    }

    public void endObject() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o != 2) {
            String strValueOf = String.valueOf(mo117b());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 73 + String.valueOf(path).length()).append("Expected END_OBJECT but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
        this.bhm--;
        this.bhn[this.bhm] = null;
        int[] iArr = this.bho;
        int i = this.bhm - 1;
        iArr[i] = iArr[i] + 1;
        this.bhh = 0;
    }

    public String getPath() {
        StringBuilder sbAppend = new StringBuilder().append('$');
        int i = this.bhm;
        for (int i2 = 0; i2 < i; i2++) {
            switch (this.bhl[i2]) {
                case 1:
                case 2:
                    sbAppend.append('[').append(this.bho[i2]).append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sbAppend.append('.');
                    if (this.bhn[i2] != null) {
                        sbAppend.append(this.bhn[i2]);
                    }
                    break;
            }
        }
        return sbAppend.toString();
    }

    public boolean hasNext() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        return (iM128o == 2 || iM128o == 4) ? false : true;
    }

    public final boolean isLenient() {
        return this.bhd;
    }

    public boolean nextBoolean() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 5) {
            this.bhh = 0;
            int[] iArr = this.bho;
            int i = this.bhm - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iM128o == 6) {
            this.bhh = 0;
            int[] iArr2 = this.bho;
            int i2 = this.bhm - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        String strValueOf = String.valueOf(mo117b());
        int lineNumber = getLineNumber();
        int columnNumber = getColumnNumber();
        String path = getPath();
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 72 + String.valueOf(path).length()).append("Expected a boolean but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
    }

    public double nextDouble() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 15) {
            this.bhh = 0;
            int[] iArr = this.bho;
            int i = this.bhm - 1;
            iArr[i] = iArr[i] + 1;
            return this.bhi;
        }
        if (iM128o == 16) {
            this.bhk = new String(this.bhe, this.pos, this.bhj);
            this.pos += this.bhj;
        } else if (iM128o == 8 || iM128o == 9) {
            this.bhk = zzf(iM128o == 8 ? '\'' : '\"');
        } else if (iM128o == 10) {
            this.bhk = m131r();
        } else if (iM128o != 11) {
            String strValueOf = String.valueOf(mo117b());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 71 + String.valueOf(path).length()).append("Expected a double but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
        this.bhh = 11;
        double d = Double.parseDouble(this.bhk);
        if (!this.bhd && (Double.isNaN(d) || Double.isInfinite(d))) {
            int lineNumber2 = getLineNumber();
            int columnNumber2 = getColumnNumber();
            String path2 = getPath();
            throw new zzaop(new StringBuilder(String.valueOf(path2).length() + 102).append("JSON forbids NaN and infinities: ").append(d).append(" at line ").append(lineNumber2).append(" column ").append(columnNumber2).append(" path ").append(path2).toString());
        }
        this.bhk = null;
        this.bhh = 0;
        int[] iArr2 = this.bho;
        int i2 = this.bhm - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int nextInt() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 15) {
            int i = (int) this.bhi;
            if (this.bhi != i) {
                long j = this.bhi;
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new NumberFormatException(new StringBuilder(String.valueOf(path).length() + 89).append("Expected an int but was ").append(j).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            this.bhh = 0;
            int[] iArr = this.bho;
            int i2 = this.bhm - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iM128o == 16) {
            this.bhk = new String(this.bhe, this.pos, this.bhj);
            this.pos += this.bhj;
        } else {
            if (iM128o != 8 && iM128o != 9) {
                String strValueOf = String.valueOf(mo117b());
                int lineNumber2 = getLineNumber();
                int columnNumber2 = getColumnNumber();
                String path2 = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(path2).length()).append("Expected an int but was ").append(strValueOf).append(" at line ").append(lineNumber2).append(" column ").append(columnNumber2).append(" path ").append(path2).toString());
            }
            this.bhk = zzf(iM128o == 8 ? '\'' : '\"');
            try {
                int i3 = Integer.parseInt(this.bhk);
                this.bhh = 0;
                int[] iArr2 = this.bho;
                int i4 = this.bhm - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException e) {
            }
        }
        this.bhh = 11;
        double d = Double.parseDouble(this.bhk);
        int i5 = (int) d;
        if (i5 != d) {
            String str = this.bhk;
            int lineNumber3 = getLineNumber();
            int columnNumber3 = getColumnNumber();
            String path3 = getPath();
            throw new NumberFormatException(new StringBuilder(String.valueOf(str).length() + 69 + String.valueOf(path3).length()).append("Expected an int but was ").append(str).append(" at line ").append(lineNumber3).append(" column ").append(columnNumber3).append(" path ").append(path3).toString());
        }
        this.bhk = null;
        this.bhh = 0;
        int[] iArr3 = this.bho;
        int i6 = this.bhm - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long nextLong() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 15) {
            this.bhh = 0;
            int[] iArr = this.bho;
            int i = this.bhm - 1;
            iArr[i] = iArr[i] + 1;
            return this.bhi;
        }
        if (iM128o == 16) {
            this.bhk = new String(this.bhe, this.pos, this.bhj);
            this.pos += this.bhj;
        } else {
            if (iM128o != 8 && iM128o != 9) {
                String strValueOf = String.valueOf(mo117b());
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(path).length()).append("Expected a long but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            this.bhk = zzf(iM128o == 8 ? '\'' : '\"');
            try {
                long j = Long.parseLong(this.bhk);
                this.bhh = 0;
                int[] iArr2 = this.bho;
                int i2 = this.bhm - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException e) {
            }
        }
        this.bhh = 11;
        double d = Double.parseDouble(this.bhk);
        long j2 = (long) d;
        if (j2 != d) {
            String str = this.bhk;
            int lineNumber2 = getLineNumber();
            int columnNumber2 = getColumnNumber();
            String path2 = getPath();
            throw new NumberFormatException(new StringBuilder(String.valueOf(str).length() + 69 + String.valueOf(path2).length()).append("Expected a long but was ").append(str).append(" at line ").append(lineNumber2).append(" column ").append(columnNumber2).append(" path ").append(path2).toString());
        }
        this.bhk = null;
        this.bhh = 0;
        int[] iArr3 = this.bho;
        int i3 = this.bhm - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String nextName() throws IOException {
        String strZzf;
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 14) {
            strZzf = m131r();
        } else if (iM128o == 12) {
            strZzf = zzf('\'');
        } else {
            if (iM128o != 13) {
                String strValueOf = String.valueOf(mo117b());
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(path).length()).append("Expected a name but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            strZzf = zzf('\"');
        }
        this.bhh = 0;
        this.bhn[this.bhm - 1] = strZzf;
        return strZzf;
    }

    public void nextNull() throws IOException {
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 7) {
            this.bhh = 0;
            int[] iArr = this.bho;
            int i = this.bhm - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        String strValueOf = String.valueOf(mo117b());
        int lineNumber = getLineNumber();
        int columnNumber = getColumnNumber();
        String path = getPath();
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 67 + String.valueOf(path).length()).append("Expected null but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
    }

    public String nextString() throws IOException {
        String str;
        int iM128o = this.bhh;
        if (iM128o == 0) {
            iM128o = m128o();
        }
        if (iM128o == 10) {
            str = m131r();
        } else if (iM128o == 8) {
            str = zzf('\'');
        } else if (iM128o == 9) {
            str = zzf('\"');
        } else if (iM128o == 11) {
            str = this.bhk;
            this.bhk = null;
        } else if (iM128o == 15) {
            str = Long.toString(this.bhi);
        } else {
            if (iM128o != 16) {
                String strValueOf = String.valueOf(mo117b());
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 71 + String.valueOf(path).length()).append("Expected a string but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            str = new String(this.bhe, this.pos, this.bhj);
            this.pos += this.bhj;
        }
        this.bhh = 0;
        int[] iArr = this.bho;
        int i = this.bhm - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public final void setLenient(boolean z) {
        this.bhd = z;
    }

    public void skipValue() throws IOException {
        int i = 0;
        do {
            int iM128o = this.bhh;
            if (iM128o == 0) {
                iM128o = m128o();
            }
            if (iM128o == 3) {
                zzafl(1);
                i++;
            } else if (iM128o == 1) {
                zzafl(3);
                i++;
            } else if (iM128o == 4 || iM128o == 2) {
                this.bhm--;
                i--;
            } else if (iM128o == 14 || iM128o == 10) {
                m132s();
            } else if (iM128o == 8 || iM128o == 12) {
                zzg('\'');
            } else if (iM128o == 9 || iM128o == 13) {
                zzg('\"');
            } else if (iM128o == 16) {
                this.pos += this.bhj;
            }
            this.bhh = 0;
        } while (i != 0);
        int[] iArr = this.bho;
        int i2 = this.bhm - 1;
        iArr[i2] = iArr[i2] + 1;
        this.bhn[this.bhm - 1] = "null";
    }

    public String toString() {
        String strValueOf = String.valueOf(getClass().getSimpleName());
        int lineNumber = getLineNumber();
        return new StringBuilder(String.valueOf(strValueOf).length() + 39).append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(getColumnNumber()).toString();
    }
}
