# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 3 methods • 0 annotations • max 13 registers

.class public final Lax/bd/d6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final X:[B

.field public final Y:Lax/bd/b6;

.field public final Z:Ljava/lang/String;

.field public final n0:Ljava/util/Map;

.field public final synthetic o0:Lax/bd/e6;

.field public final q:Ljava/net/URL;


# direct methods
.method public constructor <init>(Lax/bd/e6;Ljava/lang/String;Ljava/net/URL;[BLjava/util/HashMap;Lax/bd/b6;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/d6;->o0:Lax/bd/e6;

    .line 8
    #@8
    .line 9
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p3, p0, Lax/bd/d6;->q:Ljava/net/URL;

    .line 13
    #@d
    .line 14
    iput-object p4, p0, Lax/bd/d6;->X:[B

    .line 15
    #@f
    .line 16
    iput-object p6, p0, Lax/bd/d6;->Y:Lax/bd/b6;

    .line 17
    #@11
    .line 18
    iput-object p2, p0, Lax/bd/d6;->Z:Ljava/lang/String;

    .line 19
    #@13
    .line 20
    iput-object p5, p0, Lax/bd/d6;->n0:Ljava/util/Map;

    .line 21
    #@15
    .line 22
    return-void
.end method


# virtual methods
.method public final a(ILjava/io/IOException;[BLjava/util/Map;)V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/d6;->o0:Lax/bd/e6;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    new-instance v1, Lax/bd/c6;

    .line 13
    #@d
    .line 14
    move-object v2, p0

    #@e
    .line 15
    move v3, p1

    #@f
    .line 16
    move-object v4, p2

    #@10
    .line 17
    move-object v5, p3

    #@11
    .line 18
    move-object v6, p4

    #@12
    .line 19
    invoke-direct/range {v1 .. v6}, Lax/bd/c6;-><init>(Lax/bd/d6;ILjava/lang/Exception;[BLjava/util/Map;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void
.end method

.method public final run()V
    .locals 12

    #@0
    .line 1
    const-string v0, "Error closing HTTP compressed POST connection output stream. appId"

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/d6;->Z:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/d6;->o0:Lax/bd/e6;

    .line 6
    #@6
    .line 7
    iget-object v3, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v3, Lax/bd/d3;

    .line 10
    #@a
    .line 11
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast v2, Lax/bd/d3;

    .line 14
    #@e
    .line 15
    iget-object v3, v3, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 16
    #@10
    .line 17
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v3}, Lax/bd/z2;->m()V

    .line 21
    .line 22
    #@16
    .line 23
    const/4 v3, 0x0

    #@17
    .line 24
    const/4 v4, 0x0

    #@18
    .line 25
    :try_start_0
    iget-object v5, p0, Lax/bd/d6;->q:Ljava/net/URL;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v5}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v5

    #@1e
    .line 31
    instance-of v6, v5, Ljava/net/HttpURLConnection;

    .line 32
    #@20
    .line 33
    if-eqz v6, :cond_4

    .line 34
    #@22
    .line 35
    check-cast v5, Ljava/net/HttpURLConnection;

    .line 36
    #@24
    .line 37
    invoke-virtual {v5, v3}, Ljava/net/URLConnection;->setDefaultUseCaches(Z)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v6, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 41
    #@29
    .line 42
    const v6, 0xea60

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 46
    .line 47
    #@2f
    .line 48
    const v6, 0xee48

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 52
    .line 53
    #@35
    .line 54
    invoke-virtual {v5, v3}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 55
    .line 56
    #@38
    .line 57
    const/4 v6, 0x1

    #@39
    .line 58
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setDoInput(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 59
    .line 60
    #@3c
    .line 61
    :try_start_1
    iget-object v7, p0, Lax/bd/d6;->n0:Ljava/util/Map;

    .line 62
    #@3e
    .line 63
    if-eqz v7, :cond_0

    .line 64
    #@40
    .line 65
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v7

    #@44
    .line 69
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v7

    #@48
    .line 73
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    #@4b
    .line 76
    move-result v8

    #@4c
    .line 77
    if-eqz v8, :cond_0

    .line 78
    #@4e
    .line 79
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v8

    #@52
    .line 83
    check-cast v8, Ljava/util/Map$Entry;

    .line 84
    #@54
    .line 85
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v9

    #@58
    .line 89
    check-cast v9, Ljava/lang/String;

    .line 90
    #@5a
    .line 91
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v8

    #@5e
    .line 95
    check-cast v8, Ljava/lang/String;

    .line 96
    #@60
    .line 97
    invoke-virtual {v5, v9, v8}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    #@63
    .line 100
    goto :goto_0

    #@64
    .line 101
    :catchall_0
    move-exception v6

    #@65
    .line 102
    goto/16 :goto_a

    .line 103
    #@67
    .line 104
    :catch_0
    move-exception v6

    #@68
    .line 105
    goto/16 :goto_b

    .line 106
    #@6a
    .line 107
    :cond_0
    iget-object v7, p0, Lax/bd/d6;->X:[B
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    #@6c
    .line 109
    if-eqz v7, :cond_1

    .line 110
    #@6e
    .line 111
    :try_start_2
    new-instance v8, Ljava/io/ByteArrayOutputStream;

    .line 112
    #@70
    .line 113
    invoke-direct {v8}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 114
    .line 115
    #@73
    .line 116
    new-instance v9, Ljava/util/zip/GZIPOutputStream;

    .line 117
    #@75
    .line 118
    invoke-direct {v9, v8}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 119
    .line 120
    #@78
    .line 121
    invoke-virtual {v9, v7}, Ljava/io/OutputStream;->write([B)V

    .line 122
    .line 123
    #@7b
    .line 124
    invoke-virtual {v9}, Ljava/io/OutputStream;->close()V

    .line 125
    .line 126
    #@7e
    .line 127
    invoke-virtual {v8}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 128
    .line 129
    #@81
    .line 130
    invoke-virtual {v8}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 131
    .line 132
    #@84
    .line 133
    move-result-object v7
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@85
    .line 134
    :try_start_3
    iget-object v8, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 135
    #@87
    .line 136
    invoke-static {v8}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 137
    .line 138
    #@8a
    .line 139
    iget-object v8, v8, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 140
    #@8c
    .line 141
    const-string v9, "Uploading data. size"

    .line 142
    #@8e
    .line 143
    array-length v10, v7

    #@8f
    .line 144
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object v11

    #@93
    .line 148
    invoke-virtual {v8, v11, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    #@96
    .line 151
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 152
    .line 153
    #@99
    .line 154
    const-string v6, "Content-Encoding"

    .line 155
    #@9b
    .line 156
    const-string v8, "gzip"

    .line 157
    #@9d
    .line 158
    invoke-virtual {v5, v6, v8}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    #@a0
    .line 161
    invoke-virtual {v5, v10}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 162
    .line 163
    #@a3
    .line 164
    invoke-virtual {v5}, Ljava/net/URLConnection;->connect()V

    .line 165
    .line 166
    #@a6
    .line 167
    invoke-virtual {v5}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 168
    .line 169
    #@a9
    .line 170
    move-result-object v6
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@aa
    .line 171
    :try_start_4
    invoke-virtual {v6, v7}, Ljava/io/OutputStream;->write([B)V

    .line 172
    .line 173
    #@ad
    .line 174
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 175
    .line 176
    #@b0
    .line 177
    goto :goto_3

    #@b1
    .line 178
    :catchall_1
    move-exception v7

    #@b2
    .line 179
    goto :goto_1

    #@b3
    .line 180
    :catch_1
    move-exception v7

    #@b4
    .line 181
    goto :goto_2

    #@b5
    .line 182
    :goto_1
    move-object v8, v4

    #@b6
    .line 183
    goto/16 :goto_d

    .line 184
    #@b8
    .line 185
    :goto_2
    move-object v8, v4

    #@b9
    .line 186
    goto/16 :goto_10

    .line 187
    #@bb
    .line 188
    :catch_2
    move-exception v6

    #@bc
    .line 189
    :try_start_5
    iget-object v7, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 190
    #@be
    .line 191
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 192
    .line 193
    #@c1
    .line 194
    iget-object v7, v7, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 195
    #@c3
    .line 196
    const-string v8, "Failed to gzip post request content"

    .line 197
    #@c5
    .line 198
    invoke-virtual {v7, v6, v8}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    #@c8
    .line 201
    throw v6

    #@c9
    .line 202
    :cond_1
    :goto_3
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 203
    .line 204
    #@cc
    .line 205
    move-result v6
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@cd
    .line 206
    :try_start_6
    invoke-virtual {v5}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v7
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    #@d1
    .line 210
    :try_start_7
    new-instance v8, Ljava/io/ByteArrayOutputStream;

    .line 211
    #@d3
    .line 212
    invoke-direct {v8}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 213
    .line 214
    #@d6
    .line 215
    invoke-virtual {v5}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 216
    .line 217
    #@d9
    .line 218
    move-result-object v9
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    #@da
    .line 219
    const/16 v10, 0x400

    .line 220
    #@dc
    .line 221
    :try_start_8
    new-array v10, v10, [B

    .line 222
    #@de
    .line 223
    :goto_4
    invoke-virtual {v9, v10}, Ljava/io/InputStream;->read([B)I

    .line 224
    .line 225
    #@e1
    .line 226
    move-result v11

    #@e2
    .line 227
    if-lez v11, :cond_2

    .line 228
    #@e4
    .line 229
    invoke-virtual {v8, v10, v3, v11}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 230
    .line 231
    #@e7
    .line 232
    goto :goto_4

    #@e8
    .line 233
    :catchall_2
    move-exception v3

    #@e9
    .line 234
    goto :goto_5

    #@ea
    .line 235
    :cond_2
    invoke-virtual {v8}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 236
    .line 237
    #@ed
    .line 238
    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    #@ee
    .line 239
    :try_start_9
    invoke-virtual {v9}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 240
    .line 241
    #@f1
    .line 242
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 243
    .line 244
    #@f4
    .line 245
    invoke-virtual {p0, v6, v4, v3, v7}, Lax/bd/d6;->a(ILjava/io/IOException;[BLjava/util/Map;)V

    .line 246
    .line 247
    #@f7
    .line 248
    return-void

    #@f8
    .line 249
    :catchall_3
    move-exception v3

    #@f9
    .line 250
    goto :goto_6

    #@fa
    .line 251
    :catch_3
    move-exception v3

    #@fb
    .line 252
    goto :goto_7

    #@fc
    .line 253
    :catchall_4
    move-exception v3

    #@fd
    .line 254
    move-object v9, v4

    #@fe
    .line 255
    :goto_5
    if-eqz v9, :cond_3

    .line 256
    #@100
    .line 257
    :try_start_a
    invoke-virtual {v9}, Ljava/io/InputStream;->close()V

    .line 258
    .line 259
    #@103
    .line 260
    :cond_3
    throw v3
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_3
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    #@104
    .line 261
    :goto_6
    move-object v8, v7

    #@105
    .line 262
    move-object v7, v3

    #@106
    .line 263
    move v3, v6

    #@107
    .line 264
    move-object v6, v4

    #@108
    .line 265
    goto :goto_d

    #@109
    .line 266
    :goto_7
    move-object v8, v7

    #@10a
    .line 267
    move-object v7, v3

    #@10b
    .line 268
    move v3, v6

    #@10c
    .line 269
    move-object v6, v4

    #@10d
    .line 270
    goto :goto_10

    #@10e
    .line 271
    :catchall_5
    move-exception v7

    #@10f
    .line 272
    move-object v8, v4

    #@110
    .line 273
    move v3, v6

    #@111
    .line 274
    :goto_8
    move-object v6, v8

    #@112
    .line 275
    goto :goto_d

    #@113
    .line 276
    :catch_4
    move-exception v7

    #@114
    .line 277
    move-object v8, v4

    #@115
    .line 278
    move v3, v6

    #@116
    .line 279
    :goto_9
    move-object v6, v8

    #@117
    .line 280
    goto :goto_10

    #@118
    .line 281
    :goto_a
    move-object v8, v4

    #@119
    .line 282
    move-object v7, v6

    #@11a
    .line 283
    goto :goto_8

    #@11b
    .line 284
    :goto_b
    move-object v8, v4

    #@11c
    .line 285
    move-object v7, v6

    #@11d
    .line 286
    goto :goto_9

    #@11e
    .line 287
    :catchall_6
    move-exception v5

    #@11f
    .line 288
    move-object v7, v5

    #@120
    .line 289
    goto :goto_c

    #@121
    .line 290
    :catch_5
    move-exception v5

    #@122
    .line 291
    move-object v7, v5

    #@123
    .line 292
    goto :goto_f

    #@124
    .line 293
    :cond_4
    :try_start_b
    new-instance v5, Ljava/io/IOException;

    .line 294
    #@126
    .line 295
    const-string v6, "Failed to obtain HTTP connection"

    .line 296
    #@128
    .line 297
    invoke-direct {v5, v6}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    #@12b
    .line 300
    throw v5
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    #@12c
    .line 301
    :goto_c
    move-object v5, v4

    #@12d
    .line 302
    move-object v6, v5

    #@12e
    .line 303
    move-object v8, v6

    #@12f
    .line 304
    :goto_d
    if-eqz v6, :cond_5

    .line 305
    #@131
    .line 306
    :try_start_c
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_6

    .line 307
    .line 308
    #@134
    .line 309
    goto :goto_e

    #@135
    .line 310
    :catch_6
    move-exception v6

    #@136
    .line 311
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 312
    #@138
    .line 313
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 314
    .line 315
    #@13b
    .line 316
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 317
    #@13d
    .line 318
    invoke-static {v1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 319
    .line 320
    #@140
    .line 321
    move-result-object v1

    #@141
    .line 322
    invoke-virtual {v2, v0, v1, v6}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 323
    .line 324
    #@144
    .line 325
    :cond_5
    :goto_e
    if-eqz v5, :cond_6

    .line 326
    #@146
    .line 327
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 328
    .line 329
    #@149
    .line 330
    :cond_6
    invoke-virtual {p0, v3, v4, v4, v8}, Lax/bd/d6;->a(ILjava/io/IOException;[BLjava/util/Map;)V

    .line 331
    .line 332
    #@14c
    .line 333
    throw v7

    #@14d
    .line 334
    :goto_f
    move-object v5, v4

    #@14e
    .line 335
    move-object v6, v5

    #@14f
    .line 336
    move-object v8, v6

    #@150
    .line 337
    :goto_10
    if-eqz v6, :cond_7

    .line 338
    #@152
    .line 339
    :try_start_d
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_7

    .line 340
    .line 341
    #@155
    .line 342
    goto :goto_11

    #@156
    .line 343
    :catch_7
    move-exception v6

    #@157
    .line 344
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 345
    #@159
    .line 346
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 347
    .line 348
    #@15c
    .line 349
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 350
    #@15e
    .line 351
    invoke-static {v1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 352
    .line 353
    #@161
    .line 354
    move-result-object v1

    #@162
    .line 355
    invoke-virtual {v2, v0, v1, v6}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 356
    .line 357
    #@165
    .line 358
    :cond_7
    :goto_11
    if-eqz v5, :cond_8

    .line 359
    #@167
    .line 360
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 361
    .line 362
    #@16a
    .line 363
    :cond_8
    invoke-virtual {p0, v3, v7, v4, v8}, Lax/bd/d6;->a(ILjava/io/IOException;[BLjava/util/Map;)V

    .line 364
    .line 365
    #@16d
    .line 366
    return-void
.end method
