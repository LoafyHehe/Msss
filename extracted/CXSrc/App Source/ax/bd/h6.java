# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 3 methods • 0 annotations • max 9 registers

.class public final enum Lax/bd/h6;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum X:Lax/bd/h6;

.field public static final enum Y:Lax/bd/h6;

.field public static final enum Z:Lax/bd/h6;

.field public static final enum n0:Lax/bd/h6;

.field public static final synthetic o0:[Lax/bd/h6;


# instance fields
.field public final q:B


# direct methods
.method static constructor <clinit>()V
    .locals 9

    #@0
    .line 1
    new-instance v0, Lax/bd/h6;

    .line 2
    #@2
    .line 3
    const-string v1, "UNKNOWN"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    invoke-direct {v0, v1, v2, v2}, Lax/bd/h6;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    #@8
    .line 9
    sput-object v0, Lax/bd/h6;->X:Lax/bd/h6;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/bd/h6;

    .line 12
    #@c
    .line 13
    const-string v3, "SUCCESS"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x1

    #@f
    .line 16
    invoke-direct {v1, v3, v4, v4}, Lax/bd/h6;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    #@12
    .line 19
    sput-object v1, Lax/bd/h6;->Y:Lax/bd/h6;

    .line 20
    #@14
    .line 21
    new-instance v3, Lax/bd/h6;

    .line 22
    #@16
    .line 23
    const-string v5, "FAILURE"

    .line 24
    #@18
    .line 25
    const/4 v6, 0x2

    #@19
    .line 26
    invoke-direct {v3, v5, v6, v6}, Lax/bd/h6;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    #@1c
    .line 29
    sput-object v3, Lax/bd/h6;->Z:Lax/bd/h6;

    .line 30
    #@1e
    .line 31
    new-instance v5, Lax/bd/h6;

    .line 32
    #@20
    .line 33
    const-string v7, "BACKOFF"

    .line 34
    #@22
    .line 35
    const/4 v8, 0x3

    #@23
    .line 36
    invoke-direct {v5, v7, v8, v8}, Lax/bd/h6;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v5, Lax/bd/h6;->n0:Lax/bd/h6;

    .line 40
    #@28
    .line 41
    const/4 v7, 0x4

    #@29
    .line 42
    new-array v7, v7, [Lax/bd/h6;

    .line 43
    #@2b
    .line 44
    aput-object v0, v7, v2

    .line 45
    #@2d
    .line 46
    aput-object v1, v7, v4

    .line 47
    #@2f
    .line 48
    aput-object v3, v7, v6

    .line 49
    #@31
    .line 50
    aput-object v5, v7, v8

    .line 51
    #@33
    .line 52
    sput-object v7, Lax/bd/h6;->o0:[Lax/bd/h6;

    .line 53
    #@35
    .line 54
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
    iput-byte p3, p0, Lax/bd/h6;->q:B

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static values()[Lax/bd/h6;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/bd/h6;->o0:[Lax/bd/h6;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, [Lax/bd/h6;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, [Lax/bd/h6;

    .line 8
    #@8
    .line 9
    return-object v0
.end method
