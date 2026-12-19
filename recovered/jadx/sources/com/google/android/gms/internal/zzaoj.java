package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
final class zzaoj<T> extends zzanh<T> {
    private final zzanh<T> bdZ;
    private final zzamp bfV;
    private final Type bfW;

    zzaoj(zzamp zzampVar, zzanh<T> zzanhVar, Type type) {
        this.bfV = zzampVar;
        this.bdZ = zzanhVar;
        this.bfW = type;
    }

    private Type zzb(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }

    @Override // com.google.android.gms.internal.zzanh
    public void zza(zzaoo zzaooVar, T t) throws IOException {
        zzanh<T> zzanhVarZza = this.bdZ;
        Type typeZzb = zzb(this.bfW, t);
        if (typeZzb != this.bfW) {
            zzanhVarZza = this.bfV.zza(zzaol.zzl(typeZzb));
            if ((zzanhVarZza instanceof zzaog.zza) && !(this.bdZ instanceof zzaog.zza)) {
                zzanhVarZza = this.bdZ;
            }
        }
        zzanhVarZza.zza(zzaooVar, t);
    }

    @Override // com.google.android.gms.internal.zzanh
    public T zzb(zzaom zzaomVar) throws IOException {
        return this.bdZ.zzb(zzaomVar);
    }
}
