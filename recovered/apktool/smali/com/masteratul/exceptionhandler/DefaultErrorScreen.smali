.class public Lcom/masteratul/exceptionhandler/DefaultErrorScreen;
.super Landroid/app/Activity;
.source "DefaultErrorScreen.java"


# static fields
.field private static TAG:Ljava/lang/String;


# instance fields
.field private quitButton:Landroid/widget/Button;

.field private relaunchButton:Landroid/widget/Button;

.field private showDetailsButton:Landroid/widget/Button;

.field private stackTraceView:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 16
    const-string v0, "RN_ERROR_HANDLER"

    sput-object v0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 15
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method static synthetic access$000(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/TextView;
    .locals 1
    .param p0, "x0"    # Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    .prologue
    .line 15
    iget-object v0, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->stackTraceView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$100(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/Button;
    .locals 1
    .param p0, "x0"    # Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    .prologue
    .line 15
    iget-object v0, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->showDetailsButton:Landroid/widget/Button;

    return-object v0
.end method

.method public static doRestart(Landroid/content/Context;)V
    .locals 12
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 70
    if-eqz p0, :cond_2

    .line 71
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    .line 72
    .local v5, "pm":Landroid/content/pm/PackageManager;
    if-eqz v5, :cond_1

    .line 74
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    .line 73
    invoke-virtual {v5, v6}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    .line 76
    .local v3, "mStartActivity":Landroid/content/Intent;
    if-eqz v3, :cond_0

    .line 77
    const/high16 v6, 0x4000000

    invoke-virtual {v3, v6}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 78
    const v2, 0x9fbe7

    .line 79
    .local v2, "mPendingIntentId":I
    const/high16 v6, 0x10000000

    .line 80
    invoke-static {p0, v2, v3, v6}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    .line 82
    .local v1, "mPendingIntent":Landroid/app/PendingIntent;
    const-string v6, "alarm"

    invoke-virtual {p0, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/AlarmManager;

    .line 83
    .local v4, "mgr":Landroid/app/AlarmManager;
    const/4 v6, 0x1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    const-wide/16 v10, 0x64

    add-long/2addr v8, v10

    invoke-virtual {v4, v6, v8, v9, v1}, Landroid/app/AlarmManager;->set(IJLandroid/app/PendingIntent;)V

    .line 84
    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/System;->exit(I)V

    .line 97
    .end local v1    # "mPendingIntent":Landroid/app/PendingIntent;
    .end local v2    # "mPendingIntentId":I
    .end local v3    # "mStartActivity":Landroid/content/Intent;
    .end local v4    # "mgr":Landroid/app/AlarmManager;
    .end local v5    # "pm":Landroid/content/pm/PackageManager;
    :goto_0
    return-void

    .line 86
    .restart local v3    # "mStartActivity":Landroid/content/Intent;
    .restart local v5    # "pm":Landroid/content/pm/PackageManager;
    :cond_0
    new-instance v6, Ljava/lang/Exception;

    const-string v7, "Was not able to restart application, mStartActivity null"

    invoke-direct {v6, v7}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    .end local v3    # "mStartActivity":Landroid/content/Intent;
    .end local v5    # "pm":Landroid/content/pm/PackageManager;
    :catch_0
    move-exception v0

    .line 95
    .local v0, "ex":Ljava/lang/Exception;
    sget-object v6, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->TAG:Ljava/lang/String;

    const-string v7, "Was not able to restart application"

    invoke-static {v6, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 89
    .end local v0    # "ex":Ljava/lang/Exception;
    .restart local v5    # "pm":Landroid/content/pm/PackageManager;
    :cond_1
    :try_start_1
    new-instance v6, Ljava/lang/Exception;

    const-string v7, "Was not able to restart application, PM null"

    invoke-direct {v6, v7}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v6

    .line 92
    .end local v5    # "pm":Landroid/content/pm/PackageManager;
    :cond_2
    new-instance v6, Ljava/lang/Exception;

    const-string v7, "Was not able to restart application, Context null"

    invoke-direct {v6, v7}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 7
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 24
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 25
    const-string v1, "StackTrace unavailable"

    .line 27
    .local v1, "stackTraceString":Ljava/lang/String;
    :try_start_0
    invoke-virtual {p0}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->getIntent()Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v2

    const-string v3, "stack_trace_string"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v1

    .line 32
    :goto_0
    sget v2, Lcom/masteratul/exceptionhandler/R$layout;->default_error_screen:I

    invoke-virtual {p0, v2}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->setContentView(I)V

    .line 33
    sget v2, Lcom/masteratul/exceptionhandler/R$id;->eh_quit_button:I

    invoke-virtual {p0, v2}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    iput-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->quitButton:Landroid/widget/Button;

    .line 34
    sget v2, Lcom/masteratul/exceptionhandler/R$id;->eh_restart_button:I

    invoke-virtual {p0, v2}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    iput-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->relaunchButton:Landroid/widget/Button;

    .line 35
    sget v2, Lcom/masteratul/exceptionhandler/R$id;->eh_show_details_button:I

    invoke-virtual {p0, v2}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    iput-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->showDetailsButton:Landroid/widget/Button;

    .line 36
    sget v2, Lcom/masteratul/exceptionhandler/R$id;->eh_stack_trace_text_view:I

    invoke-virtual {p0, v2}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->stackTraceView:Landroid/widget/TextView;

    .line 37
    iget-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->stackTraceView:Landroid/widget/TextView;

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    iget-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->showDetailsButton:Landroid/widget/Button;

    new-instance v3, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;

    invoke-direct {v3, p0}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;-><init>(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    iget-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->relaunchButton:Landroid/widget/Button;

    new-instance v3, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$2;

    invoke-direct {v3, p0}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$2;-><init>(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    iget-object v2, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->quitButton:Landroid/widget/Button;

    new-instance v3, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$3;

    invoke-direct {v3, p0}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$3;-><init>(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    return-void

    .line 29
    :catch_0
    move-exception v0

    .line 30
    .local v0, "e":Ljava/lang/Exception;
    sget-object v2, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->TAG:Ljava/lang/String;

    const-string v3, "Was not able to get StackTrace: %s"

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v5

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method
