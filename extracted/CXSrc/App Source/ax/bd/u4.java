# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/bd/u4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic q:Lax/bd/z5;


# direct methods
.method public constructor <init>(Lax/bd/z5;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/u4;->q:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u4;->q:Lax/bd/z5;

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
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0, p1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method
