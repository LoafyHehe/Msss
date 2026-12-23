# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 0 annotations • max 37 registers

.class public final Lax/a0/m;
.super Lax/a0/f;
.source "SourceFile"


# instance fields
.field public e:I


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    const/4 v0, 0x6

    #@1
    .line 29
    invoke-direct {p0, v0}, Lax/a0/m;-><init>(I)V

    #@4
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    sget-object v0, Lax/a0/r;->a:[J

    .line 5
    #@5
    .line 6
    iput-object v0, p0, Lax/a0/f;->a:[J

    .line 7
    #@7
    .line 8
    sget-object v0, Lax/a0/g;->a:[I

    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/a0/f;->b:[I

    .line 11
    #@b
    .line 12
    if-ltz p1, :cond_0

    .line 13
    #@d
    .line 14
    invoke-static {p1}, Lax/a0/r;->a(I)I

    .line 15
    .line 16
    #@10
    .line 17
    move-result p1

    #@11
    .line 18
    invoke-virtual {p0, p1}, Lax/a0/m;->d(I)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    :cond_0
    const-string p1, "Capacity must be a positive value."

    .line 23
    #@17
    .line 24
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    const/4 p1, 0x0

    #@1b
    .line 28
    throw p1
.end method


# virtual methods
.method public final a([I)V
    .locals 5

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    array-length v0, p1

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 7
    #@7
    .line 8
    aget v2, p1, v1

    .line 9
    #@9
    .line 10
    invoke-virtual {p0, v2}, Lax/a0/m;->b(I)I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v3

    #@d
    .line 14
    iget-object v4, p0, Lax/a0/f;->b:[I

    .line 15
    #@f
    .line 16
    aput v2, v4, v3

    .line 17
    #@11
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    #@13
    .line 20
    goto :goto_0

    #@14
    .line 21
    :cond_0
    return-void
.end method

.method public final b(I)I
    .locals 35

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move/from16 v1, p1

    .line 4
    #@4
    .line 5
    const v2, -0x3361d2af    # -8.293031E7f

    .line 6
    .line 7
    #@7
    .line 8
    mul-int v3, v1, v2

    .line 9
    #@9
    .line 10
    shl-int/lit8 v4, v3, 0x10

    .line 11
    #@b
    .line 12
    xor-int/2addr v3, v4

    #@c
    .line 13
    ushr-int/lit8 v4, v3, 0x7

    .line 14
    #@e
    .line 15
    and-int/lit8 v3, v3, 0x7f

    .line 16
    #@10
    .line 17
    iget v5, v0, Lax/a0/f;->c:I

    .line 18
    #@12
    .line 19
    and-int v6, v4, v5

    .line 20
    #@14
    .line 21
    const/4 v8, 0x0

    #@15
    .line 22
    :goto_0
    iget-object v9, v0, Lax/a0/f;->a:[J

    .line 23
    #@17
    .line 24
    shr-int/lit8 v10, v6, 0x3

    .line 25
    #@19
    .line 26
    and-int/lit8 v11, v6, 0x7

    .line 27
    #@1b
    .line 28
    shl-int/lit8 v11, v11, 0x3

    .line 29
    #@1d
    .line 30
    aget-wide v12, v9, v10

    .line 31
    #@1f
    .line 32
    ushr-long/2addr v12, v11

    #@20
    .line 33
    const/4 v14, 0x1

    #@21
    .line 34
    add-int/2addr v10, v14

    #@22
    .line 35
    aget-wide v15, v9, v10

    .line 36
    #@24
    .line 37
    rsub-int/lit8 v9, v11, 0x40

    .line 38
    #@26
    .line 39
    shl-long v9, v15, v9

    .line 40
    #@28
    .line 41
    move/from16 v16, v8

    .line 42
    #@2a
    .line 43
    const/4 v15, 0x0

    #@2b
    .line 44
    int-to-long v7, v11

    #@2c
    .line 45
    neg-long v7, v7

    #@2d
    .line 46
    const/16 v11, 0x3f

    .line 47
    #@2f
    .line 48
    shr-long/2addr v7, v11

    #@30
    .line 49
    and-long/2addr v7, v9

    #@31
    .line 50
    or-long/2addr v7, v12

    #@32
    .line 51
    int-to-long v9, v3

    #@33
    .line 52
    const-wide v11, 0x101010101010101L

    .line 53
    .line 54
    .line 55
    .line 56
    #@38
    .line 57
    mul-long v17, v9, v11

    .line 58
    #@3a
    .line 59
    move/from16 v19, v3

    .line 60
    #@3c
    .line 61
    const v13, -0x3361d2af    # -8.293031E7f

    .line 62
    .line 63
    #@3f
    .line 64
    xor-long v2, v7, v17

    .line 65
    #@41
    .line 66
    sub-long v11, v2, v11

    .line 67
    #@43
    .line 68
    not-long v2, v2

    #@44
    .line 69
    and-long/2addr v2, v11

    #@45
    .line 70
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 71
    .line 72
    .line 73
    .line 74
    #@4a
    .line 75
    and-long/2addr v2, v11

    #@4b
    .line 76
    :goto_1
    const-wide/16 v17, 0x0

    .line 77
    #@4d
    .line 78
    cmp-long v20, v2, v17

    .line 79
    #@4f
    .line 80
    if-eqz v20, :cond_1

    .line 81
    #@51
    .line 82
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 83
    .line 84
    #@54
    .line 85
    move-result v17

    #@55
    .line 86
    shr-int/lit8 v17, v17, 0x3

    .line 87
    #@57
    .line 88
    add-int v17, v6, v17

    .line 89
    #@59
    .line 90
    and-int v17, v17, v5

    .line 91
    #@5b
    .line 92
    move-wide/from16 v20, v11

    .line 93
    #@5d
    .line 94
    iget-object v11, v0, Lax/a0/f;->b:[I

    .line 95
    #@5f
    .line 96
    aget v11, v11, v17

    .line 97
    #@61
    .line 98
    if-ne v11, v1, :cond_0

    .line 99
    #@63
    .line 100
    return v17

    #@64
    .line 101
    :cond_0
    const-wide/16 v11, 0x1

    .line 102
    #@66
    .line 103
    sub-long v11, v2, v11

    .line 104
    #@68
    .line 105
    and-long/2addr v2, v11

    #@69
    .line 106
    move-wide/from16 v11, v20

    .line 107
    #@6b
    .line 108
    goto :goto_1

    #@6c
    .line 109
    :cond_1
    move-wide/from16 v20, v11

    .line 110
    #@6e
    .line 111
    not-long v2, v7

    #@6f
    .line 112
    const/4 v11, 0x6

    #@70
    .line 113
    shl-long/2addr v2, v11

    #@71
    .line 114
    and-long/2addr v2, v7

    #@72
    .line 115
    and-long v2, v2, v20

    .line 116
    #@74
    .line 117
    const/16 v7, 0x8

    .line 118
    #@76
    .line 119
    cmp-long v8, v2, v17

    .line 120
    #@78
    .line 121
    if-eqz v8, :cond_11

    .line 122
    #@7a
    .line 123
    invoke-virtual {v0, v4}, Lax/a0/m;->c(I)I

    .line 124
    .line 125
    #@7d
    .line 126
    move-result v1

    #@7e
    .line 127
    iget v2, v0, Lax/a0/m;->e:I

    .line 128
    #@80
    .line 129
    const-wide/16 v16, 0xff

    .line 130
    #@82
    .line 131
    const/4 v3, 0x7

    #@83
    .line 132
    if-nez v2, :cond_2

    .line 133
    #@85
    .line 134
    iget-object v2, v0, Lax/a0/f;->a:[J

    .line 135
    #@87
    .line 136
    shr-int/lit8 v8, v1, 0x3

    .line 137
    #@89
    .line 138
    aget-wide v18, v2, v8

    .line 139
    #@8b
    .line 140
    and-int/lit8 v2, v1, 0x7

    .line 141
    #@8d
    .line 142
    shl-int/lit8 v2, v2, 0x3

    .line 143
    #@8f
    .line 144
    shr-long v18, v18, v2

    .line 145
    #@91
    .line 146
    and-long v18, v18, v16

    .line 147
    #@93
    .line 148
    const-wide/16 v22, 0xfe

    .line 149
    #@95
    .line 150
    cmp-long v2, v18, v22

    .line 151
    #@97
    .line 152
    if-nez v2, :cond_3

    .line 153
    #@99
    .line 154
    :cond_2
    const/16 p1, 0x1

    .line 155
    #@9b
    .line 156
    const-wide/16 v18, 0x80

    .line 157
    #@9d
    .line 158
    const/16 v31, 0x0

    .line 159
    #@9f
    .line 160
    goto/16 :goto_e

    .line 161
    #@a1
    .line 162
    :cond_3
    iget v1, v0, Lax/a0/f;->c:I

    .line 163
    #@a3
    .line 164
    if-le v1, v7, :cond_c

    .line 165
    #@a5
    .line 166
    iget v2, v0, Lax/a0/f;->d:I

    .line 167
    #@a7
    .line 168
    const-wide/16 v18, 0x80

    .line 169
    #@a9
    .line 170
    int-to-long v5, v2

    #@aa
    .line 171
    const-wide/16 v24, 0x20

    .line 172
    #@ac
    .line 173
    mul-long v5, v5, v24

    .line 174
    #@ae
    .line 175
    int-to-long v1, v1

    #@af
    .line 176
    const-wide/16 v24, 0x19

    .line 177
    #@b1
    .line 178
    mul-long v1, v1, v24

    .line 179
    #@b3
    .line 180
    const-wide/high16 v24, -0x8000000000000000L

    .line 181
    #@b5
    .line 182
    xor-long v5, v5, v24

    .line 183
    #@b7
    .line 184
    xor-long v1, v1, v24

    .line 185
    #@b9
    .line 186
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Long;->compare(JJ)I

    .line 187
    .line 188
    #@bc
    .line 189
    move-result v1

    #@bd
    .line 190
    if-gtz v1, :cond_b

    .line 191
    #@bf
    .line 192
    iget-object v1, v0, Lax/a0/f;->a:[J

    .line 193
    #@c1
    .line 194
    iget v2, v0, Lax/a0/f;->c:I

    .line 195
    #@c3
    .line 196
    iget-object v5, v0, Lax/a0/f;->b:[I

    .line 197
    #@c5
    .line 198
    add-int/lit8 v6, v2, 0x7

    .line 199
    #@c7
    .line 200
    shr-int/lit8 v6, v6, 0x3

    .line 201
    #@c9
    .line 202
    const/4 v8, 0x0

    #@ca
    .line 203
    :goto_2
    if-ge v8, v6, :cond_4

    .line 204
    #@cc
    .line 205
    aget-wide v26, v1, v8

    .line 206
    #@ce
    .line 207
    move/from16 p1, v8

    .line 208
    #@d0
    .line 209
    const/16 v12, 0x8

    .line 210
    #@d2
    .line 211
    and-long v7, v26, v20

    .line 212
    #@d4
    .line 213
    const/16 v27, 0x8

    .line 214
    #@d6
    .line 215
    not-long v11, v7

    #@d7
    .line 216
    ushr-long/2addr v7, v3

    #@d8
    .line 217
    add-long/2addr v11, v7

    #@d9
    .line 218
    const-wide v7, -0x101010101010102L

    .line 219
    .line 220
    .line 221
    .line 222
    #@de
    .line 223
    and-long/2addr v7, v11

    #@df
    .line 224
    aput-wide v7, v1, p1

    .line 225
    #@e1
    .line 226
    add-int/lit8 v8, p1, 0x1

    .line 227
    #@e3
    .line 228
    const/16 v7, 0x8

    .line 229
    #@e5
    .line 230
    const/4 v11, 0x6

    #@e6
    .line 231
    goto :goto_2

    #@e7
    .line 232
    :cond_4
    const/16 v27, 0x8

    .line 233
    #@e9
    .line 234
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    #@ec
    .line 237
    array-length v6, v1

    #@ed
    .line 238
    add-int/lit8 v7, v6, -0x1

    .line 239
    #@ef
    .line 240
    add-int/lit8 v6, v6, -0x2

    .line 241
    #@f1
    .line 242
    aget-wide v11, v1, v6

    .line 243
    #@f3
    .line 244
    const-wide v20, 0xffffffffffffffL

    .line 245
    .line 246
    .line 247
    .line 248
    #@f8
    .line 249
    and-long v11, v11, v20

    .line 250
    #@fa
    .line 251
    const-wide/high16 v28, -0x100000000000000L

    .line 252
    #@fc
    .line 253
    or-long v11, v11, v28

    .line 254
    #@fe
    .line 255
    aput-wide v11, v1, v6

    .line 256
    #@100
    .line 257
    aget-wide v11, v1, v15

    .line 258
    #@102
    .line 259
    aput-wide v11, v1, v7

    .line 260
    #@104
    .line 261
    const/4 v6, 0x0

    #@105
    .line 262
    :goto_3
    if-eq v6, v2, :cond_9

    .line 263
    #@107
    .line 264
    shr-int/lit8 v7, v6, 0x3

    .line 265
    #@109
    .line 266
    aget-wide v11, v1, v7

    .line 267
    #@10b
    .line 268
    and-int/lit8 v8, v6, 0x7

    .line 269
    #@10d
    .line 270
    shl-int/lit8 v8, v8, 0x3

    .line 271
    #@10f
    .line 272
    shr-long/2addr v11, v8

    #@110
    .line 273
    and-long v11, v11, v16

    .line 274
    #@112
    .line 275
    cmp-long v28, v11, v18

    .line 276
    #@114
    .line 277
    if-nez v28, :cond_5

    .line 278
    #@116
    .line 279
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 280
    #@118
    .line 281
    goto :goto_3

    #@119
    .line 282
    :cond_5
    cmp-long v28, v11, v22

    .line 283
    #@11b
    .line 284
    if-eqz v28, :cond_6

    .line 285
    #@11d
    .line 286
    goto :goto_4

    #@11e
    .line 287
    :cond_6
    aget v11, v5, v6

    .line 288
    #@120
    .line 289
    mul-int v11, v11, v13

    .line 290
    #@122
    .line 291
    shl-int/lit8 v12, v11, 0x10

    .line 292
    #@124
    .line 293
    xor-int/2addr v11, v12

    #@125
    .line 294
    ushr-int/lit8 v12, v11, 0x7

    .line 295
    #@127
    .line 296
    invoke-virtual {v0, v12}, Lax/a0/m;->c(I)I

    .line 297
    .line 298
    #@12a
    .line 299
    move-result v28

    #@12b
    .line 300
    and-int/2addr v12, v2

    #@12c
    .line 301
    sub-int v29, v28, v12

    .line 302
    #@12e
    .line 303
    and-int v29, v29, v2

    .line 304
    #@130
    .line 305
    const v30, -0x3361d2af    # -8.293031E7f

    .line 306
    .line 307
    #@133
    .line 308
    div-int/lit8 v13, v29, 0x8

    .line 309
    #@135
    .line 310
    sub-int v12, v6, v12

    .line 311
    #@137
    .line 312
    and-int/2addr v12, v2

    #@138
    .line 313
    div-int/lit8 v12, v12, 0x8

    .line 314
    #@13a
    .line 315
    if-ne v13, v12, :cond_7

    .line 316
    #@13c
    .line 317
    and-int/lit8 v11, v11, 0x7f

    .line 318
    #@13e
    .line 319
    int-to-long v11, v11

    #@13f
    .line 320
    aget-wide v28, v1, v7

    .line 321
    #@141
    .line 322
    const/4 v13, 0x1

    #@142
    .line 323
    const/16 v31, 0x0

    .line 324
    #@144
    .line 325
    shl-long v14, v16, v8

    .line 326
    #@146
    .line 327
    not-long v14, v14

    #@147
    .line 328
    and-long v14, v28, v14

    .line 329
    #@149
    .line 330
    shl-long/2addr v11, v8

    #@14a
    .line 331
    or-long/2addr v11, v14

    #@14b
    .line 332
    aput-wide v11, v1, v7

    .line 333
    #@14d
    .line 334
    array-length v7, v1

    #@14e
    .line 335
    sub-int/2addr v7, v13

    #@14f
    .line 336
    aget-wide v11, v1, v31

    .line 337
    #@151
    .line 338
    and-long v11, v11, v20

    .line 339
    #@153
    .line 340
    or-long v11, v11, v24

    .line 341
    #@155
    .line 342
    aput-wide v11, v1, v7

    .line 343
    #@157
    .line 344
    add-int/lit8 v6, v6, 0x1

    .line 345
    #@159
    .line 346
    :goto_5
    const v13, -0x3361d2af    # -8.293031E7f

    .line 347
    .line 348
    #@15c
    .line 349
    const/4 v14, 0x1

    #@15d
    .line 350
    const/4 v15, 0x0

    #@15e
    .line 351
    goto :goto_3

    #@15f
    .line 352
    :cond_7
    const/4 v13, 0x1

    #@160
    .line 353
    const/16 v31, 0x0

    .line 354
    #@162
    .line 355
    shr-int/lit8 v12, v28, 0x3

    .line 356
    #@164
    .line 357
    aget-wide v14, v1, v12

    .line 358
    #@166
    .line 359
    and-int/lit8 v29, v28, 0x7

    .line 360
    #@168
    .line 361
    shl-int/lit8 v29, v29, 0x3

    .line 362
    #@16a
    .line 363
    shr-long v32, v14, v29

    .line 364
    #@16c
    .line 365
    and-long v32, v32, v16

    .line 366
    #@16e
    .line 367
    cmp-long v34, v32, v18

    .line 368
    #@170
    .line 369
    if-nez v34, :cond_8

    .line 370
    #@172
    .line 371
    and-int/lit8 v11, v11, 0x7f

    .line 372
    #@174
    .line 373
    move-wide/from16 v32, v14

    .line 374
    #@176
    .line 375
    const/16 p1, 0x1

    .line 376
    #@178
    .line 377
    int-to-long v13, v11

    #@179
    .line 378
    move v15, v4

    #@17a
    .line 379
    shl-long v3, v16, v29

    .line 380
    #@17c
    .line 381
    not-long v3, v3

    #@17d
    .line 382
    and-long v3, v32, v3

    .line 383
    #@17f
    .line 384
    shl-long v13, v13, v29

    .line 385
    #@181
    .line 386
    or-long/2addr v3, v13

    #@182
    .line 387
    aput-wide v3, v1, v12

    .line 388
    #@184
    .line 389
    aget-wide v3, v1, v7

    .line 390
    #@186
    .line 391
    shl-long v11, v16, v8

    .line 392
    #@188
    .line 393
    not-long v11, v11

    #@189
    .line 394
    and-long/2addr v3, v11

    #@18a
    .line 395
    shl-long v11, v18, v8

    .line 396
    #@18c
    .line 397
    or-long/2addr v3, v11

    #@18d
    .line 398
    aput-wide v3, v1, v7

    .line 399
    #@18f
    .line 400
    aget v3, v5, v6

    .line 401
    #@191
    .line 402
    aput v3, v5, v28

    .line 403
    #@193
    .line 404
    aput v31, v5, v6

    .line 405
    #@195
    .line 406
    goto :goto_6

    #@196
    .line 407
    :cond_8
    move-wide/from16 v32, v14

    .line 408
    #@198
    .line 409
    const/16 p1, 0x1

    .line 410
    #@19a
    .line 411
    move v15, v4

    #@19b
    .line 412
    and-int/lit8 v3, v11, 0x7f

    .line 413
    #@19d
    .line 414
    int-to-long v3, v3

    #@19e
    .line 415
    shl-long v7, v16, v29

    .line 416
    #@1a0
    .line 417
    not-long v7, v7

    #@1a1
    .line 418
    and-long v7, v32, v7

    .line 419
    #@1a3
    .line 420
    shl-long v3, v3, v29

    .line 421
    #@1a5
    .line 422
    or-long/2addr v3, v7

    #@1a6
    .line 423
    aput-wide v3, v1, v12

    .line 424
    #@1a8
    .line 425
    aget v3, v5, v28

    .line 426
    #@1aa
    .line 427
    aget v4, v5, v6

    .line 428
    #@1ac
    .line 429
    aput v4, v5, v28

    .line 430
    #@1ae
    .line 431
    aput v3, v5, v6

    .line 432
    #@1b0
    .line 433
    add-int/lit8 v6, v6, -0x1

    .line 434
    #@1b2
    .line 435
    :goto_6
    array-length v3, v1

    #@1b3
    .line 436
    add-int/lit8 v3, v3, -0x1

    .line 437
    #@1b5
    .line 438
    aget-wide v7, v1, v31

    .line 439
    #@1b7
    .line 440
    and-long v7, v7, v20

    .line 441
    #@1b9
    .line 442
    or-long v7, v7, v24

    .line 443
    #@1bb
    .line 444
    aput-wide v7, v1, v3

    .line 445
    #@1bd
    .line 446
    add-int/lit8 v6, v6, 0x1

    .line 447
    #@1bf
    .line 448
    move v4, v15

    #@1c0
    .line 449
    const/4 v3, 0x7

    #@1c1
    .line 450
    goto :goto_5

    #@1c2
    .line 451
    :cond_9
    move v15, v4

    #@1c3
    .line 452
    const/16 p1, 0x1

    .line 453
    #@1c5
    .line 454
    const/16 v31, 0x0

    .line 455
    #@1c7
    .line 456
    iget v1, v0, Lax/a0/f;->c:I

    .line 457
    #@1c9
    .line 458
    sget-object v2, Lax/a0/r;->a:[J

    .line 459
    #@1cb
    .line 460
    const/4 v2, 0x7

    #@1cc
    .line 461
    if-ne v1, v2, :cond_a

    .line 462
    #@1ce
    .line 463
    const/4 v11, 0x6

    #@1cf
    .line 464
    goto :goto_7

    #@1d0
    .line 465
    :cond_a
    div-int/lit8 v2, v1, 0x8

    .line 466
    #@1d2
    .line 467
    sub-int v11, v1, v2

    .line 468
    #@1d4
    .line 469
    :goto_7
    iget v1, v0, Lax/a0/f;->d:I

    .line 470
    #@1d6
    .line 471
    sub-int/2addr v11, v1

    #@1d7
    .line 472
    iput v11, v0, Lax/a0/m;->e:I

    .line 473
    #@1d9
    .line 474
    goto/16 :goto_d

    .line 475
    #@1db
    .line 476
    :cond_b
    :goto_8
    move v15, v4

    #@1dc
    .line 477
    const/16 p1, 0x1

    .line 478
    #@1de
    .line 479
    const v30, -0x3361d2af    # -8.293031E7f

    .line 480
    .line 481
    #@1e1
    .line 482
    const/16 v31, 0x0

    .line 483
    #@1e3
    .line 484
    goto :goto_9

    #@1e4
    .line 485
    :cond_c
    const-wide/16 v18, 0x80

    .line 486
    #@1e6
    .line 487
    goto :goto_8

    #@1e7
    .line 488
    :goto_9
    iget v1, v0, Lax/a0/f;->c:I

    .line 489
    #@1e9
    .line 490
    sget-object v2, Lax/a0/r;->a:[J

    .line 491
    #@1eb
    .line 492
    if-nez v1, :cond_d

    .line 493
    #@1ed
    .line 494
    const/4 v11, 0x6

    #@1ee
    .line 495
    goto :goto_a

    #@1ef
    .line 496
    :cond_d
    mul-int/lit8 v2, v1, 0x2

    .line 497
    #@1f1
    .line 498
    add-int/lit8 v11, v2, 0x1

    .line 499
    #@1f3
    .line 500
    :goto_a
    iget-object v2, v0, Lax/a0/f;->a:[J

    .line 501
    #@1f5
    .line 502
    iget-object v3, v0, Lax/a0/f;->b:[I

    .line 503
    #@1f7
    .line 504
    invoke-virtual {v0, v11}, Lax/a0/m;->d(I)V

    .line 505
    .line 506
    #@1fa
    .line 507
    iget-object v4, v0, Lax/a0/f;->a:[J

    .line 508
    #@1fc
    .line 509
    iget-object v5, v0, Lax/a0/f;->b:[I

    .line 510
    #@1fe
    .line 511
    iget v6, v0, Lax/a0/f;->c:I

    .line 512
    #@200
    .line 513
    const/4 v7, 0x0

    #@201
    .line 514
    :goto_b
    if-ge v7, v1, :cond_f

    .line 515
    #@203
    .line 516
    shr-int/lit8 v8, v7, 0x3

    .line 517
    #@205
    .line 518
    aget-wide v11, v2, v8

    .line 519
    #@207
    .line 520
    and-int/lit8 v8, v7, 0x7

    .line 521
    #@209
    .line 522
    shl-int/lit8 v8, v8, 0x3

    .line 523
    #@20b
    .line 524
    shr-long/2addr v11, v8

    #@20c
    .line 525
    and-long v11, v11, v16

    .line 526
    #@20e
    .line 527
    cmp-long v8, v11, v18

    .line 528
    #@210
    .line 529
    if-gez v8, :cond_e

    .line 530
    #@212
    .line 531
    aget v8, v3, v7

    .line 532
    #@214
    .line 533
    mul-int v11, v8, v30

    .line 534
    #@216
    .line 535
    shl-int/lit8 v12, v11, 0x10

    .line 536
    #@218
    .line 537
    xor-int/2addr v11, v12

    #@219
    .line 538
    ushr-int/lit8 v12, v11, 0x7

    .line 539
    #@21b
    .line 540
    invoke-virtual {v0, v12}, Lax/a0/m;->c(I)I

    .line 541
    .line 542
    #@21e
    .line 543
    move-result v12

    #@21f
    .line 544
    and-int/lit8 v11, v11, 0x7f

    .line 545
    #@221
    .line 546
    int-to-long v13, v11

    #@222
    .line 547
    shr-int/lit8 v11, v12, 0x3

    .line 548
    #@224
    .line 549
    and-int/lit8 v20, v12, 0x7

    .line 550
    #@226
    .line 551
    shl-int/lit8 v20, v20, 0x3

    .line 552
    #@228
    .line 553
    aget-wide v21, v4, v11

    .line 554
    #@22a
    .line 555
    move/from16 v23, v1

    .line 556
    #@22c
    .line 557
    move-object/from16 v24, v2

    .line 558
    #@22e
    .line 559
    shl-long v1, v16, v20

    .line 560
    #@230
    .line 561
    not-long v1, v1

    #@231
    .line 562
    and-long v1, v21, v1

    .line 563
    #@233
    .line 564
    shl-long v13, v13, v20

    .line 565
    #@235
    .line 566
    or-long/2addr v1, v13

    #@236
    .line 567
    aput-wide v1, v4, v11

    .line 568
    #@238
    .line 569
    add-int/lit8 v11, v12, -0x7

    .line 570
    #@23a
    .line 571
    and-int/2addr v11, v6

    #@23b
    .line 572
    const/16 v34, 0x7

    .line 573
    #@23d
    .line 574
    and-int/lit8 v13, v6, 0x7

    .line 575
    #@23f
    .line 576
    add-int/2addr v11, v13

    #@240
    .line 577
    shr-int/lit8 v11, v11, 0x3

    .line 578
    #@242
    .line 579
    aput-wide v1, v4, v11

    .line 580
    #@244
    .line 581
    aput v8, v5, v12

    .line 582
    #@246
    .line 583
    goto :goto_c

    #@247
    .line 584
    :cond_e
    move/from16 v23, v1

    .line 585
    #@249
    .line 586
    move-object/from16 v24, v2

    .line 587
    #@24b
    .line 588
    :goto_c
    add-int/lit8 v7, v7, 0x1

    .line 589
    #@24d
    .line 590
    move/from16 v1, v23

    .line 591
    #@24f
    .line 592
    move-object/from16 v2, v24

    .line 593
    #@251
    .line 594
    goto :goto_b

    #@252
    .line 595
    :cond_f
    :goto_d
    invoke-virtual {v0, v15}, Lax/a0/m;->c(I)I

    .line 596
    .line 597
    #@255
    .line 598
    move-result v1

    #@256
    .line 599
    :goto_e
    iget v2, v0, Lax/a0/f;->d:I

    .line 600
    #@258
    .line 601
    add-int/lit8 v2, v2, 0x1

    .line 602
    #@25a
    .line 603
    iput v2, v0, Lax/a0/f;->d:I

    .line 604
    #@25c
    .line 605
    iget v2, v0, Lax/a0/m;->e:I

    .line 606
    #@25e
    .line 607
    iget-object v3, v0, Lax/a0/f;->a:[J

    .line 608
    #@260
    .line 609
    shr-int/lit8 v4, v1, 0x3

    .line 610
    #@262
    .line 611
    aget-wide v5, v3, v4

    .line 612
    #@264
    .line 613
    and-int/lit8 v7, v1, 0x7

    .line 614
    #@266
    .line 615
    shl-int/lit8 v7, v7, 0x3

    .line 616
    #@268
    .line 617
    shr-long v11, v5, v7

    .line 618
    #@26a
    .line 619
    and-long v11, v11, v16

    .line 620
    #@26c
    .line 621
    cmp-long v8, v11, v18

    .line 622
    #@26e
    .line 623
    if-nez v8, :cond_10

    .line 624
    #@270
    .line 625
    const/16 v31, 0x1

    .line 626
    #@272
    .line 627
    :cond_10
    sub-int v2, v2, v31

    .line 628
    #@274
    .line 629
    iput v2, v0, Lax/a0/m;->e:I

    .line 630
    #@276
    .line 631
    iget v2, v0, Lax/a0/f;->c:I

    .line 632
    #@278
    .line 633
    shl-long v11, v16, v7

    .line 634
    #@27a
    .line 635
    not-long v11, v11

    #@27b
    .line 636
    and-long/2addr v5, v11

    #@27c
    .line 637
    shl-long v7, v9, v7

    .line 638
    #@27e
    .line 639
    or-long/2addr v5, v7

    #@27f
    .line 640
    aput-wide v5, v3, v4

    .line 641
    #@281
    .line 642
    add-int/lit8 v4, v1, -0x7

    .line 643
    #@283
    .line 644
    and-int/2addr v4, v2

    #@284
    .line 645
    const/16 v34, 0x7

    .line 646
    #@286
    .line 647
    and-int/lit8 v2, v2, 0x7

    .line 648
    #@288
    .line 649
    add-int/2addr v4, v2

    #@289
    .line 650
    shr-int/lit8 v2, v4, 0x3

    .line 651
    #@28b
    .line 652
    aput-wide v5, v3, v2

    .line 653
    #@28d
    .line 654
    return v1

    #@28e
    .line 655
    :cond_11
    move v15, v4

    #@28f
    .line 656
    const/16 v27, 0x8

    .line 657
    #@291
    .line 658
    const v30, -0x3361d2af    # -8.293031E7f

    .line 659
    .line 660
    #@294
    .line 661
    const/16 v31, 0x0

    .line 662
    #@296
    .line 663
    add-int/lit8 v8, v16, 0x8

    .line 664
    #@298
    .line 665
    add-int/2addr v6, v8

    #@299
    .line 666
    and-int/2addr v6, v5

    #@29a
    .line 667
    move/from16 v3, v19

    .line 668
    #@29c
    .line 669
    const v2, -0x3361d2af    # -8.293031E7f

    .line 670
    .line 671
    #@29f
    .line 672
    goto/16 :goto_0
.end method

.method public final c(I)I
    .locals 9

    #@0
    .line 1
    iget v0, p0, Lax/a0/f;->c:I

    .line 2
    #@2
    .line 3
    and-int/2addr p1, v0

    #@3
    .line 4
    const/4 v1, 0x0

    #@4
    .line 5
    :goto_0
    iget-object v2, p0, Lax/a0/f;->a:[J

    .line 6
    #@6
    .line 7
    shr-int/lit8 v3, p1, 0x3

    .line 8
    #@8
    .line 9
    and-int/lit8 v4, p1, 0x7

    .line 10
    #@a
    .line 11
    shl-int/lit8 v4, v4, 0x3

    .line 12
    #@c
    .line 13
    aget-wide v5, v2, v3

    .line 14
    #@e
    .line 15
    ushr-long/2addr v5, v4

    #@f
    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    #@11
    .line 18
    aget-wide v7, v2, v3

    .line 19
    #@13
    .line 20
    rsub-int/lit8 v2, v4, 0x40

    .line 21
    #@15
    .line 22
    shl-long v2, v7, v2

    .line 23
    #@17
    .line 24
    int-to-long v7, v4

    #@18
    .line 25
    neg-long v7, v7

    #@19
    .line 26
    const/16 v4, 0x3f

    .line 27
    #@1b
    .line 28
    shr-long/2addr v7, v4

    #@1c
    .line 29
    and-long/2addr v2, v7

    #@1d
    .line 30
    or-long/2addr v2, v5

    #@1e
    .line 31
    not-long v4, v2

    #@1f
    .line 32
    const/4 v6, 0x7

    #@20
    .line 33
    shl-long/2addr v4, v6

    #@21
    .line 34
    and-long/2addr v2, v4

    #@22
    .line 35
    const-wide v4, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 36
    .line 37
    .line 38
    .line 39
    #@27
    .line 40
    and-long/2addr v2, v4

    #@28
    .line 41
    const-wide/16 v4, 0x0

    .line 42
    #@2a
    .line 43
    cmp-long v6, v2, v4

    .line 44
    #@2c
    .line 45
    if-eqz v6, :cond_0

    .line 46
    #@2e
    .line 47
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v1

    #@32
    .line 51
    shr-int/lit8 v1, v1, 0x3

    .line 52
    #@34
    .line 53
    add-int/2addr p1, v1

    #@35
    .line 54
    and-int/2addr p1, v0

    #@36
    .line 55
    return p1

    #@37
    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x8

    .line 57
    #@39
    .line 58
    add-int/2addr p1, v1

    #@3a
    .line 59
    and-int/2addr p1, v0

    #@3b
    .line 60
    goto :goto_0
.end method

.method public final d(I)V
    .locals 10

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x7

    #@2
    .line 3
    if-lez p1, :cond_1

    .line 4
    #@4
    .line 5
    sget-object v2, Lax/a0/r;->a:[J

    .line 6
    #@6
    .line 7
    if-lez p1, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v0, -0x1

    #@9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    .line 11
    .line 12
    #@c
    .line 13
    move-result p1

    #@d
    .line 14
    ushr-int/2addr v0, p1

    #@e
    .line 15
    :cond_0
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    :cond_1
    iput v0, p0, Lax/a0/f;->c:I

    .line 20
    #@14
    .line 21
    if-nez v0, :cond_2

    .line 22
    #@16
    .line 23
    sget-object p1, Lax/a0/r;->a:[J

    .line 24
    #@18
    .line 25
    goto :goto_0

    #@19
    .line 26
    :cond_2
    add-int/lit8 p1, v0, 0xf

    .line 27
    #@1b
    .line 28
    and-int/lit8 p1, p1, -0x8

    .line 29
    #@1d
    .line 30
    shr-int/lit8 p1, p1, 0x3

    .line 31
    #@1f
    .line 32
    new-array p1, p1, [J

    .line 33
    #@21
    .line 34
    invoke-static {p1}, Lax/bd/o0;->i([J)V

    .line 35
    .line 36
    #@24
    .line 37
    :goto_0
    iput-object p1, p0, Lax/a0/f;->a:[J

    .line 38
    #@26
    .line 39
    shr-int/lit8 v2, v0, 0x3

    .line 40
    #@28
    .line 41
    and-int/lit8 v3, v0, 0x7

    .line 42
    #@2a
    .line 43
    shl-int/lit8 v3, v3, 0x3

    .line 44
    #@2c
    .line 45
    aget-wide v4, p1, v2

    .line 46
    #@2e
    .line 47
    const-wide/16 v6, 0xff

    .line 48
    #@30
    .line 49
    shl-long/2addr v6, v3

    #@31
    .line 50
    not-long v8, v6

    #@32
    .line 51
    and-long/2addr v4, v8

    #@33
    .line 52
    or-long/2addr v4, v6

    #@34
    .line 53
    aput-wide v4, p1, v2

    .line 54
    #@36
    .line 55
    iget p1, p0, Lax/a0/f;->c:I

    .line 56
    #@38
    .line 57
    sget-object v2, Lax/a0/r;->a:[J

    .line 58
    #@3a
    .line 59
    if-ne p1, v1, :cond_3

    .line 60
    #@3c
    .line 61
    const/4 p1, 0x6

    #@3d
    .line 62
    goto :goto_1

    #@3e
    .line 63
    :cond_3
    div-int/lit8 v1, p1, 0x8

    .line 64
    #@40
    .line 65
    sub-int/2addr p1, v1

    #@41
    .line 66
    :goto_1
    iget v1, p0, Lax/a0/f;->d:I

    .line 67
    #@43
    .line 68
    sub-int/2addr p1, v1

    #@44
    .line 69
    iput p1, p0, Lax/a0/m;->e:I

    .line 70
    #@46
    .line 71
    new-array p1, v0, [I

    .line 72
    #@48
    .line 73
    iput-object p1, p0, Lax/a0/f;->b:[I

    .line 74
    #@4a
    .line 75
    return-void
.end method
