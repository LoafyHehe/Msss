# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 1 annotations • max 6 registers

.class public Lax/b9/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/b9/f$a;
    }
.end annotation


# instance fields
.field final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lax/b9/f$a<",
            "*>;>;"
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
    iput-object v0, p0, Lax/b9/f;->a:Ljava/util/List;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public declared-synchronized a(Ljava/lang/Class;Lax/i8/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TZ;>;",
            "Lax/i8/l<",
            "TZ;>;)V"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object v0, p0, Lax/b9/f;->a:Ljava/util/List;

    .line 3
    #@3
    .line 4
    new-instance v1, Lax/b9/f$a;

    .line 5
    #@5
    .line 6
    invoke-direct {v1, p1, p2}, Lax/b9/f$a;-><init>(Ljava/lang/Class;Lax/i8/l;)V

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

.method public declared-synchronized b(Ljava/lang/Class;)Lax/i8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TZ;>;)",
            "Lax/i8/l<",
            "TZ;>;"
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object v0, p0, Lax/b9/f;->a:Ljava/util/List;

    .line 3
    #@3
    .line 4
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v0

    #@7
    .line 8
    const/4 v1, 0x0

    #@8
    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    #@a
    .line 11
    iget-object v2, p0, Lax/b9/f;->a:Ljava/util/List;

    .line 12
    #@c
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v2

    #@10
    .line 17
    check-cast v2, Lax/b9/f$a;

    .line 18
    #@12
    .line 19
    invoke-virtual {v2, p1}, Lax/b9/f$a;->a(Ljava/lang/Class;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v3

    #@16
    .line 23
    if-eqz v3, :cond_0

    .line 24
    #@18
    .line 25
    iget-object p1, v2, Lax/b9/f$a;->b:Lax/i8/l;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    #@1a
    .line 27
    monitor-exit p0

    #@1b
    .line 28
    return-object p1

    #@1c
    .line 29
    :catchall_0
    move-exception p1

    #@1d
    .line 30
    goto :goto_1

    #@1e
    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_1
    monitor-exit p0

    #@22
    .line 35
    const/4 p1, 0x0

    #@23
    .line 36
    return-object p1

    #@24
    .line 37
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@25
    .line 38
    throw p1
.end method
