# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 4 methods • 0 annotations • max 19 registers

.class public final Lax/bd/d;
.super Lax/bd/c;
.source "SourceFile"


# instance fields
.field public final g:Lax/xc/j3;

.field public final synthetic h:Lax/bd/e;


# direct methods
.method public constructor <init>(Lax/bd/e;Ljava/lang/String;ILax/xc/j3;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/d;->h:Lax/bd/e;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2, p3}, Lax/bd/c;-><init>(Ljava/lang/String;I)V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p4, p0, Lax/bd/d;->g:Lax/xc/j3;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d;->g:Lax/xc/j3;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/xc/j3;->r()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public final b()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public final g(Ljava/lang/Long;Ljava/lang/Long;Lax/xc/i6;Z)Z
    .locals 14

    #@0
    .line 1
    invoke-static {}, Lax/xc/jc;->a()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/d;->h:Lax/bd/e;

    .line 5
    #@5
    .line 6
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 11
    #@b
    .line 12
    iget-object v2, v0, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 13
    #@d
    .line 14
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 15
    #@f
    .line 16
    iget-object v3, p0, Lax/bd/c;->a:Ljava/lang/String;

    .line 17
    #@11
    .line 18
    sget-object v4, Lax/bd/a1;->E0:Lax/bd/z0;

    .line 19
    #@13
    .line 20
    invoke-virtual {v1, v3, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v1

    #@17
    .line 24
    iget-object v3, p0, Lax/bd/d;->g:Lax/xc/j3;

    .line 25
    #@19
    .line 26
    invoke-virtual {v3}, Lax/xc/j3;->u()Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v4

    #@1d
    .line 30
    invoke-virtual {v3}, Lax/xc/j3;->v()Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v5

    #@21
    .line 34
    invoke-virtual {v3}, Lax/xc/j3;->x()Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result v6

    #@25
    .line 38
    const/4 v7, 0x0

    #@26
    .line 39
    const/4 v8, 0x1

    #@27
    .line 40
    if-nez v4, :cond_0

    .line 41
    #@29
    .line 42
    if-nez v5, :cond_0

    .line 43
    #@2b
    .line 44
    if-eqz v6, :cond_1

    .line 45
    #@2d
    .line 46
    :cond_0
    const/4 v4, 0x1

    #@2e
    .line 47
    goto :goto_0

    #@2f
    .line 48
    :cond_1
    const/4 v4, 0x0

    #@30
    .line 49
    :goto_0
    if-eqz p4, :cond_3

    .line 50
    #@32
    .line 51
    if-nez v4, :cond_3

    .line 52
    #@34
    .line 53
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 54
    .line 55
    #@37
    .line 56
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 57
    #@39
    .line 58
    iget v1, p0, Lax/bd/c;->b:I

    .line 59
    #@3b
    .line 60
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v1

    #@3f
    .line 64
    invoke-virtual {v3}, Lax/xc/j3;->q()Z

    .line 65
    .line 66
    #@42
    .line 67
    move-result v2

    #@43
    .line 68
    if-eqz v2, :cond_2

    .line 69
    #@45
    .line 70
    invoke-virtual {v3}, Lax/xc/j3;->r()I

    .line 71
    .line 72
    #@48
    .line 73
    move-result v2

    #@49
    .line 74
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v5

    #@4d
    .line 78
    goto :goto_1

    #@4e
    .line 79
    :cond_2
    const/4 v5, 0x0

    #@4f
    .line 80
    :goto_1
    const-string v2, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"

    .line 81
    #@51
    .line 82
    invoke-virtual {v0, v2, v1, v5}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    #@54
    .line 85
    return v8

    #@55
    .line 86
    :cond_3
    invoke-virtual {v3}, Lax/xc/j3;->t()Lax/xc/e3;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v9

    #@59
    .line 90
    invoke-virtual {v9}, Lax/xc/e3;->v()Z

    .line 91
    .line 92
    #@5c
    .line 93
    move-result v10

    #@5d
    .line 94
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->v()Z

    .line 95
    .line 96
    #@60
    .line 97
    move-result v11

    #@61
    .line 98
    const-wide/16 v12, 0x0

    .line 99
    #@63
    .line 100
    if-eqz v11, :cond_5

    .line 101
    #@65
    .line 102
    invoke-virtual {v9}, Lax/xc/e3;->s()Z

    .line 103
    .line 104
    #@68
    .line 105
    move-result v11

    #@69
    .line 106
    if-nez v11, :cond_4

    .line 107
    #@6b
    .line 108
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 109
    .line 110
    #@6e
    .line 111
    iget-object v9, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 112
    #@70
    .line 113
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 114
    .line 115
    #@73
    .line 116
    move-result-object v10

    #@74
    .line 117
    invoke-virtual {v2, v10}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v2

    #@78
    .line 121
    const-string v10, "No number filter for long property. property"

    .line 122
    #@7a
    .line 123
    invoke-virtual {v9, v2, v10}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    #@7d
    .line 126
    move v11, v6

    #@7e
    .line 127
    :goto_2
    const/4 v5, 0x0

    #@7f
    .line 128
    goto/16 :goto_6

    .line 129
    #@81
    .line 130
    :cond_4
    move v11, v6

    #@82
    .line 131
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->w()J

    .line 132
    .line 133
    #@85
    .line 134
    move-result-wide v5

    #@86
    .line 135
    invoke-virtual {v9}, Lax/xc/e3;->t()Lax/xc/h3;

    .line 136
    .line 137
    #@89
    .line 138
    move-result-object v2

    #@8a
    .line 139
    :try_start_0
    new-instance v9, Ljava/math/BigDecimal;

    .line 140
    #@8c
    .line 141
    invoke-direct {v9, v5, v6}, Ljava/math/BigDecimal;-><init>(J)V

    .line 142
    .line 143
    #@8f
    .line 144
    invoke-static {v9, v2, v12, v13}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@93
    .line 148
    goto :goto_3

    #@94
    .line 149
    :catch_0
    const/4 v5, 0x0

    #@95
    .line 150
    :goto_3
    invoke-static {v5, v10}, Lax/bd/c;->d(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 151
    .line 152
    #@98
    .line 153
    move-result-object v5

    #@99
    .line 154
    goto/16 :goto_6

    .line 155
    #@9b
    .line 156
    :cond_5
    move v11, v6

    #@9c
    .line 157
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->z()Z

    .line 158
    .line 159
    #@9f
    .line 160
    move-result v5

    #@a0
    .line 161
    if-eqz v5, :cond_7

    .line 162
    #@a2
    .line 163
    invoke-virtual {v9}, Lax/xc/e3;->s()Z

    .line 164
    .line 165
    #@a5
    .line 166
    move-result v5

    #@a6
    .line 167
    if-nez v5, :cond_6

    .line 168
    #@a8
    .line 169
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 170
    .line 171
    #@ab
    .line 172
    iget-object v5, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 173
    #@ad
    .line 174
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 175
    .line 176
    #@b0
    .line 177
    move-result-object v6

    #@b1
    .line 178
    invoke-virtual {v2, v6}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    #@b4
    .line 181
    move-result-object v2

    #@b5
    .line 182
    const-string v6, "No number filter for double property. property"

    .line 183
    #@b7
    .line 184
    invoke-virtual {v5, v2, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    #@ba
    .line 187
    goto :goto_2

    #@bb
    .line 188
    :cond_6
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->A()D

    .line 189
    .line 190
    #@be
    .line 191
    move-result-wide v5

    #@bf
    .line 192
    invoke-virtual {v9}, Lax/xc/e3;->t()Lax/xc/h3;

    .line 193
    .line 194
    #@c2
    .line 195
    move-result-object v2

    #@c3
    .line 196
    :try_start_1
    new-instance v9, Ljava/math/BigDecimal;

    .line 197
    #@c5
    .line 198
    invoke-direct {v9, v5, v6}, Ljava/math/BigDecimal;-><init>(D)V

    .line 199
    .line 200
    #@c8
    .line 201
    invoke-static {v5, v6}, Ljava/lang/Math;->ulp(D)D

    .line 202
    .line 203
    #@cb
    .line 204
    move-result-wide v5

    #@cc
    .line 205
    invoke-static {v9, v2, v5, v6}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    .line 206
    .line 207
    #@cf
    .line 208
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    #@d0
    .line 209
    goto :goto_4

    #@d1
    .line 210
    :catch_1
    const/4 v5, 0x0

    #@d2
    .line 211
    :goto_4
    invoke-static {v5, v10}, Lax/bd/c;->d(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 212
    .line 213
    #@d5
    .line 214
    move-result-object v5

    #@d6
    .line 215
    goto/16 :goto_6

    .line 216
    #@d8
    .line 217
    :cond_7
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->t()Z

    .line 218
    .line 219
    #@db
    .line 220
    move-result v5

    #@dc
    .line 221
    if-eqz v5, :cond_c

    .line 222
    #@de
    .line 223
    invoke-virtual {v9}, Lax/xc/e3;->q()Z

    .line 224
    .line 225
    #@e1
    .line 226
    move-result v5

    #@e2
    .line 227
    if-nez v5, :cond_b

    .line 228
    #@e4
    .line 229
    invoke-virtual {v9}, Lax/xc/e3;->s()Z

    .line 230
    .line 231
    #@e7
    .line 232
    move-result v5

    #@e8
    .line 233
    if-nez v5, :cond_8

    .line 234
    #@ea
    .line 235
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 236
    .line 237
    #@ed
    .line 238
    iget-object v5, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 239
    #@ef
    .line 240
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 241
    .line 242
    #@f2
    .line 243
    move-result-object v6

    #@f3
    .line 244
    invoke-virtual {v2, v6}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 245
    .line 246
    #@f6
    .line 247
    move-result-object v2

    #@f7
    .line 248
    const-string v6, "No string or number filter defined. property"

    .line 249
    #@f9
    .line 250
    invoke-virtual {v5, v2, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    #@fc
    .line 253
    goto :goto_2

    #@fd
    .line 254
    :cond_8
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->u()Ljava/lang/String;

    .line 255
    .line 256
    #@100
    .line 257
    move-result-object v5

    #@101
    .line 258
    invoke-static {v5}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    .line 259
    .line 260
    #@104
    .line 261
    move-result v5

    #@105
    .line 262
    if-eqz v5, :cond_a

    .line 263
    #@107
    .line 264
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->u()Ljava/lang/String;

    .line 265
    .line 266
    #@10a
    .line 267
    move-result-object v2

    #@10b
    .line 268
    invoke-virtual {v9}, Lax/xc/e3;->t()Lax/xc/h3;

    .line 269
    .line 270
    #@10e
    .line 271
    move-result-object v5

    #@10f
    .line 272
    invoke-static {v2}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    .line 273
    .line 274
    #@112
    .line 275
    move-result v6

    #@113
    .line 276
    if-nez v6, :cond_9

    .line 277
    #@115
    .line 278
    :catch_2
    const/4 v5, 0x0

    #@116
    .line 279
    goto :goto_5

    #@117
    .line 280
    :cond_9
    :try_start_2
    new-instance v6, Ljava/math/BigDecimal;

    .line 281
    #@119
    .line 282
    invoke-direct {v6, v2}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    #@11c
    .line 285
    invoke-static {v6, v5, v12, v13}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    .line 286
    .line 287
    #@11f
    .line 288
    move-result-object v5
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    #@120
    .line 289
    :goto_5
    invoke-static {v5, v10}, Lax/bd/c;->d(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 290
    .line 291
    #@123
    .line 292
    move-result-object v5

    #@124
    .line 293
    goto :goto_6

    #@125
    .line 294
    :cond_a
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 295
    .line 296
    #@128
    .line 297
    iget-object v5, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 298
    #@12a
    .line 299
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 300
    .line 301
    #@12d
    .line 302
    move-result-object v6

    #@12e
    .line 303
    invoke-virtual {v2, v6}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    #@131
    .line 306
    move-result-object v2

    #@132
    .line 307
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->u()Ljava/lang/String;

    .line 308
    .line 309
    #@135
    .line 310
    move-result-object v6

    #@136
    .line 311
    const-string v9, "Invalid user property value for Numeric number filter. property, value"

    .line 312
    #@138
    .line 313
    invoke-virtual {v5, v9, v2, v6}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    .line 315
    #@13b
    .line 316
    goto/16 :goto_2

    .line 317
    #@13d
    .line 318
    :cond_b
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->u()Ljava/lang/String;

    .line 319
    .line 320
    #@140
    .line 321
    move-result-object v2

    #@141
    .line 322
    invoke-virtual {v9}, Lax/xc/e3;->r()Lax/xc/m3;

    .line 323
    .line 324
    #@144
    .line 325
    move-result-object v5

    #@145
    .line 326
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 327
    .line 328
    #@148
    .line 329
    invoke-static {v2, v5, v0}, Lax/bd/c;->e(Ljava/lang/String;Lax/xc/m3;Lax/bd/w1;)Ljava/lang/Boolean;

    .line 330
    .line 331
    #@14b
    .line 332
    move-result-object v2

    #@14c
    .line 333
    invoke-static {v2, v10}, Lax/bd/c;->d(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 334
    .line 335
    #@14f
    .line 336
    move-result-object v5

    #@150
    .line 337
    goto :goto_6

    #@151
    .line 338
    :cond_c
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 339
    .line 340
    #@154
    .line 341
    iget-object v5, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 342
    #@156
    .line 343
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 344
    .line 345
    #@159
    .line 346
    move-result-object v6

    #@15a
    .line 347
    invoke-virtual {v2, v6}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 348
    .line 349
    #@15d
    .line 350
    move-result-object v2

    #@15e
    .line 351
    const-string v6, "User property has no value, property"

    .line 352
    #@160
    .line 353
    invoke-virtual {v5, v2, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    #@163
    .line 356
    goto/16 :goto_2

    .line 357
    #@165
    .line 358
    :goto_6
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 359
    .line 360
    #@168
    .line 361
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 362
    #@16a
    .line 363
    if-nez v5, :cond_d

    .line 364
    #@16c
    .line 365
    const-string v2, "null"

    .line 366
    #@16e
    .line 367
    goto :goto_7

    #@16f
    .line 368
    :cond_d
    move-object v2, v5

    #@170
    .line 369
    :goto_7
    const-string v6, "Property filter result"

    .line 370
    #@172
    .line 371
    invoke-virtual {v0, v2, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 372
    .line 373
    #@175
    .line 374
    if-nez v5, :cond_e

    .line 375
    #@177
    .line 376
    return v7

    #@178
    .line 377
    :cond_e
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 378
    #@17a
    .line 379
    iput-object v0, p0, Lax/bd/c;->c:Ljava/lang/Boolean;

    .line 380
    #@17c
    .line 381
    if-eqz v11, :cond_f

    .line 382
    #@17e
    .line 383
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 384
    .line 385
    #@181
    .line 386
    move-result v0

    #@182
    .line 387
    if-eqz v0, :cond_15

    .line 388
    #@184
    .line 389
    :cond_f
    if-eqz p4, :cond_10

    .line 390
    #@186
    .line 391
    invoke-virtual {v3}, Lax/xc/j3;->u()Z

    .line 392
    .line 393
    #@189
    .line 394
    move-result v0

    #@18a
    .line 395
    if-eqz v0, :cond_11

    .line 396
    #@18c
    .line 397
    :cond_10
    iput-object v5, p0, Lax/bd/c;->d:Ljava/lang/Boolean;

    .line 398
    #@18e
    .line 399
    :cond_11
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 400
    .line 401
    #@191
    .line 402
    move-result v0

    #@192
    .line 403
    if-eqz v0, :cond_15

    .line 404
    #@194
    .line 405
    if-eqz v4, :cond_15

    .line 406
    #@196
    .line 407
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->q()Z

    .line 408
    .line 409
    #@199
    .line 410
    move-result v0

    #@19a
    .line 411
    if-eqz v0, :cond_15

    .line 412
    #@19c
    .line 413
    invoke-virtual/range {p3 .. p3}, Lax/xc/i6;->r()J

    .line 414
    .line 415
    #@19f
    .line 416
    move-result-wide v4

    #@1a0
    .line 417
    if-eqz p1, :cond_12

    .line 418
    #@1a2
    .line 419
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 420
    .line 421
    #@1a5
    .line 422
    move-result-wide v4

    #@1a6
    .line 423
    :cond_12
    if-eqz v1, :cond_13

    .line 424
    #@1a8
    .line 425
    invoke-virtual {v3}, Lax/xc/j3;->u()Z

    .line 426
    .line 427
    #@1ab
    .line 428
    move-result v0

    #@1ac
    .line 429
    if-eqz v0, :cond_13

    .line 430
    #@1ae
    .line 431
    invoke-virtual {v3}, Lax/xc/j3;->v()Z

    .line 432
    .line 433
    #@1b1
    .line 434
    move-result v0

    #@1b2
    .line 435
    if-nez v0, :cond_13

    .line 436
    #@1b4
    .line 437
    if-eqz p2, :cond_13

    .line 438
    #@1b6
    .line 439
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Long;->longValue()J

    .line 440
    .line 441
    #@1b9
    .line 442
    move-result-wide v4

    #@1ba
    .line 443
    :cond_13
    invoke-virtual {v3}, Lax/xc/j3;->v()Z

    .line 444
    .line 445
    #@1bd
    .line 446
    move-result v0

    #@1be
    .line 447
    if-eqz v0, :cond_14

    .line 448
    #@1c0
    .line 449
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 450
    .line 451
    #@1c3
    .line 452
    move-result-object v0

    #@1c4
    .line 453
    iput-object v0, p0, Lax/bd/c;->f:Ljava/lang/Long;

    .line 454
    #@1c6
    .line 455
    goto :goto_8

    #@1c7
    .line 456
    :cond_14
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 457
    .line 458
    #@1ca
    .line 459
    move-result-object v0

    #@1cb
    .line 460
    iput-object v0, p0, Lax/bd/c;->e:Ljava/lang/Long;

    .line 461
    #@1cd
    .line 462
    :cond_15
    :goto_8
    return v8
.end method
