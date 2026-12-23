# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 4 methods • 0 annotations • max 20 registers

.class public final Lax/bd/g3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/l9;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    iput-byte v0, p0, Lax/bd/g3;->q:B

    #@3
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/g3;->X:Ljava/lang/Object;

    #@8
    iput-object p1, p0, Lax/bd/g3;->Y:Ljava/lang/Object;

    #@a
    return-void
.end method

.method public constructor <init>(Lax/bd/q7;Lax/bd/b9;Ljava/lang/Runnable;)V
    .locals 0

    #@0
    const/4 p1, 0x2

    #@1
    iput-byte p1, p0, Lax/bd/g3;->q:B

    #@3
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/g3;->X:Ljava/lang/Object;

    #@8
    iput-object p3, p0, Lax/bd/g3;->Y:Ljava/lang/Object;

    #@a
    return-void
.end method

.method public synthetic constructor <init>(Lax/bd/z5;Landroid/os/Bundle;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/g3;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/g3;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/g3;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    iget-byte v1, v0, Lax/bd/g3;->q:B

    .line 4
    #@4
    .line 5
    iget-object v4, v0, Lax/bd/g3;->Y:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    iget-object v5, v0, Lax/bd/g3;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    packed-switch v1, :pswitch_data_0

    .line 10
    .line 11
    #@b
    .line 12
    check-cast v5, Lax/bd/b9;

    .line 13
    #@d
    .line 14
    invoke-virtual {v5}, Lax/bd/b9;->A()V

    .line 15
    .line 16
    #@10
    .line 17
    check-cast v4, Ljava/lang/Runnable;

    .line 18
    #@12
    .line 19
    invoke-virtual {v5}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v1

    #@16
    .line 23
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object v1, v5, Lax/bd/b9;->y0:Ljava/util/ArrayList;

    .line 27
    #@1b
    .line 28
    if-nez v1, :cond_0

    .line 29
    #@1d
    .line 30
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    #@1f
    .line 32
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    #@22
    .line 35
    iput-object v1, v5, Lax/bd/b9;->y0:Ljava/util/ArrayList;

    .line 36
    #@24
    .line 37
    :cond_0
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    #@27
    .line 40
    invoke-virtual {v5}, Lax/bd/b9;->q()V

    .line 41
    .line 42
    #@2a
    .line 43
    return-void

    #@2b
    .line 44
    :pswitch_0
    check-cast v5, Lax/bd/z5;

    .line 45
    #@2d
    .line 46
    check-cast v4, Landroid/os/Bundle;

    .line 47
    #@2f
    .line 48
    iget-object v6, v5, Lax/bd/z5;->F0:Lax/bd/i5;

    .line 49
    #@31
    .line 50
    iget-object v1, v5, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 51
    #@33
    .line 52
    check-cast v1, Lax/bd/d3;

    .line 53
    #@35
    .line 54
    invoke-virtual {v4}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v5

    #@39
    .line 58
    if-eqz v5, :cond_1

    .line 59
    #@3b
    .line 60
    move-object v5, v4

    #@3c
    .line 61
    goto/16 :goto_4

    .line 62
    #@3e
    .line 63
    :cond_1
    new-instance v5, Landroid/os/Bundle;

    .line 64
    #@40
    .line 65
    iget-object v7, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 66
    #@42
    .line 67
    iget-object v12, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 68
    #@44
    .line 69
    iget-object v13, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 70
    #@46
    .line 71
    iget-object v14, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 72
    #@48
    .line 73
    invoke-static {v7}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 74
    .line 75
    #@4b
    .line 76
    iget-object v7, v7, Lax/bd/k2;->H0:Lax/bd/g2;

    .line 77
    #@4d
    .line 78
    invoke-virtual {v7}, Lax/bd/g2;->a()Landroid/os/Bundle;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v7

    #@51
    .line 82
    invoke-direct {v5, v7}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 83
    .line 84
    #@54
    .line 85
    invoke-virtual {v4}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v7

    #@58
    .line 89
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    #@5b
    .line 92
    move-result-object v15

    #@5c
    .line 93
    :cond_2
    :goto_0
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    #@5f
    .line 96
    move-result v7

    #@60
    .line 97
    if-eqz v7, :cond_7

    .line 98
    #@62
    .line 99
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v7

    #@66
    .line 103
    check-cast v7, Ljava/lang/String;

    .line 104
    #@68
    .line 105
    invoke-virtual {v4, v7}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v8

    #@6c
    .line 109
    if-eqz v8, :cond_4

    .line 110
    #@6e
    .line 111
    instance-of v9, v8, Ljava/lang/String;

    .line 112
    #@70
    .line 113
    if-nez v9, :cond_4

    .line 114
    #@72
    .line 115
    instance-of v9, v8, Ljava/lang/Long;

    .line 116
    #@74
    .line 117
    if-nez v9, :cond_4

    .line 118
    #@76
    .line 119
    instance-of v9, v8, Ljava/lang/Double;

    .line 120
    #@78
    .line 121
    if-nez v9, :cond_4

    .line 122
    #@7a
    .line 123
    invoke-static {v12}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 124
    .line 125
    #@7d
    .line 126
    invoke-static {v8}, Lax/bd/j9;->s0(Ljava/lang/Object;)Z

    .line 127
    .line 128
    #@80
    .line 129
    move-result v9

    #@81
    .line 130
    if-eqz v9, :cond_3

    .line 131
    #@83
    .line 132
    const/4 v10, 0x0

    #@84
    .line 133
    const/4 v11, 0x0

    #@85
    .line 134
    move-object v9, v7

    #@86
    .line 135
    const/4 v7, 0x0

    #@87
    .line 136
    move-object/from16 v16, v8

    .line 137
    #@89
    .line 138
    const/16 v8, 0x1b

    .line 139
    #@8b
    .line 140
    move-object/from16 v17, v9

    .line 141
    #@8d
    .line 142
    const/4 v9, 0x0

    #@8e
    .line 143
    move-object/from16 v2, v16

    .line 144
    #@90
    .line 145
    move-object/from16 v3, v17

    .line 146
    #@92
    .line 147
    invoke-static/range {v6 .. v11}, Lax/bd/j9;->y(Lax/bd/i9;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 148
    .line 149
    #@95
    .line 150
    goto :goto_1

    #@96
    .line 151
    :cond_3
    move-object v3, v7

    #@97
    .line 152
    move-object v2, v8

    #@98
    .line 153
    :goto_1
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 154
    .line 155
    #@9b
    .line 156
    iget-object v7, v14, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 157
    #@9d
    .line 158
    const-string v8, "Invalid default event parameter type. Name, value"

    .line 159
    #@9f
    .line 160
    invoke-virtual {v7, v8, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 161
    .line 162
    #@a2
    .line 163
    goto :goto_0

    #@a3
    .line 164
    :cond_4
    move-object v3, v7

    #@a4
    .line 165
    move-object v2, v8

    #@a5
    .line 166
    invoke-static {v3}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 167
    .line 168
    #@a8
    .line 169
    move-result v7

    #@a9
    .line 170
    if-eqz v7, :cond_5

    .line 171
    #@ab
    .line 172
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 173
    .line 174
    #@ae
    .line 175
    iget-object v2, v14, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 176
    #@b0
    .line 177
    const-string v7, "Invalid default event parameter name. Name"

    .line 178
    #@b2
    .line 179
    invoke-virtual {v2, v3, v7}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    #@b5
    .line 182
    goto :goto_0

    #@b6
    .line 183
    :cond_5
    if-nez v2, :cond_6

    .line 184
    #@b8
    .line 185
    invoke-virtual {v5, v3}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 186
    .line 187
    #@bb
    .line 188
    goto :goto_0

    #@bc
    .line 189
    :cond_6
    invoke-static {v12}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 190
    .line 191
    #@bf
    .line 192
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    #@c2
    .line 195
    const/16 v7, 0x1f4

    .line 196
    #@c4
    .line 197
    const-string v8, "param"

    .line 198
    #@c6
    .line 199
    invoke-virtual {v12, v8, v3, v7, v2}, Lax/bd/j9;->t0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Z

    .line 200
    .line 201
    #@c9
    .line 202
    move-result v7

    #@ca
    .line 203
    if-eqz v7, :cond_2

    .line 204
    #@cc
    .line 205
    invoke-virtual {v12, v5, v3, v2}, Lax/bd/j9;->x(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 206
    .line 207
    #@cf
    .line 208
    goto :goto_0

    #@d0
    .line 209
    :cond_7
    invoke-static {v12}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 210
    .line 211
    #@d3
    .line 212
    iget-object v2, v13, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 213
    #@d5
    .line 214
    check-cast v2, Lax/bd/d3;

    .line 215
    #@d7
    .line 216
    iget-object v2, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 217
    #@d9
    .line 218
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 219
    .line 220
    #@dc
    .line 221
    const v3, 0xc02a560

    .line 222
    .line 223
    #@df
    .line 224
    invoke-virtual {v2, v3}, Lax/bd/j9;->P(I)Z

    .line 225
    .line 226
    #@e2
    .line 227
    move-result v2

    #@e3
    .line 228
    if-eqz v2, :cond_8

    .line 229
    #@e5
    .line 230
    const/16 v2, 0x64

    .line 231
    #@e7
    .line 232
    goto :goto_2

    #@e8
    .line 233
    :cond_8
    const/16 v2, 0x19

    .line 234
    #@ea
    .line 235
    :goto_2
    invoke-virtual {v5}, Landroid/os/BaseBundle;->size()I

    .line 236
    .line 237
    #@ed
    .line 238
    move-result v3

    #@ee
    .line 239
    if-gt v3, v2, :cond_9

    .line 240
    #@f0
    .line 241
    goto :goto_4

    #@f1
    .line 242
    :cond_9
    new-instance v3, Ljava/util/TreeSet;

    .line 243
    #@f3
    .line 244
    invoke-virtual {v5}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 245
    .line 246
    #@f6
    .line 247
    move-result-object v7

    #@f7
    .line 248
    invoke-direct {v3, v7}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 249
    .line 250
    #@fa
    .line 251
    invoke-virtual {v3}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 252
    .line 253
    #@fd
    .line 254
    move-result-object v3

    #@fe
    .line 255
    const/16 v18, 0x0

    .line 256
    #@100
    .line 257
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    #@103
    .line 260
    move-result v7

    #@104
    .line 261
    if-eqz v7, :cond_b

    .line 262
    #@106
    .line 263
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    #@109
    .line 266
    move-result-object v7

    #@10a
    .line 267
    check-cast v7, Ljava/lang/String;

    .line 268
    #@10c
    .line 269
    add-int/lit8 v8, v18, 0x1

    .line 270
    #@10e
    .line 271
    if-le v8, v2, :cond_a

    .line 272
    #@110
    .line 273
    invoke-virtual {v5, v7}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 274
    .line 275
    #@113
    .line 276
    :cond_a
    move/from16 v18, v8

    .line 277
    #@115
    .line 278
    goto :goto_3

    #@116
    .line 279
    :cond_b
    invoke-static {v12}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 280
    .line 281
    #@119
    .line 282
    const/4 v10, 0x0

    #@11a
    .line 283
    const/4 v11, 0x0

    #@11b
    .line 284
    const/4 v7, 0x0

    #@11c
    .line 285
    const/16 v8, 0x1a

    .line 286
    #@11e
    .line 287
    const/4 v9, 0x0

    #@11f
    .line 288
    invoke-static/range {v6 .. v11}, Lax/bd/j9;->y(Lax/bd/i9;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 289
    .line 290
    #@122
    .line 291
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 292
    .line 293
    #@125
    .line 294
    iget-object v2, v14, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 295
    #@127
    .line 296
    const-string v3, "Too many default event parameters set. Discarding beyond event parameter limit"

    .line 297
    #@129
    .line 298
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 299
    .line 300
    #@12c
    .line 301
    :goto_4
    iget-object v2, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 302
    #@12e
    .line 303
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 304
    .line 305
    #@131
    .line 306
    iget-object v2, v2, Lax/bd/k2;->H0:Lax/bd/g2;

    .line 307
    #@133
    .line 308
    invoke-virtual {v2, v5}, Lax/bd/g2;->b(Landroid/os/Bundle;)V

    .line 309
    .line 310
    #@136
    .line 311
    invoke-virtual {v4}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 312
    .line 313
    #@139
    .line 314
    move-result v2

    #@13a
    .line 315
    if-eqz v2, :cond_c

    .line 316
    #@13c
    .line 317
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 318
    #@13e
    .line 319
    sget-object v3, Lax/bd/a1;->X0:Lax/bd/z0;

    .line 320
    #@140
    .line 321
    const/4 v4, 0x0

    #@141
    .line 322
    invoke-virtual {v2, v4, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 323
    .line 324
    #@144
    .line 325
    move-result v2

    #@145
    .line 326
    if-eqz v2, :cond_d

    .line 327
    #@147
    .line 328
    :cond_c
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 329
    .line 330
    #@14a
    .line 331
    move-result-object v1

    #@14b
    .line 332
    invoke-virtual {v1, v5}, Lax/bd/k7;->n(Landroid/os/Bundle;)V

    .line 333
    .line 334
    #@14e
    .line 335
    :cond_d
    return-void

    #@14f
    .line 336
    :pswitch_1
    check-cast v4, Lax/bd/e4;

    .line 337
    #@151
    .line 338
    iget-object v1, v4, Lax/bd/e4;->e:Lax/bd/b9;

    .line 339
    #@153
    .line 340
    invoke-virtual {v1}, Lax/bd/b9;->A()V

    .line 341
    .line 342
    #@156
    .line 343
    check-cast v5, Lax/bd/l9;

    .line 344
    #@158
    .line 345
    invoke-virtual {v1}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 346
    .line 347
    #@15b
    .line 348
    move-result-object v2

    #@15c
    .line 349
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    .line 350
    .line 351
    #@15f
    .line 352
    invoke-virtual {v1}, Lax/bd/b9;->l0()V

    .line 353
    .line 354
    #@162
    .line 355
    invoke-static {v5}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 356
    .line 357
    #@165
    .line 358
    iget-object v2, v5, Lax/bd/l9;->q:Ljava/lang/String;

    .line 359
    #@167
    .line 360
    invoke-static {v2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 361
    .line 362
    #@16a
    .line 363
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 364
    .line 365
    #@16d
    .line 366
    move-result-object v3

    #@16e
    .line 367
    sget-object v4, Lax/bd/a1;->A0:Lax/bd/z0;

    .line 368
    #@170
    .line 369
    const/4 v6, 0x0

    #@171
    .line 370
    invoke-virtual {v3, v6, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 371
    .line 372
    #@174
    .line 373
    move-result v3

    #@175
    .line 374
    if-eqz v3, :cond_e

    .line 375
    #@177
    .line 376
    invoke-virtual {v1}, Lax/bd/b9;->g()Lax/nc/c;

    .line 377
    .line 378
    #@17a
    .line 379
    move-result-object v3

    #@17b
    .line 380
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    #@17e
    .line 383
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 384
    .line 385
    #@181
    .line 386
    move-result-wide v3

    #@182
    .line 387
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 388
    .line 389
    #@185
    .line 390
    move-result-object v7

    #@186
    .line 391
    sget-object v8, Lax/bd/a1;->j0:Lax/bd/z0;

    .line 392
    #@188
    .line 393
    invoke-virtual {v7, v6, v8}, Lax/bd/l;->q(Ljava/lang/String;Lax/bd/z0;)I

    .line 394
    .line 395
    #@18b
    .line 396
    move-result v7

    #@18c
    .line 397
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 398
    .line 399
    #@18f
    .line 400
    sget-object v8, Lax/bd/a1;->e:Lax/bd/z0;

    .line 401
    #@191
    .line 402
    invoke-virtual {v8, v6}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    #@194
    .line 405
    move-result-object v8

    #@195
    .line 406
    check-cast v8, Ljava/lang/Long;

    .line 407
    #@197
    .line 408
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 409
    .line 410
    #@19a
    .line 411
    move-result-wide v8

    #@19b
    .line 412
    sub-long/2addr v3, v8

    #@19c
    .line 413
    const/4 v8, 0x0

    #@19d
    .line 414
    :goto_5
    if-ge v8, v7, :cond_f

    .line 415
    #@19f
    .line 416
    invoke-virtual {v1, v3, v4, v6}, Lax/bd/b9;->G(JLjava/lang/String;)Z

    .line 417
    .line 418
    #@1a2
    .line 419
    move-result v9

    #@1a3
    .line 420
    if-eqz v9, :cond_f

    .line 421
    #@1a5
    .line 422
    add-int/lit8 v8, v8, 0x1

    .line 423
    #@1a7
    .line 424
    goto :goto_5

    #@1a8
    .line 425
    :cond_e
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 426
    .line 427
    #@1ab
    .line 428
    sget-object v3, Lax/bd/a1;->l:Lax/bd/z0;

    .line 429
    #@1ad
    .line 430
    invoke-virtual {v3, v6}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 431
    .line 432
    #@1b0
    .line 433
    move-result-object v3

    #@1b1
    .line 434
    check-cast v3, Ljava/lang/Integer;

    .line 435
    #@1b3
    .line 436
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 437
    .line 438
    #@1b6
    .line 439
    move-result v3

    #@1b7
    .line 440
    int-to-long v3, v3

    #@1b8
    .line 441
    const/4 v6, 0x0

    #@1b9
    .line 442
    :goto_6
    int-to-long v7, v6

    #@1ba
    .line 443
    cmp-long v9, v7, v3

    .line 444
    #@1bc
    .line 445
    if-gez v9, :cond_f

    .line 446
    #@1be
    .line 447
    const-wide/16 v7, 0x0

    .line 448
    #@1c0
    .line 449
    invoke-virtual {v1, v7, v8, v2}, Lax/bd/b9;->G(JLjava/lang/String;)Z

    .line 450
    .line 451
    #@1c3
    .line 452
    move-result v7

    #@1c4
    .line 453
    if-eqz v7, :cond_f

    .line 454
    #@1c6
    .line 455
    add-int/lit8 v6, v6, 0x1

    .line 456
    #@1c8
    .line 457
    goto :goto_6

    #@1c9
    .line 458
    :cond_f
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 459
    .line 460
    #@1cc
    .line 461
    move-result-object v3

    #@1cd
    .line 462
    sget-object v4, Lax/bd/a1;->B0:Lax/bd/z0;

    .line 463
    #@1cf
    .line 464
    const/4 v6, 0x0

    #@1d0
    .line 465
    invoke-virtual {v3, v6, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 466
    .line 467
    #@1d3
    .line 468
    move-result v3

    #@1d4
    .line 469
    if-eqz v3, :cond_10

    .line 470
    #@1d6
    .line 471
    invoke-virtual {v1}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 472
    .line 473
    #@1d9
    .line 474
    move-result-object v3

    #@1da
    .line 475
    invoke-virtual {v3}, Lax/bd/z2;->i()V

    .line 476
    .line 477
    #@1dd
    .line 478
    invoke-virtual {v1}, Lax/bd/b9;->F()V

    .line 479
    .line 480
    #@1e0
    .line 481
    :cond_10
    iget-object v3, v1, Lax/bd/b9;->s0:Lax/bd/p8;

    .line 482
    #@1e2
    .line 483
    iget v4, v5, Lax/bd/l9;->N0:I

    .line 484
    #@1e4
    .line 485
    invoke-static {v4}, Lax/f4/c;->d(I)I

    .line 486
    .line 487
    #@1e7
    .line 488
    move-result v4

    #@1e8
    .line 489
    invoke-virtual {v3}, Lax/bd/f4;->i()V

    .line 490
    .line 491
    #@1eb
    .line 492
    const/4 v5, 0x2

    #@1ec
    .line 493
    if-ne v4, v5, :cond_12

    .line 494
    #@1ee
    .line 495
    invoke-static {v2}, Lax/bd/p8;->l(Ljava/lang/String;)Z

    .line 496
    .line 497
    #@1f1
    .line 498
    move-result v4

    #@1f2
    .line 499
    if-eqz v4, :cond_11

    .line 500
    #@1f4
    .line 501
    goto :goto_7

    #@1f5
    .line 502
    :cond_11
    iget-object v3, v3, Lax/bd/g8;->X:Lax/bd/b9;

    .line 503
    #@1f7
    .line 504
    iget-object v3, v3, Lax/bd/b9;->q:Lax/bd/u2;

    .line 505
    #@1f9
    .line 506
    invoke-static {v3}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 507
    .line 508
    #@1fc
    .line 509
    invoke-virtual {v3, v2}, Lax/bd/u2;->u(Ljava/lang/String;)Lax/xc/f4;

    .line 510
    .line 511
    #@1ff
    .line 512
    move-result-object v3

    #@200
    .line 513
    if-eqz v3, :cond_12

    .line 514
    #@202
    .line 515
    invoke-virtual {v3}, Lax/xc/f4;->E()Z

    .line 516
    .line 517
    #@205
    .line 518
    move-result v4

    #@206
    .line 519
    if-eqz v4, :cond_12

    .line 520
    #@208
    .line 521
    invoke-virtual {v3}, Lax/xc/f4;->F()Lax/xc/o4;

    .line 522
    .line 523
    #@20b
    .line 524
    move-result-object v3

    #@20c
    .line 525
    invoke-virtual {v3}, Lax/xc/o4;->r()Ljava/lang/String;

    .line 526
    .line 527
    #@20f
    .line 528
    move-result-object v3

    #@210
    .line 529
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 530
    .line 531
    #@213
    .line 532
    move-result v3

    #@214
    .line 533
    if-nez v3, :cond_12

    .line 534
    #@216
    .line 535
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 536
    .line 537
    #@219
    .line 538
    move-result-object v3

    #@21a
    .line 539
    iget-object v3, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 540
    #@21c
    .line 541
    const-string v4, "[sgtm] Going background, trigger client side upload. appId"

    .line 542
    #@21e
    .line 543
    invoke-virtual {v3, v2, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 544
    .line 545
    #@221
    .line 546
    invoke-virtual {v1}, Lax/bd/b9;->g()Lax/nc/c;

    .line 547
    .line 548
    #@224
    .line 549
    move-result-object v3

    #@225
    .line 550
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 551
    .line 552
    #@228
    .line 553
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 554
    .line 555
    #@22b
    .line 556
    move-result-wide v3

    #@22c
    .line 557
    invoke-virtual {v1, v3, v4, v2}, Lax/bd/b9;->r(JLjava/lang/String;)V

    .line 558
    .line 559
    #@22f
    .line 560
    :cond_12
    :goto_7
    return-void

    #@230
    .line 561
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
