# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 15 registers

.class public final synthetic Lax/bd/c4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Landroid/os/Bundle;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:Lax/bd/l9;

.field public final synthetic q:Lax/bd/e4;


# direct methods
.method public synthetic constructor <init>(Lax/bd/e4;Landroid/os/Bundle;Ljava/lang/String;Lax/bd/l9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/c4;->q:Lax/bd/e4;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/c4;->X:Landroid/os/Bundle;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/c4;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bd/c4;->Z:Lax/bd/l9;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c4;->q:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    sget-object v2, Lax/bd/a1;->W0:Lax/bd/z0;

    .line 10
    #@a
    .line 11
    const/4 v3, 0x0

    #@b
    .line 12
    invoke-virtual {v0, v3, v2}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v0

    #@f
    .line 16
    iget-object v13, p0, Lax/bd/c4;->X:Landroid/os/Bundle;

    .line 17
    #@11
    .line 18
    invoke-virtual {v13}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v2

    #@15
    .line 22
    iget-object v7, p0, Lax/bd/c4;->Y:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    if-eqz v2, :cond_0

    .line 25
    #@19
    .line 26
    if-eqz v0, :cond_0

    .line 27
    #@1b
    .line 28
    iget-object v1, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 29
    #@1d
    .line 30
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {v1}, Lax/bd/n8;->j()V

    .line 37
    .line 38
    #@26
    .line 39
    :try_start_0
    invoke-virtual {v1}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    const-string v2, "delete from default_event_params where app_id=?"

    .line 44
    #@2c
    .line 45
    filled-new-array {v7}, [Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v3

    #@30
    .line 49
    invoke-virtual {v0, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    #@33
    .line 52
    return-void

    #@34
    .line 53
    :catch_0
    move-exception v0

    #@35
    .line 54
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 55
    #@37
    .line 56
    check-cast v1, Lax/bd/d3;

    .line 57
    #@39
    .line 58
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 59
    #@3b
    .line 60
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 61
    .line 62
    #@3e
    .line 63
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 64
    #@40
    .line 65
    const-string v2, "Error clearing default event params"

    .line 66
    #@42
    .line 67
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    goto/16 :goto_1

    .line 71
    #@47
    .line 72
    :cond_0
    iget-object v0, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 73
    #@49
    .line 74
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 78
    #@4e
    .line 79
    check-cast v2, Lax/bd/d3;

    .line 80
    #@50
    .line 81
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 82
    .line 83
    #@53
    .line 84
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    .line 85
    .line 86
    #@56
    .line 87
    iget-object v4, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 88
    #@58
    .line 89
    move-object v5, v4

    #@59
    .line 90
    check-cast v5, Lax/bd/d3;

    .line 91
    #@5b
    .line 92
    new-instance v4, Lax/bd/c0;

    .line 93
    #@5d
    .line 94
    const-wide/16 v9, 0x0

    .line 95
    #@5f
    .line 96
    const-wide/16 v11, 0x0

    .line 97
    #@61
    .line 98
    const-string v6, ""

    .line 99
    #@63
    .line 100
    const-string v8, "dep"

    .line 101
    #@65
    .line 102
    invoke-direct/range {v4 .. v13}, Lax/bd/c0;-><init>(Lax/bd/d3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V

    .line 103
    .line 104
    #@68
    .line 105
    iget-object v5, v0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 106
    #@6a
    .line 107
    iget-object v5, v5, Lax/bd/b9;->p0:Lax/bd/e9;

    .line 108
    #@6c
    .line 109
    invoke-static {v5}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 110
    .line 111
    #@6f
    .line 112
    invoke-virtual {v5, v4}, Lax/bd/e9;->F(Lax/bd/c0;)Lax/xc/k5;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object v4

    #@73
    .line 116
    invoke-virtual {v4}, Lax/xc/x7;->e()[B

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v4

    #@77
    .line 120
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 121
    #@79
    .line 122
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 123
    .line 124
    #@7c
    .line 125
    iget-object v5, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 126
    #@7e
    .line 127
    array-length v6, v4

    #@7f
    .line 128
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    #@82
    .line 131
    move-result-object v6

    #@83
    .line 132
    const-string v8, "Saving default event parameters, appId, data size"

    .line 133
    #@85
    .line 134
    invoke-virtual {v5, v8, v7, v6}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    #@88
    .line 137
    new-instance v5, Landroid/content/ContentValues;

    .line 138
    #@8a
    .line 139
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 140
    .line 141
    #@8d
    .line 142
    const-string v6, "app_id"

    .line 143
    #@8f
    .line 144
    invoke-virtual {v5, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    #@92
    .line 147
    const-string v6, "parameters"

    .line 148
    #@94
    .line 149
    invoke-virtual {v5, v6, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 150
    .line 151
    #@97
    .line 152
    :try_start_1
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object v0

    #@9b
    .line 156
    const-string v4, "default_event_params"

    .line 157
    #@9d
    .line 158
    const/4 v6, 0x5

    #@9e
    .line 159
    invoke-virtual {v0, v4, v3, v5, v6}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 160
    .line 161
    #@a1
    .line 162
    move-result-wide v4

    #@a2
    .line 163
    const-wide/16 v8, -0x1

    .line 164
    #@a4
    .line 165
    cmp-long v0, v4, v8

    .line 166
    #@a6
    .line 167
    if-nez v0, :cond_1

    .line 168
    #@a8
    .line 169
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 170
    .line 171
    #@ab
    .line 172
    iget-object v0, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 173
    #@ad
    .line 174
    const-string v4, "Failed to insert default event parameters (got -1). appId"

    .line 175
    #@af
    .line 176
    invoke-static {v7}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object v5

    #@b3
    .line 180
    invoke-virtual {v0, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 181
    .line 182
    #@b6
    .line 183
    goto :goto_0

    #@b7
    .line 184
    :catch_1
    move-exception v0

    #@b8
    .line 185
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 186
    .line 187
    #@bb
    .line 188
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 189
    #@bd
    .line 190
    invoke-static {v7}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 191
    .line 192
    #@c0
    .line 193
    move-result-object v4

    #@c1
    .line 194
    const-string v5, "Error storing default event parameters. appId"

    .line 195
    #@c3
    .line 196
    invoke-virtual {v2, v5, v4, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    .line 198
    #@c6
    .line 199
    :cond_1
    :goto_0
    iget-object v2, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 200
    #@c8
    .line 201
    invoke-static {v2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 202
    .line 203
    #@cb
    .line 204
    iget-object v0, p0, Lax/bd/c4;->Z:Lax/bd/l9;

    .line 205
    #@cd
    .line 206
    iget-wide v4, v0, Lax/bd/l9;->M0:J

    .line 207
    #@cf
    .line 208
    :try_start_2
    const-string v0, "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like \'!_%\' escape \'!\' limit 1;"

    .line 209
    #@d1
    .line 210
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 211
    .line 212
    #@d4
    .line 213
    move-result-object v6

    #@d5
    .line 214
    filled-new-array {v7, v6}, [Ljava/lang/String;

    .line 215
    .line 216
    #@d8
    .line 217
    move-result-object v6

    #@d9
    .line 218
    const-wide/16 v8, 0x0

    .line 219
    #@db
    .line 220
    invoke-virtual {v2, v0, v6, v8, v9}, Lax/bd/v;->F(Ljava/lang/String;[Ljava/lang/String;J)J

    .line 221
    .line 222
    #@de
    .line 223
    move-result-wide v10

    #@df
    .line 224
    cmp-long v0, v10, v8

    .line 225
    #@e1
    .line 226
    if-lez v0, :cond_2

    .line 227
    #@e3
    .line 228
    goto :goto_1

    #@e4
    .line 229
    :cond_2
    const-string v0, "select count(*) from raw_events where app_id=? and timestamp >= ? and name like \'!_%\' escape \'!\' limit 1;"

    .line 230
    #@e6
    .line 231
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v6

    #@ea
    .line 235
    filled-new-array {v7, v6}, [Ljava/lang/String;

    .line 236
    .line 237
    #@ed
    .line 238
    move-result-object v6

    #@ee
    .line 239
    invoke-virtual {v2, v0, v6, v8, v9}, Lax/bd/v;->F(Ljava/lang/String;[Ljava/lang/String;J)J

    .line 240
    .line 241
    #@f1
    .line 242
    move-result-wide v10
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_2

    #@f2
    .line 243
    cmp-long v0, v10, v8

    .line 244
    #@f4
    .line 245
    if-lez v0, :cond_3

    .line 246
    #@f6
    .line 247
    iget-object v0, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 248
    #@f8
    .line 249
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 250
    .line 251
    #@fb
    .line 252
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 253
    .line 254
    #@fe
    .line 255
    move-result-object v1

    #@ff
    .line 256
    invoke-virtual {v0, v7, v1, v3, v13}, Lax/bd/v;->C(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 257
    .line 258
    #@102
    .line 259
    goto :goto_1

    #@103
    .line 260
    :catch_2
    move-exception v0

    #@104
    .line 261
    iget-object v1, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 262
    #@106
    .line 263
    check-cast v1, Lax/bd/d3;

    .line 264
    #@108
    .line 265
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 266
    #@10a
    .line 267
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 268
    .line 269
    #@10d
    .line 270
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 271
    #@10f
    .line 272
    const-string v2, "Error checking backfill conditions"

    .line 273
    #@111
    .line 274
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 275
    .line 276
    #@114
    .line 277
    :cond_3
    :goto_1
    return-void
.end method
