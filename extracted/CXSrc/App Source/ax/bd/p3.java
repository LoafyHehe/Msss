# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/p3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/e4;

.field public final synthetic q:Lax/bd/l9;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/l9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/p3;->q:Lax/bd/l9;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/p3;->X:Lax/bd/e4;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p3;->X:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Lax/bd/b9;->l0()V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v1, p0, Lax/bd/p3;->q:Lax/bd/l9;

    .line 19
    #@13
    .line 20
    iget-object v2, v1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 21
    #@15
    .line 22
    invoke-static {v2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {v0, v1}, Lax/bd/b9;->m0(Lax/bd/l9;)V

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-virtual {v0, v1}, Lax/bd/b9;->n0(Lax/bd/l9;)V

    .line 29
    .line 30
    #@1e
    .line 31
    return-void
.end method
