# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 19 registers

.class public final Lax/bd/o5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:Ljava/lang/String;

.field public final synthetic n0:Lax/bd/p5;

.field public final synthetic q:Z


# direct methods
.method public constructor <init>(Lax/bd/p5;ZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-boolean p2, p0, Lax/bd/o5;->q:Z

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/o5;->X:Landroid/net/Uri;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/o5;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/o5;->Z:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/o5;->n0:Lax/bd/p5;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    const-string v0, "gclid="

    .line 4
    #@4
    .line 5
    iget-object v2, v1, Lax/bd/o5;->n0:Lax/bd/p5;

    .line 6
    #@6
    .line 7
    iget-object v3, v2, Lax/bd/p5;->q:Lax/bd/z5;

    .line 8
    #@8
    .line 9
    iget-object v2, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v2, Lax/bd/d3;

    .line 12
    #@c
    .line 13
    invoke-virtual {v3}, Lax/bd/x0;->i()V

    .line 14
    .line 15
    #@f
    .line 16
    iget-object v4, v3, Lax/bd/z5;->A0:Lax/bd/o9;

    .line 17
    #@11
    .line 18
    iget-object v6, v1, Lax/bd/o5;->Z:Ljava/lang/String;

    .line 19
    #@13
    .line 20
    iget-object v5, v1, Lax/bd/o5;->X:Landroid/net/Uri;

    .line 21
    #@15
    .line 22
    :try_start_0
    iget-object v7, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 23
    #@17
    .line 24
    iget-object v8, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 25
    #@19
    .line 26
    invoke-static {v7}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    const-string v9, "https://google.com/search?"

    .line 30
    #@1e
    .line 31
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v10
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    #@22
    .line 35
    const-string v11, "_cis"

    .line 36
    #@24
    .line 37
    const-string v12, "Activity created with data \'referrer\' without required params"

    .line 38
    #@26
    .line 39
    const-string v13, "utm_medium"

    .line 40
    #@28
    .line 41
    const-string v14, "utm_source"

    .line 42
    #@2a
    .line 43
    const-string v15, "utm_campaign"

    .line 44
    #@2c
    .line 45
    move/from16 v16, v10

    .line 46
    #@2e
    .line 47
    const-string v10, "gclid"

    .line 48
    #@30
    .line 49
    if-eqz v16, :cond_0

    .line 50
    #@32
    .line 51
    move-object/from16 v16, v8

    .line 52
    #@34
    .line 53
    :goto_0
    const/4 v7, 0x0

    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :cond_0
    :try_start_1
    invoke-virtual {v6, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v16

    #@3a
    .line 59
    if-nez v16, :cond_1

    .line 60
    #@3c
    .line 61
    move-object/from16 v16, v8

    .line 62
    #@3e
    .line 63
    const-string v8, "gbraid"

    .line 64
    #@40
    .line 65
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    #@43
    .line 68
    move-result v8

    #@44
    .line 69
    if-nez v8, :cond_2

    .line 70
    #@46
    .line 71
    invoke-virtual {v6, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 72
    .line 73
    #@49
    .line 74
    move-result v8

    #@4a
    .line 75
    if-nez v8, :cond_2

    .line 76
    #@4c
    .line 77
    invoke-virtual {v6, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    #@4f
    .line 80
    move-result v8

    #@50
    .line 81
    if-nez v8, :cond_2

    .line 82
    #@52
    .line 83
    invoke-virtual {v6, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    #@55
    .line 86
    move-result v8

    #@56
    .line 87
    if-nez v8, :cond_2

    .line 88
    #@58
    .line 89
    const-string v8, "utm_id"

    .line 90
    #@5a
    .line 91
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    #@5d
    .line 94
    move-result v8

    #@5e
    .line 95
    if-nez v8, :cond_2

    .line 96
    #@60
    .line 97
    const-string v8, "dclid"

    .line 98
    #@62
    .line 99
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    #@65
    .line 102
    move-result v8

    #@66
    .line 103
    if-nez v8, :cond_2

    .line 104
    #@68
    .line 105
    const-string v8, "srsltid"

    .line 106
    #@6a
    .line 107
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    #@6d
    .line 110
    move-result v8

    #@6e
    .line 111
    if-nez v8, :cond_2

    .line 112
    #@70
    .line 113
    const-string v8, "sfmc_id"

    .line 114
    #@72
    .line 115
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    #@75
    .line 118
    move-result v8

    #@76
    .line 119
    if-nez v8, :cond_2

    .line 120
    #@78
    .line 121
    iget-object v7, v7, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 122
    #@7a
    .line 123
    check-cast v7, Lax/bd/d3;

    .line 124
    #@7c
    .line 125
    iget-object v7, v7, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 126
    #@7e
    .line 127
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 128
    .line 129
    #@81
    .line 130
    iget-object v7, v7, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 131
    #@83
    .line 132
    invoke-virtual {v7, v12}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 133
    .line 134
    #@86
    .line 135
    goto :goto_0

    #@87
    .line 136
    :catch_0
    move-exception v0

    #@88
    .line 137
    goto/16 :goto_6

    .line 138
    #@8a
    .line 139
    :cond_1
    move-object/from16 v16, v8

    .line 140
    #@8c
    .line 141
    :cond_2
    invoke-virtual {v9, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    #@8f
    .line 144
    move-result-object v8

    #@90
    .line 145
    invoke-static {v8}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 146
    .line 147
    #@93
    .line 148
    move-result-object v8

    #@94
    .line 149
    invoke-virtual {v7, v8}, Lax/bd/j9;->j0(Landroid/net/Uri;)Landroid/os/Bundle;

    .line 150
    .line 151
    #@97
    .line 152
    move-result-object v7

    #@98
    .line 153
    if-eqz v7, :cond_3

    .line 154
    #@9a
    .line 155
    const-string v8, "referrer"

    .line 156
    #@9c
    .line 157
    invoke-virtual {v7, v11, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 158
    .line 159
    #@9f
    .line 160
    :cond_3
    :goto_1
    iget-boolean v8, v1, Lax/bd/o5;->q:Z

    .line 161
    #@a1
    .line 162
    const-string v9, "_cmp"

    .line 163
    #@a3
    .line 164
    move/from16 v17, v8

    .line 165
    #@a5
    .line 166
    iget-object v8, v1, Lax/bd/o5;->Y:Ljava/lang/String;

    .line 167
    #@a7
    .line 168
    if-eqz v17, :cond_5

    .line 169
    #@a9
    .line 170
    :try_start_2
    iget-object v1, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 171
    #@ab
    .line 172
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 173
    .line 174
    #@ae
    .line 175
    invoke-virtual {v1, v5}, Lax/bd/j9;->j0(Landroid/net/Uri;)Landroid/os/Bundle;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object v1

    #@b2
    .line 179
    if-eqz v1, :cond_5

    .line 180
    #@b4
    .line 181
    const-string v5, "intent"

    .line 182
    #@b6
    .line 183
    invoke-virtual {v1, v11, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    #@b9
    .line 186
    invoke-virtual {v1, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 187
    .line 188
    #@bc
    .line 189
    move-result v5

    #@bd
    .line 190
    if-nez v5, :cond_4

    .line 191
    #@bf
    .line 192
    if-eqz v7, :cond_4

    .line 193
    #@c1
    .line 194
    invoke-virtual {v7, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 195
    .line 196
    #@c4
    .line 197
    move-result v5

    #@c5
    .line 198
    if-eqz v5, :cond_4

    .line 199
    #@c7
    .line 200
    const-string v5, "_cer"

    .line 201
    #@c9
    .line 202
    invoke-virtual {v7, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    #@cc
    .line 205
    move-result-object v11

    #@cd
    .line 206
    move-object/from16 v17, v12

    .line 207
    #@cf
    .line 208
    new-instance v12, Ljava/lang/StringBuilder;

    .line 209
    #@d1
    .line 210
    invoke-direct {v12, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    #@d4
    .line 213
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    #@d7
    .line 216
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    #@da
    .line 219
    move-result-object v0

    #@db
    .line 220
    invoke-virtual {v1, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    #@de
    .line 223
    goto :goto_2

    #@df
    .line 224
    :cond_4
    move-object/from16 v17, v12

    .line 225
    #@e1
    .line 226
    :goto_2
    invoke-virtual {v3, v8, v9, v1}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 227
    .line 228
    #@e4
    .line 229
    invoke-virtual {v4, v1, v8}, Lax/bd/o9;->a(Landroid/os/Bundle;Ljava/lang/String;)V

    .line 230
    .line 231
    #@e7
    .line 232
    goto :goto_3

    #@e8
    .line 233
    :cond_5
    move-object/from16 v17, v12

    .line 234
    #@ea
    .line 235
    :goto_3
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 236
    .line 237
    #@ed
    .line 238
    move-result v0

    #@ee
    .line 239
    if-eqz v0, :cond_6

    .line 240
    #@f0
    .line 241
    goto/16 :goto_5

    .line 242
    #@f2
    .line 243
    :cond_6
    invoke-static/range {v16 .. v16}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 244
    .line 245
    #@f5
    .line 246
    move-object/from16 v0, v16

    .line 247
    #@f7
    .line 248
    iget-object v1, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 249
    #@f9
    .line 250
    const-string v5, "Activity created with referrer"

    .line 251
    #@fb
    .line 252
    invoke-virtual {v1, v6, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    .line 254
    #@fe
    .line 255
    iget-object v5, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 256
    #@100
    .line 257
    sget-object v11, Lax/bd/a1;->H0:Lax/bd/z0;

    .line 258
    #@102
    .line 259
    const/4 v12, 0x0

    #@103
    .line 260
    invoke-virtual {v5, v12, v11}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 261
    .line 262
    #@106
    .line 263
    move-result v5

    #@107
    .line 264
    if-eqz v5, :cond_8

    .line 265
    #@109
    .line 266
    if-eqz v7, :cond_7

    .line 267
    #@10b
    .line 268
    invoke-virtual {v3, v8, v9, v7}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 269
    .line 270
    #@10e
    .line 271
    invoke-virtual {v4, v7, v8}, Lax/bd/o9;->a(Landroid/os/Bundle;Ljava/lang/String;)V

    .line 272
    .line 273
    #@111
    .line 274
    goto :goto_4

    #@112
    .line 275
    :cond_7
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 276
    .line 277
    #@115
    .line 278
    const-string v0, "Referrer does not contain valid parameters"

    .line 279
    #@117
    .line 280
    invoke-virtual {v1, v6, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    .line 282
    #@11a
    .line 283
    :goto_4
    iget-object v0, v2, Lax/bd/d3;->t0:Lax/nc/c;

    .line 284
    #@11c
    .line 285
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    #@11f
    .line 288
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 289
    .line 290
    #@122
    .line 291
    move-result-wide v8

    #@123
    .line 292
    const-string v4, "auto"

    .line 293
    #@125
    .line 294
    const-string v5, "_ldl"

    .line 295
    #@127
    .line 296
    const/4 v7, 0x1

    #@128
    .line 297
    move-object v6, v12

    #@129
    .line 298
    invoke-virtual/range {v3 .. v9}, Lax/bd/z5;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 299
    .line 300
    #@12c
    .line 301
    return-void

    #@12d
    .line 302
    :cond_8
    invoke-virtual {v6, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 303
    .line 304
    #@130
    .line 305
    move-result v4

    #@131
    .line 306
    if-eqz v4, :cond_b

    .line 307
    #@133
    .line 308
    invoke-virtual {v6, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 309
    .line 310
    #@136
    .line 311
    move-result v4

    #@137
    .line 312
    if-nez v4, :cond_9

    .line 313
    #@139
    .line 314
    invoke-virtual {v6, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 315
    .line 316
    #@13c
    .line 317
    move-result v4

    #@13d
    .line 318
    if-nez v4, :cond_9

    .line 319
    #@13f
    .line 320
    invoke-virtual {v6, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 321
    .line 322
    #@142
    .line 323
    move-result v4

    #@143
    .line 324
    if-nez v4, :cond_9

    .line 325
    #@145
    .line 326
    const-string v4, "utm_term"

    .line 327
    #@147
    .line 328
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 329
    .line 330
    #@14a
    .line 331
    move-result v4

    #@14b
    .line 332
    if-nez v4, :cond_9

    .line 333
    #@14d
    .line 334
    const-string v4, "utm_content"

    .line 335
    #@14f
    .line 336
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 337
    .line 338
    #@152
    .line 339
    move-result v4

    #@153
    .line 340
    if-eqz v4, :cond_b

    .line 341
    #@155
    .line 342
    :cond_9
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 343
    .line 344
    #@158
    .line 345
    move-result v0

    #@159
    .line 346
    if-nez v0, :cond_a

    .line 347
    #@15b
    .line 348
    iget-object v0, v2, Lax/bd/d3;->t0:Lax/nc/c;

    .line 349
    #@15d
    .line 350
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    #@160
    .line 353
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 354
    .line 355
    #@163
    .line 356
    move-result-wide v8

    #@164
    .line 357
    const-string v4, "auto"

    .line 358
    #@166
    .line 359
    const-string v5, "_ldl"

    .line 360
    #@168
    .line 361
    const/4 v7, 0x1

    #@169
    .line 362
    invoke-virtual/range {v3 .. v9}, Lax/bd/z5;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 363
    .line 364
    #@16c
    .line 365
    :cond_a
    :goto_5
    return-void

    #@16d
    .line 366
    :cond_b
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 367
    .line 368
    #@170
    .line 369
    move-object/from16 v0, v17

    .line 370
    #@172
    .line 371
    invoke-virtual {v1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    .line 372
    .line 373
    #@175
    .line 374
    return-void

    #@176
    .line 375
    :goto_6
    iget-object v1, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 376
    #@178
    .line 377
    check-cast v1, Lax/bd/d3;

    .line 378
    #@17a
    .line 379
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 380
    #@17c
    .line 381
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 382
    .line 383
    #@17f
    .line 384
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 385
    #@181
    .line 386
    const-string v2, "Throwable caught in handleReferrerForOnActivityCreated"

    .line 387
    #@183
    .line 388
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 389
    .line 390
    #@186
    .line 391
    return-void
.end method
