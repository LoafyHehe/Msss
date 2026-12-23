# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 10 registers

.class public final synthetic Lax/bd/r5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/k7;Lax/bd/j6;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/r5;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/r5;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/r5;->Y:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    return-void
.end method

.method public synthetic constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    iput-byte v0, p0, Lax/bd/r5;->q:B

    #@3
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bd/r5;->X:Ljava/lang/Object;

    #@8
    iput-object p2, p0, Lax/bd/r5;->Y:Ljava/lang/Object;

    #@a
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/r5;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/r5;->X:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/r5;->Y:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Lax/bd/k7;

    .line 11
    #@b
    .line 12
    iget-object v3, v2, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 13
    #@d
    .line 14
    iget-object v0, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    check-cast v0, Lax/bd/d3;

    .line 17
    #@11
    .line 18
    if-nez v3, :cond_0

    .line 19
    #@13
    .line 20
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v1, "Failed to send current screen to service"

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    goto :goto_2

    #@20
    .line 33
    :cond_0
    :try_start_0
    check-cast v1, Lax/bd/j6;

    .line 34
    #@22
    .line 35
    if-nez v1, :cond_1

    .line 36
    #@24
    .line 37
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 38
    #@26
    .line 39
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v8

    #@2a
    .line 43
    const-wide/16 v4, 0x0

    .line 44
    #@2c
    .line 45
    const/4 v6, 0x0

    #@2d
    .line 46
    const/4 v7, 0x0

    #@2e
    .line 47
    invoke-interface/range {v3 .. v8}, Lax/bd/e1;->Y(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :catch_0
    move-exception v0

    #@33
    .line 52
    goto :goto_1

    #@34
    .line 53
    :cond_1
    iget-wide v4, v1, Lax/bd/j6;->c:J

    .line 54
    #@36
    .line 55
    iget-object v6, v1, Lax/bd/j6;->a:Ljava/lang/String;

    .line 56
    #@38
    .line 57
    iget-object v7, v1, Lax/bd/j6;->b:Ljava/lang/String;

    .line 58
    #@3a
    .line 59
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v8

    #@40
    .line 65
    invoke-interface/range {v3 .. v8}, Lax/bd/e1;->Y(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    :goto_0
    invoke-virtual {v2}, Lax/bd/k7;->v()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    #@46
    .line 71
    goto :goto_2

    #@47
    .line 72
    :goto_1
    iget-object v1, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 73
    #@49
    .line 74
    check-cast v1, Lax/bd/d3;

    .line 75
    #@4b
    .line 76
    iget-object v1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 77
    #@4d
    .line 78
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 79
    .line 80
    #@50
    .line 81
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 82
    #@52
    .line 83
    const-string v2, "Failed to send current screen to the service"

    .line 84
    #@54
    .line 85
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    #@57
    .line 88
    :goto_2
    return-void

    #@58
    .line 89
    :pswitch_0
    check-cast v1, Lax/bd/z5;

    .line 90
    #@5a
    .line 91
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    check-cast v0, Lax/bd/d3;

    .line 94
    #@5e
    .line 95
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 96
    #@60
    .line 97
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 98
    .line 99
    #@63
    .line 100
    iget-object v0, v0, Lax/bd/k2;->w0:Lax/bd/g2;

    .line 101
    #@65
    .line 102
    invoke-virtual {v0}, Lax/bd/g2;->a()Landroid/os/Bundle;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v7

    #@69
    .line 106
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 107
    #@6b
    .line 108
    check-cast v0, Lax/bd/d3;

    .line 109
    #@6d
    .line 110
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v4

    #@71
    .line 114
    move-object v5, v2

    #@72
    .line 115
    check-cast v5, Ljava/util/concurrent/atomic/AtomicReference;

    .line 116
    #@74
    .line 117
    invoke-virtual {v4}, Lax/bd/x0;->i()V

    .line 118
    .line 119
    #@77
    .line 120
    invoke-virtual {v4}, Lax/bd/d1;->j()V

    .line 121
    .line 122
    #@7a
    .line 123
    const/4 v0, 0x0

    #@7b
    .line 124
    invoke-virtual {v4, v0}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-object v6

    #@7f
    .line 128
    new-instance v3, Lax/bd/y6;

    .line 129
    #@81
    .line 130
    const/4 v8, 0x1

    #@82
    .line 131
    invoke-direct/range {v3 .. v8}, Lax/bd/y6;-><init>(Lax/bd/k7;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 132
    .line 133
    #@85
    .line 134
    invoke-virtual {v4, v3}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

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
        :pswitch_0
    .end packed-switch
.end method
