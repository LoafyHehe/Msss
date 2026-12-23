# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 5 methods • 0 annotations • max 8 registers

.class public Lax/b9/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lax/a0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/a0/a<",
            "Lax/g9/g;",
            "Lax/l8/q<",
            "***>;>;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lax/g9/g;",
            ">;"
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
    new-instance v0, Lax/a0/a;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Lax/a0/a;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 10
    #@a
    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/b9/c;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    #@11
    .line 18
    return-void
.end method

.method private c(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lax/g9/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lax/g9/g;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/b9/c;->b:Ljava/util/concurrent/atomic/AtomicReference;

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
    invoke-direct {v0}, Lax/g9/g;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Lax/g9/g;->b(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 18
    .line 19
    #@13
    .line 20
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lax/b9/c;->c(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lax/g9/g;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    iget-object p2, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 6
    #@6
    .line 7
    monitor-enter p2

    #@7
    .line 8
    :try_start_0
    iget-object p3, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 9
    #@9
    .line 10
    invoke-virtual {p3, p1}, Lax/a0/s;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p3

    #@d
    .line 14
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@e
    .line 15
    iget-object p2, p0, Lax/b9/c;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    #@10
    .line 17
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 18
    .line 19
    #@13
    .line 20
    return p3

    #@14
    .line 21
    :catchall_0
    move-exception p1

    #@15
    .line 22
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@16
    .line 23
    throw p1
.end method

.method public b(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lax/l8/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            "TResource:",
            "Ljava/lang/Object;",
            "Transcode:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TData;>;",
            "Ljava/lang/Class<",
            "TTResource;>;",
            "Ljava/lang/Class<",
            "TTranscode;>;)",
            "Lax/l8/q<",
            "TData;TTResource;TTranscode;>;"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lax/b9/c;->c(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lax/g9/g;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    iget-object p2, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 6
    #@6
    .line 7
    monitor-enter p2

    #@7
    .line 8
    :try_start_0
    iget-object p3, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 9
    #@9
    .line 10
    invoke-virtual {p3, p1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p3

    #@d
    .line 14
    check-cast p3, Lax/l8/q;

    .line 15
    #@f
    .line 16
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@10
    .line 17
    iget-object p2, p0, Lax/b9/c;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    #@12
    .line 19
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 20
    .line 21
    #@15
    .line 22
    return-object p3

    #@16
    .line 23
    :catchall_0
    move-exception p1

    #@17
    .line 24
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@18
    .line 25
    throw p1
.end method

.method public d(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Lax/l8/q;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Lax/l8/q<",
            "***>;)V"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    iget-object v1, p0, Lax/b9/c;->a:Lax/a0/a;

    .line 5
    #@5
    .line 6
    new-instance v2, Lax/g9/g;

    .line 7
    #@7
    .line 8
    invoke-direct {v2, p1, p2, p3}, Lax/g9/g;-><init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {v1, v2, p4}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
