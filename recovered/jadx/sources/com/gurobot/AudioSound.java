package com.gurobot;

/* JADX INFO: loaded from: classes.dex */
public class AudioSound {
    public native void initSound(String str, String str2, String str3);

    static {
        System.loadLibrary("sound");
    }
}
