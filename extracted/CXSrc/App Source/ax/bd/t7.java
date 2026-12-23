# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/t7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final X:J

.field public final synthetic Y:Lax/bd/q2;

.field public final q:J


# direct methods
.method public constructor <init>(Lax/bd/q2;JJ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/t7;->Y:Lax/bd/q2;

    .line 8
    #@8
    .line 9
    iput-wide p2, p0, Lax/bd/t7;->q:J

    .line 10
    #@a
    .line 11
    iput-wide p4, p0, Lax/bd/t7;->X:J

    .line 12
    #@c
    .line 13
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/t7;->Y:Lax/bd/q2;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/q2;->b:Lax/bd/f4;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/x7;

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
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 12
    #@c
    .line 13
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 14
    .line 15
    #@f
    .line 16
    new-instance v1, Lax/bd/s7;

    .line 17
    #@11
    .line 18
    invoke-direct {v1, p0}, Lax/bd/s7;-><init>(Lax/bd/t7;)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method
