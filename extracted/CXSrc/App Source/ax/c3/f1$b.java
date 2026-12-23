# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 8 methods • 2 annotations • max 11 registers

.class final Lax/c3/f1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/b1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/f1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Z

.field final synthetic c:Lax/c3/f1;


# direct methods
.method private constructor <init>(Lax/c3/f1;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public synthetic constructor <init>(Lax/c3/f1;Lax/c3/f1$a;)V
    .locals 0

    #@0
    .line 7
    invoke-direct {p0, p1}, Lax/c3/f1$b;-><init>(Lax/c3/f1;)V

    #@3
    return-void
.end method

.method private d()V
    .locals 8

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f1$b;->b:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 6
    #@6
    .line 7
    invoke-static {v0}, Lax/c3/f1;->g(Lax/c3/f1;)Lax/c3/l0$a;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    iget-object v0, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 12
    #@c
    .line 13
    iget-object v0, v0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 14
    #@e
    .line 15
    iget-object v0, v0, Lax/j2/s;->o:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-static {v0}, Lax/j2/z;->k(Ljava/lang/String;)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    iget-object v0, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 22
    #@16
    .line 23
    iget-object v3, v0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 24
    #@18
    .line 25
    const/4 v5, 0x0

    #@19
    .line 26
    const-wide/16 v6, 0x0

    .line 27
    #@1b
    .line 28
    const/4 v4, 0x0

    #@1c
    .line 29
    invoke-virtual/range {v1 .. v7}, Lax/c3/l0$a;->j(ILax/j2/s;ILjava/lang/Object;J)V

    .line 30
    .line 31
    #@1f
    .line 32
    const/4 v0, 0x1

    #@20
    .line 33
    iput-boolean v0, p0, Lax/c3/f1$b;->b:Z

    .line 34
    #@22
    .line 35
    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 2
    #@2
    .line 3
    iget-boolean v1, v0, Lax/c3/f1;->t0:Z

    .line 4
    #@4
    .line 5
    if-nez v1, :cond_0

    .line 6
    #@6
    .line 7
    iget-object v0, v0, Lax/c3/f1;->r0:Lax/g3/m;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Lax/g3/m;->j()V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public b(J)I
    .locals 3

    #@0
    .line 1
    invoke-direct {p0}, Lax/c3/f1$b;->d()V

    .line 2
    .line 3
    #@3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    #@5
    .line 6
    cmp-long v2, p1, v0

    .line 7
    #@7
    .line 8
    if-lez v2, :cond_0

    .line 9
    #@9
    .line 10
    iget p1, p0, Lax/c3/f1$b;->a:I

    .line 11
    #@b
    .line 12
    const/4 p2, 0x2

    #@c
    .line 13
    if-eq p1, p2, :cond_0

    .line 14
    #@e
    .line 15
    iput p2, p0, Lax/c3/f1$b;->a:I

    .line 16
    #@10
    .line 17
    const/4 p1, 0x1

    #@11
    .line 18
    return p1

    #@12
    .line 19
    :cond_0
    const/4 p1, 0x0

    #@13
    .line 20
    return p1
.end method

.method public c(Lax/s2/p;Lax/p2/g;I)I
    .locals 7

    #@0
    .line 1
    invoke-direct {p0}, Lax/c3/f1$b;->d()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 5
    #@5
    .line 6
    iget-boolean v1, v0, Lax/c3/f1;->u0:Z

    .line 7
    #@7
    .line 8
    const/4 v2, 0x2

    #@8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v3, v0, Lax/c3/f1;->v0:[B

    .line 12
    #@c
    .line 13
    if-nez v3, :cond_0

    .line 14
    #@e
    .line 15
    iput v2, p0, Lax/c3/f1$b;->a:I

    .line 16
    #@10
    .line 17
    :cond_0
    iget v3, p0, Lax/c3/f1$b;->a:I

    .line 18
    #@12
    .line 19
    const/4 v4, -0x4

    #@13
    .line 20
    if-ne v3, v2, :cond_1

    .line 21
    #@15
    .line 22
    const/4 p1, 0x4

    #@16
    .line 23
    invoke-virtual {p2, p1}, Lax/p2/a;->i(I)V

    .line 24
    .line 25
    #@19
    .line 26
    return v4

    #@1a
    .line 27
    :cond_1
    and-int/lit8 v5, p3, 0x2

    .line 28
    #@1c
    .line 29
    const/4 v6, 0x1

    #@1d
    .line 30
    if-nez v5, :cond_6

    .line 31
    #@1f
    .line 32
    if-nez v3, :cond_2

    .line 33
    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_2
    if-nez v1, :cond_3

    .line 36
    #@24
    .line 37
    const/4 p1, -0x3

    #@25
    .line 38
    return p1

    #@26
    .line 39
    :cond_3
    iget-object p1, v0, Lax/c3/f1;->v0:[B

    .line 40
    #@28
    .line 41
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {p2, v6}, Lax/p2/a;->i(I)V

    .line 45
    .line 46
    #@2e
    .line 47
    const-wide/16 v0, 0x0

    .line 48
    #@30
    .line 49
    iput-wide v0, p2, Lax/p2/g;->o0:J

    .line 50
    #@32
    .line 51
    and-int/lit8 p1, p3, 0x4

    .line 52
    #@34
    .line 53
    if-nez p1, :cond_4

    .line 54
    #@36
    .line 55
    iget-object p1, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 56
    #@38
    .line 57
    iget p1, p1, Lax/c3/f1;->w0:I

    .line 58
    #@3a
    .line 59
    invoke-virtual {p2, p1}, Lax/p2/g;->u(I)V

    .line 60
    .line 61
    #@3d
    .line 62
    iget-object p1, p2, Lax/p2/g;->Z:Ljava/nio/ByteBuffer;

    .line 63
    #@3f
    .line 64
    iget-object p2, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 65
    #@41
    .line 66
    iget-object v0, p2, Lax/c3/f1;->v0:[B

    .line 67
    #@43
    .line 68
    const/4 v1, 0x0

    #@44
    .line 69
    iget p2, p2, Lax/c3/f1;->w0:I

    .line 70
    #@46
    .line 71
    invoke-virtual {p1, v0, v1, p2}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 72
    .line 73
    #@49
    .line 74
    :cond_4
    and-int/lit8 p1, p3, 0x1

    .line 75
    #@4b
    .line 76
    if-nez p1, :cond_5

    .line 77
    #@4d
    .line 78
    iput v2, p0, Lax/c3/f1$b;->a:I

    .line 79
    #@4f
    .line 80
    :cond_5
    return v4

    #@50
    .line 81
    :cond_6
    :goto_0
    iget-object p2, v0, Lax/c3/f1;->s0:Lax/j2/s;

    .line 82
    #@52
    .line 83
    iput-object p2, p1, Lax/s2/p;->b:Lax/j2/s;

    .line 84
    #@54
    .line 85
    iput v6, p0, Lax/c3/f1$b;->a:I

    .line 86
    #@56
    .line 87
    const/4 p1, -0x5

    #@57
    .line 88
    return p1
.end method

.method public e()V
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/f1$b;->a:I

    .line 2
    #@2
    .line 3
    const/4 v1, 0x2

    #@3
    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v0, 0x1

    #@6
    .line 7
    iput v0, p0, Lax/c3/f1$b;->a:I

    .line 8
    #@8
    .line 9
    :cond_0
    return-void
.end method

.method public isReady()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f1$b;->c:Lax/c3/f1;

    .line 2
    #@2
    .line 3
    iget-boolean v0, v0, Lax/c3/f1;->u0:Z

    .line 4
    #@4
    .line 5
    return v0
.end method
