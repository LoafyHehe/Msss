# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/k6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/j6;

.field public final synthetic Y:Lax/bd/j6;

.field public final synthetic Z:J

.field public final synthetic n0:Lax/bd/q6;

.field public final synthetic q:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lax/bd/q6;Landroid/os/Bundle;Lax/bd/j6;Lax/bd/j6;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/k6;->q:Landroid/os/Bundle;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/k6;->X:Lax/bd/j6;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/k6;->Y:Lax/bd/j6;

    .line 9
    #@9
    .line 10
    iput-wide p5, p0, Lax/bd/k6;->Z:J

    .line 11
    #@b
    .line 12
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    iput-object p1, p0, Lax/bd/k6;->n0:Lax/bd/q6;

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/k6;->n0:Lax/bd/q6;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "screen_name"

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/bd/k6;->q:Landroid/os/Bundle;

    .line 9
    #@9
    .line 10
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    const-string v1, "screen_class"

    .line 14
    #@e
    .line 15
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    check-cast v1, Lax/bd/d3;

    .line 21
    #@15
    .line 22
    iget-object v1, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 23
    #@17
    .line 24
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    const/4 v3, 0x0

    #@1b
    .line 28
    const/4 v4, 0x0

    #@1c
    .line 29
    const-string v5, "screen_view"

    .line 30
    #@1e
    .line 31
    invoke-virtual {v1, v5, v2, v3, v4}, Lax/bd/j9;->q(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)Landroid/os/Bundle;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v6

    #@22
    .line 35
    iget-object v1, p0, Lax/bd/k6;->X:Lax/bd/j6;

    .line 36
    #@24
    .line 37
    iget-object v2, p0, Lax/bd/k6;->Y:Lax/bd/j6;

    .line 38
    #@26
    .line 39
    iget-wide v3, p0, Lax/bd/k6;->Z:J

    .line 40
    #@28
    .line 41
    const/4 v5, 0x1

    #@29
    .line 42
    invoke-virtual/range {v0 .. v6}, Lax/bd/q6;->s(Lax/bd/j6;Lax/bd/j6;JZLandroid/os/Bundle;)V

    .line 43
    .line 44
    #@2c
    .line 45
    return-void
.end method
