# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 9 fields • 11 methods • 1 annotations • max 8 registers

.class public Lax/a0/k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private a:I

.field private final b:Lax/b0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/b0/c<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field private final c:Lax/b0/b;

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput p1, p0, Lax/a0/k;->a:I

    .line 5
    #@5
    .line 6
    if-lez p1, :cond_0

    .line 7
    #@7
    .line 8
    new-instance p1, Lax/b0/c;

    .line 9
    #@9
    .line 10
    invoke-direct {p1}, Lax/b0/c;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    iput-object p1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 14
    #@e
    .line 15
    new-instance p1, Lax/b0/b;

    .line 16
    #@10
    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    #@13
    .line 20
    iput-object p1, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 21
    #@15
    .line 22
    return-void

    #@16
    .line 23
    :cond_0
    const-string p1, "maxSize <= 0"

    .line 24
    #@18
    .line 25
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    const/4 p1, 0x0

    #@1c
    .line 29
    throw p1
.end method

.method private final f(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)I"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1, p2}, Lax/a0/k;->g(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v1, 0x1

    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    const/4 v1, 0x0

    #@9
    .line 10
    :goto_0
    if-eqz v1, :cond_1

    .line 11
    #@b
    .line 12
    return v0

    #@c
    .line 13
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    #@e
    .line 15
    const-string v1, "Negative size: "

    .line 16
    #@10
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    #@16
    .line 23
    const/16 p1, 0x3d

    .line 24
    #@18
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p1

    #@22
    .line 35
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 36
    #@24
    .line 37
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    throw p2
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@3
    const/4 p1, 0x0

    #@4
    return-object p1
.end method

.method public b(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZTK;TV;TV;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@3
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@6
    return-void
.end method

.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 5
    #@5
    .line 6
    monitor-enter v0

    #@6
    .line 7
    :try_start_0
    iget-object v1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v1, v1, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 13
    #@d
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    if-eqz v1, :cond_0

    .line 19
    #@13
    .line 20
    iget p1, p0, Lax/a0/k;->h:I

    .line 21
    #@15
    .line 22
    add-int/lit8 p1, p1, 0x1

    .line 23
    #@17
    .line 24
    iput p1, p0, Lax/a0/k;->h:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    #@19
    .line 26
    monitor-exit v0

    #@1a
    .line 27
    return-object v1

    #@1b
    .line 28
    :catchall_0
    move-exception p1

    #@1c
    .line 29
    goto :goto_2

    #@1d
    .line 30
    :cond_0
    :try_start_1
    iget v1, p0, Lax/a0/k;->i:I

    .line 31
    #@1f
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    #@21
    .line 34
    iput v1, p0, Lax/a0/k;->i:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    #@23
    .line 36
    monitor-exit v0

    #@24
    .line 37
    invoke-virtual {p0, p1}, Lax/a0/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    if-nez v0, :cond_1

    .line 42
    #@2a
    .line 43
    const/4 p1, 0x0

    #@2b
    .line 44
    return-object p1

    #@2c
    .line 45
    :cond_1
    iget-object v1, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 46
    #@2e
    .line 47
    monitor-enter v1

    #@2f
    .line 48
    :try_start_2
    iget v2, p0, Lax/a0/k;->f:I

    .line 49
    #@31
    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    #@33
    .line 52
    iput v2, p0, Lax/a0/k;->f:I

    .line 53
    #@35
    .line 54
    iget-object v2, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 55
    #@37
    .line 56
    iget-object v2, v2, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 57
    #@39
    .line 58
    invoke-virtual {v2, p1, v0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v2

    #@3d
    .line 62
    if-eqz v2, :cond_2

    .line 63
    #@3f
    .line 64
    iget-object v3, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 65
    #@41
    .line 66
    iget-object v3, v3, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 67
    #@43
    .line 68
    invoke-virtual {v3, p1, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :catchall_1
    move-exception p1

    #@48
    .line 73
    goto :goto_1

    #@49
    .line 74
    :cond_2
    iget v3, p0, Lax/a0/k;->d:I

    .line 75
    #@4b
    .line 76
    invoke-direct {p0, p1, v0}, Lax/a0/k;->f(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 77
    .line 78
    #@4e
    .line 79
    move-result v4

    #@4f
    .line 80
    add-int/2addr v3, v4

    #@50
    .line 81
    iput v3, p0, Lax/a0/k;->d:I

    .line 82
    #@52
    .line 83
    sget-object v3, Lax/jp/m;->a:Lax/jp/m;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 84
    #@54
    .line 85
    :goto_0
    monitor-exit v1

    #@55
    .line 86
    if-eqz v2, :cond_3

    .line 87
    #@57
    .line 88
    const/4 v1, 0x0

    #@58
    .line 89
    invoke-virtual {p0, v1, p1, v0, v2}, Lax/a0/k;->b(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    #@5b
    .line 92
    return-object v2

    #@5c
    .line 93
    :cond_3
    iget p1, p0, Lax/a0/k;->a:I

    .line 94
    #@5e
    .line 95
    invoke-virtual {p0, p1}, Lax/a0/k;->i(I)V

    .line 96
    .line 97
    #@61
    .line 98
    return-object v0

    #@62
    .line 99
    :goto_1
    monitor-exit v1

    #@63
    .line 100
    throw p1

    #@64
    .line 101
    :goto_2
    monitor-exit v0

    #@65
    .line 102
    throw p1
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 8
    #@8
    .line 9
    monitor-enter v0

    #@9
    .line 10
    :try_start_0
    iget v1, p0, Lax/a0/k;->e:I

    .line 11
    #@b
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    #@d
    .line 14
    iput v1, p0, Lax/a0/k;->e:I

    .line 15
    #@f
    .line 16
    iget v1, p0, Lax/a0/k;->d:I

    .line 17
    #@11
    .line 18
    invoke-direct {p0, p1, p2}, Lax/a0/k;->f(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 19
    .line 20
    #@14
    .line 21
    move-result v2

    #@15
    .line 22
    add-int/2addr v1, v2

    #@16
    .line 23
    iput v1, p0, Lax/a0/k;->d:I

    .line 24
    #@18
    .line 25
    iget-object v1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 26
    #@1a
    .line 27
    iget-object v1, v1, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 28
    #@1c
    .line 29
    invoke-virtual {v1, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    if-eqz v1, :cond_0

    .line 34
    #@22
    .line 35
    iget v2, p0, Lax/a0/k;->d:I

    .line 36
    #@24
    .line 37
    invoke-direct {p0, p1, v1}, Lax/a0/k;->f(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 38
    .line 39
    #@27
    .line 40
    move-result v3

    #@28
    .line 41
    sub-int/2addr v2, v3

    #@29
    .line 42
    iput v2, p0, Lax/a0/k;->d:I

    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :catchall_0
    move-exception p1

    #@2d
    .line 46
    goto :goto_1

    #@2e
    .line 47
    :cond_0
    :goto_0
    sget-object v2, Lax/jp/m;->a:Lax/jp/m;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    #@30
    .line 49
    monitor-exit v0

    #@31
    .line 50
    if-eqz v1, :cond_1

    .line 51
    #@33
    .line 52
    const/4 v0, 0x0

    #@34
    .line 53
    invoke-virtual {p0, v0, p1, v1, p2}, Lax/a0/k;->b(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    #@37
    .line 56
    :cond_1
    iget p1, p0, Lax/a0/k;->a:I

    .line 57
    #@39
    .line 58
    invoke-virtual {p0, p1}, Lax/a0/k;->i(I)V

    .line 59
    .line 60
    #@3c
    .line 61
    return-object v1

    #@3d
    .line 62
    :goto_1
    monitor-exit v0

    #@3e
    .line 63
    throw p1
.end method

.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 5
    #@5
    .line 6
    monitor-enter v0

    #@6
    .line 7
    :try_start_0
    iget-object v1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v1, v1, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 13
    #@d
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    if-eqz v1, :cond_0

    .line 19
    #@13
    .line 20
    iget v2, p0, Lax/a0/k;->d:I

    .line 21
    #@15
    .line 22
    invoke-direct {p0, p1, v1}, Lax/a0/k;->f(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 23
    .line 24
    #@18
    .line 25
    move-result v3

    #@19
    .line 26
    sub-int/2addr v2, v3

    #@1a
    .line 27
    iput v2, p0, Lax/a0/k;->d:I

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :catchall_0
    move-exception p1

    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_0
    :goto_0
    sget-object v2, Lax/jp/m;->a:Lax/jp/m;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    #@21
    .line 34
    monitor-exit v0

    #@22
    .line 35
    if-eqz v1, :cond_1

    .line 36
    #@24
    .line 37
    const/4 v0, 0x0

    #@25
    .line 38
    const/4 v2, 0x0

    #@26
    .line 39
    invoke-virtual {p0, v0, p1, v1, v2}, Lax/a0/k;->b(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    #@29
    .line 42
    :cond_1
    return-object v1

    #@2a
    .line 43
    :goto_1
    monitor-exit v0

    #@2b
    .line 44
    throw p1
.end method

.method public g(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)I"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    #@6
    const/4 p1, 0x1

    #@7
    return p1
.end method

.method public final h()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "TK;TV;>;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 5
    #@5
    .line 6
    iget-object v2, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 7
    #@7
    .line 8
    iget-object v2, v2, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 9
    #@9
    .line 10
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v2

    #@d
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v2, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 25
    #@19
    .line 26
    iget-object v2, v2, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v2

    #@1f
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    #@22
    .line 35
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v2

    #@26
    .line 39
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v3

    #@2a
    .line 43
    if-eqz v3, :cond_0

    .line 44
    #@2c
    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v3

    #@30
    .line 49
    check-cast v3, Ljava/util/Map$Entry;

    .line 50
    #@32
    .line 51
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v4

    #@36
    .line 55
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v3

    #@3a
    .line 59
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :catchall_0
    move-exception v1

    #@3f
    .line 64
    goto :goto_1

    #@40
    .line 65
    :cond_0
    monitor-exit v0

    #@41
    .line 66
    return-object v1

    #@42
    .line 67
    :goto_1
    monitor-exit v0

    #@43
    .line 68
    throw v1
.end method

.method public i(I)V
    .locals 6

    #@0
    .line 1
    :goto_0
    iget-object v0, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    iget v1, p0, Lax/a0/k;->d:I

    .line 5
    #@5
    .line 6
    if-ltz v1, :cond_7

    .line 7
    #@7
    .line 8
    iget-object v1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    if-eqz v1, :cond_0

    .line 17
    #@11
    .line 18
    iget v1, p0, Lax/a0/k;->d:I

    .line 19
    #@13
    .line 20
    if-nez v1, :cond_7

    .line 21
    #@15
    .line 22
    goto :goto_1

    #@16
    .line 23
    :catchall_0
    move-exception p1

    #@17
    .line 24
    goto/16 :goto_5

    .line 25
    #@19
    .line 26
    :cond_0
    :goto_1
    iget v1, p0, Lax/a0/k;->d:I

    .line 27
    #@1b
    .line 28
    if-le v1, p1, :cond_6

    .line 29
    #@1d
    .line 30
    iget-object v1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 31
    #@1f
    .line 32
    iget-object v1, v1, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 33
    #@21
    .line 34
    invoke-virtual {v1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result v1

    #@25
    .line 38
    if-eqz v1, :cond_1

    .line 39
    #@27
    .line 40
    goto :goto_4

    #@28
    .line 41
    :cond_1
    iget-object v1, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 42
    #@2a
    .line 43
    iget-object v1, v1, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v1

    #@30
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    #@33
    .line 52
    instance-of v2, v1, Ljava/util/List;

    .line 53
    #@35
    .line 54
    const/4 v3, 0x0

    #@36
    .line 55
    if-eqz v2, :cond_3

    .line 56
    #@38
    .line 57
    check-cast v1, Ljava/util/List;

    .line 58
    #@3a
    .line 59
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v2

    #@3e
    .line 63
    if-eqz v2, :cond_2

    .line 64
    #@40
    .line 65
    :goto_2
    move-object v1, v3

    #@41
    .line 66
    goto :goto_3

    #@42
    .line 67
    :cond_2
    const/4 v2, 0x0

    #@43
    .line 68
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v1

    #@47
    .line 72
    goto :goto_3

    #@48
    .line 73
    :cond_3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v1

    #@4c
    .line 77
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    #@4f
    .line 80
    move-result v2

    #@50
    .line 81
    if-nez v2, :cond_4

    .line 82
    #@52
    .line 83
    goto :goto_2

    #@53
    .line 84
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v1

    #@57
    .line 88
    :goto_3
    check-cast v1, Ljava/util/Map$Entry;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    #@59
    .line 90
    if-nez v1, :cond_5

    .line 91
    #@5b
    .line 92
    monitor-exit v0

    #@5c
    .line 93
    return-void

    #@5d
    .line 94
    :cond_5
    :try_start_1
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v2

    #@61
    .line 98
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v1

    #@65
    .line 102
    iget-object v4, p0, Lax/a0/k;->b:Lax/b0/c;

    .line 103
    #@67
    .line 104
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    #@6a
    .line 107
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    #@6d
    .line 110
    iget-object v4, v4, Lax/b0/c;->a:Ljava/util/LinkedHashMap;

    .line 111
    #@6f
    .line 112
    invoke-virtual {v4, v2}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    #@72
    .line 115
    iget v4, p0, Lax/a0/k;->d:I

    .line 116
    #@74
    .line 117
    invoke-direct {p0, v2, v1}, Lax/a0/k;->f(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 118
    .line 119
    #@77
    .line 120
    move-result v5

    #@78
    .line 121
    sub-int/2addr v4, v5

    #@79
    .line 122
    iput v4, p0, Lax/a0/k;->d:I

    .line 123
    #@7b
    .line 124
    iget v4, p0, Lax/a0/k;->g:I

    .line 125
    #@7d
    .line 126
    const/4 v5, 0x1

    #@7e
    .line 127
    add-int/2addr v4, v5

    #@7f
    .line 128
    iput v4, p0, Lax/a0/k;->g:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    #@81
    .line 130
    monitor-exit v0

    #@82
    .line 131
    invoke-virtual {p0, v5, v2, v1, v3}, Lax/a0/k;->b(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    #@85
    .line 134
    goto/16 :goto_0

    .line 135
    #@87
    .line 136
    :cond_6
    :goto_4
    monitor-exit v0

    #@88
    .line 137
    return-void

    #@89
    .line 138
    :cond_7
    :try_start_2
    const-string p1, "LruCache.sizeOf() is reporting inconsistent results!"

    .line 139
    #@8b
    .line 140
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 141
    #@8d
    .line 142
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    #@90
    .line 145
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@91
    .line 146
    :goto_5
    monitor-exit v0

    #@92
    .line 147
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    #@0
    .line 1
    const-string v0, "LruCache[maxSize="

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/k;->c:Lax/b0/b;

    .line 4
    #@4
    .line 5
    monitor-enter v1

    #@5
    .line 6
    :try_start_0
    iget v2, p0, Lax/a0/k;->h:I

    .line 7
    #@7
    .line 8
    iget v3, p0, Lax/a0/k;->i:I

    .line 9
    #@9
    .line 10
    add-int/2addr v3, v2

    #@a
    .line 11
    if-eqz v3, :cond_0

    .line 12
    #@c
    .line 13
    mul-int/lit8 v2, v2, 0x64

    .line 14
    #@e
    .line 15
    div-int/2addr v2, v3

    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :catchall_0
    move-exception v0

    #@11
    .line 18
    goto :goto_1

    #@12
    .line 19
    :cond_0
    const/4 v2, 0x0

    #@13
    .line 20
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 21
    #@15
    .line 22
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget v0, p0, Lax/a0/k;->a:I

    .line 26
    #@1a
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    #@1d
    .line 30
    const-string v0, ",hits="

    .line 31
    #@1f
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    #@22
    .line 35
    iget v0, p0, Lax/a0/k;->h:I

    .line 36
    #@24
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    #@27
    .line 40
    const-string v0, ",misses="

    .line 41
    #@29
    .line 42
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    #@2c
    .line 45
    iget v0, p0, Lax/a0/k;->i:I

    .line 46
    #@2e
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    #@31
    .line 50
    const-string v0, ",hitRate="

    .line 51
    #@33
    .line 52
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    #@36
    .line 55
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    #@39
    .line 58
    const-string v0, "%]"

    .line 59
    #@3b
    .line 60
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@42
    .line 67
    monitor-exit v1

    #@43
    .line 68
    return-object v0

    #@44
    .line 69
    :goto_1
    monitor-exit v1

    #@45
    .line 70
    throw v0
.end method
