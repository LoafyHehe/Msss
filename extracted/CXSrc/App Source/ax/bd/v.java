# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 13 fields • 61 methods • 0 annotations • max 95 registers

.class public final Lax/bd/v;
.super Lax/bd/n8;
.source "SourceFile"


# static fields
.field public static final o0:[Ljava/lang/String;

.field public static final p0:[Ljava/lang/String;

.field public static final q0:[Ljava/lang/String;

.field public static final r0:[Ljava/lang/String;

.field public static final s0:[Ljava/lang/String;

.field public static final t0:[Ljava/lang/String;

.field public static final u0:[Ljava/lang/String;

.field public static final v0:[Ljava/lang/String;

.field public static final w0:[Ljava/lang/String;

.field public static final x0:[Ljava/lang/String;

.field public static final y0:[Ljava/lang/String;


# instance fields
.field public final Z:Lax/bd/u;

.field public final n0:Lax/bd/b8;


# direct methods
.method static constructor <clinit>()V
    .locals 95

    #@0
    .line 1
    const-string v10, "current_session_count"

    .line 2
    #@2
    .line 3
    const-string v11, "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"

    .line 4
    #@4
    .line 5
    const-string v0, "last_bundled_timestamp"

    .line 6
    #@6
    .line 7
    const-string v1, "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;"

    .line 8
    #@8
    .line 9
    const-string v2, "last_bundled_day"

    .line 10
    #@a
    .line 11
    const-string v3, "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;"

    .line 12
    #@c
    .line 13
    const-string v4, "last_sampled_complex_event_id"

    .line 14
    #@e
    .line 15
    const-string v5, "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;"

    .line 16
    #@10
    .line 17
    const-string v6, "last_sampling_rate"

    .line 18
    #@12
    .line 19
    const-string v7, "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;"

    .line 20
    #@14
    .line 21
    const-string v8, "last_exempt_from_sampling"

    .line 22
    #@16
    .line 23
    const-string v9, "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;"

    .line 24
    #@18
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    sput-object v0, Lax/bd/v;->o0:[Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    const-string v0, "last_upload_timestamp"

    .line 32
    #@20
    .line 33
    const-string v1, "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"

    .line 34
    #@22
    .line 35
    const-string v2, "associated_row_id"

    .line 36
    #@24
    .line 37
    const-string v3, "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;"

    .line 38
    #@26
    .line 39
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    sput-object v0, Lax/bd/v;->p0:[Ljava/lang/String;

    .line 44
    #@2c
    .line 45
    const-string v0, "origin"

    .line 46
    #@2e
    .line 47
    const-string v1, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"

    .line 48
    #@30
    .line 49
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v0

    #@34
    .line 53
    sput-object v0, Lax/bd/v;->q0:[Ljava/lang/String;

    .line 54
    #@36
    .line 55
    const-string v93, "gmp_version_for_remote_config"

    .line 56
    #@38
    .line 57
    const-string v94, "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"

    .line 58
    #@3a
    .line 59
    const-string v1, "app_version"

    .line 60
    #@3c
    .line 61
    const-string v2, "ALTER TABLE apps ADD COLUMN app_version TEXT;"

    .line 62
    #@3e
    .line 63
    const-string v3, "app_store"

    .line 64
    #@40
    .line 65
    const-string v4, "ALTER TABLE apps ADD COLUMN app_store TEXT;"

    .line 66
    #@42
    .line 67
    const-string v5, "gmp_version"

    .line 68
    #@44
    .line 69
    const-string v6, "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;"

    .line 70
    #@46
    .line 71
    const-string v7, "dev_cert_hash"

    .line 72
    #@48
    .line 73
    const-string v8, "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;"

    .line 74
    #@4a
    .line 75
    const-string v9, "measurement_enabled"

    .line 76
    #@4c
    .line 77
    const-string v10, "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;"

    .line 78
    #@4e
    .line 79
    const-string v11, "last_bundle_start_timestamp"

    .line 80
    #@50
    .line 81
    const-string v12, "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;"

    .line 82
    #@52
    .line 83
    const-string v13, "day"

    .line 84
    #@54
    .line 85
    const-string v14, "ALTER TABLE apps ADD COLUMN day INTEGER;"

    .line 86
    #@56
    .line 87
    const-string v15, "daily_public_events_count"

    .line 88
    #@58
    .line 89
    const-string v16, "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;"

    .line 90
    #@5a
    .line 91
    const-string v17, "daily_events_count"

    .line 92
    #@5c
    .line 93
    const-string v18, "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;"

    .line 94
    #@5e
    .line 95
    const-string v19, "daily_conversions_count"

    .line 96
    #@60
    .line 97
    const-string v20, "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;"

    .line 98
    #@62
    .line 99
    const-string v21, "remote_config"

    .line 100
    #@64
    .line 101
    const-string v22, "ALTER TABLE apps ADD COLUMN remote_config BLOB;"

    .line 102
    #@66
    .line 103
    const-string v23, "config_fetched_time"

    .line 104
    #@68
    .line 105
    const-string v24, "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;"

    .line 106
    #@6a
    .line 107
    const-string v25, "failed_config_fetch_time"

    .line 108
    #@6c
    .line 109
    const-string v26, "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;"

    .line 110
    #@6e
    .line 111
    const-string v27, "app_version_int"

    .line 112
    #@70
    .line 113
    const-string v28, "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;"

    .line 114
    #@72
    .line 115
    const-string v29, "firebase_instance_id"

    .line 116
    #@74
    .line 117
    const-string v30, "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;"

    .line 118
    #@76
    .line 119
    const-string v31, "daily_error_events_count"

    .line 120
    #@78
    .line 121
    const-string v32, "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;"

    .line 122
    #@7a
    .line 123
    const-string v33, "daily_realtime_events_count"

    .line 124
    #@7c
    .line 125
    const-string v34, "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;"

    .line 126
    #@7e
    .line 127
    const-string v35, "health_monitor_sample"

    .line 128
    #@80
    .line 129
    const-string v36, "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;"

    .line 130
    #@82
    .line 131
    const-string v37, "android_id"

    .line 132
    #@84
    .line 133
    const-string v38, "ALTER TABLE apps ADD COLUMN android_id INTEGER;"

    .line 134
    #@86
    .line 135
    const-string v39, "adid_reporting_enabled"

    .line 136
    #@88
    .line 137
    const-string v40, "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;"

    .line 138
    #@8a
    .line 139
    const-string v41, "ssaid_reporting_enabled"

    .line 140
    #@8c
    .line 141
    const-string v42, "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;"

    .line 142
    #@8e
    .line 143
    const-string v43, "admob_app_id"

    .line 144
    #@90
    .line 145
    const-string v44, "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;"

    .line 146
    #@92
    .line 147
    const-string v45, "linked_admob_app_id"

    .line 148
    #@94
    .line 149
    const-string v46, "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;"

    .line 150
    #@96
    .line 151
    const-string v47, "dynamite_version"

    .line 152
    #@98
    .line 153
    const-string v48, "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;"

    .line 154
    #@9a
    .line 155
    const-string v49, "safelisted_events"

    .line 156
    #@9c
    .line 157
    const-string v50, "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;"

    .line 158
    #@9e
    .line 159
    const-string v51, "ga_app_id"

    .line 160
    #@a0
    .line 161
    const-string v52, "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"

    .line 162
    #@a2
    .line 163
    const-string v53, "config_last_modified_time"

    .line 164
    #@a4
    .line 165
    const-string v54, "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"

    .line 166
    #@a6
    .line 167
    const-string v55, "e_tag"

    .line 168
    #@a8
    .line 169
    const-string v56, "ALTER TABLE apps ADD COLUMN e_tag TEXT;"

    .line 170
    #@aa
    .line 171
    const-string v57, "session_stitching_token"

    .line 172
    #@ac
    .line 173
    const-string v58, "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"

    .line 174
    #@ae
    .line 175
    const-string v59, "sgtm_upload_enabled"

    .line 176
    #@b0
    .line 177
    const-string v60, "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;"

    .line 178
    #@b2
    .line 179
    const-string v61, "target_os_version"

    .line 180
    #@b4
    .line 181
    const-string v62, "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;"

    .line 182
    #@b6
    .line 183
    const-string v63, "session_stitching_token_hash"

    .line 184
    #@b8
    .line 185
    const-string v64, "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;"

    .line 186
    #@ba
    .line 187
    const-string v65, "ad_services_version"

    .line 188
    #@bc
    .line 189
    const-string v66, "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;"

    .line 190
    #@be
    .line 191
    const-string v67, "unmatched_first_open_without_ad_id"

    .line 192
    #@c0
    .line 193
    const-string v68, "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;"

    .line 194
    #@c2
    .line 195
    const-string v69, "npa_metadata_value"

    .line 196
    #@c4
    .line 197
    const-string v70, "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;"

    .line 198
    #@c6
    .line 199
    const-string v71, "attribution_eligibility_status"

    .line 200
    #@c8
    .line 201
    const-string v72, "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;"

    .line 202
    #@ca
    .line 203
    const-string v73, "sgtm_preview_key"

    .line 204
    #@cc
    .line 205
    const-string v74, "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;"

    .line 206
    #@ce
    .line 207
    const-string v75, "dma_consent_state"

    .line 208
    #@d0
    .line 209
    const-string v76, "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;"

    .line 210
    #@d2
    .line 211
    const-string v77, "daily_realtime_dcu_count"

    .line 212
    #@d4
    .line 213
    const-string v78, "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;"

    .line 214
    #@d6
    .line 215
    const-string v79, "bundle_delivery_index"

    .line 216
    #@d8
    .line 217
    const-string v80, "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;"

    .line 218
    #@da
    .line 219
    const-string v81, "serialized_npa_metadata"

    .line 220
    #@dc
    .line 221
    const-string v82, "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;"

    .line 222
    #@de
    .line 223
    const-string v83, "unmatched_pfo"

    .line 224
    #@e0
    .line 225
    const-string v84, "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;"

    .line 226
    #@e2
    .line 227
    const-string v85, "unmatched_uwa"

    .line 228
    #@e4
    .line 229
    const-string v86, "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;"

    .line 230
    #@e6
    .line 231
    const-string v87, "ad_campaign_info"

    .line 232
    #@e8
    .line 233
    const-string v88, "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;"

    .line 234
    #@ea
    .line 235
    const-string v89, "daily_registered_triggers_count"

    .line 236
    #@ec
    .line 237
    const-string v90, "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;"

    .line 238
    #@ee
    .line 239
    const-string v91, "client_upload_eligibility"

    .line 240
    #@f0
    .line 241
    const-string v92, "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"

    .line 242
    #@f2
    .line 243
    filled-new-array/range {v1 .. v94}, [Ljava/lang/String;

    .line 244
    .line 245
    #@f5
    .line 246
    move-result-object v0

    #@f6
    .line 247
    sput-object v0, Lax/bd/v;->r0:[Ljava/lang/String;

    .line 248
    #@f8
    .line 249
    const-string v0, "realtime"

    .line 250
    #@fa
    .line 251
    const-string v1, "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"

    .line 252
    #@fc
    .line 253
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 254
    .line 255
    #@ff
    .line 256
    move-result-object v0

    #@100
    .line 257
    sput-object v0, Lax/bd/v;->s0:[Ljava/lang/String;

    .line 258
    #@102
    .line 259
    const-string v0, "retry_count"

    .line 260
    #@104
    .line 261
    const-string v1, "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"

    .line 262
    #@106
    .line 263
    const-string v2, "has_realtime"

    .line 264
    #@108
    .line 265
    const-string v3, "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;"

    .line 266
    #@10a
    .line 267
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 268
    .line 269
    #@10d
    .line 270
    move-result-object v0

    #@10e
    .line 271
    sput-object v0, Lax/bd/v;->t0:[Ljava/lang/String;

    .line 272
    #@110
    .line 273
    const-string v0, "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"

    .line 274
    #@112
    .line 275
    const-string v1, "session_scoped"

    .line 276
    #@114
    .line 277
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 278
    .line 279
    #@117
    .line 280
    move-result-object v0

    #@118
    .line 281
    sput-object v0, Lax/bd/v;->u0:[Ljava/lang/String;

    .line 282
    #@11a
    .line 283
    const-string v0, "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"

    .line 284
    #@11c
    .line 285
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 286
    .line 287
    #@11f
    .line 288
    move-result-object v0

    #@120
    .line 289
    sput-object v0, Lax/bd/v;->v0:[Ljava/lang/String;

    .line 290
    #@122
    .line 291
    const-string v0, "previous_install_count"

    .line 292
    #@124
    .line 293
    const-string v1, "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"

    .line 294
    #@126
    .line 295
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 296
    .line 297
    #@129
    .line 298
    move-result-object v0

    #@12a
    .line 299
    sput-object v0, Lax/bd/v;->w0:[Ljava/lang/String;

    .line 300
    #@12c
    .line 301
    const-string v5, "storage_consent_at_bundling"

    .line 302
    #@12e
    .line 303
    const-string v6, "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"

    .line 304
    #@130
    .line 305
    const-string v1, "consent_source"

    .line 306
    #@132
    .line 307
    const-string v2, "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;"

    .line 308
    #@134
    .line 309
    const-string v3, "dma_consent_settings"

    .line 310
    #@136
    .line 311
    const-string v4, "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;"

    .line 312
    #@138
    .line 313
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 314
    .line 315
    #@13b
    .line 316
    move-result-object v0

    #@13c
    .line 317
    sput-object v0, Lax/bd/v;->x0:[Ljava/lang/String;

    .line 318
    #@13e
    .line 319
    const-string v0, "idempotent"

    .line 320
    #@140
    .line 321
    const-string v1, "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"

    .line 322
    #@142
    .line 323
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 324
    .line 325
    #@145
    .line 326
    move-result-object v0

    #@146
    .line 327
    sput-object v0, Lax/bd/v;->y0:[Ljava/lang/String;

    .line 328
    #@148
    .line 329
    return-void
.end method

.method public constructor <init>(Lax/bd/b9;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance p1, Lax/bd/b8;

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
    iget-object v0, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 11
    #@b
    .line 12
    invoke-direct {p1, v0}, Lax/bd/b8;-><init>(Lax/nc/c;)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object p1, p0, Lax/bd/v;->n0:Lax/bd/b8;

    .line 16
    #@10
    .line 17
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast p1, Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object p1, p1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 22
    #@16
    .line 23
    new-instance p1, Lax/bd/u;

    .line 24
    #@18
    .line 25
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    check-cast v0, Lax/bd/d3;

    .line 28
    #@1c
    .line 29
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 30
    #@1e
    .line 31
    invoke-direct {p1, p0, v0}, Lax/bd/u;-><init>(Lax/bd/v;Landroid/content/Context;)V

    .line 32
    .line 33
    #@21
    .line 34
    iput-object p1, p0, Lax/bd/v;->Z:Lax/bd/u;

    .line 35
    #@23
    .line 36
    return-void
.end method

.method public static final N(Ljava/util/List;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    const-string p0, ""

    .line 8
    #@8
    .line 9
    return-object p0

    #@9
    .line 10
    :cond_0
    const-string v0, ", "

    .line 11
    #@b
    .line 12
    invoke-static {v0, p0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p0

    #@f
    .line 16
    const-string v0, " AND (upload_type IN ("

    .line 17
    #@11
    .line 18
    const-string v1, "))"

    .line 19
    #@13
    .line 20
    invoke-static {v0, p0, v1}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p0

    #@17
    .line 24
    return-object p0
.end method

.method public static final V(Landroid/content/ContentValues;Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    const-string v0, "value"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    instance-of v1, p1, Ljava/lang/String;

    .line 7
    #@7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    #@9
    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    #@b
    .line 12
    invoke-virtual {p0, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void

    #@f
    .line 16
    :cond_0
    instance-of v1, p1, Ljava/lang/Long;

    .line 17
    #@11
    .line 18
    if-eqz v1, :cond_1

    .line 19
    #@13
    .line 20
    check-cast p1, Ljava/lang/Long;

    .line 21
    #@15
    .line 22
    invoke-virtual {p0, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :cond_1
    instance-of v1, p1, Ljava/lang/Double;

    .line 27
    #@1b
    .line 28
    if-eqz v1, :cond_2

    .line 29
    #@1d
    .line 30
    check-cast p1, Ljava/lang/Double;

    .line 31
    #@1f
    .line 32
    invoke-virtual {p0, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 33
    .line 34
    #@22
    .line 35
    return-void

    #@23
    .line 36
    :cond_2
    const-string p0, "Invalid value type"

    .line 37
    #@25
    .line 38
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;)J
    .locals 3

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    filled-new-array {p1}, [Ljava/lang/String;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    const-string v0, "select count(1) from events where app_id=? and name not like \'!_%\' escape \'!\'"

    .line 9
    #@9
    .line 10
    const-wide/16 v1, 0x0

    .line 11
    #@b
    .line 12
    invoke-virtual {p0, v0, p1, v1, v2}, Lax/bd/v;->F(Ljava/lang/String;[Ljava/lang/String;J)J

    .line 13
    .line 14
    #@e
    .line 15
    move-result-wide v0

    #@f
    .line 16
    return-wide v0
.end method

.method public final B(Ljava/lang/String;Ljava/lang/Long;JLax/xc/k5;)V
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {p5}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 11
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
    invoke-virtual {p5}, Lax/xc/x7;->e()[B

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p5

    #@14
    .line 21
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 22
    #@16
    .line 23
    iget-object v2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 24
    #@18
    .line 25
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 29
    #@1d
    .line 30
    iget-object v0, v0, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v0, p1}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v0

    #@23
    .line 36
    array-length v3, p5

    #@24
    .line 37
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v3

    #@28
    .line 41
    const-string v4, "Saving complex main event, appId, data size"

    .line 42
    #@2a
    .line 43
    invoke-virtual {v1, v4, v0, v3}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    #@2d
    .line 46
    new-instance v0, Landroid/content/ContentValues;

    .line 47
    #@2f
    .line 48
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 49
    .line 50
    #@32
    .line 51
    const-string v1, "app_id"

    .line 52
    #@34
    .line 53
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    #@37
    .line 56
    const-string v1, "event_id"

    .line 57
    #@39
    .line 58
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 59
    .line 60
    #@3c
    .line 61
    const-string p2, "children_to_process"

    .line 62
    #@3e
    .line 63
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p3

    #@42
    .line 67
    invoke-virtual {v0, p2, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 68
    .line 69
    #@45
    .line 70
    const-string p2, "main_event"

    .line 71
    #@47
    .line 72
    invoke-virtual {v0, p2, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 73
    .line 74
    #@4a
    .line 75
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object p2

    #@4e
    .line 79
    const-string p3, "main_event_params"

    .line 80
    #@50
    .line 81
    const/4 p4, 0x0

    #@51
    .line 82
    const/4 p5, 0x5

    #@52
    .line 83
    invoke-virtual {p2, p3, p4, v0, p5}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 84
    .line 85
    #@55
    .line 86
    move-result-wide p2

    #@56
    .line 87
    const-wide/16 p4, -0x1

    .line 88
    #@58
    .line 89
    cmp-long v0, p2, p4

    .line 90
    #@5a
    .line 91
    if-nez v0, :cond_0

    .line 92
    #@5c
    .line 93
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 94
    .line 95
    #@5f
    .line 96
    iget-object p2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 97
    #@61
    .line 98
    const-string p3, "Failed to insert complex main event (got -1). appId"

    .line 99
    #@63
    .line 100
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object p4

    #@67
    .line 104
    invoke-virtual {p2, p4, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    #@6a
    .line 107
    return-void

    #@6b
    .line 108
    :catch_0
    move-exception p2

    #@6c
    .line 109
    goto :goto_0

    #@6d
    .line 110
    :cond_0
    return-void

    #@6e
    .line 111
    :goto_0
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 112
    .line 113
    #@71
    .line 114
    iget-object p3, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 115
    #@73
    .line 116
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object p1

    #@77
    .line 120
    const-string p4, "Error storing complex main event. appId"

    .line 121
    #@79
    .line 122
    invoke-virtual {p3, p4, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 123
    .line 124
    #@7c
    .line 125
    return-void
.end method

.method public final C(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 25

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v5, p1

    .line 4
    #@4
    .line 5
    iget-object v12, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    move-object v13, v12

    #@7
    .line 8
    check-cast v13, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    invoke-static/range {p4 .. p4}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {v1}, Lax/bd/n8;->j()V

    .line 17
    .line 18
    #@12
    .line 19
    if-eqz p2, :cond_0

    .line 20
    #@14
    .line 21
    new-instance v0, Lax/bd/t;

    .line 22
    #@16
    .line 23
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    #@19
    .line 26
    move-result-wide v2

    #@1a
    .line 27
    invoke-direct {v0, v1, v5, v2, v3}, Lax/bd/t;-><init>(Lax/bd/v;Ljava/lang/String;J)V

    .line 28
    .line 29
    #@1d
    .line 30
    :goto_0
    move-object v14, v0

    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_0
    new-instance v0, Lax/bd/t;

    .line 33
    #@21
    .line 34
    invoke-direct {v0, v1, v5}, Lax/bd/t;-><init>(Lax/bd/v;Ljava/lang/String;)V

    .line 35
    .line 36
    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :goto_1
    invoke-virtual {v14}, Lax/bd/t;->a()Ljava/util/List;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v0

    #@29
    .line 42
    :goto_2
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    #@2c
    .line 45
    move-result v2

    #@2d
    .line 46
    if-nez v2, :cond_13

    .line 47
    #@2f
    .line 48
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v15

    #@33
    .line 52
    :goto_3
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    #@36
    .line 55
    move-result v0

    #@37
    .line 56
    if-eqz v0, :cond_12

    .line 57
    #@39
    .line 58
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v0

    #@3d
    .line 62
    move-object v2, v0

    #@3e
    .line 63
    check-cast v2, Lax/bd/s;

    .line 64
    #@40
    .line 65
    invoke-static/range {p3 .. p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    #@43
    .line 68
    move-result v0

    #@44
    .line 69
    if-nez v0, :cond_5

    .line 70
    #@46
    .line 71
    iget-wide v3, v2, Lax/bd/s;->b:J

    .line 72
    #@48
    .line 73
    const/4 v6, 0x0

    #@49
    .line 74
    :try_start_0
    invoke-virtual {v1}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v16

    #@4d
    .line 78
    const-string v17, "raw_events_metadata"

    .line 79
    #@4f
    .line 80
    const-string v0, "metadata"

    .line 81
    #@51
    .line 82
    filled-new-array {v0}, [Ljava/lang/String;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v18

    #@55
    .line 86
    const-string v19, "app_id = ? and metadata_fingerprint = ?"

    .line 87
    #@57
    .line 88
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v0

    #@5b
    .line 92
    filled-new-array {v5, v0}, [Ljava/lang/String;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v20

    #@5f
    .line 96
    const-string v23, "rowid"

    .line 97
    #@61
    .line 98
    const-string v24, "2"

    .line 99
    #@63
    .line 100
    const/16 v21, 0x0

    .line 101
    #@65
    .line 102
    const/16 v22, 0x0

    .line 103
    #@67
    .line 104
    invoke-virtual/range {v16 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v3
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@6b
    .line 108
    :try_start_1
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 109
    .line 110
    #@6e
    .line 111
    move-result v0

    #@6f
    .line 112
    if-nez v0, :cond_1

    .line 113
    #@71
    .line 114
    iget-object v0, v13, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 115
    #@73
    .line 116
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 117
    .line 118
    #@76
    .line 119
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 120
    #@78
    .line 121
    const-string v4, "Raw event metadata record is missing. appId"

    .line 122
    #@7a
    .line 123
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v7

    #@7e
    .line 127
    invoke-virtual {v0, v7, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    .line 129
    #@81
    .line 130
    :goto_4
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 131
    .line 132
    #@84
    .line 133
    goto/16 :goto_b

    .line 134
    #@86
    .line 135
    :catchall_0
    move-exception v0

    #@87
    .line 136
    goto :goto_8

    #@88
    .line 137
    :catch_0
    move-exception v0

    #@89
    .line 138
    goto :goto_9

    #@8a
    .line 139
    :cond_1
    const/4 v0, 0x0

    #@8b
    .line 140
    :try_start_2
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-object v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@8f
    .line 144
    :try_start_3
    invoke-static {}, Lax/xc/u5;->V()Lax/xc/t5;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object v4

    #@93
    .line 148
    invoke-static {v4, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object v0

    #@97
    .line 152
    check-cast v0, Lax/xc/t5;

    .line 153
    #@99
    .line 154
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 155
    .line 156
    #@9c
    .line 157
    move-result-object v0

    #@9d
    .line 158
    move-object v4, v0

    #@9e
    .line 159
    check-cast v4, Lax/xc/u5;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 160
    #@a0
    .line 161
    :try_start_4
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 162
    .line 163
    #@a3
    .line 164
    move-result v0

    #@a4
    .line 165
    if-eqz v0, :cond_2

    .line 166
    #@a6
    .line 167
    iget-object v0, v13, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 168
    #@a8
    .line 169
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 170
    .line 171
    #@ab
    .line 172
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 173
    #@ad
    .line 174
    const-string v6, "Get multiple raw event metadata records, expected one. appId"

    .line 175
    #@af
    .line 176
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object v7

    #@b3
    .line 180
    invoke-virtual {v0, v7, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    #@b6
    .line 183
    goto :goto_5

    #@b7
    .line 184
    :catch_1
    move-exception v0

    #@b8
    .line 185
    goto :goto_7

    #@b9
    .line 186
    :cond_2
    :goto_5
    invoke-interface {v3}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 187
    .line 188
    #@bc
    .line 189
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 190
    .line 191
    #@bf
    .line 192
    :cond_3
    :goto_6
    move-object v6, v4

    #@c0
    .line 193
    goto :goto_b

    #@c1
    .line 194
    :goto_7
    move-object v6, v3

    #@c2
    .line 195
    goto :goto_a

    #@c3
    .line 196
    :catch_2
    move-exception v0

    #@c4
    .line 197
    :try_start_5
    iget-object v4, v13, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 198
    #@c6
    .line 199
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 200
    .line 201
    #@c9
    .line 202
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 203
    #@cb
    .line 204
    const-string v7, "Data loss. Failed to merge raw event metadata. appId"

    .line 205
    #@cd
    .line 206
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v8

    #@d1
    .line 210
    invoke-virtual {v4, v7, v8, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 211
    .line 212
    #@d4
    .line 213
    goto :goto_4

    #@d5
    .line 214
    :goto_8
    move-object v6, v3

    #@d6
    .line 215
    goto :goto_c

    #@d7
    .line 216
    :goto_9
    move-object v4, v6

    #@d8
    .line 217
    goto :goto_7

    #@d9
    .line 218
    :catchall_1
    move-exception v0

    #@da
    .line 219
    goto :goto_c

    #@db
    .line 220
    :catch_3
    move-exception v0

    #@dc
    .line 221
    move-object v4, v6

    #@dd
    .line 222
    :goto_a
    :try_start_6
    iget-object v3, v13, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 223
    #@df
    .line 224
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 225
    .line 226
    #@e2
    .line 227
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 228
    #@e4
    .line 229
    const-string v7, "Data loss. Error selecting raw event. appId"

    .line 230
    #@e6
    .line 231
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v8

    #@ea
    .line 235
    invoke-virtual {v3, v7, v8, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 236
    .line 237
    #@ed
    .line 238
    if-eqz v6, :cond_3

    .line 239
    #@ef
    .line 240
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 241
    .line 242
    #@f2
    .line 243
    goto :goto_6

    #@f3
    .line 244
    :goto_b
    if-eqz v6, :cond_5

    .line 245
    #@f5
    .line 246
    invoke-virtual {v6}, Lax/xc/u5;->V1()Lax/xc/m9;

    .line 247
    .line 248
    #@f8
    .line 249
    move-result-object v0

    #@f9
    .line 250
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 251
    .line 252
    #@fc
    .line 253
    move-result-object v0

    #@fd
    .line 254
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 255
    .line 256
    #@100
    .line 257
    move-result v3

    #@101
    .line 258
    if-eqz v3, :cond_5

    .line 259
    #@103
    .line 260
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 261
    .line 262
    #@106
    .line 263
    move-result-object v3

    #@107
    .line 264
    check-cast v3, Lax/xc/i6;

    .line 265
    #@109
    .line 266
    invoke-virtual {v3}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 267
    .line 268
    #@10c
    .line 269
    move-result-object v3

    #@10d
    .line 270
    move-object/from16 v4, p3

    .line 271
    #@10f
    .line 272
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 273
    .line 274
    #@112
    .line 275
    move-result v3

    #@113
    .line 276
    if-eqz v3, :cond_4

    .line 277
    #@115
    .line 278
    goto/16 :goto_3

    .line 279
    #@117
    .line 280
    :cond_5
    move-object/from16 v4, p3

    .line 281
    #@119
    .line 282
    goto :goto_d

    #@11a
    .line 283
    :goto_c
    if-eqz v6, :cond_6

    .line 284
    #@11c
    .line 285
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 286
    .line 287
    #@11f
    .line 288
    :cond_6
    throw v0

    #@120
    .line 289
    :goto_d
    iget-object v0, v1, Lax/bd/g8;->X:Lax/bd/b9;

    .line 290
    #@122
    .line 291
    iget-object v0, v0, Lax/bd/b9;->p0:Lax/bd/e9;

    .line 292
    #@124
    .line 293
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 294
    .line 295
    #@127
    .line 296
    iget-object v3, v2, Lax/bd/s;->d:Lax/xc/k5;

    .line 297
    #@129
    .line 298
    new-instance v11, Landroid/os/Bundle;

    .line 299
    #@12b
    .line 300
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 301
    .line 302
    #@12e
    .line 303
    invoke-virtual {v3}, Lax/xc/k5;->q()Ljava/util/List;

    .line 304
    .line 305
    #@131
    .line 306
    move-result-object v6

    #@132
    .line 307
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 308
    .line 309
    #@135
    .line 310
    move-result-object v6

    #@136
    .line 311
    :goto_e
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 312
    .line 313
    #@139
    .line 314
    move-result v7

    #@13a
    .line 315
    if-eqz v7, :cond_c

    .line 316
    #@13c
    .line 317
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 318
    .line 319
    #@13f
    .line 320
    move-result-object v7

    #@140
    .line 321
    check-cast v7, Lax/xc/n5;

    .line 322
    #@142
    .line 323
    invoke-virtual {v7}, Lax/xc/n5;->y()Z

    .line 324
    .line 325
    #@145
    .line 326
    move-result v8

    #@146
    .line 327
    if-eqz v8, :cond_7

    .line 328
    #@148
    .line 329
    invoke-virtual {v7}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 330
    .line 331
    #@14b
    .line 332
    move-result-object v8

    #@14c
    .line 333
    invoke-virtual {v7}, Lax/xc/n5;->z()D

    .line 334
    .line 335
    #@14f
    .line 336
    move-result-wide v9

    #@150
    .line 337
    invoke-virtual {v11, v8, v9, v10}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 338
    .line 339
    #@153
    .line 340
    goto :goto_e

    #@154
    .line 341
    :cond_7
    invoke-virtual {v7}, Lax/xc/n5;->w()Z

    .line 342
    .line 343
    #@157
    .line 344
    move-result v8

    #@158
    .line 345
    if-eqz v8, :cond_8

    .line 346
    #@15a
    .line 347
    invoke-virtual {v7}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 348
    .line 349
    #@15d
    .line 350
    move-result-object v8

    #@15e
    .line 351
    invoke-virtual {v7}, Lax/xc/n5;->x()F

    .line 352
    .line 353
    #@161
    .line 354
    move-result v7

    #@162
    .line 355
    invoke-virtual {v11, v8, v7}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 356
    .line 357
    #@165
    .line 358
    goto :goto_e

    #@166
    .line 359
    :cond_8
    invoke-virtual {v7}, Lax/xc/n5;->u()Z

    .line 360
    .line 361
    #@169
    .line 362
    move-result v8

    #@16a
    .line 363
    if-eqz v8, :cond_9

    .line 364
    #@16c
    .line 365
    invoke-virtual {v7}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 366
    .line 367
    #@16f
    .line 368
    move-result-object v8

    #@170
    .line 369
    invoke-virtual {v7}, Lax/xc/n5;->v()J

    .line 370
    .line 371
    #@173
    .line 372
    move-result-wide v9

    #@174
    .line 373
    invoke-virtual {v11, v8, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 374
    .line 375
    #@177
    .line 376
    goto :goto_e

    #@178
    .line 377
    :cond_9
    invoke-virtual {v7}, Lax/xc/n5;->s()Z

    .line 378
    .line 379
    #@17b
    .line 380
    move-result v8

    #@17c
    .line 381
    if-eqz v8, :cond_a

    .line 382
    #@17e
    .line 383
    invoke-virtual {v7}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 384
    .line 385
    #@181
    .line 386
    move-result-object v8

    #@182
    .line 387
    invoke-virtual {v7}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 388
    .line 389
    #@185
    .line 390
    move-result-object v7

    #@186
    .line 391
    invoke-virtual {v11, v8, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 392
    .line 393
    #@189
    .line 394
    goto :goto_e

    #@18a
    .line 395
    :cond_a
    invoke-virtual {v7}, Lax/xc/n5;->A()Ljava/util/List;

    .line 396
    .line 397
    #@18d
    .line 398
    move-result-object v8

    #@18e
    .line 399
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 400
    .line 401
    #@191
    .line 402
    move-result v8

    #@192
    .line 403
    if-nez v8, :cond_b

    .line 404
    #@194
    .line 405
    invoke-virtual {v7}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 406
    .line 407
    #@197
    .line 408
    move-result-object v8

    #@198
    .line 409
    invoke-virtual {v7}, Lax/xc/n5;->A()Ljava/util/List;

    .line 410
    .line 411
    #@19b
    .line 412
    move-result-object v7

    #@19c
    .line 413
    check-cast v7, Lax/xc/m9;

    .line 414
    #@19e
    .line 415
    invoke-static {v7}, Lax/bd/e9;->S(Lax/xc/m9;)[Landroid/os/Bundle;

    .line 416
    .line 417
    #@1a1
    .line 418
    move-result-object v7

    #@1a2
    .line 419
    invoke-virtual {v11, v8, v7}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 420
    .line 421
    #@1a5
    .line 422
    goto :goto_e

    #@1a6
    .line 423
    :cond_b
    iget-object v8, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 424
    #@1a8
    .line 425
    check-cast v8, Lax/bd/d3;

    .line 426
    #@1aa
    .line 427
    iget-object v8, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 428
    #@1ac
    .line 429
    invoke-static {v8}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 430
    .line 431
    #@1af
    .line 432
    iget-object v8, v8, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 433
    #@1b1
    .line 434
    const-string v9, "Unexpected parameter type for parameter"

    .line 435
    #@1b3
    .line 436
    invoke-virtual {v8, v7, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 437
    .line 438
    #@1b6
    .line 439
    goto/16 :goto_e

    .line 440
    #@1b8
    .line 441
    :cond_c
    const-string v6, "_o"

    .line 442
    #@1ba
    .line 443
    invoke-virtual {v11, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 444
    .line 445
    #@1bd
    .line 446
    move-result-object v7

    #@1be
    .line 447
    invoke-virtual {v11, v6}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 448
    .line 449
    #@1c1
    .line 450
    invoke-virtual {v3}, Lax/xc/k5;->t()Ljava/lang/String;

    .line 451
    .line 452
    #@1c4
    .line 453
    move-result-object v6

    #@1c5
    .line 454
    if-nez v7, :cond_d

    .line 455
    #@1c7
    .line 456
    const-string v7, ""

    .line 457
    #@1c9
    .line 458
    :cond_d
    iget-object v8, v13, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 459
    #@1cb
    .line 460
    iget-object v9, v13, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 461
    #@1cd
    .line 462
    invoke-static {v8}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 463
    .line 464
    #@1d0
    .line 465
    const-string v10, "_cmp"

    .line 466
    #@1d2
    .line 467
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 468
    .line 469
    #@1d5
    .line 470
    move-result v6

    #@1d6
    .line 471
    if-nez v6, :cond_f

    .line 472
    #@1d8
    .line 473
    move-object/from16 v6, p4

    .line 474
    #@1da
    .line 475
    move-object v10, v6

    #@1db
    .line 476
    :cond_e
    move-object/from16 p2, v2

    .line 477
    #@1dd
    .line 478
    goto :goto_10

    #@1de
    .line 479
    :cond_f
    new-instance v6, Landroid/os/Bundle;

    .line 480
    #@1e0
    .line 481
    move-object/from16 v10, p4

    .line 482
    #@1e2
    .line 483
    invoke-direct {v6, v10}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 484
    .line 485
    #@1e5
    .line 486
    invoke-virtual {v10}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 487
    .line 488
    #@1e8
    .line 489
    move-result-object v16

    #@1e9
    .line 490
    invoke-interface/range {v16 .. v16}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 491
    .line 492
    #@1ec
    .line 493
    move-result-object v16

    #@1ed
    .line 494
    :goto_f
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 495
    .line 496
    #@1f0
    .line 497
    move-result v17

    #@1f1
    .line 498
    if-eqz v17, :cond_e

    .line 499
    #@1f3
    .line 500
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 501
    .line 502
    #@1f6
    .line 503
    move-result-object v17

    #@1f7
    .line 504
    move-object/from16 v1, v17

    .line 505
    #@1f9
    .line 506
    check-cast v1, Ljava/lang/String;

    .line 507
    #@1fb
    .line 508
    move-object/from16 p2, v2

    .line 509
    #@1fd
    .line 510
    const-string v2, "gad_"

    .line 511
    #@1ff
    .line 512
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 513
    .line 514
    #@202
    .line 515
    move-result v2

    #@203
    .line 516
    if-eqz v2, :cond_10

    .line 517
    #@205
    .line 518
    invoke-virtual {v6, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 519
    .line 520
    #@208
    .line 521
    :cond_10
    move-object/from16 v1, p0

    .line 522
    #@20a
    .line 523
    move-object/from16 v2, p2

    .line 524
    #@20c
    .line 525
    goto :goto_f

    #@20d
    .line 526
    :goto_10
    invoke-virtual {v8, v11, v6}, Lax/bd/j9;->t(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 527
    .line 528
    #@210
    .line 529
    move-object v1, v3

    #@211
    .line 530
    move-object v3, v12

    #@212
    .line 531
    check-cast v3, Lax/bd/d3;

    .line 532
    #@214
    .line 533
    new-instance v2, Lax/bd/c0;

    .line 534
    #@216
    .line 535
    invoke-virtual {v1}, Lax/xc/k5;->t()Ljava/lang/String;

    .line 536
    .line 537
    #@219
    .line 538
    move-result-object v6

    #@21a
    .line 539
    move-object v4, v7

    #@21b
    .line 540
    invoke-virtual {v1}, Lax/xc/k5;->v()J

    .line 541
    .line 542
    #@21e
    .line 543
    move-result-wide v7

    #@21f
    .line 544
    invoke-virtual {v1}, Lax/xc/k5;->x()J

    .line 545
    .line 546
    #@222
    .line 547
    move-result-wide v16

    #@223
    .line 548
    move-object/from16 v1, p2

    .line 549
    #@225
    .line 550
    move-object/from16 p2, v9

    .line 551
    #@227
    .line 552
    move-wide/from16 v9, v16

    .line 553
    #@229
    .line 554
    invoke-direct/range {v2 .. v11}, Lax/bd/c0;-><init>(Lax/bd/d3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V

    .line 555
    .line 556
    #@22c
    .line 557
    iget-wide v3, v1, Lax/bd/s;->a:J

    .line 558
    #@22e
    .line 559
    iget-wide v5, v1, Lax/bd/s;->b:J

    .line 560
    #@230
    .line 561
    iget-boolean v1, v1, Lax/bd/s;->c:Z

    .line 562
    #@232
    .line 563
    invoke-virtual/range {p0 .. p0}, Lax/bd/f4;->i()V

    .line 564
    .line 565
    #@235
    .line 566
    invoke-virtual/range {p0 .. p0}, Lax/bd/n8;->j()V

    .line 567
    .line 568
    #@238
    .line 569
    iget-object v7, v2, Lax/bd/c0;->a:Ljava/lang/String;

    .line 570
    #@23a
    .line 571
    invoke-static {v7}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 572
    .line 573
    #@23d
    .line 574
    invoke-static {v0}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 575
    .line 576
    #@240
    .line 577
    invoke-virtual {v0, v2}, Lax/bd/e9;->F(Lax/bd/c0;)Lax/xc/k5;

    .line 578
    .line 579
    #@243
    .line 580
    move-result-object v0

    #@244
    .line 581
    invoke-virtual {v0}, Lax/xc/x7;->e()[B

    .line 582
    .line 583
    #@247
    .line 584
    move-result-object v0

    #@248
    .line 585
    new-instance v8, Landroid/content/ContentValues;

    .line 586
    #@24a
    .line 587
    invoke-direct {v8}, Landroid/content/ContentValues;-><init>()V

    .line 588
    .line 589
    #@24d
    .line 590
    const-string v9, "app_id"

    .line 591
    #@24f
    .line 592
    invoke-virtual {v8, v9, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 593
    .line 594
    #@252
    .line 595
    iget-object v9, v2, Lax/bd/c0;->b:Ljava/lang/String;

    .line 596
    #@254
    .line 597
    const-string v10, "name"

    .line 598
    #@256
    .line 599
    invoke-virtual {v8, v10, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    .line 601
    #@259
    .line 602
    const-string v9, "timestamp"

    .line 603
    #@25b
    .line 604
    iget-wide v10, v2, Lax/bd/c0;->d:J

    .line 605
    #@25d
    .line 606
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 607
    .line 608
    #@260
    .line 609
    move-result-object v2

    #@261
    .line 610
    invoke-virtual {v8, v9, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 611
    .line 612
    #@264
    .line 613
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 614
    .line 615
    #@267
    .line 616
    move-result-object v2

    #@268
    .line 617
    const-string v5, "metadata_fingerprint"

    .line 618
    #@26a
    .line 619
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 620
    .line 621
    #@26d
    .line 622
    const-string v2, "data"

    .line 623
    #@26f
    .line 624
    invoke-virtual {v8, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 625
    .line 626
    #@272
    .line 627
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 628
    .line 629
    #@275
    .line 630
    move-result-object v0

    #@276
    .line 631
    const-string v1, "realtime"

    .line 632
    #@278
    .line 633
    invoke-virtual {v8, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 634
    .line 635
    #@27b
    .line 636
    :try_start_7
    invoke-virtual/range {p0 .. p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 637
    .line 638
    #@27e
    .line 639
    move-result-object v0

    #@27f
    .line 640
    const-string v1, "raw_events"

    .line 641
    #@281
    .line 642
    const-string v2, "rowid = ?"

    .line 643
    #@283
    .line 644
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 645
    .line 646
    #@286
    .line 647
    move-result-object v3

    #@287
    .line 648
    filled-new-array {v3}, [Ljava/lang/String;

    .line 649
    .line 650
    #@28a
    .line 651
    move-result-object v3

    #@28b
    .line 652
    invoke-virtual {v0, v1, v8, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 653
    .line 654
    #@28e
    .line 655
    move-result v0

    #@28f
    .line 656
    int-to-long v0, v0

    #@290
    .line 657
    const-wide/16 v2, 0x1

    .line 658
    #@292
    .line 659
    cmp-long v4, v0, v2

    .line 660
    #@294
    .line 661
    if-eqz v4, :cond_11

    .line 662
    #@296
    .line 663
    invoke-static/range {p2 .. p2}, Lax/bd/d3;->m(Lax/bd/g4;)V
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_5

    .line 664
    .line 665
    #@299
    .line 666
    move-object/from16 v2, p2

    .line 667
    #@29b
    .line 668
    :try_start_8
    iget-object v3, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 669
    #@29d
    .line 670
    const-string v4, "Failed to update raw event. appId, updatedRows"

    .line 671
    #@29f
    .line 672
    invoke-static {v7}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 673
    .line 674
    #@2a2
    .line 675
    move-result-object v5

    #@2a3
    .line 676
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 677
    .line 678
    #@2a6
    .line 679
    move-result-object v0

    #@2a7
    .line 680
    invoke-virtual {v3, v4, v5, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_4

    .line 681
    .line 682
    #@2aa
    .line 683
    :cond_11
    :goto_11
    move-object/from16 v1, p0

    .line 684
    #@2ac
    .line 685
    move-object/from16 v5, p1

    .line 686
    #@2ae
    .line 687
    goto/16 :goto_3

    .line 688
    #@2b0
    .line 689
    :catch_4
    move-exception v0

    #@2b1
    .line 690
    goto :goto_12

    #@2b2
    .line 691
    :catch_5
    move-exception v0

    #@2b3
    .line 692
    move-object/from16 v2, p2

    .line 693
    #@2b5
    .line 694
    :goto_12
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 695
    .line 696
    #@2b8
    .line 697
    iget-object v1, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 698
    #@2ba
    .line 699
    const-string v2, "Error updating raw event. appId"

    .line 700
    #@2bc
    .line 701
    invoke-static {v7}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 702
    .line 703
    #@2bf
    .line 704
    move-result-object v3

    #@2c0
    .line 705
    invoke-virtual {v1, v2, v3, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 706
    .line 707
    #@2c3
    .line 708
    goto :goto_11

    #@2c4
    .line 709
    :cond_12
    invoke-virtual {v14}, Lax/bd/t;->a()Ljava/util/List;

    .line 710
    .line 711
    #@2c7
    .line 712
    move-result-object v0

    #@2c8
    .line 713
    move-object/from16 v1, p0

    .line 714
    #@2ca
    .line 715
    move-object/from16 v5, p1

    .line 716
    #@2cc
    .line 717
    goto/16 :goto_2

    .line 718
    #@2ce
    .line 719
    :cond_13
    return-void
.end method

.method public final D(Ljava/lang/String;)Lax/bd/l4;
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
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 12
    .line 13
    #@d
    .line 14
    filled-new-array {p1}, [Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p1

    #@11
    .line 18
    const-string v1, "select consent_state, consent_source from consent_settings where app_id=? limit 1;"

    .line 19
    #@13
    .line 20
    const/4 v2, 0x0

    #@14
    .line 21
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v3

    #@18
    .line 25
    invoke-virtual {v3, v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@1c
    .line 29
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v1

    #@20
    .line 33
    if-nez v1, :cond_0

    .line 34
    #@22
    .line 35
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 36
    #@24
    .line 37
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 41
    #@29
    .line 42
    const-string v3, "No data found"

    .line 43
    #@2b
    .line 44
    invoke-virtual {v1, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    #@2e
    .line 47
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 48
    .line 49
    #@31
    .line 50
    goto :goto_3

    #@32
    .line 51
    :catchall_0
    move-exception v0

    #@33
    .line 52
    goto :goto_1

    #@34
    .line 53
    :catch_0
    move-exception v1

    #@35
    .line 54
    goto :goto_2

    #@36
    .line 55
    :cond_0
    const/4 v1, 0x0

    #@37
    .line 56
    :try_start_2
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v1

    #@3b
    .line 60
    const/4 v3, 0x1

    #@3c
    .line 61
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v3

    #@40
    .line 65
    invoke-static {v3, v1}, Lax/bd/l4;->c(ILjava/lang/String;)Lax/bd/l4;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v2
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@44
    .line 69
    goto :goto_0

    #@45
    .line 70
    :goto_1
    move-object v2, p1

    #@46
    .line 71
    goto :goto_4

    #@47
    .line 72
    :catchall_1
    move-exception p1

    #@48
    .line 73
    move-object v0, p1

    #@49
    .line 74
    goto :goto_4

    #@4a
    .line 75
    :catch_1
    move-exception p1

    #@4b
    .line 76
    move-object v1, p1

    #@4c
    .line 77
    move-object p1, v2

    #@4d
    .line 78
    :goto_2
    :try_start_3
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 79
    #@4f
    .line 80
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 81
    .line 82
    #@52
    .line 83
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 84
    #@54
    .line 85
    const-string v3, "Error querying database."

    .line 86
    #@56
    .line 87
    invoke-virtual {v0, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 88
    .line 89
    #@59
    .line 90
    if-eqz p1, :cond_1

    .line 91
    #@5b
    .line 92
    goto :goto_0

    #@5c
    .line 93
    :cond_1
    :goto_3
    if-nez v2, :cond_2

    .line 94
    #@5e
    .line 95
    sget-object p1, Lax/bd/l4;->c:Lax/bd/l4;

    .line 96
    #@60
    .line 97
    return-object p1

    #@61
    .line 98
    :cond_2
    return-object v2

    #@62
    .line 99
    :goto_4
    if-eqz v2, :cond_3

    .line 100
    #@64
    .line 101
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 102
    .line 103
    #@67
    .line 104
    :cond_3
    throw v0
.end method

.method public final E(Ljava/lang/String;[Ljava/lang/String;)J
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :try_start_0
    invoke-virtual {v0, p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p2

    #@d
    .line 14
    if-eqz p2, :cond_0

    .line 15
    #@f
    .line 16
    const/4 p2, 0x0

    #@10
    .line 17
    invoke-interface {v1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@14
    .line 21
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    .line 23
    #@17
    .line 24
    return-wide p1

    #@18
    .line 25
    :cond_0
    :try_start_1
    new-instance p2, Landroid/database/sqlite/SQLiteException;

    .line 26
    #@1a
    .line 27
    const-string v0, "Database returned empty set"

    .line 28
    #@1c
    .line 29
    invoke-direct {p2, v0}, Landroid/database/sqlite/SQLiteException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    throw p2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@20
    .line 33
    :catchall_0
    move-exception p1

    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :catch_0
    move-exception p2

    #@23
    .line 36
    :try_start_2
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 37
    #@25
    .line 38
    check-cast v0, Lax/bd/d3;

    .line 39
    #@27
    .line 40
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 41
    #@29
    .line 42
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 43
    .line 44
    #@2c
    .line 45
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 46
    #@2e
    .line 47
    const-string v2, "Database error"

    .line 48
    #@30
    .line 49
    invoke-virtual {v0, v2, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    #@33
    .line 52
    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@34
    .line 53
    :goto_0
    if-eqz v1, :cond_1

    .line 54
    #@36
    .line 55
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 56
    .line 57
    #@39
    .line 58
    :cond_1
    throw p1
.end method

.method public final F(Ljava/lang/String;[Ljava/lang/String;J)J
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :try_start_0
    invoke-virtual {v0, p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p2

    #@d
    .line 14
    if-eqz p2, :cond_0

    .line 15
    #@f
    .line 16
    const/4 p2, 0x0

    #@10
    .line 17
    invoke-interface {v1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide p3
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@14
    .line 21
    :cond_0
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    .line 23
    #@17
    .line 24
    return-wide p3

    #@18
    .line 25
    :catchall_0
    move-exception p1

    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :catch_0
    move-exception p2

    #@1b
    .line 28
    :try_start_1
    iget-object p3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    check-cast p3, Lax/bd/d3;

    .line 31
    #@1f
    .line 32
    iget-object p3, p3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 33
    #@21
    .line 34
    invoke-static {p3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 35
    .line 36
    #@24
    .line 37
    iget-object p3, p3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 38
    #@26
    .line 39
    const-string p4, "Database error"

    .line 40
    #@28
    .line 41
    invoke-virtual {p3, p4, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    #@2b
    .line 44
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@2c
    .line 45
    :goto_0
    if-eqz v1, :cond_1

    .line 46
    #@2e
    .line 47
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 48
    .line 49
    #@31
    .line 50
    :cond_1
    throw p1
.end method

.method public final G(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :try_start_0
    invoke-virtual {v0, p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p2

    #@d
    .line 14
    if-eqz p2, :cond_0

    .line 15
    #@f
    .line 16
    const/4 p2, 0x0

    #@10
    .line 17
    invoke-interface {v1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@14
    .line 21
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    .line 23
    #@17
    .line 24
    return-object p1

    #@18
    .line 25
    :cond_0
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 26
    .line 27
    #@1b
    .line 28
    const-string p1, ""

    .line 29
    #@1d
    .line 30
    return-object p1

    #@1e
    .line 31
    :catchall_0
    move-exception p1

    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :catch_0
    move-exception p2

    #@21
    .line 34
    :try_start_1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 35
    #@23
    .line 36
    check-cast v0, Lax/bd/d3;

    .line 37
    #@25
    .line 38
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 39
    #@27
    .line 40
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 44
    #@2c
    .line 45
    const-string v2, "Database error"

    .line 46
    #@2e
    .line 47
    invoke-virtual {v0, v2, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    #@31
    .line 50
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@32
    .line 51
    :goto_0
    if-eqz v1, :cond_1

    .line 52
    #@34
    .line 53
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 54
    .line 55
    #@37
    .line 56
    :cond_1
    throw p1
.end method

.method public final H(Landroid/content/ContentValues;)V
    .locals 9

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
    const-string v1, "app_id = ?"

    .line 6
    #@6
    .line 7
    const-string v2, "app_id"

    .line 8
    #@8
    .line 9
    const-string v3, "consent_settings"

    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v4

    #@e
    .line 15
    invoke-virtual {p1, v2}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v5

    #@12
    .line 19
    if-nez v5, :cond_0

    .line 20
    #@14
    .line 21
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 22
    #@16
    .line 23
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object p1, p1, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 27
    #@1b
    .line 28
    const-string v1, "Value of the primary key is not set."

    .line 29
    #@1d
    .line 30
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v4

    #@21
    .line 34
    invoke-virtual {p1, v4, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    #@24
    .line 37
    return-void

    #@25
    .line 38
    :catch_0
    move-exception p1

    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 41
    #@29
    .line 42
    const/16 v7, 0xa

    .line 43
    #@2b
    .line 44
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 45
    .line 46
    #@2e
    .line 47
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    #@31
    .line 50
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v1

    #@35
    .line 54
    filled-new-array {v5}, [Ljava/lang/String;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v5

    #@39
    .line 58
    invoke-virtual {v4, v3, p1, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 59
    .line 60
    #@3c
    .line 61
    move-result v1

    #@3d
    .line 62
    int-to-long v5, v1

    #@3e
    .line 63
    const-wide/16 v7, 0x0

    .line 64
    #@40
    .line 65
    cmp-long v1, v5, v7

    .line 66
    #@42
    .line 67
    if-nez v1, :cond_1

    .line 68
    #@44
    .line 69
    const/4 v1, 0x0

    #@45
    .line 70
    const/4 v5, 0x5

    #@46
    .line 71
    invoke-virtual {v4, v3, v1, p1, v5}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 72
    .line 73
    #@49
    .line 74
    move-result-wide v4

    #@4a
    .line 75
    const-wide/16 v6, -0x1

    .line 76
    #@4c
    .line 77
    cmp-long p1, v4, v6

    .line 78
    #@4e
    .line 79
    if-nez p1, :cond_1

    .line 80
    #@50
    .line 81
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 82
    #@52
    .line 83
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 84
    .line 85
    #@55
    .line 86
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 87
    #@57
    .line 88
    const-string v1, "Failed to insert/update table (got -1). key"

    .line 89
    #@59
    .line 90
    invoke-static {v3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v4

    #@5d
    .line 94
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v5

    #@61
    .line 98
    invoke-virtual {p1, v1, v4, v5}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    #@64
    .line 101
    :cond_1
    return-void

    #@65
    .line 102
    :goto_0
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 103
    #@67
    .line 104
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 105
    .line 106
    #@6a
    .line 107
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 108
    #@6c
    .line 109
    invoke-static {v3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v1

    #@70
    .line 113
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 114
    .line 115
    #@73
    .line 116
    move-result-object v2

    #@74
    .line 117
    const-string v3, "Error storing into table. key"

    .line 118
    #@76
    .line 119
    invoke-virtual {v0, v3, v1, v2, p1}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    #@79
    .line 122
    return-void
.end method

.method public final I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;
    .locals 30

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
    move-object v2, v0

    #@5
    .line 6
    check-cast v2, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    invoke-static/range {p2 .. p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static/range {p3 .. p3}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {v1}, Lax/bd/n8;->j()V

    .line 18
    .line 19
    #@13
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    #@15
    .line 22
    const-string v10, "last_exempt_from_sampling"

    .line 23
    #@17
    .line 24
    const-string v11, "current_session_count"

    .line 25
    #@19
    .line 26
    const-string v3, "lifetime_count"

    .line 27
    #@1b
    .line 28
    const-string v4, "current_bundle_count"

    .line 29
    #@1d
    .line 30
    const-string v5, "last_fire_timestamp"

    .line 31
    #@1f
    .line 32
    const-string v6, "last_bundled_timestamp"

    .line 33
    #@21
    .line 34
    const-string v7, "last_bundled_day"

    .line 35
    #@23
    .line 36
    const-string v8, "last_sampled_complex_event_id"

    .line 37
    #@25
    .line 38
    const-string v9, "last_sampling_rate"

    .line 39
    #@27
    .line 40
    filled-new-array/range {v3 .. v11}, [Ljava/lang/String;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v3

    #@2b
    .line 44
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v3

    #@2f
    .line 48
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 49
    .line 50
    #@32
    .line 51
    const/4 v3, 0x0

    #@33
    .line 52
    :try_start_0
    invoke-virtual {v1}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v4

    #@37
    .line 56
    const/4 v12, 0x0

    #@38
    .line 57
    new-array v5, v12, [Ljava/lang/String;

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v0

    #@3e
    .line 63
    move-object v6, v0

    #@3f
    .line 64
    check-cast v6, [Ljava/lang/String;

    .line 65
    #@41
    .line 66
    const-string v7, "app_id=? and name=?"

    .line 67
    #@43
    .line 68
    filled-new-array/range {p2 .. p3}, [Ljava/lang/String;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v8

    #@47
    .line 72
    const/4 v10, 0x0

    #@48
    .line 73
    const/4 v11, 0x0

    #@49
    .line 74
    const/4 v9, 0x0

    #@4a
    .line 75
    move-object/from16 v5, p1

    .line 76
    #@4c
    .line 77
    invoke-virtual/range {v4 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v4
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@50
    .line 81
    :try_start_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 82
    .line 83
    #@53
    .line 84
    move-result v0

    #@54
    .line 85
    if-nez v0, :cond_0

    .line 86
    #@56
    .line 87
    goto/16 :goto_a

    .line 88
    #@58
    .line 89
    :cond_0
    invoke-interface {v4, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 90
    .line 91
    #@5b
    .line 92
    move-result-wide v16

    #@5c
    .line 93
    const/4 v0, 0x1

    #@5d
    .line 94
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 95
    .line 96
    #@60
    .line 97
    move-result-wide v18

    #@61
    .line 98
    const/4 v5, 0x2

    #@62
    .line 99
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 100
    .line 101
    #@65
    .line 102
    move-result-wide v22

    #@66
    .line 103
    const/4 v5, 0x3

    #@67
    .line 104
    invoke-interface {v4, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 105
    .line 106
    #@6a
    .line 107
    move-result v6

    #@6b
    .line 108
    const-wide/16 v7, 0x0

    .line 109
    #@6d
    .line 110
    if-eqz v6, :cond_1

    .line 111
    #@6f
    .line 112
    move-wide/from16 v24, v7

    .line 113
    #@71
    .line 114
    goto :goto_0

    #@72
    .line 115
    :cond_1
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 116
    .line 117
    #@75
    .line 118
    move-result-wide v5

    #@76
    .line 119
    move-wide/from16 v24, v5

    .line 120
    #@78
    .line 121
    :goto_0
    const/4 v5, 0x4

    #@79
    .line 122
    invoke-interface {v4, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 123
    .line 124
    #@7c
    .line 125
    move-result v6

    #@7d
    .line 126
    if-eqz v6, :cond_2

    .line 127
    #@7f
    .line 128
    move-object/from16 v26, v3

    .line 129
    #@81
    .line 130
    goto :goto_1

    #@82
    .line 131
    :cond_2
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 132
    .line 133
    #@85
    .line 134
    move-result-wide v5

    #@86
    .line 135
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    #@89
    .line 138
    move-result-object v5

    #@8a
    .line 139
    move-object/from16 v26, v5

    .line 140
    #@8c
    .line 141
    :goto_1
    const/4 v5, 0x5

    #@8d
    .line 142
    invoke-interface {v4, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 143
    .line 144
    #@90
    .line 145
    move-result v6

    #@91
    .line 146
    if-eqz v6, :cond_3

    .line 147
    #@93
    .line 148
    move-object/from16 v27, v3

    .line 149
    #@95
    .line 150
    goto :goto_2

    #@96
    .line 151
    :cond_3
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 152
    .line 153
    #@99
    .line 154
    move-result-wide v5

    #@9a
    .line 155
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 156
    .line 157
    #@9d
    .line 158
    move-result-object v5

    #@9e
    .line 159
    move-object/from16 v27, v5

    .line 160
    #@a0
    .line 161
    :goto_2
    const/4 v5, 0x6

    #@a1
    .line 162
    invoke-interface {v4, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 163
    .line 164
    #@a4
    .line 165
    move-result v6

    #@a5
    .line 166
    if-eqz v6, :cond_4

    .line 167
    #@a7
    .line 168
    move-object/from16 v28, v3

    .line 169
    #@a9
    .line 170
    goto :goto_3

    #@aa
    .line 171
    :cond_4
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-wide v5

    #@ae
    .line 175
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object v5

    #@b2
    .line 179
    move-object/from16 v28, v5

    .line 180
    #@b4
    .line 181
    :goto_3
    const/4 v5, 0x7

    #@b5
    .line 182
    invoke-interface {v4, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 183
    .line 184
    #@b8
    .line 185
    move-result v6

    #@b9
    .line 186
    if-nez v6, :cond_6

    .line 187
    #@bb
    .line 188
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 189
    .line 190
    #@be
    .line 191
    move-result-wide v5

    #@bf
    .line 192
    const-wide/16 v9, 0x1

    .line 193
    #@c1
    .line 194
    cmp-long v11, v5, v9

    .line 195
    #@c3
    .line 196
    if-nez v11, :cond_5

    .line 197
    #@c5
    .line 198
    const/4 v12, 0x1

    #@c6
    .line 199
    :cond_5
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 200
    .line 201
    #@c9
    .line 202
    move-result-object v0

    #@ca
    .line 203
    move-object/from16 v29, v0

    .line 204
    #@cc
    .line 205
    goto :goto_4

    #@cd
    .line 206
    :catchall_0
    move-exception v0

    #@ce
    .line 207
    goto :goto_8

    #@cf
    .line 208
    :cond_6
    move-object/from16 v29, v3

    .line 209
    #@d1
    .line 210
    :goto_4
    const/16 v0, 0x8

    .line 211
    #@d3
    .line 212
    invoke-interface {v4, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 213
    .line 214
    #@d6
    .line 215
    move-result v5

    #@d7
    .line 216
    if-eqz v5, :cond_7

    .line 217
    #@d9
    .line 218
    :goto_5
    move-wide/from16 v20, v7

    .line 219
    #@db
    .line 220
    goto :goto_6

    #@dc
    .line 221
    :cond_7
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 222
    .line 223
    #@df
    .line 224
    move-result-wide v7

    #@e0
    .line 225
    goto :goto_5

    #@e1
    .line 226
    :goto_6
    new-instance v13, Lax/bd/d0;

    .line 227
    #@e3
    .line 228
    move-object/from16 v14, p2

    .line 229
    #@e5
    .line 230
    move-object/from16 v15, p3

    .line 231
    #@e7
    .line 232
    invoke-direct/range {v13 .. v29}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 233
    .line 234
    #@ea
    .line 235
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 236
    .line 237
    #@ed
    .line 238
    move-result v0

    #@ee
    .line 239
    if-eqz v0, :cond_8

    .line 240
    #@f0
    .line 241
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 242
    #@f2
    .line 243
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 244
    .line 245
    #@f5
    .line 246
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 247
    #@f7
    .line 248
    const-string v5, "Got multiple records for event aggregates, expected one. appId"

    .line 249
    #@f9
    .line 250
    invoke-static/range {p2 .. p2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 251
    .line 252
    #@fc
    .line 253
    move-result-object v6

    #@fd
    .line 254
    invoke-virtual {v0, v6, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 255
    .line 256
    #@100
    .line 257
    goto :goto_7

    #@101
    .line 258
    :catch_0
    move-exception v0

    #@102
    .line 259
    goto :goto_9

    #@103
    .line 260
    :cond_8
    :goto_7
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 261
    .line 262
    #@106
    .line 263
    return-object v13

    #@107
    .line 264
    :goto_8
    move-object v3, v4

    #@108
    .line 265
    goto :goto_b

    #@109
    .line 266
    :catchall_1
    move-exception v0

    #@10a
    .line 267
    goto :goto_b

    #@10b
    .line 268
    :catch_1
    move-exception v0

    #@10c
    .line 269
    move-object v4, v3

    #@10d
    .line 270
    :goto_9
    :try_start_2
    iget-object v5, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 271
    #@10f
    .line 272
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 273
    .line 274
    #@112
    .line 275
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 276
    #@114
    .line 277
    const-string v6, "Error querying events. appId"

    .line 278
    #@116
    .line 279
    invoke-static/range {p2 .. p2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 280
    .line 281
    #@119
    .line 282
    move-result-object v7

    #@11a
    .line 283
    iget-object v2, v2, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 284
    #@11c
    .line 285
    move-object/from16 v15, p3

    .line 286
    #@11e
    .line 287
    invoke-virtual {v2, v15}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    #@121
    .line 290
    move-result-object v2

    #@122
    .line 291
    invoke-virtual {v5, v6, v7, v2, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 292
    .line 293
    #@125
    .line 294
    :goto_a
    if-eqz v4, :cond_9

    .line 295
    #@127
    .line 296
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 297
    .line 298
    #@12a
    .line 299
    :cond_9
    return-object v3

    #@12b
    .line 300
    :goto_b
    if-eqz v3, :cond_a

    .line 301
    #@12d
    .line 302
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 303
    .line 304
    #@130
    .line 305
    :cond_a
    throw v0
.end method

.method public final J(Ljava/lang/String;Lax/bd/d0;)V
    .locals 6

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
    invoke-static {p2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 12
    .line 13
    #@d
    .line 14
    new-instance v1, Landroid/content/ContentValues;

    .line 15
    #@f
    .line 16
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 17
    .line 18
    #@12
    .line 19
    iget-object v2, p2, Lax/bd/d0;->a:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    const-string v3, "app_id"

    .line 22
    #@16
    .line 23
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    #@19
    .line 26
    const-string v3, "name"

    .line 27
    #@1b
    .line 28
    iget-object v4, p2, Lax/bd/d0;->b:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v1, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    iget-wide v3, p2, Lax/bd/d0;->c:J

    .line 34
    #@22
    .line 35
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v3

    #@26
    .line 39
    const-string v4, "lifetime_count"

    .line 40
    #@28
    .line 41
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 42
    .line 43
    #@2b
    .line 44
    iget-wide v3, p2, Lax/bd/d0;->d:J

    .line 45
    #@2d
    .line 46
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v3

    #@31
    .line 50
    const-string v4, "current_bundle_count"

    .line 51
    #@33
    .line 52
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 53
    .line 54
    #@36
    .line 55
    iget-wide v3, p2, Lax/bd/d0;->f:J

    .line 56
    #@38
    .line 57
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v3

    #@3c
    .line 61
    const-string v4, "last_fire_timestamp"

    .line 62
    #@3e
    .line 63
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 64
    .line 65
    #@41
    .line 66
    iget-wide v3, p2, Lax/bd/d0;->g:J

    .line 67
    #@43
    .line 68
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v3

    #@47
    .line 72
    const-string v4, "last_bundled_timestamp"

    .line 73
    #@49
    .line 74
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 75
    .line 76
    #@4c
    .line 77
    const-string v3, "last_bundled_day"

    .line 78
    #@4e
    .line 79
    iget-object v4, p2, Lax/bd/d0;->h:Ljava/lang/Long;

    .line 80
    #@50
    .line 81
    invoke-virtual {v1, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 82
    .line 83
    #@53
    .line 84
    const-string v3, "last_sampled_complex_event_id"

    .line 85
    #@55
    .line 86
    iget-object v4, p2, Lax/bd/d0;->i:Ljava/lang/Long;

    .line 87
    #@57
    .line 88
    invoke-virtual {v1, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 89
    .line 90
    #@5a
    .line 91
    const-string v3, "last_sampling_rate"

    .line 92
    #@5c
    .line 93
    iget-object v4, p2, Lax/bd/d0;->j:Ljava/lang/Long;

    .line 94
    #@5e
    .line 95
    invoke-virtual {v1, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 96
    .line 97
    #@61
    .line 98
    iget-wide v3, p2, Lax/bd/d0;->e:J

    .line 99
    #@63
    .line 100
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v3

    #@67
    .line 104
    const-string v4, "current_session_count"

    .line 105
    #@69
    .line 106
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 107
    .line 108
    #@6c
    .line 109
    iget-object p2, p2, Lax/bd/d0;->k:Ljava/lang/Boolean;

    .line 110
    #@6e
    .line 111
    const/4 v3, 0x0

    #@6f
    .line 112
    if-eqz p2, :cond_0

    .line 113
    #@71
    .line 114
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 115
    .line 116
    #@74
    .line 117
    move-result p2

    #@75
    .line 118
    if-eqz p2, :cond_0

    .line 119
    #@77
    .line 120
    const-wide/16 v4, 0x1

    .line 121
    #@79
    .line 122
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object p2

    #@7d
    .line 126
    goto :goto_0

    #@7e
    .line 127
    :cond_0
    move-object p2, v3

    #@7f
    .line 128
    :goto_0
    const-string v4, "last_exempt_from_sampling"

    .line 129
    #@81
    .line 130
    invoke-virtual {v1, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 131
    .line 132
    #@84
    .line 133
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object p2

    #@88
    .line 137
    const/4 v4, 0x5

    #@89
    .line 138
    invoke-virtual {p2, p1, v3, v1, v4}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-wide p1

    #@8d
    .line 142
    const-wide/16 v3, -0x1

    .line 143
    #@8f
    .line 144
    cmp-long v1, p1, v3

    .line 145
    #@91
    .line 146
    if-nez v1, :cond_1

    .line 147
    #@93
    .line 148
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 149
    #@95
    .line 150
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 151
    .line 152
    #@98
    .line 153
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 154
    #@9a
    .line 155
    const-string p2, "Failed to insert/update event aggregates (got -1). appId"

    .line 156
    #@9c
    .line 157
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 158
    .line 159
    #@9f
    .line 160
    move-result-object v1

    #@a0
    .line 161
    invoke-virtual {p1, v1, p2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    .line 163
    #@a3
    .line 164
    return-void

    #@a4
    .line 165
    :catch_0
    move-exception p1

    #@a5
    .line 166
    goto :goto_1

    #@a6
    .line 167
    :cond_1
    return-void

    #@a7
    .line 168
    :goto_1
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 169
    #@a9
    .line 170
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 171
    .line 172
    #@ac
    .line 173
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 174
    #@ae
    .line 175
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object v0

    #@b2
    .line 179
    const-string v1, "Error storing event aggregates. appId"

    .line 180
    #@b4
    .line 181
    invoke-virtual {p2, v1, v0, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    #@b7
    .line 184
    return-void
.end method

.method public final K(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    #@0
    .line 1
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 8
    .line 9
    #@9
    .line 10
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    const-string v1, "app_id=?"

    .line 15
    #@f
    .line 16
    filled-new-array {p2}, [Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v2

    #@13
    .line 20
    invoke-virtual {v0, p1, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :catch_0
    move-exception p1

    #@18
    .line 25
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    check-cast v0, Lax/bd/d3;

    .line 28
    #@1c
    .line 29
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 30
    #@1e
    .line 31
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 35
    #@23
    .line 36
    invoke-static {p2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p2

    #@27
    .line 40
    const-string v1, "Error deleting snapshot. appId"

    .line 41
    #@29
    .line 42
    invoke-virtual {v0, v1, p2, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    #@2c
    .line 45
    return-void
.end method

.method public final L(Ljava/lang/String;J[BLjava/lang/String;Ljava/lang/String;IIJJJ)Lax/bd/d9;
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p6

    .line 2
    #@2
    .line 3
    move/from16 v13, p8

    .line 4
    #@4
    .line 5
    move-object/from16 v14, p0

    .line 6
    #@6
    .line 7
    iget-object v1, v14, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    move-object v15, v1

    #@9
    .line 10
    check-cast v15, Lax/bd/d3;

    .line 11
    #@b
    .line 12
    invoke-static/range {p5 .. p5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    const/16 v16, 0x0

    .line 17
    #@11
    .line 18
    if-eqz v1, :cond_0

    .line 19
    #@13
    .line 20
    iget-object v0, v15, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v1, "Upload uri is null or empty. Destination is unknown. Dropping batch. "

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-object v16

    #@20
    .line 33
    :cond_0
    :try_start_0
    invoke-static {}, Lax/xc/s5;->x()Lax/xc/q5;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v1

    #@24
    .line 37
    move-object/from16 v2, p4

    .line 38
    #@26
    .line 39
    invoke-static {v1, v2}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v1

    #@2a
    .line 43
    check-cast v1, Lax/xc/q5;

    .line 44
    #@2c
    .line 45
    invoke-static {}, Lax/bd/i6;->values()[Lax/bd/i6;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v2

    #@30
    .line 49
    array-length v3, v2

    #@31
    .line 50
    const/4 v4, 0x0

    #@32
    .line 51
    const/4 v5, 0x0

    #@33
    .line 52
    :goto_0
    if-ge v5, v3, :cond_2

    .line 53
    #@35
    .line 54
    aget-object v6, v2, v5

    .line 55
    #@37
    .line 56
    iget-byte v7, v6, Lax/bd/i6;->q:B

    .line 57
    #@39
    .line 58
    move/from16 v8, p7

    .line 59
    #@3b
    .line 60
    if-ne v7, v8, :cond_1

    .line 61
    #@3d
    .line 62
    goto :goto_1

    #@3e
    .line 63
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 64
    #@40
    .line 65
    goto :goto_0

    #@41
    .line 66
    :cond_2
    sget-object v6, Lax/bd/i6;->p0:Lax/bd/i6;

    .line 67
    #@43
    .line 68
    :goto_1
    sget-object v2, Lax/bd/i6;->Y:Lax/bd/i6;

    .line 69
    #@45
    .line 70
    if-eq v6, v2, :cond_4

    .line 71
    #@47
    .line 72
    sget-object v2, Lax/bd/i6;->o0:Lax/bd/i6;

    .line 73
    #@49
    .line 74
    if-eq v6, v2, :cond_4

    .line 75
    #@4b
    .line 76
    if-lez v13, :cond_4

    .line 77
    #@4d
    .line 78
    new-instance v2, Ljava/util/ArrayList;

    .line 79
    #@4f
    .line 80
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 81
    .line 82
    #@52
    .line 83
    iget-object v3, v1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 84
    #@54
    .line 85
    check-cast v3, Lax/xc/s5;

    .line 86
    #@56
    .line 87
    invoke-virtual {v3}, Lax/xc/s5;->q()Ljava/util/List;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v3

    #@5a
    .line 91
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v3

    #@5e
    .line 95
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v3

    #@62
    .line 99
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    #@65
    .line 102
    move-result v5

    #@66
    .line 103
    if-eqz v5, :cond_3

    .line 104
    #@68
    .line 105
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v5

    #@6c
    .line 109
    check-cast v5, Lax/xc/u5;

    .line 110
    #@6e
    .line 111
    invoke-virtual {v5}, Lax/xc/g9;->k()Lax/xc/c9;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v5

    #@72
    .line 115
    check-cast v5, Lax/xc/t5;

    .line 116
    #@74
    .line 117
    invoke-virtual {v5}, Lax/xc/c9;->g()V

    .line 118
    .line 119
    #@77
    .line 120
    iget-object v7, v5, Lax/xc/c9;->X:Lax/xc/g9;

    .line 121
    #@79
    .line 122
    check-cast v7, Lax/xc/u5;

    .line 123
    #@7b
    .line 124
    invoke-virtual {v7, v13}, Lax/xc/u5;->U0(I)V

    .line 125
    .line 126
    #@7e
    .line 127
    invoke-virtual {v5}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object v5

    #@82
    .line 131
    check-cast v5, Lax/xc/u5;

    .line 132
    #@84
    .line 133
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    #@87
    .line 136
    goto :goto_2

    #@88
    .line 137
    :catch_0
    move-exception v0

    #@89
    .line 138
    goto :goto_5

    #@8a
    .line 139
    :cond_3
    invoke-virtual {v1}, Lax/xc/c9;->g()V

    .line 140
    .line 141
    #@8d
    .line 142
    iget-object v3, v1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 143
    #@8f
    .line 144
    check-cast v3, Lax/xc/s5;

    .line 145
    #@91
    .line 146
    invoke-virtual {v3}, Lax/xc/s5;->C()V

    .line 147
    .line 148
    #@94
    .line 149
    invoke-virtual {v1}, Lax/xc/c9;->g()V

    .line 150
    .line 151
    #@97
    .line 152
    iget-object v3, v1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 153
    #@99
    .line 154
    check-cast v3, Lax/xc/s5;

    .line 155
    #@9b
    .line 156
    invoke-virtual {v3, v2}, Lax/xc/s5;->B(Ljava/util/ArrayList;)V

    .line 157
    .line 158
    #@9e
    .line 159
    :cond_4
    new-instance v5, Ljava/util/HashMap;

    .line 160
    #@a0
    .line 161
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 162
    .line 163
    #@a3
    .line 164
    if-eqz v0, :cond_7

    .line 165
    #@a5
    .line 166
    const-string v2, "\r\n"

    .line 167
    #@a7
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 169
    .line 170
    #@aa
    .line 171
    move-result-object v0

    #@ab
    .line 172
    array-length v2, v0

    #@ac
    .line 173
    const/4 v3, 0x0

    #@ad
    .line 174
    :goto_3
    if-ge v3, v2, :cond_7

    .line 175
    #@af
    .line 176
    aget-object v7, v0, v3

    .line 177
    #@b1
    .line 178
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 179
    .line 180
    #@b4
    .line 181
    move-result v8

    #@b5
    .line 182
    if-eqz v8, :cond_5

    .line 183
    #@b7
    .line 184
    goto :goto_4

    #@b8
    .line 185
    :cond_5
    const-string v8, "="

    .line 186
    #@ba
    .line 187
    const/4 v9, 0x2

    #@bb
    .line 188
    invoke-virtual {v7, v8, v9}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object v8

    #@bf
    .line 192
    array-length v10, v8

    #@c0
    .line 193
    if-eq v10, v9, :cond_6

    .line 194
    #@c2
    .line 195
    iget-object v0, v15, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 196
    #@c4
    .line 197
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 198
    .line 199
    #@c7
    .line 200
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 201
    #@c9
    .line 202
    const-string v2, "Invalid upload header: "

    .line 203
    #@cb
    .line 204
    invoke-virtual {v0, v7, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    #@ce
    .line 207
    goto :goto_4

    #@cf
    .line 208
    :cond_6
    aget-object v7, v8, v4

    .line 209
    #@d1
    .line 210
    const/4 v9, 0x1

    #@d2
    .line 211
    aget-object v8, v8, v9

    .line 212
    #@d4
    .line 213
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    #@d7
    .line 216
    add-int/lit8 v3, v3, 0x1

    .line 217
    #@d9
    .line 218
    goto :goto_3

    #@da
    .line 219
    :cond_7
    :goto_4
    invoke-virtual {v1}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 220
    .line 221
    #@dd
    .line 222
    move-result-object v0

    #@de
    .line 223
    move-object v3, v0

    #@df
    .line 224
    check-cast v3, Lax/xc/s5;

    .line 225
    #@e1
    .line 226
    new-instance v0, Lax/bd/d9;

    .line 227
    #@e3
    .line 228
    move-wide/from16 v1, p2

    .line 229
    #@e5
    .line 230
    move-object/from16 v4, p5

    .line 231
    #@e7
    .line 232
    move-wide/from16 v7, p9

    .line 233
    #@e9
    .line 234
    move-wide/from16 v9, p11

    .line 235
    #@eb
    .line 236
    move-wide/from16 v11, p13

    .line 237
    #@ed
    .line 238
    invoke-direct/range {v0 .. v13}, Lax/bd/d9;-><init>(JLax/xc/s5;Ljava/lang/String;Ljava/util/HashMap;Lax/bd/i6;JJJI)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 239
    .line 240
    #@f0
    .line 241
    return-object v0

    #@f1
    .line 242
    :goto_5
    iget-object v1, v15, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 243
    #@f3
    .line 244
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 245
    .line 246
    #@f6
    .line 247
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 248
    #@f8
    .line 249
    const-string v2, "Failed to queued MeasurementBatch from upload_queue. appId"

    .line 250
    #@fa
    .line 251
    move-object/from16 v3, p1

    .line 252
    #@fc
    .line 253
    invoke-virtual {v1, v2, v3, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    #@ff
    .line 256
    return-object v16
.end method

.method public final M()Ljava/lang/String;
    .locals 8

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
    iget-object v0, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    #@9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    #@c
    .line 13
    move-result-wide v0

    #@d
    .line 14
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 15
    #@f
    .line 16
    sget-object v2, Lax/bd/a1;->T:Lax/bd/z0;

    .line 17
    #@11
    .line 18
    const/4 v3, 0x0

    #@12
    .line 19
    invoke-virtual {v2, v3}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v2

    #@16
    .line 23
    check-cast v2, Ljava/lang/Long;

    .line 24
    #@18
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    #@1b
    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    #@1d
    .line 30
    const-string v5, "(upload_type = 1 AND ABS(creation_timestamp - "

    .line 31
    #@1f
    .line 32
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    #@25
    .line 38
    const-string v5, ") > "

    .line 39
    #@27
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    #@2d
    .line 46
    const-string v2, ")"

    .line 47
    #@2f
    .line 48
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v4

    #@36
    .line 55
    sget-object v6, Lax/bd/a1;->S:Lax/bd/z0;

    .line 56
    #@38
    .line 57
    invoke-virtual {v6, v3}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v3

    #@3c
    .line 61
    check-cast v3, Ljava/lang/Long;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 64
    .line 65
    #@41
    .line 66
    move-result-wide v6

    #@42
    .line 67
    const-string v3, "(upload_type != 1 AND ABS(creation_timestamp - "

    .line 68
    #@44
    .line 69
    invoke-static {v0, v1, v3, v5}, Lax/a5/i;->h(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v0

    #@48
    .line 73
    invoke-static {v0, v6, v7, v2}, Lax/ag/a0;->b(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v0

    #@4c
    .line 77
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    #@4f
    .line 80
    move-result v1

    #@50
    .line 81
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    #@53
    .line 84
    move-result v3

    #@54
    .line 85
    new-instance v5, Ljava/lang/StringBuilder;

    .line 86
    #@56
    .line 87
    add-int/lit8 v1, v1, 0x5

    .line 88
    #@58
    .line 89
    add-int/2addr v1, v3

    #@59
    .line 90
    add-int/lit8 v1, v1, 0x1

    .line 91
    #@5b
    .line 92
    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 93
    .line 94
    #@5e
    .line 95
    const-string v1, "("

    .line 96
    #@60
    .line 97
    const-string v3, " OR "

    .line 98
    #@62
    .line 99
    invoke-static {v5, v1, v4, v3, v0}, Lax/ag/a0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    #@65
    .line 102
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    #@68
    .line 105
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v0

    #@6c
    .line 109
    return-object v0
.end method

.method public final O(Ljava/lang/String;Lax/bd/c8;)V
    .locals 10

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v0, Lax/bd/d3;

    .line 13
    #@d
    .line 14
    iget-object v1, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 15
    #@f
    .line 16
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 17
    #@11
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    #@14
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    #@17
    .line 24
    move-result-wide v1

    #@18
    .line 25
    sget-object v3, Lax/bd/a1;->w0:Lax/bd/z0;

    .line 26
    #@1a
    .line 27
    const/4 v4, 0x0

    #@1b
    .line 28
    invoke-virtual {v3, v4}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v5

    #@1f
    .line 32
    check-cast v5, Ljava/lang/Long;

    .line 33
    #@21
    .line 34
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    #@24
    .line 37
    move-result-wide v5

    #@25
    .line 38
    sub-long v5, v1, v5

    .line 39
    #@27
    .line 40
    iget-wide v7, p2, Lax/bd/c8;->X:J

    .line 41
    #@29
    .line 42
    cmp-long v9, v7, v5

    .line 43
    #@2b
    .line 44
    if-ltz v9, :cond_0

    .line 45
    #@2d
    .line 46
    invoke-virtual {v3, v4}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v3

    #@31
    .line 50
    check-cast v3, Ljava/lang/Long;

    .line 51
    #@33
    .line 52
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    #@36
    .line 55
    move-result-wide v5

    #@37
    .line 56
    add-long/2addr v5, v1

    #@38
    .line 57
    cmp-long v3, v7, v5

    .line 58
    #@3a
    .line 59
    if-lez v3, :cond_1

    .line 60
    #@3c
    .line 61
    :cond_0
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 62
    .line 63
    #@3f
    .line 64
    iget-object v3, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 65
    #@41
    .line 66
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v5

    #@45
    .line 70
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v1

    #@49
    .line 74
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v2

    #@4d
    .line 78
    const-string v6, "Storing trigger URI outside of the max retention time span. appId, now, timestamp"

    .line 79
    #@4f
    .line 80
    invoke-virtual {v3, v6, v5, v1, v2}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    #@52
    .line 83
    :cond_1
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 84
    .line 85
    #@55
    .line 86
    iget-object v1, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 87
    #@57
    .line 88
    const-string v2, "Saving trigger URI"

    .line 89
    #@59
    .line 90
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 91
    .line 92
    #@5c
    .line 93
    new-instance v1, Landroid/content/ContentValues;

    .line 94
    #@5e
    .line 95
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 96
    .line 97
    #@61
    .line 98
    const-string v2, "app_id"

    .line 99
    #@63
    .line 100
    invoke-virtual {v1, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    #@66
    .line 103
    iget-object v2, p2, Lax/bd/c8;->q:Ljava/lang/String;

    .line 104
    #@68
    .line 105
    const-string v3, "trigger_uri"

    .line 106
    #@6a
    .line 107
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    #@6d
    .line 110
    iget p2, p2, Lax/bd/c8;->Y:I

    .line 111
    #@6f
    .line 112
    const-string v2, "source"

    .line 113
    #@71
    .line 114
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object p2

    #@75
    .line 118
    invoke-virtual {v1, v2, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 119
    .line 120
    #@78
    .line 121
    const-string p2, "timestamp_millis"

    .line 122
    #@7a
    .line 123
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v2

    #@7e
    .line 127
    invoke-virtual {v1, p2, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 128
    .line 129
    #@81
    .line 130
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 131
    .line 132
    #@84
    .line 133
    move-result-object p2

    #@85
    .line 134
    const-string v2, "trigger_uris"

    .line 135
    #@87
    .line 136
    invoke-virtual {p2, v2, v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-wide v1

    #@8b
    .line 140
    const-wide/16 v3, -0x1

    .line 141
    #@8d
    .line 142
    cmp-long p2, v1, v3

    .line 143
    #@8f
    .line 144
    if-nez p2, :cond_2

    .line 145
    #@91
    .line 146
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 147
    .line 148
    #@94
    .line 149
    iget-object p2, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 150
    #@96
    .line 151
    const-string v1, "Failed to insert trigger URI (got -1). appId"

    .line 152
    #@98
    .line 153
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object v2

    #@9c
    .line 157
    invoke-virtual {p2, v2, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    #@9f
    .line 160
    return-void

    #@a0
    .line 161
    :catch_0
    move-exception p2

    #@a1
    .line 162
    goto :goto_0

    #@a2
    .line 163
    :cond_2
    return-void

    #@a3
    .line 164
    :goto_0
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 165
    .line 166
    #@a6
    .line 167
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 168
    #@a8
    .line 169
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 170
    .line 171
    #@ab
    .line 172
    move-result-object p1

    #@ac
    .line 173
    const-string v1, "Error storing trigger URI. appId"

    .line 174
    #@ae
    .line 175
    invoke-virtual {v0, v1, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 176
    .line 177
    #@b1
    .line 178
    return-void
.end method

.method public final P(Ljava/lang/String;Lax/bd/l4;)V
    .locals 2

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 11
    .line 12
    #@c
    .line 13
    new-instance v0, Landroid/content/ContentValues;

    .line 14
    #@e
    .line 15
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 16
    .line 17
    #@11
    .line 18
    const-string v1, "app_id"

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    const-string p1, "consent_state"

    .line 24
    #@18
    .line 25
    invoke-virtual {p2}, Lax/bd/l4;->g()Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v1

    #@1c
    .line 29
    invoke-virtual {v0, p1, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget p1, p2, Lax/bd/l4;->b:I

    .line 33
    #@21
    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object p1

    #@25
    .line 38
    const-string p2, "consent_source"

    .line 39
    #@27
    .line 40
    invoke-virtual {v0, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {p0, v0}, Lax/bd/v;->H(Landroid/content/ContentValues;)V

    .line 44
    .line 45
    #@2d
    .line 46
    return-void
.end method

.method public final Q(Ljava/lang/String;Lax/bd/l4;)V
    .locals 2

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0, p1}, Lax/bd/v;->D(Ljava/lang/String;)Lax/bd/l4;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-virtual {p0, p1, v0}, Lax/bd/v;->P(Ljava/lang/String;Lax/bd/l4;)V

    .line 15
    .line 16
    #@10
    .line 17
    new-instance v0, Landroid/content/ContentValues;

    .line 18
    #@12
    .line 19
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 20
    .line 21
    #@15
    .line 22
    const-string v1, "app_id"

    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    const-string p1, "storage_consent_at_bundling"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2}, Lax/bd/l4;->g()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p2

    #@20
    .line 33
    invoke-virtual {v0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {p0, v0}, Lax/bd/v;->H(Landroid/content/ContentValues;)V

    .line 37
    .line 38
    #@26
    .line 39
    return-void
.end method

.method public final R(Ljava/lang/String;)Lax/bd/l4;
    .locals 1

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 8
    .line 9
    #@9
    .line 10
    filled-new-array {p1}, [Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p1

    #@d
    .line 14
    const-string v0, "select storage_consent_at_bundling from consent_settings where app_id=? limit 1;"

    .line 15
    #@f
    .line 16
    invoke-virtual {p0, v0, p1}, Lax/bd/v;->G(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p1

    #@13
    .line 20
    const/16 v0, 0x64

    .line 21
    #@15
    .line 22
    invoke-static {v0, p1}, Lax/bd/l4;->c(ILjava/lang/String;)Lax/bd/l4;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1

    #@19
    .line 26
    return-object p1
.end method

.method public final S(Ljava/lang/String;Lax/xc/k5;Ljava/lang/String;)Lax/bd/d0;
    .locals 23

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    const-string v1, "events"

    .line 4
    #@4
    .line 5
    invoke-virtual/range {p2 .. p2}, Lax/xc/k5;->t()Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v2

    #@8
    .line 9
    move-object/from16 v4, p1

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, v1, v4, v2}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v1

    #@e
    .line 15
    if-nez v1, :cond_0

    .line 16
    #@10
    .line 17
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast v1, Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 22
    #@16
    .line 23
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object v2, v2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 27
    #@1b
    .line 28
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v3

    #@1f
    .line 32
    iget-object v1, v1, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 33
    #@21
    .line 34
    move-object/from16 v5, p3

    .line 35
    #@23
    .line 36
    invoke-virtual {v1, v5}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v1

    #@27
    .line 40
    const-string v5, "Event aggregate wasn\'t created during raw event logging. appId, event"

    .line 41
    #@29
    .line 42
    invoke-virtual {v2, v5, v3, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    #@2c
    .line 45
    new-instance v3, Lax/bd/d0;

    .line 46
    #@2e
    .line 47
    invoke-virtual/range {p2 .. p2}, Lax/xc/k5;->t()Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v5

    #@32
    .line 51
    invoke-virtual/range {p2 .. p2}, Lax/xc/k5;->v()J

    .line 52
    .line 53
    #@35
    .line 54
    move-result-wide v12

    #@36
    .line 55
    const/16 v18, 0x0

    .line 56
    #@38
    .line 57
    const/16 v19, 0x0

    .line 58
    #@3a
    .line 59
    const-wide/16 v6, 0x1

    .line 60
    #@3c
    .line 61
    const-wide/16 v8, 0x1

    .line 62
    #@3e
    .line 63
    const-wide/16 v10, 0x1

    .line 64
    #@40
    .line 65
    const-wide/16 v14, 0x0

    .line 66
    #@42
    .line 67
    const/16 v16, 0x0

    .line 68
    #@44
    .line 69
    const/16 v17, 0x0

    .line 70
    #@46
    .line 71
    invoke-direct/range {v3 .. v19}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 72
    .line 73
    #@49
    .line 74
    return-object v3

    #@4a
    .line 75
    :cond_0
    iget-wide v2, v1, Lax/bd/d0;->e:J

    .line 76
    #@4c
    .line 77
    const-wide/16 v4, 0x1

    .line 78
    #@4e
    .line 79
    add-long v13, v2, v4

    .line 80
    #@50
    .line 81
    iget-wide v2, v1, Lax/bd/d0;->d:J

    .line 82
    #@52
    .line 83
    add-long v11, v2, v4

    .line 84
    #@54
    .line 85
    iget-wide v2, v1, Lax/bd/d0;->c:J

    .line 86
    #@56
    .line 87
    add-long v9, v2, v4

    .line 88
    #@58
    .line 89
    new-instance v6, Lax/bd/d0;

    .line 90
    #@5a
    .line 91
    iget-object v7, v1, Lax/bd/d0;->a:Ljava/lang/String;

    .line 92
    #@5c
    .line 93
    iget-object v8, v1, Lax/bd/d0;->b:Ljava/lang/String;

    .line 94
    #@5e
    .line 95
    iget-wide v2, v1, Lax/bd/d0;->f:J

    .line 96
    #@60
    .line 97
    iget-wide v4, v1, Lax/bd/d0;->g:J

    .line 98
    #@62
    .line 99
    iget-object v15, v1, Lax/bd/d0;->h:Ljava/lang/Long;

    .line 100
    #@64
    .line 101
    iget-object v0, v1, Lax/bd/d0;->i:Ljava/lang/Long;

    .line 102
    #@66
    .line 103
    move-object/from16 v20, v0

    .line 104
    #@68
    .line 105
    iget-object v0, v1, Lax/bd/d0;->j:Ljava/lang/Long;

    .line 106
    #@6a
    .line 107
    iget-object v1, v1, Lax/bd/d0;->k:Ljava/lang/Boolean;

    .line 108
    #@6c
    .line 109
    move-object/from16 v21, v0

    .line 110
    #@6e
    .line 111
    move-object/from16 v22, v1

    .line 112
    #@70
    .line 113
    move-wide/from16 v17, v4

    .line 114
    #@72
    .line 115
    move-object/from16 v19, v15

    .line 116
    #@74
    .line 117
    move-wide v15, v2

    #@75
    .line 118
    invoke-direct/range {v6 .. v22}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 119
    .line 120
    #@78
    .line 121
    return-object v6
.end method

.method public final T()Z
    .locals 2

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
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 6
    #@6
    .line 7
    const-string v1, "google_app_measurement.db"

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v0

    #@10
    .line 17
    return v0
.end method

.method public final U(Ljava/lang/String;JJLax/bd/y8;)V
    .locals 19

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v2, p6

    .line 4
    #@4
    .line 5
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    move-object v3, v0

    #@7
    .line 8
    check-cast v3, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v1}, Lax/bd/n8;->j()V

    .line 14
    .line 15
    #@f
    .line 16
    const-string v0, " order by rowid limit 1;"

    .line 17
    #@11
    .line 18
    const-string v4, "select metadata_fingerprint from raw_events where app_id = ?"

    .line 19
    #@13
    .line 20
    const-string v5, "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;"

    .line 21
    #@15
    .line 22
    const-string v6, "select app_id, metadata_fingerprint from raw_events where "

    .line 23
    #@17
    .line 24
    const/4 v7, 0x0

    #@18
    .line 25
    :try_start_0
    invoke-virtual {v1}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v8

    #@1c
    .line 29
    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v9
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@20
    .line 33
    const/4 v10, 0x1

    #@21
    .line 34
    const-string v11, ""

    .line 35
    #@23
    .line 36
    const-wide/16 v17, -0x1

    .line 37
    #@25
    .line 38
    const/4 v12, 0x0

    #@26
    .line 39
    if-eqz v9, :cond_3

    .line 40
    #@28
    .line 41
    cmp-long v0, p4, v17

    .line 42
    #@2a
    .line 43
    if-eqz v0, :cond_0

    .line 44
    #@2c
    .line 45
    :try_start_1
    invoke-static/range {p4 .. p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v4

    #@30
    .line 49
    invoke-static/range {p2 .. p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v9

    #@34
    .line 53
    filled-new-array {v4, v9}, [Ljava/lang/String;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v4

    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :catch_0
    move-exception v0

    #@3a
    .line 59
    move-object/from16 v9, p1

    .line 60
    #@3c
    .line 61
    goto/16 :goto_5

    .line 62
    #@3e
    .line 63
    :cond_0
    invoke-static/range {p2 .. p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v4

    #@42
    .line 67
    filled-new-array {v4}, [Ljava/lang/String;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v4

    #@46
    .line 71
    :goto_0
    if-eqz v0, :cond_1

    .line 72
    #@48
    .line 73
    const-string v11, "rowid <= ? and "

    .line 74
    #@4a
    .line 75
    :cond_1
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    #@4d
    .line 78
    move-result v0

    #@4e
    .line 79
    add-int/lit16 v0, v0, 0x94

    .line 80
    #@50
    .line 81
    new-instance v9, Ljava/lang/StringBuilder;

    .line 82
    #@52
    .line 83
    invoke-direct {v9, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 84
    .line 85
    #@55
    .line 86
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    #@58
    .line 89
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    #@5b
    .line 92
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    #@5e
    .line 95
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v0

    #@62
    .line 99
    invoke-virtual {v8, v0, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v7
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@66
    .line 103
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 104
    .line 105
    #@69
    .line 106
    move-result v0

    #@6a
    .line 107
    if-nez v0, :cond_2

    .line 108
    #@6c
    .line 109
    goto/16 :goto_7

    .line 110
    #@6e
    .line 111
    :cond_2
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v4
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@72
    .line 115
    :try_start_3
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v0

    #@76
    .line 119
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 120
    .line 121
    #@79
    .line 122
    goto :goto_2

    #@7a
    .line 123
    :catchall_0
    move-exception v0

    #@7b
    .line 124
    goto/16 :goto_8

    .line 125
    #@7d
    .line 126
    :catch_1
    move-exception v0

    #@7e
    .line 127
    goto/16 :goto_6

    .line 128
    #@80
    .line 129
    :catch_2
    move-exception v0

    #@81
    .line 130
    move-object/from16 v4, p1

    .line 131
    #@83
    .line 132
    goto/16 :goto_6

    .line 133
    #@85
    .line 134
    :cond_3
    cmp-long v5, p4, v17

    .line 135
    #@87
    .line 136
    if-eqz v5, :cond_4

    .line 137
    #@89
    .line 138
    :try_start_4
    invoke-static/range {p4 .. p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-object v6
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@8d
    .line 142
    move-object/from16 v9, p1

    .line 143
    #@8f
    .line 144
    :try_start_5
    filled-new-array {v9, v6}, [Ljava/lang/String;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object v6

    #@93
    .line 148
    goto :goto_1

    #@94
    .line 149
    :cond_4
    move-object/from16 v9, p1

    .line 150
    #@96
    .line 151
    filled-new-array {v9}, [Ljava/lang/String;

    .line 152
    .line 153
    #@99
    .line 154
    move-result-object v6

    #@9a
    .line 155
    :goto_1
    if-eqz v5, :cond_5

    .line 156
    #@9c
    .line 157
    const-string v11, " and rowid <= ?"

    .line 158
    #@9e
    .line 159
    :cond_5
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    #@a1
    .line 162
    move-result v5

    #@a2
    .line 163
    add-int/lit8 v5, v5, 0x54

    .line 164
    #@a4
    .line 165
    new-instance v13, Ljava/lang/StringBuilder;

    .line 166
    #@a6
    .line 167
    invoke-direct {v13, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 168
    .line 169
    #@a9
    .line 170
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    #@af
    .line 176
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    #@b2
    .line 179
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-object v0

    #@b6
    .line 183
    invoke-virtual {v8, v0, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object v7

    #@ba
    .line 187
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 188
    .line 189
    #@bd
    .line 190
    move-result v0

    #@be
    .line 191
    if-nez v0, :cond_6

    .line 192
    #@c0
    .line 193
    goto/16 :goto_7

    .line 194
    #@c2
    .line 195
    :cond_6
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    #@c5
    .line 198
    move-result-object v0

    #@c6
    .line 199
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 200
    .line 201
    #@c9
    .line 202
    move-object v4, v9

    #@ca
    .line 203
    :goto_2
    :try_start_6
    const-string v9, "raw_events_metadata"

    .line 204
    #@cc
    .line 205
    const-string v5, "metadata"

    .line 206
    #@ce
    .line 207
    filled-new-array {v5}, [Ljava/lang/String;

    .line 208
    .line 209
    #@d1
    .line 210
    move-result-object v5

    #@d2
    .line 211
    const-string v11, "app_id = ? and metadata_fingerprint = ?"

    .line 212
    #@d4
    .line 213
    const/4 v6, 0x0

    #@d5
    .line 214
    filled-new-array {v4, v0}, [Ljava/lang/String;

    .line 215
    .line 216
    #@d8
    .line 217
    move-result-object v12

    #@d9
    .line 218
    const-string v15, "rowid"

    .line 219
    #@db
    .line 220
    const-string v16, "2"

    .line 221
    #@dd
    .line 222
    const/4 v13, 0x0

    #@de
    .line 223
    const/4 v14, 0x0

    #@df
    .line 224
    move-object v10, v5

    #@e0
    .line 225
    const/4 v5, 0x1

    #@e1
    .line 226
    invoke-virtual/range {v8 .. v16}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 227
    .line 228
    #@e4
    .line 229
    move-result-object v7

    #@e5
    .line 230
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 231
    .line 232
    #@e8
    .line 233
    move-result v9

    #@e9
    .line 234
    if-nez v9, :cond_7

    .line 235
    #@eb
    .line 236
    iget-object v0, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 237
    #@ed
    .line 238
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 239
    .line 240
    #@f0
    .line 241
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 242
    #@f2
    .line 243
    const-string v2, "Raw event metadata record is missing. appId"

    .line 244
    #@f4
    .line 245
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 246
    .line 247
    #@f7
    .line 248
    move-result-object v5

    #@f8
    .line 249
    invoke-virtual {v0, v5, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    #@fb
    .line 252
    goto/16 :goto_7

    .line 253
    #@fd
    .line 254
    :cond_7
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getBlob(I)[B

    .line 255
    .line 256
    #@100
    .line 257
    move-result-object v9
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    #@101
    .line 258
    :try_start_7
    invoke-static {}, Lax/xc/u5;->V()Lax/xc/t5;

    .line 259
    .line 260
    #@104
    .line 261
    move-result-object v10

    #@105
    .line 262
    invoke-static {v10, v9}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 263
    .line 264
    #@108
    .line 265
    move-result-object v9

    #@109
    .line 266
    check-cast v9, Lax/xc/t5;

    .line 267
    #@10b
    .line 268
    invoke-virtual {v9}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 269
    .line 270
    #@10e
    .line 271
    move-result-object v9

    #@10f
    .line 272
    check-cast v9, Lax/xc/u5;
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 273
    #@111
    .line 274
    :try_start_8
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 275
    .line 276
    #@114
    .line 277
    move-result v10

    #@115
    .line 278
    if-eqz v10, :cond_8

    .line 279
    #@117
    .line 280
    iget-object v10, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 281
    #@119
    .line 282
    invoke-static {v10}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 283
    .line 284
    #@11c
    .line 285
    iget-object v10, v10, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 286
    #@11e
    .line 287
    const-string v11, "Get multiple raw event metadata records, expected one. appId"

    .line 288
    #@120
    .line 289
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 290
    .line 291
    #@123
    .line 292
    move-result-object v12

    #@124
    .line 293
    invoke-virtual {v10, v12, v11}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    #@127
    .line 296
    :cond_8
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 297
    .line 298
    #@12a
    .line 299
    iput-object v9, v2, Lax/bd/y8;->a:Lax/xc/u5;

    .line 300
    #@12c
    .line 301
    cmp-long v9, p4, v17

    .line 302
    #@12e
    .line 303
    if-eqz v9, :cond_9

    .line 304
    #@130
    .line 305
    const-string v9, "app_id = ? and metadata_fingerprint = ? and rowid <= ?"

    .line 306
    #@132
    .line 307
    invoke-static/range {p4 .. p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 308
    .line 309
    #@135
    .line 310
    move-result-object v10

    #@136
    .line 311
    filled-new-array {v4, v0, v10}, [Ljava/lang/String;

    .line 312
    .line 313
    #@139
    .line 314
    move-result-object v0

    #@13a
    .line 315
    :goto_3
    move-object v12, v0

    #@13b
    .line 316
    move-object v11, v9

    #@13c
    .line 317
    goto :goto_4

    #@13d
    .line 318
    :cond_9
    const-string v9, "app_id = ? and metadata_fingerprint = ?"

    .line 319
    #@13f
    .line 320
    filled-new-array {v4, v0}, [Ljava/lang/String;

    .line 321
    .line 322
    #@142
    .line 323
    move-result-object v0

    #@143
    .line 324
    goto :goto_3

    #@144
    .line 325
    :goto_4
    const-string v9, "raw_events"

    .line 326
    #@146
    .line 327
    const-string v0, "rowid"

    .line 328
    #@148
    .line 329
    const-string v10, "name"

    .line 330
    #@14a
    .line 331
    const-string v13, "timestamp"

    .line 332
    #@14c
    .line 333
    const-string v14, "data"

    .line 334
    #@14e
    .line 335
    filled-new-array {v0, v10, v13, v14}, [Ljava/lang/String;

    .line 336
    .line 337
    #@151
    .line 338
    move-result-object v10

    #@152
    .line 339
    const-string v15, "rowid"

    .line 340
    #@154
    .line 341
    const/16 v16, 0x0

    .line 342
    #@156
    .line 343
    const/4 v13, 0x0

    #@157
    .line 344
    const/4 v14, 0x0

    #@158
    .line 345
    invoke-virtual/range {v8 .. v16}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 346
    .line 347
    #@15b
    .line 348
    move-result-object v7

    #@15c
    .line 349
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 350
    .line 351
    #@15f
    .line 352
    move-result v0

    #@160
    .line 353
    if-eqz v0, :cond_c

    .line 354
    #@162
    .line 355
    :cond_a
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 356
    .line 357
    #@165
    .line 358
    move-result-wide v8

    #@166
    .line 359
    const/4 v0, 0x3

    #@167
    .line 360
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 361
    .line 362
    #@16a
    .line 363
    move-result-object v0
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    #@16b
    .line 364
    :try_start_9
    invoke-static {}, Lax/xc/k5;->A()Lax/xc/j5;

    .line 365
    .line 366
    #@16e
    .line 367
    move-result-object v10

    #@16f
    .line 368
    invoke-static {v10, v0}, Lax/bd/e9;->Q(Lax/xc/c9;[B)Lax/xc/c9;

    .line 369
    .line 370
    #@172
    .line 371
    move-result-object v0

    #@173
    .line 372
    check-cast v0, Lax/xc/j5;
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 373
    #@175
    .line 374
    :try_start_a
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 375
    .line 376
    #@178
    .line 377
    move-result-object v10

    #@179
    .line 378
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 379
    .line 380
    #@17c
    .line 381
    iget-object v11, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 382
    #@17e
    .line 383
    check-cast v11, Lax/xc/k5;

    .line 384
    #@180
    .line 385
    invoke-virtual {v11, v10}, Lax/xc/k5;->G(Ljava/lang/String;)V

    .line 386
    .line 387
    #@183
    .line 388
    const/4 v10, 0x2

    #@184
    .line 389
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 390
    .line 391
    #@187
    .line 392
    move-result-wide v10

    #@188
    .line 393
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 394
    .line 395
    #@18b
    .line 396
    iget-object v12, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 397
    #@18d
    .line 398
    check-cast v12, Lax/xc/k5;

    .line 399
    #@18f
    .line 400
    invoke-virtual {v12, v10, v11}, Lax/xc/k5;->H(J)V

    .line 401
    .line 402
    #@192
    .line 403
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 404
    .line 405
    #@195
    .line 406
    move-result-object v0

    #@196
    .line 407
    check-cast v0, Lax/xc/k5;

    .line 408
    #@198
    .line 409
    invoke-virtual {v2, v8, v9, v0}, Lax/bd/y8;->a(JLax/xc/k5;)Z

    .line 410
    .line 411
    #@19b
    .line 412
    move-result v0

    #@19c
    .line 413
    if-nez v0, :cond_b

    .line 414
    #@19e
    .line 415
    goto :goto_7

    #@19f
    .line 416
    :catch_3
    move-exception v0

    #@1a0
    .line 417
    iget-object v8, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 418
    #@1a2
    .line 419
    invoke-static {v8}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 420
    .line 421
    #@1a5
    .line 422
    iget-object v8, v8, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 423
    #@1a7
    .line 424
    const-string v9, "Data loss. Failed to merge raw event. appId"

    .line 425
    #@1a9
    .line 426
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 427
    .line 428
    #@1ac
    .line 429
    move-result-object v10

    #@1ad
    .line 430
    invoke-virtual {v8, v9, v10, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 431
    .line 432
    #@1b0
    .line 433
    :cond_b
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 434
    .line 435
    #@1b3
    .line 436
    move-result v0

    #@1b4
    .line 437
    if-nez v0, :cond_a

    .line 438
    #@1b6
    .line 439
    goto :goto_7

    #@1b7
    .line 440
    :cond_c
    iget-object v0, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 441
    #@1b9
    .line 442
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 443
    .line 444
    #@1bc
    .line 445
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 446
    #@1be
    .line 447
    const-string v2, "Raw event data disappeared while in transaction. appId"

    .line 448
    #@1c0
    .line 449
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 450
    .line 451
    #@1c3
    .line 452
    move-result-object v5

    #@1c4
    .line 453
    invoke-virtual {v0, v5, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 454
    .line 455
    #@1c7
    .line 456
    goto :goto_7

    #@1c8
    .line 457
    :catch_4
    move-exception v0

    #@1c9
    .line 458
    iget-object v2, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 459
    #@1cb
    .line 460
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 461
    .line 462
    #@1ce
    .line 463
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 464
    #@1d0
    .line 465
    const-string v5, "Data loss. Failed to merge raw event metadata. appId"

    .line 466
    #@1d2
    .line 467
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 468
    .line 469
    #@1d5
    .line 470
    move-result-object v6

    #@1d6
    .line 471
    invoke-virtual {v2, v5, v6, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 472
    .line 473
    #@1d9
    .line 474
    goto :goto_7

    #@1da
    .line 475
    :catch_5
    move-exception v0

    #@1db
    .line 476
    :goto_5
    move-object v4, v9

    #@1dc
    .line 477
    :goto_6
    :try_start_b
    iget-object v2, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 478
    #@1de
    .line 479
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 480
    .line 481
    #@1e1
    .line 482
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 483
    #@1e3
    .line 484
    const-string v3, "Data loss. Error selecting raw event. appId"

    .line 485
    #@1e5
    .line 486
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 487
    .line 488
    #@1e8
    .line 489
    move-result-object v4

    #@1e9
    .line 490
    invoke-virtual {v2, v3, v4, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 491
    .line 492
    #@1ec
    .line 493
    :goto_7
    if-eqz v7, :cond_d

    .line 494
    #@1ee
    .line 495
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 496
    .line 497
    #@1f1
    .line 498
    :cond_d
    return-void

    #@1f2
    .line 499
    :goto_8
    if-eqz v7, :cond_e

    .line 500
    #@1f4
    .line 501
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 502
    .line 503
    #@1f7
    .line 504
    :cond_e
    throw v0
.end method

.method public final W()V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public final X()V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public final Y()V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public final Z()Landroid/database/sqlite/SQLiteDatabase;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    :try_start_0
    iget-object v0, p0, Lax/bd/v;->Z:Lax/bd/u;

    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/u;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    #@9
    .line 10
    return-object v0

    #@a
    .line 11
    :catch_0
    move-exception v0

    #@b
    .line 12
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v1, Lax/bd/d3;

    .line 15
    #@f
    .line 16
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 17
    #@11
    .line 18
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 19
    .line 20
    #@14
    .line 21
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 22
    #@16
    .line 23
    const-string v2, "Error opening database"

    .line 24
    #@18
    .line 25
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    throw v0
.end method

.method public final a0(Ljava/lang/String;)V
    .locals 12

    #@0
    .line 1
    const-string v0, "events_snapshot"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, v0, p1}, Lax/bd/v;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "name"

    .line 7
    #@7
    .line 8
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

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
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v3

    #@10
    .line 17
    const-string v4, "events"

    .line 18
    #@12
    .line 19
    const/4 v11, 0x0

    #@13
    .line 20
    new-array v5, v11, [Ljava/lang/String;

    .line 21
    #@15
    .line 22
    invoke-interface {v1, v5}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v1

    #@19
    .line 26
    move-object v5, v1

    #@1a
    .line 27
    check-cast v5, [Ljava/lang/String;

    .line 28
    #@1c
    .line 29
    const-string v6, "app_id=?"

    .line 30
    #@1e
    .line 31
    filled-new-array {p1}, [Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v7

    #@22
    .line 35
    const/4 v9, 0x0

    #@23
    .line 36
    const/4 v10, 0x0

    #@24
    .line 37
    const/4 v8, 0x0

    #@25
    .line 38
    invoke-virtual/range {v3 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v2

    #@29
    .line 42
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 43
    .line 44
    #@2c
    .line 45
    move-result v1

    #@2d
    .line 46
    if-eqz v1, :cond_2

    .line 47
    #@2f
    .line 48
    :cond_0
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v1

    #@33
    .line 52
    if-eqz v1, :cond_1

    .line 53
    #@35
    .line 54
    const-string v3, "events"

    .line 55
    #@37
    .line 56
    invoke-virtual {p0, v3, p1, v1}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v1

    #@3b
    .line 60
    if-eqz v1, :cond_1

    .line 61
    #@3d
    .line 62
    invoke-virtual {p0, v0, v1}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    .line 63
    .line 64
    #@40
    .line 65
    goto :goto_0

    #@41
    .line 66
    :catchall_0
    move-exception v0

    #@42
    .line 67
    move-object p1, v0

    #@43
    .line 68
    goto :goto_3

    #@44
    .line 69
    :catch_0
    move-exception v0

    #@45
    .line 70
    goto :goto_1

    #@46
    .line 71
    :cond_1
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 72
    .line 73
    #@49
    .line 74
    move-result v1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@4a
    .line 75
    if-nez v1, :cond_0

    .line 76
    #@4c
    .line 77
    goto :goto_2

    #@4d
    .line 78
    :goto_1
    :try_start_1
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 79
    #@4f
    .line 80
    check-cast v1, Lax/bd/d3;

    .line 81
    #@51
    .line 82
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 83
    #@53
    .line 84
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 85
    .line 86
    #@56
    .line 87
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 88
    #@58
    .line 89
    const-string v3, "Error creating snapshot. appId"

    .line 90
    #@5a
    .line 91
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object p1

    #@5e
    .line 95
    invoke-virtual {v1, v3, p1, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    .line 97
    #@61
    .line 98
    :cond_2
    :goto_2
    if-eqz v2, :cond_3

    .line 99
    #@63
    .line 100
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 101
    .line 102
    #@66
    .line 103
    :cond_3
    return-void

    #@67
    .line 104
    :goto_3
    if-eqz v2, :cond_4

    .line 105
    #@69
    .line 106
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 107
    .line 108
    #@6c
    .line 109
    :cond_4
    throw p1
.end method

.method public final b0(Ljava/lang/String;)V
    .locals 19

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v2, p1

    .line 4
    #@4
    .line 5
    const-string v3, "events_snapshot"

    .line 6
    #@6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    #@8
    .line 9
    const-string v4, "lifetime_count"

    .line 10
    #@a
    .line 11
    const-string v5, "name"

    .line 12
    #@c
    .line 13
    filled-new-array {v5, v4}, [Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v4

    #@10
    .line 17
    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v4

    #@14
    .line 21
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    .line 23
    #@17
    .line 24
    const-string v4, "events"

    .line 25
    #@19
    .line 26
    const-string v5, "_f"

    .line 27
    #@1b
    .line 28
    invoke-virtual {v1, v4, v2, v5}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v6

    #@1f
    .line 32
    const-string v7, "_v"

    .line 33
    #@21
    .line 34
    invoke-virtual {v1, v4, v2, v7}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v8

    #@25
    .line 38
    invoke-virtual {v1, v4, v2}, Lax/bd/v;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    const/4 v9, 0x0

    #@29
    .line 42
    const/4 v10, 0x0

    #@2a
    .line 43
    :try_start_0
    invoke-virtual {v1}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v11

    #@2e
    .line 47
    const-string v12, "events_snapshot"

    .line 48
    #@30
    .line 49
    new-array v13, v10, [Ljava/lang/String;

    .line 50
    #@32
    .line 51
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    move-object v13, v0

    #@37
    .line 56
    check-cast v13, [Ljava/lang/String;

    .line 57
    #@39
    .line 58
    const-string v14, "app_id=?"

    .line 59
    #@3b
    .line 60
    filled-new-array {v2}, [Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v15

    #@3f
    .line 64
    const/16 v17, 0x0

    .line 65
    #@41
    .line 66
    const/16 v18, 0x0

    .line 67
    #@43
    .line 68
    const/16 v16, 0x0

    .line 69
    #@45
    .line 70
    invoke-virtual/range {v11 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v9

    #@49
    .line 74
    invoke-interface {v9}, Landroid/database/Cursor;->moveToFirst()Z

    .line 75
    .line 76
    #@4c
    .line 77
    move-result v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@4d
    .line 78
    if-nez v0, :cond_1

    .line 79
    #@4f
    .line 80
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 81
    .line 82
    #@52
    .line 83
    if-eqz v6, :cond_0

    .line 84
    #@54
    .line 85
    :goto_0
    invoke-virtual {v1, v4, v6}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    .line 86
    .line 87
    #@57
    .line 88
    goto/16 :goto_8

    .line 89
    #@59
    .line 90
    :cond_0
    if-eqz v8, :cond_8

    .line 91
    #@5b
    .line 92
    :goto_1
    invoke-virtual {v1, v4, v8}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    .line 93
    .line 94
    #@5e
    .line 95
    goto/16 :goto_8

    .line 96
    #@60
    .line 97
    :cond_1
    const/4 v11, 0x0

    #@61
    .line 98
    const/4 v12, 0x0

    #@62
    .line 99
    :cond_2
    :try_start_1
    invoke-interface {v9, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v0

    #@66
    .line 103
    const/4 v13, 0x1

    #@67
    .line 104
    invoke-interface {v9, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-wide v14

    #@6b
    .line 108
    const-wide/16 v16, 0x1

    .line 109
    #@6d
    .line 110
    cmp-long v18, v14, v16

    .line 111
    #@6f
    .line 112
    if-ltz v18, :cond_4

    .line 113
    #@71
    .line 114
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    #@74
    .line 117
    move-result v14

    #@75
    .line 118
    if-eqz v14, :cond_3

    .line 119
    #@77
    .line 120
    const/4 v11, 0x1

    #@78
    .line 121
    goto :goto_2

    #@79
    .line 122
    :cond_3
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    #@7c
    .line 125
    move-result v14

    #@7d
    .line 126
    if-eqz v14, :cond_4

    .line 127
    #@7f
    .line 128
    const/4 v12, 0x1

    #@80
    .line 129
    :cond_4
    :goto_2
    if-eqz v0, :cond_5

    .line 130
    #@82
    .line 131
    invoke-virtual {v1, v3, v2, v0}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v0

    #@86
    .line 135
    if-eqz v0, :cond_5

    .line 136
    #@88
    .line 137
    invoke-virtual {v1, v4, v0}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    .line 138
    .line 139
    #@8b
    .line 140
    goto :goto_3

    #@8c
    .line 141
    :catchall_0
    move-exception v0

    #@8d
    .line 142
    goto :goto_4

    #@8e
    .line 143
    :catch_0
    move-exception v0

    #@8f
    .line 144
    goto :goto_5

    #@90
    .line 145
    :cond_5
    :goto_3
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 146
    .line 147
    #@93
    .line 148
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@94
    .line 149
    if-nez v0, :cond_2

    .line 150
    #@96
    .line 151
    goto :goto_7

    #@97
    .line 152
    :goto_4
    move v10, v11

    #@98
    .line 153
    goto :goto_9

    #@99
    .line 154
    :goto_5
    move v10, v11

    #@9a
    .line 155
    goto :goto_6

    #@9b
    .line 156
    :catchall_1
    move-exception v0

    #@9c
    .line 157
    const/4 v12, 0x0

    #@9d
    .line 158
    goto :goto_9

    #@9e
    .line 159
    :catch_1
    move-exception v0

    #@9f
    .line 160
    const/4 v12, 0x0

    #@a0
    .line 161
    :goto_6
    :try_start_2
    iget-object v5, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 162
    #@a2
    .line 163
    check-cast v5, Lax/bd/d3;

    .line 164
    #@a4
    .line 165
    iget-object v5, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 166
    #@a6
    .line 167
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 168
    .line 169
    #@a9
    .line 170
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 171
    #@ab
    .line 172
    const-string v7, "Error querying snapshot. appId"

    .line 173
    #@ad
    .line 174
    invoke-static {v2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 175
    .line 176
    #@b0
    .line 177
    move-result-object v11

    #@b1
    .line 178
    invoke-virtual {v5, v7, v11, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 179
    .line 180
    #@b4
    .line 181
    move v11, v10

    #@b5
    .line 182
    :goto_7
    if-eqz v9, :cond_6

    .line 183
    #@b7
    .line 184
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 185
    .line 186
    #@ba
    .line 187
    :cond_6
    if-nez v11, :cond_7

    .line 188
    #@bc
    .line 189
    if-eqz v6, :cond_7

    .line 190
    #@be
    .line 191
    goto :goto_0

    #@bf
    .line 192
    :cond_7
    if-nez v12, :cond_8

    .line 193
    #@c1
    .line 194
    if-eqz v8, :cond_8

    .line 195
    #@c3
    .line 196
    goto :goto_1

    #@c4
    .line 197
    :cond_8
    :goto_8
    invoke-virtual {v1, v3, v2}, Lax/bd/v;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    #@c7
    .line 200
    return-void

    #@c8
    .line 201
    :catchall_2
    move-exception v0

    #@c9
    .line 202
    :goto_9
    if-eqz v9, :cond_9

    .line 203
    #@cb
    .line 204
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 205
    .line 206
    #@ce
    .line 207
    :cond_9
    if-nez v10, :cond_b

    .line 208
    #@d0
    .line 209
    if-nez v6, :cond_a

    .line 210
    #@d2
    .line 211
    goto :goto_a

    #@d3
    .line 212
    :cond_a
    invoke-virtual {v1, v4, v6}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    .line 213
    .line 214
    #@d6
    .line 215
    goto :goto_b

    #@d7
    .line 216
    :cond_b
    :goto_a
    if-nez v12, :cond_c

    .line 217
    #@d9
    .line 218
    if-eqz v8, :cond_c

    .line 219
    #@db
    .line 220
    invoke-virtual {v1, v4, v8}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    .line 221
    .line 222
    #@de
    .line 223
    :cond_c
    :goto_b
    invoke-virtual {v1, v3, v2}, Lax/bd/v;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 224
    .line 225
    #@e1
    .line 226
    throw v0
.end method

.method public final c0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 11
    .line 12
    #@c
    .line 13
    :try_start_0
    invoke-virtual {p0}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v0

    #@10
    .line 17
    const-string v1, "user_attributes"

    .line 18
    #@12
    .line 19
    const-string v2, "app_id=? and name=?"

    .line 20
    #@14
    .line 21
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v3

    #@18
    .line 25
    invoke-virtual {v0, v1, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    #@1b
    .line 28
    return-void

    #@1c
    .line 29
    :catch_0
    move-exception v0

    #@1d
    .line 30
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    check-cast v1, Lax/bd/d3;

    .line 33
    #@21
    .line 34
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 35
    #@23
    .line 36
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 37
    .line 38
    #@26
    .line 39
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 40
    #@28
    .line 41
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object p1

    #@2c
    .line 45
    iget-object v1, v1, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v1, p2}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object p2

    #@32
    .line 51
    const-string v1, "Error deleting user property. appId"

    .line 52
    #@34
    .line 53
    invoke-virtual {v2, v1, p1, p2, v0}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    #@37
    .line 56
    return-void
.end method

.method public final d0(Lax/bd/h9;)Z
    .locals 9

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
    iget-object v1, p1, Lax/bd/h9;->b:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object v2, p1, Lax/bd/h9;->a:Ljava/lang/String;

    .line 14
    #@e
    .line 15
    iget-object v3, p1, Lax/bd/h9;->c:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-virtual {p0, v2, v3}, Lax/bd/v;->e0(Ljava/lang/String;Ljava/lang/String;)Lax/bd/h9;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v4

    #@14
    .line 21
    if-nez v4, :cond_2

    .line 22
    #@16
    .line 23
    invoke-static {v3}, Lax/bd/j9;->i0(Ljava/lang/String;)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v4

    #@1a
    .line 27
    if-eqz v4, :cond_0

    
# ... truncated ...