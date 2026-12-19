package com.google.android.gms.internal;

import com.alibaba.fastjson.asm.Opcodes;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzae {

    public static final class zza extends zzapp<zza> {
        public zzb zzdx;
        public zze zzel;
        public String zzct = null;
        public String zzcs = null;
        public Long zzcu = null;
        public Long zzcv = null;
        public Long zzcw = null;
        public Long zzcx = null;
        public Long zzcy = null;
        public Long zzcz = null;
        public Long zzda = null;
        public Long zzdb = null;
        public Long zzdc = null;
        public Long zzdd = null;
        public String zzde = null;
        public Long zzdf = null;
        public Long zzdg = null;
        public Long zzdh = null;
        public Long zzdi = null;
        public Long zzdj = null;
        public Long zzdk = null;
        public Long zzdl = null;
        public Long zzdm = null;
        public Long zzdn = null;
        public String zzdo = null;
        public String zzdp = null;
        public Long zzdq = null;
        public Long zzdr = null;
        public Long zzds = null;
        public String zzdt = null;
        public Long zzdu = null;
        public Long zzdv = null;
        public Long zzdw = null;
        public Long zzdy = null;
        public Long zzdz = null;
        public Long zzea = null;
        public Long zzeb = null;
        public Long zzec = null;
        public Long zzed = null;
        public C1061zza[] zzee = C1061zza.zzy();
        public Long zzef = null;
        public String zzeg = null;
        public Integer zzeh = null;
        public Boolean zzei = null;
        public String zzej = null;
        public Long zzek = null;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzae$zza$zza, reason: collision with other inner class name */
        public static final class C1061zza extends zzapp<C1061zza> {
            private static volatile C1061zza[] zzem;
            public Long zzdf = null;
            public Long zzdg = null;

            public C1061zza() {
                this.bjG = -1;
            }

            public static C1061zza[] zzy() {
                if (zzem == null) {
                    synchronized (zzapt.bjF) {
                        if (zzem == null) {
                            zzem = new C1061zza[0];
                        }
                    }
                }
                return zzem;
            }

            @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
            public void zza(zzapo zzapoVar) throws IOException {
                if (this.zzdf != null) {
                    zzapoVar.zzb(1, this.zzdf.longValue());
                }
                if (this.zzdg != null) {
                    zzapoVar.zzb(2, this.zzdg.longValue());
                }
                super.zza(zzapoVar);
            }

            @Override // com.google.android.gms.internal.zzapv
            /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
            public C1061zza zzb(zzapn zzapnVar) throws IOException {
                while (true) {
                    int iM144ah = zzapnVar.m144ah();
                    switch (iM144ah) {
                        case 0:
                            break;
                        case 8:
                            this.zzdf = Long.valueOf(zzapnVar.m147ak());
                            break;
                        case 16:
                            this.zzdg = Long.valueOf(zzapnVar.m147ak());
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
                int iZzx = super.zzx();
                if (this.zzdf != null) {
                    iZzx += zzapo.zze(1, this.zzdf.longValue());
                }
                return this.zzdg != null ? iZzx + zzapo.zze(2, this.zzdg.longValue()) : iZzx;
            }
        }

        public zza() {
            this.bjG = -1;
        }

        public static zza zzc(byte[] bArr) throws zzapu {
            return (zza) zzapv.zza(new zza(), bArr);
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.zzct != null) {
                zzapoVar.zzr(1, this.zzct);
            }
            if (this.zzcs != null) {
                zzapoVar.zzr(2, this.zzcs);
            }
            if (this.zzcu != null) {
                zzapoVar.zzb(3, this.zzcu.longValue());
            }
            if (this.zzcv != null) {
                zzapoVar.zzb(4, this.zzcv.longValue());
            }
            if (this.zzcw != null) {
                zzapoVar.zzb(5, this.zzcw.longValue());
            }
            if (this.zzcx != null) {
                zzapoVar.zzb(6, this.zzcx.longValue());
            }
            if (this.zzcy != null) {
                zzapoVar.zzb(7, this.zzcy.longValue());
            }
            if (this.zzcz != null) {
                zzapoVar.zzb(8, this.zzcz.longValue());
            }
            if (this.zzda != null) {
                zzapoVar.zzb(9, this.zzda.longValue());
            }
            if (this.zzdb != null) {
                zzapoVar.zzb(10, this.zzdb.longValue());
            }
            if (this.zzdc != null) {
                zzapoVar.zzb(11, this.zzdc.longValue());
            }
            if (this.zzdd != null) {
                zzapoVar.zzb(12, this.zzdd.longValue());
            }
            if (this.zzde != null) {
                zzapoVar.zzr(13, this.zzde);
            }
            if (this.zzdf != null) {
                zzapoVar.zzb(14, this.zzdf.longValue());
            }
            if (this.zzdg != null) {
                zzapoVar.zzb(15, this.zzdg.longValue());
            }
            if (this.zzdh != null) {
                zzapoVar.zzb(16, this.zzdh.longValue());
            }
            if (this.zzdi != null) {
                zzapoVar.zzb(17, this.zzdi.longValue());
            }
            if (this.zzdj != null) {
                zzapoVar.zzb(18, this.zzdj.longValue());
            }
            if (this.zzdk != null) {
                zzapoVar.zzb(19, this.zzdk.longValue());
            }
            if (this.zzdl != null) {
                zzapoVar.zzb(20, this.zzdl.longValue());
            }
            if (this.zzef != null) {
                zzapoVar.zzb(21, this.zzef.longValue());
            }
            if (this.zzdm != null) {
                zzapoVar.zzb(22, this.zzdm.longValue());
            }
            if (this.zzdn != null) {
                zzapoVar.zzb(23, this.zzdn.longValue());
            }
            if (this.zzeg != null) {
                zzapoVar.zzr(24, this.zzeg);
            }
            if (this.zzek != null) {
                zzapoVar.zzb(25, this.zzek.longValue());
            }
            if (this.zzeh != null) {
                zzapoVar.zzae(26, this.zzeh.intValue());
            }
            if (this.zzdo != null) {
                zzapoVar.zzr(27, this.zzdo);
            }
            if (this.zzei != null) {
                zzapoVar.zzj(28, this.zzei.booleanValue());
            }
            if (this.zzdp != null) {
                zzapoVar.zzr(29, this.zzdp);
            }
            if (this.zzej != null) {
                zzapoVar.zzr(30, this.zzej);
            }
            if (this.zzdq != null) {
                zzapoVar.zzb(31, this.zzdq.longValue());
            }
            if (this.zzdr != null) {
                zzapoVar.zzb(32, this.zzdr.longValue());
            }
            if (this.zzds != null) {
                zzapoVar.zzb(33, this.zzds.longValue());
            }
            if (this.zzdt != null) {
                zzapoVar.zzr(34, this.zzdt);
            }
            if (this.zzdu != null) {
                zzapoVar.zzb(35, this.zzdu.longValue());
            }
            if (this.zzdv != null) {
                zzapoVar.zzb(36, this.zzdv.longValue());
            }
            if (this.zzdw != null) {
                zzapoVar.zzb(37, this.zzdw.longValue());
            }
            if (this.zzdx != null) {
                zzapoVar.zza(38, this.zzdx);
            }
            if (this.zzdy != null) {
                zzapoVar.zzb(39, this.zzdy.longValue());
            }
            if (this.zzdz != null) {
                zzapoVar.zzb(40, this.zzdz.longValue());
            }
            if (this.zzea != null) {
                zzapoVar.zzb(41, this.zzea.longValue());
            }
            if (this.zzeb != null) {
                zzapoVar.zzb(42, this.zzeb.longValue());
            }
            if (this.zzee != null && this.zzee.length > 0) {
                for (int i = 0; i < this.zzee.length; i++) {
                    C1061zza c1061zza = this.zzee[i];
                    if (c1061zza != null) {
                        zzapoVar.zza(43, c1061zza);
                    }
                }
            }
            if (this.zzec != null) {
                zzapoVar.zzb(44, this.zzec.longValue());
            }
            if (this.zzed != null) {
                zzapoVar.zzb(45, this.zzed.longValue());
            }
            if (this.zzel != null) {
                zzapoVar.zza(201, this.zzel);
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 10:
                        this.zzct = zzapnVar.readString();
                        break;
                    case 18:
                        this.zzcs = zzapnVar.readString();
                        break;
                    case 24:
                        this.zzcu = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 32:
                        this.zzcv = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 40:
                        this.zzcw = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 48:
                        this.zzcx = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 56:
                        this.zzcy = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 64:
                        this.zzcz = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 72:
                        this.zzda = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 80:
                        this.zzdb = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 88:
                        this.zzdc = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 96:
                        this.zzdd = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 106:
                        this.zzde = zzapnVar.readString();
                        break;
                    case 112:
                        this.zzdf = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 120:
                        this.zzdg = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 128:
                        this.zzdh = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 136:
                        this.zzdi = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 144:
                        this.zzdj = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case Opcodes.DCMPG /* 152 */:
                        this.zzdk = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case Opcodes.IF_ICMPNE /* 160 */:
                        this.zzdl = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case Opcodes.JSR /* 168 */:
                        this.zzef = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case Opcodes.ARETURN /* 176 */:
                        this.zzdm = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case Opcodes.INVOKESTATIC /* 184 */:
                        this.zzdn = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 194:
                        this.zzeg = zzapnVar.readString();
                        break;
                    case 200:
                        this.zzek = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case JfifUtil.MARKER_RST0 /* 208 */:
                        int iM148al = zzapnVar.m148al();
                        switch (iM148al) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.zzeh = Integer.valueOf(iM148al);
                                break;
                        }
                        break;
                    case JfifUtil.MARKER_SOS /* 218 */:
                        this.zzdo = zzapnVar.readString();
                        break;
                    case 224:
                        this.zzei = Boolean.valueOf(zzapnVar.m150an());
                        break;
                    case 234:
                        this.zzdp = zzapnVar.readString();
                        break;
                    case 242:
                        this.zzej = zzapnVar.readString();
                        break;
                    case 248:
                        this.zzdq = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 256:
                        this.zzdr = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 264:
                        this.zzds = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case TiffUtil.TIFF_TAG_ORIENTATION /* 274 */:
                        this.zzdt = zzapnVar.readString();
                        break;
                    case 280:
                        this.zzdu = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 288:
                        this.zzdv = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 296:
                        this.zzdw = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 306:
                        if (this.zzdx == null) {
                            this.zzdx = new zzb();
                        }
                        zzapnVar.zza(this.zzdx);
                        break;
                    case 312:
                        this.zzdy = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 320:
                        this.zzdz = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 328:
                        this.zzea = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 336:
                        this.zzeb = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 346:
                        int iZzc = zzapy.zzc(zzapnVar, 346);
                        int length = this.zzee == null ? 0 : this.zzee.length;
                        C1061zza[] c1061zzaArr = new C1061zza[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzee, 0, c1061zzaArr, 0, length);
                        }
                        while (length < c1061zzaArr.length - 1) {
                            c1061zzaArr[length] = new C1061zza();
                            zzapnVar.zza(c1061zzaArr[length]);
                            zzapnVar.m144ah();
                            length++;
                        }
                        c1061zzaArr[length] = new C1061zza();
                        zzapnVar.zza(c1061zzaArr[length]);
                        this.zzee = c1061zzaArr;
                        break;
                    case 352:
                        this.zzec = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 360:
                        this.zzed = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 1610:
                        if (this.zzel == null) {
                            this.zzel = new zze();
                        }
                        zzapnVar.zza(this.zzel);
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
            int iZzx = super.zzx();
            if (this.zzct != null) {
                iZzx += zzapo.zzs(1, this.zzct);
            }
            if (this.zzcs != null) {
                iZzx += zzapo.zzs(2, this.zzcs);
            }
            if (this.zzcu != null) {
                iZzx += zzapo.zze(3, this.zzcu.longValue());
            }
            if (this.zzcv != null) {
                iZzx += zzapo.zze(4, this.zzcv.longValue());
            }
            if (this.zzcw != null) {
                iZzx += zzapo.zze(5, this.zzcw.longValue());
            }
            if (this.zzcx != null) {
                iZzx += zzapo.zze(6, this.zzcx.longValue());
            }
            if (this.zzcy != null) {
                iZzx += zzapo.zze(7, this.zzcy.longValue());
            }
            if (this.zzcz != null) {
                iZzx += zzapo.zze(8, this.zzcz.longValue());
            }
            if (this.zzda != null) {
                iZzx += zzapo.zze(9, this.zzda.longValue());
            }
            if (this.zzdb != null) {
                iZzx += zzapo.zze(10, this.zzdb.longValue());
            }
            if (this.zzdc != null) {
                iZzx += zzapo.zze(11, this.zzdc.longValue());
            }
            if (this.zzdd != null) {
                iZzx += zzapo.zze(12, this.zzdd.longValue());
            }
            if (this.zzde != null) {
                iZzx += zzapo.zzs(13, this.zzde);
            }
            if (this.zzdf != null) {
                iZzx += zzapo.zze(14, this.zzdf.longValue());
            }
            if (this.zzdg != null) {
                iZzx += zzapo.zze(15, this.zzdg.longValue());
            }
            if (this.zzdh != null) {
                iZzx += zzapo.zze(16, this.zzdh.longValue());
            }
            if (this.zzdi != null) {
                iZzx += zzapo.zze(17, this.zzdi.longValue());
            }
            if (this.zzdj != null) {
                iZzx += zzapo.zze(18, this.zzdj.longValue());
            }
            if (this.zzdk != null) {
                iZzx += zzapo.zze(19, this.zzdk.longValue());
            }
            if (this.zzdl != null) {
                iZzx += zzapo.zze(20, this.zzdl.longValue());
            }
            if (this.zzef != null) {
                iZzx += zzapo.zze(21, this.zzef.longValue());
            }
            if (this.zzdm != null) {
                iZzx += zzapo.zze(22, this.zzdm.longValue());
            }
            if (this.zzdn != null) {
                iZzx += zzapo.zze(23, this.zzdn.longValue());
            }
            if (this.zzeg != null) {
                iZzx += zzapo.zzs(24, this.zzeg);
            }
            if (this.zzek != null) {
                iZzx += zzapo.zze(25, this.zzek.longValue());
            }
            if (this.zzeh != null) {
                iZzx += zzapo.zzag(26, this.zzeh.intValue());
            }
            if (this.zzdo != null) {
                iZzx += zzapo.zzs(27, this.zzdo);
            }
            if (this.zzei != null) {
                iZzx += zzapo.zzk(28, this.zzei.booleanValue());
            }
            if (this.zzdp != null) {
                iZzx += zzapo.zzs(29, this.zzdp);
            }
            if (this.zzej != null) {
                iZzx += zzapo.zzs(30, this.zzej);
            }
            if (this.zzdq != null) {
                iZzx += zzapo.zze(31, this.zzdq.longValue());
            }
            if (this.zzdr != null) {
                iZzx += zzapo.zze(32, this.zzdr.longValue());
            }
            if (this.zzds != null) {
                iZzx += zzapo.zze(33, this.zzds.longValue());
            }
            if (this.zzdt != null) {
                iZzx += zzapo.zzs(34, this.zzdt);
            }
            if (this.zzdu != null) {
                iZzx += zzapo.zze(35, this.zzdu.longValue());
            }
            if (this.zzdv != null) {
                iZzx += zzapo.zze(36, this.zzdv.longValue());
            }
            if (this.zzdw != null) {
                iZzx += zzapo.zze(37, this.zzdw.longValue());
            }
            if (this.zzdx != null) {
                iZzx += zzapo.zzc(38, this.zzdx);
            }
            if (this.zzdy != null) {
                iZzx += zzapo.zze(39, this.zzdy.longValue());
            }
            if (this.zzdz != null) {
                iZzx += zzapo.zze(40, this.zzdz.longValue());
            }
            if (this.zzea != null) {
                iZzx += zzapo.zze(41, this.zzea.longValue());
            }
            if (this.zzeb != null) {
                iZzx += zzapo.zze(42, this.zzeb.longValue());
            }
            if (this.zzee != null && this.zzee.length > 0) {
                int iZzc = iZzx;
                for (int i = 0; i < this.zzee.length; i++) {
                    C1061zza c1061zza = this.zzee[i];
                    if (c1061zza != null) {
                        iZzc += zzapo.zzc(43, c1061zza);
                    }
                }
                iZzx = iZzc;
            }
            if (this.zzec != null) {
                iZzx += zzapo.zze(44, this.zzec.longValue());
            }
            if (this.zzed != null) {
                iZzx += zzapo.zze(45, this.zzed.longValue());
            }
            return this.zzel != null ? iZzx + zzapo.zzc(201, this.zzel) : iZzx;
        }
    }

    public static final class zzb extends zzapp<zzb> {
        public Long zzen = null;
        public Integer zzeo = null;
        public Boolean zzep = null;
        public int[] zzeq = zzapy.bjH;

        public zzb() {
            this.bjG = -1;
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.zzen != null) {
                zzapoVar.zzb(1, this.zzen.longValue());
            }
            if (this.zzeo != null) {
                zzapoVar.zzae(2, this.zzeo.intValue());
            }
            if (this.zzep != null) {
                zzapoVar.zzj(3, this.zzep.booleanValue());
            }
            if (this.zzeq != null && this.zzeq.length > 0) {
                for (int i = 0; i < this.zzeq.length; i++) {
                    zzapoVar.zzae(4, this.zzeq[i]);
                }
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 8:
                        this.zzen = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 16:
                        this.zzeo = Integer.valueOf(zzapnVar.m148al());
                        break;
                    case 24:
                        this.zzep = Boolean.valueOf(zzapnVar.m150an());
                        break;
                    case 32:
                        int iZzc = zzapy.zzc(zzapnVar, 32);
                        int length = this.zzeq == null ? 0 : this.zzeq.length;
                        int[] iArr = new int[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzeq, 0, iArr, 0, length);
                        }
                        while (length < iArr.length - 1) {
                            iArr[length] = zzapnVar.m148al();
                            zzapnVar.m144ah();
                            length++;
                        }
                        iArr[length] = zzapnVar.m148al();
                        this.zzeq = iArr;
                        break;
                    case 34:
                        int iZzafr = zzapnVar.zzafr(zzapnVar.m153aq());
                        int position = zzapnVar.getPosition();
                        int i = 0;
                        while (zzapnVar.m157av() > 0) {
                            zzapnVar.m148al();
                            i++;
                        }
                        zzapnVar.zzaft(position);
                        int length2 = this.zzeq == null ? 0 : this.zzeq.length;
                        int[] iArr2 = new int[i + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzeq, 0, iArr2, 0, length2);
                        }
                        while (length2 < iArr2.length) {
                            iArr2[length2] = zzapnVar.m148al();
                            length2++;
                        }
                        this.zzeq = iArr2;
                        zzapnVar.zzafs(iZzafr);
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
            int iZzx = super.zzx();
            if (this.zzen != null) {
                iZzx += zzapo.zze(1, this.zzen.longValue());
            }
            if (this.zzeo != null) {
                iZzx += zzapo.zzag(2, this.zzeo.intValue());
            }
            if (this.zzep != null) {
                iZzx += zzapo.zzk(3, this.zzep.booleanValue());
            }
            if (this.zzeq == null || this.zzeq.length <= 0) {
                return iZzx;
            }
            int iZzafx = 0;
            for (int i = 0; i < this.zzeq.length; i++) {
                iZzafx += zzapo.zzafx(this.zzeq[i]);
            }
            return iZzx + iZzafx + (this.zzeq.length * 1);
        }
    }

    public static final class zzc extends zzapp<zzc> {
        public byte[] zzer = null;
        public byte[] zzes = null;

        public zzc() {
            this.bjG = -1;
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.zzer != null) {
                zzapoVar.zza(1, this.zzer);
            }
            if (this.zzes != null) {
                zzapoVar.zza(2, this.zzes);
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 10:
                        this.zzer = zzapnVar.readBytes();
                        break;
                    case 18:
                        this.zzes = zzapnVar.readBytes();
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
            int iZzx = super.zzx();
            if (this.zzer != null) {
                iZzx += zzapo.zzb(1, this.zzer);
            }
            return this.zzes != null ? iZzx + zzapo.zzb(2, this.zzes) : iZzx;
        }
    }

    public static final class zzd extends zzapp<zzd> {
        public byte[] data = null;
        public byte[] zzet = null;
        public byte[] zzeu = null;
        public byte[] zzev = null;

        public zzd() {
            this.bjG = -1;
        }

        public static zzd zzd(byte[] bArr) throws zzapu {
            return (zzd) zzapv.zza(new zzd(), bArr);
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.data != null) {
                zzapoVar.zza(1, this.data);
            }
            if (this.zzet != null) {
                zzapoVar.zza(2, this.zzet);
            }
            if (this.zzeu != null) {
                zzapoVar.zza(3, this.zzeu);
            }
            if (this.zzev != null) {
                zzapoVar.zza(4, this.zzev);
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public zzd zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 10:
                        this.data = zzapnVar.readBytes();
                        break;
                    case 18:
                        this.zzet = zzapnVar.readBytes();
                        break;
                    case 26:
                        this.zzeu = zzapnVar.readBytes();
                        break;
                    case 34:
                        this.zzev = zzapnVar.readBytes();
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
            int iZzx = super.zzx();
            if (this.data != null) {
                iZzx += zzapo.zzb(1, this.data);
            }
            if (this.zzet != null) {
                iZzx += zzapo.zzb(2, this.zzet);
            }
            if (this.zzeu != null) {
                iZzx += zzapo.zzb(3, this.zzeu);
            }
            return this.zzev != null ? iZzx + zzapo.zzb(4, this.zzev) : iZzx;
        }
    }

    public static final class zze extends zzapp<zze> {
        public Long zzen = null;
        public String zzew = null;
        public byte[] zzex = null;

        public zze() {
            this.bjG = -1;
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.zzen != null) {
                zzapoVar.zzb(1, this.zzen.longValue());
            }
            if (this.zzew != null) {
                zzapoVar.zzr(3, this.zzew);
            }
            if (this.zzex != null) {
                zzapoVar.zza(4, this.zzex);
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
        public zze zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 8:
                        this.zzen = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 26:
                        this.zzew = zzapnVar.readString();
                        break;
                    case 34:
                        this.zzex = zzapnVar.readBytes();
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
            int iZzx = super.zzx();
            if (this.zzen != null) {
                iZzx += zzapo.zze(1, this.zzen.longValue());
            }
            if (this.zzew != null) {
                iZzx += zzapo.zzs(3, this.zzew);
            }
            return this.zzex != null ? iZzx + zzapo.zzb(4, this.zzex) : iZzx;
        }
    }

    public static final class zzf extends zzapp<zzf> {
        public byte[][] zzey = zzapy.bjN;
        public byte[] zzet = null;
        public Integer zzez = null;
        public Integer zzfa = null;

        public zzf() {
            this.bjG = -1;
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.zzey != null && this.zzey.length > 0) {
                for (int i = 0; i < this.zzey.length; i++) {
                    byte[] bArr = this.zzey[i];
                    if (bArr != null) {
                        zzapoVar.zza(1, bArr);
                    }
                }
            }
            if (this.zzet != null) {
                zzapoVar.zza(2, this.zzet);
            }
            if (this.zzez != null) {
                zzapoVar.zzae(3, this.zzez.intValue());
            }
            if (this.zzfa != null) {
                zzapoVar.zzae(4, this.zzfa.intValue());
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
        public zzf zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 10:
                        int iZzc = zzapy.zzc(zzapnVar, 10);
                        int length = this.zzey == null ? 0 : this.zzey.length;
                        byte[][] bArr = new byte[iZzc + length][];
                        if (length != 0) {
                            System.arraycopy(this.zzey, 0, bArr, 0, length);
                        }
                        while (length < bArr.length - 1) {
                            bArr[length] = zzapnVar.readBytes();
                            zzapnVar.m144ah();
                            length++;
                        }
                        bArr[length] = zzapnVar.readBytes();
                        this.zzey = bArr;
                        break;
                    case 18:
                        this.zzet = zzapnVar.readBytes();
                        break;
                    case 24:
                        int iM148al = zzapnVar.m148al();
                        switch (iM148al) {
                            case 0:
                            case 1:
                                this.zzez = Integer.valueOf(iM148al);
                                break;
                        }
                        break;
                    case 32:
                        int iM148al2 = zzapnVar.m148al();
                        switch (iM148al2) {
                            case 0:
                            case 1:
                                this.zzfa = Integer.valueOf(iM148al2);
                                break;
                        }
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
            int iZzag;
            int iZzx = super.zzx();
            if (this.zzey == null || this.zzey.length <= 0) {
                iZzag = iZzx;
            } else {
                int iZzbg = 0;
                int i = 0;
                for (int i2 = 0; i2 < this.zzey.length; i2++) {
                    byte[] bArr = this.zzey[i2];
                    if (bArr != null) {
                        i++;
                        iZzbg += zzapo.zzbg(bArr);
                    }
                }
                iZzag = iZzx + iZzbg + (i * 1);
            }
            if (this.zzet != null) {
                iZzag += zzapo.zzb(2, this.zzet);
            }
            if (this.zzez != null) {
                iZzag += zzapo.zzag(3, this.zzez.intValue());
            }
            return this.zzfa != null ? iZzag + zzapo.zzag(4, this.zzfa.intValue()) : iZzag;
        }
    }
}
