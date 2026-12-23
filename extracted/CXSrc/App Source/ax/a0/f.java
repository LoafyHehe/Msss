# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 30 registers

.class public abstract Lax/a0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[J

.field public b:[I

.field public c:I

.field public d:I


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
    instance-of v3, v1, Lax/a0/f;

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
    check-cast v1, Lax/a0/f;

    .line 16
    #@10
    .line 17
    iget v3, v1, Lax/a0/f;->d:I

    .line 18
    #@12
    .line 19
    iget v5, v0, Lax/a0/f;->d:I

    .line 20
    #@14
    .line 21
    if-eq v3, v5, :cond_2

    .line 22
    #@16
    .line 23
    return v4

    #@17
    .line 24
    :cond_2
    iget-object v3, v0, Lax/a0/f;->b:[I

    .line 25
    #@19
    .line 26
    iget-object v5, v0, Lax/a0/f;->a:[J

    .line 27
    #@1b
    .line 28
    array-length v6, v5

    #@1c
    .line 29
    add-int/lit8 v6, v6, -0x2

    .line 30
    #@1e
    .line 31
    if-ltz v6, :cond_a

    .line 32
    #@20
    .line 33
    const/4 v7, 0x0

    #@21
    .line 34
    :goto_0
    aget-wide v8, v5, v7

    .line 35
    #@23
    .line 36
    not-long v10, v8

    #@24
    .line 37
    const/4 v12, 0x7

    #@25
    .line 38
    shl-long/2addr v10, v12

    #@26
    .line 39
    and-long/2addr v10, v8

    #@27
    .line 40
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    .line 42
    .line 43
    .line 44
    #@2c
    .line 45
    and-long/2addr v10, v13

    #@2d
    .line 46
    cmp-long v15, v10, v13

    .line 47
    #@2f
    .line 48
    if-eqz v15, :cond_9

    .line 49
    #@31
    .line 50
    sub-int v10, v7, v6

    .line 51
    #@33
    .line 52
    not-int v10, v10

    #@34
    .line 53
    ushr-int/lit8 v10, v10, 0x1f

    .line 54
    #@36
    .line 55
    const/16 v11, 0x8

    .line 56
    #@38
    .line 57
    rsub-int/lit8 v10, v10, 0x8

    .line 58
    #@3a
    .line 59
    const/4 v15, 0x0

    #@3b
    .line 60
    :goto_1
    if-ge v15, v10, :cond_8

    .line 61
    #@3d
    .line 62
    const-wide/16 v16, 0xff

    .line 63
    #@3f
    .line 64
    and-long v16, v8, v16

    .line 65
    #@41
    .line 66
    const-wide/16 v18, 0x80

    .line 67
    #@43
    .line 68
    cmp-long v20, v16, v18

    .line 69
    #@45
    .line 70
    if-gez v20, :cond_7

    .line 71
    #@47
    .line 72
    shl-int/lit8 v16, v7, 0x3

    .line 73
    #@49
    .line 74
    add-int v16, v16, v15

    .line 75
    #@4b
    .line 76
    const/16 v17, 0x1

    .line 77
    #@4d
    .line 78
    aget v2, v3, v16

    .line 79
    #@4f
    .line 80
    const v16, -0x3361d2af    # -8.293031E7f

    .line 81
    .line 82
    #@52
    .line 83
    mul-int v16, v16, v2

    .line 84
    #@54
    .line 85
    shl-int/lit8 v18, v16, 0x10

    .line 86
    #@56
    .line 87
    xor-int v16, v16, v18

    .line 88
    #@58
    .line 89
    const/16 v18, 0x0

    .line 90
    #@5a
    .line 91
    and-int/lit8 v4, v16, 0x7f

    .line 92
    #@5c
    .line 93
    const/16 p1, 0x7

    .line 94
    #@5e
    .line 95
    iget v12, v1, Lax/a0/f;->c:I

    .line 96
    #@60
    .line 97
    ushr-int/lit8 v16, v16, 0x7

    .line 98
    #@62
    .line 99
    and-int v16, v16, v12

    .line 100
    #@64
    .line 101
    move-wide/from16 v20, v13

    .line 102
    #@66
    .line 103
    const/16 v19, 0x0

    .line 104
    #@68
    .line 105
    :goto_2
    iget-object v13, v1, Lax/a0/f;->a:[J

    .line 106
    #@6a
    .line 107
    shr-int/lit8 v14, v16, 0x3

    .line 108
    #@6c
    .line 109
    and-int/lit8 v22, v16, 0x7

    .line 110
    #@6e
    .line 111
    const/16 v23, 0x8

    .line 112
    #@70
    .line 113
    shl-int/lit8 v11, v22, 0x3

    .line 114
    #@72
    .line 115
    aget-wide v24, v13, v14

    .line 116
    #@74
    .line 117
    ushr-long v24, v24, v11

    .line 118
    #@76
    .line 119
    add-int/lit8 v14, v14, 0x1

    .line 120
    #@78
    .line 121
    aget-wide v26, v13, v14

    .line 122
    #@7a
    .line 123
    rsub-int/lit8 v13, v11, 0x40

    .line 124
    #@7c
    .line 125
    shl-long v13, v26, v13

    .line 126
    #@7e
    .line 127
    move-wide/from16 v26, v8

    .line 128
    #@80
    .line 129
    int-to-long v8, v11

    #@81
    .line 130
    neg-long v8, v8

    #@82
    .line 131
    const/16 v11, 0x3f

    .line 132
    #@84
    .line 133
    shr-long/2addr v8, v11

    #@85
    .line 134
    and-long/2addr v8, v13

    #@86
    .line 135
    or-long v8, v24, v8

    .line 136
    #@88
    .line 137
    int-to-long v13, v4

    #@89
    .line 138
    const-wide v24, 0x101010101010101L

    .line 139
    .line 140
    .line 141
    .line 142
    #@8e
    .line 143
    mul-long v13, v13, v24

    .line 144
    #@90
    .line 145
    xor-long/2addr v13, v8

    #@91
    .line 146
    sub-long v24, v13, v24

    .line 147
    #@93
    .line 148
    not-long v13, v13

    #@94
    .line 149
    and-long v13, v24, v13

    .line 150
    #@96
    .line 151
    and-long v13, v13, v20

    .line 152
    #@98
    .line 153
    :goto_3
    const-wide/16 v24, 0x0

    .line 154
    #@9a
    .line 155
    cmp-long v11, v13, v24

    .line 156
    #@9c
    .line 157
    if-eqz v11, :cond_4

    .line 158
    #@9e
    .line 159
    invoke-static {v13, v14}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 160
    .line 161
    #@a1
    .line 162
    move-result v11

    #@a2
    .line 163
    shr-int/lit8 v11, v11, 0x3

    .line 164
    #@a4
    .line 165
    add-int v11, v16, v11

    .line 166
    #@a6
    .line 167
    and-int/2addr v11, v12

    #@a7
    .line 168
    iget-object v0, v1, Lax/a0/f;->b:[I

    .line 169
    #@a9
    .line 170
    aget v0, v0, v11

    .line 171
    #@ab
    .line 172
    if-ne v0, v2, :cond_3

    .line 173
    #@ad
    .line 174
    goto :goto_4

    #@ae
    .line 175
    :cond_3
    const-wide/16 v24, 0x1

    .line 176
    #@b0
    .line 177
    sub-long v24, v13, v24

    .line 178
    #@b2
    .line 179
    and-long v13, v13, v24

    .line 180
    #@b4
    .line 181
    move-object/from16 v0, p0

    .line 182
    #@b6
    .line 183
    goto :goto_3

    #@b7
    .line 184
    :cond_4
    not-long v13, v8

    #@b8
    .line 185
    const/4 v0, 0x6

    #@b9
    .line 186
    shl-long/2addr v13, v0

    #@ba
    .line 187
    and-long/2addr v8, v13

    #@bb
    .line 188
    and-long v8, v8, v20

    .line 189
    #@bd
    .line 190
    cmp-long v0, v8, v24

    .line 191
    #@bf
    .line 192
    if-eqz v0, :cond_6

    .line 193
    #@c1
    .line 194
    const/4 v11, -0x1

    #@c2
    .line 195
    :goto_4
    if-ltz v11, :cond_5

    .line 196
    #@c4
    .line 197
    goto :goto_5

    #@c5
    .line 198
    :cond_5
    return v18

    #@c6
    .line 199
    :cond_6
    add-int/lit8 v19, v19, 0x8

    .line 200
    #@c8
    .line 201
    add-int v16, v16, v19

    .line 202
    #@ca
    .line 203
    and-int v16, v16, v12

    .line 204
    #@cc
    .line 205
    move-object/from16 v0, p0

    .line 206
    #@ce
    .line 207
    move-wide/from16 v8, v26

    .line 208
    #@d0
    .line 209
    const/16 v11, 0x8

    .line 210
    #@d2
    .line 211
    goto :goto_2

    #@d3
    .line 212
    :cond_7
    move-wide/from16 v26, v8

    .line 213
    #@d5
    .line 214
    move-wide/from16 v20, v13

    .line 215
    #@d7
    .line 216
    const/16 p1, 0x7

    .line 217
    #@d9
    .line 218
    const/16 v17, 0x1

    .line 219
    #@db
    .line 220
    const/16 v18, 0x0

    .line 221
    #@dd
    .line 222
    const/16 v23, 0x8

    .line 223
    #@df
    .line 224
    :goto_5
    shr-long v8, v26, v23

    .line 225
    #@e1
    .line 226
    add-int/lit8 v15, v15, 0x1

    .line 227
    #@e3
    .line 228
    move-object/from16 v0, p0

    .line 229
    #@e5
    .line 230
    move-wide/from16 v13, v20

    .line 231
    #@e7
    .line 232
    const/4 v2, 0x1

    #@e8
    .line 233
    const/4 v4, 0x0

    #@e9
    .line 234
    const/16 v11, 0x8

    .line 235
    #@eb
    .line 236
    const/4 v12, 0x7

    #@ec
    .line 237
    goto/16 :goto_1

    .line 238
    #@ee
    .line 239
    :cond_8
    const/16 v0, 0x8

    .line 240
    #@f0
    .line 241
    const/16 v17, 0x1

    .line 242
    #@f2
    .line 243
    const/16 v18, 0x0

    .line 244
    #@f4
    .line 245
    if-ne v10, v0, :cond_b

    .line 246
    #@f6
    .line 247
    goto :goto_6

    #@f7
    .line 248
    :cond_9
    const/16 v17, 0x1

    .line 249
    #@f9
    .line 250
    const/16 v18, 0x0

    .line 251
    #@fb
    .line 252
    :goto_6
    if-eq v7, v6, :cond_b

    .line 253
    #@fd
    .line 254
    add-int/lit8 v7, v7, 0x1

    .line 255
    #@ff
    .line 256
    move-object/from16 v0, p0

    .line 257
    #@101
    .line 258
    const/4 v2, 0x1

    #@102
    .line 259
    const/4 v4, 0x0

    #@103
    .line 260
    goto/16 :goto_0

    .line 261
    #@105
    .line 262
    :cond_a
    const/16 v17, 0x1

    .line 263
    #@107
    .line 264
    :cond_b
    return v17
.end method

.method public final hashCode()I
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/a0/f;->b:[I

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/a0/f;->a:[J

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
    aget v12, v1, v12

    .line 56
    #@38
    .line 57
    add-int/2addr v6, v12

    #@39
    .line 58
    :cond_0
    shr-long/2addr v7, v10

    #@3a
    .line 59
    add-int/lit8 v11, v11, 0x1

    .line 60
    #@3c
    .line 61
    goto :goto_1

    #@3d
    .line 62
    :cond_1
    if-ne v9, v10, :cond_2

    .line 63
    #@3f
    .line 64
    goto :goto_2

    #@40
    .line 65
    :cond_2
    return v6

    #@41
    .line 66
    :cond_3
    :goto_2
    if-eq v5, v3, :cond_4

    .line 67
    #@43
    .line 68
    add-int/lit8 v5, v5, 0x1

    .line 69
    #@45
    .line 70
    goto :goto_0

    #@46
    .line 71
    :cond_4
    return v6

    #@47
    .line 72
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
    iget-object v2, v0, Lax/a0/f;->b:[I

    .line 11
    #@b
    .line 12
    iget-object v3, v0, Lax/a0/f;->a:[J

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
    aget v13, v2, v13

    .line 63
    #@3f
    .line 64
    const/4 v14, -0x1

    #@40
    .line 65
    if-ne v7, v14, :cond_0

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
    const-string v14, ", "

    .line 76
    #@4c
    .line 77
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    #@4f
    .line 80
    :cond_1
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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
