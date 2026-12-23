# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 9 registers

.class public final enum Lax/bd/z7;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum X:Lax/bd/z7;

.field public static final synthetic Y:[Lax/bd/z7;

.field public static final enum q:Lax/bd/z7;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    #@0
    .line 1
    new-instance v0, Lax/bd/z7;

    .line 2
    #@2
    .line 3
    const-string v1, "CONSENT"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/bd/z7;->q:Lax/bd/z7;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/bd/z7;

    .line 12
    #@c
    .line 13
    const-string v3, "LEGITIMATE_INTEREST"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x1

    #@f
    .line 16
    invoke-direct {v1, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    #@12
    .line 19
    new-instance v3, Lax/bd/z7;

    .line 20
    #@14
    .line 21
    const-string v5, "FLEXIBLE_CONSENT"

    .line 22
    #@16
    .line 23
    const/4 v6, 0x2

    #@17
    .line 24
    invoke-direct {v3, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 25
    .line 26
    #@1a
    .line 27
    new-instance v5, Lax/bd/z7;

    .line 28
    #@1c
    .line 29
    const-string v7, "FLEXIBLE_LEGITIMATE_INTEREST"

    .line 30
    #@1e
    .line 31
    const/4 v8, 0x3

    #@1f
    .line 32
    invoke-direct {v5, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 33
    .line 34
    #@22
    .line 35
    sput-object v5, Lax/bd/z7;->X:Lax/bd/z7;

    .line 36
    #@24
    .line 37
    const/4 v7, 0x4

    #@25
    .line 38
    new-array v7, v7, [Lax/bd/z7;

    .line 39
    #@27
    .line 40
    aput-object v0, v7, v2

    .line 41
    #@29
    .line 42
    aput-object v1, v7, v4

    .line 43
    #@2b
    .line 44
    aput-object v3, v7, v6

    .line 45
    #@2d
    .line 46
    aput-object v5, v7, v8

    .line 47
    #@2f
    .line 48
    sput-object v7, Lax/bd/z7;->Y:[Lax/bd/z7;

    .line 49
    #@31
    .line 50
    return-void
.end method

.method public static values()[Lax/bd/z7;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/bd/z7;->Y:[Lax/bd/z7;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/bd/z7;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/bd/z7;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
