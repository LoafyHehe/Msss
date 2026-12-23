# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 5 methods • 0 annotations • max 6 registers

.class public abstract Lax/bd/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile d:Lax/xc/b1;


# instance fields
.field public final a:Lax/bd/h4;

.field public final b:Lax/bd/x;

.field public volatile c:J


# direct methods
.method public constructor <init>(Lax/bd/h4;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/y;->a:Lax/bd/h4;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/x;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x0

    #@b
    .line 12
    invoke-direct {v0, p0, p1, v1}, Lax/bd/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object v0, p0, Lax/bd/y;->b:Lax/bd/x;

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public final b(J)V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/y;->c()V

    .line 2
    .line 3
    #@3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    #@5
    .line 6
    cmp-long v2, p1, v0

    .line 7
    #@7
    .line 8
    if-ltz v2, :cond_0

    .line 9
    #@9
    .line 10
    iget-object v0, p0, Lax/bd/y;->a:Lax/bd/h4;

    .line 11
    #@b
    .line 12
    invoke-interface {v0}, Lax/bd/h4;->g()Lax/nc/c;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    #@12
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    #@15
    .line 22
    move-result-wide v1

    #@16
    .line 23
    iput-wide v1, p0, Lax/bd/y;->c:J

    .line 24
    #@18
    .line 25
    invoke-virtual {p0}, Lax/bd/y;->d()Landroid/os/Handler;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v1

    #@1c
    .line 29
    iget-object v2, p0, Lax/bd/y;->b:Lax/bd/x;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v1, v2, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v1

    #@22
    .line 35
    if-nez v1, :cond_0

    .line 36
    #@24
    .line 37
    invoke-interface {v0}, Lax/bd/h4;->b()Lax/bd/w1;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 42
    #@2a
    .line 43
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object p1

    #@2e
    .line 47
    const-string p2, "Failed to schedule delayed post. time"

    .line 48
    #@30
    .line 49
    invoke-virtual {v0, p1, p2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    #@33
    .line 52
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 2

    #@0
    .line 1
    const-wide/16 v0, 0x0

    .line 2
    #@2
    .line 3
    iput-wide v0, p0, Lax/bd/y;->c:J

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Lax/bd/y;->d()Landroid/os/Handler;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    iget-object v1, p0, Lax/bd/y;->b:Lax/bd/x;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public final d()Landroid/os/Handler;
    .locals 3

    #@0
    .line 1
    sget-object v0, Lax/bd/y;->d:Lax/xc/b1;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    sget-object v0, Lax/bd/y;->d:Lax/xc/b1;

    .line 6
    #@6
    .line 7
    return-object v0

    #@7
    .line 8
    :cond_0
    const-class v0, Lax/bd/y;

    .line 9
    #@9
    .line 10
    monitor-enter v0

    #@a
    .line 11
    :try_start_0
    sget-object v1, Lax/bd/y;->d:Lax/xc/b1;

    .line 12
    #@c
    .line 13
    if-nez v1, :cond_1

    .line 14
    #@e
    .line 15
    new-instance v1, Lax/xc/b1;

    .line 16
    #@10
    .line 17
    iget-object v2, p0, Lax/bd/y;->a:Lax/bd/h4;

    .line 18
    #@12
    .line 19
    invoke-interface {v2}, Lax/bd/h4;->f()Landroid/content/Context;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v2

    #@16
    .line 23
    invoke-virtual {v2}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v2

    #@1a
    .line 27
    invoke-direct {v1, v2}, Lax/xc/b1;-><init>(Landroid/os/Looper;)V

    .line 28
    .line 29
    #@1d
    .line 30
    sput-object v1, Lax/bd/y;->d:Lax/xc/b1;

    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :catchall_0
    move-exception v1

    #@21
    .line 34
    goto :goto_1

    #@22
    .line 35
    :cond_1
    :goto_0
    sget-object v1, Lax/bd/y;->d:Lax/xc/b1;

    .line 36
    #@24
    .line 37
    monitor-exit v0

    #@25
    .line 38
    return-object v1

    #@26
    .line 39
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@27
    .line 40
    throw v1
.end method
