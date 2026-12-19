package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class PositionAnimationPairPropertyUpdater extends AbstractFloatPairPropertyUpdater {
    public PositionAnimationPairPropertyUpdater(float toFirst, float toSecond) {
        super(toFirst, toSecond);
    }

    public PositionAnimationPairPropertyUpdater(float fromFirst, float fromSecond, float toFirst, float toSecond) {
        super(fromFirst, fromSecond, toFirst, toSecond);
    }

    @Override // com.facebook.react.animation.AbstractFloatPairPropertyUpdater
    protected void getProperty(View view, float[] returnValues) {
        returnValues[0] = view.getX() + (view.getWidth() * 0.5f);
        returnValues[1] = view.getY() + (view.getHeight() * 0.5f);
    }

    @Override // com.facebook.react.animation.AbstractFloatPairPropertyUpdater
    protected void setProperty(View view, float[] propertyValues) {
        view.setX(propertyValues[0] - (view.getWidth() * 0.5f));
        view.setY(propertyValues[1] - (view.getHeight() * 0.5f));
    }
}
