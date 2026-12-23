# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 31 fields • 19 methods • 0 annotations • max 23 registers

.class public final Lax/bd/d3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/h4;


# static fields
.field public static volatile N0:Lax/bd/d3;


# instance fields
.field public A0:Lax/bd/k7;

.field public B0:Lax/bd/b0;

.field public C0:Lax/bd/l1;

.field public D0:Lax/bd/g6;

.field public E0:Z

.field public F0:Ljava/lang/Boolean;

.field public G0:J

.field public volatile H0:Ljava/lang/Boolean;

.field public volatile I0:Z

.field public J0:I

.field public K0:I

.field public final L0:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final M0:J

.field public final X:Z

.field public final Y:Lax/a0/c;

.field public final Z:Lax/bd/l;

.field public final n0:Lax/bd/k2;

.field public final o0:Lax/bd/w1;

.field public final p0:Lax/bd/z2;

.field public final q:Landroid/content/Context;

.field public final q0:Lax/bd/x7;

.field public final r0:Lax/bd/j9;

.field public final s0:Lax/bd/p1;

.field public final t0:Lax/nc/c;

.field public final u0:Lax/bd/q6;

.field public final v0:Lax/bd/z5;

.field public final w0:Lax/bd/v0;

.field public final x0:Lax/bd/e6;

.field public final y0:Ljava/lang/String;

.field public z0:Lax/bd/o1;


# direct methods
.method public constructor <init>(Lax/bd/r4;)V
    .locals 11

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    iput-boolean v0, p0, Lax/bd/d3;->E0:Z

    .line 6
    #@6
    .line 7
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    #@8
    .line 9
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 10
    .line 11
    #@b
    .line 12
    iput-object v1, p0, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    #@d
    .line 14
    iget-object v1, p1, Lax/bd/r4;->a:Landroid/content/Context;

    .line 15
    #@f
    .line 16
    new-instance v2, Lax/a0/c;

    .line 17
    #@11
    .line 18
    const/4 v3, 0x2

    #@12
    .line 19
    invoke-direct {v2, v3}, Lax/a0/c;-><init>(B)V

    .line 20
    .line 21
    #@15
    .line 22
    iput-object v2, p0, Lax/bd/d3;->Y:Lax/a0/c;

    .line 23
    #@17
    .line 24
    sput-object v2, Lax/bd/r0;->q0:Lax/a0/c;

    .line 25
    #@19
    .line 26
    iput-object v1, p0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 27
    #@1b
    .line 28
    iget-boolean v2, p1, Lax/bd/r4;->e:Z

    .line 29
    #@1d
    .line 30
    iput-boolean v2, p0, Lax/bd/d3;->X:Z

    .line 31
    #@1f
    .line 32
    iget-object v2, p1, Lax/bd/r4;->b:Ljava/lang/Boolean;

    .line 33
    #@21
    .line 34
    iput-object v2, p0, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 35
    #@23
    .line 36
    iget-object v2, p1, Lax/bd/r4;->g:Ljava/lang/String;

    .line 37
    #@25
    .line 38
    iput-object v2, p0, Lax/bd/d3;->y0:Ljava/lang/String;

    .line 39
    #@27
    .line 40
    const/4 v2, 0x1

    #@28
    .line 41
    iput-boolean v2, p0, Lax/bd/d3;->I0:Z

    .line 42
    #@2a
    .line 43
    sget-object v3, Lax/xc/r7;->g:Lax/xc/w6;

    .line 44
    #@2c
    .line 45
    if-nez v3, :cond_5

    .line 46
    #@2e
    .line 47
    sget-object v3, Lax/xc/r7;->f:Ljava/lang/Object;

    .line 48
    #@30
    .line 49
    monitor-enter v3

    #@31
    .line 50
    :try_start_0
    sget-object v4, Lax/xc/r7;->g:Lax/xc/w6;

    .line 51
    #@33
    .line 52
    if-nez v4, :cond_4

    .line 53
    #@35
    .line 54
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@36
    .line 55
    :try_start_1
    sget-object v4, Lax/xc/r7;->g:Lax/xc/w6;

    .line 56
    #@38
    .line 57
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v5

    #@3c
    .line 61
    if-eqz v5, :cond_0

    .line 62
    #@3e
    .line 63
    goto :goto_0

    #@3f
    .line 64
    :cond_0
    move-object v5, v1

    #@40
    .line 65
    :goto_0
    if-eqz v4, :cond_1

    .line 66
    #@42
    .line 67
    iget-object v6, v4, Lax/xc/w6;->a:Landroid/content/Context;

    .line 68
    #@44
    .line 69
    if-eq v6, v5, :cond_3

    .line 70
    #@46
    .line 71
    goto :goto_1

    #@47
    .line 72
    :catchall_0
    move-exception p1

    #@48
    .line 73
    goto :goto_2

    #@49
    .line 74
    :cond_1
    :goto_1
    if-eqz v4, :cond_2

    .line 75
    #@4b
    .line 76
    invoke-static {}, Lax/xc/y6;->d()V

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-static {}, Lax/xc/t7;->c()V

    .line 80
    .line 81
    #@51
    .line 82
    invoke-static {}, Lax/xc/d7;->d()V

    .line 83
    .line 84
    #@54
    .line 85
    :cond_2
    new-instance v4, Lax/xc/q7;

    .line 86
    #@56
    .line 87
    invoke-direct {v4, v5}, Lax/xc/q7;-><init>(Landroid/content/Context;)V

    .line 88
    .line 89
    #@59
    .line 90
    invoke-static {v4}, Lax/mf/v;->a(Lax/mf/u;)Lax/mf/u;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v4

    #@5d
    .line 94
    new-instance v6, Lax/xc/w6;

    .line 95
    #@5f
    .line 96
    invoke-direct {v6, v5, v4}, Lax/xc/w6;-><init>(Landroid/content/Context;Lax/mf/u;)V

    .line 97
    .line 98
    #@62
    .line 99
    sput-object v6, Lax/xc/r7;->g:Lax/xc/w6;

    .line 100
    #@64
    .line 101
    sget-object v4, Lax/xc/r7;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 102
    #@66
    .line 103
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 104
    .line 105
    #@69
    .line 106
    :cond_3
    monitor-exit v3

    #@6a
    .line 107
    goto :goto_3

    #@6b
    .line 108
    :goto_2
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@6c
    .line 109
    :try_start_2
    throw p1

    #@6d
    .line 110
    :catchall_1
    move-exception p1

    #@6e
    .line 111
    goto :goto_4

    #@6f
    .line 112
    :cond_4
    :goto_3
    monitor-exit v3

    #@70
    .line 113
    goto :goto_5

    #@71
    .line 114
    :goto_4
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    #@72
    .line 115
    throw p1

    #@73
    .line 116
    :cond_5
    :goto_5
    sget-object v3, Lax/nc/c;->a:Lax/nc/c;

    .line 117
    #@75
    .line 118
    iput-object v3, p0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 119
    #@77
    .line 120
    iget-object v3, p1, Lax/bd/r4;->f:Ljava/lang/Long;

    .line 121
    #@79
    .line 122
    if-eqz v3, :cond_6

    .line 123
    #@7b
    .line 124
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-wide v3

    #@7f
    .line 128
    goto :goto_6

    #@80
    .line 129
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 130
    .line 131
    #@83
    .line 132
    move-result-wide v3

    #@84
    .line 133
    :goto_6
    iput-wide v3, p0, Lax/bd/d3;->M0:J

    .line 134
    #@86
    .line 135
    new-instance v3, Lax/bd/l;

    .line 136
    #@88
    .line 137
    invoke-direct {v3, p0}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 138
    .line 139
    #@8b
    .line 140
    sget-object v4, Lax/bd/j;->X:Lax/bd/j;

    .line 141
    #@8d
    .line 142
    iput-object v4, v3, Lax/bd/l;->Z:Lax/bd/k;

    .line 143
    #@8f
    .line 144
    iput-object v3, p0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 145
    #@91
    .line 146
    new-instance v3, Lax/bd/k2;

    .line 147
    #@93
    .line 148
    invoke-direct {v3, p0}, Lax/bd/k2;-><init>(Lax/bd/d3;)V

    .line 149
    .line 150
    #@96
    .line 151
    invoke-virtual {v3}, Lax/bd/g4;->l()V

    .line 152
    .line 153
    #@99
    .line 154
    iput-object v3, p0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 155
    #@9b
    .line 156
    new-instance v3, Lax/bd/w1;

    .line 157
    #@9d
    .line 158
    invoke-direct {v3, p0}, Lax/bd/w1;-><init>(Lax/bd/d3;)V

    .line 159
    .line 160
    #@a0
    .line 161
    invoke-virtual {v3}, Lax/bd/g4;->l()V

    .line 162
    .line 163
    #@a3
    .line 164
    iput-object v3, p0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 165
    #@a5
    .line 166
    new-instance v4, Lax/bd/j9;

    .line 167
    #@a7
    .line 168
    invoke-direct {v4, p0}, Lax/bd/j9;-><init>(Lax/bd/d3;)V

    .line 169
    .line 170
    #@aa
    .line 171
    invoke-virtual {v4}, Lax/bd/g4;->l()V

    .line 172
    .line 173
    #@ad
    .line 174
    iput-object v4, p0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 175
    #@af
    .line 176
    new-instance v4, Lax/bd/q4;

    .line 177
    #@b1
    .line 178
    invoke-direct {v4, p1, p0}, Lax/bd/q4;-><init>(Lax/bd/r4;Lax/bd/d3;)V

    .line 179
    .line 180
    #@b4
    .line 181
    new-instance v5, Lax/bd/p1;

    .line 182
    #@b6
    .line 183
    invoke-direct {v5, v4}, Lax/bd/p1;-><init>(Lax/bd/q4;)V

    .line 184
    .line 185
    #@b9
    .line 186
    iput-object v5, p0, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 187
    #@bb
    .line 188
    new-instance v4, Lax/bd/v0;

    .line 189
    #@bd
    .line 190
    invoke-direct {v4, p0}, Lax/bd/v0;-><init>(Lax/bd/d3;)V

    .line 191
    .line 192
    #@c0
    .line 193
    iput-object v4, p0, Lax/bd/d3;->w0:Lax/bd/v0;

    .line 194
    #@c2
    .line 195
    new-instance v4, Lax/bd/q6;

    .line 196
    #@c4
    .line 197
    invoke-direct {v4, p0}, Lax/bd/q6;-><init>(Lax/bd/d3;)V

    .line 198
    .line 199
    #@c7
    .line 200
    invoke-virtual {v4}, Lax/bd/d1;->k()V

    .line 201
    .line 202
    #@ca
    .line 203
    iput-object v4, p0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 204
    #@cc
    .line 205
    new-instance v4, Lax/bd/z5;

    .line 206
    #@ce
    .line 207
    invoke-direct {v4, p0}, Lax/bd/z5;-><init>(Lax/bd/d3;)V

    .line 208
    .line 209
    #@d1
    .line 210
    invoke-virtual {v4}, Lax/bd/d1;->k()V

    .line 211
    .line 212
    #@d4
    .line 213
    iput-object v4, p0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 214
    #@d6
    .line 215
    new-instance v5, Lax/bd/x7;

    .line 216
    #@d8
    .line 217
    invoke-direct {v5, p0}, Lax/bd/x7;-><init>(Lax/bd/d3;)V

    .line 218
    .line 219
    #@db
    .line 220
    invoke-virtual {v5}, Lax/bd/d1;->k()V

    .line 221
    .line 222
    #@de
    .line 223
    iput-object v5, p0, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 224
    #@e0
    .line 225
    new-instance v5, Lax/bd/e6;

    .line 226
    #@e2
    .line 227
    invoke-direct {v5, p0}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 228
    .line 229
    #@e5
    .line 230
    iget-object v6, v5, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 231
    #@e7
    .line 232
    check-cast v6, Lax/bd/d3;

    .line 233
    #@e9
    .line 234
    iget v7, v6, Lax/bd/d3;->J0:I

    .line 235
    #@eb
    .line 236
    add-int/2addr v7, v2

    #@ec
    .line 237
    iput v7, v6, Lax/bd/d3;->J0:I

    .line 238
    #@ee
    .line 239
    invoke-virtual {v5}, Lax/bd/g4;->l()V

    .line 240
    .line 241
    #@f1
    .line 242
    iput-object v5, p0, Lax/bd/d3;->x0:Lax/bd/e6;

    .line 243
    #@f3
    .line 244
    new-instance v5, Lax/bd/z2;

    .line 245
    #@f5
    .line 246
    invoke-direct {v5, p0}, Lax/bd/z2;-><init>(Lax/bd/d3;)V

    .line 247
    .line 248
    #@f8
    .line 249
    invoke-virtual {v5}, Lax/bd/g4;->l()V

    .line 250
    .line 251
    #@fb
    .line 252
    iput-object v5, p0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 253
    #@fd
    .line 254
    iget-object v6, p1, Lax/bd/r4;->d:Lax/xc/r1;

    .line 255
    #@ff
    .line 256
    if-eqz v6, :cond_7

    .line 257
    #@101
    .line 258
    iget-wide v6, v6, Lax/xc/r1;->X:J

    .line 259
    #@103
    .line 260
    const-wide/16 v8, 0x0

    .line 261
    #@105
    .line 262
    cmp-long v10, v6, v8

    .line 263
    #@107
    .line 264
    if-eqz v10, :cond_7

    .line 265
    #@109
    .line 266
    const/4 v2, 0x0

    #@10a
    .line 267
    :cond_7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 268
    .line 269
    #@10d
    .line 270
    move-result-object v1

    #@10e
    .line 271
    instance-of v1, v1, Landroid/app/Application;

    .line 272
    #@110
    .line 273
    if-eqz v1, :cond_9

    .line 274
    #@112
    .line 275
    invoke-static {v4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 276
    .line 277
    #@115
    .line 278
    iget-object v1, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 279
    #@117
    .line 280
    check-cast v1, Lax/bd/d3;

    .line 281
    #@119
    .line 282
    iget-object v1, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 283
    #@11b
    .line 284
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 285
    .line 286
    #@11e
    .line 287
    move-result-object v1

    #@11f
    .line 288
    instance-of v1, v1, Landroid/app/Application;

    .line 289
    #@121
    .line 290
    if-eqz v1, :cond_a

    .line 291
    #@123
    .line 292
    iget-object v1, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 293
    #@125
    .line 294
    check-cast v1, Lax/bd/d3;

    .line 295
    #@127
    .line 296
    iget-object v1, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 297
    #@129
    .line 298
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 299
    .line 300
    #@12c
    .line 301
    move-result-object v1

    #@12d
    .line 302
    check-cast v1, Landroid/app/Application;

    .line 303
    #@12f
    .line 304
    iget-object v3, v4, Lax/bd/z5;->Y:Lax/bd/p5;

    .line 305
    #@131
    .line 306
    if-nez v3, :cond_8

    .line 307
    #@133
    .line 308
    new-instance v3, Lax/bd/p5;

    .line 309
    #@135
    .line 310
    invoke-direct {v3, v4}, Lax/bd/p5;-><init>(Lax/bd/z5;)V

    .line 311
    .line 312
    #@138
    .line 313
    iput-object v3, v4, Lax/bd/z5;->Y:Lax/bd/p5;

    .line 314
    #@13a
    .line 315
    :cond_8
    if-eqz v2, :cond_a

    .line 316
    #@13c
    .line 317
    invoke-virtual {v1, v3}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 318
    .line 319
    #@13f
    .line 320
    iget-object v2, v4, Lax/bd/z5;->Y:Lax/bd/p5;

    .line 321
    #@141
    .line 322
    invoke-virtual {v1, v2}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 323
    .line 324
    #@144
    .line 325
    iget-object v1, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 326
    #@146
    .line 327
    check-cast v1, Lax/bd/d3;

    .line 328
    #@148
    .line 329
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 330
    #@14a
    .line 331
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 332
    .line 333
    #@14d
    .line 334
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 335
    #@14f
    .line 336
    const-string v2, "Registered activity lifecycle callback"

    .line 337
    #@151
    .line 338
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 339
    .line 340
    #@154
    .line 341
    goto :goto_7

    #@155
    .line 342
    :cond_9
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 343
    .line 344
    #@158
    .line 345
    iget-object v1, v3, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 346
    #@15a
    .line 347
    const-string v2, "Application context is not an Application"

    .line 348
    #@15c
    .line 349
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 350
    .line 351
    #@15f
    .line 352
    :cond_a
    :goto_7
    new-instance v1, Lax/bd/a3;

    .line 353
    #@161
    .line 354
    invoke-direct {v1, p0, p1, v0}, Lax/bd/a3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 355
    .line 356
    #@164
    .line 357
    invoke-virtual {v5, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 358
    .line 359
    #@167
    .line 360
    return-void
.end method

.method public static final j(Lax/bd/x0;)V
    .locals 0

    #@0
    .line 1
    if-eqz p0, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    const-string p0, "Component not created"

    .line 5
    #@5
    .line 6
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public static final k(Lax/bd/f4;)V
    .locals 0

    #@0
    .line 1
    if-eqz p0, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    const-string p0, "Component not created"

    .line 5
    #@5
    .line 6
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public static final l(Lax/bd/d1;)V
    .locals 1

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    iget-boolean v0, p0, Lax/bd/d1;->X:Z

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    return-void

    #@7
    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0

    #@b
    .line 12
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p0

    #@f
    .line 16
    const-string v0, "Component not initialized: "

    .line 17
    #@11
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p0

    #@15
    .line 22
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :cond_1
    const-string p0, "Component not created"

    .line 27
    #@1b
    .line 28
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 29
    .line 30
    #@1e
    .line 31
    return-void
.end method

.method public static final m(Lax/bd/g4;)V
    .locals 1

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    iget-boolean v0, p0, Lax/bd/g4;->X:Z

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    return-void

    #@7
    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0

    #@b
    .line 12
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p0

    #@f
    .line 16
    const-string v0, "Component not initialized: "

    .line 17
    #@11
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p0

    #@15
    .line 22
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :cond_1
    const-string p0, "Component not created"

    .line 27
    #@1b
    .line 28
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 29
    .line 30
    #@1e
    .line 31
    return-void
.end method

.method public static r(Landroid/content/Context;Lax/xc/r1;Ljava/lang/Long;)Lax/bd/d3;
    .locals 8

    #@0
    .line 1
    if-eqz p1, :cond_0

    .line 2
    #@2
    .line 3
    iget-object v6, p1, Lax/xc/r1;->Z:Landroid/os/Bundle;

    .line 4
    #@4
    .line 5
    iget-boolean v5, p1, Lax/xc/r1;->Y:Z

    .line 6
    #@6
    .line 7
    iget-wide v3, p1, Lax/xc/r1;->X:J

    .line 8
    #@8
    .line 9
    iget-wide v1, p1, Lax/xc/r1;->q:J

    .line 10
    #@a
    .line 11
    new-instance v0, Lax/xc/r1;

    .line 12
    #@c
    .line 13
    const/4 v7, 0x0

    #@d
    .line 14
    invoke-direct/range {v0 .. v7}, Lax/xc/r1;-><init>(JJZLandroid/os/Bundle;Ljava/lang/String;)V

    .line 15
    .line 16
    #@10
    .line 17
    move-object p1, v0

    #@11
    .line 18
    :cond_0
    invoke-static {p0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 26
    .line 27
    #@1b
    .line 28
    sget-object v0, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 29
    #@1d
    .line 30
    if-nez v0, :cond_2

    .line 31
    #@1f
    .line 32
    const-class v1, Lax/bd/d3;

    .line 33
    #@21
    .line 34
    monitor-enter v1

    #@22
    .line 35
    :try_start_0
    sget-object v0, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 36
    #@24
    .line 37
    if-nez v0, :cond_1

    .line 38
    #@26
    .line 39
    new-instance v0, Lax/bd/r4;

    .line 40
    #@28
    .line 41
    invoke-direct {v0, p0, p1, p2}, Lax/bd/r4;-><init>(Landroid/content/Context;Lax/xc/r1;Ljava/lang/Long;)V

    .line 42
    .line 43
    #@2b
    .line 44
    new-instance p0, Lax/bd/d3;

    .line 45
    #@2d
    .line 46
    invoke-direct {p0, v0}, Lax/bd/d3;-><init>(Lax/bd/r4;)V

    .line 47
    .line 48
    #@30
    .line 49
    sput-object p0, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 50
    #@32
    .line 51
    goto :goto_0

    #@33
    .line 52
    :catchall_0
    move-exception v0

    #@34
    .line 53
    move-object p0, v0

    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :cond_1
    :goto_0
    monitor-exit v1

    #@37
    .line 56
    goto :goto_2

    #@38
    .line 57
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@39
    .line 58
    throw p0

    #@3a
    .line 59
    :cond_2
    if-eqz p1, :cond_3

    .line 60
    #@3c
    .line 61
    iget-object p0, p1, Lax/xc/r1;->Z:Landroid/os/Bundle;

    .line 62
    #@3e
    .line 63
    if-eqz p0, :cond_3

    .line 64
    #@40
    .line 65
    const-string p1, "dataCollectionDefaultEnabled"

    .line 66
    #@42
    .line 67
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 68
    .line 69
    #@45
    .line 70
    move-result p1

    #@46
    .line 71
    if-eqz p1, :cond_3

    .line 72
    #@48
    .line 73
    sget-object p1, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 74
    #@4a
    .line 75
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 76
    .line 77
    #@4d
    .line 78
    sget-object p1, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 79
    #@4f
    .line 80
    const-string p2, "dataCollectionDefaultEnabled"

    .line 81
    #@51
    .line 82
    invoke-virtual {p0, p2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 83
    .line 84
    #@54
    .line 85
    move-result p0

    #@55
    .line 86
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object p0

    #@59
    .line 90
    iput-object p0, p1, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 91
    #@5b
    .line 92
    :cond_3
    :goto_2
    sget-object p0, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 93
    #@5d
    .line 94
    invoke-static {p0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 95
    .line 96
    #@60
    .line 97
    sget-object p0, Lax/bd/d3;->N0:Lax/bd/d3;

    .line 98
    #@62
    .line 99
    return-object p0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/d3;->e()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-nez v0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    return v0

    #@8
    .line 9
    :cond_0
    const/4 v0, 0x0

    #@9
    .line 10
    return v0
.end method

.method public final b()Lax/bd/w1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-object v0
.end method

.method public final c()Lax/bd/z2;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-object v0
.end method

.method public final d()Lax/a0/c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->Y:Lax/a0/c;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v1, p0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 10
    #@a
    .line 11
    invoke-virtual {v1}, Lax/bd/l;->v()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v2

    #@e
    .line 15
    const/4 v3, 0x1

    #@f
    .line 16
    if-nez v2, :cond_8

    .line 17
    #@11
    .line 18
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 22
    .line 23
    #@17
    .line 24
    iget-boolean v0, p0, Lax/bd/d3;->I0:Z

    .line 25
    #@19
    .line 26
    if-eqz v0, :cond_7

    .line 27
    #@1b
    .line 28
    iget-object v0, p0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 29
    #@1d
    .line 30
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v2

    #@27
    .line 40
    const-string v4, "measurement_enabled"

    .line 41
    #@29
    .line 42
    invoke-interface {v2, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 43
    .line 44
    #@2c
    .line 45
    move-result v2

    #@2d
    .line 46
    if-eqz v2, :cond_0

    .line 47
    #@2f
    .line 48
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v0

    #@33
    .line 52
    invoke-interface {v0, v4, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 53
    .line 54
    #@36
    .line 55
    move-result v0

    #@37
    .line 56
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v0

    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :cond_0
    const/4 v0, 0x0

    #@3d
    .line 62
    :goto_0
    if-eqz v0, :cond_2

    .line 63
    #@3f
    .line 64
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    #@42
    .line 67
    move-result v0

    #@43
    .line 68
    if-eqz v0, :cond_1

    .line 69
    #@45
    .line 70
    goto :goto_1

    #@46
    .line 71
    :cond_1
    const/4 v0, 0x3

    #@47
    .line 72
    return v0

    #@48
    .line 73
    :cond_2
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 74
    #@4a
    .line 75
    check-cast v0, Lax/bd/d3;

    .line 76
    #@4c
    .line 77
    iget-object v0, v0, Lax/bd/d3;->Y:Lax/a0/c;

    .line 78
    #@4e
    .line 79
    const-string v0, "firebase_analytics_collection_enabled"

    .line 80
    #@50
    .line 81
    invoke-virtual {v1, v0}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v0

    #@54
    .line 85
    if-eqz v0, :cond_4

    .line 86
    #@56
    .line 87
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 88
    .line 89
    #@59
    .line 90
    move-result v0

    #@5a
    .line 91
    if-eqz v0, :cond_3

    .line 92
    #@5c
    .line 93
    goto :goto_1

    #@5d
    .line 94
    :cond_3
    const/4 v0, 0x4

    #@5e
    .line 95
    return v0

    #@5f
    .line 96
    :cond_4
    iget-object v0, p0, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 97
    #@61
    .line 98
    if-eqz v0, :cond_6

    .line 99
    #@63
    .line 100
    iget-object v0, p0, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 101
    #@65
    .line 102
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    #@68
    .line 105
    move-result v0

    #@69
    .line 106
    if-eqz v0, :cond_5

    .line 107
    #@6b
    .line 108
    goto :goto_1

    #@6c
    .line 109
    :cond_5
    const/4 v0, 0x7

    #@6d
    .line 110
    return v0

    #@6e
    .line 111
    :cond_6
    :goto_1
    const/4 v0, 0x0

    #@6f
    .line 112
    return v0

    #@70
    .line 113
    :cond_7
    const/16 v0, 0x8

    .line 114
    #@72
    .line 115
    return v0

    #@73
    .line 116
    :cond_8
    return v3
.end method

.method public final f()Landroid/content/Context;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public final g()Lax/nc/c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 8

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/d3;->E0:Z

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_4

    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 12
    .line 13
    #@d
    .line 14
    iget-object v0, p0, Lax/bd/d3;->F0:Ljava/lang/Boolean;

    .line 15
    #@f
    .line 16
    iget-object v2, p0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 17
    #@11
    .line 18
    if-eqz v0, :cond_0

    .line 19
    #@13
    .line 20
    iget-wide v3, p0, Lax/bd/d3;->G0:J

    .line 21
    #@15
    .line 22
    const-wide/16 v5, 0x0

    .line 23
    #@17
    .line 24
    cmp-long v7, v3, v5

    .line 25
    #@19
    .line 26
    if-eqz v7, :cond_0

    .line 27
    #@1b
    .line 28
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v0

    #@1f
    .line 32
    if-nez v0, :cond_3

    .line 33
    #@21
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    #@24
    .line 37
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 38
    .line 39
    #@27
    .line 40
    move-result-wide v3

    #@28
    .line 41
    iget-wide v5, p0, Lax/bd/d3;->G0:J

    .line 42
    #@2a
    .line 43
    sub-long/2addr v3, v5

    #@2b
    .line 44
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-wide v3

    #@2f
    .line 48
    const-wide/16 v5, 0x3e8

    .line 49
    #@31
    .line 50
    cmp-long v0, v3, v5

    .line 51
    #@33
    .line 52
    if-lez v0, :cond_3

    .line 53
    #@35
    .line 54
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    #@38
    .line 57
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-wide v2

    #@3c
    .line 61
    iput-wide v2, p0, Lax/bd/d3;->G0:J

    .line 62
    #@3e
    .line 63
    iget-object v0, p0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 64
    #@40
    .line 65
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 66
    .line 67
    #@43
    .line 68
    const-string v2, "android.permission.INTERNET"

    .line 69
    #@45
    .line 70
    invoke-virtual {v0, v2}, Lax/bd/j9;->H(Ljava/lang/String;)Z

    .line 71
    .line 72
    #@48
    .line 73
    move-result v2

    #@49
    .line 74
    if-eqz v2, :cond_2

    .line 75
    #@4b
    .line 76
    const-string v2, "android.permission.ACCESS_NETWORK_STATE"

    .line 77
    #@4d
    .line 78
    invoke-virtual {v0, v2}, Lax/bd/j9;->H(Ljava/lang/String;)Z

    .line 79
    .line 80
    #@50
    .line 81
    move-result v2

    #@51
    .line 82
    if-eqz v2, :cond_2

    .line 83
    #@53
    .line 84
    iget-object v2, p0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 85
    #@55
    .line 86
    invoke-static {v2}, Lax/oc/c;->a(Landroid/content/Context;)Lax/oc/b;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v3

    #@59
    .line 90
    invoke-virtual {v3}, Lax/oc/b;->c()Z

    .line 91
    .line 92
    #@5c
    .line 93
    move-result v3

    #@5d
    .line 94
    const/4 v4, 0x1

    #@5e
    .line 95
    if-nez v3, :cond_1

    .line 96
    #@60
    .line 97
    iget-object v3, p0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 98
    #@62
    .line 99
    invoke-virtual {v3}, Lax/bd/l;->l()Z

    .line 100
    .line 101
    #@65
    .line 102
    move-result v3

    #@66
    .line 103
    if-nez v3, :cond_1

    .line 104
    #@68
    .line 105
    invoke-static {v2}, Lax/bd/j9;->a0(Landroid/content/Context;)Z

    .line 106
    .line 107
    #@6b
    .line 108
    move-result v3

    #@6c
    .line 109
    if-eqz v3, :cond_2

    .line 110
    #@6e
    .line 111
    invoke-static {v2}, Lax/bd/j9;->B(Landroid/content/Context;)Z

    .line 112
    .line 113
    #@71
    .line 114
    move-result v2

    #@72
    .line 115
    if-eqz v2, :cond_2

    .line 116
    #@74
    .line 117
    :cond_1
    const/4 v1, 0x1

    #@75
    .line 118
    :cond_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    #@78
    .line 121
    move-result-object v2

    #@79
    .line 122
    iput-object v2, p0, Lax/bd/d3;->F0:Ljava/lang/Boolean;

    .line 123
    #@7b
    .line 124
    if-eqz v1, :cond_3

    .line 125
    #@7d
    .line 126
    invoke-virtual {p0}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 127
    .line 128
    #@80
    .line 129
    move-result-object v1

    #@81
    .line 130
    invoke-virtual {v1}, Lax/bd/l1;->p()Ljava/lang/String;

    .line 131
    .line 132
    #@84
    .line 133
    move-result-object v1

    #@85
    .line 134
    invoke-virtual {v0, v1}, Lax/bd/j9;->m(Ljava/lang/String;)Z

    .line 135
    .line 136
    #@88
    .line 137
    move-result v0

    #@89
    .line 138
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-object v0

    #@8d
    .line 142
    iput-object v0, p0, Lax/bd/d3;->F0:Ljava/lang/Boolean;

    .line 143
    #@8f
    .line 144
    :cond_3
    iget-object v0, p0, Lax/bd/d3;->F0:Ljava/lang/Boolean;

    .line 145
    #@91
    .line 146
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 147
    .line 148
    #@94
    .line 149
    move-result v0

    #@95
    .line 150
    return v0

    #@96
    .line 151
    :cond_4
    const-string v0, "AppMeasurement is not initialized"

    .line 152
    #@98
    .line 153
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 154
    .line 155
    #@9b
    .line 156
    return v1
.end method

.method public final i(ILjava/lang/Throwable;[B)V
    .locals 19

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    move/from16 v0, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v2, p2

    .line 6
    #@6
    .line 7
    move-object/from16 v3, p3

    .line 8
    #@8
    .line 9
    const-string v4, "timestamp"

    .line 10
    #@a
    .line 11
    const-string v5, "gad_source"

    .line 12
    #@c
    .line 13
    const-string v6, "gbraid"

    .line 14
    #@e
    .line 15
    const-string v7, "gclid"

    .line 16
    #@10
    .line 17
    const-string v8, "deeplink"

    .line 18
    #@12
    .line 19
    const-string v9, ""

    .line 20
    #@14
    .line 21
    const/16 v10, 0xc8

    .line 22
    #@16
    .line 23
    iget-object v11, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 24
    #@18
    .line 25
    if-eq v0, v10, :cond_1

    .line 26
    #@1a
    .line 27
    const/16 v10, 0xcc

    .line 28
    #@1c
    .line 29
    if-eq v0, v10, :cond_1

    .line 30
    #@1e
    .line 31
    const/16 v10, 0x130

    .line 32
    #@20
    .line 33
    if-ne v0, v10, :cond_0

    .line 34
    #@22
    .line 35
    const/16 v0, 0x130

    .line 36
    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :cond_0
    move-object v3, v11

    #@26
    .line 39
    goto/16 :goto_6

    .line 40
    #@28
    .line 41
    :cond_1
    :goto_0
    if-nez v2, :cond_0

    .line 42
    #@2a
    .line 43
    iget-object v0, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 44
    #@2c
    .line 45
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v0, v0, Lax/bd/k2;->C0:Lax/bd/f2;

    .line 49
    #@31
    .line 50
    const/4 v2, 0x1

    #@32
    .line 51
    invoke-virtual {v0, v2}, Lax/bd/f2;->b(Z)V

    .line 52
    .line 53
    #@35
    .line 54
    if-eqz v3, :cond_2

    .line 55
    #@37
    .line 56
    array-length v0, v3

    #@38
    .line 57
    if-nez v0, :cond_3

    .line 58
    #@3a
    .line 59
    :cond_2
    move-object v3, v11

    #@3b
    .line 60
    goto/16 :goto_5

    .line 61
    #@3d
    .line 62
    :cond_3
    new-instance v0, Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    invoke-direct {v0, v3}, Ljava/lang/String;-><init>([B)V

    .line 65
    .line 66
    #@42
    .line 67
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 68
    #@44
    .line 69
    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    #@47
    .line 72
    invoke-virtual {v3, v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v0

    #@4b
    .line 76
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    #@4e
    .line 79
    move-result v10

    #@4f
    .line 80
    if-eqz v10, :cond_4

    .line 81
    #@51
    .line 82
    invoke-static {v11}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 83
    .line 84
    #@54
    .line 85
    iget-object v0, v11, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 86
    #@56
    .line 87
    const-string v2, "Deferred Deep Link is empty."

    .line 88
    #@58
    .line 89
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 90
    .line 91
    #@5b
    .line 92
    return-void

    #@5c
    .line 93
    :catch_0
    move-exception v0

    #@5d
    .line 94
    move-object v3, v11

    #@5e
    .line 95
    goto/16 :goto_4

    .line 96
    #@60
    .line 97
    :cond_4
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object v10

    #@64
    .line 101
    invoke-virtual {v3, v6, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v12

    #@68
    .line 105
    invoke-virtual {v3, v5, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v9

    #@6c
    .line 109
    const-wide/16 v13, 0x0

    .line 110
    #@6e
    .line 111
    invoke-virtual {v3, v4, v13, v14}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 112
    .line 113
    #@71
    .line 114
    move-result-wide v13

    #@72
    .line 115
    new-instance v3, Landroid/os/Bundle;

    .line 116
    #@74
    .line 117
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 118
    .line 119
    #@77
    .line 120
    iget-object v15, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 121
    #@79
    .line 122
    invoke-static {v15}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 123
    .line 124
    #@7c
    .line 125
    iget-object v2, v15, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 126
    #@7e
    .line 127
    check-cast v2, Lax/bd/d3;

    .line 128
    #@80
    .line 129
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    #@83
    .line 132
    move-result v16

    #@84
    .line 133
    if-eqz v16, :cond_5

    .line 134
    #@86
    .line 135
    move-object/from16 v16, v11

    .line 136
    #@88
    .line 137
    goto/16 :goto_3

    .line 138
    #@8a
    .line 139
    :cond_5
    move-wide/from16 p2, v13

    .line 140
    #@8c
    .line 141
    iget-object v13, v2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 142
    #@8e
    .line 143
    invoke-virtual {v13}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 144
    .line 145
    #@91
    .line 146
    move-result-object v14
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    #@92
    .line 147
    move-object/from16 v16, v11

    .line 148
    #@94
    .line 149
    :try_start_1
    new-instance v11, Landroid/content/Intent;

    .line 150
    #@96
    .line 151
    move-object/from16 v17, v15

    .line 152
    #@98
    .line 153
    const-string v15, "android.intent.action.VIEW"

    .line 154
    #@9a
    .line 155
    move-object/from16 v18, v2

    .line 156
    #@9c
    .line 157
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 158
    .line 159
    #@9f
    .line 160
    move-result-object v2

    #@a0
    .line 161
    invoke-direct {v11, v15, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 162
    .line 163
    #@a3
    .line 164
    const/4 v2, 0x0

    #@a4
    .line 165
    invoke-virtual {v14, v11, v2}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 166
    .line 167
    #@a7
    .line 168
    move-result-object v11

    #@a8
    .line 169
    if-eqz v11, :cond_b

    .line 170
    #@aa
    .line 171
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 172
    .line 173
    #@ad
    .line 174
    move-result v11

    #@ae
    .line 175
    if-nez v11, :cond_b

    .line 176
    #@b0
    .line 177
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 178
    .line 179
    #@b3
    .line 180
    move-result v11

    #@b4
    .line 181
    if-nez v11, :cond_6

    .line 182
    #@b6
    .line 183
    invoke-virtual {v3, v6, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    #@b9
    .line 186
    goto :goto_1

    #@ba
    .line 187
    :catch_1
    move-exception v0

    #@bb
    .line 188
    move-object/from16 v3, v16

    .line 189
    #@bd
    .line 190
    goto/16 :goto_4

    .line 191
    #@bf
    .line 192
    :cond_6
    :goto_1
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    #@c2
    .line 195
    move-result v6

    #@c3
    .line 196
    if-nez v6, :cond_7

    .line 197
    #@c5
    .line 198
    invoke-virtual {v3, v5, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 199
    .line 200
    #@c8
    .line 201
    :cond_7
    invoke-virtual {v3, v7, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    #@cb
    .line 204
    const-string v5, "_cis"

    .line 205
    #@cd
    .line 206
    const-string v6, "ddp"

    .line 207
    #@cf
    .line 208
    invoke-virtual {v3, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    #@d2
    .line 211
    iget-object v5, v1, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 212
    #@d4
    .line 213
    const-string v6, "auto"

    .line 214
    #@d6
    .line 215
    const-string v7, "_cmp"

    .line 216
    #@d8
    .line 217
    invoke-virtual {v5, v6, v7, v3}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 218
    .line 219
    #@db
    .line 220
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 221
    .line 222
    #@de
    .line 223
    move-result v3
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    #@df
    .line 224
    if-eqz v3, :cond_8

    .line 225
    #@e1
    .line 226
    goto :goto_2

    #@e2
    .line 227
    :cond_8
    :try_start_2
    const-string v3, "google.analytics.deferred.deeplink.prefs"

    .line 228
    #@e4
    .line 229
    invoke-virtual {v13, v3, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 230
    .line 231
    #@e7
    .line 232
    move-result-object v2

    #@e8
    .line 233
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 234
    .line 235
    #@eb
    .line 236
    move-result-object v2

    #@ec
    .line 237
    invoke-interface {v2, v8, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 238
    .line 239
    #@ef
    .line 240
    invoke-static/range {p2 .. p3}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 241
    .line 242
    #@f2
    .line 243
    move-result-wide v5

    #@f3
    .line 244
    invoke-interface {v2, v4, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 245
    .line 246
    #@f6
    .line 247
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 248
    .line 249
    #@f9
    .line 250
    move-result v0
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    #@fa
    .line 251
    if-eqz v0, :cond_a

    .line 252
    #@fc
    .line 253
    :try_start_3
    new-instance v0, Landroid/content/Intent;

    .line 254
    #@fe
    .line 255
    const-string v2, "android.google.analytics.action.DEEPLINK_ACTION"

    .line 256
    #@100
    .line 257
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    #@103
    .line 260
    move-object/from16 v2, v18

    .line 261
    #@105
    .line 262
    iget-object v2, v2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 263
    #@107
    .line 264
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 265
    #@109
    .line 266
    const/16 v4, 0x22

    .line 267
    #@10b
    .line 268
    if-ge v3, v4, :cond_9

    .line 269
    #@10d
    .line 270
    invoke-virtual {v2, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 271
    .line 272
    #@110
    .line 273
    return-void

    #@111
    .line 274
    :cond_9
    invoke-static {}, Landroid/app/BroadcastOptions;->makeBasic()Landroid/app/BroadcastOptions;

    .line 275
    .line 276
    #@114
    .line 277
    move-result-object v3

    #@115
    .line 278
    const/4 v4, 0x1

    #@116
    .line 279
    invoke-virtual {v3, v4}, Landroid/app/BroadcastOptions;->setShareIdentityEnabled(Z)Landroid/app/BroadcastOptions;

    .line 280
    .line 281
    #@119
    .line 282
    move-result-object v3

    #@11a
    .line 283
    invoke-virtual {v3}, Landroid/app/BroadcastOptions;->toBundle()Landroid/os/Bundle;

    .line 284
    .line 285
    #@11d
    .line 286
    move-result-object v3

    #@11e
    .line 287
    const/4 v4, 0x0

    #@11f
    .line 288
    invoke-virtual {v2, v0, v4, v3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 289
    .line 290
    #@122
    .line 291
    return-void

    #@123
    .line 292
    :catch_2
    move-exception v0

    #@124
    .line 293
    move-object/from16 v2, v17

    .line 294
    #@126
    .line 295
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 296
    #@128
    .line 297
    check-cast v2, Lax/bd/d3;

    .line 298
    #@12a
    .line 299
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 300
    #@12c
    .line 301
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 302
    .line 303
    #@12f
    .line 304
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 305
    #@131
    .line 306
    const-string v3, "Failed to persist Deferred Deep Link. exception"

    .line 307
    #@133
    .line 308
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 309
    .line 310
    #@136
    .line 311
    :cond_a
    :goto_2
    return-void

    #@137
    .line 312
    :cond_b
    :goto_3
    invoke-static/range {v16 .. v16}, Lax/bd/d3;->m(Lax/bd/g4;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1

    .line 313
    .line 314
    #@13a
    .line 315
    move-object/from16 v3, v16

    .line 316
    #@13c
    .line 317
    :try_start_4
    iget-object v2, v3, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 318
    #@13e
    .line 319
    const-string v4, "Deferred Deep Link validation failed. gclid, gbraid, deep link"

    .line 320
    #@140
    .line 321
    invoke-virtual {v2, v4, v10, v12, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 322
    .line 323
    #@143
    .line 324
    return-void

    #@144
    .line 325
    :catch_3
    move-exception v0

    #@145
    .line 326
    :goto_4
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 327
    .line 328
    #@148
    .line 329
    iget-object v2, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 330
    #@14a
    .line 331
    const-string v3, "Failed to parse the Deferred Deep Link response. exception"

    .line 332
    #@14c
    .line 333
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 334
    .line 335
    #@14f
    .line 336
    return-void

    #@150
    .line 337
    :goto_5
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 338
    .line 339
    #@153
    .line 340
    iget-object v0, v3, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 341
    #@155
    .line 342
    const-string v2, "Deferred Deep Link response empty."

    .line 343
    #@157
    .line 344
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 345
    .line 346
    #@15a
    .line 347
    return-void

    #@15b
    .line 348
    :goto_6
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 349
    .line 350
    #@15e
    .line 351
    iget-object v3, v3, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 352
    #@160
    .line 353
    const-string v4, "Network Request for Deferred Deep Link failed. response, exception"

    .line 354
    #@162
    .line 355
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    #@165
    .line 358
    move-result-object v0

    #@166
    .line 359
    invoke-virtual {v3, v4, v0, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 360
    .line 361
    #@169
    .line 362
    return-void
.end method

.method public final n()Lax/bd/o1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->z0:Lax/bd/o1;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/d3;->z0:Lax/bd/o1;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method public final o()Lax/bd/k7;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->A0:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/d3;->A0:Lax/bd/k7;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method public final p()Lax/bd/b0;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->B0:Lax/bd/b0;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/d3;->B0:Lax/bd/b0;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method public final q()Lax/bd/l1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d3;->C0:Lax/bd/l1;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/d3;->C0:Lax/bd/l1;

    .line 7
    #@7
    .line 8
    return-object v0
.end method
