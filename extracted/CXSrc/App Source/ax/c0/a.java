# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 19 methods • 2 annotations • max 22 registers

.class public abstract Lax/c0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/rf/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c0/a$g;,
        Lax/c0/a$e;,
        Lax/c0/a$a;,
        Lax/c0/a$f;,
        Lax/c0/a$b;,
        Lax/c0/a$c;,
        Lax/c0/a$d;,
        Lax/c0/a$h;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lax/rf/e<",
        "TV;>;"
    }
.end annotation


# static fields
.field public static final Z:Z

.field public static final n0:Ljava/util/logging/Logger;

.field public static final o0:Lax/c0/a$a;

.field public static final p0:Ljava/lang/Object;


# instance fields
.field public volatile X:Lax/c0/a$d;

.field public volatile Y:Lax/c0/a$h;

.field public volatile q:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    #@0
    .line 1
    const-string v0, "guava.concurrent.generate_cancellation_cause"

    .line 2
    #@2
    .line 3
    const-string v1, "false"

    .line 4
    #@4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    sput-boolean v0, Lax/c0/a;->Z:Z

    .line 14
    #@e
    .line 15
    const-class v0, Lax/c0/a;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1

    #@18
    .line 25
    sput-object v1, Lax/c0/a;->n0:Ljava/util/logging/Logger;

    .line 26
    #@1a
    .line 27
    :try_start_0
    new-instance v2, Lax/c0/a$e;

    .line 28
    #@1c
    .line 29
    const-class v1, Lax/c0/a$h;

    .line 30
    #@1e
    .line 31
    const-class v3, Ljava/lang/Thread;

    .line 32
    #@20
    .line 33
    const-string v4, "a"

    .line 34
    #@22
    .line 35
    invoke-static {v1, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v3

    #@26
    .line 39
    const-string v4, "b"

    .line 40
    #@28
    .line 41
    invoke-static {v1, v1, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v4

    #@2c
    .line 45
    const-string v5, "Y"

    .line 46
    #@2e
    .line 47
    invoke-static {v0, v1, v5}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v5

    #@32
    .line 51
    const-class v1, Lax/c0/a$d;

    .line 52
    #@34
    .line 53
    const-string v6, "X"

    .line 54
    #@36
    .line 55
    invoke-static {v0, v1, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v6

    #@3a
    .line 59
    const-class v1, Ljava/lang/Object;

    .line 60
    #@3c
    .line 61
    const-string v7, "q"

    .line 62
    #@3e
    .line 63
    invoke-static {v0, v1, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v7

    #@42
    .line 67
    invoke-direct/range {v2 .. v7}, Lax/c0/a$e;-><init>(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    #@45
    .line 70
    const/4 v0, 0x0

    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :catchall_0
    move-exception v0

    #@48
    .line 73
    new-instance v2, Lax/c0/a$g;

    .line 74
    #@4a
    .line 75
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    #@4d
    .line 78
    :goto_0
    sput-object v2, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 79
    #@4f
    .line 80
    if-eqz v0, :cond_0

    .line 81
    #@51
    .line 82
    sget-object v1, Lax/c0/a;->n0:Ljava/util/logging/Logger;

    .line 83
    #@53
    .line 84
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 85
    #@55
    .line 86
    const-string v3, "SafeAtomicHelper is broken!"

    .line 87
    #@57
    .line 88
    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    #@5a
    .line 91
    :cond_0
    new-instance v0, Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 94
    .line 95
    #@5f
    .line 96
    sput-object v0, Lax/c0/a;->p0:Ljava/lang/Object;

    .line 97
    #@61
    .line 98
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method

.method public static h(Lax/c0/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c0/a<",
            "*>;)V"
        }
    .end annotation

    #@0
    .line 1
    :cond_0
    iget-object v0, p0, Lax/c0/a;->Y:Lax/c0/a$h;

    .line 2
    #@2
    .line 3
    sget-object v1, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 4
    #@4
    .line 5
    sget-object v2, Lax/c0/a$h;->c:Lax/c0/a$h;

    .line 6
    #@6
    .line 7
    invoke-virtual {v1, p0, v0, v2}, Lax/c0/a$a;->c(Lax/c0/a;Lax/c0/a$h;Lax/c0/a$h;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_0

    .line 12
    #@c
    .line 13
    :goto_0
    const/4 v1, 0x0

    #@d
    .line 14
    if-eqz v0, :cond_2

    .line 15
    #@f
    .line 16
    iget-object v2, v0, Lax/c0/a$h;->a:Ljava/lang/Thread;

    .line 17
    #@11
    .line 18
    if-eqz v2, :cond_1

    .line 19
    #@13
    .line 20
    iput-object v1, v0, Lax/c0/a$h;->a:Ljava/lang/Thread;

    .line 21
    #@15
    .line 22
    invoke-static {v2}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 23
    .line 24
    #@18
    .line 25
    :cond_1
    iget-object v0, v0, Lax/c0/a$h;->b:Lax/c0/a$h;

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_2
    invoke-virtual {p0}, Lax/c0/a;->g()V

    .line 29
    .line 30
    #@1e
    .line 31
    :cond_3
    iget-object v0, p0, Lax/c0/a;->X:Lax/c0/a$d;

    .line 32
    #@20
    .line 33
    sget-object v2, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 34
    #@22
    .line 35
    sget-object v3, Lax/c0/a$d;->d:Lax/c0/a$d;

    .line 36
    #@24
    .line 37
    invoke-virtual {v2, p0, v0, v3}, Lax/c0/a$a;->a(Lax/c0/a;Lax/c0/a$d;Lax/c0/a$d;)Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result v2

    #@28
    .line 41
    if-eqz v2, :cond_3

    .line 42
    #@2a
    .line 43
    move-object p0, v1

    #@2b
    .line 44
    :goto_1
    if-eqz v0, :cond_4

    .line 45
    #@2d
    .line 46
    iget-object v2, v0, Lax/c0/a$d;->c:Lax/c0/a$d;

    .line 47
    #@2f
    .line 48
    iput-object p0, v0, Lax/c0/a$d;->c:Lax/c0/a$d;

    .line 49
    #@31
    .line 50
    move-object p0, v0

    #@32
    .line 51
    move-object v0, v2

    #@33
    .line 52
    goto :goto_1

    #@34
    .line 53
    :cond_4
    :goto_2
    if-eqz p0, :cond_6

    .line 54
    #@36
    .line 55
    iget-object v0, p0, Lax/c0/a$d;->c:Lax/c0/a$d;

    .line 56
    #@38
    .line 57
    iget-object v2, p0, Lax/c0/a$d;->a:Ljava/lang/Runnable;

    .line 58
    #@3a
    .line 59
    instance-of v3, v2, Lax/c0/a$f;

    .line 60
    #@3c
    .line 61
    if-nez v3, :cond_5

    .line 62
    #@3e
    .line 63
    iget-object p0, p0, Lax/c0/a$d;->b:Ljava/util/concurrent/Executor;

    .line 64
    #@40
    .line 65
    invoke-static {v2, p0}, Lax/c0/a;->i(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 66
    .line 67
    #@43
    .line 68
    move-object p0, v0

    #@44
    .line 69
    goto :goto_2

    #@45
    .line 70
    :cond_5
    throw v1

    #@46
    .line 71
    :cond_6
    return-void
.end method

.method public static i(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 4

    #@0
    .line 1
    :try_start_0
    invoke-interface {p1, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    #@3
    .line 4
    return-void

    #@4
    .line 5
    :catch_0
    move-exception v0

    #@5
    .line 6
    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 7
    #@7
    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    #@9
    .line 10
    const-string v3, "RuntimeException while executing runnable "

    .line 11
    #@b
    .line 12
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    const-string p0, " with executor "

    .line 19
    #@13
    .line 20
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    #@16
    .line 23
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object p0

    #@1d
    .line 30
    sget-object p1, Lax/c0/a;->n0:Ljava/util/logging/Logger;

    .line 31
    #@1f
    .line 32
    invoke-virtual {p1, v1, p0, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    #@22
    .line 35
    return-void
.end method

.method public static j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    #@0
    .line 1
    instance-of v0, p0, Lax/c0/a$b;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_2

    .line 4
    #@4
    .line 5
    instance-of v0, p0, Lax/c0/a$c;

    .line 6
    #@6
    .line 7
    if-nez v0, :cond_1

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/c0/a;->p0:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    #@c
    .line 13
    const/4 p0, 0x0

    #@d
    .line 14
    :cond_0
    return-object p0

    #@e
    .line 15
    :cond_1
    new-instance v0, Ljava/util/concurrent/ExecutionException;

    .line 16
    #@10
    .line 17
    check-cast p0, Lax/c0/a$c;

    .line 18
    #@12
    .line 19
    iget-object p0, p0, Lax/c0/a$c;->a:Ljava/lang/Throwable;

    .line 20
    #@14
    .line 21
    invoke-direct {v0, p0}, Ljava/util/concurrent/ExecutionException;-><init>(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    #@17
    .line 24
    throw v0

    #@18
    .line 25
    :cond_2
    check-cast p0, Lax/c0/a$b;

    .line 26
    #@1a
    .line 27
    iget-object p0, p0, Lax/c0/a$b;->b:Ljava/lang/Throwable;

    .line 28
    #@1c
    .line 29
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 30
    #@1e
    .line 31
    const-string v1, "Task was cancelled."

    .line 32
    #@20
    .line 33
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 37
    .line 38
    #@26
    .line 39
    throw v0
.end method

.method public static k(Lax/c0/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lax/c0/a;->get()Ljava/lang/Object;

    .line 3
    .line 4
    #@4
    .line 5
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 13
    .line 14
    #@e
    .line 15
    :cond_0
    return-object p0

    #@f
    .line 16
    :catchall_0
    move-exception p0

    #@10
    .line 17
    if-eqz v0, :cond_1

    .line 18
    #@12
    .line 19
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 24
    .line 25
    #@19
    .line 26
    :cond_1
    throw p0

    #@1a
    .line 27
    :catch_0
    const/4 v0, 0x1

    #@1b
    .line 28
    goto :goto_0
.end method


# virtual methods
.method public final c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 4

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/c0/a;->X:Lax/c0/a$d;

    .line 8
    #@8
    .line 9
    sget-object v1, Lax/c0/a$d;->d:Lax/c0/a$d;

    .line 10
    #@a
    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    #@c
    .line 13
    new-instance v2, Lax/c0/a$d;

    .line 14
    #@e
    .line 15
    invoke-direct {v2, p1, p2}, Lax/c0/a$d;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 16
    .line 17
    #@11
    .line 18
    :cond_0
    iput-object v0, v2, Lax/c0/a$d;->c:Lax/c0/a$d;

    .line 19
    #@13
    .line 20
    sget-object v3, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 21
    #@15
    .line 22
    invoke-virtual {v3, p0, v0, v2}, Lax/c0/a$a;->a(Lax/c0/a;Lax/c0/a$d;Lax/c0/a$d;)Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v0

    #@19
    .line 26
    if-eqz v0, :cond_1

    .line 27
    #@1b
    .line 28
    return-void

    #@1c
    .line 29
    :cond_1
    iget-object v0, p0, Lax/c0/a;->X:Lax/c0/a$d;

    .line 30
    #@1e
    .line 31
    if-ne v0, v1, :cond_0

    .line 32
    #@20
    .line 33
    :cond_2
    invoke-static {p1, p2}, Lax/c0/a;->i(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 34
    .line 35
    #@23
    .line 36
    return-void
.end method

.method public final cancel(Z)Z
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    if-nez v0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v3, 0x1

    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    const/4 v3, 0x0

    #@9
    .line 10
    :goto_0
    instance-of v4, v0, Lax/c0/a$f;

    .line 11
    #@b
    .line 12
    or-int/2addr v3, v4

    #@c
    .line 13
    if-eqz v3, :cond_6

    .line 14
    #@e
    .line 15
    sget-boolean v3, Lax/c0/a;->Z:Z

    .line 16
    #@10
    .line 17
    if-eqz v3, :cond_1

    .line 18
    #@12
    .line 19
    new-instance v3, Lax/c0/a$b;

    .line 20
    #@14
    .line 21
    new-instance v4, Ljava/util/concurrent/CancellationException;

    .line 22
    #@16
    .line 23
    const-string v5, "Future.cancel() was called."

    .line 24
    #@18
    .line 25
    invoke-direct {v4, v5}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-direct {v3, p1, v4}, Lax/c0/a$b;-><init>(ZLjava/lang/Throwable;)V

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_1
    if-eqz p1, :cond_2

    .line 33
    #@21
    .line 34
    sget-object v3, Lax/c0/a$b;->c:Lax/c0/a$b;

    .line 35
    #@23
    .line 36
    goto :goto_1

    #@24
    .line 37
    :cond_2
    sget-object v3, Lax/c0/a$b;->d:Lax/c0/a$b;

    .line 38
    #@26
    .line 39
    :cond_3
    :goto_1
    sget-object p1, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 40
    #@28
    .line 41
    invoke-virtual {p1, p0, v0, v3}, Lax/c0/a$a;->b(Lax/c0/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result p1

    #@2c
    .line 45
    if-eqz p1, :cond_5

    .line 46
    #@2e
    .line 47
    invoke-static {p0}, Lax/c0/a;->h(Lax/c0/a;)V

    .line 48
    .line 49
    #@31
    .line 50
    instance-of p1, v0, Lax/c0/a$f;

    .line 51
    #@33
    .line 52
    if-nez p1, :cond_4

    .line 53
    #@35
    .line 54
    return v1

    #@36
    .line 55
    :cond_4
    const/4 p1, 0x0

    #@37
    .line 56
    throw p1

    #@38
    .line 57
    :cond_5
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 58
    #@3a
    .line 59
    instance-of p1, v0, Lax/c0/a$f;

    .line 60
    #@3c
    .line 61
    if-nez p1, :cond_3

    .line 62
    #@3e
    .line 63
    :cond_6
    return v2
.end method

.method public final f(Ljava/lang/StringBuilder;)V
    .locals 3

    #@0
    .line 1
    const-string v0, "]"

    .line 2
    #@2
    .line 3
    :try_start_0
    invoke-static {p0}, Lax/c0/a;->k(Lax/c0/a;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    const-string v2, "SUCCESS, result=["

    .line 8
    #@8
    .line 9
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    #@b
    .line 12
    if-ne v1, p0, :cond_0

    .line 13
    #@d
    .line 14
    const-string v1, "this future"

    .line 15
    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    #@1a
    .line 27
    return-void

    #@1b
    .line 28
    :catch_0
    move-exception v0

    #@1c
    .line 29
    goto :goto_1

    #@1d
    .line 30
    :catch_1
    move-exception v1

    #@1e
    .line 31
    goto :goto_2

    #@1f
    .line 32
    :goto_1
    const-string v1, "UNKNOWN, cause=["

    .line 33
    #@21
    .line 34
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    #@24
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    #@2b
    .line 44
    const-string v0, " thrown from get()]"

    .line 45
    #@2d
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    #@30
    .line 49
    goto :goto_3

    #@31
    .line 50
    :catch_2
    const-string v0, "CANCELLED"

    .line 51
    #@33
    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    #@36
    .line 55
    goto :goto_3

    #@37
    .line 56
    :goto_2
    const-string v2, "FAILURE, cause=["

    .line 57
    #@39
    .line 58
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    #@3c
    .line 61
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v1

    #@40
    .line 65
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    #@43
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    #@46
    .line 71
    :goto_3
    return-void
.end method

.method public g()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final get()Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    #@0
    .line 356
    sget-object v0, Lax/c0/a$h;->c:Lax/c0/a$h;

    #@2
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    #@5
    move-result v1

    #@6
    if-nez v1, :cond_8

    #@8
    .line 357
    iget-object v1, p0, Lax/c0/a;->q:Ljava/lang/Object;

    #@a
    const/4 v2, 0x0

    #@b
    const/4 v3, 0x1

    #@c
    if-eqz v1, :cond_0

    #@e
    const/4 v4, 0x1

    #@f
    goto :goto_0

    #@10
    :cond_0
    const/4 v4, 0x0

    #@11
    .line 358
    :goto_0
    instance-of v5, v1, Lax/c0/a$f;

    #@13
    xor-int/2addr v5, v3

    #@14
    and-int/2addr v4, v5

    #@15
    if-eqz v4, :cond_1

    #@17
    .line 359
    invoke-static {v1}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    #@1a
    move-result-object v0

    #@1b
    return-object v0

    #@1c
    .line 360
    :cond_1
    iget-object v1, p0, Lax/c0/a;->Y:Lax/c0/a$h;

    #@1e
    if-eq v1, v0, :cond_7

    #@20
    .line 361
    new-instance v4, Lax/c0/a$h;

    #@22
    invoke-direct {v4}, Lax/c0/a$h;-><init>()V

    #@25
    .line 362
    :cond_2
    sget-object v5, Lax/c0/a;->o0:Lax/c0/a$a;

    #@27
    invoke-virtual {v5, v4, v1}, Lax/c0/a$a;->d(Lax/c0/a$h;Lax/c0/a$h;)V

    #@2a
    .line 363
    invoke-virtual {v5, p0, v1, v4}, Lax/c0/a$a;->c(Lax/c0/a;Lax/c0/a$h;Lax/c0/a$h;)Z

    #@2d
    move-result v1

    #@2e
    if-eqz v1, :cond_6

    #@30
    .line 364
    :cond_3
    invoke-static {p0}, Ljava/util/concurrent/locks/LockSupport;->park(Ljava/lang/Object;)V

    #@33
    .line 365
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    #@36
    move-result v0

    #@37
    if-nez v0, :cond_5

    #@39
    .line 366
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    #@3b
    if-eqz v0, :cond_4

    #@3d
    const/4 v1, 0x1

    #@3e
    goto :goto_1

    #@3f
    :cond_4
    const/4 v1, 0x0

    #@40
    .line 367
    :goto_1
    instance-of v5, v0, Lax/c0/a$f;

    #@42
    xor-int/2addr v5, v3

    #@43
    and-int/2addr v1, v5

    #@44
    if-eqz v1, :cond_3

    #@46
    .line 368
    invoke-static {v0}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    #@49
    move-result-object v0

    #@4a
    return-object v0

    #@4b
    .line 369
    :cond_5
    invoke-virtual {p0, v4}, Lax/c0/a;->n(Lax/c0/a$h;)V

    #@4e
    .line 370
    new-instance v0, Ljava/lang/InterruptedException;

    #@50
    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    #@53
    throw v0

    #@54
    .line 371
    :cond_6
    iget-object v1, p0, Lax/c0/a;->Y:Lax/c0/a$h;

    #@56
    if-ne v1, v0, :cond_2

    #@58
    .line 372
    :cond_7
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    #@5a
    invoke-static {v0}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    #@5d
    move-result-object v0

    #@5e
    return-object v0

    #@5f
    .line 373
    :cond_8
    new-instance v0, Ljava/lang/InterruptedException;

    #@61
    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    #@64
    throw v0
.end method

.method public final get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/TimeoutException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v3, p3

    .line 6
    #@6
    .line 7
    sget-object v4, Lax/c0/a$h;->c:Lax/c0/a$h;

    .line 8
    #@8
    .line 9
    invoke-virtual {v3, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 10
    .line 11
    #@b
    .line 12
    move-result-wide v5

    #@c
    .line 13
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v7

    #@10
    .line 17
    if-nez v7, :cond_16

    .line 18
    #@12
    .line 19
    iget-object v7, v0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    const/4 v9, 0x1

    #@15
    .line 22
    if-eqz v7, :cond_0

    .line 23
    #@17
    .line 24
    const/4 v10, 0x1

    #@18
    .line 25
    goto :goto_0

    #@19
    .line 26
    :cond_0
    const/4 v10, 0x0

    #@1a
    .line 27
    :goto_0
    instance-of v11, v7, Lax/c0/a$f;

    .line 28
    #@1c
    .line 29
    xor-int/2addr v11, v9

    #@1d
    .line 30
    and-int/2addr v10, v11

    #@1e
    .line 31
    if-eqz v10, :cond_1

    .line 32
    #@20
    .line 33
    invoke-static {v7}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v1

    #@24
    .line 37
    return-object v1

    #@25
    .line 38
    :cond_1
    const-wide/16 v10, 0x0

    .line 39
    #@27
    .line 40
    cmp-long v7, v5, v10

    .line 41
    #@29
    .line 42
    if-lez v7, :cond_2

    .line 43
    #@2b
    .line 44
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-wide v12

    #@2f
    .line 48
    add-long/2addr v12, v5

    #@30
    .line 49
    goto :goto_1

    #@31
    .line 50
    :cond_2
    move-wide v12, v10

    #@32
    .line 51
    :goto_1
    const-wide/16 v14, 0x3e8

    .line 52
    #@34
    .line 53
    cmp-long v7, v5, v14

    .line 54
    #@36
    .line 55
    if-ltz v7, :cond_a

    .line 56
    #@38
    .line 57
    iget-object v7, v0, Lax/c0/a;->Y:Lax/c0/a$h;

    .line 58
    #@3a
    .line 59
    if-eq v7, v4, :cond_9

    .line 60
    #@3c
    .line 61
    new-instance v8, Lax/c0/a$h;

    .line 62
    #@3e
    .line 63
    invoke-direct {v8}, Lax/c0/a$h;-><init>()V

    .line 64
    .line 65
    #@41
    .line 66
    const/16 v17, 0x1

    .line 67
    #@43
    .line 68
    :cond_3
    sget-object v9, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 69
    #@45
    .line 70
    invoke-virtual {v9, v8, v7}, Lax/c0/a$a;->d(Lax/c0/a$h;Lax/c0/a$h;)V

    .line 71
    .line 72
    #@48
    .line 73
    invoke-virtual {v9, v0, v7, v8}, Lax/c0/a$a;->c(Lax/c0/a;Lax/c0/a$h;Lax/c0/a$h;)Z

    .line 74
    .line 75
    #@4b
    .line 76
    move-result v7

    #@4c
    .line 77
    if-eqz v7, :cond_8

    .line 78
    #@4e
    .line 79
    :goto_2
    invoke-static {v0, v5, v6}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V

    .line 80
    .line 81
    #@51
    .line 82
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 83
    .line 84
    #@54
    .line 85
    move-result v4

    #@55
    .line 86
    if-nez v4, :cond_7

    .line 87
    #@57
    .line 88
    iget-object v4, v0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 89
    #@59
    .line 90
    if-eqz v4, :cond_4

    .line 91
    #@5b
    .line 92
    const/4 v5, 0x1

    #@5c
    .line 93
    goto :goto_3

    #@5d
    .line 94
    :cond_4
    const/4 v5, 0x0

    #@5e
    .line 95
    :goto_3
    instance-of v6, v4, Lax/c0/a$f;

    .line 96
    #@60
    .line 97
    xor-int/lit8 v6, v6, 0x1

    .line 98
    #@62
    .line 99
    and-int/2addr v5, v6

    #@63
    .line 100
    if-eqz v5, :cond_5

    .line 101
    #@65
    .line 102
    invoke-static {v4}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v1

    #@69
    .line 106
    return-object v1

    #@6a
    .line 107
    :cond_5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-wide v4

    #@6e
    .line 111
    sub-long v4, v12, v4

    .line 112
    #@70
    .line 113
    cmp-long v6, v4, v14

    .line 114
    #@72
    .line 115
    if-gez v6, :cond_6

    .line 116
    #@74
    .line 117
    invoke-virtual {v0, v8}, Lax/c0/a;->n(Lax/c0/a$h;)V

    .line 118
    .line 119
    #@77
    .line 120
    :goto_4
    move-wide v5, v4

    #@78
    .line 121
    goto :goto_5

    #@79
    .line 122
    :cond_6
    move-wide v5, v4

    #@7a
    .line 123
    goto :goto_2

    #@7b
    .line 124
    :cond_7
    invoke-virtual {v0, v8}, Lax/c0/a;->n(Lax/c0/a$h;)V

    .line 125
    .line 126
    #@7e
    .line 127
    new-instance v1, Ljava/lang/InterruptedException;

    .line 128
    #@80
    .line 129
    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    .line 130
    .line 131
    #@83
    .line 132
    throw v1

    #@84
    .line 133
    :cond_8
    iget-object v7, v0, Lax/c0/a;->Y:Lax/c0/a$h;

    .line 134
    #@86
    .line 135
    if-ne v7, v4, :cond_3

    .line 136
    #@88
    .line 137
    :cond_9
    iget-object v1, v0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 138
    #@8a
    .line 139
    invoke-static {v1}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object v1

    #@8e
    .line 143
    return-object v1

    #@8f
    .line 144
    :cond_a
    const/16 v17, 0x1

    .line 145
    #@91
    .line 146
    :goto_5
    cmp-long v4, v5, v10

    .line 147
    #@93
    .line 148
    if-lez v4, :cond_e

    .line 149
    #@95
    .line 150
    iget-object v4, v0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 151
    #@97
    .line 152
    if-eqz v4, :cond_b

    .line 153
    #@99
    .line 154
    const/4 v5, 0x1

    #@9a
    .line 155
    goto :goto_6

    #@9b
    .line 156
    :cond_b
    const/4 v5, 0x0

    #@9c
    .line 157
    :goto_6
    instance-of v6, v4, Lax/c0/a$f;

    .line 158
    #@9e
    .line 159
    xor-int/lit8 v6, v6, 0x1

    .line 160
    #@a0
    .line 161
    and-int/2addr v5, v6

    #@a1
    .line 162
    if-eqz v5, :cond_c

    .line 163
    #@a3
    .line 164
    invoke-static {v4}, Lax/c0/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    #@a6
    .line 167
    move-result-object v1

    #@a7
    .line 168
    return-object v1

    #@a8
    .line 169
    :cond_c
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 170
    .line 171
    #@ab
    .line 172
    move-result v4

    #@ac
    .line 173
    if-nez v4, :cond_d

    .line 174
    #@ae
    .line 175
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-wide v4

    #@b2
    .line 179
    sub-long v4, v12, v4

    .line 180
    #@b4
    .line 181
    goto :goto_4

    #@b5
    .line 182
    :cond_d
    new-instance v1, Ljava/lang/InterruptedException;

    .line 183
    #@b7
    .line 184
    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    .line 185
    .line 186
    #@ba
    .line 187
    throw v1

    #@bb
    .line 188
    :cond_e
    invoke-virtual {v0}, Lax/c0/a;->toString()Ljava/lang/String;

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object v4

    #@bf
    .line 192
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 193
    .line 194
    #@c2
    .line 195
    move-result-object v7

    #@c3
    .line 196
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 197
    #@c5
    .line 198
    invoke-virtual {v7, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v7

    #@c9
    .line 202
    const-string v9, "Waited "

    .line 203
    #@cb
    .line 204
    const-string v12, " "

    .line 205
    #@cd
    .line 206
    invoke-static {v1, v2, v9, v12}, Lax/a5/i;->h(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v1

    #@d1
    .line 210
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    #@d4
    .line 213
    move-result-object v2

    #@d5
    .line 214
    invoke-virtual {v2, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 215
    .line 216
    #@d8
    .line 217
    move-result-object v2

    #@d9
    .line 218
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    #@dc
    .line 221
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    #@df
    .line 224
    move-result-object v1

    #@e0
    .line 225
    add-long v8, v5, v14

    .line 226
    #@e2
    .line 227
    cmp-long v2, v8, v10

    .line 228
    #@e4
    .line 229
    if-gez v2, :cond_14

    .line 230
    #@e6
    .line 231
    const-string v2, " (plus "

    .line 232
    #@e8
    .line 233
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    #@eb
    .line 236
    move-result-object v1

    #@ec
    .line 237
    neg-long v5, v5

    #@ed
    .line 238
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 239
    #@ef
    .line 240
    invoke-virtual {v3, v5, v6, v2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 241
    .line 242
    #@f2
    .line 243
    move-result-wide v8

    #@f3
    .line 244
    invoke-virtual {v3, v8, v9}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 245
    .line 246
    #@f6
    .line 247
    move-result-wide v2

    #@f7
    .line 248
    sub-long/2addr v5, v2

    #@f8
    .line 249
    cmp-long v2, v8, v10

    .line 250
    #@fa
    .line 251
    if-eqz v2, :cond_10

    .line 252
    #@fc
    .line 253
    cmp-long v3, v5, v14

    .line 254
    #@fe
    .line 255
    if-lez v3, :cond_f

    .line 256
    #@100
    .line 257
    goto :goto_7

    #@101
    .line 258
    :cond_f
    const/16 v16, 0x0

    .line 259
    #@103
    .line 260
    goto :goto_8

    #@104
    .line 261
    :cond_10
    :goto_7
    const/16 v16, 0x1

    .line 262
    #@106
    .line 263
    :goto_8
    if-lez v2, :cond_12

    .line 264
    #@108
    .line 265
    new-instance v2, Ljava/lang/StringBuilder;

    .line 266
    #@10a
    .line 267
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    #@10d
    .line 270
    invoke-virtual {v2, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    #@110
    .line 273
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    #@113
    .line 276
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    #@116
    .line 279
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    #@119
    .line 282
    move-result-object v1

    #@11a
    .line 283
    if-eqz v16, :cond_11

    .line 284
    #@11c
    .line 285
    const-string v2, ","

    .line 286
    #@11e
    .line 287
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    #@121
    .line 290
    move-result-object v1

    #@122
    .line 291
    :cond_11
    invoke-virtual {v1, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 292
    .line 293
    #@125
    .line 294
    move-result-object v1

    #@126
    .line 295
    :cond_12
    if-eqz v16, :cond_13

    .line 296
    #@128
    .line 297
    new-instance v2, Ljava/lang/StringBuilder;

    .line 298
    #@12a
    .line 299
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    #@12d
    .line 302
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    #@130
    .line 305
    const-string v1, " nanoseconds "

    .line 306
    #@132
    .line 307
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    #@135
    .line 310
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    #@138
    .line 313
    move-result-object v1

    #@139
    .line 314
    :cond_13
    const-string v2, "delay)"

    .line 315
    #@13b
    .line 316
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    #@13e
    .line 319
    move-result-object v1

    #@13f
    .line 320
    :cond_14
    invoke-virtual {v0}, Lax/c0/a;->isDone()Z

    .line 321
    .line 322
    #@142
    .line 323
    move-result v2

    #@143
    .line 324
    if-eqz v2, :cond_15

    .line 325
    #@145
    .line 326
    new-instance v2, Ljava/util/concurrent/TimeoutException;

    .line 327
    #@147
    .line 328
    const-string v3, " but future completed as timeout expired"

    .line 329
    #@149
    .line 330
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    #@14c
    .line 333
    move-result-object v1

    #@14d
    .line 334
    invoke-direct {v2, v1}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    #@150
    .line 337
    throw v2

    #@151
    .line 338
    :cond_15
    new-instance v2, Ljava/util/concurrent/TimeoutException;

    .line 339
    #@153
    .line 340
    const-string v3, " for "

    .line 341
    #@155
    .line 342
    invoke-static {v1, v3, v4}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 343
    .line 344
    #@158
    .line 345
    move-result-object v1

    #@159
    .line 346
    invoke-direct {v2, v1}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    #@15c
    .line 349
    throw v2

    #@15d
    .line 350
    :cond_16
    new-instance v1, Ljava/lang/InterruptedException;

    .line 351
    #@15f
    .line 352
    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    .line 353
    .line 354
    #@162
    .line 355
    throw v1
.end method

.method public final isCancelled()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    instance-of v0, v0, Lax/c0/a$b;

    .line 4
    #@4
    .line 5
    return v0
.end method

.method public final isDone()Z
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v2, 0x1

    #@6
    .line 7
    goto :goto_0

    #@7
    .line 8
    :cond_0
    const/4 v2, 0x0

    #@8
    .line 9
    :goto_0
    instance-of v0, v0, Lax/c0/a$f;

    .line 10
    #@a
    .line 11
    xor-int/2addr v0, v1

    #@b
    .line 12
    and-int/2addr v0, v2

    #@c
    .line 13
    return v0
.end method

.method public m()Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    instance-of v0, v0, Lax/c0/a$f;

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    const-string v0, "setFuture=[null]"

    .line 8
    #@8
    .line 9
    return-object v0

    #@9
    .line 10
    :cond_0
    instance-of v0, p0, Ljava/util/concurrent/ScheduledFuture;

    .line 11
    #@b
    .line 12
    if-eqz v0, :cond_1

    .line 13
    #@d
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    #@f
    .line 16
    const-string v1, "remaining delay=["

    .line 17
    #@11
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    move-object v1, p0

    #@15
    .line 22
    check-cast v1, Ljava/util/concurrent/ScheduledFuture;

    .line 23
    #@17
    .line 24
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 25
    #@19
    .line 26
    invoke-interface {v1, v2}, Ljava/util/concurrent/Delayed;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-wide v1

    #@1d
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    #@20
    .line 33
    const-string v1, " ms]"

    .line 34
    #@22
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    #@25
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v0

    #@29
    .line 42
    return-object v0

    #@2a
    .line 43
    :cond_1
    const/4 v0, 0x0

    #@2b
    .line 44
    return-object v0
.end method

.method public final n(Lax/c0/a$h;)V
    .locals 4

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-object v0, p1, Lax/c0/a$h;->a:Ljava/lang/Thread;

    .line 3
    #@3
    .line 4
    :goto_0
    iget-object p1, p0, Lax/c0/a;->Y:Lax/c0/a$h;

    .line 5
    #@5
    .line 6
    sget-object v1, Lax/c0/a$h;->c:Lax/c0/a$h;

    .line 7
    #@7
    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    #@9
    .line 10
    goto :goto_3

    #@a
    .line 11
    :cond_0
    move-object v1, v0

    #@b
    .line 12
    :goto_1
    if-eqz p1, :cond_4

    .line 13
    #@d
    .line 14
    iget-object v2, p1, Lax/c0/a$h;->b:Lax/c0/a$h;

    .line 15
    #@f
    .line 16
    iget-object v3, p1, Lax/c0/a$h;->a:Ljava/lang/Thread;

    .line 17
    #@11
    .line 18
    if-eqz v3, :cond_1

    .line 19
    #@13
    .line 20
    move-object v1, p1

    #@14
    .line 21
    goto :goto_2

    #@15
    .line 22
    :cond_1
    if-eqz v1, :cond_2

    .line 23
    #@17
    .line 24
    iput-object v2, v1, Lax/c0/a$h;->b:Lax/c0/a$h;

    .line 25
    #@19
    .line 26
    iget-object p1, v1, Lax/c0/a$h;->a:Ljava/lang/Thread;

    .line 27
    #@1b
    .line 28
    if-nez p1, :cond_3

    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_2
    sget-object v3, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 32
    #@20
    .line 33
    invoke-virtual {v3, p0, p1, v2}, Lax/c0/a$a;->c(Lax/c0/a;Lax/c0/a$h;Lax/c0/a$h;)Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result p1

    #@24
    .line 37
    if-nez p1, :cond_3

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_3
    :goto_2
    move-object p1, v2

    #@28
    .line 41
    goto :goto_1

    #@29
    .line 42
    :cond_4
    :goto_3
    return-void
.end method

.method public o(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    sget-object p1, Lax/c0/a;->p0:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    :cond_0
    sget-object v0, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 6
    #@6
    .line 7
    const/4 v1, 0x0

    #@7
    .line 8
    invoke-virtual {v0, p0, v1, p1}, Lax/c0/a$a;->b(Lax/c0/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result p1

    #@b
    .line 12
    if-eqz p1, :cond_1

    .line 13
    #@d
    .line 14
    invoke-static {p0}, Lax/c0/a;->h(Lax/c0/a;)V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 p1, 0x1

    #@11
    .line 18
    return p1

    #@12
    .line 19
    :cond_1
    const/4 p1, 0x0

    #@13
    .line 20
    return p1
.end method

.method public p(Ljava/lang/Throwable;)Z
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/c0/a$c;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p1}, Lax/c0/a$c;-><init>(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object p1, Lax/c0/a;->o0:Lax/c0/a$a;

    .line 7
    #@7
    .line 8
    const/4 v1, 0x0

    #@8
    .line 9
    invoke-virtual {p1, p0, v1, v0}, Lax/c0/a$a;->b(Lax/c0/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result p1

    #@c
    .line 13
    if-eqz p1, :cond_0

    .line 14
    #@e
    .line 15
    invoke-static {p0}, Lax/c0/a;->h(Lax/c0/a;)V

    .line 16
    .line 17
    #@11
    .line 18
    const/4 p1, 0x1

    #@12
    .line 19
    return p1

    #@13
    .line 20
    :cond_0
    const/4 p1, 0x0

    #@14
    .line 21
    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    const-string v1, "[status="

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v1, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    instance-of v1, v1, Lax/c0/a$b;

    .line 21
    #@15
    .line 22
    const-string v2, "]"

    .line 23
    #@17
    .line 24
    if-eqz v1, :cond_0

    .line 25
    #@19
    .line 26
    const-string v1, "CANCELLED"

    .line 27
    #@1b
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_0
    invoke-virtual {p0}, Lax/c0/a;->isDone()Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v1

    #@23
    .line 36
    if-eqz v1, :cond_1

    .line 37
    #@25
    .line 38
    invoke-virtual {p0, v0}, Lax/c0/a;->f(Ljava/lang/StringBuilder;)V

    .line 39
    .line 40
    #@28
    .line 41
    goto :goto_1

    #@29
    .line 42
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Lax/c0/a;->m()Ljava/lang/String;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :catch_0
    move-exception v1

    #@2f
    .line 48
    new-instance v3, Ljava/lang/StringBuilder;

    .line 49
    #@31
    .line 50
    const-string v4, "Exception thrown from implementation: "

    .line 51
    #@33
    .line 52
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v1

    #@3a
    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    #@3d
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v1

    #@41
    .line 66
    :goto_0
    if-eqz v1, :cond_2

    .line 67
    #@43
    .line 68
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v3

    #@47
    .line 72
    if-nez v3, :cond_2

    .line 73
    #@49
    .line 74
    const-string v3, "PENDING, info=["

    .line 75
    #@4b
    .line 76
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    #@51
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    #@54
    .line 85
    goto :goto_1

    #@55
    .line 86
    :cond_2
    invoke-virtual {p0}, Lax/c0/a;->isDone()Z

    .line 87
    .line 88
    #@58
    .line 89
    move-result v1

    #@59
    .line 90
    if-eqz v1, :cond_3

    .line 91
    #@5b
    .line 92
    invoke-virtual {p0, v0}, Lax/c0/a;->f(Ljava/lang/StringBuilder;)V

    .line 93
    .line 94
    #@5e
    .line 95
    goto :goto_1

    #@5f
    .line 96
    :cond_3
    const-string v1, "PENDING"

    .line 97
    #@61
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    #@64
    .line 101
    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    #@67
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v0

    #@6b
    .line 108
    return-object v0
.end method
