.class Lcom/rnfs/Uploader$1;
.super Ljava/lang/Object;
.source "Uploader.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/rnfs/Uploader;->doInBackground([Lcom/rnfs/UploadParams;)Lcom/rnfs/UploadResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/rnfs/Uploader;


# direct methods
.method constructor <init>(Lcom/rnfs/Uploader;)V
    .locals 0
    .param p1, "this$0"    # Lcom/rnfs/Uploader;

    .prologue
    .line 32
    iput-object p1, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 36
    :try_start_0
    iget-object v1, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    iget-object v2, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v2}, Lcom/rnfs/Uploader;->access$000(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadParams;

    move-result-object v2

    iget-object v3, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v3}, Lcom/rnfs/Uploader;->access$100(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadResult;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lcom/rnfs/Uploader;->access$200(Lcom/rnfs/Uploader;Lcom/rnfs/UploadParams;Lcom/rnfs/UploadResult;)V

    .line 37
    iget-object v1, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v1}, Lcom/rnfs/Uploader;->access$000(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadParams;

    move-result-object v1

    iget-object v1, v1, Lcom/rnfs/UploadParams;->onUploadComplete:Lcom/rnfs/UploadParams$onUploadComplete;

    iget-object v2, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v2}, Lcom/rnfs/Uploader;->access$100(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadResult;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/rnfs/UploadParams$onUploadComplete;->onUploadComplete(Lcom/rnfs/UploadResult;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    :goto_0
    return-void

    .line 38
    :catch_0
    move-exception v0

    .line 39
    .local v0, "e":Ljava/lang/Exception;
    iget-object v1, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v1}, Lcom/rnfs/Uploader;->access$100(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadResult;

    move-result-object v1

    iput-object v0, v1, Lcom/rnfs/UploadResult;->exception:Ljava/lang/Exception;

    .line 40
    iget-object v1, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v1}, Lcom/rnfs/Uploader;->access$000(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadParams;

    move-result-object v1

    iget-object v1, v1, Lcom/rnfs/UploadParams;->onUploadComplete:Lcom/rnfs/UploadParams$onUploadComplete;

    iget-object v2, p0, Lcom/rnfs/Uploader$1;->this$0:Lcom/rnfs/Uploader;

    invoke-static {v2}, Lcom/rnfs/Uploader;->access$100(Lcom/rnfs/Uploader;)Lcom/rnfs/UploadResult;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/rnfs/UploadParams$onUploadComplete;->onUploadComplete(Lcom/rnfs/UploadResult;)V

    goto :goto_0
.end method
