# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 2 annotations • max 6 registers

.class public Lax/a8/h;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/a8/h$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Lcom/box/androidsdk/content/models/BoxObject;",
        ">",
        "Ljava/util/concurrent/FutureTask<",
        "Lcom/box/androidsdk/content/requests/BoxResponse<",
        "TE;>;>;"
    }
.end annotation


# instance fields
.field protected X:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lax/a8/h$b<",
            "TE;>;>;"
        }
    .end annotation
.end field

.field protected final q:Lcom/box/androidsdk/content/requests/BoxRequest;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lcom/box/androidsdk/content/requests/BoxRequest;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TE;>;",
            "Lcom/box/androidsdk/content/requests/BoxRequest;",
            ")V"
        }
    .end annotation

    #@0
    .line 1
    new-instance p1, Lax/a8/h$a;

    .line 2
    #@2
    .line 3
    invoke-direct {p1, p2}, Lax/a8/h$a;-><init>(Lcom/box/androidsdk/content/requests/BoxRequest;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-direct {p0, p1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 7
    .line 8
    #@8
    .line 9
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    #@a
    .line 11
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/a8/h;->X:Ljava/util/ArrayList;

    .line 15
    #@f
    .line 16
    iput-object p2, p0, Lax/a8/h;->q:Lcom/box/androidsdk/content/requests/BoxRequest;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public declared-synchronized a(Lax/a8/h$b;)Lax/a8/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/a8/h$b<",
            "TE;>;)",
            "Lax/a8/h<",
            "TE;>;"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object v0, p0, Lax/a8/h;->X:Ljava/util/ArrayList;

    .line 3
    #@3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    #@6
    .line 7
    monitor-exit p0

    #@7
    .line 8
    return-object p0

    #@8
    .line 9
    :catchall_0
    move-exception p1

    #@9
    .line 10
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@a
    .line 11
    throw p1
.end method

.method public declared-synchronized done()V
    .locals 5

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    const/4 v0, 0x0

    #@2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    check-cast v1, Lcom/box/androidsdk/content/requests/BoxResponse;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    #@8
    .line 9
    move-object v2, v1

    #@9
    .line 10
    move-object v1, v0

    #@a
    .line 11
    goto :goto_1

    #@b
    .line 12
    :catchall_0
    move-exception v0

    #@c
    .line 13
    goto :goto_3

    #@d
    .line 14
    :catch_0
    move-exception v1

    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :catch_1
    move-exception v1

    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :catch_2
    move-exception v1

    #@12
    .line 19
    :goto_0
    move-object v2, v0

    #@13
    .line 20
    :goto_1
    if-eqz v1, :cond_0

    .line 21
    #@15
    .line 22
    :try_start_1
    new-instance v2, Lcom/box/androidsdk/content/requests/BoxResponse;

    .line 23
    #@17
    .line 24
    new-instance v3, Lcom/box/androidsdk/content/BoxException;

    .line 25
    #@19
    .line 26
    const-string v4, "Unable to retrieve response from FutureTask."

    .line 27
    #@1b
    .line 28
    invoke-direct {v3, v4, v1}, Lcom/box/androidsdk/content/BoxException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v1, p0, Lax/a8/h;->q:Lcom/box/androidsdk/content/requests/BoxRequest;

    .line 32
    #@20
    .line 33
    invoke-direct {v2, v0, v3, v1}, Lcom/box/androidsdk/content/requests/BoxResponse;-><init>(Lcom/box/androidsdk/content/models/BoxObject;Ljava/lang/Exception;Lcom/box/androidsdk/content/requests/BoxRequest;)V

    .line 34
    .line 35
    #@23
    .line 36
    :cond_0
    iget-object v0, p0, Lax/a8/h;->X:Ljava/util/ArrayList;

    .line 37
    #@25
    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    #@28
    .line 41
    move-result v1

    #@29
    .line 42
    const/4 v3, 0x0

    #@2a
    .line 43
    :goto_2
    if-ge v3, v1, :cond_1

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v4

    #@30
    .line 49
    add-int/lit8 v3, v3, 0x1

    .line 50
    #@32
    .line 51
    check-cast v4, Lax/a8/h$b;

    .line 52
    #@34
    .line 53
    invoke-interface {v4, v2}, Lax/a8/h$b;->a(Lcom/box/androidsdk/content/requests/BoxResponse;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    #@37
    .line 56
    goto :goto_2

    #@38
    .line 57
    :cond_1
    monitor-exit p0

    #@39
    .line 58
    return-void

    #@3a
    .line 59
    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@3b
    .line 60
    throw v0
.end method
