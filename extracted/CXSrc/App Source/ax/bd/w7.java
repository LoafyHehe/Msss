# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 0 annotations • max 12 registers

.class public final Lax/bd/w7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lax/bd/x7;


# direct methods
.method public constructor <init>(Lax/bd/x7;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/w7;->a:Lax/bd/x7;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w7;->a:Lax/bd/x7;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v1, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 11
    #@b
    .line 12
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v2, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 16
    #@10
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    #@13
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    #@16
    .line 23
    move-result-wide v2

    #@17
    .line 24
    invoke-virtual {v1, v2, v3}, Lax/bd/k2;->s(J)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v1

    #@1b
    .line 28
    if-eqz v1, :cond_0

    .line 29
    #@1d
    .line 30
    iget-object v1, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 31
    #@1f
    .line 32
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object v1, v1, Lax/bd/k2;->u0:Lax/bd/f2;

    .line 36
    #@24
    .line 37
    const/4 v2, 0x1

    #@25
    .line 38
    invoke-virtual {v1, v2}, Lax/bd/f2;->b(Z)V

    .line 39
    .line 40
    #@28
    .line 41
    new-instance v1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 42
    #@2a
    .line 43
    invoke-direct {v1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 44
    .line 45
    #@2d
    .line 46
    invoke-static {v1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 47
    .line 48
    #@30
    .line 49
    iget v1, v1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 50
    #@32
    .line 51
    const/16 v2, 0x64

    .line 52
    #@34
    .line 53
    if-ne v1, v2, :cond_0

    .line 54
    #@36
    .line 55
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 56
    #@38
    .line 57
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 58
    .line 59
    #@3b
    .line 60
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 61
    #@3d
    .line 62
    const-string v1, "Detected application was in foreground"

    .line 63
    #@3f
    .line 64
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 68
    .line 69
    #@45
    .line 70
    move-result-wide v0

    #@46
    .line 71
    invoke-virtual {p0, v0, v1}, Lax/bd/w7;->c(J)V

    .line 72
    .line 73
    #@49
    .line 74
    :cond_0
    return-void
.end method

.method public final b(J)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w7;->a:Lax/bd/x7;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/x7;->m()V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    check-cast v0, Lax/bd/d3;

    .line 12
    #@c
    .line 13
    iget-object v1, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 14
    #@e
    .line 15
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 16
    .line 17
    #@11
    .line 18
    invoke-virtual {v1, p1, p2}, Lax/bd/k2;->s(J)Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v2

    #@15
    .line 22
    if-eqz v2, :cond_0

    .line 23
    #@17
    .line 24
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object v2, v1, Lax/bd/k2;->u0:Lax/bd/f2;

    .line 28
    #@1c
    .line 29
    const/4 v3, 0x1

    #@1d
    .line 30
    invoke-virtual {v2, v3}, Lax/bd/f2;->b(Z)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {v0}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    invoke-virtual {v0}, Lax/bd/l1;->n()V

    .line 38
    .line 39
    #@27
    .line 40
    :cond_0
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object v0, v1, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0, p1, p2}, Lax/bd/h2;->b(J)V

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v0, v1, Lax/bd/k2;->u0:Lax/bd/f2;

    .line 49
    #@31
    .line 50
    invoke-virtual {v0}, Lax/bd/f2;->a()Z

    .line 51
    .line 52
    #@34
    .line 53
    move-result v0

    #@35
    .line 54
    if-eqz v0, :cond_1

    .line 55
    #@37
    .line 56
    invoke-virtual {p0, p1, p2}, Lax/bd/w7;->c(J)V

    .line 57
    .line 58
    #@3a
    .line 59
    :cond_1
    return-void
.end method

.method public final c(J)V
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w7;->a:Lax/bd/x7;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/bd/d3;->a()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v3

    #@d
    .line 14
    if-nez v3, :cond_0

    .line 15
    #@f
    .line 16
    goto/16 :goto_0

    .line 17
    #@11
    .line 18
    :cond_0
    iget-object v6, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 19
    #@13
    .line 20
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-object v3, v6, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 24
    #@18
    .line 25
    invoke-virtual {v3, p1, p2}, Lax/bd/h2;->b(J)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object v3, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    #@20
    .line 33
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 34
    .line 35
    #@23
    .line 36
    move-result-wide v3

    #@24
    .line 37
    iget-object v5, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 38
    #@26
    .line 39
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 40
    .line 41
    #@29
    .line 42
    iget-object v5, v5, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 43
    #@2b
    .line 44
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v3

    #@2f
    .line 48
    const-string v4, "Session started, time"

    .line 49
    #@31
    .line 50
    invoke-virtual {v5, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    const-wide/16 v3, 0x3e8

    .line 54
    #@36
    .line 55
    div-long v7, p1, v3

    .line 56
    #@38
    .line 57
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v3

    #@3c
    .line 61
    iget-object v0, v0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 62
    #@3e
    .line 63
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 64
    .line 65
    #@41
    .line 66
    const-string v4, "auto"

    .line 67
    #@43
    .line 68
    const-string v5, "_sid"

    .line 69
    #@45
    .line 70
    move-wide v1, p1

    #@46
    .line 71
    invoke-virtual/range {v0 .. v5}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    #@49
    .line 74
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v1, v6, Lax/bd/k2;->z0:Lax/bd/h2;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v1, v7, v8}, Lax/bd/h2;->b(J)V

    .line 80
    .line 81
    #@51
    .line 82
    iget-object v1, v6, Lax/bd/k2;->u0:Lax/bd/f2;

    .line 83
    #@53
    .line 84
    const/4 v2, 0x0

    #@54
    .line 85
    invoke-virtual {v1, v2}, Lax/bd/f2;->b(Z)V

    .line 86
    .line 87
    #@57
    .line 88
    new-instance v3, Landroid/os/Bundle;

    .line 89
    #@59
    .line 90
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 91
    .line 92
    #@5c
    .line 93
    const-string v1, "_sid"

    .line 94
    #@5e
    .line 95
    invoke-virtual {v3, v1, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 96
    .line 97
    #@61
    .line 98
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 99
    .line 100
    #@64
    .line 101
    const-string v4, "auto"

    .line 102
    #@66
    .line 103
    const-string v5, "_s"

    .line 104
    #@68
    .line 105
    move-wide v1, p1

    #@69
    .line 106
    invoke-virtual/range {v0 .. v5}, Lax/bd/z5;->q(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    #@6c
    .line 109
    iget-object v1, v6, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 110
    #@6e
    .line 111
    invoke-virtual {v1}, Lax/bd/j2;->a()Ljava/lang/String;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v1

    #@72
    .line 115
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    #@75
    .line 118
    move-result v2

    #@76
    .line 119
    if-nez v2, :cond_1

    .line 120
    #@78
    .line 121
    new-instance v3, Landroid/os/Bundle;

    .line 122
    #@7a
    .line 123
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 124
    .line 125
    #@7d
    .line 126
    const-string v2, "_ffr"

    .line 127
    #@7f
    .line 128
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    #@82
    .line 131
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 132
    .line 133
    #@85
    .line 134
    const-string v4, "auto"

    .line 135
    #@87
    .line 136
    const-string v5, "_ssr"

    .line 137
    #@89
    .line 138
    move-wide v1, p1

    #@8a
    .line 139
    invoke-virtual/range {v0 .. v5}, Lax/bd/z5;->q(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    #@8d
    .line 142
    :cond_1
    :goto_0
    return-void
.end method
