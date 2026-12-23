# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 37 registers

.class public final Lax/bd/a3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/bd/a3;->q:B

    #@2
    iput-object p2, p0, Lax/bd/a3;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/a3;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 36

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    iget-byte v0, v1, Lax/bd/a3;->q:B

    .line 4
    #@4
    .line 5
    const/4 v3, 0x1

    #@5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, v1, Lax/bd/a3;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v0, Lax/fd/s;

    .line 12
    #@c
    .line 13
    iget-object v4, v0, Lax/fd/s;->X:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    monitor-enter v4

    #@f
    .line 16
    :try_start_0
    iget-object v0, v1, Lax/bd/a3;->Y:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast v0, Lax/fd/s;

    .line 19
    #@13
    .line 20
    iget-object v0, v0, Lax/fd/s;->Y:Lax/fd/d;

    .line 21
    #@15
    .line 22
    iget-object v2, v1, Lax/bd/a3;->X:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v2, Lax/fd/i;

    .line 25
    #@19
    .line 26
    invoke-interface {v0, v2}, Lax/fd/d;->d(Lax/fd/i;)V

    .line 27
    .line 28
    #@1c
    .line 29
    monitor-exit v4

    #@1d
    .line 30
    return-void

    #@1e
    .line 31
    :catchall_0
    move-exception v0

    #@1f
    .line 32
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@20
    .line 33
    throw v0

    #@21
    .line 34
    :pswitch_0
    iget-object v0, v1, Lax/bd/a3;->Y:Ljava/lang/Object;

    .line 35
    #@23
    .line 36
    check-cast v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 37
    #@25
    .line 38
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 39
    #@27
    .line 40
    iget-object v0, v0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 41
    #@29
    .line 42
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 43
    .line 44
    #@2c
    .line 45
    iget-object v4, v1, Lax/bd/a3;->X:Ljava/lang/Object;

    .line 46
    #@2e
    .line 47
    check-cast v4, Lax/bd/w8;

    .line 48
    #@30
    .line 49
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 50
    .line 51
    #@33
    .line 52
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 53
    .line 54
    #@36
    .line 55
    iget-object v5, v0, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 56
    #@38
    .line 57
    if-eq v4, v5, :cond_1

    .line 58
    #@3a
    .line 59
    if-nez v5, :cond_0

    .line 60
    #@3c
    .line 61
    const/4 v2, 0x1

    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :cond_0
    const/4 v2, 0x0

    #@3f
    .line 64
    :goto_0
    const-string v3, "EventInterceptor already set."

    .line 65
    #@41
    .line 66
    invoke-static {v3, v2}, Lax/ic/k;->i(Ljava/lang/String;Z)V

    .line 67
    .line 68
    #@44
    .line 69
    :cond_1
    iput-object v4, v0, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 70
    #@46
    .line 71
    return-void

    #@47
    .line 72
    :pswitch_1
    const-string v0, "app_id"

    .line 73
    #@49
    .line 74
    iget-object v2, v1, Lax/bd/a3;->Y:Ljava/lang/Object;

    .line 75
    #@4b
    .line 76
    check-cast v2, Lax/bd/z5;

    .line 77
    #@4d
    .line 78
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 79
    .line 80
    #@50
    .line 81
    invoke-virtual {v2}, Lax/bd/d1;->j()V

    .line 82
    .line 83
    #@53
    .line 84
    iget-object v3, v1, Lax/bd/a3;->X:Ljava/lang/Object;

    .line 85
    #@55
    .line 86
    check-cast v3, Landroid/os/Bundle;

    .line 87
    #@57
    .line 88
    const-string v4, "origin"

    .line 89
    #@59
    .line 90
    const-string v5, "name"

    .line 91
    #@5b
    .line 92
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v10

    #@5f
    .line 96
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v14

    #@63
    .line 100
    invoke-static {v10}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 101
    .line 102
    #@66
    .line 103
    invoke-static {v14}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 104
    .line 105
    #@69
    .line 106
    const-string v4, "value"

    .line 107
    #@6b
    .line 108
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v5

    #@6f
    .line 112
    invoke-static {v5}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 113
    .line 114
    #@72
    .line 115
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    check-cast v2, Lax/bd/d3;

    .line 118
    #@76
    .line 119
    invoke-virtual {v2}, Lax/bd/d3;->a()Z

    .line 120
    .line 121
    #@79
    .line 122
    move-result v5

    #@7a
    .line 123
    if-nez v5, :cond_2

    .line 124
    #@7c
    .line 125
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 126
    #@7e
    .line 127
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 128
    .line 129
    #@81
    .line 130
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 131
    #@83
    .line 132
    const-string v2, "Conditional property not set since app measurement is disabled"

    .line 133
    #@85
    .line 134
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 135
    .line 136
    #@88
    .line 137
    goto/16 :goto_1

    .line 138
    #@8a
    .line 139
    :cond_2
    const-string v5, "triggered_timestamp"

    .line 140
    #@8c
    .line 141
    new-instance v6, Lax/bd/f9;

    .line 142
    #@8e
    .line 143
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 144
    .line 145
    #@91
    .line 146
    move-result-wide v7

    #@92
    .line 147
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 148
    .line 149
    #@95
    .line 150
    move-result-object v9

    #@96
    .line 151
    move-object v11, v14

    #@97
    .line 152
    invoke-direct/range {v6 .. v11}, Lax/bd/f9;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    #@9a
    .line 155
    :try_start_1
    iget-object v11, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 156
    #@9c
    .line 157
    invoke-static {v11}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 158
    .line 159
    #@9f
    .line 160
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    #@a2
    .line 163
    const-string v4, "triggered_event_name"

    .line 164
    #@a4
    .line 165
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    #@a7
    .line 168
    move-result-object v12

    #@a8
    .line 169
    const-string v4, "triggered_event_params"

    .line 170
    #@aa
    .line 171
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object v13

    #@ae
    .line 175
    const-wide/16 v15, 0x0

    .line 176
    #@b0
    .line 177
    const/16 v17, 0x1

    .line 178
    #@b2
    .line 179
    invoke-virtual/range {v11 .. v17}, Lax/bd/j9;->M(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)Lax/bd/h0;

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-object v22

    #@b6
    .line 183
    invoke-static {v11}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 184
    .line 185
    #@b9
    .line 186
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    #@bc
    .line 189
    const-string v4, "timed_out_event_name"

    .line 190
    #@be
    .line 191
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    #@c1
    .line 194
    move-result-object v12

    #@c2
    .line 195
    const-string v4, "timed_out_event_params"

    .line 196
    #@c4
    .line 197
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v13

    #@c8
    .line 201
    const-wide/16 v15, 0x0

    .line 202
    #@ca
    .line 203
    const/16 v17, 0x1

    .line 204
    #@cc
    .line 205
    invoke-virtual/range {v11 .. v17}, Lax/bd/j9;->M(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)Lax/bd/h0;

    .line 206
    .line 207
    #@cf
    .line 208
    move-result-object v19

    #@d0
    .line 209
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    #@d3
    .line 212
    const-string v4, "expired_event_name"

    .line 213
    #@d5
    .line 214
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    #@d8
    .line 217
    move-result-object v12

    #@d9
    .line 218
    const-string v4, "expired_event_params"

    .line 219
    #@db
    .line 220
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 221
    .line 222
    #@de
    .line 223
    move-result-object v13

    #@df
    .line 224
    const-wide/16 v15, 0x0

    .line 225
    #@e1
    .line 226
    const/16 v17, 0x1

    .line 227
    #@e3
    .line 228
    invoke-virtual/range {v11 .. v17}, Lax/bd/j9;->M(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)Lax/bd/h0;

    .line 229
    .line 230
    #@e6
    .line 231
    move-result-object v25
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    #@e7
    .line 232
    new-instance v11, Lax/bd/h;

    .line 233
    #@e9
    .line 234
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    #@ec
    .line 237
    move-result-object v12

    #@ed
    .line 238
    const-string v0, "creation_timestamp"

    .line 239
    #@ef
    .line 240
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 241
    .line 242
    #@f2
    .line 243
    move-result-wide v15

    #@f3
    .line 244
    const-string v0, "trigger_event_name"

    .line 245
    #@f5
    .line 246
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    #@f8
    .line 249
    move-result-object v18

    #@f9
    .line 250
    const-string v0, "trigger_timeout"

    .line 251
    #@fb
    .line 252
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 253
    .line 254
    #@fe
    .line 255
    move-result-wide v20

    #@ff
    .line 256
    const-string v0, "time_to_live"

    .line 257
    #@101
    .line 258
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 259
    .line 260
    #@104
    .line 261
    move-result-wide v23

    #@105
    .line 262
    const/16 v17, 0x0

    .line 263
    #@107
    .line 264
    move-object v13, v14

    #@108
    .line 265
    move-object v14, v6

    #@109
    .line 266
    invoke-direct/range {v11 .. v25}, Lax/bd/h;-><init>(Ljava/lang/String;Ljava/lang/String;Lax/bd/f9;JZLjava/lang/String;Lax/bd/h0;JLax/bd/h0;JLax/bd/h0;)V

    .line 267
    .line 268
    #@10c
    .line 269
    invoke-virtual {v2}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 270
    .line 271
    #@10f
    .line 272
    move-result-object v0

    #@110
    .line 273
    invoke-virtual {v0, v11}, Lax/bd/k7;->B(Lax/bd/h;)V

    .line 274
    .line 275
    #@113
    .line 276
    :catch_0
    :goto_1
    return-void

    #@114
    .line 277
    :pswitch_2
    const-string v4, "measurement_enabled"

    .line 278
    #@116
    .line 279
    sget-object v5, Lax/bd/i4;->X:Lax/bd/i4;

    .line 280
    #@118
    .line 281
    const-string v6, "Can\'t initialize twice"

    .line 282
    #@11a
    .line 283
    iget-object v0, v1, Lax/bd/a3;->Y:Ljava/lang/Object;

    .line 284
    #@11c
    .line 285
    move-object v8, v0

    #@11d
    .line 286
    check-cast v8, Lax/bd/d3;

    .line 287
    #@11f
    .line 288
    iget-object v0, v1, Lax/bd/a3;->X:Ljava/lang/Object;

    .line 289
    #@121
    .line 290
    check-cast v0, Lax/bd/r4;

    .line 291
    #@123
    .line 292
    iget-object v13, v8, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 293
    #@125
    .line 294
    iget-object v14, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 295
    #@127
    .line 296
    iget-object v15, v8, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 297
    #@129
    .line 298
    iget-object v7, v8, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 299
    #@12b
    .line 300
    invoke-static {v13}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 301
    .line 302
    #@12e
    .line 303
    invoke-virtual {v13}, Lax/bd/z2;->i()V

    .line 304
    .line 305
    #@131
    .line 306
    iget-object v9, v8, Lax/bd/d3;->Z:Lax/bd/l;

    .line 307
    #@133
    .line 308
    iget-object v10, v9, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 309
    #@135
    .line 310
    check-cast v10, Lax/bd/d3;

    .line 311
    #@137
    .line 312
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    #@13a
    .line 315
    new-instance v10, Lax/bd/b0;

    .line 316
    #@13c
    .line 317
    invoke-direct {v10, v8}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 318
    .line 319
    #@13f
    .line 320
    iget-object v11, v10, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 321
    #@141
    .line 322
    check-cast v11, Lax/bd/d3;

    .line 323
    #@143
    .line 324
    iget v12, v11, Lax/bd/d3;->J0:I

    .line 325
    #@145
    .line 326
    add-int/2addr v12, v3

    #@146
    .line 327
    iput v12, v11, Lax/bd/d3;->J0:I

    .line 328
    #@148
    .line 329
    invoke-virtual {v10}, Lax/bd/g4;->l()V

    .line 330
    .line 331
    #@14b
    .line 332
    iput-object v10, v8, Lax/bd/d3;->B0:Lax/bd/b0;

    .line 333
    #@14d
    .line 334
    iget-object v10, v0, Lax/bd/r4;->d:Lax/xc/r1;

    .line 335
    #@14f
    .line 336
    if-nez v10, :cond_3

    .line 337
    #@151
    .line 338
    const-wide/16 v11, 0x0

    .line 339
    #@153
    .line 340
    :goto_2
    move-object/from16 v18, v7

    .line 341
    #@155
    .line 342
    goto :goto_3

    #@156
    .line 343
    :cond_3
    iget-wide v11, v10, Lax/xc/r1;->q:J

    .line 344
    #@158
    .line 345
    goto :goto_2

    #@159
    .line 346
    :goto_3
    new-instance v7, Lax/bd/l1;

    .line 347
    #@15b
    .line 348
    iget-wide v2, v0, Lax/bd/r4;->c:J

    .line 349
    #@15d
    .line 350
    move-object/from16 v16, v4

    .line 351
    #@15f
    .line 352
    move-object/from16 v17, v5

    .line 353
    #@161
    .line 354
    move-object v1, v10

    #@162
    .line 355
    const-wide/16 v4, 0x0

    .line 356
    #@164
    .line 357
    move-wide/from16 v34, v2

    .line 358
    #@166
    .line 359
    move-object v3, v9

    #@167
    .line 360
    move-wide/from16 v9, v34

    .line 361
    #@169
    .line 362
    move-object/from16 v2, v18

    .line 363
    #@16b
    .line 364
    invoke-direct/range {v7 .. v12}, Lax/bd/l1;-><init>(Lax/bd/d3;JJ)V

    .line 365
    .line 366
    #@16e
    .line 367
    invoke-virtual {v7}, Lax/bd/d1;->k()V

    .line 368
    .line 369
    #@171
    .line 370
    iput-object v7, v8, Lax/bd/d3;->C0:Lax/bd/l1;

    .line 371
    #@173
    .line 372
    new-instance v0, Lax/bd/o1;

    .line 373
    #@175
    .line 374
    invoke-direct {v0, v8}, Lax/bd/o1;-><init>(Lax/bd/d3;)V

    .line 375
    .line 376
    #@178
    .line 377
    invoke-virtual {v0}, Lax/bd/d1;->k()V

    .line 378
    .line 379
    #@17b
    .line 380
    iput-object v0, v8, Lax/bd/d3;->z0:Lax/bd/o1;

    .line 381
    #@17d
    .line 382
    new-instance v0, Lax/bd/k7;

    .line 383
    #@17f
    .line 384
    invoke-direct {v0, v8}, Lax/bd/k7;-><init>(Lax/bd/d3;)V

    .line 385
    .line 386
    #@182
    .line 387
    invoke-virtual {v0}, Lax/bd/d1;->k()V

    .line 388
    .line 389
    #@185
    .line 390
    iput-object v0, v8, Lax/bd/d3;->A0:Lax/bd/k7;

    .line 391
    #@187
    .line 392
    iget-boolean v0, v2, Lax/bd/g4;->X:Z

    .line 393
    #@189
    .line 394
    iget-object v9, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 395
    #@18b
    .line 396
    check-cast v9, Lax/bd/d3;

    .line 397
    #@18d
    .line 398
    if-nez v0, :cond_49

    .line 399
    #@18f
    .line 400
    invoke-virtual {v2}, Lax/bd/f4;->i()V

    .line 401
    .line 402
    #@192
    .line 403
    new-instance v0, Ljava/security/SecureRandom;

    .line 404
    #@194
    .line 405
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 406
    .line 407
    #@197
    .line 408
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 409
    .line 410
    #@19a
    .line 411
    move-result-wide v10

    #@19b
    .line 412
    cmp-long v12, v10, v4

    .line 413
    #@19d
    .line 414
    if-nez v12, :cond_4

    .line 415
    #@19f
    .line 416
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 417
    .line 418
    #@1a2
    .line 419
    move-result-wide v10

    #@1a3
    .line 420
    cmp-long v0, v10, v4

    .line 421
    #@1a5
    .line 422
    if-nez v0, :cond_4

    .line 423
    #@1a7
    .line 424
    iget-object v0, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 425
    #@1a9
    .line 426
    check-cast v0, Lax/bd/d3;

    .line 427
    #@1ab
    .line 428
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 429
    #@1ad
    .line 430
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 431
    .line 432
    #@1b0
    .line 433
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 434
    #@1b2
    .line 435
    const-string v12, "Utils falling back to Random for random id"

    .line 436
    #@1b4
    .line 437
    invoke-virtual {v0, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 438
    .line 439
    #@1b7
    .line 440
    :cond_4
    iget-object v0, v2, Lax/bd/j9;->Z:Ljava/util/concurrent/atomic/AtomicLong;

    .line 441
    #@1b9
    .line 442
    invoke-virtual {v0, v10, v11}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 443
    .line 444
    #@1bc
    .line 445
    iget-object v0, v9, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 446
    #@1be
    .line 447
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 448
    .line 449
    #@1c1
    .line 450
    const/4 v10, 0x1

    #@1c2
    .line 451
    iput-boolean v10, v2, Lax/bd/g4;->X:Z

    .line 452
    #@1c4
    .line 453
    iget-boolean v0, v15, Lax/bd/g4;->X:Z

    .line 454
    #@1c6
    .line 455
    if-nez v0, :cond_48

    .line 456
    #@1c8
    .line 457
    iget-object v0, v15, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 458
    #@1ca
    .line 459
    check-cast v0, Lax/bd/d3;

    .line 460
    #@1cc
    .line 461
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 462
    #@1ce
    .line 463
    const-string v10, "com.google.android.gms.measurement.prefs"

    .line 464
    #@1d0
    .line 465
    const/4 v11, 0x0

    #@1d1
    .line 466
    invoke-virtual {v0, v10, v11}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 467
    .line 468
    #@1d4
    .line 469
    move-result-object v0

    #@1d5
    .line 470
    iput-object v0, v15, Lax/bd/k2;->Y:Landroid/content/SharedPreferences;

    .line 471
    #@1d7
    .line 472
    const-string v10, "has_been_opened"

    .line 473
    #@1d9
    .line 474
    invoke-interface {v0, v10, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 475
    .line 476
    #@1dc
    .line 477
    move-result v0

    #@1dd
    .line 478
    iput-boolean v0, v15, Lax/bd/k2;->A0:Z

    .line 479
    #@1df
    .line 480
    if-nez v0, :cond_5

    .line 481
    #@1e1
    .line 482
    iget-object v0, v15, Lax/bd/k2;->Y:Landroid/content/SharedPreferences;

    .line 483
    #@1e3
    .line 484
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 485
    .line 486
    #@1e6
    .line 487
    move-result-object v0

    #@1e7
    .line 488
    const/4 v11, 0x1

    #@1e8
    .line 489
    invoke-interface {v0, v10, v11}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 490
    .line 491
    #@1eb
    .line 492
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 493
    .line 494
    #@1ee
    .line 495
    :cond_5
    new-instance v0, Lax/bd/i2;

    .line 496
    #@1f0
    .line 497
    sget-object v10, Lax/bd/a1;->d:Lax/bd/z0;

    .line 498
    #@1f2
    .line 499
    const/4 v11, 0x0

    #@1f3
    .line 500
    invoke-virtual {v10, v11}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 501
    .line 502
    #@1f6
    .line 503
    move-result-object v10

    #@1f7
    .line 504
    check-cast v10, Ljava/lang/Long;

    .line 505
    #@1f9
    .line 506
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 507
    .line 508
    #@1fc
    .line 509
    move-result-wide v11

    #@1fd
    .line 510
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 511
    .line 512
    #@200
    .line 513
    move-result-wide v10

    #@201
    .line 514
    invoke-direct {v0, v15, v10, v11}, Lax/bd/i2;-><init>(Lax/bd/k2;J)V

    .line 515
    .line 516
    #@204
    .line 517
    iput-object v0, v15, Lax/bd/k2;->n0:Lax/bd/i2;

    .line 518
    #@206
    .line 519
    iget-object v0, v15, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 520
    #@208
    .line 521
    check-cast v0, Lax/bd/d3;

    .line 522
    #@20a
    .line 523
    iget-object v0, v0, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 524
    #@20c
    .line 525
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 526
    .line 527
    #@20f
    .line 528
    const/4 v10, 0x1

    #@210
    .line 529
    iput-boolean v10, v15, Lax/bd/g4;->X:Z

    .line 530
    #@212
    .line 531
    iget-object v10, v8, Lax/bd/d3;->C0:Lax/bd/l1;

    .line 532
    #@214
    .line 533
    iget-boolean v0, v10, Lax/bd/d1;->X:Z

    .line 534
    #@216
    .line 535
    if-nez v0, :cond_47

    .line 536
    #@218
    .line 537
    const-string v0, ""

    .line 538
    #@21a
    .line 539
    iget-object v11, v10, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 540
    #@21c
    .line 541
    check-cast v11, Lax/bd/d3;

    .line 542
    #@21e
    .line 543
    iget-object v12, v11, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 544
    #@220
    .line 545
    iget-object v4, v11, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 546
    #@222
    .line 547
    invoke-static {v12}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 548
    .line 549
    #@225
    .line 550
    iget-object v5, v12, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 551
    #@227
    .line 552
    move-object v12, v6

    #@228
    .line 553
    move-object/from16 v23, v7

    .line 554
    #@22a
    .line 555
    iget-wide v6, v10, Lax/bd/l1;->s0:J

    .line 556
    #@22c
    .line 557
    move-wide/from16 v24, v6

    .line 558
    #@22e
    .line 559
    const-string v6, "sdkVersion bundled with app, dynamiteVersion"

    .line 560
    #@230
    .line 561
    invoke-static/range {v24 .. v25}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 562
    .line 563
    #@233
    .line 564
    move-result-object v7

    #@234
    .line 565
    move-object/from16 v25, v12

    .line 566
    #@236
    .line 567
    move-object/from16 v24, v13

    .line 568
    #@238
    .line 569
    iget-wide v12, v10, Lax/bd/l1;->r0:J

    .line 570
    #@23a
    .line 571
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 572
    .line 573
    #@23d
    .line 574
    move-result-object v12

    #@23e
    .line 575
    invoke-virtual {v5, v6, v7, v12}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 576
    .line 577
    #@241
    .line 578
    iget-object v5, v11, Lax/bd/d3;->q:Landroid/content/Context;

    .line 579
    #@243
    .line 580
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 581
    .line 582
    #@246
    .line 583
    move-result-object v6

    #@247
    .line 584
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 585
    .line 586
    #@24a
    .line 587
    move-result-object v7

    #@24b
    .line 588
    const-string v12, "Unknown"

    .line 589
    #@24d
    .line 590
    const-string v13, "unknown"

    .line 591
    #@24f
    .line 592
    const/high16 v26, -0x80000000

    .line 593
    #@251
    .line 594
    if-nez v7, :cond_6

    .line 595
    #@253
    .line 596
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 597
    .line 598
    #@256
    .line 599
    move-object/from16 v27, v12

    .line 600
    #@258
    .line 601
    iget-object v12, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 602
    #@25a
    .line 603
    move-object/from16 v28, v13

    .line 604
    #@25c
    .line 605
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 606
    .line 607
    #@25f
    .line 608
    move-result-object v13

    #@260
    .line 609
    move-object/from16 v29, v1

    .line 610
    #@262
    .line 611
    const-string v1, "PackageManager is null, app identity information might be inaccurate. appId"

    .line 612
    #@264
    .line 613
    invoke-virtual {v12, v13, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 614
    .line 615
    #@267
    .line 616
    move-object/from16 v1, v27

    .line 617
    #@269
    .line 618
    move-object v12, v1

    #@26a
    .line 619
    move-object/from16 v13, v28

    .line 620
    #@26c
    .line 621
    move-object/from16 v28, v7

    .line 622
    #@26e
    .line 623
    :goto_4
    const/high16 v7, -0x80000000

    .line 624
    #@270
    .line 625
    goto/16 :goto_b

    .line 626
    #@272
    .line 627
    :cond_6
    move-object/from16 v29, v1

    .line 628
    #@274
    .line 629
    move-object/from16 v27, v12

    .line 630
    #@276
    .line 631
    move-object/from16 v28, v13

    .line 632
    #@278
    .line 633
    :try_start_2
    invoke-virtual {v7, v6}, Landroid/content/pm/PackageManager;->getInstallerPackageName(Ljava/lang/String;)Ljava/lang/String;

    .line 634
    .line 635
    #@27b
    .line 636
    move-result-object v13
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    #@27c
    .line 637
    goto :goto_5

    #@27d
    .line 638
    :catch_1
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 639
    .line 640
    #@280
    .line 641
    iget-object v1, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 642
    #@282
    .line 643
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 644
    .line 645
    #@285
    .line 646
    move-result-object v12

    #@286
    .line 647
    const-string v13, "Error retrieving app installer package name. appId"

    .line 648
    #@288
    .line 649
    invoke-virtual {v1, v12, v13}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 650
    .line 651
    #@28b
    .line 652
    move-object/from16 v13, v28

    .line 653
    #@28d
    .line 654
    :goto_5
    if-nez v13, :cond_7

    .line 655
    #@28f
    .line 656
    const-string v1, "manual_install"

    .line 657
    #@291
    .line 658
    move-object v13, v1

    #@292
    .line 659
    goto :goto_6

    #@293
    .line 660
    :cond_7
    const-string v1, "com.android.vending"

    .line 661
    #@295
    .line 662
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 663
    .line 664
    #@298
    .line 665
    move-result v1

    #@299
    .line 666
    if-eqz v1, :cond_8

    .line 667
    #@29b
    .line 668
    move-object v13, v0

    #@29c
    .line 669
    :cond_8
    :goto_6
    :try_start_3
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 670
    .line 671
    #@29f
    .line 672
    move-result-object v1

    #@2a0
    .line 673
    const/4 v12, 0x0

    #@2a1
    .line 674
    invoke-virtual {v7, v1, v12}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 675
    .line 676
    #@2a4
    .line 677
    move-result-object v1

    #@2a5
    .line 678
    if-eqz v1, :cond_a

    .line 679
    #@2a7
    .line 680
    iget-object v12, v1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 681
    #@2a9
    .line 682
    invoke-virtual {v7, v12}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 683
    .line 684
    #@2ac
    .line 685
    move-result-object v12

    #@2ad
    .line 686
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 687
    .line 688
    #@2b0
    .line 689
    move-result v28

    #@2b1
    .line 690
    if-nez v28, :cond_9

    .line 691
    #@2b3
    .line 692
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 693
    .line 694
    #@2b6
    .line 695
    move-result-object v12
    :try_end_3
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_3 .. :try_end_3} :catch_2

    #@2b7
    .line 696
    :goto_7
    move-object/from16 v28, v7

    .line 697
    #@2b9
    .line 698
    goto :goto_8

    #@2ba
    .line 699
    :catch_2
    move-object/from16 v28, v7

    .line 700
    #@2bc
    .line 701
    goto :goto_9

    #@2bd
    .line 702
    :cond_9
    move-object/from16 v12, v27

    .line 703
    #@2bf
    .line 704
    goto :goto_7

    #@2c0
    .line 705
    :goto_8
    :try_start_4
    iget-object v7, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_4
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_4 .. :try_end_4} :catch_4

    .line 706
    #@2c2
    .line 707
    :try_start_5
    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_5
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_5 .. :try_end_5} :catch_3

    .line 708
    #@2c4
    .line 709
    move-object/from16 v34, v7

    .line 710
    #@2c6
    .line 711
    move v7, v1

    #@2c7
    .line 712
    move-object v1, v12

    #@2c8
    .line 713
    move-object/from16 v12, v34

    .line 714
    #@2ca
    .line 715
    goto :goto_b

    #@2cb
    .line 716
    :catch_3
    move-object/from16 v27, v7

    .line 717
    #@2cd
    .line 718
    goto :goto_a

    #@2ce
    .line 719
    :cond_a
    move-object/from16 v28, v7

    .line 720
    #@2d0
    .line 721
    move-object/from16 v1, v27

    .line 722
    #@2d2
    .line 723
    move-object v12, v1

    #@2d3
    .line 724
    goto :goto_4

    #@2d4
    .line 725
    :goto_9
    move-object/from16 v12, v27

    .line 726
    #@2d6
    .line 727
    :catch_4
    :goto_a
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 728
    .line 729
    #@2d9
    .line 730
    iget-object v1, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 731
    #@2db
    .line 732
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 733
    .line 734
    #@2de
    .line 735
    move-result-object v7

    #@2df
    .line 736
    move-object/from16 v30, v13

    .line 737
    #@2e1
    .line 738
    const-string v13, "Error retrieving package info. appId, appName"

    .line 739
    #@2e3
    .line 740
    invoke-virtual {v1, v13, v7, v12}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 741
    .line 742
    #@2e6
    .line 743
    move-object v1, v12

    #@2e7
    .line 744
    move-object/from16 v12, v27

    .line 745
    #@2e9
    .line 746
    move-object/from16 v13, v30

    .line 747
    #@2eb
    .line 748
    goto :goto_4

    #@2ec
    .line 749
    :goto_b
    iput-object v6, v10, Lax/bd/l1;->Y:Ljava/lang/String;

    .line 750
    #@2ee
    .line 751
    iput-object v13, v10, Lax/bd/l1;->o0:Ljava/lang/String;

    .line 752
    #@2f0
    .line 753
    iput-object v12, v10, Lax/bd/l1;->Z:Ljava/lang/String;

    .line 754
    #@2f2
    .line 755
    iput v7, v10, Lax/bd/l1;->n0:I

    .line 756
    #@2f4
    .line 757
    iput-object v1, v10, Lax/bd/l1;->p0:Ljava/lang/String;

    .line 758
    #@2f6
    .line 759
    const-wide/16 v12, 0x0

    .line 760
    #@2f8
    .line 761
    iput-wide v12, v10, Lax/bd/l1;->q0:J

    .line 762
    #@2fa
    .line 763
    invoke-virtual {v11}, Lax/bd/d3;->e()I

    .line 764
    .line 765
    #@2fd
    .line 766
    move-result v1

    #@2fe
    .line 767
    if-eqz v1, :cond_11

    .line 768
    #@300
    .line 769
    const/4 v7, 0x1

    #@301
    .line 770
    if-eq v1, v7, :cond_10

    .line 771
    #@303
    .line 772
    const/4 v7, 0x3

    #@304
    .line 773
    if-eq v1, v7, :cond_f

    .line 774
    #@306
    .line 775
    const/4 v7, 0x4

    #@307
    .line 776
    if-eq v1, v7, :cond_e

    .line 777
    #@309
    .line 778
    const/4 v7, 0x6

    #@30a
    .line 779
    if-eq v1, v7, :cond_d

    .line 780
    #@30c
    .line 781
    const/4 v7, 0x7

    #@30d
    .line 782
    if-eq v1, v7, :cond_c

    .line 783
    #@30f
    .line 784
    const/16 v7, 0x8

    .line 785
    #@311
    .line 786
    if-eq v1, v7, :cond_b

    .line 787
    #@313
    .line 788
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 789
    .line 790
    #@316
    .line 791
    iget-object v7, v4, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 792
    #@318
    .line 793
    const-string v12, "App measurement disabled"

    .line 794
    #@31a
    .line 795
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 796
    .line 797
    #@31d
    .line 798
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 799
    .line 800
    #@320
    .line 801
    iget-object v7, v4, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 802
    #@322
    .line 803
    const-string v12, "Invalid scion state in identity"

    .line 804
    #@324
    .line 805
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 806
    .line 807
    #@327
    .line 808
    goto :goto_c

    #@328
    .line 809
    :cond_b
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 810
    .line 811
    #@32b
    .line 812
    iget-object v7, v4, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 813
    #@32d
    .line 814
    const-string v12, "App measurement disabled due to denied storage consent"

    .line 815
    #@32f
    .line 816
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 817
    .line 818
    #@332
    .line 819
    goto :goto_c

    #@333
    .line 820
    :cond_c
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 821
    .line 822
    #@336
    .line 823
    iget-object v7, v4, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 824
    #@338
    .line 825
    const-string v12, "App measurement disabled via the global data collection setting"

    .line 826
    #@33a
    .line 827
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 828
    .line 829
    #@33d
    .line 830
    goto :goto_c

    #@33e
    .line 831
    :cond_d
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 832
    .line 833
    #@341
    .line 834
    iget-object v7, v4, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 835
    #@343
    .line 836
    const-string v12, "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics"

    .line 837
    #@345
    .line 838
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 839
    .line 840
    #@348
    .line 841
    goto :goto_c

    #@349
    .line 842
    :cond_e
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 843
    .line 844
    #@34c
    .line 845
    iget-object v7, v4, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 846
    #@34e
    .line 847
    const-string v12, "App measurement disabled via the manifest"

    .line 848
    #@350
    .line 849
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 850
    .line 851
    #@353
    .line 852
    goto :goto_c

    #@354
    .line 853
    :cond_f
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 854
    .line 855
    #@357
    .line 856
    iget-object v7, v4, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 857
    #@359
    .line 858
    const-string v12, "App measurement disabled by setAnalyticsCollectionEnabled(false)"

    .line 859
    #@35b
    .line 860
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 861
    .line 862
    #@35e
    .line 863
    goto :goto_c

    #@35f
    .line 864
    :cond_10
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 865
    .line 866
    #@362
    .line 867
    iget-object v7, v4, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 868
    #@364
    .line 869
    const-string v12, "App measurement deactivated via the manifest"

    .line 870
    #@366
    .line 871
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 872
    .line 873
    #@369
    .line 874
    goto :goto_c

    #@36a
    .line 875
    :cond_11
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 876
    .line 877
    #@36d
    .line 878
    iget-object v7, v4, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 879
    #@36f
    .line 880
    const-string v12, "App measurement collection enabled"

    .line 881
    #@371
    .line 882
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 883
    .line 884
    #@374
    .line 885
    :goto_c
    iput-object v0, v10, Lax/bd/l1;->w0:Ljava/lang/String;

    .line 886
    #@376
    .line 887
    :try_start_6
    iget-object v7, v11, Lax/bd/d3;->y0:Ljava/lang/String;

    .line 888
    #@378
    .line 889
    invoke-static {v5, v7}, Lax/bd/k0;->i(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 890
    .line 891
    #@37b
    .line 892
    move-result-object v7

    #@37c
    .line 893
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 894
    .line 895
    #@37f
    .line 896
    move-result v12

    #@380
    .line 897
    if-eqz v12, :cond_12

    .line 898
    #@382
    .line 899
    goto :goto_d

    #@383
    .line 900
    :cond_12
    move-object v0, v7

    #@384
    .line 901
    :goto_d
    iput-object v0, v10, Lax/bd/l1;->w0:Ljava/lang/String;

    .line 902
    #@386
    .line 903
    if-nez v1, :cond_13

    .line 904
    #@388
    .line 905
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 906
    .line 907
    #@38b
    .line 908
    iget-object v0, v4, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 909
    #@38d
    .line 910
    const-string v1, "App measurement enabled for app package, google app id"

    .line 911
    #@38f
    .line 912
    iget-object v7, v10, Lax/bd/l1;->Y:Ljava/lang/String;

    .line 913
    #@391
    .line 914
    iget-object v12, v10, Lax/bd/l1;->w0:Ljava/lang/String;

    .line 915
    #@393
    .line 916
    invoke-virtual {v0, v1, v7, v12}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_5

    .line 917
    .line 918
    #@396
    .line 919
    :cond_13
    :goto_e
    const/4 v1, 0x0

    #@397
    .line 920
    goto :goto_f

    #@398
    .line 921
    :catch_5
    move-exception v0

    #@399
    .line 922
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 923
    .line 924
    #@39c
    .line 925
    iget-object v1, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 926
    #@39e
    .line 927
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 928
    .line 929
    #@3a1
    .line 930
    move-result-object v6

    #@3a2
    .line 931
    const-string v7, "Fetching Google App Id failed with exception. appId"

    .line 932
    #@3a4
    .line 933
    invoke-virtual {v1, v7, v6, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 934
    .line 935
    #@3a7
    .line 936
    goto :goto_e

    #@3a8
    .line 937
    :goto_f
    iput-object v1, v10, Lax/bd/l1;->t0:Ljava/util/List;

    .line 938
    #@3aa
    .line 939
    iget-object v0, v11, Lax/bd/d3;->Z:Lax/bd/l;

    .line 940
    #@3ac
    .line 941
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 942
    #@3ae
    .line 943
    check-cast v1, Lax/bd/d3;

    .line 944
    #@3b0
    .line 945
    const-string v6, "analytics.safelisted_events"

    .line 946
    #@3b2
    .line 947
    invoke-static {v6}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 948
    .line 949
    #@3b5
    .line 950
    invoke-virtual {v0}, Lax/bd/l;->t()Landroid/os/Bundle;

    .line 951
    .line 952
    #@3b8
    .line 953
    move-result-object v0

    #@3b9
    .line 954
    if-nez v0, :cond_14

    .line 955
    #@3bb
    .line 956
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 957
    #@3bd
    .line 958
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 959
    .line 960
    #@3c0
    .line 961
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 962
    #@3c2
    .line 963
    const-string v6, "Failed to load metadata: Metadata bundle is null"

    .line 964
    #@3c4
    .line 965
    invoke-virtual {v0, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 966
    .line 967
    #@3c7
    .line 968
    :goto_10
    const/4 v0, 0x0

    #@3c8
    .line 969
    goto :goto_11

    #@3c9
    .line 970
    :cond_14
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 971
    .line 972
    #@3cc
    .line 973
    move-result v7

    #@3cd
    .line 974
    if-nez v7, :cond_15

    .line 975
    #@3cf
    .line 976
    goto :goto_10

    #@3d0
    .line 977
    :cond_15
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 978
    .line 979
    #@3d3
    .line 980
    move-result v0

    #@3d4
    .line 981
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 982
    .line 983
    #@3d7
    .line 984
    move-result-object v0

    #@3d8
    .line 985
    :goto_11
    if-eqz v0, :cond_16

    .line 986
    #@3da
    .line 987
    :try_start_7
    iget-object v6, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 988
    #@3dc
    .line 989
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 990
    .line 991
    #@3df
    .line 992
    move-result-object v6

    #@3e0
    .line 993
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 994
    .line 995
    #@3e3
    .line 996
    move-result v0

    #@3e4
    .line 997
    invoke-virtual {v6, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 998
    .line 999
    #@3e7
    .line 1000
    move-result-object v0

    #@3e8
    .line 1001
    if-nez v0, :cond_17

    .line 1002
    #@3ea
    .line 1003
    :cond_16
    :goto_12
    const/4 v0, 0x0

    #@3eb
    .line 1004
    goto :goto_13

    #@3ec
    .line 1005
    :cond_17
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1006
    .line 1007
    #@3ef
    .line 1008
    move-result-object v0
    :try_end_7
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_7 .. :try_end_7} :catch_6

    #@3f0
    .line 1009
    goto :goto_13

    #@3f1
    .line 1010
    :catch_6
    move-exception v0

    #@3f2
    .line 1011
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1012
    #@3f4
    .line 1013
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1014
    .line 1015
    #@3f7
    .line 1016
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1017
    #@3f9
    .line 1018
    const-string v6, "Failed to load string array from metadata: resource not found"

    .line 1019
    #@3fb
    .line 1020
    invoke-virtual {v1, v0, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1021
    .line 1022
    #@3fe
    .line 1023
    goto :goto_12

    #@3ff
    .line 1024
    :goto_13
    if-nez v0, :cond_18

    .line 1025
    #@401
    .line 1026
    goto :goto_14

    #@402
    .line 1027
    :cond_18
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1028
    .line 1029
    #@405
    .line 1030
    move-result v1

    #@406
    .line 1031
    if-eqz v1, :cond_19

    .line 1032
    #@408
    .line 1033
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1034
    .line 1035
    #@40b
    .line 1036
    iget-object v0, v4, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 1037
    #@40d
    .line 1038
    const-string v1, "Safelisted event list is empty. Ignoring"

    .line 1039
    #@40f
    .line 1040
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1041
    .line 1042
    #@412
    .line 1043
    goto :goto_15

    #@413
    .line 1044
    :cond_19
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1045
    .line 1046
    #@416
    .line 1047
    move-result-object v1

    #@417
    .line 1048
    :cond_1a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1049
    .line 1050
    #@41a
    .line 1051
    move-result v4

    #@41b
    .line 1052
    if-eqz v4, :cond_1b

    .line 1053
    #@41d
    .line 1054
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1055
    .line 1056
    #@420
    .line 1057
    move-result-object v4

    #@421
    .line 1058
    check-cast v4, Ljava/lang/String;

    .line 1059
    #@423
    .line 1060
    iget-object v6, v11, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 1061
    #@425
    .line 1062
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 1063
    .line 1064
    #@428
    .line 1065
    const-string v7, "safelisted event"

    .line 1066
    #@42a
    .line 1067
    invoke-virtual {v6, v7, v4}, Lax/bd/j9;->l0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1068
    .line 1069
    #@42d
    .line 1070
    move-result v4

    #@42e
    .line 1071
    if-nez v4, :cond_1a

    .line 1072
    #@430
    .line 1073
    goto :goto_15

    #@431
    .line 1074
    :cond_1b
    :goto_14
    iput-object v0, v10, Lax/bd/l1;->t0:Ljava/util/List;

    .line 1075
    #@433
    .line 1076
    :goto_15
    if-eqz v28, :cond_1c

    .line 1077
    #@435
    .line 1078
    invoke-static {v5}, Lax/oc/a;->a(Landroid/content/Context;)Z

    .line 1079
    .line 1080
    #@438
    .line 1081
    move-result v0

    #@439
    .line 1082
    iput v0, v10, Lax/bd/l1;->v0:I

    .line 1083
    #@43b
    .line 1084
    goto :goto_16

    #@43c
    .line 1085
    :cond_1c
    const/4 v11, 0x0

    #@43d
    .line 1086
    iput v11, v10, Lax/bd/l1;->v0:I

    .line 1087
    #@43f
    .line 1088
    :goto_16
    iget-object v0, v10, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 1089
    #@441
    .line 1090
    check-cast v0, Lax/bd/d3;

    .line 1091
    #@443
    .line 1092
    iget-object v0, v0, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1093
    #@445
    .line 1094
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1095
    .line 1096
    #@448
    .line 1097
    const/4 v7, 0x1

    #@449
    .line 1098
    iput-boolean v7, v10, Lax/bd/d1;->X:Z

    .line 1099
    #@44b
    .line 1100
    new-instance v0, Lax/bd/g6;

    .line 1101
    #@44d
    .line 1102
    invoke-direct {v0, v8}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 1103
    .line 1104
    #@450
    .line 1105
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 1106
    #@452
    .line 1107
    check-cast v1, Lax/bd/d3;

    .line 1108
    #@454
    .line 1109
    iget v4, v1, Lax/bd/d3;->J0:I

    .line 1110
    #@456
    .line 1111
    add-int/2addr v4, v7

    #@457
    .line 1112
    iput v4, v1, Lax/bd/d3;->J0:I

    .line 1113
    #@459
    .line 1114
    invoke-virtual {v0}, Lax/bd/d1;->k()V

    .line 1115
    .line 1116
    #@45c
    .line 1117
    iput-object v0, v8, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 1118
    #@45e
    .line 1119
    iget-boolean v4, v0, Lax/bd/d1;->X:Z

    .line 1120
    #@460
    .line 1121
    if-nez v4, :cond_46

    .line 1122
    #@462
    .line 1123
    iget-object v4, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 1124
    #@464
    .line 1125
    check-cast v4, Lax/bd/d3;

    .line 1126
    #@466
    .line 1127
    iget-object v4, v4, Lax/bd/d3;->q:Landroid/content/Context;

    .line 1128
    #@468
    .line 1129
    const-string v5, "jobscheduler"

    .line 1130
    #@46a
    .line 1131
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1132
    .line 1133
    #@46d
    .line 1134
    move-result-object v4

    #@46e
    .line 1135
    check-cast v4, Landroid/app/job/JobScheduler;

    .line 1136
    #@470
    .line 1137
    iput-object v4, v0, Lax/bd/g6;->Y:Landroid/app/job/JobScheduler;

    .line 1138
    #@472
    .line 1139
    iget-object v1, v1, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1140
    #@474
    .line 1141
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1142
    .line 1143
    #@477
    .line 1144
    const/4 v7, 0x1

    #@478
    .line 1145
    iput-boolean v7, v0, Lax/bd/d1;->X:Z

    .line 1146
    #@47a
    .line 1147
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1148
    .line 1149
    #@47d
    .line 1150
    iget-object v0, v14, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 1151
    #@47f
    .line 1152
    iget-object v1, v14, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 1153
    #@481
    .line 1154
    iget-object v4, v14, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 1155
    #@483
    .line 1156
    iget-object v5, v14, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1157
    #@485
    .line 1158
    invoke-virtual {v3}, Lax/bd/l;->n()V

    .line 1159
    .line 1160
    #@488
    .line 1161
    const-string v6, "App measurement initialized, version"

    .line 1162
    #@48a
    .line 1163
    const-wide/32 v10, 0x1fbd0

    .line 1164
    .line 1165
    #@48d
    .line 1166
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1167
    .line 1168
    #@490
    .line 1169
    move-result-object v7

    #@491
    .line 1170
    invoke-virtual {v1, v7, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1171
    .line 1172
    #@494
    .line 1173
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1174
    .line 1175
    #@497
    .line 1176
    const-string v6, "To enable debug logging run: adb shell setprop log.tag.FA VERBOSE"

    .line 1177
    #@499
    .line 1178
    invoke-virtual {v1, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1179
    .line 1180
    #@49c
    .line 1181
    invoke-virtual/range {v23 .. v23}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 1182
    .line 1183
    #@49f
    .line 1184
    move-result-object v6

    #@4a0
    .line 1185
    iget-object v7, v3, Lax/bd/l;->Y:Ljava/lang/String;

    .line 1186
    #@4a2
    .line 1187
    invoke-virtual {v2, v6, v7}, Lax/bd/j9;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1188
    .line 1189
    #@4a5
    .line 1190
    move-result v7

    #@4a6
    .line 1191
    if-eqz v7, :cond_1d

    .line 1192
    #@4a8
    .line 1193
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1194
    .line 1195
    #@4ab
    .line 1196
    const-string v6, "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none."

    .line 1197
    #@4ad
    .line 1198
    invoke-virtual {v1, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1199
    .line 1200
    #@4b0
    .line 1201
    goto :goto_17

    #@4b1
    .line 1202
    :cond_1d
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1203
    .line 1204
    #@4b4
    .line 1205
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1206
    .line 1207
    #@4b7
    .line 1208
    move-result-object v6

    #@4b8
    .line 1209
    const-string v7, "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "

    .line 1210
    #@4ba
    .line 1211
    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1212
    .line 1213
    #@4bd
    .line 1214
    move-result-object v6

    #@4be
    .line 1215
    invoke-virtual {v1, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1216
    .line 1217
    #@4c1
    .line 1218
    :goto_17
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1219
    .line 1220
    #@4c4
    .line 1221
    const-string v6, "Debug-level message logging enabled"

    .line 1222
    #@4c6
    .line 1223
    invoke-virtual {v0, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1224
    .line 1225
    #@4c9
    .line 1226
    iget v6, v8, Lax/bd/d3;->J0:I

    .line 1227
    #@4cb
    .line 1228
    iget-object v7, v8, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1229
    #@4cd
    .line 1230
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1231
    .line 1232
    #@4d0
    .line 1233
    move-result v10

    #@4d1
    .line 1234
    if-eq v6, v10, :cond_1e

    .line 1235
    #@4d3
    .line 1236
    invoke-static {v14}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1237
    .line 1238
    #@4d6
    .line 1239
    iget v6, v8, Lax/bd/d3;->J0:I

    .line 1240
    #@4d8
    .line 1241
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1242
    .line 1243
    #@4db
    .line 1244
    move-result-object v6

    #@4dc
    .line 1245
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1246
    .line 1247
    #@4df
    .line 1248
    move-result v7

    #@4e0
    .line 1249
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1250
    .line 1251
    #@4e3
    .line 1252
    move-result-object v7

    #@4e4
    .line 1253
    const-string v10, "Not all components initialized"

    .line 1254
    #@4e6
    .line 1255
    invoke-virtual {v5, v10, v6, v7}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1256
    .line 1257
    #@4e9
    .line 1258
    :cond_1e
    const/4 v7, 0x1

    #@4ea
    .line 1259
    iput-boolean v7, v8, Lax/bd/d3;->E0:Z

    .line 1260
    #@4ec
    .line 1261
    const-string v6, "gmp_app_id"

    .line 1262
    #@4ee
    .line 1263
    iget-wide v10, v8, Lax/bd/d3;->M0:J

    .line 1264
    #@4f0
    .line 1265
    sget-object v7, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 1266
    #@4f2
    .line 1267
    const-class v12, Lax/bd/k4;

    .line 1268
    #@4f4
    .line 1269
    iget-object v13, v8, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 1270
    #@4f6
    .line 1271
    invoke-static/range {v24 .. v24}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1272
    .line 1273
    #@4f9
    .line 1274
    invoke-virtual/range {v24 .. v24}, Lax/bd/z2;->i()V

    .line 1275
    .line 1276
    #@4fc
    .line 1277
    move-object/from16 v23, v14

    .line 1278
    #@4fe
    .line 1279
    iget-object v14, v8, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 1280
    #@500
    .line 1281
    invoke-static {v14}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 1282
    .line 1283
    #@503
    .line 1284
    iget-object v14, v8, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 1285
    #@505
    .line 1286
    invoke-virtual {v14}, Lax/bd/g6;->n()I

    .line 1287
    .line 1288
    #@508
    .line 1289
    move-result v14

    #@509
    .line 1290
    invoke-static {}, Lax/xc/fd;->a()V

    .line 1291
    .line 1292
    #@50c
    .line 1293
    move-object/from16 v24, v1

    .line 1294
    #@50e
    .line 1295
    sget-object v1, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 1296
    #@510
    .line 1297
    move-object/from16 v25, v6

    .line 1298
    #@512
    .line 1299
    const/4 v6, 0x0

    #@513
    .line 1300
    invoke-virtual {v3, v6, v1}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 1301
    .line 1302
    #@516
    .line 1303
    move-result v1

    #@517
    .line 1304
    const/4 v6, 0x2

    #@518
    .line 1305
    if-ne v14, v6, :cond_1f

    .line 1306
    #@51a
    .line 1307
    const/4 v6, 0x1

    #@51b
    .line 1308
    goto :goto_18

    #@51c
    .line 1309
    :cond_1f
    const/4 v6, 0x0

    #@51d
    .line 1310
    :goto_18
    const-wide/16 v26, 0x1

    .line 1311
    #@51f
    .line 1312
    if-eqz v1, :cond_20

    .line 1313
    #@521
    .line 1314
    invoke-virtual {v2}, Lax/bd/f4;->i()V

    .line 1315
    .line 1316
    #@524
    .line 1317
    invoke-virtual {v2}, Lax/bd/j9;->F()J

    .line 1318
    .line 1319
    #@527
    .line 1320
    move-result-wide v30

    #@528
    .line 1321
    cmp-long v1, v30, v26

    .line 1322
    #@52a
    .line 1323
    if-nez v1, :cond_20

    .line 1324
    #@52c
    .line 1325
    goto :goto_19

    #@52d
    .line 1326
    :cond_20
    if-eqz v6, :cond_21

    .line 1327
    #@52f
    .line 1328
    const/4 v6, 0x1

    #@530
    .line 1329
    :goto_19
    invoke-virtual {v2}, Lax/bd/f4;->i()V

    .line 1330
    .line 1331
    #@533
    .line 1332
    new-instance v1, Landroid/content/IntentFilter;

    .line 1333
    #@535
    .line 1334
    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    .line 1335
    .line 1336
    #@538
    .line 1337
    const-string v14, "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"

    .line 1338
    #@53a
    .line 1339
    invoke-virtual {v1, v14}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 1340
    .line 1341
    #@53d
    .line 1342
    const-string v14, "com.google.android.gms.measurement.BATCHES_AVAILABLE"

    .line 1343
    #@53f
    .line 1344
    invoke-virtual {v1, v14}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 1345
    .line 1346
    #@542
    .line 1347
    new-instance v14, Lax/bd/n9;

    .line 1348
    #@544
    .line 1349
    invoke-direct {v14, v9}, Lax/bd/n9;-><init>(Lax/bd/d3;)V

    .line 1350
    .line 1351
    #@547
    .line 1352
    move/from16 v28, v6

    .line 1353
    #@549
    .line 1354
    iget-object v6, v9, Lax/bd/d3;->q:Landroid/content/Context;

    .line 1355
    #@54b
    .line 1356
    invoke-static {v6, v14, v1}, Lax/n0/b;->e(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 1357
    .line 1358
    #@54e
    .line 1359
    iget-object v1, v9, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1360
    #@550
    .line 1361
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1362
    .line 1363
    #@553
    .line 1364
    iget-object v1, v1, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 1365
    #@555
    .line 1366
    const-string v6, "Registered app receiver"

    .line 1367
    #@557
    .line 1368
    invoke-virtual {v1, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1369
    .line 1370
    #@55a
    .line 1371
    if-eqz v28, :cond_21

    .line 1372
    #@55c
    .line 1373
    iget-object v1, v8, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 1374
    #@55e
    .line 1375
    invoke-static {v1}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 1376
    .line 1377
    #@561
    .line 1378
    iget-object v1, v8, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 1379
    #@563
    .line 1380
    sget-object v6, Lax/bd/a1;->C:Lax/bd/z0;

    .line 1381
    #@565
    .line 1382
    const/4 v14, 0x0

    #@566
    .line 1383
    invoke-virtual {v6, v14}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1384
    .line 1385
    #@569
    .line 1386
    move-result-object v6

    #@56a
    .line 1387
    check-cast v6, Ljava/lang/Long;

    .line 1388
    #@56c
    .line 1389
    move-object v14, v8

    #@56d
    .line 1390
    move-object/from16 v28, v9

    .line 1391
    #@56f
    .line 1392
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 1393
    .line 1394
    #@572
    .line 1395
    move-result-wide v8

    #@573
    .line 1396
    invoke-virtual {v1, v8, v9}, Lax/bd/g6;->m(J)V

    .line 1397
    .line 1398
    #@576
    .line 1399
    goto :goto_1a

    #@577
    .line 1400
    :cond_21
    move-object v14, v8

    #@578
    .line 1401
    move-object/from16 v28, v9

    .line 1402
    #@57a
    .line 1403
    :goto_1a
    iget-object v1, v15, Lax/bd/k2;->p0:Lax/bd/j2;

    .line 1404
    #@57c
    .line 1405
    invoke-virtual {v15}, Lax/bd/k2;->p()Lax/bd/l4;

    .line 1406
    .line 1407
    #@57f
    .line 1408
    move-result-object v6

    #@580
    .line 1409
    iget v8, v6, Lax/bd/l4;->b:I

    .line 1410
    #@582
    .line 1411
    const-string v9, "google_analytics_default_allow_ad_storage"

    .line 1412
    #@584
    .line 1413
    move-object/from16 v30, v6

    .line 1414
    #@586
    .line 1415
    const/4 v6, 0x0

    #@587
    .line 1416
    invoke-virtual {v3, v9, v6}, Lax/bd/l;->x(Ljava/lang/String;Z)Lax/bd/i4;

    .line 1417
    .line 1418
    #@58a
    .line 1419
    move-result-object v9

    #@58b
    .line 1420
    move-object/from16 v31, v14

    .line 1421
    #@58d
    .line 1422
    const-string v14, "google_analytics_default_allow_analytics_storage"

    .line 1423
    #@58f
    .line 1424
    invoke-virtual {v3, v14, v6}, Lax/bd/l;->x(Ljava/lang/String;Z)Lax/bd/i4;

    .line 1425
    .line 1426
    #@592
    .line 1427
    move-result-object v14

    #@593
    .line 1428
    move-object/from16 v6, v17

    .line 1429
    #@595
    .line 1430
    if-ne v9, v6, :cond_22

    .line 1431
    #@597
    .line 1432
    if-eq v14, v6, :cond_23

    .line 1433
    #@599
    .line 1434
    :cond_22
    move-object/from16 v17, v1

    .line 1435
    #@59b
    .line 1436
    goto :goto_1b

    #@59c
    .line 1437
    :cond_23
    move-object/from16 v17, v1

    .line 1438
    #@59e
    .line 1439
    move-object/from16 v33, v2

    .line 1440
    #@5a0
    .line 1441
    move-object/from16 v32, v5

    .line 1442
    #@5a2
    .line 1443
    goto :goto_1c

    #@5a3
    .line 1444
    :goto_1b
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 1445
    .line 1446
    #@5a6
    .line 1447
    move-result-object v1

    #@5a7
    .line 1448
    move-object/from16 v32, v5

    .line 1449
    #@5a9
    .line 1450
    const-string v5, "consent_source"

    .line 1451
    #@5ab
    .line 1452
    move-object/from16 v33, v2

    .line 1453
    #@5ad
    .line 1454
    const/16 v2, 0x64

    .line 1455
    #@5af
    .line 1456
    invoke-interface {v1, v5, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1457
    .line 1458
    #@5b2
    .line 1459
    move-result v1

    #@5b3
    .line 1460
    const/16 v2, -0xa

    .line 1461
    #@5b5
    .line 1462
    invoke-static {v2, v1}, Lax/bd/l4;->l(II)Z

    .line 1463
    .line 1464
    #@5b8
    .line 1465
    move-result v1

    #@5b9
    .line 1466
    if-eqz v1, :cond_24

    .line 1467
    #@5bb
    .line 1468
    new-instance v1, Ljava/util/EnumMap;

    .line 1469
    #@5bd
    .line 1470
    invoke-direct {v1, v12}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 1471
    .line 1472
    #@5c0
    .line 1473
    sget-object v5, Lax/bd/k4;->X:Lax/bd/k4;

    .line 1474
    #@5c2
    .line 1475
    invoke-virtual {v1, v5, v9}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1476
    .line 1477
    #@5c5
    .line 1478
    invoke-virtual {v1, v7, v14}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1479
    .line 1480
    #@5c8
    .line 1481
    new-instance v5, Lax/bd/l4;

    .line 1482
    #@5ca
    .line 1483
    invoke-direct {v5, v1, v2}, Lax/bd/l4;-><init>(Ljava/util/EnumMap;I)V

    .line 1484
    .line 1485
    #@5cd
    .line 1486
    const/4 v2, 0x0

    #@5ce
    .line 1487
    goto :goto_1f

    #@5cf
    .line 1488
    :cond_24
    :goto_1c
    invoke-virtual/range {v31 .. v31}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 1489
    .line 1490
    #@5d2
    .line 1491
    move-result-object v1

    #@5d3
    .line 1492
    invoke-virtual {v1}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 1493
    .line 1494
    #@5d6
    .line 1495
    move-result-object v1

    #@5d7
    .line 1496
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1497
    .line 1498
    #@5da
    .line 1499
    move-result v1

    #@5db
    .line 1500
    if-nez v1, :cond_25

    .line 1501
    #@5dd
    .line 1502
    if-eqz v8, :cond_26

    .line 1503
    #@5df
    .line 1504
    const/16 v1, 0x1e

    .line 1505
    #@5e1
    .line 1506
    if-eq v8, v1, :cond_26

    .line 1507
    #@5e3
    .line 1508
    const/16 v1, 0xa

    .line 1509
    #@5e5
    .line 1510
    if-eq v8, v1, :cond_26

    .line 1511
    #@5e7
    .line 1512
    const/16 v1, 0x28

    .line 1513
    #@5e9
    .line 1514
    if-ne v8, v1, :cond_25

    .line 1515
    #@5eb
    .line 1516
    goto :goto_1e

    #@5ec
    .line 1517
    :cond_25
    const/4 v2, 0x0

    #@5ed
    .line 1518
    :goto_1d
    const/4 v5, 0x0

    #@5ee
    .line 1519
    goto :goto_1f

    #@5ef
    .line 1520
    :cond_26
    :goto_1e
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1521
    .line 1522
    #@5f2
    .line 1523
    new-instance v1, Lax/bd/l4;

    .line 1524
    #@5f4
    .line 1525
    const/16 v2, -0xa

    .line 1526
    #@5f6
    .line 1527
    invoke-direct {v1, v2}, Lax/bd/l4;-><init>(I)V

    .line 1528
    .line 1529
    #@5f9
    .line 1530
    const/4 v2, 0x0

    #@5fa
    .line 1531
    invoke-virtual {v13, v1, v2}, Lax/bd/z5;->D(Lax/bd/l4;Z)V

    .line 1532
    .line 1533
    #@5fd
    .line 1534
    goto :goto_1d

    #@5fe
    .line 1535
    :goto_1f
    if-eqz v5, :cond_27

    .line 1536
    #@600
    .line 1537
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1538
    .line 1539
    #@603
    .line 1540
    const/4 v1, 0x1

    #@604
    .line 1541
    invoke-virtual {v13, v5, v1}, Lax/bd/z5;->D(Lax/bd/l4;Z)V

    .line 1542
    .line 1543
    #@607
    .line 1544
    goto :goto_20

    #@608
    .line 1545
    :cond_27
    move-object/from16 v5, v30

    .line 1546
    #@60a
    .line 1547
    :goto_20
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1548
    .line 1549
    #@60d
    .line 1550
    iget-object v1, v13, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 1551
    #@60f
    .line 1552
    check-cast v1, Lax/bd/d3;

    .line 1553
    #@611
    .line 1554
    invoke-virtual {v13, v5}, Lax/bd/z5;->m(Lax/bd/l4;)V

    .line 1555
    .line 1556
    #@614
    .line 1557
    invoke-virtual {v15}, Lax/bd/f4;->i()V

    .line 1558
    .line 1559
    #@617
    .line 1560
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 1561
    .line 1562
    #@61a
    .line 1563
    move-result-object v5

    #@61b
    .line 1564
    const-string v8, "dma_consent_settings"

    .line 1565
    #@61d
    .line 1566
    const/4 v14, 0x0

    #@61e
    .line 1567
    invoke-interface {v5, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1568
    .line 1569
    #@621
    .line 1570
    move-result-object v5

    #@622
    .line 1571
    invoke-static {v5}, Lax/bd/z;->b(Ljava/lang/String;)Lax/bd/z;

    .line 1572
    .line 1573
    #@625
    .line 1574
    move-result-object v5

    #@626
    .line 1575
    iget v5, v5, Lax/bd/z;->a:I

    .line 1576
    #@628
    .line 1577
    const-string v8, "google_analytics_default_allow_ad_personalization_signals"

    .line 1578
    #@62a
    .line 1579
    const/4 v9, 0x1

    #@62b
    .line 1580
    invoke-virtual {v3, v8, v9}, Lax/bd/l;->x(Ljava/lang/String;Z)Lax/bd/i4;

    .line 1581
    .line 1582
    #@62e
    .line 1583
    move-result-object v8

    #@62f
    .line 1584
    if-eq v8, v6, :cond_28

    .line 1585
    #@631
    .line 1586
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1587
    .line 1588
    #@634
    .line 1589
    const-string v14, "Default ad personalization consent from Manifest"

    .line 1590
    #@636
    .line 1591
    invoke-virtual {v4, v8, v14}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1592
    .line 1593
    #@639
    .line 1594
    :cond_28
    const-string v8, "google_analytics_default_allow_ad_user_data"

    .line 1595
    #@63b
    .line 1596
    invoke-virtual {v3, v8, v9}, Lax/bd/l;->x(Ljava/lang/String;Z)Lax/bd/i4;

    .line 1597
    .line 1598
    #@63e
    .line 1599
    move-result-object v8

    #@63f
    .line 1600
    if-eq v8, v6, :cond_29

    .line 1601
    #@641
    .line 1602
    const/16 v14, -0xa

    .line 1603
    #@643
    .line 1604
    invoke-static {v14, v5}, Lax/bd/l4;->l(II)Z

    .line 1605
    .line 1606
    #@646
    .line 1607
    move-result v19

    #@647
    .line 1608
    if-eqz v19, :cond_29

    .line 1609
    #@649
    .line 1610
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1611
    .line 1612
    #@64c
    .line 1613
    new-instance v5, Ljava/util/EnumMap;

    .line 1614
    #@64e
    .line 1615
    invoke-direct {v5, v12}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 1616
    .line 1617
    #@651
    .line 1618
    sget-object v6, Lax/bd/k4;->Z:Lax/bd/k4;

    .line 1619
    #@653
    .line 1620
    invoke-virtual {v5, v6, v8}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1621
    .line 1622
    #@656
    .line 1623
    new-instance v6, Lax/bd/z;

    .line 1624
    #@658
    .line 1625
    const/4 v8, 0x0

    #@659
    .line 1626
    invoke-direct {v6, v5, v14, v8, v8}, Lax/bd/z;-><init>(Ljava/util/EnumMap;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 1627
    .line 1628
    #@65c
    .line 1629
    invoke-virtual {v13, v6, v9}, Lax/bd/z5;->C(Lax/bd/z;Z)V

    .line 1630
    .line 1631
    #@65f
    .line 1632
    goto :goto_21

    #@660
    .line 1633
    :cond_29
    invoke-virtual/range {v31 .. v31}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 1634
    .line 1635
    #@663
    .line 1636
    move-result-object v8

    #@664
    .line 1637
    invoke-virtual {v8}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 1638
    .line 1639
    #@667
    .line 1640
    move-result-object v8

    #@668
    .line 1641
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1642
    .line 1643
    #@66b
    .line 1644
    move-result v8

    #@66c
    .line 1645
    if-nez v8, :cond_2b

    .line 1646
    #@66e
    .line 1647
    if-eqz v5, :cond_2a

    .line 1648
    #@670
    .line 1649
    const/16 v8, 0x1e

    .line 1650
    #@672
    .line 1651
    if-ne v5, v8, :cond_2b

    .line 1652
    #@674
    .line 1653
    :cond_2a
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1654
    .line 1655
    #@677
    .line 1656
    new-instance v5, Lax/bd/z;

    .line 1657
    #@679
    .line 1658
    const/16 v6, -0xa

    .line 1659
    #@67b
    .line 1660
    const/4 v14, 0x0

    #@67c
    .line 1661
    invoke-direct {v5, v14, v6, v14, v14}, Lax/bd/z;-><init>(Ljava/lang/Boolean;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 1662
    .line 1663
    #@67f
    .line 1664
    const/4 v9, 0x1

    #@680
    .line 1665
    invoke-virtual {v13, v5, v9}, Lax/bd/z5;->C(Lax/bd/z;Z)V

    .line 1666
    .line 1667
    #@683
    .line 1668
    goto :goto_21

    #@684
    .line 1669
    :cond_2b
    invoke-virtual/range {v31 .. v31}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 1670
    .line 1671
    #@687
    .line 1672
    move-result-object v8

    #@688
    .line 1673
    invoke-virtual {v8}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 1674
    .line 1675
    #@68b
    .line 1676
    move-result-object v8

    #@68c
    .line 1677
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1678
    .line 1679
    #@68f
    .line 1680
    move-result v8

    #@690
    .line 1681
    if-eqz v8, :cond_2d

    .line 1682
    #@692
    .line 1683
    if-eqz v29, :cond_2d

    .line 1684
    #@694
    .line 1685
    move-object/from16 v8, v29

    .line 1686
    #@696
    .line 1687
    iget-object v8, v8, Lax/xc/r1;->Z:Landroid/os/Bundle;

    .line 1688
    #@698
    .line 1689
    if-eqz v8, :cond_2d

    .line 1690
    #@69a
    .line 1691
    const/16 v9, 0x1e

    .line 1692
    #@69c
    .line 1693
    invoke-static {v9, v5}, Lax/bd/l4;->l(II)Z

    .line 1694
    .line 1695
    #@69f
    .line 1696
    move-result v5

    #@6a0
    .line 1697
    if-eqz v5, :cond_2d

    .line 1698
    #@6a2
    .line 1699
    invoke-static {v9, v8}, Lax/bd/z;->c(ILandroid/os/Bundle;)Lax/bd/z;

    .line 1700
    .line 1701
    #@6a5
    .line 1702
    move-result-object v5

    #@6a6
    .line 1703
    iget-object v8, v5, Lax/bd/z;->e:Ljava/util/EnumMap;

    .line 1704
    #@6a8
    .line 1705
    invoke-virtual {v8}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 1706
    .line 1707
    #@6ab
    .line 1708
    move-result-object v8

    #@6ac
    .line 1709
    invoke-interface {v8}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1710
    .line 1711
    #@6af
    .line 1712
    move-result-object v8

    #@6b0
    .line 1713
    :cond_2c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1714
    .line 1715
    #@6b3
    .line 1716
    move-result v9

    #@6b4
    .line 1717
    if-eqz v9, :cond_2d

    .line 1718
    #@6b6
    .line 1719
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1720
    .line 1721
    #@6b9
    .line 1722
    move-result-object v9

    #@6ba
    .line 1723
    check-cast v9, Lax/bd/i4;

    .line 1724
    #@6bc
    .line 1725
    if-eq v9, v6, :cond_2c

    .line 1726
    #@6be
    .line 1727
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1728
    .line 1729
    #@6c1
    .line 1730
    const/4 v9, 0x1

    #@6c2
    .line 1731
    invoke-virtual {v13, v5, v9}, Lax/bd/z5;->C(Lax/bd/z;Z)V

    .line 1732
    .line 1733
    #@6c5
    .line 1734
    :cond_2d
    :goto_21
    const-string v5, "google_analytics_tcf_data_enabled"

    .line 1735
    #@6c7
    .line 1736
    invoke-virtual {v3, v5}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 1737
    .line 1738
    #@6ca
    .line 1739
    move-result-object v5

    #@6cb
    .line 1740
    if-eqz v5, :cond_2e

    .line 1741
    #@6cd
    .line 1742
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1743
    .line 1744
    #@6d0
    .line 1745
    move-result v5

    #@6d1
    .line 1746
    if-eqz v5, :cond_30

    .line 1747
    #@6d3
    .line 1748
    :cond_2e
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1749
    .line 1750
    #@6d6
    .line 1751
    const-string v5, "TCF client enabled."

    .line 1752
    #@6d8
    .line 1753
    invoke-virtual {v0, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1754
    .line 1755
    #@6db
    .line 1756
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1757
    .line 1758
    #@6de
    .line 1759
    invoke-virtual {v13}, Lax/bd/x0;->i()V

    .line 1760
    .line 1761
    #@6e1
    .line 1762
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1763
    #@6e3
    .line 1764
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1765
    .line 1766
    #@6e6
    .line 1767
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 1768
    #@6e8
    .line 1769
    const-string v5, "Register tcfPrefChangeListener."

    .line 1770
    #@6ea
    .line 1771
    invoke-virtual {v0, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1772
    .line 1773
    #@6ed
    .line 1774
    iget-object v0, v13, Lax/bd/z5;->D0:Lax/bd/v5;

    .line 1775
    #@6ef
    .line 1776
    if-nez v0, :cond_2f

    .line 1777
    #@6f1
    .line 1778
    new-instance v0, Lax/bd/b5;

    .line 1779
    #@6f3
    .line 1780
    invoke-direct {v0, v13, v1}, Lax/bd/b5;-><init>(Lax/bd/z5;Lax/bd/h4;)V

    .line 1781
    .line 1782
    #@6f6
    .line 1783
    iput-object v0, v13, Lax/bd/z5;->E0:Lax/bd/b5;

    .line 1784
    #@6f8
    .line 1785
    new-instance v0, Lax/bd/v5;

    .line 1786
    #@6fa
    .line 1787
    invoke-direct {v0, v13}, Lax/bd/v5;-><init>(Lax/bd/z5;)V

    .line 1788
    .line 1789
    #@6fd
    .line 1790
    iput-object v0, v13, Lax/bd/z5;->D0:Lax/bd/v5;

    .line 1791
    #@6ff
    .line 1792
    :cond_2f
    iget-object v0, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 1793
    #@701
    .line 1794
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 1795
    .line 1796
    #@704
    .line 1797
    invoke-virtual {v0}, Lax/bd/k2;->n()Landroid/content/SharedPreferences;

    .line 1798
    .line 1799
    #@707
    .line 1800
    move-result-object v0

    #@708
    .line 1801
    iget-object v5, v13, Lax/bd/z5;->D0:Lax/bd/v5;

    .line 1802
    #@70a
    .line 1803
    invoke-interface {v0, v5}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 1804
    .line 1805
    #@70d
    .line 1806
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1807
    .line 1808
    #@710
    .line 1809
    invoke-virtual {v13}, Lax/bd/z5;->o()V

    .line 1810
    .line 1811
    #@713
    .line 1812
    :cond_30
    iget-object v0, v15, Lax/bd/k2;->o0:Lax/bd/h2;

    .line 1813
    #@715
    .line 1814
    invoke-virtual {v0}, Lax/bd/h2;->a()J

    .line 1815
    .line 1816
    #@718
    .line 1817
    move-result-wide v5

    #@719
    .line 1818
    const-wide/16 v21, 0x0

    .line 1819
    #@71b
    .line 1820
    cmp-long v8, v5, v21

    .line 1821
    #@71d
    .line 1822
    if-nez v8, :cond_31

    .line 1823
    #@71f
    .line 1824
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1825
    .line 1826
    #@722
    .line 1827
    const-string v5, "Persisting first open"

    .line 1828
    #@724
    .line 1829
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1830
    .line 1831
    #@727
    .line 1832
    move-result-object v6

    #@728
    .line 1833
    invoke-virtual {v4, v6, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1834
    .line 1835
    #@72b
    .line 1836
    invoke-virtual {v0, v10, v11}, Lax/bd/h2;->b(J)V

    .line 1837
    .line 1838
    #@72e
    .line 1839
    :cond_31
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1840
    .line 1841
    #@731
    .line 1842
    iget-object v5, v13, Lax/bd/z5;->A0:Lax/bd/o9;

    .line 1843
    #@733
    .line 1844
    invoke-virtual {v5}, Lax/bd/o9;->c()Z

    .line 1845
    .line 1846
    #@736
    .line 1847
    move-result v6

    #@737
    .line 1848
    if-eqz v6, :cond_32

    .line 1849
    #@739
    .line 1850
    invoke-virtual {v5}, Lax/bd/o9;->b()Z

    .line 1851
    .line 1852
    #@73c
    .line 1853
    move-result v6

    #@73d
    .line 1854
    if-eqz v6, :cond_32

    .line 1855
    #@73f
    .line 1856
    iget-object v5, v5, Lax/bd/o9;->a:Lax/bd/d3;

    .line 1857
    #@741
    .line 1858
    iget-object v5, v5, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 1859
    #@743
    .line 1860
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 1861
    .line 1862
    #@746
    .line 1863
    iget-object v5, v5, Lax/bd/k2;->F0:Lax/bd/j2;

    .line 1864
    #@748
    .line 1865
    const/4 v14, 0x0

    #@749
    .line 1866
    invoke-virtual {v5, v14}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 1867
    .line 1868
    #@74c
    .line 1869
    :cond_32
    invoke-virtual/range {v31 .. v31}, Lax/bd/d3;->h()Z

    .line 1870
    .line 1871
    #@74f
    .line 1872
    move-result v5

    #@750
    .line 1873
    if-nez v5, :cond_38

    .line 1874
    #@752
    .line 1875
    invoke-virtual/range {v31 .. v31}, Lax/bd/d3;->a()Z

    .line 1876
    .line 1877
    #@755
    .line 1878
    move-result v0

    #@756
    .line 1879
    if-eqz v0, :cond_37

    .line 1880
    #@758
    .line 1881
    const-string v0, "android.permission.INTERNET"

    .line 1882
    #@75a
    .line 1883
    move-object/from16 v5, v33

    .line 1884
    #@75c
    .line 1885
    invoke-virtual {v5, v0}, Lax/bd/j9;->H(Ljava/lang/String;)Z

    .line 1886
    .line 1887
    #@75f
    .line 1888
    move-result v0

    #@760
    .line 1889
    if-nez v0, :cond_33

    .line 1890
    #@762
    .line 1891
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1892
    .line 1893
    #@765
    .line 1894
    const-string v0, "App is missing INTERNET permission"

    .line 1895
    #@767
    .line 1896
    move-object/from16 v2, v32

    .line 1897
    #@769
    .line 1898
    invoke-virtual {v2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1899
    .line 1900
    #@76c
    .line 1901
    goto :goto_22

    #@76d
    .line 1902
    :cond_33
    move-object/from16 v2, v32

    .line 1903
    #@76f
    .line 1904
    :goto_22
    const-string v0, "android.permission.ACCESS_NETWORK_STATE"

    .line 1905
    #@771
    .line 1906
    invoke-virtual {v5, v0}, Lax/bd/j9;->H(Ljava/lang/String;)Z

    .line 1907
    .line 1908
    #@774
    .line 1909
    move-result v0

    #@775
    .line 1910
    if-nez v0, :cond_34

    .line 1911
    #@777
    .line 1912
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1913
    .line 1914
    #@77a
    .line 1915
    const-string v0, "App is missing ACCESS_NETWORK_STATE permission"

    .line 1916
    #@77c
    .line 1917
    invoke-virtual {v2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1918
    .line 1919
    #@77f
    .line 1920
    :cond_34
    move-object/from16 v8, v31

    .line 1921
    #@781
    .line 1922
    iget-object v0, v8, Lax/bd/d3;->q:Landroid/content/Context;

    .line 1923
    #@783
    .line 1924
    invoke-static {v0}, Lax/oc/c;->a(Landroid/content/Context;)Lax/oc/b;

    .line 1925
    .line 1926
    #@786
    .line 1927
    move-result-object v6

    #@787
    .line 1928
    invoke-virtual {v6}, Lax/oc/b;->c()Z

    .line 1929
    .line 1930
    #@78a
    .line 1931
    move-result v6

    #@78b
    .line 1932
    if-nez v6, :cond_36

    .line 1933
    #@78d
    .line 1934
    invoke-virtual {v3}, Lax/bd/l;->l()Z

    .line 1935
    .line 1936
    #@790
    .line 1937
    move-result v6

    #@791
    .line 1938
    if-nez v6, :cond_36

    .line 1939
    #@793
    .line 1940
    invoke-static {v0}, Lax/bd/j9;->a0(Landroid/content/Context;)Z

    .line 1941
    .line 1942
    #@796
    .line 1943
    move-result v6

    #@797
    .line 1944
    if-nez v6, :cond_35

    .line 1945
    #@799
    .line 1946
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1947
    .line 1948
    #@79c
    .line 1949
    const-string v6, "AppMeasurementReceiver not registered/enabled"

    .line 1950
    #@79e
    .line 1951
    invoke-virtual {v2, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1952
    .line 1953
    #@7a1
    .line 1954
    :cond_35
    invoke-static {v0}, Lax/bd/j9;->B(Landroid/content/Context;)Z

    .line 1955
    .line 1956
    #@7a4
    .line 1957
    move-result v0

    #@7a5
    .line 1958
    if-nez v0, :cond_36

    .line 1959
    #@7a7
    .line 1960
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1961
    .line 1962
    #@7aa
    .line 1963
    const-string v0, "AppMeasurementService not registered/enabled"

    .line 1964
    #@7ac
    .line 1965
    invoke-virtual {v2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1966
    .line 1967
    #@7af
    .line 1968
    :cond_36
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1969
    .line 1970
    #@7b2
    .line 1971
    const-string v0, "Uploading is not possible. App measurement disabled"

    .line 1972
    #@7b4
    .line 1973
    invoke-virtual {v2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1974
    .line 1975
    #@7b7
    .line 1976
    :goto_23
    move-object/from16 v6, v23

    .line 1977
    #@7b9
    .line 1978
    goto/16 :goto_29

    .line 1979
    #@7bb
    .line 1980
    :cond_37
    move-object/from16 v8, v31

    .line 1981
    #@7bd
    .line 1982
    move-object/from16 v5, v33

    .line 1983
    #@7bf
    .line 1984
    goto :goto_23

    #@7c0
    .line 1985
    :cond_38
    move-object/from16 v8, v31

    .line 1986
    #@7c2
    .line 1987
    move-object/from16 v5, v33

    .line 1988
    #@7c4
    .line 1989
    invoke-virtual {v8}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 1990
    .line 1991
    #@7c7
    .line 1992
    move-result-object v6

    #@7c8
    .line 1993
    invoke-virtual {v6}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 1994
    .line 1995
    #@7cb
    .line 1996
    move-result-object v6

    #@7cc
    .line 1997
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1998
    .line 1999
    #@7cf
    .line 2000
    move-result v6

    #@7d0
    .line 2001
    if-nez v6, :cond_3c

    .line 2002
    #@7d2
    .line 2003
    invoke-virtual {v8}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 2004
    .line 2005
    #@7d5
    .line 2006
    move-result-object v6

    #@7d6
    .line 2007
    invoke-virtual {v6}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 2008
    .line 2009
    #@7d9
    .line 2010
    move-result-object v6

    #@7da
    .line 2011
    invoke-virtual {v15}, Lax/bd/f4;->i()V

    .line 2012
    .line 2013
    #@7dd
    .line 2014
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 2015
    .line 2016
    #@7e0
    .line 2017
    move-result-object v9

    #@7e1
    .line 2018
    move-object/from16 v12, v25

    .line 2019
    #@7e3
    .line 2020
    const/4 v14, 0x0

    #@7e4
    .line 2021
    invoke-interface {v9, v12, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2022
    .line 2023
    #@7e7
    .line 2024
    move-result-object v9

    #@7e8
    .line 2025
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2026
    .line 2027
    #@7eb
    .line 2028
    move-result v14

    #@7ec
    .line 2029
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2030
    .line 2031
    #@7ef
    .line 2032
    move-result v19

    #@7f0
    .line 2033
    if-nez v14, :cond_3b

    .line 2034
    #@7f2
    .line 2035
    if-nez v19, :cond_3b

    .line 2036
    #@7f4
    .line 2037
    invoke-static {v6}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2038
    .line 2039
    #@7f7
    .line 2040
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2041
    .line 2042
    #@7fa
    .line 2043
    move-result v6

    #@7fb
    .line 2044
    if-nez v6, :cond_3b

    .line 2045
    #@7fd
    .line 2046
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 2047
    .line 2048
    #@800
    .line 2049
    const-string v6, "Rechecking which service to use due to a GMP App Id change"

    .line 2050
    #@802
    .line 2051
    move-object/from16 v9, v24

    .line 2052
    #@804
    .line 2053
    invoke-virtual {v9, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 2054
    .line 2055
    #@807
    .line 2056
    invoke-virtual {v15}, Lax/bd/f4;->i()V

    .line 2057
    .line 2058
    #@80a
    .line 2059
    invoke-virtual {v15}, Lax/bd/f4;->i()V

    .line 2060
    .line 2061
    #@80d
    .line 2062
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 2063
    .line 2064
    #@810
    .line 2065
    move-result-object v6

    #@811
    .line 2066
    move-object/from16 v9, v16

    .line 2067
    #@813
    .line 2068
    invoke-interface {v6, v9}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 2069
    .line 2070
    #@816
    .line 2071
    move-result v6

    #@817
    .line 2072
    if-eqz v6, :cond_39

    .line 2073
    #@819
    .line 2074
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 2075
    .line 2076
    #@81c
    .line 2077
    move-result-object v6

    #@81d
    .line 2078
    const/4 v14, 0x1

    #@81e
    .line 2079
    invoke-interface {v6, v9, v14}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 2080
    .line 2081
    #@821
    .line 2082
    move-result v6

    #@822
    .line 2083
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2084
    .line 2085
    #@825
    .line 2086
    move-result-object v6

    #@826
    .line 2087
    goto :goto_24

    #@827
    .line 2088
    :cond_39
    const/4 v6, 0x0

    #@828
    .line 2089
    :goto_24
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 2090
    .line 2091
    #@82b
    .line 2092
    move-result-object v14

    #@82c
    .line 2093
    invoke-interface {v14}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2094
    .line 2095
    #@82f
    .line 2096
    move-result-object v14

    #@830
    .line 2097
    invoke-interface {v14}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 2098
    .line 2099
    #@833
    .line 2100
    invoke-interface {v14}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2101
    .line 2102
    #@836
    .line 2103
    if-eqz v6, :cond_3a

    .line 2104
    #@838
    .line 2105
    invoke-virtual {v15}, Lax/bd/f4;->i()V

    .line 2106
    .line 2107
    #@83b
    .line 2108
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 2109
    .line 2110
    #@83e
    .line 2111
    move-result-object v14

    #@83f
    .line 2112
    invoke-interface {v14}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2113
    .line 2114
    #@842
    .line 2115
    move-result-object v14

    #@843
    .line 2116
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2117
    .line 2118
    #@846
    .line 2119
    move-result v6

    #@847
    .line 2120
    invoke-interface {v14, v9, v6}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 2121
    .line 2122
    #@84a
    .line 2123
    invoke-interface {v14}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2124
    .line 2125
    #@84d
    .line 2126
    :cond_3a
    invoke-virtual {v8}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 2127
    .line 2128
    #@850
    .line 2129
    move-result-object v6

    #@851
    .line 2130
    invoke-virtual {v6}, Lax/bd/o1;->m()V

    .line 2131
    .line 2132
    #@854
    .line 2133
    iget-object v6, v8, Lax/bd/d3;->A0:Lax/bd/k7;

    .line 2134
    #@856
    .line 2135
    invoke-virtual {v6}, Lax/bd/k7;->q()V

    .line 2136
    .line 2137
    #@859
    .line 2138
    iget-object v6, v8, Lax/bd/d3;->A0:Lax/bd/k7;

    .line 2139
    #@85b
    .line 2140
    invoke-virtual {v6}, Lax/bd/k7;->o()V

    .line 2141
    .line 2142
    #@85e
    .line 2143
    invoke-virtual {v0, v10, v11}, Lax/bd/h2;->b(J)V

    .line 2144
    .line 2145
    #@861
    .line 2146
    move-object/from16 v0, v17

    .line 2147
    #@863
    .line 2148
    const/4 v14, 0x0

    #@864
    .line 2149
    invoke-virtual {v0, v14}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 2150
    .line 2151
    #@867
    .line 2152
    goto :goto_25

    #@868
    .line 2153
    :cond_3b
    move-object/from16 v0, v17

    .line 2154
    #@86a
    .line 2155
    :goto_25
    invoke-virtual {v8}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 2156
    .line 2157
    #@86d
    .line 2158
    move-result-object v6

    #@86e
    .line 2159
    invoke-virtual {v6}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 2160
    .line 2161
    #@871
    .line 2162
    move-result-object v6

    #@872
    .line 2163
    invoke-virtual {v15}, Lax/bd/f4;->i()V

    .line 2164
    .line 2165
    #@875
    .line 2166
    invoke-virtual {v15}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 2167
    .line 2168
    #@878
    .line 2169
    move-result-object v9

    #@879
    .line 2170
    invoke-interface {v9}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 2171
    .line 2172
    #@87c
    .line 2173
    move-result-object v9

    #@87d
    .line 2174
    invoke-interface {v9, v12, v6}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 2175
    .line 2176
    #@880
    .line 2177
    invoke-interface {v9}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2178
    .line 2179
    #@883
    .line 2180
    goto :goto_26

    #@884
    .line 2181
    :cond_3c
    move-object/from16 v0, v17

    .line 2182
    #@886
    .line 2183
    :goto_26
    invoke-virtual {v15}, Lax/bd/k2;->p()Lax/bd/l4;

    .line 2184
    .line 2185
    #@889
    .line 2186
    move-result-object v6

    #@88a
    .line 2187
    invoke-virtual {v6, v7}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 2188
    .line 2189
    #@88d
    .line 2190
    move-result v6

    #@88e
    .line 2191
    if-nez v6, :cond_3d

    .line 2192
    #@890
    .line 2193
    const/4 v14, 0x0

    #@891
    .line 2194
    invoke-virtual {v0, v14}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 2195
    .line 2196
    #@894
    .line 2197
    :cond_3d
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 2198
    .line 2199
    #@897
    .line 2200
    invoke-virtual {v0}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 2201
    .line 2202
    #@89a
    .line 2203
    move-result-object v0

    #@89b
    .line 2204
    iget-object v6, v13, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2205
    #@89d
    .line 2206
    invoke-virtual {v6, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 2207
    .line 2208
    #@8a0
    .line 2209
    move-object/from16 v9, v28

    .line 2210
    #@8a2
    .line 2211
    :try_start_8
    iget-object v0, v9, Lax/bd/d3;->q:Landroid/content/Context;

    .line 2212
    #@8a4
    .line 2213
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 2214
    .line 2215
    #@8a7
    .line 2216
    move-result-object v0

    #@8a8
    .line 2217
    const-string v6, "com.google.firebase.remoteconfig.FirebaseRemoteConfig"

    .line 2218
    #@8aa
    .line 2219
    invoke-virtual {v0, v6}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_8
    .catch Ljava/lang/ClassNotFoundException; {:try_start_8 .. :try_end_8} :catch_7

    .line 2220
    .line 2221
    #@8ad
    .line 2222
    :cond_3e
    move-object/from16 v6, v23

    .line 2223
    #@8af
    .line 2224
    goto :goto_27

    #@8b0
    .line 2225
    :catch_7
    nop

    #@8b1
    .line 2226
    iget-object v0, v15, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 2227
    #@8b3
    .line 2228
    invoke-virtual {v0}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 2229
    .line 2230
    #@8b6
    .line 2231
    move-result-object v6

    #@8b7
    .line 2232
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2233
    .line 2234
    #@8ba
    .line 2235
    move-result v6

    #@8bb
    .line 2236
    if-nez v6, :cond_3e

    .line 2237
    #@8bd
    .line 2238
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 2239
    .line 2240
    #@8c0
    .line 2241
    move-object/from16 v6, v23

    .line 2242
    #@8c2
    .line 2243
    iget-object v7, v6, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 2244
    #@8c4
    .line 2245
    const-string v9, "Remote config removed with active feature rollouts"

    .line 2246
    #@8c6
    .line 2247
    invoke-virtual {v7, v9}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 2248
    .line 2249
    #@8c9
    .line 2250
    const/4 v14, 0x0

    #@8ca
    .line 2251
    invoke-virtual {v0, v14}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 2252
    .line 2253
    #@8cd
    .line 2254
    :goto_27
    invoke-virtual {v8}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 2255
    .line 2256
    #@8d0
    .line 2257
    move-result-object v0

    #@8d1
    .line 2258
    invoke-virtual {v0}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 2259
    .line 2260
    #@8d4
    .line 2261
    move-result-object v0

    #@8d5
    .line 2262
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2263
    .line 2264
    #@8d8
    .line 2265
    move-result v0

    #@8d9
    .line 2266
    if-nez v0, :cond_42

    .line 2267
    #@8db
    .line 2268
    invoke-virtual {v8}, Lax/bd/d3;->a()Z

    .line 2269
    .line 2270
    #@8de
    .line 2271
    move-result v0

    #@8df
    .line 2272
    iget-object v7, v15, Lax/bd/k2;->Y:Landroid/content/SharedPreferences;

    .line 2273
    #@8e1
    .line 2274
    if-nez v7, :cond_3f

    .line 2275
    #@8e3
    .line 2276
    goto :goto_28

    #@8e4
    .line 2277
    :cond_3f
    const-string v2, "deferred_analytics_collection"

    .line 2278
    #@8e6
    .line 2279
    invoke-interface {v7, v2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 2280
    .line 2281
    #@8e9
    .line 2282
    move-result v2

    #@8ea
    .line 2283
    :goto_28
    if-nez v2, :cond_40

    .line 2284
    #@8ec
    .line 2285
    invoke-virtual {v3}, Lax/bd/l;->v()Z

    .line 2286
    .line 2287
    #@8ef
    .line 2288
    move-result v2

    #@8f0
    .line 2289
    if-nez v2, :cond_40

    .line 2290
    #@8f2
    .line 2291
    xor-int/lit8 v2, v0, 0x1

    .line 2292
    #@8f4
    .line 2293
    invoke-virtual {v15, v2}, Lax/bd/k2;->r(Z)V

    .line 2294
    .line 2295
    #@8f7
    .line 2296
    :cond_40
    if-eqz v0, :cond_41

    .line 2297
    #@8f9
    .line 2298
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 2299
    .line 2300
    #@8fc
    .line 2301
    invoke-virtual {v13}, Lax/bd/z5;->u()V

    .line 2302
    .line 2303
    #@8ff
    .line 2304
    :cond_41
    iget-object v0, v8, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 2305
    #@901
    .line 2306
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 2307
    .line 2308
    #@904
    .line 2309
    iget-object v0, v0, Lax/bd/x7;->n0:Lax/bd/w7;

    .line 2310
    #@906
    .line 2311
    invoke-virtual {v0}, Lax/bd/w7;->a()V

    .line 2312
    .line 2313
    #@909
    .line 2314
    invoke-virtual {v8}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 2315
    .line 2316
    #@90c
    .line 2317
    move-result-object v0

    #@90d
    .line 2318
    new-instance v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2319
    #@90f
    .line 2320
    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2321
    .line 2322
    #@912
    .line 2323
    invoke-virtual {v0, v2}, Lax/bd/k7;->m(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 2324
    .line 2325
    #@915
    .line 2326
    invoke-virtual {v8}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 2327
    .line 2328
    #@918
    .line 2329
    move-result-object v0

    #@919
    .line 2330
    iget-object v2, v15, Lax/bd/k2;->H0:Lax/bd/g2;

    .line 2331
    #@91b
    .line 2332
    invoke-virtual {v2}, Lax/bd/g2;->a()Landroid/os/Bundle;

    .line 2333
    .line 2334
    #@91e
    .line 2335
    move-result-object v2

    #@91f
    .line 2336
    invoke-virtual {v0, v2}, Lax/bd/k7;->n(Landroid/os/Bundle;)V

    .line 2337
    .line 2338
    #@922
    .line 2339
    :cond_42
    :goto_29
    invoke-static {}, Lax/xc/fd;->a()V

    .line 2340
    .line 2341
    #@925
    .line 2342
    sget-object v0, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 2343
    #@927
    .line 2344
    const/4 v14, 0x0

    #@928
    .line 2345
    invoke-virtual {v3, v14, v0}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 2346
    .line 2347
    #@92b
    .line 2348
    move-result v0

    #@92c
    .line 2349
    if-eqz v0, :cond_45

    .line 2350
    #@92e
    .line 2351
    invoke-virtual {v5}, Lax/bd/f4;->i()V

    .line 2352
    .line 2353
    #@931
    .line 2354
    invoke-virtual {v5}, Lax/bd/j9;->F()J

    .line 2355
    .line 2356
    #@934
    .line 2357
    move-result-wide v2

    #@935
    .line 2358
    cmp-long v0, v2, v26

    .line 2359
    #@937
    .line 2360
    if-nez v0, :cond_45

    .line 2361
    #@939
    .line 2362
    sget-object v0, Lax/bd/a1;->y0:Lax/bd/z0;

    .line 2363
    #@93b
    .line 2364
    invoke-virtual {v0, v14}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2365
    .line 2366
    #@93e
    .line 2367
    move-result-object v0

    #@93f
    .line 2368
    check-cast v0, Ljava/lang/Integer;

    .line 2369
    #@941
    .line 2370
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 2371
    .line 2372
    #@944
    .line 2373
    move-result v0

    #@945
    .line 2374
    int-to-long v2, v0

    #@946
    .line 2375
    new-instance v0, Ljava/util/Random;

    .line 2376
    #@948
    .line 2377
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 2378
    .line 2379
    #@94b
    .line 2380
    const/16 v5, 0x1388

    .line 2381
    #@94d
    .line 2382
    invoke-virtual {v0, v5}, Ljava/util/Random;->nextInt(I)I

    .line 2383
    .line 2384
    #@950
    .line 2385
    move-result v0

    #@951
    .line 2386
    const-wide/16 v9, 0x3e8

    .line 2387
    #@953
    .line 2388
    mul-long v2, v2, v9

    .line 2389
    #@955
    .line 2390
    int-to-long v9, v0

    #@956
    .line 2391
    iget-object v0, v8, Lax/bd/d3;->t0:Lax/nc/c;

    .line 2392
    #@958
    .line 2393
    add-long/2addr v2, v9

    #@959
    .line 2394
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2395
    .line 2396
    #@95c
    .line 2397
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2398
    .line 2399
    #@95f
    .line 2400
    move-result-wide v7

    #@960
    .line 2401
    sub-long/2addr v2, v7

    #@961
    .line 2402
    const-wide/16 v7, 0x1f4

    .line 2403
    #@963
    .line 2404
    invoke-static {v7, v8, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 2405
    .line 2406
    #@966
    .line 2407
    move-result-wide v2

    #@967
    .line 2408
    cmp-long v0, v2, v7

    .line 2409
    #@969
    .line 2410
    if-lez v0, :cond_43

    .line 2411
    #@96b
    .line 2412
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 2413
    .line 2414
    #@96e
    .line 2415
    const-string v0, "Waiting to fetch trigger URIs until some time after boot. Delay in millis"

    .line 2416
    #@970
    .line 2417
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2418
    .line 2419
    #@973
    .line 2420
    move-result-object v5

    #@974
    .line 2421
    invoke-virtual {v4, v5, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2422
    .line 2423
    #@977
    .line 2424
    :cond_43
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 2425
    .line 2426
    #@97a
    .line 2427
    invoke-virtual {v13}, Lax/bd/x0;->i()V

    .line 2428
    .line 2429
    #@97d
    .line 2430
    iget-object v0, v13, Lax/bd/z5;->u0:Lax/bd/t4;

    .line 2431
    #@97f
    .line 2432
    if-nez v0, :cond_44

    .line 2433
    #@981
    .line 2434
    new-instance v0, Lax/bd/t4;

    .line 2435
    #@983
    .line 2436
    invoke-direct {v0, v13, v1}, Lax/bd/t4;-><init>(Lax/bd/z5;Lax/bd/h4;)V

    .line 2437
    .line 2438
    #@986
    .line 2439
    iput-object v0, v13, Lax/bd/z5;->u0:Lax/bd/t4;

    .line 2440
    #@988
    .line 2441
    :cond_44
    invoke-virtual {v0, v2, v3}, Lax/bd/y;->b(J)V

    .line 2442
    .line 2443
    #@98b
    .line 2444
    :cond_45
    iget-object v0, v15, Lax/bd/k2;->x0:Lax/bd/f2;

    .line 2445
    #@98d
    .line 2446
    const/4 v7, 0x1

    #@98e
    .line 2447
    invoke-virtual {v0, v7}, Lax/bd/f2;->b(Z)V

    .line 2448
    .line 2449
    #@991
    .line 2450
    goto :goto_2a

    #@992
    .line 2451
    :cond_46
    invoke-static/range {v25 .. v25}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 2452
    .line 2453
    #@995
    .line 2454
    goto :goto_2a

    #@996
    .line 2455
    :cond_47
    move-object/from16 v25, v6

    .line 2456
    #@998
    .line 2457
    invoke-static/range {v25 .. v25}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 2458
    .line 2459
    #@99b
    .line 2460
    goto :goto_2a

    #@99c
    .line 2461
    :cond_48
    move-object/from16 v25, v6

    .line 2462
    #@99e
    .line 2463
    invoke-static/range {v25 .. v25}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 2464
    .line 2465
    #@9a1
    .line 2466
    goto :goto_2a

    #@9a2
    .line 2467
    :cond_49
    move-object/from16 v25, v6

    .line 2468
    #@9a4
    .line 2469
    invoke-static/range {v25 .. v25}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 2470
    .line 2471
    #@9a7
    .line 2472
    :goto_2a
    return-void

    #@9a8
    .line 2473
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
