# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 10 methods • 2 annotations • max 6 registers

.class final Lax/c3/a0$a;
.super Lax/c3/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final h:Ljava/lang/Object;


# instance fields
.field private final f:Ljava/lang/Object;

.field private final g:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method private constructor <init>(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/c3/w;-><init>(Lax/j2/i0;)V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/c3/a0$a;->f:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/c3/a0$a;->g:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public static synthetic s(Lax/c3/a0$a;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/c3/a0$a;->g:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static u(Lax/j2/v;)Lax/c3/a0$a;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lax/c3/a0$a;

    .line 2
    #@2
    .line 3
    new-instance v1, Lax/c3/a0$b;

    .line 4
    #@4
    .line 5
    invoke-direct {v1, p0}, Lax/c3/a0$b;-><init>(Lax/j2/v;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object p0, Lax/j2/i0$c;->q:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    sget-object v2, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    invoke-direct {v0, v1, p0, v2}, Lax/c3/a0$a;-><init>(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-object v0
.end method

.method public static v(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)Lax/c3/a0$a;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/a0$a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lax/c3/a0$a;-><init>(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b(Ljava/lang/Object;)I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/w;->e:Lax/j2/i0;

    .line 2
    #@2
    .line 3
    sget-object v1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v1, p0, Lax/c3/a0$a;->g:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    if-eqz v1, :cond_0

    .line 14
    #@e
    .line 15
    move-object p1, v1

    #@f
    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lax/j2/i0;->b(Ljava/lang/Object;)I

    .line 17
    .line 18
    #@12
    .line 19
    move-result p1

    #@13
    .line 20
    return p1
.end method

.method public g(ILax/j2/i0$b;Z)Lax/j2/i0$b;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/w;->e:Lax/j2/i0;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lax/j2/i0;->g(ILax/j2/i0$b;Z)Lax/j2/i0$b;

    .line 4
    .line 5
    #@5
    .line 6
    iget-object p1, p2, Lax/j2/i0$b;->b:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/c3/a0$a;->g:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    invoke-static {p1, v0}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p1

    #@d
    .line 14
    if-eqz p1, :cond_0

    .line 15
    #@f
    .line 16
    if-eqz p3, :cond_0

    .line 17
    #@11
    .line 18
    sget-object p1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    iput-object p1, p2, Lax/j2/i0$b;->b:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    :cond_0
    return-object p2
.end method

.method public m(I)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/w;->e:Lax/j2/i0;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/j2/i0;->m(I)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    iget-object v0, p0, Lax/c3/a0$a;->g:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-static {p1, v0}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    if-eqz v0, :cond_0

    .line 14
    #@e
    .line 15
    sget-object p1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    :cond_0
    return-object p1
.end method

.method public o(ILax/j2/i0$c;J)Lax/j2/i0$c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/w;->e:Lax/j2/i0;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lax/j2/i0;->o(ILax/j2/i0$c;J)Lax/j2/i0$c;

    .line 4
    .line 5
    #@5
    .line 6
    iget-object p1, p2, Lax/j2/i0$c;->a:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    iget-object p3, p0, Lax/c3/a0$a;->f:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    invoke-static {p1, p3}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result p1

    #@d
    .line 14
    if-eqz p1, :cond_0

    .line 15
    #@f
    .line 16
    sget-object p1, Lax/j2/i0$c;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    iput-object p1, p2, Lax/j2/i0$c;->a:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    :cond_0
    return-object p2
.end method

.method public t(Lax/j2/i0;)Lax/c3/a0$a;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lax/c3/a0$a;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/a0$a;->f:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/c3/a0$a;->g:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lax/c3/a0$a;-><init>(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    #@9
    .line 10
    return-object v0
.end method
