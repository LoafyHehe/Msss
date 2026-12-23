# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 23 methods • 1 annotations • max 24 registers

.class public final Lax/c3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/c0;
.implements Lax/c3/c0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/e$a;
    }
.end annotation


# instance fields
.field private X:Lax/c3/c0$a;

.field private Y:[Lax/c3/e$a;

.field private Z:J

.field n0:J

.field o0:J

.field private p0:Lax/c3/f$d;

.field public final q:Lax/c3/c0;


# direct methods
.method public constructor <init>(Lax/c3/c0;ZJJ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 5
    #@5
    .line 6
    const/4 p1, 0x0

    #@6
    .line 7
    new-array p1, p1, [Lax/c3/e$a;

    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/c3/e;->Y:[Lax/c3/e$a;

    .line 10
    #@a
    .line 11
    if-eqz p2, :cond_0

    .line 12
    #@c
    .line 13
    move-wide p1, p3

    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    .line 17
    .line 18
    .line 19
    #@13
    .line 20
    :goto_0
    iput-wide p1, p0, Lax/c3/e;->Z:J

    .line 21
    #@15
    .line 22
    iput-wide p3, p0, Lax/c3/e;->n0:J

    .line 23
    #@17
    .line 24
    iput-wide p5, p0, Lax/c3/e;->o0:J

    .line 25
    #@19
    .line 26
    return-void
.end method

.method private o(JLax/s2/w;)Lax/s2/w;
    .locals 9

    #@0
    .line 1
    iget-wide v0, p3, Lax/s2/w;->a:J

    .line 2
    #@2
    .line 3
    iget-wide v2, p0, Lax/c3/e;->n0:J

    .line 4
    #@4
    .line 5
    sub-long v4, p1, v2

    .line 6
    #@6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    #@8
    .line 9
    invoke-static/range {v0 .. v5}, Lax/m2/l0;->q(JJJ)J

    .line 10
    .line 11
    #@b
    .line 12
    move-result-wide v0

    #@c
    .line 13
    iget-wide v2, p3, Lax/s2/w;->b:J

    .line 14
    #@e
    .line 15
    iget-wide v4, p0, Lax/c3/e;->o0:J

    .line 16
    #@10
    .line 17
    const-wide/high16 v6, -0x8000000000000000L

    .line 18
    #@12
    .line 19
    cmp-long v8, v4, v6

    .line 20
    #@14
    .line 21
    if-nez v8, :cond_0

    .line 22
    #@16
    .line 23
    const-wide p1, 0x7fffffffffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    #@1b
    .line 28
    :goto_0
    move-wide v6, p1

    #@1c
    .line 29
    goto :goto_1

    #@1d
    .line 30
    :cond_0
    sub-long p1, v4, p1

    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :goto_1
    const-wide/16 v4, 0x0

    .line 34
    #@22
    .line 35
    invoke-static/range {v2 .. v7}, Lax/m2/l0;->q(JJJ)J

    .line 36
    .line 37
    #@25
    .line 38
    move-result-wide p1

    #@26
    .line 39
    iget-wide v2, p3, Lax/s2/w;->a:J

    .line 40
    #@28
    .line 41
    cmp-long v4, v0, v2

    .line 42
    #@2a
    .line 43
    if-nez v4, :cond_1

    .line 44
    #@2c
    .line 45
    iget-wide v2, p3, Lax/s2/w;->b:J

    .line 46
    #@2e
    .line 47
    cmp-long v4, p1, v2

    .line 48
    #@30
    .line 49
    if-nez v4, :cond_1

    .line 50
    #@32
    .line 51
    return-object p3

    #@33
    .line 52
    :cond_1
    new-instance p3, Lax/s2/w;

    .line 53
    #@35
    .line 54
    invoke-direct {p3, v0, v1, p1, p2}, Lax/s2/w;-><init>(JJ)V

    .line 55
    .line 56
    #@38
    .line 57
    return-object p3
.end method

.method private static p(JJJ)J
    .locals 1

    #@0
    .line 1
    invoke-static {p0, p1, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 2
    .line 3
    #@3
    .line 4
    move-result-wide p0

    #@4
    .line 5
    const-wide/high16 p2, -0x8000000000000000L

    .line 6
    #@6
    .line 7
    cmp-long v0, p4, p2

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    invoke-static {p0, p1, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 12
    .line 13
    #@d
    .line 14
    move-result-wide p0

    #@e
    .line 15
    :cond_0
    return-wide p0
.end method

.method private static w(JJ[Lax/f3/p;)Z
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    cmp-long v1, p0, p2

    .line 3
    #@3
    .line 4
    if-gez v1, :cond_0

    .line 5
    #@5
    .line 6
    return v0

    #@6
    .line 7
    :cond_0
    const-wide/16 p2, 0x0

    .line 8
    #@8
    .line 9
    const/4 v1, 0x0

    #@9
    .line 10
    cmp-long v2, p0, p2

    .line 11
    #@b
    .line 12
    if-eqz v2, :cond_2

    .line 13
    #@d
    .line 14
    array-length p0, p4

    #@e
    .line 15
    const/4 p1, 0x0

    #@f
    .line 16
    :goto_0
    if-ge p1, p0, :cond_2

    .line 17
    #@11
    .line 18
    aget-object p2, p4, p1

    .line 19
    #@13
    .line 20
    if-eqz p2, :cond_1

    .line 21
    #@15
    .line 22
    invoke-interface {p2}, Lax/f3/p;->m()Lax/j2/s;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p2

    #@19
    .line 26
    iget-object p3, p2, Lax/j2/s;->o:Ljava/lang/String;

    .line 27
    #@1b
    .line 28
    iget-object p2, p2, Lax/j2/s;->k:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    invoke-static {p3, p2}, Lax/j2/z;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result p2

    #@21
    .line 34
    if-nez p2, :cond_1

    .line 35
    #@23
    .line 36
    return v0

    #@24
    .line 37
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_2
    return v1
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/d1;)Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1}, Lax/c3/c0;->a(Landroidx/media3/exoplayer/d1;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    return p1
.end method

.method public b()J
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c0;->b()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    const-wide/high16 v2, -0x8000000000000000L

    .line 8
    #@8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    #@a
    .line 11
    if-eqz v4, :cond_1

    .line 12
    #@c
    .line 13
    iget-wide v4, p0, Lax/c3/e;->o0:J

    .line 14
    #@e
    .line 15
    cmp-long v6, v4, v2

    .line 16
    #@10
    .line 17
    if-eqz v6, :cond_0

    .line 18
    #@12
    .line 19
    cmp-long v6, v0, v4

    .line 20
    #@14
    .line 21
    if-ltz v6, :cond_0

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    return-wide v0

    #@18
    .line 25
    :cond_1
    :goto_0
    return-wide v2
.end method

.method public c()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c0;->c()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public d()J
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c0;->d()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    const-wide/high16 v2, -0x8000000000000000L

    .line 8
    #@8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    #@a
    .line 11
    if-eqz v4, :cond_1

    .line 12
    #@c
    .line 13
    iget-wide v4, p0, Lax/c3/e;->o0:J

    .line 14
    #@e
    .line 15
    cmp-long v6, v4, v2

    .line 16
    #@10
    .line 17
    if-eqz v6, :cond_0

    .line 18
    #@12
    .line 19
    cmp-long v6, v0, v4

    .line 20
    #@14
    .line 21
    if-ltz v6, :cond_0

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    return-wide v0

    #@18
    .line 25
    :cond_1
    :goto_0
    return-wide v2
.end method

.method public e(J)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1, p2}, Lax/c3/c0;->e(J)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public bridge synthetic f(Lax/c3/c1;)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/c3/e;->t(Lax/c3/c0;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public h(Lax/c3/c0;)V
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/c3/e;->p0:Lax/c3/f$d;

    .line 2
    #@2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    #@4
    .line 5
    return-void

    #@5
    .line 6
    :cond_0
    iget-object p1, p0, Lax/c3/e;->X:Lax/c3/c0$a;

    .line 7
    #@7
    .line 8
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    check-cast p1, Lax/c3/c0$a;

    .line 13
    #@d
    .line 14
    invoke-interface {p1, p0}, Lax/c3/c0$a;->h(Lax/c3/c0;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void
.end method

.method public i(Lax/c3/c0$a;J)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/e;->X:Lax/c3/c0$a;

    .line 2
    #@2
    .line 3
    iget-object p1, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 4
    #@4
    .line 5
    invoke-interface {p1, p0, p2, p3}, Lax/c3/c0;->i(Lax/c3/c0$a;J)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public k()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->p0:Lax/c3/f$d;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 6
    #@6
    .line 7
    invoke-interface {v0}, Lax/c3/c0;->k()V

    .line 8
    .line 9
    #@9
    .line 10
    return-void

    #@a
    .line 11
    :cond_0
    throw v0
.end method

.method public l(J)J
    .locals 7

    #@0
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    iput-wide v0, p0, Lax/c3/e;->Z:J

    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/c3/e;->Y:[Lax/c3/e$a;

    .line 9
    #@9
    .line 10
    array-length v1, v0

    #@a
    .line 11
    const/4 v2, 0x0

    #@b
    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    #@d
    .line 14
    aget-object v3, v0, v2

    .line 15
    #@f
    .line 16
    if-eqz v3, :cond_0

    .line 17
    #@11
    .line 18
    invoke-virtual {v3}, Lax/c3/e$a;->d()V

    .line 19
    .line 20
    #@14
    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 25
    #@19
    .line 26
    invoke-interface {v0, p1, p2}, Lax/c3/c0;->l(J)J

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-wide v1

    #@1d
    .line 30
    iget-wide v3, p0, Lax/c3/e;->n0:J

    .line 31
    #@1f
    .line 32
    iget-wide v5, p0, Lax/c3/e;->o0:J

    .line 33
    #@21
    .line 34
    invoke-static/range {v1 .. v6}, Lax/c3/e;->p(JJJ)J

    .line 35
    .line 36
    #@24
    .line 37
    move-result-wide p1

    #@25
    .line 38
    return-wide p1
.end method

.method public m(JLax/s2/w;)J
    .locals 3

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/e;->n0:J

    .line 2
    #@2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    #@4
    .line 5
    if-nez v2, :cond_0

    .line 6
    #@6
    .line 7
    return-wide v0

    #@7
    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lax/c3/e;->o(JLax/s2/w;)Lax/s2/w;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p3

    #@b
    .line 12
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 13
    #@d
    .line 14
    invoke-interface {v0, p1, p2, p3}, Lax/c3/c0;->m(JLax/s2/w;)J

    .line 15
    .line 16
    #@10
    .line 17
    move-result-wide p1

    #@11
    .line 18
    return-wide p1
.end method

.method public n([Lax/f3/p;[Z[Lax/c3/b1;[ZJ)J
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p3

    .line 4
    #@4
    .line 5
    array-length v2, v1

    #@5
    .line 6
    new-array v2, v2, [Lax/c3/e$a;

    .line 7
    #@7
    .line 8
    iput-object v2, v0, Lax/c3/e;->Y:[Lax/c3/e$a;

    .line 9
    #@9
    .line 10
    array-length v2, v1

    #@a
    .line 11
    new-array v6, v2, [Lax/c3/b1;

    .line 12
    #@c
    .line 13
    const/4 v2, 0x0

    #@d
    .line 14
    const/4 v3, 0x0

    #@e
    .line 15
    :goto_0
    array-length v4, v1

    #@f
    .line 16
    const/4 v10, 0x0

    #@10
    .line 17
    if-ge v3, v4, :cond_1

    .line 18
    #@12
    .line 19
    iget-object v4, v0, Lax/c3/e;->Y:[Lax/c3/e$a;

    .line 20
    #@14
    .line 21
    aget-object v5, v1, v3

    .line 22
    #@16
    .line 23
    check-cast v5, Lax/c3/e$a;

    .line 24
    #@18
    .line 25
    aput-object v5, v4, v3

    .line 26
    #@1a
    .line 27
    if-eqz v5, :cond_0

    .line 28
    #@1c
    .line 29
    iget-object v10, v5, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 30
    #@1e
    .line 31
    :cond_0
    aput-object v10, v6, v3

    .line 32
    #@20
    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 34
    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :cond_1
    iget-object v3, v0, Lax/c3/e;->q:Lax/c3/c0;

    .line 37
    #@25
    .line 38
    move-object/from16 v4, p1

    .line 39
    #@27
    .line 40
    move-object/from16 v5, p2

    .line 41
    #@29
    .line 42
    move-object/from16 v7, p4

    .line 43
    #@2b
    .line 44
    move-wide/from16 v8, p5

    .line 45
    #@2d
    .line 46
    invoke-interface/range {v3 .. v9}, Lax/c3/c0;->n([Lax/f3/p;[Z[Lax/c3/b1;[ZJ)J

    .line 47
    .line 48
    #@30
    .line 49
    move-result-wide v11

    #@31
    .line 50
    iget-wide v3, v0, Lax/c3/e;->o0:J

    .line 51
    #@33
    .line 52
    move-wide/from16 v13, p5

    .line 53
    #@35
    .line 54
    move-wide v15, v3

    #@36
    .line 55
    invoke-static/range {v11 .. v16}, Lax/c3/e;->p(JJJ)J

    .line 56
    .line 57
    #@39
    .line 58
    move-result-wide v3

    #@3a
    .line 59
    invoke-virtual {v0}, Lax/c3/e;->s()Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v5

    #@3e
    .line 63
    if-eqz v5, :cond_2

    .line 64
    #@40
    .line 65
    move-object/from16 v5, p1

    .line 66
    #@42
    .line 67
    move-wide/from16 v13, p5

    .line 68
    #@44
    .line 69
    invoke-static {v11, v12, v13, v14, v5}, Lax/c3/e;->w(JJ[Lax/f3/p;)Z

    .line 70
    .line 71
    #@47
    .line 72
    move-result v5

    #@48
    .line 73
    if-eqz v5, :cond_2

    .line 74
    #@4a
    .line 75
    move-wide v7, v3

    #@4b
    .line 76
    goto :goto_1

    #@4c
    .line 77
    :cond_2
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 78
    .line 79
    .line 80
    .line 81
    #@51
    .line 82
    :goto_1
    iput-wide v7, v0, Lax/c3/e;->Z:J

    .line 83
    #@53
    .line 84
    :goto_2
    array-length v5, v1

    #@54
    .line 85
    if-ge v2, v5, :cond_6

    .line 86
    #@56
    .line 87
    aget-object v5, v6, v2

    .line 88
    #@58
    .line 89
    iget-object v7, v0, Lax/c3/e;->Y:[Lax/c3/e$a;

    .line 90
    #@5a
    .line 91
    if-nez v5, :cond_3

    .line 92
    #@5c
    .line 93
    aput-object v10, v7, v2

    .line 94
    #@5e
    .line 95
    goto :goto_3

    #@5f
    .line 96
    :cond_3
    aget-object v8, v7, v2

    .line 97
    #@61
    .line 98
    if-eqz v8, :cond_4

    .line 99
    #@63
    .line 100
    iget-object v8, v8, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 101
    #@65
    .line 102
    if-eq v8, v5, :cond_5

    .line 103
    #@67
    .line 104
    :cond_4
    new-instance v8, Lax/c3/e$a;

    .line 105
    #@69
    .line 106
    invoke-direct {v8, v0, v5}, Lax/c3/e$a;-><init>(Lax/c3/e;Lax/c3/b1;)V

    .line 107
    .line 108
    #@6c
    .line 109
    aput-object v8, v7, v2

    .line 110
    #@6e
    .line 111
    :cond_5
    :goto_3
    iget-object v5, v0, Lax/c3/e;->Y:[Lax/c3/e$a;

    .line 112
    #@70
    .line 113
    aget-object v5, v5, v2

    .line 114
    #@72
    .line 115
    aput-object v5, v1, v2

    .line 116
    #@74
    .line 117
    add-int/lit8 v2, v2, 0x1

    .line 118
    #@76
    .line 119
    goto :goto_2

    #@77
    .line 120
    :cond_6
    return-wide v3
.end method

.method public q()J
    .locals 9

    #@0
    .line 1
    invoke-virtual {p0}, Lax/c3/e;->s()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    #@9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    #@b
    .line 12
    iget-wide v3, p0, Lax/c3/e;->Z:J

    .line 13
    #@d
    .line 14
    iput-wide v1, p0, Lax/c3/e;->Z:J

    .line 15
    #@f
    .line 16
    invoke-virtual {p0}, Lax/c3/e;->q()J

    .line 17
    .line 18
    #@12
    .line 19
    move-result-wide v5

    #@13
    .line 20
    cmp-long v0, v5, v1

    .line 21
    #@15
    .line 22
    if-eqz v0, :cond_0

    .line 23
    #@17
    .line 24
    return-wide v5

    #@18
    .line 25
    :cond_0
    return-wide v3

    #@19
    .line 26
    :cond_1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 27
    #@1b
    .line 28
    invoke-interface {v0}, Lax/c3/c0;->q()J

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-wide v3

    #@1f
    .line 32
    cmp-long v0, v3, v1

    .line 33
    #@21
    .line 34
    if-nez v0, :cond_2

    .line 35
    #@23
    .line 36
    return-wide v1

    #@24
    .line 37
    :cond_2
    iget-wide v5, p0, Lax/c3/e;->n0:J

    .line 38
    #@26
    .line 39
    iget-wide v7, p0, Lax/c3/e;->o0:J

    .line 40
    #@28
    .line 41
    invoke-static/range {v3 .. v8}, Lax/c3/e;->p(JJJ)J

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-wide v0

    #@2c
    .line 45
    return-wide v0
.end method

.method public r()Lax/c3/n1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c0;->r()Lax/c3/n1;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method

.method public s()Z
    .locals 5

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/e;->Z:J

    .line 2
    #@2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    #@7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    #@9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    #@b
    .line 12
    const/4 v0, 0x1

    #@c
    .line 13
    return v0

    #@d
    .line 14
    :cond_0
    const/4 v0, 0x0

    #@e
    .line 15
    return v0
.end method

.method public t(Lax/c3/c0;)V
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/c3/e;->X:Lax/c3/c0$a;

    .line 2
    #@2
    .line 3
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    check-cast p1, Lax/c3/c0$a;

    .line 8
    #@8
    .line 9
    invoke-interface {p1, p0}, Lax/c3/c1$a;->f(Lax/c3/c1;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public u(Lax/c3/f$d;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/e;->p0:Lax/c3/f$d;

    .line 2
    #@2
    .line 3
    return-void
.end method

.method public v(JZ)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lax/c3/c0;->v(JZ)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public x(JJ)V
    .locals 0

    #@0
    .line 1
    iput-wide p1, p0, Lax/c3/e;->n0:J

    .line 2
    #@2
    .line 3
    iput-wide p3, p0, Lax/c3/e;->o0:J

    .line 4
    #@4
    .line 5
    return-void
.end method
