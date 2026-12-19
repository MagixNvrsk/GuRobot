.class public Lcom/cmcewen/blurview/BlurViewManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "BlurViewManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager",
        "<",
        "Lcom/cmcewen/blurview/BlurringView;",
        ">;"
    }
.end annotation


# static fields
.field public static final REACT_CLASS:Ljava/lang/String; = "BlurView"

.field private static context:Lcom/facebook/react/uimanager/ThemedReactContext; = null

.field public static final defaultRadius:I = 0xa

.field public static final defaultSampling:I = 0xa


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 11
    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/ThemedReactContext;)Landroid/view/View;
    .locals 1

    .prologue
    .line 11
    invoke-virtual {p0, p1}, Lcom/cmcewen/blurview/BlurViewManager;->createViewInstance(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/cmcewen/blurview/BlurringView;

    move-result-object v0

    return-object v0
.end method

.method public createViewInstance(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/cmcewen/blurview/BlurringView;
    .locals 2
    .param p1, "ctx"    # Lcom/facebook/react/uimanager/ThemedReactContext;

    .prologue
    const/16 v1, 0xa

    .line 26
    sput-object p1, Lcom/cmcewen/blurview/BlurViewManager;->context:Lcom/facebook/react/uimanager/ThemedReactContext;

    .line 28
    new-instance v0, Lcom/cmcewen/blurview/BlurringView;

    invoke-direct {v0, p1}, Lcom/cmcewen/blurview/BlurringView;-><init>(Lcom/facebook/react/uimanager/ThemedReactContext;)V

    .line 29
    .local v0, "blurringView":Lcom/cmcewen/blurview/BlurringView;
    invoke-virtual {v0, v1}, Lcom/cmcewen/blurview/BlurringView;->setBlurRadius(I)V

    .line 30
    invoke-virtual {v0, v1}, Lcom/cmcewen/blurview/BlurringView;->setDownsampleFactor(I)V

    .line 31
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 21
    const-string v0, "BlurView"

    return-object v0
.end method

.method public setColor(Lcom/cmcewen/blurview/BlurringView;I)V
    .locals 0
    .param p1, "view"    # Lcom/cmcewen/blurview/BlurringView;
    .param p2, "color"    # I
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        customType = "Color"
        name = "overlayColor"
    .end annotation

    .prologue
    .line 42
    invoke-virtual {p1, p2}, Lcom/cmcewen/blurview/BlurringView;->setOverlayColor(I)V

    .line 43
    invoke-virtual {p1}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 44
    return-void
.end method

.method public setDownsampleFactor(Lcom/cmcewen/blurview/BlurringView;I)V
    .locals 0
    .param p1, "view"    # Lcom/cmcewen/blurview/BlurringView;
    .param p2, "factor"    # I
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        defaultInt = 0xa
        name = "downsampleFactor"
    .end annotation

    .prologue
    .line 48
    invoke-virtual {p1, p2}, Lcom/cmcewen/blurview/BlurringView;->setDownsampleFactor(I)V

    .line 49
    return-void
.end method

.method public setRadius(Lcom/cmcewen/blurview/BlurringView;I)V
    .locals 0
    .param p1, "view"    # Lcom/cmcewen/blurview/BlurringView;
    .param p2, "radius"    # I
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        defaultInt = 0xa
        name = "blurRadius"
    .end annotation

    .prologue
    .line 36
    invoke-virtual {p1, p2}, Lcom/cmcewen/blurview/BlurringView;->setBlurRadius(I)V

    .line 37
    invoke-virtual {p1}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 38
    return-void
.end method

.method public setViewRef(Lcom/cmcewen/blurview/BlurringView;I)V
    .locals 2
    .param p1, "view"    # Lcom/cmcewen/blurview/BlurringView;
    .param p2, "viewRef"    # I
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "viewRef"
    .end annotation

    .prologue
    .line 53
    sget-object v1, Lcom/cmcewen/blurview/BlurViewManager;->context:Lcom/facebook/react/uimanager/ThemedReactContext;

    if-eqz v1, :cond_0

    sget-object v1, Lcom/cmcewen/blurview/BlurViewManager;->context:Lcom/facebook/react/uimanager/ThemedReactContext;

    invoke-virtual {v1}, Lcom/facebook/react/uimanager/ThemedReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 54
    sget-object v1, Lcom/cmcewen/blurview/BlurViewManager;->context:Lcom/facebook/react/uimanager/ThemedReactContext;

    invoke-virtual {v1}, Lcom/facebook/react/uimanager/ThemedReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {v1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    .line 56
    .local v0, "viewToBlur":Landroid/view/View;
    if-eqz v0, :cond_0

    .line 57
    invoke-virtual {p1, v0}, Lcom/cmcewen/blurview/BlurringView;->setBlurredView(Landroid/view/View;)V

    .line 60
    .end local v0    # "viewToBlur":Landroid/view/View;
    :cond_0
    return-void
.end method
