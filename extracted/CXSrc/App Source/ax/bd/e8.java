# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/e8;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:Lax/bd/f8;


# direct methods
.method public constructor <init>(Lax/bd/f8;Lax/bd/h4;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/e8;->e:Lax/bd/f8;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e8;->e:Lax/bd/f8;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/f8;->m()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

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
    const-string v2, "Starting upload from DelayedRunnable"

    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 20
    .line 21
    #@15
    .line 22
    iget-object v0, v0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 23
    #@17
    .line 24
    invoke-virtual {v0}, Lax/bd/b9;->q()V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void
.end method
