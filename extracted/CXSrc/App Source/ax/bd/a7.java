# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/a7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/k7;

.field public final synthetic q:Lax/bd/l9;


# direct methods
.method public constructor <init>(Lax/bd/k7;Lax/bd/l9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/a7;->q:Lax/bd/l9;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/a7;->X:Lax/bd/k7;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/a7;->X:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v2, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 8
    #@8
    .line 9
    if-nez v2, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 12
    #@c
    .line 13
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 14
    .line 15
    #@f
    .line 16
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 17
    #@11
    .line 18
    const-string v1, "Failed to send measurementEnabled to service"

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :cond_0
    :try_start_0
    iget-object v3, p0, Lax/bd/a7;->q:Lax/bd/l9;

    .line 25
    #@19
    .line 26
    invoke-interface {v2, v3}, Lax/bd/e1;->j0(Lax/bd/l9;)V

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    #@1f
    .line 32
    return-void

    #@20
    .line 33
    :catch_0
    move-exception v0

    #@21
    .line 34
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 35
    #@23
    .line 36
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 37
    .line 38
    #@26
    .line 39
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 40
    #@28
    .line 41
    const-string v2, "Failed to send measurementEnabled to the service"

    .line 42
    #@2a
    .line 43
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    #@2d
    .line 46
    return-void
.end method
