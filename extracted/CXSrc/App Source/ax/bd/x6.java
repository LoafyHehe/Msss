# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/x6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Z

.field public final synthetic Y:Lax/bd/f0;

.field public final synthetic Z:Landroid/os/Bundle;

.field public final synthetic n0:Lax/bd/k7;

.field public final synthetic q:Lax/bd/l9;


# direct methods
.method public constructor <init>(Lax/bd/k7;Lax/bd/l9;ZLax/bd/f0;Landroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/x6;->q:Lax/bd/l9;

    .line 5
    #@5
    .line 6
    iput-boolean p3, p0, Lax/bd/x6;->X:Z

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/x6;->Y:Lax/bd/f0;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/x6;->Z:Landroid/os/Bundle;

    .line 11
    #@b
    .line 12
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    iput-object p1, p0, Lax/bd/x6;->n0:Lax/bd/k7;

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/x6;->n0:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v2, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    const-string v3, "Failed to send default event parameters to service"

    .line 10
    #@a
    .line 11
    if-nez v1, :cond_0

    .line 12
    #@c
    .line 13
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 14
    #@e
    .line 15
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :cond_0
    iget-object v4, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 25
    #@19
    .line 26
    sget-object v5, Lax/bd/a1;->d1:Lax/bd/z0;

    .line 27
    #@1b
    .line 28
    const/4 v6, 0x0

    #@1c
    .line 29
    invoke-virtual {v4, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v4

    #@20
    .line 33
    iget-object v5, p0, Lax/bd/x6;->q:Lax/bd/l9;

    .line 34
    #@22
    .line 35
    if-eqz v4, :cond_2

    .line 36
    #@24
    .line 37
    iget-boolean v2, p0, Lax/bd/x6;->X:Z

    .line 38
    #@26
    .line 39
    if-eqz v2, :cond_1

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_1
    iget-object v6, p0, Lax/bd/x6;->Y:Lax/bd/f0;

    .line 43
    #@2b
    .line 44
    :goto_0
    invoke-virtual {v0, v1, v6, v5}, Lax/bd/k7;->A(Lax/bd/e1;Lax/jc/a;Lax/bd/l9;)V

    .line 45
    .line 46
    #@2e
    .line 47
    return-void

    #@2f
    .line 48
    :cond_2
    :try_start_0
    iget-object v4, p0, Lax/bd/x6;->Z:Landroid/os/Bundle;

    .line 49
    #@31
    .line 50
    invoke-interface {v1, v4, v5}, Lax/bd/e1;->N0(Landroid/os/Bundle;Lax/bd/l9;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    #@37
    .line 56
    return-void

    #@38
    .line 57
    :catch_0
    move-exception v0

    #@39
    .line 58
    iget-object v1, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 59
    #@3b
    .line 60
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 61
    .line 62
    #@3e
    .line 63
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 64
    #@40
    .line 65
    invoke-virtual {v1, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    return-void
.end method
