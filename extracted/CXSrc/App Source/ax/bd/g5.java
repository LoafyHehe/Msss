# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 3 methods • 0 annotations • max 8 registers

.class public final Lax/bd/g5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic n0:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Lax/bd/l9;Lax/bd/j8;)V
    .locals 1

    #@0
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bd/g5;->q:B

    #@3
    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bd/g5;->Y:Ljava/lang/Object;

    #@8
    iput-object p2, p0, Lax/bd/g5;->X:Ljava/util/concurrent/atomic/AtomicReference;

    #@a
    iput-object p3, p0, Lax/bd/g5;->Z:Ljava/lang/Object;

    #@c
    iput-object p4, p0, Lax/bd/g5;->n0:Ljava/lang/Object;

    #@e
    return-void
.end method

.method public constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/g5;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/g5;->X:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    #@8
    .line 9
    iput-object p3, p0, Lax/bd/g5;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    iput-object p4, p0, Lax/bd/g5;->Z:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    iput-object p1, p0, Lax/bd/g5;->n0:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/g5;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/g5;->Y:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    move-object v1, v0

    #@8
    .line 9
    check-cast v1, Lax/bd/k7;

    .line 10
    #@a
    .line 11
    iget-object v2, p0, Lax/bd/g5;->X:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/bd/g5;->Z:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v0, Lax/bd/l9;

    .line 16
    #@10
    .line 17
    iget-object v3, p0, Lax/bd/g5;->n0:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast v3, Lax/bd/j8;

    .line 20
    #@14
    .line 21
    monitor-enter v2

    #@15
    .line 22
    :try_start_0
    iget-object v4, v1, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 23
    #@17
    .line 24
    if-nez v4, :cond_0

    .line 25
    #@19
    .line 26
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    check-cast v0, Lax/bd/d3;

    .line 29
    #@1d
    .line 30
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 31
    #@1f
    .line 32
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 36
    #@24
    .line 37
    const-string v3, "[sgtm] Failed to get upload batches; not connected to service"

    .line 38
    #@26
    .line 39
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    #@29
    .line 42
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@2a
    .line 43
    goto :goto_2

    #@2b
    .line 44
    :catchall_0
    move-exception v0

    #@2c
    .line 45
    goto :goto_3

    #@2d
    .line 46
    :catch_0
    move-exception v0

    #@2e
    .line 47
    goto :goto_0

    #@2f
    .line 48
    :cond_0
    :try_start_2
    new-instance v5, Lax/bd/t6;

    .line 49
    #@31
    .line 50
    invoke-direct {v5, v1, v2}, Lax/bd/t6;-><init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-interface {v4, v0, v3, v5}, Lax/bd/e1;->I(Lax/bd/l9;Lax/bd/j8;Lax/bd/k1;)V

    .line 54
    .line 55
    #@37
    .line 56
    invoke-virtual {v1}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    .line 58
    #@3a
    .line 59
    goto :goto_1

    #@3b
    .line 60
    :goto_0
    :try_start_3
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 61
    #@3d
    .line 62
    check-cast v1, Lax/bd/d3;

    .line 63
    #@3f
    .line 64
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 65
    #@41
    .line 66
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 67
    .line 68
    #@44
    .line 69
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 70
    #@46
    .line 71
    const-string v3, "[sgtm] Failed to get upload batches; remote exception"

    .line 72
    #@48
    .line 73
    invoke-virtual {v1, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    #@4b
    .line 76
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 77
    .line 78
    #@4e
    .line 79
    :goto_1
    monitor-exit v2

    #@4f
    .line 80
    :goto_2
    return-void

    #@50
    .line 81
    :goto_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@51
    .line 82
    throw v0

    #@52
    .line 83
    :pswitch_0
    iget-object v0, p0, Lax/bd/g5;->Y:Ljava/lang/Object;

    .line 84
    #@54
    .line 85
    move-object v4, v0

    #@55
    .line 86
    check-cast v4, Ljava/lang/String;

    .line 87
    #@57
    .line 88
    iget-object v0, p0, Lax/bd/g5;->Z:Ljava/lang/Object;

    .line 89
    #@59
    .line 90
    move-object v5, v0

    #@5a
    .line 91
    check-cast v5, Ljava/lang/String;

    .line 92
    #@5c
    .line 93
    iget-object v0, p0, Lax/bd/g5;->n0:Ljava/lang/Object;

    .line 94
    #@5e
    .line 95
    check-cast v0, Lax/bd/z5;

    .line 96
    #@60
    .line 97
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 98
    #@62
    .line 99
    check-cast v0, Lax/bd/d3;

    .line 100
    #@64
    .line 101
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v2

    #@68
    .line 105
    iget-object v3, p0, Lax/bd/g5;->X:Ljava/util/concurrent/atomic/AtomicReference;

    .line 106
    #@6a
    .line 107
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 108
    .line 109
    #@6d
    .line 110
    invoke-virtual {v2}, Lax/bd/d1;->j()V

    .line 111
    .line 112
    #@70
    .line 113
    const/4 v0, 0x0

    #@71
    .line 114
    invoke-virtual {v2, v0}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v6

    #@75
    .line 118
    new-instance v1, Lax/bd/y3;

    .line 119
    #@77
    .line 120
    invoke-direct/range {v1 .. v6}, Lax/bd/y3;-><init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;)V

    .line 121
    .line 122
    #@7a
    .line 123
    invoke-virtual {v2, v1}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 124
    .line 125
    #@7d
    .line 126
    return-void

    #@7e
    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
