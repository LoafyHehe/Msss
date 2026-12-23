# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 8 methods • 0 annotations • max 11 registers

.class public final synthetic Lax/bd/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;
.implements Lax/pg/a;


# static fields
.field public static final synthetic X:Lax/bd/p0;

.field public static final synthetic Y:Lax/bd/p0;

.field public static final synthetic Z:Lax/bd/p0;

.field public static final synthetic n0:Lax/bd/p0;

.field public static final synthetic o0:Lax/bd/p0;

.field public static final synthetic p0:Lax/bd/p0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/p0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/p0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/p0;->X:Lax/bd/p0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/p0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/p0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/p0;->Y:Lax/bd/p0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/p0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/p0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/p0;->Z:Lax/bd/p0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/p0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/p0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/p0;->n0:Lax/bd/p0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/p0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/p0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/p0;->o0:Lax/bd/p0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/p0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/p0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/p0;->p0:Lax/bd/p0;

    .line 48
    #@30
    .line 49
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/p0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static b(Lax/gq/i0;)Lax/c0/d;
    .locals 4

    #@0
    .line 1
    const-string v0, "Deferred.asListenableFuture"

    .line 2
    #@2
    .line 3
    new-instance v1, Lax/c0/b;

    .line 4
    #@4
    .line 5
    invoke-direct {v1}, Lax/c0/b;-><init>()V

    .line 6
    .line 7
    #@7
    .line 8
    new-instance v2, Lax/c0/d;

    .line 9
    #@9
    .line 10
    invoke-direct {v2, v1}, Lax/c0/d;-><init>(Lax/c0/b;)V

    .line 11
    .line 12
    #@c
    .line 13
    iput-object v2, v1, Lax/c0/b;->b:Lax/c0/d;

    .line 14
    #@e
    .line 15
    const-class v3, Lax/y0/e;

    .line 16
    #@10
    .line 17
    iput-object v3, v1, Lax/c0/b;->a:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    :try_start_0
    new-instance v3, Lax/x4/a;

    .line 20
    #@14
    .line 21
    invoke-direct {v3, v1, p0}, Lax/x4/a;-><init>(Lax/c0/b;Lax/gq/i0;)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {p0, v3}, Lax/gq/i1;->r(Lax/wp/l;)Lax/gq/n0;

    .line 25
    .line 26
    #@1a
    .line 27
    iput-object v0, v1, Lax/c0/b;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    #@1c
    .line 29
    return-object v2

    #@1d
    .line 30
    :catch_0
    move-exception p0

    #@1e
    .line 31
    iget-object v0, v2, Lax/c0/d;->X:Lax/c0/d$a;

    .line 32
    #@20
    .line 33
    invoke-virtual {v0, p0}, Lax/c0/a;->p(Ljava/lang/Throwable;)Z

    .line 34
    .line 35
    #@23
    .line 36
    return-object v2
.end method

.method public static final c(Landroid/content/Context;)V
    .locals 10

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    const-string v0, "androidx.work.workdb"

    .line 5
    #@5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    #@c
    .line 13
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    #@e
    .line 15
    const/16 v3, 0x17

    .line 16
    #@10
    .line 17
    if-lt v2, v3, :cond_8

    .line 18
    #@12
    .line 19
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v1

    #@16
    .line 23
    if-eqz v1, :cond_8

    .line 24
    #@18
    .line 25
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v1

    #@1c
    .line 29
    sget-object v4, Lax/x5/v;->a:Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    const-string v5, "Migrating WorkDatabase to the no-backup directory"

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, v4, v5}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    if-lt v2, v3, :cond_4

    .line 37
    #@25
    .line 38
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v1

    #@29
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    #@2c
    .line 45
    if-ge v2, v3, :cond_0

    .line 46
    #@2e
    .line 47
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object p0

    #@32
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    #@35
    .line 54
    goto :goto_0

    #@36
    .line 55
    :cond_0
    new-instance v2, Ljava/io/File;

    .line 56
    #@38
    .line 57
    sget-object v3, Lax/x5/a;->a:Lax/x5/a;

    .line 58
    #@3a
    .line 59
    invoke-virtual {v3, p0}, Lax/x5/a;->a(Landroid/content/Context;)Ljava/io/File;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object p0

    #@3e
    .line 63
    invoke-direct {v2, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    move-object p0, v2

    #@42
    .line 67
    :goto_0
    sget-object v0, Lax/x5/v;->b:[Ljava/lang/String;

    .line 68
    #@44
    .line 69
    array-length v2, v0

    #@45
    .line 70
    invoke-static {v2}, Lax/kp/w;->f(I)I

    .line 71
    .line 72
    #@48
    .line 73
    move-result v2

    #@49
    .line 74
    const/16 v3, 0x10

    .line 75
    #@4b
    .line 76
    if-ge v2, v3, :cond_1

    .line 77
    #@4d
    .line 78
    const/16 v2, 0x10

    .line 79
    #@4f
    .line 80
    :cond_1
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 81
    #@51
    .line 82
    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 83
    .line 84
    #@54
    .line 85
    array-length v2, v0

    #@55
    .line 86
    const/4 v4, 0x0

    #@56
    .line 87
    :goto_1
    if-ge v4, v2, :cond_2

    .line 88
    #@58
    .line 89
    aget-object v5, v0, v4

    .line 90
    #@5a
    .line 91
    new-instance v6, Ljava/io/File;

    .line 92
    #@5c
    .line 93
    new-instance v7, Ljava/lang/StringBuilder;

    .line 94
    #@5e
    .line 95
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    #@61
    .line 98
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v8

    #@65
    .line 102
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    #@68
    .line 105
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    #@6b
    .line 108
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v7

    #@6f
    .line 112
    invoke-direct {v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    #@72
    .line 115
    new-instance v7, Ljava/io/File;

    .line 116
    #@74
    .line 117
    new-instance v8, Ljava/lang/StringBuilder;

    .line 118
    #@76
    .line 119
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    #@79
    .line 122
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v9

    #@7d
    .line 126
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    #@80
    .line 129
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    #@83
    .line 132
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object v5

    #@87
    .line 136
    invoke-direct {v7, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    #@8a
    .line 139
    invoke-interface {v3, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    #@8d
    .line 142
    add-int/lit8 v4, v4, 0x1

    .line 143
    #@8f
    .line 144
    goto :goto_1

    #@90
    .line 145
    :cond_2
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 146
    .line 147
    #@93
    .line 148
    move-result v0

    #@94
    .line 149
    if-eqz v0, :cond_3

    .line 150
    #@96
    .line 151
    invoke-static {v1, p0}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 152
    .line 153
    #@99
    .line 154
    move-result-object p0

    #@9a
    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    #@9d
    .line 158
    goto :goto_2

    #@9e
    .line 159
    :cond_3
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 160
    #@a0
    .line 161
    invoke-direct {v0, v3}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 162
    .line 163
    #@a3
    .line 164
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    #@a6
    .line 167
    move-object p0, v0

    #@a7
    .line 168
    goto :goto_2

    #@a8
    .line 169
    :cond_4
    sget-object p0, Lax/kp/s;->q:Lax/kp/s;

    .line 170
    #@aa
    .line 171
    :goto_2
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object p0

    #@ae
    .line 175
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object p0

    #@b2
    .line 179
    :cond_5
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    #@b5
    .line 182
    move-result v0

    #@b6
    .line 183
    if-eqz v0, :cond_8

    .line 184
    #@b8
    .line 185
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    #@bb
    .line 188
    move-result-object v0

    #@bc
    .line 189
    check-cast v0, Ljava/util/Map$Entry;

    .line 190
    #@be
    .line 191
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 192
    .line 193
    #@c1
    .line 194
    move-result-object v1

    #@c2
    .line 195
    check-cast v1, Ljava/io/File;

    .line 196
    #@c4
    .line 197
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v0

    #@c8
    .line 201
    check-cast v0, Ljava/io/File;

    .line 202
    #@ca
    .line 203
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 204
    .line 205
    #@cd
    .line 206
    move-result v2

    #@ce
    .line 207
    if-eqz v2, :cond_5

    .line 208
    #@d0
    .line 209
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 210
    .line 211
    #@d3
    .line 212
    move-result v2

    #@d4
    .line 213
    if-eqz v2, :cond_6

    .line 214
    #@d6
    .line 215
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 216
    .line 217
    #@d9
    .line 218
    move-result-object v2

    #@da
    .line 219
    sget-object v3, Lax/x5/v;->a:Ljava/lang/String;

    .line 220
    #@dc
    .line 221
    new-instance v4, Ljava/lang/StringBuilder;

    .line 222
    #@de
    .line 223
    const-string v5, "Over-writing contents of "

    .line 224
    #@e0
    .line 225
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    #@e3
    .line 228
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    #@e6
    .line 231
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v4

    #@ea
    .line 235
    invoke-virtual {v2, v3, v4}, Lax/w5/g;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    #@ed
    .line 238
    :cond_6
    invoke-virtual {v1, v0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 239
    .line 240
    #@f0
    .line 241
    move-result v2

    #@f1
    .line 242
    if-eqz v2, :cond_7

    .line 243
    #@f3
    .line 244
    new-instance v2, Ljava/lang/StringBuilder;

    .line 245
    #@f5
    .line 246
    const-string v3, "Migrated "

    .line 247
    #@f7
    .line 248
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    #@fa
    .line 251
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    #@fd
    .line 254
    const-string v1, "to "

    .line 255
    #@ff
    .line 256
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    #@102
    .line 259
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    #@105
    .line 262
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    #@108
    .line 265
    move-result-object v0

    #@109
    .line 266
    goto :goto_4

    #@10a
    .line 267
    :cond_7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 268
    #@10c
    .line 269
    const-string v3, "Renaming "

    .line 270
    #@10e
    .line 271
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 272
    .line 273
    #@111
    .line 274
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    #@114
    .line 277
    const-string v1, " to "

    .line 278
    #@116
    .line 279
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    #@119
    .line 282
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    #@11c
    .line 285
    const-string v0, " failed"

    .line 286
    #@11e
    .line 287
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    #@121
    .line 290
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    #@124
    .line 293
    move-result-object v0

    #@125
    .line 294
    :goto_4
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 295
    .line 296
    #@128
    .line 297
    move-result-object v1

    #@129
    .line 298
    sget-object v2, Lax/x5/v;->a:Ljava/lang/String;

    .line 299
    #@12b
    .line 300
    invoke-virtual {v1, v2, v0}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    #@12e
    .line 303
    goto :goto_3

    #@12f
    .line 304
    :cond_8
    return-void
.end method

.method public static e(Lax/sc/j0;)Lax/sc/j0;
    .locals 1

    #@0
    .line 1
    instance-of v0, p0, Lax/sc/m0;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_2

    .line 4
    #@4
    .line 5
    instance-of v0, p0, Lax/sc/k0;

    .line 6
    #@6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    #@8
    .line 9
    return-object p0

    #@9
    .line 10
    :cond_0
    instance-of v0, p0, Ljava/io/Serializable;

    .line 11
    #@b
    .line 12
    if-eqz v0, :cond_1

    .line 13
    #@d
    .line 14
    new-instance v0, Lax/sc/k0;

    .line 15
    #@f
    .line 16
    invoke-direct {v0, p0}, Lax/sc/k0;-><init>(Lax/sc/j0;)V

    .line 17
    .line 18
    #@12
    .line 19
    return-object v0

    #@13
    .line 20
    :cond_1
    new-instance v0, Lax/sc/m0;

    .line 21
    #@15
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    #@18
    .line 25
    iput-object p0, v0, Lax/sc/m0;->q:Lax/sc/j0;

    .line 26
    #@1a
    .line 27
    return-object v0

    #@1b
    .line 28
    :cond_2
    return-object p0
.end method

.method public static f(B)Z
    .locals 1

    #@0
    .line 1
    const/16 v0, -0x41

    .line 2
    #@2
    .line 3
    if-le p0, v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 p0, 0x1

    #@5
    .line 6
    return p0

    #@6
    .line 7
    :cond_0
    const/4 p0, 0x0

    #@7
    .line 8
    return p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/p0;->q:B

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
    invoke-interface {v0}, Lax/xc/gd;->c()Z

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
    sget-object v0, Lax/xc/de;->X:Lax/xc/de;

    .line 26
    #@1a
    .line 27
    iget-object v0, v0, Lax/xc/de;->q:Lax/mf/u;

    .line 28
    #@1c
    .line 29
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    check-cast v0, Lax/xc/ee;

    .line 34
    #@22
    .line 35
    invoke-interface {v0}, Lax/xc/ee;->a()Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result v0

    #@26
    .line 39
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    return-object v0

    #@2b
    .line 44
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 45
    #@2d
    .line 46
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v0

    #@33
    .line 52
    invoke-interface {v0}, Lax/xc/rb;->n()Ljava/lang/String;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v0

    #@37
    .line 56
    return-object v0

    #@38
    .line 57
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 58
    #@3a
    .line 59
    sget-object v0, Lax/xc/cd;->X:Lax/xc/cd;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v0}, Lax/xc/cd;->a()Lax/xc/dd;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v0

    #@40
    .line 65
    invoke-interface {v0}, Lax/xc/dd;->d()D

    .line 66
    .line 67
    #@43
    .line 68
    move-result-wide v0

    #@44
    .line 69
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v0

    #@48
    .line 73
    return-object v0

    #@49
    .line 74
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 75
    #@4b
    .line 76
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 77
    #@4d
    .line 78
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v0

    #@51
    .line 82
    invoke-interface {v0}, Lax/xc/rb;->b0()J

    .line 83
    .line 84
    #@54
    .line 85
    move-result-wide v0

    #@55
    .line 86
    long-to-int v1, v0

    #@56
    .line 87
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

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
    invoke-interface {v0}, Lax/xc/rb;->c()Ljava/lang/String;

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
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;
    .locals 3

    #@0
    .line 1
    array-length v0, p1

    #@1
    .line 2
    const/16 v1, 0x400

    .line 3
    #@3
    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    #@5
    .line 6
    return-object p1

    #@6
    .line 7
    :cond_0
    new-array v0, v1, [Ljava/lang/StackTraceElement;

    .line 8
    #@8
    .line 9
    const/4 v1, 0x0

    #@9
    .line 10
    const/16 v2, 0x200

    .line 11
    #@b
    .line 12
    invoke-static {p1, v1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 13
    .line 14
    #@e
    .line 15
    array-length v1, p1

    #@f
    .line 16
    sub-int/2addr v1, v2

    #@10
    .line 17
    invoke-static {p1, v1, v0, v2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    #@13
    .line 20
    return-object v0
.end method
