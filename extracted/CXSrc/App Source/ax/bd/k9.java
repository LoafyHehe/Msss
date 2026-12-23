# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 12 registers

.class public final Lax/bd/k9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/p4;


# instance fields
.field public final a:Lax/xc/o1;

.field public final synthetic b:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lax/xc/o1;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/k9;->b:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/k9;->a:Lax/xc/o1;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    #@0
    .line 1
    :try_start_0
    iget-object v0, p0, Lax/bd/k9;->a:Lax/xc/o1;

    .line 2
    #@2
    .line 3
    move-wide v1, p1

    #@3
    .line 4
    move-object v3, p3

    #@4
    .line 5
    move-object v4, p4

    #@5
    .line 6
    move-object v5, p5

    #@6
    .line 7
    invoke-interface/range {v0 .. v5}, Lax/xc/o1;->Z(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    #@9
    .line 10
    return-void

    #@a
    .line 11
    :catch_0
    move-exception v0

    #@b
    .line 12
    move-object p1, v0

    #@c
    .line 13
    iget-object p2, p0, Lax/bd/k9;->b:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 14
    #@e
    .line 15
    iget-object p2, p2, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 16
    #@10
    .line 17
    if-eqz p2, :cond_0

    .line 18
    #@12
    .line 19
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 20
    #@14
    .line 21
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 25
    #@19
    .line 26
    const-string p3, "Event listener threw exception"

    .line 27
    #@1b
    .line 28
    invoke-virtual {p2, p1, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    #@1e
    .line 31
    :cond_0
    return-void
.end method
