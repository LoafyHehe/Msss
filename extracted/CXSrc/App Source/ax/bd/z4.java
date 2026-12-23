# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 9 registers

.class public final Lax/bd/z4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:J

.field public final synthetic Y:Lax/bd/d1;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/x7;J)V
    .locals 1

    #@0
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bd/z4;->q:B

    #@3
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-wide p2, p0, Lax/bd/z4;->X:J

    #@8
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    #@b
    iput-object p1, p0, Lax/bd/z4;->Y:Lax/bd/d1;

    #@d
    return-void
.end method

.method public constructor <init>(Lax/bd/z5;J)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/z4;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-wide p2, p0, Lax/bd/z4;->X:J

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/z4;->Y:Lax/bd/d1;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/z4;->q:B

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/bd/z4;->X:J

    .line 4
    #@4
    .line 5
    iget-object v3, p0, Lax/bd/z4;->Y:Lax/bd/d1;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v3, Lax/bd/x7;

    .line 11
    #@b
    .line 12
    iget-object v0, v3, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 13
    #@d
    .line 14
    invoke-virtual {v3}, Lax/bd/x0;->i()V

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {v3}, Lax/bd/x7;->m()V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v4, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    check-cast v4, Lax/bd/d3;

    .line 23
    #@17
    .line 24
    iget-object v5, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 25
    #@19
    .line 26
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object v5, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 30
    #@1e
    .line 31
    const-string v6, "Activity resumed, time"

    .line 32
    #@20
    .line 33
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v7

    #@24
    .line 37
    invoke-virtual {v5, v7, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v5, v4, Lax/bd/d3;->Z:Lax/bd/l;

    .line 41
    #@29
    .line 42
    sget-object v6, Lax/bd/a1;->V0:Lax/bd/z0;

    .line 43
    #@2b
    .line 44
    const/4 v7, 0x0

    #@2c
    .line 45
    invoke-virtual {v5, v7, v6}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v6

    #@30
    .line 49
    if-eqz v6, :cond_1

    .line 50
    #@32
    .line 51
    invoke-virtual {v5}, Lax/bd/l;->w()Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v4

    #@36
    .line 55
    if-nez v4, :cond_0

    .line 56
    #@38
    .line 57
    iget-boolean v4, v3, Lax/bd/x7;->Z:Z

    .line 58
    #@3a
    .line 59
    if-eqz v4, :cond_3

    .line 60
    #@3c
    .line 61
    :cond_0
    iget-object v4, v0, Lax/bd/v7;->d:Lax/bd/x7;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v4}, Lax/bd/x0;->i()V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object v4, v0, Lax/bd/v7;->c:Lax/bd/u7;

    .line 67
    #@43
    .line 68
    invoke-virtual {v4}, Lax/bd/y;->c()V

    .line 69
    .line 70
    #@46
    .line 71
    iput-wide v1, v0, Lax/bd/v7;->a:J

    .line 72
    #@48
    .line 73
    iput-wide v1, v0, Lax/bd/v7;->b:J

    .line 74
    #@4a
    .line 75
    goto :goto_0

    #@4b
    .line 76
    :cond_1
    invoke-virtual {v5}, Lax/bd/l;->w()Z

    .line 77
    .line 78
    #@4e
    .line 79
    move-result v5

    #@4f
    .line 80
    if-nez v5, :cond_2

    .line 81
    #@51
    .line 82
    iget-object v4, v4, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 83
    #@53
    .line 84
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 85
    .line 86
    #@56
    .line 87
    iget-object v4, v4, Lax/bd/k2;->B0:Lax/bd/f2;

    .line 88
    #@58
    .line 89
    invoke-virtual {v4}, Lax/bd/f2;->a()Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result v4

    #@5c
    .line 93
    if-eqz v4, :cond_3

    .line 94
    #@5e
    .line 95
    :cond_2
    iget-object v4, v0, Lax/bd/v7;->d:Lax/bd/x7;

    .line 96
    #@60
    .line 97
    invoke-virtual {v4}, Lax/bd/x0;->i()V

    .line 98
    .line 99
    #@63
    .line 100
    iget-object v4, v0, Lax/bd/v7;->c:Lax/bd/u7;

    .line 101
    #@65
    .line 102
    invoke-virtual {v4}, Lax/bd/y;->c()V

    .line 103
    .line 104
    #@68
    .line 105
    iput-wide v1, v0, Lax/bd/v7;->a:J

    .line 106
    #@6a
    .line 107
    iput-wide v1, v0, Lax/bd/v7;->b:J

    .line 108
    #@6c
    .line 109
    :cond_3
    :goto_0
    iget-object v0, v3, Lax/bd/x7;->p0:Lax/bd/q2;

    .line 110
    #@6e
    .line 111
    iget-object v1, v0, Lax/bd/q2;->b:Lax/bd/f4;

    .line 112
    #@70
    .line 113
    check-cast v1, Lax/bd/x7;

    .line 114
    #@72
    .line 115
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 116
    .line 117
    #@75
    .line 118
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 119
    #@77
    .line 120
    check-cast v2, Lax/bd/d3;

    .line 121
    #@79
    .line 122
    iget-object v0, v0, Lax/bd/q2;->a:Ljava/lang/Object;

    .line 123
    #@7b
    .line 124
    check-cast v0, Lax/bd/t7;

    .line 125
    #@7d
    .line 126
    if-eqz v0, :cond_4

    .line 127
    #@7f
    .line 128
    iget-object v4, v1, Lax/bd/x7;->Y:Lax/xc/b1;

    .line 129
    #@81
    .line 130
    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 131
    .line 132
    #@84
    .line 133
    :cond_4
    iget-object v0, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 134
    #@86
    .line 135
    iget-object v4, v2, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 136
    #@88
    .line 137
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 138
    .line 139
    #@8b
    .line 140
    iget-object v0, v0, Lax/bd/k2;->B0:Lax/bd/f2;

    .line 141
    #@8d
    .line 142
    const/4 v5, 0x0

    #@8e
    .line 143
    invoke-virtual {v0, v5}, Lax/bd/f2;->b(Z)V

    .line 144
    .line 145
    #@91
    .line 146
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 147
    .line 148
    #@94
    .line 149
    iput-boolean v5, v1, Lax/bd/x7;->Z:Z

    .line 150
    #@96
    .line 151
    iget-object v0, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 152
    #@98
    .line 153
    sget-object v1, Lax/bd/a1;->U0:Lax/bd/z0;

    .line 154
    #@9a
    .line 155
    invoke-virtual {v0, v7, v1}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 156
    .line 157
    #@9d
    .line 158
    move-result v0

    #@9e
    .line 159
    if-eqz v0, :cond_5

    .line 160
    #@a0
    .line 161
    invoke-static {v4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 162
    .line 163
    #@a3
    .line 164
    iget-boolean v0, v4, Lax/bd/z5;->w0:Z

    .line 165
    #@a5
    .line 166
    if-eqz v0, :cond_5

    .line 167
    #@a7
    .line 168
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 169
    #@a9
    .line 170
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 171
    .line 172
    #@ac
    .line 173
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 174
    #@ae
    .line 175
    const-string v1, "Retrying trigger URI registration in foreground"

    .line 176
    #@b0
    .line 177
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 178
    .line 179
    #@b3
    .line 180
    invoke-static {v4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 181
    .line 182
    #@b6
    .line 183
    invoke-virtual {v4}, Lax/bd/z5;->G()V

    .line 184
    .line 185
    #@b9
    .line 186
    :cond_5
    iget-object v0, v3, Lax/bd/x7;->n0:Lax/bd/w7;

    .line 187
    #@bb
    .line 188
    iget-object v1, v0, Lax/bd/w7;->a:Lax/bd/x7;

    .line 189
    #@bd
    .line 190
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 191
    .line 192
    #@c0
    .line 193
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 194
    #@c2
    .line 195
    check-cast v1, Lax/bd/d3;

    .line 196
    #@c4
    .line 197
    invoke-virtual {v1}, Lax/bd/d3;->a()Z

    .line 198
    .line 199
    #@c7
    .line 200
    move-result v2

    #@c8
    .line 201
    if-nez v2, :cond_6

    .line 202
    #@ca
    .line 203
    goto :goto_1

    #@cb
    .line 204
    :cond_6
    iget-object v1, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 205
    #@cd
    .line 206
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    #@d0
    .line 209
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 210
    .line 211
    #@d3
    .line 212
    move-result-wide v1

    #@d4
    .line 213
    invoke-virtual {v0, v1, v2}, Lax/bd/w7;->b(J)V

    .line 214
    .line 215
    #@d7
    .line 216
    :goto_1
    return-void

    #@d8
    .line 217
    :pswitch_0
    check-cast v3, Lax/bd/z5;

    .line 218
    #@da
    .line 219
    iget-object v0, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 220
    #@dc
    .line 221
    check-cast v0, Lax/bd/d3;

    .line 222
    #@de
    .line 223
    iget-object v3, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 224
    #@e0
    .line 225
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 226
    .line 227
    #@e3
    .line 228
    iget-object v3, v3, Lax/bd/k2;->t0:Lax/bd/h2;

    .line 229
    #@e5
    .line 230
    invoke-virtual {v3, v1, v2}, Lax/bd/h2;->b(J)V

    .line 231
    .line 232
    #@e8
    .line 233
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 234
    #@ea
    .line 235
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 236
    .line 237
    #@ed
    .line 238
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 239
    #@ef
    .line 240
    const-string v3, "Session timeout duration set"

    .line 241
    #@f1
    .line 242
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 243
    .line 244
    #@f4
    .line 245
    move-result-object v1

    #@f5
    .line 246
    invoke-virtual {v0, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    #@f8
    .line 249
    return-void

    #@f9
    .line 250
    nop

    #@fa
    .line 251
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
