# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/k5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/z5;

.field public final synthetic q:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/k5;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/k5;->X:Lax/bd/z5;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/k5;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    iget-object v1, p0, Lax/bd/k5;->X:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v1, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    invoke-virtual {v1}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    sget-object v3, Lax/bd/a1;->f0:Lax/bd/z0;

    .line 21
    #@15
    .line 22
    invoke-virtual {v2, v1, v3}, Lax/bd/l;->r(Ljava/lang/String;Lax/bd/z0;)D

    .line 23
    .line 24
    #@18
    .line 25
    move-result-wide v1

    #@19
    .line 26
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v1

    #@1d
    .line 30
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    #@20
    .line 33
    :try_start_1
    iget-object v1, p0, Lax/bd/k5;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    #@22
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 36
    .line 37
    #@25
    .line 38
    monitor-exit v0

    #@26
    .line 39
    return-void

    #@27
    .line 40
    :catchall_0
    move-exception v1

    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :catchall_1
    move-exception v1

    #@2a
    .line 43
    iget-object v2, p0, Lax/bd/k5;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 46
    .line 47
    #@2f
    .line 48
    throw v1

    #@30
    .line 49
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@31
    .line 50
    throw v1
.end method
