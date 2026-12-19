package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
public final class zzaob implements zzani {
    private final zzanp bdR;

    public zzaob(zzanp zzanpVar) {
        this.bdR = zzanpVar;
    }

    static zzanh<?> zza(zzanp zzanpVar, zzamp zzampVar, zzaol<?> zzaolVar, zzanj zzanjVar) {
        Class<?> clsValue = zzanjVar.value();
        if (zzanh.class.isAssignableFrom(clsValue)) {
            return (zzanh) zzanpVar.zzb(zzaol.zzr(clsValue)).zzczu();
        }
        if (zzani.class.isAssignableFrom(clsValue)) {
            return ((zzani) zzanpVar.zzb(zzaol.zzr(clsValue)).zzczu()).zza(zzampVar, zzaolVar);
        }
        throw new IllegalArgumentException("@JsonAdapter value must be TypeAdapter or TypeAdapterFactory reference.");
    }

    @Override // com.google.android.gms.internal.zzani
    public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
        zzanj zzanjVar = (zzanj) zzaolVar.m126m().getAnnotation(zzanj.class);
        if (zzanjVar == null) {
            return null;
        }
        return (zzanh<T>) zza(this.bdR, zzampVar, zzaolVar, zzanjVar);
    }
}
