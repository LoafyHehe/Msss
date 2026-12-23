# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 13 registers

.class public final Lax/bd/r3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/l9;

.field public final synthetic Y:Lax/bd/e4;

.field public final synthetic q:Lax/bd/h0;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/h0;Lax/bd/l9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/r3;->q:Lax/bd/h0;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/r3;->X:Lax/bd/l9;

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/r3;->Y:Lax/bd/e4;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/r3;->Y:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    const-string v1, "_cmp"

    .line 6
    #@6
    .line 7
    iget-object v2, p0, Lax/bd/r3;->q:Lax/bd/h0;

    .line 8
    #@8
    .line 9
    iget-object v3, v2, Lax/bd/h0;->q:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_2

    .line 16
    #@10
    .line 17
    iget-object v5, v2, Lax/bd/h0;->X:Lax/bd/f0;

    .line 18
    #@12
    .line 19
    if-eqz v5, :cond_2

    .line 20
    #@14
    .line 21
    iget-object v1, v5, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 22
    #@16
    .line 23
    invoke-virtual {v1}, Landroid/os/BaseBundle;->size()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v3

    #@1a
    .line 27
    if-nez v3, :cond_0

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_0
    const-string v3, "_cis"

    .line 31
    #@1f
    .line 32
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v1

    #@23
    .line 36
    const-string v3, "referrer broadcast"

    .line 37
    #@25
    .line 38
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result v3

    #@29
    .line 42
    if-nez v3, :cond_1

    .line 43
    #@2b
    .line 44
    const-string v3, "referrer API"

    .line 45
    #@2d
    .line 46
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    #@30
    .line 49
    move-result v1

    #@31
    .line 50
    if-eqz v1, :cond_2

    .line 51
    #@33
    .line 52
    :cond_1
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v1

    #@37
    .line 56
    iget-object v1, v1, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 57
    #@39
    .line 58
    invoke-virtual {v2}, Lax/bd/h0;->toString()Ljava/lang/String;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v3

    #@3d
    .line 62
    const-string v4, "Event has been filtered "

    .line 63
    #@3f
    .line 64
    invoke-virtual {v1, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    new-instance v3, Lax/bd/h0;

    .line 68
    #@44
    .line 69
    iget-object v6, v2, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 70
    #@46
    .line 71
    iget-wide v7, v2, Lax/bd/h0;->Z:J

    .line 72
    #@48
    .line 73
    const-string v4, "_cmpx"

    .line 74
    #@4a
    .line 75
    invoke-direct/range {v3 .. v8}, Lax/bd/h0;-><init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V

    .line 76
    .line 77
    #@4d
    .line 78
    move-object v2, v3

    #@4e
    .line 79
    :cond_2
    :goto_0
    iget-object v1, v2, Lax/bd/h0;->q:Ljava/lang/String;

    .line 80
    #@50
    .line 81
    iget-object v3, v0, Lax/bd/b9;->q:Lax/bd/u2;

    .line 82
    #@52
    .line 83
    iget-object v4, v0, Lax/bd/b9;->p0:Lax/bd/e9;

    .line 84
    #@54
    .line 85
    invoke-static {v3}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 86
    .line 87
    #@57
    .line 88
    iget-object v5, p0, Lax/bd/r3;->X:Lax/bd/l9;

    .line 89
    #@59
    .line 90
    iget-object v6, v5, Lax/bd/l9;->q:Ljava/lang/String;

    .line 91
    #@5b
    .line 92
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    #@5e
    .line 95
    move-result v7

    #@5f
    .line 96
    if-eqz v7, :cond_3

    .line 97
    #@61
    .line 98
    const/4 v3, 0x0

    #@62
    .line 99
    goto :goto_1

    #@63
    .line 100
    :cond_3
    iget-object v3, v3, Lax/bd/u2;->s0:Lax/bd/o2;

    .line 101
    #@65
    .line 102
    invoke-virtual {v3, v6}, Lax/a0/k;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v3

    #@69
    .line 106
    check-cast v3, Lax/xc/s0;

    .line 107
    #@6b
    .line 108
    :goto_1
    if-eqz v3, :cond_8

    .line 109
    #@6d
    .line 110
    :try_start_0
    iget-object v6, v3, Lax/xc/s0;->c:Lax/xc/c;

    .line 111
    #@6f
    .line 112
    invoke-static {v4}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 113
    .line 114
    #@72
    .line 115
    iget-object v7, v2, Lax/bd/h0;->X:Lax/bd/f0;

    .line 116
    #@74
    .line 117
    invoke-virtual {v7}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v7

    #@78
    .line 121
    const/4 v8, 0x1

    #@79
    .line 122
    invoke-static {v8, v7}, Lax/bd/e9;->T(ZLandroid/os/Bundle;)Ljava/util/HashMap;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v7

    #@7d
    .line 126
    sget-object v8, Lax/bd/m4;->Z:[Ljava/lang/String;

    .line 127
    #@7f
    .line 128
    sget-object v9, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 129
    #@81
    .line 130
    invoke-static {v1, v8, v9}, Lax/bd/k0;->l(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    #@84
    .line 133
    move-result-object v8

    #@85
    .line 134
    if-eqz v8, :cond_4

    .line 135
    #@87
    .line 136
    goto :goto_2

    #@88
    .line 137
    :cond_4
    move-object v8, v1

    #@89
    .line 138
    :goto_2
    new-instance v9, Lax/xc/b;

    .line 139
    #@8b
    .line 140
    iget-wide v10, v2, Lax/bd/h0;->Z:J

    .line 141
    #@8d
    .line 142
    invoke-direct {v9, v7, v8, v10, v11}, Lax/xc/b;-><init>(Ljava/util/HashMap;Ljava/lang/String;J)V

    .line 143
    .line 144
    #@90
    .line 145
    invoke-virtual {v3, v9}, Lax/xc/s0;->a(Lax/xc/b;)Z

    .line 146
    .line 147
    #@93
    .line 148
    move-result v3
    :try_end_0
    .catch Lax/xc/n1; {:try_start_0 .. :try_end_0} :catch_0

    #@94
    .line 149
    if-nez v3, :cond_5

    .line 150
    #@96
    .line 151
    goto :goto_5

    #@97
    .line 152
    :cond_5
    iget-object v3, v6, Lax/xc/c;->b:Lax/xc/b;

    .line 153
    #@99
    .line 154
    iget-object v7, v6, Lax/xc/c;->a:Lax/xc/b;

    .line 155
    #@9b
    .line 156
    invoke-virtual {v3, v7}, Lax/xc/b;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    #@9e
    .line 159
    move-result v3

    #@9f
    .line 160
    if-nez v3, :cond_6

    .line 161
    #@a1
    .line 162
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 163
    .line 164
    #@a4
    .line 165
    move-result-object v2

    #@a5
    .line 166
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 167
    #@a7
    .line 168
    const-string v3, "EES edited event"

    .line 169
    #@a9
    .line 170
    invoke-virtual {v2, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-static {v4}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 174
    .line 175
    #@af
    .line 176
    iget-object v1, v6, Lax/xc/c;->b:Lax/xc/b;

    .line 177
    #@b1
    .line 178
    invoke-static {v1}, Lax/bd/e9;->m(Lax/xc/b;)Lax/bd/h0;

    .line 179
    .line 180
    #@b4
    .line 181
    move-result-object v1

    #@b5
    .line 182
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 183
    .line 184
    #@b8
    .line 185
    invoke-virtual {v0, v1, v5}, Lax/bd/b9;->j(Lax/bd/h0;Lax/bd/l9;)V

    .line 186
    .line 187
    #@bb
    .line 188
    goto :goto_3

    #@bc
    .line 189
    :cond_6
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 190
    .line 191
    #@bf
    .line 192
    invoke-virtual {v0, v2, v5}, Lax/bd/b9;->j(Lax/bd/h0;Lax/bd/l9;)V

    .line 193
    .line 194
    #@c2
    .line 195
    :goto_3
    iget-object v1, v6, Lax/xc/c;->c:Ljava/util/ArrayList;

    .line 196
    #@c4
    .line 197
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 198
    .line 199
    #@c7
    .line 200
    move-result v1

    #@c8
    .line 201
    if-nez v1, :cond_7

    .line 202
    #@ca
    .line 203
    iget-object v1, v6, Lax/xc/c;->c:Ljava/util/ArrayList;

    .line 204
    #@cc
    .line 205
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 206
    .line 207
    #@cf
    .line 208
    move-result v2

    #@d0
    .line 209
    const/4 v3, 0x0

    #@d1
    .line 210
    :goto_4
    if-ge v3, v2, :cond_7

    .line 211
    #@d3
    .line 212
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    #@d6
    .line 215
    move-result-object v6

    #@d7
    .line 216
    add-int/lit8 v3, v3, 0x1

    .line 217
    #@d9
    .line 218
    check-cast v6, Lax/xc/b;

    .line 219
    #@db
    .line 220
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 221
    .line 222
    #@de
    .line 223
    move-result-object v7

    #@df
    .line 224
    iget-object v7, v7, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 225
    #@e1
    .line 226
    iget-object v8, v6, Lax/xc/b;->a:Ljava/lang/String;

    .line 227
    #@e3
    .line 228
    const-string v9, "EES logging created event"

    .line 229
    #@e5
    .line 230
    invoke-virtual {v7, v8, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    #@e8
    .line 233
    invoke-static {v4}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 234
    .line 235
    #@eb
    .line 236
    invoke-static {v6}, Lax/bd/e9;->m(Lax/xc/b;)Lax/bd/h0;

    .line 237
    .line 238
    #@ee
    .line 239
    move-result-object v6

    #@ef
    .line 240
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 241
    .line 242
    #@f2
    .line 243
    invoke-virtual {v0, v6, v5}, Lax/bd/b9;->j(Lax/bd/h0;Lax/bd/l9;)V

    .line 244
    .line 245
    #@f5
    .line 246
    goto :goto_4

    #@f6
    .line 247
    :cond_7
    return-void

    #@f7
    .line 248
    :catch_0
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 249
    .line 250
    #@fa
    .line 251
    move-result-object v3

    #@fb
    .line 252
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 253
    #@fd
    .line 254
    iget-object v4, v5, Lax/bd/l9;->X:Ljava/lang/String;

    .line 255
    #@ff
    .line 256
    const-string v6, "EES error. appId, eventName"

    .line 257
    #@101
    .line 258
    invoke-virtual {v3, v6, v4, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 259
    .line 260
    #@104
    .line 261
    :goto_5
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 262
    .line 263
    #@107
    .line 264
    move-result-object v3

    #@108
    .line 265
    iget-object v3, v3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 266
    #@10a
    .line 267
    const-string v4, "EES was not applied to event"

    .line 268
    #@10c
    .line 269
    invoke-virtual {v3, v1, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 270
    .line 271
    #@10f
    .line 272
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 273
    .line 274
    #@112
    .line 275
    invoke-virtual {v0, v2, v5}, Lax/bd/b9;->j(Lax/bd/h0;Lax/bd/l9;)V

    .line 276
    .line 277
    #@115
    .line 278
    return-void

    #@116
    .line 279
    :cond_8
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 280
    .line 281
    #@119
    .line 282
    move-result-object v1

    #@11a
    .line 283
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 284
    #@11c
    .line 285
    iget-object v3, v5, Lax/bd/l9;->q:Ljava/lang/String;

    .line 286
    #@11e
    .line 287
    const-string v4, "EES not loaded for"

    .line 288
    #@120
    .line 289
    invoke-virtual {v1, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    #@123
    .line 292
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 293
    .line 294
    #@126
    .line 295
    invoke-virtual {v0, v2, v5}, Lax/bd/b9;->j(Lax/bd/h0;Lax/bd/l9;)V

    .line 296
    .line 297
    #@129
    .line 298
    return-void
.end method
