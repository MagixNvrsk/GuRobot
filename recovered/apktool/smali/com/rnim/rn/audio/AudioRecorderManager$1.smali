.class Lcom/rnim/rn/audio/AudioRecorderManager$1;
.super Ljava/util/TimerTask;
.source "AudioRecorderManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/rnim/rn/audio/AudioRecorderManager;->startTimer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/rnim/rn/audio/AudioRecorderManager;


# direct methods
.method constructor <init>(Lcom/rnim/rn/audio/AudioRecorderManager;)V
    .locals 0
    .param p1, "this$0"    # Lcom/rnim/rn/audio/AudioRecorderManager;

    .prologue
    .line 312
    iput-object p1, p0, Lcom/rnim/rn/audio/AudioRecorderManager$1;->this$0:Lcom/rnim/rn/audio/AudioRecorderManager;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 315
    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager$1;->this$0:Lcom/rnim/rn/audio/AudioRecorderManager;

    invoke-static {v1}, Lcom/rnim/rn/audio/AudioRecorderManager;->access$000(Lcom/rnim/rn/audio/AudioRecorderManager;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 316
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 317
    .local v0, "body":Lcom/facebook/react/bridge/WritableMap;
    const-string v1, "currentTime"

    iget-object v2, p0, Lcom/rnim/rn/audio/AudioRecorderManager$1;->this$0:Lcom/rnim/rn/audio/AudioRecorderManager;

    invoke-static {v2}, Lcom/rnim/rn/audio/AudioRecorderManager;->access$100(Lcom/rnim/rn/audio/AudioRecorderManager;)Lcom/rnim/rn/audio/StopWatch;

    move-result-object v2

    invoke-virtual {v2}, Lcom/rnim/rn/audio/StopWatch;->getTimeSeconds()F

    move-result v2

    float-to-double v2, v2

    invoke-interface {v0, v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 318
    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager$1;->this$0:Lcom/rnim/rn/audio/AudioRecorderManager;

    const-string v2, "recordingProgress"

    invoke-static {v1, v2, v0}, Lcom/rnim/rn/audio/AudioRecorderManager;->access$200(Lcom/rnim/rn/audio/AudioRecorderManager;Ljava/lang/String;Ljava/lang/Object;)V

    .line 320
    .end local v0    # "body":Lcom/facebook/react/bridge/WritableMap;
    :cond_0
    return-void
.end method
