package com.facebook.react.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapBuilder {
    public static <K, V> HashMap<K, V> newHashMap() {
        return new HashMap<>();
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m104of() {
        return newHashMap();
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m105of(K k1, V v1) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        return mapM104of;
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m106of(K k1, V v1, K k2, V v2) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        mapM104of.put(k2, v2);
        return mapM104of;
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m107of(K k1, V v1, K k2, V v2, K k3, V v3) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        mapM104of.put(k2, v2);
        mapM104of.put(k3, v3);
        return mapM104of;
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m108of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        mapM104of.put(k2, v2);
        mapM104of.put(k3, v3);
        mapM104of.put(k4, v4);
        return mapM104of;
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m109of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        mapM104of.put(k2, v2);
        mapM104of.put(k3, v3);
        mapM104of.put(k4, v4);
        mapM104of.put(k5, v5);
        return mapM104of;
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m110of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        mapM104of.put(k2, v2);
        mapM104of.put(k3, v3);
        mapM104of.put(k4, v4);
        mapM104of.put(k5, v5);
        mapM104of.put(k6, v6);
        return mapM104of;
    }

    /* JADX INFO: renamed from: of */
    public static <K, V> Map<K, V> m111of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        Map<K, V> mapM104of = m104of();
        mapM104of.put(k1, v1);
        mapM104of.put(k2, v2);
        mapM104of.put(k3, v3);
        mapM104of.put(k4, v4);
        mapM104of.put(k5, v5);
        mapM104of.put(k6, v6);
        mapM104of.put(k7, v7);
        return mapM104of;
    }

    public static <K, V> Builder<K, V> builder() {
        return new Builder<>();
    }

    public static final class Builder<K, V> {
        private Map mMap;
        private boolean mUnderConstruction;

        private Builder() {
            this.mMap = MapBuilder.newHashMap();
            this.mUnderConstruction = true;
        }

        public Builder<K, V> put(K k, V v) {
            if (!this.mUnderConstruction) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.mMap.put(k, v);
            return this;
        }

        public Map<K, V> build() {
            if (!this.mUnderConstruction) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.mUnderConstruction = false;
            return this.mMap;
        }
    }
}
