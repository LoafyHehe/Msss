# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 11 registers

.class public final Lax/bd/w6;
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
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p4, p0, Lax/bd/w6;->q:B

    #@2
    iput-object p2, p0, Lax/bd/w6;->X:Ljava/lang/Object;

    #@4
    iput-object p3, p0, Lax/bd/w6;->Y:Ljava/lang/Object;

    #@6
    iput-object p1, p0, Lax/bd/w6;->Z:Ljava/lang/Object;

    #@8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@b
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/w6;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/w6;->Y:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/w6;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/bd/w6;->Z:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    #@b
    .line 12
    check-cast v3, Landroidx/appcompat/app/AlertController;

    .line 13
    #@d
    .line 14
    iget-object v0, v3, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 15
    #@f
    .line 16
    check-cast v2, Landroid/view/View;

    .line 17
    #@11
    .line 18
    check-cast v1, Landroid/view/View;

    .line 19
    #@13
    .line 20
    invoke-static {v0, v2, v1}, Landroidx/appcompat/app/AlertController;->b(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :pswitch_0
    const-string v0, "Failed to get app instance id"

    .line 25
    #@19
    .line 26
    check-cast v1, Lax/xc/i1;

    .line 27
    #@1b
    .line 28
    check-cast v3, Lax/bd/k7;

    .line 29
    #@1d
    .line 30
    iget-object v4, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    check-cast v4, Lax/bd/d3;

    .line 33
    #@21
    .line 34
    const/4 v5, 0x0

    #@22
    .line 35
    :try_start_0
    iget-object v6, v4, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 36
    #@24
    .line 37
    iget-object v7, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 38
    #@26
    .line 39
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-virtual {v6}, Lax/bd/k2;->p()Lax/bd/l4;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v8

    #@2d
    .line 46
    sget-object v9, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v8, v9}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v8

    #@33
    .line 52
    if-nez v8, :cond_0

    .line 53
    #@35
    .line 54
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 55
    .line 56
    #@38
    .line 57
    iget-object v2, v7, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 58
    #@3a
    .line 59
    const-string v3, "Analytics storage consent denied; will not get app instance id"

    .line 60
    #@3c
    .line 61
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 62
    .line 63
    #@3f
    .line 64
    iget-object v2, v4, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 65
    #@41
    .line 66
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 67
    .line 68
    #@44
    .line 69
    iget-object v2, v2, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 70
    #@46
    .line 71
    invoke-virtual {v2, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 72
    .line 73
    #@49
    .line 74
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v2, v6, Lax/bd/k2;->p0:Lax/bd/j2;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v2, v5}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 80
    .line 81
    #@51
    .line 82
    goto :goto_0

    #@52
    .line 83
    :catchall_0
    move-exception v0

    #@53
    .line 84
    goto :goto_5

    #@54
    .line 85
    :catch_0
    move-exception v2

    #@55
    .line 86
    goto :goto_2

    #@56
    .line 87
    :cond_0
    iget-object v8, v3, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 88
    #@58
    .line 89
    if-nez v8, :cond_1

    .line 90
    #@5a
    .line 91
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 92
    .line 93
    #@5d
    .line 94
    iget-object v2, v7, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 95
    #@5f
    .line 96
    invoke-virtual {v2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    #@62
    .line 99
    :goto_0
    iget-object v0, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 100
    #@64
    .line 101
    :goto_1
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 102
    .line 103
    #@67
    .line 104
    invoke-virtual {v0, v5, v1}, Lax/bd/j9;->S(Ljava/lang/String;Lax/xc/i1;)V

    .line 105
    .line 106
    #@6a
    .line 107
    goto :goto_4

    #@6b
    .line 108
    :cond_1
    :try_start_1
    check-cast v2, Lax/bd/l9;

    .line 109
    #@6d
    .line 110
    invoke-interface {v8, v2}, Lax/bd/e1;->f1(Lax/bd/l9;)Ljava/lang/String;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v5

    #@71
    .line 114
    if-eqz v5, :cond_2

    .line 115
    #@73
    .line 116
    iget-object v2, v4, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 117
    #@75
    .line 118
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 119
    .line 120
    #@78
    .line 121
    iget-object v2, v2, Lax/bd/z5;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 122
    #@7a
    .line 123
    invoke-virtual {v2, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 124
    .line 125
    #@7d
    .line 126
    invoke-static {v6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 127
    .line 128
    #@80
    .line 129
    iget-object v2, v6, Lax/bd/k2;->p0:Lax/bd/j2;

    .line 130
    #@82
    .line 131
    invoke-virtual {v2, v5}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 132
    .line 133
    #@85
    .line 134
    :cond_2
    invoke-virtual {v3}, Lax/bd/k7;->v()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 135
    .line 136
    #@88
    .line 137
    goto :goto_3

    #@89
    .line 138
    :goto_2
    :try_start_2
    iget-object v3, v4, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 139
    #@8b
    .line 140
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 141
    .line 142
    #@8e
    .line 143
    iget-object v3, v3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 144
    #@90
    .line 145
    invoke-virtual {v3, v2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    .line 147
    #@93
    .line 148
    :goto_3
    iget-object v0, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 149
    #@95
    .line 150
    goto :goto_1

    #@96
    .line 151
    :goto_4
    return-void

    #@97
    .line 152
    :goto_5
    iget-object v2, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 153
    #@99
    .line 154
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 155
    .line 156
    #@9c
    .line 157
    invoke-virtual {v2, v5, v1}, Lax/bd/j9;->S(Ljava/lang/String;Lax/xc/i1;)V

    .line 158
    .line 159
    #@9f
    .line 160
    throw v0

    #@a0
    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
