package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.v4.app.FragmentTabHost;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.touch.OnInterceptTouchEventListener;
import com.facebook.react.touch.ReactHitSlopView;
import com.facebook.react.touch.ReactInterceptingViewGroup;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.MeasureSpecAssertions;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactClippingViewGroup;
import com.facebook.react.uimanager.ReactClippingViewGroupHelper;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ReactZIndexedViewGroup;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.uimanager.RootViewUtil;
import com.facebook.react.uimanager.ViewGroupDrawingOrderHelper;
import com.facebook.yoga.YogaConstants;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ReactViewGroup extends ViewGroup implements ReactInterceptingViewGroup, ReactClippingViewGroup, ReactPointerEventsView, ReactHitSlopView, ReactZIndexedViewGroup {
    private static final int ARRAY_CAPACITY_INCREMENT = 12;
    private static final int DEFAULT_BACKGROUND_COLOR = 0;
    private static final ViewGroup.LayoutParams sDefaultLayoutParam = new ViewGroup.LayoutParams(0, 0);
    private static final Rect sHelperRect = new Rect();

    @Nullable
    private View[] mAllChildren;
    private int mAllChildrenCount;

    @Nullable
    private ChildrenLayoutChangeListener mChildrenLayoutChangeListener;

    @Nullable
    private Rect mClippingRect;
    private final ViewGroupDrawingOrderHelper mDrawingOrderHelper;

    @Nullable
    private Rect mHitSlopRect;
    private int mLayoutDirection;
    private boolean mNeedsOffscreenAlphaCompositing;

    @Nullable
    private OnInterceptTouchEventListener mOnInterceptTouchEventListener;

    @Nullable
    private String mOverflow;

    @Nullable
    private Path mPath;
    private PointerEvents mPointerEvents;

    @Nullable
    private ReactViewBackgroundDrawable mReactBackgroundDrawable;
    private boolean mRemoveClippedSubviews;

    private static final class ChildrenLayoutChangeListener implements View.OnLayoutChangeListener {
        private final ReactViewGroup mParent;

        private ChildrenLayoutChangeListener(ReactViewGroup parent) {
            this.mParent = parent;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            if (this.mParent.getRemoveClippedSubviews()) {
                this.mParent.updateSubviewClipStatus(v);
            }
        }
    }

    public ReactViewGroup(Context context) {
        super(context);
        this.mRemoveClippedSubviews = false;
        this.mAllChildren = null;
        this.mPointerEvents = PointerEvents.AUTO;
        this.mNeedsOffscreenAlphaCompositing = false;
        this.mDrawingOrderHelper = new ViewGroupDrawingOrderHelper(this);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        MeasureSpecAssertions.assertExplicitMeasureSpec(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        if (Build.VERSION.SDK_INT >= 17 && this.mReactBackgroundDrawable != null) {
            this.mReactBackgroundDrawable.setResolvedLayoutDirection(this.mLayoutDirection);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        if (color != 0 || this.mReactBackgroundDrawable != null) {
            getOrCreateReactViewBackground().setColor(color);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        throw new UnsupportedOperationException("This method is not supported for ReactViewGroup instances");
    }

    public void setTranslucentBackgroundDrawable(@Nullable Drawable background) {
        updateBackgroundDrawable(null);
        if (this.mReactBackgroundDrawable != null && background != null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.mReactBackgroundDrawable, background});
            updateBackgroundDrawable(layerDrawable);
        } else if (background != null) {
            updateBackgroundDrawable(background);
        }
    }

    @Override // com.facebook.react.touch.ReactInterceptingViewGroup
    public void setOnInterceptTouchEventListener(OnInterceptTouchEventListener listener) {
        this.mOnInterceptTouchEventListener = listener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if ((this.mOnInterceptTouchEventListener != null && this.mOnInterceptTouchEventListener.onInterceptTouchEvent(this, ev)) || this.mPointerEvents == PointerEvents.NONE || this.mPointerEvents == PointerEvents.BOX_ONLY) {
            return true;
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        return (this.mPointerEvents == PointerEvents.NONE || this.mPointerEvents == PointerEvents.BOX_NONE) ? false : true;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.mNeedsOffscreenAlphaCompositing;
    }

    public void setNeedsOffscreenAlphaCompositing(boolean needsOffscreenAlphaCompositing) {
        this.mNeedsOffscreenAlphaCompositing = needsOffscreenAlphaCompositing;
    }

    public void setBorderWidth(int position, float width) {
        getOrCreateReactViewBackground().setBorderWidth(position, width);
    }

    public void setBorderColor(int position, float rgb, float alpha) {
        getOrCreateReactViewBackground().setBorderColor(position, rgb, alpha);
    }

    public void setBorderRadius(float borderRadius) {
        ReactViewBackgroundDrawable backgroundDrawable = getOrCreateReactViewBackground();
        backgroundDrawable.setRadius(borderRadius);
        if (11 < Build.VERSION.SDK_INT && Build.VERSION.SDK_INT < 18) {
            int UPDATED_LAYER_TYPE = backgroundDrawable.hasRoundedBorders() ? 1 : 2;
            if (UPDATED_LAYER_TYPE != getLayerType()) {
                setLayerType(UPDATED_LAYER_TYPE, null);
            }
        }
    }

    public void setBorderRadius(float borderRadius, int position) {
        ReactViewBackgroundDrawable backgroundDrawable = getOrCreateReactViewBackground();
        backgroundDrawable.setRadius(borderRadius, position);
        if (11 < Build.VERSION.SDK_INT && Build.VERSION.SDK_INT < 18) {
            int UPDATED_LAYER_TYPE = backgroundDrawable.hasRoundedBorders() ? 1 : 2;
            if (UPDATED_LAYER_TYPE != getLayerType()) {
                setLayerType(UPDATED_LAYER_TYPE, null);
            }
        }
    }

    public void setBorderStyle(@Nullable String style) {
        getOrCreateReactViewBackground().setBorderStyle(style);
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void setRemoveClippedSubviews(boolean removeClippedSubviews) {
        if (removeClippedSubviews != this.mRemoveClippedSubviews) {
            this.mRemoveClippedSubviews = removeClippedSubviews;
            if (removeClippedSubviews) {
                this.mClippingRect = new Rect();
                ReactClippingViewGroupHelper.calculateClippingRect(this, this.mClippingRect);
                this.mAllChildrenCount = getChildCount();
                int initialSize = Math.max(12, this.mAllChildrenCount);
                this.mAllChildren = new View[initialSize];
                this.mChildrenLayoutChangeListener = new ChildrenLayoutChangeListener();
                for (int i = 0; i < this.mAllChildrenCount; i++) {
                    View child = getChildAt(i);
                    this.mAllChildren[i] = child;
                    child.addOnLayoutChangeListener(this.mChildrenLayoutChangeListener);
                }
                updateClippingRect();
                return;
            }
            Assertions.assertNotNull(this.mClippingRect);
            Assertions.assertNotNull(this.mAllChildren);
            Assertions.assertNotNull(this.mChildrenLayoutChangeListener);
            for (int i2 = 0; i2 < this.mAllChildrenCount; i2++) {
                this.mAllChildren[i2].removeOnLayoutChangeListener(this.mChildrenLayoutChangeListener);
            }
            getDrawingRect(this.mClippingRect);
            updateClippingToRect(this.mClippingRect);
            this.mAllChildren = null;
            this.mClippingRect = null;
            this.mAllChildrenCount = 0;
            this.mChildrenLayoutChangeListener = null;
        }
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public boolean getRemoveClippedSubviews() {
        return this.mRemoveClippedSubviews;
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void getClippingRect(Rect outClippingRect) {
        outClippingRect.set(this.mClippingRect);
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void updateClippingRect() {
        if (this.mRemoveClippedSubviews) {
            Assertions.assertNotNull(this.mClippingRect);
            Assertions.assertNotNull(this.mAllChildren);
            ReactClippingViewGroupHelper.calculateClippingRect(this, this.mClippingRect);
            updateClippingToRect(this.mClippingRect);
        }
    }

    private void updateClippingToRect(Rect clippingRect) {
        Assertions.assertNotNull(this.mAllChildren);
        int clippedSoFar = 0;
        for (int i = 0; i < this.mAllChildrenCount; i++) {
            updateSubviewClipStatus(clippingRect, i, clippedSoFar);
            if (this.mAllChildren[i].getParent() == null) {
                clippedSoFar++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateSubviewClipStatus(Rect clippingRect, int idx, int clippedSoFar) {
        FragmentTabHost fragmentTabHost = ((View[]) Assertions.assertNotNull(this.mAllChildren))[idx];
        sHelperRect.set(fragmentTabHost.getLeft(), fragmentTabHost.getTop(), fragmentTabHost.getRight(), fragmentTabHost.getBottom());
        boolean intersects = clippingRect.intersects(sHelperRect.left, sHelperRect.top, sHelperRect.right, sHelperRect.bottom);
        boolean needUpdateClippingRecursive = false;
        Animation animation = fragmentTabHost.getAnimation();
        boolean isAnimating = (animation == null || animation.hasEnded()) ? false : true;
        if (!intersects && fragmentTabHost.getParent() != null && !isAnimating) {
            super.removeViewsInLayout(idx - clippedSoFar, 1);
            needUpdateClippingRecursive = true;
        } else if (intersects && fragmentTabHost.getParent() == null) {
            super.addViewInLayout(fragmentTabHost, idx - clippedSoFar, sDefaultLayoutParam, true);
            invalidate();
            needUpdateClippingRecursive = true;
        } else if (intersects) {
            needUpdateClippingRecursive = true;
        }
        if (needUpdateClippingRecursive && (fragmentTabHost instanceof ReactClippingViewGroup)) {
            ReactClippingViewGroup clippingChild = (ReactClippingViewGroup) fragmentTabHost;
            if (clippingChild.getRemoveClippedSubviews()) {
                clippingChild.updateClippingRect();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSubviewClipStatus(View subview) {
        if (this.mRemoveClippedSubviews && getParent() != null) {
            Assertions.assertNotNull(this.mClippingRect);
            Assertions.assertNotNull(this.mAllChildren);
            sHelperRect.set(subview.getLeft(), subview.getTop(), subview.getRight(), subview.getBottom());
            boolean intersects = this.mClippingRect.intersects(sHelperRect.left, sHelperRect.top, sHelperRect.right, sHelperRect.bottom);
            boolean oldIntersects = subview.getParent() != null;
            if (intersects != oldIntersects) {
                int clippedSoFar = 0;
                for (int i = 0; i < this.mAllChildrenCount; i++) {
                    if (this.mAllChildren[i] == subview) {
                        updateSubviewClipStatus(this.mClippingRect, i, clippedSoFar);
                        return;
                    } else {
                        if (this.mAllChildren[i].getParent() == null) {
                            clippedSoFar++;
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (this.mRemoveClippedSubviews) {
            updateClippingRect();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mRemoveClippedSubviews) {
            updateClippingRect();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        this.mDrawingOrderHelper.handleAddView(child);
        setChildrenDrawingOrderEnabled(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        this.mDrawingOrderHelper.handleRemoveView(view);
        setChildrenDrawingOrderEnabled(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
        this.mDrawingOrderHelper.handleRemoveView(getChildAt(index));
        setChildrenDrawingOrderEnabled(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
        super.removeViewAt(index);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int childCount, int index) {
        return this.mDrawingOrderHelper.getChildDrawingOrder(childCount, index);
    }

    @Override // com.facebook.react.uimanager.ReactZIndexedViewGroup
    public int getZIndexMappedChildIndex(int index) {
        if (this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder()) {
            return this.mDrawingOrderHelper.getChildDrawingOrder(getChildCount(), index);
        }
        return index;
    }

    @Override // com.facebook.react.uimanager.ReactZIndexedViewGroup
    public void updateDrawingOrder() {
        this.mDrawingOrderHelper.update();
        setChildrenDrawingOrderEnabled(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
        invalidate();
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return this.mPointerEvents;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean pressed) {
    }

    void setPointerEvents(PointerEvents pointerEvents) {
        this.mPointerEvents = pointerEvents;
    }

    int getAllChildrenCount() {
        return this.mAllChildrenCount;
    }

    View getChildAtWithSubviewClippingEnabled(int index) {
        return ((View[]) Assertions.assertNotNull(this.mAllChildren))[index];
    }

    void addViewWithSubviewClippingEnabled(View child, int index) {
        addViewWithSubviewClippingEnabled(child, index, sDefaultLayoutParam);
    }

    void addViewWithSubviewClippingEnabled(View child, int index, ViewGroup.LayoutParams params) {
        Assertions.assertCondition(this.mRemoveClippedSubviews);
        Assertions.assertNotNull(this.mClippingRect);
        Assertions.assertNotNull(this.mAllChildren);
        addInArray(child, index);
        int clippedSoFar = 0;
        for (int i = 0; i < index; i++) {
            if (this.mAllChildren[i].getParent() == null) {
                clippedSoFar++;
            }
        }
        updateSubviewClipStatus(this.mClippingRect, index, clippedSoFar);
        child.addOnLayoutChangeListener(this.mChildrenLayoutChangeListener);
    }

    void removeViewWithSubviewClippingEnabled(View view) {
        Assertions.assertCondition(this.mRemoveClippedSubviews);
        Assertions.assertNotNull(this.mClippingRect);
        Assertions.assertNotNull(this.mAllChildren);
        view.removeOnLayoutChangeListener(this.mChildrenLayoutChangeListener);
        int index = indexOfChildInAllChildren(view);
        if (this.mAllChildren[index].getParent() != null) {
            int clippedSoFar = 0;
            for (int i = 0; i < index; i++) {
                if (this.mAllChildren[i].getParent() == null) {
                    clippedSoFar++;
                }
            }
            super.removeViewsInLayout(index - clippedSoFar, 1);
        }
        removeFromArray(index);
    }

    void removeAllViewsWithSubviewClippingEnabled() {
        Assertions.assertCondition(this.mRemoveClippedSubviews);
        Assertions.assertNotNull(this.mAllChildren);
        for (int i = 0; i < this.mAllChildrenCount; i++) {
            this.mAllChildren[i].removeOnLayoutChangeListener(this.mChildrenLayoutChangeListener);
        }
        removeAllViewsInLayout();
        this.mAllChildrenCount = 0;
    }

    private int indexOfChildInAllChildren(View child) {
        int count = this.mAllChildrenCount;
        View[] children = (View[]) Assertions.assertNotNull(this.mAllChildren);
        for (int i = 0; i < count; i++) {
            if (children[i] == child) {
                return i;
            }
        }
        return -1;
    }

    private void addInArray(View child, int index) {
        View[] children = (View[]) Assertions.assertNotNull(this.mAllChildren);
        int count = this.mAllChildrenCount;
        int size = children.length;
        if (index == count) {
            if (size == count) {
                this.mAllChildren = new View[size + 12];
                System.arraycopy(children, 0, this.mAllChildren, 0, size);
                children = this.mAllChildren;
            }
            int i = this.mAllChildrenCount;
            this.mAllChildrenCount = i + 1;
            children[i] = child;
            return;
        }
        if (index < count) {
            if (size == count) {
                this.mAllChildren = new View[size + 12];
                System.arraycopy(children, 0, this.mAllChildren, 0, index);
                System.arraycopy(children, index, this.mAllChildren, index + 1, count - index);
                children = this.mAllChildren;
            } else {
                System.arraycopy(children, index, children, index + 1, count - index);
            }
            children[index] = child;
            this.mAllChildrenCount++;
            return;
        }
        throw new IndexOutOfBoundsException("index=" + index + " count=" + count);
    }

    private void removeFromArray(int index) {
        View[] children = (View[]) Assertions.assertNotNull(this.mAllChildren);
        int count = this.mAllChildrenCount;
        if (index == count - 1) {
            int i = this.mAllChildrenCount - 1;
            this.mAllChildrenCount = i;
            children[i] = null;
        } else {
            if (index >= 0 && index < count) {
                System.arraycopy(children, index + 1, children, index, (count - index) - 1);
                int i2 = this.mAllChildrenCount - 1;
                this.mAllChildrenCount = i2;
                children[i2] = null;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @VisibleForTesting
    public int getBackgroundColor() {
        if (getBackground() != null) {
            return ((ReactViewBackgroundDrawable) getBackground()).getColor();
        }
        return 0;
    }

    private ReactViewBackgroundDrawable getOrCreateReactViewBackground() {
        if (this.mReactBackgroundDrawable == null) {
            this.mReactBackgroundDrawable = new ReactViewBackgroundDrawable(getContext());
            Drawable backgroundDrawable = getBackground();
            updateBackgroundDrawable(null);
            if (backgroundDrawable == null) {
                updateBackgroundDrawable(this.mReactBackgroundDrawable);
            } else {
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.mReactBackgroundDrawable, backgroundDrawable});
                updateBackgroundDrawable(layerDrawable);
            }
            if (Build.VERSION.SDK_INT >= 17) {
                this.mLayoutDirection = I18nUtil.getInstance().isRTL(getContext()) ? 1 : 0;
                this.mReactBackgroundDrawable.setResolvedLayoutDirection(this.mLayoutDirection);
            }
        }
        return this.mReactBackgroundDrawable;
    }

    @Override // com.facebook.react.touch.ReactHitSlopView
    @Nullable
    public Rect getHitSlopRect() {
        return this.mHitSlopRect;
    }

    public void setHitSlopRect(@Nullable Rect rect) {
        this.mHitSlopRect = rect;
    }

    public void setOverflow(String overflow) {
        this.mOverflow = overflow;
        invalidate();
    }

    private void updateBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.setBackground(drawable);
        } else {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            dispatchOverflowDraw(canvas);
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e) {
            RootView rootView = RootViewUtil.getRootView(this);
            if (rootView != null) {
                rootView.handleException(e);
            } else {
                if (getContext() instanceof ReactContext) {
                    ReactContext reactContext = (ReactContext) getContext();
                    reactContext.handleException(new IllegalViewOperationException("StackOverflowException", this, e));
                    return;
                }
                throw e;
            }
        }
    }

    private void dispatchOverflowDraw(Canvas canvas) {
        if (this.mOverflow != null) {
            switch (this.mOverflow) {
                case "visible":
                    if (this.mPath != null) {
                        this.mPath.rewind();
                        break;
                    }
                    break;
                case "hidden":
                    if (this.mReactBackgroundDrawable != null) {
                        float left = 0.0f;
                        float top = 0.0f;
                        float right = getWidth();
                        float bottom = getHeight();
                        RectF borderWidth = this.mReactBackgroundDrawable.getDirectionAwareBorderInsets();
                        if (borderWidth.top > 0.0f || borderWidth.left > 0.0f || borderWidth.bottom > 0.0f || borderWidth.right > 0.0f) {
                            left = 0.0f + borderWidth.left;
                            top = 0.0f + borderWidth.top;
                            right -= borderWidth.right;
                            bottom -= borderWidth.bottom;
                        }
                        float borderRadius = this.mReactBackgroundDrawable.getFullBorderRadius();
                        float topLeftBorderRadius = this.mReactBackgroundDrawable.getBorderRadiusOrDefaultTo(borderRadius, ReactViewBackgroundDrawable.BorderRadiusLocation.TOP_LEFT);
                        float topRightBorderRadius = this.mReactBackgroundDrawable.getBorderRadiusOrDefaultTo(borderRadius, ReactViewBackgroundDrawable.BorderRadiusLocation.TOP_RIGHT);
                        float bottomLeftBorderRadius = this.mReactBackgroundDrawable.getBorderRadiusOrDefaultTo(borderRadius, ReactViewBackgroundDrawable.BorderRadiusLocation.BOTTOM_LEFT);
                        float bottomRightBorderRadius = this.mReactBackgroundDrawable.getBorderRadiusOrDefaultTo(borderRadius, ReactViewBackgroundDrawable.BorderRadiusLocation.BOTTOM_RIGHT);
                        if (Build.VERSION.SDK_INT >= 17) {
                            boolean isRTL = this.mLayoutDirection == 1;
                            float topStartBorderRadius = this.mReactBackgroundDrawable.getBorderRadius(ReactViewBackgroundDrawable.BorderRadiusLocation.TOP_START);
                            float topEndBorderRadius = this.mReactBackgroundDrawable.getBorderRadius(ReactViewBackgroundDrawable.BorderRadiusLocation.TOP_END);
                            float bottomStartBorderRadius = this.mReactBackgroundDrawable.getBorderRadius(ReactViewBackgroundDrawable.BorderRadiusLocation.BOTTOM_START);
                            float bottomEndBorderRadius = this.mReactBackgroundDrawable.getBorderRadius(ReactViewBackgroundDrawable.BorderRadiusLocation.BOTTOM_END);
                            if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(getContext())) {
                                if (YogaConstants.isUndefined(topStartBorderRadius)) {
                                    topStartBorderRadius = topLeftBorderRadius;
                                }
                                if (YogaConstants.isUndefined(topEndBorderRadius)) {
                                    topEndBorderRadius = topRightBorderRadius;
                                }
                                if (YogaConstants.isUndefined(bottomStartBorderRadius)) {
                                    bottomStartBorderRadius = bottomLeftBorderRadius;
                                }
                                if (YogaConstants.isUndefined(bottomEndBorderRadius)) {
                                    bottomEndBorderRadius = bottomRightBorderRadius;
                                }
                                float directionAwareTopLeftRadius = isRTL ? topEndBorderRadius : topStartBorderRadius;
                                topLeftBorderRadius = directionAwareTopLeftRadius;
                                topRightBorderRadius = isRTL ? topStartBorderRadius : topEndBorderRadius;
                                bottomLeftBorderRadius = isRTL ? bottomEndBorderRadius : bottomStartBorderRadius;
                                bottomRightBorderRadius = isRTL ? bottomStartBorderRadius : bottomEndBorderRadius;
                            } else {
                                float directionAwareTopLeftRadius2 = isRTL ? topEndBorderRadius : topStartBorderRadius;
                                float directionAwareTopRightRadius = isRTL ? topStartBorderRadius : topEndBorderRadius;
                                float directionAwareBottomLeftRadius = isRTL ? bottomEndBorderRadius : bottomStartBorderRadius;
                                float directionAwareBottomRightRadius = isRTL ? bottomStartBorderRadius : bottomEndBorderRadius;
                                if (!YogaConstants.isUndefined(directionAwareTopLeftRadius2)) {
                                    topLeftBorderRadius = directionAwareTopLeftRadius2;
                                }
                                if (!YogaConstants.isUndefined(directionAwareTopRightRadius)) {
                                    topRightBorderRadius = directionAwareTopRightRadius;
                                }
                                if (!YogaConstants.isUndefined(directionAwareBottomLeftRadius)) {
                                    bottomLeftBorderRadius = directionAwareBottomLeftRadius;
                                }
                                if (!YogaConstants.isUndefined(directionAwareBottomRightRadius)) {
                                    bottomRightBorderRadius = directionAwareBottomRightRadius;
                                }
                            }
                        }
                        if (topLeftBorderRadius > 0.0f || topRightBorderRadius > 0.0f || bottomRightBorderRadius > 0.0f || bottomLeftBorderRadius > 0.0f) {
                            if (this.mPath == null) {
                                this.mPath = new Path();
                            }
                            this.mPath.rewind();
                            this.mPath.addRoundRect(new RectF(left, top, right, bottom), new float[]{Math.max(topLeftBorderRadius - borderWidth.left, 0.0f), Math.max(topLeftBorderRadius - borderWidth.top, 0.0f), Math.max(topRightBorderRadius - borderWidth.right, 0.0f), Math.max(topRightBorderRadius - borderWidth.top, 0.0f), Math.max(bottomRightBorderRadius - borderWidth.right, 0.0f), Math.max(bottomRightBorderRadius - borderWidth.bottom, 0.0f), Math.max(bottomLeftBorderRadius - borderWidth.left, 0.0f), Math.max(bottomLeftBorderRadius - borderWidth.bottom, 0.0f)}, Path.Direction.CW);
                            canvas.clipPath(this.mPath);
                        } else {
                            canvas.clipRect(new RectF(left, top, right, bottom));
                        }
                        break;
                    }
                    break;
            }
        }
    }
}
