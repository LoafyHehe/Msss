# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 4 methods • 0 annotations • max 8 registers

.class public final Lax/bd/y2;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final X:Ljava/util/concurrent/BlockingQueue;

.field public Y:Z

.field public final synthetic Z:Lax/bd/z2;

.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lax/bd/z2;Ljava/lang/String;Ljava/util/concurrent/BlockingQueue;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const/4 p1, 0x0

    #@6
    .line 7
    iput-boolean p1, p0, Lax/bd/y2;->Y:Z

    .line 8
    #@8
    .line 9
    invoke-static {p3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 10
    .line 11
    #@b
    .line 12
    new-instance p1, Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/bd/y2;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    iput-object p3, p0, Lax/bd/y2;->X:Ljava/util/concurrent/BlockingQueue;

    .line 20
    #@14
    .line 21
    invoke-virtual {p0, p2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/y2;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 5
    .line 6
    #@6
    .line 7
    monitor-exit v0

    #@7
    .line 8
    return-void

    #@8
    .line 9
    :catchall_0
    move-exception v1

    #@9
    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@a
    .line 11
    throw v1
.end method

.method public final b()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/z2;->r0:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    monitor-enter v1

    #@5
    .line 6
    :try_start_0
    iget-boolean v2, p0, Lax/bd/y2;->Y:Z

    .line 7
    #@7
    .line 8
    if-nez v2, :cond_2

    .line 9
    #@9
    .line 10
    iget-object v2, v0, Lax/bd/z2;->s0:Ljava/util/concurrent/Semaphore;

    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Ljava/util/concurrent/Semaphore;->release()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v2, v0, Lax/bd/z2;->r0:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v2, v0, Lax/bd/z2;->Y:Lax/bd/y2;

    .line 21
    #@15
    .line 22
    const/4 v3, 0x0

    #@16
    .line 23
    if-ne p0, v2, :cond_0

    .line 24
    #@18
    .line 25
    iput-object v3, v0, Lax/bd/z2;->Y:Lax/bd/y2;

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :catchall_0
    move-exception v0

    #@1c
    .line 29
    goto :goto_1

    #@1d
    .line 30
    :cond_0
    iget-object v2, v0, Lax/bd/z2;->Z:Lax/bd/y2;

    .line 31
    #@1f
    .line 32
    if-ne p0, v2, :cond_1

    .line 33
    #@21
    .line 34
    iput-object v3, v0, Lax/bd/z2;->Z:Lax/bd/y2;

    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_1
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 38
    #@26
    .line 39
    check-cast v0, Lax/bd/d3;

    .line 40
    #@28
    .line 41
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 42
    #@2a
    .line 43
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 44
    .line 45
    #@2d
    .line 46
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 47
    #@2f
    .line 48
    const-string v2, "Current scheduler thread is neither worker nor network"

    .line 49
    #@31
    .line 50
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    :goto_0
    const/4 v0, 0x1

    #@35
    .line 54
    iput-boolean v0, p0, Lax/bd/y2;->Y:Z

    .line 55
    #@37
    .line 56
    :cond_2
    monitor-exit v1

    #@38
    .line 57
    return-void

    #@39
    .line 58
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@3a
    .line 59
    throw v0
.end method

.method public final run()V
    .locals 7

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    const/4 v1, 0x1

    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    :try_start_0
    iget-object v2, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 6
    #@6
    .line 7
    iget-object v2, v2, Lax/bd/z2;->s0:Ljava/util/concurrent/Semaphore;

    .line 8
    #@8
    .line 9
    invoke-virtual {v2}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    #@b
    .line 12
    const/4 v0, 0x1

    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :catch_0
    move-exception v1

    #@e
    .line 15
    iget-object v2, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 16
    #@10
    .line 17
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast v2, Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 22
    #@16
    .line 23
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object v2, v2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 27
    #@1b
    .line 28
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v3

    #@1f
    .line 32
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v3

    #@23
    .line 36
    const-string v4, " was interrupted"

    .line 37
    #@25
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v3

    #@29
    .line 42
    invoke-virtual {v2, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    goto :goto_0

    #@2d
    .line 46
    :cond_0
    :try_start_1
    invoke-static {}, Landroid/os/Process;->myTid()I

    .line 47
    .line 48
    #@30
    .line 49
    move-result v0

    #@31
    .line 50
    invoke-static {v0}, Landroid/os/Process;->getThreadPriority(I)I

    .line 51
    .line 52
    #@34
    .line 53
    move-result v0

    #@35
    .line 54
    :goto_1
    iget-object v2, p0, Lax/bd/y2;->X:Ljava/util/concurrent/BlockingQueue;

    .line 55
    #@37
    .line 56
    invoke-interface {v2}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v3

    #@3b
    .line 60
    check-cast v3, Lax/bd/x2;

    .line 61
    #@3d
    .line 62
    if-eqz v3, :cond_2

    .line 63
    #@3f
    .line 64
    iget-boolean v2, v3, Lax/bd/x2;->X:Z

    .line 65
    #@41
    .line 66
    if-eq v1, v2, :cond_1

    .line 67
    #@43
    .line 68
    const/16 v2, 0xa

    .line 69
    #@45
    .line 70
    goto :goto_2

    #@46
    .line 71
    :cond_1
    move v2, v0

    #@47
    .line 72
    :goto_2
    invoke-static {v2}, Landroid/os/Process;->setThreadPriority(I)V

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {v3}, Ljava/util/concurrent/FutureTask;->run()V

    .line 76
    .line 77
    #@4d
    .line 78
    goto :goto_1

    #@4e
    .line 79
    :catchall_0
    move-exception v0

    #@4f
    .line 80
    goto :goto_6

    #@50
    .line 81
    :cond_2
    iget-object v3, p0, Lax/bd/y2;->q:Ljava/lang/Object;

    .line 82
    #@52
    .line 83
    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@53
    .line 84
    :try_start_2
    invoke-interface {v2}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v2

    #@57
    .line 88
    if-nez v2, :cond_3

    .line 89
    #@59
    .line 90
    iget-object v2, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 91
    #@5b
    .line 92
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 93
    .line 94
    #@5e
    .line 95
    const-wide/16 v4, 0x7530

    .line 96
    #@60
    .line 97
    :try_start_3
    invoke-virtual {v3, v4, v5}, Ljava/lang/Object;->wait(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 98
    .line 99
    #@63
    .line 100
    goto :goto_3

    #@64
    .line 101
    :catchall_1
    move-exception v0

    #@65
    .line 102
    goto :goto_5

    #@66
    .line 103
    :catch_1
    move-exception v2

    #@67
    .line 104
    :try_start_4
    iget-object v4, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 105
    #@69
    .line 106
    iget-object v4, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 107
    #@6b
    .line 108
    check-cast v4, Lax/bd/d3;

    .line 109
    #@6d
    .line 110
    iget-object v4, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 111
    #@6f
    .line 112
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 113
    .line 114
    #@72
    .line 115
    iget-object v4, v4, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 116
    #@74
    .line 117
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v5

    #@78
    .line 121
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    #@7b
    .line 124
    move-result-object v5

    #@7c
    .line 125
    const-string v6, " was interrupted"

    .line 126
    #@7e
    .line 127
    invoke-virtual {v5, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object v5

    #@82
    .line 131
    invoke-virtual {v4, v2, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    #@85
    .line 134
    :cond_3
    :goto_3
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    #@86
    .line 135
    :try_start_5
    iget-object v2, p0, Lax/bd/y2;->Z:Lax/bd/z2;

    .line 136
    #@88
    .line 137
    iget-object v2, v2, Lax/bd/z2;->r0:Ljava/lang/Object;

    .line 138
    #@8a
    .line 139
    monitor-enter v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@8b
    .line 140
    :try_start_6
    iget-object v3, p0, Lax/bd/y2;->X:Ljava/util/concurrent/BlockingQueue;

    .line 141
    #@8d
    .line 142
    invoke-interface {v3}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 143
    .line 144
    #@90
    .line 145
    move-result-object v3

    #@91
    .line 146
    if-nez v3, :cond_4

    .line 147
    #@93
    .line 148
    invoke-virtual {p0}, Lax/bd/y2;->b()V

    .line 149
    .line 150
    #@96
    .line 151
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    #@97
    .line 152
    invoke-virtual {p0}, Lax/bd/y2;->b()V

    .line 153
    .line 154
    #@9a
    .line 155
    return-void

    #@9b
    .line 156
    :catchall_2
    move-exception v0

    #@9c
    .line 157
    goto :goto_4

    #@9d
    .line 158
    :cond_4
    :try_start_7
    monitor-exit v2

    #@9e
    .line 159
    goto :goto_1

    #@9f
    .line 160
    :goto_4
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    #@a0
    .line 161
    :try_start_8
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    #@a1
    .line 162
    :goto_5
    :try_start_9
    monitor-exit v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    #@a2
    .line 163
    :try_start_a
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    #@a3
    .line 164
    :goto_6
    invoke-virtual {p0}, Lax/bd/y2;->b()V

    .line 165
    .line 166
    #@a6
    .line 167
    throw v0
.end method
