# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/l6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/j6;

.field public final synthetic Y:J

.field public final synthetic Z:Z

.field public final synthetic n0:Lax/bd/q6;

.field public final synthetic q:Lax/bd/j6;


# direct methods
.method public constructor <init>(Lax/bd/q6;Lax/bd/j6;Lax/bd/j6;JZ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/l6;->q:Lax/bd/j6;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/l6;->X:Lax/bd/j6;

    .line 7
    #@7
    .line 8
    iput-wide p4, p0, Lax/bd/l6;->Y:J

    .line 9
    #@9
    .line 10
    iput-boolean p6, p0, Lax/bd/l6;->Z:Z

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/l6;->n0:Lax/bd/q6;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-boolean v5, p0, Lax/bd/l6;->Z:Z

    .line 2
    #@2
    .line 3
    const/4 v6, 0x0

    #@3
    .line 4
    iget-object v0, p0, Lax/bd/l6;->n0:Lax/bd/q6;

    .line 5
    #@5
    .line 6
    iget-object v1, p0, Lax/bd/l6;->q:Lax/bd/j6;

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/bd/l6;->X:Lax/bd/j6;

    .line 9
    #@9
    .line 10
    iget-wide v3, p0, Lax/bd/l6;->Y:J

    .line 11
    #@b
    .line 12
    invoke-virtual/range {v0 .. v6}, Lax/bd/q6;->s(Lax/bd/j6;Lax/bd/j6;JZLandroid/os/Bundle;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method
