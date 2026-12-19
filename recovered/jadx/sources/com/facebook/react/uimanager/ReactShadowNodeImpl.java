package com.facebook.react.uimanager;

import android.util.Log;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.uimanager.annotations.ReactPropertyHolder;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaBaselineFunction;
import com.facebook.yoga.YogaConfig;
import com.facebook.yoga.YogaConstants;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeCloneFunction;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaValue;
import com.facebook.yoga.YogaWrap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@ReactPropertyHolder
public class ReactShadowNodeImpl implements ReactShadowNode<ReactShadowNodeImpl> {
    private static final boolean DEBUG = true;
    private static final String TAG = ReactShadowNodeImpl.class.getSimpleName();
    private static final YogaConfig sYogaConfig = ReactYogaConfigProvider.get();

    @Nullable
    private ArrayList<ReactShadowNodeImpl> mChildren;
    private final Spacing mDefaultPadding;
    private int mGenerationDebugInformation;
    private long mInstanceHandle;
    private boolean mIsLayoutOnly;

    @Nullable
    private ArrayList<ReactShadowNodeImpl> mNativeChildren;

    @Nullable
    private ReactShadowNodeImpl mNativeParent;

    @Nullable
    private ReactStylesDiffMap mNewProps;
    private boolean mNodeUpdated;
    private ReactShadowNode mOriginalReactShadowNode;
    private final float[] mPadding;
    private final boolean[] mPaddingIsPercent;

    @Nullable
    private ReactShadowNodeImpl mParent;
    private int mReactTag;
    private int mRootTag;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mScreenX;
    private int mScreenY;
    private boolean mShouldNotifyOnLayout;

    @Nullable
    private ThemedReactContext mThemedContext;
    private int mTotalNativeChildren;

    @Nullable
    private String mViewClassName;
    private YogaNode mYogaNode;

    static {
        sYogaConfig.setOnCloneNode(new YogaNodeCloneFunction() { // from class: com.facebook.react.uimanager.ReactShadowNodeImpl.1
            @Override // com.facebook.yoga.YogaNodeCloneFunction
            public YogaNode cloneNode(YogaNode oldYogaNode, YogaNode parent, int childIndex) {
                ReactShadowNodeImpl parentReactShadowNode = (ReactShadowNodeImpl) parent.getData();
                Assertions.assertNotNull(parentReactShadowNode);
                ReactShadowNodeImpl oldReactShadowNode = (ReactShadowNodeImpl) oldYogaNode.getData();
                Assertions.assertNotNull(oldReactShadowNode);
                Log.d(ReactShadowNodeImpl.TAG, "YogaNode started cloning: oldYogaNode: " + oldReactShadowNode + " - parent: " + parentReactShadowNode + " index: " + childIndex);
                ReactShadowNodeImpl newNode = oldReactShadowNode.mutableCopy(oldReactShadowNode.getInstanceHandle());
                parentReactShadowNode.replaceChild(newNode, childIndex);
                return newNode.mYogaNode;
            }
        });
    }

    public ReactShadowNodeImpl() {
        this.mNodeUpdated = DEBUG;
        this.mTotalNativeChildren = 0;
        this.mPadding = new float[9];
        this.mPaddingIsPercent = new boolean[9];
        this.mGenerationDebugInformation = 1;
        this.mOriginalReactShadowNode = null;
        this.mDefaultPadding = new Spacing(0.0f);
        if (!isVirtual()) {
            YogaNode node = YogaNodePool.get().acquire();
            this.mYogaNode = node == null ? new YogaNode(sYogaConfig) : node;
            this.mYogaNode.setData(this);
            Arrays.fill(this.mPadding, 1.0E21f);
            return;
        }
        this.mYogaNode = null;
    }

    protected ReactShadowNodeImpl(ReactShadowNodeImpl original) {
        this.mNodeUpdated = DEBUG;
        this.mTotalNativeChildren = 0;
        this.mPadding = new float[9];
        this.mPaddingIsPercent = new boolean[9];
        this.mGenerationDebugInformation = 1;
        this.mOriginalReactShadowNode = null;
        this.mReactTag = original.mReactTag;
        this.mRootTag = original.mRootTag;
        this.mViewClassName = original.mViewClassName;
        this.mThemedContext = original.mThemedContext;
        this.mShouldNotifyOnLayout = original.mShouldNotifyOnLayout;
        this.mIsLayoutOnly = original.mIsLayoutOnly;
        this.mNativeParent = original.mNativeParent;
        this.mDefaultPadding = new Spacing(original.mDefaultPadding);
        this.mNodeUpdated = DEBUG;
        this.mScreenX = 0;
        this.mScreenY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mGenerationDebugInformation = original.mGenerationDebugInformation + 1;
        System.arraycopy(original.mPadding, 0, this.mPadding, 0, original.mPadding.length);
        System.arraycopy(original.mPaddingIsPercent, 0, this.mPaddingIsPercent, 0, original.mPaddingIsPercent.length);
        this.mNewProps = null;
        this.mParent = null;
        this.mOriginalReactShadowNode = original;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceChild(ReactShadowNodeImpl newNode, int childIndex) {
        this.mChildren.remove(childIndex);
        this.mChildren.add(childIndex, newNode);
        newNode.mParent = this;
    }

    protected ReactShadowNodeImpl copy() {
        return new ReactShadowNodeImpl(this);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopy(long instanceHandle) {
        ReactShadowNodeImpl copy = copy();
        Assertions.assertCondition(getClass() == copy.getClass() ? DEBUG : false, "Copied shadow node must use the same class");
        copy.mInstanceHandle = instanceHandle;
        if (this.mYogaNode != null) {
            copy.mYogaNode = this.mYogaNode.m187clone();
            copy.mYogaNode.setData(copy);
        } else {
            copy.mYogaNode = null;
        }
        copy.mNativeChildren = this.mNativeChildren == null ? null : new ArrayList<>(this.mNativeChildren);
        copy.mTotalNativeChildren = this.mTotalNativeChildren;
        copy.mChildren = this.mChildren != null ? new ArrayList<>(this.mChildren) : null;
        return copy;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopyWithNewChildren(long instanceHandle) {
        ReactShadowNodeImpl copy = copy();
        copy.mInstanceHandle = instanceHandle;
        Assertions.assertCondition(getClass() == copy.getClass() ? DEBUG : false, "Copied shadow node must use the same class");
        if (this.mYogaNode != null) {
            copy.mYogaNode = this.mYogaNode.cloneWithNewChildren();
            copy.mYogaNode.setData(copy);
        } else {
            copy.mYogaNode = null;
        }
        copy.mNativeChildren = null;
        copy.mChildren = null;
        copy.mTotalNativeChildren = 0;
        return copy;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopyWithNewProps(long instanceHandle, @Nullable ReactStylesDiffMap newProps) {
        ReactShadowNodeImpl copy = mutableCopy(instanceHandle);
        if (newProps != null) {
            copy.updateProperties(newProps);
            copy.mNewProps = newProps;
        }
        return copy;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopyWithNewChildrenAndProps(long instanceHandle, @Nullable ReactStylesDiffMap newProps) {
        ReactShadowNodeImpl copy = mutableCopyWithNewChildren(instanceHandle);
        if (newProps != null) {
            copy.updateProperties(newProps);
            copy.mNewProps = newProps;
        }
        return copy;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtual() {
        return false;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtualAnchor() {
        return false;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public boolean isYogaLeafNode() {
        return isMeasureDefined();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final String getViewClass() {
        return (String) Assertions.assertNotNull(this.mViewClassName);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final boolean hasUpdates() {
        if (this.mNodeUpdated || hasNewLayout() || isDirty()) {
            return DEBUG;
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void markUpdateSeen() {
        this.mNodeUpdated = false;
        if (hasNewLayout()) {
            markLayoutSeen();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void markUpdated() {
        if (!this.mNodeUpdated) {
            this.mNodeUpdated = DEBUG;
            ReactShadowNodeImpl parent = getParent();
            if (parent != null) {
                parent.markUpdated();
            }
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final boolean hasUnseenUpdates() {
        return this.mNodeUpdated;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void dirty() {
        if (!isVirtual()) {
            this.mYogaNode.dirty();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final boolean isDirty() {
        if (this.mYogaNode == null || !this.mYogaNode.isDirty()) {
            return false;
        }
        return DEBUG;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void addChildAt(ReactShadowNodeImpl child, int i) {
        if (this.mChildren == null) {
            this.mChildren = new ArrayList<>(4);
        }
        this.mChildren.add(i, child);
        child.mParent = this;
        if (this.mYogaNode != null && !isYogaLeafNode()) {
            YogaNode childYogaNode = child.mYogaNode;
            if (childYogaNode == null) {
                throw new RuntimeException("Cannot add a child that doesn't have a YogaNode to a parent without a measure function! (Trying to add a '" + child.toString() + "' to a '" + toString() + "')");
            }
            this.mYogaNode.addChildAt(childYogaNode, i);
        }
        markUpdated();
        int increase = child.isLayoutOnly() ? child.getTotalNativeChildren() : 1;
        this.mTotalNativeChildren += increase;
        updateNativeChildrenCountInParent(increase);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl removeChildAt(int i) {
        if (this.mChildren == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i + " out of bounds: node has no children");
        }
        ReactShadowNodeImpl removed = this.mChildren.remove(i);
        removed.mParent = null;
        if (this.mYogaNode != null && !isYogaLeafNode()) {
            this.mYogaNode.removeChildAt(i);
        }
        markUpdated();
        int decrease = removed.isLayoutOnly() ? removed.getTotalNativeChildren() : 1;
        this.mTotalNativeChildren -= decrease;
        updateNativeChildrenCountInParent(-decrease);
        return removed;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int getChildCount() {
        if (this.mChildren == null) {
            return 0;
        }
        return this.mChildren.size();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final ReactShadowNodeImpl getChildAt(int i) {
        if (this.mChildren == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i + " out of bounds: node has no children");
        }
        return this.mChildren.get(i);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int indexOf(ReactShadowNodeImpl child) {
        if (this.mChildren == null) {
            return -1;
        }
        return this.mChildren.indexOf(child);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void removeAndDisposeAllChildren() {
        if (getChildCount() != 0) {
            int decrease = 0;
            for (int i = getChildCount() - 1; i >= 0; i--) {
                if (this.mYogaNode != null && !isYogaLeafNode()) {
                    this.mYogaNode.removeChildAt(i);
                }
                ReactShadowNodeImpl toRemove = getChildAt(i);
                toRemove.mParent = null;
                toRemove.dispose();
                decrease += toRemove.isLayoutOnly() ? toRemove.getTotalNativeChildren() : 1;
            }
            ((ArrayList) Assertions.assertNotNull(this.mChildren)).clear();
            markUpdated();
            this.mTotalNativeChildren -= decrease;
            updateNativeChildrenCountInParent(-decrease);
        }
    }

    private void updateNativeChildrenCountInParent(int delta) {
        if (this.mIsLayoutOnly) {
            for (ReactShadowNodeImpl parent = getParent(); parent != null; parent = parent.getParent()) {
                parent.mTotalNativeChildren += delta;
                if (!parent.isLayoutOnly()) {
                    return;
                }
            }
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void onBeforeLayout() {
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void updateProperties(ReactStylesDiffMap props) {
        ViewManagerPropertyUpdater.updateProps(this, props);
        onAfterUpdateTransaction();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void onAfterUpdateTransaction() {
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    @Nullable
    public ReactStylesDiffMap getNewProps() {
        return this.mNewProps;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void onCollectExtraUpdates(UIViewOperationQueue uiViewOperationQueue) {
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public boolean dispatchUpdates(float absoluteX, float absoluteY, UIViewOperationQueue uiViewOperationQueue, @Nullable NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer) {
        if (this.mNodeUpdated) {
            onCollectExtraUpdates(uiViewOperationQueue);
        }
        if (hasNewLayout()) {
            float layoutX = getLayoutX();
            float layoutY = getLayoutY();
            int newAbsoluteLeft = Math.round(absoluteX + layoutX);
            int newAbsoluteTop = Math.round(absoluteY + layoutY);
            int newAbsoluteRight = Math.round(absoluteX + layoutX + getLayoutWidth());
            int newAbsoluteBottom = Math.round(absoluteY + layoutY + getLayoutHeight());
            int newScreenX = Math.round(layoutX);
            int newScreenY = Math.round(layoutY);
            int newScreenWidth = newAbsoluteRight - newAbsoluteLeft;
            int newScreenHeight = newAbsoluteBottom - newAbsoluteTop;
            boolean layoutHasChanged = (newScreenX == this.mScreenX && newScreenY == this.mScreenY && newScreenWidth == this.mScreenWidth && newScreenHeight == this.mScreenHeight) ? false : DEBUG;
            this.mScreenX = newScreenX;
            this.mScreenY = newScreenY;
            this.mScreenWidth = newScreenWidth;
            this.mScreenHeight = newScreenHeight;
            if (layoutHasChanged) {
                if (nativeViewHierarchyOptimizer != null) {
                    nativeViewHierarchyOptimizer.handleUpdateLayout(this);
                    return layoutHasChanged;
                }
                uiViewOperationQueue.enqueueUpdateLayout(getParent().getReactTag(), getReactTag(), getScreenX(), getScreenY(), getScreenWidth(), getScreenHeight());
                return layoutHasChanged;
            }
            return layoutHasChanged;
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int getReactTag() {
        return this.mReactTag;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setReactTag(int reactTag) {
        this.mReactTag = reactTag;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int getRootTag() {
        Assertions.assertCondition(this.mRootTag != 0 ? DEBUG : false);
        return this.mRootTag;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void setRootTag(int rootTag) {
        this.mRootTag = rootTag;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void setViewClassName(String viewClassName) {
        this.mViewClassName = viewClassName;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    @Nullable
    public final ReactShadowNodeImpl getParent() {
        return this.mParent;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final ThemedReactContext getThemedContext() {
        return (ThemedReactContext) Assertions.assertNotNull(this.mThemedContext);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setThemedContext(ThemedReactContext themedContext) {
        this.mThemedContext = themedContext;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final boolean shouldNotifyOnLayout() {
        return this.mShouldNotifyOnLayout;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void calculateLayout() {
        this.mYogaNode.calculateLayout(1.0E21f, 1.0E21f);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final boolean hasNewLayout() {
        if (this.mYogaNode == null || !this.mYogaNode.hasNewLayout()) {
            return false;
        }
        return DEBUG;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void markLayoutSeen() {
        if (this.mYogaNode != null) {
            this.mYogaNode.markLayoutSeen();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void addNativeChildAt(ReactShadowNodeImpl child, int nativeIndex) {
        boolean z = DEBUG;
        Assertions.assertCondition(!this.mIsLayoutOnly);
        if (child.mIsLayoutOnly) {
            z = false;
        }
        Assertions.assertCondition(z);
        if (this.mNativeChildren == null) {
            this.mNativeChildren = new ArrayList<>(4);
        }
        this.mNativeChildren.add(nativeIndex, child);
        child.mNativeParent = this;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final ReactShadowNodeImpl removeNativeChildAt(int i) {
        Assertions.assertNotNull(this.mNativeChildren);
        ReactShadowNodeImpl removed = this.mNativeChildren.remove(i);
        removed.mNativeParent = null;
        return removed;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void removeAllNativeChildren() {
        if (this.mNativeChildren != null) {
            for (int i = this.mNativeChildren.size() - 1; i >= 0; i--) {
                this.mNativeChildren.get(i).mNativeParent = null;
            }
            this.mNativeChildren.clear();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int getNativeChildCount() {
        if (this.mNativeChildren == null) {
            return 0;
        }
        return this.mNativeChildren.size();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int indexOfNativeChild(ReactShadowNodeImpl nativeChild) {
        Assertions.assertNotNull(this.mNativeChildren);
        return this.mNativeChildren.indexOf(nativeChild);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    @Nullable
    public final ReactShadowNodeImpl getNativeParent() {
        return this.mNativeParent;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final void setIsLayoutOnly(boolean isLayoutOnly) {
        boolean z = DEBUG;
        Assertions.assertCondition(getParent() == null, "Must remove from no opt parent first");
        Assertions.assertCondition(this.mNativeParent == null, "Must remove from native parent first");
        if (getNativeChildCount() != 0) {
            z = false;
        }
        Assertions.assertCondition(z, "Must remove all native children first");
        this.mIsLayoutOnly = isLayoutOnly;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final boolean isLayoutOnly() {
        return this.mIsLayoutOnly;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int getTotalNativeChildren() {
        return this.mTotalNativeChildren;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public boolean isDescendantOf(ReactShadowNodeImpl ancestorNode) {
        for (ReactShadowNodeImpl parentNode = getParent(); parentNode != null; parentNode = parentNode.getParent()) {
            if (parentNode == ancestorNode) {
                return DEBUG;
            }
        }
        return false;
    }

    public String toString() {
        return "[" + this.mViewClassName + " " + getReactTag() + "]";
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setLocalData(Object data) {
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final int getNativeOffsetForChild(ReactShadowNodeImpl child) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < getChildCount(); i++) {
            ReactShadowNodeImpl current = getChildAt(i);
            if (child == current) {
                found = DEBUG;
                break;
            }
            index += current.isLayoutOnly() ? current.getTotalNativeChildren() : 1;
        }
        if (!found) {
            throw new RuntimeException("Child " + child.getReactTag() + " was not a child of " + this.mReactTag);
        }
        return index;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final float getLayoutX() {
        return this.mYogaNode.getLayoutX();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final float getLayoutY() {
        return this.mYogaNode.getLayoutY();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final float getLayoutWidth() {
        return this.mYogaNode.getLayoutWidth();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final float getLayoutHeight() {
        return this.mYogaNode.getLayoutHeight();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public int getScreenX() {
        return this.mScreenX;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public int getScreenY() {
        return this.mScreenY;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public int getScreenWidth() {
        return this.mScreenWidth;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public int getScreenHeight() {
        return this.mScreenHeight;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final YogaDirection getLayoutDirection() {
        return this.mYogaNode.getLayoutDirection();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setLayoutDirection(YogaDirection direction) {
        this.mYogaNode.setDirection(direction);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final YogaValue getStyleWidth() {
        return this.mYogaNode.getWidth();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleWidth(float widthPx) {
        this.mYogaNode.setWidth(widthPx);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleWidthPercent(float percent) {
        this.mYogaNode.setWidthPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleWidthAuto() {
        this.mYogaNode.setWidthAuto();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMinWidth(float widthPx) {
        this.mYogaNode.setMinWidth(widthPx);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMinWidthPercent(float percent) {
        this.mYogaNode.setMinWidthPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMaxWidth(float widthPx) {
        this.mYogaNode.setMaxWidth(widthPx);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMaxWidthPercent(float percent) {
        this.mYogaNode.setMaxWidthPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final YogaValue getStyleHeight() {
        return this.mYogaNode.getHeight();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleHeight(float heightPx) {
        this.mYogaNode.setHeight(heightPx);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleHeightPercent(float percent) {
        this.mYogaNode.setHeightPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleHeightAuto() {
        this.mYogaNode.setHeightAuto();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMinHeight(float widthPx) {
        this.mYogaNode.setMinHeight(widthPx);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMinHeightPercent(float percent) {
        this.mYogaNode.setMinHeightPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMaxHeight(float widthPx) {
        this.mYogaNode.setMaxHeight(widthPx);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleMaxHeightPercent(float percent) {
        this.mYogaNode.setMaxHeightPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlex(float flex) {
        this.mYogaNode.setFlex(flex);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexGrow(float flexGrow) {
        this.mYogaNode.setFlexGrow(flexGrow);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexShrink(float flexShrink) {
        this.mYogaNode.setFlexShrink(flexShrink);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexBasis(float flexBasis) {
        this.mYogaNode.setFlexBasis(flexBasis);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexBasisAuto() {
        this.mYogaNode.setFlexBasisAuto();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexBasisPercent(float percent) {
        this.mYogaNode.setFlexBasisPercent(percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setStyleAspectRatio(float aspectRatio) {
        this.mYogaNode.setAspectRatio(aspectRatio);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexDirection(YogaFlexDirection flexDirection) {
        this.mYogaNode.setFlexDirection(flexDirection);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setFlexWrap(YogaWrap wrap) {
        this.mYogaNode.setWrap(wrap);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setAlignSelf(YogaAlign alignSelf) {
        this.mYogaNode.setAlignSelf(alignSelf);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setAlignItems(YogaAlign alignItems) {
        this.mYogaNode.setAlignItems(alignItems);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setAlignContent(YogaAlign alignContent) {
        this.mYogaNode.setAlignContent(alignContent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setJustifyContent(YogaJustify justifyContent) {
        this.mYogaNode.setJustifyContent(justifyContent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setOverflow(YogaOverflow overflow) {
        this.mYogaNode.setOverflow(overflow);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setDisplay(YogaDisplay display) {
        this.mYogaNode.setDisplay(display);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setMargin(int spacingType, float margin) {
        this.mYogaNode.setMargin(YogaEdge.fromInt(spacingType), margin);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setMarginPercent(int spacingType, float percent) {
        this.mYogaNode.setMarginPercent(YogaEdge.fromInt(spacingType), percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setMarginAuto(int spacingType) {
        this.mYogaNode.setMarginAuto(YogaEdge.fromInt(spacingType));
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final float getPadding(int spacingType) {
        return this.mYogaNode.getLayoutPadding(YogaEdge.fromInt(spacingType));
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public final YogaValue getStylePadding(int spacingType) {
        return this.mYogaNode.getPadding(YogaEdge.fromInt(spacingType));
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setDefaultPadding(int spacingType, float padding) {
        this.mDefaultPadding.set(spacingType, padding);
        updatePadding();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setPadding(int spacingType, float padding) {
        this.mPadding[spacingType] = padding;
        this.mPaddingIsPercent[spacingType] = false;
        updatePadding();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setPaddingPercent(int spacingType, float percent) {
        this.mPadding[spacingType] = percent;
        this.mPaddingIsPercent[spacingType] = !YogaConstants.isUndefined(percent) ? DEBUG : false;
        updatePadding();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    private void updatePadding() {
        for (int spacingType = 0; spacingType <= 8; spacingType++) {
            if (spacingType == 0 || spacingType == 2 || spacingType == 4 || spacingType == 5) {
                if (YogaConstants.isUndefined(this.mPadding[spacingType]) && YogaConstants.isUndefined(this.mPadding[6]) && YogaConstants.isUndefined(this.mPadding[8])) {
                    this.mYogaNode.setPadding(YogaEdge.fromInt(spacingType), this.mDefaultPadding.getRaw(spacingType));
                } else if (this.mPaddingIsPercent[spacingType]) {
                    this.mYogaNode.setPaddingPercent(YogaEdge.fromInt(spacingType), this.mPadding[spacingType]);
                } else {
                    this.mYogaNode.setPadding(YogaEdge.fromInt(spacingType), this.mPadding[spacingType]);
                }
            } else if (spacingType == 1 || spacingType == 3) {
                if (YogaConstants.isUndefined(this.mPadding[spacingType]) && YogaConstants.isUndefined(this.mPadding[7]) && YogaConstants.isUndefined(this.mPadding[8])) {
                    this.mYogaNode.setPadding(YogaEdge.fromInt(spacingType), this.mDefaultPadding.getRaw(spacingType));
                } else if (this.mPaddingIsPercent[spacingType]) {
                    this.mYogaNode.setPaddingPercent(YogaEdge.fromInt(spacingType), this.mPadding[spacingType]);
                } else {
                    this.mYogaNode.setPadding(YogaEdge.fromInt(spacingType), this.mPadding[spacingType]);
                }
            } else if (YogaConstants.isUndefined(this.mPadding[spacingType])) {
                this.mYogaNode.setPadding(YogaEdge.fromInt(spacingType), this.mDefaultPadding.getRaw(spacingType));
            } else if (this.mPaddingIsPercent[spacingType]) {
                this.mYogaNode.setPaddingPercent(YogaEdge.fromInt(spacingType), this.mPadding[spacingType]);
            } else {
                this.mYogaNode.setPadding(YogaEdge.fromInt(spacingType), this.mPadding[spacingType]);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setBorder(int spacingType, float borderWidth) {
        this.mYogaNode.setBorder(YogaEdge.fromInt(spacingType), borderWidth);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setPosition(int spacingType, float position) {
        this.mYogaNode.setPosition(YogaEdge.fromInt(spacingType), position);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setPositionPercent(int spacingType, float percent) {
        this.mYogaNode.setPositionPercent(YogaEdge.fromInt(spacingType), percent);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setPositionType(YogaPositionType positionType) {
        this.mYogaNode.setPositionType(positionType);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setShouldNotifyOnLayout(boolean shouldNotifyOnLayout) {
        this.mShouldNotifyOnLayout = shouldNotifyOnLayout;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setBaselineFunction(YogaBaselineFunction baselineFunction) {
        this.mYogaNode.setBaselineFunction(baselineFunction);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setMeasureFunction(YogaMeasureFunction measureFunction) {
        this.mYogaNode.setMeasureFunction(measureFunction);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public boolean isMeasureDefined() {
        return this.mYogaNode.isMeasureDefined();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public String getHierarchyInfo() {
        StringBuilder sb = new StringBuilder();
        getHierarchyInfoWithIndentation(sb, 0);
        return sb.toString();
    }

    private void getHierarchyInfoWithIndentation(StringBuilder result, int level) {
        for (int i = 0; i < level; i++) {
            result.append("  ");
        }
        result.append("<").append(getClass().getSimpleName()).append(" view='").append(getViewClass()).append("' tag=").append(getReactTag()).append(" gen=").append(this.mGenerationDebugInformation);
        if (this.mYogaNode != null) {
            result.append(" layout='x:").append(getScreenX()).append(" y:").append(getScreenY()).append(" w:").append(getLayoutWidth()).append(" h:").append(getLayoutHeight()).append("'");
        } else {
            result.append("(virtual node)");
        }
        result.append(">\n");
        if (getChildCount() != 0) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                getChildAt(i2).getHierarchyInfoWithIndentation(result, level + 1);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void dispose() {
        if (this.mYogaNode != null) {
            this.mYogaNode.reset();
            YogaNodePool.get().release(this.mYogaNode);
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    @Nullable
    public List<ReactShadowNode> getChildrenList() {
        if (this.mChildren == null) {
            return null;
        }
        return Collections.unmodifiableList(this.mChildren);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNode getOriginalReactShadowNode() {
        return this.mOriginalReactShadowNode;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setOriginalReactShadowNode(ReactShadowNode node) {
        this.mOriginalReactShadowNode = node;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public long getInstanceHandle() {
        return this.mInstanceHandle;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNode
    public void setInstanceHandle(long instanceHandle) {
        this.mInstanceHandle = instanceHandle;
    }
}
