# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 16 registers

.class public final Lax/bd/g2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroid/os/Bundle;

.field public c:Landroid/os/Bundle;

.field public final synthetic d:Lax/bd/k2;


# direct methods
.method public constructor <init>(Lax/bd/k2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/g2;->d:Lax/bd/k2;

    .line 5
    #@5
    .line 6
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/g2;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    new-instance p1, Landroid/os/Bundle;

    .line 12
    #@c
    .line 13
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object p1, p0, Lax/bd/g2;->b:Landroid/os/Bundle;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 13

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/g2;->d:Lax/bd/k2;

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
    iget-object v2, p0, Lax/bd/g2;->c:Landroid/os/Bundle;

    .line 8
    #@8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    #@a
    .line 11
    goto/16 :goto_6

    .line 12
    #@c
    .line 13
    :cond_0
    iget-object v2, p0, Lax/bd/g2;->a:Ljava/lang/String;

    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    const/4 v3, 0x0

    #@13
    .line 20
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    if-eqz v0, :cond_b

    .line 25
    #@19
    .line 26
    :try_start_0
    new-instance v2, Landroid/os/Bundle;

    .line 27
    #@1b
    .line 28
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 29
    .line 30
    #@1e
    .line 31
    new-instance v4, Lorg/json/JSONArray;

    .line 32
    #@20
    .line 33
    invoke-direct {v4, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    const/4 v0, 0x0

    #@24
    .line 37
    const/4 v5, 0x0

    #@25
    .line 38
    :goto_0
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 39
    .line 40
    #@28
    .line 41
    move-result v6
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    #@29
    .line 42
    if-ge v5, v6, :cond_a

    .line 43
    #@2b
    .line 44
    :try_start_1
    invoke-virtual {v4, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v6

    #@2f
    .line 48
    const-string v7, "n"

    .line 49
    #@31
    .line 50
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v7

    #@35
    .line 54
    const-string v8, "t"

    .line 55
    #@37
    .line 56
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v8

    #@3b
    .line 60
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v9
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    #@3f
    .line 64
    const/16 v10, 0x64

    .line 65
    #@41
    .line 66
    const-string v11, "v"

    .line 67
    #@43
    .line 68
    if-eq v9, v10, :cond_7

    .line 69
    #@45
    .line 70
    const/16 v10, 0x6c

    .line 71
    #@47
    .line 72
    if-eq v9, v10, :cond_6

    .line 73
    #@49
    .line 74
    const/16 v10, 0x73

    .line 75
    #@4b
    .line 76
    if-eq v9, v10, :cond_5

    .line 77
    #@4d
    .line 78
    const/16 v10, 0xd18

    .line 79
    #@4f
    .line 80
    if-eq v9, v10, :cond_3

    .line 81
    #@51
    .line 82
    const/16 v10, 0xd75

    .line 83
    #@53
    .line 84
    if-eq v9, v10, :cond_1

    .line 85
    #@55
    .line 86
    goto/16 :goto_3

    .line 87
    #@57
    .line 88
    :cond_1
    const-string v9, "la"

    .line 89
    #@59
    .line 90
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    #@5c
    .line 93
    move-result v9

    #@5d
    .line 94
    if-eqz v9, :cond_8

    .line 95
    #@5f
    .line 96
    :try_start_2
    invoke-static {}, Lax/xc/fd;->a()V

    .line 97
    .line 98
    #@62
    .line 99
    iget-object v8, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 100
    #@64
    .line 101
    sget-object v9, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 102
    #@66
    .line 103
    invoke-virtual {v8, v3, v9}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 104
    .line 105
    #@69
    .line 106
    move-result v8

    #@6a
    .line 107
    if-eqz v8, :cond_9

    .line 108
    #@6c
    .line 109
    new-instance v8, Lorg/json/JSONArray;

    .line 110
    #@6e
    .line 111
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v6

    #@72
    .line 115
    invoke-direct {v8, v6}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    #@75
    .line 118
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 119
    .line 120
    #@78
    .line 121
    move-result v6

    #@79
    .line 122
    new-array v9, v6, [J

    .line 123
    #@7b
    .line 124
    const/4 v10, 0x0

    #@7c
    .line 125
    :goto_1
    if-ge v10, v6, :cond_2

    .line 126
    #@7e
    .line 127
    invoke-virtual {v8, v10}, Lorg/json/JSONArray;->optLong(I)J

    .line 128
    .line 129
    #@81
    .line 130
    move-result-wide v11

    #@82
    .line 131
    aput-wide v11, v9, v10

    .line 132
    #@84
    .line 133
    add-int/lit8 v10, v10, 0x1

    .line 134
    #@86
    .line 135
    goto :goto_1

    #@87
    .line 136
    :cond_2
    invoke-virtual {v2, v7, v9}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    .line 137
    .line 138
    #@8a
    .line 139
    goto/16 :goto_4

    .line 140
    #@8c
    .line 141
    :cond_3
    const-string v9, "ia"

    .line 142
    #@8e
    .line 143
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    #@91
    .line 146
    move-result v9

    #@92
    .line 147
    if-eqz v9, :cond_8

    .line 148
    #@94
    .line 149
    :try_start_3
    invoke-static {}, Lax/xc/fd;->a()V

    .line 150
    .line 151
    #@97
    .line 152
    iget-object v8, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 153
    #@99
    .line 154
    sget-object v9, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 155
    #@9b
    .line 156
    invoke-virtual {v8, v3, v9}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 157
    .line 158
    #@9e
    .line 159
    move-result v8

    #@9f
    .line 160
    if-eqz v8, :cond_9

    .line 161
    #@a1
    .line 162
    new-instance v8, Lorg/json/JSONArray;

    .line 163
    #@a3
    .line 164
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    #@a6
    .line 167
    move-result-object v6

    #@a7
    .line 168
    invoke-direct {v8, v6}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    #@aa
    .line 171
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 172
    .line 173
    #@ad
    .line 174
    move-result v6

    #@ae
    .line 175
    new-array v9, v6, [I

    .line 176
    #@b0
    .line 177
    const/4 v10, 0x0

    #@b1
    .line 178
    :goto_2
    if-ge v10, v6, :cond_4

    .line 179
    #@b3
    .line 180
    invoke-virtual {v8, v10}, Lorg/json/JSONArray;->optInt(I)I

    .line 181
    .line 182
    #@b6
    .line 183
    move-result v11

    #@b7
    .line 184
    aput v11, v9, v10

    .line 185
    #@b9
    .line 186
    add-int/lit8 v10, v10, 0x1

    .line 187
    #@bb
    .line 188
    goto :goto_2

    #@bc
    .line 189
    :cond_4
    invoke-virtual {v2, v7, v9}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_0

    .line 190
    .line 191
    #@bf
    .line 192
    goto :goto_4

    #@c0
    .line 193
    :cond_5
    const-string v9, "s"

    .line 194
    #@c2
    .line 195
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    #@c5
    .line 198
    move-result v9

    #@c6
    .line 199
    if-eqz v9, :cond_8

    .line 200
    #@c8
    .line 201
    :try_start_4
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    #@cb
    .line 204
    move-result-object v6

    #@cc
    .line 205
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_0

    .line 206
    .line 207
    #@cf
    .line 208
    goto :goto_4

    #@d0
    .line 209
    :cond_6
    const-string v9, "l"

    .line 210
    #@d2
    .line 211
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    #@d5
    .line 214
    move-result v9

    #@d6
    .line 215
    if-eqz v9, :cond_8

    .line 216
    #@d8
    .line 217
    :try_start_5
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    #@db
    .line 220
    move-result-object v6

    #@dc
    .line 221
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 222
    .line 223
    #@df
    .line 224
    move-result-wide v8

    #@e0
    .line 225
    invoke-virtual {v2, v7, v8, v9}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_0

    .line 226
    .line 227
    #@e3
    .line 228
    goto :goto_4

    #@e4
    .line 229
    :cond_7
    const-string v9, "d"

    .line 230
    #@e6
    .line 231
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    #@e9
    .line 234
    move-result v9

    #@ea
    .line 235
    if-eqz v9, :cond_8

    .line 236
    #@ec
    .line 237
    :try_start_6
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    #@ef
    .line 240
    move-result-object v6

    #@f0
    .line 241
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 242
    .line 243
    #@f3
    .line 244
    move-result-wide v8

    #@f4
    .line 245
    invoke-virtual {v2, v7, v8, v9}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 246
    .line 247
    #@f7
    .line 248
    goto :goto_4

    #@f8
    .line 249
    :cond_8
    :goto_3
    iget-object v6, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 250
    #@fa
    .line 251
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 252
    .line 253
    #@fd
    .line 254
    iget-object v6, v6, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 255
    #@ff
    .line 256
    const-string v7, "Unrecognized persisted bundle type. Type"

    .line 257
    #@101
    .line 258
    invoke-virtual {v6, v8, v7}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_6 .. :try_end_6} :catch_0

    .line 259
    .line 260
    #@104
    .line 261
    goto :goto_4

    #@105
    .line 262
    :catch_0
    :try_start_7
    iget-object v6, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 263
    #@107
    .line 264
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 265
    .line 266
    #@10a
    .line 267
    iget-object v6, v6, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 268
    #@10c
    .line 269
    const-string v7, "Error reading value from SharedPreferences. Value dropped"

    .line 270
    #@10e
    .line 271
    invoke-virtual {v6, v7}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 272
    .line 273
    #@111
    .line 274
    :cond_9
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 275
    #@113
    .line 276
    goto/16 :goto_0

    .line 277
    #@115
    .line 278
    :cond_a
    iput-object v2, p0, Lax/bd/g2;->c:Landroid/os/Bundle;
    :try_end_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_1

    .line 279
    #@117
    .line 280
    goto :goto_5

    #@118
    .line 281
    :catch_1
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 282
    #@11a
    .line 283
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 284
    .line 285
    #@11d
    .line 286
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 287
    #@11f
    .line 288
    const-string v1, "Error loading bundle from SharedPreferences. Values will be lost"

    .line 289
    #@121
    .line 290
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 291
    .line 292
    #@124
    .line 293
    :cond_b
    :goto_5
    iget-object v0, p0, Lax/bd/g2;->c:Landroid/os/Bundle;

    .line 294
    #@126
    .line 295
    if-nez v0, :cond_c

    .line 296
    #@128
    .line 297
    iget-object v0, p0, Lax/bd/g2;->b:Landroid/os/Bundle;

    .line 298
    #@12a
    .line 299
    iput-object v0, p0, Lax/bd/g2;->c:Landroid/os/Bundle;

    .line 300
    #@12c
    .line 301
    :cond_c
    :goto_6
    new-instance v0, Landroid/os/Bundle;

    .line 302
    #@12e
    .line 303
    iget-object v1, p0, Lax/bd/g2;->c:Landroid/os/Bundle;

    .line 304
    #@130
    .line 305
    invoke-static {v1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 306
    .line 307
    #@133
    .line 308
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 309
    .line 310
    #@136
    .line 311
    return-object v0
.end method

.method public final b(Landroid/os/Bundle;)V
    .locals 14

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/g2;->d:Lax/bd/k2;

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
    if-nez p1, :cond_0

    .line 8
    #@8
    .line 9
    new-instance p1, Landroid/os/Bundle;

    .line 10
    #@a
    .line 11
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    new-instance v2, Landroid/os/Bundle;

    .line 16
    #@10
    .line 17
    invoke-direct {v2, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 18
    .line 19
    #@13
    .line 20
    move-object p1, v2

    #@14
    .line 21
    :goto_0
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    invoke-virtual {p1}, Landroid/os/BaseBundle;->size()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v2

    #@20
    .line 33
    iget-object v3, p0, Lax/bd/g2;->a:Ljava/lang/String;

    .line 34
    #@22
    .line 35
    if-nez v2, :cond_1

    .line 36
    #@24
    .line 37
    invoke-interface {v0, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 38
    .line 39
    #@27
    .line 40
    goto/16 :goto_4

    .line 41
    #@29
    .line 42
    :cond_1
    new-instance v2, Lorg/json/JSONArray;

    .line 43
    #@2b
    .line 44
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 45
    .line 46
    #@2e
    .line 47
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v4

    #@32
    .line 51
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v4

    #@36
    .line 55
    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v5

    #@3a
    .line 59
    if-eqz v5, :cond_c

    .line 60
    #@3c
    .line 61
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v5

    #@40
    .line 65
    check-cast v5, Ljava/lang/String;

    .line 66
    #@42
    .line 67
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v6

    #@46
    .line 71
    if-eqz v6, :cond_2

    .line 72
    #@48
    .line 73
    :try_start_0
    new-instance v7, Lorg/json/JSONObject;

    .line 74
    #@4a
    .line 75
    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 76
    .line 77
    #@4d
    .line 78
    const-string v8, "n"

    .line 79
    #@4f
    .line 80
    invoke-virtual {v7, v8, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 81
    .line 82
    #@52
    .line 83
    invoke-static {}, Lax/xc/fd;->a()V

    .line 84
    .line 85
    #@55
    .line 86
    iget-object v5, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 87
    #@57
    .line 88
    sget-object v8, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 89
    #@59
    .line 90
    const/4 v9, 0x0

    #@5a
    .line 91
    invoke-virtual {v5, v9, v8}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 92
    .line 93
    #@5d
    .line 94
    move-result v5
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    #@5e
    .line 95
    const-string v8, "Cannot serialize bundle value to SharedPreferences. Type"

    .line 96
    #@60
    .line 97
    const-string v9, "d"

    .line 98
    #@62
    .line 99
    const-string v10, "l"

    .line 100
    #@64
    .line 101
    const-string v11, "s"

    .line 102
    #@66
    .line 103
    const-string v12, "v"

    .line 104
    #@68
    .line 105
    const-string v13, "t"

    .line 106
    #@6a
    .line 107
    if-eqz v5, :cond_8

    .line 108
    #@6c
    .line 109
    :try_start_1
    instance-of v5, v6, Ljava/lang/String;

    .line 110
    #@6e
    .line 111
    if-eqz v5, :cond_3

    .line 112
    #@70
    .line 113
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    #@73
    .line 116
    move-result-object v5

    #@74
    .line 117
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 118
    .line 119
    #@77
    .line 120
    invoke-virtual {v7, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 121
    .line 122
    #@7a
    .line 123
    goto/16 :goto_2

    .line 124
    #@7c
    .line 125
    :catch_0
    move-exception v5

    #@7d
    .line 126
    goto/16 :goto_3

    .line 127
    #@7f
    .line 128
    :cond_3
    instance-of v5, v6, Ljava/lang/Long;

    .line 129
    #@81
    .line 130
    if-eqz v5, :cond_4

    .line 131
    #@83
    .line 132
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object v5

    #@87
    .line 136
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 137
    .line 138
    #@8a
    .line 139
    invoke-virtual {v7, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 140
    .line 141
    #@8d
    .line 142
    goto :goto_2

    #@8e
    .line 143
    :cond_4
    instance-of v5, v6, [I

    .line 144
    #@90
    .line 145
    if-eqz v5, :cond_5

    .line 146
    #@92
    .line 147
    check-cast v6, [I

    .line 148
    #@94
    .line 149
    invoke-static {v6}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 150
    .line 151
    #@97
    .line 152
    move-result-object v5

    #@98
    .line 153
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 154
    .line 155
    #@9b
    .line 156
    const-string v5, "ia"

    .line 157
    #@9d
    .line 158
    invoke-virtual {v7, v13, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 159
    .line 160
    #@a0
    .line 161
    goto :goto_2

    #@a1
    .line 162
    :cond_5
    instance-of v5, v6, [J

    .line 163
    #@a3
    .line 164
    if-eqz v5, :cond_6

    .line 165
    #@a5
    .line 166
    check-cast v6, [J

    .line 167
    #@a7
    .line 168
    invoke-static {v6}, Ljava/util/Arrays;->toString([J)Ljava/lang/String;

    .line 169
    .line 170
    #@aa
    .line 171
    move-result-object v5

    #@ab
    .line 172
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 173
    .line 174
    #@ae
    .line 175
    const-string v5, "la"

    .line 176
    #@b0
    .line 177
    invoke-virtual {v7, v13, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 178
    .line 179
    #@b3
    .line 180
    goto :goto_2

    #@b4
    .line 181
    :cond_6
    instance-of v5, v6, Ljava/lang/Double;

    .line 182
    #@b6
    .line 183
    if-eqz v5, :cond_7

    .line 184
    #@b8
    .line 185
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    #@bb
    .line 188
    move-result-object v5

    #@bc
    .line 189
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 190
    .line 191
    #@bf
    .line 192
    invoke-virtual {v7, v13, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 193
    .line 194
    #@c2
    .line 195
    goto :goto_2

    #@c3
    .line 196
    :cond_7
    iget-object v5, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 197
    #@c5
    .line 198
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 199
    .line 200
    #@c8
    .line 201
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 202
    #@ca
    .line 203
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    #@cd
    .line 206
    move-result-object v6

    #@ce
    .line 207
    invoke-virtual {v5, v6, v8}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    #@d1
    .line 210
    goto/16 :goto_1

    .line 211
    #@d3
    .line 212
    :cond_8
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 213
    .line 214
    #@d6
    .line 215
    move-result-object v5

    #@d7
    .line 216
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 217
    .line 218
    #@da
    .line 219
    instance-of v5, v6, Ljava/lang/String;

    .line 220
    #@dc
    .line 221
    if-eqz v5, :cond_9

    .line 222
    #@de
    .line 223
    invoke-virtual {v7, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 224
    .line 225
    #@e1
    .line 226
    goto :goto_2

    #@e2
    .line 227
    :cond_9
    instance-of v5, v6, Ljava/lang/Long;

    .line 228
    #@e4
    .line 229
    if-eqz v5, :cond_a

    .line 230
    #@e6
    .line 231
    invoke-virtual {v7, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 232
    .line 233
    #@e9
    .line 234
    goto :goto_2

    #@ea
    .line 235
    :cond_a
    instance-of v5, v6, Ljava/lang/Double;

    .line 236
    #@ec
    .line 237
    if-eqz v5, :cond_b

    .line 238
    #@ee
    .line 239
    invoke-virtual {v7, v13, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 240
    .line 241
    #@f1
    .line 242
    :goto_2
    invoke-virtual {v2, v7}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 243
    .line 244
    #@f4
    .line 245
    goto/16 :goto_1

    .line 246
    #@f6
    .line 247
    :cond_b
    iget-object v5, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 248
    #@f8
    .line 249
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 250
    .line 251
    #@fb
    .line 252
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 253
    #@fd
    .line 254
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    #@100
    .line 257
    move-result-object v6

    #@101
    .line 258
    invoke-virtual {v5, v6, v8}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 259
    .line 260
    #@104
    .line 261
    goto/16 :goto_1

    .line 262
    #@106
    .line 263
    :goto_3
    iget-object v6, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 264
    #@108
    .line 265
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 266
    .line 267
    #@10b
    .line 268
    iget-object v6, v6, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 269
    #@10d
    .line 270
    const-string v7, "Cannot serialize bundle value to SharedPreferences"

    .line 271
    #@10f
    .line 272
    invoke-virtual {v6, v5, v7}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    #@112
    .line 275
    goto/16 :goto_1

    .line 276
    #@114
    .line 277
    :cond_c
    invoke-virtual {v2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 278
    .line 279
    #@117
    .line 280
    move-result-object v1

    #@118
    .line 281
    invoke-interface {v0, v3, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 282
    .line 283
    #@11b
    .line 284
    :goto_4
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 285
    .line 286
    #@11e
    .line 287
    iput-object p1, p0, Lax/bd/g2;->c:Landroid/os/Bundle;

    .line 288
    #@120
    .line 289
    return-void
.end method
