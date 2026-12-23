# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 4 methods • 0 annotations • max 5 registers

.class public final Lax/bd/l2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(Lax/bd/m2;Lax/xc/p0;Lax/bd/m2;)V
    .locals 0

    #@0
    const/4 p3, 0x0

    #@1
    iput-byte p3, p0, Lax/bd/l2;->q:B

    #@3
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    #@8
    iput-object p1, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    #@a
    return-void
.end method

.method public constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/l2;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p2, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 16
    iput-byte p3, p0, Lax/bd/l2;->q:B

    #@2
    iput-object p1, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/l2;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/q0/e$a;

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v1, Landroid/graphics/Typeface;

    .line 13
    #@d
    .line 14
    iget-object v0, v0, Lax/q0/e$a;->a:Lax/p0/g$e;

    .line 15
    #@f
    .line 16
    if-eqz v0, :cond_0

    .line 17
    #@11
    .line 18
    invoke-virtual {v0, v1}, Lax/p0/g$e;->c(Landroid/graphics/Typeface;)V

    .line 19
    .line 20
    #@14
    .line 21
    :cond_0
    return-void

    #@15
    .line 22
    :pswitch_0
    iget-object v0, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v0, Lax/bd/q7;

    .line 25
    #@19
    .line 26
    iget-object v1, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    check-cast v1, Landroid/app/job/JobParameters;

    .line 29
    #@1d
    .line 30
    const-string v2, "FA"

    .line 31
    #@1f
    .line 32
    const-string v3, "[sgtm] AppMeasurementJobService processed last Scion upload request."

    .line 33
    #@21
    .line 34
    invoke-static {v2, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    #@24
    .line 37
    iget-object v0, v0, Lax/bd/q7;->a:Landroid/app/Service;

    .line 38
    #@26
    .line 39
    check-cast v0, Lax/bd/n7;

    .line 40
    #@28
    .line 41
    invoke-interface {v0, v1}, Lax/bd/n7;->c(Landroid/app/job/JobParameters;)V

    .line 42
    .line 43
    #@2b
    .line 44
    return-void

    #@2c
    .line 45
    :pswitch_1
    iget-object v0, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 46
    #@2e
    .line 47
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    #@30
    .line 49
    monitor-enter v0

    #@31
    .line 50
    :try_start_0
    iget-object v1, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    .line 51
    #@33
    .line 52
    check-cast v1, Lax/bd/z5;

    .line 53
    #@35
    .line 54
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 55
    #@37
    .line 56
    check-cast v1, Lax/bd/d3;

    .line 57
    #@39
    .line 58
    iget-object v2, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 59
    #@3b
    .line 60
    invoke-virtual {v1}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v1

    #@3f
    .line 64
    invoke-virtual {v1}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v1

    #@43
    .line 68
    sget-object v3, Lax/bd/a1;->d0:Lax/bd/z0;

    .line 69
    #@45
    .line 70
    invoke-virtual {v2, v1, v3}, Lax/bd/l;->p(Ljava/lang/String;Lax/bd/z0;)J

    .line 71
    .line 72
    #@48
    .line 73
    move-result-wide v1

    #@49
    .line 74
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v1

    #@4d
    .line 78
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 79
    .line 80
    #@50
    .line 81
    :try_start_1
    iget-object v1, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 82
    #@52
    .line 83
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 84
    #@54
    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 86
    .line 87
    #@57
    .line 88
    monitor-exit v0

    #@58
    .line 89
    return-void

    #@59
    .line 90
    :catchall_0
    move-exception v1

    #@5a
    .line 91
    goto :goto_0

    #@5b
    .line 92
    :catchall_1
    move-exception v1

    #@5c
    .line 93
    iget-object v2, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 94
    #@5e
    .line 95
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 96
    #@60
    .line 97
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 98
    .line 99
    #@63
    .line 100
    throw v1

    #@64
    .line 101
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@65
    .line 102
    throw v1

    #@66
    .line 103
    :pswitch_2
    iget-object v0, p0, Lax/bd/l2;->Y:Ljava/lang/Object;

    .line 104
    #@68
    .line 105
    check-cast v0, Lax/bd/m2;

    .line 106
    #@6a
    .line 107
    iget-object v1, v0, Lax/bd/m2;->X:Lax/bd/n2;

    .line 108
    #@6c
    .line 109
    iget-object v1, v1, Lax/bd/n2;->a:Lax/bd/d3;

    .line 110
    #@6e
    .line 111
    iget-object v2, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 112
    #@70
    .line 113
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 114
    .line 115
    #@73
    .line 116
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    .line 117
    .line 118
    #@76
    .line 119
    new-instance v2, Landroid/os/Bundle;

    .line 120
    #@78
    .line 121
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 122
    .line 123
    #@7b
    .line 124
    const-string v3, "package_name"

    .line 125
    #@7d
    .line 126
    iget-object v0, v0, Lax/bd/m2;->q:Ljava/lang/String;

    .line 127
    #@7f
    .line 128
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    #@82
    .line 131
    iget-object v0, p0, Lax/bd/l2;->X:Ljava/lang/Object;

    .line 132
    #@84
    .line 133
    check-cast v0, Lax/xc/p0;

    .line 134
    #@86
    .line 135
    :try_start_2
    invoke-interface {v0, v2}, Lax/xc/p0;->p0(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 136
    .line 137
    #@89
    .line 138
    move-result-object v0

    #@8a
    .line 139
    if-nez v0, :cond_1

    .line 140
    #@8c
    .line 141
    iget-object v0, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 142
    #@8e
    .line 143
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 144
    .line 145
    #@91
    .line 146
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 147
    #@93
    .line 148
    const-string v2, "Install Referrer Service returned a null response"

    .line 149
    #@95
    .line 150
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 151
    .line 152
    #@98
    .line 153
    goto :goto_1

    #@99
    .line 154
    :catch_0
    move-exception v0

    #@9a
    .line 155
    iget-object v2, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 156
    #@9c
    .line 157
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 158
    .line 159
    #@9f
    .line 160
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 161
    #@a1
    .line 162
    const-string v3, "Exception occurred while retrieving the Install Referrer"

    .line 163
    #@a3
    .line 164
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 165
    .line 166
    #@a6
    .line 167
    move-result-object v0

    #@a7
    .line 168
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    #@aa
    .line 171
    :cond_1
    :goto_1
    iget-object v0, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 172
    #@ac
    .line 173
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 174
    .line 175
    #@af
    .line 176
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 177
    .line 178
    #@b2
    .line 179
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 180
    #@b4
    .line 181
    const-string v1, "Unexpected call on client side"

    .line 182
    #@b6
    .line 183
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    #@b9
    .line 186
    throw v0

    #@ba
    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
