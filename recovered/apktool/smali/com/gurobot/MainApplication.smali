.class public Lcom/gurobot/MainApplication;
.super Landroid/app/Application;
.source "MainApplication.java"

# interfaces
.implements Lcom/facebook/react/ReactApplication;


# static fields
.field private static activityVisibilityCount:I


# instance fields
.field private final mReactNativeHost:Lcom/facebook/react/ReactNativeHost;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 84
    const/4 v0, 0x0

    sput v0, Lcom/gurobot/MainApplication;->activityVisibilityCount:I

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 34
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 36
    new-instance v0, Lcom/gurobot/MainApplication$1;

    invoke-direct {v0, p0, p0}, Lcom/gurobot/MainApplication$1;-><init>(Lcom/gurobot/MainApplication;Landroid/app/Application;)V

    iput-object v0, p0, Lcom/gurobot/MainApplication;->mReactNativeHost:Lcom/facebook/react/ReactNativeHost;

    return-void
.end method

.method public static isAppRunningFront()Z
    .locals 1

    .prologue
    .line 87
    sget v0, Lcom/gurobot/MainApplication;->activityVisibilityCount:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static setIsAppRunningFront(Z)V
    .locals 1
    .param p0, "isAppRunningFront"    # Z

    .prologue
    .line 91
    if-eqz p0, :cond_0

    .line 92
    sget v0, Lcom/gurobot/MainApplication;->activityVisibilityCount:I

    add-int/lit8 v0, v0, 0x1

    sput v0, Lcom/gurobot/MainApplication;->activityVisibilityCount:I

    .line 96
    :goto_0
    return-void

    .line 94
    :cond_0
    sget v0, Lcom/gurobot/MainApplication;->activityVisibilityCount:I

    add-int/lit8 v0, v0, -0x1

    sput v0, Lcom/gurobot/MainApplication;->activityVisibilityCount:I

    goto :goto_0
.end method


# virtual methods
.method public getReactNativeHost()Lcom/facebook/react/ReactNativeHost;
    .locals 1

    .prologue
    .line 73
    iget-object v0, p0, Lcom/gurobot/MainApplication;->mReactNativeHost:Lcom/facebook/react/ReactNativeHost;

    return-object v0
.end method

.method public onCreate()V
    .locals 2

    .prologue
    .line 78
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 79
    invoke-static {p0}, Lcom/gurobot/tool/SpUtils;->init(Landroid/content/Context;)V

    .line 80
    const-string v0, "product"

    const-string v1, "yunxigu_gurobot"

    invoke-static {v0, v1}, Lcom/gurobot/tool/SpUtils;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/facebook/soloader/SoLoader;->init(Landroid/content/Context;Z)V

    .line 82
    return-void
.end method
