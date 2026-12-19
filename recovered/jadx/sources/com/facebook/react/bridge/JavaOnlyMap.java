package com.facebook.react.bridge;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JavaOnlyMap implements ReadableMap, WritableMap {
    private final Map mBackingMap;

    /* JADX INFO: renamed from: of */
    public static JavaOnlyMap m103of(Object... keysAndValues) {
        return new JavaOnlyMap(keysAndValues);
    }

    public static JavaOnlyMap deepClone(ReadableMap map) {
        JavaOnlyMap res = new JavaOnlyMap();
        ReadableMapKeySetIterator iter = map.keySetIterator();
        while (iter.hasNextKey()) {
            String propKey = iter.nextKey();
            ReadableType type = map.getType(propKey);
            switch (type) {
                case Null:
                    res.putNull(propKey);
                    break;
                case Boolean:
                    res.putBoolean(propKey, map.getBoolean(propKey));
                    break;
                case Number:
                    res.putDouble(propKey, map.getDouble(propKey));
                    break;
                case String:
                    res.putString(propKey, map.getString(propKey));
                    break;
                case Map:
                    res.putMap(propKey, deepClone(map.getMap(propKey)));
                    break;
                case Array:
                    res.putArray(propKey, JavaOnlyArray.deepClone(map.getArray(propKey)));
                    break;
            }
        }
        return res;
    }

    private JavaOnlyMap(Object... keysAndValues) {
        if (keysAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("You must provide the same number of keys and values");
        }
        this.mBackingMap = new HashMap();
        for (int i = 0; i < keysAndValues.length; i += 2) {
            this.mBackingMap.put(keysAndValues[i], keysAndValues[i + 1]);
        }
    }

    public JavaOnlyMap() {
        this.mBackingMap = new HashMap();
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean hasKey(String name) {
        return this.mBackingMap.containsKey(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean isNull(String name) {
        return this.mBackingMap.get(name) == null;
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean getBoolean(String name) {
        return ((Boolean) this.mBackingMap.get(name)).booleanValue();
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public double getDouble(String name) {
        return ((Number) this.mBackingMap.get(name)).doubleValue();
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public int getInt(String name) {
        return ((Number) this.mBackingMap.get(name)).intValue();
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public String getString(String name) {
        return (String) this.mBackingMap.get(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableMap getMap(String name) {
        return (ReadableMap) this.mBackingMap.get(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public JavaOnlyArray getArray(String name) {
        return (JavaOnlyArray) this.mBackingMap.get(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public Dynamic getDynamic(String name) {
        return DynamicFromMap.create(this, name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableType getType(String name) {
        Object value = this.mBackingMap.get(name);
        if (value == null) {
            return ReadableType.Null;
        }
        if (value instanceof Number) {
            return ReadableType.Number;
        }
        if (value instanceof String) {
            return ReadableType.String;
        }
        if (value instanceof Boolean) {
            return ReadableType.Boolean;
        }
        if (value instanceof ReadableMap) {
            return ReadableType.Map;
        }
        if (value instanceof ReadableArray) {
            return ReadableType.Array;
        }
        if (value instanceof Dynamic) {
            return ((Dynamic) value).getType();
        }
        throw new IllegalArgumentException("Invalid value " + value.toString() + " for key " + name + "contained in JavaOnlyMap");
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableMapKeySetIterator keySetIterator() {
        return new ReadableMapKeySetIterator() { // from class: com.facebook.react.bridge.JavaOnlyMap.1
            Iterator<String> mIterator;

            {
                this.mIterator = JavaOnlyMap.this.mBackingMap.keySet().iterator();
            }

            @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
            public boolean hasNextKey() {
                return this.mIterator.hasNext();
            }

            @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
            public String nextKey() {
                return this.mIterator.next();
            }
        };
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putBoolean(String key, boolean value) {
        this.mBackingMap.put(key, Boolean.valueOf(value));
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putDouble(String key, double value) {
        this.mBackingMap.put(key, Double.valueOf(value));
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putInt(String key, int value) {
        this.mBackingMap.put(key, Integer.valueOf(value));
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putString(String key, String value) {
        this.mBackingMap.put(key, value);
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putNull(String key) {
        this.mBackingMap.put(key, null);
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putMap(String key, WritableMap value) {
        this.mBackingMap.put(key, value);
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void merge(ReadableMap source) {
        this.mBackingMap.putAll(((JavaOnlyMap) source).mBackingMap);
    }

    @Override // com.facebook.react.bridge.WritableMap
    public void putArray(String key, WritableArray value) {
        this.mBackingMap.put(key, value);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public HashMap<String, Object> toHashMap() {
        return new HashMap<>(this.mBackingMap);
    }

    public String toString() {
        return this.mBackingMap.toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JavaOnlyMap that = (JavaOnlyMap) o;
        if (this.mBackingMap != null) {
            if (this.mBackingMap.equals(that.mBackingMap)) {
                return true;
            }
        } else if (that.mBackingMap == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.mBackingMap != null) {
            return this.mBackingMap.hashCode();
        }
        return 0;
    }
}
