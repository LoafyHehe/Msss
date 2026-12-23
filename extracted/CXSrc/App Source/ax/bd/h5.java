# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/h5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:Z

.field public final synthetic n0:Lax/bd/z5;

.field public final synthetic q:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/h5;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/h5;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/h5;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-boolean p5, p0, Lax/bd/h5;->Z:Z

    .line 11
    #@b
    .line 12
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    iput-object p1, p0, Lax/bd/h5;->n0:Lax/bd/z5;

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/h5;->n0:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v2

    #@a
    .line 11
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v2}, Lax/bd/d1;->j()V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 v0, 0x0

    #@11
    .line 18
    invoke-virtual {v2, v0}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v6

    #@15
    .line 22
    new-instance v1, Lax/bd/e7;

    .line 23
    #@17
    .line 24
    iget-object v3, p0, Lax/bd/h5;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    #@19
    .line 26
    iget-object v4, p0, Lax/bd/h5;->X:Ljava/lang/String;

    .line 27
    #@1b
    .line 28
    iget-object v5, p0, Lax/bd/h5;->Y:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    iget-boolean v7, p0, Lax/bd/h5;->Z:Z

    .line 31
    #@1f
    .line 32
    invoke-direct/range {v1 .. v7}, Lax/bd/e7;-><init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;Z)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v2, v1}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    #@25
    .line 38
    return-void
.end method
