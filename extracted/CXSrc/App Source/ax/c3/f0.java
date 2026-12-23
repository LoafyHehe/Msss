# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/c3/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/m2/j;


# instance fields
.field public final synthetic X:Lax/c3/y;

.field public final synthetic Y:Lax/c3/b0;

.field public final synthetic q:Lax/c3/l0$a;


# direct methods
.method public synthetic constructor <init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/f0;->q:Lax/c3/l0$a;

    #@5
    iput-object p2, p0, Lax/c3/f0;->X:Lax/c3/y;

    #@7
    iput-object p3, p0, Lax/c3/f0;->Y:Lax/c3/b0;

    #@9
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f0;->Y:Lax/c3/b0;

    #@2
    check-cast p1, Lax/c3/l0;

    #@4
    iget-object v1, p0, Lax/c3/f0;->q:Lax/c3/l0$a;

    #@6
    iget-object v2, p0, Lax/c3/f0;->X:Lax/c3/y;

    #@8
    invoke-static {v1, v2, v0, p1}, Lax/c3/l0$a;->f(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V

    #@b
    return-void
.end method
