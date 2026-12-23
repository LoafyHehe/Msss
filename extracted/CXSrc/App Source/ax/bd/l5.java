# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 9 registers

.class public final Lax/bd/l5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x3

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/l5;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 12
    iput-byte p3, p0, Lax/bd/l5;->q:B

    #@2
    iput-object p2, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/l5;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    #@6
    .line 7
    const-string v0, "Starting work for "

    .line 8
    #@8
    .line 9
    iget-object v1, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v1, Lax/x5/b0;

    .line 12
    #@c
    .line 13
    iget-object v1, v1, Lax/x5/b0;->y0:Lax/h6/c;

    .line 14
    #@e
    .line 15
    iget-object v1, v1, Lax/h6/a;->q:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    instance-of v1, v1, Lax/h6/a$b;

    .line 18
    #@12
    .line 19
    if-eqz v1, :cond_0

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    :try_start_0
    iget-object v1, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v1, Lax/h6/c;

    .line 25
    #@19
    .line 26
    invoke-virtual {v1}, Lax/h6/a;->get()Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    sget-object v2, Lax/x5/b0;->A0:Ljava/lang/String;

    .line 34
    #@22
    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    #@24
    .line 37
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v0, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 41
    #@29
    .line 42
    check-cast v0, Lax/x5/b0;

    .line 43
    #@2b
    .line 44
    iget-object v0, v0, Lax/x5/b0;->Z:Lax/f6/z;

    .line 45
    #@2d
    .line 46
    iget-object v0, v0, Lax/f6/z;->c:Ljava/lang/String;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    invoke-virtual {v1, v2, v0}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    #@39
    .line 58
    iget-object v0, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 59
    #@3b
    .line 60
    check-cast v0, Lax/x5/b0;

    .line 61
    #@3d
    .line 62
    iget-object v1, v0, Lax/x5/b0;->y0:Lax/h6/c;

    .line 63
    #@3f
    .line 64
    iget-object v0, v0, Lax/x5/b0;->n0:Landroidx/work/c;

    .line 65
    #@41
    .line 66
    invoke-virtual {v0}, Landroidx/work/c;->c()Lax/h6/c;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v0

    #@45
    .line 70
    invoke-virtual {v1, v0}, Lax/h6/c;->k(Lax/rf/e;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    #@48
    .line 73
    goto :goto_0

    #@49
    .line 74
    :catchall_0
    move-exception v0

    #@4a
    .line 75
    iget-object v1, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 76
    #@4c
    .line 77
    check-cast v1, Lax/x5/b0;

    .line 78
    #@4e
    .line 79
    iget-object v1, v1, Lax/x5/b0;->y0:Lax/h6/c;

    .line 80
    #@50
    .line 81
    invoke-virtual {v1, v0}, Lax/h6/c;->j(Ljava/lang/Throwable;)Z

    .line 82
    .line 83
    #@53
    .line 84
    :goto_0
    return-void

    #@54
    .line 85
    :pswitch_0
    iget-object v0, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 86
    #@56
    .line 87
    iget-object v2, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    .line 88
    #@58
    .line 89
    :try_start_1
    sget-object v3, Lax/m0/e;->d:Ljava/lang/reflect/Method;

    .line 90
    #@5a
    .line 91
    const/4 v4, 0x2

    #@5b
    .line 92
    const/4 v5, 0x1

    #@5c
    .line 93
    if-eqz v3, :cond_1

    .line 94
    #@5e
    .line 95
    const/4 v6, 0x3

    #@5f
    .line 96
    new-array v6, v6, [Ljava/lang/Object;

    .line 97
    #@61
    .line 98
    aput-object v0, v6, v1

    .line 99
    #@63
    .line 100
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 101
    #@65
    .line 102
    aput-object v0, v6, v5

    .line 103
    #@67
    .line 104
    const-string v0, "AppCompat recreation"

    .line 105
    #@69
    .line 106
    aput-object v0, v6, v4

    .line 107
    #@6b
    .line 108
    invoke-virtual {v3, v2, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    #@6e
    .line 111
    goto :goto_3

    #@6f
    .line 112
    :catchall_1
    move-exception v0

    #@70
    .line 113
    goto :goto_1

    #@71
    .line 114
    :catch_0
    move-exception v0

    #@72
    .line 115
    goto :goto_2

    #@73
    .line 116
    :cond_1
    sget-object v3, Lax/m0/e;->e:Ljava/lang/reflect/Method;

    .line 117
    #@75
    .line 118
    new-array v4, v4, [Ljava/lang/Object;

    .line 119
    #@77
    .line 120
    aput-object v0, v4, v1

    .line 121
    #@79
    .line 122
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 123
    #@7b
    .line 124
    aput-object v0, v4, v5

    .line 125
    #@7d
    .line 126
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 127
    .line 128
    #@80
    .line 129
    goto :goto_3

    #@81
    .line 130
    :goto_1
    const-string v1, "ActivityRecreator"

    .line 131
    #@83
    .line 132
    const-string v2, "Exception while invoking performStopActivity"

    .line 133
    #@85
    .line 134
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 135
    .line 136
    #@88
    .line 137
    goto :goto_3

    #@89
    .line 138
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-object v1

    #@8d
    .line 142
    const-class v2, Ljava/lang/RuntimeException;

    .line 143
    #@8f
    .line 144
    if-ne v1, v2, :cond_3

    .line 145
    #@91
    .line 146
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 147
    .line 148
    #@94
    .line 149
    move-result-object v1

    #@95
    .line 150
    if-eqz v1, :cond_3

    .line 151
    #@97
    .line 152
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object v1

    #@9b
    .line 156
    const-string v2, "Unable to stop"

    .line 157
    #@9d
    .line 158
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 159
    .line 160
    #@a0
    .line 161
    move-result v1

    #@a1
    .line 162
    if-nez v1, :cond_2

    .line 163
    #@a3
    .line 164
    goto :goto_3

    #@a4
    .line 165
    :cond_2
    throw v0

    #@a5
    .line 166
    :cond_3
    :goto_3
    return-void

    #@a6
    .line 167
    :pswitch_1
    iget-object v0, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    .line 168
    #@a8
    .line 169
    check-cast v0, Lax/fd/i;

    .line 170
    #@aa
    .line 171
    invoke-virtual {v0}, Lax/fd/i;->j()Z

    .line 172
    .line 173
    #@ad
    .line 174
    move-result v1

    #@ae
    .line 175
    iget-object v2, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 176
    #@b0
    .line 177
    check-cast v2, Lax/fd/p;

    .line 178
    #@b2
    .line 179
    iget-object v3, v2, Lax/fd/p;->Y:Lax/fd/c0;

    .line 180
    #@b4
    .line 181
    if-eqz v1, :cond_4

    .line 182
    #@b6
    .line 183
    invoke-virtual {v3}, Lax/fd/c0;->p()V

    .line 184
    .line 185
    #@b9
    .line 186
    goto :goto_6

    #@ba
    .line 187
    :cond_4
    :try_start_2
    iget-object v1, v2, Lax/fd/p;->X:Lax/fd/a;

    .line 188
    #@bc
    .line 189
    invoke-interface {v1, v0}, Lax/fd/a;->c(Lax/fd/i;)Ljava/lang/Object;

    .line 190
    .line 191
    #@bf
    .line 192
    move-result-object v0
    :try_end_2
    .catch Lax/fd/g; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    #@c0
    .line 193
    invoke-virtual {v3, v0}, Lax/fd/c0;->o(Ljava/lang/Object;)V

    .line 194
    .line 195
    #@c3
    .line 196
    goto :goto_6

    #@c4
    .line 197
    :catch_1
    move-exception v0

    #@c5
    .line 198
    goto :goto_4

    #@c6
    .line 199
    :catch_2
    move-exception v0

    #@c7
    .line 200
    goto :goto_5

    #@c8
    .line 201
    :goto_4
    invoke-virtual {v3, v0}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 202
    .line 203
    #@cb
    .line 204
    goto :goto_6

    #@cc
    .line 205
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 206
    .line 207
    #@cf
    .line 208
    move-result-object v1

    #@d0
    .line 209
    instance-of v1, v1, Ljava/lang/Exception;

    .line 210
    #@d2
    .line 211
    if-eqz v1, :cond_5

    .line 212
    #@d4
    .line 213
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 214
    .line 215
    #@d7
    .line 216
    move-result-object v0

    #@d8
    .line 217
    check-cast v0, Ljava/lang/Exception;

    .line 218
    #@da
    .line 219
    invoke-virtual {v3, v0}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 220
    .line 221
    #@dd
    .line 222
    goto :goto_6

    #@de
    .line 223
    :cond_5
    invoke-virtual {v3, v0}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 224
    .line 225
    #@e1
    .line 226
    :goto_6
    return-void

    #@e2
    .line 227
    :pswitch_2
    iget-object v0, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 228
    #@e4
    .line 229
    check-cast v0, Lax/bd/j7;

    .line 230
    #@e6
    .line 231
    iget-object v0, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 232
    #@e8
    .line 233
    iget-object v1, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    .line 234
    #@ea
    .line 235
    check-cast v1, Landroid/content/ComponentName;

    .line 236
    #@ec
    .line 237
    invoke-virtual {v0, v1}, Lax/bd/k7;->t(Landroid/content/ComponentName;)V

    .line 238
    .line 239
    #@ef
    .line 240
    return-void

    #@f0
    .line 241
    :pswitch_3
    iget-object v0, p0, Lax/bd/l5;->Y:Ljava/lang/Object;

    .line 242
    #@f2
    .line 243
    check-cast v0, Lax/bd/z5;

    .line 244
    #@f4
    .line 245
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 246
    #@f6
    .line 247
    check-cast v0, Lax/bd/d3;

    .line 248
    #@f8
    .line 249
    iget-object v2, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 250
    #@fa
    .line 251
    iget-object v3, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 252
    #@fc
    .line 253
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 254
    .line 255
    #@ff
    .line 256
    invoke-virtual {v2}, Lax/bd/f4;->i()V

    .line 257
    .line 258
    #@102
    .line 259
    invoke-virtual {v2}, Lax/bd/f4;->i()V

    .line 260
    .line 261
    #@105
    .line 262
    invoke-virtual {v2}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 263
    .line 264
    #@108
    .line 265
    move-result-object v4

    #@109
    .line 266
    const/4 v5, 0x0

    #@10a
    .line 267
    const-string v6, "dma_consent_settings"

    .line 268
    #@10c
    .line 269
    invoke-interface {v4, v6, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    #@10f
    .line 272
    move-result-object v4

    #@110
    .line 273
    invoke-static {v4}, Lax/bd/z;->b(Ljava/lang/String;)Lax/bd/z;

    .line 274
    .line 275
    #@113
    .line 276
    move-result-object v4

    #@114
    .line 277
    iget-object v5, p0, Lax/bd/l5;->X:Ljava/lang/Object;

    .line 278
    #@116
    .line 279
    check-cast v5, Lax/bd/z;

    .line 280
    #@118
    .line 281
    iget v7, v5, Lax/bd/z;->a:I

    .line 282
    #@11a
    .line 283
    iget v4, v4, Lax/bd/z;->a:I

    .line 284
    #@11c
    .line 285
    invoke-static {v7, v4}, Lax/bd/l4;->l(II)Z

    .line 286
    .line 287
    #@11f
    .line 288
    move-result v4

    #@120
    .line 289
    if-eqz v4, :cond_7

    .line 290
    #@122
    .line 291
    invoke-virtual {v2}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 292
    .line 293
    #@125
    .line 294
    move-result-object v2

    #@126
    .line 295
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 296
    .line 297
    #@129
    .line 298
    move-result-object v2

    #@12a
    .line 299
    iget-object v4, v5, Lax/bd/z;->b:Ljava/lang/String;

    .line 300
    #@12c
    .line 301
    invoke-interface {v2, v6, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 302
    .line 303
    #@12f
    .line 304
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 305
    .line 306
    #@132
    .line 307
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 308
    .line 309
    #@135
    .line 310
    iget-object v2, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 311
    #@137
    .line 312
    const-string v3, "Setting DMA consent(FE)"

    .line 313
    #@139
    .line 314
    invoke-virtual {v2, v5, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    .line 316
    #@13c
    .line 317
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 318
    .line 319
    #@13f
    .line 320
    move-result-object v2

    #@140
    .line 321
    invoke-virtual {v2}, Lax/bd/k7;->s()Z

    .line 322
    .line 323
    #@143
    .line 324
    move-result v2

    #@144
    .line 325
    if-eqz v2, :cond_6

    .line 326
    #@146
    .line 327
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 328
    .line 329
    #@149
    .line 330
    move-result-object v0

    #@14a
    .line 331
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 332
    .line 333
    #@14d
    .line 334
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 335
    .line 336
    #@150
    .line 337
    new-instance v1, Lax/bd/m6;

    .line 338
    #@152
    .line 339
    invoke-direct {v1, v0}, Lax/bd/m6;-><init>(Lax/bd/k7;)V

    .line 340
    .line 341
    #@155
    .line 342
    invoke-virtual {v0, v1}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 343
    .line 344
    #@158
    .line 345
    goto :goto_7

    #@159
    .line 346
    :cond_6
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 347
    .line 348
    #@15c
    .line 349
    move-result-object v0

    #@15d
    .line 350
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 351
    .line 352
    #@160
    .line 353
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 354
    .line 355
    #@163
    .line 356
    invoke-virtual {v0}, Lax/bd/k7;->r()Z

    .line 357
    .line 358
    #@166
    .line 359
    move-result v2

    #@167
    .line 360
    if-eqz v2, :cond_8

    .line 361
    #@169
    .line 362
    invoke-virtual {v0, v1}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 363
    .line 364
    #@16c
    .line 365
    move-result-object v1

    #@16d
    .line 366
    new-instance v2, Lax/bd/f3;

    .line 367
    #@16f
    .line 368
    invoke-direct {v2, v0, v1}, Lax/bd/f3;-><init>(Lax/bd/k7;Lax/bd/l9;)V

    .line 369
    .line 370
    #@172
    .line 371
    invoke-virtual {v0, v2}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 372
    .line 373
    #@175
    .line 374
    goto :goto_7

    #@176
    .line 375
    :cond_7
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 376
    .line 377
    #@179
    .line 378
    iget-object v0, v3, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 379
    #@17b
    .line 380
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 381
    .line 382
    #@17e
    .line 383
    move-result-object v1

    #@17f
    .line 384
    const-string v2, "Lower precedence consent source ignored, proposed source"

    .line 385
    #@181
    .line 386
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 387
    .line 388
    #@184
    .line 389
    :cond_8
    :goto_7
    return-void

    #@185
    .line 390
    nop

    #@186
    .line 391
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
