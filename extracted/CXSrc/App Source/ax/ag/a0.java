# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 16 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/ag/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/ag/f;


# direct methods
.method public static bridge synthetic a(Ljava/lang/Object;)Landroid/app/usage/StorageStatsManager;
    .locals 0

    #@0
    .line 1
    check-cast p0, Landroid/app/usage/StorageStatsManager;

    #@2
    return-object p0
.end method

.method public static b(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p0

    #@a
    .line 11
    return-object p0
.end method

.method public static c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p0

    #@d
    .line 14
    return-object p0
.end method

.method public static synthetic e(Ljava/lang/CharSequence;)Lj$/util/stream/IntStream;
    .locals 0

    #@0
    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->codePoints()Ljava/util/stream/IntStream;

    #@3
    move-result-object p0

    #@4
    invoke-static {p0}, Lj$/util/stream/IntStream$VivifiedWrapper;->convert(Ljava/util/stream/IntStream;)Lj$/util/stream/IntStream;

    #@7
    move-result-object p0

    #@8
    return-object p0
.end method

.method public static synthetic f()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    #@2
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    #@5
    throw v0
.end method

.method public static g(IILjava/lang/String;Ljava/lang/StringBuilder;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/hp/d;->c(II)Ljava/lang/String;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public static synthetic h(Lax/pa/j;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/pa/i;

    #@2
    invoke-direct {v0, p0, p1}, Lax/pa/i;-><init>(Lax/pa/j;Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic i(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    const/16 p0, 0x22

    #@a
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    #@d
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@10
    move-result-object p0

    #@11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@13
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@16
    move-result-object p0

    #@17
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@1a
    throw p1
.end method

.method public static synthetic j(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/er/a;

    #@2
    invoke-direct {v0, p0}, Lax/er/a;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic k(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/ag/p;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    invoke-direct {v1, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@d
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@10
    move-result-object p0

    #@11
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    #@14
    throw v0
.end method

.method public static synthetic l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@b
    move-result-object p0

    #@c
    new-instance p1, Lax/xs/z;

    #@e
    invoke-direct {p1, p0, p2}, Lax/xs/z;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    #@11
    throw p1
.end method

.method public static m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method

.method public static n(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    invoke-interface {p0, p4, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public static synthetic o(Ljava/lang/Object;Ljava/lang/String;)V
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
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@e
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@11
    throw p1
.end method

.method public static synthetic p(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@e
    move-result-object p0

    #@f
    new-instance p1, Ljava/io/IOException;

    #@11
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    #@14
    throw p1
.end method


# virtual methods
.method public d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lcom/google/firebase/datatransport/TransportRegistrar;->a(Lax/ag/b0;)Lax/kb/i;

    #@3
    move-result-object p1

    #@4
    return-object p1
.end method
