# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 13 methods • 0 annotations • max 11 registers

.class public final Lax/bd/p5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field public final synthetic q:Lax/bd/z5;


# direct methods
.method public constructor <init>(Lax/bd/z5;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/p5;->q:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lax/xc/t1;Landroid/os/Bundle;)V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p5;->q:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    move-object v1, v0

    #@5
    .line 6
    check-cast v1, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    :try_start_0
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    const-string v2, "onActivityCreated"

    .line 16
    #@10
    .line 17
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v0, p1, Lax/xc/t1;->Y:Landroid/content/Intent;

    .line 21
    #@15
    .line 22
    if-eqz v0, :cond_7

    .line 23
    #@17
    .line 24
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v2

    #@1b
    .line 28
    if-eqz v2, :cond_1

    .line 29
    #@1d
    .line 30
    invoke-virtual {v2}, Landroid/net/Uri;->isHierarchical()Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v3

    #@21
    .line 34
    if-nez v3, :cond_0

    .line 35
    #@23
    .line 36
    goto :goto_1

    #@24
    .line 37
    :cond_0
    :goto_0
    move-object v5, v2

    #@25
    .line 38
    goto :goto_2

    #@26
    .line 39
    :catchall_0
    move-exception v0

    #@27
    .line 40
    goto/16 :goto_9

    .line 41
    #@29
    .line 42
    :catch_0
    move-exception v0

    #@2a
    .line 43
    goto/16 :goto_8

    .line 44
    #@2c
    .line 45
    :cond_1
    :goto_1
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v2

    #@30
    .line 49
    const/4 v3, 0x0

    #@31
    .line 50
    if-eqz v2, :cond_2

    .line 51
    #@33
    .line 52
    const-string v4, "com.android.vending.referral_url"

    .line 53
    #@35
    .line 54
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v2

    #@39
    .line 58
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    #@3c
    .line 61
    move-result v4

    #@3d
    .line 62
    if-nez v4, :cond_2

    .line 63
    #@3f
    .line 64
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v2

    #@43
    .line 68
    goto :goto_0

    #@44
    .line 69
    :cond_2
    move-object v5, v3

    #@45
    .line 70
    :goto_2
    if-eqz v5, :cond_7

    .line 71
    #@47
    .line 72
    invoke-virtual {v5}, Landroid/net/Uri;->isHierarchical()Z

    .line 73
    .line 74
    #@4a
    .line 75
    move-result v2

    #@4b
    .line 76
    if-nez v2, :cond_3

    .line 77
    #@4d
    .line 78
    goto :goto_7

    #@4e
    .line 79
    :cond_3
    iget-object v2, v1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 80
    #@50
    .line 81
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 82
    .line 83
    #@53
    .line 84
    const-string v2, "android.intent.extra.REFERRER_NAME"

    .line 85
    #@55
    .line 86
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v0

    #@59
    .line 90
    const-string v2, "android-app://com.google.android.googlequicksearchbox/https/www.google.com"

    .line 91
    #@5b
    .line 92
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    #@5e
    .line 95
    move-result v2

    #@5f
    .line 96
    if-nez v2, :cond_5

    .line 97
    #@61
    .line 98
    const-string v2, "https://www.google.com"

    .line 99
    #@63
    .line 100
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    #@66
    .line 103
    move-result v2

    #@67
    .line 104
    if-nez v2, :cond_5

    .line 105
    #@69
    .line 106
    const-string v2, "android-app://com.google.appcrawler"

    .line 107
    #@6b
    .line 108
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    #@6e
    .line 111
    move-result v0

    #@6f
    .line 112
    if-eqz v0, :cond_4

    .line 113
    #@71
    .line 114
    goto :goto_4

    #@72
    .line 115
    :cond_4
    const-string v0, "auto"

    .line 116
    #@74
    .line 117
    :goto_3
    move-object v6, v0

    #@75
    .line 118
    goto :goto_5

    #@76
    .line 119
    :cond_5
    :goto_4
    const-string v0, "gs"

    .line 120
    #@78
    .line 121
    goto :goto_3

    #@79
    .line 122
    :goto_5
    const-string v0, "referrer"

    .line 123
    #@7b
    .line 124
    invoke-virtual {v5, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-object v7

    #@7f
    .line 128
    if-nez p2, :cond_6

    .line 129
    #@81
    .line 130
    const/4 v0, 0x1

    #@82
    .line 131
    const/4 v4, 0x1

    #@83
    .line 132
    goto :goto_6

    #@84
    .line 133
    :cond_6
    const/4 v0, 0x0

    #@85
    .line 134
    const/4 v4, 0x0

    #@86
    .line 135
    :goto_6
    iget-object v0, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 136
    #@88
    .line 137
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 138
    .line 139
    #@8b
    .line 140
    new-instance v2, Lax/bd/o5;

    .line 141
    #@8d
    .line 142
    move-object v3, p0

    #@8e
    .line 143
    invoke-direct/range {v2 .. v7}, Lax/bd/o5;-><init>(Lax/bd/p5;ZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    #@91
    .line 146
    invoke-virtual {v0, v2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    .line 148
    #@94
    .line 149
    :cond_7
    :goto_7
    iget-object v0, v1, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 150
    #@96
    .line 151
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 152
    .line 153
    #@99
    .line 154
    invoke-virtual {v0, p1, p2}, Lax/bd/q6;->q(Lax/xc/t1;Landroid/os/Bundle;)V

    .line 155
    .line 156
    #@9c
    .line 157
    return-void

    #@9d
    .line 158
    :goto_8
    :try_start_1
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 159
    #@9f
    .line 160
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 161
    .line 162
    #@a2
    .line 163
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 164
    #@a4
    .line 165
    const-string v3, "Throwable caught in onActivityCreated"

    .line 166
    #@a6
    .line 167
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
    .line 169
    #@a9
    .line 170
    goto :goto_7

    #@aa
    .line 171
    :goto_9
    iget-object v1, v1, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 172
    #@ac
    .line 173
    invoke-static {v1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 174
    .line 175
    #@af
    .line 176
    invoke-virtual {v1, p1, p2}, Lax/bd/q6;->q(Lax/xc/t1;Landroid/os/Bundle;)V

    .line 177
    .line 178
    #@b2
    .line 179
    throw v0
.end method

.method public final b(Lax/xc/t1;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p5;->q:Lax/bd/z5;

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
    iget-object v0, v0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v1, v0, Lax/bd/q6;->u0:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    monitor-enter v1

    #@e
    .line 15
    :try_start_0
    iget-object v2, v0, Lax/bd/q6;->p0:Lax/xc/t1;

    .line 16
    #@10
    .line 17
    invoke-static {v2, p1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    if-eqz v2, :cond_0

    .line 22
    #@16
    .line 23
    const/4 v2, 0x0

    #@17
    .line 24
    iput-object v2, v0, Lax/bd/q6;->p0:Lax/xc/t1;

    .line 25
    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :catchall_0
    move-exception p1

    #@1b
    .line 28
    goto :goto_1

    #@1c
    .line 29
    :cond_0
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@1d
    .line 30
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    check-cast v1, Lax/bd/d3;

    .line 33
    #@21
    .line 34
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 35
    #@23
    .line 36
    invoke-virtual {v1}, Lax/bd/l;->w()Z

    .line 37
    .line 38
    #@26
    .line 39
    move-result v1

    #@27
    .line 40
    if-nez v1, :cond_1

    .line 41
    #@29
    .line 42
    return-void

    #@2a
    .line 43
    :cond_1
    iget-object v0, v0, Lax/bd/q6;->o0:Lj$/util/concurrent/ConcurrentHashMap;

    .line 44
    #@2c
    .line 45
    iget p1, p1, Lax/xc/t1;->q:I

    .line 46
    #@2e
    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object p1

    #@32
    .line 51
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    return-void

    #@36
    .line 55
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@37
    .line 56
    throw p1
.end method

.method public final c(Lax/xc/t1;)V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p5;->q:Lax/bd/z5;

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
    iget-object v1, v0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v2, v1, Lax/bd/q6;->u0:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    monitor-enter v2

    #@e
    .line 15
    const/4 v3, 0x0

    #@f
    .line 16
    :try_start_0
    iput-boolean v3, v1, Lax/bd/q6;->t0:Z

    .line 17
    #@11
    .line 18
    const/4 v3, 0x1

    #@12
    .line 19
    iput-boolean v3, v1, Lax/bd/q6;->q0:Z

    .line 20
    #@14
    .line 21
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@15
    .line 22
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v2, Lax/bd/d3;

    .line 25
    #@19
    .line 26
    iget-object v3, v2, Lax/bd/d3;->t0:Lax/nc/c;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 32
    .line 33
    #@21
    .line 34
    move-result-wide v3

    #@22
    .line 35
    iget-object v5, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 36
    #@24
    .line 37
    invoke-virtual {v5}, Lax/bd/l;->w()Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result v5

    #@28
    .line 41
    const/4 v6, 0x0

    #@29
    .line 42
    if-nez v5, :cond_0

    .line 43
    #@2b
    .line 44
    iput-object v6, v1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 45
    #@2d
    .line 46
    iget-object p1, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 47
    #@2f
    .line 48
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 49
    .line 50
    #@32
    .line 51
    new-instance v2, Lax/bd/n6;

    .line 52
    #@34
    .line 53
    invoke-direct {v2, v1, v3, v4}, Lax/bd/n6;-><init>(Lax/bd/q6;J)V

    .line 54
    .line 55
    #@37
    .line 56
    invoke-virtual {p1, v2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 57
    .line 58
    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :cond_0
    invoke-virtual {v1, p1}, Lax/bd/q6;->n(Lax/xc/t1;)Lax/bd/j6;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p1

    #@3f
    .line 64
    iget-object v5, v1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 65
    #@41
    .line 66
    iput-object v5, v1, Lax/bd/q6;->Z:Lax/bd/j6;

    .line 67
    #@43
    .line 68
    iput-object v6, v1, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 69
    #@45
    .line 70
    iget-object v2, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 71
    #@47
    .line 72
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 73
    .line 74
    #@4a
    .line 75
    new-instance v5, Lax/bd/o6;

    .line 76
    #@4c
    .line 77
    invoke-direct {v5, v1, p1, v3, v4}, Lax/bd/o6;-><init>(Lax/bd/q6;Lax/bd/j6;J)V

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {v2, v5}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 81
    .line 82
    #@52
    .line 83
    :goto_0
    iget-object p1, v0, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 84
    #@54
    .line 85
    invoke-static {p1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 86
    .line 87
    #@57
    .line 88
    iget-object v0, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 89
    #@59
    .line 90
    check-cast v0, Lax/bd/d3;

    .line 91
    #@5b
    .line 92
    iget-object v1, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    #@60
    .line 97
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 98
    .line 99
    #@63
    .line 100
    move-result-wide v1

    #@64
    .line 101
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 102
    #@66
    .line 103
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 104
    .line 105
    #@69
    .line 106
    new-instance v3, Lax/bd/r7;

    .line 107
    #@6b
    .line 108
    invoke-direct {v3, p1, v1, v2}, Lax/bd/r7;-><init>(Lax/bd/x7;J)V

    .line 109
    .line 110
    #@6e
    .line 111
    invoke-virtual {v0, v3}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 112
    .line 113
    #@71
    .line 114
    return-void

    #@72
    .line 115
    :catchall_0
    move-exception p1

    #@73
    .line 116
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@74
    .line 117
    throw p1
.end method

.method public final d(Lax/xc/t1;)V
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p5;->q:Lax/bd/z5;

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
    iget-object v1, v0, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v2, Lax/bd/d3;

    .line 15
    #@f
    .line 16
    iget-object v3, v2, Lax/bd/d3;->t0:Lax/nc/c;

    .line 17
    #@11
    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    #@14
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    .line 23
    #@17
    .line 24
    move-result-wide v3

    #@18
    .line 25
    iget-object v2, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 26
    #@1a
    .line 27
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 28
    .line 29
    #@1d
    .line 30
    new-instance v5, Lax/bd/z4;

    .line 31
    #@1f
    .line 32
    invoke-direct {v5, v1, v3, v4}, Lax/bd/z4;-><init>(Lax/bd/x7;J)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v2, v5}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object v0, v0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 39
    #@27
    .line 40
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object v1, v0, Lax/bd/q6;->u0:Ljava/lang/Object;

    .line 44
    #@2c
    .line 45
    monitor-enter v1

    #@2d
    .line 46
    const/4 v2, 0x1

    #@2e
    .line 47
    :try_start_0
    iput-boolean v2, v0, Lax/bd/q6;->t0:Z

    .line 48
    #@30
    .line 49
    iget-object v2, v0, Lax/bd/q6;->p0:Lax/xc/t1;

    .line 50
    #@32
    .line 51
    invoke-static {p1, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v2

    #@36
    .line 55
    const/4 v3, 0x0

    #@37
    .line 56
    if-nez v2, :cond_0

    .line 57
    #@39
    .line 58
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@3a
    .line 59
    :try_start_1
    iput-object p1, v0, Lax/bd/q6;->p0:Lax/xc/t1;

    .line 60
    #@3c
    .line 61
    iput-boolean v3, v0, Lax/bd/q6;->q0:Z

    .line 62
    #@3e
    .line 63
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@3f
    .line 64
    :try_start_2
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 65
    #@41
    .line 66
    check-cast v2, Lax/bd/d3;

    .line 67
    #@43
    .line 68
    iget-object v4, v2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 69
    #@45
    .line 70
    invoke-virtual {v4}, Lax/bd/l;->w()Z

    .line 71
    .line 72
    #@48
    .line 73
    move-result v4

    #@49
    .line 74
    if-eqz v4, :cond_0

    .line 75
    #@4b
    .line 76
    const/4 v4, 0x0

    #@4c
    .line 77
    iput-object v4, v0, Lax/bd/q6;->r0:Lax/bd/j6;

    .line 78
    #@4e
    .line 79
    iget-object v2, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 80
    #@50
    .line 81
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 82
    .line 83
    #@53
    .line 84
    new-instance v4, Lax/bd/s4;

    .line 85
    #@55
    .line 86
    invoke-direct {v4, v0}, Lax/bd/s4;-><init>(Lax/bd/q6;)V

    .line 87
    .line 88
    #@58
    .line 89
    invoke-virtual {v2, v4}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    .line 91
    #@5b
    .line 92
    goto :goto_0

    #@5c
    .line 93
    :catchall_0
    move-exception p1

    #@5d
    .line 94
    goto :goto_1

    #@5e
    .line 95
    :catchall_1
    move-exception p1

    #@5f
    .line 96
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    #@60
    .line 97
    :try_start_4
    throw p1

    #@61
    .line 98
    :cond_0
    :goto_0
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@62
    .line 99
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 100
    #@64
    .line 101
    check-cast v1, Lax/bd/d3;

    .line 102
    #@66
    .line 103
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 104
    #@68
    .line 105
    invoke-virtual {v2}, Lax/bd/l;->w()Z

    .line 106
    .line 107
    #@6b
    .line 108
    move-result v2

    #@6c
    .line 109
    if-nez v2, :cond_1

    .line 110
    #@6e
    .line 111
    iget-object p1, v0, Lax/bd/q6;->r0:Lax/bd/j6;

    .line 112
    #@70
    .line 113
    iput-object p1, v0, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 114
    #@72
    .line 115
    iget-object p1, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 116
    #@74
    .line 117
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 118
    .line 119
    #@77
    .line 120
    new-instance v1, Lax/bd/m6;

    .line 121
    #@79
    .line 122
    invoke-direct {v1, v0}, Lax/bd/m6;-><init>(Lax/bd/q6;)V

    .line 123
    .line 124
    #@7c
    .line 125
    invoke-virtual {p1, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 126
    .line 127
    #@7f
    .line 128
    return-void

    #@80
    .line 129
    :cond_1
    invoke-virtual {v0, p1}, Lax/bd/q6;->n(Lax/xc/t1;)Lax/bd/j6;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v1

    #@84
    .line 133
    iget-object p1, p1, Lax/xc/t1;->X:Ljava/lang/String;

    .line 134
    #@86
    .line 135
    invoke-virtual {v0, p1, v1, v3}, Lax/bd/q6;->r(Ljava/lang/String;Lax/bd/j6;Z)V

    .line 136
    .line 137
    #@89
    .line 138
    iget-object p1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 139
    #@8b
    .line 140
    check-cast p1, Lax/bd/d3;

    .line 141
    #@8d
    .line 142
    iget-object p1, p1, Lax/bd/d3;->w0:Lax/bd/v0;

    .line 143
    #@8f
    .line 144
    invoke-static {p1}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 145
    .line 146
    #@92
    .line 147
    iget-object v0, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 148
    #@94
    .line 149
    check-cast v0, Lax/bd/d3;

    .line 150
    #@96
    .line 151
    iget-object v1, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 152
    #@98
    .line 153
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    #@9b
    .line 156
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 157
    .line 158
    #@9e
    .line 159
    move-result-wide v1

    #@9f
    .line 160
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 161
    #@a1
    .line 162
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 163
    .line 164
    #@a4
    .line 165
    new-instance v3, Lax/bd/u0;

    .line 166
    #@a6
    .line 167
    invoke-direct {v3, p1, v1, v2}, Lax/bd/u0;-><init>(Lax/bd/v0;J)V

    .line 168
    .line 169
    #@a9
    .line 170
    invoke-virtual {v0, v3}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 171
    .line 172
    #@ac
    .line 173
    return-void

    #@ad
    .line 174
    :goto_1
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@ae
    .line 175
    throw p1
.end method

.method public final e(Lax/xc/t1;Landroid/os/Bundle;)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p5;->q:Lax/bd/z5;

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
    iget-object v0, v0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v1, Lax/bd/d3;

    .line 15
    #@f
    .line 16
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 17
    #@11
    .line 18
    invoke-virtual {v1}, Lax/bd/l;->w()Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v1

    #@15
    .line 22
    if-nez v1, :cond_0

    .line 23
    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :cond_0
    if-eqz p2, :cond_1

    .line 26
    #@1a
    .line 27
    iget-object v0, v0, Lax/bd/q6;->o0:Lj$/util/concurrent/ConcurrentHashMap;

    .line 28
    #@1c
    .line 29
    iget p1, p1, Lax/xc/t1;->q:I

    .line 30
    #@1e
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p1

    #@22
    .line 35
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p1

    #@26
    .line 39
    check-cast p1, Lax/bd/j6;

    .line 40
    #@28
    .line 41
    if-eqz p1, :cond_1

    .line 42
    #@2a
    .line 43
    new-instance v0, Landroid/os/Bundle;

    .line 44
    #@2c
    .line 45
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    #@2f
    .line 48
    const-string v1, "id"

    .line 49
    #@31
    .line 50
    iget-wide v2, p1, Lax/bd/j6;->c:J

    .line 51
    #@33
    .line 52
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 53
    .line 54
    #@36
    .line 55
    const-string v1, "name"

    .line 56
    #@38
    .line 57
    iget-object v2, p1, Lax/bd/j6;->a:Ljava/lang/String;

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    const-string v1, "referrer_name"

    .line 63
    #@3f
    .line 64
    iget-object p1, p1, Lax/bd/j6;->b:Ljava/lang/String;

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    #@44
    .line 69
    const-string p1, "com.google.app_measurement.screen_service"

    .line 70
    #@46
    .line 71
    invoke-virtual {p2, p1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 72
    .line 73
    #@49
    .line 74
    :cond_1
    :goto_0
    return-void
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lax/xc/t1;->k(Landroid/app/Activity;)Lax/xc/t1;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    invoke-virtual {p0, p1, p2}, Lax/bd/p5;->a(Lax/xc/t1;Landroid/os/Bundle;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lax/xc/t1;->k(Landroid/app/Activity;)Lax/xc/t1;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    invoke-virtual {p0, p1}, Lax/bd/p5;->b(Lax/xc/t1;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lax/xc/t1;->k(Landroid/app/Activity;)Lax/xc/t1;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    invoke-virtual {p0, p1}, Lax/bd/p5;->c(Lax/xc/t1;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lax/xc/t1;->k(Landroid/app/Activity;)Lax/xc/t1;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    invoke-virtual {p0, p1}, Lax/bd/p5;->d(Lax/xc/t1;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lax/xc/t1;->k(Landroid/app/Activity;)Lax/xc/t1;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    invoke-virtual {p0, p1, p2}, Lax/bd/p5;->e(Lax/xc/t1;Landroid/os/Bundle;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    #@0
    .line 1
    return-void
.end method
