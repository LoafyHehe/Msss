# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 19 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bg/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/ag/f;
.implements Lax/y3/g$a;
.implements Lax/k3/r;


# instance fields
.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bg/u;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static c(FFFF)F
    .locals 0

    #@0
    .line 1
    sub-float/2addr p0, p1

    #@1
    mul-float p0, p0, p2

    #@3
    add-float/2addr p0, p3

    #@4
    return p0
.end method

.method public static e(Ljava/lang/String;Lax/pa/g;)Lax/r9/c;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p1, p0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p0

    #@7
    .line 8
    invoke-static {p0}, Lax/r9/d;->d(Lax/r9/c;)Lax/r9/c;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0

    #@b
    .line 12
    return-object p0
.end method

.method public static f(Lax/rh/l;Ljava/lang/String;Lax/vk/f;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/rh/l;->s(Ljava/lang/String;)Lax/rh/i;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    invoke-virtual {p0}, Lax/rh/i;->toString()Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p0

    #@8
    .line 9
    invoke-interface {p2, p0, p3}, Lax/vk/f;->b(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    return-object p0
.end method

.method public static j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p0

    #@f
    .line 16
    return-object p0
.end method

.method public static synthetic k()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    #@2
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    #@5
    throw v0
.end method

.method public static synthetic l(II)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    const-string v1, "DEF length "

    #@4
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@a
    const-string p0, " object truncated by "

    #@c
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@f
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@12
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@15
    move-result-object p0

    #@16
    new-instance p1, Ljava/io/EOFException;

    #@18
    invoke-direct {p1, p0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    #@1b
    throw p1
.end method

.method public static synthetic m(IILjava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@e
    move-result-object p0

    #@f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@11
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@14
    move-result-object p0

    #@15
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@18
    throw p1
.end method

.method public static synthetic n(ILjava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@b
    move-result-object p0

    #@c
    new-instance p1, Ljava/lang/IllegalStateException;

    #@e
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@11
    move-result-object p0

    #@12
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@15
    throw p1
.end method

.method public static synthetic o(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@d
    move-result-object p0

    #@e
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@11
    throw v0
.end method

.method public static synthetic p(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/RuntimeException;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic q()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/util/NoSuchElementException;

    #@2
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    #@5
    throw v0
.end method

.method public static r(Lax/v2/j;Lax/v2/j;)V
    .locals 1

    #@0
    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    #@2
    .line 3
    goto :goto_0

    #@3
    .line 4
    :cond_0
    const/4 v0, 0x0

    #@4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    #@6
    .line 7
    invoke-interface {p1, v0}, Lax/v2/j;->c(Lax/v2/k$a;)V

    .line 8
    .line 9
    #@9
    .line 10
    :cond_1
    if-eqz p0, :cond_2

    .line 11
    #@b
    .line 12
    invoke-interface {p0, v0}, Lax/v2/j;->e(Lax/v2/k$a;)V

    .line 13
    .line 14
    #@e
    .line 15
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public a(Lax/h4/q$a;)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    iget-byte p1, p0, Lax/bg/u;->q:B

    #@2
    return-object p0
.end method

.method public b(I)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    iget-byte p1, p0, Lax/bg/u;->q:B

    #@2
    return-object p0
.end method

.method public d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    sget-object p1, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->a:Lax/ag/t;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/ag/t;->get()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    check-cast p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 8
    #@8
    .line 9
    return-object p1
.end method

.method public g(Z)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    iget-byte p1, p0, Lax/bg/u;->q:B

    #@2
    return-object p0
.end method

.method public h(Landroid/net/Uri;Ljava/util/Map;)[Lax/k3/n;
    .locals 0

    #@0
    .line 1
    iget-byte p1, p0, Lax/bg/u;->q:B

    .line 2
    #@2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    invoke-static {}, Lax/q3/b;->e()[Lax/k3/n;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    return-object p1

    #@a
    .line 11
    :pswitch_0
    invoke-static {}, Lax/p3/b;->e()[Lax/k3/n;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object p1

    #@e
    .line 15
    return-object p1

    #@f
    .line 16
    nop

    #@10
    .line 17
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public i(IIIII)Z
    .locals 0

    #@0
    .line 1
    invoke-static {p1, p2, p3, p4, p5}, Lax/d4/d;->f(IIIII)Z

    #@3
    move-result p1

    #@4
    return p1
.end method
