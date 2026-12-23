# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 4 methods • 3 annotations • max 7 registers

.class public final enum Lax/aa/f$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lax/aa/f$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum X:Lax/aa/f$c;

.field public static final enum Y:Lax/aa/f$c;

.field private static final synthetic Z:[Lax/aa/f$c;

.field public static final enum q:Lax/aa/f$c;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    #@0
    .line 1
    new-instance v0, Lax/aa/f$c;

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
    invoke-direct {v0, v1, v2}, Lax/aa/f$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/aa/f$c;->q:Lax/aa/f$c;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/aa/f$c;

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
    invoke-direct {v1, v3, v4}, Lax/aa/f$c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    #@12
    .line 19
    sput-object v1, Lax/aa/f$c;->X:Lax/aa/f$c;

    .line 20
    #@14
    .line 21
    new-instance v3, Lax/aa/f$c;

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
    invoke-direct {v3, v5, v6}, Lax/aa/f$c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    #@1c
    .line 29
    sput-object v3, Lax/aa/f$c;->Y:Lax/aa/f$c;

    .line 30
    #@1e
    .line 31
    const/4 v5, 0x3

    #@1f
    .line 32
    new-array v5, v5, [Lax/aa/f$c;

    .line 33
    #@21
    .line 34
    aput-object v0, v5, v2

    .line 35
    #@23
    .line 36
    aput-object v1, v5, v4

    .line 37
    #@25
    .line 38
    aput-object v3, v5, v6

    .line 39
    #@27
    .line 40
    sput-object v5, Lax/aa/f$c;->Z:[Lax/aa/f$c;

    .line 41
    #@29
    .line 42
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

.method public static valueOf(Ljava/lang/String;)Lax/aa/f$c;
    .locals 1

    #@0
    .line 1
    const-class v0, Lax/aa/f$c;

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
    check-cast p0, Lax/aa/f$c;

    .line 8
    #@8
    .line 9
    return-object p0
.end method

.method public static values()[Lax/aa/f$c;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/aa/f$c;->Z:[Lax/aa/f$c;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/aa/f$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/aa/f$c;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
