package com.facebook.react.bridge;

import com.facebook.infer.annotation.Assertions;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JSIModuleRegistry {
    private final Map<Class, JSIModuleHolder> mModules = new HashMap();

    public <T extends JSIModule> T getModule(Class<T> moduleClass) {
        JSIModuleHolder jsiModuleHolder = this.mModules.get(moduleClass);
        if (jsiModuleHolder == null) {
            throw new IllegalArgumentException("Unable to find JSIModule for class " + moduleClass);
        }
        return (T) Assertions.assertNotNull(jsiModuleHolder.getJSIModule());
    }

    public void registerModules(List<JSIModuleSpec> jsiModules) {
        for (JSIModuleSpec spec : jsiModules) {
            this.mModules.put(spec.getJSIModuleClass(), new JSIModuleHolder(spec));
        }
    }

    public void notifyJSInstanceDestroy() {
        for (JSIModuleHolder moduleHolder : this.mModules.values()) {
            moduleHolder.notifyJSInstanceDestroy();
        }
    }
}
