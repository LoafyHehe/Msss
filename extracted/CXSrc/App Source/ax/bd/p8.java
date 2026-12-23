# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 0 annotations • max 15 registers

.class public final Lax/bd/p8;
.super Lax/bd/g8;
.source "SourceFile"


# direct methods
.method public static final l(Ljava/lang/String;)Z
    .locals 5

    #@0
    .line 1
    sget-object v0, Lax/bd/a1;->t:Lax/bd/z0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-virtual {v0, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    #@9
    .line 10
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    const/4 v2, 0x0

    #@e
    .line 15
    if-eqz v1, :cond_0

    .line 16
    #@10
    .line 17
    return v2

    #@11
    .line 18
    :cond_0
    const-string v1, ","

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    array-length v1, v0

    #@18
    .line 25
    const/4 v3, 0x0

    #@19
    .line 26
    :goto_0
    if-ge v3, v1, :cond_2

    .line 27
    #@1b
    .line 28
    aget-object v4, v0, v3

    .line 29
    #@1d
    .line 30
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v4

    #@21
    .line 34
    invoke-virtual {p0, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result v4

    #@25
    .line 38
    if-eqz v4, :cond_1

    .line 39
    #@27
    .line 40
    const/4 p0, 0x1

    #@28
    .line 41
    return p0

    #@29
    .line 42
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_2
    return v2
.end method


# virtual methods
.method public final j(Ljava/lang/String;)Lax/bd/o8;
    .locals 13

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 6
    #@6
    .line 7
    iget-object v2, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 8
    #@8
    .line 9
    iget-object v3, v1, Lax/bd/b9;->q:Lax/bd/u2;

    .line 10
    #@a
    .line 11
    invoke-static {v2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v2, p1}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v2

    #@11
    .line 18
    sget-object v4, Lax/bd/i6;->X:Lax/bd/i6;

    .line 19
    #@13
    .line 20
    const/4 v5, 0x0

    #@14
    .line 21
    if-eqz v2, :cond_e

    .line 22
    #@16
    .line 23
    invoke-virtual {v2}, Lax/bd/d2;->y()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v6

    #@1a
    .line 27
    if-nez v6, :cond_0

    .line 28
    #@1c
    .line 29
    goto/16 :goto_5

    .line 30
    #@1e
    .line 31
    :cond_0
    invoke-static {}, Lax/xc/g6;->r()Lax/xc/c6;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v6

    #@22
    .line 35
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object v7, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 39
    #@27
    .line 40
    check-cast v7, Lax/xc/g6;

    .line 41
    #@29
    .line 42
    const/4 v8, 0x2

    #@2a
    .line 43
    invoke-virtual {v7, v8}, Lax/xc/g6;->w(I)V

    .line 44
    .line 45
    #@2d
    .line 46
    invoke-virtual {v2}, Lax/bd/d2;->t()I

    .line 47
    .line 48
    #@30
    .line 49
    move-result v7

    #@31
    .line 50
    invoke-static {v7}, Lax/f4/c;->d(I)I

    .line 51
    .line 52
    #@34
    .line 53
    move-result v7

    #@35
    .line 54
    invoke-static {v7}, Lax/g3/l;->o(I)V

    .line 55
    .line 56
    #@38
    .line 57
    invoke-virtual {v6, v7}, Lax/xc/c6;->l(I)V

    .line 58
    .line 59
    #@3b
    .line 60
    invoke-virtual {v2}, Lax/bd/d2;->E()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v7

    #@3f
    .line 64
    invoke-static {v3}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 65
    .line 66
    #@42
    .line 67
    invoke-virtual {v3, p1}, Lax/bd/u2;->u(Ljava/lang/String;)Lax/xc/f4;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v9

    #@46
    .line 71
    const/4 v10, 0x3

    #@47
    .line 72
    if-nez v9, :cond_1

    .line 73
    #@49
    .line 74
    goto/16 :goto_4

    .line 75
    #@4b
    .line 76
    :cond_1
    iget-object v1, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 77
    #@4d
    .line 78
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 79
    .line 80
    #@50
    .line 81
    invoke-virtual {v1, p1}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v1

    #@54
    .line 85
    if-eqz v1, :cond_d

    .line 86
    #@56
    .line 87
    invoke-virtual {v9}, Lax/xc/f4;->E()Z

    .line 88
    .line 89
    #@59
    .line 90
    move-result v11

    #@5a
    .line 91
    const/16 v12, 0x64

    .line 92
    #@5c
    .line 93
    if-eqz v11, :cond_2

    .line 94
    #@5e
    .line 95
    invoke-virtual {v9}, Lax/xc/f4;->F()Lax/xc/o4;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v11

    #@62
    .line 99
    invoke-virtual {v11}, Lax/xc/o4;->q()I

    .line 100
    .line 101
    #@65
    .line 102
    move-result v11

    #@66
    .line 103
    if-eq v11, v12, :cond_4

    .line 104
    #@68
    .line 105
    :cond_2
    iget-object v11, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 106
    #@6a
    .line 107
    invoke-static {v11}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 108
    .line 109
    #@6d
    .line 110
    invoke-virtual {v1}, Lax/bd/d2;->C()Ljava/lang/String;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v1

    #@71
    .line 114
    invoke-virtual {v11, p1, v1}, Lax/bd/j9;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 115
    .line 116
    #@74
    .line 117
    move-result v1

    #@75
    .line 118
    if-eqz v1, :cond_3

    .line 119
    #@77
    .line 120
    goto :goto_0

    #@78
    .line 121
    :cond_3
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 122
    .line 123
    #@7b
    .line 124
    move-result v1

    #@7c
    .line 125
    if-nez v1, :cond_d

    .line 126
    #@7e
    .line 127
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 128
    .line 129
    #@81
    .line 130
    move-result v1

    #@82
    .line 131
    rem-int/2addr v1, v12

    #@83
    .line 132
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 133
    .line 134
    #@86
    .line 135
    move-result v1

    #@87
    .line 136
    invoke-virtual {v9}, Lax/xc/f4;->F()Lax/xc/o4;

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-object v7

    #@8b
    .line 140
    invoke-virtual {v7}, Lax/xc/o4;->q()I

    .line 141
    .line 142
    #@8e
    .line 143
    move-result v7

    #@8f
    .line 144
    if-lt v1, v7, :cond_4

    .line 145
    #@91
    .line 146
    goto/16 :goto_4

    .line 147
    #@93
    .line 148
    :cond_4
    :goto_0
    invoke-virtual {v2}, Lax/bd/d2;->D()Ljava/lang/String;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object v1

    #@97
    .line 152
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 153
    .line 154
    #@9a
    .line 155
    iget-object v7, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 156
    #@9c
    .line 157
    check-cast v7, Lax/xc/g6;

    .line 158
    #@9e
    .line 159
    invoke-virtual {v7, v8}, Lax/xc/g6;->w(I)V

    .line 160
    .line 161
    #@a1
    .line 162
    invoke-static {v3}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 163
    .line 164
    #@a4
    .line 165
    invoke-virtual {v2}, Lax/bd/d2;->D()Ljava/lang/String;

    .line 166
    .line 167
    #@a7
    .line 168
    move-result-object v7

    #@a8
    .line 169
    invoke-virtual {v3, v7}, Lax/bd/u2;->u(Ljava/lang/String;)Lax/xc/f4;

    .line 170
    .line 171
    #@ab
    .line 172
    move-result-object v3

    #@ac
    .line 173
    if-eqz v3, :cond_b

    .line 174
    #@ae
    .line 175
    invoke-virtual {v3}, Lax/xc/f4;->E()Z

    .line 176
    .line 177
    #@b1
    .line 178
    move-result v7

    #@b2
    .line 179
    if-nez v7, :cond_5

    .line 180
    #@b4
    .line 181
    goto/16 :goto_2

    .line 182
    #@b6
    .line 183
    :cond_5
    new-instance v7, Ljava/util/HashMap;

    .line 184
    #@b8
    .line 185
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 186
    .line 187
    #@bb
    .line 188
    invoke-virtual {v2}, Lax/bd/d2;->C()Ljava/lang/String;

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object v9

    #@bf
    .line 192
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    #@c2
    .line 195
    move-result v9

    #@c3
    .line 196
    if-nez v9, :cond_6

    .line 197
    #@c5
    .line 198
    invoke-virtual {v2}, Lax/bd/d2;->C()Ljava/lang/String;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v9

    #@c9
    .line 202
    const-string v11, "x-gtm-server-preview"

    .line 203
    #@cb
    .line 204
    invoke-virtual {v7, v11, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    #@ce
    .line 207
    :cond_6
    invoke-virtual {v3}, Lax/xc/f4;->F()Lax/xc/o4;

    .line 208
    .line 209
    #@d1
    .line 210
    move-result-object v9

    #@d2
    .line 211
    invoke-virtual {v9}, Lax/xc/o4;->r()Ljava/lang/String;

    .line 212
    .line 213
    #@d5
    .line 214
    move-result-object v9

    #@d6
    .line 215
    invoke-virtual {v2}, Lax/bd/d2;->t()I

    .line 216
    .line 217
    #@d9
    .line 218
    move-result v11

    #@da
    .line 219
    invoke-static {v11}, Lax/f4/c;->d(I)I

    .line 220
    .line 221
    #@dd
    .line 222
    move-result v11

    #@de
    .line 223
    if-eqz v11, :cond_7

    .line 224
    #@e0
    .line 225
    if-eq v11, v8, :cond_7

    .line 226
    #@e2
    .line 227
    invoke-virtual {v6, v11}, Lax/xc/c6;->l(I)V

    .line 228
    .line 229
    #@e5
    .line 230
    goto :goto_1

    #@e6
    .line 231
    :cond_7
    invoke-virtual {v2}, Lax/bd/d2;->D()Ljava/lang/String;

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v11

    #@ea
    .line 235
    invoke-static {v11}, Lax/bd/p8;->l(Ljava/lang/String;)Z

    .line 236
    .line 237
    #@ed
    .line 238
    move-result v11

    #@ee
    .line 239
    if-eqz v11, :cond_8

    .line 240
    #@f0
    .line 241
    const/16 v10, 0xb

    .line 242
    #@f2
    .line 243
    invoke-virtual {v6, v10}, Lax/xc/c6;->l(I)V

    .line 244
    .line 245
    #@f5
    .line 246
    goto :goto_1

    #@f6
    .line 247
    :cond_8
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    #@f9
    .line 250
    move-result v11

    #@fa
    .line 251
    if-eqz v11, :cond_a

    .line 252
    #@fc
    .line 253
    const/16 v10, 0xc

    .line 254
    #@fe
    .line 255
    invoke-virtual {v6, v10}, Lax/xc/c6;->l(I)V

    .line 256
    .line 257
    #@101
    .line 258
    :goto_1
    invoke-virtual {v3}, Lax/xc/f4;->F()Lax/xc/o4;

    .line 259
    .line 260
    #@104
    .line 261
    move-result-object v10

    #@105
    .line 262
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    #@108
    .line 265
    invoke-virtual {v3}, Lax/xc/f4;->F()Lax/xc/o4;

    .line 266
    .line 267
    #@10b
    .line 268
    move-result-object v3

    #@10c
    .line 269
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    #@10f
    .line 272
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    #@112
    .line 275
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 276
    #@114
    .line 277
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 278
    .line 279
    #@117
    .line 280
    move-result v3

    #@118
    .line 281
    if-nez v3, :cond_9

    .line 282
    #@11a
    .line 283
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 284
    .line 285
    #@11d
    .line 286
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 287
    #@11f
    .line 288
    const-string v2, "[sgtm] Eligible for local service direct upload. appId"

    .line 289
    #@121
    .line 290
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    #@124
    .line 293
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 294
    .line 295
    #@127
    .line 296
    iget-object v0, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 297
    #@129
    .line 298
    check-cast v0, Lax/xc/g6;

    .line 299
    #@12b
    .line 300
    const/4 v1, 0x5

    #@12c
    .line 301
    invoke-virtual {v0, v1}, Lax/xc/g6;->w(I)V

    .line 302
    .line 303
    #@12f
    .line 304
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 305
    .line 306
    #@132
    .line 307
    iget-object v0, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 308
    #@134
    .line 309
    check-cast v0, Lax/xc/g6;

    .line 310
    #@136
    .line 311
    invoke-virtual {v0, v8}, Lax/xc/g6;->x(I)V

    .line 312
    .line 313
    #@139
    .line 314
    new-instance v5, Lax/bd/o8;

    .line 315
    #@13b
    .line 316
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 317
    .line 318
    #@13e
    .line 319
    move-result-object v0

    #@13f
    .line 320
    check-cast v0, Lax/xc/g6;

    .line 321
    #@141
    .line 322
    sget-object v1, Lax/bd/i6;->Z:Lax/bd/i6;

    .line 323
    #@143
    .line 324
    invoke-direct {v5, v9, v7, v1, v0}, Lax/bd/o8;-><init>(Ljava/lang/String;Ljava/util/Map;Lax/bd/i6;Lax/xc/g6;)V

    .line 325
    .line 326
    #@146
    .line 327
    goto :goto_3

    #@147
    .line 328
    :cond_9
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 329
    .line 330
    #@14a
    .line 331
    iget-object v1, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 332
    #@14c
    .line 333
    check-cast v1, Lax/xc/g6;

    .line 334
    #@14e
    .line 335
    const/4 v3, 0x6

    #@14f
    .line 336
    invoke-virtual {v1, v3}, Lax/xc/g6;->x(I)V

    .line 337
    .line 338
    #@152
    .line 339
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 340
    .line 341
    #@155
    .line 342
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 343
    #@157
    .line 344
    invoke-virtual {v2}, Lax/bd/d2;->D()Ljava/lang/String;

    .line 345
    .line 346
    #@15a
    .line 347
    move-result-object v1

    #@15b
    .line 348
    const-string v2, "[sgtm] Local service, missing sgtm_server_url"

    .line 349
    #@15d
    .line 350
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    #@160
    .line 353
    goto :goto_3

    #@161
    .line 354
    :cond_a
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 355
    #@163
    .line 356
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 357
    .line 358
    #@166
    .line 359
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 360
    #@168
    .line 361
    const-string v2, "[sgtm] Eligible for client side upload. appId"

    .line 362
    #@16a
    .line 363
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 364
    .line 365
    #@16d
    .line 366
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 367
    .line 368
    #@170
    .line 369
    iget-object v0, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 370
    #@172
    .line 371
    check-cast v0, Lax/xc/g6;

    .line 372
    #@174
    .line 373
    invoke-virtual {v0, v10}, Lax/xc/g6;->w(I)V

    .line 374
    .line 375
    #@177
    .line 376
    invoke-virtual {v6, v8}, Lax/xc/c6;->l(I)V

    .line 377
    .line 378
    #@17a
    .line 379
    new-instance v5, Lax/bd/o8;

    .line 380
    #@17c
    .line 381
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 382
    .line 383
    #@17f
    .line 384
    move-result-object v0

    #@180
    .line 385
    check-cast v0, Lax/xc/g6;

    .line 386
    #@182
    .line 387
    sget-object v1, Lax/bd/i6;->n0:Lax/bd/i6;

    .line 388
    #@184
    .line 389
    invoke-direct {v5, v9, v7, v1, v0}, Lax/bd/o8;-><init>(Ljava/lang/String;Ljava/util/Map;Lax/bd/i6;Lax/xc/g6;)V

    .line 390
    .line 391
    #@187
    .line 392
    goto :goto_3

    #@188
    .line 393
    :cond_b
    :goto_2
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 394
    #@18a
    .line 395
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 396
    .line 397
    #@18d
    .line 398
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 399
    #@18f
    .line 400
    const-string v2, "[sgtm] Missing sgtm_setting in remote config. appId"

    .line 401
    #@191
    .line 402
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 403
    .line 404
    #@194
    .line 405
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 406
    .line 407
    #@197
    .line 408
    iget-object v0, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 409
    #@199
    .line 410
    check-cast v0, Lax/xc/g6;

    .line 411
    #@19b
    .line 412
    const/4 v1, 0x4

    #@19c
    .line 413
    invoke-virtual {v0, v1}, Lax/xc/g6;->x(I)V

    .line 414
    .line 415
    #@19f
    .line 416
    :goto_3
    if-eqz v5, :cond_c

    .line 417
    #@1a1
    .line 418
    return-object v5

    #@1a2
    .line 419
    :cond_c
    new-instance v0, Lax/bd/o8;

    .line 420
    #@1a4
    .line 421
    invoke-virtual {p0, p1}, Lax/bd/p8;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    #@1a7
    .line 424
    move-result-object p1

    #@1a8
    .line 425
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 426
    #@1aa
    .line 427
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 428
    .line 429
    #@1ad
    .line 430
    move-result-object v2

    #@1ae
    .line 431
    check-cast v2, Lax/xc/g6;

    .line 432
    #@1b0
    .line 433
    invoke-direct {v0, p1, v1, v4, v2}, Lax/bd/o8;-><init>(Ljava/lang/String;Ljava/util/Map;Lax/bd/i6;Lax/xc/g6;)V

    .line 434
    .line 435
    #@1b3
    .line 436
    return-object v0

    #@1b4
    .line 437
    :cond_d
    :goto_4
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 438
    .line 439
    #@1b7
    .line 440
    iget-object v0, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 441
    #@1b9
    .line 442
    check-cast v0, Lax/xc/g6;

    .line 443
    #@1bb
    .line 444
    invoke-virtual {v0, v10}, Lax/xc/g6;->x(I)V

    .line 445
    .line 446
    #@1be
    .line 447
    new-instance v0, Lax/bd/o8;

    .line 448
    #@1c0
    .line 449
    invoke-virtual {p0, p1}, Lax/bd/p8;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 450
    .line 451
    #@1c3
    .line 452
    move-result-object p1

    #@1c4
    .line 453
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 454
    #@1c6
    .line 455
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 456
    .line 457
    #@1c9
    .line 458
    move-result-object v2

    #@1ca
    .line 459
    check-cast v2, Lax/xc/g6;

    .line 460
    #@1cc
    .line 461
    invoke-direct {v0, p1, v1, v4, v2}, Lax/bd/o8;-><init>(Ljava/lang/String;Ljava/util/Map;Lax/bd/i6;Lax/xc/g6;)V

    .line 462
    .line 463
    #@1cf
    .line 464
    return-object v0

    #@1d0
    .line 465
    :cond_e
    :goto_5
    new-instance v0, Lax/bd/o8;

    .line 466
    #@1d2
    .line 467
    invoke-virtual {p0, p1}, Lax/bd/p8;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 468
    .line 469
    #@1d5
    .line 470
    move-result-object p1

    #@1d6
    .line 471
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 472
    #@1d8
    .line 473
    invoke-direct {v0, p1, v1, v4, v5}, Lax/bd/o8;-><init>(Ljava/lang/String;Ljava/util/Map;Lax/bd/i6;Lax/xc/g6;)V

    .line 474
    .line 475
    #@1db
    .line 476
    return-object v0
.end method

.method public final k(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/b9;->q:Lax/bd/u2;

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {v0, p1}, Lax/bd/u2;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v0

    #@f
    .line 16
    const/4 v1, 0x0

    #@10
    .line 17
    if-nez v0, :cond_0

    .line 18
    #@12
    .line 19
    sget-object v0, Lax/bd/a1;->r:Lax/bd/z0;

    .line 20
    #@14
    .line 21
    invoke-virtual {v0, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    #@1a
    .line 27
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v1

    #@22
    .line 35
    invoke-virtual {v0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v0

    #@26
    .line 39
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v2

    #@2a
    .line 43
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v2

    #@2e
    .line 47
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v3

    #@32
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    #@34
    .line 53
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    #@37
    .line 56
    move-result v3

    #@38
    .line 57
    new-instance v4, Ljava/lang/StringBuilder;

    .line 58
    #@3a
    .line 59
    add-int/2addr v2, v3

    #@3b
    .line 60
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    #@41
    .line 66
    const-string p1, "."

    .line 67
    #@43
    .line 68
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    #@46
    .line 71
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    #@49
    .line 74
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object p1

    #@4d
    .line 78
    invoke-virtual {v1, p1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 79
    .line 80
    #@50
    .line 81
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object p1

    #@54
    .line 85
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object p1

    #@58
    .line 89
    return-object p1

    #@59
    .line 90
    :cond_0
    sget-object p1, Lax/bd/a1;->r:Lax/bd/z0;

    .line 91
    #@5b
    .line 92
    invoke-virtual {p1, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object p1

    #@5f
    .line 96
    check-cast p1, Ljava/lang/String;

    .line 97
    #@61
    .line 98
    return-object p1
.end method
