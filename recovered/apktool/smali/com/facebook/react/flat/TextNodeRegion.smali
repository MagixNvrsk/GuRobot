.class final Lcom/facebook/react/flat/TextNodeRegion;
.super Lcom/facebook/react/flat/NodeRegion;
.source "TextNodeRegion.java"


# instance fields
.field private mLayout:Landroid/text/Layout;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method constructor <init>(FFFFIZLandroid/text/Layout;)V
    .locals 0
    .param p1, "left"    # F
    .param p2, "top"    # F
    .param p3, "right"    # F
    .param p4, "bottom"    # F
    .param p5, "tag"    # I
    .param p6, "isVirtual"    # Z
    .param p7, "layout"    # Landroid/text/Layout;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .prologue
    .line 26
    invoke-direct/range {p0 .. p6}, Lcom/facebook/react/flat/NodeRegion;-><init>(FFFFIZ)V

    .line 27
    iput-object p7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    .line 28
    return-void
.end method


# virtual methods
.method getLayout()Landroid/text/Layout;
    .locals 1
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .prologue
    .line 35
    iget-object v0, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    return-object v0
.end method

.method getReactTag(FF)I
    .locals 10
    .param p1, "touchX"    # F
    .param p2, "touchY"    # F

    .prologue
    const/4 v9, 0x0

    .line 39
    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    if-eqz v7, :cond_0

    .line 40
    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v7}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v4

    .line 41
    .local v4, "text":Ljava/lang/CharSequence;
    instance-of v7, v4, Landroid/text/Spanned;

    if-eqz v7, :cond_0

    .line 42
    invoke-virtual {p0}, Lcom/facebook/react/flat/TextNodeRegion;->getTop()F

    move-result v7

    sub-float v7, p2, v7

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v6

    .line 43
    .local v6, "y":I
    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v7, v9}, Landroid/text/Layout;->getLineTop(I)I

    move-result v7

    if-lt v6, v7, :cond_0

    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    iget-object v8, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v8}, Landroid/text/Layout;->getLineCount()I

    move-result v8

    add-int/lit8 v8, v8, -0x1

    invoke-virtual {v7, v8}, Landroid/text/Layout;->getLineBottom(I)I

    move-result v7

    if-ge v6, v7, :cond_0

    .line 44
    invoke-virtual {p0}, Lcom/facebook/react/flat/TextNodeRegion;->getLeft()F

    move-result v7

    sub-float v7, p1, v7

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    int-to-float v5, v7

    .line 45
    .local v5, "x":F
    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v7, v6}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result v0

    .line 47
    .local v0, "line":I
    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v7, v0}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v7

    cmpg-float v7, v7, v5

    if-gtz v7, :cond_0

    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v7, v0}, Landroid/text/Layout;->getLineRight(I)F

    move-result v7

    cmpg-float v7, v5, v7

    if-gtz v7, :cond_0

    .line 48
    iget-object v7, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v7, v0, v5}, Landroid/text/Layout;->getOffsetForHorizontal(IF)I

    move-result v2

    .local v2, "off":I
    move-object v3, v4

    .line 50
    check-cast v3, Landroid/text/Spanned;

    .line 51
    .local v3, "spanned":Landroid/text/Spanned;
    const-class v7, Lcom/facebook/react/flat/RCTRawText;

    invoke-interface {v3, v2, v2, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lcom/facebook/react/flat/RCTRawText;

    .line 53
    .local v1, "link":[Lcom/facebook/react/flat/RCTRawText;
    array-length v7, v1

    if-eqz v7, :cond_0

    .line 54
    aget-object v7, v1, v9

    invoke-virtual {v7}, Lcom/facebook/react/flat/RCTRawText;->getReactTag()I

    move-result v7

    .line 61
    .end local v0    # "line":I
    .end local v1    # "link":[Lcom/facebook/react/flat/RCTRawText;
    .end local v2    # "off":I
    .end local v3    # "spanned":Landroid/text/Spanned;
    .end local v4    # "text":Ljava/lang/CharSequence;
    .end local v5    # "x":F
    .end local v6    # "y":I
    :goto_0
    return v7

    :cond_0
    invoke-super {p0, p1, p2}, Lcom/facebook/react/flat/NodeRegion;->getReactTag(FF)I

    move-result v7

    goto :goto_0
.end method

.method matchesTag(I)Z
    .locals 9
    .param p1, "tag"    # I

    .prologue
    const/4 v4, 0x1

    const/4 v5, 0x0

    .line 66
    invoke-super {p0, p1}, Lcom/facebook/react/flat/NodeRegion;->matchesTag(I)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 82
    :cond_0
    :goto_0
    return v4

    .line 70
    :cond_1
    iget-object v6, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    if-eqz v6, :cond_2

    .line 71
    iget-object v6, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    invoke-virtual {v6}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    .line 72
    .local v3, "text":Ljava/lang/CharSequence;
    instance-of v6, v3, Landroid/text/Spanned;

    if-eqz v6, :cond_2

    move-object v1, v3

    .line 73
    check-cast v1, Landroid/text/Spanned;

    .line 74
    .local v1, "spannedText":Landroid/text/Spanned;
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v6

    const-class v7, Lcom/facebook/react/flat/RCTRawText;

    invoke-interface {v1, v5, v6, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lcom/facebook/react/flat/RCTRawText;

    .line 75
    .local v2, "spans":[Lcom/facebook/react/flat/RCTRawText;
    array-length v7, v2

    move v6, v5

    :goto_1
    if-ge v6, v7, :cond_2

    aget-object v0, v2, v6

    .line 76
    .local v0, "span":Lcom/facebook/react/flat/RCTRawText;
    invoke-virtual {v0}, Lcom/facebook/react/flat/RCTRawText;->getReactTag()I

    move-result v8

    if-eq v8, p1, :cond_0

    .line 75
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .end local v0    # "span":Lcom/facebook/react/flat/RCTRawText;
    .end local v1    # "spannedText":Landroid/text/Spanned;
    .end local v2    # "spans":[Lcom/facebook/react/flat/RCTRawText;
    .end local v3    # "text":Ljava/lang/CharSequence;
    :cond_2
    move v4, v5

    .line 82
    goto :goto_0
.end method

.method public setLayout(Landroid/text/Layout;)V
    .locals 0
    .param p1, "layout"    # Landroid/text/Layout;

    .prologue
    .line 31
    iput-object p1, p0, Lcom/facebook/react/flat/TextNodeRegion;->mLayout:Landroid/text/Layout;

    .line 32
    return-void
.end method
