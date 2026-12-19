.class Lcom/gurobot/http/Http$1;
.super Ljava/lang/Object;
.source "Http.java"

# interfaces
.implements Lokhttp3/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gurobot/http/Http;->startRequest(Ljava/lang/String;Ljava/lang/String;Lcom/gurobot/http/Http$HttpCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gurobot/http/Http;

.field final synthetic val$callback:Lcom/gurobot/http/Http$HttpCallback;


# direct methods
.method constructor <init>(Lcom/gurobot/http/Http;Lcom/gurobot/http/Http$HttpCallback;)V
    .locals 0
    .param p1, "this$0"    # Lcom/gurobot/http/Http;

    .prologue
    .line 60
    iput-object p1, p0, Lcom/gurobot/http/Http$1;->this$0:Lcom/gurobot/http/Http;

    iput-object p2, p0, Lcom/gurobot/http/Http$1;->val$callback:Lcom/gurobot/http/Http$HttpCallback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 3
    .param p1, "call"    # Lokhttp3/Call;
    .param p2, "e"    # Ljava/io/IOException;

    .prologue
    .line 63
    invoke-static {}, Lcom/gurobot/http/Http;->access$000()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "onFailure: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    iget-object v0, p0, Lcom/gurobot/http/Http$1;->val$callback:Lcom/gurobot/http/Http$HttpCallback;

    const/4 v1, -0x1

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/gurobot/http/Http$HttpCallback;->onFailed(ILjava/lang/String;)V

    .line 65
    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 4
    .param p1, "call"    # Lokhttp3/Call;
    .param p2, "response"    # Lokhttp3/Response;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 69
    invoke-virtual {p2}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object v0

    .line 70
    .local v0, "jsonData":Ljava/lang/String;
    invoke-static {}, Lcom/gurobot/http/Http;->access$000()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "onResponse: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    invoke-virtual {p2}, Lokhttp3/Response;->isSuccessful()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 72
    iget-object v1, p0, Lcom/gurobot/http/Http$1;->val$callback:Lcom/gurobot/http/Http$HttpCallback;

    invoke-interface {v1, v0}, Lcom/gurobot/http/Http$HttpCallback;->onSuccess(Ljava/lang/String;)V

    .line 76
    :goto_0
    return-void

    .line 74
    :cond_0
    iget-object v1, p0, Lcom/gurobot/http/Http$1;->val$callback:Lcom/gurobot/http/Http$HttpCallback;

    const/4 v2, -0x1

    const-string v3, "\u8bf7\u6c42\u5931\u8d25"

    invoke-interface {v1, v2, v3}, Lcom/gurobot/http/Http$HttpCallback;->onFailed(ILjava/lang/String;)V

    goto :goto_0
.end method
