# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 4 methods • 3 annotations • max 13 registers

.class public final enum Lax/aa/c$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lax/aa/c$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum X:Lax/aa/c$c;

.field public static final enum Y:Lax/aa/c$c;

.field public static final enum Z:Lax/aa/c$c;

.field public static final enum n0:Lax/aa/c$c;

.field public static final enum o0:Lax/aa/c$c;

.field private static final synthetic p0:[Lax/aa/c$c;

.field public static final enum q:Lax/aa/c$c;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    #@0
    .line 1
    new-instance v0, Lax/aa/c$c;

    .line 2
    #@2
    .line 3
    const-string v1, "MALFORMED_PATH"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    invoke-direct {v0, v1, v2}, Lax/aa/c$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/aa/c$c;->q:Lax/aa/c$c;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/aa/c$c;

    .line 12
    #@c
    .line 13
    const-string v3, "NOT_FOUND"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x1

    #@f
    .line 16
    invoke-direct {v1, v3, v4}, Lax/aa/c$c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    #@12
    .line 19
    sput-object v1, Lax/aa/c$c;->X:Lax/aa/c$c;

    .line 20
    #@14
    .line 21
    new-instance v3, Lax/aa/c$c;

    .line 22
    #@16
    .line 23
    const-string v5, "NOT_FILE"

    .line 24
    #@18
    .line 25
    const/4 v6, 0x2

    #@19
    .line 26
    invoke-direct {v3, v5, v6}, Lax/aa/c$c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    #@1c
    .line 29
    sput-object v3, Lax/aa/c$c;->Y:Lax/aa/c$c;

    .line 30
    #@1e
    .line 31
    new-instance v5, Lax/aa/c$c;

    .line 32
    #@20
    .line 33
    const-string v7, "NOT_FOLDER"

    .line 34
    #@22
    .line 35
    const/4 v8, 0x3

    #@23
    .line 36
    invoke-direct {v5, v7, v8}, Lax/aa/c$c;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v5, Lax/aa/c$c;->Z:Lax/aa/c$c;

    .line 40
    #@28
    .line 41
    new-instance v7, Lax/aa/c$c;

    .line 42
    #@2a
    .line 43
    const-string v9, "RESTRICTED_CONTENT"

    .line 44
    #@2c
    .line 45
    const/4 v10, 0x4

    #@2d
    .line 46
    invoke-direct {v7, v9, v10}, Lax/aa/c$c;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    #@30
    .line 49
    sput-object v7, Lax/aa/c$c;->n0:Lax/aa/c$c;

    .line 50
    #@32
    .line 51
    new-instance v9, Lax/aa/c$c;

    .line 52
    #@34
    .line 53
    const-string v11, "OTHER"

    .line 54
    #@36
    .line 55
    const/4 v12, 0x5

    #@37
    .line 56
    invoke-direct {v9, v11, v12}, Lax/aa/c$c;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    #@3a
    .line 59
    sput-object v9, Lax/aa/c$c;->o0:Lax/aa/c$c;

    .line 60
    #@3c
    .line 61
    const/4 v11, 0x6

    #@3d
    .line 62
    new-array v11, v11, [Lax/aa/c$c;

    .line 63
    #@3f
    .line 64
    aput-object v0, v11, v2

    .line 65
    #@41
    .line 66
    aput-object v1, v11, v4

    .line 67
    #@43
    .line 68
    aput-object v3, v11, v6

    .line 69
    #@45
    .line 70
    aput-object v5, v11, v8

    .line 71
    #@47
    .line 72
    aput-object v7, v11, v10

    .line 73
    #@49
    .line 74
    aput-object v9, v11, v12

    .line 75
    #@4b
    .line 76
    sput-object v11, Lax/aa/c$c;->p0:[Lax/aa/c$c;

    .line 77
    #@4d
    .line 78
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

.method public static valueOf(Ljava/lang/String;)Lax/aa/c$c;
    .locals 1

    #@0
    .line 1
    const-class v0, Lax/aa/c$c;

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
    check-cast p0, Lax/aa/c$c;

    .line 8
    #@8
    .line 9
    return-object p0
.end method

.method public static values()[Lax/aa/c$c;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/aa/c$c;->p0:[Lax/aa/c$c;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/aa/c$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/aa/c$c;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
