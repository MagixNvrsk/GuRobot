package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface zzad {

    public static final class zza extends zzapp<zza> {
        public String zzck = null;
        public Long zzcl = null;
        public String stackTrace = null;
        public String zzcm = null;
        public String zzcn = null;
        public Long zzco = null;
        public Long zzcp = null;
        public String zzcq = null;
        public Long zzcr = null;
        public String zzcs = null;

        public zza() {
            this.bjG = -1;
        }

        @Override // com.google.android.gms.internal.zzapv
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzapn zzapnVar) throws IOException {
            while (true) {
                int iM144ah = zzapnVar.m144ah();
                switch (iM144ah) {
                    case 0:
                        break;
                    case 10:
                        this.zzck = zzapnVar.readString();
                        break;
                    case 16:
                        this.zzcl = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 26:
                        this.stackTrace = zzapnVar.readString();
                        break;
                    case 34:
                        this.zzcm = zzapnVar.readString();
                        break;
                    case 42:
                        this.zzcn = zzapnVar.readString();
                        break;
                    case 48:
                        this.zzco = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 56:
                        this.zzcp = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 66:
                        this.zzcq = zzapnVar.readString();
                        break;
                    case 72:
                        this.zzcr = Long.valueOf(zzapnVar.m147ak());
                        break;
                    case 82:
                        this.zzcs = zzapnVar.readString();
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
        public void zza(zzapo zzapoVar) throws IOException {
            if (this.zzck != null) {
                zzapoVar.zzr(1, this.zzck);
            }
            if (this.zzcl != null) {
                zzapoVar.zzb(2, this.zzcl.longValue());
            }
            if (this.stackTrace != null) {
                zzapoVar.zzr(3, this.stackTrace);
            }
            if (this.zzcm != null) {
                zzapoVar.zzr(4, this.zzcm);
            }
            if (this.zzcn != null) {
                zzapoVar.zzr(5, this.zzcn);
            }
            if (this.zzco != null) {
                zzapoVar.zzb(6, this.zzco.longValue());
            }
            if (this.zzcp != null) {
                zzapoVar.zzb(7, this.zzcp.longValue());
            }
            if (this.zzcq != null) {
                zzapoVar.zzr(8, this.zzcq);
            }
            if (this.zzcr != null) {
                zzapoVar.zzb(9, this.zzcr.longValue());
            }
            if (this.zzcs != null) {
                zzapoVar.zzr(10, this.zzcs);
            }
            super.zza(zzapoVar);
        }

        @Override // com.google.android.gms.internal.zzapp, com.google.android.gms.internal.zzapv
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.zzck != null) {
                iZzx += zzapo.zzs(1, this.zzck);
            }
            if (this.zzcl != null) {
                iZzx += zzapo.zze(2, this.zzcl.longValue());
            }
            if (this.stackTrace != null) {
                iZzx += zzapo.zzs(3, this.stackTrace);
            }
            if (this.zzcm != null) {
                iZzx += zzapo.zzs(4, this.zzcm);
            }
            if (this.zzcn != null) {
                iZzx += zzapo.zzs(5, this.zzcn);
            }
            if (this.zzco != null) {
                iZzx += zzapo.zze(6, this.zzco.longValue());
            }
            if (this.zzcp != null) {
                iZzx += zzapo.zze(7, this.zzcp.longValue());
            }
            if (this.zzcq != null) {
                iZzx += zzapo.zzs(8, this.zzcq);
            }
            if (this.zzcr != null) {
                iZzx += zzapo.zze(9, this.zzcr.longValue());
            }
            return this.zzcs != null ? iZzx + zzapo.zzs(10, this.zzcs) : iZzx;
        }
    }
}
