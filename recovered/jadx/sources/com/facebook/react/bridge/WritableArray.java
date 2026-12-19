package com.facebook.react.bridge;

/* JADX INFO: loaded from: classes.dex */
public interface WritableArray extends ReadableArray {
    void pushArray(WritableArray writableArray);

    void pushBoolean(boolean z);

    void pushDouble(double d);

    void pushInt(int i);

    void pushMap(WritableMap writableMap);

    void pushNull();

    void pushString(String str);
}
