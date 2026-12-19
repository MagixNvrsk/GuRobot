package com.facebook.react.bridge;

import android.os.Bundle;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class Arguments {
    private static Object makeNativeObject(Object object) {
        if (object == null) {
            return null;
        }
        if ((object instanceof Float) || (object instanceof Long) || (object instanceof Byte) || (object instanceof Short)) {
            return new Double(((Number) object).doubleValue());
        }
        if (object.getClass().isArray()) {
            return makeNativeArray(object);
        }
        if (object instanceof List) {
            return makeNativeArray((List) object);
        }
        if (object instanceof Map) {
            return makeNativeMap((Map<String, Object>) object);
        }
        if (object instanceof Bundle) {
            return makeNativeMap((Bundle) object);
        }
        return object;
    }

    public static WritableNativeArray makeNativeArray(List objects) {
        WritableNativeArray nativeArray = new WritableNativeArray();
        if (objects != null) {
            Iterator it = objects.iterator();
            while (it.hasNext()) {
                Object elem = makeNativeObject(it.next());
                if (elem == null) {
                    nativeArray.pushNull();
                } else if (elem instanceof Boolean) {
                    nativeArray.pushBoolean(((Boolean) elem).booleanValue());
                } else if (elem instanceof Integer) {
                    nativeArray.pushInt(((Integer) elem).intValue());
                } else if (elem instanceof Double) {
                    nativeArray.pushDouble(((Double) elem).doubleValue());
                } else if (elem instanceof String) {
                    nativeArray.pushString((String) elem);
                } else if (elem instanceof WritableNativeArray) {
                    nativeArray.pushArray((WritableNativeArray) elem);
                } else if (elem instanceof WritableNativeMap) {
                    nativeArray.pushMap((WritableNativeMap) elem);
                } else {
                    throw new IllegalArgumentException("Could not convert " + elem.getClass());
                }
            }
        }
        return nativeArray;
    }

    public static <T> WritableNativeArray makeNativeArray(final Object objects) {
        return objects == null ? new WritableNativeArray() : makeNativeArray((List) new AbstractList() { // from class: com.facebook.react.bridge.Arguments.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return Array.getLength(objects);
            }

            @Override // java.util.AbstractList, java.util.List
            public Object get(int index) {
                return Array.get(objects, index);
            }
        });
    }

    private static void addEntry(WritableNativeMap nativeMap, String key, Object value) {
        Object value2 = makeNativeObject(value);
        if (value2 == null) {
            nativeMap.putNull(key);
            return;
        }
        if (value2 instanceof Boolean) {
            nativeMap.putBoolean(key, ((Boolean) value2).booleanValue());
            return;
        }
        if (value2 instanceof Integer) {
            nativeMap.putInt(key, ((Integer) value2).intValue());
            return;
        }
        if (value2 instanceof Number) {
            nativeMap.putDouble(key, ((Number) value2).doubleValue());
            return;
        }
        if (value2 instanceof String) {
            nativeMap.putString(key, (String) value2);
        } else if (value2 instanceof WritableNativeArray) {
            nativeMap.putArray(key, (WritableNativeArray) value2);
        } else {
            if (value2 instanceof WritableNativeMap) {
                nativeMap.putMap(key, (WritableNativeMap) value2);
                return;
            }
            throw new IllegalArgumentException("Could not convert " + value2.getClass());
        }
    }

    public static WritableNativeMap makeNativeMap(Map<String, Object> objects) {
        WritableNativeMap nativeMap = new WritableNativeMap();
        if (objects != null) {
            for (Map.Entry<String, Object> entry : objects.entrySet()) {
                addEntry(nativeMap, entry.getKey(), entry.getValue());
            }
        }
        return nativeMap;
    }

    public static WritableNativeMap makeNativeMap(Bundle bundle) {
        WritableNativeMap nativeMap = new WritableNativeMap();
        if (bundle != null) {
            for (String key : bundle.keySet()) {
                addEntry(nativeMap, key, bundle.get(key));
            }
        }
        return nativeMap;
    }

    public static WritableArray createArray() {
        return new WritableNativeArray();
    }

    public static WritableMap createMap() {
        return new WritableNativeMap();
    }

    public static WritableNativeArray fromJavaArgs(Object[] args) {
        WritableNativeArray arguments = new WritableNativeArray();
        for (Object argument : args) {
            if (argument == null) {
                arguments.pushNull();
            } else {
                Class<?> cls = argument.getClass();
                if (cls == Boolean.class) {
                    arguments.pushBoolean(((Boolean) argument).booleanValue());
                } else if (cls == Integer.class) {
                    arguments.pushDouble(((Integer) argument).doubleValue());
                } else if (cls == Double.class) {
                    arguments.pushDouble(((Double) argument).doubleValue());
                } else if (cls == Float.class) {
                    arguments.pushDouble(((Float) argument).doubleValue());
                } else if (cls == String.class) {
                    arguments.pushString(argument.toString());
                } else if (cls == WritableNativeMap.class) {
                    arguments.pushMap((WritableNativeMap) argument);
                } else if (cls == WritableNativeArray.class) {
                    arguments.pushArray((WritableNativeArray) argument);
                } else {
                    throw new RuntimeException("Cannot convert argument of type " + cls);
                }
            }
        }
        return arguments;
    }

    public static WritableArray fromArray(Object array) {
        int i = 0;
        WritableArray catalystArray = createArray();
        if (array instanceof String[]) {
            String[] strArr = (String[]) array;
            int length = strArr.length;
            while (i < length) {
                String v = strArr[i];
                catalystArray.pushString(v);
                i++;
            }
        } else if (array instanceof Bundle[]) {
            Bundle[] bundleArr = (Bundle[]) array;
            int length2 = bundleArr.length;
            while (i < length2) {
                Bundle v2 = bundleArr[i];
                catalystArray.pushMap(fromBundle(v2));
                i++;
            }
        } else if (array instanceof int[]) {
            int[] iArr = (int[]) array;
            int length3 = iArr.length;
            while (i < length3) {
                int v3 = iArr[i];
                catalystArray.pushInt(v3);
                i++;
            }
        } else if (array instanceof float[]) {
            float[] fArr = (float[]) array;
            int length4 = fArr.length;
            while (i < length4) {
                float v4 = fArr[i];
                catalystArray.pushDouble(v4);
                i++;
            }
        } else if (array instanceof double[]) {
            double[] dArr = (double[]) array;
            int length5 = dArr.length;
            while (i < length5) {
                double v5 = dArr[i];
                catalystArray.pushDouble(v5);
                i++;
            }
        } else if (array instanceof boolean[]) {
            boolean[] zArr = (boolean[]) array;
            int length6 = zArr.length;
            while (i < length6) {
                boolean v6 = zArr[i];
                catalystArray.pushBoolean(v6);
                i++;
            }
        } else {
            throw new IllegalArgumentException("Unknown array type " + array.getClass());
        }
        return catalystArray;
    }

    public static WritableArray fromList(List list) {
        WritableArray catalystArray = createArray();
        for (Object obj : list) {
            if (obj == null) {
                catalystArray.pushNull();
            } else if (obj.getClass().isArray()) {
                catalystArray.pushArray(fromArray(obj));
            } else if (obj instanceof Bundle) {
                catalystArray.pushMap(fromBundle((Bundle) obj));
            } else if (obj instanceof List) {
                catalystArray.pushArray(fromList((List) obj));
            } else if (obj instanceof String) {
                catalystArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                catalystArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Number) {
                catalystArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                catalystArray.pushBoolean(((Boolean) obj).booleanValue());
            } else {
                throw new IllegalArgumentException("Unknown value type " + obj.getClass());
            }
        }
        return catalystArray;
    }

    public static WritableMap fromBundle(Bundle bundle) {
        WritableMap map = createMap();
        for (String key : bundle.keySet()) {
            Object value = bundle.get(key);
            if (value == null) {
                map.putNull(key);
            } else if (value.getClass().isArray()) {
                map.putArray(key, fromArray(value));
            } else if (value instanceof String) {
                map.putString(key, (String) value);
            } else if (value instanceof Number) {
                if (value instanceof Integer) {
                    map.putInt(key, ((Integer) value).intValue());
                } else {
                    map.putDouble(key, ((Number) value).doubleValue());
                }
            } else if (value instanceof Boolean) {
                map.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Bundle) {
                map.putMap(key, fromBundle((Bundle) value));
            } else if (value instanceof List) {
                map.putArray(key, fromList((List) value));
            } else {
                throw new IllegalArgumentException("Could not convert " + value.getClass());
            }
        }
        return map;
    }

    @Nullable
    public static ArrayList toList(@Nullable ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList list = new ArrayList();
        for (int i = 0; i < readableArray.size(); i++) {
            switch (readableArray.getType(i)) {
                case Null:
                    list.add(null);
                    break;
                case Boolean:
                    list.add(Boolean.valueOf(readableArray.getBoolean(i)));
                    break;
                case Number:
                    double number = readableArray.getDouble(i);
                    if (number == Math.rint(number)) {
                        list.add(Integer.valueOf((int) number));
                    } else {
                        list.add(Double.valueOf(number));
                    }
                    break;
                case String:
                    list.add(readableArray.getString(i));
                    break;
                case Map:
                    list.add(toBundle(readableArray.getMap(i)));
                    break;
                case Array:
                    list.add(toList(readableArray.getArray(i)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object in array.");
            }
        }
        return list;
    }

    @Nullable
    public static Bundle toBundle(@Nullable ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator iterator = readableMap.keySetIterator();
        Bundle bundle = new Bundle();
        while (iterator.hasNextKey()) {
            String key = iterator.nextKey();
            ReadableType readableType = readableMap.getType(key);
            switch (readableType) {
                case Null:
                    bundle.putString(key, null);
                    break;
                case Boolean:
                    bundle.putBoolean(key, readableMap.getBoolean(key));
                    break;
                case Number:
                    bundle.putDouble(key, readableMap.getDouble(key));
                    break;
                case String:
                    bundle.putString(key, readableMap.getString(key));
                    break;
                case Map:
                    bundle.putBundle(key, toBundle(readableMap.getMap(key)));
                    break;
                case Array:
                    bundle.putSerializable(key, toList(readableMap.getArray(key)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object with key: " + key + ".");
            }
        }
        return bundle;
    }
}
