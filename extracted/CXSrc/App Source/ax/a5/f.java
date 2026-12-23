# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/a5/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic q:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroidx/profileinstaller/ProfileInstallerInitializer;Landroid/content/Context;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p2, p0, Lax/a5/f;->q:Landroid/content/Context;

    #@5
    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 3

    #@0
    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    #@2
    .line 3
    const/16 p2, 0x1c

    .line 4
    #@4
    .line 5
    if-lt p1, p2, :cond_0

    .line 6
    #@6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    invoke-static {p1}, Landroidx/profileinstaller/ProfileInstallerInitializer$a;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object p1

    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :cond_0
    new-instance p1, Landroid/os/Handler;

    .line 17
    #@11
    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p2

    #@15
    .line 22
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 23
    .line 24
    #@18
    .line 25
    :goto_0
    new-instance p2, Ljava/util/Random;

    .line 26
    #@1a
    .line 27
    invoke-direct {p2}, Ljava/util/Random;-><init>()V

    .line 28
    .line 29
    #@1d
    .line 30
    const/16 v0, 0x3e8

    .line 31
    #@1f
    .line 32
    const/4 v1, 0x1

    #@20
    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    #@23
    .line 36
    move-result v0

    #@24
    .line 37
    invoke-virtual {p2, v0}, Ljava/util/Random;->nextInt(I)I

    .line 38
    .line 39
    #@27
    .line 40
    move-result p2

    #@28
    .line 41
    new-instance v0, Lax/a5/g;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x0

    #@2b
    .line 44
    iget-object v2, p0, Lax/a5/f;->q:Landroid/content/Context;

    .line 45
    #@2d
    .line 46
    invoke-direct {v0, v2, v1}, Lax/a5/g;-><init>(Ljava/lang/Object;B)V

    .line 47
    .line 48
    #@30
    .line 49
    add-int/lit16 p2, p2, 0x1388

    .line 50
    #@32
    .line 51
    int-to-long v1, p2

    #@33
    .line 52
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 53
    .line 54
    #@36
    .line 55
    return-void
.end method
