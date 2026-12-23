# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 6 methods • 1 annotations • max 15 registers

.class public final Lax/c3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/c1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/i$a;
    }
.end annotation


# instance fields
.field private X:J

.field private final q:Lax/nf/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/nf/x<",
            "Lax/c3/i$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lax/c3/c1;",
            ">;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {}, Lax/nf/x;->p()Lax/nf/x$a;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v1

    #@b
    .line 12
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 13
    .line 14
    #@e
    .line 15
    move-result v2

    #@f
    .line 16
    const/4 v3, 0x0

    #@10
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    #@12
    .line 19
    const/4 v1, 0x1

    #@13
    .line 20
    goto :goto_0

    #@14
    .line 21
    :cond_0
    const/4 v1, 0x0

    #@15
    .line 22
    :goto_0
    invoke-static {v1}, Lax/m2/a;->a(Z)V

    .line 23
    .line 24
    #@18
    .line 25
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v1

    #@1c
    .line 29
    if-ge v3, v1, :cond_1

    .line 30
    #@1e
    .line 31
    new-instance v1, Lax/c3/i$a;

    .line 32
    #@20
    .line 33
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v2

    #@24
    .line 37
    check-cast v2, Lax/c3/c1;

    .line 38
    #@26
    .line 39
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v4

    #@2a
    .line 43
    check-cast v4, Ljava/util/List;

    .line 44
    #@2c
    .line 45
    invoke-direct {v1, v2, v4}, Lax/c3/i$a;-><init>(Lax/c3/c1;Ljava/util/List;)V

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {v0, v1}, Lax/nf/x$a;->h(Ljava/lang/Object;)Lax/nf/x$a;

    .line 49
    .line 50
    #@32
    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 52
    #@34
    .line 53
    goto :goto_1

    #@35
    .line 54
    :cond_1
    invoke-virtual {v0}, Lax/nf/x$a;->k()Lax/nf/x;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p1

    #@39
    .line 58
    iput-object p1, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 59
    #@3b
    .line 60
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 61
    .line 62
    .line 63
    .line 64
    #@40
    .line 65
    iput-wide p1, p0, Lax/c3/i;->X:J

    .line 66
    #@42
    .line 67
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/d1;)Z
    .locals 13

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    :cond_0
    invoke-virtual {p0}, Lax/c3/i;->b()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v2

    #@6
    .line 7
    const-wide/high16 v4, -0x8000000000000000L

    .line 8
    #@8
    .line 9
    cmp-long v6, v2, v4

    .line 10
    #@a
    .line 11
    if-nez v6, :cond_1

    .line 12
    #@c
    .line 13
    return v1

    #@d
    .line 14
    :cond_1
    const/4 v6, 0x0

    #@e
    .line 15
    const/4 v7, 0x0

    #@f
    .line 16
    :goto_0
    iget-object v8, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 17
    #@11
    .line 18
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 19
    .line 20
    #@14
    .line 21
    move-result v8

    #@15
    .line 22
    if-ge v6, v8, :cond_5

    .line 23
    #@17
    .line 24
    iget-object v8, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 25
    #@19
    .line 26
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v8

    #@1d
    .line 30
    check-cast v8, Lax/c3/i$a;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v8}, Lax/c3/i$a;->b()J

    .line 33
    .line 34
    #@22
    .line 35
    move-result-wide v8

    #@23
    .line 36
    cmp-long v10, v8, v4

    .line 37
    #@25
    .line 38
    if-eqz v10, :cond_2

    .line 39
    #@27
    .line 40
    iget-wide v10, p1, Landroidx/media3/exoplayer/d1;->a:J

    .line 41
    #@29
    .line 42
    cmp-long v12, v8, v10

    .line 43
    #@2b
    .line 44
    if-gtz v12, :cond_2

    .line 45
    #@2d
    .line 46
    const/4 v10, 0x1

    #@2e
    .line 47
    goto :goto_1

    #@2f
    .line 48
    :cond_2
    const/4 v10, 0x0

    #@30
    .line 49
    :goto_1
    cmp-long v11, v8, v2

    .line 50
    #@32
    .line 51
    if-eqz v11, :cond_3

    .line 52
    #@34
    .line 53
    if-eqz v10, :cond_4

    .line 54
    #@36
    .line 55
    :cond_3
    iget-object v8, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 56
    #@38
    .line 57
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v8

    #@3c
    .line 61
    check-cast v8, Lax/c3/i$a;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v8, p1}, Lax/c3/i$a;->a(Landroidx/media3/exoplayer/d1;)Z

    .line 64
    .line 65
    #@41
    .line 66
    move-result v8

    #@42
    .line 67
    or-int/2addr v7, v8

    #@43
    .line 68
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 69
    #@45
    .line 70
    goto :goto_0

    #@46
    .line 71
    :cond_5
    or-int/2addr v1, v7

    #@47
    .line 72
    if-nez v7, :cond_0

    .line 73
    #@49
    .line 74
    return v1
.end method

.method public b()J
    .locals 10

    #@0
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    move-wide v3, v0

    #@7
    .line 8
    :goto_0
    iget-object v5, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 9
    #@9
    .line 10
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v5

    #@d
    .line 14
    const-wide/high16 v6, -0x8000000000000000L

    .line 15
    #@f
    .line 16
    if-ge v2, v5, :cond_1

    .line 17
    #@11
    .line 18
    iget-object v5, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 19
    #@13
    .line 20
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v5

    #@17
    .line 24
    check-cast v5, Lax/c3/i$a;

    .line 25
    #@19
    .line 26
    invoke-virtual {v5}, Lax/c3/i$a;->b()J

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-wide v8

    #@1d
    .line 30
    cmp-long v5, v8, v6

    .line 31
    #@1f
    .line 32
    if-eqz v5, :cond_0

    .line 33
    #@21
    .line 34
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 35
    .line 36
    #@24
    .line 37
    move-result-wide v3

    #@25
    .line 38
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 39
    #@27
    .line 40
    goto :goto_0

    #@28
    .line 41
    :cond_1
    cmp-long v2, v3, v0

    .line 42
    #@2a
    .line 43
    if-nez v2, :cond_2

    .line 44
    #@2c
    .line 45
    return-wide v6

    #@2d
    .line 46
    :cond_2
    return-wide v3
.end method

.method public c()Z
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    :goto_0
    iget-object v2, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 4
    #@4
    .line 5
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v2

    #@8
    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    #@a
    .line 11
    iget-object v2, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 12
    #@c
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v2

    #@10
    .line 17
    check-cast v2, Lax/c3/i$a;

    .line 18
    #@12
    .line 19
    invoke-virtual {v2}, Lax/c3/i$a;->c()Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v2

    #@16
    .line 23
    if-eqz v2, :cond_0

    .line 24
    #@18
    .line 25
    const/4 v0, 0x1

    #@19
    .line 26
    return v0

    #@1a
    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_1
    return v0
.end method

.method public d()J
    .locals 14

    #@0
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    move-wide v3, v0

    #@7
    .line 8
    move-wide v5, v3

    #@8
    .line 9
    :goto_0
    iget-object v7, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 10
    #@a
    .line 11
    invoke-virtual {v7}, Ljava/util/AbstractCollection;->size()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result v7

    #@e
    .line 15
    const-wide/high16 v8, -0x8000000000000000L

    .line 16
    #@10
    .line 17
    if-ge v2, v7, :cond_3

    .line 18
    #@12
    .line 19
    iget-object v7, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 20
    #@14
    .line 21
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v7

    #@18
    .line 25
    check-cast v7, Lax/c3/i$a;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v7}, Lax/c3/i$a;->d()J

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-wide v10

    #@1e
    .line 31
    invoke-virtual {v7}, Lax/c3/i$a;->f()Lax/nf/x;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v12

    #@22
    .line 35
    const/4 v13, 0x1

    #@23
    .line 36
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v13

    #@27
    .line 40
    invoke-virtual {v12, v13}, Lax/nf/x;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v12

    #@2b
    .line 44
    if-nez v12, :cond_0

    .line 45
    #@2d
    .line 46
    invoke-virtual {v7}, Lax/c3/i$a;->f()Lax/nf/x;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v12

    #@31
    .line 50
    const/4 v13, 0x2

    #@32
    .line 51
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v13

    #@36
    .line 55
    invoke-virtual {v12, v13}, Lax/nf/x;->contains(Ljava/lang/Object;)Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v12

    #@3a
    .line 59
    if-nez v12, :cond_0

    .line 60
    #@3c
    .line 61
    invoke-virtual {v7}, Lax/c3/i$a;->f()Lax/nf/x;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v7

    #@40
    .line 65
    const/4 v12, 0x4

    #@41
    .line 66
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v12

    #@45
    .line 70
    invoke-virtual {v7, v12}, Lax/nf/x;->contains(Ljava/lang/Object;)Z

    .line 71
    .line 72
    #@48
    .line 73
    move-result v7

    #@49
    .line 74
    if-eqz v7, :cond_1

    .line 75
    #@4b
    .line 76
    :cond_0
    cmp-long v7, v10, v8

    .line 77
    #@4d
    .line 78
    if-eqz v7, :cond_1

    .line 79
    #@4f
    .line 80
    invoke-static {v3, v4, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 81
    .line 82
    #@52
    .line 83
    move-result-wide v3

    #@53
    .line 84
    :cond_1
    cmp-long v7, v10, v8

    .line 85
    #@55
    .line 86
    if-eqz v7, :cond_2

    .line 87
    #@57
    .line 88
    invoke-static {v5, v6, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-wide v5

    #@5b
    .line 92
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 93
    #@5d
    .line 94
    goto :goto_0

    #@5e
    .line 95
    :cond_3
    cmp-long v2, v3, v0

    .line 96
    #@60
    .line 97
    if-eqz v2, :cond_4

    .line 98
    #@62
    .line 99
    iput-wide v3, p0, Lax/c3/i;->X:J

    .line 100
    #@64
    .line 101
    return-wide v3

    #@65
    .line 102
    :cond_4
    cmp-long v2, v5, v0

    .line 103
    #@67
    .line 104
    if-eqz v2, :cond_6

    .line 105
    #@69
    .line 106
    iget-wide v0, p0, Lax/c3/i;->X:J

    .line 107
    #@6b
    .line 108
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 109
    .line 110
    .line 111
    .line 112
    #@70
    .line 113
    cmp-long v4, v0, v2

    .line 114
    #@72
    .line 115
    if-eqz v4, :cond_5

    .line 116
    #@74
    .line 117
    return-wide v0

    #@75
    .line 118
    :cond_5
    return-wide v5

    #@76
    .line 119
    :cond_6
    return-wide v8
.end method

.method public e(J)V
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    iget-object v1, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 3
    #@3
    .line 4
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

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
    iget-object v1, p0, Lax/c3/i;->q:Lax/nf/x;

    .line 11
    #@b
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    check-cast v1, Lax/c3/i$a;

    .line 17
    #@11
    .line 18
    invoke-virtual {v1, p1, p2}, Lax/c3/i$a;->e(J)V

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
    return-void
.end method
