package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class LayoutUpdateAnimation extends AbstractLayoutAnimation {
    private static final boolean USE_TRANSLATE_ANIMATION = false;

    LayoutUpdateAnimation() {
    }

    @Override // com.facebook.react.uimanager.layoutanimation.AbstractLayoutAnimation
    boolean isValid() {
        return this.mDurationMs > 0;
    }

    @Override // com.facebook.react.uimanager.layoutanimation.AbstractLayoutAnimation
    @Nullable
    Animation createAnimationImpl(View view, int x, int y, int width, int height) {
        boolean animateLocation = (view.getX() == ((float) x) && view.getY() == ((float) y)) ? false : true;
        boolean animateSize = (view.getWidth() == width && view.getHeight() == height) ? false : true;
        if (!animateLocation && !animateSize) {
            return null;
        }
        if (!animateLocation || !animateSize) {
        }
        return new PositionAndSizeAnimation(view, x, y, width, height);
    }
}
