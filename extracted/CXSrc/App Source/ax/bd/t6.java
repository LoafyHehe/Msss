# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/t6;
.super Lax/bd/j1;
.source "SourceFile"


# instance fields
.field public final synthetic e:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic f:Lax/bd/k7;


# direct methods
.method public constructor <init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    #@0
    .line 1
    iput-object p2, p0, Lax/bd/t6;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    iput-object p1, p0, Lax/bd/t6;->f:Lax/bd/k7;

    .line 4
    #@4
    .line 5
    const-string p1, "com.google.android.gms.measurement.internal.IUploadBatchesCallback"

    .line 6
    #@6
    .line 7
    invoke-direct {p0, p1}, Lax/xc/l0;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final A0(Lax/bd/l8;)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/t6;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    iget-object v1, p0, Lax/bd/t6;->f:Lax/bd/k7;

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
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 11
    #@b
    .line 12
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 16
    #@10
    .line 17
    const-string v2, "[sgtm] Got upload batches from service. count"

    .line 18
    #@12
    .line 19
    iget-object v3, p1, Lax/bd/l8;->q:Ljava/util/List;

    .line 20
    #@14
    .line 21
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 22
    .line 23
    #@17
    .line 24
    move-result v3

    #@18
    .line 25
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v3

    #@1c
    .line 29
    invoke-virtual {v1, v3, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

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
    move-exception p1

    #@28
    .line 41
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@29
    .line 42
    throw p1
.end method
