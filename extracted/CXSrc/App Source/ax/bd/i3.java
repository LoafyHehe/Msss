# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/i3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/l9;

.field public final synthetic Y:Lax/bd/e4;

.field public final synthetic q:Lax/bd/h;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/h;Lax/bd/l9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/i3;->q:Lax/bd/h;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/i3;->X:Lax/bd/l9;

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/i3;->Y:Lax/bd/e4;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/i3;->Y:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v1, p0, Lax/bd/i3;->q:Lax/bd/h;

    .line 9
    #@9
    .line 10
    iget-object v2, v1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Lax/bd/f9;->k()Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v2

    #@f
    .line 16
    iget-object v3, p0, Lax/bd/i3;->X:Lax/bd/l9;

    .line 17
    #@11
    .line 18
    if-nez v2, :cond_0

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1, v3}, Lax/bd/b9;->Z(Lax/bd/h;Lax/bd/l9;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :cond_0
    invoke-virtual {v0, v1, v3}, Lax/bd/b9;->Y(Lax/bd/h;Lax/bd/l9;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void
.end method
