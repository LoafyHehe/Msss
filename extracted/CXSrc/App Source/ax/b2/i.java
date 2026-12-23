# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 14 registers

.class public final Lax/b2/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/HashMap;

.field public static final b:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/b2/i;->a:Ljava/util/HashMap;

    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    #@9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    sput-object v0, Lax/b2/i;->b:Ljava/util/HashMap;

    .line 14
    #@e
    .line 15
    return-void
.end method

.method public static a(Ljava/lang/reflect/Constructor;Lax/b2/e;)Landroidx/lifecycle/b;
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    :try_start_0
    new-array v0, v0, [Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    aput-object p1, v0, v2

    .line 7
    #@7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0

    #@b
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    #@e
    .line 15
    check-cast p0, Landroidx/lifecycle/b;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    #@10
    .line 17
    return-object p0

    #@11
    .line 18
    :catch_0
    move-exception p0

    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :catch_1
    move-exception p0

    #@14
    .line 21
    goto :goto_1

    #@15
    .line 22
    :catch_2
    move-exception p0

    #@16
    .line 23
    goto :goto_2

    #@17
    .line 24
    :goto_0
    invoke-static {p0}, Lax/d0/g;->j(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-object v1

    #@1b
    .line 28
    :goto_1
    invoke-static {p0}, Lax/d0/g;->j(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    #@1e
    .line 31
    return-object v1

    #@1f
    .line 32
    :goto_2
    invoke-static {p0}, Lax/d0/g;->j(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    #@22
    .line 35
    return-object v1
.end method

.method public static b(Ljava/lang/Class;)I
    .locals 13

    #@0
    .line 1
    sget-object v0, Lax/b2/i;->a:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 8
    #@8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    #@a
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result p0

    #@e
    .line 15
    return p0

    #@f
    .line 16
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    const/4 v2, 0x1

    #@14
    .line 21
    if-nez v1, :cond_1

    .line 22
    #@16
    .line 23
    goto/16 :goto_a

    .line 24
    #@18
    .line 25
    :cond_1
    const/4 v1, 0x0

    #@19
    .line 26
    const/4 v3, 0x0

    #@1a
    .line 27
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v4

    #@1e
    .line 31
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v5

    #@22
    .line 35
    if-eqz v4, :cond_2

    .line 36
    #@24
    .line 37
    invoke-virtual {v4}, Ljava/lang/Package;->getName()Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v4

    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :catch_0
    move-exception p0

    #@2a
    .line 43
    goto :goto_3

    #@2b
    .line 44
    :catch_1
    nop

    #@2c
    .line 45
    goto :goto_4

    #@2d
    .line 46
    :cond_2
    const-string v4, ""

    .line 47
    #@2f
    .line 48
    :goto_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    #@35
    .line 54
    move-result v6

    #@36
    .line 55
    if-nez v6, :cond_3

    .line 56
    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_3
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    #@3c
    .line 61
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v6

    #@40
    .line 65
    add-int/2addr v6, v2

    #@41
    .line 66
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v5

    #@45
    .line 70
    :goto_1
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    #@48
    .line 73
    const-string v6, "."

    .line 74
    #@4a
    .line 75
    const-string v7, "_"

    .line 76
    #@4c
    .line 77
    invoke-static {v5, v6, v7}, Lax/eq/i;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v5

    #@50
    .line 81
    const-string v6, "_LifecycleAdapter"

    .line 82
    #@52
    .line 83
    invoke-virtual {v5, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v5

    #@56
    .line 87
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 88
    .line 89
    #@59
    .line 90
    move-result v6

    #@5a
    .line 91
    if-nez v6, :cond_4

    .line 92
    #@5c
    .line 93
    goto :goto_2

    #@5d
    .line 94
    :cond_4
    new-instance v6, Ljava/lang/StringBuilder;

    .line 95
    #@5f
    .line 96
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    #@62
    .line 99
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    #@65
    .line 102
    const/16 v4, 0x2e

    .line 103
    #@67
    .line 104
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    #@6a
    .line 107
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    #@6d
    .line 110
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v5

    #@71
    .line 114
    :goto_2
    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v4

    #@75
    .line 118
    new-array v5, v2, [Ljava/lang/Class;

    .line 119
    #@77
    .line 120
    aput-object p0, v5, v1

    .line 121
    #@79
    .line 122
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v4

    #@7d
    .line 126
    invoke-virtual {v4}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    .line 127
    .line 128
    #@80
    .line 129
    move-result v5

    #@81
    .line 130
    if-nez v5, :cond_5

    .line 131
    #@83
    .line 132
    invoke-virtual {v4, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    .line 134
    #@86
    .line 135
    goto :goto_5

    #@87
    .line 136
    :goto_3
    invoke-static {p0}, Lax/d0/g;->j(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    #@8a
    .line 139
    return v1

    #@8b
    .line 140
    :goto_4
    move-object v4, v3

    #@8c
    .line 141
    :cond_5
    :goto_5
    const/4 v5, 0x2

    #@8d
    .line 142
    sget-object v6, Lax/b2/i;->b:Ljava/util/HashMap;

    .line 143
    #@8f
    .line 144
    if-eqz v4, :cond_6

    .line 145
    #@91
    .line 146
    invoke-static {v4}, Lax/a0/c;->j(Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    #@94
    .line 149
    move-result-object v1

    #@95
    .line 150
    invoke-virtual {v6, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    #@98
    .line 153
    :goto_6
    const/4 v2, 0x2

    #@99
    .line 154
    goto/16 :goto_a

    .line 155
    #@9b
    .line 156
    :cond_6
    sget-object v4, Landroidx/lifecycle/a;->c:Landroidx/lifecycle/a;

    .line 157
    #@9d
    .line 158
    iget-object v7, v4, Landroidx/lifecycle/a;->b:Ljava/util/HashMap;

    .line 159
    #@9f
    .line 160
    invoke-virtual {v7, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v8

    #@a3
    .line 164
    check-cast v8, Ljava/lang/Boolean;

    .line 165
    #@a5
    .line 166
    if-eqz v8, :cond_7

    .line 167
    #@a7
    .line 168
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    #@aa
    .line 171
    move-result v4

    #@ab
    .line 172
    goto :goto_8

    #@ac
    .line 173
    :cond_7
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 174
    .line 175
    #@af
    .line 176
    move-result-object v8
    :try_end_1
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_1 .. :try_end_1} :catch_2

    #@b0
    .line 177
    array-length v9, v8

    #@b1
    .line 178
    const/4 v10, 0x0

    #@b2
    .line 179
    :goto_7
    if-ge v10, v9, :cond_9

    .line 180
    #@b4
    .line 181
    aget-object v11, v8, v10

    .line 182
    #@b6
    .line 183
    const-class v12, Landroidx/lifecycle/i;

    .line 184
    #@b8
    .line 185
    invoke-virtual {v11, v12}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 186
    .line 187
    #@bb
    .line 188
    move-result-object v11

    #@bc
    .line 189
    check-cast v11, Landroidx/lifecycle/i;

    .line 190
    #@be
    .line 191
    if-eqz v11, :cond_8

    .line 192
    #@c0
    .line 193
    invoke-virtual {v4, p0, v8}, Landroidx/lifecycle/a;->a(Ljava/lang/Class;[Ljava/lang/reflect/Method;)Landroidx/lifecycle/a$a;

    .line 194
    .line 195
    #@c3
    .line 196
    const/4 v4, 0x1

    #@c4
    .line 197
    goto :goto_8

    #@c5
    .line 198
    :cond_8
    add-int/lit8 v10, v10, 0x1

    .line 199
    #@c7
    .line 200
    goto :goto_7

    #@c8
    .line 201
    :cond_9
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 202
    #@ca
    .line 203
    invoke-virtual {v7, p0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    #@cd
    .line 206
    const/4 v4, 0x0

    #@ce
    .line 207
    :goto_8
    if-eqz v4, :cond_a

    .line 208
    #@d0
    .line 209
    goto :goto_a

    #@d1
    .line 210
    :cond_a
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 211
    .line 212
    #@d4
    .line 213
    move-result-object v4

    #@d5
    .line 214
    const-class v7, Lax/b2/e;

    .line 215
    #@d7
    .line 216
    if-eqz v4, :cond_c

    .line 217
    #@d9
    .line 218
    invoke-virtual {v7, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 219
    .line 220
    #@dc
    .line 221
    move-result v8

    #@dd
    .line 222
    if-eqz v8, :cond_c

    .line 223
    #@df
    .line 224
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    #@e2
    .line 227
    invoke-static {v4}, Lax/b2/i;->b(Ljava/lang/Class;)I

    .line 228
    .line 229
    #@e5
    .line 230
    move-result v3

    #@e6
    .line 231
    if-ne v3, v2, :cond_b

    .line 232
    #@e8
    .line 233
    goto :goto_a

    #@e9
    .line 234
    :cond_b
    new-instance v3, Ljava/util/ArrayList;

    .line 235
    #@eb
    .line 236
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    #@ee
    .line 239
    move-result-object v4

    #@ef
    .line 240
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    #@f2
    .line 243
    check-cast v4, Ljava/util/Collection;

    .line 244
    #@f4
    .line 245
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 246
    .line 247
    #@f7
    .line 248
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    .line 249
    .line 250
    #@fa
    .line 251
    move-result-object v4

    #@fb
    .line 252
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    #@fe
    .line 255
    array-length v8, v4

    #@ff
    .line 256
    :goto_9
    if-ge v1, v8, :cond_10

    .line 257
    #@101
    .line 258
    aget-object v9, v4, v1

    .line 259
    #@103
    .line 260
    if-eqz v9, :cond_f

    .line 261
    #@105
    .line 262
    invoke-virtual {v7, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 263
    .line 264
    #@108
    .line 265
    move-result v10

    #@109
    .line 266
    if-eqz v10, :cond_f

    .line 267
    #@10b
    .line 268
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    #@10e
    .line 271
    invoke-static {v9}, Lax/b2/i;->b(Ljava/lang/Class;)I

    .line 272
    .line 273
    #@111
    .line 274
    move-result v10

    #@112
    .line 275
    if-ne v10, v2, :cond_d

    .line 276
    #@114
    .line 277
    goto :goto_a

    #@115
    .line 278
    :cond_d
    if-nez v3, :cond_e

    .line 279
    #@117
    .line 280
    new-instance v3, Ljava/util/ArrayList;

    .line 281
    #@119
    .line 282
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 283
    .line 284
    #@11c
    .line 285
    :cond_e
    invoke-virtual {v6, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    .line 287
    #@11f
    .line 288
    move-result-object v9

    #@120
    .line 289
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    #@123
    .line 292
    check-cast v9, Ljava/util/Collection;

    .line 293
    #@125
    .line 294
    invoke-interface {v3, v9}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 295
    .line 296
    #@128
    .line 297
    :cond_f
    add-int/lit8 v1, v1, 0x1

    .line 298
    #@12a
    .line 299
    goto :goto_9

    #@12b
    .line 300
    :cond_10
    if-eqz v3, :cond_11

    .line 301
    #@12d
    .line 302
    invoke-virtual {v6, p0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    #@130
    .line 305
    goto/16 :goto_6

    .line 306
    #@132
    .line 307
    :cond_11
    :goto_a
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 308
    .line 309
    #@135
    .line 310
    move-result-object v1

    #@136
    .line 311
    invoke-virtual {v0, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    #@139
    .line 314
    return v2

    #@13a
    .line 315
    :catch_2
    move-exception p0

    #@13b
    .line 316
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 317
    #@13d
    .line 318
    const-string v1, "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor."

    .line 319
    #@13f
    .line 320
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 321
    .line 322
    #@142
    .line 323
    throw v0
.end method
