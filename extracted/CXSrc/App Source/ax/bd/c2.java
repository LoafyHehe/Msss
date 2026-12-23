# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 10 registers

.class public final Lax/bd/c2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/e2;Z)V
    .locals 0

    #@0
    .line 1
    const/4 p2, 0x0

    #@1
    .line 2
    iput-byte p2, p0, Lax/bd/c2;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/c2;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 10
    iput-byte p2, p0, Lax/bd/c2;->q:B

    #@2
    iput-object p1, p0, Lax/bd/c2;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/c2;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    iget-object v2, p0, Lax/bd/c2;->X:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    #@8
    .line 9
    check-cast v2, Lax/wc/u;

    .line 10
    #@a
    .line 11
    new-instance v0, Lorg/json/JSONObject;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iget-object v3, v2, Lax/wc/u;->a:Landroid/app/Application;

    .line 17
    #@11
    .line 18
    :try_start_0
    const-string v4, "app_name"

    .line 19
    #@13
    .line 20
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v5

    #@17
    .line 24
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v6

    #@1b
    .line 28
    invoke-virtual {v5, v6}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v5

    #@1f
    .line 32
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v5

    #@23
    .line 36
    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 37
    .line 38
    #@26
    .line 39
    const-string v4, "app_icon"

    .line 40
    #@28
    .line 41
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v5

    #@2c
    .line 45
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v3

    #@30
    .line 49
    invoke-virtual {v5, v3}, Landroid/content/pm/PackageManager;->getApplicationIcon(Landroid/content/pm/ApplicationInfo;)Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v3

    #@34
    .line 53
    if-nez v3, :cond_0

    .line 54
    #@36
    .line 55
    const/4 v1, 0x0

    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_0
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v5

    #@3c
    .line 61
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v6

    #@40
    .line 65
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 66
    #@42
    .line 67
    invoke-static {v5, v6, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v5

    #@46
    .line 71
    new-instance v6, Landroid/graphics/Canvas;

    .line 72
    #@48
    .line 73
    invoke-direct {v6, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 74
    .line 75
    #@4b
    .line 76
    invoke-virtual {v6}, Landroid/graphics/Canvas;->getWidth()I

    .line 77
    .line 78
    #@4e
    .line 79
    move-result v7

    #@4f
    .line 80
    invoke-virtual {v6}, Landroid/graphics/Canvas;->getHeight()I

    .line 81
    .line 82
    #@52
    .line 83
    move-result v8

    #@53
    .line 84
    invoke-virtual {v3, v1, v1, v7, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 85
    .line 86
    #@56
    .line 87
    invoke-virtual {v3, v6}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 88
    .line 89
    #@59
    .line 90
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 91
    #@5b
    .line 92
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 93
    .line 94
    #@5e
    .line 95
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 96
    #@60
    .line 97
    const/16 v6, 0x64

    .line 98
    #@62
    .line 99
    invoke-virtual {v5, v3, v6, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 100
    .line 101
    #@65
    .line 102
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v1

    #@69
    .line 106
    const/4 v3, 0x2

    #@6a
    .line 107
    invoke-static {v1, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-object v1

    #@6e
    .line 111
    const-string v3, "data:image/png;base64,"

    .line 112
    #@70
    .line 113
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    #@73
    .line 116
    move-result-object v1

    #@74
    .line 117
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v1

    #@78
    .line 121
    :goto_0
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 122
    .line 123
    #@7b
    .line 124
    new-instance v1, Lorg/json/JSONObject;

    .line 125
    #@7d
    .line 126
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 127
    .line 128
    #@80
    .line 129
    iget-object v3, v2, Lax/wc/u;->h:Lax/wc/i;

    .line 130
    #@82
    .line 131
    invoke-virtual {v3}, Lax/wc/i;->a()Ljava/util/HashMap;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v4

    #@86
    .line 135
    invoke-virtual {v4}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 136
    .line 137
    #@89
    .line 138
    move-result-object v4

    #@8a
    .line 139
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object v4

    #@8e
    .line 143
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    #@91
    .line 146
    move-result v5

    #@92
    .line 147
    if-eqz v5, :cond_1

    .line 148
    #@94
    .line 149
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    #@97
    .line 152
    move-result-object v5

    #@98
    .line 153
    check-cast v5, Ljava/lang/String;

    .line 154
    #@9a
    .line 155
    invoke-virtual {v3}, Lax/wc/i;->a()Ljava/util/HashMap;

    .line 156
    .line 157
    #@9d
    .line 158
    move-result-object v6

    #@9e
    .line 159
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    #@a1
    .line 162
    move-result-object v6

    #@a2
    .line 163
    invoke-virtual {v1, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 164
    .line 165
    #@a5
    .line 166
    goto :goto_1

    #@a6
    .line 167
    :cond_1
    const-string v3, "stored_infos_map"

    .line 168
    #@a8
    .line 169
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 170
    .line 171
    #@ab
    .line 172
    :catch_0
    iget-object v1, v2, Lax/wc/u;->g:Lax/wc/m;

    .line 173
    #@ad
    .line 174
    iget-object v1, v1, Lax/wc/m;->g:Lax/wc/r;

    .line 175
    #@af
    .line 176
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object v0

    #@b3
    .line 180
    const-string v2, "UMP_configureFormWithAppAssets"

    .line 181
    #@b5
    .line 182
    invoke-virtual {v1, v2, v0}, Lax/wc/r;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    #@b8
    .line 185
    return-void

    #@b9
    .line 186
    :pswitch_0
    check-cast v2, Lax/bd/k7;

    .line 187
    #@bb
    .line 188
    iget-object v0, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 189
    #@bd
    .line 190
    check-cast v0, Lax/bd/d3;

    .line 191
    #@bf
    .line 192
    iget-object v3, v2, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 193
    #@c1
    .line 194
    if-nez v3, :cond_2

    .line 195
    #@c3
    .line 196
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 197
    #@c5
    .line 198
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 199
    .line 200
    #@c8
    .line 201
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 202
    #@ca
    .line 203
    const-string v1, "Failed to send storage consent settings to service"

    .line 204
    #@cc
    .line 205
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 206
    .line 207
    #@cf
    .line 208
    goto :goto_2

    #@d0
    .line 209
    :cond_2
    :try_start_1
    invoke-virtual {v2, v1}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 210
    .line 211
    #@d3
    .line 212
    move-result-object v1

    #@d4
    .line 213
    invoke-interface {v3, v1}, Lax/bd/e1;->Y0(Lax/bd/l9;)V

    .line 214
    .line 215
    #@d7
    .line 216
    invoke-virtual {v2}, Lax/bd/k7;->v()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 217
    .line 218
    #@da
    .line 219
    goto :goto_2

    #@db
    .line 220
    :catch_1
    move-exception v1

    #@dc
    .line 221
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 222
    #@de
    .line 223
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 224
    .line 225
    #@e1
    .line 226
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 227
    #@e3
    .line 228
    const-string v2, "Failed to send storage consent settings to the service"

    .line 229
    #@e5
    .line 230
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    #@e8
    .line 233
    :goto_2
    return-void

    #@e9
    .line 234
    :pswitch_1
    check-cast v2, Lax/bd/e2;

    .line 235
    #@eb
    .line 236
    iget-object v0, v2, Lax/bd/e2;->a:Lax/bd/b9;

    .line 237
    #@ed
    .line 238
    invoke-virtual {v0}, Lax/bd/b9;->L()V

    .line 239
    .line 240
    #@f0
    .line 241
    return-void

    #@f1
    .line 242
    nop

    #@f2
    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
