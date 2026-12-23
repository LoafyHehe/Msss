# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/t4;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:Lax/bd/z5;


# direct methods
.method public constructor <init>(Lax/bd/z5;Lax/bd/h4;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/t4;->e:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    #@0
    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/t4;->e:Lax/bd/z5;

    .line 4
    #@4
    .line 5
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v1, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    iget-object v1, v1, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 10
    #@a
    .line 11
    invoke-static {v1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 12
    .line 13
    #@d
    .line 14
    new-instance v2, Lax/bd/s4;

    .line 15
    #@f
    .line 16
    invoke-direct {v2, v1}, Lax/bd/s4;-><init>(Lax/bd/z5;)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-direct {v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 23
    .line 24
    #@18
    .line 25
    return-void
.end method
