# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 0 annotations • max 15 registers

.class public final Lax/bd/u;
.super Lax/xc/r0;
.source "SourceFile"


# instance fields
.field public final synthetic q:Lax/bd/v;


# direct methods
.method public constructor <init>(Lax/bd/v;Landroid/content/Context;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/u;->q:Lax/bd/v;

    .line 2
    #@2
    .line 3
    const-string p1, "google_app_measurement.db"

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
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u;->q:Lax/bd/v;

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
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 8
    #@8
    .line 9
    iget-object v0, v0, Lax/bd/v;->n0:Lax/bd/b8;

    .line 10
    #@a
    .line 11
    iget-wide v2, v0, Lax/bd/b8;->a:J

    .line 12
    #@c
    .line 13
    const-wide/16 v4, 0x0

    .line 14
    #@e
    .line 15
    cmp-long v6, v2, v4

    .line 16
    #@10
    .line 17
    if-nez v6, :cond_0

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 21
    .line 22
    #@16
    .line 23
    move-result-wide v2

    #@17
    .line 24
    iget-wide v6, v0, Lax/bd/b8;->a:J

    .line 25
    #@19
    .line 26
    sub-long/2addr v2, v6

    #@1a
    .line 27
    const-wide/32 v6, 0x36ee80

    .line 28
    .line 29
    #@1d
    .line 30
    cmp-long v8, v2, v6

    .line 31
    #@1f
    .line 32
    if-ltz v8, :cond_2

    .line 33
    #@21
    .line 34
    :goto_0
    :try_start_0
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    #@25
    .line 38
    return-object v0

    #@26
    .line 39
    :catch_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    #@29
    .line 42
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-wide v2

    #@2d
    .line 46
    iput-wide v2, v0, Lax/bd/b8;->a:J

    .line 47
    #@2f
    .line 48
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 49
    #@31
    .line 50
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 51
    .line 52
    #@34
    .line 53
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 54
    #@36
    .line 55
    const-string v3, "Opening the database failed, dropping and recreating it"

    .line 56
    #@38
    .line 57
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    iget-object v2, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 61
    #@3d
    .line 62
    const-string v3, "google_app_measurement.db"

    .line 63
    #@3f
    .line 64
    invoke-virtual {v2, v3}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v2

    #@43
    .line 68
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v2

    #@47
    .line 72
    if-nez v2, :cond_1

    .line 73
    #@49
    .line 74
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 75
    #@4b
    .line 76
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 77
    .line 78
    #@4e
    .line 79
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 80
    #@50
    .line 81
    const-string v6, "Failed to delete corrupted db file"

    .line 82
    #@52
    .line 83
    invoke-virtual {v2, v3, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    #@55
    .line 86
    :cond_1
    :try_start_1
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v2

    #@59
    .line 90
    iput-wide v4, v0, Lax/bd/b8;->a:J
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 91
    #@5b
    .line 92
    return-object v2

    #@5c
    .line 93
    :catch_1
    move-exception v0

    #@5d
    .line 94
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 95
    #@5f
    .line 96
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 97
    .line 98
    #@62
    .line 99
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 100
    #@64
    .line 101
    const-string v2, "Failed to open freshly created database"

    .line 102
    #@66
    .line 103
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    #@69
    .line 106
    throw v0

    #@6a
    .line 107
    :cond_2
    new-instance v0, Landroid/database/sqlite/SQLiteException;

    .line 108
    #@6c
    .line 109
    const-string v1, "Database open failed"

    .line 110
    #@6e
    .line 111
    invoke-direct {v0, v1}, Landroid/database/sqlite/SQLiteException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    #@71
    .line 114
    throw v0
.end method

.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u;->q:Lax/bd/v;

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
    .locals 13

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u;->q:Lax/bd/v;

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
    const-string v3, "events"

    .line 13
    #@d
    .line 14
    const-string v4, "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;"

    .line 15
    #@f
    .line 16
    const-string v5, "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp"

    .line 17
    #@11
    .line 18
    sget-object v6, Lax/bd/v;->o0:[Ljava/lang/String;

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
    move-object v8, v2

    #@18
    .line 25
    iget-object v7, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 26
    #@1a
    .line 27
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 28
    .line 29
    #@1d
    .line 30
    const/4 v12, 0x0

    #@1e
    .line 31
    const-string v9, "events_snapshot"

    .line 32
    #@20
    .line 33
    const-string v10, "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;"

    .line 34
    #@22
    .line 35
    const-string v11, "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count"

    .line 36
    #@24
    .line 37
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    const-string v9, "conditional_properties"

    .line 44
    #@2c
    .line 45
    const-string v10, "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;"

    .line 46
    #@2e
    .line 47
    const-string v11, "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event"

    .line 48
    #@30
    .line 49
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 50
    .line 51
    #@33
    .line 52
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 53
    .line 54
    #@36
    .line 55
    const-string v9, "user_attributes"

    .line 56
    #@38
    .line 57
    const-string v10, "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;"

    .line 58
    #@3a
    .line 59
    const-string v11, "app_id,name,set_timestamp,value"

    .line 60
    #@3c
    .line 61
    sget-object v12, Lax/bd/v;->q0:[Ljava/lang/String;

    .line 62
    #@3e
    .line 63
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 67
    .line 68
    #@44
    .line 69
    const-string v9, "apps"

    .line 70
    #@46
    .line 71
    const-string v10, "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;"

    .line 72
    #@48
    .line 73
    const-string v11, "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp"

    .line 74
    #@4a
    .line 75
    sget-object v12, Lax/bd/v;->r0:[Ljava/lang/String;

    .line 76
    #@4c
    .line 77
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 81
    .line 82
    #@52
    .line 83
    const-string v9, "queue"

    .line 84
    #@54
    .line 85
    const-string v10, "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);"

    .line 86
    #@56
    .line 87
    const-string v11, "app_id,bundle_end_timestamp,data"

    .line 88
    #@58
    .line 89
    sget-object v12, Lax/bd/v;->t0:[Ljava/lang/String;

    .line 90
    #@5a
    .line 91
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 92
    .line 93
    #@5d
    .line 94
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 95
    .line 96
    #@60
    .line 97
    const/4 v12, 0x0

    #@61
    .line 98
    const-string v9, "raw_events_metadata"

    .line 99
    #@63
    .line 100
    const-string v10, "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));"

    .line 101
    #@65
    .line 102
    const-string v11, "app_id,metadata_fingerprint,metadata"

    .line 103
    #@67
    .line 104
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 105
    .line 106
    #@6a
    .line 107
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 108
    .line 109
    #@6d
    .line 110
    const-string v9, "raw_events"

    .line 111
    #@6f
    .line 112
    const-string v10, "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);"

    .line 113
    #@71
    .line 114
    const-string v11, "app_id,name,timestamp,metadata_fingerprint,data"

    .line 115
    #@73
    .line 116
    sget-object v12, Lax/bd/v;->s0:[Ljava/lang/String;

    .line 117
    #@75
    .line 118
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 119
    .line 120
    #@78
    .line 121
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 122
    .line 123
    #@7b
    .line 124
    const-string v9, "event_filters"

    .line 125
    #@7d
    .line 126
    const-string v10, "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));"

    .line 127
    #@7f
    .line 128
    const-string v11, "app_id,audience_id,filter_id,event_name,data"

    .line 129
    #@81
    .line 130
    sget-object v12, Lax/bd/v;->u0:[Ljava/lang/String;

    .line 131
    #@83
    .line 132
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 133
    .line 134
    #@86
    .line 135
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 136
    .line 137
    #@89
    .line 138
    const-string v9, "property_filters"

    .line 139
    #@8b
    .line 140
    const-string v10, "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));"

    .line 141
    #@8d
    .line 142
    const-string v11, "app_id,audience_id,filter_id,property_name,data"

    .line 143
    #@8f
    .line 144
    sget-object v12, Lax/bd/v;->v0:[Ljava/lang/String;

    .line 145
    #@91
    .line 146
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 147
    .line 148
    #@94
    .line 149
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 150
    .line 151
    #@97
    .line 152
    const/4 v12, 0x0

    #@98
    .line 153
    const-string v9, "audience_filter_values"

    .line 154
    #@9a
    .line 155
    const-string v10, "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));"

    .line 156
    #@9c
    .line 157
    const-string v11, "app_id,audience_id,current_results"

    .line 158
    #@9e
    .line 159
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 160
    .line 161
    #@a1
    .line 162
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 163
    .line 164
    #@a4
    .line 165
    const-string v9, "app2"

    .line 166
    #@a6
    .line 167
    const-string v10, "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));"

    .line 168
    #@a8
    .line 169
    const-string v11, "app_id,first_open_count"

    .line 170
    #@aa
    .line 171
    sget-object v12, Lax/bd/v;->w0:[Ljava/lang/String;

    .line 172
    #@ac
    .line 173
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 174
    .line 175
    #@af
    .line 176
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 177
    .line 178
    #@b2
    .line 179
    const-string v11, "app_id,event_id,children_to_process,main_event"

    .line 180
    #@b4
    .line 181
    const/4 v12, 0x0

    #@b5
    .line 182
    const-string v9, "main_event_params"

    .line 183
    #@b7
    .line 184
    const-string v10, "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));"

    .line 185
    #@b9
    .line 186
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 187
    .line 188
    #@bc
    .line 189
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 190
    .line 191
    #@bf
    .line 192
    const-string v9, "default_event_params"

    .line 193
    #@c1
    .line 194
    const-string v10, "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));"

    .line 195
    #@c3
    .line 196
    const-string v11, "app_id,parameters"

    .line 197
    #@c5
    .line 198
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 199
    .line 200
    #@c8
    .line 201
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 202
    .line 203
    #@cb
    .line 204
    const-string v9, "consent_settings"

    .line 205
    #@cd
    .line 206
    const-string v10, "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));"

    .line 207
    #@cf
    .line 208
    const-string v11, "app_id,consent_state"

    .line 209
    #@d1
    .line 210
    sget-object v12, Lax/bd/v;->x0:[Ljava/lang/String;

    .line 211
    #@d3
    .line 212
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 213
    .line 214
    #@d6
    .line 215
    invoke-static {}, Lax/xc/fd;->a()V

    .line 216
    .line 217
    #@d9
    .line 218
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 219
    .line 220
    #@dc
    .line 221
    const-string v9, "trigger_uris"

    .line 222
    #@de
    .line 223
    const-string v10, "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);"

    .line 224
    #@e0
    .line 225
    const-string v11, "app_id,trigger_uri,source,timestamp_millis"

    .line 226
    #@e2
    .line 227
    sget-object v12, Lax/bd/v;->y0:[Ljava/lang/String;

    .line 228
    #@e4
    .line 229
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 230
    .line 231
    #@e7
    .line 232
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 233
    .line 234
    #@ea
    .line 235
    sget-object v12, Lax/bd/v;->p0:[Ljava/lang/String;

    .line 236
    #@ec
    .line 237
    const-string v9, "upload_queue"

    .line 238
    #@ee
    .line 239
    const-string v10, "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );"

    .line 240
    #@f0
    .line 241
    const-string v11, "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp"

    .line 242
    #@f2
    .line 243
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 244
    .line 245
    #@f5
    .line 246
    sget-object p1, Lax/xc/dc;->X:Lax/xc/dc;

    .line 247
    #@f7
    .line 248
    iget-object p1, p1, Lax/xc/dc;->q:Lax/mf/u;

    .line 249
    #@f9
    .line 250
    invoke-interface {p1}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 251
    .line 252
    #@fc
    .line 253
    move-result-object p1

    #@fd
    .line 254
    check-cast p1, Lax/xc/ec;

    .line 255
    #@ff
    .line 256
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    #@102
    .line 259
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 260
    .line 261
    #@105
    .line 262
    const-string v11, "app_id,name,data,timestamp_millis"

    .line 263
    #@107
    .line 264
    const/4 v12, 0x0

    #@108
    .line 265
    const-string v9, "no_data_mode_events"

    .line 266
    #@10a
    .line 267
    const-string v10, "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);"

    .line 268
    #@10c
    .line 269
    invoke-static/range {v7 .. v12}, Lax/bd/w;->a(Lax/bd/w1;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 270
    .line 271
    #@10f
    .line 272
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    #@0
    .line 1
    return-void
.end method
