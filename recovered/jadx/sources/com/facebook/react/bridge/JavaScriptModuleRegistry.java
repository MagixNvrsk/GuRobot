package com.facebook.react.bridge;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class JavaScriptModuleRegistry {
    private final HashMap<Class<? extends JavaScriptModule>, JavaScriptModule> mModuleInstances = new HashMap<>();

    public synchronized <T extends JavaScriptModule> T getJavaScriptModule(CatalystInstance catalystInstance, Class<T> cls) {
        T t;
        t = (T) this.mModuleInstances.get(cls);
        if (t == null) {
            JavaScriptModule javaScriptModule = (JavaScriptModule) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new JavaScriptModuleInvocationHandler(catalystInstance, cls));
            this.mModuleInstances.put(cls, javaScriptModule);
            t = (T) javaScriptModule;
        }
        return t;
    }

    private static class JavaScriptModuleInvocationHandler implements InvocationHandler {
        private final CatalystInstance mCatalystInstance;
        private final Class<? extends JavaScriptModule> mModuleInterface;

        @Nullable
        private String mName;

        public JavaScriptModuleInvocationHandler(CatalystInstance catalystInstance, Class<? extends JavaScriptModule> moduleInterface) {
            this.mCatalystInstance = catalystInstance;
            this.mModuleInterface = moduleInterface;
        }

        private String getJSModuleName() {
            if (this.mName == null) {
                String name = this.mModuleInterface.getSimpleName();
                int dollarSignIndex = name.lastIndexOf(36);
                if (dollarSignIndex != -1) {
                    name = name.substring(dollarSignIndex + 1);
                }
                this.mName = name;
            }
            return this.mName;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object proxy, Method method, @Nullable Object[] args) throws Throwable {
            NativeArray jsArgs = args != null ? Arguments.fromJavaArgs(args) : new WritableNativeArray();
            this.mCatalystInstance.callFunction(getJSModuleName(), method.getName(), jsArgs);
            return null;
        }
    }
}
