.class public Lcom/gurobot/MainActivity;
.super Lcom/facebook/react/ReactActivity;
.source "MainActivity.java"


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private mIntentFilter:Landroid/content/IntentFilter;

.field private mLocalBroadcastManager:Landroid/support/v4/content/LocalBroadcastManager;

.field private mLocalReceiver:Lcom/gurobot/service/LocalReceiver;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 23
    const-class v0, Lcom/gurobot/MainActivity;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/gurobot/MainActivity;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 21
    invoke-direct {p0}, Lcom/facebook/react/ReactActivity;-><init>()V

    return-void
.end method

.method static synthetic access$000()Ljava/lang/String;
    .locals 1

    .prologue
    .line 21
    sget-object v0, Lcom/gurobot/MainActivity;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method private registerReceiver()V
    .locals 3

    .prologue
    .line 48
    new-instance v0, Landroid/content/IntentFilter;

    sget-object v1, Lcom/gurobot/service/LocalReceiver;->ACTION:Ljava/lang/String;

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/gurobot/MainActivity;->mIntentFilter:Landroid/content/IntentFilter;

    .line 49
    new-instance v0, Lcom/gurobot/service/LocalReceiver;

    new-instance v1, Lcom/gurobot/MainActivity$1;

    invoke-direct {v1, p0}, Lcom/gurobot/MainActivity$1;-><init>(Lcom/gurobot/MainActivity;)V

    invoke-direct {v0, v1}, Lcom/gurobot/service/LocalReceiver;-><init>(Lcom/gurobot/service/LocalReceiver$Callback;)V

    iput-object v0, p0, Lcom/gurobot/MainActivity;->mLocalReceiver:Lcom/gurobot/service/LocalReceiver;

    .line 61
    iget-object v0, p0, Lcom/gurobot/MainActivity;->mLocalBroadcastManager:Landroid/support/v4/content/LocalBroadcastManager;

    iget-object v1, p0, Lcom/gurobot/MainActivity;->mLocalReceiver:Lcom/gurobot/service/LocalReceiver;

    iget-object v2, p0, Lcom/gurobot/MainActivity;->mIntentFilter:Landroid/content/IntentFilter;

    invoke-virtual {v0, v1, v2}, Landroid/support/v4/content/LocalBroadcastManager;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 62
    return-void
.end method


# virtual methods
.method protected getMainComponentName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 71
    const-string v0, "gurobot"

    return-object v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 6
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 29
    invoke-static {p0}, Lorg/devio/rn/splashscreen/SplashScreen;->show(Landroid/app/Activity;)V

    .line 30
    invoke-super {p0, p1}, Lcom/facebook/react/ReactActivity;->onCreate(Landroid/os/Bundle;)V

    .line 32
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x15

    if-lt v3, v4, :cond_0

    .line 33
    invoke-virtual {p0}, Lcom/gurobot/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    .line 34
    .local v0, "decorView":Landroid/view/View;
    const/16 v1, 0x700

    .line 35
    .local v1, "option":I
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 36
    invoke-virtual {p0}, Lcom/gurobot/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v3

    const/high16 v4, -0x1000000

    invoke-virtual {v3, v4}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 37
    invoke-virtual {p0}, Lcom/gurobot/MainActivity;->getWindow()Landroid/view/Window;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 39
    .end local v0    # "decorView":Landroid/view/View;
    .end local v1    # "option":I
    :cond_0
    invoke-static {}, Lcom/google/firebase/iid/FirebaseInstanceId;->getInstance()Lcom/google/firebase/iid/FirebaseInstanceId;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/firebase/iid/FirebaseInstanceId;->getToken()Ljava/lang/String;

    move-result-object v2

    .line 40
    .local v2, "token":Ljava/lang/String;
    const-string v3, "CYAN"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "token:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    invoke-static {p0}, Landroid/support/v4/content/LocalBroadcastManager;->getInstance(Landroid/content/Context;)Landroid/support/v4/content/LocalBroadcastManager;

    move-result-object v3

    iput-object v3, p0, Lcom/gurobot/MainActivity;->mLocalBroadcastManager:Landroid/support/v4/content/LocalBroadcastManager;

    .line 42
    invoke-direct {p0}, Lcom/gurobot/MainActivity;->registerReceiver()V

    .line 43
    return-void
.end method

.method protected onDestroy()V
    .locals 2

    .prologue
    .line 94
    invoke-super {p0}, Lcom/facebook/react/ReactActivity;->onDestroy()V

    .line 95
    iget-object v0, p0, Lcom/gurobot/MainActivity;->mLocalBroadcastManager:Landroid/support/v4/content/LocalBroadcastManager;

    iget-object v1, p0, Lcom/gurobot/MainActivity;->mLocalReceiver:Lcom/gurobot/service/LocalReceiver;

    invoke-virtual {v0, v1}, Landroid/support/v4/content/LocalBroadcastManager;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 96
    return-void
.end method

.method protected onPause()V
    .locals 1

    .prologue
    .line 82
    invoke-super {p0}, Lcom/facebook/react/ReactActivity;->onPause()V

    .line 83
    const/4 v0, 0x0

    invoke-static {v0}, Lcom/gurobot/MainApplication;->setIsAppRunningFront(Z)V

    .line 84
    return-void
.end method

.method protected onResume()V
    .locals 1

    .prologue
    .line 76
    invoke-super {p0}, Lcom/facebook/react/ReactActivity;->onResume()V

    .line 77
    const/4 v0, 0x1

    invoke-static {v0}, Lcom/gurobot/MainApplication;->setIsAppRunningFront(Z)V

    .line 78
    return-void
.end method

.method protected onStop()V
    .locals 0

    .prologue
    .line 88
    invoke-static {p0}, Lorg/devio/rn/splashscreen/SplashScreen;->hide(Landroid/app/Activity;)V

    .line 89
    invoke-super {p0}, Lcom/facebook/react/ReactActivity;->onStop()V

    .line 90
    return-void
.end method
