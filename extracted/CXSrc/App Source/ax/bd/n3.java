# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 8 registers

.class public final Lax/bd/n3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/fd/c0;Ljava/util/concurrent/Callable;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x4

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/n3;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 12
    iput-byte p3, p0, Lax/bd/n3;->q:B

    #@2
    iput-object p2, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/n3;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/fd/c0;

    .line 9
    #@9
    .line 10
    :try_start_0
    iget-object v1, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v1, Ljava/util/concurrent/Callable;

    .line 13
    #@d
    .line 14
    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    invoke-virtual {v0, v1}, Lax/fd/c0;->o(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    #@14
    .line 21
    goto :goto_2

    #@15
    .line 22
    :catchall_0
    move-exception v1

    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :catch_0
    move-exception v1

    #@18
    .line 25
    goto :goto_1

    #@19
    .line 26
    :goto_0
    new-instance v2, Ljava/lang/RuntimeException;

    .line 27
    #@1b
    .line 28
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-virtual {v0, v2}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 32
    .line 33
    #@21
    .line 34
    goto :goto_2

    #@22
    .line 35
    :goto_1
    invoke-virtual {v0, v1}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 36
    .line 37
    #@25
    .line 38
    :goto_2
    return-void

    #@26
    .line 39
    :pswitch_0
    iget-object v0, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    .line 40
    #@28
    .line 41
    check-cast v0, Lax/fd/q;

    .line 42
    #@2a
    .line 43
    iget-object v1, v0, Lax/fd/q;->Y:Lax/fd/c0;

    .line 44
    #@2c
    .line 45
    :try_start_1
    iget-object v2, v0, Lax/fd/q;->X:Lax/fd/a;

    .line 46
    #@2e
    .line 47
    iget-object v3, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    .line 48
    #@30
    .line 49
    check-cast v3, Lax/fd/i;

    .line 50
    #@32
    .line 51
    invoke-interface {v2, v3}, Lax/fd/a;->c(Lax/fd/i;)Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v2

    #@36
    .line 55
    check-cast v2, Lax/fd/i;
    :try_end_1
    .catch Lax/fd/g; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 56
    #@38
    .line 57
    if-nez v2, :cond_0

    .line 58
    #@3a
    .line 59
    new-instance v1, Ljava/lang/NullPointerException;

    .line 60
    #@3c
    .line 61
    const-string v2, "Continuation returned null"

    .line 62
    #@3e
    .line 63
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v1}, Lax/fd/q;->e(Ljava/lang/Exception;)V

    .line 67
    .line 68
    #@44
    .line 69
    goto :goto_5

    #@45
    .line 70
    :cond_0
    sget-object v1, Lax/fd/k;->b:Lax/fd/a0;

    .line 71
    #@47
    .line 72
    invoke-virtual {v2, v1, v0}, Lax/fd/i;->e(Ljava/util/concurrent/Executor;Lax/fd/f;)Lax/fd/c0;

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {v2, v1, v0}, Lax/fd/i;->d(Ljava/util/concurrent/Executor;Lax/fd/e;)Lax/fd/c0;

    .line 76
    .line 77
    #@4d
    .line 78
    invoke-virtual {v2, v1, v0}, Lax/fd/i;->a(Ljava/util/concurrent/Executor;Lax/fd/c;)V

    .line 79
    .line 80
    #@50
    .line 81
    goto :goto_5

    #@51
    .line 82
    :catch_1
    move-exception v0

    #@52
    .line 83
    goto :goto_3

    #@53
    .line 84
    :catch_2
    move-exception v0

    #@54
    .line 85
    goto :goto_4

    #@55
    .line 86
    :goto_3
    invoke-virtual {v1, v0}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 87
    .line 88
    #@58
    .line 89
    goto :goto_5

    #@59
    .line 90
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v2

    #@5d
    .line 94
    instance-of v2, v2, Ljava/lang/Exception;

    .line 95
    #@5f
    .line 96
    if-eqz v2, :cond_1

    .line 97
    #@61
    .line 98
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v0

    #@65
    .line 102
    check-cast v0, Ljava/lang/Exception;

    .line 103
    #@67
    .line 104
    invoke-virtual {v1, v0}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 105
    .line 106
    #@6a
    .line 107
    goto :goto_5

    #@6b
    .line 108
    :cond_1
    invoke-virtual {v1, v0}, Lax/fd/c0;->n(Ljava/lang/Exception;)V

    .line 109
    .line 110
    #@6e
    .line 111
    :goto_5
    return-void

    #@6f
    .line 112
    :pswitch_1
    iget-object v0, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    .line 113
    #@71
    .line 114
    check-cast v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 115
    #@73
    .line 116
    iget-object v1, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 117
    #@75
    .line 118
    iget-object v1, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 119
    #@77
    .line 120
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 121
    .line 122
    #@7a
    .line 123
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 124
    #@7c
    .line 125
    iget-object v2, v0, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 126
    #@7e
    .line 127
    if-eqz v2, :cond_2

    .line 128
    #@80
    .line 129
    iget-object v0, v0, Lax/bd/d3;->H0:Ljava/lang/Boolean;

    .line 130
    #@82
    .line 131
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    .line 133
    #@85
    .line 134
    move-result v0

    #@86
    .line 135
    if-eqz v0, :cond_2

    .line 136
    #@88
    .line 137
    const/4 v0, 0x1

    #@89
    .line 138
    goto :goto_6

    #@8a
    .line 139
    :cond_2
    const/4 v0, 0x0

    #@8b
    .line 140
    :goto_6
    iget-object v2, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    .line 141
    #@8d
    .line 142
    check-cast v2, Lax/xc/i1;

    .line 143
    #@8f
    .line 144
    invoke-virtual {v1, v2, v0}, Lax/bd/j9;->W(Lax/xc/i1;Z)V

    .line 145
    .line 146
    #@92
    .line 147
    return-void

    #@93
    .line 148
    :pswitch_2
    iget-object v0, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    .line 149
    #@95
    .line 150
    check-cast v0, Lax/bd/k7;

    .line 151
    #@97
    .line 152
    iget-object v1, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 153
    #@99
    .line 154
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 155
    #@9b
    .line 156
    check-cast v2, Lax/bd/d3;

    .line 157
    #@9d
    .line 158
    if-nez v1, :cond_3

    .line 159
    #@9f
    .line 160
    iget-object v0, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 161
    #@a1
    .line 162
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 163
    .line 164
    #@a4
    .line 165
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 166
    #@a6
    .line 167
    const-string v1, "Discarding data. Failed to send app launch"

    .line 168
    #@a8
    .line 169
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 170
    .line 171
    #@ab
    .line 172
    goto :goto_9

    #@ac
    .line 173
    :cond_3
    :try_start_2
    iget-object v3, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    .line 174
    #@ae
    .line 175
    check-cast v3, Lax/bd/l9;

    .line 176
    #@b0
    .line 177
    iget-object v4, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 178
    #@b2
    .line 179
    sget-object v5, Lax/bd/a1;->d1:Lax/bd/z0;

    .line 180
    #@b4
    .line 181
    const/4 v6, 0x0

    #@b5
    .line 182
    invoke-virtual {v4, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 183
    .line 184
    #@b8
    .line 185
    move-result v4

    #@b9
    .line 186
    if-eqz v4, :cond_4

    .line 187
    #@bb
    .line 188
    invoke-virtual {v0, v1, v6, v3}, Lax/bd/k7;->A(Lax/bd/e1;Lax/jc/a;Lax/bd/l9;)V

    .line 189
    .line 190
    #@be
    .line 191
    goto :goto_7

    #@bf
    .line 192
    :catch_3
    move-exception v0

    #@c0
    .line 193
    goto :goto_8

    #@c1
    .line 194
    :cond_4
    :goto_7
    invoke-interface {v1, v3}, Lax/bd/e1;->c1(Lax/bd/l9;)V

    .line 195
    .line 196
    #@c4
    .line 197
    invoke-virtual {v2}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v4

    #@c8
    .line 201
    invoke-virtual {v4}, Lax/bd/o1;->n()Z

    .line 202
    .line 203
    #@cb
    .line 204
    iget-object v4, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 205
    #@cd
    .line 206
    invoke-virtual {v4, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 207
    .line 208
    #@d0
    .line 209
    invoke-virtual {v0, v1, v6, v3}, Lax/bd/k7;->A(Lax/bd/e1;Lax/jc/a;Lax/bd/l9;)V

    .line 210
    .line 211
    #@d3
    .line 212
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_3

    .line 213
    .line 214
    #@d6
    .line 215
    goto :goto_9

    #@d7
    .line 216
    :goto_8
    iget-object v1, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 217
    #@d9
    .line 218
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 219
    .line 220
    #@dc
    .line 221
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 222
    #@de
    .line 223
    const-string v2, "Failed to send app launch to the service"

    .line 224
    #@e0
    .line 225
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    #@e3
    .line 228
    :goto_9
    return-void

    #@e4
    .line 229
    :pswitch_3
    iget-object v0, p0, Lax/bd/n3;->Y:Ljava/lang/Object;

    .line 230
    #@e6
    .line 231
    check-cast v0, Lax/bd/e4;

    .line 232
    #@e8
    .line 233
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 234
    #@ea
    .line 235
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 236
    .line 237
    #@ed
    .line 238
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 239
    .line 240
    #@f0
    .line 241
    move-result-object v1

    #@f1
    .line 242
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 243
    .line 244
    #@f4
    .line 245
    invoke-virtual {v0}, Lax/bd/b9;->l0()V

    .line 246
    .line 247
    #@f7
    .line 248
    iget-object v1, p0, Lax/bd/n3;->X:Ljava/lang/Object;

    .line 249
    #@f9
    .line 250
    check-cast v1, Lax/bd/l9;

    .line 251
    #@fb
    .line 252
    iget-object v2, v1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 253
    #@fd
    .line 254
    invoke-static {v2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 255
    .line 256
    #@100
    .line 257
    invoke-virtual {v0, v1}, Lax/bd/b9;->b0(Lax/bd/l9;)Lax/bd/d2;

    .line 258
    .line 259
    #@103
    .line 260
    return-void

    #@104
    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
