.class public Lcom/facebook/react/modules/network/ProgressiveStringDecoder;
.super Ljava/lang/Object;
.source "ProgressiveStringDecoder.java"


# static fields
.field private static final EMPTY_STRING:Ljava/lang/String; = ""


# instance fields
.field private final mDecoder:Ljava/nio/charset/CharsetDecoder;

.field private remainder:[B


# direct methods
.method public constructor <init>(Ljava/nio/charset/Charset;)V
    .locals 1
    .param p1, "charset"    # Ljava/nio/charset/Charset;

    .prologue
    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    .line 39
    invoke-virtual {p1}, Ljava/nio/charset/Charset;->newDecoder()Ljava/nio/charset/CharsetDecoder;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->mDecoder:Ljava/nio/charset/CharsetDecoder;

    .line 40
    return-void
.end method


# virtual methods
.method public decodeNext([BI)Ljava/lang/String;
    .locals 11
    .param p1, "data"    # [B
    .param p2, "length"    # I

    .prologue
    const/4 v8, 0x0

    .line 52
    iget-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    if-eqz v7, :cond_0

    .line 53
    iget-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    array-length v7, v7

    add-int/2addr v7, p2

    new-array v1, v7, [B

    .line 54
    .local v1, "decodeData":[B
    iget-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    iget-object v9, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    array-length v9, v9

    invoke-static {v7, v8, v1, v8, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 55
    iget-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    array-length v7, v7

    invoke-static {p1, v8, v1, v7, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 56
    iget-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    array-length v7, v7

    add-int/2addr p2, v7

    .line 61
    :goto_0
    invoke-static {v1, v8, p2}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 62
    .local v0, "decodeBuffer":Ljava/nio/ByteBuffer;
    const/4 v6, 0x0

    .line 63
    .local v6, "result":Ljava/nio/CharBuffer;
    const/4 v2, 0x0

    .line 64
    .local v2, "decoded":Z
    const/4 v5, 0x0

    .line 65
    .local v5, "remainderLenght":I
    :goto_1
    if-nez v2, :cond_1

    const/4 v7, 0x4

    if-ge v5, v7, :cond_1

    .line 67
    :try_start_0
    iget-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->mDecoder:Ljava/nio/charset/CharsetDecoder;

    invoke-virtual {v7, v0}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;
    :try_end_0
    .catch Ljava/nio/charset/CharacterCodingException; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v6

    .line 68
    const/4 v2, 0x1

    goto :goto_1

    .line 58
    .end local v0    # "decodeBuffer":Ljava/nio/ByteBuffer;
    .end local v1    # "decodeData":[B
    .end local v2    # "decoded":Z
    .end local v5    # "remainderLenght":I
    .end local v6    # "result":Ljava/nio/CharBuffer;
    :cond_0
    move-object v1, p1

    .restart local v1    # "decodeData":[B
    goto :goto_0

    .line 69
    .restart local v0    # "decodeBuffer":Ljava/nio/ByteBuffer;
    .restart local v2    # "decoded":Z
    .restart local v5    # "remainderLenght":I
    .restart local v6    # "result":Ljava/nio/CharBuffer;
    :catch_0
    move-exception v3

    .line 70
    .local v3, "e":Ljava/nio/charset/CharacterCodingException;
    add-int/lit8 v5, v5, 0x1

    .line 71
    sub-int v7, p2, v5

    invoke-static {v1, v8, v7}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 72
    goto :goto_1

    .line 74
    .end local v3    # "e":Ljava/nio/charset/CharacterCodingException;
    :cond_1
    if-eqz v2, :cond_2

    if-lez v5, :cond_2

    const/4 v4, 0x1

    .line 75
    .local v4, "hasRemainder":Z
    :goto_2
    if-eqz v4, :cond_3

    .line 76
    new-array v7, v5, [B

    iput-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    .line 77
    sub-int v7, p2, v5

    iget-object v9, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    invoke-static {v1, v7, v9, v8, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 82
    :goto_3
    if-nez v2, :cond_4

    .line 83
    const-string v7, "ReactNative"

    const-string v8, "failed to decode string from byte array"

    invoke-static {v7, v8}, Lcom/facebook/common/logging/FLog;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    const-string v7, ""

    .line 86
    :goto_4
    return-object v7

    .end local v4    # "hasRemainder":Z
    :cond_2
    move v4, v8

    .line 74
    goto :goto_2

    .line 79
    .restart local v4    # "hasRemainder":Z
    :cond_3
    const/4 v7, 0x0

    iput-object v7, p0, Lcom/facebook/react/modules/network/ProgressiveStringDecoder;->remainder:[B

    goto :goto_3

    .line 86
    :cond_4
    new-instance v7, Ljava/lang/String;

    invoke-virtual {v6}, Ljava/nio/CharBuffer;->array()[C

    move-result-object v9

    invoke-virtual {v6}, Ljava/nio/CharBuffer;->length()I

    move-result v10

    invoke-direct {v7, v9, v8, v10}, Ljava/lang/String;-><init>([CII)V

    goto :goto_4
.end method
