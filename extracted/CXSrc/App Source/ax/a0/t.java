# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 8 methods • 1 annotations • max 9 registers

.class public final Lax/a0/t;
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
.field public synthetic X:[I

.field public synthetic Y:[Ljava/lang/Object;

.field public synthetic Z:I

.field public synthetic q:Z


# direct methods
.method public constructor <init>()V
    .locals 4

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
    const/4 v1, 0x4

    #@5
    .line 6
    :goto_0
    const/16 v2, 0x20

    .line 7
    #@7
    .line 8
    const/16 v3, 0x28

    .line 9
    #@9
    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    #@b
    .line 12
    const/4 v2, 0x1

    #@c
    .line 13
    shl-int/2addr v2, v1

    #@d
    .line 14
    add-int/lit8 v2, v2, -0xc

    .line 15
    #@f
    .line 16
    if-gt v3, v2, :cond_0

    .line 17
    #@11
    .line 18
    move v3, v2

    #@12
    .line 19
    goto :goto_1

    #@13
    .line 20
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_1
    :goto_1
    div-int/2addr v3, v0

    #@17
    .line 24
    new-array v0, v3, [I

    .line 25
    #@19
    .line 26
    iput-object v0, p0, Lax/a0/t;->X:[I

    .line 27
    #@1b
    .line 28
    new-array v0, v3, [Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    iput-object v0, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/a0/t;->Z:I

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 6
    #@6
    .line 7
    add-int/lit8 v2, v0, -0x1

    .line 8
    #@8
    .line 9
    aget v1, v1, v2

    .line 10
    #@a
    .line 11
    if-gt p1, v1, :cond_0

    .line 12
    #@c
    .line 13
    invoke-virtual {p0, p1, p2}, Lax/a0/t;->c(ILjava/lang/Object;)V

    .line 14
    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :cond_0
    iget-boolean v1, p0, Lax/a0/t;->q:Z

    .line 18
    #@12
    .line 19
    if-eqz v1, :cond_1

    .line 20
    #@14
    .line 21
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 22
    #@16
    .line 23
    array-length v1, v1

    #@17
    .line 24
    if-lt v0, v1, :cond_1

    .line 25
    #@19
    .line 26
    invoke-static {p0}, Lax/a0/u;->b(Lax/a0/t;)V

    .line 27
    .line 28
    #@1c
    .line 29
    :cond_1
    iget v0, p0, Lax/a0/t;->Z:I

    .line 30
    #@1e
    .line 31
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 32
    #@20
    .line 33
    array-length v1, v1

    #@21
    .line 34
    const/4 v2, 0x1

    #@22
    .line 35
    if-lt v0, v1, :cond_4

    .line 36
    #@24
    .line 37
    add-int/lit8 v1, v0, 0x1

    .line 38
    #@26
    .line 39
    const/4 v3, 0x4

    #@27
    .line 40
    mul-int/lit8 v1, v1, 0x4

    .line 41
    #@29
    .line 42
    const/4 v4, 0x4

    #@2a
    .line 43
    :goto_0
    const/16 v5, 0x20

    .line 44
    #@2c
    .line 45
    if-ge v4, v5, :cond_3

    .line 46
    #@2e
    .line 47
    shl-int v5, v2, v4

    .line 48
    #@30
    .line 49
    add-int/lit8 v5, v5, -0xc

    .line 50
    #@32
    .line 51
    if-gt v1, v5, :cond_2

    .line 52
    #@34
    .line 53
    move v1, v5

    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 56
    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :cond_3
    :goto_1
    div-int/2addr v1, v3

    #@3a
    .line 59
    iget-object v3, p0, Lax/a0/t;->X:[I

    .line 60
    #@3c
    .line 61
    invoke-static {v3, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v3

    #@40
    .line 65
    iput-object v3, p0, Lax/a0/t;->X:[I

    .line 66
    #@42
    .line 67
    iget-object v3, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    invoke-static {v3, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v1

    #@48
    .line 73
    iput-object v1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 74
    #@4a
    .line 75
    :cond_4
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 76
    #@4c
    .line 77
    aput p1, v1, v0

    .line 78
    #@4e
    .line 79
    iget-object p1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 80
    #@50
    .line 81
    aput-object p2, p1, v0

    .line 82
    #@52
    .line 83
    add-int/2addr v0, v2

    #@53
    .line 84
    iput v0, p0, Lax/a0/t;->Z:I

    .line 85
    #@55
    .line 86
    return-void
.end method

.method public final b()Lax/a0/t;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lax/a0/t<",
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
    check-cast v0, Lax/a0/t;

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/a0/t;->X:[I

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
    check-cast v1, [I

    .line 17
    #@11
    .line 18
    iput-object v1, v0, Lax/a0/t;->X:[I

    .line 19
    #@13
    .line 20
    iget-object v1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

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
    iput-object v1, v0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    return-object v0
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/t;->X:[I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/t;->Z:I

    .line 4
    #@4
    .line 5
    invoke-static {v1, p1, v0}, Lax/b0/a;->a(II[I)I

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
    iget-object p1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    aput-object p2, p1, v0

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
    iget v1, p0, Lax/a0/t;->Z:I

    .line 18
    #@12
    .line 19
    if-ge v0, v1, :cond_1

    .line 20
    #@14
    .line 21
    iget-object v2, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    aget-object v3, v2, v0

    .line 24
    #@18
    .line 25
    sget-object v4, Lax/a0/u;->a:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    if-ne v3, v4, :cond_1

    .line 28
    #@1c
    .line 29
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 30
    #@1e
    .line 31
    aput p1, v1, v0

    .line 32
    #@20
    .line 33
    aput-object p2, v2, v0

    .line 34
    #@22
    .line 35
    return-void

    #@23
    .line 36
    :cond_1
    iget-boolean v2, p0, Lax/a0/t;->q:Z

    .line 37
    #@25
    .line 38
    if-eqz v2, :cond_2

    .line 39
    #@27
    .line 40
    iget-object v2, p0, Lax/a0/t;->X:[I

    .line 41
    #@29
    .line 42
    array-length v2, v2

    #@2a
    .line 43
    if-lt v1, v2, :cond_2

    .line 44
    #@2c
    .line 45
    invoke-static {p0}, Lax/a0/u;->b(Lax/a0/t;)V

    .line 46
    .line 47
    #@2f
    .line 48
    iget-object v0, p0, Lax/a0/t;->X:[I

    .line 49
    #@31
    .line 50
    iget v1, p0, Lax/a0/t;->Z:I

    .line 51
    #@33
    .line 52
    invoke-static {v1, p1, v0}, Lax/b0/a;->a(II[I)I

    .line 53
    .line 54
    #@36
    .line 55
    move-result v0

    #@37
    .line 56
    not-int v0, v0

    #@38
    .line 57
    :cond_2
    iget v1, p0, Lax/a0/t;->Z:I

    .line 58
    #@3a
    .line 59
    iget-object v2, p0, Lax/a0/t;->X:[I

    .line 60
    #@3c
    .line 61
    array-length v2, v2

    #@3d
    .line 62
    const/4 v3, 0x1

    #@3e
    .line 63
    if-lt v1, v2, :cond_5

    .line 64
    #@40
    .line 65
    add-int/2addr v1, v3

    #@41
    .line 66
    const/4 v2, 0x4

    #@42
    .line 67
    mul-int/lit8 v1, v1, 0x4

    .line 68
    #@44
    .line 69
    const/4 v4, 0x4

    #@45
    .line 70
    :goto_0
    const/16 v5, 0x20

    .line 71
    #@47
    .line 72
    if-ge v4, v5, :cond_4

    .line 73
    #@49
    .line 74
    shl-int v5, v3, v4

    .line 75
    #@4b
    .line 76
    add-int/lit8 v5, v5, -0xc

    .line 77
    #@4d
    .line 78
    if-gt v1, v5, :cond_3

    .line 79
    #@4f
    .line 80
    move v1, v5

    #@50
    .line 81
    goto :goto_1

    #@51
    .line 82
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 83
    #@53
    .line 84
    goto :goto_0

    #@54
    .line 85
    :cond_4
    :goto_1
    div-int/2addr v1, v2

    #@55
    .line 86
    iget-object v2, p0, Lax/a0/t;->X:[I

    .line 87
    #@57
    .line 88
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v2

    #@5b
    .line 92
    iput-object v2, p0, Lax/a0/t;->X:[I

    .line 93
    #@5d
    .line 94
    iget-object v2, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 95
    #@5f
    .line 96
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v1

    #@63
    .line 100
    iput-object v1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 101
    #@65
    .line 102
    :cond_5
    iget v1, p0, Lax/a0/t;->Z:I

    .line 103
    #@67
    .line 104
    sub-int v2, v1, v0

    .line 105
    #@69
    .line 106
    if-eqz v2, :cond_6

    .line 107
    #@6b
    .line 108
    iget-object v2, p0, Lax/a0/t;->X:[I

    .line 109
    #@6d
    .line 110
    add-int/lit8 v4, v0, 0x1

    .line 111
    #@6f
    .line 112
    invoke-static {v4, v0, v1, v2, v2}, Lax/bd/o0;->b(III[I[I)V

    .line 113
    .line 114
    #@72
    .line 115
    iget-object v1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 116
    #@74
    .line 117
    iget v2, p0, Lax/a0/t;->Z:I

    .line 118
    #@76
    .line 119
    invoke-static {v1, v4, v1, v0, v2}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 120
    .line 121
    #@79
    .line 122
    :cond_6
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 123
    #@7b
    .line 124
    aput p1, v1, v0

    .line 125
    #@7d
    .line 126
    iget-object p1, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 127
    #@7f
    .line 128
    aput-object p2, p1, v0

    .line 129
    #@81
    .line 130
    iget p1, p0, Lax/a0/t;->Z:I

    .line 131
    #@83
    .line 132
    add-int/2addr p1, v3

    #@84
    .line 133
    iput p1, p0, Lax/a0/t;->Z:I

    .line 134
    #@86
    .line 135
    return-void
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/t;->b()Lax/a0/t;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    return-object v0
.end method

.method public final d()I
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/t;->q:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-static {p0}, Lax/a0/u;->b(Lax/a0/t;)V

    .line 6
    .line 7
    #@7
    .line 8
    :cond_0
    iget v0, p0, Lax/a0/t;->Z:I

    .line 9
    #@9
    .line 10
    return v0
.end method

.method public final e(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/t;->q:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-static {p0}, Lax/a0/u;->b(Lax/a0/t;)V

    .line 6
    .line 7
    #@7
    .line 8
    :cond_0
    iget-object v0, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    array-length v1, v0

    #@a
    .line 11
    if-ge p1, v1, :cond_1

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
    :cond_1
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 17
    #@11
    .line 18
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 19
    .line 20
    #@14
    .line 21
    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/t;->d()I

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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    #@b
    .line 12
    iget v1, p0, Lax/a0/t;->Z:I

    .line 13
    #@d
    .line 14
    mul-int/lit8 v1, v1, 0x1c

    .line 15
    #@f
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 17
    .line 18
    #@12
    .line 19
    const/16 v1, 0x7b

    .line 20
    #@14
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    #@17
    .line 24
    iget v1, p0, Lax/a0/t;->Z:I

    .line 25
    #@19
    .line 26
    const/4 v2, 0x0

    #@1a
    .line 27
    :goto_0
    if-ge v2, v1, :cond_4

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
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    #@23
    .line 36
    :cond_1
    iget-boolean v3, p0, Lax/a0/t;->q:Z

    .line 37
    #@25
    .line 38
    if-eqz v3, :cond_2

    .line 39
    #@27
    .line 40
    invoke-static {p0}, Lax/a0/u;->b(Lax/a0/t;)V

    .line 41
    .line 42
    #@2a
    .line 43
    :cond_2
    iget-object v3, p0, Lax/a0/t;->X:[I

    .line 44
    #@2c
    .line 45
    aget v3, v3, v2

    .line 46
    #@2e
    .line 47
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    #@31
    .line 50
    const/16 v3, 0x3d

    .line 51
    #@33
    .line 52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    #@36
    .line 55
    invoke-virtual {p0, v2}, Lax/a0/t;->e(I)Ljava/lang/Object;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v3

    #@3a
    .line 59
    if-eq v3, p0, :cond_3

    .line 60
    #@3c
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    #@3f
    .line 64
    goto :goto_1

    #@40
    .line 65
    :cond_3
    const-string v3, "(this Map)"

    .line 66
    #@42
    .line 67
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    #@45
    .line 70
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_4
    const/16 v1, 0x7d

    .line 74
    #@4a
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    #@4d
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v0

    #@51
    .line 82
    return-object v0
.end method
