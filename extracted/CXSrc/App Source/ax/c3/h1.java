# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 8 methods • 1 annotations • max 7 registers

.class final Lax/c3/h1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private a:I

.field private final b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "TV;>;"
        }
    .end annotation
.end field

.field private final c:Lax/m2/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/m2/j<",
            "TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/m2/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/m2/j<",
            "TV;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 10
    #@a
    .line 11
    iput-object p1, p0, Lax/c3/h1;->c:Lax/m2/j;

    .line 12
    #@c
    .line 13
    const/4 p1, -0x1

    #@d
    .line 14
    iput p1, p0, Lax/c3/h1;->a:I

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public a(ILjava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)V"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/c3/h1;->a:I

    .line 2
    #@2
    .line 3
    const/4 v1, -0x1

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    const/4 v3, 0x1

    #@5
    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v0

    #@d
    .line 14
    if-nez v0, :cond_0

    .line 15
    #@f
    .line 16
    const/4 v0, 0x1

    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :cond_0
    const/4 v0, 0x0

    #@12
    .line 19
    :goto_0
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 20
    .line 21
    #@15
    .line 22
    iput v2, p0, Lax/c3/h1;->a:I

    .line 23
    #@17
    .line 24
    :cond_1
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 25
    #@19
    .line 26
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v0

    #@1d
    .line 30
    if-lez v0, :cond_3

    .line 31
    #@1f
    .line 32
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 33
    #@21
    .line 34
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 35
    .line 36
    #@24
    .line 37
    move-result v1

    #@25
    .line 38
    sub-int/2addr v1, v3

    #@26
    .line 39
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 40
    .line 41
    #@29
    .line 42
    move-result v0

    #@2a
    .line 43
    if-lt p1, v0, :cond_2

    .line 44
    #@2c
    .line 45
    const/4 v2, 0x1

    #@2d
    .line 46
    :cond_2
    invoke-static {v2}, Lax/m2/a;->a(Z)V

    .line 47
    .line 48
    #@30
    .line 49
    if-ne v0, p1, :cond_3

    .line 50
    #@32
    .line 51
    iget-object v0, p0, Lax/c3/h1;->c:Lax/m2/j;

    .line 52
    #@34
    .line 53
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 54
    #@36
    .line 55
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 56
    .line 57
    #@39
    .line 58
    move-result v2

    #@3a
    .line 59
    sub-int/2addr v2, v3

    #@3b
    .line 60
    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v1

    #@3f
    .line 64
    invoke-interface {v0, v1}, Lax/m2/j;->accept(Ljava/lang/Object;)V

    .line 65
    .line 66
    #@42
    .line 67
    :cond_3
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 68
    #@44
    .line 69
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 70
    .line 71
    #@47
    .line 72
    return-void
.end method

.method public b()V
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 3
    #@3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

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
    iget-object v1, p0, Lax/c3/h1;->c:Lax/m2/j;

    .line 11
    #@b
    .line 12
    iget-object v2, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 13
    #@d
    .line 14
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v2

    #@11
    .line 18
    invoke-interface {v1, v2}, Lax/m2/j;->accept(Ljava/lang/Object;)V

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
    const/4 v0, -0x1

    #@18
    .line 25
    iput v0, p0, Lax/c3/h1;->a:I

    .line 26
    #@1a
    .line 27
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public c(I)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    #@8
    .line 9
    :goto_0
    if-ltz v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 12
    #@c
    .line 13
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v1

    #@10
    .line 17
    if-ge p1, v1, :cond_0

    .line 18
    #@12
    .line 19
    iget-object v1, p0, Lax/c3/h1;->c:Lax/m2/j;

    .line 20
    #@14
    .line 21
    iget-object v2, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 22
    #@16
    .line 23
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v2

    #@1a
    .line 27
    invoke-interface {v1, v2}, Lax/m2/j;->accept(Ljava/lang/Object;)V

    .line 28
    .line 29
    #@1d
    .line 30
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->removeAt(I)V

    .line 33
    .line 34
    #@22
    .line 35
    add-int/lit8 v0, v0, -0x1

    .line 36
    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :cond_0
    iget-object p1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 39
    #@27
    .line 40
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 41
    .line 42
    #@2a
    .line 43
    move-result p1

    #@2b
    .line 44
    if-lez p1, :cond_1

    .line 45
    #@2d
    .line 46
    iget p1, p0, Lax/c3/h1;->a:I

    .line 47
    #@2f
    .line 48
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 49
    #@31
    .line 50
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 51
    .line 52
    #@34
    .line 53
    move-result v0

    #@35
    .line 54
    add-int/lit8 v0, v0, -0x1

    .line 55
    #@37
    .line 56
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 57
    .line 58
    #@3a
    .line 59
    move-result p1

    #@3b
    .line 60
    goto :goto_1

    #@3c
    .line 61
    :cond_1
    const/4 p1, -0x1

    #@3d
    .line 62
    :goto_1
    iput p1, p0, Lax/c3/h1;->a:I

    .line 63
    #@3f
    .line 64
    return-void
.end method

.method public d(I)V
    .locals 4

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 3
    #@3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v1

    #@7
    .line 8
    add-int/lit8 v1, v1, -0x1

    .line 9
    #@9
    .line 10
    if-ge v0, v1, :cond_1

    .line 11
    #@b
    .line 12
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 13
    #@d
    .line 14
    add-int/lit8 v2, v0, 0x1

    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 17
    .line 18
    #@12
    .line 19
    move-result v1

    #@13
    .line 20
    if-lt p1, v1, :cond_1

    .line 21
    #@15
    .line 22
    iget-object v1, p0, Lax/c3/h1;->c:Lax/m2/j;

    .line 23
    #@17
    .line 24
    iget-object v3, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 25
    #@19
    .line 26
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v3

    #@1d
    .line 30
    invoke-interface {v1, v3}, Lax/m2/j;->accept(Ljava/lang/Object;)V

    .line 31
    .line 32
    #@20
    .line 33
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 34
    #@22
    .line 35
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->removeAt(I)V

    .line 36
    .line 37
    #@25
    .line 38
    iget v0, p0, Lax/c3/h1;->a:I

    .line 39
    #@27
    .line 40
    if-lez v0, :cond_0

    .line 41
    #@29
    .line 42
    add-int/lit8 v0, v0, -0x1

    .line 43
    #@2b
    .line 44
    iput v0, p0, Lax/c3/h1;->a:I

    .line 45
    #@2d
    .line 46
    :cond_0
    move v0, v2

    #@2e
    .line 47
    goto :goto_0

    #@2f
    .line 48
    :cond_1
    return-void
.end method

.method public e(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/c3/h1;->a:I

    .line 2
    #@2
    .line 3
    const/4 v1, -0x1

    #@3
    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v0, 0x0

    #@6
    .line 7
    iput v0, p0, Lax/c3/h1;->a:I

    .line 8
    #@8
    .line 9
    :cond_0
    :goto_0
    iget v0, p0, Lax/c3/h1;->a:I

    .line 10
    #@a
    .line 11
    if-lez v0, :cond_1

    .line 12
    #@c
    .line 13
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 14
    #@e
    .line 15
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    if-ge p1, v0, :cond_1

    .line 20
    #@14
    .line 21
    iget v0, p0, Lax/c3/h1;->a:I

    .line 22
    #@16
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    #@18
    .line 25
    iput v0, p0, Lax/c3/h1;->a:I

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_1
    :goto_1
    iget v0, p0, Lax/c3/h1;->a:I

    .line 29
    #@1d
    .line 30
    iget-object v1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v1

    #@23
    .line 36
    add-int/lit8 v1, v1, -0x1

    .line 37
    #@25
    .line 38
    if-ge v0, v1, :cond_2

    .line 39
    #@27
    .line 40
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 41
    #@29
    .line 42
    iget v1, p0, Lax/c3/h1;->a:I

    .line 43
    #@2b
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    #@2d
    .line 46
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 47
    .line 48
    #@30
    .line 49
    move-result v0

    #@31
    .line 50
    if-lt p1, v0, :cond_2

    .line 51
    #@33
    .line 52
    iget v0, p0, Lax/c3/h1;->a:I

    .line 53
    #@35
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    #@37
    .line 56
    iput v0, p0, Lax/c3/h1;->a:I

    .line 57
    #@39
    .line 58
    goto :goto_1

    #@3a
    .line 59
    :cond_2
    iget-object p1, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 60
    #@3c
    .line 61
    iget v0, p0, Lax/c3/h1;->a:I

    .line 62
    #@3e
    .line 63
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p1

    #@42
    .line 67
    return-object p1
.end method

.method public f()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    return-object v0
.end method

.method public g()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h1;->b:Landroid/util/SparseArray;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    if-nez v0, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v0, 0x1

    #@9
    .line 10
    return v0

    #@a
    .line 11
    :cond_0
    const/4 v0, 0x0

    #@b
    .line 12
    return v0
.end method
