.class public final enum Lcom/gurobot/YxgPushMessageType;
.super Ljava/lang/Enum;
.source "YxgPushMessageType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum",
        "<",
        "Lcom/gurobot/YxgPushMessageType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/gurobot/YxgPushMessageType;

.field public static final enum INVITE:Lcom/gurobot/YxgPushMessageType;

.field public static final enum VOICE:Lcom/gurobot/YxgPushMessageType;


# instance fields
.field public type:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 7
    new-instance v0, Lcom/gurobot/YxgPushMessageType;

    const-string v1, "VOICE"

    invoke-direct {v0, v1, v2, v2}, Lcom/gurobot/YxgPushMessageType;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/gurobot/YxgPushMessageType;->VOICE:Lcom/gurobot/YxgPushMessageType;

    new-instance v0, Lcom/gurobot/YxgPushMessageType;

    const-string v1, "INVITE"

    invoke-direct {v0, v1, v3, v3}, Lcom/gurobot/YxgPushMessageType;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/gurobot/YxgPushMessageType;->INVITE:Lcom/gurobot/YxgPushMessageType;

    .line 6
    const/4 v0, 0x2

    new-array v0, v0, [Lcom/gurobot/YxgPushMessageType;

    sget-object v1, Lcom/gurobot/YxgPushMessageType;->VOICE:Lcom/gurobot/YxgPushMessageType;

    aput-object v1, v0, v2

    sget-object v1, Lcom/gurobot/YxgPushMessageType;->INVITE:Lcom/gurobot/YxgPushMessageType;

    aput-object v1, v0, v3

    sput-object v0, Lcom/gurobot/YxgPushMessageType;->$VALUES:[Lcom/gurobot/YxgPushMessageType;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .param p3, "type"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 10
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 11
    iput p3, p0, Lcom/gurobot/YxgPushMessageType;->type:I

    .line 12
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/gurobot/YxgPushMessageType;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 6
    const-class v0, Lcom/gurobot/YxgPushMessageType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/gurobot/YxgPushMessageType;

    return-object v0
.end method

.method public static values()[Lcom/gurobot/YxgPushMessageType;
    .locals 1

    .prologue
    .line 6
    sget-object v0, Lcom/gurobot/YxgPushMessageType;->$VALUES:[Lcom/gurobot/YxgPushMessageType;

    invoke-virtual {v0}, [Lcom/gurobot/YxgPushMessageType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/gurobot/YxgPushMessageType;

    return-object v0
.end method
