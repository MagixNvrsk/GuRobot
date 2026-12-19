package com.facebook.yoga;

/* JADX INFO: loaded from: classes.dex */
public class YogaMeasureOutput {
    public static long make(float width, float height) {
        int wBits = Float.floatToRawIntBits(width);
        int hBits = Float.floatToRawIntBits(height);
        return (((long) wBits) << 32) | ((long) hBits);
    }

    public static long make(int width, int height) {
        return make(width, height);
    }

    public static float getWidth(long measureOutput) {
        return Float.intBitsToFloat((int) ((-1) & (measureOutput >> 32)));
    }

    public static float getHeight(long measureOutput) {
        return Float.intBitsToFloat((int) ((-1) & measureOutput));
    }
}
