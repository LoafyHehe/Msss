# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 22 registers

.class public final Lax/bd/q9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lax/xc/k5;

.field public b:Ljava/lang/Long;

.field public c:J

.field public final synthetic d:Lax/bd/e;


# direct methods
.method public synthetic constructor <init>(Lax/bd/e;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/q9;->d:Lax/bd/e;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lax/xc/k5;Ljava/lang/String;)Lax/xc/k5;
    .locals 19

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v7, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v3, p2

    .line 6
    #@6
    .line 7
    invoke-virtual {v7}, Lax/xc/k5;->t()Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    invoke-virtual {v7}, Lax/xc/k5;->q()Ljava/util/List;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v14

    #@e
    .line 15
    iget-object v2, v1, Lax/bd/q9;->d:Lax/bd/e;

    .line 16
    #@10
    .line 17
    iget-object v4, v2, Lax/bd/g8;->X:Lax/bd/b9;

    .line 18
    #@12
    .line 19
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    check-cast v2, Lax/bd/d3;

    .line 22
    #@16
    .line 23
    invoke-virtual {v4}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 24
    .line 25
    #@19
    .line 26
    const-string v5, "_eid"

    .line 27
    #@1b
    .line 28
    invoke-static {v7, v5}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v6

    #@1f
    .line 32
    const/4 v8, 0x0

    #@20
    .line 33
    if-nez v6, :cond_0

    .line 34
    #@22
    .line 35
    move-object v6, v8

    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_0
    invoke-static {v6}, Lax/bd/e9;->x(Lax/xc/n5;)Ljava/io/Serializable;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v6

    #@28
    .line 41
    :goto_0
    move-object v10, v6

    #@29
    .line 42
    check-cast v10, Ljava/lang/Long;

    .line 43
    #@2b
    .line 44
    if-eqz v10, :cond_12

    .line 45
    #@2d
    .line 46
    const-string v6, "_ep"

    .line 47
    #@2f
    .line 48
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v6

    #@33
    .line 52
    if-eqz v6, :cond_e

    .line 53
    #@35
    .line 54
    invoke-virtual {v4}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 55
    .line 56
    #@38
    .line 57
    const-string v0, "_en"

    .line 58
    #@3a
    .line 59
    invoke-static {v7, v0}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v0

    #@3e
    .line 63
    if-nez v0, :cond_1

    .line 64
    #@40
    .line 65
    move-object v0, v8

    #@41
    .line 66
    goto :goto_1

    #@42
    .line 67
    :cond_1
    invoke-static {v0}, Lax/bd/e9;->x(Lax/xc/n5;)Ljava/io/Serializable;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v0

    #@46
    .line 71
    :goto_1
    move-object v6, v0

    #@47
    .line 72
    check-cast v6, Ljava/lang/String;

    .line 73
    #@49
    .line 74
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    #@4c
    .line 77
    move-result v0

    #@4d
    .line 78
    if-eqz v0, :cond_2

    .line 79
    #@4f
    .line 80
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 81
    #@51
    .line 82
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 83
    .line 84
    #@54
    .line 85
    iget-object v0, v0, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 86
    #@56
    .line 87
    const-string v2, "Extra parameter without an event name. eventId"

    .line 88
    #@58
    .line 89
    invoke-virtual {v0, v10, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    #@5b
    .line 92
    return-object v8

    #@5c
    .line 93
    :cond_2
    iget-object v0, v1, Lax/bd/q9;->a:Lax/xc/k5;

    .line 94
    #@5e
    .line 95
    if-eqz v0, :cond_4

    .line 96
    #@60
    .line 97
    iget-object v0, v1, Lax/bd/q9;->b:Ljava/lang/Long;

    .line 98
    #@62
    .line 99
    if-eqz v0, :cond_4

    .line 100
    #@64
    .line 101
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    #@67
    .line 104
    move-result-wide v15

    #@68
    .line 105
    iget-object v0, v1, Lax/bd/q9;->b:Ljava/lang/Long;

    .line 106
    #@6a
    .line 107
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-wide v17

    #@6e
    .line 111
    cmp-long v0, v15, v17

    .line 112
    #@70
    .line 113
    if-eqz v0, :cond_3

    .line 114
    #@72
    .line 115
    goto :goto_2

    #@73
    .line 116
    :cond_3
    const-wide/16 v17, 0x0

    .line 117
    #@75
    .line 118
    goto/16 :goto_b

    .line 119
    #@77
    .line 120
    :cond_4
    :goto_2
    iget-object v0, v4, Lax/bd/b9;->Y:Lax/bd/v;

    .line 121
    #@79
    .line 122
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 123
    .line 124
    #@7c
    .line 125
    iget-object v9, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 126
    #@7e
    .line 127
    check-cast v9, Lax/bd/d3;

    .line 128
    #@80
    .line 129
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 130
    .line 131
    #@83
    .line 132
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    .line 133
    .line 134
    #@86
    .line 135
    :try_start_0
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 136
    .line 137
    #@89
    .line 138
    move-result-object v0

    #@8a
    .line 139
    const-string v13, "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"

    .line 140
    #@8c
    .line 141
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 142
    .line 143
    #@8f
    .line 144
    move-result-object v15

    #@90
    .line 145
    filled-new-array {v3, v15}, [Ljava/lang/String;

    .line 146
    .line 147
    #@93
    .line 148
    move-result-object v15

    #@94
    .line 149
    invoke-virtual {v0, v13, v15}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 150
    .line 151
    #@97
    .line 152
    move-result-object v13
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@98
    .line 153
    :try_start_1
    invoke-interface {v13}, Landroid/database/Cursor;->moveToFirst()Z

    .line 154
    .line 155
    #@9b
    .line 156
    move-result v0

    #@9c
    .line 157
    if-nez v0, :cond_5

    .line 158
    #@9e
    .line 159
    iget-object v0, v9, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 160
    #@a0
    .line 161
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 162
    .line 163
    #@a3
    .line 164
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 165
    #@a5
    .line 166
    const-string v15, "Main event not found"

    .line 167
    #@a7
    .line 168
    invoke-virtual {v0, v15}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 169
    .line 170
    #@aa
    .line 171
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 172
    .line 173
    #@ad
    .line 174
    move-object v0, v8

    #@ae
    .line 175
    move-object/from16 v16, v0

    .line 176
    #@b0
    .line 177
    :goto_3
    const-wide/16 v17, 0x0

    .line 178
    #@b2
    .line 179
    goto/16 :goto_a

    .line 180
    #@b4
    .line 181
    :catchall_0
    move-exception v0

    #@b5
    .line 182
    goto :goto_6

    #@b6
    .line 183
    :catch_0
    move-exception v0

    #@b7
    .line 184
    move-object/from16 v16, v8

    .line 185
    #@b9
    .line 186
    goto :goto_5

    #@ba
    .line 187
    :cond_5
    const/4 v0, 0x0

    #@bb
    .line 188
    :try_start_2
    invoke-interface {v13, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object v0

    #@bf
    .line 192
    const/4 v15, 0x1

    #@c0
    .line 193
    invoke-interface {v13, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-wide v15

    #@c4
    .line 197
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v15
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@c8
    .line 201
    move-object/from16 v16, v8

    .line 202
    #@ca
    .line 203
    :try_start_3
    invoke-static {}, Lax/xc/k5;->A()Lax/xc/j5;

    .line 204
    .line 205
    #@cd
    .line 206
    move-result-object v8

    #@ce
    .line 207
    invoke-static {v8, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 208
    .line 209
    #@d1
    .line 210
    move-result-object v0

    #@d2
    .line 211
    check-cast v0, Lax/xc/j5;

    .line 212
    #@d4
    .line 213
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 214
    .line 215
    #@d7
    .line 216
    move-result-object v0

    #@d8
    .line 217
    check-cast v0, Lax/xc/k5;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 218
    #@da
    .line 219
    :try_start_4
    invoke-static {v0, v15}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 220
    .line 221
    #@dd
    .line 222
    move-result-object v0
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@de
    .line 223
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 224
    .line 225
    #@e1
    .line 226
    goto :goto_3

    #@e2
    .line 227
    :catch_1
    move-exception v0

    #@e3
    .line 228
    :try_start_5
    iget-object v8, v9, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 229
    #@e5
    .line 230
    invoke-static {v8}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 231
    .line 232
    #@e8
    .line 233
    iget-object v8, v8, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 234
    #@ea
    .line 235
    const-string v15, "Failed to merge main event. appId, eventId"
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 236
    #@ec
    .line 237
    const-wide/16 v17, 0x0

    .line 238
    #@ee
    .line 239
    :try_start_6
    invoke-static {v3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 240
    .line 241
    #@f1
    .line 242
    move-result-object v11

    #@f2
    .line 243
    invoke-virtual {v8, v15, v11, v10, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 244
    .line 245
    #@f5
    .line 246
    :goto_4
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 247
    .line 248
    #@f8
    .line 249
    :cond_6
    move-object/from16 v0, v16

    .line 250
    #@fa
    .line 251
    goto :goto_a

    #@fb
    .line 252
    :catch_2
    move-exception v0

    #@fc
    .line 253
    goto :goto_9

    #@fd
    .line 254
    :catch_3
    move-exception v0

    #@fe
    .line 255
    :goto_5
    const-wide/16 v17, 0x0

    .line 256
    #@100
    .line 257
    goto :goto_9

    #@101
    .line 258
    :goto_6
    move-object v8, v13

    #@102
    .line 259
    goto/16 :goto_10

    .line 260
    #@104
    .line 261
    :catchall_1
    move-exception v0

    #@105
    .line 262
    move-object/from16 v16, v8

    .line 263
    #@107
    .line 264
    goto :goto_7

    #@108
    .line 265
    :catch_4
    move-exception v0

    #@109
    .line 266
    move-object/from16 v16, v8

    .line 267
    #@10b
    .line 268
    const-wide/16 v17, 0x0

    .line 269
    #@10d
    .line 270
    goto :goto_8

    #@10e
    .line 271
    :goto_7
    move-object/from16 v8, v16

    .line 272
    #@110
    .line 273
    goto/16 :goto_10

    .line 274
    #@112
    .line 275
    :goto_8
    move-object/from16 v13, v16

    .line 276
    #@114
    .line 277
    :goto_9
    :try_start_7
    iget-object v8, v9, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 278
    #@116
    .line 279
    invoke-static {v8}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 280
    .line 281
    #@119
    .line 282
    iget-object v8, v8, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 283
    #@11b
    .line 284
    const-string v9, "Error selecting main event"

    .line 285
    #@11d
    .line 286
    invoke-virtual {v8, v0, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 287
    .line 288
    #@120
    .line 289
    if-eqz v13, :cond_6

    .line 290
    #@122
    .line 291
    goto :goto_4

    #@123
    .line 292
    :goto_a
    if-eqz v0, :cond_c

    .line 293
    #@125
    .line 294
    iget-object v8, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 295
    #@127
    .line 296
    if-nez v8, :cond_7

    .line 297
    #@129
    .line 298
    goto/16 :goto_f

    .line 299
    #@12b
    .line 300
    :cond_7
    check-cast v8, Lax/xc/k5;

    .line 301
    #@12d
    .line 302
    iput-object v8, v1, Lax/bd/q9;->a:Lax/xc/k5;

    .line 303
    #@12f
    .line 304
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 305
    #@131
    .line 306
    check-cast v0, Ljava/lang/Long;

    .line 307
    #@133
    .line 308
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 309
    .line 310
    #@136
    .line 311
    move-result-wide v8

    #@137
    .line 312
    iput-wide v8, v1, Lax/bd/q9;->c:J

    .line 313
    #@139
    .line 314
    invoke-virtual {v4}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 315
    .line 316
    #@13c
    .line 317
    iget-object v0, v1, Lax/bd/q9;->a:Lax/xc/k5;

    .line 318
    #@13e
    .line 319
    invoke-static {v0, v5}, Lax/bd/e9;->r(Lax/xc/k5;Ljava/lang/String;)Ljava/io/Serializable;

    .line 320
    .line 321
    #@141
    .line 322
    move-result-object v0

    #@142
    .line 323
    check-cast v0, Ljava/lang/Long;

    .line 324
    #@144
    .line 325
    iput-object v0, v1, Lax/bd/q9;->b:Ljava/lang/Long;

    .line 326
    #@146
    .line 327
    :goto_b
    iget-wide v8, v1, Lax/bd/q9;->c:J

    .line 328
    #@148
    .line 329
    const-wide/16 v11, -0x1

    .line 330
    #@14a
    .line 331
    add-long/2addr v8, v11

    #@14b
    .line 332
    iput-wide v8, v1, Lax/bd/q9;->c:J

    .line 333
    #@14d
    .line 334
    cmp-long v0, v8, v17

    .line 335
    #@14f
    .line 336
    if-gtz v0, :cond_8

    .line 337
    #@151
    .line 338
    iget-object v0, v4, Lax/bd/b9;->Y:Lax/bd/v;

    .line 339
    #@153
    .line 340
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 341
    .line 342
    #@156
    .line 343
    iget-object v5, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 344
    #@158
    .line 345
    check-cast v5, Lax/bd/d3;

    .line 346
    #@15a
    .line 347
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 348
    .line 349
    #@15d
    .line 350
    iget-object v8, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 351
    #@15f
    .line 352
    invoke-static {v8}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 353
    .line 354
    #@162
    .line 355
    iget-object v8, v8, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 356
    #@164
    .line 357
    const-string v9, "Clearing complex main event info. appId"

    .line 358
    #@166
    .line 359
    invoke-virtual {v8, v3, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 360
    .line 361
    #@169
    .line 362
    :try_start_8
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 363
    .line 364
    #@16c
    .line 365
    move-result-object v0

    #@16d
    .line 366
    const-string v8, "delete from main_event_params where app_id=?"

    .line 367
    #@16f
    .line 368
    filled-new-array {v3}, [Ljava/lang/String;

    .line 369
    .line 370
    #@172
    .line 371
    move-result-object v3

    #@173
    .line 372
    invoke-virtual {v0, v8, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_5

    .line 373
    .line 374
    #@176
    .line 375
    goto :goto_c

    #@177
    .line 376
    :catch_5
    move-exception v0

    #@178
    .line 377
    iget-object v3, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 378
    #@17a
    .line 379
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 380
    .line 381
    #@17d
    .line 382
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 383
    #@17f
    .line 384
    const-string v5, "Error clearing complex main event"

    .line 385
    #@181
    .line 386
    invoke-virtual {v3, v0, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 387
    .line 388
    #@184
    .line 389
    goto :goto_c

    #@185
    .line 390
    :cond_8
    iget-object v8, v4, Lax/bd/b9;->Y:Lax/bd/v;

    .line 391
    #@187
    .line 392
    invoke-static {v8}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 393
    .line 394
    #@18a
    .line 395
    iget-wide v11, v1, Lax/bd/q9;->c:J

    .line 396
    #@18c
    .line 397
    iget-object v13, v1, Lax/bd/q9;->a:Lax/xc/k5;

    .line 398
    #@18e
    .line 399
    move-object v9, v3

    #@18f
    .line 400
    invoke-virtual/range {v8 .. v13}, Lax/bd/v;->B(Ljava/lang/String;Ljava/lang/Long;JLax/xc/k5;)V

    .line 401
    .line 402
    #@192
    .line 403
    :goto_c
    new-instance v0, Ljava/util/ArrayList;

    .line 404
    #@194
    .line 405
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 406
    .line 407
    #@197
    .line 408
    iget-object v3, v1, Lax/bd/q9;->a:Lax/xc/k5;

    .line 409
    #@199
    .line 410
    invoke-virtual {v3}, Lax/xc/k5;->q()Ljava/util/List;

    .line 411
    .line 412
    #@19c
    .line 413
    move-result-object v3

    #@19d
    .line 414
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 415
    .line 416
    #@1a0
    .line 417
    move-result-object v3

    #@1a1
    .line 418
    :cond_9
    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 419
    .line 420
    #@1a4
    .line 421
    move-result v5

    #@1a5
    .line 422
    if-eqz v5, :cond_a

    .line 423
    #@1a7
    .line 424
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 425
    .line 426
    #@1aa
    .line 427
    move-result-object v5

    #@1ab
    .line 428
    check-cast v5, Lax/xc/n5;

    .line 429
    #@1ad
    .line 430
    invoke-virtual {v4}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 431
    .line 432
    #@1b0
    .line 433
    invoke-virtual {v5}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 434
    .line 435
    #@1b3
    .line 436
    move-result-object v8

    #@1b4
    .line 437
    invoke-static {v7, v8}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 438
    .line 439
    #@1b7
    .line 440
    move-result-object v8

    #@1b8
    .line 441
    if-nez v8, :cond_9

    .line 442
    #@1ba
    .line 443
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 444
    .line 445
    #@1bd
    .line 446
    goto :goto_d

    #@1be
    .line 447
    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 448
    .line 449
    #@1c1
    .line 450
    move-result v3

    #@1c2
    .line 451
    if-nez v3, :cond_b

    .line 452
    #@1c4
    .line 453
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 454
    .line 455
    #@1c7
    .line 456
    move-object v14, v0

    #@1c8
    .line 457
    goto :goto_e

    #@1c9
    .line 458
    :cond_b
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 459
    #@1cb
    .line 460
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 461
    .line 462
    #@1ce
    .line 463
    iget-object v0, v0, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 464
    #@1d0
    .line 465
    const-string v2, "No unique parameters in main event. eventName"

    .line 466
    #@1d2
    .line 467
    invoke-virtual {v0, v6, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 468
    .line 469
    #@1d5
    .line 470
    :goto_e
    move-object v0, v6

    #@1d6
    .line 471
    goto :goto_13

    #@1d7
    .line 472
    :cond_c
    :goto_f
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 473
    #@1d9
    .line 474
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 475
    .line 476
    #@1dc
    .line 477
    iget-object v0, v0, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 478
    #@1de
    .line 479
    const-string v2, "Extra parameter without existing main event. eventName, eventId"

    .line 480
    #@1e0
    .line 481
    invoke-virtual {v0, v2, v6, v10}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 482
    .line 483
    #@1e3
    .line 484
    return-object v16

    #@1e4
    .line 485
    :goto_10
    if-eqz v8, :cond_d

    .line 486
    #@1e6
    .line 487
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 488
    .line 489
    #@1e9
    .line 490
    :cond_d
    throw v0

    #@1ea
    .line 491
    :cond_e
    move-object/from16 v16, v8

    .line 492
    #@1ec
    .line 493
    const-wide/16 v17, 0x0

    .line 494
    #@1ee
    .line 495
    iput-object v10, v1, Lax/bd/q9;->b:Ljava/lang/Long;

    .line 496
    #@1f0
    .line 497
    iput-object v7, v1, Lax/bd/q9;->a:Lax/xc/k5;

    .line 498
    #@1f2
    .line 499
    invoke-virtual {v4}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 500
    .line 501
    #@1f5
    .line 502
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 503
    .line 504
    #@1f8
    .line 505
    move-result-object v3

    #@1f9
    .line 506
    const-string v5, "_epc"

    .line 507
    #@1fb
    .line 508
    invoke-static {v7, v5}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 509
    .line 510
    #@1fe
    .line 511
    move-result-object v5

    #@1ff
    .line 512
    if-nez v5, :cond_f

    .line 513
    #@201
    .line 514
    move-object/from16 v8, v16

    .line 515
    #@203
    .line 516
    goto :goto_11

    #@204
    .line 517
    :cond_f
    invoke-static {v5}, Lax/bd/e9;->x(Lax/xc/n5;)Ljava/io/Serializable;

    .line 518
    .line 519
    #@207
    .line 520
    move-result-object v8

    #@208
    .line 521
    :goto_11
    if-nez v8, :cond_10

    .line 522
    #@20a
    .line 523
    goto :goto_12

    #@20b
    .line 524
    :cond_10
    move-object v3, v8

    #@20c
    .line 525
    :goto_12
    check-cast v3, Ljava/lang/Long;

    .line 526
    #@20e
    .line 527
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 528
    .line 529
    #@211
    .line 530
    move-result-wide v5

    #@212
    .line 531
    iput-wide v5, v1, Lax/bd/q9;->c:J

    .line 532
    #@214
    .line 533
    cmp-long v3, v5, v17

    .line 534
    #@216
    .line 535
    if-gtz v3, :cond_11

    .line 536
    #@218
    .line 537
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 538
    #@21a
    .line 539
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 540
    .line 541
    #@21d
    .line 542
    iget-object v2, v2, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 543
    #@21f
    .line 544
    const-string v3, "Complex event with zero extra param count. eventName"

    .line 545
    #@221
    .line 546
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 547
    .line 548
    #@224
    .line 549
    goto :goto_13

    #@225
    .line 550
    :cond_11
    iget-object v2, v4, Lax/bd/b9;->Y:Lax/bd/v;

    .line 551
    #@227
    .line 552
    invoke-static {v2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 553
    .line 554
    #@22a
    .line 555
    iget-wide v5, v1, Lax/bd/q9;->c:J

    .line 556
    #@22c
    .line 557
    move-object/from16 v3, p2

    .line 558
    #@22e
    .line 559
    move-object v4, v10

    #@22f
    .line 560
    invoke-virtual/range {v2 .. v7}, Lax/bd/v;->B(Ljava/lang/String;Ljava/lang/Long;JLax/xc/k5;)V

    .line 561
    .line 562
    #@232
    .line 563
    :cond_12
    :goto_13
    invoke-virtual/range {p1 .. p1}, Lax/xc/g9;->k()Lax/xc/c9;

    .line 564
    .line 565
    #@235
    .line 566
    move-result-object v2

    #@236
    .line 567
    check-cast v2, Lax/xc/j5;

    .line 568
    #@238
    .line 569
    invoke-virtual {v2}, Lax/xc/c9;->g()V

    .line 570
    .line 571
    #@23b
    .line 572
    iget-object v3, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 573
    #@23d
    .line 574
    check-cast v3, Lax/xc/k5;

    .line 575
    #@23f
    .line 576
    invoke-virtual {v3, v0}, Lax/xc/k5;->G(Ljava/lang/String;)V

    .line 577
    .line 578
    #@242
    .line 579
    invoke-virtual {v2}, Lax/xc/c9;->g()V

    .line 580
    .line 581
    #@245
    .line 582
    iget-object v0, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 583
    #@247
    .line 584
    check-cast v0, Lax/xc/k5;

    .line 585
    #@249
    .line 586
    invoke-virtual {v0}, Lax/xc/k5;->E()V

    .line 587
    .line 588
    #@24c
    .line 589
    invoke-virtual {v2}, Lax/xc/c9;->g()V

    .line 590
    .line 591
    #@24f
    .line 592
    iget-object v0, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 593
    #@251
    .line 594
    check-cast v0, Lax/xc/k5;

    .line 595
    #@253
    .line 596
    invoke-virtual {v0, v14}, Lax/xc/k5;->D(Ljava/lang/Iterable;)V

    .line 597
    .line 598
    #@256
    .line 599
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 600
    .line 601
    #@259
    .line 602
    move-result-object v0

    #@25a
    .line 603
    check-cast v0, Lax/xc/k5;

    .line 604
    #@25c
    .line 605
    return-object v0
.end method
