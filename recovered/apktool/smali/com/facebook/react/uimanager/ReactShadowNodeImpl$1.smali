.class final Lcom/facebook/react/uimanager/ReactShadowNodeImpl$1;
.super Ljava/lang/Object;
.source "ReactShadowNodeImpl.java"

# interfaces
.implements Lcom/facebook/yoga/YogaNodeCloneFunction;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/ReactShadowNodeImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public cloneNode(Lcom/facebook/yoga/YogaNode;Lcom/facebook/yoga/YogaNode;I)Lcom/facebook/yoga/YogaNode;
    .locals 6
    .param p1, "oldYogaNode"    # Lcom/facebook/yoga/YogaNode;
    .param p2, "parent"    # Lcom/facebook/yoga/YogaNode;
    .param p3, "childIndex"    # I

    .prologue
    .line 72
    invoke-virtual {p2}, Lcom/facebook/yoga/YogaNode;->getData()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;

    .line 73
    .local v2, "parentReactShadowNode":Lcom/facebook/react/uimanager/ReactShadowNodeImpl;
    invoke-static {v2}, Lcom/facebook/infer/annotation/Assertions;->assertNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    invoke-virtual {p1}, Lcom/facebook/yoga/YogaNode;->getData()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;

    .line 75
    .local v1, "oldReactShadowNode":Lcom/facebook/react/uimanager/ReactShadowNodeImpl;
    invoke-static {v1}, Lcom/facebook/infer/annotation/Assertions;->assertNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    invoke-static {}, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;->access$000()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "YogaNode started cloning: oldYogaNode: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " - parent: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " index: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 78
    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    invoke-virtual {v1}, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;->getInstanceHandle()J

    move-result-wide v4

    invoke-virtual {v1, v4, v5}, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;->mutableCopy(J)Lcom/facebook/react/uimanager/ReactShadowNodeImpl;

    move-result-object v0

    .line 85
    .local v0, "newNode":Lcom/facebook/react/uimanager/ReactShadowNodeImpl;
    invoke-static {v2, v0, p3}, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;->access$100(Lcom/facebook/react/uimanager/ReactShadowNodeImpl;Lcom/facebook/react/uimanager/ReactShadowNodeImpl;I)V

    .line 86
    invoke-static {v0}, Lcom/facebook/react/uimanager/ReactShadowNodeImpl;->access$200(Lcom/facebook/react/uimanager/ReactShadowNodeImpl;)Lcom/facebook/yoga/YogaNode;

    move-result-object v3

    return-object v3
.end method
