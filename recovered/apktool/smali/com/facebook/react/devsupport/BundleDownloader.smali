.class public Lcom/facebook/react/devsupport/BundleDownloader;
.super Ljava/lang/Object;
.source "BundleDownloader.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;
    }
.end annotation


# static fields
.field private static final FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER:I = -0x2

.field private static final TAG:Ljava/lang/String; = "BundleDownloader"


# instance fields
.field private mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

.field private final mClient:Lokhttp3/OkHttpClient;

.field private mDownloadBundleFromURLCall:Lokhttp3/Call;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lokhttp3/OkHttpClient;)V
    .locals 0
    .param p1, "client"    # Lokhttp3/OkHttpClient;

    .prologue
    .line 102
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 103
    iput-object p1, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mClient:Lokhttp3/OkHttpClient;

    .line 104
    return-void
.end method

.method static synthetic access$000(Lcom/facebook/react/devsupport/BundleDownloader;)Lokhttp3/Call;
    .locals 1
    .param p0, "x0"    # Lcom/facebook/react/devsupport/BundleDownloader;

    .prologue
    .line 37
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mDownloadBundleFromURLCall:Lokhttp3/Call;

    return-object v0
.end method

.method static synthetic access$002(Lcom/facebook/react/devsupport/BundleDownloader;Lokhttp3/Call;)Lokhttp3/Call;
    .locals 0
    .param p0, "x0"    # Lcom/facebook/react/devsupport/BundleDownloader;
    .param p1, "x1"    # Lokhttp3/Call;

    .prologue
    .line 37
    iput-object p1, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mDownloadBundleFromURLCall:Lokhttp3/Call;

    return-object p1
.end method

.method static synthetic access$100(Lcom/facebook/react/devsupport/BundleDownloader;Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V
    .locals 0
    .param p0, "x0"    # Lcom/facebook/react/devsupport/BundleDownloader;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Lokhttp3/Response;
    .param p3, "x3"    # Ljava/lang/String;
    .param p4, "x4"    # Ljava/io/File;
    .param p5, "x5"    # Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;
    .param p6, "x6"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    .param p7, "x7"    # Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 37
    invoke-direct/range {p0 .. p7}, Lcom/facebook/react/devsupport/BundleDownloader;->processMultipartResponse(Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V

    return-void
.end method

.method static synthetic access$200(Lcom/facebook/react/devsupport/BundleDownloader;Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V
    .locals 0
    .param p0, "x0"    # Lcom/facebook/react/devsupport/BundleDownloader;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # I
    .param p3, "x3"    # Lokhttp3/Headers;
    .param p4, "x4"    # Lokio/BufferedSource;
    .param p5, "x5"    # Ljava/io/File;
    .param p6, "x6"    # Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;
    .param p7, "x7"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    .param p8, "x8"    # Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 37
    invoke-direct/range {p0 .. p8}, Lcom/facebook/react/devsupport/BundleDownloader;->processBundleResult(Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V

    return-void
.end method

.method private formatBundleUrl(Ljava/lang/String;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Ljava/lang/String;
    .locals 1
    .param p1, "bundleURL"    # Ljava/lang/String;
    .param p2, "clientType"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;

    .prologue
    .line 179
    invoke-static {p1}, Lcom/facebook/react/devsupport/BundleDeltaClient;->isDeltaUrl(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    invoke-virtual {v0, p2}, Lcom/facebook/react/devsupport/BundleDeltaClient;->canHandle(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    .line 180
    invoke-virtual {v0, p1}, Lcom/facebook/react/devsupport/BundleDeltaClient;->extendUrlForDelta(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 179
    .end local p1    # "bundleURL":Ljava/lang/String;
    :cond_0
    return-object p1
.end method

.method private getBundleDeltaClient(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Lcom/facebook/react/devsupport/BundleDeltaClient;
    .locals 1
    .param p1, "clientType"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;

    .prologue
    .line 322
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    invoke-virtual {v0, p1}, Lcom/facebook/react/devsupport/BundleDeltaClient;->canHandle(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 323
    :cond_0
    invoke-static {p1}, Lcom/facebook/react/devsupport/BundleDeltaClient;->create(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Lcom/facebook/react/devsupport/BundleDeltaClient;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    .line 325
    :cond_1
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    return-object v0
.end method

.method private static populateBundleInfo(Ljava/lang/String;Lokhttp3/Headers;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;)V
    .locals 3
    .param p0, "url"    # Ljava/lang/String;
    .param p1, "headers"    # Lokhttp3/Headers;
    .param p2, "clientType"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    .param p3, "bundleInfo"    # Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;

    .prologue
    .line 344
    sget-object v2, Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;->NONE:Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;

    if-ne p2, v2, :cond_1

    const/4 v2, 0x0

    :goto_0
    invoke-static {p3, v2}, Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;->access$302(Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Ljava/lang/String;)Ljava/lang/String;

    .line 345
    invoke-static {p3, p0}, Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;->access$402(Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Ljava/lang/String;)Ljava/lang/String;

    .line 347
    const-string v2, "X-Metro-Files-Changed-Count"

    invoke-virtual {p1, v2}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 348
    .local v1, "filesChangedCountStr":Ljava/lang/String;
    if-eqz v1, :cond_0

    .line 350
    :try_start_0
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    invoke-static {p3, v2}, Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;->access$502(Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;I)I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 355
    :cond_0
    :goto_1
    return-void

    .line 344
    .end local v1    # "filesChangedCountStr":Ljava/lang/String;
    :cond_1
    invoke-virtual {p2}, Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;->name()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    .line 351
    .restart local v1    # "filesChangedCountStr":Ljava/lang/String;
    :catch_0
    move-exception v0

    .line 352
    .local v0, "e":Ljava/lang/NumberFormatException;
    const/4 v2, -0x2

    invoke-static {p3, v2}, Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;->access$502(Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;I)I

    goto :goto_1
.end method

.method private processBundleResult(Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V
    .locals 14
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "statusCode"    # I
    .param p3, "headers"    # Lokhttp3/Headers;
    .param p4, "body"    # Lokio/BufferedSource;
    .param p5, "outputFile"    # Ljava/io/File;
    .param p6, "bundleInfo"    # Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;
    .param p7, "clientType"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    .param p8, "callback"    # Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 274
    const/16 v11, 0xc8

    move/from16 v0, p2

    if-eq v0, v11, :cond_1

    .line 275
    invoke-interface/range {p4 .. p4}, Lokio/BufferedSource;->readUtf8()Ljava/lang/String;

    move-result-object v3

    .line 276
    .local v3, "bodyString":Ljava/lang/String;
    invoke-static {v3}, Lcom/facebook/react/common/DebugServerException;->parse(Ljava/lang/String;)Lcom/facebook/react/common/DebugServerException;

    move-result-object v5

    .line 277
    .local v5, "debugServerException":Lcom/facebook/react/common/DebugServerException;
    if-eqz v5, :cond_0

    .line 278
    move-object/from16 v0, p8

    invoke-interface {v0, v5}, Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;->onFailure(Ljava/lang/Exception;)V

    .line 319
    .end local v3    # "bodyString":Ljava/lang/String;
    .end local v5    # "debugServerException":Lcom/facebook/react/common/DebugServerException;
    :goto_0
    return-void

    .line 280
    .restart local v3    # "bodyString":Ljava/lang/String;
    .restart local v5    # "debugServerException":Lcom/facebook/react/common/DebugServerException;
    :cond_0
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 281
    .local v9, "sb":Ljava/lang/StringBuilder;
    const-string v11, "The development server returned response error code: "

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    move/from16 v0, p2

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, "\n\n"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, "URL: "

    .line 282
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, "\n\n"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, "Body:\n"

    .line 283
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    .line 284
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    new-instance v11, Lcom/facebook/react/common/DebugServerException;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-direct {v11, v12}, Lcom/facebook/react/common/DebugServerException;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, p8

    invoke-interface {v0, v11}, Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;->onFailure(Ljava/lang/Exception;)V

    goto :goto_0

    .line 290
    .end local v3    # "bodyString":Ljava/lang/String;
    .end local v5    # "debugServerException":Lcom/facebook/react/common/DebugServerException;
    .end local v9    # "sb":Ljava/lang/StringBuilder;
    :cond_1
    if-eqz p6, :cond_2

    .line 291
    move-object/from16 v0, p3

    move-object/from16 v1, p7

    move-object/from16 v2, p6

    invoke-static {p1, v0, v1, v2}, Lcom/facebook/react/devsupport/BundleDownloader;->populateBundleInfo(Ljava/lang/String;Lokhttp3/Headers;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;)V

    .line 294
    :cond_2
    new-instance v10, Ljava/io/File;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {p5 .. p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, ".tmp"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-direct {v10, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 297
    .local v10, "tmpFile":Ljava/io/File;
    const/4 v7, 0x0

    .line 299
    .local v7, "nativeDeltaClient":Lcom/facebook/react/bridge/NativeDeltaClient;
    invoke-static {p1}, Lcom/facebook/react/devsupport/BundleDeltaClient;->isDeltaUrl(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_3

    .line 301
    move-object/from16 v0, p7

    invoke-direct {p0, v0}, Lcom/facebook/react/devsupport/BundleDownloader;->getBundleDeltaClient(Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Lcom/facebook/react/devsupport/BundleDeltaClient;

    move-result-object v6

    .line 302
    .local v6, "deltaClient":Lcom/facebook/react/devsupport/BundleDeltaClient;
    invoke-static {v6}, Lcom/facebook/infer/annotation/Assertions;->assertNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    move-object/from16 v0, p3

    move-object/from16 v1, p4

    invoke-virtual {v6, v0, v1, v10}, Lcom/facebook/react/devsupport/BundleDeltaClient;->processDelta(Lokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;)Landroid/util/Pair;

    move-result-object v8

    .line 304
    .local v8, "result":Landroid/util/Pair;, "Landroid/util/Pair<Ljava/lang/Boolean;Lcom/facebook/react/bridge/NativeDeltaClient;>;"
    iget-object v11, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    .line 305
    .local v4, "bundleWritten":Z
    iget-object v7, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    .end local v7    # "nativeDeltaClient":Lcom/facebook/react/bridge/NativeDeltaClient;
    check-cast v7, Lcom/facebook/react/bridge/NativeDeltaClient;

    .line 311
    .end local v6    # "deltaClient":Lcom/facebook/react/devsupport/BundleDeltaClient;
    .end local v8    # "result":Landroid/util/Pair;, "Landroid/util/Pair<Ljava/lang/Boolean;Lcom/facebook/react/bridge/NativeDeltaClient;>;"
    .restart local v7    # "nativeDeltaClient":Lcom/facebook/react/bridge/NativeDeltaClient;
    :goto_1
    if-eqz v4, :cond_4

    .line 313
    move-object/from16 v0, p5

    invoke-virtual {v10, v0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v11

    if-nez v11, :cond_4

    .line 314
    new-instance v11, Ljava/io/IOException;

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "Couldn\'t rename "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v12

    const-string v13, " to "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    move-object/from16 v0, p5

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-direct {v11, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v11

    .line 307
    .end local v4    # "bundleWritten":Z
    :cond_3
    const/4 v11, 0x0

    iput-object v11, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mBundleDeltaClient:Lcom/facebook/react/devsupport/BundleDeltaClient;

    .line 308
    move-object/from16 v0, p4

    invoke-static {v0, v10}, Lcom/facebook/react/devsupport/BundleDownloader;->storePlainJSInFile(Lokio/BufferedSource;Ljava/io/File;)Z

    move-result v4

    .restart local v4    # "bundleWritten":Z
    goto :goto_1

    .line 318
    :cond_4
    move-object/from16 v0, p8

    invoke-interface {v0, v7}, Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;->onSuccess(Lcom/facebook/react/bridge/NativeDeltaClient;)V

    goto/16 :goto_0
.end method

.method private processMultipartResponse(Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V
    .locals 11
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "response"    # Lokhttp3/Response;
    .param p3, "boundary"    # Ljava/lang/String;
    .param p4, "outputFile"    # Ljava/io/File;
    .param p5, "bundleInfo"    # Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p6, "clientType"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;
    .param p7, "callback"    # Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 194
    new-instance v9, Lcom/facebook/react/devsupport/MultipartStreamReader;

    .line 195
    invoke-virtual {p2}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object v1

    invoke-direct {v9, v1, p3}, Lcom/facebook/react/devsupport/MultipartStreamReader;-><init>(Lokio/BufferedSource;Ljava/lang/String;)V

    .line 196
    .local v9, "bodyReader":Lcom/facebook/react/devsupport/MultipartStreamReader;
    new-instance v1, Lcom/facebook/react/devsupport/BundleDownloader$2;

    move-object v2, p0

    move-object v3, p2

    move-object v4, p1

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    invoke-direct/range {v1 .. v8}, Lcom/facebook/react/devsupport/BundleDownloader$2;-><init>(Lcom/facebook/react/devsupport/BundleDownloader;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V

    .line 197
    invoke-virtual {v9, v1}, Lcom/facebook/react/devsupport/MultipartStreamReader;->readAllParts(Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)Z

    move-result v10

    .line 251
    .local v10, "completed":Z
    if-nez v10, :cond_0

    .line 252
    new-instance v1, Lcom/facebook/react/common/DebugServerException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Error while reading multipart response.\n\nResponse code: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 255
    invoke-virtual {p2}, Lokhttp3/Response;->code()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n\nURL: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 258
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n\n"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/facebook/react/common/DebugServerException;-><init>(Ljava/lang/String;)V

    .line 252
    move-object/from16 v0, p7

    invoke-interface {v0, v1}, Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;->onFailure(Ljava/lang/Exception;)V

    .line 261
    :cond_0
    return-void
.end method

.method private static storePlainJSInFile(Lokio/BufferedSource;Ljava/io/File;)Z
    .locals 2
    .param p0, "body"    # Lokio/BufferedSource;
    .param p1, "outputFile"    # Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 330
    const/4 v0, 0x0

    .line 332
    .local v0, "output":Lokio/Sink;
    :try_start_0
    invoke-static {p1}, Lokio/Okio;->sink(Ljava/io/File;)Lokio/Sink;

    move-result-object v0

    .line 333
    invoke-interface {p0, v0}, Lokio/BufferedSource;->readAll(Lokio/Sink;)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 335
    if-eqz v0, :cond_0

    .line 336
    invoke-interface {v0}, Lokio/Sink;->close()V

    .line 340
    :cond_0
    const/4 v1, 0x1

    return v1

    .line 335
    :catchall_0
    move-exception v1

    if-eqz v0, :cond_1

    .line 336
    invoke-interface {v0}, Lokio/Sink;->close()V

    .line 338
    :cond_1
    throw v1
.end method


# virtual methods
.method public downloadBundleFromURL(Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;Ljava/io/File;Ljava/lang/String;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)V
    .locals 8
    .param p1, "callback"    # Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;
    .param p2, "outputFile"    # Ljava/io/File;
    .param p3, "bundleURL"    # Ljava/lang/String;
    .param p4, "bundleInfo"    # Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p5, "clientType"    # Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;

    .prologue
    .line 113
    new-instance v0, Lokhttp3/Request$Builder;

    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 115
    invoke-direct {p0, p3, p5}, Lcom/facebook/react/devsupport/BundleDownloader;->formatBundleUrl(Ljava/lang/String;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v0

    .line 121
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v6

    .line 122
    .local v6, "request":Lokhttp3/Request;
    iget-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mClient:Lokhttp3/OkHttpClient;

    invoke-virtual {v0, v6}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v0

    invoke-static {v0}, Lcom/facebook/infer/annotation/Assertions;->assertNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lokhttp3/Call;

    iput-object v0, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mDownloadBundleFromURLCall:Lokhttp3/Call;

    .line 123
    iget-object v7, p0, Lcom/facebook/react/devsupport/BundleDownloader;->mDownloadBundleFromURLCall:Lokhttp3/Call;

    new-instance v0, Lcom/facebook/react/devsupport/BundleDownloader$1;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/facebook/react/devsupport/BundleDownloader$1;-><init>(Lcom/facebook/react/devsupport/BundleDownloader;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/BundleDeltaClient$ClientType;)V

    invoke-interface {v7, v0}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    .line 176
    return-void
.end method
