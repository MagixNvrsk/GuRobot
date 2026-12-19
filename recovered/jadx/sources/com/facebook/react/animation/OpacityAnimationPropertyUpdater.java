package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class OpacityAnimationPropertyUpdater extends AbstractSingleFloatProperyUpdater {
    public OpacityAnimationPropertyUpdater(float toOpacity) {
        super(toOpacity);
    }

    public OpacityAnimationPropertyUpdater(float fromOpacity, float toOpacity) {
        super(fromOpacity, toOpacity);
    }

    @Override // com.facebook.react.animation.AbstractSingleFloatProperyUpdater
    protected float getProperty(View view) {
        return view.getAlpha();
    }

    @Override // com.facebook.react.animation.AbstractSingleFloatProperyUpdater
    protected void setProperty(View view, float propertyValue) {
        view.setAlpha(propertyValue);
    }
}
