.class public Lcom/facebook/react/uimanager/UIManagerHelper;
.super Ljava/lang/Object;
.source "UIManagerHelper.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getUIManager(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;
    .locals 5
    .param p0, "context"    # Lcom/facebook/react/bridge/ReactContext;
    .param p1, "uiManagerType"    # I

    .prologue
    .line 28
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v0

    .line 30
    .local v0, "catalystInstance":Lcom/facebook/react/bridge/CatalystInstance;
    packed-switch p1, :pswitch_data_0

    .line 38
    new-instance v2, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Invalid UIManagerType: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 32
    :pswitch_0
    const-class v2, Lcom/facebook/react/bridge/UIManager;

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/CatalystInstance;->getJSIModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JSIModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/bridge/UIManager;

    .line 40
    .local v1, "uiManager":Lcom/facebook/react/bridge/UIManager;
    :goto_0
    return-object v1

    .line 35
    .end local v1    # "uiManager":Lcom/facebook/react/bridge/UIManager;
    :pswitch_1
    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/CatalystInstance;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/bridge/UIManager;

    .line 36
    .restart local v1    # "uiManager":Lcom/facebook/react/bridge/UIManager;
    goto :goto_0

    .line 30
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static getUIManagerForReactTag(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;
    .locals 1
    .param p0, "context"    # Lcom/facebook/react/bridge/ReactContext;
    .param p1, "reactTag"    # I

    .prologue
    .line 21
    invoke-static {p1}, Lcom/facebook/react/uimanager/common/ViewUtil;->getUIManagerType(I)I

    move-result v0

    invoke-static {p0, v0}, Lcom/facebook/react/uimanager/UIManagerHelper;->getUIManager(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    return-object v0
.end method
