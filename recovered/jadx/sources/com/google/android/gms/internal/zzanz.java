package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zzanz implements zzani {
    private final zzanp bdR;

    private static final class zza<E> extends zzanh<Collection<E>> {
        private final zzanh<E> bfx;
        private final zzanu<? extends Collection<E>> bfy;

        public zza(zzamp zzampVar, Type type, zzanh<E> zzanhVar, zzanu<? extends Collection<E>> zzanuVar) {
            this.bfx = new zzaoj(zzampVar, zzanhVar, type);
            this.bfy = zzanuVar;
        }

        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                zzaooVar.mo125l();
                return;
            }
            zzaooVar.mo121h();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.bfx.zza(zzaooVar, it.next());
            }
            zzaooVar.mo122i();
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
        public Collection<E> zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            Collection<E> collectionZzczu = this.bfy.zzczu();
            zzaomVar.beginArray();
            while (zzaomVar.hasNext()) {
                collectionZzczu.add(this.bfx.zzb(zzaomVar));
            }
            zzaomVar.endArray();
            return collectionZzczu;
        }
    }

    public zzanz(zzanp zzanpVar) {
        this.bdR = zzanpVar;
    }

    @Override // com.google.android.gms.internal.zzani
    public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
        Type typeM127n = zzaolVar.m127n();
        Class<? super T> clsM126m = zzaolVar.m126m();
        if (!Collection.class.isAssignableFrom(clsM126m)) {
            return null;
        }
        Type typeZza = zzano.zza(typeM127n, (Class<?>) clsM126m);
        return new zza(zzampVar, typeZza, zzampVar.zza(zzaol.zzl(typeZza)), this.bdR.zzb(zzaolVar));
    }
}
