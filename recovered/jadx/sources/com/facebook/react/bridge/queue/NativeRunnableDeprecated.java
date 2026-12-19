package com.facebook.react.bridge.queue;

import com.facebook.jni.Countable;
import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class NativeRunnableDeprecated extends Countable implements Runnable {
    @Override // java.lang.Runnable
    public native void run();

    @DoNotStrip
    private NativeRunnableDeprecated() {
    }
}
