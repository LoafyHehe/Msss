# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 24 methods • 0 annotations • max 6 registers

.class public abstract Lax/c3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/d0;


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lax/c3/d0$c;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lax/c3/d0$c;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lax/c3/l0$a;

.field private final d:Lax/v2/k$a;

.field private e:Landroid/os/Looper;

.field private f:Lax/j2/i0;

.field private g:Lax/t2/a1;


# direct methods
.method public constructor <init>()V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x1

    #@6
    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/c3/a;->a:Ljava/util/ArrayList;

    .line 11
    #@b
    .line 12
    new-instance v0, Ljava/util/HashSet;

    .line 13
    #@d
    .line 14
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object v0, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 18
    #@12
    .line 19
    new-instance v0, Lax/c3/l0$a;

    .line 20
    #@14
    .line 21
    invoke-direct {v0}, Lax/c3/l0$a;-><init>()V

    .line 22
    .line 23
    #@17
    .line 24
    iput-object v0, p0, Lax/c3/a;->c:Lax/c3/l0$a;

    .line 25
    #@19
    .line 26
    new-instance v0, Lax/v2/k$a;

    .line 27
    #@1b
    .line 28
    invoke-direct {v0}, Lax/v2/k$a;-><init>()V

    .line 29
    .line 30
    #@1e
    .line 31
    iput-object v0, p0, Lax/c3/a;->d:Lax/v2/k$a;

    .line 32
    #@20
    .line 33
    return-void
.end method


# virtual methods
.method public abstract A(Lax/o2/y;)V
.end method

.method public final B(Lax/j2/i0;)V
    .locals 4

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/a;->f:Lax/j2/i0;

    .line 2
    #@2
    .line 3
    iget-object v0, p0, Lax/c3/a;->a:Ljava/util/ArrayList;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    const/4 v2, 0x0

    #@9
    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    #@b
    .line 12
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v3

    #@f
    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 17
    #@11
    .line 18
    check-cast v3, Lax/c3/d0$c;

    .line 19
    #@13
    .line 20
    invoke-interface {v3, p0, p1}, Lax/c3/d0$c;->a(Lax/c3/d0;Lax/j2/i0;)V

    .line 21
    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    return-void
.end method

.method public abstract C()V
.end method

.method public final a(Lax/c3/d0$c;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    iget-object v1, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    #@b
    .line 12
    if-nez v0, :cond_0

    .line 13
    #@d
    .line 14
    iget-object p1, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 15
    #@f
    .line 16
    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result p1

    #@13
    .line 20
    if-eqz p1, :cond_0

    .line 21
    #@15
    .line 22
    invoke-virtual {p0}, Lax/c3/a;->v()V

    .line 23
    .line 24
    #@18
    .line 25
    :cond_0
    return-void
.end method

.method public final c(Lax/v2/k;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->d:Lax/v2/k$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/v2/k$a;->t(Lax/v2/k;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public final d(Landroid/os/Handler;Lax/c3/l0;)V
    .locals 1

    #@0
    .line 1
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/c3/a;->c:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p1, p2}, Lax/c3/l0$a;->h(Landroid/os/Handler;Lax/c3/l0;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public final g(Lax/c3/l0;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->c:Lax/c3/l0$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/c3/l0$a;->E(Lax/c3/l0;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public final i(Lax/c3/d0$c;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->e:Landroid/os/Looper;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    iget-object v1, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 13
    #@d
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    #@10
    .line 17
    if-eqz v0, :cond_0

    .line 18
    #@12
    .line 19
    invoke-virtual {p0}, Lax/c3/a;->w()V

    .line 20
    .line 21
    #@15
    .line 22
    :cond_0
    return-void
.end method

.method public final j(Landroid/os/Handler;Lax/v2/k;)V
    .locals 1

    #@0
    .line 1
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/c3/a;->d:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p1, p2}, Lax/v2/k$a;->g(Landroid/os/Handler;Lax/v2/k;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public k()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public final l(Lax/c3/d0$c;Lax/o2/y;Lax/t2/a1;)V
    .locals 2

    #@0
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    iget-object v1, p0, Lax/c3/a;->e:Landroid/os/Looper;

    .line 6
    #@6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    #@8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    const/4 v1, 0x0

    #@c
    .line 13
    goto :goto_1

    #@d
    .line 14
    :cond_1
    :goto_0
    const/4 v1, 0x1

    #@e
    .line 15
    :goto_1
    invoke-static {v1}, Lax/m2/a;->a(Z)V

    .line 16
    .line 17
    #@11
    .line 18
    iput-object p3, p0, Lax/c3/a;->g:Lax/t2/a1;

    .line 19
    #@13
    .line 20
    iget-object p3, p0, Lax/c3/a;->f:Lax/j2/i0;

    .line 21
    #@15
    .line 22
    iget-object v1, p0, Lax/c3/a;->a:Ljava/util/ArrayList;

    .line 23
    #@17
    .line 24
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object v1, p0, Lax/c3/a;->e:Landroid/os/Looper;

    .line 28
    #@1c
    .line 29
    if-nez v1, :cond_2

    .line 30
    #@1e
    .line 31
    iput-object v0, p0, Lax/c3/a;->e:Landroid/os/Looper;

    .line 32
    #@20
    .line 33
    iget-object p3, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 34
    #@22
    .line 35
    invoke-virtual {p3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    #@25
    .line 38
    invoke-virtual {p0, p2}, Lax/c3/a;->A(Lax/o2/y;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void

    #@29
    .line 42
    :cond_2
    if-eqz p3, :cond_3

    .line 43
    #@2b
    .line 44
    invoke-virtual {p0, p1}, Lax/c3/a;->i(Lax/c3/d0$c;)V

    .line 45
    .line 46
    #@2e
    .line 47
    invoke-interface {p1, p0, p3}, Lax/c3/d0$c;->a(Lax/c3/d0;Lax/j2/i0;)V

    .line 48
    .line 49
    #@31
    .line 50
    :cond_3
    return-void
.end method

.method public final m(Lax/c3/d0$c;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->a:Ljava/util/ArrayList;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/c3/a;->a:Ljava/util/ArrayList;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v0

    #@b
    .line 12
    if-eqz v0, :cond_0

    .line 13
    #@d
    .line 14
    const/4 p1, 0x0

    #@e
    .line 15
    iput-object p1, p0, Lax/c3/a;->e:Landroid/os/Looper;

    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/c3/a;->f:Lax/j2/i0;

    .line 18
    #@12
    .line 19
    iput-object p1, p0, Lax/c3/a;->g:Lax/t2/a1;

    .line 20
    #@14
    .line 21
    iget-object p1, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 22
    #@16
    .line 23
    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {p0}, Lax/c3/a;->C()V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void

    #@1d
    .line 30
    :cond_0
    invoke-virtual {p0, p1}, Lax/c3/a;->a(Lax/c3/d0$c;)V

    .line 31
    .line 32
    #@20
    .line 33
    return-void
.end method

.method public n()Lax/j2/i0;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return-object v0
.end method

.method public q(Lax/j2/v;)V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final r(ILax/c3/d0$b;)Lax/v2/k$a;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->d:Lax/v2/k$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1, p2}, Lax/v2/k$a;->u(ILax/c3/d0$b;)Lax/v2/k$a;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    return-object p1
.end method

.method public final s(Lax/c3/d0$b;)Lax/v2/k$a;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->d:Lax/v2/k$a;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-virtual {v0, v1, p1}, Lax/v2/k$a;->u(ILax/c3/d0$b;)Lax/v2/k$a;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    return-object p1
.end method

.method public final t(ILax/c3/d0$b;)Lax/c3/l0$a;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->c:Lax/c3/l0$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1, p2}, Lax/c3/l0$a;->H(ILax/c3/d0$b;)Lax/c3/l0$a;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    return-object p1
.end method

.method public final u(Lax/c3/d0$b;)Lax/c3/l0$a;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->c:Lax/c3/l0$a;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-virtual {v0, v1, p1}, Lax/c3/l0$a;->H(ILax/c3/d0$b;)Lax/c3/l0$a;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    return-object p1
.end method

.method public v()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public w()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final x()Lax/t2/a1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->g:Lax/t2/a1;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/m2/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Lax/t2/a1;

    .line 8
    #@8
    .line 9
    return-object v0
.end method

.method public final y()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a;->b:Ljava/util/HashSet;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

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
    return v0
.end method

.method public final z(Lax/c3/d0$c;Lax/o2/y;)V
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/t2/a1;->d:Lax/t2/a1;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lax/c3/a;->l(Lax/c3/d0$c;Lax/o2/y;Lax/t2/a1;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
