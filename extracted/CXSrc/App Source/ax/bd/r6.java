# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 2 methods • 0 annotations • max 11 registers

.class public final Lax/bd/r6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Lax/bd/l9;

.field public final synthetic Z:Z

.field public final synthetic n0:Lax/xc/i1;

.field public final synthetic o0:Lax/bd/k7;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/k7;Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;ZLax/xc/i1;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/r6;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/r6;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/r6;->Y:Lax/bd/l9;

    .line 9
    #@9
    .line 10
    iput-boolean p5, p0, Lax/bd/r6;->Z:Z

    .line 11
    #@b
    .line 12
    iput-object p6, p0, Lax/bd/r6;->n0:Lax/xc/i1;

    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/r6;->o0:Lax/bd/k7;

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/r6;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/r6;->n0:Lax/xc/i1;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/r6;->o0:Lax/bd/k7;

    .line 6
    #@6
    .line 7
    iget-object v3, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v3, Lax/bd/d3;

    .line 10
    #@a
    .line 11
    new-instance v4, Landroid/os/Bundle;

    .line 12
    #@c
    .line 13
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    :try_start_0
    iget-object v5, v2, Lax/bd/k7;->Z:Lax/bd/e1;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    #@11
    .line 18
    iget-object v6, p0, Lax/bd/r6;->X:Ljava/lang/String;

    .line 19
    #@13
    .line 20
    if-nez v5, :cond_0

    .line 21
    #@15
    .line 22
    :try_start_1
    iget-object v2, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 23
    #@17
    .line 24
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 28
    #@1c
    .line 29
    const-string v5, "Failed to get user properties; not connected to service"

    .line 30
    #@1e
    .line 31
    invoke-virtual {v2, v5, v0, v6}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v0, v3, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 35
    #@23
    .line 36
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {v0, v1, v4}, Lax/bd/j9;->X(Lax/xc/i1;Landroid/os/Bundle;)V

    .line 40
    .line 41
    #@29
    .line 42
    return-void

    #@2a
    .line 43
    :catchall_0
    move-exception v0

    #@2b
    .line 44
    goto/16 :goto_3

    .line 45
    #@2d
    .line 46
    :catch_0
    move-exception v2

    #@2e
    .line 47
    goto :goto_2

    #@2f
    .line 48
    :cond_0
    :try_start_2
    iget-object v7, p0, Lax/bd/r6;->Y:Lax/bd/l9;

    .line 49
    #@31
    .line 50
    iget-boolean v8, p0, Lax/bd/r6;->Z:Z

    .line 51
    #@33
    .line 52
    invoke-interface {v5, v0, v6, v8, v7}, Lax/bd/e1;->a1(Ljava/lang/String;Ljava/lang/String;ZLax/bd/l9;)Ljava/util/List;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v5

    #@37
    .line 56
    new-instance v6, Landroid/os/Bundle;

    .line 57
    #@39
    .line 58
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 59
    .line 60
    #@3c
    .line 61
    if-nez v5, :cond_1

    .line 62
    #@3e
    .line 63
    goto :goto_1

    #@3f
    .line 64
    :cond_1
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v5

    #@43
    .line 68
    :cond_2
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v7

    #@47
    .line 72
    if-eqz v7, :cond_5

    .line 73
    #@49
    .line 74
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v7

    #@4d
    .line 78
    check-cast v7, Lax/bd/f9;

    .line 79
    #@4f
    .line 80
    iget-object v8, v7, Lax/bd/f9;->n0:Ljava/lang/String;
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 81
    #@51
    .line 82
    iget-object v9, v7, Lax/bd/f9;->X:Ljava/lang/String;

    .line 83
    #@53
    .line 84
    if-eqz v8, :cond_3

    .line 85
    #@55
    .line 86
    :try_start_3
    invoke-virtual {v6, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    #@58
    .line 89
    goto :goto_0

    #@59
    .line 90
    :cond_3
    iget-object v8, v7, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 91
    #@5b
    .line 92
    if-eqz v8, :cond_4

    .line 93
    #@5d
    .line 94
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 95
    .line 96
    #@60
    .line 97
    move-result-wide v7

    #@61
    .line 98
    invoke-virtual {v6, v9, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 99
    .line 100
    #@64
    .line 101
    goto :goto_0

    #@65
    .line 102
    :cond_4
    iget-object v7, v7, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 103
    #@67
    .line 104
    if-eqz v7, :cond_2

    .line 105
    #@69
    .line 106
    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-wide v7

    #@6d
    .line 110
    invoke-virtual {v6, v9, v7, v8}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 111
    .line 112
    #@70
    .line 113
    goto :goto_0

    #@71
    .line 114
    :cond_5
    :goto_1
    :try_start_4
    invoke-virtual {v2}, Lax/bd/k7;->v()V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 115
    .line 116
    #@74
    .line 117
    iget-object v0, v3, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 118
    #@76
    .line 119
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 120
    .line 121
    #@79
    .line 122
    invoke-virtual {v0, v1, v6}, Lax/bd/j9;->X(Lax/xc/i1;Landroid/os/Bundle;)V

    .line 123
    .line 124
    #@7c
    .line 125
    return-void

    #@7d
    .line 126
    :catchall_1
    move-exception v0

    #@7e
    .line 127
    move-object v4, v6

    #@7f
    .line 128
    goto :goto_3

    #@80
    .line 129
    :catch_1
    move-exception v2

    #@81
    .line 130
    move-object v4, v6

    #@82
    .line 131
    :goto_2
    :try_start_5
    iget-object v5, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 132
    #@84
    .line 133
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 134
    .line 135
    #@87
    .line 136
    iget-object v5, v5, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 137
    #@89
    .line 138
    const-string v6, "Failed to get user properties; remote exception"

    .line 139
    #@8b
    .line 140
    invoke-virtual {v5, v6, v0, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 141
    .line 142
    #@8e
    .line 143
    iget-object v0, v3, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 144
    #@90
    .line 145
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 146
    .line 147
    #@93
    .line 148
    invoke-virtual {v0, v1, v4}, Lax/bd/j9;->X(Lax/xc/i1;Landroid/os/Bundle;)V

    .line 149
    .line 150
    #@96
    .line 151
    return-void

    #@97
    .line 152
    :goto_3
    iget-object v2, v3, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 153
    #@99
    .line 154
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 155
    .line 156
    #@9c
    .line 157
    invoke-virtual {v2, v1, v4}, Lax/bd/j9;->X(Lax/xc/i1;Landroid/os/Bundle;)V

    .line 158
    .line 159
    #@9f
    .line 160
    throw v0
.end method
