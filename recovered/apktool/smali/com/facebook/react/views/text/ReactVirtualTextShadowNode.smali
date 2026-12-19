.class public Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;
.super Lcom/facebook/react/views/text/ReactBaseTextShadowNode;
.source "ReactVirtualTextShadowNode.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 18
    invoke-direct {p0}, Lcom/facebook/react/views/text/ReactBaseTextShadowNode;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;)V
    .locals 0
    .param p1, "node"    # Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;

    .prologue
    .line 21
    invoke-direct {p0, p1}, Lcom/facebook/react/views/text/ReactBaseTextShadowNode;-><init>(Lcom/facebook/react/views/text/ReactBaseTextShadowNode;)V

    .line 22
    return-void
.end method


# virtual methods
.method protected bridge synthetic copy()Lcom/facebook/react/uimanager/LayoutShadowNode;
    .locals 1

    .prologue
    .line 11
    invoke-virtual {p0}, Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;->copy()Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic copy()Lcom/facebook/react/uimanager/ReactShadowNodeImpl;
    .locals 1

    .prologue
    .line 11
    invoke-virtual {p0}, Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;->copy()Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;

    move-result-object v0

    return-object v0
.end method

.method protected copy()Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;
    .locals 1

    .prologue
    .line 26
    new-instance v0, Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;

    invoke-direct {v0, p0}, Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;-><init>(Lcom/facebook/react/views/text/ReactVirtualTextShadowNode;)V

    return-object v0
.end method

.method public isVirtual()Z
    .locals 1

    .prologue
    .line 15
    const/4 v0, 0x1

    return v0
.end method
