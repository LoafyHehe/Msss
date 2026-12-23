# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/bd/w4;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:Lax/bd/z5;


# direct methods
.method public constructor <init>(Lax/bd/z5;Lax/bd/h4;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/w4;->e:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w4;->e:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/z5;->G()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
