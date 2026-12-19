.class public Lcom/facebook/react/fabric/jsc/FabricJSCBinding;
.super Ljava/lang/Object;
.source "FabricJSCBinding.java"

# interfaces
.implements Lcom/facebook/react/fabric/FabricBinding;


# annotations
.annotation build Lcom/facebook/proguard/annotations/DoNotStrip;
.end annotation


# instance fields
.field private final mHybridData:Lcom/facebook/jni/HybridData;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 22
    const-string v0, "fabricjscjni"

    invoke-static {v0}, Lcom/facebook/soloader/SoLoader;->loadLibrary(Ljava/lang/String;)V

    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    invoke-static {}, Lcom/facebook/react/fabric/jsc/FabricJSCBinding;->initHybrid()Lcom/facebook/jni/HybridData;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/fabric/jsc/FabricJSCBinding;->mHybridData:Lcom/facebook/jni/HybridData;

    .line 53
    return-void
.end method

.method private static native initHybrid()Lcom/facebook/jni/HybridData;
.end method

.method private native installFabric(JLjava/lang/Object;)V
.end method


# virtual methods
.method public native createEventTarget(JJ)J
.end method

.method public native dispatchEventToTarget(JJJLjava/lang/String;Lcom/facebook/react/bridge/NativeMap;)V
.end method

.method public installFabric(Lcom/facebook/react/bridge/JavaScriptContextHolder;Lcom/facebook/react/fabric/FabricUIManager;)V
    .locals 2
    .param p1, "jsContext"    # Lcom/facebook/react/bridge/JavaScriptContextHolder;
    .param p2, "fabricModule"    # Lcom/facebook/react/fabric/FabricUIManager;

    .prologue
    .line 57
    invoke-virtual {p2, p0}, Lcom/facebook/react/fabric/FabricUIManager;->setBinding(Lcom/facebook/react/fabric/FabricBinding;)V

    .line 58
    invoke-virtual {p1}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v0

    invoke-direct {p0, v0, v1, p2}, Lcom/facebook/react/fabric/jsc/FabricJSCBinding;->installFabric(JLjava/lang/Object;)V

    .line 59
    return-void
.end method

.method public native releaseEventHandler(JJ)V
.end method

.method public native releaseEventTarget(JJ)V
.end method
