# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/c7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Z

.field public final synthetic Y:Lax/bd/h;

.field public final synthetic Z:Lax/bd/k7;

.field public final synthetic q:Lax/bd/l9;


# direct methods
.method public constructor <init>(Lax/bd/k7;Lax/bd/l9;ZLax/bd/h;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/c7;->q:Lax/bd/l9;

    .line 5
    #@5
    .line 6
    iput-boolean p3, p0, Lax/bd/c7;->X:Z

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/c7;->Y:Lax/bd/h;

    .line 9
    #@9
    .line 10
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    #@c
    .line 13
    iput-object p1, p0, Lax/bd/c7;->Z:Lax/bd/k7;

    .line 14
    #@e
    .line 15
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c7;->Z:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 4
    #@4
    .line 5
    if-nez v1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v0, Lax/bd/d3;

    .line 10
    #@a
    .line 11
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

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
    const-string v1, "Discarding data. Failed to send conditional user property to service"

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
    iget-boolean v2, p0, Lax/bd/c7;->X:Z

    .line 25
    #@19
    .line 26
    if-eqz v2, :cond_1

    .line 27
    #@1b
    .line 28
    const/4 v2, 0x0

    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_1
    iget-object v2, p0, Lax/bd/c7;->Y:Lax/bd/h;

    .line 31
    #@1f
    .line 32
    :goto_0
    iget-object v3, p0, Lax/bd/c7;->q:Lax/bd/l9;

    .line 33
    #@21
    .line 34
    invoke-virtual {v0, v1, v2, v3}, Lax/bd/k7;->A(Lax/bd/e1;Lax/jc/a;Lax/bd/l9;)V

    .line 35
    .line 36
    #@24
    .line 37
    invoke-virtual {v0}, Lax/bd/k7;->v()V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method
