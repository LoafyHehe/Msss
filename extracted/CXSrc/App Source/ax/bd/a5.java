# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/a5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:Z

.field public final synthetic n0:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

.field public final synthetic q:Lax/xc/i1;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lax/xc/i1;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/a5;->q:Lax/xc/i1;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/a5;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/a5;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-boolean p5, p0, Lax/bd/a5;->Z:Z

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/a5;->n0:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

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
    iget-object v0, p0, Lax/bd/a5;->n0:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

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
    const/4 v0, 0x0

    #@f
    .line 16
    invoke-virtual {v2, v0}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v5

    #@13
    .line 20
    new-instance v1, Lax/bd/r6;

    .line 21
    #@15
    .line 22
    iget-object v3, p0, Lax/bd/a5;->X:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    iget-object v4, p0, Lax/bd/a5;->Y:Ljava/lang/String;

    .line 25
    #@19
    .line 26
    iget-boolean v6, p0, Lax/bd/a5;->Z:Z

    .line 27
    #@1b
    .line 28
    iget-object v7, p0, Lax/bd/a5;->q:Lax/xc/i1;

    .line 29
    #@1d
    .line 30
    invoke-direct/range {v1 .. v7}, Lax/bd/r6;-><init>(Lax/bd/k7;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;ZLax/xc/i1;)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {v2, v1}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    #@23
    .line 36
    return-void
.end method
