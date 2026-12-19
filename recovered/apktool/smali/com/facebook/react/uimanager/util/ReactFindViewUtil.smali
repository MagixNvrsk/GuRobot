.class public Lcom/facebook/react/uimanager/util/ReactFindViewUtil;
.super Ljava/lang/Object;
.source "ReactFindViewUtil.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;,
        Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;
    }
.end annotation


# static fields
.field private static final mOnMultipleViewsFoundListener:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map",
            "<",
            "Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;",
            "Ljava/util/Set",
            "<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final mOnViewFoundListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 24
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnViewFoundListeners:Ljava/util/List;

    .line 26
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnMultipleViewsFoundListener:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static addViewListener(Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;)V
    .locals 1
    .param p0, "onViewFoundListener"    # Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;

    .prologue
    .line 100
    sget-object v0, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnViewFoundListeners:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    return-void
.end method

.method public static addViewsListener(Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;Ljava/util/Set;)V
    .locals 1
    .param p0, "listener"    # Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;",
            "Ljava/util/Set",
            "<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 111
    .local p1, "ids":Ljava/util/Set;, "Ljava/util/Set<Ljava/lang/String;>;"
    sget-object v0, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnMultipleViewsFoundListener:Ljava/util/Map;

    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    return-void
.end method

.method public static findView(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;
    .locals 5
    .param p0, "root"    # Landroid/view/View;
    .param p1, "nativeId"    # Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 63
    invoke-static {p0}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->getNativeId(Landroid/view/View;)Ljava/lang/String;

    move-result-object v1

    .line 64
    .local v1, "tag":Ljava/lang/String;
    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 78
    .end local p0    # "root":Landroid/view/View;
    :goto_0
    return-object p0

    .line 68
    .restart local p0    # "root":Landroid/view/View;
    :cond_0
    instance-of v4, p0, Landroid/view/ViewGroup;

    if-eqz v4, :cond_2

    move-object v3, p0

    .line 69
    check-cast v3, Landroid/view/ViewGroup;

    .line 70
    .local v3, "viewGroup":Landroid/view/ViewGroup;
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_1
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    if-ge v0, v4, :cond_2

    .line 71
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-static {v4, p1}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->findView(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v2

    .line 72
    .local v2, "view":Landroid/view/View;
    if-eqz v2, :cond_1

    move-object p0, v2

    .line 73
    goto :goto_0

    .line 70
    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 78
    .end local v0    # "i":I
    .end local v2    # "view":Landroid/view/View;
    .end local v3    # "viewGroup":Landroid/view/ViewGroup;
    :cond_2
    const/4 p0, 0x0

    goto :goto_0
.end method

.method public static findView(Landroid/view/View;Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;)V
    .locals 2
    .param p0, "root"    # Landroid/view/View;
    .param p1, "onViewFoundListener"    # Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;

    .prologue
    .line 88
    invoke-interface {p1}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;->getNativeId()Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->findView(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    .line 89
    .local v0, "view":Landroid/view/View;
    if-eqz v0, :cond_0

    .line 90
    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;->onViewFound(Landroid/view/View;)V

    .line 92
    :cond_0
    invoke-static {p1}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->addViewListener(Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;)V

    .line 93
    return-void
.end method

.method private static getNativeId(Landroid/view/View;)Ljava/lang/String;
    .locals 2
    .param p0, "view"    # Landroid/view/View;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 144
    sget v1, Lcom/facebook/react/R$id;->view_tag_native_id:I

    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    .line 145
    .local v0, "tag":Ljava/lang/Object;
    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    .end local v0    # "tag":Ljava/lang/Object;
    :goto_0
    return-object v0

    .restart local v0    # "tag":Ljava/lang/Object;
    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static notifyViewRendered(Landroid/view/View;)V
    .locals 7
    .param p0, "view"    # Landroid/view/View;

    .prologue
    .line 122
    invoke-static {p0}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->getNativeId(Landroid/view/View;)Ljava/lang/String;

    move-result-object v3

    .line 123
    .local v3, "nativeId":Ljava/lang/String;
    if-nez v3, :cond_1

    .line 141
    :cond_0
    return-void

    .line 126
    :cond_1
    sget-object v5, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnViewFoundListeners:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 127
    .local v1, "iterator":Ljava/util/Iterator;, "Ljava/util/Iterator<Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;>;"
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    .line 128
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;

    .line 129
    .local v2, "listener":Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;
    if-eqz v3, :cond_2

    invoke-interface {v2}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;->getNativeId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 130
    invoke-interface {v2, p0}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;->onViewFound(Landroid/view/View;)V

    .line 131
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    .line 135
    .end local v2    # "listener":Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;
    :cond_3
    sget-object v5, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnMultipleViewsFoundListener:Ljava/util/Map;

    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_4
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 136
    .local v0, "entry":Ljava/util/Map$Entry;, "Ljava/util/Map$Entry<Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;Ljava/util/Set<Ljava/lang/String;>;>;"
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Set;

    .line 137
    .local v4, "nativeIds":Ljava/util/Set;, "Ljava/util/Set<Ljava/lang/String;>;"
    if-eqz v4, :cond_4

    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    .line 138
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;

    invoke-interface {v5, p0, v3}, Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;->onViewFound(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_1
.end method

.method public static removeViewListener(Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;)V
    .locals 1
    .param p0, "onViewFoundListener"    # Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnViewFoundListener;

    .prologue
    .line 107
    sget-object v0, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnViewFoundListeners:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 108
    return-void
.end method

.method public static removeViewsListener(Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;)V
    .locals 1
    .param p0, "listener"    # Lcom/facebook/react/uimanager/util/ReactFindViewUtil$OnMultipleViewsFoundListener;

    .prologue
    .line 115
    sget-object v0, Lcom/facebook/react/uimanager/util/ReactFindViewUtil;->mOnMultipleViewsFoundListener:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    return-void
.end method
