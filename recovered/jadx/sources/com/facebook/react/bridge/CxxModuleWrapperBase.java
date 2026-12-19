package com.facebook.react.bridge;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class CxxModuleWrapperBase implements NativeModule {

    @DoNotStrip
    private HybridData mHybridData;

    @Override // com.facebook.react.bridge.NativeModule
    public native String getName();

    static {
        ReactBridge.staticInit();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void initialize() {
    }

    @Override // com.facebook.react.bridge.NativeModule
    public boolean canOverrideExistingModule() {
        return false;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        this.mHybridData.resetNative();
    }

    protected CxxModuleWrapperBase(HybridData hd) {
        this.mHybridData = hd;
    }

    protected void resetModule(HybridData hd) {
        if (hd != this.mHybridData) {
            this.mHybridData.resetNative();
            this.mHybridData = hd;
        }
    }
}
