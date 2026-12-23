# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bd/p7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:I

.field public final synthetic Y:Lax/bd/w1;

.field public final synthetic Z:Landroid/content/Intent;

.field public final synthetic q:Lax/bd/q7;


# direct methods
.method public synthetic constructor <init>(Lax/bd/q7;ILax/bd/w1;Landroid/content/Intent;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/p7;->q:Lax/bd/q7;

    .line 5
    #@5
    .line 6
    iput p2, p0, Lax/bd/p7;->X:I

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/p7;->Y:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bd/p7;->Z:Landroid/content/Intent;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p7;->q:Lax/bd/q7;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/q7;->a:Landroid/app/Service;

    .line 4
    #@4
    .line 5
    move-object v1, v0

    #@5
    .line 6
    check-cast v1, Lax/bd/n7;

    .line 7
    #@7
    .line 8
    iget v2, p0, Lax/bd/p7;->X:I

    .line 9
    #@9
    .line 10
    invoke-interface {v1, v2}, Lax/bd/n7;->a(I)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v3

    #@d
    .line 14
    if-eqz v3, :cond_0

    .line 15
    #@f
    .line 16
    iget-object v3, p0, Lax/bd/p7;->Y:Lax/bd/w1;

    .line 17
    #@11
    .line 18
    iget-object v3, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 19
    #@13
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v2

    #@17
    .line 24
    const-string v4, "Local AppMeasurementService processed last upload request. StartId"

    .line 25
    #@19
    .line 26
    invoke-virtual {v3, v2, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    #@1c
    .line 29
    const/4 v2, 0x0

    #@1d
    .line 30
    invoke-static {v0, v2, v2}, Lax/bd/d3;->r(Landroid/content/Context;Lax/xc/r1;Ljava/lang/Long;)Lax/bd/d3;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v0

    #@21
    .line 34
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 35
    #@23
    .line 36
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 37
    .line 38
    #@26
    .line 39
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 40
    #@28
    .line 41
    const-string v2, "Completed wakeful intent."

    .line 42
    #@2a
    .line 43
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 44
    .line 45
    #@2d
    .line 46
    iget-object v0, p0, Lax/bd/p7;->Z:Landroid/content/Intent;

    .line 47
    #@2f
    .line 48
    invoke-interface {v1, v0}, Lax/bd/n7;->b(Landroid/content/Intent;)V

    .line 49
    .line 50
    #@32
    .line 51
    :cond_0
    return-void
.end method
