package com.facebook.react.bridge;

import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
public class ReactBridge {
    private static boolean sDidInit = false;

    public static void staticInit() {
        if (!sDidInit) {
            SoLoader.loadLibrary("reactnativejni");
            sDidInit = true;
        }
    }
}
