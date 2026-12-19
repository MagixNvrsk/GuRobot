package com.facebook.react.uimanager;

import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.common.ViewUtil;

/* JADX INFO: loaded from: classes.dex */
public class UIManagerHelper {
    public static UIManager getUIManagerForReactTag(ReactContext context, int reactTag) {
        return getUIManager(context, ViewUtil.getUIManagerType(reactTag));
    }

    public static UIManager getUIManager(ReactContext context, int uiManagerType) {
        CatalystInstance catalystInstance = context.getCatalystInstance();
        switch (uiManagerType) {
            case 1:
                UIManager uiManager = (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
                return uiManager;
            case 2:
                UIManager uiManager2 = (UIManager) catalystInstance.getJSIModule(UIManager.class);
                return uiManager2;
            default:
                throw new IllegalArgumentException("Invalid UIManagerType: " + uiManagerType);
        }
    }
}
