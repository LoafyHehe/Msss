# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/bd/j5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/j5;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/j5;->X:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 15
    iput-byte p3, p0, Lax/bd/j5;->q:B

    #@2
    iput-object p1, p0, Lax/bd/j5;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/j5;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/j5;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/e4;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 11
    #@b
    .line 12
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v1, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast v1, Lax/bd/h;

    .line 18
    #@12
    .line 19
    iget-object v2, v1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 20
    #@14
    .line 21
    invoke-virtual {v2}, Lax/bd/f9;->k()Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v2

    #@18
    .line 25
    if-nez v2, :cond_0

    .line 26
    #@1a
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    #@1d
    .line 30
    iget-object v2, v1, Lax/bd/h;->q:Ljava/lang/String;

    .line 31
    #@1f
    .line 32
    invoke-static {v2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v0, v2}, Lax/bd/b9;->O(Ljava/lang/String;)Lax/bd/l9;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v2

    #@26
    .line 39
    if-eqz v2, :cond_1

    .line 40
    #@28
    .line 41
    invoke-virtual {v0, v1, v2}, Lax/bd/b9;->Z(Lax/bd/h;Lax/bd/l9;)V

    .line 42
    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v2, v1, Lax/bd/h;->q:Ljava/lang/String;

    .line 49
    #@31
    .line 50
    invoke-static {v2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {v0, v2}, Lax/bd/b9;->O(Ljava/lang/String;)Lax/bd/l9;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v2

    #@38
    .line 57
    if-eqz v2, :cond_1

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0, v1, v2}, Lax/bd/b9;->Y(Lax/bd/h;Lax/bd/l9;)V

    .line 60
    .line 61
    #@3d
    .line 62
    :cond_1
    :goto_0
    return-void

    #@3e
    .line 63
    :pswitch_0
    iget-object v0, p0, Lax/bd/j5;->X:Ljava/lang/Object;

    .line 64
    #@40
    .line 65
    check-cast v0, Lax/bd/z5;

    .line 66
    #@42
    .line 67
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    check-cast v0, Lax/bd/d3;

    .line 70
    #@46
    .line 71
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v0

    #@4a
    .line 75
    const/4 v1, 0x1

    #@4b
    .line 76
    new-array v1, v1, [Lax/bd/i6;

    .line 77
    #@4d
    .line 78
    sget-object v2, Lax/bd/i6;->n0:Lax/bd/i6;

    .line 79
    #@4f
    .line 80
    const/4 v3, 0x0

    #@50
    .line 81
    aput-object v2, v1, v3

    .line 82
    #@52
    .line 83
    invoke-static {v1}, Lax/bd/j8;->k([Lax/bd/i6;)Lax/bd/j8;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v1

    #@56
    .line 87
    iget-object v2, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    .line 88
    #@58
    .line 89
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 90
    #@5a
    .line 91
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 92
    .line 93
    #@5d
    .line 94
    invoke-virtual {v0}, Lax/bd/d1;->j()V

    .line 95
    .line 96
    #@60
    .line 97
    invoke-virtual {v0, v3}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object v3

    #@64
    .line 101
    new-instance v4, Lax/bd/g5;

    .line 102
    #@66
    .line 103
    invoke-direct {v4, v0, v2, v3, v1}, Lax/bd/g5;-><init>(Lax/bd/k7;Ljava/util/concurrent/atomic/AtomicReference;Lax/bd/l9;Lax/bd/j8;)V

    .line 104
    .line 105
    #@69
    .line 106
    invoke-virtual {v0, v4}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 107
    .line 108
    #@6c
    .line 109
    return-void

    #@6d
    .line 110
    :pswitch_1
    iget-object v0, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    .line 111
    #@6f
    .line 112
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 113
    #@71
    .line 114
    monitor-enter v0

    #@72
    .line 115
    :try_start_0
    iget-object v1, p0, Lax/bd/j5;->X:Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    check-cast v1, Lax/bd/z5;

    .line 118
    #@76
    .line 119
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 120
    #@78
    .line 121
    check-cast v1, Lax/bd/d3;

    .line 122
    #@7a
    .line 123
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 124
    #@7c
    .line 125
    invoke-virtual {v1}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object v1

    #@80
    .line 129
    invoke-virtual {v1}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v1

    #@84
    .line 133
    sget-object v3, Lax/bd/a1;->e0:Lax/bd/z0;

    .line 134
    #@86
    .line 135
    invoke-virtual {v2, v1, v3}, Lax/bd/l;->q(Ljava/lang/String;Lax/bd/z0;)I

    .line 136
    .line 137
    #@89
    .line 138
    move-result v1

    #@8a
    .line 139
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object v1

    #@8e
    .line 143
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 144
    .line 145
    #@91
    .line 146
    :try_start_1
    iget-object v1, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    .line 147
    #@93
    .line 148
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 149
    #@95
    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 151
    .line 152
    #@98
    .line 153
    monitor-exit v0

    #@99
    .line 154
    return-void

    #@9a
    .line 155
    :catchall_0
    move-exception v1

    #@9b
    .line 156
    goto :goto_1

    #@9c
    .line 157
    :catchall_1
    move-exception v1

    #@9d
    .line 158
    iget-object v2, p0, Lax/bd/j5;->Y:Ljava/lang/Object;

    .line 159
    #@9f
    .line 160
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 161
    #@a1
    .line 162
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 163
    .line 164
    #@a4
    .line 165
    throw v1

    #@a5
    .line 166
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@a6
    .line 167
    throw v1

    #@a7
    .line 168
    nop

    #@a8
    .line 169
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
