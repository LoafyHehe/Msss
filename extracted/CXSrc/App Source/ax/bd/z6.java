# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/bd/z6;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:Lax/bd/k7;


# direct methods
.method public constructor <init>(Lax/bd/k7;Lax/bd/h4;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/z6;->e:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/z6;->e:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 13
    #@d
    .line 14
    const-string v1, "Tasks have been queued for a long time"

    .line 15
    #@f
    .line 16
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    return-void
.end method
