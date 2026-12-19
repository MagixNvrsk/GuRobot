package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.facebook.react.uimanager.IllegalViewOperationException;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseLayoutAnimation extends AbstractLayoutAnimation {
    abstract boolean isReverse();

    BaseLayoutAnimation() {
    }

    @Override // com.facebook.react.uimanager.layoutanimation.AbstractLayoutAnimation
    boolean isValid() {
        return this.mDurationMs > 0 && this.mAnimatedProperty != null;
    }

    @Override // com.facebook.react.uimanager.layoutanimation.AbstractLayoutAnimation
    Animation createAnimationImpl(View view, int x, int y, int width, int height) {
        if (this.mAnimatedProperty != null) {
            switch (this.mAnimatedProperty) {
                case OPACITY:
                    float fromValue = isReverse() ? view.getAlpha() : 0.0f;
                    float toValue = isReverse() ? 0.0f : view.getAlpha();
                    return new OpacityAnimation(view, fromValue, toValue);
                case SCALE_XY:
                    float fromValue2 = isReverse() ? 1.0f : 0.0f;
                    float toValue2 = isReverse() ? 0.0f : 1.0f;
                    return new ScaleAnimation(fromValue2, toValue2, fromValue2, toValue2, 1, 0.5f, 1, 0.5f);
                case SCALE_X:
                    float fromValue3 = isReverse() ? 1.0f : 0.0f;
                    float toValue3 = isReverse() ? 0.0f : 1.0f;
                    return new ScaleAnimation(fromValue3, toValue3, 1.0f, 1.0f, 1, 0.5f, 1, 0.0f);
                case SCALE_Y:
                    float fromValue4 = isReverse() ? 1.0f : 0.0f;
                    float toValue4 = isReverse() ? 0.0f : 1.0f;
                    return new ScaleAnimation(1.0f, 1.0f, fromValue4, toValue4, 1, 0.0f, 1, 0.5f);
                default:
                    throw new IllegalViewOperationException("Missing animation for property : " + this.mAnimatedProperty);
            }
        }
        throw new IllegalViewOperationException("Missing animated property from animation config");
    }
}
