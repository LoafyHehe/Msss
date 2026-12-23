# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/o6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:J

.field public final synthetic Y:Lax/bd/q6;

.field public final synthetic q:Lax/bd/j6;


# direct methods
.method public constructor <init>(Lax/bd/q6;Lax/bd/j6;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/o6;->q:Lax/bd/j6;

    .line 5
    #@5
    .line 6
    iput-wide p3, p0, Lax/bd/o6;->X:J

    .line 7
    #@7
    .line 8
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    iput-object p1, p0, Lax/bd/o6;->Y:Lax/bd/q6;

    .line 12
    #@c
    .line 13
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-wide v0, p0, Lax/bd/o6;->X:J

    .line 2
    #@2
    .line 3
    const/4 v2, 0x0

    #@3
    .line 4
    iget-object v3, p0, Lax/bd/o6;->Y:Lax/bd/q6;

    .line 5
    #@5
    .line 6
    iget-object v4, p0, Lax/bd/o6;->q:Lax/bd/j6;

    .line 7
    #@7
    .line 8
    invoke-virtual {v3, v4, v2, v0, v1}, Lax/bd/q6;->m(Lax/bd/j6;ZJ)V

    .line 9
    .line 10
    #@a
    .line 11
    const/4 v0, 0x0

    #@b
    .line 12
    iput-object v0, v3, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 13
    #@d
    .line 14
    iget-object v1, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    check-cast v1, Lax/bd/d3;

    .line 17
    #@11
    .line 18
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v1

    #@15
    .line 22
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {v1}, Lax/bd/d1;->j()V

    .line 26
    .line 27
    #@1b
    .line 28
    new-instance v2, Lax/bd/r5;

    .line 29
    #@1d
    .line 30
    invoke-direct {v2, v1, v0}, Lax/bd/r5;-><init>(Lax/bd/k7;Lax/bd/j6;)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {v1, v2}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    #@23
    .line 36
    return-void
.end method
