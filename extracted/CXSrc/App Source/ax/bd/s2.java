# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/bd/s2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lax/bd/u2;


# direct methods
.method public synthetic constructor <init>(Lax/bd/u2;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/s2;->a:Lax/bd/u2;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/xc/he;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/s2;->a:Lax/bd/u2;

    .line 4
    #@4
    .line 5
    iget-object v1, v1, Lax/bd/u2;->t0:Lax/bd/p2;

    .line 6
    #@6
    .line 7
    invoke-direct {v0, v1}, Lax/xc/he;-><init>(Lax/bd/p2;)V

    .line 8
    .line 9
    #@9
    .line 10
    return-object v0
.end method
