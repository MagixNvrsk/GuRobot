.class public Lcom/gurobot/http/Http;
.super Ljava/lang/Object;
.source "Http.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gurobot/http/Http$HttpCallback;
    }
.end annotation


# static fields
.field private static final JSON_TYPE:Lokhttp3/MediaType;

.field public static final READ_TIME:I = 0x5

.field private static final TAG:Ljava/lang/String;

.field public static final TIMEOUT:I = 0x5

.field private static final TLS:Ljava/lang/String; = "TLS"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 24
    const-class v0, Lcom/gurobot/http/Http;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/gurobot/http/Http;->TAG:Ljava/lang/String;

    .line 25
    const-string v0, "application/json; charset=utf-8"

    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    move-result-object v0

    sput-object v0, Lcom/gurobot/http/Http;->JSON_TYPE:Lokhttp3/MediaType;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Ljava/lang/String;
    .locals 1

    .prologue
    .line 22
    sget-object v0, Lcom/gurobot/http/Http;->TAG:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public startRequest(Ljava/lang/String;Ljava/lang/String;Lcom/gurobot/http/Http$HttpCallback;)V
    .locals 12
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "json"    # Ljava/lang/String;
    .param p3, "callback"    # Lcom/gurobot/http/Http$HttpCallback;

    .prologue
    const-wide/16 v10, 0x5

    .line 43
    const/4 v4, 0x0

    .line 45
    .local v4, "sslContext":Ljavax/net/ssl/SSLContext;
    :try_start_0
    const-string v5, "TLS"

    invoke-static {v5}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v4

    .line 46
    const/4 v5, 0x0

    const/4 v6, 0x1

    new-array v6, v6, [Ljavax/net/ssl/TrustManager;

    const/4 v7, 0x0

    new-instance v8, Lcom/gurobot/http/X509TrustManagerImpl;

    invoke-direct {v8}, Lcom/gurobot/http/X509TrustManagerImpl;-><init>()V

    aput-object v8, v6, v7

    new-instance v7, Ljava/security/SecureRandom;

    invoke-direct {v7}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v4, v5, v6, v7}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    :goto_0
    new-instance v5, Lokhttp3/OkHttpClient$Builder;

    invoke-direct {v5}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 51
    invoke-virtual {v5, v10, v11, v6}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v5

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 52
    invoke-virtual {v5, v10, v11, v6}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v5

    .line 53
    invoke-virtual {v4}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v6

    invoke-virtual {v5, v6}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    .line 55
    .local v0, "lBuild":Lokhttp3/OkHttpClient$Builder;
    new-instance v5, Lokhttp3/Request$Builder;

    invoke-direct {v5}, Lokhttp3/Request$Builder;-><init>()V

    .line 56
    invoke-virtual {v5, p1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v5

    sget-object v6, Lcom/gurobot/http/Http;->JSON_TYPE:Lokhttp3/MediaType;

    .line 57
    invoke-static {v6, p2}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    move-result-object v6

    invoke-virtual {v5, v6}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    move-result-object v5

    .line 58
    invoke-virtual {v5}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v3

    .line 59
    .local v3, "request":Lokhttp3/Request;
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v1

    .line 60
    .local v1, "okHttpClient":Lokhttp3/OkHttpClient;
    invoke-virtual {v1, v3}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v5

    new-instance v6, Lcom/gurobot/http/Http$1;

    invoke-direct {v6, p0, p3}, Lcom/gurobot/http/Http$1;-><init>(Lcom/gurobot/http/Http;Lcom/gurobot/http/Http$HttpCallback;)V

    invoke-interface {v5, v6}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    .line 78
    return-void

    .line 47
    .end local v0    # "lBuild":Lokhttp3/OkHttpClient$Builder;
    .end local v1    # "okHttpClient":Lokhttp3/OkHttpClient;
    .end local v3    # "request":Lokhttp3/Request;
    :catch_0
    move-exception v2

    .line 48
    .local v2, "pE":Ljava/lang/Exception;
    invoke-virtual {v2}, Ljava/lang/Exception;->printStackTrace()V

    goto :goto_0
.end method
