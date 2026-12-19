.class public Lcom/gurobot/wifi/YxgWifiListModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "YxgWifiListModule.java"


# static fields
.field private static final PLUGIN_NAME:Ljava/lang/String; = "YxgWifiList"


# instance fields
.field private mBroadcastReceiver:Landroid/content/BroadcastReceiver;

.field private mScanResults:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Landroid/net/wifi/ScanResult;",
            ">;"
        }
    .end annotation
.end field

.field private mWifiManager:Landroid/net/wifi/WifiManager;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactApplicationContext;

    .prologue
    .line 54
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 30
    new-instance v0, Lcom/gurobot/wifi/YxgWifiListModule$1;

    invoke-direct {v0, p0}, Lcom/gurobot/wifi/YxgWifiListModule$1;-><init>(Lcom/gurobot/wifi/YxgWifiListModule;)V

    iput-object v0, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 56
    return-void
.end method

.method static synthetic access$000(Lcom/gurobot/wifi/YxgWifiListModule;)Landroid/net/wifi/WifiManager;
    .locals 1
    .param p0, "x0"    # Lcom/gurobot/wifi/YxgWifiListModule;

    .prologue
    .line 23
    iget-object v0, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mWifiManager:Landroid/net/wifi/WifiManager;

    return-object v0
.end method

.method static synthetic access$002(Lcom/gurobot/wifi/YxgWifiListModule;Landroid/net/wifi/WifiManager;)Landroid/net/wifi/WifiManager;
    .locals 0
    .param p0, "x0"    # Lcom/gurobot/wifi/YxgWifiListModule;
    .param p1, "x1"    # Landroid/net/wifi/WifiManager;

    .prologue
    .line 23
    iput-object p1, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mWifiManager:Landroid/net/wifi/WifiManager;

    return-object p1
.end method

.method static synthetic access$102(Lcom/gurobot/wifi/YxgWifiListModule;Ljava/util/List;)Ljava/util/List;
    .locals 0
    .param p0, "x0"    # Lcom/gurobot/wifi/YxgWifiListModule;
    .param p1, "x1"    # Ljava/util/List;

    .prologue
    .line 23
    iput-object p1, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    return-object p1
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 49
    const-string v0, "YxgWifiList"

    return-object v0
.end method

.method public getWifiList(Lcom/facebook/react/bridge/Callback;)V
    .locals 8
    .param p1, "cb"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v7, 0x1

    const/4 v6, 0x0

    .line 79
    invoke-virtual {p0}, Lcom/gurobot/wifi/YxgWifiListModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    .line 80
    .local v0, "currentActivity":Landroid/app/Activity;
    iget-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mWifiManager:Landroid/net/wifi/WifiManager;

    if-nez v3, :cond_0

    .line 81
    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const-string v4, "wifi"

    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/net/wifi/WifiManager;

    iput-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mWifiManager:Landroid/net/wifi/WifiManager;

    .line 83
    :cond_0
    iget-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mWifiManager:Landroid/net/wifi/WifiManager;

    invoke-virtual {v3}, Landroid/net/wifi/WifiManager;->startScan()Z

    .line 85
    const-wide/16 v4, 0x7d0

    :try_start_0
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    const-string v2, ""

    .line 91
    .local v2, "wifiJson":Ljava/lang/String;
    iget-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    if-eqz v3, :cond_1

    .line 92
    iget-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    invoke-static {v3}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 94
    :cond_1
    new-array v3, v7, [Ljava/lang/Object;

    aput-object v2, v3, v6

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 96
    :goto_0
    return-void

    .line 86
    .end local v2    # "wifiJson":Ljava/lang/String;
    :catch_0
    move-exception v1

    .line 87
    .local v1, "e":Ljava/lang/InterruptedException;
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/InterruptedException;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 90
    const-string v2, ""

    .line 91
    .restart local v2    # "wifiJson":Ljava/lang/String;
    iget-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    if-eqz v3, :cond_2

    .line 92
    iget-object v3, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    invoke-static {v3}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 94
    :cond_2
    new-array v3, v7, [Ljava/lang/Object;

    aput-object v2, v3, v6

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_0

    .line 90
    .end local v1    # "e":Ljava/lang/InterruptedException;
    .end local v2    # "wifiJson":Ljava/lang/String;
    :catchall_0
    move-exception v3

    const-string v2, ""

    .line 91
    .restart local v2    # "wifiJson":Ljava/lang/String;
    iget-object v4, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    if-eqz v4, :cond_3

    .line 92
    iget-object v4, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    invoke-static {v4}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 94
    :cond_3
    new-array v4, v7, [Ljava/lang/Object;

    aput-object v2, v4, v6

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 95
    throw v3
.end method

.method public registerReceiver(Lcom/facebook/react/bridge/Callback;)V
    .locals 5
    .param p1, "cb"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v4, 0x1

    .line 60
    invoke-virtual {p0}, Lcom/gurobot/wifi/YxgWifiListModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    .line 61
    .local v0, "currentActivity":Landroid/app/Activity;
    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "android.net.wifi.SCAN_RESULTS"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 62
    .local v1, "filter":Landroid/content/IntentFilter;
    iget-object v2, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    invoke-virtual {v0, v2, v1}, Landroid/app/Activity;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 63
    new-array v2, v4, [Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    aput-object v4, v2, v3

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 64
    return-void
.end method

.method public unregisterReceiver(Lcom/facebook/react/bridge/Callback;)V
    .locals 4
    .param p1, "cb"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v3, 0x1

    .line 67
    invoke-virtual {p0}, Lcom/gurobot/wifi/YxgWifiListModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    .line 68
    .local v0, "currentActivity":Landroid/app/Activity;
    iget-object v1, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    invoke-virtual {v0, v1}, Landroid/app/Activity;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 69
    iget-object v1, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    if-eqz v1, :cond_0

    .line 70
    iget-object v1, p0, Lcom/gurobot/wifi/YxgWifiListModule;->mScanResults:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 73
    :cond_0
    new-array v1, v3, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    aput-object v3, v1, v2

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 74
    return-void
.end method
