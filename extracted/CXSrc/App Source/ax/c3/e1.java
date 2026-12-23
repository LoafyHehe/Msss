# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 15 fields • 10 methods • 0 annotations • max 35 registers

.class public final Lax/c3/e1;
.super Lax/j2/i0;
.source "SourceFile"


# static fields
.field private static final r:Ljava/lang/Object;

.field private static final s:Lax/j2/v;


# instance fields
.field private final e:J

.field private final f:J

.field private final g:J

.field private final h:J

.field private final i:J

.field private final j:J

.field private final k:J

.field private final l:Z

.field private final m:Z

.field private final n:Z

.field private final o:Ljava/lang/Object;

.field private final p:Lax/j2/v;

.field private final q:Lax/j2/v$g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/c3/e1;->r:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    new-instance v0, Lax/j2/v$c;

    .line 9
    #@9
    .line 10
    invoke-direct {v0}, Lax/j2/v$c;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    const-string v1, "SinglePeriodTimeline"

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v1}, Lax/j2/v$c;->c(Ljava/lang/String;)Lax/j2/v$c;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 20
    #@14
    .line 21
    invoke-virtual {v0, v1}, Lax/j2/v$c;->f(Landroid/net/Uri;)Lax/j2/v$c;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    invoke-virtual {v0}, Lax/j2/v$c;->a()Lax/j2/v;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    sput-object v0, Lax/c3/e1;->s:Lax/j2/v;

    .line 30
    #@1e
    .line 31
    return-void
.end method

.method public constructor <init>(JJJJJJJZZZLjava/lang/Object;Lax/j2/v;Lax/j2/v$g;)V
    .locals 0

    #@0
    .line 52
    invoke-direct {p0}, Lax/j2/i0;-><init>()V

    #@3
    .line 53
    iput-wide p1, p0, Lax/c3/e1;->e:J

    #@5
    .line 54
    iput-wide p3, p0, Lax/c3/e1;->f:J

    #@7
    .line 55
    iput-wide p5, p0, Lax/c3/e1;->g:J

    #@9
    .line 56
    iput-wide p7, p0, Lax/c3/e1;->h:J

    #@b
    .line 57
    iput-wide p9, p0, Lax/c3/e1;->i:J

    #@d
    .line 58
    iput-wide p11, p0, Lax/c3/e1;->j:J

    #@f
    .line 59
    iput-wide p13, p0, Lax/c3/e1;->k:J

    #@11
    .line 60
    iput-boolean p15, p0, Lax/c3/e1;->l:Z

    #@13
    move/from16 p1, p16

    #@15
    .line 61
    iput-boolean p1, p0, Lax/c3/e1;->m:Z

    #@17
    move/from16 p1, p17

    #@19
    .line 62
    iput-boolean p1, p0, Lax/c3/e1;->n:Z

    #@1b
    move-object/from16 p1, p18

    #@1d
    .line 63
    iput-object p1, p0, Lax/c3/e1;->o:Ljava/lang/Object;

    #@1f
    .line 64
    invoke-static/range {p19 .. p19}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    #@22
    move-result-object p1

    #@23
    check-cast p1, Lax/j2/v;

    #@25
    iput-object p1, p0, Lax/c3/e1;->p:Lax/j2/v;

    #@27
    move-object/from16 p1, p20

    #@29
    .line 65
    iput-object p1, p0, Lax/c3/e1;->q:Lax/j2/v$g;

    #@2b
    return-void
.end method

.method public constructor <init>(JJJJZZZLjava/lang/Object;Lax/j2/v;)V
    .locals 21

    #@0
    .line 1
    move-object/from16 v0, p13

    .line 2
    #@2
    .line 3
    if-eqz p11, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v1, v0, Lax/j2/v;->d:Lax/j2/v$g;

    .line 6
    #@6
    .line 7
    :goto_0
    move-object/from16 v20, v1

    .line 8
    #@8
    .line 9
    goto :goto_1

    #@9
    .line 10
    :cond_0
    const/4 v1, 0x0

    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :goto_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    #@10
    .line 17
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    #@15
    .line 22
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    #@1a
    .line 27
    const/16 v17, 0x0

    .line 28
    #@1c
    .line 29
    move-wide/from16 v7, p1

    .line 30
    #@1e
    .line 31
    move-wide/from16 v9, p3

    .line 32
    #@20
    .line 33
    move-wide/from16 v11, p5

    .line 34
    #@22
    .line 35
    move-wide/from16 v13, p7

    .line 36
    #@24
    .line 37
    move/from16 v15, p9

    .line 38
    #@26
    .line 39
    move/from16 v16, p10

    .line 40
    #@28
    .line 41
    move-object/from16 v18, p12

    .line 42
    #@2a
    .line 43
    move-object/from16 v19, v0

    .line 44
    #@2c
    .line 45
    move-object/from16 v0, p0

    .line 46
    #@2e
    .line 47
    invoke-direct/range {v0 .. v20}, Lax/c3/e1;-><init>(JJJJJJJZZZLjava/lang/Object;Lax/j2/v;Lax/j2/v$g;)V

    .line 48
    .line 49
    #@31
    .line 50
    return-void
.end method

.method public constructor <init>(JZZZLjava/lang/Object;Lax/j2/v;)V
    .locals 14

    #@0
    const-wide/16 v5, 0x0

    #@2
    const-wide/16 v7, 0x0

    #@4
    move-wide v3, p1

    #@5
    move-object v0, p0

    #@6
    move-wide v1, p1

    #@7
    move/from16 v9, p3

    #@9
    move/from16 v10, p4

    #@b
    move/from16 v11, p5

    #@d
    move-object/from16 v12, p6

    #@f
    move-object/from16 v13, p7

    #@11
    .line 51
    invoke-direct/range {v0 .. v13}, Lax/c3/e1;-><init>(JJJJZZZLjava/lang/Object;Lax/j2/v;)V

    #@14
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)I
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/c3/e1;->r:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    #@8
    .line 9
    const/4 p1, 0x0

    #@9
    .line 10
    return p1

    #@a
    .line 11
    :cond_0
    const/4 p1, -0x1

    #@b
    .line 12
    return p1
.end method

.method public g(ILax/j2/i0$b;Z)Lax/j2/i0$b;
    .locals 8

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x1

    #@2
    .line 3
    invoke-static {p1, v0, v1}, Lax/m2/a;->c(III)I

    .line 4
    .line 5
    #@5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    #@7
    .line 8
    sget-object p1, Lax/c3/e1;->r:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    :goto_0
    move-object v2, p1

    #@a
    .line 11
    goto :goto_1

    #@b
    .line 12
    :cond_0
    const/4 p1, 0x0

    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :goto_1
    iget-wide v4, p0, Lax/c3/e1;->h:J

    .line 15
    #@f
    .line 16
    iget-wide v0, p0, Lax/c3/e1;->j:J

    .line 17
    #@11
    .line 18
    neg-long v6, v0

    #@12
    .line 19
    const/4 v1, 0x0

    #@13
    .line 20
    const/4 v3, 0x0

    #@14
    .line 21
    move-object v0, p2

    #@15
    .line 22
    invoke-virtual/range {v0 .. v7}, Lax/j2/i0$b;->t(Ljava/lang/Object;Ljava/lang/Object;IJJ)Lax/j2/i0$b;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1

    #@19
    .line 26
    return-object p1
.end method

.method public i()I
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public m(I)Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x1

    #@2
    .line 3
    invoke-static {p1, v0, v1}, Lax/m2/a;->c(III)I

    .line 4
    .line 5
    #@5
    .line 6
    sget-object p1, Lax/c3/e1;->r:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    return-object p1
.end method

.method public o(ILax/j2/i0$c;J)Lax/j2/i0$c;
    .locals 24

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    const/4 v2, 0x1

    #@4
    .line 5
    move/from16 v3, p1

    .line 6
    #@6
    .line 7
    invoke-static {v3, v1, v2}, Lax/m2/a;->c(III)I

    .line 8
    .line 9
    #@9
    .line 10
    iget-wide v1, v0, Lax/c3/e1;->k:J

    .line 11
    #@b
    .line 12
    iget-boolean v14, v0, Lax/c3/e1;->m:Z

    .line 13
    #@d
    .line 14
    if-eqz v14, :cond_1

    .line 15
    #@f
    .line 16
    iget-boolean v3, v0, Lax/c3/e1;->n:Z

    .line 17
    #@11
    .line 18
    if-nez v3, :cond_1

    .line 19
    #@13
    .line 20
    const-wide/16 v3, 0x0

    .line 21
    #@15
    .line 22
    cmp-long v5, p3, v3

    .line 23
    #@17
    .line 24
    if-eqz v5, :cond_1

    .line 25
    #@19
    .line 26
    iget-wide v3, v0, Lax/c3/e1;->i:J

    .line 27
    #@1b
    .line 28
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    #@20
    .line 33
    cmp-long v7, v3, v5

    .line 34
    #@22
    .line 35
    if-nez v7, :cond_0

    .line 36
    #@24
    .line 37
    :goto_0
    move-wide/from16 v16, v5

    .line 38
    #@26
    .line 39
    goto :goto_1

    #@27
    .line 40
    :cond_0
    add-long v1, v1, p3

    .line 41
    #@29
    .line 42
    cmp-long v7, v1, v3

    .line 43
    #@2b
    .line 44
    if-lez v7, :cond_1

    .line 45
    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_1
    move-wide/from16 v16, v1

    .line 48
    #@30
    .line 49
    :goto_1
    sget-object v4, Lax/j2/i0$c;->q:Ljava/lang/Object;

    .line 50
    #@32
    .line 51
    iget-object v5, v0, Lax/c3/e1;->p:Lax/j2/v;

    .line 52
    #@34
    .line 53
    iget-object v6, v0, Lax/c3/e1;->o:Ljava/lang/Object;

    .line 54
    #@36
    .line 55
    iget-wide v7, v0, Lax/c3/e1;->e:J

    .line 56
    #@38
    .line 57
    iget-wide v9, v0, Lax/c3/e1;->f:J

    .line 58
    #@3a
    .line 59
    iget-wide v11, v0, Lax/c3/e1;->g:J

    .line 60
    #@3c
    .line 61
    iget-boolean v13, v0, Lax/c3/e1;->l:Z

    .line 62
    #@3e
    .line 63
    iget-object v15, v0, Lax/c3/e1;->q:Lax/j2/v$g;

    .line 64
    #@40
    .line 65
    iget-wide v1, v0, Lax/c3/e1;->i:J

    .line 66
    #@42
    .line 67
    const/16 v21, 0x0

    .line 68
    #@44
    .line 69
    move-wide/from16 v18, v1

    .line 70
    #@46
    .line 71
    iget-wide v1, v0, Lax/c3/e1;->j:J

    .line 72
    #@48
    .line 73
    const/16 v20, 0x0

    .line 74
    #@4a
    .line 75
    move-object/from16 v3, p2

    .line 76
    #@4c
    .line 77
    move-wide/from16 v22, v1

    .line 78
    #@4e
    .line 79
    invoke-virtual/range {v3 .. v23}, Lax/j2/i0$c;->g(Ljava/lang/Object;Lax/j2/v;Ljava/lang/Object;JJJZZLax/j2/v$g;JJIIJ)Lax/j2/i0$c;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v1

    #@52
    .line 83
    return-object v1
.end method

.method public p()I
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method
