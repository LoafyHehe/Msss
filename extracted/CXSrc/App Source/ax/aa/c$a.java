# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 2 annotations • max 3 registers

.class synthetic Lax/aa/c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation


# static fields
.field static final synthetic a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    invoke-static {}, Lax/aa/c$c;->values()[Lax/aa/c$c;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    array-length v0, v0

    #@5
    .line 6
    new-array v0, v0, [I

    .line 7
    #@7
    .line 8
    sput-object v0, Lax/aa/c$a;->a:[I

    .line 9
    #@9
    .line 10
    :try_start_0
    sget-object v1, Lax/aa/c$c;->q:Lax/aa/c$c;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    const/4 v2, 0x1

    #@10
    .line 17
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    #@12
    .line 19
    :catch_0
    :try_start_1
    sget-object v0, Lax/aa/c$a;->a:[I

    .line 20
    #@14
    .line 21
    sget-object v1, Lax/aa/c$c;->X:Lax/aa/c$c;

    .line 22
    #@16
    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v1

    #@1a
    .line 27
    const/4 v2, 0x2

    #@1b
    .line 28
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 29
    #@1d
    .line 30
    :catch_1
    :try_start_2
    sget-object v0, Lax/aa/c$a;->a:[I

    .line 31
    #@1f
    .line 32
    sget-object v1, Lax/aa/c$c;->Y:Lax/aa/c$c;

    .line 33
    #@21
    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    #@24
    .line 37
    move-result v1

    #@25
    .line 38
    const/4 v2, 0x3

    #@26
    .line 39
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    #@28
    .line 41
    :catch_2
    :try_start_3
    sget-object v0, Lax/aa/c$a;->a:[I

    .line 42
    #@2a
    .line 43
    sget-object v1, Lax/aa/c$c;->Z:Lax/aa/c$c;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v1

    #@30
    .line 49
    const/4 v2, 0x4

    #@31
    .line 50
    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 51
    #@33
    .line 52
    :catch_3
    :try_start_4
    sget-object v0, Lax/aa/c$a;->a:[I

    .line 53
    #@35
    .line 54
    sget-object v1, Lax/aa/c$c;->n0:Lax/aa/c$c;

    .line 55
    #@37
    .line 56
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v1

    #@3b
    .line 60
    const/4 v2, 0x5

    #@3c
    .line 61
    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 62
    #@3e
    .line 63
    :catch_4
    :try_start_5
    sget-object v0, Lax/aa/c$a;->a:[I

    .line 64
    #@40
    .line 65
    sget-object v1, Lax/aa/c$c;->o0:Lax/aa/c$c;

    .line 66
    #@42
    .line 67
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 68
    .line 69
    #@45
    .line 70
    move-result v1

    #@46
    .line 71
    const/4 v2, 0x6

    #@47
    .line 72
    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 73
    #@49
    .line 74
    :catch_5
    return-void
.end method
