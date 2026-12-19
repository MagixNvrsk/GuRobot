package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzaoe implements zzani {
    private final zzanp bdR;
    private final boolean bfG;

    private final class zza<K, V> extends zzanh<Map<K, V>> {
        private final zzanh<K> bfH;
        private final zzanh<V> bfI;
        private final zzanu<? extends Map<K, V>> bfy;

        public zza(zzamp zzampVar, Type type, zzanh<K> zzanhVar, Type type2, zzanh<V> zzanhVar2, zzanu<? extends Map<K, V>> zzanuVar) {
            this.bfH = new zzaoj(zzampVar, zzanhVar, type);
            this.bfI = new zzaoj(zzampVar, zzanhVar2, type2);
            this.bfy = zzanuVar;
        }

        private String zze(zzamv zzamvVar) {
            if (!zzamvVar.zzczi()) {
                if (zzamvVar.zzczj()) {
                    return "null";
                }
                throw new AssertionError();
            }
            zzanb zzanbVarZzczm = zzamvVar.zzczm();
            if (zzanbVarZzczm.zzczp()) {
                return String.valueOf(zzanbVarZzczm.zzcze());
            }
            if (zzanbVarZzczm.zzczo()) {
                return Boolean.toString(zzanbVarZzczm.getAsBoolean());
            }
            if (zzanbVarZzczm.zzczq()) {
                return zzanbVarZzczm.zzczf();
            }
            throw new AssertionError();
        }

        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Map<K, V> map) throws IOException {
            int i = 0;
            if (map == null) {
                zzaooVar.mo125l();
                return;
            }
            if (!zzaoe.this.bfG) {
                zzaooVar.mo123j();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    zzaooVar.zztr(String.valueOf(entry.getKey()));
                    this.bfI.zza(zzaooVar, entry.getValue());
                }
                zzaooVar.mo124k();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                zzamv zzamvVarZzcj = this.bfH.zzcj(entry2.getKey());
                arrayList.add(zzamvVarZzcj);
                arrayList2.add(entry2.getValue());
                z = (zzamvVarZzcj.zzczg() || zzamvVarZzcj.zzczh()) | z;
            }
            if (!z) {
                zzaooVar.mo123j();
                while (i < arrayList.size()) {
                    zzaooVar.zztr(zze((zzamv) arrayList.get(i)));
                    this.bfI.zza(zzaooVar, (V) arrayList2.get(i));
                    i++;
                }
                zzaooVar.mo124k();
                return;
            }
            zzaooVar.mo121h();
            while (i < arrayList.size()) {
                zzaooVar.mo121h();
                zzanw.zzb((zzamv) arrayList.get(i), zzaooVar);
                this.bfI.zza(zzaooVar, (V) arrayList2.get(i));
                zzaooVar.mo122i();
                i++;
            }
            zzaooVar.mo122i();
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
        public Map<K, V> zzb(zzaom zzaomVar) throws IOException {
            zzaon zzaonVarMo117b = zzaomVar.mo117b();
            if (zzaonVarMo117b == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            Map<K, V> mapZzczu = this.bfy.zzczu();
            if (zzaonVarMo117b != zzaon.BEGIN_ARRAY) {
                zzaomVar.beginObject();
                while (zzaomVar.hasNext()) {
                    zzanr.beV.zzi(zzaomVar);
                    K kZzb = this.bfH.zzb(zzaomVar);
                    if (mapZzczu.put(kZzb, this.bfI.zzb(zzaomVar)) != null) {
                        String strValueOf = String.valueOf(kZzb);
                        throw new zzane(new StringBuilder(String.valueOf(strValueOf).length() + 15).append("duplicate key: ").append(strValueOf).toString());
                    }
                }
                zzaomVar.endObject();
                return mapZzczu;
            }
            zzaomVar.beginArray();
            while (zzaomVar.hasNext()) {
                zzaomVar.beginArray();
                K kZzb2 = this.bfH.zzb(zzaomVar);
                if (mapZzczu.put(kZzb2, this.bfI.zzb(zzaomVar)) != null) {
                    String strValueOf2 = String.valueOf(kZzb2);
                    throw new zzane(new StringBuilder(String.valueOf(strValueOf2).length() + 15).append("duplicate key: ").append(strValueOf2).toString());
                }
                zzaomVar.endArray();
            }
            zzaomVar.endArray();
            return mapZzczu;
        }
    }

    public zzaoe(zzanp zzanpVar, boolean z) {
        this.bdR = zzanpVar;
        this.bfG = z;
    }

    private zzanh<?> zza(zzamp zzampVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? zzaok.bgc : zzampVar.zza(zzaol.zzl(type));
    }

    @Override // com.google.android.gms.internal.zzani
    public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
        Type typeM127n = zzaolVar.m127n();
        if (!Map.class.isAssignableFrom(zzaolVar.m126m())) {
            return null;
        }
        Type[] typeArrZzb = zzano.zzb(typeM127n, zzano.zzf(typeM127n));
        return new zza(zzampVar, typeArrZzb[0], zza(zzampVar, typeArrZzb[0]), typeArrZzb[1], zzampVar.zza(zzaol.zzl(typeArrZzb[1])), this.bdR.zzb(zzaolVar));
    }
}
