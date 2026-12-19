package com.facebook.react.animation;

/* JADX INFO: loaded from: classes.dex */
public class ImmediateAnimation extends Animation {
    public ImmediateAnimation(int animationID, AnimationPropertyUpdater propertyUpdater) {
        super(animationID, propertyUpdater);
    }

    @Override // com.facebook.react.animation.Animation
    public void run() {
        onUpdate(1.0f);
        finish();
    }
}
