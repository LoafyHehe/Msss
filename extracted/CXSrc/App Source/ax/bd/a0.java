# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 12 registers

.class public final Lax/bd/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:J

.field public final synthetic Y:Lax/bd/v0;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/v0;Ljava/lang/String;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/a0;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-wide p3, p0, Lax/bd/a0;->X:J

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/a0;->Y:Lax/bd/v0;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/a0;->Y:Lax/bd/v0;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, p0, Lax/bd/a0;->q:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    invoke-static {v1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    iget-object v2, v0, Lax/bd/v0;->Y:Lax/a0/a;

    .line 12
    #@c
    .line 13
    invoke-virtual {v2, v1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v3

    #@10
    .line 17
    check-cast v3, Ljava/lang/Integer;

    .line 18
    #@12
    .line 19
    iget-object v4, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    check-cast v4, Lax/bd/d3;

    .line 22
    #@16
    .line 23
    if-eqz v3, :cond_4

    .line 24
    #@18
    .line 25
    iget-object v5, v4, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 26
    #@1a
    .line 27
    iget-object v4, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 28
    #@1c
    .line 29
    invoke-static {v5}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 30
    .line 31
    #@1f
    .line 32
    const/4 v6, 0x0

    #@20
    .line 33
    invoke-virtual {v5, v6}, Lax/bd/q6;->o(Z)Lax/bd/j6;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v5

    #@24
    .line 37
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    #@27
    .line 40
    move-result v3

    #@28
    .line 41
    add-int/lit8 v3, v3, -0x1

    .line 42
    #@2a
    .line 43
    if-nez v3, :cond_3

    .line 44
    #@2c
    .line 45
    invoke-virtual {v2, v1}, Lax/a0/s;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v3, v0, Lax/bd/v0;->X:Lax/a0/a;

    .line 49
    #@31
    .line 50
    invoke-virtual {v3, v1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v6

    #@35
    .line 54
    check-cast v6, Ljava/lang/Long;

    .line 55
    #@37
    .line 56
    iget-wide v7, p0, Lax/bd/a0;->X:J

    .line 57
    #@39
    .line 58
    if-nez v6, :cond_0

    .line 59
    #@3b
    .line 60
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 61
    .line 62
    #@3e
    .line 63
    iget-object v1, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 64
    #@40
    .line 65
    const-string v3, "First ad unit exposure time was never set"

    .line 66
    #@42
    .line 67
    invoke-virtual {v1, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    goto :goto_0

    #@46
    .line 71
    :cond_0
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 72
    .line 73
    #@49
    .line 74
    move-result-wide v9

    #@4a
    .line 75
    sub-long v9, v7, v9

    .line 76
    #@4c
    .line 77
    invoke-virtual {v3, v1}, Lax/a0/s;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {v0, v1, v9, v10, v5}, Lax/bd/v0;->n(Ljava/lang/String;JLax/bd/j6;)V

    .line 81
    .line 82
    #@52
    .line 83
    :goto_0
    invoke-virtual {v2}, Lax/a0/s;->isEmpty()Z

    .line 84
    .line 85
    #@55
    .line 86
    move-result v1

    #@56
    .line 87
    if-eqz v1, :cond_2

    .line 88
    #@58
    .line 89
    iget-wide v1, v0, Lax/bd/v0;->Z:J

    .line 90
    #@5a
    .line 91
    const-wide/16 v9, 0x0

    .line 92
    #@5c
    .line 93
    cmp-long v3, v1, v9

    .line 94
    #@5e
    .line 95
    if-nez v3, :cond_1

    .line 96
    #@60
    .line 97
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 98
    .line 99
    #@63
    .line 100
    iget-object v0, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 101
    #@65
    .line 102
    const-string v1, "First ad exposure time was never set"

    .line 103
    #@67
    .line 104
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 105
    .line 106
    #@6a
    .line 107
    return-void

    #@6b
    .line 108
    :cond_1
    sub-long/2addr v7, v1

    #@6c
    .line 109
    invoke-virtual {v0, v7, v8, v5}, Lax/bd/v0;->m(JLax/bd/j6;)V

    .line 110
    .line 111
    #@6f
    .line 112
    iput-wide v9, v0, Lax/bd/v0;->Z:J

    .line 113
    #@71
    .line 114
    :cond_2
    return-void

    #@72
    .line 115
    :cond_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v0

    #@76
    .line 119
    invoke-virtual {v2, v1, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    #@79
    .line 122
    return-void

    #@7a
    .line 123
    :cond_4
    iget-object v0, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 124
    #@7c
    .line 125
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 126
    .line 127
    #@7f
    .line 128
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 129
    #@81
    .line 130
    const-string v2, "Call to endAdUnitExposure for unknown ad unit id"

    .line 131
    #@83
    .line 132
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    #@86
    .line 135
    return-void
.end method
