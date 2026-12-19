package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ScaleXAnimationPropertyUpdater extends AbstractSingleFloatProperyUpdater {
    public ScaleXAnimationPropertyUpdater(float toValue) {
        super(toValue);
    }

    public ScaleXAnimationPropertyUpdater(float fromValue, float toValue) {
        super(fromValue, toValue);
    }

    @Override // com.facebook.react.animation.AbstractSingleFloatProperyUpdater
    protected float getProperty(View view) {
        return view.getScaleX();
    }

    @Override // com.facebook.react.animation.AbstractSingleFloatProperyUpdater
    protected void setProperty(View view, float propertyValue) {
        view.setScaleX(propertyValue);
    }
}
