# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/bd/v6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Landroidx/appcompat/app/AlertController;Landroid/view/View;Landroid/view/View;)V
    .locals 1

    #@0
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bd/v6;->q:B

    #@3
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bd/v6;->Z:Ljava/lang/Object;

    #@8
    iput-object p2, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    #@a
    iput-object p3, p0, Lax/bd/v6;->Y:Ljava/lang/Object;

    #@c
    return-void
.end method

.method public constructor <init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/v6;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p3, p0, Lax/bd/v6;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/v6;->Z:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/v6;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/v6;->Z:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Landroidx/appcompat/app/AlertController;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Landroidx/appcompat/app/AlertController;->s:Landroidx/core/widget/NestedScrollView;

    .line 11
    #@b
    .line 12
    iget-object v1, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast v1, Landroid/view/View;

    .line 15
    #@f
    .line 16
    iget-object v2, p0, Lax/bd/v6;->Y:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast v2, Landroid/view/View;

    .line 19
    #@13
    .line 20
    invoke-static {v0, v1, v2}, Landroidx/appcompat/app/AlertController;->b(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :pswitch_0
    iget-object v0, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    .line 25
    #@19
    .line 26
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    #@1b
    .line 28
    monitor-enter v0

    #@1c
    .line 29
    :try_start_0
    iget-object v1, p0, Lax/bd/v6;->Z:Ljava/lang/Object;

    .line 30
    #@1e
    .line 31
    check-cast v1, Lax/bd/k7;

    .line 32
    #@20
    .line 33
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 34
    #@22
    .line 35
    check-cast v2, Lax/bd/d3;

    .line 36
    #@24
    .line 37
    iget-object v3, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 38
    #@26
    .line 39
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-virtual {v3}, Lax/bd/k2;->p()Lax/bd/l4;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v3

    #@2d
    .line 46
    sget-object v4, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v3, v4}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v3

    #@33
    .line 52
    if-nez v3, :cond_0

    .line 53
    #@35
    .line 54
    iget-object v3, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 55
    #@37
    .line 56
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 57
    .line 58
    #@3a
    .line 59
    iget-object v3, v3, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 60
    #@3c
    .line 61
    const-string v4, "Analytics storage consent denied; will not get app instance id"

    .line 62
    #@3e
    .line 63
    invoke-virtual {v3, v4}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 67
    #@43
    .line 68
    check-cast v1, Lax/bd/d3;

    .line 69
    #@45
    .line 70
    iget-object v1, v1, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 71
    #@47
    .line 72
    invoke-static {v1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 73
    .line 74
    #@4a
    .line 75
    iget-object v1, v1, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 76
    #@4c
    .line 77
    const/4 v3, 0x0

    #@4d
    .line 78
    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 79
    .line 80
    #@50
    .line 81
    iget-object v1, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 82
    #@52
    .line 83
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 84
    .line 85
    #@55
    .line 86
    iget-object v1, v1, Lax/bd/k2;->p0:Lax/bd/j2;

    .line 87
    #@57
    .line 88
    invoke-virtual {v1, v3}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 92
    .line 93
    #@5d
    .line 94
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 95
    .line 96
    #@60
    .line 97
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@61
    .line 98
    goto :goto_3

    #@62
    .line 99
    :catchall_0
    move-exception v1

    #@63
    .line 100
    goto :goto_5

    #@64
    .line 101
    :catchall_1
    move-exception v1

    #@65
    .line 102
    goto :goto_4

    #@66
    .line 103
    :catch_0
    move-exception v1

    #@67
    .line 104
    goto :goto_1

    #@68
    .line 105
    :cond_0
    :try_start_2
    iget-object v3, v1, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 106
    #@6a
    .line 107
    if-nez v3, :cond_1

    .line 108
    #@6c
    .line 109
    iget-object v1, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 110
    #@6e
    .line 111
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 112
    .line 113
    #@71
    .line 114
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 115
    #@73
    .line 116
    const-string v2, "Failed to get app instance id"

    .line 117
    #@75
    .line 118
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 119
    .line 120
    #@78
    .line 121
    goto :goto_0

    #@79
    .line 122
    :cond_1
    iget-object v4, p0, Lax/bd/v6;->Y:Ljava/lang/Object;

    .line 123
    #@7b
    .line 124
    check-cast v4, Lax/bd/l9;

    .line 125
    #@7d
    .line 126
    invoke-interface {v3, v4}, Lax/bd/e1;->f1(Lax/bd/l9;)Ljava/lang/String;

    .line 127
    .line 128
    #@80
    .line 129
    move-result-object v3

    #@81
    .line 130
    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 131
    .line 132
    #@84
    .line 133
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object v3

    #@88
    .line 137
    check-cast v3, Ljava/lang/String;

    .line 138
    #@8a
    .line 139
    if-eqz v3, :cond_2

    .line 140
    #@8c
    .line 141
    iget-object v4, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 142
    #@8e
    .line 143
    check-cast v4, Lax/bd/d3;

    .line 144
    #@90
    .line 145
    iget-object v4, v4, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 146
    #@92
    .line 147
    invoke-static {v4}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 148
    .line 149
    #@95
    .line 150
    iget-object v4, v4, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 151
    #@97
    .line 152
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 153
    .line 154
    #@9a
    .line 155
    iget-object v2, v2, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 156
    #@9c
    .line 157
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 158
    .line 159
    #@9f
    .line 160
    iget-object v2, v2, Lax/bd/k2;->p0:Lax/bd/j2;

    .line 161
    #@a1
    .line 162
    invoke-virtual {v2, v3}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 163
    .line 164
    #@a4
    .line 165
    :cond_2
    invoke-virtual {v1}, Lax/bd/k7;->v()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 166
    .line 167
    #@a7
    .line 168
    :try_start_3
    iget-object v1, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    .line 169
    #@a9
    .line 170
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 171
    #@ab
    .line 172
    goto :goto_2

    #@ac
    .line 173
    :goto_1
    :try_start_4
    iget-object v2, p0, Lax/bd/v6;->Z:Ljava/lang/Object;

    .line 174
    #@ae
    .line 175
    check-cast v2, Lax/bd/k7;

    .line 176
    #@b0
    .line 177
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 178
    #@b2
    .line 179
    check-cast v2, Lax/bd/d3;

    .line 180
    #@b4
    .line 181
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 182
    #@b6
    .line 183
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 184
    .line 185
    #@b9
    .line 186
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 187
    #@bb
    .line 188
    const-string v3, "Failed to get app instance id"

    .line 189
    #@bd
    .line 190
    invoke-virtual {v2, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 191
    .line 192
    #@c0
    .line 193
    :try_start_5
    iget-object v1, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    .line 194
    #@c2
    .line 195
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 196
    #@c4
    .line 197
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 198
    .line 199
    #@c7
    .line 200
    monitor-exit v0

    #@c8
    .line 201
    :goto_3
    return-void

    #@c9
    .line 202
    :goto_4
    iget-object v2, p0, Lax/bd/v6;->X:Ljava/lang/Object;

    .line 203
    #@cb
    .line 204
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 205
    #@cd
    .line 206
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 207
    .line 208
    #@d0
    .line 209
    throw v1

    #@d1
    .line 210
    :goto_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@d2
    .line 211
    throw v1

    #@d3
    .line 212
    nop

    #@d4
    .line 213
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
