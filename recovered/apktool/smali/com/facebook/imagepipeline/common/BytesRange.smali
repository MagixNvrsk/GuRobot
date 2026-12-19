.class public Lcom/facebook/imagepipeline/common/BytesRange;
.super Ljava/lang/Object;
.source "BytesRange.java"


# annotations
.annotation build Ljavax/annotation/concurrent/Immutable;
.end annotation


# static fields
.field public static final TO_END_OF_CONTENT:I = 0x7fffffff

.field private static sHeaderParsingRegEx:Ljava/util/regex/Pattern;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# instance fields
.field public final from:I

.field public final to:I


# direct methods
.method public constructor <init>(II)V
    .locals 0
    .param p1, "from"    # I
    .param p2, "to"    # I

    .prologue
    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    iput p1, p0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    .line 55
    iput p2, p0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    .line 56
    return-void
.end method

.method public static from(I)Lcom/facebook/imagepipeline/common/BytesRange;
    .locals 2
    .param p0, "from"    # I

    .prologue
    .line 111
    if-ltz p0, :cond_0

    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Lcom/facebook/common/internal/Preconditions;->checkArgument(Z)V

    .line 112
    new-instance v0, Lcom/facebook/imagepipeline/common/BytesRange;

    const v1, 0x7fffffff

    invoke-direct {v0, p0, v1}, Lcom/facebook/imagepipeline/common/BytesRange;-><init>(II)V

    return-object v0

    .line 111
    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static fromContentRangeHeader(Ljava/lang/String;)Lcom/facebook/imagepipeline/common/BytesRange;
    .locals 10
    .param p0, "header"    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    const/4 v5, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    .line 143
    if-nez p0, :cond_0

    .line 165
    :goto_0
    return-object v5

    .line 147
    :cond_0
    sget-object v6, Lcom/facebook/imagepipeline/common/BytesRange;->sHeaderParsingRegEx:Ljava/util/regex/Pattern;

    if-nez v6, :cond_1

    .line 148
    const-string v6, "[-/ ]"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    sput-object v6, Lcom/facebook/imagepipeline/common/BytesRange;->sHeaderParsingRegEx:Ljava/util/regex/Pattern;

    .line 152
    :cond_1
    :try_start_0
    sget-object v6, Lcom/facebook/imagepipeline/common/BytesRange;->sHeaderParsingRegEx:Ljava/util/regex/Pattern;

    invoke-virtual {v6, p0}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    move-result-object v1

    .line 153
    .local v1, "headerParts":[Ljava/lang/String;
    array-length v6, v1

    const/4 v9, 0x4

    if-ne v6, v9, :cond_2

    move v6, v7

    :goto_1
    invoke-static {v6}, Lcom/facebook/common/internal/Preconditions;->checkArgument(Z)V

    .line 154
    const/4 v6, 0x0

    aget-object v6, v1, v6

    const-string v9, "bytes"

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    invoke-static {v6}, Lcom/facebook/common/internal/Preconditions;->checkArgument(Z)V

    .line 156
    const/4 v6, 0x1

    aget-object v6, v1, v6

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 157
    .local v0, "from":I
    const/4 v6, 0x2

    aget-object v6, v1, v6

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    .line 158
    .local v3, "to":I
    const/4 v6, 0x3

    aget-object v6, v1, v6

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    .line 159
    .local v2, "length":I
    if-le v3, v0, :cond_3

    move v6, v7

    :goto_2
    invoke-static {v6}, Lcom/facebook/common/internal/Preconditions;->checkArgument(Z)V

    .line 160
    if-le v2, v3, :cond_4

    move v6, v7

    :goto_3
    invoke-static {v6}, Lcom/facebook/common/internal/Preconditions;->checkArgument(Z)V

    .line 162
    add-int/lit8 v6, v2, -0x1

    if-ge v3, v6, :cond_5

    .line 163
    new-instance v6, Lcom/facebook/imagepipeline/common/BytesRange;

    invoke-direct {v6, v0, v3}, Lcom/facebook/imagepipeline/common/BytesRange;-><init>(II)V

    move-object v5, v6

    goto :goto_0

    .end local v0    # "from":I
    .end local v2    # "length":I
    .end local v3    # "to":I
    :cond_2
    move v6, v8

    .line 153
    goto :goto_1

    .restart local v0    # "from":I
    .restart local v2    # "length":I
    .restart local v3    # "to":I
    :cond_3
    move v6, v8

    .line 159
    goto :goto_2

    :cond_4
    move v6, v8

    .line 160
    goto :goto_3

    .line 165
    :cond_5
    new-instance v6, Lcom/facebook/imagepipeline/common/BytesRange;

    const v9, 0x7fffffff

    invoke-direct {v6, v0, v9}, Lcom/facebook/imagepipeline/common/BytesRange;-><init>(II)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v5, v6

    goto :goto_0

    .line 167
    .end local v0    # "from":I
    .end local v1    # "headerParts":[Ljava/lang/String;
    .end local v2    # "length":I
    .end local v3    # "to":I
    :catch_0
    move-exception v4

    .line 168
    .local v4, "x":Ljava/lang/IllegalArgumentException;
    new-instance v6, Ljava/lang/IllegalArgumentException;

    check-cast v5, Ljava/util/Locale;

    const-string v9, "Invalid Content-Range header value: \"%s\""

    new-array v7, v7, [Ljava/lang/Object;

    aput-object p0, v7, v8

    .line 169
    invoke-static {v5, v9, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v5, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v6
.end method

.method public static toMax(I)Lcom/facebook/imagepipeline/common/BytesRange;
    .locals 2
    .param p0, "to"    # I

    .prologue
    const/4 v1, 0x0

    .line 122
    if-lez p0, :cond_0

    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Lcom/facebook/common/internal/Preconditions;->checkArgument(Z)V

    .line 123
    new-instance v0, Lcom/facebook/imagepipeline/common/BytesRange;

    invoke-direct {v0, v1, p0}, Lcom/facebook/imagepipeline/common/BytesRange;-><init>(II)V

    return-object v0

    :cond_0
    move v0, v1

    .line 122
    goto :goto_0
.end method

.method private static valueOrEmpty(I)Ljava/lang/String;
    .locals 1
    .param p0, "n"    # I

    .prologue
    .line 81
    const v0, 0x7fffffff

    if-ne p0, v0, :cond_0

    .line 82
    const-string v0, ""

    .line 84
    :goto_0
    return-object v0

    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0
.end method


# virtual methods
.method public contains(Lcom/facebook/imagepipeline/common/BytesRange;)Z
    .locals 3
    .param p1, "compare"    # Lcom/facebook/imagepipeline/common/BytesRange;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 68
    if-nez p1, :cond_1

    .line 72
    :cond_0
    :goto_0
    return v0

    :cond_1
    iget v1, p0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    iget v2, p1, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    if-gt v1, v2, :cond_0

    iget v1, p0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    iget v2, p1, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    if-lt v1, v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5
    .param p1, "other"    # Ljava/lang/Object;

    .prologue
    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 89
    if-ne p1, p0, :cond_1

    .line 96
    :cond_0
    :goto_0
    return v1

    .line 92
    :cond_1
    instance-of v3, p1, Lcom/facebook/imagepipeline/common/BytesRange;

    if-nez v3, :cond_2

    move v1, v2

    .line 93
    goto :goto_0

    :cond_2
    move-object v0, p1

    .line 95
    check-cast v0, Lcom/facebook/imagepipeline/common/BytesRange;

    .line 96
    .local v0, "that":Lcom/facebook/imagepipeline/common/BytesRange;
    iget v3, p0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    iget v4, v0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    if-ne v3, v4, :cond_3

    iget v3, p0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    iget v4, v0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    if-eq v3, v4, :cond_0

    :cond_3
    move v1, v2

    goto :goto_0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 101
    iget v0, p0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    iget v1, p0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    invoke-static {v0, v1}, Lcom/facebook/common/util/HashCodeUtil;->hashCode(II)I

    move-result v0

    return v0
.end method

.method public toHttpRangeHeaderValue()Ljava/lang/String;
    .locals 5

    .prologue
    .line 59
    const/4 v0, 0x0

    check-cast v0, Ljava/util/Locale;

    const-string v1, "bytes=%s-%s"

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    iget v4, p0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    invoke-static {v4}, Lcom/facebook/imagepipeline/common/BytesRange;->valueOrEmpty(I)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    const/4 v3, 0x1

    iget v4, p0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    invoke-static {v4}, Lcom/facebook/imagepipeline/common/BytesRange;->valueOrEmpty(I)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    invoke-static {v0, v1, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 77
    const/4 v0, 0x0

    check-cast v0, Ljava/util/Locale;

    const-string v1, "%s-%s"

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    iget v4, p0, Lcom/facebook/imagepipeline/common/BytesRange;->from:I

    invoke-static {v4}, Lcom/facebook/imagepipeline/common/BytesRange;->valueOrEmpty(I)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    const/4 v3, 0x1

    iget v4, p0, Lcom/facebook/imagepipeline/common/BytesRange;->to:I

    invoke-static {v4}, Lcom/facebook/imagepipeline/common/BytesRange;->valueOrEmpty(I)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    invoke-static {v0, v1, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
