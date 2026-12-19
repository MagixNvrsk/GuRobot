.class Lcom/alibaba/fastjson/JSONPath$SelfSegement;
.super Ljava/lang/Object;
.source "JSONPath.java"

# interfaces
.implements Lcom/alibaba/fastjson/JSONPath$Segement;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/alibaba/fastjson/JSONPath;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "SelfSegement"
.end annotation


# static fields
.field public static final instance:Lcom/alibaba/fastjson/JSONPath$SelfSegement;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1005
    new-instance v0, Lcom/alibaba/fastjson/JSONPath$SelfSegement;

    invoke-direct {v0}, Lcom/alibaba/fastjson/JSONPath$SelfSegement;-><init>()V

    sput-object v0, Lcom/alibaba/fastjson/JSONPath$SelfSegement;->instance:Lcom/alibaba/fastjson/JSONPath$SelfSegement;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1003
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public eval(Lcom/alibaba/fastjson/JSONPath;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1, "path"    # Lcom/alibaba/fastjson/JSONPath;
    .param p2, "rootObject"    # Ljava/lang/Object;
    .param p3, "currentObject"    # Ljava/lang/Object;

    .prologue
    .line 1008
    return-object p3
.end method
