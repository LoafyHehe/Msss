# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 14 fields • 24 methods • 2 annotations • max 34 registers

.class final Lax/c3/f1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/c0;
.implements Lax/g3/m$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/f1$b;,
        Lax/c3/f1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lax/c3/c0;",
        "Lax/g3/m$b<",
        "Lax/c3/f1$c;",
        ">;"
    }
.end annotation


# instance fields
.field private final X:Lax/o2/f$a;

.field private final Y:Lax/o2/y;

.field private final Z:Lax/g3/k;

.field private final n0:Lax/c3/l0$a;

.field private final o0:Lax/c3/n1;

.field private final p0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lax/c3/f1$b;",
            ">;"
        }
    .end annotation
.end field

.field private final q:Lax/o2/j;

.field private final q0:J

.field final r0:Lax/g3/m;

.field final s0:Lax/j2/s;

.field final t0:Z

.field u0:Z

.field v0:[B

.field w0:I


# direct methods
.method public constructor <init>(Lax/o2/j;Lax/o2/f$a;Lax/o2/y;Lax/j2/s;JLax/g3/k;Lax/c3/l0$a;ZLax/h3/d;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/f1;->q:Lax/o2/j;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c3/f1;->X:Lax/o2/f$a;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/c3/f1;->Y:Lax/o2/y;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 11
    #@b
    .line 12
    iput-wide p5, p0, Lax/c3/f1;->q0:J

    .line 13
    #@d
    .line 14
    iput-object p7, p0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 15
    #@f
    .line 16
    iput-object p8, p0, Lax/c3/f1;->n0:Lax/c3/l0$a;

    .line 17
    #@11
    .line 18
    iput-boolean p9, p0, Lax/c3/f1;->t0:Z

    .line 19
    #@13
    .line 20
    new-instance p1, Lax/c3/n1;

    .line 21
    #@15
    .line 22
    new-instance p2, Lax/j2/k0;

    .line 23
    #@17
    .line 24
    const/4 p3, 0x1

    #@18
    .line 25
    new-array p5, p3, [Lax/j2/s;

    .line 26
    #@1a
    .line 27
    const/4 p6, 0x0

    #@1b
    .line 28
    aput-object p4, p5, p6

    .line 29
    #@1d
    .line 30
    invoke-direct {p2, p5}, Lax/j2/k0;-><init>([Lax/j2/s;)V

    .line 31
    .line 32
    #@20
    .line 33
    new-array p3, p3, [Lax/j2/k0;

    .line 34
    #@22
    .line 35
    aput-object p2, p3, p6

    .line 36
    #@24
    .line 37
    invoke-direct {p1, p3}, Lax/c3/n1;-><init>([Lax/j2/k0;)V

    .line 38
    .line 39
    #@27
    .line 40
    iput-object p1, p0, Lax/c3/f1;->o0:Lax/c3/n1;

    .line 41
    #@29
    .line 42
    new-instance p1, Ljava/util/ArrayList;

    .line 43
    #@2b
    .line 44
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    #@2e
    .line 47
    iput-object p1, p0, Lax/c3/f1;->p0:Ljava/util/ArrayList;

    .line 48
    #@30
    .line 49
    if-eqz p10, :cond_0

    .line 50
    #@32
    .line 51
    new-instance p1, Lax/g3/m;

    .line 52
    #@34
    .line 53
    invoke-direct {p1, p10}, Lax/g3/m;-><init>(Lax/h3/d;)V

    .line 54
    .line 55
    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_0
    new-instance p1, Lax/g3/m;

    .line 58
    #@3a
    .line 59
    const-string p2, "SingleSampleMediaPeriod"

    .line 60
    #@3c
    .line 61
    invoke-direct {p1, p2}, Lax/g3/m;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    #@3f
    .line 64
    :goto_0
    iput-object p1, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 65
    #@41
    .line 66
    return-void
.end method

.method public static synthetic g(Lax/c3/f1;)Lax/c3/l0$a;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/c3/f1;->n0:Lax/c3/l0$a;

    .line 2
    #@2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/d1;)Z
    .locals 3

    #@0
    .line 1
    iget-boolean p1, p0, Lax/c3/f1;->u0:Z

    .line 2
    #@2
    .line 3
    if-nez p1, :cond_2

    .line 4
    #@4
    .line 5
    iget-object p1, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 6
    #@6
    .line 7
    invoke-virtual {p1}, Lax/g3/m;->i()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result p1

    #@a
    .line 11
    if-nez p1, :cond_2

    .line 12
    #@c
    .line 13
    iget-object p1, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 14
    #@e
    .line 15
    invoke-virtual {p1}, Lax/g3/m;->h()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result p1

    #@12
    .line 19
    if-eqz p1, :cond_0

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    iget-object p1, p0, Lax/c3/f1;->X:Lax/o2/f$a;

    .line 23
    #@17
    .line 24
    invoke-interface {p1}, Lax/o2/f$a;->a()Lax/o2/f;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object p1

    #@1b
    .line 28
    iget-object v0, p0, Lax/c3/f1;->Y:Lax/o2/y;

    .line 29
    #@1d
    .line 30
    if-eqz v0, :cond_1

    .line 31
    #@1f
    .line 32
    invoke-interface {p1, v0}, Lax/o2/f;->l(Lax/o2/y;)V

    .line 33
    .line 34
    #@22
    .line 35
    :cond_1
    new-instance v0, Lax/c3/f1$c;

    .line 36
    #@24
    .line 37
    iget-object v1, p0, Lax/c3/f1;->q:Lax/o2/j;

    .line 38
    #@26
    .line 39
    invoke-direct {v0, v1, p1}, Lax/c3/f1$c;-><init>(Lax/o2/j;Lax/o2/f;)V

    .line 40
    .line 41
    #@29
    .line 42
    iget-object p1, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 43
    #@2b
    .line 44
    iget-object v1, p0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 45
    #@2d
    .line 46
    const/4 v2, 0x1

    #@2e
    .line 47
    invoke-interface {v1, v2}, Lax/g3/k;->d(I)I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v1

    #@32
    .line 51
    invoke-virtual {p1, v0, p0, v1}, Lax/g3/m;->n(Lax/g3/m$e;Lax/g3/m$b;I)J

    .line 52
    .line 53
    #@35
    .line 54
    return v2

    #@36
    .line 55
    :cond_2
    :goto_0
    const/4 p1, 0x0

    #@37
    .line 56
    return p1
.end method

.method public b()J
    .locals 2

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f1;->u0:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_1

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/g3/m;->i()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-eqz v0, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 15
    #@f
    .line 16
    return-wide v0

    #@10
    .line 17
    :cond_1
    :goto_0
    const-wide/high16 v0, -0x8000000000000000L

    .line 18
    #@12
    .line 19
    return-wide v0
.end method

.method public c()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/g3/m;->i()Z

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
    .locals 2

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f1;->u0:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 6
    #@6
    .line 7
    return-wide v0

    #@7
    .line 8
    :cond_0
    const-wide/16 v0, 0x0

    .line 9
    #@9
    .line 10
    return-wide v0
.end method

.method public e(J)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public bridge synthetic f(Lax/g3/m$e;JJZ)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/c3/f1$c;

    .line 2
    #@2
    .line 3
    invoke-virtual/range {p0 .. p6}, Lax/c3/f1;->h(Lax/c3/f1$c;JJZ)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public h(Lax/c3/f1$c;JJZ)V
    .locals 13

    #@0
    .line 1
    invoke-static {p1}, Lax/c3/f1$c;->a(Lax/c3/f1$c;)Lax/o2/x;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    new-instance v1, Lax/c3/y;

    .line 6
    #@6
    .line 7
    iget-wide v2, p1, Lax/c3/f1$c;->a:J

    .line 8
    #@8
    .line 9
    iget-object v4, p1, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/o2/x;->p()Landroid/net/Uri;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v5

    #@e
    .line 15
    invoke-virtual {v0}, Lax/o2/x;->q()Ljava/util/Map;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v6

    #@12
    .line 19
    invoke-virtual {v0}, Lax/o2/x;->o()J

    .line 20
    .line 21
    #@15
    .line 22
    move-result-wide v11

    #@16
    .line 23
    move-wide v7, p2

    #@17
    .line 24
    move-wide/from16 v9, p4

    .line 25
    #@19
    .line 26
    invoke-direct/range {v1 .. v12}, Lax/c3/y;-><init>(JLax/o2/j;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object v0, p0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 30
    #@1e
    .line 31
    iget-wide v2, p1, Lax/c3/f1$c;->a:J

    .line 32
    #@20
    .line 33
    invoke-interface {v0, v2, v3}, Lax/g3/k;->c(J)V

    .line 34
    .line 35
    #@23
    .line 36
    move-object v2, v1

    #@24
    .line 37
    iget-object v1, p0, Lax/c3/f1;->n0:Lax/c3/l0$a;

    .line 38
    #@26
    .line 39
    const-wide/16 v8, 0x0

    .line 40
    #@28
    .line 41
    iget-wide v10, p0, Lax/c3/f1;->q0:J

    .line 42
    #@2a
    .line 43
    const/4 v3, 0x1

    #@2b
    .line 44
    const/4 v4, -0x1

    #@2c
    .line 45
    const/4 v5, 0x0

    #@2d
    .line 46
    const/4 v6, 0x0

    #@2e
    .line 47
    const/4 v7, 0x0

    #@2f
    .line 48
    invoke-virtual/range {v1 .. v11}, Lax/c3/l0$a;->t(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 49
    .line 50
    #@32
    .line 51
    return-void
.end method

.method public i(Lax/c3/c0$a;J)V
    .locals 0

    #@0
    .line 1
    invoke-interface {p1, p0}, Lax/c3/c0$a;->h(Lax/c3/c0;)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method

.method public bridge synthetic j(Lax/g3/m$e;JJLjava/io/IOException;I)Lax/g3/m$c;
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/c3/f1$c;

    .line 2
    #@2
    .line 3
    invoke-virtual/range {p0 .. p7}, Lax/c3/f1;->p(Lax/c3/f1$c;JJLjava/io/IOException;I)Lax/g3/m$c;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    return-object p1
.end method

.method public k()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public l(J)J
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    iget-object v1, p0, Lax/c3/f1;->p0:Ljava/util/ArrayList;

    .line 3
    #@3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v1

    #@7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/c3/f1;->p0:Ljava/util/ArrayList;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    check-cast v1, Lax/c3/f1$b;

    .line 17
    #@11
    .line 18
    invoke-virtual {v1}, Lax/c3/f1$b;->e()V

    .line 19
    .line 20
    #@14
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    return-wide p1
.end method

.method public m(JLax/s2/w;)J
    .locals 0

    #@0
    .line 1
    return-wide p1
.end method

.method public n([Lax/f3/p;[Z[Lax/c3/b1;[ZJ)J
    .locals 4

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    array-length v1, p1

    #@2
    .line 3
    if-ge v0, v1, :cond_3

    .line 4
    #@4
    .line 5
    aget-object v1, p3, v0

    .line 6
    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    #@9
    .line 10
    aget-object v3, p1, v0

    .line 11
    #@b
    .line 12
    if-eqz v3, :cond_0

    .line 13
    #@d
    .line 14
    aget-boolean v3, p2, v0

    .line 15
    #@f
    .line 16
    if-nez v3, :cond_1

    .line 17
    #@11
    .line 18
    :cond_0
    iget-object v3, p0, Lax/c3/f1;->p0:Ljava/util/ArrayList;

    .line 19
    #@13
    .line 20
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    aput-object v2, p3, v0

    .line 24
    #@18
    .line 25
    :cond_1
    aget-object v1, p3, v0

    .line 26
    #@1a
    .line 27
    if-nez v1, :cond_2

    .line 28
    #@1c
    .line 29
    aget-object v1, p1, v0

    .line 30
    #@1e
    .line 31
    if-eqz v1, :cond_2

    .line 32
    #@20
    .line 33
    new-instance v1, Lax/c3/f1$b;

    .line 34
    #@22
    .line 35
    invoke-direct {v1, p0, v2}, Lax/c3/f1$b;-><init>(Lax/c3/f1;Lax/c3/f1$a;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object v2, p0, Lax/c3/f1;->p0:Ljava/util/ArrayList;

    .line 39
    #@27
    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    #@2a
    .line 43
    aput-object v1, p3, v0

    .line 44
    #@2c
    .line 45
    const/4 v1, 0x1

    #@2d
    .line 46
    aput-boolean v1, p4, v0

    .line 47
    #@2f
    .line 48
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 49
    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :cond_3
    return-wide p5
.end method

.method public o(Lax/c3/f1$c;JJ)V
    .locals 13

    #@0
    .line 1
    invoke-static {p1}, Lax/c3/f1$c;->a(Lax/c3/f1$c;)Lax/o2/x;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Lax/o2/x;->o()J

    .line 6
    .line 7
    #@7
    .line 8
    move-result-wide v0

    #@8
    .line 9
    long-to-int v1, v0

    #@9
    .line 10
    iput v1, p0, Lax/c3/f1;->w0:I

    .line 11
    #@b
    .line 12
    invoke-static {p1}, Lax/c3/f1$c;->d(Lax/c3/f1$c;)[B

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v0

    #@13
    .line 20
    check-cast v0, [B

    .line 21
    #@15
    .line 22
    iput-object v0, p0, Lax/c3/f1;->v0:[B

    .line 23
    #@17
    .line 24
    const/4 v0, 0x1

    #@18
    .line 25
    iput-boolean v0, p0, Lax/c3/f1;->u0:Z

    .line 26
    #@1a
    .line 27
    invoke-static {p1}, Lax/c3/f1$c;->a(Lax/c3/f1$c;)Lax/o2/x;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    new-instance v1, Lax/c3/y;

    .line 32
    #@20
    .line 33
    iget-wide v2, p1, Lax/c3/f1$c;->a:J

    .line 34
    #@22
    .line 35
    iget-object v4, p1, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 36
    #@24
    .line 37
    invoke-virtual {v0}, Lax/o2/x;->p()Landroid/net/Uri;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v5

    #@28
    .line 41
    invoke-virtual {v0}, Lax/o2/x;->q()Ljava/util/Map;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v6

    #@2c
    .line 45
    iget v0, p0, Lax/c3/f1;->w0:I

    .line 46
    #@2e
    .line 47
    int-to-long v11, v0

    #@2f
    .line 48
    move-wide v7, p2

    #@30
    .line 49
    move-wide/from16 v9, p4

    .line 50
    #@32
    .line 51
    invoke-direct/range {v1 .. v12}, Lax/c3/y;-><init>(JLax/o2/j;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 52
    .line 53
    #@35
    .line 54
    iget-object v0, p0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 55
    #@37
    .line 56
    iget-wide v2, p1, Lax/c3/f1$c;->a:J

    .line 57
    #@39
    .line 58
    invoke-interface {v0, v2, v3}, Lax/g3/k;->c(J)V

    .line 59
    .line 60
    #@3c
    .line 61
    move-object v2, v1

    #@3d
    .line 62
    iget-object v1, p0, Lax/c3/f1;->n0:Lax/c3/l0$a;

    .line 63
    #@3f
    .line 64
    iget-object v5, p0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 65
    #@41
    .line 66
    const-wide/16 v8, 0x0

    .line 67
    #@43
    .line 68
    iget-wide v10, p0, Lax/c3/f1;->q0:J

    .line 69
    #@45
    .line 70
    const/4 v3, 0x1

    #@46
    .line 71
    const/4 v4, -0x1

    #@47
    .line 72
    const/4 v6, 0x0

    #@48
    .line 73
    const/4 v7, 0x0

    #@49
    .line 74
    invoke-virtual/range {v1 .. v11}, Lax/c3/l0$a;->w(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 75
    .line 76
    #@4c
    .line 77
    return-void
.end method

.method public p(Lax/c3/f1$c;JJLjava/io/IOException;I)Lax/g3/m$c;
    .locals 26

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v13, p6

    .line 6
    #@6
    .line 7
    move/from16 v2, p7

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Lax/c3/f1$c;->a(Lax/c3/f1$c;)Lax/o2/x;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v3

    #@c
    .line 13
    new-instance v14, Lax/c3/y;

    .line 14
    #@e
    .line 15
    iget-wide v4, v1, Lax/c3/f1$c;->a:J

    .line 16
    #@10
    .line 17
    iget-object v6, v1, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 18
    #@12
    .line 19
    invoke-virtual {v3}, Lax/o2/x;->p()Landroid/net/Uri;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v18

    #@16
    .line 23
    invoke-virtual {v3}, Lax/o2/x;->q()Ljava/util/Map;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v19

    #@1a
    .line 27
    invoke-virtual {v3}, Lax/o2/x;->o()J

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-wide v24

    #@1e
    .line 31
    move-wide/from16 v20, p2

    .line 32
    #@20
    .line 33
    move-wide/from16 v22, p4

    .line 34
    #@22
    .line 35
    move-wide v15, v4

    #@23
    .line 36
    move-object/from16 v17, v6

    .line 37
    #@25
    .line 38
    invoke-direct/range {v14 .. v25}, Lax/c3/y;-><init>(JLax/o2/j;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 39
    .line 40
    #@28
    .line 41
    new-instance v3, Lax/c3/b0;

    .line 42
    #@2a
    .line 43
    iget-object v6, v0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 44
    #@2c
    .line 45
    iget-wide v4, v0, Lax/c3/f1;->q0:J

    .line 46
    #@2e
    .line 47
    invoke-static {v4, v5}, Lax/m2/l0;->G1(J)J

    .line 48
    .line 49
    #@31
    .line 50
    move-result-wide v11

    #@32
    .line 51
    const/4 v4, 0x1

    #@33
    .line 52
    const/4 v5, -0x1

    #@34
    .line 53
    const/4 v7, 0x0

    #@35
    .line 54
    const/4 v8, 0x0

    #@36
    .line 55
    const-wide/16 v9, 0x0

    .line 56
    #@38
    .line 57
    invoke-direct/range {v3 .. v12}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 58
    .line 59
    #@3b
    .line 60
    iget-object v4, v0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 61
    #@3d
    .line 62
    new-instance v5, Lax/g3/k$c;

    .line 63
    #@3f
    .line 64
    invoke-direct {v5, v14, v3, v13, v2}, Lax/g3/k$c;-><init>(Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;I)V

    .line 65
    .line 66
    #@42
    .line 67
    invoke-interface {v4, v5}, Lax/g3/k;->a(Lax/g3/k$c;)J

    .line 68
    .line 69
    #@45
    .line 70
    move-result-wide v3

    #@46
    .line 71
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 72
    .line 73
    .line 74
    .line 75
    #@4b
    .line 76
    const/4 v8, 0x1

    #@4c
    .line 77
    cmp-long v9, v3, v5

    .line 78
    #@4e
    .line 79
    if-eqz v9, :cond_1

    .line 80
    #@50
    .line 81
    iget-object v5, v0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 82
    #@52
    .line 83
    invoke-interface {v5, v8}, Lax/g3/k;->d(I)I

    .line 84
    .line 85
    #@55
    .line 86
    move-result v5

    #@56
    .line 87
    if-lt v2, v5, :cond_0

    .line 88
    #@58
    .line 89
    goto :goto_0

    #@59
    .line 90
    :cond_0
    const/4 v2, 0x0

    #@5a
    .line 91
    goto :goto_1

    #@5b
    .line 92
    :cond_1
    :goto_0
    const/4 v2, 0x1

    #@5c
    .line 93
    :goto_1
    iget-boolean v5, v0, Lax/c3/f1;->t0:Z

    .line 94
    #@5e
    .line 95
    if-eqz v5, :cond_2

    .line 96
    #@60
    .line 97
    if-eqz v2, :cond_2

    .line 98
    #@62
    .line 99
    const-string v2, "SingleSampleMediaPeriod"

    .line 100
    #@64
    .line 101
    const-string v3, "Loading failed, treating as end-of-stream."

    .line 102
    #@66
    .line 103
    invoke-static {v2, v3, v13}, Lax/m2/s;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 104
    .line 105
    #@69
    .line 106
    iput-boolean v8, v0, Lax/c3/f1;->u0:Z

    .line 107
    #@6b
    .line 108
    sget-object v2, Lax/g3/m;->f:Lax/g3/m$c;

    .line 109
    #@6d
    .line 110
    :goto_2
    move-object v15, v2

    #@6e
    .line 111
    goto :goto_3

    #@6f
    .line 112
    :cond_2
    if-eqz v9, :cond_3

    .line 113
    #@71
    .line 114
    invoke-static {v7, v3, v4}, Lax/g3/m;->g(ZJ)Lax/g3/m$c;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v2

    #@75
    .line 118
    goto :goto_2

    #@76
    .line 119
    :cond_3
    sget-object v2, Lax/g3/m;->g:Lax/g3/m$c;

    .line 120
    #@78
    .line 121
    goto :goto_2

    #@79
    .line 122
    :goto_3
    invoke-virtual {v15}, Lax/g3/m$c;->c()Z

    .line 123
    .line 124
    #@7c
    .line 125
    move-result v16

    #@7d
    .line 126
    move-object v3, v14

    #@7e
    .line 127
    xor-int/lit8 v14, v16, 0x1

    .line 128
    #@80
    .line 129
    iget-object v2, v0, Lax/c3/f1;->n0:Lax/c3/l0$a;

    .line 130
    #@82
    .line 131
    iget-object v6, v0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 132
    #@84
    .line 133
    const-wide/16 v9, 0x0

    .line 134
    #@86
    .line 135
    iget-wide v11, v0, Lax/c3/f1;->q0:J

    .line 136
    #@88
    .line 137
    const/4 v4, 0x1

    #@89
    .line 138
    const/4 v5, -0x1

    #@8a
    .line 139
    const/4 v7, 0x0

    #@8b
    .line 140
    const/4 v8, 0x0

    #@8c
    .line 141
    invoke-virtual/range {v2 .. v14}, Lax/c3/l0$a;->y(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 142
    .line 143
    #@8f
    .line 144
    if-nez v16, :cond_4

    .line 145
    #@91
    .line 146
    iget-object v2, v0, Lax/c3/f1;->Z:Lax/g3/k;

    .line 147
    #@93
    .line 148
    iget-wide v3, v1, Lax/c3/f1$c;->a:J

    .line 149
    #@95
    .line 150
    invoke-interface {v2, v3, v4}, Lax/g3/k;->c(J)V

    .line 151
    .line 152
    #@98
    .line 153
    :cond_4
    return-object v15
.end method

.method public q()J
    .locals 2

    #@0
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    return-wide v0
.end method

.method public r()Lax/c3/n1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f1;->o0:Lax/c3/n1;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public bridge synthetic s(Lax/g3/m$e;JJ)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/c3/f1$c;

    .line 2
    #@2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lax/c3/f1;->o(Lax/c3/f1$c;JJ)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public t(Lax/c3/f1$c;JJI)V
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p1

    .line 4
    #@4
    .line 5
    invoke-static {v1}, Lax/c3/f1$c;->a(Lax/c3/f1$c;)Lax/o2/x;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v2

    #@8
    .line 9
    if-nez p6, :cond_0

    .line 10
    #@a
    .line 11
    new-instance v3, Lax/c3/y;

    .line 12
    #@c
    .line 13
    iget-wide v4, v1, Lax/c3/f1$c;->a:J

    .line 14
    #@e
    .line 15
    iget-object v6, v1, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 16
    #@10
    .line 17
    move-wide/from16 v7, p2

    .line 18
    #@12
    .line 19
    invoke-direct/range {v3 .. v8}, Lax/c3/y;-><init>(JLax/o2/j;J)V

    .line 20
    .line 21
    #@15
    .line 22
    move-object v6, v3

    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    new-instance v4, Lax/c3/y;

    .line 25
    #@19
    .line 26
    iget-wide v5, v1, Lax/c3/f1$c;->a:J

    .line 27
    #@1b
    .line 28
    iget-object v7, v1, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v2}, Lax/o2/x;->p()Landroid/net/Uri;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v8

    #@21
    .line 34
    invoke-virtual {v2}, Lax/o2/x;->q()Ljava/util/Map;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v9

    #@25
    .line 38
    invoke-virtual {v2}, Lax/o2/x;->o()J

    .line 39
    .line 40
    #@28
    .line 41
    move-result-wide v14

    #@29
    .line 42
    move-wide/from16 v10, p2

    .line 43
    #@2b
    .line 44
    move-wide/from16 v12, p4

    .line 45
    #@2d
    .line 46
    invoke-direct/range {v4 .. v15}, Lax/c3/y;-><init>(JLax/o2/j;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 47
    .line 48
    #@30
    .line 49
    move-object v6, v4

    #@31
    .line 50
    :goto_0
    iget-object v5, v0, Lax/c3/f1;->n0:Lax/c3/l0$a;

    .line 51
    #@33
    .line 52
    iget-object v9, v0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 53
    #@35
    .line 54
    const-wide/16 v12, 0x0

    .line 55
    #@37
    .line 56
    iget-wide v14, v0, Lax/c3/f1;->q0:J

    .line 57
    #@39
    .line 58
    const/4 v7, 0x1

    #@3a
    .line 59
    const/4 v8, -0x1

    #@3b
    .line 60
    const/4 v10, 0x0

    #@3c
    .line 61
    const/4 v11, 0x0

    #@3d
    .line 62
    move/from16 v16, p6

    .line 63
    #@3f
    .line 64
    invoke-virtual/range {v5 .. v16}, Lax/c3/l0$a;->C(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJI)V

    .line 65
    .line 66
    #@42
    .line 67
    return-void
.end method

.method public bridge synthetic u(Lax/g3/m$e;JJI)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/c3/f1$c;

    .line 2
    #@2
    .line 3
    invoke-virtual/range {p0 .. p6}, Lax/c3/f1;->t(Lax/c3/f1$c;JJI)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public v(JZ)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public w()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/g3/m;->l()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
