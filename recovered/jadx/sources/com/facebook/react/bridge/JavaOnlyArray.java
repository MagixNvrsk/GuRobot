package com.facebook.react.bridge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JavaOnlyArray implements ReadableArray, WritableArray {
    private final List mBackingList;

    public static JavaOnlyArray from(List list) {
        return new JavaOnlyArray(list);
    }

    /* JADX INFO: renamed from: of */
    public static JavaOnlyArray m102of(Object... values) {
        return new JavaOnlyArray(values);
    }

    public static JavaOnlyArray deepClone(ReadableArray ary) {
        JavaOnlyArray res = new JavaOnlyArray();
        int size = ary.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = ary.getType(i);
            switch (type) {
                case Null:
                    res.pushNull();
                    break;
                case Boolean:
                    res.pushBoolean(ary.getBoolean(i));
                    break;
                case Number:
                    res.pushDouble(ary.getDouble(i));
                    break;
                case String:
                    res.pushString(ary.getString(i));
                    break;
                case Map:
                    res.pushMap(JavaOnlyMap.deepClone(ary.getMap(i)));
                    break;
                case Array:
                    res.pushArray(deepClone(ary.getArray(i)));
                    break;
            }
        }
        return res;
    }

    private JavaOnlyArray(Object... values) {
        this.mBackingList = Arrays.asList(values);
    }

    private JavaOnlyArray(List list) {
        this.mBackingList = new ArrayList(list);
    }

    public JavaOnlyArray() {
        this.mBackingList = new ArrayList();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public int size() {
        return this.mBackingList.size();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public boolean isNull(int index) {
        return this.mBackingList.get(index) == null;
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public double getDouble(int index) {
        return ((Number) this.mBackingList.get(index)).doubleValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public int getInt(int index) {
        return ((Number) this.mBackingList.get(index)).intValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public String getString(int index) {
        return (String) this.mBackingList.get(index);
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public JavaOnlyArray getArray(int index) {
        return (JavaOnlyArray) this.mBackingList.get(index);
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public boolean getBoolean(int index) {
        return ((Boolean) this.mBackingList.get(index)).booleanValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public JavaOnlyMap getMap(int index) {
        return (JavaOnlyMap) this.mBackingList.get(index);
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public Dynamic getDynamic(int index) {
        return DynamicFromArray.create(this, index);
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public ReadableType getType(int index) {
        Object object = this.mBackingList.get(index);
        if (object == null) {
            return ReadableType.Null;
        }
        if (object instanceof Boolean) {
            return ReadableType.Boolean;
        }
        if ((object instanceof Double) || (object instanceof Float) || (object instanceof Integer)) {
            return ReadableType.Number;
        }
        if (object instanceof String) {
            return ReadableType.String;
        }
        if (object instanceof ReadableArray) {
            return ReadableType.Array;
        }
        if (object instanceof ReadableMap) {
            return ReadableType.Map;
        }
        return null;
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushBoolean(boolean value) {
        this.mBackingList.add(Boolean.valueOf(value));
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushDouble(double value) {
        this.mBackingList.add(Double.valueOf(value));
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushInt(int value) {
        this.mBackingList.add(Integer.valueOf(value));
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushString(String value) {
        this.mBackingList.add(value);
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushArray(WritableArray array) {
        this.mBackingList.add(array);
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushMap(WritableMap map) {
        this.mBackingList.add(map);
    }

    @Override // com.facebook.react.bridge.WritableArray
    public void pushNull() {
        this.mBackingList.add(null);
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public ArrayList<Object> toArrayList() {
        return new ArrayList<>(this.mBackingList);
    }

    public String toString() {
        return this.mBackingList.toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JavaOnlyArray that = (JavaOnlyArray) o;
        if (this.mBackingList != null) {
            if (this.mBackingList.equals(that.mBackingList)) {
                return true;
            }
        } else if (that.mBackingList == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.mBackingList != null) {
            return this.mBackingList.hashCode();
        }
        return 0;
    }
}
