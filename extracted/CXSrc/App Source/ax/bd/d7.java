# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/d7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Lax/bd/l9;

.field public final synthetic Z:Lax/xc/i1;

.field public final synthetic n0:Lax/bd/k7;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/k7;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;Lax/xc/i1;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/d7;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/d7;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/d7;->Y:Lax/bd/l9;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/d7;->Z:Lax/xc/i1;

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/d7;->n0:Lax/bd/k7;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d7;->Z:Lax/xc/i1;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/d7;->X:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/d7;->q:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/bd/d7;->n0:Lax/bd/k7;

    .line 8
    #@8
    .line 9
    iget-object v4, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v4, Lax/bd/d3;

    .line 12
    #@c
    .line 13
    new-instance v5, Ljava/util/ArrayList;

    .line 14
    #@e
    .line 15
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    #@11
    .line 18
    :try_start_0
    iget-object v6, v3, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 19
    #@13
    .line 20
    if-nez v6, :cond_0

    .line 21
    #@15
    .line 22
    iget-object v3, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 23
    #@17
    .line 24
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 28
    #@1c
    .line 29
    const-string v6, "Failed to get conditional properties; not connected to service"

    .line 30
    #@1e
    .line 31
    invoke-virtual {v3, v6, v2, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v1, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 35
    #@23
    .line 36
    :goto_0
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {v1, v0, v5}, Lax/bd/j9;->Y(Lax/xc/i1;Ljava/util/ArrayList;)V

    .line 40
    .line 41
    #@29
    .line 42
    return-void

    #@2a
    .line 43
    :cond_0
    :try_start_1
    iget-object v7, p0, Lax/bd/d7;->Y:Lax/bd/l9;

    .line 44
    #@2c
    .line 45
    invoke-interface {v6, v2, v1, v7}, Lax/bd/e1;->i1(Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;)Ljava/util/List;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v6

    #@30
    .line 49
    invoke-static {v6}, Lax/bd/j9;->Z(Ljava/util/List;)Ljava/util/ArrayList;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v5

    #@34
    .line 53
    invoke-virtual {v3}, Lax/bd/k7;->v()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    #@37
    .line 56
    goto :goto_1

    #@38
    .line 57
    :catchall_0
    move-exception v1

    #@39
    .line 58
    goto :goto_2

    #@3a
    .line 59
    :catch_0
    move-exception v3

    #@3b
    .line 60
    :try_start_2
    iget-object v6, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 61
    #@3d
    .line 62
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 63
    .line 64
    #@40
    .line 65
    iget-object v6, v6, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 66
    #@42
    .line 67
    const-string v7, "Failed to get conditional properties; remote exception"

    .line 68
    #@44
    .line 69
    invoke-virtual {v6, v7, v2, v1, v3}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    #@47
    .line 72
    :goto_1
    iget-object v1, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 73
    #@49
    .line 74
    goto :goto_0

    #@4a
    .line 75
    :goto_2
    iget-object v2, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 76
    #@4c
    .line 77
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {v2, v0, v5}, Lax/bd/j9;->Y(Lax/xc/i1;Ljava/util/ArrayList;)V

    .line 81
    .line 82
    #@52
    .line 83
    throw v1
.end method
