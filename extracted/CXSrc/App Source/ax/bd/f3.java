# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 4 methods • 0 annotations • max 10 registers

.class public final Lax/bd/f3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/k7;Lax/bd/l9;)V
    .locals 1

    #@0
    const/4 v0, 0x2

    #@1
    iput-byte v0, p0, Lax/bd/f3;->q:B

    #@3
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    #@8
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    #@b
    iput-object p1, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    #@d
    return-void
.end method

.method public constructor <init>(Lax/bd/z5;Lax/xc/i1;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/f3;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 15
    iput-byte p3, p0, Lax/bd/f3;->q:B

    #@2
    iput-object p2, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/f3;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/fd/v;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/fd/v;->X:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    monitor-enter v0

    #@c
    .line 13
    :try_start_0
    iget-object v1, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v1, Lax/fd/v;

    .line 16
    #@10
    .line 17
    iget-object v1, v1, Lax/fd/v;->Y:Lax/fd/f;

    .line 18
    #@12
    .line 19
    iget-object v2, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    check-cast v2, Lax/fd/i;

    .line 22
    #@16
    .line 23
    invoke-virtual {v2}, Lax/fd/i;->i()Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v2

    #@1a
    .line 27
    invoke-interface {v1, v2}, Lax/fd/f;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    #@1d
    .line 30
    monitor-exit v0

    #@1e
    .line 31
    return-void

    #@1f
    .line 32
    :catchall_0
    move-exception v1

    #@20
    .line 33
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@21
    .line 34
    throw v1

    #@22
    .line 35
    :pswitch_0
    iget-object v0, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    check-cast v0, Lax/bd/k7;

    .line 38
    #@26
    .line 39
    iget-object v1, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 40
    #@28
    .line 41
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 42
    #@2a
    .line 43
    check-cast v2, Lax/bd/d3;

    .line 44
    #@2c
    .line 45
    if-nez v1, :cond_0

    .line 46
    #@2e
    .line 47
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 48
    #@30
    .line 49
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 50
    .line 51
    #@33
    .line 52
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 53
    #@35
    .line 54
    const-string v1, "Failed to send consent settings to service"

    .line 55
    #@37
    .line 56
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 57
    .line 58
    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :cond_0
    :try_start_1
    iget-object v3, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    .line 61
    #@3d
    .line 62
    check-cast v3, Lax/bd/l9;

    .line 63
    #@3f
    .line 64
    invoke-interface {v1, v3}, Lax/bd/e1;->w1(Lax/bd/l9;)V

    .line 65
    .line 66
    #@42
    .line 67
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 68
    .line 69
    #@45
    .line 70
    goto :goto_0

    #@46
    .line 71
    :catch_0
    move-exception v0

    #@47
    .line 72
    iget-object v1, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 73
    #@49
    .line 74
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 78
    #@4e
    .line 79
    const-string v2, "Failed to send consent settings to the service"

    .line 80
    #@50
    .line 81
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    #@53
    .line 84
    :goto_0
    return-void

    #@54
    .line 85
    :pswitch_1
    iget-object v0, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    .line 86
    #@56
    .line 87
    check-cast v0, Lax/xc/i1;

    .line 88
    #@58
    .line 89
    iget-object v1, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    .line 90
    #@5a
    .line 91
    check-cast v1, Lax/bd/z5;

    .line 92
    #@5c
    .line 93
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 94
    #@5e
    .line 95
    check-cast v2, Lax/bd/d3;

    .line 96
    #@60
    .line 97
    iget-object v2, v2, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 98
    #@62
    .line 99
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 100
    .line 101
    #@65
    .line 102
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 103
    #@67
    .line 104
    check-cast v2, Lax/bd/d3;

    .line 105
    #@69
    .line 106
    iget-object v3, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 107
    #@6b
    .line 108
    iget-object v4, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 109
    #@6d
    .line 110
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 111
    .line 112
    #@70
    .line 113
    invoke-virtual {v3}, Lax/bd/k2;->p()Lax/bd/l4;

    .line 114
    .line 115
    #@73
    .line 116
    move-result-object v3

    #@74
    .line 117
    sget-object v5, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 118
    #@76
    .line 119
    invoke-virtual {v3, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 120
    .line 121
    #@79
    .line 122
    move-result v3

    #@7a
    .line 123
    const/4 v5, 0x0

    #@7b
    .line 124
    if-nez v3, :cond_2

    .line 125
    #@7d
    .line 126
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 127
    #@7f
    .line 128
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 129
    .line 130
    #@82
    .line 131
    iget-object v2, v2, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 132
    #@84
    .line 133
    const-string v3, "Analytics storage consent denied; will not get session id"

    .line 134
    #@86
    .line 135
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 136
    .line 137
    #@89
    .line 138
    :cond_1
    :goto_1
    move-object v2, v5

    #@8a
    .line 139
    goto :goto_2

    #@8b
    .line 140
    :cond_2
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 141
    .line 142
    #@8e
    .line 143
    iget-object v2, v2, Lax/bd/d3;->t0:Lax/nc/c;

    .line 144
    #@90
    .line 145
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    #@93
    .line 148
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 149
    .line 150
    #@96
    .line 151
    move-result-wide v2

    #@97
    .line 152
    invoke-virtual {v4, v2, v3}, Lax/bd/k2;->s(J)Z

    .line 153
    .line 154
    #@9a
    .line 155
    move-result v2

    #@9b
    .line 156
    if-nez v2, :cond_1

    .line 157
    #@9d
    .line 158
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 159
    .line 160
    #@a0
    .line 161
    iget-object v2, v4, Lax/bd/k2;->z0:Lax/bd/h2;

    .line 162
    #@a2
    .line 163
    invoke-virtual {v2}, Lax/bd/h2;->a()J

    .line 164
    .line 165
    #@a5
    .line 166
    move-result-wide v2

    #@a6
    .line 167
    const-wide/16 v6, 0x0

    .line 168
    #@a8
    .line 169
    cmp-long v8, v2, v6

    .line 170
    #@aa
    .line 171
    if-nez v8, :cond_3

    .line 172
    #@ac
    .line 173
    goto :goto_1

    #@ad
    .line 174
    :cond_3
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 175
    .line 176
    #@b0
    .line 177
    iget-object v2, v4, Lax/bd/k2;->z0:Lax/bd/h2;

    .line 178
    #@b2
    .line 179
    invoke-virtual {v2}, Lax/bd/h2;->a()J

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-wide v2

    #@b6
    .line 183
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object v2

    #@ba
    .line 187
    :goto_2
    if-eqz v2, :cond_4

    .line 188
    #@bc
    .line 189
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 190
    #@be
    .line 191
    check-cast v1, Lax/bd/d3;

    .line 192
    #@c0
    .line 193
    iget-object v1, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 194
    #@c2
    .line 195
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 196
    .line 197
    #@c5
    .line 198
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-wide v2

    #@c9
    .line 202
    invoke-virtual {v1, v0, v2, v3}, Lax/bd/j9;->T(Lax/xc/i1;J)V

    .line 203
    .line 204
    #@cc
    .line 205
    goto :goto_3

    #@cd
    .line 206
    :cond_4
    :try_start_2
    invoke-interface {v0, v5}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 207
    .line 208
    #@d0
    .line 209
    goto :goto_3

    #@d1
    .line 210
    :catch_1
    move-exception v0

    #@d2
    .line 211
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 212
    #@d4
    .line 213
    check-cast v1, Lax/bd/d3;

    .line 214
    #@d6
    .line 215
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 216
    #@d8
    .line 217
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 218
    .line 219
    #@db
    .line 220
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 221
    #@dd
    .line 222
    const-string v2, "getSessionId failed with exception"

    .line 223
    #@df
    .line 224
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    #@e2
    .line 227
    :goto_3
    return-void

    #@e3
    .line 228
    :pswitch_2
    iget-object v0, p0, Lax/bd/f3;->Y:Ljava/lang/Object;

    .line 229
    #@e5
    .line 230
    check-cast v0, Lax/bd/e4;

    .line 231
    #@e7
    .line 232
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 233
    #@e9
    .line 234
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 235
    .line 236
    #@ec
    .line 237
    iget-object v1, p0, Lax/bd/f3;->X:Ljava/lang/Object;

    .line 238
    #@ee
    .line 239
    check-cast v1, Lax/bd/l9;

    .line 240
    #@f0
    .line 241
    invoke-virtual {v0, v1}, Lax/bd/b9;->X(Lax/bd/l9;)V

    .line 242
    .line 243
    #@f3
    .line 244
    return-void

    #@f4
    .line 245
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
