# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/bd/s6;
.super Lax/bd/g1;
.source "SourceFile"


# instance fields
.field public final synthetic e:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    #@0
    .line 1
    iput-object p2, p0, Lax/bd/s6;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    const-string p1, "com.google.android.gms.measurement.internal.ITriggerUrisCallback"

    .line 4
    #@4
    .line 5
    invoke-direct {p0, p1}, Lax/xc/l0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final k1(Ljava/util/List;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/s6;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 8
    .line 9
    #@9
    .line 10
    monitor-exit v0

    #@a
    .line 11
    return-void

    #@b
    .line 12
    :catchall_0
    move-exception p1

    #@c
    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@d
    .line 14
    throw p1
.end method
