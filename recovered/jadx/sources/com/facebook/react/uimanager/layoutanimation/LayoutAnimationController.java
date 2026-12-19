package com.facebook.react.uimanager.layoutanimation;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@NotThreadSafe
public class LayoutAnimationController {
    private static final boolean ENABLED = true;
    private boolean mShouldAnimateLayout;
    private final AbstractLayoutAnimation mLayoutCreateAnimation = new LayoutCreateAnimation();
    private final AbstractLayoutAnimation mLayoutUpdateAnimation = new LayoutUpdateAnimation();
    private final AbstractLayoutAnimation mLayoutDeleteAnimation = new LayoutDeleteAnimation();
    private final SparseArray<LayoutHandlingAnimation> mLayoutHandlers = new SparseArray<>(0);

    public void initializeFromConfig(@Nullable ReadableMap config) {
        if (config == null) {
            reset();
            return;
        }
        this.mShouldAnimateLayout = false;
        int globalDuration = config.hasKey("duration") ? config.getInt("duration") : 0;
        if (config.hasKey(LayoutAnimationType.CREATE.toString())) {
            this.mLayoutCreateAnimation.initializeFromConfig(config.getMap(LayoutAnimationType.CREATE.toString()), globalDuration);
            this.mShouldAnimateLayout = ENABLED;
        }
        if (config.hasKey(LayoutAnimationType.UPDATE.toString())) {
            this.mLayoutUpdateAnimation.initializeFromConfig(config.getMap(LayoutAnimationType.UPDATE.toString()), globalDuration);
            this.mShouldAnimateLayout = ENABLED;
        }
        if (config.hasKey(LayoutAnimationType.DELETE.toString())) {
            this.mLayoutDeleteAnimation.initializeFromConfig(config.getMap(LayoutAnimationType.DELETE.toString()), globalDuration);
            this.mShouldAnimateLayout = ENABLED;
        }
    }

    public void reset() {
        this.mLayoutCreateAnimation.reset();
        this.mLayoutUpdateAnimation.reset();
        this.mLayoutDeleteAnimation.reset();
        this.mShouldAnimateLayout = false;
    }

    public boolean shouldAnimateLayout(View viewToAnimate) {
        if ((!this.mShouldAnimateLayout || viewToAnimate.getParent() == null) && this.mLayoutHandlers.get(viewToAnimate.getId()) == null) {
            return false;
        }
        return ENABLED;
    }

    public void applyLayoutUpdate(View view, int x, int y, int width, int height) {
        UiThreadUtil.assertOnUiThread();
        final int reactTag = view.getId();
        LayoutHandlingAnimation existingAnimation = this.mLayoutHandlers.get(reactTag);
        if (existingAnimation != null) {
            existingAnimation.onLayoutUpdate(x, y, width, height);
            return;
        }
        AbstractLayoutAnimation layoutAnimation = (view.getWidth() == 0 || view.getHeight() == 0) ? this.mLayoutCreateAnimation : this.mLayoutUpdateAnimation;
        Animation animation = layoutAnimation.createAnimation(view, x, y, width, height);
        if (animation instanceof LayoutHandlingAnimation) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.facebook.react.uimanager.layoutanimation.LayoutAnimationController.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                    LayoutAnimationController.this.mLayoutHandlers.put(reactTag, (LayoutHandlingAnimation) animation2);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    LayoutAnimationController.this.mLayoutHandlers.remove(reactTag);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                }
            });
        } else {
            view.layout(x, y, x + width, y + height);
        }
        if (animation != null) {
            view.startAnimation(animation);
        }
    }

    public void deleteView(View view, final LayoutAnimationListener listener) {
        UiThreadUtil.assertOnUiThread();
        AbstractLayoutAnimation layoutAnimation = this.mLayoutDeleteAnimation;
        Animation animation = layoutAnimation.createAnimation(view, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        if (animation != null) {
            disableUserInteractions(view);
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.facebook.react.uimanager.layoutanimation.LayoutAnimationController.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation anim) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation anim) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation anim) {
                    listener.onAnimationEnd();
                }
            });
            view.startAnimation(animation);
            return;
        }
        listener.onAnimationEnd();
    }

    private void disableUserInteractions(View view) {
        view.setClickable(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                disableUserInteractions(viewGroup.getChildAt(i));
            }
        }
    }
}
