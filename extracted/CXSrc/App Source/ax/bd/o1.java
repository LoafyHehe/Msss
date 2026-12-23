# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 7 methods • 0 annotations • max 21 registers

.class public final Lax/bd/o1;
.super Lax/bd/d1;
.source "SourceFile"


# static fields
.field public static final n0:[Ljava/lang/String;


# instance fields
.field public final Y:Lax/bd/m1;

.field public Z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    #@0
    .line 1
    const-string v0, "app_version_int"

    .line 2
    #@2
    .line 3
    const-string v1, "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"

    .line 4
    #@4
    .line 5
    const-string v2, "app_version"

    .line 6
    #@6
    .line 7
    const-string v3, "ALTER TABLE messages ADD COLUMN app_version TEXT;"

    .line 8
    #@8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    sput-object v0, Lax/bd/o1;->n0:[Ljava/lang/String;

    .line 14
    #@e
    .line 15
    return-void
.end method

.method public constructor <init>(Lax/bd/d3;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/d1;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance p1, Lax/bd/m1;

    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 11
    #@b
    .line 12
    invoke-direct {p1, p0, v0}, Lax/bd/m1;-><init>(Lax/bd/o1;Landroid/content/Context;)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object p1, p0, Lax/bd/o1;->Y:Lax/bd/m1;

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public final l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method

.method public final m()V
    .locals 4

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
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 6
    .line 7
    #@7
    .line 8
    :try_start_0
    invoke-virtual {p0}, Lax/bd/o1;->o()Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    if-eqz v1, :cond_0

    .line 13
    #@d
    .line 14
    const-string v2, "messages"

    .line 15
    #@f
    .line 16
    const/4 v3, 0x0

    #@10
    .line 17
    invoke-virtual {v1, v2, v3, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    if-lez v1, :cond_0

    .line 22
    #@16
    .line 23
    iget-object v2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 24
    #@18
    .line 25
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 29
    #@1d
    .line 30
    const-string v3, "Reset local analytics data. records"

    .line 31
    #@1f
    .line 32
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v1

    #@23
    .line 36
    invoke-virtual {v2, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    #@26
    .line 39
    return-void

    #@27
    .line 40
    :catch_0
    move-exception v1

    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_0
    return-void

    #@2a
    .line 43
    :goto_0
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 44
    #@2c
    .line 45
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 49
    #@31
    .line 50
    const-string v2, "Error resetting local analytics data. error"

    .line 51
    #@33
    .line 52
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    return-void
.end method

.method public final n()Z
    .locals 11

    #@0
    .line 1
    const-string v0, "Error deleting app launch break from local database"

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-boolean v2, p0, Lax/bd/o1;->Z:Z

    .line 11
    #@b
    .line 12
    const/4 v3, 0x0

    #@c
    .line 13
    if-eqz v2, :cond_0

    .line 14
    #@e
    .line 15
    goto/16 :goto_4

    .line 16
    #@10
    .line 17
    :cond_0
    iget-object v2, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 18
    #@12
    .line 19
    const-string v4, "google_app_measurement_local.db"

    .line 20
    #@14
    .line 21
    invoke-virtual {v2, v4}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v2

    #@18
    .line 25
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v2

    #@1c
    .line 29
    if-eqz v2, :cond_6

    .line 30
    #@1e
    .line 31
    const/4 v2, 0x5

    #@1f
    .line 32
    const/4 v4, 0x0

    #@20
    .line 33
    const/4 v5, 0x5

    #@21
    .line 34
    :goto_0
    if-ge v4, v2, :cond_5

    .line 35
    #@23
    .line 36
    const/4 v6, 0x0

    #@24
    .line 37
    const/4 v7, 0x1

    #@25
    .line 38
    :try_start_0
    invoke-virtual {p0}, Lax/bd/o1;->o()Landroid/database/sqlite/SQLiteDatabase;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v6

    #@29
    .line 42
    if-nez v6, :cond_1

    .line 43
    #@2b
    .line 44
    iput-boolean v7, p0, Lax/bd/o1;->Z:Z

    .line 45
    #@2d
    .line 46
    goto :goto_4

    #@2e
    .line 47
    :cond_1
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 48
    .line 49
    #@31
    .line 50
    const-string v8, "messages"

    .line 51
    #@33
    .line 52
    const-string v9, "type == ?"

    .line 53
    #@35
    .line 54
    const/4 v10, 0x3

    #@36
    .line 55
    invoke-static {v10}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v10

    #@3a
    .line 59
    filled-new-array {v10}, [Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v10

    #@3e
    .line 63
    invoke-virtual {v6, v8, v9, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 64
    .line 65
    #@41
    .line 66
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 67
    .line 68
    #@44
    .line 69
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    #@47
    .line 72
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 73
    .line 74
    #@4a
    .line 75
    return v7

    #@4b
    .line 76
    :catchall_0
    move-exception v0

    #@4c
    .line 77
    goto :goto_3

    #@4d
    .line 78
    :catch_0
    move-exception v8

    #@4e
    .line 79
    if-eqz v6, :cond_2

    .line 80
    #@50
    .line 81
    :try_start_1
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 82
    .line 83
    #@53
    .line 84
    move-result v9

    #@54
    .line 85
    if-eqz v9, :cond_2

    .line 86
    #@56
    .line 87
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 88
    .line 89
    #@59
    .line 90
    :cond_2
    iget-object v9, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 91
    #@5b
    .line 92
    invoke-static {v9}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 93
    .line 94
    #@5e
    .line 95
    iget-object v9, v9, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 96
    #@60
    .line 97
    invoke-virtual {v9, v8, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    #@63
    .line 100
    iput-boolean v7, p0, Lax/bd/o1;->Z:Z

    .line 101
    #@65
    .line 102
    if-eqz v6, :cond_3

    .line 103
    #@67
    .line 104
    goto :goto_1

    #@68
    .line 105
    :catch_1
    int-to-long v7, v5

    #@69
    .line 106
    invoke-static {v7, v8}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .line 108
    #@6c
    .line 109
    add-int/lit8 v5, v5, 0x14

    .line 110
    #@6e
    .line 111
    if-eqz v6, :cond_3

    .line 112
    #@70
    .line 113
    :goto_1
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 114
    .line 115
    #@73
    .line 116
    goto :goto_2

    #@74
    .line 117
    :catch_2
    move-exception v8

    #@75
    .line 118
    :try_start_2
    iget-object v9, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 119
    #@77
    .line 120
    invoke-static {v9}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 121
    .line 122
    #@7a
    .line 123
    iget-object v9, v9, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 124
    #@7c
    .line 125
    invoke-virtual {v9, v8, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    #@7f
    .line 128
    iput-boolean v7, p0, Lax/bd/o1;->Z:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 129
    #@81
    .line 130
    if-eqz v6, :cond_3

    .line 131
    #@83
    .line 132
    goto :goto_1

    #@84
    .line 133
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 134
    #@86
    .line 135
    goto :goto_0

    #@87
    .line 136
    :goto_3
    if-eqz v6, :cond_4

    .line 137
    #@89
    .line 138
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 139
    .line 140
    #@8c
    .line 141
    :cond_4
    throw v0

    #@8d
    .line 142
    :cond_5
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 143
    #@8f
    .line 144
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 145
    .line 146
    #@92
    .line 147
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 148
    #@94
    .line 149
    const-string v1, "Error deleting app launch break from local database in reasonable time"

    .line 150
    #@96
    .line 151
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 152
    .line 153
    #@99
    .line 154
    :cond_6
    :goto_4
    return v3
.end method

.method public final o()Landroid/database/sqlite/SQLiteDatabase;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/sqlite/SQLiteException;
        }
    .end annotation

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/o1;->Z:Z

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    return-object v1

    #@6
    .line 7
    :cond_0
    iget-object v0, p0, Lax/bd/o1;->Y:Lax/bd/m1;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Lax/bd/m1;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    if-nez v0, :cond_1

    .line 14
    #@e
    .line 15
    const/4 v0, 0x1

    #@f
    .line 16
    iput-boolean v0, p0, Lax/bd/o1;->Z:Z

    .line 17
    #@11
    .line 18
    return-object v1

    #@12
    .line 19
    :cond_1
    return-object v0
.end method

.method public final p(I[B)Z
    .locals 18

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-boolean v2, v1, Lax/bd/o1;->Z:Z

    .line 11
    #@b
    .line 12
    const/4 v3, 0x0

    #@c
    .line 13
    if-eqz v2, :cond_0

    .line 14
    #@e
    .line 15
    goto :goto_2

    #@f
    .line 16
    :cond_0
    iget-object v2, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 17
    #@11
    .line 18
    iget-object v4, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 19
    #@13
    .line 20
    sget-object v5, Lax/bd/a1;->d1:Lax/bd/z0;

    .line 21
    #@15
    .line 22
    const/4 v6, 0x0

    #@16
    .line 23
    invoke-virtual {v2, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v2

    #@1a
    .line 27
    if-eqz v2, :cond_1

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v2

    #@20
    .line 33
    invoke-virtual {v2, v6}, Lax/bd/l1;->m(Ljava/lang/String;)Lax/bd/l9;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v2

    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :cond_1
    move-object v2, v6

    #@26
    .line 39
    :goto_0
    new-instance v7, Landroid/content/ContentValues;

    .line 40
    #@28
    .line 41
    invoke-direct {v7}, Landroid/content/ContentValues;-><init>()V

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v8

    #@2f
    .line 48
    const-string v9, "type"

    .line 49
    #@31
    .line 50
    invoke-virtual {v7, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 51
    .line 52
    #@34
    .line 53
    const-string v8, "entry"

    .line 54
    #@36
    .line 55
    move-object/from16 v9, p2

    .line 56
    #@38
    .line 57
    invoke-virtual {v7, v8, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 58
    .line 59
    #@3b
    .line 60
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v0, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result v0

    #@41
    .line 66
    if-eqz v0, :cond_2

    .line 67
    #@43
    .line 68
    if-eqz v2, :cond_2

    .line 69
    #@45
    .line 70
    const-string v0, "app_version"

    .line 71
    #@47
    .line 72
    iget-object v5, v2, Lax/bd/l9;->Y:Ljava/lang/String;

    .line 73
    #@49
    .line 74
    invoke-virtual {v7, v0, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-wide v8, v2, Lax/bd/l9;->s0:J

    .line 78
    #@4e
    .line 79
    const-string v0, "app_version_int"

    .line 80
    #@50
    .line 81
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v2

    #@54
    .line 85
    invoke-virtual {v7, v0, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 86
    .line 87
    #@57
    .line 88
    :cond_2
    const/4 v2, 0x5

    #@58
    .line 89
    const/4 v5, 0x0

    #@59
    .line 90
    const/4 v8, 0x5

    #@5a
    .line 91
    :goto_1
    if-ge v5, v2, :cond_e

    .line 92
    #@5c
    .line 93
    const/4 v9, 0x1

    #@5d
    .line 94
    :try_start_0
    invoke-virtual {v1}, Lax/bd/o1;->o()Landroid/database/sqlite/SQLiteDatabase;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v10
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_0 .. :try_end_0} :catch_d
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_0 .. :try_end_0} :catch_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_a
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@61
    .line 98
    if-nez v10, :cond_3

    .line 99
    #@63
    .line 100
    :try_start_1
    iput-boolean v9, v1, Lax/bd/o1;->Z:Z

    .line 101
    #@65
    .line 102
    :goto_2
    return v3

    #@66
    .line 103
    :catchall_0
    move-exception v0

    #@67
    .line 104
    goto/16 :goto_e

    .line 105
    #@69
    .line 106
    :catch_0
    move-exception v0

    #@6a
    .line 107
    const/16 p2, 0x1

    .line 108
    #@6c
    .line 109
    const/16 v17, 0x0

    .line 110
    #@6e
    .line 111
    goto/16 :goto_6

    .line 112
    #@70
    .line 113
    :catch_1
    const/16 v17, 0x0

    .line 114
    #@72
    .line 115
    goto/16 :goto_7

    .line 116
    #@74
    .line 117
    :catch_2
    move-exception v0

    #@75
    .line 118
    const/16 p2, 0x1

    .line 119
    #@77
    .line 120
    const/16 v17, 0x0

    .line 121
    #@79
    .line 122
    goto/16 :goto_8

    .line 123
    #@7b
    .line 124
    :cond_3
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 125
    .line 126
    #@7e
    .line 127
    const-string v0, "select count(1) from messages"

    .line 128
    #@80
    .line 129
    invoke-virtual {v10, v0, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v11
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@84
    .line 133
    const-wide/16 v12, 0x0

    .line 134
    #@86
    .line 135
    if-eqz v11, :cond_4

    .line 136
    #@88
    .line 137
    :try_start_2
    invoke-interface {v11}, Landroid/database/Cursor;->moveToFirst()Z

    .line 138
    .line 139
    #@8b
    .line 140
    move-result v0

    #@8c
    .line 141
    if-eqz v0, :cond_4

    .line 142
    #@8e
    .line 143
    invoke-interface {v11, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 144
    .line 145
    #@91
    .line 146
    move-result-wide v12
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    #@92
    .line 147
    goto :goto_3

    #@93
    .line 148
    :catch_3
    move-exception v0

    #@94
    .line 149
    const/16 p2, 0x1

    .line 150
    #@96
    .line 151
    const/16 v17, 0x0

    .line 152
    #@98
    .line 153
    goto/16 :goto_9

    .line 154
    #@9a
    .line 155
    :catch_4
    const/16 v17, 0x0

    .line 156
    #@9c
    .line 157
    goto/16 :goto_a

    .line 158
    #@9e
    .line 159
    :catch_5
    move-exception v0

    #@9f
    .line 160
    const/16 p2, 0x1

    .line 161
    #@a1
    .line 162
    const/16 v17, 0x0

    .line 163
    #@a3
    .line 164
    goto/16 :goto_c

    .line 165
    #@a5
    .line 166
    :cond_4
    :goto_3
    const-wide/32 v14, 0x186a0

    .line 167
    .line 168
    #@a8
    .line 169
    const-string v0, "messages"

    .line 170
    #@aa
    .line 171
    cmp-long v16, v12, v14

    .line 172
    #@ac
    .line 173
    if-ltz v16, :cond_5

    .line 174
    #@ae
    .line 175
    :try_start_3
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 176
    .line 177
    #@b1
    .line 178
    iget-object v14, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 179
    #@b3
    .line 180
    const-string v15, "Data loss, local db full"

    .line 181
    #@b5
    .line 182
    invoke-virtual {v14, v15}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 183
    .line 184
    #@b8
    .line 185
    const-string v14, "rowid in (select rowid from messages order by rowid asc limit ?)"

    .line 186
    #@ba
    .line 187
    const-wide/32 v15, 0x186a1

    .line 188
    .line 189
    #@bd
    .line 190
    sub-long/2addr v15, v12

    #@be
    .line 191
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 192
    .line 193
    #@c1
    .line 194
    move-result-object v12

    #@c2
    .line 195
    filled-new-array {v12}, [Ljava/lang/String;

    .line 196
    .line 197
    #@c5
    .line 198
    move-result-object v12

    #@c6
    .line 199
    invoke-virtual {v10, v0, v14, v12}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 200
    .line 201
    #@c9
    .line 202
    move-result v12

    #@ca
    .line 203
    int-to-long v12, v12

    #@cb
    .line 204
    cmp-long v14, v12, v15

    .line 205
    #@cd
    .line 206
    if-eqz v14, :cond_5

    .line 207
    #@cf
    .line 208
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 209
    .line 210
    #@d2
    .line 211
    iget-object v14, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 212
    #@d4
    .line 213
    const-string v2, "Different delete count than expected in local db. expected, received, difference"
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 214
    #@d6
    .line 215
    const/16 v17, 0x0

    .line 216
    #@d8
    .line 217
    :try_start_4
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 218
    .line 219
    #@db
    .line 220
    move-result-object v3
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_4 .. :try_end_4} :catch_9
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_4 .. :try_end_4} :catch_c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_8
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    #@dc
    .line 221
    const/16 p2, 0x1

    .line 222
    #@de
    .line 223
    :try_start_5
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 224
    .line 225
    #@e1
    .line 226
    move-result-object v9

    #@e2
    .line 227
    sub-long/2addr v15, v12

    #@e3
    .line 228
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 229
    .line 230
    #@e6
    .line 231
    move-result-object v12

    #@e7
    .line 232
    invoke-virtual {v14, v2, v3, v9, v12}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 233
    .line 234
    #@ea
    .line 235
    goto :goto_4

    #@eb
    .line 236
    :catch_6
    move-exception v0

    #@ec
    .line 237
    goto :goto_9

    #@ed
    .line 238
    :catch_7
    move-exception v0

    #@ee
    .line 239
    goto/16 :goto_c

    .line 240
    #@f0
    .line 241
    :catch_8
    move-exception v0

    #@f1
    .line 242
    const/16 p2, 0x1

    .line 243
    #@f3
    .line 244
    goto :goto_9

    #@f4
    .line 245
    :catch_9
    move-exception v0

    #@f5
    .line 246
    const/16 p2, 0x1

    .line 247
    #@f7
    .line 248
    goto/16 :goto_c

    .line 249
    #@f9
    .line 250
    :cond_5
    const/16 p2, 0x1

    .line 251
    #@fb
    .line 252
    const/16 v17, 0x0

    .line 253
    #@fd
    .line 254
    :goto_4
    invoke-virtual {v10, v0, v6, v7}, Landroid/database/sqlite/SQLiteDatabase;->insertOrThrow(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 255
    .line 256
    #@100
    .line 257
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 258
    .line 259
    #@103
    .line 260
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_5 .. :try_end_5} :catch_c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_6
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 261
    .line 262
    #@106
    .line 263
    if-eqz v11, :cond_6

    .line 264
    #@108
    .line 265
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 266
    .line 267
    #@10b
    .line 268
    :cond_6
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 269
    .line 270
    #@10e
    .line 271
    return p2

    #@10f
    .line 272
    :goto_5
    move-object v6, v11

    #@110
    .line 273
    goto/16 :goto_e

    .line 274
    #@112
    .line 275
    :goto_6
    move-object v11, v6

    #@113
    .line 276
    goto :goto_9

    #@114
    .line 277
    :goto_7
    move-object v11, v6

    #@115
    .line 278
    goto :goto_a

    #@116
    .line 279
    :goto_8
    move-object v11, v6

    #@117
    .line 280
    goto :goto_c

    #@118
    .line 281
    :catchall_1
    move-exception v0

    #@119
    .line 282
    move-object v10, v6

    #@11a
    .line 283
    goto :goto_e

    #@11b
    .line 284
    :catch_a
    move-exception v0

    #@11c
    .line 285
    const/16 p2, 0x1

    .line 286
    #@11e
    .line 287
    const/16 v17, 0x0

    .line 288
    #@120
    .line 289
    move-object v10, v6

    #@121
    .line 290
    move-object v11, v10

    #@122
    .line 291
    :goto_9
    if-eqz v10, :cond_7

    .line 292
    #@124
    .line 293
    :try_start_6
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 294
    .line 295
    #@127
    .line 296
    move-result v2

    #@128
    .line 297
    if-eqz v2, :cond_7

    .line 298
    #@12a
    .line 299
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 300
    .line 301
    #@12d
    .line 302
    :cond_7
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 303
    .line 304
    #@130
    .line 305
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 306
    #@132
    .line 307
    const-string v3, "Error writing entry to local database"

    .line 308
    #@134
    .line 309
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    #@137
    .line 312
    const/4 v2, 0x1

    #@138
    .line 313
    iput-boolean v2, v1, Lax/bd/o1;->Z:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 314
    #@13a
    .line 315
    if-eqz v11, :cond_8

    .line 316
    #@13c
    .line 317
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 318
    .line 319
    #@13f
    .line 320
    :cond_8
    if-eqz v10, :cond_b

    .line 321
    #@141
    .line 322
    goto :goto_b

    #@142
    .line 323
    :catch_b
    const/16 v17, 0x0

    .line 324
    #@144
    .line 325
    move-object v10, v6

    #@145
    .line 326
    move-object v11, v10

    #@146
    .line 327
    :catch_c
    :goto_a
    int-to-long v2, v8

    #@147
    .line 328
    :try_start_7
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 329
    .line 330
    #@14a
    .line 331
    add-int/lit8 v8, v8, 0x14

    .line 332
    #@14c
    .line 333
    if-eqz v11, :cond_9

    .line 334
    #@14e
    .line 335
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 336
    .line 337
    #@151
    .line 338
    :cond_9
    if-eqz v10, :cond_b

    .line 339
    #@153
    .line 340
    :goto_b
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 341
    .line 342
    #@156
    .line 343
    goto :goto_d

    #@157
    .line 344
    :catchall_2
    move-exception v0

    #@158
    .line 345
    goto :goto_5

    #@159
    .line 346
    :catch_d
    move-exception v0

    #@15a
    .line 347
    const/16 v17, 0x0

    .line 348
    #@15c
    .line 349
    move-object v10, v6

    #@15d
    .line 350
    move-object v11, v10

    #@15e
    .line 351
    :goto_c
    :try_start_8
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 352
    .line 353
    #@161
    .line 354
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 355
    #@163
    .line 356
    const-string v3, "Error writing entry; local database full"

    .line 357
    #@165
    .line 358
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    #@168
    .line 361
    const/4 v2, 0x1

    #@169
    .line 362
    iput-boolean v2, v1, Lax/bd/o1;->Z:Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 363
    #@16b
    .line 364
    if-eqz v11, :cond_a

    .line 365
    #@16d
    .line 366
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 367
    .line 368
    #@170
    .line 369
    :cond_a
    if-eqz v10, :cond_b

    .line 370
    #@172
    .line 371
    goto :goto_b

    #@173
    .line 372
    :cond_b
    :goto_d
    add-int/lit8 v5, v5, 0x1

    .line 373
    #@175
    .line 374
    const/4 v2, 0x5

    #@176
    .line 375
    const/4 v3, 0x0

    #@177
    .line 376
    goto/16 :goto_1

    .line 377
    #@179
    .line 378
    :goto_e
    if-eqz v6, :cond_c

    .line 379
    #@17b
    .line 380
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 381
    .line 382
    #@17e
    .line 383
    :cond_c
    if-eqz v10, :cond_d

    .line 384
    #@180
    .line 385
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 386
    .line 387
    #@183
    .line 388
    :cond_d
    throw v0

    #@184
    .line 389
    :cond_e
    const/16 v17, 0x0

    .line 390
    #@186
    .line 391
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 392
    .line 393
    #@189
    .line 394
    iget-object v0, v4, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 395
    #@18b
    .line 396
    const-string v2, "Failed to write entry to local database"

    .line 397
    #@18d
    .line 398
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 399
    .line 400
    #@190
    .line 401
    return v17
.end method
