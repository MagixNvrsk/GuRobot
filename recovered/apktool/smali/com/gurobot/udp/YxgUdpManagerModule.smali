.class public Lcom/gurobot/udp/YxgUdpManagerModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "YxgUdpManagerModule.java"


# static fields
.field private static final PLUGIN_NAME:Ljava/lang/String; = "YxgUdpManager"


# instance fields
.field private isCancel:Z

.field private server:Ljava/net/DatagramSocket;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactApplicationContext;

    .prologue
    .line 110
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 23
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    .line 24
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->isCancel:Z

    .line 112
    return-void
.end method

.method static synthetic access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;
    .locals 1
    .param p0, "x0"    # Lcom/gurobot/udp/YxgUdpManagerModule;

    .prologue
    .line 19
    iget-object v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    return-object v0
.end method

.method static synthetic access$002(Lcom/gurobot/udp/YxgUdpManagerModule;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;
    .locals 0
    .param p0, "x0"    # Lcom/gurobot/udp/YxgUdpManagerModule;
    .param p1, "x1"    # Ljava/net/DatagramSocket;

    .prologue
    .line 19
    iput-object p1, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    return-object p1
.end method

.method static synthetic access$100(Lcom/gurobot/udp/YxgUdpManagerModule;)Z
    .locals 1
    .param p0, "x0"    # Lcom/gurobot/udp/YxgUdpManagerModule;

    .prologue
    .line 19
    iget-boolean v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->isCancel:Z

    return v0
.end method

.method static synthetic access$102(Lcom/gurobot/udp/YxgUdpManagerModule;Z)Z
    .locals 0
    .param p0, "x0"    # Lcom/gurobot/udp/YxgUdpManagerModule;
    .param p1, "x1"    # Z

    .prologue
    .line 19
    iput-boolean p1, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->isCancel:Z

    return p1
.end method

.method private startUdp(ILcom/facebook/react/bridge/Callback;)V
    .locals 2
    .param p1, "port"    # I
    .param p2, "cb"    # Lcom/facebook/react/bridge/Callback;

    .prologue
    .line 41
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/gurobot/udp/YxgUdpManagerModule$1;

    invoke-direct {v1, p0, p1, p2}, Lcom/gurobot/udp/YxgUdpManagerModule$1;-><init>(Lcom/gurobot/udp/YxgUdpManagerModule;ILcom/facebook/react/bridge/Callback;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 88
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 89
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 98
    iget-object v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    if-eqz v0, :cond_1

    .line 99
    iget-object v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isConnected()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 100
    iget-object v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    invoke-virtual {v0}, Ljava/net/DatagramSocket;->disconnect()V

    .line 102
    :cond_0
    iget-object v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->server:Ljava/net/DatagramSocket;

    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 104
    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/gurobot/udp/YxgUdpManagerModule;->isCancel:Z

    .line 105
    return-void
.end method

.method public createUDPServer(ILcom/facebook/react/bridge/Callback;)V
    .locals 0
    .param p1, "port"    # I
    .param p2, "cb"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 37
    invoke-direct {p0, p1, p2}, Lcom/gurobot/udp/YxgUdpManagerModule;->startUdp(ILcom/facebook/react/bridge/Callback;)V

    .line 38
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 32
    const-string v0, "YxgUdpManager"

    return-object v0
.end method

.method public sendEventToJs(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .param p1, "eventName"    # Ljava/lang/String;
    .param p2, "obj"    # Ljava/lang/String;

    .prologue
    .line 92
    invoke-virtual {p0}, Lcom/gurobot/udp/YxgUdpManagerModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactApplicationContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    return-void
.end method
