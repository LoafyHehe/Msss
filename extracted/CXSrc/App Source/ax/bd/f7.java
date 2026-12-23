# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/bd/f7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p2, p0, Lax/bd/f7;->q:B

    #@2
    iput-object p1, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public a()Lax/lp/g;
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/e5/h;

    .line 4
    #@4
    .line 5
    new-instance v1, Lax/lp/g;

    .line 6
    #@6
    .line 7
    invoke-direct {v1}, Lax/lp/g;-><init>()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/e5/h;->a:Landroidx/work/impl/WorkDatabase_Impl;

    .line 11
    #@b
    .line 12
    new-instance v2, Lax/i5/a;

    .line 13
    #@d
    .line 14
    const-string v3, "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"

    .line 15
    #@f
    .line 16
    invoke-direct {v2, v3}, Lax/i5/a;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {v0, v2}, Lax/e5/i;->k(Lax/i5/e;)Landroid/database/Cursor;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    :goto_0
    :try_start_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v2

    #@1a
    .line 27
    if-eqz v2, :cond_0

    .line 28
    #@1c
    .line 29
    const/4 v2, 0x0

    #@1d
    .line 30
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v2

    #@21
    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v2

    #@25
    .line 38
    invoke-virtual {v1, v2}, Lax/lp/g;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :catchall_0
    move-exception v1

    #@2a
    .line 43
    goto :goto_1

    #@2b
    .line 44
    :cond_0
    sget-object v2, Lax/jp/m;->a:Lax/jp/m;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    #@2d
    .line 46
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 47
    .line 48
    #@30
    .line 49
    invoke-static {v1}, Lax/dq/i;->a(Lax/lp/g;)Lax/lp/g;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v0

    #@34
    .line 53
    iget-object v1, v0, Lax/lp/g;->q:Lax/lp/c;

    .line 54
    #@36
    .line 55
    invoke-virtual {v1}, Lax/lp/c;->isEmpty()Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v1

    #@3a
    .line 59
    if-nez v1, :cond_3

    .line 60
    #@3c
    .line 61
    iget-object v1, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    check-cast v1, Lax/e5/h;

    .line 64
    #@40
    .line 65
    iget-object v1, v1, Lax/e5/h;->g:Lax/i5/f;

    .line 66
    #@42
    .line 67
    const/4 v2, 0x0

    #@43
    .line 68
    const-string v3, "Required value was null."

    .line 69
    #@45
    .line 70
    if-eqz v1, :cond_2

    .line 71
    #@47
    .line 72
    iget-object v1, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 73
    #@49
    .line 74
    check-cast v1, Lax/e5/h;

    .line 75
    #@4b
    .line 76
    iget-object v1, v1, Lax/e5/h;->g:Lax/i5/f;

    .line 77
    #@4d
    .line 78
    if-eqz v1, :cond_1

    .line 79
    #@4f
    .line 80
    invoke-interface {v1}, Lax/i5/f;->z()I

    .line 81
    .line 82
    #@52
    .line 83
    return-object v0

    #@53
    .line 84
    :cond_1
    invoke-static {v3}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 85
    .line 86
    #@56
    .line 87
    return-object v2

    #@57
    .line 88
    :cond_2
    invoke-static {v3}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    return-object v2

    #@5b
    .line 92
    :cond_3
    return-object v0

    #@5c
    .line 93
    :goto_1
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@5d
    .line 94
    :catchall_1
    move-exception v2

    #@5e
    .line 95
    invoke-static {v0, v1}, Lax/a0/c;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    #@61
    .line 98
    throw v2
.end method

.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/f7;->q:B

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
    iget-object v0, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v0, Lax/e5/h;

    .line 10
    #@a
    .line 11
    iget-object v0, v0, Lax/e5/h;->a:Landroidx/work/impl/WorkDatabase_Impl;

    .line 12
    #@c
    .line 13
    iget-object v0, v0, Lax/e5/i;->h:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    #@15
    .line 22
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 23
    .line 24
    #@18
    .line 25
    :try_start_0
    iget-object v2, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    check-cast v2, Lax/e5/h;

    .line 28
    #@1c
    .line 29
    invoke-virtual {v2}, Lax/e5/h;->a()Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v2
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@20
    .line 33
    if-nez v2, :cond_0

    .line 34
    #@22
    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 36
    .line 37
    #@25
    .line 38
    goto/16 :goto_5

    .line 39
    #@27
    .line 40
    :cond_0
    :try_start_1
    iget-object v2, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 41
    #@29
    .line 42
    check-cast v2, Lax/e5/h;

    .line 43
    #@2b
    .line 44
    iget-object v2, v2, Lax/e5/h;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 45
    #@2d
    .line 46
    const/4 v3, 0x1

    #@2e
    .line 47
    const/4 v4, 0x0

    #@2f
    .line 48
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v2

    #@33
    .line 52
    if-nez v2, :cond_1

    .line 53
    #@35
    .line 54
    goto :goto_0

    #@36
    .line 55
    :cond_1
    iget-object v2, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 56
    #@38
    .line 57
    check-cast v2, Lax/e5/h;

    .line 58
    #@3a
    .line 59
    iget-object v2, v2, Lax/e5/h;->a:Landroidx/work/impl/WorkDatabase_Impl;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v2}, Lax/e5/i;->g()Lax/i5/c;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v2

    #@40
    .line 65
    invoke-interface {v2}, Lax/i5/c;->S()Lax/i5/b;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v2

    #@44
    .line 69
    invoke-interface {v2}, Lax/i5/b;->s0()Z

    .line 70
    .line 71
    #@47
    .line 72
    move-result v2

    #@48
    .line 73
    if-eqz v2, :cond_2

    .line 74
    #@4a
    .line 75
    goto :goto_0

    #@4b
    .line 76
    :cond_2
    iget-object v2, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 77
    #@4d
    .line 78
    check-cast v2, Lax/e5/h;

    .line 79
    #@4f
    .line 80
    iget-object v2, v2, Lax/e5/h;->a:Landroidx/work/impl/WorkDatabase_Impl;

    .line 81
    #@51
    .line 82
    invoke-virtual {v2}, Lax/e5/i;->g()Lax/i5/c;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v2

    #@55
    .line 86
    invoke-interface {v2}, Lax/i5/c;->S()Lax/i5/b;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v2

    #@59
    .line 90
    invoke-interface {v2}, Lax/i5/b;->N()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    #@5c
    .line 93
    :try_start_2
    invoke-virtual {p0}, Lax/bd/f7;->a()Lax/lp/g;

    .line 94
    .line 95
    #@5f
    .line 96
    move-result-object v3

    #@60
    .line 97
    invoke-interface {v2}, Lax/i5/b;->M()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 98
    .line 99
    #@63
    .line 100
    :try_start_3
    invoke-interface {v2}, Lax/i5/b;->Y()V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    .line 102
    #@66
    .line 103
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 104
    .line 105
    #@69
    .line 106
    goto :goto_4

    #@6a
    .line 107
    :catchall_0
    move-exception v1

    #@6b
    .line 108
    goto :goto_6

    #@6c
    .line 109
    :catch_0
    move-exception v2

    #@6d
    .line 110
    goto :goto_2

    #@6e
    .line 111
    :catch_1
    move-exception v2

    #@6f
    .line 112
    goto :goto_3

    #@70
    .line 113
    :catchall_1
    move-exception v3

    #@71
    .line 114
    :try_start_4
    invoke-interface {v2}, Lax/i5/b;->Y()V

    .line 115
    .line 116
    #@74
    .line 117
    throw v3
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@75
    .line 118
    :goto_2
    :try_start_5
    const-string v3, "ROOM"

    .line 119
    #@77
    .line 120
    const-string v4, "Cannot run invalidation tracker. Is the db closed?"

    .line 121
    #@79
    .line 122
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 123
    .line 124
    #@7c
    .line 125
    sget-object v3, Lax/kp/t;->q:Lax/kp/t;

    .line 126
    #@7e
    .line 127
    goto :goto_1

    #@7f
    .line 128
    :goto_3
    const-string v3, "ROOM"

    .line 129
    #@81
    .line 130
    const-string v4, "Cannot run invalidation tracker. Is the db closed?"

    .line 131
    #@83
    .line 132
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 133
    .line 134
    #@86
    .line 135
    sget-object v3, Lax/kp/t;->q:Lax/kp/t;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 136
    #@88
    .line 137
    goto :goto_1

    #@89
    .line 138
    :goto_4
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 139
    .line 140
    #@8c
    .line 141
    move-result v0

    #@8d
    .line 142
    if-nez v0, :cond_4

    .line 143
    #@8f
    .line 144
    iget-object v0, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 145
    #@91
    .line 146
    check-cast v0, Lax/e5/h;

    .line 147
    #@93
    .line 148
    iget-object v2, v0, Lax/e5/h;->i:Lax/w/b;

    .line 149
    #@95
    .line 150
    monitor-enter v2

    #@96
    .line 151
    :try_start_6
    iget-object v0, v0, Lax/e5/h;->i:Lax/w/b;

    .line 152
    #@98
    .line 153
    invoke-virtual {v0}, Lax/w/b;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object v0

    #@9c
    .line 157
    check-cast v0, Lax/w/b$e;

    .line 158
    #@9e
    .line 159
    invoke-virtual {v0}, Lax/w/b$e;->hasNext()Z

    .line 160
    .line 161
    #@a1
    .line 162
    move-result v4

    #@a2
    .line 163
    if-nez v4, :cond_3

    .line 164
    #@a4
    .line 165
    sget-object v0, Lax/jp/m;->a:Lax/jp/m;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 166
    #@a6
    .line 167
    monitor-exit v2

    #@a7
    .line 168
    goto :goto_5

    #@a8
    .line 169
    :cond_3
    :try_start_7
    invoke-virtual {v0}, Lax/w/b$e;->next()Ljava/lang/Object;

    .line 170
    .line 171
    #@ab
    .line 172
    move-result-object v0

    #@ac
    .line 173
    check-cast v0, Ljava/util/Map$Entry;

    .line 174
    #@ae
    .line 175
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object v0

    #@b2
    .line 179
    check-cast v0, Lax/e5/h$d;

    .line 180
    #@b4
    .line 181
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    #@b7
    .line 184
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    #@ba
    .line 187
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    #@bb
    .line 188
    :catchall_2
    move-exception v0

    #@bc
    .line 189
    monitor-exit v2

    #@bd
    .line 190
    throw v0

    #@be
    .line 191
    :cond_4
    :goto_5
    return-void

    #@bf
    .line 192
    :goto_6
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 193
    .line 194
    #@c2
    .line 195
    throw v1

    #@c3
    .line 196
    :pswitch_0
    iget-object v0, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 197
    #@c5
    .line 198
    check-cast v0, Lax/bd/n9;

    .line 199
    #@c7
    .line 200
    iget-object v0, v0, Lax/bd/n9;->a:Lax/bd/d3;

    .line 201
    #@c9
    .line 202
    iget-object v2, v0, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 203
    #@cb
    .line 204
    invoke-static {v2}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 205
    .line 206
    #@ce
    .line 207
    iget-object v0, v0, Lax/bd/d3;->D0:Lax/bd/g6;

    .line 208
    #@d0
    .line 209
    sget-object v2, Lax/bd/a1;->D:Lax/bd/z0;

    .line 210
    #@d2
    .line 211
    invoke-virtual {v2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    #@d5
    .line 214
    move-result-object v1

    #@d6
    .line 215
    check-cast v1, Ljava/lang/Long;

    .line 216
    #@d8
    .line 217
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 218
    .line 219
    #@db
    .line 220
    move-result-wide v1

    #@dc
    .line 221
    invoke-virtual {v0, v1, v2}, Lax/bd/g6;->m(J)V

    .line 222
    .line 223
    #@df
    .line 224
    return-void

    #@e0
    .line 225
    :pswitch_1
    iget-object v0, p0, Lax/bd/f7;->X:Ljava/lang/Object;

    .line 226
    #@e2
    .line 227
    check-cast v0, Lax/bd/j7;

    .line 228
    #@e4
    .line 229
    iget-object v0, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 230
    #@e6
    .line 231
    new-instance v1, Landroid/content/ComponentName;

    .line 232
    #@e8
    .line 233
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 234
    #@ea
    .line 235
    check-cast v2, Lax/bd/d3;

    .line 236
    #@ec
    .line 237
    iget-object v2, v2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 238
    #@ee
    .line 239
    const-string v3, "com.google.android.gms.measurement.AppMeasurementService"

    .line 240
    #@f0
    .line 241
    invoke-direct {v1, v2, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 242
    .line 243
    #@f3
    .line 244
    invoke-virtual {v0, v1}, Lax/bd/k7;->t(Landroid/content/ComponentName;)V

    .line 245
    .line 246
    #@f6
    .line 247
    return-void

    #@f7
    .line 248
    nop

    #@f8
    .line 249
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
