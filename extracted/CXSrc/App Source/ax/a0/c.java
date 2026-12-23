# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 16 methods • 0 annotations • max 32 registers

.class public Lax/a0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;
.implements Lax/y0/w0;


# static fields
.field public static final synthetic X:Lax/a0/c;

.field public static final synthetic Y:Lax/a0/c;

.field public static final synthetic Z:Lax/a0/c;

.field public static final synthetic n0:Lax/a0/c;

.field public static final synthetic o0:Lax/a0/c;

.field public static final synthetic p0:Lax/a0/c;

.field public static final synthetic q0:Lax/a0/c;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/a0/c;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x3

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/a0/c;->X:Lax/a0/c;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/a0/c;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x4

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/a0/c;->Y:Lax/a0/c;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/a0/c;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x5

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/a0/c;->Z:Lax/a0/c;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/a0/c;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x6

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/a0/c;->n0:Lax/a0/c;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/a0/c;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x7

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/a0/c;->o0:Lax/a0/c;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/a0/c;

    .line 42
    #@2a
    .line 43
    const/16 v1, 0x8

    .line 44
    #@2c
    .line 45
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 46
    .line 47
    #@2f
    .line 48
    sput-object v0, Lax/a0/c;->p0:Lax/a0/c;

    .line 49
    #@31
    .line 50
    new-instance v0, Lax/a0/c;

    .line 51
    #@33
    .line 52
    const/16 v1, 0x9

    .line 53
    #@35
    .line 54
    invoke-direct {v0, v1}, Lax/a0/c;-><init>(B)V

    .line 55
    .line 56
    #@38
    .line 57
    sput-object v0, Lax/a0/c;->q0:Lax/a0/c;

    .line 58
    #@3a
    .line 59
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/a0/c;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static e(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    if-eqz p0, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p1}, Lax/d0/g;->i(Ljava/lang/String;)V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method

.method public static final f(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    .locals 0

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    if-nez p1, :cond_0

    .line 4
    #@4
    .line 5
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 6
    .line 7
    #@7
    .line 8
    return-void

    #@8
    .line 9
    :cond_0
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    #@b
    .line 12
    return-void

    #@c
    .line 13
    :catchall_0
    move-exception p0

    #@d
    .line 14
    invoke-static {p1, p0}, Lax/bd/q0;->b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    #@10
    .line 17
    :cond_1
    return-void
.end method

.method public static g(I)Lax/bd/n0;
    .locals 1

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    const/4 v0, 0x1

    #@3
    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    #@5
    .line 6
    new-instance p0, Lax/je/i;

    .line 7
    #@7
    .line 8
    invoke-direct {p0}, Lax/je/i;-><init>()V

    .line 9
    .line 10
    #@a
    .line 11
    return-object p0

    #@b
    .line 12
    :cond_0
    new-instance p0, Lax/je/e;

    .line 13
    #@d
    .line 14
    const/4 v0, 0x7

    #@e
    .line 15
    invoke-direct {p0, v0}, Lax/bd/n0;-><init>(B)V

    .line 16
    .line 17
    #@11
    .line 18
    return-object p0

    #@12
    .line 19
    :cond_1
    new-instance p0, Lax/je/i;

    .line 20
    #@14
    .line 21
    invoke-direct {p0}, Lax/je/i;-><init>()V

    .line 22
    .line 23
    #@17
    .line 24
    return-object p0
.end method

.method public static final i(Lax/a0/b;Ljava/lang/Object;I)I
    .locals 4

    #@0
    .line 1
    iget v0, p0, Lax/a0/b;->Y:I

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 p0, -0x1

    #@5
    .line 6
    return p0

    #@6
    .line 7
    :cond_0
    :try_start_0
    iget-object v1, p0, Lax/a0/b;->q:[I

    .line 8
    #@8
    .line 9
    invoke-static {v0, p2, v1}, Lax/b0/a;->a(II[I)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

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
    iget-object v2, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    aget-object v2, v2, v1

    .line 19
    #@13
    .line 20
    invoke-static {p1, v2}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v2

    #@17
    .line 24
    if-eqz v2, :cond_2

    .line 25
    #@19
    .line 26
    :goto_0
    return v1

    #@1a
    .line 27
    :cond_2
    add-int/lit8 v2, v1, 0x1

    .line 28
    #@1c
    .line 29
    :goto_1
    if-ge v2, v0, :cond_4

    .line 30
    #@1e
    .line 31
    iget-object v3, p0, Lax/a0/b;->q:[I

    .line 32
    #@20
    .line 33
    aget v3, v3, v2

    .line 34
    #@22
    .line 35
    if-ne v3, p2, :cond_4

    .line 36
    #@24
    .line 37
    iget-object v3, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 38
    #@26
    .line 39
    aget-object v3, v3, v2

    .line 40
    #@28
    .line 41
    invoke-static {p1, v3}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v3

    #@2c
    .line 45
    if-eqz v3, :cond_3

    .line 46
    #@2e
    .line 47
    return v2

    #@2f
    .line 48
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 49
    #@31
    .line 50
    goto :goto_1

    #@32
    .line 51
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 52
    #@34
    .line 53
    :goto_2
    if-ltz v1, :cond_6

    .line 54
    #@36
    .line 55
    iget-object v0, p0, Lax/a0/b;->q:[I

    .line 56
    #@38
    .line 57
    aget v0, v0, v1

    .line 58
    #@3a
    .line 59
    if-ne v0, p2, :cond_6

    .line 60
    #@3c
    .line 61
    iget-object v0, p0, Lax/a0/b;->X:[Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    aget-object v0, v0, v1

    .line 64
    #@40
    .line 65
    invoke-static {p1, v0}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    #@43
    .line 68
    move-result v0

    #@44
    .line 69
    if-eqz v0, :cond_5

    .line 70
    #@46
    .line 71
    return v1

    #@47
    .line 72
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 73
    #@49
    .line 74
    goto :goto_2

    #@4a
    .line 75
    :cond_6
    not-int p0, v2

    #@4b
    .line 76
    return p0

    #@4c
    .line 77
    :catch_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 78
    #@4e
    .line 79
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 80
    .line 81
    #@51
    .line 82
    throw p0
.end method

.method public static j(Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    #@0
    .line 1
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    return-object p0
.end method

.method public static k(Landroid/view/View;Lax/je/g;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p1, Lax/je/g;->X:Lax/je/g$c;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/je/g$c;->c:Lax/yd/a;

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    #@6
    .line 7
    iget-boolean v0, v0, Lax/yd/a;->a:Z

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object p0

    #@e
    .line 15
    const/4 v0, 0x0

    #@f
    .line 16
    :goto_0
    instance-of v1, p0, Landroid/view/View;

    .line 17
    #@11
    .line 18
    if-eqz v1, :cond_0

    .line 19
    #@13
    .line 20
    move-object v1, p0

    #@14
    .line 21
    check-cast v1, Landroid/view/View;

    .line 22
    #@16
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getElevation()F

    .line 24
    .line 25
    #@19
    .line 26
    move-result v1

    #@1a
    .line 27
    add-float/2addr v0, v1

    #@1b
    .line 28
    invoke-interface {p0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object p0

    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :cond_0
    iget-object p0, p1, Lax/je/g;->X:Lax/je/g$c;

    .line 34
    #@22
    .line 35
    iget v1, p0, Lax/je/g$c;->m:F

    .line 36
    #@24
    .line 37
    cmpl-float v1, v1, v0

    .line 38
    #@26
    .line 39
    if-eqz v1, :cond_1

    .line 40
    #@28
    .line 41
    iput v0, p0, Lax/je/g$c;->m:F

    .line 42
    #@2a
    .line 43
    invoke-virtual {p1}, Lax/je/g;->t()V

    .line 44
    .line 45
    #@2d
    .line 46
    :cond_1
    return-void
.end method

.method public static l(Landroid/view/ViewGroup;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    instance-of v1, v0, Lax/je/g;

    .line 6
    #@6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    #@8
    .line 9
    check-cast v0, Lax/je/g;

    .line 10
    #@a
    .line 11
    invoke-static {p0, v0}, Lax/a0/c;->k(Landroid/view/View;Lax/je/g;)V

    .line 12
    .line 13
    #@d
    .line 14
    :cond_0
    return-void
.end method

.method public static final m(Lax/lq/u;Lax/lq/u;Lax/wp/p;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x2

    #@1
    .line 2
    :try_start_0
    invoke-static {v0, p2}, Lax/xp/t;->b(ILjava/lang/Object;)V

    .line 3
    .line 4
    #@4
    .line 5
    invoke-interface {p2, p1, p0}, Lax/wp/p;->i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@8
    .line 9
    goto :goto_0

    #@9
    .line 10
    :catchall_0
    move-exception p1

    #@a
    .line 11
    new-instance p2, Lax/gq/q;

    .line 12
    #@c
    .line 13
    const/4 v0, 0x0

    #@d
    .line 14
    invoke-direct {p2, p1, v0}, Lax/gq/q;-><init>(Ljava/lang/Throwable;Z)V

    .line 15
    .line 16
    #@10
    .line 17
    move-object p1, p2

    #@11
    .line 18
    :goto_0
    sget-object p2, Lax/op/a;->q:Lax/op/a;

    .line 19
    #@13
    .line 20
    if-ne p1, p2, :cond_0

    .line 21
    #@15
    .line 22
    goto :goto_1

    #@16
    .line 23
    :cond_0
    invoke-virtual {p0, p1}, Lax/gq/i1;->L(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p0

    #@1a
    .line 27
    sget-object p1, Lax/gq/k1;->b:Lax/kc/b;

    .line 28
    #@1c
    .line 29
    if-ne p0, p1, :cond_1

    .line 30
    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_1
    instance-of p1, p0, Lax/gq/q;

    .line 33
    #@21
    .line 34
    if-nez p1, :cond_2

    .line 35
    #@23
    .line 36
    invoke-static {p0}, Lax/gq/k1;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p2

    #@27
    .line 40
    :goto_1
    return-object p2

    #@28
    .line 41
    :cond_2
    check-cast p0, Lax/gq/q;

    .line 42
    #@2a
    .line 43
    iget-object p0, p0, Lax/gq/q;->a:Ljava/lang/Throwable;

    .line 44
    #@2c
    .line 45
    throw p0
.end method

.method public static final n(Lax/f6/z;)Lax/f6/z;
    .locals 31

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    iget-object v13, v0, Lax/f6/z;->j:Lax/w5/c;

    .line 4
    #@4
    .line 5
    iget-object v1, v0, Lax/f6/z;->c:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    const-class v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 8
    #@8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v3

    #@c
    .line 13
    invoke-static {v1, v3}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v3

    #@10
    .line 17
    if-nez v3, :cond_1

    .line 18
    #@12
    .line 19
    iget-boolean v3, v13, Lax/w5/c;->d:Z

    .line 20
    #@14
    .line 21
    if-nez v3, :cond_0

    .line 22
    #@16
    .line 23
    iget-boolean v3, v13, Lax/w5/c;->e:Z

    .line 24
    #@18
    .line 25
    if-eqz v3, :cond_1

    .line 26
    #@1a
    .line 27
    :cond_0
    new-instance v3, Landroidx/work/b$a;

    .line 28
    #@1c
    .line 29
    invoke-direct {v3}, Landroidx/work/b$a;-><init>()V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object v4, v0, Lax/f6/z;->e:Landroidx/work/b;

    .line 33
    #@21
    .line 34
    iget-object v4, v4, Landroidx/work/b;->a:Ljava/util/HashMap;

    .line 35
    #@23
    .line 36
    invoke-virtual {v3, v4}, Landroidx/work/b$a;->a(Ljava/util/HashMap;)V

    .line 37
    .line 38
    #@26
    .line 39
    const-string v4, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    .line 40
    #@28
    .line 41
    iget-object v3, v3, Landroidx/work/b$a;->a:Ljava/util/HashMap;

    .line 42
    #@2a
    .line 43
    invoke-virtual {v3, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    #@2d
    .line 46
    new-instance v5, Landroidx/work/b;

    .line 47
    #@2f
    .line 48
    invoke-direct {v5, v3}, Landroidx/work/b;-><init>(Ljava/util/HashMap;)V

    .line 49
    .line 50
    #@32
    .line 51
    invoke-static {v5}, Landroidx/work/b;->b(Landroidx/work/b;)[B

    .line 52
    .line 53
    #@35
    .line 54
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v3

    #@39
    .line 58
    iget-object v1, v0, Lax/f6/z;->a:Ljava/lang/String;

    .line 59
    #@3b
    .line 60
    iget-object v2, v0, Lax/f6/z;->b:Lax/w5/l;

    .line 61
    #@3d
    .line 62
    iget-object v4, v0, Lax/f6/z;->d:Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    iget-object v6, v0, Lax/f6/z;->f:Landroidx/work/b;

    .line 65
    #@41
    .line 66
    iget-wide v7, v0, Lax/f6/z;->g:J

    .line 67
    #@43
    .line 68
    iget-wide v9, v0, Lax/f6/z;->h:J

    .line 69
    #@45
    .line 70
    iget-wide v11, v0, Lax/f6/z;->i:J

    .line 71
    #@47
    .line 72
    iget v14, v0, Lax/f6/z;->k:I

    .line 73
    #@49
    .line 74
    iget-object v15, v0, Lax/f6/z;->l:Lax/w5/a;

    .line 75
    #@4b
    .line 76
    move-object/from16 v16, v1

    .line 77
    #@4d
    .line 78
    move-object/from16 v17, v2

    .line 79
    #@4f
    .line 80
    iget-wide v1, v0, Lax/f6/z;->m:J

    .line 81
    #@51
    .line 82
    move-wide/from16 v18, v1

    .line 83
    #@53
    .line 84
    iget-wide v1, v0, Lax/f6/z;->n:J

    .line 85
    #@55
    .line 86
    move-wide/from16 v20, v1

    .line 87
    #@57
    .line 88
    iget-wide v1, v0, Lax/f6/z;->o:J

    .line 89
    #@59
    .line 90
    move-wide/from16 v22, v1

    .line 91
    #@5b
    .line 92
    iget-wide v1, v0, Lax/f6/z;->p:J

    .line 93
    #@5d
    .line 94
    move-wide/from16 v24, v1

    .line 95
    #@5f
    .line 96
    iget-boolean v1, v0, Lax/f6/z;->q:Z

    .line 97
    #@61
    .line 98
    iget-object v2, v0, Lax/f6/z;->r:Lax/w5/k;

    .line 99
    #@63
    .line 100
    move/from16 v26, v1

    .line 101
    #@65
    .line 102
    iget v1, v0, Lax/f6/z;->s:I

    .line 103
    #@67
    .line 104
    iget v0, v0, Lax/f6/z;->t:I

    .line 105
    #@69
    .line 106
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    #@6c
    .line 109
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    #@6f
    .line 112
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    #@72
    .line 115
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    #@75
    .line 118
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    #@78
    .line 121
    move/from16 v27, v0

    .line 122
    #@7a
    .line 123
    new-instance v0, Lax/f6/z;

    .line 124
    #@7c
    .line 125
    move/from16 v28, v26

    .line 126
    #@7e
    .line 127
    move/from16 v26, v1

    .line 128
    #@80
    .line 129
    move-object/from16 v1, v16

    .line 130
    #@82
    .line 131
    move-wide/from16 v29, v24

    .line 132
    #@84
    .line 133
    move-object/from16 v25, v2

    .line 134
    #@86
    .line 135
    move-object/from16 v2, v17

    .line 136
    #@88
    .line 137
    move-wide/from16 v16, v18

    .line 138
    #@8a
    .line 139
    move-wide/from16 v18, v20

    .line 140
    #@8c
    .line 141
    move-wide/from16 v20, v22

    .line 142
    #@8e
    .line 143
    move-wide/from16 v22, v29

    .line 144
    #@90
    .line 145
    move/from16 v24, v28

    .line 146
    #@92
    .line 147
    invoke-direct/range {v0 .. v27}, Lax/f6/z;-><init>(Ljava/lang/String;Lax/w5/l;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLax/w5/c;ILax/w5/a;JJJJZLax/w5/k;II)V

    .line 148
    .line 149
    #@95
    .line 150
    :cond_1
    return-object v0
.end method

.method public static final o()Z
    .locals 2

    #@0
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    #@a
    .line 11
    const/4 v0, 0x1

    #@b
    .line 12
    return v0

    #@c
    .line 13
    :cond_0
    const/4 v0, 0x0

    #@d
    .line 14
    return v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/a0/c;->q:B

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
    sget-object v0, Lax/xc/ac;->X:Lax/xc/ac;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/xc/ac;->q:Lax/mf/u;

    .line 11
    #@b
    .line 12
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    check-cast v0, Lax/xc/bc;

    .line 17
    #@11
    .line 18
    invoke-interface {v0}, Lax/xc/bc;->a()Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v0

    #@15
    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v0

    #@19
    .line 26
    return-object v0

    #@1a
    .line 27
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 28
    #@1c
    .line 29
    sget-object v0, Lax/xc/zc;->X:Lax/xc/zc;

    .line 30
    #@1e
    .line 31
    iget-object v0, v0, Lax/xc/zc;->q:Lax/mf/u;

    .line 32
    #@20
    .line 33
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    check-cast v0, Lax/xc/ad;

    .line 38
    #@26
    .line 39
    invoke-interface {v0}, Lax/xc/ad;->a()Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v0

    #@2a
    .line 43
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    return-object v0

    #@2f
    .line 48
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 49
    #@31
    .line 50
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 51
    #@33
    .line 52
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v0

    #@37
    .line 56
    invoke-interface {v0}, Lax/xc/rb;->I()Ljava/lang/String;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v0

    #@3b
    .line 60
    return-object v0

    #@3c
    .line 61
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 62
    #@3e
    .line 63
    sget-object v0, Lax/xc/cd;->X:Lax/xc/cd;

    .line 64
    #@40
    .line 65
    invoke-virtual {v0}, Lax/xc/cd;->a()Lax/xc/dd;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v0

    #@44
    .line 69
    invoke-interface {v0}, Lax/xc/dd;->b()J

    .line 70
    .line 71
    #@47
    .line 72
    move-result-wide v0

    #@48
    .line 73
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v0

    #@4c
    .line 77
    return-object v0

    #@4d
    .line 78
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 79
    #@4f
    .line 80
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 81
    #@51
    .line 82
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v0

    #@55
    .line 86
    invoke-interface {v0}, Lax/xc/rb;->O()J

    .line 87
    .line 88
    #@58
    .line 89
    move-result-wide v0

    #@59
    .line 90
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v0

    #@5d
    .line 94
    return-object v0

    #@5e
    .line 95
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 96
    #@60
    .line 97
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 98
    #@62
    .line 99
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v0

    #@66
    .line 103
    invoke-interface {v0}, Lax/xc/rb;->T()J

    .line 104
    .line 105
    #@69
    .line 106
    move-result-wide v0

    #@6a
    .line 107
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-object v0

    #@6e
    .line 111
    return-object v0

    #@6f
    .line 112
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 113
    #@71
    .line 114
    sget-object v0, Lax/xc/xd;->X:Lax/xc/xd;

    .line 115
    #@73
    .line 116
    iget-object v0, v0, Lax/xc/xd;->q:Lax/mf/u;

    .line 117
    #@75
    .line 118
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 119
    .line 120
    #@78
    .line 121
    move-result-object v0

    #@79
    .line 122
    check-cast v0, Lax/xc/yd;

    .line 123
    #@7b
    .line 124
    invoke-interface {v0}, Lax/xc/yd;->b()Z

    .line 125
    .line 126
    #@7e
    .line 127
    move-result v0

    #@7f
    .line 128
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 129
    .line 130
    #@82
    .line 131
    move-result-object v0

    #@83
    .line 132
    return-object v0

    #@84
    .line 133
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public d()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public h()Landroid/app/Activity;
    .locals 0

    #@0
    const/4 p0, 0x0

    #@1
    throw p0
.end method
