# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 4 methods • 0 annotations • max 11 registers

.class public final synthetic Lax/c3/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/m2/j;
.implements Lax/f3/j$j$a;
.implements Lax/wb/b$a;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/j0;->q:Ljava/lang/Object;

    #@2
    iput-object p2, p0, Lax/c3/j0;->X:Ljava/lang/Object;

    #@4
    iput-object p3, p0, Lax/c3/j0;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public a(ILax/j2/k0;[I)Ljava/util/List;
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/j0;->q:Ljava/lang/Object;

    #@2
    move-object v1, v0

    #@3
    check-cast v1, Lax/f3/j$e;

    #@5
    iget-object v0, p0, Lax/c3/j0;->X:Ljava/lang/Object;

    #@7
    move-object v2, v0

    #@8
    check-cast v2, Ljava/lang/String;

    #@a
    iget-object v0, p0, Lax/c3/j0;->Y:Ljava/lang/Object;

    #@c
    move-object v3, v0

    #@d
    check-cast v3, Ljava/lang/String;

    #@f
    move v4, p1

    #@10
    move-object v5, p2

    #@11
    move-object v6, p3

    #@12
    invoke-static/range {v1 .. v6}, Lax/f3/j;->x(Lax/f3/j$e;Ljava/lang/String;Ljava/lang/String;ILax/j2/k0;[I)Ljava/util/List;

    #@15
    move-result-object p1

    #@16
    return-object p1
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/j0;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/c3/l0$a;

    #@4
    iget-object v1, p0, Lax/c3/j0;->X:Ljava/lang/Object;

    #@6
    check-cast v1, Lax/c3/d0$b;

    #@8
    iget-object v2, p0, Lax/c3/j0;->Y:Ljava/lang/Object;

    #@a
    check-cast v2, Lax/c3/b0;

    #@c
    check-cast p1, Lax/c3/l0;

    #@e
    invoke-static {v0, v1, v2, p1}, Lax/c3/l0$a;->d(Lax/c3/l0$a;Lax/c3/d0$b;Lax/c3/b0;Lax/c3/l0;)V

    #@11
    return-void
.end method

.method public execute()Ljava/lang/Object;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/j0;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/tb/b;

    #@4
    iget-object v1, p0, Lax/c3/j0;->X:Ljava/lang/Object;

    #@6
    check-cast v1, Lax/nb/p;

    #@8
    iget-object v2, p0, Lax/c3/j0;->Y:Ljava/lang/Object;

    #@a
    check-cast v2, Lax/nb/i;

    #@c
    invoke-static {v0, v1, v2}, Lax/tb/b;->b(Lax/tb/b;Lax/nb/p;Lax/nb/i;)Ljava/lang/Object;

    #@f
    move-result-object v0

    #@10
    return-object v0
.end method
