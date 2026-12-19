package com.facebook.react.flat;

import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.UIImplementation;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.ViewManagerRegistry;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.ReactVirtualTextViewManager;
import com.facebook.yoga.YogaDirection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class FlatUIImplementation extends UIImplementation {
    private static final Map<String, Class<? extends ViewManager>> flatManagerClassMap = new HashMap();
    private final boolean mMemoryImprovementEnabled;
    private final MoveProxy mMoveProxy;

    @Nullable
    private RCTImageViewManager mRCTImageViewManager;
    private final ReactApplicationContext mReactContext;
    private final StateBuilder mStateBuilder;

    static {
        flatManagerClassMap.put("RCTView", RCTViewManager.class);
        flatManagerClassMap.put(ReactTextViewManager.REACT_CLASS, RCTTextManager.class);
        flatManagerClassMap.put(ReactRawTextManager.REACT_CLASS, RCTRawTextManager.class);
        flatManagerClassMap.put(ReactVirtualTextViewManager.REACT_CLASS, RCTVirtualTextManager.class);
        flatManagerClassMap.put("RCTTextInlineImage", RCTTextInlineImageManager.class);
        flatManagerClassMap.put("RCTImageView", RCTImageViewManager.class);
        flatManagerClassMap.put("AndroidTextInput", RCTTextInputManager.class);
        flatManagerClassMap.put("AndroidViewPager", RCTViewPagerManager.class);
        flatManagerClassMap.put("ARTSurfaceView", FlatARTSurfaceViewManager.class);
        flatManagerClassMap.put("RCTModalHostView", RCTModalHostManager.class);
    }

    private static Map<String, ViewManager> buildViewManagerMap(List<ViewManager> viewManagers) {
        Class<? extends ViewManager> flatClazz;
        Map<String, ViewManager> viewManagerMap = new HashMap<>();
        for (ViewManager viewManager : viewManagers) {
            viewManagerMap.put(viewManager.getName(), viewManager);
        }
        for (Map.Entry<String, Class<? extends ViewManager>> entry : flatManagerClassMap.entrySet()) {
            String name = entry.getKey();
            ViewManager maybeFlatViewManager = viewManagerMap.get(name);
            if (maybeFlatViewManager != null && maybeFlatViewManager.getClass() != (flatClazz = entry.getValue())) {
                try {
                    viewManagerMap.put(name, flatClazz.newInstance());
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Unable to access flat class for " + name, e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Unable to instantiate flat class for " + name, e2);
                }
            }
        }
        return viewManagerMap;
    }

    public static FlatUIImplementation createInstance(ReactApplicationContext reactContext, List<ViewManager> viewManagers, EventDispatcher eventDispatcher, boolean memoryImprovementEnabled, int minTimeLeftInFrameForNonBatchedOperationMs) {
        Object callerContext;
        Map<String, ViewManager> viewManagerMap = buildViewManagerMap(viewManagers);
        RCTImageViewManager imageViewManager = (RCTImageViewManager) viewManagerMap.get("RCTImageView");
        if (imageViewManager != null && (callerContext = imageViewManager.getCallerContext()) != null) {
            RCTImageView.setCallerContext(callerContext);
        }
        DraweeRequestHelper.setResources(reactContext.getResources());
        TypefaceCache.setAssetManager(reactContext.getAssets());
        ViewManagerRegistry viewManagerRegistry = new ViewManagerRegistry(viewManagerMap);
        FlatNativeViewHierarchyManager nativeViewHierarchyManager = new FlatNativeViewHierarchyManager(viewManagerRegistry);
        FlatUIViewOperationQueue operationsQueue = new FlatUIViewOperationQueue(reactContext, nativeViewHierarchyManager, minTimeLeftInFrameForNonBatchedOperationMs);
        return new FlatUIImplementation(reactContext, imageViewManager, viewManagerRegistry, operationsQueue, eventDispatcher, memoryImprovementEnabled);
    }

    private FlatUIImplementation(ReactApplicationContext reactContext, @Nullable RCTImageViewManager rctImageViewManager, ViewManagerRegistry viewManagers, FlatUIViewOperationQueue operationsQueue, EventDispatcher eventDispatcher, boolean memoryImprovementEnabled) {
        super(reactContext, viewManagers, operationsQueue, eventDispatcher);
        this.mMoveProxy = new MoveProxy();
        this.mReactContext = reactContext;
        this.mRCTImageViewManager = rctImageViewManager;
        this.mStateBuilder = new StateBuilder(operationsQueue);
        this.mMemoryImprovementEnabled = memoryImprovementEnabled;
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    protected ReactShadowNode createRootShadowNode() {
        if (this.mRCTImageViewManager != null) {
            this.mReactContext.getNativeModule(FrescoModule.class);
            DraweeRequestHelper.setDraweeControllerBuilder(this.mRCTImageViewManager.getDraweeControllerBuilder());
            this.mRCTImageViewManager = null;
        }
        ReactShadowNode node = new FlatRootShadowNode();
        I18nUtil sharedI18nUtilInstance = I18nUtil.getInstance();
        if (sharedI18nUtilInstance.isRTL(this.mReactContext)) {
            node.setLayoutDirection(YogaDirection.RTL);
        }
        return node;
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    protected ReactShadowNode createShadowNode(String className) {
        ReactShadowNode cssNode = super.createShadowNode(className);
        if (!(cssNode instanceof FlatShadowNode) && !cssNode.isVirtual()) {
            ViewManager viewManager = resolveViewManager(className);
            return new NativeViewWrapper(viewManager);
        }
        return cssNode;
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    protected void handleCreateView(ReactShadowNode cssNode, int rootViewTag, @Nullable ReactStylesDiffMap styles) {
        if (cssNode instanceof FlatShadowNode) {
            FlatShadowNode node = (FlatShadowNode) cssNode;
            if (styles != null) {
                node.handleUpdateProperties(styles);
            }
            if (node.mountsToView()) {
                this.mStateBuilder.enqueueCreateOrUpdateView(node, styles);
                return;
            }
            return;
        }
        super.handleCreateView(cssNode, rootViewTag, styles);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    protected void handleUpdateView(ReactShadowNode cssNode, String className, ReactStylesDiffMap styles) {
        if (cssNode instanceof FlatShadowNode) {
            FlatShadowNode node = (FlatShadowNode) cssNode;
            node.handleUpdateProperties(styles);
            if (node.mountsToView()) {
                this.mStateBuilder.enqueueCreateOrUpdateView(node, styles);
                return;
            }
            return;
        }
        super.handleUpdateView(cssNode, className, styles);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void manageChildren(int viewTag, @Nullable ReadableArray moveFrom, @Nullable ReadableArray moveTo, @Nullable ReadableArray addChildTags, @Nullable ReadableArray addAtIndices, @Nullable ReadableArray removeFrom) {
        ReactShadowNode parentNode = resolveShadowNode(viewTag);
        removeChildren(parentNode, moveFrom, moveTo, removeFrom);
        addChildren(parentNode, addChildTags, addAtIndices);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void setChildren(int viewTag, ReadableArray children) {
        ReactShadowNode parentNode = resolveShadowNode(viewTag);
        for (int i = 0; i < children.size(); i++) {
            ReactShadowNode addToChild = resolveShadowNode(children.getInt(i));
            addChildAt(parentNode, addToChild, i, i - 1);
        }
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void measure(int reactTag, Callback callback) {
        measureHelper(reactTag, false, callback);
    }

    private void measureHelper(int reactTag, boolean relativeToWindow, Callback callback) {
        FlatShadowNode node = (FlatShadowNode) resolveShadowNode(reactTag);
        if (node.mountsToView()) {
            this.mStateBuilder.ensureBackingViewIsCreated(node);
            if (relativeToWindow) {
                super.measureInWindow(reactTag, callback);
                return;
            } else {
                super.measure(reactTag, callback);
                return;
            }
        }
        while (node != null && node.isVirtual()) {
            node = (FlatShadowNode) node.getParent();
        }
        if (node != null) {
            float width = node.getLayoutWidth();
            float height = node.getLayoutHeight();
            boolean nodeMountsToView = node.mountsToView();
            float xInParent = nodeMountsToView ? node.getLayoutX() : 0.0f;
            float yInParent = nodeMountsToView ? node.getLayoutY() : 0.0f;
            while (!node.mountsToView()) {
                if (!node.isVirtual()) {
                    xInParent += node.getLayoutX();
                    yInParent += node.getLayoutY();
                }
                node = (FlatShadowNode) Assertions.assumeNotNull((FlatShadowNode) node.getParent());
            }
            float parentWidth = node.getLayoutWidth();
            float parentHeight = node.getLayoutHeight();
            FlatUIViewOperationQueue operationsQueue = this.mStateBuilder.getOperationsQueue();
            operationsQueue.enqueueMeasureVirtualView(node.getReactTag(), xInParent / parentWidth, yInParent / parentHeight, width / parentWidth, height / parentHeight, relativeToWindow, callback);
        }
    }

    private void ensureMountsToViewAndBackingViewIsCreated(int reactTag) {
        FlatShadowNode node = (FlatShadowNode) resolveShadowNode(reactTag);
        if (!node.isBackingViewCreated()) {
            node.forceMountToView();
            this.mStateBuilder.ensureBackingViewIsCreated(node);
        }
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void findSubviewIn(int reactTag, float targetX, float targetY, Callback callback) {
        ensureMountsToViewAndBackingViewIsCreated(reactTag);
        super.findSubviewIn(reactTag, targetX, targetY, callback);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void measureInWindow(int reactTag, Callback callback) {
        measureHelper(reactTag, true, callback);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void addAnimation(int reactTag, int animationID, Callback onSuccess) {
        ensureMountsToViewAndBackingViewIsCreated(reactTag);
        super.addAnimation(reactTag, animationID, onSuccess);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void dispatchViewManagerCommand(int reactTag, int commandId, ReadableArray commandArgs) {
        ensureMountsToViewAndBackingViewIsCreated(reactTag);
        this.mStateBuilder.enqueueViewManagerCommand(reactTag, commandId, commandArgs);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void showPopupMenu(int reactTag, ReadableArray items, Callback error, Callback success) {
        ensureMountsToViewAndBackingViewIsCreated(reactTag);
        super.showPopupMenu(reactTag, items, error, success);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void sendAccessibilityEvent(int reactTag, int eventType) {
        ensureMountsToViewAndBackingViewIsCreated(reactTag);
        super.sendAccessibilityEvent(reactTag, eventType);
    }

    private void removeChildren(ReactShadowNode parentNode, @Nullable ReadableArray moveFrom, @Nullable ReadableArray moveTo, @Nullable ReadableArray removeFrom) {
        int removeFromIndex;
        int removeFromChildIndex;
        int prevIndex = Integer.MAX_VALUE;
        this.mMoveProxy.setup(moveFrom, moveTo);
        int moveFromIndex = this.mMoveProxy.size() - 1;
        int moveFromChildIndex = moveFromIndex == -1 ? -1 : this.mMoveProxy.getMoveFrom(moveFromIndex);
        int numToRemove = removeFrom == null ? 0 : removeFrom.size();
        int[] indicesToRemove = new int[numToRemove];
        if (numToRemove > 0) {
            Assertions.assertNotNull(removeFrom);
            for (int i = 0; i < numToRemove; i++) {
                int indexToRemove = removeFrom.getInt(i);
                indicesToRemove[i] = indexToRemove;
            }
        }
        Arrays.sort(indicesToRemove);
        if (removeFrom == null) {
            removeFromIndex = -1;
            removeFromChildIndex = -1;
        } else {
            removeFromIndex = indicesToRemove.length - 1;
            removeFromChildIndex = indicesToRemove[removeFromIndex];
        }
        while (true) {
            if (moveFromChildIndex > removeFromChildIndex) {
                moveChild(removeChildAt(parentNode, moveFromChildIndex, prevIndex), moveFromIndex);
                prevIndex = moveFromChildIndex;
                moveFromIndex--;
                moveFromChildIndex = moveFromIndex == -1 ? -1 : this.mMoveProxy.getMoveFrom(moveFromIndex);
            } else if (removeFromChildIndex > moveFromChildIndex) {
                removeChild(removeChildAt(parentNode, removeFromChildIndex, prevIndex), parentNode);
                prevIndex = removeFromChildIndex;
                removeFromIndex--;
                removeFromChildIndex = removeFromIndex == -1 ? -1 : indicesToRemove[removeFromIndex];
            } else {
                return;
            }
        }
    }

    private void removeChild(ReactShadowNode child, ReactShadowNode parentNode) {
        dropNativeViews(child, parentNode);
        removeShadowNode(child);
    }

    private void dropNativeViews(ReactShadowNode child, ReactShadowNode parentNode) {
        if (child instanceof FlatShadowNode) {
            FlatShadowNode node = (FlatShadowNode) child;
            if (node.mountsToView() && node.isBackingViewCreated()) {
                int tag = -1;
                for (ReactShadowNode tmpNode = parentNode; tmpNode != null; tmpNode = tmpNode.getParent()) {
                    if (tmpNode instanceof FlatShadowNode) {
                        FlatShadowNode flatTmpNode = (FlatShadowNode) tmpNode;
                        if (flatTmpNode.mountsToView() && flatTmpNode.isBackingViewCreated() && flatTmpNode.getParent() != null) {
                            tag = flatTmpNode.getReactTag();
                            break;
                        }
                    }
                }
                this.mStateBuilder.dropView(node, tag);
                return;
            }
        }
        int childCount = child.getChildCount();
        for (int i = 0; i != childCount; i++) {
            dropNativeViews(child.getChildAt(i), child);
        }
    }

    private void moveChild(ReactShadowNode child, int moveFromIndex) {
        this.mMoveProxy.setChildMoveFrom(moveFromIndex, child);
    }

    private void addChildren(ReactShadowNode parentNode, @Nullable ReadableArray addChildTags, @Nullable ReadableArray addAtIndices) {
        int moveToIndex;
        int moveToChildIndex;
        int numNodesToAdd;
        int addToIndex;
        int addToChildIndex;
        int prevIndex = -1;
        if (this.mMoveProxy.size() == 0) {
            moveToIndex = Integer.MAX_VALUE;
            moveToChildIndex = Integer.MAX_VALUE;
        } else {
            moveToIndex = 0;
            moveToChildIndex = this.mMoveProxy.getMoveTo(0);
        }
        if (addAtIndices == null) {
            numNodesToAdd = 0;
            addToIndex = Integer.MAX_VALUE;
            addToChildIndex = Integer.MAX_VALUE;
        } else {
            numNodesToAdd = addAtIndices.size();
            addToIndex = 0;
            addToChildIndex = addAtIndices.getInt(0);
        }
        while (true) {
            if (addToChildIndex < moveToChildIndex) {
                ReactShadowNode addToChild = resolveShadowNode(addChildTags.getInt(addToIndex));
                addChildAt(parentNode, addToChild, addToChildIndex, prevIndex);
                prevIndex = addToChildIndex;
                addToIndex++;
                if (addToIndex == numNodesToAdd) {
                    addToChildIndex = Integer.MAX_VALUE;
                } else {
                    addToChildIndex = addAtIndices.getInt(addToIndex);
                }
            } else if (moveToChildIndex < addToChildIndex) {
                ReactShadowNode moveToChild = this.mMoveProxy.getChildMoveTo(moveToIndex);
                addChildAt(parentNode, moveToChild, moveToChildIndex, prevIndex);
                prevIndex = moveToChildIndex;
                moveToIndex++;
                if (moveToIndex == this.mMoveProxy.size()) {
                    moveToChildIndex = Integer.MAX_VALUE;
                } else {
                    moveToChildIndex = this.mMoveProxy.getMoveTo(moveToIndex);
                }
            } else {
                return;
            }
        }
    }

    private static ReactShadowNode removeChildAt(ReactShadowNode parentNode, int index, int prevIndex) {
        if (index >= prevIndex) {
            throw new RuntimeException("Invariant failure, needs sorting! " + index + " >= " + prevIndex);
        }
        return parentNode.removeChildAt(index);
    }

    private static void addChildAt(ReactShadowNode parentNode, ReactShadowNode childNode, int index, int prevIndex) {
        if (index <= prevIndex) {
            throw new RuntimeException("Invariant failure, needs sorting! " + index + " <= " + prevIndex);
        }
        parentNode.addChildAt(childNode, index);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    protected void updateViewHierarchy() {
        super.updateViewHierarchy();
        this.mStateBuilder.afterUpdateViewHierarchy(this.mEventDispatcher);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    protected void applyUpdatesRecursive(ReactShadowNode cssNode, float absoluteX, float absoluteY) {
        this.mStateBuilder.applyUpdates((FlatRootShadowNode) cssNode);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void removeRootView(int rootViewTag) {
        if (this.mMemoryImprovementEnabled) {
            removeRootShadowNode(rootViewTag);
        }
        this.mStateBuilder.removeRootView(rootViewTag);
    }

    @Override // com.facebook.react.uimanager.UIImplementation
    public void setJSResponder(int possiblyVirtualReactTag, boolean blockNativeResponder) {
        ReactShadowNode node = resolveShadowNode(possiblyVirtualReactTag);
        while (node.isVirtual()) {
            node = node.getParent();
        }
        int tag = node.getReactTag();
        while ((node instanceof FlatShadowNode) && !((FlatShadowNode) node).mountsToView()) {
            node = node.getParent();
        }
        FlatUIViewOperationQueue operationsQueue = this.mStateBuilder.getOperationsQueue();
        if (node != null) {
            tag = node.getReactTag();
        }
        operationsQueue.enqueueSetJSResponder(tag, possiblyVirtualReactTag, blockNativeResponder);
    }
}
