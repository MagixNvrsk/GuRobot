.class Lcom/gurobot/MainApplication$1;
.super Lcom/facebook/react/ReactNativeHost;
.source "MainApplication.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/gurobot/MainApplication;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gurobot/MainApplication;


# direct methods
.method constructor <init>(Lcom/gurobot/MainApplication;Landroid/app/Application;)V
    .locals 0
    .param p1, "this$0"    # Lcom/gurobot/MainApplication;
    .param p2, "x0"    # Landroid/app/Application;

    .prologue
    .line 36
    iput-object p1, p0, Lcom/gurobot/MainApplication$1;->this$0:Lcom/gurobot/MainApplication;

    invoke-direct {p0, p2}, Lcom/facebook/react/ReactNativeHost;-><init>(Landroid/app/Application;)V

    return-void
.end method


# virtual methods
.method protected getJSMainModuleName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 67
    const-string v0, "index"

    return-object v0
.end method

.method protected getPackages()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List",
            "<",
            "Lcom/facebook/react/ReactPackage;",
            ">;"
        }
    .end annotation

    .prologue
    .line 44
    const/16 v0, 0x11

    new-array v0, v0, [Lcom/facebook/react/ReactPackage;

    const/4 v1, 0x0

    new-instance v2, Lcom/facebook/react/shell/MainReactPackage;

    invoke-direct {v2}, Lcom/facebook/react/shell/MainReactPackage;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x1

    new-instance v2, Lcom/AlexanderZaytsev/RNI18n/RNI18nPackage;

    invoke-direct {v2}, Lcom/AlexanderZaytsev/RNI18n/RNI18nPackage;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x2

    new-instance v2, Lcom/learnium/RNDeviceInfo/RNDeviceInfo;

    invoke-direct {v2}, Lcom/learnium/RNDeviceInfo/RNDeviceInfo;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x3

    new-instance v2, Lcom/masteratul/exceptionhandler/ReactNativeExceptionHandlerPackage;

    invoke-direct {v2}, Lcom/masteratul/exceptionhandler/ReactNativeExceptionHandlerPackage;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x4

    new-instance v2, Lorg/devio/rn/splashscreen/SplashScreenReactPackage;

    invoke-direct {v2}, Lorg/devio/rn/splashscreen/SplashScreenReactPackage;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x5

    new-instance v2, Lcom/zmxv/RNSound/RNSoundPackage;

    invoke-direct {v2}, Lcom/zmxv/RNSound/RNSoundPackage;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x6

    new-instance v2, Lcom/rnim/rn/audio/ReactNativeAudioPackage;

    invoke-direct {v2}, Lcom/rnim/rn/audio/ReactNativeAudioPackage;-><init>()V

    aput-object v2, v0, v1

    const/4 v1, 0x7

    new-instance v2, Lcom/rnfs/RNFSPackage;

    invoke-direct {v2}, Lcom/rnfs/RNFSPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0x8

    new-instance v2, Lcom/pusherman/networkinfo/RNNetworkInfoPackage;

    invoke-direct {v2}, Lcom/pusherman/networkinfo/RNNetworkInfoPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0x9

    new-instance v2, Lcom/BV/LinearGradient/LinearGradientPackage;

    invoke-direct {v2}, Lcom/BV/LinearGradient/LinearGradientPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0xa

    new-instance v2, Lcom/oblador/vectoricons/VectorIconsPackage;

    invoke-direct {v2}, Lcom/oblador/vectoricons/VectorIconsPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0xb

    new-instance v2, Lcom/cmcewen/blurview/BlurViewPackage;

    invoke-direct {v2}, Lcom/cmcewen/blurview/BlurViewPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0xc

    new-instance v2, Lcom/gurobot/opensettings/YxgOpenSettingsPackage;

    invoke-direct {v2}, Lcom/gurobot/opensettings/YxgOpenSettingsPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0xd

    new-instance v2, Lcom/gurobot/udp/YxgUdpManagerPackage;

    invoke-direct {v2}, Lcom/gurobot/udp/YxgUdpManagerPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0xe

    new-instance v2, Lcom/gurobot/tool/YxgToolsPackage;

    invoke-direct {v2}, Lcom/gurobot/tool/YxgToolsPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0xf

    new-instance v2, Lcom/gurobot/http/NativeHttpPackage;

    invoke-direct {v2}, Lcom/gurobot/http/NativeHttpPackage;-><init>()V

    aput-object v2, v0, v1

    const/16 v1, 0x10

    new-instance v2, Lcom/gurobot/wifi/YxgWifiListPackage;

    invoke-direct {v2}, Lcom/gurobot/wifi/YxgWifiListPackage;-><init>()V

    aput-object v2, v0, v1

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getUseDeveloperSupport()Z
    .locals 1

    .prologue
    .line 39
    const/4 v0, 0x0

    return v0
.end method
