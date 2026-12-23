# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 3 methods • 0 annotations • max 3 registers

.class public final Lax/bd/x7;
.super Lax/bd/d1;
.source "SourceFile"


# instance fields
.field public Y:Lax/xc/b1;

.field public Z:Z

.field public final n0:Lax/bd/w7;

.field public final o0:Lax/bd/v7;

.field public final p0:Lax/bd/q2;


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/d1;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 p1, 0x1

    #@4
    .line 5
    iput-boolean p1, p0, Lax/bd/x7;->Z:Z

    .line 6
    #@6
    .line 7
    new-instance p1, Lax/bd/w7;

    .line 8
    #@8
    .line 9
    invoke-direct {p1, p0}, Lax/bd/w7;-><init>(Lax/bd/x7;)V

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/x7;->n0:Lax/bd/w7;

    .line 13
    #@d
    .line 14
    new-instance p1, Lax/bd/v7;

    .line 15
    #@f
    .line 16
    invoke-direct {p1, p0}, Lax/bd/v7;-><init>(Lax/bd/x7;)V

    .line 17
    .line 18
    #@12
    .line 19
    iput-object p1, p0, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 20
    #@14
    .line 21
    new-instance p1, Lax/bd/q2;

    .line 22
    #@16
    .line 23
    invoke-direct {p1, p0}, Lax/bd/q2;-><init>(Lax/bd/x7;)V

    .line 24
    .line 25
    #@19
    .line 26
    iput-object p1, p0, Lax/bd/x7;->p0:Lax/bd/q2;

    .line 27
    #@1b
    .line 28
    return-void
.end method


# virtual methods
.method public final l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method

.method public final m()V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/x7;->Y:Lax/xc/b1;

    .line 5
    #@5
    .line 6
    if-nez v0, :cond_0

    .line 7
    #@7
    .line 8
    new-instance v0, Lax/xc/b1;

    .line 9
    #@9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    invoke-direct {v0, v1}, Lax/xc/b1;-><init>(Landroid/os/Looper;)V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object v0, p0, Lax/bd/x7;->Y:Lax/xc/b1;

    .line 18
    #@12
    .line 19
    :cond_0
    return-void
.end method
