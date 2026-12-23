# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 4 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/c3/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/m2/j;
.implements Lax/m2/r$a;
.implements Lax/wb/b$a;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/i0;->q:Ljava/lang/Object;

    #@2
    iput-object p2, p0, Lax/c3/i0;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i0;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/c3/l0$a;

    #@4
    iget-object v1, p0, Lax/c3/i0;->X:Ljava/lang/Object;

    #@6
    check-cast v1, Lax/c3/b0;

    #@8
    check-cast p1, Lax/c3/l0;

    #@a
    invoke-static {v0, v1, p1}, Lax/c3/l0$a;->e(Lax/c3/l0$a;Lax/c3/b0;Lax/c3/l0;)V

    #@d
    return-void
.end method

.method public execute()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i0;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/ub/j;

    #@4
    iget-object v1, p0, Lax/c3/i0;->X:Ljava/lang/Object;

    #@6
    check-cast v1, Lax/nb/p;

    #@8
    invoke-static {v0, v1}, Lax/ub/j;->d(Lax/ub/j;Lax/nb/p;)Ljava/lang/Boolean;

    #@b
    move-result-object v0

    #@c
    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i0;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/t2/b$a;

    #@4
    iget-object v1, p0, Lax/c3/i0;->X:Ljava/lang/Object;

    #@6
    check-cast v1, Lax/j2/c0;

    #@8
    check-cast p1, Lax/t2/b;

    #@a
    invoke-static {v0, v1, p1}, Lax/t2/p0;->Z0(Lax/t2/b$a;Lax/j2/c0;Lax/t2/b;)V

    #@d
    return-void
.end method
