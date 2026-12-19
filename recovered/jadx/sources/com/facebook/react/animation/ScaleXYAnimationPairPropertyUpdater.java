package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ScaleXYAnimationPairPropertyUpdater extends AbstractFloatPairPropertyUpdater {
    public ScaleXYAnimationPairPropertyUpdater(float toFirst, float toSecond) {
        super(toFirst, toSecond);
    }

    public ScaleXYAnimationPairPropertyUpdater(float fromFirst, float fromSecond, float toFirst, float toSecond) {
        super(fromFirst, fromSecond, toFirst, toSecond);
    }

    @Override // com.facebook.react.animation.AbstractFloatPairPropertyUpdater
    protected void getProperty(View view, float[] returnValues) {
        returnValues[0] = view.getScaleX();
        returnValues[1] = view.getScaleY();
    }

    @Override // com.facebook.react.animation.AbstractFloatPairPropertyUpdater
    protected void setProperty(View view, float[] propertyValues) {
        view.setScaleX(propertyValues[0]);
        view.setScaleY(propertyValues[1]);
    }
}
