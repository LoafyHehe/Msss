# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 0 annotations • max 1 registers

.class public final Lax/b5/a;
.super Ljava/lang/Object;


# static fields
.field public static final a:[I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    const/16 v0, 0xc

    .line 2
    #@2
    .line 3
    new-array v0, v0, [I

    .line 4
    #@4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    #@7
    .line 8
    sput-object v0, Lax/b5/a;->a:[I

    .line 9
    #@9
    .line 10
    return-void

    #@a
    .line 11
    :array_0
    .array-data 4
        0x10100c4
        0x10100eb
        0x10100f1
        0x7f04023e
        0x7f04023f
        0x7f040240
        0x7f040241
        0x7f040242
        0x7f040300
        0x7f040471
        0x7f0404d8
        0x7f0404eb
    .end array-data
.end method
