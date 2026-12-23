# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 15 registers

.class public final Lax/a6/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/ComponentName;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    const-string v0, "SystemJobInfoConverter"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/w5/g;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    sput-object v0, Lax/a6/b;->b:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    new-instance v0, Landroid/content/ComponentName;

    .line 9
    #@9
    .line 10
    const-class v1, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 11
    #@b
    .line 12
    invoke-direct {v0, p1, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    .line 14
    #@e
    .line 15
    iput-object v0, p0, Lax/a6/b;->a:Landroid/content/ComponentName;

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Lax/f6/z;I)Landroid/app/job/JobInfo;
    .locals 12

    #@0
    .line 1
    iget-object v0, p1, Lax/f6/z;->j:Lax/w5/c;

    .line 2
    #@2
    .line 3
    new-instance v1, Landroid/os/PersistableBundle;

    .line 4
    #@4
    .line 5
    invoke-direct {v1}, Landroid/os/PersistableBundle;-><init>()V

    .line 6
    .line 7
    #@7
    .line 8
    const-string v2, "EXTRA_WORK_SPEC_ID"

    .line 9
    #@9
    .line 10
    iget-object v3, p1, Lax/f6/z;->a:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    #@e
    .line 15
    const-string v2, "EXTRA_WORK_SPEC_GENERATION"

    .line 16
    #@10
    .line 17
    iget v3, p1, Lax/f6/z;->t:I

    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    #@15
    .line 22
    const-string v2, "EXTRA_IS_PERIODIC"

    .line 23
    #@17
    .line 24
    invoke-virtual {p1}, Lax/f6/z;->c()Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v3

    #@1b
    .line 28
    invoke-virtual {v1, v2, v3}, Landroid/os/PersistableBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 29
    .line 30
    #@1e
    .line 31
    new-instance v2, Landroid/app/job/JobInfo$Builder;

    .line 32
    #@20
    .line 33
    iget-object v3, p0, Lax/a6/b;->a:Landroid/content/ComponentName;

    .line 34
    #@22
    .line 35
    invoke-direct {v2, p2, v3}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-boolean p2, v0, Lax/w5/c;->b:Z

    .line 39
    #@27
    .line 40
    iget-object v3, v0, Lax/w5/c;->h:Ljava/util/Set;

    .line 41
    #@29
    .line 42
    invoke-virtual {v2, p2}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object p2

    #@2d
    .line 46
    iget-boolean v2, v0, Lax/w5/c;->c:Z

    .line 47
    #@2f
    .line 48
    invoke-virtual {p2, v2}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p2

    #@33
    .line 52
    invoke-virtual {p2, v1}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object p2

    #@37
    .line 56
    iget-object v1, v0, Lax/w5/c;->a:Lax/w5/h;

    .line 57
    #@39
    .line 58
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 59
    #@3b
    .line 60
    const/16 v5, 0x1e

    .line 61
    #@3d
    .line 62
    const/16 v6, 0x18

    .line 63
    #@3f
    .line 64
    const/16 v7, 0x1a

    .line 65
    #@41
    .line 66
    const/4 v8, 0x0

    #@42
    .line 67
    const/4 v9, 0x1

    #@43
    .line 68
    if-lt v4, v5, :cond_0

    .line 69
    #@45
    .line 70
    sget-object v5, Lax/w5/h;->o0:Lax/w5/h;

    .line 71
    #@47
    .line 72
    if-ne v1, v5, :cond_0

    .line 73
    #@49
    .line 74
    new-instance v1, Landroid/net/NetworkRequest$Builder;

    .line 75
    #@4b
    .line 76
    invoke-direct {v1}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 77
    .line 78
    #@4e
    .line 79
    const/16 v5, 0x19

    .line 80
    #@50
    .line 81
    invoke-virtual {v1, v5}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v1

    #@54
    .line 85
    invoke-virtual {v1}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v1

    #@58
    .line 89
    invoke-virtual {p2, v1}, Landroid/app/job/JobInfo$Builder;->setRequiredNetwork(Landroid/net/NetworkRequest;)Landroid/app/job/JobInfo$Builder;

    .line 90
    .line 91
    #@5b
    .line 92
    goto :goto_2

    #@5c
    .line 93
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    #@5f
    .line 96
    move-result v5

    #@60
    .line 97
    if-eqz v5, :cond_5

    .line 98
    #@62
    .line 99
    if-eq v5, v9, :cond_4

    .line 100
    #@64
    .line 101
    const/4 v10, 0x2

    #@65
    .line 102
    if-eq v5, v10, :cond_6

    .line 103
    #@67
    .line 104
    const/4 v10, 0x3

    #@68
    .line 105
    if-eq v5, v10, :cond_2

    .line 106
    #@6a
    .line 107
    const/4 v10, 0x4

    #@6b
    .line 108
    if-eq v5, v10, :cond_1

    .line 109
    #@6d
    .line 110
    goto :goto_0

    #@6e
    .line 111
    :cond_1
    if-lt v4, v7, :cond_3

    .line 112
    #@70
    .line 113
    goto :goto_1

    #@71
    .line 114
    :cond_2
    if-lt v4, v6, :cond_3

    .line 115
    #@73
    .line 116
    goto :goto_1

    #@74
    .line 117
    :cond_3
    :goto_0
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v5

    #@78
    .line 121
    new-instance v10, Ljava/lang/StringBuilder;

    .line 122
    #@7a
    .line 123
    const-string v11, "API version too low. Cannot convert network type value "

    .line 124
    #@7c
    .line 125
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    #@7f
    .line 128
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    #@82
    .line 131
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v1

    #@86
    .line 135
    sget-object v10, Lax/a6/b;->b:Ljava/lang/String;

    .line 136
    #@88
    .line 137
    invoke-virtual {v5, v10, v1}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    #@8b
    .line 140
    :cond_4
    const/4 v10, 0x1

    #@8c
    .line 141
    goto :goto_1

    #@8d
    .line 142
    :cond_5
    const/4 v10, 0x0

    #@8e
    .line 143
    :cond_6
    :goto_1
    invoke-virtual {p2, v10}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 144
    .line 145
    #@91
    .line 146
    :goto_2
    if-nez v2, :cond_8

    .line 147
    #@93
    .line 148
    iget-object v1, p1, Lax/f6/z;->l:Lax/w5/a;

    .line 149
    #@95
    .line 150
    sget-object v2, Lax/w5/a;->X:Lax/w5/a;

    .line 151
    #@97
    .line 152
    if-ne v1, v2, :cond_7

    .line 153
    #@99
    .line 154
    const/4 v1, 0x0

    #@9a
    .line 155
    goto :goto_3

    #@9b
    .line 156
    :cond_7
    const/4 v1, 0x1

    #@9c
    .line 157
    :goto_3
    iget-wide v10, p1, Lax/f6/z;->m:J

    .line 158
    #@9e
    .line 159
    invoke-virtual {p2, v10, v11, v1}, Landroid/app/job/JobInfo$Builder;->setBackoffCriteria(JI)Landroid/app/job/JobInfo$Builder;

    .line 160
    .line 161
    #@a1
    .line 162
    :cond_8
    invoke-virtual {p1}, Lax/f6/z;->a()J

    .line 163
    .line 164
    #@a4
    .line 165
    move-result-wide v1

    #@a5
    .line 166
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 167
    .line 168
    #@a8
    .line 169
    move-result-wide v10

    #@a9
    .line 170
    sub-long/2addr v1, v10

    #@aa
    .line 171
    const-wide/16 v10, 0x0

    .line 172
    #@ac
    .line 173
    invoke-static {v1, v2, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 174
    .line 175
    #@af
    .line 176
    move-result-wide v1

    #@b0
    .line 177
    const/16 v5, 0x1c

    .line 178
    #@b2
    .line 179
    if-gt v4, v5, :cond_9

    .line 180
    #@b4
    .line 181
    invoke-virtual {p2, v1, v2}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 182
    .line 183
    #@b7
    .line 184
    goto :goto_4

    #@b8
    .line 185
    :cond_9
    cmp-long v5, v1, v10

    .line 186
    #@ba
    .line 187
    if-lez v5, :cond_a

    .line 188
    #@bc
    .line 189
    invoke-virtual {p2, v1, v2}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 190
    .line 191
    #@bf
    .line 192
    goto :goto_4

    #@c0
    .line 193
    :cond_a
    iget-boolean v5, p1, Lax/f6/z;->q:Z

    .line 194
    #@c2
    .line 195
    if-nez v5, :cond_b

    .line 196
    #@c4
    .line 197
    invoke-virtual {p2, v9}, Landroid/app/job/JobInfo$Builder;->setImportantWhileForeground(Z)Landroid/app/job/JobInfo$Builder;

    .line 198
    .line 199
    #@c7
    .line 200
    :cond_b
    :goto_4
    if-lt v4, v6, :cond_d

    .line 201
    #@c9
    .line 202
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 203
    .line 204
    #@cc
    .line 205
    move-result v4

    #@cd
    .line 206
    if-nez v4, :cond_d

    .line 207
    #@cf
    .line 208
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 209
    .line 210
    #@d2
    .line 211
    move-result-object v3

    #@d3
    .line 212
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    .line 214
    #@d6
    .line 215
    move-result v4

    #@d7
    .line 216
    if-eqz v4, :cond_c

    .line 217
    #@d9
    .line 218
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    .line 220
    #@dc
    .line 221
    move-result-object v4

    #@dd
    .line 222
    check-cast v4, Lax/w5/c$a;

    .line 223
    #@df
    .line 224
    iget-boolean v5, v4, Lax/w5/c$a;->b:Z

    .line 225
    #@e1
    .line 226
    new-instance v6, Landroid/app/job/JobInfo$TriggerContentUri;

    .line 227
    #@e3
    .line 228
    iget-object v4, v4, Lax/w5/c$a;->a:Landroid/net/Uri;

    .line 229
    #@e5
    .line 230
    new-instance v6, Landroid/app/job/JobInfo$TriggerContentUri;

    .line 231
    #@e7
    .line 232
    invoke-direct {v6, v4, v5}, Landroid/app/job/JobInfo$TriggerContentUri;-><init>(Landroid/net/Uri;I)V

    .line 233
    .line 234
    #@ea
    .line 235
    invoke-virtual {p2, v6}, Landroid/app/job/JobInfo$Builder;->addTriggerContentUri(Landroid/app/job/JobInfo$TriggerContentUri;)Landroid/app/job/JobInfo$Builder;

    .line 236
    .line 237
    #@ed
    .line 238
    goto :goto_5

    #@ee
    .line 239
    :cond_c
    iget-wide v3, v0, Lax/w5/c;->f:J

    .line 240
    #@f0
    .line 241
    invoke-virtual {p2, v3, v4}, Landroid/app/job/JobInfo$Builder;->setTriggerContentUpdateDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 242
    .line 243
    #@f3
    .line 244
    iget-wide v3, v0, Lax/w5/c;->g:J

    .line 245
    #@f5
    .line 246
    invoke-virtual {p2, v3, v4}, Landroid/app/job/JobInfo$Builder;->setTriggerContentMaxDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 247
    .line 248
    #@f8
    .line 249
    :cond_d
    invoke-virtual {p2, v8}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    .line 250
    .line 251
    #@fb
    .line 252
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 253
    #@fd
    .line 254
    if-lt v3, v7, :cond_e

    .line 255
    #@ff
    .line 256
    iget-boolean v4, v0, Lax/w5/c;->d:Z

    .line 257
    #@101
    .line 258
    invoke-virtual {p2, v4}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 259
    .line 260
    #@104
    .line 261
    iget-boolean v0, v0, Lax/w5/c;->e:Z

    .line 262
    #@106
    .line 263
    invoke-virtual {p2, v0}, Landroid/app/job/JobInfo$Builder;->setRequiresStorageNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 264
    .line 265
    #@109
    .line 266
    :cond_e
    iget v0, p1, Lax/f6/z;->k:I

    .line 267
    #@10b
    .line 268
    if-lez v0, :cond_f

    .line 269
    #@10d
    .line 270
    const/4 v0, 0x1

    #@10e
    .line 271
    goto :goto_6

    #@10f
    .line 272
    :cond_f
    const/4 v0, 0x0

    #@110
    .line 273
    :goto_6
    cmp-long v4, v1, v10

    .line 274
    #@112
    .line 275
    if-lez v4, :cond_10

    .line 276
    #@114
    .line 277
    const/4 v8, 0x1

    #@115
    .line 278
    :cond_10
    const/16 v1, 0x1f

    .line 279
    #@117
    .line 280
    if-lt v3, v1, :cond_11

    .line 281
    #@119
    .line 282
    iget-boolean p1, p1, Lax/f6/z;->q:Z

    .line 283
    #@11b
    .line 284
    if-eqz p1, :cond_11

    .line 285
    #@11d
    .line 286
    if-nez v0, :cond_11

    .line 287
    #@11f
    .line 288
    if-nez v8, :cond_11

    .line 289
    #@121
    .line 290
    invoke-virtual {p2, v9}, Landroid/app/job/JobInfo$Builder;->setExpedited(Z)Landroid/app/job/JobInfo$Builder;

    .line 291
    .line 292
    #@124
    .line 293
    :cond_11
    invoke-virtual {p2}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 294
    .line 295
    #@127
    .line 296
    move-result-object p1

    #@128
    .line 297
    return-object p1
.end method
