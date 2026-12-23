# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 10 registers

.class public final Lax/bd/g6;
.super Lax/bd/d1;
.source "SourceFile"


# instance fields
.field public Y:Landroid/app/job/JobScheduler;


# virtual methods
.method public final l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public final m(J)V
    .locals 7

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
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 9
    .line 10
    #@a
    .line 11
    iget-object v1, p0, Lax/bd/g6;->Y:Landroid/app/job/JobScheduler;

    .line 12
    #@c
    .line 13
    const-string v2, "measurement-client"

    .line 14
    #@e
    .line 15
    if-eqz v1, :cond_1

    .line 16
    #@10
    .line 17
    iget-object v3, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 18
    #@12
    .line 19
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v3

    #@16
    .line 23
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v3

    #@1a
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v3

    #@1e
    .line 31
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result v3

    #@22
    .line 35
    invoke-virtual {v1, v3}, Landroid/app/job/JobScheduler;->getPendingJob(I)Landroid/app/job/JobInfo;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v1

    #@26
    .line 39
    if-nez v1, :cond_0

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_0
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 43
    #@2b
    .line 44
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 45
    .line 46
    #@2e
    .line 47
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 48
    #@30
    .line 49
    const-string p2, "[sgtm] There\'s an existing pending job, skip this schedule."

    .line 50
    #@32
    .line 51
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 52
    .line 53
    #@35
    .line 54
    return-void

    #@36
    .line 55
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lax/bd/g6;->n()I

    .line 56
    .line 57
    #@39
    .line 58
    move-result v1

    #@3a
    .line 59
    const/4 v3, 0x2

    #@3b
    .line 60
    if-ne v1, v3, :cond_3

    .line 61
    #@3d
    .line 62
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 63
    #@3f
    .line 64
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 65
    .line 66
    #@42
    .line 67
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 68
    #@44
    .line 69
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v3

    #@48
    .line 73
    const-string v4, "[sgtm] Scheduling Scion upload, millis"

    .line 74
    #@4a
    .line 75
    invoke-virtual {v1, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    #@4d
    .line 78
    new-instance v1, Landroid/os/PersistableBundle;

    .line 79
    #@4f
    .line 80
    invoke-direct {v1}, Landroid/os/PersistableBundle;-><init>()V

    .line 81
    .line 82
    #@52
    .line 83
    const-string v3, "action"

    .line 84
    #@54
    .line 85
    const-string v4, "com.google.android.gms.measurement.SCION_UPLOAD"

    .line 86
    #@56
    .line 87
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    #@59
    .line 90
    new-instance v3, Landroid/app/job/JobInfo$Builder;

    .line 91
    #@5b
    .line 92
    iget-object v4, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v4

    #@61
    .line 98
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v4

    #@65
    .line 102
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v2

    #@69
    .line 106
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 107
    .line 108
    #@6c
    .line 109
    move-result v2

    #@6d
    .line 110
    new-instance v4, Landroid/content/ComponentName;

    .line 111
    #@6f
    .line 112
    iget-object v5, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 113
    #@71
    .line 114
    const-string v6, "com.google.android.gms.measurement.AppMeasurementJobService"

    .line 115
    #@73
    .line 116
    invoke-direct {v4, v5, v6}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 117
    .line 118
    #@76
    .line 119
    invoke-direct {v3, v2, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 120
    .line 121
    #@79
    .line 122
    const/4 v2, 0x1

    #@7a
    .line 123
    invoke-virtual {v3, v2}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v3

    #@7e
    .line 127
    invoke-virtual {v3, p1, p2}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object v3

    #@82
    .line 131
    add-long/2addr p1, p1

    #@83
    .line 132
    invoke-virtual {v3, p1, p2}, Landroid/app/job/JobInfo$Builder;->setOverrideDeadline(J)Landroid/app/job/JobInfo$Builder;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object p1

    #@87
    .line 136
    invoke-virtual {p1, v1}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-object p1

    #@8b
    .line 140
    invoke-virtual {p1}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-object p1

    #@8f
    .line 144
    iget-object p2, p0, Lax/bd/g6;->Y:Landroid/app/job/JobScheduler;

    .line 145
    #@91
    .line 146
    invoke-static {p2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 147
    .line 148
    #@94
    .line 149
    invoke-virtual {p2, p1}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 150
    .line 151
    #@97
    .line 152
    move-result p1

    #@98
    .line 153
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 154
    #@9a
    .line 155
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 156
    .line 157
    #@9d
    .line 158
    iget-object p2, p2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 159
    #@9f
    .line 160
    if-ne p1, v2, :cond_2

    .line 161
    #@a1
    .line 162
    const-string p1, "SUCCESS"

    .line 163
    #@a3
    .line 164
    goto :goto_1

    #@a4
    .line 165
    :cond_2
    const-string p1, "FAILURE"

    .line 166
    #@a6
    .line 167
    :goto_1
    const-string v0, "[sgtm] Scion upload job scheduled with result"

    .line 168
    #@a8
    .line 169
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    #@ab
    .line 172
    return-void

    #@ac
    .line 173
    :cond_3
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 174
    #@ae
    .line 175
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 176
    .line 177
    #@b1
    .line 178
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 179
    #@b3
    .line 180
    invoke-static {v1}, Lax/f4/c;->u(I)Ljava/lang/String;

    .line 181
    .line 182
    #@b6
    .line 183
    move-result-object p2

    #@b7
    .line 184
    const-string v0, "[sgtm] Not eligible for Scion upload"

    .line 185
    #@b9
    .line 186
    invoke-virtual {p1, p2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    #@bc
    .line 189
    return-void
.end method

.method public final n()I
    .locals 6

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
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 9
    .line 10
    #@a
    .line 11
    iget-object v1, p0, Lax/bd/g6;->Y:Landroid/app/job/JobScheduler;

    .line 12
    #@c
    .line 13
    if-eqz v1, :cond_6

    .line 14
    #@e
    .line 15
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 16
    #@10
    .line 17
    const-string v2, "google_analytics_sgtm_upload_enabled"

    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v2}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v1

    #@16
    .line 23
    if-nez v1, :cond_0

    .line 24
    #@18
    .line 25
    const/4 v1, 0x0

    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v1

    #@1e
    .line 31
    :goto_0
    if-eqz v1, :cond_5

    .line 32
    #@20
    .line 33
    invoke-virtual {v0}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v1

    #@24
    .line 37
    iget-wide v1, v1, Lax/bd/l1;->s0:J

    .line 38
    #@26
    .line 39
    const-wide/32 v3, 0x1d0d8

    .line 40
    .line 41
    #@29
    .line 42
    cmp-long v5, v1, v3

    .line 43
    #@2b
    .line 44
    if-ltz v5, :cond_4

    .line 45
    #@2d
    .line 46
    iget-object v1, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 47
    #@2f
    .line 48
    const-string v2, "com.google.android.gms.measurement.AppMeasurementJobService"

    .line 49
    #@31
    .line 50
    invoke-static {v1, v2}, Lax/bd/j9;->C(Landroid/content/Context;Ljava/lang/String;)Z

    .line 51
    .line 52
    #@34
    .line 53
    move-result v1

    #@35
    .line 54
    if-nez v1, :cond_1

    .line 55
    #@37
    .line 56
    const/4 v0, 0x3

    #@38
    .line 57
    return v0

    #@39
    .line 58
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 59
    #@3b
    .line 60
    const/16 v2, 0x18

    .line 61
    #@3d
    .line 62
    if-lt v1, v2, :cond_3

    .line 63
    #@3f
    .line 64
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v0

    #@43
    .line 68
    invoke-virtual {v0}, Lax/bd/k7;->p()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v0

    #@47
    .line 72
    if-nez v0, :cond_2

    .line 73
    #@49
    .line 74
    const/4 v0, 0x5

    #@4a
    .line 75
    return v0

    #@4b
    .line 76
    :cond_2
    const/4 v0, 0x2

    #@4c
    .line 77
    return v0

    #@4d
    .line 78
    :cond_3
    const/4 v0, 0x4

    #@4e
    .line 79
    return v0

    #@4f
    .line 80
    :cond_4
    const/4 v0, 0x6

    #@50
    .line 81
    return v0

    #@51
    .line 82
    :cond_5
    const/16 v0, 0x8

    .line 83
    #@53
    .line 84
    return v0

    #@54
    .line 85
    :cond_6
    const/4 v0, 0x7

    #@55
    .line 86
    return v0
.end method
