# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/e7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:Lax/bd/l9;

.field public final synthetic n0:Z

.field public final synthetic o0:Lax/bd/k7;

.field public final synthetic q:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/e7;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/e7;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/e7;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/e7;->Z:Lax/bd/l9;

    .line 11
    #@b
    .line 12
    iput-boolean p6, p0, Lax/bd/e7;->n0:Z

    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/e7;->o0:Lax/bd/k7;

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e7;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    const/4 v1, 0x0

    #@4
    .line 5
    :try_start_0
    iget-object v2, p0, Lax/bd/e7;->o0:Lax/bd/k7;

    .line 6
    #@6
    .line 7
    iget-object v3, v2, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 8
    #@8
    .line 9
    if-nez v3, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast v2, Lax/bd/d3;

    .line 14
    #@e
    .line 15
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 21
    #@15
    .line 22
    const-string v3, "(legacy) Failed to get user properties; not connected to service"

    .line 23
    #@17
    .line 24
    iget-object v4, p0, Lax/bd/e7;->X:Ljava/lang/String;

    .line 25
    #@19
    .line 26
    iget-object v5, p0, Lax/bd/e7;->Y:Ljava/lang/String;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v2, v3, v1, v4, v5}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    #@1e
    .line 31
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 32
    #@20
    .line 33
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 34
    .line 35
    #@23
    .line 36
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 37
    .line 38
    #@26
    .line 39
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@27
    .line 40
    return-void

    #@28
    .line 41
    :catchall_0
    move-exception v1

    #@29
    .line 42
    goto :goto_4

    #@2a
    .line 43
    :catchall_1
    move-exception v1

    #@2b
    .line 44
    goto :goto_3

    #@2c
    .line 45
    :catch_0
    move-exception v2

    #@2d
    .line 46
    goto :goto_1

    #@2e
    .line 47
    :cond_0
    :try_start_2
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    #@31
    .line 50
    move-result v4

    #@32
    .line 51
    if-eqz v4, :cond_1

    .line 52
    #@34
    .line 53
    iget-object v4, p0, Lax/bd/e7;->Z:Lax/bd/l9;

    .line 54
    #@36
    .line 55
    iget-object v5, p0, Lax/bd/e7;->X:Ljava/lang/String;

    .line 56
    #@38
    .line 57
    iget-object v6, p0, Lax/bd/e7;->Y:Ljava/lang/String;

    .line 58
    #@3a
    .line 59
    iget-boolean v7, p0, Lax/bd/e7;->n0:Z

    .line 60
    #@3c
    .line 61
    invoke-interface {v3, v5, v6, v7, v4}, Lax/bd/e1;->a1(Ljava/lang/String;Ljava/lang/String;ZLax/bd/l9;)Ljava/util/List;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v3

    #@40
    .line 65
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 66
    .line 67
    #@43
    .line 68
    goto :goto_0

    #@44
    .line 69
    :cond_1
    iget-object v4, p0, Lax/bd/e7;->X:Ljava/lang/String;

    .line 70
    #@46
    .line 71
    iget-object v5, p0, Lax/bd/e7;->Y:Ljava/lang/String;

    .line 72
    #@48
    .line 73
    iget-boolean v6, p0, Lax/bd/e7;->n0:Z

    .line 74
    #@4a
    .line 75
    invoke-interface {v3, v1, v4, v5, v6}, Lax/bd/e1;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object v3

    #@4e
    .line 79
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 80
    .line 81
    #@51
    .line 82
    :goto_0
    invoke-virtual {v2}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 83
    .line 84
    #@54
    .line 85
    :try_start_3
    iget-object v1, p0, Lax/bd/e7;->q:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 86
    #@56
    .line 87
    goto :goto_2

    #@57
    .line 88
    :goto_1
    :try_start_4
    iget-object v3, p0, Lax/bd/e7;->o0:Lax/bd/k7;

    .line 89
    #@59
    .line 90
    iget-object v3, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 91
    #@5b
    .line 92
    check-cast v3, Lax/bd/d3;

    .line 93
    #@5d
    .line 94
    iget-object v3, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 95
    #@5f
    .line 96
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 97
    .line 98
    #@62
    .line 99
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 100
    #@64
    .line 101
    const-string v4, "(legacy) Failed to get user properties; remote exception"

    .line 102
    #@66
    .line 103
    iget-object v5, p0, Lax/bd/e7;->X:Ljava/lang/String;

    .line 104
    #@68
    .line 105
    invoke-virtual {v3, v4, v1, v5, v2}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    #@6b
    .line 108
    iget-object v1, p0, Lax/bd/e7;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 109
    #@6d
    .line 110
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 111
    #@6f
    .line 112
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 113
    .line 114
    #@72
    .line 115
    :try_start_5
    iget-object v1, p0, Lax/bd/e7;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 116
    #@74
    .line 117
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 118
    .line 119
    #@77
    .line 120
    monitor-exit v0

    #@78
    .line 121
    return-void

    #@79
    .line 122
    :goto_3
    iget-object v2, p0, Lax/bd/e7;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 123
    #@7b
    .line 124
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 125
    .line 126
    #@7e
    .line 127
    throw v1

    #@7f
    .line 128
    :goto_4
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@80
    .line 129
    throw v1
.end method
