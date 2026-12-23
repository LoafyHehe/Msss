# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 11 registers

.class public final Lax/bd/f5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/z5;

.field public final synthetic q:J


# direct methods
.method public constructor <init>(Lax/bd/z5;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p2, p0, Lax/bd/f5;->q:J

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/f5;->X:Lax/bd/z5;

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
    iget-object v0, p0, Lax/bd/f5;->X:Lax/bd/z5;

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
    iget-object v2, v2, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 19
    #@13
    .line 20
    const-string v3, "Resetting analytics data (FE)"

    .line 21
    #@15
    .line 22
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object v2, v1, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 26
    #@1a
    .line 27
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 31
    .line 32
    #@20
    .line 33
    iget-object v3, v2, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 34
    #@22
    .line 35
    iget-object v4, v3, Lax/bd/v7;->c:Lax/bd/u7;

    .line 36
    #@24
    .line 37
    invoke-virtual {v4}, Lax/bd/y;->c()V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v4, v3, Lax/bd/v7;->d:Lax/bd/x7;

    .line 41
    #@29
    .line 42
    iget-object v4, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 43
    #@2b
    .line 44
    check-cast v4, Lax/bd/d3;

    .line 45
    #@2d
    .line 46
    iget-object v4, v4, Lax/bd/d3;->t0:Lax/nc/c;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    #@32
    .line 51
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 52
    .line 53
    #@35
    .line 54
    move-result-wide v4

    #@36
    .line 55
    iput-wide v4, v3, Lax/bd/v7;->a:J

    .line 56
    #@38
    .line 57
    iput-wide v4, v3, Lax/bd/v7;->b:J

    .line 58
    #@3a
    .line 59
    invoke-virtual {v1}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v3

    #@3e
    .line 63
    invoke-virtual {v3}, Lax/bd/l1;->n()V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-virtual {v1}, Lax/bd/d3;->a()Z

    .line 67
    .line 68
    #@44
    .line 69
    move-result v3

    #@45
    .line 70
    xor-int/lit8 v3, v3, 0x1

    .line 71
    #@47
    .line 72
    iget-object v4, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 73
    #@49
    .line 74
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v5, v4, Lax/bd/k2;->o0:Lax/bd/h2;

    .line 78
    #@4e
    .line 79
    iget-wide v6, p0, Lax/bd/f5;->q:J

    .line 80
    #@50
    .line 81
    invoke-virtual {v5, v6, v7}, Lax/bd/h2;->b(J)V

    .line 82
    .line 83
    #@53
    .line 84
    iget-object v5, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 85
    #@55
    .line 86
    check-cast v5, Lax/bd/d3;

    .line 87
    #@57
    .line 88
    iget-object v6, v5, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 89
    #@59
    .line 90
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 91
    .line 92
    #@5c
    .line 93
    iget-object v6, v6, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 94
    #@5e
    .line 95
    invoke-virtual {v6}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v6

    #@62
    .line 99
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    #@65
    .line 102
    move-result v6

    #@66
    .line 103
    const/4 v7, 0x0

    #@67
    .line 104
    if-nez v6, :cond_0

    .line 105
    #@69
    .line 106
    iget-object v6, v4, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 107
    #@6b
    .line 108
    invoke-virtual {v6, v7}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 109
    .line 110
    #@6e
    .line 111
    :cond_0
    iget-object v6, v4, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 112
    #@70
    .line 113
    const-wide/16 v8, 0x0

    .line 114
    #@72
    .line 115
    invoke-virtual {v6, v8, v9}, Lax/bd/h2;->b(J)V

    .line 116
    .line 117
    #@75
    .line 118
    iget-object v6, v4, Lax/bd/k2;->z0:Lax/bd/h2;

    .line 119
    #@77
    .line 120
    invoke-virtual {v6, v8, v9}, Lax/bd/h2;->b(J)V

    .line 121
    .line 122
    #@7a
    .line 123
    iget-object v5, v5, Lax/bd/d3;->Z:Lax/bd/l;

    .line 124
    #@7c
    .line 125
    invoke-virtual {v5}, Lax/bd/l;->v()Z

    .line 126
    .line 127
    #@7f
    .line 128
    move-result v5

    #@80
    .line 129
    if-nez v5, :cond_1

    .line 130
    #@82
    .line 131
    invoke-virtual {v4, v3}, Lax/bd/k2;->r(Z)V

    .line 132
    .line 133
    #@85
    .line 134
    :cond_1
    iget-object v5, v4, Lax/bd/k2;->F0:Lax/bd/j2;

    .line 135
    #@87
    .line 136
    invoke-virtual {v5, v7}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 137
    .line 138
    #@8a
    .line 139
    iget-object v5, v4, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 140
    #@8c
    .line 141
    invoke-virtual {v5, v8, v9}, Lax/bd/h2;->b(J)V

    .line 142
    .line 143
    #@8f
    .line 144
    iget-object v4, v4, Lax/bd/k2;->H0:Lax/bd/g2;

    .line 145
    #@91
    .line 146
    invoke-virtual {v4, v7}, Lax/bd/g2;->b(Landroid/os/Bundle;)V

    .line 147
    .line 148
    #@94
    .line 149
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 150
    .line 151
    #@97
    .line 152
    move-result-object v4

    #@98
    .line 153
    invoke-virtual {v4}, Lax/bd/x0;->i()V

    .line 154
    .line 155
    #@9b
    .line 156
    invoke-virtual {v4}, Lax/bd/d1;->j()V

    .line 157
    .line 158
    #@9e
    .line 159
    const/4 v5, 0x0

    #@9f
    .line 160
    invoke-virtual {v4, v5}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v5

    #@a3
    .line 164
    invoke-virtual {v4}, Lax/bd/k7;->u()V

    .line 165
    .line 166
    #@a6
    .line 167
    iget-object v6, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 168
    #@a8
    .line 169
    check-cast v6, Lax/bd/d3;

    .line 170
    #@aa
    .line 171
    invoke-virtual {v6}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object v6

    #@ae
    .line 175
    invoke-virtual {v6}, Lax/bd/o1;->m()V

    .line 176
    .line 177
    #@b1
    .line 178
    new-instance v6, Lax/bd/x;

    .line 179
    #@b3
    .line 180
    const/4 v7, 0x2

    #@b4
    .line 181
    invoke-direct {v6, v4, v5, v7}, Lax/bd/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 182
    .line 183
    #@b7
    .line 184
    invoke-virtual {v4, v6}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 185
    .line 186
    #@ba
    .line 187
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 188
    .line 189
    #@bd
    .line 190
    iget-object v2, v2, Lax/bd/x7;->n0:Lax/bd/w7;

    .line 191
    #@bf
    .line 192
    invoke-virtual {v2}, Lax/bd/w7;->a()V

    .line 193
    .line 194
    #@c2
    .line 195
    iput-boolean v3, v0, Lax/bd/z5;->B0:Z

    .line 196
    #@c4
    .line 197
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v0

    #@c8
    .line 201
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 202
    #@ca
    .line 203
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 204
    .line 205
    #@cd
    .line 206
    invoke-virtual {v0, v1}, Lax/bd/k7;->m(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 207
    .line 208
    #@d0
    .line 209
    return-void
.end method
