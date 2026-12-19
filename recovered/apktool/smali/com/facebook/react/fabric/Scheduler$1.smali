.class Lcom/facebook/react/fabric/Scheduler$1;
.super Ljava/lang/Object;
.source "Scheduler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/fabric/Scheduler;->scheduleWork(Lcom/facebook/react/fabric/Work;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/facebook/react/fabric/Scheduler;

.field final synthetic val$work:Lcom/facebook/react/fabric/Work;


# direct methods
.method constructor <init>(Lcom/facebook/react/fabric/Scheduler;Lcom/facebook/react/fabric/Work;)V
    .locals 0
    .param p1, "this$0"    # Lcom/facebook/react/fabric/Scheduler;

    .prologue
    .line 50
    iput-object p1, p0, Lcom/facebook/react/fabric/Scheduler$1;->this$0:Lcom/facebook/react/fabric/Scheduler;

    iput-object p2, p0, Lcom/facebook/react/fabric/Scheduler$1;->val$work:Lcom/facebook/react/fabric/Work;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 53
    iget-object v0, p0, Lcom/facebook/react/fabric/Scheduler$1;->this$0:Lcom/facebook/react/fabric/Scheduler;

    invoke-static {v0}, Lcom/facebook/react/fabric/Scheduler;->access$100(Lcom/facebook/react/fabric/Scheduler;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    new-instance v1, Lcom/facebook/react/fabric/Scheduler$1$1;

    invoke-direct {v1, p0}, Lcom/facebook/react/fabric/Scheduler$1$1;-><init>(Lcom/facebook/react/fabric/Scheduler$1;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnJSQueueThread(Ljava/lang/Runnable;)V

    .line 64
    return-void
.end method
