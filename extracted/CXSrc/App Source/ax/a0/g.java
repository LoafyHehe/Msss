# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 0 annotations • max 2 registers

.class public final Lax/a0/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/a0/m;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/a0/m;-><init>(I)V

    .line 5
    .line 6
    #@6
    .line 7
    new-array v0, v1, [I

    .line 8
    #@8
    .line 9
    sput-object v0, Lax/a0/g;->a:[I

    .line 10
    #@a
    .line 11
    return-void
.end method
