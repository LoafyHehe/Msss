# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 8 methods • 0 annotations • max 9 registers

.class public final synthetic Lax/ag/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/ag/f;
.implements Lax/vn/g$b;
.implements Lax/cn/r$a;
.implements Lax/m2/r$a;
.implements Lax/i5/c$c;
.implements Lax/nl/p;
.implements Lcom/alphainventor/filemanager/activity/MainActivity$i0;


# instance fields
.field public final synthetic q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/c7/i;

    #@4
    invoke-static {v0, p1, p2, p3, p4}, Lcom/alphainventor/filemanager/file/c0;->n0(Lax/c7/i;JJ)V

    #@7
    return-void
.end method

.method public b(Lax/y6/j;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lcom/alphainventor/filemanager/file/j;

    #@4
    invoke-static {v0, p1}, Lax/y6/j;->N2(Lcom/alphainventor/filemanager/file/j;Lax/y6/j;)V

    #@7
    return-void
.end method

.method public c(Lax/i5/c$b;)Lax/i5/c;
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/ag/a;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    move-object v2, v0

    #@3
    .line 4
    check-cast v2, Landroid/content/Context;

    .line 5
    #@5
    .line 6
    iget-object v3, p1, Lax/i5/c$b;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iget-object v4, p1, Lax/i5/c$b;->c:Lax/i5/c$a;

    .line 9
    #@9
    .line 10
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    #@c
    .line 13
    if-eqz v3, :cond_0

    .line 14
    #@e
    .line 15
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result p1

    #@12
    .line 19
    if-eqz p1, :cond_0

    .line 20
    #@14
    .line 21
    new-instance v1, Lax/j5/c;

    .line 22
    #@16
    .line 23
    const/4 v5, 0x1

    #@17
    .line 24
    const/4 v6, 0x1

    #@18
    .line 25
    invoke-direct/range {v1 .. v6}, Lax/j5/c;-><init>(Landroid/content/Context;Ljava/lang/String;Lax/i5/c$a;ZZ)V

    .line 26
    .line 27
    #@1b
    .line 28
    return-object v1

    #@1c
    .line 29
    :cond_0
    const-string p1, "Must set a non-null database name to a configuration that uses the no backup directory."

    .line 30
    #@1e
    .line 31
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 32
    .line 33
    #@21
    .line 34
    const/4 p1, 0x0

    #@22
    .line 35
    return-object p1
.end method

.method public d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    return-object p1
.end method

.method public e(ILax/vn/i;Lax/wn/c;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/eo/r;

    #@4
    invoke-static {v0, p1, p2, p3}, Lax/eo/r;->a(Lax/eo/r;ILax/vn/i;Lax/wn/c;)V

    #@7
    return-void
.end method

.method public g(Lax/cn/p;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/jo/c;

    #@4
    check-cast p1, Lax/cn/d;

    #@6
    invoke-static {v0, p1}, Lax/jo/c;->d(Lax/jo/c;Lax/cn/d;)V

    #@9
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/ag/a;->q:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/t2/b$a;

    #@4
    check-cast p1, Lax/t2/b;

    #@6
    invoke-static {v0, p1}, Lax/t2/p0;->s1(Lax/t2/b$a;Lax/t2/b;)V

    #@9
    return-void
.end method
