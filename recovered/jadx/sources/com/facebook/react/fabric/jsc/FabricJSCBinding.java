package com.facebook.react.fabric.jsc;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.fabric.FabricBinding;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class FabricJSCBinding implements FabricBinding {
    private final HybridData mHybridData = initHybrid();

    private static native HybridData initHybrid();

    private native void installFabric(long j, Object obj);

    @Override // com.facebook.react.fabric.FabricBinding
    public native long createEventTarget(long j, long j2);

    @Override // com.facebook.react.fabric.FabricBinding
    public native void dispatchEventToTarget(long j, long j2, long j3, String str, NativeMap nativeMap);

    @Override // com.facebook.react.fabric.FabricBinding
    public native void releaseEventHandler(long j, long j2);

    @Override // com.facebook.react.fabric.FabricBinding
    public native void releaseEventTarget(long j, long j2);

    static {
        SoLoader.loadLibrary("fabricjscjni");
    }

    @Override // com.facebook.react.fabric.FabricBinding
    public void installFabric(JavaScriptContextHolder jsContext, FabricUIManager fabricModule) {
        fabricModule.setBinding(this);
        installFabric(jsContext.get(), fabricModule);
    }
}
