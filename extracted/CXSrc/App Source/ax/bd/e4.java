# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 27 methods • 0 annotations • max 14 registers

.class public final Lax/bd/e4;
.super Lax/bd/c1;
.source "SourceFile"


# instance fields
.field public final e:Lax/bd/b9;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 1

    #@0
    .line 1
    const-string v0, "com.google.android.gms.measurement.internal.IMeasurementService"

    .line 2
    #@2
    .line 3
    invoke-direct {p0, v0}, Lax/xc/l0;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    const/4 p1, 0x0

    #@b
    .line 12
    iput-object p1, p0, Lax/bd/e4;->g:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final B1(Ljava/lang/String;Z)V
    .locals 4

    #@0
    .line 1
    const-string v0, "Unknown calling package name \'"

    .line 2
    #@2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    iget-object v2, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 8
    #@8
    .line 9
    if-nez v1, :cond_7

    .line 10
    #@a
    .line 11
    if-eqz p2, :cond_3

    .line 12
    #@c
    .line 13
    :try_start_0
    iget-object p2, p0, Lax/bd/e4;->f:Ljava/lang/Boolean;

    .line 14
    #@e
    .line 15
    if-nez p2, :cond_2

    .line 16
    #@10
    .line 17
    const-string p2, "com.google.android.gms"

    .line 18
    #@12
    .line 19
    iget-object v1, p0, Lax/bd/e4;->g:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result p2

    #@18
    .line 25
    const/4 v1, 0x1

    #@19
    .line 26
    if-nez p2, :cond_1

    .line 27
    #@1b
    .line 28
    iget-object p2, v2, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 29
    #@1d
    .line 30
    iget-object p2, p2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 31
    #@1f
    .line 32
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v3

    #@23
    .line 36
    invoke-static {p2, v3}, Lax/nc/h;->a(Landroid/content/Context;I)Z

    .line 37
    .line 38
    #@26
    .line 39
    move-result p2

    #@27
    .line 40
    if-nez p2, :cond_1

    .line 41
    #@29
    .line 42
    iget-object p2, v2, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 43
    #@2b
    .line 44
    iget-object p2, p2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 45
    #@2d
    .line 46
    invoke-static {p2}, Lax/fc/l;->a(Landroid/content/Context;)Lax/fc/l;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object p2

    #@31
    .line 50
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 51
    .line 52
    #@34
    .line 53
    move-result v3

    #@35
    .line 54
    invoke-virtual {p2, v3}, Lax/fc/l;->b(I)Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result p2

    #@39
    .line 58
    if-eqz p2, :cond_0

    .line 59
    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :cond_0
    const/4 v1, 0x0

    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :catch_0
    move-exception p2

    #@3f
    .line 64
    goto :goto_1

    #@40
    .line 65
    :cond_1
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object p2

    #@44
    .line 69
    iput-object p2, p0, Lax/bd/e4;->f:Ljava/lang/Boolean;

    .line 70
    #@46
    .line 71
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    #@49
    .line 74
    move-result p2

    #@4a
    .line 75
    if-nez p2, :cond_5

    .line 76
    #@4c
    .line 77
    :cond_3
    iget-object p2, p0, Lax/bd/e4;->g:Ljava/lang/String;

    .line 78
    #@4e
    .line 79
    if-nez p2, :cond_4

    .line 80
    #@50
    .line 81
    iget-object p2, v2, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 82
    #@52
    .line 83
    iget-object p2, p2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 84
    #@54
    .line 85
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 86
    .line 87
    #@57
    .line 88
    move-result v1

    #@58
    .line 89
    sget-object v3, Lax/fc/k;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 90
    #@5a
    .line 91
    invoke-static {p2, v1, p1}, Lax/nc/h;->b(Landroid/content/Context;ILjava/lang/String;)Z

    .line 92
    .line 93
    #@5d
    .line 94
    move-result p2

    #@5e
    .line 95
    if-eqz p2, :cond_4

    .line 96
    #@60
    .line 97
    iput-object p1, p0, Lax/bd/e4;->g:Ljava/lang/String;

    .line 98
    #@62
    .line 99
    :cond_4
    iget-object p2, p0, Lax/bd/e4;->g:Ljava/lang/String;

    .line 100
    #@64
    .line 101
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    #@67
    .line 104
    move-result p2

    #@68
    .line 105
    if-eqz p2, :cond_6

    .line 106
    #@6a
    .line 107
    :cond_5
    return-void

    #@6b
    .line 108
    :cond_6
    new-instance p2, Ljava/lang/SecurityException;

    .line 109
    #@6d
    .line 110
    new-instance v1, Ljava/lang/StringBuilder;

    .line 111
    #@6f
    .line 112
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    #@72
    .line 115
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    #@75
    .line 118
    const-string v0, "\'."

    .line 119
    #@77
    .line 120
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    #@7a
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v0

    #@7e
    .line 127
    invoke-direct {p2, v0}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    #@81
    .line 130
    throw p2
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    #@82
    .line 131
    :goto_1
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v0

    #@86
    .line 135
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 136
    #@88
    .line 137
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 138
    .line 139
    #@8b
    .line 140
    move-result-object p1

    #@8c
    .line 141
    const-string v1, "Measurement Service called with invalid calling package. appId"

    .line 142
    #@8e
    .line 143
    invoke-virtual {v0, p1, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    #@91
    .line 146
    throw p2

    #@92
    .line 147
    :cond_7
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 148
    .line 149
    #@95
    .line 150
    move-result-object p1

    #@96
    .line 151
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 152
    #@98
    .line 153
    const-string p2, "Measurement Service called without app package"

    .line 154
    #@9a
    .line 155
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 156
    .line 157
    #@9d
    .line 158
    new-instance p1, Ljava/lang/SecurityException;

    .line 159
    #@9f
    .line 160
    invoke-direct {p1, p2}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    #@a2
    .line 163
    throw p1
.end method

.method public final C1(Ljava/lang/Runnable;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-virtual {v1}, Lax/bd/z2;->o()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_0

    .line 12
    #@c
    .line 13
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :cond_0
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    invoke-virtual {v0, p1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method

.method public final E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    invoke-virtual {p0, p1, v0}, Lax/bd/e4;->B1(Ljava/lang/String;Z)V

    .line 3
    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    new-instance v2, Lax/bd/k3;

    .line 12
    #@c
    .line 13
    invoke-direct {v2, p0, p1, p2, p3}, Lax/bd/k3;-><init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v2}, Lax/bd/z2;->p(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p2

    #@13
    .line 20
    :try_start_0
    invoke-virtual {p2}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p2

    #@17
    .line 24
    check-cast p2, Ljava/util/List;

    .line 25
    #@19
    .line 26
    new-instance p3, Ljava/util/ArrayList;

    .line 27
    #@1b
    .line 28
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v1

    #@1f
    .line 32
    invoke-direct {p3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p2

    #@26
    .line 39
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v1

    #@2a
    .line 43
    if-eqz v1, :cond_2

    .line 44
    #@2c
    .line 45
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v1

    #@30
    .line 49
    check-cast v1, Lax/bd/h9;

    .line 50
    #@32
    .line 51
    if-nez p4, :cond_1

    .line 52
    #@34
    .line 53
    iget-object v2, v1, Lax/bd/h9;->c:Ljava/lang/String;

    .line 54
    #@36
    .line 55
    invoke-static {v2}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v2

    #@3a
    .line 59
    if-nez v2, :cond_0

    .line 60
    #@3c
    .line 61
    goto :goto_1

    #@3d
    .line 62
    :catch_0
    move-exception p2

    #@3e
    .line 63
    goto :goto_2

    #@3f
    .line 64
    :catch_1
    move-exception p2

    #@40
    .line 65
    goto :goto_2

    #@41
    .line 66
    :cond_1
    :goto_1
    new-instance v2, Lax/bd/f9;

    .line 67
    #@43
    .line 68
    invoke-direct {v2, v1}, Lax/bd/f9;-><init>(Lax/bd/h9;)V

    .line 69
    .line 70
    #@46
    .line 71
    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    #@49
    .line 74
    goto :goto_0

    #@4a
    .line 75
    :cond_2
    return-object p3

    #@4b
    .line 76
    :goto_2
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object p3

    #@4f
    .line 80
    iget-object p3, p3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 81
    #@51
    .line 82
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object p1

    #@55
    .line 86
    const-string p4, "Failed to get user properties as. appId"

    .line 87
    #@57
    .line 88
    invoke-virtual {p3, p4, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    #@5a
    .line 91
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 92
    #@5c
    .line 93
    return-object p1
.end method

.method public final I(Lax/bd/l9;Lax/bd/j8;Lax/bd/k1;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    new-instance v1, Lax/bd/z3;

    .line 16
    #@10
    .line 17
    invoke-direct {v1, p0, p1, p2, p3}, Lax/bd/z3;-><init>(Lax/bd/e4;Ljava/lang/String;Lax/bd/j8;Lax/bd/k1;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void
.end method

.method public final N0(Landroid/os/Bundle;Lax/bd/l9;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0, p2}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p2, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    new-instance v1, Lax/bd/c4;

    .line 10
    #@a
    .line 11
    invoke-direct {v1, p0, p1, v0, p2}, Lax/bd/c4;-><init>(Lax/bd/e4;Landroid/os/Bundle;Ljava/lang/String;Lax/bd/l9;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p0, v1}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void
.end method

.method public final Q0(Lax/bd/h;Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 5
    #@5
    .line 6
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {p0, p2}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 10
    .line 11
    #@b
    .line 12
    new-instance v0, Lax/bd/h;

    .line 13
    #@d
    .line 14
    invoke-direct {v0, p1}, Lax/bd/h;-><init>(Lax/bd/h;)V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object p1, p2, Lax/bd/l9;->q:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    iput-object p1, v0, Lax/bd/h;->q:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    new-instance p1, Lax/bd/i3;

    .line 22
    #@16
    .line 23
    invoke-direct {p1, p0, v0, p2}, Lax/bd/i3;-><init>(Lax/bd/e4;Lax/bd/h;Lax/bd/l9;)V

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {p0, p1}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void
.end method

.method public final R0(Lax/bd/f9;Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0, p2}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 5
    .line 6
    #@6
    .line 7
    new-instance v0, Lax/bd/u3;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p0, p1, p2}, Lax/bd/u3;-><init>(Lax/bd/e4;Lax/bd/f9;Lax/bd/l9;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method

.method public final S0(Lax/bd/l9;)Lax/bd/o;
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v1, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    invoke-virtual {v1}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v2

    #@e
    .line 15
    new-instance v3, Lax/bd/q3;

    .line 16
    #@10
    .line 17
    invoke-direct {v3, p0, p1}, Lax/bd/q3;-><init>(Lax/bd/e4;Lax/bd/l9;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v2, v3}, Lax/bd/z2;->q(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 25
    #@19
    .line 26
    const-wide/16 v3, 0x2710

    .line 27
    #@1b
    .line 28
    invoke-virtual {p1, v3, v4, v2}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object p1

    #@1f
    .line 32
    check-cast p1, Lax/bd/o;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    #@21
    .line 34
    return-object p1

    #@22
    .line 35
    :catch_0
    move-exception p1

    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :catch_1
    move-exception p1

    #@25
    .line 38
    goto :goto_0

    #@26
    .line 39
    :catch_2
    move-exception p1

    #@27
    .line 40
    :goto_0
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v1

    #@2b
    .line 44
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 45
    #@2d
    .line 46
    invoke-static {v0}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v0

    #@31
    .line 50
    const-string v2, "Failed to get consent. appId"

    .line 51
    #@33
    .line 52
    invoke-virtual {v1, v2, v0, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    #@36
    .line 55
    new-instance p1, Lax/bd/o;

    .line 56
    #@38
    .line 57
    const/4 v0, 0x0

    #@39
    .line 58
    invoke-direct {p1, v0}, Lax/bd/o;-><init>(Landroid/os/Bundle;)V

    .line 59
    .line 60
    #@3c
    .line 61
    return-object p1
.end method

.method public final T0(Lax/bd/h0;Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0, p2}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 5
    .line 6
    #@6
    .line 7
    new-instance v0, Lax/bd/r3;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p0, p1, p2}, Lax/bd/r3;-><init>(Lax/bd/e4;Lax/bd/h0;Lax/bd/l9;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method

.method public final Y(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    #@0
    .line 1
    new-instance v0, Lax/bd/h3;

    .line 2
    #@2
    .line 3
    move-object v1, p0

    #@3
    .line 4
    move-wide v5, p1

    #@4
    .line 5
    move-object v4, p3

    #@5
    .line 6
    move-object v2, p4

    #@6
    .line 7
    move-object v3, p5

    #@7
    .line 8
    invoke-direct/range {v0 .. v6}, Lax/bd/h3;-><init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public final Y0(Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p1, Lax/bd/l9;->B0:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 9
    .line 10
    #@a
    .line 11
    new-instance v0, Lax/bd/d4;

    .line 12
    #@c
    .line 13
    invoke-direct {v0, p0, p1}, Lax/bd/d4;-><init>(Lax/bd/e4;Lax/bd/l9;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {p0, v0}, Lax/bd/e4;->r(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    #@12
    .line 19
    return-void
.end method

.method public final a1(Ljava/lang/String;Ljava/lang/String;ZLax/bd/l9;)Ljava/util/List;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0, p4}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p4, p4, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {p4}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v1

    #@e
    .line 15
    new-instance v2, Lax/bd/j3;

    .line 16
    #@10
    .line 17
    invoke-direct {v2, p0, p4, p1, p2}, Lax/bd/j3;-><init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v1, v2}, Lax/bd/z2;->p(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object p1

    #@1b
    .line 28
    check-cast p1, Ljava/util/List;

    .line 29
    #@1d
    .line 30
    new-instance p2, Ljava/util/ArrayList;

    .line 31
    #@1f
    .line 32
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v1

    #@23
    .line 36
    invoke-direct {p2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object p1

    #@2a
    .line 43
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v1

    #@2e
    .line 47
    if-eqz v1, :cond_2

    .line 48
    #@30
    .line 49
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v1

    #@34
    .line 53
    check-cast v1, Lax/bd/h9;

    .line 54
    #@36
    .line 55
    if-nez p3, :cond_1

    .line 56
    #@38
    .line 57
    iget-object v2, v1, Lax/bd/h9;->c:Ljava/lang/String;

    .line 58
    #@3a
    .line 59
    invoke-static {v2}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v2

    #@3e
    .line 63
    if-nez v2, :cond_0

    .line 64
    #@40
    .line 65
    goto :goto_1

    #@41
    .line 66
    :catch_0
    move-exception p1

    #@42
    .line 67
    goto :goto_2

    #@43
    .line 68
    :catch_1
    move-exception p1

    #@44
    .line 69
    goto :goto_2

    #@45
    .line 70
    :cond_1
    :goto_1
    new-instance v2, Lax/bd/f9;

    .line 71
    #@47
    .line 72
    invoke-direct {v2, v1}, Lax/bd/f9;-><init>(Lax/bd/h9;)V

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    #@4d
    .line 78
    goto :goto_0

    #@4e
    .line 79
    :cond_2
    return-object p2

    #@4f
    .line 80
    :goto_2
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object p2

    #@53
    .line 84
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 85
    #@55
    .line 86
    invoke-static {p4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object p3

    #@59
    .line 90
    const-string p4, "Failed to query user properties. appId"

    .line 91
    #@5b
    .line 92
    invoke-virtual {p2, p4, p3, p1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    .line 94
    #@5e
    .line 95
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 96
    #@60
    .line 97
    return-object p1
.end method

.method public final c1(Lax/bd/l9;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/bd/f3;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    invoke-direct {v0, p0, p1, v1}, Lax/bd/f3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method

.method public final d0(Lax/bd/l9;Landroid/os/Bundle;Lax/bd/h1;)V
    .locals 7

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v5, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {v5}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v6

    #@e
    .line 15
    new-instance v0, Lax/bd/y3;

    .line 16
    #@10
    .line 17
    move-object v1, p0

    #@11
    .line 18
    move-object v2, p1

    #@12
    .line 19
    move-object v3, p2

    #@13
    .line 20
    move-object v4, p3

    #@14
    .line 21
    invoke-direct/range {v0 .. v5}, Lax/bd/y3;-><init>(Lax/bd/e4;Lax/bd/l9;Landroid/os/Bundle;Lax/bd/h1;Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {v6, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void
.end method

.method public final e0(Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/bd/g3;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p0, p1}, Lax/bd/g3;-><init>(Lax/bd/e4;Lax/bd/l9;)V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public final f0(Lax/bd/l9;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    invoke-virtual {p0, v0, v1}, Lax/bd/e4;->B1(Ljava/lang/String;Z)V

    .line 8
    .line 9
    #@9
    .line 10
    new-instance v0, Lax/bd/o3;

    .line 11
    #@b
    .line 12
    invoke-direct {v0, p0, p1, v1}, Lax/bd/o3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-void
.end method

.method public final f1(Lax/bd/l9;)Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    new-instance v2, Lax/bd/u8;

    .line 11
    #@b
    .line 12
    invoke-direct {v2, v0, p1}, Lax/bd/u8;-><init>(Lax/bd/b9;Lax/bd/l9;)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v1, v2}, Lax/bd/z2;->p(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v1

    #@12
    .line 19
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    #@14
    .line 21
    const-wide/16 v3, 0x7530

    .line 22
    #@16
    .line 23
    invoke-virtual {v1, v3, v4, v2}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v1

    #@1a
    .line 27
    check-cast v1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    #@1c
    .line 29
    return-object v1

    #@1d
    .line 30
    :catch_0
    move-exception v1

    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catch_1
    move-exception v1

    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :catch_2
    move-exception v1

    #@22
    .line 35
    :goto_0
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v0

    #@26
    .line 39
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 40
    #@28
    .line 41
    iget-object p1, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 42
    #@2a
    .line 43
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object p1

    #@2e
    .line 47
    const-string v2, "Failed to get app instance id. appId"

    .line 48
    #@30
    .line 49
    invoke-virtual {v0, v2, p1, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    #@33
    .line 52
    const/4 p1, 0x0

    #@34
    .line 53
    return-object p1
.end method

.method public final i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    invoke-virtual {p0, p1, v0}, Lax/bd/e4;->B1(Ljava/lang/String;Z)V

    .line 3
    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    new-instance v2, Lax/bd/m3;

    .line 12
    #@c
    .line 13
    invoke-direct {v2, p0, p1, p2, p3}, Lax/bd/m3;-><init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v2}, Lax/bd/z2;->p(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p1

    #@13
    .line 20
    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    check-cast p1, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    #@19
    .line 26
    return-object p1

    #@1a
    .line 27
    :catch_0
    move-exception p1

    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :catch_1
    move-exception p1

    #@1d
    .line 30
    :goto_0
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object p2

    #@21
    .line 34
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 35
    #@23
    .line 36
    const-string p3, "Failed to get conditional user properties as"

    .line 37
    #@25
    .line 38
    invoke-virtual {p2, p1, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 42
    #@2a
    .line 43
    return-object p1
.end method

.method public final i1(Ljava/lang/String;Ljava/lang/String;Lax/bd/l9;)Ljava/util/List;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0, p3}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p3, p3, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {p3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v1

    #@e
    .line 15
    new-instance v2, Lax/bd/l3;

    .line 16
    #@10
    .line 17
    invoke-direct {v2, p0, p3, p1, p2}, Lax/bd/l3;-><init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v1, v2}, Lax/bd/z2;->p(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object p1

    #@1b
    .line 28
    check-cast p1, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    #@1d
    .line 30
    return-object p1

    #@1e
    .line 31
    :catch_0
    move-exception p1

    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :catch_1
    move-exception p1

    #@21
    .line 34
    :goto_0
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object p2

    #@25
    .line 38
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 39
    #@27
    .line 40
    const-string p3, "Failed to get conditional user properties"

    .line 41
    #@29
    .line 42
    invoke-virtual {p2, p1, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 46
    #@2e
    .line 47
    return-object p1
.end method

.method public final j0(Lax/bd/l9;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/bd/n3;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    invoke-direct {v0, p0, p1, v1}, Lax/bd/n3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method

.method public final k0(Lax/bd/l9;Lax/bd/f;)V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/bd/e4;->w(Lax/bd/l9;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/bd/a4;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p0, p1, p2}, Lax/bd/a4;-><init>(Lax/bd/e4;Lax/bd/l9;Lax/bd/f;)V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {p0, v0}, Lax/bd/e4;->C1(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public final l0(Lax/bd/l9;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p1, Lax/bd/l9;->B0:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 9
    .line 10
    #@a
    .line 11
    new-instance v0, Lax/bd/x3;

    .line 12
    #@c
    .line 13
    const/4 v1, 0x0

    #@d
    .line 14
    invoke-direct {v0, p0, p1, v1}, Lax/bd/x3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {p0, v0}, Lax/bd/e4;->r(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    #@13
    .line 20
    return-void
.end method

.method public final n1(Lax/bd/h0;Ljava/lang/String;)[B
    .locals 11

    #@0
    .line 1
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 5
    .line 6
    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    invoke-virtual {p0, p2, v0}, Lax/bd/e4;->B1(Ljava/lang/String;Z)V

    .line 9
    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v1

    #@10
    .line 17
    iget-object v1, v1, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 18
    #@12
    .line 19
    iget-object v2, v0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object v3, v2, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 22
    #@16
    .line 23
    iget-object v4, p1, Lax/bd/h0;->q:Ljava/lang/String;

    .line 24
    #@18
    .line 25
    invoke-virtual {v3, v4}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v3

    #@1c
    .line 29
    const-string v5, "Log and bundle. event"

    .line 30
    #@1e
    .line 31
    invoke-virtual {v1, v3, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    #@21
    .line 34
    invoke-virtual {v0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v1

    #@25
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    #@28
    .line 41
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-wide v5

    #@2c
    .line 45
    const-wide/32 v7, 0xf4240

    .line 46
    .line 47
    #@2f
    .line 48
    div-long/2addr v5, v7

    #@30
    .line 49
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v1

    #@34
    .line 53
    new-instance v3, Lax/bd/t3;

    .line 54
    #@36
    .line 55
    invoke-direct {v3, p0, p1, p2}, Lax/bd/t3;-><init>(Lax/bd/e4;Lax/bd/h0;Ljava/lang/String;)V

    .line 56
    .line 57
    #@39
    .line 58
    invoke-virtual {v1, v3}, Lax/bd/z2;->q(Ljava/util/concurrent/Callable;)Lax/bd/x2;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object p1

    #@3d
    .line 62
    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object p1

    #@41
    .line 66
    check-cast p1, [B

    .line 67
    #@43
    .line 68
    if-nez p1, :cond_0

    .line 69
    #@45
    .line 70
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object p1

    #@49
    .line 74
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 75
    #@4b
    .line 76
    const-string v1, "Log and bundle returned null. appId"

    .line 77
    #@4d
    .line 78
    invoke-static {p2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v3

    #@51
    .line 82
    invoke-virtual {p1, v3, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    const/4 p1, 0x0

    #@55
    .line 86
    new-array p1, p1, [B

    .line 87
    #@57
    .line 88
    goto :goto_0

    #@58
    .line 89
    :catch_0
    move-exception p1

    #@59
    .line 90
    goto :goto_1

    #@5a
    .line 91
    :catch_1
    move-exception p1

    #@5b
    .line 92
    goto :goto_1

    #@5c
    .line 93
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 94
    .line 95
    #@5f
    .line 96
    move-result-object v1

    #@60
    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    #@63
    .line 100
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 101
    .line 102
    #@66
    .line 103
    move-result-wide v9

    #@67
    .line 104
    div-long/2addr v9, v7

    #@68
    .line 105
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v1

    #@6c
    .line 109
    iget-object v1, v1, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 110
    #@6e
    .line 111
    const-string v3, "Log and bundle processed. event, size, time_ms"

    .line 112
    #@70
    .line 113
    iget-object v7, v2, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 114
    #@72
    .line 115
    invoke-virtual {v7, v4}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v7

    #@76
    .line 119
    array-length v8, p1

    #@77
    .line 120
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v8

    #@7b
    .line 124
    sub-long/2addr v9, v5

    #@7c
    .line 125
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object v5

    #@80
    .line 129
    invoke-virtual {v1, v3, v7, v8, v5}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    .line 131
    #@83
    .line 132
    return-object p1

    #@84
    .line 133
    :goto_1
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object v0

    #@88
    .line 137
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 138
    #@8a
    .line 139
    invoke-static {p2}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object p2

    #@8e
    .line 143
    iget-object v1, v2, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 144
    #@90
    .line 145
    invoke-virtual {v1, v4}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    #@93
    .line 148
    move-result-object v1

    #@94
    .line 149
    const-string v2, "Failed to log and bundle. appId, event, error"

    .line 150
    #@96
    .line 151
    invoke-virtual {v0, v2, p2, v1, p1}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    #@99
    .line 154
    const/4 p1, 0x0

    #@9a
    .line 155
    return-object p1
.end method

.method public final r(Ljava/lang/Runnable;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-virtual {v1}, Lax/bd/z2;->o()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_0

    .line 12
    #@c
    .line 13
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :cond_0
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    invoke-virtual {v0, p1}, Lax/bd/z2;->t(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method

.method public final w(Lax/bd/l9;)V
    .locals 2

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    const/4 v1, 0x0

    #@9
    .line 10
    invoke-virtual {p0, v0, v1}, Lax/bd/e4;->B1(Ljava/lang/String;Z)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Lax/bd/b9;->k0()Lax/bd/j9;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    iget-object p1, p1, Lax/bd/l9;->X:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    invoke-virtual {v0, p1}, Lax/bd/j9;->m(Ljava/lang/String;)Z

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method

.method public final w1(Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p1, Lax/bd/l9;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p1, Lax/bd/l9;->B0:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 9
    .line 10
    #@a
    .line 11
    new-instance v0, Lax/bd/p3;

    .line 12
    #@c
    .line 13
    invoke-direct {v0, p0, p1}, Lax/bd/p3;-><init>(Lax/bd/e4;Lax/bd/l9;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {p0, v0}, Lax/bd/e4;->r(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    #@12
    .line 19
    return-void
.end method
