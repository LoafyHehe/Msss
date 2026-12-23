# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 14 methods • 3 annotations • max 8 registers

.class public final Lax/a0/a$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Collection;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Collection<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final synthetic q:Lax/a0/a;


# direct methods
.method public constructor <init>(Lax/a0/a;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    #@0
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    #@2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    throw p1
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TV;>;)Z"
        }
    .end annotation

    #@0
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    #@2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    throw p1
.end method

.method public final clear()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/a0/s;->clear()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/a0/s;->a(Ljava/lang/Object;)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    if-ltz p1, :cond_0

    .line 8
    #@8
    .line 9
    const/4 p1, 0x1

    #@9
    .line 10
    return p1

    #@a
    .line 11
    :cond_0
    const/4 p1, 0x0

    #@b
    .line 12
    return p1
.end method

.method public final containsAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    #@0
    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    #@a
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    invoke-virtual {p0, v0}, Lax/a0/a$e;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    if-nez v0, :cond_0

    .line 20
    #@14
    .line 21
    const/4 p1, 0x0

    #@15
    .line 22
    return p1

    #@16
    .line 23
    :cond_1
    const/4 p1, 0x1

    #@17
    .line 24
    return p1
.end method

.method public final isEmpty()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/a0/s;->isEmpty()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TV;>;"
        }
    .end annotation

    #@0
    .line 1
    new-instance v0, Lax/a0/a$f;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Lax/a0/a$f;-><init>(Lax/a0/a;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Lax/a0/s;->a(Ljava/lang/Object;)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    if-ltz p1, :cond_0

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p1}, Lax/a0/s;->i(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    const/4 p1, 0x1

    #@c
    .line 13
    return p1

    #@d
    .line 14
    :cond_0
    const/4 p1, 0x0

    #@e
    .line 15
    return p1
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    iget v1, v0, Lax/a0/s;->Y:I

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    const/4 v3, 0x0

    #@6
    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v2}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v4

    #@c
    .line 13
    invoke-interface {p1, v4}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v4

    #@10
    .line 17
    const/4 v5, 0x1

    #@11
    .line 18
    if-eqz v4, :cond_0

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v2}, Lax/a0/s;->i(I)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    add-int/lit8 v2, v2, -0x1

    .line 24
    #@18
    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    #@1a
    .line 27
    const/4 v3, 0x1

    #@1b
    .line 28
    :cond_0
    add-int/2addr v2, v5

    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_1
    return v3
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    iget v1, v0, Lax/a0/s;->Y:I

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    const/4 v3, 0x0

    #@6
    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v2}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v4

    #@c
    .line 13
    invoke-interface {p1, v4}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v4

    #@10
    .line 17
    const/4 v5, 0x1

    #@11
    .line 18
    if-nez v4, :cond_0

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v2}, Lax/a0/s;->i(I)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    add-int/lit8 v2, v2, -0x1

    .line 24
    #@18
    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    #@1a
    .line 27
    const/4 v3, 0x1

    #@1b
    .line 28
    :cond_0
    add-int/2addr v2, v5

    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_1
    return v3
.end method

.method public final size()I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    iget v0, v0, Lax/a0/s;->Y:I

    .line 4
    #@4
    .line 5
    return v0
.end method

.method public final toArray()[Ljava/lang/Object;
    .locals 5

    #@0
    .line 41
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    #@2
    iget v1, v0, Lax/a0/s;->Y:I

    #@4
    .line 42
    new-array v2, v1, [Ljava/lang/Object;

    #@6
    const/4 v3, 0x0

    #@7
    :goto_0
    if-ge v3, v1, :cond_0

    #@9
    .line 43
    invoke-virtual {v0, v3}, Lax/a0/s;->k(I)Ljava/lang/Object;

    #@c
    move-result-object v4

    #@d
    aput-object v4, v2, v3

    #@f
    add-int/lit8 v3, v3, 0x1

    #@11
    goto :goto_0

    #@12
    :cond_0
    return-object v2
.end method

.method public final toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/a$e;->q:Lax/a0/a;

    .line 2
    #@2
    .line 3
    iget v1, v0, Lax/a0/s;->Y:I

    .line 4
    #@4
    .line 5
    array-length v2, p1

    #@5
    .line 6
    if-ge v2, v1, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p1

    #@f
    .line 16
    invoke-static {p1, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p1

    #@13
    .line 20
    check-cast p1, [Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    :cond_0
    const/4 v2, 0x0

    #@16
    .line 23
    :goto_0
    if-ge v2, v1, :cond_1

    .line 24
    #@18
    .line 25
    invoke-virtual {v0, v2}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v3

    #@1c
    .line 29
    aput-object v3, p1, v2

    .line 30
    #@1e
    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_1
    array-length v0, p1

    #@22
    .line 35
    if-le v0, v1, :cond_2

    .line 36
    #@24
    .line 37
    const/4 v0, 0x0

    #@25
    .line 38
    aput-object v0, p1, v1

    .line 39
    #@27
    .line 40
    :cond_2
    return-object p1
.end method
