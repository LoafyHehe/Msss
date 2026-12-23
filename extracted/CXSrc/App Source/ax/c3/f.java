# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 12 fields • 8 methods • 1 annotations • max 16 registers

.class public final Lax/c3/f;
.super Lax/c3/p1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/f$b;,
        Lax/c3/f$d;,
        Lax/c3/f$c;
    }
.end annotation


# instance fields
.field private final m:J

.field private final n:J

.field private final o:Z

.field private final p:Z

.field private final q:Z

.field private final r:Z

.field private final s:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lax/c3/e;",
            ">;"
        }
    .end annotation
.end field

.field private final t:Lax/j2/i0$c;

.field private u:Lax/c3/f$c;

.field private v:Lax/c3/f$d;

.field private w:J

.field private x:J


# direct methods
.method private constructor <init>(Lax/c3/f$b;)V
    .locals 2

    #@0
    .line 1
    invoke-static {p1}, Lax/c3/f$b;->a(Lax/c3/f$b;)Lax/c3/d0;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-direct {p0, v0}, Lax/c3/p1;-><init>(Lax/c3/d0;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-static {p1}, Lax/c3/f$b;->b(Lax/c3/f$b;)J

    .line 9
    .line 10
    #@a
    .line 11
    move-result-wide v0

    #@b
    .line 12
    iput-wide v0, p0, Lax/c3/f;->m:J

    .line 13
    #@d
    .line 14
    invoke-static {p1}, Lax/c3/f$b;->c(Lax/c3/f$b;)J

    .line 15
    .line 16
    #@10
    .line 17
    move-result-wide v0

    #@11
    .line 18
    iput-wide v0, p0, Lax/c3/f;->n:J

    .line 19
    #@13
    .line 20
    invoke-static {p1}, Lax/c3/f$b;->d(Lax/c3/f$b;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v0

    #@17
    .line 24
    iput-boolean v0, p0, Lax/c3/f;->o:Z

    .line 25
    #@19
    .line 26
    invoke-static {p1}, Lax/c3/f$b;->e(Lax/c3/f$b;)Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v0

    #@1d
    .line 30
    iput-boolean v0, p0, Lax/c3/f;->p:Z

    .line 31
    #@1f
    .line 32
    invoke-static {p1}, Lax/c3/f$b;->f(Lax/c3/f$b;)Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v0

    #@23
    .line 36
    iput-boolean v0, p0, Lax/c3/f;->q:Z

    .line 37
    #@25
    .line 38
    invoke-static {p1}, Lax/c3/f$b;->g(Lax/c3/f$b;)Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result p1

    #@29
    .line 42
    iput-boolean p1, p0, Lax/c3/f;->r:Z

    .line 43
    #@2b
    .line 44
    new-instance p1, Ljava/util/ArrayList;

    .line 45
    #@2d
    .line 46
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    #@30
    .line 49
    iput-object p1, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 50
    #@32
    .line 51
    new-instance p1, Lax/j2/i0$c;

    .line 52
    #@34
    .line 53
    invoke-direct {p1}, Lax/j2/i0$c;-><init>()V

    .line 54
    .line 55
    #@37
    .line 56
    iput-object p1, p0, Lax/c3/f;->t:Lax/j2/i0$c;

    .line 57
    #@39
    .line 58
    return-void
.end method

.method public synthetic constructor <init>(Lax/c3/f$b;Lax/c3/f$a;)V
    .locals 0

    #@0
    .line 59
    invoke-direct {p0, p1}, Lax/c3/f;-><init>(Lax/c3/f$b;)V

    #@3
    return-void
.end method

.method private U(Lax/j2/i0;)V
    .locals 14

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f;->t:Lax/j2/i0$c;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    move-object v3, p1

    #@4
    .line 5
    invoke-virtual {p1, v1, v0}, Lax/j2/i0;->n(ILax/j2/i0$c;)Lax/j2/i0$c;

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/c3/f;->t:Lax/j2/i0$c;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/j2/i0$c;->e()J

    .line 11
    .line 12
    #@c
    .line 13
    move-result-wide v4

    #@d
    .line 14
    iget-object v0, p0, Lax/c3/f;->u:Lax/c3/f$c;

    .line 15
    #@f
    .line 16
    const-wide/high16 v6, -0x8000000000000000L

    .line 17
    #@11
    .line 18
    if-eqz v0, :cond_2

    .line 19
    #@13
    .line 20
    iget-object v0, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 21
    #@15
    .line 22
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v0

    #@19
    .line 26
    if-nez v0, :cond_2

    .line 27
    #@1b
    .line 28
    iget-boolean v0, p0, Lax/c3/f;->p:Z

    .line 29
    #@1d
    .line 30
    if-eqz v0, :cond_0

    .line 31
    #@1f
    .line 32
    goto :goto_1

    #@20
    .line 33
    :cond_0
    iget-wide v8, p0, Lax/c3/f;->w:J

    .line 34
    #@22
    .line 35
    sub-long/2addr v8, v4

    #@23
    .line 36
    iget-wide v10, p0, Lax/c3/f;->n:J

    .line 37
    #@25
    .line 38
    cmp-long v0, v10, v6

    .line 39
    #@27
    .line 40
    if-nez v0, :cond_1

    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_1
    iget-wide v6, p0, Lax/c3/f;->x:J

    .line 44
    #@2c
    .line 45
    sub-long/2addr v6, v4

    #@2d
    .line 46
    :goto_0
    move-wide v4, v8

    #@2e
    .line 47
    goto :goto_4

    #@2f
    .line 48
    :cond_2
    :goto_1
    iget-wide v8, p0, Lax/c3/f;->m:J

    .line 49
    #@31
    .line 50
    iget-wide v10, p0, Lax/c3/f;->n:J

    .line 51
    #@33
    .line 52
    iget-boolean v0, p0, Lax/c3/f;->q:Z

    .line 53
    #@35
    .line 54
    if-eqz v0, :cond_3

    .line 55
    #@37
    .line 56
    iget-object v0, p0, Lax/c3/f;->t:Lax/j2/i0$c;

    .line 57
    #@39
    .line 58
    invoke-virtual {v0}, Lax/j2/i0$c;->c()J

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-wide v12

    #@3d
    .line 62
    add-long/2addr v8, v12

    #@3e
    .line 63
    add-long/2addr v10, v12

    #@3f
    .line 64
    :cond_3
    add-long v12, v4, v8

    .line 65
    #@41
    .line 66
    iput-wide v12, p0, Lax/c3/f;->w:J

    .line 67
    #@43
    .line 68
    iget-wide v12, p0, Lax/c3/f;->n:J

    .line 69
    #@45
    .line 70
    cmp-long v0, v12, v6

    .line 71
    #@47
    .line 72
    if-nez v0, :cond_4

    .line 73
    #@49
    .line 74
    goto :goto_2

    #@4a
    .line 75
    :cond_4
    add-long v6, v4, v10

    .line 76
    #@4c
    .line 77
    :goto_2
    iput-wide v6, p0, Lax/c3/f;->x:J

    .line 78
    #@4e
    .line 79
    iget-object v0, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 80
    #@50
    .line 81
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    #@53
    .line 84
    move-result v0

    #@54
    .line 85
    const/4 v2, 0x0

    #@55
    .line 86
    :goto_3
    if-ge v2, v0, :cond_5

    .line 87
    #@57
    .line 88
    iget-object v4, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 89
    #@59
    .line 90
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v4

    #@5d
    .line 94
    check-cast v4, Lax/c3/e;

    .line 95
    #@5f
    .line 96
    iget-wide v5, p0, Lax/c3/f;->w:J

    .line 97
    #@61
    .line 98
    iget-wide v12, p0, Lax/c3/f;->x:J

    .line 99
    #@63
    .line 100
    invoke-virtual {v4, v5, v6, v12, v13}, Lax/c3/e;->x(JJ)V

    .line 101
    .line 102
    #@66
    .line 103
    add-int/lit8 v2, v2, 0x1

    .line 104
    #@68
    .line 105
    goto :goto_3

    #@69
    .line 106
    :cond_5
    move-wide v6, v10

    #@6a
    .line 107
    goto :goto_0

    #@6b
    .line 108
    :goto_4
    :try_start_0
    new-instance v2, Lax/c3/f$c;

    .line 109
    #@6d
    .line 110
    iget-boolean v8, p0, Lax/c3/f;->r:Z

    .line 111
    #@6f
    .line 112
    invoke-direct/range {v2 .. v8}, Lax/c3/f$c;-><init>(Lax/j2/i0;JJZ)V

    .line 113
    .line 114
    #@72
    .line 115
    iput-object v2, p0, Lax/c3/f;->u:Lax/c3/f$c;
    :try_end_0
    .catch Lax/c3/f$d; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    #@74
    .line 117
    invoke-virtual {p0, v2}, Lax/c3/a;->B(Lax/j2/i0;)V

    .line 118
    .line 119
    #@77
    .line 120
    return-void

    #@78
    .line 121
    :catch_0
    move-exception v0

    #@79
    .line 122
    iput-object v0, p0, Lax/c3/f;->v:Lax/c3/f$d;

    .line 123
    #@7b
    .line 124
    :goto_5
    iget-object v0, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 125
    #@7d
    .line 126
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 127
    .line 128
    #@80
    .line 129
    move-result v0

    #@81
    .line 130
    if-ge v1, v0, :cond_6

    .line 131
    #@83
    .line 132
    iget-object v0, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 133
    #@85
    .line 134
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    #@88
    .line 137
    move-result-object v0

    #@89
    .line 138
    check-cast v0, Lax/c3/e;

    .line 139
    #@8b
    .line 140
    iget-object v2, p0, Lax/c3/f;->v:Lax/c3/f$d;

    .line 141
    #@8d
    .line 142
    invoke-virtual {v0, v2}, Lax/c3/e;->u(Lax/c3/f$d;)V

    .line 143
    .line 144
    #@90
    .line 145
    add-int/lit8 v1, v1, 0x1

    .line 146
    #@92
    .line 147
    goto :goto_5

    #@93
    .line 148
    :cond_6
    return-void
.end method


# virtual methods
.method public C()V
    .locals 1

    #@0
    .line 1
    invoke-super {p0}, Lax/c3/h;->C()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    iput-object v0, p0, Lax/c3/f;->v:Lax/c3/f$d;

    .line 6
    #@6
    .line 7
    iput-object v0, p0, Lax/c3/f;->u:Lax/c3/f$c;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public Q(Lax/j2/i0;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f;->v:Lax/c3/f$d;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    return-void

    #@5
    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lax/c3/f;->U(Lax/j2/i0;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public b(Lax/c3/d0$b;Lax/g3/b;J)Lax/c3/c0;
    .locals 7

    #@0
    .line 1
    new-instance v0, Lax/c3/e;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/p1;->k:Lax/c3/d0;

    .line 4
    #@4
    .line 5
    invoke-interface {v1, p1, p2, p3, p4}, Lax/c3/d0;->b(Lax/c3/d0$b;Lax/g3/b;J)Lax/c3/c0;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    iget-boolean v2, p0, Lax/c3/f;->o:Z

    .line 10
    #@a
    .line 11
    iget-wide v3, p0, Lax/c3/f;->w:J

    .line 12
    #@c
    .line 13
    iget-wide v5, p0, Lax/c3/f;->x:J

    .line 14
    #@e
    .line 15
    invoke-direct/range {v0 .. v6}, Lax/c3/e;-><init>(Lax/c3/c0;ZJJ)V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object p1, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 19
    #@13
    .line 20
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    return-object v0
.end method

.method public h()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f;->v:Lax/c3/f$d;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-super {p0}, Lax/c3/h;->h()V

    .line 6
    .line 7
    #@7
    .line 8
    return-void

    #@8
    .line 9
    :cond_0
    throw v0
.end method

.method public p(Lax/c3/c0;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v0, p0, Lax/c3/p1;->k:Lax/c3/d0;

    .line 11
    #@b
    .line 12
    check-cast p1, Lax/c3/e;

    .line 13
    #@d
    .line 14
    iget-object p1, p1, Lax/c3/e;->q:Lax/c3/c0;

    .line 15
    #@f
    .line 16
    invoke-interface {v0, p1}, Lax/c3/d0;->p(Lax/c3/c0;)V

    .line 17
    .line 18
    #@12
    .line 19
    iget-object p1, p0, Lax/c3/f;->s:Ljava/util/ArrayList;

    .line 20
    #@14
    .line 21
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result p1

    #@18
    .line 25
    if-eqz p1, :cond_0

    .line 26
    #@1a
    .line 27
    iget-boolean p1, p0, Lax/c3/f;->p:Z

    .line 28
    #@1c
    .line 29
    if-nez p1, :cond_0

    .line 30
    #@1e
    .line 31
    iget-object p1, p0, Lax/c3/f;->u:Lax/c3/f$c;

    .line 32
    #@20
    .line 33
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    check-cast p1, Lax/c3/f$c;

    .line 38
    #@26
    .line 39
    iget-object p1, p1, Lax/c3/w;->e:Lax/j2/i0;

    .line 40
    #@28
    .line 41
    invoke-direct {p0, p1}, Lax/c3/f;->U(Lax/j2/i0;)V

    .line 42
    .line 43
    #@2b
    .line 44
    :cond_0
    return-void
.end method
