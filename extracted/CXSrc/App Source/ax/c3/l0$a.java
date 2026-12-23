# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 36 methods • 3 annotations • max 23 registers

.class public Lax/c3/l0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/l0$a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Lax/c3/d0$b;

.field private final c:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lax/c3/l0$a$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    #@0
    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    invoke-direct {p0, v0, v1, v2}, Lax/c3/l0$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILax/c3/d0$b;)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method private constructor <init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILax/c3/d0$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lax/c3/l0$a$a;",
            ">;I",
            "Lax/c3/d0$b;",
            ")V"
        }
    .end annotation

    #@0
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 13
    iput-object p1, p0, Lax/c3/l0$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    #@5
    .line 14
    iput p2, p0, Lax/c3/l0$a;->a:I

    #@7
    .line 15
    iput-object p3, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    #@9
    return-void
.end method

.method public static synthetic a(Lax/m2/j;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/c3/l0$a;->l(Lax/m2/j;Lax/c3/l0;)V

    #@3
    return-void
.end method

.method public static synthetic b(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;ZLax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct/range {p0 .. p5}, Lax/c3/l0$a;->p(Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;ZLax/c3/l0;)V

    #@3
    return-void
.end method

.method public static synthetic c(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;ILax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lax/c3/l0$a;->q(Lax/c3/y;Lax/c3/b0;ILax/c3/l0;)V

    #@3
    return-void
.end method

.method public static synthetic d(Lax/c3/l0$a;Lax/c3/d0$b;Lax/c3/b0;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lax/c3/l0$a;->r(Lax/c3/d0$b;Lax/c3/b0;Lax/c3/l0;)V

    #@3
    return-void
.end method

.method public static synthetic e(Lax/c3/l0$a;Lax/c3/b0;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/l0$a;->m(Lax/c3/b0;Lax/c3/l0;)V

    #@3
    return-void
.end method

.method public static synthetic f(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lax/c3/l0$a;->o(Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V

    #@3
    return-void
.end method

.method public static synthetic g(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lax/c3/l0$a;->n(Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V

    #@3
    return-void
.end method

.method private static synthetic l(Lax/m2/j;Lax/c3/l0;)V
    .locals 0

    #@0
    .line 1
    invoke-interface {p0, p1}, Lax/m2/j;->accept(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method

.method private synthetic m(Lax/c3/b0;Lax/c3/l0;)V
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/l0$a;->a:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 4
    #@4
    .line 5
    invoke-interface {p2, v0, v1, p1}, Lax/c3/l0;->b0(ILax/c3/d0$b;Lax/c3/b0;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method private synthetic n(Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/l0$a;->a:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 4
    #@4
    .line 5
    invoke-interface {p3, v0, v1, p1, p2}, Lax/c3/l0;->K(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method private synthetic o(Lax/c3/y;Lax/c3/b0;Lax/c3/l0;)V
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/l0$a;->a:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 4
    #@4
    .line 5
    invoke-interface {p3, v0, v1, p1, p2}, Lax/c3/l0;->M(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method private synthetic p(Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;ZLax/c3/l0;)V
    .locals 7

    #@0
    .line 1
    iget v1, p0, Lax/c3/l0$a;->a:I

    .line 2
    #@2
    .line 3
    iget-object v2, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 4
    #@4
    .line 5
    move-object v3, p1

    #@5
    .line 6
    move-object v4, p2

    #@6
    .line 7
    move-object v5, p3

    #@7
    .line 8
    move v6, p4

    #@8
    .line 9
    move-object v0, p5

    #@9
    .line 10
    invoke-interface/range {v0 .. v6}, Lax/c3/l0;->Z(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method

.method private synthetic q(Lax/c3/y;Lax/c3/b0;ILax/c3/l0;)V
    .locals 6

    #@0
    .line 1
    iget v1, p0, Lax/c3/l0$a;->a:I

    .line 2
    #@2
    .line 3
    iget-object v2, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 4
    #@4
    .line 5
    move-object v3, p1

    #@5
    .line 6
    move-object v4, p2

    #@6
    .line 7
    move v5, p3

    #@7
    .line 8
    move-object v0, p4

    #@8
    .line 9
    invoke-interface/range {v0 .. v5}, Lax/c3/l0;->H(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;I)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method private synthetic r(Lax/c3/d0$b;Lax/c3/b0;Lax/c3/l0;)V
    .locals 1

    #@0
    .line 1
    iget v0, p0, Lax/c3/l0$a;->a:I

    .line 2
    #@2
    .line 3
    invoke-interface {p3, v0, p1, p2}, Lax/c3/l0;->t0(ILax/c3/d0$b;Lax/c3/b0;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public A(Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V
    .locals 6

    #@0
    .line 1
    new-instance v0, Lax/c3/g0;

    .line 2
    #@2
    .line 3
    move-object v1, p0

    #@3
    .line 4
    move-object v2, p1

    #@4
    .line 5
    move-object v3, p2

    #@5
    .line 6
    move-object v4, p3

    #@6
    .line 7
    move v5, p4

    #@7
    .line 8
    invoke-direct/range {v0 .. v5}, Lax/c3/g0;-><init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->i(Lax/m2/j;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public B(Lax/c3/y;II)V
    .locals 12

    #@0
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    const/4 v3, -0x1

    #@b
    .line 12
    const/4 v4, 0x0

    #@c
    .line 13
    const/4 v5, 0x0

    #@d
    .line 14
    const/4 v6, 0x0

    #@e
    .line 15
    move-object v0, p0

    #@f
    .line 16
    move-object v1, p1

    #@10
    .line 17
    move v2, p2

    #@11
    .line 18
    move v11, p3

    #@12
    .line 19
    invoke-virtual/range {v0 .. v11}, Lax/c3/l0$a;->C(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJI)V

    .line 20
    .line 21
    #@15
    .line 22
    return-void
.end method

.method public C(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJI)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/c3/b0;

    .line 2
    #@2
    .line 3
    invoke-static/range {p7 .. p8}, Lax/m2/l0;->G1(J)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v6

    #@6
    .line 7
    invoke-static/range {p9 .. p10}, Lax/m2/l0;->G1(J)J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v8

    #@a
    .line 11
    move v1, p2

    #@b
    .line 12
    move v2, p3

    #@c
    .line 13
    move-object v3, p4

    #@d
    .line 14
    move v4, p5

    #@e
    .line 15
    move-object/from16 v5, p6

    .line 16
    #@10
    .line 17
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    #@13
    .line 20
    move/from16 p2, p11

    .line 21
    #@15
    .line 22
    invoke-virtual {p0, p1, v0, p2}, Lax/c3/l0$a;->D(Lax/c3/y;Lax/c3/b0;I)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void
.end method

.method public D(Lax/c3/y;Lax/c3/b0;I)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/e0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lax/c3/e0;-><init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;I)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->i(Lax/m2/j;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public E(Lax/c3/l0;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/l0$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_1

    .line 12
    #@c
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v1

    #@10
    .line 17
    check-cast v1, Lax/c3/l0$a$a;

    .line 18
    #@12
    .line 19
    iget-object v2, v1, Lax/c3/l0$a$a;->b:Lax/c3/l0;

    .line 20
    #@14
    .line 21
    if-ne v2, p1, :cond_0

    .line 22
    #@16
    .line 23
    iget-object v2, p0, Lax/c3/l0$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 24
    #@18
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_1
    return-void
.end method

.method public F(IJJ)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/c3/b0;

    .line 2
    #@2
    .line 3
    invoke-static {p2, p3}, Lax/m2/l0;->G1(J)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v6

    #@6
    .line 7
    invoke-static {p4, p5}, Lax/m2/l0;->G1(J)J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v8

    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    const/4 v3, 0x0

    #@c
    .line 13
    const/4 v4, 0x3

    #@d
    .line 14
    const/4 v5, 0x0

    #@e
    .line 15
    move v2, p1

    #@f
    .line 16
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->G(Lax/c3/b0;)V

    .line 20
    .line 21
    #@15
    .line 22
    return-void
.end method

.method public G(Lax/c3/b0;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Lax/c3/d0$b;

    .line 8
    #@8
    .line 9
    new-instance v1, Lax/c3/j0;

    .line 10
    #@a
    .line 11
    invoke-direct {v1, p0, v0, p1}, Lax/c3/j0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p0, v1}, Lax/c3/l0$a;->i(Lax/m2/j;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void
.end method

.method public H(ILax/c3/d0$b;)Lax/c3/l0$a;
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/c3/l0$a;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/l0$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1, p1, p2}, Lax/c3/l0$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILax/c3/d0$b;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method public h(Landroid/os/Handler;Lax/c3/l0;)V
    .locals 2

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
    iget-object v0, p0, Lax/c3/l0$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    #@8
    .line 9
    new-instance v1, Lax/c3/l0$a$a;

    .line 10
    #@a
    .line 11
    invoke-direct {v1, p1, p2}, Lax/c3/l0$a$a;-><init>(Landroid/os/Handler;Lax/c3/l0;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    #@10
    .line 17
    return-void
.end method

.method public i(Lax/m2/j;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/m2/j<",
            "Lax/c3/l0;",
            ">;)V"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/l0$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_0

    .line 12
    #@c
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v1

    #@10
    .line 17
    check-cast v1, Lax/c3/l0$a$a;

    .line 18
    #@12
    .line 19
    iget-object v2, v1, Lax/c3/l0$a$a;->b:Lax/c3/l0;

    .line 20
    #@14
    .line 21
    iget-object v1, v1, Lax/c3/l0$a$a;->a:Landroid/os/Handler;

    .line 22
    #@16
    .line 23
    new-instance v3, Lax/c3/k0;

    .line 24
    #@18
    .line 25
    invoke-direct {v3, p1, v2}, Lax/c3/k0;-><init>(Lax/m2/j;Lax/c3/l0;)V

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-static {v1, v3}, Lax/m2/l0;->l1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_0
    return-void
.end method

.method public j(ILax/j2/s;ILjava/lang/Object;J)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/c3/b0;

    .line 2
    #@2
    .line 3
    invoke-static/range {p5 .. p6}, Lax/m2/l0;->G1(J)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v6

    #@6
    .line 7
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    #@b
    .line 12
    const/4 v1, 0x1

    #@c
    .line 13
    move v2, p1

    #@d
    .line 14
    move-object v3, p2

    #@e
    .line 15
    move v4, p3

    #@f
    .line 16
    move-object v5, p4

    #@10
    .line 17
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->k(Lax/c3/b0;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void
.end method

.method public k(Lax/c3/b0;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/i0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0, p1}, Lax/c3/i0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->i(Lax/m2/j;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public s(Lax/c3/y;I)V
    .locals 11

    #@0
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    const/4 v3, -0x1

    #@b
    .line 12
    const/4 v4, 0x0

    #@c
    .line 13
    const/4 v5, 0x0

    #@d
    .line 14
    const/4 v6, 0x0

    #@e
    .line 15
    move-object v0, p0

    #@f
    .line 16
    move-object v1, p1

    #@10
    .line 17
    move v2, p2

    #@11
    .line 18
    invoke-virtual/range {v0 .. v10}, Lax/c3/l0$a;->t(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void
.end method

.method public t(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJ)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/c3/b0;

    .line 2
    #@2
    .line 3
    invoke-static/range {p7 .. p8}, Lax/m2/l0;->G1(J)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v6

    #@6
    .line 7
    invoke-static/range {p9 .. p10}, Lax/m2/l0;->G1(J)J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v8

    #@a
    .line 11
    move v1, p2

    #@b
    .line 12
    move v2, p3

    #@c
    .line 13
    move-object v3, p4

    #@d
    .line 14
    move v4, p5

    #@e
    .line 15
    move-object/from16 v5, p6

    .line 16
    #@10
    .line 17
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {p0, p1, v0}, Lax/c3/l0$a;->u(Lax/c3/y;Lax/c3/b0;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void
.end method

.method public u(Lax/c3/y;Lax/c3/b0;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/h0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lax/c3/h0;-><init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->i(Lax/m2/j;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public v(Lax/c3/y;I)V
    .locals 11

    #@0
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    const/4 v3, -0x1

    #@b
    .line 12
    const/4 v4, 0x0

    #@c
    .line 13
    const/4 v5, 0x0

    #@d
    .line 14
    const/4 v6, 0x0

    #@e
    .line 15
    move-object v0, p0

    #@f
    .line 16
    move-object v1, p1

    #@10
    .line 17
    move v2, p2

    #@11
    .line 18
    invoke-virtual/range {v0 .. v10}, Lax/c3/l0$a;->w(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void
.end method

.method public w(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJ)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/c3/b0;

    .line 2
    #@2
    .line 3
    invoke-static/range {p7 .. p8}, Lax/m2/l0;->G1(J)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v6

    #@6
    .line 7
    invoke-static/range {p9 .. p10}, Lax/m2/l0;->G1(J)J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v8

    #@a
    .line 11
    move v1, p2

    #@b
    .line 12
    move v2, p3

    #@c
    .line 13
    move-object v3, p4

    #@d
    .line 14
    move v4, p5

    #@e
    .line 15
    move-object/from16 v5, p6

    .line 16
    #@10
    .line 17
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {p0, p1, v0}, Lax/c3/l0$a;->x(Lax/c3/y;Lax/c3/b0;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-void
.end method

.method public x(Lax/c3/y;Lax/c3/b0;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/f0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lax/c3/f0;-><init>(Lax/c3/l0$a;Lax/c3/y;Lax/c3/b0;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0, v0}, Lax/c3/l0$a;->i(Lax/m2/j;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public y(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJLjava/io/IOException;Z)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/c3/b0;

    .line 2
    #@2
    .line 3
    invoke-static/range {p7 .. p8}, Lax/m2/l0;->G1(J)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v6

    #@6
    .line 7
    invoke-static/range {p9 .. p10}, Lax/m2/l0;->G1(J)J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v8

    #@a
    .line 11
    move v1, p2

    #@b
    .line 12
    move v2, p3

    #@c
    .line 13
    move-object v3, p4

    #@d
    .line 14
    move v4, p5

    #@e
    .line 15
    move-object/from16 v5, p6

    .line 16
    #@10
    .line 17
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    #@13
    .line 20
    move-object/from16 p2, p11

    .line 21
    #@15
    .line 22
    move/from16 p3, p12

    .line 23
    #@17
    .line 24
    invoke-virtual {p0, p1, v0, p2, p3}, Lax/c3/l0$a;->A(Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void
.end method

.method public z(Lax/c3/y;ILjava/io/IOException;Z)V
    .locals 13

    #@0
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    const/4 v3, -0x1

    #@b
    .line 12
    const/4 v4, 0x0

    #@c
    .line 13
    const/4 v5, 0x0

    #@d
    .line 14
    const/4 v6, 0x0

    #@e
    .line 15
    move-object v0, p0

    #@f
    .line 16
    move-object v1, p1

    #@10
    .line 17
    move v2, p2

    #@11
    .line 18
    move-object/from16 v11, p3

    .line 19
    #@13
    .line 20
    move/from16 v12, p4

    .line 21
    #@15
    .line 22
    invoke-virtual/range {v0 .. v12}, Lax/c3/l0$a;->y(Lax/c3/y;IILax/j2/s;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void
.end method
