# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 7 methods • 0 annotations • max 13 registers

.class public final synthetic Lax/bd/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;
.implements Lax/i5/c$c;


# static fields
.field public static final synthetic X:Lax/bd/j0;

.field public static final synthetic Y:Lax/bd/j0;

.field public static final synthetic Z:Lax/bd/j0;

.field public static final synthetic n0:Lax/bd/j0;

.field public static final synthetic o0:Lax/bd/j0;

.field public static final synthetic p0:Lax/bd/j0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/j0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/j0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/j0;->X:Lax/bd/j0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/j0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/j0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/j0;->Y:Lax/bd/j0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/j0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/j0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/j0;->Z:Lax/bd/j0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/j0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/j0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/j0;->n0:Lax/bd/j0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/j0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/j0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/j0;->o0:Lax/bd/j0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/j0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/j0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/j0;->p0:Lax/bd/j0;

    .line 48
    #@30
    .line 49
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/j0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    instance-of v0, p0, Lax/gq/q;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    check-cast p0, Lax/gq/q;

    .line 6
    #@6
    .line 7
    iget-object p0, p0, Lax/gq/q;->a:Ljava/lang/Throwable;

    .line 8
    #@8
    .line 9
    invoke-static {p0}, Lax/jp/i;->a(Ljava/lang/Throwable;)Lax/jp/h$a;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    :cond_0
    return-object p0
.end method

.method public static d(Landroidx/cardview/widget/CardView$a;F)V
    .locals 11

    #@0
    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$a;->a:Lax/z/a;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Landroidx/cardview/widget/CardView$a;->b:Landroidx/cardview/widget/CardView;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    iget-object v2, p0, Landroidx/cardview/widget/CardView$a;->b:Landroidx/cardview/widget/CardView;

    .line 10
    #@a
    .line 11
    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getPreventCornerOverlap()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v3

    #@e
    .line 15
    iget v4, v0, Lax/z/a;->e:F

    .line 16
    #@10
    .line 17
    cmpl-float v4, p1, v4

    .line 18
    #@12
    .line 19
    if-nez v4, :cond_0

    .line 20
    #@14
    .line 21
    iget-boolean v4, v0, Lax/z/a;->f:Z

    .line 22
    #@16
    .line 23
    if-ne v4, v1, :cond_0

    .line 24
    #@18
    .line 25
    iget-boolean v4, v0, Lax/z/a;->g:Z

    .line 26
    #@1a
    .line 27
    if-ne v4, v3, :cond_0

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_0
    iput p1, v0, Lax/z/a;->e:F

    .line 31
    #@1f
    .line 32
    iput-boolean v1, v0, Lax/z/a;->f:Z

    .line 33
    #@21
    .line 34
    iput-boolean v3, v0, Lax/z/a;->g:Z

    .line 35
    #@23
    .line 36
    const/4 p1, 0x0

    #@24
    .line 37
    invoke-virtual {v0, p1}, Lax/z/a;->b(Landroid/graphics/Rect;)V

    .line 38
    .line 39
    #@27
    .line 40
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 41
    .line 42
    #@2a
    .line 43
    :goto_0
    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result p1

    #@2e
    .line 47
    if-nez p1, :cond_1

    .line 48
    #@30
    .line 49
    const/4 p1, 0x0

    #@31
    .line 50
    invoke-virtual {p0, p1, p1, p1, p1}, Landroidx/cardview/widget/CardView$a;->a(IIII)V

    .line 51
    .line 52
    #@34
    .line 53
    return-void

    #@35
    .line 54
    :cond_1
    iget-object p1, p0, Landroidx/cardview/widget/CardView$a;->a:Lax/z/a;

    .line 55
    #@37
    .line 56
    iget v0, p1, Lax/z/a;->e:F

    .line 57
    #@39
    .line 58
    iget p1, p1, Lax/z/a;->a:F

    .line 59
    #@3b
    .line 60
    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getPreventCornerOverlap()Z

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v1

    #@3f
    .line 64
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 65
    #@41
    .line 66
    if-eqz v1, :cond_2

    .line 67
    #@43
    .line 68
    float-to-double v5, v0

    #@44
    .line 69
    sget-wide v7, Lax/z/b;->a:D

    .line 70
    #@46
    .line 71
    sub-double v7, v3, v7

    .line 72
    #@48
    .line 73
    float-to-double v9, p1

    #@49
    .line 74
    mul-double v7, v7, v9

    .line 75
    #@4b
    .line 76
    add-double/2addr v7, v5

    #@4c
    .line 77
    double-to-float v1, v7

    #@4d
    .line 78
    goto :goto_1

    #@4e
    .line 79
    :cond_2
    sget v1, Lax/z/b;->b:I

    .line 80
    #@50
    .line 81
    move v1, v0

    #@51
    .line 82
    :goto_1
    float-to-double v5, v1

    #@52
    .line 83
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 84
    .line 85
    #@55
    .line 86
    move-result-wide v5

    #@56
    .line 87
    double-to-int v1, v5

    #@57
    .line 88
    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getPreventCornerOverlap()Z

    .line 89
    .line 90
    #@5a
    .line 91
    move-result v2

    #@5b
    .line 92
    const/high16 v5, 0x3fc00000    # 1.5f

    .line 93
    #@5d
    .line 94
    if-eqz v2, :cond_3

    .line 95
    #@5f
    .line 96
    mul-float v0, v0, v5

    .line 97
    #@61
    .line 98
    float-to-double v5, v0

    #@62
    .line 99
    sget-wide v7, Lax/z/b;->a:D

    .line 100
    #@64
    .line 101
    sub-double/2addr v3, v7

    #@65
    .line 102
    float-to-double v7, p1

    #@66
    .line 103
    mul-double v3, v3, v7

    .line 104
    #@68
    .line 105
    add-double/2addr v3, v5

    #@69
    .line 106
    double-to-float p1, v3

    #@6a
    .line 107
    goto :goto_2

    #@6b
    .line 108
    :cond_3
    mul-float p1, v0, v5

    .line 109
    #@6d
    .line 110
    :goto_2
    float-to-double v2, p1

    #@6e
    .line 111
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 112
    .line 113
    #@71
    .line 114
    move-result-wide v2

    #@72
    .line 115
    double-to-int p1, v2

    #@73
    .line 116
    invoke-virtual {p0, v1, p1, v1, p1}, Landroidx/cardview/widget/CardView$a;->a(IIII)V

    .line 117
    .line 118
    #@76
    .line 119
    return-void
.end method

.method public static e(Ljava/lang/Object;)V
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
    const-string p0, "Cannot return null from a non-@Nullable @Provides method"

    .line 5
    #@5
    .line 6
    invoke-static {p0}, Lax/d0/g;->i(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/j0;->q:B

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
    invoke-interface {v0}, Lax/xc/gd;->f()Z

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
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    invoke-interface {v0}, Lax/xc/rb;->c0()J

    .line 32
    .line 33
    #@21
    .line 34
    move-result-wide v0

    #@22
    .line 35
    long-to-int v1, v0

    #@23
    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v0

    #@27
    .line 40
    return-object v0

    #@28
    .line 41
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 42
    #@2a
    .line 43
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v0

    #@30
    .line 49
    invoke-interface {v0}, Lax/xc/rb;->h0()J

    .line 50
    .line 51
    #@33
    .line 52
    move-result-wide v0

    #@34
    .line 53
    long-to-int v1, v0

    #@35
    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v0

    #@39
    .line 58
    return-object v0

    #@3a
    .line 59
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 60
    #@3c
    .line 61
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v0

    #@42
    .line 67
    invoke-interface {v0}, Lax/xc/rb;->K()J

    .line 68
    .line 69
    #@45
    .line 70
    move-result-wide v0

    #@46
    .line 71
    long-to-int v1, v0

    #@47
    .line 72
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v0

    #@4b
    .line 76
    return-object v0

    #@4c
    .line 77
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 78
    #@4e
    .line 79
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 80
    #@50
    .line 81
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object v0

    #@54
    .line 85
    invoke-interface {v0}, Lax/xc/rb;->g()J

    .line 86
    .line 87
    #@57
    .line 88
    move-result-wide v0

    #@58
    .line 89
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    #@5b
    .line 92
    move-result-object v0

    #@5c
    .line 93
    return-object v0

    #@5d
    .line 94
    :pswitch_4
    sget-object v0, Lax/xc/xb;->X:Lax/xc/xb;

    .line 95
    #@5f
    .line 96
    iget-object v0, v0, Lax/xc/xb;->q:Lax/mf/u;

    .line 97
    #@61
    .line 98
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v0

    #@65
    .line 102
    check-cast v0, Lax/xc/yb;

    .line 103
    #@67
    .line 104
    invoke-interface {v0}, Lax/xc/yb;->a()Z

    .line 105
    .line 106
    #@6a
    .line 107
    move-result v0

    #@6b
    .line 108
    new-instance v1, Ljava/lang/Boolean;

    .line 109
    #@6d
    .line 110
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 111
    .line 112
    #@70
    .line 113
    return-object v1

    #@71
    .line 114
    nop

    #@72
    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(Lax/i5/c$b;)Lax/i5/c;
    .locals 6

    #@0
    .line 1
    new-instance v0, Lax/j5/c;

    .line 2
    #@2
    .line 3
    iget-object v1, p1, Lax/i5/c$b;->a:Landroid/content/Context;

    .line 4
    #@4
    .line 5
    iget-object v2, p1, Lax/i5/c$b;->b:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget-object v3, p1, Lax/i5/c$b;->c:Lax/i5/c$a;

    .line 8
    #@8
    .line 9
    iget-boolean v4, p1, Lax/i5/c$b;->d:Z

    .line 10
    #@a
    .line 11
    iget-boolean v5, p1, Lax/i5/c$b;->e:Z

    .line 12
    #@c
    .line 13
    invoke-direct/range {v0 .. v5}, Lax/j5/c;-><init>(Landroid/content/Context;Ljava/lang/String;Lax/i5/c$a;ZZ)V

    .line 14
    .line 15
    #@f
    .line 16
    return-object v0
.end method
