# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 12 fields • 3 methods • 0 annotations • max 34 registers

.class public final Lax/bd/m4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final X:[Ljava/lang/String;

.field public static final Y:[Ljava/lang/String;

.field public static final Z:[Ljava/lang/String;

.field public static final n0:[Ljava/lang/String;

.field public static final synthetic o0:Lax/bd/m4;

.field public static final synthetic p0:Lax/bd/m4;

.field public static final synthetic q0:Lax/bd/m4;

.field public static final synthetic r0:Lax/bd/m4;

.field public static final synthetic s0:Lax/bd/m4;

.field public static final synthetic t0:Lax/bd/m4;

.field public static final synthetic u0:Lax/bd/m4;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 34

    #@0
    .line 1
    const-string v32, "app_background"

    .line 2
    #@2
    .line 3
    const-string v33, "firebase_campaign"

    .line 4
    #@4
    .line 5
    const-string v1, "ad_activeview"

    .line 6
    #@6
    .line 7
    const-string v2, "ad_click"

    .line 8
    #@8
    .line 9
    const-string v3, "ad_exposure"

    .line 10
    #@a
    .line 11
    const-string v4, "ad_query"

    .line 12
    #@c
    .line 13
    const-string v5, "ad_reward"

    .line 14
    #@e
    .line 15
    const-string v6, "adunit_exposure"

    .line 16
    #@10
    .line 17
    const-string v7, "app_clear_data"

    .line 18
    #@12
    .line 19
    const-string v8, "app_exception"

    .line 20
    #@14
    .line 21
    const-string v9, "app_remove"

    .line 22
    #@16
    .line 23
    const-string v10, "app_store_refund"

    .line 24
    #@18
    .line 25
    const-string v11, "app_store_subscription_cancel"

    .line 26
    #@1a
    .line 27
    const-string v12, "app_store_subscription_convert"

    .line 28
    #@1c
    .line 29
    const-string v13, "app_store_subscription_renew"

    .line 30
    #@1e
    .line 31
    const-string v14, "app_upgrade"

    .line 32
    #@20
    .line 33
    const-string v15, "app_update"

    .line 34
    #@22
    .line 35
    const-string v16, "ga_campaign"

    .line 36
    #@24
    .line 37
    const-string v17, "error"

    .line 38
    #@26
    .line 39
    const-string v18, "first_open"

    .line 40
    #@28
    .line 41
    const-string v19, "first_visit"

    .line 42
    #@2a
    .line 43
    const-string v20, "in_app_purchase"

    .line 44
    #@2c
    .line 45
    const-string v21, "notification_dismiss"

    .line 46
    #@2e
    .line 47
    const-string v22, "notification_foreground"

    .line 48
    #@30
    .line 49
    const-string v23, "notification_open"

    .line 50
    #@32
    .line 51
    const-string v24, "notification_receive"

    .line 52
    #@34
    .line 53
    const-string v25, "os_update"

    .line 54
    #@36
    .line 55
    const-string v26, "session_start"

    .line 56
    #@38
    .line 57
    const-string v27, "session_start_with_rollout"

    .line 58
    #@3a
    .line 59
    const-string v28, "user_engagement"

    .line 60
    #@3c
    .line 61
    const-string v29, "ad_impression"

    .line 62
    #@3e
    .line 63
    const-string v30, "screen_view"

    .line 64
    #@40
    .line 65
    const-string v31, "ga_extra_parameter"

    .line 66
    #@42
    .line 67
    filled-new-array/range {v1 .. v33}, [Ljava/lang/String;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v0

    #@46
    .line 71
    sput-object v0, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 72
    #@48
    .line 73
    const-string v0, "ad_impression"

    .line 74
    #@4a
    .line 75
    filled-new-array {v0}, [Ljava/lang/String;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object v0

    #@4e
    .line 79
    sput-object v0, Lax/bd/m4;->Y:[Ljava/lang/String;

    .line 80
    #@50
    .line 81
    const-string v32, "_ab"

    .line 82
    #@52
    .line 83
    const-string v33, "_cmp"

    .line 84
    #@54
    .line 85
    const-string v1, "_aa"

    .line 86
    #@56
    .line 87
    const-string v2, "_ac"

    .line 88
    #@58
    .line 89
    const-string v3, "_xa"

    .line 90
    #@5a
    .line 91
    const-string v4, "_aq"

    .line 92
    #@5c
    .line 93
    const-string v5, "_ar"

    .line 94
    #@5e
    .line 95
    const-string v6, "_xu"

    .line 96
    #@60
    .line 97
    const-string v7, "_cd"

    .line 98
    #@62
    .line 99
    const-string v8, "_ae"

    .line 100
    #@64
    .line 101
    const-string v9, "_ui"

    .line 102
    #@66
    .line 103
    const-string v10, "app_store_refund"

    .line 104
    #@68
    .line 105
    const-string v11, "app_store_subscription_cancel"

    .line 106
    #@6a
    .line 107
    const-string v12, "app_store_subscription_convert"

    .line 108
    #@6c
    .line 109
    const-string v13, "app_store_subscription_renew"

    .line 110
    #@6e
    .line 111
    const-string v14, "_ug"

    .line 112
    #@70
    .line 113
    const-string v15, "_au"

    .line 114
    #@72
    .line 115
    const-string v16, "_cmp"

    .line 116
    #@74
    .line 117
    const-string v17, "_err"

    .line 118
    #@76
    .line 119
    const-string v18, "_f"

    .line 120
    #@78
    .line 121
    const-string v19, "_v"

    .line 122
    #@7a
    .line 123
    const-string v20, "_iap"

    .line 124
    #@7c
    .line 125
    const-string v21, "_nd"

    .line 126
    #@7e
    .line 127
    const-string v22, "_nf"

    .line 128
    #@80
    .line 129
    const-string v23, "_no"

    .line 130
    #@82
    .line 131
    const-string v24, "_nr"

    .line 132
    #@84
    .line 133
    const-string v25, "_ou"

    .line 134
    #@86
    .line 135
    const-string v26, "_s"

    .line 136
    #@88
    .line 137
    const-string v27, "_ssr"

    .line 138
    #@8a
    .line 139
    const-string v28, "_e"

    .line 140
    #@8c
    .line 141
    const-string v29, "_ai"

    .line 142
    #@8e
    .line 143
    const-string v30, "_vs"

    .line 144
    #@90
    .line 145
    const-string v31, "_ep"

    .line 146
    #@92
    .line 147
    filled-new-array/range {v1 .. v33}, [Ljava/lang/String;

    .line 148
    .line 149
    #@95
    .line 150
    move-result-object v0

    #@96
    .line 151
    sput-object v0, Lax/bd/m4;->Z:[Ljava/lang/String;

    .line 152
    #@98
    .line 153
    const-string v19, "select_content"

    .line 154
    #@9a
    .line 155
    const-string v20, "view_search_results"

    .line 156
    #@9c
    .line 157
    const-string v1, "purchase"

    .line 158
    #@9e
    .line 159
    const-string v2, "refund"

    .line 160
    #@a0
    .line 161
    const-string v3, "add_payment_info"

    .line 162
    #@a2
    .line 163
    const-string v4, "add_shipping_info"

    .line 164
    #@a4
    .line 165
    const-string v5, "add_to_cart"

    .line 166
    #@a6
    .line 167
    const-string v6, "add_to_wishlist"

    .line 168
    #@a8
    .line 169
    const-string v7, "begin_checkout"

    .line 170
    #@aa
    .line 171
    const-string v8, "remove_from_cart"

    .line 172
    #@ac
    .line 173
    const-string v9, "select_item"

    .line 174
    #@ae
    .line 175
    const-string v10, "select_promotion"

    .line 176
    #@b0
    .line 177
    const-string v11, "view_cart"

    .line 178
    #@b2
    .line 179
    const-string v12, "view_item"

    .line 180
    #@b4
    .line 181
    const-string v13, "view_item_list"

    .line 182
    #@b6
    .line 183
    const-string v14, "view_promotion"

    .line 184
    #@b8
    .line 185
    const-string v15, "ecommerce_purchase"

    .line 186
    #@ba
    .line 187
    const-string v16, "purchase_refund"

    .line 188
    #@bc
    .line 189
    const-string v17, "set_checkout_option"

    .line 190
    #@be
    .line 191
    const-string v18, "checkout_progress"

    .line 192
    #@c0
    .line 193
    filled-new-array/range {v1 .. v20}, [Ljava/lang/String;

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-object v0

    #@c4
    .line 197
    sput-object v0, Lax/bd/m4;->n0:[Ljava/lang/String;

    .line 198
    #@c6
    .line 199
    new-instance v0, Lax/bd/m4;

    .line 200
    #@c8
    .line 201
    const/4 v1, 0x1

    #@c9
    .line 202
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 203
    .line 204
    #@cc
    .line 205
    sput-object v0, Lax/bd/m4;->o0:Lax/bd/m4;

    .line 206
    #@ce
    .line 207
    new-instance v0, Lax/bd/m4;

    .line 208
    #@d0
    .line 209
    const/4 v1, 0x2

    #@d1
    .line 210
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 211
    .line 212
    #@d4
    .line 213
    sput-object v0, Lax/bd/m4;->p0:Lax/bd/m4;

    .line 214
    #@d6
    .line 215
    new-instance v0, Lax/bd/m4;

    .line 216
    #@d8
    .line 217
    const/4 v1, 0x3

    #@d9
    .line 218
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 219
    .line 220
    #@dc
    .line 221
    sput-object v0, Lax/bd/m4;->q0:Lax/bd/m4;

    .line 222
    #@de
    .line 223
    new-instance v0, Lax/bd/m4;

    .line 224
    #@e0
    .line 225
    const/4 v1, 0x4

    #@e1
    .line 226
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 227
    .line 228
    #@e4
    .line 229
    sput-object v0, Lax/bd/m4;->r0:Lax/bd/m4;

    .line 230
    #@e6
    .line 231
    new-instance v0, Lax/bd/m4;

    .line 232
    #@e8
    .line 233
    const/4 v1, 0x5

    #@e9
    .line 234
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 235
    .line 236
    #@ec
    .line 237
    sput-object v0, Lax/bd/m4;->s0:Lax/bd/m4;

    .line 238
    #@ee
    .line 239
    new-instance v0, Lax/bd/m4;

    .line 240
    #@f0
    .line 241
    const/4 v1, 0x6

    #@f1
    .line 242
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 243
    .line 244
    #@f4
    .line 245
    sput-object v0, Lax/bd/m4;->t0:Lax/bd/m4;

    .line 246
    #@f6
    .line 247
    new-instance v0, Lax/bd/m4;

    .line 248
    #@f8
    .line 249
    const/4 v1, 0x7

    #@f9
    .line 250
    invoke-direct {v0, v1}, Lax/bd/m4;-><init>(B)V

    .line 251
    .line 252
    #@fc
    .line 253
    sput-object v0, Lax/bd/m4;->u0:Lax/bd/m4;

    .line 254
    #@fe
    .line 255
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/m4;->q:B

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
    iget-byte v0, p0, Lax/bd/m4;->q:B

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
    invoke-interface {v0}, Lax/xc/gd;->b()Z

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
    invoke-interface {v0}, Lax/xc/rb;->g0()Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v0

    #@22
    .line 35
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v0

    #@26
    .line 39
    return-object v0

    #@27
    .line 40
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 41
    #@29
    .line 42
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v0

    #@2f
    .line 48
    invoke-interface {v0}, Lax/xc/rb;->o()J

    .line 49
    .line 50
    #@32
    .line 51
    move-result-wide v0

    #@33
    .line 52
    long-to-int v1, v0

    #@34
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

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
    invoke-interface {v0}, Lax/xc/rb;->y()J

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
    invoke-interface {v0}, Lax/xc/rb;->H()J

    .line 84
    .line 85
    #@55
    .line 86
    move-result-wide v0

    #@56
    .line 87
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v0

    #@5a
    .line 91
    return-object v0

    #@5b
    .line 92
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 93
    #@5d
    .line 94
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 95
    #@5f
    .line 96
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v0

    #@63
    .line 100
    invoke-interface {v0}, Lax/xc/rb;->C()Ljava/lang/String;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v0

    #@67
    .line 104
    return-object v0

    #@68
    .line 105
    :pswitch_5
    sget-object v0, Lax/xc/dc;->X:Lax/xc/dc;

    .line 106
    #@6a
    .line 107
    iget-object v0, v0, Lax/xc/dc;->q:Lax/mf/u;

    .line 108
    #@6c
    .line 109
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v0

    #@70
    .line 113
    check-cast v0, Lax/xc/ec;

    .line 114
    #@72
    .line 115
    invoke-interface {v0}, Lax/xc/ec;->b()Z

    .line 116
    .line 117
    #@75
    .line 118
    move-result v0

    #@76
    .line 119
    new-instance v1, Ljava/lang/Boolean;

    .line 120
    #@78
    .line 121
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 122
    .line 123
    #@7b
    .line 124
    return-object v1

    #@7c
    .line 125
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
