# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 24 fields • 10 methods • 0 annotations • max 8 registers

.class public final Lax/bd/k2;
.super Lax/bd/g4;
.source "SourceFile"


# static fields
.field public static final I0:Landroid/util/Pair;


# instance fields
.field public A0:Z

.field public final B0:Lax/bd/f2;

.field public final C0:Lax/bd/f2;

.field public final D0:Lax/bd/h2;

.field public final E0:Lax/bd/j2;

.field public final F0:Lax/bd/j2;

.field public final G0:Lax/bd/h2;

.field public final H0:Lax/bd/g2;

.field public Y:Landroid/content/SharedPreferences;

.field public Z:Landroid/content/SharedPreferences;

.field public n0:Lax/bd/i2;

.field public final o0:Lax/bd/h2;

.field public final p0:Lax/bd/j2;

.field public q0:Ljava/lang/String;

.field public r0:Z

.field public s0:J

.field public final t0:Lax/bd/h2;

.field public final u0:Lax/bd/f2;

.field public final v0:Lax/bd/j2;

.field public final w0:Lax/bd/g2;

.field public final x0:Lax/bd/f2;

.field public final y0:Lax/bd/h2;

.field public final z0:Lax/bd/h2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    new-instance v0, Landroid/util/Pair;

    .line 2
    #@2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    #@4
    .line 5
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    const-string v2, ""

    .line 10
    #@a
    .line 11
    invoke-direct {v0, v2, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    #@d
    .line 14
    sput-object v0, Lax/bd/k2;->I0:Landroid/util/Pair;

    .line 15
    #@f
    .line 16
    return-void
.end method

.method public constructor <init>(Lax/bd/d3;)V
    .locals 4

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/g4;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance p1, Lax/bd/h2;

    .line 5
    #@5
    .line 6
    const-wide/32 v0, 0x1b7740

    .line 7
    .line 8
    #@8
    .line 9
    const-string v2, "session_timeout"

    .line 10
    #@a
    .line 11
    invoke-direct {p1, p0, v2, v0, v1}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 12
    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/k2;->t0:Lax/bd/h2;

    .line 15
    #@f
    .line 16
    new-instance p1, Lax/bd/f2;

    .line 17
    #@11
    .line 18
    const/4 v0, 0x1

    #@12
    .line 19
    const-string v1, "start_new_session"

    .line 20
    #@14
    .line 21
    invoke-direct {p1, p0, v1, v0}, Lax/bd/f2;-><init>(Lax/bd/k2;Ljava/lang/String;Z)V

    .line 22
    .line 23
    #@17
    .line 24
    iput-object p1, p0, Lax/bd/k2;->u0:Lax/bd/f2;

    .line 25
    #@19
    .line 26
    new-instance p1, Lax/bd/h2;

    .line 27
    #@1b
    .line 28
    const-string v0, "last_pause_time"

    .line 29
    #@1d
    .line 30
    const-wide/16 v1, 0x0

    .line 31
    #@1f
    .line 32
    invoke-direct {p1, p0, v0, v1, v2}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 33
    .line 34
    #@22
    .line 35
    iput-object p1, p0, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 36
    #@24
    .line 37
    new-instance p1, Lax/bd/h2;

    .line 38
    #@26
    .line 39
    const-string v0, "session_id"

    .line 40
    #@28
    .line 41
    invoke-direct {p1, p0, v0, v1, v2}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 42
    .line 43
    #@2b
    .line 44
    iput-object p1, p0, Lax/bd/k2;->z0:Lax/bd/h2;

    .line 45
    #@2d
    .line 46
    new-instance p1, Lax/bd/j2;

    .line 47
    #@2f
    .line 48
    const-string v0, "non_personalized_ads"

    .line 49
    #@31
    .line 50
    invoke-direct {p1, p0, v0}, Lax/bd/j2;-><init>(Lax/bd/k2;Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    iput-object p1, p0, Lax/bd/k2;->v0:Lax/bd/j2;

    .line 54
    #@36
    .line 55
    new-instance p1, Lax/bd/g2;

    .line 56
    #@38
    .line 57
    const-string v0, "last_received_uri_timestamps_by_source"

    .line 58
    #@3a
    .line 59
    invoke-direct {p1, p0, v0}, Lax/bd/g2;-><init>(Lax/bd/k2;Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    iput-object p1, p0, Lax/bd/k2;->w0:Lax/bd/g2;

    .line 63
    #@3f
    .line 64
    new-instance p1, Lax/bd/f2;

    .line 65
    #@41
    .line 66
    const-string v0, "allow_remote_dynamite"

    .line 67
    #@43
    .line 68
    const/4 v3, 0x0

    #@44
    .line 69
    invoke-direct {p1, p0, v0, v3}, Lax/bd/f2;-><init>(Lax/bd/k2;Ljava/lang/String;Z)V

    .line 70
    .line 71
    #@47
    .line 72
    iput-object p1, p0, Lax/bd/k2;->x0:Lax/bd/f2;

    .line 73
    #@49
    .line 74
    new-instance p1, Lax/bd/h2;

    .line 75
    #@4b
    .line 76
    const-string v0, "first_open_time"

    .line 77
    #@4d
    .line 78
    invoke-direct {p1, p0, v0, v1, v2}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 79
    .line 80
    #@50
    .line 81
    iput-object p1, p0, Lax/bd/k2;->o0:Lax/bd/h2;

    .line 82
    #@52
    .line 83
    const-string p1, "app_install_time"

    .line 84
    #@54
    .line 85
    new-instance v0, Lax/bd/h2;

    .line 86
    #@56
    .line 87
    invoke-direct {v0, p0, p1, v1, v2}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 88
    .line 89
    #@59
    .line 90
    new-instance p1, Lax/bd/j2;

    .line 91
    #@5b
    .line 92
    const-string v0, "app_instance_id"

    .line 93
    #@5d
    .line 94
    invoke-direct {p1, p0, v0}, Lax/bd/j2;-><init>(Lax/bd/k2;Ljava/lang/String;)V

    .line 95
    .line 96
    #@60
    .line 97
    iput-object p1, p0, Lax/bd/k2;->p0:Lax/bd/j2;

    .line 98
    #@62
    .line 99
    new-instance p1, Lax/bd/f2;

    .line 100
    #@64
    .line 101
    const-string v0, "app_backgrounded"

    .line 102
    #@66
    .line 103
    invoke-direct {p1, p0, v0, v3}, Lax/bd/f2;-><init>(Lax/bd/k2;Ljava/lang/String;Z)V

    .line 104
    .line 105
    #@69
    .line 106
    iput-object p1, p0, Lax/bd/k2;->B0:Lax/bd/f2;

    .line 107
    #@6b
    .line 108
    new-instance p1, Lax/bd/f2;

    .line 109
    #@6d
    .line 110
    const-string v0, "deep_link_retrieval_complete"

    .line 111
    #@6f
    .line 112
    invoke-direct {p1, p0, v0, v3}, Lax/bd/f2;-><init>(Lax/bd/k2;Ljava/lang/String;Z)V

    .line 113
    .line 114
    #@72
    .line 115
    iput-object p1, p0, Lax/bd/k2;->C0:Lax/bd/f2;

    .line 116
    #@74
    .line 117
    new-instance p1, Lax/bd/h2;

    .line 118
    #@76
    .line 119
    const-string v0, "deep_link_retrieval_attempts"

    .line 120
    #@78
    .line 121
    invoke-direct {p1, p0, v0, v1, v2}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 122
    .line 123
    #@7b
    .line 124
    iput-object p1, p0, Lax/bd/k2;->D0:Lax/bd/h2;

    .line 125
    #@7d
    .line 126
    new-instance p1, Lax/bd/j2;

    .line 127
    #@7f
    .line 128
    const-string v0, "firebase_feature_rollouts"

    .line 129
    #@81
    .line 130
    invoke-direct {p1, p0, v0}, Lax/bd/j2;-><init>(Lax/bd/k2;Ljava/lang/String;)V

    .line 131
    .line 132
    #@84
    .line 133
    iput-object p1, p0, Lax/bd/k2;->E0:Lax/bd/j2;

    .line 134
    #@86
    .line 135
    new-instance p1, Lax/bd/j2;

    .line 136
    #@88
    .line 137
    const-string v0, "deferred_attribution_cache"

    .line 138
    #@8a
    .line 139
    invoke-direct {p1, p0, v0}, Lax/bd/j2;-><init>(Lax/bd/k2;Ljava/lang/String;)V

    .line 140
    .line 141
    #@8d
    .line 142
    iput-object p1, p0, Lax/bd/k2;->F0:Lax/bd/j2;

    .line 143
    #@8f
    .line 144
    new-instance p1, Lax/bd/h2;

    .line 145
    #@91
    .line 146
    const-string v0, "deferred_attribution_cache_timestamp"

    .line 147
    #@93
    .line 148
    invoke-direct {p1, p0, v0, v1, v2}, Lax/bd/h2;-><init>(Lax/bd/k2;Ljava/lang/String;J)V

    .line 149
    .line 150
    #@96
    .line 151
    iput-object p1, p0, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 152
    #@98
    .line 153
    new-instance p1, Lax/bd/g2;

    .line 154
    #@9a
    .line 155
    const-string v0, "default_event_parameters"

    .line 156
    #@9c
    .line 157
    invoke-direct {p1, p0, v0}, Lax/bd/g2;-><init>(Lax/bd/k2;Ljava/lang/String;)V

    .line 158
    .line 159
    #@9f
    .line 160
    iput-object p1, p0, Lax/bd/k2;->H0:Lax/bd/g2;

    .line 161
    #@a1
    .line 162
    return-void
.end method


# virtual methods
.method public final j()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public final m()Landroid/content/SharedPreferences;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/g4;->k()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/k2;->Y:Landroid/content/SharedPreferences;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v0, p0, Lax/bd/k2;->Y:Landroid/content/SharedPreferences;

    .line 13
    #@d
    .line 14
    return-object v0
.end method

.method public final n()Landroid/content/SharedPreferences;
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/g4;->k()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/k2;->Z:Landroid/content/SharedPreferences;

    .line 8
    #@8
    .line 9
    if-nez v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast v0, Lax/bd/d3;

    .line 14
    #@e
    .line 15
    iget-object v1, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1

    #@18
    .line 25
    iget-object v2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 26
    #@1a
    .line 27
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 28
    .line 29
    #@1d
    .line 30
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 31
    #@1f
    .line 32
    const-string v3, "_preferences"

    .line 33
    #@21
    .line 34
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v1

    #@25
    .line 38
    const-string v3, "Default prefs file"

    .line 39
    #@27
    .line 40
    invoke-virtual {v2, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 44
    #@2c
    .line 45
    const/4 v2, 0x0

    #@2d
    .line 46
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v0

    #@31
    .line 50
    iput-object v0, p0, Lax/bd/k2;->Z:Landroid/content/SharedPreferences;

    .line 51
    #@33
    .line 52
    :cond_0
    return-object v0
.end method

.method public final o()Landroid/util/SparseArray;
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/k2;->w0:Lax/bd/g2;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/g2;->a()Landroid/os/Bundle;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    const-string v1, "uriSources"

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    const-string v2, "uriTimestamps"

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getLongArray(Ljava/lang/String;)[J

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    if-eqz v1, :cond_3

    .line 20
    #@14
    .line 21
    if-nez v0, :cond_0

    .line 22
    #@16
    .line 23
    goto :goto_1

    #@17
    .line 24
    :cond_0
    array-length v2, v0

    #@18
    .line 25
    array-length v3, v1

    #@19
    .line 26
    if-eq v3, v2, :cond_1

    .line 27
    #@1b
    .line 28
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    check-cast v0, Lax/bd/d3;

    .line 31
    #@1f
    .line 32
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 33
    #@21
    .line 34
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 35
    .line 36
    #@24
    .line 37
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 38
    #@26
    .line 39
    const-string v1, "Trigger URI source and timestamp array lengths do not match"

    .line 40
    #@28
    .line 41
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 42
    .line 43
    #@2b
    .line 44
    new-instance v0, Landroid/util/SparseArray;

    .line 45
    #@2d
    .line 46
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 47
    .line 48
    #@30
    .line 49
    return-object v0

    #@31
    .line 50
    :cond_1
    new-instance v2, Landroid/util/SparseArray;

    .line 51
    #@33
    .line 52
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 53
    .line 54
    #@36
    .line 55
    const/4 v3, 0x0

    #@37
    .line 56
    :goto_0
    array-length v4, v1

    #@38
    .line 57
    if-ge v3, v4, :cond_2

    .line 58
    #@3a
    .line 59
    aget v4, v1, v3

    .line 60
    #@3c
    .line 61
    aget-wide v5, v0, v3

    .line 62
    #@3e
    .line 63
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v5

    #@42
    .line 67
    invoke-virtual {v2, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 68
    .line 69
    #@45
    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_2
    return-object v2

    #@49
    .line 74
    :cond_3
    :goto_1
    new-instance v0, Landroid/util/SparseArray;

    .line 75
    #@4b
    .line 76
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 77
    .line 78
    #@4e
    .line 79
    return-object v0
.end method

.method public final p()Lax/bd/l4;
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    const-string v1, "consent_settings"

    .line 9
    #@9
    .line 10
    const-string v2, "G1"

    .line 11
    #@b
    .line 12
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    invoke-virtual {p0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    const-string v2, "consent_source"

    .line 21
    #@15
    .line 22
    const/16 v3, 0x64

    .line 23
    #@17
    .line 24
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v1

    #@1b
    .line 28
    invoke-static {v1, v0}, Lax/bd/l4;->c(ILjava/lang/String;)Lax/bd/l4;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v0

    #@1f
    .line 32
    return-object v0
.end method

.method public final q(Lax/bd/y7;)Z
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    const-string v1, ""

    .line 9
    #@9
    .line 10
    const-string v2, "stored_tcf_param"

    .line 11
    #@b
    .line 12
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    invoke-virtual {p1}, Lax/bd/y7;->a()Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p1

    #@13
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v0

    #@17
    .line 24
    if-nez v0, :cond_0

    .line 25
    #@19
    .line 26
    invoke-virtual {p0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v0

    #@1d
    .line 30
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v0

    #@21
    .line 34
    invoke-interface {v0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 35
    .line 36
    #@24
    .line 37
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 38
    .line 39
    #@27
    .line 40
    const/4 p1, 0x1

    #@28
    .line 41
    return p1

    #@29
    .line 42
    :cond_0
    const/4 p1, 0x0

    #@2a
    .line 43
    return p1
.end method

.method public final r(Z)V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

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
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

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
    const-string v1, "App measurement setting deferred collection"

    .line 16
    #@10
    .line 17
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v2

    #@14
    .line 21
    invoke-virtual {v0, v2, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {p0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v0

    #@1b
    .line 28
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v0

    #@1f
    .line 32
    const-string v1, "deferred_analytics_collection"

    .line 33
    #@21
    .line 34
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 35
    .line 36
    #@24
    .line 37
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method

.method public final s(J)Z
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/k2;->t0:Lax/bd/h2;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/h2;->a()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    sub-long/2addr p1, v0

    #@7
    .line 8
    iget-object v0, p0, Lax/bd/k2;->y0:Lax/bd/h2;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/bd/h2;->a()J

    .line 11
    .line 12
    #@c
    .line 13
    move-result-wide v0

    #@d
    .line 14
    cmp-long v2, p1, v0

    .line 15
    #@f
    .line 16
    if-lez v2, :cond_0

    .line 17
    #@11
    .line 18
    const/4 p1, 0x1

    #@12
    .line 19
    return p1

    #@13
    .line 20
    :cond_0
    const/4 p1, 0x0

    #@14
    .line 21
    return p1
.end method
