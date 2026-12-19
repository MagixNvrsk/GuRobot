package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class RotationAnimationPropertyUpdater extends AbstractSingleFloatProperyUpdater {
    public RotationAnimationPropertyUpdater(float toValue) {
        super(toValue);
    }

    @Override // com.facebook.react.animation.AbstractSingleFloatProperyUpdater
    protected float getProperty(View view) {
        return view.getRotation();
    }

    @Override // com.facebook.react.animation.AbstractSingleFloatProperyUpdater
    protected void setProperty(View view, float propertyValue) {
        view.setRotation((float) Math.toDegrees(propertyValue));
    }
}
