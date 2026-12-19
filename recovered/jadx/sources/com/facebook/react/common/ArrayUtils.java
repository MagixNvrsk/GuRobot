package com.facebook.react.common;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ArrayUtils {
    public static float[] copyArray(float[] array) {
        if (array == null) {
            return null;
        }
        return Arrays.copyOf(array, array.length);
    }

    public static int[] copyListToArray(List<Integer> list) {
        int[] array = new int[list.size()];
        for (int t = 0; t < list.size(); t++) {
            array[t] = list.get(t).intValue();
        }
        return array;
    }
}
