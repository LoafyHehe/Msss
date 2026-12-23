# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 18 methods • 0 annotations • max 70 registers

.class public final Lax/bd/k7;
.super Lax/bd/d1;
.source "SourceFile"


# instance fields
.field public final Y:Lax/bd/j7;

.field public Z:Lax/bd/e1;

.field public volatile n0:Ljava/lang/Boolean;

.field public final o0:Lax/bd/e5;

.field public p0:Ljava/util/concurrent/ScheduledExecutorService;

.field public final q0:Lax/bd/b8;

.field public final r0:Ljava/util/ArrayList;

.field public final s0:Lax/bd/z6;


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/d1;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/bd/k7;->r0:Ljava/util/ArrayList;

    .line 10
    #@a
    .line 11
    new-instance v0, Lax/bd/b8;

    .line 12
    #@c
    .line 13
    iget-object v1, p1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 14
    #@e
    .line 15
    invoke-direct {v0, v1}, Lax/bd/b8;-><init>(Lax/nc/c;)V

    .line 16
    .line 17
    #@11
    .line 18
    iput-object v0, p0, Lax/bd/k7;->q0:Lax/bd/b8;

    .line 19
    #@13
    .line 20
    new-instance v0, Lax/bd/j7;

    .line 21
    #@15
    .line 22
    invoke-direct {v0, p0}, Lax/bd/j7;-><init>(Lax/bd/k7;)V

    .line 23
    .line 24
    #@18
    .line 25
    iput-object v0, p0, Lax/bd/k7;->Y:Lax/bd/j7;

    .line 26
    #@1a
    .line 27
    new-instance v0, Lax/bd/e5;

    .line 28
    #@1c
    .line 29
    const/4 v1, 0x1

    #@1d
    .line 30
    invoke-direct {v0, p0, p1, v1}, Lax/bd/e5;-><init>(Lax/bd/d1;Lax/bd/h4;B)V

    .line 31
    .line 32
    #@20
    .line 33
    iput-object v0, p0, Lax/bd/k7;->o0:Lax/bd/e5;

    .line 34
    #@22
    .line 35
    new-instance v0, Lax/bd/z6;

    .line 36
    #@24
    .line 37
    invoke-direct {v0, p0, p1}, Lax/bd/z6;-><init>(Lax/bd/k7;Lax/bd/h4;)V

    .line 38
    .line 39
    #@27
    .line 40
    iput-object v0, p0, Lax/bd/k7;->s0:Lax/bd/z6;

    .line 41
    #@29
    .line 42
    return-void
.end method


# virtual methods
.method public final A(Lax/bd/e1;Lax/jc/a;Lax/bd/l9;)V
    .locals 66

    #@0
    .line 1
    move-object/from16 v2, p2

    .line 2
    #@2
    .line 3
    invoke-virtual/range {p0 .. p0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual/range {p0 .. p0}, Lax/bd/d1;->j()V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual/range {p0 .. p0}, Lax/bd/k7;->u()V

    .line 10
    .line 11
    #@b
    .line 12
    move-object/from16 v3, p0

    .line 13
    #@d
    .line 14
    iget-object v0, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    move-object v4, v0

    #@10
    .line 17
    check-cast v4, Lax/bd/d3;

    .line 18
    #@12
    .line 19
    iget-object v5, v4, Lax/bd/d3;->Z:Lax/bd/l;

    .line 20
    #@14
    .line 21
    iget-object v6, v4, Lax/bd/d3;->q:Landroid/content/Context;

    .line 22
    #@16
    .line 23
    iget-object v7, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 24
    #@18
    .line 25
    iget-object v8, v4, Lax/bd/d3;->t0:Lax/nc/c;

    .line 26
    #@1a
    .line 27
    const/16 v10, 0x64

    .line 28
    #@1c
    .line 29
    move-object/from16 v11, p3

    .line 30
    #@1e
    .line 31
    const/16 v0, 0x64

    .line 32
    #@20
    .line 33
    const/4 v12, 0x0

    #@21
    .line 34
    :goto_0
    const/16 v13, 0x3e9

    .line 35
    #@23
    .line 36
    if-ge v12, v13, :cond_26

    .line 37
    #@25
    .line 38
    if-ne v0, v10, :cond_26

    .line 39
    #@27
    .line 40
    new-instance v13, Ljava/util/ArrayList;

    .line 41
    #@29
    .line 42
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {v4}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v14

    #@30
    .line 49
    const-string v15, "Error reading entries from local database"

    .line 50
    #@32
    .line 51
    const/16 v16, 0x64

    .line 52
    #@34
    .line 53
    const-string v10, "entry"

    .line 54
    #@36
    .line 55
    const-string v9, "type"

    .line 56
    #@38
    .line 57
    const-string v3, "rowid"

    .line 58
    #@3a
    .line 59
    iget-object v0, v14, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 60
    #@3c
    .line 61
    move-object/from16 v18, v8

    .line 62
    #@3e
    .line 63
    move-object v8, v0

    #@3f
    .line 64
    check-cast v8, Lax/bd/d3;

    .line 65
    #@41
    .line 66
    invoke-virtual {v14}, Lax/bd/x0;->i()V

    .line 67
    .line 68
    #@44
    .line 69
    iget-boolean v0, v14, Lax/bd/o1;->Z:Z

    .line 70
    #@46
    .line 71
    move/from16 p3, v12

    .line 72
    #@48
    .line 73
    const-wide/16 v19, 0x0

    .line 74
    #@4a
    .line 75
    if-eqz v0, :cond_0

    .line 76
    #@4c
    .line 77
    move-object/from16 v21, v4

    .line 78
    #@4e
    .line 79
    move-object/from16 v22, v6

    .line 80
    #@50
    .line 81
    move-object/from16 v23, v7

    .line 82
    #@52
    .line 83
    :goto_1
    const/4 v1, 0x0

    #@53
    .line 84
    :goto_2
    const/4 v12, 0x0

    #@54
    .line 85
    goto/16 :goto_39

    .line 86
    #@56
    .line 87
    :cond_0
    new-instance v12, Ljava/util/ArrayList;

    .line 88
    #@58
    .line 89
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 90
    .line 91
    #@5b
    .line 92
    iget-object v0, v14, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 93
    #@5d
    .line 94
    check-cast v0, Lax/bd/d3;

    .line 95
    #@5f
    .line 96
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 97
    #@61
    .line 98
    move-object/from16 v21, v4

    .line 99
    #@63
    .line 100
    const-string v4, "google_app_measurement_local.db"

    .line 101
    #@65
    .line 102
    invoke-virtual {v0, v4}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v0

    #@69
    .line 106
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 107
    .line 108
    #@6c
    .line 109
    move-result v0

    #@6d
    .line 110
    if-eqz v0, :cond_18

    .line 111
    #@6f
    .line 112
    const/4 v4, 0x5

    #@70
    .line 113
    move-object/from16 v22, v6

    .line 114
    #@72
    .line 115
    move-object/from16 v23, v7

    .line 116
    #@74
    .line 117
    const/4 v6, 0x0

    #@75
    .line 118
    const/4 v7, 0x5

    #@76
    .line 119
    :goto_3
    if-ge v6, v4, :cond_17

    .line 120
    #@78
    .line 121
    const/4 v4, 0x1

    #@79
    .line 122
    :try_start_0
    invoke-virtual {v14}, Lax/bd/o1;->o()Landroid/database/sqlite/SQLiteDatabase;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v25
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_0 .. :try_end_0} :catch_34
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_0 .. :try_end_0} :catch_33
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_32
    .catchall {:try_start_0 .. :try_end_0} :catchall_c

    #@7d
    .line 126
    if-nez v25, :cond_1

    .line 127
    #@7f
    .line 128
    :try_start_1
    iput-boolean v4, v14, Lax/bd/o1;->Z:Z

    .line 129
    #@81
    .line 130
    goto :goto_1

    #@82
    .line 131
    :catchall_0
    move-exception v0

    #@83
    .line 132
    move-object/from16 v6, v25

    .line 133
    #@85
    .line 134
    goto/16 :goto_2f

    .line 135
    #@87
    .line 136
    :catch_0
    move-exception v0

    #@88
    .line 137
    move-object/from16 v38, v3

    .line 138
    #@8a
    .line 139
    move/from16 v37, v6

    .line 140
    #@8c
    .line 141
    :goto_4
    move-object/from16 v27, v10

    .line 142
    #@8e
    .line 143
    move-object/from16 v6, v25

    .line 144
    #@90
    .line 145
    const/4 v1, 0x0

    #@91
    .line 146
    const/16 v24, 0x5

    .line 147
    #@93
    .line 148
    move-object/from16 v25, v9

    .line 149
    #@95
    .line 150
    goto/16 :goto_30

    .line 151
    #@97
    .line 152
    :catch_1
    move-object/from16 v38, v3

    .line 153
    #@99
    .line 154
    move/from16 v37, v6

    .line 155
    #@9b
    .line 156
    :catch_2
    :goto_5
    move-object/from16 v27, v10

    .line 157
    #@9d
    .line 158
    move-object/from16 v6, v25

    .line 159
    #@9f
    .line 160
    const/4 v1, 0x0

    #@a0
    .line 161
    const/16 v24, 0x5

    .line 162
    #@a2
    .line 163
    move-object/from16 v25, v9

    .line 164
    #@a4
    .line 165
    goto/16 :goto_31

    .line 166
    #@a6
    .line 167
    :catch_3
    move-exception v0

    #@a7
    .line 168
    move-object/from16 v38, v3

    .line 169
    #@a9
    .line 170
    move/from16 v37, v6

    .line 171
    #@ab
    .line 172
    :goto_6
    move-object/from16 v27, v10

    .line 173
    #@ad
    .line 174
    move-object/from16 v6, v25

    .line 175
    #@af
    .line 176
    const/4 v1, 0x0

    #@b0
    .line 177
    const/16 v24, 0x5

    .line 178
    #@b2
    .line 179
    move-object/from16 v25, v9

    .line 180
    #@b4
    .line 181
    goto/16 :goto_32

    .line 182
    #@b6
    .line 183
    :cond_1
    invoke-virtual/range {v25 .. v25}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 184
    .line 185
    #@b9
    .line 186
    const-string v0, "3"
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 187
    #@bb
    .line 188
    :try_start_2
    const-string v26, "messages"

    .line 189
    #@bd
    .line 190
    filled-new-array {v3}, [Ljava/lang/String;

    .line 191
    .line 192
    #@c0
    .line 193
    move-result-object v27

    #@c1
    .line 194
    const-string v28, "type=?"

    .line 195
    #@c3
    .line 196
    filled-new-array {v0}, [Ljava/lang/String;

    .line 197
    .line 198
    #@c6
    .line 199
    move-result-object v29

    #@c7
    .line 200
    const-string v32, "rowid desc"

    .line 201
    #@c9
    .line 202
    const-string v33, "1"

    .line 203
    #@cb
    .line 204
    const/16 v30, 0x0

    .line 205
    #@cd
    .line 206
    const/16 v31, 0x0

    .line 207
    #@cf
    .line 208
    invoke-virtual/range {v25 .. v33}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 209
    .line 210
    #@d2
    .line 211
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_a

    #@d3
    .line 212
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 213
    .line 214
    #@d6
    .line 215
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_9

    #@d7
    .line 216
    const-wide/16 v35, -0x1

    .line 217
    #@d9
    .line 218
    if-eqz v0, :cond_2

    .line 219
    #@db
    .line 220
    move/from16 v37, v6

    .line 221
    #@dd
    .line 222
    const/4 v6, 0x0

    #@de
    .line 223
    :try_start_4
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 224
    .line 225
    #@e1
    .line 226
    move-result-wide v26
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    #@e2
    .line 227
    :try_start_5
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_5 .. :try_end_5} :catch_6
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_5 .. :try_end_5} :catch_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 228
    .line 229
    #@e5
    .line 230
    goto :goto_8

    #@e6
    .line 231
    :catch_4
    move-exception v0

    #@e7
    .line 232
    move-object/from16 v38, v3

    .line 233
    #@e9
    .line 234
    goto :goto_4

    #@ea
    .line 235
    :catch_5
    move-object/from16 v38, v3

    .line 236
    #@ec
    .line 237
    goto :goto_5

    #@ed
    .line 238
    :catch_6
    move-exception v0

    #@ee
    .line 239
    move-object/from16 v38, v3

    .line 240
    #@f0
    .line 241
    goto :goto_6

    #@f1
    .line 242
    :catchall_1
    move-exception v0

    #@f2
    .line 243
    :goto_7
    move-object/from16 v38, v3

    .line 244
    #@f4
    .line 245
    move-object/from16 v27, v10

    .line 246
    #@f6
    .line 247
    move-object/from16 v6, v25

    .line 248
    #@f8
    .line 249
    const/4 v1, 0x0

    #@f9
    .line 250
    const/16 v24, 0x5

    .line 251
    #@fb
    .line 252
    move-object/from16 v25, v9

    .line 253
    #@fd
    .line 254
    goto/16 :goto_2d

    .line 255
    #@ff
    .line 256
    :cond_2
    move/from16 v37, v6

    .line 257
    #@101
    .line 258
    :try_start_6
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_6 .. :try_end_6} :catch_2e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_6 .. :try_end_6} :catch_2d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_2c
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 259
    .line 260
    #@104
    .line 261
    move-wide/from16 v26, v35

    .line 262
    #@106
    .line 263
    :goto_8
    cmp-long v0, v26, v35

    .line 264
    #@108
    .line 265
    if-eqz v0, :cond_3

    .line 266
    #@10a
    .line 267
    :try_start_7
    const-string v0, "rowid<?"

    .line 268
    #@10c
    .line 269
    const/4 v4, 0x1

    #@10d
    .line 270
    new-array v6, v4, [Ljava/lang/String;

    .line 271
    #@10f
    .line 272
    invoke-static/range {v26 .. v27}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 273
    .line 274
    #@112
    .line 275
    move-result-object v4

    #@113
    .line 276
    const/16 v17, 0x0

    .line 277
    #@115
    .line 278
    aput-object v4, v6, v17
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_7 .. :try_end_7} :catch_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 279
    #@117
    .line 280
    move-object/from16 v28, v0

    .line 281
    #@119
    .line 282
    move-object/from16 v29, v6

    .line 283
    #@11b
    .line 284
    goto :goto_9

    #@11c
    .line 285
    :cond_3
    const/16 v28, 0x0

    .line 286
    #@11e
    .line 287
    const/16 v29, 0x0

    .line 288
    #@120
    .line 289
    :goto_9
    :try_start_8
    filled-new-array {v3, v9, v10}, [Ljava/lang/String;

    .line 290
    .line 291
    #@123
    .line 292
    move-result-object v0

    #@124
    .line 293
    iget-object v4, v8, Lax/bd/d3;->Z:Lax/bd/l;

    .line 294
    #@126
    .line 295
    sget-object v6, Lax/bd/a1;->d1:Lax/bd/z0;
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_8 .. :try_end_8} :catch_2e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_8 .. :try_end_8} :catch_2d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_2c
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 296
    #@128
    .line 297
    move-object/from16 v38, v3

    .line 298
    #@12a
    .line 299
    const/4 v3, 0x0

    #@12b
    .line 300
    :try_start_9
    invoke-virtual {v4, v3, v6}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 301
    .line 302
    #@12e
    .line 303
    move-result v4
    :try_end_9
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_9 .. :try_end_9} :catch_2b
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_9 .. :try_end_9} :catch_2a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_9 .. :try_end_9} :catch_29
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    #@12f
    .line 304
    const/16 v39, 0x4

    .line 305
    #@131
    .line 306
    const/16 v40, 0x3

    .line 307
    #@133
    .line 308
    const/4 v3, 0x2

    #@134
    .line 309
    if-eqz v4, :cond_4

    .line 310
    #@136
    .line 311
    const/4 v4, 0x5

    #@137
    .line 312
    :try_start_a
    new-array v0, v4, [Ljava/lang/String;

    .line 313
    #@139
    .line 314
    const/16 v17, 0x0

    .line 315
    #@13b
    .line 316
    aput-object v38, v0, v17

    .line 317
    #@13d
    .line 318
    const/16 v34, 0x1

    .line 319
    #@13f
    .line 320
    aput-object v9, v0, v34

    .line 321
    #@141
    .line 322
    aput-object v10, v0, v3

    .line 323
    #@143
    .line 324
    const-string v24, "app_version"

    .line 325
    #@145
    .line 326
    aput-object v24, v0, v40

    .line 327
    #@147
    .line 328
    const-string v24, "app_version_int"

    .line 329
    #@149
    .line 330
    aput-object v24, v0, v39
    :try_end_a
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_a .. :try_end_a} :catch_8
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_a .. :try_end_a} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 331
    #@14b
    .line 332
    :goto_a
    move-object/from16 v27, v0

    .line 333
    #@14d
    .line 334
    goto :goto_b

    #@14e
    .line 335
    :catch_7
    move-exception v0

    #@14f
    .line 336
    goto/16 :goto_4

    .line 337
    #@151
    .line 338
    :catch_8
    move-exception v0

    #@152
    .line 339
    goto/16 :goto_6

    .line 340
    #@154
    .line 341
    :cond_4
    const/4 v4, 0x5

    #@155
    .line 342
    goto :goto_a

    #@156
    .line 343
    :goto_b
    :try_start_b
    const-string v26, "messages"

    .line 344
    #@158
    .line 345
    const-string v32, "rowid asc"

    .line 346
    #@15a
    .line 347
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 348
    .line 349
    #@15d
    .line 350
    move-result-object v33

    #@15e
    .line 351
    const/16 v30, 0x0

    .line 352
    #@160
    .line 353
    const/16 v31, 0x0

    .line 354
    #@162
    .line 355
    invoke-virtual/range {v25 .. v33}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 356
    .line 357
    #@165
    .line 358
    move-result-object v4
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_b .. :try_end_b} :catch_2b
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_b .. :try_end_b} :catch_2a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_b .. :try_end_b} :catch_29
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    #@166
    .line 359
    move-object/from16 v41, v25

    .line 360
    #@168
    .line 361
    :goto_c
    :try_start_c
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 362
    .line 363
    #@16b
    .line 364
    move-result v0
    :try_end_c
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_c .. :try_end_c} :catch_28
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_c .. :try_end_c} :catch_26
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_c .. :try_end_c} :catch_25
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    #@16c
    .line 365
    if-eqz v0, :cond_d

    .line 366
    #@16e
    .line 367
    const/4 v3, 0x0

    #@16f
    .line 368
    :try_start_d
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 369
    .line 370
    #@172
    .line 371
    move-result-wide v35

    #@173
    .line 372
    const/4 v3, 0x1

    #@174
    .line 373
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 374
    .line 375
    #@177
    .line 376
    move-result v0
    :try_end_d
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_d .. :try_end_d} :catch_22
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_d .. :try_end_d} :catch_21
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_d .. :try_end_d} :catch_20
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    #@178
    .line 377
    move-object/from16 v25, v9

    .line 378
    #@17a
    .line 379
    const/4 v3, 0x2

    #@17b
    .line 380
    :try_start_e
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 381
    .line 382
    #@17e
    .line 383
    move-result-object v9

    #@17f
    .line 384
    iget-object v3, v8, Lax/bd/d3;->Z:Lax/bd/l;
    :try_end_e
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_e .. :try_end_e} :catch_1f
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_e .. :try_end_e} :catch_1e
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_e .. :try_end_e} :catch_1d
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 385
    #@181
    .line 386
    move-object/from16 v27, v10

    .line 387
    #@183
    .line 388
    const/4 v10, 0x0

    #@184
    .line 389
    :try_start_f
    invoke-virtual {v3, v10, v6}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 390
    .line 391
    #@187
    .line 392
    move-result v3
    :try_end_f
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_f .. :try_end_f} :catch_1c
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_f .. :try_end_f} :catch_1b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_f .. :try_end_f} :catch_1a
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    #@188
    .line 393
    if-eqz v3, :cond_5

    .line 394
    #@18a
    .line 395
    const/4 v3, 0x3

    #@18b
    .line 396
    :try_start_10
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 397
    .line 398
    #@18e
    .line 399
    move-result-object v10

    #@18f
    .line 400
    const/4 v3, 0x4

    #@190
    .line 401
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 402
    .line 403
    #@193
    .line 404
    move-result-wide v28
    :try_end_10
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_10 .. :try_end_10} :catch_c
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_10 .. :try_end_10} :catch_a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_10 .. :try_end_10} :catch_9
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    #@194
    .line 405
    move-wide/from16 v64, v28

    .line 406
    #@196
    .line 407
    move-object/from16 v28, v4

    .line 408
    #@198
    .line 409
    move-wide/from16 v3, v64

    .line 410
    #@19a
    .line 411
    goto :goto_11

    #@19b
    .line 412
    :catchall_2
    move-exception v0

    #@19c
    .line 413
    move-object/from16 v28, v4

    .line 414
    #@19e
    .line 415
    :goto_d
    move-object/from16 v6, v41

    .line 416
    #@1a0
    .line 417
    goto/16 :goto_26

    .line 418
    #@1a2
    .line 419
    :catch_9
    move-exception v0

    #@1a3
    .line 420
    move-object/from16 v28, v4

    .line 421
    #@1a5
    .line 422
    :goto_e
    move-object/from16 v6, v41

    .line 423
    #@1a7
    .line 424
    const/4 v1, 0x0

    #@1a8
    .line 425
    goto/16 :goto_27

    .line 426
    #@1aa
    .line 427
    :catch_a
    move-object/from16 v28, v4

    .line 428
    #@1ac
    .line 429
    :catch_b
    :goto_f
    move-object/from16 v6, v41

    .line 430
    #@1ae
    .line 431
    const/4 v1, 0x0

    #@1af
    .line 432
    goto/16 :goto_28

    .line 433
    #@1b1
    .line 434
    :catch_c
    move-exception v0

    #@1b2
    .line 435
    move-object/from16 v28, v4

    .line 436
    #@1b4
    .line 437
    :goto_10
    move-object/from16 v6, v41

    .line 438
    #@1b6
    .line 439
    const/4 v1, 0x0

    #@1b7
    .line 440
    goto/16 :goto_29

    .line 441
    #@1b9
    .line 442
    :cond_5
    move-object/from16 v28, v4

    .line 443
    #@1bb
    .line 444
    move-wide/from16 v3, v19

    .line 445
    #@1bd
    .line 446
    const/4 v10, 0x0

    #@1be
    .line 447
    :goto_11
    if-nez v0, :cond_8

    .line 448
    #@1c0
    .line 449
    move-object/from16 v29, v6

    .line 450
    #@1c2
    .line 451
    :try_start_11
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 452
    .line 453
    #@1c5
    .line 454
    move-result-object v6
    :try_end_11
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_11 .. :try_end_11} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_11 .. :try_end_11} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_11 .. :try_end_11} :catch_d
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    #@1c6
    .line 455
    :try_start_12
    array-length v0, v9

    #@1c7
    .line 456
    const/4 v1, 0x0

    #@1c8
    .line 457
    invoke-virtual {v6, v9, v1, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 458
    .line 459
    #@1cb
    .line 460
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 461
    .line 462
    #@1ce
    .line 463
    sget-object v0, Lax/bd/h0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 464
    #@1d0
    .line 465
    invoke-interface {v0, v6}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 466
    .line 467
    #@1d3
    .line 468
    move-result-object v0

    #@1d4
    .line 469
    check-cast v0, Lax/bd/h0;
    :try_end_12
    .catch Lax/jc/b$a; {:try_start_12 .. :try_end_12} :catch_f
    .catchall {:try_start_12 .. :try_end_12} :catchall_4

    .line 470
    #@1d6
    .line 471
    :try_start_13
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 472
    .line 473
    #@1d9
    .line 474
    if-eqz v0, :cond_6

    .line 475
    #@1db
    .line 476
    new-instance v1, Lax/bd/n1;

    .line 477
    #@1dd
    .line 478
    invoke-direct {v1, v0, v10, v3, v4}, Lax/bd/n1;-><init>(Lax/jc/a;Ljava/lang/String;J)V

    .line 479
    .line 480
    #@1e0
    .line 481
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_13
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_13 .. :try_end_13} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_13 .. :try_end_13} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_13 .. :try_end_13} :catch_d
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 482
    .line 483
    #@1e3
    .line 484
    :cond_6
    :goto_12
    const/4 v1, 0x0

    #@1e4
    .line 485
    :cond_7
    :goto_13
    const/4 v4, 0x3

    #@1e5
    .line 486
    goto/16 :goto_21

    .line 487
    #@1e7
    .line 488
    :catchall_3
    move-exception v0

    #@1e8
    .line 489
    goto :goto_d

    #@1e9
    .line 490
    :catch_d
    move-exception v0

    #@1ea
    .line 491
    goto :goto_e

    #@1eb
    .line 492
    :catch_e
    move-exception v0

    #@1ec
    .line 493
    goto :goto_10

    #@1ed
    .line 494
    :catchall_4
    move-exception v0

    #@1ee
    .line 495
    goto :goto_14

    #@1ef
    .line 496
    :catch_f
    :try_start_14
    iget-object v0, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 497
    #@1f1
    .line 498
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 499
    .line 500
    #@1f4
    .line 501
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 502
    #@1f6
    .line 503
    const-string v1, "Failed to load event from local database"

    .line 504
    #@1f8
    .line 505
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    .line 506
    .line 507
    #@1fb
    .line 508
    :try_start_15
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 509
    .line 510
    #@1fe
    .line 511
    goto :goto_12

    #@1ff
    .line 512
    :goto_14
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 513
    .line 514
    #@202
    .line 515
    throw v0

    #@203
    .line 516
    :cond_8
    move-object/from16 v29, v6

    .line 517
    #@205
    .line 518
    const/4 v1, 0x1

    #@206
    .line 519
    if-ne v0, v1, :cond_9

    .line 520
    #@208
    .line 521
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 522
    .line 523
    #@20b
    .line 524
    move-result-object v1
    :try_end_15
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_15 .. :try_end_15} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_15 .. :try_end_15} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_15 .. :try_end_15} :catch_d
    .catchall {:try_start_15 .. :try_end_15} :catchall_3

    #@20c
    .line 525
    :try_start_16
    array-length v0, v9

    #@20d
    .line 526
    const/4 v6, 0x0

    #@20e
    .line 527
    invoke-virtual {v1, v9, v6, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 528
    .line 529
    #@211
    .line 530
    invoke-virtual {v1, v6}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 531
    .line 532
    #@214
    .line 533
    sget-object v0, Lax/bd/f9;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 534
    #@216
    .line 535
    invoke-interface {v0, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 536
    .line 537
    #@219
    .line 538
    move-result-object v0

    #@21a
    .line 539
    check-cast v0, Lax/bd/f9;
    :try_end_16
    .catch Lax/jc/b$a; {:try_start_16 .. :try_end_16} :catch_10
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    .line 540
    #@21c
    .line 541
    :try_start_17
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V
    :try_end_17
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_17 .. :try_end_17} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_17 .. :try_end_17} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_17 .. :try_end_17} :catch_d
    .catchall {:try_start_17 .. :try_end_17} :catchall_3

    .line 542
    .line 543
    #@21f
    .line 544
    goto :goto_15

    #@220
    .line 545
    :catchall_5
    move-exception v0

    #@221
    .line 546
    goto :goto_16

    #@222
    .line 547
    :catch_10
    :try_start_18
    iget-object v0, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 548
    #@224
    .line 549
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 550
    .line 551
    #@227
    .line 552
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 553
    #@229
    .line 554
    const-string v6, "Failed to load user property from local database"

    .line 555
    #@22b
    .line 556
    invoke-virtual {v0, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_5

    .line 557
    .line 558
    #@22e
    .line 559
    :try_start_19
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 560
    .line 561
    #@231
    .line 562
    const/4 v0, 0x0

    #@232
    .line 563
    :goto_15
    if-eqz v0, :cond_6

    .line 564
    #@234
    .line 565
    new-instance v1, Lax/bd/n1;

    .line 566
    #@236
    .line 567
    invoke-direct {v1, v0, v10, v3, v4}, Lax/bd/n1;-><init>(Lax/jc/a;Ljava/lang/String;J)V

    .line 568
    .line 569
    #@239
    .line 570
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 571
    .line 572
    #@23c
    .line 573
    goto :goto_12

    #@23d
    .line 574
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 575
    .line 576
    #@240
    .line 577
    throw v0

    #@241
    .line 578
    :cond_9
    const/4 v1, 0x2

    #@242
    .line 579
    if-ne v0, v1, :cond_a

    .line 580
    #@244
    .line 581
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 582
    .line 583
    #@247
    .line 584
    move-result-object v6
    :try_end_19
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_19 .. :try_end_19} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_19 .. :try_end_19} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_19 .. :try_end_19} :catch_d
    .catchall {:try_start_19 .. :try_end_19} :catchall_3

    #@248
    .line 585
    :try_start_1a
    array-length v0, v9

    #@249
    .line 586
    const/4 v1, 0x0

    #@24a
    .line 587
    invoke-virtual {v6, v9, v1, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 588
    .line 589
    #@24d
    .line 590
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 591
    .line 592
    #@250
    .line 593
    sget-object v0, Lax/bd/h;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 594
    #@252
    .line 595
    invoke-interface {v0, v6}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 596
    .line 597
    #@255
    .line 598
    move-result-object v0

    #@256
    .line 599
    check-cast v0, Lax/bd/h;
    :try_end_1a
    .catch Lax/jc/b$a; {:try_start_1a .. :try_end_1a} :catch_11
    .catchall {:try_start_1a .. :try_end_1a} :catchall_6

    .line 600
    #@258
    .line 601
    :try_start_1b
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V
    :try_end_1b
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1b .. :try_end_1b} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1b .. :try_end_1b} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1b .. :try_end_1b} :catch_d
    .catchall {:try_start_1b .. :try_end_1b} :catchall_3

    .line 602
    .line 603
    #@25b
    .line 604
    goto :goto_17

    #@25c
    .line 605
    :catchall_6
    move-exception v0

    #@25d
    .line 606
    goto :goto_18

    #@25e
    .line 607
    :catch_11
    :try_start_1c
    iget-object v0, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 608
    #@260
    .line 609
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 610
    .line 611
    #@263
    .line 612
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 613
    #@265
    .line 614
    const-string v1, "Failed to load conditional user property from local database"

    .line 615
    #@267
    .line 616
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_6

    .line 617
    .line 618
    #@26a
    .line 619
    :try_start_1d
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 620
    .line 621
    #@26d
    .line 622
    const/4 v0, 0x0

    #@26e
    .line 623
    :goto_17
    if-eqz v0, :cond_6

    .line 624
    #@270
    .line 625
    new-instance v1, Lax/bd/n1;

    .line 626
    #@272
    .line 627
    invoke-direct {v1, v0, v10, v3, v4}, Lax/bd/n1;-><init>(Lax/jc/a;Ljava/lang/String;J)V

    .line 628
    .line 629
    #@275
    .line 630
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 631
    .line 632
    #@278
    .line 633
    goto/16 :goto_12

    .line 634
    #@27a
    .line 635
    :goto_18
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 636
    .line 637
    #@27d
    .line 638
    throw v0
    :try_end_1d
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1d .. :try_end_1d} :catch_e
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1d .. :try_end_1d} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1d .. :try_end_1d} :catch_d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_3

    #@27e
    .line 639
    :cond_a
    const/4 v1, 0x4

    #@27f
    .line 640
    if-ne v0, v1, :cond_b

    .line 641
    #@281
    .line 642
    :try_start_1e
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 643
    .line 644
    #@284
    .line 645
    move-result-object v6
    :try_end_1e
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1e .. :try_end_1e} :catch_19
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1e .. :try_end_1e} :catch_18
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1e .. :try_end_1e} :catch_17
    .catchall {:try_start_1e .. :try_end_1e} :catchall_3

    #@285
    .line 646
    :try_start_1f
    array-length v0, v9
    :try_end_1f
    .catch Lax/jc/b$a; {:try_start_1f .. :try_end_1f} :catch_15
    .catchall {:try_start_1f .. :try_end_1f} :catchall_8

    #@286
    .line 647
    const/4 v1, 0x0

    #@287
    .line 648
    :try_start_20
    invoke-virtual {v6, v9, v1, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 649
    .line 650
    #@28a
    .line 651
    invoke-virtual {v6, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 652
    .line 653
    #@28d
    .line 654
    sget-object v0, Lax/bd/f0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 655
    #@28f
    .line 656
    invoke-interface {v0, v6}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 657
    .line 658
    #@292
    .line 659
    move-result-object v0

    #@293
    .line 660
    check-cast v0, Lax/bd/f0;
    :try_end_20
    .catch Lax/jc/b$a; {:try_start_20 .. :try_end_20} :catch_16
    .catchall {:try_start_20 .. :try_end_20} :catchall_7

    .line 661
    #@295
    .line 662
    :try_start_21
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V
    :try_end_21
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_21 .. :try_end_21} :catch_14
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_21 .. :try_end_21} :catch_13
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_21 .. :try_end_21} :catch_12
    .catchall {:try_start_21 .. :try_end_21} :catchall_3

    .line 663
    .line 664
    #@298
    .line 665
    goto :goto_1c

    #@299
    .line 666
    :catch_12
    move-exception v0

    #@29a
    .line 667
    :goto_19
    move-object/from16 v6, v41

    .line 668
    #@29c
    .line 669
    goto/16 :goto_27

    .line 670
    #@29e
    .line 671
    :catch_13
    :goto_1a
    move-object/from16 v6, v41

    .line 672
    #@2a0
    .line 673
    goto/16 :goto_28

    .line 674
    #@2a2
    .line 675
    :catch_14
    move-exception v0

    #@2a3
    .line 676
    :goto_1b
    move-object/from16 v6, v41

    .line 677
    #@2a5
    .line 678
    goto/16 :goto_29

    .line 679
    #@2a7
    .line 680
    :catchall_7
    move-exception v0

    #@2a8
    .line 681
    goto :goto_1d

    #@2a9
    .line 682
    :catchall_8
    move-exception v0

    #@2aa
    .line 683
    const/4 v1, 0x0

    #@2ab
    .line 684
    goto :goto_1d

    #@2ac
    .line 685
    :catch_15
    const/4 v1, 0x0

    #@2ad
    .line 686
    :catch_16
    :try_start_22
    iget-object v0, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 687
    #@2af
    .line 688
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 689
    .line 690
    #@2b2
    .line 691
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 692
    #@2b4
    .line 693
    const-string v9, "Failed to load default event parameters from local database"

    .line 694
    #@2b6
    .line 695
    invoke-virtual {v0, v9}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_7

    .line 696
    .line 697
    #@2b9
    .line 698
    :try_start_23
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 699
    .line 700
    #@2bc
    .line 701
    const/4 v0, 0x0

    #@2bd
    .line 702
    :goto_1c
    if-eqz v0, :cond_7

    .line 703
    #@2bf
    .line 704
    new-instance v6, Lax/bd/n1;

    .line 705
    #@2c1
    .line 706
    invoke-direct {v6, v0, v10, v3, v4}, Lax/bd/n1;-><init>(Lax/jc/a;Ljava/lang/String;J)V

    .line 707
    .line 708
    #@2c4
    .line 709
    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 710
    .line 711
    #@2c7
    .line 712
    goto/16 :goto_13

    .line 713
    #@2c9
    .line 714
    :goto_1d
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 715
    .line 716
    #@2cc
    .line 717
    throw v0
    :try_end_23
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_23 .. :try_end_23} :catch_14
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_23 .. :try_end_23} :catch_13
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_23 .. :try_end_23} :catch_12
    .catchall {:try_start_23 .. :try_end_23} :catchall_3

    #@2cd
    .line 718
    :catch_17
    move-exception v0

    #@2ce
    .line 719
    :goto_1e
    const/4 v1, 0x0

    #@2cf
    .line 720
    goto :goto_19

    #@2d0
    .line 721
    :catch_18
    :goto_1f
    const/4 v1, 0x0

    #@2d1
    .line 722
    goto :goto_1a

    #@2d2
    .line 723
    :catch_19
    move-exception v0

    #@2d3
    .line 724
    :goto_20
    const/4 v1, 0x0

    #@2d4
    .line 725
    goto :goto_1b

    #@2d5
    .line 726
    :cond_b
    const/4 v1, 0x0

    #@2d6
    .line 727
    iget-object v3, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 728
    #@2d8
    .line 729
    const/4 v4, 0x3

    #@2d9
    .line 730
    if-ne v0, v4, :cond_c

    .line 731
    #@2db
    .line 732
    :try_start_24
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 733
    .line 734
    #@2de
    .line 735
    iget-object v0, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 736
    #@2e0
    .line 737
    const-string v3, "Skipping app launch break"

    .line 738
    #@2e2
    .line 739
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 740
    .line 741
    #@2e5
    .line 742
    goto :goto_21

    #@2e6
    .line 743
    :cond_c
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 744
    .line 745
    #@2e9
    .line 746
    iget-object v0, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 747
    #@2eb
    .line 748
    const-string v3, "Unknown record type in local database"

    .line 749
    #@2ed
    .line 750
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 751
    .line 752
    #@2f0
    .line 753
    :goto_21
    move-object/from16 v9, v25

    .line 754
    #@2f2
    .line 755
    move-object/from16 v10, v27

    .line 756
    #@2f4
    .line 757
    move-object/from16 v4, v28

    .line 758
    #@2f6
    .line 759
    move-object/from16 v6, v29

    .line 760
    #@2f8
    .line 761
    const/4 v3, 0x2

    #@2f9
    .line 762
    const/16 v39, 0x4

    .line 763
    #@2fb
    .line 764
    const/16 v40, 0x3

    .line 765
    #@2fd
    .line 766
    goto/16 :goto_c

    .line 767
    #@2ff
    .line 768
    :catch_1a
    move-exception v0

    #@300
    .line 769
    move-object/from16 v28, v4

    .line 770
    #@302
    .line 771
    goto :goto_1e

    #@303
    .line 772
    :catch_1b
    move-object/from16 v28, v4

    .line 773
    #@305
    .line 774
    goto :goto_1f

    #@306
    .line 775
    :catch_1c
    move-exception v0

    #@307
    .line 776
    move-object/from16 v28, v4

    .line 777
    #@309
    .line 778
    goto :goto_20

    #@30a
    .line 779
    :catch_1d
    move-exception v0

    #@30b
    .line 780
    move-object/from16 v28, v4

    .line 781
    #@30d
    .line 782
    :goto_22
    move-object/from16 v27, v10

    .line 783
    #@30f
    .line 784
    goto :goto_1e

    #@310
    .line 785
    :catch_1e
    move-object/from16 v28, v4

    .line 786
    #@312
    .line 787
    :goto_23
    move-object/from16 v27, v10

    .line 788
    #@314
    .line 789
    goto :goto_1f

    #@315
    .line 790
    :catch_1f
    move-exception v0

    #@316
    .line 791
    move-object/from16 v28, v4

    .line 792
    #@318
    .line 793
    :goto_24
    move-object/from16 v27, v10

    .line 794
    #@31a
    .line 795
    goto :goto_20

    #@31b
    .line 796
    :catch_20
    move-exception v0

    #@31c
    .line 797
    move-object/from16 v28, v4

    .line 798
    #@31e
    .line 799
    move-object/from16 v25, v9

    .line 800
    #@320
    .line 801
    goto :goto_22

    #@321
    .line 802
    :catch_21
    move-object/from16 v28, v4

    .line 803
    #@323
    .line 804
    move-object/from16 v25, v9

    .line 805
    #@325
    .line 806
    goto :goto_23

    #@326
    .line 807
    :catch_22
    move-exception v0

    #@327
    .line 808
    move-object/from16 v28, v4

    .line 809
    #@329
    .line 810
    move-object/from16 v25, v9

    .line 811
    #@32b
    .line 812
    goto :goto_24

    #@32c
    .line 813
    :cond_d
    move-object/from16 v28, v4

    .line 814
    #@32e
    .line 815
    move-object/from16 v25, v9

    .line 816
    #@330
    .line 817
    move-object/from16 v27, v10

    .line 818
    #@332
    .line 819
    const/4 v1, 0x0

    #@333
    .line 820
    const-string v0, "messages"

    .line 821
    #@335
    .line 822
    const-string v3, "rowid <= ?"

    .line 823
    #@337
    .line 824
    invoke-static/range {v35 .. v36}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 825
    .line 826
    #@33a
    .line 827
    move-result-object v4

    #@33b
    .line 828
    filled-new-array {v4}, [Ljava/lang/String;

    .line 829
    .line 830
    #@33e
    .line 831
    move-result-object v4
    :try_end_24
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_24 .. :try_end_24} :catch_14
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_24 .. :try_end_24} :catch_13
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_24 .. :try_end_24} :catch_12
    .catchall {:try_start_24 .. :try_end_24} :catchall_3

    #@33f
    .line 832
    move-object/from16 v6, v41

    .line 833
    #@341
    .line 834
    :try_start_25
    invoke-virtual {v6, v0, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 835
    .line 836
    #@344
    .line 837
    move-result v0

    #@345
    .line 838
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 839
    .line 840
    #@348
    .line 841
    move-result v3

    #@349
    .line 842
    if-ge v0, v3, :cond_e

    .line 843
    #@34b
    .line 844
    iget-object v0, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 845
    #@34d
    .line 846
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 847
    .line 848
    #@350
    .line 849
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 850
    #@352
    .line 851
    const-string v3, "Fewer entries removed from local database than expected"

    .line 852
    #@354
    .line 853
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 854
    .line 855
    #@357
    .line 856
    goto :goto_25

    #@358
    .line 857
    :catch_23
    move-exception v0

    #@359
    .line 858
    goto :goto_27

    #@35a
    .line 859
    :catch_24
    move-exception v0

    #@35b
    .line 860
    goto :goto_29

    #@35c
    .line 861
    :cond_e
    :goto_25
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 862
    .line 863
    #@35f
    .line 864
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_25
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_25 .. :try_end_25} :catch_24
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_25 .. :try_end_25} :catch_27
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_25 .. :try_end_25} :catch_23
    .catchall {:try_start_25 .. :try_end_25} :catchall_d

    .line 865
    .line 866
    #@362
    .line 867
    invoke-interface/range {v28 .. v28}, Landroid/database/Cursor;->close()V

    .line 868
    .line 869
    #@365
    .line 870
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 871
    .line 872
    #@368
    .line 873
    goto/16 :goto_39

    .line 874
    #@36a
    .line 875
    :goto_26
    move-object/from16 v12, v28

    .line 876
    #@36c
    .line 877
    goto/16 :goto_38

    .line 878
    #@36e
    .line 879
    :catch_25
    move-exception v0

    #@36f
    .line 880
    move-object/from16 v28, v4

    .line 881
    #@371
    .line 882
    move-object/from16 v25, v9

    .line 883
    #@373
    .line 884
    move-object/from16 v27, v10

    .line 885
    #@375
    .line 886
    goto/16 :goto_e

    .line 887
    #@377
    .line 888
    :goto_27
    const/16 v24, 0x5

    .line 889
    #@379
    .line 890
    goto/16 :goto_33

    .line 891
    #@37b
    .line 892
    :catch_26
    move-object/from16 v28, v4

    .line 893
    #@37d
    .line 894
    move-object/from16 v25, v9

    .line 895
    #@37f
    .line 896
    move-object/from16 v27, v10

    .line 897
    #@381
    .line 898
    goto/16 :goto_f

    .line 899
    #@383
    .line 900
    :catch_27
    :goto_28
    const/16 v24, 0x5

    .line 901
    #@385
    .line 902
    goto/16 :goto_34

    .line 903
    #@387
    .line 904
    :catch_28
    move-exception v0

    #@388
    .line 905
    move-object/from16 v28, v4

    .line 906
    #@38a
    .line 907
    move-object/from16 v25, v9

    .line 908
    #@38c
    .line 909
    move-object/from16 v27, v10

    .line 910
    #@38e
    .line 911
    goto/16 :goto_10

    .line 912
    #@390
    .line 913
    :goto_29
    const/16 v24, 0x5

    .line 914
    #@392
    .line 915
    goto/16 :goto_36

    .line 916
    #@394
    .line 917
    :catch_29
    move-exception v0

    #@395
    .line 918
    :goto_2a
    move-object/from16 v27, v10

    .line 919
    #@397
    .line 920
    move-object/from16 v6, v25

    .line 921
    #@399
    .line 922
    const/4 v1, 0x0

    #@39a
    .line 923
    move-object/from16 v25, v9

    .line 924
    #@39c
    .line 925
    const/16 v24, 0x5

    .line 926
    #@39e
    .line 927
    goto :goto_30

    #@39f
    .line 928
    :catch_2a
    :goto_2b
    move-object/from16 v27, v10

    .line 929
    #@3a1
    .line 930
    move-object/from16 v6, v25

    .line 931
    #@3a3
    .line 932
    const/4 v1, 0x0

    #@3a4
    .line 933
    move-object/from16 v25, v9

    .line 934
    #@3a6
    .line 935
    const/16 v24, 0x5

    .line 936
    #@3a8
    .line 937
    goto :goto_31

    #@3a9
    .line 938
    :catch_2b
    move-exception v0

    #@3aa
    .line 939
    :goto_2c
    move-object/from16 v27, v10

    .line 940
    #@3ac
    .line 941
    move-object/from16 v6, v25

    .line 942
    #@3ae
    .line 943
    const/4 v1, 0x0

    #@3af
    .line 944
    move-object/from16 v25, v9

    .line 945
    #@3b1
    .line 946
    const/16 v24, 0x5

    .line 947
    #@3b3
    .line 948
    goto :goto_32

    #@3b4
    .line 949
    :catch_2c
    move-exception v0

    #@3b5
    .line 950
    move-object/from16 v38, v3

    .line 951
    #@3b7
    .line 952
    goto :goto_2a

    #@3b8
    .line 953
    :catch_2d
    move-object/from16 v38, v3

    .line 954
    #@3ba
    .line 955
    goto :goto_2b

    #@3bb
    .line 956
    :catch_2e
    move-exception v0

    #@3bc
    .line 957
    move-object/from16 v38, v3

    .line 958
    #@3be
    .line 959
    goto :goto_2c

    #@3bf
    .line 960
    :catchall_9
    move-exception v0

    #@3c0
    .line 961
    move/from16 v37, v6

    .line 962
    #@3c2
    .line 963
    goto/16 :goto_7

    .line 964
    #@3c4
    .line 965
    :catchall_a
    move-exception v0

    #@3c5
    .line 966
    move-object/from16 v38, v3

    .line 967
    #@3c7
    .line 968
    move/from16 v37, v6

    .line 969
    #@3c9
    .line 970
    move-object/from16 v27, v10

    .line 971
    #@3cb
    .line 972
    move-object/from16 v6, v25

    .line 973
    #@3cd
    .line 974
    const/4 v1, 0x0

    #@3ce
    .line 975
    const/16 v24, 0x5

    .line 976
    #@3d0
    .line 977
    move-object/from16 v25, v9

    .line 978
    #@3d2
    .line 979
    const/4 v4, 0x0

    #@3d3
    .line 980
    :goto_2d
    if-eqz v4, :cond_f

    .line 981
    #@3d5
    .line 982
    :try_start_26
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 983
    .line 984
    #@3d8
    .line 985
    goto :goto_2e

    #@3d9
    .line 986
    :catchall_b
    move-exception v0

    #@3da
    .line 987
    goto :goto_2f

    #@3db
    .line 988
    :catch_2f
    move-exception v0

    #@3dc
    .line 989
    goto :goto_30

    #@3dd
    .line 990
    :catch_30
    move-exception v0

    #@3de
    .line 991
    goto :goto_32

    #@3df
    .line 992
    :cond_f
    :goto_2e
    throw v0
    :try_end_26
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_26 .. :try_end_26} :catch_30
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_26 .. :try_end_26} :catch_31
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_26 .. :try_end_26} :catch_2f
    .catchall {:try_start_26 .. :try_end_26} :catchall_b

    #@3e0
    .line 993
    :goto_2f
    const/4 v12, 0x0

    #@3e1
    .line 994
    goto/16 :goto_38

    .line 995
    #@3e3
    .line 996
    :goto_30
    const/16 v28, 0x0

    .line 997
    #@3e5
    .line 998
    goto :goto_33

    #@3e6
    .line 999
    :catch_31
    :goto_31
    const/16 v28, 0x0

    .line 1000
    #@3e8
    .line 1001
    goto :goto_34

    #@3e9
    .line 1002
    :goto_32
    const/16 v28, 0x0

    .line 1003
    #@3eb
    .line 1004
    goto/16 :goto_36

    .line 1005
    #@3ed
    .line 1006
    :catchall_c
    move-exception v0

    #@3ee
    .line 1007
    const/4 v6, 0x0

    #@3ef
    .line 1008
    goto :goto_2f

    #@3f0
    .line 1009
    :catch_32
    move-exception v0

    #@3f1
    .line 1010
    move-object/from16 v38, v3

    .line 1011
    #@3f3
    .line 1012
    move/from16 v37, v6

    .line 1013
    #@3f5
    .line 1014
    move-object/from16 v25, v9

    .line 1015
    #@3f7
    .line 1016
    move-object/from16 v27, v10

    .line 1017
    #@3f9
    .line 1018
    const/4 v1, 0x0

    #@3fa
    .line 1019
    const/16 v24, 0x5

    .line 1020
    #@3fc
    .line 1021
    const/4 v6, 0x0

    #@3fd
    .line 1022
    goto :goto_30

    #@3fe
    .line 1023
    :goto_33
    if-eqz v6, :cond_10

    .line 1024
    #@400
    .line 1025
    :try_start_27
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 1026
    .line 1027
    #@403
    .line 1028
    move-result v3

    #@404
    .line 1029
    if-eqz v3, :cond_10

    .line 1030
    #@406
    .line 1031
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1032
    .line 1033
    #@409
    .line 1034
    :cond_10
    iget-object v3, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1035
    #@40b
    .line 1036
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1037
    .line 1038
    #@40e
    .line 1039
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1040
    #@410
    .line 1041
    invoke-virtual {v3, v0, v15}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1042
    .line 1043
    #@413
    .line 1044
    const/4 v3, 0x1

    #@414
    .line 1045
    iput-boolean v3, v14, Lax/bd/o1;->Z:Z
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_d

    .line 1046
    #@416
    .line 1047
    if-eqz v28, :cond_11

    .line 1048
    #@418
    .line 1049
    invoke-interface/range {v28 .. v28}, Landroid/database/Cursor;->close()V

    .line 1050
    .line 1051
    #@41b
    .line 1052
    :cond_11
    if-eqz v6, :cond_14

    .line 1053
    #@41d
    .line 1054
    goto :goto_35

    #@41e
    .line 1055
    :catch_33
    move-object/from16 v38, v3

    .line 1056
    #@420
    .line 1057
    move/from16 v37, v6

    .line 1058
    #@422
    .line 1059
    move-object/from16 v25, v9

    .line 1060
    #@424
    .line 1061
    move-object/from16 v27, v10

    .line 1062
    #@426
    .line 1063
    const/4 v1, 0x0

    #@427
    .line 1064
    const/16 v24, 0x5

    .line 1065
    #@429
    .line 1066
    const/4 v6, 0x0

    #@42a
    .line 1067
    goto :goto_31

    #@42b
    .line 1068
    :goto_34
    int-to-long v3, v7

    #@42c
    .line 1069
    :try_start_28
    invoke-static {v3, v4}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_d

    .line 1070
    .line 1071
    #@42f
    .line 1072
    add-int/lit8 v7, v7, 0x14

    .line 1073
    #@431
    .line 1074
    if-eqz v28, :cond_12

    .line 1075
    #@433
    .line 1076
    invoke-interface/range {v28 .. v28}, Landroid/database/Cursor;->close()V

    .line 1077
    .line 1078
    #@436
    .line 1079
    :cond_12
    if-eqz v6, :cond_14

    .line 1080
    #@438
    .line 1081
    :goto_35
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1082
    .line 1083
    #@43b
    .line 1084
    goto :goto_37

    #@43c
    .line 1085
    :catchall_d
    move-exception v0

    #@43d
    .line 1086
    goto/16 :goto_26

    .line 1087
    #@43f
    .line 1088
    :catch_34
    move-exception v0

    #@440
    .line 1089
    move-object/from16 v38, v3

    .line 1090
    #@442
    .line 1091
    move/from16 v37, v6

    .line 1092
    #@444
    .line 1093
    move-object/from16 v25, v9

    .line 1094
    #@446
    .line 1095
    move-object/from16 v27, v10

    .line 1096
    #@448
    .line 1097
    const/4 v1, 0x0

    #@449
    .line 1098
    const/16 v24, 0x5

    .line 1099
    #@44b
    .line 1100
    const/4 v6, 0x0

    #@44c
    .line 1101
    goto :goto_32

    #@44d
    .line 1102
    :goto_36
    :try_start_29
    iget-object v3, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1103
    #@44f
    .line 1104
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1105
    .line 1106
    #@452
    .line 1107
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1108
    #@454
    .line 1109
    invoke-virtual {v3, v0, v15}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1110
    .line 1111
    #@457
    .line 1112
    const/4 v3, 0x1

    #@458
    .line 1113
    iput-boolean v3, v14, Lax/bd/o1;->Z:Z
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_d

    .line 1114
    #@45a
    .line 1115
    if-eqz v28, :cond_13

    .line 1116
    #@45c
    .line 1117
    invoke-interface/range {v28 .. v28}, Landroid/database/Cursor;->close()V

    .line 1118
    .line 1119
    #@45f
    .line 1120
    :cond_13
    if-eqz v6, :cond_14

    .line 1121
    #@461
    .line 1122
    goto :goto_35

    #@462
    .line 1123
    :cond_14
    :goto_37
    add-int/lit8 v6, v37, 0x1

    .line 1124
    #@464
    .line 1125
    move-object/from16 v9, v25

    .line 1126
    #@466
    .line 1127
    move-object/from16 v10, v27

    .line 1128
    #@468
    .line 1129
    move-object/from16 v3, v38

    .line 1130
    #@46a
    .line 1131
    const/4 v4, 0x5

    #@46b
    .line 1132
    goto/16 :goto_3

    .line 1133
    #@46d
    .line 1134
    :goto_38
    if-eqz v12, :cond_15

    .line 1135
    #@46f
    .line 1136
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 1137
    .line 1138
    #@472
    .line 1139
    :cond_15
    if-eqz v6, :cond_16

    .line 1140
    #@474
    .line 1141
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1142
    .line 1143
    #@477
    .line 1144
    :cond_16
    throw v0

    #@478
    .line 1145
    :cond_17
    const/4 v1, 0x0

    #@479
    .line 1146
    iget-object v0, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1147
    #@47b
    .line 1148
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1149
    .line 1150
    #@47e
    .line 1151
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 1152
    #@480
    .line 1153
    const-string v3, "Failed to read events from database in reasonable time"

    .line 1154
    #@482
    .line 1155
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1156
    .line 1157
    #@485
    .line 1158
    goto/16 :goto_2

    .line 1159
    #@487
    .line 1160
    :cond_18
    move-object/from16 v22, v6

    .line 1161
    #@489
    .line 1162
    move-object/from16 v23, v7

    .line 1163
    #@48b
    .line 1164
    const/4 v1, 0x0

    #@48c
    .line 1165
    :goto_39
    if-eqz v12, :cond_19

    .line 1166
    #@48e
    .line 1167
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1168
    .line 1169
    #@491
    .line 1170
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 1171
    .line 1172
    #@494
    .line 1173
    move-result v0

    #@495
    .line 1174
    move v3, v0

    #@496
    .line 1175
    goto :goto_3a

    #@497
    .line 1176
    :cond_19
    const/4 v3, 0x0

    #@498
    .line 1177
    :goto_3a
    const/16 v4, 0x64

    .line 1178
    #@49a
    .line 1179
    if-eqz v2, :cond_1a

    .line 1180
    #@49c
    .line 1181
    if-ge v3, v4, :cond_1a

    .line 1182
    #@49e
    .line 1183
    iget-object v0, v11, Lax/bd/l9;->Y:Ljava/lang/String;

    .line 1184
    #@4a0
    .line 1185
    iget-wide v6, v11, Lax/bd/l9;->s0:J

    .line 1186
    #@4a2
    .line 1187
    new-instance v8, Lax/bd/n1;

    .line 1188
    #@4a4
    .line 1189
    invoke-direct {v8, v2, v0, v6, v7}, Lax/bd/n1;-><init>(Lax/jc/a;Ljava/lang/String;J)V

    .line 1190
    .line 1191
    #@4a7
    .line 1192
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1193
    .line 1194
    #@4aa
    .line 1195
    :cond_1a
    sget-object v0, Lax/bd/a1;->P0:Lax/bd/z0;

    .line 1196
    #@4ac
    .line 1197
    const/4 v10, 0x0

    #@4ad
    .line 1198
    invoke-virtual {v5, v10, v0}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 1199
    .line 1200
    #@4b0
    .line 1201
    move-result v6

    #@4b1
    .line 1202
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 1203
    .line 1204
    #@4b4
    .line 1205
    move-result v7

    #@4b5
    .line 1206
    const/4 v8, 0x0

    #@4b6
    .line 1207
    :goto_3b
    if-ge v8, v7, :cond_25

    .line 1208
    #@4b8
    .line 1209
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1210
    .line 1211
    #@4bb
    .line 1212
    move-result-object v0

    #@4bc
    .line 1213
    check-cast v0, Lax/bd/n1;

    .line 1214
    #@4be
    .line 1215
    iget-object v9, v0, Lax/bd/n1;->a:Lax/jc/a;

    .line 1216
    #@4c0
    .line 1217
    sget-object v12, Lax/bd/a1;->d1:Lax/bd/z0;

    .line 1218
    #@4c2
    .line 1219
    invoke-virtual {v5, v10, v12}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 1220
    .line 1221
    #@4c5
    .line 1222
    move-result v14

    #@4c6
    .line 1223
    if-eqz v14, :cond_1b

    .line 1224
    #@4c8
    .line 1225
    iget-object v10, v0, Lax/bd/n1;->b:Ljava/lang/String;

    .line 1226
    #@4ca
    .line 1227
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1228
    .line 1229
    #@4cd
    .line 1230
    move-result v14

    #@4ce
    .line 1231
    if-nez v14, :cond_1b

    .line 1232
    #@4d0
    .line 1233
    iget-wide v14, v0, Lax/bd/n1;->c:J

    .line 1234
    #@4d2
    .line 1235
    iget-object v0, v11, Lax/bd/l9;->q:Ljava/lang/String;

    .line 1236
    #@4d4
    .line 1237
    iget-object v1, v11, Lax/bd/l9;->X:Ljava/lang/String;

    .line 1238
    #@4d6
    .line 1239
    iget-object v4, v11, Lax/bd/l9;->Z:Ljava/lang/String;

    .line 1240
    #@4d8
    .line 1241
    move-object/from16 v25, v0

    .line 1242
    #@4da
    .line 1243
    move-object/from16 v26, v1

    .line 1244
    #@4dc
    .line 1245
    iget-wide v0, v11, Lax/bd/l9;->n0:J

    .line 1246
    #@4de
    .line 1247
    move-wide/from16 v31, v0

    .line 1248
    #@4e0
    .line 1249
    iget-wide v0, v11, Lax/bd/l9;->o0:J

    .line 1250
    #@4e2
    .line 1251
    move-wide/from16 v33, v0

    .line 1252
    #@4e4
    .line 1253
    iget-object v0, v11, Lax/bd/l9;->p0:Ljava/lang/String;

    .line 1254
    #@4e6
    .line 1255
    iget-boolean v1, v11, Lax/bd/l9;->q0:Z

    .line 1256
    #@4e8
    .line 1257
    move-object/from16 v35, v0

    .line 1258
    #@4ea
    .line 1259
    iget-boolean v0, v11, Lax/bd/l9;->r0:Z

    .line 1260
    #@4ec
    .line 1261
    move/from16 v37, v0

    .line 1262
    #@4ee
    .line 1263
    iget-object v0, v11, Lax/bd/l9;->t0:Ljava/lang/String;

    .line 1264
    #@4f0
    .line 1265
    move-object/from16 v38, v0

    .line 1266
    #@4f2
    .line 1267
    move/from16 v36, v1

    .line 1268
    #@4f4
    .line 1269
    iget-wide v0, v11, Lax/bd/l9;->u0:J

    .line 1270
    #@4f6
    .line 1271
    move-wide/from16 v39, v0

    .line 1272
    #@4f8
    .line 1273
    iget v0, v11, Lax/bd/l9;->v0:I

    .line 1274
    #@4fa
    .line 1275
    iget-boolean v1, v11, Lax/bd/l9;->w0:Z

    .line 1276
    #@4fc
    .line 1277
    move/from16 v41, v0

    .line 1278
    #@4fe
    .line 1279
    iget-boolean v0, v11, Lax/bd/l9;->x0:Z

    .line 1280
    #@500
    .line 1281
    move/from16 v43, v0

    .line 1282
    #@502
    .line 1283
    iget-object v0, v11, Lax/bd/l9;->y0:Ljava/lang/Boolean;

    .line 1284
    #@504
    .line 1285
    move-object/from16 v44, v0

    .line 1286
    #@506
    .line 1287
    move/from16 v42, v1

    .line 1288
    #@508
    .line 1289
    iget-wide v0, v11, Lax/bd/l9;->z0:J

    .line 1290
    #@50a
    .line 1291
    move-wide/from16 v45, v0

    .line 1292
    #@50c
    .line 1293
    iget-object v0, v11, Lax/bd/l9;->A0:Ljava/util/List;

    .line 1294
    #@50e
    .line 1295
    iget-object v1, v11, Lax/bd/l9;->B0:Ljava/lang/String;

    .line 1296
    #@510
    .line 1297
    move-object/from16 v47, v0

    .line 1298
    #@512
    .line 1299
    iget-object v0, v11, Lax/bd/l9;->C0:Ljava/lang/String;

    .line 1300
    #@514
    .line 1301
    move-object/from16 v49, v0

    .line 1302
    #@516
    .line 1303
    iget-object v0, v11, Lax/bd/l9;->D0:Ljava/lang/String;

    .line 1304
    #@518
    .line 1305
    move-object/from16 v50, v0

    .line 1306
    #@51a
    .line 1307
    iget-boolean v0, v11, Lax/bd/l9;->E0:Z

    .line 1308
    #@51c
    .line 1309
    move/from16 v51, v0

    .line 1310
    #@51e
    .line 1311
    move-object/from16 v48, v1

    .line 1312
    #@520
    .line 1313
    iget-wide v0, v11, Lax/bd/l9;->F0:J

    .line 1314
    #@522
    .line 1315
    move-wide/from16 v52, v0

    .line 1316
    #@524
    .line 1317
    iget v0, v11, Lax/bd/l9;->G0:I

    .line 1318
    #@526
    .line 1319
    iget-object v1, v11, Lax/bd/l9;->H0:Ljava/lang/String;

    .line 1320
    #@528
    .line 1321
    move/from16 v54, v0

    .line 1322
    #@52a
    .line 1323
    iget v0, v11, Lax/bd/l9;->I0:I

    .line 1324
    #@52c
    .line 1325
    move/from16 v56, v0

    .line 1326
    #@52e
    .line 1327
    move-object/from16 v55, v1

    .line 1328
    #@530
    .line 1329
    iget-wide v0, v11, Lax/bd/l9;->J0:J

    .line 1330
    #@532
    .line 1331
    move-wide/from16 v57, v0

    .line 1332
    #@534
    .line 1333
    iget-object v0, v11, Lax/bd/l9;->K0:Ljava/lang/String;

    .line 1334
    #@536
    .line 1335
    iget-object v1, v11, Lax/bd/l9;->L0:Ljava/lang/String;

    .line 1336
    #@538
    .line 1337
    move-object/from16 v59, v0

    .line 1338
    #@53a
    .line 1339
    move-object/from16 v60, v1

    .line 1340
    #@53c
    .line 1341
    iget-wide v0, v11, Lax/bd/l9;->M0:J

    .line 1342
    #@53e
    .line 1343
    iget v11, v11, Lax/bd/l9;->N0:I

    .line 1344
    #@540
    .line 1345
    new-instance v24, Lax/bd/l9;

    .line 1346
    #@542
    .line 1347
    move-wide/from16 v61, v0

    .line 1348
    #@544
    .line 1349
    move-object/from16 v30, v4

    .line 1350
    #@546
    .line 1351
    move-object/from16 v27, v10

    .line 1352
    #@548
    .line 1353
    move/from16 v63, v11

    .line 1354
    #@54a
    .line 1355
    move-wide/from16 v28, v14

    .line 1356
    #@54c
    .line 1357
    invoke-direct/range {v24 .. v63}, Lax/bd/l9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJLjava/lang/String;ZZLjava/lang/String;JIZZLjava/lang/Boolean;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;IJLjava/lang/String;Ljava/lang/String;JI)V

    .line 1358
    .line 1359
    #@54f
    .line 1360
    move-object/from16 v11, v24

    .line 1361
    #@551
    .line 1362
    :cond_1b
    instance-of v0, v9, Lax/bd/h0;

    .line 1363
    #@553
    .line 1364
    if-eqz v0, :cond_21

    .line 1365
    #@555
    .line 1366
    if-eqz v6, :cond_1c

    .line 1367
    #@557
    .line 1368
    :try_start_2a
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1369
    .line 1370
    #@55a
    .line 1371
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1372
    .line 1373
    #@55d
    .line 1374
    move-result-wide v14
    :try_end_2a
    .catch Landroid/os/RemoteException; {:try_start_2a .. :try_end_2a} :catch_36

    #@55e
    .line 1375
    :try_start_2b
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1376
    .line 1377
    #@561
    .line 1378
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1379
    .line 1380
    #@564
    .line 1381
    move-result-wide v0
    :try_end_2b
    .catch Landroid/os/RemoteException; {:try_start_2b .. :try_end_2b} :catch_35

    #@565
    .line 1382
    move-wide/from16 v27, v14

    .line 1383
    #@567
    .line 1384
    move-wide v14, v0

    #@568
    .line 1385
    goto :goto_3e

    #@569
    .line 1386
    :catch_35
    move-exception v0

    #@56a
    .line 1387
    move-object/from16 v1, p1

    .line 1388
    #@56c
    .line 1389
    move-wide/from16 v27, v14

    .line 1390
    #@56e
    .line 1391
    move-wide/from16 v14, v19

    .line 1392
    #@570
    .line 1393
    :goto_3c
    move-object/from16 v10, v21

    .line 1394
    #@572
    .line 1395
    move-object/from16 v9, v22

    .line 1396
    #@574
    .line 1397
    move-object/from16 v4, v23

    .line 1398
    #@576
    .line 1399
    :goto_3d
    move/from16 v23, v3

    .line 1400
    #@578
    .line 1401
    goto/16 :goto_43

    .line 1402
    #@57a
    .line 1403
    :catch_36
    move-exception v0

    #@57b
    .line 1404
    move-object/from16 v1, p1

    .line 1405
    #@57d
    .line 1406
    move-wide/from16 v14, v19

    .line 1407
    #@57f
    .line 1408
    move-wide/from16 v27, v14

    .line 1409
    #@581
    .line 1410
    goto :goto_3c

    #@582
    .line 1411
    :cond_1c
    move-wide/from16 v14, v19

    .line 1412
    #@584
    .line 1413
    move-wide/from16 v27, v14

    .line 1414
    #@586
    .line 1415
    :goto_3e
    :try_start_2c
    check-cast v9, Lax/bd/h0;
    :try_end_2c
    .catch Landroid/os/RemoteException; {:try_start_2c .. :try_end_2c} :catch_3c

    .line 1416
    #@588
    .line 1417
    move-object/from16 v1, p1

    .line 1418
    #@58a
    .line 1419
    :try_start_2d
    invoke-interface {v1, v9, v11}, Lax/bd/e1;->T0(Lax/bd/h0;Lax/bd/l9;)V

    .line 1420
    .line 1421
    #@58d
    .line 1422
    if-eqz v6, :cond_1f

    .line 1423
    #@58f
    .line 1424
    invoke-static/range {v23 .. v23}, Lax/bd/d3;->m(Lax/bd/g4;)V
    :try_end_2d
    .catch Landroid/os/RemoteException; {:try_start_2d .. :try_end_2d} :catch_3b

    .line 1425
    .line 1426
    #@592
    .line 1427
    move-object/from16 v4, v23

    .line 1428
    #@594
    .line 1429
    :try_start_2e
    iget-object v0, v4, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 1430
    #@596
    .line 1431
    const-string v9, "Logging telemetry for logEvent from database"

    .line 1432
    #@598
    .line 1433
    invoke-virtual {v0, v9}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_2e
    .catch Landroid/os/RemoteException; {:try_start_2e .. :try_end_2e} :catch_3a

    .line 1434
    .line 1435
    #@59b
    .line 1436
    :try_start_2f
    sget-object v0, Lax/bd/s1;->d:Lax/bd/s1;

    .line 1437
    #@59d
    .line 1438
    if-nez v0, :cond_1d

    .line 1439
    #@59f
    .line 1440
    new-instance v0, Lax/bd/s1;
    :try_end_2f
    .catch Landroid/os/RemoteException; {:try_start_2f .. :try_end_2f} :catch_39

    .line 1441
    #@5a1
    .line 1442
    move-object/from16 v10, v21

    .line 1443
    #@5a3
    .line 1444
    move-object/from16 v9, v22

    .line 1445
    #@5a5
    .line 1446
    :try_start_30
    invoke-direct {v0, v9, v10}, Lax/bd/s1;-><init>(Landroid/content/Context;Lax/bd/d3;)V

    .line 1447
    .line 1448
    #@5a8
    .line 1449
    sput-object v0, Lax/bd/s1;->d:Lax/bd/s1;

    .line 1450
    #@5aa
    .line 1451
    :goto_3f
    move-object/from16 v24, v0

    .line 1452
    #@5ac
    .line 1453
    goto :goto_40

    #@5ad
    .line 1454
    :cond_1d
    move-object/from16 v10, v21

    .line 1455
    #@5af
    .line 1456
    move-object/from16 v9, v22

    .line 1457
    #@5b1
    .line 1458
    goto :goto_3f

    #@5b2
    .line 1459
    :goto_40
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1460
    .line 1461
    #@5b5
    .line 1462
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1463
    .line 1464
    #@5b8
    .line 1465
    move-result-wide v29

    #@5b9
    .line 1466
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1467
    .line 1468
    #@5bc
    .line 1469
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1470
    .line 1471
    #@5bf
    .line 1472
    move-result-wide v21
    :try_end_30
    .catch Landroid/os/RemoteException; {:try_start_30 .. :try_end_30} :catch_38

    #@5c0
    .line 1473
    move/from16 v23, v3

    .line 1474
    #@5c2
    .line 1475
    sub-long v2, v21, v14

    .line 1476
    #@5c4
    .line 1477
    long-to-int v0, v2

    #@5c5
    .line 1478
    const/16 v25, 0x0

    .line 1479
    #@5c7
    .line 1480
    move/from16 v26, v0

    .line 1481
    #@5c9
    .line 1482
    :try_start_31
    invoke-virtual/range {v24 .. v30}, Lax/bd/s1;->a(IIJJ)V
    :try_end_31
    .catch Landroid/os/RemoteException; {:try_start_31 .. :try_end_31} :catch_37

    .line 1483
    .line 1484
    #@5cc
    .line 1485
    :cond_1e
    :goto_41
    move-object/from16 v22, v9

    .line 1486
    #@5ce
    .line 1487
    :goto_42
    const/4 v3, 0x0

    #@5cf
    .line 1488
    goto/16 :goto_44

    .line 1489
    #@5d1
    .line 1490
    :catch_37
    move-exception v0

    #@5d2
    .line 1491
    goto :goto_43

    #@5d3
    .line 1492
    :catch_38
    move-exception v0

    #@5d4
    .line 1493
    goto :goto_3d

    #@5d5
    .line 1494
    :catch_39
    move-exception v0

    #@5d6
    .line 1495
    move-object/from16 v10, v21

    .line 1496
    #@5d8
    .line 1497
    move-object/from16 v9, v22

    .line 1498
    #@5da
    .line 1499
    goto :goto_3d

    #@5db
    .line 1500
    :catch_3a
    move-exception v0

    #@5dc
    .line 1501
    move/from16 v23, v3

    .line 1502
    #@5de
    .line 1503
    move-object/from16 v10, v21

    .line 1504
    #@5e0
    .line 1505
    move-object/from16 v9, v22

    .line 1506
    #@5e2
    .line 1507
    goto :goto_43

    #@5e3
    .line 1508
    :catch_3b
    move-exception v0

    #@5e4
    .line 1509
    goto :goto_3c

    #@5e5
    .line 1510
    :cond_1f
    move-object/from16 v10, v21

    .line 1511
    #@5e7
    .line 1512
    move-object/from16 v4, v23

    .line 1513
    #@5e9
    .line 1514
    move/from16 v23, v3

    .line 1515
    #@5eb
    .line 1516
    goto :goto_42

    #@5ec
    .line 1517
    :catch_3c
    move-exception v0

    #@5ed
    .line 1518
    move-object/from16 v1, p1

    .line 1519
    #@5ef
    .line 1520
    goto :goto_3c

    #@5f0
    .line 1521
    :goto_43
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1522
    .line 1523
    #@5f3
    .line 1524
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1525
    #@5f5
    .line 1526
    const-string v3, "Failed to send event to the service"

    .line 1527
    #@5f7
    .line 1528
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1529
    .line 1530
    #@5fa
    .line 1531
    if-eqz v6, :cond_1e

    .line 1532
    #@5fc
    .line 1533
    cmp-long v0, v27, v19

    .line 1534
    #@5fe
    .line 1535
    if-eqz v0, :cond_1e

    .line 1536
    #@600
    .line 1537
    sget-object v0, Lax/bd/s1;->d:Lax/bd/s1;

    .line 1538
    #@602
    .line 1539
    if-nez v0, :cond_20

    .line 1540
    #@604
    .line 1541
    new-instance v0, Lax/bd/s1;

    .line 1542
    #@606
    .line 1543
    invoke-direct {v0, v9, v10}, Lax/bd/s1;-><init>(Landroid/content/Context;Lax/bd/d3;)V

    .line 1544
    .line 1545
    #@609
    .line 1546
    sput-object v0, Lax/bd/s1;->d:Lax/bd/s1;

    .line 1547
    #@60b
    .line 1548
    :cond_20
    move-object/from16 v24, v0

    .line 1549
    #@60d
    .line 1550
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1551
    .line 1552
    #@610
    .line 1553
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1554
    .line 1555
    #@613
    .line 1556
    move-result-wide v29

    #@614
    .line 1557
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1558
    .line 1559
    #@617
    .line 1560
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1561
    .line 1562
    #@61a
    .line 1563
    move-result-wide v2

    #@61b
    .line 1564
    sub-long/2addr v2, v14

    #@61c
    .line 1565
    long-to-int v0, v2

    #@61d
    .line 1566
    const/16 v25, 0xd

    .line 1567
    #@61f
    .line 1568
    move/from16 v26, v0

    .line 1569
    #@621
    .line 1570
    invoke-virtual/range {v24 .. v30}, Lax/bd/s1;->a(IIJJ)V

    .line 1571
    .line 1572
    #@624
    .line 1573
    goto :goto_41

    #@625
    .line 1574
    :cond_21
    move-object/from16 v1, p1

    .line 1575
    #@627
    .line 1576
    move-object/from16 v10, v21

    .line 1577
    #@629
    .line 1578
    move-object/from16 v4, v23

    .line 1579
    #@62b
    .line 1580
    move/from16 v23, v3

    .line 1581
    #@62d
    .line 1582
    instance-of v0, v9, Lax/bd/f9;

    .line 1583
    #@62f
    .line 1584
    if-eqz v0, :cond_22

    .line 1585
    #@631
    .line 1586
    :try_start_32
    check-cast v9, Lax/bd/f9;

    .line 1587
    #@633
    .line 1588
    invoke-interface {v1, v9, v11}, Lax/bd/e1;->R0(Lax/bd/f9;Lax/bd/l9;)V
    :try_end_32
    .catch Landroid/os/RemoteException; {:try_start_32 .. :try_end_32} :catch_3d

    .line 1589
    .line 1590
    #@636
    .line 1591
    goto :goto_42

    #@637
    .line 1592
    :catch_3d
    move-exception v0

    #@638
    .line 1593
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1594
    .line 1595
    #@63b
    .line 1596
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1597
    #@63d
    .line 1598
    const-string v3, "Failed to send user property to the service"

    .line 1599
    #@63f
    .line 1600
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1601
    .line 1602
    #@642
    .line 1603
    goto :goto_42

    #@643
    .line 1604
    :cond_22
    instance-of v0, v9, Lax/bd/h;

    .line 1605
    #@645
    .line 1606
    if-eqz v0, :cond_23

    .line 1607
    #@647
    .line 1608
    :try_start_33
    check-cast v9, Lax/bd/h;

    .line 1609
    #@649
    .line 1610
    invoke-interface {v1, v9, v11}, Lax/bd/e1;->Q0(Lax/bd/h;Lax/bd/l9;)V
    :try_end_33
    .catch Landroid/os/RemoteException; {:try_start_33 .. :try_end_33} :catch_3e

    .line 1611
    .line 1612
    #@64c
    .line 1613
    goto :goto_42

    #@64d
    .line 1614
    :catch_3e
    move-exception v0

    #@64e
    .line 1615
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1616
    .line 1617
    #@651
    .line 1618
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1619
    #@653
    .line 1620
    const-string v3, "Failed to send conditional user property to the service"

    .line 1621
    #@655
    .line 1622
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1623
    .line 1624
    #@658
    .line 1625
    goto/16 :goto_42

    .line 1626
    #@65a
    .line 1627
    :cond_23
    iget-object v0, v10, Lax/bd/d3;->Z:Lax/bd/l;

    .line 1628
    #@65c
    .line 1629
    const/4 v3, 0x0

    #@65d
    .line 1630
    invoke-virtual {v0, v3, v12}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 1631
    .line 1632
    #@660
    .line 1633
    move-result v0

    #@661
    .line 1634
    if-eqz v0, :cond_24

    .line 1635
    #@663
    .line 1636
    instance-of v0, v9, Lax/bd/f0;

    .line 1637
    #@665
    .line 1638
    if-eqz v0, :cond_24

    .line 1639
    #@667
    .line 1640
    :try_start_34
    check-cast v9, Lax/bd/f0;

    .line 1641
    #@669
    .line 1642
    invoke-virtual {v9}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 1643
    .line 1644
    #@66c
    .line 1645
    move-result-object v0

    #@66d
    .line 1646
    invoke-interface {v1, v0, v11}, Lax/bd/e1;->N0(Landroid/os/Bundle;Lax/bd/l9;)V
    :try_end_34
    .catch Landroid/os/RemoteException; {:try_start_34 .. :try_end_34} :catch_3f

    .line 1647
    .line 1648
    #@670
    .line 1649
    goto :goto_44

    #@671
    .line 1650
    :catch_3f
    move-exception v0

    #@672
    .line 1651
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1652
    .line 1653
    #@675
    .line 1654
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1655
    #@677
    .line 1656
    const-string v9, "Failed to send default event parameters to the service"

    .line 1657
    #@679
    .line 1658
    invoke-virtual {v2, v0, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1659
    .line 1660
    #@67c
    .line 1661
    goto :goto_44

    #@67d
    .line 1662
    :cond_24
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1663
    .line 1664
    #@680
    .line 1665
    iget-object v0, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 1666
    #@682
    .line 1667
    const-string v2, "Discarding data. Unrecognized parcel type."

    .line 1668
    #@684
    .line 1669
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1670
    .line 1671
    #@687
    .line 1672
    :goto_44
    add-int/lit8 v8, v8, 0x1

    .line 1673
    #@689
    .line 1674
    move-object/from16 v2, p2

    .line 1675
    #@68b
    .line 1676
    move-object/from16 v21, v10

    .line 1677
    #@68d
    .line 1678
    const/4 v1, 0x0

    #@68e
    .line 1679
    move-object v10, v3

    #@68f
    .line 1680
    move/from16 v3, v23

    .line 1681
    #@691
    .line 1682
    move-object/from16 v23, v4

    .line 1683
    #@693
    .line 1684
    const/16 v4, 0x64

    .line 1685
    #@695
    .line 1686
    goto/16 :goto_3b

    .line 1687
    #@697
    .line 1688
    :cond_25
    move-object/from16 v1, p1

    .line 1689
    #@699
    .line 1690
    move-object/from16 v10, v21

    .line 1691
    #@69b
    .line 1692
    move-object/from16 v4, v23

    .line 1693
    #@69d
    .line 1694
    move/from16 v23, v3

    .line 1695
    #@69f
    .line 1696
    add-int/lit8 v12, p3, 0x1

    .line 1697
    #@6a1
    .line 1698
    move-object/from16 v3, p0

    .line 1699
    #@6a3
    .line 1700
    move-object/from16 v2, p2

    .line 1701
    #@6a5
    .line 1702
    move-object v7, v4

    #@6a6
    .line 1703
    move-object v4, v10

    #@6a7
    .line 1704
    move-object/from16 v8, v18

    .line 1705
    #@6a9
    .line 1706
    move-object/from16 v6, v22

    .line 1707
    #@6ab
    .line 1708
    move/from16 v0, v23

    .line 1709
    #@6ad
    .line 1710
    const/16 v10, 0x64

    .line 1711
    #@6af
    .line 1712
    goto/16 :goto_0

    .line 1713
    #@6b1
    .line 1714
    :cond_26
    return-void
.end method

.method public final B(Lax/bd/h;)V
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v0, Lax/bd/d3;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v0}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v0

    #@11
    .line 18
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    check-cast v1, Lax/bd/d3;

    .line 21
    #@15
    .line 22
    iget-object v2, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 23
    #@17
    .line 24
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-static {p1}, Lax/bd/j9;->O(Landroid/os/Parcelable;)[B

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v2

    #@1e
    .line 31
    array-length v3, v2

    #@1f
    .line 32
    const/high16 v4, 0x20000

    .line 33
    #@21
    .line 34
    if-le v3, v4, :cond_0

    .line 35
    #@23
    .line 36
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 37
    #@25
    .line 38
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 39
    .line 40
    #@28
    .line 41
    iget-object v0, v0, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 42
    #@2a
    .line 43
    const-string v1, "Conditional user property too long for local database. Sending directly to service"

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 46
    .line 47
    #@2f
    .line 48
    const/4 v0, 0x0

    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_0
    const/4 v1, 0x2

    #@32
    .line 51
    invoke-virtual {v0, v1, v2}, Lax/bd/o1;->p(I[B)Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v0

    #@36
    .line 55
    :goto_0
    new-instance v1, Lax/bd/h;

    .line 56
    #@38
    .line 57
    invoke-direct {v1, p1}, Lax/bd/h;-><init>(Lax/bd/h;)V

    .line 58
    .line 59
    #@3b
    .line 60
    const/4 p1, 0x1

    #@3c
    .line 61
    invoke-virtual {p0, p1}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object p1

    #@40
    .line 65
    new-instance v2, Lax/bd/c7;

    .line 66
    #@42
    .line 67
    invoke-direct {v2, p0, p1, v0, v1}, Lax/bd/c7;-><init>(Lax/bd/k7;Lax/bd/l9;ZLax/bd/h;)V

    .line 68
    .line 69
    #@45
    .line 70
    invoke-virtual {p0, v2}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    #@48
    .line 73
    return-void
.end method

.method public final l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method

.method public final m(Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    const/4 v0, 0x0

    #@7
    .line 8
    invoke-virtual {p0, v0}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    new-instance v1, Lax/bd/v6;

    .line 13
    #@d
    .line 14
    invoke-direct {v1, p0, p1, v0}, Lax/bd/v6;-><init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Lax/bd/l9;)V

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {p0, v1}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    #@13
    .line 20
    return-void
.end method

.method public final n(Landroid/os/Bundle;)V
    .locals 7

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    new-instance v4, Lax/bd/f0;

    .line 8
    #@8
    .line 9
    invoke-direct {v4, p1}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {p0}, Lax/bd/k7;->u()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v0, Lax/bd/d3;

    .line 18
    #@12
    .line 19
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 20
    #@14
    .line 21
    const/4 v2, 0x0

    #@15
    .line 22
    sget-object v3, Lax/bd/a1;->d1:Lax/bd/z0;

    .line 23
    #@17
    .line 24
    invoke-virtual {v1, v2, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v1

    #@1b
    .line 28
    const/4 v2, 0x0

    #@1c
    .line 29
    if-eqz v1, :cond_2

    .line 30
    #@1e
    .line 31
    invoke-virtual {v0}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v0

    #@22
    .line 35
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    check-cast v1, Lax/bd/d3;

    .line 38
    #@26
    .line 39
    iget-object v3, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 40
    #@28
    .line 41
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 42
    #@2a
    .line 43
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 44
    .line 45
    #@2d
    .line 46
    invoke-static {v4}, Lax/bd/j9;->O(Landroid/os/Parcelable;)[B

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v3

    #@31
    .line 50
    if-nez v3, :cond_0

    .line 51
    #@33
    .line 52
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 53
    .line 54
    #@36
    .line 55
    iget-object v0, v1, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 56
    #@38
    .line 57
    const-string v1, "Null default event parameters; not writing to database"

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    :goto_0
    const/4 v0, 0x0

    #@3e
    .line 63
    goto :goto_1

    #@3f
    .line 64
    :cond_0
    array-length v5, v3

    #@40
    .line 65
    const/high16 v6, 0x20000

    .line 66
    #@42
    .line 67
    if-le v5, v6, :cond_1

    .line 68
    #@44
    .line 69
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 70
    .line 71
    #@47
    .line 72
    iget-object v0, v1, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 73
    #@49
    .line 74
    const-string v1, "Default event parameters too long for local database. Sending directly to service"

    .line 75
    #@4b
    .line 76
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 77
    .line 78
    #@4e
    .line 79
    goto :goto_0

    #@4f
    .line 80
    :cond_1
    const/4 v1, 0x4

    #@50
    .line 81
    invoke-virtual {v0, v1, v3}, Lax/bd/o1;->p(I[B)Z

    .line 82
    .line 83
    #@53
    .line 84
    move-result v0

    #@54
    .line 85
    :goto_1
    if-eqz v0, :cond_2

    .line 86
    #@56
    .line 87
    const/4 v0, 0x1

    #@57
    .line 88
    const/4 v3, 0x1

    #@58
    .line 89
    goto :goto_2

    #@59
    .line 90
    :cond_2
    const/4 v3, 0x0

    #@5a
    .line 91
    :goto_2
    invoke-virtual {p0, v2}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v2

    #@5e
    .line 95
    new-instance v0, Lax/bd/x6;

    .line 96
    #@60
    .line 97
    move-object v1, p0

    #@61
    .line 98
    move-object v5, p1

    #@62
    .line 99
    invoke-direct/range {v0 .. v5}, Lax/bd/x6;-><init>(Lax/bd/k7;Lax/bd/l9;ZLax/bd/f0;Landroid/os/Bundle;)V

    .line 100
    .line 101
    #@65
    .line 102
    invoke-virtual {p0, v0}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 103
    .line 104
    #@68
    .line 105
    return-void
.end method

.method public final o()V
    .locals 9

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/k7;->z()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-eqz v0, :cond_0

    .line 12
    #@c
    .line 13
    goto/16 :goto_1

    .line 14
    #@e
    .line 15
    :cond_0
    invoke-virtual {p0}, Lax/bd/k7;->p()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    if-nez v0, :cond_4

    .line 20
    #@14
    .line 21
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    check-cast v0, Lax/bd/d3;

    .line 24
    #@18
    .line 25
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v1}, Lax/bd/l;->l()Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v1

    #@1e
    .line 31
    if-nez v1, :cond_3

    .line 32
    #@20
    .line 33
    iget-object v1, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 34
    #@22
    .line 35
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v1

    #@26
    .line 39
    new-instance v2, Landroid/content/Intent;

    .line 40
    #@28
    .line 41
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 42
    .line 43
    #@2b
    .line 44
    iget-object v3, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 45
    #@2d
    .line 46
    const-string v4, "com.google.android.gms.measurement.AppMeasurementService"

    .line 47
    #@2f
    .line 48
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v2

    #@33
    .line 52
    const/high16 v3, 0x10000

    .line 53
    #@35
    .line 54
    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v1

    #@39
    .line 58
    if-eqz v1, :cond_2

    .line 59
    #@3b
    .line 60
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v1

    #@3f
    .line 64
    if-nez v1, :cond_2

    .line 65
    #@41
    .line 66
    new-instance v5, Landroid/content/Intent;

    .line 67
    #@43
    .line 68
    const-string v1, "com.google.android.gms.measurement.START"

    .line 69
    #@45
    .line 70
    invoke-direct {v5, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    #@48
    .line 73
    new-instance v1, Landroid/content/ComponentName;

    .line 74
    #@4a
    .line 75
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 76
    #@4c
    .line 77
    const-string v2, "com.google.android.gms.measurement.AppMeasurementService"

    .line 78
    #@4e
    .line 79
    invoke-direct {v1, v0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 80
    .line 81
    #@51
    .line 82
    invoke-virtual {v5, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 83
    .line 84
    #@54
    .line 85
    iget-object v1, p0, Lax/bd/k7;->Y:Lax/bd/j7;

    .line 86
    #@56
    .line 87
    iget-object v0, v1, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 88
    #@58
    .line 89
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 90
    .line 91
    #@5b
    .line 92
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 93
    #@5d
    .line 94
    check-cast v0, Lax/bd/d3;

    .line 95
    #@5f
    .line 96
    iget-object v3, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 97
    #@61
    .line 98
    invoke-static {}, Lax/mc/a;->a()Lax/mc/a;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v2

    #@65
    .line 102
    monitor-enter v1

    #@66
    .line 103
    :try_start_0
    iget-boolean v0, v1, Lax/bd/j7;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    #@68
    .line 105
    iget-object v4, v1, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 106
    #@6a
    .line 107
    iget-object v6, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 108
    #@6c
    .line 109
    check-cast v6, Lax/bd/d3;

    .line 110
    #@6e
    .line 111
    if-eqz v0, :cond_1

    .line 112
    #@70
    .line 113
    :try_start_1
    iget-object v0, v6, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 114
    #@72
    .line 115
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 116
    .line 117
    #@75
    .line 118
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 119
    #@77
    .line 120
    const-string v2, "Connection attempt already in progress"

    .line 121
    #@79
    .line 122
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 123
    .line 124
    #@7c
    .line 125
    monitor-exit v1

    #@7d
    .line 126
    return-void

    #@7e
    .line 127
    :catchall_0
    move-exception v0

    #@7f
    .line 128
    goto :goto_0

    #@80
    .line 129
    :cond_1
    iget-object v0, v6, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 130
    #@82
    .line 131
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 132
    .line 133
    #@85
    .line 134
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 135
    #@87
    .line 136
    const-string v6, "Using local app measurement service"

    .line 137
    #@89
    .line 138
    invoke-virtual {v0, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 139
    .line 140
    #@8c
    .line 141
    const/4 v0, 0x1

    #@8d
    .line 142
    iput-boolean v0, v1, Lax/bd/j7;->q:Z

    .line 143
    #@8f
    .line 144
    iget-object v6, v4, Lax/bd/k7;->Y:Lax/bd/j7;

    .line 145
    #@91
    .line 146
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    #@94
    .line 149
    move-result-object v0

    #@95
    .line 150
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 151
    .line 152
    #@98
    .line 153
    move-result-object v4

    #@99
    .line 154
    const/4 v8, 0x0

    #@9a
    .line 155
    const/16 v7, 0x81

    .line 156
    #@9c
    .line 157
    invoke-virtual/range {v2 .. v8}, Lax/mc/a;->c(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/content/ServiceConnection;ILjava/util/concurrent/Executor;)Z

    .line 158
    .line 159
    #@9f
    .line 160
    monitor-exit v1

    #@a0
    .line 161
    return-void

    #@a1
    .line 162
    :goto_0
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@a2
    .line 163
    throw v0

    #@a3
    .line 164
    :cond_2
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 165
    #@a5
    .line 166
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 167
    .line 168
    #@a8
    .line 169
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 170
    #@aa
    .line 171
    const-string v1, "Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest"

    .line 172
    #@ac
    .line 173
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 174
    .line 175
    #@af
    .line 176
    :cond_3
    :goto_1
    return-void

    #@b0
    .line 177
    :cond_4
    iget-object v0, p0, Lax/bd/k7;->Y:Lax/bd/j7;

    .line 178
    #@b2
    .line 179
    invoke-virtual {v0}, Lax/bd/j7;->a()V

    .line 180
    .line 181
    #@b5
    .line 182
    return-void
.end method

.method public final p()Z
    .locals 8

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/k7;->n0:Ljava/lang/Boolean;

    .line 8
    #@8
    .line 9
    if-nez v0, :cond_d

    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast v0, Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object v1, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 22
    #@16
    .line 23
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v1}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v2

    #@20
    .line 33
    const-string v3, "use_service"

    .line 34
    #@22
    .line 35
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result v2

    #@26
    .line 39
    const/4 v4, 0x0

    #@27
    .line 40
    if-nez v2, :cond_0

    .line 41
    #@29
    .line 42
    const/4 v1, 0x0

    #@2a
    .line 43
    goto :goto_0

    #@2b
    .line 44
    :cond_0
    invoke-virtual {v1}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v1

    #@2f
    .line 48
    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v1

    #@33
    .line 52
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v1

    #@37
    .line 56
    :goto_0
    const/4 v2, 0x1

    #@38
    .line 57
    if-eqz v1, :cond_1

    .line 58
    #@3a
    .line 59
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v5

    #@3e
    .line 63
    if-eqz v5, :cond_1

    .line 64
    #@40
    .line 65
    goto/16 :goto_6

    .line 66
    #@42
    .line 67
    :cond_1
    iget-object v5, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    check-cast v5, Lax/bd/d3;

    .line 70
    #@46
    .line 71
    invoke-virtual {v5}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v5

    #@4a
    .line 75
    invoke-virtual {v5}, Lax/bd/d1;->j()V

    .line 76
    .line 77
    #@4d
    .line 78
    iget v5, v5, Lax/bd/l1;->v0:I

    .line 79
    #@4f
    .line 80
    if-ne v5, v2, :cond_2

    .line 81
    #@51
    .line 82
    :goto_1
    const/4 v4, 0x1

    #@52
    .line 83
    goto/16 :goto_4

    .line 84
    #@54
    .line 85
    :cond_2
    iget-object v5, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 86
    #@56
    .line 87
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 88
    .line 89
    #@59
    .line 90
    iget-object v5, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 91
    #@5b
    .line 92
    const-string v6, "Checking service availability"

    .line 93
    #@5d
    .line 94
    invoke-virtual {v5, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 95
    .line 96
    #@60
    .line 97
    iget-object v5, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 98
    #@62
    .line 99
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 100
    .line 101
    #@65
    .line 102
    iget-object v5, v5, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 103
    #@67
    .line 104
    check-cast v5, Lax/bd/d3;

    .line 105
    #@69
    .line 106
    sget-object v6, Lax/fc/g;->b:Lax/fc/g;

    .line 107
    #@6b
    .line 108
    iget-object v5, v5, Lax/bd/d3;->q:Landroid/content/Context;

    .line 109
    #@6d
    .line 110
    const v7, 0xbdfcb8

    .line 111
    .line 112
    #@70
    .line 113
    invoke-virtual {v6, v5, v7}, Lax/fc/g;->b(Landroid/content/Context;I)I

    .line 114
    .line 115
    #@73
    .line 116
    move-result v5

    #@74
    .line 117
    if-eqz v5, :cond_a

    .line 118
    #@76
    .line 119
    if-eq v5, v2, :cond_9

    .line 120
    #@78
    .line 121
    const/4 v6, 0x2

    #@79
    .line 122
    if-eq v5, v6, :cond_6

    .line 123
    #@7b
    .line 124
    const/4 v1, 0x3

    #@7c
    .line 125
    if-eq v5, v1, :cond_5

    .line 126
    #@7e
    .line 127
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 128
    #@80
    .line 129
    const/16 v6, 0x9

    .line 130
    #@82
    .line 131
    if-eq v5, v6, :cond_4

    .line 132
    #@84
    .line 133
    const/16 v6, 0x12

    .line 134
    #@86
    .line 135
    if-eq v5, v6, :cond_3

    .line 136
    #@88
    .line 137
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 138
    .line 139
    #@8b
    .line 140
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 141
    #@8d
    .line 142
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    #@90
    .line 145
    move-result-object v2

    #@91
    .line 146
    const-string v5, "Unexpected service status"

    .line 147
    #@93
    .line 148
    invoke-virtual {v1, v2, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    #@96
    .line 151
    :goto_2
    const/4 v2, 0x0

    #@97
    .line 152
    goto :goto_4

    #@98
    .line 153
    :cond_3
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 154
    .line 155
    #@9b
    .line 156
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 157
    #@9d
    .line 158
    const-string v4, "Service updating"

    .line 159
    #@9f
    .line 160
    invoke-virtual {v1, v4}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 161
    .line 162
    #@a2
    .line 163
    goto :goto_1

    #@a3
    .line 164
    :cond_4
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 165
    .line 166
    #@a6
    .line 167
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 168
    #@a8
    .line 169
    const-string v2, "Service invalid"

    .line 170
    #@aa
    .line 171
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 172
    .line 173
    #@ad
    .line 174
    goto :goto_2

    #@ae
    .line 175
    :cond_5
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 176
    #@b0
    .line 177
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 178
    .line 179
    #@b3
    .line 180
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 181
    #@b5
    .line 182
    const-string v2, "Service disabled"

    .line 183
    #@b7
    .line 184
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 185
    .line 186
    #@ba
    .line 187
    goto :goto_2

    #@bb
    .line 188
    :cond_6
    iget-object v5, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 189
    #@bd
    .line 190
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 191
    .line 192
    #@c0
    .line 193
    iget-object v5, v5, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 194
    #@c2
    .line 195
    const-string v6, "Service container out of date"

    .line 196
    #@c4
    .line 197
    invoke-virtual {v5, v6}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 198
    .line 199
    #@c7
    .line 200
    iget-object v5, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 201
    #@c9
    .line 202
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 203
    .line 204
    #@cc
    .line 205
    invoke-virtual {v5}, Lax/bd/j9;->Q()I

    .line 206
    .line 207
    #@cf
    .line 208
    move-result v5

    #@d0
    .line 209
    const/16 v6, 0x4423

    .line 210
    #@d2
    .line 211
    if-ge v5, v6, :cond_7

    .line 212
    #@d4
    .line 213
    goto :goto_4

    #@d5
    .line 214
    :cond_7
    if-nez v1, :cond_8

    .line 215
    #@d7
    .line 216
    goto :goto_3

    #@d8
    .line 217
    :cond_8
    const/4 v2, 0x0

    #@d9
    .line 218
    :goto_3
    move v4, v2

    #@da
    .line 219
    goto :goto_2

    #@db
    .line 220
    :cond_9
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 221
    #@dd
    .line 222
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 223
    .line 224
    #@e0
    .line 225
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 226
    #@e2
    .line 227
    const-string v5, "Service missing"

    .line 228
    #@e4
    .line 229
    invoke-virtual {v1, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 230
    .line 231
    #@e7
    .line 232
    goto :goto_4

    #@e8
    .line 233
    :cond_a
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 234
    #@ea
    .line 235
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 236
    .line 237
    #@ed
    .line 238
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 239
    #@ef
    .line 240
    const-string v4, "Service available"

    .line 241
    #@f1
    .line 242
    invoke-virtual {v1, v4}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 243
    .line 244
    #@f4
    .line 245
    goto/16 :goto_1

    .line 246
    #@f6
    .line 247
    :goto_4
    if-nez v4, :cond_b

    .line 248
    #@f8
    .line 249
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 250
    #@fa
    .line 251
    invoke-virtual {v1}, Lax/bd/l;->l()Z

    .line 252
    .line 253
    #@fd
    .line 254
    move-result v1

    #@fe
    .line 255
    if-eqz v1, :cond_b

    .line 256
    #@100
    .line 257
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 258
    #@102
    .line 259
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 260
    .line 261
    #@105
    .line 262
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 263
    #@107
    .line 264
    const-string v1, "No way to upload. Consider using the full version of Analytics"

    .line 265
    #@109
    .line 266
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 267
    .line 268
    #@10c
    .line 269
    goto :goto_5

    #@10d
    .line 270
    :cond_b
    if-eqz v2, :cond_c

    .line 271
    #@10f
    .line 272
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 273
    #@111
    .line 274
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 275
    .line 276
    #@114
    .line 277
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 278
    .line 279
    #@117
    .line 280
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 281
    .line 282
    #@11a
    .line 283
    move-result-object v0

    #@11b
    .line 284
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 285
    .line 286
    #@11e
    .line 287
    move-result-object v0

    #@11f
    .line 288
    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 289
    .line 290
    #@122
    .line 291
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 292
    .line 293
    #@125
    .line 294
    :cond_c
    :goto_5
    move v2, v4

    #@126
    .line 295
    :goto_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 296
    .line 297
    #@129
    .line 298
    move-result-object v0

    #@12a
    .line 299
    iput-object v0, p0, Lax/bd/k7;->n0:Ljava/lang/Boolean;

    .line 300
    #@12c
    .line 301
    :cond_d
    iget-object v0, p0, Lax/bd/k7;->n0:Ljava/lang/Boolean;

    .line 302
    #@12e
    .line 303
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 304
    .line 305
    #@131
    .line 306
    move-result v0

    #@132
    .line 307
    return v0
.end method

.method public final q()V
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/k7;->Y:Lax/bd/j7;

    .line 8
    #@8
    .line 9
    iget-object v1, v0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 10
    #@a
    .line 11
    if-eqz v1, :cond_1

    .line 12
    #@c
    .line 13
    iget-object v1, v0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 14
    #@e
    .line 15
    invoke-virtual {v1}, Lax/ic/b;->a()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v1

    #@12
    .line 19
    if-nez v1, :cond_0

    .line 20
    #@14
    .line 21
    iget-object v1, v0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 22
    #@16
    .line 23
    invoke-virtual {v1}, Lax/ic/b;->f()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v1

    #@1a
    .line 27
    if-eqz v1, :cond_1

    .line 28
    #@1c
    .line 29
    :cond_0
    iget-object v1, v0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v1}, Lax/ic/b;->b()V

    .line 32
    .line 33
    #@21
    .line 34
    :cond_1
    const/4 v1, 0x0

    #@22
    .line 35
    iput-object v1, v0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 36
    #@24
    .line 37
    :try_start_0
    invoke-static {}, Lax/mc/a;->a()Lax/mc/a;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v2

    #@28
    .line 41
    iget-object v3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 42
    #@2a
    .line 43
    check-cast v3, Lax/bd/d3;

    .line 44
    #@2c
    .line 45
    iget-object v3, v3, Lax/bd/d3;->q:Landroid/content/Context;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v2, v3, v0}, Lax/mc/a;->b(Landroid/content/Context;Landroid/content/ServiceConnection;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    #@31
    .line 50
    :catch_0
    iput-object v1, p0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 51
    #@33
    .line 52
    return-void
.end method

.method public final r()Z
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/k7;->p()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-eqz v0, :cond_1

    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v0, Lax/bd/d3;

    .line 16
    #@10
    .line 17
    iget-object v0, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 18
    #@12
    .line 19
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v0}, Lax/bd/j9;->Q()I

    .line 23
    .line 24
    #@18
    .line 25
    move-result v0

    #@19
    .line 26
    sget-object v1, Lax/bd/a1;->K0:Lax/bd/z0;

    .line 27
    #@1b
    .line 28
    const/4 v2, 0x0

    #@1c
    .line 29
    invoke-virtual {v1, v2}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    check-cast v1, Ljava/lang/Integer;

    .line 34
    #@22
    .line 35
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    #@25
    .line 38
    move-result v1

    #@26
    .line 39
    if-lt v0, v1, :cond_0

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_0
    const/4 v0, 0x0

    #@2a
    .line 43
    return v0

    #@2b
    .line 44
    :cond_1
    :goto_0
    const/4 v0, 0x1

    #@2c
    .line 45
    return v0
.end method

.method public final s()Z
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/k7;->p()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-eqz v0, :cond_1

    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v0, Lax/bd/d3;

    .line 16
    #@10
    .line 17
    iget-object v0, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 18
    #@12
    .line 19
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v0}, Lax/bd/j9;->Q()I

    .line 23
    .line 24
    #@18
    .line 25
    move-result v0

    #@19
    .line 26
    const v1, 0x3ae30

    .line 27
    .line 28
    #@1c
    .line 29
    if-lt v0, v1, :cond_0

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_0
    const/4 v0, 0x0

    #@20
    .line 33
    return v0

    #@21
    .line 34
    :cond_1
    :goto_0
    const/4 v0, 0x1

    #@22
    .line 35
    return v0
.end method

.method public final t(Landroid/content/ComponentName;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    const/4 v0, 0x0

    #@8
    .line 9
    iput-object v0, p0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast v0, Lax/bd/d3;

    .line 14
    #@e
    .line 15
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 21
    #@15
    .line 22
    const-string v1, "Disconnected from device MeasurementService"

    .line 23
    #@17
    .line 24
    invoke-virtual {v0, p1, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-virtual {p0}, Lax/bd/k7;->o()V

    .line 31
    .line 32
    #@20
    .line 33
    :cond_0
    return-void
.end method

.method public final u()V
    .locals 1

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
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final v()V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/k7;->q0:Lax/bd/b8;

    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    #@b
    .line 12
    move-result-wide v1

    #@c
    .line 13
    iput-wide v1, v0, Lax/bd/b8;->a:J

    .line 14
    #@e
    .line 15
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v0, Lax/bd/d3;

    .line 18
    #@12
    .line 19
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 20
    #@14
    .line 21
    sget-object v0, Lax/bd/a1;->Z:Lax/bd/z0;

    .line 22
    #@16
    .line 23
    const/4 v1, 0x0

    #@17
    .line 24
    invoke-virtual {v0, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v0

    #@1b
    .line 28
    check-cast v0, Ljava/lang/Long;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    #@20
    .line 33
    move-result-wide v0

    #@21
    .line 34
    iget-object v2, p0, Lax/bd/k7;->o0:Lax/bd/e5;

    .line 35
    #@23
    .line 36
    invoke-virtual {v2, v0, v1}, Lax/bd/y;->b(J)V

    .line 37
    .line 38
    #@26
    .line 39
    return-void
.end method

.method public final w(Ljava/lang/Runnable;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/k7;->z()Z

    .line 5
    .line 6
    #@6
    .line 7
    move-result v0

    #@7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    #@9
    .line 10
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 11
    .line 12
    #@c
    .line 13
    return-void

    #@d
    .line 14
    :cond_0
    iget-object v0, p0, Lax/bd/k7;->r0:Ljava/util/ArrayList;

    .line 15
    #@f
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    #@12
    .line 19
    move-result v1

    #@13
    .line 20
    int-to-long v1, v1

    #@14
    .line 21
    iget-object v3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    check-cast v3, Lax/bd/d3;

    .line 24
    #@18
    .line 25
    iget-object v4, v3, Lax/bd/d3;->Z:Lax/bd/l;

    .line 26
    #@1a
    .line 27
    const-wide/16 v4, 0x3e8

    .line 28
    #@1c
    .line 29
    cmp-long v6, v1, v4

    .line 30
    #@1e
    .line 31
    if-ltz v6, :cond_1

    .line 32
    #@20
    .line 33
    iget-object p1, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 34
    #@22
    .line 35
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 39
    #@27
    .line 40
    const-string v0, "Discarding data. Max runnable queue size reached"

    .line 41
    #@29
    .line 42
    invoke-virtual {p1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    return-void

    #@2d
    .line 46
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    #@30
    .line 49
    iget-object p1, p0, Lax/bd/k7;->s0:Lax/bd/z6;

    .line 50
    #@32
    .line 51
    const-wide/32 v0, 0xea60

    .line 52
    .line 53
    #@35
    .line 54
    invoke-virtual {p1, v0, v1}, Lax/bd/y;->b(J)V

    .line 55
    .line 56
    #@38
    .line 57
    invoke-virtual {p0}, Lax/bd/k7;->o()V

    .line 58
    .line 59
    #@3b
    .line 60
    return-void
.end method

.method public final x()V
    .locals 7

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    iget-object v2, p0, Lax/bd/k7;->r0:Ljava/util/ArrayList;

    .line 16
    #@10
    .line 17
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v3

    #@14
    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v3

    #@18
    .line 25
    const-string v4, "Processing queued up service tasks"

    .line 26
    #@1a
    .line 27
    invoke-virtual {v1, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v1

    #@21
    .line 34
    const/4 v3, 0x0

    #@22
    .line 35
    :goto_0
    if-ge v3, v1, :cond_0

    .line 36
    #@24
    .line 37
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v4

    #@28
    .line 41
    add-int/lit8 v3, v3, 0x1

    .line 42
    #@2a
    .line 43
    check-cast v4, Ljava/lang/Runnable;

    .line 44
    #@2c
    .line 45
    :try_start_0
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :catch_0
    move-exception v4

    #@31
    .line 50
    iget-object v5, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 51
    #@33
    .line 52
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 53
    .line 54
    #@36
    .line 55
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 56
    #@38
    .line 57
    const-string v6, "Task exception while flushing queue"

    .line 58
    #@3a
    .line 59
    invoke-virtual {v5, v4, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object v0, p0, Lax/bd/k7;->s0:Lax/bd/z6;

    .line 67
    #@43
    .line 68
    invoke-virtual {v0}, Lax/bd/y;->c()V

    .line 69
    .line 70
    #@46
    .line 71
    return-void
.end method

.method public final y(Z)Lax/bd/l9;
    .locals 10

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
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    if-eqz p1, :cond_7

    .line 14
    #@e
    .line 15
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    check-cast p1, Lax/bd/d3;

    .line 23
    #@17
    .line 24
    iget-object v0, p1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 25
    #@19
    .line 26
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object v0, v0, Lax/bd/k2;->n0:Lax/bd/i2;

    .line 30
    #@1e
    .line 31
    if-nez v0, :cond_0

    .line 32
    #@20
    .line 33
    goto/16 :goto_4

    .line 34
    #@22
    .line 35
    :cond_0
    iget-object p1, p1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 36
    #@24
    .line 37
    invoke-static {p1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object p1, p1, Lax/bd/k2;->n0:Lax/bd/i2;

    .line 41
    #@29
    .line 42
    iget-object v0, p1, Lax/bd/i2;->b:Lax/bd/k2;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 45
    .line 46
    #@2e
    .line 47
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 48
    .line 49
    #@31
    .line 50
    iget-object v3, p1, Lax/bd/i2;->b:Lax/bd/k2;

    .line 51
    #@33
    .line 52
    invoke-virtual {v3}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v3

    #@37
    .line 56
    const-string v4, "health_monitor:start"

    .line 57
    #@39
    .line 58
    const-wide/16 v5, 0x0

    .line 59
    #@3b
    .line 60
    invoke-interface {v3, v4, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-wide v3

    #@3f
    .line 64
    cmp-long v7, v3, v5

    .line 65
    #@41
    .line 66
    if-nez v7, :cond_1

    .line 67
    #@43
    .line 68
    invoke-virtual {p1}, Lax/bd/i2;->a()V

    .line 69
    .line 70
    #@46
    .line 71
    move-wide v3, v5

    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_1
    iget-object v7, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 74
    #@4a
    .line 75
    check-cast v7, Lax/bd/d3;

    .line 76
    #@4c
    .line 77
    iget-object v7, v7, Lax/bd/d3;->t0:Lax/nc/c;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    #@51
    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    #@54
    .line 85
    move-result-wide v7

    #@55
    .line 86
    sub-long/2addr v3, v7

    #@56
    .line 87
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    .line 88
    .line 89
    #@59
    .line 90
    move-result-wide v3

    #@5a
    .line 91
    :goto_0
    iget-wide v7, p1, Lax/bd/i2;->a:J

    .line 92
    #@5c
    .line 93
    cmp-long v9, v3, v7

    .line 94
    #@5e
    .line 95
    if-gez v9, :cond_2

    .line 96
    #@60
    .line 97
    :goto_1
    move-object p1, v2

    #@61
    .line 98
    goto :goto_3

    #@62
    .line 99
    :cond_2
    add-long/2addr v7, v7

    #@63
    .line 100
    cmp-long v9, v3, v7

    .line 101
    #@65
    .line 102
    if-lez v9, :cond_3

    .line 103
    #@67
    .line 104
    invoke-virtual {p1}, Lax/bd/i2;->a()V

    .line 105
    .line 106
    #@6a
    .line 107
    goto :goto_1

    #@6b
    .line 108
    :cond_3
    const-string v3, "health_monitor:value"

    .line 109
    #@6d
    .line 110
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v4

    #@71
    .line 114
    invoke-interface {v4, v3, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v3

    #@75
    .line 118
    const-string v4, "health_monitor:count"

    .line 119
    #@77
    .line 120
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v0

    #@7b
    .line 124
    invoke-interface {v0, v4, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-wide v7

    #@7f
    .line 128
    invoke-virtual {p1}, Lax/bd/i2;->a()V

    .line 129
    .line 130
    #@82
    .line 131
    if-eqz v3, :cond_5

    .line 132
    #@84
    .line 133
    cmp-long p1, v7, v5

    .line 134
    #@86
    .line 135
    if-gtz p1, :cond_4

    .line 136
    #@88
    .line 137
    goto :goto_2

    #@89
    .line 138
    :cond_4
    new-instance p1, Landroid/util/Pair;

    .line 139
    #@8b
    .line 140
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-object v0

    #@8f
    .line 144
    invoke-direct {p1, v3, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    #@92
    .line 147
    goto :goto_3

    #@93
    .line 148
    :cond_5
    :goto_2
    sget-object p1, Lax/bd/k2;->I0:Landroid/util/Pair;

    .line 149
    #@95
    .line 150
    :goto_3
    if-eqz p1, :cond_7

    .line 151
    #@97
    .line 152
    sget-object v0, Lax/bd/k2;->I0:Landroid/util/Pair;

    .line 153
    #@99
    .line 154
    if-ne p1, v0, :cond_6

    .line 155
    #@9b
    .line 156
    goto :goto_4

    #@9c
    .line 157
    :cond_6
    iget-object v0, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 158
    #@9e
    .line 159
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 160
    .line 161
    #@a1
    .line 162
    move-result-object v0

    #@a2
    .line 163
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 164
    #@a4
    .line 165
    check-cast p1, Ljava/lang/String;

    .line 166
    #@a6
    .line 167
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 168
    .line 169
    #@a9
    .line 170
    move-result v2

    #@aa
    .line 171
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object v3

    #@ae
    .line 175
    add-int/lit8 v2, v2, 0x1

    .line 176
    #@b0
    .line 177
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    #@b3
    .line 180
    move-result v3

    #@b4
    .line 181
    new-instance v4, Ljava/lang/StringBuilder;

    .line 182
    #@b6
    .line 183
    add-int/2addr v2, v3

    #@b7
    .line 184
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 185
    .line 186
    #@ba
    .line 187
    const-string v2, ":"

    .line 188
    #@bc
    .line 189
    invoke-static {v4, v0, v2, p1}, Lax/ag/a0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    #@bf
    .line 192
    move-result-object v2

    #@c0
    .line 193
    :cond_7
    :goto_4
    invoke-virtual {v1, v2}, Lax/bd/l1;->m(Ljava/lang/String;)Lax/bd/l9;

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-object p1

    #@c4
    .line 197
    return-object p1
.end method

.method public final z()Z
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    const/4 v0, 0x1

    #@b
    .line 12
    return v0

    #@c
    .line 13
    :cond_0
    const/4 v0, 0x0

    #@d
    .line 14
    return v0
.end method
