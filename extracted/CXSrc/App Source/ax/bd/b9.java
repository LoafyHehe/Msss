# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 37 fields • 70 methods • 0 annotations • max 62 registers

.class public final Lax/bd/b9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/h4;


# static fields
.field public static volatile T0:Lax/bd/b9;


# instance fields
.field public A0:I

.field public B0:I

.field public C0:Z

.field public D0:Z

.field public E0:Z

.field public F0:Ljava/nio/channels/FileLock;

.field public G0:Ljava/nio/channels/FileChannel;

.field public H0:Ljava/util/ArrayList;

.field public I0:Ljava/util/ArrayList;

.field public J0:J

.field public final K0:Ljava/util/HashMap;

.field public final L0:Ljava/util/HashMap;

.field public final M0:Ljava/util/HashMap;

.field public final N0:Ljava/util/HashMap;

.field public O0:Lax/bd/j6;

.field public P0:Ljava/lang/String;

.field public Q0:Lax/bd/t8;

.field public R0:J

.field public final S0:Lax/bd/x8;

.field public final X:Lax/bd/b2;

.field public Y:Lax/bd/v;

.field public Z:Lax/bd/e2;

.field public n0:Lax/bd/f8;

.field public o0:Lax/bd/e;

.field public final p0:Lax/bd/e9;

.field public final q:Lax/bd/u2;

.field public q0:Lax/bd/f6;

.field public r0:Lax/bd/m7;

.field public final s0:Lax/bd/p8;

.field public t0:Lax/bd/n2;

.field public final u0:Lax/bd/d3;

.field public final v0:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public w0:Z

.field public x0:J

.field public y0:Ljava/util/ArrayList;

.field public final z0:Ljava/util/LinkedList;


# direct methods
.method public constructor <init>(Lax/bd/c9;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/bd/b9;->v0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    #@b
    .line 12
    new-instance v0, Ljava/util/LinkedList;

    .line 13
    #@d
    .line 14
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object v0, p0, Lax/bd/b9;->z0:Ljava/util/LinkedList;

    .line 18
    #@12
    .line 19
    new-instance v0, Ljava/util/HashMap;

    .line 20
    #@14
    .line 21
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 22
    .line 23
    #@17
    .line 24
    iput-object v0, p0, Lax/bd/b9;->N0:Ljava/util/HashMap;

    .line 25
    #@19
    .line 26
    new-instance v0, Lax/bd/x8;

    .line 27
    #@1b
    .line 28
    invoke-direct {v0, p0}, Lax/bd/x8;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iput-object v0, p0, Lax/bd/b9;->S0:Lax/bd/x8;

    .line 32
    #@20
    .line 33
    iget-object v0, p1, Lax/bd/c9;->q:Ljava/lang/Object;

    .line 34
    #@22
    .line 35
    check-cast v0, Landroid/content/Context;

    .line 36
    #@24
    .line 37
    const/4 v1, 0x0

    #@25
    .line 38
    invoke-static {v0, v1, v1}, Lax/bd/d3;->r(Landroid/content/Context;Lax/xc/r1;Ljava/lang/Long;)Lax/bd/d3;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v0

    #@29
    .line 42
    iput-object v0, p0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 43
    #@2b
    .line 44
    const-wide/16 v0, -0x1

    .line 45
    #@2d
    .line 46
    iput-wide v0, p0, Lax/bd/b9;->J0:J

    .line 47
    #@2f
    .line 48
    new-instance v0, Lax/bd/p8;

    .line 49
    #@31
    .line 50
    invoke-direct {v0, p0}, Lax/bd/g8;-><init>(Lax/bd/b9;)V

    .line 51
    .line 52
    #@34
    .line 53
    iput-object v0, p0, Lax/bd/b9;->s0:Lax/bd/p8;

    .line 54
    #@36
    .line 55
    new-instance v0, Lax/bd/e9;

    .line 56
    #@38
    .line 57
    invoke-direct {v0, p0}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 58
    .line 59
    #@3b
    .line 60
    invoke-virtual {v0}, Lax/bd/n8;->k()V

    .line 61
    .line 62
    #@3e
    .line 63
    iput-object v0, p0, Lax/bd/b9;->p0:Lax/bd/e9;

    .line 64
    #@40
    .line 65
    new-instance v0, Lax/bd/b2;

    .line 66
    #@42
    .line 67
    invoke-direct {v0, p0}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 68
    .line 69
    #@45
    .line 70
    invoke-virtual {v0}, Lax/bd/n8;->k()V

    .line 71
    .line 72
    #@48
    .line 73
    iput-object v0, p0, Lax/bd/b9;->X:Lax/bd/b2;

    .line 74
    #@4a
    .line 75
    new-instance v0, Lax/bd/u2;

    .line 76
    #@4c
    .line 77
    invoke-direct {v0, p0}, Lax/bd/u2;-><init>(Lax/bd/b9;)V

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {v0}, Lax/bd/n8;->k()V

    .line 81
    .line 82
    #@52
    .line 83
    iput-object v0, p0, Lax/bd/b9;->q:Lax/bd/u2;

    .line 84
    #@54
    .line 85
    new-instance v0, Ljava/util/HashMap;

    .line 86
    #@56
    .line 87
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    #@59
    .line 90
    iput-object v0, p0, Lax/bd/b9;->K0:Ljava/util/HashMap;

    .line 91
    #@5b
    .line 92
    new-instance v0, Ljava/util/HashMap;

    .line 93
    #@5d
    .line 94
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 95
    .line 96
    #@60
    .line 97
    iput-object v0, p0, Lax/bd/b9;->L0:Ljava/util/HashMap;

    .line 98
    #@62
    .line 99
    new-instance v0, Ljava/util/HashMap;

    .line 100
    #@64
    .line 101
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 102
    .line 103
    #@67
    .line 104
    iput-object v0, p0, Lax/bd/b9;->M0:Ljava/util/HashMap;

    .line 105
    #@69
    .line 106
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object v0

    #@6d
    .line 110
    new-instance v1, Lax/bd/q8;

    .line 111
    #@6f
    .line 112
    invoke-direct {v1, p0, p1}, Lax/bd/q8;-><init>(Lax/bd/b9;Lax/bd/c9;)V

    .line 113
    .line 114
    #@72
    .line 115
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    #@75
    .line 118
    return-void
.end method

.method public static B(Landroid/app/Service;)Lax/bd/b9;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v0, Lax/bd/b9;->T0:Lax/bd/b9;

    .line 9
    #@9
    .line 10
    if-nez v0, :cond_1

    .line 11
    #@b
    .line 12
    const-class v0, Lax/bd/b9;

    .line 13
    #@d
    .line 14
    monitor-enter v0

    #@e
    .line 15
    :try_start_0
    sget-object v1, Lax/bd/b9;->T0:Lax/bd/b9;

    .line 16
    #@10
    .line 17
    if-nez v1, :cond_0

    .line 18
    #@12
    .line 19
    new-instance v1, Lax/bd/c9;

    .line 20
    #@14
    .line 21
    invoke-direct {v1, p0}, Lax/bd/c9;-><init>(Landroid/app/Service;)V

    .line 22
    .line 23
    #@17
    .line 24
    new-instance p0, Lax/bd/b9;

    .line 25
    #@19
    .line 26
    invoke-direct {p0, v1}, Lax/bd/b9;-><init>(Lax/bd/c9;)V

    .line 27
    .line 28
    #@1c
    .line 29
    sput-object p0, Lax/bd/b9;->T0:Lax/bd/b9;

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catchall_0
    move-exception p0

    #@20
    .line 33
    goto :goto_1

    #@21
    .line 34
    :cond_0
    :goto_0
    monitor-exit v0

    #@22
    .line 35
    goto :goto_2

    #@23
    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@24
    .line 37
    throw p0

    #@25
    .line 38
    :cond_1
    :goto_2
    sget-object p0, Lax/bd/b9;->T0:Lax/bd/b9;

    .line 39
    #@27
    .line 40
    return-object p0
.end method

.method public static final C(Lax/xc/j5;Ljava/lang/String;)V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/j5;->l()Ljava/util/List;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v2

    #@9
    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    #@b
    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v2

    #@f
    .line 16
    check-cast v2, Lax/xc/n5;

    .line 17
    #@11
    .line 18
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v2

    #@15
    .line 22
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v2

    #@19
    .line 26
    if-eqz v2, :cond_0

    .line 27
    #@1b
    .line 28
    invoke-virtual {p0}, Lax/xc/c9;->g()V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object p0, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 32
    #@20
    .line 33
    check-cast p0, Lax/xc/k5;

    .line 34
    #@22
    .line 35
    invoke-virtual {p0, v1}, Lax/xc/k5;->F(I)V

    .line 36
    .line 37
    #@25
    .line 38
    return-void

    #@26
    .line 39
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_1
    return-void
.end method

.method public static K(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    goto :goto_0

    #@3
    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v0

    #@f
    .line 16
    if-eqz v0, :cond_2

    .line 17
    #@11
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v0

    #@15
    .line 22
    check-cast v0, Ljava/util/Map$Entry;

    .line 23
    #@17
    .line 24
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v1

    #@1b
    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v1

    #@21
    .line 34
    if-eqz v1, :cond_1

    .line 35
    #@23
    .line 36
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p0

    #@27
    .line 40
    check-cast p0, Ljava/util/List;

    .line 41
    #@29
    .line 42
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    #@2c
    .line 45
    move-result p0

    #@2d
    .line 46
    if-nez p0, :cond_2

    .line 47
    #@2f
    .line 48
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p0

    #@33
    .line 52
    check-cast p0, Ljava/util/List;

    .line 53
    #@35
    .line 54
    const/4 p1, 0x0

    #@36
    .line 55
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object p0

    #@3a
    .line 59
    check-cast p0, Ljava/lang/String;

    .line 60
    #@3c
    .line 61
    return-object p0

    #@3d
    .line 62
    :cond_2
    :goto_0
    const/4 p0, 0x0

    #@3e
    .line 63
    return-object p0
.end method

.method public static Q(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    #@0
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    #@2
    .line 3
    const/16 v1, 0x22

    .line 4
    #@4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void

    #@a
    .line 11
    :cond_0
    invoke-static {}, Landroid/app/BroadcastOptions;->makeBasic()Landroid/app/BroadcastOptions;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    const/4 v1, 0x1

    #@f
    .line 16
    invoke-virtual {v0, v1}, Landroid/app/BroadcastOptions;->setShareIdentityEnabled(Z)Landroid/app/BroadcastOptions;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v0

    #@13
    .line 20
    invoke-virtual {v0}, Landroid/app/BroadcastOptions;->toBundle()Landroid/os/Bundle;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    const/4 v1, 0x0

    #@18
    .line 25
    invoke-virtual {p0, p1, v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    .line 27
    #@1b
    .line 28
    return-void
.end method

.method public static final R(Lax/bd/l9;)Z
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/bd/l9;->X:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result p0

    #@6
    .line 7
    if-nez p0, :cond_0

    .line 8
    #@8
    .line 9
    const/4 p0, 0x1

    #@9
    .line 10
    return p0

    #@a
    .line 11
    :cond_0
    const/4 p0, 0x0

    #@b
    .line 12
    return p0
.end method

.method public static final S(Lax/xc/t5;)V
    .locals 7

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/c9;->g()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/xc/u5;

    .line 7
    #@7
    .line 8
    const-wide v1, 0x7fffffffffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v0, v1, v2}, Lax/xc/u5;->i0(J)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {p0}, Lax/xc/c9;->g()V

    .line 17
    .line 18
    #@12
    .line 19
    iget-object v0, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 20
    #@14
    .line 21
    check-cast v0, Lax/xc/u5;

    .line 22
    #@16
    .line 23
    const-wide/high16 v1, -0x8000000000000000L

    .line 24
    #@18
    .line 25
    invoke-virtual {v0, v1, v2}, Lax/xc/u5;->j0(J)V

    .line 26
    .line 27
    #@1b
    .line 28
    const/4 v0, 0x0

    #@1c
    .line 29
    :goto_0
    invoke-virtual {p0}, Lax/xc/t5;->a0()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v1

    #@20
    .line 33
    if-ge v0, v1, :cond_2

    .line 34
    #@22
    .line 35
    iget-object v1, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 36
    #@24
    .line 37
    check-cast v1, Lax/xc/u5;

    .line 38
    #@26
    .line 39
    invoke-virtual {v1, v0}, Lax/xc/u5;->U1(I)Lax/xc/k5;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v1

    #@2a
    .line 43
    invoke-virtual {v1}, Lax/xc/k5;->v()J

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-wide v2

    #@2e
    .line 47
    iget-object v4, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 48
    #@30
    .line 49
    check-cast v4, Lax/xc/u5;

    .line 50
    #@32
    .line 51
    invoke-virtual {v4}, Lax/xc/u5;->b2()J

    .line 52
    .line 53
    #@35
    .line 54
    move-result-wide v4

    #@36
    .line 55
    cmp-long v6, v2, v4

    .line 56
    #@38
    .line 57
    if-gez v6, :cond_0

    .line 58
    #@3a
    .line 59
    invoke-virtual {v1}, Lax/xc/k5;->v()J

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-wide v2

    #@3e
    .line 63
    invoke-virtual {p0}, Lax/xc/c9;->g()V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object v4, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 67
    #@43
    .line 68
    check-cast v4, Lax/xc/u5;

    .line 69
    #@45
    .line 70
    invoke-virtual {v4, v2, v3}, Lax/xc/u5;->i0(J)V

    .line 71
    .line 72
    #@48
    .line 73
    :cond_0
    invoke-virtual {v1}, Lax/xc/k5;->v()J

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-wide v2

    #@4c
    .line 77
    iget-object v4, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 78
    #@4e
    .line 79
    check-cast v4, Lax/xc/u5;

    .line 80
    #@50
    .line 81
    invoke-virtual {v4}, Lax/xc/u5;->d2()J

    .line 82
    .line 83
    #@53
    .line 84
    move-result-wide v4

    #@54
    .line 85
    cmp-long v6, v2, v4

    .line 86
    #@56
    .line 87
    if-lez v6, :cond_1

    .line 88
    #@58
    .line 89
    invoke-virtual {v1}, Lax/xc/k5;->v()J

    .line 90
    .line 91
    #@5b
    .line 92
    move-result-wide v1

    #@5c
    .line 93
    invoke-virtual {p0}, Lax/xc/c9;->g()V

    .line 94
    .line 95
    #@5f
    .line 96
    iget-object v3, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 97
    #@61
    .line 98
    check-cast v3, Lax/xc/u5;

    .line 99
    #@63
    .line 100
    invoke-virtual {v3, v1, v2}, Lax/xc/u5;->j0(J)V

    .line 101
    .line 102
    #@66
    .line 103
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 104
    #@68
    .line 105
    goto :goto_0

    #@69
    .line 106
    :cond_2
    return-void
.end method

.method public static final T(Lax/bd/n8;)V
    .locals 1

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    iget-boolean v0, p0, Lax/bd/n8;->Y:Z

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    return-void

    #@7
    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0

    #@b
    .line 12
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p0

    #@f
    .line 16
    const-string v0, "Component not initialized: "

    .line 17
    #@11
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p0

    #@15
    .line 22
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :cond_1
    const-string p0, "Upload Component not created"

    .line 27
    #@1b
    .line 28
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 29
    .line 30
    #@1e
    .line 31
    return-void
.end method

.method public static final U(Lax/bd/l9;)Ljava/lang/Boolean;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/l9;->y0:Ljava/lang/Boolean;

    .line 2
    #@2
    .line 3
    iget-object p0, p0, Lax/bd/l9;->L0:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    if-nez v1, :cond_3

    .line 10
    #@a
    .line 11
    invoke-static {p0}, Lax/bd/w0;->b(Ljava/lang/String;)Lax/bd/w0;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object p0

    #@e
    .line 15
    iget-object p0, p0, Lax/bd/w0;->a:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    check-cast p0, Lax/bd/i4;

    .line 18
    #@12
    .line 19
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    #@15
    .line 22
    move-result p0

    #@16
    .line 23
    if-eqz p0, :cond_2

    .line 24
    #@18
    .line 25
    const/4 v1, 0x1

    #@19
    .line 26
    if-eq p0, v1, :cond_2

    .line 27
    #@1b
    .line 28
    const/4 v1, 0x2

    #@1c
    .line 29
    if-eq p0, v1, :cond_1

    .line 30
    #@1e
    .line 31
    const/4 v1, 0x3

    #@1f
    .line 32
    if-eq p0, v1, :cond_0

    .line 33
    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 36
    #@24
    .line 37
    return-object p0

    #@25
    .line 38
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    #@27
    .line 40
    return-object p0

    #@28
    .line 41
    :cond_2
    const/4 p0, 0x0

    #@29
    .line 42
    return-object p0

    #@2a
    .line 43
    :cond_3
    :goto_0
    return-object v0
.end method

.method public static final d0(Lax/xc/j5;ILjava/lang/String;)V
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/j5;->l()Ljava/util/List;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v2

    #@9
    .line 10
    const-string v3, "_err"

    .line 11
    #@b
    .line 12
    if-ge v1, v2, :cond_1

    .line 13
    #@d
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v2

    #@11
    .line 18
    check-cast v2, Lax/xc/n5;

    .line 19
    #@13
    .line 20
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v2

    #@17
    .line 24
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v2

    #@1b
    .line 28
    if-eqz v2, :cond_0

    .line 29
    #@1d
    .line 30
    return-void

    #@1e
    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_1
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v0

    #@25
    .line 38
    invoke-virtual {v0, v3}, Lax/xc/m5;->l(Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    int-to-long v1, p1

    #@29
    .line 42
    invoke-virtual {v0, v1, v2}, Lax/xc/m5;->n(J)V

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p1

    #@30
    .line 49
    check-cast p1, Lax/xc/n5;

    .line 50
    #@32
    .line 51
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    const-string v1, "_ev"

    .line 56
    #@38
    .line 57
    invoke-virtual {v0, v1}, Lax/xc/m5;->l(Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    invoke-virtual {v0, p2}, Lax/xc/m5;->m(Ljava/lang/String;)V

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p2

    #@42
    .line 67
    check-cast p2, Lax/xc/n5;

    .line 68
    #@44
    .line 69
    invoke-virtual {p0, p1}, Lax/xc/j5;->n(Lax/xc/n5;)V

    .line 70
    .line 71
    #@47
    .line 72
    invoke-virtual {p0, p2}, Lax/xc/j5;->n(Lax/xc/n5;)V

    .line 73
    .line 74
    #@4a
    .line 75
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 10

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/b9;->l0()V

    .line 9
    .line 10
    #@a
    .line 11
    iget-boolean v0, p0, Lax/bd/b9;->w0:Z

    .line 12
    #@c
    .line 13
    if-nez v0, :cond_b

    .line 14
    #@e
    .line 15
    const/4 v0, 0x1

    #@f
    .line 16
    iput-boolean v0, p0, Lax/bd/b9;->w0:Z

    .line 17
    #@11
    .line 18
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v1

    #@15
    .line 22
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object v1, p0, Lax/bd/b9;->F0:Ljava/nio/channels/FileLock;

    .line 26
    #@1a
    .line 27
    iget-object v2, p0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 28
    #@1c
    .line 29
    const-string v3, "Storage concurrent access okay"

    .line 30
    #@1e
    .line 31
    if-eqz v1, :cond_1

    .line 32
    #@20
    .line 33
    invoke-virtual {v1}, Ljava/nio/channels/FileLock;->isValid()Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result v1

    #@24
    .line 37
    if-nez v1, :cond_0

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_0
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v1

    #@2b
    .line 44
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 45
    #@2d
    .line 46
    invoke-virtual {v1, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 47
    .line 48
    #@30
    .line 49
    goto :goto_1

    #@31
    .line 50
    :cond_1
    :goto_0
    iget-object v1, p0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 51
    #@33
    .line 52
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 53
    #@35
    .line 54
    check-cast v1, Lax/bd/d3;

    .line 55
    #@37
    .line 56
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 57
    #@39
    .line 58
    iget-object v1, v2, Lax/bd/d3;->q:Landroid/content/Context;

    .line 59
    #@3b
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v1

    #@3f
    .line 64
    new-instance v4, Ljava/io/File;

    .line 65
    #@41
    .line 66
    sget-object v5, Lax/xc/t0;->a:Lax/xc/q0;

    .line 67
    #@43
    .line 68
    new-instance v5, Ljava/io/File;

    .line 69
    #@45
    .line 70
    const-string v6, "google_app_measurement.db"

    .line 71
    #@47
    .line 72
    invoke-direct {v5, v1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object v1

    #@4e
    .line 79
    invoke-direct {v4, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    #@51
    .line 82
    :try_start_0
    new-instance v1, Ljava/io/RandomAccessFile;

    .line 83
    #@53
    .line 84
    const-string v5, "rw"

    .line 85
    #@55
    .line 86
    invoke-direct {v1, v4, v5}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 87
    .line 88
    #@58
    .line 89
    invoke-static {v1}, Lax/a5/e;->m(Ljava/io/RandomAccessFile;)Ljava/nio/channels/FileChannel;

    .line 90
    .line 91
    #@5b
    .line 92
    move-result-object v1

    #@5c
    .line 93
    iput-object v1, p0, Lax/bd/b9;->G0:Ljava/nio/channels/FileChannel;

    .line 94
    #@5e
    .line 95
    invoke-virtual {v1}, Ljava/nio/channels/FileChannel;->tryLock()Ljava/nio/channels/FileLock;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v1

    #@62
    .line 99
    iput-object v1, p0, Lax/bd/b9;->F0:Ljava/nio/channels/FileLock;

    .line 100
    #@64
    .line 101
    if-eqz v1, :cond_a

    .line 102
    #@66
    .line 103
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object v1

    #@6a
    .line 107
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 108
    #@6c
    .line 109
    invoke-virtual {v1, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/nio/channels/OverlappingFileLockException; {:try_start_0 .. :try_end_0} :catch_2

    .line 110
    .line 111
    #@6f
    .line 112
    :goto_1
    iget-object v1, p0, Lax/bd/b9;->G0:Ljava/nio/channels/FileChannel;

    .line 113
    #@71
    .line 114
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v3

    #@75
    .line 118
    invoke-virtual {v3}, Lax/bd/z2;->i()V

    .line 119
    .line 120
    #@78
    .line 121
    const-string v3, "Bad channel to read from"

    .line 122
    #@7a
    .line 123
    const-wide/16 v4, 0x0

    .line 124
    #@7c
    .line 125
    const/4 v6, 0x4

    #@7d
    .line 126
    const/4 v7, 0x0

    #@7e
    .line 127
    if-eqz v1, :cond_4

    .line 128
    #@80
    .line 129
    invoke-virtual {v1}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->isOpen()Z

    .line 130
    .line 131
    #@83
    .line 132
    move-result v8

    #@84
    .line 133
    if-nez v8, :cond_2

    .line 134
    #@86
    .line 135
    goto :goto_3

    #@87
    .line 136
    :cond_2
    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-object v8

    #@8b
    .line 140
    :try_start_1
    invoke-virtual {v1, v4, v5}, Ljava/nio/channels/FileChannel;->position(J)Ljava/nio/channels/FileChannel;

    .line 141
    .line 142
    #@8e
    .line 143
    invoke-virtual {v1, v8}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 144
    .line 145
    #@91
    .line 146
    move-result v1

    #@92
    .line 147
    if-eq v1, v6, :cond_3

    .line 148
    #@94
    .line 149
    const/4 v8, -0x1

    #@95
    .line 150
    if-eq v1, v8, :cond_5

    .line 151
    #@97
    .line 152
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object v8

    #@9b
    .line 156
    iget-object v8, v8, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 157
    #@9d
    .line 158
    const-string v9, "Unexpected data length. Bytes read"

    .line 159
    #@9f
    .line 160
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v1

    #@a3
    .line 164
    invoke-virtual {v8, v1, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    #@a6
    .line 167
    goto :goto_4

    #@a7
    .line 168
    :catch_0
    move-exception v1

    #@a8
    .line 169
    goto :goto_2

    #@a9
    .line 170
    :cond_3
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->getInt()I

    .line 174
    .line 175
    #@af
    .line 176
    move-result v7
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    #@b0
    .line 177
    goto :goto_4

    #@b1
    .line 178
    :goto_2
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 179
    .line 180
    #@b4
    .line 181
    move-result-object v8

    #@b5
    .line 182
    iget-object v8, v8, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 183
    #@b7
    .line 184
    const-string v9, "Failed to read from channel"

    .line 185
    #@b9
    .line 186
    invoke-virtual {v8, v1, v9}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    #@bc
    .line 189
    goto :goto_4

    #@bd
    .line 190
    :cond_4
    :goto_3
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 191
    .line 192
    #@c0
    .line 193
    move-result-object v1

    #@c1
    .line 194
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 195
    #@c3
    .line 196
    invoke-virtual {v1, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 197
    .line 198
    #@c6
    .line 199
    :cond_5
    :goto_4
    invoke-virtual {v2}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 200
    .line 201
    #@c9
    .line 202
    move-result-object v1

    #@ca
    .line 203
    invoke-virtual {v1}, Lax/bd/d1;->j()V

    .line 204
    .line 205
    #@cd
    .line 206
    iget v1, v1, Lax/bd/l1;->n0:I

    .line 207
    #@cf
    .line 208
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 209
    .line 210
    #@d2
    .line 211
    move-result-object v2

    #@d3
    .line 212
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    .line 213
    .line 214
    #@d6
    .line 215
    if-le v7, v1, :cond_6

    .line 216
    #@d8
    .line 217
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 218
    .line 219
    #@db
    .line 220
    move-result-object v0

    #@dc
    .line 221
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 222
    #@de
    .line 223
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    #@e1
    .line 226
    move-result-object v2

    #@e2
    .line 227
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 228
    .line 229
    #@e5
    .line 230
    move-result-object v1

    #@e6
    .line 231
    const-string v3, "Panic: can\'t downgrade version. Previous, current version"

    .line 232
    #@e8
    .line 233
    invoke-virtual {v0, v3, v2, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    #@eb
    .line 236
    return-void

    #@ec
    .line 237
    :cond_6
    if-ge v7, v1, :cond_b

    .line 238
    #@ee
    .line 239
    iget-object v2, p0, Lax/bd/b9;->G0:Ljava/nio/channels/FileChannel;

    .line 240
    #@f0
    .line 241
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 242
    .line 243
    #@f3
    .line 244
    move-result-object v8

    #@f4
    .line 245
    invoke-virtual {v8}, Lax/bd/z2;->i()V

    .line 246
    .line 247
    #@f7
    .line 248
    if-eqz v2, :cond_9

    .line 249
    #@f9
    .line 250
    invoke-virtual {v2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->isOpen()Z

    .line 251
    .line 252
    #@fc
    .line 253
    move-result v8

    #@fd
    .line 254
    if-nez v8, :cond_7

    .line 255
    #@ff
    .line 256
    goto :goto_7

    #@100
    .line 257
    :cond_7
    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 258
    .line 259
    #@103
    .line 260
    move-result-object v3

    #@104
    .line 261
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 262
    .line 263
    #@107
    .line 264
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 265
    .line 266
    #@10a
    .line 267
    :try_start_2
    invoke-virtual {v2, v4, v5}, Ljava/nio/channels/FileChannel;->truncate(J)Ljava/nio/channels/FileChannel;

    .line 268
    .line 269
    #@10d
    .line 270
    invoke-virtual {v2, v3}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;)I

    .line 271
    .line 272
    #@110
    .line 273
    invoke-virtual {v2, v0}, Ljava/nio/channels/FileChannel;->force(Z)V

    .line 274
    .line 275
    #@113
    .line 276
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 277
    .line 278
    #@116
    .line 279
    move-result-wide v3

    #@117
    .line 280
    const-wide/16 v5, 0x4

    .line 281
    #@119
    .line 282
    cmp-long v0, v3, v5

    .line 283
    #@11b
    .line 284
    if-eqz v0, :cond_8

    .line 285
    #@11d
    .line 286
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 287
    .line 288
    #@120
    .line 289
    move-result-object v0

    #@121
    .line 290
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 291
    #@123
    .line 292
    const-string v3, "Error writing to channel. Bytes written"

    .line 293
    #@125
    .line 294
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 295
    .line 296
    #@128
    .line 297
    move-result-wide v4

    #@129
    .line 298
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 299
    .line 300
    #@12c
    .line 301
    move-result-object v2

    #@12d
    .line 302
    invoke-virtual {v0, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 303
    .line 304
    #@130
    .line 305
    goto :goto_5

    #@131
    .line 306
    :catch_1
    move-exception v0

    #@132
    .line 307
    goto :goto_6

    #@133
    .line 308
    :cond_8
    :goto_5
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 309
    .line 310
    #@136
    .line 311
    move-result-object v0

    #@137
    .line 312
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 313
    #@139
    .line 314
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    #@13c
    .line 317
    move-result-object v2

    #@13d
    .line 318
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 319
    .line 320
    #@140
    .line 321
    move-result-object v1

    #@141
    .line 322
    const-string v3, "Storage version upgraded. Previous, current version"

    .line 323
    #@143
    .line 324
    invoke-virtual {v0, v3, v2, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    .line 326
    #@146
    .line 327
    return-void

    #@147
    .line 328
    :goto_6
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 329
    .line 330
    #@14a
    .line 331
    move-result-object v2

    #@14b
    .line 332
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 333
    #@14d
    .line 334
    const-string v3, "Failed to write to channel"

    .line 335
    #@14f
    .line 336
    invoke-virtual {v2, v0, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 337
    .line 338
    #@152
    .line 339
    goto :goto_8

    #@153
    .line 340
    :cond_9
    :goto_7
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 341
    .line 342
    #@156
    .line 343
    move-result-object v0

    #@157
    .line 344
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 345
    #@159
    .line 346
    invoke-virtual {v0, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 347
    .line 348
    #@15c
    .line 349
    :goto_8
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 350
    .line 351
    #@15f
    .line 352
    move-result-object v0

    #@160
    .line 353
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 354
    #@162
    .line 355
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    #@165
    .line 358
    move-result-object v2

    #@166
    .line 359
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    #@169
    .line 362
    move-result-object v1

    #@16a
    .line 363
    const-string v3, "Storage version upgrade failed. Previous, current version"

    .line 364
    #@16c
    .line 365
    invoke-virtual {v0, v3, v2, v1}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 366
    .line 367
    #@16f
    .line 368
    return-void

    #@170
    .line 369
    :catch_2
    move-exception v0

    #@171
    .line 370
    goto :goto_9

    #@172
    .line 371
    :catch_3
    move-exception v0

    #@173
    .line 372
    goto :goto_a

    #@174
    .line 373
    :catch_4
    move-exception v0

    #@175
    .line 374
    goto :goto_b

    #@176
    .line 375
    :cond_a
    :try_start_3
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 376
    .line 377
    #@179
    .line 378
    move-result-object v0

    #@17a
    .line 379
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 380
    #@17c
    .line 381
    const-string v1, "Storage concurrent data access panic"

    .line 382
    #@17e
    .line 383
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/nio/channels/OverlappingFileLockException; {:try_start_3 .. :try_end_3} :catch_2

    .line 384
    .line 385
    #@181
    .line 386
    goto :goto_c

    #@182
    .line 387
    :goto_9
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 388
    .line 389
    #@185
    .line 390
    move-result-object v1

    #@186
    .line 391
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 392
    #@188
    .line 393
    const-string v2, "Storage lock already acquired"

    .line 394
    #@18a
    .line 395
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    .line 397
    #@18d
    .line 398
    goto :goto_c

    #@18e
    .line 399
    :goto_a
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 400
    .line 401
    #@191
    .line 402
    move-result-object v1

    #@192
    .line 403
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 404
    #@194
    .line 405
    const-string v2, "Failed to access storage lock file"

    .line 406
    #@196
    .line 407
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 408
    .line 409
    #@199
    .line 410
    goto :goto_c

    #@19a
    .line 411
    :goto_b
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 412
    .line 413
    #@19d
    .line 414
    move-result-object v1

    #@19e
    .line 415
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 416
    #@1a0
    .line 417
    const-string v2, "Failed to acquire storage lock"

    .line 418
    #@1a2
    .line 419
    invoke-virtual {v1, v0, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 420
    .line 421
    #@1a5
    .line 422
    :cond_b
    :goto_c
    return-void
.end method

.method public final D(Ljava/lang/String;Lax/bd/n;)I
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/b9;->q:Lax/bd/u2;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/bd/u2;->D(Ljava/lang/String;)Lax/xc/z3;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    const/4 v2, 0x1

    #@7
    .line 8
    sget-object v3, Lax/bd/k4;->n0:Lax/bd/k4;

    .line 9
    #@9
    .line 10
    if-nez v1, :cond_0

    .line 11
    #@b
    .line 12
    sget-object p1, Lax/bd/m;->s0:Lax/bd/m;

    .line 13
    #@d
    .line 14
    invoke-virtual {p2, v3, p1}, Lax/bd/n;->e(Lax/bd/k4;Lax/bd/m;)V

    .line 15
    .line 16
    #@10
    .line 17
    return v2

    #@11
    .line 18
    :cond_0
    iget-object v1, p0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 19
    #@13
    .line 20
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 21
    .line 22
    #@16
    .line 23
    invoke-virtual {v1, p1}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v1

    #@1a
    .line 27
    if-eqz v1, :cond_1

    .line 28
    #@1c
    .line 29
    invoke-virtual {v1}, Lax/bd/d2;->s()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    invoke-static {v1}, Lax/bd/w0;->b(Ljava/lang/String;)Lax/bd/w0;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v1

    #@24
    .line 37
    iget-object v1, v1, Lax/bd/w0;->a:Ljava/lang/Object;

    .line 38
    #@26
    .line 39
    check-cast v1, Lax/bd/i4;

    .line 40
    #@28
    .line 41
    sget-object v4, Lax/bd/i4;->Y:Lax/bd/i4;

    .line 42
    #@2a
    .line 43
    if-ne v1, v4, :cond_1

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0, p1, v3}, Lax/bd/u2;->m(Ljava/lang/String;Lax/bd/k4;)Lax/bd/i4;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v1

    #@30
    .line 49
    sget-object v4, Lax/bd/i4;->X:Lax/bd/i4;

    .line 50
    #@32
    .line 51
    if-eq v1, v4, :cond_1

    .line 52
    #@34
    .line 53
    sget-object p1, Lax/bd/m;->r0:Lax/bd/m;

    .line 54
    #@36
    .line 55
    invoke-virtual {p2, v3, p1}, Lax/bd/n;->e(Lax/bd/k4;Lax/bd/m;)V

    .line 56
    .line 57
    #@39
    .line 58
    sget-object p1, Lax/bd/i4;->n0:Lax/bd/i4;

    .line 59
    #@3b
    .line 60
    if-ne v1, p1, :cond_2

    .line 61
    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :cond_1
    sget-object v1, Lax/bd/m;->Y:Lax/bd/m;

    .line 64
    #@40
    .line 65
    invoke-virtual {p2, v3, v1}, Lax/bd/n;->e(Lax/bd/k4;Lax/bd/m;)V

    .line 66
    .line 67
    #@43
    .line 68
    invoke-virtual {v0, p1, v3}, Lax/bd/u2;->C(Ljava/lang/String;Lax/bd/k4;)Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result p1

    #@47
    .line 72
    if-eqz p1, :cond_2

    .line 73
    #@49
    .line 74
    :goto_0
    const/4 p1, 0x0

    #@4a
    .line 75
    return p1

    #@4b
    .line 76
    :cond_2
    return v2
.end method

.method public final E(Lax/xc/k5;)Ljava/util/HashMap;
    .locals 5

    #@0
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 7
    .line 8
    #@8
    .line 9
    new-instance v1, Ljava/util/HashMap;

    .line 10
    #@a
    .line 11
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Lax/xc/k5;->q()Ljava/util/List;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p1

    #@11
    .line 18
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p1

    #@15
    .line 22
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v2

    #@19
    .line 26
    if-eqz v2, :cond_1

    .line 27
    #@1b
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v2

    #@1f
    .line 32
    check-cast v2, Lax/xc/n5;

    .line 33
    #@21
    .line 34
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v3

    #@25
    .line 38
    const-string v4, "gad_"

    .line 39
    #@27
    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v3

    #@2b
    .line 44
    if-eqz v3, :cond_0

    .line 45
    #@2d
    .line 46
    invoke-static {v2}, Lax/bd/e9;->x(Lax/xc/n5;)Ljava/io/Serializable;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v3

    #@31
    .line 50
    if-eqz v3, :cond_0

    .line 51
    #@33
    .line 52
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v2

    #@37
    .line 56
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :cond_1
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p1

    #@3f
    .line 64
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object p1

    #@43
    .line 68
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v1

    #@47
    .line 72
    if-eqz v1, :cond_2

    .line 73
    #@49
    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v1

    #@4d
    .line 78
    check-cast v1, Ljava/util/Map$Entry;

    .line 79
    #@4f
    .line 80
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v2

    #@53
    .line 84
    check-cast v2, Ljava/lang/String;

    .line 85
    #@55
    .line 86
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v1

    #@59
    .line 90
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v1

    #@5d
    .line 94
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    #@60
    .line 97
    goto :goto_1

    #@61
    .line 98
    :cond_2
    return-object v0
.end method

.method public final F()V
    .locals 6

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/bd/b9;->z0:Ljava/util/LinkedList;

    .line 9
    #@9
    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v0

    #@d
    .line 14
    if-nez v0, :cond_3

    .line 15
    #@f
    .line 16
    iget-object v0, p0, Lax/bd/b9;->Q0:Lax/bd/t8;

    .line 17
    #@11
    .line 18
    if-nez v0, :cond_0

    .line 19
    #@13
    .line 20
    iget-object v0, p0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 21
    #@15
    .line 22
    new-instance v1, Lax/bd/t8;

    .line 23
    #@17
    .line 24
    invoke-direct {v1, p0, v0}, Lax/bd/t8;-><init>(Lax/bd/b9;Lax/bd/h4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iput-object v1, p0, Lax/bd/b9;->Q0:Lax/bd/t8;

    .line 28
    #@1c
    .line 29
    move-object v0, v1

    #@1d
    .line 30
    :cond_0
    iget-wide v0, v0, Lax/bd/y;->c:J

    .line 31
    #@1f
    .line 32
    const-wide/16 v2, 0x0

    .line 33
    #@21
    .line 34
    cmp-long v4, v0, v2

    .line 35
    #@23
    .line 36
    if-eqz v4, :cond_1

    .line 37
    #@25
    .line 38
    return-void

    #@26
    .line 39
    :cond_1
    invoke-virtual {p0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    #@2d
    .line 46
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 47
    .line 48
    #@30
    .line 49
    move-result-wide v0

    #@31
    .line 50
    iget-wide v4, p0, Lax/bd/b9;->R0:J

    .line 51
    #@33
    .line 52
    sub-long/2addr v0, v4

    #@34
    .line 53
    sget-object v4, Lax/bd/a1;->C0:Lax/bd/z0;

    .line 54
    #@36
    .line 55
    const/4 v5, 0x0

    #@37
    .line 56
    invoke-virtual {v4, v5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v4

    #@3b
    .line 60
    check-cast v4, Ljava/lang/Integer;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    #@40
    .line 65
    move-result v4

    #@41
    .line 66
    int-to-long v4, v4

    #@42
    .line 67
    sub-long/2addr v4, v0

    #@43
    .line 68
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 69
    .line 70
    #@46
    .line 71
    move-result-wide v0

    #@47
    .line 72
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v2

    #@4b
    .line 76
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 77
    #@4d
    .line 78
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v3

    #@51
    .line 82
    const-string v4, "Scheduling notify next app runnable, delay in ms"

    .line 83
    #@53
    .line 84
    invoke-virtual {v2, v3, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    #@56
    .line 87
    iget-object v2, p0, Lax/bd/b9;->Q0:Lax/bd/t8;

    .line 88
    #@58
    .line 89
    if-nez v2, :cond_2

    .line 90
    #@5a
    .line 91
    iget-object v2, p0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 92
    #@5c
    .line 93
    new-instance v3, Lax/bd/t8;

    .line 94
    #@5e
    .line 95
    invoke-direct {v3, p0, v2}, Lax/bd/t8;-><init>(Lax/bd/b9;Lax/bd/h4;)V

    .line 96
    .line 97
    #@61
    .line 98
    iput-object v3, p0, Lax/bd/b9;->Q0:Lax/bd/t8;

    .line 99
    #@63
    .line 100
    move-object v2, v3

    #@64
    .line 101
    :cond_2
    invoke-virtual {v2, v0, v1}, Lax/bd/y;->b(J)V

    .line 102
    .line 103
    #@67
    .line 104
    :cond_3
    return-void
.end method

.method public final G(JLjava/lang/String;)Z
    .locals 46

    #@0
    move-object/from16 v1, p0

    #@2
    .line 1
    const-string v0, "1"

    #@4
    const-string v2, "_ai"

    #@6
    const-string v3, "purchase"

    #@8
    const-string v4, "items"

    #@a
    const-wide/16 v5, 0x1

    #@c
    .line 2
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@f
    move-result-object v7

    #@10
    .line 3
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@13
    move-result-object v8

    #@14
    invoke-virtual {v8}, Lax/bd/v;->W()V

    #@17
    :try_start_0
    new-instance v15, Lax/bd/y8;

    #@19
    .line 4
    invoke-direct {v15, v1}, Lax/bd/y8;-><init>(Lax/bd/b9;)V

    #@1c
    .line 5
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@1f
    move-result-object v9

    #@20
    iget-wide v13, v1, Lax/bd/b9;->J0:J

    #@22
    move-wide/from16 v11, p1

    #@24
    move-object/from16 v10, p3

    #@26
    .line 6
    invoke-virtual/range {v9 .. v15}, Lax/bd/v;->U(Ljava/lang/String;JJLax/bd/y8;)V

    #@29
    iget-object v8, v15, Lax/bd/y8;->c:Ljava/util/ArrayList;

    #@2b
    if-eqz v8, :cond_0

    #@2d
    .line 7
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    #@30
    move-result v8

    #@31
    if-eqz v8, :cond_1

    #@33
    :cond_0
    const/4 v4, 0x0

    #@34
    goto/16 :goto_41

    #@36
    .line 8
    :cond_1
    iget-object v8, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@38
    .line 9
    invoke-virtual {v8}, Lax/xc/g9;->k()Lax/xc/c9;

    #@3b
    move-result-object v8

    #@3c
    check-cast v8, Lax/xc/t5;

    #@3e
    .line 10
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@41
    iget-object v10, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@43
    .line 11
    check-cast v10, Lax/xc/u5;

    #@45
    invoke-virtual {v10}, Lax/xc/u5;->b0()V

    #@48
    const/4 v9, -0x1

    #@49
    const/4 v11, -0x1

    #@4a
    const/4 v12, 0x0

    #@4b
    const/4 v13, 0x0

    #@4c
    const/4 v14, 0x0

    #@4d
    const/16 v16, 0x0

    #@4f
    const/16 v17, 0x0

    #@51
    const/16 v18, 0x0

    #@53
    .line 12
    :goto_0
    iget-object v10, v15, Lax/bd/y8;->c:Ljava/util/ArrayList;

    #@55
    .line 13
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    #@58
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@59
    const-string v5, "_et"

    #@5b
    const-string v6, "_fr"

    #@5d
    move/from16 v21, v13

    #@5f
    const-string v13, "_e"

    #@61
    move/from16 v22, v14

    #@63
    iget-object v14, v1, Lax/bd/b9;->u0:Lax/bd/d3;

    #@65
    move-object/from16 v23, v7

    #@67
    const-string v7, "_c"

    #@69
    move-object/from16 v24, v4

    #@6b
    if-ge v12, v10, :cond_31

    #@6d
    :try_start_1
    iget-object v10, v15, Lax/bd/y8;->c:Ljava/util/ArrayList;

    #@6f
    .line 14
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@72
    move-result-object v10

    #@73
    check-cast v10, Lax/xc/k5;

    #@75
    invoke-virtual {v10}, Lax/xc/g9;->k()Lax/xc/c9;

    #@78
    move-result-object v10

    #@79
    check-cast v10, Lax/xc/j5;

    #@7b
    const/16 v25, 0x1

    #@7d
    .line 15
    invoke-virtual {v1}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@80
    move-result-object v4

    #@81
    move/from16 v26, v12

    #@83
    iget-object v12, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@85
    .line 16
    invoke-virtual {v12}, Lax/xc/u5;->q()Ljava/lang/String;

    #@88
    move-result-object v12

    #@89
    move/from16 v27, v11

    #@8b
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@8e
    move-result-object v11

    #@8f
    invoke-virtual {v4, v12, v11}, Lax/bd/u2;->x(Ljava/lang/String;Ljava/lang/String;)Z

    #@92
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@93
    const-string v11, "_err"

    #@95
    if-eqz v4, :cond_4

    #@97
    .line 17
    :try_start_2
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@9a
    move-result-object v4

    #@9b
    .line 18
    iget-object v4, v4, Lax/bd/w1;->r0:Lax/bd/u1;

    #@9d
    .line 19
    const-string v5, "Dropping blocked raw event. appId"

    #@9f
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@a1
    .line 20
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@a4
    move-result-object v6

    #@a5
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@a8
    move-result-object v6

    #@a9
    .line 21
    iget-object v7, v14, Lax/bd/d3;->s0:Lax/bd/p1;

    #@ab
    .line 22
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@ae
    move-result-object v12

    #@af
    invoke-virtual {v7, v12}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@b2
    move-result-object v7

    #@b3
    .line 23
    invoke-virtual {v4, v5, v6, v7}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@b6
    .line 24
    invoke-virtual {v1}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@b9
    move-result-object v4

    #@ba
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@bc
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@bf
    move-result-object v5

    #@c0
    .line 25
    const-string v6, "measurement.upload.blacklist_internal"

    #@c2
    invoke-virtual {v4, v5, v6}, Lax/bd/u2;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    #@c5
    move-result-object v4

    #@c6
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@c9
    move-result v4

    #@ca
    if-nez v4, :cond_3

    #@cc
    .line 26
    invoke-virtual {v1}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@cf
    move-result-object v4

    #@d0
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@d2
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@d5
    move-result-object v5

    #@d6
    .line 27
    const-string v6, "measurement.upload.blacklist_public"

    #@d8
    invoke-virtual {v4, v5, v6}, Lax/bd/u2;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    #@db
    move-result-object v4

    #@dc
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@df
    move-result v4

    #@e0
    if-eqz v4, :cond_2

    #@e2
    goto :goto_1

    #@e3
    .line 28
    :cond_2
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@e6
    move-result-object v4

    #@e7
    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@ea
    move-result v4

    #@eb
    if-nez v4, :cond_3

    #@ed
    .line 29
    invoke-virtual {v1}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@f0
    iget-object v4, v1, Lax/bd/b9;->S0:Lax/bd/x8;

    #@f2
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@f4
    .line 30
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@f7
    move-result-object v29

    #@f8
    const-string v31, "_ev"

    #@fa
    .line 31
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@fd
    move-result-object v32

    #@fe
    const/16 v33, 0x0

    #@100
    const/16 v30, 0xb

    #@102
    move-object/from16 v28, v4

    #@104
    .line 32
    invoke-static/range {v28 .. v33}, Lax/bd/j9;->y(Lax/bd/i9;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    #@107
    goto :goto_1

    #@108
    :catchall_0
    move-exception v0

    #@109
    goto/16 :goto_43

    #@10b
    :cond_3
    :goto_1
    move-object/from16 v30, v2

    #@10d
    move-object/from16 v31, v3

    #@10f
    move/from16 v13, v21

    #@111
    move-object/from16 v7, v24

    #@113
    move/from16 v4, v26

    #@115
    move/from16 v11, v27

    #@117
    :goto_2
    move/from16 v14, v22

    #@119
    goto/16 :goto_1c

    #@11b
    .line 33
    :cond_4
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@11e
    move-result-object v4

    #@11f
    .line 34
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@122
    move-result v12
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@123
    move/from16 v28, v12

    #@125
    const-string v12, "ecommerce_purchase"

    #@127
    move-object/from16 v29, v5

    #@129
    const-string v5, "_iap"

    #@12b
    if-nez v28, :cond_6

    #@12d
    .line 35
    :try_start_3
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@130
    move-result v28

    #@131
    if-nez v28, :cond_6

    #@133
    .line 36
    invoke-virtual {v4, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@136
    move-result v4

    #@137
    if-eqz v4, :cond_5

    #@139
    goto :goto_3

    #@13a
    :cond_5
    move-object/from16 v28, v8

    #@13c
    goto :goto_5

    #@13d
    .line 37
    :cond_6
    :goto_3
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@140
    move-result-object v4

    #@141
    move-object/from16 v28, v8

    #@143
    const-string v8, "_ct"

    #@145
    .line 38
    invoke-virtual {v4, v8}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@148
    if-nez v22, :cond_7

    #@14a
    iget-object v8, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@14c
    .line 39
    invoke-virtual {v8}, Lax/xc/u5;->q()Ljava/lang/String;

    #@14f
    move-result-object v8

    #@150
    .line 40
    invoke-virtual {v1, v8, v3}, Lax/bd/b9;->P(Ljava/lang/String;Ljava/lang/String;)Z

    #@153
    move-result v22

    #@154
    if-eqz v22, :cond_7

    #@156
    .line 41
    invoke-virtual {v1, v8, v5}, Lax/bd/b9;->P(Ljava/lang/String;Ljava/lang/String;)Z

    #@159
    move-result v5

    #@15a
    if-eqz v5, :cond_7

    #@15c
    .line 42
    invoke-virtual {v1, v8, v12}, Lax/bd/b9;->P(Ljava/lang/String;Ljava/lang/String;)Z

    #@15f
    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@160
    if-eqz v5, :cond_7

    #@162
    const-string v5, "new"

    #@164
    goto :goto_4

    #@165
    .line 43
    :cond_7
    const-string v5, "returning"

    #@167
    :goto_4
    :try_start_4
    invoke-virtual {v4, v5}, Lax/xc/m5;->m(Ljava/lang/String;)V

    #@16a
    .line 44
    invoke-virtual {v4}, Lax/xc/c9;->i()Lax/xc/g9;

    #@16d
    move-result-object v4

    #@16e
    check-cast v4, Lax/xc/n5;

    #@170
    .line 45
    invoke-virtual {v10, v4}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@173
    const/16 v22, 0x1

    #@175
    .line 46
    :goto_5
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@178
    move-result-object v4

    #@179
    .line 47
    sget-object v5, Lax/bd/m4;->Z:[Ljava/lang/String;

    #@17b
    sget-object v8, Lax/bd/m4;->X:[Ljava/lang/String;

    #@17d
    invoke-static {v2, v5, v8}, Lax/bd/k0;->l(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    #@180
    move-result-object v5

    #@181
    .line 48
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@184
    move-result v4

    #@185
    if-eqz v4, :cond_9

    #@187
    .line 49
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@18a
    iget-object v4, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@18c
    .line 50
    check-cast v4, Lax/xc/k5;

    #@18e
    invoke-virtual {v4, v2}, Lax/xc/k5;->G(Ljava/lang/String;)V

    #@191
    .line 51
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@194
    move-result-object v4

    #@195
    .line 52
    iget-object v4, v4, Lax/bd/w1;->w0:Lax/bd/u1;

    #@197
    .line 53
    const-string v5, "Renaming ad_impression to _ai"

    #@199
    invoke-virtual {v4, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    #@19c
    .line 54
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@19f
    move-result-object v4

    #@1a0
    .line 55
    invoke-virtual {v4}, Lax/bd/w1;->o()Ljava/lang/String;

    #@1a3
    move-result-object v4

    #@1a4
    const/4 v5, 0x5

    #@1a5
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    #@1a8
    move-result v4

    #@1a9
    if-eqz v4, :cond_9

    #@1ab
    const/4 v4, 0x0

    #@1ac
    .line 56
    :goto_6
    iget-object v5, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@1ae
    check-cast v5, Lax/xc/k5;

    #@1b0
    invoke-virtual {v5}, Lax/xc/k5;->r()I

    #@1b3
    move-result v5

    #@1b4
    if-ge v4, v5, :cond_9

    #@1b6
    .line 57
    const-string v5, "ad_platform"

    #@1b8
    .line 58
    invoke-virtual {v10, v4}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@1bb
    move-result-object v8

    #@1bc
    invoke-virtual {v8}, Lax/xc/n5;->r()Ljava/lang/String;

    #@1bf
    move-result-object v8

    #@1c0
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@1c3
    move-result v5

    #@1c4
    if-eqz v5, :cond_8

    #@1c6
    .line 59
    invoke-virtual {v10, v4}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@1c9
    move-result-object v5

    #@1ca
    invoke-virtual {v5}, Lax/xc/n5;->t()Ljava/lang/String;

    #@1cd
    move-result-object v5

    #@1ce
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    #@1d1
    move-result v5

    #@1d2
    if-nez v5, :cond_8

    #@1d4
    const-string v5, "admob"

    #@1d6
    .line 60
    invoke-virtual {v10, v4}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@1d9
    move-result-object v8

    #@1da
    invoke-virtual {v8}, Lax/xc/n5;->t()Ljava/lang/String;

    #@1dd
    move-result-object v8

    #@1de
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    #@1e1
    move-result v5

    #@1e2
    if-eqz v5, :cond_8

    #@1e4
    .line 61
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@1e7
    move-result-object v5

    #@1e8
    .line 62
    iget-object v5, v5, Lax/bd/w1;->t0:Lax/bd/u1;

    #@1ea
    .line 63
    const-string v8, "AdMob ad impression logged from app. Potentially duplicative."

    #@1ec
    .line 64
    invoke-virtual {v5, v8}, Lax/bd/u1;->a(Ljava/lang/String;)V

    #@1ef
    :cond_8
    add-int/lit8 v4, v4, 0x1

    #@1f1
    goto :goto_6

    #@1f2
    .line 65
    :cond_9
    invoke-virtual {v1}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@1f5
    move-result-object v4

    #@1f6
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@1f8
    .line 66
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@1fb
    move-result-object v5

    #@1fc
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@1ff
    move-result-object v8

    #@200
    invoke-virtual {v4, v5, v8}, Lax/bd/u2;->y(Ljava/lang/String;Ljava/lang/String;)Z

    #@203
    move-result v4

    #@204
    if-nez v4, :cond_b

    #@206
    .line 67
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@209
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@20c
    move-result-object v5

    #@20d
    .line 68
    invoke-static {v5}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@210
    .line 69
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    #@213
    move-result v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@214
    const v12, 0x17333

    #@217
    if-eq v8, v12, :cond_a

    #@219
    goto :goto_7

    #@21a
    .line 70
    :cond_a
    const-string v8, "_ui"

    #@21c
    .line 71
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@21f
    move-result v5

    #@220
    if-eqz v5, :cond_c

    #@222
    :cond_b
    move-object/from16 v30, v2

    #@224
    const/4 v5, 0x0

    #@225
    const/4 v8, 0x0

    #@226
    const/4 v12, 0x0

    #@227
    goto :goto_8

    #@228
    :cond_c
    :goto_7
    move-object/from16 v30, v2

    #@22a
    move-object/from16 v31, v3

    #@22c
    const/16 v32, 0x0

    #@22e
    goto/16 :goto_d

    #@230
    .line 72
    :goto_8
    :try_start_5
    iget-object v2, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@232
    check-cast v2, Lax/xc/k5;

    #@234
    invoke-virtual {v2}, Lax/xc/k5;->r()I

    #@237
    move-result v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@238
    move-object/from16 v31, v3

    #@23a
    .line 73
    const-string v3, "_r"

    #@23c
    if-ge v5, v2, :cond_f

    #@23e
    .line 74
    :try_start_6
    invoke-virtual {v10, v5}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@241
    move-result-object v2

    #@242
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    #@245
    move-result-object v2

    #@246
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@249
    move-result v2

    #@24a
    if-eqz v2, :cond_d

    #@24c
    .line 75
    invoke-virtual {v10, v5}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@24f
    move-result-object v2

    #@250
    invoke-virtual {v2}, Lax/xc/g9;->k()Lax/xc/c9;

    #@253
    move-result-object v2

    #@254
    check-cast v2, Lax/xc/m5;

    #@256
    move/from16 v32, v4

    #@258
    const-wide/16 v3, 0x1

    #@25a
    .line 76
    invoke-virtual {v2, v3, v4}, Lax/xc/m5;->n(J)V

    #@25d
    .line 77
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@260
    move-result-object v2

    #@261
    check-cast v2, Lax/xc/n5;

    #@263
    .line 78
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@266
    iget-object v3, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@268
    .line 79
    check-cast v3, Lax/xc/k5;

    #@26a
    invoke-virtual {v3, v5, v2}, Lax/xc/k5;->B(ILax/xc/n5;)V

    #@26d
    const/4 v8, 0x1

    #@26e
    goto :goto_9

    #@26f
    :cond_d
    move/from16 v32, v4

    #@271
    .line 80
    invoke-virtual {v10, v5}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@274
    move-result-object v2

    #@275
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    #@278
    move-result-object v2

    #@279
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@27c
    move-result v2

    #@27d
    if-eqz v2, :cond_e

    #@27f
    .line 81
    invoke-virtual {v10, v5}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@282
    move-result-object v2

    #@283
    invoke-virtual {v2}, Lax/xc/g9;->k()Lax/xc/c9;

    #@286
    move-result-object v2

    #@287
    check-cast v2, Lax/xc/m5;

    #@289
    const-wide/16 v3, 0x1

    #@28b
    .line 82
    invoke-virtual {v2, v3, v4}, Lax/xc/m5;->n(J)V

    #@28e
    .line 83
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@291
    move-result-object v2

    #@292
    check-cast v2, Lax/xc/n5;

    #@294
    .line 84
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@297
    iget-object v3, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@299
    .line 85
    check-cast v3, Lax/xc/k5;

    #@29b
    invoke-virtual {v3, v5, v2}, Lax/xc/k5;->B(ILax/xc/n5;)V

    #@29e
    const/4 v12, 0x1

    #@29f
    :cond_e
    :goto_9
    add-int/lit8 v5, v5, 0x1

    #@2a1
    move-object/from16 v3, v31

    #@2a3
    move/from16 v4, v32

    #@2a5
    goto :goto_8

    #@2a6
    :cond_f
    move/from16 v32, v4

    #@2a8
    if-nez v8, :cond_10

    #@2aa
    if-eqz v32, :cond_10

    #@2ac
    .line 86
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@2af
    move-result-object v2

    #@2b0
    .line 87
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    #@2b2
    .line 88
    const-string v4, "Marking event as conversion"

    #@2b4
    .line 89
    iget-object v5, v14, Lax/bd/d3;->s0:Lax/bd/p1;

    #@2b6
    .line 90
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@2b9
    move-result-object v8

    #@2ba
    invoke-virtual {v5, v8}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@2bd
    move-result-object v5

    #@2be
    .line 91
    invoke-virtual {v2, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@2c1
    .line 92
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@2c4
    move-result-object v2

    #@2c5
    .line 93
    invoke-virtual {v2, v7}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@2c8
    const-wide/16 v4, 0x1

    #@2ca
    .line 94
    invoke-virtual {v2, v4, v5}, Lax/xc/m5;->n(J)V

    #@2cd
    .line 95
    invoke-virtual {v10, v2}, Lax/xc/j5;->o(Lax/xc/m5;)V

    #@2d0
    :cond_10
    if-nez v12, :cond_11

    #@2d2
    .line 96
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@2d5
    move-result-object v2

    #@2d6
    .line 97
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    #@2d8
    .line 98
    const-string v4, "Marking event as real-time"

    #@2da
    .line 99
    iget-object v5, v14, Lax/bd/d3;->s0:Lax/bd/p1;

    #@2dc
    .line 100
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@2df
    move-result-object v8

    #@2e0
    invoke-virtual {v5, v8}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@2e3
    move-result-object v5

    #@2e4
    .line 101
    invoke-virtual {v2, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@2e7
    .line 102
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@2ea
    move-result-object v2

    #@2eb
    invoke-virtual {v2, v3}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@2ee
    const-wide/16 v4, 0x1

    #@2f0
    invoke-virtual {v2, v4, v5}, Lax/xc/m5;->n(J)V

    #@2f3
    .line 103
    invoke-virtual {v10, v2}, Lax/xc/j5;->o(Lax/xc/m5;)V

    #@2f6
    .line 104
    :cond_11
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@2f9
    move-result-object v33

    #@2fa
    .line 105
    invoke-virtual {v1}, Lax/bd/b9;->e()J

    #@2fd
    move-result-wide v34

    #@2fe
    iget-object v2, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@300
    .line 106
    invoke-virtual {v2}, Lax/xc/u5;->q()Ljava/lang/String;

    #@303
    move-result-object v36

    #@304
    const/16 v39, 0x0

    #@306
    const/16 v40, 0x0

    #@308
    const/16 v37, 0x0

    #@30a
    const/16 v38, 0x1

    #@30c
    .line 107
    invoke-virtual/range {v33 .. v40}, Lax/bd/v;->o0(JLjava/lang/String;ZZZZ)Lax/bd/r;

    #@30f
    move-result-object v2

    #@310
    iget-wide v4, v2, Lax/bd/r;->e:J

    #@312
    .line 108
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    #@315
    move-result-object v2

    #@316
    iget-object v8, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@318
    invoke-virtual {v8}, Lax/xc/u5;->q()Ljava/lang/String;

    #@31b
    move-result-object v8

    #@31c
    .line 109
    sget-object v12, Lax/bd/a1;->p:Lax/bd/z0;

    #@31e
    invoke-virtual {v2, v8, v12}, Lax/bd/l;->q(Ljava/lang/String;Lax/bd/z0;)I

    #@321
    move-result v2

    #@322
    move-wide/from16 v33, v4

    #@324
    int-to-long v4, v2

    #@325
    cmp-long v2, v33, v4

    #@327
    if-lez v2, :cond_12

    #@329
    .line 110
    invoke-static {v10, v3}, Lax/bd/b9;->C(Lax/xc/j5;Ljava/lang/String;)V

    #@32c
    goto :goto_a

    #@32d
    :cond_12
    const/16 v16, 0x1

    #@32f
    .line 111
    :goto_a
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@332
    move-result-object v2

    #@333
    invoke-static {v2}, Lax/bd/j9;->i0(Ljava/lang/String;)Z

    #@336
    move-result v2

    #@337
    if-eqz v2, :cond_19

    #@339
    if-eqz v32, :cond_19

    #@33b
    .line 112
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@33e
    move-result-object v33

    #@33f
    .line 113
    invoke-virtual {v1}, Lax/bd/b9;->e()J

    #@342
    move-result-wide v34

    #@343
    iget-object v2, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@345
    .line 114
    invoke-virtual {v2}, Lax/xc/u5;->q()Ljava/lang/String;

    #@348
    move-result-object v36

    #@349
    const/16 v39, 0x0

    #@34b
    const/16 v40, 0x0

    #@34d
    const/16 v37, 0x1

    #@34f
    const/16 v38, 0x0

    #@351
    .line 115
    invoke-virtual/range {v33 .. v40}, Lax/bd/v;->o0(JLjava/lang/String;ZZZZ)Lax/bd/r;

    #@354
    move-result-object v2

    #@355
    iget-wide v2, v2, Lax/bd/r;->c:J

    #@357
    .line 116
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    #@35a
    move-result-object v4

    #@35b
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@35d
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@360
    move-result-object v5

    #@361
    sget-object v8, Lax/bd/a1;->o:Lax/bd/z0;

    #@363
    .line 117
    invoke-virtual {v4, v5, v8}, Lax/bd/l;->q(Ljava/lang/String;Lax/bd/z0;)I

    #@366
    move-result v4

    #@367
    int-to-long v4, v4

    #@368
    cmp-long v8, v2, v4

    #@36a
    if-lez v8, :cond_19

    #@36c
    .line 118
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@36f
    move-result-object v2

    #@370
    .line 119
    iget-object v2, v2, Lax/bd/w1;->r0:Lax/bd/u1;

    #@372
    .line 120
    const-string v3, "Too many conversions. Not logging as conversion. appId"

    #@374
    iget-object v4, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@376
    .line 121
    invoke-virtual {v4}, Lax/xc/u5;->q()Ljava/lang/String;

    #@379
    move-result-object v4

    #@37a
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@37d
    move-result-object v4

    #@37e
    .line 122
    invoke-virtual {v2, v4, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@381
    const/4 v2, 0x0

    #@382
    const/4 v3, 0x0

    #@383
    const/4 v4, 0x0

    #@384
    const/4 v5, -0x1

    #@385
    .line 123
    :goto_b
    iget-object v8, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@387
    check-cast v8, Lax/xc/k5;

    #@389
    invoke-virtual {v8}, Lax/xc/k5;->r()I

    #@38c
    move-result v8

    #@38d
    if-ge v3, v8, :cond_15

    #@38f
    .line 124
    invoke-virtual {v10, v3}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@392
    move-result-object v8

    #@393
    .line 125
    invoke-virtual {v8}, Lax/xc/n5;->r()Ljava/lang/String;

    #@396
    move-result-object v12

    #@397
    invoke-virtual {v7, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@39a
    move-result v12

    #@39b
    if-eqz v12, :cond_13

    #@39d
    .line 126
    invoke-virtual {v8}, Lax/xc/g9;->k()Lax/xc/c9;

    #@3a0
    move-result-object v2

    #@3a1
    check-cast v2, Lax/xc/m5;

    #@3a3
    move v5, v3

    #@3a4
    goto :goto_c

    #@3a5
    .line 127
    :cond_13
    invoke-virtual {v8}, Lax/xc/n5;->r()Ljava/lang/String;

    #@3a8
    move-result-object v8

    #@3a9
    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@3ac
    move-result v8

    #@3ad
    if-eqz v8, :cond_14

    #@3af
    const/4 v4, 0x1

    #@3b0
    :cond_14
    :goto_c
    add-int/lit8 v3, v3, 0x1

    #@3b2
    goto :goto_b

    #@3b3
    :cond_15
    if-eqz v4, :cond_17

    #@3b5
    if-eqz v2, :cond_16

    #@3b7
    .line 128
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@3ba
    iget-object v2, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@3bc
    .line 129
    check-cast v2, Lax/xc/k5;

    #@3be
    invoke-virtual {v2, v5}, Lax/xc/k5;->F(I)V

    #@3c1
    goto :goto_d

    #@3c2
    :cond_16
    const/4 v2, 0x0

    #@3c3
    :cond_17
    if-eqz v2, :cond_18

    #@3c5
    .line 130
    invoke-virtual {v2}, Lax/xc/c9;->h()Lax/xc/c9;

    #@3c8
    move-result-object v2

    #@3c9
    check-cast v2, Lax/xc/m5;

    #@3cb
    .line 131
    invoke-virtual {v2, v11}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@3ce
    const-wide/16 v3, 0xa

    #@3d0
    .line 132
    invoke-virtual {v2, v3, v4}, Lax/xc/m5;->n(J)V

    #@3d3
    .line 133
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@3d6
    move-result-object v2

    #@3d7
    check-cast v2, Lax/xc/n5;

    #@3d9
    .line 134
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@3dc
    iget-object v3, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@3de
    .line 135
    check-cast v3, Lax/xc/k5;

    #@3e0
    invoke-virtual {v3, v5, v2}, Lax/xc/k5;->B(ILax/xc/n5;)V

    #@3e3
    goto :goto_d

    #@3e4
    .line 136
    :cond_18
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@3e7
    move-result-object v2

    #@3e8
    .line 137
    iget-object v2, v2, Lax/bd/w1;->o0:Lax/bd/u1;

    #@3ea
    .line 138
    const-string v3, "Did not find conversion parameter. appId"

    #@3ec
    iget-object v4, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@3ee
    .line 139
    invoke-virtual {v4}, Lax/xc/u5;->q()Ljava/lang/String;

    #@3f1
    move-result-object v4

    #@3f2
    invoke-static {v4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@3f5
    move-result-object v4

    #@3f6
    .line 140
    invoke-virtual {v2, v4, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@3f9
    :cond_19
    :goto_d
    if-eqz v32, :cond_1e

    #@3fb
    .line 141
    new-instance v2, Ljava/util/ArrayList;

    #@3fd
    .line 142
    invoke-virtual {v10}, Lax/xc/j5;->l()Ljava/util/List;

    #@400
    move-result-object v3

    #@401
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    #@404
    const/4 v3, 0x0

    #@405
    const/4 v4, -0x1

    #@406
    const/4 v5, -0x1

    #@407
    .line 143
    :goto_e
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    #@40a
    move-result v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    #@40b
    const-string v11, "currency"

    #@40d
    const-string v12, "value"

    #@40f
    if-ge v3, v8, :cond_1c

    #@411
    .line 144
    :try_start_7
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@414
    move-result-object v8

    #@415
    check-cast v8, Lax/xc/n5;

    #@417
    invoke-virtual {v8}, Lax/xc/n5;->r()Ljava/lang/String;

    #@41a
    move-result-object v8

    #@41b
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@41e
    move-result v8

    #@41f
    if-eqz v8, :cond_1a

    #@421
    move v4, v3

    #@422
    goto :goto_f

    #@423
    .line 145
    :cond_1a
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@426
    move-result-object v8

    #@427
    check-cast v8, Lax/xc/n5;

    #@429
    invoke-virtual {v8}, Lax/xc/n5;->r()Ljava/lang/String;

    #@42c
    move-result-object v8

    #@42d
    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@430
    move-result v8

    #@431
    if-eqz v8, :cond_1b

    #@433
    move v5, v3

    #@434
    :cond_1b
    :goto_f
    add-int/lit8 v3, v3, 0x1

    #@436
    goto :goto_e

    #@437
    :cond_1c
    const/4 v3, -0x1

    #@438
    if-ne v4, v3, :cond_1d

    #@43a
    goto/16 :goto_12

    #@43c
    .line 146
    :cond_1d
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@43f
    move-result-object v3

    #@440
    check-cast v3, Lax/xc/n5;

    #@442
    invoke-virtual {v3}, Lax/xc/n5;->u()Z

    #@445
    move-result v3

    #@446
    if-nez v3, :cond_1f

    #@448
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@44b
    move-result-object v3

    #@44c
    check-cast v3, Lax/xc/n5;

    #@44e
    invoke-virtual {v3}, Lax/xc/n5;->y()Z

    #@451
    move-result v3

    #@452
    if-nez v3, :cond_1f

    #@454
    .line 147
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@457
    move-result-object v2

    #@458
    .line 148
    iget-object v2, v2, Lax/bd/w1;->t0:Lax/bd/u1;

    #@45a
    .line 149
    const-string v3, "Value must be specified with a numeric type."

    #@45c
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    #@45f
    .line 150
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@462
    iget-object v2, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@464
    .line 151
    check-cast v2, Lax/xc/k5;

    #@466
    invoke-virtual {v2, v4}, Lax/xc/k5;->F(I)V

    #@469
    .line 152
    invoke-static {v10, v7}, Lax/bd/b9;->C(Lax/xc/j5;Ljava/lang/String;)V

    #@46c
    const/16 v2, 0x12

    #@46e
    .line 153
    invoke-static {v10, v2, v12}, Lax/bd/b9;->d0(Lax/xc/j5;ILjava/lang/String;)V

    #@471
    :cond_1e
    const/4 v3, -0x1

    #@472
    goto :goto_12

    #@473
    :cond_1f
    const/4 v3, -0x1

    #@474
    if-ne v5, v3, :cond_20

    #@476
    goto :goto_11

    #@477
    .line 154
    :cond_20
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@47a
    move-result-object v2

    #@47b
    check-cast v2, Lax/xc/n5;

    #@47d
    invoke-virtual {v2}, Lax/xc/n5;->t()Ljava/lang/String;

    #@480
    move-result-object v2

    #@481
    .line 155
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    #@484
    move-result v5

    #@485
    const/4 v8, 0x3

    #@486
    if-ne v5, v8, :cond_21

    #@488
    const/4 v5, 0x0

    #@489
    .line 156
    :goto_10
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    #@48c
    move-result v8

    #@48d
    if-ge v5, v8, :cond_22

    #@48f
    .line 157
    invoke-virtual {v2, v5}, Ljava/lang/String;->codePointAt(I)I

    #@492
    move-result v8

    #@493
    .line 158
    invoke-static {v8}, Ljava/lang/Character;->isLetter(I)Z

    #@496
    move-result v12

    #@497
    if-eqz v12, :cond_21

    #@499
    .line 159
    invoke-static {v8}, Ljava/lang/Character;->charCount(I)I

    #@49c
    move-result v8

    #@49d
    add-int/2addr v5, v8

    #@49e
    goto :goto_10

    #@49f
    .line 160
    :cond_21
    :goto_11
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@4a2
    move-result-object v2

    #@4a3
    .line 161
    iget-object v2, v2, Lax/bd/w1;->t0:Lax/bd/u1;

    #@4a5
    .line 162
    const-string v5, "Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter."

    #@4a7
    .line 163
    invoke-virtual {v2, v5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    #@4aa
    .line 164
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@4ad
    iget-object v2, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@4af
    .line 165
    check-cast v2, Lax/xc/k5;

    #@4b1
    invoke-virtual {v2, v4}, Lax/xc/k5;->F(I)V

    #@4b4
    .line 166
    invoke-static {v10, v7}, Lax/bd/b9;->C(Lax/xc/j5;Ljava/lang/String;)V

    #@4b7
    const/16 v2, 0x13

    #@4b9
    .line 167
    invoke-static {v10, v2, v11}, Lax/bd/b9;->d0(Lax/xc/j5;ILjava/lang/String;)V

    #@4bc
    .line 168
    :cond_22
    :goto_12
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@4bf
    move-result-object v2

    #@4c0
    invoke-virtual {v13, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@4c3
    move-result v2

    #@4c4
    const-wide/16 v4, 0x3e8

    #@4c6
    if-eqz v2, :cond_26

    #@4c8
    .line 169
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@4cb
    invoke-virtual {v10}, Lax/xc/c9;->i()Lax/xc/g9;

    #@4ce
    move-result-object v2

    #@4cf
    check-cast v2, Lax/xc/k5;

    #@4d1
    invoke-static {v2, v6}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    #@4d4
    move-result-object v2

    #@4d5
    if-nez v2, :cond_24

    #@4d7
    if-eqz v18, :cond_23

    #@4d9
    .line 170
    invoke-virtual/range {v18 .. v18}, Lax/xc/j5;->q()J

    #@4dc
    move-result-wide v6

    #@4dd
    invoke-virtual {v10}, Lax/xc/j5;->q()J

    #@4e0
    move-result-wide v11

    #@4e1
    sub-long/2addr v6, v11

    #@4e2
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    #@4e5
    move-result-wide v6

    #@4e6
    cmp-long v2, v6, v4

    #@4e8
    if-gtz v2, :cond_23

    #@4ea
    .line 171
    invoke-virtual/range {v18 .. v18}, Lax/xc/c9;->h()Lax/xc/c9;

    #@4ed
    move-result-object v2

    #@4ee
    check-cast v2, Lax/xc/j5;

    #@4f0
    .line 172
    invoke-virtual {v1, v10, v2}, Lax/bd/b9;->I(Lax/xc/j5;Lax/xc/j5;)Z

    #@4f3
    move-result v4

    #@4f4
    if-eqz v4, :cond_23

    #@4f6
    move-object/from16 v8, v28

    #@4f8
    .line 173
    invoke-virtual {v8, v9, v2}, Lax/xc/t5;->c0(ILax/xc/j5;)V

    #@4fb
    move/from16 v11, v27

    #@4fd
    :goto_13
    const/16 v17, 0x0

    #@4ff
    const/16 v18, 0x0

    #@501
    goto :goto_15

    #@502
    :cond_23
    move-object/from16 v8, v28

    #@504
    move-object/from16 v17, v10

    #@506
    move/from16 v11, v21

    #@508
    goto :goto_15

    #@509
    :cond_24
    move-object/from16 v8, v28

    #@50b
    :cond_25
    move/from16 v4, v27

    #@50d
    goto :goto_14

    #@50e
    :cond_26
    move-object/from16 v8, v28

    #@510
    .line 174
    const-string v2, "_vs"

    #@512
    .line 175
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@515
    move-result-object v6

    #@516
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@519
    move-result v2

    #@51a
    if-eqz v2, :cond_25

    #@51c
    .line 176
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@51f
    invoke-virtual {v10}, Lax/xc/c9;->i()Lax/xc/g9;

    #@522
    move-result-object v2

    #@523
    check-cast v2, Lax/xc/k5;

    #@525
    move-object/from16 v11, v29

    #@527
    invoke-static {v2, v11}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    #@52a
    move-result-object v2

    #@52b
    if-nez v2, :cond_25

    #@52d
    if-eqz v17, :cond_27

    #@52f
    .line 177
    invoke-virtual/range {v17 .. v17}, Lax/xc/j5;->q()J

    #@532
    move-result-wide v6

    #@533
    invoke-virtual {v10}, Lax/xc/j5;->q()J

    #@536
    move-result-wide v11

    #@537
    sub-long/2addr v6, v11

    #@538
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    #@53b
    move-result-wide v6

    #@53c
    cmp-long v2, v6, v4

    #@53e
    if-gtz v2, :cond_27

    #@540
    .line 178
    invoke-virtual/range {v17 .. v17}, Lax/xc/c9;->h()Lax/xc/c9;

    #@543
    move-result-object v2

    #@544
    check-cast v2, Lax/xc/j5;

    #@546
    .line 179
    invoke-virtual {v1, v2, v10}, Lax/bd/b9;->I(Lax/xc/j5;Lax/xc/j5;)Z

    #@549
    move-result v4

    #@54a
    if-eqz v4, :cond_27

    #@54c
    move/from16 v4, v27

    #@54e
    .line 180
    invoke-virtual {v8, v4, v2}, Lax/xc/t5;->c0(ILax/xc/j5;)V

    #@551
    move v11, v4

    #@552
    goto :goto_13

    #@553
    :cond_27
    move/from16 v4, v27

    #@555
    move v11, v4

    #@556
    move-object/from16 v18, v10

    #@558
    move/from16 v9, v21

    #@55a
    goto :goto_15

    #@55b
    :goto_14
    move v11, v4

    #@55c
    .line 181
    :goto_15
    iget-object v2, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@55e
    check-cast v2, Lax/xc/k5;

    #@560
    invoke-virtual {v2}, Lax/xc/k5;->r()I

    #@563
    move-result v2

    #@564
    if-eqz v2, :cond_2f

    #@566
    .line 182
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@569
    invoke-virtual {v10}, Lax/xc/j5;->l()Ljava/util/List;

    #@56c
    move-result-object v2

    #@56d
    invoke-static {v2}, Lax/bd/e9;->p(Ljava/util/List;)Landroid/os/Bundle;

    #@570
    move-result-object v2

    #@571
    const/4 v4, 0x0

    #@572
    .line 183
    :goto_16
    iget-object v5, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@574
    check-cast v5, Lax/xc/k5;

    #@576
    invoke-virtual {v5}, Lax/xc/k5;->r()I

    #@579
    move-result v5

    #@57a
    if-ge v4, v5, :cond_2c

    #@57c
    .line 184
    invoke-virtual {v10, v4}, Lax/xc/j5;->m(I)Lax/xc/n5;

    #@57f
    move-result-object v5

    #@580
    .line 185
    invoke-virtual {v5}, Lax/xc/n5;->r()Ljava/lang/String;

    #@583
    move-result-object v6

    #@584
    move-object/from16 v7, v24

    #@586
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@589
    move-result v6

    #@58a
    if-eqz v6, :cond_2a

    #@58c
    .line 186
    invoke-virtual {v5}, Lax/xc/n5;->A()Ljava/util/List;

    #@58f
    move-result-object v6

    #@590
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    #@593
    move-result v6

    #@594
    if-nez v6, :cond_2a

    #@596
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@598
    .line 187
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@59b
    move-result-object v6

    #@59c
    .line 188
    invoke-virtual {v5}, Lax/xc/n5;->A()Ljava/util/List;

    #@59f
    move-result-object v5

    #@5a0
    .line 189
    invoke-interface {v5}, Ljava/util/List;->size()I

    #@5a3
    move-result v12

    #@5a4
    new-array v12, v12, [Landroid/os/Bundle;

    #@5a6
    const/4 v13, 0x0

    #@5a7
    .line 190
    :goto_17
    invoke-interface {v5}, Ljava/util/List;->size()I

    #@5aa
    move-result v14

    #@5ab
    if-ge v13, v14, :cond_29

    #@5ad
    .line 191
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    #@5b0
    move-result-object v14

    #@5b1
    check-cast v14, Lax/xc/n5;

    #@5b3
    .line 192
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@5b6
    invoke-virtual {v14}, Lax/xc/n5;->A()Ljava/util/List;

    #@5b9
    move-result-object v24

    #@5ba
    invoke-static/range {v24 .. v24}, Lax/bd/e9;->p(Ljava/util/List;)Landroid/os/Bundle;

    #@5bd
    move-result-object v3

    #@5be
    .line 193
    invoke-virtual {v14}, Lax/xc/n5;->A()Ljava/util/List;

    #@5c1
    move-result-object v14

    #@5c2
    invoke-interface {v14}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@5c5
    move-result-object v14

    #@5c6
    :goto_18
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    #@5c9
    move-result v24

    #@5ca
    if-eqz v24, :cond_28

    #@5cc
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@5cf
    move-result-object v24

    #@5d0
    check-cast v24, Lax/xc/n5;

    #@5d2
    move/from16 v25, v4

    #@5d4
    .line 194
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@5d7
    move-result-object v4

    #@5d8
    invoke-virtual/range {v24 .. v24}, Lax/xc/g9;->k()Lax/xc/c9;

    #@5db
    move-result-object v24

    #@5dc
    move-object/from16 v27, v5

    #@5de
    move-object/from16 v5, v24

    #@5e0
    check-cast v5, Lax/xc/m5;

    #@5e2
    invoke-virtual {v1, v4, v5, v3, v6}, Lax/bd/b9;->w(Ljava/lang/String;Lax/xc/m5;Landroid/os/Bundle;Ljava/lang/String;)V

    #@5e5
    move/from16 v4, v25

    #@5e7
    move-object/from16 v5, v27

    #@5e9
    goto :goto_18

    #@5ea
    :cond_28
    move/from16 v25, v4

    #@5ec
    move-object/from16 v27, v5

    #@5ee
    .line 195
    aput-object v3, v12, v13

    #@5f0
    add-int/lit8 v13, v13, 0x1

    #@5f2
    move/from16 v4, v25

    #@5f4
    move-object/from16 v5, v27

    #@5f6
    const/4 v3, -0x1

    #@5f7
    goto :goto_17

    #@5f8
    :cond_29
    move/from16 v25, v4

    #@5fa
    .line 196
    invoke-virtual {v2, v7, v12}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    #@5fd
    goto :goto_19

    #@5fe
    :cond_2a
    move/from16 v25, v4

    #@600
    .line 197
    invoke-virtual {v5}, Lax/xc/n5;->r()Ljava/lang/String;

    #@603
    move-result-object v3

    #@604
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@607
    move-result v3

    #@608
    if-nez v3, :cond_2b

    #@60a
    .line 198
    invoke-virtual {v10}, Lax/xc/j5;->p()Ljava/lang/String;

    #@60d
    move-result-object v3

    #@60e
    .line 199
    invoke-virtual {v5}, Lax/xc/g9;->k()Lax/xc/c9;

    #@611
    move-result-object v4

    #@612
    check-cast v4, Lax/xc/m5;

    #@614
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@616
    .line 200
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@619
    move-result-object v5

    #@61a
    .line 201
    invoke-virtual {v1, v3, v4, v2, v5}, Lax/bd/b9;->w(Ljava/lang/String;Lax/xc/m5;Landroid/os/Bundle;Ljava/lang/String;)V

    #@61d
    :cond_2b
    :goto_19
    add-int/lit8 v4, v25, 0x1

    #@61f
    move-object/from16 v24, v7

    #@621
    const/4 v3, -0x1

    #@622
    goto/16 :goto_16

    #@624
    :cond_2c
    move-object/from16 v7, v24

    #@626
    .line 202
    invoke-virtual {v10}, Lax/xc/c9;->g()V

    #@629
    iget-object v3, v10, Lax/xc/c9;->X:Lax/xc/g9;

    #@62b
    .line 203
    check-cast v3, Lax/xc/k5;

    #@62d
    invoke-virtual {v3}, Lax/xc/k5;->E()V

    #@630
    .line 204
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@633
    move-result-object v3

    #@634
    new-instance v4, Ljava/util/ArrayList;

    #@636
    .line 205
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    #@639
    .line 206
    invoke-virtual {v2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    #@63c
    move-result-object v5

    #@63d
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    #@640
    move-result-object v5

    #@641
    :cond_2d
    :goto_1a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    #@644
    move-result v6

    #@645
    if-eqz v6, :cond_2e

    #@647
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@64a
    move-result-object v6

    #@64b
    check-cast v6, Ljava/lang/String;

    #@64d
    .line 207
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@650
    move-result-object v12

    #@651
    invoke-virtual {v12, v6}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@654
    .line 208
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    #@657
    move-result-object v6

    #@658
    if-eqz v6, :cond_2d

    #@65a
    .line 209
    invoke-virtual {v3, v12, v6}, Lax/bd/e9;->D(Lax/xc/m5;Ljava/lang/Object;)V

    #@65d
    .line 210
    invoke-virtual {v12}, Lax/xc/c9;->i()Lax/xc/g9;

    #@660
    move-result-object v6

    #@661
    check-cast v6, Lax/xc/n5;

    #@663
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@666
    goto :goto_1a

    #@667
    .line 211
    :cond_2e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    #@66a
    move-result v2

    #@66b
    const/4 v3, 0x0

    #@66c
    :goto_1b
    if-ge v3, v2, :cond_30

    #@66e
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    #@671
    move-result-object v5

    #@672
    add-int/lit8 v3, v3, 0x1

    #@674
    check-cast v5, Lax/xc/n5;

    #@676
    .line 212
    invoke-virtual {v10, v5}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@679
    goto :goto_1b

    #@67a
    :cond_2f
    move-object/from16 v7, v24

    #@67c
    :cond_30
    iget-object v2, v15, Lax/bd/y8;->c:Ljava/util/ArrayList;

    #@67e
    .line 213
    invoke-virtual {v10}, Lax/xc/c9;->i()Lax/xc/g9;

    #@681
    move-result-object v3

    #@682
    check-cast v3, Lax/xc/k5;

    #@684
    move/from16 v4, v26

    #@686
    invoke-virtual {v2, v4, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    #@689
    .line 214
    invoke-virtual {v8, v10}, Lax/xc/t5;->d0(Lax/xc/j5;)V

    #@68c
    add-int/lit8 v13, v21, 0x1

    #@68e
    goto/16 :goto_2

    #@690
    :goto_1c
    add-int/lit8 v12, v4, 0x1

    #@692
    move-object v4, v7

    #@693
    move-object/from16 v7, v23

    #@695
    move-object/from16 v2, v30

    #@697
    move-object/from16 v3, v31

    #@699
    const-wide/16 v5, 0x1

    #@69b
    goto/16 :goto_0

    #@69d
    :cond_31
    move-object v11, v5

    #@69e
    const/16 v25, 0x1

    #@6a0
    const-wide/16 v2, 0x0

    #@6a2
    move-wide v9, v2

    #@6a3
    move/from16 v4, v21

    #@6a5
    const/4 v0, 0x0

    #@6a6
    :goto_1d
    if-ge v0, v4, :cond_35

    #@6a8
    .line 215
    iget-object v5, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@6aa
    check-cast v5, Lax/xc/u5;

    #@6ac
    invoke-virtual {v5, v0}, Lax/xc/u5;->U1(I)Lax/xc/k5;

    #@6af
    move-result-object v5

    #@6b0
    .line 216
    invoke-virtual {v5}, Lax/xc/k5;->t()Ljava/lang/String;

    #@6b3
    move-result-object v12

    #@6b4
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@6b7
    move-result v12

    #@6b8
    if-eqz v12, :cond_32

    #@6ba
    .line 217
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@6bd
    invoke-static {v5, v6}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    #@6c0
    move-result-object v12

    #@6c1
    if-eqz v12, :cond_32

    #@6c3
    .line 218
    invoke-virtual {v8, v0}, Lax/xc/t5;->e0(I)V

    #@6c6
    add-int/lit8 v4, v4, -0x1

    #@6c8
    add-int/lit8 v0, v0, -0x1

    #@6ca
    goto :goto_1f

    #@6cb
    .line 219
    :cond_32
    invoke-virtual {v1}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@6ce
    invoke-static {v5, v11}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    #@6d1
    move-result-object v5

    #@6d2
    if-eqz v5, :cond_34

    #@6d4
    invoke-virtual {v5}, Lax/xc/n5;->u()Z

    #@6d7
    move-result v12

    #@6d8
    if-eqz v12, :cond_33

    #@6da
    invoke-virtual {v5}, Lax/xc/n5;->v()J

    #@6dd
    move-result-wide v17

    #@6de
    .line 220
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@6e1
    move-result-object v5

    #@6e2
    goto :goto_1e

    #@6e3
    :cond_33
    const/4 v5, 0x0

    #@6e4
    :goto_1e
    if-eqz v5, :cond_34

    #@6e6
    .line 221
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    #@6e9
    move-result-wide v17

    #@6ea
    cmp-long v12, v17, v2

    #@6ec
    if-lez v12, :cond_34

    #@6ee
    .line 222
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    #@6f1
    move-result-wide v17

    #@6f2
    add-long v9, v9, v17

    #@6f4
    :cond_34
    :goto_1f
    add-int/lit8 v0, v0, 0x1

    #@6f6
    goto :goto_1d

    #@6f7
    :cond_35
    const/4 v4, 0x0

    #@6f8
    .line 223
    invoke-virtual {v1, v8, v9, v10, v4}, Lax/bd/b9;->H(Lax/xc/t5;JZ)V

    #@6fb
    .line 224
    invoke-virtual {v8}, Lax/xc/t5;->Z()Ljava/util/List;

    #@6fe
    move-result-object v0

    #@6ff
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@702
    move-result-object v0

    #@703
    :cond_36
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    #@706
    move-result v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    #@707
    const-string v5, "_se"

    #@709
    if-eqz v4, :cond_37

    #@70b
    :try_start_8
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@70e
    move-result-object v4

    #@70f
    check-cast v4, Lax/xc/k5;

    #@711
    const-string v6, "_s"

    #@713
    .line 225
    invoke-virtual {v4}, Lax/xc/k5;->t()Ljava/lang/String;

    #@716
    move-result-object v4

    #@717
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@71a
    move-result v4

    #@71b
    if-eqz v4, :cond_36

    #@71d
    .line 226
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@720
    move-result-object v0

    #@721
    .line 227
    invoke-virtual {v8}, Lax/xc/t5;->s()Ljava/lang/String;

    #@724
    move-result-object v4

    #@725
    .line 228
    invoke-virtual {v0, v4, v5}, Lax/bd/v;->c0(Ljava/lang/String;Ljava/lang/String;)V

    #@728
    :cond_37
    const-string v0, "_sid"

    #@72a
    .line 229
    invoke-static {v8, v0}, Lax/bd/e9;->R(Lax/xc/t5;Ljava/lang/String;)I

    #@72d
    move-result v0

    #@72e
    if-ltz v0, :cond_38

    #@730
    const/4 v4, 0x1

    #@731
    .line 230
    invoke-virtual {v1, v8, v9, v10, v4}, Lax/bd/b9;->H(Lax/xc/t5;JZ)V

    #@734
    goto :goto_20

    #@735
    .line 231
    :cond_38
    invoke-static {v8, v5}, Lax/bd/e9;->R(Lax/xc/t5;Ljava/lang/String;)I

    #@738
    move-result v0

    #@739
    if-ltz v0, :cond_39

    #@73b
    .line 232
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@73e
    iget-object v4, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@740
    .line 233
    check-cast v4, Lax/xc/u5;

    #@742
    invoke-virtual {v4, v0}, Lax/xc/u5;->f0(I)V

    #@745
    .line 234
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@748
    move-result-object v0

    #@749
    .line 235
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    #@74b
    .line 236
    const-string v4, "Session engagement user property is in the bundle without session ID. appId"

    #@74d
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@74f
    .line 237
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@752
    move-result-object v5

    #@753
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@756
    move-result-object v5

    #@757
    .line 238
    invoke-virtual {v0, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@75a
    .line 239
    :cond_39
    :goto_20
    iget-object v0, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@75c
    .line 240
    invoke-virtual {v0}, Lax/xc/u5;->q()Ljava/lang/String;

    #@75f
    move-result-object v0

    #@760
    .line 241
    invoke-virtual {v1}, Lax/bd/b9;->c()Lax/bd/z2;

    #@763
    move-result-object v4

    #@764
    invoke-virtual {v4}, Lax/bd/z2;->i()V

    #@767
    .line 242
    invoke-virtual {v1}, Lax/bd/b9;->l0()V

    #@76a
    .line 243
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@76d
    move-result-object v4

    #@76e
    invoke-virtual {v4, v0}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    #@771
    move-result-object v4

    #@772
    if-nez v4, :cond_3a

    #@774
    .line 244
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@777
    move-result-object v4

    #@778
    .line 245
    iget-object v4, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    #@77a
    .line 246
    invoke-static {v0}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@77d
    move-result-object v0

    #@77e
    const-string v5, "Cannot fix consent fields without appInfo. appId"

    #@780
    .line 247
    invoke-virtual {v4, v0, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@783
    goto :goto_21

    #@784
    .line 248
    :cond_3a
    invoke-virtual {v1, v4, v8}, Lax/bd/b9;->m(Lax/bd/d2;Lax/xc/t5;)V

    #@787
    .line 249
    :goto_21
    iget-object v0, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@789
    .line 250
    invoke-virtual {v0}, Lax/xc/u5;->q()Ljava/lang/String;

    #@78c
    move-result-object v0

    #@78d
    .line 251
    invoke-virtual {v1}, Lax/bd/b9;->c()Lax/bd/z2;

    #@790
    move-result-object v4

    #@791
    invoke-virtual {v4}, Lax/bd/z2;->i()V

    #@794
    .line 252
    invoke-virtual {v1}, Lax/bd/b9;->l0()V

    #@797
    .line 253
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@79a
    move-result-object v4

    #@79b
    invoke-virtual {v4, v0}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    #@79e
    move-result-object v4

    #@79f
    if-nez v4, :cond_3b

    #@7a1
    .line 254
    invoke-virtual {v1}, Lax/bd/b9;->b()Lax/bd/w1;

    #@7a4
    move-result-object v4

    #@7a5
    .line 255
    iget-object v4, v4, Lax/bd/w1;->r0:Lax/bd/u1;

    #@7a7
    .line 256
    const-string v5, "Cannot populate ad_campaign_info without appInfo. appId"

    #@7a9
    invoke-static {v0}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@7ac
    move-result-object v0

    #@7ad
    .line 257
    invoke-virtual {v4, v0, v5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@7b0
    goto :goto_22

    #@7b1
    .line 258
    :cond_3b
    invoke-virtual {v1, v4, v8}, Lax/bd/b9;->n(Lax/bd/d2;Lax/xc/t5;)V

    #@7b4
    .line 259
    :goto_22
    invoke-static {v8}, Lax/bd/b9;->S(Lax/xc/t5;)V

    #@7b7
    .line 260
    invoke-virtual {v8}, Lax/xc/t5;->Q()V

    #@7ba
    .line 261
    sget-object v0, Lax/bd/l4;->c:Lax/bd/l4;

    #@7bc
    iget-object v0, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@7be
    .line 262
    invoke-virtual {v0}, Lax/xc/u5;->q()Ljava/lang/String;

    #@7c1
    move-result-object v0

    #@7c2
    invoke-virtual {v1, v0}, Lax/bd/b9;->a(Ljava/lang/String;)Lax/bd/l4;

    #@7c5
    move-result-object v0

    #@7c6
    iget-object v4, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@7c8
    .line 263
    invoke-virtual {v4}, Lax/xc/u5;->v0()Ljava/lang/String;

    #@7cb
    move-result-object v4

    #@7cc
    const/16 v5, 0x64

    #@7ce
    .line 264
    invoke-static {v5, v4}, Lax/bd/l4;->c(ILjava/lang/String;)Lax/bd/l4;

    #@7d1
    move-result-object v4

    #@7d2
    .line 265
    invoke-virtual {v0, v4}, Lax/bd/l4;->j(Lax/bd/l4;)Lax/bd/l4;

    #@7d5
    move-result-object v0

    #@7d6
    .line 266
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@7d9
    move-result-object v4

    #@7da
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@7dc
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@7df
    move-result-object v5

    #@7e0
    invoke-virtual {v4, v5}, Lax/bd/v;->R(Ljava/lang/String;)Lax/bd/l4;

    #@7e3
    move-result-object v4

    #@7e4
    .line 267
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@7e7
    move-result-object v5

    #@7e8
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@7ea
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@7ed
    move-result-object v6

    #@7ee
    invoke-virtual {v5, v6, v0}, Lax/bd/v;->Q(Ljava/lang/String;Lax/bd/l4;)V

    #@7f1
    .line 268
    sget-object v5, Lax/bd/k4;->Y:Lax/bd/k4;

    #@7f3
    invoke-virtual {v0, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@7f6
    move-result v6

    #@7f7
    if-nez v6, :cond_3c

    #@7f9
    .line 269
    invoke-virtual {v4, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@7fc
    move-result v6

    #@7fd
    if-eqz v6, :cond_3c

    #@7ff
    .line 270
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@802
    move-result-object v4

    #@803
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@805
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@808
    move-result-object v6

    #@809
    invoke-virtual {v4, v6}, Lax/bd/v;->a0(Ljava/lang/String;)V

    #@80c
    goto :goto_23

    #@80d
    .line 271
    :cond_3c
    invoke-virtual {v0, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@810
    move-result v6

    #@811
    if-eqz v6, :cond_3d

    #@813
    .line 272
    invoke-virtual {v4, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@816
    move-result v4

    #@817
    if-nez v4, :cond_3d

    #@819
    .line 273
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@81c
    move-result-object v4

    #@81d
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@81f
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@822
    move-result-object v6

    #@823
    invoke-virtual {v4, v6}, Lax/bd/v;->b0(Ljava/lang/String;)V

    #@826
    .line 274
    :cond_3d
    :goto_23
    sget-object v4, Lax/bd/k4;->X:Lax/bd/k4;

    #@828
    .line 275
    invoke-virtual {v0, v4}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@82b
    move-result v6

    #@82c
    if-nez v6, :cond_3e

    #@82e
    .line 276
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@831
    iget-object v6, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@833
    .line 277
    check-cast v6, Lax/xc/u5;

    #@835
    invoke-virtual {v6}, Lax/xc/u5;->A1()V

    #@838
    .line 278
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@83b
    iget-object v6, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@83d
    .line 279
    check-cast v6, Lax/xc/u5;

    #@83f
    invoke-virtual {v6}, Lax/xc/u5;->C1()V

    #@842
    .line 280
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@845
    iget-object v6, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@847
    .line 281
    check-cast v6, Lax/xc/u5;

    #@849
    invoke-virtual {v6}, Lax/xc/u5;->T0()V

    #@84c
    .line 282
    :cond_3e
    invoke-virtual {v0, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@84f
    move-result v6

    #@850
    if-nez v6, :cond_3f

    #@852
    .line 283
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@855
    iget-object v6, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@857
    .line 284
    check-cast v6, Lax/xc/u5;

    #@859
    invoke-virtual {v6}, Lax/xc/u5;->E1()V

    #@85c
    .line 285
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@85f
    iget-object v6, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@861
    .line 286
    check-cast v6, Lax/xc/u5;

    #@863
    invoke-virtual {v6}, Lax/xc/u5;->a1()V

    #@866
    .line 287
    :cond_3f
    invoke-static {}, Lax/xc/fd;->a()V

    #@869
    .line 288
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    #@86c
    move-result-object v6

    #@86d
    iget-object v9, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@86f
    invoke-virtual {v9}, Lax/xc/u5;->q()Ljava/lang/String;

    #@872
    move-result-object v9

    #@873
    sget-object v10, Lax/bd/a1;->Q0:Lax/bd/z0;

    #@875
    .line 289
    invoke-virtual {v6, v9, v10}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    #@878
    move-result v6

    #@879
    if-eqz v6, :cond_48

    #@87b
    .line 290
    invoke-virtual {v1}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@87e
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@880
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@883
    move-result-object v6

    #@884
    invoke-static {v6}, Lax/bd/j9;->G(Ljava/lang/String;)Z

    #@887
    move-result v6

    #@888
    if-eqz v6, :cond_48

    #@88a
    iget-object v6, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@88c
    .line 291
    invoke-virtual {v6}, Lax/xc/u5;->q()Ljava/lang/String;

    #@88f
    move-result-object v6

    #@890
    invoke-virtual {v1, v6}, Lax/bd/b9;->a(Ljava/lang/String;)Lax/bd/l4;

    #@893
    move-result-object v6

    #@894
    .line 292
    invoke-virtual {v6, v4}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@897
    move-result v4

    #@898
    if-eqz v4, :cond_48

    #@89a
    iget-object v4, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@89c
    .line 293
    invoke-virtual {v4}, Lax/xc/u5;->A0()Z

    #@89f
    move-result v4

    #@8a0
    if-eqz v4, :cond_48

    #@8a2
    const/4 v4, 0x0

    #@8a3
    .line 294
    :goto_24
    invoke-virtual {v8}, Lax/xc/t5;->a0()I

    #@8a6
    move-result v6

    #@8a7
    if-ge v4, v6, :cond_48

    #@8a9
    .line 295
    iget-object v6, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@8ab
    check-cast v6, Lax/xc/u5;

    #@8ad
    invoke-virtual {v6, v4}, Lax/xc/u5;->U1(I)Lax/xc/k5;

    #@8b0
    move-result-object v6

    #@8b1
    .line 296
    invoke-virtual {v6}, Lax/xc/g9;->k()Lax/xc/c9;

    #@8b4
    move-result-object v6

    #@8b5
    check-cast v6, Lax/xc/j5;

    #@8b7
    .line 297
    invoke-virtual {v6}, Lax/xc/j5;->l()Ljava/util/List;

    #@8ba
    move-result-object v9

    #@8bb
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@8be
    move-result-object v9

    #@8bf
    :goto_25
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    #@8c2
    move-result v10

    #@8c3
    if-eqz v10, :cond_47

    #@8c5
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@8c8
    move-result-object v10

    #@8c9
    check-cast v10, Lax/xc/n5;

    #@8cb
    .line 298
    invoke-virtual {v10}, Lax/xc/n5;->r()Ljava/lang/String;

    #@8ce
    move-result-object v10

    #@8cf
    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@8d2
    move-result v10

    #@8d3
    if-eqz v10, :cond_46

    #@8d5
    iget-object v9, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@8d7
    .line 299
    invoke-virtual {v9}, Lax/xc/u5;->H0()I

    #@8da
    move-result v9

    #@8db
    .line 300
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    #@8de
    move-result-object v10

    #@8df
    iget-object v11, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@8e1
    invoke-virtual {v11}, Lax/xc/u5;->q()Ljava/lang/String;

    #@8e4
    move-result-object v11

    #@8e5
    sget-object v12, Lax/bd/a1;->m0:Lax/bd/z0;

    #@8e7
    invoke-virtual {v10, v11, v12}, Lax/bd/l;->q(Ljava/lang/String;Lax/bd/z0;)I

    #@8ea
    move-result v10

    #@8eb
    if-lt v9, v10, :cond_44

    #@8ed
    .line 301
    invoke-virtual {v1}, Lax/bd/b9;->e0()Lax/bd/l;

    #@8f0
    move-result-object v9

    #@8f1
    iget-object v10, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@8f3
    .line 302
    invoke-virtual {v10}, Lax/xc/u5;->q()Ljava/lang/String;

    #@8f6
    move-result-object v10

    #@8f7
    sget-object v11, Lax/bd/a1;->z0:Lax/bd/z0;

    #@8f9
    invoke-virtual {v9, v10, v11}, Lax/bd/l;->q(Ljava/lang/String;Lax/bd/z0;)I

    #@8fc
    move-result v9
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    #@8fd
    iget-object v10, v1, Lax/bd/b9;->z0:Ljava/util/LinkedList;

    #@8ff
    const-string v11, "Generated trigger URI. appId, uri"

    #@901
    const-string v12, "_tr"

    #@903
    const-string v13, "_tu"

    #@905
    if-lez v9, :cond_42

    #@907
    .line 303
    :try_start_9
    invoke-virtual {v1}, Lax/bd/b9;->g0()Lax/bd/v;

    #@90a
    move-result-object v26

    #@90b
    .line 304
    invoke-virtual {v1}, Lax/bd/b9;->e()J

    #@90e
    move-result-wide v27

    #@90f
    move-wide/from16 v17, v2

    #@911
    iget-object v2, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@913
    .line 305
    invoke-virtual {v2}, Lax/xc/u5;->q()Ljava/lang/String;

    #@916
    move-result-object v29

    #@917
    const/16 v32, 0x0

    #@919
    const/16 v33, 0x1

    #@91b
    const/16 v30, 0x0

    #@91d
    const/16 v31, 0x0

    #@91f
    .line 306
    invoke-virtual/range {v26 .. v33}, Lax/bd/v;->o0(JLjava/lang/String;ZZZZ)Lax/bd/r;

    #@922
    move-result-object v2

    #@923
    iget-wide v2, v2, Lax/bd/r;->g:J

    #@925
    move-wide/from16 v21, v2

    #@927
    int-to-long v1, v9

    #@928
    cmp-long v3, v21, v1

    #@92a
    if-lez v3, :cond_40

    #@92c
    .line 307
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@92f
    move-result-object v1

    #@930
    const-string v2, "_tnr"

    #@932
    .line 308
    invoke-virtual {v1, v2}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@935
    const-wide/16 v2, 0x1

    #@937
    .line 309
    invoke-virtual {v1, v2, v3}, Lax/xc/m5;->n(J)V

    #@93a
    .line 310
    invoke-virtual {v1}, Lax/xc/c9;->i()Lax/xc/g9;

    #@93d
    move-result-object v1

    #@93e
    check-cast v1, Lax/xc/n5;

    #@940
    .line 311
    invoke-virtual {v6, v1}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@943
    goto/16 :goto_28

    #@945
    .line 312
    :cond_40
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->e0()Lax/bd/l;

    #@948
    move-result-object v1

    #@949
    iget-object v2, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@94b
    invoke-virtual {v2}, Lax/xc/u5;->q()Ljava/lang/String;

    #@94e
    move-result-object v2

    #@94f
    sget-object v3, Lax/bd/a1;->S0:Lax/bd/z0;

    #@951
    .line 313
    invoke-virtual {v1, v2, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    #@954
    move-result v1

    #@955
    if-eqz v1, :cond_41

    #@957
    .line 314
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@95a
    move-result-object v1

    #@95b
    invoke-virtual {v1}, Lax/bd/j9;->c0()Ljava/lang/String;

    #@95e
    move-result-object v1

    #@95f
    .line 315
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@962
    move-result-object v2

    #@963
    .line 316
    invoke-virtual {v2, v13}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@966
    .line 317
    invoke-virtual {v2, v1}, Lax/xc/m5;->m(Ljava/lang/String;)V

    #@969
    .line 318
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@96c
    move-result-object v2

    #@96d
    check-cast v2, Lax/xc/n5;

    #@96f
    .line 319
    invoke-virtual {v6, v2}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@972
    goto :goto_26

    #@973
    :cond_41
    const/4 v1, 0x0

    #@974
    .line 320
    :goto_26
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@977
    move-result-object v2

    #@978
    .line 321
    invoke-virtual {v2, v12}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@97b
    const-wide/16 v12, 0x1

    #@97d
    .line 322
    invoke-virtual {v2, v12, v13}, Lax/xc/m5;->n(J)V

    #@980
    .line 323
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@983
    move-result-object v2

    #@984
    check-cast v2, Lax/xc/n5;

    #@986
    .line 324
    invoke-virtual {v6, v2}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@989
    .line 325
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@98c
    move-result-object v2

    #@98d
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@98f
    .line 326
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@992
    move-result-object v3

    #@993
    invoke-virtual {v2, v3, v8, v6, v1}, Lax/bd/e9;->E(Ljava/lang/String;Lax/xc/t5;Lax/xc/j5;Ljava/lang/String;)Lax/bd/c8;

    #@996
    move-result-object v1

    #@997
    if-eqz v1, :cond_45

    #@999
    .line 327
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->b()Lax/bd/w1;

    #@99c
    move-result-object v2

    #@99d
    .line 328
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    #@99f
    .line 329
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@9a1
    .line 330
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@9a4
    move-result-object v3

    #@9a5
    iget-object v9, v1, Lax/bd/c8;->q:Ljava/lang/String;

    #@9a7
    .line 331
    invoke-virtual {v2, v11, v3, v9}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@9aa
    .line 332
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@9ad
    move-result-object v2

    #@9ae
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@9b0
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@9b3
    move-result-object v3

    #@9b4
    invoke-virtual {v2, v3, v1}, Lax/bd/v;->O(Ljava/lang/String;Lax/bd/c8;)V

    #@9b7
    iget-object v1, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@9b9
    .line 333
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    #@9bc
    move-result-object v1

    #@9bd
    invoke-virtual {v10, v1}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    #@9c0
    move-result v1

    #@9c1
    if-nez v1, :cond_45

    #@9c3
    iget-object v1, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@9c5
    .line 334
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    #@9c8
    move-result-object v1

    #@9c9
    invoke-virtual {v10, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    #@9cc
    goto/16 :goto_28

    #@9ce
    :cond_42
    move-wide/from16 v17, v2

    #@9d0
    .line 335
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->e0()Lax/bd/l;

    #@9d3
    move-result-object v1

    #@9d4
    iget-object v2, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@9d6
    invoke-virtual {v2}, Lax/xc/u5;->q()Ljava/lang/String;

    #@9d9
    move-result-object v2

    #@9da
    sget-object v3, Lax/bd/a1;->S0:Lax/bd/z0;

    #@9dc
    .line 336
    invoke-virtual {v1, v2, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    #@9df
    move-result v1

    #@9e0
    if-eqz v1, :cond_43

    #@9e2
    .line 337
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@9e5
    move-result-object v1

    #@9e6
    invoke-virtual {v1}, Lax/bd/j9;->c0()Ljava/lang/String;

    #@9e9
    move-result-object v1

    #@9ea
    .line 338
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@9ed
    move-result-object v2

    #@9ee
    .line 339
    invoke-virtual {v2, v13}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@9f1
    .line 340
    invoke-virtual {v2, v1}, Lax/xc/m5;->m(Ljava/lang/String;)V

    #@9f4
    .line 341
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@9f7
    move-result-object v2

    #@9f8
    check-cast v2, Lax/xc/n5;

    #@9fa
    .line 342
    invoke-virtual {v6, v2}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@9fd
    goto :goto_27

    #@9fe
    :cond_43
    const/4 v1, 0x0

    #@9ff
    .line 343
    :goto_27
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    #@a02
    move-result-object v2

    #@a03
    .line 344
    invoke-virtual {v2, v12}, Lax/xc/m5;->l(Ljava/lang/String;)V

    #@a06
    const-wide/16 v12, 0x1

    #@a08
    .line 345
    invoke-virtual {v2, v12, v13}, Lax/xc/m5;->n(J)V

    #@a0b
    .line 346
    invoke-virtual {v2}, Lax/xc/c9;->i()Lax/xc/g9;

    #@a0e
    move-result-object v2

    #@a0f
    check-cast v2, Lax/xc/n5;

    #@a11
    .line 347
    invoke-virtual {v6, v2}, Lax/xc/j5;->n(Lax/xc/n5;)V

    #@a14
    .line 348
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@a17
    move-result-object v2

    #@a18
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@a1a
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@a1d
    move-result-object v3

    #@a1e
    invoke-virtual {v2, v3, v8, v6, v1}, Lax/bd/e9;->E(Ljava/lang/String;Lax/xc/t5;Lax/xc/j5;Ljava/lang/String;)Lax/bd/c8;

    #@a21
    move-result-object v1

    #@a22
    if-eqz v1, :cond_45

    #@a24
    .line 349
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->b()Lax/bd/w1;

    #@a27
    move-result-object v2

    #@a28
    .line 350
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    #@a2a
    .line 351
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@a2c
    .line 352
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@a2f
    move-result-object v3

    #@a30
    iget-object v9, v1, Lax/bd/c8;->q:Ljava/lang/String;

    #@a32
    .line 353
    invoke-virtual {v2, v11, v3, v9}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@a35
    .line 354
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@a38
    move-result-object v2

    #@a39
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@a3b
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@a3e
    move-result-object v3

    #@a3f
    invoke-virtual {v2, v3, v1}, Lax/bd/v;->O(Ljava/lang/String;Lax/bd/c8;)V

    #@a42
    iget-object v1, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@a44
    .line 355
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    #@a47
    move-result-object v1

    #@a48
    invoke-virtual {v10, v1}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    #@a4b
    move-result v1

    #@a4c
    if-nez v1, :cond_45

    #@a4e
    iget-object v1, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@a50
    .line 356
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    #@a53
    move-result-object v1

    #@a54
    invoke-virtual {v10, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    #@a57
    goto :goto_28

    #@a58
    :cond_44
    move-wide/from16 v17, v2

    #@a5a
    .line 357
    :cond_45
    :goto_28
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@a5d
    move-result-object v1

    #@a5e
    check-cast v1, Lax/xc/k5;

    #@a60
    invoke-virtual {v8, v4, v1}, Lax/xc/t5;->b0(ILax/xc/k5;)V

    #@a63
    goto :goto_29

    #@a64
    :cond_46
    move-object/from16 v1, p0

    #@a66
    goto/16 :goto_25

    #@a68
    :cond_47
    move-wide/from16 v17, v2

    #@a6a
    :goto_29
    add-int/lit8 v4, v4, 0x1

    #@a6c
    move-object/from16 v1, p0

    #@a6e
    move-wide/from16 v2, v17

    #@a70
    goto/16 :goto_24

    #@a72
    :cond_48
    move-wide/from16 v17, v2

    #@a74
    .line 358
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@a77
    iget-object v1, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@a79
    .line 359
    check-cast v1, Lax/xc/u5;

    #@a7b
    invoke-virtual {v1}, Lax/xc/u5;->M1()V

    #@a7e
    .line 360
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->i0()Lax/bd/e;

    #@a81
    move-result-object v26

    #@a82
    .line 361
    invoke-virtual {v8}, Lax/xc/t5;->s()Ljava/lang/String;

    #@a85
    move-result-object v27

    #@a86
    .line 362
    invoke-virtual {v8}, Lax/xc/t5;->Z()Ljava/util/List;

    #@a89
    move-result-object v28

    #@a8a
    .line 363
    iget-object v1, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@a8c
    check-cast v1, Lax/xc/u5;

    #@a8e
    .line 364
    invoke-virtual {v1}, Lax/xc/u5;->V1()Lax/xc/m9;

    #@a91
    move-result-object v1

    #@a92
    .line 365
    invoke-static {v1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    #@a95
    move-result-object v29

    #@a96
    .line 366
    iget-object v1, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@a98
    check-cast v1, Lax/xc/u5;

    #@a9a
    invoke-virtual {v1}, Lax/xc/u5;->b2()J

    #@a9d
    move-result-wide v1

    #@a9e
    .line 367
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@aa1
    move-result-object v30

    #@aa2
    .line 368
    iget-object v1, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@aa4
    check-cast v1, Lax/xc/u5;

    #@aa6
    invoke-virtual {v1}, Lax/xc/u5;->d2()J

    #@aa9
    move-result-wide v1

    #@aaa
    .line 369
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@aad
    move-result-object v31

    #@aae
    .line 370
    invoke-virtual {v0, v5}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    #@ab1
    move-result v0

    #@ab2
    const/16 v25, 0x1

    #@ab4
    xor-int/lit8 v32, v0, 0x1

    #@ab6
    .line 371
    invoke-virtual/range {v26 .. v32}, Lax/bd/e;->m(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Z)Ljava/util/ArrayList;

    #@ab9
    move-result-object v0

    #@aba
    .line 372
    invoke-virtual {v8, v0}, Lax/xc/t5;->N(Ljava/util/ArrayList;)V

    #@abd
    .line 373
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->e0()Lax/bd/l;

    #@ac0
    move-result-object v0

    #@ac1
    iget-object v1, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@ac3
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    #@ac6
    move-result-object v1

    #@ac7
    invoke-virtual {v0, v1}, Lax/bd/l;->k(Ljava/lang/String;)Z

    #@aca
    move-result v0

    #@acb
    if-eqz v0, :cond_61

    #@acd
    new-instance v1, Ljava/util/HashMap;

    #@acf
    .line 374
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    #@ad2
    new-instance v2, Ljava/util/ArrayList;

    #@ad4
    .line 375
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    #@ad7
    .line 376
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@ada
    move-result-object v0

    #@adb
    invoke-virtual {v0}, Lax/bd/j9;->h0()Ljava/security/SecureRandom;

    #@ade
    move-result-object v3

    #@adf
    const/4 v4, 0x0

    #@ae0
    .line 377
    :goto_2a
    invoke-virtual {v8}, Lax/xc/t5;->a0()I

    #@ae3
    move-result v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    #@ae4
    const-string v5, "events"

    #@ae6
    if-ge v4, v0, :cond_5f

    #@ae8
    .line 378
    :try_start_a
    iget-object v0, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@aea
    check-cast v0, Lax/xc/u5;

    #@aec
    invoke-virtual {v0, v4}, Lax/xc/u5;->U1(I)Lax/xc/k5;

    #@aef
    move-result-object v0

    #@af0
    .line 379
    invoke-virtual {v0}, Lax/xc/g9;->k()Lax/xc/c9;

    #@af3
    move-result-object v0

    #@af4
    move-object v6, v0

    #@af5
    check-cast v6, Lax/xc/j5;

    #@af7
    .line 380
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@afa
    move-result-object v0

    #@afb
    const-string v7, "_ep"

    #@afd
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@b00
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    #@b01
    const-string v7, "_efs"

    #@b03
    const-string v9, "_sr"

    #@b05
    if-eqz v0, :cond_4e

    #@b07
    .line 381
    :try_start_b
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@b0a
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@b0d
    move-result-object v0

    #@b0e
    check-cast v0, Lax/xc/k5;

    #@b10
    const-string v10, "_en"

    #@b12
    invoke-static {v0, v10}, Lax/bd/e9;->r(Lax/xc/k5;Ljava/lang/String;)Ljava/io/Serializable;

    #@b15
    move-result-object v0

    #@b16
    check-cast v0, Ljava/lang/String;

    #@b18
    .line 382
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@b1b
    move-result-object v10

    #@b1c
    check-cast v10, Lax/bd/d0;

    #@b1e
    if-nez v10, :cond_49

    #@b20
    .line 383
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@b23
    move-result-object v10

    #@b24
    iget-object v11, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@b26
    .line 384
    invoke-virtual {v11}, Lax/xc/u5;->q()Ljava/lang/String;

    #@b29
    move-result-object v11

    #@b2a
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    #@b2d
    .line 385
    invoke-virtual {v10, v5, v11, v0}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    #@b30
    move-result-object v10

    #@b31
    if-eqz v10, :cond_49

    #@b33
    .line 386
    invoke-virtual {v1, v0, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@b36
    :cond_49
    if-eqz v10, :cond_4d

    #@b38
    iget-object v0, v10, Lax/bd/d0;->i:Ljava/lang/Long;

    #@b3a
    if-nez v0, :cond_4d

    #@b3c
    iget-object v0, v10, Lax/bd/d0;->j:Ljava/lang/Long;

    #@b3e
    if-eqz v0, :cond_4a

    #@b40
    .line 387
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    #@b43
    move-result-wide v11

    #@b44
    const-wide/16 v19, 0x1

    #@b46
    cmp-long v5, v11, v19

    #@b48
    if-lez v5, :cond_4b

    #@b4a
    .line 388
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@b4d
    .line 389
    invoke-static {v6, v9, v0}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    #@b50
    goto :goto_2b

    #@b51
    :cond_4a
    const-wide/16 v19, 0x1

    #@b53
    :cond_4b
    :goto_2b
    iget-object v0, v10, Lax/bd/d0;->k:Ljava/lang/Boolean;

    #@b55
    if-eqz v0, :cond_4c

    #@b57
    .line 390
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    #@b5a
    move-result v0

    #@b5b
    if-eqz v0, :cond_4c

    #@b5d
    .line 391
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@b60
    move-object/from16 v10, v23

    #@b62
    .line 392
    invoke-static {v6, v7, v10}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    #@b65
    goto :goto_2c

    #@b66
    :cond_4c
    move-object/from16 v10, v23

    #@b68
    .line 393
    :goto_2c
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@b6b
    move-result-object v0

    #@b6c
    check-cast v0, Lax/xc/k5;

    #@b6e
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@b71
    goto :goto_2d

    #@b72
    :cond_4d
    move-object/from16 v10, v23

    #@b74
    const-wide/16 v19, 0x1

    #@b76
    .line 394
    :goto_2d
    invoke-virtual {v8, v4, v6}, Lax/xc/t5;->c0(ILax/xc/j5;)V

    #@b79
    :goto_2e
    move-object/from16 v23, v10

    #@b7b
    const/4 v7, 0x0

    #@b7c
    goto/16 :goto_38

    #@b7e
    :cond_4e
    move-object/from16 v10, v23

    #@b80
    const-wide/16 v19, 0x1

    #@b82
    .line 395
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@b85
    move-result-object v11

    #@b86
    iget-object v0, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@b88
    .line 396
    invoke-virtual {v0}, Lax/xc/u5;->q()Ljava/lang/String;

    #@b8b
    move-result-object v12

    #@b8c
    const-string v0, "measurement.account.time_zone_offset_minutes"

    #@b8e
    .line 397
    invoke-virtual {v11, v12, v0}, Lax/bd/u2;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    #@b91
    move-result-object v0

    #@b92
    .line 398
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    #@b95
    move-result v13
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    #@b96
    if-nez v13, :cond_4f

    #@b98
    .line 399
    :try_start_c
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    #@b9b
    move-result-wide v11
    :try_end_c
    .catch Ljava/lang/NumberFormatException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    #@b9c
    goto :goto_2f

    #@b9d
    :catch_0
    move-exception v0

    #@b9e
    .line 400
    :try_start_d
    iget-object v11, v11, Lax/bd/f4;->q:Ljava/lang/Object;

    #@ba0
    check-cast v11, Lax/bd/d3;

    #@ba2
    .line 401
    invoke-virtual {v11}, Lax/bd/d3;->b()Lax/bd/w1;

    #@ba5
    move-result-object v11

    #@ba6
    .line 402
    iget-object v11, v11, Lax/bd/w1;->r0:Lax/bd/u1;

    #@ba8
    .line 403
    invoke-static {v12}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@bab
    move-result-object v12

    #@bac
    const-string v13, "Unable to parse timezone offset. appId"

    #@bae
    .line 404
    invoke-virtual {v11, v13, v12, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@bb1
    :cond_4f
    move-wide/from16 v11, v17

    #@bb3
    .line 405
    :goto_2f
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@bb6
    invoke-virtual {v6}, Lax/xc/j5;->q()J

    #@bb9
    move-result-wide v21

    #@bba
    const-wide/32 v23, 0xea60

    #@bbd
    mul-long v11, v11, v23

    #@bbf
    add-long v21, v11, v21

    #@bc1
    const-wide/32 v23, 0x5265c00

    #@bc4
    .line 406
    div-long v21, v21, v23

    #@bc6
    .line 407
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@bc9
    move-result-object v0

    #@bca
    check-cast v0, Lax/xc/k5;

    #@bcc
    const-string v13, "_dbg"

    #@bce
    .line 408
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    #@bd1
    move-result v26

    #@bd2
    if-nez v26, :cond_52

    #@bd4
    .line 409
    invoke-virtual {v0}, Lax/xc/k5;->q()Ljava/util/List;

    #@bd7
    move-result-object v0

    #@bd8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@bdb
    move-result-object v0

    #@bdc
    :goto_30
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    #@bdf
    move-result v26

    #@be0
    if-eqz v26, :cond_52

    #@be2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@be5
    move-result-object v26

    #@be6
    check-cast v26, Lax/xc/n5;

    #@be8
    move-wide/from16 v27, v11

    #@bea
    .line 410
    invoke-virtual/range {v26 .. v26}, Lax/xc/n5;->r()Ljava/lang/String;

    #@bed
    move-result-object v11

    #@bee
    invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    #@bf1
    move-result v11

    #@bf2
    if-eqz v11, :cond_51

    #@bf4
    .line 411
    invoke-virtual/range {v26 .. v26}, Lax/xc/n5;->v()J

    #@bf7
    move-result-wide v11

    #@bf8
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@bfb
    move-result-object v0

    #@bfc
    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    #@bff
    move-result v0

    #@c00
    if-nez v0, :cond_50

    #@c02
    goto :goto_31

    #@c03
    :cond_50
    const/4 v0, 0x1

    #@c04
    goto :goto_32

    #@c05
    :cond_51
    move-wide/from16 v11, v27

    #@c07
    goto :goto_30

    #@c08
    :cond_52
    move-wide/from16 v27, v11

    #@c0a
    .line 412
    :goto_31
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@c0d
    move-result-object v0

    #@c0e
    iget-object v11, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@c10
    .line 413
    invoke-virtual {v11}, Lax/xc/u5;->q()Ljava/lang/String;

    #@c13
    move-result-object v11

    #@c14
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@c17
    move-result-object v12

    #@c18
    invoke-virtual {v0, v11, v12}, Lax/bd/u2;->z(Ljava/lang/String;Ljava/lang/String;)I

    #@c1b
    move-result v0

    #@c1c
    :goto_32
    if-gtz v0, :cond_53

    #@c1e
    .line 414
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->b()Lax/bd/w1;

    #@c21
    move-result-object v5

    #@c22
    .line 415
    iget-object v5, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    #@c24
    .line 416
    const-string v7, "Sample rate must be positive. event, rate"

    #@c26
    .line 417
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@c29
    move-result-object v9

    #@c2a
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@c2d
    move-result-object v0

    #@c2e
    invoke-virtual {v5, v7, v9, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@c31
    .line 418
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@c34
    move-result-object v0

    #@c35
    check-cast v0, Lax/xc/k5;

    #@c37
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@c3a
    .line 419
    invoke-virtual {v8, v4, v6}, Lax/xc/t5;->c0(ILax/xc/j5;)V

    #@c3d
    goto/16 :goto_2e

    #@c3f
    .line 420
    :cond_53
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@c42
    move-result-object v11

    #@c43
    invoke-virtual {v1, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@c46
    move-result-object v11

    #@c47
    check-cast v11, Lax/bd/d0;

    #@c49
    if-nez v11, :cond_54

    #@c4b
    .line 421
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@c4e
    move-result-object v11

    #@c4f
    iget-object v12, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@c51
    invoke-virtual {v12}, Lax/xc/u5;->q()Ljava/lang/String;

    #@c54
    move-result-object v12

    #@c55
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@c58
    move-result-object v13

    #@c59
    .line 422
    invoke-virtual {v11, v5, v12, v13}, Lax/bd/v;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lax/bd/d0;

    #@c5c
    move-result-object v11

    #@c5d
    if-nez v11, :cond_54

    #@c5f
    .line 423
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->b()Lax/bd/w1;

    #@c62
    move-result-object v5

    #@c63
    .line 424
    iget-object v5, v5, Lax/bd/w1;->r0:Lax/bd/u1;

    #@c65
    .line 425
    const-string v11, "Event being bundled has no eventAggregate. appId, eventName"

    #@c67
    iget-object v12, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@c69
    .line 426
    invoke-virtual {v12}, Lax/xc/u5;->q()Ljava/lang/String;

    #@c6c
    move-result-object v12

    #@c6d
    .line 427
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@c70
    move-result-object v13

    #@c71
    .line 428
    invoke-virtual {v5, v11, v12, v13}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@c74
    new-instance v29, Lax/bd/d0;

    #@c76
    iget-object v5, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@c78
    .line 429
    invoke-virtual {v5}, Lax/xc/u5;->q()Ljava/lang/String;

    #@c7b
    move-result-object v30

    #@c7c
    .line 430
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@c7f
    move-result-object v31

    #@c80
    .line 431
    invoke-virtual {v6}, Lax/xc/j5;->q()J

    #@c83
    move-result-wide v38

    #@c84
    const/16 v44, 0x0

    #@c86
    const/16 v45, 0x0

    #@c88
    const-wide/16 v32, 0x1

    #@c8a
    const-wide/16 v34, 0x1

    #@c8c
    const-wide/16 v36, 0x1

    #@c8e
    const-wide/16 v40, 0x0

    #@c90
    const/16 v42, 0x0

    #@c92
    const/16 v43, 0x0

    #@c94
    invoke-direct/range {v29 .. v45}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    #@c97
    move-object/from16 v11, v29

    #@c99
    .line 432
    :cond_54
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@c9c
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@c9f
    move-result-object v5

    #@ca0
    check-cast v5, Lax/xc/k5;

    #@ca2
    const-string v12, "_eid"

    #@ca4
    invoke-static {v5, v12}, Lax/bd/e9;->r(Lax/xc/k5;Ljava/lang/String;)Ljava/io/Serializable;

    #@ca7
    move-result-object v5

    #@ca8
    check-cast v5, Ljava/lang/Long;

    #@caa
    if-eqz v5, :cond_55

    #@cac
    const/16 v25, 0x1

    #@cae
    :goto_33
    const/4 v12, 0x1

    #@caf
    goto :goto_34

    #@cb0
    :cond_55
    const/16 v25, 0x0

    #@cb2
    goto :goto_33

    #@cb3
    :goto_34
    if-ne v0, v12, :cond_58

    #@cb5
    .line 433
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@cb8
    move-result-object v0

    #@cb9
    check-cast v0, Lax/xc/k5;

    #@cbb
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@cbe
    if-eqz v25, :cond_57

    #@cc0
    .line 434
    iget-object v0, v11, Lax/bd/d0;->i:Ljava/lang/Long;

    #@cc2
    if-nez v0, :cond_56

    #@cc4
    iget-object v0, v11, Lax/bd/d0;->j:Ljava/lang/Long;

    #@cc6
    if-nez v0, :cond_56

    #@cc8
    iget-object v0, v11, Lax/bd/d0;->k:Ljava/lang/Boolean;

    #@cca
    if-eqz v0, :cond_57

    #@ccc
    :cond_56
    const/4 v5, 0x0

    #@ccd
    .line 435
    invoke-virtual {v11, v5, v5, v5}, Lax/bd/d0;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lax/bd/d0;

    #@cd0
    move-result-object v0

    #@cd1
    .line 436
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@cd4
    move-result-object v5

    #@cd5
    invoke-virtual {v1, v5, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@cd8
    .line 437
    :cond_57
    invoke-virtual {v8, v4, v6}, Lax/xc/t5;->c0(ILax/xc/j5;)V

    #@cdb
    goto/16 :goto_2e

    #@cdd
    .line 438
    :cond_58
    invoke-virtual {v3, v0}, Ljava/util/Random;->nextInt(I)I

    #@ce0
    move-result v13

    #@ce1
    if-nez v13, :cond_5b

    #@ce3
    .line 439
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@ce6
    int-to-long v12, v0

    #@ce7
    .line 440
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@cea
    move-result-object v0

    #@ceb
    invoke-static {v6, v9, v0}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    #@cee
    .line 441
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@cf1
    move-result-object v5

    #@cf2
    check-cast v5, Lax/xc/k5;

    #@cf4
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@cf7
    if-eqz v25, :cond_59

    #@cf9
    const/4 v5, 0x0

    #@cfa
    .line 442
    invoke-virtual {v11, v5, v0, v5}, Lax/bd/d0;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lax/bd/d0;

    #@cfd
    move-result-object v11

    #@cfe
    .line 443
    :cond_59
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@d01
    move-result-object v0

    #@d02
    .line 444
    invoke-virtual {v6}, Lax/xc/j5;->q()J

    #@d05
    move-result-wide v38

    #@d06
    .line 445
    new-instance v27, Lax/bd/d0;

    #@d08
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@d0b
    move-result-object v40

    #@d0c
    iget-object v5, v11, Lax/bd/d0;->i:Ljava/lang/Long;

    #@d0e
    iget-object v7, v11, Lax/bd/d0;->j:Ljava/lang/Long;

    #@d10
    iget-object v9, v11, Lax/bd/d0;->k:Ljava/lang/Boolean;

    #@d12
    iget-object v12, v11, Lax/bd/d0;->a:Ljava/lang/String;

    #@d14
    iget-object v13, v11, Lax/bd/d0;->b:Ljava/lang/String;

    #@d16
    move-object/from16 v28, v12

    #@d18
    move-object/from16 v29, v13

    #@d1a
    iget-wide v12, v11, Lax/bd/d0;->c:J

    #@d1c
    move-wide/from16 v30, v12

    #@d1e
    iget-wide v12, v11, Lax/bd/d0;->d:J

    #@d20
    move-wide/from16 v32, v12

    #@d22
    iget-wide v12, v11, Lax/bd/d0;->e:J

    #@d24
    move-wide/from16 v34, v12

    #@d26
    iget-wide v11, v11, Lax/bd/d0;->f:J

    #@d28
    move-object/from16 v41, v5

    #@d2a
    move-object/from16 v42, v7

    #@d2c
    move-object/from16 v43, v9

    #@d2e
    move-wide/from16 v36, v11

    #@d30
    invoke-direct/range {v27 .. v43}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    #@d33
    move-object/from16 v5, v27

    #@d35
    .line 446
    invoke-virtual {v1, v0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@d38
    move-object/from16 v23, v10

    #@d3a
    :cond_5a
    :goto_35
    const/4 v7, 0x0

    #@d3b
    goto/16 :goto_37

    #@d3d
    .line 447
    :cond_5b
    iget-object v12, v11, Lax/bd/d0;->h:Ljava/lang/Long;

    #@d3f
    if-eqz v12, :cond_5c

    #@d41
    .line 448
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    #@d44
    move-result-wide v12

    #@d45
    goto :goto_36

    #@d46
    .line 449
    :cond_5c
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->k0()Lax/bd/j9;

    #@d49
    invoke-virtual {v6}, Lax/xc/j5;->r()J

    #@d4c
    move-result-wide v12

    #@d4d
    add-long v12, v27, v12

    #@d4f
    .line 450
    div-long v12, v12, v23

    #@d51
    :goto_36
    cmp-long v23, v12, v21

    #@d53
    if-eqz v23, :cond_5e

    #@d55
    .line 451
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@d58
    invoke-static {v6, v7, v10}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    #@d5b
    .line 452
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    #@d5e
    int-to-long v12, v0

    #@d5f
    .line 453
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@d62
    move-result-object v0

    #@d63
    invoke-static {v6, v9, v0}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    #@d66
    .line 454
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    #@d69
    move-result-object v5

    #@d6a
    check-cast v5, Lax/xc/k5;

    #@d6c
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    #@d6f
    if-eqz v25, :cond_5d

    #@d71
    .line 455
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    #@d73
    const/4 v7, 0x0

    #@d74
    invoke-virtual {v11, v7, v0, v5}, Lax/bd/d0;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lax/bd/d0;

    #@d77
    move-result-object v11

    #@d78
    .line 456
    :cond_5d
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@d7b
    move-result-object v0

    #@d7c
    .line 457
    invoke-virtual {v6}, Lax/xc/j5;->q()J

    #@d7f
    move-result-wide v38

    #@d80
    .line 458
    new-instance v27, Lax/bd/d0;

    #@d82
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@d85
    move-result-object v40

    #@d86
    iget-object v5, v11, Lax/bd/d0;->i:Ljava/lang/Long;

    #@d88
    iget-object v7, v11, Lax/bd/d0;->j:Ljava/lang/Long;

    #@d8a
    iget-object v9, v11, Lax/bd/d0;->k:Ljava/lang/Boolean;

    #@d8c
    iget-object v12, v11, Lax/bd/d0;->a:Ljava/lang/String;

    #@d8e
    iget-object v13, v11, Lax/bd/d0;->b:Ljava/lang/String;

    #@d90
    move-object/from16 v43, v9

    #@d92
    move-object/from16 v23, v10

    #@d94
    iget-wide v9, v11, Lax/bd/d0;->c:J

    #@d96
    move-wide/from16 v30, v9

    #@d98
    iget-wide v9, v11, Lax/bd/d0;->d:J

    #@d9a
    move-wide/from16 v32, v9

    #@d9c
    iget-wide v9, v11, Lax/bd/d0;->e:J

    #@d9e
    move-wide/from16 v34, v9

    #@da0
    iget-wide v9, v11, Lax/bd/d0;->f:J

    #@da2
    move-object/from16 v41, v5

    #@da4
    move-object/from16 v42, v7

    #@da6
    move-wide/from16 v36, v9

    #@da8
    move-object/from16 v28, v12

    #@daa
    move-object/from16 v29, v13

    #@dac
    invoke-direct/range {v27 .. v43}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    #@daf
    move-object/from16 v5, v27

    #@db1
    .line 459
    invoke-virtual {v1, v0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@db4
    goto :goto_35

    #@db5
    :cond_5e
    move-object/from16 v23, v10

    #@db7
    if-eqz v25, :cond_5a

    #@db9
    .line 460
    invoke-virtual {v6}, Lax/xc/j5;->p()Ljava/lang/String;

    #@dbc
    move-result-object v0

    #@dbd
    const/4 v7, 0x0

    #@dbe
    invoke-virtual {v11, v5, v7, v7}, Lax/bd/d0;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lax/bd/d0;

    #@dc1
    move-result-object v5

    #@dc2
    .line 461
    invoke-virtual {v1, v0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@dc5
    .line 462
    :goto_37
    invoke-virtual {v8, v4, v6}, Lax/xc/t5;->c0(ILax/xc/j5;)V

    #@dc8
    :goto_38
    add-int/lit8 v4, v4, 0x1

    #@dca
    goto/16 :goto_2a

    #@dcc
    .line 463
    :cond_5f
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    #@dcf
    move-result v0

    #@dd0
    invoke-virtual {v8}, Lax/xc/t5;->a0()I

    #@dd3
    move-result v3

    #@dd4
    if-ge v0, v3, :cond_60

    #@dd6
    .line 464
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@dd9
    iget-object v0, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@ddb
    .line 465
    check-cast v0, Lax/xc/u5;

    #@ddd
    invoke-virtual {v0}, Lax/xc/u5;->b0()V

    #@de0
    .line 466
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@de3
    iget-object v0, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@de5
    .line 467
    check-cast v0, Lax/xc/u5;

    #@de7
    invoke-virtual {v0, v2}, Lax/xc/u5;->a0(Ljava/lang/Iterable;)V

    #@dea
    .line 468
    :cond_60
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    #@ded
    move-result-object v0

    #@dee
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    #@df1
    move-result-object v0

    #@df2
    :goto_39
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    #@df5
    move-result v1

    #@df6
    if-eqz v1, :cond_61

    #@df8
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@dfb
    move-result-object v1

    #@dfc
    check-cast v1, Ljava/util/Map$Entry;

    #@dfe
    .line 469
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@e01
    move-result-object v2

    #@e02
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    #@e05
    move-result-object v1

    #@e06
    check-cast v1, Lax/bd/d0;

    #@e08
    .line 470
    invoke-virtual {v2, v5, v1}, Lax/bd/v;->J(Ljava/lang/String;Lax/bd/d0;)V

    #@e0b
    goto :goto_39

    #@e0c
    .line 471
    :cond_61
    iget-object v0, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@e0e
    .line 472
    invoke-virtual {v0}, Lax/xc/u5;->q()Ljava/lang/String;

    #@e11
    move-result-object v0

    #@e12
    .line 473
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@e15
    move-result-object v1

    #@e16
    invoke-virtual {v1, v0}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    #@e19
    move-result-object v1

    #@e1a
    if-nez v1, :cond_62

    #@e1c
    .line 474
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->b()Lax/bd/w1;

    #@e1f
    move-result-object v1

    #@e20
    .line 475
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    #@e22
    .line 476
    const-string v2, "Bundling raw events w/o app info. appId"

    #@e24
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@e26
    .line 477
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@e29
    move-result-object v3

    #@e2a
    invoke-static {v3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@e2d
    move-result-object v3

    #@e2e
    .line 478
    invoke-virtual {v1, v3, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@e31
    goto/16 :goto_3e

    #@e33
    .line 479
    :cond_62
    invoke-virtual {v8}, Lax/xc/t5;->a0()I

    #@e36
    move-result v2

    #@e37
    if-lez v2, :cond_67

    #@e39
    .line 480
    iget-object v2, v1, Lax/bd/d2;->a:Lax/bd/d3;

    #@e3b
    .line 481
    iget-object v2, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    #@e3d
    .line 482
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@e40
    .line 483
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    #@e43
    iget-wide v2, v1, Lax/bd/d2;->i:J

    #@e45
    cmp-long v4, v2, v17

    #@e47
    if-eqz v4, :cond_63

    #@e49
    .line 484
    invoke-virtual {v8, v2, v3}, Lax/xc/t5;->l(J)V

    #@e4c
    goto :goto_3a

    #@e4d
    .line 485
    :cond_63
    invoke-virtual {v8}, Lax/xc/t5;->m()V

    #@e50
    .line 486
    :goto_3a
    iget-object v4, v1, Lax/bd/d2;->a:Lax/bd/d3;

    #@e52
    .line 487
    iget-object v4, v4, Lax/bd/d3;->p0:Lax/bd/z2;

    #@e54
    .line 488
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@e57
    .line 489
    invoke-virtual {v4}, Lax/bd/z2;->i()V

    #@e5a
    iget-wide v4, v1, Lax/bd/d2;->h:J

    #@e5c
    cmp-long v6, v4, v17

    #@e5e
    if-nez v6, :cond_64

    #@e60
    goto :goto_3b

    #@e61
    :cond_64
    move-wide v2, v4

    #@e62
    :goto_3b
    cmp-long v4, v2, v17

    #@e64
    if-eqz v4, :cond_65

    #@e66
    .line 490
    invoke-virtual {v8, v2, v3}, Lax/xc/t5;->i0(J)V

    #@e69
    goto :goto_3c

    #@e6a
    .line 491
    :cond_65
    invoke-virtual {v8}, Lax/xc/t5;->j0()V

    #@e6d
    .line 492
    :goto_3c
    invoke-virtual {v8}, Lax/xc/t5;->a0()I

    #@e70
    move-result v2

    #@e71
    int-to-long v2, v2

    #@e72
    invoke-virtual {v1, v2, v3}, Lax/bd/d2;->h(J)V

    #@e75
    .line 493
    iget-object v2, v1, Lax/bd/d2;->a:Lax/bd/d3;

    #@e77
    .line 494
    iget-object v2, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    #@e79
    .line 495
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@e7c
    .line 496
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    #@e7f
    iget-wide v2, v1, Lax/bd/d2;->F:J

    #@e81
    long-to-int v3, v2

    #@e82
    .line 497
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@e85
    iget-object v2, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@e87
    .line 498
    check-cast v2, Lax/xc/u5;

    #@e89
    invoke-virtual {v2, v3}, Lax/xc/u5;->k1(I)V

    #@e8c
    .line 499
    iget-object v2, v1, Lax/bd/d2;->a:Lax/bd/d3;

    #@e8e
    .line 500
    iget-object v2, v2, Lax/bd/d3;->p0:Lax/bd/z2;

    #@e90
    .line 501
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@e93
    .line 502
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    #@e96
    iget-wide v2, v1, Lax/bd/d2;->g:J

    #@e98
    long-to-int v3, v2

    #@e99
    .line 503
    invoke-virtual {v8, v3}, Lax/xc/t5;->B(I)V

    #@e9c
    .line 504
    iget-object v2, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@e9e
    check-cast v2, Lax/xc/u5;

    #@ea0
    invoke-virtual {v2}, Lax/xc/u5;->b2()J

    #@ea3
    move-result-wide v2

    #@ea4
    .line 505
    invoke-virtual {v1, v2, v3}, Lax/bd/d2;->L(J)V

    #@ea7
    .line 506
    iget-object v2, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@ea9
    check-cast v2, Lax/xc/u5;

    #@eab
    invoke-virtual {v2}, Lax/xc/u5;->d2()J

    #@eae
    move-result-wide v2

    #@eaf
    .line 507
    invoke-virtual {v1, v2, v3}, Lax/bd/d2;->M(J)V

    #@eb2
    .line 508
    invoke-virtual {v1}, Lax/bd/d2;->u()Ljava/lang/String;

    #@eb5
    move-result-object v2

    #@eb6
    if-eqz v2, :cond_66

    #@eb8
    .line 509
    invoke-virtual {v8, v2}, Lax/xc/t5;->J(Ljava/lang/String;)V

    #@ebb
    goto :goto_3d

    #@ebc
    .line 510
    :cond_66
    invoke-virtual {v8}, Lax/xc/t5;->K()V

    #@ebf
    .line 511
    :goto_3d
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@ec2
    move-result-object v2

    #@ec3
    const/4 v4, 0x0

    #@ec4
    .line 512
    invoke-virtual {v2, v1, v4}, Lax/bd/v;->n0(Lax/bd/d2;Z)V

    #@ec7
    .line 513
    :cond_67
    :goto_3e
    invoke-virtual {v8}, Lax/xc/t5;->a0()I

    #@eca
    move-result v1

    #@ecb
    if-lez v1, :cond_6b

    #@ecd
    .line 514
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@ed0
    .line 515
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->f0()Lax/bd/u2;

    #@ed3
    move-result-object v1

    #@ed4
    iget-object v2, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@ed6
    invoke-virtual {v2}, Lax/xc/u5;->q()Ljava/lang/String;

    #@ed9
    move-result-object v2

    #@eda
    invoke-virtual {v1, v2}, Lax/bd/u2;->u(Ljava/lang/String;)Lax/xc/f4;

    #@edd
    move-result-object v1

    #@ede
    if-eqz v1, :cond_69

    #@ee0
    invoke-virtual {v1}, Lax/xc/f4;->q()Z

    #@ee3
    move-result v2

    #@ee4
    if-nez v2, :cond_68

    #@ee6
    goto :goto_3f

    #@ee7
    .line 516
    :cond_68
    invoke-virtual {v1}, Lax/xc/f4;->r()J

    #@eea
    move-result-wide v1

    #@eeb
    .line 517
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@eee
    iget-object v3, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@ef0
    .line 518
    check-cast v3, Lax/xc/u5;

    #@ef2
    invoke-virtual {v3, v1, v2}, Lax/xc/u5;->R0(J)V

    #@ef5
    goto :goto_40

    #@ef6
    .line 519
    :cond_69
    :goto_3f
    iget-object v1, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@ef8
    .line 520
    invoke-virtual {v1}, Lax/xc/u5;->F()Ljava/lang/String;

    #@efb
    move-result-object v1

    #@efc
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    #@eff
    move-result v1

    #@f00
    if-eqz v1, :cond_6a

    #@f02
    .line 521
    invoke-virtual {v8}, Lax/xc/c9;->g()V

    #@f05
    iget-object v1, v8, Lax/xc/c9;->X:Lax/xc/g9;

    #@f07
    .line 522
    check-cast v1, Lax/xc/u5;

    #@f09
    const-wide/16 v2, -0x1

    #@f0b
    invoke-virtual {v1, v2, v3}, Lax/xc/u5;->R0(J)V

    #@f0e
    goto :goto_40

    #@f0f
    .line 523
    :cond_6a
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->b()Lax/bd/w1;

    #@f12
    move-result-object v1

    #@f13
    .line 524
    iget-object v1, v1, Lax/bd/w1;->r0:Lax/bd/u1;

    #@f15
    .line 525
    const-string v2, "Did not find measurement config or missing version info. appId"

    #@f17
    iget-object v3, v15, Lax/bd/y8;->a:Lax/xc/u5;

    #@f19
    .line 526
    invoke-virtual {v3}, Lax/xc/u5;->q()Ljava/lang/String;

    #@f1c
    move-result-object v3

    #@f1d
    invoke-static {v3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@f20
    move-result-object v3

    #@f21
    .line 527
    invoke-virtual {v1, v3, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@f24
    .line 528
    :goto_40
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f27
    move-result-object v1

    #@f28
    invoke-virtual {v8}, Lax/xc/c9;->i()Lax/xc/g9;

    #@f2b
    move-result-object v2

    #@f2c
    check-cast v2, Lax/xc/u5;

    #@f2e
    move/from16 v9, v16

    #@f30
    invoke-virtual {v1, v2, v9}, Lax/bd/v;->r0(Lax/xc/u5;Z)V

    #@f33
    .line 529
    :cond_6b
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f36
    move-result-object v1

    #@f37
    iget-object v2, v15, Lax/bd/y8;->b:Ljava/util/ArrayList;

    #@f39
    invoke-virtual {v1, v2}, Lax/bd/v;->y(Ljava/util/List;)V

    #@f3c
    .line 530
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f3f
    move-result-object v1

    #@f40
    invoke-virtual {v1, v0}, Lax/bd/v;->z(Ljava/lang/String;)V

    #@f43
    .line 531
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f46
    move-result-object v0

    #@f47
    invoke-virtual {v0}, Lax/bd/v;->X()V

    #@f4a
    const/4 v9, 0x1

    #@f4b
    goto :goto_42

    #@f4c
    .line 532
    :goto_41
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f4f
    move-result-object v0

    #@f50
    invoke-virtual {v0}, Lax/bd/v;->X()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    #@f53
    const/4 v9, 0x0

    #@f54
    .line 533
    :goto_42
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f57
    move-result-object v0

    #@f58
    invoke-virtual {v0}, Lax/bd/v;->Y()V

    #@f5b
    return v9

    #@f5c
    :goto_43
    invoke-virtual/range {p0 .. p0}, Lax/bd/b9;->g0()Lax/bd/v;

    #@f5f
    move-result-object v1

    #@f60
    invoke-virtual {v1}, Lax/bd/v;->Y()V

    #@f63
    .line 534
    throw v0
.end method

.method public final H(Lax/xc/t5;JZ)V
    .locals 10

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    if-eq v0, p4, :cond_0

    .line 3
    #@3
    .line 4
    const-string v1, "_lte"

    .line 5
    #@5
    .line 6
    :goto_0
    move-object v5, v1

    #@6
    .line 7
    goto :goto_1

    #@7
    .line 8
    :cond_0
    const-string v1, "_se"

    .line 9
    #@9
    .line 10
    goto :goto_0

    #@a
    .line 11
    :goto_1
    iget-object v1, p0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 12
    #@c
    .line 13
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {p1}, Lax/xc/t5;->s()Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v2

    #@13
    .line 20
    invoke-virtual {v1, v2, v5}, Lax/bd/v;->e0(Ljava/lang/String;Ljava/lang/String;)Lax/bd/h9;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v1

    #@17
    .line 24
    if-eqz v1, :cond_1

    .line 25
    #@19
    .line 26
    iget-object v1, v1, Lax/bd/h9;->e:Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    new-instance v2, Lax/bd/h9;

    .line 29
    #@1d
    .line 30
    invoke-virtual {p1}, Lax/xc/t5;->s()Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v3

    #@21
    .line 34
    invoke-virtual {p0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v4

    #@25
    .line 38
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    #@28
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-wide v6

    #@2c
    .line 45
    check-cast v1, Ljava/lang/Long;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    #@31
    .line 50
    move-result-wide v8

    #@32
    .line 51
    add-long/2addr v8, p2

    #@33
    .line 52
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v8

    #@37
    .line 56
    const-string v4, "auto"

    .line 57
    #@39
    .line 58
    invoke-direct/range {v2 .. v8}, Lax/bd/h9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 59
    .line 60
    #@3c
    .line 61
    goto :goto_2

    #@3d
    .line 62
    :cond_1
    new-instance v2, Lax/bd/h9;

    .line 63
    #@3f
    .line 64
    invoke-virtual {p1}, Lax/xc/t5;->s()Ljava/lang/String;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v3

    #@43
    .line 68
    invoke-virtual {p0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v1

    #@47
    .line 72
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-wide v6

    #@4e
    .line 79
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v8

    #@52
    .line 83
    const-string v4, "auto"

    .line 84
    #@54
    .line 85
    invoke-direct/range {v2 .. v8}, Lax/bd/h9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 86
    .line 87
    #@57
    .line 88
    :goto_2
    invoke-static {}, Lax/xc/i6;->B()Lax/xc/h6;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v1

    #@5b
    .line 92
    invoke-virtual {v1}, Lax/xc/c9;->g()V

    .line 93
    .line 94
    #@5e
    .line 95
    iget-object v3, v1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 96
    #@60
    .line 97
    check-cast v3, Lax/xc/i6;

    .line 98
    #@62
    .line 99
    invoke-virtual {v3, v5}, Lax/xc/i6;->D(Ljava/lang/String;)V

    .line 100
    .line 101
    #@65
    .line 102
    invoke-virtual {p0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v3

    #@69
    .line 106
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    #@6c
    .line 109
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-wide v3

    #@70
    .line 113
    invoke-virtual {v1}, Lax/xc/c9;->g()V

    .line 114
    .line 115
    #@73
    .line 116
    iget-object v6, v1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 117
    #@75
    .line 118
    check-cast v6, Lax/xc/i6;

    .line 119
    #@77
    .line 120
    invoke-virtual {v6, v3, v4}, Lax/xc/i6;->C(J)V

    .line 121
    .line 122
    #@7a
    .line 123
    iget-object v3, v2, Lax/bd/h9;->e:Ljava/lang/Object;

    .line 124
    #@7c
    .line 125
    move-object v4, v3

    #@7d
    .line 126
    check-cast v4, Ljava/lang/Long;

    .line 127
    #@7f
    .line 128
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 129
    .line 130
    #@82
    .line 131
    move-result-wide v6

    #@83
    .line 132
    invoke-virtual {v1}, Lax/xc/c9;->g()V

    .line 133
    .line 134
    #@86
    .line 135
    iget-object v4, v1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 136
    #@88
    .line 137
    check-cast v4, Lax/xc/i6;

    .line 138
    #@8a
    .line 139
    invoke-virtual {v4, v6, v7}, Lax/xc/i6;->G(J)V

    .line 140
    .line 141
    #@8d
    .line 142
    invoke-virtual {v1}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 143
    .line 144
    #@90
    .line 145
    move-result-object v1

    #@91
    .line 146
    check-cast v1, Lax/xc/i6;

    .line 147
    #@93
    .line 148
    invoke-static {p1, v5}, Lax/bd/e9;->R(Lax/xc/t5;Ljava/lang/String;)I

    .line 149
    .line 150
    #@96
    .line 151
    move-result v4

    #@97
    .line 152
    if-ltz v4, :cond_2

    .line 153
    #@99
    .line 154
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 155
    .line 156
    #@9c
    .line 157
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 158
    #@9e
    .line 159
    check-cast p1, Lax/xc/u5;

    .line 160
    #@a0
    .line 161
    invoke-virtual {p1, v4, v1}, Lax/xc/u5;->d0(ILax/xc/i6;)V

    .line 162
    .line 163
    #@a3
    .line 164
    goto :goto_3

    #@a4
    .line 165
    :cond_2
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 166
    .line 167
    #@a7
    .line 168
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 169
    #@a9
    .line 170
    check-cast p1, Lax/xc/u5;

    .line 171
    #@ab
    .line 172
    invoke-virtual {p1, v1}, Lax/xc/u5;->e0(Lax/xc/i6;)V

    .line 173
    .line 174
    #@ae
    .line 175
    :goto_3
    const-wide/16 v4, 0x0

    .line 176
    #@b0
    .line 177
    cmp-long p1, p2, v4

    .line 178
    #@b2
    .line 179
    if-lez p1, :cond_4

    .line 180
    #@b4
    .line 181
    iget-object p1, p0, Lax/bd/b9;->Y:Lax/bd/v;

    .line 182
    #@b6
    .line 183
    invoke-static {p1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 184
    .line 185
    #@b9
    .line 186
    invoke-virtual {p1, v2}, Lax/bd/v;->d0(Lax/bd/h9;)Z

    .line 187
    .line 188
    #@bc
    .line 189
    if-eq v0, p4, :cond_3

    .line 190
    #@be
    .line 191
    const-string p1, "lifetime"

    .line 192
    #@c0
    .line 193
    goto :goto_4

    #@c1
    .line 194
    :cond_3
    const-string p1, "session-scoped"

    .line 195
    #@c3
    .line 196
    :goto_4
    invoke-virtual {p0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 197
    .line 198
    #@c6
    .line 199
    move-result-object p2

    #@c7
    .line 200
    iget-object p2, p2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 201
    #@c9
    .line 202
    const-string p3, "Updated engagement user property. scope, value"

    .line 203
    #@cb
    .line 204
    invoke-virtual {p2, p3, p1, v3}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 205
    .line 206
    #@ce
    .line 207
    :cond_4
    return-void
.end method

.method public final I(Lax/xc/j5;Lax/xc/j5;)Z
    .locals 9

    #@0
    .line 1
    invoke-virtual {p1}, Lax/xc/j5;->p()Ljava/lang/String;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const-string v1, "_e"

    .line 6
    #@6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    invoke-static {v0}, Lax/ic/k;->a(Z)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {p1}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    check-cast v0, Lax/xc/k5;

    .line 22
    #@16
    .line 23
    const-string v2, "_sc"

    .line 24
    #@18
    .line 25
    invoke-static {v0, v2}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    const/4 v2, 0x0

    #@1d
    .line 30
    if-nez v0, :cond_0

    .line 31
    #@1f
    .line 32
    move-object v0, v2

    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_0
    invoke-virtual {v0}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v0

    #@25
    .line 38
    :goto_0
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 39
    .line 40
    #@28
    .line 41
    invoke-virtual {p2}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v3

    #@2c
    .line 45
    check-cast v3, Lax/xc/k5;

    .line 46
    #@2e
    .line 47
    const-string v4, "_pc"

    .line 48
    #@30
    .line 49
    invoke-static {v3, v4}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v3

    #@34
    .line 53
    if-nez v3, :cond_1

    .line 54
    #@36
    .line 55
    goto :goto_1

    #@37
    .line 56
    :cond_1
    invoke-virtual {v3}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v2

    #@3b
    .line 60
    :goto_1
    if-eqz v2, :cond_5

    .line 61
    #@3d
    .line 62
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result v0

    #@41
    .line 66
    if-eqz v0, :cond_5

    .line 67
    #@43
    .line 68
    invoke-virtual {p1}, Lax/xc/j5;->p()Ljava/lang/String;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v0

    #@47
    .line 72
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    #@4a
    .line 75
    move-result v0

    #@4b
    .line 76
    invoke-static {v0}, Lax/ic/k;->a(Z)V

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 80
    .line 81
    #@51
    .line 82
    invoke-virtual {p1}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v0

    #@55
    .line 86
    check-cast v0, Lax/xc/k5;

    .line 87
    #@57
    .line 88
    const-string v1, "_et"

    .line 89
    #@59
    .line 90
    invoke-static {v0, v1}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v0

    #@5d
    .line 94
    if-eqz v0, :cond_4

    .line 95
    #@5f
    .line 96
    invoke-virtual {v0}, Lax/xc/n5;->u()Z

    .line 97
    .line 98
    #@62
    .line 99
    move-result v2

    #@63
    .line 100
    if-eqz v2, :cond_4

    .line 101
    #@65
    .line 102
    invoke-virtual {v0}, Lax/xc/n5;->v()J

    .line 103
    .line 104
    #@68
    .line 105
    move-result-wide v2

    #@69
    .line 106
    const-wide/16 v4, 0x0

    .line 107
    #@6b
    .line 108
    cmp-long v6, v2, v4

    .line 109
    #@6d
    .line 110
    if-gtz v6, :cond_2

    .line 111
    #@6f
    .line 112
    goto :goto_2

    #@70
    .line 113
    :cond_2
    invoke-virtual {v0}, Lax/xc/n5;->v()J

    .line 114
    .line 115
    #@73
    .line 116
    move-result-wide v2

    #@74
    .line 117
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 118
    .line 119
    #@77
    .line 120
    invoke-virtual {p2}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v0

    #@7b
    .line 124
    check-cast v0, Lax/xc/k5;

    .line 125
    #@7d
    .line 126
    invoke-static {v0, v1}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 127
    .line 128
    #@80
    .line 129
    move-result-object v0

    #@81
    .line 130
    if-eqz v0, :cond_3

    .line 131
    #@83
    .line 132
    invoke-virtual {v0}, Lax/xc/n5;->v()J

    .line 133
    .line 134
    #@86
    .line 135
    move-result-wide v6

    #@87
    .line 136
    cmp-long v8, v6, v4

    .line 137
    #@89
    .line 138
    if-lez v8, :cond_3

    .line 139
    #@8b
    .line 140
    invoke-virtual {v0}, Lax/xc/n5;->v()J

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-wide v4

    #@8f
    .line 144
    add-long/2addr v2, v4

    #@90
    .line 145
    :cond_3
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 146
    .line 147
    #@93
    .line 148
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object v0

    #@97
    .line 152
    invoke-static {p2, v1, v0}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    .line 153
    .line 154
    #@9a
    .line 155
    invoke-virtual {p0}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 156
    .line 157
    #@9d
    .line 158
    const-wide/16 v0, 0x1

    .line 159
    #@9f
    .line 160
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object p2

    #@a3
    .line 164
    const-string v0, "_fr"

    .line 165
    #@a5
    .line 166
    invoke-static {p1, v0, p2}, Lax/bd/e9;->o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V

    .line 167
    .line 168
    #@a8
    .line 169
    :cond_4
    :goto_2
    const/4 p1, 0x1

    #@a9
    .line 170
    return p1

# ... truncated ...