# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 3 registers

.class public final synthetic Lax/c3/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/c3/l0;

.field public final synthetic q:Lax/m2/j;


# direct methods
.method public synthetic constructor <init>(Lax/m2/j;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/c3/k0;->q:Lax/m2/j;

    #@5
    iput-object p2, p0, Lax/c3/k0;->X:Lax/c3/l0;

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/k0;->q:Lax/m2/j;

    #@2
    iget-object v1, p0, Lax/c3/k0;->X:Lax/c3/l0;

    #@4
    invoke-static {v0, v1}, Lax/c3/l0$a;->a(Lax/m2/j;Lax/c3/l0;)V

    #@7
    return-void
.end method
