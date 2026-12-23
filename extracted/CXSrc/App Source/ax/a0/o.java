# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 30 registers

.class public final Lax/a0/o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[J

.field public b:[J

.field public c:I


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 28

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
    instance-of v3, v1, Lax/a0/o;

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
    check-cast v1, Lax/a0/o;

    .line 16
    #@10
    .line 17
    iget-object v3, v0, Lax/a0/o;->b:[J

    .line 18
    #@12
    .line 19
    iget-object v5, v0, Lax/a0/o;->a:[J

    .line 20
    #@14
    .line 21
    array-length v6, v5

    #@15
    .line 22
    add-int/lit8 v6, v6, -0x2

    .line 23
    #@17
    .line 24
    if-ltz v6, :cond_9

    .line 25
    #@19
    .line 26
    const/4 v7, 0x0

    #@1a
    .line 27
    :goto_0
    aget-wide v8, v5, v7

    .line 28
    #@1c
    .line 29
    not-long v10, v8

    #@1d
    .line 30
    const/4 v12, 0x7

    #@1e
    .line 31
    shl-long/2addr v10, v12

    #@1f
    .line 32
    and-long/2addr v10, v8

    #@20
    .line 33
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 34
    .line 35
    .line 36
    .line 37
    #@25
    .line 38
    and-long/2addr v10, v13

    #@26
    .line 39
    cmp-long v15, v10, v13

    .line 40
    #@28
    .line 41
    if-eqz v15, :cond_8

    .line 42
    #@2a
    .line 43
    sub-int v10, v7, v6

    .line 44
    #@2c
    .line 45
    not-int v10, v10

    #@2d
    .line 46
    ushr-int/lit8 v10, v10, 0x1f

    .line 47
    #@2f
    .line 48
    const/16 v11, 0x8

    .line 49
    #@31
    .line 50
    rsub-int/lit8 v10, v10, 0x8

    .line 51
    #@33
    .line 52
    const/4 v15, 0x0

    #@34
    .line 53
    :goto_1
    if-ge v15, v10, :cond_7

    .line 54
    #@36
    .line 55
    const-wide/16 v16, 0xff

    .line 56
    #@38
    .line 57
    and-long v16, v8, v16

    .line 58
    #@3a
    .line 59
    const-wide/16 v18, 0x80

    .line 60
    #@3c
    .line 61
    cmp-long v20, v16, v18

    .line 62
    #@3e
    .line 63
    if-gez v20, :cond_6

    .line 64
    #@40
    .line 65
    shl-int/lit8 v16, v7, 0x3

    .line 66
    #@42
    .line 67
    add-int v16, v16, v15

    .line 68
    #@44
    .line 69
    aget-wide v16, v3, v16

    .line 70
    #@46
    .line 71
    const/16 v18, 0x20

    .line 72
    #@48
    .line 73
    ushr-long v18, v16, v18

    .line 74
    #@4a
    .line 75
    move-object/from16 p1, v3

    .line 76
    #@4c
    .line 77
    const/16 v20, 0x1

    .line 78
    #@4e
    .line 79
    xor-long v2, v16, v18

    .line 80
    #@50
    .line 81
    long-to-int v3, v2

    #@51
    .line 82
    const v2, -0x3361d2af    # -8.293031E7f

    .line 83
    .line 84
    #@54
    .line 85
    mul-int v3, v3, v2

    .line 86
    #@56
    .line 87
    shl-int/lit8 v2, v3, 0x10

    .line 88
    #@58
    .line 89
    xor-int/2addr v2, v3

    #@59
    .line 90
    and-int/lit8 v3, v2, 0x7f

    .line 91
    #@5b
    .line 92
    const/16 v18, 0x0

    .line 93
    #@5d
    .line 94
    iget v4, v1, Lax/a0/o;->c:I

    .line 95
    #@5f
    .line 96
    ushr-int/2addr v2, v12

    #@60
    .line 97
    and-int/2addr v2, v4

    #@61
    .line 98
    const/16 v19, 0x0

    .line 99
    #@63
    .line 100
    :goto_2
    iget-object v12, v1, Lax/a0/o;->a:[J

    .line 101
    #@65
    .line 102
    shr-int/lit8 v21, v2, 0x3

    .line 103
    #@67
    .line 104
    and-int/lit8 v22, v2, 0x7

    .line 105
    #@69
    .line 106
    move-wide/from16 v23, v13

    .line 107
    #@6b
    .line 108
    shl-int/lit8 v13, v22, 0x3

    .line 109
    #@6d
    .line 110
    aget-wide v25, v12, v21

    .line 111
    #@6f
    .line 112
    ushr-long v25, v25, v13

    .line 113
    #@71
    .line 114
    add-int/lit8 v21, v21, 0x1

    .line 115
    #@73
    .line 116
    aget-wide v21, v12, v21

    .line 117
    #@75
    .line 118
    rsub-int/lit8 v12, v13, 0x40

    .line 119
    #@77
    .line 120
    shl-long v21, v21, v12

    .line 121
    #@79
    .line 122
    int-to-long v12, v13

    #@7a
    .line 123
    neg-long v12, v12

    #@7b
    .line 124
    const/16 v14, 0x3f

    .line 125
    #@7d
    .line 126
    shr-long/2addr v12, v14

    #@7e
    .line 127
    and-long v12, v21, v12

    .line 128
    #@80
    .line 129
    or-long v12, v25, v12

    .line 130
    #@82
    .line 131
    move-wide/from16 v21, v12

    .line 132
    #@84
    .line 133
    const/16 v14, 0x8

    .line 134
    #@86
    .line 135
    int-to-long v11, v3

    #@87
    .line 136
    const-wide v25, 0x101010101010101L

    .line 137
    .line 138
    .line 139
    .line 140
    #@8c
    .line 141
    mul-long v11, v11, v25

    .line 142
    #@8e
    .line 143
    xor-long v11, v21, v11

    .line 144
    #@90
    .line 145
    sub-long v25, v11, v25

    .line 146
    #@92
    .line 147
    not-long v11, v11

    #@93
    .line 148
    and-long v11, v25, v11

    .line 149
    #@95
    .line 150
    and-long v11, v11, v23

    .line 151
    #@97
    .line 152
    :goto_3
    const-wide/16 v25, 0x0

    .line 153
    #@99
    .line 154
    cmp-long v13, v11, v25

    .line 155
    #@9b
    .line 156
    if-eqz v13, :cond_3

    .line 157
    #@9d
    .line 158
    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 159
    .line 160
    #@a0
    .line 161
    move-result v13

    #@a1
    .line 162
    shr-int/lit8 v13, v13, 0x3

    .line 163
    #@a3
    .line 164
    add-int/2addr v13, v2

    #@a4
    .line 165
    and-int/2addr v13, v4

    #@a5
    .line 166
    const/16 v27, 0x8

    .line 167
    #@a7
    .line 168
    iget-object v14, v1, Lax/a0/o;->b:[J

    .line 169
    #@a9
    .line 170
    aget-wide v25, v14, v13

    .line 171
    #@ab
    .line 172
    cmp-long v14, v25, v16

    .line 173
    #@ad
    .line 174
    if-nez v14, :cond_2

    .line 175
    #@af
    .line 176
    goto :goto_4

    #@b0
    .line 177
    :cond_2
    const-wide/16 v13, 0x1

    .line 178
    #@b2
    .line 179
    sub-long v13, v11, v13

    .line 180
    #@b4
    .line 181
    and-long/2addr v11, v13

    #@b5
    .line 182
    const/16 v14, 0x8

    .line 183
    #@b7
    .line 184
    goto :goto_3

    #@b8
    .line 185
    :cond_3
    move-wide/from16 v11, v21

    .line 186
    #@ba
    .line 187
    const/16 v27, 0x8

    .line 188
    #@bc
    .line 189
    not-long v13, v11

    #@bd
    .line 190
    const/16 v21, 0x6

    .line 191
    #@bf
    .line 192
    shl-long v13, v13, v21

    .line 193
    #@c1
    .line 194
    and-long/2addr v11, v13

    #@c2
    .line 195
    and-long v11, v11, v23

    .line 196
    #@c4
    .line 197
    cmp-long v13, v11, v25

    .line 198
    #@c6
    .line 199
    if-eqz v13, :cond_5

    .line 200
    #@c8
    .line 201
    const/4 v13, -0x1

    #@c9
    .line 202
    :goto_4
    if-ltz v13, :cond_4

    .line 203
    #@cb
    .line 204
    goto :goto_5

    #@cc
    .line 205
    :cond_4
    return v18

    #@cd
    .line 206
    :cond_5
    add-int/lit8 v19, v19, 0x8

    .line 207
    #@cf
    .line 208
    add-int v2, v2, v19

    .line 209
    #@d1
    .line 210
    and-int/2addr v2, v4

    #@d2
    .line 211
    move-wide/from16 v13, v23

    .line 212
    #@d4
    .line 213
    const/16 v11, 0x8

    .line 214
    #@d6
    .line 215
    goto :goto_2

    #@d7
    .line 216
    :cond_6
    move-object/from16 p1, v3

    .line 217
    #@d9
    .line 218
    move-wide/from16 v23, v13

    .line 219
    #@db
    .line 220
    const/16 v18, 0x0

    .line 221
    #@dd
    .line 222
    const/16 v20, 0x1

    .line 223
    #@df
    .line 224
    const/16 v27, 0x8

    .line 225
    #@e1
    .line 226
    :goto_5
    shr-long v8, v8, v27

    .line 227
    #@e3
    .line 228
    add-int/lit8 v15, v15, 0x1

    .line 229
    #@e5
    .line 230
    move-object/from16 v3, p1

    .line 231
    #@e7
    .line 232
    move-wide/from16 v13, v23

    .line 233
    #@e9
    .line 234
    const/4 v2, 0x1

    #@ea
    .line 235
    const/4 v4, 0x0

    #@eb
    .line 236
    const/16 v11, 0x8

    .line 237
    #@ed
    .line 238
    const/4 v12, 0x7

    #@ee
    .line 239
    goto/16 :goto_1

    .line 240
    #@f0
    .line 241
    :cond_7
    move-object/from16 p1, v3

    .line 242
    #@f2
    .line 243
    const/16 v14, 0x8

    .line 244
    #@f4
    .line 245
    const/16 v18, 0x0

    .line 246
    #@f6
    .line 247
    const/16 v20, 0x1

    .line 248
    #@f8
    .line 249
    if-ne v10, v14, :cond_a

    .line 250
    #@fa
    .line 251
    goto :goto_6

    #@fb
    .line 252
    :cond_8
    move-object/from16 p1, v3

    .line 253
    #@fd
    .line 254
    const/16 v18, 0x0

    .line 255
    #@ff
    .line 256
    const/16 v20, 0x1

    .line 257
    #@101
    .line 258
    :goto_6
    if-eq v7, v6, :cond_a

    .line 259
    #@103
    .line 260
    add-int/lit8 v7, v7, 0x1

    .line 261
    #@105
    .line 262
    move-object/from16 v3, p1

    .line 263
    #@107
    .line 264
    const/4 v2, 0x1

    #@108
    .line 265
    const/4 v4, 0x0

    #@109
    .line 266
    goto/16 :goto_0

    .line 267
    #@10b
    .line 268
    :cond_9
    const/16 v20, 0x1

    .line 269
    #@10d
    .line 270
    :cond_a
    return v20
.end method

.method public final hashCode()I
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/a0/o;->b:[J

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/a0/o;->a:[J

    .line 6
    #@6
    .line 7
    array-length v3, v2

    #@7
    .line 8
    add-int/lit8 v3, v3, -0x2

    .line 9
    #@9
    .line 10
    const/4 v4, 0x0

    #@a
    .line 11
    if-ltz v3, :cond_5

    .line 12
    #@c
    .line 13
    const/4 v5, 0x0

    #@d
    .line 14
    const/4 v6, 0x0

    #@e
    .line 15
    :goto_0
    aget-wide v7, v2, v5

    .line 16
    #@10
    .line 17
    not-long v9, v7

    #@11
    .line 18
    const/4 v11, 0x7

    #@12
    .line 19
    shl-long/2addr v9, v11

    #@13
    .line 20
    and-long/2addr v9, v7

    #@14
    .line 21
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 22
    .line 23
    .line 24
    .line 25
    #@19
    .line 26
    and-long/2addr v9, v11

    #@1a
    .line 27
    cmp-long v13, v9, v11

    .line 28
    #@1c
    .line 29
    if-eqz v13, :cond_3

    .line 30
    #@1e
    .line 31
    sub-int v9, v5, v3

    .line 32
    #@20
    .line 33
    not-int v9, v9

    #@21
    .line 34
    ushr-int/lit8 v9, v9, 0x1f

    .line 35
    #@23
    .line 36
    const/16 v10, 0x8

    .line 37
    #@25
    .line 38
    rsub-int/lit8 v9, v9, 0x8

    .line 39
    #@27
    .line 40
    const/4 v11, 0x0

    #@28
    .line 41
    :goto_1
    if-ge v11, v9, :cond_1

    .line 42
    #@2a
    .line 43
    const-wide/16 v12, 0xff

    .line 44
    #@2c
    .line 45
    and-long/2addr v12, v7

    #@2d
    .line 46
    const-wide/16 v14, 0x80

    .line 47
    #@2f
    .line 48
    cmp-long v16, v12, v14

    .line 49
    #@31
    .line 50
    if-gez v16, :cond_0

    .line 51
    #@33
    .line 52
    shl-int/lit8 v12, v5, 0x3

    .line 53
    #@35
    .line 54
    add-int/2addr v12, v11

    #@36
    .line 55
    aget-wide v12, v1, v12

    .line 56
    #@38
    .line 57
    const/16 v14, 0x20

    .line 58
    #@3a
    .line 59
    ushr-long v14, v12, v14

    .line 60
    #@3c
    .line 61
    xor-long/2addr v12, v14

    #@3d
    .line 62
    long-to-int v13, v12

    #@3e
    .line 63
    add-int/2addr v6, v13

    #@3f
    .line 64
    :cond_0
    shr-long/2addr v7, v10

    #@40
    .line 65
    add-int/lit8 v11, v11, 0x1

    .line 66
    #@42
    .line 67
    goto :goto_1

    #@43
    .line 68
    :cond_1
    if-ne v9, v10, :cond_2

    .line 69
    #@45
    .line 70
    goto :goto_2

    #@46
    .line 71
    :cond_2
    return v6

    #@47
    .line 72
    :cond_3
    :goto_2
    if-eq v5, v3, :cond_4

    .line 73
    #@49
    .line 74
    add-int/lit8 v5, v5, 0x1

    .line 75
    #@4b
    .line 76
    goto :goto_0

    #@4c
    .line 77
    :cond_4
    return v6

    #@4d
    .line 78
    :cond_5
    return v4
.end method

.method public final toString()Ljava/lang/String;
    .locals 18

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    #@4
    .line 5
    const-string v2, "["

    .line 6
    #@6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v2, v0, Lax/a0/o;->b:[J

    .line 11
    #@b
    .line 12
    iget-object v3, v0, Lax/a0/o;->a:[J

    .line 13
    #@d
    .line 14
    array-length v4, v3

    #@e
    .line 15
    add-int/lit8 v4, v4, -0x2

    .line 16
    #@10
    .line 17
    if-ltz v4, :cond_5

    .line 18
    #@12
    .line 19
    const/4 v5, 0x0

    #@13
    .line 20
    const/4 v6, 0x0

    #@14
    .line 21
    const/4 v7, 0x0

    #@15
    .line 22
    :goto_0
    aget-wide v8, v3, v6

    .line 23
    #@17
    .line 24
    not-long v10, v8

    #@18
    .line 25
    const/4 v12, 0x7

    #@19
    .line 26
    shl-long/2addr v10, v12

    #@1a
    .line 27
    and-long/2addr v10, v8

    #@1b
    .line 28
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 29
    .line 30
    .line 31
    .line 32
    #@20
    .line 33
    and-long/2addr v10, v12

    #@21
    .line 34
    cmp-long v14, v10, v12

    .line 35
    #@23
    .line 36
    if-eqz v14, :cond_4

    .line 37
    #@25
    .line 38
    sub-int v10, v6, v4

    .line 39
    #@27
    .line 40
    not-int v10, v10

    #@28
    .line 41
    ushr-int/lit8 v10, v10, 0x1f

    .line 42
    #@2a
    .line 43
    const/16 v11, 0x8

    .line 44
    #@2c
    .line 45
    rsub-int/lit8 v10, v10, 0x8

    .line 46
    #@2e
    .line 47
    const/4 v12, 0x0

    #@2f
    .line 48
    :goto_1
    if-ge v12, v10, :cond_3

    .line 49
    #@31
    .line 50
    const-wide/16 v13, 0xff

    .line 51
    #@33
    .line 52
    and-long/2addr v13, v8

    #@34
    .line 53
    const-wide/16 v15, 0x80

    .line 54
    #@36
    .line 55
    cmp-long v17, v13, v15

    .line 56
    #@38
    .line 57
    if-gez v17, :cond_2

    .line 58
    #@3a
    .line 59
    shl-int/lit8 v13, v6, 0x3

    .line 60
    #@3c
    .line 61
    add-int/2addr v13, v12

    #@3d
    .line 62
    aget-wide v13, v2, v13

    .line 63
    #@3f
    .line 64
    const/4 v15, -0x1

    #@40
    .line 65
    if-ne v7, v15, :cond_0

    .line 66
    #@42
    .line 67
    const-string v2, "..."

    .line 68
    #@44
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    #@47
    .line 72
    goto :goto_2

    #@48
    .line 73
    :cond_0
    if-eqz v7, :cond_1

    .line 74
    #@4a
    .line 75
    const-string v15, ", "

    .line 76
    #@4c
    .line 77
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    #@4f
    .line 80
    :cond_1
    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    #@52
    .line 83
    add-int/lit8 v7, v7, 0x1

    .line 84
    #@54
    .line 85
    :cond_2
    shr-long/2addr v8, v11

    #@55
    .line 86
    add-int/lit8 v12, v12, 0x1

    .line 87
    #@57
    .line 88
    goto :goto_1

    #@58
    .line 89
    :cond_3
    if-ne v10, v11, :cond_5

    .line 90
    #@5a
    .line 91
    :cond_4
    if-eq v6, v4, :cond_5

    .line 92
    #@5c
    .line 93
    add-int/lit8 v6, v6, 0x1

    .line 94
    #@5e
    .line 95
    goto :goto_0

    #@5f
    .line 96
    :cond_5
    const-string v2, "]"

    .line 97
    #@61
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    #@64
    .line 101
    :goto_2
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v1

    #@68
    .line 105
    return-object v1
.end method
