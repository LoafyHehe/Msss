# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 3 methods • 0 annotations • max 8 registers

.class public final synthetic Lax/bd/y3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Lax/bd/l9;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic n0:Ljava/lang/Object;

.field public final synthetic o0:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Lax/bd/e4;Lax/bd/l9;Landroid/os/Bundle;Lax/bd/h1;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/y3;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/y3;->Y:Lax/bd/l9;

    .line 10
    #@a
    .line 11
    iput-object p3, p0, Lax/bd/y3;->n0:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    iput-object p4, p0, Lax/bd/y3;->o0:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    iput-object p5, p0, Lax/bd/y3;->X:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    return-void
.end method

.method public constructor <init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;)V
    .locals 1

    #@0
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bd/y3;->q:B

    #@3
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    #@8
    iput-object p3, p0, Lax/bd/y3;->X:Ljava/lang/String;

    #@a
    iput-object p4, p0, Lax/bd/y3;->n0:Ljava/lang/Object;

    #@c
    iput-object p5, p0, Lax/bd/y3;->Y:Lax/bd/l9;

    #@e
    iput-object p1, p0, Lax/bd/y3;->o0:Ljava/lang/Object;

    #@10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/y3;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    #@9
    .line 10
    monitor-enter v0

    #@a
    .line 11
    const/4 v1, 0x0

    #@b
    .line 12
    :try_start_0
    iget-object v2, p0, Lax/bd/y3;->o0:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v2, Lax/bd/k7;

    .line 15
    #@f
    .line 16
    iget-object v3, v2, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 17
    #@11
    .line 18
    if-nez v3, :cond_0

    .line 19
    #@13
    .line 20
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    check-cast v2, Lax/bd/d3;

    .line 23
    #@17
    .line 24
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 25
    #@19
    .line 26
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 30
    #@1e
    .line 31
    const-string v3, "(legacy) Failed to get conditional properties; not connected to service"

    .line 32
    #@20
    .line 33
    iget-object v4, p0, Lax/bd/y3;->X:Ljava/lang/String;

    .line 34
    #@22
    .line 35
    iget-object v5, p0, Lax/bd/y3;->n0:Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    check-cast v5, Ljava/lang/String;

    .line 38
    #@26
    .line 39
    invoke-virtual {v2, v3, v1, v4, v5}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    #@29
    .line 42
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 45
    .line 46
    #@2e
    .line 47
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 48
    .line 49
    #@31
    .line 50
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@32
    .line 51
    goto :goto_4

    #@33
    .line 52
    :catchall_0
    move-exception v1

    #@34
    .line 53
    goto :goto_6

    #@35
    .line 54
    :catchall_1
    move-exception v1

    #@36
    .line 55
    goto :goto_5

    #@37
    .line 56
    :catch_0
    move-exception v2

    #@38
    .line 57
    goto :goto_2

    #@39
    .line 58
    :cond_0
    :try_start_2
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    #@3c
    .line 61
    move-result v4

    #@3d
    .line 62
    if-eqz v4, :cond_1

    .line 63
    #@3f
    .line 64
    iget-object v4, p0, Lax/bd/y3;->Y:Lax/bd/l9;

    .line 65
    #@41
    .line 66
    iget-object v5, p0, Lax/bd/y3;->X:Ljava/lang/String;

    .line 67
    #@43
    .line 68
    iget-object v6, p0, Lax/bd/y3;->n0:Ljava/lang/Object;

    .line 69
    #@45
    .line 70
    check-cast v6, Ljava/lang/String;

    .line 71
    #@47
    .line 72
    invoke-interface {v3, v5, v6, v4}, Lax/bd/e1;->i1(Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;)Ljava/util/List;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v3

    #@4b
    .line 76
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 77
    .line 78
    #@4e
    .line 79
    goto :goto_0

    #@4f
    .line 80
    :cond_1
    iget-object v4, p0, Lax/bd/y3;->X:Ljava/lang/String;

    .line 81
    #@51
    .line 82
    iget-object v5, p0, Lax/bd/y3;->n0:Ljava/lang/Object;

    .line 83
    #@53
    .line 84
    check-cast v5, Ljava/lang/String;

    .line 85
    #@55
    .line 86
    invoke-interface {v3, v1, v4, v5}, Lax/bd/e1;->i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v3

    #@59
    .line 90
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 91
    .line 92
    #@5c
    .line 93
    :goto_0
    invoke-virtual {v2}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 94
    .line 95
    #@5f
    .line 96
    :try_start_3
    iget-object v1, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 97
    #@61
    .line 98
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 99
    #@63
    .line 100
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    .line 102
    #@66
    .line 103
    goto :goto_3

    #@67
    .line 104
    :goto_2
    :try_start_4
    iget-object v3, p0, Lax/bd/y3;->o0:Ljava/lang/Object;

    .line 105
    #@69
    .line 106
    check-cast v3, Lax/bd/k7;

    .line 107
    #@6b
    .line 108
    iget-object v3, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 109
    #@6d
    .line 110
    check-cast v3, Lax/bd/d3;

    .line 111
    #@6f
    .line 112
    iget-object v3, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 113
    #@71
    .line 114
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 115
    .line 116
    #@74
    .line 117
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 118
    #@76
    .line 119
    const-string v4, "(legacy) Failed to get conditional properties; remote exception"

    .line 120
    #@78
    .line 121
    iget-object v5, p0, Lax/bd/y3;->X:Ljava/lang/String;

    .line 122
    #@7a
    .line 123
    invoke-virtual {v3, v4, v1, v5, v2}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 124
    .line 125
    #@7d
    .line 126
    iget-object v1, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 127
    #@7f
    .line 128
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 129
    #@81
    .line 130
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 131
    #@83
    .line 132
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 133
    .line 134
    #@86
    .line 135
    :try_start_5
    iget-object v1, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 136
    #@88
    .line 137
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 138
    #@8a
    .line 139
    goto :goto_1

    #@8b
    .line 140
    :goto_3
    monitor-exit v0

    #@8c
    .line 141
    :goto_4
    return-void

    #@8d
    .line 142
    :goto_5
    iget-object v2, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 143
    #@8f
    .line 144
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 145
    #@91
    .line 146
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 147
    .line 148
    #@94
    .line 149
    throw v1

    #@95
    .line 150
    :goto_6
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@96
    .line 151
    throw v1

    #@97
    .line 152
    :pswitch_0
    iget-object v0, p0, Lax/bd/y3;->Z:Ljava/lang/Object;

    .line 153
    #@99
    .line 154
    check-cast v0, Lax/bd/e4;

    .line 155
    #@9b
    .line 156
    iget-object v1, p0, Lax/bd/y3;->Y:Lax/bd/l9;

    .line 157
    #@9d
    .line 158
    iget-object v2, p0, Lax/bd/y3;->n0:Ljava/lang/Object;

    .line 159
    #@9f
    .line 160
    check-cast v2, Landroid/os/Bundle;

    .line 161
    #@a1
    .line 162
    iget-object v3, p0, Lax/bd/y3;->o0:Ljava/lang/Object;

    .line 163
    #@a3
    .line 164
    check-cast v3, Lax/bd/h1;

    .line 165
    #@a5
    .line 166
    iget-object v4, p0, Lax/bd/y3;->X:Ljava/lang/String;

    .line 167
    #@a7
    .line 168
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 169
    #@a9
    .line 170
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-virtual {v0, v2, v1}, Lax/bd/b9;->c0(Landroid/os/Bundle;Lax/bd/l9;)Ljava/util/List;

    .line 174
    .line 175
    #@af
    .line 176
    move-result-object v1

    #@b0
    .line 177
    :try_start_6
    invoke-interface {v3, v1}, Lax/bd/h1;->k1(Ljava/util/List;)V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_1

    .line 178
    .line 179
    #@b3
    .line 180
    goto :goto_7

    #@b4
    .line 181
    :catch_1
    move-exception v1

    #@b5
    .line 182
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 183
    .line 184
    #@b8
    .line 185
    move-result-object v0

    #@b9
    .line 186
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 187
    #@bb
    .line 188
    const-string v2, "Failed to return trigger URIs for app"

    .line 189
    #@bd
    .line 190
    invoke-virtual {v0, v2, v4, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 191
    .line 192
    #@c0
    .line 193
    :goto_7
    return-void

    #@c1
    .line 194
    nop

    #@c2
    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
