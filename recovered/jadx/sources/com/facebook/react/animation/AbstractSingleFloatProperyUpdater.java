package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractSingleFloatProperyUpdater implements AnimationPropertyUpdater {
    private boolean mFromSource;
    private float mFromValue;
    private float mToValue;

    protected abstract float getProperty(View view);

    protected abstract void setProperty(View view, float f);

    protected AbstractSingleFloatProperyUpdater(float toValue) {
        this.mToValue = toValue;
        this.mFromSource = true;
    }

    protected AbstractSingleFloatProperyUpdater(float fromValue, float toValue) {
        this(toValue);
        this.mFromValue = fromValue;
        this.mFromSource = false;
    }

    @Override // com.facebook.react.animation.AnimationPropertyUpdater
    public final void prepare(View view) {
        if (this.mFromSource) {
            this.mFromValue = getProperty(view);
        }
    }

    @Override // com.facebook.react.animation.AnimationPropertyUpdater
    public final void onUpdate(View view, float progress) {
        setProperty(view, this.mFromValue + ((this.mToValue - this.mFromValue) * progress));
    }

    @Override // com.facebook.react.animation.AnimationPropertyUpdater
    public void onFinish(View view) {
        setProperty(view, this.mToValue);
    }
}
