package com.cmcewen.blurview;

import android.view.View;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;

/* JADX INFO: loaded from: classes.dex */
public class BlurViewManager extends SimpleViewManager<BlurringView> {
    public static final String REACT_CLASS = "BlurView";
    private static ThemedReactContext context = null;
    public static final int defaultRadius = 10;
    public static final int defaultSampling = 10;

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public BlurringView createViewInstance(ThemedReactContext ctx) {
        context = ctx;
        BlurringView blurringView = new BlurringView(ctx);
        blurringView.setBlurRadius(10);
        blurringView.setDownsampleFactor(10);
        return blurringView;
    }

    @ReactProp(defaultInt = 10, name = "blurRadius")
    public void setRadius(BlurringView view, int radius) {
        view.setBlurRadius(radius);
        view.invalidate();
    }

    @ReactProp(customType = "Color", name = "overlayColor")
    public void setColor(BlurringView view, int color) {
        view.setOverlayColor(color);
        view.invalidate();
    }

    @ReactProp(defaultInt = 10, name = "downsampleFactor")
    public void setDownsampleFactor(BlurringView view, int factor) {
        view.setDownsampleFactor(factor);
    }

    @ReactProp(name = "viewRef")
    public void setViewRef(BlurringView view, int viewRef) {
        View viewToBlur;
        if (context != null && context.getCurrentActivity() != null && (viewToBlur = context.getCurrentActivity().findViewById(viewRef)) != null) {
            view.setBlurredView(viewToBlur);
        }
    }
}
