.class public Lcom/zmxv/RNSound/RNSoundModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "RNSoundModule.java"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# static fields
.field static final NULL:Ljava/lang/Object;


# instance fields
.field category:Ljava/lang/String;

.field context:Lcom/facebook/react/bridge/ReactApplicationContext;

.field focusedPlayerKey:Ljava/lang/Double;

.field mixWithOthers:Ljava/lang/Boolean;

.field playerPool:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map",
            "<",
            "Ljava/lang/Double;",
            "Landroid/media/MediaPlayer;",
            ">;"
        }
    .end annotation
.end field

.field wasPlayingBeforeFocusChange:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 32
    const/4 v0, 0x0

    sput-object v0, Lcom/zmxv/RNSound/RNSoundModule;->NULL:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1
    .param p1, "context"    # Lcom/facebook/react/bridge/ReactApplicationContext;

    .prologue
    .line 39
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 30
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    .line 34
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lcom/zmxv/RNSound/RNSoundModule;->mixWithOthers:Ljava/lang/Boolean;

    .line 36
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lcom/zmxv/RNSound/RNSoundModule;->wasPlayingBeforeFocusChange:Ljava/lang/Boolean;

    .line 40
    iput-object p1, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 41
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/zmxv/RNSound/RNSoundModule;->category:Ljava/lang/String;

    .line 42
    return-void
.end method

.method static synthetic access$000(Lcom/zmxv/RNSound/RNSoundModule;ZLjava/lang/Double;)V
    .locals 0
    .param p0, "x0"    # Lcom/zmxv/RNSound/RNSoundModule;
    .param p1, "x1"    # Z
    .param p2, "x2"    # Ljava/lang/Double;

    .prologue
    .line 29
    invoke-direct {p0, p1, p2}, Lcom/zmxv/RNSound/RNSoundModule;->setOnPlay(ZLjava/lang/Double;)V

    return-void
.end method

.method private setOnPlay(ZLjava/lang/Double;)V
    .locals 6
    .param p1, "isPlaying"    # Z
    .param p2, "playerKey"    # Ljava/lang/Double;

    .prologue
    .line 45
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 46
    .local v1, "reactContext":Lcom/facebook/react/bridge/ReactContext;
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 47
    .local v0, "params":Lcom/facebook/react/bridge/WritableMap;
    const-string v2, "isPlaying"

    invoke-interface {v0, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 48
    const-string v2, "playerKey"

    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    invoke-interface {v0, v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 49
    const-class v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 50
    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const-string v3, "onPlayChange"

    .line 51
    invoke-interface {v2, v3, v0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    return-void
.end method


# virtual methods
.method protected createMediaPlayer(Ljava/lang/String;)Landroid/media/MediaPlayer;
    .locals 12
    .param p1, "fileName"    # Ljava/lang/String;

    .prologue
    const/4 v4, 0x3

    const/4 v11, 0x0

    .line 154
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactApplicationContext;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "raw"

    iget-object v3, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactApplicationContext;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, p1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v10

    .line 155
    .local v10, "res":I
    new-instance v0, Landroid/media/MediaPlayer;

    invoke-direct {v0}, Landroid/media/MediaPlayer;-><init>()V

    .line 156
    .local v0, "mediaPlayer":Landroid/media/MediaPlayer;
    if-eqz v10, :cond_0

    .line 158
    :try_start_0
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactApplicationContext;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v10}, Landroid/content/res/Resources;->openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor;

    move-result-object v6

    .line 159
    .local v6, "afd":Landroid/content/res/AssetFileDescriptor;
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v2

    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v4

    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaPlayer;->setDataSource(Ljava/io/FileDescriptor;JJ)V

    .line 160
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 205
    .end local v0    # "mediaPlayer":Landroid/media/MediaPlayer;
    .end local v6    # "afd":Landroid/content/res/AssetFileDescriptor;
    :goto_0
    return-object v0

    .line 161
    .restart local v0    # "mediaPlayer":Landroid/media/MediaPlayer;
    :catch_0
    move-exception v8

    .line 162
    .local v8, "e":Ljava/io/IOException;
    const-string v1, "RNSoundModule"

    const-string v2, "Exception"

    invoke-static {v1, v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v0, v11

    .line 163
    goto :goto_0

    .line 168
    .end local v8    # "e":Ljava/io/IOException;
    :cond_0
    const-string v1, "http://"

    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "https://"

    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 169
    :cond_1
    invoke-virtual {v0, v4}, Landroid/media/MediaPlayer;->setAudioStreamType(I)V

    .line 170
    const-string v1, "RNSoundModule"

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 172
    :try_start_1
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setDataSource(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    .line 173
    :catch_1
    move-exception v8

    .line 174
    .restart local v8    # "e":Ljava/io/IOException;
    const-string v1, "RNSoundModule"

    const-string v2, "Exception"

    invoke-static {v1, v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v0, v11

    .line 175
    goto :goto_0

    .line 180
    .end local v8    # "e":Ljava/io/IOException;
    :cond_2
    const-string v1, "asset:/"

    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 182
    :try_start_2
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactApplicationContext;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    const-string v2, "asset:/"

    const-string v3, ""

    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    move-result-object v7

    .line 183
    .local v7, "descriptor":Landroid/content/res/AssetFileDescriptor;
    invoke-virtual {v7}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-virtual {v7}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v2

    invoke-virtual {v7}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v4

    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaPlayer;->setDataSource(Ljava/io/FileDescriptor;JJ)V

    .line 184
    invoke-virtual {v7}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_0

    .line 186
    .end local v7    # "descriptor":Landroid/content/res/AssetFileDescriptor;
    :catch_2
    move-exception v8

    .line 187
    .restart local v8    # "e":Ljava/io/IOException;
    const-string v1, "RNSoundModule"

    const-string v2, "Exception"

    invoke-static {v1, v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v0, v11

    .line 188
    goto :goto_0

    .line 192
    .end local v8    # "e":Ljava/io/IOException;
    :cond_3
    new-instance v9, Ljava/io/File;

    invoke-direct {v9, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 193
    .local v9, "file":Ljava/io/File;
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_4

    .line 194
    invoke-virtual {v0, v4}, Landroid/media/MediaPlayer;->setAudioStreamType(I)V

    .line 195
    const-string v1, "RNSoundModule"

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 197
    :try_start_3
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setDataSource(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_0

    .line 198
    :catch_3
    move-exception v8

    .line 199
    .restart local v8    # "e":Ljava/io/IOException;
    const-string v1, "RNSoundModule"

    const-string v2, "Exception"

    invoke-static {v1, v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v0, v11

    .line 200
    goto/16 :goto_0

    .end local v8    # "e":Ljava/io/IOException;
    :cond_4
    move-object v0, v11

    .line 205
    goto/16 :goto_0
.end method

.method public enable(Ljava/lang/Boolean;)V
    .locals 0
    .param p1, "enabled"    # Ljava/lang/Boolean;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 451
    return-void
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
    .line 455
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 456
    .local v0, "constants":Ljava/util/Map;, "Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;"
    const-string v1, "IsAndroid"

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    return-object v0
.end method

.method public getCurrentTime(Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V
    .locals 8
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "callback"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v2, 0x2

    const/4 v7, 0x1

    const/4 v6, 0x0

    .line 396
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 397
    .local v0, "player":Landroid/media/MediaPlayer;
    if-nez v0, :cond_0

    .line 398
    new-array v1, v2, [Ljava/lang/Object;

    const/4 v2, -0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v1, v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    aput-object v2, v1, v7

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 402
    :goto_0
    return-void

    .line 401
    :cond_0
    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    move-result v2

    int-to-double v2, v2

    const-wide v4, 0x3f50624dd2f1a9fcL    # 0.001

    mul-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    aput-object v2, v1, v6

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    aput-object v2, v1, v7

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 56
    const-string v0, "RNSound"

    return-object v0
.end method

.method public getSystemVolume(Lcom/facebook/react/bridge/Callback;)V
    .locals 9
    .param p1, "callback"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v8, 0x1

    const/4 v7, 0x0

    .line 346
    :try_start_0
    iget-object v3, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v4, "audio"

    invoke-virtual {v3, v4}, Lcom/facebook/react/bridge/ReactApplicationContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    .line 348
    .local v0, "audioManager":Landroid/media/AudioManager;
    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    sget-object v5, Lcom/zmxv/RNSound/RNSoundModule;->NULL:Ljava/lang/Object;

    aput-object v5, v3, v4

    const/4 v4, 0x1

    const/4 v5, 0x3

    invoke-virtual {v0, v5}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v5

    int-to-float v5, v5

    const/4 v6, 0x3

    invoke-virtual {v0, v6}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v5, v6

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    aput-object v5, v3, v4

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 355
    .end local v0    # "audioManager":Landroid/media/AudioManager;
    :goto_0
    return-void

    .line 349
    :catch_0
    move-exception v2

    .line 350
    .local v2, "error":Ljava/lang/Exception;
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 351
    .local v1, "e":Lcom/facebook/react/bridge/WritableMap;
    const-string v3, "code"

    const/4 v4, -0x1

    invoke-interface {v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 352
    const-string v3, "message"

    invoke-virtual {v2}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 353
    new-array v3, v8, [Ljava/lang/Object;

    aput-object v1, v3, v7

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_0
.end method

.method public onAudioFocusChange(I)V
    .locals 4
    .param p1, "focusChange"    # I

    .prologue
    const/4 v3, 0x0

    .line 428
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->mixWithOthers:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    .line 429
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->focusedPlayerKey:Ljava/lang/Double;

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 431
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    .line 432
    if-gtz p1, :cond_1

    .line 433
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->wasPlayingBeforeFocusChange:Ljava/lang/Boolean;

    .line 435
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->wasPlayingBeforeFocusChange:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 436
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->focusedPlayerKey:Ljava/lang/Double;

    invoke-virtual {p0, v1, v3}, Lcom/zmxv/RNSound/RNSoundModule;->pause(Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V

    .line 446
    .end local v0    # "player":Landroid/media/MediaPlayer;
    :cond_0
    :goto_0
    return-void

    .line 439
    .restart local v0    # "player":Landroid/media/MediaPlayer;
    :cond_1
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->wasPlayingBeforeFocusChange:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 440
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->focusedPlayerKey:Ljava/lang/Double;

    invoke-virtual {p0, v1, v3}, Lcom/zmxv/RNSound/RNSoundModule;->play(Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V

    .line 441
    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->wasPlayingBeforeFocusChange:Ljava/lang/Boolean;

    goto :goto_0
.end method

.method public onCatalystInstanceDestroy()V
    .locals 4

    .prologue
    .line 323
    iget-object v3, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 324
    .local v1, "it":Ljava/util/Iterator;
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 325
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 326
    .local v0, "entry":Ljava/util/Map$Entry;
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/MediaPlayer;

    .line 327
    .local v2, "player":Landroid/media/MediaPlayer;
    if-eqz v2, :cond_0

    .line 328
    invoke-virtual {v2}, Landroid/media/MediaPlayer;->reset()V

    .line 329
    invoke-virtual {v2}, Landroid/media/MediaPlayer;->release()V

    .line 331
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    .line 333
    .end local v0    # "entry":Ljava/util/Map$Entry;
    .end local v2    # "player":Landroid/media/MediaPlayer;
    :cond_1
    return-void
.end method

.method public pause(Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "callback"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 270
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 271
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 272
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->pause()V

    .line 275
    :cond_0
    if-eqz p2, :cond_1

    .line 276
    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 278
    :cond_1
    return-void
.end method

.method public play(Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V
    .locals 6
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "callback"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 210
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/MediaPlayer;

    .line 211
    .local v1, "player":Landroid/media/MediaPlayer;
    if-nez v1, :cond_1

    .line 212
    invoke-direct {p0, v4, p1}, Lcom/zmxv/RNSound/RNSoundModule;->setOnPlay(ZLjava/lang/Double;)V

    .line 213
    if-eqz p2, :cond_0

    .line 214
    new-array v2, v5, [Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    aput-object v3, v2, v4

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 266
    :cond_0
    :goto_0
    return-void

    .line 218
    :cond_1
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v2

    if-nez v2, :cond_0

    .line 223
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->mixWithOthers:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2

    .line 224
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v3, "audio"

    invoke-virtual {v2, v3}, Lcom/facebook/react/bridge/ReactApplicationContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    .line 226
    .local v0, "audioManager":Landroid/media/AudioManager;
    const/4 v2, 0x3

    invoke-virtual {v0, p0, v2, v5}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    .line 228
    iput-object p1, p0, Lcom/zmxv/RNSound/RNSoundModule;->focusedPlayerKey:Ljava/lang/Double;

    .line 231
    .end local v0    # "audioManager":Landroid/media/AudioManager;
    :cond_2
    new-instance v2, Lcom/zmxv/RNSound/RNSoundModule$3;

    invoke-direct {v2, p0, p1, p2}, Lcom/zmxv/RNSound/RNSoundModule$3;-><init>(Lcom/zmxv/RNSound/RNSoundModule;Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V

    invoke-virtual {v1, v2}, Landroid/media/MediaPlayer;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    .line 248
    new-instance v2, Lcom/zmxv/RNSound/RNSoundModule$4;

    invoke-direct {v2, p0, p1, p2}, Lcom/zmxv/RNSound/RNSoundModule$4;-><init>(Lcom/zmxv/RNSound/RNSoundModule;Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V

    invoke-virtual {v1, v2}, Landroid/media/MediaPlayer;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V

    .line 264
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->start()V

    .line 265
    invoke-direct {p0, v5, p1}, Lcom/zmxv/RNSound/RNSoundModule;->setOnPlay(ZLjava/lang/Double;)V

    goto :goto_0
.end method

.method public prepare(Ljava/lang/String;Ljava/lang/Double;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V
    .locals 10
    .param p1, "fileName"    # Ljava/lang/String;
    .param p2, "key"    # Ljava/lang/Double;
    .param p3, "options"    # Lcom/facebook/react/bridge/ReadableMap;
    .param p4, "callback"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 61
    invoke-virtual {p0, p1}, Lcom/zmxv/RNSound/RNSoundModule;->createMediaPlayer(Ljava/lang/String;)Landroid/media/MediaPlayer;

    move-result-object v4

    .line 62
    .local v4, "player":Landroid/media/MediaPlayer;
    if-nez v4, :cond_0

    .line 63
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 64
    .local v1, "e":Lcom/facebook/react/bridge/WritableMap;
    const-string v5, "code"

    const/4 v6, -0x1

    invoke-interface {v1, v5, v6}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 65
    const-string v5, "message"

    const-string v6, "resource not found"

    invoke-interface {v1, v5, v6}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v1, v5, v6

    const/4 v6, 0x1

    sget-object v7, Lcom/zmxv/RNSound/RNSoundModule;->NULL:Ljava/lang/Object;

    aput-object v7, v5, v6

    invoke-interface {p4, v5}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 151
    .end local v1    # "e":Lcom/facebook/react/bridge/WritableMap;
    :goto_0
    return-void

    .line 69
    :cond_0
    iget-object v5, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v5, p2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    move-object v3, p0

    .line 73
    .local v3, "module":Lcom/zmxv/RNSound/RNSoundModule;
    iget-object v5, v3, Lcom/zmxv/RNSound/RNSoundModule;->category:Ljava/lang/String;

    if-eqz v5, :cond_2

    .line 74
    const/4 v0, 0x0

    .line 75
    .local v0, "category":Ljava/lang/Integer;
    iget-object v6, v3, Lcom/zmxv/RNSound/RNSoundModule;->category:Ljava/lang/String;

    const/4 v5, -0x1

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_0

    :cond_1
    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 92
    const-string v5, "RNSoundModule"

    const-string v6, "Unrecognised category %s"

    const/4 v7, 0x1

    new-array v7, v7, [Ljava/lang/Object;

    const/4 v8, 0x0

    iget-object v9, v3, Lcom/zmxv/RNSound/RNSoundModule;->category:Ljava/lang/String;

    aput-object v9, v7, v8

    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 95
    :goto_2
    if-eqz v0, :cond_2

    .line 96
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/media/MediaPlayer;->setAudioStreamType(I)V

    .line 100
    .end local v0    # "category":Ljava/lang/Integer;
    :cond_2
    new-instance v5, Lcom/zmxv/RNSound/RNSoundModule$1;

    invoke-direct {v5, p0, p4}, Lcom/zmxv/RNSound/RNSoundModule$1;-><init>(Lcom/zmxv/RNSound/RNSoundModule;Lcom/facebook/react/bridge/Callback;)V

    invoke-virtual {v4, v5}, Landroid/media/MediaPlayer;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V

    .line 120
    new-instance v5, Lcom/zmxv/RNSound/RNSoundModule$2;

    invoke-direct {v5, p0, p4}, Lcom/zmxv/RNSound/RNSoundModule$2;-><init>(Lcom/zmxv/RNSound/RNSoundModule;Lcom/facebook/react/bridge/Callback;)V

    invoke-virtual {v4, v5}, Landroid/media/MediaPlayer;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V

    .line 141
    :try_start_0
    const-string v5, "loadSync"

    invoke-interface {p3, v5}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3

    const-string v5, "loadSync"

    invoke-interface {p3, v5}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3

    .line 142
    invoke-virtual {v4}, Landroid/media/MediaPlayer;->prepare()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 146
    :catch_0
    move-exception v2

    .line 149
    .local v2, "ignored":Ljava/lang/Exception;
    const-string v5, "RNSoundModule"

    const-string v6, "Exception"

    invoke-static {v5, v6, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_0

    .line 75
    .end local v2    # "ignored":Ljava/lang/Exception;
    .restart local v0    # "category":Ljava/lang/Integer;
    :sswitch_0
    const-string v7, "Playback"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v5, 0x0

    goto :goto_1

    :sswitch_1
    const-string v7, "Ambient"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v5, 0x1

    goto :goto_1

    :sswitch_2
    const-string v7, "System"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v5, 0x2

    goto :goto_1

    :sswitch_3
    const-string v7, "Voice"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v5, 0x3

    goto :goto_1

    :sswitch_4
    const-string v7, "Ring"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v5, 0x4

    goto :goto_1

    .line 77
    :pswitch_0
    const/4 v5, 0x3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 78
    goto :goto_2

    .line 80
    :pswitch_1
    const/4 v5, 0x5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 81
    goto :goto_2

    .line 83
    :pswitch_2
    const/4 v5, 0x1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 84
    goto :goto_2

    .line 86
    :pswitch_3
    const/4 v5, 0x0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 87
    goto :goto_2

    .line 89
    :pswitch_4
    const/4 v5, 0x2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 90
    goto/16 :goto_2

    .line 144
    .end local v0    # "category":Ljava/lang/Integer;
    :cond_3
    :try_start_1
    invoke-virtual {v4}, Landroid/media/MediaPlayer;->prepareAsync()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_0

    .line 75
    nop

    :sswitch_data_0
    .sparse-switch
        -0x6b7ea1b1 -> :sswitch_2
        0x26de50 -> :sswitch_4
        0x4eff112 -> :sswitch_3
        0x2e0b8a78 -> :sswitch_1
        0x73dc3a3b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
    .end packed-switch
.end method

.method public release(Ljava/lang/Double;)V
    .locals 4
    .param p1, "key"    # Ljava/lang/Double;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 307
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/MediaPlayer;

    .line 308
    .local v1, "player":Landroid/media/MediaPlayer;
    if-eqz v1, :cond_0

    .line 309
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->reset()V

    .line 310
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->release()V

    .line 311
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->mixWithOthers:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->focusedPlayerKey:Ljava/lang/Double;

    if-ne p1, v2, :cond_0

    .line 315
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v3, "audio"

    invoke-virtual {v2, v3}, Lcom/facebook/react/bridge/ReactApplicationContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    .line 316
    .local v0, "audioManager":Landroid/media/AudioManager;
    invoke-virtual {v0, p0}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 319
    .end local v0    # "audioManager":Landroid/media/AudioManager;
    :cond_0
    return-void
.end method

.method public reset(Ljava/lang/Double;)V
    .locals 2
    .param p1, "key"    # Ljava/lang/Double;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 299
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 300
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    .line 301
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->reset()V

    .line 303
    :cond_0
    return-void
.end method

.method public setCategory(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0
    .param p1, "category"    # Ljava/lang/String;
    .param p2, "mixWithOthers"    # Ljava/lang/Boolean;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 422
    iput-object p1, p0, Lcom/zmxv/RNSound/RNSoundModule;->category:Ljava/lang/String;

    .line 423
    iput-object p2, p0, Lcom/zmxv/RNSound/RNSoundModule;->mixWithOthers:Ljava/lang/Boolean;

    .line 424
    return-void
.end method

.method public setCurrentTime(Ljava/lang/Double;Ljava/lang/Float;)V
    .locals 3
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "sec"    # Ljava/lang/Float;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 388
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 389
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    .line 390
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result v1

    const/high16 v2, 0x447a0000    # 1000.0f

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->seekTo(I)V

    .line 392
    :cond_0
    return-void
.end method

.method public setLooping(Ljava/lang/Double;Ljava/lang/Boolean;)V
    .locals 2
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "looping"    # Ljava/lang/Boolean;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 367
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 368
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    .line 369
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setLooping(Z)V

    .line 371
    :cond_0
    return-void
.end method

.method public setSpeakerphoneOn(Ljava/lang/Double;Ljava/lang/Boolean;)V
    .locals 5
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "speaker"    # Ljava/lang/Boolean;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v4, 0x3

    .line 407
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/MediaPlayer;

    .line 408
    .local v1, "player":Landroid/media/MediaPlayer;
    if-eqz v1, :cond_0

    .line 409
    invoke-virtual {v1, v4}, Landroid/media/MediaPlayer;->setAudioStreamType(I)V

    .line 410
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v3, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v3, "audio"

    invoke-virtual {v2, v3}, Lcom/facebook/react/bridge/ReactApplicationContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    .line 411
    .local v0, "audioManager":Landroid/media/AudioManager;
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 412
    invoke-virtual {v0, v4}, Landroid/media/AudioManager;->setMode(I)V

    .line 416
    :goto_0
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    .line 418
    .end local v0    # "audioManager":Landroid/media/AudioManager;
    :cond_0
    return-void

    .line 414
    .restart local v0    # "audioManager":Landroid/media/AudioManager;
    :cond_1
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->setMode(I)V

    goto :goto_0
.end method

.method public setSpeed(Ljava/lang/Double;Ljava/lang/Float;)V
    .locals 3
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "speed"    # Ljava/lang/Float;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 375
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x17

    if-ge v1, v2, :cond_1

    .line 376
    const-string v1, "RNSoundModule"

    const-string v2, "setSpeed ignored due to sdk limit"

    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 384
    :cond_0
    :goto_0
    return-void

    .line 380
    :cond_1
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 381
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    .line 382
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getPlaybackParams()Landroid/media/PlaybackParams;

    move-result-object v1

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/media/PlaybackParams;->setSpeed(F)Landroid/media/PlaybackParams;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setPlaybackParams(Landroid/media/PlaybackParams;)V

    goto :goto_0
.end method

.method public setSystemVolume(Ljava/lang/Float;)V
    .locals 5
    .param p1, "value"    # Ljava/lang/Float;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v4, 0x3

    .line 359
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v3, "audio"

    invoke-virtual {v2, v3}, Lcom/facebook/react/bridge/ReactApplicationContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    .line 361
    .local v0, "audioManager":Landroid/media/AudioManager;
    invoke-virtual {v0, v4}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result v3

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 362
    .local v1, "volume":I
    const/4 v2, 0x0

    invoke-virtual {v0, v4, v1, v2}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 363
    return-void
.end method

.method public setVolume(Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/Float;)V
    .locals 3
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "left"    # Ljava/lang/Float;
    .param p3, "right"    # Ljava/lang/Float;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    .line 337
    iget-object v1, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/MediaPlayer;

    .line 338
    .local v0, "player":Landroid/media/MediaPlayer;
    if-eqz v0, :cond_0

    .line 339
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result v1

    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/media/MediaPlayer;->setVolume(FF)V

    .line 341
    :cond_0
    return-void
.end method

.method public stop(Ljava/lang/Double;Lcom/facebook/react/bridge/Callback;)V
    .locals 5
    .param p1, "key"    # Ljava/lang/Double;
    .param p2, "callback"    # Lcom/facebook/react/bridge/Callback;
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .prologue
    const/4 v4, 0x0

    .line 282
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->playerPool:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/MediaPlayer;

    .line 283
    .local v1, "player":Landroid/media/MediaPlayer;
    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 284
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->pause()V

    .line 285
    invoke-virtual {v1, v4}, Landroid/media/MediaPlayer;->seekTo(I)V

    .line 289
    :cond_0
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->mixWithOthers:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->focusedPlayerKey:Ljava/lang/Double;

    if-ne p1, v2, :cond_1

    .line 290
    iget-object v2, p0, Lcom/zmxv/RNSound/RNSoundModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v3, "audio"

    invoke-virtual {v2, v3}, Lcom/facebook/react/bridge/ReactApplicationContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    .line 291
    .local v0, "audioManager":Landroid/media/AudioManager;
    invoke-virtual {v0, p0}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 294
    .end local v0    # "audioManager":Landroid/media/AudioManager;
    :cond_1
    new-array v2, v4, [Ljava/lang/Object;

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 295
    return-void
.end method
