package com.facebook.react.fabric;

import android.util.Log;
import android.view.View;
import com.facebook.infer.annotation.Assertions;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.NativeViewHierarchyManager;
import com.facebook.react.uimanager.ReactRootViewTagGenerator;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIViewOperationQueue;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.ViewManagerRegistry;
import com.facebook.react.uimanager.common.MeasureSpecProvider;
import com.facebook.react.uimanager.common.SizeMonitoringFrameLayout;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.yoga.YogaDirection;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class FabricUIManager implements UIManager, JSHandler {
    private static final boolean DEBUG = true;
    private static final String TAG = FabricUIManager.class.getSimpleName();
    private FabricBinding mBinding;
    private final EventDispatcher mEventDispatcher;
    private long mEventHandlerPointer;
    private final FabricEventEmitter mFabricEventEmitter;
    private final FabricReconciler mFabricReconciler;
    private final JavaScriptContextHolder mJSContext;
    private final NativeViewHierarchyManager mNativeViewHierarchyManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final UIViewOperationQueue mUIViewOperationQueue;
    private final ViewManagerRegistry mViewManagerRegistry;
    private final RootShadowNodeRegistry mRootShadowNodeRegistry = new RootShadowNodeRegistry();
    private volatile int mCurrentBatch = 0;

    public FabricUIManager(ReactApplicationContext reactContext, ViewManagerRegistry viewManagerRegistry, JavaScriptContextHolder jsContext, EventDispatcher eventDispatcher) {
        DisplayMetricsHolder.initDisplayMetricsIfNotInitialized(reactContext);
        this.mReactApplicationContext = reactContext;
        this.mViewManagerRegistry = viewManagerRegistry;
        this.mNativeViewHierarchyManager = new NativeViewHierarchyManager(viewManagerRegistry);
        this.mUIViewOperationQueue = new UIViewOperationQueue(reactContext, this.mNativeViewHierarchyManager, 0);
        this.mFabricReconciler = new FabricReconciler(this.mUIViewOperationQueue);
        this.mFabricEventEmitter = new FabricEventEmitter(this.mReactApplicationContext, this);
        this.mEventDispatcher = eventDispatcher;
        this.mJSContext = jsContext;
    }

    public void setBinding(FabricBinding binding) {
        this.mBinding = binding;
    }

    @DoNotStrip
    @Nullable
    public ReactShadowNode createNode(int reactTag, String viewName, int rootTag, ReadableNativeMap props, long instanceHandle) {
        Log.d(TAG, "createNode \n\ttag: " + reactTag + "\n\tviewName: " + viewName + "\n\trootTag: " + rootTag + "\n\tprops: " + props);
        try {
            ViewManager viewManager = this.mViewManagerRegistry.get(viewName);
            ReactShadowNode node = viewManager.createShadowNodeInstance(this.mReactApplicationContext);
            ReactShadowNode rootNode = getRootNode(rootTag);
            node.setRootTag(rootNode.getReactTag());
            node.setViewClassName(viewName);
            node.setInstanceHandle(instanceHandle);
            node.setReactTag(reactTag);
            node.setThemedContext(rootNode.getThemedContext());
            ReactStylesDiffMap styles = updateProps(node, props);
            if (!node.isVirtual()) {
                this.mUIViewOperationQueue.enqueueCreateView(rootNode.getThemedContext(), reactTag, viewName, styles);
                return node;
            }
            return node;
        } catch (Throwable t) {
            handleException(getRootNode(rootTag), t);
            return null;
        }
    }

    @VisibleForTesting
    ReactShadowNode getRootNode(int rootTag) {
        return this.mRootShadowNodeRegistry.getNode(rootTag);
    }

    private ReactStylesDiffMap updateProps(ReactShadowNode node, @Nullable ReadableNativeMap props) {
        if (props == null) {
            return null;
        }
        ReactStylesDiffMap styles = new ReactStylesDiffMap(props);
        node.updateProperties(styles);
        return styles;
    }

    @DoNotStrip
    @Nullable
    public ReactShadowNode cloneNode(ReactShadowNode node, long instanceHandle) {
        Log.d(TAG, "cloneNode \n\tnode: " + node);
        try {
            ReactShadowNode clone = node.mutableCopy(instanceHandle);
            assertReactShadowNodeCopy(node, clone);
            return clone;
        } catch (Throwable t) {
            handleException(node, t);
            return null;
        }
    }

    @DoNotStrip
    @Nullable
    public ReactShadowNode cloneNodeWithNewChildren(ReactShadowNode node, long instanceHandle) {
        Log.d(TAG, "cloneNodeWithNewChildren \n\tnode: " + node);
        try {
            ReactShadowNode clone = node.mutableCopyWithNewChildren(instanceHandle);
            assertReactShadowNodeCopy(node, clone);
            return clone;
        } catch (Throwable t) {
            handleException(node, t);
            return null;
        }
    }

    @DoNotStrip
    @Nullable
    public ReactShadowNode cloneNodeWithNewProps(ReactShadowNode node, @Nullable ReadableNativeMap newProps, long instanceHandle) {
        ReactStylesDiffMap reactStylesDiffMap;
        Log.d(TAG, "cloneNodeWithNewProps \n\tnode: " + node + "\n\tprops: " + newProps);
        if (newProps == null) {
            reactStylesDiffMap = null;
        } else {
            try {
                reactStylesDiffMap = new ReactStylesDiffMap(newProps);
            } catch (Throwable t) {
                handleException(node, t);
                return null;
            }
        }
        ReactShadowNode clone = node.mutableCopyWithNewProps(instanceHandle, reactStylesDiffMap);
        assertReactShadowNodeCopy(node, clone);
        return clone;
    }

    @DoNotStrip
    @Nullable
    public ReactShadowNode cloneNodeWithNewChildrenAndProps(ReactShadowNode node, ReadableNativeMap newProps, long instanceHandle) {
        ReactStylesDiffMap reactStylesDiffMap;
        Log.d(TAG, "cloneNodeWithNewChildrenAndProps \n\tnode: " + node + "\n\tnewProps: " + newProps);
        if (newProps == null) {
            reactStylesDiffMap = null;
        } else {
            try {
                reactStylesDiffMap = new ReactStylesDiffMap(newProps);
            } catch (Throwable t) {
                handleException(node, t);
                return null;
            }
        }
        ReactShadowNode clone = node.mutableCopyWithNewChildrenAndProps(instanceHandle, reactStylesDiffMap);
        assertReactShadowNodeCopy(node, clone);
        return clone;
    }

    private void assertReactShadowNodeCopy(ReactShadowNode source, ReactShadowNode target) {
        Assertions.assertCondition(source.getClass().equals(target.getClass()), "Found " + target.getClass() + " class when expecting: " + source.getClass() + ". Check that " + source.getClass() + " implements the copy() method correctly.");
    }

    @DoNotStrip
    @Nullable
    public void appendChild(ReactShadowNode parent, ReactShadowNode child) {
        Log.d(TAG, "appendChild \n\tparent: " + parent + "\n\tchild: " + child);
        try {
            if (child.getParent() != null) {
                child = child.mutableCopy(child.getInstanceHandle());
            }
            parent.addChildAt(child, parent.getChildCount());
        } catch (Throwable t) {
            handleException(parent, t);
        }
    }

    @DoNotStrip
    public List<ReactShadowNode> createChildSet(int rootTag) {
        Log.d(TAG, "createChildSet rootTag: " + rootTag);
        return new ArrayList(1);
    }

    @DoNotStrip
    public void appendChildToSet(List<ReactShadowNode> childList, ReactShadowNode child) {
        childList.add(child);
    }

    @DoNotStrip
    public synchronized void completeRoot(int rootTag, @Nullable List<ReactShadowNode> childList) {
        if (childList == null) {
            try {
                childList = new LinkedList();
            } catch (Exception e) {
                handleException(getRootNode(rootTag), e);
            }
        }
        Log.d(TAG, "completeRoot rootTag: " + rootTag + ", childList: " + childList);
        ReactShadowNode currentRootShadowNode = getRootNode(rootTag);
        Assertions.assertNotNull(currentRootShadowNode, "Root view with tag " + rootTag + " must be added before completeRoot is called");
        ReactShadowNode currentRootShadowNode2 = calculateDiffingAndCreateNewRootNode(currentRootShadowNode, childList);
        Log.d(TAG, "ReactShadowNodeHierarchy after diffing: " + currentRootShadowNode2.getHierarchyInfo());
        applyUpdatesRecursive(currentRootShadowNode2, 0.0f, 0.0f);
        UIViewOperationQueue uIViewOperationQueue = this.mUIViewOperationQueue;
        int i = this.mCurrentBatch;
        this.mCurrentBatch = i + 1;
        uIViewOperationQueue.dispatchViewUpdates(i, System.currentTimeMillis(), System.currentTimeMillis());
        this.mRootShadowNodeRegistry.replaceNode(currentRootShadowNode2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void dispatchCommand(int reactTag, int commandId, @Nullable ReadableArray commandArgs) {
        this.mUIViewOperationQueue.enqueueDispatchCommand(reactTag, commandId, commandArgs);
    }

    private void notifyOnBeforeLayoutRecursive(ReactShadowNode node) {
        if (node.hasUpdates()) {
            for (int i = 0; i < node.getChildCount(); i++) {
                notifyOnBeforeLayoutRecursive(node.getChildAt(i));
            }
            node.onBeforeLayout();
        }
    }

    private ReactShadowNode calculateDiffingAndCreateNewRootNode(ReactShadowNode currentRootShadowNode, List<ReactShadowNode> newChildList) {
        ReactShadowNode newRootShadowNode = currentRootShadowNode.mutableCopyWithNewChildren(currentRootShadowNode.getInstanceHandle());
        for (ReactShadowNode child : newChildList) {
            appendChild(newRootShadowNode, child);
        }
        Log.d(TAG, "ReactShadowNodeHierarchy before calculateLayout: " + newRootShadowNode.getHierarchyInfo());
        notifyOnBeforeLayoutRecursive(newRootShadowNode);
        newRootShadowNode.calculateLayout();
        Log.d(TAG, "ReactShadowNodeHierarchy after calculateLayout: " + newRootShadowNode.getHierarchyInfo());
        this.mFabricReconciler.manageChildren(currentRootShadowNode, newRootShadowNode);
        return newRootShadowNode;
    }

    private void applyUpdatesRecursive(ReactShadowNode node, float absoluteX, float absoluteY) {
        if (node.hasUpdates()) {
            if (!node.isVirtualAnchor()) {
                for (int i = 0; i < node.getChildCount(); i++) {
                    applyUpdatesRecursive(node.getChildAt(i), node.getLayoutX() + absoluteX, node.getLayoutY() + absoluteY);
                }
            }
            int tag = node.getReactTag();
            if (this.mRootShadowNodeRegistry.getNode(tag) == null) {
                boolean frameDidChange = node.dispatchUpdates(absoluteX, absoluteY, this.mUIViewOperationQueue, null);
                if (frameDidChange && node.shouldNotifyOnLayout()) {
                    this.mUIViewOperationQueue.enqueueOnLayoutEvent(tag, node.getScreenX(), node.getScreenY(), node.getScreenWidth(), node.getScreenHeight());
                }
            }
            node.setOriginalReactShadowNode(null);
            node.markUpdateSeen();
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    @DoNotStrip
    public <T extends SizeMonitoringFrameLayout & MeasureSpecProvider> int addRootView(T rootView) {
        final int rootTag = ReactRootViewTagGenerator.getNextRootViewTag();
        ThemedReactContext themedRootContext = new ThemedReactContext(this.mReactApplicationContext, rootView.getContext());
        ReactShadowNode rootShadowNode = createRootShadowNode(rootTag, themedRootContext);
        int widthMeasureSpec = rootView.getWidthMeasureSpec();
        int heightMeasureSpec = rootView.getHeightMeasureSpec();
        updateRootView(rootShadowNode, widthMeasureSpec, heightMeasureSpec);
        rootView.setOnSizeChangedListener(new SizeMonitoringFrameLayout.OnSizeChangedListener() { // from class: com.facebook.react.fabric.FabricUIManager.1
            @Override // com.facebook.react.uimanager.common.SizeMonitoringFrameLayout.OnSizeChangedListener
            public void onSizeChanged(int width, int height, int oldW, int oldH) {
                FabricUIManager.this.updateRootSize(rootTag, width, height);
            }
        });
        this.mRootShadowNodeRegistry.registerNode(rootShadowNode);
        this.mUIViewOperationQueue.addRootView(rootTag, rootView, themedRootContext);
        return rootTag;
    }

    @Override // com.facebook.react.bridge.UIManager
    @DoNotStrip
    public void updateRootLayoutSpecs(int rootViewTag, int widthMeasureSpec, int heightMeasureSpec) {
        ReactShadowNode rootNode = this.mRootShadowNodeRegistry.getNode(rootViewTag);
        if (rootNode == null) {
            Log.w(ReactConstants.TAG, "Tried to update non-existent root tag: " + rootViewTag);
        } else {
            updateRootView(rootNode, widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void updateRootSize(int rootTag, int newWidth, int newHeight) {
        ReactShadowNode rootNode = this.mRootShadowNodeRegistry.getNode(rootTag);
        if (rootNode == null) {
            Log.w(ReactConstants.TAG, "Tried to update size of non-existent tag: " + rootTag);
        } else {
            int newWidthSpec = View.MeasureSpec.makeMeasureSpec(newWidth, 1073741824);
            int newHeightSpec = View.MeasureSpec.makeMeasureSpec(newHeight, 1073741824);
            updateRootView(rootNode, newWidthSpec, newHeightSpec);
            completeRoot(rootTag, rootNode.getChildrenList());
        }
    }

    public void removeRootView(int rootTag) {
        this.mRootShadowNodeRegistry.removeNode(Integer.valueOf(rootTag));
    }

    private ReactShadowNode createRootShadowNode(int rootTag, ThemedReactContext themedReactContext) {
        ReactShadowNode rootNode = new ReactShadowNodeImpl();
        I18nUtil sharedI18nUtilInstance = I18nUtil.getInstance();
        if (sharedI18nUtilInstance.isRTL(themedReactContext)) {
            rootNode.setLayoutDirection(YogaDirection.RTL);
        }
        rootNode.setViewClassName("Root");
        rootNode.setReactTag(rootTag);
        rootNode.setThemedContext(themedReactContext);
        return rootNode;
    }

    private void updateRootView(ReactShadowNode node, int widthMeasureSpec, int heightMeasureSpec) {
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int widthSize = View.MeasureSpec.getSize(widthMeasureSpec);
        switch (widthMode) {
            case Integer.MIN_VALUE:
                node.setStyleMaxWidth(widthSize);
                break;
            case 0:
                node.setStyleWidthAuto();
                break;
            case 1073741824:
                node.setStyleWidth(widthSize);
                break;
        }
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
        switch (heightMode) {
            case Integer.MIN_VALUE:
                node.setStyleMaxHeight(heightSize);
                break;
            case 0:
                node.setStyleHeightAuto();
                break;
            case 1073741824:
                node.setStyleHeight(heightSize);
                break;
        }
    }

    private void handleException(ReactShadowNode node, Throwable t) {
        try {
            ThemedReactContext context = node.getThemedContext();
            context.handleException(new RuntimeException(t));
        } catch (Exception ex) {
            Log.e(TAG, "Exception while executing a Fabric method", t);
            throw new RuntimeException(ex.getMessage(), t);
        }
    }

    @DoNotStrip
    @Nullable
    public long createEventTarget(int reactTag) {
        long instanceHandle = this.mNativeViewHierarchyManager.getInstanceHandle(reactTag);
        long context = this.mJSContext.get();
        long eventTarget = this.mBinding.createEventTarget(context, instanceHandle);
        Log.d(TAG, "Created EventTarget: " + eventTarget + " for tag: " + reactTag + " with instanceHandle: " + instanceHandle);
        return eventTarget;
    }

    @DoNotStrip
    public void registerEventHandler(long eventHandlerPointer) {
        this.mEventHandlerPointer = eventHandlerPointer;
    }

    @DoNotStrip
    public void releaseEventTarget(long eventTargetPointer) {
        this.mBinding.releaseEventTarget(this.mJSContext.get(), eventTargetPointer);
    }

    @DoNotStrip
    public void releaseEventHandler(long eventHandlerPointer) {
        this.mBinding.releaseEventHandler(this.mJSContext.get(), eventHandlerPointer);
    }

    @Override // com.facebook.react.fabric.JSHandler
    @DoNotStrip
    public void invoke(long eventTarget, String name, WritableMap params) {
        Log.d(TAG, "Dispatching event for target: " + eventTarget);
        this.mBinding.dispatchEventToTarget(this.mJSContext.get(), this.mEventHandlerPointer, eventTarget, name, (WritableNativeMap) params);
    }

    @Override // com.facebook.react.bridge.JSIModule
    public void initialize() {
        new FabricEventEmitter(this.mReactApplicationContext, this);
        this.mEventDispatcher.registerEventEmitter(2, this.mFabricEventEmitter);
    }

    @Override // com.facebook.react.bridge.JSIModule
    public void onCatalystInstanceDestroy() {
        this.mBinding.releaseEventHandler(this.mJSContext.get(), this.mEventHandlerPointer);
        this.mEventDispatcher.unregisterEventEmitter(2);
        this.mFabricEventEmitter.close();
    }
}
