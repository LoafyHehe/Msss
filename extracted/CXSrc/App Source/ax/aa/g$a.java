# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 2 annotations • max 3 registers

.class synthetic Lax/aa/g$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/g;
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
    invoke-static {}, Lax/aa/g$c;->values()[Lax/aa/g$c;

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
    sput-object v0, Lax/aa/g$a;->a:[I

    .line 9
    #@9
    .line 10
    :try_start_0
    sget-object v1, Lax/aa/g$c;->q:Lax/aa/g$c;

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
    sget-object v0, Lax/aa/g$a;->a:[I

    .line 20
    #@14
    .line 21
    sget-object v1, Lax/aa/g$c;->X:Lax/aa/g$c;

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
    return-void
.end method
