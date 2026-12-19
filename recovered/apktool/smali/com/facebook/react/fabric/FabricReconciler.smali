.class public Lcom/facebook/react/fabric/FabricReconciler;
.super Ljava/lang/Object;
.source "FabricReconciler.java"


# static fields
.field private static final DEBUG:Z = true

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private uiViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 25
    const-class v0, Lcom/facebook/react/fabric/FabricReconciler;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/fabric/FabricReconciler;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/uimanager/UIViewOperationQueue;)V
    .locals 0
    .param p1, "uiViewOperationQueue"    # Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .prologue
    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, Lcom/facebook/react/fabric/FabricReconciler;->uiViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 32
    return-void
.end method

.method private enqueueUpdateProperties(Lcom/facebook/react/uimanager/ReactShadowNode;)V
    .locals 6
    .param p1, "node"    # Lcom/facebook/react/uimanager/ReactShadowNode;

    .prologue
    .line 120
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v0

    .line 122
    .local v0, "reactTag":I
    sget-object v1, Lcom/facebook/react/fabric/FabricReconciler;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "manageChildren.enqueueUpdateProperties \n\ttag: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n\tviewClass: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 126
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getViewClass()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n\tinstanceHandle: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 127
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getInstanceHandle()J

    move-result-wide v4

    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n\tnewProps: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 128
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getNewProps()Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 122
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 131
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getNewProps()Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 132
    iget-object v1, p0, Lcom/facebook/react/fabric/FabricReconciler;->uiViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 133
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getViewClass()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getNewProps()Lcom/facebook/react/uimanager/ReactStylesDiffMap;

    move-result-object v3

    .line 132
    invoke-virtual {v1, v0, v2, v3}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->enqueueUpdateProperties(ILjava/lang/String;Lcom/facebook/react/uimanager/ReactStylesDiffMap;)V

    .line 136
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/fabric/FabricReconciler;->uiViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    .line 137
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getInstanceHandle()J

    move-result-wide v2

    .line 136
    invoke-virtual {v1, v0, v2, v3}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->enqueueUpdateInstanceHandle(IJ)V

    .line 138
    return-void
.end method

.method private manageChildren(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/util/List;Ljava/util/List;)V
    .locals 21
    .param p1, "parent"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2    # Ljava/util/List;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ">;",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/ReactShadowNode;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 44
    .local p2, "prevList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    .local p3, "newList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    if-nez p2, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p2

    .line 45
    :cond_0
    if-nez p3, :cond_1

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p3

    .line 51
    :cond_1
    const/4 v13, 0x0

    .line 52
    .local v13, "sameReactTagIndex":I
    :goto_0
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v18

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v19

    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->min(II)I

    move-result v18

    move/from16 v0, v18

    if-ge v13, v0, :cond_3

    .line 53
    move-object/from16 v0, p2

    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/facebook/react/uimanager/ReactShadowNode;

    .line 54
    .local v11, "prevNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    move-object/from16 v0, p3

    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/facebook/react/uimanager/ReactShadowNode;

    .line 55
    .local v9, "newNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    if-ne v11, v9, :cond_2

    .line 52
    :goto_1
    add-int/lit8 v13, v13, 0x1

    goto :goto_0

    .line 58
    :cond_2
    invoke-interface {v11}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v18

    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v19

    move/from16 v0, v18

    move/from16 v1, v19

    if-eq v0, v1, :cond_4

    .line 65
    .end local v9    # "newNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    .end local v11    # "prevNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    :cond_3
    move v4, v13

    .line 71
    .local v4, "firstRemovedOrAddedViewIndex":I
    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 72
    .local v3, "addedTags":Ljava/util/Set;, "Ljava/util/Set<Ljava/lang/Integer;>;"
    new-instance v16, Ljava/util/LinkedList;

    invoke-direct/range {v16 .. v16}, Ljava/util/LinkedList;-><init>()V

    .line 73
    .local v16, "viewsToAdd":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ViewAtIndex;>;"
    move v8, v4

    .local v8, "k":I
    :goto_2
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v18

    move/from16 v0, v18

    if-ge v8, v0, :cond_7

    .line 74
    move-object/from16 v0, p3

    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/facebook/react/uimanager/ReactShadowNode;

    .line 75
    .restart local v9    # "newNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->isVirtual()Z

    move-result v18

    if-eqz v18, :cond_5

    .line 73
    :goto_3
    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    .line 61
    .end local v3    # "addedTags":Ljava/util/Set;, "Ljava/util/Set<Ljava/lang/Integer;>;"
    .end local v4    # "firstRemovedOrAddedViewIndex":I
    .end local v8    # "k":I
    .end local v16    # "viewsToAdd":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ViewAtIndex;>;"
    .restart local v11    # "prevNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    :cond_4
    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/fabric/FabricReconciler;->enqueueUpdateProperties(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 62
    invoke-interface {v11}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v18

    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v18

    move-object/from16 v2, v19

    invoke-direct {v0, v11, v1, v2}, Lcom/facebook/react/fabric/FabricReconciler;->manageChildren(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/util/List;Ljava/util/List;)V

    .line 63
    const/16 v18, 0x0

    move-object/from16 v0, v18

    invoke-interface {v9, v0}, Lcom/facebook/react/uimanager/ReactShadowNode;->setOriginalReactShadowNode(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    goto :goto_1

    .line 76
    .end local v11    # "prevNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    .restart local v3    # "addedTags":Ljava/util/Set;, "Ljava/util/Set<Ljava/lang/Integer;>;"
    .restart local v4    # "firstRemovedOrAddedViewIndex":I
    .restart local v8    # "k":I
    .restart local v16    # "viewsToAdd":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ViewAtIndex;>;"
    :cond_5
    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/fabric/FabricReconciler;->enqueueUpdateProperties(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 77
    new-instance v18, Lcom/facebook/react/uimanager/ViewAtIndex;

    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v19

    move-object/from16 v0, v18

    move/from16 v1, v19

    invoke-direct {v0, v1, v8}, Lcom/facebook/react/uimanager/ViewAtIndex;-><init>(II)V

    move-object/from16 v0, v16

    move-object/from16 v1, v18

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getOriginalReactShadowNode()Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v18

    if-nez v18, :cond_6

    const/4 v12, 0x0

    .line 79
    .local v12, "previousChildrenList":Ljava/util/List;
    :goto_4
    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v18

    move-object/from16 v0, p0

    move-object/from16 v1, v18

    invoke-direct {v0, v9, v12, v1}, Lcom/facebook/react/fabric/FabricReconciler;->manageChildren(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/util/List;Ljava/util/List;)V

    .line 80
    const/16 v18, 0x0

    move-object/from16 v0, v18

    invoke-interface {v9, v0}, Lcom/facebook/react/uimanager/ReactShadowNode;->setOriginalReactShadowNode(Lcom/facebook/react/uimanager/ReactShadowNode;)V

    .line 81
    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v18

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    move-object/from16 v0, v18

    invoke-interface {v3, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 78
    .end local v12    # "previousChildrenList":Ljava/util/List;
    :cond_6
    invoke-interface {v9}, Lcom/facebook/react/uimanager/ReactShadowNode;->getOriginalReactShadowNode()Lcom/facebook/react/uimanager/ReactShadowNode;

    move-result-object v18

    invoke-interface/range {v18 .. v18}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v12

    goto :goto_4

    .line 90
    .end local v9    # "newNode":Lcom/facebook/react/uimanager/ReactShadowNode;
    :cond_7
    new-instance v14, Ljava/util/LinkedList;

    invoke-direct {v14}, Ljava/util/LinkedList;-><init>()V

    .line 91
    .local v14, "tagsToDelete":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Integer;>;"
    new-instance v5, Ljava/util/LinkedList;

    invoke-direct {v5}, Ljava/util/LinkedList;-><init>()V

    .line 92
    .local v5, "indicesToRemove":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Integer;>;"
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v18

    add-int/lit8 v7, v18, -0x1

    .local v7, "j":I
    :goto_5
    if-lt v7, v4, :cond_a

    .line 93
    move-object/from16 v0, p2

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/facebook/react/uimanager/ReactShadowNode;

    .line 94
    .local v10, "nodeToRemove":Lcom/facebook/react/uimanager/ReactShadowNode;
    invoke-interface {v10}, Lcom/facebook/react/uimanager/ReactShadowNode;->isVirtual()Z

    move-result v18

    if-eqz v18, :cond_9

    .line 92
    :cond_8
    :goto_6
    add-int/lit8 v7, v7, -0x1

    goto :goto_5

    .line 95
    :cond_9
    const/16 v18, 0x0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    move/from16 v0, v18

    move-object/from16 v1, v19

    invoke-interface {v5, v0, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 96
    invoke-interface {v10}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v18

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    move-object/from16 v0, v18

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v18

    if-nez v18, :cond_8

    .line 97
    invoke-interface {v10}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v18

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    move-object/from16 v0, v18

    invoke-interface {v14, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 102
    .end local v10    # "nodeToRemove":Lcom/facebook/react/uimanager/ReactShadowNode;
    :cond_a
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v18

    if-eqz v18, :cond_b

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->isEmpty()Z

    move-result v18

    if-eqz v18, :cond_b

    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v18

    if-nez v18, :cond_c

    .line 103
    :cond_b
    invoke-static {v5}, Lcom/facebook/react/common/ArrayUtils;->copyListToArray(Ljava/util/List;)[I

    move-result-object v6

    .line 104
    .local v6, "indicesToRemoveArray":[I
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    move-result v18

    move/from16 v0, v18

    new-array v0, v0, [Lcom/facebook/react/uimanager/ViewAtIndex;

    move-object/from16 v18, v0

    move-object/from16 v0, v16

    move-object/from16 v1, v18

    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v17

    check-cast v17, [Lcom/facebook/react/uimanager/ViewAtIndex;

    .line 105
    .local v17, "viewsToAddArray":[Lcom/facebook/react/uimanager/ViewAtIndex;
    invoke-static {v14}, Lcom/facebook/react/common/ArrayUtils;->copyListToArray(Ljava/util/List;)[I

    move-result-object v15

    .line 107
    .local v15, "tagsToDeleteArray":[I
    sget-object v18, Lcom/facebook/react/fabric/FabricReconciler;->TAG:Ljava/lang/String;

    new-instance v19, Ljava/lang/StringBuilder;

    invoke-direct/range {v19 .. v19}, Ljava/lang/StringBuilder;-><init>()V

    const-string v20, "manageChildren.enqueueManageChildren parent: "

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    .line 109
    invoke-interface/range {p1 .. p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v20

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v19

    const-string v20, "\n\tIndices2Remove: "

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    .line 110
    invoke-static {v6}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    const-string v20, "\n\tViews2Add: "

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    .line 111
    invoke-static/range {v17 .. v17}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    const-string v20, "\n\tTags2Delete: "

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    .line 112
    invoke-static {v15}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    invoke-virtual/range {v19 .. v19}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v19

    .line 107
    invoke-static/range {v18 .. v19}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/fabric/FabricReconciler;->uiViewOperationQueue:Lcom/facebook/react/uimanager/UIViewOperationQueue;

    move-object/from16 v18, v0

    .line 115
    invoke-interface/range {p1 .. p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getReactTag()I

    move-result v19

    .line 114
    move-object/from16 v0, v18

    move/from16 v1, v19

    move-object/from16 v2, v17

    invoke-virtual {v0, v1, v6, v2, v15}, Lcom/facebook/react/uimanager/UIViewOperationQueue;->enqueueManageChildren(I[I[Lcom/facebook/react/uimanager/ViewAtIndex;[I)V

    .line 117
    .end local v6    # "indicesToRemoveArray":[I
    .end local v15    # "tagsToDeleteArray":[I
    .end local v17    # "viewsToAddArray":[Lcom/facebook/react/uimanager/ViewAtIndex;
    :cond_c
    return-void
.end method


# virtual methods
.method public manageChildren(Lcom/facebook/react/uimanager/ReactShadowNode;Lcom/facebook/react/uimanager/ReactShadowNode;)V
    .locals 2
    .param p1, "previousRootShadowNode"    # Lcom/facebook/react/uimanager/ReactShadowNode;
    .param p2, "newRootShadowNode"    # Lcom/facebook/react/uimanager/ReactShadowNode;

    .prologue
    .line 35
    if-nez p1, :cond_0

    const/4 v0, 0x0

    .line 37
    .local v0, "prevList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, p2, v0, v1}, Lcom/facebook/react/fabric/FabricReconciler;->manageChildren(Lcom/facebook/react/uimanager/ReactShadowNode;Ljava/util/List;Ljava/util/List;)V

    .line 38
    return-void

    .line 36
    .end local v0    # "prevList":Ljava/util/List;, "Ljava/util/List<Lcom/facebook/react/uimanager/ReactShadowNode;>;"
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/uimanager/ReactShadowNode;->getChildrenList()Ljava/util/List;

    move-result-object v0

    goto :goto_0
.end method
