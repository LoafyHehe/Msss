# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 10 registers

.class public final Lax/bd/u3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/f9;Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/u3;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/u3;->Y:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p3, p0, Lax/bd/u3;->X:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    iput-object p1, p0, Lax/bd/u3;->Z:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 14
    iput-byte p4, p0, Lax/bd/u3;->q:B

    #@2
    iput-object p1, p0, Lax/bd/u3;->Y:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bd/u3;->X:Ljava/lang/Object;

    #@6
    iput-object p3, p0, Lax/bd/u3;->Z:Ljava/lang/Object;

    #@8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@b
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/u3;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/u3;->Z:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/u3;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/bd/u3;->Y:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    #@b
    .line 12
    check-cast v3, Ljava/lang/String;

    .line 13
    #@d
    .line 14
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    const-string v4, "UserMessagingPlatform"

    .line 19
    #@13
    .line 20
    if-eqz v0, :cond_0

    .line 21
    #@15
    .line 22
    const-string v0, "Error on action: empty action name"

    .line 23
    #@17
    .line 24
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    #@1a
    .line 27
    goto/16 :goto_5

    .line 28
    #@1c
    .line 29
    :cond_0
    check-cast v2, Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v0

    #@22
    .line 35
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result v3

    #@26
    .line 39
    const-string v5, "Action["

    .line 40
    #@28
    .line 41
    if-eqz v3, :cond_1

    .line 42
    #@2a
    .line 43
    new-instance v2, Lorg/json/JSONObject;

    .line 44
    #@2c
    .line 45
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 46
    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :cond_1
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 50
    #@32
    .line 51
    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_2

    .line 52
    .line 53
    #@35
    .line 54
    move-object v2, v3

    #@36
    .line 55
    :goto_0
    check-cast v1, [Lax/wc/e0;

    .line 56
    #@38
    .line 57
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v3

    #@3c
    .line 61
    new-instance v6, Ljava/lang/StringBuilder;

    .line 62
    #@3e
    .line 63
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    #@44
    .line 69
    const-string v5, "]: "

    .line 70
    #@46
    .line 71
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    #@49
    .line 74
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    #@4c
    .line 77
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v3

    #@50
    .line 81
    invoke-static {v4, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    #@53
    .line 84
    const/4 v3, 0x0

    #@54
    .line 85
    :goto_1
    array-length v6, v1

    #@55
    .line 86
    if-ge v3, v6, :cond_2

    .line 87
    #@57
    .line 88
    aget-object v6, v1, v3

    .line 89
    #@59
    .line 90
    new-instance v7, Ljava/util/concurrent/FutureTask;

    .line 91
    #@5b
    .line 92
    new-instance v8, Lax/wc/k;

    .line 93
    #@5d
    .line 94
    invoke-direct {v8, v6, v0, v2}, Lax/wc/k;-><init>(Lax/wc/e0;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 95
    .line 96
    #@60
    .line 97
    invoke-direct {v7, v8}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 98
    .line 99
    #@63
    .line 100
    invoke-interface {v6}, Lax/wc/e0;->a()Ljava/util/concurrent/Executor;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v6

    #@67
    .line 104
    invoke-interface {v6, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 105
    .line 106
    #@6a
    .line 107
    :try_start_1
    invoke-virtual {v7}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-object v6

    #@6e
    .line 111
    check-cast v6, Ljava/lang/Boolean;

    .line 112
    #@70
    .line 113
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    #@73
    .line 116
    move-result v6
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    #@74
    .line 117
    if-nez v6, :cond_2

    .line 118
    #@76
    .line 119
    goto :goto_4

    #@77
    .line 120
    :catch_0
    move-exception v6

    #@78
    .line 121
    goto :goto_2

    #@79
    .line 122
    :catch_1
    move-exception v6

    #@7a
    .line 123
    goto :goto_3

    #@7b
    .line 124
    :goto_2
    new-instance v7, Ljava/lang/StringBuilder;

    .line 125
    #@7d
    .line 126
    const-string v8, "Thread interrupted for Action["

    .line 127
    #@7f
    .line 128
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    #@82
    .line 131
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    #@85
    .line 134
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    #@88
    .line 137
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    #@8b
    .line 140
    move-result-object v7

    #@8c
    .line 141
    invoke-static {v4, v7, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 142
    .line 143
    #@8f
    .line 144
    goto :goto_4

    #@90
    .line 145
    :goto_3
    const-string v7, "Failed to run Action["

    .line 146
    #@92
    .line 147
    invoke-static {v7, v0, v5}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    #@95
    .line 150
    move-result-object v7

    #@96
    .line 151
    invoke-virtual {v6}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 152
    .line 153
    #@99
    .line 154
    move-result-object v6

    #@9a
    .line 155
    invoke-static {v4, v7, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 156
    .line 157
    #@9d
    .line 158
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 159
    #@9f
    .line 160
    goto :goto_1

    #@a0
    .line 161
    :catch_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    #@a2
    .line 163
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    #@a5
    .line 166
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    #@a8
    .line 169
    const-string v0, "]: failed to parse args: "

    .line 170
    #@aa
    .line 171
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    #@ad
    .line 174
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    #@b0
    .line 177
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    #@b3
    .line 180
    move-result-object v0

    #@b4
    .line 181
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 182
    .line 183
    #@b7
    .line 184
    :cond_2
    :goto_5
    return-void

    #@b8
    .line 185
    :pswitch_0
    check-cast v3, Lax/bd/k7;

    .line 186
    #@ba
    .line 187
    check-cast v2, Lax/bd/l9;

    .line 188
    #@bc
    .line 189
    check-cast v1, Lax/bd/f;

    .line 190
    #@be
    .line 191
    iget-object v0, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 192
    #@c0
    .line 193
    check-cast v0, Lax/bd/d3;

    .line 194
    #@c2
    .line 195
    iget-object v4, v3, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 196
    #@c4
    .line 197
    if-nez v4, :cond_3

    .line 198
    #@c6
    .line 199
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 200
    #@c8
    .line 201
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 202
    .line 203
    #@cb
    .line 204
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 205
    #@cd
    .line 206
    const-string v1, "[sgtm] Discarding data. Failed to update batch upload status."

    .line 207
    #@cf
    .line 208
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 209
    .line 210
    #@d2
    .line 211
    goto :goto_6

    #@d3
    .line 212
    :cond_3
    :try_start_2
    invoke-interface {v4, v2, v1}, Lax/bd/e1;->k0(Lax/bd/l9;Lax/bd/f;)V

    .line 213
    .line 214
    #@d6
    .line 215
    invoke-virtual {v3}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_3

    .line 216
    .line 217
    #@d9
    .line 218
    goto :goto_6

    #@da
    .line 219
    :catch_3
    move-exception v2

    #@db
    .line 220
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 221
    #@dd
    .line 222
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 223
    .line 224
    #@e0
    .line 225
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 226
    #@e2
    .line 227
    iget-wide v3, v1, Lax/bd/f;->q:J

    .line 228
    #@e4
    .line 229
    const-string v1, "[sgtm] Failed to update batch upload status, rowId, exception"

    .line 230
    #@e6
    .line 231
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v3

    #@ea
    .line 235
    invoke-virtual {v0, v1, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 236
    .line 237
    #@ed
    .line 238
    :goto_6
    return-void

    #@ee
    .line 239
    :pswitch_1
    check-cast v1, Lax/bd/e4;

    .line 240
    #@f0
    .line 241
    iget-object v0, v1, Lax/bd/e4;->e:Lax/bd/b9;

    .line 242
    #@f2
    .line 243
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 244
    .line 245
    #@f5
    .line 246
    check-cast v3, Lax/bd/f9;

    .line 247
    #@f7
    .line 248
    invoke-virtual {v3}, Lax/bd/f9;->k()Ljava/lang/Object;

    .line 249
    .line 250
    #@fa
    .line 251
    move-result-object v1

    #@fb
    .line 252
    check-cast v2, Lax/bd/l9;

    .line 253
    #@fd
    .line 254
    if-nez v1, :cond_4

    .line 255
    #@ff
    .line 256
    iget-object v1, v3, Lax/bd/f9;->X:Ljava/lang/String;

    .line 257
    #@101
    .line 258
    invoke-virtual {v0, v1, v2}, Lax/bd/b9;->W(Ljava/lang/String;Lax/bd/l9;)V

    .line 259
    .line 260
    #@104
    .line 261
    goto :goto_7

    #@105
    .line 262
    :cond_4
    invoke-virtual {v0, v3, v2}, Lax/bd/b9;->V(Lax/bd/f9;Lax/bd/l9;)V

    .line 263
    .line 264
    #@108
    .line 265
    :goto_7
    return-void

    #@109
    .line 266
    nop

    #@10a
    .line 267
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
