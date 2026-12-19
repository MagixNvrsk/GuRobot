.class public Lcom/gurobot/AudioSound;
.super Ljava/lang/Object;
.source "AudioSound.java"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 9
    const-string v0, "sound"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public native initSound(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end method
