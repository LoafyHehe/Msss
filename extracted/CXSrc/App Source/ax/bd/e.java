# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 3 methods • 0 annotations • max 40 registers

.class public final Lax/bd/e;
.super Lax/bd/n8;
.source "SourceFile"


# instance fields
.field public Z:Ljava/lang/String;

.field public n0:Ljava/util/HashSet;

.field public o0:Lax/a0/a;

.field public p0:Ljava/lang/Long;

.field public q0:Ljava/lang/Long;


# virtual methods
.method public final l()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final m(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Z)Ljava/util/ArrayList;
    .locals 33

    #@0
    move-object/from16 v1, p0

    #@2
    .line 1
    const-string v8, "current_results"

    #@4
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    #@6
    move-object v9, v0

    #@7
    check-cast v9, Lax/bd/d3;

    #@9
    invoke-static/range {p1 .. p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@c
    .line 2
    invoke-static/range {p2 .. p2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    #@f
    .line 3
    invoke-static/range {p3 .. p3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    #@12
    move-object/from16 v0, p1

    #@14
    iput-object v0, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@16
    new-instance v0, Ljava/util/HashSet;

    #@18
    .line 4
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    #@1b
    iput-object v0, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@1d
    .line 5
    new-instance v0, Lax/a0/a;

    #@1f
    invoke-direct {v0}, Lax/a0/a;-><init>()V

    #@22
    iput-object v0, v1, Lax/bd/e;->o0:Lax/a0/a;

    #@24
    move-object/from16 v0, p4

    #@26
    iput-object v0, v1, Lax/bd/e;->p0:Ljava/lang/Long;

    #@28
    move-object/from16 v0, p5

    #@2a
    iput-object v0, v1, Lax/bd/e;->q0:Ljava/lang/Long;

    #@2c
    .line 6
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@2f
    move-result-object v0

    #@30
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    #@33
    move-result v2

    #@34
    const/4 v10, 0x0

    #@35
    if-eqz v2, :cond_1

    #@37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@3a
    move-result-object v2

    #@3b
    check-cast v2, Lax/xc/k5;

    #@3d
    .line 7
    invoke-virtual {v2}, Lax/xc/k5;->t()Ljava/lang/String;

    #@40
    move-result-object v2

    #@41
    const-string v3, "_s"

    #@43
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@46
    move-result v2

    #@47
    if-eqz v2, :cond_0

    #@49
    const/4 v2, 0x1

    #@4a
    goto :goto_0

    #@4b
    :cond_1
    const/4 v2, 0x0

    #@4c
    .line 8
    :goto_0
    invoke-static {}, Lax/xc/jc;->a()V

    #@4f
    .line 9
    iget-object v0, v9, Lax/bd/d3;->Z:Lax/bd/l;

    #@51
    .line 10
    iget-object v3, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@53
    .line 11
    sget-object v4, Lax/bd/a1;->G0:Lax/bd/z0;

    #@55
    .line 12
    invoke-virtual {v0, v3, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    #@58
    move-result v12

    #@59
    .line 13
    invoke-static {}, Lax/xc/jc;->a()V

    #@5c
    .line 14
    iget-object v0, v9, Lax/bd/d3;->Z:Lax/bd/l;

    #@5e
    .line 15
    iget-object v3, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@60
    sget-object v4, Lax/bd/a1;->F0:Lax/bd/z0;

    #@62
    .line 16
    invoke-virtual {v0, v3, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    #@65
    move-result v13

    #@66
    const-string v14, "events"

    #@68
    iget-object v15, v1, Lax/bd/g8;->X:Lax/bd/b9;

    #@6a
    if-eqz v2, :cond_2

    #@6c
    .line 17
    invoke-virtual {v15}, Lax/bd/b9;->g0()Lax/bd/v;

    #@6f
    move-result-object v3

    #@70
    iget-object v4, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@72
    .line 18
    invoke-virtual {v3}, Lax/bd/n8;->j()V

    #@75
    .line 19
    invoke-virtual {v3}, Lax/bd/f4;->i()V

    #@78
    .line 20
    invoke-static {v4}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@7b
    new-instance v0, Landroid/content/ContentValues;

    #@7d
    .line 21
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    #@80
    const-string v5, "current_session_count"

    #@82
    .line 22
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@85
    move-result-object v6

    #@86
    invoke-virtual {v0, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    #@89
    .line 23
    :try_start_0
    invoke-virtual {v3}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@8c
    move-result-object v5

    #@8d
    const-string v6, "app_id = ?"

    #@8f
    filled-new-array {v4}, [Ljava/lang/String;

    #@92
    move-result-object v7

    #@93
    .line 24
    invoke-virtual {v5, v14, v0, v6, v7}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    #@96
    goto :goto_1

    #@97
    :catch_0
    move-exception v0

    #@98
    .line 25
    iget-object v3, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    #@9a
    check-cast v3, Lax/bd/d3;

    #@9c
    .line 26
    invoke-virtual {v3}, Lax/bd/d3;->b()Lax/bd/w1;

    #@9f
    move-result-object v3

    #@a0
    .line 27
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    #@a2
    .line 28
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@a5
    move-result-object v4

    #@a6
    const-string v5, "Error resetting session-scoped event counts. appId"

    #@a8
    .line 29
    invoke-virtual {v3, v5, v4, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@ab
    .line 30
    :cond_2
    :goto_1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    #@ad
    const-string v3, "Failed to merge filter. appId"

    #@af
    const-string v4, "Database error querying filters. appId"

    #@b1
    const-string v5, "data"

    #@b3
    const-string v6, "audience_id"

    #@b5
    if-eqz v13, :cond_9

    #@b7
    if-eqz v12, :cond_9

    #@b9
    .line 31
    invoke-virtual {v15}, Lax/bd/b9;->g0()Lax/bd/v;

    #@bc
    move-result-object v7

    #@bd
    iget-object v10, v7, Lax/bd/f4;->q:Ljava/lang/Object;

    #@bf
    check-cast v10, Lax/bd/d3;

    #@c1
    iget-object v11, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@c3
    .line 32
    invoke-static {v11}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@c6
    move/from16 v16, v2

    #@c8
    new-instance v2, Lax/a0/a;

    #@ca
    .line 33
    invoke-direct {v2}, Lax/a0/a;-><init>()V

    #@cd
    .line 34
    invoke-virtual {v7}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@d0
    move-result-object v17

    #@d1
    :try_start_1
    const-string v18, "event_filters"

    #@d3
    filled-new-array {v6, v5}, [Ljava/lang/String;

    #@d6
    move-result-object v19

    #@d7
    const-string v20, "app_id=?"

    #@d9
    filled-new-array {v11}, [Ljava/lang/String;

    #@dc
    move-result-object v21

    #@dd
    const/16 v23, 0x0

    #@df
    const/16 v24, 0x0

    #@e1
    const/16 v22, 0x0

    #@e3
    .line 35
    invoke-virtual/range {v17 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    #@e6
    move-result-object v7
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    #@e7
    .line 36
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    #@ea
    move-result v17
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    #@eb
    if-eqz v17, :cond_6

    #@ed
    move-object/from16 v17, v5

    #@ef
    :goto_2
    const/4 v5, 0x1

    #@f0
    .line 37
    :try_start_3
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getBlob(I)[B

    #@f3
    move-result-object v0
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    #@f4
    .line 38
    :try_start_4
    invoke-static {}, Lax/xc/c3;->C()Lax/xc/b3;

    #@f7
    move-result-object v5

    #@f8
    invoke-static {v5, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    #@fb
    move-result-object v0

    #@fc
    check-cast v0, Lax/xc/b3;

    #@fe
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    #@101
    move-result-object v0

    #@102
    check-cast v0, Lax/xc/c3;
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    #@104
    .line 39
    :try_start_5
    invoke-virtual {v0}, Lax/xc/c3;->w()Z

    #@107
    move-result v5

    #@108
    if-nez v5, :cond_3

    #@10a
    move-object/from16 v19, v7

    #@10c
    goto :goto_5

    #@10d
    :cond_3
    const/4 v5, 0x0

    #@10e
    .line 40
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getInt(I)I

    #@111
    move-result v18

    #@112
    .line 41
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@115
    move-result-object v5

    #@116
    invoke-virtual {v2, v5}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@119
    move-result-object v18

    #@11a
    check-cast v18, Ljava/util/List;
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    #@11c
    if-nez v18, :cond_4

    #@11e
    move-object/from16 v19, v7

    #@120
    :try_start_6
    new-instance v7, Ljava/util/ArrayList;

    #@122
    .line 42
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    #@125
    .line 43
    invoke-virtual {v2, v5, v7}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@128
    goto :goto_3

    #@129
    :catchall_0
    move-exception v0

    #@12a
    goto :goto_7

    #@12b
    :catch_1
    move-exception v0

    #@12c
    goto :goto_8

    #@12d
    :cond_4
    move-object/from16 v19, v7

    #@12f
    move-object/from16 v7, v18

    #@131
    .line 44
    :goto_3
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    #@134
    goto :goto_5

    #@135
    :catchall_1
    move-exception v0

    #@136
    move-object/from16 v19, v7

    #@138
    goto :goto_7

    #@139
    :catch_2
    move-exception v0

    #@13a
    :goto_4
    move-object/from16 v19, v7

    #@13c
    goto :goto_8

    #@13d
    :catch_3
    move-exception v0

    #@13e
    move-object/from16 v19, v7

    #@140
    .line 45
    invoke-virtual {v10}, Lax/bd/d3;->b()Lax/bd/w1;

    #@143
    move-result-object v5

    #@144
    .line 46
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    #@146
    .line 47
    invoke-static {v11}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@149
    move-result-object v7

    #@14a
    .line 48
    invoke-virtual {v5, v3, v7, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@14d
    .line 49
    :goto_5
    invoke-interface/range {v19 .. v19}, Landroid/database/Cursor;->moveToNext()Z

    #@150
    move-result v0
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    #@151
    if-nez v0, :cond_5

    #@153
    .line 50
    invoke-interface/range {v19 .. v19}, Landroid/database/Cursor;->close()V

    #@156
    move-object v10, v2

    #@157
    goto :goto_d

    #@158
    :cond_5
    move-object/from16 v7, v19

    #@15a
    goto :goto_2

    #@15b
    :cond_6
    move-object/from16 v17, v5

    #@15d
    move-object/from16 v19, v7

    #@15f
    invoke-interface/range {v19 .. v19}, Landroid/database/Cursor;->close()V

    #@162
    :cond_7
    :goto_6
    move-object v10, v0

    #@163
    goto :goto_d

    #@164
    :goto_7
    move-object/from16 v7, v19

    #@166
    goto :goto_c

    #@167
    :catch_4
    move-exception v0

    #@168
    move-object/from16 v17, v5

    #@16a
    goto :goto_4

    #@16b
    :goto_8
    move-object/from16 v7, v19

    #@16d
    goto :goto_b

    #@16e
    :catchall_2
    move-exception v0

    #@16f
    goto :goto_9

    #@170
    :catch_5
    move-exception v0

    #@171
    move-object/from16 v17, v5

    #@173
    goto :goto_a

    #@174
    :goto_9
    const/4 v7, 0x0

    #@175
    goto :goto_c

    #@176
    :goto_a
    const/4 v7, 0x0

    #@177
    .line 51
    :goto_b
    :try_start_7
    invoke-virtual {v10}, Lax/bd/d3;->b()Lax/bd/w1;

    #@17a
    move-result-object v2

    #@17b
    .line 52
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    #@17d
    .line 53
    invoke-static {v11}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@180
    move-result-object v5

    #@181
    .line 54
    invoke-virtual {v2, v4, v5, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@184
    .line 55
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    #@186
    if-eqz v7, :cond_7

    #@188
    .line 56
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@18b
    goto :goto_6

    #@18c
    :catchall_3
    move-exception v0

    #@18d
    :goto_c
    if-eqz v7, :cond_8

    #@18f
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@192
    .line 57
    :cond_8
    throw v0

    #@193
    :cond_9
    move/from16 v16, v2

    #@195
    move-object/from16 v17, v5

    #@197
    goto :goto_6

    #@198
    .line 58
    :goto_d
    invoke-virtual {v15}, Lax/bd/b9;->g0()Lax/bd/v;

    #@19b
    move-result-object v0

    #@19c
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@19e
    check-cast v2, Lax/bd/d3;

    #@1a0
    iget-object v5, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@1a2
    .line 59
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    #@1a5
    .line 60
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    #@1a8
    .line 61
    invoke-static {v5}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@1ab
    .line 62
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@1ae
    move-result-object v18

    #@1af
    :try_start_8
    const-string v19, "audience_filter_values"

    #@1b1
    filled-new-array {v6, v8}, [Ljava/lang/String;

    #@1b4
    move-result-object v20

    #@1b5
    const-string v21, "app_id=?"

    #@1b7
    filled-new-array {v5}, [Ljava/lang/String;

    #@1ba
    move-result-object v22

    #@1bb
    const/16 v24, 0x0

    #@1bd
    const/16 v25, 0x0

    #@1bf
    const/16 v23, 0x0

    #@1c1
    .line 63
    invoke-virtual/range {v18 .. v25}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    #@1c4
    move-result-object v7
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_c
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    #@1c5
    .line 64
    :try_start_9
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    #@1c8
    move-result v0

    #@1c9
    if-nez v0, :cond_a

    #@1cb
    .line 65
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_9
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    #@1cd
    .line 66
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@1d0
    move-object v11, v0

    #@1d1
    move-object/from16 v20, v3

    #@1d3
    move-object/from16 v21, v4

    #@1d5
    goto/16 :goto_16

    #@1d7
    :catchall_4
    move-exception v0

    #@1d8
    goto/16 :goto_60

    #@1da
    :catch_6
    move-exception v0

    #@1db
    move-object/from16 v18, v2

    #@1dd
    :goto_e
    move-object/from16 v20, v3

    #@1df
    :goto_f
    move-object/from16 v21, v4

    #@1e1
    :goto_10
    move-object/from16 v22, v5

    #@1e3
    goto/16 :goto_15

    #@1e5
    .line 67
    :cond_a
    :try_start_a
    new-instance v11, Lax/a0/a;

    #@1e7
    .line 68
    invoke-direct {v11}, Lax/a0/a;-><init>()V
    :try_end_a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    #@1ea
    move-object/from16 v18, v2

    #@1ec
    :goto_11
    const/4 v2, 0x0

    #@1ed
    .line 69
    :try_start_b
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getInt(I)I

    #@1f0
    move-result v19

    #@1f1
    const/4 v2, 0x1

    #@1f2
    .line 70
    invoke-interface {v7, v2}, Landroid/database/Cursor;->getBlob(I)[B

    #@1f5
    move-result-object v0
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_b .. :try_end_b} :catch_7
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    #@1f6
    .line 71
    :try_start_c
    invoke-static {}, Lax/xc/z5;->y()Lax/xc/y5;

    #@1f9
    move-result-object v2

    #@1fa
    invoke-static {v2, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    #@1fd
    move-result-object v0

    #@1fe
    check-cast v0, Lax/xc/y5;

    #@200
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    #@203
    move-result-object v0

    #@204
    check-cast v0, Lax/xc/z5;
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_c .. :try_end_c} :catch_7
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    #@206
    .line 72
    :try_start_d
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@209
    move-result-object v2

    #@20a
    invoke-virtual {v11, v2, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@20d
    move-object/from16 v20, v3

    #@20f
    move-object/from16 v21, v4

    #@211
    move-object/from16 v22, v5

    #@213
    goto :goto_12

    #@214
    :catch_7
    move-exception v0

    #@215
    goto :goto_e

    #@216
    :catch_8
    move-exception v0

    #@217
    .line 73
    invoke-virtual/range {v18 .. v18}, Lax/bd/d3;->b()Lax/bd/w1;

    #@21a
    move-result-object v2

    #@21b
    .line 74
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;
    :try_end_d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_d .. :try_end_d} :catch_7
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    #@21d
    move-object/from16 v20, v3

    #@21f
    .line 75
    :try_start_e
    const-string v3, "Failed to merge filter results. appId, audienceId, error"
    :try_end_e
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_e .. :try_end_e} :catch_b
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    #@221
    move-object/from16 v21, v4

    #@223
    :try_start_f
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@226
    move-result-object v4
    :try_end_f
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_f .. :try_end_f} :catch_a
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    #@227
    move-object/from16 v22, v5

    #@229
    .line 76
    :try_start_10
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@22c
    move-result-object v5

    #@22d
    .line 77
    invoke-virtual {v2, v3, v4, v5, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    #@230
    .line 78
    :goto_12
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    #@233
    move-result v0
    :try_end_10
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_10 .. :try_end_10} :catch_9
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    #@234
    if-nez v0, :cond_b

    #@236
    .line 79
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@239
    goto :goto_16

    #@23a
    :cond_b
    move-object/from16 v3, v20

    #@23c
    move-object/from16 v4, v21

    #@23e
    move-object/from16 v5, v22

    #@240
    goto :goto_11

    #@241
    :catch_9
    move-exception v0

    #@242
    goto :goto_15

    #@243
    :catch_a
    move-exception v0

    #@244
    goto :goto_10

    #@245
    :catch_b
    move-exception v0

    #@246
    goto :goto_f

    #@247
    :catchall_5
    move-exception v0

    #@248
    goto :goto_13

    #@249
    :catch_c
    move-exception v0

    #@24a
    move-object/from16 v18, v2

    #@24c
    move-object/from16 v20, v3

    #@24e
    move-object/from16 v21, v4

    #@250
    move-object/from16 v22, v5

    #@252
    goto :goto_14

    #@253
    :goto_13
    const/4 v7, 0x0

    #@254
    goto/16 :goto_60

    #@256
    :goto_14
    const/4 v7, 0x0

    #@257
    .line 80
    :goto_15
    :try_start_11
    invoke-virtual/range {v18 .. v18}, Lax/bd/d3;->b()Lax/bd/w1;

    #@25a
    move-result-object v2

    #@25b
    .line 81
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    #@25d
    .line 82
    const-string v3, "Database error querying filter results. appId"

    #@25f
    invoke-static/range {v22 .. v22}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@262
    move-result-object v4

    #@263
    .line 83
    invoke-virtual {v2, v3, v4, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@266
    .line 84
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    #@268
    if-eqz v7, :cond_c

    #@26a
    .line 85
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@26d
    :cond_c
    move-object v11, v0

    #@26e
    .line 86
    :goto_16
    invoke-interface {v11}, Ljava/util/Map;->isEmpty()Z

    #@271
    move-result v0

    #@272
    if-eqz v0, :cond_d

    #@274
    move-object/from16 v12, v20

    #@276
    move-object/from16 v20, v15

    #@278
    move-object v15, v6

    #@279
    :goto_17
    move-object/from16 v11, v17

    #@27b
    move-object/from16 v10, v21

    #@27d
    goto/16 :goto_31

    #@27f
    .line 87
    :cond_d
    new-instance v2, Ljava/util/HashSet;

    #@281
    .line 88
    invoke-interface {v11}, Ljava/util/Map;->keySet()Ljava/util/Set;

    #@284
    move-result-object v0

    #@285
    invoke-direct {v2, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    #@288
    if-eqz v16, :cond_1c

    #@28a
    iget-object v3, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@28c
    .line 89
    invoke-virtual {v15}, Lax/bd/b9;->g0()Lax/bd/v;

    #@28f
    move-result-object v4

    #@290
    iget-object v5, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@292
    .line 90
    invoke-virtual {v4}, Lax/bd/n8;->j()V

    #@295
    .line 91
    invoke-virtual {v4}, Lax/bd/f4;->i()V

    #@298
    .line 92
    invoke-static {v5}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@29b
    new-instance v0, Lax/a0/a;

    #@29d
    .line 93
    invoke-direct {v0}, Lax/a0/a;-><init>()V

    #@2a0
    .line 94
    invoke-virtual {v4}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@2a3
    move-result-object v7

    #@2a4
    move-object/from16 v16, v2

    #@2a6
    :try_start_12
    const-string v2, "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;"
    :try_end_12
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_12 .. :try_end_12} :catch_f
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    #@2a8
    move-object/from16 v18, v3

    #@2aa
    :try_start_13
    filled-new-array {v5, v5}, [Ljava/lang/String;

    #@2ad
    move-result-object v3

    #@2ae
    .line 95
    invoke-virtual {v7, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    #@2b1
    move-result-object v2
    :try_end_13
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_13 .. :try_end_13} :catch_e
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    #@2b2
    .line 96
    :try_start_14
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    #@2b5
    move-result v3

    #@2b6
    if-eqz v3, :cond_10

    #@2b8
    :cond_e
    const/4 v3, 0x0

    #@2b9
    .line 97
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    #@2bc
    move-result v7

    #@2bd
    .line 98
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@2c0
    move-result-object v3

    #@2c1
    invoke-virtual {v0, v3}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@2c4
    move-result-object v7

    #@2c5
    check-cast v7, Ljava/util/List;

    #@2c7
    if-nez v7, :cond_f

    #@2c9
    new-instance v7, Ljava/util/ArrayList;

    #@2cb
    .line 99
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    #@2ce
    .line 100
    invoke-virtual {v0, v3, v7}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@2d1
    :cond_f
    const/4 v3, 0x1

    #@2d2
    goto :goto_18

    #@2d3
    :catchall_6
    move-exception v0

    #@2d4
    goto :goto_1a

    #@2d5
    :catch_d
    move-exception v0

    #@2d6
    goto :goto_1d

    #@2d7
    .line 101
    :goto_18
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    #@2da
    move-result v19

    #@2db
    .line 102
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@2de
    move-result-object v3

    #@2df
    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    #@2e2
    .line 103
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    #@2e5
    move-result v3
    :try_end_14
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_14 .. :try_end_14} :catch_d
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    #@2e6
    if-nez v3, :cond_e

    #@2e8
    .line 104
    :goto_19
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    #@2eb
    goto :goto_1e

    #@2ec
    .line 105
    :cond_10
    :try_start_15
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_15
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_15 .. :try_end_15} :catch_d
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    #@2ee
    goto :goto_19

    #@2ef
    :goto_1a
    move-object v7, v2

    #@2f0
    goto/16 :goto_25

    #@2f2
    :catchall_7
    move-exception v0

    #@2f3
    goto :goto_1b

    #@2f4
    :catch_e
    move-exception v0

    #@2f5
    goto :goto_1c

    #@2f6
    :goto_1b
    const/4 v7, 0x0

    #@2f7
    goto/16 :goto_25

    #@2f9
    :catch_f
    move-exception v0

    #@2fa
    move-object/from16 v18, v3

    #@2fc
    :goto_1c
    const/4 v2, 0x0

    #@2fd
    .line 106
    :goto_1d
    :try_start_16
    iget-object v3, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    #@2ff
    check-cast v3, Lax/bd/d3;

    #@301
    .line 107
    invoke-virtual {v3}, Lax/bd/d3;->b()Lax/bd/w1;

    #@304
    move-result-object v3

    #@305
    .line 108
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    #@307
    .line 109
    const-string v4, "Database error querying scoped filters. appId"

    #@309
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@30c
    move-result-object v5

    #@30d
    .line 110
    invoke-virtual {v3, v4, v5, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@310
    .line 111
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    #@312
    if-eqz v2, :cond_11

    #@314
    goto :goto_19

    #@315
    .line 112
    :cond_11
    :goto_1e
    invoke-static/range {v18 .. v18}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@318
    .line 113
    new-instance v2, Lax/a0/a;

    #@31a
    .line 114
    invoke-direct {v2}, Lax/a0/a;-><init>()V

    #@31d
    .line 115
    invoke-interface {v11}, Ljava/util/Map;->isEmpty()Z

    #@320
    move-result v3

    #@321
    if-eqz v3, :cond_13

    #@323
    :cond_12
    move-object/from16 v19, v6

    #@325
    move/from16 v25, v12

    #@327
    goto/16 :goto_24

    #@329
    .line 116
    :cond_13
    invoke-interface {v11}, Ljava/util/Map;->keySet()Ljava/util/Set;

    #@32c
    move-result-object v3

    #@32d
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    #@330
    move-result-object v3

    #@331
    :goto_1f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    #@334
    move-result v4

    #@335
    if-eqz v4, :cond_12

    #@337
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@33a
    move-result-object v4

    #@33b
    check-cast v4, Ljava/lang/Integer;

    #@33d
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@340
    .line 117
    invoke-interface {v11, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@343
    move-result-object v5

    #@344
    check-cast v5, Lax/xc/z5;

    #@346
    .line 118
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@349
    move-result-object v7

    #@34a
    check-cast v7, Ljava/util/List;

    #@34c
    if-eqz v7, :cond_14

    #@34e
    .line 119
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    #@351
    move-result v18

    #@352
    if-eqz v18, :cond_15

    #@354
    :cond_14
    move-object/from16 v18, v0

    #@356
    move-object/from16 v22, v3

    #@358
    move-object/from16 v19, v6

    #@35a
    move/from16 v25, v12

    #@35c
    goto/16 :goto_23

    #@35e
    :cond_15
    move-object/from16 v18, v0

    #@360
    .line 120
    invoke-virtual {v15}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@363
    move-result-object v0

    #@364
    .line 121
    invoke-virtual {v5}, Lax/xc/z5;->s()Ljava/util/List;

    #@367
    move-result-object v19

    #@368
    move-object/from16 v22, v3

    #@36a
    move-object/from16 v3, v19

    #@36c
    check-cast v3, Lax/xc/l9;

    #@36e
    invoke-virtual {v0, v3, v7}, Lax/bd/e9;->M(Lax/xc/l9;Ljava/util/List;)Ljava/util/List;

    #@371
    move-result-object v0

    #@372
    .line 122
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    #@375
    move-result v3

    #@376
    if-nez v3, :cond_1a

    #@378
    .line 123
    invoke-virtual {v5}, Lax/xc/g9;->k()Lax/xc/c9;

    #@37b
    move-result-object v3

    #@37c
    check-cast v3, Lax/xc/y5;

    #@37e
    invoke-virtual {v3}, Lax/xc/y5;->m()V

    #@381
    .line 124
    invoke-virtual {v3}, Lax/xc/c9;->g()V

    #@384
    move-object/from16 v19, v6

    #@386
    iget-object v6, v3, Lax/xc/c9;->X:Lax/xc/g9;

    #@388
    .line 125
    check-cast v6, Lax/xc/z5;

    #@38a
    invoke-virtual {v6, v0}, Lax/xc/z5;->C(Ljava/util/List;)V

    #@38d
    .line 126
    invoke-virtual {v15}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@390
    move-result-object v0

    #@391
    .line 127
    invoke-virtual {v5}, Lax/xc/z5;->q()Ljava/util/List;

    #@394
    move-result-object v6

    #@395
    check-cast v6, Lax/xc/l9;

    #@397
    invoke-virtual {v0, v6, v7}, Lax/bd/e9;->M(Lax/xc/l9;Ljava/util/List;)Ljava/util/List;

    #@39a
    move-result-object v0

    #@39b
    .line 128
    invoke-virtual {v3}, Lax/xc/y5;->l()V

    #@39e
    .line 129
    invoke-virtual {v3}, Lax/xc/c9;->g()V

    #@3a1
    iget-object v6, v3, Lax/xc/c9;->X:Lax/xc/g9;

    #@3a3
    .line 130
    check-cast v6, Lax/xc/z5;

    #@3a5
    invoke-virtual {v6, v0}, Lax/xc/z5;->A(Ljava/lang/Iterable;)V

    #@3a8
    .line 131
    new-instance v0, Ljava/util/ArrayList;

    #@3aa
    .line 132
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    #@3ad
    .line 133
    invoke-virtual {v5}, Lax/xc/z5;->u()Lax/xc/m9;

    #@3b0
    move-result-object v6

    #@3b1
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@3b4
    move-result-object v6

    #@3b5
    :goto_20
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    #@3b8
    move-result v23

    #@3b9
    if-eqz v23, :cond_17

    #@3bb
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@3be
    move-result-object v23

    #@3bf
    move-object/from16 v24, v6

    #@3c1
    move-object/from16 v6, v23

    #@3c3
    check-cast v6, Lax/xc/i5;

    #@3c5
    .line 134
    invoke-virtual {v6}, Lax/xc/i5;->r()I

    #@3c8
    move-result v23

    #@3c9
    move/from16 v25, v12

    #@3cb
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@3ce
    move-result-object v12

    #@3cf
    invoke-interface {v7, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    #@3d2
    move-result v12

    #@3d3
    if-nez v12, :cond_16

    #@3d5
    .line 135
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@3d8
    :cond_16
    move-object/from16 v6, v24

    #@3da
    move/from16 v12, v25

    #@3dc
    goto :goto_20

    #@3dd
    :cond_17
    move/from16 v25, v12

    #@3df
    .line 136
    invoke-virtual {v3}, Lax/xc/y5;->n()V

    #@3e2
    .line 137
    invoke-virtual {v3}, Lax/xc/c9;->g()V

    #@3e5
    iget-object v6, v3, Lax/xc/c9;->X:Lax/xc/g9;

    #@3e7
    .line 138
    check-cast v6, Lax/xc/z5;

    #@3e9
    invoke-virtual {v6, v0}, Lax/xc/z5;->E(Ljava/util/ArrayList;)V

    #@3ec
    .line 139
    new-instance v0, Ljava/util/ArrayList;

    #@3ee
    .line 140
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    #@3f1
    .line 141
    invoke-virtual {v5}, Lax/xc/z5;->w()Ljava/util/List;

    #@3f4
    move-result-object v5

    #@3f5
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@3f8
    move-result-object v5

    #@3f9
    :cond_18
    :goto_21
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    #@3fc
    move-result v6

    #@3fd
    if-eqz v6, :cond_19

    #@3ff
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@402
    move-result-object v6

    #@403
    check-cast v6, Lax/xc/b6;

    #@405
    .line 142
    invoke-virtual {v6}, Lax/xc/b6;->r()I

    #@408
    move-result v12

    #@409
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@40c
    move-result-object v12

    #@40d
    invoke-interface {v7, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    #@410
    move-result v12

    #@411
    if-nez v12, :cond_18

    #@413
    .line 143
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@416
    goto :goto_21

    #@417
    .line 144
    :cond_19
    invoke-virtual {v3}, Lax/xc/y5;->o()V

    #@41a
    .line 145
    invoke-virtual {v3}, Lax/xc/c9;->g()V

    #@41d
    iget-object v5, v3, Lax/xc/c9;->X:Lax/xc/g9;

    #@41f
    .line 146
    check-cast v5, Lax/xc/z5;

    #@421
    invoke-virtual {v5, v0}, Lax/xc/z5;->G(Ljava/lang/Iterable;)V

    #@424
    .line 147
    invoke-virtual {v3}, Lax/xc/c9;->i()Lax/xc/g9;

    #@427
    move-result-object v0

    #@428
    check-cast v0, Lax/xc/z5;

    #@42a
    invoke-virtual {v2, v4, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@42d
    :goto_22
    move-object/from16 v0, v18

    #@42f
    move-object/from16 v6, v19

    #@431
    move-object/from16 v3, v22

    #@433
    move/from16 v12, v25

    #@435
    goto/16 :goto_1f

    #@437
    :cond_1a
    move-object/from16 v0, v18

    #@439
    move-object/from16 v3, v22

    #@43b
    goto/16 :goto_1f

    #@43d
    .line 148
    :goto_23
    invoke-virtual {v2, v4, v5}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@440
    goto :goto_22

    #@441
    :goto_24
    move-object v12, v2

    #@442
    goto :goto_26

    #@443
    :goto_25
    if-eqz v7, :cond_1b

    #@445
    .line 149
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@448
    .line 150
    :cond_1b
    throw v0

    #@449
    :cond_1c
    move-object/from16 v16, v2

    #@44b
    move-object/from16 v19, v6

    #@44d
    move/from16 v25, v12

    #@44f
    move-object v12, v11

    #@450
    .line 151
    :goto_26
    invoke-virtual/range {v16 .. v16}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    #@453
    move-result-object v16

    #@454
    :goto_27
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    #@457
    move-result v0

    #@458
    if-eqz v0, :cond_2c

    #@45a
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@45d
    move-result-object v0

    #@45e
    check-cast v0, Ljava/lang/Integer;

    #@460
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@463
    .line 152
    invoke-interface {v12, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@466
    move-result-object v2

    #@467
    check-cast v2, Lax/xc/z5;

    #@469
    new-instance v4, Ljava/util/BitSet;

    #@46b
    .line 153
    invoke-direct {v4}, Ljava/util/BitSet;-><init>()V

    #@46e
    new-instance v5, Ljava/util/BitSet;

    #@470
    .line 154
    invoke-direct {v5}, Ljava/util/BitSet;-><init>()V

    #@473
    new-instance v6, Lax/a0/a;

    #@475
    .line 155
    invoke-direct {v6}, Lax/a0/a;-><init>()V

    #@478
    if-eqz v2, :cond_1d

    #@47a
    .line 156
    invoke-virtual {v2}, Lax/xc/z5;->v()I

    #@47d
    move-result v3

    #@47e
    if-nez v3, :cond_1e

    #@480
    :cond_1d
    move-object/from16 v22, v2

    #@482
    goto :goto_2a

    #@483
    .line 157
    :cond_1e
    invoke-virtual {v2}, Lax/xc/z5;->u()Lax/xc/m9;

    #@486
    move-result-object v3

    #@487
    .line 158
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@48a
    move-result-object v3

    #@48b
    :cond_1f
    :goto_28
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    #@48e
    move-result v7

    #@48f
    if-eqz v7, :cond_1d

    #@491
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@494
    move-result-object v7

    #@495
    check-cast v7, Lax/xc/i5;

    #@497
    .line 159
    invoke-virtual {v7}, Lax/xc/i5;->q()Z

    #@49a
    move-result v18

    #@49b
    if-eqz v18, :cond_1f

    #@49d
    .line 160
    invoke-virtual {v7}, Lax/xc/i5;->r()I

    #@4a0
    move-result v18

    #@4a1
    move-object/from16 v22, v2

    #@4a3
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@4a6
    move-result-object v2

    #@4a7
    .line 161
    invoke-virtual {v7}, Lax/xc/i5;->s()Z

    #@4aa
    move-result v18

    #@4ab
    if-eqz v18, :cond_20

    #@4ad
    .line 162
    invoke-virtual {v7}, Lax/xc/i5;->t()J

    #@4b0
    move-result-wide v23

    #@4b1
    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@4b4
    move-result-object v7

    #@4b5
    goto :goto_29

    #@4b6
    :cond_20
    const/4 v7, 0x0

    #@4b7
    .line 163
    :goto_29
    invoke-virtual {v6, v2, v7}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@4ba
    move-object/from16 v2, v22

    #@4bc
    goto :goto_28

    #@4bd
    .line 164
    :goto_2a
    new-instance v7, Lax/a0/a;

    #@4bf
    .line 165
    invoke-direct {v7}, Lax/a0/a;-><init>()V

    #@4c2
    if-eqz v22, :cond_21

    #@4c4
    .line 166
    invoke-virtual/range {v22 .. v22}, Lax/xc/z5;->x()I

    #@4c7
    move-result v2

    #@4c8
    if-nez v2, :cond_22

    #@4ca
    :cond_21
    move-object/from16 v24, v12

    #@4cc
    goto :goto_2c

    #@4cd
    .line 167
    :cond_22
    invoke-virtual/range {v22 .. v22}, Lax/xc/z5;->w()Ljava/util/List;

    #@4d0
    move-result-object v2

    #@4d1
    .line 168
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@4d4
    move-result-object v2

    #@4d5
    :cond_23
    :goto_2b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    #@4d8
    move-result v3

    #@4d9
    if-eqz v3, :cond_21

    #@4db
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@4de
    move-result-object v3

    #@4df
    check-cast v3, Lax/xc/b6;

    #@4e1
    .line 169
    invoke-virtual {v3}, Lax/xc/b6;->q()Z

    #@4e4
    move-result v18

    #@4e5
    if-eqz v18, :cond_23

    #@4e7
    invoke-virtual {v3}, Lax/xc/b6;->t()I

    #@4ea
    move-result v18

    #@4eb
    if-lez v18, :cond_23

    #@4ed
    .line 170
    invoke-virtual {v3}, Lax/xc/b6;->r()I

    #@4f0
    move-result v18

    #@4f1
    move-object/from16 v23, v2

    #@4f3
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@4f6
    move-result-object v2

    #@4f7
    .line 171
    invoke-virtual {v3}, Lax/xc/b6;->t()I

    #@4fa
    move-result v18

    #@4fb
    move-object/from16 v24, v12

    #@4fd
    add-int/lit8 v12, v18, -0x1

    #@4ff
    invoke-virtual {v3, v12}, Lax/xc/b6;->u(I)J

    #@502
    move-result-wide v26

    #@503
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@506
    move-result-object v3

    #@507
    .line 172
    invoke-virtual {v7, v2, v3}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@50a
    move-object/from16 v2, v23

    #@50c
    move-object/from16 v12, v24

    #@50e
    goto :goto_2b

    #@50f
    :goto_2c
    if-eqz v22, :cond_26

    #@511
    const/4 v2, 0x0

    #@512
    .line 173
    :goto_2d
    invoke-virtual/range {v22 .. v22}, Lax/xc/z5;->r()I

    #@515
    move-result v3

    #@516
    mul-int/lit8 v3, v3, 0x40

    #@518
    if-ge v2, v3, :cond_26

    #@51a
    invoke-virtual/range {v22 .. v22}, Lax/xc/z5;->q()Ljava/util/List;

    #@51d
    move-result-object v3

    #@51e
    .line 174
    check-cast v3, Lax/xc/l9;

    #@520
    invoke-static {v3, v2}, Lax/bd/e9;->K(Lax/xc/l9;I)Z

    #@523
    move-result v3

    #@524
    if-eqz v3, :cond_24

    #@526
    .line 175
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@529
    move-result-object v3

    #@52a
    .line 176
    iget-object v3, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    #@52c
    .line 177
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@52f
    move-result-object v12

    #@530
    move/from16 v18, v13

    #@532
    const-string v13, "Filter already evaluated. audience ID, filter ID"

    #@534
    invoke-virtual {v3, v13, v0, v12}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@537
    .line 178
    invoke-virtual {v5, v2}, Ljava/util/BitSet;->set(I)V

    #@53a
    invoke-virtual/range {v22 .. v22}, Lax/xc/z5;->s()Ljava/util/List;

    #@53d
    move-result-object v3

    #@53e
    .line 179
    check-cast v3, Lax/xc/l9;

    #@540
    invoke-static {v3, v2}, Lax/bd/e9;->K(Lax/xc/l9;I)Z

    #@543
    move-result v3

    #@544
    if-eqz v3, :cond_25

    #@546
    .line 180
    invoke-virtual {v4, v2}, Ljava/util/BitSet;->set(I)V

    #@549
    goto :goto_2e

    #@54a
    :cond_24
    move/from16 v18, v13

    #@54c
    .line 181
    :cond_25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@54f
    move-result-object v3

    #@550
    invoke-virtual {v6, v3}, Lax/a0/s;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    #@553
    :goto_2e
    add-int/lit8 v2, v2, 0x1

    #@555
    move/from16 v13, v18

    #@557
    goto :goto_2d

    #@558
    :cond_26
    move/from16 v18, v13

    #@55a
    .line 182
    invoke-interface {v11, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@55d
    move-result-object v2

    #@55e
    move-object v3, v2

    #@55f
    check-cast v3, Lax/xc/z5;

    #@561
    if-eqz v18, :cond_27

    #@563
    if-eqz v25, :cond_27

    #@565
    .line 183
    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@568
    move-result-object v2

    #@569
    check-cast v2, Ljava/util/List;

    #@56b
    if-eqz v2, :cond_27

    #@56d
    iget-object v12, v1, Lax/bd/e;->q0:Ljava/lang/Long;

    #@56f
    if-eqz v12, :cond_27

    #@571
    iget-object v12, v1, Lax/bd/e;->p0:Ljava/lang/Long;

    #@573
    if-nez v12, :cond_28

    #@575
    :cond_27
    move-object/from16 v22, v0

    #@577
    goto :goto_30

    #@578
    .line 184
    :cond_28
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@57b
    move-result-object v2

    #@57c
    :goto_2f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    #@57f
    move-result v12

    #@580
    if-eqz v12, :cond_27

    #@582
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@585
    move-result-object v12

    #@586
    check-cast v12, Lax/xc/c3;

    #@588
    .line 185
    invoke-virtual {v12}, Lax/xc/c3;->r()I

    #@58b
    move-result v13

    #@58c
    move-object/from16 v22, v0

    #@58e
    iget-object v0, v1, Lax/bd/e;->q0:Ljava/lang/Long;

    #@590
    .line 186
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    #@593
    move-result-wide v26

    #@594
    const-wide/16 v28, 0x3e8

    #@596
    div-long v26, v26, v28

    #@598
    .line 187
    invoke-virtual {v12}, Lax/xc/c3;->z()Z

    #@59b
    move-result v0

    #@59c
    if-eqz v0, :cond_29

    #@59e
    iget-object v0, v1, Lax/bd/e;->p0:Ljava/lang/Long;

    #@5a0
    .line 188
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    #@5a3
    move-result-wide v26

    #@5a4
    div-long v26, v26, v28

    #@5a6
    .line 189
    :cond_29
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@5a9
    move-result-object v0

    #@5aa
    invoke-virtual {v6, v0}, Lax/a0/s;->containsKey(Ljava/lang/Object;)Z

    #@5ad
    move-result v12

    #@5ae
    if-eqz v12, :cond_2a

    #@5b0
    .line 190
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@5b3
    move-result-object v12

    #@5b4
    invoke-virtual {v6, v0, v12}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@5b7
    .line 191
    :cond_2a
    invoke-virtual {v7, v0}, Lax/a0/s;->containsKey(Ljava/lang/Object;)Z

    #@5ba
    move-result v12

    #@5bb
    if-eqz v12, :cond_2b

    #@5bd
    .line 192
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@5c0
    move-result-object v12

    #@5c1
    invoke-virtual {v7, v0, v12}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@5c4
    :cond_2b
    move-object/from16 v0, v22

    #@5c6
    goto :goto_2f

    #@5c7
    .line 193
    :goto_30
    new-instance v0, Lax/bd/p9;

    #@5c9
    iget-object v2, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@5cb
    move-object/from16 v12, v20

    #@5cd
    move-object/from16 v13, v22

    #@5cf
    move-object/from16 v20, v15

    #@5d1
    move-object/from16 v15, v19

    #@5d3
    move-object/from16 v19, v11

    #@5d5
    move-object/from16 v11, v17

    #@5d7
    move-object/from16 v17, v10

    #@5d9
    move-object/from16 v10, v21

    #@5db
    .line 194
    invoke-direct/range {v0 .. v7}, Lax/bd/p9;-><init>(Lax/bd/e;Ljava/lang/String;Lax/xc/z5;Ljava/util/BitSet;Ljava/util/BitSet;Lax/a0/a;Lax/a0/a;)V

    #@5de
    iget-object v2, v1, Lax/bd/e;->o0:Lax/a0/a;

    #@5e0
    .line 195
    invoke-virtual {v2, v13, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@5e3
    move-object/from16 v10, v17

    #@5e5
    move/from16 v13, v18

    #@5e7
    move-object/from16 v17, v11

    #@5e9
    move-object/from16 v11, v19

    #@5eb
    move-object/from16 v19, v15

    #@5ed
    move-object/from16 v15, v20

    #@5ef
    move-object/from16 v20, v12

    #@5f1
    move-object/from16 v12, v24

    #@5f3
    goto/16 :goto_27

    #@5f5
    :cond_2c
    move-object/from16 v12, v20

    #@5f7
    move-object/from16 v20, v15

    #@5f9
    move-object/from16 v15, v19

    #@5fb
    goto/16 :goto_17

    #@5fd
    .line 196
    :goto_31
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    #@600
    move-result v0

    #@601
    const-string v2, "Skipping failed audience ID"

    #@603
    if-eqz v0, :cond_2d

    #@605
    goto/16 :goto_44

    #@607
    .line 197
    :cond_2d
    new-instance v3, Lax/bd/q9;

    #@609
    .line 198
    invoke-direct {v3, v1}, Lax/bd/q9;-><init>(Lax/bd/e;)V

    #@60c
    new-instance v4, Lax/a0/a;

    #@60e
    .line 199
    invoke-direct {v4}, Lax/a0/a;-><init>()V

    #@611
    .line 200
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@614
    move-result-object v5

    #@615
    :cond_2e
    :goto_32
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    #@618
    move-result v0

    #@619
    if-eqz v0, :cond_3b

    #@61b
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@61e
    move-result-object v0

    #@61f
    check-cast v0, Lax/xc/k5;

    #@621
    iget-object v6, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@623
    .line 201
    invoke-virtual {v3, v0, v6}, Lax/bd/q9;->a(Lax/xc/k5;Ljava/lang/String;)Lax/xc/k5;

    #@626
    move-result-object v24

    #@627
    if-eqz v24, :cond_2e

    #@629
    .line 202
    invoke-virtual/range {v20 .. v20}, Lax/bd/b9;->g0()Lax/bd/v;

    #@62c
    move-result-object v6

    #@62d
    iget-object v7, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@62f
    invoke-virtual/range {v24 .. v24}, Lax/xc/k5;->t()Ljava/lang/String;

    #@632
    move-result-object v13

    #@633
    .line 203
    invoke-virtual {v6, v7, v0, v13}, Lax/bd/v;->S(Ljava/lang/String;Lax/xc/k5;Ljava/lang/String;)Lax/bd/d0;

    #@636
    move-result-object v6

    #@637
    .line 204
    invoke-virtual/range {v20 .. v20}, Lax/bd/b9;->g0()Lax/bd/v;

    #@63a
    move-result-object v0

    #@63b
    .line 205
    invoke-virtual {v0, v14, v6}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    #@63e
    if-nez p6, :cond_2e

    #@640
    move-object/from16 v16, v14

    #@642
    .line 206
    iget-wide v13, v6, Lax/bd/d0;->c:J

    #@644
    invoke-virtual/range {v24 .. v24}, Lax/xc/k5;->t()Ljava/lang/String;

    #@647
    move-result-object v7

    #@648
    .line 207
    invoke-virtual {v4, v7}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@64b
    move-result-object v0

    #@64c
    check-cast v0, Ljava/util/Map;

    #@64e
    if-nez v0, :cond_34

    #@650
    .line 208
    invoke-virtual/range {v20 .. v20}, Lax/bd/b9;->g0()Lax/bd/v;

    #@653
    move-result-object v0

    #@654
    move-object/from16 v17, v3

    #@656
    iget-object v3, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@658
    check-cast v3, Lax/bd/d3;

    #@65a
    move-object/from16 p2, v3

    #@65c
    iget-object v3, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@65e
    .line 209
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    #@661
    .line 210
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    #@664
    .line 211
    invoke-static {v3}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@667
    .line 212
    invoke-static {v7}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@66a
    move-object/from16 v18, v5

    #@66c
    new-instance v5, Lax/a0/a;

    #@66e
    .line 213
    invoke-direct {v5}, Lax/a0/a;-><init>()V

    #@671
    .line 214
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@674
    move-result-object v25

    #@675
    :try_start_17
    const-string v26, "event_filters"

    #@677
    filled-new-array {v15, v11}, [Ljava/lang/String;

    #@67a
    move-result-object v27

    #@67b
    const-string v28, "app_id=? AND event_name=?"

    #@67d
    filled-new-array {v3, v7}, [Ljava/lang/String;

    #@680
    move-result-object v29
    :try_end_17
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_17 .. :try_end_17} :catch_15
    .catchall {:try_start_17 .. :try_end_17} :catchall_a

    #@681
    const/16 v31, 0x0

    #@683
    const/16 v32, 0x0

    #@685
    const/16 v30, 0x0

    #@687
    move-object/from16 v19, v3

    #@689
    .line 215
    :try_start_18
    invoke-virtual/range {v25 .. v32}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    #@68c
    move-result-object v3
    :try_end_18
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_18 .. :try_end_18} :catch_14
    .catchall {:try_start_18 .. :try_end_18} :catchall_a

    #@68d
    .line 216
    :try_start_19
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    #@690
    move-result v0
    :try_end_19
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_19 .. :try_end_19} :catch_13
    .catchall {:try_start_19 .. :try_end_19} :catchall_9

    #@691
    if-eqz v0, :cond_31

    #@693
    move-object/from16 v27, v6

    #@695
    :goto_33
    const/4 v6, 0x1

    #@696
    .line 217
    :try_start_1a
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getBlob(I)[B

    #@699
    move-result-object v0
    :try_end_1a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1a .. :try_end_1a} :catch_11
    .catchall {:try_start_1a .. :try_end_1a} :catchall_9

    #@69a
    .line 218
    :try_start_1b
    invoke-static {}, Lax/xc/c3;->C()Lax/xc/b3;

    #@69d
    move-result-object v6

    #@69e
    invoke-static {v6, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    #@6a1
    move-result-object v0

    #@6a2
    check-cast v0, Lax/xc/b3;

    #@6a4
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    #@6a7
    move-result-object v0

    #@6a8
    check-cast v0, Lax/xc/c3;
    :try_end_1b
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_12
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1b .. :try_end_1b} :catch_11
    .catchall {:try_start_1b .. :try_end_1b} :catchall_9

    #@6aa
    const/4 v6, 0x0

    #@6ab
    .line 219
    :try_start_1c
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    #@6ae
    move-result v21

    #@6af
    .line 220
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@6b2
    move-result-object v6

    #@6b3
    invoke-virtual {v5, v6}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@6b6
    move-result-object v21

    #@6b7
    check-cast v21, Ljava/util/List;
    :try_end_1c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1c .. :try_end_1c} :catch_11
    .catchall {:try_start_1c .. :try_end_1c} :catchall_9

    #@6b9
    if-nez v21, :cond_2f

    #@6bb
    move-object/from16 v22, v3

    #@6bd
    :try_start_1d
    new-instance v3, Ljava/util/ArrayList;

    #@6bf
    .line 221
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    #@6c2
    .line 222
    invoke-virtual {v5, v6, v3}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@6c5
    goto :goto_34

    #@6c6
    :catchall_8
    move-exception v0

    #@6c7
    goto :goto_37

    #@6c8
    :catch_10
    move-exception v0

    #@6c9
    goto :goto_3b

    #@6ca
    :cond_2f
    move-object/from16 v22, v3

    #@6cc
    move-object/from16 v3, v21

    #@6ce
    .line 223
    :goto_34
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    #@6d1
    goto :goto_35

    #@6d2
    :catchall_9
    move-exception v0

    #@6d3
    move-object/from16 v22, v3

    #@6d5
    goto :goto_37

    #@6d6
    :catch_11
    move-exception v0

    #@6d7
    move-object/from16 v22, v3

    #@6d9
    goto :goto_3b

    #@6da
    :catch_12
    move-exception v0

    #@6db
    move-object/from16 v22, v3

    #@6dd
    .line 224
    invoke-virtual/range {p2 .. p2}, Lax/bd/d3;->b()Lax/bd/w1;

    #@6e0
    move-result-object v3

    #@6e1
    .line 225
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    #@6e3
    .line 226
    invoke-static/range {v19 .. v19}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@6e6
    move-result-object v6

    #@6e7
    .line 227
    invoke-virtual {v3, v12, v6, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@6ea
    .line 228
    :goto_35
    invoke-interface/range {v22 .. v22}, Landroid/database/Cursor;->moveToNext()Z

    #@6ed
    move-result v0
    :try_end_1d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1d .. :try_end_1d} :catch_10
    .catchall {:try_start_1d .. :try_end_1d} :catchall_8

    #@6ee
    if-nez v0, :cond_30

    #@6f0
    .line 229
    invoke-interface/range {v22 .. v22}, Landroid/database/Cursor;->close()V

    #@6f3
    move-object v0, v5

    #@6f4
    goto :goto_3c

    #@6f5
    :cond_30
    move-object/from16 v3, v22

    #@6f7
    goto :goto_33

    #@6f8
    :cond_31
    move-object/from16 v22, v3

    #@6fa
    move-object/from16 v27, v6

    #@6fc
    .line 230
    :try_start_1e
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_1e
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1e .. :try_end_1e} :catch_10
    .catchall {:try_start_1e .. :try_end_1e} :catchall_8

    #@6fe
    .line 231
    :goto_36
    invoke-interface/range {v22 .. v22}, Landroid/database/Cursor;->close()V

    #@701
    goto :goto_3c

    #@702
    :goto_37
    move-object/from16 v7, v22

    #@704
    goto :goto_3d

    #@705
    :catch_13
    move-exception v0

    #@706
    move-object/from16 v22, v3

    #@708
    move-object/from16 v27, v6

    #@70a
    goto :goto_3b

    #@70b
    :catchall_a
    move-exception v0

    #@70c
    goto :goto_39

    #@70d
    :catch_14
    move-exception v0

    #@70e
    :goto_38
    move-object/from16 v27, v6

    #@710
    goto :goto_3a

    #@711
    :catch_15
    move-exception v0

    #@712
    move-object/from16 v19, v3

    #@714
    goto :goto_38

    #@715
    :goto_39
    const/4 v7, 0x0

    #@716
    goto :goto_3d

    #@717
    :goto_3a
    const/16 v22, 0x0

    #@719
    .line 232
    :goto_3b
    :try_start_1f
    invoke-virtual/range {p2 .. p2}, Lax/bd/d3;->b()Lax/bd/w1;

    #@71c
    move-result-object v3

    #@71d
    .line 233
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    #@71f
    .line 234
    invoke-static/range {v19 .. v19}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@722
    move-result-object v5

    #@723
    .line 235
    invoke-virtual {v3, v10, v5, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@726
    .line 236
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_8

    #@728
    if-eqz v22, :cond_32

    #@72a
    goto :goto_36

    #@72b
    .line 237
    :cond_32
    :goto_3c
    invoke-virtual {v4, v7, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@72e
    goto :goto_3e

    #@72f
    :goto_3d
    if-eqz v7, :cond_33

    #@731
    .line 238
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@734
    .line 239
    :cond_33
    throw v0

    #@735
    :cond_34
    move-object/from16 v17, v3

    #@737
    move-object/from16 v18, v5

    #@739
    move-object/from16 v27, v6

    #@73b
    .line 240
    :goto_3e
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    #@73e
    move-result-object v3

    #@73f
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    #@742
    move-result-object v3

    #@743
    :goto_3f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    #@746
    move-result v5

    #@747
    if-eqz v5, :cond_3a

    #@749
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@74c
    move-result-object v5

    #@74d
    check-cast v5, Ljava/lang/Integer;

    #@74f
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    #@752
    move-result v6

    #@753
    iget-object v7, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@755
    .line 241
    invoke-virtual {v7, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    #@758
    move-result v7

    #@759
    if-eqz v7, :cond_35

    #@75b
    .line 242
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@75e
    move-result-object v6

    #@75f
    .line 243
    iget-object v6, v6, Lax/bd/w1;->w0:Lax/bd/u1;

    #@761
    .line 244
    invoke-virtual {v6, v5, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@764
    goto :goto_3f

    #@765
    .line 245
    :cond_35
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@768
    move-result-object v7

    #@769
    check-cast v7, Ljava/util/List;

    #@76b
    .line 246
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@76e
    move-result-object v7

    #@76f
    const/16 v19, 0x1

    #@771
    :goto_40
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    #@774
    move-result v21

    #@775
    if-eqz v21, :cond_38

    #@777
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@77a
    move-result-object v19

    #@77b
    move-object/from16 p2, v0

    #@77d
    move-object/from16 v0, v19

    #@77f
    check-cast v0, Lax/xc/c3;

    #@781
    move-object/from16 v29, v3

    #@783
    new-instance v3, Lax/bd/b;

    #@785
    move-object/from16 v30, v4

    #@787
    iget-object v4, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@789
    .line 247
    invoke-direct {v3, v1, v4, v6, v0}, Lax/bd/b;-><init>(Lax/bd/e;Ljava/lang/String;ILax/xc/c3;)V

    #@78c
    iget-object v4, v1, Lax/bd/e;->p0:Ljava/lang/Long;

    #@78e
    move-object/from16 v19, v0

    #@790
    iget-object v0, v1, Lax/bd/e;->q0:Ljava/lang/Long;

    #@792
    move-object/from16 v23, v0

    #@794
    .line 248
    invoke-virtual/range {v19 .. v19}, Lax/xc/c3;->r()I

    #@797
    move-result v0

    #@798
    move-object/from16 v21, v3

    #@79a
    .line 249
    iget-object v3, v1, Lax/bd/e;->o0:Lax/a0/a;

    #@79c
    invoke-virtual {v3, v5}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@79f
    move-result-object v3

    #@7a0
    check-cast v3, Lax/bd/p9;

    #@7a2
    if-nez v3, :cond_36

    #@7a4
    const/16 v28, 0x0

    #@7a6
    :goto_41
    move-object/from16 v22, v4

    #@7a8
    move-wide/from16 v25, v13

    #@7aa
    goto :goto_42

    #@7ab
    .line 250
    :cond_36
    iget-object v3, v3, Lax/bd/p9;->d:Ljava/util/BitSet;

    #@7ad
    .line 251
    invoke-virtual {v3, v0}, Ljava/util/BitSet;->get(I)Z

    #@7b0
    move-result v0

    #@7b1
    move/from16 v28, v0

    #@7b3
    goto :goto_41

    #@7b4
    .line 252
    :goto_42
    invoke-virtual/range {v21 .. v28}, Lax/bd/b;->g(Ljava/lang/Long;Ljava/lang/Long;Lax/xc/k5;JLax/bd/d0;Z)Z

    #@7b7
    move-result v19

    #@7b8
    move-object/from16 v0, v21

    #@7ba
    if-eqz v19, :cond_37

    #@7bc
    .line 253
    invoke-virtual {v1, v5}, Lax/bd/e;->n(Ljava/lang/Integer;)Lax/bd/p9;

    #@7bf
    move-result-object v3

    #@7c0
    .line 254
    invoke-virtual {v3, v0}, Lax/bd/p9;->a(Lax/bd/c;)V

    #@7c3
    move-object/from16 v0, p2

    #@7c5
    move-wide/from16 v13, v25

    #@7c7
    move-object/from16 v3, v29

    #@7c9
    move-object/from16 v4, v30

    #@7cb
    goto :goto_40

    #@7cc
    :cond_37
    iget-object v0, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@7ce
    .line 255
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    #@7d1
    goto :goto_43

    #@7d2
    :cond_38
    move-object/from16 p2, v0

    #@7d4
    move-object/from16 v29, v3

    #@7d6
    move-object/from16 v30, v4

    #@7d8
    move-wide/from16 v25, v13

    #@7da
    :goto_43
    if-nez v19, :cond_39

    #@7dc
    iget-object v0, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@7de
    .line 256
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    #@7e1
    :cond_39
    move-object/from16 v0, p2

    #@7e3
    move-wide/from16 v13, v25

    #@7e5
    move-object/from16 v3, v29

    #@7e7
    move-object/from16 v4, v30

    #@7e9
    goto/16 :goto_3f

    #@7eb
    :cond_3a
    move-object/from16 v14, v16

    #@7ed
    move-object/from16 v3, v17

    #@7ef
    move-object/from16 v5, v18

    #@7f1
    goto/16 :goto_32

    #@7f3
    :cond_3b
    :goto_44
    if-nez p6, :cond_51

    #@7f5
    .line 257
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    #@7f8
    move-result v0

    #@7f9
    if-eqz v0, :cond_3c

    #@7fb
    goto/16 :goto_5d

    #@7fd
    .line 258
    :cond_3c
    new-instance v3, Lax/a0/a;

    #@7ff
    .line 259
    invoke-direct {v3}, Lax/a0/a;-><init>()V

    #@802
    .line 260
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@805
    move-result-object v4

    #@806
    :goto_45
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    #@809
    move-result v0

    #@80a
    if-eqz v0, :cond_4e

    #@80c
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@80f
    move-result-object v0

    #@810
    move-object v5, v0

    #@811
    check-cast v5, Lax/xc/i6;

    #@813
    .line 261
    invoke-virtual {v5}, Lax/xc/i6;->s()Ljava/lang/String;

    #@816
    move-result-object v6

    #@817
    .line 262
    invoke-virtual {v3, v6}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@81a
    move-result-object v0

    #@81b
    check-cast v0, Ljava/util/Map;

    #@81d
    if-nez v0, :cond_42

    #@81f
    .line 263
    invoke-virtual/range {v20 .. v20}, Lax/bd/b9;->g0()Lax/bd/v;

    #@822
    move-result-object v0

    #@823
    iget-object v7, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@825
    check-cast v7, Lax/bd/d3;

    #@827
    iget-object v12, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@829
    .line 264
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    #@82c
    .line 265
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    #@82f
    .line 266
    invoke-static {v12}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@832
    .line 267
    invoke-static {v6}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@835
    new-instance v13, Lax/a0/a;

    #@837
    .line 268
    invoke-direct {v13}, Lax/a0/a;-><init>()V

    #@83a
    .line 269
    invoke-virtual {v0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@83d
    move-result-object v21

    #@83e
    :try_start_20
    const-string v22, "property_filters"

    #@840
    filled-new-array {v15, v11}, [Ljava/lang/String;

    #@843
    move-result-object v23

    #@844
    const-string v24, "app_id=? AND property_name=?"

    #@846
    filled-new-array {v12, v6}, [Ljava/lang/String;

    #@849
    move-result-object v25

    #@84a
    const/16 v27, 0x0

    #@84c
    const/16 v28, 0x0

    #@84e
    const/16 v26, 0x0

    #@850
    .line 270
    invoke-virtual/range {v21 .. v28}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    #@853
    move-result-object v14
    :try_end_20
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_20 .. :try_end_20} :catch_1b
    .catchall {:try_start_20 .. :try_end_20} :catchall_c

    #@854
    .line 271
    :try_start_21
    invoke-interface {v14}, Landroid/database/Cursor;->moveToFirst()Z

    #@857
    move-result v0
    :try_end_21
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_21 .. :try_end_21} :catch_1a
    .catchall {:try_start_21 .. :try_end_21} :catchall_b

    #@858
    if-eqz v0, :cond_3f

    #@85a
    move-object/from16 p2, v4

    #@85c
    :goto_46
    const/4 v4, 0x1

    #@85d
    .line 272
    :try_start_22
    invoke-interface {v14, v4}, Landroid/database/Cursor;->getBlob(I)[B

    #@860
    move-result-object v0
    :try_end_22
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_22 .. :try_end_22} :catch_17
    .catchall {:try_start_22 .. :try_end_22} :catchall_b

    #@861
    .line 273
    :try_start_23
    invoke-static {}, Lax/xc/j3;->y()Lax/xc/i3;

    #@864
    move-result-object v4

    #@865
    invoke-static {v4, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    #@868
    move-result-object v0

    #@869
    check-cast v0, Lax/xc/i3;

    #@86b
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    #@86e
    move-result-object v0

    #@86f
    check-cast v0, Lax/xc/j3;
    :try_end_23
    .catch Ljava/io/IOException; {:try_start_23 .. :try_end_23} :catch_18
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_23 .. :try_end_23} :catch_17
    .catchall {:try_start_23 .. :try_end_23} :catchall_b

    #@871
    const/4 v4, 0x0

    #@872
    .line 274
    :try_start_24
    invoke-interface {v14, v4}, Landroid/database/Cursor;->getInt(I)I

    #@875
    move-result v16

    #@876
    .line 275
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@879
    move-result-object v4

    #@87a
    invoke-virtual {v13, v4}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@87d
    move-result-object v16

    #@87e
    check-cast v16, Ljava/util/List;
    :try_end_24
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_24 .. :try_end_24} :catch_17
    .catchall {:try_start_24 .. :try_end_24} :catchall_b

    #@880
    if-nez v16, :cond_3d

    #@882
    move-object/from16 p3, v7

    #@884
    :try_start_25
    new-instance v7, Ljava/util/ArrayList;

    #@886
    .line 276
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    #@889
    .line 277
    invoke-virtual {v13, v4, v7}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@88c
    goto :goto_48

    #@88d
    :catchall_b
    move-exception v0

    #@88e
    goto :goto_4b

    #@88f
    :catch_16
    move-exception v0

    #@890
    :goto_47
    move-object/from16 v17, v11

    #@892
    goto :goto_4c

    #@893
    :cond_3d
    move-object/from16 p3, v7

    #@895
    move-object/from16 v7, v16

    #@897
    .line 278
    :goto_48
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    #@89a
    move-object/from16 v17, v11

    #@89c
    goto :goto_4a

    #@89d
    :catch_17
    move-exception v0

    #@89e
    :goto_49
    move-object/from16 p3, v7

    #@8a0
    goto :goto_47

    #@8a1
    :catch_18
    move-exception v0

    #@8a2
    move-object/from16 p3, v7

    #@8a4
    .line 279
    invoke-virtual/range {p3 .. p3}, Lax/bd/d3;->b()Lax/bd/w1;

    #@8a7
    move-result-object v4

    #@8a8
    .line 280
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    #@8aa
    .line 281
    const-string v7, "Failed to merge filter"
    :try_end_25
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_25 .. :try_end_25} :catch_16
    .catchall {:try_start_25 .. :try_end_25} :catchall_b

    #@8ac
    move-object/from16 v17, v11

    #@8ae
    :try_start_26
    invoke-static {v12}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@8b1
    move-result-object v11

    #@8b2
    invoke-virtual {v4, v7, v11, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@8b5
    .line 282
    :goto_4a
    invoke-interface {v14}, Landroid/database/Cursor;->moveToNext()Z

    #@8b8
    move-result v0
    :try_end_26
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_26 .. :try_end_26} :catch_19
    .catchall {:try_start_26 .. :try_end_26} :catchall_b

    #@8b9
    if-nez v0, :cond_3e

    #@8bb
    .line 283
    invoke-interface {v14}, Landroid/database/Cursor;->close()V

    #@8be
    move-object v0, v13

    #@8bf
    goto :goto_50

    #@8c0
    :cond_3e
    move-object/from16 v7, p3

    #@8c2
    move-object/from16 v11, v17

    #@8c4
    goto :goto_46

    #@8c5
    :catch_19
    move-exception v0

    #@8c6
    goto :goto_4c

    #@8c7
    :cond_3f
    move-object/from16 p2, v4

    #@8c9
    move-object/from16 p3, v7

    #@8cb
    move-object/from16 v17, v11

    #@8cd
    .line 284
    :try_start_27
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_27
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_27 .. :try_end_27} :catch_19
    .catchall {:try_start_27 .. :try_end_27} :catchall_b

    #@8cf
    .line 285
    invoke-interface {v14}, Landroid/database/Cursor;->close()V

    #@8d2
    goto :goto_50

    #@8d3
    :goto_4b
    move-object v7, v14

    #@8d4
    goto :goto_51

    #@8d5
    :catch_1a
    move-exception v0

    #@8d6
    move-object/from16 p2, v4

    #@8d8
    goto :goto_49

    #@8d9
    :goto_4c
    move-object v7, v14

    #@8da
    goto :goto_4f

    #@8db
    :catchall_c
    move-exception v0

    #@8dc
    goto :goto_4d

    #@8dd
    :catch_1b
    move-exception v0

    #@8de
    move-object/from16 p2, v4

    #@8e0
    move-object/from16 p3, v7

    #@8e2
    move-object/from16 v17, v11

    #@8e4
    goto :goto_4e

    #@8e5
    :goto_4d
    const/4 v7, 0x0

    #@8e6
    goto :goto_51

    #@8e7
    :goto_4e
    const/4 v7, 0x0

    #@8e8
    .line 286
    :goto_4f
    :try_start_28
    invoke-virtual/range {p3 .. p3}, Lax/bd/d3;->b()Lax/bd/w1;

    #@8eb
    move-result-object v4

    #@8ec
    .line 287
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    #@8ee
    .line 288
    invoke-static {v12}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@8f1
    move-result-object v11

    #@8f2
    .line 289
    invoke-virtual {v4, v10, v11, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@8f5
    .line 290
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_d

    #@8f7
    if-eqz v7, :cond_40

    #@8f9
    .line 291
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@8fc
    .line 292
    :cond_40
    :goto_50
    invoke-virtual {v3, v6, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@8ff
    goto :goto_52

    #@900
    :catchall_d
    move-exception v0

    #@901
    :goto_51
    if-eqz v7, :cond_41

    #@903
    .line 293
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@906
    .line 294
    :cond_41
    throw v0

    #@907
    :cond_42
    move-object/from16 p2, v4

    #@909
    move-object/from16 v17, v11

    #@90b
    .line 295
    :goto_52
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    #@90e
    move-result-object v4

    #@90f
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    #@912
    move-result-object v4

    #@913
    :goto_53
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    #@916
    move-result v6

    #@917
    if-eqz v6, :cond_43

    #@919
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@91c
    move-result-object v6

    #@91d
    check-cast v6, Ljava/lang/Integer;

    #@91f
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    #@922
    move-result v7

    #@923
    iget-object v11, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@925
    .line 296
    invoke-virtual {v11, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    #@928
    move-result v11

    #@929
    if-eqz v11, :cond_44

    #@92b
    .line 297
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@92e
    move-result-object v0

    #@92f
    .line 298
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    #@931
    .line 299
    invoke-virtual {v0, v6, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@934
    :cond_43
    move-object/from16 v4, p2

    #@936
    move-object/from16 v11, v17

    #@938
    goto/16 :goto_45

    #@93a
    .line 300
    :cond_44
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@93d
    move-result-object v11

    #@93e
    check-cast v11, Ljava/util/List;

    #@940
    .line 301
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@943
    move-result-object v11

    #@944
    const/4 v12, 0x1

    #@945
    :goto_54
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    #@948
    move-result v13

    #@949
    if-eqz v13, :cond_4c

    #@94b
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@94e
    move-result-object v12

    #@94f
    check-cast v12, Lax/xc/j3;

    #@951
    .line 302
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@954
    move-result-object v13

    #@955
    .line 303
    invoke-virtual {v13}, Lax/bd/w1;->o()Ljava/lang/String;

    #@958
    move-result-object v13

    #@959
    const/4 v14, 0x2

    #@95a
    invoke-static {v13, v14}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    #@95d
    move-result v13

    #@95e
    if-eqz v13, :cond_46

    #@960
    .line 304
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@963
    move-result-object v13

    #@964
    .line 305
    iget-object v13, v13, Lax/bd/w1;->w0:Lax/bd/u1;

    #@966
    .line 306
    invoke-virtual {v12}, Lax/xc/j3;->q()Z

    #@969
    move-result v14

    #@96a
    if-eqz v14, :cond_45

    #@96c
    invoke-virtual {v12}, Lax/xc/j3;->r()I

    #@96f
    move-result v14

    #@970
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@973
    move-result-object v14

    #@974
    :goto_55
    move-object/from16 p3, v0

    #@976
    goto :goto_56

    #@977
    :cond_45
    const/4 v14, 0x0

    #@978
    goto :goto_55

    #@979
    .line 307
    :goto_56
    iget-object v0, v9, Lax/bd/d3;->s0:Lax/bd/p1;

    #@97b
    move-object/from16 v16, v2

    #@97d
    .line 308
    invoke-virtual {v12}, Lax/xc/j3;->s()Ljava/lang/String;

    #@980
    move-result-object v2

    #@981
    invoke-virtual {v0, v2}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    #@984
    move-result-object v0

    #@985
    const-string v2, "Evaluating filter. audience, filter, property"

    #@987
    .line 309
    invoke-virtual {v13, v2, v6, v14, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    #@98a
    .line 310
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@98d
    move-result-object v0

    #@98e
    .line 311
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    #@990
    .line 312
    invoke-virtual/range {v20 .. v20}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@993
    move-result-object v2

    #@994
    .line 313
    invoke-virtual {v2, v12}, Lax/bd/e9;->H(Lax/xc/j3;)Ljava/lang/String;

    #@997
    move-result-object v2

    #@998
    const-string v13, "Filter definition"

    #@99a
    invoke-virtual {v0, v2, v13}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@99d
    goto :goto_57

    #@99e
    :cond_46
    move-object/from16 p3, v0

    #@9a0
    move-object/from16 v16, v2

    #@9a2
    .line 314
    :goto_57
    invoke-virtual {v12}, Lax/xc/j3;->q()Z

    #@9a5
    move-result v0

    #@9a6
    if-eqz v0, :cond_4a

    #@9a8
    invoke-virtual {v12}, Lax/xc/j3;->r()I

    #@9ab
    move-result v0

    #@9ac
    const/16 v2, 0x100

    #@9ae
    if-le v0, v2, :cond_47

    #@9b0
    goto :goto_59

    #@9b1
    .line 315
    :cond_47
    new-instance v0, Lax/bd/d;

    #@9b3
    iget-object v2, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@9b5
    .line 316
    invoke-direct {v0, v1, v2, v7, v12}, Lax/bd/d;-><init>(Lax/bd/e;Ljava/lang/String;ILax/xc/j3;)V

    #@9b8
    iget-object v2, v1, Lax/bd/e;->p0:Ljava/lang/Long;

    #@9ba
    iget-object v13, v1, Lax/bd/e;->q0:Ljava/lang/Long;

    #@9bc
    .line 317
    invoke-virtual {v12}, Lax/xc/j3;->r()I

    #@9bf
    move-result v12

    #@9c0
    .line 318
    iget-object v14, v1, Lax/bd/e;->o0:Lax/a0/a;

    #@9c2
    invoke-virtual {v14, v6}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@9c5
    move-result-object v14

    #@9c6
    check-cast v14, Lax/bd/p9;

    #@9c8
    if-nez v14, :cond_48

    #@9ca
    const/4 v12, 0x0

    #@9cb
    goto :goto_58

    #@9cc
    .line 319
    :cond_48
    iget-object v14, v14, Lax/bd/p9;->d:Ljava/util/BitSet;

    #@9ce
    .line 320
    invoke-virtual {v14, v12}, Ljava/util/BitSet;->get(I)Z

    #@9d1
    move-result v12

    #@9d2
    .line 321
    :goto_58
    invoke-virtual {v0, v2, v13, v5, v12}, Lax/bd/d;->g(Ljava/lang/Long;Ljava/lang/Long;Lax/xc/i6;Z)Z

    #@9d5
    move-result v12

    #@9d6
    if-eqz v12, :cond_49

    #@9d8
    .line 322
    invoke-virtual {v1, v6}, Lax/bd/e;->n(Ljava/lang/Integer;)Lax/bd/p9;

    #@9db
    move-result-object v2

    #@9dc
    .line 323
    invoke-virtual {v2, v0}, Lax/bd/p9;->a(Lax/bd/c;)V

    #@9df
    move-object/from16 v0, p3

    #@9e1
    move-object/from16 v2, v16

    #@9e3
    goto/16 :goto_54

    #@9e5
    :cond_49
    iget-object v0, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@9e7
    .line 324
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    #@9ea
    goto :goto_5b

    #@9eb
    .line 325
    :cond_4a
    :goto_59
    invoke-virtual {v9}, Lax/bd/d3;->b()Lax/bd/w1;

    #@9ee
    move-result-object v0

    #@9ef
    .line 326
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    #@9f1
    .line 327
    iget-object v2, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@9f3
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@9f6
    move-result-object v2

    #@9f7
    .line 328
    invoke-virtual {v12}, Lax/xc/j3;->q()Z

    #@9fa
    move-result v7

    #@9fb
    if-eqz v7, :cond_4b

    #@9fd
    invoke-virtual {v12}, Lax/xc/j3;->r()I

    #@a00
    move-result v7

    #@a01
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@a04
    move-result-object v7

    #@a05
    goto :goto_5a

    #@a06
    :cond_4b
    const/4 v7, 0x0

    #@a07
    :goto_5a
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    #@a0a
    move-result-object v7

    #@a0b
    const-string v11, "Invalid property filter ID. appId, id"

    #@a0d
    .line 329
    invoke-virtual {v0, v11, v2, v7}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@a10
    goto :goto_5c

    #@a11
    :cond_4c
    move-object/from16 p3, v0

    #@a13
    move-object/from16 v16, v2

    #@a15
    :goto_5b
    if-nez v12, :cond_4d

    #@a17
    :goto_5c
    iget-object v0, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@a19
    .line 330
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    #@a1c
    :cond_4d
    move-object/from16 v0, p3

    #@a1e
    move-object/from16 v2, v16

    #@a20
    goto/16 :goto_53

    #@a22
    .line 331
    :cond_4e
    :goto_5d
    new-instance v2, Ljava/util/ArrayList;

    #@a24
    .line 332
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    #@a27
    iget-object v0, v1, Lax/bd/e;->o0:Lax/a0/a;

    #@a29
    .line 333
    invoke-virtual {v0}, Lax/a0/a;->keySet()Ljava/util/Set;

    #@a2c
    move-result-object v0

    #@a2d
    iget-object v3, v1, Lax/bd/e;->n0:Ljava/util/HashSet;

    #@a2f
    .line 334
    check-cast v0, Lax/a0/a$c;

    #@a31
    invoke-virtual {v0, v3}, Lax/a0/a$c;->removeAll(Ljava/util/Collection;)Z

    #@a34
    .line 335
    invoke-virtual {v0}, Lax/a0/a$c;->iterator()Ljava/util/Iterator;

    #@a37
    move-result-object v3

    #@a38
    :cond_4f
    :goto_5e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    #@a3b
    move-result v0

    #@a3c
    if-eqz v0, :cond_50

    #@a3e
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@a41
    move-result-object v0

    #@a42
    check-cast v0, Ljava/lang/Integer;

    #@a44
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    #@a47
    move-result v4

    #@a48
    iget-object v5, v1, Lax/bd/e;->o0:Lax/a0/a;

    #@a4a
    .line 336
    invoke-virtual {v5, v0}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@a4d
    move-result-object v5

    #@a4e
    check-cast v5, Lax/bd/p9;

    #@a50
    .line 337
    invoke-static {v5}, Lax/ic/k;->g(Ljava/lang/Object;)V

    #@a53
    .line 338
    invoke-virtual {v5, v4}, Lax/bd/p9;->b(I)Lax/xc/a5;

    #@a56
    move-result-object v4

    #@a57
    .line 339
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@a5a
    .line 340
    invoke-virtual/range {v20 .. v20}, Lax/bd/b9;->g0()Lax/bd/v;

    #@a5d
    move-result-object v5

    #@a5e
    iget-object v6, v5, Lax/bd/f4;->q:Ljava/lang/Object;

    #@a60
    check-cast v6, Lax/bd/d3;

    #@a62
    iget-object v7, v1, Lax/bd/e;->Z:Ljava/lang/String;

    #@a64
    .line 341
    invoke-virtual {v4}, Lax/xc/a5;->s()Lax/xc/z5;

    #@a67
    move-result-object v4

    #@a68
    .line 342
    invoke-virtual {v5}, Lax/bd/n8;->j()V

    #@a6b
    .line 343
    invoke-virtual {v5}, Lax/bd/f4;->i()V

    #@a6e
    .line 344
    invoke-static {v7}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@a71
    .line 345
    invoke-static {v4}, Lax/ic/k;->g(Ljava/lang/Object;)V

    #@a74
    .line 346
    invoke-virtual {v4}, Lax/xc/x7;->e()[B

    #@a77
    move-result-object v4

    #@a78
    new-instance v9, Landroid/content/ContentValues;

    #@a7a
    .line 347
    invoke-direct {v9}, Landroid/content/ContentValues;-><init>()V

    #@a7d
    const-string v10, "app_id"

    #@a7f
    .line 348
    invoke-virtual {v9, v10, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    #@a82
    .line 349
    invoke-virtual {v9, v15, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    #@a85
    .line 350
    invoke-virtual {v9, v8, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    #@a88
    .line 351
    :try_start_29
    invoke-virtual {v5}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    #@a8b
    move-result-object v0

    #@a8c
    const-string v4, "audience_filter_values"
    :try_end_29
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_29 .. :try_end_29} :catch_1d

    #@a8e
    const/4 v5, 0x5

    #@a8f
    const/4 v10, 0x0

    #@a90
    .line 352
    :try_start_2a
    invoke-virtual {v0, v4, v10, v9, v5}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    #@a93
    move-result-wide v4

    #@a94
    const-wide/16 v11, -0x1

    #@a96
    cmp-long v0, v4, v11

    #@a98
    if-nez v0, :cond_4f

    #@a9a
    .line 353
    invoke-virtual {v6}, Lax/bd/d3;->b()Lax/bd/w1;

    #@a9d
    move-result-object v0

    #@a9e
    .line 354
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    #@aa0
    .line 355
    const-string v4, "Failed to insert filter results (got -1). appId"

    #@aa2
    invoke-static {v7}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@aa5
    move-result-object v5

    #@aa6
    .line 356
    invoke-virtual {v0, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2a .. :try_end_2a} :catch_1c

    #@aa9
    goto :goto_5e

    #@aaa
    :catch_1c
    move-exception v0

    #@aab
    goto :goto_5f

    #@aac
    :catch_1d
    move-exception v0

    #@aad
    const/4 v10, 0x0

    #@aae
    .line 357
    :goto_5f
    invoke-virtual {v6}, Lax/bd/d3;->b()Lax/bd/w1;

    #@ab1
    move-result-object v4

    #@ab2
    .line 358
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    #@ab4
    .line 359
    invoke-static {v7}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@ab7
    move-result-object v5

    #@ab8
    const-string v6, "Error storing filter results. appId"

    #@aba
    .line 360
    invoke-virtual {v4, v6, v5, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@abd
    goto/16 :goto_5e

    #@abf
    :cond_50
    return-object v2

    #@ac0
    .line 361
    :cond_51
    new-instance v0, Ljava/util/ArrayList;

    #@ac2
    .line 362
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    #@ac5
    return-object v0

    #@ac6
    :goto_60
    if-eqz v7, :cond_52

    #@ac8
    .line 363
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    #@acb
    .line 364
    :cond_52
    throw v0
.end method

.method public final n(Ljava/lang/Integer;)Lax/bd/p9;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e;->o0:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/a0/s;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/bd/e;->o0:Lax/a0/a;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, p1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object p1

    #@e
    .line 15
    check-cast p1, Lax/bd/p9;

    .line 16
    #@10
    .line 17
    return-object p1

    #@11
    .line 18
    :cond_0
    new-instance v0, Lax/bd/p9;

    .line 19
    #@13
    .line 20
    iget-object v1, p0, Lax/bd/e;->Z:Ljava/lang/String;

    .line 21
    #@15
    .line 22
    invoke-direct {v0, p0, v1}, Lax/bd/p9;-><init>(Lax/bd/e;Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object v1, p0, Lax/bd/e;->o0:Lax/a0/a;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v1, p1, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    return-object v0
.end method
