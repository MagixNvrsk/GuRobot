package com.facebook.yoga;

/* JADX INFO: loaded from: classes.dex */
public class YogaConstants {
    public static final float UNDEFINED = 1.0E21f;

    public static boolean isUndefined(float value) {
        return Float.compare(value, 1.0E9f) >= 0 || Float.compare(value, -1.0E9f) <= 0;
    }

    public static boolean isUndefined(YogaValue value) {
        return value.unit == YogaUnit.UNDEFINED;
    }
}
