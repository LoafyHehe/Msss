# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 11 registers

.class public final Lax/bd/r7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/x7;

.field public final synthetic q:J


# direct methods
.method public constructor <init>(Lax/bd/x7;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p2, p0, Lax/bd/r7;->q:J

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/r7;->X:Lax/bd/x7;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/r7;->X:Lax/bd/x7;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/x7;->m()V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v1, Lax/bd/d3;

    .line 12
    #@c
    .line 13
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 14
    #@e
    .line 15
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 19
    #@13
    .line 20
    const-string v3, "Activity paused, time"

    .line 21
    #@15
    .line 22
    iget-wide v8, p0, Lax/bd/r7;->q:J

    .line 23
    #@17
    .line 24
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v4

    #@1b
    .line 28
    invoke-virtual {v2, v4, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v5, v0, Lax/bd/x7;->p0:Lax/bd/q2;

    .line 32
    #@20
    .line 33
    new-instance v4, Lax/bd/t7;

    .line 34
    #@22
    .line 35
    iget-object v2, v5, Lax/bd/q2;->b:Lax/bd/f4;

    .line 36
    #@24
    .line 37
    check-cast v2, Lax/bd/x7;

    .line 38
    #@26
    .line 39
    iget-object v3, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 40
    #@28
    .line 41
    check-cast v3, Lax/bd/d3;

    .line 42
    #@2a
    .line 43
    iget-object v3, v3, Lax/bd/d3;->t0:Lax/nc/c;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 49
    .line 50
    #@32
    .line 51
    move-result-wide v6

    #@33
    .line 52
    invoke-direct/range {v4 .. v9}, Lax/bd/t7;-><init>(Lax/bd/q2;JJ)V

    .line 53
    .line 54
    #@36
    .line 55
    iput-object v4, v5, Lax/bd/q2;->a:Ljava/lang/Object;

    .line 56
    #@38
    .line 57
    iget-object v2, v2, Lax/bd/x7;->Y:Lax/xc/b1;

    .line 58
    #@3a
    .line 59
    const-wide/16 v5, 0x7d0

    .line 60
    #@3c
    .line 61
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 62
    .line 63
    #@3f
    .line 64
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 65
    #@41
    .line 66
    invoke-virtual {v1}, Lax/bd/l;->w()Z

    .line 67
    .line 68
    #@44
    .line 69
    move-result v1

    #@45
    .line 70
    if-eqz v1, :cond_0

    .line 71
    #@47
    .line 72
    iget-object v0, v0, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 73
    #@49
    .line 74
    iget-object v0, v0, Lax/bd/v7;->c:Lax/bd/u7;

    .line 75
    #@4b
    .line 76
    invoke-virtual {v0}, Lax/bd/y;->c()V

    .line 77
    .line 78
    #@4e
    .line 79
    :cond_0
    return-void
.end method
