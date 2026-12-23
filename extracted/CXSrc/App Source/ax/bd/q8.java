# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 10 registers

.class public final Lax/bd/q8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lax/bd/b9;


# direct methods
.method public constructor <init>(Lax/bd/b9;Lax/bd/c9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/q8;->q:Lax/bd/b9;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/q8;->q:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    new-instance v1, Lax/bd/n2;

    .line 11
    #@b
    .line 12
    invoke-direct {v1, v0}, Lax/bd/n2;-><init>(Lax/bd/b9;)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object v1, v0, Lax/bd/b9;->t0:Lax/bd/n2;

    .line 16
    #@10
    .line 17
    new-instance v1, Lax/bd/v;

    .line 18
    #@12
    .line 19
    invoke-direct {v1, v0}, Lax/bd/v;-><init>(Lax/bd/b9;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v1}, Lax/bd/n8;->k()V

    .line 23
    .line 24
    #@18
    .line 25
    iput-object v1, v0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 26
    #@1a
    .line 27
    iget-object v1, v0, Lax/bd/b9;->q:Lax/bd/u2;

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v2

    #@20
    .line 33
    invoke-static {v1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 34
    .line 35
    #@23
    .line 36
    iput-object v1, v2, Lax/bd/l;->Z:Lax/bd/k;

    .line 37
    #@25
    .line 38
    new-instance v1, Lax/bd/m7;

    .line 39
    #@27
    .line 40
    invoke-direct {v1, v0}, Lax/bd/m7;-><init>(Lax/bd/b9;)V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {v1}, Lax/bd/n8;->k()V

    .line 44
    .line 45
    #@2d
    .line 46
    iput-object v1, v0, Lax/bd/b9;->r0:Lax/bd/m7;

    .line 47
    #@2f
    .line 48
    new-instance v1, Lax/bd/e;

    .line 49
    #@31
    .line 50
    invoke-direct {v1, v0}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {v1}, Lax/bd/n8;->k()V

    .line 54
    .line 55
    #@37
    .line 56
    iput-object v1, v0, Lax/bd/b9;->o0:Lax/bd/e;

    .line 57
    #@39
    .line 58
    new-instance v1, Lax/bd/f6;

    .line 59
    #@3b
    .line 60
    invoke-direct {v1, v0}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {v1}, Lax/bd/n8;->k()V

    .line 64
    .line 65
    #@41
    .line 66
    iput-object v1, v0, Lax/bd/b9;->q0:Lax/bd/f6;

    .line 67
    #@43
    .line 68
    new-instance v1, Lax/bd/f8;

    .line 69
    #@45
    .line 70
    invoke-direct {v1, v0}, Lax/bd/f8;-><init>(Lax/bd/b9;)V

    .line 71
    .line 72
    #@48
    .line 73
    invoke-virtual {v1}, Lax/bd/n8;->k()V

    .line 74
    .line 75
    #@4b
    .line 76
    iput-object v1, v0, Lax/bd/b9;->n0:Lax/bd/f8;

    .line 77
    #@4d
    .line 78
    new-instance v1, Lax/bd/e2;

    .line 79
    #@4f
    .line 80
    invoke-direct {v1, v0}, Lax/bd/e2;-><init>(Lax/bd/b9;)V

    .line 81
    .line 82
    #@52
    .line 83
    iput-object v1, v0, Lax/bd/b9;->Z:Lax/bd/e2;

    .line 84
    #@54
    .line 85
    iget v1, v0, Lax/bd/b9;->A0:I

    .line 86
    #@56
    .line 87
    iget v2, v0, Lax/bd/b9;->B0:I

    .line 88
    #@58
    .line 89
    if-eq v1, v2, :cond_0

    .line 90
    #@5a
    .line 91
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v1

    #@5e
    .line 95
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 96
    #@60
    .line 97
    iget v2, v0, Lax/bd/b9;->A0:I

    .line 98
    #@62
    .line 99
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v2

    #@66
    .line 103
    iget v3, v0, Lax/bd/b9;->B0:I

    .line 104
    #@68
    .line 105
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v3

    #@6c
    .line 109
    const-string v4, "Not all upload components initialized"

    .line 110
    #@6e
    .line 111
    invoke-virtual {v1, v4, v2, v3}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    #@71
    .line 114
    :cond_0
    iget-object v1, v0, Lax/bd/b9;->v0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 115
    #@73
    .line 116
    const/4 v2, 0x1

    #@74
    .line 117
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 118
    .line 119
    #@77
    .line 120
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v1

    #@7b
    .line 124
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 125
    #@7d
    .line 126
    const-string v2, "UploadController is now fully initialized"

    .line 127
    #@7f
    .line 128
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 129
    .line 130
    #@82
    .line 131
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v1

    #@86
    .line 135
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 136
    .line 137
    #@89
    .line 138
    iget-object v1, v0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 139
    #@8b
    .line 140
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 141
    .line 142
    #@8e
    .line 143
    invoke-virtual {v1}, Lax/bd/v;->s()V

    .line 144
    .line 145
    #@91
    .line 146
    iget-object v1, v0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 147
    #@93
    .line 148
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 149
    .line 150
    #@96
    .line 151
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 152
    .line 153
    #@99
    .line 154
    invoke-virtual {v1}, Lax/bd/n8;->j()V

    .line 155
    .line 156
    #@9c
    .line 157
    invoke-virtual {v1}, Lax/bd/v;->T()Z

    .line 158
    .line 159
    #@9f
    .line 160
    move-result v2

    #@a0
    .line 161
    const-wide/16 v3, 0x0

    .line 162
    #@a2
    .line 163
    if-eqz v2, :cond_2

    .line 164
    #@a4
    .line 165
    sget-object v2, Lax/bd/a1;->w0:Lax/bd/z0;

    .line 166
    #@a6
    .line 167
    const/4 v5, 0x0

    #@a7
    .line 168
    invoke-virtual {v2, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    #@aa
    .line 171
    move-result-object v6

    #@ab
    .line 172
    check-cast v6, Ljava/lang/Long;

    .line 173
    #@ad
    .line 174
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 175
    .line 176
    #@b0
    .line 177
    move-result-wide v6

    #@b1
    .line 178
    cmp-long v8, v6, v3

    .line 179
    #@b3
    .line 180
    if-nez v8, :cond_1

    .line 181
    #@b5
    .line 182
    goto :goto_0

    #@b6
    .line 183
    :cond_1
    invoke-virtual {v1}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object v6

    #@ba
    .line 187
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 188
    #@bc
    .line 189
    check-cast v1, Lax/bd/d3;

    .line 190
    #@be
    .line 191
    iget-object v7, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 192
    #@c0
    .line 193
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    #@c3
    .line 196
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 197
    .line 198
    #@c6
    .line 199
    move-result-wide v7

    #@c7
    .line 200
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 201
    .line 202
    #@ca
    .line 203
    move-result-object v7

    #@cb
    .line 204
    invoke-virtual {v2, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    #@ce
    .line 207
    move-result-object v2

    #@cf
    .line 208
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 209
    .line 210
    #@d2
    .line 211
    move-result-object v2

    #@d3
    .line 212
    filled-new-array {v7, v2}, [Ljava/lang/String;

    .line 213
    .line 214
    #@d6
    .line 215
    move-result-object v2

    #@d7
    .line 216
    const-string v5, "trigger_uris"

    .line 217
    #@d9
    .line 218
    const-string v7, "abs(timestamp_millis - ?) > cast(? as integer)"

    .line 219
    #@db
    .line 220
    invoke-virtual {v6, v5, v7, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 221
    .line 222
    #@de
    .line 223
    move-result v2

    #@df
    .line 224
    if-lez v2, :cond_2

    .line 225
    #@e1
    .line 226
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 227
    #@e3
    .line 228
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 229
    .line 230
    #@e6
    .line 231
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 232
    #@e8
    .line 233
    const-string v5, "Deleted stale trigger uris. rowsDeleted"

    .line 234
    #@ea
    .line 235
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    #@ed
    .line 238
    move-result-object v2

    #@ee
    .line 239
    invoke-virtual {v1, v2, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    .line 241
    #@f1
    .line 242
    :cond_2
    :goto_0
    iget-object v1, v0, Lax/bd/b9;->r0:Lax/bd/m7;

    .line 243
    #@f3
    .line 244
    iget-object v1, v1, Lax/bd/m7;->q0:Lax/bd/h2;

    .line 245
    #@f5
    .line 246
    invoke-virtual {v1}, Lax/bd/h2;->a()J

    .line 247
    .line 248
    #@f8
    .line 249
    move-result-wide v1

    #@f9
    .line 250
    cmp-long v5, v1, v3

    .line 251
    #@fb
    .line 252
    if-nez v5, :cond_3

    .line 253
    #@fd
    .line 254
    iget-object v1, v0, Lax/bd/b9;->r0:Lax/bd/m7;

    .line 255
    #@ff
    .line 256
    iget-object v1, v1, Lax/bd/m7;->q0:Lax/bd/h2;

    .line 257
    #@101
    .line 258
    invoke-virtual {v0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 259
    .line 260
    #@104
    .line 261
    move-result-object v2

    #@105
    .line 262
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    #@108
    .line 265
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 266
    .line 267
    #@10b
    .line 268
    move-result-wide v2

    #@10c
    .line 269
    invoke-virtual {v1, v2, v3}, Lax/bd/h2;->b(J)V

    .line 270
    .line 271
    #@10f
    .line 272
    :cond_3
    invoke-virtual {v0}, Lax/bd/b9;->L()V

    .line 273
    .line 274
    #@112
    .line 275
    return-void
.end method
