# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 18 registers

.class public final Lax/bd/e5;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:B

.field public final synthetic f:Lax/bd/d1;


# direct methods
.method public synthetic constructor <init>(Lax/bd/d1;Lax/bd/h4;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/bd/e5;->e:B

    #@2
    iput-object p1, p0, Lax/bd/e5;->f:Lax/bd/d1;

    #@4
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    #@7
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 17

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    iget-byte v0, v1, Lax/bd/e5;->e:B

    .line 4
    #@4
    .line 5
    iget-object v2, v1, Lax/bd/e5;->f:Lax/bd/d1;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Lax/bd/k7;

    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v2}, Lax/bd/k7;->z()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    if-nez v0, :cond_0

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    iget-object v0, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v0, Lax/bd/d3;

    .line 25
    #@19
    .line 26
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 27
    #@1b
    .line 28
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 32
    #@20
    .line 33
    const-string v3, "Inactivity, disconnecting from the service"

    .line 34
    #@22
    .line 35
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    #@25
    .line 38
    invoke-virtual {v2}, Lax/bd/k7;->q()V

    .line 39
    .line 40
    #@28
    .line 41
    :goto_0
    return-void

    #@29
    .line 42
    :pswitch_0
    check-cast v2, Lax/bd/z5;

    .line 43
    #@2b
    .line 44
    iget-object v0, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 45
    #@2d
    .line 46
    move-object v3, v0

    #@2e
    .line 47
    check-cast v3, Lax/bd/d3;

    .line 48
    #@30
    .line 49
    iget-object v4, v3, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 50
    #@32
    .line 51
    iget-object v5, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 52
    #@34
    .line 53
    iget-object v0, v3, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 54
    #@36
    .line 55
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 56
    .line 57
    #@39
    .line 58
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v7, v3, Lax/bd/d3;->x0:Lax/bd/e6;

    .line 62
    #@3e
    .line 63
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object v0, v7, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 67
    #@43
    .line 68
    move-object v6, v0

    #@44
    .line 69
    check-cast v6, Lax/bd/d3;

    .line 70
    #@46
    .line 71
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 72
    .line 73
    #@49
    .line 74
    invoke-virtual {v3}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v0

    #@4d
    .line 78
    invoke-virtual {v0}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v8

    #@51
    .line 82
    iget-object v0, v3, Lax/bd/d3;->Z:Lax/bd/l;

    .line 83
    #@53
    .line 84
    const-string v9, "google_analytics_adid_collection_enabled"

    .line 85
    #@55
    .line 86
    invoke-virtual {v0, v9}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v0

    #@59
    .line 90
    const/4 v13, 0x0

    #@5a
    .line 91
    if-eqz v0, :cond_2

    .line 92
    #@5c
    .line 93
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    #@5f
    .line 96
    move-result v0

    #@60
    .line 97
    if-eqz v0, :cond_1

    .line 98
    #@62
    .line 99
    goto :goto_1

    #@63
    .line 100
    :cond_1
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 101
    .line 102
    #@66
    .line 103
    iget-object v0, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 104
    #@68
    .line 105
    const-string v3, "ADID collection is disabled from Manifest. Skipping"

    .line 106
    #@6a
    .line 107
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 108
    .line 109
    #@6d
    .line 110
    goto/16 :goto_12

    .line 111
    #@6f
    .line 112
    :cond_2
    :goto_1
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 113
    .line 114
    #@72
    .line 115
    iget-object v0, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    move-object v9, v0

    #@75
    .line 118
    check-cast v9, Lax/bd/d3;

    .line 119
    #@77
    .line 120
    invoke-virtual {v4}, Lax/bd/f4;->i()V

    .line 121
    .line 122
    #@7a
    .line 123
    invoke-virtual {v4}, Lax/bd/k2;->p()Lax/bd/l4;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v0

    #@7e
    .line 127
    sget-object v10, Lax/bd/k4;->X:Lax/bd/k4;

    .line 128
    #@80
    .line 129
    invoke-virtual {v0, v10}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 130
    .line 131
    #@83
    .line 132
    move-result v0

    #@84
    .line 133
    const-string v10, ""

    .line 134
    #@86
    .line 135
    if-eqz v0, :cond_6

    .line 136
    #@88
    .line 137
    iget-object v0, v9, Lax/bd/d3;->t0:Lax/nc/c;

    .line 138
    #@8a
    .line 139
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    #@8d
    .line 142
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 143
    .line 144
    #@90
    .line 145
    move-result-wide v11

    #@91
    .line 146
    iget-object v0, v4, Lax/bd/k2;->q0:Ljava/lang/String;

    .line 147
    #@93
    .line 148
    if-eqz v0, :cond_4

    .line 149
    #@95
    .line 150
    iget-wide v14, v4, Lax/bd/k2;->s0:J

    .line 151
    #@97
    .line 152
    cmp-long v16, v11, v14

    .line 153
    #@99
    .line 154
    if-ltz v16, :cond_3

    .line 155
    #@9b
    .line 156
    goto :goto_2

    #@9c
    .line 157
    :cond_3
    new-instance v9, Landroid/util/Pair;

    .line 158
    #@9e
    .line 159
    iget-boolean v10, v4, Lax/bd/k2;->r0:Z

    .line 160
    #@a0
    .line 161
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 162
    .line 163
    #@a3
    .line 164
    move-result-object v10

    #@a4
    .line 165
    invoke-direct {v9, v0, v10}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 166
    .line 167
    #@a7
    .line 168
    goto :goto_6

    #@a8
    .line 169
    :cond_4
    :goto_2
    iget-object v0, v9, Lax/bd/d3;->Z:Lax/bd/l;

    .line 170
    #@aa
    .line 171
    sget-object v14, Lax/bd/a1;->b:Lax/bd/z0;

    .line 172
    #@ac
    .line 173
    invoke-virtual {v0, v8, v14}, Lax/bd/l;->p(Ljava/lang/String;Lax/bd/z0;)J

    .line 174
    .line 175
    #@af
    .line 176
    move-result-wide v14

    #@b0
    .line 177
    add-long/2addr v14, v11

    #@b1
    .line 178
    iput-wide v14, v4, Lax/bd/k2;->s0:J

    .line 179
    #@b3
    .line 180
    :try_start_0
    iget-object v0, v9, Lax/bd/d3;->q:Landroid/content/Context;

    .line 181
    #@b5
    .line 182
    invoke-static {v0}, Lax/ac/a;->a(Landroid/content/Context;)Lax/ac/a$a;

    .line 183
    .line 184
    #@b8
    .line 185
    move-result-object v0

    #@b9
    .line 186
    iput-object v10, v4, Lax/bd/k2;->q0:Ljava/lang/String;

    .line 187
    #@bb
    .line 188
    iget-object v11, v0, Lax/ac/a$a;->a:Ljava/lang/String;

    .line 189
    #@bd
    .line 190
    if-eqz v11, :cond_5

    .line 191
    #@bf
    .line 192
    iput-object v11, v4, Lax/bd/k2;->q0:Ljava/lang/String;

    .line 193
    #@c1
    .line 194
    goto :goto_3

    #@c2
    .line 195
    :catch_0
    move-exception v0

    #@c3
    .line 196
    goto :goto_4

    #@c4
    .line 197
    :cond_5
    :goto_3
    iget-boolean v0, v0, Lax/ac/a$a;->b:Z

    .line 198
    #@c6
    .line 199
    iput-boolean v0, v4, Lax/bd/k2;->r0:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 200
    #@c8
    .line 201
    goto :goto_5

    #@c9
    .line 202
    :goto_4
    iget-object v9, v9, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 203
    #@cb
    .line 204
    invoke-static {v9}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 205
    .line 206
    #@ce
    .line 207
    iget-object v9, v9, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 208
    #@d0
    .line 209
    const-string v11, "Unable to get advertising id"

    .line 210
    #@d2
    .line 211
    invoke-virtual {v9, v0, v11}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    #@d5
    .line 214
    iput-object v10, v4, Lax/bd/k2;->q0:Ljava/lang/String;

    .line 215
    #@d7
    .line 216
    :goto_5
    new-instance v9, Landroid/util/Pair;

    .line 217
    #@d9
    .line 218
    iget-object v0, v4, Lax/bd/k2;->q0:Ljava/lang/String;

    .line 219
    #@db
    .line 220
    iget-boolean v10, v4, Lax/bd/k2;->r0:Z

    .line 221
    #@dd
    .line 222
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 223
    .line 224
    #@e0
    .line 225
    move-result-object v10

    #@e1
    .line 226
    invoke-direct {v9, v0, v10}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 227
    .line 228
    #@e4
    .line 229
    goto :goto_6

    #@e5
    .line 230
    :cond_6
    new-instance v9, Landroid/util/Pair;

    .line 231
    #@e7
    .line 232
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 233
    #@e9
    .line 234
    invoke-direct {v9, v10, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    .line 236
    #@ec
    .line 237
    :goto_6
    iget-object v0, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 238
    #@ee
    .line 239
    check-cast v0, Ljava/lang/Boolean;

    .line 240
    #@f0
    .line 241
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 242
    .line 243
    #@f3
    .line 244
    move-result v0

    #@f4
    .line 245
    if-nez v0, :cond_17

    .line 246
    #@f6
    .line 247
    iget-object v0, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 248
    #@f8
    .line 249
    check-cast v0, Ljava/lang/CharSequence;

    .line 250
    #@fa
    .line 251
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 252
    .line 253
    #@fd
    .line 254
    move-result v0

    #@fe
    .line 255
    if-eqz v0, :cond_7

    .line 256
    #@100
    .line 257
    goto/16 :goto_11

    .line 258
    #@102
    .line 259
    :cond_7
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 260
    .line 261
    #@105
    .line 262
    invoke-virtual {v7}, Lax/bd/g4;->k()V

    .line 263
    .line 264
    #@108
    .line 265
    iget-object v0, v6, Lax/bd/d3;->q:Landroid/content/Context;

    .line 266
    #@10a
    .line 267
    const-string v10, "connectivity"

    .line 268
    #@10c
    .line 269
    invoke-virtual {v0, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 270
    .line 271
    #@10f
    .line 272
    move-result-object v0

    #@110
    .line 273
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 274
    #@112
    .line 275
    if-eqz v0, :cond_8

    .line 276
    #@114
    .line 277
    :try_start_1
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 278
    .line 279
    #@117
    .line 280
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    #@118
    .line 281
    goto :goto_7

    #@119
    .line 282
    :catch_1
    nop

    #@11a
    .line 283
    :cond_8
    const/4 v0, 0x0

    #@11b
    .line 284
    :goto_7
    if-eqz v0, :cond_16

    .line 285
    #@11d
    .line 286
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 287
    .line 288
    #@120
    .line 289
    move-result v0

    #@121
    .line 290
    if-eqz v0, :cond_16

    .line 291
    #@123
    .line 292
    new-instance v11, Ljava/lang/StringBuilder;

    .line 293
    #@125
    .line 294
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 295
    .line 296
    #@128
    .line 297
    invoke-virtual {v3}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 298
    .line 299
    #@12b
    .line 300
    move-result-object v0

    #@12c
    .line 301
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 302
    .line 303
    #@12f
    .line 304
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 305
    .line 306
    #@132
    .line 307
    invoke-virtual {v0}, Lax/bd/k7;->p()Z

    .line 308
    .line 309
    #@135
    .line 310
    move-result v12

    #@136
    .line 311
    if-nez v12, :cond_9

    .line 312
    #@138
    .line 313
    goto :goto_8

    #@139
    .line 314
    :cond_9
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 315
    #@13b
    .line 316
    check-cast v0, Lax/bd/d3;

    .line 317
    #@13d
    .line 318
    iget-object v0, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 319
    #@13f
    .line 320
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 321
    .line 322
    #@142
    .line 323
    invoke-virtual {v0}, Lax/bd/j9;->Q()I

    .line 324
    .line 325
    #@145
    .line 326
    move-result v0

    #@146
    .line 327
    const v12, 0x392d8

    .line 328
    .line 329
    #@149
    .line 330
    if-lt v0, v12, :cond_12

    .line 331
    #@14b
    .line 332
    :goto_8
    iget-object v0, v3, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 333
    #@14d
    .line 334
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 335
    .line 336
    #@150
    .line 337
    iget-object v12, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 338
    #@152
    .line 339
    check-cast v12, Lax/bd/d3;

    .line 340
    #@154
    .line 341
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 342
    .line 343
    #@157
    .line 344
    invoke-virtual {v12}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 345
    .line 346
    #@15a
    .line 347
    move-result-object v0

    #@15b
    .line 348
    iget-object v12, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 349
    #@15d
    .line 350
    check-cast v12, Lax/bd/d3;

    .line 351
    #@15f
    .line 352
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 353
    .line 354
    #@162
    .line 355
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 356
    .line 357
    #@165
    .line 358
    iget-object v14, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 359
    #@167
    .line 360
    if-nez v14, :cond_a

    .line 361
    #@169
    .line 362
    invoke-virtual {v0}, Lax/bd/k7;->o()V

    .line 363
    .line 364
    #@16c
    .line 365
    iget-object v0, v12, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 366
    #@16e
    .line 367
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 368
    .line 369
    #@171
    .line 370
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 371
    #@173
    .line 372
    const-string v12, "Failed to get consents; not connected to service yet."

    .line 373
    #@175
    .line 374
    invoke-virtual {v0, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 375
    .line 376
    #@178
    .line 377
    :goto_9
    const/4 v14, 0x0

    #@179
    .line 378
    goto :goto_a

    #@17a
    .line 379
    :cond_a
    invoke-virtual {v0, v13}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 380
    .line 381
    #@17d
    .line 382
    move-result-object v15

    #@17e
    .line 383
    :try_start_2
    invoke-interface {v14, v15}, Lax/bd/e1;->S0(Lax/bd/l9;)Lax/bd/o;

    .line 384
    .line 385
    #@181
    .line 386
    move-result-object v14

    #@182
    .line 387
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 388
    .line 389
    #@185
    .line 390
    goto :goto_a

    #@186
    .line 391
    :catch_2
    move-exception v0

    #@187
    .line 392
    iget-object v12, v12, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 393
    #@189
    .line 394
    invoke-static {v12}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 395
    .line 396
    #@18c
    .line 397
    iget-object v12, v12, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 398
    #@18e
    .line 399
    const-string v14, "Failed to get consents; remote exception"

    .line 400
    #@190
    .line 401
    invoke-virtual {v12, v0, v14}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 402
    .line 403
    #@193
    .line 404
    goto :goto_9

    #@194
    .line 405
    :goto_a
    if-eqz v14, :cond_b

    .line 406
    #@196
    .line 407
    iget-object v0, v14, Lax/bd/o;->q:Landroid/os/Bundle;

    .line 408
    #@198
    .line 409
    goto :goto_b

    #@199
    .line 410
    :cond_b
    const/4 v0, 0x0

    #@19a
    .line 411
    :goto_b
    const/4 v12, 0x1

    #@19b
    .line 412
    if-nez v0, :cond_e

    .line 413
    #@19d
    .line 414
    iget v0, v3, Lax/bd/d3;->K0:I

    .line 415
    #@19f
    .line 416
    add-int/lit8 v4, v0, 0x1

    .line 417
    #@1a1
    .line 418
    iput v4, v3, Lax/bd/d3;->K0:I

    .line 419
    #@1a3
    .line 420
    const/16 v4, 0xa

    .line 421
    #@1a5
    .line 422
    if-ge v0, v4, :cond_c

    .line 423
    #@1a7
    .line 424
    const/4 v13, 0x1

    #@1a8
    .line 425
    :cond_c
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 426
    .line 427
    #@1ab
    .line 428
    if-ge v0, v4, :cond_d

    .line 429
    #@1ad
    .line 430
    const-string v0, "Retrying."

    .line 431
    #@1af
    .line 432
    goto :goto_c

    #@1b0
    .line 433
    :cond_d
    const-string v0, "Skipping."

    .line 434
    #@1b2
    .line 435
    :goto_c
    iget-object v4, v5, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 436
    #@1b4
    .line 437
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 438
    .line 439
    #@1b7
    .line 440
    move-result v5

    #@1b8
    .line 441
    new-instance v6, Ljava/lang/StringBuilder;

    .line 442
    #@1ba
    .line 443
    add-int/lit8 v5, v5, 0x3c

    .line 444
    #@1bc
    .line 445
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 446
    .line 447
    #@1bf
    .line 448
    const-string v5, "Failed to retrieve DMA consent from the service, "

    .line 449
    #@1c1
    .line 450
    const-string v7, " retryCount"

    .line 451
    #@1c3
    .line 452
    invoke-static {v6, v5, v0, v7}, Lax/ag/a0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 453
    .line 454
    #@1c6
    .line 455
    move-result-object v0

    #@1c7
    .line 456
    iget v3, v3, Lax/bd/d3;->K0:I

    .line 457
    #@1c9
    .line 458
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 459
    .line 460
    #@1cc
    .line 461
    move-result-object v3

    #@1cd
    .line 462
    invoke-virtual {v4, v3, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 463
    .line 464
    #@1d0
    .line 465
    goto/16 :goto_12

    .line 466
    #@1d2
    .line 467
    :cond_e
    const/16 v14, 0x64

    .line 468
    #@1d4
    .line 469
    invoke-static {v14, v0}, Lax/bd/l4;->b(ILandroid/os/Bundle;)Lax/bd/l4;

    .line 470
    .line 471
    #@1d7
    .line 472
    move-result-object v15

    #@1d8
    .line 473
    const-string v10, "&gcs="

    .line 474
    #@1da
    .line 475
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    #@1dd
    .line 478
    invoke-virtual {v15}, Lax/bd/l4;->f()Ljava/lang/String;

    .line 479
    .line 480
    #@1e0
    .line 481
    move-result-object v10

    #@1e1
    .line 482
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    #@1e4
    .line 485
    invoke-static {v14, v0}, Lax/bd/z;->c(ILandroid/os/Bundle;)Lax/bd/z;

    .line 486
    .line 487
    #@1e7
    .line 488
    move-result-object v10

    #@1e8
    .line 489
    iget-object v14, v10, Lax/bd/z;->d:Ljava/lang/String;

    .line 490
    #@1ea
    .line 491
    const-string v15, "&dma="

    .line 492
    #@1ec
    .line 493
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    #@1ef
    .line 496
    iget-object v10, v10, Lax/bd/z;->c:Ljava/lang/Boolean;

    .line 497
    #@1f1
    .line 498
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 499
    #@1f3
    .line 500
    invoke-static {v10, v15}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 501
    .line 502
    #@1f6
    .line 503
    move-result v10

    #@1f7
    .line 504
    xor-int/2addr v10, v12

    #@1f8
    .line 505
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    #@1fb
    .line 508
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 509
    .line 510
    #@1fe
    .line 511
    move-result v10

    #@1ff
    .line 512
    if-nez v10, :cond_f

    .line 513
    #@201
    .line 514
    const-string v10, "&dma_cps="

    .line 515
    #@203
    .line 516
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    #@206
    .line 519
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    #@209
    .line 522
    :cond_f
    const-string v10, "ad_personalization"

    .line 523
    #@20b
    .line 524
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 525
    .line 526
    #@20e
    .line 527
    move-result-object v0

    #@20f
    .line 528
    invoke-static {v0}, Lax/bd/l4;->d(Ljava/lang/String;)Lax/bd/i4;

    .line 529
    .line 530
    #@212
    .line 531
    move-result-object v0

    #@213
    .line 532
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 533
    .line 534
    #@216
    .line 535
    move-result v0

    #@217
    .line 536
    const/4 v10, 0x2

    #@218
    .line 537
    if-eq v0, v10, :cond_11

    .line 538
    #@21a
    .line 539
    const/4 v10, 0x3

    #@21b
    .line 540
    if-eq v0, v10, :cond_10

    .line 541
    #@21d
    .line 542
    const/4 v15, 0x0

    #@21e
    .line 543
    goto :goto_d

    #@21f
    .line 544
    :cond_10
    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 545
    #@221
    .line 546
    :cond_11
    :goto_d
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 547
    #@223
    .line 548
    invoke-static {v15, v0}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 549
    .line 550
    #@226
    .line 551
    move-result v0

    #@227
    .line 552
    xor-int/2addr v0, v12

    #@228
    .line 553
    const-string v10, "&npa="

    .line 554
    #@22a
    .line 555
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    #@22d
    .line 558
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    #@230
    .line 561
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 562
    .line 563
    #@233
    .line 564
    iget-object v0, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 565
    #@235
    .line 566
    const-string v5, "Consent query parameters to Bow"

    .line 567
    #@237
    .line 568
    invoke-virtual {v0, v11, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 569
    .line 570
    #@23a
    .line 571
    :cond_12
    iget-object v0, v3, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 572
    #@23c
    .line 573
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 574
    .line 575
    #@23f
    .line 576
    invoke-virtual {v3}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 577
    .line 578
    #@242
    .line 579
    move-result-object v5

    #@243
    .line 580
    iget-object v5, v5, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 581
    #@245
    .line 582
    check-cast v5, Lax/bd/d3;

    .line 583
    #@247
    .line 584
    iget-object v5, v5, Lax/bd/d3;->Z:Lax/bd/l;

    .line 585
    #@249
    .line 586
    invoke-virtual {v5}, Lax/bd/l;->n()V

    .line 587
    .line 588
    #@24c
    .line 589
    iget-object v5, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 590
    #@24e
    .line 591
    check-cast v5, Ljava/lang/String;

    .line 592
    #@250
    .line 593
    iget-object v4, v4, Lax/bd/k2;->D0:Lax/bd/h2;

    .line 594
    #@252
    .line 595
    invoke-virtual {v4}, Lax/bd/h2;->a()J

    .line 596
    .line 597
    #@255
    .line 598
    move-result-wide v9

    #@256
    .line 599
    const-wide/16 v14, -0x1

    .line 600
    #@258
    .line 601
    add-long/2addr v9, v14

    #@259
    .line 602
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 603
    .line 604
    #@25c
    .line 605
    move-result-object v4

    #@25d
    .line 606
    iget-object v11, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 607
    #@25f
    .line 608
    check-cast v11, Lax/bd/d3;

    .line 609
    #@261
    .line 610
    const-string v12, "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version="

    .line 611
    #@263
    .line 612
    const-string v14, "v130000."

    .line 613
    #@265
    .line 614
    :try_start_3
    invoke-static {v5}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 615
    .line 616
    #@268
    .line 617
    invoke-static {v8}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 618
    .line 619
    #@26b
    .line 620
    invoke-virtual {v0}, Lax/bd/j9;->Q()I

    .line 621
    .line 622
    #@26e
    .line 623
    move-result v0

    #@26f
    .line 624
    new-instance v15, Ljava/lang/StringBuilder;

    .line 625
    #@271
    .line 626
    invoke-direct {v15, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    #@274
    .line 629
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 630
    .line 631
    #@277
    .line 632
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 633
    .line 634
    #@27a
    .line 635
    move-result-object v0

    #@27b
    .line 636
    new-instance v14, Ljava/lang/StringBuilder;

    .line 637
    #@27d
    .line 638
    invoke-direct {v14, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 639
    .line 640
    #@280
    .line 641
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    #@283
    .line 644
    const-string v0, "&rdid="

    .line 645
    #@285
    .line 646
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    #@288
    .line 649
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 650
    .line 651
    #@28b
    .line 652
    const-string v0, "&bundleid="

    .line 653
    #@28d
    .line 654
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    #@290
    .line 657
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 658
    .line 659
    #@293
    .line 660
    const-string v0, "&retry="

    .line 661
    #@295
    .line 662
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 663
    .line 664
    #@298
    .line 665
    invoke-virtual {v14, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    #@29b
    .line 668
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 669
    .line 670
    #@29e
    .line 671
    move-result-object v0

    #@29f
    .line 672
    iget-object v5, v11, Lax/bd/d3;->Z:Lax/bd/l;

    .line 673
    #@2a1
    .line 674
    const-string v9, "debug.deferred.deeplink"

    .line 675
    #@2a3
    .line 676
    invoke-virtual {v5, v9}, Lax/bd/l;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 677
    .line 678
    #@2a6
    .line 679
    move-result-object v5

    #@2a7
    .line 680
    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 681
    .line 682
    #@2aa
    .line 683
    move-result v5

    #@2ab
    .line 684
    if-eqz v5, :cond_13

    .line 685
    #@2ad
    .line 686
    const-string v5, "&ddl_test=1"

    .line 687
    #@2af
    .line 688
    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 689
    .line 690
    #@2b2
    .line 691
    move-result-object v0

    #@2b3
    .line 692
    goto :goto_e

    #@2b4
    .line 693
    :catch_3
    move-exception v0

    #@2b5
    .line 694
    goto :goto_f

    #@2b6
    .line 695
    :catch_4
    move-exception v0

    #@2b7
    .line 696
    goto :goto_f

    #@2b8
    .line 697
    :cond_13
    :goto_e
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 698
    .line 699
    #@2bb
    .line 700
    move-result v5

    #@2bc
    .line 701
    if-nez v5, :cond_15

    .line 702
    #@2be
    .line 703
    invoke-virtual {v4, v13}, Ljava/lang/String;->charAt(I)C

    .line 704
    .line 705
    #@2c1
    .line 706
    move-result v5

    #@2c2
    .line 707
    const/16 v9, 0x26

    .line 708
    #@2c4
    .line 709
    if-eq v5, v9, :cond_14

    .line 710
    #@2c6
    .line 711
    const-string v5, "&"

    .line 712
    #@2c8
    .line 713
    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 714
    .line 715
    #@2cb
    .line 716
    move-result-object v0

    #@2cc
    .line 717
    :cond_14
    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 718
    .line 719
    #@2cf
    .line 720
    move-result-object v0

    #@2d0
    .line 721
    :cond_15
    new-instance v4, Ljava/net/URL;

    .line 722
    #@2d2
    .line 723
    invoke-direct {v4, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_3

    .line 724
    .line 725
    #@2d5
    .line 726
    move-object v9, v4

    #@2d6
    .line 727
    goto :goto_10

    #@2d7
    .line 728
    :goto_f
    iget-object v4, v11, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 729
    #@2d9
    .line 730
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 731
    .line 732
    #@2dc
    .line 733
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 734
    #@2de
    .line 735
    const-string v5, "Failed to create BOW URL for Deferred Deep Link. exception"

    .line 736
    #@2e0
    .line 737
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 738
    .line 739
    #@2e3
    .line 740
    move-result-object v0

    #@2e4
    .line 741
    invoke-virtual {v4, v0, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 742
    .line 743
    #@2e7
    .line 744
    const/4 v9, 0x0

    #@2e8
    .line 745
    :goto_10
    if-eqz v9, :cond_18

    .line 746
    #@2ea
    .line 747
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 748
    .line 749
    #@2ed
    .line 750
    new-instance v12, Lax/bd/c3;

    .line 751
    #@2ef
    .line 752
    invoke-direct {v12, v3}, Lax/bd/c3;-><init>(Lax/bd/d3;)V

    .line 753
    .line 754
    #@2f2
    .line 755
    invoke-virtual {v7}, Lax/bd/g4;->k()V

    .line 756
    .line 757
    #@2f5
    .line 758
    iget-object v0, v6, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 759
    #@2f7
    .line 760
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 761
    .line 762
    #@2fa
    .line 763
    new-instance v6, Lax/bd/d6;

    .line 764
    #@2fc
    .line 765
    const/4 v10, 0x0

    #@2fd
    .line 766
    const/4 v11, 0x0

    #@2fe
    .line 767
    invoke-direct/range {v6 .. v12}, Lax/bd/d6;-><init>(Lax/bd/e6;Ljava/lang/String;Ljava/net/URL;[BLjava/util/HashMap;Lax/bd/b6;)V

    .line 768
    .line 769
    #@301
    .line 770
    invoke-virtual {v0, v6}, Lax/bd/z2;->u(Ljava/lang/Runnable;)V

    .line 771
    .line 772
    #@304
    .line 773
    goto :goto_12

    #@305
    .line 774
    :cond_16
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 775
    .line 776
    #@308
    .line 777
    iget-object v0, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 778
    #@30a
    .line 779
    const-string v3, "Network is not available for Deferred Deep Link request. Skipping"

    .line 780
    #@30c
    .line 781
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 782
    .line 783
    #@30f
    .line 784
    goto :goto_12

    #@310
    .line 785
    :cond_17
    :goto_11
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 786
    .line 787
    #@313
    .line 788
    iget-object v0, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 789
    #@315
    .line 790
    const-string v3, "ADID unavailable to retrieve Deferred Deep Link. Skipping"

    .line 791
    #@317
    .line 792
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 793
    .line 794
    #@31a
    .line 795
    :cond_18
    :goto_12
    if-eqz v13, :cond_19

    .line 796
    #@31c
    .line 797
    iget-object v0, v2, Lax/bd/z5;->C0:Lax/bd/e5;

    .line 798
    #@31e
    .line 799
    const-wide/16 v2, 0x7d0

    .line 800
    #@320
    .line 801
    invoke-virtual {v0, v2, v3}, Lax/bd/y;->b(J)V

    .line 802
    .line 803
    #@323
    .line 804
    :cond_19
    return-void

    #@324
    .line 805
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
