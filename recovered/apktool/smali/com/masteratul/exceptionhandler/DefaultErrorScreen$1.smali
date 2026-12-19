.class Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;
.super Ljava/lang/Object;
.source "DefaultErrorScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;


# direct methods
.method constructor <init>(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)V
    .locals 0
    .param p1, "this$0"    # Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    .prologue
    .line 39
    iput-object p1, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;->this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 42
    iget-object v1, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;->this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    invoke-static {v1}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->access$000(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/TextView;->getVisibility()I

    move-result v0

    .line 43
    .local v0, "stackTraceViewVisibility":I
    if-nez v0, :cond_0

    .line 44
    iget-object v1, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;->this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    invoke-static {v1}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->access$000(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/TextView;

    move-result-object v1

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 45
    iget-object v1, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;->this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    invoke-static {v1}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->access$100(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/Button;

    move-result-object v1

    const-string v2, "SHOW DETAILS"

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 50
    :goto_0
    return-void

    .line 47
    :cond_0
    iget-object v1, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;->this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    invoke-static {v1}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->access$000(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/TextView;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 48
    iget-object v1, p0, Lcom/masteratul/exceptionhandler/DefaultErrorScreen$1;->this$0:Lcom/masteratul/exceptionhandler/DefaultErrorScreen;

    invoke-static {v1}, Lcom/masteratul/exceptionhandler/DefaultErrorScreen;->access$100(Lcom/masteratul/exceptionhandler/DefaultErrorScreen;)Landroid/widget/Button;

    move-result-object v1

    const-string v2, "HIDE DETAILS"

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0
.end method
