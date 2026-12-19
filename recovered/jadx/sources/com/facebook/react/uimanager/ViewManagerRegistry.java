package com.facebook.react.uimanager;

import com.facebook.react.common.MapBuilder;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ViewManagerRegistry {

    @Nullable
    private final UIManagerModule.ViewManagerResolver mViewManagerResolver;
    private final Map<String, ViewManager> mViewManagers;

    public ViewManagerRegistry(UIManagerModule.ViewManagerResolver viewManagerResolver) {
        this.mViewManagers = MapBuilder.newHashMap();
        this.mViewManagerResolver = viewManagerResolver;
    }

    public ViewManagerRegistry(List<ViewManager> viewManagerList) {
        Map<String, ViewManager> viewManagerMap = MapBuilder.newHashMap();
        for (ViewManager viewManager : viewManagerList) {
            viewManagerMap.put(viewManager.getName(), viewManager);
        }
        this.mViewManagers = viewManagerMap;
        this.mViewManagerResolver = null;
    }

    public ViewManagerRegistry(Map<String, ViewManager> viewManagerMap) {
        this.mViewManagers = viewManagerMap == null ? MapBuilder.newHashMap() : viewManagerMap;
        this.mViewManagerResolver = null;
    }

    public ViewManager get(String className) {
        ViewManager viewManager;
        ViewManager viewManager2 = this.mViewManagers.get(className);
        if (viewManager2 != null) {
            return viewManager2;
        }
        if (this.mViewManagerResolver != null && (viewManager = this.mViewManagerResolver.getViewManager(className)) != null) {
            this.mViewManagers.put(className, viewManager);
            return viewManager;
        }
        throw new IllegalViewOperationException("No ViewManager defined for class " + className);
    }
}
