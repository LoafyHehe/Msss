# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 1 annotations • max 3 registers

.class public final Lax/be/p;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/be/p$a;
    }
.end annotation


# direct methods
.method public static a(Landroid/content/Context;I)F
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    int-to-float p1, p1

    #@5
    .line 6
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p0

    #@9
    .line 10
    const/4 v0, 0x1

    #@a
    .line 11
    invoke-static {v0, p1, p0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 12
    .line 13
    #@d
    .line 14
    move-result p0

    #@e
    .line 15
    return p0
.end method

.method public static b(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x3

    #@1
    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    #@3
    .line 4
    const/4 v0, 0x5

    #@4
    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    #@6
    .line 7
    const/16 v0, 0x9

    .line 8
    #@8
    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    #@a
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    #@d
    .line 14
    return-object p1

    #@e
    .line 15
    :pswitch_0
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 16
    #@10
    .line 17
    return-object p0

    #@11
    .line 18
    :pswitch_1
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SCREEN:Landroid/graphics/PorterDuff$Mode;

    .line 19
    #@13
    .line 20
    return-object p0

    #@14
    .line 21
    :pswitch_2
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->MULTIPLY:Landroid/graphics/PorterDuff$Mode;

    .line 22
    #@16
    .line 23
    return-object p0

    #@17
    .line 24
    :cond_0
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 25
    #@19
    .line 26
    return-object p0

    #@1a
    .line 27
    :cond_1
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 28
    #@1c
    .line 29
    return-object p0

    #@1d
    .line 30
    :cond_2
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 31
    #@1f
    .line 32
    return-object p0

    #@20
    .line 33
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
