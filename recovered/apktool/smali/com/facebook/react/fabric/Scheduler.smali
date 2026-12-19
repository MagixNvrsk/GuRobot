.class public Lcom/facebook/react/fabric/Scheduler;
.super Ljava/lang/Object;
.source "Scheduler.java"


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final mExecutor:Ljava/util/concurrent/ExecutorService;

.field private final mReactContext:Lcom/facebook/react/bridge/ReactContext;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 28
    const-class v0, Lcom/facebook/react/fabric/Scheduler;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/fabric/Scheduler;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 8
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactContext;

    .prologue
    const/4 v2, 0x1

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    new-instance v1, Ljava/util/concurrent/ThreadPoolExecutor;

    const-wide/16 v4, 0x0

    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v7, Ljava/util/concurrent/LinkedBlockingDeque;

    invoke-direct {v7}, Ljava/util/concurrent/LinkedBlockingDeque;-><init>()V

    move v3, v2

    invoke-direct/range {v1 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    iput-object v1, p0, Lcom/facebook/react/fabric/Scheduler;->mExecutor:Ljava/util/concurrent/ExecutorService;

    .line 34
    iput-object p1, p0, Lcom/facebook/react/fabric/Scheduler;->mReactContext:Lcom/facebook/react/bridge/ReactContext;

    .line 35
    return-void
.end method

.method static synthetic access$000()Ljava/lang/String;
    .locals 1

    .prologue
    .line 26
    sget-object v0, Lcom/facebook/react/fabric/Scheduler;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$100(Lcom/facebook/react/fabric/Scheduler;)Lcom/facebook/react/bridge/ReactContext;
    .locals 1
    .param p0, "x0"    # Lcom/facebook/react/fabric/Scheduler;

    .prologue
    .line 26
    iget-object v0, p0, Lcom/facebook/react/fabric/Scheduler;->mReactContext:Lcom/facebook/react/bridge/ReactContext;

    return-object v0
.end method


# virtual methods
.method public flushSerial(Lcom/facebook/react/fabric/Work;)V
    .locals 0
    .param p1, "work"    # Lcom/facebook/react/fabric/Work;

    .prologue
    .line 81
    return-void
.end method

.method public flushSync(Lcom/facebook/react/fabric/Work;)V
    .locals 0
    .param p1, "work"    # Lcom/facebook/react/fabric/Work;

    .prologue
    .line 76
    return-void
.end method

.method public scheduleSerial(Lcom/facebook/react/fabric/Work;)V
    .locals 0
    .param p1, "work"    # Lcom/facebook/react/fabric/Work;

    .prologue
    .line 86
    return-void
.end method

.method public scheduleWork(Lcom/facebook/react/fabric/Work;)V
    .locals 3
    .param p1, "work"    # Lcom/facebook/react/fabric/Work;

    .prologue
    .line 50
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/fabric/Scheduler;->mExecutor:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lcom/facebook/react/fabric/Scheduler$1;

    invoke-direct {v2, p0, p1}, Lcom/facebook/react/fabric/Scheduler$1;-><init>(Lcom/facebook/react/fabric/Scheduler;Lcom/facebook/react/fabric/Work;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    :goto_0
    return-void

    .line 66
    :catch_0
    move-exception v0

    .line 69
    .local v0, "ex":Ljava/util/concurrent/RejectedExecutionException;
    sget-object v1, Lcom/facebook/react/fabric/Scheduler;->TAG:Ljava/lang/String;

    const-string v2, "Unable to schedule task."

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method public shutdown()V
    .locals 1

    .prologue
    .line 93
    iget-object v0, p0, Lcom/facebook/react/fabric/Scheduler;->mExecutor:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 94
    return-void
.end method
