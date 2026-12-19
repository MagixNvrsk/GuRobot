.class public Lcom/rnfs/Downloader;
.super Landroid/os/AsyncTask;
.source "Downloader.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask",
        "<",
        "Lcom/rnfs/DownloadParams;",
        "[J",
        "Lcom/rnfs/DownloadResult;",
        ">;"
    }
.end annotation


# instance fields
.field private mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private mParam:Lcom/rnfs/DownloadParams;

.field res:Lcom/rnfs/DownloadResult;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 22
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 24
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/rnfs/Downloader;->mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method static synthetic access$000(Lcom/rnfs/Downloader;)Lcom/rnfs/DownloadParams;
    .locals 1
    .param p0, "x0"    # Lcom/rnfs/Downloader;

    .prologue
    .line 22
    iget-object v0, p0, Lcom/rnfs/Downloader;->mParam:Lcom/rnfs/DownloadParams;

    return-object v0
.end method

.method static synthetic access$100(Lcom/rnfs/Downloader;Lcom/rnfs/DownloadParams;Lcom/rnfs/DownloadResult;)V
    .locals 0
    .param p0, "x0"    # Lcom/rnfs/Downloader;
    .param p1, "x1"    # Lcom/rnfs/DownloadParams;
    .param p2, "x2"    # Lcom/rnfs/DownloadResult;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 22
    invoke-direct {p0, p1, p2}, Lcom/rnfs/Downloader;->download(Lcom/rnfs/DownloadParams;Lcom/rnfs/DownloadResult;)V

    return-void
.end method

.method private download(Lcom/rnfs/DownloadParams;Lcom/rnfs/DownloadResult;)V
    .locals 34
    .param p1, "param"    # Lcom/rnfs/DownloadParams;
    .param p2, "res"    # Lcom/rnfs/DownloadResult;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 47
    const/4 v11, 0x0

    .line 48
    .local v11, "input":Ljava/io/InputStream;
    const/16 v20, 0x0

    .line 49
    .local v20, "output":Ljava/io/OutputStream;
    const/4 v4, 0x0

    .line 52
    .local v4, "connection":Ljava/net/HttpURLConnection;
    :try_start_0
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/DownloadParams;->src:Ljava/net/URL;

    move-object/from16 v30, v0

    invoke-virtual/range {v30 .. v30}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v30

    move-object/from16 v0, v30

    check-cast v0, Ljava/net/HttpURLConnection;

    move-object v4, v0

    .line 54
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/DownloadParams;->headers:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v30, v0

    invoke-interface/range {v30 .. v30}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v14

    .line 56
    .local v14, "iterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    :goto_0
    invoke-interface {v14}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v30

    if-eqz v30, :cond_3

    .line 57
    invoke-interface {v14}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v15

    .line 58
    .local v15, "key":Ljava/lang/String;
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/DownloadParams;->headers:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v30, v0

    move-object/from16 v0, v30

    invoke-interface {v0, v15}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v28

    .line 59
    .local v28, "value":Ljava/lang/String;
    move-object/from16 v0, v28

    invoke-virtual {v4, v15, v0}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 138
    .end local v14    # "iterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    .end local v15    # "key":Ljava/lang/String;
    .end local v28    # "value":Ljava/lang/String;
    :catchall_0
    move-exception v30

    :goto_1
    if-eqz v20, :cond_0

    invoke-virtual/range {v20 .. v20}, Ljava/io/OutputStream;->close()V

    .line 139
    :cond_0
    if-eqz v11, :cond_1

    invoke-virtual {v11}, Ljava/io/InputStream;->close()V

    .line 140
    :cond_1
    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 141
    :cond_2
    throw v30

    .line 62
    .restart local v14    # "iterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    :cond_3
    :try_start_1
    move-object/from16 v0, p1

    iget v0, v0, Lcom/rnfs/DownloadParams;->connectionTimeout:I

    move/from16 v30, v0

    move/from16 v0, v30

    invoke-virtual {v4, v0}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 63
    move-object/from16 v0, p1

    iget v0, v0, Lcom/rnfs/DownloadParams;->readTimeout:I

    move/from16 v30, v0

    move/from16 v0, v30

    invoke-virtual {v4, v0}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 64
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->connect()V

    .line 66
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v25

    .line 67
    .local v25, "statusCode":I
    move-object/from16 v0, p0

    invoke-direct {v0, v4}, Lcom/rnfs/Downloader;->getContentLength(Ljava/net/HttpURLConnection;)J

    move-result-wide v18

    .line 69
    .local v18, "lengthOfFile":J
    const/16 v30, 0xc8

    move/from16 v0, v25

    move/from16 v1, v30

    if-eq v0, v1, :cond_7

    const/16 v30, 0x12d

    move/from16 v0, v25

    move/from16 v1, v30

    if-eq v0, v1, :cond_4

    const/16 v30, 0x12e

    move/from16 v0, v25

    move/from16 v1, v30

    if-eq v0, v1, :cond_4

    const/16 v30, 0x133

    move/from16 v0, v25

    move/from16 v1, v30

    if-eq v0, v1, :cond_4

    const/16 v30, 0x134

    move/from16 v0, v25

    move/from16 v1, v30

    if-ne v0, v1, :cond_7

    :cond_4
    const/4 v13, 0x1

    .line 79
    .local v13, "isRedirect":Z
    :goto_2
    if-eqz v13, :cond_5

    .line 80
    const-string v30, "Location"

    move-object/from16 v0, v30

    invoke-virtual {v4, v0}, Ljava/net/HttpURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v24

    .line 81
    .local v24, "redirectURL":Ljava/lang/String;
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 83
    new-instance v30, Ljava/net/URL;

    move-object/from16 v0, v30

    move-object/from16 v1, v24

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {v30 .. v30}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v30

    move-object/from16 v0, v30

    check-cast v0, Ljava/net/HttpURLConnection;

    move-object v4, v0

    .line 84
    const/16 v30, 0x1388

    move/from16 v0, v30

    invoke-virtual {v4, v0}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 85
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->connect()V

    .line 87
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v25

    .line 88
    move-object/from16 v0, p0

    invoke-direct {v0, v4}, Lcom/rnfs/Downloader;->getContentLength(Ljava/net/HttpURLConnection;)J

    move-result-wide v18

    .line 90
    .end local v24    # "redirectURL":Ljava/lang/String;
    :cond_5
    const/16 v30, 0xc8

    move/from16 v0, v25

    move/from16 v1, v30

    if-lt v0, v1, :cond_e

    const/16 v30, 0x12c

    move/from16 v0, v25

    move/from16 v1, v30

    if-ge v0, v1, :cond_e

    .line 91
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v9

    .line 93
    .local v9, "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 95
    .local v10, "headersFlat":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    invoke-interface {v9}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v30

    invoke-interface/range {v30 .. v30}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v31

    :cond_6
    :goto_3
    invoke-interface/range {v31 .. v31}, Ljava/util/Iterator;->hasNext()Z

    move-result v30

    if-eqz v30, :cond_8

    invoke-interface/range {v31 .. v31}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    .line 96
    .local v7, "entry":Ljava/util/Map$Entry;, "Ljava/util/Map$Entry<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 97
    .local v8, "headerKey":Ljava/lang/String;
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v30

    check-cast v30, Ljava/util/List;

    const/16 v32, 0x0

    move-object/from16 v0, v30

    move/from16 v1, v32

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Ljava/lang/String;

    .line 99
    .local v29, "valueKey":Ljava/lang/String;
    if-eqz v8, :cond_6

    if-eqz v29, :cond_6

    .line 100
    move-object/from16 v0, v29

    invoke-interface {v10, v8, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 69
    .end local v7    # "entry":Ljava/util/Map$Entry;, "Ljava/util/Map$Entry<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .end local v8    # "headerKey":Ljava/lang/String;
    .end local v9    # "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .end local v10    # "headersFlat":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    .end local v13    # "isRedirect":Z
    .end local v29    # "valueKey":Ljava/lang/String;
    :cond_7
    const/4 v13, 0x0

    goto/16 :goto_2

    .line 104
    .restart local v9    # "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .restart local v10    # "headersFlat":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    .restart local v13    # "isRedirect":Z
    :cond_8
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Downloader;->mParam:Lcom/rnfs/DownloadParams;

    move-object/from16 v30, v0

    move-object/from16 v0, v30

    iget-object v0, v0, Lcom/rnfs/DownloadParams;->onDownloadBegin:Lcom/rnfs/DownloadParams$OnDownloadBegin;

    move-object/from16 v30, v0

    move-object/from16 v0, v30

    move/from16 v1, v25

    move-wide/from16 v2, v18

    invoke-interface {v0, v1, v2, v3, v10}, Lcom/rnfs/DownloadParams$OnDownloadBegin;->onDownloadBegin(IJLjava/util/Map;)V

    .line 106
    new-instance v12, Ljava/io/BufferedInputStream;

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v30

    const/16 v31, 0x2000

    move-object/from16 v0, v30

    move/from16 v1, v31

    invoke-direct {v12, v0, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .end local v11    # "input":Ljava/io/InputStream;
    .local v12, "input":Ljava/io/InputStream;
    :try_start_2
    new-instance v21, Ljava/io/FileOutputStream;

    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/DownloadParams;->dest:Ljava/io/File;

    move-object/from16 v30, v0

    move-object/from16 v0, v21

    move-object/from16 v1, v30

    invoke-direct {v0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 109
    .end local v20    # "output":Ljava/io/OutputStream;
    .local v21, "output":Ljava/io/OutputStream;
    const/16 v30, 0x2000

    :try_start_3
    move/from16 v0, v30

    new-array v6, v0, [B

    .line 110
    .local v6, "data":[B
    const-wide/16 v26, 0x0

    .line 112
    .local v26, "total":J
    const-wide/16 v16, 0x0

    .line 114
    .local v16, "lastProgressValue":D
    :goto_4
    invoke-virtual {v12, v6}, Ljava/io/InputStream;->read([B)I

    move-result v5

    .local v5, "count":I
    const/16 v30, -0x1

    move/from16 v0, v30

    if-eq v5, v0, :cond_d

    .line 115
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Downloader;->mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

    move-object/from16 v30, v0

    invoke-virtual/range {v30 .. v30}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v30

    if-eqz v30, :cond_9

    new-instance v30, Ljava/lang/Exception;

    const-string v31, "Download has been aborted"

    invoke-direct/range {v30 .. v31}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v30

    .line 138
    .end local v5    # "count":I
    .end local v6    # "data":[B
    .end local v16    # "lastProgressValue":D
    .end local v26    # "total":J
    :catchall_1
    move-exception v30

    move-object/from16 v20, v21

    .end local v21    # "output":Ljava/io/OutputStream;
    .restart local v20    # "output":Ljava/io/OutputStream;
    move-object v11, v12

    .end local v12    # "input":Ljava/io/InputStream;
    .restart local v11    # "input":Ljava/io/InputStream;
    goto/16 :goto_1

    .line 117
    .end local v11    # "input":Ljava/io/InputStream;
    .end local v20    # "output":Ljava/io/OutputStream;
    .restart local v5    # "count":I
    .restart local v6    # "data":[B
    .restart local v12    # "input":Ljava/io/InputStream;
    .restart local v16    # "lastProgressValue":D
    .restart local v21    # "output":Ljava/io/OutputStream;
    .restart local v26    # "total":J
    :cond_9
    int-to-long v0, v5

    move-wide/from16 v30, v0

    add-long v26, v26, v30

    .line 118
    move-object/from16 v0, p1

    iget v0, v0, Lcom/rnfs/DownloadParams;->progressDivider:F

    move/from16 v30, v0

    const/16 v31, 0x0

    cmpg-float v30, v30, v31

    if-gtz v30, :cond_b

    .line 119
    const/16 v30, 0x1

    move/from16 v0, v30

    new-array v0, v0, [[J

    move-object/from16 v30, v0

    const/16 v31, 0x0

    const/16 v32, 0x2

    move/from16 v0, v32

    new-array v0, v0, [J

    move-object/from16 v32, v0

    const/16 v33, 0x0

    aput-wide v18, v32, v33

    const/16 v33, 0x1

    aput-wide v26, v32, v33

    aput-object v32, v30, v31

    move-object/from16 v0, p0

    move-object/from16 v1, v30

    invoke-virtual {v0, v1}, Lcom/rnfs/Downloader;->publishProgress([Ljava/lang/Object;)V

    .line 130
    :cond_a
    :goto_5
    const/16 v30, 0x0

    move-object/from16 v0, v21

    move/from16 v1, v30

    invoke-virtual {v0, v6, v1, v5}, Ljava/io/OutputStream;->write([BII)V

    goto :goto_4

    .line 121
    :cond_b
    move-wide/from16 v0, v26

    long-to-double v0, v0

    move-wide/from16 v30, v0

    const-wide/high16 v32, 0x4059000000000000L    # 100.0

    mul-double v30, v30, v32

    move-wide/from16 v0, v18

    long-to-double v0, v0

    move-wide/from16 v32, v0

    div-double v30, v30, v32

    invoke-static/range {v30 .. v31}, Ljava/lang/Math;->round(D)J

    move-result-wide v30

    move-wide/from16 v0, v30

    long-to-double v0, v0

    move-wide/from16 v22, v0

    .line 122
    .local v22, "progress":D
    move-object/from16 v0, p1

    iget v0, v0, Lcom/rnfs/DownloadParams;->progressDivider:F

    move/from16 v30, v0

    move/from16 v0, v30

    float-to-double v0, v0

    move-wide/from16 v30, v0

    rem-double v30, v22, v30

    const-wide/16 v32, 0x0

    cmpl-double v30, v30, v32

    if-nez v30, :cond_a

    .line 123
    cmpl-double v30, v22, v16

    if-nez v30, :cond_c

    cmp-long v30, v26, v18

    if-nez v30, :cond_a

    .line 124
    :cond_c
    const-string v30, "Downloader"

    new-instance v31, Ljava/lang/StringBuilder;

    invoke-direct/range {v31 .. v31}, Ljava/lang/StringBuilder;-><init>()V

    const-string v32, "EMIT: "

    invoke-virtual/range {v31 .. v32}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v31

    invoke-static/range {v22 .. v23}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v32

    invoke-virtual/range {v31 .. v32}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v31

    const-string v32, ", TOTAL:"

    invoke-virtual/range {v31 .. v32}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v31

    invoke-static/range {v26 .. v27}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v32

    invoke-virtual/range {v31 .. v32}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v31

    invoke-virtual/range {v31 .. v31}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v31

    invoke-static/range {v30 .. v31}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    move-wide/from16 v16, v22

    .line 126
    const/16 v30, 0x1

    move/from16 v0, v30

    new-array v0, v0, [[J

    move-object/from16 v30, v0

    const/16 v31, 0x0

    const/16 v32, 0x2

    move/from16 v0, v32

    new-array v0, v0, [J

    move-object/from16 v32, v0

    const/16 v33, 0x0

    aput-wide v18, v32, v33

    const/16 v33, 0x1

    aput-wide v26, v32, v33

    aput-object v32, v30, v31

    move-object/from16 v0, p0

    move-object/from16 v1, v30

    invoke-virtual {v0, v1}, Lcom/rnfs/Downloader;->publishProgress([Ljava/lang/Object;)V

    goto/16 :goto_5

    .line 133
    .end local v22    # "progress":D
    :cond_d
    invoke-virtual/range {v21 .. v21}, Ljava/io/OutputStream;->flush()V

    .line 134
    move-wide/from16 v0, v26

    move-object/from16 v2, p2

    iput-wide v0, v2, Lcom/rnfs/DownloadResult;->bytesWritten:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move-object/from16 v20, v21

    .end local v21    # "output":Ljava/io/OutputStream;
    .restart local v20    # "output":Ljava/io/OutputStream;
    move-object v11, v12

    .line 136
    .end local v5    # "count":I
    .end local v6    # "data":[B
    .end local v9    # "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .end local v10    # "headersFlat":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    .end local v12    # "input":Ljava/io/InputStream;
    .end local v16    # "lastProgressValue":D
    .end local v26    # "total":J
    .restart local v11    # "input":Ljava/io/InputStream;
    :cond_e
    :try_start_4
    move/from16 v0, v25

    move-object/from16 v1, p2

    iput v0, v1, Lcom/rnfs/DownloadResult;->statusCode:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 138
    if-eqz v20, :cond_f

    invoke-virtual/range {v20 .. v20}, Ljava/io/OutputStream;->close()V

    .line 139
    :cond_f
    if-eqz v11, :cond_10

    invoke-virtual {v11}, Ljava/io/InputStream;->close()V

    .line 140
    :cond_10
    if-eqz v4, :cond_11

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 142
    :cond_11
    return-void

    .line 138
    .end local v11    # "input":Ljava/io/InputStream;
    .restart local v9    # "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .restart local v10    # "headersFlat":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    .restart local v12    # "input":Ljava/io/InputStream;
    :catchall_2
    move-exception v30

    move-object v11, v12

    .end local v12    # "input":Ljava/io/InputStream;
    .restart local v11    # "input":Ljava/io/InputStream;
    goto/16 :goto_1
.end method

.method private getContentLength(Ljava/net/HttpURLConnection;)J
    .locals 2
    .param p1, "connection"    # Ljava/net/HttpURLConnection;

    .prologue
    .line 145
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    if-lt v0, v1, :cond_0

    .line 146
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getContentLengthLong()J

    move-result-wide v0

    .line 148
    :goto_0
    return-wide v0

    :cond_0
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getContentLength()I

    move-result v0

    int-to-long v0, v0

    goto :goto_0
.end method


# virtual methods
.method protected varargs doInBackground([Lcom/rnfs/DownloadParams;)Lcom/rnfs/DownloadResult;
    .locals 2
    .param p1, "params"    # [Lcom/rnfs/DownloadParams;

    .prologue
    .line 28
    const/4 v0, 0x0

    aget-object v0, p1, v0

    iput-object v0, p0, Lcom/rnfs/Downloader;->mParam:Lcom/rnfs/DownloadParams;

    .line 29
    new-instance v0, Lcom/rnfs/DownloadResult;

    invoke-direct {v0}, Lcom/rnfs/DownloadResult;-><init>()V

    iput-object v0, p0, Lcom/rnfs/Downloader;->res:Lcom/rnfs/DownloadResult;

    .line 31
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/rnfs/Downloader$1;

    invoke-direct {v1, p0}, Lcom/rnfs/Downloader$1;-><init>(Lcom/rnfs/Downloader;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 41
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 43
    iget-object v0, p0, Lcom/rnfs/Downloader;->res:Lcom/rnfs/DownloadResult;

    return-object v0
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 22
    check-cast p1, [Lcom/rnfs/DownloadParams;

    invoke-virtual {p0, p1}, Lcom/rnfs/Downloader;->doInBackground([Lcom/rnfs/DownloadParams;)Lcom/rnfs/DownloadResult;

    move-result-object v0

    return-object v0
.end method

.method protected onPostExecute(Ljava/lang/Exception;)V
    .locals 0
    .param p1, "ex"    # Ljava/lang/Exception;

    .prologue
    .line 163
    return-void
.end method

.method protected bridge synthetic onProgressUpdate([Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 22
    check-cast p1, [[J

    invoke-virtual {p0, p1}, Lcom/rnfs/Downloader;->onProgressUpdate([[J)V

    return-void
.end method

.method protected varargs onProgressUpdate([[J)V
    .locals 6
    .param p1, "values"    # [[J

    .prologue
    const/4 v4, 0x0

    .line 157
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onProgressUpdate([Ljava/lang/Object;)V

    .line 158
    iget-object v0, p0, Lcom/rnfs/Downloader;->mParam:Lcom/rnfs/DownloadParams;

    iget-object v0, v0, Lcom/rnfs/DownloadParams;->onDownloadProgress:Lcom/rnfs/DownloadParams$OnDownloadProgress;

    aget-object v1, p1, v4

    aget-wide v2, v1, v4

    aget-object v1, p1, v4

    const/4 v4, 0x1

    aget-wide v4, v1, v4

    invoke-interface {v0, v2, v3, v4, v5}, Lcom/rnfs/DownloadParams$OnDownloadProgress;->onDownloadProgress(JJ)V

    .line 159
    return-void
.end method

.method protected stop()V
    .locals 2

    .prologue
    .line 152
    iget-object v0, p0, Lcom/rnfs/Downloader;->mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 153
    return-void
.end method
