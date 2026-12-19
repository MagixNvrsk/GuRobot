package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.systrace.SystraceMessage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class JavaModuleWrapper {
    private final JSInstance mJSInstance;
    private final Class<? extends NativeModule> mModuleClass;
    private final ModuleHolder mModuleHolder;
    private final ArrayList<NativeModule.NativeMethod> mMethods = new ArrayList<>();
    private final ArrayList<MethodDescriptor> mDescs = new ArrayList<>();

    @DoNotStrip
    public class MethodDescriptor {

        @DoNotStrip
        Method method;

        @DoNotStrip
        String name;

        @DoNotStrip
        String signature;

        @DoNotStrip
        String type;

        public MethodDescriptor() {
        }
    }

    public JavaModuleWrapper(JSInstance jsInstance, Class<? extends NativeModule> moduleClass, ModuleHolder moduleHolder) {
        this.mJSInstance = jsInstance;
        this.mModuleHolder = moduleHolder;
        this.mModuleClass = moduleClass;
    }

    @DoNotStrip
    public BaseJavaModule getModule() {
        return (BaseJavaModule) this.mModuleHolder.getModule();
    }

    @DoNotStrip
    public String getName() {
        return this.mModuleHolder.getName();
    }

    @DoNotStrip
    private void findMethods() {
        com.facebook.systrace.Systrace.beginSection(0L, "findMethods");
        Set<String> methodNames = new HashSet<>();
        Class<? extends NativeModule> classForMethods = this.mModuleClass;
        Class<? extends NativeModule> superClass = this.mModuleClass.getSuperclass();
        if (ReactModuleWithSpec.class.isAssignableFrom(superClass)) {
            classForMethods = superClass;
        }
        Method[] targetMethods = classForMethods.getDeclaredMethods();
        for (Method targetMethod : targetMethods) {
            ReactMethod annotation = (ReactMethod) targetMethod.getAnnotation(ReactMethod.class);
            if (annotation != null) {
                String methodName = targetMethod.getName();
                if (methodNames.contains(methodName)) {
                    throw new IllegalArgumentException("Java Module " + getName() + " method name already registered: " + methodName);
                }
                MethodDescriptor md = new MethodDescriptor();
                JavaMethodWrapper method = new JavaMethodWrapper(this, targetMethod, annotation.isBlockingSynchronousMethod());
                md.name = methodName;
                md.type = method.getType();
                if (md.type == BaseJavaModule.METHOD_TYPE_SYNC) {
                    md.signature = method.getSignature();
                    md.method = targetMethod;
                }
                this.mMethods.add(method);
                this.mDescs.add(md);
            }
        }
        com.facebook.systrace.Systrace.endSection(0L);
    }

    @DoNotStrip
    public List<MethodDescriptor> getMethodDescriptors() {
        if (this.mDescs.isEmpty()) {
            findMethods();
        }
        return this.mDescs;
    }

    @DoNotStrip
    @Nullable
    public NativeMap getConstants() {
        if (!this.mModuleHolder.getHasConstants()) {
            return null;
        }
        String moduleName = getName();
        SystraceMessage.beginSection(0L, "JavaModuleWrapper.getConstants").arg("moduleName", moduleName).flush();
        ReactMarker.logMarker(ReactMarkerConstants.GET_CONSTANTS_START, moduleName);
        BaseJavaModule baseJavaModule = getModule();
        com.facebook.systrace.Systrace.beginSection(0L, "module.getConstants");
        Map<String, Object> map = baseJavaModule.getConstants();
        com.facebook.systrace.Systrace.endSection(0L);
        com.facebook.systrace.Systrace.beginSection(0L, "create WritableNativeMap");
        ReactMarker.logMarker(ReactMarkerConstants.CONVERT_CONSTANTS_START, moduleName);
        try {
            return Arguments.makeNativeMap(map);
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.CONVERT_CONSTANTS_END);
            com.facebook.systrace.Systrace.endSection(0L);
            ReactMarker.logMarker(ReactMarkerConstants.GET_CONSTANTS_END);
            SystraceMessage.endSection(0L).flush();
        }
    }

    @DoNotStrip
    public void invoke(int methodId, ReadableNativeArray parameters) {
        if (this.mMethods != null && methodId < this.mMethods.size()) {
            this.mMethods.get(methodId).invoke(this.mJSInstance, parameters);
        }
    }
}
