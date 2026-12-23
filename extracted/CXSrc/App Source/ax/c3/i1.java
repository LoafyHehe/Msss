# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 18 methods • 1 annotations • max 16 registers

.class final Lax/c3/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/c0;
.implements Lax/c3/c0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/i1$a;
    }
.end annotation


# instance fields
.field private final X:J

.field private Y:Lax/c3/c0$a;

.field private final q:Lax/c3/c0;


# direct methods
.method public constructor <init>(Lax/c3/c0;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 5
    #@5
    .line 6
    iput-wide p2, p0, Lax/c3/i1;->X:J

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/d1;)Z
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/d1;->a()Landroidx/media3/exoplayer/d1$b;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    iget-wide v2, p1, Landroidx/media3/exoplayer/d1;->a:J

    .line 8
    #@8
    .line 9
    iget-wide v4, p0, Lax/c3/i1;->X:J

    .line 10
    #@a
    .line 11
    sub-long/2addr v2, v4

    #@b
    .line 12
    invoke-virtual {v1, v2, v3}, Landroidx/media3/exoplayer/d1$b;->f(J)Landroidx/media3/exoplayer/d1$b;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p1

    #@f
    .line 16
    invoke-virtual {p1}, Landroidx/media3/exoplayer/d1$b;->d()Landroidx/media3/exoplayer/d1;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p1

    #@13
    .line 20
    invoke-interface {v0, p1}, Lax/c3/c0;->a(Landroidx/media3/exoplayer/d1;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result p1

    #@17
    .line 24
    return p1
.end method

.method public b()J
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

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
    if-nez v4, :cond_0

    .line 12
    #@c
    .line 13
    return-wide v2

    #@d
    .line 14
    :cond_0
    iget-wide v2, p0, Lax/c3/i1;->X:J

    .line 15
    #@f
    .line 16
    add-long/2addr v0, v2

    #@10
    .line 17
    return-wide v0
.end method

.method public c()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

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
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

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
    if-nez v4, :cond_0

    .line 12
    #@c
    .line 13
    return-wide v2

    #@d
    .line 14
    :cond_0
    iget-wide v2, p0, Lax/c3/i1;->X:J

    .line 15
    #@f
    .line 16
    add-long/2addr v0, v2

    #@10
    .line 17
    return-wide v0
.end method

.method public e(J)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/c3/i1;->X:J

    .line 4
    #@4
    .line 5
    sub-long/2addr p1, v1

    #@5
    .line 6
    invoke-interface {v0, p1, p2}, Lax/c3/c0;->e(J)V

    .line 7
    .line 8
    #@8
    .line 9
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
    invoke-virtual {p0, p1}, Lax/c3/i1;->p(Lax/c3/c0;)V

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
    iget-object p1, p0, Lax/c3/i1;->Y:Lax/c3/c0$a;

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
    invoke-interface {p1, p0}, Lax/c3/c0$a;->h(Lax/c3/c0;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public i(Lax/c3/c0$a;J)V
    .locals 2

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/i1;->Y:Lax/c3/c0$a;

    .line 2
    #@2
    .line 3
    iget-object p1, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 4
    #@4
    .line 5
    iget-wide v0, p0, Lax/c3/i1;->X:J

    .line 6
    #@6
    .line 7
    sub-long/2addr p2, v0

    #@7
    .line 8
    invoke-interface {p1, p0, p2, p3}, Lax/c3/c0;->i(Lax/c3/c0$a;J)V

    .line 9
    .line 10
    #@a
    .line 11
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
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c0;->k()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public l(J)J
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/c3/i1;->X:J

    .line 4
    #@4
    .line 5
    sub-long/2addr p1, v1

    #@5
    .line 6
    invoke-interface {v0, p1, p2}, Lax/c3/c0;->l(J)J

    .line 7
    .line 8
    #@8
    .line 9
    move-result-wide p1

    #@9
    .line 10
    iget-wide v0, p0, Lax/c3/i1;->X:J

    .line 11
    #@b
    .line 12
    add-long/2addr p1, v0

    #@c
    .line 13
    return-wide p1
.end method

.method public m(JLax/s2/w;)J
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/c3/i1;->X:J

    .line 4
    #@4
    .line 5
    sub-long/2addr p1, v1

    #@5
    .line 6
    invoke-interface {v0, p1, p2, p3}, Lax/c3/c0;->m(JLax/s2/w;)J

    .line 7
    .line 8
    #@8
    .line 9
    move-result-wide p1

    #@9
    .line 10
    iget-wide v0, p0, Lax/c3/i1;->X:J

    .line 11
    #@b
    .line 12
    add-long/2addr p1, v0

    #@c
    .line 13
    return-wide p1
.end method

.method public n([Lax/f3/p;[Z[Lax/c3/b1;[ZJ)J
    .locals 9

    #@0
    .line 1
    array-length v0, p3

    #@1
    .line 2
    new-array v4, v0, [Lax/c3/b1;

    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    array-length v2, p3

    #@6
    .line 7
    const/4 v8, 0x0

    #@7
    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    #@9
    .line 10
    aget-object v2, p3, v1

    .line 11
    #@b
    .line 12
    check-cast v2, Lax/c3/i1$a;

    .line 13
    #@d
    .line 14
    if-eqz v2, :cond_0

    .line 15
    #@f
    .line 16
    invoke-virtual {v2}, Lax/c3/i1$a;->d()Lax/c3/b1;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v8

    #@13
    .line 20
    :cond_0
    aput-object v8, v4, v1

    .line 21
    #@15
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :cond_1
    iget-object v1, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 26
    #@1a
    .line 27
    iget-wide v2, p0, Lax/c3/i1;->X:J

    .line 28
    #@1c
    .line 29
    sub-long v6, p5, v2

    .line 30
    #@1e
    .line 31
    move-object v2, p1

    #@1f
    .line 32
    move-object v3, p2

    #@20
    .line 33
    move-object v5, p4

    #@21
    .line 34
    invoke-interface/range {v1 .. v7}, Lax/c3/c0;->n([Lax/f3/p;[Z[Lax/c3/b1;[ZJ)J

    .line 35
    .line 36
    #@24
    .line 37
    move-result-wide p1

    #@25
    .line 38
    :goto_1
    array-length p4, p3

    #@26
    .line 39
    if-ge v0, p4, :cond_5

    .line 40
    #@28
    .line 41
    aget-object p4, v4, v0

    .line 42
    #@2a
    .line 43
    if-nez p4, :cond_2

    .line 44
    #@2c
    .line 45
    aput-object v8, p3, v0

    .line 46
    #@2e
    .line 47
    goto :goto_2

    #@2f
    .line 48
    :cond_2
    aget-object p5, p3, v0

    .line 49
    #@31
    .line 50
    if-eqz p5, :cond_3

    .line 51
    #@33
    .line 52
    check-cast p5, Lax/c3/i1$a;

    .line 53
    #@35
    .line 54
    invoke-virtual {p5}, Lax/c3/i1$a;->d()Lax/c3/b1;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p5

    #@39
    .line 58
    if-eq p5, p4, :cond_4

    .line 59
    #@3b
    .line 60
    :cond_3
    new-instance p5, Lax/c3/i1$a;

    .line 61
    #@3d
    .line 62
    iget-wide v1, p0, Lax/c3/i1;->X:J

    .line 63
    #@3f
    .line 64
    invoke-direct {p5, p4, v1, v2}, Lax/c3/i1$a;-><init>(Lax/c3/b1;J)V

    .line 65
    .line 66
    #@42
    .line 67
    aput-object p5, p3, v0

    .line 68
    #@44
    .line 69
    :cond_4
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 70
    #@46
    .line 71
    goto :goto_1

    #@47
    .line 72
    :cond_5
    iget-wide p3, p0, Lax/c3/i1;->X:J

    .line 73
    #@49
    .line 74
    add-long/2addr p1, p3

    #@4a
    .line 75
    return-wide p1
.end method

.method public o()Lax/c3/c0;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public p(Lax/c3/c0;)V
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/c3/i1;->Y:Lax/c3/c0$a;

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

.method public q()J
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c0;->q()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    #@b
    .line 12
    cmp-long v4, v0, v2

    .line 13
    #@d
    .line 14
    if-nez v4, :cond_0

    .line 15
    #@f
    .line 16
    return-wide v2

    #@10
    .line 17
    :cond_0
    iget-wide v2, p0, Lax/c3/i1;->X:J

    .line 18
    #@12
    .line 19
    add-long/2addr v0, v2

    #@13
    .line 20
    return-wide v0
.end method

.method public r()Lax/c3/n1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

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

.method public v(JZ)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1;->q:Lax/c3/c0;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/c3/i1;->X:J

    .line 4
    #@4
    .line 5
    sub-long/2addr p1, v1

    #@5
    .line 6
    invoke-interface {v0, p1, p2, p3}, Lax/c3/c0;->v(JZ)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method
