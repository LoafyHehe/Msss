# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 11 fields • 18 methods • 0 annotations • max 10 registers

.class public final Lax/a3/c;
.super Landroidx/media3/exoplayer/h;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field private final B0:Lax/a3/a;

.field private final C0:Lax/a3/b;

.field private final D0:Landroid/os/Handler;

.field private final E0:Lax/t3/b;

.field private final F0:Z

.field private G0:Lax/t3/a;

.field private H0:Z

.field private I0:Z

.field private J0:J

.field private K0:Lax/j2/y;

.field private L0:J


# direct methods
.method public constructor <init>(Lax/a3/b;Landroid/os/Looper;)V
    .locals 1

    #@0
    .line 49
    sget-object v0, Lax/a3/a;->a:Lax/a3/a;

    #@2
    invoke-direct {p0, p1, p2, v0}, Lax/a3/c;-><init>(Lax/a3/b;Landroid/os/Looper;Lax/a3/a;)V

    #@5
    return-void
.end method

.method public constructor <init>(Lax/a3/b;Landroid/os/Looper;Lax/a3/a;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    .line 48
    invoke-direct {p0, p1, p2, p3, v0}, Lax/a3/c;-><init>(Lax/a3/b;Landroid/os/Looper;Lax/a3/a;Z)V

    #@4
    return-void
.end method

.method public constructor <init>(Lax/a3/b;Landroid/os/Looper;Lax/a3/a;Z)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x5

    #@1
    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;-><init>(I)V

    .line 3
    .line 4
    #@4
    .line 5
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p1

    #@8
    .line 9
    check-cast p1, Lax/a3/b;

    .line 10
    #@a
    .line 11
    iput-object p1, p0, Lax/a3/c;->C0:Lax/a3/b;

    .line 12
    #@c
    .line 13
    if-nez p2, :cond_0

    .line 14
    #@e
    .line 15
    const/4 p1, 0x0

    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_0
    invoke-static {p2, p0}, Lax/m2/l0;->z(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p1

    #@14
    .line 21
    :goto_0
    iput-object p1, p0, Lax/a3/c;->D0:Landroid/os/Handler;

    .line 22
    #@16
    .line 23
    invoke-static {p3}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    check-cast p1, Lax/a3/a;

    .line 28
    #@1c
    .line 29
    iput-object p1, p0, Lax/a3/c;->B0:Lax/a3/a;

    .line 30
    #@1e
    .line 31
    iput-boolean p4, p0, Lax/a3/c;->F0:Z

    .line 32
    #@20
    .line 33
    new-instance p1, Lax/t3/b;

    .line 34
    #@22
    .line 35
    invoke-direct {p1}, Lax/t3/b;-><init>()V

    .line 36
    .line 37
    #@25
    .line 38
    iput-object p1, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 39
    #@27
    .line 40
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    #@2c
    .line 45
    iput-wide p1, p0, Lax/a3/c;->L0:J

    .line 46
    #@2e
    .line 47
    return-void
.end method

.method private h0(Lax/j2/y;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/j2/y;",
            "Ljava/util/List<",
            "Lax/j2/y$a;",
            ">;)V"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    invoke-virtual {p1}, Lax/j2/y;->e()I

    .line 3
    .line 4
    #@4
    .line 5
    move-result v1

    #@5
    .line 6
    if-ge v0, v1, :cond_2

    .line 7
    #@7
    .line 8
    invoke-virtual {p1, v0}, Lax/j2/y;->d(I)Lax/j2/y$a;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    invoke-interface {v1}, Lax/j2/y$a;->a()Lax/j2/s;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    if-eqz v1, :cond_0

    .line 17
    #@11
    .line 18
    iget-object v2, p0, Lax/a3/c;->B0:Lax/a3/a;

    .line 19
    #@13
    .line 20
    invoke-interface {v2, v1}, Lax/a3/a;->a(Lax/j2/s;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v2

    #@17
    .line 24
    if-eqz v2, :cond_0

    .line 25
    #@19
    .line 26
    iget-object v2, p0, Lax/a3/c;->B0:Lax/a3/a;

    .line 27
    #@1b
    .line 28
    invoke-interface {v2, v1}, Lax/a3/a;->b(Lax/j2/s;)Lax/t3/a;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v1

    #@1f
    .line 32
    invoke-virtual {p1, v0}, Lax/j2/y;->d(I)Lax/j2/y$a;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v2

    #@23
    .line 36
    invoke-interface {v2}, Lax/j2/y$a;->c()[B

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v2

    #@27
    .line 40
    invoke-static {v2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v2

    #@2b
    .line 44
    check-cast v2, [B

    .line 45
    #@2d
    .line 46
    iget-object v3, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v3}, Lax/p2/g;->j()V

    .line 49
    .line 50
    #@32
    .line 51
    iget-object v3, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 52
    #@34
    .line 53
    array-length v4, v2

    #@35
    .line 54
    invoke-virtual {v3, v4}, Lax/p2/g;->u(I)V

    .line 55
    .line 56
    #@38
    .line 57
    iget-object v3, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 58
    #@3a
    .line 59
    iget-object v3, v3, Lax/p2/g;->Z:Ljava/nio/ByteBuffer;

    .line 60
    #@3c
    .line 61
    invoke-static {v3}, Lax/m2/l0;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v3

    #@40
    .line 65
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 66
    #@42
    .line 67
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 68
    .line 69
    #@45
    .line 70
    iget-object v2, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 71
    #@47
    .line 72
    invoke-virtual {v2}, Lax/p2/g;->v()V

    .line 73
    .line 74
    #@4a
    .line 75
    iget-object v2, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 76
    #@4c
    .line 77
    invoke-interface {v1, v2}, Lax/t3/a;->a(Lax/t3/b;)Lax/j2/y;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v1

    #@50
    .line 81
    if-eqz v1, :cond_1

    .line 82
    #@52
    .line 83
    invoke-direct {p0, v1, p2}, Lax/a3/c;->h0(Lax/j2/y;Ljava/util/List;)V

    .line 84
    .line 85
    #@55
    .line 86
    goto :goto_1

    #@56
    .line 87
    :cond_0
    invoke-virtual {p1, v0}, Lax/j2/y;->d(I)Lax/j2/y$a;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v1

    #@5a
    .line 91
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    #@5d
    .line 94
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 95
    #@5f
    .line 96
    goto :goto_0

    #@60
    .line 97
    :cond_2
    return-void
.end method

.method private i0(J)J
    .locals 7

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x1

    #@2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    #@7
    .line 8
    cmp-long v4, p1, v2

    .line 9
    #@9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    #@b
    .line 12
    const/4 v4, 0x1

    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    const/4 v4, 0x0

    #@e
    .line 15
    :goto_0
    invoke-static {v4}, Lax/m2/a;->g(Z)V

    .line 16
    .line 17
    #@11
    .line 18
    iget-wide v4, p0, Lax/a3/c;->L0:J

    .line 19
    #@13
    .line 20
    cmp-long v6, v4, v2

    .line 21
    #@15
    .line 22
    if-eqz v6, :cond_1

    .line 23
    #@17
    .line 24
    const/4 v0, 0x1

    #@18
    .line 25
    :cond_1
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-wide v0, p0, Lax/a3/c;->L0:J

    .line 29
    #@1d
    .line 30
    sub-long/2addr p1, v0

    #@1e
    .line 31
    return-wide p1
.end method

.method private j0(Lax/j2/y;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/a3/c;->D0:Landroid/os/Handler;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 v1, 0x1

    #@5
    .line 6
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    #@c
    .line 13
    return-void

    #@d
    .line 14
    :cond_0
    invoke-direct {p0, p1}, Lax/a3/c;->k0(Lax/j2/y;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void
.end method

.method private k0(Lax/j2/y;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a3/c;->C0:Lax/a3/b;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1}, Lax/a3/b;->r(Lax/j2/y;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method private l0(J)Z
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    #@5
    .line 6
    iget-boolean v2, p0, Lax/a3/c;->F0:Z

    .line 7
    #@7
    .line 8
    if-nez v2, :cond_0

    .line 9
    #@9
    .line 10
    iget-wide v2, v0, Lax/j2/y;->b:J

    .line 11
    #@b
    .line 12
    invoke-direct {p0, p1, p2}, Lax/a3/c;->i0(J)J

    .line 13
    .line 14
    #@e
    .line 15
    move-result-wide p1

    #@f
    .line 16
    cmp-long v0, v2, p1

    .line 17
    #@11
    .line 18
    if-gtz v0, :cond_1

    .line 19
    #@13
    .line 20
    :cond_0
    iget-object p1, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 21
    #@15
    .line 22
    invoke-direct {p0, p1}, Lax/a3/c;->j0(Lax/j2/y;)V

    .line 23
    .line 24
    #@18
    .line 25
    const/4 p1, 0x0

    #@19
    .line 26
    iput-object p1, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 27
    #@1b
    .line 28
    const/4 p1, 0x1

    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_1
    const/4 p1, 0x0

    #@1e
    .line 31
    :goto_0
    iget-boolean p2, p0, Lax/a3/c;->H0:Z

    .line 32
    #@20
    .line 33
    if-eqz p2, :cond_2

    .line 34
    #@22
    .line 35
    iget-object p2, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 36
    #@24
    .line 37
    if-nez p2, :cond_2

    .line 38
    #@26
    .line 39
    iput-boolean v1, p0, Lax/a3/c;->I0:Z

    .line 40
    #@28
    .line 41
    :cond_2
    return p1
.end method

.method private m0()V
    .locals 5

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a3/c;->H0:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_2

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 6
    #@6
    .line 7
    if-nez v0, :cond_2

    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/p2/g;->j()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->L()Lax/s2/p;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v0

    #@11
    .line 18
    iget-object v1, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 19
    #@13
    .line 20
    const/4 v2, 0x0

    #@14
    .line 21
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/h;->e0(Lax/s2/p;Lax/p2/g;I)I

    .line 22
    .line 23
    #@17
    .line 24
    move-result v1

    #@18
    .line 25
    const/4 v2, -0x4

    #@19
    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    #@1b
    .line 28
    iget-object v0, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v0}, Lax/p2/a;->n()Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v0

    #@21
    .line 34
    if-eqz v0, :cond_0

    .line 35
    #@23
    .line 36
    const/4 v0, 0x1

    #@24
    .line 37
    iput-boolean v0, p0, Lax/a3/c;->H0:Z

    .line 38
    #@26
    .line 39
    return-void

    #@27
    .line 40
    :cond_0
    iget-object v0, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 41
    #@29
    .line 42
    iget-wide v0, v0, Lax/p2/g;->o0:J

    .line 43
    #@2b
    .line 44
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->N()J

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-wide v2

    #@2f
    .line 48
    cmp-long v4, v0, v2

    .line 49
    #@31
    .line 50
    if-ltz v4, :cond_2

    .line 51
    #@33
    .line 52
    iget-object v0, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 53
    #@35
    .line 54
    iget-wide v1, p0, Lax/a3/c;->J0:J

    .line 55
    #@37
    .line 56
    iput-wide v1, v0, Lax/t3/b;->s0:J

    .line 57
    #@39
    .line 58
    invoke-virtual {v0}, Lax/p2/g;->v()V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v0, p0, Lax/a3/c;->G0:Lax/t3/a;

    .line 62
    #@3e
    .line 63
    invoke-static {v0}, Lax/m2/l0;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v0

    #@42
    .line 67
    check-cast v0, Lax/t3/a;

    .line 68
    #@44
    .line 69
    iget-object v1, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 70
    #@46
    .line 71
    invoke-interface {v0, v1}, Lax/t3/a;->a(Lax/t3/b;)Lax/j2/y;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v0

    #@4a
    .line 75
    if-eqz v0, :cond_2

    .line 76
    #@4c
    .line 77
    new-instance v1, Ljava/util/ArrayList;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v0}, Lax/j2/y;->e()I

    .line 80
    .line 81
    #@51
    .line 82
    move-result v2

    #@52
    .line 83
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 84
    .line 85
    #@55
    .line 86
    invoke-direct {p0, v0, v1}, Lax/a3/c;->h0(Lax/j2/y;Ljava/util/List;)V

    .line 87
    .line 88
    #@58
    .line 89
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result v0

    #@5c
    .line 93
    if-nez v0, :cond_2

    .line 94
    #@5e
    .line 95
    new-instance v0, Lax/j2/y;

    .line 96
    #@60
    .line 97
    iget-object v2, p0, Lax/a3/c;->E0:Lax/t3/b;

    .line 98
    #@62
    .line 99
    iget-wide v2, v2, Lax/p2/g;->o0:J

    .line 100
    #@64
    .line 101
    invoke-direct {p0, v2, v3}, Lax/a3/c;->i0(J)J

    .line 102
    .line 103
    #@67
    .line 104
    move-result-wide v2

    #@68
    .line 105
    invoke-direct {v0, v2, v3, v1}, Lax/j2/y;-><init>(JLjava/util/List;)V

    .line 106
    .line 107
    #@6b
    .line 108
    iput-object v0, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 109
    #@6d
    .line 110
    return-void

    #@6e
    .line 111
    :cond_1
    const/4 v2, -0x5

    #@6f
    .line 112
    if-ne v1, v2, :cond_2

    .line 113
    #@71
    .line 114
    iget-object v0, v0, Lax/s2/p;->b:Lax/j2/s;

    .line 115
    #@73
    .line 116
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v0

    #@77
    .line 120
    check-cast v0, Lax/j2/s;

    .line 121
    #@79
    .line 122
    iget-wide v0, v0, Lax/j2/s;->t:J

    .line 123
    #@7b
    .line 124
    iput-wide v0, p0, Lax/a3/c;->J0:J

    .line 125
    #@7d
    .line 126
    :cond_2
    return-void
.end method


# virtual methods
.method public T()V
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-object v0, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 3
    #@3
    .line 4
    iput-object v0, p0, Lax/a3/c;->G0:Lax/t3/a;

    .line 5
    #@5
    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    iput-wide v0, p0, Lax/a3/c;->L0:J

    .line 12
    #@c
    .line 13
    return-void
.end method

.method public W(JZ)V
    .locals 0

    #@0
    .line 1
    const/4 p1, 0x0

    #@1
    .line 2
    iput-object p1, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 3
    #@3
    .line 4
    const/4 p1, 0x0

    #@4
    .line 5
    iput-boolean p1, p0, Lax/a3/c;->H0:Z

    .line 6
    #@6
    .line 7
    iput-boolean p1, p0, Lax/a3/c;->I0:Z

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public a(Lax/j2/s;)I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/a3/c;->B0:Lax/a3/a;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1}, Lax/a3/a;->a(Lax/j2/s;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    const/4 v1, 0x0

    #@7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    #@9
    .line 10
    iget p1, p1, Lax/j2/s;->P:I

    .line 11
    #@b
    .line 12
    if-nez p1, :cond_0

    .line 13
    #@d
    .line 14
    const/4 p1, 0x4

    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :cond_0
    const/4 p1, 0x2

    #@10
    .line 17
    :goto_0
    invoke-static {p1, v1, v1, v1}, Lax/f4/c;->k(IIII)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result p1

    #@14
    .line 21
    return p1

    #@15
    .line 22
    :cond_1
    invoke-static {v1, v1, v1, v1}, Lax/f4/c;->k(IIII)I

    .line 23
    .line 24
    #@18
    .line 25
    move-result p1

    #@19
    .line 26
    return p1
.end method

.method public b()Z
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a3/c;->I0:Z

    .line 2
    #@2
    .line 3
    return v0
.end method

.method public c0([Lax/j2/s;JJLax/c3/d0$b;)V
    .locals 2

    #@0
    .line 1
    iget-object p2, p0, Lax/a3/c;->B0:Lax/a3/a;

    .line 2
    #@2
    .line 3
    const/4 p3, 0x0

    #@3
    .line 4
    aget-object p1, p1, p3

    .line 5
    #@5
    .line 6
    invoke-interface {p2, p1}, Lax/a3/a;->b(Lax/j2/s;)Lax/t3/a;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    iput-object p1, p0, Lax/a3/c;->G0:Lax/t3/a;

    .line 11
    #@b
    .line 12
    iget-object p1, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 13
    #@d
    .line 14
    if-eqz p1, :cond_0

    .line 15
    #@f
    .line 16
    iget-wide p2, p1, Lax/j2/y;->b:J

    .line 17
    #@11
    .line 18
    iget-wide v0, p0, Lax/a3/c;->L0:J

    .line 19
    #@13
    .line 20
    add-long/2addr p2, v0

    #@14
    .line 21
    sub-long/2addr p2, p4

    #@15
    .line 22
    invoke-virtual {p1, p2, p3}, Lax/j2/y;->c(J)Lax/j2/y;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1

    #@19
    .line 26
    iput-object p1, p0, Lax/a3/c;->K0:Lax/j2/y;

    .line 27
    #@1b
    .line 28
    :cond_0
    iput-wide p4, p0, Lax/a3/c;->L0:J

    .line 29
    #@1d
    .line 30
    return-void
.end method

.method public f(JJ)V
    .locals 0

    #@0
    .line 1
    const/4 p3, 0x1

    #@1
    .line 2
    :goto_0
    if-eqz p3, :cond_0

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Lax/a3/c;->m0()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-direct {p0, p1, p2}, Lax/a3/c;->l0(J)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result p3

    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    const-string v0, "MetadataRenderer"

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    #@0
    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    #@5
    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast p1, Lax/j2/y;

    .line 9
    #@9
    .line 10
    invoke-direct {p0, p1}, Lax/a3/c;->k0(Lax/j2/y;)V

    .line 11
    .line 12
    #@c
    .line 13
    return v1

    #@d
    .line 14
    :cond_0
    invoke-static {}, Lax/bg/u;->k()V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 p1, 0x0

    #@11
    .line 18
    return p1
.end method

.method public isReady()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method
