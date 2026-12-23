# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 14 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/ak/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/k3/r;


# direct methods
.method public static bridge synthetic c()Landroid/graphics/Bitmap$Config;
    .locals 1

    #@0
    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    #@2
    return-object v0
.end method

.method public static d(Ljava/lang/String;)Lax/jm/b;
    .locals 1

    #@0
    .line 1
    invoke-static {}, Lax/jm/c;->h()Lax/jm/b;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Lax/jm/b;->f()Lax/jm/b;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    invoke-virtual {v0, p0}, Lax/jm/b;->c(Ljava/lang/String;)Lax/jm/b;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    return-object p0
.end method

.method public static synthetic e(Ljava/lang/CharSequence;)Lj$/util/stream/IntStream;
    .locals 0

    #@0
    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->chars()Ljava/util/stream/IntStream;

    #@3
    move-result-object p0

    #@4
    invoke-static {p0}, Lj$/util/stream/IntStream$VivifiedWrapper;->convert(Ljava/util/stream/IntStream;)Lj$/util/stream/IntStream;

    #@7
    move-result-object p0

    #@8
    return-object p0
.end method

.method public static synthetic f(Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    #@2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@5
    move-result-object p0

    #@6
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@9
    throw v0
.end method

.method public static synthetic i(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/RuntimeException;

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
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    #@11
    throw v0
.end method

.method public static synthetic j(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic k(Ljava/lang/StringBuilder;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@3
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@6
    move-result-object p0

    #@7
    new-instance p1, Ljava/lang/IllegalStateException;

    #@9
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@c
    throw p1
.end method

.method public static synthetic l(Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    #@5
    throw v0
.end method

.method public static synthetic m(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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

.method public static synthetic n(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@b
    move-result-object p0

    #@c
    new-instance p1, Lax/xs/j;

    #@e
    invoke-direct {p1, p0}, Lax/xs/j;-><init>(Ljava/lang/String;)V

    #@11
    throw p1
.end method


# virtual methods
.method public a(Lax/h4/q$a;)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public b(I)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public g(Z)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public h(Landroid/net/Uri;Ljava/util/Map;)[Lax/k3/n;
    .locals 0

    #@0
    .line 1
    invoke-static {}, Lax/d4/d;->e()[Lax/k3/n;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method
