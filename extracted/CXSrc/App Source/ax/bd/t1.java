# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 2 methods • 0 annotations • max 15 registers

.class public final Lax/bd/t1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic n0:Ljava/lang/Object;

.field public final synthetic o0:Lax/bd/w1;

.field public final synthetic q:I


# direct methods
.method public constructor <init>(Lax/bd/w1;ILjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput p2, p0, Lax/bd/t1;->q:I

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/t1;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/t1;->Y:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/t1;->Z:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    iput-object p6, p0, Lax/bd/t1;->n0:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/t1;->o0:Lax/bd/w1;

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/t1;->o0:Lax/bd/w1;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v1, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-boolean v2, v1, Lax/bd/g4;->X:Z

    .line 13
    #@d
    .line 14
    if-eqz v2, :cond_c

    .line 15
    #@f
    .line 16
    iget-char v2, v0, Lax/bd/w1;->Y:C

    .line 17
    #@11
    .line 18
    const/4 v3, 0x0

    #@12
    .line 19
    const/4 v4, 0x1

    #@13
    .line 20
    if-nez v2, :cond_5

    .line 21
    #@15
    .line 22
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v2, Lax/bd/d3;

    .line 25
    #@19
    .line 26
    iget-object v2, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 27
    #@1b
    .line 28
    iget-object v5, v2, Lax/bd/l;->n0:Ljava/lang/Boolean;

    .line 29
    #@1d
    .line 30
    if-nez v5, :cond_3

    .line 31
    #@1f
    .line 32
    monitor-enter v2

    #@20
    .line 33
    :try_start_0
    iget-object v5, v2, Lax/bd/l;->n0:Ljava/lang/Boolean;

    .line 34
    #@22
    .line 35
    if-nez v5, :cond_2

    .line 36
    #@24
    .line 37
    iget-object v5, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 38
    #@26
    .line 39
    check-cast v5, Lax/bd/d3;

    .line 40
    #@28
    .line 41
    iget-object v6, v5, Lax/bd/d3;->q:Landroid/content/Context;

    .line 42
    #@2a
    .line 43
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v6

    #@2e
    .line 47
    invoke-static {}, Lax/nc/f;->a()Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v7

    #@32
    .line 51
    if-eqz v6, :cond_1

    .line 52
    #@34
    .line 53
    iget-object v6, v6, Landroid/content/pm/ApplicationInfo;->processName:Ljava/lang/String;

    .line 54
    #@36
    .line 55
    if-eqz v6, :cond_0

    .line 56
    #@38
    .line 57
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v6

    #@3c
    .line 61
    if-eqz v6, :cond_0

    .line 62
    #@3e
    .line 63
    const/4 v6, 0x1

    #@3f
    .line 64
    goto :goto_0

    #@40
    .line 65
    :cond_0
    const/4 v6, 0x0

    #@41
    .line 66
    goto :goto_0

    #@42
    .line 67
    :catchall_0
    move-exception v0

    #@43
    .line 68
    goto :goto_1

    #@44
    .line 69
    :goto_0
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v6

    #@48
    .line 73
    iput-object v6, v2, Lax/bd/l;->n0:Ljava/lang/Boolean;

    .line 74
    #@4a
    .line 75
    :cond_1
    iget-object v6, v2, Lax/bd/l;->n0:Ljava/lang/Boolean;

    .line 76
    #@4c
    .line 77
    if-nez v6, :cond_2

    .line 78
    #@4e
    .line 79
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    #@50
    .line 81
    iput-object v6, v2, Lax/bd/l;->n0:Ljava/lang/Boolean;

    .line 82
    #@52
    .line 83
    iget-object v5, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 84
    #@54
    .line 85
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 86
    .line 87
    #@57
    .line 88
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 89
    #@59
    .line 90
    const-string v6, "My process not in the list of running processes"

    .line 91
    #@5b
    .line 92
    invoke-virtual {v5, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 93
    .line 94
    #@5e
    .line 95
    :cond_2
    monitor-exit v2

    #@5f
    .line 96
    goto :goto_2

    #@60
    .line 97
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@61
    .line 98
    throw v0

    #@62
    .line 99
    :cond_3
    :goto_2
    iget-object v2, v2, Lax/bd/l;->n0:Ljava/lang/Boolean;

    .line 100
    #@64
    .line 101
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    #@67
    .line 104
    move-result v2

    #@68
    .line 105
    if-eqz v2, :cond_4

    .line 106
    #@6a
    .line 107
    const/16 v2, 0x43

    .line 108
    #@6c
    .line 109
    iput-char v2, v0, Lax/bd/w1;->Y:C

    .line 110
    #@6e
    .line 111
    goto :goto_3

    #@6f
    .line 112
    :cond_4
    const/16 v2, 0x63

    .line 113
    #@71
    .line 114
    iput-char v2, v0, Lax/bd/w1;->Y:C

    .line 115
    #@73
    .line 116
    :cond_5
    :goto_3
    iget-wide v5, v0, Lax/bd/w1;->Z:J

    .line 117
    #@75
    .line 118
    const-wide/16 v7, 0x0

    .line 119
    #@77
    .line 120
    cmp-long v2, v5, v7

    .line 121
    #@79
    .line 122
    if-gez v2, :cond_6

    .line 123
    #@7b
    .line 124
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 125
    #@7d
    .line 126
    check-cast v2, Lax/bd/d3;

    .line 127
    #@7f
    .line 128
    iget-object v2, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 129
    #@81
    .line 130
    invoke-virtual {v2}, Lax/bd/l;->n()V

    .line 131
    .line 132
    #@84
    .line 133
    const-wide/32 v5, 0x1fbd0

    .line 134
    .line 135
    #@87
    .line 136
    iput-wide v5, v0, Lax/bd/w1;->Z:J

    .line 137
    #@89
    .line 138
    :cond_6
    iget v2, p0, Lax/bd/t1;->q:I

    .line 139
    #@8b
    .line 140
    iget-char v0, v0, Lax/bd/w1;->Y:C

    .line 141
    #@8d
    .line 142
    iget-object v9, p0, Lax/bd/t1;->X:Ljava/lang/String;

    .line 143
    #@8f
    .line 144
    iget-object v10, p0, Lax/bd/t1;->Y:Ljava/lang/Object;

    .line 145
    #@91
    .line 146
    iget-object v11, p0, Lax/bd/t1;->Z:Ljava/lang/Object;

    .line 147
    #@93
    .line 148
    iget-object v12, p0, Lax/bd/t1;->n0:Ljava/lang/Object;

    .line 149
    #@95
    .line 150
    const-string v13, "01VDIWEA?"

    .line 151
    #@97
    .line 152
    invoke-virtual {v13, v2}, Ljava/lang/String;->charAt(I)C

    .line 153
    .line 154
    #@9a
    .line 155
    move-result v2

    #@9b
    .line 156
    invoke-static {v4, v9, v10, v11, v12}, Lax/bd/w1;->p(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    #@9e
    .line 159
    move-result-object v10

    #@9f
    .line 160
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v11

    #@a3
    .line 164
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 165
    .line 166
    #@a6
    .line 167
    move-result v11

    #@a7
    .line 168
    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 169
    .line 170
    #@aa
    .line 171
    move-result-object v12

    #@ab
    .line 172
    add-int/2addr v11, v4

    #@ac
    .line 173
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 174
    .line 175
    #@af
    .line 176
    move-result v12

    #@b0
    .line 177
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 178
    .line 179
    #@b3
    .line 180
    move-result-object v13

    #@b4
    .line 181
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 182
    .line 183
    #@b7
    .line 184
    move-result v13

    #@b8
    .line 185
    add-int/2addr v11, v12

    #@b9
    .line 186
    add-int/2addr v11, v13

    #@ba
    .line 187
    add-int/2addr v11, v4

    #@bb
    .line 188
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    #@be
    .line 191
    move-result v4

    #@bf
    .line 192
    new-instance v12, Ljava/lang/StringBuilder;

    .line 193
    #@c1
    .line 194
    add-int/2addr v11, v4

    #@c2
    .line 195
    invoke-direct {v12, v11}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 196
    .line 197
    #@c5
    .line 198
    const-string v4, "2"

    .line 199
    #@c7
    .line 200
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    #@ca
    .line 203
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    #@cd
    .line 206
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    #@d0
    .line 209
    invoke-virtual {v12, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    #@d3
    .line 212
    const-string v0, ":"

    .line 213
    #@d5
    .line 214
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    #@d8
    .line 217
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    #@db
    .line 220
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    #@de
    .line 223
    move-result-object v0

    #@df
    .line 224
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    #@e2
    .line 227
    move-result v2

    #@e3
    .line 228
    const/16 v4, 0x400

    .line 229
    #@e5
    .line 230
    if-le v2, v4, :cond_7

    .line 231
    #@e7
    .line 232
    invoke-virtual {v9, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 233
    .line 234
    #@ea
    .line 235
    move-result-object v0

    #@eb
    .line 236
    :cond_7
    iget-object v1, v1, Lax/bd/k2;->n0:Lax/bd/i2;

    .line 237
    #@ed
    .line 238
    if-eqz v1, :cond_b

    .line 239
    #@ef
    .line 240
    const-string v2, "health_monitor:value"

    .line 241
    #@f1
    .line 242
    iget-object v3, v1, Lax/bd/i2;->b:Lax/bd/k2;

    .line 243
    #@f3
    .line 244
    invoke-virtual {v3}, Lax/bd/f4;->i()V

    .line 245
    .line 246
    #@f6
    .line 247
    iget-object v4, v1, Lax/bd/i2;->b:Lax/bd/k2;

    .line 248
    #@f8
    .line 249
    invoke-virtual {v4}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 250
    .line 251
    #@fb
    .line 252
    move-result-object v4

    #@fc
    .line 253
    const-string v5, "health_monitor:start"

    .line 254
    #@fe
    .line 255
    invoke-interface {v4, v5, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 256
    .line 257
    #@101
    .line 258
    move-result-wide v4

    #@102
    .line 259
    cmp-long v6, v4, v7

    .line 260
    #@104
    .line 261
    if-nez v6, :cond_8

    .line 262
    #@106
    .line 263
    invoke-virtual {v1}, Lax/bd/i2;->a()V

    .line 264
    .line 265
    #@109
    .line 266
    :cond_8
    invoke-virtual {v3}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 267
    .line 268
    #@10c
    .line 269
    move-result-object v1

    #@10d
    .line 270
    const-string v4, "health_monitor:count"

    .line 271
    #@10f
    .line 272
    invoke-interface {v1, v4, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 273
    .line 274
    #@112
    .line 275
    move-result-wide v5

    #@113
    .line 276
    const-wide/16 v9, 0x1

    .line 277
    #@115
    .line 278
    cmp-long v1, v5, v7

    .line 279
    #@117
    .line 280
    if-gtz v1, :cond_9

    .line 281
    #@119
    .line 282
    invoke-virtual {v3}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 283
    .line 284
    #@11c
    .line 285
    move-result-object v1

    #@11d
    .line 286
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 287
    .line 288
    #@120
    .line 289
    move-result-object v1

    #@121
    .line 290
    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 291
    .line 292
    #@124
    .line 293
    invoke-interface {v1, v4, v9, v10}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 294
    .line 295
    #@127
    .line 296
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 297
    .line 298
    #@12a
    .line 299
    return-void

    #@12b
    .line 300
    :cond_9
    iget-object v1, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 301
    #@12d
    .line 302
    check-cast v1, Lax/bd/d3;

    .line 303
    #@12f
    .line 304
    iget-object v1, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 305
    #@131
    .line 306
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 307
    .line 308
    #@134
    .line 309
    invoke-virtual {v1}, Lax/bd/j9;->h0()Ljava/security/SecureRandom;

    .line 310
    .line 311
    #@137
    .line 312
    move-result-object v1

    #@138
    .line 313
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    .line 314
    .line 315
    #@13b
    .line 316
    move-result-wide v7

    #@13c
    .line 317
    const-wide v11, 0x7fffffffffffffffL

    .line 318
    .line 319
    .line 320
    .line 321
    #@141
    .line 322
    and-long/2addr v7, v11

    #@142
    .line 323
    add-long/2addr v5, v9

    #@143
    .line 324
    div-long/2addr v11, v5

    #@144
    .line 325
    invoke-virtual {v3}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 326
    .line 327
    #@147
    .line 328
    move-result-object v1

    #@148
    .line 329
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 330
    .line 331
    #@14b
    .line 332
    move-result-object v1

    #@14c
    .line 333
    cmp-long v3, v7, v11

    .line 334
    #@14e
    .line 335
    if-gez v3, :cond_a

    .line 336
    #@150
    .line 337
    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 338
    .line 339
    #@153
    .line 340
    :cond_a
    invoke-interface {v1, v4, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 341
    .line 342
    #@156
    .line 343
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 344
    .line 345
    #@159
    .line 346
    :cond_b
    return-void

    #@15a
    .line 347
    :cond_c
    invoke-virtual {v0}, Lax/bd/w1;->o()Ljava/lang/String;

    .line 348
    .line 349
    #@15d
    .line 350
    move-result-object v0

    #@15e
    .line 351
    const-string v1, "Persisted config not initialized. Not logging error/warn"

    .line 352
    #@160
    .line 353
    const/4 v2, 0x6

    #@161
    .line 354
    invoke-static {v2, v0, v1}, Landroid/util/Log;->println(ILjava/lang/String;Ljava/lang/String;)I

    .line 355
    .line 356
    #@164
    .line 357
    return-void
.end method
