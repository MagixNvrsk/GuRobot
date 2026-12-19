.class public Lcom/rnfs/Uploader;
.super Landroid/os/AsyncTask;
.source "Uploader.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask",
        "<",
        "Lcom/rnfs/UploadParams;",
        "[I",
        "Lcom/rnfs/UploadResult;",
        ">;"
    }
.end annotation


# instance fields
.field private mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private mParams:Lcom/rnfs/UploadParams;

.field private res:Lcom/rnfs/UploadResult;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 23
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 26
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/rnfs/Uploader;->mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method static synthetic access$000(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadParams;
    .locals 1
    .param p0, "x0"    # Lcom/rnfs/Uploader;

    .prologue
    .line 23
    iget-object v0, p0, Lcom/rnfs/Uploader;->mParams:Lcom/rnfs/UploadParams;

    return-object v0
.end method

.method static synthetic access$100(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadResult;
    .locals 1
    .param p0, "x0"    # Lcom/rnfs/Uploader;

    .prologue
    .line 23
    iget-object v0, p0, Lcom/rnfs/Uploader;->res:Lcom/rnfs/UploadResult;

    return-object v0
.end method

.method static synthetic access$200(Lcom/rnfs/Uploader;Lcom/rnfs/UploadParams;Lcom/rnfs/UploadResult;)V
    .locals 0
    .param p0, "x0"    # Lcom/rnfs/Uploader;
    .param p1, "x1"    # Lcom/rnfs/UploadParams;
    .param p2, "x2"    # Lcom/rnfs/UploadResult;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 23
    invoke-direct {p0, p1, p2}, Lcom/rnfs/Uploader;->upload(Lcom/rnfs/UploadParams;Lcom/rnfs/UploadResult;)V

    return-void
.end method

.method private upload(Lcom/rnfs/UploadParams;Lcom/rnfs/UploadResult;)V
    .locals 56
    .param p1, "params"    # Lcom/rnfs/UploadParams;
    .param p2, "result"    # Lcom/rnfs/UploadResult;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 48
    const/4 v10, 0x0

    .line 49
    .local v10, "connection":Ljava/net/HttpURLConnection;
    const/16 v32, 0x0

    .line 50
    .local v32, "request":Ljava/io/DataOutputStream;
    const-string v12, "\r\n"

    .line 51
    .local v12, "crlf":Ljava/lang/String;
    const-string v47, "--"

    .line 52
    .local v47, "twoHyphens":Ljava/lang/String;
    const-string v4, "*****"

    .line 53
    .local v4, "boundary":Ljava/lang/String;
    new-instance v51, Ljava/lang/StringBuilder;

    invoke-direct/range {v51 .. v51}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v51

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    move-object/from16 v1, v47

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    move-object/from16 v1, v47

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    invoke-virtual/range {v51 .. v51}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v46

    .line 54
    .local v46, "tail":Ljava/lang/String;
    const-string v30, ""

    .local v30, "metaData":Ljava/lang/String;
    const-string v45, ""

    .line 57
    .local v45, "stringData":Ljava/lang/String;
    const/16 v17, 0x0

    .line 58
    .local v17, "fileCount":I
    const-wide/16 v48, 0x0

    .line 59
    .local v48, "totalFileLength":J
    const/16 v38, 0x0

    .line 60
    .local v38, "responseStream":Ljava/io/BufferedInputStream;
    const/16 v40, 0x0

    .line 63
    .local v40, "responseStreamReader":Ljava/io/BufferedReader;
    :try_start_0
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->src:Ljava/net/URL;

    move-object/from16 v51, v0

    invoke-virtual/range {v51 .. v51}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v51

    move-object/from16 v0, v51

    check-cast v0, Ljava/net/HttpURLConnection;

    move-object v10, v0

    .line 64
    const/16 v51, 0x1

    move/from16 v0, v51

    invoke-virtual {v10, v0}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 65
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->headers:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v51, v0

    invoke-interface/range {v51 .. v51}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v25

    .line 66
    .local v25, "headerIterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->method:Ljava/lang/String;

    move-object/from16 v51, v0

    move-object/from16 v0, v51

    invoke-virtual {v10, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 67
    const-string v51, "Content-Type"

    new-instance v52, Ljava/lang/StringBuilder;

    invoke-direct/range {v52 .. v52}, Ljava/lang/StringBuilder;-><init>()V

    const-string v53, "multipart/form-data;boundary="

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    invoke-virtual/range {v52 .. v52}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v52

    move-object/from16 v0, v51

    move-object/from16 v1, v52

    invoke-virtual {v10, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    :goto_0
    invoke-interface/range {v25 .. v25}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v51

    if-eqz v51, :cond_4

    .line 69
    invoke-interface/range {v25 .. v25}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v26

    .line 70
    .local v26, "key":Ljava/lang/String;
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->headers:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v51, v0

    move-object/from16 v0, v51

    move-object/from16 v1, v26

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v50

    .line 71
    .local v50, "value":Ljava/lang/String;
    move-object/from16 v0, v26

    move-object/from16 v1, v50

    invoke-virtual {v10, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 165
    .end local v25    # "headerIterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    .end local v26    # "key":Ljava/lang/String;
    .end local v50    # "value":Ljava/lang/String;
    :catchall_0
    move-exception v51

    :goto_1
    if-eqz v10, :cond_0

    .line 166
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 167
    :cond_0
    if-eqz v32, :cond_1

    .line 168
    invoke-virtual/range {v32 .. v32}, Ljava/io/DataOutputStream;->close()V

    .line 169
    :cond_1
    if-eqz v38, :cond_2

    .line 170
    invoke-virtual/range {v38 .. v38}, Ljava/io/BufferedInputStream;->close()V

    .line 171
    :cond_2
    if-eqz v40, :cond_3

    .line 172
    invoke-virtual/range {v40 .. v40}, Ljava/io/BufferedReader;->close()V

    .line 173
    :cond_3
    throw v51

    .line 74
    .restart local v25    # "headerIterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    :cond_4
    :try_start_1
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->fields:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v51, v0

    invoke-interface/range {v51 .. v51}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v15

    .line 76
    .local v15, "fieldsIterator":Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
    :goto_2
    invoke-interface {v15}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v51

    if-eqz v51, :cond_5

    .line 77
    invoke-interface {v15}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v26

    .line 78
    .restart local v26    # "key":Ljava/lang/String;
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->fields:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v51, v0

    move-object/from16 v0, v51

    move-object/from16 v1, v26

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v50

    .line 79
    .restart local v50    # "value":Ljava/lang/String;
    new-instance v51, Ljava/lang/StringBuilder;

    invoke-direct/range {v51 .. v51}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v51

    move-object/from16 v1, v30

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    move-object/from16 v1, v47

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    const-string v52, "Content-Disposition: form-data; name=\""

    invoke-virtual/range {v51 .. v52}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    move-object/from16 v1, v26

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    const-string v52, "\""

    invoke-virtual/range {v51 .. v52}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    move-object/from16 v1, v50

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    invoke-virtual/range {v51 .. v51}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v30

    .line 80
    goto :goto_2

    .line 81
    .end local v26    # "key":Ljava/lang/String;
    .end local v50    # "value":Ljava/lang/String;
    :cond_5
    new-instance v51, Ljava/lang/StringBuilder;

    invoke-direct/range {v51 .. v51}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v51

    move-object/from16 v1, v45

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    move-object/from16 v0, v51

    move-object/from16 v1, v30

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    invoke-virtual/range {v51 .. v51}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v45

    .line 82
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->files:Ljava/util/ArrayList;

    move-object/from16 v51, v0

    invoke-virtual/range {v51 .. v51}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    move-result-object v51

    move-object/from16 v0, v51

    array-length v0, v0

    move/from16 v51, v0

    move/from16 v0, v51

    new-array v0, v0, [Ljava/lang/String;

    move-object/from16 v18, v0

    .line 83
    .local v18, "fileHeader":[Ljava/lang/String;
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->files:Ljava/util/ArrayList;

    move-object/from16 v51, v0

    invoke-virtual/range {v51 .. v51}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v51

    :goto_3
    invoke-interface/range {v51 .. v51}, Ljava/util/Iterator;->hasNext()Z

    move-result v52

    if-eqz v52, :cond_7

    invoke-interface/range {v51 .. v51}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Lcom/facebook/react/bridge/ReadableMap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    .local v28, "map":Lcom/facebook/react/bridge/ReadableMap;
    :try_start_2
    const-string v52, "name"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v31

    .line 86
    .local v31, "name":Ljava/lang/String;
    const-string v52, "filename"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    .line 87
    .local v23, "filename":Ljava/lang/String;
    const-string v52, "filetype"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;
    :try_end_2
    .catch Lcom/facebook/react/bridge/NoSuchKeyException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-result-object v24

    .line 93
    .local v24, "filetype":Ljava/lang/String;
    :goto_4
    :try_start_3
    new-instance v16, Ljava/io/File;

    const-string v52, "filepath"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v52

    move-object/from16 v0, v16

    move-object/from16 v1, v52

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 94
    .local v16, "file":Ljava/io/File;
    new-instance v52, Ljava/lang/StringBuilder;

    invoke-direct/range {v52 .. v52}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v52

    move-object/from16 v1, v47

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    const-string v53, "Content-Disposition: form-data; name=\""

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-object/from16 v1, v31

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    const-string v53, "\"; filename=\""

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-object/from16 v1, v23

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    const-string v53, "\""

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    const-string v53, "Content-Type: "

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-object/from16 v1, v24

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    invoke-virtual/range {v52 .. v52}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v19

    .line 97
    .local v19, "fileHeaderType":Ljava/lang/String;
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->length()J

    move-result-wide v20

    .line 98
    .local v20, "fileLength":J
    add-long v48, v48, v20

    .line 99
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->files:Ljava/util/ArrayList;

    move-object/from16 v52, v0

    invoke-virtual/range {v52 .. v52}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    move-result-object v52

    move-object/from16 v0, v52

    array-length v0, v0

    move/from16 v52, v0

    add-int/lit8 v52, v52, -0x1

    move/from16 v0, v52

    move/from16 v1, v17

    if-ne v0, v1, :cond_6

    .line 100
    invoke-virtual/range {v46 .. v46}, Ljava/lang/String;->length()I

    move-result v52

    move/from16 v0, v52

    int-to-long v0, v0

    move-wide/from16 v52, v0

    add-long v48, v48, v52

    .line 102
    :cond_6
    new-instance v52, Ljava/lang/StringBuilder;

    invoke-direct/range {v52 .. v52}, Ljava/lang/StringBuilder;-><init>()V

    const-string v53, "Content-length: "

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-wide/from16 v1, v20

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    invoke-virtual/range {v52 .. v52}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    .line 103
    .local v22, "fileLengthHeader":Ljava/lang/String;
    new-instance v52, Ljava/lang/StringBuilder;

    invoke-direct/range {v52 .. v52}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v52

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-object/from16 v1, v22

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    invoke-virtual/range {v52 .. v52}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v52

    aput-object v52, v18, v17

    .line 104
    new-instance v52, Ljava/lang/StringBuilder;

    invoke-direct/range {v52 .. v52}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v52

    move-object/from16 v1, v45

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    move-object/from16 v1, v22

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-object/from16 v0, v52

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    invoke-virtual/range {v52 .. v52}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v45

    .line 105
    add-int/lit8 v17, v17, 0x1

    .line 106
    goto/16 :goto_3

    .line 88
    .end local v16    # "file":Ljava/io/File;
    .end local v19    # "fileHeaderType":Ljava/lang/String;
    .end local v20    # "fileLength":J
    .end local v22    # "fileLengthHeader":Ljava/lang/String;
    .end local v23    # "filename":Ljava/lang/String;
    .end local v24    # "filetype":Ljava/lang/String;
    .end local v31    # "name":Ljava/lang/String;
    :catch_0
    move-exception v13

    .line 89
    .local v13, "e":Lcom/facebook/react/bridge/NoSuchKeyException;
    const-string v52, "name"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v31

    .line 90
    .restart local v31    # "name":Ljava/lang/String;
    const-string v52, "filename"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    .line 91
    .restart local v23    # "filename":Ljava/lang/String;
    const-string v52, "filepath"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v52

    move-object/from16 v0, p0

    move-object/from16 v1, v52

    invoke-virtual {v0, v1}, Lcom/rnfs/Uploader;->getMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v24

    .restart local v24    # "filetype":Ljava/lang/String;
    goto/16 :goto_4

    .line 107
    .end local v13    # "e":Lcom/facebook/react/bridge/NoSuchKeyException;
    .end local v23    # "filename":Ljava/lang/String;
    .end local v24    # "filetype":Ljava/lang/String;
    .end local v28    # "map":Lcom/facebook/react/bridge/ReadableMap;
    .end local v31    # "name":Ljava/lang/String;
    :cond_7
    const/16 v17, 0x0

    .line 108
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Uploader;->mParams:Lcom/rnfs/UploadParams;

    move-object/from16 v51, v0

    move-object/from16 v0, v51

    iget-object v0, v0, Lcom/rnfs/UploadParams;->onUploadBegin:Lcom/rnfs/UploadParams$onUploadBegin;

    move-object/from16 v51, v0

    invoke-interface/range {v51 .. v51}, Lcom/rnfs/UploadParams$onUploadBegin;->onUploadBegin()V

    .line 109
    invoke-virtual/range {v45 .. v45}, Ljava/lang/String;->length()I

    move-result v51

    move/from16 v0, v51

    int-to-long v0, v0

    move-wide/from16 v52, v0

    add-long v52, v52, v48

    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->files:Ljava/util/ArrayList;

    move-object/from16 v51, v0

    invoke-virtual/range {v51 .. v51}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    move-result-object v51

    move-object/from16 v0, v51

    array-length v0, v0

    move/from16 v51, v0

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v54

    mul-int v51, v51, v54

    move/from16 v0, v51

    int-to-long v0, v0

    move-wide/from16 v54, v0

    add-long v34, v52, v54

    .line 110
    .local v34, "requestLength":J
    const-string v51, "Content-length"

    new-instance v52, Ljava/lang/StringBuilder;

    invoke-direct/range {v52 .. v52}, Ljava/lang/StringBuilder;-><init>()V

    const-string v53, ""

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v52

    move-wide/from16 v0, v34

    long-to-int v0, v0

    move/from16 v53, v0

    invoke-virtual/range {v52 .. v53}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v52

    invoke-virtual/range {v52 .. v52}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v52

    move-object/from16 v0, v51

    move-object/from16 v1, v52

    invoke-virtual {v10, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    move-wide/from16 v0, v34

    long-to-int v0, v0

    move/from16 v51, v0

    move/from16 v0, v51

    invoke-virtual {v10, v0}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 112
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->connect()V

    .line 114
    new-instance v33, Ljava/io/DataOutputStream;

    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v51

    move-object/from16 v0, v33

    move-object/from16 v1, v51

    invoke-direct {v0, v1}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    .end local v32    # "request":Ljava/io/DataOutputStream;
    .local v33, "request":Ljava/io/DataOutputStream;
    :try_start_4
    move-object/from16 v0, v33

    move-object/from16 v1, v30

    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 117
    const/4 v8, 0x0

    .line 118
    .local v8, "byteSentTotal":I
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v42

    .line 120
    .local v42, "run":Ljava/lang/Runtime;
    move-object/from16 v0, p1

    iget-object v0, v0, Lcom/rnfs/UploadParams;->files:Ljava/util/ArrayList;

    move-object/from16 v51, v0

    invoke-virtual/range {v51 .. v51}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v51

    :goto_5
    invoke-interface/range {v51 .. v51}, Ljava/util/Iterator;->hasNext()Z

    move-result v52

    if-eqz v52, :cond_a

    invoke-interface/range {v51 .. v51}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Lcom/facebook/react/bridge/ReadableMap;

    .line 121
    .restart local v28    # "map":Lcom/facebook/react/bridge/ReadableMap;
    aget-object v52, v18, v17

    move-object/from16 v0, v33

    move-object/from16 v1, v52

    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 122
    new-instance v16, Ljava/io/File;

    const-string v52, "filepath"

    move-object/from16 v0, v28

    move-object/from16 v1, v52

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v52

    move-object/from16 v0, v16

    move-object/from16 v1, v52

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 123
    .restart local v16    # "file":Ljava/io/File;
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->length()J

    move-result-wide v52

    move-wide/from16 v0, v52

    long-to-int v0, v0

    move/from16 v20, v0

    .line 124
    .local v20, "fileLength":I
    const/4 v9, 0x0

    .line 125
    .local v9, "bytes_read":I
    new-instance v5, Ljava/io/BufferedInputStream;

    new-instance v52, Ljava/io/FileInputStream;

    move-object/from16 v0, v52

    move-object/from16 v1, v16

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    move-object/from16 v0, v52

    invoke-direct {v5, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 126
    .local v5, "bufInput":Ljava/io/BufferedInputStream;
    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v52, v0

    const/high16 v53, 0x42c80000    # 100.0f

    div-float v52, v52, v53

    move/from16 v0, v52

    float-to-double v0, v0

    move-wide/from16 v52, v0

    invoke-static/range {v52 .. v53}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v52

    move-wide/from16 v0, v52

    double-to-int v7, v0

    .line 127
    .local v7, "buffer_size":I
    int-to-float v0, v7

    move/from16 v52, v0

    invoke-virtual/range {v42 .. v42}, Ljava/lang/Runtime;->freeMemory()J

    move-result-wide v54

    move-wide/from16 v0, v54

    long-to-float v0, v0

    move/from16 v53, v0

    const/high16 v54, 0x41200000    # 10.0f

    div-float v53, v53, v54

    cmpl-float v52, v52, v53

    if-lez v52, :cond_8

    .line 128
    invoke-virtual/range {v42 .. v42}, Ljava/lang/Runtime;->freeMemory()J

    move-result-wide v52

    move-wide/from16 v0, v52

    long-to-float v0, v0

    move/from16 v52, v0

    const/high16 v53, 0x41200000    # 10.0f

    div-float v52, v52, v53

    move/from16 v0, v52

    float-to-double v0, v0

    move-wide/from16 v52, v0

    invoke-static/range {v52 .. v53}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v52

    move-wide/from16 v0, v52

    double-to-int v7, v0

    .line 130
    :cond_8
    new-array v6, v7, [B

    .line 131
    .local v6, "buffer":[B
    :goto_6
    invoke-virtual {v5, v6}, Ljava/io/BufferedInputStream;->read([B)I

    move-result v9

    const/16 v52, -0x1

    move/from16 v0, v52

    if-eq v9, v0, :cond_9

    .line 132
    const/16 v52, 0x0

    move-object/from16 v0, v33

    move/from16 v1, v52

    invoke-virtual {v0, v6, v1, v9}, Ljava/io/DataOutputStream;->write([BII)V

    .line 133
    add-int/2addr v8, v9

    .line 134
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Uploader;->mParams:Lcom/rnfs/UploadParams;

    move-object/from16 v52, v0

    move-object/from16 v0, v52

    iget-object v0, v0, Lcom/rnfs/UploadParams;->onUploadProgress:Lcom/rnfs/UploadParams$onUploadProgress;

    move-object/from16 v52, v0

    move-wide/from16 v0, v48

    long-to-int v0, v0

    move/from16 v53, v0

    invoke-virtual/range {v46 .. v46}, Ljava/lang/String;->length()I

    move-result v54

    sub-int v53, v53, v54

    move-object/from16 v0, v52

    move/from16 v1, v53

    invoke-interface {v0, v1, v8}, Lcom/rnfs/UploadParams$onUploadProgress;->onUploadProgress(II)V

    goto :goto_6

    .line 165
    .end local v5    # "bufInput":Ljava/io/BufferedInputStream;
    .end local v6    # "buffer":[B
    .end local v7    # "buffer_size":I
    .end local v8    # "byteSentTotal":I
    .end local v9    # "bytes_read":I
    .end local v16    # "file":Ljava/io/File;
    .end local v20    # "fileLength":I
    .end local v28    # "map":Lcom/facebook/react/bridge/ReadableMap;
    .end local v42    # "run":Ljava/lang/Runtime;
    :catchall_1
    move-exception v51

    move-object/from16 v32, v33

    .end local v33    # "request":Ljava/io/DataOutputStream;
    .restart local v32    # "request":Ljava/io/DataOutputStream;
    goto/16 :goto_1

    .line 136
    .end local v32    # "request":Ljava/io/DataOutputStream;
    .restart local v5    # "bufInput":Ljava/io/BufferedInputStream;
    .restart local v6    # "buffer":[B
    .restart local v7    # "buffer_size":I
    .restart local v8    # "byteSentTotal":I
    .restart local v9    # "bytes_read":I
    .restart local v16    # "file":Ljava/io/File;
    .restart local v20    # "fileLength":I
    .restart local v28    # "map":Lcom/facebook/react/bridge/ReadableMap;
    .restart local v33    # "request":Ljava/io/DataOutputStream;
    .restart local v42    # "run":Ljava/lang/Runtime;
    :cond_9
    move-object/from16 v0, v33

    invoke-virtual {v0, v12}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 137
    add-int/lit8 v17, v17, 0x1

    .line 138
    invoke-virtual {v5}, Ljava/io/BufferedInputStream;->close()V

    goto/16 :goto_5

    .line 140
    .end local v5    # "bufInput":Ljava/io/BufferedInputStream;
    .end local v6    # "buffer":[B
    .end local v7    # "buffer_size":I
    .end local v9    # "bytes_read":I
    .end local v16    # "file":Ljava/io/File;
    .end local v20    # "fileLength":I
    .end local v28    # "map":Lcom/facebook/react/bridge/ReadableMap;
    :cond_a
    move-object/from16 v0, v33

    move-object/from16 v1, v46

    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 141
    invoke-virtual/range {v33 .. v33}, Ljava/io/DataOutputStream;->flush()V

    .line 142
    invoke-virtual/range {v33 .. v33}, Ljava/io/DataOutputStream;->close()V

    .line 144
    new-instance v39, Ljava/io/BufferedInputStream;

    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v51

    move-object/from16 v0, v39

    move-object/from16 v1, v51

    invoke-direct {v0, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 145
    .end local v38    # "responseStream":Ljava/io/BufferedInputStream;
    .local v39, "responseStream":Ljava/io/BufferedInputStream;
    :try_start_5
    new-instance v41, Ljava/io/BufferedReader;

    new-instance v51, Ljava/io/InputStreamReader;

    move-object/from16 v0, v51

    move-object/from16 v1, v39

    invoke-direct {v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    move-object/from16 v0, v41

    move-object/from16 v1, v51

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 146
    .end local v40    # "responseStreamReader":Ljava/io/BufferedReader;
    .local v41, "responseStreamReader":Ljava/io/BufferedReader;
    :try_start_6
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v37

    .line 147
    .local v37, "responseHeaders":Lcom/facebook/react/bridge/WritableMap;
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v29

    .line 148
    .local v29, "map":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    invoke-interface/range {v29 .. v29}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v51

    invoke-interface/range {v51 .. v51}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v53

    :goto_7
    invoke-interface/range {v53 .. v53}, Ljava/util/Iterator;->hasNext()Z

    move-result v51

    if-eqz v51, :cond_b

    invoke-interface/range {v53 .. v53}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/util/Map$Entry;

    .line 149
    .local v14, "entry":Ljava/util/Map$Entry;, "Ljava/util/Map$Entry<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    const/4 v11, 0x0

    .line 150
    .local v11, "count":I
    invoke-interface {v14}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v51

    check-cast v51, Ljava/lang/String;

    invoke-interface {v14}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v52

    check-cast v52, Ljava/util/List;

    move-object/from16 v0, v52

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v52

    check-cast v52, Ljava/lang/String;

    move-object/from16 v0, v37

    move-object/from16 v1, v51

    move-object/from16 v2, v52

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_7

    .line 165
    .end local v11    # "count":I
    .end local v14    # "entry":Ljava/util/Map$Entry;, "Ljava/util/Map$Entry<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .end local v29    # "map":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .end local v37    # "responseHeaders":Lcom/facebook/react/bridge/WritableMap;
    :catchall_2
    move-exception v51

    move-object/from16 v40, v41

    .end local v41    # "responseStreamReader":Ljava/io/BufferedReader;
    .restart local v40    # "responseStreamReader":Ljava/io/BufferedReader;
    move-object/from16 v38, v39

    .end local v39    # "responseStream":Ljava/io/BufferedInputStream;
    .restart local v38    # "responseStream":Ljava/io/BufferedInputStream;
    move-object/from16 v32, v33

    .end local v33    # "request":Ljava/io/DataOutputStream;
    .restart local v32    # "request":Ljava/io/DataOutputStream;
    goto/16 :goto_1

    .line 152
    .end local v32    # "request":Ljava/io/DataOutputStream;
    .end local v38    # "responseStream":Ljava/io/BufferedInputStream;
    .end local v40    # "responseStreamReader":Ljava/io/BufferedReader;
    .restart local v29    # "map":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .restart local v33    # "request":Ljava/io/DataOutputStream;
    .restart local v37    # "responseHeaders":Lcom/facebook/react/bridge/WritableMap;
    .restart local v39    # "responseStream":Ljava/io/BufferedInputStream;
    .restart local v41    # "responseStreamReader":Ljava/io/BufferedReader;
    :cond_b
    new-instance v44, Ljava/lang/StringBuilder;

    invoke-direct/range {v44 .. v44}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .local v44, "stringBuilder":Ljava/lang/StringBuilder;
    const-string v27, ""

    .line 155
    .local v27, "line":Ljava/lang/String;
    :goto_8
    invoke-virtual/range {v41 .. v41}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v27

    if-eqz v27, :cond_c

    .line 156
    move-object/from16 v0, v44

    move-object/from16 v1, v27

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v51

    const-string v52, "\n"

    invoke-virtual/range {v51 .. v52}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_8

    .line 159
    :cond_c
    invoke-virtual/range {v44 .. v44}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v36

    .line 160
    .local v36, "response":Ljava/lang/String;
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v43

    .line 161
    .local v43, "statusCode":I
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Uploader;->res:Lcom/rnfs/UploadResult;

    move-object/from16 v51, v0

    move-object/from16 v0, v37

    move-object/from16 v1, v51

    iput-object v0, v1, Lcom/rnfs/UploadResult;->headers:Lcom/facebook/react/bridge/WritableMap;

    .line 162
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Uploader;->res:Lcom/rnfs/UploadResult;

    move-object/from16 v51, v0

    move-object/from16 v0, v36

    move-object/from16 v1, v51

    iput-object v0, v1, Lcom/rnfs/UploadResult;->body:Ljava/lang/String;

    .line 163
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/rnfs/Uploader;->res:Lcom/rnfs/UploadResult;

    move-object/from16 v51, v0

    move/from16 v0, v43

    move-object/from16 v1, v51

    iput v0, v1, Lcom/rnfs/UploadResult;->statusCode:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 165
    if-eqz v10, :cond_d

    .line 166
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 167
    :cond_d
    if-eqz v33, :cond_e

    .line 168
    invoke-virtual/range {v33 .. v33}, Ljava/io/DataOutputStream;->close()V

    .line 169
    :cond_e
    if-eqz v39, :cond_f

    .line 170
    invoke-virtual/range {v39 .. v39}, Ljava/io/BufferedInputStream;->close()V

    .line 171
    :cond_f
    if-eqz v41, :cond_10

    .line 172
    invoke-virtual/range {v41 .. v41}, Ljava/io/BufferedReader;->close()V

    .line 174
    :cond_10
    return-void

    .line 165
    .end local v27    # "line":Ljava/lang/String;
    .end local v29    # "map":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;>;"
    .end local v36    # "response":Ljava/lang/String;
    .end local v37    # "responseHeaders":Lcom/facebook/react/bridge/WritableMap;
    .end local v41    # "responseStreamReader":Ljava/io/BufferedReader;
    .end local v43    # "statusCode":I
    .end local v44    # "stringBuilder":Ljava/lang/StringBuilder;
    .restart local v40    # "responseStreamReader":Ljava/io/BufferedReader;
    :catchall_3
    move-exception v51

    move-object/from16 v38, v39

    .end local v39    # "responseStream":Ljava/io/BufferedInputStream;
    .restart local v38    # "responseStream":Ljava/io/BufferedInputStream;
    move-object/from16 v32, v33

    .end local v33    # "request":Ljava/io/DataOutputStream;
    .restart local v32    # "request":Ljava/io/DataOutputStream;
    goto/16 :goto_1
.end method


# virtual methods
.method protected varargs doInBackground([Lcom/rnfs/UploadParams;)Lcom/rnfs/UploadResult;
    .locals 2
    .param p1, "uploadParams"    # [Lcom/rnfs/UploadParams;

    .prologue
    .line 30
    const/4 v0, 0x0

    aget-object v0, p1, v0

    iput-object v0, p0, Lcom/rnfs/Uploader;->mParams:Lcom/rnfs/UploadParams;

    .line 31
    new-instance v0, Lcom/rnfs/UploadResult;

    invoke-direct {v0}, Lcom/rnfs/UploadResult;-><init>()V

    iput-object v0, p0, Lcom/rnfs/Uploader;->res:Lcom/rnfs/UploadResult;

    .line 32
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/rnfs/Uploader$1;

    invoke-direct {v1, p0}, Lcom/rnfs/Uploader$1;-><init>(Lcom/rnfs/Uploader;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 43
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 44
    iget-object v0, p0, Lcom/rnfs/Uploader;->res:Lcom/rnfs/UploadResult;

    return-object v0
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 23
    check-cast p1, [Lcom/rnfs/UploadParams;

    invoke-virtual {p0, p1}, Lcom/rnfs/Uploader;->doInBackground([Lcom/rnfs/UploadParams;)Lcom/rnfs/UploadResult;

    move-result-object v0

    return-object v0
.end method

.method protected getMimeType(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .param p1, "path"    # Ljava/lang/String;

    .prologue
    .line 177
    const/4 v1, 0x0

    .line 178
    .local v1, "type":Ljava/lang/String;
    invoke-static {p1}, Landroid/webkit/MimeTypeMap;->getFileExtensionFromUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 179
    .local v0, "extension":Ljava/lang/String;
    if-eqz v0, :cond_0

    .line 180
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 182
    :cond_0
    if-nez v1, :cond_1

    .line 183
    const-string v1, "*/*"

    .line 185
    :cond_1
    return-object v1
.end method

.method protected stop()V
    .locals 2

    .prologue
    .line 189
    iget-object v0, p0, Lcom/rnfs/Uploader;->mAbort:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 190
    return-void
.end method
