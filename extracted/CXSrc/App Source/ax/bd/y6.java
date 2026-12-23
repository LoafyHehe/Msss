# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/y6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/k7;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic n0:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Lax/bd/k7;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p5, p0, Lax/bd/y6;->q:B

    #@2
    iput-object p2, p0, Lax/bd/y6;->Y:Ljava/lang/Object;

    #@4
    iput-object p3, p0, Lax/bd/y6;->Z:Ljava/lang/Object;

    #@6
    iput-object p4, p0, Lax/bd/y6;->n0:Ljava/lang/Object;

    #@8
    iput-object p1, p0, Lax/bd/y6;->X:Lax/bd/k7;

    #@a
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@d
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/y6;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/y6;->X:Lax/bd/k7;

    .line 7
    #@7
    .line 8
    iget-object v1, p0, Lax/bd/y6;->Y:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    #@b
    .line 12
    iget-object v2, p0, Lax/bd/y6;->Z:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v2, Lax/bd/l9;

    .line 15
    #@f
    .line 16
    iget-object v3, p0, Lax/bd/y6;->n0:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast v3, Landroid/os/Bundle;

    .line 19
    #@13
    .line 20
    monitor-enter v1

    #@14
    .line 21
    :try_start_0
    iget-object v4, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 22
    #@16
    .line 23
    if-nez v4, :cond_0

    .line 24
    #@18
    .line 25
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    check-cast v2, Lax/bd/d3;

    .line 28
    #@1c
    .line 29
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 30
    #@1e
    .line 31
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 35
    #@23
    .line 36
    const-string v3, "Failed to request trigger URIs; not connected to service"

    .line 37
    #@25
    .line 38
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    #@28
    .line 41
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@29
    .line 42
    goto :goto_2

    #@2a
    .line 43
    :catchall_0
    move-exception v0

    #@2b
    .line 44
    goto :goto_3

    #@2c
    .line 45
    :catch_0
    move-exception v2

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_0
    :try_start_2
    new-instance v5, Lax/bd/s6;

    .line 48
    #@30
    .line 49
    invoke-direct {v5, v0, v1}, Lax/bd/s6;-><init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 50
    .line 51
    #@33
    .line 52
    invoke-interface {v4, v2, v3, v5}, Lax/bd/e1;->d0(Lax/bd/l9;Landroid/os/Bundle;Lax/bd/h1;)V

    .line 53
    .line 54
    #@36
    .line 55
    invoke-virtual {v0}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 56
    .line 57
    #@39
    .line 58
    goto :goto_1

    #@3a
    .line 59
    :goto_0
    :try_start_3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 60
    #@3c
    .line 61
    check-cast v0, Lax/bd/d3;

    .line 62
    #@3e
    .line 63
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 64
    #@40
    .line 65
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 66
    .line 67
    #@43
    .line 68
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 69
    #@45
    .line 70
    const-string v3, "Failed to request trigger URIs; remote exception"

    .line 71
    #@47
    .line 72
    invoke-virtual {v0, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 76
    .line 77
    #@4d
    .line 78
    :goto_1
    monitor-exit v1

    #@4e
    .line 79
    :goto_2
    return-void

    #@4f
    .line 80
    :goto_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@50
    .line 81
    throw v0

    #@51
    .line 82
    :pswitch_0
    iget-object v0, p0, Lax/bd/y6;->n0:Ljava/lang/Object;

    .line 83
    #@53
    .line 84
    check-cast v0, Lax/xc/i1;

    .line 85
    #@55
    .line 86
    iget-object v1, p0, Lax/bd/y6;->X:Lax/bd/k7;

    .line 87
    #@57
    .line 88
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 89
    #@59
    .line 90
    check-cast v2, Lax/bd/d3;

    .line 91
    #@5b
    .line 92
    const/4 v3, 0x0

    #@5c
    .line 93
    :try_start_4
    iget-object v4, v1, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 94
    #@5e
    .line 95
    if-nez v4, :cond_1

    .line 96
    #@60
    .line 97
    iget-object v1, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 98
    #@62
    .line 99
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 100
    .line 101
    #@65
    .line 102
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 103
    #@67
    .line 104
    const-string v4, "Discarding data. Failed to send event to service to bundle"

    .line 105
    #@69
    .line 106
    invoke-virtual {v1, v4}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 107
    .line 108
    #@6c
    .line 109
    iget-object v1, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 110
    #@6e
    .line 111
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 112
    .line 113
    #@71
    .line 114
    invoke-virtual {v1, v0, v3}, Lax/bd/j9;->V(Lax/xc/i1;[B)V

    .line 115
    .line 116
    #@74
    .line 117
    goto :goto_5

    #@75
    .line 118
    :cond_1
    :try_start_5
    iget-object v5, p0, Lax/bd/y6;->Y:Ljava/lang/Object;

    .line 119
    #@77
    .line 120
    check-cast v5, Lax/bd/h0;

    .line 121
    #@79
    .line 122
    iget-object v6, p0, Lax/bd/y6;->Z:Ljava/lang/Object;

    .line 123
    #@7b
    .line 124
    check-cast v6, Ljava/lang/String;

    .line 125
    #@7d
    .line 126
    invoke-interface {v4, v5, v6}, Lax/bd/e1;->n1(Lax/bd/h0;Ljava/lang/String;)[B

    .line 127
    .line 128
    #@80
    .line 129
    move-result-object v3

    #@81
    .line 130
    invoke-virtual {v1}, Lax/bd/k7;->v()V
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 131
    .line 132
    #@84
    .line 133
    goto :goto_4

    #@85
    .line 134
    :catchall_1
    move-exception v1

    #@86
    .line 135
    goto :goto_6

    #@87
    .line 136
    :catch_1
    move-exception v1

    #@88
    .line 137
    :try_start_6
    iget-object v4, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 138
    #@8a
    .line 139
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 140
    .line 141
    #@8d
    .line 142
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 143
    #@8f
    .line 144
    const-string v5, "Failed to send event to the service to bundle"

    .line 145
    #@91
    .line 146
    invoke-virtual {v4, v1, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 147
    .line 148
    #@94
    .line 149
    :goto_4
    iget-object v1, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 150
    #@96
    .line 151
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 152
    .line 153
    #@99
    .line 154
    invoke-virtual {v1, v0, v3}, Lax/bd/j9;->V(Lax/xc/i1;[B)V

    .line 155
    .line 156
    #@9c
    .line 157
    :goto_5
    return-void

    #@9d
    .line 158
    :goto_6
    iget-object v2, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 159
    #@9f
    .line 160
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 161
    .line 162
    #@a2
    .line 163
    invoke-virtual {v2, v0, v3}, Lax/bd/j9;->V(Lax/xc/i1;[B)V

    .line 164
    .line 165
    #@a5
    .line 166
    throw v1

    #@a6
    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
