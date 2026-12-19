.class public Lorg/devio/rn/splashscreen/SplashScreenModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "SplashScreenModule.java"


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactApplicationContext;

    .prologue
    .line 17
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 18
    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 22
    const-string v0, "SplashScreen"

    return-object v0
.end method

.method public hide()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 38
    invoke-virtual {p0}, Lorg/devio/rn/splashscreen/SplashScreenModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-static {v0}, Lorg/devio/rn/splashscreen/SplashScreen;->hide(Landroid/app/Activity;)V

    .line 39
    return-void
.end method

.method public show()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 30
    invoke-virtual {p0}, Lorg/devio/rn/splashscreen/SplashScreenModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-static {v0}, Lorg/devio/rn/splashscreen/SplashScreen;->show(Landroid/app/Activity;)V

    .line 31
    return-void
.end method
