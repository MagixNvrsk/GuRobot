.class public Lcom/cmcewen/blurview/BlurringView;
.super Landroid/view/View;
.source "BlurringView.java"


# instance fields
.field private mBitmapToBlur:Landroid/graphics/Bitmap;

.field private mBlurInput:Landroid/support/v8/renderscript/Allocation;

.field private mBlurOutput:Landroid/support/v8/renderscript/Allocation;

.field private mBlurScript:Landroid/support/v8/renderscript/ScriptIntrinsicBlur;

.field private mBlurredBitmap:Landroid/graphics/Bitmap;

.field protected mBlurredView:Landroid/view/View;

.field private mBlurredViewHeight:I

.field private mBlurredViewWidth:I

.field private mBlurringCanvas:Landroid/graphics/Canvas;

.field private mDownsampleFactor:I

.field private mDownsampleFactorChanged:Z

.field private mOverlayColor:I

.field private mRenderScript:Landroid/support/v8/renderscript/RenderScript;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/ThemedReactContext;)V
    .locals 1
    .param p1, "context"    # Lcom/facebook/react/uimanager/ThemedReactContext;

    .prologue
    .line 30
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/cmcewen/blurview/BlurringView;-><init>(Lcom/facebook/react/uimanager/ThemedReactContext;Landroid/util/AttributeSet;)V

    .line 31
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/uimanager/ThemedReactContext;Landroid/util/AttributeSet;)V
    .locals 6
    .param p1, "context"    # Lcom/facebook/react/uimanager/ThemedReactContext;
    .param p2, "attrs"    # Landroid/util/AttributeSet;

    .prologue
    .line 34
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 36
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    .line 37
    .local v4, "res":Landroid/content/res/Resources;
    sget v5, Lcom/cmcewen/blurview/R$integer;->default_blur_radius:I

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v1

    .line 38
    .local v1, "defaultBlurRadius":I
    sget v5, Lcom/cmcewen/blurview/R$integer;->default_downsample_factor:I

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v2

    .line 39
    .local v2, "defaultDownsampleFactor":I
    sget v5, Lcom/cmcewen/blurview/R$color;->default_overlay_color:I

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    .line 41
    .local v3, "defaultOverlayColor":I
    invoke-direct {p0, p1}, Lcom/cmcewen/blurview/BlurringView;->initializeRenderScript(Landroid/content/Context;)V

    .line 43
    sget-object v5, Lcom/cmcewen/blurview/R$styleable;->PxBlurringView:[I

    invoke-virtual {p1, p2, v5}, Lcom/facebook/react/uimanager/ThemedReactContext;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    .line 44
    .local v0, "a":Landroid/content/res/TypedArray;
    sget v5, Lcom/cmcewen/blurview/R$styleable;->PxBlurringView_blurRadius:I

    invoke-virtual {v0, v5, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    invoke-virtual {p0, v5}, Lcom/cmcewen/blurview/BlurringView;->setBlurRadius(I)V

    .line 45
    sget v5, Lcom/cmcewen/blurview/R$styleable;->PxBlurringView_downsampleFactor:I

    invoke-virtual {v0, v5, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    invoke-virtual {p0, v5}, Lcom/cmcewen/blurview/BlurringView;->setDownsampleFactor(I)V

    .line 47
    sget v5, Lcom/cmcewen/blurview/R$styleable;->PxBlurringView_overlayColor:I

    invoke-virtual {v0, v5, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    invoke-virtual {p0, v5}, Lcom/cmcewen/blurview/BlurringView;->setOverlayColor(I)V

    .line 48
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 49
    return-void
.end method

.method private checkForCircularReference()V
    .locals 5

    .prologue
    .line 183
    iget-object v2, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-nez v2, :cond_1

    .line 196
    :cond_0
    :goto_0
    return-void

    .line 185
    :cond_1
    iget-object v2, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->getId()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_2

    const/4 v2, 0x1

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 186
    .local v0, "circularReference":Ljava/lang/Boolean;
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 187
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->getContext()Landroid/content/Context;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/ThemedReactContext;

    .line 188
    .local v1, "reactContext":Lcom/facebook/react/uimanager/ThemedReactContext;
    const-class v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/ThemedReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const-string v3, "ReactNativeBlurError"

    const-string v4, "BlurView must not be a child of the view that is being blurred."

    .line 189
    invoke-interface {v2, v3, v4}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    .line 192
    const/4 v2, 0x0

    invoke-virtual {p0, v2}, Lcom/cmcewen/blurview/BlurringView;->setBlurredView(Landroid/view/View;)V

    .line 193
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    goto :goto_0

    .line 185
    .end local v0    # "circularReference":Ljava/lang/Boolean;
    .end local v1    # "reactContext":Lcom/facebook/react/uimanager/ThemedReactContext;
    :cond_2
    const/4 v2, 0x0

    goto :goto_1
.end method

.method private initializeRenderScript(Landroid/content/Context;)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    .prologue
    .line 110
    invoke-static {p1}, Landroid/support/v8/renderscript/RenderScript;->create(Landroid/content/Context;)Landroid/support/v8/renderscript/RenderScript;

    move-result-object v0

    iput-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    .line 111
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    invoke-static {v1}, Landroid/support/v8/renderscript/Element;->U8_4(Landroid/support/v8/renderscript/RenderScript;)Landroid/support/v8/renderscript/Element;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/support/v8/renderscript/ScriptIntrinsicBlur;->create(Landroid/support/v8/renderscript/RenderScript;Landroid/support/v8/renderscript/Element;)Landroid/support/v8/renderscript/ScriptIntrinsicBlur;

    move-result-object v0

    iput-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurScript:Landroid/support/v8/renderscript/ScriptIntrinsicBlur;

    .line 112
    return-void
.end method


# virtual methods
.method protected blur()V
    .locals 2

    .prologue
    .line 160
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurInput:Landroid/support/v8/renderscript/Allocation;

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v0, v1}, Landroid/support/v8/renderscript/Allocation;->copyFrom(Landroid/graphics/Bitmap;)V

    .line 161
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurScript:Landroid/support/v8/renderscript/ScriptIntrinsicBlur;

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurInput:Landroid/support/v8/renderscript/Allocation;

    invoke-virtual {v0, v1}, Landroid/support/v8/renderscript/ScriptIntrinsicBlur;->setInput(Landroid/support/v8/renderscript/Allocation;)V

    .line 162
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurScript:Landroid/support/v8/renderscript/ScriptIntrinsicBlur;

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurOutput:Landroid/support/v8/renderscript/Allocation;

    invoke-virtual {v0, v1}, Landroid/support/v8/renderscript/ScriptIntrinsicBlur;->forEach(Landroid/support/v8/renderscript/Allocation;)V

    .line 163
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurOutput:Landroid/support/v8/renderscript/Allocation;

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v0, v1}, Landroid/support/v8/renderscript/Allocation;->copyTo(Landroid/graphics/Bitmap;)V

    .line 164
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 0

    .prologue
    .line 168
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 169
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 170
    invoke-direct {p0}, Lcom/cmcewen/blurview/BlurringView;->checkForCircularReference()V

    .line 171
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    .prologue
    .line 175
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 176
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    if-eqz v0, :cond_0

    .line 177
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    invoke-virtual {v0}, Landroid/support/v8/renderscript/RenderScript;->destroy()V

    .line 179
    :cond_0
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 4
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    .prologue
    const/4 v3, 0x0

    .line 59
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 61
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    if-eqz v0, :cond_1

    .line 62
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->prepare()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 66
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v0, :cond_2

    .line 67
    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 72
    :goto_0
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v0, v1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 73
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->blur()V

    .line 75
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 76
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getX()F

    move-result v0

    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->getX()F

    move-result v1

    sub-float/2addr v0, v1

    iget-object v1, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getY()F

    move-result v1

    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->getY()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 77
    iget v0, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    int-to-float v0, v0

    iget v1, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    int-to-float v1, v1

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->scale(FF)V

    .line 78
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v3, v3, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 79
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 81
    :cond_0
    iget v0, p0, Lcom/cmcewen/blurview/BlurringView;->mOverlayColor:I

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 83
    :cond_1
    return-void

    .line 69
    :cond_2
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/Bitmap;->eraseColor(I)V

    goto :goto_0
.end method

.method protected prepare()Z
    .locals 9

    .prologue
    const/4 v5, 0x1

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    .line 115
    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v3

    .line 116
    .local v3, "width":I
    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    move-result v0

    .line 118
    .local v0, "height":I
    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz v6, :cond_0

    iget-boolean v6, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactorChanged:Z

    if-nez v6, :cond_0

    iget v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredViewWidth:I

    if-ne v6, v3, :cond_0

    iget v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredViewHeight:I

    if-eq v6, v0, :cond_5

    .line 120
    :cond_0
    iput-boolean v4, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactorChanged:Z

    .line 122
    iput v3, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredViewWidth:I

    .line 123
    iput v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredViewHeight:I

    .line 125
    iget v6, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    div-int v2, v3, v6

    .line 126
    .local v2, "scaledWidth":I
    iget v6, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    div-int v1, v0, v6

    .line 134
    .local v1, "scaledHeight":I
    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v6, :cond_1

    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    .line 135
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    if-ne v6, v2, :cond_1

    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    .line 136
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    if-eq v6, v1, :cond_4

    .line 137
    :cond_1
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v1, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    iput-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    .line 139
    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    if-nez v6, :cond_3

    .line 156
    .end local v1    # "scaledHeight":I
    .end local v2    # "scaledWidth":I
    :cond_2
    :goto_0
    return v4

    .line 143
    .restart local v1    # "scaledHeight":I
    .restart local v2    # "scaledWidth":I
    :cond_3
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v1, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    iput-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    .line 145
    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v6, :cond_2

    .line 150
    :cond_4
    new-instance v4, Landroid/graphics/Canvas;

    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-direct {v4, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object v4, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurringCanvas:Landroid/graphics/Canvas;

    .line 151
    iget-object v4, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurringCanvas:Landroid/graphics/Canvas;

    iget v6, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    int-to-float v6, v6

    div-float v6, v8, v6

    iget v7, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    int-to-float v7, v7

    div-float v7, v8, v7

    invoke-virtual {v4, v6, v7}, Landroid/graphics/Canvas;->scale(FF)V

    .line 152
    iget-object v4, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    sget-object v7, Landroid/support/v8/renderscript/Allocation$MipmapControl;->MIPMAP_NONE:Landroid/support/v8/renderscript/Allocation$MipmapControl;

    invoke-static {v4, v6, v7, v5}, Landroid/support/v8/renderscript/Allocation;->createFromBitmap(Landroid/support/v8/renderscript/RenderScript;Landroid/graphics/Bitmap;Landroid/support/v8/renderscript/Allocation$MipmapControl;I)Landroid/support/v8/renderscript/Allocation;

    move-result-object v4

    iput-object v4, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurInput:Landroid/support/v8/renderscript/Allocation;

    .line 154
    iget-object v4, p0, Lcom/cmcewen/blurview/BlurringView;->mRenderScript:Landroid/support/v8/renderscript/RenderScript;

    iget-object v6, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurInput:Landroid/support/v8/renderscript/Allocation;

    invoke-virtual {v6}, Landroid/support/v8/renderscript/Allocation;->getType()Landroid/support/v8/renderscript/Type;

    move-result-object v6

    invoke-static {v4, v6}, Landroid/support/v8/renderscript/Allocation;->createTyped(Landroid/support/v8/renderscript/RenderScript;Landroid/support/v8/renderscript/Type;)Landroid/support/v8/renderscript/Allocation;

    move-result-object v4

    iput-object v4, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurOutput:Landroid/support/v8/renderscript/Allocation;

    .end local v1    # "scaledHeight":I
    .end local v2    # "scaledWidth":I
    :cond_5
    move v4, v5

    .line 156
    goto :goto_0
.end method

.method public setBlurRadius(I)V
    .locals 2
    .param p1, "radius"    # I

    .prologue
    .line 86
    iget-object v0, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurScript:Landroid/support/v8/renderscript/ScriptIntrinsicBlur;

    int-to-float v1, p1

    invoke-virtual {v0, v1}, Landroid/support/v8/renderscript/ScriptIntrinsicBlur;->setRadius(F)V

    .line 87
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 88
    return-void
.end method

.method public setBlurredView(Landroid/view/View;)V
    .locals 0
    .param p1, "blurredView"    # Landroid/view/View;

    .prologue
    .line 52
    iput-object p1, p0, Lcom/cmcewen/blurview/BlurringView;->mBlurredView:Landroid/view/View;

    .line 53
    invoke-direct {p0}, Lcom/cmcewen/blurview/BlurringView;->checkForCircularReference()V

    .line 54
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 55
    return-void
.end method

.method public setDownsampleFactor(I)V
    .locals 2
    .param p1, "factor"    # I

    .prologue
    .line 91
    if-gtz p1, :cond_0

    .line 92
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Downsample factor must be greater than 0."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 95
    :cond_0
    iget v0, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    if-eq v0, p1, :cond_1

    .line 96
    iput p1, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactor:I

    .line 97
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/cmcewen/blurview/BlurringView;->mDownsampleFactorChanged:Z

    .line 98
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 100
    :cond_1
    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1
    .param p1, "color"    # I

    .prologue
    .line 103
    iget v0, p0, Lcom/cmcewen/blurview/BlurringView;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    .line 104
    iput p1, p0, Lcom/cmcewen/blurview/BlurringView;->mOverlayColor:I

    .line 105
    invoke-virtual {p0}, Lcom/cmcewen/blurview/BlurringView;->invalidate()V

    .line 107
    :cond_0
    return-void
.end method
