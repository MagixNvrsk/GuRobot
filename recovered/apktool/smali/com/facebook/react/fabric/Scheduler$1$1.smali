.class Lcom/facebook/react/fabric/Scheduler$1$1;
.super Ljava/lang/Object;
.source "Scheduler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/fabric/Scheduler$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/facebook/react/fabric/Scheduler$1;


# direct methods
.method constructor <init>(Lcom/facebook/react/fabric/Scheduler$1;)V
    .locals 0
    .param p1, "this$1"    # Lcom/facebook/react/fabric/Scheduler$1;

    .prologue
    .line 53
    iput-object p1, p0, Lcom/facebook/react/fabric/Scheduler$1$1;->this$1:Lcom/facebook/react/fabric/Scheduler$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 57
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/fabric/Scheduler$1$1;->this$1:Lcom/facebook/react/fabric/Scheduler$1;

    iget-object v1, v1, Lcom/facebook/react/fabric/Scheduler$1;->val$work:Lcom/facebook/react/fabric/Work;

    invoke-interface {v1}, Lcom/facebook/react/fabric/Work;->run()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    return-void

    .line 58
    :catch_0
    move-exception v0

    .line 59
    .local v0, "ex":Ljava/lang/Exception;
    invoke-static {}, Lcom/facebook/react/fabric/Scheduler;->access$000()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Exception running work in JS."

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 60
    throw v0
.end method
