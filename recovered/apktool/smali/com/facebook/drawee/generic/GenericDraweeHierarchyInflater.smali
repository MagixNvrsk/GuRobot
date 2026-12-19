.class public Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;
.super Ljava/lang/Object;
.source "GenericDraweeHierarchyInflater.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "gdhAttrs"    # Landroid/content/res/TypedArray;
    .param p2, "attrId"    # I
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 261
    const/4 v1, 0x0

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    .line 262
    .local v0, "resourceId":I
    if-nez v0, :cond_0

    const/4 v1, 0x0

    :goto_0
    return-object v1

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    goto :goto_0
.end method

.method private static getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;
    .locals 1
    .param p0, "builder"    # Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;
    .annotation build Lcom/facebook/infer/annotation/ReturnsOwnership;
    .end annotation

    .prologue
    .line 250
    invoke-virtual {p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->getRoundingParams()Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v0

    if-nez v0, :cond_0

    .line 251
    new-instance v0, Lcom/facebook/drawee/generic/RoundingParams;

    invoke-direct {v0}, Lcom/facebook/drawee/generic/RoundingParams;-><init>()V

    invoke-virtual {p0, v0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setRoundingParams(Lcom/facebook/drawee/generic/RoundingParams;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    .line 253
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->getRoundingParams()Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v0

    return-object v0
.end method

.method private static getScaleTypeFromXml(Landroid/content/res/TypedArray;I)Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;
    .locals 2
    .param p0, "gdhAttrs"    # Landroid/content/res/TypedArray;
    .param p1, "attrId"    # I
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 273
    const/4 v0, -0x2

    invoke-virtual {p0, p1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 296
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "XML attribute not specified!"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 275
    :pswitch_0
    const/4 v0, 0x0

    .line 293
    :goto_0
    return-object v0

    .line 277
    :pswitch_1
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->FIT_XY:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 279
    :pswitch_2
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->FIT_START:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 281
    :pswitch_3
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->FIT_CENTER:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 283
    :pswitch_4
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->FIT_END:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 285
    :pswitch_5
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->CENTER:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 287
    :pswitch_6
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->CENTER_INSIDE:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 289
    :pswitch_7
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->CENTER_CROP:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 291
    :pswitch_8
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->FOCUS_CROP:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 293
    :pswitch_9
    sget-object v0, Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;->FIT_BOTTOM_START:Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    goto :goto_0

    .line 273
    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
        :pswitch_8
        :pswitch_9
    .end packed-switch
.end method

.method public static inflateBuilder(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;
    .locals 3
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "attrs"    # Landroid/util/AttributeSet;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 79
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    .line 80
    .local v1, "resources":Landroid/content/res/Resources;
    new-instance v0, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    invoke-direct {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;-><init>(Landroid/content/res/Resources;)V

    .line 81
    .local v0, "builder":Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;
    invoke-static {v0, p0, p1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->updateBuilder(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    move-result-object v2

    return-object v2
.end method

.method public static inflateHierarchy(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/facebook/drawee/generic/GenericDraweeHierarchy;
    .locals 1
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "attrs"    # Landroid/util/AttributeSet;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 69
    invoke-static {p0, p1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->inflateBuilder(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->build()Lcom/facebook/drawee/generic/GenericDraweeHierarchy;

    move-result-object v0

    return-object v0
.end method

.method public static updateBuilder(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;
    .locals 24
    .param p0, "builder"    # Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 100
    const/4 v9, 0x0

    .line 101
    .local v9, "progressBarAutoRotateInterval":I
    const/16 v18, 0x0

    .line 102
    .local v18, "roundedCornerRadius":I
    const/4 v15, 0x1

    .line 103
    .local v15, "roundTopLeft":Z
    const/16 v16, 0x1

    .line 104
    .local v16, "roundTopRight":Z
    const/4 v11, 0x1

    .line 105
    .local v11, "roundBottomLeft":Z
    const/4 v12, 0x1

    .line 106
    .local v12, "roundBottomRight":Z
    const/16 v17, 0x1

    .line 107
    .local v17, "roundTopStart":Z
    const/4 v14, 0x1

    .line 108
    .local v14, "roundTopEnd":Z
    const/4 v13, 0x1

    .line 109
    .local v13, "roundBottomStart":Z
    const/4 v10, 0x1

    .line 111
    .local v10, "roundBottomEnd":Z
    if-eqz p2, :cond_1e

    .line 112
    sget-object v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy:[I

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, v19

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v6

    .line 116
    .local v6, "gdhAttrs":Landroid/content/res/TypedArray;
    :try_start_0
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v8

    .line 117
    .local v8, "indexCount":I
    const/4 v7, 0x0

    .local v7, "i":I
    :goto_0
    if-ge v7, v8, :cond_1d

    .line 118
    invoke-virtual {v6, v7}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v5

    .line 120
    .local v5, "attr":I
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_actualImageScaleType:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_1

    .line 121
    invoke-static {v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getScaleTypeFromXml(Landroid/content/res/TypedArray;I)Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setActualImageScaleType(Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    .line 117
    :cond_0
    :goto_1
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    .line 123
    :cond_1
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_placeholderImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_2

    .line 124
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setPlaceholderImage(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 212
    .end local v5    # "attr":I
    .end local v7    # "i":I
    .end local v8    # "indexCount":I
    :catchall_0
    move-exception v19

    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 214
    sget v20, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v21, 0x11

    move/from16 v0, v20

    move/from16 v1, v21

    if-lt v0, v1, :cond_2e

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v20

    .line 215
    invoke-virtual/range {v20 .. v20}, Landroid/content/res/Configuration;->getLayoutDirection()I

    move-result v20

    const/16 v21, 0x1

    move/from16 v0, v20

    move/from16 v1, v21

    if-ne v0, v1, :cond_2e

    .line 216
    if-eqz v15, :cond_2a

    if-eqz v14, :cond_2a

    const/4 v15, 0x1

    .line 217
    :goto_2
    if-eqz v16, :cond_2b

    if-eqz v17, :cond_2b

    const/16 v16, 0x1

    .line 218
    :goto_3
    if-eqz v12, :cond_2c

    if-eqz v13, :cond_2c

    const/4 v12, 0x1

    .line 219
    :goto_4
    if-eqz v11, :cond_2d

    if-eqz v10, :cond_2d

    const/4 v11, 0x1

    .line 224
    :goto_5
    throw v19

    .line 126
    .restart local v5    # "attr":I
    .restart local v7    # "i":I
    .restart local v8    # "indexCount":I
    :cond_2
    :try_start_1
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_pressedStateOverlayImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_3

    .line 127
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setPressedStateOverlay(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto :goto_1

    .line 129
    :cond_3
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_progressBarImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_4

    .line 130
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setProgressBarImage(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto :goto_1

    .line 133
    :cond_4
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_fadeDuration:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_5

    .line 134
    const/16 v19, 0x0

    move/from16 v0, v19

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v19

    move-object/from16 v0, p0

    move/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setFadeDuration(I)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 136
    :cond_5
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_viewAspectRatio:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_6

    .line 137
    const/16 v19, 0x0

    move/from16 v0, v19

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v19

    move-object/from16 v0, p0

    move/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setDesiredAspectRatio(F)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 139
    :cond_6
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_placeholderImageScaleType:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_7

    .line 140
    invoke-static {v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getScaleTypeFromXml(Landroid/content/res/TypedArray;I)Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setPlaceholderImageScaleType(Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 142
    :cond_7
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_retryImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_8

    .line 143
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setRetryImage(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 145
    :cond_8
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_retryImageScaleType:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_9

    .line 146
    invoke-static {v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getScaleTypeFromXml(Landroid/content/res/TypedArray;I)Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setRetryImageScaleType(Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 148
    :cond_9
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_failureImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_a

    .line 149
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setFailureImage(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 151
    :cond_a
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_failureImageScaleType:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_b

    .line 152
    invoke-static {v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getScaleTypeFromXml(Landroid/content/res/TypedArray;I)Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setFailureImageScaleType(Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 154
    :cond_b
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_progressBarImageScaleType:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_c

    .line 155
    invoke-static {v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getScaleTypeFromXml(Landroid/content/res/TypedArray;I)Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setProgressBarImageScaleType(Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 157
    :cond_c
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_progressBarAutoRotateInterval:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_d

    .line 159
    invoke-virtual {v6, v5, v9}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v9

    goto/16 :goto_1

    .line 161
    :cond_d
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_backgroundImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_e

    .line 162
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setBackground(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 164
    :cond_e
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_overlayImage:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_f

    .line 165
    move-object/from16 v0, p1

    invoke-static {v0, v6, v5}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getDrawable(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    move-result-object v19

    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setOverlay(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    goto/16 :goto_1

    .line 167
    :cond_f
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundAsCircle:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_10

    .line 168
    invoke-static/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v19

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v20

    invoke-virtual/range {v19 .. v20}, Lcom/facebook/drawee/generic/RoundingParams;->setRoundAsCircle(Z)Lcom/facebook/drawee/generic/RoundingParams;

    goto/16 :goto_1

    .line 170
    :cond_10
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundedCornerRadius:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_11

    .line 171
    move/from16 v0, v18

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v18

    goto/16 :goto_1

    .line 173
    :cond_11
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundTopLeft:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_12

    .line 174
    invoke-virtual {v6, v5, v15}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v15

    goto/16 :goto_1

    .line 176
    :cond_12
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundTopRight:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_13

    .line 177
    move/from16 v0, v16

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v16

    goto/16 :goto_1

    .line 179
    :cond_13
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundBottomLeft:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_14

    .line 180
    invoke-virtual {v6, v5, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v11

    goto/16 :goto_1

    .line 182
    :cond_14
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundBottomRight:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_15

    .line 183
    invoke-virtual {v6, v5, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v12

    goto/16 :goto_1

    .line 185
    :cond_15
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundTopStart:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_16

    .line 186
    move/from16 v0, v17

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v17

    goto/16 :goto_1

    .line 188
    :cond_16
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundTopEnd:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_17

    .line 189
    invoke-virtual {v6, v5, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v14

    goto/16 :goto_1

    .line 191
    :cond_17
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundBottomStart:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_18

    .line 192
    invoke-virtual {v6, v5, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v13

    goto/16 :goto_1

    .line 194
    :cond_18
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundBottomEnd:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_19

    .line 195
    invoke-virtual {v6, v5, v10}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v10

    goto/16 :goto_1

    .line 197
    :cond_19
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundWithOverlayColor:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_1a

    .line 198
    invoke-static/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v19

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v20

    invoke-virtual/range {v19 .. v20}, Lcom/facebook/drawee/generic/RoundingParams;->setOverlayColor(I)Lcom/facebook/drawee/generic/RoundingParams;

    goto/16 :goto_1

    .line 200
    :cond_1a
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundingBorderWidth:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_1b

    .line 201
    invoke-static/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v19

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v20

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    invoke-virtual/range {v19 .. v20}, Lcom/facebook/drawee/generic/RoundingParams;->setBorderWidth(F)Lcom/facebook/drawee/generic/RoundingParams;

    goto/16 :goto_1

    .line 203
    :cond_1b
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundingBorderColor:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_1c

    .line 204
    invoke-static/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v19

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v20

    invoke-virtual/range {v19 .. v20}, Lcom/facebook/drawee/generic/RoundingParams;->setBorderColor(I)Lcom/facebook/drawee/generic/RoundingParams;

    goto/16 :goto_1

    .line 206
    :cond_1c
    sget v19, Lcom/facebook/drawee/R$styleable;->GenericDraweeHierarchy_roundingBorderPadding:I

    move/from16 v0, v19

    if-ne v5, v0, :cond_0

    .line 207
    invoke-static/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v19

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v6, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v20

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    invoke-virtual/range {v19 .. v20}, Lcom/facebook/drawee/generic/RoundingParams;->setPadding(F)Lcom/facebook/drawee/generic/RoundingParams;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_1

    .line 212
    .end local v5    # "attr":I
    :cond_1d
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 214
    sget v19, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v20, 0x11

    move/from16 v0, v19

    move/from16 v1, v20

    if-lt v0, v1, :cond_25

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v19

    invoke-virtual/range {v19 .. v19}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v19

    .line 215
    invoke-virtual/range {v19 .. v19}, Landroid/content/res/Configuration;->getLayoutDirection()I

    move-result v19

    const/16 v20, 0x1

    move/from16 v0, v19

    move/from16 v1, v20

    if-ne v0, v1, :cond_25

    .line 216
    if-eqz v15, :cond_21

    if-eqz v14, :cond_21

    const/4 v15, 0x1

    .line 217
    :goto_6
    if-eqz v16, :cond_22

    if-eqz v17, :cond_22

    const/16 v16, 0x1

    .line 218
    :goto_7
    if-eqz v12, :cond_23

    if-eqz v13, :cond_23

    const/4 v12, 0x1

    .line 219
    :goto_8
    if-eqz v11, :cond_24

    if-eqz v10, :cond_24

    const/4 v11, 0x1

    .line 231
    .end local v6    # "gdhAttrs":Landroid/content/res/TypedArray;
    .end local v7    # "i":I
    .end local v8    # "indexCount":I
    :cond_1e
    :goto_9
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->getProgressBarImage()Landroid/graphics/drawable/Drawable;

    move-result-object v19

    if-eqz v19, :cond_1f

    if-lez v9, :cond_1f

    .line 232
    new-instance v19, Lcom/facebook/drawee/drawable/AutoRotateDrawable;

    .line 233
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->getProgressBarImage()Landroid/graphics/drawable/Drawable;

    move-result-object v20

    move-object/from16 v0, v19

    move-object/from16 v1, v20

    invoke-direct {v0, v1, v9}, Lcom/facebook/drawee/drawable/AutoRotateDrawable;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 232
    move-object/from16 v0, p0

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;->setProgressBarImage(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;

    .line 237
    :cond_1f
    if-lez v18, :cond_20

    .line 238
    invoke-static/range {p0 .. p0}, Lcom/facebook/drawee/generic/GenericDraweeHierarchyInflater;->getRoundingParams(Lcom/facebook/drawee/generic/GenericDraweeHierarchyBuilder;)Lcom/facebook/drawee/generic/RoundingParams;

    move-result-object v23

    if-eqz v15, :cond_33

    move/from16 v0, v18

    int-to-float v0, v0

    move/from16 v19, v0

    move/from16 v22, v19

    :goto_a
    if-eqz v16, :cond_34

    move/from16 v0, v18

    int-to-float v0, v0

    move/from16 v19, v0

    move/from16 v21, v19

    :goto_b
    if-eqz v12, :cond_35

    move/from16 v0, v18

    int-to-float v0, v0

    move/from16 v19, v0

    move/from16 v20, v19

    :goto_c
    if-eqz v11, :cond_36

    move/from16 v0, v18

    int-to-float v0, v0

    move/from16 v19, v0

    :goto_d
    move-object/from16 v0, v23

    move/from16 v1, v22

    move/from16 v2, v21

    move/from16 v3, v20

    move/from16 v4, v19

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/facebook/drawee/generic/RoundingParams;->setCornersRadii(FFFF)Lcom/facebook/drawee/generic/RoundingParams;

    .line 245
    :cond_20
    return-object p0

    .line 216
    .restart local v6    # "gdhAttrs":Landroid/content/res/TypedArray;
    .restart local v7    # "i":I
    .restart local v8    # "indexCount":I
    :cond_21
    const/4 v15, 0x0

    goto :goto_6

    .line 217
    :cond_22
    const/16 v16, 0x0

    goto :goto_7

    .line 218
    :cond_23
    const/4 v12, 0x0

    goto :goto_8

    .line 219
    :cond_24
    const/4 v11, 0x0

    goto :goto_9

    .line 221
    :cond_25
    if-eqz v15, :cond_26

    if-eqz v17, :cond_26

    const/4 v15, 0x1

    .line 222
    :goto_e
    if-eqz v16, :cond_27

    if-eqz v14, :cond_27

    const/16 v16, 0x1

    .line 223
    :goto_f
    if-eqz v12, :cond_28

    if-eqz v10, :cond_28

    const/4 v12, 0x1

    .line 224
    :goto_10
    if-eqz v11, :cond_29

    if-eqz v13, :cond_29

    const/4 v11, 0x1

    .line 227
    :goto_11
    goto :goto_9

    .line 221
    :cond_26
    const/4 v15, 0x0

    goto :goto_e

    .line 222
    :cond_27
    const/16 v16, 0x0

    goto :goto_f

    .line 223
    :cond_28
    const/4 v12, 0x0

    goto :goto_10

    .line 224
    :cond_29
    const/4 v11, 0x0

    goto :goto_11

    .line 216
    .end local v7    # "i":I
    .end local v8    # "indexCount":I
    :cond_2a
    const/4 v15, 0x0

    goto/16 :goto_2

    .line 217
    :cond_2b
    const/16 v16, 0x0

    goto/16 :goto_3

    .line 218
    :cond_2c
    const/4 v12, 0x0

    goto/16 :goto_4

    .line 219
    :cond_2d
    const/4 v11, 0x0

    goto/16 :goto_5

    .line 221
    :cond_2e
    if-eqz v15, :cond_2f

    if-eqz v17, :cond_2f

    const/4 v15, 0x1

    .line 222
    :goto_12
    if-eqz v16, :cond_30

    if-eqz v14, :cond_30

    const/16 v16, 0x1

    .line 223
    :goto_13
    if-eqz v12, :cond_31

    if-eqz v10, :cond_31

    const/4 v12, 0x1

    .line 224
    :goto_14
    if-eqz v11, :cond_32

    if-eqz v13, :cond_32

    const/4 v11, 0x1

    :goto_15
    goto/16 :goto_5

    .line 221
    :cond_2f
    const/4 v15, 0x0

    goto :goto_12

    .line 222
    :cond_30
    const/16 v16, 0x0

    goto :goto_13

    .line 223
    :cond_31
    const/4 v12, 0x0

    goto :goto_14

    .line 224
    :cond_32
    const/4 v11, 0x0

    goto :goto_15

    .line 238
    .end local v6    # "gdhAttrs":Landroid/content/res/TypedArray;
    :cond_33
    const/16 v19, 0x0

    move/from16 v22, v19

    goto :goto_a

    :cond_34
    const/16 v19, 0x0

    move/from16 v21, v19

    goto :goto_b

    :cond_35
    const/16 v19, 0x0

    move/from16 v20, v19

    goto :goto_c

    :cond_36
    const/16 v19, 0x0

    goto :goto_d
.end method
