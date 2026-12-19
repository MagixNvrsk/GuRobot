.class public Lcom/facebook/react/fabric/events/FabricEventEmitter;
.super Ljava/lang/Object;
.source "FabricEventEmitter.java"

# interfaces
.implements Lcom/facebook/react/uimanager/events/RCTEventEmitter;
.implements Ljava/io/Closeable;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x5
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final mFabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

.field private final mScheduler:Lcom/facebook/react/fabric/Scheduler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 41
    const-class v0, Lcom/facebook/react/fabric/events/FabricEventEmitter;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/fabric/FabricUIManager;)V
    .locals 1
    .param p1, "context"    # Lcom/facebook/react/bridge/ReactApplicationContext;
    .param p2, "fabricUIManager"    # Lcom/facebook/react/fabric/FabricUIManager;

    .prologue
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    new-instance v0, Lcom/facebook/react/fabric/Scheduler;

    invoke-direct {v0, p1}, Lcom/facebook/react/fabric/Scheduler;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    iput-object v0, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->mScheduler:Lcom/facebook/react/fabric/Scheduler;

    .line 48
    iput-object p2, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->mFabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

    .line 49
    return-void
.end method

.method static synthetic access$000(Lcom/facebook/react/fabric/events/FabricEventEmitter;)Lcom/facebook/react/fabric/FabricUIManager;
    .locals 1
    .param p0, "x0"    # Lcom/facebook/react/fabric/events/FabricEventEmitter;

    .prologue
    .line 39
    iget-object v0, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->mFabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

    return-object v0
.end method

.method static synthetic access$100()Ljava/lang/String;
    .locals 1

    .prologue
    .line 39
    sget-object v0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method private getWritableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/bridge/WritableMap;
    .locals 1
    .param p1, "readableMap"    # Lcom/facebook/react/bridge/ReadableMap;

    .prologue
    .line 178
    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 179
    .local v0, "map":Lcom/facebook/react/bridge/WritableNativeMap;
    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/WritableNativeMap;->merge(Lcom/facebook/react/bridge/ReadableMap;)V

    .line 180
    return-object v0
.end method

.method private removeTouchesAtIndices(Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)Landroid/util/Pair;
    .locals 7
    .param p1, "touches"    # Lcom/facebook/react/bridge/WritableArray;
    .param p2, "indices"    # Lcom/facebook/react/bridge/WritableArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/WritableArray;",
            "Lcom/facebook/react/bridge/WritableArray;",
            ")",
            "Landroid/util/Pair",
            "<",
            "Lcom/facebook/react/bridge/WritableArray;",
            "Lcom/facebook/react/bridge/WritableArray;",
            ">;"
        }
    .end annotation

    .prologue
    .line 135
    new-instance v3, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v3}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    .line 138
    .local v3, "rippedOut":Lcom/facebook/react/bridge/WritableArray;
    new-instance v5, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v5}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    .line 139
    .local v5, "tempTouches":Lcom/facebook/react/bridge/WritableArray;
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 140
    .local v4, "rippedOutIndices":Ljava/util/Set;, "Ljava/util/Set<Ljava/lang/Integer;>;"
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/WritableArray;->size()I

    move-result v6

    if-ge v0, v6, :cond_0

    .line 141
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/WritableArray;->getInt(I)I

    move-result v1

    .line 142
    .local v1, "index":I
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/WritableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v6

    invoke-direct {p0, v6}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->getWritableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    invoke-interface {v3, v6}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/WritableMap;)V

    .line 143
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v4, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 140
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 145
    .end local v1    # "index":I
    :cond_0
    const/4 v2, 0x0

    .local v2, "j":I
    :goto_1
    invoke-interface {p1}, Lcom/facebook/react/bridge/WritableArray;->size()I

    move-result v6

    if-ge v2, v6, :cond_2

    .line 146
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v4, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    .line 147
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/WritableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v6

    invoke-direct {p0, v6}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->getWritableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    invoke-interface {v5, v6}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/WritableMap;)V

    .line 145
    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 151
    :cond_2
    new-instance v6, Landroid/util/Pair;

    invoke-direct {v6, v3, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v6
.end method

.method private touchSubsequence(Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)Landroid/util/Pair;
    .locals 3
    .param p1, "touches"    # Lcom/facebook/react/bridge/WritableArray;
    .param p2, "changedIndices"    # Lcom/facebook/react/bridge/WritableArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/WritableArray;",
            "Lcom/facebook/react/bridge/WritableArray;",
            ")",
            "Landroid/util/Pair",
            "<",
            "Lcom/facebook/react/bridge/WritableArray;",
            "Lcom/facebook/react/bridge/WritableArray;",
            ">;"
        }
    .end annotation

    .prologue
    .line 164
    new-instance v1, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    .line 165
    .local v1, "result":Lcom/facebook/react/bridge/WritableArray;
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/WritableArray;->size()I

    move-result v2

    if-ge v0, v2, :cond_0

    .line 166
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/WritableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->getWritableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/WritableMap;)V

    .line 165
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 168
    :cond_0
    new-instance v2, Landroid/util/Pair;

    invoke-direct {v2, v1, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2
.end method


# virtual methods
.method public close()V
    .locals 1

    .prologue
    .line 63
    iget-object v0, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->mScheduler:Lcom/facebook/react/fabric/Scheduler;

    invoke-virtual {v0}, Lcom/facebook/react/fabric/Scheduler;->shutdown()V

    .line 64
    return-void
.end method

.method public receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 8
    .param p1, "reactTag"    # I
    .param p2, "eventName"    # Ljava/lang/String;
    .param p3, "params"    # Lcom/facebook/react/bridge/WritableMap;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 54
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->mFabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {v0, p1}, Lcom/facebook/react/fabric/FabricUIManager;->createEventTarget(I)J

    move-result-wide v2

    .line 55
    .local v2, "eventTarget":J
    iget-object v7, p0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->mScheduler:Lcom/facebook/react/fabric/Scheduler;

    new-instance v0, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;

    move-object v1, p0

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/facebook/react/fabric/events/FabricEventEmitter$FabricUIManagerWork;-><init>(Lcom/facebook/react/fabric/events/FabricEventEmitter;JLjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v7, v0}, Lcom/facebook/react/fabric/Scheduler;->scheduleWork(Lcom/facebook/react/fabric/Work;)V
    :try_end_0
    .catch Lcom/facebook/react/uimanager/IllegalViewOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .end local v2    # "eventTarget":J
    :goto_0
    return-void

    .line 56
    :catch_0
    move-exception v6

    .line 57
    .local v6, "e":Lcom/facebook/react/uimanager/IllegalViewOperationException;
    sget-object v0, Lcom/facebook/react/fabric/events/FabricEventEmitter;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Unable to emmit event for tag "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_0
.end method

.method public receiveTouches(Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)V
    .locals 9
    .param p1, "eventTopLevelType"    # Ljava/lang/String;
    .param p2, "touches"    # Lcom/facebook/react/bridge/WritableArray;
    .param p3, "changedIndices"    # Lcom/facebook/react/bridge/WritableArray;

    .prologue
    .line 93
    const-string v7, "topTouchEnd"

    .line 94
    invoke-virtual {v7, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_0

    const-string v7, "topTouchCancel"

    .line 95
    invoke-virtual {v7, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 96
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->removeTouchesAtIndices(Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)Landroid/util/Pair;

    move-result-object v3

    .line 99
    .local v3, "result":Landroid/util/Pair;, "Landroid/util/Pair<Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;>;"
    :goto_0
    iget-object v0, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/WritableArray;

    .line 100
    .local v0, "changedTouches":Lcom/facebook/react/bridge/WritableArray;
    iget-object p2, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .end local p2    # "touches":Lcom/facebook/react/bridge/WritableArray;
    check-cast p2, Lcom/facebook/react/bridge/WritableArray;

    .line 102
    .restart local p2    # "touches":Lcom/facebook/react/bridge/WritableArray;
    const/4 v1, 0x0

    .local v1, "jj":I
    :goto_1
    invoke-interface {v0}, Lcom/facebook/react/bridge/WritableArray;->size()I

    move-result v7

    if-ge v1, v7, :cond_3

    .line 103
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v7

    invoke-direct {p0, v7}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->getWritableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    .line 106
    .local v6, "touch":Lcom/facebook/react/bridge/WritableMap;
    const-string v7, "changedTouches"

    invoke-interface {v6, v7, v0}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;)V

    .line 107
    const-string v7, "touches"

    invoke-interface {v6, v7, p2}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;)V

    .line 108
    move-object v2, v6

    .line 109
    .local v2, "nativeEvent":Lcom/facebook/react/bridge/WritableMap;
    const/4 v4, 0x0

    .line 110
    .local v4, "rootNodeID":I
    const-string v7, "target"

    invoke-interface {v2, v7}, Lcom/facebook/react/bridge/WritableMap;->getInt(Ljava/lang/String;)I

    move-result v5

    .line 111
    .local v5, "target":I
    const/4 v7, 0x1

    if-ge v5, v7, :cond_2

    .line 112
    sget-object v7, Lcom/facebook/react/fabric/events/FabricEventEmitter;->TAG:Ljava/lang/String;

    const-string v8, "A view is reporting that a touch occurred on tag zero."

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    :goto_2
    invoke-virtual {p0, v4, p1, v6}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 102
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 97
    .end local v0    # "changedTouches":Lcom/facebook/react/bridge/WritableArray;
    .end local v1    # "jj":I
    .end local v2    # "nativeEvent":Lcom/facebook/react/bridge/WritableMap;
    .end local v3    # "result":Landroid/util/Pair;, "Landroid/util/Pair<Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;>;"
    .end local v4    # "rootNodeID":I
    .end local v5    # "target":I
    .end local v6    # "touch":Lcom/facebook/react/bridge/WritableMap;
    :cond_1
    invoke-direct {p0, p2, p3}, Lcom/facebook/react/fabric/events/FabricEventEmitter;->touchSubsequence(Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)Landroid/util/Pair;

    move-result-object v3

    goto :goto_0

    .line 114
    .restart local v0    # "changedTouches":Lcom/facebook/react/bridge/WritableArray;
    .restart local v1    # "jj":I
    .restart local v2    # "nativeEvent":Lcom/facebook/react/bridge/WritableMap;
    .restart local v3    # "result":Landroid/util/Pair;, "Landroid/util/Pair<Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;>;"
    .restart local v4    # "rootNodeID":I
    .restart local v5    # "target":I
    .restart local v6    # "touch":Lcom/facebook/react/bridge/WritableMap;
    :cond_2
    move v4, v5

    goto :goto_2

    .line 118
    .end local v2    # "nativeEvent":Lcom/facebook/react/bridge/WritableMap;
    .end local v4    # "rootNodeID":I
    .end local v5    # "target":I
    .end local v6    # "touch":Lcom/facebook/react/bridge/WritableMap;
    :cond_3
    return-void
.end method
