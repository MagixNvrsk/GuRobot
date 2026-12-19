package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzai {

    public static final class zza extends zzapp<zza> {
        private static volatile zza[] zzwt;
        public String string;
        public int type;
        public zza[] zzwu;
        public zza[] zzwv;
        public zza[] zzww;
        public String zzwx;
        public String zzwy;
        public long zzwz;
        public boolean zzxa;
        public zza[] zzxb;
        public int[] zzxc;
        public boolean zzxd;

        public zza() {
            zzaq();
        }

        public static zza[] zzap() {
            if (zzwt == null) {
                synchronized (zzapt.bjF) {
                    if (zzwt == null) {
                        zzwt = new zza[0];
                    }
                }
            }
            return zzwt;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            if (this.type != zzaVar.type) {
                return false;
            }
            if (this.string == null) {
                if (zzaVar.string != null) {
                    return false;
                }
            } else if (!this.string.equals(zzaVar.string)) {
                return false;
            }
            if (!zzapt.equals(this.zzwu, zzaVar.zzwu) || !zzapt.equals(this.zzwv, zzaVar.zzwv) || !zzapt.equals(this.zzww, zzaVar.zzww)) {
                return false;
            }
            if (this.zzwx == null) {
                if (zzaVar.zzwx != null) {
                    return false;
                }
            } else if (!this.zzwx.equals(zzaVar.zzwx)) {
                return false;
            }
            if (this.zzwy == null) {
                if (zzaVar.zzwy != null) {
                    return false;
                }
            } else if (!this.zzwy.equals(zzaVar.zzwy)) {
                return false;
            }
            if (this.zzwz != zzaVar.zzwz || this.zzxa != zzaVar.zzxa || !zzapt.equals(this.zzxb, zzaVar.zzxb) || !zzapt.equals(this.zzxc, zzaVar.zzxc) || this.zzxd != zzaVar.zzxd) {
                return false;
            }
            if (this.bjx == null || this.bjx.isEmpty()) {
                return zzaVar.bjx == null || zzaVar.bjx.isEmpty();
            }
            return this.bjx.equals(zzaVar.bjx);
        }

        public int hashCode() {
            int iHashCode = 0;
            int iHashCode2 = ((((((((this.zzxa ? 1231 : 1237) + (((((this.zzwy == null ? 0 : this.zzwy.hashCode()) + (((this.zzwx == null ? 0 : this.zzwx.hashCode()) + (((((((((this.string == null ? 0 : this.string.hashCode()) + ((((getClass().getName().hashCode() + 527) * 31) + this.type) * 31)) * 31) + zzapt.hashCode(this.zzwu)) * 31) + zzapt.hashCode(this.zzwv)) * 31) + zzapt.hashCode(this.zzww)) * 31)) * 31)) * 31) + ((int) (this.zzwz ^ (this.zzwz >>> 32)))) * 31)) * 31) + zzapt.hashCode(this.zzxb)) * 31) + zzapt.hashCode(this.zzxc)) * 31) + (this.zzxd ? 1231 : 1237)) * 31;
            if (this.bjx != null && !this.bjx.isEmpty()) {
                iHashCode = this.bjx.hashCode();
            }
            return iHashCode2 + iHashCode;
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            zzapoVar.zzae(1, this.type);
            if (!this.string.equals("")) {
                zzapoVar.zzr(2, this.string);
            }
            if (this.zzwu != null && this.zzwu.length > 0) {
                for (int i = 0; i < this.zzwu.length; i++) {
                    zza zzaVar = this.zzwu[i];
                    if (zzaVar != null) {
                        zzapoVar.zza(3, zzaVar);
                    }
                }
            }
            if (this.zzwv != null && this.zzwv.length > 0) {
                for (int i2 = 0; i2 < this.zzwv.length; i2++) {
                    zza zzaVar2 = this.zzwv[i2];
                    if (zzaVar2 != null) {
                        zzapoVar.zza(4, zzaVar2);
                    }
                }
            }
            if (this.zzww != null && this.zzww.length > 0) {
                for (int i3 = 0; i3 < this.zzww.length; i3++) {
                    zza zzaVar3 = this.zzww[i3];
                    if (zzaVar3 != null) {
                        zzapoVar.zza(5, zzaVar3);
                    }
                }
            }
            if (!this.zzwx.equals("")) {
                zzapoVar.zzr(6, this.zzwx);
            }
            if (!this.zzwy.equals("")) {
                zzapoVar.zzr(7, this.zzwy);
            }
            if (this.zzwz != 0) {
                zzapoVar.zzb(8, this.zzwz);
            }
            if (this.zzxd) {
                zzapoVar.zzj(9, this.zzxd);
            }
            if (this.zzxc != null && this.zzxc.length > 0) {
                for (int i4 = 0; i4 < this.zzxc.length; i4++) {
                    zzapoVar.zzae(10, this.zzxc[i4]);
                }
            }
            if (this.zzxb != null && this.zzxb.length > 0) {
                for (int i5 = 0; i5 < this.zzxb.length; i5++) {
                    zza zzaVar4 = this.zzxb[i5];
                    if (zzaVar4 != null) {
                        zzapoVar.zza(11, zzaVar4);
                    }
                }
            }
            if (this.zzxa) {
                zzapoVar.zzj(12, this.zzxa);
            }
            super.zza(zzapoVar);
        }

        public zza zzaq() {
            this.type = 1;
            this.string = "";
            this.zzwu = zzap();
            this.zzwv = zzap();
            this.zzww = zzap();
            this.zzwx = "";
            this.zzwy = "";
            this.zzwz = 0L;
            this.zzxa = false;
            this.zzxb = zzap();
            this.zzxc = zzapy.bjH;
            this.zzxd = false;
            this.bjx = null;
            this.bjG = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzapn zzapnVar) throws IOException {
            int i;
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 8:
                        int iM148al = zzapnVar.m148al();
                        switch (iM148al) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                this.type = iM148al;
                                break;
                        }
                        break;
                    case 18:
                        this.string = zzapnVar.readString();
                        break;
                    case 26:
                        int iZzc = zzapy.zzc(zzapnVar, 26);
                        int length = this.zzwu == null ? 0 : this.zzwu.length;
                        zza[] zzaVarArr = new zza[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzwu, 0, zzaVarArr, 0, length);
                        }
                        while (length < zzaVarArr.length - 1) {
                            zzaVarArr[length] = new zza();
                            zzapnVar.zza(zzaVarArr[length]);
                            zzapnVar.m144ah();
                            length++;
                        }
                        zzaVarArr[length] = new zza();
                        zzapnVar.zza(zzaVarArr[length]);
                        this.zzwu = zzaVarArr;
                        break;
                    case 34:
                        int iZzc2 = zzapy.zzc(zzapnVar, 34);
                        int length2 = this.zzwv == null ? 0 : this.zzwv.length;
                        zza[] zzaVarArr2 = new zza[iZzc2 + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzwv, 0, zzaVarArr2, 0, length2);
                        }
                        while (length2 < zzaVarArr2.length - 1) {
                            zzaVarArr2[length2] = new zza();
                            zzapnVar.zza(zzaVarArr2[length2]);
                            zzapnVar.m144ah();
                            length2++;
                        }
                        zzaVarArr2[length2] = new zza();
                        zzapnVar.zza(zzaVarArr2[length2]);
                        this.zzwv = zzaVarArr2;
                        break;
                    case 42:
                        int iZzc3 = zzapy.zzc(zzapnVar, 42);
                        int length3 = this.zzww == null ? 0 : this.zzww.length;
                        zza[] zzaVarArr3 = new zza[iZzc3 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.zzww, 0, zzaVarArr3, 0, length3);
                        }
                        while (length3 < zzaVarArr3.length - 1) {
                            zzaVarArr3[length3] = new zza();
                            zzapnVar.zza(zzaVarArr3[length3]);
                            zzapnVar.m144ah();
                            length3++;
                        }
                        zzaVarArr3[length3] = new zza();
                        zzapnVar.zza(zzaVarArr3[length3]);
                        this.zzww = zzaVarArr3;
                        break;
                    case 50:
                        this.zzwx = zzapnVar.readString();
                        break;
                    case 58:
                        this.zzwy = zzapnVar.readString();
                        break;
                    case 64:
                        this.zzwz = zzapnVar.m147ak();
                        break;
                    case 72:
                        this.zzxd = zzapnVar.m150an();
                        break;
                    case 80:
                        int iZzc4 = zzapy.zzc(zzapnVar, 80);
                        int[] iArr = new int[iZzc4];
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < iZzc4) {
                            if (i2 != 0) {
                                zzapnVar.m144ah();
                            }
                            int iM148al2 = zzapnVar.m148al();
                            switch (iM148al2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                    i = i3 + 1;
                                    iArr[i3] = iM148al2;
                                    break;
                                default:
                                    i = i3;
                                    break;
                            }
                            i2++;
                            i3 = i;
                        }
                        if (i3 != 0) {
                            int length4 = this.zzxc == null ? 0 : this.zzxc.length;
                            if (length4 == 0 && i3 == iZzc4) {
                                this.zzxc = iArr;
                            } else {
                                int[] iArr2 = new int[length4 + i3];
                                if (length4 != 0) {
                                    System.arraycopy(this.zzxc, 0, iArr2, 0, length4);
                                }
                                System.arraycopy(iArr, 0, iArr2, length4, i3);
                                this.zzxc = iArr2;
                            }
                        }
                        break;
                    case 82:
                        int iZzafr = zzapnVar.zzafr(zzapnVar.m153aq());
                        int position = zzapnVar.getPosition();
                        int i4 = 0;
                        while (zzapnVar.m157av() > 0) {
                            switch (zzapnVar.m148al()) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                    i4++;
                                    break;
                            }
                        }
                        if (i4 != 0) {
                            zzapnVar.zzaft(position);
                            int length5 = this.zzxc == null ? 0 : this.zzxc.length;
                            int[] iArr3 = new int[i4 + length5];
                            if (length5 != 0) {
                                System.arraycopy(this.zzxc, 0, iArr3, 0, length5);
                            }
                            while (zzapnVar.m157av() > 0) {
                                int iM148al3 = zzapnVar.m148al();
                                switch (iM148al3) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        iArr3[length5] = iM148al3;
                                        length5++;
                                        break;
                                }
                            }
                            this.zzxc = iArr3;
                        }
                        zzapnVar.zzafs(iZzafr);
                        break;
                    case 90:
                        int iZzc5 = zzapy.zzc(zzapnVar, 90);
                        int length6 = this.zzxb == null ? 0 : this.zzxb.length;
                        zza[] zzaVarArr4 = new zza[iZzc5 + length6];
                        if (length6 != 0) {
                            System.arraycopy(this.zzxb, 0, zzaVarArr4, 0, length6);
                        }
                        while (length6 < zzaVarArr4.length - 1) {
                            zzaVarArr4[length6] = new zza();
                            zzapnVar.zza(zzaVarArr4[length6]);
                            zzapnVar.m144ah();
                            length6++;
                        }
                        zzaVarArr4[length6] = new zza();
                        zzapnVar.zza(zzaVarArr4[length6]);
                        this.zzxb = zzaVarArr4;
                        break;
                    case 96:
                        this.zzxa = zzapnVar.m150an();
                        break;
                    default:
                        if (!super.zza(zzapnVar, iM144ah)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        protected int zzx() {
            int iZzx = super.zzx() + zzapo.zzag(1, this.type);
            if (!this.string.equals("")) {
                iZzx += zzapo.zzs(2, this.string);
            }
            if (this.zzwu != null && this.zzwu.length > 0) {
                int iZzc = iZzx;
                for (int i = 0; i < this.zzwu.length; i++) {
                    zza zzaVar = this.zzwu[i];
                    if (zzaVar != null) {
                        iZzc += zzapo.zzc(3, zzaVar);
                    }
                }
                iZzx = iZzc;
            }
            if (this.zzwv != null && this.zzwv.length > 0) {
                int iZzc2 = iZzx;
                for (int i2 = 0; i2 < this.zzwv.length; i2++) {
                    zza zzaVar2 = this.zzwv[i2];
                    if (zzaVar2 != null) {
                        iZzc2 += zzapo.zzc(4, zzaVar2);
                    }
                }
                iZzx = iZzc2;
            }
            if (this.zzww != null && this.zzww.length > 0) {
                int iZzc3 = iZzx;
                for (int i3 = 0; i3 < this.zzww.length; i3++) {
                    zza zzaVar3 = this.zzww[i3];
                    if (zzaVar3 != null) {
                        iZzc3 += zzapo.zzc(5, zzaVar3);
                    }
                }
                iZzx = iZzc3;
            }
            if (!this.zzwx.equals("")) {
                iZzx += zzapo.zzs(6, this.zzwx);
            }
            if (!this.zzwy.equals("")) {
                iZzx += zzapo.zzs(7, this.zzwy);
            }
            if (this.zzwz != 0) {
                iZzx += zzapo.zze(8, this.zzwz);
            }
            if (this.zzxd) {
                iZzx += zzapo.zzk(9, this.zzxd);
            }
            if (this.zzxc != null && this.zzxc.length > 0) {
                int iZzafx = 0;
                for (int i4 = 0; i4 < this.zzxc.length; i4++) {
                    iZzafx += zzapo.zzafx(this.zzxc[i4]);
                }
                iZzx = iZzx + iZzafx + (this.zzxc.length * 1);
            }
            if (this.zzxb != null && this.zzxb.length > 0) {
                for (int i5 = 0; i5 < this.zzxb.length; i5++) {
                    zza zzaVar4 = this.zzxb[i5];
                    if (zzaVar4 != null) {
                        iZzx += zzapo.zzc(11, zzaVar4);
                    }
                }
            }
            return this.zzxa ? iZzx + zzapo.zzk(12, this.zzxa) : iZzx;
        }
    }
}
