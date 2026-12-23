# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 9 methods • 0 annotations • max 12 registers

.class public final Lax/bd/v4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/rf/b;
.implements Lax/jq/b;
.implements Lax/pg/a;


# instance fields
.field public X:Ljava/lang/Object;

.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lax/bd/z5;Lax/bd/c8;)V
    .locals 0

    #@0
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p2, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    #@5
    iput-object p1, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    #@7
    return-void
.end method

.method public constructor <init>(Lax/jq/r;Lax/i1/o$c;)V
    .locals 0

    #@0
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 18
    iput-object p1, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    #@5
    iput-object p2, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    #@7
    return-void
.end method

.method public synthetic constructor <init>(Lax/wc/e;)V
    .locals 0

    #@0
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    #@5
    return-void
.end method

.method public varargs constructor <init>([Lax/pg/a;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    new-instance p1, Lax/bd/p0;

    .line 7
    #@7
    .line 8
    const/4 v0, 0x6

    #@8
    .line 9
    invoke-direct {p1, v0}, Lax/bd/p0;-><init>(B)V

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 10

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/c8;

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v1, Lax/bd/z5;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 10
    .line 11
    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    iput-boolean v2, v1, Lax/bd/z5;->r0:Z

    .line 14
    #@e
    .line 15
    iget-object v3, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v3, Lax/bd/d3;

    .line 18
    #@12
    .line 19
    iget-object v4, v3, Lax/bd/d3;->Z:Lax/bd/l;

    .line 20
    #@14
    .line 21
    iget-object v5, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 22
    #@16
    .line 23
    sget-object v6, Lax/bd/a1;->U0:Lax/bd/z0;

    .line 24
    #@18
    .line 25
    const/4 v7, 0x0

    #@19
    .line 26
    invoke-virtual {v4, v7, v6}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v4

    #@1d
    .line 30
    const/4 v6, 0x2

    #@1e
    .line 31
    const/4 v8, 0x1

    #@1f
    .line 32
    if-eqz v4, :cond_5

    .line 33
    #@21
    .line 34
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v4

    #@25
    .line 38
    iput-boolean v2, v1, Lax/bd/z5;->w0:Z

    .line 39
    #@27
    .line 40
    if-nez v4, :cond_0

    .line 41
    #@29
    .line 42
    goto :goto_2

    #@2a
    .line 43
    :cond_0
    instance-of v2, p1, Ljava/lang/IllegalStateException;

    .line 44
    #@2c
    .line 45
    if-nez v2, :cond_3

    .line 46
    #@2e
    .line 47
    const-string v2, "garbage collected"

    .line 48
    #@30
    .line 49
    invoke-virtual {v4, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    #@33
    .line 52
    move-result v2

    #@34
    .line 53
    if-nez v2, :cond_3

    .line 54
    #@36
    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v2

    #@3a
    .line 59
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v2

    #@3e
    .line 63
    const-string v9, "ServiceUnavailableException"

    .line 64
    #@40
    .line 65
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    #@43
    .line 68
    move-result v2

    #@44
    .line 69
    if-eqz v2, :cond_1

    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :cond_1
    instance-of v2, p1, Ljava/lang/SecurityException;

    .line 73
    #@49
    .line 74
    if-eqz v2, :cond_5

    .line 75
    #@4b
    .line 76
    const-string v2, "READ_DEVICE_CONFIG"

    .line 77
    #@4d
    .line 78
    invoke-virtual {v4, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 79
    .line 80
    #@50
    .line 81
    move-result v2

    #@51
    .line 82
    if-eqz v2, :cond_2

    .line 83
    #@53
    .line 84
    goto :goto_2

    #@54
    .line 85
    :cond_2
    const/4 v6, 0x3

    #@55
    .line 86
    goto :goto_2

    #@56
    .line 87
    :cond_3
    :goto_0
    const-string v2, "Background"

    .line 88
    #@58
    .line 89
    invoke-virtual {v4, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result v2

    #@5c
    .line 93
    if-nez v2, :cond_4

    .line 94
    #@5e
    .line 95
    :goto_1
    const/4 v6, 0x1

    #@5f
    .line 96
    goto :goto_2

    #@60
    .line 97
    :cond_4
    iput-boolean v8, v1, Lax/bd/z5;->w0:Z

    .line 98
    #@62
    .line 99
    goto :goto_1

    #@63
    .line 100
    :cond_5
    :goto_2
    add-int/lit8 v6, v6, -0x1

    .line 101
    #@65
    .line 102
    if-eqz v6, :cond_9

    .line 103
    #@67
    .line 104
    if-eq v6, v8, :cond_6

    .line 105
    #@69
    .line 106
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 107
    .line 108
    #@6c
    .line 109
    iget-object v0, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 110
    #@6e
    .line 111
    invoke-virtual {v3}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v2

    #@72
    .line 115
    invoke-virtual {v2}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v2

    #@76
    .line 119
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object v2

    #@7a
    .line 123
    const-string v3, "registerTriggerAsync failed. Dropping URI. App ID, Throwable"

    .line 124
    #@7c
    .line 125
    invoke-virtual {v0, v3, v2, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    #@7f
    .line 128
    invoke-virtual {p0}, Lax/bd/v4;->f()V

    .line 129
    .line 130
    #@82
    .line 131
    iput v8, v1, Lax/bd/z5;->s0:I

    .line 132
    #@84
    .line 133
    invoke-virtual {v1}, Lax/bd/z5;->G()V

    .line 134
    .line 135
    #@87
    .line 136
    return-void

    #@88
    .line 137
    :cond_6
    invoke-virtual {v1}, Lax/bd/z5;->F()Ljava/util/PriorityQueue;

    .line 138
    .line 139
    #@8b
    .line 140
    move-result-object v2

    #@8c
    .line 141
    invoke-virtual {v2, v0}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    #@8f
    .line 144
    iget v0, v1, Lax/bd/z5;->s0:I

    .line 145
    #@91
    .line 146
    sget-object v2, Lax/bd/a1;->x0:Lax/bd/z0;

    .line 147
    #@93
    .line 148
    invoke-virtual {v2, v7}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object v2

    #@97
    .line 152
    check-cast v2, Ljava/lang/Integer;

    .line 153
    #@99
    .line 154
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 155
    .line 156
    #@9c
    .line 157
    move-result v2

    #@9d
    .line 158
    if-le v0, v2, :cond_7

    .line 159
    #@9f
    .line 160
    iput v8, v1, Lax/bd/z5;->s0:I

    .line 161
    #@a1
    .line 162
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 163
    .line 164
    #@a4
    .line 165
    iget-object v0, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 166
    #@a6
    .line 167
    invoke-virtual {v3}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 168
    .line 169
    #@a9
    .line 170
    move-result-object v1

    #@aa
    .line 171
    invoke-virtual {v1}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object v1

    #@ae
    .line 175
    invoke-static {v1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object v1

    #@b2
    .line 179
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-object p1

    #@b6
    .line 183
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object p1

    #@ba
    .line 187
    const-string v2, "registerTriggerAsync failed. May try later. App ID, throwable"

    .line 188
    #@bc
    .line 189
    invoke-virtual {v0, v2, v1, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    #@bf
    .line 192
    return-void

    #@c0
    .line 193
    :cond_7
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 194
    .line 195
    #@c3
    .line 196
    iget-object v0, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 197
    #@c5
    .line 198
    invoke-virtual {v3}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v2

    #@c9
    .line 202
    invoke-virtual {v2}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 203
    .line 204
    #@cc
    .line 205
    move-result-object v2

    #@cd
    .line 206
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v2

    #@d1
    .line 210
    iget v4, v1, Lax/bd/z5;->s0:I

    .line 211
    #@d3
    .line 212
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 213
    .line 214
    #@d6
    .line 215
    move-result-object v4

    #@d7
    .line 216
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 217
    .line 218
    #@da
    .line 219
    move-result-object v4

    #@db
    .line 220
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 221
    .line 222
    #@de
    .line 223
    move-result-object p1

    #@df
    .line 224
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 225
    .line 226
    #@e2
    .line 227
    move-result-object p1

    #@e3
    .line 228
    const-string v5, "registerTriggerAsync failed. App ID, delay in seconds, throwable"

    .line 229
    #@e5
    .line 230
    invoke-virtual {v0, v5, v2, v4, p1}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 231
    .line 232
    #@e8
    .line 233
    iget p1, v1, Lax/bd/z5;->s0:I

    .line 234
    #@ea
    .line 235
    iget-object v0, v1, Lax/bd/z5;->t0:Lax/bd/w4;

    .line 236
    #@ec
    .line 237
    if-nez v0, :cond_8

    .line 238
    #@ee
    .line 239
    new-instance v0, Lax/bd/w4;

    .line 240
    #@f0
    .line 241
    invoke-direct {v0, v1, v3}, Lax/bd/w4;-><init>(Lax/bd/z5;Lax/bd/h4;)V

    .line 242
    .line 243
    #@f3
    .line 244
    iput-object v0, v1, Lax/bd/z5;->t0:Lax/bd/w4;

    .line 245
    #@f5
    .line 246
    :cond_8
    int-to-long v2, p1

    #@f6
    .line 247
    const-wide/16 v4, 0x3e8

    .line 248
    #@f8
    .line 249
    mul-long v2, v2, v4

    .line 250
    #@fa
    .line 251
    invoke-virtual {v0, v2, v3}, Lax/bd/y;->b(J)V

    .line 252
    .line 253
    #@fd
    .line 254
    iget p1, v1, Lax/bd/z5;->s0:I

    .line 255
    #@ff
    .line 256
    add-int/2addr p1, p1

    #@100
    .line 257
    iput p1, v1, Lax/bd/z5;->s0:I

    .line 258
    #@102
    .line 259
    return-void

    #@103
    .line 260
    :cond_9
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 261
    .line 262
    #@106
    .line 263
    iget-object v2, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 264
    #@108
    .line 265
    invoke-virtual {v3}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 266
    .line 267
    #@10b
    .line 268
    move-result-object v3

    #@10c
    .line 269
    invoke-virtual {v3}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 270
    .line 271
    #@10f
    .line 272
    move-result-object v3

    #@110
    .line 273
    invoke-static {v3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 274
    .line 275
    #@113
    .line 276
    move-result-object v3

    #@114
    .line 277
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 278
    .line 279
    #@117
    .line 280
    move-result-object p1

    #@118
    .line 281
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 282
    .line 283
    #@11b
    .line 284
    move-result-object p1

    #@11c
    .line 285
    const-string v4, "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable"

    .line 286
    #@11e
    .line 287
    invoke-virtual {v2, v4, v3, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 288
    .line 289
    #@121
    .line 290
    iput v8, v1, Lax/bd/z5;->s0:I

    .line 291
    #@123
    .line 292
    invoke-virtual {v1}, Lax/bd/z5;->F()Ljava/util/PriorityQueue;

    .line 293
    .line 294
    #@126
    .line 295
    move-result-object p1

    #@127
    .line 296
    invoke-virtual {p1, v0}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    #@12a
    .line 299
    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 3

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast p1, Lax/bd/z5;

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Lax/bd/x0;->i()V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/v4;->f()V

    .line 9
    .line 10
    #@a
    .line 11
    const/4 v0, 0x0

    #@b
    .line 12
    iput-boolean v0, p1, Lax/bd/z5;->r0:Z

    .line 13
    #@d
    .line 14
    const/4 v0, 0x1

    #@e
    .line 15
    iput v0, p1, Lax/bd/z5;->s0:I

    .line 16
    #@10
    .line 17
    iget-object v0, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast v0, Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 22
    #@16
    .line 23
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 27
    #@1b
    .line 28
    iget-object v1, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    check-cast v1, Lax/bd/c8;

    .line 31
    #@1f
    .line 32
    const-string v2, "Successfully registered trigger URI"

    .line 33
    #@21
    .line 34
    iget-object v1, v1, Lax/bd/c8;->q:Ljava/lang/String;

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {p1}, Lax/bd/z5;->G()V

    .line 40
    .line 41
    #@29
    .line 42
    return-void
.end method

.method public d([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;
    .locals 6

    #@0
    .line 1
    array-length v0, p1

    #@1
    .line 2
    const/16 v1, 0x400

    .line 3
    #@3
    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    #@5
    .line 6
    return-object p1

    #@6
    .line 7
    :cond_0
    iget-object v0, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v0, [Lax/pg/a;

    .line 10
    #@a
    .line 11
    const/4 v2, 0x0

    #@b
    .line 12
    move-object v3, p1

    #@c
    .line 13
    :goto_0
    const/4 v4, 0x1

    #@d
    .line 14
    if-ge v2, v4, :cond_2

    .line 15
    #@f
    .line 16
    aget-object v4, v0, v2

    .line 17
    #@11
    .line 18
    array-length v5, v3

    #@12
    .line 19
    if-gt v5, v1, :cond_1

    .line 20
    #@14
    .line 21
    goto :goto_1

    #@15
    .line 22
    :cond_1
    invoke-interface {v4, p1}, Lax/pg/a;->d([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v3

    #@19
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_2
    :goto_1
    array-length p1, v3

    #@1d
    .line 30
    if-le p1, v1, :cond_3

    .line 31
    #@1f
    .line 32
    iget-object p1, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    .line 33
    #@21
    .line 34
    check-cast p1, Lax/bd/p0;

    .line 35
    #@23
    .line 36
    invoke-virtual {p1, v3}, Lax/bd/p0;->d([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p1

    #@27
    .line 40
    return-object p1

    #@28
    .line 41
    :cond_3
    return-object v3
.end method

.method public e(Lax/jq/c;Lax/pp/c;)Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    new-instance v0, Lax/xp/n;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/xp/n;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v1, Lax/jq/r;

    .line 9
    #@9
    .line 10
    new-instance v2, Lax/jq/p;

    .line 11
    #@b
    .line 12
    iget-object v3, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v3, Lax/i1/o$c;

    .line 15
    #@f
    .line 16
    invoke-direct {v2, v0, p1, v3}, Lax/jq/p;-><init>(Lax/xp/n;Lax/jq/c;Lax/i1/o$c;)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v2, p2}, Lax/jq/r;->e(Lax/jq/c;Lax/pp/c;)Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p1

    #@16
    .line 23
    sget-object p2, Lax/op/a;->q:Lax/op/a;

    .line 24
    #@18
    .line 25
    if-ne p1, p2, :cond_0

    .line 26
    #@1a
    .line 27
    return-object p1

    #@1b
    .line 28
    :cond_0
    sget-object p1, Lax/jp/m;->a:Lax/jp/m;

    .line 29
    #@1d
    .line 30
    return-object p1
.end method

.method public f()V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/v4;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/z5;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    iget-object v1, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 10
    #@a
    .line 11
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v1}, Lax/bd/k2;->o()Landroid/util/SparseArray;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    iget-object v2, p0, Lax/bd/v4;->q:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    check-cast v2, Lax/bd/c8;

    .line 21
    #@15
    .line 22
    iget v3, v2, Lax/bd/c8;->Y:I

    .line 23
    #@17
    .line 24
    iget-wide v4, v2, Lax/bd/c8;->X:J

    .line 25
    #@19
    .line 26
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v2

    #@1d
    .line 30
    invoke-virtual {v1, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 31
    .line 32
    #@20
    .line 33
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 34
    #@22
    .line 35
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 36
    .line 37
    #@25
    .line 38
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 39
    .line 40
    #@28
    .line 41
    move-result v2

    #@29
    .line 42
    new-array v2, v2, [I

    .line 43
    #@2b
    .line 44
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v3

    #@2f
    .line 48
    new-array v3, v3, [J

    .line 49
    #@31
    .line 50
    const/4 v4, 0x0

    #@32
    .line 51
    :goto_0
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 52
    .line 53
    #@35
    .line 54
    move-result v5

    #@36
    .line 55
    if-ge v4, v5, :cond_0

    .line 56
    #@38
    .line 57
    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->keyAt(I)I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v5

    #@3c
    .line 61
    aput v5, v2, v4

    .line 62
    #@3e
    .line 63
    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v5

    #@42
    .line 67
    check-cast v5, Ljava/lang/Long;

    .line 68
    #@44
    .line 69
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 70
    .line 71
    #@47
    .line 72
    move-result-wide v5

    #@48
    .line 73
    aput-wide v5, v3, v4

    .line 74
    #@4a
    .line 75
    add-int/lit8 v4, v4, 0x1

    .line 76
    #@4c
    .line 77
    goto :goto_0

    #@4d
    .line 78
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 79
    #@4f
    .line 80
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 81
    .line 82
    #@52
    .line 83
    const-string v4, "uriSources"

    .line 84
    #@54
    .line 85
    invoke-virtual {v1, v4, v2}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 86
    .line 87
    #@57
    .line 88
    const-string v2, "uriTimestamps"

    .line 89
    #@59
    .line 90
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 91
    .line 92
    #@5c
    .line 93
    iget-object v0, v0, Lax/bd/k2;->w0:Lax/bd/g2;

    .line 94
    #@5e
    .line 95
    invoke-virtual {v0, v1}, Lax/bd/g2;->b(Landroid/os/Bundle;)V

    .line 96
    .line 97
    #@61
    .line 98
    return-void
.end method
