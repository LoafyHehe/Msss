# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 5 methods • 1 annotations • max 7 registers

.class public Lax/b9/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/b9/e$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lax/b9/e$a<",
            "**>;>;"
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
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/b9/e;->a:Ljava/util/List;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public declared-synchronized a(Lax/i8/k;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lax/i8/k<",
            "TT;TR;>;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TR;>;)V"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object v0, p0, Lax/b9/e;->a:Ljava/util/List;

    .line 3
    #@3
    .line 4
    new-instance v1, Lax/b9/e$a;

    .line 5
    #@5
    .line 6
    invoke-direct {v1, p2, p3, p1}, Lax/b9/e$a;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lax/i8/k;)V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    #@b
    .line 12
    monitor-exit p0

    #@c
    .line 13
    return-void

    #@d
    .line 14
    :catchall_0
    move-exception p1

    #@e
    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@f
    .line 16
    throw p1
.end method

.method public declared-synchronized b(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TR;>;)",
            "Ljava/util/List<",
            "Lax/i8/k<",
            "TT;TR;>;>;"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    #@3
    .line 4
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v1, p0, Lax/b9/e;->a:Ljava/util/List;

    .line 8
    #@8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    if-eqz v2, :cond_1

    .line 18
    #@12
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v2

    #@16
    .line 23
    check-cast v2, Lax/b9/e$a;

    .line 24
    #@18
    .line 25
    invoke-virtual {v2, p1, p2}, Lax/b9/e$a;->a(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v3

    #@1c
    .line 29
    if-eqz v3, :cond_0

    .line 30
    #@1e
    .line 31
    iget-object v2, v2, Lax/b9/e$a;->c:Lax/i8/k;

    .line 32
    #@20
    .line 33
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :catchall_0
    move-exception p1

    #@25
    .line 38
    goto :goto_1

    #@26
    .line 39
    :cond_1
    monitor-exit p0

    #@27
    .line 40
    return-object v0

    #@28
    .line 41
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@29
    .line 42
    throw p1
.end method

.method public declared-synchronized c(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TR;>;)",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "TR;>;>;"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    #@3
    .line 4
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v1, p0, Lax/b9/e;->a:Ljava/util/List;

    .line 8
    #@8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    if-eqz v2, :cond_1

    .line 18
    #@12
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v2

    #@16
    .line 23
    check-cast v2, Lax/b9/e$a;

    .line 24
    #@18
    .line 25
    invoke-virtual {v2, p1, p2}, Lax/b9/e$a;->a(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v3

    #@1c
    .line 29
    if-eqz v3, :cond_0

    .line 30
    #@1e
    .line 31
    iget-object v2, v2, Lax/b9/e$a;->b:Ljava/lang/Class;

    .line 32
    #@20
    .line 33
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :catchall_0
    move-exception p1

    #@25
    .line 38
    goto :goto_1

    #@26
    .line 39
    :cond_1
    monitor-exit p0

    #@27
    .line 40
    return-object v0

    #@28
    .line 41
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@29
    .line 42
    throw p1
.end method

.method public declared-synchronized d(Lax/i8/k;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lax/i8/k<",
            "TT;TR;>;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TR;>;)V"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object v0, p0, Lax/b9/e;->a:Ljava/util/List;

    .line 3
    #@3
    .line 4
    new-instance v1, Lax/b9/e$a;

    .line 5
    #@5
    .line 6
    invoke-direct {v1, p2, p3, p1}, Lax/b9/e$a;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lax/i8/k;)V

    .line 7
    .line 8
    #@8
    .line 9
    const/4 p1, 0x0

    #@9
    .line 10
    invoke-interface {v0, p1, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    #@c
    .line 13
    monitor-exit p0

    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catchall_0
    move-exception p1

    #@f
    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@10
    .line 17
    throw p1
.end method
