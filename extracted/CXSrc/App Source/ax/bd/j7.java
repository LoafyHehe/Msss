# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 7 methods • 0 annotations • max 11 registers

.class public final Lax/bd/j7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;
.implements Lax/ic/b$a;
.implements Lax/ic/b$b;


# instance fields
.field public volatile X:Lax/bd/q1;

.field public final synthetic Y:Lax/bd/k7;

.field public volatile q:Z


# direct methods
.method public constructor <init>(Lax/bd/k7;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 10

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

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
    iget-object v2, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 11
    #@b
    .line 12
    monitor-enter p0

    #@c
    .line 13
    :try_start_0
    iget-boolean v0, p0, Lax/bd/j7;->q:Z

    .line 14
    #@e
    .line 15
    if-eqz v0, :cond_0

    .line 16
    #@10
    .line 17
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 18
    #@12
    .line 19
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    check-cast v0, Lax/bd/d3;

    .line 22
    #@16
    .line 23
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 24
    #@18
    .line 25
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 29
    #@1d
    .line 30
    const-string v1, "Connection attempt already in progress"

    .line 31
    #@1f
    .line 32
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 33
    .line 34
    #@22
    .line 35
    monitor-exit p0

    #@23
    .line 36
    return-void

    #@24
    .line 37
    :catchall_0
    move-exception v0

    #@25
    .line 38
    goto :goto_0

    #@26
    .line 39
    :cond_0
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 40
    #@28
    .line 41
    if-eqz v0, :cond_2

    .line 42
    #@2a
    .line 43
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0}, Lax/ic/b;->f()Z

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v0

    #@30
    .line 49
    if-nez v0, :cond_1

    .line 50
    #@32
    .line 51
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 52
    #@34
    .line 53
    invoke-virtual {v0}, Lax/ic/b;->a()Z

    .line 54
    .line 55
    #@37
    .line 56
    move-result v0

    #@38
    .line 57
    if-eqz v0, :cond_2

    .line 58
    #@3a
    .line 59
    :cond_1
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 60
    #@3c
    .line 61
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    check-cast v0, Lax/bd/d3;

    .line 64
    #@40
    .line 65
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 66
    #@42
    .line 67
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 68
    .line 69
    #@45
    .line 70
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 71
    #@47
    .line 72
    const-string v1, "Already awaiting connection attempt"

    .line 73
    #@49
    .line 74
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 75
    .line 76
    #@4c
    .line 77
    monitor-exit p0

    #@4d
    .line 78
    return-void

    #@4e
    .line 79
    :cond_2
    new-instance v1, Lax/bd/q1;

    .line 80
    #@50
    .line 81
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v3

    #@54
    .line 85
    invoke-static {v2}, Lax/ic/g;->a(Landroid/content/Context;)Lax/ic/b1;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v4

    #@58
    .line 89
    sget-object v5, Lax/fc/g;->b:Lax/fc/g;

    .line 90
    #@5a
    .line 91
    const/16 v6, 0x5d

    .line 92
    #@5c
    .line 93
    const/4 v9, 0x0

    #@5d
    .line 94
    move-object v8, p0

    #@5e
    .line 95
    move-object v7, p0

    #@5f
    .line 96
    invoke-direct/range {v1 .. v9}, Lax/ic/b;-><init>(Landroid/content/Context;Landroid/os/Looper;Lax/ic/b1;Lax/fc/g;ILax/ic/b$a;Lax/ic/b$b;Ljava/lang/String;)V

    .line 97
    .line 98
    #@62
    .line 99
    iput-object v1, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 100
    #@64
    .line 101
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 102
    #@66
    .line 103
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 104
    #@68
    .line 105
    check-cast v0, Lax/bd/d3;

    .line 106
    #@6a
    .line 107
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 108
    #@6c
    .line 109
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 110
    .line 111
    #@6f
    .line 112
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 113
    #@71
    .line 114
    const-string v1, "Connecting to remote service"

    .line 115
    #@73
    .line 116
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 117
    .line 118
    #@76
    .line 119
    const/4 v0, 0x1

    #@77
    .line 120
    iput-boolean v0, p0, Lax/bd/j7;->q:Z

    .line 121
    #@79
    .line 122
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 123
    #@7b
    .line 124
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 125
    .line 126
    #@7e
    .line 127
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 128
    #@80
    .line 129
    invoke-virtual {v0}, Lax/ic/b;->q()V

    .line 130
    .line 131
    #@83
    .line 132
    monitor-exit p0

    #@84
    .line 133
    return-void

    #@85
    .line 134
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@86
    .line 135
    throw v0
.end method

.method public final n()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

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
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0}, Lax/bd/z2;->n()V

    .line 13
    .line 14
    #@e
    .line 15
    monitor-enter p0

    #@f
    .line 16
    :try_start_0
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 17
    #@11
    .line 18
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 19
    .line 20
    #@14
    .line 21
    iget-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 22
    #@16
    .line 23
    invoke-virtual {v0}, Lax/ic/b;->w()Landroid/os/IInterface;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v0

    #@1a
    .line 27
    check-cast v0, Lax/bd/e1;

    .line 28
    #@1c
    .line 29
    iget-object v1, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 30
    #@1e
    .line 31
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 32
    #@20
    .line 33
    check-cast v1, Lax/bd/d3;

    .line 34
    #@22
    .line 35
    iget-object v1, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 36
    #@24
    .line 37
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 38
    .line 39
    #@27
    .line 40
    new-instance v2, Lax/bd/d4;

    .line 41
    #@29
    .line 42
    invoke-direct {v2, p0, v0}, Lax/bd/d4;-><init>(Lax/bd/j7;Lax/bd/e1;)V

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {v1, v2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :catchall_0
    move-exception v0

    #@31
    .line 50
    goto :goto_1

    #@32
    .line 51
    :catch_0
    const/4 v0, 0x0

    #@33
    .line 52
    :try_start_1
    iput-object v0, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 53
    #@35
    .line 54
    const/4 v0, 0x0

    #@36
    .line 55
    iput-boolean v0, p0, Lax/bd/j7;->q:Z

    .line 56
    #@38
    .line 57
    :goto_0
    monitor-exit p0

    #@39
    .line 58
    return-void

    #@3a
    .line 59
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@3b
    .line 60
    throw v0
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast p1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {p1}, Lax/bd/z2;->n()V

    .line 13
    .line 14
    #@e
    .line 15
    monitor-enter p0

    #@f
    .line 16
    const/4 p1, 0x0

    #@10
    .line 17
    if-nez p2, :cond_0

    .line 18
    #@12
    .line 19
    :try_start_0
    iput-boolean p1, p0, Lax/bd/j7;->q:Z

    .line 20
    #@14
    .line 21
    iget-object p1, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 22
    #@16
    .line 23
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    check-cast p1, Lax/bd/d3;

    .line 26
    #@1a
    .line 27
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 28
    #@1c
    .line 29
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 33
    #@21
    .line 34
    const-string p2, "Service connected with null binder"

    .line 35
    #@23
    .line 36
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@27
    .line 40
    return-void

    #@28
    .line 41
    :catchall_0
    move-exception p1

    #@29
    .line 42
    goto/16 :goto_4

    .line 43
    #@2b
    .line 44
    :cond_0
    const/4 v0, 0x0

    #@2c
    .line 45
    :try_start_1
    invoke-interface {p2}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v1

    #@30
    .line 49
    const-string v2, "com.google.android.gms.measurement.internal.IMeasurementService"

    .line 50
    #@32
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v2

    #@36
    .line 55
    if-eqz v2, :cond_2

    .line 56
    #@38
    .line 57
    const-string v1, "com.google.android.gms.measurement.internal.IMeasurementService"

    .line 58
    #@3a
    .line 59
    invoke-interface {p2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v1

    #@3e
    .line 63
    instance-of v2, v1, Lax/bd/e1;

    .line 64
    #@40
    .line 65
    if-eqz v2, :cond_1

    .line 66
    #@42
    .line 67
    check-cast v1, Lax/bd/e1;

    .line 68
    #@44
    .line 69
    :goto_0
    move-object v0, v1

    #@45
    .line 70
    goto :goto_1

    #@46
    .line 71
    :cond_1
    new-instance v1, Lax/bd/b1;

    .line 72
    #@48
    .line 73
    invoke-direct {v1, p2}, Lax/bd/b1;-><init>(Landroid/os/IBinder;)V

    .line 74
    .line 75
    #@4b
    .line 76
    goto :goto_0

    #@4c
    .line 77
    :goto_1
    iget-object p2, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 78
    #@4e
    .line 79
    iget-object p2, p2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 80
    #@50
    .line 81
    check-cast p2, Lax/bd/d3;

    .line 82
    #@52
    .line 83
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 84
    #@54
    .line 85
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 86
    .line 87
    #@57
    .line 88
    iget-object p2, p2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 89
    #@59
    .line 90
    const-string v1, "Bound to IMeasurementService interface"

    .line 91
    #@5b
    .line 92
    invoke-virtual {p2, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 93
    .line 94
    #@5e
    .line 95
    goto :goto_2

    #@5f
    .line 96
    :cond_2
    iget-object p2, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 97
    #@61
    .line 98
    iget-object p2, p2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 99
    #@63
    .line 100
    check-cast p2, Lax/bd/d3;

    .line 101
    #@65
    .line 102
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 103
    #@67
    .line 104
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 105
    .line 106
    #@6a
    .line 107
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 108
    #@6c
    .line 109
    const-string v2, "Got binder with a wrong descriptor"

    .line 110
    #@6e
    .line 111
    invoke-virtual {p2, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    #@71
    .line 114
    goto :goto_2

    #@72
    .line 115
    :catch_0
    :try_start_2
    iget-object p2, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 116
    #@74
    .line 117
    iget-object p2, p2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 118
    #@76
    .line 119
    check-cast p2, Lax/bd/d3;

    .line 120
    #@78
    .line 121
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 122
    #@7a
    .line 123
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 124
    .line 125
    #@7d
    .line 126
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 127
    #@7f
    .line 128
    const-string v1, "Service connect failed to get IMeasurementService"

    .line 129
    #@81
    .line 130
    invoke-virtual {p2, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 131
    .line 132
    #@84
    .line 133
    :goto_2
    if-nez v0, :cond_3

    .line 134
    #@86
    .line 135
    iput-boolean p1, p0, Lax/bd/j7;->q:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    #@88
    .line 137
    :try_start_3
    invoke-static {}, Lax/mc/a;->a()Lax/mc/a;

    .line 138
    .line 139
    #@8b
    .line 140
    move-result-object p1

    #@8c
    .line 141
    iget-object p2, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 142
    #@8e
    .line 143
    iget-object v0, p2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 144
    #@90
    .line 145
    check-cast v0, Lax/bd/d3;

    .line 146
    #@92
    .line 147
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 148
    #@94
    .line 149
    iget-object p2, p2, Lax/bd/k7;->Y:Lax/bd/j7;

    .line 150
    #@96
    .line 151
    invoke-virtual {p1, v0, p2}, Lax/mc/a;->b(Landroid/content/Context;Landroid/content/ServiceConnection;)V
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 152
    .line 153
    #@99
    .line 154
    goto :goto_3

    #@9a
    .line 155
    :cond_3
    :try_start_4
    iget-object p1, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 156
    #@9c
    .line 157
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 158
    #@9e
    .line 159
    check-cast p1, Lax/bd/d3;

    .line 160
    #@a0
    .line 161
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 162
    #@a2
    .line 163
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 164
    .line 165
    #@a5
    .line 166
    new-instance p2, Lax/bd/x;

    .line 167
    #@a7
    .line 168
    const/4 v1, 0x3

    #@a8
    .line 169
    invoke-direct {p2, p0, v0, v1}, Lax/bd/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 170
    .line 171
    #@ab
    .line 172
    invoke-virtual {p1, p2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 173
    .line 174
    #@ae
    .line 175
    :catch_1
    :goto_3
    monitor-exit p0

    #@af
    .line 176
    return-void

    #@b0
    .line 177
    :goto_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@b1
    .line 178
    throw p1
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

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
    iget-object v1, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Lax/bd/z2;->n()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v1, v1, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 21
    #@15
    .line 22
    const-string v2, "Service disconnected"

    .line 23
    #@17
    .line 24
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 28
    #@1c
    .line 29
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    new-instance v1, Lax/bd/l5;

    .line 33
    #@21
    .line 34
    const/4 v2, 0x1

    #@22
    .line 35
    invoke-direct {v1, p0, p1, v2}, Lax/bd/l5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 36
    .line 37
    #@25
    .line 38
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method

.method public final r(Lax/fc/c;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v1, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Lax/bd/z2;->n()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v0, Lax/bd/d3;

    .line 18
    #@12
    .line 19
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 20
    #@14
    .line 21
    const/4 v1, 0x0

    #@15
    .line 22
    if-eqz v0, :cond_0

    .line 23
    #@17
    .line 24
    iget-boolean v2, v0, Lax/bd/g4;->X:Z

    .line 25
    #@19
    .line 26
    if-eqz v2, :cond_0

    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_0
    move-object v0, v1

    #@1d
    .line 30
    :goto_0
    if-eqz v0, :cond_1

    .line 31
    #@1f
    .line 32
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 33
    #@21
    .line 34
    const-string v2, "Service connection failed"

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, p1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    :cond_1
    monitor-enter p0

    #@27
    .line 40
    const/4 v0, 0x0

    #@28
    .line 41
    :try_start_0
    iput-boolean v0, p0, Lax/bd/j7;->q:Z

    .line 42
    #@2a
    .line 43
    iput-object v1, p0, Lax/bd/j7;->X:Lax/bd/q1;

    .line 44
    #@2c
    .line 45
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@2d
    .line 46
    iget-object v0, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 47
    #@2f
    .line 48
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 49
    #@31
    .line 50
    check-cast v0, Lax/bd/d3;

    .line 51
    #@33
    .line 52
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 53
    #@35
    .line 54
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 55
    .line 56
    #@38
    .line 57
    new-instance v1, Lax/bd/i7;

    .line 58
    #@3a
    .line 59
    invoke-direct {v1, p0, p1}, Lax/bd/i7;-><init>(Lax/bd/j7;Lax/fc/c;)V

    .line 60
    .line 61
    #@3d
    .line 62
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 63
    .line 64
    #@40
    .line 65
    return-void

    #@41
    .line 66
    :catchall_0
    move-exception p1

    #@42
    .line 67
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@43
    .line 68
    throw p1
.end method

.method public final w(I)V
    .locals 2

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 2
    #@2
    .line 3
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast p1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v0, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0}, Lax/bd/z2;->n()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v0, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 21
    #@15
    .line 22
    const-string v1, "Service connection suspended"

    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 28
    #@1c
    .line 29
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    new-instance v0, Lax/bd/f7;

    .line 33
    #@21
    .line 34
    const/4 v1, 0x0

    #@22
    .line 35
    invoke-direct {v0, p0, v1}, Lax/bd/f7;-><init>(Ljava/lang/Object;B)V

    .line 36
    .line 37
    #@25
    .line 38
    invoke-virtual {p1, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method
