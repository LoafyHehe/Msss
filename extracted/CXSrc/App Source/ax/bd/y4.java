# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 16 registers

.class public final Lax/bd/y4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p2, p0, Lax/bd/y4;->q:B

    #@2
    iput-object p1, p0, Lax/bd/y4;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/y4;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    iget-object v2, p0, Lax/bd/y4;->X:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    #@8
    .line 9
    new-instance v0, Lax/wc/s0;

    .line 10
    #@a
    .line 11
    const/4 v3, 0x4

    #@b
    .line 12
    const-string v4, "Web view timed out."

    .line 13
    #@d
    .line 14
    invoke-direct {v0, v3, v4}, Lax/wc/s0;-><init>(ILjava/lang/String;)V

    .line 15
    .line 16
    #@10
    .line 17
    check-cast v2, Lax/wc/m;

    .line 18
    #@12
    .line 19
    iget-object v2, v2, Lax/wc/m;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    #@14
    .line 21
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1

    #@18
    .line 25
    check-cast v1, Lax/wc/l;

    .line 26
    #@1a
    .line 27
    if-nez v1, :cond_0

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_0
    invoke-virtual {v0}, Lax/wc/s0;->a()Lax/te/e;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v0

    #@21
    .line 34
    invoke-virtual {v1, v0}, Lax/wc/l;->a(Lax/te/e;)V

    .line 35
    .line 36
    #@24
    .line 37
    :goto_0
    return-void

    #@25
    .line 38
    :pswitch_0
    check-cast v2, Lax/bd/z5;

    .line 39
    #@27
    .line 40
    iget-object v0, v2, Lax/bd/z5;->A0:Lax/bd/o9;

    .line 41
    #@29
    .line 42
    iget-object v2, v0, Lax/bd/o9;->a:Lax/bd/d3;

    .line 43
    #@2b
    .line 44
    iget-object v3, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 45
    #@2d
    .line 46
    iget-object v4, v2, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 47
    #@2f
    .line 48
    iget-object v5, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 49
    #@31
    .line 50
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {v3}, Lax/bd/z2;->i()V

    .line 54
    .line 55
    #@37
    .line 56
    invoke-virtual {v0}, Lax/bd/o9;->c()Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v3

    #@3b
    .line 60
    if-nez v3, :cond_1

    .line 61
    #@3d
    .line 62
    goto/16 :goto_5

    .line 63
    #@3f
    .line 64
    :cond_1
    invoke-virtual {v0}, Lax/bd/o9;->b()Z

    .line 65
    .line 66
    #@42
    .line 67
    move-result v0

    #@43
    .line 68
    const-string v3, "_cc"

    .line 69
    #@45
    .line 70
    if-eqz v0, :cond_2

    .line 71
    #@47
    .line 72
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 73
    .line 74
    #@4a
    .line 75
    iget-object v0, v5, Lax/bd/k2;->F0:Lax/bd/j2;

    .line 76
    #@4c
    .line 77
    invoke-virtual {v0, v1}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 78
    .line 79
    #@4f
    .line 80
    new-instance v0, Landroid/os/Bundle;

    .line 81
    #@51
    .line 82
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 83
    .line 84
    #@54
    .line 85
    const-string v1, "source"

    .line 86
    #@56
    .line 87
    const-string v2, "(not set)"

    .line 88
    #@58
    .line 89
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    #@5b
    .line 92
    const-string v1, "medium"

    .line 93
    #@5d
    .line 94
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    #@60
    .line 97
    const-string v1, "_cis"

    .line 98
    #@62
    .line 99
    const-string v2, "intent"

    .line 100
    #@64
    .line 101
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    #@67
    .line 104
    const-wide/16 v1, 0x1

    .line 105
    #@69
    .line 106
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 107
    .line 108
    #@6c
    .line 109
    invoke-static {v4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 110
    .line 111
    #@6f
    .line 112
    const-string v1, "auto"

    .line 113
    #@71
    .line 114
    const-string v2, "_cmpx"

    .line 115
    #@73
    .line 116
    invoke-virtual {v4, v1, v2, v0}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 117
    .line 118
    #@76
    .line 119
    goto/16 :goto_4

    .line 120
    #@78
    .line 121
    :cond_2
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 122
    .line 123
    #@7b
    .line 124
    iget-object v0, v5, Lax/bd/k2;->F0:Lax/bd/j2;

    .line 125
    #@7d
    .line 126
    invoke-virtual {v0}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 127
    .line 128
    #@80
    .line 129
    move-result-object v6

    #@81
    .line 130
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 131
    .line 132
    #@84
    .line 133
    move-result v7

    #@85
    .line 134
    if-eqz v7, :cond_3

    .line 135
    #@87
    .line 136
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 137
    #@89
    .line 138
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 139
    .line 140
    #@8c
    .line 141
    iget-object v2, v2, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 142
    #@8e
    .line 143
    const-string v3, "Cache still valid but referrer not found"

    .line 144
    #@90
    .line 145
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 146
    .line 147
    #@93
    .line 148
    goto :goto_3

    #@94
    .line 149
    :cond_3
    iget-object v2, v5, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 150
    #@96
    .line 151
    invoke-virtual {v2}, Lax/bd/h2;->a()J

    .line 152
    .line 153
    #@99
    .line 154
    move-result-wide v7

    #@9a
    .line 155
    const-wide/32 v9, 0x36ee80

    .line 156
    .line 157
    #@9d
    .line 158
    div-long/2addr v7, v9

    #@9e
    .line 159
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 160
    .line 161
    #@a1
    .line 162
    move-result-object v2

    #@a2
    .line 163
    new-instance v6, Landroid/os/Bundle;

    .line 164
    #@a4
    .line 165
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 166
    .line 167
    #@a7
    .line 168
    new-instance v11, Landroid/util/Pair;

    .line 169
    #@a9
    .line 170
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 171
    .line 172
    #@ac
    .line 173
    move-result-object v12

    #@ad
    .line 174
    invoke-direct {v11, v12, v6}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 175
    .line 176
    #@b0
    .line 177
    invoke-virtual {v2}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 178
    .line 179
    #@b3
    .line 180
    move-result-object v12

    #@b4
    .line 181
    invoke-interface {v12}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    #@b7
    .line 184
    move-result-object v12

    #@b8
    .line 185
    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    #@bb
    .line 188
    move-result v13

    #@bc
    .line 189
    if-eqz v13, :cond_4

    .line 190
    #@be
    .line 191
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    #@c1
    .line 194
    move-result-object v13

    #@c2
    .line 195
    check-cast v13, Ljava/lang/String;

    .line 196
    #@c4
    .line 197
    invoke-virtual {v2, v13}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object v14

    #@c8
    .line 201
    invoke-virtual {v6, v13, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    #@cb
    .line 204
    goto :goto_1

    #@cc
    .line 205
    :cond_4
    const-wide/16 v12, -0x1

    .line 206
    #@ce
    .line 207
    add-long/2addr v7, v12

    #@cf
    .line 208
    mul-long v7, v7, v9

    .line 209
    #@d1
    .line 210
    iget-object v2, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 211
    #@d3
    .line 212
    check-cast v2, Landroid/os/Bundle;

    .line 213
    #@d5
    .line 214
    invoke-virtual {v2, v3, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 215
    .line 216
    #@d8
    .line 217
    iget-object v2, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 218
    #@da
    .line 219
    if-nez v2, :cond_5

    .line 220
    #@dc
    .line 221
    const-string v2, "app"

    .line 222
    #@de
    .line 223
    goto :goto_2

    #@df
    .line 224
    :cond_5
    check-cast v2, Ljava/lang/String;

    .line 225
    #@e1
    .line 226
    :goto_2
    invoke-static {v4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 227
    .line 228
    #@e4
    .line 229
    iget-object v3, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 230
    #@e6
    .line 231
    check-cast v3, Landroid/os/Bundle;

    .line 232
    #@e8
    .line 233
    const-string v6, "_cmp"

    .line 234
    #@ea
    .line 235
    invoke-virtual {v4, v2, v6, v3}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 236
    .line 237
    #@ed
    .line 238
    :goto_3
    invoke-virtual {v0, v1}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 239
    .line 240
    #@f0
    .line 241
    :goto_4
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 242
    .line 243
    #@f3
    .line 244
    iget-object v0, v5, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 245
    #@f5
    .line 246
    const-wide/16 v1, 0x0

    .line 247
    #@f7
    .line 248
    invoke-virtual {v0, v1, v2}, Lax/bd/h2;->b(J)V

    .line 249
    .line 250
    #@fa
    .line 251
    :goto_5
    return-void

    #@fb
    .line 252
    nop

    #@fc
    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
