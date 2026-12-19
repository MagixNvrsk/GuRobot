.class final Lorg/devio/rn/splashscreen/SplashScreen$2;
.super Ljava/lang/Object;
.source "SplashScreen.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/devio/rn/splashscreen/SplashScreen;->hide(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$_activity:Landroid/app/Activity;


# direct methods
.method constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .prologue
    .line 74
    iput-object p1, p0, Lorg/devio/rn/splashscreen/SplashScreen$2;->val$_activity:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 77
    invoke-static {}, Lorg/devio/rn/splashscreen/SplashScreen;->access$000()Landroid/app/Dialog;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-static {}, Lorg/devio/rn/splashscreen/SplashScreen;->access$000()Landroid/app/Dialog;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Dialog;->isShowing()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 78
    const/4 v0, 0x0

    .line 80
    .local v0, "isDestroyed":Z
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x11

    if-lt v1, v2, :cond_0

    .line 81
    iget-object v1, p0, Lorg/devio/rn/splashscreen/SplashScreen$2;->val$_activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    .line 84
    :cond_0
    iget-object v1, p0, Lorg/devio/rn/splashscreen/SplashScreen$2;->val$_activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-nez v1, :cond_1

    if-nez v0, :cond_1

    .line 85
    invoke-static {}, Lorg/devio/rn/splashscreen/SplashScreen;->access$000()Landroid/app/Dialog;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V

    .line 87
    :cond_1
    const/4 v1, 0x0

    invoke-static {v1}, Lorg/devio/rn/splashscreen/SplashScreen;->access$002(Landroid/app/Dialog;)Landroid/app/Dialog;

    .line 89
    .end local v0    # "isDestroyed":Z
    :cond_2
    return-void
.end method
