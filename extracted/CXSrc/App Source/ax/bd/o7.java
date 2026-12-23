# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bd/o7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/w1;

.field public final synthetic Y:Landroid/app/job/JobParameters;

.field public final synthetic q:Lax/bd/q7;


# direct methods
.method public synthetic constructor <init>(Lax/bd/q7;Lax/bd/w1;Landroid/app/job/JobParameters;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/o7;->q:Lax/bd/q7;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/o7;->X:Lax/bd/w1;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/o7;->Y:Landroid/app/job/JobParameters;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/o7;->X:Lax/bd/w1;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 4
    #@4
    .line 5
    const-string v1, "AppMeasurementJobService processed last upload request."

    .line 6
    #@6
    .line 7
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v0, p0, Lax/bd/o7;->q:Lax/bd/q7;

    .line 11
    #@b
    .line 12
    iget-object v0, v0, Lax/bd/q7;->a:Landroid/app/Service;

    .line 13
    #@d
    .line 14
    check-cast v0, Lax/bd/n7;

    .line 15
    #@f
    .line 16
    iget-object v1, p0, Lax/bd/o7;->Y:Landroid/app/job/JobParameters;

    .line 17
    #@11
    .line 18
    invoke-interface {v0, v1}, Lax/bd/n7;->c(Landroid/app/job/JobParameters;)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void
.end method
