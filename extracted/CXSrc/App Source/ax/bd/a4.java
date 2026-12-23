# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 34 registers

.class public final synthetic Lax/bd/a4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/l9;

.field public final synthetic Y:Lax/bd/f;

.field public final synthetic q:Lax/bd/e4;


# direct methods
.method public synthetic constructor <init>(Lax/bd/e4;Lax/bd/l9;Lax/bd/f;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/a4;->q:Lax/bd/e4;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/a4;->X:Lax/bd/l9;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/a4;->Y:Lax/bd/f;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 33

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    iget-object v0, v1, Lax/bd/a4;->q:Lax/bd/e4;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 6
    #@6
    .line 7
    invoke-virtual {v2}, Lax/bd/b9;->A()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v0, v1, Lax/bd/a4;->X:Lax/bd/l9;

    .line 11
    #@b
    .line 12
    iget-object v3, v0, Lax/bd/l9;->q:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    invoke-static {v3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object v4, v2, Lax/bd/b9;->N0:Ljava/util/HashMap;

    .line 18
    #@12
    .line 19
    invoke-virtual {v2}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {v2}, Lax/bd/b9;->l0()V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object v5, v2, Lax/bd/b9;->Y:Lax/bd/v;

    .line 30
    #@1e
    .line 31
    invoke-static {v5}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v6, v1, Lax/bd/a4;->Y:Lax/bd/f;

    .line 35
    #@23
    .line 36
    iget-wide v7, v6, Lax/bd/f;->q:J

    .line 37
    #@25
    .line 38
    iget-wide v9, v6, Lax/bd/f;->Y:J

    .line 39
    #@27
    .line 40
    invoke-virtual {v5}, Lax/bd/f4;->i()V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {v5}, Lax/bd/n8;->j()V

    .line 44
    .line 45
    #@2d
    .line 46
    const/4 v11, 0x4

    #@2e
    .line 47
    const/4 v12, 0x3

    #@2f
    .line 48
    const/4 v13, 0x1

    #@30
    .line 49
    const/16 v20, 0x0

    .line 50
    #@32
    .line 51
    :try_start_0
    invoke-virtual {v5}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v21

    #@36
    .line 55
    const-string v22, "upload_queue"

    .line 56
    #@38
    .line 57
    const-string v23, "rowId"

    .line 58
    #@3a
    .line 59
    const-string v24, "app_id"

    .line 60
    #@3c
    .line 61
    const-string v25, "measurement_batch"

    .line 62
    #@3e
    .line 63
    const-string v26, "upload_uri"

    .line 64
    #@40
    .line 65
    const-string v27, "upload_headers"

    .line 66
    #@42
    .line 67
    const-string v28, "upload_type"

    .line 68
    #@44
    .line 69
    const-string v29, "retry_count"

    .line 70
    #@46
    .line 71
    const-string v30, "creation_timestamp"

    .line 72
    #@48
    .line 73
    const-string v31, "associated_row_id"

    .line 74
    #@4a
    .line 75
    const-string v32, "last_upload_timestamp"

    .line 76
    #@4c
    .line 77
    filled-new-array/range {v23 .. v32}, [Ljava/lang/String;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v23

    #@50
    .line 81
    const-string v24, "rowId=?"

    .line 82
    #@52
    .line 83
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v0

    #@56
    .line 87
    filled-new-array {v0}, [Ljava/lang/String;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v25

    #@5a
    .line 91
    const-string v29, "1"

    .line 92
    #@5c
    .line 93
    const/16 v26, 0x0

    .line 94
    #@5e
    .line 95
    const/16 v27, 0x0

    .line 96
    #@60
    .line 97
    const/16 v28, 0x0

    .line 98
    #@62
    .line 99
    invoke-virtual/range {v21 .. v29}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v14
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    #@66
    .line 103
    :try_start_1
    invoke-interface {v14}, Landroid/database/Cursor;->moveToFirst()Z

    .line 104
    .line 105
    #@69
    .line 106
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@6a
    .line 107
    if-nez v0, :cond_0

    .line 108
    #@6c
    .line 109
    move-object/from16 v25, v2

    .line 110
    #@6e
    .line 111
    move-object v1, v6

    #@6f
    .line 112
    move-wide/from16 v22, v9

    .line 113
    #@71
    .line 114
    const/4 v2, 0x1

    #@72
    .line 115
    const/16 v24, 0x4

    .line 116
    #@74
    .line 117
    goto/16 :goto_5

    .line 118
    #@76
    .line 119
    :cond_0
    move-object v15, v6

    #@77
    .line 120
    :try_start_2
    invoke-interface {v14, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v6

    #@7b
    .line 124
    invoke-static {v6}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 125
    .line 126
    #@7e
    .line 127
    const/4 v0, 0x2

    #@7f
    .line 128
    invoke-interface {v14, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 129
    .line 130
    #@82
    .line 131
    move-result-object v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    #@83
    .line 132
    move-wide/from16 v16, v9

    .line 133
    #@85
    .line 134
    :try_start_3
    invoke-interface {v14, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    #@88
    .line 137
    move-result-object v10

    #@89
    .line 138
    const/4 v9, 0x4

    #@8a
    .line 139
    invoke-interface {v14, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object v11

    #@8e
    .line 143
    const/4 v9, 0x5

    #@8f
    .line 144
    invoke-interface {v14, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 145
    .line 146
    #@92
    .line 147
    move-result v9

    #@93
    .line 148
    const/4 v12, 0x6

    #@94
    .line 149
    invoke-interface {v14, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 150
    .line 151
    #@97
    .line 152
    move-result v12

    #@98
    .line 153
    const/4 v13, 0x7

    #@99
    .line 154
    invoke-interface {v14, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 155
    .line 156
    #@9c
    .line 157
    move-result-wide v22

    #@9d
    .line 158
    const/16 v13, 0x8

    .line 159
    #@9f
    .line 160
    invoke-interface {v14, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-wide v24

    #@a3
    .line 164
    const/16 v13, 0x9

    .line 165
    #@a5
    .line 166
    invoke-interface {v14, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 167
    .line 168
    #@a8
    .line 169
    move-result-wide v26
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    #@a9
    .line 170
    move v13, v12

    #@aa
    .line 171
    move-object/from16 v21, v14

    .line 172
    #@ac
    .line 173
    move-object v1, v15

    #@ad
    .line 174
    move-wide/from16 v14, v22

    .line 175
    #@af
    .line 176
    move-wide/from16 v18, v26

    .line 177
    #@b1
    .line 178
    move v12, v9

    #@b2
    .line 179
    move-wide/from16 v22, v16

    .line 180
    #@b4
    .line 181
    move-wide/from16 v16, v24

    .line 182
    #@b6
    .line 183
    const/16 v24, 0x4

    .line 184
    #@b8
    .line 185
    move-object v9, v0

    #@b9
    .line 186
    move-object/from16 v25, v2

    .line 187
    #@bb
    .line 188
    const/4 v2, 0x1

    #@bc
    .line 189
    :try_start_4
    invoke-virtual/range {v5 .. v19}, Lax/bd/v;->L(Ljava/lang/String;J[BLjava/lang/String;Ljava/lang/String;IIJJJ)Lax/bd/d9;

    .line 190
    .line 191
    #@bf
    .line 192
    move-result-object v20
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@c0
    .line 193
    invoke-interface/range {v21 .. v21}, Landroid/database/Cursor;->close()V

    .line 194
    .line 195
    #@c3
    .line 196
    :cond_1
    :goto_0
    move-object/from16 v0, v20

    .line 197
    #@c5
    .line 198
    goto/16 :goto_6

    .line 199
    #@c7
    .line 200
    :catchall_0
    move-exception v0

    #@c8
    .line 201
    goto :goto_2

    #@c9
    .line 202
    :catch_0
    move-exception v0

    #@ca
    .line 203
    goto :goto_3

    #@cb
    .line 204
    :catchall_1
    move-exception v0

    #@cc
    .line 205
    move-object/from16 v21, v14

    .line 206
    #@ce
    .line 207
    goto :goto_2

    #@cf
    .line 208
    :catch_1
    move-exception v0

    #@d0
    .line 209
    move-object/from16 v25, v2

    .line 210
    #@d2
    .line 211
    move-object/from16 v21, v14

    .line 212
    #@d4
    .line 213
    move-object v1, v15

    #@d5
    .line 214
    move-wide/from16 v22, v16

    .line 215
    #@d7
    .line 216
    :goto_1
    const/4 v2, 0x1

    #@d8
    .line 217
    const/16 v24, 0x4

    .line 218
    #@da
    .line 219
    goto :goto_3

    #@db
    .line 220
    :catch_2
    move-exception v0

    #@dc
    .line 221
    move-object/from16 v25, v2

    .line 222
    #@de
    .line 223
    move-wide/from16 v22, v9

    .line 224
    #@e0
    .line 225
    move-object/from16 v21, v14

    .line 226
    #@e2
    .line 227
    move-object v1, v15

    #@e3
    .line 228
    goto :goto_1

    #@e4
    .line 229
    :goto_2
    move-object/from16 v20, v21

    .line 230
    #@e6
    .line 231
    goto/16 :goto_b

    .line 232
    #@e8
    .line 233
    :catch_3
    move-exception v0

    #@e9
    .line 234
    move-object/from16 v25, v2

    .line 235
    #@eb
    .line 236
    move-object v1, v6

    #@ec
    .line 237
    move-wide/from16 v22, v9

    .line 238
    #@ee
    .line 239
    move-object/from16 v21, v14

    .line 240
    #@f0
    .line 241
    goto :goto_1

    #@f1
    .line 242
    :goto_3
    move-object/from16 v14, v21

    .line 243
    #@f3
    .line 244
    goto :goto_4

    #@f4
    .line 245
    :catchall_2
    move-exception v0

    #@f5
    .line 246
    goto/16 :goto_b

    .line 247
    #@f7
    .line 248
    :catch_4
    move-exception v0

    #@f8
    .line 249
    move-object/from16 v25, v2

    .line 250
    #@fa
    .line 251
    move-object v1, v6

    #@fb
    .line 252
    move-wide/from16 v22, v9

    .line 253
    #@fd
    .line 254
    const/4 v2, 0x1

    #@fe
    .line 255
    const/16 v24, 0x4

    .line 256
    #@100
    .line 257
    move-object/from16 v14, v20

    .line 258
    #@102
    .line 259
    :goto_4
    :try_start_5
    iget-object v5, v5, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 260
    #@104
    .line 261
    check-cast v5, Lax/bd/d3;

    .line 262
    #@106
    .line 263
    iget-object v5, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 264
    #@108
    .line 265
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 266
    .line 267
    #@10b
    .line 268
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 269
    #@10d
    .line 270
    const-string v6, "Error to querying MeasurementBatch from upload_queue. rowId"

    .line 271
    #@10f
    .line 272
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 273
    .line 274
    #@112
    .line 275
    move-result-object v9

    #@113
    .line 276
    invoke-virtual {v5, v6, v9, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 277
    .line 278
    #@116
    .line 279
    :goto_5
    if-eqz v14, :cond_1

    .line 280
    #@118
    .line 281
    invoke-interface {v14}, Landroid/database/Cursor;->close()V

    .line 282
    .line 283
    #@11b
    .line 284
    goto :goto_0

    #@11c
    .line 285
    :goto_6
    if-nez v0, :cond_2

    .line 286
    #@11e
    .line 287
    invoke-virtual/range {v25 .. v25}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 288
    .line 289
    #@121
    .line 290
    move-result-object v0

    #@122
    .line 291
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 292
    #@124
    .line 293
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 294
    .line 295
    #@127
    .line 296
    move-result-object v1

    #@128
    .line 297
    const-string v2, "[sgtm] Queued batch doesn\'t exist. appId, rowId"

    .line 298
    #@12a
    .line 299
    invoke-virtual {v0, v2, v3, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 300
    .line 301
    #@12d
    .line 302
    goto/16 :goto_a

    .line 303
    #@12f
    .line 304
    :cond_2
    iget-object v0, v0, Lax/bd/d9;->c:Ljava/lang/String;

    .line 305
    #@131
    .line 306
    iget v5, v1, Lax/bd/f;->X:I

    .line 307
    #@133
    .line 308
    if-ne v5, v2, :cond_5

    .line 309
    #@135
    .line 310
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 311
    .line 312
    #@138
    .line 313
    move-result v1

    #@139
    .line 314
    if-eqz v1, :cond_3

    .line 315
    #@13b
    .line 316
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    .line 318
    #@13e
    .line 319
    :cond_3
    move-object/from16 v6, v25

    .line 320
    #@140
    .line 321
    iget-object v0, v6, Lax/bd/b9;->Y:Lax/bd/v;

    .line 322
    #@142
    .line 323
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 324
    .line 325
    #@145
    .line 326
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 327
    .line 328
    #@148
    .line 329
    move-result-object v1

    #@149
    .line 330
    invoke-virtual {v0, v1}, Lax/bd/v;->p(Ljava/lang/Long;)V

    .line 331
    .line 332
    #@14c
    .line 333
    invoke-virtual {v6}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 334
    .line 335
    #@14f
    .line 336
    move-result-object v0

    #@150
    .line 337
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 338
    #@152
    .line 339
    const-string v4, "[sgtm] queued batch deleted after successful client upload. appId, rowId"

    .line 340
    #@154
    .line 341
    invoke-virtual {v0, v4, v3, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 342
    .line 343
    #@157
    .line 344
    const-wide/16 v0, 0x0

    .line 345
    #@159
    .line 346
    cmp-long v4, v22, v0

    .line 347
    #@15b
    .line 348
    if-lez v4, :cond_8

    .line 349
    #@15d
    .line 350
    iget-object v0, v6, Lax/bd/b9;->Y:Lax/bd/v;

    .line 351
    #@15f
    .line 352
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 353
    .line 354
    #@162
    .line 355
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 356
    #@164
    .line 357
    check-cast v1, Lax/bd/d3;

    .line 358
    #@166
    .line 359
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 360
    .line 361
    #@169
    .line 362
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    .line 363
    .line 364
    #@16c
    .line 365
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 366
    .line 367
    #@16f
    .line 368
    move-result-object v4

    #@170
    .line 369
    new-instance v5, Landroid/content/ContentValues;

    .line 370
    #@172
    .line 371
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 372
    .line 373
    #@175
    .line 374
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    #@178
    .line 377
    move-result-object v2

    #@179
    .line 378
    const-string v7, "upload_type"

    .line 379
    #@17b
    .line 380
    invoke-virtual {v5, v7, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 381
    .line 382
    #@17e
    .line 383
    iget-object v2, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 384
    #@180
    .line 385
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 386
    #@182
    .line 387
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    .line 389
    #@185
    .line 390
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 391
    .line 392
    #@188
    .line 393
    move-result-wide v7

    #@189
    .line 394
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 395
    .line 396
    #@18c
    .line 397
    move-result-object v2

    #@18d
    .line 398
    const-string v7, "creation_timestamp"

    .line 399
    #@18f
    .line 400
    invoke-virtual {v5, v7, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 401
    .line 402
    #@192
    .line 403
    :try_start_6
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 404
    .line 405
    #@195
    .line 406
    move-result-object v0

    #@196
    .line 407
    const-string v2, "upload_queue"

    .line 408
    #@198
    .line 409
    const-string v7, "rowid=? AND app_id=? AND upload_type=?"

    .line 410
    #@19a
    .line 411
    invoke-static/range {v22 .. v23}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 412
    .line 413
    #@19d
    .line 414
    move-result-object v8

    #@19e
    .line 415
    invoke-static/range {v24 .. v24}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 416
    .line 417
    #@1a1
    .line 418
    move-result-object v9

    #@1a2
    .line 419
    filled-new-array {v8, v3, v9}, [Ljava/lang/String;

    .line 420
    .line 421
    #@1a5
    .line 422
    move-result-object v8

    #@1a6
    .line 423
    invoke-virtual {v0, v2, v5, v7, v8}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 424
    .line 425
    #@1a9
    .line 426
    move-result v0

    #@1aa
    .line 427
    int-to-long v7, v0

    #@1ab
    .line 428
    const-wide/16 v9, 0x1

    .line 429
    #@1ad
    .line 430
    cmp-long v0, v7, v9

    .line 431
    #@1af
    .line 432
    if-eqz v0, :cond_4

    .line 433
    #@1b1
    .line 434
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 435
    .line 436
    #@1b4
    .line 437
    iget-object v0, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 438
    #@1b6
    .line 439
    const-string v2, "Google Signal pending batch not updated. appId, rowId"

    .line 440
    #@1b8
    .line 441
    invoke-virtual {v0, v2, v3, v4}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_5

    .line 442
    .line 443
    #@1bb
    .line 444
    goto :goto_7

    #@1bc
    .line 445
    :catch_5
    move-exception v0

    #@1bd
    .line 446
    goto :goto_8

    #@1be
    .line 447
    :cond_4
    :goto_7
    invoke-virtual {v6}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 448
    .line 449
    #@1c1
    .line 450
    move-result-object v0

    #@1c2
    .line 451
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 452
    #@1c4
    .line 453
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 454
    .line 455
    #@1c7
    .line 456
    move-result-object v1

    #@1c8
    .line 457
    const-string v2, "[sgtm] queued Google Signal batch updated. appId, signalRowId"

    .line 458
    #@1ca
    .line 459
    invoke-virtual {v0, v2, v3, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 460
    .line 461
    #@1cd
    .line 462
    invoke-virtual {v6, v3}, Lax/bd/b9;->t(Ljava/lang/String;)V

    .line 463
    .line 464
    #@1d0
    .line 465
    goto :goto_a

    #@1d1
    .line 466
    :goto_8
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 467
    .line 468
    #@1d4
    .line 469
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 470
    #@1d6
    .line 471
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 472
    .line 473
    #@1d9
    .line 474
    move-result-object v2

    #@1da
    .line 475
    const-string v4, "Failed to update google Signal pending batch. appid, rowId"

    .line 476
    #@1dc
    .line 477
    invoke-virtual {v1, v4, v3, v2, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 478
    .line 479
    #@1df
    .line 480
    throw v0

    #@1e0
    .line 481
    :cond_5
    move-object/from16 v6, v25

    .line 482
    #@1e2
    .line 483
    const/4 v7, 0x3

    #@1e3
    .line 484
    if-ne v5, v7, :cond_7

    .line 485
    #@1e5
    .line 486
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    #@1e8
    .line 489
    move-result-object v5

    #@1e9
    .line 490
    check-cast v5, Lax/bd/a9;

    .line 491
    #@1eb
    .line 492
    if-nez v5, :cond_6

    .line 493
    #@1ed
    .line 494
    new-instance v5, Lax/bd/a9;

    .line 495
    #@1ef
    .line 496
    invoke-direct {v5, v6}, Lax/bd/a9;-><init>(Lax/bd/b9;)V

    .line 497
    .line 498
    #@1f2
    .line 499
    invoke-virtual {v4, v0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 500
    .line 501
    #@1f5
    .line 502
    goto :goto_9

    #@1f6
    .line 503
    :cond_6
    iget v4, v5, Lax/bd/a9;->b:I

    .line 504
    #@1f8
    .line 505
    add-int/2addr v4, v2

    #@1f9
    .line 506
    iput v4, v5, Lax/bd/a9;->b:I

    .line 507
    #@1fb
    .line 508
    invoke-virtual {v5}, Lax/bd/a9;->a()J

    .line 509
    .line 510
    #@1fe
    .line 511
    move-result-wide v7

    #@1ff
    .line 512
    iput-wide v7, v5, Lax/bd/a9;->c:J

    .line 513
    #@201
    .line 514
    :goto_9
    invoke-virtual {v6}, Lax/bd/b9;->g()Lax/nc/c;

    .line 515
    .line 516
    #@204
    .line 517
    move-result-object v2

    #@205
    .line 518
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 519
    .line 520
    #@208
    .line 521
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 522
    .line 523
    #@20b
    .line 524
    move-result-wide v7

    #@20c
    .line 525
    iget-wide v4, v5, Lax/bd/a9;->c:J

    .line 526
    #@20e
    .line 527
    sub-long/2addr v4, v7

    #@20f
    .line 528
    invoke-virtual {v6}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 529
    .line 530
    #@212
    .line 531
    move-result-object v2

    #@213
    .line 532
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 533
    #@215
    .line 534
    const-wide/16 v7, 0x3e8

    .line 535
    #@217
    .line 536
    div-long/2addr v4, v7

    #@218
    .line 537
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 538
    .line 539
    #@21b
    .line 540
    move-result-object v4

    #@21c
    .line 541
    const-string v5, "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds"

    .line 542
    #@21e
    .line 543
    invoke-virtual {v2, v5, v3, v0, v4}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 544
    .line 545
    #@221
    .line 546
    :cond_7
    iget-object v0, v6, Lax/bd/b9;->Y:Lax/bd/v;

    .line 547
    #@223
    .line 548
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 549
    .line 550
    #@226
    .line 551
    iget-wide v1, v1, Lax/bd/f;->q:J

    .line 552
    #@228
    .line 553
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 554
    .line 555
    #@22b
    .line 556
    move-result-object v1

    #@22c
    .line 557
    invoke-virtual {v0, v1}, Lax/bd/v;->u(Ljava/lang/Long;)V

    .line 558
    .line 559
    #@22f
    .line 560
    invoke-virtual {v6}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 561
    .line 562
    #@232
    .line 563
    move-result-object v0

    #@233
    .line 564
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 565
    #@235
    .line 566
    const-string v2, "[sgtm] increased batch retry count after failed client upload. appId, rowId"

    .line 567
    #@237
    .line 568
    invoke-virtual {v0, v2, v3, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 569
    .line 570
    #@23a
    .line 571
    :cond_8
    :goto_a
    return-void

    #@23b
    .line 572
    :catchall_3
    move-exception v0

    #@23c
    .line 573
    move-object/from16 v20, v14

    .line 574
    #@23e
    .line 575
    :goto_b
    if-eqz v20, :cond_9

    .line 576
    #@240
    .line 577
    invoke-interface/range {v20 .. v20}, Landroid/database/Cursor;->close()V

    .line 578
    .line 579
    #@243
    .line 580
    :cond_9
    throw v0
.end method
