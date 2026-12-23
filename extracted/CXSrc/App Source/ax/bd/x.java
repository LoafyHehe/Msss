# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/bd/x;->q:B

    #@2
    iput-object p2, p0, Lax/bd/x;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/x;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/x;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/bd/x;->Y:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    check-cast v0, Lax/bd/j7;

    .line 11
    #@b
    .line 12
    monitor-enter v0

    #@c
    .line 13
    :try_start_0
    iput-boolean v2, v0, Lax/bd/j7;->q:Z

    .line 14
    #@e
    .line 15
    iget-object v1, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1}, Lax/bd/k7;->z()Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    if-nez v2, :cond_0

    .line 22
    #@16
    .line 23
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    check-cast v2, Lax/bd/d3;

    .line 26
    #@1a
    .line 27
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 28
    #@1c
    .line 29
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 33
    #@21
    .line 34
    const-string v3, "Connected to service"

    .line 35
    #@23
    .line 36
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    iget-object v2, p0, Lax/bd/x;->X:Ljava/lang/Object;

    .line 40
    #@28
    .line 41
    check-cast v2, Lax/bd/e1;

    .line 42
    #@2a
    .line 43
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 44
    .line 45
    #@2d
    .line 46
    iput-object v2, v1, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v1}, Lax/bd/k7;->v()V

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v1}, Lax/bd/k7;->x()V

    .line 52
    .line 53
    #@35
    .line 54
    goto :goto_0

    #@36
    .line 55
    :catchall_0
    move-exception v1

    #@37
    .line 56
    goto :goto_1

    #@38
    .line 57
    :cond_0
    :goto_0
    monitor-exit v0

    #@39
    .line 58
    return-void

    #@3a
    .line 59
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@3b
    .line 60
    throw v1

    #@3c
    .line 61
    :pswitch_0
    iget-object v0, p0, Lax/bd/x;->Y:Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    check-cast v0, Lax/bd/k7;

    .line 64
    #@40
    .line 65
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 66
    #@42
    .line 67
    check-cast v1, Lax/bd/d3;

    .line 68
    #@44
    .line 69
    iget-object v2, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 70
    #@46
    .line 71
    if-nez v2, :cond_1

    .line 72
    #@48
    .line 73
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 74
    #@4a
    .line 75
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 76
    .line 77
    #@4d
    .line 78
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 79
    #@4f
    .line 80
    const-string v1, "Failed to reset data on the service: not connected to service"

    .line 81
    #@51
    .line 82
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    goto :goto_3

    #@55
    .line 86
    :cond_1
    :try_start_1
    iget-object v3, p0, Lax/bd/x;->X:Ljava/lang/Object;

    .line 87
    #@57
    .line 88
    check-cast v3, Lax/bd/l9;

    .line 89
    #@59
    .line 90
    invoke-interface {v2, v3}, Lax/bd/e1;->f0(Lax/bd/l9;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 91
    .line 92
    #@5c
    .line 93
    goto :goto_2

    #@5d
    .line 94
    :catch_0
    move-exception v2

    #@5e
    .line 95
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 96
    #@60
    .line 97
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 98
    .line 99
    #@63
    .line 100
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 101
    #@65
    .line 102
    const-string v3, "Failed to reset data on the service: remote exception"

    .line 103
    #@67
    .line 104
    invoke-virtual {v1, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    #@6a
    .line 107
    :goto_2
    invoke-virtual {v0}, Lax/bd/k7;->v()V

    .line 108
    .line 109
    #@6d
    .line 110
    :goto_3
    return-void

    #@6e
    .line 111
    :pswitch_1
    iget-object v0, p0, Lax/bd/x;->Y:Ljava/lang/Object;

    .line 112
    #@70
    .line 113
    check-cast v0, Lax/bd/z5;

    .line 114
    #@72
    .line 115
    iget-object v2, p0, Lax/bd/x;->X:Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    check-cast v2, Ljava/lang/Boolean;

    .line 118
    #@76
    .line 119
    invoke-virtual {v0, v2, v1}, Lax/bd/z5;->y(Ljava/lang/Boolean;Z)V

    .line 120
    .line 121
    #@79
    .line 122
    return-void

    #@7a
    .line 123
    :pswitch_2
    iget-object v0, p0, Lax/bd/x;->X:Ljava/lang/Object;

    .line 124
    #@7c
    .line 125
    check-cast v0, Lax/bd/h4;

    .line 126
    #@7e
    .line 127
    invoke-interface {v0}, Lax/bd/h4;->d()Lax/a0/c;

    .line 128
    .line 129
    #@81
    .line 130
    invoke-static {}, Lax/a0/c;->o()Z

    .line 131
    .line 132
    #@84
    .line 133
    move-result v3

    #@85
    .line 134
    if-eqz v3, :cond_2

    .line 135
    #@87
    .line 136
    invoke-interface {v0}, Lax/bd/h4;->c()Lax/bd/z2;

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-object v0

    #@8b
    .line 140
    invoke-virtual {v0, p0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 141
    .line 142
    #@8e
    .line 143
    goto :goto_5

    #@8f
    .line 144
    :cond_2
    iget-object v0, p0, Lax/bd/x;->Y:Ljava/lang/Object;

    .line 145
    #@91
    .line 146
    check-cast v0, Lax/bd/y;

    .line 147
    #@93
    .line 148
    iget-wide v3, v0, Lax/bd/y;->c:J

    .line 149
    #@95
    .line 150
    const-wide/16 v5, 0x0

    .line 151
    #@97
    .line 152
    cmp-long v7, v3, v5

    .line 153
    #@99
    .line 154
    if-eqz v7, :cond_3

    .line 155
    #@9b
    .line 156
    goto :goto_4

    #@9c
    .line 157
    :cond_3
    const/4 v1, 0x0

    #@9d
    .line 158
    :goto_4
    iput-wide v5, v0, Lax/bd/y;->c:J

    .line 159
    #@9f
    .line 160
    if-eqz v1, :cond_4

    .line 161
    #@a1
    .line 162
    invoke-virtual {v0}, Lax/bd/y;->a()V

    .line 163
    .line 164
    #@a4
    .line 165
    :cond_4
    :goto_5
    return-void

    #@a5
    .line 166
    nop

    #@a6
    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
