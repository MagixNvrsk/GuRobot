package com.google.android.gms.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class zzanp {
    private final Map<Type, zzamr<?>> bed;

    public zzanp(Map<Type, zzamr<?>> map) {
        this.bed = map;
    }

    private <T> zzanu<T> zzc(final Type type, Class<? super T> cls) {
        if (!Collection.class.isAssignableFrom(cls)) {
            if (!Map.class.isAssignableFrom(cls)) {
                return null;
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.12
                    @Override // com.google.android.gms.internal.zzanu
                    public T zzczu() {
                        return (T) new TreeMap();
                    }
                };
            }
            return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(zzaol.zzl(((ParameterizedType) type).getActualTypeArguments()[0]).m126m())) ? new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.3
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    return (T) new zzant();
                }
            } : new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.2
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    return (T) new LinkedHashMap();
                }
            };
        }
        if (SortedSet.class.isAssignableFrom(cls)) {
            return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.7
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    return (T) new TreeSet();
                }
            };
        }
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.8
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    if (!(type instanceof ParameterizedType)) {
                        String strValueOf = String.valueOf(type.toString());
                        throw new zzamw(strValueOf.length() != 0 ? "Invalid EnumSet type: ".concat(strValueOf) : new String("Invalid EnumSet type: "));
                    }
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return (T) EnumSet.noneOf((Class) type2);
                    }
                    String strValueOf2 = String.valueOf(type.toString());
                    throw new zzamw(strValueOf2.length() != 0 ? "Invalid EnumSet type: ".concat(strValueOf2) : new String("Invalid EnumSet type: "));
                }
            };
        }
        if (Set.class.isAssignableFrom(cls)) {
            return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.9
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    return (T) new LinkedHashSet();
                }
            };
        }
        return Queue.class.isAssignableFrom(cls) ? new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.10
            @Override // com.google.android.gms.internal.zzanu
            public T zzczu() {
                return (T) new LinkedList();
            }
        } : new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.11
            @Override // com.google.android.gms.internal.zzanu
            public T zzczu() {
                return (T) new ArrayList();
            }
        };
    }

    private <T> zzanu<T> zzd(final Type type, final Class<? super T> cls) {
        return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.4
            private final zzanx beG = zzanx.zzczz();

            @Override // com.google.android.gms.internal.zzanu
            public T zzczu() {
                try {
                    return (T) this.beG.zzf(cls);
                } catch (Exception e) {
                    String strValueOf = String.valueOf(type);
                    throw new RuntimeException(new StringBuilder(String.valueOf(strValueOf).length() + 116).append("Unable to invoke no-args constructor for ").append(strValueOf).append(". ").append("Register an InstanceCreator with Gson for this type may fix this problem.").toString(), e);
                }
            }
        };
    }

    private <T> zzanu<T> zzl(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.6
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        String strValueOf = String.valueOf(declaredConstructor);
                        throw new RuntimeException(new StringBuilder(String.valueOf(strValueOf).length() + 30).append("Failed to invoke ").append(strValueOf).append(" with no args").toString(), e2);
                    } catch (InvocationTargetException e3) {
                        String strValueOf2 = String.valueOf(declaredConstructor);
                        throw new RuntimeException(new StringBuilder(String.valueOf(strValueOf2).length() + 30).append("Failed to invoke ").append(strValueOf2).append(" with no args").toString(), e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    public String toString() {
        return this.bed.toString();
    }

    public <T> zzanu<T> zzb(zzaol<T> zzaolVar) {
        final Type typeM127n = zzaolVar.m127n();
        Class<? super T> clsM126m = zzaolVar.m126m();
        final zzamr<?> zzamrVar = this.bed.get(typeM127n);
        if (zzamrVar != null) {
            return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.1
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    return (T) zzamrVar.zza(typeM127n);
                }
            };
        }
        final zzamr<?> zzamrVar2 = this.bed.get(clsM126m);
        if (zzamrVar2 != null) {
            return new zzanu<T>() { // from class: com.google.android.gms.internal.zzanp.5
                @Override // com.google.android.gms.internal.zzanu
                public T zzczu() {
                    return (T) zzamrVar2.zza(typeM127n);
                }
            };
        }
        zzanu<T> zzanuVarZzl = zzl(clsM126m);
        if (zzanuVarZzl != null) {
            return zzanuVarZzl;
        }
        zzanu<T> zzanuVarZzc = zzc(typeM127n, clsM126m);
        return zzanuVarZzc == null ? zzd(typeM127n, clsM126m) : zzanuVarZzc;
    }
}
