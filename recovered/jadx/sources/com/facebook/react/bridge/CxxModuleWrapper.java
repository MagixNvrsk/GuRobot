package com.facebook.react.bridge;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class CxxModuleWrapper extends CxxModuleWrapperBase {
    private static native CxxModuleWrapper makeDsoNative(String str, String str2);

    protected CxxModuleWrapper(HybridData hd) {
        super(hd);
    }

    public static CxxModuleWrapper makeDso(String library, String factory) {
        SoLoader.loadLibrary(library);
        String soPath = SoLoader.unpackLibraryAndDependencies(library).getAbsolutePath();
        return makeDsoNative(soPath, factory);
    }
}
