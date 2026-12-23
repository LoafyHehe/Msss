# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 13 methods • 0 annotations • max 11 registers

.class public Lax/be/f;
.super Landroidx/appcompat/widget/c;
.source "SourceFile"


# instance fields
.field public B0:Landroid/graphics/drawable/Drawable;

.field public final C0:Landroid/graphics/Rect;

.field public final D0:Landroid/graphics/Rect;

.field public E0:I

.field public final F0:Z

.field public G0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    .line 74
    invoke-direct {p0, p1, p2, v0}, Lax/be/f;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    #@4
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    #@0
    .line 1
    const/4 p3, 0x0

    #@1
    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroidx/appcompat/widget/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    #@4
    .line 5
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    #@6
    .line 7
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/be/f;->C0:Landroid/graphics/Rect;

    .line 11
    #@b
    .line 12
    new-instance v0, Landroid/graphics/Rect;

    .line 13
    #@d
    .line 14
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object v0, p0, Lax/be/f;->D0:Landroid/graphics/Rect;

    .line 18
    #@12
    .line 19
    const/16 v0, 0x77

    .line 20
    #@14
    .line 21
    iput v0, p0, Lax/be/f;->E0:I

    .line 22
    #@16
    .line 23
    const/4 v0, 0x1

    #@17
    .line 24
    iput-boolean v0, p0, Lax/be/f;->F0:Z

    .line 25
    #@19
    .line 26
    iput-boolean p3, p0, Lax/be/f;->G0:Z

    .line 27
    #@1b
    .line 28
    new-array v6, p3, [I

    .line 29
    #@1d
    .line 30
    const/4 v4, 0x0

    #@1e
    .line 31
    const/4 v5, 0x0

    #@1f
    .line 32
    invoke-static {p1, p2, v4, v5}, Lax/be/k;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 33
    .line 34
    #@22
    .line 35
    sget-object v3, Lax/gd/a;->m:[I

    .line 36
    #@24
    .line 37
    move-object v1, p1

    #@25
    .line 38
    move-object v2, p2

    #@26
    .line 39
    invoke-static/range {v1 .. v6}, Lax/be/k;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object p1

    #@2d
    .line 46
    iget p2, p0, Lax/be/f;->E0:I

    .line 47
    #@2f
    .line 48
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 49
    .line 50
    #@32
    .line 51
    move-result p2

    #@33
    .line 52
    iput p2, p0, Lax/be/f;->E0:I

    .line 53
    #@35
    .line 54
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p2

    #@39
    .line 58
    if-eqz p2, :cond_0

    .line 59
    #@3b
    .line 60
    invoke-virtual {p0, p2}, Lax/be/f;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 61
    .line 62
    #@3e
    .line 63
    :cond_0
    const/4 p2, 0x2

    #@3f
    .line 64
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 65
    .line 66
    #@42
    .line 67
    move-result p2

    #@43
    .line 68
    iput-boolean p2, p0, Lax/be/f;->F0:Z

    .line 69
    #@45
    .line 70
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 71
    .line 72
    #@48
    .line 73
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 7

    #@0
    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    #@7
    .line 8
    iget-boolean v1, p0, Lax/be/f;->G0:Z

    .line 9
    #@9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    #@b
    .line 12
    const/4 v1, 0x0

    #@c
    .line 13
    iput-boolean v1, p0, Lax/be/f;->G0:Z

    .line 14
    #@e
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v2

    #@12
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v3

    #@16
    .line 23
    sub-int/2addr v2, v3

    #@17
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v3

    #@1b
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v4

    #@1f
    .line 32
    sub-int/2addr v3, v4

    #@20
    .line 33
    iget-boolean v4, p0, Lax/be/f;->F0:Z

    .line 34
    #@22
    .line 35
    iget-object v5, p0, Lax/be/f;->C0:Landroid/graphics/Rect;

    .line 36
    #@24
    .line 37
    if-eqz v4, :cond_0

    .line 38
    #@26
    .line 39
    invoke-virtual {v5, v1, v1, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 40
    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v1

    #@2e
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v4

    #@32
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 52
    .line 53
    #@35
    .line 54
    move-result v6

    #@36
    .line 55
    sub-int/2addr v2, v6

    #@37
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v6

    #@3b
    .line 60
    sub-int/2addr v3, v6

    #@3c
    .line 61
    invoke-virtual {v5, v1, v4, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 62
    .line 63
    #@3f
    .line 64
    :goto_0
    iget v1, p0, Lax/be/f;->E0:I

    .line 65
    #@41
    .line 66
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 67
    .line 68
    #@44
    .line 69
    move-result v2

    #@45
    .line 70
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 71
    .line 72
    #@48
    .line 73
    move-result v3

    #@49
    .line 74
    iget-object v4, p0, Lax/be/f;->D0:Landroid/graphics/Rect;

    .line 75
    #@4b
    .line 76
    invoke-static {v1, v2, v3, v5, v4}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;Landroid/graphics/Rect;)V

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 80
    .line 81
    #@51
    .line 82
    :cond_1
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 83
    .line 84
    #@54
    .line 85
    :cond_2
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    #@0
    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    #@a
    .line 11
    :cond_0
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 2

    #@0
    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->drawableStateChanged()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    if-eqz v0, :cond_0

    .line 13
    #@d
    .line 14
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 15
    #@f
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 21
    .line 22
    #@16
    .line 23
    :cond_0
    return-void
.end method

.method public getForeground()Landroid/graphics/drawable/Drawable;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public getForegroundGravity()I
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/be/f;->E0:I

    .line 2
    #@2
    .line 3
    return v0
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    #@0
    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->jumpToCurrentState()V

    .line 9
    .line 10
    #@a
    .line 11
    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    #@0
    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/appcompat/widget/c;->onLayout(ZIIII)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-boolean p2, p0, Lax/be/f;->G0:Z

    .line 5
    #@5
    .line 6
    or-int/2addr p1, p2

    #@6
    .line 7
    iput-boolean p1, p0, Lax/be/f;->G0:Z

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    #@0
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 p1, 0x1

    #@4
    .line 5
    iput-boolean p1, p0, Lax/be/f;->G0:Z

    .line 6
    #@6
    .line 7
    return-void
.end method

.method public setForeground(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 2
    #@2
    .line 3
    if-eq v0, p1, :cond_4

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v1, 0x0

    #@7
    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 9
    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 12
    #@c
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    iput-object p1, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 17
    #@11
    .line 18
    const/4 v0, 0x1

    #@12
    .line 19
    iput-boolean v0, p0, Lax/be/f;->G0:Z

    .line 20
    #@14
    .line 21
    if-eqz p1, :cond_2

    .line 22
    #@16
    .line 23
    const/4 v0, 0x0

    #@17
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v0

    #@21
    .line 34
    if-eqz v0, :cond_1

    .line 35
    #@23
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v0

    #@27
    .line 40
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 41
    .line 42
    #@2a
    .line 43
    :cond_1
    iget v0, p0, Lax/be/f;->E0:I

    .line 44
    #@2c
    .line 45
    const/16 v1, 0x77

    .line 46
    #@2e
    .line 47
    if-ne v0, v1, :cond_3

    .line 48
    #@30
    .line 49
    new-instance v0, Landroid/graphics/Rect;

    .line 50
    #@32
    .line 51
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 52
    .line 53
    #@35
    .line 54
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 55
    .line 56
    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :cond_2
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 59
    .line 60
    #@3c
    .line 61
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 62
    .line 63
    #@3f
    .line 64
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 65
    .line 66
    #@42
    .line 67
    :cond_4
    return-void
.end method

.method public setForegroundGravity(I)V
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/be/f;->E0:I

    .line 2
    #@2
    .line 3
    if-eq v0, p1, :cond_3

    .line 4
    #@4
    .line 5
    const v0, 0x800007

    .line 6
    .line 7
    #@7
    .line 8
    and-int/2addr v0, p1

    #@8
    .line 9
    if-nez v0, :cond_0

    .line 10
    #@a
    .line 11
    const v0, 0x800003

    .line 12
    .line 13
    #@d
    .line 14
    or-int/2addr p1, v0

    #@e
    .line 15
    :cond_0
    and-int/lit8 v0, p1, 0x70

    .line 16
    #@10
    .line 17
    if-nez v0, :cond_1

    .line 18
    #@12
    .line 19
    or-int/lit8 p1, p1, 0x30

    .line 20
    #@14
    .line 21
    :cond_1
    iput p1, p0, Lax/be/f;->E0:I

    .line 22
    #@16
    .line 23
    const/16 v0, 0x77

    .line 24
    #@18
    .line 25
    if-ne p1, v0, :cond_2

    .line 26
    #@1a
    .line 27
    iget-object p1, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 28
    #@1c
    .line 29
    if-eqz p1, :cond_2

    .line 30
    #@1e
    .line 31
    new-instance p1, Landroid/graphics/Rect;

    .line 32
    #@20
    .line 33
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 34
    .line 35
    #@23
    .line 36
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 37
    #@25
    .line 38
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 39
    .line 40
    #@28
    .line 41
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 42
    .line 43
    #@2b
    .line 44
    :cond_3
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    #@0
    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-nez v0, :cond_1

    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/be/f;->B0:Landroid/graphics/drawable/Drawable;

    .line 8
    #@8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    const/4 p1, 0x0

    #@c
    .line 13
    return p1

    #@d
    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    #@e
    .line 15
    return p1
.end method
