.class public Lcom/rnim/rn/audio/StopWatch;
.super Ljava/lang/Object;
.source "StopWatch.java"


# instance fields
.field private elapsedTime:F

.field private paused:Z

.field private start:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    const/4 v0, 0x0

    iput v0, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    .line 9
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/rnim/rn/audio/StopWatch;->paused:Z

    .line 12
    return-void
.end method


# virtual methods
.method public getTimeSeconds()F
    .locals 6

    .prologue
    .line 38
    iget-boolean v3, p0, Lcom/rnim/rn/audio/StopWatch;->paused:Z

    if-eqz v3, :cond_0

    .line 39
    iget v2, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    .line 44
    .local v2, "seconds":F
    :goto_0
    return v2

    .line 41
    .end local v2    # "seconds":F
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 42
    .local v0, "now":J
    iget v3, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    iget-wide v4, p0, Lcom/rnim/rn/audio/StopWatch;->start:J

    sub-long v4, v0, v4

    long-to-float v4, v4

    const/high16 v5, 0x447a0000    # 1000.0f

    div-float/2addr v4, v5

    add-float v2, v3, v4

    .restart local v2    # "seconds":F
    goto :goto_0
.end method

.method public reset()V
    .locals 2

    .prologue
    .line 30
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/rnim/rn/audio/StopWatch;->start:J

    .line 31
    const/4 v0, 0x0

    iput v0, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    .line 32
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/rnim/rn/audio/StopWatch;->paused:Z

    .line 33
    return-void
.end method

.method public start()V
    .locals 2

    .prologue
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/rnim/rn/audio/StopWatch;->start:J

    .line 16
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/rnim/rn/audio/StopWatch;->paused:Z

    .line 17
    return-void
.end method

.method public stop()F
    .locals 6

    .prologue
    .line 20
    iget-boolean v2, p0, Lcom/rnim/rn/audio/StopWatch;->paused:Z

    if-nez v2, :cond_0

    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 22
    .local v0, "now":J
    iget v2, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    iget-wide v4, p0, Lcom/rnim/rn/audio/StopWatch;->start:J

    sub-long v4, v0, v4

    long-to-float v3, v4

    const/high16 v4, 0x447a0000    # 1000.0f

    div-float/2addr v3, v4

    add-float/2addr v2, v3

    iput v2, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    .line 23
    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/rnim/rn/audio/StopWatch;->paused:Z

    .line 26
    .end local v0    # "now":J
    :cond_0
    iget v2, p0, Lcom/rnim/rn/audio/StopWatch;->elapsedTime:F

    return v2
.end method
