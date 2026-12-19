.class public Lorg/devio/rn/splashscreen/SplashScreen;
.super Ljava/lang/Object;
.source "SplashScreen.java"


# static fields
.field private static mActivity:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference",
            "<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private static mSplashDialog:Landroid/app/Dialog;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Landroid/app/Dialog;
    .locals 1

    .prologue
    .line 17
    sget-object v0, Lorg/devio/rn/splashscreen/SplashScreen;->mSplashDialog:Landroid/app/Dialog;

    return-object v0
.end method

.method static synthetic access$002(Landroid/app/Dialog;)Landroid/app/Dialog;
    .locals 0
    .param p0, "x0"    # Landroid/app/Dialog;

    .prologue
    .line 17
    sput-object p0, Lorg/devio/rn/splashscreen/SplashScreen;->mSplashDialog:Landroid/app/Dialog;

    return-object p0
.end method

.method public static hide(Landroid/app/Activity;)V
    .locals 2
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 63
    if-nez p0, :cond_2

    .line 64
    sget-object v1, Lorg/devio/rn/splashscreen/SplashScreen;->mActivity:Ljava/lang/ref/WeakReference;

    if-nez v1, :cond_1

    .line 91
    :cond_0
    :goto_0
    return-void

    .line 67
    :cond_1
    sget-object v1, Lorg/devio/rn/splashscreen/SplashScreen;->mActivity:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    .end local p0    # "activity":Landroid/app/Activity;
    check-cast p0, Landroid/app/Activity;

    .line 70
    .restart local p0    # "activity":Landroid/app/Activity;
    :cond_2
    if-eqz p0, :cond_0

    .line 72
    move-object v0, p0

    .line 74
    .local v0, "_activity":Landroid/app/Activity;
    new-instance v1, Lorg/devio/rn/splashscreen/SplashScreen$2;

    invoke-direct {v1, v0}, Lorg/devio/rn/splashscreen/SplashScreen$2;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_0
.end method

.method public static show(Landroid/app/Activity;)V
    .locals 1
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 56
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lorg/devio/rn/splashscreen/SplashScreen;->show(Landroid/app/Activity;Z)V

    .line 57
    return-void
.end method

.method public static show(Landroid/app/Activity;I)V
    .locals 1
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "themeResId"    # I

    .prologue
    .line 25
    if-nez p0, :cond_0

    .line 41
    :goto_0
    return-void

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lorg/devio/rn/splashscreen/SplashScreen;->mActivity:Ljava/lang/ref/WeakReference;

    .line 27
    new-instance v0, Lorg/devio/rn/splashscreen/SplashScreen$1;

    invoke-direct {v0, p0, p1}, Lorg/devio/rn/splashscreen/SplashScreen$1;-><init>(Landroid/app/Activity;I)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_0
.end method

.method public static show(Landroid/app/Activity;Z)V
    .locals 1
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "fullScreen"    # Z

    .prologue
    .line 47
    if-eqz p1, :cond_0

    sget v0, Lorg/devio/rn/splashscreen/R$style;->SplashScreen_Fullscreen:I

    .line 49
    .local v0, "resourceId":I
    :goto_0
    invoke-static {p0, v0}, Lorg/devio/rn/splashscreen/SplashScreen;->show(Landroid/app/Activity;I)V

    .line 50
    return-void

    .line 47
    .end local v0    # "resourceId":I
    :cond_0
    sget v0, Lorg/devio/rn/splashscreen/R$style;->SplashScreen_SplashTheme:I

    goto :goto_0
.end method
