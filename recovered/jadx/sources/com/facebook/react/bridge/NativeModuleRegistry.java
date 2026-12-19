package com.facebook.react.bridge;

import com.facebook.infer.annotation.Assertions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NativeModuleRegistry {
    private final ArrayList<ModuleHolder> mBatchCompleteListenerModules;
    private final Map<Class<? extends NativeModule>, ModuleHolder> mModules;
    private final ReactApplicationContext mReactApplicationContext;

    public NativeModuleRegistry(ReactApplicationContext reactApplicationContext, Map<Class<? extends NativeModule>, ModuleHolder> modules, ArrayList<ModuleHolder> batchCompleteListenerModules) {
        this.mReactApplicationContext = reactApplicationContext;
        this.mModules = modules;
        this.mBatchCompleteListenerModules = batchCompleteListenerModules;
    }

    private Map<Class<? extends NativeModule>, ModuleHolder> getModuleMap() {
        return this.mModules;
    }

    private ReactApplicationContext getReactApplicationContext() {
        return this.mReactApplicationContext;
    }

    private ArrayList<ModuleHolder> getBatchCompleteListenerModules() {
        return this.mBatchCompleteListenerModules;
    }

    Collection<JavaModuleWrapper> getJavaModules(JSInstance jsInstance) {
        ArrayList<JavaModuleWrapper> javaModules = new ArrayList<>();
        for (Map.Entry<Class<? extends NativeModule>, ModuleHolder> entry : this.mModules.entrySet()) {
            Class<? extends NativeModule> type = entry.getKey();
            if (!CxxModuleWrapperBase.class.isAssignableFrom(type)) {
                javaModules.add(new JavaModuleWrapper(jsInstance, type, entry.getValue()));
            }
        }
        return javaModules;
    }

    Collection<ModuleHolder> getCxxModules() {
        ArrayList<ModuleHolder> cxxModules = new ArrayList<>();
        for (Map.Entry<Class<? extends NativeModule>, ModuleHolder> entry : this.mModules.entrySet()) {
            Class<?> type = entry.getKey();
            if (CxxModuleWrapperBase.class.isAssignableFrom(type)) {
                cxxModules.add(entry.getValue());
            }
        }
        return cxxModules;
    }

    void registerModules(NativeModuleRegistry newRegister) {
        Assertions.assertCondition(this.mReactApplicationContext.equals(newRegister.getReactApplicationContext()), "Extending native modules with non-matching application contexts.");
        Map<Class<? extends NativeModule>, ModuleHolder> newModules = newRegister.getModuleMap();
        ArrayList<ModuleHolder> batchCompleteListeners = newRegister.getBatchCompleteListenerModules();
        for (Map.Entry<Class<? extends NativeModule>, ModuleHolder> entry : newModules.entrySet()) {
            Class<? extends NativeModule> key = entry.getKey();
            if (!this.mModules.containsKey(key)) {
                ModuleHolder value = entry.getValue();
                if (batchCompleteListeners.contains(value)) {
                    this.mBatchCompleteListenerModules.add(value);
                }
                this.mModules.put(key, value);
            }
        }
    }

    void notifyJSInstanceDestroy() {
        this.mReactApplicationContext.assertOnNativeModulesQueueThread();
        com.facebook.systrace.Systrace.beginSection(0L, "NativeModuleRegistry_notifyJSInstanceDestroy");
        try {
            for (ModuleHolder module : this.mModules.values()) {
                module.destroy();
            }
            com.facebook.systrace.Systrace.endSection(0L);
        } catch (Throwable th) {
            com.facebook.systrace.Systrace.endSection(0L);
            throw th;
        }
    }

    void notifyJSInstanceInitialized() {
        this.mReactApplicationContext.assertOnNativeModulesQueueThread("From version React Native v0.44, native modules are explicitly not initialized on the UI thread. See https://github.com/facebook/react-native/wiki/Breaking-Changes#d4611211-reactnativeandroidbreaking-move-nativemodule-initialization-off-ui-thread---aaachiuuu  for more details.");
        ReactMarker.logMarker(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_START);
        com.facebook.systrace.Systrace.beginSection(0L, "NativeModuleRegistry_notifyJSInstanceInitialized");
        try {
            for (ModuleHolder module : this.mModules.values()) {
                module.markInitializable();
            }
            com.facebook.systrace.Systrace.endSection(0L);
            ReactMarker.logMarker(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_END);
        } catch (Throwable th) {
            com.facebook.systrace.Systrace.endSection(0L);
            ReactMarker.logMarker(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_END);
            throw th;
        }
    }

    public void onBatchComplete() {
        for (ModuleHolder moduleHolder : this.mBatchCompleteListenerModules) {
            if (moduleHolder.hasInstance()) {
                ((OnBatchCompleteListener) moduleHolder.getModule()).onBatchComplete();
            }
        }
    }

    public <T extends NativeModule> boolean hasModule(Class<T> moduleInterface) {
        return this.mModules.containsKey(moduleInterface);
    }

    public <T extends NativeModule> T getModule(Class<T> cls) {
        return (T) ((ModuleHolder) Assertions.assertNotNull(this.mModules.get(cls), cls.getSimpleName())).getModule();
    }

    public List<NativeModule> getAllModules() {
        List<NativeModule> modules = new ArrayList<>();
        for (ModuleHolder module : this.mModules.values()) {
            modules.add(module.getModule());
        }
        return modules;
    }
}
