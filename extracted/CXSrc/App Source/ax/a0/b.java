# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 19 methods • 2 annotations • max 12 registers

.class public final Lax/a0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Collection;
.implements Ljava/util/Set;
.implements Lax/yp/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/a0/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Collection<",
        "TE;>;",
        "Ljava/util/Set<",
        "TE;>;",
        "Lax/yp/b;"
    }
.end annotation


# instance fields
.field public X:[Ljava/lang/Object;

.field public Y:I

.field public q:[I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    sget-object v0, Lax/b0/a;->a:[I

    .line 5
    #@5
    .line 6
    iput-object v0, p0, Lax/a0/b;->q:[I

    .line 7
    #@7
    .line 8
    sget-object v0, Lax/b0/a;->b:[Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    if-lez p1, :cond_0

    .line 13
    #@d
    .line 14
    new-array v0, p1, [I

    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/a0/b;->q:[I

    .line 17
    #@11
    .line 18
    new-array p1, p1, [Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    iput-object p1, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/util/Set;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    .line 23
    invoke-direct {p0, v0}, Lax/a0/b;-><init>(I)V

    #@4
    .line 24
    invoke-virtual {p0, p1}, Lax/a0/b;->addAll(Ljava/util/Collection;)Z

    #@7
    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/a0/b;->Y:I

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-nez p1, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    invoke-static {p0, v2, v1}, Lax/a0/c;->i(Lax/a0/b;Ljava/lang/Object;I)I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v2

    #@a
    .line 11
    const/4 v3, 0x0

    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    invoke-static {p0, p1, v2}, Lax/a0/c;->i(Lax/a0/b;Ljava/lang/Object;I)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v3

    #@14
    .line 21
    move v9, v3

    #@15
    .line 22
    move v3, v2

    #@16
    .line 23
    move v2, v9

    #@17
    .line 24
    :goto_0
    if-ltz v2, :cond_1

    .line 25
    #@19
    .line 26
    return v1

    #@1a
    .line 27
    :cond_1
    not-int v2, v2

    #@1b
    .line 28
    iget-object v4, p0, Lax/a0/b;->q:[I

    .line 29
    #@1d
    .line 30
    array-length v5, v4

    #@1e
    .line 31
    if-lt v0, v5, :cond_6

    .line 32
    #@20
    .line 33
    const/16 v5, 0x8

    .line 34
    #@22
    .line 35
    if-lt v0, v5, :cond_2

    .line 36
    #@24
    .line 37
    shr-int/lit8 v5, v0, 0x1

    .line 38
    #@26
    .line 39
    add-int/2addr v5, v0

    #@27
    .line 40
    goto :goto_1

    #@28
    .line 41
    :cond_2
    const/4 v6, 0x4

    #@29
    .line 42
    if-lt v0, v6, :cond_3

    .line 43
    #@2b
    .line 44
    goto :goto_1

    #@2c
    .line 45
    :cond_3
    const/4 v5, 0x4

    #@2d
    .line 46
    :goto_1
    iget-object v6, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 47
    #@2f
    .line 48
    new-array v7, v5, [I

    .line 49
    #@31
    .line 50
    iput-object v7, p0, Lax/a0/b;->q:[I

    .line 51
    #@33
    .line 52
    new-array v5, v5, [Ljava/lang/Object;

    .line 53
    #@35
    .line 54
    iput-object v5, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 55
    #@37
    .line 56
    iget v5, p0, Lax/a0/b;->Y:I

    .line 57
    #@39
    .line 58
    if-ne v0, v5, :cond_5

    .line 59
    #@3b
    .line 60
    array-length v5, v7

    #@3c
    .line 61
    if-nez v5, :cond_4

    .line 62
    #@3e
    .line 63
    goto :goto_2

    #@3f
    .line 64
    :cond_4
    array-length v5, v4

    #@40
    .line 65
    const/4 v8, 0x6

    #@41
    .line 66
    invoke-static {v1, v5, v8, v4, v7}, Lax/bd/o0;->e(III[I[I)V

    .line 67
    .line 68
    #@44
    .line 69
    iget-object v4, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 70
    #@46
    .line 71
    array-length v5, v6

    #@47
    .line 72
    invoke-static {v6, v1, v4, v5, v8}, Lax/bd/o0;->f([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 73
    .line 74
    #@4a
    .line 75
    goto :goto_2

    #@4b
    .line 76
    :cond_5
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 77
    #@4d
    .line 78
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 79
    .line 80
    #@50
    .line 81
    throw p1

    #@51
    .line 82
    :cond_6
    :goto_2
    if-ge v2, v0, :cond_7

    .line 83
    #@53
    .line 84
    iget-object v1, p0, Lax/a0/b;->q:[I

    .line 85
    #@55
    .line 86
    add-int/lit8 v4, v2, 0x1

    .line 87
    #@57
    .line 88
    invoke-static {v4, v2, v0, v1, v1}, Lax/bd/o0;->b(III[I[I)V

    .line 89
    .line 90
    #@5a
    .line 91
    iget-object v1, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    invoke-static {v1, v4, v1, v2, v0}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 94
    .line 95
    #@5f
    .line 96
    :cond_7
    iget v1, p0, Lax/a0/b;->Y:I

    .line 97
    #@61
    .line 98
    if-ne v0, v1, :cond_8

    .line 99
    #@63
    .line 100
    iget-object v0, p0, Lax/a0/b;->q:[I

    .line 101
    #@65
    .line 102
    array-length v4, v0

    #@66
    .line 103
    if-ge v2, v4, :cond_8

    .line 104
    #@68
    .line 105
    aput v3, v0, v2

    .line 106
    #@6a
    .line 107
    iget-object v0, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 108
    #@6c
    .line 109
    aput-object p1, v0, v2

    .line 110
    #@6e
    .line 111
    const/4 p1, 0x1

    #@6f
    .line 112
    add-int/2addr v1, p1

    #@70
    .line 113
    iput v1, p0, Lax/a0/b;->Y:I

    .line 114
    #@72
    .line 115
    return p1

    #@73
    .line 116
    :cond_8
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 117
    #@75
    .line 118
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 119
    .line 120
    #@78
    .line 121
    throw p1
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p0, Lax/a0/b;->Y:I

    .line 5
    #@5
    .line 6
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v1

    #@9
    .line 10
    add-int/2addr v1, v0

    #@a
    .line 11
    iget v0, p0, Lax/a0/b;->Y:I

    .line 12
    #@c
    .line 13
    iget-object v2, p0, Lax/a0/b;->q:[I

    .line 14
    #@e
    .line 15
    array-length v3, v2

    #@f
    .line 16
    const/4 v4, 0x0

    #@10
    .line 17
    if-ge v3, v1, :cond_0

    .line 18
    #@12
    .line 19
    iget-object v3, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    new-array v5, v1, [I

    .line 22
    #@16
    .line 23
    iput-object v5, p0, Lax/a0/b;->q:[I

    .line 24
    #@18
    .line 25
    new-array v1, v1, [Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    iput-object v1, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 28
    #@1c
    .line 29
    if-lez v0, :cond_0

    .line 30
    #@1e
    .line 31
    const/4 v1, 0x6

    #@1f
    .line 32
    invoke-static {v4, v0, v1, v2, v5}, Lax/bd/o0;->e(III[I[I)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object v2, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    iget v5, p0, Lax/a0/b;->Y:I

    .line 38
    #@26
    .line 39
    invoke-static {v3, v4, v2, v5, v1}, Lax/bd/o0;->f([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 40
    .line 41
    #@29
    .line 42
    :cond_0
    iget v1, p0, Lax/a0/b;->Y:I

    .line 43
    #@2b
    .line 44
    if-ne v1, v0, :cond_2

    .line 45
    #@2d
    .line 46
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object p1

    #@31
    .line 50
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    #@34
    .line 53
    move-result v0

    #@35
    .line 54
    if-eqz v0, :cond_1

    .line 55
    #@37
    .line 56
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v0

    #@3b
    .line 60
    invoke-virtual {p0, v0}, Lax/a0/b;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v0

    #@3f
    .line 64
    or-int/2addr v4, v0

    #@40
    .line 65
    goto :goto_0

    #@41
    .line 66
    :cond_1
    return v4

    #@42
    .line 67
    :cond_2
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 68
    #@44
    .line 69
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 70
    .line 71
    #@47
    .line 72
    throw p1
.end method

.method public final clear()V
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/a0/b;->Y:I

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    sget-object v0, Lax/b0/a;->a:[I

    .line 6
    #@6
    .line 7
    iput-object v0, p0, Lax/a0/b;->q:[I

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/b0/a;->b:[Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    iput-object v0, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    const/4 v0, 0x0

    #@d
    .line 14
    iput v0, p0, Lax/a0/b;->Y:I

    .line 15
    #@f
    .line 16
    :cond_0
    if-nez v0, :cond_1

    .line 17
    #@11
    .line 18
    return-void

    #@12
    .line 19
    :cond_1
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 20
    #@14
    .line 21
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 22
    .line 23
    #@17
    .line 24
    throw v0
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-nez p1, :cond_0

    .line 3
    #@3
    .line 4
    const/4 p1, 0x0

    #@4
    .line 5
    invoke-static {p0, p1, v0}, Lax/a0/c;->i(Lax/a0/b;Ljava/lang/Object;I)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result p1

    #@8
    .line 9
    goto :goto_0

    #@9
    .line 10
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    invoke-static {p0, p1, v1}, Lax/a0/c;->i(Lax/a0/b;Ljava/lang/Object;I)I

    .line 15
    .line 16
    #@10
    .line 17
    move-result p1

    #@11
    .line 18
    :goto_0
    if-ltz p1, :cond_1

    .line 19
    #@13
    .line 20
    const/4 p1, 0x1

    #@14
    .line 21
    return p1

    #@15
    .line 22
    :cond_1
    return v0
.end method

.method public final containsAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    if-eqz v0, :cond_1

    .line 13
    #@d
    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v0

    #@11
    .line 18
    invoke-virtual {p0, v0}, Lax/a0/b;->contains(Ljava/lang/Object;)Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v0

    #@15
    .line 22
    if-nez v0, :cond_0

    .line 23
    #@17
    .line 24
    const/4 p1, 0x0

    #@18
    .line 25
    return p1

    #@19
    .line 26
    :cond_1
    const/4 p1, 0x1

    #@1a
    .line 27
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    #@3
    .line 4
    return v0

    #@4
    .line 5
    :cond_0
    instance-of v1, p1, Ljava/util/Set;

    .line 6
    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    if-eqz v1, :cond_4

    .line 9
    #@9
    .line 10
    iget v1, p0, Lax/a0/b;->Y:I

    .line 11
    #@b
    .line 12
    move-object v3, p1

    #@c
    .line 13
    check-cast v3, Ljava/util/Set;

    .line 14
    #@e
    .line 15
    invoke-interface {v3}, Ljava/util/Set;->size()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v3

    #@12
    .line 19
    if-eq v1, v3, :cond_1

    .line 20
    #@14
    .line 21
    return v2

    #@15
    .line 22
    :cond_1
    :try_start_0
    iget v1, p0, Lax/a0/b;->Y:I

    .line 23
    #@17
    .line 24
    const/4 v3, 0x0

    #@18
    .line 25
    :goto_0
    if-ge v3, v1, :cond_3

    .line 26
    #@1a
    .line 27
    iget-object v4, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 28
    #@1c
    .line 29
    aget-object v4, v4, v3

    .line 30
    #@1e
    .line 31
    move-object v5, p1

    #@1f
    .line 32
    check-cast v5, Ljava/util/Set;

    .line 33
    #@21
    .line 34
    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result v4
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    #@25
    .line 38
    if-nez v4, :cond_2

    .line 39
    #@27
    .line 40
    return v2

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
    return v0

    #@2c
    .line 45
    :catch_0
    :cond_4
    return v2
.end method

.method public final g(I)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/a0/b;->Y:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    aget-object v2, v1, p1

    .line 6
    #@6
    .line 7
    const/4 v3, 0x1

    #@7
    .line 8
    if-gt v0, v3, :cond_0

    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Lax/a0/b;->clear()V

    .line 11
    .line 12
    #@c
    .line 13
    return-object v2

    #@d
    .line 14
    :cond_0
    add-int/lit8 v3, v0, -0x1

    .line 15
    #@f
    .line 16
    iget-object v4, p0, Lax/a0/b;->q:[I

    .line 17
    #@11
    .line 18
    array-length v5, v4

    #@12
    .line 19
    const/16 v6, 0x8

    .line 20
    #@14
    .line 21
    if-le v5, v6, :cond_3

    .line 22
    #@16
    .line 23
    array-length v5, v4

    #@17
    .line 24
    div-int/lit8 v5, v5, 0x3

    .line 25
    #@19
    .line 26
    if-ge v0, v5, :cond_3

    .line 27
    #@1b
    .line 28
    if-le v0, v6, :cond_1

    .line 29
    #@1d
    .line 30
    shr-int/lit8 v5, v0, 0x1

    .line 31
    #@1f
    .line 32
    add-int v6, v0, v5

    .line 33
    #@21
    .line 34
    :cond_1
    new-array v5, v6, [I

    .line 35
    #@23
    .line 36
    iput-object v5, p0, Lax/a0/b;->q:[I

    .line 37
    #@25
    .line 38
    new-array v6, v6, [Ljava/lang/Object;

    .line 39
    #@27
    .line 40
    iput-object v6, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 41
    #@29
    .line 42
    if-lez p1, :cond_2

    .line 43
    #@2b
    .line 44
    const/4 v6, 0x0

    #@2c
    .line 45
    const/4 v7, 0x6

    #@2d
    .line 46
    invoke-static {v6, p1, v7, v4, v5}, Lax/bd/o0;->e(III[I[I)V

    .line 47
    .line 48
    #@30
    .line 49
    iget-object v5, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 50
    #@32
    .line 51
    invoke-static {v1, v6, v5, p1, v7}, Lax/bd/o0;->f([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 52
    .line 53
    #@35
    .line 54
    :cond_2
    if-ge p1, v3, :cond_5

    .line 55
    #@37
    .line 56
    iget-object v5, p0, Lax/a0/b;->q:[I

    .line 57
    #@39
    .line 58
    add-int/lit8 v6, p1, 0x1

    .line 59
    #@3b
    .line 60
    invoke-static {p1, v6, v0, v4, v5}, Lax/bd/o0;->b(III[I[I)V

    .line 61
    .line 62
    #@3e
    .line 63
    iget-object v4, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 64
    #@40
    .line 65
    invoke-static {v1, p1, v4, v6, v0}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 66
    .line 67
    #@43
    .line 68
    goto :goto_0

    #@44
    .line 69
    :cond_3
    if-ge p1, v3, :cond_4

    .line 70
    #@46
    .line 71
    add-int/lit8 v1, p1, 0x1

    .line 72
    #@48
    .line 73
    invoke-static {p1, v1, v0, v4, v4}, Lax/bd/o0;->b(III[I[I)V

    .line 74
    .line 75
    #@4b
    .line 76
    iget-object v4, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 77
    #@4d
    .line 78
    invoke-static {v4, p1, v4, v1, v0}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 79
    .line 80
    #@50
    .line 81
    :cond_4
    iget-object p1, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 82
    #@52
    .line 83
    const/4 v1, 0x0

    #@53
    .line 84
    aput-object v1, p1, v3

    .line 85
    #@55
    .line 86
    :cond_5
    :goto_0
    iget p1, p0, Lax/a0/b;->Y:I

    .line 87
    #@57
    .line 88
    if-ne v0, p1, :cond_6

    .line 89
    #@59
    .line 90
    iput v3, p0, Lax/a0/b;->Y:I

    .line 91
    #@5b
    .line 92
    return-object v2

    #@5c
    .line 93
    :cond_6
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 94
    #@5e
    .line 95
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 96
    .line 97
    #@61
    .line 98
    throw p1
.end method

.method public final hashCode()I
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/b;->q:[I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/b;->Y:I

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    const/4 v3, 0x0

    #@6
    .line 7
    :goto_0
    if-ge v2, v1, :cond_0

    .line 8
    #@8
    .line 9
    aget v4, v0, v2

    .line 10
    #@a
    .line 11
    add-int/2addr v3, v4

    #@b
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    return v3
.end method

.method public final isEmpty()Z
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/a0/b;->Y:I

    .line 2
    #@2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 v0, 0x1

    #@5
    .line 6
    return v0

    #@6
    .line 7
    :cond_0
    const/4 v0, 0x0

    #@7
    .line 8
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    #@0
    .line 1
    new-instance v0, Lax/a0/b$a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Lax/a0/b$a;-><init>(Lax/a0/b;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-object v0
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-nez p1, :cond_0

    .line 3
    #@3
    .line 4
    const/4 p1, 0x0

    #@4
    .line 5
    invoke-static {p0, p1, v0}, Lax/a0/c;->i(Lax/a0/b;Ljava/lang/Object;I)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result p1

    #@8
    .line 9
    goto :goto_0

    #@9
    .line 10
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    invoke-static {p0, p1, v1}, Lax/a0/c;->i(Lax/a0/b;Ljava/lang/Object;I)I

    .line 15
    .line 16
    #@10
    .line 17
    move-result p1

    #@11
    .line 18
    :goto_0
    if-ltz p1, :cond_1

    .line 19
    #@13
    .line 20
    invoke-virtual {p0, p1}, Lax/a0/b;->g(I)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    const/4 p1, 0x1

    #@17
    .line 24
    return p1

    #@18
    .line 25
    :cond_1
    return v0
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    const/4 v0, 0x0

    #@8
    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    if-eqz v1, :cond_0

    .line 14
    #@e
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v1

    #@12
    .line 19
    invoke-virtual {p0, v1}, Lax/a0/b;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v1

    #@16
    .line 23
    or-int/2addr v0, v1

    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :cond_0
    return v0
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p0, Lax/a0/b;->Y:I

    .line 5
    #@5
    .line 6
    const/4 v1, 0x1

    #@6
    .line 7
    sub-int/2addr v0, v1

    #@7
    .line 8
    const/4 v2, 0x0

    #@8
    .line 9
    :goto_0
    const/4 v3, -0x1

    #@9
    .line 10
    if-ge v3, v0, :cond_1

    .line 11
    #@b
    .line 12
    iget-object v3, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    aget-object v3, v3, v0

    .line 15
    #@f
    .line 16
    invoke-interface {p1, v3}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v3

    #@13
    .line 20
    if-nez v3, :cond_0

    .line 21
    #@15
    .line 22
    invoke-virtual {p0, v0}, Lax/a0/b;->g(I)Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    const/4 v2, 0x1

    #@19
    .line 26
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_1
    return v2
.end method

.method public final size()I
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/a0/b;->Y:I

    .line 2
    #@2
    .line 3
    return v0
.end method

.method public final toArray()[Ljava/lang/Object;
    .locals 3

    #@0
    .line 39
    iget-object v0, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    #@2
    const/4 v1, 0x0

    #@3
    iget v2, p0, Lax/a0/b;->Y:I

    #@5
    invoke-static {v0, v1, v2}, Lax/bd/o0;->g([Ljava/lang/Object;II)[Ljava/lang/Object;

    #@8
    move-result-object v0

    #@9
    return-object v0
.end method

.method public final toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p0, Lax/a0/b;->Y:I

    .line 5
    #@5
    .line 6
    array-length v1, p1

    #@6
    .line 7
    if-ge v1, v0, :cond_0

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p1

    #@10
    .line 17
    invoke-static {p1, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p1

    #@14
    .line 21
    check-cast p1, [Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    array-length v1, p1

    #@18
    .line 25
    if-le v1, v0, :cond_1

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x0

    #@1b
    .line 28
    aput-object v1, p1, v0

    .line 29
    #@1d
    .line 30
    :cond_1
    :goto_0
    iget-object v0, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    iget v1, p0, Lax/a0/b;->Y:I

    .line 33
    #@21
    .line 34
    const/4 v2, 0x0

    #@22
    .line 35
    invoke-static {v0, v2, p1, v2, v1}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 36
    .line 37
    #@25
    .line 38
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/b;->isEmpty()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    const-string v0, "{}"

    .line 8
    #@8
    .line 9
    return-object v0

    #@9
    .line 10
    :cond_0
    iget v0, p0, Lax/a0/b;->Y:I

    .line 11
    #@b
    .line 12
    mul-int/lit8 v0, v0, 0xe

    .line 13
    #@d
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    #@f
    .line 16
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 17
    .line 18
    #@12
    .line 19
    const/16 v0, 0x7b

    .line 20
    #@14
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    #@17
    .line 24
    iget v0, p0, Lax/a0/b;->Y:I

    .line 25
    #@19
    .line 26
    const/4 v2, 0x0

    #@1a
    .line 27
    :goto_0
    if-ge v2, v0, :cond_3

    .line 28
    #@1c
    .line 29
    if-lez v2, :cond_1

    .line 30
    #@1e
    .line 31
    const-string v3, ", "

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    #@23
    .line 36
    :cond_1
    iget-object v3, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 37
    #@25
    .line 38
    aget-object v3, v3, v2

    .line 39
    #@27
    .line 40
    if-eq v3, p0, :cond_2

    .line 41
    #@29
    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    #@2c
    .line 45
    goto :goto_1

    #@2d
    .line 46
    :cond_2
    const-string v3, "(this Set)"

    .line 47
    #@2f
    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    #@32
    .line 51
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 52
    #@34
    .line 53
    goto :goto_0

    #@35
    .line 54
    :cond_3
    const/16 v0, 0x7d

    .line 55
    #@37
    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    #@3a
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v0

    #@3e
    .line 63
    return-object v0
.end method
