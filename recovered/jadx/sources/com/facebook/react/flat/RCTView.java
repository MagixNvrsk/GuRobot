package com.facebook.react.flat;

import android.graphics.Rect;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactClippingViewGroupHelper;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class RCTView extends FlatShadowNode {
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3};

    @Nullable
    private DrawBorder mDrawBorder;

    @Nullable
    private Rect mHitSlop;
    boolean mHorizontal;
    boolean mRemoveClippedSubviews;

    RCTView() {
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    void handleUpdateProperties(ReactStylesDiffMap styles) {
        boolean z = false;
        this.mRemoveClippedSubviews = this.mRemoveClippedSubviews || (styles.hasKey(ReactClippingViewGroupHelper.PROP_REMOVE_CLIPPED_SUBVIEWS) && styles.getBoolean(ReactClippingViewGroupHelper.PROP_REMOVE_CLIPPED_SUBVIEWS, false));
        if (this.mRemoveClippedSubviews) {
            if (this.mHorizontal || (styles.hasKey("horizontal") && styles.getBoolean("horizontal", false))) {
                z = true;
            }
            this.mHorizontal = z;
        }
        super.handleUpdateProperties(styles);
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    protected void collectState(StateBuilder stateBuilder, float left, float top, float right, float bottom, float clipLeft, float clipTop, float clipRight, float clipBottom) {
        super.collectState(stateBuilder, left, top, right, bottom, clipLeft, clipTop, clipRight, clipBottom);
        if (this.mDrawBorder != null) {
            this.mDrawBorder = (DrawBorder) this.mDrawBorder.updateBoundsAndFreeze(left, top, right, bottom, clipLeft, clipTop, clipRight, clipBottom);
            stateBuilder.addDrawCommand(this.mDrawBorder);
        }
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    boolean doesDraw() {
        return this.mDrawBorder != null || super.doesDraw();
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    public void setBackgroundColor(int backgroundColor) {
        getMutableBorder().setBackgroundColor(backgroundColor);
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    public void setBorderWidths(int index, float borderWidth) {
        super.setBorderWidths(index, borderWidth);
        int type = SPACING_TYPES[index];
        getMutableBorder().setBorderWidth(type, PixelUtil.toPixelFromDIP(borderWidth));
    }

    @ReactProp(name = "nativeBackgroundAndroid")
    public void setHotspot(@Nullable ReadableMap bg) {
        if (bg != null) {
            forceMountToView();
        }
    }

    @ReactPropGroup(customType = "Color", defaultDouble = Double.NaN, names = {ViewProps.BORDER_COLOR, ViewProps.BORDER_LEFT_COLOR, ViewProps.BORDER_RIGHT_COLOR, ViewProps.BORDER_TOP_COLOR, ViewProps.BORDER_BOTTOM_COLOR})
    public void setBorderColor(int index, double color) {
        int type = SPACING_TYPES[index];
        if (Double.isNaN(color)) {
            getMutableBorder().resetBorderColor(type);
        } else {
            getMutableBorder().setBorderColor(type, (int) color);
        }
    }

    @ReactProp(name = ViewProps.BORDER_RADIUS)
    public void setBorderRadius(float borderRadius) {
        this.mClipRadius = borderRadius;
        if (this.mClipToBounds && borderRadius > 0.5f) {
            forceMountToView();
        }
        getMutableBorder().setBorderRadius(PixelUtil.toPixelFromDIP(borderRadius));
    }

    @ReactProp(name = "borderStyle")
    public void setBorderStyle(@Nullable String borderStyle) {
        getMutableBorder().setBorderStyle(borderStyle);
    }

    @ReactProp(name = "hitSlop")
    public void setHitSlop(@Nullable ReadableMap hitSlop) {
        if (hitSlop == null) {
            this.mHitSlop = null;
        } else {
            this.mHitSlop = new Rect((int) PixelUtil.toPixelFromDIP(hitSlop.getDouble(ViewProps.LEFT)), (int) PixelUtil.toPixelFromDIP(hitSlop.getDouble(ViewProps.TOP)), (int) PixelUtil.toPixelFromDIP(hitSlop.getDouble(ViewProps.RIGHT)), (int) PixelUtil.toPixelFromDIP(hitSlop.getDouble(ViewProps.BOTTOM)));
        }
    }

    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public void setPointerEvents(@Nullable String pointerEventsStr) {
        forceMountToView();
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    void updateNodeRegion(float left, float top, float right, float bottom, boolean isVirtual) {
        if (!getNodeRegion().matches(left, top, right, bottom, isVirtual)) {
            setNodeRegion(this.mHitSlop == null ? new NodeRegion(left, top, right, bottom, getReactTag(), isVirtual) : new HitSlopNodeRegion(this.mHitSlop, left, top, right, bottom, getReactTag(), isVirtual));
        }
    }

    private DrawBorder getMutableBorder() {
        if (this.mDrawBorder == null) {
            this.mDrawBorder = new DrawBorder();
        } else if (this.mDrawBorder.isFrozen()) {
            this.mDrawBorder = (DrawBorder) this.mDrawBorder.mutableCopy();
        }
        invalidate();
        return this.mDrawBorder;
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    public boolean clipsSubviews() {
        return this.mRemoveClippedSubviews;
    }
}
