.class Lcom/rnfs/Downloader$1;
.super Ljava/lang/Object;
.source "Downloader.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/rnfs/Downloader;->doInBackground([Lcom/rnfs/DownloadParams;)Lcom/rnfs/DownloadResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/rnfs/Downloader;


# direct methods
.method constructor <init>(Lcom/rnfs/Downloader;)V
    .locals 0
    .param p1, "this$0"    # Lcom/rnfs/Downloader;

    .prologue
    .line 31
    iput-object p1, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 34
    :try_start_0
    iget-object v1, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    iget-object v2, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    invoke-static {v2}, Lcom/rnfs/Downloader;->access$000(Lcom/rnfs/Downloader;)Lcom/rnfs/DownloadParams;

    move-result-object v2

    iget-object v3, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    iget-object v3, v3, Lcom/rnfs/Downloader;->res:Lcom/rnfs/DownloadResult;

    invoke-static {v1, v2, v3}, Lcom/rnfs/Downloader;->access$100(Lcom/rnfs/Downloader;Lcom/rnfs/DownloadParams;Lcom/rnfs/DownloadResult;)V

    .line 35
    iget-object v1, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    invoke-static {v1}, Lcom/rnfs/Downloader;->access$000(Lcom/rnfs/Downloader;)Lcom/rnfs/DownloadParams;

    move-result-object v1

    iget-object v1, v1, Lcom/rnfs/DownloadParams;->onTaskCompleted:Lcom/rnfs/DownloadParams$OnTaskCompleted;

    iget-object v2, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    iget-object v2, v2, Lcom/rnfs/Downloader;->res:Lcom/rnfs/DownloadResult;

    invoke-interface {v1, v2}, Lcom/rnfs/DownloadParams$OnTaskCompleted;->onTaskCompleted(Lcom/rnfs/DownloadResult;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    :goto_0
    return-void

    .line 36
    :catch_0
    move-exception v0

    .line 37
    .local v0, "ex":Ljava/lang/Exception;
    iget-object v1, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    iget-object v1, v1, Lcom/rnfs/Downloader;->res:Lcom/rnfs/DownloadResult;

    iput-object v0, v1, Lcom/rnfs/DownloadResult;->exception:Ljava/lang/Exception;

    .line 38
    iget-object v1, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    invoke-static {v1}, Lcom/rnfs/Downloader;->access$000(Lcom/rnfs/Downloader;)Lcom/rnfs/DownloadParams;

    move-result-object v1

    iget-object v1, v1, Lcom/rnfs/DownloadParams;->onTaskCompleted:Lcom/rnfs/DownloadParams$OnTaskCompleted;

    iget-object v2, p0, Lcom/rnfs/Downloader$1;->this$0:Lcom/rnfs/Downloader;

    iget-object v2, v2, Lcom/rnfs/Downloader;->res:Lcom/rnfs/DownloadResult;

    invoke-interface {v1, v2}, Lcom/rnfs/DownloadParams$OnTaskCompleted;->onTaskCompleted(Lcom/rnfs/DownloadResult;)V

    goto :goto_0
.end method
