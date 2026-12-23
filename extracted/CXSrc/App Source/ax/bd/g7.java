# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 8 registers

.class public final synthetic Lax/bd/g7;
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
    iput-byte p2, p0, Lax/bd/g7;->q:B

    #@2
    iput-object p1, p0, Lax/bd/g7;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/g7;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/g7;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/wc/u;

    .line 9
    #@9
    .line 10
    new-instance v1, Lax/bd/c2;

    .line 11
    #@b
    .line 12
    const/4 v2, 0x2

    #@c
    .line 13
    invoke-direct {v1, v0, v2}, Lax/bd/c2;-><init>(Ljava/lang/Object;B)V

    .line 14
    .line 15
    #@f
    .line 16
    iget-object v0, v0, Lax/wc/u;->d:Ljava/util/concurrent/Executor;

    .line 17
    #@11
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    :pswitch_0
    iget-object v0, p0, Lax/bd/g7;->X:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v0, Lax/fd/r;

    .line 25
    #@19
    .line 26
    iget-object v0, v0, Lax/fd/r;->X:Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    monitor-enter v0

    #@1c
    .line 29
    :try_start_0
    iget-object v1, p0, Lax/bd/g7;->X:Ljava/lang/Object;

    .line 30
    #@1e
    .line 31
    check-cast v1, Lax/fd/r;

    .line 32
    #@20
    .line 33
    iget-object v1, v1, Lax/fd/r;->Y:Lax/fd/c;

    .line 34
    #@22
    .line 35
    invoke-interface {v1}, Lax/fd/c;->c()V

    .line 36
    .line 37
    #@25
    .line 38
    monitor-exit v0

    #@26
    .line 39
    return-void

    #@27
    .line 40
    :catchall_0
    move-exception v1

    #@28
    .line 41
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@29
    .line 42
    throw v1

    #@2a
    .line 43
    :pswitch_1
    iget-object v0, p0, Lax/bd/g7;->X:Ljava/lang/Object;

    .line 44
    #@2c
    .line 45
    check-cast v0, Lax/bd/d3;

    .line 46
    #@2e
    .line 47
    iget-object v1, v0, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 48
    #@30
    .line 49
    iget-object v2, v0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 50
    #@32
    .line 51
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 52
    .line 53
    #@35
    .line 54
    invoke-virtual {v1}, Lax/bd/f4;->i()V

    .line 55
    .line 56
    #@38
    .line 57
    invoke-virtual {v1}, Lax/bd/j9;->F()J

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-wide v3

    #@3c
    .line 61
    const-wide/16 v5, 0x1

    .line 62
    #@3e
    .line 63
    cmp-long v1, v3, v5

    .line 64
    #@40
    .line 65
    if-nez v1, :cond_1

    .line 66
    #@42
    .line 67
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 68
    .line 69
    #@45
    .line 70
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 71
    .line 72
    #@48
    .line 73
    iget-object v0, v2, Lax/bd/z5;->u0:Lax/bd/t4;

    .line 74
    #@4a
    .line 75
    if-eqz v0, :cond_0

    .line 76
    #@4c
    .line 77
    invoke-virtual {v0}, Lax/bd/y;->c()V

    .line 78
    .line 79
    #@4f
    .line 80
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 81
    #@51
    .line 82
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 83
    .line 84
    #@54
    .line 85
    new-instance v1, Lax/bd/h7;

    .line 86
    #@56
    .line 87
    const/4 v3, 0x1

    #@57
    .line 88
    invoke-direct {v1, v2, v3}, Lax/bd/h7;-><init>(Lax/bd/d1;B)V

    .line 89
    .line 90
    #@5a
    .line 91
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 92
    .line 93
    #@5d
    .line 94
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 95
    .line 96
    #@60
    .line 97
    goto :goto_0

    #@61
    .line 98
    :cond_1
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 99
    #@63
    .line 100
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 101
    .line 102
    #@66
    .line 103
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 104
    #@68
    .line 105
    const-string v1, "registerTrigger called but app not eligible"

    .line 106
    #@6a
    .line 107
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 108
    .line 109
    #@6d
    .line 110
    :goto_0
    return-void

    #@6e
    .line 111
    :pswitch_2
    iget-object v0, p0, Lax/bd/g7;->X:Ljava/lang/Object;

    .line 112
    #@70
    .line 113
    check-cast v0, Lax/bd/i7;

    .line 114
    #@72
    .line 115
    iget-object v0, v0, Lax/bd/i7;->X:Lax/bd/j7;

    .line 116
    #@74
    .line 117
    iget-object v0, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 118
    #@76
    .line 119
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 120
    #@78
    .line 121
    check-cast v1, Lax/bd/d3;

    .line 122
    #@7a
    .line 123
    iget-object v1, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 124
    #@7c
    .line 125
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 126
    .line 127
    #@7f
    .line 128
    new-instance v2, Lax/bd/h7;

    .line 129
    #@81
    .line 130
    const/4 v3, 0x0

    #@82
    .line 131
    invoke-direct {v2, v0, v3}, Lax/bd/h7;-><init>(Lax/bd/d1;B)V

    .line 132
    .line 133
    #@85
    .line 134
    invoke-virtual {v1, v2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 135
    .line 136
    #@88
    .line 137
    return-void

    #@89
    .line 138
    nop

    #@8a
    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
