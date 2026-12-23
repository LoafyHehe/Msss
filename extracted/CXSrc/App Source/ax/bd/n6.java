# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/n6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/q6;

.field public final synthetic q:J


# direct methods
.method public constructor <init>(Lax/bd/q6;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p2, p0, Lax/bd/n6;->q:J

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/n6;->X:Lax/bd/q6;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/n6;->X:Lax/bd/q6;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v1, v1, Lax/bd/d3;->w0:Lax/bd/v0;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-wide v2, p0, Lax/bd/n6;->q:J

    .line 13
    #@d
    .line 14
    invoke-virtual {v1, v2, v3}, Lax/bd/v0;->l(J)V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 v1, 0x0

    #@11
    .line 18
    iput-object v1, v0, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 19
    #@13
    .line 20
    return-void
.end method
