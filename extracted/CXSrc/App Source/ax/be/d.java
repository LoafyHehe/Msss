# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/be/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroid/graphics/Matrix;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroid/graphics/RectF;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/be/d;->a:Ljava/lang/ThreadLocal;

    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 9
    #@9
    .line 10
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    sput-object v0, Lax/be/d;->b:Ljava/lang/ThreadLocal;

    .line 14
    #@e
    .line 15
    return-void
.end method

.method public static a(Landroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    const/4 v2, 0x0

    #@9
    .line 10
    invoke-virtual {p2, v2, v2, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 11
    .line 12
    #@c
    .line 13
    sget-object v0, Lax/be/d;->a:Ljava/lang/ThreadLocal;

    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v1

    #@12
    .line 19
    check-cast v1, Landroid/graphics/Matrix;

    .line 20
    #@14
    .line 21
    if-nez v1, :cond_0

    .line 22
    #@16
    .line 23
    new-instance v1, Landroid/graphics/Matrix;

    .line 24
    #@18
    .line 25
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_0
    invoke-virtual {v1}, Landroid/graphics/Matrix;->reset()V

    .line 33
    .line 34
    #@22
    .line 35
    :goto_0
    invoke-static {p0, p1, v1}, Lax/be/d;->b(Landroid/view/ViewParent;Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 36
    .line 37
    #@25
    .line 38
    sget-object p0, Lax/be/d;->b:Ljava/lang/ThreadLocal;

    .line 39
    #@27
    .line 40
    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object p1

    #@2b
    .line 44
    check-cast p1, Landroid/graphics/RectF;

    .line 45
    #@2d
    .line 46
    if-nez p1, :cond_1

    .line 47
    #@2f
    .line 48
    new-instance p1, Landroid/graphics/RectF;

    .line 49
    #@31
    .line 50
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {p0, p1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 54
    .line 55
    #@37
    .line 56
    :cond_1
    invoke-virtual {p1, p2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 57
    .line 58
    #@3a
    .line 59
    invoke-virtual {v1, p1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 60
    .line 61
    #@3d
    .line 62
    iget p0, p1, Landroid/graphics/RectF;->left:F

    .line 63
    #@3f
    .line 64
    const/high16 v0, 0x3f000000    # 0.5f

    .line 65
    #@41
    .line 66
    add-float/2addr p0, v0

    #@42
    .line 67
    float-to-int p0, p0

    #@43
    .line 68
    iget v1, p1, Landroid/graphics/RectF;->top:F

    .line 69
    #@45
    .line 70
    add-float/2addr v1, v0

    #@46
    .line 71
    float-to-int v1, v1

    #@47
    .line 72
    iget v2, p1, Landroid/graphics/RectF;->right:F

    .line 73
    #@49
    .line 74
    add-float/2addr v2, v0

    #@4a
    .line 75
    float-to-int v2, v2

    #@4b
    .line 76
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 77
    #@4d
    .line 78
    add-float/2addr p1, v0

    #@4e
    .line 79
    float-to-int p1, p1

    #@4f
    .line 80
    invoke-virtual {p2, p0, v1, v2, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 81
    .line 82
    #@52
    .line 83
    return-void
.end method

.method public static b(Landroid/view/ViewParent;Landroid/view/View;Landroid/graphics/Matrix;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 6
    #@6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    #@8
    .line 9
    if-eq v0, p0, :cond_0

    .line 10
    #@a
    .line 11
    check-cast v0, Landroid/view/View;

    .line 12
    #@c
    .line 13
    invoke-static {p0, v0, p2}, Lax/be/d;->b(Landroid/view/ViewParent;Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 17
    .line 18
    #@12
    .line 19
    move-result p0

    #@13
    .line 20
    neg-int p0, p0

    #@14
    .line 21
    int-to-float p0, p0

    #@15
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    .line 23
    .line 24
    #@18
    .line 25
    move-result v0

    #@19
    .line 26
    neg-int v0, v0

    #@1a
    .line 27
    int-to-float v0, v0

    #@1b
    .line 28
    invoke-virtual {p2, p0, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 29
    .line 30
    #@1e
    .line 31
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result p0

    #@22
    .line 35
    int-to-float p0, p0

    #@23
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 37
    .line 38
    #@26
    .line 39
    move-result v0

    #@27
    .line 40
    int-to-float v0, v0

    #@28
    .line 41
    invoke-virtual {p2, p0, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object p0

    #@2f
    .line 48
    invoke-virtual {p0}, Landroid/graphics/Matrix;->isIdentity()Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result p0

    #@33
    .line 52
    if-nez p0, :cond_1

    .line 53
    #@35
    .line 54
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p0

    #@39
    .line 58
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 59
    .line 60
    #@3c
    .line 61
    :cond_1
    return-void
.end method
