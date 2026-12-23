# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 14 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/c1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/ts/l;
.implements Lax/x2/k$a;


# direct methods
.method public static bridge synthetic a(Landroid/system/StructStat;)Landroid/system/StructTimespec;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Landroid/system/StructStat;->st_atim:Landroid/system/StructTimespec;

    #@2
    return-object p0
.end method

.method public static bridge synthetic c()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;
    .locals 1

    #@0
    .line 1
    sget-object v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_UP:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    #@2
    return-object v0
.end method

.method public static bridge synthetic d(Ljava/lang/Object;)Landroid/window/OnBackInvokedDispatcher;
    .locals 0

    #@0
    .line 1
    check-cast p0, Landroid/window/OnBackInvokedDispatcher;

    #@2
    return-object p0
.end method

.method public static e(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    return-object p0
.end method

.method public static synthetic f(Ljava/io/FileInputStream;)Ljava/nio/channels/FileChannel;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    #@3
    move-result-object p0

    #@4
    invoke-static {p0}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    #@7
    move-result-object p0

    #@8
    return-object p0
.end method

.method public static synthetic g(Landroid/view/accessibility/AccessibilityNodeInfo;Lj$/time/Duration;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lj$/time/TimeConversions;->convert(Lj$/time/Duration;)Ljava/time/Duration;

    #@3
    move-result-object p1

    #@4
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMinDurationBetweenContentChanges(Ljava/time/Duration;)V

    #@7
    return-void
.end method

.method public static synthetic h(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    const-string v1, "Thread "

    #@4
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@d
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@10
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@13
    move-result-object p0

    #@14
    new-instance p1, Ljava/lang/AssertionError;

    #@16
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    #@19
    throw p1
.end method

.method public static synthetic i(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@d
    move-result-object p0

    #@e
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@11
    move-result-object p0

    #@12
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@15
    throw v0
.end method

.method public static synthetic j(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static k(Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    invoke-static {p2, p0}, Lax/m2/s;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    #@f
    .line 16
    return-void
.end method

.method public static synthetic l(Ljava/lang/StringBuilder;Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@3
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@6
    move-result-object p0

    #@7
    new-instance p1, Lax/rh/r;

    #@9
    invoke-direct {p1, p0, p2}, Lax/rh/r;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    #@c
    throw p1
.end method

.method public static synthetic m(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/w6/j;

    #@2
    invoke-direct {v0, p0}, Lax/w6/j;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic n(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/xc/p9;

    #@2
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method


# virtual methods
.method public b(Lax/ts/i;)Z
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lj$/util/Objects;->nonNull(Ljava/lang/Object;)Z

    #@3
    move-result p1

    #@4
    return p1
.end method
