package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zzapn {
    private int bjn;
    private int bjo;
    private int bjp;
    private int bjq;
    private int bjr;
    private int bjt;
    private final byte[] buffer;
    private int bjs = Integer.MAX_VALUE;
    private int bju = 64;
    private int bjv = 67108864;

    private zzapn(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.bjn = i;
        this.bjo = i + i2;
        this.bjq = i;
    }

    /* JADX INFO: renamed from: au */
    private void m143au() {
        this.bjo += this.bjp;
        int i = this.bjo;
        if (i <= this.bjs) {
            this.bjp = 0;
        } else {
            this.bjp = i - this.bjs;
            this.bjo -= this.bjp;
        }
    }

    public static int zzafq(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static zzapn zzb(byte[] bArr, int i, int i2) {
        return new zzapn(bArr, i, i2);
    }

    public static zzapn zzbd(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public static long zzcs(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    /* JADX INFO: renamed from: ah */
    public int m144ah() throws IOException {
        if (m158aw()) {
            this.bjr = 0;
            return 0;
        }
        this.bjr = m153aq();
        if (this.bjr == 0) {
            throw zzapu.m169aH();
        }
        return this.bjr;
    }

    /* JADX INFO: renamed from: ai */
    public void m145ai() throws IOException {
        int iM144ah;
        do {
            iM144ah = m144ah();
            if (iM144ah == 0) {
                return;
            }
        } while (zzafp(iM144ah));
    }

    /* JADX INFO: renamed from: aj */
    public long m146aj() throws IOException {
        return m154ar();
    }

    /* JADX INFO: renamed from: ak */
    public long m147ak() throws IOException {
        return m154ar();
    }

    /* JADX INFO: renamed from: al */
    public int m148al() throws IOException {
        return m153aq();
    }

    /* JADX INFO: renamed from: am */
    public long m149am() throws IOException {
        return m156at();
    }

    /* JADX INFO: renamed from: an */
    public boolean m150an() throws IOException {
        return m153aq() != 0;
    }

    /* JADX INFO: renamed from: ao */
    public int m151ao() throws IOException {
        return zzafq(m153aq());
    }

    /* JADX INFO: renamed from: ap */
    public long m152ap() throws IOException {
        return zzcs(m154ar());
    }

    /* JADX INFO: renamed from: aq */
    public int m153aq() throws IOException {
        byte bM159ax = m159ax();
        if (bM159ax >= 0) {
            return bM159ax;
        }
        int i = bM159ax & 127;
        byte bM159ax2 = m159ax();
        if (bM159ax2 >= 0) {
            return i | (bM159ax2 << 7);
        }
        int i2 = i | ((bM159ax2 & 127) << 7);
        byte bM159ax3 = m159ax();
        if (bM159ax3 >= 0) {
            return i2 | (bM159ax3 << 14);
        }
        int i3 = i2 | ((bM159ax3 & 127) << 14);
        byte bM159ax4 = m159ax();
        if (bM159ax4 >= 0) {
            return i3 | (bM159ax4 << 21);
        }
        int i4 = i3 | ((bM159ax4 & 127) << 21);
        byte bM159ax5 = m159ax();
        int i5 = i4 | (bM159ax5 << 28);
        if (bM159ax5 >= 0) {
            return i5;
        }
        for (int i6 = 0; i6 < 5; i6++) {
            if (m159ax() >= 0) {
                return i5;
            }
        }
        throw zzapu.m168aG();
    }

    /* JADX INFO: renamed from: ar */
    public long m154ar() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bM159ax = m159ax();
            j |= ((long) (bM159ax & 127)) << i;
            if ((bM159ax & 128) == 0) {
                return j;
            }
        }
        throw zzapu.m168aG();
    }

    /* JADX INFO: renamed from: as */
    public int m155as() throws IOException {
        return (m159ax() & 255) | ((m159ax() & 255) << 8) | ((m159ax() & 255) << 16) | ((m159ax() & 255) << 24);
    }

    /* JADX INFO: renamed from: at */
    public long m156at() throws IOException {
        byte bM159ax = m159ax();
        return ((((long) m159ax()) & 255) << 8) | (((long) bM159ax) & 255) | ((((long) m159ax()) & 255) << 16) | ((((long) m159ax()) & 255) << 24) | ((((long) m159ax()) & 255) << 32) | ((((long) m159ax()) & 255) << 40) | ((((long) m159ax()) & 255) << 48) | ((((long) m159ax()) & 255) << 56);
    }

    /* JADX INFO: renamed from: av */
    public int m157av() {
        if (this.bjs == Integer.MAX_VALUE) {
            return -1;
        }
        return this.bjs - this.bjq;
    }

    /* JADX INFO: renamed from: aw */
    public boolean m158aw() {
        return this.bjq == this.bjo;
    }

    /* JADX INFO: renamed from: ax */
    public byte m159ax() throws IOException {
        if (this.bjq == this.bjo) {
            throw zzapu.m166aE();
        }
        byte[] bArr = this.buffer;
        int i = this.bjq;
        this.bjq = i + 1;
        return bArr[i];
    }

    public int getPosition() {
        return this.bjq - this.bjn;
    }

    public byte[] readBytes() throws IOException {
        int iM153aq = m153aq();
        if (iM153aq < 0) {
            throw zzapu.m167aF();
        }
        if (iM153aq == 0) {
            return zzapy.bjO;
        }
        if (iM153aq > this.bjo - this.bjq) {
            throw zzapu.m166aE();
        }
        byte[] bArr = new byte[iM153aq];
        System.arraycopy(this.buffer, this.bjq, bArr, 0, iM153aq);
        this.bjq = iM153aq + this.bjq;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(m156at());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(m155as());
    }

    public String readString() throws IOException {
        int iM153aq = m153aq();
        if (iM153aq < 0) {
            throw zzapu.m167aF();
        }
        if (iM153aq > this.bjo - this.bjq) {
            throw zzapu.m166aE();
        }
        String str = new String(this.buffer, this.bjq, iM153aq, zzapt.UTF_8);
        this.bjq = iM153aq + this.bjq;
        return str;
    }

    public void zza(zzapv zzapvVar) throws IOException {
        int iM153aq = m153aq();
        if (this.bjt >= this.bju) {
            throw zzapu.m172aK();
        }
        int iZzafr = zzafr(iM153aq);
        this.bjt++;
        zzapvVar.zzb(this);
        zzafo(0);
        this.bjt--;
        zzafs(iZzafr);
    }

    public void zza(zzapv zzapvVar, int i) throws IOException {
        if (this.bjt >= this.bju) {
            throw zzapu.m172aK();
        }
        this.bjt++;
        zzapvVar.zzb(this);
        zzafo(zzapy.zzaj(i, 4));
        this.bjt--;
    }

    public byte[] zzad(int i, int i2) {
        if (i2 == 0) {
            return zzapy.bjO;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.bjn + i, bArr, 0, i2);
        return bArr;
    }

    public void zzafo(int i) throws zzapu {
        if (this.bjr != i) {
            throw zzapu.m170aI();
        }
    }

    public boolean zzafp(int i) throws IOException {
        switch (zzapy.zzagi(i)) {
            case 0:
                m148al();
                return true;
            case 1:
                m156at();
                return true;
            case 2:
                zzafu(m153aq());
                return true;
            case 3:
                m145ai();
                zzafo(zzapy.zzaj(zzapy.zzagj(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                m155as();
                return true;
            default:
                throw zzapu.m171aJ();
        }
    }

    public int zzafr(int i) throws zzapu {
        if (i < 0) {
            throw zzapu.m167aF();
        }
        int i2 = this.bjq + i;
        int i3 = this.bjs;
        if (i2 > i3) {
            throw zzapu.m166aE();
        }
        this.bjs = i2;
        m143au();
        return i3;
    }

    public void zzafs(int i) {
        this.bjs = i;
        m143au();
    }

    public void zzaft(int i) {
        if (i > this.bjq - this.bjn) {
            throw new IllegalArgumentException(new StringBuilder(50).append("Position ").append(i).append(" is beyond current ").append(this.bjq - this.bjn).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(24).append("Bad position ").append(i).toString());
        }
        this.bjq = this.bjn + i;
    }

    public void zzafu(int i) throws IOException {
        if (i < 0) {
            throw zzapu.m167aF();
        }
        if (this.bjq + i > this.bjs) {
            zzafu(this.bjs - this.bjq);
            throw zzapu.m166aE();
        }
        if (i > this.bjo - this.bjq) {
            throw zzapu.m166aE();
        }
        this.bjq += i;
    }
}
