# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 22 methods • 0 annotations • max 29 registers

.class public synthetic Lax/bd/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final synthetic X:Lax/bd/m0;

.field public static final synthetic Y:Lax/bd/m0;

.field public static final synthetic Z:Lax/bd/m0;

.field public static final synthetic n0:Lax/bd/m0;

.field public static final synthetic o0:Lax/bd/m0;

.field public static final synthetic p0:Lax/bd/m0;

.field public static final synthetic q0:Lax/bd/m0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/m0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/m0;->X:Lax/bd/m0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/m0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/m0;->Y:Lax/bd/m0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/m0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/m0;->Z:Lax/bd/m0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/m0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/m0;->n0:Lax/bd/m0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/m0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/m0;->o0:Lax/bd/m0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/m0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/m0;->p0:Lax/bd/m0;

    .line 48
    #@30
    .line 49
    new-instance v0, Lax/bd/m0;

    .line 50
    #@32
    .line 51
    const/4 v1, 0x6

    #@33
    .line 52
    invoke-direct {v0, v1}, Lax/bd/m0;-><init>(B)V

    .line 53
    .line 54
    #@36
    .line 55
    sput-object v0, Lax/bd/m0;->q0:Lax/bd/m0;

    .line 56
    #@38
    .line 57
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/m0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static b(Ljava/lang/StringBuilder;Ljava/lang/Object;Lax/wp/l;)V
    .locals 0

    #@0
    .line 1
    if-eqz p2, :cond_0

    .line 2
    #@2
    .line 3
    invoke-interface {p2, p1}, Lax/wp/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    check-cast p1, Ljava/lang/CharSequence;

    .line 8
    #@8
    .line 9
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 10
    .line 11
    #@b
    .line 12
    return-void

    #@c
    .line 13
    :cond_0
    if-nez p1, :cond_1

    .line 14
    #@e
    .line 15
    const/4 p2, 0x1

    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_1
    instance-of p2, p1, Ljava/lang/CharSequence;

    .line 18
    #@12
    .line 19
    :goto_0
    if-eqz p2, :cond_2

    .line 20
    #@14
    .line 21
    check-cast p1, Ljava/lang/CharSequence;

    .line 22
    #@16
    .line 23
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 24
    .line 25
    #@19
    .line 26
    return-void

    #@1a
    .line 27
    :cond_2
    instance-of p2, p1, Ljava/lang/Character;

    .line 28
    #@1c
    .line 29
    if-eqz p2, :cond_3

    .line 30
    #@1e
    .line 31
    check-cast p1, Ljava/lang/Character;

    .line 32
    #@20
    .line 33
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 34
    .line 35
    #@23
    .line 36
    move-result p1

    #@24
    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 38
    .line 39
    #@27
    .line 40
    return-void

    #@28
    .line 41
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object p1

    #@2c
    .line 45
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 46
    .line 47
    #@2f
    .line 48
    return-void
.end method

.method public static c(FFF)F
    .locals 1

    #@0
    .line 1
    cmpg-float v0, p0, p1

    .line 2
    #@2
    .line 3
    if-gez v0, :cond_0

    .line 4
    #@4
    .line 5
    return p1

    #@5
    .line 6
    :cond_0
    cmpl-float p1, p0, p2

    .line 7
    #@7
    .line 8
    if-lez p1, :cond_1

    .line 9
    #@9
    .line 10
    return p2

    #@a
    .line 11
    :cond_1
    return p0
.end method

.method public static d(III)I
    .locals 0

    #@0
    .line 1
    if-ge p0, p1, :cond_0

    .line 2
    #@2
    .line 3
    return p1

    #@3
    .line 4
    :cond_0
    if-le p0, p2, :cond_1

    .line 5
    #@5
    .line 6
    return p2

    #@6
    .line 7
    :cond_1
    return p0
.end method

.method public static e(Landroid/animation/AnimatorSet;Ljava/util/ArrayList;)V
    .locals 10

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    #@6
    .line 7
    const/4 v3, 0x0

    #@7
    .line 8
    const/4 v4, 0x0

    #@8
    .line 9
    :goto_0
    if-ge v4, v0, :cond_0

    .line 10
    #@a
    .line 11
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v5

    #@e
    .line 15
    check-cast v5, Landroid/animation/Animator;

    .line 16
    #@10
    .line 17
    invoke-virtual {v5}, Landroid/animation/Animator;->getStartDelay()J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide v6

    #@14
    .line 21
    invoke-virtual {v5}, Landroid/animation/Animator;->getDuration()J

    .line 22
    .line 23
    #@17
    .line 24
    move-result-wide v8

    #@18
    .line 25
    add-long/2addr v8, v6

    #@19
    .line 26
    invoke-static {v1, v2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-wide v1

    #@1d
    .line 30
    add-int/lit8 v4, v4, 0x1

    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :cond_0
    filled-new-array {v3, v3}, [I

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {p1, v3, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 45
    .line 46
    #@2e
    .line 47
    invoke-virtual {p0, p1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 48
    .line 49
    #@31
    .line 50
    return-void
.end method

.method public static final f(Landroid/database/Cursor;)Ljava/util/List;
    .locals 10

    #@0
    .line 1
    const-string v0, "id"

    .line 2
    #@2
    .line 3
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    const-string v1, "seq"

    .line 8
    #@8
    .line 9
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    const-string v2, "from"

    .line 14
    #@e
    .line 15
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v2

    #@12
    .line 19
    const-string v3, "to"

    .line 20
    #@14
    .line 21
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 22
    .line 23
    #@17
    .line 24
    move-result v3

    #@18
    .line 25
    new-instance v4, Lax/lp/b;

    .line 26
    #@1a
    .line 27
    const/4 v5, 0x0

    #@1b
    .line 28
    invoke-direct {v4, v5}, Lax/lp/b;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    #@1e
    .line 31
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v5

    #@22
    .line 35
    if-eqz v5, :cond_0

    .line 36
    #@24
    .line 37
    new-instance v5, Lax/g5/b$c;

    .line 38
    #@26
    .line 39
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 40
    .line 41
    #@29
    .line 42
    move-result v6

    #@2a
    .line 43
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v7

    #@2e
    .line 47
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v8

    #@32
    .line 51
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    #@35
    .line 54
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v9

    #@39
    .line 58
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    #@3c
    .line 61
    invoke-direct {v5, v6, v7, v8, v9}, Lax/g5/b$c;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    #@3f
    .line 64
    invoke-virtual {v4, v5}, Lax/lp/b;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    #@42
    .line 67
    goto :goto_0

    #@43
    .line 68
    :cond_0
    invoke-virtual {v4}, Lax/lp/b;->l()V

    .line 69
    .line 70
    #@46
    .line 71
    const/4 p0, 0x1

    #@47
    .line 72
    iput-boolean p0, v4, Lax/lp/b;->Y:Z

    .line 73
    #@49
    .line 74
    iget v0, v4, Lax/lp/b;->X:I

    .line 75
    #@4b
    .line 76
    if-lez v0, :cond_1

    .line 77
    #@4d
    .line 78
    goto :goto_1

    #@4e
    .line 79
    :cond_1
    sget-object v4, Lax/lp/b;->Z:Lax/lp/b;

    .line 80
    #@50
    .line 81
    :goto_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    #@53
    .line 84
    invoke-virtual {v4}, Lax/lp/b;->g()I

    .line 85
    .line 86
    #@56
    .line 87
    move-result v0

    #@57
    .line 88
    if-gt v0, p0, :cond_2

    .line 89
    #@59
    .line 90
    invoke-static {v4}, Lax/kp/p;->H(Ljava/lang/Iterable;)Ljava/util/List;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object p0

    #@5d
    .line 94
    return-object p0

    #@5e
    .line 95
    :cond_2
    const/4 v0, 0x0

    #@5f
    .line 96
    new-array v0, v0, [Ljava/lang/Comparable;

    .line 97
    #@61
    .line 98
    invoke-virtual {v4, v0}, Lax/lp/b;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v0

    #@65
    .line 102
    move-object v1, v0

    #@66
    .line 103
    check-cast v1, [Ljava/lang/Comparable;

    .line 104
    #@68
    .line 105
    array-length v2, v1

    #@69
    .line 106
    if-le v2, p0, :cond_3

    .line 107
    #@6b
    .line 108
    invoke-static {v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 109
    .line 110
    #@6e
    .line 111
    :cond_3
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object p0

    #@72
    .line 115
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    #@75
    .line 118
    return-object p0
.end method

.method public static final g(Lax/j5/b;Ljava/lang/String;Z)Lax/g5/b$d;
    .locals 10

    #@0
    .line 1
    const-string v0, "PRAGMA index_xinfo(`"

    .line 2
    #@2
    .line 3
    const-string v1, "`)"

    .line 4
    #@4
    .line 5
    invoke-static {v0, p1, v1}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    new-instance v1, Lax/i5/a;

    .line 10
    #@a
    .line 11
    invoke-direct {v1, v0}, Lax/i5/a;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p0, v1}, Lax/j5/b;->X(Lax/i5/e;)Landroid/database/Cursor;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p0

    #@11
    .line 18
    :try_start_0
    const-string v0, "seqno"

    .line 19
    #@13
    .line 20
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 21
    .line 22
    #@16
    .line 23
    move-result v0

    #@17
    .line 24
    const-string v1, "cid"

    .line 25
    #@19
    .line 26
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v1

    #@1d
    .line 30
    const-string v2, "name"

    .line 31
    #@1f
    .line 32
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v2

    #@23
    .line 36
    const-string v3, "desc"

    .line 37
    #@25
    .line 38
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 39
    .line 40
    #@28
    .line 41
    move-result v3

    #@29
    .line 42
    const/4 v4, -0x1

    #@2a
    .line 43
    if-eq v0, v4, :cond_4

    .line 44
    #@2c
    .line 45
    if-eq v1, v4, :cond_4

    .line 46
    #@2e
    .line 47
    if-eq v2, v4, :cond_4

    .line 48
    #@30
    .line 49
    if-ne v3, v4, :cond_0

    .line 50
    #@32
    .line 51
    goto :goto_2

    #@33
    .line 52
    :cond_0
    new-instance v4, Ljava/util/TreeMap;

    .line 53
    #@35
    .line 54
    invoke-direct {v4}, Ljava/util/TreeMap;-><init>()V

    .line 55
    .line 56
    #@38
    .line 57
    new-instance v5, Ljava/util/TreeMap;

    .line 58
    #@3a
    .line 59
    invoke-direct {v5}, Ljava/util/TreeMap;-><init>()V

    .line 60
    .line 61
    #@3d
    .line 62
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result v6

    #@41
    .line 66
    if-eqz v6, :cond_3

    .line 67
    #@43
    .line 68
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 69
    .line 70
    #@46
    .line 71
    move-result v6

    #@47
    .line 72
    if-gez v6, :cond_1

    .line 73
    #@49
    .line 74
    goto :goto_0

    #@4a
    .line 75
    :cond_1
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 76
    .line 77
    #@4d
    .line 78
    move-result v6

    #@4e
    .line 79
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v7

    #@52
    .line 83
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 84
    .line 85
    #@55
    .line 86
    move-result v8

    #@56
    .line 87
    if-lez v8, :cond_2

    .line 88
    #@58
    .line 89
    const-string v8, "DESC"

    .line 90
    #@5a
    .line 91
    goto :goto_1

    #@5b
    .line 92
    :catchall_0
    move-exception p1

    #@5c
    .line 93
    goto :goto_3

    #@5d
    .line 94
    :cond_2
    const-string v8, "ASC"

    .line 95
    #@5f
    .line 96
    :goto_1
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v9

    #@63
    .line 100
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    #@66
    .line 103
    invoke-virtual {v4, v9, v7}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    #@69
    .line 106
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object v6

    #@6d
    .line 110
    invoke-virtual {v5, v6, v8}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    #@70
    .line 113
    goto :goto_0

    #@71
    .line 114
    :cond_3
    invoke-virtual {v4}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v0

    #@75
    .line 118
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    #@78
    .line 121
    invoke-static {v0}, Lax/kp/p;->H(Ljava/lang/Iterable;)Ljava/util/List;

    .line 122
    .line 123
    #@7b
    .line 124
    move-result-object v0

    #@7c
    .line 125
    invoke-virtual {v5}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object v1

    #@80
    .line 129
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    #@83
    .line 132
    invoke-static {v1}, Lax/kp/p;->H(Ljava/lang/Iterable;)Ljava/util/List;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object v1

    #@87
    .line 136
    new-instance v2, Lax/g5/b$d;

    .line 137
    #@89
    .line 138
    invoke-direct {v2, p1, p2, v0, v1}, Lax/g5/b$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 139
    .line 140
    #@8c
    .line 141
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 142
    .line 143
    #@8f
    .line 144
    return-object v2

    #@90
    .line 145
    :cond_4
    :goto_2
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 146
    .line 147
    #@93
    .line 148
    const/4 p0, 0x0

    #@94
    .line 149
    return-object p0

    #@95
    .line 150
    :goto_3
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@96
    .line 151
    :catchall_1
    move-exception p2

    #@97
    .line 152
    invoke-static {p0, p1}, Lax/a0/c;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 153
    .line 154
    #@9a
    .line 155
    throw p2
.end method

.method public static final h(JJLjava/lang/String;J)J
    .locals 22

    #@0
    .line 1
    move-wide/from16 v0, p2

    .line 2
    #@2
    .line 3
    move-object/from16 v2, p4

    .line 4
    #@4
    .line 5
    move-wide/from16 v3, p5

    .line 6
    #@6
    .line 7
    sget v5, Lax/lq/x;->a:I

    .line 8
    #@8
    .line 9
    const/4 v5, 0x0

    #@9
    .line 10
    :try_start_0
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v6
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :catch_0
    nop

    #@f
    .line 16
    move-object v6, v5

    #@10
    .line 17
    :goto_0
    if-nez v6, :cond_0

    .line 18
    #@12
    .line 19
    return-wide p0

    #@13
    .line 20
    :cond_0
    const/16 v7, 0xa

    .line 21
    #@15
    .line 22
    invoke-static {v7}, Lax/gq/f0;->a(I)V

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v8

    #@1c
    .line 29
    if-nez v8, :cond_1

    .line 30
    #@1e
    .line 31
    goto/16 :goto_3

    .line 32
    #@20
    .line 33
    :cond_1
    const/4 v9, 0x0

    #@21
    .line 34
    invoke-virtual {v6, v9}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    #@24
    .line 37
    move-result v10

    #@25
    .line 38
    const/16 v11, 0x30

    .line 39
    #@27
    .line 40
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    #@2c
    .line 45
    if-ge v10, v11, :cond_5

    .line 46
    #@2e
    .line 47
    const/4 v11, 0x1

    #@2f
    .line 48
    if-ne v8, v11, :cond_2

    .line 49
    #@31
    .line 50
    goto :goto_3

    #@32
    .line 51
    :cond_2
    const/16 v14, 0x2b

    .line 52
    #@34
    .line 53
    if-eq v10, v14, :cond_4

    .line 54
    #@36
    .line 55
    const/16 v9, 0x2d

    .line 56
    #@38
    .line 57
    if-eq v10, v9, :cond_3

    .line 58
    #@3a
    .line 59
    goto :goto_3

    #@3b
    .line 60
    :cond_3
    const-wide/high16 v12, -0x8000000000000000L

    .line 61
    #@3d
    .line 62
    const/4 v9, 0x1

    #@3e
    .line 63
    goto :goto_1

    #@3f
    .line 64
    :cond_4
    const/4 v9, 0x1

    #@40
    .line 65
    :cond_5
    const/4 v11, 0x0

    #@41
    .line 66
    :goto_1
    const-wide/16 v16, 0x0

    .line 67
    #@43
    .line 68
    move-wide/from16 v14, v16

    .line 69
    #@45
    .line 70
    const-wide p0, -0x38e38e38e38e38eL    # -2.772000429909333E291

    .line 71
    .line 72
    .line 73
    .line 74
    #@4a
    .line 75
    const-wide v16, -0x38e38e38e38e38eL    # -2.772000429909333E291

    .line 76
    .line 77
    .line 78
    .line 79
    #@4f
    .line 80
    :goto_2
    if-ge v9, v8, :cond_9

    .line 81
    #@51
    .line 82
    invoke-virtual {v6, v9}, Ljava/lang/String;->charAt(I)C

    .line 83
    .line 84
    #@54
    .line 85
    move-result v10

    #@55
    .line 86
    invoke-static {v10, v7}, Ljava/lang/Character;->digit(II)I

    .line 87
    .line 88
    #@58
    .line 89
    move-result v10

    #@59
    .line 90
    if-gez v10, :cond_6

    .line 91
    #@5b
    .line 92
    goto :goto_3

    #@5c
    .line 93
    :cond_6
    const-wide/16 v18, 0xa

    .line 94
    #@5e
    .line 95
    cmp-long v20, v14, v16

    .line 96
    #@60
    .line 97
    if-gez v20, :cond_7

    .line 98
    #@62
    .line 99
    cmp-long v20, v16, p0

    .line 100
    #@64
    .line 101
    if-nez v20, :cond_b

    .line 102
    #@66
    .line 103
    div-long v16, v12, v18

    .line 104
    #@68
    .line 105
    cmp-long v20, v14, v16

    .line 106
    #@6a
    .line 107
    if-gez v20, :cond_7

    .line 108
    #@6c
    .line 109
    goto :goto_3

    #@6d
    .line 110
    :cond_7
    mul-long v14, v14, v18

    .line 111
    #@6f
    .line 112
    move/from16 v19, v8

    .line 113
    #@71
    .line 114
    int-to-long v7, v10

    #@72
    .line 115
    add-long v20, v12, v7

    .line 116
    #@74
    .line 117
    cmp-long v10, v14, v20

    .line 118
    #@76
    .line 119
    if-gez v10, :cond_8

    .line 120
    #@78
    .line 121
    goto :goto_3

    #@79
    .line 122
    :cond_8
    sub-long/2addr v14, v7

    #@7a
    .line 123
    add-int/lit8 v9, v9, 0x1

    .line 124
    #@7c
    .line 125
    move/from16 v8, v19

    .line 126
    #@7e
    .line 127
    const/16 v7, 0xa

    .line 128
    #@80
    .line 129
    goto :goto_2

    #@81
    .line 130
    :cond_9
    if-eqz v11, :cond_a

    .line 131
    #@83
    .line 132
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object v5

    #@87
    .line 136
    goto :goto_3

    #@88
    .line 137
    :cond_a
    neg-long v7, v14

    #@89
    .line 138
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-object v5

    #@8d
    .line 142
    :cond_b
    :goto_3
    const/16 v7, 0x27

    .line 143
    #@8f
    .line 144
    const-string v8, "System property \'"

    .line 145
    #@91
    .line 146
    if-eqz v5, :cond_d

    .line 147
    #@93
    .line 148
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 149
    .line 150
    #@96
    .line 151
    move-result-wide v5

    #@97
    .line 152
    cmp-long v9, v0, v5

    .line 153
    #@99
    .line 154
    if-gtz v9, :cond_c

    .line 155
    #@9b
    .line 156
    cmp-long v9, v5, v3

    .line 157
    #@9d
    .line 158
    if-gtz v9, :cond_c

    .line 159
    #@9f
    .line 160
    return-wide v5

    #@a0
    .line 161
    :cond_c
    new-instance v9, Ljava/lang/IllegalStateException;

    .line 162
    #@a2
    .line 163
    new-instance v10, Ljava/lang/StringBuilder;

    .line 164
    #@a4
    .line 165
    invoke-direct {v10, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    #@a7
    .line 168
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    #@aa
    .line 171
    const-string v2, "\' should be in range "

    .line 172
    #@ac
    .line 173
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    #@af
    .line 176
    invoke-virtual {v10, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    #@b2
    .line 179
    const-string v0, ".."

    .line 180
    #@b4
    .line 181
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    #@b7
    .line 184
    invoke-virtual {v10, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    #@ba
    .line 187
    const-string v0, ", but is \'"

    .line 188
    #@bc
    .line 189
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    #@bf
    .line 192
    invoke-virtual {v10, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    #@c2
    .line 195
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    #@c5
    .line 198
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v0

    #@c9
    .line 202
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 203
    .line 204
    #@cc
    .line 205
    move-result-object v0

    #@cd
    .line 206
    invoke-direct {v9, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    #@d0
    .line 209
    throw v9

    #@d1
    .line 210
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 211
    #@d3
    .line 212
    new-instance v1, Ljava/lang/StringBuilder;

    .line 213
    #@d5
    .line 214
    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    #@d8
    .line 217
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    #@db
    .line 220
    const-string v2, "\' has unrecognized value \'"

    .line 221
    #@dd
    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    #@e0
    .line 225
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    #@e3
    .line 228
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    #@e6
    .line 231
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    #@e9
    .line 234
    move-result-object v1

    #@ea
    .line 235
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 236
    .line 237
    #@ed
    .line 238
    move-result-object v1

    #@ee
    .line 239
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    #@f1
    .line 242
    throw v0
.end method

.method public static i(IILjava/lang/String;)I
    .locals 7

    #@0
    .line 1
    and-int/lit8 p1, p1, 0x8

    .line 2
    #@2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    #@4
    .line 5
    const p1, 0x7fffffff

    .line 6
    .line 7
    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    const p1, 0x1ffffe

    .line 10
    .line 11
    #@b
    .line 12
    :goto_0
    int-to-long v0, p0

    #@c
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    #@e
    .line 15
    int-to-long v5, p1

    #@f
    .line 16
    move-object v4, p2

    #@10
    .line 17
    invoke-static/range {v0 .. v6}, Lax/bd/m0;->h(JJLjava/lang/String;J)J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide p0

    #@14
    .line 21
    long-to-int p1, p0

    #@15
    .line 22
    return p1
.end method

.method public static j(Landroid/os/Parcel;ILandroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p1

    #@7
    .line 8
    invoke-virtual {p0, p2}, Landroid/os/Parcel;->writeBundle(Landroid/os/Bundle;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p0, p1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public static k(Landroid/os/Parcel;ILandroid/os/IBinder;)V
    .locals 0

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p1

    #@7
    .line 8
    invoke-virtual {p0, p2}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p0, p1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public static l(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V
    .locals 0

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p1

    #@7
    .line 8
    invoke-interface {p2, p0, p3}, Landroid/os/Parcelable;->writeToParcel(Landroid/os/Parcel;I)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p0, p1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public static m(Landroid/os/Parcel;ILjava/lang/String;)V
    .locals 0

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p1

    #@7
    .line 8
    invoke-virtual {p0, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p0, p1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public static n(Landroid/os/Parcel;Ljava/util/List;I)V
    .locals 0

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p2}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p2

    #@7
    .line 8
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p0, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public static o(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V
    .locals 6

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p1

    #@7
    .line 8
    array-length v0, p2

    #@8
    .line 9
    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    .line 11
    #@b
    .line 12
    const/4 v1, 0x0

    #@c
    .line 13
    const/4 v2, 0x0

    #@d
    .line 14
    :goto_0
    if-ge v2, v0, :cond_2

    .line 15
    #@f
    .line 16
    aget-object v3, p2, v2

    .line 17
    #@11
    .line 18
    if-nez v3, :cond_1

    .line 19
    #@13
    .line 20
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 21
    .line 22
    #@16
    .line 23
    goto :goto_1

    #@17
    .line 24
    :cond_1
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v4

    #@1b
    .line 28
    const/4 v5, 0x1

    #@1c
    .line 29
    invoke-virtual {p0, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 30
    .line 31
    #@1f
    .line 32
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v5

    #@23
    .line 36
    invoke-interface {v3, p0, p3}, Landroid/os/Parcelable;->writeToParcel(Landroid/os/Parcel;I)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 40
    .line 41
    #@29
    .line 42
    move-result v3

    #@2a
    .line 43
    invoke-virtual {p0, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 44
    .line 45
    #@2d
    .line 46
    sub-int v4, v3, v5

    .line 47
    #@2f
    .line 48
    invoke-virtual {p0, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {p0, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 52
    .line 53
    #@35
    .line 54
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 55
    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_2
    invoke-static {p0, p1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 58
    .line 59
    #@3b
    .line 60
    return-void
.end method

.method public static p(Landroid/os/Parcel;Ljava/util/List;I)V
    .locals 6

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p2}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p2

    #@7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    #@e
    .line 15
    const/4 v1, 0x0

    #@f
    .line 16
    const/4 v2, 0x0

    #@10
    .line 17
    :goto_0
    if-ge v2, v0, :cond_2

    .line 18
    #@12
    .line 19
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v3

    #@16
    .line 23
    check-cast v3, Landroid/os/Parcelable;

    .line 24
    #@18
    .line 25
    if-nez v3, :cond_1

    .line 26
    #@1a
    .line 27
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 28
    .line 29
    #@1d
    .line 30
    goto :goto_1

    #@1e
    .line 31
    :cond_1
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result v4

    #@22
    .line 35
    const/4 v5, 0x1

    #@23
    .line 36
    invoke-virtual {p0, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 40
    .line 41
    #@29
    .line 42
    move-result v5

    #@2a
    .line 43
    invoke-interface {v3, p0, v1}, Landroid/os/Parcelable;->writeToParcel(Landroid/os/Parcel;I)V

    .line 44
    .line 45
    #@2d
    .line 46
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 47
    .line 48
    #@30
    .line 49
    move-result v3

    #@31
    .line 50
    invoke-virtual {p0, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 51
    .line 52
    #@34
    .line 53
    sub-int v4, v3, v5

    .line 54
    #@36
    .line 55
    invoke-virtual {p0, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 56
    .line 57
    #@39
    .line 58
    invoke-virtual {p0, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 59
    .line 60
    #@3c
    .line 61
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 62
    #@3e
    .line 63
    goto :goto_0

    #@3f
    .line 64
    :cond_2
    invoke-static {p0, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 65
    .line 66
    #@42
    .line 67
    return-void
.end method

.method public static q(Landroid/os/Parcel;I)I
    .locals 1

    #@0
    .line 1
    const/high16 v0, -0x10000

    .line 2
    #@2
    .line 3
    or-int/2addr p1, v0

    #@3
    .line 4
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 5
    .line 6
    #@6
    .line 7
    const/4 p1, 0x0

    #@7
    .line 8
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result p0

    #@e
    .line 15
    return p0
.end method

.method public static r(Lax/xc/j8;)Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/xc/j8;->h()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    #@9
    .line 10
    const/4 v1, 0x0

    #@a
    .line 11
    :goto_0
    invoke-virtual {p0}, Lax/xc/j8;->h()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result v2

    #@e
    .line 15
    if-ge v1, v2, :cond_4

    .line 16
    #@10
    .line 17
    invoke-virtual {p0, v1}, Lax/xc/j8;->e(I)B

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    const/16 v3, 0x22

    .line 22
    #@16
    .line 23
    if-eq v2, v3, :cond_3

    .line 24
    #@18
    .line 25
    const/16 v3, 0x27

    .line 26
    #@1a
    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    #@1c
    .line 29
    const/16 v3, 0x5c

    .line 30
    #@1e
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    #@20
    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    #@23
    .line 36
    const/16 v4, 0x20

    .line 37
    #@25
    .line 38
    if-lt v2, v4, :cond_0

    .line 39
    #@27
    .line 40
    const/16 v4, 0x7e

    .line 41
    #@29
    .line 42
    if-gt v2, v4, :cond_0

    .line 43
    #@2b
    .line 44
    int-to-char v2, v2

    #@2c
    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    #@2f
    .line 48
    goto :goto_1

    #@30
    .line 49
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    #@33
    .line 52
    ushr-int/lit8 v3, v2, 0x6

    .line 53
    #@35
    .line 54
    and-int/lit8 v3, v3, 0x3

    .line 55
    #@37
    .line 56
    add-int/lit8 v3, v3, 0x30

    .line 57
    #@39
    .line 58
    int-to-char v3, v3

    #@3a
    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    #@3d
    .line 62
    ushr-int/lit8 v3, v2, 0x3

    .line 63
    #@3f
    .line 64
    and-int/lit8 v3, v3, 0x7

    .line 65
    #@41
    .line 66
    add-int/lit8 v3, v3, 0x30

    .line 67
    #@43
    .line 68
    int-to-char v3, v3

    #@44
    .line 69
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    #@47
    .line 72
    and-int/lit8 v2, v2, 0x7

    .line 73
    #@49
    .line 74
    add-int/lit8 v2, v2, 0x30

    .line 75
    #@4b
    .line 76
    int-to-char v2, v2

    #@4c
    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    #@4f
    .line 80
    goto :goto_1

    #@50
    .line 81
    :pswitch_0
    const-string v2, "\\r"

    .line 82
    #@52
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    #@55
    .line 86
    goto :goto_1

    #@56
    .line 87
    :pswitch_1
    const-string v2, "\\f"

    .line 88
    #@58
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    #@5b
    .line 92
    goto :goto_1

    #@5c
    .line 93
    :pswitch_2
    const-string v2, "\\v"

    .line 94
    #@5e
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    #@61
    .line 98
    goto :goto_1

    #@62
    .line 99
    :pswitch_3
    const-string v2, "\\n"

    .line 100
    #@64
    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    #@67
    .line 104
    goto :goto_1

    #@68
    .line 105
    :pswitch_4
    const-string v2, "\\t"

    .line 106
    #@6a
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    #@6d
    .line 110
    goto :goto_1

    #@6e
    .line 111
    :pswitch_5
    const-string v2, "\\b"

    .line 112
    #@70
    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    #@73
    .line 116
    goto :goto_1

    #@74
    .line 117
    :pswitch_6
    const-string v2, "\\a"

    .line 118
    #@76
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    #@79
    .line 122
    goto :goto_1

    #@7a
    .line 123
    :cond_1
    const-string v2, "\\\\"

    .line 124
    #@7c
    .line 125
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    #@7f
    .line 128
    goto :goto_1

    #@80
    .line 129
    :cond_2
    const-string v2, "\\\'"

    .line 130
    #@82
    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    #@85
    .line 134
    goto :goto_1

    #@86
    .line 135
    :cond_3
    const-string v2, "\\\""

    .line 136
    #@88
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    #@8b
    .line 140
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 141
    #@8d
    .line 142
    goto/16 :goto_0

    .line 143
    #@8f
    .line 144
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object p0

    #@93
    .line 148
    return-object p0

    #@94
    .line 149
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static s(Landroid/os/Parcel;I)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    sub-int v1, v0, p1

    .line 6
    #@6
    .line 7
    add-int/lit8 p1, p1, -0x4

    .line 8
    #@8
    .line 9
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 16
    .line 17
    #@11
    .line 18
    return-void
.end method

.method public static t(Landroid/os/Parcel;II)V
    .locals 0

    #@0
    .line 1
    shl-int/lit8 p2, p2, 0x10

    .line 2
    #@2
    .line 3
    or-int/2addr p1, p2

    #@3
    .line 4
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/m0;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 7
    #@7
    .line 8
    sget-object v0, Lax/xc/fd;->X:Lax/xc/fd;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/xc/fd;->b()Lax/xc/gd;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-interface {v0}, Lax/xc/gd;->d()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v0

    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 24
    #@18
    .line 25
    sget-object v0, Lax/xc/jc;->X:Lax/xc/jc;

    .line 26
    #@1a
    .line 27
    iget-object v0, v0, Lax/xc/jc;->q:Lax/mf/u;

    .line 28
    #@1c
    .line 29
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    check-cast v0, Lax/xc/kc;

    .line 34
    #@22
    .line 35
    invoke-interface {v0}, Lax/xc/kc;->b()Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result v0

    #@26
    .line 39
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    return-object v0

    #@2b
    .line 44
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 45
    #@2d
    .line 46
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v0

    #@33
    .line 52
    invoke-interface {v0}, Lax/xc/rb;->m0()Ljava/lang/String;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v0

    #@37
    .line 56
    return-object v0

    #@38
    .line 57
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 58
    #@3a
    .line 59
    sget-object v0, Lax/xc/cd;->X:Lax/xc/cd;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v0}, Lax/xc/cd;->a()Lax/xc/dd;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v0

    #@40
    .line 65
    invoke-interface {v0}, Lax/xc/dd;->g()Ljava/lang/String;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v0

    #@44
    .line 69
    return-object v0

    #@45
    .line 70
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 71
    #@47
    .line 72
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 73
    #@49
    .line 74
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v0

    #@4d
    .line 78
    invoke-interface {v0}, Lax/xc/rb;->i()J

    .line 79
    .line 80
    #@50
    .line 81
    move-result-wide v0

    #@51
    .line 82
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v0

    #@55
    .line 86
    return-object v0

    #@56
    .line 87
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 88
    #@58
    .line 89
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 90
    #@5a
    .line 91
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v0

    #@5e
    .line 95
    invoke-interface {v0}, Lax/xc/rb;->f0()J

    .line 96
    .line 97
    #@61
    .line 98
    move-result-wide v0

    #@62
    .line 99
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v0

    #@66
    .line 103
    return-object v0

    #@67
    .line 104
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 105
    #@69
    .line 106
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 107
    #@6b
    .line 108
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v0

    #@6f
    .line 112
    invoke-interface {v0}, Lax/xc/rb;->b()J

    .line 113
    .line 114
    #@72
    .line 115
    move-result-wide v0

    #@73
    .line 116
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v0

    #@77
    .line 120
    return-object v0

    #@78
    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
