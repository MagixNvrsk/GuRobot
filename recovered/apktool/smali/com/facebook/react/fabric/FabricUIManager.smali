.class public Lcom/facebook/react/fabric/FabricUIManager;
.super Ljava/lang/Object;
.source "FabricUIManager.java"

# interfaces
.implements Lcom/facebook/react/bridge/UIManager;
.implements Lcom/facebook/react/fabric/JSHandler;


# annotations
.annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
.end annotation


# static fields
.field private static final DEBUG:Z = true

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private mBinding:Lcom/facebook/react/fabric/FabricBinding;

.field private volatile mCurrentBatch:I

.field private final mEventDispatcher:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field private mEventHandlerPointer:J

.field private final mFabricEventEmitter:Lcom/facebook/react/fabric/events/FabricEventEmitter;

.field private final mFabricReconciler:Lcom/facebook/react/fabric/FabricReconciler;

.field private final mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

.field private final mNativeViewHierarchyManager:Lcom/facebook/react/uimanager/NativeViewHierarchyManager;

.field private final mReactApplicationContext:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private final mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

.field private final mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

.field private final mViewManagerRegistry:Lcom/facebook/react/uimanager/ViewManagerRegistry;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 58
    const-class v0, Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/uimanager/ViewManagerRegistry;Lcom/facebook/react/bridge/JavaScriptContextHolder;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 3
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactApplicationContext;
    .param p2, "viewManagerRegistry"    # Lcom/facebook/react/uimanager/ViewManagerRegistry;
    .param p3, "jsContext"    # Lcom/facebook/react/bridge/JavaScriptContextHolder;
    .param p4, "eventDispatcher"    # Lcom/facebook/react/uimanager/events/EventDispatcher;

    .prologue
    const/4 v2, 0x0

    .line 78
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 61
    new-instance v0, Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-direct {v0}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    .line 67
    iput v2, p0, Lcom/facebook/react/fabric/FabricUIManager;->mCurrentBatch:I

    .line 79
    invoke-static {p1}, Lcom/facebook/react/uimanager/DisplayMetricsHolder;->initDisplayMetricsIfNotInitialized(Landroid/content/Context;)V

    .line 80
    iput-object p1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mReactApplicationContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 81
    iput-object p2, p0, Lcom/facebook/react/fabric/FabricUIManager;->mViewManagerRegistry:Lcom/facebook/react/uimanager/ViewManagerRegistry;

    .line 82
    new-instance v0, Lcom/facebook/react/uimanager/NativeViewHierarchyManager;

    invoke-direct {v0, p2}, Lcom/facebook/react/uimanager/NativeViewHierarchyManager;-><init>(Lcom/facebook/react/uimanager/ViewManagerRegistry;)V

    iput-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mNativeViewHierarchyManager:Lcom/facebook/react/uimanager/NativeViewHierarchyManager;

    .line 83
    new-instance v0, Lcom/facebook/react/uimanager/UIViewOperationQueue;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mNativeViewHierarchyManager:Lcom/facebook/react/uimanager/NativeViewHierarchyManager;

    invoke-direct {v0, p1, v1, v2}, Lcom/facebook/react/uimanager/UIViewOperationQueue;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/uimanager/NativeViewHierarchyManager;I)V

    iput-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 86
    new-instance v0, Lcom/facebook/react/fabric/FabricReconciler;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    invoke-direct {v0, v1}, Lcom/facebook/react/fabric/FabricReconciler;-><init>(Lcom/facebook/react/uimanager/UIViewOperationQueue;)V

    iput-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mFabricReconciler:Lcom/facebook/react/fabric/FabricReconciler;

    .line 87
    new-instance v0, Lcom/facebook/react/fabric/events/FabricEventEmitter;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mReactApplicationContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v0, v1, p0}, Lcom/facebook/react/fabric/events/FabricEventEmitter;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/fabric/FabricUIManager;)V

    iput-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mFabricEventEmitter:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    .line 89
    iput-object p4, p0, Lcom/facebook/react/fabric/FabricUIManager;->mEventDispatcher:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 90
    iput-object p3, p0, Lcom/facebook/react/fabric/FabricUIManager;->mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

    .line 91
    return-void
.end method

.method static synthetic access$000(Lcom/facebook/react/fabric/FabricUIManager;III)V
    .locals 0
    .param p0, "x0"    # Lcom/facebook/react/fabric/FabricUIManager;
    .param p1, "x1"    # I
    .param p2, "x2"    # I
    .param p3, "x3"    # I

    .prologue
    .line 56
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/fabric/FabricUIManager;->updateRootSize(III)V

    return-void
.end method

.method private applyUpdatesRecursive(Lcom/facebook/react/uimanager/ReactShadowNode;FF)V
    .locals 9
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "absoluteX"    # F
    .param p3, "absoluteY"    # F

    .prologue
    const/4 v8, 0x0

    .line 361
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->hasUpdates()Z

    move-result v0

    if-nez v0, :cond_0

    .line 394
    :goto_0
    return-void

    .line 365
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->isVirtualAnchor()Z

    move-result v0

    if-nez v0, :cond_1

    .line 366
    const/4 v7, 0x0

    .local v7, "i":I
    :goto_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildCount()I

    move-result v0

    if-ge v7, v0, :cond_1

    .line 368
    invoke-interface {p1, v7}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildAt(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 369
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getLayoutX()F

    move-result v2

    add-float/2addr v2, p2

    .line 370
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getLayoutY()F

    move-result v3

    add-float/2addr v3, p3

    .line 367
    invoke-direct {p0, v0, v2, v3}, Lcom/facebook/react/fabric/FabricUIManager;->applyUpdatesRecursive(Lcom/facebook/react/uimanager/ReactShadowNode;FF)V

    .line 366
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 374
    .end local v7    # "i":I
    :cond_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v1

    .line 375
    .local v1, "tag":I
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-virtual {v0, v1}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->getNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    if-nez v0, :cond_2

    .line 376
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 377
    invoke-interface {p1, p2, p3, v0, v8}, Lcom/facebook/react/uimanager/ReactShadowNode;->dispatchUpdates(FFLcom/facebook/react/uimanager/UIViewOperationQueue;Lcom/facebook/react/uimanager/NativeViewHierarchyOptimizer;)Z

    move-result v6

    .line 381
    .local v6, "frameDidChange":Z
    if-eqz v6, :cond_2

    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->shouldNotifyOnLayout()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 382
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 383
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getScreenX()I

    move-result v2

    .line 384
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getScreenY()I

    move-result v3

    .line 385
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getScreenWidth()I

    move-result v4

    .line 386
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getScreenHeight()I

    move-result v5

    .line 382
    invoke-virtual/range {v0 .. v5}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->enqueueOnLayoutEvent(IIIII)V

    .line 392
    .end local v6    # "frameDidChange":Z
    :cond_2
    invoke-interface {p1, v8}, Lcom/facebook/react/uimanager/ReactShadowNode;->setOriginalReactShadowNode(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 393
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->markUpdateSeen()V

    goto :goto_0
.end method

.method private assertReactShadowNodeCopy(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V
    .locals 3
    .param p1, "source"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "target"    # Lcom/facebook/react/uimanager/ReactShadowNode;

    .prologue
    .line 236
    .line 237
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Found "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 239
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " class when expecting: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 241
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ". Check that "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 243
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " implements the copy() method correctly."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 236
    invoke-static {v0, v1}, Lcom/facebook/infer/annotation/Assertions;->assertCondition(ZLjava/lang/String;)V

    .line 245
    return-void
.end method

.method private calculateDiffingAndCreateNewRootNode(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/util/List;)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 5
    .param p1, "currentRootShadowNode"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ">;)",
            "Lcom/facebook/react/uimanager/ReactShadowNode;"
        }
    .end annotation

    .prologue
    .line 336
    .local p2, "newChildList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getInstanceHandle()J

    move-result-wide v2

    invoke-interface {p1, v2, v3}, Lcom/facebook/react/uimanager/ReactShadowNode;->mutableCopyWithNewChildren(J)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v1

    .line 337
    .local v1, "newRootShadowNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/ReactShadowNode;

    .line 338
    .local v0, "child":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-virtual {p0, v1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->appendChild(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V

    goto :goto_0

    .line 342
    .end local v0    # "child":Lcom/facebook/react/uimanager/ReactShadowNode;
    :cond_0
    sget-object v2, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ReactShadowNodeHierarchy before calculateLayout: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 344
    invoke-interface {v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getHierarchyInfo()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 342
    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 347
    invoke-direct {p0, v1}, Lcom/facebook/react/fabric/FabricUIManager;->notifyOnBeforeLayoutRecursive(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 348
    invoke-interface {v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->calculateLayout()V

    .line 351
    sget-object v2, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ReactShadowNodeHierarchy after calculateLayout: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 353
    invoke-interface {v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getHierarchyInfo()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 351
    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 356
    iget-object v2, p0, Lcom/facebook/react/fabric/FabricUIManager;->mFabricReconciler:Lcom/facebook/react/fabric/FabricReconciler;

    invoke-virtual {v2, p1, v1}, Lcom/facebook/react/fabric/FabricReconciler;->manageChildren(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 357
    return-object v1
.end method

.method private createRootShadowNode(ILcom/facebook/react/uimanager/ThemedReactContext;)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 3
    .param p1, "rootTag"    # I
    .param p2, "themedReactContext"    # Lcom/facebook/react/uimanager/ThemedReactContext;

    .prologue
    .line 459
    new-instance v0, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;

    invoke-direct {v0}, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;-><init>()V

    .line 460
    .local v0, "rootNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->getInstance()Lcom/facebook/react/modules/i18nmanager/I18nUtil;

    move-result-object v1

    .line 461
    .local v1, "sharedI18nUtilInstance":Lcom/facebook/react/modules/i18nmanager/I18nUtil;
    invoke-virtual {v1, p2}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->isRTL(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 462
    sget-object v2, Lcom/facebook/yoga/YogaDirection;->RTL:Lcom/facebook/yoga/YogaDirection;

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/ReactShadowNode;->setLayoutDirection(Lcom/facebook/yoga/YogaDirection;)V

    .line 464
    :cond_0
    const-string v2, "Root"

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/ReactShadowNode;->setViewClassName(Ljava/lang/String;)V

    .line 465
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->setReactTag(I)V

    .line 466
    invoke-interface {v0, p2}, Lcom/facebook/react/uimanager/ReactShadowNode;->setThemedContext(Lcom/facebook/react/uimanager/ThemedReactContext;)V

    .line 467
    return-object v0
.end method

.method private handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V
    .locals 4
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "t"    # Ljava/lang/Throwable;

    .prologue
    .line 507
    :try_start_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getThemedContext()Lcom/facebook/react/uimanager/ThemedReactContext;

    move-result-object v0

    .line 510
    .local v0, "context":Lcom/facebook/react/uimanager/ThemedReactContext;
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-direct {v2, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v2}, Lcom/facebook/react/uimanager/ThemedReactContext;->handleException(Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 515
    return-void

    .line 511
    .end local v0    # "context":Lcom/facebook/react/uimanager/ThemedReactContext;
    :catch_0
    move-exception v1

    .line 512
    .local v1, "ex":Ljava/lang/Exception;
    sget-object v2, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    const-string v3, "Exception while executing a Fabric method"

    invoke-static {v2, v3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 513
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-virtual {v1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method private notifyOnBeforeLayoutRecursive(Lcom/facebook/react/uimanager/ReactShadowNode;)V
    .locals 2
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;

    .prologue
    .line 325
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->hasUpdates()Z

    move-result v1

    if-nez v1, :cond_0

    .line 332
    :goto_0
    return-void

    .line 328
    :cond_0
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 329
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildAt(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/facebook/react/fabric/FabricUIManager;->notifyOnBeforeLayoutRecursive(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 328
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 331
    :cond_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->onBeforeLayout()V

    goto :goto_0
.end method

.method private updateProps(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/bridge/ReadableNativeMap;)Lcom/facebook/react/uimanager/ReactStylesDiffMap;
    .locals 1
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "props"    # Lcom/facebook/react/bridge/ReadableNativeMap;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 137
    const/4 v0, 0x0

    .line 138
    .local v0, "styles":Lcom/facebook/react/uimanager/ReactStylesDiffMap;
    if-eqz p2, :cond_0

    .line 139
    new-instance v0, Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    .end local v0    # "styles":Lcom/facebook/react/uimanager/ReactStylesDiffMap;
    invoke-direct {v0, p2}, Lcom/facebook/react/uimanager/ReactStylesDiffMap;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    .line 140
    .restart local v0    # "styles":Lcom/facebook/react/uimanager/ReactStylesDiffMap;
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/ReactShadowNode;->updateProperties(Lcom/facebook/react/uimanager/ReactStylesDiffMap;)V

    .line 142
    :cond_0
    return-object v0
.end method

.method private declared-synchronized updateRootSize(III)V
    .locals 6
    .param p1, "rootTag"    # I
    .param p2, "newWidth"    # I
    .param p3, "newHeight"    # I

    .prologue
    .line 440
    monitor-enter p0

    :try_start_0
    iget-object v3, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-virtual {v3, p1}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->getNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v2

    .line 441
    .local v2, "rootNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    if-nez v2, :cond_0

    .line 442
    const-string v3, "ReactNative"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Tried to update size of non-existent tag: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 452
    :goto_0
    monitor-exit p0

    return-void

    .line 447
    :cond_0
    const/high16 v3, 0x40000000    # 2.0f

    :try_start_1
    invoke-static {p2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    .line 448
    .local v1, "newWidthSpec":I
    const/high16 v3, 0x40000000    # 2.0f

    invoke-static {p3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    .line 449
    .local v0, "newHeightSpec":I
    invoke-direct {p0, v2, v1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->updateRootView(Lcom/facebook/react/uimanager/ReactShadowNode;II)V

    .line 451
    invoke-interface {v2}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v3

    invoke-virtual {p0, p1, v3}, Lcom/facebook/react/fabric/FabricUIManager;->completeRoot(ILjava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    .line 440
    .end local v0    # "newHeightSpec":I
    .end local v1    # "newWidthSpec":I
    .end local v2    # "rootNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    :catchall_0
    move-exception v3

    monitor-exit p0

    throw v3
.end method

.method private updateRootView(Lcom/facebook/react/uimanager/ReactShadowNode;II)V
    .locals 5
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "widthMeasureSpec"    # I
    .param p3, "heightMeasureSpec"    # I

    .prologue
    .line 476
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v2

    .line 477
    .local v2, "widthMode":I
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v3

    .line 478
    .local v3, "widthSize":I
    sparse-switch v2, :sswitch_data_0

    .line 490
    :goto_0
    invoke-static {p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    .line 491
    .local v0, "heightMode":I
    invoke-static {p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    .line 492
    .local v1, "heightSize":I
    sparse-switch v0, :sswitch_data_1

    .line 503
    :goto_1
    return-void

    .line 480
    .end local v0    # "heightMode":I
    .end local v1    # "heightSize":I
    :sswitch_0
    int-to-float v4, v3

    invoke-interface {p1, v4}, Lcom/facebook/react/uimanager/ReactShadowNode;->setStyleWidth(F)V

    goto :goto_0

    .line 483
    :sswitch_1
    int-to-float v4, v3

    invoke-interface {p1, v4}, Lcom/facebook/react/uimanager/ReactShadowNode;->setStyleMaxWidth(F)V

    goto :goto_0

    .line 486
    :sswitch_2
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->setStyleWidthAuto()V

    goto :goto_0

    .line 494
    .restart local v0    # "heightMode":I
    .restart local v1    # "heightSize":I
    :sswitch_3
    int-to-float v4, v1

    invoke-interface {p1, v4}, Lcom/facebook/react/uimanager/ReactShadowNode;->setStyleHeight(F)V

    goto :goto_1

    .line 497
    :sswitch_4
    int-to-float v4, v1

    invoke-interface {p1, v4}, Lcom/facebook/react/uimanager/ReactShadowNode;->setStyleMaxHeight(F)V

    goto :goto_1

    .line 500
    :sswitch_5
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->setStyleHeightAuto()V

    goto :goto_1

    .line 478
    nop

    :sswitch_data_0
    .sparse-switch
        -0x80000000 -> :sswitch_1
        0x0 -> :sswitch_2
        0x40000000 -> :sswitch_0
    .end sparse-switch

    .line 492
    :sswitch_data_1
    .sparse-switch
        -0x80000000 -> :sswitch_4
        0x0 -> :sswitch_5
        0x40000000 -> :sswitch_3
    .end sparse-switch
.end method


# virtual methods
.method public addRootView(Lcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout;)I
    .locals 7
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout;",
            ":",
            "Lcom/facebook/react/uimanager/common/MeasureSpecProvider;",
            ">(TT;)I"
        }
    .end annotation

    .prologue
    .line 400
    .local p1, "rootView":Lcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout;, "TT;"
    invoke-static {}, Lcom/facebook/react/uimanager/ReactRootViewTagGenerator;->getNextRootViewTag()I

    move-result v2

    .line 401
    .local v2, "rootTag":I
    new-instance v3, Lcom/facebook/react/uimanager/ThemedReactContext;

    iget-object v5, p0, Lcom/facebook/react/fabric/FabricUIManager;->mReactApplicationContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 402
    invoke-virtual {p1}, Lcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v3, v5, v6}, Lcom/facebook/react/uimanager/ThemedReactContext;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Landroid/content/Context;)V

    .line 404
    .local v3, "themedRootContext":Lcom/facebook/react/uimanager/ThemedReactContext;
    invoke-direct {p0, v2, v3}, Lcom/facebook/react/fabric/FabricUIManager;->createRootShadowNode(ILcom/facebook/react/uimanager/ThemedReactContext;)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v1

    .local v1, "rootShadowNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    move-object v5, p1

    .line 406
    check-cast v5, Lcom/facebook/react/uimanager/common/MeasureSpecProvider;

    invoke-interface {v5}, Lcom/facebook/react/uimanager/common/MeasureSpecProvider;->getWidthMeasureSpec()I

    move-result v4

    .local v4, "widthMeasureSpec":I
    move-object v5, p1

    .line 407
    check-cast v5, Lcom/facebook/react/uimanager/common/MeasureSpecProvider;

    invoke-interface {v5}, Lcom/facebook/react/uimanager/common/MeasureSpecProvider;->getHeightMeasureSpec()I

    move-result v0

    .line 408
    .local v0, "heightMeasureSpec":I
    invoke-direct {p0, v1, v4, v0}, Lcom/facebook/react/fabric/FabricUIManager;->updateRootView(Lcom/facebook/react/uimanager/ReactShadowNode;II)V

    .line 410
    new-instance v5, Lcom/facebook/react/fabric/FabricUIManager$1;

    invoke-direct {v5, p0, v2}, Lcom/facebook/react/fabric/FabricUIManager$1;-><init>(Lcom/facebook/react/fabric/FabricUIManager;I)V

    invoke-virtual {p1, v5}, Lcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout;->setOnSizeChangedListener(Lcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout$OnSizeChangedListener;)V

    .line 418
    iget-object v5, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-virtual {v5, v1}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->registerNode(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 419
    iget-object v5, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    invoke-virtual {v5, v2, p1, v3}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->addRootView(ILcom/facebook/react/uimanager/common/SizeMonitoringFrameLayout;Lcom/facebook/react/uimanager/ThemedReactContext;)V

    .line 420
    return v2
.end method

.method public appendChild(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V
    .locals 4
    .param p1, "parent"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "child"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 255
    sget-object v1, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "appendChild \n\tparent: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n\tchild: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 261
    :try_start_0
    invoke-interface {p2}, Lcom/facebook/react/uimanager/ReactShadowNode;->getParent()Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 262
    invoke-interface {p2}, Lcom/facebook/react/uimanager/ReactShadowNode;->getInstanceHandle()J

    move-result-wide v2

    invoke-interface {p2, v2, v3}, Lcom/facebook/react/uimanager/ReactShadowNode;->mutableCopy(J)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object p2

    .line 264
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildCount()I

    move-result v1

    invoke-interface {p1, p2, v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->addChildAt(Lcom/facebook/react/uimanager/ReactShadowNode;I)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    .line 268
    :goto_0
    return-void

    .line 265
    :catch_0
    move-exception v0

    .line 266
    .local v0, "t":Ljava/lang/Throwable;
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V

    goto :goto_0
.end method

.method public appendChildToSet(Ljava/util/List;Lcom/facebook/react/uimanager/ReactShadowNode;)V
    .locals 0
    .param p2, "child"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ">;",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ")V"
        }
    .end annotation

    .prologue
    .line 287
    .local p1, "childList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 288
    return-void
.end method

.method public cloneNode(Lcom/facebook/react/uimanager/ReactShadowNode;J)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 6
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "instanceHandle"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 154
    sget-object v2, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "cloneNode \n\tnode: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    :try_start_0
    invoke-interface {p1, p2, p3}, Lcom/facebook/react/uimanager/ReactShadowNode;->mutableCopy(J)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 158
    .local v0, "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->assertReactShadowNodeCopy(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    .end local v0    # "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    :goto_0
    return-object v0

    .line 160
    :catch_0
    move-exception v1

    .line 161
    .local v1, "t":Ljava/lang/Throwable;
    invoke-direct {p0, p1, v1}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V

    .line 162
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public cloneNodeWithNewChildren(Lcom/facebook/react/uimanager/ReactShadowNode;J)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 6
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "instanceHandle"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 175
    sget-object v2, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "cloneNodeWithNewChildren \n\tnode: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 178
    :try_start_0
    invoke-interface {p1, p2, p3}, Lcom/facebook/react/uimanager/ReactShadowNode;->mutableCopyWithNewChildren(J)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 179
    .local v0, "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->assertReactShadowNodeCopy(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    .line 183
    .end local v0    # "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    :goto_0
    return-object v0

    .line 181
    :catch_0
    move-exception v1

    .line 182
    .local v1, "t":Ljava/lang/Throwable;
    invoke-direct {p0, p1, v1}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V

    .line 183
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public cloneNodeWithNewChildrenAndProps(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/bridge/ReadableNativeMap;J)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 7
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "newProps"    # Lcom/facebook/react/bridge/ReadableNativeMap;
    .param p3, "instanceHandle"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    const/4 v2, 0x0

    .line 221
    sget-object v3, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "cloneNodeWithNewChildrenAndProps \n\tnode: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n\tnewProps: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 224
    if-nez p2, :cond_0

    move-object v3, v2

    .line 225
    :goto_0
    :try_start_0
    invoke-interface {p1, p3, p4, v3}, Lcom/facebook/react/uimanager/ReactShadowNode;->mutableCopyWithNewChildrenAndProps(JLcom/facebook/react/uimanager/ReactStylesDiffMap;)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 227
    .local v0, "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->assertReactShadowNodeCopy(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 231
    .end local v0    # "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    :goto_1
    return-object v0

    .line 224
    :cond_0
    new-instance v3, Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    invoke-direct {v3, p2}, Lcom/facebook/react/uimanager/ReactStylesDiffMap;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 229
    :catch_0
    move-exception v1

    .line 230
    .local v1, "t":Ljava/lang/Throwable;
    invoke-direct {p0, p1, v1}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V

    move-object v0, v2

    .line 231
    goto :goto_1
.end method

.method public cloneNodeWithNewProps(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/bridge/ReadableNativeMap;J)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 7
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "newProps"    # Lcom/facebook/react/bridge/ReadableNativeMap;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p3, "instanceHandle"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    const/4 v2, 0x0

    .line 197
    sget-object v3, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "cloneNodeWithNewProps \n\tnode: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n\tprops: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 200
    if-nez p2, :cond_0

    move-object v3, v2

    :goto_0
    :try_start_0
    invoke-interface {p1, p3, p4, v3}, Lcom/facebook/react/uimanager/ReactShadowNode;->mutableCopyWithNewProps(JLcom/facebook/react/uimanager/ReactStylesDiffMap;)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 202
    .local v0, "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/fabric/FabricUIManager;->assertReactShadowNodeCopy(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 206
    .end local v0    # "clone":Lcom/facebook/react/uimanager/ReactShadowNode;
    :goto_1
    return-object v0

    .line 200
    :cond_0
    new-instance v3, Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    invoke-direct {v3, p2}, Lcom/facebook/react/uimanager/ReactStylesDiffMap;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 204
    :catch_0
    move-exception v1

    .line 205
    .local v1, "t":Ljava/lang/Throwable;
    invoke-direct {p0, p1, v1}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V

    move-object v0, v2

    .line 206
    goto :goto_1
.end method

.method public declared-synchronized completeRoot(ILjava/util/List;)V
    .locals 8
    .param p1, "rootTag"    # I
    .param p2    # Ljava/util/List;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 293
    .local p2, "childList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    monitor-enter p0

    if-nez p2, :cond_0

    :try_start_0
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    move-object p2, v0

    .line 295
    :cond_0
    sget-object v0, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "completeRoot rootTag: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", childList: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 297
    invoke-virtual {p0, p1}, Lcom/facebook/react/fabric/FabricUIManager;->getRootNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v6

    .line 298
    .local v6, "currentRootShadowNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Root view with tag "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " must be added before completeRoot is called"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v0}, Lcom/facebook/infer/annotation/Assertions;->assertNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 302
    invoke-direct {p0, v6, p2}, Lcom/facebook/react/fabric/FabricUIManager;->calculateDiffingAndCreateNewRootNode(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/util/List;)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v6

    .line 305
    sget-object v0, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ReactShadowNodeHierarchy after diffing: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 307
    invoke-interface {v6}, Lcom/facebook/react/uimanager/ReactShadowNode;->getHierarchyInfo()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 305
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 310
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, v6, v0, v1}, Lcom/facebook/react/fabric/FabricUIManager;->applyUpdatesRecursive(Lcom/facebook/react/uimanager/ReactShadowNode;FF)V

    .line 311
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    iget v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mCurrentBatch:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/facebook/react/fabric/FabricUIManager;->mCurrentBatch:I

    .line 312
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 311
    invoke-virtual/range {v0 .. v5}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->dispatchViewUpdates(IJJ)V

    .line 314
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-virtual {v0, v6}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->replaceNode(Lcom/facebook/react/uimanager/ReactShadowNode;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 318
    .end local v6    # "currentRootShadowNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    :goto_0
    monitor-exit p0

    return-void

    .line 315
    :catch_0
    move-exception v7

    .line 316
    .local v7, "e":Ljava/lang/Exception;
    :try_start_1
    invoke-virtual {p0, p1}, Lcom/facebook/react/fabric/FabricUIManager;->getRootNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    invoke-direct {p0, v0, v7}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    .line 293
    .end local v7    # "e":Ljava/lang/Exception;
    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public createChildSet(I)Ljava/util/List;
    .locals 3
    .param p1, "rootTag"    # I
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ">;"
        }
    .end annotation

    .prologue
    .line 277
    sget-object v0, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "createChildSet rootTag: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 279
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    return-object v0
.end method

.method public createEventTarget(I)J
    .locals 9
    .param p1, "reactTag"    # I
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 520
    iget-object v6, p0, Lcom/facebook/react/fabric/FabricUIManager;->mNativeViewHierarchyManager:Lcom/facebook/react/uimanager/NativeViewHierarchyManager;

    invoke-virtual {v6, p1}, Lcom/facebook/react/uimanager/NativeViewHierarchyManager;->getInstanceHandle(I)J

    move-result-wide v4

    .line 521
    .local v4, "instanceHandle":J
    iget-object v6, p0, Lcom/facebook/react/fabric/FabricUIManager;->mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

    invoke-virtual {v6}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v0

    .line 522
    .local v0, "context":J
    iget-object v6, p0, Lcom/facebook/react/fabric/FabricUIManager;->mBinding:Lcom/facebook/react/fabric/FabricBinding;

    invoke-interface {v6, v0, v1, v4, v5}, Lcom/facebook/react/fabric/FabricBinding;->createEventTarget(JJ)J

    move-result-wide v2

    .line 524
    .local v2, "eventTarget":J
    sget-object v6, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Created EventTarget: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, " for tag: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, " with instanceHandle: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 528
    return-wide v2
.end method

.method public createNode(ILjava/lang/String;ILcom/facebook/react/bridge/ReadableNativeMap;J)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 9
    .param p1, "reactTag"    # I
    .param p2, "viewName"    # Ljava/lang/String;
    .param p3, "rootTag"    # I
    .param p4, "props"    # Lcom/facebook/react/bridge/ReadableNativeMap;
    .param p5, "instanceHandle"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 103
    sget-object v5, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "createNode \n\ttag: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "\n\tviewName: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "\n\trootTag: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "\n\tprops: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 109
    :try_start_0
    iget-object v5, p0, Lcom/facebook/react/fabric/FabricUIManager;->mViewManagerRegistry:Lcom/facebook/react/uimanager/ViewManagerRegistry;

    invoke-virtual {v5, p2}, Lcom/facebook/react/uimanager/ViewManagerRegistry;->get(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;

    move-result-object v4

    .line 110
    .local v4, "viewManager":Lcom/facebook/react/uimanager/ViewManager;
    iget-object v5, p0, Lcom/facebook/react/fabric/FabricUIManager;->mReactApplicationContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v4, v5}, Lcom/facebook/react/uimanager/ViewManager;->createShadowNodeInstance(Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 111
    .local v0, "node":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-virtual {p0, p3}, Lcom/facebook/react/fabric/FabricUIManager;->getRootNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v1

    .line 112
    .local v1, "rootNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-interface {v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v5

    invoke-interface {v0, v5}, Lcom/facebook/react/uimanager/ReactShadowNode;->setRootTag(I)V

    .line 113
    invoke-interface {v0, p2}, Lcom/facebook/react/uimanager/ReactShadowNode;->setViewClassName(Ljava/lang/String;)V

    .line 114
    invoke-interface {v0, p5, p6}, Lcom/facebook/react/uimanager/ReactShadowNode;->setInstanceHandle(J)V

    .line 115
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->setReactTag(I)V

    .line 116
    invoke-interface {v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getThemedContext()Lcom/facebook/react/uimanager/ThemedReactContext;

    move-result-object v5

    invoke-interface {v0, v5}, Lcom/facebook/react/uimanager/ReactShadowNode;->setThemedContext(Lcom/facebook/react/uimanager/ThemedReactContext;)V

    .line 118
    invoke-direct {p0, v0, p4}, Lcom/facebook/react/fabric/FabricUIManager;->updateProps(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/bridge/ReadableNativeMap;)Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    move-result-object v2

    .line 120
    .local v2, "styles":Lcom/facebook/react/uimanager/ReactStylesDiffMap;
    invoke-interface {v0}, Lcom/facebook/react/uimanager/ReactShadowNode;->isVirtual()Z

    move-result v5

    if-nez v5, :cond_0

    .line 121
    iget-object v5, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 122
    invoke-interface {v1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getThemedContext()Lcom/facebook/react/uimanager/ThemedReactContext;

    move-result-object v6

    .line 121
    invoke-virtual {v5, v6, p1, p2, v2}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->enqueueCreateView(Lcom/facebook/react/uimanager/ThemedReactContext;ILjava/lang/String;Lcom/facebook/react/uimanager/ReactStylesDiffMap;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    .end local v0    # "node":Lcom/facebook/react/uimanager/ReactShadowNode;
    .end local v1    # "rootNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    .end local v2    # "styles":Lcom/facebook/react/uimanager/ReactStylesDiffMap;
    .end local v4    # "viewManager":Lcom/facebook/react/uimanager/ViewManager;
    :cond_0
    :goto_0
    return-object v0

    .line 125
    :catch_0
    move-exception v3

    .line 126
    .local v3, "t":Ljava/lang/Throwable;
    invoke-virtual {p0, p3}, Lcom/facebook/react/fabric/FabricUIManager;->getRootNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v5

    invoke-direct {p0, v5, v3}, Lcom/facebook/react/fabric/FabricUIManager;->handleException(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/lang/Throwable;)V

    .line 127
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public dispatchCommand(IILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .param p1, "reactTag"    # I
    .param p2, "commandId"    # I
    .param p3, "commandArgs"    # Lcom/facebook/react/bridge/ReadableArray;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 321
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mUIViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    invoke-virtual {v0, p1, p2, p3}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->enqueueDispatchCommand(IILcom/facebook/react/bridge/ReadableArray;)V

    .line 322
    return-void
.end method

.method getRootNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;
    .locals 1
    .param p1, "rootTag"    # I
    .annotation build Lcom/facebook/react/common/annotations/VisibleForTesting;
    .end annotation

    .prologue
    .line 133
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-virtual {v0, p1}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->getNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    return-object v0
.end method

.method public initialize()V
    .locals 4

    .prologue
    .line 559
    new-instance v0, Lcom/facebook/react/fabric/events/FabricEventEmitter;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mReactApplicationContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v0, v1, p0}, Lcom/facebook/react/fabric/events/FabricEventEmitter;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/fabric/FabricUIManager;)V

    .line 561
    .local v0, "eventEmitter":Lcom/facebook/react/fabric/events/FabricEventEmitter;
    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mEventDispatcher:Lcom/facebook/react/uimanager/events/EventDispatcher;

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/facebook/react/fabric/FabricUIManager;->mFabricEventEmitter:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-virtual {v1, v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->registerEventEmitter(ILcom/facebook/react/uimanager/events/RCTEventEmitter;)V

    .line 562
    return-void
.end method

.method public invoke(JLjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 11
    .param p1, "eventTarget"    # J
    .param p3, "name"    # Ljava/lang/String;
    .param p4, "params"    # Lcom/facebook/react/bridge/WritableMap;
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .prologue
    .line 550
    sget-object v0, Lcom/facebook/react/fabric/FabricUIManager;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Dispatching event for target: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 554
    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mBinding:Lcom/facebook/react/fabric/FabricBinding;

    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v2

    iget-wide v4, p0, Lcom/facebook/react/fabric/FabricUIManager;->mEventHandlerPointer:J

    move-object v9, p4

    check-cast v9, Lcom/facebook/react/bridge/WritableNativeMap;

    move-wide v6, p1

    move-object v8, p3

    invoke-interface/range {v1 .. v9}, Lcom/facebook/react/fabric/FabricBinding;->dispatchEventToTarget(JJJLjava/lang/String;Lcom/facebook/react/bridge/NativeMap;)V

    .line 555
    return-void
.end method

.method public onCatalystInstanceDestroy()V
    .locals 6

    .prologue
    .line 566
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mBinding:Lcom/facebook/react/fabric/FabricBinding;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v2

    iget-wide v4, p0, Lcom/facebook/react/fabric/FabricUIManager;->mEventHandlerPointer:J

    invoke-interface {v0, v2, v3, v4, v5}, Lcom/facebook/react/fabric/FabricBinding;->releaseEventHandler(JJ)V

    .line 567
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mEventDispatcher:Lcom/facebook/react/uimanager/events/EventDispatcher;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->unregisterEventEmitter(I)V

    .line 568
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mFabricEventEmitter:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-virtual {v0}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->close()V

    .line 569
    return-void
.end method

.method public registerEventHandler(J)V
    .locals 1
    .param p1, "eventHandlerPointer"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .prologue
    .line 533
    iput-wide p1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mEventHandlerPointer:J

    .line 534
    return-void
.end method

.method public releaseEventHandler(J)V
    .locals 5
    .param p1, "eventHandlerPointer"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .prologue
    .line 543
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mBinding:Lcom/facebook/react/fabric/FabricBinding;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v2

    invoke-interface {v0, v2, v3, p1, p2}, Lcom/facebook/react/fabric/FabricBinding;->releaseEventHandler(JJ)V

    .line 544
    return-void
.end method

.method public releaseEventTarget(J)V
    .locals 5
    .param p1, "eventTargetPointer"    # J
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .prologue
    .line 538
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mBinding:Lcom/facebook/react/fabric/FabricBinding;

    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mJSContext:Lcom/facebook/react/bridge/JavaScriptContextHolder;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v2

    invoke-interface {v0, v2, v3, p1, p2}, Lcom/facebook/react/fabric/FabricBinding;->releaseEventTarget(JJ)V

    .line 539
    return-void
.end method

.method public removeRootView(I)V
    .locals 2
    .param p1, "rootTag"    # I

    .prologue
    .line 455
    iget-object v0, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->removeNode(Ljava/lang/Integer;)V

    .line 456
    return-void
.end method

.method public setBinding(Lcom/facebook/react/fabric/FabricBinding;)V
    .locals 0
    .param p1, "binding"    # Lcom/facebook/react/fabric/FabricBinding;

    .prologue
    .line 94
    iput-object p1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mBinding:Lcom/facebook/react/fabric/FabricBinding;

    .line 95
    return-void
.end method

.method public updateRootLayoutSpecs(III)V
    .locals 4
    .param p1, "rootViewTag"    # I
    .param p2, "widthMeasureSpec"    # I
    .param p3, "heightMeasureSpec"    # I
    .annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
    .end annotation

    .prologue
    .line 426
    iget-object v1, p0, Lcom/facebook/react/fabric/FabricUIManager;->mRootShadowNodeRegistry:Lcom/facebook/react/fabric/RootShadowNodeRegistry;

    invoke-virtual {v1, p1}, Lcom/facebook/react/fabric/RootShadowNodeRegistry;->getNode(I)Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v0

    .line 427
    .local v0, "rootNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    if-nez v0, :cond_0

    .line 428
    const-string v1, "ReactNative"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Tried to update non-existent root tag: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 432
    :goto_0
    return-void

    .line 431
    :cond_0
    invoke-direct {p0, v0, p2, p3}, Lcom/facebook/react/fabric/FabricUIManager;->updateRootView(Lcom/facebook/react/uimanager/ReactShadowNode;II)V

    goto :goto_0
.end method
