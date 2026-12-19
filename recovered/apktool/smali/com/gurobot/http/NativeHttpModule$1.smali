.class Lcom/gurobot/http/NativeHttpModule$1;
.super Ljava/lang/Object;
.source "NativeHttpModule.java"

# interfaces
.implements Lcom/gurobot/http/Http$HttpCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gurobot/http/NativeHttpModule;->postHttp(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gurobot/http/NativeHttpModule;

.field final synthetic val$cb:Lcom/facebook/react/bridge/Callback;


# direct methods
.method constructor <init>(Lcom/gurobot/http/NativeHttpModule;Lcom/facebook/react/bridge/Callback;)V
    .locals 0
    .param p1, "this$0"    # Lcom/gurobot/http/NativeHttpModule;

    .prologue
    .line 28
    iput-object p1, p0, Lcom/gurobot/http/NativeHttpModule$1;->this$0:Lcom/gurobot/http/NativeHttpModule;

    iput-object p2, p0, Lcom/gurobot/http/NativeHttpModule$1;->val$cb:Lcom/facebook/react/bridge/Callback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFailed(ILjava/lang/String;)V
    .locals 4
    .param p1, "errCode"    # I
    .param p2, "errMsg"    # Ljava/lang/String;

    .prologue
    .line 35
    iget-object v0, p0, Lcom/gurobot/http/NativeHttpModule$1;->val$cb:Lcom/facebook/react/bridge/Callback;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v2, 0x1

    aput-object p2, v1, v2

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 36
    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 4
    .param p1, "result"    # Ljava/lang/String;

    .prologue
    const/4 v3, 0x0

    .line 31
    iget-object v0, p0, Lcom/gurobot/http/NativeHttpModule$1;->val$cb:Lcom/facebook/react/bridge/Callback;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v1, v3

    const/4 v2, 0x1

    aput-object p1, v1, v2

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 32
    return-void
.end method
