# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 7 registers

.class public Lax/b9/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lax/g9/g;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lax/a0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/a0/a<",
            "Lax/g9/g;",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/b9/d;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    #@a
    .line 11
    new-instance v0, Lax/a0/a;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Lax/a0/a;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/b9/d;->b:Lax/a0/a;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/b9/d;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    check-cast v0, Lax/g9/g;

    .line 9
    #@9
    .line 10
    if-nez v0, :cond_0

    .line 11
    #@b
    .line 12
    new-instance v0, Lax/g9/g;

    .line 13
    #@d
    .line 14
    invoke-direct {v0, p1, p2}, Lax/g9/g;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 15
    .line 16
    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :cond_0
    invoke-virtual {v0, p1, p2}, Lax/g9/g;->a(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 19
    .line 20
    #@14
    .line 21
    :goto_0
    iget-object p1, p0, Lax/b9/d;->b:Lax/a0/a;

    .line 22
    #@16
    .line 23
    monitor-enter p1

    #@17
    .line 24
    :try_start_0
    iget-object p2, p0, Lax/b9/d;->b:Lax/a0/a;

    .line 25
    #@19
    .line 26
    invoke-virtual {p2, v0}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object p2

    #@1d
    .line 30
    check-cast p2, Ljava/util/List;

    .line 31
    #@1f
    .line 32
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@20
    .line 33
    iget-object p1, p0, Lax/b9/d;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    #@22
    .line 35
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 36
    .line 37
    #@25
    .line 38
    return-object p2

    #@26
    .line 39
    :catchall_0
    move-exception p2

    #@27
    .line 40
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@28
    .line 41
    throw p2
.end method

.method public b(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/b9/d;->b:Lax/a0/a;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    iget-object v1, p0, Lax/b9/d;->b:Lax/a0/a;

    .line 5
    #@5
    .line 6
    new-instance v2, Lax/g9/g;

    .line 7
    #@7
    .line 8
    invoke-direct {v2, p1, p2}, Lax/g9/g;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {v1, v2, p3}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    monitor-exit v0

    #@e
    .line 15
    return-void

    #@f
    .line 16
    :catchall_0
    move-exception p1

    #@10
    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@11
    .line 18
    throw p1
.end method
