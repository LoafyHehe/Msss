# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 29 methods • 1 annotations • max 12 registers

.class public Lax/a0/s;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public X:[Ljava/lang/Object;

.field public Y:I

.field public q:[I


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    .line 25
    invoke-direct {p0, v0}, Lax/a0/s;-><init>(I)V

    #@4
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    if-nez p1, :cond_0

    .line 5
    #@5
    .line 6
    sget-object v0, Lax/b0/a;->a:[I

    .line 7
    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    new-array v0, p1, [I

    .line 10
    #@a
    .line 11
    :goto_0
    iput-object v0, p0, Lax/a0/s;->q:[I

    .line 12
    #@c
    .line 13
    if-nez p1, :cond_1

    .line 14
    #@e
    .line 15
    sget-object p1, Lax/b0/a;->b:[Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    goto :goto_1

    #@11
    .line 18
    :cond_1
    shl-int/lit8 p1, p1, 0x1

    .line 19
    #@13
    .line 20
    new-array p1, p1, [Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    :goto_1
    iput-object p1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    return-void
.end method

.method public constructor <init>(Lax/a0/s;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/a0/s<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    #@0
    const/4 v0, 0x0

    #@1
    .line 26
    invoke-direct {p0, v0}, Lax/a0/s;-><init>(I)V

    #@4
    .line 27
    invoke-virtual {p0, p1}, Lax/a0/s;->h(Lax/a0/s;)V

    #@7
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)I"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    mul-int/lit8 v0, v0, 0x2

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    const/4 v2, 0x1

    #@7
    .line 8
    if-nez p1, :cond_1

    .line 9
    #@9
    .line 10
    const/4 p1, 0x1

    #@a
    .line 11
    :goto_0
    if-ge p1, v0, :cond_3

    .line 12
    #@c
    .line 13
    aget-object v3, v1, p1

    .line 14
    #@e
    .line 15
    if-nez v3, :cond_0

    .line 16
    #@10
    .line 17
    shr-int/2addr p1, v2

    #@11
    .line 18
    return p1

    #@12
    .line 19
    :cond_0
    add-int/lit8 p1, p1, 0x2

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_1
    const/4 v3, 0x1

    #@16
    .line 23
    :goto_1
    if-ge v3, v0, :cond_3

    .line 24
    #@18
    .line 25
    aget-object v4, v1, v3

    .line 26
    #@1a
    .line 27
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v4

    #@1e
    .line 31
    if-eqz v4, :cond_2

    .line 32
    #@20
    .line 33
    shr-int/lit8 p1, v3, 0x1

    .line 34
    #@22
    .line 35
    return p1

    #@23
    .line 36
    :cond_2
    add-int/lit8 v3, v3, 0x2

    .line 37
    #@25
    .line 38
    goto :goto_1

    #@26
    .line 39
    :cond_3
    const/4 p1, -0x1

    #@27
    .line 40
    return p1
.end method

.method public final b(I)V
    .locals 3

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/s;->q:[I

    .line 4
    #@4
    .line 5
    array-length v2, v1

    #@5
    .line 6
    if-ge v2, p1, :cond_0

    .line 7
    #@7
    .line 8
    invoke-static {v1, p1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    iput-object v1, p0, Lax/a0/s;->q:[I

    .line 13
    #@d
    .line 14
    iget-object v1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    mul-int/lit8 p1, p1, 0x2

    .line 17
    #@11
    .line 18
    invoke-static {v1, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p1

    #@15
    .line 22
    iput-object p1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    :cond_0
    iget p1, p0, Lax/a0/s;->Y:I

    .line 25
    #@19
    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    #@1b
    .line 28
    return-void

    #@1c
    .line 29
    :cond_1
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 30
    #@1e
    .line 31
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 32
    .line 33
    #@21
    .line 34
    throw p1
.end method

.method public final c(ILjava/lang/Object;)I
    .locals 5

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 p1, -0x1

    #@5
    .line 6
    return p1

    #@6
    .line 7
    :cond_0
    iget-object v1, p0, Lax/a0/s;->q:[I

    .line 8
    #@8
    .line 9
    invoke-static {v0, p1, v1}, Lax/b0/a;->a(II[I)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    if-gez v1, :cond_1

    .line 14
    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :cond_1
    iget-object v2, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    shl-int/lit8 v3, v1, 0x1

    .line 19
    #@13
    .line 20
    aget-object v2, v2, v3

    .line 21
    #@15
    .line 22
    invoke-static {p2, v2}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v2

    #@19
    .line 26
    if-eqz v2, :cond_2

    .line 27
    #@1b
    .line 28
    :goto_0
    return v1

    #@1c
    .line 29
    :cond_2
    add-int/lit8 v2, v1, 0x1

    .line 30
    #@1e
    .line 31
    :goto_1
    if-ge v2, v0, :cond_4

    .line 32
    #@20
    .line 33
    iget-object v3, p0, Lax/a0/s;->q:[I

    .line 34
    #@22
    .line 35
    aget v3, v3, v2

    .line 36
    #@24
    .line 37
    if-ne v3, p1, :cond_4

    .line 38
    #@26
    .line 39
    iget-object v3, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 40
    #@28
    .line 41
    shl-int/lit8 v4, v2, 0x1

    .line 42
    #@2a
    .line 43
    aget-object v3, v3, v4

    .line 44
    #@2c
    .line 45
    invoke-static {p2, v3}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v3

    #@30
    .line 49
    if-eqz v3, :cond_3

    .line 50
    #@32
    .line 51
    return v2

    #@33
    .line 52
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 53
    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 56
    #@38
    .line 57
    :goto_2
    if-ltz v1, :cond_6

    .line 58
    #@3a
    .line 59
    iget-object v0, p0, Lax/a0/s;->q:[I

    .line 60
    #@3c
    .line 61
    aget v0, v0, v1

    .line 62
    #@3e
    .line 63
    if-ne v0, p1, :cond_6

    .line 64
    #@40
    .line 65
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 66
    #@42
    .line 67
    shl-int/lit8 v3, v1, 0x1

    .line 68
    #@44
    .line 69
    aget-object v0, v0, v3

    .line 70
    #@46
    .line 71
    invoke-static {p2, v0}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    #@49
    .line 74
    move-result v0

    #@4a
    .line 75
    if-eqz v0, :cond_5

    .line 76
    #@4c
    .line 77
    return v1

    #@4d
    .line 78
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 79
    #@4f
    .line 80
    goto :goto_2

    #@50
    .line 81
    :cond_6
    not-int p1, v2

    #@51
    .line 82
    return p1
.end method

.method public final clear()V
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    if-lez v0, :cond_0

    .line 4
    #@4
    .line 5
    sget-object v0, Lax/b0/a;->a:[I

    .line 6
    #@6
    .line 7
    iput-object v0, p0, Lax/a0/s;->q:[I

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/b0/a;->b:[Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    iput-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    const/4 v0, 0x0

    #@d
    .line 14
    iput v0, p0, Lax/a0/s;->Y:I

    .line 15
    #@f
    .line 16
    :cond_0
    if-gtz v0, :cond_1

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

.method public containsKey(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    #@6
    .line 7
    const/4 p1, 0x1

    #@7
    .line 8
    return p1

    #@8
    .line 9
    :cond_0
    const/4 p1, 0x0

    #@9
    .line 10
    return p1
.end method

.method public containsValue(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->a(Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    #@6
    .line 7
    const/4 p1, 0x1

    #@7
    .line 8
    return p1

    #@8
    .line 9
    :cond_0
    const/4 p1, 0x0

    #@9
    .line 10
    return p1
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)I"
        }
    .end annotation

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a0/s;->f()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    return p1

    #@7
    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    invoke-virtual {p0, v0, p1}, Lax/a0/s;->c(ILjava/lang/Object;)I

    .line 13
    .line 14
    #@e
    .line 15
    move-result p1

    #@f
    .line 16
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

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
    const/4 v1, 0x0

    #@5
    .line 6
    :try_start_0
    instance-of v2, p1, Lax/a0/s;

    .line 7
    #@7
    .line 8
    if-eqz v2, :cond_6

    .line 9
    #@9
    .line 10
    iget v2, p0, Lax/a0/s;->Y:I

    .line 11
    #@b
    .line 12
    move-object v3, p1

    #@c
    .line 13
    check-cast v3, Lax/a0/s;

    .line 14
    #@e
    .line 15
    iget v3, v3, Lax/a0/s;->Y:I

    .line 16
    #@10
    .line 17
    if-eq v2, v3, :cond_1

    .line 18
    #@12
    .line 19
    return v1

    #@13
    .line 20
    :cond_1
    check-cast p1, Lax/a0/s;

    .line 21
    #@15
    .line 22
    const/4 v3, 0x0

    #@16
    .line 23
    :goto_0
    if-ge v3, v2, :cond_5

    .line 24
    #@18
    .line 25
    invoke-virtual {p0, v3}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v4

    #@1c
    .line 29
    invoke-virtual {p0, v3}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v5

    #@20
    .line 33
    invoke-virtual {p1, v4}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v6

    #@24
    .line 37
    if-nez v5, :cond_3

    .line 38
    #@26
    .line 39
    if-nez v6, :cond_2

    .line 40
    #@28
    .line 41
    invoke-virtual {p1, v4}, Lax/a0/s;->containsKey(Ljava/lang/Object;)Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v4

    #@2c
    .line 45
    if-nez v4, :cond_4

    .line 46
    #@2e
    .line 47
    :cond_2
    return v1

    #@2f
    .line 48
    :cond_3
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v4

    #@33
    .line 52
    if-nez v4, :cond_4

    .line 53
    #@35
    .line 54
    return v1

    #@36
    .line 55
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 56
    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :cond_5
    return v0

    #@3a
    .line 59
    :cond_6
    instance-of v2, p1, Ljava/util/Map;

    .line 60
    #@3c
    .line 61
    if-eqz v2, :cond_c

    .line 62
    #@3e
    .line 63
    iget v2, p0, Lax/a0/s;->Y:I

    .line 64
    #@40
    .line 65
    move-object v3, p1

    #@41
    .line 66
    check-cast v3, Ljava/util/Map;

    .line 67
    #@43
    .line 68
    invoke-interface {v3}, Ljava/util/Map;->size()I

    .line 69
    .line 70
    #@46
    .line 71
    move-result v3

    #@47
    .line 72
    if-eq v2, v3, :cond_7

    .line 73
    #@49
    .line 74
    return v1

    #@4a
    .line 75
    :cond_7
    iget v2, p0, Lax/a0/s;->Y:I

    .line 76
    #@4c
    .line 77
    const/4 v3, 0x0

    #@4d
    .line 78
    :goto_1
    if-ge v3, v2, :cond_b

    .line 79
    #@4f
    .line 80
    invoke-virtual {p0, v3}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v4

    #@53
    .line 84
    invoke-virtual {p0, v3}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v5

    #@57
    .line 88
    move-object v6, p1

    #@58
    .line 89
    check-cast v6, Ljava/util/Map;

    .line 90
    #@5a
    .line 91
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v6

    #@5e
    .line 95
    if-nez v5, :cond_9

    .line 96
    #@60
    .line 97
    if-nez v6, :cond_8

    .line 98
    #@62
    .line 99
    move-object v5, p1

    #@63
    .line 100
    check-cast v5, Ljava/util/Map;

    .line 101
    #@65
    .line 102
    invoke-interface {v5, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 103
    .line 104
    #@68
    .line 105
    move-result v4

    #@69
    .line 106
    if-nez v4, :cond_a

    .line 107
    #@6b
    .line 108
    :cond_8
    return v1

    #@6c
    .line 109
    :cond_9
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    #@6f
    .line 112
    move-result v4
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    #@70
    .line 113
    if-nez v4, :cond_a

    .line 114
    #@72
    .line 115
    return v1

    #@73
    .line 116
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 117
    #@75
    .line 118
    goto :goto_1

    #@76
    .line 119
    :cond_b
    return v0

    #@77
    .line 120
    :catch_0
    :cond_c
    return v1
.end method

.method public final f()I
    .locals 5

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 v0, -0x1

    #@5
    .line 6
    return v0

    #@6
    .line 7
    :cond_0
    iget-object v1, p0, Lax/a0/s;->q:[I

    .line 8
    #@8
    .line 9
    const/4 v2, 0x0

    #@9
    .line 10
    invoke-static {v0, v2, v1}, Lax/b0/a;->a(II[I)I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    if-gez v1, :cond_1

    .line 15
    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_1
    iget-object v2, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    shl-int/lit8 v3, v1, 0x1

    .line 20
    #@14
    .line 21
    aget-object v2, v2, v3

    .line 22
    #@16
    .line 23
    if-nez v2, :cond_2

    .line 24
    #@18
    .line 25
    :goto_0
    return v1

    #@19
    .line 26
    :cond_2
    add-int/lit8 v2, v1, 0x1

    .line 27
    #@1b
    .line 28
    :goto_1
    if-ge v2, v0, :cond_4

    .line 29
    #@1d
    .line 30
    iget-object v3, p0, Lax/a0/s;->q:[I

    .line 31
    #@1f
    .line 32
    aget v3, v3, v2

    .line 33
    #@21
    .line 34
    if-nez v3, :cond_4

    .line 35
    #@23
    .line 36
    iget-object v3, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 37
    #@25
    .line 38
    shl-int/lit8 v4, v2, 0x1

    .line 39
    #@27
    .line 40
    aget-object v3, v3, v4

    .line 41
    #@29
    .line 42
    if-nez v3, :cond_3

    .line 43
    #@2b
    .line 44
    return v2

    #@2c
    .line 45
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 46
    #@2e
    .line 47
    goto :goto_1

    #@2f
    .line 48
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 49
    #@31
    .line 50
    :goto_2
    if-ltz v1, :cond_6

    .line 51
    #@33
    .line 52
    iget-object v0, p0, Lax/a0/s;->q:[I

    .line 53
    #@35
    .line 54
    aget v0, v0, v1

    .line 55
    #@37
    .line 56
    if-nez v0, :cond_6

    .line 57
    #@39
    .line 58
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 59
    #@3b
    .line 60
    shl-int/lit8 v3, v1, 0x1

    .line 61
    #@3d
    .line 62
    aget-object v0, v0, v3

    .line 63
    #@3f
    .line 64
    if-nez v0, :cond_5

    .line 65
    #@41
    .line 66
    return v1

    #@42
    .line 67
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 68
    #@44
    .line 69
    goto :goto_2

    #@45
    .line 70
    :cond_6
    not-int v0, v2

    #@46
    .line 71
    return v0
.end method

.method public final g(I)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TK;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x1

    #@2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    #@4
    .line 5
    iget v2, p0, Lax/a0/s;->Y:I

    .line 6
    #@6
    .line 7
    if-ge p1, v2, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v0, 0x1

    #@9
    .line 10
    :cond_0
    if-eqz v0, :cond_1

    .line 11
    #@b
    .line 12
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    shl-int/2addr p1, v1

    #@e
    .line 15
    aget-object p1, v0, p1

    .line 16
    #@10
    .line 17
    return-object p1

    #@11
    .line 18
    :cond_1
    const-string v0, "Expected index to be within 0..size()-1, but was "

    .line 19
    #@13
    .line 20
    invoke-static {p1, v0}, Lax/a5/d;->c(ILjava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    const/4 p1, 0x0

    #@1b
    .line 28
    return-object p1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    shl-int/lit8 p1, p1, 0x1

    .line 10
    #@a
    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 12
    #@c
    .line 13
    aget-object p1, v0, p1

    .line 14
    #@e
    .line 15
    return-object p1

    #@f
    .line 16
    :cond_0
    const/4 p1, 0x0

    #@10
    .line 17
    return-object p1
.end method

.method public final getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "TV;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p2, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    shl-int/lit8 p1, p1, 0x1

    .line 10
    #@a
    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 12
    #@c
    .line 13
    aget-object p1, p2, p1

    .line 14
    #@e
    .line 15
    return-object p1

    #@f
    .line 16
    :cond_0
    return-object p2
.end method

.method public final h(Lax/a0/s;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/a0/s<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p1, Lax/a0/s;->Y:I

    .line 5
    #@5
    .line 6
    iget v1, p0, Lax/a0/s;->Y:I

    .line 7
    #@7
    .line 8
    add-int/2addr v1, v0

    #@8
    .line 9
    invoke-virtual {p0, v1}, Lax/a0/s;->b(I)V

    .line 10
    .line 11
    #@b
    .line 12
    iget v1, p0, Lax/a0/s;->Y:I

    .line 13
    #@d
    .line 14
    const/4 v2, 0x0

    #@e
    .line 15
    if-nez v1, :cond_0

    .line 16
    #@10
    .line 17
    if-lez v0, :cond_1

    .line 18
    #@12
    .line 19
    iget-object v1, p1, Lax/a0/s;->q:[I

    .line 20
    #@14
    .line 21
    iget-object v3, p0, Lax/a0/s;->q:[I

    .line 22
    #@16
    .line 23
    invoke-static {v2, v2, v0, v1, v3}, Lax/bd/o0;->b(III[I[I)V

    .line 24
    .line 25
    #@19
    .line 26
    iget-object p1, p1, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    iget-object v1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    shl-int/lit8 v3, v0, 0x1

    .line 31
    #@1f
    .line 32
    invoke-static {p1, v2, v1, v2, v3}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 33
    .line 34
    #@22
    .line 35
    iput v0, p0, Lax/a0/s;->Y:I

    .line 36
    #@24
    .line 37
    return-void

    #@25
    .line 38
    :cond_0
    :goto_0
    if-ge v2, v0, :cond_1

    .line 39
    #@27
    .line 40
    invoke-virtual {p1, v2}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v1

    #@2b
    .line 44
    invoke-virtual {p1, v2}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v3

    #@2f
    .line 48
    invoke-virtual {p0, v1, v3}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    #@32
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    #@34
    .line 53
    goto :goto_0

    #@35
    .line 54
    :cond_1
    return-void
.end method

.method public final hashCode()I
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/s;->q:[I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget v2, p0, Lax/a0/s;->Y:I

    .line 6
    #@6
    .line 7
    const/4 v3, 0x0

    #@7
    .line 8
    const/4 v4, 0x1

    #@8
    .line 9
    const/4 v5, 0x0

    #@9
    .line 10
    const/4 v6, 0x0

    #@a
    .line 11
    :goto_0
    if-ge v5, v2, :cond_1

    .line 12
    #@c
    .line 13
    aget-object v7, v1, v4

    .line 14
    #@e
    .line 15
    aget v8, v0, v5

    .line 16
    #@10
    .line 17
    if-eqz v7, :cond_0

    .line 18
    #@12
    .line 19
    invoke-virtual {v7}, Ljava/lang/Object;->hashCode()I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v7

    #@16
    .line 23
    goto :goto_1

    #@17
    .line 24
    :cond_0
    const/4 v7, 0x0

    #@18
    .line 25
    :goto_1
    xor-int/2addr v7, v8

    #@19
    .line 26
    add-int/2addr v6, v7

    #@1a
    .line 27
    add-int/lit8 v5, v5, 0x1

    .line 28
    #@1c
    .line 29
    add-int/lit8 v4, v4, 0x2

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_1
    return v6
.end method

.method public final i(I)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-ltz p1, :cond_8

    .line 3
    #@3
    .line 4
    iget v1, p0, Lax/a0/s;->Y:I

    .line 5
    #@5
    .line 6
    if-ge p1, v1, :cond_8

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    shl-int/lit8 v3, p1, 0x1

    .line 11
    #@b
    .line 12
    add-int/lit8 v4, v3, 0x1

    .line 13
    #@d
    .line 14
    aget-object v4, v2, v4

    .line 15
    #@f
    .line 16
    const/4 v5, 0x1

    #@10
    .line 17
    if-gt v1, v5, :cond_0

    .line 18
    #@12
    .line 19
    invoke-virtual {p0}, Lax/a0/s;->clear()V

    .line 20
    .line 21
    #@15
    .line 22
    return-object v4

    #@16
    .line 23
    :cond_0
    add-int/lit8 v6, v1, -0x1

    .line 24
    #@18
    .line 25
    iget-object v7, p0, Lax/a0/s;->q:[I

    .line 26
    #@1a
    .line 27
    array-length v8, v7

    #@1b
    .line 28
    const/16 v9, 0x8

    .line 29
    #@1d
    .line 30
    if-le v8, v9, :cond_4

    .line 31
    #@1f
    .line 32
    array-length v8, v7

    #@20
    .line 33
    div-int/lit8 v8, v8, 0x3

    .line 34
    #@22
    .line 35
    if-ge v1, v8, :cond_4

    .line 36
    #@24
    .line 37
    if-le v1, v9, :cond_1

    .line 38
    #@26
    .line 39
    shr-int/lit8 v0, v1, 0x1

    .line 40
    #@28
    .line 41
    add-int v9, v1, v0

    .line 42
    #@2a
    .line 43
    :cond_1
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([II)[I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    iput-object v0, p0, Lax/a0/s;->q:[I

    .line 48
    #@30
    .line 49
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 50
    #@32
    .line 51
    shl-int/lit8 v8, v9, 0x1

    .line 52
    #@34
    .line 53
    invoke-static {v0, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v0

    #@38
    .line 57
    iput-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 58
    #@3a
    .line 59
    iget v0, p0, Lax/a0/s;->Y:I

    .line 60
    #@3c
    .line 61
    if-ne v1, v0, :cond_3

    .line 62
    #@3e
    .line 63
    if-lez p1, :cond_2

    .line 64
    #@40
    .line 65
    iget-object v0, p0, Lax/a0/s;->q:[I

    .line 66
    #@42
    .line 67
    const/4 v8, 0x0

    #@43
    .line 68
    invoke-static {v8, v8, p1, v7, v0}, Lax/bd/o0;->b(III[I[I)V

    .line 69
    .line 70
    #@46
    .line 71
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 72
    #@48
    .line 73
    invoke-static {v2, v8, v0, v8, v3}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 74
    .line 75
    #@4b
    .line 76
    :cond_2
    if-ge p1, v6, :cond_6

    .line 77
    #@4d
    .line 78
    iget-object v0, p0, Lax/a0/s;->q:[I

    .line 79
    #@4f
    .line 80
    add-int/lit8 v8, p1, 0x1

    .line 81
    #@51
    .line 82
    invoke-static {p1, v8, v1, v7, v0}, Lax/bd/o0;->b(III[I[I)V

    .line 83
    .line 84
    #@54
    .line 85
    iget-object p1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 86
    #@56
    .line 87
    shl-int/lit8 v0, v8, 0x1

    .line 88
    #@58
    .line 89
    shl-int/lit8 v5, v1, 0x1

    .line 90
    #@5a
    .line 91
    invoke-static {v2, v3, p1, v0, v5}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 92
    .line 93
    #@5d
    .line 94
    goto :goto_0

    #@5e
    .line 95
    :cond_3
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 96
    #@60
    .line 97
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 98
    .line 99
    #@63
    .line 100
    throw p1

    #@64
    .line 101
    :cond_4
    if-ge p1, v6, :cond_5

    .line 102
    #@66
    .line 103
    add-int/lit8 v2, p1, 0x1

    .line 104
    #@68
    .line 105
    invoke-static {p1, v2, v1, v7, v7}, Lax/bd/o0;->b(III[I[I)V

    .line 106
    .line 107
    #@6b
    .line 108
    iget-object p1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 109
    #@6d
    .line 110
    shl-int/2addr v2, v5

    #@6e
    .line 111
    shl-int/lit8 v7, v1, 0x1

    .line 112
    #@70
    .line 113
    invoke-static {p1, v3, p1, v2, v7}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 114
    .line 115
    #@73
    .line 116
    :cond_5
    iget-object p1, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 117
    #@75
    .line 118
    shl-int/lit8 v2, v6, 0x1

    .line 119
    #@77
    .line 120
    aput-object v0, p1, v2

    .line 121
    #@79
    .line 122
    add-int/2addr v2, v5

    #@7a
    .line 123
    aput-object v0, p1, v2

    .line 124
    #@7c
    .line 125
    :cond_6
    :goto_0
    iget p1, p0, Lax/a0/s;->Y:I

    .line 126
    #@7e
    .line 127
    if-ne v1, p1, :cond_7

    .line 128
    #@80
    .line 129
    iput v6, p0, Lax/a0/s;->Y:I

    .line 130
    #@82
    .line 131
    return-object v4

    #@83
    .line 132
    :cond_7
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 133
    #@85
    .line 134
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 135
    .line 136
    #@88
    .line 137
    throw p1

    #@89
    .line 138
    :cond_8
    const-string v1, "Expected index to be within 0..size()-1, but was "

    .line 139
    #@8b
    .line 140
    invoke-static {p1, v1}, Lax/a5/d;->c(ILjava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-object p1

    #@8f
    .line 144
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 145
    .line 146
    #@92
    .line 147
    return-object v0
.end method

.method public final isEmpty()Z
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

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

.method public final j(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)TV;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x1

    #@2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    #@4
    .line 5
    iget v2, p0, Lax/a0/s;->Y:I

    .line 6
    #@6
    .line 7
    if-ge p1, v2, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v0, 0x1

    #@9
    .line 10
    :cond_0
    if-eqz v0, :cond_1

    .line 11
    #@b
    .line 12
    shl-int/2addr p1, v1

    #@c
    .line 13
    add-int/2addr p1, v1

    #@d
    .line 14
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    aget-object v1, v0, p1

    .line 17
    #@11
    .line 18
    aput-object p2, v0, p1

    .line 19
    #@13
    .line 20
    return-object v1

    #@14
    .line 21
    :cond_1
    const-string p2, "Expected index to be within 0..size()-1, but was "

    .line 22
    #@16
    .line 23
    invoke-static {p1, p2}, Lax/a5/d;->c(ILjava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 28
    .line 29
    #@1d
    .line 30
    const/4 p1, 0x0

    #@1e
    .line 31
    return-object p1
.end method

.method public final k(I)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x1

    #@2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    #@4
    .line 5
    iget v2, p0, Lax/a0/s;->Y:I

    .line 6
    #@6
    .line 7
    if-ge p1, v2, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v0, 0x1

    #@9
    .line 10
    :cond_0
    if-eqz v0, :cond_1

    .line 11
    #@b
    .line 12
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    shl-int/2addr p1, v1

    #@e
    .line 15
    add-int/2addr p1, v1

    #@f
    .line 16
    aget-object p1, v0, p1

    .line 17
    #@11
    .line 18
    return-object p1

    #@12
    .line 19
    :cond_1
    const-string v0, "Expected index to be within 0..size()-1, but was "

    .line 20
    #@14
    .line 21
    invoke-static {p1, v0}, Lax/a5/d;->c(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object p1

    #@18
    .line 25
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    const/4 p1, 0x0

    #@1c
    .line 29
    return-object p1
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    goto :goto_0

    #@9
    .line 10
    :cond_0
    const/4 v1, 0x0

    #@a
    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    #@c
    .line 13
    invoke-virtual {p0, v1, p1}, Lax/a0/s;->c(ILjava/lang/Object;)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    goto :goto_1

    #@11
    .line 18
    :cond_1
    invoke-virtual {p0}, Lax/a0/s;->f()I

    .line 19
    .line 20
    #@14
    .line 21
    move-result v2

    #@15
    .line 22
    :goto_1
    if-ltz v2, :cond_2

    .line 23
    #@17
    .line 24
    shl-int/lit8 p1, v2, 0x1

    .line 25
    #@19
    .line 26
    add-int/lit8 p1, p1, 0x1

    .line 27
    #@1b
    .line 28
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    aget-object v1, v0, p1

    .line 31
    #@1f
    .line 32
    aput-object p2, v0, p1

    .line 33
    #@21
    .line 34
    return-object v1

    #@22
    .line 35
    :cond_2
    not-int v2, v2

    #@23
    .line 36
    iget-object v3, p0, Lax/a0/s;->q:[I

    .line 37
    #@25
    .line 38
    array-length v4, v3

    #@26
    .line 39
    if-lt v0, v4, :cond_6

    .line 40
    #@28
    .line 41
    const/16 v4, 0x8

    .line 42
    #@2a
    .line 43
    if-lt v0, v4, :cond_3

    .line 44
    #@2c
    .line 45
    shr-int/lit8 v4, v0, 0x1

    .line 46
    #@2e
    .line 47
    add-int/2addr v4, v0

    #@2f
    .line 48
    goto :goto_2

    #@30
    .line 49
    :cond_3
    const/4 v5, 0x4

    #@31
    .line 50
    if-lt v0, v5, :cond_4

    .line 51
    #@33
    .line 52
    goto :goto_2

    #@34
    .line 53
    :cond_4
    const/4 v4, 0x4

    #@35
    .line 54
    :goto_2
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v3

    #@39
    .line 58
    iput-object v3, p0, Lax/a0/s;->q:[I

    .line 59
    #@3b
    .line 60
    iget-object v3, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 61
    #@3d
    .line 62
    shl-int/lit8 v4, v4, 0x1

    .line 63
    #@3f
    .line 64
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v3

    #@43
    .line 68
    iput-object v3, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 69
    #@45
    .line 70
    iget v3, p0, Lax/a0/s;->Y:I

    .line 71
    #@47
    .line 72
    if-ne v0, v3, :cond_5

    .line 73
    #@49
    .line 74
    goto :goto_3

    #@4a
    .line 75
    :cond_5
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 76
    #@4c
    .line 77
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 78
    .line 79
    #@4f
    .line 80
    throw p1

    #@50
    .line 81
    :cond_6
    :goto_3
    if-ge v2, v0, :cond_7

    .line 82
    #@52
    .line 83
    iget-object v3, p0, Lax/a0/s;->q:[I

    .line 84
    #@54
    .line 85
    add-int/lit8 v4, v2, 0x1

    .line 86
    #@56
    .line 87
    invoke-static {v4, v2, v0, v3, v3}, Lax/bd/o0;->b(III[I[I)V

    .line 88
    .line 89
    #@59
    .line 90
    iget-object v3, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 91
    #@5b
    .line 92
    shl-int/lit8 v4, v4, 0x1

    .line 93
    #@5d
    .line 94
    shl-int/lit8 v5, v2, 0x1

    .line 95
    #@5f
    .line 96
    iget v6, p0, Lax/a0/s;->Y:I

    .line 97
    #@61
    .line 98
    shl-int/lit8 v6, v6, 0x1

    .line 99
    #@63
    .line 100
    invoke-static {v3, v4, v3, v5, v6}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 101
    .line 102
    #@66
    .line 103
    :cond_7
    iget v3, p0, Lax/a0/s;->Y:I

    .line 104
    #@68
    .line 105
    if-ne v0, v3, :cond_8

    .line 106
    #@6a
    .line 107
    iget-object v0, p0, Lax/a0/s;->q:[I

    .line 108
    #@6c
    .line 109
    array-length v4, v0

    #@6d
    .line 110
    if-ge v2, v4, :cond_8

    .line 111
    #@6f
    .line 112
    aput v1, v0, v2

    .line 113
    #@71
    .line 114
    iget-object v0, p0, Lax/a0/s;->X:[Ljava/lang/Object;

    .line 115
    #@73
    .line 116
    shl-int/lit8 v1, v2, 0x1

    .line 117
    #@75
    .line 118
    aput-object p1, v0, v1

    .line 119
    #@77
    .line 120
    add-int/lit8 v1, v1, 0x1

    .line 121
    #@79
    .line 122
    aput-object p2, v0, v1

    .line 123
    #@7b
    .line 124
    add-int/lit8 v3, v3, 0x1

    .line 125
    #@7d
    .line 126
    iput v3, p0, Lax/a0/s;->Y:I

    .line 127
    #@7f
    .line 128
    const/4 p1, 0x0

    #@80
    .line 129
    return-object p1

    #@81
    .line 130
    :cond_8
    new-instance p1, Ljava/util/ConcurrentModificationException;

    .line 131
    #@83
    .line 132
    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 133
    .line 134
    #@86
    .line 135
    throw p1
.end method

.method public final putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    if-nez v0, :cond_0

    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p1, p2}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    return-object p1

    #@b
    .line 12
    :cond_0
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    #@0
    .line 24
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    #@3
    move-result p1

    #@4
    if-ltz p1, :cond_0

    #@6
    .line 25
    invoke-virtual {p0, p1}, Lax/a0/s;->i(I)Ljava/lang/Object;

    #@9
    move-result-object p1

    #@a
    return-object p1

    #@b
    :cond_0
    const/4 p1, 0x0

    #@c
    return-object p1
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p1}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    invoke-static {p2, v0}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result p2

    #@e
    .line 15
    if-eqz p2, :cond_0

    .line 16
    #@10
    .line 17
    invoke-virtual {p0, p1}, Lax/a0/s;->i(I)Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    const/4 p1, 0x1

    #@14
    .line 21
    return p1

    #@15
    .line 22
    :cond_0
    const/4 p1, 0x0

    #@16
    .line 23
    return p1
.end method

.method public final replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    #@0
    .line 24
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    #@3
    move-result p1

    #@4
    if-ltz p1, :cond_0

    #@6
    .line 25
    invoke-virtual {p0, p1, p2}, Lax/a0/s;->j(ILjava/lang/Object;)Ljava/lang/Object;

    #@9
    move-result-object p1

    #@a
    return-object p1

    #@b
    :cond_0
    const/4 p1, 0x0

    #@c
    return-object p1
.end method

.method public final replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;TV;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/a0/s;->d(Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p1}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    invoke-static {p2, v0}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result p2

    #@e
    .line 15
    if-eqz p2, :cond_0

    .line 16
    #@10
    .line 17
    invoke-virtual {p0, p1, p3}, Lax/a0/s;->j(ILjava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    const/4 p1, 0x1

    #@14
    .line 21
    return p1

    #@15
    .line 22
    :cond_0
    const/4 p1, 0x0

    #@16
    .line 23
    return p1
.end method

.method public final size()I
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/a0/s;->Y:I

    .line 2
    #@2
    .line 3
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/s;->isEmpty()Z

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
    iget v0, p0, Lax/a0/s;->Y:I

    .line 11
    #@b
    .line 12
    mul-int/lit8 v0, v0, 0x1c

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
    iget v0, p0, Lax/a0/s;->Y:I

    .line 25
    #@19
    .line 26
    const/4 v2, 0x0

    #@1a
    .line 27
    :goto_0
    if-ge v2, v0, :cond_4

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
    invoke-virtual {p0, v2}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v3

    #@27
    .line 40
    const-string v4, "(this Map)"

    .line 41
    #@29
    .line 42
    if-eq v3, v1, :cond_2

    .line 43
    #@2b
    .line 44
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    #@2e
    .line 47
    goto :goto_1

    #@2f
    .line 48
    :cond_2
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    #@32
    .line 51
    :goto_1
    const/16 v3, 0x3d

    .line 52
    #@34
    .line 53
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    #@37
    .line 56
    invoke-virtual {p0, v2}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v3

    #@3b
    .line 60
    if-eq v3, v1, :cond_3

    .line 61
    #@3d
    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    #@40
    .line 65
    goto :goto_2

    #@41
    .line 66
    :cond_3
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    #@44
    .line 69
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :cond_4
    const/16 v0, 0x7d

    .line 73
    #@49
    .line 74
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    #@4c
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v0

    #@50
    .line 81
    return-object v0
.end method
