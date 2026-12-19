package com.facebook.react.flat;

import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIViewOperationQueue;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaUnit;
import com.facebook.yoga.YogaValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class NativeViewWrapper extends FlatShadowNode implements AndroidView {
    private boolean mForceMountGrandChildrenToView;
    private final boolean mNeedsCustomLayoutForChildren;
    private boolean mPaddingChanged = false;

    @Nullable
    private final ReactShadowNode mReactShadowNode;

    NativeViewWrapper(ViewManager viewManager) {
        ReactShadowNode reactShadowNode = viewManager.createShadowNodeInstance();
        if (reactShadowNode instanceof YogaMeasureFunction) {
            this.mReactShadowNode = reactShadowNode;
            setMeasureFunction((YogaMeasureFunction) reactShadowNode);
        } else {
            this.mReactShadowNode = null;
        }
        if (viewManager instanceof ViewGroupManager) {
            ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
            this.mNeedsCustomLayoutForChildren = viewGroupManager.needsCustomLayoutForChildren();
            this.mForceMountGrandChildrenToView = viewGroupManager.shouldPromoteGrandchildren();
        } else {
            this.mNeedsCustomLayoutForChildren = false;
        }
        forceMountToView();
        forceMountChildrenToView();
    }

    @Override // com.facebook.react.flat.AndroidView
    public boolean needsCustomLayoutForChildren() {
        return this.mNeedsCustomLayoutForChildren;
    }

    @Override // com.facebook.react.flat.AndroidView
    public boolean isPaddingChanged() {
        return this.mPaddingChanged;
    }

    @Override // com.facebook.react.flat.AndroidView
    public void resetPaddingChanged() {
        this.mPaddingChanged = false;
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    public void setBackgroundColor(int backgroundColor) {
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setReactTag(int reactTag) {
        super.setReactTag(reactTag);
        if (this.mReactShadowNode != null) {
            this.mReactShadowNode.setReactTag(reactTag);
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setThemedContext(ThemedReactContext themedContext) {
        super.setThemedContext(themedContext);
        if (this.mReactShadowNode != null) {
            this.mReactShadowNode.setThemedContext(themedContext);
        }
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    void handleUpdateProperties(ReactStylesDiffMap styles) {
        if (this.mReactShadowNode != null) {
            this.mReactShadowNode.updateProperties(styles);
        }
    }

    @Override // com.facebook.react.flat.FlatShadowNode, com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void addChildAt(ReactShadowNodeImpl child, int i) {
        super.addChildAt(child, i);
        if (this.mForceMountGrandChildrenToView && (child instanceof FlatShadowNode)) {
            ((FlatShadowNode) child).forceMountChildrenToView();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setPadding(int spacingType, float padding) {
        YogaValue current = getStylePadding(spacingType);
        if (current.unit != YogaUnit.POINT || current.value != padding) {
            super.setPadding(spacingType, padding);
            this.mPaddingChanged = true;
            markUpdated();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setPaddingPercent(int spacingType, float percent) {
        YogaValue current = getStylePadding(spacingType);
        if (current.unit != YogaUnit.PERCENT || current.value != percent) {
            super.setPadding(spacingType, percent);
            this.mPaddingChanged = true;
            markUpdated();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void onCollectExtraUpdates(UIViewOperationQueue uiViewOperationQueue) {
        if (this.mReactShadowNode != null && this.mReactShadowNode.hasUnseenUpdates()) {
            this.mReactShadowNode.onCollectExtraUpdates(uiViewOperationQueue);
            markUpdateSeen();
        }
    }
}
