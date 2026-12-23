# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 12 methods • 2 annotations • max 11 registers

.class public Lax/c3/d1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/d1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/d1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/Random;

.field private final b:[I

.field private final c:[I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    #@0
    .line 28
    new-instance v0, Ljava/util/Random;

    #@2
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    #@5
    invoke-direct {p0, p1, v0}, Lax/c3/d1$a;-><init>(ILjava/util/Random;)V

    #@8
    return-void
.end method

.method private constructor <init>(ILjava/util/Random;)V
    .locals 0

    #@0
    .line 27
    invoke-static {p1, p2}, Lax/c3/d1$a;->h(ILjava/util/Random;)[I

    #@3
    move-result-object p1

    #@4
    invoke-direct {p0, p1, p2}, Lax/c3/d1$a;-><init>([ILjava/util/Random;)V

    #@7
    return-void
.end method

.method private constructor <init>([ILjava/util/Random;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/d1$a;->b:[I

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c3/d1$a;->a:Ljava/util/Random;

    .line 7
    #@7
    .line 8
    array-length p2, p1

    #@8
    .line 9
    new-array p2, p2, [I

    .line 10
    #@a
    .line 11
    iput-object p2, p0, Lax/c3/d1$a;->c:[I

    .line 12
    #@c
    .line 13
    const/4 p2, 0x0

    #@d
    .line 14
    :goto_0
    array-length v0, p1

    #@e
    .line 15
    if-ge p2, v0, :cond_0

    .line 16
    #@10
    .line 17
    iget-object v0, p0, Lax/c3/d1$a;->c:[I

    .line 18
    #@12
    .line 19
    aget v1, p1, p2

    .line 20
    #@14
    .line 21
    aput p2, v0, v1

    .line 22
    #@16
    .line 23
    add-int/lit8 p2, p2, 0x1

    .line 24
    #@18
    .line 25
    goto :goto_0

    #@19
    .line 26
    :cond_0
    return-void
.end method

.method private static h(ILjava/util/Random;)[I
    .locals 5

    #@0
    .line 1
    new-array v0, p0, [I

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    :goto_0
    if-ge v1, p0, :cond_0

    .line 5
    #@5
    .line 6
    add-int/lit8 v2, v1, 0x1

    .line 7
    #@7
    .line 8
    invoke-virtual {p1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v3

    #@b
    .line 12
    aget v4, v0, v3

    .line 13
    #@d
    .line 14
    aput v4, v0, v1

    .line 15
    #@f
    .line 16
    aput v1, v0, v3

    .line 17
    #@11
    .line 18
    move v1, v2

    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(II)Lax/c3/d1;
    .locals 6

    #@0
    .line 1
    sub-int v0, p2, p1

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/d1$a;->b:[I

    .line 4
    #@4
    .line 5
    array-length v1, v1

    #@5
    .line 6
    sub-int/2addr v1, v0

    #@6
    .line 7
    new-array v1, v1, [I

    .line 8
    #@8
    .line 9
    const/4 v2, 0x0

    #@9
    .line 10
    const/4 v3, 0x0

    #@a
    .line 11
    :goto_0
    iget-object v4, p0, Lax/c3/d1$a;->b:[I

    .line 12
    #@c
    .line 13
    array-length v5, v4

    #@d
    .line 14
    if-ge v2, v5, :cond_2

    .line 15
    #@f
    .line 16
    aget v4, v4, v2

    .line 17
    #@11
    .line 18
    if-lt v4, p1, :cond_0

    .line 19
    #@13
    .line 20
    if-ge v4, p2, :cond_0

    .line 21
    #@15
    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 23
    #@17
    .line 24
    goto :goto_1

    #@18
    .line 25
    :cond_0
    sub-int v5, v2, v3

    .line 26
    #@1a
    .line 27
    if-lt v4, p1, :cond_1

    .line 28
    #@1c
    .line 29
    sub-int/2addr v4, v0

    #@1d
    .line 30
    :cond_1
    aput v4, v1, v5

    .line 31
    #@1f
    .line 32
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 33
    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_2
    new-instance p1, Lax/c3/d1$a;

    .line 36
    #@24
    .line 37
    new-instance p2, Ljava/util/Random;

    .line 38
    #@26
    .line 39
    iget-object v0, p0, Lax/c3/d1$a;->a:Ljava/util/Random;

    .line 40
    #@28
    .line 41
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-wide v2

    #@2c
    .line 45
    invoke-direct {p2, v2, v3}, Ljava/util/Random;-><init>(J)V

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-direct {p1, v1, p2}, Lax/c3/d1$a;-><init>([ILjava/util/Random;)V

    .line 49
    .line 50
    #@32
    .line 51
    return-object p1
.end method

.method public b()I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d1$a;->b:[I

    .line 2
    #@2
    .line 3
    array-length v1, v0

    #@3
    .line 4
    if-lez v1, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    aget v0, v0, v1

    .line 8
    #@8
    .line 9
    return v0

    #@9
    .line 10
    :cond_0
    const/4 v0, -0x1

    #@a
    .line 11
    return v0
.end method

.method public c(I)I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d1$a;->c:[I

    .line 2
    #@2
    .line 3
    aget p1, v0, p1

    .line 4
    #@4
    .line 5
    const/4 v0, -0x1

    #@5
    .line 6
    add-int/2addr p1, v0

    #@6
    .line 7
    if-ltz p1, :cond_0

    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/c3/d1$a;->b:[I

    .line 10
    #@a
    .line 11
    aget p1, v0, p1

    .line 12
    #@c
    .line 13
    return p1

    #@d
    .line 14
    :cond_0
    return v0
.end method

.method public d(I)I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d1$a;->c:[I

    .line 2
    #@2
    .line 3
    aget p1, v0, p1

    .line 4
    #@4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/c3/d1$a;->b:[I

    .line 8
    #@8
    .line 9
    array-length v1, v0

    #@9
    .line 10
    if-ge p1, v1, :cond_0

    .line 11
    #@b
    .line 12
    aget p1, v0, p1

    .line 13
    #@d
    .line 14
    return p1

    #@e
    .line 15
    :cond_0
    const/4 p1, -0x1

    #@f
    .line 16
    return p1
.end method

.method public e(II)Lax/c3/d1;
    .locals 8

    #@0
    .line 1
    new-array v0, p2, [I

    .line 2
    #@2
    .line 3
    new-array v1, p2, [I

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
    if-ge v3, p2, :cond_0

    .line 8
    #@8
    .line 9
    iget-object v4, p0, Lax/c3/d1$a;->a:Ljava/util/Random;

    .line 10
    #@a
    .line 11
    iget-object v5, p0, Lax/c3/d1$a;->b:[I

    .line 12
    #@c
    .line 13
    array-length v5, v5

    #@d
    .line 14
    add-int/lit8 v5, v5, 0x1

    .line 15
    #@f
    .line 16
    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    .line 17
    .line 18
    #@12
    .line 19
    move-result v4

    #@13
    .line 20
    aput v4, v0, v3

    .line 21
    #@15
    .line 22
    iget-object v4, p0, Lax/c3/d1$a;->a:Ljava/util/Random;

    .line 23
    #@17
    .line 24
    add-int/lit8 v5, v3, 0x1

    .line 25
    #@19
    .line 26
    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v4

    #@1d
    .line 30
    aget v6, v1, v4

    .line 31
    #@1f
    .line 32
    aput v6, v1, v3

    .line 33
    #@21
    .line 34
    add-int/2addr v3, p1

    #@22
    .line 35
    aput v3, v1, v4

    .line 36
    #@24
    .line 37
    move v3, v5

    #@25
    .line 38
    goto :goto_0

    #@26
    .line 39
    :cond_0
    invoke-static {v0}, Ljava/util/Arrays;->sort([I)V

    .line 40
    .line 41
    #@29
    .line 42
    iget-object v3, p0, Lax/c3/d1$a;->b:[I

    .line 43
    #@2b
    .line 44
    array-length v3, v3

    #@2c
    .line 45
    add-int/2addr v3, p2

    #@2d
    .line 46
    new-array v3, v3, [I

    .line 47
    #@2f
    .line 48
    const/4 v4, 0x0

    #@30
    .line 49
    const/4 v5, 0x0

    #@31
    .line 50
    :goto_1
    iget-object v6, p0, Lax/c3/d1$a;->b:[I

    .line 51
    #@33
    .line 52
    array-length v7, v6

    #@34
    .line 53
    add-int/2addr v7, p2

    #@35
    .line 54
    if-ge v2, v7, :cond_3

    .line 55
    #@37
    .line 56
    if-ge v4, p2, :cond_1

    .line 57
    #@39
    .line 58
    aget v7, v0, v4

    .line 59
    #@3b
    .line 60
    if-ne v5, v7, :cond_1

    .line 61
    #@3d
    .line 62
    add-int/lit8 v6, v4, 0x1

    .line 63
    #@3f
    .line 64
    aget v4, v1, v4

    .line 65
    #@41
    .line 66
    aput v4, v3, v2

    .line 67
    #@43
    .line 68
    move v4, v6

    #@44
    .line 69
    goto :goto_2

    #@45
    .line 70
    :cond_1
    add-int/lit8 v7, v5, 0x1

    .line 71
    #@47
    .line 72
    aget v5, v6, v5

    .line 73
    #@49
    .line 74
    aput v5, v3, v2

    .line 75
    #@4b
    .line 76
    if-lt v5, p1, :cond_2

    .line 77
    #@4d
    .line 78
    add-int/2addr v5, p2

    #@4e
    .line 79
    aput v5, v3, v2

    .line 80
    #@50
    .line 81
    :cond_2
    move v5, v7

    #@51
    .line 82
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 83
    #@53
    .line 84
    goto :goto_1

    #@54
    .line 85
    :cond_3
    new-instance p1, Lax/c3/d1$a;

    .line 86
    #@56
    .line 87
    new-instance p2, Ljava/util/Random;

    .line 88
    #@58
    .line 89
    iget-object v0, p0, Lax/c3/d1$a;->a:Ljava/util/Random;

    .line 90
    #@5a
    .line 91
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-wide v0

    #@5e
    .line 95
    invoke-direct {p2, v0, v1}, Ljava/util/Random;-><init>(J)V

    .line 96
    .line 97
    #@61
    .line 98
    invoke-direct {p1, v3, p2}, Lax/c3/d1$a;-><init>([ILjava/util/Random;)V

    .line 99
    .line 100
    #@64
    .line 101
    return-object p1
.end method

.method public f()I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d1$a;->b:[I

    .line 2
    #@2
    .line 3
    array-length v1, v0

    #@3
    .line 4
    if-lez v1, :cond_0

    .line 5
    #@5
    .line 6
    array-length v1, v0

    #@6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    #@8
    .line 9
    aget v0, v0, v1

    .line 10
    #@a
    .line 11
    return v0

    #@b
    .line 12
    :cond_0
    const/4 v0, -0x1

    #@c
    .line 13
    return v0
.end method

.method public g()Lax/c3/d1;
    .locals 4

    #@0
    .line 1
    new-instance v0, Lax/c3/d1$a;

    .line 2
    #@2
    .line 3
    new-instance v1, Ljava/util/Random;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/c3/d1$a;->a:Ljava/util/Random;

    .line 6
    #@6
    .line 7
    invoke-virtual {v2}, Ljava/util/Random;->nextLong()J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v2

    #@a
    .line 11
    invoke-direct {v1, v2, v3}, Ljava/util/Random;-><init>(J)V

    .line 12
    .line 13
    #@d
    .line 14
    const/4 v2, 0x0

    #@e
    .line 15
    invoke-direct {v0, v2, v1}, Lax/c3/d1$a;-><init>(ILjava/util/Random;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-object v0
.end method

.method public getLength()I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d1$a;->b:[I

    .line 2
    #@2
    .line 3
    array-length v0, v0

    #@3
    .line 4
    return v0
.end method
