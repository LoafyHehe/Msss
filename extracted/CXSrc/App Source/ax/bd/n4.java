# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 11 fields • 3 methods • 0 annotations • max 59 registers

.class public final Lax/bd/n4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final X:[Ljava/lang/String;

.field public static final Y:[Ljava/lang/String;

.field public static final Z:[Ljava/lang/String;

.field public static final n0:[Ljava/lang/String;

.field public static final synthetic o0:Lax/bd/n4;

.field public static final synthetic p0:Lax/bd/n4;

.field public static final synthetic q0:Lax/bd/n4;

.field public static final synthetic r0:Lax/bd/n4;

.field public static final synthetic s0:Lax/bd/n4;

.field public static final synthetic t0:Lax/bd/n4;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 59

    #@0
    .line 1
    const-string v57, "session_number"

    .line 2
    #@2
    .line 3
    const-string v58, "session_id"

    .line 4
    #@4
    .line 5
    const-string v1, "ga_conversion"

    .line 6
    #@6
    .line 7
    const-string v2, "engagement_time_msec"

    .line 8
    #@8
    .line 9
    const-string v3, "exposure_time"

    .line 10
    #@a
    .line 11
    const-string v4, "ad_event_id"

    .line 12
    #@c
    .line 13
    const-string v5, "ad_unit_id"

    .line 14
    #@e
    .line 15
    const-string v6, "ga_error"

    .line 16
    #@10
    .line 17
    const-string v7, "ga_error_value"

    .line 18
    #@12
    .line 19
    const-string v8, "ga_error_length"

    .line 20
    #@14
    .line 21
    const-string v9, "ga_event_origin"

    .line 22
    #@16
    .line 23
    const-string v10, "ga_screen"

    .line 24
    #@18
    .line 25
    const-string v11, "ga_screen_class"

    .line 26
    #@1a
    .line 27
    const-string v12, "ga_screen_id"

    .line 28
    #@1c
    .line 29
    const-string v13, "ga_previous_screen"

    .line 30
    #@1e
    .line 31
    const-string v14, "ga_previous_class"

    .line 32
    #@20
    .line 33
    const-string v15, "ga_previous_id"

    .line 34
    #@22
    .line 35
    const-string v16, "manual_tracking"

    .line 36
    #@24
    .line 37
    const-string v17, "message_device_time"

    .line 38
    #@26
    .line 39
    const-string v18, "message_id"

    .line 40
    #@28
    .line 41
    const-string v19, "message_name"

    .line 42
    #@2a
    .line 43
    const-string v20, "message_time"

    .line 44
    #@2c
    .line 45
    const-string v21, "message_tracking_id"

    .line 46
    #@2e
    .line 47
    const-string v22, "message_type"

    .line 48
    #@30
    .line 49
    const-string v23, "previous_app_version"

    .line 50
    #@32
    .line 51
    const-string v24, "previous_os_version"

    .line 52
    #@34
    .line 53
    const-string v25, "topic"

    .line 54
    #@36
    .line 55
    const-string v26, "update_with_analytics"

    .line 56
    #@38
    .line 57
    const-string v27, "previous_first_open_count"

    .line 58
    #@3a
    .line 59
    const-string v28, "system_app"

    .line 60
    #@3c
    .line 61
    const-string v29, "system_app_update"

    .line 62
    #@3e
    .line 63
    const-string v30, "previous_install_count"

    .line 64
    #@40
    .line 65
    const-string v31, "ga_event_id"

    .line 66
    #@42
    .line 67
    const-string v32, "ga_extra_params_ct"

    .line 68
    #@44
    .line 69
    const-string v33, "ga_group_name"

    .line 70
    #@46
    .line 71
    const-string v34, "ga_list_length"

    .line 72
    #@48
    .line 73
    const-string v35, "ga_index"

    .line 74
    #@4a
    .line 75
    const-string v36, "ga_event_name"

    .line 76
    #@4c
    .line 77
    const-string v37, "campaign_info_source"

    .line 78
    #@4e
    .line 79
    const-string v38, "cached_campaign"

    .line 80
    #@50
    .line 81
    const-string v39, "deferred_analytics_collection"

    .line 82
    #@52
    .line 83
    const-string v40, "ga_session_number"

    .line 84
    #@54
    .line 85
    const-string v41, "ga_session_id"

    .line 86
    #@56
    .line 87
    const-string v42, "campaign_extra_referrer"

    .line 88
    #@58
    .line 89
    const-string v43, "app_in_background"

    .line 90
    #@5a
    .line 91
    const-string v44, "firebase_feature_rollouts"

    .line 92
    #@5c
    .line 93
    const-string v45, "customer_type"

    .line 94
    #@5e
    .line 95
    const-string v46, "firebase_conversion"

    .line 96
    #@60
    .line 97
    const-string v47, "firebase_error"

    .line 98
    #@62
    .line 99
    const-string v48, "firebase_error_value"

    .line 100
    #@64
    .line 101
    const-string v49, "firebase_error_length"

    .line 102
    #@66
    .line 103
    const-string v50, "firebase_event_origin"

    .line 104
    #@68
    .line 105
    const-string v51, "firebase_screen"

    .line 106
    #@6a
    .line 107
    const-string v52, "firebase_screen_class"

    .line 108
    #@6c
    .line 109
    const-string v53, "firebase_screen_id"

    .line 110
    #@6e
    .line 111
    const-string v54, "firebase_previous_screen"

    .line 112
    #@70
    .line 113
    const-string v55, "firebase_previous_class"

    .line 114
    #@72
    .line 115
    const-string v56, "firebase_previous_id"

    .line 116
    #@74
    .line 117
    filled-new-array/range {v1 .. v58}, [Ljava/lang/String;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v0

    #@78
    .line 121
    sput-object v0, Lax/bd/n4;->X:[Ljava/lang/String;

    .line 122
    #@7a
    .line 123
    const-string v57, "_sno"

    .line 124
    #@7c
    .line 125
    const-string v58, "_sid"

    .line 126
    #@7e
    .line 127
    const-string v1, "_c"

    .line 128
    #@80
    .line 129
    const-string v2, "_et"

    .line 130
    #@82
    .line 131
    const-string v3, "_xt"

    .line 132
    #@84
    .line 133
    const-string v4, "_aeid"

    .line 134
    #@86
    .line 135
    const-string v5, "_ai"

    .line 136
    #@88
    .line 137
    const-string v6, "_err"

    .line 138
    #@8a
    .line 139
    const-string v7, "_ev"

    .line 140
    #@8c
    .line 141
    const-string v8, "_el"

    .line 142
    #@8e
    .line 143
    const-string v9, "_o"

    .line 144
    #@90
    .line 145
    const-string v10, "_sn"

    .line 146
    #@92
    .line 147
    const-string v11, "_sc"

    .line 148
    #@94
    .line 149
    const-string v12, "_si"

    .line 150
    #@96
    .line 151
    const-string v13, "_pn"

    .line 152
    #@98
    .line 153
    const-string v14, "_pc"

    .line 154
    #@9a
    .line 155
    const-string v15, "_pi"

    .line 156
    #@9c
    .line 157
    const-string v16, "_mst"

    .line 158
    #@9e
    .line 159
    const-string v17, "_ndt"

    .line 160
    #@a0
    .line 161
    const-string v18, "_nmid"

    .line 162
    #@a2
    .line 163
    const-string v19, "_nmn"

    .line 164
    #@a4
    .line 165
    const-string v20, "_nmt"

    .line 166
    #@a6
    .line 167
    const-string v21, "_nmtid"

    .line 168
    #@a8
    .line 169
    const-string v22, "_nmc"

    .line 170
    #@aa
    .line 171
    const-string v23, "_pv"

    .line 172
    #@ac
    .line 173
    const-string v24, "_po"

    .line 174
    #@ae
    .line 175
    const-string v25, "_nt"

    .line 176
    #@b0
    .line 177
    const-string v26, "_uwa"

    .line 178
    #@b2
    .line 179
    const-string v27, "_pfo"

    .line 180
    #@b4
    .line 181
    const-string v28, "_sys"

    .line 182
    #@b6
    .line 183
    const-string v29, "_sysu"

    .line 184
    #@b8
    .line 185
    const-string v30, "_pin"

    .line 186
    #@ba
    .line 187
    const-string v31, "_eid"

    .line 188
    #@bc
    .line 189
    const-string v32, "_epc"

    .line 190
    #@be
    .line 191
    const-string v33, "_gn"

    .line 192
    #@c0
    .line 193
    const-string v34, "_ll"

    .line 194
    #@c2
    .line 195
    const-string v35, "_i"

    .line 196
    #@c4
    .line 197
    const-string v36, "_en"

    .line 198
    #@c6
    .line 199
    const-string v37, "_cis"

    .line 200
    #@c8
    .line 201
    const-string v38, "_cc"

    .line 202
    #@ca
    .line 203
    const-string v39, "_dac"

    .line 204
    #@cc
    .line 205
    const-string v40, "_sno"

    .line 206
    #@ce
    .line 207
    const-string v41, "_sid"

    .line 208
    #@d0
    .line 209
    const-string v42, "_cer"

    .line 210
    #@d2
    .line 211
    const-string v43, "_aib"

    .line 212
    #@d4
    .line 213
    const-string v44, "_ffr"

    .line 214
    #@d6
    .line 215
    const-string v45, "_ct"

    .line 216
    #@d8
    .line 217
    const-string v46, "_c"

    .line 218
    #@da
    .line 219
    const-string v47, "_err"

    .line 220
    #@dc
    .line 221
    const-string v48, "_ev"

    .line 222
    #@de
    .line 223
    const-string v49, "_el"

    .line 224
    #@e0
    .line 225
    const-string v50, "_o"

    .line 226
    #@e2
    .line 227
    const-string v51, "_sn"

    .line 228
    #@e4
    .line 229
    const-string v52, "_sc"

    .line 230
    #@e6
    .line 231
    const-string v53, "_si"

    .line 232
    #@e8
    .line 233
    const-string v54, "_pn"

    .line 234
    #@ea
    .line 235
    const-string v55, "_pc"

    .line 236
    #@ec
    .line 237
    const-string v56, "_pi"

    .line 238
    #@ee
    .line 239
    filled-new-array/range {v1 .. v58}, [Ljava/lang/String;

    .line 240
    .line 241
    #@f1
    .line 242
    move-result-object v0

    #@f2
    .line 243
    sput-object v0, Lax/bd/n4;->Y:[Ljava/lang/String;

    .line 244
    #@f4
    .line 245
    const-string v0, "items"

    .line 246
    #@f6
    .line 247
    filled-new-array {v0}, [Ljava/lang/String;

    .line 248
    .line 249
    #@f9
    .line 250
    move-result-object v0

    #@fa
    .line 251
    sput-object v0, Lax/bd/n4;->Z:[Ljava/lang/String;

    .line 252
    #@fc
    .line 253
    const-string v33, "checkout_option"

    .line 254
    #@fe
    .line 255
    const-string v34, "item_location_id"

    .line 256
    #@100
    .line 257
    const-string v1, "affiliation"

    .line 258
    #@102
    .line 259
    const-string v2, "coupon"

    .line 260
    #@104
    .line 261
    const-string v3, "creative_name"

    .line 262
    #@106
    .line 263
    const-string v4, "creative_slot"

    .line 264
    #@108
    .line 265
    const-string v5, "currency"

    .line 266
    #@10a
    .line 267
    const-string v6, "_ct"

    .line 268
    #@10c
    .line 269
    const-string v7, "discount"

    .line 270
    #@10e
    .line 271
    const-string v8, "index"

    .line 272
    #@110
    .line 273
    const-string v9, "item_id"

    .line 274
    #@112
    .line 275
    const-string v10, "item_brand"

    .line 276
    #@114
    .line 277
    const-string v11, "item_category"

    .line 278
    #@116
    .line 279
    const-string v12, "item_category2"

    .line 280
    #@118
    .line 281
    const-string v13, "item_category3"

    .line 282
    #@11a
    .line 283
    const-string v14, "item_category4"

    .line 284
    #@11c
    .line 285
    const-string v15, "item_category5"

    .line 286
    #@11e
    .line 287
    const-string v16, "item_list_name"

    .line 288
    #@120
    .line 289
    const-string v17, "item_list_id"

    .line 290
    #@122
    .line 291
    const-string v18, "item_name"

    .line 292
    #@124
    .line 293
    const-string v19, "item_variant"

    .line 294
    #@126
    .line 295
    const-string v20, "location_id"

    .line 296
    #@128
    .line 297
    const-string v21, "payment_type"

    .line 298
    #@12a
    .line 299
    const-string v22, "price"

    .line 300
    #@12c
    .line 301
    const-string v23, "promotion_id"

    .line 302
    #@12e
    .line 303
    const-string v24, "promotion_name"

    .line 304
    #@130
    .line 305
    const-string v25, "quantity"

    .line 306
    #@132
    .line 307
    const-string v26, "shipping"

    .line 308
    #@134
    .line 309
    const-string v27, "shipping_tier"

    .line 310
    #@136
    .line 311
    const-string v28, "tax"

    .line 312
    #@138
    .line 313
    const-string v29, "transaction_id"

    .line 314
    #@13a
    .line 315
    const-string v30, "value"

    .line 316
    #@13c
    .line 317
    const-string v31, "item_list"

    .line 318
    #@13e
    .line 319
    const-string v32, "checkout_step"

    .line 320
    #@140
    .line 321
    filled-new-array/range {v1 .. v34}, [Ljava/lang/String;

    .line 322
    .line 323
    #@143
    .line 324
    move-result-object v0

    #@144
    .line 325
    sput-object v0, Lax/bd/n4;->n0:[Ljava/lang/String;

    .line 326
    #@146
    .line 327
    new-instance v0, Lax/bd/n4;

    .line 328
    #@148
    .line 329
    const/4 v1, 0x1

    #@149
    .line 330
    invoke-direct {v0, v1}, Lax/bd/n4;-><init>(B)V

    .line 331
    .line 332
    #@14c
    .line 333
    sput-object v0, Lax/bd/n4;->o0:Lax/bd/n4;

    .line 334
    #@14e
    .line 335
    new-instance v0, Lax/bd/n4;

    .line 336
    #@150
    .line 337
    const/4 v1, 0x2

    #@151
    .line 338
    invoke-direct {v0, v1}, Lax/bd/n4;-><init>(B)V

    .line 339
    .line 340
    #@154
    .line 341
    sput-object v0, Lax/bd/n4;->p0:Lax/bd/n4;

    .line 342
    #@156
    .line 343
    new-instance v0, Lax/bd/n4;

    .line 344
    #@158
    .line 345
    const/4 v1, 0x3

    #@159
    .line 346
    invoke-direct {v0, v1}, Lax/bd/n4;-><init>(B)V

    .line 347
    .line 348
    #@15c
    .line 349
    sput-object v0, Lax/bd/n4;->q0:Lax/bd/n4;

    .line 350
    #@15e
    .line 351
    new-instance v0, Lax/bd/n4;

    .line 352
    #@160
    .line 353
    const/4 v1, 0x4

    #@161
    .line 354
    invoke-direct {v0, v1}, Lax/bd/n4;-><init>(B)V

    .line 355
    .line 356
    #@164
    .line 357
    sput-object v0, Lax/bd/n4;->r0:Lax/bd/n4;

    .line 358
    #@166
    .line 359
    new-instance v0, Lax/bd/n4;

    .line 360
    #@168
    .line 361
    const/4 v1, 0x5

    #@169
    .line 362
    invoke-direct {v0, v1}, Lax/bd/n4;-><init>(B)V

    .line 363
    .line 364
    #@16c
    .line 365
    sput-object v0, Lax/bd/n4;->s0:Lax/bd/n4;

    .line 366
    #@16e
    .line 367
    new-instance v0, Lax/bd/n4;

    .line 368
    #@170
    .line 369
    const/4 v1, 0x6

    #@171
    .line 370
    invoke-direct {v0, v1}, Lax/bd/n4;-><init>(B)V

    .line 371
    .line 372
    #@174
    .line 373
    sput-object v0, Lax/bd/n4;->t0:Lax/bd/n4;

    .line 374
    #@176
    .line 375
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/n4;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/n4;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 7
    #@7
    .line 8
    sget-object v0, Lax/xc/fd;->X:Lax/xc/fd;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/xc/fd;->b()Lax/xc/gd;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-interface {v0}, Lax/xc/gd;->i()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v0

    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 24
    #@18
    .line 25
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    invoke-interface {v0}, Lax/xc/rb;->W()J

    .line 32
    .line 33
    #@21
    .line 34
    move-result-wide v0

    #@22
    .line 35
    long-to-int v1, v0

    #@23
    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v0

    #@27
    .line 40
    return-object v0

    #@28
    .line 41
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 42
    #@2a
    .line 43
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v0

    #@30
    .line 49
    invoke-interface {v0}, Lax/xc/rb;->l0()J

    .line 50
    .line 51
    #@33
    .line 52
    move-result-wide v0

    #@34
    .line 53
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v0

    #@38
    .line 57
    return-object v0

    #@39
    .line 58
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 59
    #@3b
    .line 60
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v0

    #@41
    .line 66
    invoke-interface {v0}, Lax/xc/rb;->B()J

    .line 67
    .line 68
    #@44
    .line 69
    move-result-wide v0

    #@45
    .line 70
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v0

    #@49
    .line 74
    return-object v0

    #@4a
    .line 75
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 76
    #@4c
    .line 77
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v0

    #@52
    .line 83
    invoke-interface {v0}, Lax/xc/rb;->L()Ljava/lang/String;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v0

    #@56
    .line 87
    return-object v0

    #@57
    .line 88
    :pswitch_4
    sget-object v0, Lax/xc/mc;->X:Lax/xc/mc;

    .line 89
    #@59
    .line 90
    iget-object v0, v0, Lax/xc/mc;->q:Lax/mf/u;

    .line 91
    #@5b
    .line 92
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v0

    #@5f
    .line 96
    check-cast v0, Lax/xc/nc;

    .line 97
    #@61
    .line 98
    invoke-interface {v0}, Lax/xc/nc;->a()Z

    .line 99
    .line 100
    #@64
    .line 101
    move-result v0

    #@65
    .line 102
    new-instance v1, Ljava/lang/Boolean;

    .line 103
    #@67
    .line 104
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 105
    .line 106
    #@6a
    .line 107
    return-object v1

    #@6b
    .line 108
    nop

    #@6c
    .line 109
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
