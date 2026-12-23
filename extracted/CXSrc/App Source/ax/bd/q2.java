# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/bd/q2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/Object;

.field public final synthetic b:Lax/bd/f4;


# direct methods
.method public constructor <init>(Lax/bd/u2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/q2;->a:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/q2;->b:Lax/bd/f4;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(Lax/bd/x7;)V
    .locals 0

    #@0
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/q2;->b:Lax/bd/f4;

    #@5
    return-void
.end method
