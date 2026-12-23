# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 5 methods • 0 annotations • max 12 registers

.class public final Lax/bd/o3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/o3;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    return-void
.end method

.method public synthetic constructor <init>(Lax/wc/r;Ljava/lang/String;)V
    .locals 1

    #@0
    const/4 v0, 0x4

    #@1
    iput-byte v0, p0, Lax/bd/o3;->q:B

    #@3
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    #@8
    iput-object p2, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    #@a
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 15
    iput-byte p3, p0, Lax/bd/o3;->q:B

    #@2
    iput-object p2, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method

.method private final a()V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/wc/r;

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    #@8
    .line 9
    const-class v2, Lax/wc/b0;

    .line 10
    #@a
    .line 11
    monitor-enter v2

    #@b
    .line 12
    :try_start_0
    sget-object v3, Lax/wc/b0;->a:Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    #@d
    .line 14
    const/4 v4, 0x0

    #@e
    .line 15
    if-nez v3, :cond_0

    .line 16
    #@10
    .line 17
    :try_start_1
    const-string v3, "(function(){})()"

    .line 18
    #@12
    .line 19
    invoke-virtual {v0, v3, v4}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 20
    .line 21
    #@15
    .line 22
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 23
    #@17
    .line 24
    sput-object v3, Lax/wc/b0;->a:Ljava/lang/Boolean;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :catchall_0
    move-exception v0

    #@1b
    .line 28
    goto :goto_2

    #@1c
    .line 29
    :catch_0
    :try_start_2
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 30
    #@1e
    .line 31
    sput-object v3, Lax/wc/b0;->a:Ljava/lang/Boolean;

    .line 32
    #@20
    .line 33
    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result v3

    #@24
    .line 37
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@25
    .line 38
    if-eqz v3, :cond_1

    .line 39
    #@27
    .line 40
    invoke-virtual {v0, v1, v4}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 41
    .line 42
    #@2a
    .line 43
    goto :goto_1

    #@2b
    .line 44
    :cond_1
    const-string v2, "javascript:"

    .line 45
    #@2d
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v1

    #@31
    .line 50
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    :goto_1
    return-void

    #@35
    .line 54
    :goto_2
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@36
    .line 55
    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 11

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/o3;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    sget-object v1, Lax/y5/a;->d:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    #@e
    .line 15
    const-string v3, "Scheduling work "

    .line 16
    #@10
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v3, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    check-cast v3, Lax/f6/z;

    .line 23
    #@17
    .line 24
    iget-object v4, v3, Lax/f6/z;->a:Ljava/lang/String;

    .line 25
    #@19
    .line 26
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v2

    #@20
    .line 33
    invoke-virtual {v0, v1, v2}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    iget-object v0, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 37
    #@25
    .line 38
    check-cast v0, Lax/y5/a;

    .line 39
    #@27
    .line 40
    iget-object v0, v0, Lax/y5/a;->a:Lax/y5/b;

    .line 41
    #@29
    .line 42
    const/4 v1, 0x1

    #@2a
    .line 43
    new-array v1, v1, [Lax/f6/z;

    .line 44
    #@2c
    .line 45
    const/4 v2, 0x0

    #@2d
    .line 46
    aput-object v3, v1, v2

    .line 47
    #@2f
    .line 48
    invoke-virtual {v0, v1}, Lax/y5/b;->c([Lax/f6/z;)V

    .line 49
    .line 50
    #@32
    .line 51
    return-void

    #@33
    .line 52
    :pswitch_0
    invoke-direct {p0}, Lax/bd/o3;->a()V

    .line 53
    .line 54
    #@36
    .line 55
    return-void

    #@37
    .line 56
    :pswitch_1
    iget-object v0, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 57
    #@39
    .line 58
    check-cast v0, Lax/hc/h0;

    .line 59
    #@3b
    .line 60
    iget-object v2, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 61
    #@3d
    .line 62
    check-cast v2, Lax/ed/k;

    .line 63
    #@3f
    .line 64
    iget-object v3, v2, Lax/ed/k;->X:Lax/fc/c;

    .line 65
    #@41
    .line 66
    invoke-virtual {v3}, Lax/fc/c;->k()Z

    .line 67
    .line 68
    #@44
    .line 69
    move-result v4

    #@45
    .line 70
    if-eqz v4, :cond_5

    .line 71
    #@47
    .line 72
    iget-object v2, v2, Lax/ed/k;->Y:Lax/ic/c0;

    .line 73
    #@49
    .line 74
    invoke-static {v2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v3, v2, Lax/ic/c0;->Y:Lax/fc/c;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v3}, Lax/fc/c;->k()Z

    .line 80
    .line 81
    #@51
    .line 82
    move-result v4

    #@52
    .line 83
    if-nez v4, :cond_0

    .line 84
    #@54
    .line 85
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v1

    #@58
    .line 89
    new-instance v2, Ljava/lang/Exception;

    .line 90
    #@5a
    .line 91
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 92
    .line 93
    #@5d
    .line 94
    const-string v4, "Sign-in succeeded with resolve account failure: "

    .line 95
    #@5f
    .line 96
    const-string v5, "SignInCoordinator"

    .line 97
    #@61
    .line 98
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v1

    #@65
    .line 102
    invoke-static {v5, v1, v2}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 103
    .line 104
    #@68
    .line 105
    iget-object v1, v0, Lax/hc/h0;->k:Lax/hc/y;

    .line 106
    #@6a
    .line 107
    invoke-virtual {v1, v3}, Lax/hc/y;->b(Lax/fc/c;)V

    .line 108
    .line 109
    #@6d
    .line 110
    iget-object v0, v0, Lax/hc/h0;->j:Lax/dd/f;

    .line 111
    #@6f
    .line 112
    invoke-interface {v0}, Lax/gc/a$f;->b()V

    .line 113
    .line 114
    #@72
    .line 115
    goto :goto_3

    #@73
    .line 116
    :cond_0
    iget-object v3, v0, Lax/hc/h0;->k:Lax/hc/y;

    .line 117
    #@75
    .line 118
    iget-object v2, v2, Lax/ic/c0;->X:Landroid/os/IBinder;

    .line 119
    #@77
    .line 120
    if-nez v2, :cond_1

    .line 121
    #@79
    .line 122
    goto :goto_0

    #@7a
    .line 123
    :cond_1
    sget v1, Lax/ic/h$a;->e:I

    .line 124
    #@7c
    .line 125
    const-string v1, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 126
    #@7e
    .line 127
    invoke-interface {v2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object v4

    #@82
    .line 131
    instance-of v5, v4, Lax/ic/h;

    .line 132
    #@84
    .line 133
    if-eqz v5, :cond_2

    .line 134
    #@86
    .line 135
    move-object v1, v4

    #@87
    .line 136
    check-cast v1, Lax/ic/h;

    .line 137
    #@89
    .line 138
    goto :goto_0

    #@8a
    .line 139
    :cond_2
    new-instance v4, Lax/ic/f1;

    .line 140
    #@8c
    .line 141
    invoke-direct {v4, v2, v1}, Lax/vc/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 142
    .line 143
    #@8f
    .line 144
    move-object v1, v4

    #@90
    .line 145
    :goto_0
    iget-object v2, v0, Lax/hc/h0;->h:Ljava/util/Set;

    .line 146
    #@92
    .line 147
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    #@95
    .line 150
    if-eqz v1, :cond_4

    .line 151
    #@97
    .line 152
    if-nez v2, :cond_3

    .line 153
    #@99
    .line 154
    goto :goto_1

    #@9a
    .line 155
    :cond_3
    iput-object v1, v3, Lax/hc/y;->c:Lax/ic/h;

    .line 156
    #@9c
    .line 157
    iput-object v2, v3, Lax/hc/y;->d:Ljava/util/Set;

    .line 158
    #@9e
    .line 159
    iget-boolean v4, v3, Lax/hc/y;->e:Z

    .line 160
    #@a0
    .line 161
    if-eqz v4, :cond_6

    .line 162
    #@a2
    .line 163
    iget-object v3, v3, Lax/hc/y;->a:Lax/gc/a$f;

    .line 164
    #@a4
    .line 165
    invoke-interface {v3, v1, v2}, Lax/gc/a$f;->j(Lax/ic/h;Ljava/util/Set;)V

    .line 166
    .line 167
    #@a7
    .line 168
    goto :goto_2

    #@a8
    .line 169
    :cond_4
    :goto_1
    new-instance v1, Ljava/lang/Exception;

    .line 170
    #@aa
    .line 171
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 172
    .line 173
    #@ad
    .line 174
    const-string v2, "GoogleApiManager"

    .line 175
    #@af
    .line 176
    const-string v4, "Received null response from onSignInSuccess"

    .line 177
    #@b1
    .line 178
    invoke-static {v2, v4, v1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 179
    .line 180
    #@b4
    .line 181
    new-instance v1, Lax/fc/c;

    .line 182
    #@b6
    .line 183
    const/4 v2, 0x4

    #@b7
    .line 184
    invoke-direct {v1, v2}, Lax/fc/c;-><init>(I)V

    .line 185
    .line 186
    #@ba
    .line 187
    invoke-virtual {v3, v1}, Lax/hc/y;->b(Lax/fc/c;)V

    .line 188
    .line 189
    #@bd
    .line 190
    goto :goto_2

    #@be
    .line 191
    :cond_5
    iget-object v1, v0, Lax/hc/h0;->k:Lax/hc/y;

    .line 192
    #@c0
    .line 193
    invoke-virtual {v1, v3}, Lax/hc/y;->b(Lax/fc/c;)V

    .line 194
    .line 195
    #@c3
    .line 196
    :cond_6
    :goto_2
    iget-object v0, v0, Lax/hc/h0;->j:Lax/dd/f;

    .line 197
    #@c5
    .line 198
    invoke-interface {v0}, Lax/gc/a$f;->b()V

    .line 199
    .line 200
    #@c8
    .line 201
    :goto_3
    return-void

    #@c9
    .line 202
    :pswitch_2
    iget-object v0, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 203
    #@cb
    .line 204
    check-cast v0, Lax/bd/k7;

    .line 205
    #@cd
    .line 206
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 207
    #@cf
    .line 208
    check-cast v1, Lax/bd/d3;

    .line 209
    #@d1
    .line 210
    iget-object v2, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 211
    #@d3
    .line 212
    if-nez v2, :cond_7

    .line 213
    #@d5
    .line 214
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 215
    #@d7
    .line 216
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 217
    .line 218
    #@da
    .line 219
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 220
    #@dc
    .line 221
    const-string v1, "Failed to send app backgrounded"

    .line 222
    #@de
    .line 223
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 224
    .line 225
    #@e1
    .line 226
    goto :goto_4

    #@e2
    .line 227
    :cond_7
    :try_start_0
    iget-object v3, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 228
    #@e4
    .line 229
    check-cast v3, Lax/bd/l9;

    .line 230
    #@e6
    .line 231
    invoke-interface {v2, v3}, Lax/bd/e1;->e0(Lax/bd/l9;)V

    .line 232
    .line 233
    #@e9
    .line 234
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 235
    .line 236
    #@ec
    .line 237
    goto :goto_4

    #@ed
    .line 238
    :catch_0
    move-exception v0

    #@ee
    .line 239
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 240
    #@f0
    .line 241
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 242
    .line 243
    #@f3
    .line 244
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 245
    #@f5
    .line 246
    const-string v2, "Failed to send app backgrounded to the service"

    .line 247
    #@f7
    .line 248
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    #@fa
    .line 251
    :goto_4
    return-void

    #@fb
    .line 252
    :pswitch_3
    iget-object v0, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 253
    #@fd
    .line 254
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 255
    #@ff
    .line 256
    monitor-enter v0

    #@100
    .line 257
    :try_start_1
    iget-object v1, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 258
    #@102
    .line 259
    check-cast v1, Lax/bd/z5;

    .line 260
    #@104
    .line 261
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 262
    #@106
    .line 263
    check-cast v1, Lax/bd/d3;

    .line 264
    #@108
    .line 265
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 266
    #@10a
    .line 267
    invoke-virtual {v1}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 268
    .line 269
    #@10d
    .line 270
    move-result-object v1

    #@10e
    .line 271
    invoke-virtual {v1}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 272
    .line 273
    #@111
    .line 274
    move-result-object v1

    #@112
    .line 275
    sget-object v3, Lax/bd/a1;->b0:Lax/bd/z0;

    .line 276
    #@114
    .line 277
    invoke-virtual {v2, v1, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 278
    .line 279
    #@117
    .line 280
    move-result v1

    #@118
    .line 281
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 282
    .line 283
    #@11b
    .line 284
    move-result-object v1

    #@11c
    .line 285
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 286
    .line 287
    #@11f
    .line 288
    :try_start_2
    iget-object v1, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 289
    #@121
    .line 290
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 291
    #@123
    .line 292
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 293
    .line 294
    #@126
    .line 295
    monitor-exit v0

    #@127
    .line 296
    return-void

    #@128
    .line 297
    :catchall_0
    move-exception v1

    #@129
    .line 298
    goto :goto_5

    #@12a
    .line 299
    :catchall_1
    move-exception v1

    #@12b
    .line 300
    iget-object v2, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 301
    #@12d
    .line 302
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 303
    #@12f
    .line 304
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 305
    .line 306
    #@132
    .line 307
    throw v1

    #@133
    .line 308
    :goto_5
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@134
    .line 309
    throw v1

    #@135
    .line 310
    :pswitch_4
    iget-object v0, p0, Lax/bd/o3;->Y:Ljava/lang/Object;

    .line 311
    #@137
    .line 312
    check-cast v0, Lax/bd/e4;

    .line 313
    #@139
    .line 314
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 315
    #@13b
    .line 316
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 317
    .line 318
    #@13e
    .line 319
    iget-object v2, p0, Lax/bd/o3;->X:Ljava/lang/Object;

    .line 320
    #@140
    .line 321
    check-cast v2, Lax/bd/l9;

    .line 322
    #@142
    .line 323
    const-string v3, "app_id=?"

    .line 324
    #@144
    .line 325
    iget-object v4, v0, Lax/bd/b9;->H0:Ljava/util/ArrayList;

    .line 326
    #@146
    .line 327
    if-eqz v4, :cond_8

    .line 328
    #@148
    .line 329
    new-instance v4, Ljava/util/ArrayList;

    .line 330
    #@14a
    .line 331
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 332
    .line 333
    #@14d
    .line 334
    iput-object v4, v0, Lax/bd/b9;->I0:Ljava/util/ArrayList;

    .line 335
    #@14f
    .line 336
    iget-object v5, v0, Lax/bd/b9;->H0:Ljava/util/ArrayList;

    .line 337
    #@151
    .line 338
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 339
    .line 340
    #@154
    .line 341
    :cond_8
    iget-object v4, v0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 342
    #@156
    .line 343
    invoke-static {v4}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 344
    .line 345
    #@159
    .line 346
    iget-object v5, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 347
    #@15b
    .line 348
    check-cast v5, Lax/bd/d3;

    .line 349
    #@15d
    .line 350
    iget-object v6, v2, Lax/bd/l9;->q:Ljava/lang/String;

    .line 351
    #@15f
    .line 352
    invoke-static {v6}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 353
    .line 354
    #@162
    .line 355
    invoke-static {v6}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 356
    .line 357
    #@165
    .line 358
    invoke-virtual {v4}, Lax/bd/f4;->i()V

    .line 359
    .line 360
    #@168
    .line 361
    invoke-virtual {v4}, Lax/bd/n8;->j()V

    .line 362
    .line 363
    #@16b
    .line 364
    :try_start_3
    invoke-virtual {v4}, Lax/bd/v;->Z()Landroid/database/sqlite/SQLiteDatabase;

    .line 365
    .line 366
    #@16e
    .line 367
    move-result-object v4

    #@16f
    .line 368
    filled-new-array {v6}, [Ljava/lang/String;

    .line 369
    .line 370
    #@172
    .line 371
    move-result-object v7

    #@173
    .line 372
    const-string v8, "apps"

    .line 373
    #@175
    .line 374
    invoke-virtual {v4, v8, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 375
    .line 376
    #@178
    .line 377
    move-result v8

    #@179
    .line 378
    const-string v9, "events"

    .line 379
    #@17b
    .line 380
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 381
    .line 382
    #@17e
    .line 383
    move-result v9

    #@17f
    .line 384
    add-int/2addr v8, v9

    #@180
    .line 385
    const-string v9, "events_snapshot"

    .line 386
    #@182
    .line 387
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 388
    .line 389
    #@185
    .line 390
    move-result v9

    #@186
    .line 391
    add-int/2addr v8, v9

    #@187
    .line 392
    const-string v9, "user_attributes"

    .line 393
    #@189
    .line 394
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 395
    .line 396
    #@18c
    .line 397
    move-result v9

    #@18d
    .line 398
    add-int/2addr v8, v9

    #@18e
    .line 399
    const-string v9, "conditional_properties"

    .line 400
    #@190
    .line 401
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 402
    .line 403
    #@193
    .line 404
    move-result v9

    #@194
    .line 405
    add-int/2addr v8, v9

    #@195
    .line 406
    const-string v9, "raw_events"

    .line 407
    #@197
    .line 408
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 409
    .line 410
    #@19a
    .line 411
    move-result v9

    #@19b
    .line 412
    add-int/2addr v8, v9

    #@19c
    .line 413
    const-string v9, "raw_events_metadata"

    .line 414
    #@19e
    .line 415
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 416
    .line 417
    #@1a1
    .line 418
    move-result v9

    #@1a2
    .line 419
    add-int/2addr v8, v9

    #@1a3
    .line 420
    const-string v9, "queue"

    .line 421
    #@1a5
    .line 422
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 423
    .line 424
    #@1a8
    .line 425
    move-result v9

    #@1a9
    .line 426
    add-int/2addr v8, v9

    #@1aa
    .line 427
    const-string v9, "audience_filter_values"

    .line 428
    #@1ac
    .line 429
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 430
    .line 431
    #@1af
    .line 432
    move-result v9

    #@1b0
    .line 433
    add-int/2addr v8, v9

    #@1b1
    .line 434
    const-string v9, "main_event_params"

    .line 435
    #@1b3
    .line 436
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 437
    .line 438
    #@1b6
    .line 439
    move-result v9

    #@1b7
    .line 440
    add-int/2addr v8, v9

    #@1b8
    .line 441
    const-string v9, "default_event_params"

    .line 442
    #@1ba
    .line 443
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 444
    .line 445
    #@1bd
    .line 446
    move-result v9

    #@1be
    .line 447
    add-int/2addr v8, v9

    #@1bf
    .line 448
    const-string v9, "trigger_uris"

    .line 449
    #@1c1
    .line 450
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 451
    .line 452
    #@1c4
    .line 453
    move-result v9

    #@1c5
    .line 454
    add-int/2addr v8, v9

    #@1c6
    .line 455
    const-string v9, "upload_queue"

    .line 456
    #@1c8
    .line 457
    invoke-virtual {v4, v9, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 458
    .line 459
    #@1cb
    .line 460
    move-result v9

    #@1cc
    .line 461
    add-int/2addr v8, v9

    #@1cd
    .line 462
    sget-object v9, Lax/xc/dc;->X:Lax/xc/dc;

    .line 463
    #@1cf
    .line 464
    iget-object v9, v9, Lax/xc/dc;->q:Lax/mf/u;

    .line 465
    #@1d1
    .line 466
    invoke-interface {v9}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 467
    .line 468
    #@1d4
    .line 469
    move-result-object v9

    #@1d5
    .line 470
    check-cast v9, Lax/xc/ec;

    .line 471
    #@1d7
    .line 472
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    .line 474
    #@1da
    .line 475
    iget-object v9, v5, Lax/bd/d3;->Z:Lax/bd/l;

    .line 476
    #@1dc
    .line 477
    sget-object v10, Lax/bd/a1;->j1:Lax/bd/z0;

    .line 478
    #@1de
    .line 479
    invoke-virtual {v9, v1, v10}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 480
    .line 481
    #@1e1
    .line 482
    move-result v1

    #@1e2
    .line 483
    if-eqz v1, :cond_9

    .line 484
    #@1e4
    .line 485
    const-string v1, "no_data_mode_events"

    .line 486
    #@1e6
    .line 487
    invoke-virtual {v4, v1, v3, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 488
    .line 489
    #@1e9
    .line 490
    move-result v1

    #@1ea
    .line 491
    add-int/2addr v8, v1

    #@1eb
    .line 492
    goto :goto_6

    #@1ec
    .line 493
    :catch_1
    move-exception v1

    #@1ed
    .line 494
    goto :goto_7

    #@1ee
    .line 495
    :cond_9
    :goto_6
    if-lez v8, :cond_a

    .line 496
    #@1f0
    .line 497
    iget-object v1, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 498
    #@1f2
    .line 499
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 500
    .line 501
    #@1f5
    .line 502
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 503
    #@1f7
    .line 504
    const-string v3, "Reset analytics data. app, records"

    .line 505
    #@1f9
    .line 506
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 507
    .line 508
    #@1fc
    .line 509
    move-result-object v4

    #@1fd
    .line 510
    invoke-virtual {v1, v3, v6, v4}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1

    .line 511
    .line 512
    #@200
    .line 513
    goto :goto_8

    #@201
    .line 514
    :goto_7
    iget-object v3, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 515
    #@203
    .line 516
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 517
    .line 518
    #@206
    .line 519
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 520
    #@208
    .line 521
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 522
    .line 523
    #@20b
    .line 524
    move-result-object v4

    #@20c
    .line 525
    const-string v5, "Error resetting analytics data. appId, error"

    .line 526
    #@20e
    .line 527
    invoke-virtual {v3, v5, v4, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 528
    .line 529
    #@211
    .line 530
    :cond_a
    :goto_8
    iget-boolean v1, v2, Lax/bd/l9;->q0:Z

    .line 531
    #@213
    .line 532
    if-eqz v1, :cond_b

    .line 533
    #@215
    .line 534
    invoke-virtual {v0, v2}, Lax/bd/b9;->X(Lax/bd/l9;)V

    .line 535
    .line 536
    #@218
    .line 537
    :cond_b
    return-void

    #@219
    .line 538
    nop

    #@21a
    .line 539
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
