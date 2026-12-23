# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 15 methods • 2 annotations • max 7 registers

.class public final Lax/c3/f$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lax/c3/d0;

.field private b:J

.field private c:J

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:Z

.field private h:Z


# direct methods
.method public constructor <init>(Lax/c3/d0;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    check-cast p1, Lax/c3/d0;

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/c3/f$b;->a:Lax/c3/d0;

    .line 11
    #@b
    .line 12
    const/4 p1, 0x1

    #@c
    .line 13
    iput-boolean p1, p0, Lax/c3/f$b;->d:Z

    .line 14
    #@e
    .line 15
    const-wide/high16 v0, -0x8000000000000000L

    .line 16
    #@10
    .line 17
    iput-wide v0, p0, Lax/c3/f$b;->c:J

    .line 18
    #@12
    .line 19
    return-void
.end method

.method public static synthetic a(Lax/c3/f$b;)Lax/c3/d0;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/c3/f$b;->a:Lax/c3/d0;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lax/c3/f$b;)J
    .locals 2

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/f$b;->b:J

    .line 2
    #@2
    .line 3
    return-wide v0
.end method

.method public static synthetic c(Lax/c3/f$b;)J
    .locals 2

    #@0
    .line 1
    iget-wide v0, p0, Lax/c3/f$b;->c:J

    .line 2
    #@2
    .line 3
    return-wide v0
.end method

.method public static synthetic d(Lax/c3/f$b;)Z
    .locals 0

    #@0
    .line 1
    iget-boolean p0, p0, Lax/c3/f$b;->d:Z

    .line 2
    #@2
    .line 3
    return p0
.end method

.method public static synthetic e(Lax/c3/f$b;)Z
    .locals 0

    #@0
    .line 1
    iget-boolean p0, p0, Lax/c3/f$b;->e:Z

    .line 2
    #@2
    .line 3
    return p0
.end method

.method public static synthetic f(Lax/c3/f$b;)Z
    .locals 0

    #@0
    .line 1
    iget-boolean p0, p0, Lax/c3/f$b;->f:Z

    .line 2
    #@2
    .line 3
    return p0
.end method

.method public static synthetic g(Lax/c3/f$b;)Z
    .locals 0

    #@0
    .line 1
    iget-boolean p0, p0, Lax/c3/f$b;->g:Z

    .line 2
    #@2
    .line 3
    return p0
.end method


# virtual methods
.method public h()Lax/c3/f;
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 3
    #@3
    .line 4
    new-instance v0, Lax/c3/f;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    invoke-direct {v0, p0, v1}, Lax/c3/f;-><init>(Lax/c3/f$b;Lax/c3/f$a;)V

    .line 8
    .line 9
    #@9
    .line 10
    return-object v0
.end method

.method public i(Z)Lax/c3/f$b;
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 2
    #@2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 6
    .line 7
    #@7
    .line 8
    iput-boolean p1, p0, Lax/c3/f$b;->e:Z

    .line 9
    #@9
    .line 10
    return-object p0
.end method

.method public j(Z)Lax/c3/f$b;
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 2
    #@2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 6
    .line 7
    #@7
    .line 8
    iput-boolean p1, p0, Lax/c3/f$b;->g:Z

    .line 9
    #@9
    .line 10
    return-object p0
.end method

.method public k(Z)Lax/c3/f$b;
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 2
    #@2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 6
    .line 7
    #@7
    .line 8
    iput-boolean p1, p0, Lax/c3/f$b;->d:Z

    .line 9
    #@9
    .line 10
    return-object p0
.end method

.method public l(J)Lax/c3/f$b;
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 2
    #@2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 6
    .line 7
    #@7
    .line 8
    iput-wide p1, p0, Lax/c3/f$b;->c:J

    .line 9
    #@9
    .line 10
    return-object p0
.end method

.method public m(Z)Lax/c3/f$b;
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 2
    #@2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 6
    .line 7
    #@7
    .line 8
    iput-boolean p1, p0, Lax/c3/f$b;->f:Z

    .line 9
    #@9
    .line 10
    return-object p0
.end method

.method public n(J)Lax/c3/f$b;
    .locals 4

    #@0
    .line 1
    const-wide/16 v0, 0x0

    .line 2
    #@2
    .line 3
    const/4 v2, 0x1

    #@3
    .line 4
    cmp-long v3, p1, v0

    .line 5
    #@5
    .line 6
    if-ltz v3, :cond_0

    .line 7
    #@7
    .line 8
    const/4 v0, 0x1

    #@8
    .line 9
    goto :goto_0

    #@9
    .line 10
    :cond_0
    const/4 v0, 0x0

    #@a
    .line 11
    :goto_0
    invoke-static {v0}, Lax/m2/a;->a(Z)V

    .line 12
    .line 13
    #@d
    .line 14
    iget-boolean v0, p0, Lax/c3/f$b;->h:Z

    .line 15
    #@f
    .line 16
    xor-int/2addr v0, v2

    #@10
    .line 17
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 18
    .line 19
    #@13
    .line 20
    iput-wide p1, p0, Lax/c3/f$b;->b:J

    .line 21
    #@15
    .line 22
    return-object p0
.end method
