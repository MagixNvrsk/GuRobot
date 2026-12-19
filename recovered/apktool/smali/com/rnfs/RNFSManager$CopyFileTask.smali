.class Lcom/rnfs/RNFSManager$CopyFileTask;
.super Landroid/os/AsyncTask;
.source "RNFSManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/rnfs/RNFSManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "CopyFileTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask",
        "<",
        "Ljava/lang/String;",
        "Ljava/lang/Void;",
        "Ljava/lang/Exception;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/rnfs/RNFSManager;


# direct methods
.method private constructor <init>(Lcom/rnfs/RNFSManager;)V
    .locals 0

    .prologue
    .line 363
    iput-object p1, p0, Lcom/rnfs/RNFSManager$CopyFileTask;->this$0:Lcom/rnfs/RNFSManager;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/rnfs/RNFSManager;Lcom/rnfs/RNFSManager$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/rnfs/RNFSManager;
    .param p2, "x1"    # Lcom/rnfs/RNFSManager$1;

    .prologue
    .line 363
    invoke-direct {p0, p1}, Lcom/rnfs/RNFSManager$CopyFileTask;-><init>(Lcom/rnfs/RNFSManager;)V

    return-void
.end method


# virtual methods
.method protected varargs doInBackground([Ljava/lang/String;)Ljava/lang/Exception;
    .locals 9
    .param p1, "paths"    # [Ljava/lang/String;

    .prologue
    .line 366
    const/4 v7, 0x0

    :try_start_0
    aget-object v3, p1, v7

    .line 367
    .local v3, "filepath":Ljava/lang/String;
    const/4 v7, 0x1

    aget-object v1, p1, v7

    .line 369
    .local v1, "destPath":Ljava/lang/String;
    iget-object v7, p0, Lcom/rnfs/RNFSManager$CopyFileTask;->this$0:Lcom/rnfs/RNFSManager;

    invoke-static {v7, v3}, Lcom/rnfs/RNFSManager;->access$200(Lcom/rnfs/RNFSManager;Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v4

    .line 370
    .local v4, "in":Ljava/io/InputStream;
    iget-object v7, p0, Lcom/rnfs/RNFSManager$CopyFileTask;->this$0:Lcom/rnfs/RNFSManager;

    const/4 v8, 0x0

    invoke-static {v7, v1, v8}, Lcom/rnfs/RNFSManager;->access$300(Lcom/rnfs/RNFSManager;Ljava/lang/String;Z)Ljava/io/OutputStream;

    move-result-object v6

    .line 372
    .local v6, "out":Ljava/io/OutputStream;
    const/16 v7, 0x400

    new-array v0, v7, [B

    .line 374
    .local v0, "buffer":[B
    :goto_0
    invoke-virtual {v4, v0}, Ljava/io/InputStream;->read([B)I

    move-result v5

    .local v5, "length":I
    if-lez v5, :cond_0

    .line 375
    const/4 v7, 0x0

    invoke-virtual {v6, v0, v7, v5}, Ljava/io/OutputStream;->write([BII)V

    .line 376
    invoke-static {}, Ljava/lang/Thread;->yield()V

    goto :goto_0

    .line 381
    .end local v0    # "buffer":[B
    .end local v1    # "destPath":Ljava/lang/String;
    .end local v3    # "filepath":Ljava/lang/String;
    .end local v4    # "in":Ljava/io/InputStream;
    .end local v5    # "length":I
    .end local v6    # "out":Ljava/io/OutputStream;
    :catch_0
    move-exception v2

    .line 382
    :goto_1
    return-object v2

    .line 378
    .restart local v0    # "buffer":[B
    .restart local v1    # "destPath":Ljava/lang/String;
    .restart local v3    # "filepath":Ljava/lang/String;
    .restart local v4    # "in":Ljava/io/InputStream;
    .restart local v5    # "length":I
    .restart local v6    # "out":Ljava/io/OutputStream;
    :cond_0
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V

    .line 379
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 380
    const/4 v2, 0x0

    goto :goto_1
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 363
    check-cast p1, [Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/rnfs/RNFSManager$CopyFileTask;->doInBackground([Ljava/lang/String;)Ljava/lang/Exception;

    move-result-object v0

    return-object v0
.end method
