# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/w2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field public final a:Ljava/lang/String;

.field public final synthetic b:Lax/bd/z2;


# direct methods
.method public constructor <init>(Lax/bd/z2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/w2;->b:Lax/bd/z2;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/w2;->a:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final declared-synchronized uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object p1, p0, Lax/bd/w2;->b:Lax/bd/z2;

    .line 3
    #@3
    .line 4
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast p1, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    iget-object v0, p0, Lax/bd/w2;->a:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-virtual {p1, p2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    #@13
    .line 20
    monitor-exit p0

    #@14
    .line 21
    return-void

    #@15
    .line 22
    :catchall_0
    move-exception p1

    #@16
    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@17
    .line 24
    throw p1
.end method
