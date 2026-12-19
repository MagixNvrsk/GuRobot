.class public Lcom/gurobot/service/LocalReceiver;
.super Landroid/content/BroadcastReceiver;
.source "LocalReceiver.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gurobot/service/LocalReceiver$Callback;
    }
.end annotation


# static fields
.field public static final ACTION:Ljava/lang/String;


# instance fields
.field private mCallback:Lcom/gurobot/service/LocalReceiver$Callback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 12
    const-class v0, Lcom/gurobot/service/LocalReceiver;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/gurobot/service/LocalReceiver;->ACTION:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/gurobot/service/LocalReceiver$Callback;)V
    .locals 0
    .param p1, "callback"    # Lcom/gurobot/service/LocalReceiver$Callback;

    .prologue
    .line 19
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 20
    iput-object p1, p0, Lcom/gurobot/service/LocalReceiver;->mCallback:Lcom/gurobot/service/LocalReceiver$Callback;

    .line 21
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "intent"    # Landroid/content/Intent;

    .prologue
    .line 25
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lcom/gurobot/service/LocalReceiver;->ACTION:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 26
    const-string v3, "uuid"

    invoke-virtual {p2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 27
    .local v2, "uuid":Ljava/lang/String;
    const-string v3, "from_nick_name"

    invoke-virtual {p2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 28
    .local v0, "fromNickName":Ljava/lang/String;
    const-string v3, "from_user_id"

    const/4 v4, 0x0

    invoke-virtual {p2, v3, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1

    .line 29
    .local v1, "fromUserId":I
    iget-object v3, p0, Lcom/gurobot/service/LocalReceiver;->mCallback:Lcom/gurobot/service/LocalReceiver$Callback;

    invoke-interface {v3, v2, v0, v1}, Lcom/gurobot/service/LocalReceiver$Callback;->onMessage(Ljava/lang/String;Ljava/lang/String;I)V

    .line 31
    .end local v0    # "fromNickName":Ljava/lang/String;
    .end local v1    # "fromUserId":I
    .end local v2    # "uuid":Ljava/lang/String;
    :cond_0
    return-void
.end method
