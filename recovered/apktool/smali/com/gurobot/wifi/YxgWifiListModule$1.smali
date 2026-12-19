.class Lcom/gurobot/wifi/YxgWifiListModule$1;
.super Landroid/content/BroadcastReceiver;
.source "YxgWifiListModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/gurobot/wifi/YxgWifiListModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gurobot/wifi/YxgWifiListModule;


# direct methods
.method constructor <init>(Lcom/gurobot/wifi/YxgWifiListModule;)V
    .locals 0
    .param p1, "this$0"    # Lcom/gurobot/wifi/YxgWifiListModule;

    .prologue
    .line 30
    iput-object p1, p0, Lcom/gurobot/wifi/YxgWifiListModule$1;->this$0:Lcom/gurobot/wifi/YxgWifiListModule;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "intent"    # Landroid/content/Intent;

    .prologue
    .line 33
    iget-object v1, p0, Lcom/gurobot/wifi/YxgWifiListModule$1;->this$0:Lcom/gurobot/wifi/YxgWifiListModule;

    invoke-static {v1}, Lcom/gurobot/wifi/YxgWifiListModule;->access$000(Lcom/gurobot/wifi/YxgWifiListModule;)Landroid/net/wifi/WifiManager;

    move-result-object v1

    if-nez v1, :cond_0

    .line 34
    iget-object v2, p0, Lcom/gurobot/wifi/YxgWifiListModule$1;->this$0:Lcom/gurobot/wifi/YxgWifiListModule;

    const-string v1, "wifi"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/wifi/WifiManager;

    invoke-static {v2, v1}, Lcom/gurobot/wifi/YxgWifiListModule;->access$002(Lcom/gurobot/wifi/YxgWifiListModule;Landroid/net/wifi/WifiManager;)Landroid/net/wifi/WifiManager;

    .line 36
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    const-string v2, "android.net.wifi.SCAN_RESULTS"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 37
    iget-object v1, p0, Lcom/gurobot/wifi/YxgWifiListModule$1;->this$0:Lcom/gurobot/wifi/YxgWifiListModule;

    invoke-static {v1}, Lcom/gurobot/wifi/YxgWifiListModule;->access$000(Lcom/gurobot/wifi/YxgWifiListModule;)Landroid/net/wifi/WifiManager;

    move-result-object v1

    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    move-result-object v0

    .line 38
    .local v0, "results":Ljava/util/List;
    if-eqz v0, :cond_1

    .line 39
    iget-object v1, p0, Lcom/gurobot/wifi/YxgWifiListModule$1;->this$0:Lcom/gurobot/wifi/YxgWifiListModule;

    invoke-static {v1, v0}, Lcom/gurobot/wifi/YxgWifiListModule;->access$102(Lcom/gurobot/wifi/YxgWifiListModule;Ljava/util/List;)Ljava/util/List;

    .line 44
    .end local v0    # "results":Ljava/util/List;
    :cond_1
    return-void
.end method
