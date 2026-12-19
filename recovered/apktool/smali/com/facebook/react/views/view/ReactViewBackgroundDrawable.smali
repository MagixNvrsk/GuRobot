.class public Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;
.super Landroid/graphics/drawable/Drawable;
.source "ReactViewBackgroundDrawable.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;,
        Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;
    }
.end annotation


# static fields
.field private static final ALL_BITS_SET:I = -0x1

.field private static final ALL_BITS_UNSET:I = 0x0

.field private static final DEFAULT_BORDER_ALPHA:I = 0xff

.field private static final DEFAULT_BORDER_COLOR:I = -0x1000000

.field private static final DEFAULT_BORDER_RGB:I


# instance fields
.field private mAlpha:I

.field private mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mBorderCornerRadii:[F
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mBorderRGB:Lcom/facebook/react/uimanager/Spacing;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mBorderRadius:F

.field private mBorderStyle:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mBorderWidth:Lcom/facebook/react/uimanager/Spacing;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mCenterDrawPath:Landroid/graphics/Path;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mColor:I

.field private final mContext:Landroid/content/Context;

.field private mInnerBottomLeftCorner:Landroid/graphics/PointF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mInnerBottomRightCorner:Landroid/graphics/PointF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mInnerClipPathForBorderRadius:Landroid/graphics/Path;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mInnerTopLeftCorner:Landroid/graphics/PointF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mInnerTopRightCorner:Landroid/graphics/PointF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mLayoutDirection:I

.field private mNeedUpdatePathForBorderRadius:Z

.field private mOuterClipPathForBorderRadius:Landroid/graphics/Path;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private final mPaint:Landroid/graphics/Paint;

.field private mPathEffectForBorderStyle:Landroid/graphics/PathEffect;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mPathForBorder:Landroid/graphics/Path;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mPathForBorderRadiusOutline:Landroid/graphics/Path;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mTempRectForBorderRadiusOutline:Landroid/graphics/RectF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field private mTempRectForCenterDrawPath:Landroid/graphics/RectF;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    .prologue
    const/4 v2, 0x0

    .line 125
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 102
    iput-boolean v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    .line 103
    const v0, 0x6258d727    # 1.0E21f

    iput v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    .line 106
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    .line 107
    iput v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mColor:I

    .line 108
    const/16 v0, 0xff

    iput v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    .line 126
    iput-object p1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mContext:Landroid/content/Context;

    .line 127
    return-void
.end method

.method private static colorFromAlphaAndRGBComponents(FF)I
    .locals 4
    .param p0, "alpha"    # F
    .param p1, "rgb"    # F

    .prologue
    .line 1210
    const v2, 0xffffff

    float-to-int v3, p1

    and-int v1, v2, v3

    .line 1211
    .local v1, "rgbComponent":I
    const/high16 v2, -0x1000000

    float-to-int v3, p0

    shl-int/lit8 v3, v3, 0x18

    and-int v0, v2, v3

    .line 1213
    .local v0, "alphaComponent":I
    or-int v2, v1, v0

    return v2
.end method

.method private drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V
    .locals 2
    .param p1, "canvas"    # Landroid/graphics/Canvas;
    .param p2, "fillColor"    # I
    .param p3, "x1"    # F
    .param p4, "y1"    # F
    .param p5, "x2"    # F
    .param p6, "y2"    # F
    .param p7, "x3"    # F
    .param p8, "y3"    # F
    .param p9, "x4"    # F
    .param p10, "y4"    # F

    .prologue
    .line 1182
    if-nez p2, :cond_0

    .line 1198
    :goto_0
    return-void

    .line 1186
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    if-nez v0, :cond_1

    .line 1187
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    .line 1190
    :cond_1
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 1191
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 1192
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    invoke-virtual {v0, p3, p4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 1193
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    invoke-virtual {v0, p5, p6}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1194
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    invoke-virtual {v0, p7, p8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1195
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    invoke-virtual {v0, p9, p10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1196
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    invoke-virtual {v0, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1197
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorder:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_0
.end method

.method private drawRectangularBackgroundWithBorders(Landroid/graphics/Canvas;)V
    .locals 43
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .prologue
    .line 1003
    move-object/from16 v0, p0

    iget v9, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mColor:I

    move-object/from16 v0, p0

    iget v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    invoke-static {v9, v10}, Lcom/facebook/react/views/view/ColorUtil;->multiplyColorAlpha(II)I

    move-result v41

    .line 1004
    .local v41, "useColor":I
    invoke-static/range {v41 .. v41}, Landroid/graphics/Color;->alpha(I)I

    move-result v9

    if-eqz v9, :cond_0

    .line 1005
    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move/from16 v0, v41

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 1006
    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    sget-object v10, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v9, v10}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1007
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v9

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v9, v10}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 1010
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getDirectionAwareBorderInsets()Landroid/graphics/RectF;

    move-result-object v20

    .line 1012
    .local v20, "borderWidth":Landroid/graphics/RectF;
    move-object/from16 v0, v20

    iget v9, v0, Landroid/graphics/RectF;->left:F

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 1013
    .local v1, "borderLeft":I
    move-object/from16 v0, v20

    iget v9, v0, Landroid/graphics/RectF;->top:F

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v2

    .line 1014
    .local v2, "borderTop":I
    move-object/from16 v0, v20

    iget v9, v0, Landroid/graphics/RectF;->right:F

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v3

    .line 1015
    .local v3, "borderRight":I
    move-object/from16 v0, v20

    iget v9, v0, Landroid/graphics/RectF;->bottom:F

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v4

    .line 1018
    .local v4, "borderBottom":I
    if-gtz v1, :cond_1

    if-gtz v3, :cond_1

    if-gtz v2, :cond_1

    if-lez v4, :cond_8

    .line 1019
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v23

    .line 1021
    .local v23, "bounds":Landroid/graphics/Rect;
    const/4 v9, 0x0

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v5

    .line 1022
    .local v5, "colorLeft":I
    const/4 v9, 0x1

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v6

    .line 1023
    .local v6, "colorTop":I
    const/4 v9, 0x2

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v7

    .line 1024
    .local v7, "colorRight":I
    const/4 v9, 0x3

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v8

    .line 1026
    .local v8, "colorBottom":I
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v10, 0x11

    if-lt v9, v10, :cond_4

    .line 1027
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getResolvedLayoutDirection()I

    move-result v9

    const/4 v10, 0x1

    if-ne v9, v10, :cond_9

    const/16 v34, 0x1

    .line 1028
    .local v34, "isRTL":Z
    :goto_0
    const/4 v9, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v25

    .line 1029
    .local v25, "colorStart":I
    const/4 v9, 0x5

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v24

    .line 1031
    .local v24, "colorEnd":I
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->getInstance()Lcom/facebook/react/modules/i18nmanager/I18nUtil;

    move-result-object v9

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mContext:Landroid/content/Context;

    invoke-virtual {v9, v10}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->doLeftAndRightSwapInRTL(Landroid/content/Context;)Z

    move-result v9

    if-eqz v9, :cond_c

    .line 1032
    const/4 v9, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v9

    if-nez v9, :cond_2

    .line 1033
    move/from16 v25, v5

    .line 1036
    :cond_2
    const/4 v9, 0x5

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v9

    if-nez v9, :cond_3

    .line 1037
    move/from16 v24, v7

    .line 1040
    :cond_3
    if-eqz v34, :cond_a

    move/from16 v26, v24

    .line 1041
    .local v26, "directionAwareColorLeft":I
    :goto_1
    if-eqz v34, :cond_b

    move/from16 v27, v25

    .line 1043
    .local v27, "directionAwareColorRight":I
    :goto_2
    move/from16 v5, v26

    .line 1044
    move/from16 v7, v27

    .line 1064
    .end local v24    # "colorEnd":I
    .end local v25    # "colorStart":I
    .end local v26    # "directionAwareColorLeft":I
    .end local v27    # "directionAwareColorRight":I
    .end local v34    # "isRTL":Z
    :cond_4
    :goto_3
    move-object/from16 v0, v23

    iget v0, v0, Landroid/graphics/Rect;->left:I

    move/from16 v35, v0

    .line 1065
    .local v35, "left":I
    move-object/from16 v0, v23

    iget v0, v0, Landroid/graphics/Rect;->top:I

    move/from16 v39, v0

    .line 1068
    .local v39, "top":I
    invoke-static/range {v1 .. v8}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->fastBorderCompatibleColorOrZero(IIIIIIII)I

    move-result v28

    .line 1077
    .local v28, "fastBorderColor":I
    if-eqz v28, :cond_12

    .line 1078
    invoke-static/range {v28 .. v28}, Landroid/graphics/Color;->alpha(I)I

    move-result v9

    if-eqz v9, :cond_8

    .line 1080
    move-object/from16 v0, v23

    iget v0, v0, Landroid/graphics/Rect;->right:I

    move/from16 v37, v0

    .line 1081
    .local v37, "right":I
    move-object/from16 v0, v23

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    move/from16 v21, v0

    .line 1083
    .local v21, "bottom":I
    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move/from16 v0, v28

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 1084
    if-lez v1, :cond_5

    .line 1085
    add-int v36, v35, v1

    .line 1086
    .local v36, "leftInset":I
    move/from16 v0, v35

    int-to-float v10, v0

    move/from16 v0, v39

    int-to-float v11, v0

    move/from16 v0, v36

    int-to-float v12, v0

    sub-int v9, v21, v4

    int-to-float v13, v9

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v9, p1

    invoke-virtual/range {v9 .. v14}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 1088
    .end local v36    # "leftInset":I
    :cond_5
    if-lez v2, :cond_6

    .line 1089
    add-int v40, v39, v2

    .line 1090
    .local v40, "topInset":I
    add-int v9, v35, v1

    int-to-float v10, v9

    move/from16 v0, v39

    int-to-float v11, v0

    move/from16 v0, v37

    int-to-float v12, v0

    move/from16 v0, v40

    int-to-float v13, v0

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v9, p1

    invoke-virtual/range {v9 .. v14}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 1092
    .end local v40    # "topInset":I
    :cond_6
    if-lez v3, :cond_7

    .line 1093
    sub-int v38, v37, v3

    .line 1094
    .local v38, "rightInset":I
    move/from16 v0, v38

    int-to-float v10, v0

    add-int v9, v39, v2

    int-to-float v11, v9

    move/from16 v0, v37

    int-to-float v12, v0

    move/from16 v0, v21

    int-to-float v13, v0

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v9, p1

    invoke-virtual/range {v9 .. v14}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 1096
    .end local v38    # "rightInset":I
    :cond_7
    if-lez v4, :cond_8

    .line 1097
    sub-int v22, v21, v4

    .line 1098
    .local v22, "bottomInset":I
    move/from16 v0, v35

    int-to-float v10, v0

    move/from16 v0, v22

    int-to-float v11, v0

    sub-int v9, v37, v3

    int-to-float v12, v9

    move/from16 v0, v21

    int-to-float v13, v0

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v9, p1

    invoke-virtual/range {v9 .. v14}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 1169
    .end local v5    # "colorLeft":I
    .end local v6    # "colorTop":I
    .end local v7    # "colorRight":I
    .end local v8    # "colorBottom":I
    .end local v21    # "bottom":I
    .end local v22    # "bottomInset":I
    .end local v23    # "bounds":Landroid/graphics/Rect;
    .end local v28    # "fastBorderColor":I
    .end local v35    # "left":I
    .end local v37    # "right":I
    .end local v39    # "top":I
    :cond_8
    :goto_4
    return-void

    .line 1027
    .restart local v5    # "colorLeft":I
    .restart local v6    # "colorTop":I
    .restart local v7    # "colorRight":I
    .restart local v8    # "colorBottom":I
    .restart local v23    # "bounds":Landroid/graphics/Rect;
    :cond_9
    const/16 v34, 0x0

    goto/16 :goto_0

    .restart local v24    # "colorEnd":I
    .restart local v25    # "colorStart":I
    .restart local v34    # "isRTL":Z
    :cond_a
    move/from16 v26, v25

    .line 1040
    goto/16 :goto_1

    .restart local v26    # "directionAwareColorLeft":I
    :cond_b
    move/from16 v27, v24

    .line 1041
    goto/16 :goto_2

    .line 1046
    .end local v26    # "directionAwareColorLeft":I
    :cond_c
    if-eqz v34, :cond_e

    move/from16 v26, v24

    .line 1047
    .restart local v26    # "directionAwareColorLeft":I
    :goto_5
    if-eqz v34, :cond_f

    move/from16 v27, v25

    .line 1049
    .restart local v27    # "directionAwareColorRight":I
    :goto_6
    const/4 v9, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v31

    .line 1050
    .local v31, "isColorStartDefined":Z
    const/4 v9, 0x5

    move-object/from16 v0, p0

    invoke-direct {v0, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v30

    .line 1051
    .local v30, "isColorEndDefined":Z
    if-eqz v34, :cond_10

    move/from16 v32, v30

    .line 1052
    .local v32, "isDirectionAwareColorLeftDefined":Z
    :goto_7
    if-eqz v34, :cond_11

    move/from16 v33, v31

    .line 1054
    .local v33, "isDirectionAwareColorRightDefined":Z
    :goto_8
    if-eqz v32, :cond_d

    .line 1055
    move/from16 v5, v26

    .line 1058
    :cond_d
    if-eqz v33, :cond_4

    .line 1059
    move/from16 v7, v27

    goto/16 :goto_3

    .end local v26    # "directionAwareColorLeft":I
    .end local v27    # "directionAwareColorRight":I
    .end local v30    # "isColorEndDefined":Z
    .end local v31    # "isColorStartDefined":Z
    .end local v32    # "isDirectionAwareColorLeftDefined":Z
    .end local v33    # "isDirectionAwareColorRightDefined":Z
    :cond_e
    move/from16 v26, v25

    .line 1046
    goto :goto_5

    .restart local v26    # "directionAwareColorLeft":I
    :cond_f
    move/from16 v27, v24

    .line 1047
    goto :goto_6

    .restart local v27    # "directionAwareColorRight":I
    .restart local v30    # "isColorEndDefined":Z
    .restart local v31    # "isColorStartDefined":Z
    :cond_10
    move/from16 v32, v31

    .line 1051
    goto :goto_7

    .restart local v32    # "isDirectionAwareColorLeftDefined":Z
    :cond_11
    move/from16 v33, v30

    .line 1052
    goto :goto_8

    .line 1108
    .end local v24    # "colorEnd":I
    .end local v25    # "colorStart":I
    .end local v26    # "directionAwareColorLeft":I
    .end local v27    # "directionAwareColorRight":I
    .end local v30    # "isColorEndDefined":Z
    .end local v31    # "isColorStartDefined":Z
    .end local v32    # "isDirectionAwareColorLeftDefined":Z
    .end local v34    # "isRTL":Z
    .restart local v28    # "fastBorderColor":I
    .restart local v35    # "left":I
    .restart local v39    # "top":I
    :cond_12
    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    const/4 v10, 0x0

    invoke-virtual {v9, v10}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 1110
    invoke-virtual/range {v23 .. v23}, Landroid/graphics/Rect;->width()I

    move-result v42

    .line 1111
    .local v42, "width":I
    invoke-virtual/range {v23 .. v23}, Landroid/graphics/Rect;->height()I

    move-result v29

    .line 1113
    .local v29, "height":I
    if-lez v1, :cond_13

    .line 1114
    move/from16 v0, v35

    int-to-float v12, v0

    .line 1115
    .local v12, "x1":F
    move/from16 v0, v39

    int-to-float v13, v0

    .line 1116
    .local v13, "y1":F
    add-int v9, v35, v1

    int-to-float v14, v9

    .line 1117
    .local v14, "x2":F
    add-int v9, v39, v2

    int-to-float v15, v9

    .line 1118
    .local v15, "y2":F
    add-int v9, v35, v1

    int-to-float v0, v9

    move/from16 v16, v0

    .line 1119
    .local v16, "x3":F
    add-int v9, v39, v29

    sub-int/2addr v9, v4

    int-to-float v0, v9

    move/from16 v17, v0

    .line 1120
    .local v17, "y3":F
    move/from16 v0, v35

    int-to-float v0, v0

    move/from16 v18, v0

    .line 1121
    .local v18, "x4":F
    add-int v9, v39, v29

    int-to-float v0, v9

    move/from16 v19, v0

    .local v19, "y4":F
    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move v11, v5

    .line 1123
    invoke-direct/range {v9 .. v19}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 1126
    .end local v12    # "x1":F
    .end local v13    # "y1":F
    .end local v14    # "x2":F
    .end local v15    # "y2":F
    .end local v16    # "x3":F
    .end local v17    # "y3":F
    .end local v18    # "x4":F
    .end local v19    # "y4":F
    :cond_13
    if-lez v2, :cond_14

    .line 1127
    move/from16 v0, v35

    int-to-float v12, v0

    .line 1128
    .restart local v12    # "x1":F
    move/from16 v0, v39

    int-to-float v13, v0

    .line 1129
    .restart local v13    # "y1":F
    add-int v9, v35, v1

    int-to-float v14, v9

    .line 1130
    .restart local v14    # "x2":F
    add-int v9, v39, v2

    int-to-float v15, v9

    .line 1131
    .restart local v15    # "y2":F
    add-int v9, v35, v42

    sub-int/2addr v9, v3

    int-to-float v0, v9

    move/from16 v16, v0

    .line 1132
    .restart local v16    # "x3":F
    add-int v9, v39, v2

    int-to-float v0, v9

    move/from16 v17, v0

    .line 1133
    .restart local v17    # "y3":F
    add-int v9, v35, v42

    int-to-float v0, v9

    move/from16 v18, v0

    .line 1134
    .restart local v18    # "x4":F
    move/from16 v0, v39

    int-to-float v0, v0

    move/from16 v19, v0

    .restart local v19    # "y4":F
    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move v11, v6

    .line 1136
    invoke-direct/range {v9 .. v19}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 1139
    .end local v12    # "x1":F
    .end local v13    # "y1":F
    .end local v14    # "x2":F
    .end local v15    # "y2":F
    .end local v16    # "x3":F
    .end local v17    # "y3":F
    .end local v18    # "x4":F
    .end local v19    # "y4":F
    :cond_14
    if-lez v3, :cond_15

    .line 1140
    add-int v9, v35, v42

    int-to-float v12, v9

    .line 1141
    .restart local v12    # "x1":F
    move/from16 v0, v39

    int-to-float v13, v0

    .line 1142
    .restart local v13    # "y1":F
    add-int v9, v35, v42

    int-to-float v14, v9

    .line 1143
    .restart local v14    # "x2":F
    add-int v9, v39, v29

    int-to-float v15, v9

    .line 1144
    .restart local v15    # "y2":F
    add-int v9, v35, v42

    sub-int/2addr v9, v3

    int-to-float v0, v9

    move/from16 v16, v0

    .line 1145
    .restart local v16    # "x3":F
    add-int v9, v39, v29

    sub-int/2addr v9, v4

    int-to-float v0, v9

    move/from16 v17, v0

    .line 1146
    .restart local v17    # "y3":F
    add-int v9, v35, v42

    sub-int/2addr v9, v3

    int-to-float v0, v9

    move/from16 v18, v0

    .line 1147
    .restart local v18    # "x4":F
    add-int v9, v39, v2

    int-to-float v0, v9

    move/from16 v19, v0

    .restart local v19    # "y4":F
    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move v11, v7

    .line 1149
    invoke-direct/range {v9 .. v19}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 1152
    .end local v12    # "x1":F
    .end local v13    # "y1":F
    .end local v14    # "x2":F
    .end local v15    # "y2":F
    .end local v16    # "x3":F
    .end local v17    # "y3":F
    .end local v18    # "x4":F
    .end local v19    # "y4":F
    :cond_15
    if-lez v4, :cond_16

    .line 1153
    move/from16 v0, v35

    int-to-float v12, v0

    .line 1154
    .restart local v12    # "x1":F
    add-int v9, v39, v29

    int-to-float v13, v9

    .line 1155
    .restart local v13    # "y1":F
    add-int v9, v35, v42

    int-to-float v14, v9

    .line 1156
    .restart local v14    # "x2":F
    add-int v9, v39, v29

    int-to-float v15, v9

    .line 1157
    .restart local v15    # "y2":F
    add-int v9, v35, v42

    sub-int/2addr v9, v3

    int-to-float v0, v9

    move/from16 v16, v0

    .line 1158
    .restart local v16    # "x3":F
    add-int v9, v39, v29

    sub-int/2addr v9, v4

    int-to-float v0, v9

    move/from16 v17, v0

    .line 1159
    .restart local v17    # "y3":F
    add-int v9, v35, v1

    int-to-float v0, v9

    move/from16 v18, v0

    .line 1160
    .restart local v18    # "x4":F
    add-int v9, v39, v29

    sub-int/2addr v9, v4

    int-to-float v0, v9

    move/from16 v19, v0

    .restart local v19    # "y4":F
    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move v11, v8

    .line 1162
    invoke-direct/range {v9 .. v19}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 1166
    .end local v12    # "x1":F
    .end local v13    # "y1":F
    .end local v14    # "x2":F
    .end local v15    # "y2":F
    .end local v16    # "x3":F
    .end local v17    # "y3":F
    .end local v18    # "x4":F
    .end local v19    # "y4":F
    :cond_16
    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    const/4 v10, 0x1

    invoke-virtual {v9, v10}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    goto/16 :goto_4
.end method

.method private drawRoundedBackgroundWithBorders(Landroid/graphics/Canvas;)V
    .locals 45
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .prologue
    .line 332
    invoke-direct/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->updatePath()V

    .line 333
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 335
    move-object/from16 v0, p0

    iget v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mColor:I

    move-object/from16 v0, p0

    iget v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    invoke-static {v1, v2}, Lcom/facebook/react/views/view/ColorUtil;->multiplyColorAlpha(II)I

    move-result v44

    .line 336
    .local v44, "useColor":I
    invoke-static/range {v44 .. v44}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    if-eqz v1, :cond_0

    .line 337
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move/from16 v0, v44

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 338
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 339
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipPathForBorderRadius:Landroid/graphics/Path;

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 342
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getDirectionAwareBorderInsets()Landroid/graphics/RectF;

    move-result-object v27

    .line 344
    .local v27, "borderWidth":Landroid/graphics/RectF;
    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->top:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-gtz v1, :cond_1

    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->bottom:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-gtz v1, :cond_1

    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->left:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-gtz v1, :cond_1

    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->right:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_2

    .line 350
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getFullBorderWidth()F

    move-result v35

    .line 351
    .local v35, "fullBorderWidth":F
    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->top:F

    cmpl-float v1, v1, v35

    if-nez v1, :cond_3

    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->bottom:F

    cmpl-float v1, v1, v35

    if-nez v1, :cond_3

    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->left:F

    cmpl-float v1, v1, v35

    if-nez v1, :cond_3

    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->right:F

    cmpl-float v1, v1, v35

    if-nez v1, :cond_3

    .line 355
    const/4 v1, 0x0

    cmpl-float v1, v35, v1

    if-lez v1, :cond_2

    .line 356
    const/16 v1, 0x8

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v26

    .line 357
    .local v26, "borderColor":I
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v0, p0

    iget v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    move/from16 v0, v26

    invoke-static {v0, v2}, Lcom/facebook/react/views/view/ColorUtil;->multiplyColorAlpha(II)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 358
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 359
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move/from16 v0, v35

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 360
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mCenterDrawPath:Landroid/graphics/Path;

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 475
    .end local v26    # "borderColor":I
    .end local v35    # "fullBorderWidth":F
    :cond_2
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 476
    return-void

    .line 365
    .restart local v35    # "fullBorderWidth":F
    :cond_3
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 368
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipPathForBorderRadius:Landroid/graphics/Path;

    sget-object v2, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    move-object/from16 v0, p1

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 369
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipPathForBorderRadius:Landroid/graphics/Path;

    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    move-object/from16 v0, p1

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 371
    const/4 v1, 0x0

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v3

    .line 372
    .local v3, "colorLeft":I
    const/4 v1, 0x1

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v14

    .line 373
    .local v14, "colorTop":I
    const/4 v1, 0x2

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v31

    .line 374
    .local v31, "colorRight":I
    const/4 v1, 0x3

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v29

    .line 376
    .local v29, "colorBottom":I
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x11

    if-lt v1, v2, :cond_6

    .line 377
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getResolvedLayoutDirection()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_a

    const/16 v40, 0x1

    .line 378
    .local v40, "isRTL":Z
    :goto_1
    const/4 v1, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v32

    .line 379
    .local v32, "colorStart":I
    const/4 v1, 0x5

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderColor(I)I

    move-result v30

    .line 381
    .local v30, "colorEnd":I
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->getInstance()Lcom/facebook/react/modules/i18nmanager/I18nUtil;

    move-result-object v1

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mContext:Landroid/content/Context;

    invoke-virtual {v1, v2}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->doLeftAndRightSwapInRTL(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_d

    .line 382
    const/4 v1, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v1

    if-nez v1, :cond_4

    .line 383
    move/from16 v32, v3

    .line 386
    :cond_4
    const/4 v1, 0x5

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v1

    if-nez v1, :cond_5

    .line 387
    move/from16 v30, v31

    .line 390
    :cond_5
    if-eqz v40, :cond_b

    move/from16 v33, v30

    .line 391
    .local v33, "directionAwareColorLeft":I
    :goto_2
    if-eqz v40, :cond_c

    move/from16 v34, v32

    .line 393
    .local v34, "directionAwareColorRight":I
    :goto_3
    move/from16 v3, v33

    .line 394
    move/from16 v31, v34

    .line 416
    .end local v30    # "colorEnd":I
    .end local v32    # "colorStart":I
    .end local v33    # "directionAwareColorLeft":I
    .end local v34    # "directionAwareColorRight":I
    .end local v40    # "isRTL":Z
    :cond_6
    :goto_4
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v0, v1, Landroid/graphics/RectF;->left:F

    move/from16 v41, v0

    .line 417
    .local v41, "left":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v0, v1, Landroid/graphics/RectF;->right:F

    move/from16 v42, v0

    .line 418
    .local v42, "right":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v0, v1, Landroid/graphics/RectF;->top:F

    move/from16 v43, v0

    .line 419
    .local v43, "top":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v0, v1, Landroid/graphics/RectF;->bottom:F

    move/from16 v28, v0

    .line 421
    .local v28, "bottom":F
    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->left:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_7

    .line 422
    move/from16 v4, v41

    .line 423
    .local v4, "x1":F
    move/from16 v5, v43

    .line 424
    .local v5, "y1":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    iget v6, v1, Landroid/graphics/PointF;->x:F

    .line 425
    .local v6, "x2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    iget v7, v1, Landroid/graphics/PointF;->y:F

    .line 426
    .local v7, "y2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    iget v8, v1, Landroid/graphics/PointF;->x:F

    .line 427
    .local v8, "x3":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    iget v9, v1, Landroid/graphics/PointF;->y:F

    .line 428
    .local v9, "y3":F
    move/from16 v10, v41

    .line 429
    .local v10, "x4":F
    move/from16 v11, v28

    .local v11, "y4":F
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 431
    invoke-direct/range {v1 .. v11}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 434
    .end local v4    # "x1":F
    .end local v5    # "y1":F
    .end local v6    # "x2":F
    .end local v7    # "y2":F
    .end local v8    # "x3":F
    .end local v9    # "y3":F
    .end local v10    # "x4":F
    .end local v11    # "y4":F
    :cond_7
    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->top:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_8

    .line 435
    move/from16 v4, v41

    .line 436
    .restart local v4    # "x1":F
    move/from16 v5, v43

    .line 437
    .restart local v5    # "y1":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    iget v6, v1, Landroid/graphics/PointF;->x:F

    .line 438
    .restart local v6    # "x2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    iget v7, v1, Landroid/graphics/PointF;->y:F

    .line 439
    .restart local v7    # "y2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    iget v8, v1, Landroid/graphics/PointF;->x:F

    .line 440
    .restart local v8    # "x3":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    iget v9, v1, Landroid/graphics/PointF;->y:F

    .line 441
    .restart local v9    # "y3":F
    move/from16 v10, v42

    .line 442
    .restart local v10    # "x4":F
    move/from16 v11, v43

    .restart local v11    # "y4":F
    move-object/from16 v12, p0

    move-object/from16 v13, p1

    move v15, v4

    move/from16 v16, v5

    move/from16 v17, v6

    move/from16 v18, v7

    move/from16 v19, v8

    move/from16 v20, v9

    move/from16 v21, v10

    move/from16 v22, v11

    .line 444
    invoke-direct/range {v12 .. v22}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 447
    .end local v4    # "x1":F
    .end local v5    # "y1":F
    .end local v6    # "x2":F
    .end local v7    # "y2":F
    .end local v8    # "x3":F
    .end local v9    # "y3":F
    .end local v10    # "x4":F
    .end local v11    # "y4":F
    :cond_8
    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->right:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_9

    .line 448
    move/from16 v4, v42

    .line 449
    .restart local v4    # "x1":F
    move/from16 v5, v43

    .line 450
    .restart local v5    # "y1":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    iget v6, v1, Landroid/graphics/PointF;->x:F

    .line 451
    .restart local v6    # "x2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    iget v7, v1, Landroid/graphics/PointF;->y:F

    .line 452
    .restart local v7    # "y2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    iget v8, v1, Landroid/graphics/PointF;->x:F

    .line 453
    .restart local v8    # "x3":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    iget v9, v1, Landroid/graphics/PointF;->y:F

    .line 454
    .restart local v9    # "y3":F
    move/from16 v10, v42

    .line 455
    .restart local v10    # "x4":F
    move/from16 v11, v28

    .restart local v11    # "y4":F
    move-object/from16 v15, p0

    move-object/from16 v16, p1

    move/from16 v17, v31

    move/from16 v18, v4

    move/from16 v19, v5

    move/from16 v20, v6

    move/from16 v21, v7

    move/from16 v22, v8

    move/from16 v23, v9

    move/from16 v24, v10

    move/from16 v25, v11

    .line 457
    invoke-direct/range {v15 .. v25}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 460
    .end local v4    # "x1":F
    .end local v5    # "y1":F
    .end local v6    # "x2":F
    .end local v7    # "y2":F
    .end local v8    # "x3":F
    .end local v9    # "y3":F
    .end local v10    # "x4":F
    .end local v11    # "y4":F
    :cond_9
    move-object/from16 v0, v27

    iget v1, v0, Landroid/graphics/RectF;->bottom:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_2

    .line 461
    move/from16 v4, v41

    .line 462
    .restart local v4    # "x1":F
    move/from16 v5, v28

    .line 463
    .restart local v5    # "y1":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    iget v6, v1, Landroid/graphics/PointF;->x:F

    .line 464
    .restart local v6    # "x2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    iget v7, v1, Landroid/graphics/PointF;->y:F

    .line 465
    .restart local v7    # "y2":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    iget v8, v1, Landroid/graphics/PointF;->x:F

    .line 466
    .restart local v8    # "x3":F
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    iget v9, v1, Landroid/graphics/PointF;->y:F

    .line 467
    .restart local v9    # "y3":F
    move/from16 v10, v42

    .line 468
    .restart local v10    # "x4":F
    move/from16 v11, v28

    .restart local v11    # "y4":F
    move-object/from16 v15, p0

    move-object/from16 v16, p1

    move/from16 v17, v29

    move/from16 v18, v4

    move/from16 v19, v5

    move/from16 v20, v6

    move/from16 v21, v7

    move/from16 v22, v8

    move/from16 v23, v9

    move/from16 v24, v10

    move/from16 v25, v11

    .line 470
    invoke-direct/range {v15 .. v25}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawQuadrilateral(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto/16 :goto_0

    .line 377
    .end local v4    # "x1":F
    .end local v5    # "y1":F
    .end local v6    # "x2":F
    .end local v7    # "y2":F
    .end local v8    # "x3":F
    .end local v9    # "y3":F
    .end local v10    # "x4":F
    .end local v11    # "y4":F
    .end local v28    # "bottom":F
    .end local v41    # "left":F
    .end local v42    # "right":F
    .end local v43    # "top":F
    :cond_a
    const/16 v40, 0x0

    goto/16 :goto_1

    .restart local v30    # "colorEnd":I
    .restart local v32    # "colorStart":I
    .restart local v40    # "isRTL":Z
    :cond_b
    move/from16 v33, v32

    .line 390
    goto/16 :goto_2

    .restart local v33    # "directionAwareColorLeft":I
    :cond_c
    move/from16 v34, v30

    .line 391
    goto/16 :goto_3

    .line 396
    .end local v33    # "directionAwareColorLeft":I
    :cond_d
    if-eqz v40, :cond_f

    move/from16 v33, v30

    .line 397
    .restart local v33    # "directionAwareColorLeft":I
    :goto_5
    if-eqz v40, :cond_10

    move/from16 v34, v32

    .line 399
    .restart local v34    # "directionAwareColorRight":I
    :goto_6
    const/4 v1, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v37

    .line 400
    .local v37, "isColorStartDefined":Z
    const/4 v1, 0x5

    move-object/from16 v0, p0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->isBorderColorDefined(I)Z

    move-result v36

    .line 401
    .local v36, "isColorEndDefined":Z
    if-eqz v40, :cond_11

    move/from16 v38, v36

    .line 403
    .local v38, "isDirectionAwareColorLeftDefined":Z
    :goto_7
    if-eqz v40, :cond_12

    move/from16 v39, v37

    .line 406
    .local v39, "isDirectionAwareColorRightDefined":Z
    :goto_8
    if-eqz v38, :cond_e

    .line 407
    move/from16 v3, v33

    .line 410
    :cond_e
    if-eqz v39, :cond_6

    .line 411
    move/from16 v31, v34

    goto/16 :goto_4

    .end local v33    # "directionAwareColorLeft":I
    .end local v34    # "directionAwareColorRight":I
    .end local v36    # "isColorEndDefined":Z
    .end local v37    # "isColorStartDefined":Z
    .end local v38    # "isDirectionAwareColorLeftDefined":Z
    .end local v39    # "isDirectionAwareColorRightDefined":Z
    :cond_f
    move/from16 v33, v32

    .line 396
    goto :goto_5

    .restart local v33    # "directionAwareColorLeft":I
    :cond_10
    move/from16 v34, v30

    .line 397
    goto :goto_6

    .restart local v34    # "directionAwareColorRight":I
    .restart local v36    # "isColorEndDefined":Z
    .restart local v37    # "isColorStartDefined":Z
    :cond_11
    move/from16 v38, v37

    .line 401
    goto :goto_7

    .restart local v38    # "isDirectionAwareColorLeftDefined":Z
    :cond_12
    move/from16 v39, v36

    .line 403
    goto :goto_8
.end method

.method private static fastBorderCompatibleColorOrZero(IIIIIIII)I
    .locals 6
    .param p0, "borderLeft"    # I
    .param p1, "borderTop"    # I
    .param p2, "borderRight"    # I
    .param p3, "borderBottom"    # I
    .param p4, "colorLeft"    # I
    .param p5, "colorTop"    # I
    .param p6, "colorRight"    # I
    .param p7, "colorBottom"    # I

    .prologue
    const/4 v3, -0x1

    const/4 v2, 0x0

    .line 991
    if-lez p0, :cond_1

    move v5, p4

    :goto_0
    if-lez p1, :cond_2

    move v4, p5

    :goto_1
    and-int/2addr v5, v4

    if-lez p2, :cond_3

    move v4, p6

    :goto_2
    and-int/2addr v4, v5

    if-lez p3, :cond_0

    move v3, p7

    :cond_0
    and-int v0, v4, v3

    .line 995
    .local v0, "andSmear":I
    if-lez p0, :cond_4

    .end local p4    # "colorLeft":I
    :goto_3
    if-lez p1, :cond_5

    .end local p5    # "colorTop":I
    :goto_4
    or-int v3, p4, p5

    if-lez p2, :cond_6

    .end local p6    # "colorRight":I
    :goto_5
    or-int/2addr v3, p6

    if-lez p3, :cond_7

    .end local p7    # "colorBottom":I
    :goto_6
    or-int v1, v3, p7

    .line 999
    .local v1, "orSmear":I
    if-ne v0, v1, :cond_8

    .end local v0    # "andSmear":I
    :goto_7
    return v0

    .end local v1    # "orSmear":I
    .restart local p4    # "colorLeft":I
    .restart local p5    # "colorTop":I
    .restart local p6    # "colorRight":I
    .restart local p7    # "colorBottom":I
    :cond_1
    move v5, v3

    .line 991
    goto :goto_0

    :cond_2
    move v4, v3

    goto :goto_1

    :cond_3
    move v4, v3

    goto :goto_2

    .restart local v0    # "andSmear":I
    :cond_4
    move p4, v2

    .line 995
    goto :goto_3

    .end local p4    # "colorLeft":I
    :cond_5
    move p5, v2

    goto :goto_4

    .end local p5    # "colorTop":I
    :cond_6
    move p6, v2

    goto :goto_5

    .end local p6    # "colorRight":I
    :cond_7
    move p7, v2

    goto :goto_6

    .end local p7    # "colorBottom":I
    .restart local v1    # "orSmear":I
    :cond_8
    move v0, v2

    .line 999
    goto :goto_7
.end method

.method private getBorderColor(I)I
    .locals 3
    .param p1, "position"    # I

    .prologue
    .line 1223
    iget-object v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v2, p1}, Lcom/facebook/react/uimanager/Spacing;->get(I)F

    move-result v1

    .line 1224
    .local v1, "rgb":F
    :goto_0
    iget-object v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v2, p1}, Lcom/facebook/react/uimanager/Spacing;->get(I)F

    move-result v0

    .line 1226
    .local v0, "alpha":F
    :goto_1
    invoke-static {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->colorFromAlphaAndRGBComponents(FF)I

    move-result v2

    return v2

    .line 1223
    .end local v0    # "alpha":F
    .end local v1    # "rgb":F
    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    .line 1224
    .restart local v1    # "rgb":F
    :cond_1
    const/high16 v0, 0x437f0000    # 255.0f

    goto :goto_1
.end method

.method private getBorderWidth(I)I
    .locals 2
    .param p1, "position"    # I

    .prologue
    .line 1201
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    if-nez v1, :cond_0

    .line 1202
    const/4 v1, 0x0

    .line 1206
    :goto_0
    return v1

    .line 1205
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v1, p1}, Lcom/facebook/react/uimanager/Spacing;->get(I)F

    move-result v0

    .line 1206
    .local v0, "width":F
    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, -0x1

    goto :goto_0

    :cond_1
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v1

    goto :goto_0
.end method

.method private static getEllipseIntersectionWithLine(DDDDDDDDLandroid/graphics/PointF;)V
    .locals 36
    .param p0, "ellipseBoundsLeft"    # D
    .param p2, "ellipseBoundsTop"    # D
    .param p4, "ellipseBoundsRight"    # D
    .param p6, "ellipseBoundsBottom"    # D
    .param p8, "lineStartX"    # D
    .param p10, "lineStartY"    # D
    .param p12, "lineEndX"    # D
    .param p14, "lineEndY"    # D
    .param p16, "result"    # Landroid/graphics/PointF;

    .prologue
    .line 879
    add-double v30, p0, p4

    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    div-double v16, v30, v32

    .line 880
    .local v16, "ellipseCenterX":D
    add-double v30, p2, p6

    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    div-double v18, v30, v32

    .line 891
    .local v18, "ellipseCenterY":D
    sub-double p8, p8, v16

    .line 892
    sub-double p10, p10, v18

    .line 893
    sub-double p12, p12, v16

    .line 894
    sub-double p14, p14, v18

    .line 902
    sub-double v30, p4, p0

    invoke-static/range {v30 .. v31}, Ljava/lang/Math;->abs(D)D

    move-result-wide v30

    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    div-double v10, v30, v32

    .line 903
    .local v10, "a":D
    sub-double v30, p6, p2

    invoke-static/range {v30 .. v31}, Ljava/lang/Math;->abs(D)D

    move-result-wide v30

    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    div-double v12, v30, v32

    .line 904
    .local v12, "b":D
    sub-double v30, p14, p10

    sub-double v32, p12, p8

    div-double v20, v30, v32

    .line 905
    .local v20, "m":D
    mul-double v30, v20, p8

    sub-double v14, p10, v30

    .line 915
    .local v14, "c":D
    mul-double v30, v12, v12

    mul-double v32, v10, v10

    mul-double v32, v32, v20

    mul-double v32, v32, v20

    add-double v2, v30, v32

    .line 916
    .local v2, "A":D
    const-wide/high16 v30, 0x4000000000000000L    # 2.0

    mul-double v30, v30, v10

    mul-double v30, v30, v10

    mul-double v30, v30, v14

    mul-double v4, v30, v20

    .line 917
    .local v4, "B":D
    mul-double v30, v10, v10

    mul-double v32, v14, v14

    mul-double v34, v12, v12

    sub-double v32, v32, v34

    mul-double v6, v30, v32

    .line 924
    .local v6, "C":D
    neg-double v0, v6

    move-wide/from16 v30, v0

    div-double v30, v30, v2

    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    mul-double v32, v32, v2

    div-double v32, v4, v32

    const-wide/high16 v34, 0x4000000000000000L    # 2.0

    invoke-static/range {v32 .. v35}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v32

    add-double v30, v30, v32

    invoke-static/range {v30 .. v31}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v8

    .line 925
    .local v8, "D":D
    neg-double v0, v4

    move-wide/from16 v30, v0

    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    mul-double v32, v32, v2

    div-double v30, v30, v32

    sub-double v24, v30, v8

    .line 926
    .local v24, "x2":D
    mul-double v30, v20, v24

    add-double v28, v30, v14

    .line 933
    .local v28, "y2":D
    add-double v22, v24, v16

    .line 934
    .local v22, "x":D
    add-double v26, v28, v18

    .line 936
    .local v26, "y":D
    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->isNaN(D)Z

    move-result v30

    if-nez v30, :cond_0

    invoke-static/range {v26 .. v27}, Ljava/lang/Double;->isNaN(D)Z

    move-result v30

    if-nez v30, :cond_0

    .line 937
    move-wide/from16 v0, v22

    double-to-float v0, v0

    move/from16 v30, v0

    move/from16 v0, v30

    move-object/from16 v1, p16

    iput v0, v1, Landroid/graphics/PointF;->x:F

    .line 938
    move-wide/from16 v0, v26

    double-to-float v0, v0

    move/from16 v30, v0

    move/from16 v0, v30

    move-object/from16 v1, p16

    iput v0, v1, Landroid/graphics/PointF;->y:F

    .line 940
    :cond_0
    return-void
.end method

.method private isBorderColorDefined(I)Z
    .locals 4
    .param p1, "position"    # I

    .prologue
    const v2, 0x6258d727    # 1.0E21f

    .line 1217
    iget-object v3, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v3, :cond_0

    iget-object v3, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v3, p1}, Lcom/facebook/react/uimanager/Spacing;->get(I)F

    move-result v1

    .line 1218
    .local v1, "rgb":F
    :goto_0
    iget-object v3, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v3, :cond_1

    iget-object v2, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v2, p1}, Lcom/facebook/react/uimanager/Spacing;->get(I)F

    move-result v0

    .line 1219
    .local v0, "alpha":F
    :goto_1
    invoke-static {v1}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-nez v2, :cond_2

    const/4 v2, 0x1

    :goto_2
    return v2

    .end local v0    # "alpha":F
    .end local v1    # "rgb":F
    :cond_0
    move v1, v2

    .line 1217
    goto :goto_0

    .restart local v1    # "rgb":F
    :cond_1
    move v0, v2

    .line 1218
    goto :goto_1

    .line 1219
    .restart local v0    # "alpha":F
    :cond_2
    const/4 v2, 0x0

    goto :goto_2
.end method

.method private setBorderAlpha(IF)V
    .locals 2
    .param p1, "position"    # I
    .param p2, "alpha"    # F

    .prologue
    .line 238
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    if-nez v0, :cond_0

    .line 239
    new-instance v0, Lcom/facebook/react/uimanager/Spacing;

    const/high16 v1, 0x437f0000    # 255.0f

    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/Spacing;-><init>(F)V

    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    .line 241
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v0

    invoke-static {v0, p2}, Lcom/facebook/react/uimanager/FloatUtil;->floatsEqual(FF)Z

    move-result v0

    if-nez v0, :cond_1

    .line 242
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderAlpha:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/Spacing;->set(IF)Z

    .line 243
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 245
    :cond_1
    return-void
.end method

.method private setBorderRGB(IF)V
    .locals 2
    .param p1, "position"    # I
    .param p2, "rgb"    # F

    .prologue
    .line 227
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    if-nez v0, :cond_0

    .line 228
    new-instance v0, Lcom/facebook/react/uimanager/Spacing;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/Spacing;-><init>(F)V

    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    .line 230
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v0

    invoke-static {v0, p2}, Lcom/facebook/react/uimanager/FloatUtil;->floatsEqual(FF)Z

    move-result v0

    if-nez v0, :cond_1

    .line 231
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRGB:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/Spacing;->set(IF)Z

    .line 232
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 234
    :cond_1
    return-void
.end method

.method private updatePath()V
    .locals 44

    .prologue
    .line 479
    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    if-nez v2, :cond_0

    .line 867
    :goto_0
    return-void

    .line 483
    :cond_0
    const/4 v2, 0x0

    move-object/from16 v0, p0

    iput-boolean v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    .line 485
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipPathForBorderRadius:Landroid/graphics/Path;

    if-nez v2, :cond_1

    .line 486
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipPathForBorderRadius:Landroid/graphics/Path;

    .line 489
    :cond_1
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipPathForBorderRadius:Landroid/graphics/Path;

    if-nez v2, :cond_2

    .line 490
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipPathForBorderRadius:Landroid/graphics/Path;

    .line 493
    :cond_2
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorderRadiusOutline:Landroid/graphics/Path;

    if-nez v2, :cond_3

    .line 494
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorderRadiusOutline:Landroid/graphics/Path;

    .line 497
    :cond_3
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mCenterDrawPath:Landroid/graphics/Path;

    if-nez v2, :cond_4

    .line 498
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mCenterDrawPath:Landroid/graphics/Path;

    .line 501
    :cond_4
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    if-nez v2, :cond_5

    .line 502
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    .line 505
    :cond_5
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    if-nez v2, :cond_6

    .line 506
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    .line 509
    :cond_6
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForBorderRadiusOutline:Landroid/graphics/RectF;

    if-nez v2, :cond_7

    .line 510
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForBorderRadiusOutline:Landroid/graphics/RectF;

    .line 513
    :cond_7
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForCenterDrawPath:Landroid/graphics/RectF;

    if-nez v2, :cond_8

    .line 514
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForCenterDrawPath:Landroid/graphics/RectF;

    .line 517
    :cond_8
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipPathForBorderRadius:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 518
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipPathForBorderRadius:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 519
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorderRadiusOutline:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 520
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mCenterDrawPath:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 522
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 523
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 524
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForBorderRadiusOutline:Landroid/graphics/RectF;

    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 525
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForCenterDrawPath:Landroid/graphics/RectF;

    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 527
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getFullBorderWidth()F

    move-result v30

    .line 528
    .local v30, "fullBorderWidth":F
    const/4 v2, 0x0

    cmpl-float v2, v30, v2

    if-lez v2, :cond_9

    .line 529
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForCenterDrawPath:Landroid/graphics/RectF;

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float v3, v3, v30

    const/high16 v4, 0x3f000000    # 0.5f

    mul-float v4, v4, v30

    invoke-virtual {v2, v3, v4}, Landroid/graphics/RectF;->inset(FF)V

    .line 532
    :cond_9
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getDirectionAwareBorderInsets()Landroid/graphics/RectF;

    move-result-object v20

    .line 534
    .local v20, "borderWidth":Landroid/graphics/RectF;
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->top:F

    move-object/from16 v0, v20

    iget v4, v0, Landroid/graphics/RectF;->top:F

    add-float/2addr v3, v4

    iput v3, v2, Landroid/graphics/RectF;->top:F

    .line 535
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    move-object/from16 v0, v20

    iget v4, v0, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v3, v4

    iput v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 536
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->left:F

    move-object/from16 v0, v20

    iget v4, v0, Landroid/graphics/RectF;->left:F

    add-float/2addr v3, v4

    iput v3, v2, Landroid/graphics/RectF;->left:F

    .line 537
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->right:F

    move-object/from16 v0, v20

    iget v4, v0, Landroid/graphics/RectF;->right:F

    sub-float/2addr v3, v4

    iput v3, v2, Landroid/graphics/RectF;->right:F

    .line 539
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getFullBorderRadius()F

    move-result v19

    .line 540
    .local v19, "borderRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->TOP_LEFT:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    .line 541
    move-object/from16 v0, p0

    move/from16 v1, v19

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadiusOrDefaultTo(FLcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v41

    .line 542
    .local v41, "topLeftRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->TOP_RIGHT:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    .line 543
    move-object/from16 v0, p0

    move/from16 v1, v19

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadiusOrDefaultTo(FLcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v42

    .line 544
    .local v42, "topRightRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->BOTTOM_LEFT:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    .line 545
    move-object/from16 v0, p0

    move/from16 v1, v19

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadiusOrDefaultTo(FLcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v22

    .line 546
    .local v22, "bottomLeftRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->BOTTOM_RIGHT:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    .line 547
    move-object/from16 v0, p0

    move/from16 v1, v19

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadiusOrDefaultTo(FLcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v23

    .line 549
    .local v23, "bottomRightRadius":F
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x11

    if-lt v2, v3, :cond_e

    .line 550
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getResolvedLayoutDirection()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_14

    const/16 v39, 0x1

    .line 551
    .local v39, "isRTL":Z
    :goto_1
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->TOP_START:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    move-object/from16 v0, p0

    invoke-virtual {v0, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadius(Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v43

    .line 552
    .local v43, "topStartRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->TOP_END:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    move-object/from16 v0, p0

    invoke-virtual {v0, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadius(Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v40

    .line 553
    .local v40, "topEndRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->BOTTOM_START:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    move-object/from16 v0, p0

    invoke-virtual {v0, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadius(Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v24

    .line 554
    .local v24, "bottomStartRadius":F
    sget-object v2, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->BOTTOM_END:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    move-object/from16 v0, p0

    invoke-virtual {v0, v2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadius(Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v21

    .line 556
    .local v21, "bottomEndRadius":F
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->getInstance()Lcom/facebook/react/modules/i18nmanager/I18nUtil;

    move-result-object v2

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mContext:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->doLeftAndRightSwapInRTL(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_19

    .line 557
    invoke-static/range {v43 .. v43}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-eqz v2, :cond_a

    .line 558
    move/from16 v43, v41

    .line 561
    :cond_a
    invoke-static/range {v40 .. v40}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-eqz v2, :cond_b

    .line 562
    move/from16 v40, v42

    .line 565
    :cond_b
    invoke-static/range {v24 .. v24}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-eqz v2, :cond_c

    .line 566
    move/from16 v24, v22

    .line 569
    :cond_c
    invoke-static/range {v21 .. v21}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 570
    move/from16 v21, v23

    .line 573
    :cond_d
    if-eqz v39, :cond_15

    move/from16 v27, v40

    .line 574
    .local v27, "directionAwareTopLeftRadius":F
    :goto_2
    if-eqz v39, :cond_16

    move/from16 v28, v43

    .line 575
    .local v28, "directionAwareTopRightRadius":F
    :goto_3
    if-eqz v39, :cond_17

    move/from16 v25, v21

    .line 576
    .local v25, "directionAwareBottomLeftRadius":F
    :goto_4
    if-eqz v39, :cond_18

    move/from16 v26, v24

    .line 578
    .local v26, "directionAwareBottomRightRadius":F
    :goto_5
    move/from16 v41, v27

    .line 579
    move/from16 v42, v28

    .line 580
    move/from16 v22, v25

    .line 581
    move/from16 v23, v26

    .line 606
    .end local v21    # "bottomEndRadius":F
    .end local v24    # "bottomStartRadius":F
    .end local v25    # "directionAwareBottomLeftRadius":F
    .end local v26    # "directionAwareBottomRightRadius":F
    .end local v27    # "directionAwareTopLeftRadius":F
    .end local v28    # "directionAwareTopRightRadius":F
    .end local v39    # "isRTL":Z
    .end local v40    # "topEndRadius":F
    .end local v43    # "topStartRadius":F
    :cond_e
    :goto_6
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->left:F

    sub-float v2, v41, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v35

    .line 607
    .local v35, "innerTopLeftRadiusX":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->top:F

    sub-float v2, v41, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v36

    .line 608
    .local v36, "innerTopLeftRadiusY":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->right:F

    sub-float v2, v42, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v37

    .line 609
    .local v37, "innerTopRightRadiusX":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->top:F

    sub-float v2, v42, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v38

    .line 610
    .local v38, "innerTopRightRadiusY":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->right:F

    sub-float v2, v23, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v33

    .line 611
    .local v33, "innerBottomRightRadiusX":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->bottom:F

    sub-float v2, v23, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v34

    .line 612
    .local v34, "innerBottomRightRadiusY":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->left:F

    sub-float v2, v22, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v31

    .line 613
    .local v31, "innerBottomLeftRadiusX":F
    move-object/from16 v0, v20

    iget v2, v0, Landroid/graphics/RectF;->bottom:F

    sub-float v2, v22, v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v32

    .line 615
    .local v32, "innerBottomLeftRadiusY":F
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipPathForBorderRadius:Landroid/graphics/Path;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    const/16 v4, 0x8

    new-array v4, v4, [F

    const/4 v5, 0x0

    aput v35, v4, v5

    const/4 v5, 0x1

    aput v36, v4, v5

    const/4 v5, 0x2

    aput v37, v4, v5

    const/4 v5, 0x3

    aput v38, v4, v5

    const/4 v5, 0x4

    aput v33, v4, v5

    const/4 v5, 0x5

    aput v34, v4, v5

    const/4 v5, 0x6

    aput v31, v4, v5

    const/4 v5, 0x7

    aput v32, v4, v5

    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v2, v3, v4, v5}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 629
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipPathForBorderRadius:Landroid/graphics/Path;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    const/16 v4, 0x8

    new-array v4, v4, [F

    const/4 v5, 0x0

    aput v41, v4, v5

    const/4 v5, 0x1

    aput v41, v4, v5

    const/4 v5, 0x2

    aput v42, v4, v5

    const/4 v5, 0x3

    aput v42, v4, v5

    const/4 v5, 0x4

    aput v23, v4, v5

    const/4 v5, 0x5

    aput v23, v4, v5

    const/4 v5, 0x6

    aput v22, v4, v5

    const/4 v5, 0x7

    aput v22, v4, v5

    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v2, v3, v4, v5}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 643
    const/16 v29, 0x0

    .line 645
    .local v29, "extraRadiusForOutline":F
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v2, :cond_f

    .line 646
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Lcom/facebook/react/uimanager/Spacing;->get(I)F

    move-result v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float v29, v2, v3

    .line 649
    :cond_f
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorderRadiusOutline:Landroid/graphics/Path;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForBorderRadiusOutline:Landroid/graphics/RectF;

    const/16 v4, 0x8

    new-array v4, v4, [F

    const/4 v5, 0x0

    add-float v6, v41, v29

    aput v6, v4, v5

    const/4 v5, 0x1

    add-float v6, v41, v29

    aput v6, v4, v5

    const/4 v5, 0x2

    add-float v6, v42, v29

    aput v6, v4, v5

    const/4 v5, 0x3

    add-float v6, v42, v29

    aput v6, v4, v5

    const/4 v5, 0x4

    add-float v6, v23, v29

    aput v6, v4, v5

    const/4 v5, 0x5

    add-float v6, v23, v29

    aput v6, v4, v5

    const/4 v5, 0x6

    add-float v6, v22, v29

    aput v6, v4, v5

    const/4 v5, 0x7

    add-float v6, v22, v29

    aput v6, v4, v5

    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v2, v3, v4, v5}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 663
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mCenterDrawPath:Landroid/graphics/Path;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mTempRectForCenterDrawPath:Landroid/graphics/RectF;

    const/16 v4, 0x8

    new-array v4, v4, [F

    const/4 v5, 0x0

    add-float v6, v35, v29

    aput v6, v4, v5

    const/4 v5, 0x1

    add-float v6, v36, v29

    aput v6, v4, v5

    const/4 v5, 0x2

    add-float v6, v37, v29

    aput v6, v4, v5

    const/4 v5, 0x3

    add-float v6, v38, v29

    aput v6, v4, v5

    const/4 v5, 0x4

    add-float v6, v33, v29

    aput v6, v4, v5

    const/4 v5, 0x5

    add-float v6, v34, v29

    aput v6, v4, v5

    const/4 v5, 0x6

    add-float v6, v31, v29

    aput v6, v4, v5

    const/4 v5, 0x7

    add-float v6, v32, v29

    aput v6, v4, v5

    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v2, v3, v4, v5}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 764
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    if-nez v2, :cond_10

    .line 765
    new-instance v2, Landroid/graphics/PointF;

    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    .line 769
    :cond_10
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->left:F

    iput v3, v2, Landroid/graphics/PointF;->x:F

    .line 770
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->top:F

    iput v3, v2, Landroid/graphics/PointF;->y:F

    .line 772
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v2, v2, Landroid/graphics/RectF;->left:F

    float-to-double v2, v2

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v4, v4, Landroid/graphics/RectF;->top:F

    float-to-double v4, v4

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v6, v6, Landroid/graphics/RectF;->left:F

    const/high16 v7, 0x40000000    # 2.0f

    mul-float v7, v7, v35

    add-float/2addr v6, v7

    float-to-double v6, v6

    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v8, v8, Landroid/graphics/RectF;->top:F

    const/high16 v9, 0x40000000    # 2.0f

    mul-float v9, v9, v36

    add-float/2addr v8, v9

    float-to-double v8, v8

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v10, v10, Landroid/graphics/RectF;->left:F

    float-to-double v10, v10

    move-object/from16 v0, p0

    iget-object v12, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v12, v12, Landroid/graphics/RectF;->top:F

    float-to-double v12, v12

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v14, v14, Landroid/graphics/RectF;->left:F

    float-to-double v14, v14

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    move-object/from16 v16, v0

    move-object/from16 v0, v16

    iget v0, v0, Landroid/graphics/RectF;->top:F

    move/from16 v16, v0

    move/from16 v0, v16

    float-to-double v0, v0

    move-wide/from16 v16, v0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopLeftCorner:Landroid/graphics/PointF;

    move-object/from16 v18, v0

    invoke-static/range {v2 .. v18}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getEllipseIntersectionWithLine(DDDDDDDDLandroid/graphics/PointF;)V

    .line 791
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    if-nez v2, :cond_11

    .line 792
    new-instance v2, Landroid/graphics/PointF;

    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    .line 795
    :cond_11
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->left:F

    iput v3, v2, Landroid/graphics/PointF;->x:F

    .line 796
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    iput v3, v2, Landroid/graphics/PointF;->y:F

    .line 798
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v2, v2, Landroid/graphics/RectF;->left:F

    float-to-double v2, v2

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v4, v4, Landroid/graphics/RectF;->bottom:F

    const/high16 v5, 0x40000000    # 2.0f

    mul-float v5, v5, v32

    sub-float/2addr v4, v5

    float-to-double v4, v4

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v6, v6, Landroid/graphics/RectF;->left:F

    const/high16 v7, 0x40000000    # 2.0f

    mul-float v7, v7, v31

    add-float/2addr v6, v7

    float-to-double v6, v6

    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v8, v8, Landroid/graphics/RectF;->bottom:F

    float-to-double v8, v8

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v10, v10, Landroid/graphics/RectF;->left:F

    float-to-double v10, v10

    move-object/from16 v0, p0

    iget-object v12, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v12, v12, Landroid/graphics/RectF;->bottom:F

    float-to-double v12, v12

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v14, v14, Landroid/graphics/RectF;->left:F

    float-to-double v14, v14

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    move-object/from16 v16, v0

    move-object/from16 v0, v16

    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    move/from16 v16, v0

    move/from16 v0, v16

    float-to-double v0, v0

    move-wide/from16 v16, v0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomLeftCorner:Landroid/graphics/PointF;

    move-object/from16 v18, v0

    invoke-static/range {v2 .. v18}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getEllipseIntersectionWithLine(DDDDDDDDLandroid/graphics/PointF;)V

    .line 817
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    if-nez v2, :cond_12

    .line 818
    new-instance v2, Landroid/graphics/PointF;

    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    .line 821
    :cond_12
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->right:F

    iput v3, v2, Landroid/graphics/PointF;->x:F

    .line 822
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->top:F

    iput v3, v2, Landroid/graphics/PointF;->y:F

    .line 824
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v2, v2, Landroid/graphics/RectF;->right:F

    const/high16 v3, 0x40000000    # 2.0f

    mul-float v3, v3, v37

    sub-float/2addr v2, v3

    float-to-double v2, v2

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v4, v4, Landroid/graphics/RectF;->top:F

    float-to-double v4, v4

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v6, v6, Landroid/graphics/RectF;->right:F

    float-to-double v6, v6

    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v8, v8, Landroid/graphics/RectF;->top:F

    const/high16 v9, 0x40000000    # 2.0f

    mul-float v9, v9, v38

    add-float/2addr v8, v9

    float-to-double v8, v8

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v10, v10, Landroid/graphics/RectF;->right:F

    float-to-double v10, v10

    move-object/from16 v0, p0

    iget-object v12, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v12, v12, Landroid/graphics/RectF;->top:F

    float-to-double v12, v12

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v14, v14, Landroid/graphics/RectF;->right:F

    float-to-double v14, v14

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    move-object/from16 v16, v0

    move-object/from16 v0, v16

    iget v0, v0, Landroid/graphics/RectF;->top:F

    move/from16 v16, v0

    move/from16 v0, v16

    float-to-double v0, v0

    move-wide/from16 v16, v0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerTopRightCorner:Landroid/graphics/PointF;

    move-object/from16 v18, v0

    invoke-static/range {v2 .. v18}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getEllipseIntersectionWithLine(DDDDDDDDLandroid/graphics/PointF;)V

    .line 843
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    if-nez v2, :cond_13

    .line 844
    new-instance v2, Landroid/graphics/PointF;

    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    .line 847
    :cond_13
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->right:F

    iput v3, v2, Landroid/graphics/PointF;->x:F

    .line 848
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    iput v3, v2, Landroid/graphics/PointF;->y:F

    .line 850
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v2, v2, Landroid/graphics/RectF;->right:F

    const/high16 v3, 0x40000000    # 2.0f

    mul-float v3, v3, v33

    sub-float/2addr v2, v3

    float-to-double v2, v2

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v4, v4, Landroid/graphics/RectF;->bottom:F

    const/high16 v5, 0x40000000    # 2.0f

    mul-float v5, v5, v34

    sub-float/2addr v4, v5

    float-to-double v4, v4

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v6, v6, Landroid/graphics/RectF;->right:F

    float-to-double v6, v6

    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v8, v8, Landroid/graphics/RectF;->bottom:F

    float-to-double v8, v8

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v10, v10, Landroid/graphics/RectF;->right:F

    float-to-double v10, v10

    move-object/from16 v0, p0

    iget-object v12, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mOuterClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v12, v12, Landroid/graphics/RectF;->bottom:F

    float-to-double v12, v12

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    iget v14, v14, Landroid/graphics/RectF;->right:F

    float-to-double v14, v14

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerClipTempRectForBorderRadius:Landroid/graphics/RectF;

    move-object/from16 v16, v0

    move-object/from16 v0, v16

    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    move/from16 v16, v0

    move/from16 v0, v16

    float-to-double v0, v0

    move-wide/from16 v16, v0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mInnerBottomRightCorner:Landroid/graphics/PointF;

    move-object/from16 v18, v0

    invoke-static/range {v2 .. v18}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getEllipseIntersectionWithLine(DDDDDDDDLandroid/graphics/PointF;)V

    goto/16 :goto_0

    .line 550
    .end local v29    # "extraRadiusForOutline":F
    .end local v31    # "innerBottomLeftRadiusX":F
    .end local v32    # "innerBottomLeftRadiusY":F
    .end local v33    # "innerBottomRightRadiusX":F
    .end local v34    # "innerBottomRightRadiusY":F
    .end local v35    # "innerTopLeftRadiusX":F
    .end local v36    # "innerTopLeftRadiusY":F
    .end local v37    # "innerTopRightRadiusX":F
    .end local v38    # "innerTopRightRadiusY":F
    :cond_14
    const/16 v39, 0x0

    goto/16 :goto_1

    .restart local v21    # "bottomEndRadius":F
    .restart local v24    # "bottomStartRadius":F
    .restart local v39    # "isRTL":Z
    .restart local v40    # "topEndRadius":F
    .restart local v43    # "topStartRadius":F
    :cond_15
    move/from16 v27, v43

    .line 573
    goto/16 :goto_2

    .restart local v27    # "directionAwareTopLeftRadius":F
    :cond_16
    move/from16 v28, v40

    .line 574
    goto/16 :goto_3

    .restart local v28    # "directionAwareTopRightRadius":F
    :cond_17
    move/from16 v25, v24

    .line 575
    goto/16 :goto_4

    .restart local v25    # "directionAwareBottomLeftRadius":F
    :cond_18
    move/from16 v26, v21

    .line 576
    goto/16 :goto_5

    .line 583
    .end local v25    # "directionAwareBottomLeftRadius":F
    .end local v27    # "directionAwareTopLeftRadius":F
    .end local v28    # "directionAwareTopRightRadius":F
    :cond_19
    if-eqz v39, :cond_1d

    move/from16 v27, v40

    .line 584
    .restart local v27    # "directionAwareTopLeftRadius":F
    :goto_7
    if-eqz v39, :cond_1e

    move/from16 v28, v43

    .line 585
    .restart local v28    # "directionAwareTopRightRadius":F
    :goto_8
    if-eqz v39, :cond_1f

    move/from16 v25, v21

    .line 586
    .restart local v25    # "directionAwareBottomLeftRadius":F
    :goto_9
    if-eqz v39, :cond_20

    move/from16 v26, v24

    .line 588
    .restart local v26    # "directionAwareBottomRightRadius":F
    :goto_a
    invoke-static/range {v27 .. v27}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-nez v2, :cond_1a

    .line 589
    move/from16 v41, v27

    .line 592
    :cond_1a
    invoke-static/range {v28 .. v28}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-nez v2, :cond_1b

    .line 593
    move/from16 v42, v28

    .line 596
    :cond_1b
    invoke-static/range {v25 .. v25}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-nez v2, :cond_1c

    .line 597
    move/from16 v22, v25

    .line 600
    :cond_1c
    invoke-static/range {v26 .. v26}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v2

    if-nez v2, :cond_e

    .line 601
    move/from16 v23, v26

    goto/16 :goto_6

    .end local v25    # "directionAwareBottomLeftRadius":F
    .end local v26    # "directionAwareBottomRightRadius":F
    .end local v27    # "directionAwareTopLeftRadius":F
    .end local v28    # "directionAwareTopRightRadius":F
    :cond_1d
    move/from16 v27, v43

    .line 583
    goto :goto_7

    .restart local v27    # "directionAwareTopLeftRadius":F
    :cond_1e
    move/from16 v28, v40

    .line 584
    goto :goto_8

    .restart local v28    # "directionAwareTopRightRadius":F
    :cond_1f
    move/from16 v25, v24

    .line 585
    goto :goto_9

    .restart local v25    # "directionAwareBottomLeftRadius":F
    :cond_20
    move/from16 v26, v21

    .line 586
    goto :goto_a
.end method

.method private updatePathEffect()V
    .locals 2

    .prologue
    .line 960
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderStyle:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderStyle:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;

    .line 961
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getFullBorderWidth()F

    move-result v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;->getPathEffect(F)Landroid/graphics/PathEffect;

    move-result-object v0

    :goto_0
    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathEffectForBorderStyle:Landroid/graphics/PathEffect;

    .line 964
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPaint:Landroid/graphics/Paint;

    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathEffectForBorderStyle:Landroid/graphics/PathEffect;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 965
    return-void

    .line 961
    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .prologue
    .line 131
    invoke-direct {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->updatePathEffect()V

    .line 132
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->hasRoundedBorders()Z

    move-result v0

    if-nez v0, :cond_0

    .line 133
    invoke-direct {p0, p1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawRectangularBackgroundWithBorders(Landroid/graphics/Canvas;)V

    .line 137
    :goto_0
    return-void

    .line 135
    :cond_0
    invoke-direct {p0, p1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->drawRoundedBackgroundWithBorders(Landroid/graphics/Canvas;)V

    goto :goto_0
.end method

.method public getAlpha()I
    .locals 1

    .prologue
    .line 171
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    return v0
.end method

.method public getBorderRadius(Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F
    .locals 1
    .param p1, "location"    # Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    .prologue
    .line 284
    const v0, 0x6258d727    # 1.0E21f

    invoke-virtual {p0, v0, p1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderRadiusOrDefaultTo(FLcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F

    move-result v0

    return v0
.end method

.method public getBorderRadiusOrDefaultTo(FLcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;)F
    .locals 3
    .param p1, "defaultValue"    # F
    .param p2, "location"    # Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;

    .prologue
    .line 289
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    if-nez v1, :cond_1

    .line 299
    .end local p1    # "defaultValue":F
    :cond_0
    :goto_0
    return p1

    .line 293
    .restart local p1    # "defaultValue":F
    :cond_1
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    invoke-virtual {p2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderRadiusLocation;->ordinal()I

    move-result v2

    aget v0, v1, v2

    .line 295
    .local v0, "radius":F
    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v1

    if-nez v1, :cond_0

    move p1, v0

    .line 299
    goto :goto_0
.end method

.method public getBorderWidthOrDefaultTo(FI)F
    .locals 2
    .param p1, "defaultValue"    # F
    .param p2, "spacingType"    # I

    .prologue
    .line 943
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    if-nez v1, :cond_1

    .line 953
    .end local p1    # "defaultValue":F
    :cond_0
    :goto_0
    return p1

    .line 947
    .restart local p1    # "defaultValue":F
    :cond_1
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v1, p2}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v0

    .line 949
    .local v0, "width":F
    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v1

    if-nez v1, :cond_0

    move p1, v0

    .line 953
    goto :goto_0
.end method

.method public getColor()I
    .locals 1
    .annotation build Lcom/facebook/react/common/annotations/VisibleForTesting;
    .end annotation

    .prologue
    .line 328
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mColor:I

    return v0
.end method

.method public getDirectionAwareBorderInsets()Landroid/graphics/RectF;
    .locals 13

    .prologue
    const/4 v10, 0x0

    const/4 v9, 0x1

    .line 1230
    const/4 v11, 0x0

    const/16 v12, 0x8

    invoke-virtual {p0, v11, v12}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderWidthOrDefaultTo(FI)F

    move-result v6

    .line 1231
    .local v6, "borderWidth":F
    invoke-virtual {p0, v6, v9}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderWidthOrDefaultTo(FI)F

    move-result v5

    .line 1232
    .local v5, "borderTopWidth":F
    const/4 v11, 0x3

    invoke-virtual {p0, v6, v11}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderWidthOrDefaultTo(FI)F

    move-result v0

    .line 1233
    .local v0, "borderBottomWidth":F
    invoke-virtual {p0, v6, v10}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderWidthOrDefaultTo(FI)F

    move-result v2

    .line 1234
    .local v2, "borderLeftWidth":F
    const/4 v11, 0x2

    invoke-virtual {p0, v6, v11}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBorderWidthOrDefaultTo(FI)F

    move-result v3

    .line 1236
    .local v3, "borderRightWidth":F
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v12, 0x11

    if-lt v11, v12, :cond_2

    iget-object v11, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v11, :cond_2

    .line 1237
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getResolvedLayoutDirection()I

    move-result v11

    if-ne v11, v9, :cond_3

    .line 1238
    .local v9, "isRTL":Z
    :goto_0
    iget-object v10, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    const/4 v11, 0x4

    invoke-virtual {v10, v11}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v4

    .line 1239
    .local v4, "borderStartWidth":F
    iget-object v10, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    const/4 v11, 0x5

    invoke-virtual {v10, v11}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v1

    .line 1241
    .local v1, "borderEndWidth":F
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->getInstance()Lcom/facebook/react/modules/i18nmanager/I18nUtil;

    move-result-object v10

    iget-object v11, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mContext:Landroid/content/Context;

    invoke-virtual {v10, v11}, Lcom/facebook/react/modules/i18nmanager/I18nUtil;->doLeftAndRightSwapInRTL(Landroid/content/Context;)Z

    move-result v10

    if-eqz v10, :cond_6

    .line 1242
    invoke-static {v4}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v10

    if-eqz v10, :cond_0

    .line 1243
    move v4, v2

    .line 1246
    :cond_0
    invoke-static {v1}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v10

    if-eqz v10, :cond_1

    .line 1247
    move v1, v3

    .line 1250
    :cond_1
    if-eqz v9, :cond_4

    move v7, v1

    .line 1251
    .local v7, "directionAwareBorderLeftWidth":F
    :goto_1
    if-eqz v9, :cond_5

    move v8, v4

    .line 1253
    .local v8, "directionAwareBorderRightWidth":F
    :goto_2
    move v2, v7

    .line 1254
    move v3, v8

    .line 1269
    .end local v1    # "borderEndWidth":F
    .end local v4    # "borderStartWidth":F
    .end local v7    # "directionAwareBorderLeftWidth":F
    .end local v8    # "directionAwareBorderRightWidth":F
    .end local v9    # "isRTL":Z
    :cond_2
    :goto_3
    new-instance v10, Landroid/graphics/RectF;

    invoke-direct {v10, v2, v5, v3, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v10

    :cond_3
    move v9, v10

    .line 1237
    goto :goto_0

    .restart local v1    # "borderEndWidth":F
    .restart local v4    # "borderStartWidth":F
    .restart local v9    # "isRTL":Z
    :cond_4
    move v7, v4

    .line 1250
    goto :goto_1

    .restart local v7    # "directionAwareBorderLeftWidth":F
    :cond_5
    move v8, v1

    .line 1251
    goto :goto_2

    .line 1256
    .end local v7    # "directionAwareBorderLeftWidth":F
    :cond_6
    if-eqz v9, :cond_8

    move v7, v1

    .line 1257
    .restart local v7    # "directionAwareBorderLeftWidth":F
    :goto_4
    if-eqz v9, :cond_9

    move v8, v4

    .line 1259
    .restart local v8    # "directionAwareBorderRightWidth":F
    :goto_5
    invoke-static {v7}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v10

    if-nez v10, :cond_7

    .line 1260
    move v2, v7

    .line 1263
    :cond_7
    invoke-static {v8}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v10

    if-nez v10, :cond_2

    .line 1264
    move v3, v8

    goto :goto_3

    .end local v7    # "directionAwareBorderLeftWidth":F
    .end local v8    # "directionAwareBorderRightWidth":F
    :cond_8
    move v7, v4

    .line 1256
    goto :goto_4

    .restart local v7    # "directionAwareBorderLeftWidth":F
    :cond_9
    move v8, v1

    .line 1257
    goto :goto_5
.end method

.method public getFullBorderRadius()F
    .locals 1

    .prologue
    .line 280
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_0
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    goto :goto_0
.end method

.method public getFullBorderWidth()F
    .locals 2

    .prologue
    const/16 v1, 0x8

    .line 969
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v0

    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    .line 970
    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v0

    .line 969
    :goto_0
    return v0

    .line 970
    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public getOpacity()I
    .locals 2

    .prologue
    .line 181
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mColor:I

    iget v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    invoke-static {v0, v1}, Lcom/facebook/react/views/view/ColorUtil;->multiplyColorAlpha(II)I

    move-result v0

    invoke-static {v0}, Lcom/facebook/react/views/view/ColorUtil;->getOpacityFromColor(I)I

    move-result v0

    return v0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 2
    .param p1, "outline"    # Landroid/graphics/Outline;

    .prologue
    .line 187
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-ge v0, v1, :cond_0

    .line 188
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 198
    :goto_0
    return-void

    .line 191
    :cond_0
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v0

    if-nez v0, :cond_1

    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_2

    :cond_1
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    if-eqz v0, :cond_3

    .line 192
    :cond_2
    invoke-direct {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->updatePath()V

    .line 194
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mPathForBorderRadiusOutline:Landroid/graphics/Path;

    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    goto :goto_0

    .line 196
    :cond_3
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setRect(Landroid/graphics/Rect;)V

    goto :goto_0
.end method

.method public getResolvedLayoutDirection()I
    .locals 1

    .prologue
    .line 309
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mLayoutDirection:I

    return v0
.end method

.method public hasRoundedBorders()Z
    .locals 8

    .prologue
    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v7, 0x0

    .line 140
    iget v3, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    invoke-static {v3}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v3

    if-nez v3, :cond_1

    iget v3, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    cmpl-float v3, v3, v7

    if-lez v3, :cond_1

    .line 152
    :cond_0
    :goto_0
    return v1

    .line 144
    :cond_1
    iget-object v3, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    if-eqz v3, :cond_3

    .line 145
    iget-object v4, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    array-length v5, v4

    move v3, v2

    :goto_1
    if-ge v3, v5, :cond_3

    aget v0, v4, v3

    .line 146
    .local v0, "borderRadii":F
    invoke-static {v0}, Lcom/facebook/yoga/YogaConstants;->isUndefined(F)Z

    move-result v6

    if-nez v6, :cond_2

    cmpl-float v6, v0, v7

    if-gtz v6, :cond_0

    .line 145
    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .end local v0    # "borderRadii":F
    :cond_3
    move v1, v2

    .line 152
    goto :goto_0
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1
    .param p1, "bounds"    # Landroid/graphics/Rect;

    .prologue
    .line 157
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 158
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    .line 159
    return-void
.end method

.method public onResolvedLayoutDirectionChanged(I)Z
    .locals 1
    .param p1, "layoutDirection"    # I

    .prologue
    .line 323
    const/4 v0, 0x0

    return v0
.end method

.method public setAlpha(I)V
    .locals 1
    .param p1, "alpha"    # I

    .prologue
    .line 163
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    if-eq p1, v0, :cond_0

    .line 164
    iput p1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mAlpha:I

    .line 165
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 167
    :cond_0
    return-void
.end method

.method public setBorderColor(IFF)V
    .locals 0
    .param p1, "position"    # I
    .param p2, "rgb"    # F
    .param p3, "alpha"    # F

    .prologue
    .line 221
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->setBorderRGB(IF)V

    .line 222
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->setBorderAlpha(IF)V

    .line 223
    return-void
.end method

.method public setBorderStyle(Ljava/lang/String;)V
    .locals 2
    .param p1, "style"    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 248
    if-nez p1, :cond_1

    const/4 v0, 0x0

    .line 251
    .local v0, "borderStyle":Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;
    :goto_0
    iget-object v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderStyle:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;

    if-eq v1, v0, :cond_0

    .line 252
    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderStyle:Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;

    .line 253
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    .line 254
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 256
    :cond_0
    return-void

    .line 248
    .end local v0    # "borderStyle":Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;
    :cond_1
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 250
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;->valueOf(Ljava/lang/String;)Lcom/facebook/react/views/view/ReactViewBackgroundDrawable$BorderStyle;

    move-result-object v0

    goto :goto_0
.end method

.method public setBorderWidth(IF)V
    .locals 1
    .param p1, "position"    # I
    .param p2, "width"    # F

    .prologue
    .line 201
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    if-nez v0, :cond_0

    .line 202
    new-instance v0, Lcom/facebook/react/uimanager/Spacing;

    invoke-direct {v0}, Lcom/facebook/react/uimanager/Spacing;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    .line 204
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/Spacing;->getRaw(I)F

    move-result v0

    invoke-static {v0, p2}, Lcom/facebook/react/uimanager/FloatUtil;->floatsEqual(FF)Z

    move-result v0

    if-nez v0, :cond_1

    .line 205
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderWidth:Lcom/facebook/react/uimanager/Spacing;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/Spacing;->set(IF)Z

    .line 206
    packed-switch p1, :pswitch_data_0

    .line 216
    :goto_0
    :pswitch_0
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 218
    :cond_1
    return-void

    .line 214
    :pswitch_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    goto :goto_0

    .line 206
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public setColor(I)V
    .locals 0
    .param p1, "color"    # I

    .prologue
    .line 303
    iput p1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mColor:I

    .line 304
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 305
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0
    .param p1, "cf"    # Landroid/graphics/ColorFilter;

    .prologue
    .line 177
    return-void
.end method

.method public setRadius(F)V
    .locals 1
    .param p1, "radius"    # F

    .prologue
    .line 259
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    invoke-static {v0, p1}, Lcom/facebook/react/uimanager/FloatUtil;->floatsEqual(FF)Z

    move-result v0

    if-nez v0, :cond_0

    .line 260
    iput p1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderRadius:F

    .line 261
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    .line 262
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 264
    :cond_0
    return-void
.end method

.method public setRadius(FI)V
    .locals 2
    .param p1, "radius"    # F
    .param p2, "position"    # I

    .prologue
    .line 267
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    if-nez v0, :cond_0

    .line 268
    const/16 v0, 0x8

    new-array v0, v0, [F

    iput-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    .line 269
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    const v1, 0x6258d727    # 1.0E21f

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 272
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    aget v0, v0, p2

    invoke-static {v0, p1}, Lcom/facebook/react/uimanager/FloatUtil;->floatsEqual(FF)Z

    move-result v0

    if-nez v0, :cond_1

    .line 273
    iget-object v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mBorderCornerRadii:[F

    aput p1, v0, p2

    .line 274
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mNeedUpdatePathForBorderRadius:Z

    .line 275
    invoke-virtual {p0}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->invalidateSelf()V

    .line 277
    :cond_1
    return-void
.end method

.method public setResolvedLayoutDirection(I)Z
    .locals 1
    .param p1, "layoutDirection"    # I

    .prologue
    .line 314
    iget v0, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mLayoutDirection:I

    if-eq v0, p1, :cond_0

    .line 315
    iput p1, p0, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->mLayoutDirection:I

    .line 316
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/view/ReactViewBackgroundDrawable;->onResolvedLayoutDirectionChanged(I)Z

    move-result v0

    .line 318
    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
