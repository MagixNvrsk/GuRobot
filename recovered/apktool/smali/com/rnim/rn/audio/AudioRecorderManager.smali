.class Lcom/rnim/rn/audio/AudioRecorderManager;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "AudioRecorderManager.java"


# static fields
.field private static final CachesDirectoryPath:Ljava/lang/String; = "CachesDirectoryPath"

.field private static final DocumentDirectoryPath:Ljava/lang/String; = "DocumentDirectoryPath"

.field private static final DownloadsDirectoryPath:Ljava/lang/String; = "DownloadsDirectoryPath"

.field private static final LibraryDirectoryPath:Ljava/lang/String; = "LibraryDirectoryPath"

.field private static final MainBundlePath:Ljava/lang/String; = "MainBundlePath"

.field private static final MusicDirectoryPath:Ljava/lang/String; = "MusicDirectoryPath"

.field private static final PicturesDirectoryPath:Ljava/lang/String; = "PicturesDirectoryPath"

.field private static final TAG:Ljava/lang/String; = "ReactNativeAudio"


# instance fields
.field private context:Landroid/content/Context;

.field private currentOutputFile:Ljava/lang/String;

.field private includeBase64:Z

.field private isPauseResumeCapable:Z

.field private isPaused:Z

.field private isRecording:Z

.field private pauseMethod:Ljava/lang/reflect/Method;

.field private recorder:Landroid/media/MediaRecorder;

.field private resumeMethod:Ljava/lang/reflect/Method;

.field private stopWatch:Lcom/rnim/rn/audio/StopWatch;

.field private timer:Ljava/util/Timer;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 4
    .param p1, "reactContext"    # Lcom/facebook/react/bridge/ReactApplicationContext;

    .prologue
    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 70
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 58
    iput-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isRecording:Z

    .line 59
    iput-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    .line 60
    iput-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->includeBase64:Z

    .line 64
    iput-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPauseResumeCapable:Z

    .line 65
    iput-object v2, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->pauseMethod:Ljava/lang/reflect/Method;

    .line 66
    iput-object v2, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->resumeMethod:Ljava/lang/reflect/Method;

    .line 71
    iput-object p1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->context:Landroid/content/Context;

    .line 72
    new-instance v2, Lcom/rnim/rn/audio/StopWatch;

    invoke-direct {v2}, Lcom/rnim/rn/audio/StopWatch;-><init>()V

    iput-object v2, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    .line 74
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x17

    if-le v2, v3, :cond_0

    const/4 v1, 0x1

    :cond_0
    iput-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPauseResumeCapable:Z

    .line 75
    iget-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPauseResumeCapable:Z

    if-eqz v1, :cond_1

    .line 77
    :try_start_0
    const-class v1, Landroid/media/MediaRecorder;

    const-string v2, "pause"

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->pauseMethod:Ljava/lang/reflect/Method;

    .line 78
    const-class v1, Landroid/media/MediaRecorder;

    const-string v2, "resume"

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->resumeMethod:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    :cond_1
    :goto_0
    return-void

    .line 79
    :catch_0
    move-exception v0

    .line 80
    .local v0, "e":Ljava/lang/NoSuchMethodException;
    const-string v1, "ERROR"

    const-string v2, "Failed to get a reference to pause and/or resume method"

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method static synthetic access$000(Lcom/rnim/rn/audio/AudioRecorderManager;)Z
    .locals 1
    .param p0, "x0"    # Lcom/rnim/rn/audio/AudioRecorderManager;

    .prologue
    .line 43
    iget-boolean v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    return v0
.end method

.method static synthetic access$100(Lcom/rnim/rn/audio/AudioRecorderManager;)Lcom/rnim/rn/audio/StopWatch;
    .locals 1
    .param p0, "x0"    # Lcom/rnim/rn/audio/AudioRecorderManager;

    .prologue
    .line 43
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    return-object v0
.end method

.method static synthetic access$200(Lcom/rnim/rn/audio/AudioRecorderManager;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .param p0, "x0"    # Lcom/rnim/rn/audio/AudioRecorderManager;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Ljava/lang/Object;

    .prologue
    .line 43
    invoke-direct {p0, p1, p2}, Lcom/rnim/rn/audio/AudioRecorderManager;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private getAudioEncoderFromString(Ljava/lang/String;)I
    .locals 7
    .param p1, "audioEncoder"    # Ljava/lang/String;

    .prologue
    const/4 v3, 0x4

    const/4 v0, 0x3

    const/4 v2, 0x2

    const/4 v1, 0x1

    const/4 v4, 0x0

    .line 149
    const/4 v5, -0x1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_0

    :cond_0
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 163
    const-string v0, "INVALID_AUDIO_ENCODER"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "USING MediaRecorder.AudioEncoder.DEFAULT instead of "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    move v0, v4

    .line 164
    :goto_1
    :pswitch_0
    return v0

    .line 149
    :sswitch_0
    const-string v6, "aac"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v4

    goto :goto_0

    :sswitch_1
    const-string v6, "aac_eld"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v1

    goto :goto_0

    :sswitch_2
    const-string v6, "amr_nb"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v2

    goto :goto_0

    :sswitch_3
    const-string v6, "amr_wb"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v0

    goto :goto_0

    :sswitch_4
    const-string v6, "he_aac"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v3

    goto :goto_0

    :sswitch_5
    const-string v6, "vorbis"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v5, 0x5

    goto :goto_0

    .line 153
    :pswitch_1
    const/4 v0, 0x5

    goto :goto_1

    :pswitch_2
    move v0, v1

    .line 155
    goto :goto_1

    :pswitch_3
    move v0, v2

    .line 157
    goto :goto_1

    :pswitch_4
    move v0, v3

    .line 159
    goto :goto_1

    .line 161
    :pswitch_5
    const/4 v0, 0x6

    goto :goto_1

    .line 149
    :sswitch_data_0
    .sparse-switch
        -0x5444a533 -> :sswitch_2
        -0x5444a41c -> :sswitch_3
        -0x499da95f -> :sswitch_1
        -0x48cc11ff -> :sswitch_4
        -0x3052a66d -> :sswitch_5
        0x17843 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
    .end packed-switch
.end method

.method private getOutputFormatFromString(Ljava/lang/String;)I
    .locals 7
    .param p1, "outputFormat"    # Ljava/lang/String;

    .prologue
    const/4 v2, 0x4

    const/4 v1, 0x3

    const/4 v0, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    .line 169
    const/4 v5, -0x1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_0

    :cond_0
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 183
    const-string v0, "INVALID_OUPUT_FORMAT"

    const-string v1, "USING MediaRecorder.OutputFormat.DEFAULT : 0"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    move v0, v4

    .line 184
    :goto_1
    :pswitch_0
    return v0

    .line 169
    :sswitch_0
    const-string v6, "mpeg_4"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v4

    goto :goto_0

    :sswitch_1
    const-string v6, "aac_adts"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v3

    goto :goto_0

    :sswitch_2
    const-string v6, "amr_nb"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v0

    goto :goto_0

    :sswitch_3
    const-string v6, "amr_wb"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v1

    goto :goto_0

    :sswitch_4
    const-string v6, "three_gpp"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    move v5, v2

    goto :goto_0

    :sswitch_5
    const-string v6, "webm"

    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v5, 0x5

    goto :goto_0

    .line 173
    :pswitch_1
    const/4 v0, 0x6

    goto :goto_1

    :pswitch_2
    move v0, v1

    .line 175
    goto :goto_1

    :pswitch_3
    move v0, v2

    .line 177
    goto :goto_1

    :pswitch_4
    move v0, v3

    .line 179
    goto :goto_1

    .line 181
    :pswitch_5
    const/16 v0, 0x9

    goto :goto_1

    .line 169
    :sswitch_data_0
    .sparse-switch
        -0x5ce7997a -> :sswitch_4
        -0x5444a533 -> :sswitch_2
        -0x5444a41c -> :sswitch_3
        -0x3fa60406 -> :sswitch_0
        0x379f99 -> :sswitch_5
        0x15e6905e -> :sswitch_1
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
    .end packed-switch
.end method

.method private logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1, "promise"    # Lcom/facebook/react/bridge/Promise;
    .param p2, "errorCode"    # Ljava/lang/String;
    .param p3, "errorMessage"    # Ljava/lang/String;

    .prologue
    .line 339
    const-string v0, "ReactNativeAudio"

    invoke-static {v0, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 340
    invoke-interface {p1, p2, p3}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    .line 341
    return-void
.end method

.method private sendEvent(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2
    .param p1, "eventName"    # Ljava/lang/String;
    .param p2, "params"    # Ljava/lang/Object;

    .prologue
    .line 333
    invoke-virtual {p0}, Lcom/rnim/rn/audio/AudioRecorderManager;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 334
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactApplicationContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 335
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    .line 336
    return-void
.end method

.method private startTimer()V
    .locals 6

    .prologue
    .line 311
    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    iput-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->timer:Ljava/util/Timer;

    .line 312
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->timer:Ljava/util/Timer;

    new-instance v1, Lcom/rnim/rn/audio/AudioRecorderManager$1;

    invoke-direct {v1, p0}, Lcom/rnim/rn/audio/AudioRecorderManager$1;-><init>(Lcom/rnim/rn/audio/AudioRecorderManager;)V

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x3e8

    invoke-virtual/range {v0 .. v5}, Ljava/util/Timer;->scheduleAtFixedRate(Ljava/util/TimerTask;JJ)V

    .line 322
    return-void
.end method

.method private stopTimer()V
    .locals 1

    .prologue
    .line 325
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->timer:Ljava/util/Timer;

    if-eqz v0, :cond_0

    .line 326
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->timer:Ljava/util/Timer;

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 327
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->timer:Ljava/util/Timer;

    invoke-virtual {v0}, Ljava/util/Timer;->purge()I

    .line 328
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->timer:Ljava/util/Timer;

    .line 330
    :cond_0
    return-void
.end method


# virtual methods
.method public checkAuthorizationStatus(Lcom/facebook/react/bridge/Promise;)V
    .locals 4
    .param p1, "promise"    # Lcom/facebook/react/bridge/Promise;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 105
    invoke-virtual {p0}, Lcom/rnim/rn/audio/AudioRecorderManager;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v2

    const-string v3, "android.permission.RECORD_AUDIO"

    invoke-static {v2, v3}, Landroid/support/v4/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    .line 107
    .local v0, "permissionCheck":I
    if-nez v0, :cond_0

    const/4 v1, 0x1

    .line 108
    .local v1, "permissionGranted":Z
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 109
    return-void

    .line 107
    .end local v1    # "permissionGranted":Z
    :cond_0
    const/4 v1, 0x0

    goto :goto_0
.end method

.method public getConstants()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map",
            "<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 87
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 88
    .local v0, "constants":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;"
    const-string v1, "DocumentDirectoryPath"

    invoke-virtual {p0}, Lcom/rnim/rn/audio/AudioRecorderManager;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactApplicationContext;->getFilesDir()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    const-string v1, "PicturesDirectoryPath"

    sget-object v2, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    invoke-static {v2}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    const-string v1, "MainBundlePath"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    const-string v1, "CachesDirectoryPath"

    invoke-virtual {p0}, Lcom/rnim/rn/audio/AudioRecorderManager;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactApplicationContext;->getCacheDir()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    const-string v1, "LibraryDirectoryPath"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    const-string v1, "MusicDirectoryPath"

    sget-object v2, Landroid/os/Environment;->DIRECTORY_MUSIC:Ljava/lang/String;

    invoke-static {v2}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    const-string v1, "DownloadsDirectoryPath"

    sget-object v2, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    invoke-static {v2}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 100
    const-string v0, "AudioRecorderManager"

    return-object v0
.end method

.method public pauseRecording(Lcom/facebook/react/bridge/Promise;)V
    .locals 4
    .param p1, "promise"    # Lcom/facebook/react/bridge/Promise;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 268
    iget-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPauseResumeCapable:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->pauseMethod:Ljava/lang/reflect/Method;

    if-nez v1, :cond_1

    .line 269
    :cond_0
    const-string v1, "RUNTIME_EXCEPTION"

    const-string v2, "Method not available on this version of Android."

    invoke-direct {p0, p1, v1, v2}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    :goto_0
    return-void

    .line 273
    :cond_1
    iget-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    if-nez v1, :cond_2

    .line 275
    :try_start_0
    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->pauseMethod:Ljava/lang/reflect/Method;

    iget-object v2, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    invoke-virtual {v1}, Lcom/rnim/rn/audio/StopWatch;->stop()F
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1

    .line 284
    :cond_2
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    .line 285
    const/4 v1, 0x0

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_0

    .line 277
    :catch_0
    move-exception v0

    .line 278
    .local v0, "e":Ljava/lang/Exception;
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 279
    const-string v1, "RUNTIME_EXCEPTION"

    const-string v2, "Method not available on this version of Android."

    invoke-direct {p0, p1, v1, v2}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 277
    .end local v0    # "e":Ljava/lang/Exception;
    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_1
.end method

.method public prepareRecordingAtPath(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 7
    .param p1, "recordingPath"    # Ljava/lang/String;
    .param p2, "recordingSettings"    # Lcom/facebook/react/bridge/ReadableMap;
    .param p3, "promise"    # Lcom/facebook/react/bridge/Promise;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 113
    iget-boolean v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isRecording:Z

    if-eqz v4, :cond_0

    .line 114
    const-string v4, "INVALID_STATE"

    const-string v5, "Please call stopRecording before starting recording"

    invoke-direct {p0, p3, v4, v5}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    :cond_0
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 117
    .local v1, "destFile":Ljava/io/File;
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 118
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v4

    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    .line 120
    :cond_1
    new-instance v4, Landroid/media/MediaRecorder;

    invoke-direct {v4}, Landroid/media/MediaRecorder;-><init>()V

    iput-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    .line 122
    :try_start_0
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    const-string v5, "AudioSource"

    invoke-interface {p2, v5}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/media/MediaRecorder;->setAudioSource(I)V

    .line 123
    const-string v4, "OutputFormat"

    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4}, Lcom/rnim/rn/audio/AudioRecorderManager;->getOutputFormatFromString(Ljava/lang/String;)I

    move-result v3

    .line 124
    .local v3, "outputFormat":I
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v4, v3}, Landroid/media/MediaRecorder;->setOutputFormat(I)V

    .line 125
    const-string v4, "AudioEncoding"

    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4}, Lcom/rnim/rn/audio/AudioRecorderManager;->getAudioEncoderFromString(Ljava/lang/String;)I

    move-result v0

    .line 126
    .local v0, "audioEncoder":I
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v4, v0}, Landroid/media/MediaRecorder;->setAudioEncoder(I)V

    .line 127
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    const-string v5, "SampleRate"

    invoke-interface {p2, v5}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/media/MediaRecorder;->setAudioSamplingRate(I)V

    .line 128
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    const-string v5, "Channels"

    invoke-interface {p2, v5}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/media/MediaRecorder;->setAudioChannels(I)V

    .line 129
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    const-string v5, "AudioEncodingBitRate"

    invoke-interface {p2, v5}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/media/MediaRecorder;->setAudioEncodingBitRate(I)V

    .line 130
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/media/MediaRecorder;->setOutputFile(Ljava/lang/String;)V

    .line 131
    const-string v4, "IncludeBase64"

    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    iput-boolean v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->includeBase64:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    iput-object p1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->currentOutputFile:Ljava/lang/String;

    .line 140
    :try_start_1
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v4}, Landroid/media/MediaRecorder;->prepare()V

    .line 141
    iget-object v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->currentOutputFile:Ljava/lang/String;

    invoke-interface {p3, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 146
    .end local v0    # "audioEncoder":I
    .end local v3    # "outputFormat":I
    :goto_0
    return-void

    .line 133
    :catch_0
    move-exception v2

    .line 134
    .local v2, "e":Ljava/lang/Exception;
    const-string v4, "COULDNT_CONFIGURE_MEDIA_RECORDER"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Make sure you\'ve added RECORD_AUDIO permission to your AndroidManifest.xml file "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v2}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, p3, v4, v5}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 142
    .end local v2    # "e":Ljava/lang/Exception;
    .restart local v0    # "audioEncoder":I
    .restart local v3    # "outputFormat":I
    :catch_1
    move-exception v2

    .line 143
    .restart local v2    # "e":Ljava/lang/Exception;
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "COULDNT_PREPARE_RECORDING_AT_PATH "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, p3, v4, v5}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method

.method public resumeRecording(Lcom/facebook/react/bridge/Promise;)V
    .locals 5
    .param p1, "promise"    # Lcom/facebook/react/bridge/Promise;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v4, 0x0

    .line 290
    iget-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPauseResumeCapable:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->resumeMethod:Ljava/lang/reflect/Method;

    if-nez v1, :cond_1

    .line 291
    :cond_0
    const-string v1, "RUNTIME_EXCEPTION"

    const-string v2, "Method not available on this version of Android."

    invoke-direct {p0, p1, v1, v2}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    .line 308
    :goto_0
    return-void

    .line 295
    :cond_1
    iget-boolean v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    if-eqz v1, :cond_2

    .line 297
    :try_start_0
    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->resumeMethod:Ljava/lang/reflect/Method;

    iget-object v2, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    iget-object v1, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    invoke-virtual {v1}, Lcom/rnim/rn/audio/StopWatch;->start()V
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1

    .line 306
    :cond_2
    iput-boolean v4, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    .line 307
    const/4 v1, 0x0

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_0

    .line 299
    :catch_0
    move-exception v0

    .line 300
    .local v0, "e":Ljava/lang/Exception;
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 301
    const-string v1, "RUNTIME_EXCEPTION"

    const-string v2, "Method not available on this version of Android."

    invoke-direct {p0, p1, v1, v2}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 299
    .end local v0    # "e":Ljava/lang/Exception;
    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_1
.end method

.method public startRecording(Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .param p1, "promise"    # Lcom/facebook/react/bridge/Promise;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 191
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    if-nez v0, :cond_0

    .line 192
    const-string v0, "RECORDING_NOT_PREPARED"

    const-string v1, "Please call prepareRecordingAtPath before starting recording"

    invoke-direct {p0, p1, v0, v1}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    :goto_0
    return-void

    .line 195
    :cond_0
    iget-boolean v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isRecording:Z

    if-eqz v0, :cond_1

    .line 196
    const-string v0, "INVALID_STATE"

    const-string v1, "Please call stopRecording before starting recording"

    invoke-direct {p0, p1, v0, v1}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 199
    :cond_1
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v0}, Landroid/media/MediaRecorder;->start()V

    .line 201
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    invoke-virtual {v0}, Lcom/rnim/rn/audio/StopWatch;->reset()V

    .line 202
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    invoke-virtual {v0}, Lcom/rnim/rn/audio/StopWatch;->start()V

    .line 203
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isRecording:Z

    .line 204
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    .line 205
    invoke-direct {p0}, Lcom/rnim/rn/audio/AudioRecorderManager;->startTimer()V

    .line 206
    iget-object v0, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->currentOutputFile:Ljava/lang/String;

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_0
.end method

.method public stopRecording(Lcom/facebook/react/bridge/Promise;)V
    .locals 11
    .param p1, "promise"    # Lcom/facebook/react/bridge/Promise;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v10, 0x0

    const/4 v9, 0x0

    .line 211
    iget-boolean v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isRecording:Z

    if-nez v8, :cond_0

    .line 212
    const-string v8, "INVALID_STATE"

    const-string v9, "Please call startRecording before stopping recording"

    invoke-direct {p0, p1, v8, v9}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V

    .line 264
    :goto_0
    return-void

    .line 216
    :cond_0
    invoke-direct {p0}, Lcom/rnim/rn/audio/AudioRecorderManager;->stopTimer()V

    .line 217
    iput-boolean v9, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isRecording:Z

    .line 218
    iput-boolean v9, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->isPaused:Z

    .line 221
    :try_start_0
    iget-object v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v8}, Landroid/media/MediaRecorder;->stop()V

    .line 222
    iget-object v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    invoke-virtual {v8}, Landroid/media/MediaRecorder;->release()V

    .line 223
    iget-object v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->stopWatch:Lcom/rnim/rn/audio/StopWatch;

    invoke-virtual {v8}, Lcom/rnim/rn/audio/StopWatch;->stop()F
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 231
    iput-object v10, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    .line 234
    iget-object v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->currentOutputFile:Ljava/lang/String;

    invoke-interface {p1, v8}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 236
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    .line 237
    .local v7, "result":Lcom/facebook/react/bridge/WritableMap;
    const-string v8, "status"

    const-string v9, "OK"

    invoke-interface {v7, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 238
    const-string v8, "audioFileURL"

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "file://"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    iget-object v10, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->currentOutputFile:Ljava/lang/String;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v7, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    const-string v0, ""

    .line 241
    .local v0, "base64":Ljava/lang/String;
    iget-boolean v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->includeBase64:Z

    if-eqz v8, :cond_2

    .line 243
    :try_start_1
    new-instance v5, Ljava/io/FileInputStream;

    iget-object v8, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->currentOutputFile:Ljava/lang/String;

    invoke-direct {v5, v8}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    .line 245
    .local v5, "inputStream":Ljava/io/InputStream;
    const/16 v8, 0x2000

    new-array v1, v8, [B

    .line 247
    .local v1, "buffer":[B
    new-instance v6, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v6}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2

    .line 249
    .local v6, "output":Ljava/io/ByteArrayOutputStream;
    :goto_1
    :try_start_2
    invoke-virtual {v5, v1}, Ljava/io/InputStream;->read([B)I

    move-result v3

    .local v3, "bytesRead":I
    const/4 v8, -0x1

    if-eq v3, v8, :cond_1

    .line 250
    const/4 v8, 0x0

    invoke-virtual {v6, v1, v8, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_1

    .line 252
    .end local v3    # "bytesRead":I
    :catch_0
    move-exception v4

    .line 253
    .local v4, "e":Ljava/io/IOException;
    :try_start_3
    const-string v8, "ReactNativeAudio"

    const-string v9, "FAILED TO PARSE FILE"

    invoke-static {v8, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 255
    .end local v4    # "e":Ljava/io/IOException;
    :cond_1
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v2

    .line 256
    .local v2, "bytes":[B
    const/4 v8, 0x0

    invoke-static {v2, v8}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_2

    move-result-object v0

    .line 261
    .end local v1    # "buffer":[B
    .end local v2    # "bytes":[B
    .end local v5    # "inputStream":Ljava/io/InputStream;
    .end local v6    # "output":Ljava/io/ByteArrayOutputStream;
    :cond_2
    :goto_2
    const-string v8, "base64"

    invoke-interface {v7, v8, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 263
    const-string v8, "recordingFinished"

    invoke-direct {p0, v8, v7}, Lcom/rnim/rn/audio/AudioRecorderManager;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    .line 225
    .end local v0    # "base64":Ljava/lang/String;
    .end local v7    # "result":Lcom/facebook/react/bridge/WritableMap;
    :catch_1
    move-exception v4

    .line 227
    .local v4, "e":Ljava/lang/RuntimeException;
    :try_start_4
    const-string v8, "RUNTIME_EXCEPTION"

    const-string v9, "No valid audio data received. You may be using a device that can\'t record audio."

    invoke-direct {p0, p1, v8, v9}, Lcom/rnim/rn/audio/AudioRecorderManager;->logAndRejectPromise(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 231
    iput-object v10, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    goto/16 :goto_0

    .end local v4    # "e":Ljava/lang/RuntimeException;
    :catchall_0
    move-exception v8

    iput-object v10, p0, Lcom/rnim/rn/audio/AudioRecorderManager;->recorder:Landroid/media/MediaRecorder;

    .line 232
    throw v8

    .line 257
    .restart local v0    # "base64":Ljava/lang/String;
    .restart local v7    # "result":Lcom/facebook/react/bridge/WritableMap;
    :catch_2
    move-exception v4

    .line 258
    .local v4, "e":Ljava/io/FileNotFoundException;
    const-string v8, "ReactNativeAudio"

    const-string v9, "FAILED TO FIND FILE"

    invoke-static {v8, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2
.end method
