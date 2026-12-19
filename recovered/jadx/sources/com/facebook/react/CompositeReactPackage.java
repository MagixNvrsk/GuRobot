package com.facebook.react;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class CompositeReactPackage extends ReactInstancePackage implements ViewManagerOnDemandReactPackage {
    private final List<ReactPackage> mChildReactPackages = new ArrayList();

    public CompositeReactPackage(ReactPackage arg1, ReactPackage arg2, ReactPackage... args) {
        this.mChildReactPackages.add(arg1);
        this.mChildReactPackages.add(arg2);
        Collections.addAll(this.mChildReactPackages, args);
    }

    @Override // com.facebook.react.ReactInstancePackage, com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        Map<String, NativeModule> moduleMap = new HashMap<>();
        for (ReactPackage reactPackage : this.mChildReactPackages) {
            for (NativeModule nativeModule : reactPackage.createNativeModules(reactContext)) {
                moduleMap.put(nativeModule.getName(), nativeModule);
            }
        }
        return new ArrayList(moduleMap.values());
    }

    @Override // com.facebook.react.ReactInstancePackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext, ReactInstanceManager reactInstanceManager) {
        List<NativeModule> nativeModules;
        Map<String, NativeModule> moduleMap = new HashMap<>();
        for (ReactPackage reactPackage : this.mChildReactPackages) {
            if (reactPackage instanceof ReactInstancePackage) {
                ReactInstancePackage reactInstancePackage = (ReactInstancePackage) reactPackage;
                nativeModules = reactInstancePackage.createNativeModules(reactContext, reactInstanceManager);
            } else {
                nativeModules = reactPackage.createNativeModules(reactContext);
            }
            for (NativeModule nativeModule : nativeModules) {
                moduleMap.put(nativeModule.getName(), nativeModule);
            }
        }
        return new ArrayList(moduleMap.values());
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactContext) {
        Map<String, ViewManager> viewManagerMap = new HashMap<>();
        for (ReactPackage reactPackage : this.mChildReactPackages) {
            for (ViewManager viewManager : reactPackage.createViewManagers(reactContext)) {
                viewManagerMap.put(viewManager.getName(), viewManager);
            }
        }
        return new ArrayList(viewManagerMap.values());
    }

    @Override // com.facebook.react.ViewManagerOnDemandReactPackage
    public List<String> getViewManagerNames(ReactApplicationContext reactContext) {
        List<String> names;
        Set<String> uniqueNames = new HashSet<>();
        for (ReactPackage reactPackage : this.mChildReactPackages) {
            if ((reactPackage instanceof ViewManagerOnDemandReactPackage) && (names = ((ViewManagerOnDemandReactPackage) reactPackage).getViewManagerNames(reactContext)) != null) {
                uniqueNames.addAll(names);
            }
        }
        return new ArrayList(uniqueNames);
    }

    @Override // com.facebook.react.ViewManagerOnDemandReactPackage
    @Nullable
    public ViewManager createViewManager(ReactApplicationContext reactContext, String viewManagerName) {
        ViewManager viewManager;
        ListIterator<ReactPackage> iterator = this.mChildReactPackages.listIterator(this.mChildReactPackages.size());
        while (iterator.hasPrevious()) {
            ReactPackage reactPackage = iterator.previous();
            if ((reactPackage instanceof ViewManagerOnDemandReactPackage) && (viewManager = ((ViewManagerOnDemandReactPackage) reactPackage).createViewManager(reactContext, viewManagerName)) != null) {
                return viewManager;
            }
        }
        return null;
    }
}
