# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 12 methods • 1 annotations • max 14 registers

.class public final Lax/a0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# instance fields
.field public synthetic X:[J

.field public synthetic Y:[Ljava/lang/Object;

.field public synthetic Z:I

.field public synthetic q:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x4

    #@4
    .line 5
    :goto_0
    const/16 v1, 0x20

    .line 6
    #@6
    .line 7
    const/16 v2, 0x50

    .line 8
    #@8
    .line 9
    if-ge v0, v1, :cond_1

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    shl-int/2addr v1, v0

    #@c
    .line 13
    add-int/lit8 v1, v1, -0xc

    .line 14
    #@e
    .line 15
    if-gt v2, v1, :cond_0

    .line 16
    #@10
    .line 17
    move v2, v1

    #@11
    .line 18
    goto :goto_1

    #@12
    .line 19
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_1
    :goto_1
    div-int/lit8 v2, v2, 0x8

    .line 23
    #@17
    .line 24
    new-array v0, v2, [J

    .line 25
    #@19
    .line 26
    iput-object v0, p0, Lax/a0/i;->X:[J

    .line 27
    #@1b
    .line 28
    new-array v0, v2, [Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    iput-object v0, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    return-void
.end method


# virtual methods
.method public final a(JLjava/lang/Long;)V
    .locals 9

    #@0
    .line 1
    iget v0, p0, Lax/a0/i;->Z:I

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 6
    #@6
    .line 7
    add-int/lit8 v2, v0, -0x1

    .line 8
    #@8
    .line 9
    aget-wide v2, v1, v2

    .line 10
    #@a
    .line 11
    cmp-long v1, p1, v2

    .line 12
    #@c
    .line 13
    if-gtz v1, :cond_0

    .line 14
    #@e
    .line 15
    invoke-virtual {p0, p1, p2, p3}, Lax/a0/i;->g(JLjava/lang/Object;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-void

    #@12
    .line 19
    :cond_0
    iget-boolean v1, p0, Lax/a0/i;->q:Z

    .line 20
    #@14
    .line 21
    if-eqz v1, :cond_4

    .line 22
    #@16
    .line 23
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 24
    #@18
    .line 25
    array-length v2, v1

    #@19
    .line 26
    if-lt v0, v2, :cond_4

    .line 27
    #@1b
    .line 28
    iget-object v2, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    const/4 v3, 0x0

    #@1e
    .line 31
    const/4 v4, 0x0

    #@1f
    .line 32
    const/4 v5, 0x0

    #@20
    .line 33
    :goto_0
    if-ge v4, v0, :cond_3

    .line 34
    #@22
    .line 35
    aget-object v6, v2, v4

    .line 36
    #@24
    .line 37
    sget-object v7, Lax/a0/j;->a:Ljava/lang/Object;

    .line 38
    #@26
    .line 39
    if-eq v6, v7, :cond_2

    .line 40
    #@28
    .line 41
    if-eq v4, v5, :cond_1

    .line 42
    #@2a
    .line 43
    aget-wide v7, v1, v4

    .line 44
    #@2c
    .line 45
    aput-wide v7, v1, v5

    .line 46
    #@2e
    .line 47
    aput-object v6, v2, v5

    .line 48
    #@30
    .line 49
    const/4 v6, 0x0

    #@31
    .line 50
    aput-object v6, v2, v4

    .line 51
    #@33
    .line 52
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 53
    #@35
    .line 54
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 55
    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_3
    iput-boolean v3, p0, Lax/a0/i;->q:Z

    .line 58
    #@3a
    .line 59
    iput v5, p0, Lax/a0/i;->Z:I

    .line 60
    #@3c
    .line 61
    move v0, v5

    #@3d
    .line 62
    :cond_4
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 63
    #@3f
    .line 64
    array-length v1, v1

    #@40
    .line 65
    const/4 v2, 0x1

    #@41
    .line 66
    if-lt v0, v1, :cond_7

    .line 67
    #@43
    .line 68
    add-int/lit8 v1, v0, 0x1

    .line 69
    #@45
    .line 70
    mul-int/lit8 v1, v1, 0x8

    .line 71
    #@47
    .line 72
    const/4 v3, 0x4

    #@48
    .line 73
    :goto_1
    const/16 v4, 0x20

    .line 74
    #@4a
    .line 75
    if-ge v3, v4, :cond_6

    .line 76
    #@4c
    .line 77
    shl-int v4, v2, v3

    .line 78
    #@4e
    .line 79
    add-int/lit8 v4, v4, -0xc

    .line 80
    #@50
    .line 81
    if-gt v1, v4, :cond_5

    .line 82
    #@52
    .line 83
    move v1, v4

    #@53
    .line 84
    goto :goto_2

    #@54
    .line 85
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 86
    #@56
    .line 87
    goto :goto_1

    #@57
    .line 88
    :cond_6
    :goto_2
    div-int/lit8 v1, v1, 0x8

    .line 89
    #@59
    .line 90
    iget-object v3, p0, Lax/a0/i;->X:[J

    .line 91
    #@5b
    .line 92
    invoke-static {v3, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v3

    #@5f
    .line 96
    iput-object v3, p0, Lax/a0/i;->X:[J

    .line 97
    #@61
    .line 98
    iget-object v3, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 99
    #@63
    .line 100
    invoke-static {v3, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v1

    #@67
    .line 104
    iput-object v1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 105
    #@69
    .line 106
    :cond_7
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 107
    #@6b
    .line 108
    aput-wide p1, v1, v0

    .line 109
    #@6d
    .line 110
    iget-object p1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 111
    #@6f
    .line 112
    aput-object p3, p1, v0

    .line 113
    #@71
    .line 114
    add-int/2addr v0, v2

    #@72
    .line 115
    iput v0, p0, Lax/a0/i;->Z:I

    .line 116
    #@74
    .line 117
    return-void
.end method

.method public final b()V
    .locals 5

    #@0
    .line 1
    iget v0, p0, Lax/a0/i;->Z:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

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
    if-ge v3, v0, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v4, 0x0

    #@9
    .line 10
    aput-object v4, v1, v3

    .line 11
    #@b
    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    iput v2, p0, Lax/a0/i;->Z:I

    .line 16
    #@10
    .line 17
    iput-boolean v2, p0, Lax/a0/i;->q:Z

    .line 18
    #@12
    .line 19
    return-void
.end method

.method public final c()Lax/a0/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lax/a0/i<",
            "TE;>;"
        }
    .end annotation

    #@0
    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    check-cast v0, Lax/a0/i;

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    check-cast v1, [J

    .line 17
    #@11
    .line 18
    iput-object v1, v0, Lax/a0/i;->X:[J

    .line 19
    #@13
    .line 20
    iget-object v1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v1

    #@19
    .line 26
    check-cast v1, [Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    iput-object v1, v0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/i;->c()Lax/a0/i;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    return-object v0
.end method

.method public final d(J)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TE;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/i;->X:[J

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/i;->Z:I

    .line 4
    #@4
    .line 5
    invoke-static {p1, p2, v0, v1}, Lax/b0/a;->b(J[JI)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result p1

    #@8
    .line 9
    if-ltz p1, :cond_1

    .line 10
    #@a
    .line 11
    iget-object p2, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    aget-object p1, p2, p1

    .line 14
    #@e
    .line 15
    sget-object p2, Lax/a0/j;->a:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    return-object p1

    #@14
    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    #@15
    .line 22
    return-object p1
.end method

.method public final e(J)Ljava/lang/Object;
    .locals 3

    #@0
    .line 1
    const-wide/16 v0, -0x1

    .line 2
    #@2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 8
    #@8
    .line 9
    iget v2, p0, Lax/a0/i;->Z:I

    .line 10
    #@a
    .line 11
    invoke-static {p1, p2, v1, v2}, Lax/b0/a;->b(J[JI)I

    .line 12
    .line 13
    #@d
    .line 14
    move-result p1

    #@e
    .line 15
    if-ltz p1, :cond_1

    .line 16
    #@10
    .line 17
    iget-object p2, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    aget-object p1, p2, p1

    .line 20
    #@14
    .line 21
    sget-object p2, Lax/a0/j;->a:Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    if-ne p1, p2, :cond_0

    .line 24
    #@18
    .line 25
    goto :goto_0

    #@19
    .line 26
    :cond_0
    return-object p1

    #@1a
    .line 27
    :cond_1
    :goto_0
    return-object v0
.end method

.method public final f(I)J
    .locals 9

    #@0
    .line 1
    if-ltz p1, :cond_4

    .line 2
    #@2
    .line 3
    iget v0, p0, Lax/a0/i;->Z:I

    .line 4
    #@4
    .line 5
    if-ge p1, v0, :cond_4

    .line 6
    #@6
    .line 7
    iget-boolean v1, p0, Lax/a0/i;->q:Z

    .line 8
    #@8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    #@a
    .line 11
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 12
    #@c
    .line 13
    iget-object v2, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    const/4 v3, 0x0

    #@f
    .line 16
    const/4 v4, 0x0

    #@10
    .line 17
    const/4 v5, 0x0

    #@11
    .line 18
    :goto_0
    if-ge v4, v0, :cond_2

    .line 19
    #@13
    .line 20
    aget-object v6, v2, v4

    .line 21
    #@15
    .line 22
    sget-object v7, Lax/a0/j;->a:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    if-eq v6, v7, :cond_1

    .line 25
    #@19
    .line 26
    if-eq v4, v5, :cond_0

    .line 27
    #@1b
    .line 28
    aget-wide v7, v1, v4

    .line 29
    #@1d
    .line 30
    aput-wide v7, v1, v5

    .line 31
    #@1f
    .line 32
    aput-object v6, v2, v5

    .line 33
    #@21
    .line 34
    const/4 v6, 0x0

    #@22
    .line 35
    aput-object v6, v2, v4

    .line 36
    #@24
    .line 37
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 38
    #@26
    .line 39
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_2
    iput-boolean v3, p0, Lax/a0/i;->q:Z

    .line 43
    #@2b
    .line 44
    iput v5, p0, Lax/a0/i;->Z:I

    .line 45
    #@2d
    .line 46
    :cond_3
    iget-object v0, p0, Lax/a0/i;->X:[J

    .line 47
    #@2f
    .line 48
    aget-wide v1, v0, p1

    .line 49
    #@31
    .line 50
    return-wide v1

    #@32
    .line 51
    :cond_4
    const-string v0, "Expected index to be within 0..size()-1, but was "

    .line 52
    #@34
    .line 53
    invoke-static {p1, v0}, Lax/a5/d;->c(ILjava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object p1

    #@38
    .line 57
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    const-wide/16 v0, 0x0

    .line 61
    #@3d
    .line 62
    return-wide v0
.end method

.method public final g(JLjava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)V"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/i;->X:[J

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/i;->Z:I

    .line 4
    #@4
    .line 5
    invoke-static {p1, p2, v0, v1}, Lax/b0/a;->b(J[JI)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    if-ltz v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object p1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    aput-object p3, p1, v0

    .line 14
    #@e
    .line 15
    return-void

    #@f
    .line 16
    :cond_0
    not-int v0, v0

    #@10
    .line 17
    iget v1, p0, Lax/a0/i;->Z:I

    .line 18
    #@12
    .line 19
    sget-object v2, Lax/a0/j;->a:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    if-ge v0, v1, :cond_1

    .line 22
    #@16
    .line 23
    iget-object v3, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    aget-object v4, v3, v0

    .line 26
    #@1a
    .line 27
    if-ne v4, v2, :cond_1

    .line 28
    #@1c
    .line 29
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 30
    #@1e
    .line 31
    aput-wide p1, v1, v0

    .line 32
    #@20
    .line 33
    aput-object p3, v3, v0

    .line 34
    #@22
    .line 35
    return-void

    #@23
    .line 36
    :cond_1
    iget-boolean v3, p0, Lax/a0/i;->q:Z

    .line 37
    #@25
    .line 38
    if-eqz v3, :cond_5

    .line 39
    #@27
    .line 40
    iget-object v3, p0, Lax/a0/i;->X:[J

    .line 41
    #@29
    .line 42
    array-length v4, v3

    #@2a
    .line 43
    if-lt v1, v4, :cond_5

    .line 44
    #@2c
    .line 45
    iget-object v0, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 46
    #@2e
    .line 47
    const/4 v4, 0x0

    #@2f
    .line 48
    const/4 v5, 0x0

    #@30
    .line 49
    const/4 v6, 0x0

    #@31
    .line 50
    :goto_0
    if-ge v5, v1, :cond_4

    .line 51
    #@33
    .line 52
    aget-object v7, v0, v5

    .line 53
    #@35
    .line 54
    if-eq v7, v2, :cond_3

    .line 55
    #@37
    .line 56
    if-eq v5, v6, :cond_2

    .line 57
    #@39
    .line 58
    aget-wide v8, v3, v5

    .line 59
    #@3b
    .line 60
    aput-wide v8, v3, v6

    .line 61
    #@3d
    .line 62
    aput-object v7, v0, v6

    .line 63
    #@3f
    .line 64
    const/4 v7, 0x0

    #@40
    .line 65
    aput-object v7, v0, v5

    .line 66
    #@42
    .line 67
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 68
    #@44
    .line 69
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :cond_4
    iput-boolean v4, p0, Lax/a0/i;->q:Z

    .line 73
    #@49
    .line 74
    iput v6, p0, Lax/a0/i;->Z:I

    .line 75
    #@4b
    .line 76
    iget-object v0, p0, Lax/a0/i;->X:[J

    .line 77
    #@4d
    .line 78
    invoke-static {p1, p2, v0, v6}, Lax/b0/a;->b(J[JI)I

    .line 79
    .line 80
    #@50
    .line 81
    move-result v0

    #@51
    .line 82
    not-int v0, v0

    #@52
    .line 83
    :cond_5
    iget v1, p0, Lax/a0/i;->Z:I

    .line 84
    #@54
    .line 85
    iget-object v2, p0, Lax/a0/i;->X:[J

    .line 86
    #@56
    .line 87
    array-length v2, v2

    #@57
    .line 88
    const/4 v3, 0x1

    #@58
    .line 89
    if-lt v1, v2, :cond_8

    .line 90
    #@5a
    .line 91
    add-int/2addr v1, v3

    #@5b
    .line 92
    mul-int/lit8 v1, v1, 0x8

    .line 93
    #@5d
    .line 94
    const/4 v2, 0x4

    #@5e
    .line 95
    :goto_1
    const/16 v4, 0x20

    .line 96
    #@60
    .line 97
    if-ge v2, v4, :cond_7

    .line 98
    #@62
    .line 99
    shl-int v4, v3, v2

    .line 100
    #@64
    .line 101
    add-int/lit8 v4, v4, -0xc

    .line 102
    #@66
    .line 103
    if-gt v1, v4, :cond_6

    .line 104
    #@68
    .line 105
    move v1, v4

    #@69
    .line 106
    goto :goto_2

    #@6a
    .line 107
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 108
    #@6c
    .line 109
    goto :goto_1

    #@6d
    .line 110
    :cond_7
    :goto_2
    div-int/lit8 v1, v1, 0x8

    .line 111
    #@6f
    .line 112
    iget-object v2, p0, Lax/a0/i;->X:[J

    .line 113
    #@71
    .line 114
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v2

    #@75
    .line 118
    iput-object v2, p0, Lax/a0/i;->X:[J

    .line 119
    #@77
    .line 120
    iget-object v2, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 121
    #@79
    .line 122
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v1

    #@7d
    .line 126
    iput-object v1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 127
    #@7f
    .line 128
    :cond_8
    iget v1, p0, Lax/a0/i;->Z:I

    .line 129
    #@81
    .line 130
    sub-int/2addr v1, v0

    #@82
    .line 131
    if-eqz v1, :cond_9

    .line 132
    #@84
    .line 133
    iget-object v2, p0, Lax/a0/i;->X:[J

    .line 134
    #@86
    .line 135
    add-int/lit8 v4, v0, 0x1

    .line 136
    #@88
    .line 137
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    #@8b
    .line 140
    invoke-static {v2, v0, v2, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 141
    .line 142
    #@8e
    .line 143
    iget-object v1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 144
    #@90
    .line 145
    iget v2, p0, Lax/a0/i;->Z:I

    .line 146
    #@92
    .line 147
    invoke-static {v1, v4, v1, v0, v2}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 148
    .line 149
    #@95
    .line 150
    :cond_9
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 151
    #@97
    .line 152
    aput-wide p1, v1, v0

    .line 153
    #@99
    .line 154
    iget-object p1, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 155
    #@9b
    .line 156
    aput-object p3, p1, v0

    .line 157
    #@9d
    .line 158
    iget p1, p0, Lax/a0/i;->Z:I

    .line 159
    #@9f
    .line 160
    add-int/2addr p1, v3

    #@a0
    .line 161
    iput p1, p0, Lax/a0/i;->Z:I

    .line 162
    #@a2
    .line 163
    return-void
.end method

.method public final h()I
    .locals 9

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/i;->q:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    #@4
    .line 5
    iget v0, p0, Lax/a0/i;->Z:I

    .line 6
    #@6
    .line 7
    iget-object v1, p0, Lax/a0/i;->X:[J

    .line 8
    #@8
    .line 9
    iget-object v2, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    const/4 v3, 0x0

    #@b
    .line 12
    const/4 v4, 0x0

    #@c
    .line 13
    const/4 v5, 0x0

    #@d
    .line 14
    :goto_0
    if-ge v4, v0, :cond_2

    .line 15
    #@f
    .line 16
    aget-object v6, v2, v4

    .line 17
    #@11
    .line 18
    sget-object v7, Lax/a0/j;->a:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    if-eq v6, v7, :cond_1

    .line 21
    #@15
    .line 22
    if-eq v4, v5, :cond_0

    .line 23
    #@17
    .line 24
    aget-wide v7, v1, v4

    .line 25
    #@19
    .line 26
    aput-wide v7, v1, v5

    .line 27
    #@1b
    .line 28
    aput-object v6, v2, v5

    .line 29
    #@1d
    .line 30
    const/4 v6, 0x0

    #@1e
    .line 31
    aput-object v6, v2, v4

    .line 32
    #@20
    .line 33
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 34
    #@22
    .line 35
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 36
    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :cond_2
    iput-boolean v3, p0, Lax/a0/i;->q:Z

    .line 39
    #@27
    .line 40
    iput v5, p0, Lax/a0/i;->Z:I

    .line 41
    #@29
    .line 42
    :cond_3
    iget v0, p0, Lax/a0/i;->Z:I

    .line 43
    #@2b
    .line 44
    return v0
.end method

.method public final i(I)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-ltz p1, :cond_4

    .line 3
    #@3
    .line 4
    iget v1, p0, Lax/a0/i;->Z:I

    .line 5
    #@5
    .line 6
    if-ge p1, v1, :cond_4

    .line 7
    #@7
    .line 8
    iget-boolean v2, p0, Lax/a0/i;->q:Z

    .line 9
    #@9
    .line 10
    if-eqz v2, :cond_3

    .line 11
    #@b
    .line 12
    iget-object v2, p0, Lax/a0/i;->X:[J

    .line 13
    #@d
    .line 14
    iget-object v3, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    const/4 v4, 0x0

    #@10
    .line 17
    const/4 v5, 0x0

    #@11
    .line 18
    const/4 v6, 0x0

    #@12
    .line 19
    :goto_0
    if-ge v5, v1, :cond_2

    .line 20
    #@14
    .line 21
    aget-object v7, v3, v5

    .line 22
    #@16
    .line 23
    sget-object v8, Lax/a0/j;->a:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    if-eq v7, v8, :cond_1

    .line 26
    #@1a
    .line 27
    if-eq v5, v6, :cond_0

    .line 28
    #@1c
    .line 29
    aget-wide v8, v2, v5

    .line 30
    #@1e
    .line 31
    aput-wide v8, v2, v6

    .line 32
    #@20
    .line 33
    aput-object v7, v3, v6

    .line 34
    #@22
    .line 35
    aput-object v0, v3, v5

    .line 36
    #@24
    .line 37
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 38
    #@26
    .line 39
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_2
    iput-boolean v4, p0, Lax/a0/i;->q:Z

    .line 43
    #@2b
    .line 44
    iput v6, p0, Lax/a0/i;->Z:I

    .line 45
    #@2d
    .line 46
    :cond_3
    iget-object v0, p0, Lax/a0/i;->Y:[Ljava/lang/Object;

    .line 47
    #@2f
    .line 48
    aget-object p1, v0, p1

    .line 49
    #@31
    .line 50
    return-object p1

    #@32
    .line 51
    :cond_4
    const-string v1, "Expected index to be within 0..size()-1, but was "

    .line 52
    #@34
    .line 53
    invoke-static {p1, v1}, Lax/a5/d;->c(ILjava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object p1

    #@38
    .line 57
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/i;->h()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-gtz v0, :cond_0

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
    iget v0, p0, Lax/a0/i;->Z:I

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
    iget v0, p0, Lax/a0/i;->Z:I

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
    invoke-virtual {p0, v2}, Lax/a0/i;->f(I)J

    .line 37
    .line 38
    #@26
    .line 39
    move-result-wide v3

    #@27
    .line 40
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    #@2a
    .line 43
    const/16 v3, 0x3d

    .line 44
    #@2c
    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {p0, v2}, Lax/a0/i;->i(I)Ljava/lang/Object;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v3

    #@33
    .line 52
    if-eq v3, v1, :cond_2

    .line 53
    #@35
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_2
    const-string v3, "(this Map)"

    .line 59
    #@3b
    .line 60
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    #@3e
    .line 63
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 64
    #@40
    .line 65
    goto :goto_0

    #@41
    .line 66
    :cond_3
    const/16 v0, 0x7d

    .line 67
    #@43
    .line 68
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    #@46
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v0

    #@4a
    .line 75
    return-object v0
.end method
