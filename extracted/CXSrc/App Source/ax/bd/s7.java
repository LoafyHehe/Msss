# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 11 registers

.class public final synthetic Lax/bd/s7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lax/bd/t7;


# direct methods
.method public synthetic constructor <init>(Lax/bd/t7;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/s7;->q:Lax/bd/t7;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/s7;->q:Lax/bd/t7;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/t7;->Y:Lax/bd/q2;

    .line 4
    #@4
    .line 5
    iget-object v1, v1, Lax/bd/q2;->b:Lax/bd/f4;

    .line 6
    #@6
    .line 7
    check-cast v1, Lax/bd/x7;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v2, Lax/bd/d3;

    .line 15
    #@f
    .line 16
    iget-object v3, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 17
    #@11
    .line 18
    iget-object v4, v2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 19
    #@13
    .line 20
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-object v5, v3, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 24
    #@18
    .line 25
    const-string v6, "Application going to the background"

    .line 26
    #@1a
    .line 27
    invoke-virtual {v5, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 28
    .line 29
    #@1d
    .line 30
    iget-object v5, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 31
    #@1f
    .line 32
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object v5, v5, Lax/bd/k2;->B0:Lax/bd/f2;

    .line 36
    #@24
    .line 37
    const/4 v6, 0x1

    #@25
    .line 38
    invoke-virtual {v5, v6}, Lax/bd/f2;->b(Z)V

    .line 39
    .line 40
    #@28
    .line 41
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 42
    .line 43
    #@2b
    .line 44
    iput-boolean v6, v1, Lax/bd/x7;->Z:Z

    .line 45
    #@2d
    .line 46
    iget-object v5, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v5}, Lax/bd/l;->w()Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v7

    #@33
    .line 52
    if-nez v7, :cond_0

    .line 53
    #@35
    .line 54
    iget-wide v7, v0, Lax/bd/t7;->X:J

    .line 55
    #@37
    .line 56
    iget-object v1, v1, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 57
    #@39
    .line 58
    const/4 v9, 0x0

    #@3a
    .line 59
    invoke-virtual {v1, v7, v8, v9, v9}, Lax/bd/v7;->a(JZZ)Z

    .line 60
    .line 61
    #@3d
    .line 62
    iget-object v1, v1, Lax/bd/v7;->c:Lax/bd/u7;

    .line 63
    #@3f
    .line 64
    invoke-virtual {v1}, Lax/bd/y;->c()V

    .line 65
    .line 66
    #@42
    .line 67
    :cond_0
    iget-wide v0, v0, Lax/bd/t7;->q:J

    .line 68
    #@44
    .line 69
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 70
    .line 71
    #@47
    .line 72
    iget-object v7, v3, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 73
    #@49
    .line 74
    const-string v8, "Application backgrounded at: timestamp_millis"

    .line 75
    #@4b
    .line 76
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object v0

    #@4f
    .line 80
    invoke-virtual {v7, v0, v8}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    iget-object v0, v2, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 84
    #@54
    .line 85
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 86
    .line 87
    #@57
    .line 88
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 89
    .line 90
    #@5a
    .line 91
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    check-cast v1, Lax/bd/d3;

    .line 94
    #@5e
    .line 95
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 96
    .line 97
    #@61
    .line 98
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v0

    #@65
    .line 102
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 103
    .line 104
    #@68
    .line 105
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 106
    .line 107
    #@6b
    .line 108
    invoke-virtual {v0}, Lax/bd/k7;->p()Z

    .line 109
    .line 110
    #@6e
    .line 111
    move-result v7

    #@6f
    .line 112
    if-nez v7, :cond_1

    .line 113
    #@71
    .line 114
    goto :goto_0

    #@72
    .line 115
    :cond_1
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    check-cast v0, Lax/bd/d3;

    .line 118
    #@76
    .line 119
    iget-object v0, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 120
    #@78
    .line 121
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 122
    .line 123
    #@7b
    .line 124
    invoke-virtual {v0}, Lax/bd/j9;->Q()I

    .line 125
    .line 126
    #@7e
    .line 127
    move-result v0

    #@7f
    .line 128
    const v7, 0x3b3a8

    .line 129
    .line 130
    #@82
    .line 131
    if-lt v0, v7, :cond_2

    .line 132
    #@84
    .line 133
    :goto_0
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object v0

    #@88
    .line 137
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 138
    .line 139
    #@8b
    .line 140
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 141
    .line 142
    #@8e
    .line 143
    invoke-virtual {v0, v6}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 144
    .line 145
    #@91
    .line 146
    move-result-object v1

    #@92
    .line 147
    new-instance v6, Lax/bd/o3;

    .line 148
    #@94
    .line 149
    const/4 v7, 0x2

    #@95
    .line 150
    invoke-direct {v6, v0, v1, v7}, Lax/bd/o3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 151
    .line 152
    #@98
    .line 153
    invoke-virtual {v0, v6}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 154
    .line 155
    #@9b
    .line 156
    :cond_2
    const/4 v0, 0x0

    #@9c
    .line 157
    sget-object v1, Lax/bd/a1;->O0:Lax/bd/z0;

    .line 158
    #@9e
    .line 159
    invoke-virtual {v5, v0, v1}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 160
    .line 161
    #@a1
    .line 162
    move-result v0

    #@a2
    .line 163
    if-eqz v0, :cond_4

    .line 164
    #@a4
    .line 165
    iget-object v0, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 166
    #@a6
    .line 167
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 168
    .line 169
    #@a9
    .line 170
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 171
    .line 172
    #@ac
    .line 173
    move-result-object v1

    #@ad
    .line 174
    iget-object v6, v5, Lax/bd/l;->Y:Ljava/lang/String;

    .line 175
    #@af
    .line 176
    invoke-virtual {v0, v1, v6}, Lax/bd/j9;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 177
    .line 178
    #@b2
    .line 179
    move-result v0

    #@b3
    .line 180
    if-eqz v0, :cond_3

    .line 181
    #@b5
    .line 182
    const-wide/16 v0, 0x3e8

    .line 183
    #@b7
    .line 184
    goto :goto_1

    #@b8
    .line 185
    :cond_3
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 186
    .line 187
    #@bb
    .line 188
    move-result-object v0

    #@bc
    .line 189
    sget-object v1, Lax/bd/a1;->E:Lax/bd/z0;

    .line 190
    #@be
    .line 191
    invoke-virtual {v5, v0, v1}, Lax/bd/l;->p(Ljava/lang/String;Lax/bd/z0;)J

    .line 192
    .line 193
    #@c1
    .line 194
    move-result-wide v0

    #@c2
    .line 195
    :goto_1
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 196
    .line 197
    #@c5
    .line 198
    iget-object v3, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 199
    #@c7
    .line 200
    const-string v4, "[sgtm] Scheduling batch upload with minimum latency in millis"

    .line 201
    #@c9
    .line 202
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 203
    .line 204
    #@cc
    .line 205
    move-result-object v5

    #@cd
    .line 206
    invoke-virtual {v3, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    #@d0
    .line 209
    iget-object v3, v2, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 210
    #@d2
    .line 211
    invoke-static {v3}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 212
    .line 213
    #@d5
    .line 214
    iget-object v2, v2, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 215
    #@d7
    .line 216
    invoke-virtual {v2, v0, v1}, Lax/bd/g6;->m(J)V

    .line 217
    .line 218
    #@da
    .line 219
    :cond_4
    return-void
.end method
