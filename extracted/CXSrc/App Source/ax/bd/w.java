# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 16 registers

.class public final Lax/bd/w;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/sqlite/SQLiteException;
        }
    .end annotation

    #@0
    .line 1
    if-eqz p0, :cond_8

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    :try_start_0
    const-string v3, "SQLITE_MASTER"

    .line 5
    #@5
    .line 6
    const-string v0, "name"

    .line 7
    #@7
    .line 8
    filled-new-array {v0}, [Ljava/lang/String;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v4

    #@b
    .line 12
    const-string v5, "name=?"

    .line 13
    #@d
    .line 14
    filled-new-array {p2}, [Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v6
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@11
    .line 18
    const/4 v8, 0x0

    #@12
    .line 19
    const/4 v9, 0x0

    #@13
    .line 20
    const/4 v7, 0x0

    #@14
    .line 21
    move-object v2, p1

    #@15
    .line 22
    :try_start_1
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@19
    .line 26
    :try_start_2
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@1d
    .line 30
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 31
    .line 32
    #@20
    .line 33
    if-nez v0, :cond_1

    .line 34
    #@22
    .line 35
    goto :goto_3

    #@23
    .line 36
    :catchall_0
    move-exception v0

    #@24
    .line 37
    move-object p0, v0

    #@25
    .line 38
    move-object v1, p1

    #@26
    .line 39
    goto/16 :goto_7

    .line 40
    #@28
    .line 41
    :catch_0
    move-exception v0

    #@29
    .line 42
    goto :goto_2

    #@2a
    .line 43
    :catchall_1
    move-exception v0

    #@2b
    .line 44
    move-object p0, v0

    #@2c
    .line 45
    goto/16 :goto_7

    .line 46
    #@2e
    .line 47
    :catch_1
    move-exception v0

    #@2f
    .line 48
    :goto_0
    move-object p1, v0

    #@30
    .line 49
    goto :goto_1

    #@31
    .line 50
    :catch_2
    move-exception v0

    #@32
    .line 51
    move-object v2, p1

    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :goto_1
    move-object p1, v1

    #@35
    .line 54
    :goto_2
    :try_start_3
    iget-object v3, p0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 55
    #@37
    .line 56
    const-string v4, "Error querying for table"

    .line 57
    #@39
    .line 58
    invoke-virtual {v3, v4, p2, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    .line 60
    #@3c
    .line 61
    if-eqz p1, :cond_0

    .line 62
    #@3e
    .line 63
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 64
    .line 65
    #@41
    .line 66
    :cond_0
    :goto_3
    invoke-virtual {v2, p3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 67
    .line 68
    #@44
    .line 69
    :cond_1
    :try_start_4
    const-string p1, "Table "

    .line 70
    #@46
    .line 71
    const-string p3, " is missing required column: "

    .line 72
    #@48
    .line 73
    const-string v0, "SELECT * FROM "

    .line 74
    #@4a
    .line 75
    const-string v3, " LIMIT 0"

    .line 76
    #@4c
    .line 77
    new-instance v4, Ljava/util/HashSet;

    .line 78
    #@4e
    .line 79
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 80
    .line 81
    #@51
    .line 82
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    #@54
    .line 85
    move-result v5

    #@55
    .line 86
    add-int/lit8 v5, v5, 0x16

    .line 87
    #@57
    .line 88
    new-instance v6, Ljava/lang/StringBuilder;

    .line 89
    #@59
    .line 90
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 91
    .line 92
    #@5c
    .line 93
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    #@5f
    .line 96
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    #@62
    .line 99
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    #@65
    .line 102
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v0

    #@69
    .line 106
    invoke-virtual {v2, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object v1
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_3

    #@6d
    .line 110
    :try_start_5
    invoke-interface {v1}, Landroid/database/Cursor;->getColumnNames()[Ljava/lang/String;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v0

    #@71
    .line 114
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 115
    .line 116
    #@74
    .line 117
    :try_start_6
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 118
    .line 119
    #@77
    .line 120
    const-string v0, ","

    .line 121
    #@79
    .line 122
    invoke-virtual {p4, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object p4

    #@7d
    .line 126
    array-length v0, p4

    #@7e
    .line 127
    const/4 v1, 0x0

    #@7f
    .line 128
    const/4 v3, 0x0

    #@80
    .line 129
    :goto_4
    if-ge v3, v0, :cond_3

    .line 130
    #@82
    .line 131
    aget-object v5, p4, v3

    .line 132
    #@84
    .line 133
    invoke-virtual {v4, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 134
    .line 135
    #@87
    .line 136
    move-result v6

    #@88
    .line 137
    if-eqz v6, :cond_2

    .line 138
    #@8a
    .line 139
    add-int/lit8 v3, v3, 0x1

    .line 140
    #@8c
    .line 141
    goto :goto_4

    #@8d
    .line 142
    :cond_2
    new-instance p4, Landroid/database/sqlite/SQLiteException;

    .line 143
    #@8f
    .line 144
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 145
    .line 146
    #@92
    .line 147
    move-result p5

    #@93
    .line 148
    add-int/lit8 p5, p5, 0x23

    .line 149
    #@95
    .line 150
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    #@98
    .line 153
    move-result-object v0

    #@99
    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    #@9c
    .line 157
    move-result v0

    #@9d
    .line 158
    add-int/2addr p5, v0

    #@9e
    .line 159
    new-instance v0, Ljava/lang/StringBuilder;

    .line 160
    #@a0
    .line 161
    invoke-direct {v0, p5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 162
    .line 163
    #@a3
    .line 164
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    #@a6
    .line 167
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    #@a9
    .line 170
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    #@af
    .line 176
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object p1

    #@b3
    .line 180
    invoke-direct {p4, p1}, Landroid/database/sqlite/SQLiteException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    #@b6
    .line 183
    throw p4

    #@b7
    .line 184
    :catch_3
    move-exception v0

    #@b8
    .line 185
    move-object p1, v0

    #@b9
    .line 186
    goto :goto_6

    #@ba
    .line 187
    :cond_3
    if-eqz p5, :cond_5

    .line 188
    #@bc
    .line 189
    :goto_5
    array-length p1, p5

    #@bd
    .line 190
    if-ge v1, p1, :cond_5

    .line 191
    #@bf
    .line 192
    aget-object p1, p5, v1

    .line 193
    #@c1
    .line 194
    invoke-virtual {v4, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 195
    .line 196
    #@c4
    .line 197
    move-result p1

    #@c5
    .line 198
    if-nez p1, :cond_4

    .line 199
    #@c7
    .line 200
    add-int/lit8 p1, v1, 0x1

    .line 201
    #@c9
    .line 202
    aget-object p1, p5, p1

    .line 203
    #@cb
    .line 204
    invoke-virtual {v2, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 205
    .line 206
    #@ce
    .line 207
    :cond_4
    add-int/lit8 v1, v1, 0x2

    .line 208
    #@d0
    .line 209
    goto :goto_5

    #@d1
    .line 210
    :cond_5
    invoke-virtual {v4}, Ljava/util/HashSet;->isEmpty()Z

    .line 211
    .line 212
    #@d4
    .line 213
    move-result p1

    #@d5
    .line 214
    if-nez p1, :cond_6

    .line 215
    #@d7
    .line 216
    iget-object p1, p0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 217
    #@d9
    .line 218
    const-string p3, "Table has extra columns. table, columns"

    .line 219
    #@db
    .line 220
    const-string p4, ", "

    .line 221
    #@dd
    .line 222
    invoke-static {p4, v4}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 223
    .line 224
    #@e0
    .line 225
    move-result-object p4

    #@e1
    .line 226
    invoke-virtual {p1, p3, p2, p4}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 227
    .line 228
    #@e4
    .line 229
    :cond_6
    return-void

    #@e5
    .line 230
    :catchall_2
    move-exception v0

    #@e6
    .line 231
    move-object p1, v0

    #@e7
    .line 232
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 233
    .line 234
    #@ea
    .line 235
    throw p1
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_3

    #@eb
    .line 236
    :goto_6
    iget-object p0, p0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 237
    #@ed
    .line 238
    const-string p3, "Failed to verify columns on table that was just created"

    .line 239
    #@ef
    .line 240
    invoke-virtual {p0, p2, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    #@f2
    .line 243
    throw p1

    #@f3
    .line 244
    :goto_7
    if-eqz v1, :cond_7

    .line 245
    #@f5
    .line 246
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 247
    .line 248
    #@f8
    .line 249
    :cond_7
    throw p0

    #@f9
    .line 250
    :cond_8
    const-string p0, "Monitor must not be null"

    .line 251
    #@fb
    .line 252
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 253
    .line 254
    #@fe
    .line 255
    return-void
.end method

.method public static b(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_4

    .line 2
    #@2
    .line 3
    iget-object p0, p0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 4
    #@4
    .line 5
    new-instance v0, Ljava/io/File;

    .line 6
    #@6
    .line 7
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getPath()Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    sget-object v1, Lax/xc/t0;->a:Lax/xc/q0;

    .line 12
    #@c
    .line 13
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    #@f
    .line 16
    const/4 p1, 0x0

    #@10
    .line 17
    invoke-virtual {v0, p1, p1}, Ljava/io/File;->setReadable(ZZ)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    if-nez v1, :cond_0

    .line 22
    #@16
    .line 23
    const-string v1, "Failed to turn off database read permission"

    .line 24
    #@18
    .line 25
    invoke-virtual {p0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    :cond_0
    invoke-virtual {v0, p1, p1}, Ljava/io/File;->setWritable(ZZ)Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result p1

    #@1f
    .line 32
    if-nez p1, :cond_1

    .line 33
    #@21
    .line 34
    const-string p1, "Failed to turn off database write permission"

    .line 35
    #@23
    .line 36
    invoke-virtual {p0, p1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    :cond_1
    const/4 p1, 0x1

    #@27
    .line 40
    invoke-virtual {v0, p1, p1}, Ljava/io/File;->setReadable(ZZ)Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v1

    #@2b
    .line 44
    if-nez v1, :cond_2

    .line 45
    #@2d
    .line 46
    const-string v1, "Failed to turn on database read permission for owner"

    .line 47
    #@2f
    .line 48
    invoke-virtual {p0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    :cond_2
    invoke-virtual {v0, p1, p1}, Ljava/io/File;->setWritable(ZZ)Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result p1

    #@36
    .line 55
    if-nez p1, :cond_3

    .line 56
    #@38
    .line 57
    const-string p1, "Failed to turn on database write permission for owner"

    .line 58
    #@3a
    .line 59
    invoke-virtual {p0, p1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    :cond_3
    return-void

    #@3e
    .line 63
    :cond_4
    const-string p0, "Monitor must not be null"

    .line 64
    #@40
    .line 65
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    return-void
.end method
