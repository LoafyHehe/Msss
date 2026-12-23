# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 4 methods • 3 annotations • max 5 registers

.class public final enum Lax/aa/g$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lax/aa/g$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum X:Lax/aa/g$c;

.field private static final synthetic Y:[Lax/aa/g$c;

.field public static final enum q:Lax/aa/g$c;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    #@0
    .line 1
    new-instance v0, Lax/aa/g$c;

    .line 2
    #@2
    .line 3
    const-string v1, "FILTER_SOME"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    invoke-direct {v0, v1, v2}, Lax/aa/g$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/aa/g$c;->q:Lax/aa/g$c;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/aa/g$c;

    .line 12
    #@c
    .line 13
    const-string v3, "OTHER"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x1

    #@f
    .line 16
    invoke-direct {v1, v3, v4}, Lax/aa/g$c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    #@12
    .line 19
    sput-object v1, Lax/aa/g$c;->X:Lax/aa/g$c;

    .line 20
    #@14
    .line 21
    const/4 v3, 0x2

    #@15
    .line 22
    new-array v3, v3, [Lax/aa/g$c;

    .line 23
    #@17
    .line 24
    aput-object v0, v3, v2

    .line 25
    #@19
    .line 26
    aput-object v1, v3, v4

    .line 27
    #@1b
    .line 28
    sput-object v3, Lax/aa/g$c;->Y:[Lax/aa/g$c;

    .line 29
    #@1d
    .line 30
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

.method public static valueOf(Ljava/lang/String;)Lax/aa/g$c;
    .locals 1

    #@0
    .line 1
    const-class v0, Lax/aa/g$c;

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
    check-cast p0, Lax/aa/g$c;

    .line 8
    #@8
    .line 9
    return-object p0
.end method

.method public static values()[Lax/aa/g$c;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/aa/g$c;->Y:[Lax/aa/g$c;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/aa/g$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/aa/g$c;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
