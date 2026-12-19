.class Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;
.super Ljava/lang/Object;
.source "FabricEventEmitter.java"

# interfaces
.implements Lcom/facebook/react/fabric/Work;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/fabric/events/FabricEventEmitter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "FabricUIManagerWork"
.end annotation


# instance fields
.field private final mEventName:Ljava/lang/String;

.field private final mEventTarget:J

.field private final mParams:Lcom/facebook/react/bridge/WritableMap;

.field final synthetic this$0:Lcom/facebook/react/fabric/events/FabricEventEmitter;


# direct methods
.method public constructor <init>(Lcom/facebook/react/fabric/events/FabricEventEmitter;JLjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 0
    .param p2, "eventTarget"    # J
    .param p4, "eventName"    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p5, "params"    # Lcom/facebook/react/bridge/WritableMap;

    .prologue
    .line 71
    iput-object p1, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->this$0:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 72
    iput-wide p2, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventTarget:J

    .line 73
    iput-object p4, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventName:Ljava/lang/String;

    .line 74
    iput-object p5, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mParams:Lcom/facebook/react/bridge/WritableMap;

    .line 75
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .prologue
    .line 80
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->this$0:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-static {v1}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->access$000(Lcom/facebook/react/fabric/events/FabricEventEmitter;)Lcom/facebook/react/fabric/FabricUIManager;

    move-result-object v1

    iget-wide v2, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventTarget:J

    iget-object v4, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventName:Ljava/lang/String;

    iget-object v5, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mParams:Lcom/facebook/react/bridge/WritableMap;

    invoke-virtual {v1, v2, v3, v4, v5}, Lcom/facebook/react/fabric/FabricUIManager;->invoke(JLjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    iget-object v1, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->this$0:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-static {v1}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->access$000(Lcom/facebook/react/fabric/events/FabricEventEmitter;)Lcom/facebook/react/fabric/FabricUIManager;

    move-result-object v1

    iget-wide v2, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventTarget:J

    invoke-virtual {v1, v2, v3}, Lcom/facebook/react/fabric/FabricUIManager;->releaseEventTarget(J)V

    .line 87
    :goto_0
    return-void

    .line 81
    :catch_0
    move-exception v0

    .line 82
    .local v0, "t":Ljava/lang/Throwable;
    :try_start_1
    invoke-static {}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->access$100()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Error sending event "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventName:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    iget-object v1, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->this$0:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-static {v1}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->access$000(Lcom/facebook/react/fabric/events/FabricEventEmitter;)Lcom/facebook/react/fabric/FabricUIManager;

    move-result-object v1

    iget-wide v2, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventTarget:J

    invoke-virtual {v1, v2, v3}, Lcom/facebook/react/fabric/FabricUIManager;->releaseEventTarget(J)V

    goto :goto_0

    .end local v0    # "t":Ljava/lang/Throwable;
    :catchall_0
    move-exception v1

    iget-object v2, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->this$0:Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-static {v2}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->access$000(Lcom/facebook/react/fabric/events/FabricEventEmitter;)Lcom/facebook/react/fabric/FabricUIManager;

    move-result-object v2

    iget-wide v4, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;->mEventTarget:J

    invoke-virtual {v2, v4, v5}, Lcom/facebook/react/fabric/FabricUIManager;->releaseEventTarget(J)V

    .line 86
    throw v1
.end method
