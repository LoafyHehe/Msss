# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 4 methods • 0 annotations • max 16 registers

.class public final Lax/bd/m7;
.super Lax/bd/n8;
.source "SourceFile"


# instance fields
.field public final Z:Ljava/util/HashMap;

.field public final n0:Lax/bd/h2;

.field public final o0:Lax/bd/h2;

.field public final p0:Lax/bd/h2;

.field public final q0:Lax/bd/h2;

.field public final r0:Lax/bd/h2;

.field public final s0:Lax/bd/h2;


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 4

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance p1, Ljava/util/HashMap;

    .line 5
    #@5
    .line 6
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/m7;->Z:Ljava/util/HashMap;

    .line 10
    #@a
    .line 11
    new-instance p1, Lax/bd/h2;

    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v0, Lax/bd/d3;

    .line 16
    #@10
    .line 17
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 18
    #@12
    .line 19
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 20
    .line 21
    #@15
    .line 22
    const-string v1, "last_delete_stale"

    .line 23
    #@17
    .line 24
    const-wide/16 v2, 0x0

    .line 25
    #@19
    .line 26
    invoke-direct {p1, v0, v1, v2, v3}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 27
    .line 28
    #@1c
    .line 29
    iput-object p1, p0, Lax/bd/m7;->n0:Lax/bd/h2;

    .line 30
    #@1e
    .line 31
    new-instance p1, Lax/bd/h2;

    .line 32
    #@20
    .line 33
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 34
    #@22
    .line 35
    check-cast v0, Lax/bd/d3;

    .line 36
    #@24
    .line 37
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 38
    #@26
    .line 39
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 40
    .line 41
    #@29
    .line 42
    const-string v1, "last_delete_stale_batch"

    .line 43
    #@2b
    .line 44
    invoke-direct {p1, v0, v1, v2, v3}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 45
    .line 46
    #@2e
    .line 47
    iput-object p1, p0, Lax/bd/m7;->o0:Lax/bd/h2;

    .line 48
    #@30
    .line 49
    new-instance p1, Lax/bd/h2;

    .line 50
    #@32
    .line 51
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 52
    #@34
    .line 53
    check-cast v0, Lax/bd/d3;

    .line 54
    #@36
    .line 55
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 56
    #@38
    .line 57
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 58
    .line 59
    #@3b
    .line 60
    const-string v1, "backoff"

    .line 61
    #@3d
    .line 62
    invoke-direct {p1, v0, v1, v2, v3}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 63
    .line 64
    #@40
    .line 65
    iput-object p1, p0, Lax/bd/m7;->p0:Lax/bd/h2;

    .line 66
    #@42
    .line 67
    new-instance p1, Lax/bd/h2;

    .line 68
    #@44
    .line 69
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 70
    #@46
    .line 71
    check-cast v0, Lax/bd/d3;

    .line 72
    #@48
    .line 73
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 74
    #@4a
    .line 75
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 76
    .line 77
    #@4d
    .line 78
    const-string v1, "last_upload"

    .line 79
    #@4f
    .line 80
    invoke-direct {p1, v0, v1, v2, v3}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 81
    .line 82
    #@52
    .line 83
    iput-object p1, p0, Lax/bd/m7;->q0:Lax/bd/h2;

    .line 84
    #@54
    .line 85
    new-instance p1, Lax/bd/h2;

    .line 86
    #@56
    .line 87
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 88
    #@58
    .line 89
    check-cast v0, Lax/bd/d3;

    .line 90
    #@5a
    .line 91
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 92
    #@5c
    .line 93
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 94
    .line 95
    #@5f
    .line 96
    const-string v1, "last_upload_attempt"

    .line 97
    #@61
    .line 98
    invoke-direct {p1, v0, v1, v2, v3}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 99
    .line 100
    #@64
    .line 101
    iput-object p1, p0, Lax/bd/m7;->r0:Lax/bd/h2;

    .line 102
    #@66
    .line 103
    new-instance p1, Lax/bd/h2;

    .line 104
    #@68
    .line 105
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 106
    #@6a
    .line 107
    check-cast v0, Lax/bd/d3;

    .line 108
    #@6c
    .line 109
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 110
    #@6e
    .line 111
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 112
    .line 113
    #@71
    .line 114
    const-string v1, "midnight_offset"

    .line 115
    #@73
    .line 116
    invoke-direct {p1, v0, v1, v2, v3}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 117
    .line 118
    #@76
    .line 119
    iput-object p1, p0, Lax/bd/m7;->s0:Lax/bd/h2;

    .line 120
    #@78
    .line 121
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final m(Ljava/lang/String;)Landroid/util/Pair;
    .locals 14
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    #@0
    .line 1
    const-string v0, ""

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v1, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v2, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 11
    #@b
    .line 12
    iget-object v3, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 13
    #@d
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide v4

    #@14
    .line 21
    iget-object v2, p0, Lax/bd/m7;->Z:Ljava/util/HashMap;

    .line 22
    #@16
    .line 23
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v6

    #@1a
    .line 27
    check-cast v6, Lax/bd/l7;

    .line 28
    #@1c
    .line 29
    if-eqz v6, :cond_1

    .line 30
    #@1e
    .line 31
    iget-wide v7, v6, Lax/bd/l7;->c:J

    .line 32
    #@20
    .line 33
    cmp-long v9, v4, v7

    .line 34
    #@22
    .line 35
    if-ltz v9, :cond_0

    .line 36
    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :cond_0
    iget-object p1, v6, Lax/bd/l7;->a:Ljava/lang/String;

    .line 39
    #@27
    .line 40
    iget-boolean v0, v6, Lax/bd/l7;->b:Z

    .line 41
    #@29
    .line 42
    new-instance v1, Landroid/util/Pair;

    .line 43
    #@2b
    .line 44
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v0

    #@2f
    .line 48
    invoke-direct {v1, p1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    #@32
    .line 51
    return-object v1

    #@33
    .line 52
    :cond_1
    :goto_0
    sget-object v7, Lax/bd/a1;->b:Lax/bd/z0;

    .line 53
    #@35
    .line 54
    invoke-virtual {v3, p1, v7}, Lax/bd/l;->p(Ljava/lang/String;Lax/bd/z0;)J

    .line 55
    .line 56
    #@38
    .line 57
    move-result-wide v7

    #@39
    .line 58
    add-long/2addr v7, v4

    #@3a
    .line 59
    :try_start_0
    iget-object v9, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 60
    #@3c
    .line 61
    invoke-static {v9}, Lax/ac/a;->a(Landroid/content/Context;)Lax/ac/a$a;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v3
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    #@40
    .line 65
    goto :goto_1

    #@41
    .line 66
    :catch_0
    move-exception v3

    #@42
    .line 67
    goto :goto_2

    #@43
    .line 68
    :catch_1
    nop

    #@44
    .line 69
    const/4 v9, 0x0

    #@45
    .line 70
    if-eqz v6, :cond_2

    .line 71
    #@47
    .line 72
    :try_start_1
    iget-wide v10, v6, Lax/bd/l7;->c:J

    .line 73
    #@49
    .line 74
    sget-object v12, Lax/bd/a1;->c:Lax/bd/z0;

    .line 75
    #@4b
    .line 76
    invoke-virtual {v3, p1, v12}, Lax/bd/l;->p(Ljava/lang/String;Lax/bd/z0;)J

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-wide v12

    #@4f
    .line 80
    add-long/2addr v10, v12

    #@50
    .line 81
    cmp-long v3, v4, v10

    .line 82
    #@52
    .line 83
    if-gez v3, :cond_2

    .line 84
    #@54
    .line 85
    new-instance v3, Landroid/util/Pair;

    .line 86
    #@56
    .line 87
    iget-object v4, v6, Lax/bd/l7;->a:Ljava/lang/String;

    .line 88
    #@58
    .line 89
    iget-boolean v5, v6, Lax/bd/l7;->b:Z

    .line 90
    #@5a
    .line 91
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v5

    #@5e
    .line 95
    invoke-direct {v3, v4, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    #@61
    .line 98
    return-object v3

    #@62
    .line 99
    :cond_2
    move-object v3, v9

    #@63
    .line 100
    :goto_1
    if-nez v3, :cond_3

    .line 101
    #@65
    .line 102
    new-instance v3, Landroid/util/Pair;

    .line 103
    #@67
    .line 104
    const-string v4, "00000000-0000-0000-0000-000000000000"

    .line 105
    #@69
    .line 106
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 107
    #@6b
    .line 108
    invoke-direct {v3, v4, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    .line 110
    #@6e
    .line 111
    return-object v3

    #@6f
    .line 112
    :cond_3
    iget-object v4, v3, Lax/ac/a$a;->a:Ljava/lang/String;

    .line 113
    #@71
    .line 114
    if-eqz v4, :cond_4

    .line 115
    #@73
    .line 116
    new-instance v5, Lax/bd/l7;

    .line 117
    #@75
    .line 118
    iget-boolean v3, v3, Lax/ac/a$a;->b:Z

    .line 119
    #@77
    .line 120
    invoke-direct {v5, v4, v7, v8, v3}, Lax/bd/l7;-><init>(Ljava/lang/String;JZ)V

    .line 121
    .line 122
    #@7a
    .line 123
    goto :goto_3

    #@7b
    .line 124
    :cond_4
    new-instance v5, Lax/bd/l7;

    .line 125
    #@7d
    .line 126
    iget-boolean v3, v3, Lax/ac/a$a;->b:Z

    .line 127
    #@7f
    .line 128
    invoke-direct {v5, v0, v7, v8, v3}, Lax/bd/l7;-><init>(Ljava/lang/String;JZ)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 129
    .line 130
    #@82
    .line 131
    goto :goto_3

    #@83
    .line 132
    :goto_2
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 133
    #@85
    .line 134
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 135
    .line 136
    #@88
    .line 137
    iget-object v1, v1, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 138
    #@8a
    .line 139
    const-string v4, "Unable to get advertising id"

    .line 140
    #@8c
    .line 141
    invoke-virtual {v1, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    #@8f
    .line 144
    new-instance v5, Lax/bd/l7;

    .line 145
    #@91
    .line 146
    const/4 v1, 0x0

    #@92
    .line 147
    invoke-direct {v5, v0, v7, v8, v1}, Lax/bd/l7;-><init>(Ljava/lang/String;JZ)V

    .line 148
    .line 149
    #@95
    .line 150
    :goto_3
    invoke-virtual {v2, p1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    #@98
    .line 153
    new-instance p1, Landroid/util/Pair;

    .line 154
    #@9a
    .line 155
    iget-boolean v0, v5, Lax/bd/l7;->b:Z

    .line 156
    #@9c
    .line 157
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 158
    .line 159
    #@9f
    .line 160
    move-result-object v0

    #@a0
    .line 161
    iget-object v1, v5, Lax/bd/l7;->a:Ljava/lang/String;

    .line 162
    #@a2
    .line 163
    invoke-direct {p1, v1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    #@a5
    .line 166
    return-object p1
.end method

.method public final n(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    #@5
    .line 6
    invoke-virtual {p0, p1}, Lax/bd/m7;->m(Ljava/lang/String;)Landroid/util/Pair;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    const-string p1, "00000000-0000-0000-0000-000000000000"

    .line 16
    #@10
    .line 17
    :goto_0
    invoke-static {}, Lax/bd/j9;->z()Ljava/security/MessageDigest;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p2

    #@14
    .line 21
    if-nez p2, :cond_1

    .line 22
    #@16
    .line 23
    const/4 p1, 0x0

    #@17
    .line 24
    return-object p1

    #@18
    .line 25
    :cond_1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 26
    #@1a
    .line 27
    new-instance v1, Ljava/math/BigInteger;

    .line 28
    #@1c
    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p1

    #@20
    .line 33
    invoke-virtual {p2, p1}, Ljava/security/MessageDigest;->digest([B)[B

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    const/4 p2, 0x1

    #@25
    .line 38
    invoke-direct {v1, p2, p1}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 39
    .line 40
    #@28
    .line 41
    new-array p1, p2, [Ljava/lang/Object;

    .line 42
    #@2a
    .line 43
    const/4 p2, 0x0

    #@2b
    .line 44
    aput-object v1, p1, p2

    .line 45
    #@2d
    .line 46
    const-string p2, "%032X"

    .line 47
    #@2f
    .line 48
    invoke-static {v0, p2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p1

    #@33
    .line 52
    return-object p1
.end method
