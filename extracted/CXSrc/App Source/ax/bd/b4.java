# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/b4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/h0;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

.field public final synthetic q:Lax/xc/i1;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lax/xc/i1;Lax/bd/h0;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/b4;->q:Lax/xc/i1;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/b4;->X:Lax/bd/h0;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/b4;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/bd/b4;->Z:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/b4;->Z:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v2

    #@8
    .line 9
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Lax/bd/d1;->j()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v0, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v0, Lax/bd/d3;

    .line 18
    #@12
    .line 19
    iget-object v1, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 20
    #@14
    .line 21
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 25
    #@19
    .line 26
    check-cast v1, Lax/bd/d3;

    .line 27
    #@1b
    .line 28
    sget-object v3, Lax/fc/g;->b:Lax/fc/g;

    .line 29
    #@1d
    .line 30
    iget-object v1, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 31
    #@1f
    .line 32
    const v4, 0xbdfcb8

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v3, v1, v4}, Lax/fc/g;->b(Landroid/content/Context;I)I

    .line 36
    .line 37
    #@25
    .line 38
    move-result v1

    #@26
    .line 39
    iget-object v5, p0, Lax/bd/b4;->q:Lax/xc/i1;

    .line 40
    #@28
    .line 41
    if-eqz v1, :cond_0

    .line 42
    #@2a
    .line 43
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 44
    #@2c
    .line 45
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 49
    #@31
    .line 50
    const-string v2, "Not bundling data. Service unavailable or out of date"

    .line 51
    #@33
    .line 52
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    iget-object v0, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 56
    #@38
    .line 57
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 58
    .line 59
    #@3b
    .line 60
    const/4 v1, 0x0

    #@3c
    .line 61
    new-array v1, v1, [B

    .line 62
    #@3e
    .line 63
    invoke-virtual {v0, v5, v1}, Lax/bd/j9;->V(Lax/xc/i1;[B)V

    .line 64
    .line 65
    #@41
    .line 66
    return-void

    #@42
    .line 67
    :cond_0
    new-instance v1, Lax/bd/y6;

    .line 68
    #@44
    .line 69
    const/4 v6, 0x0

    #@45
    .line 70
    iget-object v3, p0, Lax/bd/b4;->X:Lax/bd/h0;

    .line 71
    #@47
    .line 72
    iget-object v4, p0, Lax/bd/b4;->Y:Ljava/lang/String;

    .line 73
    #@49
    .line 74
    invoke-direct/range {v1 .. v6}, Lax/bd/y6;-><init>(Lax/bd/k7;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 75
    .line 76
    #@4c
    .line 77
    invoke-virtual {v2, v1}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 78
    .line 79
    #@4f
    .line 80
    return-void
.end method
