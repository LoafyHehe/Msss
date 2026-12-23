# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 3 methods • 0 annotations • max 14 registers

.class public final enum Lax/bd/i6;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum X:Lax/bd/i6;

.field public static final enum Y:Lax/bd/i6;

.field public static final enum Z:Lax/bd/i6;

.field public static final enum n0:Lax/bd/i6;

.field public static final enum o0:Lax/bd/i6;

.field public static final enum p0:Lax/bd/i6;

.field public static final synthetic q0:[Lax/bd/i6;


# instance fields
.field public final q:B


# direct methods
.method static constructor <clinit>()V
    .locals 14

    #@0
    .line 1
    new-instance v0, Lax/bd/i6;

    .line 2
    #@2
    .line 3
    const-string v1, "GOOGLE_ANALYTICS"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    invoke-direct {v0, v1, v2, v2}, Lax/bd/i6;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/bd/i6;->X:Lax/bd/i6;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/bd/i6;

    .line 12
    #@c
    .line 13
    const-string v3, "GOOGLE_SIGNAL"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x1

    #@f
    .line 16
    invoke-direct {v1, v3, v4, v4}, Lax/bd/i6;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    #@12
    .line 19
    sput-object v1, Lax/bd/i6;->Y:Lax/bd/i6;

    .line 20
    #@14
    .line 21
    new-instance v3, Lax/bd/i6;

    .line 22
    #@16
    .line 23
    const-string v5, "SGTM"

    .line 24
    #@18
    .line 25
    const/4 v6, 0x2

    #@19
    .line 26
    invoke-direct {v3, v5, v6, v6}, Lax/bd/i6;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    #@1c
    .line 29
    sput-object v3, Lax/bd/i6;->Z:Lax/bd/i6;

    .line 30
    #@1e
    .line 31
    new-instance v5, Lax/bd/i6;

    .line 32
    #@20
    .line 33
    const-string v7, "SGTM_CLIENT"

    .line 34
    #@22
    .line 35
    const/4 v8, 0x3

    #@23
    .line 36
    invoke-direct {v5, v7, v8, v8}, Lax/bd/i6;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v5, Lax/bd/i6;->n0:Lax/bd/i6;

    .line 40
    #@28
    .line 41
    new-instance v7, Lax/bd/i6;

    .line 42
    #@2a
    .line 43
    const-string v9, "GOOGLE_SIGNAL_PENDING"

    .line 44
    #@2c
    .line 45
    const/4 v10, 0x4

    #@2d
    .line 46
    invoke-direct {v7, v9, v10, v10}, Lax/bd/i6;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    #@30
    .line 49
    sput-object v7, Lax/bd/i6;->o0:Lax/bd/i6;

    .line 50
    #@32
    .line 51
    new-instance v9, Lax/bd/i6;

    .line 52
    #@34
    .line 53
    const/16 v11, 0x63

    .line 54
    #@36
    .line 55
    const-string v12, "UNKNOWN"

    .line 56
    #@38
    .line 57
    const/4 v13, 0x5

    #@39
    .line 58
    invoke-direct {v9, v12, v13, v11}, Lax/bd/i6;-><init>(Ljava/lang/String;II)V

    .line 59
    .line 60
    #@3c
    .line 61
    sput-object v9, Lax/bd/i6;->p0:Lax/bd/i6;

    .line 62
    #@3e
    .line 63
    const/4 v11, 0x6

    #@3f
    .line 64
    new-array v11, v11, [Lax/bd/i6;

    .line 65
    #@41
    .line 66
    aput-object v0, v11, v2

    .line 67
    #@43
    .line 68
    aput-object v1, v11, v4

    .line 69
    #@45
    .line 70
    aput-object v3, v11, v6

    .line 71
    #@47
    .line 72
    aput-object v5, v11, v8

    .line 73
    #@49
    .line 74
    aput-object v7, v11, v10

    .line 75
    #@4b
    .line 76
    aput-object v9, v11, v13

    .line 77
    #@4d
    .line 78
    sput-object v11, Lax/bd/i6;->q0:[Lax/bd/i6;

    .line 79
    #@4f
    .line 80
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    #@3
    .line 4
    iput-byte p3, p0, Lax/bd/i6;->q:B

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static values()[Lax/bd/i6;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/bd/i6;->q0:[Lax/bd/i6;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/bd/i6;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/bd/i6;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
