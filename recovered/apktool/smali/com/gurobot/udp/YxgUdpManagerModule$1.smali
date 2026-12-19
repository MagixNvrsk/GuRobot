.class Lcom/gurobot/udp/YxgUdpManagerModule$1;
.super Ljava/lang/Object;
.source "YxgUdpManagerModule.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gurobot/udp/YxgUdpManagerModule;->startUdp(ILcom/facebook/react/bridge/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

.field final synthetic val$cb:Lcom/facebook/react/bridge/Callback;

.field final synthetic val$port:I


# direct methods
.method constructor <init>(Lcom/gurobot/udp/YxgUdpManagerModule;ILcom/facebook/react/bridge/Callback;)V
    .locals 0
    .param p1, "this$0"    # Lcom/gurobot/udp/YxgUdpManagerModule;

    .prologue
    .line 41
    iput-object p1, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    iput p2, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    iput-object p3, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$cb:Lcom/facebook/react/bridge/Callback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .prologue
    .line 45
    :try_start_0
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 46
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->disconnect()V

    .line 47
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->close()V

    .line 48
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    const/4 v5, 0x0

    invoke-static {v4, v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$002(Lcom/gurobot/udp/YxgUdpManagerModule;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;

    .line 50
    :cond_0
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    new-instance v5, Ljava/net/DatagramSocket;

    iget v6, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-direct {v5, v6}, Ljava/net/DatagramSocket;-><init>(I)V

    invoke-static {v4, v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$002(Lcom/gurobot/udp/YxgUdpManagerModule;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;

    .line 51
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 53
    const/16 v4, 0x400

    new-array v0, v4, [B

    .line 54
    .local v0, "buf":[B
    new-instance v2, Ljava/net/DatagramPacket;

    array-length v4, v0

    invoke-direct {v2, v0, v4}, Ljava/net/DatagramPacket;-><init>([BI)V

    .line 55
    .local v2, "packet":Ljava/net/DatagramPacket;
    const-string v4, "cyan"

    const-string v5, "start receive udp data..."

    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$cb:Lcom/facebook/react/bridge/Callback;

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v5, v6

    invoke-interface {v4, v5}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 57
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    const/4 v5, 0x0

    invoke-static {v4, v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$102(Lcom/gurobot/udp/YxgUdpManagerModule;Z)Z

    .line 58
    :goto_0
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$100(Lcom/gurobot/udp/YxgUdpManagerModule;)Z

    move-result v4

    if-nez v4, :cond_2

    .line 59
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 60
    new-instance v3, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/net/DatagramPacket;->getData()[B

    move-result-object v4

    const/4 v5, 0x0

    invoke-virtual {v2}, Ljava/net/DatagramPacket;->getLength()I

    move-result v6

    invoke-direct {v3, v4, v5, v6}, Ljava/lang/String;-><init>([BII)V

    .line 68
    .local v3, "receiveMessage":Ljava/lang/String;
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    const-string v5, "YxgReceiveUdpData"

    invoke-virtual {v4, v5, v3}, Lcom/gurobot/udp/YxgUdpManagerModule;->sendEventToJs(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    goto :goto_0

    .line 71
    .end local v0    # "buf":[B
    .end local v2    # "packet":Ljava/net/DatagramPacket;
    .end local v3    # "receiveMessage":Ljava/lang/String;
    :catch_0
    move-exception v1

    .line 72
    .local v1, "e":Ljava/lang/Exception;
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 74
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 76
    :try_start_2
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V
    :try_end_2
    .catch Ljava/net/SocketException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v4, "cyan"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "udp closed\uff1a"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget v6, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    .end local v1    # "e":Ljava/lang/Exception;
    :cond_1
    :goto_1
    return-void

    .line 74
    .restart local v0    # "buf":[B
    .restart local v2    # "packet":Ljava/net/DatagramPacket;
    :cond_2
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 76
    :try_start_3
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V
    :try_end_3
    .catch Ljava/net/SocketException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 80
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v4, "cyan"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "udp closed\uff1a"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget v6, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 77
    :catch_1
    move-exception v1

    .line 78
    .local v1, "e":Ljava/net/SocketException;
    :try_start_4
    invoke-virtual {v1}, Ljava/net/SocketException;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 80
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v4, "cyan"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "udp closed\uff1a"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget v6, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 80
    .end local v1    # "e":Ljava/net/SocketException;
    :catchall_0
    move-exception v4

    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v5, "cyan"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "udp closed\uff1a"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget v7, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    throw v4

    .line 77
    .end local v0    # "buf":[B
    .end local v2    # "packet":Ljava/net/DatagramPacket;
    .local v1, "e":Ljava/lang/Exception;
    :catch_2
    move-exception v1

    .line 78
    .local v1, "e":Ljava/net/SocketException;
    :try_start_5
    invoke-virtual {v1}, Ljava/net/SocketException;->printStackTrace()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 80
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v4, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v4}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v4

    invoke-virtual {v4}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v4, "cyan"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "udp closed\uff1a"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget v6, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    .line 80
    .end local v1    # "e":Ljava/net/SocketException;
    :catchall_1
    move-exception v4

    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v5, "cyan"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "udp closed\uff1a"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget v7, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    throw v4

    .line 74
    :catchall_2
    move-exception v4

    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    if-eqz v5, :cond_3

    .line 76
    :try_start_6
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V
    :try_end_6
    .catch Ljava/net/SocketException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 80
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v5, "cyan"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "udp closed\uff1a"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget v7, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 86
    :cond_3
    :goto_2
    throw v4

    .line 77
    :catch_3
    move-exception v1

    .line 78
    .restart local v1    # "e":Ljava/net/SocketException;
    :try_start_7
    invoke-virtual {v1}, Ljava/net/SocketException;->printStackTrace()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 80
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v5, "cyan"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "udp closed\uff1a"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget v7, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    .line 80
    .end local v1    # "e":Ljava/net/SocketException;
    :catchall_3
    move-exception v4

    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->disconnect()V

    .line 81
    iget-object v5, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->this$0:Lcom/gurobot/udp/YxgUdpManagerModule;

    invoke-static {v5}, Lcom/gurobot/udp/YxgUdpManagerModule;->access$000(Lcom/gurobot/udp/YxgUdpManagerModule;)Ljava/net/DatagramSocket;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/DatagramSocket;->close()V

    .line 82
    const-string v5, "cyan"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "udp closed\uff1a"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget v7, p0, Lcom/gurobot/udp/YxgUdpManagerModule$1;->val$port:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    throw v4
.end method
