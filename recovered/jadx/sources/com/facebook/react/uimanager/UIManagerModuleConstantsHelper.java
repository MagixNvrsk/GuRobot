package com.facebook.react.uimanager;

import com.facebook.react.common.MapBuilder;
import com.facebook.systrace.Systrace;
import com.facebook.systrace.SystraceMessage;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class UIManagerModuleConstantsHelper {
    private static final String BUBBLING_EVENTS_KEY = "bubblingEventTypes";
    private static final String DIRECT_EVENTS_KEY = "directEventTypes";

    UIManagerModuleConstantsHelper() {
    }

    static Map<String, Object> createConstants(UIManagerModule.ViewManagerResolver resolver) {
        Map<String, Object> constants = UIManagerModuleConstants.getConstants();
        constants.put("ViewManagerNames", resolver.getViewManagerNames());
        return constants;
    }

    static Map<String, Object> getDefaultExportableEventTypes() {
        return MapBuilder.m106of(BUBBLING_EVENTS_KEY, UIManagerModuleConstants.getBubblingEventTypeConstants(), DIRECT_EVENTS_KEY, UIManagerModuleConstants.getDirectEventTypeConstants());
    }

    static Map<String, Object> createConstants(List<ViewManager> viewManagers, @Nullable Map<String, Object> allBubblingEventTypes, @Nullable Map<String, Object> allDirectEventTypes) {
        Map<String, Object> constants = UIManagerModuleConstants.getConstants();
        Map<? extends String, ? extends Object> bubblingEventTypeConstants = UIManagerModuleConstants.getBubblingEventTypeConstants();
        Map<? extends String, ? extends Object> directEventTypeConstants = UIManagerModuleConstants.getDirectEventTypeConstants();
        if (allBubblingEventTypes != null) {
            allBubblingEventTypes.putAll(bubblingEventTypeConstants);
        }
        if (allDirectEventTypes != null) {
            allDirectEventTypes.putAll(directEventTypeConstants);
        }
        for (ViewManager viewManager : viewManagers) {
            String viewManagerName = viewManager.getName();
            SystraceMessage.beginSection(0L, "UIManagerModuleConstantsHelper.createConstants").arg("ViewManager", viewManagerName).arg("Lazy", (Object) false).flush();
            try {
                Map<String, Object> mapCreateConstantsForViewManager = createConstantsForViewManager(viewManager, null, null, allBubblingEventTypes, allDirectEventTypes);
                if (!mapCreateConstantsForViewManager.isEmpty()) {
                    constants.put(viewManagerName, mapCreateConstantsForViewManager);
                }
                Systrace.endSection(0L);
            } catch (Throwable th) {
                Systrace.endSection(0L);
                throw th;
            }
        }
        constants.put("genericBubblingEventTypes", bubblingEventTypeConstants);
        constants.put("genericDirectEventTypes", directEventTypeConstants);
        return constants;
    }

    static Map<String, Object> createConstantsForViewManager(ViewManager viewManager, @Nullable Map defaultBubblingEvents, @Nullable Map defaultDirectEvents, @Nullable Map cumulativeBubblingEventTypes, @Nullable Map cumulativeDirectEventTypes) {
        Map<String, Object> viewManagerConstants = MapBuilder.newHashMap();
        Map<String, Object> exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            recursiveMerge(cumulativeBubblingEventTypes, exportedCustomBubblingEventTypeConstants);
            recursiveMerge(exportedCustomBubblingEventTypeConstants, defaultBubblingEvents);
            viewManagerConstants.put(BUBBLING_EVENTS_KEY, exportedCustomBubblingEventTypeConstants);
        } else if (defaultBubblingEvents != null) {
            viewManagerConstants.put(BUBBLING_EVENTS_KEY, defaultBubblingEvents);
        }
        Map<String, Object> exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants != null) {
            recursiveMerge(cumulativeDirectEventTypes, exportedCustomDirectEventTypeConstants);
            recursiveMerge(exportedCustomDirectEventTypeConstants, defaultDirectEvents);
            viewManagerConstants.put(DIRECT_EVENTS_KEY, exportedCustomDirectEventTypeConstants);
        } else if (defaultDirectEvents != null) {
            viewManagerConstants.put(DIRECT_EVENTS_KEY, defaultDirectEvents);
        }
        Map customViewConstants = viewManager.getExportedViewConstants();
        if (customViewConstants != null) {
            viewManagerConstants.put("Constants", customViewConstants);
        }
        Map viewManagerCommands = viewManager.getCommandsMap();
        if (viewManagerCommands != null) {
            viewManagerConstants.put("Commands", viewManagerCommands);
        }
        Map<String, String> viewManagerNativeProps = viewManager.getNativeProps();
        if (!viewManagerNativeProps.isEmpty()) {
            viewManagerConstants.put("NativeProps", viewManagerNativeProps);
        }
        return viewManagerConstants;
    }

    private static void recursiveMerge(@Nullable Map dest, @Nullable Map source) {
        if (dest != null && source != null && !source.isEmpty()) {
            for (Object key : source.keySet()) {
                Object sourceValue = source.get(key);
                Object destValue = dest.get(key);
                if (destValue != null && (sourceValue instanceof Map) && (destValue instanceof Map)) {
                    recursiveMerge((Map) destValue, (Map) sourceValue);
                } else {
                    dest.put(key, sourceValue);
                }
            }
        }
    }
}
