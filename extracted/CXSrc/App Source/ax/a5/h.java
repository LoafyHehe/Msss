# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 9 registers

.class public final synthetic Lax/a5/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p2, p0, Lax/a5/h;->q:B

    #@2
    iput-object p1, p0, Lax/a5/h;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-byte v0, p0, Lax/a5/h;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/a5/h;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v0, Lcom/jcraft/jsch/ChannelDirectTCPIP;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lcom/jcraft/jsch/ChannelDirectTCPIP;->t()V

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :pswitch_0
    iget-object v0, p0, Lax/a5/h;->X:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v0, Lax/z5/d;

    .line 18
    #@12
    .line 19
    iget-byte v2, v0, Lax/z5/d;->p0:B

    .line 20
    #@14
    .line 21
    if-nez v2, :cond_1

    .line 22
    #@16
    .line 23
    const/4 v2, 0x1

    #@17
    .line 24
    iput-byte v2, v0, Lax/z5/d;->p0:B

    .line 25
    #@19
    .line 26
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v2

    #@1d
    .line 30
    sget-object v3, Lax/z5/d;->v0:Ljava/lang/String;

    .line 31
    #@1f
    .line 32
    new-instance v4, Ljava/lang/StringBuilder;

    .line 33
    #@21
    .line 34
    const-string v5, "onAllConstraintsMet for "

    .line 35
    #@23
    .line 36
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    iget-object v5, v0, Lax/z5/d;->Y:Lax/f6/p;

    .line 40
    #@28
    .line 41
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v4

    #@2f
    .line 48
    invoke-virtual {v2, v3, v4}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    iget-object v2, v0, Lax/z5/d;->Z:Lax/z5/e;

    .line 52
    #@34
    .line 53
    iget-object v2, v2, Lax/z5/e;->Z:Lax/x5/o;

    .line 54
    #@36
    .line 55
    iget-object v3, v0, Lax/z5/d;->u0:Lax/x5/s;

    .line 56
    #@38
    .line 57
    invoke-virtual {v2, v3, v1}, Lax/x5/o;->j(Lax/x5/s;Landroidx/work/WorkerParameters$a;)Z

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v1

    #@3c
    .line 61
    if-eqz v1, :cond_0

    .line 62
    #@3e
    .line 63
    iget-object v1, v0, Lax/z5/d;->Z:Lax/z5/e;

    .line 64
    #@40
    .line 65
    iget-object v1, v1, Lax/z5/e;->Y:Lax/g6/y;

    .line 66
    #@42
    .line 67
    iget-object v2, v0, Lax/z5/d;->Y:Lax/f6/p;

    .line 68
    #@44
    .line 69
    const-string v3, "Starting timer for "

    .line 70
    #@46
    .line 71
    iget-object v4, v1, Lax/g6/y;->d:Ljava/lang/Object;

    .line 72
    #@48
    .line 73
    monitor-enter v4

    #@49
    .line 74
    :try_start_0
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v5

    #@4d
    .line 78
    sget-object v6, Lax/g6/y;->e:Ljava/lang/String;

    .line 79
    #@4f
    .line 80
    new-instance v7, Ljava/lang/StringBuilder;

    .line 81
    #@51
    .line 82
    invoke-direct {v7, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    #@57
    .line 88
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v3

    #@5b
    .line 92
    invoke-virtual {v5, v6, v3}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    #@5e
    .line 95
    invoke-virtual {v1, v2}, Lax/g6/y;->a(Lax/f6/p;)V

    .line 96
    .line 97
    #@61
    .line 98
    new-instance v3, Lax/g6/y$b;

    .line 99
    #@63
    .line 100
    invoke-direct {v3, v1, v2}, Lax/g6/y$b;-><init>(Lax/g6/y;Lax/f6/p;)V

    .line 101
    .line 102
    #@66
    .line 103
    iget-object v5, v1, Lax/g6/y;->b:Ljava/util/HashMap;

    .line 104
    #@68
    .line 105
    invoke-virtual {v5, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    #@6b
    .line 108
    iget-object v5, v1, Lax/g6/y;->c:Ljava/util/HashMap;

    .line 109
    #@6d
    .line 110
    invoke-virtual {v5, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    #@70
    .line 113
    iget-object v0, v1, Lax/g6/y;->a:Lax/g6/h;

    .line 114
    #@72
    .line 115
    iget-object v0, v0, Lax/g6/h;->a:Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    check-cast v0, Landroid/os/Handler;

    .line 118
    #@76
    .line 119
    const-wide/32 v1, 0x927c0

    .line 120
    .line 121
    #@79
    .line 122
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 123
    .line 124
    #@7c
    .line 125
    monitor-exit v4

    #@7d
    .line 126
    goto :goto_0

    #@7e
    .line 127
    :catchall_0
    move-exception v0

    #@7f
    .line 128
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@80
    .line 129
    throw v0

    #@81
    .line 130
    :cond_0
    invoke-virtual {v0}, Lax/z5/d;->b()V

    .line 131
    .line 132
    #@84
    .line 133
    goto :goto_0

    #@85
    .line 134
    :cond_1
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 135
    .line 136
    #@88
    .line 137
    move-result-object v1

    #@89
    .line 138
    sget-object v2, Lax/z5/d;->v0:Ljava/lang/String;

    .line 139
    #@8b
    .line 140
    new-instance v3, Ljava/lang/StringBuilder;

    .line 141
    #@8d
    .line 142
    const-string v4, "Already started work for "

    .line 143
    #@8f
    .line 144
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    #@92
    .line 147
    iget-object v0, v0, Lax/z5/d;->Y:Lax/f6/p;

    .line 148
    #@94
    .line 149
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    #@97
    .line 152
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object v0

    #@9b
    .line 156
    invoke-virtual {v1, v2, v0}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    #@9e
    .line 159
    :goto_0
    return-void

    #@9f
    .line 160
    :pswitch_1
    iget-object v0, p0, Lax/a5/h;->X:Ljava/lang/Object;

    .line 161
    #@a1
    .line 162
    check-cast v0, Lax/u2/r;

    .line 163
    #@a3
    .line 164
    invoke-static {v0}, Lax/u2/r;->E(Lax/u2/r;)V

    .line 165
    .line 166
    #@a6
    .line 167
    return-void

    #@a7
    .line 168
    :pswitch_2
    iget-object v0, p0, Lax/a5/h;->X:Ljava/lang/Object;

    .line 169
    #@a9
    .line 170
    check-cast v0, Lax/i3/g0$a;

    .line 171
    #@ab
    .line 172
    invoke-interface {v0}, Lax/i3/g0$a;->e()V

    .line 173
    .line 174
    #@ae
    .line 175
    return-void

    #@af
    .line 176
    :pswitch_3
    iget-object v0, p0, Lax/a5/h;->X:Ljava/lang/Object;

    .line 177
    #@b1
    .line 178
    check-cast v0, Landroidx/activity/ComponentActivity$e;

    .line 179
    #@b3
    .line 180
    iget-object v2, v0, Landroidx/activity/ComponentActivity$e;->X:Ljava/lang/Runnable;

    .line 181
    #@b5
    .line 182
    if-eqz v2, :cond_2

    .line 183
    #@b7
    .line 184
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 185
    .line 186
    #@ba
    .line 187
    iput-object v1, v0, Landroidx/activity/ComponentActivity$e;->X:Ljava/lang/Runnable;

    .line 188
    #@bc
    .line 189
    :cond_2
    return-void

    #@bd
    .line 190
    :pswitch_4
    iget-object v0, p0, Lax/a5/h;->X:Ljava/lang/Object;

    .line 191
    #@bf
    .line 192
    check-cast v0, Landroid/content/Context;

    .line 193
    #@c1
    .line 194
    new-instance v1, Lax/z4/e;

    .line 195
    #@c3
    .line 196
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 197
    .line 198
    #@c6
    .line 199
    sget-object v2, Landroidx/profileinstaller/c;->a:Landroidx/profileinstaller/c$a;

    .line 200
    #@c8
    .line 201
    const/4 v3, 0x0

    #@c9
    .line 202
    invoke-static {v0, v1, v2, v3}, Landroidx/profileinstaller/c;->b(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/c$c;Z)V

    .line 203
    .line 204
    #@cc
    .line 205
    return-void

    #@cd
    .line 206
    nop

    #@ce
    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
