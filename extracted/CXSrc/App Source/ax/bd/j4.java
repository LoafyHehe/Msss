# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 7 registers

.class public final enum Lax/bd/j4;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum X:Lax/bd/j4;

.field public static final enum Y:Lax/bd/j4;

.field public static final synthetic Z:[Lax/bd/j4;


# instance fields
.field public final q:[Lax/bd/k4;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    #@0
    .line 1
    new-instance v0, Lax/bd/j4;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x2

    #@3
    .line 4
    new-array v2, v1, [Lax/bd/k4;

    .line 5
    #@5
    .line 6
    const/4 v3, 0x0

    #@6
    .line 7
    sget-object v4, Lax/bd/k4;->X:Lax/bd/k4;

    .line 8
    #@8
    .line 9
    aput-object v4, v2, v3

    .line 10
    #@a
    .line 11
    const/4 v4, 0x1

    #@b
    .line 12
    sget-object v5, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 13
    #@d
    .line 14
    aput-object v5, v2, v4

    .line 15
    #@f
    .line 16
    const-string v5, "STORAGE"

    .line 17
    #@11
    .line 18
    invoke-direct {v0, v5, v3, v2}, Lax/bd/j4;-><init>(Ljava/lang/String;I[Lax/bd/k4;)V

    .line 19
    .line 20
    #@14
    .line 21
    sput-object v0, Lax/bd/j4;->X:Lax/bd/j4;

    .line 22
    #@16
    .line 23
    new-instance v2, Lax/bd/j4;

    .line 24
    #@18
    .line 25
    new-array v5, v4, [Lax/bd/k4;

    .line 26
    #@1a
    .line 27
    sget-object v6, Lax/bd/k4;->Z:Lax/bd/k4;

    .line 28
    #@1c
    .line 29
    aput-object v6, v5, v3

    .line 30
    #@1e
    .line 31
    const-string v6, "DMA"

    .line 32
    #@20
    .line 33
    invoke-direct {v2, v6, v4, v5}, Lax/bd/j4;-><init>(Ljava/lang/String;I[Lax/bd/k4;)V

    .line 34
    .line 35
    #@23
    .line 36
    sput-object v2, Lax/bd/j4;->Y:Lax/bd/j4;

    .line 37
    #@25
    .line 38
    new-array v1, v1, [Lax/bd/j4;

    .line 39
    #@27
    .line 40
    aput-object v0, v1, v3

    .line 41
    #@29
    .line 42
    aput-object v2, v1, v4

    .line 43
    #@2b
    .line 44
    sput-object v1, Lax/bd/j4;->Z:[Lax/bd/j4;

    .line 45
    #@2d
    .line 46
    return-void
.end method

.method public varargs constructor <init>(Ljava/lang/String;I[Lax/bd/k4;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p3, p0, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static values()[Lax/bd/j4;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/bd/j4;->Z:[Lax/bd/j4;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/bd/j4;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/bd/j4;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
