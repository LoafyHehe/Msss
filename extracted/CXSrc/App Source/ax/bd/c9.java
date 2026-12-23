# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 5 methods • 0 annotations • max 5 registers

.class public final Lax/bd/c9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/zo/a;
.implements Lax/wc/q0;


# instance fields
.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/app/Service;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 9
    .line 10
    #@a
    .line 11
    iput-object p1, p0, Lax/bd/c9;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 14
    iput-object p1, p0, Lax/bd/c9;->q:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c9;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public b(Lax/te/e;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c9;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/te/b$a;

    .line 4
    #@4
    .line 5
    invoke-interface {v0, p1}, Lax/te/b$a;->a(Lax/te/e;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c9;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/oh/b;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/oh/b;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    new-instance v1, Lax/j1/a;

    .line 13
    #@d
    .line 14
    sget-object v2, Lax/lh/q;->q:Lax/lh/q;

    .line 15
    #@f
    .line 16
    invoke-direct {v1, v2}, Lax/j1/a;-><init>(Lax/wp/l;)V

    .line 17
    .line 18
    #@12
    .line 19
    new-instance v2, Lax/i/q;

    .line 20
    #@14
    .line 21
    const/4 v3, 0x1

    #@15
    .line 22
    invoke-direct {v2, v0, v3}, Lax/i/q;-><init>(Ljava/lang/Object;B)V

    .line 23
    .line 24
    #@18
    .line 25
    invoke-static {v1, v2}, Lax/m1/e;->a(Lax/j1/a;Lax/wp/a;)Lax/m1/c;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    return-object v0
.end method
