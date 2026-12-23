# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 28 registers

.class public final synthetic Lax/bd/z3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Lax/bd/j8;

.field public final synthetic Z:Lax/bd/k1;

.field public final synthetic q:Lax/bd/e4;


# direct methods
.method public synthetic constructor <init>(Lax/bd/e4;Ljava/lang/String;Lax/bd/j8;Lax/bd/k1;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/z3;->q:Lax/bd/e4;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/z3;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/z3;->Y:Lax/bd/j8;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bd/z3;->Z:Lax/bd/k1;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 27

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    iget-object v0, v1, Lax/bd/z3;->Z:Lax/bd/k1;

    .line 4
    #@4
    .line 5
    iget-object v2, v1, Lax/bd/z3;->q:Lax/bd/e4;

    .line 6
    #@6
    .line 7
    iget-object v2, v2, Lax/bd/e4;->e:Lax/bd/b9;

    .line 8
    #@8
    .line 9
    invoke-virtual {v2}, Lax/bd/b9;->A()V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v3

    #@f
    .line 16
    invoke-virtual {v3}, Lax/bd/z2;->i()V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {v2}, Lax/bd/b9;->l0()V

    .line 20
    .line 21
    #@15
    .line 22
    iget-object v3, v2, Lax/bd/b9;->Y:Lax/bd/v;

    .line 23
    #@17
    .line 24
    invoke-static {v3}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 25
    .line 26
    #@1a
    .line 27
    sget-object v4, Lax/bd/a1;->B:Lax/bd/z0;

    .line 28
    #@1c
    .line 29
    const/4 v5, 0x0

    #@1d
    .line 30
    invoke-virtual {v4, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v4

    #@21
    .line 34
    check-cast v4, Ljava/lang/Integer;

    .line 35
    #@23
    .line 36
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    #@26
    .line 39
    move-result v4

    #@27
    .line 40
    iget-object v6, v1, Lax/bd/z3;->X:Ljava/lang/String;

    .line 41
    #@29
    .line 42
    iget-object v7, v1, Lax/bd/z3;->Y:Lax/bd/j8;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v3, v6, v7, v4}, Lax/bd/v;->n(Ljava/lang/String;Lax/bd/j8;I)Ljava/util/List;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v3

    #@2f
    .line 48
    new-instance v4, Ljava/util/ArrayList;

    .line 49
    #@31
    .line 50
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v3

    #@38
    .line 57
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v7

    #@3c
    .line 61
    if-eqz v7, :cond_7

    .line 62
    #@3e
    .line 63
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v7

    #@42
    .line 67
    check-cast v7, Lax/bd/d9;

    .line 68
    #@44
    .line 69
    iget-object v8, v7, Lax/bd/d9;->c:Ljava/lang/String;

    .line 70
    #@46
    .line 71
    iget-wide v9, v7, Lax/bd/d9;->h:J

    .line 72
    #@48
    .line 73
    iget-wide v11, v7, Lax/bd/d9;->a:J

    .line 74
    #@4a
    .line 75
    invoke-virtual {v2, v6, v8}, Lax/bd/b9;->s(Ljava/lang/String;Ljava/lang/String;)Z

    .line 76
    .line 77
    #@4d
    .line 78
    move-result v8

    #@4e
    .line 79
    if-nez v8, :cond_0

    .line 80
    #@50
    .line 81
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v8

    #@54
    .line 85
    iget-object v8, v8, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 86
    #@56
    .line 87
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v9

    #@5a
    .line 91
    iget-object v7, v7, Lax/bd/d9;->c:Ljava/lang/String;

    .line 92
    #@5c
    .line 93
    const-string v10, "[sgtm] batch skipped due to destination in backoff. appId, rowId, url"

    .line 94
    #@5e
    .line 95
    invoke-virtual {v8, v10, v6, v9, v7}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    #@61
    .line 98
    goto :goto_0

    #@62
    .line 99
    :cond_0
    iget v8, v7, Lax/bd/d9;->i:I

    .line 100
    #@64
    .line 101
    if-gtz v8, :cond_1

    .line 102
    #@66
    .line 103
    move-object/from16 v16, v6

    .line 104
    #@68
    .line 105
    goto :goto_1

    #@69
    .line 106
    :cond_1
    sget-object v13, Lax/bd/a1;->z:Lax/bd/z0;

    .line 107
    #@6b
    .line 108
    invoke-virtual {v13, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v13

    #@6f
    .line 112
    check-cast v13, Ljava/lang/Integer;

    .line 113
    #@71
    .line 114
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    #@74
    .line 117
    move-result v13

    #@75
    .line 118
    if-le v8, v13, :cond_2

    .line 119
    #@77
    .line 120
    move-object v7, v6

    #@78
    .line 121
    goto/16 :goto_6

    .line 122
    #@7a
    .line 123
    :cond_2
    sget-object v13, Lax/bd/a1;->x:Lax/bd/z0;

    .line 124
    #@7c
    .line 125
    invoke-virtual {v13, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object v13

    #@80
    .line 129
    check-cast v13, Ljava/lang/Long;

    .line 130
    #@82
    .line 131
    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    .line 132
    .line 133
    #@85
    .line 134
    move-result-wide v13

    #@86
    .line 135
    add-int/lit8 v8, v8, -0x1

    .line 136
    #@88
    .line 137
    const-wide/16 v15, 0x1

    .line 138
    #@8a
    .line 139
    shl-long/2addr v15, v8

    #@8b
    .line 140
    mul-long v13, v13, v15

    .line 141
    #@8d
    .line 142
    sget-object v8, Lax/bd/a1;->y:Lax/bd/z0;

    .line 143
    #@8f
    .line 144
    invoke-virtual {v8, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object v8

    #@93
    .line 148
    check-cast v8, Ljava/lang/Long;

    .line 149
    #@95
    .line 150
    move-object/from16 v16, v6

    .line 151
    #@97
    .line 152
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-wide v5

    #@9b
    .line 156
    invoke-static {v13, v14, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 157
    .line 158
    #@9e
    .line 159
    move-result-wide v5

    #@9f
    .line 160
    invoke-virtual {v2}, Lax/bd/b9;->g()Lax/nc/c;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v8

    #@a3
    .line 164
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    #@a6
    .line 167
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 168
    .line 169
    #@a9
    .line 170
    move-result-wide v13

    #@aa
    .line 171
    add-long/2addr v5, v9

    #@ab
    .line 172
    cmp-long v8, v13, v5

    .line 173
    #@ad
    .line 174
    if-ltz v8, :cond_6

    .line 175
    #@af
    .line 176
    :goto_1
    new-instance v5, Landroid/os/Bundle;

    .line 177
    #@b1
    .line 178
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 179
    .line 180
    #@b4
    .line 181
    iget-object v6, v7, Lax/bd/d9;->d:Ljava/util/HashMap;

    .line 182
    #@b6
    .line 183
    invoke-virtual {v6}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object v6

    #@ba
    .line 187
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    #@bd
    .line 190
    move-result-object v6

    #@be
    .line 191
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    #@c1
    .line 194
    move-result v8

    #@c2
    .line 195
    if-eqz v8, :cond_3

    .line 196
    #@c4
    .line 197
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v8

    #@c8
    .line 201
    check-cast v8, Ljava/util/Map$Entry;

    .line 202
    #@ca
    .line 203
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 204
    .line 205
    #@cd
    .line 206
    move-result-object v9

    #@ce
    .line 207
    check-cast v9, Ljava/lang/String;

    .line 208
    #@d0
    .line 209
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 210
    .line 211
    #@d3
    .line 212
    move-result-object v8

    #@d4
    .line 213
    check-cast v8, Ljava/lang/String;

    .line 214
    #@d6
    .line 215
    invoke-virtual {v5, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    #@d9
    .line 218
    goto :goto_2

    #@da
    .line 219
    :cond_3
    iget-wide v8, v7, Lax/bd/d9;->a:J

    .line 220
    #@dc
    .line 221
    iget-object v6, v7, Lax/bd/d9;->b:Lax/xc/s5;

    .line 222
    #@de
    .line 223
    iget-object v10, v7, Lax/bd/d9;->c:Ljava/lang/String;

    .line 224
    #@e0
    .line 225
    iget-object v11, v7, Lax/bd/d9;->e:Lax/bd/i6;

    .line 226
    #@e2
    .line 227
    iget-wide v12, v7, Lax/bd/d9;->g:J

    .line 228
    #@e4
    .line 229
    new-instance v17, Lax/bd/h8;

    .line 230
    #@e6
    .line 231
    invoke-virtual {v6}, Lax/xc/x7;->e()[B

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v20

    #@ea
    .line 235
    iget-byte v6, v11, Lax/bd/i6;->q:B

    .line 236
    #@ec
    .line 237
    const-string v26, ""

    .line 238
    #@ee
    .line 239
    move-object/from16 v22, v5

    .line 240
    #@f0
    .line 241
    move/from16 v23, v6

    .line 242
    #@f2
    .line 243
    move-wide/from16 v18, v8

    .line 244
    #@f4
    .line 245
    move-object/from16 v21, v10

    .line 246
    #@f6
    .line 247
    move-wide/from16 v24, v12

    .line 248
    #@f8
    .line 249
    invoke-direct/range {v17 .. v26}, Lax/bd/h8;-><init>(J[BLjava/lang/String;Landroid/os/Bundle;IJLjava/lang/String;)V

    .line 250
    .line 251
    #@fb
    .line 252
    move-object/from16 v5, v17

    .line 253
    #@fd
    .line 254
    :try_start_0
    invoke-static {}, Lax/xc/s5;->x()Lax/xc/q5;

    .line 255
    .line 256
    #@100
    .line 257
    move-result-object v6

    #@101
    .line 258
    iget-object v7, v5, Lax/bd/h8;->X:[B

    .line 259
    #@103
    .line 260
    invoke-static {v6, v7}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 261
    .line 262
    #@106
    .line 263
    move-result-object v6

    #@107
    .line 264
    check-cast v6, Lax/xc/q5;

    .line 265
    #@109
    .line 266
    const/4 v7, 0x0

    #@10a
    .line 267
    :goto_3
    iget-object v8, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 268
    #@10c
    .line 269
    check-cast v8, Lax/xc/s5;

    .line 270
    #@10e
    .line 271
    invoke-virtual {v8}, Lax/xc/s5;->r()I

    .line 272
    .line 273
    #@111
    .line 274
    move-result v8

    #@112
    .line 275
    if-ge v7, v8, :cond_4

    .line 276
    #@114
    .line 277
    iget-object v8, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 278
    #@116
    .line 279
    check-cast v8, Lax/xc/s5;

    .line 280
    #@118
    .line 281
    invoke-virtual {v8, v7}, Lax/xc/s5;->s(I)Lax/xc/u5;

    .line 282
    .line 283
    #@11b
    .line 284
    move-result-object v8

    #@11c
    .line 285
    invoke-virtual {v8}, Lax/xc/g9;->k()Lax/xc/c9;

    .line 286
    .line 287
    #@11f
    .line 288
    move-result-object v8

    #@120
    .line 289
    check-cast v8, Lax/xc/t5;

    .line 290
    #@122
    .line 291
    invoke-virtual {v2}, Lax/bd/b9;->g()Lax/nc/c;

    .line 292
    .line 293
    #@125
    .line 294
    move-result-object v9

    #@126
    .line 295
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    #@129
    .line 298
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 299
    .line 300
    #@12c
    .line 301
    move-result-wide v9

    #@12d
    .line 302
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    .line 303
    .line 304
    #@130
    .line 305
    iget-object v11, v8, Lax/xc/c9;->X:Lax/xc/g9;

    .line 306
    #@132
    .line 307
    check-cast v11, Lax/xc/u5;

    .line 308
    #@134
    .line 309
    invoke-virtual {v11, v9, v10}, Lax/xc/u5;->g0(J)V

    .line 310
    .line 311
    #@137
    .line 312
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 313
    .line 314
    #@13a
    .line 315
    iget-object v9, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 316
    #@13c
    .line 317
    check-cast v9, Lax/xc/s5;

    .line 318
    #@13e
    .line 319
    invoke-virtual {v8}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 320
    .line 321
    #@141
    .line 322
    move-result-object v8

    #@142
    .line 323
    check-cast v8, Lax/xc/u5;

    .line 324
    #@144
    .line 325
    invoke-virtual {v9, v7, v8}, Lax/xc/s5;->z(ILax/xc/u5;)V

    .line 326
    .line 327
    #@147
    .line 328
    add-int/lit8 v7, v7, 0x1

    .line 329
    #@149
    .line 330
    goto :goto_3

    #@14a
    .line 331
    :cond_4
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 332
    .line 333
    #@14d
    .line 334
    move-result-object v7

    #@14e
    .line 335
    check-cast v7, Lax/xc/s5;

    .line 336
    #@150
    .line 337
    invoke-virtual {v7}, Lax/xc/x7;->e()[B

    .line 338
    .line 339
    #@153
    .line 340
    move-result-object v7

    #@154
    .line 341
    iput-object v7, v5, Lax/bd/h8;->X:[B

    .line 342
    #@156
    .line 343
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 344
    .line 345
    #@159
    .line 346
    move-result-object v7

    #@15a
    .line 347
    invoke-virtual {v7}, Lax/bd/w1;->o()Ljava/lang/String;

    .line 348
    .line 349
    #@15d
    .line 350
    move-result-object v7

    #@15e
    .line 351
    const/4 v8, 0x2

    #@15f
    .line 352
    invoke-static {v7, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 353
    .line 354
    #@162
    .line 355
    move-result v7

    #@163
    .line 356
    if-eqz v7, :cond_5

    .line 357
    #@165
    .line 358
    iget-object v7, v2, Lax/bd/b9;->p0:Lax/bd/e9;

    .line 359
    #@167
    .line 360
    invoke-static {v7}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 361
    .line 362
    #@16a
    .line 363
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 364
    .line 365
    #@16d
    .line 366
    move-result-object v6

    #@16e
    .line 367
    check-cast v6, Lax/xc/s5;

    .line 368
    #@170
    .line 369
    invoke-virtual {v7, v6}, Lax/bd/e9;->G(Lax/xc/s5;)Ljava/lang/String;

    .line 370
    .line 371
    #@173
    .line 372
    move-result-object v6

    #@174
    .line 373
    iput-object v6, v5, Lax/bd/h8;->p0:Ljava/lang/String;
    :try_end_0
    .catch Lax/xc/p9; {:try_start_0 .. :try_end_0} :catch_0

    .line 374
    #@176
    .line 375
    :cond_5
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 376
    .line 377
    #@179
    .line 378
    move-object/from16 v6, v16

    .line 379
    #@17b
    .line 380
    :goto_4
    const/4 v5, 0x0

    #@17c
    .line 381
    goto/16 :goto_0

    .line 382
    #@17e
    .line 383
    :catch_0
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 384
    .line 385
    #@181
    .line 386
    move-result-object v5

    #@182
    .line 387
    iget-object v5, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 388
    #@184
    .line 389
    const-string v6, "Failed to parse queued batch. appId"

    .line 390
    #@186
    .line 391
    move-object/from16 v7, v16

    .line 392
    #@188
    .line 393
    invoke-virtual {v5, v7, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 394
    .line 395
    #@18b
    .line 396
    :goto_5
    move-object v6, v7

    #@18c
    .line 397
    goto :goto_4

    #@18d
    .line 398
    :cond_6
    move-object/from16 v7, v16

    .line 399
    #@18f
    .line 400
    :goto_6
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 401
    .line 402
    #@192
    .line 403
    move-result-object v5

    #@193
    .line 404
    iget-object v5, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 405
    #@195
    .line 406
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 407
    .line 408
    #@198
    .line 409
    move-result-object v6

    #@199
    .line 410
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 411
    .line 412
    #@19c
    .line 413
    move-result-object v8

    #@19d
    .line 414
    const-string v9, "[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis"

    .line 415
    #@19f
    .line 416
    invoke-virtual {v5, v9, v7, v6, v8}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 417
    .line 418
    #@1a2
    .line 419
    goto :goto_5

    #@1a3
    .line 420
    :cond_7
    move-object v7, v6

    #@1a4
    .line 421
    new-instance v3, Lax/bd/l8;

    .line 422
    #@1a6
    .line 423
    invoke-direct {v3, v4}, Lax/bd/l8;-><init>(Ljava/util/ArrayList;)V

    .line 424
    .line 425
    #@1a9
    .line 426
    :try_start_1
    invoke-interface {v0, v3}, Lax/bd/k1;->A0(Lax/bd/l8;)V

    .line 427
    .line 428
    #@1ac
    .line 429
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 430
    .line 431
    #@1af
    .line 432
    move-result-object v0

    #@1b0
    .line 433
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 434
    #@1b2
    .line 435
    const-string v4, "[sgtm] Sending queued upload batches to client. appId, count"

    .line 436
    #@1b4
    .line 437
    iget-object v3, v3, Lax/bd/l8;->q:Ljava/util/List;

    .line 438
    #@1b6
    .line 439
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 440
    .line 441
    #@1b9
    .line 442
    move-result v3

    #@1ba
    .line 443
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 444
    .line 445
    #@1bd
    .line 446
    move-result-object v3

    #@1be
    .line 447
    invoke-virtual {v0, v4, v7, v3}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 448
    .line 449
    #@1c1
    .line 450
    goto :goto_7

    #@1c2
    .line 451
    :catch_1
    move-exception v0

    #@1c3
    .line 452
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 453
    .line 454
    #@1c6
    .line 455
    move-result-object v2

    #@1c7
    .line 456
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 457
    #@1c9
    .line 458
    const-string v3, "[sgtm] Failed to return upload batches for app"

    .line 459
    #@1cb
    .line 460
    invoke-virtual {v2, v3, v7, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 461
    .line 462
    #@1ce
    .line 463
    :goto_7
    return-void
.end method
