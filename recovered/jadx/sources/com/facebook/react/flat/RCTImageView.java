package com.facebook.react.flat;

import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.flat.AbstractDrawCommand;
import com.facebook.react.flat.DrawImage;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.image.ImageResizeMode;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class RCTImageView<T extends AbstractDrawCommand & DrawImage> extends FlatShadowNode {
    static Object sCallerContext = RCTImageView.class;
    private T mDrawImage;

    static void setCallerContext(Object callerContext) {
        sCallerContext = callerContext;
    }

    static Object getCallerContext() {
        return sCallerContext;
    }

    RCTImageView(T drawImage) {
        this.mDrawImage = drawImage;
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    protected void collectState(StateBuilder stateBuilder, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        super.collectState(stateBuilder, f, f2, f3, f4, f5, f6, f7, f8);
        if (this.mDrawImage.hasImageRequest()) {
            this.mDrawImage = (T) this.mDrawImage.updateBoundsAndFreeze(f, f2, f3, f4, f5, f6, f7, f8);
            stateBuilder.addDrawCommand(this.mDrawImage);
            stateBuilder.addAttachDetachListener((AttachDetachListener) this.mDrawImage);
        }
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    boolean doesDraw() {
        return this.mDrawImage.hasImageRequest() || super.doesDraw();
    }

    @ReactProp(name = "shouldNotifyLoadEvents")
    public void setShouldNotifyLoadEvents(boolean shouldNotifyLoadEvents) {
        ((DrawImage) getMutableDrawImage()).setReactTag(shouldNotifyLoadEvents ? getReactTag() : 0);
    }

    @ReactProp(name = "src")
    public void setSource(@Nullable ReadableArray sources) {
        ((DrawImage) getMutableDrawImage()).setSource(getThemedContext(), sources);
    }

    @ReactProp(name = "tintColor")
    public void setTintColor(int tintColor) {
        ((DrawImage) getMutableDrawImage()).setTintColor(tintColor);
    }

    @ReactProp(name = ViewProps.RESIZE_MODE)
    public void setResizeMode(@Nullable String resizeMode) {
        ScalingUtils.ScaleType scaleType = ImageResizeMode.toScaleType(resizeMode);
        if (this.mDrawImage.getScaleType() != scaleType) {
            ((DrawImage) getMutableDrawImage()).setScaleType(scaleType);
        }
    }

    @ReactProp(customType = "Color", name = ViewProps.BORDER_COLOR)
    public void setBorderColor(int borderColor) {
        if (this.mDrawImage.getBorderColor() != borderColor) {
            ((DrawImage) getMutableDrawImage()).setBorderColor(borderColor);
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setBorder(int spacingType, float borderWidth) {
        super.setBorder(spacingType, borderWidth);
        if (spacingType == 8 && this.mDrawImage.getBorderWidth() != borderWidth) {
            ((DrawImage) getMutableDrawImage()).setBorderWidth(borderWidth);
        }
    }

    @ReactProp(name = ViewProps.BORDER_RADIUS)
    public void setBorderRadius(float borderRadius) {
        if (this.mDrawImage.getBorderRadius() != borderRadius) {
            ((DrawImage) getMutableDrawImage()).setBorderRadius(PixelUtil.toPixelFromDIP(borderRadius));
        }
    }

    @ReactProp(name = "fadeDuration")
    public void setFadeDuration(int durationMs) {
        ((DrawImage) getMutableDrawImage()).setFadeDuration(durationMs);
    }

    @ReactProp(name = "progressiveRenderingEnabled")
    public void setProgressiveRenderingEnabled(boolean enabled) {
        ((DrawImage) getMutableDrawImage()).setProgressiveRenderingEnabled(enabled);
    }

    private T getMutableDrawImage() {
        if (this.mDrawImage.isFrozen()) {
            this.mDrawImage = (T) this.mDrawImage.mutableCopy();
            invalidate();
        }
        return this.mDrawImage;
    }
}
