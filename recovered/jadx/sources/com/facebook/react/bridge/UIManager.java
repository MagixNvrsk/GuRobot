package com.facebook.react.bridge;

import com.facebook.react.uimanager.common.MeasureSpecProvider;
import com.facebook.react.uimanager.common.SizeMonitoringFrameLayout;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface UIManager extends JSIModule {
    <T extends SizeMonitoringFrameLayout & MeasureSpecProvider> int addRootView(T t);

    void dispatchCommand(int i, int i2, @Nullable ReadableArray readableArray);

    void updateRootLayoutSpecs(int i, int i2, int i3);
}
