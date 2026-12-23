# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/ac/b;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final synthetic q:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Ljava/util/HashMap;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/ac/b;->q:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    const-string v0, "https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    iget-object v1, p0, Lax/ac/b;->q:Ljava/util/HashMap;

    .line 12
    #@c
    .line 13
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v2

    #@10
    .line 17
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v2

    #@14
    .line 21
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v3

    #@18
    .line 25
    if-eqz v3, :cond_0

    .line 26
    #@1a
    .line 27
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v3

    #@1e
    .line 31
    check-cast v3, Ljava/lang/String;

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v4

    #@24
    .line 37
    check-cast v4, Ljava/lang/String;

    .line 38
    #@26
    .line 39
    invoke-virtual {v0, v3, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 40
    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_0
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v0

    #@32
    .line 51
    const-string v1, ". "

    .line 52
    #@34
    .line 53
    const-string v2, "HttpUrlPinger"

    .line 54
    #@36
    .line 55
    :try_start_0
    new-instance v3, Ljava/net/URL;

    .line 56
    #@38
    .line 57
    invoke-direct {v3, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v3

    #@3f
    .line 64
    check-cast v3, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    #@41
    .line 66
    :try_start_1
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 67
    .line 68
    #@44
    .line 69
    move-result v4

    #@45
    .line 70
    const/16 v5, 0xc8

    .line 71
    #@47
    .line 72
    if-lt v4, v5, :cond_1

    .line 73
    #@49
    .line 74
    const/16 v5, 0x12c

    .line 75
    #@4b
    .line 76
    if-lt v4, v5, :cond_2

    .line 77
    #@4d
    .line 78
    :cond_1
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v5

    #@51
    .line 82
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    #@54
    .line 85
    move-result v5

    #@55
    .line 86
    add-int/lit8 v5, v5, 0x41

    .line 87
    #@57
    .line 88
    new-instance v6, Ljava/lang/StringBuilder;

    .line 89
    #@59
    .line 90
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 91
    .line 92
    #@5c
    .line 93
    const-string v5, "Received non-success response code "

    .line 94
    #@5e
    .line 95
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    #@61
    .line 98
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    #@64
    .line 101
    const-string v4, " from pinging URL: "

    .line 102
    #@66
    .line 103
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    #@69
    .line 106
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    #@6c
    .line 109
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v4

    #@70
    .line 113
    invoke-static {v2, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    .line 115
    #@73
    .line 116
    :cond_2
    :try_start_2
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 117
    .line 118
    #@76
    .line 119
    return-void

    #@77
    .line 120
    :catchall_0
    move-exception v0

    #@78
    .line 121
    goto :goto_1

    #@79
    .line 122
    :catch_0
    move-exception v3

    #@7a
    .line 123
    goto :goto_2

    #@7b
    .line 124
    :catch_1
    move-exception v3

    #@7c
    .line 125
    goto :goto_2

    #@7d
    .line 126
    :catch_2
    move-exception v3

    #@7e
    .line 127
    goto :goto_3

    #@7f
    .line 128
    :catchall_1
    move-exception v4

    #@80
    .line 129
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 130
    .line 131
    #@83
    .line 132
    throw v4
    :try_end_2
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@84
    .line 133
    :goto_1
    throw v0

    #@85
    .line 134
    :goto_2
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 135
    .line 136
    #@88
    .line 137
    move-result-object v4

    #@89
    .line 138
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-object v5

    #@8d
    .line 142
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    #@90
    .line 145
    move-result v5

    #@91
    .line 146
    add-int/lit8 v5, v5, 0x1b

    .line 147
    #@93
    .line 148
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object v6

    #@97
    .line 152
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 153
    .line 154
    #@9a
    .line 155
    move-result v6

    #@9b
    .line 156
    add-int/2addr v6, v5

    #@9c
    .line 157
    new-instance v5, Ljava/lang/StringBuilder;

    .line 158
    #@9e
    .line 159
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 160
    .line 161
    #@a1
    .line 162
    const-string v6, "Error while pinging URL: "

    .line 163
    #@a3
    .line 164
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    #@a6
    .line 167
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    #@a9
    .line 170
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    #@af
    .line 176
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object v0

    #@b3
    .line 180
    invoke-static {v2, v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 181
    .line 182
    #@b6
    .line 183
    goto :goto_4

    #@b7
    .line 184
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 185
    .line 186
    #@ba
    .line 187
    move-result-object v4

    #@bb
    .line 188
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object v5

    #@bf
    .line 192
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 193
    .line 194
    #@c2
    .line 195
    move-result v5

    #@c3
    .line 196
    add-int/lit8 v5, v5, 0x20

    .line 197
    #@c5
    .line 198
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v6

    #@c9
    .line 202
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 203
    .line 204
    #@cc
    .line 205
    move-result v6

    #@cd
    .line 206
    add-int/2addr v6, v5

    #@ce
    .line 207
    new-instance v5, Ljava/lang/StringBuilder;

    .line 208
    #@d0
    .line 209
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 210
    .line 211
    #@d3
    .line 212
    const-string v6, "Error while parsing ping URL: "

    .line 213
    #@d5
    .line 214
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    #@d8
    .line 217
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    #@db
    .line 220
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    #@de
    .line 223
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    #@e1
    .line 226
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 227
    .line 228
    #@e4
    .line 229
    move-result-object v0

    #@e5
    .line 230
    invoke-static {v2, v0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 231
    .line 232
    #@e8
    .line 233
    :goto_4
    return-void
.end method
