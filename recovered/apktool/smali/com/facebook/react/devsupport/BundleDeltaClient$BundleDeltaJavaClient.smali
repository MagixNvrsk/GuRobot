.class Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;
.super Lcom/facebook/react/devsupport/BundleDeltaClient;
.source "BundleDeltaClient.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/devsupport/BundleDeltaClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "BundleDeltaJavaClient"
.end annotation


# instance fields
.field final mDeltaModules:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap",
            "<",
            "Ljava/lang/Number;",
            "[B>;"
        }
    .end annotation
.end field

.field final mPostModules:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap",
            "<",
            "Ljava/lang/Number;",
            "[B>;"
        }
    .end annotation
.end field

.field final mPreModules:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap",
            "<",
            "Ljava/lang/Number;",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 74
    invoke-direct {p0}, Lcom/facebook/react/devsupport/BundleDeltaClient;-><init>()V

    .line 76
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPreModules:Ljava/util/LinkedHashMap;

    .line 77
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mDeltaModules:Ljava/util/LinkedHashMap;

    .line 78
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPostModules:Ljava/util/LinkedHashMap;

    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/react/devsupport/BundleDeltaClient$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/facebook/react/devsupport/BundleDeltaClient$1;

    .prologue
    .line 74
    invoke-direct {p0}, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;-><init>()V

    return-void
.end method

.method private static patchDelta(Landroid/util/JsonReader;Ljava/util/LinkedHashMap;)I
    .locals 4
    .param p0, "jsonReader"    # Landroid/util/JsonReader;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/JsonReader;",
            "Ljava/util/LinkedHashMap",
            "<",
            "Ljava/lang/Number;",
            "[B>;)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 150
    .local p1, "map":Ljava/util/LinkedHashMap;, "Ljava/util/LinkedHashMap<Ljava/lang/Number;[B>;"
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 152
    const/4 v1, 0x0

    .line 153
    .local v1, "numModules":I
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 154
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 156
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    move-result v0

    .line 158
    .local v0, "moduleId":I
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    move-result-object v2

    sget-object v3, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    if-ne v2, v3, :cond_0

    .line 159
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 160
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/util/LinkedHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    :goto_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 166
    add-int/lit8 v1, v1, 0x1

    .line 167
    goto :goto_0

    .line 162
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->getBytes()[B

    move-result-object v3

    invoke-virtual {p1, v2, v3}, Ljava/util/LinkedHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 169
    .end local v0    # "moduleId":I
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 171
    return v1
.end method


# virtual methods
.method public canHandle(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Z
    .locals 1
    .param p1, "type"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;

    .prologue
    .line 82
    sget-object v0, Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;->DEV_SUPPORT:Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;

    if-ne p1, v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public declared-synchronized processDelta(Lokio/BufferedSource;Ljava/io/File;)Landroid/util/Pair;
    .locals 7
    .param p1, "body"    # Lokio/BufferedSource;
    .param p2, "outputFile"    # Ljava/io/File;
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

    .prologue
    .line 97
    monitor-enter p0

    :try_start_0
    new-instance v2, Landroid/util/JsonReader;

    new-instance v5, Ljava/io/InputStreamReader;

    invoke-interface {p1}, Lokio/BufferedSource;->inputStream()Ljava/io/InputStream;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v2, v5}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V

    .line 98
    .local v2, "jsonReader":Landroid/util/JsonReader;
    invoke-virtual {v2}, Landroid/util/JsonReader;->beginObject()V

    .line 99
    const/4 v4, 0x0

    .line 101
    .local v4, "numChangedModules":I
    :goto_0
    invoke-virtual {v2}, Landroid/util/JsonReader;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    .line 102
    invoke-virtual {v2}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    move-result-object v3

    .line 103
    .local v3, "name":Ljava/lang/String;
    const-string v5, "pre"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 104
    iget-object v5, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPreModules:Ljava/util/LinkedHashMap;

    invoke-static {v2, v5}, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->patchDelta(Landroid/util/JsonReader;Ljava/util/LinkedHashMap;)I

    move-result v5

    add-int/2addr v4, v5

    goto :goto_0

    .line 105
    :cond_0
    const-string v5, "post"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 106
    iget-object v5, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPostModules:Ljava/util/LinkedHashMap;

    invoke-static {v2, v5}, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->patchDelta(Landroid/util/JsonReader;Ljava/util/LinkedHashMap;)I

    move-result v5

    add-int/2addr v4, v5

    goto :goto_0

    .line 107
    :cond_1
    const-string v5, "delta"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 108
    iget-object v5, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mDeltaModules:Ljava/util/LinkedHashMap;

    invoke-static {v2, v5}, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->patchDelta(Landroid/util/JsonReader;Ljava/util/LinkedHashMap;)I

    move-result v5

    add-int/2addr v4, v5

    goto :goto_0

    .line 110
    :cond_2
    invoke-virtual {v2}, Landroid/util/JsonReader;->skipValue()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 97
    .end local v2    # "jsonReader":Landroid/util/JsonReader;
    .end local v3    # "name":Ljava/lang/String;
    .end local v4    # "numChangedModules":I
    :catchall_0
    move-exception v5

    monitor-exit p0

    throw v5

    .line 114
    .restart local v2    # "jsonReader":Landroid/util/JsonReader;
    .restart local v4    # "numChangedModules":I
    :cond_3
    :try_start_1
    invoke-virtual {v2}, Landroid/util/JsonReader;->endObject()V

    .line 115
    invoke-virtual {v2}, Landroid/util/JsonReader;->close()V

    .line 117
    if-nez v4, :cond_4

    .line 120
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v6, 0x0

    invoke-static {v5, v6}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-result-object v5

    .line 145
    :goto_1
    monitor-exit p0

    return-object v5

    .line 123
    :cond_4
    :try_start_2
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 126
    .local v1, "fileOutputStream":Ljava/io/FileOutputStream;
    :try_start_3
    iget-object v5, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPreModules:Ljava/util/LinkedHashMap;

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    .line 127
    .local v0, "code":[B
    invoke-virtual {v1, v0}, Ljava/io/FileOutputStream;->write([B)V

    .line 128
    const/16 v6, 0xa

    invoke-virtual {v1, v6}, Ljava/io/FileOutputStream;->write(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    .line 141
    .end local v0    # "code":[B
    :catchall_1
    move-exception v5

    :try_start_4
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->flush()V

    .line 142
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    .line 143
    throw v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 131
    :cond_5
    :try_start_5
    iget-object v5, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mDeltaModules:Ljava/util/LinkedHashMap;

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    .line 132
    .restart local v0    # "code":[B
    invoke-virtual {v1, v0}, Ljava/io/FileOutputStream;->write([B)V

    .line 133
    const/16 v6, 0xa

    invoke-virtual {v1, v6}, Ljava/io/FileOutputStream;->write(I)V

    goto :goto_3

    .line 136
    .end local v0    # "code":[B
    :cond_6
    iget-object v5, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPostModules:Ljava/util/LinkedHashMap;

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    .line 137
    .restart local v0    # "code":[B
    invoke-virtual {v1, v0}, Ljava/io/FileOutputStream;->write([B)V

    .line 138
    const/16 v6, 0xa

    invoke-virtual {v1, v6}, Ljava/io/FileOutputStream;->write(I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_4

    .line 141
    .end local v0    # "code":[B
    :cond_7
    :try_start_6
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->flush()V

    .line 142
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    .line 145
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v6, 0x0

    invoke-static {v5, v6}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    move-result-object v5

    goto :goto_1
.end method

.method public reset()V
    .locals 1

    .prologue
    .line 86
    invoke-super {p0}, Lcom/facebook/react/devsupport/BundleDeltaClient;->reset()V

    .line 87
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mDeltaModules:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 88
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPreModules:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 89
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDeltaClient$BundleDeltaJavaClient;->mPostModules:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 90
    return-void
.end method
