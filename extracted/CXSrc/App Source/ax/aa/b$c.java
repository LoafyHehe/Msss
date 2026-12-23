# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 9 fields • 4 methods • 3 annotations • max 17 registers

.class public final enum Lax/aa/b$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lax/aa/b$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum X:Lax/aa/b$c;

.field public static final enum Y:Lax/aa/b$c;

.field public static final enum Z:Lax/aa/b$c;

.field public static final enum n0:Lax/aa/b$c;

.field public static final enum o0:Lax/aa/b$c;

.field public static final enum p0:Lax/aa/b$c;

.field public static final enum q:Lax/aa/b$c;

.field public static final enum q0:Lax/aa/b$c;

.field private static final synthetic r0:[Lax/aa/b$c;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    #@0
    .line 1
    new-instance v0, Lax/aa/b$c;

    .line 2
    #@2
    .line 3
    const-string v1, "TEMPLATE_NOT_FOUND"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    invoke-direct {v0, v1, v2}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/aa/b$c;->q:Lax/aa/b$c;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/aa/b$c;

    .line 12
    #@c
    .line 13
    const-string v3, "RESTRICTED_CONTENT"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x1

    #@f
    .line 16
    invoke-direct {v1, v3, v4}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    #@12
    .line 19
    sput-object v1, Lax/aa/b$c;->X:Lax/aa/b$c;

    .line 20
    #@14
    .line 21
    new-instance v3, Lax/aa/b$c;

    .line 22
    #@16
    .line 23
    const-string v5, "OTHER"

    .line 24
    #@18
    .line 25
    const/4 v6, 0x2

    #@19
    .line 26
    invoke-direct {v3, v5, v6}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    #@1c
    .line 29
    sput-object v3, Lax/aa/b$c;->Y:Lax/aa/b$c;

    .line 30
    #@1e
    .line 31
    new-instance v5, Lax/aa/b$c;

    .line 32
    #@20
    .line 33
    const-string v7, "PATH"

    .line 34
    #@22
    .line 35
    const/4 v8, 0x3

    #@23
    .line 36
    invoke-direct {v5, v7, v8}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v5, Lax/aa/b$c;->Z:Lax/aa/b$c;

    .line 40
    #@28
    .line 41
    new-instance v7, Lax/aa/b$c;

    .line 42
    #@2a
    .line 43
    const-string v9, "UNSUPPORTED_FOLDER"

    .line 44
    #@2c
    .line 45
    const/4 v10, 0x4

    #@2d
    .line 46
    invoke-direct {v7, v9, v10}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    #@30
    .line 49
    sput-object v7, Lax/aa/b$c;->n0:Lax/aa/b$c;

    .line 50
    #@32
    .line 51
    new-instance v9, Lax/aa/b$c;

    .line 52
    #@34
    .line 53
    const-string v11, "PROPERTY_FIELD_TOO_LARGE"

    .line 54
    #@36
    .line 55
    const/4 v12, 0x5

    #@37
    .line 56
    invoke-direct {v9, v11, v12}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    #@3a
    .line 59
    sput-object v9, Lax/aa/b$c;->o0:Lax/aa/b$c;

    .line 60
    #@3c
    .line 61
    new-instance v11, Lax/aa/b$c;

    .line 62
    #@3e
    .line 63
    const-string v13, "DOES_NOT_FIT_TEMPLATE"

    .line 64
    #@40
    .line 65
    const/4 v14, 0x6

    #@41
    .line 66
    invoke-direct {v11, v13, v14}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    #@44
    .line 69
    sput-object v11, Lax/aa/b$c;->p0:Lax/aa/b$c;

    .line 70
    #@46
    .line 71
    new-instance v13, Lax/aa/b$c;

    .line 72
    #@48
    .line 73
    const-string v15, "DUPLICATE_PROPERTY_GROUPS"

    .line 74
    #@4a
    .line 75
    const/16 v16, 0x0

    .line 76
    #@4c
    .line 77
    const/4 v2, 0x7

    #@4d
    .line 78
    invoke-direct {v13, v15, v2}, Lax/aa/b$c;-><init>(Ljava/lang/String;I)V

    .line 79
    .line 80
    #@50
    .line 81
    sput-object v13, Lax/aa/b$c;->q0:Lax/aa/b$c;

    .line 82
    #@52
    .line 83
    const/16 v15, 0x8

    .line 84
    #@54
    .line 85
    new-array v15, v15, [Lax/aa/b$c;

    .line 86
    #@56
    .line 87
    aput-object v0, v15, v16

    .line 88
    #@58
    .line 89
    aput-object v1, v15, v4

    .line 90
    #@5a
    .line 91
    aput-object v3, v15, v6

    .line 92
    #@5c
    .line 93
    aput-object v5, v15, v8

    .line 94
    #@5e
    .line 95
    aput-object v7, v15, v10

    .line 96
    #@60
    .line 97
    aput-object v9, v15, v12

    .line 98
    #@62
    .line 99
    aput-object v11, v15, v14

    .line 100
    #@64
    .line 101
    aput-object v13, v15, v2

    .line 102
    #@66
    .line 103
    sput-object v15, Lax/aa/b$c;->r0:[Lax/aa/b$c;

    .line 104
    #@68
    .line 105
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lax/aa/b$c;
    .locals 1

    #@0
    .line 1
    const-class v0, Lax/aa/b$c;

    .line 2
    #@2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p0

    #@6
    .line 7
    check-cast p0, Lax/aa/b$c;

    .line 8
    #@8
    .line 9
    return-object p0
.end method

.method public static values()[Lax/aa/b$c;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/aa/b$c;->r0:[Lax/aa/b$c;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/aa/b$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/aa/b$c;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
