# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 4 methods • 1 annotations • max 29 registers

.class public abstract Lax/a0/q;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:[J

.field public b:[Ljava/lang/Object;

.field public c:[Ljava/lang/Object;

.field public d:I


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-eqz p1, :cond_0

    .line 3
    #@3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v1

    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    const/4 v1, 0x0

    #@9
    .line 10
    :goto_0
    const v2, -0x3361d2af    # -8.293031E7f

    .line 11
    .line 12
    #@c
    .line 13
    mul-int v1, v1, v2

    .line 14
    #@e
    .line 15
    shl-int/lit8 v2, v1, 0x10

    .line 16
    #@10
    .line 17
    xor-int/2addr v1, v2

    #@11
    .line 18
    and-int/lit8 v2, v1, 0x7f

    .line 19
    #@13
    .line 20
    iget v3, p0, Lax/a0/q;->d:I

    .line 21
    #@15
    .line 22
    ushr-int/lit8 v1, v1, 0x7

    .line 23
    #@17
    .line 24
    :goto_1
    and-int/2addr v1, v3

    #@18
    .line 25
    iget-object v4, p0, Lax/a0/q;->a:[J

    .line 26
    #@1a
    .line 27
    shr-int/lit8 v5, v1, 0x3

    .line 28
    #@1c
    .line 29
    and-int/lit8 v6, v1, 0x7

    .line 30
    #@1e
    .line 31
    shl-int/lit8 v6, v6, 0x3

    .line 32
    #@20
    .line 33
    aget-wide v7, v4, v5

    .line 34
    #@22
    .line 35
    ushr-long/2addr v7, v6

    #@23
    .line 36
    add-int/lit8 v5, v5, 0x1

    .line 37
    #@25
    .line 38
    aget-wide v9, v4, v5

    .line 39
    #@27
    .line 40
    rsub-int/lit8 v4, v6, 0x40

    .line 41
    #@29
    .line 42
    shl-long v4, v9, v4

    .line 43
    #@2b
    .line 44
    int-to-long v9, v6

    #@2c
    .line 45
    neg-long v9, v9

    #@2d
    .line 46
    const/16 v6, 0x3f

    .line 47
    #@2f
    .line 48
    shr-long/2addr v9, v6

    #@30
    .line 49
    and-long/2addr v4, v9

    #@31
    .line 50
    or-long/2addr v4, v7

    #@32
    .line 51
    int-to-long v6, v2

    #@33
    .line 52
    const-wide v8, 0x101010101010101L

    .line 53
    .line 54
    .line 55
    .line 56
    #@38
    .line 57
    mul-long v6, v6, v8

    .line 58
    #@3a
    .line 59
    xor-long/2addr v6, v4

    #@3b
    .line 60
    sub-long v8, v6, v8

    .line 61
    #@3d
    .line 62
    not-long v6, v6

    #@3e
    .line 63
    and-long/2addr v6, v8

    #@3f
    .line 64
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 65
    .line 66
    .line 67
    .line 68
    #@44
    .line 69
    and-long/2addr v6, v8

    #@45
    .line 70
    :goto_2
    const-wide/16 v10, 0x0

    .line 71
    #@47
    .line 72
    cmp-long v12, v6, v10

    .line 73
    #@49
    .line 74
    if-eqz v12, :cond_2

    .line 75
    #@4b
    .line 76
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 77
    .line 78
    #@4e
    .line 79
    move-result v10

    #@4f
    .line 80
    shr-int/lit8 v10, v10, 0x3

    .line 81
    #@51
    .line 82
    add-int/2addr v10, v1

    #@52
    .line 83
    and-int/2addr v10, v3

    #@53
    .line 84
    iget-object v11, p0, Lax/a0/q;->b:[Ljava/lang/Object;

    .line 85
    #@55
    .line 86
    aget-object v11, v11, v10

    .line 87
    #@57
    .line 88
    invoke-static {v11, p1}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    #@5a
    .line 91
    move-result v11

    #@5b
    .line 92
    if-eqz v11, :cond_1

    .line 93
    #@5d
    .line 94
    goto :goto_3

    #@5e
    .line 95
    :cond_1
    const-wide/16 v10, 0x1

    .line 96
    #@60
    .line 97
    sub-long v10, v6, v10

    .line 98
    #@62
    .line 99
    and-long/2addr v6, v10

    #@63
    .line 100
    goto :goto_2

    #@64
    .line 101
    :cond_2
    not-long v6, v4

    #@65
    .line 102
    const/4 v12, 0x6

    #@66
    .line 103
    shl-long/2addr v6, v12

    #@67
    .line 104
    and-long/2addr v4, v6

    #@68
    .line 105
    and-long/2addr v4, v8

    #@69
    .line 106
    cmp-long v6, v4, v10

    .line 107
    #@6b
    .line 108
    if-eqz v6, :cond_4

    .line 109
    #@6d
    .line 110
    const/4 v10, -0x1

    #@6e
    .line 111
    :goto_3
    if-ltz v10, :cond_3

    .line 112
    #@70
    .line 113
    iget-object p1, p0, Lax/a0/q;->c:[Ljava/lang/Object;

    .line 114
    #@72
    .line 115
    aget-object p1, p1, v10

    .line 116
    #@74
    .line 117
    return-object p1

    #@75
    .line 118
    :cond_3
    const/4 p1, 0x0

    #@76
    .line 119
    return-object p1

    #@77
    .line 120
    :cond_4
    add-int/lit8 v0, v0, 0x8

    .line 121
    #@79
    .line 122
    add-int/2addr v1, v0

    #@7a
    .line 123
    goto :goto_1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 27

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p1

    .line 4
    #@4
    .line 5
    const/4 v2, 0x1

    #@5
    .line 6
    if-ne v1, v0, :cond_0

    .line 7
    #@7
    .line 8
    return v2

    #@8
    .line 9
    :cond_0
    instance-of v3, v1, Lax/a0/q;

    .line 10
    #@a
    .line 11
    const/4 v4, 0x0

    #@b
    .line 12
    if-nez v3, :cond_1

    .line 13
    #@d
    .line 14
    return v4

    #@e
    .line 15
    :cond_1
    check-cast v1, Lax/a0/q;

    .line 16
    #@10
    .line 17
    iget-object v3, v0, Lax/a0/q;->b:[Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    iget-object v5, v0, Lax/a0/q;->c:[Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    iget-object v6, v0, Lax/a0/q;->a:[J

    .line 22
    #@16
    .line 23
    array-length v7, v6

    #@17
    .line 24
    add-int/lit8 v7, v7, -0x2

    .line 25
    #@19
    .line 26
    if-ltz v7, :cond_c

    .line 27
    #@1b
    .line 28
    const/4 v8, 0x0

    #@1c
    .line 29
    :goto_0
    aget-wide v9, v6, v8

    .line 30
    #@1e
    .line 31
    not-long v11, v9

    #@1f
    .line 32
    const/4 v13, 0x7

    #@20
    .line 33
    shl-long/2addr v11, v13

    #@21
    .line 34
    and-long/2addr v11, v9

    #@22
    .line 35
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 36
    .line 37
    .line 38
    .line 39
    #@27
    .line 40
    and-long/2addr v11, v14

    #@28
    .line 41
    cmp-long v16, v11, v14

    .line 42
    #@2a
    .line 43
    if-eqz v16, :cond_b

    .line 44
    #@2c
    .line 45
    sub-int v11, v8, v7

    .line 46
    #@2e
    .line 47
    not-int v11, v11

    #@2f
    .line 48
    ushr-int/lit8 v11, v11, 0x1f

    .line 49
    #@31
    .line 50
    const/16 v12, 0x8

    .line 51
    #@33
    .line 52
    rsub-int/lit8 v11, v11, 0x8

    .line 53
    #@35
    .line 54
    const/4 v2, 0x0

    #@36
    .line 55
    const/16 v16, 0x1

    .line 56
    #@38
    .line 57
    :goto_1
    if-ge v2, v11, :cond_a

    .line 58
    #@3a
    .line 59
    const-wide/16 v17, 0xff

    .line 60
    #@3c
    .line 61
    and-long v17, v9, v17

    .line 62
    #@3e
    .line 63
    const-wide/16 v19, 0x80

    .line 64
    #@40
    .line 65
    cmp-long v21, v17, v19

    .line 66
    #@42
    .line 67
    if-gez v21, :cond_8

    .line 68
    #@44
    .line 69
    shl-int/lit8 v17, v8, 0x3

    .line 70
    #@46
    .line 71
    add-int v17, v17, v2

    .line 72
    #@48
    .line 73
    const/16 v18, 0x0

    .line 74
    #@4a
    .line 75
    aget-object v4, v3, v17

    .line 76
    #@4c
    .line 77
    const/16 p1, 0x7

    .line 78
    #@4e
    .line 79
    aget-object v13, v5, v17

    .line 80
    #@50
    .line 81
    if-nez v13, :cond_7

    .line 82
    #@52
    .line 83
    invoke-virtual {v1, v4}, Lax/a0/q;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v13

    #@56
    .line 87
    if-nez v13, :cond_6

    .line 88
    #@58
    .line 89
    if-eqz v4, :cond_2

    .line 90
    #@5a
    .line 91
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 92
    .line 93
    #@5d
    .line 94
    move-result v13

    #@5e
    .line 95
    goto :goto_2

    #@5f
    .line 96
    :cond_2
    const/4 v13, 0x0

    #@60
    .line 97
    :goto_2
    const v17, -0x3361d2af    # -8.293031E7f

    .line 98
    .line 99
    #@63
    .line 100
    mul-int v13, v13, v17

    .line 101
    #@65
    .line 102
    shl-int/lit8 v17, v13, 0x10

    .line 103
    #@67
    .line 104
    xor-int v13, v13, v17

    .line 105
    #@69
    .line 106
    move-wide/from16 v19, v14

    .line 107
    #@6b
    .line 108
    and-int/lit8 v14, v13, 0x7f

    .line 109
    #@6d
    .line 110
    iget v15, v1, Lax/a0/q;->d:I

    .line 111
    #@6f
    .line 112
    ushr-int/lit8 v13, v13, 0x7

    .line 113
    #@71
    .line 114
    and-int/2addr v13, v15

    #@72
    .line 115
    const/16 v17, 0x0

    .line 116
    #@74
    .line 117
    const/16 v21, 0x8

    .line 118
    #@76
    .line 119
    :goto_3
    iget-object v12, v1, Lax/a0/q;->a:[J

    .line 120
    #@78
    .line 121
    shr-int/lit8 v22, v13, 0x3

    .line 122
    #@7a
    .line 123
    and-int/lit8 v23, v13, 0x7

    .line 124
    #@7c
    .line 125
    shl-int/lit8 v0, v23, 0x3

    .line 126
    #@7e
    .line 127
    aget-wide v23, v12, v22

    .line 128
    #@80
    .line 129
    ushr-long v23, v23, v0

    .line 130
    #@82
    .line 131
    add-int/lit8 v22, v22, 0x1

    .line 132
    #@84
    .line 133
    aget-wide v25, v12, v22

    .line 134
    #@86
    .line 135
    rsub-int/lit8 v12, v0, 0x40

    .line 136
    #@88
    .line 137
    shl-long v25, v25, v12

    .line 138
    #@8a
    .line 139
    move/from16 v22, v2

    .line 140
    #@8c
    .line 141
    move-object v12, v3

    #@8d
    .line 142
    int-to-long v2, v0

    #@8e
    .line 143
    neg-long v2, v2

    #@8f
    .line 144
    const/16 v0, 0x3f

    .line 145
    #@91
    .line 146
    shr-long/2addr v2, v0

    #@92
    .line 147
    and-long v2, v25, v2

    .line 148
    #@94
    .line 149
    or-long v2, v23, v2

    .line 150
    #@96
    .line 151
    move-object v0, v5

    #@97
    .line 152
    move-object/from16 v23, v6

    .line 153
    #@99
    .line 154
    int-to-long v5, v14

    #@9a
    .line 155
    const-wide v24, 0x101010101010101L

    .line 156
    .line 157
    .line 158
    .line 159
    #@9f
    .line 160
    mul-long v5, v5, v24

    .line 161
    #@a1
    .line 162
    xor-long/2addr v5, v2

    #@a2
    .line 163
    sub-long v24, v5, v24

    .line 164
    #@a4
    .line 165
    not-long v5, v5

    #@a5
    .line 166
    and-long v5, v24, v5

    .line 167
    #@a7
    .line 168
    and-long v5, v5, v19

    .line 169
    #@a9
    .line 170
    :goto_4
    const-wide/16 v24, 0x0

    .line 171
    #@ab
    .line 172
    cmp-long v26, v5, v24

    .line 173
    #@ad
    .line 174
    if-eqz v26, :cond_4

    .line 175
    #@af
    .line 176
    invoke-static {v5, v6}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 177
    .line 178
    #@b2
    .line 179
    move-result v24

    #@b3
    .line 180
    shr-int/lit8 v24, v24, 0x3

    .line 181
    #@b5
    .line 182
    add-int v24, v13, v24

    .line 183
    #@b7
    .line 184
    and-int v24, v24, v15

    .line 185
    #@b9
    .line 186
    move-object/from16 v26, v0

    .line 187
    #@bb
    .line 188
    iget-object v0, v1, Lax/a0/q;->b:[Ljava/lang/Object;

    .line 189
    #@bd
    .line 190
    aget-object v0, v0, v24

    .line 191
    #@bf
    .line 192
    invoke-static {v0, v4}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 193
    .line 194
    #@c2
    .line 195
    move-result v0

    #@c3
    .line 196
    if-eqz v0, :cond_3

    .line 197
    #@c5
    .line 198
    goto :goto_5

    #@c6
    .line 199
    :cond_3
    const-wide/16 v24, 0x1

    .line 200
    #@c8
    .line 201
    sub-long v24, v5, v24

    .line 202
    #@ca
    .line 203
    and-long v5, v5, v24

    .line 204
    #@cc
    .line 205
    move-object/from16 v0, v26

    .line 206
    #@ce
    .line 207
    goto :goto_4

    #@cf
    .line 208
    :cond_4
    move-object/from16 v26, v0

    .line 209
    #@d1
    .line 210
    not-long v5, v2

    #@d2
    .line 211
    const/4 v0, 0x6

    #@d3
    .line 212
    shl-long/2addr v5, v0

    #@d4
    .line 213
    and-long/2addr v2, v5

    #@d5
    .line 214
    and-long v2, v2, v19

    .line 215
    #@d7
    .line 216
    cmp-long v0, v2, v24

    .line 217
    #@d9
    .line 218
    if-eqz v0, :cond_5

    .line 219
    #@db
    .line 220
    const/16 v24, -0x1

    .line 221
    #@dd
    .line 222
    :goto_5
    if-ltz v24, :cond_6

    .line 223
    #@df
    .line 224
    goto :goto_6

    #@e0
    .line 225
    :cond_5
    add-int/lit8 v17, v17, 0x8

    .line 226
    #@e2
    .line 227
    add-int v13, v13, v17

    .line 228
    #@e4
    .line 229
    and-int/2addr v13, v15

    #@e5
    .line 230
    move-object/from16 v0, p0

    .line 231
    #@e7
    .line 232
    move-object v3, v12

    #@e8
    .line 233
    move/from16 v2, v22

    .line 234
    #@ea
    .line 235
    move-object/from16 v6, v23

    .line 236
    #@ec
    .line 237
    move-object/from16 v5, v26

    .line 238
    #@ee
    .line 239
    goto :goto_3

    #@ef
    .line 240
    :cond_6
    return v18

    #@f0
    .line 241
    :cond_7
    move/from16 v22, v2

    .line 242
    #@f2
    .line 243
    move-object v12, v3

    #@f3
    .line 244
    move-object/from16 v26, v5

    .line 245
    #@f5
    .line 246
    move-object/from16 v23, v6

    .line 247
    #@f7
    .line 248
    move-wide/from16 v19, v14

    .line 249
    #@f9
    .line 250
    const/16 v21, 0x8

    .line 251
    #@fb
    .line 252
    invoke-virtual {v1, v4}, Lax/a0/q;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    #@fe
    .line 255
    move-result-object v0

    #@ff
    .line 256
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    #@102
    .line 259
    move-result v0

    #@103
    .line 260
    if-nez v0, :cond_9

    .line 261
    #@105
    .line 262
    return v18

    #@106
    .line 263
    :cond_8
    move/from16 v22, v2

    .line 264
    #@108
    .line 265
    move-object v12, v3

    #@109
    .line 266
    move-object/from16 v26, v5

    .line 267
    #@10b
    .line 268
    move-object/from16 v23, v6

    .line 269
    #@10d
    .line 270
    move-wide/from16 v19, v14

    .line 271
    #@10f
    .line 272
    const/16 p1, 0x7

    .line 273
    #@111
    .line 274
    const/16 v18, 0x0

    .line 275
    #@113
    .line 276
    const/16 v21, 0x8

    .line 277
    #@115
    .line 278
    :cond_9
    :goto_6
    shr-long v9, v9, v21

    .line 279
    #@117
    .line 280
    add-int/lit8 v2, v22, 0x1

    .line 281
    #@119
    .line 282
    move-object/from16 v0, p0

    .line 283
    #@11b
    .line 284
    move-object v3, v12

    #@11c
    .line 285
    move-wide/from16 v14, v19

    .line 286
    #@11e
    .line 287
    move-object/from16 v6, v23

    .line 288
    #@120
    .line 289
    move-object/from16 v5, v26

    .line 290
    #@122
    .line 291
    const/4 v4, 0x0

    #@123
    .line 292
    const/16 v12, 0x8

    .line 293
    #@125
    .line 294
    const/4 v13, 0x7

    #@126
    .line 295
    goto/16 :goto_1

    .line 296
    #@128
    .line 297
    :cond_a
    move-object v12, v3

    #@129
    .line 298
    move-object/from16 v26, v5

    .line 299
    #@12b
    .line 300
    move-object/from16 v23, v6

    .line 301
    #@12d
    .line 302
    const/16 v0, 0x8

    .line 303
    #@12f
    .line 304
    const/16 v18, 0x0

    .line 305
    #@131
    .line 306
    if-ne v11, v0, :cond_d

    .line 307
    #@133
    .line 308
    goto :goto_7

    #@134
    .line 309
    :cond_b
    move-object v12, v3

    #@135
    .line 310
    move-object/from16 v26, v5

    .line 311
    #@137
    .line 312
    move-object/from16 v23, v6

    .line 313
    #@139
    .line 314
    const/16 v16, 0x1

    .line 315
    #@13b
    .line 316
    const/16 v18, 0x0

    .line 317
    #@13d
    .line 318
    :goto_7
    if-eq v8, v7, :cond_d

    .line 319
    #@13f
    .line 320
    add-int/lit8 v8, v8, 0x1

    .line 321
    #@141
    .line 322
    move-object/from16 v0, p0

    .line 323
    #@143
    .line 324
    move-object v3, v12

    #@144
    .line 325
    move-object/from16 v6, v23

    .line 326
    #@146
    .line 327
    move-object/from16 v5, v26

    .line 328
    #@148
    .line 329
    const/4 v2, 0x1

    #@149
    .line 330
    const/4 v4, 0x0

    #@14a
    .line 331
    goto/16 :goto_0

    .line 332
    #@14c
    .line 333
    :cond_c
    const/16 v16, 0x1

    .line 334
    #@14e
    .line 335
    :cond_d
    return v16
.end method

.method public final hashCode()I
    .locals 18

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/a0/q;->b:[Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/a0/q;->c:[Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    iget-object v3, v0, Lax/a0/q;->a:[J

    .line 8
    #@8
    .line 9
    array-length v4, v3

    #@9
    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 11
    #@b
    .line 12
    const/4 v5, 0x0

    #@c
    .line 13
    if-ltz v4, :cond_7

    .line 14
    #@e
    .line 15
    const/4 v6, 0x0

    #@f
    .line 16
    const/4 v7, 0x0

    #@10
    .line 17
    :goto_0
    aget-wide v8, v3, v6

    .line 18
    #@12
    .line 19
    not-long v10, v8

    #@13
    .line 20
    const/4 v12, 0x7

    #@14
    .line 21
    shl-long/2addr v10, v12

    #@15
    .line 22
    and-long/2addr v10, v8

    #@16
    .line 23
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 24
    .line 25
    .line 26
    .line 27
    #@1b
    .line 28
    and-long/2addr v10, v12

    #@1c
    .line 29
    cmp-long v14, v10, v12

    .line 30
    #@1e
    .line 31
    if-eqz v14, :cond_5

    .line 32
    #@20
    .line 33
    sub-int v10, v6, v4

    .line 34
    #@22
    .line 35
    not-int v10, v10

    #@23
    .line 36
    ushr-int/lit8 v10, v10, 0x1f

    .line 37
    #@25
    .line 38
    const/16 v11, 0x8

    .line 39
    #@27
    .line 40
    rsub-int/lit8 v10, v10, 0x8

    .line 41
    #@29
    .line 42
    const/4 v12, 0x0

    #@2a
    .line 43
    :goto_1
    if-ge v12, v10, :cond_3

    .line 44
    #@2c
    .line 45
    const-wide/16 v13, 0xff

    .line 46
    #@2e
    .line 47
    and-long/2addr v13, v8

    #@2f
    .line 48
    const-wide/16 v15, 0x80

    .line 49
    #@31
    .line 50
    cmp-long v17, v13, v15

    .line 51
    #@33
    .line 52
    if-gez v17, :cond_2

    .line 53
    #@35
    .line 54
    shl-int/lit8 v13, v6, 0x3

    .line 55
    #@37
    .line 56
    add-int/2addr v13, v12

    #@38
    .line 57
    aget-object v14, v1, v13

    .line 58
    #@3a
    .line 59
    aget-object v13, v2, v13

    .line 60
    #@3c
    .line 61
    if-eqz v14, :cond_0

    .line 62
    #@3e
    .line 63
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 64
    .line 65
    #@41
    .line 66
    move-result v14

    #@42
    .line 67
    goto :goto_2

    #@43
    .line 68
    :cond_0
    const/4 v14, 0x0

    #@44
    .line 69
    :goto_2
    if-eqz v13, :cond_1

    .line 70
    #@46
    .line 71
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    .line 72
    .line 73
    #@49
    .line 74
    move-result v13

    #@4a
    .line 75
    goto :goto_3

    #@4b
    .line 76
    :cond_1
    const/4 v13, 0x0

    #@4c
    .line 77
    :goto_3
    xor-int/2addr v13, v14

    #@4d
    .line 78
    add-int/2addr v7, v13

    #@4e
    .line 79
    :cond_2
    shr-long/2addr v8, v11

    #@4f
    .line 80
    add-int/lit8 v12, v12, 0x1

    .line 81
    #@51
    .line 82
    goto :goto_1

    #@52
    .line 83
    :cond_3
    if-ne v10, v11, :cond_4

    .line 84
    #@54
    .line 85
    goto :goto_4

    #@55
    .line 86
    :cond_4
    return v7

    #@56
    .line 87
    :cond_5
    :goto_4
    if-eq v6, v4, :cond_6

    .line 88
    #@58
    .line 89
    add-int/lit8 v6, v6, 0x1

    .line 90
    #@5a
    .line 91
    goto :goto_0

    #@5b
    .line 92
    :cond_6
    return v7

    #@5c
    .line 93
    :cond_7
    return v5
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    const-string v0, "{}"

    .line 2
    #@2
    .line 3
    return-object v0
.end method
