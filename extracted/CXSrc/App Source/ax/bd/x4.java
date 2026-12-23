# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 10 registers

.class public final Lax/bd/x4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/z5;

.field public final synthetic q:Z


# direct methods
.method public constructor <init>(Lax/bd/z5;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-boolean p2, p0, Lax/bd/x4;->q:Z

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/x4;->X:Lax/bd/z5;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/x4;->X:Lax/bd/z5;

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
    invoke-virtual {v1}, Lax/bd/d3;->a()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v2

    #@a
    .line 11
    iget-object v3, v1, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 12
    #@c
    .line 13
    const/4 v4, 0x0

    #@d
    .line 14
    const/4 v5, 0x1

    #@e
    .line 15
    if-eqz v3, :cond_0

    .line 16
    #@10
    .line 17
    iget-object v3, v1, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 18
    #@12
    .line 19
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v3

    #@16
    .line 23
    if-eqz v3, :cond_0

    .line 24
    #@18
    .line 25
    const/4 v3, 0x1

    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :cond_0
    const/4 v3, 0x0

    #@1b
    .line 28
    :goto_0
    iget-boolean v6, p0, Lax/bd/x4;->q:Z

    .line 29
    #@1d
    .line 30
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v7

    #@21
    .line 34
    iput-object v7, v1, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 35
    #@23
    .line 36
    if-ne v3, v6, :cond_1

    .line 37
    #@25
    .line 38
    iget-object v3, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 39
    #@27
    .line 40
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object v3, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 44
    #@2c
    .line 45
    const-string v7, "Default data collection state already set to"

    .line 46
    #@2e
    .line 47
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v8

    #@32
    .line 51
    invoke-virtual {v3, v8, v7}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    #@35
    .line 54
    :cond_1
    invoke-virtual {v1}, Lax/bd/d3;->a()Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v3

    #@39
    .line 58
    if-eq v3, v2, :cond_3

    .line 59
    #@3b
    .line 60
    invoke-virtual {v1}, Lax/bd/d3;->a()Z

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v3

    #@3f
    .line 64
    iget-object v7, v1, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 65
    #@41
    .line 66
    if-eqz v7, :cond_2

    .line 67
    #@43
    .line 68
    iget-object v7, v1, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 69
    #@45
    .line 70
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    #@48
    .line 73
    move-result v7

    #@49
    .line 74
    if-eqz v7, :cond_2

    .line 75
    #@4b
    .line 76
    const/4 v4, 0x1

    #@4c
    .line 77
    :cond_2
    if-eq v3, v4, :cond_4

    .line 78
    #@4e
    .line 79
    :cond_3
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 80
    #@50
    .line 81
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 82
    .line 83
    #@53
    .line 84
    iget-object v1, v1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 85
    #@55
    .line 86
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v3

    #@59
    .line 90
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v2

    #@5d
    .line 94
    const-string v4, "Default data collection is different than actual status"

    .line 95
    #@5f
    .line 96
    invoke-virtual {v1, v4, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    #@62
    .line 99
    :cond_4
    invoke-virtual {v0}, Lax/bd/z5;->z()V

    .line 100
    .line 101
    #@65
    .line 102
    return-void
.end method
