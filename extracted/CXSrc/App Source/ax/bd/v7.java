# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 12 registers

.class public final Lax/bd/v7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:J

.field public final c:Lax/bd/u7;

.field public final synthetic d:Lax/bd/x7;


# direct methods
.method public constructor <init>(Lax/bd/x7;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/v7;->d:Lax/bd/x7;

    .line 5
    #@5
    .line 6
    new-instance v0, Lax/bd/u7;

    .line 7
    #@7
    .line 8
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    check-cast p1, Lax/bd/d3;

    .line 11
    #@b
    .line 12
    invoke-direct {v0, p0, p1}, Lax/bd/u7;-><init>(Lax/bd/v7;Lax/bd/h4;)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object v0, p0, Lax/bd/v7;->c:Lax/bd/u7;

    .line 16
    #@10
    .line 17
    iget-object p1, p1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 18
    #@12
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    #@15
    .line 22
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 23
    .line 24
    #@18
    .line 25
    move-result-wide v0

    #@19
    .line 26
    iput-wide v0, p0, Lax/bd/v7;->a:J

    .line 27
    #@1b
    .line 28
    iput-wide v0, p0, Lax/bd/v7;->b:J

    .line 29
    #@1d
    .line 30
    return-void
.end method


# virtual methods
.method public final a(JZZ)Z
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/v7;->d:Lax/bd/x7;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v0, Lax/bd/d3;

    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lax/bd/d3;->a()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v1

    #@10
    .line 17
    iget-object v2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 18
    #@12
    .line 19
    if-eqz v1, :cond_0

    .line 20
    #@14
    .line 21
    iget-object v1, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 22
    #@16
    .line 23
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object v1, v1, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 27
    #@1b
    .line 28
    iget-object v3, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    #@20
    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    #@23
    .line 36
    move-result-wide v3

    #@24
    .line 37
    invoke-virtual {v1, v3, v4}, Lax/bd/h2;->b(J)V

    .line 38
    .line 39
    #@27
    .line 40
    :cond_0
    iget-wide v3, p0, Lax/bd/v7;->a:J

    .line 41
    #@29
    .line 42
    sub-long v3, p1, v3

    .line 43
    #@2b
    .line 44
    if-nez p3, :cond_2

    .line 45
    #@2d
    .line 46
    const-wide/16 v5, 0x3e8

    .line 47
    #@2f
    .line 48
    cmp-long p3, v3, v5

    .line 49
    #@31
    .line 50
    if-ltz p3, :cond_1

    .line 51
    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :cond_1
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 54
    .line 55
    #@37
    .line 56
    iget-object p1, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 57
    #@39
    .line 58
    const-string p2, "Screen exposed for less than 1000 ms. Event not sent. time"

    .line 59
    #@3b
    .line 60
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p3

    #@3f
    .line 64
    invoke-virtual {p1, p3, p2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    const/4 p1, 0x0

    #@43
    .line 68
    return p1

    #@44
    .line 69
    :cond_2
    :goto_0
    if-nez p4, :cond_3

    .line 70
    #@46
    .line 71
    iget-wide v3, p0, Lax/bd/v7;->b:J

    .line 72
    #@48
    .line 73
    sub-long v3, p1, v3

    .line 74
    #@4a
    .line 75
    iput-wide p1, p0, Lax/bd/v7;->b:J

    .line 76
    #@4c
    .line 77
    :cond_3
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 78
    .line 79
    #@4f
    .line 80
    iget-object p3, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 81
    #@51
    .line 82
    const-string v1, "Recording user engagement, ms"

    .line 83
    #@53
    .line 84
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v2

    #@57
    .line 88
    invoke-virtual {p3, v2, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    new-instance p3, Landroid/os/Bundle;

    .line 92
    #@5c
    .line 93
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 94
    .line 95
    #@5f
    .line 96
    const-string v1, "_et"

    .line 97
    #@61
    .line 98
    invoke-virtual {p3, v1, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 99
    .line 100
    #@64
    .line 101
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 102
    #@66
    .line 103
    invoke-virtual {v1}, Lax/bd/l;->w()Z

    .line 104
    .line 105
    #@69
    .line 106
    move-result v1

    #@6a
    .line 107
    const/4 v2, 0x1

    #@6b
    .line 108
    xor-int/2addr v1, v2

    #@6c
    .line 109
    iget-object v3, v0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 110
    #@6e
    .line 111
    invoke-static {v3}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 112
    .line 113
    #@71
    .line 114
    invoke-virtual {v3, v1}, Lax/bd/q6;->o(Z)Lax/bd/j6;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v1

    #@75
    .line 118
    invoke-static {v1, p3, v2}, Lax/bd/j9;->b0(Lax/bd/j6;Landroid/os/Bundle;Z)V

    .line 119
    .line 120
    #@78
    .line 121
    if-nez p4, :cond_4

    .line 122
    #@7a
    .line 123
    iget-object p4, v0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 124
    #@7c
    .line 125
    invoke-static {p4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 126
    .line 127
    #@7f
    .line 128
    const-string v0, "auto"

    .line 129
    #@81
    .line 130
    const-string v1, "_e"

    .line 131
    #@83
    .line 132
    invoke-virtual {p4, v0, v1, p3}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 133
    .line 134
    #@86
    .line 135
    :cond_4
    iput-wide p1, p0, Lax/bd/v7;->a:J

    .line 136
    #@88
    .line 137
    iget-object p1, p0, Lax/bd/v7;->c:Lax/bd/u7;

    .line 138
    #@8a
    .line 139
    invoke-virtual {p1}, Lax/bd/y;->c()V

    .line 140
    .line 141
    #@8d
    .line 142
    sget-object p2, Lax/bd/a1;->r0:Lax/bd/z0;

    .line 143
    #@8f
    .line 144
    const/4 p3, 0x0

    #@90
    .line 145
    invoke-virtual {p2, p3}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    #@93
    .line 148
    move-result-object p2

    #@94
    .line 149
    check-cast p2, Ljava/lang/Long;

    .line 150
    #@96
    .line 151
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 152
    .line 153
    #@99
    .line 154
    move-result-wide p2

    #@9a
    .line 155
    invoke-virtual {p1, p2, p3}, Lax/bd/y;->b(J)V

    .line 156
    .line 157
    #@9d
    .line 158
    return v2
.end method
