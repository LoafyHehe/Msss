# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 13 methods • 2 annotations • max 7 registers

.class public abstract Lax/c3/h;
.super Lax/c3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/h$b;,
        Lax/c3/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lax/c3/a;"
    }
.end annotation


# instance fields
.field private final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "TT;",
            "Lax/c3/h$b<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field private i:Landroid/os/Handler;

.field private j:Lax/o2/y;


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Lax/c3/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 10
    #@a
    .line 11
    return-void
.end method

.method public static synthetic D(Lax/c3/h;Ljava/lang/Object;Lax/c3/d0;Lax/j2/i0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lax/c3/h;->H(Ljava/lang/Object;Lax/c3/d0;Lax/j2/i0;)V

    #@3
    return-void
.end method

.method private synthetic H(Ljava/lang/Object;Lax/c3/d0;Lax/j2/i0;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lax/c3/h;->I(Ljava/lang/Object;Lax/c3/d0;Lax/j2/i0;)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lax/o2/y;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/h;->j:Lax/o2/y;

    .line 2
    #@2
    .line 3
    invoke-static {}, Lax/m2/l0;->A()Landroid/os/Handler;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    iput-object p1, p0, Lax/c3/h;->i:Landroid/os/Handler;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public C()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_0

    .line 16
    #@10
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    check-cast v1, Lax/c3/h$b;

    .line 22
    #@16
    .line 23
    iget-object v2, v1, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 24
    #@18
    .line 25
    iget-object v3, v1, Lax/c3/h$b;->b:Lax/c3/d0$c;

    .line 26
    #@1a
    .line 27
    invoke-interface {v2, v3}, Lax/c3/d0;->m(Lax/c3/d0$c;)V

    .line 28
    .line 29
    #@1d
    .line 30
    iget-object v2, v1, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 31
    #@1f
    .line 32
    iget-object v3, v1, Lax/c3/h$b;->c:Lax/c3/h$a;

    .line 33
    #@21
    .line 34
    invoke-interface {v2, v3}, Lax/c3/d0;->g(Lax/c3/l0;)V

    .line 35
    .line 36
    #@24
    .line 37
    iget-object v2, v1, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 38
    #@26
    .line 39
    iget-object v1, v1, Lax/c3/h$b;->c:Lax/c3/h$a;

    .line 40
    #@28
    .line 41
    invoke-interface {v2, v1}, Lax/c3/d0;->c(Lax/v2/k;)V

    .line 42
    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_0
    iget-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 48
    .line 49
    #@31
    .line 50
    return-void
.end method

.method public abstract E(Ljava/lang/Object;Lax/c3/d0$b;)Lax/c3/d0$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lax/c3/d0$b;",
            ")",
            "Lax/c3/d0$b;"
        }
    .end annotation
.end method

.method public F(Ljava/lang/Object;JLax/c3/d0$b;)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;J",
            "Lax/c3/d0$b;",
            ")J"
        }
    .end annotation

    #@0
    .line 1
    return-wide p2
.end method

.method public G(Ljava/lang/Object;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)I"
        }
    .end annotation

    #@0
    .line 1
    return p2
.end method

.method public abstract I(Ljava/lang/Object;Lax/c3/d0;Lax/j2/i0;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lax/c3/d0;",
            "Lax/j2/i0;",
            ")V"
        }
    .end annotation
.end method

.method public final J(Ljava/lang/Object;Lax/c3/d0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lax/c3/d0;",
            ")V"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/m2/a;->a(Z)V

    .line 10
    .line 11
    #@b
    .line 12
    new-instance v0, Lax/c3/g;

    .line 13
    #@d
    .line 14
    invoke-direct {v0, p0, p1}, Lax/c3/g;-><init>(Lax/c3/h;Ljava/lang/Object;)V

    .line 15
    .line 16
    #@10
    .line 17
    new-instance v1, Lax/c3/h$a;

    .line 18
    #@12
    .line 19
    invoke-direct {v1, p0, p1}, Lax/c3/h$a;-><init>(Lax/c3/h;Ljava/lang/Object;)V

    .line 20
    .line 21
    #@15
    .line 22
    iget-object v2, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 23
    #@17
    .line 24
    new-instance v3, Lax/c3/h$b;

    .line 25
    #@19
    .line 26
    invoke-direct {v3, p2, v0, v1}, Lax/c3/h$b;-><init>(Lax/c3/d0;Lax/c3/d0$c;Lax/c3/h$a;)V

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v2, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object p1, p0, Lax/c3/h;->i:Landroid/os/Handler;

    .line 33
    #@21
    .line 34
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object p1

    #@25
    .line 38
    check-cast p1, Landroid/os/Handler;

    .line 39
    #@27
    .line 40
    invoke-interface {p2, p1, v1}, Lax/c3/d0;->d(Landroid/os/Handler;Lax/c3/l0;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object p1, p0, Lax/c3/h;->i:Landroid/os/Handler;

    .line 44
    #@2c
    .line 45
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p1

    #@30
    .line 49
    check-cast p1, Landroid/os/Handler;

    .line 50
    #@32
    .line 51
    invoke-interface {p2, p1, v1}, Lax/c3/d0;->j(Landroid/os/Handler;Lax/v2/k;)V

    .line 52
    .line 53
    #@35
    .line 54
    iget-object p1, p0, Lax/c3/h;->j:Lax/o2/y;

    .line 55
    #@37
    .line 56
    invoke-virtual {p0}, Lax/c3/a;->x()Lax/t2/a1;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v1

    #@3b
    .line 60
    invoke-interface {p2, v0, p1, v1}, Lax/c3/d0;->l(Lax/c3/d0$c;Lax/o2/y;Lax/t2/a1;)V

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {p0}, Lax/c3/a;->y()Z

    .line 64
    .line 65
    #@41
    .line 66
    move-result p1

    #@42
    .line 67
    if-nez p1, :cond_0

    .line 68
    #@44
    .line 69
    invoke-interface {p2, v0}, Lax/c3/d0;->a(Lax/c3/d0$c;)V

    .line 70
    .line 71
    #@47
    .line 72
    :cond_0
    return-void
.end method

.method public h()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_0

    .line 16
    #@10
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    check-cast v1, Lax/c3/h$b;

    .line 22
    #@16
    .line 23
    iget-object v1, v1, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 24
    #@18
    .line 25
    invoke-interface {v1}, Lax/c3/d0;->h()V

    .line 26
    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_0
    return-void
.end method

.method public v()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_0

    .line 16
    #@10
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    check-cast v1, Lax/c3/h$b;

    .line 22
    #@16
    .line 23
    iget-object v2, v1, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 24
    #@18
    .line 25
    iget-object v1, v1, Lax/c3/h$b;->b:Lax/c3/d0$c;

    .line 26
    #@1a
    .line 27
    invoke-interface {v2, v1}, Lax/c3/d0;->a(Lax/c3/d0$c;)V

    .line 28
    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_0
    return-void
.end method

.method public w()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/h;->h:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_0

    .line 16
    #@10
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    check-cast v1, Lax/c3/h$b;

    .line 22
    #@16
    .line 23
    iget-object v2, v1, Lax/c3/h$b;->a:Lax/c3/d0;

    .line 24
    #@18
    .line 25
    iget-object v1, v1, Lax/c3/h$b;->b:Lax/c3/d0$c;

    .line 26
    #@1a
    .line 27
    invoke-interface {v2, v1}, Lax/c3/d0;->i(Lax/c3/d0$c;)V

    .line 28
    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_0
    return-void
.end method
