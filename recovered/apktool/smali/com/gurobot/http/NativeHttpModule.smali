.class public Lcom/gurobot/http/NativeHttpModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "NativeHttpModule.java"


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactApplicationContext;

    .prologue
    .line 15
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 16
    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 20
    const-string v0, "NativeHttp"

    return-object v0
.end method

.method public postHttp(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 5
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "json"    # Ljava/lang/String;
    .param p3, "cb"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 27
    :try_start_0
    new-instance v1, Lcom/gurobot/http/Http;

    invoke-direct {v1}, Lcom/gurobot/http/Http;-><init>()V

    .line 28
    .local v1, "http":Lcom/gurobot/http/Http;
    new-instance v2, Lcom/gurobot/http/NativeHttpModule$1;

    invoke-direct {v2, p0, p3}, Lcom/gurobot/http/NativeHttpModule$1;-><init>(Lcom/gurobot/http/NativeHttpModule;Lcom/facebook/react/bridge/Callback;)V

    invoke-virtual {v1, p1, p2, v2}, Lcom/gurobot/http/Http;->startRequest(Ljava/lang/String;Ljava/lang/String;Lcom/gurobot/http/Http$HttpCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .end local v1    # "http":Lcom/gurobot/http/Http;
    :goto_0
    return-void

    .line 38
    :catch_0
    move-exception v0

    .line 39
    .local v0, "e":Ljava/lang/Exception;
    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    const/4 v4, -0x1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, v3

    const/4 v3, 0x1

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    invoke-interface {p3, v2}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_0
.end method
