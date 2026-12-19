.class public Lcom/facebook/react/views/text/CustomLineHeightSpan;
.super Ljava/lang/Object;
.source "CustomLineHeightSpan.java"

# interfaces
.implements Landroid/text/style/LineHeightSpan;


# instance fields
.field private final mHeight:I


# direct methods
.method constructor <init>(F)V
    .locals 2
    .param p1, "height"    # F

    .prologue
    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int v0, v0

    iput v0, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    .line 22
    return-void
.end method


# virtual methods
.method public chooseHeight(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V
    .locals 7
    .param p1, "text"    # Ljava/lang/CharSequence;
    .param p2, "start"    # I
    .param p3, "end"    # I
    .param p4, "spanstartv"    # I
    .param p5, "v"    # I
    .param p6, "fm"    # Landroid/graphics/Paint$FontMetricsInt;

    .prologue
    const/high16 v6, 0x40000000    # 2.0f

    .line 37
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iget v2, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    if-le v1, v2, :cond_0

    .line 39
    iget v1, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    iget v2, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 40
    const/4 v1, 0x0

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 63
    :goto_0
    return-void

    .line 41
    :cond_0
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    neg-int v1, v1

    iget v2, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    add-int/2addr v1, v2

    iget v2, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    if-le v1, v2, :cond_1

    .line 43
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 44
    iget v1, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    neg-int v1, v1

    iget v2, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    add-int/2addr v1, v2

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    goto :goto_0

    .line 45
    :cond_1
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    neg-int v1, v1

    iget v2, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    add-int/2addr v1, v2

    iget v2, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    if-le v1, v2, :cond_2

    .line 47
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 48
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iget v2, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    add-int/2addr v1, v2

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    goto :goto_0

    .line 49
    :cond_2
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    neg-int v1, v1

    iget v2, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    add-int/2addr v1, v2

    iget v2, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    if-le v1, v2, :cond_3

    .line 51
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    iget v2, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    sub-int/2addr v1, v2

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    goto :goto_0

    .line 54
    :cond_3
    iget v1, p0, Lcom/facebook/react/views/text/CustomLineHeightSpan;->mHeight:I

    iget v2, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    neg-int v2, v2

    iget v3, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    add-int/2addr v2, v3

    sub-int v0, v1, v2

    .line 58
    .local v0, "additional":I
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    int-to-double v2, v1

    int-to-float v1, v0

    div-float/2addr v1, v6

    float-to-double v4, v1

    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v4

    sub-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 59
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    int-to-double v2, v1

    int-to-float v1, v0

    div-float/2addr v1, v6

    float-to-double v4, v1

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    add-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 60
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 61
    iget v1, p6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    iput v1, p6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    goto :goto_0
.end method
