# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 5 methods • 2 annotations • max 5 registers

.class public abstract Lax/c0/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# virtual methods
.method public a(Lax/c0/a;Lax/c0/a$d;Lax/c0/a$d;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c0/a<",
            "*>;",
            "Lax/c0/a$d;",
            "Lax/c0/a$d;",
            ")Z"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p1

    #@1
    .line 2
    :try_start_0
    iget-object v0, p1, Lax/c0/a;->X:Lax/c0/a$d;

    .line 3
    #@3
    .line 4
    if-ne v0, p2, :cond_0

    .line 5
    #@5
    .line 6
    iput-object p3, p1, Lax/c0/a;->X:Lax/c0/a$d;

    .line 7
    #@7
    .line 8
    const/4 p2, 0x1

    #@8
    .line 9
    monitor-exit p1

    #@9
    .line 10
    return p2

    #@a
    .line 11
    :catchall_0
    move-exception p2

    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    const/4 p2, 0x0

    #@d
    .line 14
    monitor-exit p1

    #@e
    .line 15
    return p2

    #@f
    .line 16
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@10
    .line 17
    throw p2
.end method

.method public b(Lax/c0/a;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c0/a<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p1

    #@1
    .line 2
    :try_start_0
    iget-object v0, p1, Lax/c0/a;->q:Ljava/lang/Object;

    .line 3
    #@3
    .line 4
    if-ne v0, p2, :cond_0

    .line 5
    #@5
    .line 6
    iput-object p3, p1, Lax/c0/a;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    const/4 p2, 0x1

    #@8
    .line 9
    monitor-exit p1

    #@9
    .line 10
    return p2

    #@a
    .line 11
    :catchall_0
    move-exception p2

    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    const/4 p2, 0x0

    #@d
    .line 14
    monitor-exit p1

    #@e
    .line 15
    return p2

    #@f
    .line 16
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@10
    .line 17
    throw p2
.end method

.method public c(Lax/c0/a;Lax/c0/a$h;Lax/c0/a$h;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c0/a<",
            "*>;",
            "Lax/c0/a$h;",
            "Lax/c0/a$h;",
            ")Z"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p1

    #@1
    .line 2
    :try_start_0
    iget-object v0, p1, Lax/c0/a;->Y:Lax/c0/a$h;

    .line 3
    #@3
    .line 4
    if-ne v0, p2, :cond_0

    .line 5
    #@5
    .line 6
    iput-object p3, p1, Lax/c0/a;->Y:Lax/c0/a$h;

    .line 7
    #@7
    .line 8
    const/4 p2, 0x1

    #@8
    .line 9
    monitor-exit p1

    #@9
    .line 10
    return p2

    #@a
    .line 11
    :catchall_0
    move-exception p2

    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    const/4 p2, 0x0

    #@d
    .line 14
    monitor-exit p1

    #@e
    .line 15
    return p2

    #@f
    .line 16
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@10
    .line 17
    throw p2
.end method

.method public d(Lax/c0/a$h;Lax/c0/a$h;)V
    .locals 0

    #@0
    .line 1
    iput-object p2, p1, Lax/c0/a$h;->b:Lax/c0/a$h;

    .line 2
    #@2
    .line 3
    return-void
.end method

.method public e(Lax/c0/a$h;Ljava/lang/Thread;)V
    .locals 0

    #@0
    .line 1
    iput-object p2, p1, Lax/c0/a$h;->a:Ljava/lang/Thread;

    .line 2
    #@2
    .line 3
    return-void
.end method
