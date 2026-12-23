# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 15 methods • 2 annotations • max 20 registers

.class final Lax/c3/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/l0;
.implements Lax/v2/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field private X:Lax/c3/l0$a;

.field private Y:Lax/v2/k$a;

.field final synthetic Z:Lax/c3/h;

.field private final q:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/c3/h;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const/4 v0, 0x0

    #@6
    .line 7
    invoke-virtual {p1, v0}, Lax/c3/a;->u(Lax/c3/d0$b;)Lax/c3/l0$a;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    iput-object v1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 12
    #@c
    .line 13
    invoke-virtual {p1, v0}, Lax/c3/a;->s(Lax/c3/d0$b;)Lax/v2/k$a;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p1

    #@10
    .line 17
    iput-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 18
    #@12
    .line 19
    iput-object p2, p0, Lax/c3/h$a;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    return-void
.end method

.method private a(ILax/c3/d0$b;)Z
    .locals 2

    #@0
    .line 1
    if-eqz p2, :cond_0

    .line 2
    #@2
    .line 3
    iget-object v0, p0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/c3/h$a;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0, v1, p2}, Lax/c3/h;->E(Ljava/lang/Object;Lax/c3/d0$b;)Lax/c3/d0$b;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p2

    #@a
    .line 11
    if-nez p2, :cond_1

    .line 12
    #@c
    .line 13
    const/4 p1, 0x0

    #@d
    .line 14
    return p1

    #@e
    .line 15
    :cond_0
    const/4 p2, 0x0

    #@f
    .line 16
    :cond_1
    iget-object v0, p0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 17
    #@11
    .line 18
    iget-object v1, p0, Lax/c3/h$a;->q:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1, p1}, Lax/c3/h;->G(Ljava/lang/Object;I)I

    .line 21
    .line 22
    #@16
    .line 23
    move-result p1

    #@17
    .line 24
    iget-object v0, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 25
    #@19
    .line 26
    iget v1, v0, Lax/c3/l0$a;->a:I

    .line 27
    #@1b
    .line 28
    if-ne v1, p1, :cond_2

    .line 29
    #@1d
    .line 30
    iget-object v0, v0, Lax/c3/l0$a;->b:Lax/c3/d0$b;

    .line 31
    #@1f
    .line 32
    invoke-static {v0, p2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v0

    #@23
    .line 36
    if-nez v0, :cond_3

    .line 37
    #@25
    .line 38
    :cond_2
    iget-object v0, p0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 39
    #@27
    .line 40
    invoke-virtual {v0, p1, p2}, Lax/c3/a;->t(ILax/c3/d0$b;)Lax/c3/l0$a;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v0

    #@2b
    .line 44
    iput-object v0, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 45
    #@2d
    .line 46
    :cond_3
    iget-object v0, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 47
    #@2f
    .line 48
    iget v1, v0, Lax/v2/k$a;->a:I

    .line 49
    #@31
    .line 50
    if-ne v1, p1, :cond_4

    .line 51
    #@33
    .line 52
    iget-object v0, v0, Lax/v2/k$a;->b:Lax/c3/d0$b;

    .line 53
    #@35
    .line 54
    invoke-static {v0, p2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v0

    #@39
    .line 58
    if-nez v0, :cond_5

    .line 59
    #@3b
    .line 60
    :cond_4
    iget-object v0, p0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v0, p1, p2}, Lax/c3/a;->r(ILax/c3/d0$b;)Lax/v2/k$a;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object p1

    #@41
    .line 66
    iput-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 67
    #@43
    .line 68
    :cond_5
    const/4 p1, 0x1

    #@44
    .line 69
    return p1
.end method

.method private b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v2, p2

    .line 6
    #@6
    .line 7
    iget-object v3, v0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 8
    #@8
    .line 9
    iget-object v4, v0, Lax/c3/h$a;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    iget-wide v5, v1, Lax/c3/b0;->f:J

    .line 12
    #@c
    .line 13
    invoke-virtual {v3, v4, v5, v6, v2}, Lax/c3/h;->F(Ljava/lang/Object;JLax/c3/d0$b;)J

    .line 14
    .line 15
    #@f
    .line 16
    move-result-wide v13

    #@10
    .line 17
    iget-object v3, v0, Lax/c3/h$a;->Z:Lax/c3/h;

    .line 18
    #@12
    .line 19
    iget-object v4, v0, Lax/c3/h$a;->q:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    iget-wide v5, v1, Lax/c3/b0;->g:J

    .line 22
    #@16
    .line 23
    invoke-virtual {v3, v4, v5, v6, v2}, Lax/c3/h;->F(Ljava/lang/Object;JLax/c3/d0$b;)J

    .line 24
    .line 25
    #@19
    .line 26
    move-result-wide v15

    #@1a
    .line 27
    iget-wide v2, v1, Lax/c3/b0;->f:J

    .line 28
    #@1c
    .line 29
    cmp-long v4, v13, v2

    .line 30
    #@1e
    .line 31
    if-nez v4, :cond_0

    .line 32
    #@20
    .line 33
    iget-wide v2, v1, Lax/c3/b0;->g:J

    .line 34
    #@22
    .line 35
    cmp-long v4, v15, v2

    .line 36
    #@24
    .line 37
    if-nez v4, :cond_0

    .line 38
    #@26
    .line 39
    return-object v1

    #@27
    .line 40
    :cond_0
    new-instance v7, Lax/c3/b0;

    .line 41
    #@29
    .line 42
    iget v8, v1, Lax/c3/b0;->a:I

    .line 43
    #@2b
    .line 44
    iget v9, v1, Lax/c3/b0;->b:I

    .line 45
    #@2d
    .line 46
    iget-object v10, v1, Lax/c3/b0;->c:Lax/j2/s;

    .line 47
    #@2f
    .line 48
    iget v11, v1, Lax/c3/b0;->d:I

    .line 49
    #@31
    .line 50
    iget-object v12, v1, Lax/c3/b0;->e:Ljava/lang/Object;

    .line 51
    #@33
    .line 52
    invoke-direct/range {v7 .. v16}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 53
    .line 54
    #@36
    .line 55
    return-object v7
.end method


# virtual methods
.method public H(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;I)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-direct {p0, p4, p2}, Lax/c3/h$a;->b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    invoke-virtual {p1, p3, p2, p5}, Lax/c3/l0$a;->D(Lax/c3/y;Lax/c3/b0;I)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    return-void
.end method

.method public K(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-direct {p0, p4, p2}, Lax/c3/h$a;->b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    invoke-virtual {p1, p3, p2}, Lax/c3/l0$a;->u(Lax/c3/y;Lax/c3/b0;)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    return-void
.end method

.method public M(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-direct {p0, p4, p2}, Lax/c3/h$a;->b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    invoke-virtual {p1, p3, p2}, Lax/c3/l0$a;->x(Lax/c3/y;Lax/c3/b0;)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    return-void
.end method

.method public V(ILax/c3/d0$b;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Lax/v2/k$a;->h()V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public Z(ILax/c3/d0$b;Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-direct {p0, p4, p2}, Lax/c3/h$a;->b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    invoke-virtual {p1, p3, p2, p5, p6}, Lax/c3/l0$a;->A(Lax/c3/y;Lax/c3/b0;Ljava/io/IOException;Z)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    return-void
.end method

.method public b0(ILax/c3/d0$b;Lax/c3/b0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-direct {p0, p3, p2}, Lax/c3/h$a;->b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    invoke-virtual {p1, p2}, Lax/c3/l0$a;->k(Lax/c3/b0;)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    return-void
.end method

.method public g0(ILax/c3/d0$b;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Lax/v2/k$a;->j()V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public k0(ILax/c3/d0$b;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Lax/v2/k$a;->i()V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public n0(ILax/c3/d0$b;Ljava/lang/Exception;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1, p3}, Lax/v2/k$a;->l(Ljava/lang/Exception;)V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public q0(ILax/c3/d0$b;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Lax/v2/k$a;->m()V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public r0(ILax/c3/d0$b;I)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->Y:Lax/v2/k$a;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1, p3}, Lax/v2/k$a;->k(I)V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public t0(ILax/c3/d0$b;Lax/c3/b0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1, p2}, Lax/c3/h$a;->a(ILax/c3/d0$b;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, p0, Lax/c3/h$a;->X:Lax/c3/l0$a;

    .line 8
    #@8
    .line 9
    invoke-direct {p0, p3, p2}, Lax/c3/h$a;->b(Lax/c3/b0;Lax/c3/d0$b;)Lax/c3/b0;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p2

    #@c
    .line 13
    invoke-virtual {p1, p2}, Lax/c3/l0$a;->G(Lax/c3/b0;)V

    .line 14
    .line 15
    #@f
    .line 16
    :cond_0
    return-void
.end method
