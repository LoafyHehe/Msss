# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 0 annotations • max 3 registers

.class public Lax/bd/g8;
.super Lax/bd/f4;
.source "SourceFile"


# instance fields
.field public final X:Lax/bd/b9;


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p1, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, v0}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 7
    #@7
    .line 8
    return-void
.end method
