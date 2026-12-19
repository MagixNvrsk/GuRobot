.class public abstract Lcom/facebook/react/devsupport/BundleDeltaClient;
.super Ljava/lang/Object;
.source "BundleDeltaClient.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaNativeClient;,
        Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;,
        Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    }
.end annotation


# static fields
.field private static final METRO_DELTA_ID_HEADER:Ljava/lang/String; = "X-Metro-Delta-ID"


# instance fields
.field private mDeltaId:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static create(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Lcom/facebook/react/devsupport/BundleDeltaClient;
    .locals 3
    .param p0, "type"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    const/4 v1, 0x0

    .line 42
    sget-object v0, Lcom/facebook/react/devsupport/BundleDeltaClient$1;->$SwitchMap$com$facebook$react$devsupport$BundleDeltaClient$ClientType:[I

    invoke-virtual {p0}, Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;->ordinal()I

    move-result v2

    aget v0, v0, v2

    packed-switch v0, :pswitch_data_0

    move-object v0, v1

    .line 48
    :goto_0
    return-object v0

    .line 44
    :pswitch_0
    new-instance v0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;

    invoke-direct {v0, v1}, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;-><init>(Lcom/facebook/react/devsupport/BundleDeltaClient$1;)V

    goto :goto_0

    .line 46
    :pswitch_1
    new-instance v0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaNativeClient;

    invoke-direct {v0, v1}, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaNativeClient;-><init>(Lcom/facebook/react/devsupport/BundleDeltaClient$1;)V

    goto :goto_0

    .line 42
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method static isDeltaUrl(Ljava/lang/String;)Z
    .locals 2
    .param p0, "bundleUrl"    # Ljava/lang/String;

    .prologue
    .line 37
    const-string v0, ".delta?"

    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method


# virtual methods
.method public abstract canHandle(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Z
.end method

.method public final extendUrlForDelta(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .param p1, "bundleURL"    # Ljava/lang/String;

    .prologue
    .line 58
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient;->mDeltaId:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "&deltaBundleId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/devsupport/BundleDeltaClient;->mDeltaId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .end local p1    # "bundleURL":Ljava/lang/String;
    :cond_0
    return-object p1
.end method

.method public processDelta(Lokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;)Landroid/util/Pair;
    .locals 1
    .param p1, "headers"    # Lokhttp3/Headers;
    .param p2, "body"    # Lokio/BufferedSource;
    .param p3, "outputFile"    # Ljava/io/File;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/Headers;",
            "Lokio/BufferedSource;",
            "Ljava/io/File;",
            ")",
            "Landroid/util/Pair",
            "<",
            "Ljava/lang/Boolean;",
            "Lcom/facebook/react/bridge/NativeDeltaClient;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 70
    const-string v0, "X-Metro-Delta-ID"

    invoke-virtual {p1, v0}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient;->mDeltaId:Ljava/lang/String;

    .line 71
    invoke-virtual {p0, p2, p3}, Lcom/facebook/react/devsupport/BundleDeltaClient;->processDelta(Lokio/BufferedSource;Ljava/io/File;)Landroid/util/Pair;

    move-result-object v0

    return-object v0
.end method

.method protected abstract processDelta(Lokio/BufferedSource;Ljava/io/File;)Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/BufferedSource;",
            "Ljava/io/File;",
            ")",
            "Landroid/util/Pair",
            "<",
            "Ljava/lang/Boolean;",
            "Lcom/facebook/react/bridge/NativeDeltaClient;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public reset()V
    .locals 1

    .prologue
    .line 62
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient;->mDeltaId:Ljava/lang/String;

    .line 63
    return-void
.end method
