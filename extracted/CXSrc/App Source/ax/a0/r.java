# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 10 registers

.class public final Lax/a0/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[J


# direct methods
.method static constructor <clinit>()V
    .locals 10

    #@0
    .line 1
    const/4 v0, 0x2

    #@1
    .line 2
    new-array v0, v0, [J

    .line 3
    #@3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/a0/r;->a:[J

    .line 8
    #@8
    .line 9
    const/4 v0, 0x0

    #@9
    .line 10
    invoke-static {v0}, Lax/a0/r;->a(I)I

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    if-lez v1, :cond_1

    .line 15
    #@f
    .line 16
    if-lez v1, :cond_0

    .line 17
    #@11
    .line 18
    const/4 v0, -0x1

    #@12
    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v1

    #@16
    .line 23
    ushr-int/2addr v0, v1

    #@17
    .line 24
    :cond_0
    const/4 v1, 0x7

    #@18
    .line 25
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v0

    #@1c
    .line 29
    :cond_1
    if-nez v0, :cond_2

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_2
    add-int/lit8 v1, v0, 0xf

    .line 33
    #@21
    .line 34
    and-int/lit8 v1, v1, -0x8

    .line 35
    #@23
    .line 36
    shr-int/lit8 v1, v1, 0x3

    .line 37
    #@25
    .line 38
    new-array v1, v1, [J

    .line 39
    #@27
    .line 40
    invoke-static {v1}, Lax/bd/o0;->i([J)V

    .line 41
    .line 42
    #@2a
    .line 43
    shr-int/lit8 v2, v0, 0x3

    .line 44
    #@2c
    .line 45
    and-int/lit8 v3, v0, 0x7

    .line 46
    #@2e
    .line 47
    shl-int/lit8 v3, v3, 0x3

    .line 48
    #@30
    .line 49
    aget-wide v4, v1, v2

    .line 50
    #@32
    .line 51
    const-wide/16 v6, 0xff

    .line 52
    #@34
    .line 53
    shl-long/2addr v6, v3

    #@35
    .line 54
    not-long v8, v6

    #@36
    .line 55
    and-long/2addr v4, v8

    #@37
    .line 56
    or-long/2addr v4, v6

    #@38
    .line 57
    aput-wide v4, v1, v2

    .line 58
    #@3a
    .line 59
    :goto_0
    if-nez v0, :cond_3

    .line 60
    #@3c
    .line 61
    goto :goto_1

    #@3d
    .line 62
    :cond_3
    new-array v1, v0, [Ljava/lang/Object;

    .line 63
    #@3f
    .line 64
    :goto_1
    if-nez v0, :cond_4

    .line 65
    #@41
    .line 66
    goto :goto_2

    #@42
    .line 67
    :cond_4
    new-array v0, v0, [Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    :goto_2
    return-void

    #@45
    .line 70
    nop

    #@46
    :array_0
    .array-data 8
        -0x7f7f7f7f7f7f7f01L    # -2.937446524423077E-306
        -0x1
    .end array-data
.end method

.method public static final a(I)I
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x7

    #@1
    .line 2
    if-ne p0, v0, :cond_0

    .line 3
    #@3
    .line 4
    const/16 p0, 0x8

    .line 5
    #@5
    .line 6
    return p0

    #@6
    .line 7
    :cond_0
    add-int/lit8 v1, p0, -0x1

    .line 8
    #@8
    .line 9
    div-int/2addr v1, v0

    #@9
    .line 10
    add-int/2addr v1, p0

    #@a
    .line 11
    return v1
.end method
