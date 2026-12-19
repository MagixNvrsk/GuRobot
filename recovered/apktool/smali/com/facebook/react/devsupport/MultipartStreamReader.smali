.class public Lcom/facebook/react/devsupport/MultipartStreamReader;
.super Ljava/lang/Object;
.source "MultipartStreamReader.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;
    }
.end annotation


# static fields
.field private static final CRLF:Ljava/lang/String; = "\r\n"


# instance fields
.field private final mBoundary:Ljava/lang/String;

.field private mLastProgressEvent:J

.field private final mSource:Lokio/BufferedSource;


# direct methods
.method public constructor <init>(Lokio/BufferedSource;Ljava/lang/String;)V
    .locals 0
    .param p1, "source"    # Lokio/BufferedSource;
    .param p2, "boundary"    # Ljava/lang/String;

    .prologue
    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    iput-object p1, p0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mSource:Lokio/BufferedSource;

    .line 43
    iput-object p2, p0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mBoundary:Ljava/lang/String;

    .line 44
    return-void
.end method

.method private emitChunk(Lokio/Buffer;ZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V
    .locals 8
    .param p1, "chunk"    # Lokio/Buffer;
    .param p2, "done"    # Z
    .param p3, "listener"    # Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 66
    const-string v5, "\r\n\r\n"

    invoke-static {v5}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v4

    .line 67
    .local v4, "marker":Lokio/ByteString;
    invoke-virtual {p1, v4}, Lokio/Buffer;->indexOf(Lokio/ByteString;)J

    move-result-wide v2

    .line 68
    .local v2, "indexOfMarker":J
    const-wide/16 v6, -0x1

    cmp-long v5, v2, v6

    if-nez v5, :cond_0

    .line 69
    const/4 v5, 0x0

    invoke-interface {p3, v5, p1, p2}, Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;->onChunkComplete(Ljava/util/Map;Lokio/Buffer;Z)V

    .line 78
    :goto_0
    return-void

    .line 71
    :cond_0
    new-instance v1, Lokio/Buffer;

    invoke-direct {v1}, Lokio/Buffer;-><init>()V

    .line 72
    .local v1, "headers":Lokio/Buffer;
    new-instance v0, Lokio/Buffer;

    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    .line 73
    .local v0, "body":Lokio/Buffer;
    invoke-virtual {p1, v1, v2, v3}, Lokio/Buffer;->read(Lokio/Buffer;J)J

    .line 74
    invoke-virtual {v4}, Lokio/ByteString;->size()I

    move-result v5

    int-to-long v6, v5

    invoke-virtual {p1, v6, v7}, Lokio/Buffer;->skip(J)V

    .line 75
    invoke-virtual {p1, v0}, Lokio/Buffer;->readAll(Lokio/Sink;)J

    .line 76
    invoke-direct {p0, v1}, Lcom/facebook/react/devsupport/MultipartStreamReader;->parseHeaders(Lokio/Buffer;)Ljava/util/Map;

    move-result-object v5

    invoke-interface {p3, v5, v0, p2}, Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;->onChunkComplete(Ljava/util/Map;Lokio/Buffer;Z)V

    goto :goto_0
.end method

.method private emitProgress(Ljava/util/Map;JZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V
    .locals 8
    .param p2, "contentLength"    # J
    .param p4, "isFinal"    # Z
    .param p5, "listener"    # Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map",
            "<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;JZ",
            "Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 81
    .local p1, "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    if-eqz p1, :cond_0

    if-nez p5, :cond_1

    .line 91
    :cond_0
    :goto_0
    return-void

    .line 85
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 86
    .local v6, "currentTime":J
    iget-wide v0, p0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mLastProgressEvent:J

    sub-long v0, v6, v0

    const-wide/16 v2, 0x10

    cmp-long v0, v0, v2

    if-gtz v0, :cond_2

    if-eqz p4, :cond_0

    .line 87
    :cond_2
    iput-wide v6, p0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mLastProgressEvent:J

    .line 88
    const-string v0, "Content-Length"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_3

    const-string v0, "Content-Length"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4

    .local v4, "headersContentLength":J
    :goto_1
    move-object v0, p5

    move-object v1, p1

    move-wide v2, p2

    .line 89
    invoke-interface/range {v0 .. v5}, Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;->onChunkProgress(Ljava/util/Map;JJ)V

    goto :goto_0

    .line 88
    .end local v4    # "headersContentLength":J
    :cond_3
    const-wide/16 v4, 0x0

    goto :goto_1
.end method

.method private parseHeaders(Lokio/Buffer;)Ljava/util/Map;
    .locals 11
    .param p1, "data"    # Lokio/Buffer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/Buffer;",
            ")",
            "Ljava/util/Map",
            "<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    const/4 v8, 0x0

    .line 47
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 49
    .local v0, "headers":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    invoke-virtual {p1}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    move-result-object v5

    .line 50
    .local v5, "text":Ljava/lang/String;
    const-string v7, "\r\n"

    invoke-virtual {v5, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    .line 51
    .local v4, "lines":[Ljava/lang/String;
    array-length v9, v4

    move v7, v8

    :goto_0
    if-ge v7, v9, :cond_1

    aget-object v3, v4, v7

    .line 52
    .local v3, "line":Ljava/lang/String;
    const-string v10, ":"

    invoke-virtual {v3, v10}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v1

    .line 53
    .local v1, "indexOfSeparator":I
    const/4 v10, -0x1

    if-ne v1, v10, :cond_0

    .line 51
    :goto_1
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {v3, v8, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 58
    .local v2, "key":Ljava/lang/String;
    add-int/lit8 v10, v1, 0x1

    invoke-virtual {v3, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    .line 59
    .local v6, "value":Ljava/lang/String;
    invoke-interface {v0, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 62
    .end local v1    # "indexOfSeparator":I
    .end local v2    # "key":Ljava/lang/String;
    .end local v3    # "line":Ljava/lang/String;
    .end local v6    # "value":Ljava/lang/String;
    :cond_1
    return-object v0
.end method


# virtual methods
.method public readAllParts(Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)Z
    .locals 36
    .param p1, "listener"    # Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 99
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\r\n--"

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mBoundary:Ljava/lang/String;

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v10, "\r\n"

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v25

    .line 100
    .local v25, "delimiter":Lokio/ByteString;
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\r\n--"

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mBoundary:Ljava/lang/String;

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v10, "--"

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v10, "\r\n"

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v24

    .line 101
    .local v24, "closeDelimiter":Lokio/ByteString;
    const-string v8, "\r\n\r\n"

    invoke-static {v8}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v28

    .line 103
    .local v28, "headersDelimiter":Lokio/ByteString;
    const/16 v14, 0x1000

    .line 104
    .local v14, "bufferLen":I
    const-wide/16 v22, 0x0

    .line 105
    .local v22, "chunkStart":J
    const-wide/16 v18, 0x0

    .line 106
    .local v18, "bytesSeen":J
    new-instance v4, Lokio/Buffer;

    invoke-direct {v4}, Lokio/Buffer;-><init>()V

    .line 107
    .local v4, "content":Lokio/Buffer;
    const/4 v9, 0x0

    .line 108
    .local v9, "currentHeaders":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;"
    const-wide/16 v26, 0x0

    .line 111
    .local v26, "currentHeadersLength":J
    :cond_0
    :goto_0
    const/16 v29, 0x0

    .line 115
    .local v29, "isCloseDelimiter":Z
    invoke-virtual/range {v24 .. v24}, Lokio/ByteString;->size()I

    move-result v8

    int-to-long v10, v8

    sub-long v10, v18, v10

    move-wide/from16 v0, v22

    invoke-static {v10, v11, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    .line 116
    .local v6, "searchStart":J
    move-object/from16 v0, v25

    invoke-virtual {v4, v0, v6, v7}, Lokio/Buffer;->indexOf(Lokio/ByteString;J)J

    move-result-wide v30

    .line 117
    .local v30, "indexOfDelimiter":J
    const-wide/16 v10, -0x1

    cmp-long v8, v30, v10

    if-nez v8, :cond_1

    .line 118
    const/16 v29, 0x1

    .line 119
    move-object/from16 v0, v24

    invoke-virtual {v4, v0, v6, v7}, Lokio/Buffer;->indexOf(Lokio/ByteString;J)J

    move-result-wide v30

    .line 122
    :cond_1
    const-wide/16 v10, -0x1

    cmp-long v8, v30, v10

    if-nez v8, :cond_4

    .line 123
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    move-result-wide v18

    .line 125
    if-nez v9, :cond_3

    .line 126
    move-object/from16 v0, v28

    invoke-virtual {v4, v0, v6, v7}, Lokio/Buffer;->indexOf(Lokio/ByteString;J)J

    move-result-wide v32

    .line 127
    .local v32, "indexOfHeaders":J
    const-wide/16 v10, 0x0

    cmp-long v8, v32, v10

    if-ltz v8, :cond_2

    .line 128
    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mSource:Lokio/BufferedSource;

    move-wide/from16 v0, v32

    invoke-interface {v8, v4, v0, v1}, Lokio/BufferedSource;->read(Lokio/Buffer;J)J

    .line 129
    new-instance v5, Lokio/Buffer;

    invoke-direct {v5}, Lokio/Buffer;-><init>()V

    .line 130
    .local v5, "headers":Lokio/Buffer;
    sub-long v8, v32, v6

    invoke-virtual/range {v4 .. v9}, Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;

    .line 131
    invoke-virtual {v5}, Lokio/Buffer;->size()J

    move-result-wide v10

    invoke-virtual/range {v28 .. v28}, Lokio/ByteString;->size()I

    move-result v8

    int-to-long v12, v8

    add-long v26, v10, v12

    .line 132
    move-object/from16 v0, p0

    invoke-direct {v0, v5}, Lcom/facebook/react/devsupport/MultipartStreamReader;->parseHeaders(Lokio/Buffer;)Ljava/util/Map;

    move-result-object v9

    .line 138
    .end local v5    # "headers":Lokio/Buffer;
    .end local v32    # "indexOfHeaders":J
    :cond_2
    :goto_1
    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/facebook/react/devsupport/MultipartStreamReader;->mSource:Lokio/BufferedSource;

    int-to-long v10, v14

    invoke-interface {v8, v4, v10, v11}, Lokio/BufferedSource;->read(Lokio/Buffer;J)J

    move-result-wide v16

    .line 139
    .local v16, "bytesRead":J
    const-wide/16 v10, 0x0

    cmp-long v8, v16, v10

    if-gtz v8, :cond_0

    .line 140
    const/4 v8, 0x0

    .line 162
    .end local v16    # "bytesRead":J
    :goto_2
    return v8

    .line 135
    :cond_3
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    move-result-wide v10

    sub-long v10, v10, v26

    const/4 v12, 0x0

    move-object/from16 v8, p0

    move-object/from16 v13, p1

    invoke-direct/range {v8 .. v13}, Lcom/facebook/react/devsupport/MultipartStreamReader;->emitProgress(Ljava/util/Map;JZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V

    goto :goto_1

    .line 145
    :cond_4
    move-wide/from16 v20, v30

    .line 146
    .local v20, "chunkEnd":J
    sub-long v34, v20, v22

    .line 149
    .local v34, "length":J
    const-wide/16 v10, 0x0

    cmp-long v8, v22, v10

    if-lez v8, :cond_5

    .line 150
    new-instance v15, Lokio/Buffer;

    invoke-direct {v15}, Lokio/Buffer;-><init>()V

    .line 151
    .local v15, "chunk":Lokio/Buffer;
    move-wide/from16 v0, v22

    invoke-virtual {v4, v0, v1}, Lokio/Buffer;->skip(J)V

    .line 152
    move-wide/from16 v0, v34

    invoke-virtual {v4, v15, v0, v1}, Lokio/Buffer;->read(Lokio/Buffer;J)J

    .line 153
    invoke-virtual {v15}, Lokio/Buffer;->size()J

    move-result-wide v10

    sub-long v10, v10, v26

    const/4 v12, 0x1

    move-object/from16 v8, p0

    move-object/from16 v13, p1

    invoke-direct/range {v8 .. v13}, Lcom/facebook/react/devsupport/MultipartStreamReader;->emitProgress(Ljava/util/Map;JZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V

    .line 154
    move-object/from16 v0, p0

    move/from16 v1, v29

    move-object/from16 v2, p1

    invoke-direct {v0, v15, v1, v2}, Lcom/facebook/react/devsupport/MultipartStreamReader;->emitChunk(Lokio/Buffer;ZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V

    .line 155
    const/4 v9, 0x0

    .line 156
    const-wide/16 v26, 0x0

    .line 161
    .end local v15    # "chunk":Lokio/Buffer;
    :goto_3
    if-eqz v29, :cond_6

    .line 162
    const/4 v8, 0x1

    goto :goto_2

    .line 158
    :cond_5
    move-wide/from16 v0, v20

    invoke-virtual {v4, v0, v1}, Lokio/Buffer;->skip(J)V

    goto :goto_3

    .line 165
    :cond_6
    invoke-virtual/range {v25 .. v25}, Lokio/ByteString;->size()I

    move-result v8

    int-to-long v0, v8

    move-wide/from16 v22, v0

    move-wide/from16 v18, v22

    .line 166
    goto/16 :goto_0
.end method
