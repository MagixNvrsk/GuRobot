package com.facebook.react.bridge;

import java.lang.reflect.Constructor;
import javax.annotation.Nullable;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public class ModuleSpec {
    private final Provider<? extends NativeModule> mProvider;

    @Nullable
    private final Class<? extends NativeModule> mType;
    private static final Class[] EMPTY_SIGNATURE = new Class[0];
    private static final Class[] CONTEXT_SIGNATURE = {ReactApplicationContext.class};

    public static ModuleSpec simple(final Class<? extends NativeModule> type) {
        return new ModuleSpec(type, new ConstructorProvider(type, EMPTY_SIGNATURE) { // from class: com.facebook.react.bridge.ModuleSpec.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // javax.inject.Provider
            public NativeModule get() {
                try {
                    return getConstructor(type, ModuleSpec.EMPTY_SIGNATURE).newInstance(new Object[0]);
                } catch (Exception e) {
                    throw new RuntimeException("ModuleSpec with class: " + type.getName(), e);
                }
            }
        });
    }

    public static ModuleSpec simple(final Class<? extends NativeModule> type, final ReactApplicationContext context) {
        return new ModuleSpec(type, new ConstructorProvider(type, CONTEXT_SIGNATURE) { // from class: com.facebook.react.bridge.ModuleSpec.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // javax.inject.Provider
            public NativeModule get() {
                try {
                    return getConstructor(type, ModuleSpec.CONTEXT_SIGNATURE).newInstance(context);
                } catch (Exception e) {
                    throw new RuntimeException("ModuleSpec with class: " + type.getName(), e);
                }
            }
        });
    }

    public static ModuleSpec viewManagerSpec(Provider<? extends NativeModule> provider) {
        return new ModuleSpec(null, provider);
    }

    public static ModuleSpec nativeModuleSpec(Class<? extends NativeModule> type, Provider<? extends NativeModule> provider) {
        return new ModuleSpec(type, provider);
    }

    private ModuleSpec(@Nullable Class<? extends NativeModule> type, Provider<? extends NativeModule> provider) {
        this.mType = type;
        this.mProvider = provider;
    }

    @Nullable
    public Class<? extends NativeModule> getType() {
        return this.mType;
    }

    public Provider<? extends NativeModule> getProvider() {
        return this.mProvider;
    }

    private static abstract class ConstructorProvider implements Provider<NativeModule> {

        @Nullable
        protected Constructor<? extends NativeModule> mConstructor;

        public ConstructorProvider(Class<? extends NativeModule> type, Class[] signature) {
        }

        protected Constructor<? extends NativeModule> getConstructor(Class<? extends NativeModule> mType, Class[] signature) throws NoSuchMethodException {
            return this.mConstructor != null ? this.mConstructor : mType.getConstructor(signature);
        }
    }
}
