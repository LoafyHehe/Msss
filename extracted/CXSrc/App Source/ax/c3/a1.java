# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 33 fields • 58 methods • 1 annotations • max 19 registers

.class public Lax/c3/a1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/k3/m0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/a1$b;,
        Lax/c3/a1$c;,
        Lax/c3/a1$d;
    }
.end annotation


# instance fields
.field private A:Lax/j2/s;

.field private B:Lax/j2/s;

.field private C:J

.field private D:Z

.field private E:Z

.field private F:J

.field private G:Z

.field private final a:Lax/c3/y0;

.field private final b:Lax/c3/a1$b;

.field private final c:Lax/c3/h1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/c3/h1<",
            "Lax/c3/a1$c;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lax/v2/l;

.field private final e:Lax/v2/k$a;

.field private f:Lax/c3/a1$d;

.field private g:Lax/j2/s;

.field private h:Lax/v2/j;

.field private i:I

.field private j:[J

.field private k:[J

.field private l:[I

.field private m:[I

.field private n:[J

.field private o:[Lax/k3/m0$a;

.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:J

.field private u:J

.field private v:J

.field private w:Z

.field private x:Z

.field private y:Z

.field private z:Z


# direct methods
.method public constructor <init>(Lax/g3/b;Lax/v2/l;Lax/v2/k$a;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/c3/a1;->d:Lax/v2/l;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/c3/a1;->e:Lax/v2/k$a;

    .line 7
    #@7
    .line 8
    new-instance p2, Lax/c3/y0;

    .line 9
    #@9
    .line 10
    invoke-direct {p2, p1}, Lax/c3/y0;-><init>(Lax/g3/b;)V

    .line 11
    .line 12
    #@c
    .line 13
    iput-object p2, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 14
    #@e
    .line 15
    new-instance p1, Lax/c3/a1$b;

    .line 16
    #@10
    .line 17
    invoke-direct {p1}, Lax/c3/a1$b;-><init>()V

    .line 18
    .line 19
    #@13
    .line 20
    iput-object p1, p0, Lax/c3/a1;->b:Lax/c3/a1$b;

    .line 21
    #@15
    .line 22
    const/16 p1, 0x3e8

    .line 23
    #@17
    .line 24
    iput p1, p0, Lax/c3/a1;->i:I

    .line 25
    #@19
    .line 26
    new-array p2, p1, [J

    .line 27
    #@1b
    .line 28
    iput-object p2, p0, Lax/c3/a1;->j:[J

    .line 29
    #@1d
    .line 30
    new-array p2, p1, [J

    .line 31
    #@1f
    .line 32
    iput-object p2, p0, Lax/c3/a1;->k:[J

    .line 33
    #@21
    .line 34
    new-array p2, p1, [J

    .line 35
    #@23
    .line 36
    iput-object p2, p0, Lax/c3/a1;->n:[J

    .line 37
    #@25
    .line 38
    new-array p2, p1, [I

    .line 39
    #@27
    .line 40
    iput-object p2, p0, Lax/c3/a1;->m:[I

    .line 41
    #@29
    .line 42
    new-array p2, p1, [I

    .line 43
    #@2b
    .line 44
    iput-object p2, p0, Lax/c3/a1;->l:[I

    .line 45
    #@2d
    .line 46
    new-array p1, p1, [Lax/k3/m0$a;

    .line 47
    #@2f
    .line 48
    iput-object p1, p0, Lax/c3/a1;->o:[Lax/k3/m0$a;

    .line 49
    #@31
    .line 50
    new-instance p1, Lax/c3/h1;

    .line 51
    #@33
    .line 52
    new-instance p2, Lax/c3/z0;

    .line 53
    #@35
    .line 54
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    #@38
    .line 57
    invoke-direct {p1, p2}, Lax/c3/h1;-><init>(Lax/m2/j;)V

    .line 58
    .line 59
    #@3b
    .line 60
    iput-object p1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 61
    #@3d
    .line 62
    const-wide/high16 p1, -0x8000000000000000L

    .line 63
    #@3f
    .line 64
    iput-wide p1, p0, Lax/c3/a1;->t:J

    .line 65
    #@41
    .line 66
    iput-wide p1, p0, Lax/c3/a1;->u:J

    .line 67
    #@43
    .line 68
    iput-wide p1, p0, Lax/c3/a1;->v:J

    .line 69
    #@45
    .line 70
    const/4 p1, 0x1

    #@46
    .line 71
    iput-boolean p1, p0, Lax/c3/a1;->y:Z

    .line 72
    #@48
    .line 73
    iput-boolean p1, p0, Lax/c3/a1;->x:Z

    .line 74
    #@4a
    .line 75
    iput-boolean p1, p0, Lax/c3/a1;->D:Z

    .line 76
    #@4c
    .line 77
    return-void
.end method

.method private B(I)I
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/c3/a1;->r:I

    .line 2
    #@2
    .line 3
    add-int/2addr v0, p1

    #@3
    .line 4
    iget p1, p0, Lax/c3/a1;->i:I

    .line 5
    #@5
    .line 6
    if-ge v0, p1, :cond_0

    .line 7
    #@7
    .line 8
    return v0

    #@8
    .line 9
    :cond_0
    sub-int/2addr v0, p1

    #@9
    .line 10
    return v0
.end method

.method private F()Z
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/a1;->s:I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/c3/a1;->p:I

    .line 4
    #@4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    return v0

    #@8
    .line 9
    :cond_0
    const/4 v0, 0x0

    #@9
    .line 10
    return v0
.end method

.method private static synthetic J(Lax/c3/a1$c;)V
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/c3/a1$c;->b:Lax/v2/l$b;

    .line 2
    #@2
    .line 3
    invoke-interface {p0}, Lax/v2/l$b;->c()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method private K(I)Z
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    #@4
    .line 5
    invoke-interface {v0}, Lax/v2/j;->getState()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    const/4 v1, 0x4

    #@9
    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    #@b
    .line 12
    iget-object v0, p0, Lax/c3/a1;->m:[I

    .line 13
    #@d
    .line 14
    aget p1, v0, p1

    .line 15
    #@f
    .line 16
    const/high16 v0, 0x40000000    # 2.0f

    .line 17
    #@11
    .line 18
    and-int/2addr p1, v0

    #@12
    .line 19
    if-nez p1, :cond_0

    .line 20
    #@14
    .line 21
    iget-object p1, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 22
    #@16
    .line 23
    invoke-interface {p1}, Lax/v2/j;->b()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result p1

    #@1a
    .line 27
    if-eqz p1, :cond_0

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_0
    const/4 p1, 0x0

    #@1e
    .line 31
    return p1

    #@1f
    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x1

    #@20
    .line 33
    return p1
.end method

.method private M(Lax/j2/s;Lax/s2/p;)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->g:Lax/j2/s;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 v1, 0x1

    #@5
    .line 6
    goto :goto_0

    #@6
    .line 7
    :cond_0
    const/4 v1, 0x0

    #@7
    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 9
    #@9
    .line 10
    const/4 v0, 0x0

    #@a
    .line 11
    goto :goto_1

    #@b
    .line 12
    :cond_1
    iget-object v0, v0, Lax/j2/s;->s:Lax/j2/k;

    .line 13
    #@d
    .line 14
    :goto_1
    iput-object p1, p0, Lax/c3/a1;->g:Lax/j2/s;

    .line 15
    #@f
    .line 16
    iget-object v2, p1, Lax/j2/s;->s:Lax/j2/k;

    .line 17
    #@11
    .line 18
    iget-object v3, p0, Lax/c3/a1;->d:Lax/v2/l;

    .line 19
    #@13
    .line 20
    if-eqz v3, :cond_2

    .line 21
    #@15
    .line 22
    invoke-interface {v3, p1}, Lax/v2/l;->b(Lax/j2/s;)I

    .line 23
    .line 24
    #@18
    .line 25
    move-result v3

    #@19
    .line 26
    invoke-virtual {p1, v3}, Lax/j2/s;->c(I)Lax/j2/s;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v3

    #@1d
    .line 30
    goto :goto_2

    #@1e
    .line 31
    :cond_2
    move-object v3, p1

    #@1f
    .line 32
    :goto_2
    iput-object v3, p2, Lax/s2/p;->b:Lax/j2/s;

    .line 33
    #@21
    .line 34
    iget-object v3, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 35
    #@23
    .line 36
    iput-object v3, p2, Lax/s2/p;->a:Lax/v2/j;

    .line 37
    #@25
    .line 38
    iget-object v3, p0, Lax/c3/a1;->d:Lax/v2/l;

    .line 39
    #@27
    .line 40
    if-nez v3, :cond_3

    .line 41
    #@29
    .line 42
    goto :goto_3

    #@2a
    .line 43
    :cond_3
    if-nez v1, :cond_4

    .line 44
    #@2c
    .line 45
    invoke-static {v0, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v0

    #@30
    .line 49
    if-eqz v0, :cond_4

    .line 50
    #@32
    .line 51
    goto :goto_3

    #@33
    .line 52
    :cond_4
    iget-object v0, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 53
    #@35
    .line 54
    iget-object v1, p0, Lax/c3/a1;->d:Lax/v2/l;

    .line 55
    #@37
    .line 56
    iget-object v2, p0, Lax/c3/a1;->e:Lax/v2/k$a;

    .line 57
    #@39
    .line 58
    invoke-interface {v1, v2, p1}, Lax/v2/l;->e(Lax/v2/k$a;Lax/j2/s;)Lax/v2/j;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object p1

    #@3d
    .line 62
    iput-object p1, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 63
    #@3f
    .line 64
    iput-object p1, p2, Lax/s2/p;->a:Lax/v2/j;

    .line 65
    #@41
    .line 66
    if-eqz v0, :cond_5

    .line 67
    #@43
    .line 68
    iget-object p1, p0, Lax/c3/a1;->e:Lax/v2/k$a;

    .line 69
    #@45
    .line 70
    invoke-interface {v0, p1}, Lax/v2/j;->e(Lax/v2/k$a;)V

    .line 71
    .line 72
    #@48
    .line 73
    :cond_5
    :goto_3
    return-void
.end method

.method private declared-synchronized N(Lax/s2/p;Lax/p2/g;ZZLax/c3/a1$b;)I
    .locals 5

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    const/4 v0, 0x0

    #@2
    .line 3
    :try_start_0
    iput-boolean v0, p2, Lax/p2/g;->n0:Z

    .line 4
    #@4
    .line 5
    invoke-direct {p0}, Lax/c3/a1;->F()Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    const/4 v1, -0x4

    #@9
    .line 10
    const/4 v2, -0x3

    #@a
    .line 11
    const/4 v3, -0x5

    #@b
    .line 12
    if-nez v0, :cond_4

    .line 13
    #@d
    .line 14
    if-nez p4, :cond_3

    .line 15
    #@f
    .line 16
    iget-boolean p4, p0, Lax/c3/a1;->w:Z

    .line 17
    #@11
    .line 18
    if-eqz p4, :cond_0

    .line 19
    #@13
    .line 20
    goto :goto_1

    #@14
    .line 21
    :cond_0
    iget-object p2, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 22
    #@16
    .line 23
    if-eqz p2, :cond_2

    .line 24
    #@18
    .line 25
    if-nez p3, :cond_1

    .line 26
    #@1a
    .line 27
    iget-object p3, p0, Lax/c3/a1;->g:Lax/j2/s;

    .line 28
    #@1c
    .line 29
    if-eq p2, p3, :cond_2

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catchall_0
    move-exception p1

    #@20
    .line 33
    goto/16 :goto_3

    .line 34
    #@22
    .line 35
    :cond_1
    :goto_0
    invoke-static {p2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p2

    #@26
    .line 39
    check-cast p2, Lax/j2/s;

    .line 40
    #@28
    .line 41
    invoke-direct {p0, p2, p1}, Lax/c3/a1;->M(Lax/j2/s;Lax/s2/p;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    #@2b
    .line 44
    monitor-exit p0

    #@2c
    .line 45
    return v3

    #@2d
    .line 46
    :cond_2
    monitor-exit p0

    #@2e
    .line 47
    return v2

    #@2f
    .line 48
    :cond_3
    :goto_1
    const/4 p1, 0x4

    #@30
    .line 49
    :try_start_1
    invoke-virtual {p2, p1}, Lax/p2/a;->s(I)V

    .line 50
    .line 51
    #@33
    .line 52
    const-wide/high16 p3, -0x8000000000000000L

    .line 53
    #@35
    .line 54
    iput-wide p3, p2, Lax/p2/g;->o0:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    #@37
    .line 56
    monitor-exit p0

    #@38
    .line 57
    return v1

    #@39
    .line 58
    :cond_4
    :try_start_2
    iget-object v0, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 59
    #@3b
    .line 60
    invoke-virtual {p0}, Lax/c3/a1;->A()I

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v4

    #@3f
    .line 64
    invoke-virtual {v0, v4}, Lax/c3/h1;->e(I)Ljava/lang/Object;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v0

    #@43
    .line 68
    check-cast v0, Lax/c3/a1$c;

    .line 69
    #@45
    .line 70
    iget-object v0, v0, Lax/c3/a1$c;->a:Lax/j2/s;

    .line 71
    #@47
    .line 72
    if-nez p3, :cond_9

    .line 73
    #@49
    .line 74
    iget-object p3, p0, Lax/c3/a1;->g:Lax/j2/s;

    .line 75
    #@4b
    .line 76
    if-eq v0, p3, :cond_5

    .line 77
    #@4d
    .line 78
    goto :goto_2

    #@4e
    .line 79
    :cond_5
    iget p1, p0, Lax/c3/a1;->s:I

    .line 80
    #@50
    .line 81
    invoke-direct {p0, p1}, Lax/c3/a1;->B(I)I

    .line 82
    .line 83
    #@53
    .line 84
    move-result p1

    #@54
    .line 85
    invoke-direct {p0, p1}, Lax/c3/a1;->K(I)Z

    .line 86
    .line 87
    #@57
    .line 88
    move-result p3

    #@58
    .line 89
    const/4 v0, 0x1

    #@59
    .line 90
    if-nez p3, :cond_6

    .line 91
    #@5b
    .line 92
    iput-boolean v0, p2, Lax/p2/g;->n0:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    #@5d
    .line 94
    monitor-exit p0

    #@5e
    .line 95
    return v2

    #@5f
    .line 96
    :cond_6
    :try_start_3
    iget-object p3, p0, Lax/c3/a1;->m:[I

    .line 97
    #@61
    .line 98
    aget p3, p3, p1

    .line 99
    #@63
    .line 100
    invoke-virtual {p2, p3}, Lax/p2/a;->s(I)V

    .line 101
    .line 102
    #@66
    .line 103
    iget p3, p0, Lax/c3/a1;->s:I

    .line 104
    #@68
    .line 105
    iget v2, p0, Lax/c3/a1;->p:I

    .line 106
    #@6a
    .line 107
    sub-int/2addr v2, v0

    #@6b
    .line 108
    if-ne p3, v2, :cond_8

    .line 109
    #@6d
    .line 110
    if-nez p4, :cond_7

    .line 111
    #@6f
    .line 112
    iget-boolean p3, p0, Lax/c3/a1;->w:Z

    .line 113
    #@71
    .line 114
    if-eqz p3, :cond_8

    .line 115
    #@73
    .line 116
    :cond_7
    const/high16 p3, 0x20000000

    .line 117
    #@75
    .line 118
    invoke-virtual {p2, p3}, Lax/p2/a;->i(I)V

    .line 119
    .line 120
    #@78
    .line 121
    :cond_8
    iget-object p3, p0, Lax/c3/a1;->n:[J

    .line 122
    #@7a
    .line 123
    aget-wide v2, p3, p1

    .line 124
    #@7c
    .line 125
    iput-wide v2, p2, Lax/p2/g;->o0:J

    .line 126
    #@7e
    .line 127
    iget-object p2, p0, Lax/c3/a1;->l:[I

    .line 128
    #@80
    .line 129
    aget p2, p2, p1

    .line 130
    #@82
    .line 131
    iput p2, p5, Lax/c3/a1$b;->a:I

    .line 132
    #@84
    .line 133
    iget-object p2, p0, Lax/c3/a1;->k:[J

    .line 134
    #@86
    .line 135
    aget-wide p3, p2, p1

    .line 136
    #@88
    .line 137
    iput-wide p3, p5, Lax/c3/a1$b;->b:J

    .line 138
    #@8a
    .line 139
    iget-object p2, p0, Lax/c3/a1;->o:[Lax/k3/m0$a;

    .line 140
    #@8c
    .line 141
    aget-object p1, p2, p1

    .line 142
    #@8e
    .line 143
    iput-object p1, p5, Lax/c3/a1$b;->c:Lax/k3/m0$a;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 144
    #@90
    .line 145
    monitor-exit p0

    #@91
    .line 146
    return v1

    #@92
    .line 147
    :cond_9
    :goto_2
    :try_start_4
    invoke-direct {p0, v0, p1}, Lax/c3/a1;->M(Lax/j2/s;Lax/s2/p;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 148
    .line 149
    #@95
    .line 150
    monitor-exit p0

    #@96
    .line 151
    return v3

    #@97
    .line 152
    :goto_3
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    #@98
    .line 153
    throw p1
.end method

.method private S()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/c3/a1;->e:Lax/v2/k$a;

    .line 6
    #@6
    .line 7
    invoke-interface {v0, v1}, Lax/v2/j;->e(Lax/v2/k$a;)V

    .line 8
    .line 9
    #@9
    .line 10
    const/4 v0, 0x0

    #@a
    .line 11
    iput-object v0, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 12
    #@c
    .line 13
    iput-object v0, p0, Lax/c3/a1;->g:Lax/j2/s;

    .line 14
    #@e
    .line 15
    :cond_0
    return-void
.end method

.method private declared-synchronized V()V
    .locals 1

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    const/4 v0, 0x0

    #@2
    .line 3
    :try_start_0
    iput v0, p0, Lax/c3/a1;->s:I

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/c3/y0;->o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    #@9
    .line 10
    monitor-exit p0

    #@a
    .line 11
    return-void

    #@b
    .line 12
    :catchall_0
    move-exception v0

    #@c
    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@d
    .line 14
    throw v0
.end method

.method private declared-synchronized a0(Lax/j2/s;)Z
    .locals 3

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    const/4 v0, 0x0

    #@2
    .line 3
    :try_start_0
    iput-boolean v0, p0, Lax/c3/a1;->y:Z

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 6
    #@6
    .line 7
    invoke-static {p1, v1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@a
    .line 11
    if-eqz v1, :cond_0

    .line 12
    #@c
    .line 13
    monitor-exit p0

    #@d
    .line 14
    return v0

    #@e
    .line 15
    :cond_0
    :try_start_1
    iget-object v1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1}, Lax/c3/h1;->g()Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    if-nez v1, :cond_1

    .line 22
    #@16
    .line 23
    iget-object v1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 24
    #@18
    .line 25
    invoke-virtual {v1}, Lax/c3/h1;->f()Ljava/lang/Object;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v1

    #@1c
    .line 29
    check-cast v1, Lax/c3/a1$c;

    .line 30
    #@1e
    .line 31
    iget-object v1, v1, Lax/c3/a1$c;->a:Lax/j2/s;

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, p1}, Lax/j2/s;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result v1

    #@24
    .line 37
    if-eqz v1, :cond_1

    .line 38
    #@26
    .line 39
    iget-object p1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 40
    #@28
    .line 41
    invoke-virtual {p1}, Lax/c3/h1;->f()Ljava/lang/Object;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object p1

    #@2c
    .line 45
    check-cast p1, Lax/c3/a1$c;

    .line 46
    #@2e
    .line 47
    iget-object p1, p1, Lax/c3/a1$c;->a:Lax/j2/s;

    .line 48
    #@30
    .line 49
    iput-object p1, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 50
    #@32
    .line 51
    goto :goto_0

    #@33
    .line 52
    :catchall_0
    move-exception p1

    #@34
    .line 53
    goto :goto_1

    #@35
    .line 54
    :cond_1
    iput-object p1, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 55
    #@37
    .line 56
    :goto_0
    iget-boolean v1, p0, Lax/c3/a1;->D:Z

    .line 57
    #@39
    .line 58
    iget-object v2, p1, Lax/j2/s;->o:Ljava/lang/String;

    .line 59
    #@3b
    .line 60
    iget-object p1, p1, Lax/j2/s;->k:Ljava/lang/String;

    .line 61
    #@3d
    .line 62
    invoke-static {v2, p1}, Lax/j2/z;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result p1

    #@41
    .line 66
    and-int/2addr p1, v1

    #@42
    .line 67
    iput-boolean p1, p0, Lax/c3/a1;->D:Z

    .line 68
    #@44
    .line 69
    iput-boolean v0, p0, Lax/c3/a1;->E:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    #@46
    .line 71
    monitor-exit p0

    #@47
    .line 72
    const/4 p1, 0x1

    #@48
    .line 73
    return p1

    #@49
    .line 74
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@4a
    .line 75
    throw p1
.end method

.method public static synthetic h(Lax/c3/a1$c;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p0}, Lax/c3/a1;->J(Lax/c3/a1$c;)V

    #@3
    return-void
.end method

.method private declared-synchronized i(J)Z
    .locals 5

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget v0, p0, Lax/c3/a1;->p:I

    .line 3
    #@3
    .line 4
    const/4 v1, 0x0

    #@4
    .line 5
    const/4 v2, 0x1

    #@5
    .line 6
    if-nez v0, :cond_1

    .line 7
    #@7
    .line 8
    iget-wide v3, p0, Lax/c3/a1;->u:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    #@9
    .line 10
    cmp-long v0, p1, v3

    .line 11
    #@b
    .line 12
    if-lez v0, :cond_0

    .line 13
    #@d
    .line 14
    const/4 v1, 0x1

    #@e
    .line 15
    :cond_0
    monitor-exit p0

    #@f
    .line 16
    return v1

    #@10
    .line 17
    :catchall_0
    move-exception p1

    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :cond_1
    :try_start_1
    invoke-virtual {p0}, Lax/c3/a1;->y()J

    .line 20
    .line 21
    #@15
    .line 22
    move-result-wide v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@16
    .line 23
    cmp-long v0, v3, p1

    .line 24
    #@18
    .line 25
    if-ltz v0, :cond_2

    .line 26
    #@1a
    .line 27
    monitor-exit p0

    #@1b
    .line 28
    return v1

    #@1c
    .line 29
    :cond_2
    :try_start_2
    invoke-direct {p0, p1, p2}, Lax/c3/a1;->k(J)I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result p1

    #@20
    .line 33
    iget p2, p0, Lax/c3/a1;->q:I

    .line 34
    #@22
    .line 35
    add-int/2addr p2, p1

    #@23
    .line 36
    invoke-direct {p0, p2}, Lax/c3/a1;->r(I)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    #@26
    .line 39
    monitor-exit p0

    #@27
    .line 40
    return v2

    #@28
    .line 41
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@29
    .line 42
    throw p1
.end method

.method private declared-synchronized j(JIJILax/k3/m0$a;)V
    .locals 8

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget v0, p0, Lax/c3/a1;->p:I

    .line 3
    #@3
    .line 4
    const/4 v1, 0x1

    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    if-lez v0, :cond_1

    .line 7
    #@7
    .line 8
    sub-int/2addr v0, v1

    #@8
    .line 9
    invoke-direct {p0, v0}, Lax/c3/a1;->B(I)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    iget-object v3, p0, Lax/c3/a1;->k:[J

    .line 14
    #@e
    .line 15
    aget-wide v4, v3, v0

    .line 16
    #@10
    .line 17
    iget-object v3, p0, Lax/c3/a1;->l:[I

    .line 18
    #@12
    .line 19
    aget v0, v3, v0

    .line 20
    #@14
    .line 21
    int-to-long v6, v0

    #@15
    .line 22
    add-long/2addr v4, v6

    #@16
    .line 23
    cmp-long v0, v4, p4

    .line 24
    #@18
    .line 25
    if-gtz v0, :cond_0

    .line 26
    #@1a
    .line 27
    const/4 v0, 0x1

    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_0
    const/4 v0, 0x0

    #@1d
    .line 30
    :goto_0
    invoke-static {v0}, Lax/m2/a;->a(Z)V

    .line 31
    .line 32
    #@20
    .line 33
    goto :goto_1

    #@21
    .line 34
    :catchall_0
    move-exception p1

    #@22
    .line 35
    goto/16 :goto_4

    .line 36
    #@24
    .line 37
    :cond_1
    :goto_1
    const/high16 v0, 0x20000000

    .line 38
    #@26
    .line 39
    and-int/2addr v0, p3

    #@27
    .line 40
    if-eqz v0, :cond_2

    .line 41
    #@29
    .line 42
    const/4 v0, 0x1

    #@2a
    .line 43
    goto :goto_2

    #@2b
    .line 44
    :cond_2
    const/4 v0, 0x0

    #@2c
    .line 45
    :goto_2
    iput-boolean v0, p0, Lax/c3/a1;->w:Z

    .line 46
    #@2e
    .line 47
    iget-wide v3, p0, Lax/c3/a1;->v:J

    .line 48
    #@30
    .line 49
    invoke-static {v3, v4, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 50
    .line 51
    #@33
    .line 52
    move-result-wide v3

    #@34
    .line 53
    iput-wide v3, p0, Lax/c3/a1;->v:J

    .line 54
    #@36
    .line 55
    iget v0, p0, Lax/c3/a1;->p:I

    .line 56
    #@38
    .line 57
    invoke-direct {p0, v0}, Lax/c3/a1;->B(I)I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v0

    #@3c
    .line 61
    iget-object v3, p0, Lax/c3/a1;->n:[J

    .line 62
    #@3e
    .line 63
    aput-wide p1, v3, v0

    .line 64
    #@40
    .line 65
    iget-object p1, p0, Lax/c3/a1;->k:[J

    .line 66
    #@42
    .line 67
    aput-wide p4, p1, v0

    .line 68
    #@44
    .line 69
    iget-object p1, p0, Lax/c3/a1;->l:[I

    .line 70
    #@46
    .line 71
    aput p6, p1, v0

    .line 72
    #@48
    .line 73
    iget-object p1, p0, Lax/c3/a1;->m:[I

    .line 74
    #@4a
    .line 75
    aput p3, p1, v0

    .line 76
    #@4c
    .line 77
    iget-object p1, p0, Lax/c3/a1;->o:[Lax/k3/m0$a;

    .line 78
    #@4e
    .line 79
    aput-object p7, p1, v0

    .line 80
    #@50
    .line 81
    iget-object p1, p0, Lax/c3/a1;->j:[J

    .line 82
    #@52
    .line 83
    iget-wide p2, p0, Lax/c3/a1;->C:J

    .line 84
    #@54
    .line 85
    aput-wide p2, p1, v0

    .line 86
    #@56
    .line 87
    iget-object p1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 88
    #@58
    .line 89
    invoke-virtual {p1}, Lax/c3/h1;->g()Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result p1

    #@5c
    .line 93
    if-nez p1, :cond_3

    .line 94
    #@5e
    .line 95
    iget-object p1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 96
    #@60
    .line 97
    invoke-virtual {p1}, Lax/c3/h1;->f()Ljava/lang/Object;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object p1

    #@64
    .line 101
    check-cast p1, Lax/c3/a1$c;

    .line 102
    #@66
    .line 103
    iget-object p1, p1, Lax/c3/a1$c;->a:Lax/j2/s;

    .line 104
    #@68
    .line 105
    iget-object p2, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 106
    #@6a
    .line 107
    invoke-virtual {p1, p2}, Lax/j2/s;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    #@6d
    .line 110
    move-result p1

    #@6e
    .line 111
    if-nez p1, :cond_5

    .line 112
    #@70
    .line 113
    :cond_3
    iget-object p1, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 114
    #@72
    .line 115
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object p1

    #@76
    .line 119
    check-cast p1, Lax/j2/s;

    .line 120
    #@78
    .line 121
    iget-object p2, p0, Lax/c3/a1;->d:Lax/v2/l;

    .line 122
    #@7a
    .line 123
    if-eqz p2, :cond_4

    .line 124
    #@7c
    .line 125
    iget-object p3, p0, Lax/c3/a1;->e:Lax/v2/k$a;

    .line 126
    #@7e
    .line 127
    invoke-interface {p2, p3, p1}, Lax/v2/l;->d(Lax/v2/k$a;Lax/j2/s;)Lax/v2/l$b;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object p2

    #@82
    .line 131
    goto :goto_3

    #@83
    .line 132
    :cond_4
    sget-object p2, Lax/v2/l$b;->d0:Lax/v2/l$b;

    .line 133
    #@85
    .line 134
    :goto_3
    iget-object p3, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 135
    #@87
    .line 136
    invoke-virtual {p0}, Lax/c3/a1;->E()I

    .line 137
    .line 138
    #@8a
    .line 139
    move-result p4

    #@8b
    .line 140
    new-instance p5, Lax/c3/a1$c;

    .line 141
    #@8d
    .line 142
    const/4 p6, 0x0

    #@8e
    .line 143
    invoke-direct {p5, p1, p2, p6}, Lax/c3/a1$c;-><init>(Lax/j2/s;Lax/v2/l$b;Lax/c3/a1$a;)V

    .line 144
    .line 145
    #@91
    .line 146
    invoke-virtual {p3, p4, p5}, Lax/c3/h1;->a(ILjava/lang/Object;)V

    .line 147
    .line 148
    #@94
    .line 149
    :cond_5
    iget p1, p0, Lax/c3/a1;->p:I

    .line 150
    #@96
    .line 151
    add-int/2addr p1, v1

    #@97
    .line 152
    iput p1, p0, Lax/c3/a1;->p:I

    .line 153
    #@99
    .line 154
    iget p2, p0, Lax/c3/a1;->i:I

    .line 155
    #@9b
    .line 156
    if-ne p1, p2, :cond_6

    .line 157
    #@9d
    .line 158
    add-int/lit16 p1, p2, 0x3e8

    .line 159
    #@9f
    .line 160
    new-array p3, p1, [J

    .line 161
    #@a1
    .line 162
    new-array p4, p1, [J

    .line 163
    #@a3
    .line 164
    new-array p5, p1, [J

    .line 165
    #@a5
    .line 166
    new-array p6, p1, [I

    .line 167
    #@a7
    .line 168
    new-array p7, p1, [I

    .line 169
    #@a9
    .line 170
    new-array v0, p1, [Lax/k3/m0$a;

    .line 171
    #@ab
    .line 172
    iget v1, p0, Lax/c3/a1;->r:I

    .line 173
    #@ad
    .line 174
    sub-int/2addr p2, v1

    #@ae
    .line 175
    iget-object v3, p0, Lax/c3/a1;->k:[J

    .line 176
    #@b0
    .line 177
    invoke-static {v3, v1, p4, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 178
    .line 179
    #@b3
    .line 180
    iget-object v1, p0, Lax/c3/a1;->n:[J

    .line 181
    #@b5
    .line 182
    iget v3, p0, Lax/c3/a1;->r:I

    .line 183
    #@b7
    .line 184
    invoke-static {v1, v3, p5, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 185
    .line 186
    #@ba
    .line 187
    iget-object v1, p0, Lax/c3/a1;->m:[I

    .line 188
    #@bc
    .line 189
    iget v3, p0, Lax/c3/a1;->r:I

    .line 190
    #@be
    .line 191
    invoke-static {v1, v3, p6, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 192
    .line 193
    #@c1
    .line 194
    iget-object v1, p0, Lax/c3/a1;->l:[I

    .line 195
    #@c3
    .line 196
    iget v3, p0, Lax/c3/a1;->r:I

    .line 197
    #@c5
    .line 198
    invoke-static {v1, v3, p7, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 199
    .line 200
    #@c8
    .line 201
    iget-object v1, p0, Lax/c3/a1;->o:[Lax/k3/m0$a;

    .line 202
    #@ca
    .line 203
    iget v3, p0, Lax/c3/a1;->r:I

    .line 204
    #@cc
    .line 205
    invoke-static {v1, v3, v0, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 206
    .line 207
    #@cf
    .line 208
    iget-object v1, p0, Lax/c3/a1;->j:[J

    .line 209
    #@d1
    .line 210
    iget v3, p0, Lax/c3/a1;->r:I

    .line 211
    #@d3
    .line 212
    invoke-static {v1, v3, p3, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 213
    .line 214
    #@d6
    .line 215
    iget v1, p0, Lax/c3/a1;->r:I

    .line 216
    #@d8
    .line 217
    iget-object v3, p0, Lax/c3/a1;->k:[J

    .line 218
    #@da
    .line 219
    invoke-static {v3, v2, p4, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 220
    .line 221
    #@dd
    .line 222
    iget-object v3, p0, Lax/c3/a1;->n:[J

    .line 223
    #@df
    .line 224
    invoke-static {v3, v2, p5, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 225
    .line 226
    #@e2
    .line 227
    iget-object v3, p0, Lax/c3/a1;->m:[I

    .line 228
    #@e4
    .line 229
    invoke-static {v3, v2, p6, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 230
    .line 231
    #@e7
    .line 232
    iget-object v3, p0, Lax/c3/a1;->l:[I

    .line 233
    #@e9
    .line 234
    invoke-static {v3, v2, p7, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 235
    .line 236
    #@ec
    .line 237
    iget-object v3, p0, Lax/c3/a1;->o:[Lax/k3/m0$a;

    .line 238
    #@ee
    .line 239
    invoke-static {v3, v2, v0, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 240
    .line 241
    #@f1
    .line 242
    iget-object v3, p0, Lax/c3/a1;->j:[J

    .line 243
    #@f3
    .line 244
    invoke-static {v3, v2, p3, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 245
    .line 246
    #@f6
    .line 247
    iput-object p4, p0, Lax/c3/a1;->k:[J

    .line 248
    #@f8
    .line 249
    iput-object p5, p0, Lax/c3/a1;->n:[J

    .line 250
    #@fa
    .line 251
    iput-object p6, p0, Lax/c3/a1;->m:[I

    .line 252
    #@fc
    .line 253
    iput-object p7, p0, Lax/c3/a1;->l:[I

    .line 254
    #@fe
    .line 255
    iput-object v0, p0, Lax/c3/a1;->o:[Lax/k3/m0$a;

    .line 256
    #@100
    .line 257
    iput-object p3, p0, Lax/c3/a1;->j:[J

    .line 258
    #@102
    .line 259
    iput v2, p0, Lax/c3/a1;->r:I

    .line 260
    #@104
    .line 261
    iput p1, p0, Lax/c3/a1;->i:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 262
    #@106
    .line 263
    :cond_6
    monitor-exit p0

    #@107
    .line 264
    return-void

    #@108
    .line 265
    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@109
    .line 266
    throw p1
.end method

.method private k(J)I
    .locals 5

    #@0
    .line 1
    iget v0, p0, Lax/c3/a1;->p:I

    .line 2
    #@2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    #@4
    .line 5
    invoke-direct {p0, v1}, Lax/c3/a1;->B(I)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    :cond_0
    :goto_0
    iget v2, p0, Lax/c3/a1;->s:I

    .line 10
    #@a
    .line 11
    if-le v0, v2, :cond_1

    .line 12
    #@c
    .line 13
    iget-object v2, p0, Lax/c3/a1;->n:[J

    .line 14
    #@e
    .line 15
    aget-wide v3, v2, v1

    .line 16
    #@10
    .line 17
    cmp-long v2, v3, p1

    .line 18
    #@12
    .line 19
    if-ltz v2, :cond_1

    .line 20
    #@14
    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 22
    #@16
    .line 23
    add-int/lit8 v1, v1, -0x1

    .line 24
    #@18
    .line 25
    const/4 v2, -0x1

    #@19
    .line 26
    if-ne v1, v2, :cond_0

    .line 27
    #@1b
    .line 28
    iget v1, p0, Lax/c3/a1;->i:I

    .line 29
    #@1d
    .line 30
    add-int/lit8 v1, v1, -0x1

    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :cond_1
    return v0
.end method

.method public static l(Lax/g3/b;Lax/v2/l;Lax/v2/k$a;)Lax/c3/a1;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/a1;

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
    check-cast p1, Lax/v2/l;

    .line 8
    #@8
    .line 9
    invoke-static {p2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    check-cast p2, Lax/v2/k$a;

    .line 14
    #@e
    .line 15
    invoke-direct {v0, p0, p1, p2}, Lax/c3/a1;-><init>(Lax/g3/b;Lax/v2/l;Lax/v2/k$a;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-object v0
.end method

.method private declared-synchronized m(JZZ)J
    .locals 10

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget v0, p0, Lax/c3/a1;->p:I

    .line 3
    #@3
    .line 4
    const-wide/16 v1, -0x1

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    #@7
    .line 8
    iget-object v3, p0, Lax/c3/a1;->n:[J

    .line 9
    #@9
    .line 10
    iget v5, p0, Lax/c3/a1;->r:I

    .line 11
    #@b
    .line 12
    aget-wide v6, v3, v5

    .line 13
    #@d
    .line 14
    cmp-long v3, p1, v6

    .line 15
    #@f
    .line 16
    if-gez v3, :cond_0

    .line 17
    #@11
    .line 18
    goto :goto_1

    #@12
    .line 19
    :cond_0
    if-eqz p4, :cond_1

    .line 20
    #@14
    .line 21
    iget p4, p0, Lax/c3/a1;->s:I

    .line 22
    #@16
    .line 23
    if-eq p4, v0, :cond_1

    .line 24
    #@18
    .line 25
    add-int/lit8 v0, p4, 0x1

    .line 26
    #@1a
    .line 27
    :cond_1
    move-object v4, p0

    #@1b
    .line 28
    move-wide v7, p1

    #@1c
    .line 29
    move v9, p3

    #@1d
    .line 30
    move v6, v0

    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catchall_0
    move-exception v0

    #@20
    .line 33
    move-object p1, v0

    #@21
    .line 34
    goto :goto_2

    #@22
    .line 35
    :goto_0
    invoke-direct/range {v4 .. v9}, Lax/c3/a1;->u(IIJZ)I

    .line 36
    .line 37
    #@25
    .line 38
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@26
    .line 39
    const/4 p2, -0x1

    #@27
    .line 40
    if-ne p1, p2, :cond_2

    .line 41
    #@29
    .line 42
    monitor-exit p0

    #@2a
    .line 43
    return-wide v1

    #@2b
    .line 44
    :cond_2
    :try_start_1
    invoke-direct {p0, p1}, Lax/c3/a1;->o(I)J

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-wide p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@2f
    .line 48
    monitor-exit p0

    #@30
    .line 49
    return-wide p1

    #@31
    .line 50
    :cond_3
    :goto_1
    monitor-exit p0

    #@32
    .line 51
    return-wide v1

    #@33
    .line 52
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@34
    .line 53
    throw p1
.end method

.method private declared-synchronized n()J
    .locals 2

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget v0, p0, Lax/c3/a1;->p:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    #@3
    .line 4
    if-nez v0, :cond_0

    .line 5
    #@5
    .line 6
    monitor-exit p0

    #@6
    .line 7
    const-wide/16 v0, -0x1

    .line 8
    #@8
    .line 9
    return-wide v0

    #@9
    .line 10
    :cond_0
    :try_start_1
    invoke-direct {p0, v0}, Lax/c3/a1;->o(I)J

    .line 11
    .line 12
    #@c
    .line 13
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@d
    .line 14
    monitor-exit p0

    #@e
    .line 15
    return-wide v0

    #@f
    .line 16
    :catchall_0
    move-exception v0

    #@10
    .line 17
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@11
    .line 18
    throw v0
.end method

.method private o(I)J
    .locals 5

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/a1;->u:J

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p1}, Lax/c3/a1;->z(I)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v2

    #@6
    .line 7
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v0

    #@a
    .line 11
    iput-wide v0, p0, Lax/c3/a1;->u:J

    .line 12
    #@c
    .line 13
    iget v0, p0, Lax/c3/a1;->p:I

    .line 14
    #@e
    .line 15
    sub-int/2addr v0, p1

    #@f
    .line 16
    iput v0, p0, Lax/c3/a1;->p:I

    .line 17
    #@11
    .line 18
    iget v0, p0, Lax/c3/a1;->q:I

    .line 19
    #@13
    .line 20
    add-int/2addr v0, p1

    #@14
    .line 21
    iput v0, p0, Lax/c3/a1;->q:I

    .line 22
    #@16
    .line 23
    iget v1, p0, Lax/c3/a1;->r:I

    .line 24
    #@18
    .line 25
    add-int/2addr v1, p1

    #@19
    .line 26
    iput v1, p0, Lax/c3/a1;->r:I

    .line 27
    #@1b
    .line 28
    iget v2, p0, Lax/c3/a1;->i:I

    .line 29
    #@1d
    .line 30
    if-lt v1, v2, :cond_0

    .line 31
    #@1f
    .line 32
    sub-int/2addr v1, v2

    #@20
    .line 33
    iput v1, p0, Lax/c3/a1;->r:I

    .line 34
    #@22
    .line 35
    :cond_0
    iget v1, p0, Lax/c3/a1;->s:I

    .line 36
    #@24
    .line 37
    sub-int/2addr v1, p1

    #@25
    .line 38
    iput v1, p0, Lax/c3/a1;->s:I

    .line 39
    #@27
    .line 40
    if-gez v1, :cond_1

    .line 41
    #@29
    .line 42
    const/4 p1, 0x0

    #@2a
    .line 43
    iput p1, p0, Lax/c3/a1;->s:I

    .line 44
    #@2c
    .line 45
    :cond_1
    iget-object p1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 46
    #@2e
    .line 47
    invoke-virtual {p1, v0}, Lax/c3/h1;->d(I)V

    .line 48
    .line 49
    #@31
    .line 50
    iget p1, p0, Lax/c3/a1;->p:I

    .line 51
    #@33
    .line 52
    if-nez p1, :cond_3

    .line 53
    #@35
    .line 54
    iget p1, p0, Lax/c3/a1;->r:I

    .line 55
    #@37
    .line 56
    if-nez p1, :cond_2

    .line 57
    #@39
    .line 58
    iget p1, p0, Lax/c3/a1;->i:I

    .line 59
    #@3b
    .line 60
    :cond_2
    add-int/lit8 p1, p1, -0x1

    .line 61
    #@3d
    .line 62
    iget-object v0, p0, Lax/c3/a1;->k:[J

    .line 63
    #@3f
    .line 64
    aget-wide v1, v0, p1

    .line 65
    #@41
    .line 66
    iget-object v0, p0, Lax/c3/a1;->l:[I

    .line 67
    #@43
    .line 68
    aget p1, v0, p1

    .line 69
    #@45
    .line 70
    int-to-long v3, p1

    #@46
    .line 71
    add-long/2addr v1, v3

    #@47
    .line 72
    return-wide v1

    #@48
    .line 73
    :cond_3
    iget-object p1, p0, Lax/c3/a1;->k:[J

    .line 74
    #@4a
    .line 75
    iget v0, p0, Lax/c3/a1;->r:I

    .line 76
    #@4c
    .line 77
    aget-wide v0, p1, v0

    .line 78
    #@4e
    .line 79
    return-wide v0
.end method

.method private r(I)J
    .locals 8

    #@0
    .line 1
    invoke-virtual {p0}, Lax/c3/a1;->E()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    sub-int/2addr v0, p1

    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    const/4 v2, 0x1

    #@7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    #@9
    .line 10
    iget v3, p0, Lax/c3/a1;->p:I

    .line 11
    #@b
    .line 12
    iget v4, p0, Lax/c3/a1;->s:I

    .line 13
    #@d
    .line 14
    sub-int/2addr v3, v4

    #@e
    .line 15
    if-gt v0, v3, :cond_0

    .line 16
    #@10
    .line 17
    const/4 v3, 0x1

    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :cond_0
    const/4 v3, 0x0

    #@13
    .line 20
    :goto_0
    invoke-static {v3}, Lax/m2/a;->a(Z)V

    .line 21
    .line 22
    #@16
    .line 23
    iget v3, p0, Lax/c3/a1;->p:I

    .line 24
    #@18
    .line 25
    sub-int/2addr v3, v0

    #@19
    .line 26
    iput v3, p0, Lax/c3/a1;->p:I

    .line 27
    #@1b
    .line 28
    iget-wide v4, p0, Lax/c3/a1;->u:J

    .line 29
    #@1d
    .line 30
    invoke-direct {p0, v3}, Lax/c3/a1;->z(I)J

    .line 31
    .line 32
    #@20
    .line 33
    move-result-wide v6

    #@21
    .line 34
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 35
    .line 36
    #@24
    .line 37
    move-result-wide v3

    #@25
    .line 38
    iput-wide v3, p0, Lax/c3/a1;->v:J

    .line 39
    #@27
    .line 40
    if-nez v0, :cond_1

    .line 41
    #@29
    .line 42
    iget-boolean v0, p0, Lax/c3/a1;->w:Z

    .line 43
    #@2b
    .line 44
    if-eqz v0, :cond_1

    .line 45
    #@2d
    .line 46
    const/4 v1, 0x1

    #@2e
    .line 47
    :cond_1
    iput-boolean v1, p0, Lax/c3/a1;->w:Z

    .line 48
    #@30
    .line 49
    iget-object v0, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 50
    #@32
    .line 51
    invoke-virtual {v0, p1}, Lax/c3/h1;->c(I)V

    .line 52
    .line 53
    #@35
    .line 54
    iget p1, p0, Lax/c3/a1;->p:I

    .line 55
    #@37
    .line 56
    if-eqz p1, :cond_2

    .line 57
    #@39
    .line 58
    sub-int/2addr p1, v2

    #@3a
    .line 59
    invoke-direct {p0, p1}, Lax/c3/a1;->B(I)I

    .line 60
    .line 61
    #@3d
    .line 62
    move-result p1

    #@3e
    .line 63
    iget-object v0, p0, Lax/c3/a1;->k:[J

    .line 64
    #@40
    .line 65
    aget-wide v1, v0, p1

    .line 66
    #@42
    .line 67
    iget-object v0, p0, Lax/c3/a1;->l:[I

    .line 68
    #@44
    .line 69
    aget p1, v0, p1

    .line 70
    #@46
    .line 71
    int-to-long v3, p1

    #@47
    .line 72
    add-long/2addr v1, v3

    #@48
    .line 73
    return-wide v1

    #@49
    .line 74
    :cond_2
    const-wide/16 v0, 0x0

    .line 75
    #@4b
    .line 76
    return-wide v0
.end method

.method private t(IIJZ)I
    .locals 5

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    :goto_0
    if-ge v1, p2, :cond_2

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/c3/a1;->n:[J

    .line 6
    #@6
    .line 7
    aget-wide v3, v2, p1

    .line 8
    #@8
    .line 9
    cmp-long v2, v3, p3

    .line 10
    #@a
    .line 11
    if-ltz v2, :cond_0

    .line 12
    #@c
    .line 13
    return v1

    #@d
    .line 14
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 15
    #@f
    .line 16
    iget v2, p0, Lax/c3/a1;->i:I

    .line 17
    #@11
    .line 18
    if-ne p1, v2, :cond_1

    .line 19
    #@13
    .line 20
    const/4 p1, 0x0

    #@14
    .line 21
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_2
    if-eqz p5, :cond_3

    .line 25
    #@19
    .line 26
    return p2

    #@1a
    .line 27
    :cond_3
    const/4 p1, -0x1

    #@1b
    .line 28
    return p1
.end method

.method private u(IIJZ)I
    .locals 6

    #@0
    .line 1
    const/4 v0, -0x1

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    const/4 v2, 0x0

    #@3
    .line 4
    :goto_0
    if-ge v2, p2, :cond_4

    .line 5
    #@5
    .line 6
    iget-object v3, p0, Lax/c3/a1;->n:[J

    .line 7
    #@7
    .line 8
    aget-wide v4, v3, p1

    .line 9
    #@9
    .line 10
    cmp-long v3, v4, p3

    .line 11
    #@b
    .line 12
    if-gtz v3, :cond_4

    .line 13
    #@d
    .line 14
    if-eqz p5, :cond_0

    .line 15
    #@f
    .line 16
    iget-object v3, p0, Lax/c3/a1;->m:[I

    .line 17
    #@11
    .line 18
    aget v3, v3, p1

    .line 19
    #@13
    .line 20
    and-int/lit8 v3, v3, 0x1

    .line 21
    #@15
    .line 22
    if-eqz v3, :cond_2

    .line 23
    #@17
    .line 24
    :cond_0
    cmp-long v0, v4, p3

    .line 25
    #@19
    .line 26
    if-nez v0, :cond_1

    .line 27
    #@1b
    .line 28
    return v2

    #@1c
    .line 29
    :cond_1
    move v0, v2

    #@1d
    .line 30
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 31
    #@1f
    .line 32
    iget v3, p0, Lax/c3/a1;->i:I

    .line 33
    #@21
    .line 34
    if-ne p1, v3, :cond_3

    .line 35
    #@23
    .line 36
    const/4 p1, 0x0

    #@24
    .line 37
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_4
    return v0
.end method

.method private z(I)J
    .locals 7

    #@0
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 2
    #@2
    .line 3
    if-nez p1, :cond_0

    .line 4
    #@4
    .line 5
    return-wide v0

    #@5
    .line 6
    :cond_0
    add-int/lit8 v2, p1, -0x1

    .line 7
    #@7
    .line 8
    invoke-direct {p0, v2}, Lax/c3/a1;->B(I)I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v2

    #@b
    .line 12
    const/4 v3, 0x0

    #@c
    .line 13
    :goto_0
    if-ge v3, p1, :cond_3

    .line 14
    #@e
    .line 15
    iget-object v4, p0, Lax/c3/a1;->n:[J

    .line 16
    #@10
    .line 17
    aget-wide v5, v4, v2

    .line 18
    #@12
    .line 19
    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 20
    .line 21
    #@15
    .line 22
    move-result-wide v0

    #@16
    .line 23
    iget-object v4, p0, Lax/c3/a1;->m:[I

    .line 24
    #@18
    .line 25
    aget v4, v4, v2

    .line 26
    #@1a
    .line 27
    and-int/lit8 v4, v4, 0x1

    .line 28
    #@1c
    .line 29
    if-eqz v4, :cond_1

    .line 30
    #@1e
    .line 31
    return-wide v0

    #@1f
    .line 32
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 33
    #@21
    .line 34
    const/4 v4, -0x1

    #@22
    .line 35
    if-ne v2, v4, :cond_2

    .line 36
    #@24
    .line 37
    iget v2, p0, Lax/c3/a1;->i:I

    .line 38
    #@26
    .line 39
    add-int/lit8 v2, v2, -0x1

    .line 40
    #@28
    .line 41
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 42
    #@2a
    .line 43
    goto :goto_0

    #@2b
    .line 44
    :cond_3
    return-wide v0
.end method


# virtual methods
.method public final A()I
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/a1;->q:I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/c3/a1;->s:I

    .line 4
    #@4
    .line 5
    add-int/2addr v0, v1

    #@5
    .line 6
    return v0
.end method

.method public final declared-synchronized C(JZ)I
    .locals 8

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget v0, p0, Lax/c3/a1;->s:I

    .line 3
    #@3
    .line 4
    invoke-direct {p0, v0}, Lax/c3/a1;->B(I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v2

    #@7
    .line 8
    invoke-direct {p0}, Lax/c3/a1;->F()Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    const/4 v7, 0x0

    #@c
    .line 13
    if-eqz v0, :cond_0

    .line 14
    #@e
    .line 15
    iget-object v0, p0, Lax/c3/a1;->n:[J

    .line 16
    #@10
    .line 17
    aget-wide v3, v0, v2

    .line 18
    #@12
    .line 19
    cmp-long v0, p1, v3

    .line 20
    #@14
    .line 21
    if-gez v0, :cond_1

    .line 22
    #@16
    .line 23
    :cond_0
    move-object v1, p0

    #@17
    .line 24
    goto :goto_1

    #@18
    .line 25
    :cond_1
    iget-wide v0, p0, Lax/c3/a1;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 26
    #@1a
    .line 27
    cmp-long v3, p1, v0

    .line 28
    #@1c
    .line 29
    if-lez v3, :cond_2

    .line 30
    #@1e
    .line 31
    if-eqz p3, :cond_2

    .line 32
    #@20
    .line 33
    :try_start_1
    iget p1, p0, Lax/c3/a1;->p:I

    .line 34
    #@22
    .line 35
    iget p2, p0, Lax/c3/a1;->s:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    #@24
    .line 37
    sub-int/2addr p1, p2

    #@25
    .line 38
    monitor-exit p0

    #@26
    .line 39
    return p1

    #@27
    .line 40
    :catchall_0
    move-exception v0

    #@28
    .line 41
    move-object p1, v0

    #@29
    .line 42
    move-object v1, p0

    #@2a
    .line 43
    goto :goto_2

    #@2b
    .line 44
    :cond_2
    :try_start_2
    iget p3, p0, Lax/c3/a1;->p:I

    .line 45
    #@2d
    .line 46
    iget v0, p0, Lax/c3/a1;->s:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 47
    #@2f
    .line 48
    sub-int v3, p3, v0

    .line 49
    #@31
    .line 50
    const/4 v6, 0x1

    #@32
    .line 51
    move-object v1, p0

    #@33
    .line 52
    move-wide v4, p1

    #@34
    .line 53
    :try_start_3
    invoke-direct/range {v1 .. v6}, Lax/c3/a1;->u(IIJZ)I

    .line 54
    .line 55
    #@37
    .line 56
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    #@38
    .line 57
    const/4 p2, -0x1

    #@39
    .line 58
    if-ne p1, p2, :cond_3

    .line 59
    #@3b
    .line 60
    monitor-exit p0

    #@3c
    .line 61
    return v7

    #@3d
    .line 62
    :cond_3
    monitor-exit p0

    #@3e
    .line 63
    return p1

    #@3f
    .line 64
    :catchall_1
    move-exception v0

    #@40
    .line 65
    :goto_0
    move-object p1, v0

    #@41
    .line 66
    goto :goto_2

    #@42
    .line 67
    :catchall_2
    move-exception v0

    #@43
    .line 68
    move-object v1, p0

    #@44
    .line 69
    goto :goto_0

    #@45
    .line 70
    :goto_1
    monitor-exit p0

    #@46
    .line 71
    return v7

    #@47
    .line 72
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    #@48
    .line 73
    throw p1
.end method

.method public final declared-synchronized D()Lax/j2/s;
    .locals 1

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-boolean v0, p0, Lax/c3/a1;->y:Z

    .line 3
    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v0, 0x0

    #@6
    .line 7
    goto :goto_0

    #@7
    .line 8
    :cond_0
    iget-object v0, p0, Lax/c3/a1;->B:Lax/j2/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    #@9
    .line 10
    :goto_0
    monitor-exit p0

    #@a
    .line 11
    return-object v0

    #@b
    .line 12
    :catchall_0
    move-exception v0

    #@c
    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@d
    .line 14
    throw v0
.end method

.method public final E()I
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/a1;->q:I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/c3/a1;->p:I

    .line 4
    #@4
    .line 5
    add-int/2addr v0, v1

    #@5
    .line 6
    return v0
.end method

.method public final G()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-boolean v0, p0, Lax/c3/a1;->z:Z

    .line 3
    #@3
    .line 4
    return-void
.end method

.method public final declared-synchronized H()Z
    .locals 1

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-boolean v0, p0, Lax/c3/a1;->w:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    #@3
    .line 4
    monitor-exit p0

    #@4
    .line 5
    return v0

    #@5
    .line 6
    :catchall_0
    move-exception v0

    #@6
    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@7
    .line 8
    throw v0
.end method

.method public declared-synchronized I(Z)Z
    .locals 2

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    invoke-direct {p0}, Lax/c3/a1;->F()Z

    .line 3
    .line 4
    #@4
    .line 5
    move-result v0

    #@5
    .line 6
    const/4 v1, 0x1

    #@6
    .line 7
    if-nez v0, :cond_2

    .line 8
    #@8
    .line 9
    if-nez p1, :cond_1

    .line 10
    #@a
    .line 11
    iget-boolean p1, p0, Lax/c3/a1;->w:Z

    .line 12
    #@c
    .line 13
    if-nez p1, :cond_1

    .line 14
    #@e
    .line 15
    iget-object p1, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 16
    #@10
    .line 17
    if-eqz p1, :cond_0

    .line 18
    #@12
    .line 19
    iget-object v0, p0, Lax/c3/a1;->g:Lax/j2/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    #@14
    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :catchall_0
    move-exception p1

    #@18
    .line 25
    goto :goto_1

    #@19
    .line 26
    :cond_0
    const/4 v1, 0x0

    #@1a
    .line 27
    :cond_1
    :goto_0
    monitor-exit p0

    #@1b
    .line 28
    return v1

    #@1c
    .line 29
    :cond_2
    :try_start_1
    iget-object p1, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 30
    #@1e
    .line 31
    invoke-virtual {p0}, Lax/c3/a1;->A()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result v0

    #@22
    .line 35
    invoke-virtual {p1, v0}, Lax/c3/h1;->e(I)Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p1

    #@26
    .line 39
    check-cast p1, Lax/c3/a1$c;

    .line 40
    #@28
    .line 41
    iget-object p1, p1, Lax/c3/a1$c;->a:Lax/j2/s;

    .line 42
    #@2a
    .line 43
    iget-object v0, p0, Lax/c3/a1;->g:Lax/j2/s;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    #@2c
    .line 45
    if-eq p1, v0, :cond_3

    .line 46
    #@2e
    .line 47
    monitor-exit p0

    #@2f
    .line 48
    return v1

    #@30
    .line 49
    :cond_3
    :try_start_2
    iget p1, p0, Lax/c3/a1;->s:I

    .line 50
    #@32
    .line 51
    invoke-direct {p0, p1}, Lax/c3/a1;->B(I)I

    .line 52
    .line 53
    #@35
    .line 54
    move-result p1

    #@36
    .line 55
    invoke-direct {p0, p1}, Lax/c3/a1;->K(I)Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@3a
    .line 59
    monitor-exit p0

    #@3b
    .line 60
    return p1

    #@3c
    .line 61
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@3d
    .line 62
    throw p1
.end method

.method public L()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    #@4
    .line 5
    invoke-interface {v0}, Lax/v2/j;->getState()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    const/4 v1, 0x1

    #@9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    iget-object v0, p0, Lax/c3/a1;->h:Lax/v2/j;

    .line 14
    #@e
    .line 15
    invoke-interface {v0}, Lax/v2/j;->g()Lax/v2/j$a;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    check-cast v0, Lax/v2/j$a;

    .line 24
    #@18
    .line 25
    throw v0

    #@19
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public final declared-synchronized O()J
    .locals 2

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget v0, p0, Lax/c3/a1;->s:I

    .line 3
    #@3
    .line 4
    invoke-direct {p0, v0}, Lax/c3/a1;->B(I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v0

    #@7
    .line 8
    invoke-direct {p0}, Lax/c3/a1;->F()Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v1

    #@b
    .line 12
    if-eqz v1, :cond_0

    .line 13
    #@d
    .line 14
    iget-object v1, p0, Lax/c3/a1;->j:[J

    .line 15
    #@f
    .line 16
    aget-wide v0, v1, v0

    .line 17
    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :catchall_0
    move-exception v0

    #@13
    .line 20
    goto :goto_1

    #@14
    .line 21
    :cond_0
    iget-wide v0, p0, Lax/c3/a1;->C:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    #@16
    .line 23
    :goto_0
    monitor-exit p0

    #@17
    .line 24
    return-wide v0

    #@18
    .line 25
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@19
    .line 26
    throw v0
.end method

.method public P()V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Lax/c3/a1;->q()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Lax/c3/a1;->S()V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method

.method public Q(Lax/s2/p;Lax/p2/g;IZ)I
    .locals 9

    #@0
    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    const/4 v2, 0x1

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v6, 0x1

    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    const/4 v6, 0x0

    #@9
    .line 10
    :goto_0
    iget-object v8, p0, Lax/c3/a1;->b:Lax/c3/a1$b;

    .line 11
    #@b
    .line 12
    move-object v3, p0

    #@c
    .line 13
    move-object v4, p1

    #@d
    .line 14
    move-object v5, p2

    #@e
    .line 15
    move v7, p4

    #@f
    .line 16
    invoke-direct/range {v3 .. v8}, Lax/c3/a1;->N(Lax/s2/p;Lax/p2/g;ZZLax/c3/a1$b;)I

    .line 17
    .line 18
    #@12
    .line 19
    move-result p1

    #@13
    .line 20
    const/4 p2, -0x4

    #@14
    .line 21
    if-ne p1, p2, :cond_4

    .line 22
    #@16
    .line 23
    invoke-virtual {v5}, Lax/p2/a;->n()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result p2

    #@1a
    .line 27
    if-nez p2, :cond_4

    .line 28
    #@1c
    .line 29
    and-int/lit8 p2, p3, 0x1

    .line 30
    #@1e
    .line 31
    if-eqz p2, :cond_1

    .line 32
    #@20
    .line 33
    const/4 v1, 0x1

    #@21
    .line 34
    :cond_1
    and-int/lit8 p2, p3, 0x4

    .line 35
    #@23
    .line 36
    if-nez p2, :cond_3

    .line 37
    #@25
    .line 38
    iget-object p2, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 39
    #@27
    .line 40
    if-eqz v1, :cond_2

    .line 41
    #@29
    .line 42
    iget-object p3, p0, Lax/c3/a1;->b:Lax/c3/a1$b;

    .line 43
    #@2b
    .line 44
    invoke-virtual {p2, v5, p3}, Lax/c3/y0;->f(Lax/p2/g;Lax/c3/a1$b;)V

    .line 45
    .line 46
    #@2e
    .line 47
    goto :goto_1

    #@2f
    .line 48
    :cond_2
    iget-object p3, p0, Lax/c3/a1;->b:Lax/c3/a1$b;

    .line 49
    #@31
    .line 50
    invoke-virtual {p2, v5, p3}, Lax/c3/y0;->m(Lax/p2/g;Lax/c3/a1$b;)V

    .line 51
    .line 52
    #@34
    .line 53
    :cond_3
    :goto_1
    if-nez v1, :cond_4

    .line 54
    #@36
    .line 55
    iget p2, p0, Lax/c3/a1;->s:I

    .line 56
    #@38
    .line 57
    add-int/2addr p2, v2

    #@39
    .line 58
    iput p2, p0, Lax/c3/a1;->s:I

    .line 59
    #@3b
    .line 60
    :cond_4
    return p1
.end method

.method public R()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    invoke-virtual {p0, v0}, Lax/c3/a1;->U(Z)V

    .line 3
    .line 4
    #@4
    .line 5
    invoke-direct {p0}, Lax/c3/a1;->S()V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final T()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    invoke-virtual {p0, v0}, Lax/c3/a1;->U(Z)V

    .line 3
    .line 4
    #@4
    .line 5
    return-void
.end method

.method public U(Z)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c3/y0;->n()V

    .line 4
    .line 5
    #@5
    .line 6
    const/4 v0, 0x0

    #@6
    .line 7
    iput v0, p0, Lax/c3/a1;->p:I

    .line 8
    #@8
    .line 9
    iput v0, p0, Lax/c3/a1;->q:I

    .line 10
    #@a
    .line 11
    iput v0, p0, Lax/c3/a1;->r:I

    .line 12
    #@c
    .line 13
    iput v0, p0, Lax/c3/a1;->s:I

    .line 14
    #@e
    .line 15
    const/4 v1, 0x1

    #@f
    .line 16
    iput-boolean v1, p0, Lax/c3/a1;->x:Z

    .line 17
    #@11
    .line 18
    const-wide/high16 v2, -0x8000000000000000L

    .line 19
    #@13
    .line 20
    iput-wide v2, p0, Lax/c3/a1;->t:J

    .line 21
    #@15
    .line 22
    iput-wide v2, p0, Lax/c3/a1;->u:J

    .line 23
    #@17
    .line 24
    iput-wide v2, p0, Lax/c3/a1;->v:J

    .line 25
    #@19
    .line 26
    iput-boolean v0, p0, Lax/c3/a1;->w:Z

    .line 27
    #@1b
    .line 28
    iget-object v0, p0, Lax/c3/a1;->c:Lax/c3/h1;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v0}, Lax/c3/h1;->b()V

    .line 31
    .line 32
    #@20
    .line 33
    if-eqz p1, :cond_0

    .line 34
    #@22
    .line 35
    const/4 p1, 0x0

    #@23
    .line 36
    iput-object p1, p0, Lax/c3/a1;->A:Lax/j2/s;

    .line 37
    #@25
    .line 38
    iput-object p1, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 39
    #@27
    .line 40
    iput-boolean v1, p0, Lax/c3/a1;->y:Z

    .line 41
    #@29
    .line 42
    iput-boolean v1, p0, Lax/c3/a1;->D:Z

    .line 43
    #@2b
    .line 44
    :cond_0
    return-void
.end method

.method public final declared-synchronized W(I)Z
    .locals 3

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    invoke-direct {p0}, Lax/c3/a1;->V()V

    .line 3
    .line 4
    #@4
    .line 5
    iget v0, p0, Lax/c3/a1;->q:I

    .line 6
    #@6
    .line 7
    if-lt p1, v0, :cond_1

    .line 8
    #@8
    .line 9
    iget v1, p0, Lax/c3/a1;->p:I

    .line 10
    #@a
    .line 11
    add-int/2addr v1, v0

    #@b
    .line 12
    if-le p1, v1, :cond_0

    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    const-wide/high16 v1, -0x8000000000000000L

    .line 16
    #@10
    .line 17
    iput-wide v1, p0, Lax/c3/a1;->t:J

    .line 18
    #@12
    .line 19
    sub-int/2addr p1, v0

    #@13
    .line 20
    iput p1, p0, Lax/c3/a1;->s:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    #@15
    .line 22
    monitor-exit p0

    #@16
    .line 23
    const/4 p1, 0x1

    #@17
    .line 24
    return p1

    #@18
    .line 25
    :catchall_0
    move-exception p1

    #@19
    .line 26
    goto :goto_1

    #@1a
    .line 27
    :cond_1
    :goto_0
    monitor-exit p0

    #@1b
    .line 28
    const/4 p1, 0x0

    #@1c
    .line 29
    return p1

    #@1d
    .line 30
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@1e
    .line 31
    throw p1
.end method

.method public final declared-synchronized X(JZ)Z
    .locals 8

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    invoke-direct {p0}, Lax/c3/a1;->V()V

    .line 3
    .line 4
    #@4
    .line 5
    iget v0, p0, Lax/c3/a1;->s:I

    .line 6
    #@6
    .line 7
    invoke-direct {p0, v0}, Lax/c3/a1;->B(I)I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v2

    #@a
    .line 11
    invoke-direct {p0}, Lax/c3/a1;->F()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v0

    #@e
    .line 15
    const/4 v7, 0x0

    #@f
    .line 16
    if-eqz v0, :cond_3

    .line 17
    #@11
    .line 18
    iget-object v0, p0, Lax/c3/a1;->n:[J

    .line 19
    #@13
    .line 20
    aget-wide v3, v0, v2

    .line 21
    #@15
    .line 22
    cmp-long v0, p1, v3

    .line 23
    #@17
    .line 24
    if-ltz v0, :cond_3

    .line 25
    #@19
    .line 26
    iget-wide v0, p0, Lax/c3/a1;->v:J

    .line 27
    #@1b
    .line 28
    cmp-long v3, p1, v0

    .line 29
    #@1d
    .line 30
    if-lez v3, :cond_0

    .line 31
    #@1f
    .line 32
    if-nez p3, :cond_0

    .line 33
    #@21
    .line 34
    goto :goto_1

    #@22
    .line 35
    :cond_0
    iget-boolean v0, p0, Lax/c3/a1;->D:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    #@24
    .line 37
    iget v1, p0, Lax/c3/a1;->p:I

    .line 38
    #@26
    .line 39
    if-eqz v0, :cond_1

    .line 40
    #@28
    .line 41
    :try_start_1
    iget v0, p0, Lax/c3/a1;->s:I

    .line 42
    #@2a
    .line 43
    sub-int v3, v1, v0

    .line 44
    #@2c
    .line 45
    move-object v1, p0

    #@2d
    .line 46
    move-wide v4, p1

    #@2e
    .line 47
    move v6, p3

    #@2f
    .line 48
    invoke-direct/range {v1 .. v6}, Lax/c3/a1;->t(IIJZ)I

    .line 49
    .line 50
    #@32
    .line 51
    move-result p1

    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :catchall_0
    move-exception v0

    #@35
    .line 54
    move-object p1, v0

    #@36
    .line 55
    goto :goto_2

    #@37
    .line 56
    :cond_1
    move-wide v4, p1

    #@38
    .line 57
    iget p1, p0, Lax/c3/a1;->s:I

    .line 58
    #@3a
    .line 59
    sub-int v3, v1, p1

    .line 60
    #@3c
    .line 61
    const/4 v6, 0x1

    #@3d
    .line 62
    move-object v1, p0

    #@3e
    .line 63
    invoke-direct/range {v1 .. v6}, Lax/c3/a1;->u(IIJZ)I

    .line 64
    .line 65
    #@41
    .line 66
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@42
    .line 67
    :goto_0
    const/4 p2, -0x1

    #@43
    .line 68
    if-ne p1, p2, :cond_2

    .line 69
    #@45
    .line 70
    monitor-exit p0

    #@46
    .line 71
    return v7

    #@47
    .line 72
    :cond_2
    :try_start_2
    iput-wide v4, p0, Lax/c3/a1;->t:J

    .line 73
    #@49
    .line 74
    iget p2, p0, Lax/c3/a1;->s:I

    .line 75
    #@4b
    .line 76
    add-int/2addr p2, p1

    #@4c
    .line 77
    iput p2, p0, Lax/c3/a1;->s:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    #@4e
    .line 79
    monitor-exit p0

    #@4f
    .line 80
    const/4 p1, 0x1

    #@50
    .line 81
    return p1

    #@51
    .line 82
    :cond_3
    :goto_1
    monitor-exit p0

    #@52
    .line 83
    return v7

    #@53
    .line 84
    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@54
    .line 85
    throw p1
.end method

.method public final Y(J)V
    .locals 3

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/a1;->F:J

    .line 2
    #@2
    .line 3
    cmp-long v2, v0, p1

    .line 4
    #@4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    #@6
    .line 7
    iput-wide p1, p0, Lax/c3/a1;->F:J

    .line 8
    #@8
    .line 9
    invoke-virtual {p0}, Lax/c3/a1;->G()V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public final Z(J)V
    .locals 0

    #@0
    .line 1
    iput-wide p1, p0, Lax/c3/a1;->t:J

    .line 2
    #@2
    .line 3
    return-void
.end method

.method public final a(Lax/j2/s;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/c3/a1;->v(Lax/j2/s;)Lax/j2/s;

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
    iput-boolean v1, p0, Lax/c3/a1;->z:Z

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/c3/a1;->A:Lax/j2/s;

    .line 9
    #@9
    .line 10
    invoke-direct {p0, v0}, Lax/c3/a1;->a0(Lax/j2/s;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p1

    #@d
    .line 14
    iget-object v1, p0, Lax/c3/a1;->f:Lax/c3/a1$d;

    .line 15
    #@f
    .line 16
    if-eqz v1, :cond_0

    .line 17
    #@11
    .line 18
    if-eqz p1, :cond_0

    .line 19
    #@13
    .line 20
    invoke-interface {v1, v0}, Lax/c3/a1$d;->p(Lax/j2/s;)V

    .line 21
    .line 22
    #@16
    .line 23
    :cond_0
    return-void
.end method

.method public final b(Lax/j2/h;IZI)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object p4, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 2
    #@2
    .line 3
    invoke-virtual {p4, p1, p2, p3}, Lax/c3/y0;->p(Lax/j2/h;IZ)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    return p1
.end method

.method public final b0(Lax/c3/a1$d;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/a1;->f:Lax/c3/a1$d;

    .line 2
    #@2
    .line 3
    return-void
.end method

.method public final c(J)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final declared-synchronized c0(I)V
    .locals 2

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    if-ltz p1, :cond_0

    .line 3
    #@3
    .line 4
    :try_start_0
    iget v0, p0, Lax/c3/a1;->s:I

    .line 5
    #@5
    .line 6
    add-int/2addr v0, p1

    #@6
    .line 7
    iget v1, p0, Lax/c3/a1;->p:I

    .line 8
    #@8
    .line 9
    if-gt v0, v1, :cond_0

    .line 10
    #@a
    .line 11
    const/4 v0, 0x1

    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :catchall_0
    move-exception p1

    #@d
    .line 14
    goto :goto_1

    #@e
    .line 15
    :cond_0
    const/4 v0, 0x0

    #@f
    .line 16
    :goto_0
    invoke-static {v0}, Lax/m2/a;->a(Z)V

    .line 17
    .line 18
    #@12
    .line 19
    iget v0, p0, Lax/c3/a1;->s:I

    .line 20
    #@14
    .line 21
    add-int/2addr v0, p1

    #@15
    .line 22
    iput v0, p0, Lax/c3/a1;->s:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    #@17
    .line 24
    monitor-exit p0

    #@18
    .line 25
    return-void

    #@19
    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@1a
    .line 27
    throw p1
.end method

.method public d(JIIILax/k3/m0$a;)V
    .locals 12

    #@0
    .line 1
    iget-boolean v1, p0, Lax/c3/a1;->z:Z

    .line 2
    #@2
    .line 3
    if-eqz v1, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/c3/a1;->A:Lax/j2/s;

    .line 6
    #@6
    .line 7
    invoke-static {v1}, Lax/m2/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    check-cast v1, Lax/j2/s;

    .line 12
    #@c
    .line 13
    invoke-virtual {p0, v1}, Lax/c3/a1;->a(Lax/j2/s;)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    and-int/lit8 v1, p3, 0x1

    .line 17
    #@11
    .line 18
    const/4 v2, 0x0

    #@12
    .line 19
    const/4 v3, 0x1

    #@13
    .line 20
    if-eqz v1, :cond_1

    .line 21
    #@15
    .line 22
    const/4 v4, 0x1

    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_1
    const/4 v4, 0x0

    #@18
    .line 25
    :goto_0
    iget-boolean v5, p0, Lax/c3/a1;->x:Z

    .line 26
    #@1a
    .line 27
    if-eqz v5, :cond_3

    .line 28
    #@1c
    .line 29
    if-nez v4, :cond_2

    .line 30
    #@1e
    .line 31
    goto :goto_2

    #@1f
    .line 32
    :cond_2
    iput-boolean v2, p0, Lax/c3/a1;->x:Z

    .line 33
    #@21
    .line 34
    :cond_3
    iget-wide v5, p0, Lax/c3/a1;->F:J

    .line 35
    #@23
    .line 36
    add-long/2addr v5, p1

    #@24
    .line 37
    iget-boolean v7, p0, Lax/c3/a1;->D:Z

    .line 38
    #@26
    .line 39
    if-eqz v7, :cond_6

    .line 40
    #@28
    .line 41
    iget-wide v7, p0, Lax/c3/a1;->t:J

    .line 42
    #@2a
    .line 43
    cmp-long v9, v5, v7

    .line 44
    #@2c
    .line 45
    if-gez v9, :cond_4

    .line 46
    #@2e
    .line 47
    goto :goto_2

    #@2f
    .line 48
    :cond_4
    if-nez v1, :cond_6

    .line 49
    #@31
    .line 50
    iget-boolean v1, p0, Lax/c3/a1;->E:Z

    .line 51
    #@33
    .line 52
    if-nez v1, :cond_5

    .line 53
    #@35
    .line 54
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    #@37
    .line 56
    const-string v7, "Overriding unexpected non-sync sample for format: "

    .line 57
    #@39
    .line 58
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v7, p0, Lax/c3/a1;->B:Lax/j2/s;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    #@41
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v1

    #@45
    .line 70
    const-string v7, "SampleQueue"

    .line 71
    #@47
    .line 72
    invoke-static {v7, v1}, Lax/m2/s;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    #@4a
    .line 75
    iput-boolean v3, p0, Lax/c3/a1;->E:Z

    .line 76
    #@4c
    .line 77
    :cond_5
    or-int/lit8 v1, p3, 0x1

    .line 78
    #@4e
    .line 79
    move v3, v1

    #@4f
    .line 80
    goto :goto_1

    #@50
    .line 81
    :cond_6
    move v3, p3

    #@51
    .line 82
    :goto_1
    iget-boolean v1, p0, Lax/c3/a1;->G:Z

    .line 83
    #@53
    .line 84
    if-eqz v1, :cond_9

    .line 85
    #@55
    .line 86
    if-eqz v4, :cond_8

    .line 87
    #@57
    .line 88
    invoke-direct {p0, v5, v6}, Lax/c3/a1;->i(J)Z

    .line 89
    .line 90
    #@5a
    .line 91
    move-result v1

    #@5b
    .line 92
    if-nez v1, :cond_7

    .line 93
    #@5d
    .line 94
    goto :goto_2

    #@5e
    .line 95
    :cond_7
    iput-boolean v2, p0, Lax/c3/a1;->G:Z

    .line 96
    #@60
    .line 97
    goto :goto_3

    #@61
    .line 98
    :cond_8
    :goto_2
    return-void

    #@62
    .line 99
    :cond_9
    :goto_3
    iget-object v1, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 100
    #@64
    .line 101
    invoke-virtual {v1}, Lax/c3/y0;->e()J

    .line 102
    .line 103
    #@67
    .line 104
    move-result-wide v1

    #@68
    .line 105
    move/from16 v4, p4

    .line 106
    #@6a
    .line 107
    int-to-long v7, v4

    #@6b
    .line 108
    sub-long/2addr v1, v7

    #@6c
    .line 109
    move/from16 v7, p5

    .line 110
    #@6e
    .line 111
    int-to-long v7, v7

    #@6f
    .line 112
    sub-long/2addr v1, v7

    #@70
    .line 113
    move-wide v10, v5

    #@71
    .line 114
    move v6, v4

    #@72
    .line 115
    move-wide v4, v1

    #@73
    .line 116
    move-wide v1, v10

    #@74
    .line 117
    move-object v0, p0

    #@75
    .line 118
    move-object/from16 v7, p6

    .line 119
    #@77
    .line 120
    invoke-direct/range {v0 .. v7}, Lax/c3/a1;->j(JIJILax/k3/m0$a;)V

    .line 121
    .line 122
    #@7a
    .line 123
    return-void
.end method

.method public final d0(J)V
    .locals 0

    #@0
    .line 1
    iput-wide p1, p0, Lax/c3/a1;->C:J

    .line 2
    #@2
    .line 3
    return-void
.end method

.method public final e(Lax/j2/h;IZ)I
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    invoke-interface {p0, p1, p2, p3, v0}, Lax/k3/m0;->b(Lax/j2/h;IZI)I

    .line 3
    .line 4
    #@4
    .line 5
    move-result p1

    #@5
    .line 6
    return p1
.end method

.method public final e0()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-boolean v0, p0, Lax/c3/a1;->G:Z

    .line 3
    #@3
    .line 4
    return-void
.end method

.method public final f(Lax/m2/a0;II)V
    .locals 0

    #@0
    .line 1
    iget-object p3, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 2
    #@2
    .line 3
    invoke-virtual {p3, p1, p2}, Lax/c3/y0;->q(Lax/m2/a0;I)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public final g(Lax/m2/a0;I)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    invoke-interface {p0, p1, p2, v0}, Lax/k3/m0;->f(Lax/m2/a0;II)V

    .line 3
    .line 4
    #@4
    .line 5
    return-void
.end method

.method public final p(JZZ)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lax/c3/a1;->m(JZZ)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide p1

    #@6
    .line 7
    invoke-virtual {v0, p1, p2}, Lax/c3/y0;->b(J)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method

.method public final q()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Lax/c3/a1;->n()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v1

    #@6
    .line 7
    invoke-virtual {v0, v1, v2}, Lax/c3/y0;->b(J)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method

.method public final s(I)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a1;->a:Lax/c3/y0;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p1}, Lax/c3/a1;->r(I)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v1

    #@6
    .line 7
    invoke-virtual {v0, v1, v2}, Lax/c3/y0;->c(J)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method

.method public v(Lax/j2/s;)Lax/j2/s;
    .locals 5

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/a1;->F:J

    .line 2
    #@2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    #@4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    #@6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    #@8
    .line 9
    iget-wide v0, p1, Lax/j2/s;->t:J

    .line 10
    #@a
    .line 11
    const-wide v2, 0x7fffffffffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    #@f
    .line 16
    cmp-long v4, v0, v2

    .line 17
    #@11
    .line 18
    if-eqz v4, :cond_0

    .line 19
    #@13
    .line 20
    invoke-virtual {p1}, Lax/j2/s;->b()Lax/j2/s$b;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    iget-wide v1, p1, Lax/j2/s;->t:J

    .line 25
    #@19
    .line 26
    iget-wide v3, p0, Lax/c3/a1;->F:J

    .line 27
    #@1b
    .line 28
    add-long/2addr v1, v3

    #@1c
    .line 29
    invoke-virtual {v0, v1, v2}, Lax/j2/s$b;->C0(J)Lax/j2/s$b;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p1

    #@20
    .line 33
    invoke-virtual {p1}, Lax/j2/s$b;->P()Lax/j2/s;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    :cond_0
    return-object p1
.end method

.method public final w()I
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/c3/a1;->q:I

    .line 2
    #@2
    .line 3
    return v0
.end method

.method public final declared-synchronized x()J
    .locals 2

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-wide v0, p0, Lax/c3/a1;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    #@3
    .line 4
    monitor-exit p0

    #@4
    .line 5
    return-wide v0

    #@5
    .line 6
    :catchall_0
    move-exception v0

    #@6
    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@7
    .line 8
    throw v0
.end method

.method public final declared-synchronized y()J
    .locals 4

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-wide v0, p0, Lax/c3/a1;->u:J

    .line 3
    #@3
    .line 4
    iget v2, p0, Lax/c3/a1;->s:I

    .line 5
    #@5
    .line 6
    invoke-direct {p0, v2}, Lax/c3/a1;->z(I)J

    .line 7
    .line 8
    #@8
    .line 9
    move-result-wide v2

    #@9
    .line 10
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 11
    .line 12
    #@c
    .line 13
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@d
    .line 14
    monitor-exit p0

    #@e
    .line 15
    return-wide v0

    #@f
    .line 16
    :catchall_0
    move-exception v0

    #@10
    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@11
    .line 18
    throw v0
.end method
