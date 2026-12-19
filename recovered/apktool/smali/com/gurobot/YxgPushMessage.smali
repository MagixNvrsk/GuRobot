.class public Lcom/gurobot/YxgPushMessage;
.super Ljava/lang/Object;
.source "YxgPushMessage.java"


# static fields
.field private static final EVENT_NAME:Ljava/lang/String; = "YxgMessage"

.field private static final TAG:Ljava/lang/String; = "YxgPushMessage"

.field public static mReactContext:Lcom/facebook/react/bridge/ReactContext;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static sendPushMessage(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2
    .param p0, "params"    # Lcom/facebook/react/bridge/WritableMap;

    .prologue
    .line 22
    sget-object v0, Lcom/gurobot/YxgPushMessage;->mReactContext:Lcom/facebook/react/bridge/ReactContext;

    if-nez v0, :cond_0

    .line 23
    const-string v0, "YxgPushMessage"

    const-string v1, "ReactContext is null"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    :goto_0
    return-void

    .line 26
    :cond_0
    sget-object v0, Lcom/gurobot/YxgPushMessage;->mReactContext:Lcom/facebook/react/bridge/ReactContext;

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const-string v1, "YxgMessage"

    invoke-interface {v0, v1, p0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0
.end method
