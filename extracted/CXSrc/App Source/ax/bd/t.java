# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 22 registers

.class public final Lax/bd/t;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:J

.field public final synthetic c:Lax/bd/v;


# direct methods
.method public constructor <init>(Lax/bd/v;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/t;->c:Lax/bd/v;

    #@5
    .line 31
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@8
    iput-object p2, p0, Lax/bd/t;->a:Ljava/lang/String;

    #@a
    const-wide/16 p1, -0x1

    #@c
    iput-wide p1, p0, Lax/bd/t;->b:J

    #@e
    return-void
.end method

.method public constructor <init>(Lax/bd/v;Ljava/lang/String;J)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/t;->c:Lax/bd/v;

    .line 5
    #@5
    .line 6
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/t;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object p3

    #@e
    .line 15
    filled-new-array {p2, p3}, [Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object p2

    #@12
    .line 19
    const-string p3, "select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1"

    .line 20
    #@14
    .line 21
    const-wide/16 v0, -0x1

    .line 22
    #@16
    .line 23
    invoke-virtual {p1, p3, p2, v0, v1}, Lax/bd/v;->F(Ljava/lang/String;[Ljava/lang/String;J)J

    .line 24
    .line 25
    #@19
    .line 26
    move-result-wide p1

    #@1a
    .line 27
    iput-wide p1, p0, Lax/bd/t;->b:J

    .line 28
    #@1c
    .line 29
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 21

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    iget-object v0, v1, Lax/bd/t;->c:Lax/bd/v;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v2, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    new-instance v3, Ljava/util/ArrayList;

    .line 10
    #@a
    .line 11
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    #@d
    .line 14
    iget-wide v4, v1, Lax/bd/t;->b:J

    .line 15
    #@f
    .line 16
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v4

    #@13
    .line 20
    iget-object v5, v1, Lax/bd/t;->a:Ljava/lang/String;

    .line 21
    #@15
    .line 22
    filled-new-array {v5, v4}, [Ljava/lang/String;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v10

    #@19
    .line 26
    const-string v9, "app_id = ? and rowid > ?"

    .line 27
    #@1b
    .line 28
    const-string v14, "1000"

    .line 29
    #@1d
    .line 30
    const/4 v4, 0x0

    #@1e
    .line 31
    :try_start_0
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v6

    #@22
    .line 35
    const-string v7, "raw_events"

    .line 36
    #@24
    .line 37
    const-string v15, "rowid"

    .line 38
    #@26
    .line 39
    const-string v16, "name"

    .line 40
    #@28
    .line 41
    const-string v17, "timestamp"

    .line 42
    #@2a
    .line 43
    const-string v18, "metadata_fingerprint"

    .line 44
    #@2c
    .line 45
    const-string v19, "data"

    .line 46
    #@2e
    .line 47
    const-string v20, "realtime"

    .line 48
    #@30
    .line 49
    filled-new-array/range {v15 .. v20}, [Ljava/lang/String;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v8

    #@34
    .line 53
    const-string v13, "rowid"

    .line 54
    #@36
    .line 55
    const/4 v11, 0x0

    #@37
    .line 56
    const/4 v12, 0x0

    #@38
    .line 57
    invoke-virtual/range {v6 .. v14}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v4

    #@3c
    .line 61
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v0

    #@40
    .line 65
    if-eqz v0, :cond_4

    .line 66
    #@42
    .line 67
    :cond_0
    const/4 v0, 0x0

    #@43
    .line 68
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 69
    .line 70
    #@46
    .line 71
    move-result-wide v7

    #@47
    .line 72
    const/4 v6, 0x3

    #@48
    .line 73
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-wide v9

    #@4c
    .line 77
    const/4 v6, 0x5

    #@4d
    .line 78
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 79
    .line 80
    #@50
    .line 81
    move-result-wide v11

    #@51
    .line 82
    const-wide/16 v13, 0x1

    .line 83
    #@53
    .line 84
    const/4 v6, 0x1

    #@54
    .line 85
    cmp-long v15, v11, v13

    .line 86
    #@56
    .line 87
    if-nez v15, :cond_1

    .line 88
    #@58
    .line 89
    const/4 v11, 0x1

    #@59
    .line 90
    goto :goto_0

    #@5a
    .line 91
    :cond_1
    const/4 v11, 0x0

    #@5b
    .line 92
    :goto_0
    const/4 v0, 0x4

    #@5c
    .line 93
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 94
    .line 95
    #@5f
    .line 96
    move-result-object v0

    #@60
    .line 97
    iget-wide v12, v1, Lax/bd/t;->b:J

    .line 98
    #@62
    .line 99
    cmp-long v14, v7, v12

    .line 100
    #@64
    .line 101
    if-lez v14, :cond_2

    .line 102
    #@66
    .line 103
    iput-wide v7, v1, Lax/bd/t;->b:J
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    #@68
    .line 105
    :cond_2
    :try_start_1
    invoke-static {}, Lax/xc/k5;->A()Lax/xc/j5;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v12

    #@6c
    .line 109
    invoke-static {v12, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v0

    #@70
    .line 113
    check-cast v0, Lax/xc/j5;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    #@72
    .line 115
    :try_start_2
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v6

    #@76
    .line 119
    if-nez v6, :cond_3

    .line 120
    #@78
    .line 121
    const-string v6, ""

    .line 122
    #@7a
    .line 123
    :cond_3
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 124
    .line 125
    #@7d
    .line 126
    iget-object v12, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 127
    #@7f
    .line 128
    check-cast v12, Lax/xc/k5;

    .line 129
    #@81
    .line 130
    invoke-virtual {v12, v6}, Lax/xc/k5;->G(Ljava/lang/String;)V

    .line 131
    .line 132
    #@84
    .line 133
    const/4 v6, 0x2

    #@85
    .line 134
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 135
    .line 136
    #@88
    .line 137
    move-result-wide v12

    #@89
    .line 138
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 139
    .line 140
    #@8c
    .line 141
    iget-object v6, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 142
    #@8e
    .line 143
    check-cast v6, Lax/xc/k5;

    .line 144
    #@90
    .line 145
    invoke-virtual {v6, v12, v13}, Lax/xc/k5;->H(J)V

    .line 146
    .line 147
    #@93
    .line 148
    new-instance v6, Lax/bd/s;

    .line 149
    #@95
    .line 150
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 151
    .line 152
    #@98
    .line 153
    move-result-object v0

    #@99
    .line 154
    move-object v12, v0

    #@9a
    .line 155
    check-cast v12, Lax/xc/k5;

    .line 156
    #@9c
    .line 157
    invoke-direct/range {v6 .. v12}, Lax/bd/s;-><init>(JJZLax/xc/k5;)V

    .line 158
    .line 159
    #@9f
    .line 160
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    #@a2
    .line 163
    goto :goto_1

    #@a3
    .line 164
    :catchall_0
    move-exception v0

    #@a4
    .line 165
    goto :goto_4

    #@a5
    .line 166
    :catch_0
    move-exception v0

    #@a6
    .line 167
    goto :goto_2

    #@a7
    .line 168
    :catch_1
    move-exception v0

    #@a8
    .line 169
    iget-object v6, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 170
    #@aa
    .line 171
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 172
    .line 173
    #@ad
    .line 174
    iget-object v6, v6, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 175
    #@af
    .line 176
    const-string v7, "Data loss. Failed to merge raw event. appId"

    .line 177
    #@b1
    .line 178
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 179
    .line 180
    #@b4
    .line 181
    move-result-object v8

    #@b5
    .line 182
    invoke-virtual {v6, v7, v8, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    .line 184
    #@b8
    .line 185
    :goto_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 186
    .line 187
    #@bb
    .line 188
    move-result v0

    #@bc
    .line 189
    if-nez v0, :cond_0

    .line 190
    #@be
    .line 191
    goto :goto_3

    #@bf
    .line 192
    :cond_4
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 193
    #@c1
    .line 194
    goto :goto_3

    #@c2
    .line 195
    :goto_2
    :try_start_3
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 196
    #@c4
    .line 197
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 198
    .line 199
    #@c7
    .line 200
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 201
    #@c9
    .line 202
    const-string v6, "Data loss. Error querying raw events batch. appId"

    .line 203
    #@cb
    .line 204
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 205
    .line 206
    #@ce
    .line 207
    move-result-object v5

    #@cf
    .line 208
    invoke-virtual {v2, v6, v5, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 209
    .line 210
    #@d2
    .line 211
    :goto_3
    if-eqz v4, :cond_5

    .line 212
    #@d4
    .line 213
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 214
    .line 215
    #@d7
    .line 216
    :cond_5
    return-object v3

    #@d8
    .line 217
    :goto_4
    if-eqz v4, :cond_6

    .line 218
    #@da
    .line 219
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 220
    .line 221
    #@dd
    .line 222
    :cond_6
    throw v0
.end method
