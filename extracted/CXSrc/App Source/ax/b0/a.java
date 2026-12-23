# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 9 registers

.class public final Lax/b0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[I

.field public static final b:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    new-array v1, v0, [I

    .line 3
    #@3
    .line 4
    sput-object v1, Lax/b0/a;->a:[I

    .line 5
    #@5
    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    sput-object v0, Lax/b0/a;->b:[Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    return-void
.end method

.method public static final a(II[I)I
    .locals 3

    #@0
    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    add-int/lit8 p0, p0, -0x1

    .line 5
    #@5
    .line 6
    const/4 v0, 0x0

    #@6
    .line 7
    :goto_0
    if-gt v0, p0, :cond_2

    .line 8
    #@8
    .line 9
    add-int v1, v0, p0

    .line 10
    #@a
    .line 11
    ushr-int/lit8 v1, v1, 0x1

    .line 12
    #@c
    .line 13
    aget v2, p2, v1

    .line 14
    #@e
    .line 15
    if-ge v2, p1, :cond_0

    .line 16
    #@10
    .line 17
    add-int/lit8 v0, v1, 0x1

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    if-le v2, p1, :cond_1

    .line 21
    #@15
    .line 22
    add-int/lit8 p0, v1, -0x1

    .line 23
    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :cond_1
    return v1

    #@19
    .line 26
    :cond_2
    not-int p0, v0

    #@1a
    .line 27
    return p0
.end method

.method public static final b(J[JI)I
    .locals 5

    #@0
    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    add-int/lit8 p3, p3, -0x1

    .line 5
    #@5
    .line 6
    const/4 v0, 0x0

    #@6
    .line 7
    :goto_0
    if-gt v0, p3, :cond_2

    .line 8
    #@8
    .line 9
    add-int v1, v0, p3

    .line 10
    #@a
    .line 11
    ushr-int/lit8 v1, v1, 0x1

    .line 12
    #@c
    .line 13
    aget-wide v2, p2, v1

    .line 14
    #@e
    .line 15
    cmp-long v4, v2, p0

    .line 16
    #@10
    .line 17
    if-gez v4, :cond_0

    .line 18
    #@12
    .line 19
    add-int/lit8 v0, v1, 0x1

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    if-lez v4, :cond_1

    .line 23
    #@17
    .line 24
    add-int/lit8 p3, v1, -0x1

    .line 25
    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :cond_1
    return v1

    #@1b
    .line 28
    :cond_2
    not-int p0, v0

    #@1c
    .line 29
    return p0
.end method
