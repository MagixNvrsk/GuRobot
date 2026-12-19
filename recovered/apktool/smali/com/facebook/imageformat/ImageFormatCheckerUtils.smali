.class public Lcom/facebook/imageformat/ImageFormatCheckerUtils;
.super Ljava/lang/Object;
.source "ImageFormatCheckerUtils.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 102
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static asciiBytes(Ljava/lang/String;)[B
    .locals 3
    .param p0, "value"    # Ljava/lang/String;

    .prologue
    .line 25
    invoke-static {p0}, Lcom/facebook/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    :try_start_0
    const-string v1, "ASCII"

    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v1

    return-object v1

    .line 28
    :catch_0
    move-exception v0

    .line 30
    .local v0, "uee":Ljava/io/UnsupportedEncodingException;
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "ASCII not found!"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public static indexOfPattern([BI[BI)I
    .locals 9
    .param p0, "byteArray"    # [B
    .param p1, "byteArrayLen"    # I
    .param p2, "pattern"    # [B
    .param p3, "patternLen"    # I

    .prologue
    const/4 v6, -0x1

    .line 70
    invoke-static {p0}, Lcom/facebook/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    invoke-static {p2}, Lcom/facebook/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    if-le p3, p1, :cond_1

    move v2, v6

    .line 99
    :cond_0
    :goto_0
    return v2

    .line 76
    :cond_1
    const/4 v7, 0x0

    aget-byte v1, p2, v7

    .line 77
    .local v1, "first":B
    sub-int v5, p1, p3

    .line 79
    .local v5, "max":I
    const/4 v2, 0x0

    .local v2, "i":I
    :goto_1
    if-gt v2, v5, :cond_6

    .line 81
    aget-byte v7, p0, v2

    if-eq v7, v1, :cond_3

    .line 82
    :cond_2
    add-int/lit8 v2, v2, 0x1

    if-gt v2, v5, :cond_3

    aget-byte v7, p0, v2

    if-ne v7, v1, :cond_2

    .line 87
    :cond_3
    if-gt v2, v5, :cond_5

    .line 88
    add-int/lit8 v3, v2, 0x1

    .line 89
    .local v3, "j":I
    add-int v7, v3, p3

    add-int/lit8 v0, v7, -0x1

    .line 90
    .local v0, "end":I
    const/4 v4, 0x1

    .local v4, "k":I
    :goto_2
    if-ge v3, v0, :cond_4

    aget-byte v7, p0, v3

    aget-byte v8, p2, v4

    if-ne v7, v8, :cond_4

    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 93
    :cond_4
    if-eq v3, v0, :cond_0

    .line 79
    .end local v0    # "end":I
    .end local v3    # "j":I
    .end local v4    # "k":I
    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_6
    move v2, v6

    .line 99
    goto :goto_0
.end method

.method public static startsWithPattern([B[B)Z
    .locals 4
    .param p0, "byteArray"    # [B
    .param p1, "pattern"    # [B

    .prologue
    const/4 v1, 0x0

    .line 44
    invoke-static {p0}, Lcom/facebook/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-static {p1}, Lcom/facebook/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    array-length v2, p1

    array-length v3, p0

    if-le v2, v3, :cond_1

    .line 56
    :cond_0
    :goto_0
    return v1

    .line 50
    :cond_1
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_1
    array-length v2, p1

    if-ge v0, v2, :cond_2

    .line 51
    aget-byte v2, p0, v0

    aget-byte v3, p1, v0

    if-ne v2, v3, :cond_0

    .line 50
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 56
    :cond_2
    const/4 v1, 0x1

    goto :goto_0
.end method
