.class public Lcom/BV/LinearGradient/LinearGradientView;
.super Landroid/view/View;
.source "LinearGradientView.java"


# instance fields
.field private mAngle:F

.field private mAngleCenter:[F

.field private mBorderRadii:[F

.field private mColors:[I

.field private mEndPos:[F

.field private mLocations:[F

.field private final mPaint:Landroid/graphics/Paint;

.field private mPathForBorderRadius:Landroid/graphics/Path;

.field private mShader:Landroid/graphics/LinearGradient;

.field private mSize:[I

.field private mStartPos:[F

.field private mTempRectForBorderRadius:Landroid/graphics/RectF;

.field private mUseAngle:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    .prologue
    const/4 v2, 0x2

    .line 34
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 17
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPaint:Landroid/graphics/Paint;

    .line 23
    new-array v0, v2, [F

    fill-array-data v0, :array_0

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mStartPos:[F

    .line 24
    new-array v0, v2, [F

    fill-array-data v0, :array_1

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mEndPos:[F

    .line 26
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mUseAngle:Z

    .line 27
    new-array v0, v2, [F

    fill-array-data v0, :array_2

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    .line 28
    const/high16 v0, 0x42340000    # 45.0f

    iput v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngle:F

    .line 29
    new-array v0, v2, [I

    fill-array-data v0, :array_3

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    .line 30
    const/16 v0, 0x8

    new-array v0, v0, [F

    fill-array-data v0, :array_4

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mBorderRadii:[F

    .line 35
    return-void

    .line 23
    nop

    :array_0
    .array-data 4
        0x0
        0x0
    .end array-data

    .line 24
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 27
    :array_2
    .array-data 4
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data

    .line 29
    :array_3
    .array-data 4
        0x0
        0x0
    .end array-data

    .line 30
    :array_4
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method private calculateGradientLocationWithAngle(F)[F
    .locals 6
    .param p1, "angle"    # F

    .prologue
    .line 101
    const/high16 v2, 0x42b40000    # 90.0f

    sub-float v2, p1, v2

    const v3, 0x3c8efa35

    mul-float v0, v2, v3

    .line 102
    .local v0, "angleRad":F
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    double-to-float v1, v2

    .line 104
    .local v1, "length":F
    const/4 v2, 0x2

    new-array v2, v2, [F

    const/4 v3, 0x0

    float-to-double v4, v0

    .line 105
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    move-result-wide v4

    double-to-float v4, v4

    mul-float/2addr v4, v1

    aput v4, v2, v3

    const/4 v3, 0x1

    float-to-double v4, v0

    .line 106
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    move-result-wide v4

    double-to-float v4, v4

    mul-float/2addr v4, v1

    aput v4, v2, v3

    .line 104
    return-object v2
.end method

.method private drawGradient()V
    .locals 11

    .prologue
    const/4 v3, 0x2

    const/high16 v2, 0x40000000    # 2.0f

    const/4 v6, 0x1

    const/4 v5, 0x0

    .line 112
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mColors:[I

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mLocations:[F

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mColors:[I

    array-length v0, v0

    iget-object v1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mLocations:[F

    array-length v1, v1

    if-eq v0, v1, :cond_1

    .line 140
    :cond_0
    :goto_0
    return-void

    .line 115
    :cond_1
    iget-object v10, p0, Lcom/BV/LinearGradient/LinearGradientView;->mStartPos:[F

    .line 116
    .local v10, "startPos":[F
    iget-object v9, p0, Lcom/BV/LinearGradient/LinearGradientView;->mEndPos:[F

    .line 118
    .local v9, "endPos":[F
    iget-boolean v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mUseAngle:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    if-eqz v0, :cond_2

    .line 119
    iget v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngle:F

    invoke-direct {p0, v0}, Lcom/BV/LinearGradient/LinearGradientView;->calculateGradientLocationWithAngle(F)[F

    move-result-object v8

    .line 120
    .local v8, "angleSize":[F
    new-array v10, v3, [F

    .end local v10    # "startPos":[F
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    aget v0, v0, v5

    aget v1, v8, v5

    div-float/2addr v1, v2

    sub-float/2addr v0, v1

    aput v0, v10, v5

    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    aget v0, v0, v6

    aget v1, v8, v6

    div-float/2addr v1, v2

    sub-float/2addr v0, v1

    aput v0, v10, v6

    .line 124
    .restart local v10    # "startPos":[F
    new-array v9, v3, [F

    .end local v9    # "endPos":[F
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    aget v0, v0, v5

    aget v1, v8, v5

    div-float/2addr v1, v2

    add-float/2addr v0, v1

    aput v0, v9, v5

    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    aget v0, v0, v6

    aget v1, v8, v6

    div-float/2addr v1, v2

    add-float/2addr v0, v1

    aput v0, v9, v6

    .line 130
    .end local v8    # "angleSize":[F
    .restart local v9    # "endPos":[F
    :cond_2
    new-instance v0, Landroid/graphics/LinearGradient;

    aget v1, v10, v5

    iget-object v2, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    aget v2, v2, v5

    int-to-float v2, v2

    mul-float/2addr v1, v2

    aget v2, v10, v6

    iget-object v3, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    aget v3, v3, v6

    int-to-float v3, v3

    mul-float/2addr v2, v3

    aget v3, v9, v5

    iget-object v4, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    aget v4, v4, v5

    int-to-float v4, v4

    mul-float/2addr v3, v4

    aget v4, v9, v6

    iget-object v5, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    aget v5, v5, v6

    int-to-float v5, v5

    mul-float/2addr v4, v5

    iget-object v5, p0, Lcom/BV/LinearGradient/LinearGradientView;->mColors:[I

    iget-object v6, p0, Lcom/BV/LinearGradient/LinearGradientView;->mLocations:[F

    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mShader:Landroid/graphics/LinearGradient;

    .line 138
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPaint:Landroid/graphics/Paint;

    iget-object v1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mShader:Landroid/graphics/LinearGradient;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 139
    invoke-virtual {p0}, Lcom/BV/LinearGradient/LinearGradientView;->invalidate()V

    goto :goto_0
.end method

.method private updatePath()V
    .locals 5

    .prologue
    const/4 v4, 0x0

    .line 143
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPathForBorderRadius:Landroid/graphics/Path;

    if-nez v0, :cond_0

    .line 144
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPathForBorderRadius:Landroid/graphics/Path;

    .line 145
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mTempRectForBorderRadius:Landroid/graphics/RectF;

    .line 147
    :cond_0
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPathForBorderRadius:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 148
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mTempRectForBorderRadius:Landroid/graphics/RectF;

    iget-object v1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    const/4 v2, 0x0

    aget v1, v1, v2

    int-to-float v1, v1

    iget-object v2, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    const/4 v3, 0x1

    aget v2, v2, v3

    int-to-float v2, v2

    invoke-virtual {v0, v4, v4, v1, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 149
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPathForBorderRadius:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mTempRectForBorderRadius:Landroid/graphics/RectF;

    iget-object v2, p0, Lcom/BV/LinearGradient/LinearGradientView;->mBorderRadii:[F

    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 153
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 2
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .prologue
    .line 157
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 158
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPathForBorderRadius:Landroid/graphics/Path;

    if-nez v0, :cond_0

    .line 159
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 163
    :goto_0
    return-void

    .line 161
    :cond_0
    iget-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPathForBorderRadius:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_0
.end method

.method protected onSizeChanged(IIII)V
    .locals 2
    .param p1, "w"    # I
    .param p2, "h"    # I
    .param p3, "oldw"    # I
    .param p4, "oldh"    # I

    .prologue
    .line 95
    const/4 v0, 0x2

    new-array v0, v0, [I

    const/4 v1, 0x0

    aput p1, v0, v1

    const/4 v1, 0x1

    aput p2, v0, v1

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mSize:[I

    .line 96
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->updatePath()V

    .line 97
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 98
    return-void
.end method

.method public setAngle(F)V
    .locals 0
    .param p1, "angle"    # F

    .prologue
    .line 78
    iput p1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngle:F

    .line 79
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 80
    return-void
.end method

.method public setAngleCenter(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 6
    .param p1, "in"    # Lcom/facebook/react/bridge/ReadableArray;

    .prologue
    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 73
    const/4 v0, 0x2

    new-array v0, v0, [F

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v1, v2

    aput v1, v0, v4

    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v1, v2

    aput v1, v0, v5

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mAngleCenter:[F

    .line 74
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 75
    return-void
.end method

.method public setBorderRadii(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 4
    .param p1, "borderRadii"    # Lcom/facebook/react/bridge/ReadableArray;

    .prologue
    .line 83
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    new-array v0, v2, [F

    .line 84
    .local v0, "_radii":[F
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_0

    .line 86
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v2, v2

    invoke-static {v2}, Lcom/facebook/react/uimanager/PixelUtil;->toPixelFromDIP(F)F

    move-result v2

    aput v2, v0, v1

    .line 84
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 88
    :cond_0
    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mBorderRadii:[F

    .line 89
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->updatePath()V

    .line 90
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 91
    return-void
.end method

.method public setColors(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 3
    .param p1, "colors"    # Lcom/facebook/react/bridge/ReadableArray;

    .prologue
    .line 48
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    new-array v0, v2, [I

    .line 49
    .local v0, "_colors":[I
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_0

    .line 51
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v2

    aput v2, v0, v1

    .line 49
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 53
    :cond_0
    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mColors:[I

    .line 54
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 55
    return-void
.end method

.method public setEndPosition(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 6
    .param p1, "endPos"    # Lcom/facebook/react/bridge/ReadableArray;

    .prologue
    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 43
    const/4 v0, 0x2

    new-array v0, v0, [F

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v1, v2

    aput v1, v0, v4

    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v1, v2

    aput v1, v0, v5

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mEndPos:[F

    .line 44
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 45
    return-void
.end method

.method public setLocations(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 4
    .param p1, "locations"    # Lcom/facebook/react/bridge/ReadableArray;

    .prologue
    .line 58
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    new-array v0, v2, [F

    .line 59
    .local v0, "_locations":[F
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_0

    .line 61
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v2, v2

    aput v2, v0, v1

    .line 59
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 63
    :cond_0
    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mLocations:[F

    .line 64
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 65
    return-void
.end method

.method public setStartPosition(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 6
    .param p1, "startPos"    # Lcom/facebook/react/bridge/ReadableArray;

    .prologue
    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 38
    const/4 v0, 0x2

    new-array v0, v0, [F

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v1, v2

    aput v1, v0, v4

    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    double-to-float v1, v2

    aput v1, v0, v5

    iput-object v0, p0, Lcom/BV/LinearGradient/LinearGradientView;->mStartPos:[F

    .line 39
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 40
    return-void
.end method

.method public setUseAngle(Z)V
    .locals 0
    .param p1, "useAngle"    # Z

    .prologue
    .line 68
    iput-boolean p1, p0, Lcom/BV/LinearGradient/LinearGradientView;->mUseAngle:Z

    .line 69
    invoke-direct {p0}, Lcom/BV/LinearGradient/LinearGradientView;->drawGradient()V

    .line 70
    return-void
.end method
