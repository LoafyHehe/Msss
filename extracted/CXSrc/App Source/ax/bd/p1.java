# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 9 methods • 0 annotations • max 7 registers

.class public final Lax/bd/p1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ljava/util/concurrent/atomic/AtomicReference;

.field public static final c:Ljava/util/concurrent/atomic/AtomicReference;

.field public static final d:Ljava/util/concurrent/atomic/AtomicReference;


# instance fields
.field public final a:Lax/bd/q4;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/p1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    #@9
    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    sput-object v0, Lax/bd/p1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    #@e
    .line 15
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    #@10
    .line 17
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 18
    .line 19
    #@13
    .line 20
    sput-object v0, Lax/bd/p1;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    #@15
    .line 22
    return-void
.end method

.method public constructor <init>(Lax/bd/q4;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/p1;->a:Lax/bd/q4;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static final g(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    invoke-static {p3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    array-length v0, p1

    #@4
    .line 5
    array-length v1, p2

    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    #@8
    .line 9
    const/4 v0, 0x1

    #@9
    .line 10
    goto :goto_0

    #@a
    .line 11
    :cond_0
    const/4 v0, 0x0

    #@b
    .line 12
    :goto_0
    invoke-static {v0}, Lax/ic/k;->a(Z)V

    .line 13
    .line 14
    #@e
    .line 15
    :goto_1
    array-length v0, p1

    #@f
    .line 16
    if-ge v2, v0, :cond_4

    .line 17
    #@11
    .line 18
    aget-object v0, p1, v2

    .line 19
    #@13
    .line 20
    invoke-static {p0, v0}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v0

    #@17
    .line 24
    if-eqz v0, :cond_3

    .line 25
    #@19
    .line 26
    monitor-enter p3

    #@1a
    .line 27
    :try_start_0
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p0

    #@1e
    .line 31
    check-cast p0, [Ljava/lang/String;

    .line 32
    #@20
    .line 33
    if-nez p0, :cond_1

    .line 34
    #@22
    .line 35
    array-length p0, p2

    #@23
    .line 36
    new-array p0, p0, [Ljava/lang/String;

    .line 37
    #@25
    .line 38
    invoke-virtual {p3, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 39
    .line 40
    #@28
    .line 41
    goto :goto_2

    #@29
    .line 42
    :catchall_0
    move-exception p0

    #@2a
    .line 43
    goto :goto_3

    #@2b
    .line 44
    :cond_1
    :goto_2
    aget-object v0, p0, v2

    .line 45
    #@2d
    .line 46
    if-nez v0, :cond_2

    .line 47
    #@2f
    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    #@31
    .line 50
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    #@34
    .line 53
    aget-object p2, p2, v2

    .line 54
    #@36
    .line 55
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    #@39
    .line 58
    const-string p2, "("

    .line 59
    #@3b
    .line 60
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    #@3e
    .line 63
    aget-object p1, p1, v2

    .line 64
    #@40
    .line 65
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    #@43
    .line 68
    const-string p1, ")"

    .line 69
    #@45
    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    #@48
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v0

    #@4c
    .line 77
    aput-object v0, p0, v2

    .line 78
    #@4e
    .line 79
    :cond_2
    monitor-exit p3

    #@4f
    .line 80
    return-object v0

    #@50
    .line 81
    :goto_3
    monitor-exit p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@51
    .line 82
    throw p0

    #@52
    .line 83
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 84
    #@54
    .line 85
    goto :goto_1

    #@55
    .line 86
    :cond_4
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const/4 p1, 0x0

    #@3
    .line 4
    return-object p1

    #@4
    .line 5
    :cond_0
    iget-object v0, p0, Lax/bd/p1;->a:Lax/bd/q4;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/q4;->e()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-nez v0, :cond_1

    .line 12
    #@c
    .line 13
    return-object p1

    #@d
    .line 14
    :cond_1
    sget-object v0, Lax/bd/m4;->Z:[Ljava/lang/String;

    .line 15
    #@f
    .line 16
    sget-object v1, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 17
    #@11
    .line 18
    sget-object v2, Lax/bd/p1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 19
    #@13
    .line 20
    invoke-static {p1, v0, v1, v2}, Lax/bd/p1;->g(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    return-object p1
.end method

.method public final b(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const/4 p1, 0x0

    #@3
    .line 4
    return-object p1

    #@4
    .line 5
    :cond_0
    iget-object v0, p0, Lax/bd/p1;->a:Lax/bd/q4;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/q4;->e()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-nez v0, :cond_1

    .line 12
    #@c
    .line 13
    return-object p1

    #@d
    .line 14
    :cond_1
    sget-object v0, Lax/bd/n4;->Y:[Ljava/lang/String;

    .line 15
    #@f
    .line 16
    sget-object v1, Lax/bd/n4;->X:[Ljava/lang/String;

    .line 17
    #@11
    .line 18
    sget-object v2, Lax/bd/p1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 19
    #@13
    .line 20
    invoke-static {p1, v0, v1, v2}, Lax/bd/p1;->g(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    return-object p1
.end method

.method public final c(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const/4 p1, 0x0

    #@3
    .line 4
    return-object p1

    #@4
    .line 5
    :cond_0
    iget-object v0, p0, Lax/bd/p1;->a:Lax/bd/q4;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/q4;->e()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-nez v0, :cond_1

    .line 12
    #@c
    .line 13
    return-object p1

    #@d
    .line 14
    :cond_1
    const-string v0, "_exp_"

    .line 15
    #@f
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v0

    #@13
    .line 20
    if-eqz v0, :cond_2

    .line 21
    #@15
    .line 22
    const-string v0, "experiment_id("

    .line 23
    #@17
    .line 24
    const-string v1, ")"

    .line 25
    #@19
    .line 26
    invoke-static {v0, p1, v1}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object p1

    #@1d
    .line 30
    return-object p1

    #@1e
    .line 31
    :cond_2
    sget-object v0, Lax/bd/o4;->Y:[Ljava/lang/String;

    .line 32
    #@20
    .line 33
    sget-object v1, Lax/bd/o4;->X:[Ljava/lang/String;

    .line 34
    #@22
    .line 35
    sget-object v2, Lax/bd/p1;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    #@24
    .line 37
    invoke-static {p1, v0, v1, v2}, Lax/bd/p1;->g(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p1

    #@28
    .line 41
    return-object p1
.end method

.method public final d(Lax/bd/h0;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p1;->a:Lax/bd/q4;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/q4;->e()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    if-nez v1, :cond_0

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Lax/bd/h0;->toString()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    return-object p1

    #@d
    .line 14
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    #@f
    .line 16
    const-string v2, "origin="

    .line 17
    #@11
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    iget-object v2, p1, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    #@19
    .line 26
    const-string v2, ",name="

    .line 27
    #@1b
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v2, p1, Lax/bd/h0;->q:Ljava/lang/String;

    .line 32
    #@20
    .line 33
    invoke-virtual {p0, v2}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v2

    #@24
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    #@27
    .line 40
    const-string v2, ",params="

    .line 41
    #@29
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    #@2c
    .line 45
    iget-object p1, p1, Lax/bd/h0;->X:Lax/bd/f0;

    .line 46
    #@2e
    .line 47
    if-nez p1, :cond_1

    .line 48
    #@30
    .line 49
    const/4 p1, 0x0

    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :cond_1
    invoke-virtual {v0}, Lax/bd/q4;->e()Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v0

    #@36
    .line 55
    if-nez v0, :cond_2

    .line 56
    #@38
    .line 57
    iget-object p1, p1, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 58
    #@3a
    .line 59
    invoke-virtual {p1}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object p1

    #@3e
    .line 63
    goto :goto_0

    #@3f
    .line 64
    :cond_2
    invoke-virtual {p1}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object p1

    #@43
    .line 68
    invoke-virtual {p0, p1}, Lax/bd/p1;->e(Landroid/os/Bundle;)Ljava/lang/String;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object p1

    #@47
    .line 72
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object p1

    #@4e
    .line 79
    return-object p1
.end method

.method public final e(Landroid/os/Bundle;)Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const/4 p1, 0x0

    #@3
    .line 4
    return-object p1

    #@4
    .line 5
    :cond_0
    iget-object v0, p0, Lax/bd/p1;->a:Lax/bd/q4;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/q4;->e()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-nez v0, :cond_1

    .line 12
    #@c
    .line 13
    invoke-virtual {p1}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p1

    #@10
    .line 17
    return-object p1

    #@11
    .line 18
    :cond_1
    const-string v0, "Bundle[{"

    .line 19
    #@13
    .line 20
    invoke-static {v0}, Lax/d0/g;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v1

    #@1b
    .line 28
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v1

    #@1f
    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v2

    #@23
    .line 36
    if-eqz v2, :cond_6

    .line 37
    #@25
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v2

    #@29
    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v3

    #@2f
    .line 48
    const/16 v4, 0x8

    .line 49
    #@31
    .line 50
    if-eq v3, v4, :cond_2

    .line 51
    #@33
    .line 52
    const-string v3, ", "

    .line 53
    #@35
    .line 54
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    #@38
    .line 57
    :cond_2
    invoke-virtual {p0, v2}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v3

    #@3c
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    #@3f
    .line 64
    const-string v3, "="

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    #@44
    .line 69
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v2

    #@48
    .line 73
    instance-of v3, v2, Landroid/os/Bundle;

    .line 74
    #@4a
    .line 75
    if-eqz v3, :cond_3

    .line 76
    #@4c
    .line 77
    const/4 v3, 0x1

    #@4d
    .line 78
    new-array v3, v3, [Ljava/lang/Object;

    .line 79
    #@4f
    .line 80
    const/4 v4, 0x0

    #@50
    .line 81
    aput-object v2, v3, v4

    .line 82
    #@52
    .line 83
    invoke-virtual {p0, v3}, Lax/bd/p1;->f([Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v2

    #@56
    .line 87
    goto :goto_1

    #@57
    .line 88
    :cond_3
    instance-of v3, v2, [Ljava/lang/Object;

    .line 89
    #@59
    .line 90
    if-eqz v3, :cond_4

    .line 91
    #@5b
    .line 92
    check-cast v2, [Ljava/lang/Object;

    .line 93
    #@5d
    .line 94
    invoke-virtual {p0, v2}, Lax/bd/p1;->f([Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v2

    #@61
    .line 98
    goto :goto_1

    #@62
    .line 99
    :cond_4
    instance-of v3, v2, Ljava/util/ArrayList;

    .line 100
    #@64
    .line 101
    if-eqz v3, :cond_5

    .line 102
    #@66
    .line 103
    check-cast v2, Ljava/util/ArrayList;

    .line 104
    #@68
    .line 105
    invoke-virtual {v2}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v2

    #@6c
    .line 109
    invoke-virtual {p0, v2}, Lax/bd/p1;->f([Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v2

    #@70
    .line 113
    goto :goto_1

    #@71
    .line 114
    :cond_5
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v2

    #@75
    .line 118
    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    #@78
    .line 121
    goto :goto_0

    #@79
    .line 122
    :cond_6
    const-string p1, "}]"

    .line 123
    #@7b
    .line 124
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    #@7e
    .line 127
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object p1

    #@82
    .line 131
    return-object p1
.end method

.method public final f([Ljava/lang/Object;)Ljava/lang/String;
    .locals 5

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const-string p1, "[]"

    .line 4
    #@4
    .line 5
    return-object p1

    #@5
    .line 6
    :cond_0
    const-string v0, "["

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/d0/g;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    const/4 v1, 0x0

    #@c
    .line 13
    :goto_0
    array-length v2, p1

    #@d
    .line 14
    if-ge v1, v2, :cond_4

    .line 15
    #@f
    .line 16
    aget-object v2, p1, v1

    .line 17
    #@11
    .line 18
    instance-of v3, v2, Landroid/os/Bundle;

    .line 19
    #@13
    .line 20
    if-eqz v3, :cond_1

    .line 21
    #@15
    .line 22
    check-cast v2, Landroid/os/Bundle;

    .line 23
    #@17
    .line 24
    invoke-virtual {p0, v2}, Lax/bd/p1;->e(Landroid/os/Bundle;)Ljava/lang/String;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v2

    #@1b
    .line 28
    goto :goto_1

    #@1c
    .line 29
    :cond_1
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v2

    #@20
    .line 33
    :goto_1
    if-eqz v2, :cond_3

    .line 34
    #@22
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 36
    .line 37
    #@25
    .line 38
    move-result v3

    #@26
    .line 39
    const/4 v4, 0x1

    #@27
    .line 40
    if-eq v3, v4, :cond_2

    .line 41
    #@29
    .line 42
    const-string v3, ", "

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    #@2e
    .line 47
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    #@31
    .line 50
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 51
    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :cond_4
    const-string p1, "]"

    .line 54
    #@36
    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    #@39
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object p1

    #@3d
    .line 62
    return-object p1
.end method
