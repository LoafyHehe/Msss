# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 21 fields • 23 methods • 0 annotations • max 56 registers

.class public final Lax/bd/z5;
.super Lax/bd/d1;
.source "SourceFile"


# instance fields
.field public final A0:Lax/bd/o9;

.field public B0:Z

.field public C0:Lax/bd/e5;

.field public D0:Lax/bd/v5;

.field public E0:Lax/bd/b5;

.field public final F0:Lax/bd/i5;

.field public Y:Lax/bd/p5;

.field public Z:Lax/bd/w8;

.field public final n0:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public o0:Z

.field public final p0:Ljava/util/concurrent/atomic/AtomicReference;

.field public final q0:Ljava/lang/Object;

.field public r0:Z

.field public s0:I

.field public t0:Lax/bd/w4;

.field public u0:Lax/bd/t4;

.field public v0:Ljava/util/PriorityQueue;

.field public w0:Z

.field public x0:Lax/bd/l4;

.field public final y0:Ljava/util/concurrent/atomic/AtomicLong;

.field public z0:J


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 3

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/d1;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/bd/z5;->n0:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 10
    #@a
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/bd/z5;->q0:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    const/4 v0, 0x0

    #@12
    .line 19
    iput-boolean v0, p0, Lax/bd/z5;->r0:Z

    .line 20
    #@14
    .line 21
    const/4 v0, 0x1

    #@15
    .line 22
    iput v0, p0, Lax/bd/z5;->s0:I

    .line 23
    #@17
    .line 24
    iput-boolean v0, p0, Lax/bd/z5;->B0:Z

    .line 25
    #@19
    .line 26
    new-instance v0, Lax/bd/i5;

    .line 27
    #@1b
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    #@1e
    .line 31
    iput-object p0, v0, Lax/bd/i5;->q:Ljava/lang/Object;

    .line 32
    #@20
    .line 33
    iput-object v0, p0, Lax/bd/z5;->F0:Lax/bd/i5;

    .line 34
    #@22
    .line 35
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    #@24
    .line 37
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 38
    .line 39
    #@27
    .line 40
    iput-object v0, p0, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 41
    #@29
    .line 42
    sget-object v0, Lax/bd/l4;->c:Lax/bd/l4;

    .line 43
    #@2b
    .line 44
    iput-object v0, p0, Lax/bd/z5;->x0:Lax/bd/l4;

    .line 45
    #@2d
    .line 46
    const-wide/16 v0, -0x1

    .line 47
    #@2f
    .line 48
    iput-wide v0, p0, Lax/bd/z5;->z0:J

    .line 49
    #@31
    .line 50
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 51
    #@33
    .line 52
    const-wide/16 v1, 0x0

    .line 53
    #@35
    .line 54
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 55
    .line 56
    #@38
    .line 57
    iput-object v0, p0, Lax/bd/z5;->y0:Ljava/util/concurrent/atomic/AtomicLong;

    .line 58
    #@3a
    .line 59
    new-instance v0, Lax/bd/o9;

    .line 60
    #@3c
    .line 61
    invoke-direct {v0, p1}, Lax/bd/o9;-><init>(Lax/bd/d3;)V

    .line 62
    .line 63
    #@3f
    .line 64
    iput-object v0, p0, Lax/bd/z5;->A0:Lax/bd/o9;

    .line 65
    #@41
    .line 66
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v1, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 6
    #@6
    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    instance-of v1, v1, Landroid/app/Application;

    .line 12
    #@c
    .line 13
    if-eqz v1, :cond_0

    .line 14
    #@e
    .line 15
    iget-object v1, p0, Lax/bd/z5;->Y:Lax/bd/p5;

    .line 16
    #@10
    .line 17
    if-eqz v1, :cond_0

    .line 18
    #@12
    .line 19
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 20
    #@14
    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    check-cast v0, Landroid/app/Application;

    .line 26
    #@1a
    .line 27
    iget-object v1, p0, Lax/bd/z5;->Y:Lax/bd/p5;

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 30
    .line 31
    #@1f
    .line 32
    :cond_0
    return-void
.end method

.method public final B(Landroid/os/Bundle;IJ)V
    .locals 10

    #@0
    .line 1
    iget-object v3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v3, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v4, Lax/bd/l4;->c:Lax/bd/l4;

    .line 9
    #@9
    .line 10
    sget-object v4, Lax/bd/j4;->X:Lax/bd/j4;

    .line 11
    #@b
    .line 12
    iget-object v4, v4, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 13
    #@d
    .line 14
    array-length v5, v4

    #@e
    .line 15
    const/4 v6, 0x0

    #@f
    .line 16
    :goto_0
    const/4 v7, 0x0

    #@10
    .line 17
    if-ge v6, v5, :cond_3

    .line 18
    #@12
    .line 19
    aget-object v8, v4, v6

    .line 20
    #@14
    .line 21
    iget-object v8, v8, Lax/bd/k4;->q:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-virtual {p1, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v9

    #@1a
    .line 27
    if-eqz v9, :cond_2

    .line 28
    #@1c
    .line 29
    invoke-virtual {p1, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v8

    #@20
    .line 33
    if-eqz v8, :cond_2

    .line 34
    #@22
    .line 35
    const-string v9, "granted"

    .line 36
    #@24
    .line 37
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result v9

    #@28
    .line 41
    if-eqz v9, :cond_0

    .line 42
    #@2a
    .line 43
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    #@2c
    .line 45
    goto :goto_1

    #@2d
    .line 46
    :cond_0
    const-string v9, "denied"

    .line 47
    #@2f
    .line 48
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v9

    #@33
    .line 52
    if-eqz v9, :cond_1

    .line 53
    #@35
    .line 54
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    #@37
    .line 56
    goto :goto_1

    #@38
    .line 57
    :cond_1
    move-object v9, v7

    #@39
    .line 58
    :goto_1
    if-nez v9, :cond_2

    .line 59
    #@3b
    .line 60
    goto :goto_2

    #@3c
    .line 61
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 62
    #@3e
    .line 63
    goto :goto_0

    #@3f
    .line 64
    :cond_3
    move-object v8, v7

    #@40
    .line 65
    :goto_2
    if-eqz v8, :cond_4

    .line 66
    #@42
    .line 67
    iget-object v4, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 68
    #@44
    .line 69
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 70
    .line 71
    #@47
    .line 72
    iget-object v4, v4, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 73
    #@49
    .line 74
    const-string v5, "Ignoring invalid consent setting"

    .line 75
    #@4b
    .line 76
    invoke-virtual {v4, v8, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    #@4e
    .line 79
    iget-object v4, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 80
    #@50
    .line 81
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 82
    .line 83
    #@53
    .line 84
    iget-object v4, v4, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 85
    #@55
    .line 86
    const-string v5, "Valid consent values are \'granted\', \'denied\'"

    .line 87
    #@57
    .line 88
    invoke-virtual {v4, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    :cond_4
    iget-object v3, v3, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 92
    #@5c
    .line 93
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 94
    .line 95
    #@5f
    .line 96
    invoke-virtual {v3}, Lax/bd/z2;->o()Z

    .line 97
    .line 98
    #@62
    .line 99
    move-result v3

    #@63
    .line 100
    invoke-static {p2, p1}, Lax/bd/l4;->b(ILandroid/os/Bundle;)Lax/bd/l4;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v4

    #@67
    .line 104
    iget-object v5, v4, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 105
    #@69
    .line 106
    invoke-virtual {v5}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object v5

    #@6d
    .line 110
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v5

    #@71
    .line 114
    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    #@74
    .line 117
    move-result v6

    #@75
    .line 118
    sget-object v8, Lax/bd/i4;->X:Lax/bd/i4;

    .line 119
    #@77
    .line 120
    if-eqz v6, :cond_6

    .line 121
    #@79
    .line 122
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v6

    #@7d
    .line 126
    check-cast v6, Lax/bd/i4;

    .line 127
    #@7f
    .line 128
    if-eq v6, v8, :cond_5

    .line 129
    #@81
    .line 130
    invoke-virtual {p0, v4, v3}, Lax/bd/z5;->D(Lax/bd/l4;Z)V

    .line 131
    .line 132
    #@84
    .line 133
    :cond_6
    invoke-static {p2, p1}, Lax/bd/z;->c(ILandroid/os/Bundle;)Lax/bd/z;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object v4

    #@88
    .line 137
    iget-object v5, v4, Lax/bd/z;->e:Ljava/util/EnumMap;

    .line 138
    #@8a
    .line 139
    invoke-virtual {v5}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object v5

    #@8e
    .line 143
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    #@91
    .line 146
    move-result-object v5

    #@92
    .line 147
    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    #@95
    .line 150
    move-result v6

    #@96
    .line 151
    if-eqz v6, :cond_8

    .line 152
    #@98
    .line 153
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object v6

    #@9c
    .line 157
    check-cast v6, Lax/bd/i4;

    .line 158
    #@9e
    .line 159
    if-eq v6, v8, :cond_7

    .line 160
    #@a0
    .line 161
    invoke-virtual {p0, v4, v3}, Lax/bd/z5;->C(Lax/bd/z;Z)V

    .line 162
    .line 163
    #@a3
    .line 164
    :cond_8
    if-nez p1, :cond_9

    .line 165
    #@a5
    .line 166
    goto :goto_3

    #@a6
    .line 167
    :cond_9
    const-string v4, "ad_personalization"

    .line 168
    #@a8
    .line 169
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    #@ab
    .line 172
    move-result-object v1

    #@ac
    .line 173
    invoke-static {v1}, Lax/bd/l4;->d(Ljava/lang/String;)Lax/bd/i4;

    .line 174
    .line 175
    #@af
    .line 176
    move-result-object v1

    #@b0
    .line 177
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 178
    .line 179
    #@b3
    .line 180
    move-result v1

    #@b4
    .line 181
    const/4 v4, 0x2

    #@b5
    .line 182
    if-eq v1, v4, :cond_b

    .line 183
    #@b7
    .line 184
    const/4 v4, 0x3

    #@b8
    .line 185
    if-eq v1, v4, :cond_a

    .line 186
    #@ba
    .line 187
    goto :goto_3

    #@bb
    .line 188
    :cond_a
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 189
    #@bd
    .line 190
    goto :goto_3

    #@be
    .line 191
    :cond_b
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 192
    #@c0
    .line 193
    :goto_3
    if-eqz v7, :cond_e

    .line 194
    #@c2
    .line 195
    const/16 v1, -0x1e

    .line 196
    #@c4
    .line 197
    if-ne p2, v1, :cond_c

    .line 198
    #@c6
    .line 199
    const-string v1, "tcf"

    .line 200
    #@c8
    .line 201
    goto :goto_4

    #@c9
    .line 202
    :cond_c
    const-string v1, "app"

    .line 203
    #@cb
    .line 204
    :goto_4
    if-eqz v3, :cond_d

    .line 205
    #@cd
    .line 206
    invoke-virtual {v7}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v3

    #@d1
    .line 210
    const-string v5, "allow_personalized_ads"

    .line 211
    #@d3
    .line 212
    move-object v0, p0

    #@d4
    .line 213
    move-object v4, v1

    #@d5
    .line 214
    move-wide v1, p3

    #@d6
    .line 215
    invoke-virtual/range {v0 .. v5}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    #@d9
    .line 218
    return-void

    #@da
    .line 219
    :cond_d
    invoke-virtual {v7}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 220
    .line 221
    #@dd
    .line 222
    move-result-object v3

    #@de
    .line 223
    const-string v2, "allow_personalized_ads"

    .line 224
    #@e0
    .line 225
    const/4 v4, 0x0

    #@e1
    .line 226
    move-object v0, p0

    #@e2
    .line 227
    move-wide v5, p3

    #@e3
    .line 228
    invoke-virtual/range {v0 .. v6}, Lax/bd/z5;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 229
    .line 230
    #@e6
    .line 231
    :cond_e
    return-void
.end method

.method public final C(Lax/bd/z;Z)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/l5;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, p0, p1, v1}, Lax/bd/l5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 5
    .line 6
    #@6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    #@8
    .line 9
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0}, Lax/bd/l5;->run()V

    .line 13
    .line 14
    #@e
    .line 15
    return-void

    #@f
    .line 16
    :cond_0
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p1, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 21
    #@15
    .line 22
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {p1, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    #@1b
    .line 28
    return-void
.end method

.method public final D(Lax/bd/l4;Z)V
    .locals 13

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p1, Lax/bd/l4;->b:I

    .line 5
    #@5
    .line 6
    const/16 v1, -0xa

    .line 7
    #@7
    .line 8
    if-eq v0, v1, :cond_3

    .line 9
    #@9
    .line 10
    iget-object v2, p1, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 11
    #@b
    .line 12
    sget-object v3, Lax/bd/k4;->X:Lax/bd/k4;

    .line 13
    #@d
    .line 14
    invoke-virtual {v2, v3}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v2

    #@11
    .line 18
    check-cast v2, Lax/bd/i4;

    .line 19
    #@13
    .line 20
    if-nez v2, :cond_0

    .line 21
    #@15
    .line 22
    sget-object v2, Lax/bd/i4;->X:Lax/bd/i4;

    .line 23
    #@17
    .line 24
    :cond_0
    sget-object v3, Lax/bd/i4;->X:Lax/bd/i4;

    .line 25
    #@19
    .line 26
    if-ne v2, v3, :cond_3

    .line 27
    #@1b
    .line 28
    iget-object v2, p1, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 29
    #@1d
    .line 30
    sget-object v4, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v2, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v2

    #@23
    .line 36
    check-cast v2, Lax/bd/i4;

    .line 37
    #@25
    .line 38
    if-nez v2, :cond_1

    .line 39
    #@27
    .line 40
    move-object v2, v3

    #@28
    .line 41
    :cond_1
    if-eq v2, v3, :cond_2

    .line 42
    #@2a
    .line 43
    goto :goto_0

    #@2b
    .line 44
    :cond_2
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 45
    #@2d
    .line 46
    check-cast p1, Lax/bd/d3;

    .line 47
    #@2f
    .line 48
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 49
    #@31
    .line 50
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 51
    .line 52
    #@34
    .line 53
    iget-object p1, p1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 54
    #@36
    .line 55
    const-string p2, "Ignoring empty consent settings"

    .line 56
    #@38
    .line 57
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    return-void

    #@3c
    .line 61
    :cond_3
    :goto_0
    iget-object v2, p0, Lax/bd/z5;->q0:Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    monitor-enter v2

    #@3f
    .line 64
    :try_start_0
    iget-object v3, p0, Lax/bd/z5;->x0:Lax/bd/l4;

    .line 65
    #@41
    .line 66
    iget v3, v3, Lax/bd/l4;->b:I

    .line 67
    #@43
    .line 68
    invoke-static {v0, v3}, Lax/bd/l4;->l(II)Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v3

    #@47
    .line 72
    const/4 v4, 0x0

    #@48
    .line 73
    if-eqz v3, :cond_7

    .line 74
    #@4a
    .line 75
    iget-object v3, p0, Lax/bd/z5;->x0:Lax/bd/l4;

    .line 76
    #@4c
    .line 77
    iget-object v5, p1, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v5}, Ljava/util/EnumMap;->keySet()Ljava/util/Set;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v6

    #@52
    .line 83
    new-array v7, v4, [Lax/bd/k4;

    .line 84
    #@54
    .line 85
    invoke-interface {v6, v7}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v6

    #@58
    .line 89
    check-cast v6, [Lax/bd/k4;

    .line 90
    #@5a
    .line 91
    array-length v7, v6

    #@5b
    .line 92
    const/4 v8, 0x0

    #@5c
    .line 93
    :goto_1
    const/4 v9, 0x1

    #@5d
    .line 94
    if-ge v8, v7, :cond_5

    .line 95
    #@5f
    .line 96
    aget-object v10, v6, v8

    .line 97
    #@61
    .line 98
    invoke-virtual {v5, v10}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v11

    #@65
    .line 102
    check-cast v11, Lax/bd/i4;

    .line 103
    #@67
    .line 104
    iget-object v12, v3, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 105
    #@69
    .line 106
    invoke-virtual {v12, v10}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object v10

    #@6d
    .line 110
    check-cast v10, Lax/bd/i4;

    .line 111
    #@6f
    .line 112
    sget-object v12, Lax/bd/i4;->Z:Lax/bd/i4;

    .line 113
    #@71
    .line 114
    if-ne v11, v12, :cond_4

    .line 115
    #@73
    .line 116
    if-eq v10, v12, :cond_4

    .line 117
    #@75
    .line 118
    const/4 v3, 0x1

    #@76
    .line 119
    goto :goto_2

    #@77
    .line 120
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 121
    #@79
    .line 122
    goto :goto_1

    #@7a
    .line 123
    :cond_5
    const/4 v3, 0x0

    #@7b
    .line 124
    :goto_2
    sget-object v5, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 125
    #@7d
    .line 126
    invoke-virtual {p1, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 127
    .line 128
    #@80
    .line 129
    move-result v6

    #@81
    .line 130
    if-eqz v6, :cond_6

    .line 131
    #@83
    .line 132
    iget-object v6, p0, Lax/bd/z5;->x0:Lax/bd/l4;

    .line 133
    #@85
    .line 134
    invoke-virtual {v6, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 135
    .line 136
    #@88
    .line 137
    move-result v5

    #@89
    .line 138
    if-nez v5, :cond_6

    .line 139
    #@8b
    .line 140
    const/4 v4, 0x1

    #@8c
    .line 141
    goto :goto_3

    #@8d
    .line 142
    :catchall_0
    move-exception v0

    #@8e
    .line 143
    move-object p1, v0

    #@8f
    .line 144
    goto/16 :goto_7

    .line 145
    #@91
    .line 146
    :cond_6
    :goto_3
    iget-object v5, p0, Lax/bd/z5;->x0:Lax/bd/l4;

    .line 147
    #@93
    .line 148
    invoke-virtual {p1, v5}, Lax/bd/l4;->k(Lax/bd/l4;)Lax/bd/l4;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object p1

    #@97
    .line 152
    iput-object p1, p0, Lax/bd/z5;->x0:Lax/bd/l4;

    .line 153
    #@99
    .line 154
    move v8, v4

    #@9a
    .line 155
    const/4 v4, 0x1

    #@9b
    .line 156
    :goto_4
    move-object v5, p1

    #@9c
    .line 157
    goto :goto_5

    #@9d
    .line 158
    :cond_7
    const/4 v3, 0x0

    #@9e
    .line 159
    const/4 v8, 0x0

    #@9f
    .line 160
    goto :goto_4

    #@a0
    .line 161
    :goto_5
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@a1
    .line 162
    if-nez v4, :cond_8

    .line 163
    #@a3
    .line 164
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 165
    #@a5
    .line 166
    check-cast p1, Lax/bd/d3;

    .line 167
    #@a7
    .line 168
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 169
    #@a9
    .line 170
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 171
    .line 172
    #@ac
    .line 173
    iget-object p1, p1, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 174
    #@ae
    .line 175
    const-string p2, "Ignoring lower-priority consent settings, proposed settings"

    .line 176
    #@b0
    .line 177
    invoke-virtual {p1, v5, p2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    #@b3
    .line 180
    return-void

    #@b4
    .line 181
    :cond_8
    iget-object p1, p0, Lax/bd/z5;->y0:Ljava/util/concurrent/atomic/AtomicLong;

    .line 182
    #@b6
    .line 183
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-wide v6

    #@ba
    .line 187
    if-eqz v3, :cond_a

    .line 188
    #@bc
    .line 189
    iget-object p1, p0, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 190
    #@be
    .line 191
    const/4 v0, 0x0

    #@bf
    .line 192
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 193
    .line 194
    #@c2
    .line 195
    new-instance v3, Lax/bd/m5;

    .line 196
    #@c4
    .line 197
    move-object v4, p0

    #@c5
    .line 198
    invoke-direct/range {v3 .. v8}, Lax/bd/m5;-><init>(Lax/bd/z5;Lax/bd/l4;JZ)V

    .line 199
    .line 200
    #@c8
    .line 201
    if-eqz p2, :cond_9

    .line 202
    #@ca
    .line 203
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 204
    .line 205
    #@cd
    .line 206
    invoke-virtual {v3}, Lax/bd/m5;->run()V

    .line 207
    .line 208
    #@d0
    .line 209
    return-void

    #@d1
    .line 210
    :cond_9
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 211
    #@d3
    .line 212
    check-cast p1, Lax/bd/d3;

    .line 213
    #@d5
    .line 214
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 215
    #@d7
    .line 216
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 217
    .line 218
    #@da
    .line 219
    invoke-virtual {p1, v3}, Lax/bd/z2;->t(Ljava/lang/Runnable;)V

    .line 220
    .line 221
    #@dd
    .line 222
    return-void

    #@de
    .line 223
    :cond_a
    new-instance v3, Lax/bd/n5;

    .line 224
    #@e0
    .line 225
    move-object v4, p0

    #@e1
    .line 226
    invoke-direct/range {v3 .. v8}, Lax/bd/n5;-><init>(Lax/bd/z5;Lax/bd/l4;JZ)V

    .line 227
    .line 228
    #@e4
    .line 229
    if-eqz p2, :cond_b

    .line 230
    #@e6
    .line 231
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 232
    .line 233
    #@e9
    .line 234
    invoke-virtual {v3}, Lax/bd/n5;->run()V

    .line 235
    .line 236
    #@ec
    .line 237
    return-void

    #@ed
    .line 238
    :cond_b
    const/16 p1, 0x1e

    .line 239
    #@ef
    .line 240
    if-eq v0, p1, :cond_d

    .line 241
    #@f1
    .line 242
    if-ne v0, v1, :cond_c

    .line 243
    #@f3
    .line 244
    goto :goto_6

    #@f4
    .line 245
    :cond_c
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 246
    #@f6
    .line 247
    check-cast p1, Lax/bd/d3;

    .line 248
    #@f8
    .line 249
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 250
    #@fa
    .line 251
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 252
    .line 253
    #@fd
    .line 254
    invoke-virtual {p1, v3}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 255
    .line 256
    #@100
    .line 257
    return-void

    #@101
    .line 258
    :cond_d
    :goto_6
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 259
    #@103
    .line 260
    check-cast p1, Lax/bd/d3;

    .line 261
    #@105
    .line 262
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 263
    #@107
    .line 264
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 265
    .line 266
    #@10a
    .line 267
    invoke-virtual {p1, v3}, Lax/bd/z2;->t(Ljava/lang/Runnable;)V

    .line 268
    .line 269
    #@10d
    .line 270
    return-void

    #@10e
    .line 271
    :goto_7
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@10f
    .line 272
    throw p1
.end method

.method public final E()V
    .locals 8

    #@0
    .line 1
    invoke-static {}, Lax/xc/fd;->a()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 9
    #@9
    .line 10
    iget-object v2, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 11
    #@b
    .line 12
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 13
    #@d
    .line 14
    const/4 v3, 0x0

    #@e
    .line 15
    sget-object v4, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1, v3, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    if-eqz v1, :cond_3

    .line 22
    #@16
    .line 23
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {v2}, Lax/bd/z2;->o()Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v1

    #@1d
    .line 30
    if-nez v1, :cond_2

    .line 31
    #@1f
    .line 32
    invoke-static {}, Lax/a0/c;->o()Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v1

    #@23
    .line 36
    if-nez v1, :cond_1

    .line 37
    #@25
    .line 38
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 39
    .line 40
    #@28
    .line 41
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 42
    .line 43
    #@2b
    .line 44
    iget-object v1, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 45
    #@2d
    .line 46
    const-string v3, "Getting trigger URIs (FE)"

    .line 47
    #@2f
    .line 48
    invoke-virtual {v1, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    new-instance v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    #@34
    .line 53
    invoke-direct {v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 54
    .line 55
    #@37
    .line 56
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 57
    .line 58
    #@3a
    .line 59
    new-instance v7, Lax/bd/r5;

    .line 60
    #@3c
    .line 61
    invoke-direct {v7, p0, v3}, Lax/bd/r5;-><init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 62
    .line 63
    #@3f
    .line 64
    const-wide/16 v4, 0x2710

    .line 65
    #@41
    .line 66
    const-string v6, "get trigger URIs"

    .line 67
    #@43
    .line 68
    invoke-virtual/range {v2 .. v7}, Lax/bd/z2;->s(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 69
    .line 70
    #@46
    .line 71
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v1

    #@4a
    .line 75
    check-cast v1, Ljava/util/List;

    .line 76
    #@4c
    .line 77
    if-nez v1, :cond_0

    .line 78
    #@4e
    .line 79
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 80
    .line 81
    #@51
    .line 82
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 83
    #@53
    .line 84
    const-string v1, "Timed out waiting for get trigger URIs"

    .line 85
    #@55
    .line 86
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 87
    .line 88
    #@58
    .line 89
    return-void

    #@59
    .line 90
    :cond_0
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 91
    .line 92
    #@5c
    .line 93
    new-instance v0, Lax/bd/s5;

    .line 94
    #@5e
    .line 95
    invoke-direct {v0, p0, v1}, Lax/bd/s5;-><init>(Lax/bd/z5;Ljava/util/List;)V

    .line 96
    .line 97
    #@61
    .line 98
    invoke-virtual {v2, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 99
    .line 100
    #@64
    .line 101
    return-void

    #@65
    .line 102
    :cond_1
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 103
    .line 104
    #@68
    .line 105
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 106
    #@6a
    .line 107
    const-string v1, "Cannot get trigger URIs from main thread"

    .line 108
    #@6c
    .line 109
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 110
    .line 111
    #@6f
    .line 112
    return-void

    #@70
    .line 113
    :cond_2
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 114
    .line 115
    #@73
    .line 116
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 117
    #@75
    .line 118
    const-string v1, "Cannot get trigger URIs from analytics worker thread"

    .line 119
    #@77
    .line 120
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 121
    .line 122
    #@7a
    .line 123
    :cond_3
    return-void
.end method

.method public final F()Ljava/util/PriorityQueue;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/z5;->v0:Ljava/util/PriorityQueue;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    new-instance v0, Ljava/util/PriorityQueue;

    .line 6
    #@6
    .line 7
    sget-object v0, Lax/bd/t5;->a:Lax/bd/t5;

    .line 8
    #@8
    .line 9
    sget-object v1, Lax/bd/u5;->q:Lax/bd/u5;

    .line 10
    #@a
    .line 11
    invoke-static {v0, v1}, Lj$/util/Comparator$-CC;->comparing(Ljava/util/function/Function;Ljava/util/Comparator;)Ljava/util/Comparator;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    new-instance v1, Ljava/util/PriorityQueue;

    .line 16
    #@10
    .line 17
    invoke-direct {v1, v0}, Ljava/util/PriorityQueue;-><init>(Ljava/util/Comparator;)V

    .line 18
    .line 19
    #@13
    .line 20
    iput-object v1, p0, Lax/bd/z5;->v0:Ljava/util/PriorityQueue;

    .line 21
    #@15
    .line 22
    return-object v1

    #@16
    .line 23
    :cond_0
    return-object v0
.end method

.method public final G()V
    .locals 6

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    iput-boolean v0, p0, Lax/bd/z5;->w0:Z

    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/z5;->F()Ljava/util/PriorityQueue;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-nez v1, :cond_2

    .line 16
    #@10
    .line 17
    iget-boolean v1, p0, Lax/bd/z5;->r0:Z

    .line 18
    #@12
    .line 19
    if-eqz v1, :cond_0

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    invoke-virtual {p0}, Lax/bd/z5;->F()Ljava/util/PriorityQueue;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v1

    #@19
    .line 26
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v1

    #@1d
    .line 30
    check-cast v1, Lax/bd/c8;

    .line 31
    #@1f
    .line 32
    if-eqz v1, :cond_2

    .line 33
    #@21
    .line 34
    iget-object v2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 35
    #@23
    .line 36
    check-cast v2, Lax/bd/d3;

    .line 37
    #@25
    .line 38
    iget-object v3, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 39
    #@27
    .line 40
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {v3}, Lax/bd/j9;->D()Lax/y4/a;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v3

    #@2e
    .line 47
    if-eqz v3, :cond_2

    .line 48
    #@30
    .line 49
    const/4 v4, 0x1

    #@31
    .line 50
    iput-boolean v4, p0, Lax/bd/z5;->r0:Z

    .line 51
    #@33
    .line 52
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 53
    #@35
    .line 54
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 55
    .line 56
    #@38
    .line 57
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 58
    #@3a
    .line 59
    iget-object v4, v1, Lax/bd/c8;->q:Ljava/lang/String;

    .line 60
    #@3c
    .line 61
    const-string v5, "Registering trigger URI"

    .line 62
    #@3e
    .line 63
    invoke-virtual {v2, v4, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v2

    #@45
    .line 70
    invoke-virtual {v3, v2}, Lax/y4/a;->b(Landroid/net/Uri;)Lax/rf/e;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v2

    #@49
    .line 74
    if-nez v2, :cond_1

    .line 75
    #@4b
    .line 76
    iput-boolean v0, p0, Lax/bd/z5;->r0:Z

    .line 77
    #@4d
    .line 78
    invoke-virtual {p0}, Lax/bd/z5;->F()Ljava/util/PriorityQueue;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v0

    #@51
    .line 82
    invoke-virtual {v0, v1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    #@54
    .line 85
    return-void

    #@55
    .line 86
    :cond_1
    new-instance v0, Lax/bd/u4;

    .line 87
    #@57
    .line 88
    invoke-direct {v0, p0}, Lax/bd/u4;-><init>(Lax/bd/z5;)V

    .line 89
    .line 90
    #@5a
    .line 91
    new-instance v3, Lax/bd/v4;

    .line 92
    #@5c
    .line 93
    invoke-direct {v3, p0, v1}, Lax/bd/v4;-><init>(Lax/bd/z5;Lax/bd/c8;)V

    .line 94
    .line 95
    #@5f
    .line 96
    invoke-static {v2, v3, v0}, Lax/rf/c;->a(Lax/rf/e;Lax/rf/b;Ljava/util/concurrent/Executor;)V

    .line 97
    .line 98
    #@62
    .line 99
    :cond_2
    :goto_0
    return-void
.end method

.method public final l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method

.method public final m(Lax/bd/l4;)V
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    sget-object v0, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 5
    #@5
    .line 6
    invoke-virtual {p1, v0}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 7
    .line 8
    #@8
    .line 9
    move-result v0

    #@9
    .line 10
    const/4 v1, 0x0

    #@a
    .line 11
    const/4 v2, 0x1

    #@b
    .line 12
    if-eqz v0, :cond_1

    .line 13
    #@d
    .line 14
    sget-object v0, Lax/bd/k4;->X:Lax/bd/k4;

    .line 15
    #@f
    .line 16
    invoke-virtual {p1, v0}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result p1

    #@13
    .line 20
    if-nez p1, :cond_0

    .line 21
    #@15
    .line 22
    goto :goto_1

    #@16
    .line 23
    :cond_0
    :goto_0
    const/4 p1, 0x1

    #@17
    .line 24
    goto :goto_2

    #@18
    .line 25
    :cond_1
    :goto_1
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    check-cast p1, Lax/bd/d3;

    .line 28
    #@1c
    .line 29
    invoke-virtual {p1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p1

    #@20
    .line 33
    invoke-virtual {p1}, Lax/bd/k7;->r()Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result p1

    #@24
    .line 37
    if-eqz p1, :cond_2

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_2
    const/4 p1, 0x0

    #@28
    .line 41
    :goto_2
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 42
    #@2a
    .line 43
    check-cast v0, Lax/bd/d3;

    .line 44
    #@2c
    .line 45
    iget-object v3, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 46
    #@2e
    .line 47
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 48
    .line 49
    #@31
    .line 50
    invoke-virtual {v3}, Lax/bd/z2;->i()V

    .line 51
    .line 52
    #@34
    .line 53
    iget-boolean v3, v0, Lax/bd/d3;->I0:Z

    .line 54
    #@36
    .line 55
    if-eq p1, v3, :cond_5

    .line 56
    #@38
    .line 57
    iget-object v3, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 58
    #@3a
    .line 59
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 60
    .line 61
    #@3d
    .line 62
    invoke-virtual {v3}, Lax/bd/z2;->i()V

    .line 63
    .line 64
    #@40
    .line 65
    iput-boolean p1, v0, Lax/bd/d3;->I0:Z

    .line 66
    #@42
    .line 67
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    check-cast v0, Lax/bd/d3;

    .line 70
    #@46
    .line 71
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 72
    #@48
    .line 73
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 74
    .line 75
    #@4b
    .line 76
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v3

    #@52
    .line 83
    const-string v4, "measurement_enabled_from_api"

    .line 84
    #@54
    .line 85
    invoke-interface {v3, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 86
    .line 87
    #@57
    .line 88
    move-result v3

    #@58
    .line 89
    if-eqz v3, :cond_3

    .line 90
    #@5a
    .line 91
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v0

    #@5e
    .line 95
    invoke-interface {v0, v4, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 96
    .line 97
    #@61
    .line 98
    move-result v0

    #@62
    .line 99
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v0

    #@66
    .line 103
    goto :goto_3

    #@67
    .line 104
    :cond_3
    const/4 v0, 0x0

    #@68
    .line 105
    :goto_3
    if-eqz p1, :cond_4

    .line 106
    #@6a
    .line 107
    if-eqz v0, :cond_4

    .line 108
    #@6c
    .line 109
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 110
    .line 111
    #@6f
    .line 112
    move-result v0

    #@70
    .line 113
    if-eqz v0, :cond_5

    .line 114
    #@72
    .line 115
    :cond_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object p1

    #@76
    .line 119
    invoke-virtual {p0, p1, v1}, Lax/bd/z5;->y(Ljava/lang/Boolean;Z)V

    .line 120
    .line 121
    #@79
    .line 122
    :cond_5
    return-void
.end method

.method public final n(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V
    .locals 12

    #@0
    .line 1
    if-nez p3, :cond_0

    .line 2
    #@2
    .line 3
    new-instance v0, Landroid/os/Bundle;

    .line 4
    #@4
    .line 5
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    move-object v0, p3

    #@9
    .line 10
    :goto_0
    const-string v1, "screen_view"

    .line 11
    #@b
    .line 12
    invoke-static {p2, v1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    const/4 v2, 0x0

    #@10
    .line 17
    if-eqz v1, :cond_b

    .line 18
    #@12
    .line 19
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    check-cast p1, Lax/bd/d3;

    .line 22
    #@16
    .line 23
    iget-object p1, p1, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 24
    #@18
    .line 25
    invoke-static {p1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object v1, p1, Lax/bd/q6;->u0:Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    monitor-enter v1

    #@1e
    .line 31
    :try_start_0
    iget-boolean v3, p1, Lax/bd/q6;->t0:Z

    .line 32
    #@20
    .line 33
    if-nez v3, :cond_1

    .line 34
    #@22
    .line 35
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    check-cast p1, Lax/bd/d3;

    .line 38
    #@26
    .line 39
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 40
    #@28
    .line 41
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 42
    .line 43
    #@2b
    .line 44
    iget-object p1, p1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 45
    #@2d
    .line 46
    const-string v0, "Cannot log screen view event when the app is in the background."

    .line 47
    #@2f
    .line 48
    invoke-virtual {p1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    monitor-exit v1

    #@33
    .line 52
    return-void

    #@34
    .line 53
    :catchall_0
    move-exception v0

    #@35
    .line 54
    move-object p1, v0

    #@36
    .line 55
    goto/16 :goto_5

    .line 56
    #@38
    .line 57
    :cond_1
    const-string v3, "screen_name"

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v5

    #@3e
    .line 63
    const/16 v3, 0x1f4

    .line 64
    #@40
    .line 65
    if-eqz v5, :cond_3

    .line 66
    #@42
    .line 67
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    #@45
    .line 70
    move-result v4

    #@46
    .line 71
    if-lez v4, :cond_2

    .line 72
    #@48
    .line 73
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    #@4b
    .line 76
    move-result v4

    #@4c
    .line 77
    iget-object v6, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 78
    #@4e
    .line 79
    check-cast v6, Lax/bd/d3;

    .line 80
    #@50
    .line 81
    iget-object v6, v6, Lax/bd/d3;->Z:Lax/bd/l;

    .line 82
    #@52
    .line 83
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    #@55
    .line 86
    if-le v4, v3, :cond_3

    .line 87
    #@57
    .line 88
    :cond_2
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 89
    #@59
    .line 90
    check-cast p1, Lax/bd/d3;

    .line 91
    #@5b
    .line 92
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 93
    #@5d
    .line 94
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 95
    .line 96
    #@60
    .line 97
    iget-object p1, p1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 98
    #@62
    .line 99
    const-string v0, "Invalid screen name length for screen view. Length"

    .line 100
    #@64
    .line 101
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    #@67
    .line 104
    move-result v2

    #@68
    .line 105
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v2

    #@6c
    .line 109
    invoke-virtual {p1, v2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    #@6f
    .line 112
    monitor-exit v1

    #@70
    .line 113
    return-void

    #@71
    .line 114
    :cond_3
    const-string v4, "screen_class"

    .line 115
    #@73
    .line 116
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v4

    #@77
    .line 120
    if-eqz v4, :cond_5

    .line 121
    #@79
    .line 122
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 123
    .line 124
    #@7c
    .line 125
    move-result v6

    #@7d
    .line 126
    if-lez v6, :cond_4

    .line 127
    #@7f
    .line 128
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 129
    .line 130
    #@82
    .line 131
    move-result v6

    #@83
    .line 132
    iget-object v7, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 133
    #@85
    .line 134
    check-cast v7, Lax/bd/d3;

    .line 135
    #@87
    .line 136
    iget-object v7, v7, Lax/bd/d3;->Z:Lax/bd/l;

    .line 137
    #@89
    .line 138
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    #@8c
    .line 141
    if-le v6, v3, :cond_5

    .line 142
    #@8e
    .line 143
    :cond_4
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 144
    #@90
    .line 145
    check-cast p1, Lax/bd/d3;

    .line 146
    #@92
    .line 147
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 148
    #@94
    .line 149
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 150
    .line 151
    #@97
    .line 152
    iget-object p1, p1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 153
    #@99
    .line 154
    const-string v0, "Invalid screen class length for screen view. Length"

    .line 155
    #@9b
    .line 156
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    #@9e
    .line 159
    move-result v2

    #@9f
    .line 160
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v2

    #@a3
    .line 164
    invoke-virtual {p1, v2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    #@a6
    .line 167
    monitor-exit v1

    #@a7
    .line 168
    return-void

    #@a8
    .line 169
    :cond_5
    if-nez v4, :cond_6

    .line 170
    #@aa
    .line 171
    iget-object v3, p1, Lax/bd/q6;->p0:Lax/xc/t1;

    .line 172
    #@ac
    .line 173
    if-eqz v3, :cond_7

    .line 174
    #@ae
    .line 175
    iget-object v3, v3, Lax/xc/t1;->X:Ljava/lang/String;

    .line 176
    #@b0
    .line 177
    invoke-virtual {p1, v3}, Lax/bd/q6;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    #@b3
    .line 180
    move-result-object v4

    #@b4
    .line 181
    :cond_6
    :goto_1
    move-object v8, v4

    #@b5
    .line 182
    goto :goto_2

    #@b6
    .line 183
    :cond_7
    const-string v4, "Activity"

    .line 184
    #@b8
    .line 185
    goto :goto_1

    #@b9
    .line 186
    :goto_2
    iget-object v3, p1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 187
    #@bb
    .line 188
    iget-boolean v4, p1, Lax/bd/q6;->q0:Z

    .line 189
    #@bd
    .line 190
    if-eqz v4, :cond_8

    .line 191
    #@bf
    .line 192
    if-eqz v3, :cond_8

    .line 193
    #@c1
    .line 194
    iput-boolean v2, p1, Lax/bd/q6;->q0:Z

    .line 195
    #@c3
    .line 196
    iget-object v2, v3, Lax/bd/j6;->b:Ljava/lang/String;

    .line 197
    #@c5
    .line 198
    invoke-static {v2, v8}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    #@c8
    .line 201
    move-result v2

    #@c9
    .line 202
    iget-object v3, v3, Lax/bd/j6;->a:Ljava/lang/String;

    .line 203
    #@cb
    .line 204
    invoke-static {v3, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    #@ce
    .line 207
    move-result v3

    #@cf
    .line 208
    if-eqz v2, :cond_8

    .line 209
    #@d1
    .line 210
    if-eqz v3, :cond_8

    .line 211
    #@d3
    .line 212
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 213
    #@d5
    .line 214
    check-cast p1, Lax/bd/d3;

    .line 215
    #@d7
    .line 216
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 217
    #@d9
    .line 218
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 219
    .line 220
    #@dc
    .line 221
    iget-object p1, p1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 222
    #@de
    .line 223
    const-string v0, "Ignoring call to log screen view event with duplicate parameters."

    .line 224
    #@e0
    .line 225
    invoke-virtual {p1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 226
    .line 227
    #@e3
    .line 228
    monitor-exit v1

    #@e4
    .line 229
    return-void

    #@e5
    .line 230
    :cond_8
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@e6
    .line 231
    iget-object v1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 232
    #@e8
    .line 233
    check-cast v1, Lax/bd/d3;

    .line 234
    #@ea
    .line 235
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 236
    #@ec
    .line 237
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 238
    .line 239
    #@ef
    .line 240
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 241
    #@f1
    .line 242
    if-nez v5, :cond_9

    .line 243
    #@f3
    .line 244
    const-string v3, "null"

    .line 245
    #@f5
    .line 246
    goto :goto_3

    #@f6
    .line 247
    :cond_9
    move-object v3, v5

    #@f7
    .line 248
    :goto_3
    const-string v4, "Logging screen view with name, class"

    .line 249
    #@f9
    .line 250
    invoke-virtual {v2, v4, v3, v8}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    #@fc
    .line 253
    iget-object v2, p1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 254
    #@fe
    .line 255
    if-nez v2, :cond_a

    .line 256
    #@100
    .line 257
    iget-object v2, p1, Lax/bd/q6;->Z:Lax/bd/j6;

    .line 258
    #@102
    .line 259
    goto :goto_4

    #@103
    .line 260
    :cond_a
    iget-object v2, p1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 261
    #@105
    .line 262
    :goto_4
    new-instance v4, Lax/bd/j6;

    .line 263
    #@107
    .line 264
    iget-object v3, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 265
    #@109
    .line 266
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 267
    .line 268
    #@10c
    .line 269
    invoke-virtual {v3}, Lax/bd/j9;->g0()J

    .line 270
    .line 271
    #@10f
    .line 272
    move-result-wide v6

    #@110
    .line 273
    const/4 v11, 0x1

    #@111
    .line 274
    move-wide/from16 v9, p6

    .line 275
    #@113
    .line 276
    invoke-direct/range {v4 .. v11}, Lax/bd/j6;-><init>(Ljava/lang/String;JLjava/lang/String;JZ)V

    .line 277
    .line 278
    #@116
    .line 279
    iput-object v4, p1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 280
    #@118
    .line 281
    iput-object v2, p1, Lax/bd/q6;->Z:Lax/bd/j6;

    .line 282
    #@11a
    .line 283
    iput-object v4, p1, Lax/bd/q6;->r0:Lax/bd/j6;

    .line 284
    #@11c
    .line 285
    iget-object v3, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 286
    #@11e
    .line 287
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    #@121
    .line 290
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 291
    .line 292
    #@124
    .line 293
    move-result-wide v5

    #@125
    .line 294
    iget-object v1, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 295
    #@127
    .line 296
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 297
    .line 298
    #@12a
    .line 299
    new-instance v3, Lax/bd/k6;

    .line 300
    #@12c
    .line 301
    move-object p2, p1

    #@12d
    .line 302
    move-object p3, v0

    #@12e
    .line 303
    move-object/from16 p5, v2

    .line 304
    #@130
    .line 305
    move-object p1, v3

    #@131
    .line 306
    move-object/from16 p4, v4

    .line 307
    #@133
    .line 308
    move-wide/from16 p6, v5

    .line 309
    #@135
    .line 310
    invoke-direct/range {p1 .. p7}, Lax/bd/k6;-><init>(Lax/bd/q6;Landroid/os/Bundle;Lax/bd/j6;Lax/bd/j6;J)V

    .line 311
    .line 312
    #@138
    .line 313
    invoke-virtual {v1, p1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 314
    .line 315
    #@13b
    .line 316
    return-void

    #@13c
    .line 317
    :goto_5
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@13d
    .line 318
    throw p1

    #@13e
    .line 319
    :cond_b
    const/4 v1, 0x1

    #@13f
    .line 320
    if-eqz p5, :cond_c

    .line 321
    #@141
    .line 322
    iget-object v3, p0, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 323
    #@143
    .line 324
    if-eqz v3, :cond_c

    .line 325
    #@145
    .line 326
    invoke-static {p2}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 327
    .line 328
    #@148
    .line 329
    move-result v3

    #@149
    .line 330
    if-eqz v3, :cond_d

    .line 331
    #@14b
    .line 332
    :cond_c
    const/4 v10, 0x1

    #@14c
    .line 333
    goto :goto_6

    #@14d
    .line 334
    :cond_d
    const/4 v10, 0x0

    #@14e
    .line 335
    :goto_6
    if-nez p1, :cond_e

    .line 336
    #@150
    .line 337
    const-string p1, "app"

    .line 338
    #@152
    .line 339
    :cond_e
    move-object v4, p1

    #@153
    .line 340
    new-instance v8, Landroid/os/Bundle;

    .line 341
    #@155
    .line 342
    invoke-direct {v8, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 343
    .line 344
    #@158
    .line 345
    invoke-virtual {v8}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 346
    .line 347
    #@15b
    .line 348
    move-result-object p1

    #@15c
    .line 349
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 350
    .line 351
    #@15f
    .line 352
    move-result-object p1

    #@160
    .line 353
    :cond_f
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 354
    .line 355
    #@163
    .line 356
    move-result v0

    #@164
    .line 357
    if-eqz v0, :cond_14

    .line 358
    #@166
    .line 359
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 360
    .line 361
    #@169
    .line 362
    move-result-object v0

    #@16a
    .line 363
    check-cast v0, Ljava/lang/String;

    .line 364
    #@16c
    .line 365
    invoke-virtual {v8, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 366
    .line 367
    #@16f
    .line 368
    move-result-object v1

    #@170
    .line 369
    instance-of v3, v1, Landroid/os/Bundle;

    .line 370
    #@172
    .line 371
    if-eqz v3, :cond_10

    .line 372
    #@174
    .line 373
    new-instance v3, Landroid/os/Bundle;

    .line 374
    #@176
    .line 375
    check-cast v1, Landroid/os/Bundle;

    .line 376
    #@178
    .line 377
    invoke-direct {v3, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 378
    .line 379
    #@17b
    .line 380
    invoke-virtual {v8, v0, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 381
    .line 382
    #@17e
    .line 383
    goto :goto_7

    #@17f
    .line 384
    :cond_10
    instance-of v0, v1, [Landroid/os/Parcelable;

    .line 385
    #@181
    .line 386
    if-eqz v0, :cond_12

    .line 387
    #@183
    .line 388
    check-cast v1, [Landroid/os/Parcelable;

    .line 389
    #@185
    .line 390
    const/4 v0, 0x0

    #@186
    .line 391
    :goto_8
    array-length v3, v1

    #@187
    .line 392
    if-ge v0, v3, :cond_f

    .line 393
    #@189
    .line 394
    aget-object v3, v1, v0

    .line 395
    #@18b
    .line 396
    instance-of v6, v3, Landroid/os/Bundle;

    .line 397
    #@18d
    .line 398
    if-eqz v6, :cond_11

    .line 399
    #@18f
    .line 400
    new-instance v6, Landroid/os/Bundle;

    .line 401
    #@191
    .line 402
    check-cast v3, Landroid/os/Bundle;

    .line 403
    #@193
    .line 404
    invoke-direct {v6, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 405
    .line 406
    #@196
    .line 407
    aput-object v6, v1, v0

    .line 408
    #@198
    .line 409
    :cond_11
    add-int/lit8 v0, v0, 0x1

    .line 410
    #@19a
    .line 411
    goto :goto_8

    #@19b
    .line 412
    :cond_12
    instance-of v0, v1, Ljava/util/List;

    .line 413
    #@19d
    .line 414
    if-eqz v0, :cond_f

    .line 415
    #@19f
    .line 416
    check-cast v1, Ljava/util/List;

    .line 417
    #@1a1
    .line 418
    const/4 v0, 0x0

    #@1a2
    .line 419
    :goto_9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 420
    .line 421
    #@1a5
    .line 422
    move-result v3

    #@1a6
    .line 423
    if-ge v0, v3, :cond_f

    .line 424
    #@1a8
    .line 425
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 426
    .line 427
    #@1ab
    .line 428
    move-result-object v3

    #@1ac
    .line 429
    instance-of v6, v3, Landroid/os/Bundle;

    .line 430
    #@1ae
    .line 431
    if-eqz v6, :cond_13

    .line 432
    #@1b0
    .line 433
    new-instance v6, Landroid/os/Bundle;

    .line 434
    #@1b2
    .line 435
    check-cast v3, Landroid/os/Bundle;

    .line 436
    #@1b4
    .line 437
    invoke-direct {v6, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 438
    .line 439
    #@1b7
    .line 440
    invoke-interface {v1, v0, v6}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    #@1ba
    .line 443
    :cond_13
    add-int/lit8 v0, v0, 0x1

    .line 444
    #@1bc
    .line 445
    goto :goto_9

    #@1bd
    .line 446
    :cond_14
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 447
    #@1bf
    .line 448
    check-cast p1, Lax/bd/d3;

    .line 449
    #@1c1
    .line 450
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 451
    #@1c3
    .line 452
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 453
    .line 454
    #@1c6
    .line 455
    new-instance v2, Lax/bd/c5;

    .line 456
    #@1c8
    .line 457
    move-object v3, p0

    #@1c9
    .line 458
    move-object v5, p2

    #@1ca
    .line 459
    move/from16 v11, p4

    .line 460
    #@1cc
    .line 461
    move/from16 v9, p5

    .line 462
    #@1ce
    .line 463
    move-wide/from16 v6, p6

    .line 464
    #@1d0
    .line 465
    invoke-direct/range {v2 .. v11}, Lax/bd/c5;-><init>(Lax/bd/z5;Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;ZZZ)V

    .line 466
    .line 467
    #@1d3
    .line 468
    invoke-virtual {p1, v2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 469
    .line 470
    #@1d6
    .line 471
    return-void
.end method

.method public final o()V
    .locals 55

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v1, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 11
    #@b
    .line 12
    iget-object v3, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 13
    #@d
    .line 14
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object v4, v2, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 18
    #@12
    .line 19
    const-string v5, "Handle tcf update."

    .line 20
    #@14
    .line 21
    invoke-virtual {v4, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v4, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 25
    #@19
    .line 26
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v4}, Lax/bd/k2;->n()Landroid/content/SharedPreferences;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v5

    #@20
    .line 33
    new-instance v6, Ljava/util/HashMap;

    .line 34
    #@22
    .line 35
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 36
    .line 37
    #@25
    .line 38
    sget-object v7, Lax/bd/a1;->a1:Lax/bd/z0;

    .line 39
    #@27
    .line 40
    const/4 v8, 0x0

    #@28
    .line 41
    invoke-virtual {v7, v8}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v9

    #@2c
    .line 45
    check-cast v9, Ljava/lang/Boolean;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    #@31
    .line 50
    move-result v9

    #@32
    .line 51
    const-string v10, "CmpSdkID"

    .line 52
    #@34
    .line 53
    const-string v11, "PolicyVersion"

    .line 54
    #@36
    .line 55
    const-string v12, "EnableAdvertiserConsentMode"

    .line 56
    #@38
    .line 57
    const-string v13, "gdprApplies"

    .line 58
    #@3a
    .line 59
    const-string v14, "Version"

    .line 60
    #@3c
    .line 61
    const-string v15, "0"

    .line 62
    #@3e
    .line 63
    const-string v16, "1"

    .line 64
    #@40
    .line 65
    const-string v8, "IABTCF_VendorConsents"

    .line 66
    #@42
    .line 67
    move-object/from16 v17, v3

    .line 68
    #@44
    .line 69
    const-string v3, "IABTCF_PurposeConsents"

    .line 70
    #@46
    .line 71
    move/from16 v18, v9

    .line 72
    #@48
    .line 73
    const/16 v19, 0x2

    .line 74
    #@4a
    .line 75
    const-string v9, "IABTCF_EnableAdvertiserConsentMode"

    .line 76
    #@4c
    .line 77
    move-object/from16 v20, v15

    .line 78
    #@4e
    .line 79
    const-string v15, "IABTCF_gdprApplies"

    .line 80
    #@50
    .line 81
    const-string v0, "IABTCF_PolicyVersion"

    .line 82
    #@52
    .line 83
    move-object/from16 v21, v4

    .line 84
    #@54
    .line 85
    const-string v4, "IABTCF_CmpSdkID"

    .line 86
    #@56
    .line 87
    move-object/from16 v22, v7

    .line 88
    #@58
    .line 89
    const-string v7, ""

    .line 90
    #@5a
    .line 91
    move-object/from16 v23, v1

    .line 92
    #@5c
    .line 93
    const/16 v25, 0x0

    .line 94
    #@5e
    .line 95
    const/16 v26, 0x1

    .line 96
    #@60
    .line 97
    if-eqz v18, :cond_18

    .line 98
    #@62
    .line 99
    sget-object v6, Lax/bd/a8;->a:Lax/nf/x;

    .line 100
    #@64
    .line 101
    new-instance v6, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 102
    #@66
    .line 103
    sget-object v1, Lax/xc/u7;->X:Lax/xc/u7;

    .line 104
    #@68
    .line 105
    move-object/from16 v40, v2

    .line 106
    #@6a
    .line 107
    sget-object v2, Lax/bd/z7;->q:Lax/bd/z7;

    .line 108
    #@6c
    .line 109
    invoke-direct {v6, v1, v2}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    #@6f
    .line 112
    move-object/from16 v27, v6

    .line 113
    #@71
    .line 114
    new-instance v6, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 115
    #@73
    .line 116
    move-object/from16 v41, v7

    .line 117
    #@75
    .line 118
    sget-object v7, Lax/xc/u7;->Y:Lax/xc/u7;

    .line 119
    #@77
    .line 120
    move-object/from16 v28, v10

    .line 121
    #@79
    .line 122
    sget-object v10, Lax/bd/z7;->X:Lax/bd/z7;

    .line 123
    #@7b
    .line 124
    invoke-direct {v6, v7, v10}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    #@7e
    .line 127
    new-instance v7, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 128
    #@80
    .line 129
    move-object/from16 v29, v6

    .line 130
    #@82
    .line 131
    sget-object v6, Lax/xc/u7;->Z:Lax/xc/u7;

    .line 132
    #@84
    .line 133
    invoke-direct {v7, v6, v2}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    #@87
    .line 136
    move-object/from16 v30, v7

    .line 137
    #@89
    .line 138
    new-instance v7, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 139
    #@8b
    .line 140
    move-object/from16 v31, v11

    .line 141
    #@8d
    .line 142
    sget-object v11, Lax/xc/u7;->n0:Lax/xc/u7;

    .line 143
    #@8f
    .line 144
    invoke-direct {v7, v11, v2}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    #@92
    .line 147
    new-instance v2, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 148
    #@94
    .line 149
    move-object/from16 v32, v7

    .line 150
    #@96
    .line 151
    sget-object v7, Lax/xc/u7;->o0:Lax/xc/u7;

    .line 152
    #@98
    .line 153
    invoke-direct {v2, v7, v10}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    #@9b
    .line 156
    move-object/from16 v33, v2

    .line 157
    #@9d
    .line 158
    new-instance v2, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 159
    #@9f
    .line 160
    move-object/from16 v34, v12

    .line 161
    #@a1
    .line 162
    sget-object v12, Lax/xc/u7;->p0:Lax/xc/u7;

    .line 163
    #@a3
    .line 164
    invoke-direct {v2, v12, v10}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    #@a6
    .line 167
    new-instance v12, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 168
    #@a8
    .line 169
    move-object/from16 v35, v2

    .line 170
    #@aa
    .line 171
    sget-object v2, Lax/xc/u7;->q0:Lax/xc/u7;

    .line 172
    #@ac
    .line 173
    invoke-direct {v12, v2, v10}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 174
    .line 175
    #@af
    .line 176
    const/4 v2, 0x7

    #@b0
    .line 177
    new-array v2, v2, [Ljava/util/Map$Entry;

    .line 178
    #@b2
    .line 179
    aput-object v27, v2, v25

    .line 180
    #@b4
    .line 181
    aput-object v29, v2, v26

    .line 182
    #@b6
    .line 183
    aput-object v30, v2, v19

    .line 184
    #@b8
    .line 185
    const/4 v10, 0x3

    #@b9
    .line 186
    aput-object v32, v2, v10

    .line 187
    #@bb
    .line 188
    const/4 v10, 0x4

    #@bc
    .line 189
    aput-object v33, v2, v10

    .line 190
    #@be
    .line 191
    const/4 v10, 0x5

    #@bf
    .line 192
    aput-object v35, v2, v10

    .line 193
    #@c1
    .line 194
    const/16 v27, 0x6

    .line 195
    #@c3
    .line 196
    aput-object v12, v2, v27

    .line 197
    #@c5
    .line 198
    invoke-static {v2}, Lax/nf/y;->n([Ljava/util/Map$Entry;)Lax/nf/y;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v43

    #@c9
    .line 202
    const-string v2, "CH"

    .line 203
    #@cb
    .line 204
    invoke-static {v2}, Lax/nf/z;->z(Ljava/lang/Object;)Lax/nf/z;

    .line 205
    .line 206
    #@ce
    .line 207
    move-result-object v45

    #@cf
    .line 208
    new-array v2, v10, [C

    .line 209
    #@d1
    .line 210
    const-string v10, "IABTCF_TCString"

    .line 211
    #@d3
    .line 212
    invoke-interface {v5, v10}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 213
    .line 214
    #@d6
    .line 215
    move-result v10

    #@d7
    .line 216
    const/4 v12, -0x1

    #@d8
    .line 217
    :try_start_0
    invoke-interface {v5, v4, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 218
    .line 219
    #@db
    .line 220
    move-result v18
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    #@dc
    .line 221
    move/from16 v4, v18

    .line 222
    #@de
    .line 223
    goto :goto_0

    #@df
    .line 224
    :catch_0
    const/4 v4, -0x1

    #@e0
    .line 225
    :goto_0
    :try_start_1
    invoke-interface {v5, v0, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 226
    .line 227
    #@e3
    .line 228
    move-result v18
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_1

    #@e4
    .line 229
    move/from16 v0, v18

    .line 230
    #@e6
    .line 231
    goto :goto_1

    #@e7
    .line 232
    :catch_1
    const/4 v0, -0x1

    #@e8
    .line 233
    :goto_1
    :try_start_2
    invoke-interface {v5, v15, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 234
    .line 235
    #@eb
    .line 236
    move-result v18
    :try_end_2
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_2

    #@ec
    .line 237
    move/from16 v15, v18

    .line 238
    #@ee
    .line 239
    :goto_2
    move/from16 v27, v0

    .line 240
    #@f0
    .line 241
    goto :goto_3

    #@f1
    .line 242
    :catch_2
    const/4 v15, -0x1

    #@f2
    .line 243
    goto :goto_2

    #@f3
    .line 244
    :goto_3
    const-string v0, "IABTCF_PurposeOneTreatment"

    .line 245
    #@f5
    .line 246
    :try_start_3
    invoke-interface {v5, v0, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 247
    .line 248
    #@f8
    .line 249
    move-result v18
    :try_end_3
    .catch Ljava/lang/ClassCastException; {:try_start_3 .. :try_end_3} :catch_3

    #@f9
    .line 250
    move/from16 v0, v18

    .line 251
    #@fb
    .line 252
    goto :goto_4

    #@fc
    .line 253
    :catch_3
    const/4 v0, -0x1

    #@fd
    .line 254
    :goto_4
    :try_start_4
    invoke-interface {v5, v9, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 255
    .line 256
    #@100
    .line 257
    move-result v9
    :try_end_4
    .catch Ljava/lang/ClassCastException; {:try_start_4 .. :try_end_4} :catch_4

    #@101
    .line 258
    goto :goto_5

    #@102
    .line 259
    :catch_4
    const/4 v9, -0x1

    #@103
    .line 260
    :goto_5
    const-string v12, "IABTCF_PublisherCC"

    .line 261
    #@105
    .line 262
    invoke-static {v5, v12}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    #@108
    .line 265
    move-result-object v12

    #@109
    .line 266
    move-object/from16 v46, v2

    .line 267
    #@10b
    .line 268
    invoke-static {}, Lax/nf/y;->a()Lax/nf/y$a;

    .line 269
    .line 270
    #@10e
    .line 271
    move-result-object v2

    #@10f
    .line 272
    invoke-virtual/range {v43 .. v43}, Lax/nf/y;->j()Lax/nf/z;

    .line 273
    .line 274
    #@112
    .line 275
    move-result-object v18

    #@113
    .line 276
    invoke-virtual/range {v18 .. v18}, Lax/nf/z;->l()Lax/nf/y0;

    .line 277
    .line 278
    #@116
    .line 279
    move-result-object v18

    #@117
    .line 280
    :goto_6
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    .line 281
    .line 282
    #@11a
    .line 283
    move-result v29

    #@11b
    .line 284
    sget-object v30, Lax/xc/v7;->n0:Lax/xc/v7;

    .line 285
    #@11d
    .line 286
    move/from16 v32, v4

    .line 287
    #@11f
    .line 288
    if-eqz v29, :cond_6

    .line 289
    #@121
    .line 290
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    .line 292
    #@124
    .line 293
    move-result-object v29

    #@125
    .line 294
    move-object/from16 v4, v29

    .line 295
    #@127
    .line 296
    check-cast v4, Lax/xc/u7;

    .line 297
    #@129
    .line 298
    move/from16 v29, v10

    .line 299
    #@12b
    .line 300
    invoke-virtual {v4}, Lax/xc/u7;->a()I

    .line 301
    .line 302
    #@12e
    .line 303
    move-result v10

    #@12f
    .line 304
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 305
    .line 306
    #@132
    .line 307
    move-result-object v35

    #@133
    .line 308
    invoke-virtual/range {v35 .. v35}, Ljava/lang/String;->length()I

    .line 309
    .line 310
    #@136
    .line 311
    move-result v35

    #@137
    .line 312
    move-object/from16 v50, v12

    .line 313
    #@139
    .line 314
    new-instance v12, Ljava/lang/StringBuilder;

    .line 315
    #@13b
    .line 316
    move/from16 v49, v0

    .line 317
    #@13d
    .line 318
    add-int/lit8 v0, v35, 0x1c

    .line 319
    #@13f
    .line 320
    invoke-direct {v12, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 321
    .line 322
    #@142
    .line 323
    const-string v0, "IABTCF_PublisherRestrictions"

    .line 324
    #@144
    .line 325
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    #@147
    .line 328
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    #@14a
    .line 331
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    #@14d
    .line 334
    move-result-object v0

    #@14e
    .line 335
    invoke-static {v5, v0}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 336
    .line 337
    #@151
    .line 338
    move-result-object v0

    #@152
    .line 339
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 340
    .line 341
    #@155
    .line 342
    move-result v10

    #@156
    .line 343
    if-nez v10, :cond_2

    .line 344
    #@158
    .line 345
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 346
    .line 347
    #@15b
    .line 348
    move-result v10

    #@15c
    .line 349
    const/16 v12, 0x2f3

    .line 350
    #@15e
    .line 351
    if-ge v10, v12, :cond_0

    .line 352
    #@160
    .line 353
    goto :goto_7

    #@161
    .line 354
    :cond_0
    const/16 v10, 0x2f2

    .line 355
    #@163
    .line 356
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 357
    .line 358
    #@166
    .line 359
    move-result v0

    #@167
    .line 360
    const/16 v10, 0xa

    .line 361
    #@169
    .line 362
    invoke-static {v0, v10}, Ljava/lang/Character;->digit(CI)I

    .line 363
    .line 364
    #@16c
    .line 365
    move-result v0

    #@16d
    .line 366
    sget-object v10, Lax/xc/v7;->X:Lax/xc/v7;

    .line 367
    #@16f
    .line 368
    if-ltz v0, :cond_5

    .line 369
    #@171
    .line 370
    invoke-static {}, Lax/xc/v7;->values()[Lax/xc/v7;

    .line 371
    .line 372
    #@174
    .line 373
    move-result-object v12

    #@175
    .line 374
    array-length v12, v12

    #@176
    .line 375
    if-le v0, v12, :cond_1

    .line 376
    #@178
    .line 377
    goto :goto_8

    #@179
    .line 378
    :cond_1
    if-eqz v0, :cond_5

    .line 379
    #@17b
    .line 380
    const/4 v12, 0x1

    #@17c
    .line 381
    if-eq v0, v12, :cond_4

    .line 382
    #@17e
    .line 383
    const/4 v10, 0x2

    #@17f
    .line 384
    if-eq v0, v10, :cond_3

    .line 385
    #@181
    .line 386
    :cond_2
    :goto_7
    move-object/from16 v10, v30

    .line 387
    #@183
    .line 388
    goto :goto_8

    #@184
    .line 389
    :cond_3
    sget-object v30, Lax/xc/v7;->Z:Lax/xc/v7;

    .line 390
    #@186
    .line 391
    goto :goto_7

    #@187
    .line 392
    :cond_4
    sget-object v30, Lax/xc/v7;->Y:Lax/xc/v7;

    .line 393
    #@189
    .line 394
    goto :goto_7

    #@18a
    .line 395
    :cond_5
    :goto_8
    invoke-virtual {v2, v4, v10}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 396
    .line 397
    #@18d
    .line 398
    move/from16 v10, v29

    .line 399
    #@18f
    .line 400
    move/from16 v4, v32

    .line 401
    #@191
    .line 402
    move/from16 v0, v49

    .line 403
    #@193
    .line 404
    move-object/from16 v12, v50

    .line 405
    #@195
    .line 406
    const/16 v19, 0x2

    .line 407
    #@197
    .line 408
    const/16 v26, 0x1

    .line 409
    #@199
    .line 410
    goto/16 :goto_6

    .line 411
    #@19b
    .line 412
    :cond_6
    move/from16 v49, v0

    .line 413
    #@19d
    .line 414
    move/from16 v29, v10

    .line 415
    #@19f
    .line 416
    move-object/from16 v50, v12

    .line 417
    #@1a1
    .line 418
    invoke-virtual {v2}, Lax/nf/y$a;->c()Lax/nf/y;

    .line 419
    .line 420
    #@1a4
    .line 421
    move-result-object v0

    #@1a5
    .line 422
    invoke-static {v5, v3}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 423
    .line 424
    #@1a8
    .line 425
    move-result-object v2

    #@1a9
    .line 426
    invoke-static {v5, v8}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    #@1ac
    .line 429
    move-result-object v3

    #@1ad
    .line 430
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 431
    .line 432
    #@1b0
    .line 433
    move-result v4

    #@1b1
    .line 434
    const/16 v8, 0x31

    .line 435
    #@1b3
    .line 436
    if-nez v4, :cond_7

    .line 437
    #@1b5
    .line 438
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 439
    .line 440
    #@1b8
    .line 441
    move-result v4

    #@1b9
    .line 442
    const/16 v12, 0x2f3

    .line 443
    #@1bb
    .line 444
    if-lt v4, v12, :cond_7

    .line 445
    #@1bd
    .line 446
    const/16 v10, 0x2f2

    .line 447
    #@1bf
    .line 448
    invoke-virtual {v3, v10}, Ljava/lang/String;->charAt(I)C

    .line 449
    .line 450
    #@1c2
    .line 451
    move-result v3

    #@1c3
    .line 452
    if-ne v3, v8, :cond_7

    .line 453
    #@1c5
    .line 454
    const/4 v3, 0x1

    #@1c6
    .line 455
    goto :goto_9

    #@1c7
    .line 456
    :cond_7
    const/4 v3, 0x0

    #@1c8
    .line 457
    :goto_9
    const-string v4, "IABTCF_PurposeLegitimateInterests"

    .line 458
    #@1ca
    .line 459
    invoke-static {v5, v4}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    #@1cd
    .line 462
    move-result-object v4

    #@1ce
    .line 463
    const-string v10, "IABTCF_VendorLegitimateInterests"

    .line 464
    #@1d0
    .line 465
    invoke-static {v5, v10}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 466
    .line 467
    #@1d3
    .line 468
    move-result-object v5

    #@1d4
    .line 469
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 470
    .line 471
    #@1d7
    .line 472
    move-result v10

    #@1d8
    .line 473
    if-nez v10, :cond_8

    .line 474
    #@1da
    .line 475
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 476
    .line 477
    #@1dd
    .line 478
    move-result v10

    #@1de
    .line 479
    const/16 v12, 0x2f3

    .line 480
    #@1e0
    .line 481
    if-lt v10, v12, :cond_8

    .line 482
    #@1e2
    .line 483
    const/16 v10, 0x2f2

    .line 484
    #@1e4
    .line 485
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 486
    .line 487
    #@1e7
    .line 488
    move-result v5

    #@1e8
    .line 489
    if-ne v5, v8, :cond_8

    .line 490
    #@1ea
    .line 491
    const/4 v5, 0x1

    #@1eb
    .line 492
    goto :goto_a

    #@1ec
    .line 493
    :cond_8
    const/4 v5, 0x0

    #@1ed
    .line 494
    :goto_a
    const/16 v8, 0x32

    .line 495
    #@1ef
    .line 496
    aput-char v8, v46, v25

    .line 497
    #@1f1
    .line 498
    new-instance v8, Lax/bd/y7;

    .line 499
    #@1f3
    .line 500
    sget-object v10, Lax/bd/a1;->b1:Lax/bd/z0;

    .line 501
    #@1f5
    .line 502
    const/4 v12, 0x0

    #@1f6
    .line 503
    invoke-virtual {v10, v12}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 504
    .line 505
    #@1f9
    .line 506
    move-result-object v10

    #@1fa
    .line 507
    check-cast v10, Ljava/lang/Boolean;

    .line 508
    #@1fc
    .line 509
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 510
    .line 511
    #@1ff
    .line 512
    move-result v10

    #@200
    .line 513
    if-eqz v10, :cond_a

    .line 514
    #@202
    .line 515
    if-eqz v29, :cond_9

    .line 516
    #@204
    .line 517
    goto :goto_b

    #@205
    .line 518
    :cond_9
    invoke-static {}, Lax/nf/y;->k()Lax/nf/y;

    .line 519
    .line 520
    #@208
    .line 521
    move-result-object v0

    #@209
    .line 522
    goto/16 :goto_1f

    .line 523
    #@20b
    .line 524
    :cond_a
    :goto_b
    invoke-virtual {v0, v1}, Lax/nf/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 525
    .line 526
    #@20e
    .line 527
    move-result-object v10

    #@20f
    .line 528
    check-cast v10, Lax/xc/v7;

    .line 529
    #@211
    .line 530
    invoke-virtual {v0, v6}, Lax/nf/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 531
    .line 532
    #@214
    .line 533
    move-result-object v12

    #@215
    .line 534
    check-cast v12, Lax/xc/v7;

    .line 535
    #@217
    .line 536
    invoke-virtual {v0, v11}, Lax/nf/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 537
    .line 538
    #@21a
    .line 539
    move-result-object v18

    #@21b
    .line 540
    check-cast v18, Lax/xc/v7;

    .line 541
    #@21d
    .line 542
    invoke-virtual {v0, v7}, Lax/nf/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 543
    .line 544
    #@220
    .line 545
    move-result-object v24

    #@221
    .line 546
    check-cast v24, Lax/xc/v7;

    .line 547
    #@223
    .line 548
    move-object/from16 v29, v0

    .line 549
    #@225
    .line 550
    invoke-static {}, Lax/nf/y;->a()Lax/nf/y$a;

    .line 551
    .line 552
    #@228
    .line 553
    move-result-object v0

    #@229
    .line 554
    move-object/from16 v33, v10

    .line 555
    #@22b
    .line 556
    const-string v10, "2"

    .line 557
    #@22d
    .line 558
    invoke-virtual {v0, v14, v10}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 559
    .line 560
    #@230
    .line 561
    move-result-object v0

    #@231
    .line 562
    const/4 v10, 0x1

    #@232
    .line 563
    if-eq v10, v3, :cond_b

    .line 564
    #@234
    .line 565
    move-object/from16 v10, v20

    .line 566
    #@236
    .line 567
    :goto_c
    move/from16 v38, v3

    .line 568
    #@238
    .line 569
    goto :goto_d

    #@239
    .line 570
    :cond_b
    move-object/from16 v10, v16

    .line 571
    #@23b
    .line 572
    goto :goto_c

    #@23c
    .line 573
    :goto_d
    const-string v3, "VendorConsent"

    .line 574
    #@23e
    .line 575
    invoke-virtual {v0, v3, v10}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 576
    .line 577
    #@241
    .line 578
    move-result-object v0

    #@242
    .line 579
    const/4 v10, 0x1

    #@243
    .line 580
    if-eq v10, v5, :cond_c

    .line 581
    #@245
    .line 582
    move-object/from16 v3, v20

    .line 583
    #@247
    .line 584
    :goto_e
    move/from16 v39, v5

    .line 585
    #@249
    .line 586
    goto :goto_f

    #@24a
    .line 587
    :cond_c
    move-object/from16 v3, v16

    .line 588
    #@24c
    .line 589
    goto :goto_e

    #@24d
    .line 590
    :goto_f
    const-string v5, "VendorLegitimateInterest"

    .line 591
    #@24f
    .line 592
    invoke-virtual {v0, v5, v3}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 593
    .line 594
    #@252
    .line 595
    move-result-object v0

    #@253
    .line 596
    if-eq v15, v10, :cond_d

    .line 597
    #@255
    .line 598
    move-object/from16 v3, v20

    .line 599
    #@257
    .line 600
    goto :goto_10

    #@258
    .line 601
    :cond_d
    move-object/from16 v3, v16

    .line 602
    #@25a
    .line 603
    :goto_10
    invoke-virtual {v0, v13, v3}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 604
    .line 605
    #@25d
    .line 606
    move-result-object v0

    #@25e
    .line 607
    if-eq v9, v10, :cond_e

    .line 608
    #@260
    .line 609
    move-object/from16 v3, v20

    .line 610
    #@262
    .line 611
    :goto_11
    move-object/from16 v5, v34

    .line 612
    #@264
    .line 613
    goto :goto_12

    #@265
    .line 614
    :cond_e
    move-object/from16 v3, v16

    .line 615
    #@267
    .line 616
    goto :goto_11

    #@268
    .line 617
    :goto_12
    invoke-virtual {v0, v5, v3}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 618
    .line 619
    #@26b
    .line 620
    move-result-object v0

    #@26c
    .line 621
    invoke-static/range {v27 .. v27}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 622
    .line 623
    #@26f
    .line 624
    move-result-object v3

    #@270
    .line 625
    move-object/from16 v5, v31

    .line 626
    #@272
    .line 627
    invoke-virtual {v0, v5, v3}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 628
    .line 629
    #@275
    .line 630
    move-result-object v0

    #@276
    .line 631
    invoke-static/range {v32 .. v32}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 632
    .line 633
    #@279
    .line 634
    move-result-object v3

    #@27a
    .line 635
    move-object/from16 v5, v28

    .line 636
    #@27c
    .line 637
    invoke-virtual {v0, v5, v3}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 638
    .line 639
    #@27f
    .line 640
    move-result-object v0

    #@280
    .line 641
    move/from16 v3, v49

    .line 642
    #@282
    .line 643
    if-eq v3, v10, :cond_f

    .line 644
    #@284
    .line 645
    move-object/from16 v5, v20

    .line 646
    #@286
    .line 647
    goto :goto_13

    #@287
    .line 648
    :cond_f
    move-object/from16 v5, v16

    .line 649
    #@289
    .line 650
    :goto_13
    const-string v10, "PurposeOneTreatment"

    .line 651
    #@28b
    .line 652
    invoke-virtual {v0, v10, v5}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 653
    .line 654
    #@28e
    .line 655
    move-result-object v0

    #@28f
    .line 656
    const-string v5, "PublisherCC"

    .line 657
    #@291
    .line 658
    move-object/from16 v10, v50

    .line 659
    #@293
    .line 660
    invoke-virtual {v0, v5, v10}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 661
    .line 662
    #@296
    .line 663
    move-result-object v0

    #@297
    .line 664
    if-eqz v33, :cond_10

    .line 665
    #@299
    .line 666
    invoke-virtual/range {v33 .. v33}, Lax/xc/v7;->a()I

    .line 667
    .line 668
    #@29c
    .line 669
    move-result v5

    #@29d
    .line 670
    goto :goto_14

    #@29e
    .line 671
    :cond_10
    invoke-virtual/range {v30 .. v30}, Lax/xc/v7;->a()I

    .line 672
    .line 673
    #@2a1
    .line 674
    move-result v5

    #@2a2
    .line 675
    :goto_14
    const-string v13, "PublisherRestrictions1"

    .line 676
    #@2a4
    .line 677
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 678
    .line 679
    #@2a7
    .line 680
    move-result-object v5

    #@2a8
    .line 681
    invoke-virtual {v0, v13, v5}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 682
    .line 683
    #@2ab
    .line 684
    move-result-object v0

    #@2ac
    .line 685
    if-eqz v12, :cond_11

    .line 686
    #@2ae
    .line 687
    invoke-virtual {v12}, Lax/xc/v7;->a()I

    .line 688
    .line 689
    #@2b1
    .line 690
    move-result v5

    #@2b2
    .line 691
    goto :goto_15

    #@2b3
    .line 692
    :cond_11
    invoke-virtual/range {v30 .. v30}, Lax/xc/v7;->a()I

    .line 693
    .line 694
    #@2b6
    .line 695
    move-result v5

    #@2b7
    .line 696
    :goto_15
    const-string v12, "PublisherRestrictions3"

    .line 697
    #@2b9
    .line 698
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 699
    .line 700
    #@2bc
    .line 701
    move-result-object v5

    #@2bd
    .line 702
    invoke-virtual {v0, v12, v5}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 703
    .line 704
    #@2c0
    .line 705
    move-result-object v0

    #@2c1
    .line 706
    if-eqz v18, :cond_12

    .line 707
    #@2c3
    .line 708
    invoke-virtual/range {v18 .. v18}, Lax/xc/v7;->a()I

    .line 709
    .line 710
    #@2c6
    .line 711
    move-result v5

    #@2c7
    .line 712
    goto :goto_16

    #@2c8
    .line 713
    :cond_12
    invoke-virtual/range {v30 .. v30}, Lax/xc/v7;->a()I

    .line 714
    .line 715
    #@2cb
    .line 716
    move-result v5

    #@2cc
    .line 717
    :goto_16
    const-string v12, "PublisherRestrictions4"

    .line 718
    #@2ce
    .line 719
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 720
    .line 721
    #@2d1
    .line 722
    move-result-object v5

    #@2d2
    .line 723
    invoke-virtual {v0, v12, v5}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 724
    .line 725
    #@2d5
    .line 726
    move-result-object v0

    #@2d6
    .line 727
    if-eqz v24, :cond_13

    .line 728
    #@2d8
    .line 729
    invoke-virtual/range {v24 .. v24}, Lax/xc/v7;->a()I

    .line 730
    .line 731
    #@2db
    .line 732
    move-result v5

    #@2dc
    .line 733
    goto :goto_17

    #@2dd
    .line 734
    :cond_13
    invoke-virtual/range {v30 .. v30}, Lax/xc/v7;->a()I

    .line 735
    .line 736
    #@2e0
    .line 737
    move-result v5

    #@2e1
    .line 738
    :goto_17
    const-string v12, "PublisherRestrictions7"

    .line 739
    #@2e3
    .line 740
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 741
    .line 742
    #@2e6
    .line 743
    move-result-object v5

    #@2e7
    .line 744
    invoke-virtual {v0, v12, v5}, Lax/nf/y$a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y$a;

    .line 745
    .line 746
    #@2ea
    .line 747
    move-result-object v0

    #@2eb
    .line 748
    invoke-static {v1, v2, v4}, Lax/bd/a8;->d(Lax/xc/u7;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 749
    .line 750
    #@2ee
    .line 751
    move-result-object v31

    #@2ef
    .line 752
    invoke-static {v6, v2, v4}, Lax/bd/a8;->d(Lax/xc/u7;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 753
    .line 754
    #@2f2
    .line 755
    move-result-object v33

    #@2f3
    .line 756
    invoke-static {v11, v2, v4}, Lax/bd/a8;->d(Lax/xc/u7;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 757
    .line 758
    #@2f6
    .line 759
    move-result-object v35

    #@2f7
    .line 760
    invoke-static {v7, v2, v4}, Lax/bd/a8;->d(Lax/xc/u7;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 761
    .line 762
    #@2fa
    .line 763
    move-result-object v37

    #@2fb
    .line 764
    const-string v32, "Purpose3"

    .line 765
    #@2fd
    .line 766
    const-string v30, "Purpose1"

    .line 767
    #@2ff
    .line 768
    const-string v34, "Purpose4"

    .line 769
    #@301
    .line 770
    const-string v36, "Purpose7"

    .line 771
    #@303
    .line 772
    invoke-static/range {v30 .. v37}, Lax/nf/y;->l(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y;

    .line 773
    .line 774
    #@306
    .line 775
    move-result-object v5

    #@307
    .line 776
    invoke-virtual {v0, v5}, Lax/nf/y$a;->i(Ljava/util/Map;)Lax/nf/y$a;

    .line 777
    .line 778
    #@30a
    .line 779
    move-result-object v0

    #@30b
    .line 780
    move-object/from16 v27, v1

    .line 781
    #@30d
    .line 782
    move-object/from16 v36, v2

    .line 783
    #@30f
    .line 784
    move/from16 v34, v3

    .line 785
    #@311
    .line 786
    move-object/from16 v37, v4

    .line 787
    #@313
    .line 788
    move/from16 v32, v9

    .line 789
    #@315
    .line 790
    move-object/from16 v35, v10

    .line 791
    #@317
    .line 792
    move/from16 v33, v15

    .line 793
    #@319
    .line 794
    move-object/from16 v28, v43

    .line 795
    #@31b
    .line 796
    move-object/from16 v30, v45

    .line 797
    #@31d
    .line 798
    move-object/from16 v31, v46

    .line 799
    #@31f
    .line 800
    invoke-static/range {v27 .. v39}, Lax/bd/a8;->b(Lax/xc/u7;Lax/nf/y;Lax/nf/y;Lax/nf/z;[CIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Z

    .line 801
    .line 802
    #@322
    .line 803
    move-result v1

    #@323
    .line 804
    move-object/from16 v44, v29

    .line 805
    #@325
    .line 806
    move/from16 v47, v32

    .line 807
    #@327
    .line 808
    move/from16 v48, v33

    .line 809
    #@329
    .line 810
    move/from16 v49, v34

    .line 811
    #@32b
    .line 812
    move-object/from16 v50, v35

    .line 813
    #@32d
    .line 814
    move-object/from16 v51, v36

    .line 815
    #@32f
    .line 816
    move-object/from16 v52, v37

    .line 817
    #@331
    .line 818
    move/from16 v53, v38

    .line 819
    #@333
    .line 820
    move/from16 v54, v39

    .line 821
    #@335
    .line 822
    const/4 v10, 0x1

    #@336
    .line 823
    if-eq v10, v1, :cond_14

    .line 824
    #@338
    .line 825
    move-object/from16 v28, v20

    .line 826
    #@33a
    .line 827
    :goto_18
    move-object/from16 v42, v6

    .line 828
    #@33c
    .line 829
    goto :goto_19

    #@33d
    .line 830
    :cond_14
    move-object/from16 v28, v16

    .line 831
    #@33f
    .line 832
    goto :goto_18

    #@340
    .line 833
    :goto_19
    invoke-static/range {v42 .. v54}, Lax/bd/a8;->b(Lax/xc/u7;Lax/nf/y;Lax/nf/y;Lax/nf/z;[CIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Z

    .line 834
    .line 835
    #@343
    .line 836
    move-result v1

    #@344
    .line 837
    if-eq v10, v1, :cond_15

    .line 838
    #@346
    .line 839
    move-object/from16 v30, v20

    .line 840
    #@348
    .line 841
    :goto_1a
    move-object/from16 v42, v11

    .line 842
    #@34a
    .line 843
    goto :goto_1b

    #@34b
    .line 844
    :cond_15
    move-object/from16 v30, v16

    .line 845
    #@34d
    .line 846
    goto :goto_1a

    #@34e
    .line 847
    :goto_1b
    invoke-static/range {v42 .. v54}, Lax/bd/a8;->b(Lax/xc/u7;Lax/nf/y;Lax/nf/y;Lax/nf/z;[CIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Z

    .line 848
    .line 849
    #@351
    .line 850
    move-result v1

    #@352
    .line 851
    if-eq v10, v1, :cond_16

    .line 852
    #@354
    .line 853
    move-object/from16 v32, v20

    .line 854
    #@356
    .line 855
    :goto_1c
    move-object/from16 v42, v7

    .line 856
    #@358
    .line 857
    goto :goto_1d

    #@359
    .line 858
    :cond_16
    move-object/from16 v32, v16

    .line 859
    #@35b
    .line 860
    goto :goto_1c

    #@35c
    .line 861
    :goto_1d
    invoke-static/range {v42 .. v54}, Lax/bd/a8;->b(Lax/xc/u7;Lax/nf/y;Lax/nf/y;Lax/nf/z;[CIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Z

    .line 862
    .line 863
    #@35f
    .line 864
    move-result v1

    #@360
    .line 865
    move-object/from16 v2, v46

    .line 866
    #@362
    .line 867
    if-eq v10, v1, :cond_17

    .line 868
    #@364
    .line 869
    move-object/from16 v34, v20

    .line 870
    #@366
    .line 871
    goto :goto_1e

    #@367
    .line 872
    :cond_17
    move-object/from16 v34, v16

    .line 873
    #@369
    .line 874
    :goto_1e
    new-instance v1, Ljava/lang/String;

    .line 875
    #@36b
    .line 876
    invoke-direct {v1, v2}, Ljava/lang/String;-><init>([C)V

    .line 877
    .line 878
    #@36e
    .line 879
    const-string v29, "AuthorizePurpose3"

    .line 880
    #@370
    .line 881
    const-string v27, "AuthorizePurpose1"

    .line 882
    #@372
    .line 883
    const-string v31, "AuthorizePurpose4"

    .line 884
    #@374
    .line 885
    const-string v33, "AuthorizePurpose7"

    .line 886
    #@376
    .line 887
    const-string v35, "PurposeDiagnostics"

    .line 888
    #@378
    .line 889
    move-object/from16 v36, v1

    .line 890
    #@37a
    .line 891
    invoke-static/range {v27 .. v36}, Lax/nf/y;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lax/nf/y;

    .line 892
    .line 893
    #@37d
    .line 894
    move-result-object v1

    #@37e
    .line 895
    invoke-virtual {v0, v1}, Lax/nf/y$a;->i(Ljava/util/Map;)Lax/nf/y$a;

    .line 896
    .line 897
    #@381
    .line 898
    move-result-object v0

    #@382
    .line 899
    invoke-virtual {v0}, Lax/nf/y$a;->c()Lax/nf/y;

    .line 900
    .line 901
    #@385
    .line 902
    move-result-object v0

    #@386
    .line 903
    :goto_1f
    invoke-direct {v8, v0}, Lax/bd/y7;-><init>(Ljava/util/Map;)V

    .line 904
    .line 905
    #@389
    .line 906
    move-object/from16 v10, v41

    .line 907
    #@38b
    .line 908
    goto/16 :goto_24

    .line 909
    #@38d
    .line 910
    :cond_18
    move-object/from16 v40, v2

    .line 911
    #@38f
    .line 912
    move-object/from16 v41, v7

    .line 913
    #@391
    .line 914
    move-object v1, v10

    #@392
    .line 915
    move-object v2, v11

    #@393
    .line 916
    move-object v7, v12

    #@394
    .line 917
    invoke-static {v5, v8}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 918
    .line 919
    #@397
    .line 920
    move-result-object v8

    #@398
    .line 921
    move-object/from16 v10, v41

    .line 922
    #@39a
    .line 923
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 924
    .line 925
    #@39d
    .line 926
    move-result v11

    #@39e
    .line 927
    if-nez v11, :cond_19

    .line 928
    #@3a0
    .line 929
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 930
    .line 931
    #@3a3
    .line 932
    move-result v11

    #@3a4
    .line 933
    const/16 v12, 0x2f2

    .line 934
    #@3a6
    .line 935
    if-le v11, v12, :cond_19

    .line 936
    #@3a8
    .line 937
    invoke-virtual {v8, v12}, Ljava/lang/String;->charAt(I)C

    .line 938
    .line 939
    #@3ab
    .line 940
    move-result v8

    #@3ac
    .line 941
    invoke-static {v8}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 942
    .line 943
    #@3af
    .line 944
    move-result-object v8

    #@3b0
    .line 945
    const-string v11, "GoogleConsent"

    .line 946
    #@3b2
    .line 947
    invoke-virtual {v6, v11, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 948
    .line 949
    #@3b5
    .line 950
    :cond_19
    const/4 v12, -0x1

    #@3b6
    .line 951
    :try_start_5
    invoke-interface {v5, v15, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 952
    .line 953
    #@3b9
    .line 954
    move-result v18
    :try_end_5
    .catch Ljava/lang/ClassCastException; {:try_start_5 .. :try_end_5} :catch_5

    #@3ba
    .line 955
    move/from16 v8, v18

    .line 956
    #@3bc
    .line 957
    goto :goto_20

    #@3bd
    .line 958
    :catch_5
    nop

    #@3be
    .line 959
    const/4 v8, -0x1

    #@3bf
    .line 960
    :goto_20
    if-eq v8, v12, :cond_1a

    .line 961
    #@3c1
    .line 962
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 963
    .line 964
    #@3c4
    .line 965
    move-result-object v8

    #@3c5
    .line 966
    invoke-virtual {v6, v13, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 967
    .line 968
    #@3c8
    .line 969
    :cond_1a
    :try_start_6
    invoke-interface {v5, v9, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 970
    .line 971
    #@3cb
    .line 972
    move-result v18
    :try_end_6
    .catch Ljava/lang/ClassCastException; {:try_start_6 .. :try_end_6} :catch_6

    #@3cc
    .line 973
    move/from16 v8, v18

    .line 974
    #@3ce
    .line 975
    goto :goto_21

    #@3cf
    .line 976
    :catch_6
    nop

    #@3d0
    .line 977
    const/4 v8, -0x1

    #@3d1
    .line 978
    :goto_21
    if-eq v8, v12, :cond_1b

    .line 979
    #@3d3
    .line 980
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 981
    .line 982
    #@3d6
    .line 983
    move-result-object v8

    #@3d7
    .line 984
    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 985
    .line 986
    #@3da
    .line 987
    :cond_1b
    :try_start_7
    invoke-interface {v5, v0, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 988
    .line 989
    #@3dd
    .line 990
    move-result v18
    :try_end_7
    .catch Ljava/lang/ClassCastException; {:try_start_7 .. :try_end_7} :catch_7

    #@3de
    .line 991
    move/from16 v0, v18

    .line 992
    #@3e0
    .line 993
    goto :goto_22

    #@3e1
    .line 994
    :catch_7
    nop

    #@3e2
    .line 995
    const/4 v0, -0x1

    #@3e3
    .line 996
    :goto_22
    if-eq v0, v12, :cond_1c

    .line 997
    #@3e5
    .line 998
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 999
    .line 1000
    #@3e8
    .line 1001
    move-result-object v0

    #@3e9
    .line 1002
    invoke-virtual {v6, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1003
    .line 1004
    #@3ec
    .line 1005
    :cond_1c
    invoke-static {v5, v3}, Lax/bd/a8;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 1006
    .line 1007
    #@3ef
    .line 1008
    move-result-object v0

    #@3f0
    .line 1009
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1010
    .line 1011
    #@3f3
    .line 1012
    move-result v2

    #@3f4
    .line 1013
    if-nez v2, :cond_1d

    .line 1014
    #@3f6
    .line 1015
    const-string v2, "PurposeConsents"

    .line 1016
    #@3f8
    .line 1017
    invoke-virtual {v6, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1018
    .line 1019
    #@3fb
    .line 1020
    :cond_1d
    const/4 v12, -0x1

    #@3fc
    .line 1021
    :try_start_8
    invoke-interface {v5, v4, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1022
    .line 1023
    #@3ff
    .line 1024
    move-result v0
    :try_end_8
    .catch Ljava/lang/ClassCastException; {:try_start_8 .. :try_end_8} :catch_8

    #@400
    .line 1025
    goto :goto_23

    #@401
    .line 1026
    :catch_8
    nop

    #@402
    .line 1027
    const/4 v0, -0x1

    #@403
    .line 1028
    :goto_23
    if-eq v0, v12, :cond_1e

    .line 1029
    #@405
    .line 1030
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1031
    .line 1032
    #@408
    .line 1033
    move-result-object v0

    #@409
    .line 1034
    invoke-virtual {v6, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1035
    .line 1036
    #@40c
    .line 1037
    :cond_1e
    new-instance v8, Lax/bd/y7;

    .line 1038
    #@40e
    .line 1039
    invoke-direct {v8, v6}, Lax/bd/y7;-><init>(Ljava/util/Map;)V

    .line 1040
    .line 1041
    #@411
    .line 1042
    :goto_24
    invoke-static/range {v40 .. v40}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1043
    .line 1044
    #@414
    .line 1045
    move-object/from16 v0, v40

    .line 1046
    #@416
    .line 1047
    iget-object v1, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 1048
    #@418
    .line 1049
    const-string v2, "Tcf preferences read"

    .line 1050
    #@41a
    .line 1051
    invoke-virtual {v1, v8, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1052
    .line 1053
    #@41d
    .line 1054
    move-object/from16 v2, v23

    .line 1055
    #@41f
    .line 1056
    iget-object v2, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 1057
    #@421
    .line 1058
    move-object/from16 v3, v22

    .line 1059
    #@423
    .line 1060
    const/4 v12, 0x0

    #@424
    .line 1061
    invoke-virtual {v2, v12, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 1062
    .line 1063
    #@427
    .line 1064
    move-result v2

    #@428
    .line 1065
    const-string v3, "_tcf"

    .line 1066
    #@42a
    .line 1067
    const-string v4, "auto"

    .line 1068
    #@42c
    .line 1069
    const-string v5, "_tcfd"

    .line 1070
    #@42e
    .line 1071
    const/16 v6, -0x1e

    .line 1072
    #@430
    .line 1073
    const-string v7, "Consent generated from Tcf"

    .line 1074
    #@432
    .line 1075
    if-eqz v2, :cond_2a

    .line 1076
    #@434
    .line 1077
    invoke-virtual/range {v21 .. v21}, Lax/bd/f4;->i()V

    .line 1078
    .line 1079
    #@437
    .line 1080
    invoke-virtual/range {v21 .. v21}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 1081
    .line 1082
    #@43a
    .line 1083
    move-result-object v2

    #@43b
    .line 1084
    const-string v9, "stored_tcf_param"

    .line 1085
    #@43d
    .line 1086
    invoke-interface {v2, v9, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1087
    .line 1088
    #@440
    .line 1089
    move-result-object v2

    #@441
    .line 1090
    new-instance v9, Ljava/util/HashMap;

    .line 1091
    #@443
    .line 1092
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 1093
    .line 1094
    #@446
    .line 1095
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1096
    .line 1097
    #@449
    .line 1098
    move-result v10

    #@44a
    .line 1099
    if-eqz v10, :cond_1f

    .line 1100
    #@44c
    .line 1101
    new-instance v2, Lax/bd/y7;

    .line 1102
    #@44e
    .line 1103
    invoke-direct {v2, v9}, Lax/bd/y7;-><init>(Ljava/util/Map;)V

    .line 1104
    .line 1105
    #@451
    .line 1106
    :goto_25
    move-object/from16 v9, v21

    .line 1107
    #@453
    .line 1108
    goto :goto_28

    #@454
    .line 1109
    :cond_1f
    const-string v10, ";"

    .line 1110
    #@456
    .line 1111
    invoke-virtual {v2, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1112
    .line 1113
    #@459
    .line 1114
    move-result-object v2

    #@45a
    .line 1115
    array-length v10, v2

    #@45b
    .line 1116
    const/4 v11, 0x0

    #@45c
    .line 1117
    :goto_26
    if-ge v11, v10, :cond_21

    .line 1118
    #@45e
    .line 1119
    aget-object v12, v2, v11

    .line 1120
    #@460
    .line 1121
    const-string v13, "="

    .line 1122
    #@462
    .line 1123
    invoke-virtual {v12, v13}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1124
    .line 1125
    #@465
    .line 1126
    move-result-object v12

    #@466
    .line 1127
    array-length v13, v12

    #@467
    .line 1128
    const/4 v15, 0x2

    #@468
    .line 1129
    if-lt v13, v15, :cond_20

    .line 1130
    #@46a
    .line 1131
    sget-object v13, Lax/bd/a8;->a:Lax/nf/x;

    .line 1132
    #@46c
    .line 1133
    aget-object v15, v12, v25

    .line 1134
    #@46e
    .line 1135
    invoke-virtual {v13, v15}, Lax/nf/x;->contains(Ljava/lang/Object;)Z

    .line 1136
    .line 1137
    #@471
    .line 1138
    move-result v13

    #@472
    .line 1139
    if-eqz v13, :cond_20

    .line 1140
    #@474
    .line 1141
    aget-object v13, v12, v25

    .line 1142
    #@476
    .line 1143
    const/16 v26, 0x1

    .line 1144
    #@478
    .line 1145
    aget-object v12, v12, v26

    .line 1146
    #@47a
    .line 1147
    invoke-virtual {v9, v13, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1148
    .line 1149
    #@47d
    .line 1150
    goto :goto_27

    #@47e
    .line 1151
    :cond_20
    const/16 v26, 0x1

    .line 1152
    #@480
    .line 1153
    :goto_27
    add-int/lit8 v11, v11, 0x1

    .line 1154
    #@482
    .line 1155
    goto :goto_26

    #@483
    .line 1156
    :cond_21
    new-instance v2, Lax/bd/y7;

    .line 1157
    #@485
    .line 1158
    invoke-direct {v2, v9}, Lax/bd/y7;-><init>(Ljava/util/Map;)V

    .line 1159
    .line 1160
    #@488
    .line 1161
    goto :goto_25

    #@489
    .line 1162
    :goto_28
    invoke-virtual {v9, v8}, Lax/bd/k2;->q(Lax/bd/y7;)Z

    .line 1163
    .line 1164
    #@48c
    .line 1165
    move-result v9

    #@48d
    .line 1166
    if-eqz v9, :cond_29

    .line 1167
    #@48f
    .line 1168
    invoke-virtual {v8}, Lax/bd/y7;->b()Landroid/os/Bundle;

    .line 1169
    .line 1170
    #@492
    .line 1171
    move-result-object v9

    #@493
    .line 1172
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1173
    .line 1174
    #@496
    .line 1175
    invoke-virtual {v1, v9, v7}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1176
    .line 1177
    #@499
    .line 1178
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 1179
    #@49b
    .line 1180
    if-eq v9, v0, :cond_22

    .line 1181
    #@49d
    .line 1182
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1183
    .line 1184
    #@4a0
    .line 1185
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1186
    .line 1187
    #@4a3
    .line 1188
    move-result-wide v0

    #@4a4
    .line 1189
    move-object/from16 v10, p0

    .line 1190
    #@4a6
    .line 1191
    invoke-virtual {v10, v9, v6, v0, v1}, Lax/bd/z5;->B(Landroid/os/Bundle;IJ)V

    .line 1192
    .line 1193
    #@4a9
    .line 1194
    goto :goto_29

    #@4aa
    .line 1195
    :cond_22
    move-object/from16 v10, p0

    .line 1196
    #@4ac
    .line 1197
    :goto_29
    new-instance v0, Landroid/os/Bundle;

    .line 1198
    #@4ae
    .line 1199
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1200
    .line 1201
    #@4b1
    .line 1202
    iget-object v1, v2, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 1203
    #@4b3
    .line 1204
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 1205
    .line 1206
    #@4b6
    .line 1207
    move-result v6

    #@4b7
    .line 1208
    if-nez v6, :cond_23

    .line 1209
    #@4b9
    .line 1210
    invoke-virtual {v1, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1211
    .line 1212
    #@4bc
    .line 1213
    move-result-object v1

    #@4bd
    .line 1214
    check-cast v1, Ljava/lang/String;

    .line 1215
    #@4bf
    .line 1216
    if-nez v1, :cond_23

    .line 1217
    #@4c1
    .line 1218
    move-object/from16 v1, v16

    .line 1219
    #@4c3
    .line 1220
    goto :goto_2a

    #@4c4
    .line 1221
    :cond_23
    move-object/from16 v1, v20

    .line 1222
    #@4c6
    .line 1223
    :goto_2a
    invoke-virtual {v8}, Lax/bd/y7;->b()Landroid/os/Bundle;

    .line 1224
    .line 1225
    #@4c9
    .line 1226
    move-result-object v6

    #@4ca
    .line 1227
    invoke-virtual {v2}, Lax/bd/y7;->b()Landroid/os/Bundle;

    .line 1228
    .line 1229
    #@4cd
    .line 1230
    move-result-object v2

    #@4ce
    .line 1231
    invoke-virtual {v6}, Landroid/os/BaseBundle;->size()I

    .line 1232
    .line 1233
    #@4d1
    .line 1234
    move-result v7

    #@4d2
    .line 1235
    invoke-virtual {v2}, Landroid/os/BaseBundle;->size()I

    .line 1236
    .line 1237
    #@4d5
    .line 1238
    move-result v9

    #@4d6
    .line 1239
    if-eq v7, v9, :cond_24

    .line 1240
    #@4d8
    .line 1241
    goto :goto_2b

    #@4d9
    .line 1242
    :cond_24
    const-string v7, "ad_storage"

    .line 1243
    #@4db
    .line 1244
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1245
    .line 1246
    #@4de
    .line 1247
    move-result-object v9

    #@4df
    .line 1248
    invoke-virtual {v2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1249
    .line 1250
    #@4e2
    .line 1251
    move-result-object v7

    #@4e3
    .line 1252
    invoke-static {v9, v7}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1253
    .line 1254
    #@4e6
    .line 1255
    move-result v7

    #@4e7
    .line 1256
    if-nez v7, :cond_25

    .line 1257
    #@4e9
    .line 1258
    goto :goto_2b

    #@4ea
    .line 1259
    :cond_25
    const-string v7, "ad_personalization"

    .line 1260
    #@4ec
    .line 1261
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1262
    .line 1263
    #@4ef
    .line 1264
    move-result-object v9

    #@4f0
    .line 1265
    invoke-virtual {v2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1266
    .line 1267
    #@4f3
    .line 1268
    move-result-object v7

    #@4f4
    .line 1269
    invoke-static {v9, v7}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1270
    .line 1271
    #@4f7
    .line 1272
    move-result v7

    #@4f8
    .line 1273
    if-nez v7, :cond_26

    .line 1274
    #@4fa
    .line 1275
    goto :goto_2b

    #@4fb
    .line 1276
    :cond_26
    const-string v7, "ad_user_data"

    .line 1277
    #@4fd
    .line 1278
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1279
    .line 1280
    #@500
    .line 1281
    move-result-object v6

    #@501
    .line 1282
    invoke-virtual {v2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1283
    .line 1284
    #@504
    .line 1285
    move-result-object v2

    #@505
    .line 1286
    invoke-static {v6, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1287
    .line 1288
    #@508
    .line 1289
    move-result v2

    #@509
    .line 1290
    if-nez v2, :cond_27

    .line 1291
    #@50b
    .line 1292
    :goto_2b
    move-object/from16 v15, v16

    .line 1293
    #@50d
    .line 1294
    goto :goto_2c

    #@50e
    .line 1295
    :cond_27
    move-object/from16 v15, v20

    .line 1296
    #@510
    .line 1297
    :goto_2c
    invoke-virtual {v1, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1298
    .line 1299
    #@513
    .line 1300
    move-result-object v1

    #@514
    .line 1301
    const-string v2, "_tcfm"

    .line 1302
    #@516
    .line 1303
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1304
    .line 1305
    #@519
    .line 1306
    iget-object v1, v8, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 1307
    #@51b
    .line 1308
    const-string v2, "PurposeDiagnostics"

    .line 1309
    #@51d
    .line 1310
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1311
    .line 1312
    #@520
    .line 1313
    move-result-object v1

    #@521
    .line 1314
    check-cast v1, Ljava/lang/String;

    .line 1315
    #@523
    .line 1316
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1317
    .line 1318
    #@526
    .line 1319
    move-result v2

    #@527
    .line 1320
    if-eqz v2, :cond_28

    .line 1321
    #@529
    .line 1322
    const-string v1, "200000"

    .line 1323
    #@52b
    .line 1324
    :cond_28
    const-string v2, "_tcfd2"

    .line 1325
    #@52d
    .line 1326
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1327
    .line 1328
    #@530
    .line 1329
    invoke-virtual {v8}, Lax/bd/y7;->c()Ljava/lang/String;

    .line 1330
    .line 1331
    #@533
    .line 1332
    move-result-object v1

    #@534
    .line 1333
    invoke-virtual {v0, v5, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1334
    .line 1335
    #@537
    .line 1336
    invoke-virtual {v10, v4, v3, v0}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 1337
    .line 1338
    #@53a
    .line 1339
    return-void

    #@53b
    .line 1340
    :cond_29
    move-object/from16 v10, p0

    .line 1341
    #@53d
    .line 1342
    goto :goto_2d

    #@53e
    .line 1343
    :cond_2a
    move-object/from16 v10, p0

    .line 1344
    #@540
    .line 1345
    move-object/from16 v9, v21

    .line 1346
    #@542
    .line 1347
    invoke-virtual {v9, v8}, Lax/bd/k2;->q(Lax/bd/y7;)Z

    .line 1348
    .line 1349
    #@545
    .line 1350
    move-result v2

    #@546
    .line 1351
    if-eqz v2, :cond_2c

    .line 1352
    #@548
    .line 1353
    invoke-virtual {v8}, Lax/bd/y7;->b()Landroid/os/Bundle;

    .line 1354
    .line 1355
    #@54b
    .line 1356
    move-result-object v2

    #@54c
    .line 1357
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1358
    .line 1359
    #@54f
    .line 1360
    invoke-virtual {v1, v2, v7}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1361
    .line 1362
    #@552
    .line 1363
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 1364
    #@554
    .line 1365
    if-eq v2, v0, :cond_2b

    .line 1366
    #@556
    .line 1367
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1368
    .line 1369
    #@559
    .line 1370
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1371
    .line 1372
    #@55c
    .line 1373
    move-result-wide v0

    #@55d
    .line 1374
    invoke-virtual {v10, v2, v6, v0, v1}, Lax/bd/z5;->B(Landroid/os/Bundle;IJ)V

    .line 1375
    .line 1376
    #@560
    .line 1377
    :cond_2b
    new-instance v0, Landroid/os/Bundle;

    .line 1378
    #@562
    .line 1379
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1380
    .line 1381
    #@565
    .line 1382
    invoke-virtual {v8}, Lax/bd/y7;->c()Ljava/lang/String;

    .line 1383
    .line 1384
    #@568
    .line 1385
    move-result-object v1

    #@569
    .line 1386
    invoke-virtual {v0, v5, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1387
    .line 1388
    #@56c
    .line 1389
    invoke-virtual {v10, v4, v3, v0}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 1390
    .line 1391
    #@56f
    .line 1392
    :cond_2c
    :goto_2d
    return-void
.end method

.method public final p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object v0, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    #@c
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    #@f
    .line 16
    move-result-wide v2

    #@10
    .line 17
    move-object v1, p0

    #@11
    .line 18
    move-object v5, p1

    #@12
    .line 19
    move-object v6, p2

    #@13
    .line 20
    move-object v4, p3

    #@14
    .line 21
    invoke-virtual/range {v1 .. v6}, Lax/bd/z5;->q(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method

.method public final q(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v1, p0, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 5
    #@5
    .line 6
    const/4 v2, 0x1

    #@6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    #@8
    .line 9
    invoke-static {p5}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    if-eqz v1, :cond_1

    .line 14
    #@e
    .line 15
    :cond_0
    const/4 v7, 0x1

    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_1
    const/4 v2, 0x0

    #@11
    .line 18
    const/4 v7, 0x0

    #@12
    .line 19
    :goto_0
    const/4 v6, 0x1

    #@13
    .line 20
    const/4 v8, 0x1

    #@14
    .line 21
    move-object v0, p0

    #@15
    .line 22
    move-wide v3, p1

    #@16
    .line 23
    move-object v5, p3

    #@17
    .line 24
    move-object v1, p4

    #@18
    .line 25
    move-object v2, p5

    #@19
    .line 26
    invoke-virtual/range {v0 .. v8}, Lax/bd/z5;->r(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;ZZZ)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void
.end method

.method public final r(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;ZZZ)V
    .locals 25

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v7, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v8, p2

    .line 6
    #@6
    .line 7
    move-object/from16 v9, p5

    .line 8
    #@8
    .line 9
    move/from16 v10, p8

    .line 10
    #@a
    .line 11
    invoke-static {v7}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-static {v9}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v1}, Lax/bd/d1;->j()V

    .line 21
    .line 22
    #@16
    .line 23
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    move-object v11, v0

    #@19
    .line 26
    check-cast v11, Lax/bd/d3;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v11}, Lax/bd/d3;->a()Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v0

    #@1f
    .line 32
    iget-object v12, v11, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 33
    #@21
    .line 34
    iget-object v13, v11, Lax/bd/d3;->Z:Lax/bd/l;

    .line 35
    #@23
    .line 36
    iget-object v2, v11, Lax/bd/d3;->q:Landroid/content/Context;

    .line 37
    #@25
    .line 38
    iget-object v14, v11, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 39
    #@27
    .line 40
    iget-object v15, v11, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 41
    #@29
    .line 42
    if-eqz v0, :cond_29

    .line 43
    #@2b
    .line 44
    invoke-virtual {v11}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v0

    #@2f
    .line 48
    iget-object v0, v0, Lax/bd/l1;->t0:Ljava/util/List;

    .line 49
    #@31
    .line 50
    if-eqz v0, :cond_1

    .line 51
    #@33
    .line 52
    invoke-interface {v0, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 53
    .line 54
    #@36
    .line 55
    move-result v0

    #@37
    .line 56
    if-eqz v0, :cond_0

    .line 57
    #@39
    .line 58
    goto :goto_0

    #@3a
    .line 59
    :cond_0
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 60
    .line 61
    #@3d
    .line 62
    iget-object v0, v15, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 63
    #@3f
    .line 64
    const-string v2, "Dropping non-safelisted event. event name, origin"

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v2, v8, v7}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    #@44
    .line 69
    return-void

    #@45
    .line 70
    :cond_1
    :goto_0
    iget-boolean v0, v1, Lax/bd/z5;->o0:Z

    .line 71
    #@47
    .line 72
    const/4 v3, 0x0

    #@48
    .line 73
    const/4 v5, 0x1

    #@49
    .line 74
    if-nez v0, :cond_3

    .line 75
    #@4b
    .line 76
    iput-boolean v5, v1, Lax/bd/z5;->o0:Z

    .line 77
    #@4d
    .line 78
    :try_start_0
    iget-boolean v0, v11, Lax/bd/d3;->X:Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    #@4f
    .line 80
    const-string v6, "com.google.android.gms.tagmanager.TagManagerService"

    .line 81
    #@51
    .line 82
    if-nez v0, :cond_2

    .line 83
    #@53
    .line 84
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v0

    #@57
    .line 88
    invoke-static {v6, v5, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v0

    #@5b
    .line 92
    goto :goto_1

    #@5c
    .line 93
    :catch_0
    const/16 v16, 0x0

    .line 94
    #@5e
    .line 95
    goto :goto_3

    #@5f
    .line 96
    :cond_2
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    #@63
    .line 100
    :goto_1
    :try_start_2
    const-string v6, "initialize"
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 101
    #@65
    .line 102
    const/16 v16, 0x0

    .line 103
    #@67
    .line 104
    :try_start_3
    new-array v4, v5, [Ljava/lang/Class;

    .line 105
    #@69
    .line 106
    const-class v17, Landroid/content/Context;

    .line 107
    #@6b
    .line 108
    aput-object v17, v4, v16

    .line 109
    #@6d
    .line 110
    invoke-virtual {v0, v6, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v0

    #@71
    .line 114
    new-array v4, v5, [Ljava/lang/Object;

    .line 115
    #@73
    .line 116
    aput-object v2, v4, v16

    .line 117
    #@75
    .line 118
    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 119
    .line 120
    #@78
    .line 121
    goto :goto_4

    #@79
    .line 122
    :catch_1
    move-exception v0

    #@7a
    .line 123
    goto :goto_2

    #@7b
    .line 124
    :catch_2
    move-exception v0

    #@7c
    .line 125
    const/16 v16, 0x0

    .line 126
    #@7e
    .line 127
    :goto_2
    :try_start_4
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 128
    .line 129
    #@81
    .line 130
    iget-object v2, v15, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 131
    #@83
    .line 132
    const-string v4, "Failed to invoke Tag Manager\'s initialize() method"

    .line 133
    #@85
    .line 134
    invoke-virtual {v2, v0, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_4 .. :try_end_4} :catch_3

    .line 135
    .line 136
    #@88
    .line 137
    goto :goto_4

    #@89
    .line 138
    :catch_3
    :goto_3
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 139
    .line 140
    #@8c
    .line 141
    iget-object v0, v15, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 142
    #@8e
    .line 143
    const-string v2, "Tag Manager is not found and thus will not be used"

    .line 144
    #@90
    .line 145
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 146
    .line 147
    #@93
    .line 148
    goto :goto_4

    #@94
    .line 149
    :cond_3
    const/16 v16, 0x0

    .line 150
    #@96
    .line 151
    :goto_4
    iget-object v0, v11, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 152
    #@98
    .line 153
    iget-object v2, v11, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 154
    #@9a
    .line 155
    iget-object v4, v11, Lax/bd/d3;->t0:Lax/nc/c;

    .line 156
    #@9c
    .line 157
    sget-object v6, Lax/bd/a1;->h1:Lax/bd/z0;

    .line 158
    #@9e
    .line 159
    invoke-virtual {v13, v3, v6}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 160
    .line 161
    #@a1
    .line 162
    move-result v6

    #@a2
    .line 163
    if-nez v6, :cond_4

    .line 164
    #@a4
    .line 165
    const-string v6, "_cmp"

    .line 166
    #@a6
    .line 167
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    #@a9
    .line 170
    move-result v6

    #@aa
    .line 171
    if-eqz v6, :cond_4

    .line 172
    #@ac
    .line 173
    const-string v6, "gclid"

    .line 174
    #@ae
    .line 175
    invoke-virtual {v9, v6}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 176
    .line 177
    #@b1
    .line 178
    move-result v17

    #@b2
    .line 179
    if-eqz v17, :cond_4

    .line 180
    #@b4
    .line 181
    invoke-virtual {v9, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    #@b7
    .line 184
    move-result-object v6

    #@b8
    .line 185
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    #@bb
    .line 188
    move-object/from16 v17, v2

    .line 189
    #@bd
    .line 190
    move-object/from16 v18, v3

    .line 191
    #@bf
    .line 192
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 193
    .line 194
    #@c2
    .line 195
    move-result-wide v2

    #@c3
    .line 196
    const/16 v19, 0x1

    .line 197
    #@c5
    .line 198
    const-string v5, "auto"

    .line 199
    #@c7
    .line 200
    move-object/from16 v20, v4

    .line 201
    #@c9
    .line 202
    move-object v4, v6

    #@ca
    .line 203
    const-string v6, "_lgclid"

    .line 204
    #@cc
    .line 205
    move-object/from16 v16, v13

    .line 206
    #@ce
    .line 207
    move-object/from16 v18, v17

    .line 208
    #@d0
    .line 209
    const/4 v13, 0x1

    #@d1
    .line 210
    const/16 v17, 0x0

    .line 211
    #@d3
    .line 212
    invoke-virtual/range {v1 .. v6}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 213
    .line 214
    #@d6
    .line 215
    move-object v6, v1

    #@d7
    .line 216
    goto :goto_5

    #@d8
    .line 217
    :cond_4
    move-object v6, v1

    #@d9
    .line 218
    move-object/from16 v18, v2

    .line 219
    #@db
    .line 220
    move-object/from16 v20, v4

    .line 221
    #@dd
    .line 222
    move-object/from16 v16, v13

    .line 223
    #@df
    .line 224
    const/4 v13, 0x1

    #@e0
    .line 225
    const/16 v17, 0x0

    .line 226
    #@e2
    .line 227
    :goto_5
    if-eqz p6, :cond_5

    .line 228
    #@e4
    .line 229
    sget-object v1, Lax/bd/j9;->s0:[Ljava/lang/String;

    .line 230
    #@e6
    .line 231
    aget-object v1, v1, v17

    .line 232
    #@e8
    .line 233
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    #@eb
    .line 236
    move-result v1

    #@ec
    .line 237
    if-nez v1, :cond_5

    .line 238
    #@ee
    .line 239
    invoke-static {v14}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 240
    .line 241
    #@f1
    .line 242
    invoke-static/range {v18 .. v18}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 243
    .line 244
    #@f4
    .line 245
    move-object/from16 v1, v18

    .line 246
    #@f6
    .line 247
    iget-object v2, v1, Lax/bd/k2;->H0:Lax/bd/g2;

    .line 248
    #@f8
    .line 249
    invoke-virtual {v2}, Lax/bd/g2;->a()Landroid/os/Bundle;

    .line 250
    .line 251
    #@fb
    .line 252
    move-result-object v2

    #@fc
    .line 253
    invoke-virtual {v14, v9, v2}, Lax/bd/j9;->t(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 254
    .line 255
    #@ff
    .line 256
    goto :goto_6

    #@100
    .line 257
    :cond_5
    move-object/from16 v1, v18

    .line 258
    #@102
    .line 259
    :goto_6
    iget-object v2, v6, Lax/bd/z5;->F0:Lax/bd/i5;

    .line 260
    #@104
    .line 261
    const/16 v3, 0x28

    .line 262
    #@106
    .line 263
    if-nez v10, :cond_a

    .line 264
    #@108
    .line 265
    const-string v4, "_iap"

    .line 266
    #@10a
    .line 267
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    #@10d
    .line 270
    move-result v4

    #@10e
    .line 271
    if-nez v4, :cond_a

    .line 272
    #@110
    .line 273
    invoke-static {v14}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 274
    .line 275
    #@113
    .line 276
    const-string v4, "event"

    .line 277
    #@115
    .line 278
    invoke-virtual {v14, v4, v8}, Lax/bd/j9;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 279
    .line 280
    #@118
    .line 281
    move-result v5

    #@119
    .line 282
    const/16 v18, 0x2

    .line 283
    #@11b
    .line 284
    if-nez v5, :cond_6

    .line 285
    #@11d
    .line 286
    :goto_7
    const/4 v4, 0x2

    #@11e
    .line 287
    goto :goto_8

    #@11f
    .line 288
    :cond_6
    sget-object v5, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 289
    #@121
    .line 290
    sget-object v13, Lax/bd/m4;->Y:[Ljava/lang/String;

    .line 291
    #@123
    .line 292
    invoke-virtual {v14, v4, v5, v13, v8}, Lax/bd/j9;->m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 293
    .line 294
    #@126
    .line 295
    move-result v5

    #@127
    .line 296
    if-nez v5, :cond_7

    .line 297
    #@129
    .line 298
    const/16 v4, 0xd

    .line 299
    #@12b
    .line 300
    goto :goto_8

    #@12c
    .line 301
    :cond_7
    iget-object v5, v14, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 302
    #@12e
    .line 303
    check-cast v5, Lax/bd/d3;

    .line 304
    #@130
    .line 305
    iget-object v5, v5, Lax/bd/d3;->Z:Lax/bd/l;

    .line 306
    #@132
    .line 307
    invoke-virtual {v14, v4, v3, v8}, Lax/bd/j9;->n0(Ljava/lang/String;ILjava/lang/String;)Z

    .line 308
    .line 309
    #@135
    .line 310
    move-result v4

    #@136
    .line 311
    if-nez v4, :cond_8

    .line 312
    #@138
    .line 313
    goto :goto_7

    #@139
    .line 314
    :cond_8
    const/4 v4, 0x0

    #@13a
    .line 315
    :goto_8
    if-eqz v4, :cond_a

    .line 316
    #@13c
    .line 317
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 318
    .line 319
    #@13f
    .line 320
    iget-object v1, v15, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 321
    #@141
    .line 322
    invoke-virtual {v0, v8}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 323
    .line 324
    #@144
    .line 325
    move-result-object v0

    #@145
    .line 326
    const-string v5, "Invalid public event name. Event will not be logged (FE)"

    .line 327
    #@147
    .line 328
    invoke-virtual {v1, v0, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    #@14a
    .line 331
    invoke-static {v14}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 332
    .line 333
    #@14d
    .line 334
    const/4 v13, 0x1

    #@14e
    .line 335
    invoke-static {v8, v3, v13}, Lax/bd/j9;->n(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 336
    .line 337
    #@151
    .line 338
    move-result-object v0

    #@152
    .line 339
    if-eqz v8, :cond_9

    .line 340
    #@154
    .line 341
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 342
    .line 343
    #@157
    .line 344
    move-result v1

    #@158
    .line 345
    goto :goto_9

    #@159
    .line 346
    :cond_9
    const/4 v1, 0x0

    #@15a
    .line 347
    :goto_9
    const/4 v3, 0x0

    #@15b
    .line 348
    const-string v5, "_ev"

    .line 349
    #@15d
    .line 350
    move-object/from16 p5, v0

    .line 351
    #@15f
    .line 352
    move/from16 p6, v1

    .line 353
    #@161
    .line 354
    move-object/from16 p1, v2

    .line 355
    #@163
    .line 356
    move-object/from16 p2, v3

    .line 357
    #@165
    .line 358
    move/from16 p3, v4

    .line 359
    #@167
    .line 360
    move-object/from16 p4, v5

    .line 361
    #@169
    .line 362
    invoke-static/range {p1 .. p6}, Lax/bd/j9;->y(Lax/bd/i9;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 363
    .line 364
    #@16c
    .line 365
    return-void

    #@16d
    .line 366
    :cond_a
    iget-object v13, v11, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 367
    #@16f
    .line 368
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 369
    .line 370
    #@172
    .line 371
    const/4 v4, 0x0

    #@173
    .line 372
    invoke-virtual {v13, v4}, Lax/bd/q6;->o(Z)Lax/bd/j6;

    .line 373
    .line 374
    #@176
    .line 375
    move-result-object v5

    #@177
    .line 376
    const-string v4, "_sc"

    .line 377
    #@179
    .line 378
    if-eqz v5, :cond_b

    .line 379
    #@17b
    .line 380
    invoke-virtual {v9, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 381
    .line 382
    #@17e
    .line 383
    move-result v18

    #@17f
    .line 384
    if-nez v18, :cond_b

    .line 385
    #@181
    .line 386
    const/4 v3, 0x1

    #@182
    .line 387
    iput-boolean v3, v5, Lax/bd/j6;->d:Z

    .line 388
    #@184
    .line 389
    :cond_b
    if-eqz p6, :cond_c

    .line 390
    #@186
    .line 391
    if-nez v10, :cond_c

    .line 392
    #@188
    .line 393
    const/4 v3, 0x1

    #@189
    .line 394
    goto :goto_a

    #@18a
    .line 395
    :cond_c
    const/4 v3, 0x0

    #@18b
    .line 396
    :goto_a
    invoke-static {v5, v9, v3}, Lax/bd/j9;->b0(Lax/bd/j6;Landroid/os/Bundle;Z)V

    .line 397
    .line 398
    #@18e
    .line 399
    const-string v3, "am"

    .line 400
    #@190
    .line 401
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 402
    .line 403
    #@193
    .line 404
    move-result v5

    #@194
    .line 405
    invoke-static {v8}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 406
    .line 407
    #@197
    .line 408
    move-result v3

    #@198
    .line 409
    if-eqz p6, :cond_f

    .line 410
    #@19a
    .line 411
    move-object/from16 v21, v2

    .line 412
    #@19c
    .line 413
    iget-object v2, v6, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 414
    #@19e
    .line 415
    if-eqz v2, :cond_e

    .line 416
    #@1a0
    .line 417
    if-nez v3, :cond_e

    .line 418
    #@1a2
    .line 419
    if-eqz v5, :cond_d

    .line 420
    #@1a4
    .line 421
    move-wide/from16 v2, p3

    .line 422
    #@1a6
    .line 423
    const/16 v22, 0x1

    .line 424
    #@1a8
    .line 425
    goto :goto_d

    #@1a9
    .line 426
    :cond_d
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 427
    .line 428
    #@1ac
    .line 429
    iget-object v1, v15, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 430
    #@1ae
    .line 431
    invoke-virtual {v0, v8}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 432
    .line 433
    #@1b1
    .line 434
    move-result-object v2

    #@1b2
    .line 435
    invoke-virtual {v0, v9}, Lax/bd/p1;->e(Landroid/os/Bundle;)Ljava/lang/String;

    .line 436
    .line 437
    #@1b5
    .line 438
    move-result-object v0

    #@1b6
    .line 439
    const-string v3, "Passing event to registered event handler (FE)"

    .line 440
    #@1b8
    .line 441
    invoke-virtual {v1, v3, v2, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 442
    .line 443
    #@1bb
    .line 444
    iget-object v0, v6, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 445
    #@1bd
    .line 446
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 447
    .line 448
    #@1c0
    .line 449
    iget-object v10, v6, Lax/bd/z5;->Z:Lax/bd/w8;

    .line 450
    #@1c2
    .line 451
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 452
    .line 453
    #@1c5
    .line 454
    :try_start_5
    iget-object v0, v10, Lax/bd/w8;->q:Ljava/lang/Object;

    .line 455
    #@1c7
    .line 456
    check-cast v0, Lax/xc/o1;

    .line 457
    #@1c9
    .line 458
    move-wide/from16 v1, p3

    .line 459
    #@1cb
    .line 460
    move-object v4, v7

    #@1cc
    .line 461
    move-object v5, v8

    #@1cd
    .line 462
    move-object v3, v9

    #@1ce
    .line 463
    invoke-interface/range {v0 .. v5}, Lax/xc/o1;->Z(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_4

    .line 464
    .line 465
    #@1d1
    .line 466
    goto/16 :goto_1e

    .line 467
    #@1d3
    .line 468
    :catch_4
    move-exception v0

    #@1d4
    .line 469
    iget-object v1, v10, Lax/bd/w8;->X:Ljava/lang/Object;

    .line 470
    #@1d6
    .line 471
    check-cast v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 472
    #@1d8
    .line 473
    iget-object v1, v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 474
    #@1da
    .line 475
    if-eqz v1, :cond_28

    .line 476
    #@1dc
    .line 477
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 478
    #@1de
    .line 479
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 480
    .line 481
    #@1e1
    .line 482
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 483
    #@1e3
    .line 484
    const-string v2, "Event interceptor threw exception"

    .line 485
    #@1e5
    .line 486
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 487
    .line 488
    #@1e8
    .line 489
    goto/16 :goto_1e

    .line 490
    #@1ea
    .line 491
    :cond_e
    :goto_b
    move-wide/from16 v2, p3

    .line 492
    #@1ec
    .line 493
    goto :goto_c

    #@1ed
    .line 494
    :cond_f
    move-object/from16 v21, v2

    .line 495
    #@1ef
    .line 496
    goto :goto_b

    #@1f0
    .line 497
    :goto_c
    move/from16 v22, v5

    .line 498
    #@1f2
    .line 499
    :goto_d
    invoke-virtual {v11}, Lax/bd/d3;->h()Z

    .line 500
    .line 501
    #@1f5
    .line 502
    move-result v5

    #@1f6
    .line 503
    if-nez v5, :cond_10

    .line 504
    #@1f8
    .line 505
    goto/16 :goto_1e

    .line 506
    #@1fa
    .line 507
    :cond_10
    invoke-static {v14}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 508
    .line 509
    #@1fd
    .line 510
    iget-object v5, v14, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 511
    #@1ff
    .line 512
    check-cast v5, Lax/bd/d3;

    .line 513
    #@201
    .line 514
    invoke-virtual {v14, v8}, Lax/bd/j9;->o0(Ljava/lang/String;)I

    .line 515
    .line 516
    #@204
    .line 517
    move-result v23

    #@205
    .line 518
    if-eqz v23, :cond_12

    .line 519
    #@207
    .line 520
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 521
    .line 522
    #@20a
    .line 523
    iget-object v1, v15, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 524
    #@20c
    .line 525
    invoke-virtual {v0, v8}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 526
    .line 527
    #@20f
    .line 528
    move-result-object v0

    #@210
    .line 529
    const-string v2, "Invalid event name. Event will not be logged (FE)"

    .line 530
    #@212
    .line 531
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 532
    .line 533
    #@215
    .line 534
    const/16 v0, 0x28

    .line 535
    #@217
    .line 536
    const/4 v13, 0x1

    #@218
    .line 537
    invoke-static {v8, v0, v13}, Lax/bd/j9;->n(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 538
    .line 539
    #@21b
    .line 540
    move-result-object v0

    #@21c
    .line 541
    if-eqz v8, :cond_11

    .line 542
    #@21e
    .line 543
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 544
    .line 545
    #@221
    .line 546
    move-result v4

    #@222
    .line 547
    goto :goto_e

    #@223
    .line 548
    :cond_11
    const/4 v4, 0x0

    #@224
    .line 549
    :goto_e
    invoke-static {v14}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 550
    .line 551
    #@227
    .line 552
    const-string v1, "_ev"

    .line 553
    #@229
    .line 554
    const/4 v2, 0x0

    #@22a
    .line 555
    move-object/from16 p5, v0

    .line 556
    #@22c
    .line 557
    move-object/from16 p4, v1

    .line 558
    #@22e
    .line 559
    move-object/from16 p2, v2

    .line 560
    #@230
    .line 561
    move/from16 p6, v4

    .line 562
    #@232
    .line 563
    move-object/from16 p1, v21

    .line 564
    #@234
    .line 565
    move/from16 p3, v23

    .line 566
    #@236
    .line 567
    invoke-static/range {p1 .. p6}, Lax/bd/j9;->y(Lax/bd/i9;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 568
    .line 569
    #@239
    .line 570
    return-void

    #@23a
    .line 571
    :cond_12
    const-string v0, "_sn"

    .line 572
    #@23c
    .line 573
    const-string v6, "_si"

    .line 574
    #@23e
    .line 575
    move-object/from16 v18, v11

    .line 576
    #@240
    .line 577
    const-string v11, "_o"

    .line 578
    #@242
    .line 579
    filled-new-array {v11, v0, v4, v6}, [Ljava/lang/String;

    .line 580
    .line 581
    #@245
    .line 582
    move-result-object v0

    #@246
    .line 583
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 584
    .line 585
    #@249
    .line 586
    move-result-object v0

    #@24a
    .line 587
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 588
    .line 589
    #@24d
    .line 590
    move-result-object v0

    #@24e
    .line 591
    invoke-virtual {v14, v8, v9, v0, v10}, Lax/bd/j9;->q(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)Landroid/os/Bundle;

    .line 592
    .line 593
    #@251
    .line 594
    move-result-object v0

    #@252
    .line 595
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 596
    .line 597
    #@255
    .line 598
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 599
    .line 600
    #@258
    .line 601
    const/4 v4, 0x0

    #@259
    .line 602
    invoke-virtual {v13, v4}, Lax/bd/q6;->o(Z)Lax/bd/j6;

    .line 603
    .line 604
    #@25c
    .line 605
    move-result-object v6

    #@25d
    .line 606
    const-string v9, "_ae"

    .line 607
    #@25f
    .line 608
    move-object/from16 p6, v5

    .line 609
    #@261
    .line 610
    if-eqz v6, :cond_13

    .line 611
    #@263
    .line 612
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 613
    .line 614
    #@266
    .line 615
    move-result v6

    #@267
    .line 616
    if-eqz v6, :cond_13

    .line 617
    #@269
    .line 618
    invoke-static {v12}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 619
    .line 620
    #@26c
    .line 621
    iget-object v6, v12, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 622
    #@26e
    .line 623
    iget-object v10, v6, Lax/bd/v7;->d:Lax/bd/x7;

    .line 624
    #@270
    .line 625
    iget-object v10, v10, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 626
    #@272
    .line 627
    check-cast v10, Lax/bd/d3;

    .line 628
    #@274
    .line 629
    iget-object v10, v10, Lax/bd/d3;->t0:Lax/nc/c;

    .line 630
    #@276
    .line 631
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 632
    .line 633
    #@279
    .line 634
    const-wide/16 v23, 0x0

    .line 635
    #@27b
    .line 636
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 637
    .line 638
    #@27e
    .line 639
    move-result-wide v4

    #@27f
    .line 640
    move-object/from16 v21, v11

    .line 641
    #@281
    .line 642
    iget-wide v10, v6, Lax/bd/v7;->b:J

    .line 643
    #@283
    .line 644
    sub-long v10, v4, v10

    .line 645
    #@285
    .line 646
    iput-wide v4, v6, Lax/bd/v7;->b:J

    .line 647
    #@287
    .line 648
    cmp-long v4, v10, v23

    .line 649
    #@289
    .line 650
    if-lez v4, :cond_14

    .line 651
    #@28b
    .line 652
    invoke-virtual {v14, v0, v10, v11}, Lax/bd/j9;->R(Landroid/os/Bundle;J)V

    .line 653
    .line 654
    #@28e
    .line 655
    goto :goto_f

    #@28f
    .line 656
    :cond_13
    move-object/from16 v21, v11

    .line 657
    #@291
    .line 658
    const-wide/16 v23, 0x0

    .line 659
    #@293
    .line 660
    :cond_14
    :goto_f
    const-string v4, "auto"

    .line 661
    #@295
    .line 662
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 663
    .line 664
    #@298
    .line 665
    move-result v4

    #@299
    .line 666
    const-string v5, "_ffr"

    .line 667
    #@29b
    .line 668
    if-nez v4, :cond_19

    .line 669
    #@29d
    .line 670
    const-string v4, "_ssr"

    .line 671
    #@29f
    .line 672
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 673
    .line 674
    #@2a2
    .line 675
    move-result v4

    #@2a3
    .line 676
    if-eqz v4, :cond_19

    .line 677
    #@2a5
    .line 678
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 679
    .line 680
    #@2a8
    .line 681
    move-result-object v4

    #@2a9
    .line 682
    sget v5, Lax/nc/g;->a:I

    .line 683
    #@2ab
    .line 684
    if-eqz v4, :cond_17

    .line 685
    #@2ad
    .line 686
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 687
    .line 688
    #@2b0
    .line 689
    move-result-object v5

    #@2b1
    .line 690
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 691
    .line 692
    #@2b4
    .line 693
    move-result v5

    #@2b5
    .line 694
    if-eqz v5, :cond_15

    .line 695
    #@2b7
    .line 696
    goto :goto_10

    #@2b8
    .line 697
    :cond_15
    if-eqz v4, :cond_16

    .line 698
    #@2ba
    .line 699
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 700
    .line 701
    #@2bd
    .line 702
    move-result-object v4

    #@2be
    .line 703
    :cond_16
    move-object/from16 v6, p6

    .line 704
    #@2c0
    .line 705
    goto :goto_11

    #@2c1
    .line 706
    :cond_17
    :goto_10
    move-object/from16 v6, p6

    .line 707
    #@2c3
    .line 708
    const/4 v4, 0x0

    #@2c4
    .line 709
    :goto_11
    iget-object v5, v6, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 710
    #@2c6
    .line 711
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 712
    .line 713
    #@2c9
    .line 714
    iget-object v5, v5, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 715
    #@2cb
    .line 716
    invoke-virtual {v5}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 717
    .line 718
    #@2ce
    .line 719
    move-result-object v5

    #@2cf
    .line 720
    invoke-static {v4, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 721
    .line 722
    #@2d2
    .line 723
    move-result v5

    #@2d3
    .line 724
    if-nez v5, :cond_18

    .line 725
    #@2d5
    .line 726
    iget-object v5, v6, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 727
    #@2d7
    .line 728
    invoke-static {v5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 729
    .line 730
    #@2da
    .line 731
    iget-object v5, v5, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 732
    #@2dc
    .line 733
    invoke-virtual {v5, v4}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 734
    .line 735
    #@2df
    .line 736
    goto :goto_12

    #@2e0
    .line 737
    :cond_18
    iget-object v0, v6, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 738
    #@2e2
    .line 739
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 740
    .line 741
    #@2e5
    .line 742
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 743
    #@2e7
    .line 744
    const-string v1, "Not logging duplicate session_start_with_rollout event"

    .line 745
    #@2e9
    .line 746
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 747
    .line 748
    #@2ec
    .line 749
    return-void

    #@2ed
    .line 750
    :cond_19
    move-object/from16 v6, p6

    .line 751
    #@2ef
    .line 752
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 753
    .line 754
    #@2f2
    .line 755
    move-result v4

    #@2f3
    .line 756
    if-eqz v4, :cond_1a

    .line 757
    #@2f5
    .line 758
    iget-object v4, v6, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 759
    #@2f7
    .line 760
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 761
    .line 762
    #@2fa
    .line 763
    iget-object v4, v4, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 764
    #@2fc
    .line 765
    invoke-virtual {v4}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 766
    .line 767
    #@2ff
    .line 768
    move-result-object v4

    #@300
    .line 769
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 770
    .line 771
    #@303
    .line 772
    move-result v6

    #@304
    .line 773
    if-nez v6, :cond_1a

    .line 774
    #@306
    .line 775
    invoke-virtual {v0, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 776
    .line 777
    #@309
    .line 778
    :cond_1a
    :goto_12
    new-instance v10, Ljava/util/ArrayList;

    .line 779
    #@30b
    .line 780
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 781
    .line 782
    #@30e
    .line 783
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 784
    .line 785
    #@311
    .line 786
    sget-object v4, Lax/bd/a1;->V0:Lax/bd/z0;

    .line 787
    #@313
    .line 788
    move-object/from16 v5, v16

    .line 789
    #@315
    .line 790
    const/4 v11, 0x0

    #@316
    .line 791
    invoke-virtual {v5, v11, v4}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 792
    .line 793
    #@319
    .line 794
    move-result v4

    #@31a
    .line 795
    if-eqz v4, :cond_1b

    .line 796
    #@31c
    .line 797
    invoke-static {v12}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 798
    .line 799
    #@31f
    .line 800
    invoke-virtual {v12}, Lax/bd/x0;->i()V

    .line 801
    .line 802
    #@322
    .line 803
    iget-boolean v4, v12, Lax/bd/x7;->Z:Z

    .line 804
    #@324
    .line 805
    goto :goto_13

    #@325
    .line 806
    :cond_1b
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 807
    .line 808
    #@328
    .line 809
    iget-object v4, v1, Lax/bd/k2;->B0:Lax/bd/f2;

    .line 810
    #@32a
    .line 811
    invoke-virtual {v4}, Lax/bd/f2;->a()Z

    .line 812
    .line 813
    #@32d
    .line 814
    move-result v4

    #@32e
    .line 815
    :goto_13
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 816
    .line 817
    #@331
    .line 818
    iget-object v5, v1, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 819
    #@333
    .line 820
    invoke-virtual {v5}, Lax/bd/h2;->a()J

    .line 821
    .line 822
    #@336
    .line 823
    move-result-wide v5

    #@337
    .line 824
    cmp-long v16, v5, v23

    .line 825
    #@339
    .line 826
    if-lez v16, :cond_1c

    .line 827
    #@33b
    .line 828
    invoke-virtual {v1, v2, v3}, Lax/bd/k2;->s(J)Z

    .line 829
    .line 830
    #@33e
    .line 831
    move-result v5

    #@33f
    .line 832
    if-eqz v5, :cond_1c

    .line 833
    #@341
    .line 834
    if-eqz v4, :cond_1c

    .line 835
    #@343
    .line 836
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 837
    .line 838
    #@346
    .line 839
    iget-object v4, v15, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 840
    #@348
    .line 841
    const-string v5, "Current session is expired, remove the session number, ID, and engagement time"

    .line 842
    #@34a
    .line 843
    invoke-virtual {v4, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 844
    .line 845
    #@34d
    .line 846
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 847
    .line 848
    #@350
    .line 849
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 850
    .line 851
    #@353
    .line 852
    move-result-wide v2

    #@354
    .line 853
    const-string v6, "_sid"

    .line 854
    #@356
    .line 855
    const/4 v4, 0x0

    #@357
    .line 856
    const-string v5, "auto"

    .line 857
    #@359
    .line 858
    move-object v11, v1

    #@35a
    .line 859
    move-object/from16 p5, v9

    .line 860
    #@35c
    .line 861
    move-wide/from16 v8, v23

    .line 862
    #@35e
    .line 863
    move-object/from16 v1, p0

    .line 864
    #@360
    .line 865
    invoke-virtual/range {v1 .. v6}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 866
    .line 867
    #@363
    .line 868
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 869
    .line 870
    #@366
    .line 871
    move-result-wide v2

    #@367
    .line 872
    const-string v6, "_sno"

    .line 873
    #@369
    .line 874
    const-string v5, "auto"

    .line 875
    #@36b
    .line 876
    invoke-virtual/range {v1 .. v6}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 877
    .line 878
    #@36e
    .line 879
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 880
    .line 881
    #@371
    .line 882
    move-result-wide v2

    #@372
    .line 883
    const-string v6, "_se"

    .line 884
    #@374
    .line 885
    const-string v5, "auto"

    .line 886
    #@376
    .line 887
    invoke-virtual/range {v1 .. v6}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 888
    .line 889
    #@379
    .line 890
    move-object v6, v1

    #@37a
    .line 891
    iget-object v1, v11, Lax/bd/k2;->z0:Lax/bd/h2;

    .line 892
    #@37c
    .line 893
    invoke-virtual {v1, v8, v9}, Lax/bd/h2;->b(J)V

    .line 894
    .line 895
    #@37f
    .line 896
    goto :goto_14

    #@380
    .line 897
    :cond_1c
    move-object/from16 v6, p0

    .line 898
    #@382
    .line 899
    move-object/from16 p5, v9

    .line 900
    #@384
    .line 901
    move-wide/from16 v8, v23

    .line 902
    #@386
    .line 903
    :goto_14
    const-string v1, "extend_session"

    .line 904
    #@388
    .line 905
    invoke-virtual {v0, v1, v8, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 906
    .line 907
    #@38b
    .line 908
    move-result-wide v1

    #@38c
    .line 909
    const-wide/16 v3, 0x1

    .line 910
    #@38e
    .line 911
    cmp-long v5, v1, v3

    .line 912
    #@390
    .line 913
    if-nez v5, :cond_1d

    .line 914
    #@392
    .line 915
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 916
    .line 917
    #@395
    .line 918
    iget-object v1, v15, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 919
    #@397
    .line 920
    const-string v2, "EXTEND_SESSION param attached: initiate a new session or extend the current active session"

    .line 921
    #@399
    .line 922
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 923
    .line 924
    #@39c
    .line 925
    invoke-static {v12}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 926
    .line 927
    #@39f
    .line 928
    iget-object v1, v12, Lax/bd/x7;->n0:Lax/bd/w7;

    .line 929
    #@3a1
    .line 930
    move-wide/from16 v2, p3

    .line 931
    #@3a3
    .line 932
    invoke-virtual {v1, v2, v3}, Lax/bd/w7;->b(J)V

    .line 933
    .line 934
    #@3a6
    .line 935
    goto :goto_15

    #@3a7
    .line 936
    :cond_1d
    move-wide/from16 v2, p3

    .line 937
    #@3a9
    .line 938
    :goto_15
    new-instance v1, Ljava/util/ArrayList;

    .line 939
    #@3ab
    .line 940
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 941
    .line 942
    #@3ae
    .line 943
    move-result-object v4

    #@3af
    .line 944
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 945
    .line 946
    #@3b2
    .line 947
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 948
    .line 949
    #@3b5
    .line 950
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 951
    .line 952
    #@3b8
    .line 953
    move-result v4

    #@3b9
    .line 954
    const/4 v5, 0x0

    #@3ba
    .line 955
    :goto_16
    if-ge v5, v4, :cond_22

    .line 956
    #@3bc
    .line 957
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 958
    .line 959
    #@3bf
    .line 960
    move-result-object v8

    #@3c0
    .line 961
    check-cast v8, Ljava/lang/String;

    .line 962
    #@3c2
    .line 963
    if-eqz v8, :cond_21

    .line 964
    #@3c4
    .line 965
    invoke-static {v14}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 966
    .line 967
    #@3c7
    .line 968
    invoke-virtual {v0, v8}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 969
    .line 970
    #@3ca
    .line 971
    move-result-object v9

    #@3cb
    .line 972
    instance-of v11, v9, Landroid/os/Bundle;

    .line 973
    #@3cd
    .line 974
    if-eqz v11, :cond_1e

    .line 975
    #@3cf
    .line 976
    const/4 v11, 0x1

    #@3d0
    .line 977
    new-array v15, v11, [Landroid/os/Bundle;

    .line 978
    #@3d2
    .line 979
    check-cast v9, Landroid/os/Bundle;

    .line 980
    #@3d4
    .line 981
    const/16 v17, 0x0

    .line 982
    #@3d6
    .line 983
    aput-object v9, v15, v17

    .line 984
    #@3d8
    .line 985
    move-object v9, v15

    #@3d9
    .line 986
    goto :goto_17

    #@3da
    .line 987
    :cond_1e
    instance-of v11, v9, [Landroid/os/Parcelable;

    .line 988
    #@3dc
    .line 989
    if-eqz v11, :cond_1f

    .line 990
    #@3de
    .line 991
    check-cast v9, [Landroid/os/Parcelable;

    .line 992
    #@3e0
    .line 993
    array-length v11, v9

    #@3e1
    .line 994
    const-class v15, [Landroid/os/Bundle;

    .line 995
    #@3e3
    .line 996
    invoke-static {v9, v11, v15}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object;

    .line 997
    .line 998
    #@3e6
    .line 999
    move-result-object v9

    #@3e7
    .line 1000
    check-cast v9, [Landroid/os/Bundle;

    .line 1001
    #@3e9
    .line 1002
    goto :goto_17

    #@3ea
    .line 1003
    :cond_1f
    instance-of v11, v9, Ljava/util/ArrayList;

    .line 1004
    #@3ec
    .line 1005
    if-eqz v11, :cond_20

    .line 1006
    #@3ee
    .line 1007
    check-cast v9, Ljava/util/ArrayList;

    .line 1008
    #@3f0
    .line 1009
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1010
    .line 1011
    #@3f3
    .line 1012
    move-result v11

    #@3f4
    .line 1013
    new-array v11, v11, [Landroid/os/Bundle;

    .line 1014
    #@3f6
    .line 1015
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1016
    .line 1017
    #@3f9
    .line 1018
    move-result-object v9

    #@3fa
    .line 1019
    check-cast v9, [Landroid/os/Bundle;

    .line 1020
    #@3fc
    .line 1021
    goto :goto_17

    #@3fd
    .line 1022
    :cond_20
    const/4 v9, 0x0

    #@3fe
    .line 1023
    :goto_17
    if-eqz v9, :cond_21

    .line 1024
    #@400
    .line 1025
    invoke-virtual {v0, v8, v9}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 1026
    .line 1027
    #@403
    .line 1028
    :cond_21
    add-int/lit8 v5, v5, 0x1

    .line 1029
    #@405
    .line 1030
    goto :goto_16

    #@406
    .line 1031
    :cond_22
    const/4 v8, 0x0

    #@407
    .line 1032
    :goto_18
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1033
    .line 1034
    #@40a
    .line 1035
    move-result v0

    #@40b
    .line 1036
    if-ge v8, v0, :cond_27

    .line 1037
    #@40d
    .line 1038
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1039
    .line 1040
    #@410
    .line 1041
    move-result-object v0

    #@411
    .line 1042
    check-cast v0, Landroid/os/Bundle;

    .line 1043
    #@413
    .line 1044
    if-eqz v8, :cond_23

    .line 1045
    #@415
    .line 1046
    const-string v1, "_ep"

    .line 1047
    #@417
    .line 1048
    :goto_19
    move-object/from16 v9, v21

    .line 1049
    #@419
    .line 1050
    goto :goto_1a

    #@41a
    .line 1051
    :cond_23
    move-object/from16 v1, p2

    .line 1052
    #@41c
    .line 1053
    goto :goto_19

    #@41d
    .line 1054
    :goto_1a
    invoke-virtual {v0, v9, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1055
    .line 1056
    #@420
    .line 1057
    if-eqz p7, :cond_24

    .line 1058
    #@422
    .line 1059
    invoke-virtual {v14, v0}, Lax/bd/j9;->L(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 1060
    .line 1061
    #@425
    .line 1062
    move-result-object v0

    #@426
    .line 1063
    :cond_24
    move-object v11, v0

    #@427
    .line 1064
    new-instance v0, Lax/bd/h0;

    .line 1065
    #@429
    .line 1066
    new-instance v2, Lax/bd/f0;

    .line 1067
    #@42b
    .line 1068
    invoke-direct {v2, v11}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 1069
    .line 1070
    #@42e
    .line 1071
    move-wide/from16 v4, p3

    .line 1072
    #@430
    .line 1073
    move-object v3, v7

    #@431
    .line 1074
    invoke-direct/range {v0 .. v5}, Lax/bd/h0;-><init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V

    .line 1075
    .line 1076
    #@434
    .line 1077
    invoke-virtual/range {v18 .. v18}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 1078
    .line 1079
    #@437
    .line 1080
    move-result-object v1

    #@438
    .line 1081
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1082
    .line 1083
    #@43b
    .line 1084
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 1085
    .line 1086
    #@43e
    .line 1087
    invoke-virtual {v1}, Lax/bd/d1;->j()V

    .line 1088
    .line 1089
    #@441
    .line 1090
    invoke-virtual {v1}, Lax/bd/k7;->u()V

    .line 1091
    .line 1092
    #@444
    .line 1093
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 1094
    #@446
    .line 1095
    check-cast v2, Lax/bd/d3;

    .line 1096
    #@448
    .line 1097
    invoke-virtual {v2}, Lax/bd/d3;->n()Lax/bd/o1;

    .line 1098
    .line 1099
    #@44b
    .line 1100
    move-result-object v2

    #@44c
    .line 1101
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1102
    .line 1103
    #@44f
    .line 1104
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 1105
    .line 1106
    #@452
    .line 1107
    move-result-object v3

    #@453
    .line 1108
    const/4 v4, 0x0

    #@454
    .line 1109
    invoke-static {v0, v3, v4}, Lax/bd/i0;->a(Lax/bd/h0;Landroid/os/Parcel;I)V

    .line 1110
    .line 1111
    #@457
    .line 1112
    invoke-virtual {v3}, Landroid/os/Parcel;->marshall()[B

    .line 1113
    .line 1114
    #@45a
    .line 1115
    move-result-object v4

    #@45b
    .line 1116
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 1117
    .line 1118
    #@45e
    .line 1119
    array-length v3, v4

    #@45f
    .line 1120
    const/high16 v5, 0x20000

    .line 1121
    #@461
    .line 1122
    if-le v3, v5, :cond_25

    .line 1123
    #@463
    .line 1124
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 1125
    #@465
    .line 1126
    check-cast v2, Lax/bd/d3;

    .line 1127
    #@467
    .line 1128
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 1129
    #@469
    .line 1130
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1131
    .line 1132
    #@46c
    .line 1133
    iget-object v2, v2, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 1134
    #@46e
    .line 1135
    const-string v3, "Event is too long for local database. Sending event directly to service"

    .line 1136
    #@470
    .line 1137
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1138
    .line 1139
    #@473
    .line 1140
    const/4 v4, 0x0

    #@474
    .line 1141
    :goto_1b
    const/4 v3, 0x1

    #@475
    .line 1142
    goto :goto_1c

    #@476
    .line 1143
    :cond_25
    const/4 v3, 0x0

    #@477
    .line 1144
    invoke-virtual {v2, v3, v4}, Lax/bd/o1;->p(I[B)Z

    .line 1145
    .line 1146
    #@47a
    .line 1147
    move-result v4

    #@47b
    .line 1148
    goto :goto_1b

    #@47c
    .line 1149
    :goto_1c
    invoke-virtual {v1, v3}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 1150
    .line 1151
    #@47f
    .line 1152
    move-result-object v2

    #@480
    .line 1153
    new-instance v3, Lax/bd/b7;

    .line 1154
    #@482
    .line 1155
    invoke-direct {v3, v1, v2, v4, v0}, Lax/bd/b7;-><init>(Lax/bd/k7;Lax/bd/l9;ZLax/bd/h0;)V

    .line 1156
    .line 1157
    #@485
    .line 1158
    invoke-virtual {v1, v3}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 1159
    .line 1160
    #@488
    .line 1161
    if-nez v22, :cond_26

    .line 1162
    #@48a
    .line 1163
    iget-object v0, v6, Lax/bd/z5;->n0:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 1164
    #@48c
    .line 1165
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 1166
    .line 1167
    #@48f
    .line 1168
    move-result-object v7

    #@490
    .line 1169
    :goto_1d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 1170
    .line 1171
    #@493
    .line 1172
    move-result v0

    #@494
    .line 1173
    if-eqz v0, :cond_26

    .line 1174
    #@496
    .line 1175
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1176
    .line 1177
    #@499
    .line 1178
    move-result-object v0

    #@49a
    .line 1179
    check-cast v0, Lax/bd/p4;

    .line 1180
    #@49c
    .line 1181
    new-instance v3, Landroid/os/Bundle;

    .line 1182
    #@49e
    .line 1183
    invoke-direct {v3, v11}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 1184
    .line 1185
    #@4a1
    .line 1186
    move-object/from16 v4, p1

    .line 1187
    #@4a3
    .line 1188
    move-object/from16 v5, p2

    .line 1189
    #@4a5
    .line 1190
    move-wide/from16 v1, p3

    .line 1191
    #@4a7
    .line 1192
    invoke-interface/range {v0 .. v5}, Lax/bd/p4;->a(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 1193
    .line 1194
    #@4aa
    .line 1195
    goto :goto_1d

    #@4ab
    .line 1196
    :cond_26
    move-object/from16 v5, p2

    .line 1197
    #@4ad
    .line 1198
    add-int/lit8 v8, v8, 0x1

    .line 1199
    #@4af
    .line 1200
    move-object/from16 v7, p1

    .line 1201
    #@4b1
    .line 1202
    move-wide/from16 v2, p3

    .line 1203
    #@4b3
    .line 1204
    move-object/from16 v21, v9

    .line 1205
    #@4b5
    .line 1206
    goto/16 :goto_18

    .line 1207
    #@4b7
    .line 1208
    :cond_27
    move-object/from16 v5, p2

    .line 1209
    #@4b9
    .line 1210
    invoke-static {v13}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1211
    .line 1212
    #@4bc
    .line 1213
    const/4 v4, 0x0

    #@4bd
    .line 1214
    invoke-virtual {v13, v4}, Lax/bd/q6;->o(Z)Lax/bd/j6;

    .line 1215
    .line 1216
    #@4c0
    .line 1217
    move-result-object v0

    #@4c1
    .line 1218
    if-eqz v0, :cond_28

    .line 1219
    #@4c3
    .line 1220
    move-object/from16 v0, p5

    .line 1221
    #@4c5
    .line 1222
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1223
    .line 1224
    #@4c8
    .line 1225
    move-result v0

    #@4c9
    .line 1226
    if-eqz v0, :cond_28

    .line 1227
    #@4cb
    .line 1228
    invoke-static {v12}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 1229
    .line 1230
    #@4ce
    .line 1231
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1232
    .line 1233
    #@4d1
    .line 1234
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1235
    .line 1236
    #@4d4
    .line 1237
    move-result-wide v0

    #@4d5
    .line 1238
    iget-object v2, v12, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 1239
    #@4d7
    .line 1240
    const/4 v13, 0x1

    #@4d8
    .line 1241
    invoke-virtual {v2, v0, v1, v13, v13}, Lax/bd/v7;->a(JZZ)Z

    .line 1242
    .line 1243
    #@4db
    .line 1244
    :cond_28
    :goto_1e
    return-void

    #@4dc
    .line 1245
    :cond_29
    move-object v6, v1

    #@4dd
    .line 1246
    invoke-static {v15}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 1247
    .line 1248
    #@4e0
    .line 1249
    iget-object v0, v15, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 1250
    #@4e2
    .line 1251
    const-string v1, "Event not sent since app measurement is disabled"

    .line 1252
    #@4e4
    .line 1253
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 1254
    .line 1255
    #@4e7
    .line 1256
    return-void
.end method

.method public final s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V
    .locals 11

    #@0
    .line 1
    iget-object v2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v2, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const/4 v4, 0x0

    #@5
    .line 6
    const/16 v5, 0x18

    .line 7
    #@7
    .line 8
    if-eqz p4, :cond_0

    .line 9
    #@9
    .line 10
    iget-object v6, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 11
    #@b
    .line 12
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v6, p2}, Lax/bd/j9;->p0(Ljava/lang/String;)I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v6

    #@12
    .line 19
    goto :goto_1

    #@13
    .line 20
    :cond_0
    iget-object v6, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 21
    #@15
    .line 22
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 23
    .line 24
    #@18
    .line 25
    const-string v7, "user property"

    .line 26
    #@1a
    .line 27
    invoke-virtual {v6, v7, p2}, Lax/bd/j9;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v8

    #@1e
    .line 31
    const/4 v9, 0x6

    #@1f
    .line 32
    if-nez v8, :cond_1

    .line 33
    #@21
    .line 34
    :goto_0
    const/4 v6, 0x6

    #@22
    .line 35
    goto :goto_1

    #@23
    .line 36
    :cond_1
    sget-object v8, Lax/bd/o4;->X:[Ljava/lang/String;

    .line 37
    #@25
    .line 38
    const/4 v10, 0x0

    #@26
    .line 39
    invoke-virtual {v6, v7, v8, v10, p2}, Lax/bd/j9;->m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v8

    #@2a
    .line 43
    if-nez v8, :cond_2

    .line 44
    #@2c
    .line 45
    const/16 v6, 0xf

    .line 46
    #@2e
    .line 47
    goto :goto_1

    #@2f
    .line 48
    :cond_2
    iget-object v8, v6, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 49
    #@31
    .line 50
    check-cast v8, Lax/bd/d3;

    .line 51
    #@33
    .line 52
    iget-object v8, v8, Lax/bd/d3;->Z:Lax/bd/l;

    .line 53
    #@35
    .line 54
    invoke-virtual {v6, v7, v5, p2}, Lax/bd/j9;->n0(Ljava/lang/String;ILjava/lang/String;)Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v6

    #@39
    .line 58
    if-nez v6, :cond_3

    .line 59
    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :cond
# ... truncated ...