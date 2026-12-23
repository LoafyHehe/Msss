# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 0 annotations • max 9 registers

.class public final Lax/bd/m1;
.super Lax/xc/r0;
.source "SourceFile"


# instance fields
.field public final synthetic q:Lax/bd/o1;


# direct methods
.method public constructor <init>(Lax/bd/o1;Landroid/content/Context;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/m1;->q:Lax/bd/o1;

    .line 2
    #@2
    .line 3
    const-string p1, "google_app_measurement_local.db"

    .line 4
    #@4
    .line 5
    invoke-direct {p0, p2, p1}, Lax/xc/r0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/sqlite/SQLiteException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/m1;->q:Lax/bd/o1;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    :try_start_0
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    #@a
    .line 11
    return-object v0

    #@b
    .line 12
    :catch_0
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 13
    #@d
    .line 14
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 18
    #@12
    .line 19
    const-string v2, "Opening the local database failed, dropping and recreating it"

    .line 20
    #@14
    .line 21
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v1, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 25
    #@19
    .line 26
    const-string v2, "google_app_measurement_local.db"

    .line 27
    #@1b
    .line 28
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v1

    #@1f
    .line 32
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v1

    #@23
    .line 36
    if-nez v1, :cond_0

    .line 37
    #@25
    .line 38
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 39
    #@27
    .line 40
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 44
    #@2c
    .line 45
    const-string v3, "Failed to delete corrupted local db file"

    .line 46
    #@2e
    .line 47
    invoke-virtual {v1, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    #@31
    .line 50
    :cond_0
    :try_start_1
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1

    #@35
    .line 54
    return-object v0

    #@36
    .line 55
    :catch_1
    move-exception v1

    #@37
    .line 56
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 57
    #@39
    .line 58
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 62
    #@3e
    .line 63
    const-string v2, "Failed to open local database. Events will bypass local storage"

    .line 64
    #@40
    .line 65
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    const/4 v0, 0x0

    #@44
    .line 69
    return-object v0

    #@45
    .line 70
    :catch_2
    move-exception v0

    #@46
    .line 71
    throw v0
.end method

.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/m1;->q:Lax/bd/o1;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-static {v0, p1}, Lax/bd/w;->b(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method

.method public final onDowngrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/m1;->q:Lax/bd/o1;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    const-string v3, "messages"

    .line 13
    #@d
    .line 14
    const-string v4, "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)"

    .line 15
    #@f
    .line 16
    const-string v5, "type,entry"

    .line 17
    #@11
    .line 18
    sget-object v6, Lax/bd/o1;->n0:[Ljava/lang/String;

    .line 19
    #@13
    .line 20
    move-object v2, p1

    #@14
    .line 21
    invoke-static/range {v1 .. v6}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    #@0
    .line 1
    return-void
.end method
