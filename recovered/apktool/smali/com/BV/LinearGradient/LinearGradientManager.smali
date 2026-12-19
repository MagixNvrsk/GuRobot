.class public Lcom/BV/LinearGradient/LinearGradientManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "LinearGradientManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager",
        "<",
        "Lcom/BV/LinearGradient/LinearGradientView;",
        ">;"
    }
.end annotation


# static fields
.field public static final PROP_ANGLE:Ljava/lang/String; = "angle"

.field public static final PROP_ANGLE_CENTER:Ljava/lang/String; = "angleCenter"

.field public static final PROP_BORDER_RADII:Ljava/lang/String; = "borderRadii"

.field public static final PROP_COLORS:Ljava/lang/String; = "colors"

.field public static final PROP_END_POS:Ljava/lang/String; = "endPoint"

.field public static final PROP_LOCATIONS:Ljava/lang/String; = "locations"

.field public static final PROP_START_POS:Ljava/lang/String; = "startPoint"

.field public static final PROP_USE_ANGLE:Ljava/lang/String; = "useAngle"

.field public static final REACT_CLASS:Ljava/lang/String; = "BVLinearGradient"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 11
    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    return-void
.end method


# virtual methods
.method protected bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/ThemedReactContext;)Landroid/view/View;
    .locals 1

    .prologue
    .line 11
    invoke-virtual {p0, p1}, Lcom/BV/LinearGradient/LinearGradientManager;->createViewInstance(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/BV/LinearGradient/LinearGradientView;

    move-result-object v0

    return-object v0
.end method

.method protected createViewInstance(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/BV/LinearGradient/LinearGradientView;
    .locals 1
    .param p1, "context"    # Lcom/facebook/react/uimanager/ThemedReactContext;

    .prologue
    .line 30
    new-instance v0, Lcom/BV/LinearGradient/LinearGradientView;

    invoke-direct {v0, p1}, Lcom/BV/LinearGradient/LinearGradientView;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 25
    const-string v0, "BVLinearGradient"

    return-object v0
.end method

.method public setAngle(Lcom/BV/LinearGradient/LinearGradientView;F)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "angle"    # F
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        defaultFloat = 45.0f
        name = "angle"
    .end annotation

    .prologue
    .line 67
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setAngle(F)V

    .line 68
    return-void
.end method

.method public setAngleCenter(Lcom/BV/LinearGradient/LinearGradientView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "in"    # Lcom/facebook/react/bridge/ReadableArray;
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "angleCenter"
    .end annotation

    .prologue
    .line 62
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setAngleCenter(Lcom/facebook/react/bridge/ReadableArray;)V

    .line 63
    return-void
.end method

.method public setBorderRadii(Lcom/BV/LinearGradient/LinearGradientView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "borderRadii"    # Lcom/facebook/react/bridge/ReadableArray;
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "borderRadii"
    .end annotation

    .prologue
    .line 74
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setBorderRadii(Lcom/facebook/react/bridge/ReadableArray;)V

    .line 75
    return-void
.end method

.method public setColors(Lcom/BV/LinearGradient/LinearGradientView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "colors"    # Lcom/facebook/react/bridge/ReadableArray;
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "colors"
    .end annotation

    .prologue
    .line 35
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setColors(Lcom/facebook/react/bridge/ReadableArray;)V

    .line 36
    return-void
.end method

.method public setEndPosition(Lcom/BV/LinearGradient/LinearGradientView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "endPos"    # Lcom/facebook/react/bridge/ReadableArray;
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "endPoint"
    .end annotation

    .prologue
    .line 52
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setEndPosition(Lcom/facebook/react/bridge/ReadableArray;)V

    .line 53
    return-void
.end method

.method public setLocations(Lcom/BV/LinearGradient/LinearGradientView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "locations"    # Lcom/facebook/react/bridge/ReadableArray;
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "locations"
    .end annotation

    .prologue
    .line 40
    if-eqz p2, :cond_0

    .line 41
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setLocations(Lcom/facebook/react/bridge/ReadableArray;)V

    .line 43
    :cond_0
    return-void
.end method

.method public setStartPosition(Lcom/BV/LinearGradient/LinearGradientView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "startPos"    # Lcom/facebook/react/bridge/ReadableArray;
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        name = "startPoint"
    .end annotation

    .prologue
    .line 47
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setStartPosition(Lcom/facebook/react/bridge/ReadableArray;)V

    .line 48
    return-void
.end method

.method public setUseAngle(Lcom/BV/LinearGradient/LinearGradientView;Z)V
    .locals 0
    .param p1, "gradientView"    # Lcom/BV/LinearGradient/LinearGradientView;
    .param p2, "useAngle"    # Z
    .annotation runtime Lcom/facebook/react/uimanager/annotations/ReactProp;
        defaultBoolean = false
        name = "useAngle"
    .end annotation

    .prologue
    .line 57
    invoke-virtual {p1, p2}, Lcom/BV/LinearGradient/LinearGradientView;->setUseAngle(Z)V

    .line 58
    return-void
.end method
