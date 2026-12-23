# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 12 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/c1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/kb/g;
.implements Lax/ag/f;
.implements Lax/ts/l;
.implements Lax/m2/j;


# direct methods
.method public static synthetic a(I)B
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    if-eq p0, v0, :cond_1

    #@3
    const/4 v0, 0x2

    #@4
    if-eq p0, v0, :cond_1

    #@6
    const/4 v0, 0x3

    #@7
    if-eq p0, v0, :cond_1

    #@9
    const/4 v0, 0x4

    #@a
    if-ne p0, v0, :cond_0

    #@c
    return v0

    #@d
    :cond_0
    const/4 p0, 0x0

    #@e
    throw p0

    #@f
    :cond_1
    return v0
.end method

.method public static synthetic c(Landroid/view/accessibility/AccessibilityNodeInfo;)Lj$/time/Duration;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getMinDurationBetweenContentChanges()Ljava/time/Duration;

    #@3
    move-result-object p0

    #@4
    invoke-static {p0}, Lj$/time/TimeConversions;->convert(Ljava/time/Duration;)Lj$/time/Duration;

    #@7
    move-result-object p0

    #@8
    return-object p0
.end method

.method public static synthetic e()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    #@2
    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    #@5
    throw v0
.end method

.method public static synthetic f(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@e
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@11
    move-result-object p0

    #@12
    new-instance p1, Ljava/lang/IllegalStateException;

    #@14
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@17
    throw p1
.end method

.method public static g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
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
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

.method public static bridge synthetic h(Ljava/lang/Object;)Z
    .locals 0

    #@0
    .line 1
    instance-of p0, p0, Landroid/graphics/drawable/AnimatedImageDrawable;

    #@2
    return p0
.end method

.method public static synthetic i()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/io/EOFException;

    #@2
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    #@5
    throw v0
.end method

.method public static synthetic j()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/w6/a;

    #@2
    invoke-direct {v0}, Lax/w6/a;-><init>()V

    #@5
    throw v0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/v2/k$a;

    #@2
    invoke-virtual {p1}, Lax/v2/k$a;->j()V

    #@5
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    check-cast p1, Lax/lh/j0;

    .line 2
    #@2
    .line 3
    sget-object v0, Lax/lh/k0;->a:Lax/lh/k0;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v0, Lax/lh/k0;->b:Lax/bd/q4;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, p1}, Lax/bd/q4;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    #@13
    .line 20
    const-string p1, "Session Event Type: SESSION_START"

    .line 21
    #@15
    .line 22
    const-string v1, "EventGDTLogger"

    .line 23
    #@17
    .line 24
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    #@1a
    .line 27
    sget-object p1, Lax/eq/a;->b:Ljava/nio/charset/Charset;

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p1

    #@20
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    #@23
    .line 36
    return-object p1
.end method

.method public b(Lax/ts/i;)Z
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lax/ts/m;->b(Lax/ts/i;)Z

    #@3
    move-result p1

    #@4
    return p1
.end method

.method public d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lcom/google/firebase/datatransport/TransportRegistrar;->c(Lax/ag/b0;)Lax/kb/i;

    #@3
    move-result-object p1

    #@4
    return-object p1
.end method
