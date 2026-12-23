# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 35 methods • 0 annotations • max 22 registers

.class public final Lax/bd/e9;
.super Lax/bd/n8;
.source "SourceFile"


# direct methods
.method public static final A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    if-nez p3, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 5
    #@5
    .line 6
    invoke-static {p0, p1}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    #@b
    .line 12
    const-string p1, ": "

    .line 13
    #@d
    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    #@13
    .line 20
    const/16 p1, 0xa

    .line 21
    #@15
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    #@18
    .line 25
    return-void
.end method

.method public static final B(Ljava/lang/StringBuilder;ILjava/lang/String;Lax/xc/h3;)V
    .locals 1

    #@0
    .line 1
    if-nez p3, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    invoke-static {p0, p1}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    #@9
    .line 10
    const-string p2, " {\n"

    .line 11
    #@b
    .line 12
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {p3}, Lax/xc/h3;->q()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result p2

    #@12
    .line 19
    if-eqz p2, :cond_5

    .line 20
    #@14
    .line 21
    invoke-virtual {p3}, Lax/xc/h3;->A()I

    .line 22
    .line 23
    #@17
    .line 24
    move-result p2

    #@18
    .line 25
    const/4 v0, 0x1

    #@19
    .line 26
    if-eq p2, v0, :cond_4

    .line 27
    #@1b
    .line 28
    const/4 v0, 0x2

    #@1c
    .line 29
    if-eq p2, v0, :cond_3

    .line 30
    #@1e
    .line 31
    const/4 v0, 0x3

    #@1f
    .line 32
    if-eq p2, v0, :cond_2

    .line 33
    #@21
    .line 34
    const/4 v0, 0x4

    #@22
    .line 35
    if-eq p2, v0, :cond_1

    .line 36
    #@24
    .line 37
    const-string p2, "BETWEEN"

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_1
    const-string p2, "EQUAL"

    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_2
    const-string p2, "GREATER_THAN"

    .line 44
    #@2c
    .line 45
    goto :goto_0

    #@2d
    .line 46
    :cond_3
    const-string p2, "LESS_THAN"

    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :cond_4
    const-string p2, "UNKNOWN_COMPARISON_TYPE"

    .line 50
    #@32
    .line 51
    :goto_0
    const-string v0, "comparison_type"

    .line 52
    #@34
    .line 53
    invoke-static {p0, p1, v0, p2}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 54
    .line 55
    #@37
    .line 56
    :cond_5
    invoke-virtual {p3}, Lax/xc/h3;->r()Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result p2

    #@3b
    .line 60
    if-eqz p2, :cond_6

    .line 61
    #@3d
    .line 62
    invoke-virtual {p3}, Lax/xc/h3;->s()Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result p2

    #@41
    .line 66
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object p2

    #@45
    .line 70
    const-string v0, "match_as_float"

    .line 71
    #@47
    .line 72
    invoke-static {p0, p1, v0, p2}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 73
    .line 74
    #@4a
    .line 75
    :cond_6
    invoke-virtual {p3}, Lax/xc/h3;->t()Z

    .line 76
    .line 77
    #@4d
    .line 78
    move-result p2

    #@4e
    .line 79
    if-eqz p2, :cond_7

    .line 80
    #@50
    .line 81
    invoke-virtual {p3}, Lax/xc/h3;->u()Ljava/lang/String;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object p2

    #@54
    .line 85
    const-string v0, "comparison_value"

    .line 86
    #@56
    .line 87
    invoke-static {p0, p1, v0, p2}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 88
    .line 89
    #@59
    .line 90
    :cond_7
    invoke-virtual {p3}, Lax/xc/h3;->v()Z

    .line 91
    .line 92
    #@5c
    .line 93
    move-result p2

    #@5d
    .line 94
    if-eqz p2, :cond_8

    .line 95
    #@5f
    .line 96
    invoke-virtual {p3}, Lax/xc/h3;->w()Ljava/lang/String;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object p2

    #@63
    .line 100
    const-string v0, "min_comparison_value"

    .line 101
    #@65
    .line 102
    invoke-static {p0, p1, v0, p2}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 103
    .line 104
    #@68
    .line 105
    :cond_8
    invoke-virtual {p3}, Lax/xc/h3;->x()Z

    .line 106
    .line 107
    #@6b
    .line 108
    move-result p2

    #@6c
    .line 109
    if-eqz p2, :cond_9

    .line 110
    #@6e
    .line 111
    invoke-virtual {p3}, Lax/xc/h3;->y()Ljava/lang/String;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object p2

    #@72
    .line 115
    const-string p3, "max_comparison_value"

    .line 116
    #@74
    .line 117
    invoke-static {p0, p1, p3, p2}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 118
    .line 119
    #@77
    .line 120
    :cond_9
    invoke-static {p0, p1}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 121
    .line 122
    #@7a
    .line 123
    const-string p1, "}\n"

    .line 124
    #@7c
    .line 125
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    #@7f
    .line 128
    return-void
.end method

.method public static J(Ljava/lang/String;)Z
    .locals 1

    #@0
    .line 1
    if-eqz p0, :cond_0

    .line 2
    #@2
    .line 3
    const-string v0, "([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)"

    .line 4
    #@4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result p0

    #@e
    .line 15
    const/16 v0, 0x136

    .line 16
    #@10
    .line 17
    if-gt p0, v0, :cond_0

    .line 18
    #@12
    .line 19
    const/4 p0, 0x1

    #@13
    .line 20
    return p0

    #@14
    .line 21
    :cond_0
    const/4 p0, 0x0

    #@15
    .line 22
    return p0
.end method

.method public static K(Lax/xc/l9;I)Z
    .locals 4

    #@0
    .line 1
    move-object v0, p0

    #@1
    .line 2
    check-cast v0, Lax/xc/w9;

    .line 3
    #@3
    .line 4
    iget v0, v0, Lax/xc/w9;->Y:I

    .line 5
    #@5
    .line 6
    mul-int/lit8 v0, v0, 0x40

    .line 7
    #@7
    .line 8
    if-ge p1, v0, :cond_0

    .line 9
    #@9
    .line 10
    div-int/lit8 v0, p1, 0x40

    .line 11
    #@b
    .line 12
    check-cast p0, Lax/xc/w9;

    .line 13
    #@d
    .line 14
    invoke-virtual {p0, v0}, Lax/xc/w9;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p0

    #@11
    .line 18
    check-cast p0, Ljava/lang/Long;

    .line 19
    #@13
    .line 20
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 21
    .line 22
    #@16
    .line 23
    move-result-wide v0

    #@17
    .line 24
    const-wide/16 v2, 0x1

    .line 25
    #@19
    .line 26
    rem-int/lit8 p1, p1, 0x40

    .line 27
    #@1b
    .line 28
    shl-long p0, v2, p1

    .line 29
    #@1d
    .line 30
    and-long/2addr p0, v0

    #@1e
    .line 31
    const-wide/16 v0, 0x0

    .line 32
    #@20
    .line 33
    cmp-long v2, p0, v0

    .line 34
    #@22
    .line 35
    if-eqz v2, :cond_0

    .line 36
    #@24
    .line 37
    const/4 p0, 0x1

    #@25
    .line 38
    return p0

    #@26
    .line 39
    :cond_0
    const/4 p0, 0x0

    #@27
    .line 40
    return p0
.end method

.method public static L(Ljava/util/BitSet;)Ljava/util/ArrayList;
    .locals 10

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/util/BitSet;->length()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    add-int/lit8 v0, v0, 0x3f

    .line 6
    #@6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    #@8
    .line 9
    const/16 v2, 0x40

    .line 10
    #@a
    .line 11
    div-int/2addr v0, v2

    #@b
    .line 12
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    #@e
    .line 15
    const/4 v3, 0x0

    #@f
    .line 16
    const/4 v4, 0x0

    #@10
    .line 17
    :goto_0
    if-ge v4, v0, :cond_3

    .line 18
    #@12
    .line 19
    const-wide/16 v5, 0x0

    .line 20
    #@14
    .line 21
    const/4 v7, 0x0

    #@15
    .line 22
    :goto_1
    if-ge v7, v2, :cond_2

    .line 23
    #@17
    .line 24
    mul-int/lit8 v8, v4, 0x40

    .line 25
    #@19
    .line 26
    invoke-virtual {p0}, Ljava/util/BitSet;->length()I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v9

    #@1d
    .line 30
    add-int/2addr v8, v7

    #@1e
    .line 31
    if-lt v8, v9, :cond_0

    .line 32
    #@20
    .line 33
    goto :goto_2

    #@21
    .line 34
    :cond_0
    invoke-virtual {p0, v8}, Ljava/util/BitSet;->get(I)Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result v8

    #@25
    .line 38
    if-eqz v8, :cond_1

    .line 39
    #@27
    .line 40
    const-wide/16 v8, 0x1

    .line 41
    #@29
    .line 42
    shl-long/2addr v8, v7

    #@2a
    .line 43
    or-long/2addr v5, v8

    #@2b
    .line 44
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 45
    #@2d
    .line 46
    goto :goto_1

    #@2e
    .line 47
    :cond_2
    :goto_2
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v5

    #@32
    .line 51
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    #@35
    .line 54
    add-int/lit8 v4, v4, 0x1

    .line 55
    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_3
    return-object v1
.end method

.method public static Q(Lax/xc/c9;[B)Lax/xc/c9;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lax/xc/p9;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/xc/r8;->b:Lax/xc/r8;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    goto :goto_1

    #@5
    .line 6
    :cond_0
    const-class v0, Lax/xc/r8;

    .line 7
    #@7
    .line 8
    monitor-enter v0

    #@8
    .line 9
    :try_start_0
    sget-object v1, Lax/xc/r8;->b:Lax/xc/r8;

    .line 10
    #@a
    .line 11
    if-eqz v1, :cond_1

    .line 12
    #@c
    .line 13
    monitor-exit v0

    #@d
    .line 14
    :goto_0
    move-object v0, v1

    #@e
    .line 15
    goto :goto_1

    #@f
    .line 16
    :catchall_0
    move-exception p0

    #@10
    .line 17
    goto :goto_2

    #@11
    .line 18
    :cond_1
    sget-object v1, Lax/xc/qa;->c:Lax/xc/qa;

    .line 19
    #@13
    .line 20
    invoke-static {}, Lax/xc/z8;->b()Lax/xc/r8;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v1

    #@17
    .line 24
    sput-object v1, Lax/xc/r8;->b:Lax/xc/r8;

    .line 25
    #@19
    .line 26
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :goto_1
    if-eqz v0, :cond_2

    .line 29
    #@1d
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    #@20
    .line 33
    array-length v1, p1

    #@21
    .line 34
    invoke-virtual {p0, p1, v1, v0}, Lax/xc/c9;->k([BILax/xc/r8;)V

    .line 35
    .line 36
    #@24
    .line 37
    return-object p0

    #@25
    .line 38
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    #@28
    .line 41
    array-length v0, p1

    #@29
    .line 42
    sget-object v1, Lax/xc/r8;->b:Lax/xc/r8;

    .line 43
    #@2b
    .line 44
    sget-object v1, Lax/xc/qa;->c:Lax/xc/qa;

    .line 45
    #@2d
    .line 46
    sget-object v1, Lax/xc/r8;->c:Lax/xc/r8;

    .line 47
    #@2f
    .line 48
    invoke-virtual {p0, p1, v0, v1}, Lax/xc/c9;->k([BILax/xc/r8;)V

    .line 49
    .line 50
    #@32
    .line 51
    return-object p0

    #@33
    .line 52
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@34
    .line 53
    throw p0
.end method

.method public static R(Lax/xc/t5;Ljava/lang/String;)I
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    iget-object v1, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 3
    #@3
    .line 4
    check-cast v1, Lax/xc/u5;

    .line 5
    #@5
    .line 6
    invoke-virtual {v1}, Lax/xc/u5;->W1()I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v1

    #@9
    .line 10
    if-ge v0, v1, :cond_1

    .line 11
    #@b
    .line 12
    iget-object v1, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 13
    #@d
    .line 14
    check-cast v1, Lax/xc/u5;

    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v0}, Lax/xc/u5;->X1(I)Lax/xc/i6;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    invoke-virtual {v1}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v1

    #@17
    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v1

    #@1b
    .line 28
    if-eqz v1, :cond_0

    .line 29
    #@1d
    .line 30
    return v0

    #@1e
    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_1
    const/4 p0, -0x1

    #@22
    .line 35
    return p0
.end method

.method public static S(Lax/xc/m9;)[Landroid/os/Bundle;
    .locals 7

    #@0
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p0

    #@9
    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    if-eqz v1, :cond_5

    .line 15
    #@f
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    check-cast v1, Lax/xc/n5;

    .line 21
    #@15
    .line 22
    if-eqz v1, :cond_0

    .line 23
    #@17
    .line 24
    new-instance v2, Landroid/os/Bundle;

    .line 25
    #@19
    .line 26
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v1}, Lax/xc/n5;->A()Ljava/util/List;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v1

    #@24
    .line 37
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result v3

    #@28
    .line 41
    if-eqz v3, :cond_4

    .line 42
    #@2a
    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v3

    #@2e
    .line 47
    check-cast v3, Lax/xc/n5;

    .line 48
    #@30
    .line 49
    invoke-virtual {v3}, Lax/xc/n5;->s()Z

    .line 50
    .line 51
    #@33
    .line 52
    move-result v4

    #@34
    .line 53
    if-eqz v4, :cond_2

    .line 54
    #@36
    .line 55
    invoke-virtual {v3}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v4

    #@3a
    .line 59
    invoke-virtual {v3}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v3

    #@3e
    .line 63
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    #@41
    .line 66
    goto :goto_1

    #@42
    .line 67
    :cond_2
    invoke-virtual {v3}, Lax/xc/n5;->u()Z

    .line 68
    .line 69
    #@45
    .line 70
    move-result v4

    #@46
    .line 71
    if-eqz v4, :cond_3

    .line 72
    #@48
    .line 73
    invoke-virtual {v3}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v4

    #@4c
    .line 77
    invoke-virtual {v3}, Lax/xc/n5;->v()J

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-wide v5

    #@50
    .line 81
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 82
    .line 83
    #@53
    .line 84
    goto :goto_1

    #@54
    .line 85
    :cond_3
    invoke-virtual {v3}, Lax/xc/n5;->y()Z

    .line 86
    .line 87
    #@57
    .line 88
    move-result v4

    #@58
    .line 89
    if-eqz v4, :cond_1

    .line 90
    #@5a
    .line 91
    invoke-virtual {v3}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v4

    #@5e
    .line 95
    invoke-virtual {v3}, Lax/xc/n5;->z()D

    .line 96
    .line 97
    #@61
    .line 98
    move-result-wide v5

    #@62
    .line 99
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 100
    .line 101
    #@65
    .line 102
    goto :goto_1

    #@66
    .line 103
    :cond_4
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 104
    .line 105
    #@69
    .line 106
    move-result v1

    #@6a
    .line 107
    if-nez v1, :cond_0

    .line 108
    #@6c
    .line 109
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    #@6f
    .line 112
    goto :goto_0

    #@70
    .line 113
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    #@73
    .line 116
    move-result p0

    #@74
    .line 117
    new-array p0, p0, [Landroid/os/Bundle;

    .line 118
    #@76
    .line 119
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object p0

    #@7a
    .line 123
    check-cast p0, [Landroid/os/Bundle;

    .line 124
    #@7c
    .line 125
    return-object p0
.end method

.method public static T(ZLandroid/os/Bundle;)Ljava/util/HashMap;
    .locals 10

    #@0
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v2

    #@11
    .line 18
    if-eqz v2, :cond_8

    .line 19
    #@13
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v2

    #@17
    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    #@19
    .line 26
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v3

    #@1d
    .line 30
    instance-of v4, v3, [Landroid/os/Parcelable;

    .line 31
    #@1f
    .line 32
    if-nez v4, :cond_2

    .line 33
    #@21
    .line 34
    instance-of v5, v3, Ljava/util/ArrayList;

    .line 35
    #@23
    .line 36
    if-nez v5, :cond_2

    .line 37
    #@25
    .line 38
    instance-of v5, v3, Landroid/os/Bundle;

    .line 39
    #@27
    .line 40
    if-eqz v5, :cond_1

    .line 41
    #@29
    .line 42
    goto :goto_1

    #@2a
    .line 43
    :cond_1
    if-eqz v3, :cond_0

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :cond_2
    :goto_1
    if-eqz p0, :cond_0

    .line 50
    #@32
    .line 51
    new-instance v5, Ljava/util/ArrayList;

    .line 52
    #@34
    .line 53
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    #@37
    .line 56
    const/4 v6, 0x0

    #@38
    .line 57
    if-eqz v4, :cond_4

    .line 58
    #@3a
    .line 59
    check-cast v3, [Landroid/os/Parcelable;

    .line 60
    #@3c
    .line 61
    array-length v4, v3

    #@3d
    .line 62
    const/4 v7, 0x0

    #@3e
    .line 63
    :goto_2
    if-ge v7, v4, :cond_7

    .line 64
    #@40
    .line 65
    aget-object v8, v3, v7

    .line 66
    #@42
    .line 67
    instance-of v9, v8, Landroid/os/Bundle;

    .line 68
    #@44
    .line 69
    if-eqz v9, :cond_3

    .line 70
    #@46
    .line 71
    check-cast v8, Landroid/os/Bundle;

    .line 72
    #@48
    .line 73
    invoke-static {v6, v8}, Lax/bd/e9;->T(ZLandroid/os/Bundle;)Ljava/util/HashMap;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v8

    #@4c
    .line 77
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    #@4f
    .line 80
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 81
    #@51
    .line 82
    goto :goto_2

    #@52
    .line 83
    :cond_4
    instance-of v4, v3, Ljava/util/ArrayList;

    .line 84
    #@54
    .line 85
    if-eqz v4, :cond_6

    .line 86
    #@56
    .line 87
    check-cast v3, Ljava/util/ArrayList;

    .line 88
    #@58
    .line 89
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 90
    .line 91
    #@5b
    .line 92
    move-result v4

    #@5c
    .line 93
    const/4 v7, 0x0

    #@5d
    .line 94
    :goto_3
    if-ge v7, v4, :cond_7

    .line 95
    #@5f
    .line 96
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v8

    #@63
    .line 100
    instance-of v9, v8, Landroid/os/Bundle;

    .line 101
    #@65
    .line 102
    if-eqz v9, :cond_5

    .line 103
    #@67
    .line 104
    check-cast v8, Landroid/os/Bundle;

    .line 105
    #@69
    .line 106
    invoke-static {v6, v8}, Lax/bd/e9;->T(ZLandroid/os/Bundle;)Ljava/util/HashMap;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object v8

    #@6d
    .line 110
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    #@70
    .line 113
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 114
    #@72
    .line 115
    goto :goto_3

    #@73
    .line 116
    :cond_6
    instance-of v4, v3, Landroid/os/Bundle;

    .line 117
    #@75
    .line 118
    if-eqz v4, :cond_7

    .line 119
    #@77
    .line 120
    check-cast v3, Landroid/os/Bundle;

    .line 121
    #@79
    .line 122
    invoke-static {v6, v3}, Lax/bd/e9;->T(ZLandroid/os/Bundle;)Ljava/util/HashMap;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v3

    #@7d
    .line 126
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    #@80
    .line 129
    :cond_7
    invoke-virtual {v0, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    #@83
    .line 132
    goto :goto_0

    #@84
    .line 133
    :cond_8
    return-object v0
.end method

.method public static m(Lax/xc/b;)Lax/bd/h0;
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/xc/b;->c:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    invoke-static {v0, v1}, Lax/bd/e9;->n(Ljava/util/Map;Z)Landroid/os/Bundle;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    const-string v1, "_o"

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v2

    #@d
    .line 14
    if-eqz v2, :cond_0

    .line 15
    #@f
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    if-eqz v1, :cond_0

    .line 21
    #@15
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v1

    #@19
    .line 26
    :goto_0
    move-object v5, v1

    #@1a
    .line 27
    goto :goto_1

    #@1b
    .line 28
    :cond_0
    const-string v1, "app"

    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :goto_1
    iget-object v1, p0, Lax/xc/b;->a:Ljava/lang/String;

    .line 32
    #@20
    .line 33
    sget-object v2, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 34
    #@22
    .line 35
    sget-object v3, Lax/bd/m4;->Z:[Ljava/lang/String;

    .line 36
    #@24
    .line 37
    invoke-static {v1, v2, v3}, Lax/bd/k0;->l(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v1

    #@28
    .line 41
    if-nez v1, :cond_1

    .line 42
    #@2a
    .line 43
    iget-object v1, p0, Lax/xc/b;->a:Ljava/lang/String;

    .line 44
    #@2c
    .line 45
    :cond_1
    move-object v3, v1

    #@2d
    .line 46
    new-instance v2, Lax/bd/h0;

    .line 47
    #@2f
    .line 48
    new-instance v4, Lax/bd/f0;

    .line 49
    #@31
    .line 50
    invoke-direct {v4, v0}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 51
    .line 52
    #@34
    .line 53
    iget-wide v6, p0, Lax/xc/b;->b:J

    .line 54
    #@36
    .line 55
    invoke-direct/range {v2 .. v7}, Lax/bd/h0;-><init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V

    .line 56
    .line 57
    #@39
    .line 58
    return-object v2
.end method

.method public static n(Ljava/util/Map;Z)Landroid/os/Bundle;
    .locals 9

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v2

    #@11
    .line 18
    if-eqz v2, :cond_6

    .line 19
    #@13
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v2

    #@17
    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    #@19
    .line 26
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v3

    #@1d
    .line 30
    if-nez v3, :cond_1

    .line 31
    #@1f
    .line 32
    const/4 v3, 0x0

    #@20
    .line 33
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_1
    instance-of v4, v3, Ljava/lang/Long;

    .line 38
    #@26
    .line 39
    if-eqz v4, :cond_2

    .line 40
    #@28
    .line 41
    check-cast v3, Ljava/lang/Long;

    .line 42
    #@2a
    .line 43
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-wide v3

    #@2e
    .line 47
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 48
    .line 49
    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :cond_2
    instance-of v4, v3, Ljava/lang/Double;

    .line 52
    #@34
    .line 53
    if-eqz v4, :cond_3

    .line 54
    #@36
    .line 55
    check-cast v3, Ljava/lang/Double;

    .line 56
    #@38
    .line 57
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-wide v3

    #@3c
    .line 61
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 62
    .line 63
    #@3f
    .line 64
    goto :goto_0

    #@40
    .line 65
    :cond_3
    instance-of v4, v3, Ljava/util/ArrayList;

    .line 66
    #@42
    .line 67
    if-eqz v4, :cond_5

    .line 68
    #@44
    .line 69
    if-eqz p1, :cond_0

    .line 70
    #@46
    .line 71
    check-cast v3, Ljava/util/ArrayList;

    .line 72
    #@48
    .line 73
    new-instance v4, Ljava/util/ArrayList;

    .line 74
    #@4a
    .line 75
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    #@4d
    .line 78
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 79
    .line 80
    #@50
    .line 81
    move-result v5

    #@51
    .line 82
    const/4 v6, 0x0

    #@52
    .line 83
    const/4 v7, 0x0

    #@53
    .line 84
    :goto_1
    if-ge v7, v5, :cond_4

    .line 85
    #@55
    .line 86
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v8

    #@59
    .line 90
    check-cast v8, Ljava/util/Map;

    .line 91
    #@5b
    .line 92
    invoke-static {v8, v6}, Lax/bd/e9;->n(Ljava/util/Map;Z)Landroid/os/Bundle;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v8

    #@5f
    .line 96
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    #@62
    .line 99
    add-int/lit8 v7, v7, 0x1

    .line 100
    #@64
    .line 101
    goto :goto_1

    #@65
    .line 102
    :cond_4
    new-array v3, v6, [Landroid/os/Parcelable;

    .line 103
    #@67
    .line 104
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v3

    #@6b
    .line 108
    check-cast v3, [Landroid/os/Parcelable;

    .line 109
    #@6d
    .line 110
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 111
    .line 112
    #@70
    .line 113
    goto :goto_0

    #@71
    .line 114
    :cond_5
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v3

    #@75
    .line 118
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    #@78
    .line 121
    goto :goto_0

    #@79
    .line 122
    :cond_6
    return-object v0
.end method

.method public static final o(Lax/xc/j5;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/j5;->l()Ljava/util/List;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v2

    #@9
    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    #@b
    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v2

    #@f
    .line 16
    check-cast v2, Lax/xc/n5;

    .line 17
    #@11
    .line 18
    invoke-virtual {v2}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v2

    #@15
    .line 22
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v2

    #@19
    .line 26
    if-eqz v2, :cond_0

    .line 27
    #@1b
    .line 28
    goto :goto_1

    #@1c
    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_1
    const/4 v1, -0x1

    #@20
    .line 33
    :goto_1
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    invoke-virtual {v0, p1}, Lax/xc/m5;->l(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-wide p1

    #@2b
    .line 44
    invoke-virtual {v0, p1, p2}, Lax/xc/m5;->n(J)V

    .line 45
    .line 46
    #@2e
    .line 47
    if-ltz v1, :cond_2

    .line 48
    #@30
    .line 49
    invoke-virtual {p0}, Lax/xc/c9;->g()V

    .line 50
    .line 51
    #@33
    .line 52
    iget-object p0, p0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 53
    #@35
    .line 54
    check-cast p0, Lax/xc/k5;

    .line 55
    #@37
    .line 56
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object p1

    #@3b
    .line 60
    check-cast p1, Lax/xc/n5;

    .line 61
    #@3d
    .line 62
    invoke-virtual {p0, v1, p1}, Lax/xc/k5;->B(ILax/xc/n5;)V

    .line 63
    .line 64
    #@40
    .line 65
    return-void

    #@41
    .line 66
    :cond_2
    invoke-virtual {p0, v0}, Lax/xc/j5;->o(Lax/xc/m5;)V

    .line 67
    .line 68
    #@44
    .line 69
    return-void
.end method

.method public static final p(Ljava/util/List;)Landroid/os/Bundle;
    .locals 5

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p0

    #@9
    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v1

    #@d
    .line 14
    if-eqz v1, :cond_4

    .line 15
    #@f
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v1

    #@13
    .line 20
    check-cast v1, Lax/xc/n5;

    .line 21
    #@15
    .line 22
    invoke-virtual {v1}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v2

    #@19
    .line 26
    invoke-virtual {v1}, Lax/xc/n5;->y()Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v3

    #@1d
    .line 30
    if-eqz v3, :cond_1

    .line 31
    #@1f
    .line 32
    invoke-virtual {v1}, Lax/xc/n5;->z()D

    .line 33
    .line 34
    #@22
    .line 35
    move-result-wide v3

    #@23
    .line 36
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 37
    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_1
    invoke-virtual {v1}, Lax/xc/n5;->w()Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v3

    #@2b
    .line 44
    if-eqz v3, :cond_2

    .line 45
    #@2d
    .line 46
    invoke-virtual {v1}, Lax/xc/n5;->x()F

    .line 47
    .line 48
    #@30
    .line 49
    move-result v1

    #@31
    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 51
    .line 52
    #@34
    .line 53
    goto :goto_0

    #@35
    .line 54
    :cond_2
    invoke-virtual {v1}, Lax/xc/n5;->s()Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v3

    #@39
    .line 58
    if-eqz v3, :cond_3

    .line 59
    #@3b
    .line 60
    invoke-virtual {v1}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v1

    #@3f
    .line 64
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    goto :goto_0

    #@43
    .line 68
    :cond_3
    invoke-virtual {v1}, Lax/xc/n5;->u()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v3

    #@47
    .line 72
    if-eqz v3, :cond_0

    .line 73
    #@49
    .line 74
    invoke-virtual {v1}, Lax/xc/n5;->v()J

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-wide v3

    #@4d
    .line 78
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 79
    .line 80
    #@50
    .line 81
    goto :goto_0

    #@51
    .line 82
    :cond_4
    return-object v0
.end method

.method public static final q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/k5;->q()Ljava/util/List;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p0

    #@8
    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    if-eqz v0, :cond_1

    .line 14
    #@e
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    check-cast v0, Lax/xc/n5;

    .line 20
    #@14
    .line 21
    invoke-virtual {v0}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1

    #@18
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v1

    #@1c
    .line 29
    if-eqz v1, :cond_0

    .line 30
    #@1e
    .line 31
    return-object v0

    #@1f
    .line 32
    :cond_1
    const/4 p0, 0x0

    #@20
    .line 33
    return-object p0
.end method

.method public static final r(Lax/xc/k5;Ljava/lang/String;)Ljava/io/Serializable;
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/bd/e9;->q(Lax/xc/k5;Ljava/lang/String;)Lax/xc/n5;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    if-nez p0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 p0, 0x0

    #@7
    .line 8
    return-object p0

    #@8
    .line 9
    :cond_0
    invoke-static {p0}, Lax/bd/e9;->x(Lax/xc/n5;)Ljava/io/Serializable;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    return-object p0
.end method

.method public static final u(Ljava/lang/StringBuilder;I)V
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    if-ge v0, p1, :cond_0

    .line 3
    #@3
    .line 4
    const-string v1, "  "

    .line 5
    #@5
    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    return-void
.end method

.method public static final v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V
    .locals 0

    #@0
    .line 1
    invoke-interface {p3, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p3

    #@4
    .line 5
    if-nez p3, :cond_1

    .line 6
    #@6
    .line 7
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result p3

    #@a
    .line 11
    if-eqz p3, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 15
    .line 16
    #@10
    .line 17
    :cond_1
    :goto_0
    return-void
.end method

.method public static final w(ZZZ)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    #@7
    .line 8
    const-string p0, "Dynamic "

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    #@e
    .line 15
    const-string p0, "Sequence "

    .line 16
    #@10
    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    #@13
    .line 20
    :cond_1
    if-eqz p2, :cond_2

    .line 21
    #@15
    .line 22
    const-string p0, "Session-Scoped "

    .line 23
    #@17
    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    #@1a
    .line 27
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p0

    #@1e
    .line 31
    return-object p0
.end method

.method public static final x(Lax/xc/n5;)Ljava/io/Serializable;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/n5;->s()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p0

    #@a
    .line 11
    return-object p0

    #@b
    .line 12
    :cond_0
    invoke-virtual {p0}, Lax/xc/n5;->u()Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v0

    #@f
    .line 16
    if-eqz v0, :cond_1

    .line 17
    #@11
    .line 18
    invoke-virtual {p0}, Lax/xc/n5;->v()J

    .line 19
    .line 20
    #@14
    .line 21
    move-result-wide v0

    #@15
    .line 22
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p0

    #@19
    .line 26
    return-object p0

    #@1a
    .line 27
    :cond_1
    invoke-virtual {p0}, Lax/xc/n5;->y()Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-eqz v0, :cond_2

    .line 32
    #@20
    .line 33
    invoke-virtual {p0}, Lax/xc/n5;->z()D

    .line 34
    .line 35
    #@23
    .line 36
    move-result-wide v0

    #@24
    .line 37
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p0

    #@28
    .line 41
    return-object p0

    #@29
    .line 42
    :cond_2
    invoke-virtual {p0}, Lax/xc/n5;->B()I

    .line 43
    .line 44
    #@2c
    .line 45
    move-result v0

    #@2d
    .line 46
    if-lez v0, :cond_3

    .line 47
    #@2f
    .line 48
    invoke-virtual {p0}, Lax/xc/n5;->A()Ljava/util/List;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p0

    #@33
    .line 52
    check-cast p0, Lax/xc/m9;

    .line 53
    #@35
    .line 54
    invoke-static {p0}, Lax/bd/e9;->S(Lax/xc/m9;)[Landroid/os/Bundle;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p0

    #@39
    .line 58
    return-object p0

    #@3a
    .line 59
    :cond_3
    const/4 p0, 0x0

    #@3b
    .line 60
    return-object p0
.end method

.method public static final y(Landroid/net/Uri$Builder;[Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Set;)V
    .locals 5

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    :goto_0
    array-length v2, p1

    #@3
    .line 4
    if-ge v1, v2, :cond_1

    .line 5
    #@5
    .line 6
    aget-object v2, p1, v1

    .line 7
    #@7
    .line 8
    const-string v3, ","

    .line 9
    #@9
    .line 10
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v2

    #@d
    .line 14
    aget-object v3, v2, v0

    .line 15
    #@f
    .line 16
    array-length v4, v2

    #@10
    .line 17
    add-int/lit8 v4, v4, -0x1

    .line 18
    #@12
    .line 19
    aget-object v2, v2, v4

    .line 20
    #@14
    .line 21
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v3

    #@18
    .line 25
    if-eqz v3, :cond_0

    .line 26
    #@1a
    .line 27
    invoke-static {p0, v2, v3, p3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 28
    .line 29
    #@1d
    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :cond_1
    return-void
.end method

.method public static final z(Ljava/lang/StringBuilder;Ljava/lang/String;Lax/xc/z5;)V
    .locals 10

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    const/4 v0, 0x3

    #@4
    .line 5
    invoke-static {p0, v0}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    #@a
    .line 11
    const-string p1, " {\n"

    .line 12
    #@c
    .line 13
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {p2}, Lax/xc/z5;->t()I

    .line 17
    .line 18
    #@12
    .line 19
    move-result p1

    #@13
    .line 20
    const/16 v1, 0xa

    .line 21
    #@15
    .line 22
    const/4 v2, 0x4

    #@16
    .line 23
    const-string v3, ", "

    .line 24
    #@18
    .line 25
    const/4 v4, 0x0

    #@19
    .line 26
    if-eqz p1, :cond_3

    .line 27
    #@1b
    .line 28
    invoke-static {p0, v2}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 29
    .line 30
    #@1e
    .line 31
    const-string p1, "results: "

    .line 32
    #@20
    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {p2}, Lax/xc/z5;->s()Ljava/util/List;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p1

    #@27
    .line 40
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object p1

    #@2b
    .line 44
    const/4 v5, 0x0

    #@2c
    .line 45
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v6

    #@30
    .line 49
    if-eqz v6, :cond_2

    .line 50
    #@32
    .line 51
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v6

    #@36
    .line 55
    check-cast v6, Ljava/lang/Long;

    .line 56
    #@38
    .line 57
    add-int/lit8 v7, v5, 0x1

    .line 58
    #@3a
    .line 59
    if-eqz v5, :cond_1

    .line 60
    #@3c
    .line 61
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    #@3f
    .line 64
    :cond_1
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    #@42
    .line 67
    move v5, v7

    #@43
    .line 68
    goto :goto_0

    #@44
    .line 69
    :cond_2
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    #@47
    .line 72
    :cond_3
    invoke-virtual {p2}, Lax/xc/z5;->r()I

    .line 73
    .line 74
    #@4a
    .line 75
    move-result p1

    #@4b
    .line 76
    if-eqz p1, :cond_6

    .line 77
    #@4d
    .line 78
    invoke-static {p0, v2}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 79
    .line 80
    #@50
    .line 81
    const-string p1, "status: "

    .line 82
    #@52
    .line 83
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    #@55
    .line 86
    invoke-virtual {p2}, Lax/xc/z5;->q()Ljava/util/List;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object p1

    #@59
    .line 90
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object p1

    #@5d
    .line 94
    const/4 v5, 0x0

    #@5e
    .line 95
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    #@61
    .line 98
    move-result v6

    #@62
    .line 99
    if-eqz v6, :cond_5

    .line 100
    #@64
    .line 101
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v6

    #@68
    .line 105
    check-cast v6, Ljava/lang/Long;

    .line 106
    #@6a
    .line 107
    add-int/lit8 v7, v5, 0x1

    .line 108
    #@6c
    .line 109
    if-eqz v5, :cond_4

    .line 110
    #@6e
    .line 111
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    #@71
    .line 114
    :cond_4
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    #@74
    .line 117
    move v5, v7

    #@75
    .line 118
    goto :goto_1

    #@76
    .line 119
    :cond_5
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    #@79
    .line 122
    :cond_6
    invoke-virtual {p2}, Lax/xc/z5;->v()I

    .line 123
    .line 124
    #@7c
    .line 125
    move-result p1

    #@7d
    .line 126
    const-string v1, "}\n"

    .line 127
    #@7f
    .line 128
    const/4 v5, 0x0

    #@80
    .line 129
    if-eqz p1, :cond_b

    .line 130
    #@82
    .line 131
    invoke-static {p0, v2}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 132
    .line 133
    #@85
    .line 134
    const-string p1, "dynamic_filter_timestamps: {"

    .line 135
    #@87
    .line 136
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    #@8a
    .line 139
    invoke-virtual {p2}, Lax/xc/z5;->u()Lax/xc/m9;

    .line 140
    .line 141
    #@8d
    .line 142
    move-result-object p1

    #@8e
    .line 143
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    #@91
    .line 146
    move-result-object p1

    #@92
    .line 147
    const/4 v6, 0x0

    #@93
    .line 148
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    #@96
    .line 151
    move-result v7

    #@97
    .line 152
    if-eqz v7, :cond_a

    .line 153
    #@99
    .line 154
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    #@9c
    .line 157
    move-result-object v7

    #@9d
    .line 158
    check-cast v7, Lax/xc/i5;

    .line 159
    #@9f
    .line 160
    add-int/lit8 v8, v6, 0x1

    .line 161
    #@a1
    .line 162
    if-eqz v6, :cond_7

    .line 163
    #@a3
    .line 164
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    #@a6
    .line 167
    :cond_7
    invoke-virtual {v7}, Lax/xc/i5;->q()Z

    .line 168
    .line 169
    #@a9
    .line 170
    move-result v6

    #@aa
    .line 171
    if-eqz v6, :cond_8

    .line 172
    #@ac
    .line 173
    invoke-virtual {v7}, Lax/xc/i5;->r()I

    .line 174
    .line 175
    #@af
    .line 176
    move-result v6

    #@b0
    .line 177
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    #@b3
    .line 180
    move-result-object v6

    #@b4
    .line 181
    goto :goto_3

    #@b5
    .line 182
    :cond_8
    move-object v6, v5

    #@b6
    .line 183
    :goto_3
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    #@b9
    .line 186
    const-string v6, ":"

    .line 187
    #@bb
    .line 188
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    #@be
    .line 191
    invoke-virtual {v7}, Lax/xc/i5;->s()Z

    .line 192
    .line 193
    #@c1
    .line 194
    move-result v6

    #@c2
    .line 195
    if-eqz v6, :cond_9

    .line 196
    #@c4
    .line 197
    invoke-virtual {v7}, Lax/xc/i5;->t()J

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-wide v6

    #@c8
    .line 201
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 202
    .line 203
    #@cb
    .line 204
    move-result-object v6

    #@cc
    .line 205
    goto :goto_4

    #@cd
    .line 206
    :cond_9
    move-object v6, v5

    #@ce
    .line 207
    :goto_4
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    #@d1
    .line 210
    move v6, v8

    #@d2
    .line 211
    goto :goto_2

    #@d3
    .line 212
    :cond_a
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    #@d6
    .line 215
    :cond_b
    invoke-virtual {p2}, Lax/xc/z5;->x()I

    .line 216
    .line 217
    #@d9
    .line 218
    move-result p1

    #@da
    .line 219
    if-eqz p1, :cond_11

    .line 220
    #@dc
    .line 221
    invoke-static {p0, v2}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 222
    .line 223
    #@df
    .line 224
    const-string p1, "sequence_filter_timestamps: {"

    .line 225
    #@e1
    .line 226
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    #@e4
    .line 229
    invoke-virtual {p2}, Lax/xc/z5;->w()Ljava/util/List;

    .line 230
    .line 231
    #@e7
    .line 232
    move-result-object p1

    #@e8
    .line 233
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    #@eb
    .line 236
    move-result-object p1

    #@ec
    .line 237
    const/4 p2, 0x0

    #@ed
    .line 238
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 239
    .line 240
    #@f0
    .line 241
    move-result v2

    #@f1
    .line 242
    if-eqz v2, :cond_10

    .line 243
    #@f3
    .line 244
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 245
    .line 246
    #@f6
    .line 247
    move-result-object v2

    #@f7
    .line 248
    check-cast v2, Lax/xc/b6;

    .line 249
    #@f9
    .line 250
    add-int/lit8 v6, p2, 0x1

    .line 251
    #@fb
    .line 252
    if-eqz p2, :cond_c

    .line 253
    #@fd
    .line 254
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    #@100
    .line 257
    :cond_c
    invoke-virtual {v2}, Lax/xc/b6;->q()Z

    .line 258
    .line 259
    #@103
    .line 260
    move-result p2

    #@104
    .line 261
    if-eqz p2, :cond_d

    .line 262
    #@106
    .line 263
    invoke-virtual {v2}, Lax/xc/b6;->r()I

    .line 264
    .line 265
    #@109
    .line 266
    move-result p2

    #@10a
    .line 267
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    #@10d
    .line 270
    move-result-object p2

    #@10e
    .line 271
    goto :goto_6

    #@10f
    .line 272
    :cond_d
    move-object p2, v5

    #@110
    .line 273
    :goto_6
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    #@113
    .line 276
    const-string p2, ": ["

    .line 277
    #@115
    .line 278
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    #@118
    .line 281
    invoke-virtual {v2}, Lax/xc/b6;->s()Ljava/util/List;

    .line 282
    .line 283
    #@11b
    .line 284
    move-result-object p2

    #@11c
    .line 285
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 286
    .line 287
    #@11f
    .line 288
    move-result-object p2

    #@120
    .line 289
    const/4 v2, 0x0

    #@121
    .line 290
    :goto_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    .line 292
    #@124
    .line 293
    move-result v7

    #@125
    .line 294
    if-eqz v7, :cond_f

    .line 295
    #@127
    .line 296
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    #@12a
    .line 299
    move-result-object v7

    #@12b
    .line 300
    check-cast v7, Ljava/lang/Long;

    .line 301
    #@12d
    .line 302
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 303
    .line 304
    #@130
    .line 305
    move-result-wide v7

    #@131
    .line 306
    add-int/lit8 v9, v2, 0x1

    .line 307
    #@133
    .line 308
    if-eqz v2, :cond_e

    .line 309
    #@135
    .line 310
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    #@138
    .line 313
    :cond_e
    invoke-virtual {p0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    #@13b
    .line 316
    move v2, v9

    #@13c
    .line 317
    goto :goto_7

    #@13d
    .line 318
    :cond_f
    const-string p2, "]"

    .line 319
    #@13f
    .line 320
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    #@142
    .line 323
    move p2, v6

    #@143
    .line 324
    goto :goto_5

    #@144
    .line 325
    :cond_10
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    #@147
    .line 328
    :cond_11
    invoke-static {p0, v0}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 329
    .line 330
    #@14a
    .line 331
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    #@14d
    .line 334
    return-void
.end method


# virtual methods
.method public final C(Lax/xc/h6;Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/xc/i6;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Lax/xc/i6;->F()V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 12
    .line 13
    #@d
    .line 14
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 15
    #@f
    .line 16
    check-cast v0, Lax/xc/i6;

    .line 17
    #@11
    .line 18
    invoke-virtual {v0}, Lax/xc/i6;->H()V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 25
    #@19
    .line 26
    check-cast v0, Lax/xc/i6;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v0}, Lax/xc/i6;->J()V

    .line 29
    .line 30
    #@1e
    .line 31
    instance-of v0, p2, Ljava/lang/String;

    .line 32
    #@20
    .line 33
    if-eqz v0, :cond_0

    .line 34
    #@22
    .line 35
    check-cast p2, Ljava/lang/String;

    .line 36
    #@24
    .line 37
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 41
    #@29
    .line 42
    check-cast p1, Lax/xc/i6;

    .line 43
    #@2b
    .line 44
    invoke-virtual {p1, p2}, Lax/xc/i6;->E(Ljava/lang/String;)V

    .line 45
    .line 46
    #@2e
    .line 47
    return-void

    #@2f
    .line 48
    :cond_0
    instance-of v0, p2, Ljava/lang/Long;

    .line 49
    #@31
    .line 50
    if-eqz v0, :cond_1

    .line 51
    #@33
    .line 52
    check-cast p2, Ljava/lang/Long;

    .line 53
    #@35
    .line 54
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 55
    .line 56
    #@38
    .line 57
    move-result-wide v0

    #@39
    .line 58
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 62
    #@3e
    .line 63
    check-cast p1, Lax/xc/i6;

    .line 64
    #@40
    .line 65
    invoke-virtual {p1, v0, v1}, Lax/xc/i6;->G(J)V

    .line 66
    .line 67
    #@43
    .line 68
    return-void

    #@44
    .line 69
    :cond_1
    instance-of v0, p2, Ljava/lang/Double;

    .line 70
    #@46
    .line 71
    if-eqz v0, :cond_2

    .line 72
    #@48
    .line 73
    check-cast p2, Ljava/lang/Double;

    .line 74
    #@4a
    .line 75
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-wide v0

    #@4e
    .line 79
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 80
    .line 81
    #@51
    .line 82
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 83
    #@53
    .line 84
    check-cast p1, Lax/xc/i6;

    .line 85
    #@55
    .line 86
    invoke-virtual {p1, v0, v1}, Lax/xc/i6;->I(D)V

    .line 87
    .line 88
    #@58
    .line 89
    return-void

    #@59
    .line 90
    :cond_2
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 91
    #@5b
    .line 92
    check-cast p1, Lax/bd/d3;

    .line 93
    #@5d
    .line 94
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 95
    #@5f
    .line 96
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 97
    .line 98
    #@62
    .line 99
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 100
    #@64
    .line 101
    const-string v0, "Ignoring invalid (type) user attribute value"

    .line 102
    #@66
    .line 103
    invoke-virtual {p1, p2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    #@69
    .line 106
    return-void
.end method

.method public final D(Lax/xc/m5;Ljava/lang/Object;)V
    .locals 10

    #@0
    .line 1
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/xc/n5;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Lax/xc/n5;->F()V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 12
    .line 13
    #@d
    .line 14
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 15
    #@f
    .line 16
    check-cast v0, Lax/xc/n5;

    .line 17
    #@11
    .line 18
    invoke-virtual {v0}, Lax/xc/n5;->H()V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 25
    #@19
    .line 26
    check-cast v0, Lax/xc/n5;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v0}, Lax/xc/n5;->J()V

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v0, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 35
    #@23
    .line 36
    check-cast v0, Lax/xc/n5;

    .line 37
    #@25
    .line 38
    invoke-virtual {v0}, Lax/xc/n5;->M()V

    .line 39
    .line 40
    #@28
    .line 41
    instance-of v0, p2, Ljava/lang/String;

    .line 42
    #@2a
    .line 43
    if-eqz v0, :cond_0

    .line 44
    #@2c
    .line 45
    check-cast p2, Ljava/lang/String;

    .line 46
    #@2e
    .line 47
    invoke-virtual {p1, p2}, Lax/xc/m5;->m(Ljava/lang/String;)V

    .line 48
    .line 49
    #@31
    .line 50
    return-void

    #@32
    .line 51
    :cond_0
    instance-of v0, p2, Ljava/lang/Long;

    .line 52
    #@34
    .line 53
    if-eqz v0, :cond_1

    .line 54
    #@36
    .line 55
    check-cast p2, Ljava/lang/Long;

    .line 56
    #@38
    .line 57
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-wide v0

    #@3c
    .line 61
    invoke-virtual {p1, v0, v1}, Lax/xc/m5;->n(J)V

    .line 62
    .line 63
    #@3f
    .line 64
    return-void

    #@40
    .line 65
    :cond_1
    instance-of v0, p2, Ljava/lang/Double;

    .line 66
    #@42
    .line 67
    if-eqz v0, :cond_2

    .line 68
    #@44
    .line 69
    check-cast p2, Ljava/lang/Double;

    .line 70
    #@46
    .line 71
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 72
    .line 73
    #@49
    .line 74
    move-result-wide v0

    #@4a
    .line 75
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 76
    .line 77
    #@4d
    .line 78
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 79
    #@4f
    .line 80
    check-cast p1, Lax/xc/n5;

    .line 81
    #@51
    .line 82
    invoke-virtual {p1, v0, v1}, Lax/xc/n5;->I(D)V

    .line 83
    .line 84
    #@54
    .line 85
    return-void

    #@55
    .line 86
    :cond_2
    instance-of v0, p2, [Landroid/os/Bundle;

    .line 87
    #@57
    .line 88
    if-eqz v0, :cond_a

    .line 89
    #@59
    .line 90
    check-cast p2, [Landroid/os/Bundle;

    .line 91
    #@5b
    .line 92
    new-instance v0, Ljava/util/ArrayList;

    .line 93
    #@5d
    .line 94
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    #@60
    .line 97
    array-length v1, p2

    #@61
    .line 98
    const/4 v2, 0x0

    #@62
    .line 99
    :goto_0
    if-ge v2, v1, :cond_9

    .line 100
    #@64
    .line 101
    aget-object v3, p2, v2

    .line 102
    #@66
    .line 103
    if-nez v3, :cond_3

    .line 104
    #@68
    .line 105
    goto/16 :goto_3

    .line 106
    #@6a
    .line 107
    :cond_3
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-object v4

    #@6e
    .line 111
    invoke-virtual {v3}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v5

    #@72
    .line 115
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v5

    #@76
    .line 119
    :cond_4
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    #@79
    .line 122
    move-result v6

    #@7a
    .line 123
    if-eqz v6, :cond_7

    .line 124
    #@7c
    .line 125
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object v6

    #@80
    .line 129
    check-cast v6, Ljava/lang/String;

    .line 130
    #@82
    .line 131
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v7

    #@86
    .line 135
    invoke-virtual {v7, v6}, Lax/xc/m5;->l(Ljava/lang/String;)V

    .line 136
    .line 137
    #@89
    .line 138
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 139
    .line 140
    #@8c
    .line 141
    move-result-object v6

    #@8d
    .line 142
    instance-of v8, v6, Ljava/lang/Long;

    .line 143
    #@8f
    .line 144
    if-eqz v8, :cond_5

    .line 145
    #@91
    .line 146
    check-cast v6, Ljava/lang/Long;

    .line 147
    #@93
    .line 148
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 149
    .line 150
    #@96
    .line 151
    move-result-wide v8

    #@97
    .line 152
    invoke-virtual {v7, v8, v9}, Lax/xc/m5;->n(J)V

    .line 153
    .line 154
    #@9a
    .line 155
    goto :goto_2

    #@9b
    .line 156
    :cond_5
    instance-of v8, v6, Ljava/lang/String;

    .line 157
    #@9d
    .line 158
    if-eqz v8, :cond_6

    .line 159
    #@9f
    .line 160
    check-cast v6, Ljava/lang/String;

    .line 161
    #@a1
    .line 162
    invoke-virtual {v7, v6}, Lax/xc/m5;->m(Ljava/lang/String;)V

    .line 163
    .line 164
    #@a4
    .line 165
    goto :goto_2

    #@a5
    .line 166
    :cond_6
    instance-of v8, v6, Ljava/lang/Double;

    .line 167
    #@a7
    .line 168
    if-eqz v8, :cond_4

    .line 169
    #@a9
    .line 170
    check-cast v6, Ljava/lang/Double;

    .line 171
    #@ab
    .line 172
    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    .line 173
    .line 174
    #@ae
    .line 175
    move-result-wide v8

    #@af
    .line 176
    invoke-virtual {v7}, Lax/xc/c9;->g()V

    .line 177
    .line 178
    #@b2
    .line 179
    iget-object v6, v7, Lax/xc/c9;->X:Lax/xc/g9;

    .line 180
    #@b4
    .line 181
    check-cast v6, Lax/xc/n5;

    .line 182
    #@b6
    .line 183
    invoke-virtual {v6, v8, v9}, Lax/xc/n5;->I(D)V

    .line 184
    .line 185
    #@b9
    .line 186
    :goto_2
    invoke-virtual {v4}, Lax/xc/c9;->g()V

    .line 187
    .line 188
    #@bc
    .line 189
    iget-object v6, v4, Lax/xc/c9;->X:Lax/xc/g9;

    .line 190
    #@be
    .line 191
    check-cast v6, Lax/xc/n5;

    .line 192
    #@c0
    .line 193
    invoke-virtual {v7}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-object v7

    #@c4
    .line 197
    check-cast v7, Lax/xc/n5;

    .line 198
    #@c6
    .line 199
    invoke-virtual {v6, v7}, Lax/xc/n5;->K(Lax/xc/n5;)V

    .line 200
    .line 201
    #@c9
    .line 202
    goto :goto_1

    #@ca
    .line 203
    :cond_7
    iget-object v3, v4, Lax/xc/c9;->X:Lax/xc/g9;

    .line 204
    #@cc
    .line 205
    check-cast v3, Lax/xc/n5;

    .line 206
    #@ce
    .line 207
    invoke-virtual {v3}, Lax/xc/n5;->B()I

    .line 208
    .line 209
    #@d1
    .line 210
    move-result v3

    #@d2
    .line 211
    if-lez v3, :cond_8

    .line 212
    #@d4
    .line 213
    invoke-virtual {v4}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 214
    .line 215
    #@d7
    .line 216
    move-result-object v3

    #@d8
    .line 217
    check-cast v3, Lax/xc/n5;

    .line 218
    #@da
    .line 219
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    #@dd
    .line 222
    :cond_8
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 223
    #@df
    .line 224
    goto :goto_0

    #@e0
    .line 225
    :cond_9
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 226
    .line 227
    #@e3
    .line 228
    iget-object p1, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 229
    #@e5
    .line 230
    check-cast p1, Lax/xc/n5;

    .line 231
    #@e7
    .line 232
    invoke-virtual {p1, v0}, Lax/xc/n5;->L(Ljava/util/ArrayList;)V

    .line 233
    .line 234
    #@ea
    .line 235
    return-void

    #@eb
    .line 236
    :cond_a
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 237
    #@ed
    .line 238
    check-cast p1, Lax/bd/d3;

    .line 239
    #@ef
    .line 240
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 241
    #@f1
    .line 242
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 243
    .line 244
    #@f4
    .line 245
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 246
    #@f6
    .line 247
    const-string v0, "Ignoring invalid (type) event param value"

    .line 248
    #@f8
    .line 249
    invoke-virtual {p1, p2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    #@fb
    .line 252
    return-void
.end method

.method public final E(Ljava/lang/String;Lax/xc/t5;Lax/xc/j5;Ljava/lang/String;)Lax/bd/c8;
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
    invoke-static {}, Lax/xc/fd;->a()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v3, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v3, Lax/bd/d3;

    .line 13
    #@d
    .line 14
    iget-object v4, v3, Lax/bd/d3;->Z:Lax/bd/l;

    .line 15
    #@f
    .line 16
    sget-object v5, Lax/bd/a1;->Q0:Lax/bd/z0;

    .line 17
    #@11
    .line 18
    invoke-virtual {v4, v1, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v5

    #@15
    .line 22
    const/4 v6, 0x0

    #@16
    .line 23
    if-eqz v5, :cond_1b

    .line 24
    #@18
    .line 25
    iget-object v3, v3, Lax/bd/d3;->t0:Lax/nc/c;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    #@20
    .line 33
    move-result-wide v7

    #@21
    .line 34
    sget-object v3, Lax/bd/a1;->v0:Lax/bd/z0;

    .line 35
    #@23
    .line 36
    invoke-virtual {v4, v1, v3}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v3

    #@27
    .line 40
    const-string v5, ","

    .line 41
    #@29
    .line 42
    invoke-virtual {v3, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v3

    #@2d
    .line 46
    new-instance v5, Ljava/util/HashSet;

    .line 47
    #@2f
    .line 48
    array-length v9, v3

    #@30
    .line 49
    invoke-direct {v5, v9}, Ljava/util/HashSet;-><init>(I)V

    .line 50
    .line 51
    #@33
    .line 52
    array-length v9, v3

    #@34
    .line 53
    const/4 v11, 0x0

    #@35
    .line 54
    :goto_0
    if-ge v11, v9, :cond_1

    .line 55
    #@37
    .line 56
    aget-object v12, v3, v11

    .line 57
    #@39
    .line 58
    invoke-static {v12}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    #@3c
    .line 61
    invoke-virtual {v5, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v13

    #@40
    .line 65
    if-eqz v13, :cond_0

    .line 66
    #@42
    .line 67
    add-int/lit8 v11, v11, 0x1

    .line 68
    #@44
    .line 69
    goto :goto_0

    #@45
    .line 70
    :cond_0
    const-string v1, "duplicate element: "

    .line 71
    #@47
    .line 72
    invoke-static {v12, v1}, Lax/bg/u;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    #@4a
    .line 75
    return-object v6

    #@4b
    .line 76
    :cond_1
    invoke-static {v5}, Lj$/util/DesugarCollections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object v3

    #@4f
    .line 80
    iget-object v5, v0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 81
    #@51
    .line 82
    iget-object v6, v5, Lax/bd/b9;->s0:Lax/bd/p8;

    .line 83
    #@53
    .line 84
    iget-object v5, v5, Lax/bd/b9;->q:Lax/bd/u2;

    .line 85
    #@55
    .line 86
    iget-object v9, v6, Lax/bd/g8;->X:Lax/bd/b9;

    .line 87
    #@57
    .line 88
    iget-object v9, v9, Lax/bd/b9;->q:Lax/bd/u2;

    .line 89
    #@59
    .line 90
    invoke-static {v9}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 91
    .line 92
    #@5c
    .line 93
    invoke-virtual {v9, v1}, Lax/bd/u2;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    #@5f
    .line 96
    move-result-object v9

    #@60
    .line 97
    new-instance v11, Landroid/net/Uri$Builder;

    .line 98
    #@62
    .line 99
    invoke-direct {v11}, Landroid/net/Uri$Builder;-><init>()V

    .line 100
    .line 101
    #@65
    .line 102
    iget-object v6, v6, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 103
    #@67
    .line 104
    check-cast v6, Lax/bd/d3;

    .line 105
    #@69
    .line 106
    iget-object v6, v6, Lax/bd/d3;->Z:Lax/bd/l;

    .line 107
    #@6b
    .line 108
    sget-object v12, Lax/bd/a1;->o0:Lax/bd/z0;

    .line 109
    #@6d
    .line 110
    invoke-virtual {v6, v1, v12}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object v12

    #@71
    .line 114
    invoke-virtual {v11, v12}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 115
    .line 116
    #@74
    .line 117
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    #@77
    .line 120
    move-result v12

    #@78
    .line 121
    const-string v13, "."

    .line 122
    #@7a
    .line 123
    const/4 v14, 0x1

    #@7b
    .line 124
    if-nez v12, :cond_2

    .line 125
    #@7d
    .line 126
    sget-object v12, Lax/bd/a1;->p0:Lax/bd/z0;

    .line 127
    #@7f
    .line 128
    invoke-virtual {v6, v1, v12}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 129
    .line 130
    #@82
    .line 131
    move-result-object v12

    #@83
    .line 132
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object v15

    #@87
    .line 136
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 137
    .line 138
    #@8a
    .line 139
    move-result v15

    #@8b
    .line 140
    add-int/2addr v15, v14

    #@8c
    .line 141
    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    #@8f
    .line 144
    move-result-object v16

    #@90
    .line 145
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 146
    .line 147
    #@93
    .line 148
    move-result v16

    #@94
    .line 149
    new-instance v10, Ljava/lang/StringBuilder;

    .line 150
    #@96
    .line 151
    add-int v15, v15, v16

    .line 152
    #@98
    .line 153
    invoke-direct {v10, v15}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 154
    .line 155
    #@9b
    .line 156
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    #@9e
    .line 159
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    #@a1
    .line 162
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    #@a4
    .line 165
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    #@a7
    .line 168
    move-result-object v9

    #@a8
    .line 169
    invoke-virtual {v11, v9}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 170
    .line 171
    #@ab
    .line 172
    goto :goto_1

    #@ac
    .line 173
    :cond_2
    sget-object v9, Lax/bd/a1;->p0:Lax/bd/z0;

    .line 174
    #@ae
    .line 175
    invoke-virtual {v6, v1, v9}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object v9

    #@b2
    .line 179
    invoke-virtual {v11, v9}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 180
    .line 181
    #@b5
    .line 182
    :goto_1
    sget-object v9, Lax/bd/a1;->q0:Lax/bd/z0;

    .line 183
    #@b7
    .line 184
    invoke-virtual {v6, v1, v9}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 185
    .line 186
    #@ba
    .line 187
    move-result-object v6

    #@bb
    .line 188
    invoke-virtual {v11, v6}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 189
    .line 190
    #@be
    .line 191
    iget-object v6, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 192
    #@c0
    .line 193
    check-cast v6, Lax/xc/u5;

    .line 194
    #@c2
    .line 195
    invoke-virtual {v6}, Lax/xc/u5;->F()Ljava/lang/String;

    .line 196
    .line 197
    #@c5
    .line 198
    move-result-object v6

    #@c6
    .line 199
    const-string v9, "gmp_app_id"

    .line 200
    #@c8
    .line 201
    invoke-static {v11, v9, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 202
    .line 203
    #@cb
    .line 204
    invoke-virtual {v4}, Lax/bd/l;->n()V

    .line 205
    .line 206
    #@ce
    .line 207
    const-wide/32 v9, 0x1fbd0

    .line 208
    .line 209
    #@d1
    .line 210
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 211
    .line 212
    #@d4
    .line 213
    move-result-object v6

    #@d5
    .line 214
    const-string v9, "gmp_version"

    .line 215
    #@d7
    .line 216
    invoke-static {v11, v9, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 217
    .line 218
    #@da
    .line 219
    iget-object v6, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 220
    #@dc
    .line 221
    check-cast v6, Lax/xc/u5;

    .line 222
    #@de
    .line 223
    invoke-virtual {v6}, Lax/xc/u5;->z()Ljava/lang/String;

    .line 224
    .line 225
    #@e1
    .line 226
    move-result-object v6

    #@e2
    .line 227
    sget-object v9, Lax/bd/a1;->T0:Lax/bd/z0;

    .line 228
    #@e4
    .line 229
    invoke-virtual {v4, v1, v9}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 230
    .line 231
    #@e7
    .line 232
    move-result v10

    #@e8
    .line 233
    if-eqz v10, :cond_3

    .line 234
    #@ea
    .line 235
    invoke-static {v5}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 236
    .line 237
    #@ed
    .line 238
    invoke-virtual {v5, v1}, Lax/bd/u2;->B(Ljava/lang/String;)Z

    .line 239
    .line 240
    #@f0
    .line 241
    move-result v10

    #@f1
    .line 242
    if-eqz v10, :cond_3

    .line 243
    #@f3
    .line 244
    const-string v6, ""

    .line 245
    #@f5
    .line 246
    :cond_3
    const-string v10, "app_instance_id"

    .line 247
    #@f7
    .line 248
    invoke-static {v11, v10, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 249
    .line 250
    #@fa
    .line 251
    iget-object v6, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 252
    #@fc
    .line 253
    check-cast v6, Lax/xc/u5;

    .line 254
    #@fe
    .line 255
    invoke-virtual {v6}, Lax/xc/u5;->w()Ljava/lang/String;

    .line 256
    .line 257
    #@101
    .line 258
    move-result-object v6

    #@102
    .line 259
    const-string v10, "rdid"

    .line 260
    #@104
    .line 261
    invoke-static {v11, v10, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 262
    .line 263
    #@107
    .line 264
    invoke-virtual {v2}, Lax/xc/t5;->s()Ljava/lang/String;

    .line 265
    .line 266
    #@10a
    .line 267
    move-result-object v6

    #@10b
    .line 268
    const-string v10, "bundle_id"

    .line 269
    #@10d
    .line 270
    invoke-static {v11, v10, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 271
    .line 272
    #@110
    .line 273
    invoke-virtual/range {p3 .. p3}, Lax/xc/j5;->p()Ljava/lang/String;

    .line 274
    .line 275
    #@113
    .line 276
    move-result-object v6

    #@114
    .line 277
    sget-object v10, Lax/bd/m4;->Z:[Ljava/lang/String;

    .line 278
    #@116
    .line 279
    sget-object v12, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 280
    #@118
    .line 281
    invoke-static {v6, v10, v12}, Lax/bd/k0;->l(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 282
    .line 283
    #@11b
    .line 284
    move-result-object v10

    #@11c
    .line 285
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 286
    .line 287
    #@11f
    .line 288
    move-result v12

    #@120
    .line 289
    if-eq v14, v12, :cond_4

    .line 290
    #@122
    .line 291
    move-object v6, v10

    #@123
    .line 292
    :cond_4
    const-string v10, "app_event_name"

    .line 293
    #@125
    .line 294
    invoke-static {v11, v10, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 295
    .line 296
    #@128
    .line 297
    iget-object v6, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 298
    #@12a
    .line 299
    check-cast v6, Lax/xc/u5;

    .line 300
    #@12c
    .line 301
    invoke-virtual {v6}, Lax/xc/u5;->L()I

    .line 302
    .line 303
    #@12f
    .line 304
    move-result v6

    #@130
    .line 305
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 306
    .line 307
    #@133
    .line 308
    move-result-object v6

    #@134
    .line 309
    const-string v10, "app_version"

    .line 310
    #@136
    .line 311
    invoke-static {v11, v10, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 312
    .line 313
    #@139
    .line 314
    iget-object v6, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 315
    #@13b
    .line 316
    check-cast v6, Lax/xc/u5;

    .line 317
    #@13d
    .line 318
    invoke-virtual {v6}, Lax/xc/u5;->j2()Ljava/lang/String;

    .line 319
    .line 320
    #@140
    .line 321
    move-result-object v6

    #@141
    .line 322
    invoke-virtual {v4, v1, v9}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 323
    .line 324
    #@144
    .line 325
    move-result v9

    #@145
    .line 326
    if-eqz v9, :cond_5

    .line 327
    #@147
    .line 328
    invoke-static {v5}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 329
    .line 330
    #@14a
    .line 331
    invoke-virtual {v5, v1}, Lax/bd/u2;->A(Ljava/lang/String;)Z

    .line 332
    .line 333
    #@14d
    .line 334
    move-result v5

    #@14e
    .line 335
    if-eqz v5, :cond_5

    .line 336
    #@150
    .line 337
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 338
    .line 339
    #@153
    .line 340
    move-result v5

    #@154
    .line 341
    if-nez v5, :cond_5

    .line 342
    #@156
    .line 343
    invoke-virtual {v6, v13}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 344
    .line 345
    #@159
    .line 346
    move-result v5

    #@15a
    .line 347
    const/4 v9, -0x1

    #@15b
    .line 348
    if-eq v5, v9, :cond_5

    .line 349
    #@15d
    .line 350
    const/4 v9, 0x0

    #@15e
    .line 351
    invoke-virtual {v6, v9, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 352
    .line 353
    #@161
    .line 354
    move-result-object v6

    #@162
    .line 355
    :cond_5
    const-string v5, "os_version"

    .line 356
    #@164
    .line 357
    invoke-static {v11, v5, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 358
    .line 359
    #@167
    .line 360
    invoke-virtual/range {p3 .. p3}, Lax/xc/j5;->q()J

    .line 361
    .line 362
    #@16a
    .line 363
    move-result-wide v5

    #@16b
    .line 364
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 365
    .line 366
    #@16e
    .line 367
    move-result-object v5

    #@16f
    .line 368
    const-string v6, "timestamp"

    .line 369
    #@171
    .line 370
    invoke-static {v11, v6, v5, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 371
    .line 372
    #@174
    .line 373
    iget-object v5, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 374
    #@176
    .line 375
    check-cast v5, Lax/xc/u5;

    .line 376
    #@178
    .line 377
    invoke-virtual {v5}, Lax/xc/u5;->y()Z

    .line 378
    .line 379
    #@17b
    .line 380
    move-result v5

    #@17c
    .line 381
    const-string v6, "1"

    .line 382
    #@17e
    .line 383
    if-eqz v5, :cond_6

    .line 384
    #@180
    .line 385
    const-string v5, "lat"

    .line 386
    #@182
    .line 387
    invoke-static {v11, v5, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 388
    .line 389
    #@185
    .line 390
    :cond_6
    iget-object v5, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 391
    #@187
    .line 392
    check-cast v5, Lax/xc/u5;

    .line 393
    #@189
    .line 394
    invoke-virtual {v5}, Lax/xc/u5;->H0()I

    .line 395
    .line 396
    #@18c
    .line 397
    move-result v5

    #@18d
    .line 398
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 399
    .line 400
    #@190
    .line 401
    move-result-object v5

    #@191
    .line 402
    const-string v9, "privacy_sandbox_version"

    .line 403
    #@193
    .line 404
    invoke-static {v11, v9, v5, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 405
    .line 406
    #@196
    .line 407
    const-string v5, "trigger_uri_source"

    .line 408
    #@198
    .line 409
    invoke-static {v11, v5, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 410
    .line 411
    #@19b
    .line 412
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 413
    .line 414
    #@19e
    .line 415
    move-result-object v5

    #@19f
    .line 416
    const-string v9, "trigger_uri_timestamp"

    .line 417
    #@1a1
    .line 418
    invoke-static {v11, v9, v5, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 419
    .line 420
    #@1a4
    .line 421
    const-string v5, "request_uuid"

    .line 422
    #@1a6
    .line 423
    move-object/from16 v9, p4

    .line 424
    #@1a8
    .line 425
    invoke-static {v11, v5, v9, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 426
    .line 427
    #@1ab
    .line 428
    invoke-virtual/range {p3 .. p3}, Lax/xc/j5;->l()Ljava/util/List;

    .line 429
    .line 430
    #@1ae
    .line 431
    move-result-object v5

    #@1af
    .line 432
    new-instance v9, Landroid/os/Bundle;

    .line 433
    #@1b1
    .line 434
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 435
    .line 436
    #@1b4
    .line 437
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 438
    .line 439
    #@1b7
    .line 440
    move-result-object v5

    #@1b8
    .line 441
    :cond_7
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 442
    .line 443
    #@1bb
    .line 444
    move-result v10

    #@1bc
    .line 445
    if-eqz v10, :cond_b

    .line 446
    #@1be
    .line 447
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 448
    .line 449
    #@1c1
    .line 450
    move-result-object v10

    #@1c2
    .line 451
    check-cast v10, Lax/xc/n5;

    .line 452
    #@1c4
    .line 453
    invoke-virtual {v10}, Lax/xc/n5;->r()Ljava/lang/String;

    .line 454
    .line 455
    #@1c7
    .line 456
    move-result-object v12

    #@1c8
    .line 457
    invoke-virtual {v10}, Lax/xc/n5;->y()Z

    .line 458
    .line 459
    #@1cb
    .line 460
    move-result v13

    #@1cc
    .line 461
    if-eqz v13, :cond_8

    .line 462
    #@1ce
    .line 463
    invoke-virtual {v10}, Lax/xc/n5;->z()D

    .line 464
    .line 465
    #@1d1
    .line 466
    move-result-wide v15

    #@1d2
    .line 467
    invoke-static/range {v15 .. v16}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 468
    .line 469
    #@1d5
    .line 470
    move-result-object v10

    #@1d6
    .line 471
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 472
    .line 473
    #@1d9
    .line 474
    goto :goto_2

    #@1da
    .line 475
    :cond_8
    invoke-virtual {v10}, Lax/xc/n5;->w()Z

    .line 476
    .line 477
    #@1dd
    .line 478
    move-result v13

    #@1de
    .line 479
    if-eqz v13, :cond_9

    .line 480
    #@1e0
    .line 481
    invoke-virtual {v10}, Lax/xc/n5;->x()F

    .line 482
    .line 483
    #@1e3
    .line 484
    move-result v10

    #@1e4
    .line 485
    invoke-static {v10}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 486
    .line 487
    #@1e7
    .line 488
    move-result-object v10

    #@1e8
    .line 489
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 490
    .line 491
    #@1eb
    .line 492
    goto :goto_2

    #@1ec
    .line 493
    :cond_9
    invoke-virtual {v10}, Lax/xc/n5;->s()Z

    .line 494
    .line 495
    #@1ef
    .line 496
    move-result v13

    #@1f0
    .line 497
    if-eqz v13, :cond_a

    .line 498
    #@1f2
    .line 499
    invoke-virtual {v10}, Lax/xc/n5;->t()Ljava/lang/String;

    .line 500
    .line 501
    #@1f5
    .line 502
    move-result-object v10

    #@1f6
    .line 503
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 504
    .line 505
    #@1f9
    .line 506
    goto :goto_2

    #@1fa
    .line 507
    :cond_a
    invoke-virtual {v10}, Lax/xc/n5;->u()Z

    .line 508
    .line 509
    #@1fd
    .line 510
    move-result v13

    #@1fe
    .line 511
    if-eqz v13, :cond_7

    .line 512
    #@200
    .line 513
    invoke-virtual {v10}, Lax/xc/n5;->v()J

    .line 514
    .line 515
    #@203
    .line 516
    move-result-wide v15

    #@204
    .line 517
    invoke-static/range {v15 .. v16}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 518
    .line 519
    #@207
    .line 520
    move-result-object v10

    #@208
    .line 521
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 522
    .line 523
    #@20b
    .line 524
    goto :goto_2

    #@20c
    .line 525
    :cond_b
    sget-object v5, Lax/bd/a1;->u0:Lax/bd/z0;

    .line 526
    #@20e
    .line 527
    invoke-virtual {v4, v1, v5}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 528
    .line 529
    #@211
    .line 530
    move-result-object v5

    #@212
    .line 531
    const-string v10, "\\|"

    .line 532
    #@214
    .line 533
    invoke-virtual {v5, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 534
    .line 535
    #@217
    .line 536
    move-result-object v5

    #@218
    .line 537
    invoke-static {v11, v5, v9, v3}, Lax/bd/e9;->y(Landroid/net/Uri$Builder;[Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Set;)V

    .line 538
    .line 539
    #@21b
    .line 540
    iget-object v5, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 541
    #@21d
    .line 542
    check-cast v5, Lax/xc/u5;

    .line 543
    #@21f
    .line 544
    invoke-virtual {v5}, Lax/xc/u5;->V1()Lax/xc/m9;

    .line 545
    .line 546
    #@222
    .line 547
    move-result-object v5

    #@223
    .line 548
    invoke-static {v5}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 549
    .line 550
    #@226
    .line 551
    move-result-object v5

    #@227
    .line 552
    new-instance v9, Landroid/os/Bundle;

    .line 553
    #@229
    .line 554
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 555
    .line 556
    #@22c
    .line 557
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 558
    .line 559
    #@22f
    .line 560
    move-result-object v5

    #@230
    .line 561
    :cond_c
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 562
    .line 563
    #@233
    .line 564
    move-result v12

    #@234
    .line 565
    if-eqz v12, :cond_10

    .line 566
    #@236
    .line 567
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 568
    .line 569
    #@239
    .line 570
    move-result-object v12

    #@23a
    .line 571
    check-cast v12, Lax/xc/i6;

    .line 572
    #@23c
    .line 573
    invoke-virtual {v12}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 574
    .line 575
    #@23f
    .line 576
    move-result-object v13

    #@240
    .line 577
    invoke-virtual {v12}, Lax/xc/i6;->z()Z

    .line 578
    .line 579
    #@243
    .line 580
    move-result v15

    #@244
    .line 581
    if-eqz v15, :cond_d

    .line 582
    #@246
    .line 583
    invoke-virtual {v12}, Lax/xc/i6;->A()D

    .line 584
    .line 585
    #@249
    .line 586
    move-result-wide v15

    #@24a
    .line 587
    invoke-static/range {v15 .. v16}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 588
    .line 589
    #@24d
    .line 590
    move-result-object v12

    #@24e
    .line 591
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 592
    .line 593
    #@251
    .line 594
    goto :goto_3

    #@252
    .line 595
    :cond_d
    invoke-virtual {v12}, Lax/xc/i6;->x()Z

    .line 596
    .line 597
    #@255
    .line 598
    move-result v15

    #@256
    .line 599
    if-eqz v15, :cond_e

    .line 600
    #@258
    .line 601
    invoke-virtual {v12}, Lax/xc/i6;->y()F

    .line 602
    .line 603
    #@25b
    .line 604
    move-result v12

    #@25c
    .line 605
    invoke-static {v12}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 606
    .line 607
    #@25f
    .line 608
    move-result-object v12

    #@260
    .line 609
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 610
    .line 611
    #@263
    .line 612
    goto :goto_3

    #@264
    .line 613
    :cond_e
    invoke-virtual {v12}, Lax/xc/i6;->t()Z

    .line 614
    .line 615
    #@267
    .line 616
    move-result v15

    #@268
    .line 617
    if-eqz v15, :cond_f

    .line 618
    #@26a
    .line 619
    invoke-virtual {v12}, Lax/xc/i6;->u()Ljava/lang/String;

    .line 620
    .line 621
    #@26d
    .line 622
    move-result-object v12

    #@26e
    .line 623
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 624
    .line 625
    #@271
    .line 626
    goto :goto_3

    #@272
    .line 627
    :cond_f
    invoke-virtual {v12}, Lax/xc/i6;->v()Z

    .line 628
    .line 629
    #@275
    .line 630
    move-result v15

    #@276
    .line 631
    if-eqz v15, :cond_c

    .line 632
    #@278
    .line 633
    invoke-virtual {v12}, Lax/xc/i6;->w()J

    .line 634
    .line 635
    #@27b
    .line 636
    move-result-wide v15

    #@27c
    .line 637
    invoke-static/range {v15 .. v16}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 638
    .line 639
    #@27f
    .line 640
    move-result-object v12

    #@280
    .line 641
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 642
    .line 643
    #@283
    .line 644
    goto :goto_3

    #@284
    .line 645
    :cond_10
    sget-object v5, Lax/bd/a1;->t0:Lax/bd/z0;

    .line 646
    #@286
    .line 647
    invoke-virtual {v4, v1, v5}, Lax/bd/l;->o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;

    .line 648
    .line 649
    #@289
    .line 650
    move-result-object v1

    #@28a
    .line 651
    invoke-virtual {v1, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 652
    .line 653
    #@28d
    .line 654
    move-result-object v1

    #@28e
    .line 655
    invoke-static {v11, v1, v9, v3}, Lax/bd/e9;->y(Landroid/net/Uri$Builder;[Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Set;)V

    .line 656
    .line 657
    #@291
    .line 658
    iget-object v1, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 659
    #@293
    .line 660
    check-cast v1, Lax/xc/u5;

    .line 661
    #@295
    .line 662
    invoke-virtual {v1}, Lax/xc/u5;->E0()Z

    .line 663
    .line 664
    #@298
    .line 665
    move-result v1

    #@299
    .line 666
    if-eq v14, v1, :cond_11

    .line 667
    #@29b
    .line 668
    const-string v6, "0"

    .line 669
    #@29d
    .line 670
    :cond_11
    const-string v1, "dma"

    .line 671
    #@29f
    .line 672
    invoke-static {v11, v1, v6, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 673
    .line 674
    #@2a2
    .line 675
    iget-object v1, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 676
    #@2a4
    .line 677
    check-cast v1, Lax/xc/u5;

    .line 678
    #@2a6
    .line 679
    invoke-virtual {v1}, Lax/xc/u5;->G0()Ljava/lang/String;

    .line 680
    .line 681
    #@2a9
    .line 682
    move-result-object v1

    #@2aa
    .line 683
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 684
    .line 685
    #@2ad
    .line 686
    move-result v1

    #@2ae
    .line 687
    if-nez v1, :cond_12

    .line 688
    #@2b0
    .line 689
    iget-object v1, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 690
    #@2b2
    .line 691
    check-cast v1, Lax/xc/u5;

    .line 692
    #@2b4
    .line 693
    invoke-virtual {v1}, Lax/xc/u5;->G0()Ljava/lang/String;

    .line 694
    .line 695
    #@2b7
    .line 696
    move-result-object v1

    #@2b8
    .line 697
    const-string v4, "dma_cps"

    .line 698
    #@2ba
    .line 699
    invoke-static {v11, v4, v1, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 700
    .line 701
    #@2bd
    .line 702
    :cond_12
    iget-object v1, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 703
    #@2bf
    .line 704
    check-cast v1, Lax/xc/u5;

    .line 705
    #@2c1
    .line 706
    invoke-virtual {v1}, Lax/xc/u5;->M0()Z

    .line 707
    .line 708
    #@2c4
    .line 709
    move-result v1

    #@2c5
    .line 710
    if-eqz v1, :cond_1a

    .line 711
    #@2c7
    .line 712
    iget-object v1, v2, Lax/xc/c9;->X:Lax/xc/g9;

    .line 713
    #@2c9
    .line 714
    check-cast v1, Lax/xc/u5;

    .line 715
    #@2cb
    .line 716
    invoke-virtual {v1}, Lax/xc/u5;->N0()Lax/xc/u4;

    .line 717
    .line 718
    #@2ce
    .line 719
    move-result-object v1

    #@2cf
    .line 720
    invoke-virtual {v1}, Lax/xc/u4;->A()Ljava/lang/String;

    .line 721
    .line 722
    #@2d2
    .line 723
    move-result-object v2

    #@2d3
    .line 724
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 725
    .line 726
    #@2d6
    .line 727
    move-result v2

    #@2d7
    .line 728
    if-nez v2, :cond_13

    .line 729
    #@2d9
    .line 730
    invoke-virtual {v1}, Lax/xc/u4;->A()Ljava/lang/String;

    .line 731
    .line 732
    #@2dc
    .line 733
    move-result-object v2

    #@2dd
    .line 734
    const-string v4, "dl_gclid"

    .line 735
    #@2df
    .line 736
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 737
    .line 738
    #@2e2
    .line 739
    :cond_13
    invoke-virtual {v1}, Lax/xc/u4;->C()Ljava/lang/String;

    .line 740
    .line 741
    #@2e5
    .line 742
    move-result-object v2

    #@2e6
    .line 743
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 744
    .line 745
    #@2e9
    .line 746
    move-result v2

    #@2ea
    .line 747
    if-nez v2, :cond_14

    .line 748
    #@2ec
    .line 749
    invoke-virtual {v1}, Lax/xc/u4;->C()Ljava/lang/String;

    .line 750
    .line 751
    #@2ef
    .line 752
    move-result-object v2

    #@2f0
    .line 753
    const-string v4, "dl_gbraid"

    .line 754
    #@2f2
    .line 755
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 756
    .line 757
    #@2f5
    .line 758
    :cond_14
    invoke-virtual {v1}, Lax/xc/u4;->E()Ljava/lang/String;

    .line 759
    .line 760
    #@2f8
    .line 761
    move-result-object v2

    #@2f9
    .line 762
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 763
    .line 764
    #@2fc
    .line 765
    move-result v2

    #@2fd
    .line 766
    if-nez v2, :cond_15

    .line 767
    #@2ff
    .line 768
    invoke-virtual {v1}, Lax/xc/u4;->E()Ljava/lang/String;

    .line 769
    .line 770
    #@302
    .line 771
    move-result-object v2

    #@303
    .line 772
    const-string v4, "dl_gs"

    .line 773
    #@305
    .line 774
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 775
    .line 776
    #@308
    .line 777
    :cond_15
    invoke-virtual {v1}, Lax/xc/u4;->G()J

    .line 778
    .line 779
    #@30b
    .line 780
    move-result-wide v4

    #@30c
    .line 781
    const-wide/16 v9, 0x0

    .line 782
    #@30e
    .line 783
    cmp-long v2, v4, v9

    .line 784
    #@310
    .line 785
    if-lez v2, :cond_16

    .line 786
    #@312
    .line 787
    invoke-virtual {v1}, Lax/xc/u4;->G()J

    .line 788
    .line 789
    #@315
    .line 790
    move-result-wide v4

    #@316
    .line 791
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 792
    .line 793
    #@319
    .line 794
    move-result-object v2

    #@31a
    .line 795
    const-string v4, "dl_ss_ts"

    .line 796
    #@31c
    .line 797
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 798
    .line 799
    #@31f
    .line 800
    :cond_16
    invoke-virtual {v1}, Lax/xc/u4;->I()Ljava/lang/String;

    .line 801
    .line 802
    #@322
    .line 803
    move-result-object v2

    #@323
    .line 804
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 805
    .line 806
    #@326
    .line 807
    move-result v2

    #@327
    .line 808
    if-nez v2, :cond_17

    .line 809
    #@329
    .line 810
    invoke-virtual {v1}, Lax/xc/u4;->I()Ljava/lang/String;

    .line 811
    .line 812
    #@32c
    .line 813
    move-result-object v2

    #@32d
    .line 814
    const-string v4, "mr_gclid"

    .line 815
    #@32f
    .line 816
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 817
    .line 818
    #@332
    .line 819
    :cond_17
    invoke-virtual {v1}, Lax/xc/u4;->K()Ljava/lang/String;

    .line 820
    .line 821
    #@335
    .line 822
    move-result-object v2

    #@336
    .line 823
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 824
    .line 825
    #@339
    .line 826
    move-result v2

    #@33a
    .line 827
    if-nez v2, :cond_18

    .line 828
    #@33c
    .line 829
    invoke-virtual {v1}, Lax/xc/u4;->K()Ljava/lang/String;

    .line 830
    .line 831
    #@33f
    .line 832
    move-result-object v2

    #@340
    .line 833
    const-string v4, "mr_gbraid"

    .line 834
    #@342
    .line 835
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 836
    .line 837
    #@345
    .line 838
    :cond_18
    invoke-virtual {v1}, Lax/xc/u4;->M()Ljava/lang/String;

    .line 839
    .line 840
    #@348
    .line 841
    move-result-object v2

    #@349
    .line 842
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 843
    .line 844
    #@34c
    .line 845
    move-result v2

    #@34d
    .line 846
    if-nez v2, :cond_19

    .line 847
    #@34f
    .line 848
    invoke-virtual {v1}, Lax/xc/u4;->M()Ljava/lang/String;

    .line 849
    .line 850
    #@352
    .line 851
    move-result-object v2

    #@353
    .line 852
    const-string v4, "mr_gs"

    .line 853
    #@355
    .line 854
    invoke-static {v11, v4, v2, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 855
    .line 856
    #@358
    .line 857
    :cond_19
    invoke-virtual {v1}, Lax/xc/u4;->O()J

    .line 858
    .line 859
    #@35b
    .line 860
    move-result-wide v4

    #@35c
    .line 861
    cmp-long v2, v4, v9

    .line 862
    #@35e
    .line 863
    if-lez v2, :cond_1a

    .line 864
    #@360
    .line 865
    invoke-virtual {v1}, Lax/xc/u4;->O()J

    .line 866
    .line 867
    #@363
    .line 868
    move-result-wide v1

    #@364
    .line 869
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 870
    .line 871
    #@367
    .line 872
    move-result-object v1

    #@368
    .line 873
    const-string v2, "mr_click_ts"

    .line 874
    #@36a
    .line 875
    invoke-static {v11, v2, v1, v3}, Lax/bd/e9;->v(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 876
    .line 877
    #@36d
    .line 878
    :cond_1a
    new-instance v1, Lax/bd/c8;

    .line 879
    #@36f
    .line 880
    invoke-virtual {v11}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 881
    .line 882
    #@372
    .line 883
    move-result-object v2

    #@373
    .line 884
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 885
    .line 886
    #@376
    .line 887
    move-result-object v2

    #@377
    .line 888
    invoke-direct {v1, v14, v2, v7, v8}, Lax/bd/c8;-><init>(ILjava/lang/String;J)V

    .line 889
    .line 890
    #@37a
    .line 891
    return-object v1

    #@37b
    .line 892
    :cond_1b
    return-object v6
.end method

.method public final F(Lax/bd/c0;)Lax/xc/k5;
    .locals 5

    #@0
    .line 1
    invoke-static {}, Lax/xc/k5;->A()Lax/xc/j5;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    iget-wide v1, p1, Lax/bd/c0;->e:J

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v3, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 11
    #@b
    .line 12
    check-cast v3, Lax/xc/k5;

    .line 13
    #@d
    .line 14
    invoke-virtual {v3, v1, v2}, Lax/xc/k5;->I(J)V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object v1, p1, Lax/bd/c0;->f:Lax/bd/f0;

    .line 18
    #@12
    .line 19
    iget-object v1, v1, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 20
    #@14
    .line 21
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v2

    #@18
    .line 25
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v2

    #@1c
    .line 29
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v3

    #@20
    .line 33
    if-eqz v3, :cond_0

    .line 34
    #@22
    .line 35
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v3

    #@26
    .line 39
    check-cast v3, Ljava/lang/String;

    .line 40
    #@28
    .line 41
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v4

    #@2c
    .line 45
    invoke-virtual {v4, v3}, Lax/xc/m5;->l(Ljava/lang/String;)V

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v3

    #@33
    .line 52
    invoke-static {v3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 53
    .line 54
    #@36
    .line 55
    invoke-virtual {p0, v4, v3}, Lax/bd/e9;->D(Lax/xc/m5;Ljava/lang/Object;)V

    .line 56
    .line 57
    #@39
    .line 58
    invoke-virtual {v0, v4}, Lax/xc/j5;->o(Lax/xc/m5;)V

    .line 59
    .line 60
    #@3c
    .line 61
    goto :goto_0

    #@3d
    .line 62
    :cond_0
    iget-object p1, p1, Lax/bd/c0;->c:Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    #@42
    .line 67
    move-result v2

    #@43
    .line 68
    if-nez v2, :cond_1

    .line 69
    #@45
    .line 70
    const-string v2, "_o"

    .line 71
    #@47
    .line 72
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v1

    #@4b
    .line 76
    if-nez v1, :cond_1

    .line 77
    #@4d
    .line 78
    invoke-static {}, Lax/xc/n5;->C()Lax/xc/m5;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v1

    #@51
    .line 82
    invoke-virtual {v1, v2}, Lax/xc/m5;->l(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    invoke-virtual {v1, p1}, Lax/xc/m5;->m(Ljava/lang/String;)V

    .line 86
    .line 87
    #@57
    .line 88
    invoke-virtual {v1}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object p1

    #@5b
    .line 92
    check-cast p1, Lax/xc/n5;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v0, p1}, Lax/xc/j5;->n(Lax/xc/n5;)V

    .line 95
    .line 96
    #@60
    .line 97
    :cond_1
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object p1

    #@64
    .line 101
    check-cast p1, Lax/xc/k5;

    .line 102
    #@66
    .line 103
    return-object p1
.end method

.method public final G(Lax/xc/s5;)Ljava/lang/String;
    .locals 13

    #@0
    .line 1
    const-string v0, "\nbatch {\n"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/d0/g;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-virtual {p1}, Lax/xc/s5;->v()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    const/4 v2, 0x0

    #@b
    .line 12
    if-eqz v1, :cond_0

    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Lax/xc/s5;->w()Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    const-string v3, "upload_subdomain"

    .line 19
    #@13
    .line 20
    invoke-static {v0, v2, v3, v1}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    #@16
    .line 23
    :cond_0
    invoke-virtual {p1}, Lax/xc/s5;->t()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v1

    #@1a
    .line 27
    if-eqz v1, :cond_1

    .line 28
    #@1c
    .line 29
    invoke-virtual {p1}, Lax/xc/s5;->u()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    const-string v3, "sgtm_join_id"

    .line 34
    #@22
    .line 35
    invoke-static {v0, v2, v3, v1}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 36
    .line 37
    #@25
    .line 38
    :cond_1
    invoke-virtual {p1}, Lax/xc/s5;->q()Ljava/util/List;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object p1

    #@29
    .line 42
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object p1

    #@2d
    .line 46
    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    #@30
    .line 49
    move-result v1

    #@31
    .line 50
    if-eqz v1, :cond_4b

    .line 51
    #@33
    .line 52
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v1

    #@37
    .line 56
    check-cast v1, Lax/xc/u5;

    .line 57
    #@39
    .line 58
    if-eqz v1, :cond_2

    .line 59
    #@3b
    .line 60
    const/4 v2, 0x1

    #@3c
    .line 61
    invoke-static {v0, v2}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 62
    .line 63
    #@3f
    .line 64
    const-string v3, "bundle {\n"

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    #@44
    .line 69
    invoke-virtual {v1}, Lax/xc/u5;->Q()Z

    .line 70
    .line 71
    #@47
    .line 72
    move-result v3

    #@48
    .line 73
    if-eqz v3, :cond_3

    .line 74
    #@4a
    .line 75
    invoke-virtual {v1}, Lax/xc/u5;->Q0()I

    .line 76
    .line 77
    #@4d
    .line 78
    move-result v3

    #@4e
    .line 79
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v3

    #@52
    .line 83
    const-string v4, "protocol_version"

    .line 84
    #@54
    .line 85
    invoke-static {v0, v2, v4, v3}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 86
    .line 87
    #@57
    .line 88
    :cond_3
    sget-object v3, Lax/xc/od;->X:Lax/xc/od;

    .line 89
    #@59
    .line 90
    iget-object v3, v3, Lax/xc/od;->q:Lax/mf/u;

    .line 91
    #@5b
    .line 92
    invoke-interface {v3}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v3

    #@5f
    .line 96
    check-cast v3, Lax/xc/pd;

    .line 97
    #@61
    .line 98
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    #@64
    .line 101
    iget-object v3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 102
    #@66
    .line 103
    check-cast v3, Lax/bd/d3;

    .line 104
    #@68
    .line 105
    iget-object v4, v3, Lax/bd/d3;->Z:Lax/bd/l;

    .line 106
    #@6a
    .line 107
    iget-object v5, v3, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 108
    #@6c
    .line 109
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v6

    #@70
    .line 113
    sget-object v7, Lax/bd/a1;->N0:Lax/bd/z0;

    .line 114
    #@72
    .line 115
    invoke-virtual {v4, v6, v7}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 116
    .line 117
    #@75
    .line 118
    move-result v4

    #@76
    .line 119
    if-eqz v4, :cond_4

    .line 120
    #@78
    .line 121
    invoke-virtual {v1}, Lax/xc/u5;->w0()Z

    .line 122
    .line 123
    #@7b
    .line 124
    move-result v4

    #@7c
    .line 125
    if-eqz v4, :cond_4

    .line 126
    #@7e
    .line 127
    invoke-virtual {v1}, Lax/xc/u5;->x0()Ljava/lang/String;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object v4

    #@82
    .line 131
    const-string v6, "session_stitching_token"

    .line 132
    #@84
    .line 133
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 134
    .line 135
    #@87
    .line 136
    :cond_4
    invoke-virtual {v1}, Lax/xc/u5;->i2()Ljava/lang/String;

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-object v4

    #@8b
    .line 140
    const-string v6, "platform"

    .line 141
    #@8d
    .line 142
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 143
    .line 144
    #@90
    .line 145
    invoke-virtual {v1}, Lax/xc/u5;->s()Z

    .line 146
    .line 147
    #@93
    .line 148
    move-result v4

    #@94
    .line 149
    if-eqz v4, :cond_5

    .line 150
    #@96
    .line 151
    invoke-virtual {v1}, Lax/xc/u5;->t()J

    .line 152
    .line 153
    #@99
    .line 154
    move-result-wide v6

    #@9a
    .line 155
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 156
    .line 157
    #@9d
    .line 158
    move-result-object v4

    #@9e
    .line 159
    const-string v6, "gmp_version"

    .line 160
    #@a0
    .line 161
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 162
    .line 163
    #@a3
    .line 164
    :cond_5
    invoke-virtual {v1}, Lax/xc/u5;->u()Z

    .line 165
    .line 166
    #@a6
    .line 167
    move-result v4

    #@a7
    .line 168
    if-eqz v4, :cond_6

    .line 169
    #@a9
    .line 170
    invoke-virtual {v1}, Lax/xc/u5;->v()J

    .line 171
    .line 172
    #@ac
    .line 173
    move-result-wide v6

    #@ad
    .line 174
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 175
    .line 176
    #@b0
    .line 177
    move-result-object v4

    #@b1
    .line 178
    const-string v6, "uploading_gmp_version"

    .line 179
    #@b3
    .line 180
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 181
    .line 182
    #@b6
    .line 183
    :cond_6
    invoke-virtual {v1}, Lax/xc/u5;->s0()Z

    .line 184
    .line 185
    #@b9
    .line 186
    move-result v4

    #@ba
    .line 187
    if-eqz v4, :cond_7

    .line 188
    #@bc
    .line 189
    invoke-virtual {v1}, Lax/xc/u5;->t0()J

    .line 190
    .line 191
    #@bf
    .line 192
    move-result-wide v6

    #@c0
    .line 193
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-object v4

    #@c4
    .line 197
    const-string v6, "dynamite_version"

    .line 198
    #@c6
    .line 199
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 200
    .line 201
    #@c9
    .line 202
    :cond_7
    invoke-virtual {v1}, Lax/xc/u5;->M()Z

    .line 203
    .line 204
    #@cc
    .line 205
    move-result v4

    #@cd
    .line 206
    if-eqz v4, :cond_8

    .line 207
    #@cf
    .line 208
    invoke-virtual {v1}, Lax/xc/u5;->N()J

    .line 209
    .line 210
    #@d2
    .line 211
    move-result-wide v6

    #@d3
    .line 212
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 213
    .line 214
    #@d6
    .line 215
    move-result-object v4

    #@d7
    .line 216
    const-string v6, "config_version"

    .line 217
    #@d9
    .line 218
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 219
    .line 220
    #@dc
    .line 221
    :cond_8
    invoke-virtual {v1}, Lax/xc/u5;->F()Ljava/lang/String;

    .line 222
    .line 223
    #@df
    .line 224
    move-result-object v4

    #@e0
    .line 225
    const-string v6, "gmp_app_id"

    .line 226
    #@e2
    .line 227
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 228
    .line 229
    #@e5
    .line 230
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    .line 231
    .line 232
    #@e8
    .line 233
    move-result-object v4

    #@e9
    .line 234
    const-string v6, "app_id"

    .line 235
    #@eb
    .line 236
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 237
    .line 238
    #@ee
    .line 239
    invoke-virtual {v1}, Lax/xc/u5;->r()Ljava/lang/String;

    .line 240
    .line 241
    #@f1
    .line 242
    move-result-object v4

    #@f2
    .line 243
    const-string v6, "app_version"

    .line 244
    #@f4
    .line 245
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 246
    .line 247
    #@f7
    .line 248
    invoke-virtual {v1}, Lax/xc/u5;->K()Z

    .line 249
    .line 250
    #@fa
    .line 251
    move-result v4

    #@fb
    .line 252
    if-eqz v4, :cond_9

    .line 253
    #@fd
    .line 254
    invoke-virtual {v1}, Lax/xc/u5;->L()I

    .line 255
    .line 256
    #@100
    .line 257
    move-result v4

    #@101
    .line 258
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    #@104
    .line 261
    move-result-object v4

    #@105
    .line 262
    const-string v6, "app_version_major"

    .line 263
    #@107
    .line 264
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 265
    .line 266
    #@10a
    .line 267
    :cond_9
    invoke-virtual {v1}, Lax/xc/u5;->J()Ljava/lang/String;

    .line 268
    .line 269
    #@10d
    .line 270
    move-result-object v4

    #@10e
    .line 271
    const-string v6, "firebase_instance_id"

    .line 272
    #@110
    .line 273
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 274
    .line 275
    #@113
    .line 276
    invoke-virtual {v1}, Lax/xc/u5;->A()Z

    .line 277
    .line 278
    #@116
    .line 279
    move-result v4

    #@117
    .line 280
    if-eqz v4, :cond_a

    .line 281
    #@119
    .line 282
    invoke-virtual {v1}, Lax/xc/u5;->B()J

    .line 283
    .line 284
    #@11c
    .line 285
    move-result-wide v6

    #@11d
    .line 286
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 287
    .line 288
    #@120
    .line 289
    move-result-object v4

    #@121
    .line 290
    const-string v6, "dev_cert_hash"

    .line 291
    #@123
    .line 292
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 293
    .line 294
    #@126
    .line 295
    :cond_a
    invoke-virtual {v1}, Lax/xc/u5;->o2()Ljava/lang/String;

    .line 296
    .line 297
    #@129
    .line 298
    move-result-object v4

    #@12a
    .line 299
    const-string v6, "app_store"

    .line 300
    #@12c
    .line 301
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 302
    .line 303
    #@12f
    .line 304
    invoke-virtual {v1}, Lax/xc/u5;->Y1()Z

    .line 305
    .line 306
    #@132
    .line 307
    move-result v4

    #@133
    .line 308
    if-eqz v4, :cond_b

    .line 309
    #@135
    .line 310
    invoke-virtual {v1}, Lax/xc/u5;->Z1()J

    .line 311
    .line 312
    #@138
    .line 313
    move-result-wide v6

    #@139
    .line 314
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 315
    .line 316
    #@13c
    .line 317
    move-result-object v4

    #@13d
    .line 318
    const-string v6, "upload_timestamp_millis"

    .line 319
    #@13f
    .line 320
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 321
    .line 322
    #@142
    .line 323
    :cond_b
    invoke-virtual {v1}, Lax/xc/u5;->a2()Z

    .line 324
    .line 325
    #@145
    .line 326
    move-result v4

    #@146
    .line 327
    if-eqz v4, :cond_c

    .line 328
    #@148
    .line 329
    invoke-virtual {v1}, Lax/xc/u5;->b2()J

    .line 330
    .line 331
    #@14b
    .line 332
    move-result-wide v6

    #@14c
    .line 333
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 334
    .line 335
    #@14f
    .line 336
    move-result-object v4

    #@150
    .line 337
    const-string v6, "start_timestamp_millis"

    .line 338
    #@152
    .line 339
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 340
    .line 341
    #@155
    .line 342
    :cond_c
    invoke-virtual {v1}, Lax/xc/u5;->c2()Z

    .line 343
    .line 344
    #@158
    .line 345
    move-result v4

    #@159
    .line 346
    if-eqz v4, :cond_d

    .line 347
    #@15b
    .line 348
    invoke-virtual {v1}, Lax/xc/u5;->d2()J

    .line 349
    .line 350
    #@15e
    .line 351
    move-result-wide v6

    #@15f
    .line 352
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 353
    .line 354
    #@162
    .line 355
    move-result-object v4

    #@163
    .line 356
    const-string v6, "end_timestamp_millis"

    .line 357
    #@165
    .line 358
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 359
    .line 360
    #@168
    .line 361
    :cond_d
    invoke-virtual {v1}, Lax/xc/u5;->e2()Z

    .line 362
    .line 363
    #@16b
    .line 364
    move-result v4

    #@16c
    .line 365
    if-eqz v4, :cond_e

    .line 366
    #@16e
    .line 367
    invoke-virtual {v1}, Lax/xc/u5;->f2()J

    .line 368
    .line 369
    #@171
    .line 370
    move-result-wide v6

    #@172
    .line 371
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 372
    .line 373
    #@175
    .line 374
    move-result-object v4

    #@176
    .line 375
    const-string v6, "previous_bundle_start_timestamp_millis"

    .line 376
    #@178
    .line 377
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 378
    .line 379
    #@17b
    .line 380
    :cond_e
    invoke-virtual {v1}, Lax/xc/u5;->g2()Z

    .line 381
    .line 382
    #@17e
    .line 383
    move-result v4

    #@17f
    .line 384
    if-eqz v4, :cond_f

    .line 385
    #@181
    .line 386
    invoke-virtual {v1}, Lax/xc/u5;->h2()J

    .line 387
    .line 388
    #@184
    .line 389
    move-result-wide v6

    #@185
    .line 390
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 391
    .line 392
    #@188
    .line 393
    move-result-object v4

    #@189
    .line 394
    const-string v6, "previous_bundle_end_timestamp_millis"

    .line 395
    #@18b
    .line 396
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 397
    .line 398
    #@18e
    .line 399
    :cond_f
    invoke-virtual {v1}, Lax/xc/u5;->z()Ljava/lang/String;

    .line 400
    .line 401
    #@191
    .line 402
    move-result-object v4

    #@192
    .line 403
    const-string v6, "app_instance_id"

    .line 404
    #@194
    .line 405
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 406
    .line 407
    #@197
    .line 408
    invoke-virtual {v1}, Lax/xc/u5;->w()Ljava/lang/String;

    .line 409
    .line 410
    #@19a
    .line 411
    move-result-object v4

    #@19b
    .line 412
    const-string v6, "resettable_device_id"

    .line 413
    #@19d
    .line 414
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 415
    .line 416
    #@1a0
    .line 417
    invoke-virtual {v1}, Lax/xc/u5;->P()Ljava/lang/String;

    .line 418
    .line 419
    #@1a3
    .line 420
    move-result-object v4

    #@1a4
    .line 421
    const-string v6, "ds_id"

    .line 422
    #@1a6
    .line 423
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 424
    .line 425
    #@1a9
    .line 426
    invoke-virtual {v1}, Lax/xc/u5;->x()Z

    .line 427
    .line 428
    #@1ac
    .line 429
    move-result v4

    #@1ad
    .line 430
    if-eqz v4, :cond_10

    .line 431
    #@1af
    .line 432
    invoke-virtual {v1}, Lax/xc/u5;->y()Z

    .line 433
    .line 434
    #@1b2
    .line 435
    move-result v4

    #@1b3
    .line 436
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 437
    .line 438
    #@1b6
    .line 439
    move-result-object v4

    #@1b7
    .line 440
    const-string v6, "limited_ad_tracking"

    .line 441
    #@1b9
    .line 442
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 443
    .line 444
    #@1bc
    .line 445
    :cond_10
    invoke-virtual {v1}, Lax/xc/u5;->j2()Ljava/lang/String;

    .line 446
    .line 447
    #@1bf
    .line 448
    move-result-object v4

    #@1c0
    .line 449
    const-string v6, "os_version"

    .line 450
    #@1c2
    .line 451
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 452
    .line 453
    #@1c5
    .line 454
    invoke-virtual {v1}, Lax/xc/u5;->k2()Ljava/lang/String;

    .line 455
    .line 456
    #@1c8
    .line 457
    move-result-object v4

    #@1c9
    .line 458
    const-string v6, "device_model"

    .line 459
    #@1cb
    .line 460
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 461
    .line 462
    #@1ce
    .line 463
    invoke-virtual {v1}, Lax/xc/u5;->l2()Ljava/lang/String;

    .line 464
    .line 465
    #@1d1
    .line 466
    move-result-object v4

    #@1d2
    .line 467
    const-string v6, "user_default_language"

    .line 468
    #@1d4
    .line 469
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 470
    .line 471
    #@1d7
    .line 472
    invoke-virtual {v1}, Lax/xc/u5;->m2()Z

    .line 473
    .line 474
    #@1da
    .line 475
    move-result v4

    #@1db
    .line 476
    if-eqz v4, :cond_11

    .line 477
    #@1dd
    .line 478
    invoke-virtual {v1}, Lax/xc/u5;->n2()I

    .line 479
    .line 480
    #@1e0
    .line 481
    move-result v4

    #@1e1
    .line 482
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 483
    .line 484
    #@1e4
    .line 485
    move-result-object v4

    #@1e5
    .line 486
    const-string v6, "time_zone_offset_minutes"

    .line 487
    #@1e7
    .line 488
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 489
    .line 490
    #@1ea
    .line 491
    :cond_11
    invoke-virtual {v1}, Lax/xc/u5;->C()Z

    .line 492
    .line 493
    #@1ed
    .line 494
    move-result v4

    #@1ee
    .line 495
    if-eqz v4, :cond_12

    .line 496
    #@1f0
    .line 497
    invoke-virtual {v1}, Lax/xc/u5;->D()I

    .line 498
    .line 499
    #@1f3
    .line 500
    move-result v4

    #@1f4
    .line 501
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 502
    .line 503
    #@1f7
    .line 504
    move-result-object v4

    #@1f8
    .line 505
    const-string v6, "bundle_sequential_index"

    .line 506
    #@1fa
    .line 507
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 508
    .line 509
    #@1fd
    .line 510
    :cond_12
    invoke-virtual {v1}, Lax/xc/u5;->K0()Z

    .line 511
    .line 512
    #@200
    .line 513
    move-result v4

    #@201
    .line 514
    if-eqz v4, :cond_13

    .line 515
    #@203
    .line 516
    invoke-virtual {v1}, Lax/xc/u5;->L0()I

    .line 517
    .line 518
    #@206
    .line 519
    move-result v4

    #@207
    .line 520
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 521
    .line 522
    #@20a
    .line 523
    move-result-object v4

    #@20b
    .line 524
    const-string v6, "delivery_index"

    .line 525
    #@20d
    .line 526
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 527
    .line 528
    #@210
    .line 529
    :cond_13
    invoke-virtual {v1}, Lax/xc/u5;->G()Z

    .line 530
    .line 531
    #@213
    .line 532
    move-result v4

    #@214
    .line 533
    if-eqz v4, :cond_14

    .line 534
    #@216
    .line 535
    invoke-virtual {v1}, Lax/xc/u5;->H()Z

    .line 536
    .line 537
    #@219
    .line 538
    move-result v4

    #@21a
    .line 539
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 540
    .line 541
    #@21d
    .line 542
    move-result-object v4

    #@21e
    .line 543
    const-string v6, "service_upload"

    .line 544
    #@220
    .line 545
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 546
    .line 547
    #@223
    .line 548
    :cond_14
    invoke-virtual {v1}, Lax/xc/u5;->E()Ljava/lang/String;

    .line 549
    .line 550
    #@226
    .line 551
    move-result-object v4

    #@227
    .line 552
    const-string v6, "health_monitor"

    .line 553
    #@229
    .line 554
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 555
    .line 556
    #@22c
    .line 557
    invoke-virtual {v1}, Lax/xc/u5;->q0()Z

    .line 558
    .line 559
    #@22f
    .line 560
    move-result v4

    #@230
    .line 561
    if-eqz v4, :cond_15

    .line 562
    #@232
    .line 563
    invoke-virtual {v1}, Lax/xc/u5;->r0()I

    .line 564
    .line 565
    #@235
    .line 566
    move-result v4

    #@236
    .line 567
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 568
    .line 569
    #@239
    .line 570
    move-result-object v4

    #@23a
    .line 571
    const-string v6, "retry_counter"

    .line 572
    #@23c
    .line 573
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 574
    .line 575
    #@23f
    .line 576
    :cond_15
    invoke-virtual {v1}, Lax/xc/u5;->u0()Z

    .line 577
    .line 578
    #@242
    .line 579
    move-result v4

    #@243
    .line 580
    if-eqz v4, :cond_16

    .line 581
    #@245
    .line 582
    invoke-virtual {v1}, Lax/xc/u5;->v0()Ljava/lang/String;

    .line 583
    .line 584
    #@248
    .line 585
    move-result-object v4

    #@249
    .line 586
    const-string v6, "consent_signals"

    .line 587
    #@24b
    .line 588
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 589
    .line 590
    #@24e
    .line 591
    :cond_16
    invoke-virtual {v1}, Lax/xc/u5;->D0()Z

    .line 592
    .line 593
    #@251
    .line 594
    move-result v4

    #@252
    .line 595
    if-eqz v4, :cond_17

    .line 596
    #@254
    .line 597
    invoke-virtual {v1}, Lax/xc/u5;->E0()Z

    .line 598
    .line 599
    #@257
    .line 600
    move-result v4

    #@258
    .line 601
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 602
    .line 603
    #@25b
    .line 604
    move-result-object v4

    #@25c
    .line 605
    const-string v6, "is_dma_region"

    .line 606
    #@25e
    .line 607
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 608
    .line 609
    #@261
    .line 610
    :cond_17
    invoke-virtual {v1}, Lax/xc/u5;->F0()Z

    .line 611
    .line 612
    #@264
    .line 613
    move-result v4

    #@265
    .line 614
    if-eqz v4, :cond_18

    .line 615
    #@267
    .line 616
    invoke-virtual {v1}, Lax/xc/u5;->G0()Ljava/lang/String;

    .line 617
    .line 618
    #@26a
    .line 619
    move-result-object v4

    #@26b
    .line 620
    const-string v6, "core_platform_services"

    .line 621
    #@26d
    .line 622
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 623
    .line 624
    #@270
    .line 625
    :cond_18
    invoke-virtual {v1}, Lax/xc/u5;->B0()Z

    .line 626
    .line 627
    #@273
    .line 628
    move-result v4

    #@274
    .line 629
    if-eqz v4, :cond_19

    .line 630
    #@276
    .line 631
    invoke-virtual {v1}, Lax/xc/u5;->C0()Ljava/lang/String;

    .line 632
    .line 633
    #@279
    .line 634
    move-result-object v4

    #@27a
    .line 635
    const-string v6, "consent_diagnostics"

    .line 636
    #@27c
    .line 637
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 638
    .line 639
    #@27f
    .line 640
    :cond_19
    invoke-virtual {v1}, Lax/xc/u5;->y0()Z

    .line 641
    .line 642
    #@282
    .line 643
    move-result v4

    #@283
    .line 644
    if-eqz v4, :cond_1a

    .line 645
    #@285
    .line 646
    invoke-virtual {v1}, Lax/xc/u5;->z0()J

    .line 647
    .line 648
    #@288
    .line 649
    move-result-wide v6

    #@289
    .line 650
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 651
    .line 652
    #@28c
    .line 653
    move-result-object v4

    #@28d
    .line 654
    const-string v6, "target_os_version"

    .line 655
    #@28f
    .line 656
    invoke-static {v0, v2, v6, v4}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 657
    .line 658
    #@292
    .line 659
    :cond_1a
    invoke-static {}, Lax/xc/fd;->a()V

    .line 660
    .line 661
    #@295
    .line 662
    iget-object v3, v3, Lax/bd/d3;->Z:Lax/bd/l;

    .line 663
    #@297
    .line 664
    invoke-virtual {v1}, Lax/xc/u5;->q()Ljava/lang/String;

    .line 665
    .line 666
    #@29a
    .line 667
    move-result-object v4

    #@29b
    .line 668
    sget-object v6, Lax/bd/a1;->Q0:Lax/bd/z0;

    .line 669
    #@29d
    .line 670
    invoke-virtual {v3, v4, v6}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 671
    .line 672
    #@2a0
    .line 673
    move-result v3

    #@2a1
    .line 674
    const-string v4, "}\n"

    .line 675
    #@2a3
    .line 676
    const/4 v6, 0x2

    #@2a4
    .line 677
    if-eqz v3, :cond_1b

    .line 678
    #@2a6
    .line 679
    invoke-virtual {v1}, Lax/xc/u5;->H0()I

    .line 680
    .line 681
    #@2a9
    .line 682
    move-result v3

    #@2aa
    .line 683
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 684
    .line 685
    #@2ad
    .line 686
    move-result-object v3

    #@2ae
    .line 687
    const-string v7, "ad_services_version"

    .line 688
    #@2b0
    .line 689
    invoke-static {v0, v2, v7, v3}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 690
    .line 691
    #@2b3
    .line 692
    invoke-virtual {v1}, Lax/xc/u5;->I0()Z

    .line 693
    .line 694
    #@2b6
    .line 695
    move-result v3

    #@2b7
    .line 696
    if-eqz v3, :cond_1b

    .line 697
    #@2b9
    .line 698
    invoke-virtual {v1}, Lax/xc/u5;->J0()Lax/xc/y4;

    .line 699
    .line 700
    #@2bc
    .line 701
    move-result-object v3

    #@2bd
    .line 702
    if-eqz v3, :cond_1b

    .line 703
    #@2bf
    .line 704
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 705
    .line 706
    #@2c2
    .line 707
    const-string v7, "attribution_eligibility_status {\n"

    .line 708
    #@2c4
    .line 709
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 710
    .line 711
    #@2c7
    .line 712
    invoke-virtual {v3}, Lax/xc/y4;->q()Z

    .line 713
    .line 714
    #@2ca
    .line 715
    move-result v7

    #@2cb
    .line 716
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 717
    .line 718
    #@2ce
    .line 719
    move-result-object v7

    #@2cf
    .line 720
    const-string v8, "eligible"

    .line 721
    #@2d1
    .line 722
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 723
    .line 724
    #@2d4
    .line 725
    invoke-virtual {v3}, Lax/xc/y4;->r()Z

    .line 726
    .line 727
    #@2d7
    .line 728
    move-result v7

    #@2d8
    .line 729
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 730
    .line 731
    #@2db
    .line 732
    move-result-object v7

    #@2dc
    .line 733
    const-string v8, "no_access_adservices_attribution_permission"

    .line 734
    #@2de
    .line 735
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 736
    .line 737
    #@2e1
    .line 738
    invoke-virtual {v3}, Lax/xc/y4;->s()Z

    .line 739
    .line 740
    #@2e4
    .line 741
    move-result v7

    #@2e5
    .line 742
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 743
    .line 744
    #@2e8
    .line 745
    move-result-object v7

    #@2e9
    .line 746
    const-string v8, "pre_r"

    .line 747
    #@2eb
    .line 748
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 749
    .line 750
    #@2ee
    .line 751
    invoke-virtual {v3}, Lax/xc/y4;->t()Z

    .line 752
    .line 753
    #@2f1
    .line 754
    move-result v7

    #@2f2
    .line 755
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 756
    .line 757
    #@2f5
    .line 758
    move-result-object v7

    #@2f6
    .line 759
    const-string v8, "r_extensions_too_old"

    .line 760
    #@2f8
    .line 761
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 762
    .line 763
    #@2fb
    .line 764
    invoke-virtual {v3}, Lax/xc/y4;->u()Z

    .line 765
    .line 766
    #@2fe
    .line 767
    move-result v7

    #@2ff
    .line 768
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 769
    .line 770
    #@302
    .line 771
    move-result-object v7

    #@303
    .line 772
    const-string v8, "adservices_extension_too_old"

    .line 773
    #@305
    .line 774
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 775
    .line 776
    #@308
    .line 777
    invoke-virtual {v3}, Lax/xc/y4;->v()Z

    .line 778
    .line 779
    #@30b
    .line 780
    move-result v7

    #@30c
    .line 781
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 782
    .line 783
    #@30f
    .line 784
    move-result-object v7

    #@310
    .line 785
    const-string v8, "ad_storage_not_allowed"

    .line 786
    #@312
    .line 787
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 788
    .line 789
    #@315
    .line 790
    invoke-virtual {v3}, Lax/xc/y4;->w()Z

    .line 791
    .line 792
    #@318
    .line 793
    move-result v3

    #@319
    .line 794
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 795
    .line 796
    #@31c
    .line 797
    move-result-object v3

    #@31d
    .line 798
    const-string v7, "measurement_manager_disabled"

    .line 799
    #@31f
    .line 800
    invoke-static {v0, v6, v7, v3}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 801
    .line 802
    #@322
    .line 803
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 804
    .line 805
    #@325
    .line 806
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 807
    .line 808
    #@328
    .line 809
    :cond_1b
    invoke-virtual {v1}, Lax/xc/u5;->M0()Z

    .line 810
    .line 811
    #@32b
    .line 812
    move-result v3

    #@32c
    .line 813
    if-eqz v3, :cond_24

    .line 814
    #@32e
    .line 815
    invoke-virtual {v1}, Lax/xc/u5;->N0()Lax/xc/u4;

    .line 816
    .line 817
    #@331
    .line 818
    move-result-object v3

    #@332
    .line 819
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 820
    .line 821
    #@335
    .line 822
    const-string v7, "ad_campaign_info {\n"

    .line 823
    #@337
    .line 824
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 825
    .line 826
    #@33a
    .line 827
    invoke-virtual {v3}, Lax/xc/u4;->z()Z

    .line 828
    .line 829
    #@33d
    .line 830
    move-result v7

    #@33e
    .line 831
    if-eqz v7, :cond_1c

    .line 832
    #@340
    .line 833
    invoke-virtual {v3}, Lax/xc/u4;->A()Ljava/lang/String;

    .line 834
    .line 835
    #@343
    .line 836
    move-result-object v7

    #@344
    .line 837
    const-string v8, "deep_link_gclid"

    .line 838
    #@346
    .line 839
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 840
    .line 841
    #@349
    .line 842
    :cond_1c
    invoke-virtual {v3}, Lax/xc/u4;->B()Z

    .line 843
    .line 844
    #@34c
    .line 845
    move-result v7

    #@34d
    .line 846
    if-eqz v7, :cond_1d

    .line 847
    #@34f
    .line 848
    invoke-virtual {v3}, Lax/xc/u4;->C()Ljava/lang/String;

    .line 849
    .line 850
    #@352
    .line 851
    move-result-object v7

    #@353
    .line 852
    const-string v8, "deep_link_gbraid"

    .line 853
    #@355
    .line 854
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 855
    .line 856
    #@358
    .line 857
    :cond_1d
    invoke-virtual {v3}, Lax/xc/u4;->D()Z

    .line 858
    .line 859
    #@35b
    .line 860
    move-result v7

    #@35c
    .line 861
    if-eqz v7, :cond_1e

    .line 862
    #@35e
    .line 863
    invoke-virtual {v3}, Lax/xc/u4;->E()Ljava/lang/String;

    .line 864
    .line 865
    #@361
    .line 866
    move-result-object v7

    #@362
    .line 867
    const-string v8, "deep_link_gad_source"

    .line 868
    #@364
    .line 869
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 870
    .line 871
    #@367
    .line 872
    :cond_1e
    invoke-virtual {v3}, Lax/xc/u4;->F()Z

    .line 873
    .line 874
    #@36a
    .line 875
    move-result v7

    #@36b
    .line 876
    if-eqz v7, :cond_1f

    .line 877
    #@36d
    .line 878
    invoke-virtual {v3}, Lax/xc/u4;->G()J

    .line 879
    .line 880
    #@370
    .line 881
    move-result-wide v7

    #@371
    .line 882
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 883
    .line 884
    #@374
    .line 885
    move-result-object v7

    #@375
    .line 886
    const-string v8, "deep_link_session_millis"

    .line 887
    #@377
    .line 888
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 889
    .line 890
    #@37a
    .line 891
    :cond_1f
    invoke-virtual {v3}, Lax/xc/u4;->H()Z

    .line 892
    .line 893
    #@37d
    .line 894
    move-result v7

    #@37e
    .line 895
    if-eqz v7, :cond_20

    .line 896
    #@380
    .line 897
    invoke-virtual {v3}, Lax/xc/u4;->I()Ljava/lang/String;

    .line 898
    .line 899
    #@383
    .line 900
    move-result-object v7

    #@384
    .line 901
    const-string v8, "market_referrer_gclid"

    .line 902
    #@386
    .line 903
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 904
    .line 905
    #@389
    .line 906
    :cond_20
    invoke-virtual {v3}, Lax/xc/u4;->J()Z

    .line 907
    .line 908
    #@38c
    .line 909
    move-result v7

    #@38d
    .line 910
    if-eqz v7, :cond_21

    .line 911
    #@38f
    .line 912
    invoke-virtual {v3}, Lax/xc/u4;->K()Ljava/lang/String;

    .line 913
    .line 914
    #@392
    .line 915
    move-result-object v7

    #@393
    .line 916
    const-string v8, "market_referrer_gbraid"

    .line 917
    #@395
    .line 918
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 919
    .line 920
    #@398
    .line 921
    :cond_21
    invoke-virtual {v3}, Lax/xc/u4;->L()Z

    .line 922
    .line 923
    #@39b
    .line 924
    move-result v7

    #@39c
    .line 925
    if-eqz v7, :cond_22

    .line 926
    #@39e
    .line 927
    invoke-virtual {v3}, Lax/xc/u4;->M()Ljava/lang/String;

    .line 928
    .line 929
    #@3a1
    .line 930
    move-result-object v7

    #@3a2
    .line 931
    const-string v8, "market_referrer_gad_source"

    .line 932
    #@3a4
    .line 933
    invoke-static {v0, v6, v8, v7}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 934
    .line 935
    #@3a7
    .line 936
    :cond_22
    invoke-virtual {v3}, Lax/xc/u4;->N()Z

    .line 937
    .line 938
    #@3aa
    .line 939
    move-result v7

    #@3ab
    .line 940
    if-eqz v7, :cond_23

    .line 941
    #@3ad
    .line 942
    invoke-virtual {v3}, Lax/xc/u4;->O()J

    .line 943
    .line 944
    #@3b0
    .line 945
    move-result-wide v7

    #@3b1
    .line 946
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 947
    .line 948
    #@3b4
    .line 949
    move-result-object v3

    #@3b5
    .line 950
    const-string v7, "market_referrer_click_millis"

    .line 951
    #@3b7
    .line 952
    invoke-static {v0, v6, v7, v3}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 953
    .line 954
    #@3ba
    .line 955
    :cond_23
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 956
    .line 957
    #@3bd
    .line 958
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 959
    .line 960
    #@3c0
    .line 961
    :cond_24
    invoke-virtual {v1}, Lax/xc/u5;->R()Z

    .line 962
    .line 963
    #@3c3
    .line 964
    move-result v3

    #@3c4
    .line 965
    if-eqz v3, :cond_25

    .line 966
    #@3c6
    .line 967
    invoke-virtual {v1}, Lax/xc/u5;->S()J

    .line 968
    .line 969
    #@3c9
    .line 970
    move-result-wide v7

    #@3ca
    .line 971
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 972
    .line 973
    #@3cd
    .line 974
    move-result-object v3

    #@3ce
    .line 975
    const-string v7, "batching_timestamp_millis"

    .line 976
    #@3d0
    .line 977
    invoke-static {v0, v2, v7, v3}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 978
    .line 979
    #@3d3
    .line 980
    :cond_25
    invoke-virtual {v1}, Lax/xc/u5;->O0()Z

    .line 981
    .line 982
    #@3d6
    .line 983
    move-result v3

    #@3d7
    .line 984
    const/4 v7, 0x4

    #@3d8
    .line 985
    const/4 v8, 0x3

    #@3d9
    .line 986
    if-eqz v3, :cond_2f

    .line 987
    #@3db
    .line 988
    invoke-virtual {v1}, Lax/xc/u5;->P0()Lax/xc/g6;

    .line 989
    .line 990
    #@3de
    .line 991
    move-result-object v3

    #@3df
    .line 992
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 993
    .line 994
    #@3e2
    .line 995
    const-string v9, "sgtm_diagnostics {\n"

    .line 996
    #@3e4
    .line 997
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 998
    .line 999
    #@3e7
    .line 1000
    invoke-virtual {v3}, Lax/xc/g6;->u()I

    .line 1001
    .line 1002
    #@3ea
    .line 1003
    move-result v9

    #@3eb
    .line 1004
    if-eq v9, v2, :cond_29

    .line 1005
    #@3ed
    .line 1006
    if-eq v9, v6, :cond_28

    .line 1007
    #@3ef
    .line 1008
    if-eq v9, v8, :cond_27

    .line 1009
    #@3f1
    .line 1010
    if-eq v9, v7, :cond_26

    .line 1011
    #@3f3
    .line 1012
    const-string v9, "SDK_SERVICE_UPLOAD"

    .line 1013
    #@3f5
    .line 1014
    goto :goto_1

    #@3f6
    .line 1015
    :cond_26
    const-string v9, "PACKAGE_SERVICE_UPLOAD"

    .line 1016
    #@3f8
    .line 1017
    goto :goto_1

    #@3f9
    .line 1018
    :cond_27
    const-string v9, "SDK_CLIENT_UPLOAD"

    .line 1019
    #@3fb
    .line 1020
    goto :goto_1

    #@3fc
    .line 1021
    :cond_28
    const-string v9, "GA_UPLOAD"

    .line 1022
    #@3fe
    .line 1023
    goto :goto_1

    #@3ff
    .line 1024
    :cond_29
    const-string v9, "UPLOAD_TYPE_UNKNOWN"

    .line 1025
    #@401
    .line 1026
    :goto_1
    const-string v10, "upload_type"

    .line 1027
    #@403
    .line 1028
    invoke-static {v0, v6, v10, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1029
    .line 1030
    #@406
    .line 1031
    invoke-virtual {v3}, Lax/xc/g6;->q()I

    .line 1032
    .line 1033
    #@409
    .line 1034
    move-result v9

    #@40a
    .line 1035
    invoke-static {v9}, Lax/f4/c;->u(I)Ljava/lang/String;

    .line 1036
    .line 1037
    #@40d
    .line 1038
    move-result-object v9

    #@40e
    .line 1039
    const-string v10, "client_upload_eligibility"

    .line 1040
    #@410
    .line 1041
    invoke-static {v0, v6, v10, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1042
    .line 1043
    #@413
    .line 1044
    invoke-virtual {v3}, Lax/xc/g6;->v()I

    .line 1045
    .line 1046
    #@416
    .line 1047
    move-result v3

    #@417
    .line 1048
    if-eq v3, v2, :cond_2e

    .line 1049
    #@419
    .line 1050
    if-eq v3, v6, :cond_2d

    .line 1051
    #@41b
    .line 1052
    if-eq v3, v8, :cond_2c

    .line 1053
    #@41d
    .line 1054
    if-eq v3, v7, :cond_2b

    .line 1055
    #@41f
    .line 1056
    const/4 v9, 0x5

    #@420
    .line 1057
    if-eq v3, v9, :cond_2a

    .line 1058
    #@422
    .line 1059
    const-string v3, "NON_PLAY_MISSING_SGTM_SERVER_URL"

    .line 1060
    #@424
    .line 1061
    goto :goto_2

    #@425
    .line 1062
    :cond_2a
    const-string v3, "MISSING_SGTM_PROXY_INFO"

    .line 1063
    #@427
    .line 1064
    goto :goto_2

    #@428
    .line 1065
    :cond_2b
    const-string v3, "MISSING_SGTM_SETTINGS"

    .line 1066
    #@42a
    .line 1067
    goto :goto_2

    #@42b
    .line 1068
    :cond_2c
    const-string v3, "NOT_IN_ROLLOUT"

    .line 1069
    #@42d
    .line 1070
    goto :goto_2

    #@42e
    .line 1071
    :cond_2d
    const-string v3, "SERVICE_UPLOAD_ELIGIBLE"

    .line 1072
    #@430
    .line 1073
    goto :goto_2

    #@431
    .line 1074
    :cond_2e
    const-string v3, "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN"

    .line 1075
    #@433
    .line 1076
    :goto_2
    const-string v9, "service_upload_eligibility"

    .line 1077
    #@435
    .line 1078
    invoke-static {v0, v6, v9, v3}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1079
    .line 1080
    #@438
    .line 1081
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1082
    .line 1083
    #@43b
    .line 1084
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1085
    .line 1086
    #@43e
    .line 1087
    :cond_2f
    invoke-virtual {v1}, Lax/xc/u5;->T()Z

    .line 1088
    .line 1089
    #@441
    .line 1090
    move-result v3

    #@442
    .line 1091
    if-eqz v3, :cond_37

    .line 1092
    #@444
    .line 1093
    invoke-virtual {v1}, Lax/xc/u5;->U()Lax/xc/g5;

    .line 1094
    .line 1095
    #@447
    .line 1096
    move-result-object v3

    #@448
    .line 1097
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1098
    .line 1099
    #@44b
    .line 1100
    const-string v9, "consent_info_extra {\n"

    .line 1101
    #@44d
    .line 1102
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1103
    .line 1104
    #@450
    .line 1105
    invoke-virtual {v3}, Lax/xc/g5;->q()Ljava/util/List;

    .line 1106
    .line 1107
    #@453
    .line 1108
    move-result-object v3

    #@454
    .line 1109
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1110
    .line 1111
    #@457
    .line 1112
    move-result-object v3

    #@458
    .line 1113
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1114
    .line 1115
    #@45b
    .line 1116
    move-result v9

    #@45c
    .line 1117
    if-eqz v9, :cond_36

    .line 1118
    #@45e
    .line 1119
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1120
    .line 1121
    #@461
    .line 1122
    move-result-object v9

    #@462
    .line 1123
    check-cast v9, Lax/xc/e5;

    .line 1124
    #@464
    .line 1125
    invoke-static {v0, v8}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1126
    .line 1127
    #@467
    .line 1128
    const-string v10, "limited_data_modes {\n"

    .line 1129
    #@469
    .line 1130
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1131
    .line 1132
    #@46c
    .line 1133
    invoke-virtual {v9}, Lax/xc/e5;->r()I

    .line 1134
    .line 1135
    #@46f
    .line 1136
    move-result v10

    #@470
    .line 1137
    if-eq v10, v2, :cond_33

    .line 1138
    #@472
    .line 1139
    if-eq v10, v6, :cond_32

    .line 1140
    #@474
    .line 1141
    if-eq v10, v8, :cond_31

    .line 1142
    #@476
    .line 1143
    if-eq v10, v7, :cond_30

    .line 1144
    #@478
    .line 1145
    const-string v10, "AD_PERSONALIZATION"

    .line 1146
    #@47a
    .line 1147
    goto :goto_4

    #@47b
    .line 1148
    :cond_30
    const-string v10, "AD_USER_DATA"

    .line 1149
    #@47d
    .line 1150
    goto :goto_4

    #@47e
    .line 1151
    :cond_31
    const-string v10, "ANALYTICS_STORAGE"

    .line 1152
    #@480
    .line 1153
    goto :goto_4

    #@481
    .line 1154
    :cond_32
    const-string v10, "AD_STORAGE"

    .line 1155
    #@483
    .line 1156
    goto :goto_4

    #@484
    .line 1157
    :cond_33
    const-string v10, "CONSENT_TYPE_UNSPECIFIED"

    .line 1158
    #@486
    .line 1159
    :goto_4
    const-string v11, "type"

    .line 1160
    #@488
    .line 1161
    invoke-static {v0, v8, v11, v10}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1162
    .line 1163
    #@48b
    .line 1164
    invoke-virtual {v9}, Lax/xc/e5;->s()I

    .line 1165
    .line 1166
    #@48e
    .line 1167
    move-result v9

    #@48f
    .line 1168
    if-eq v9, v2, :cond_35

    .line 1169
    #@491
    .line 1170
    if-eq v9, v6, :cond_34

    .line 1171
    #@493
    .line 1172
    const-string v9, "NO_DATA_MODE"

    .line 1173
    #@495
    .line 1174
    goto :goto_5

    #@496
    .line 1175
    :cond_34
    const-string v9, "LIMITED_MODE"

    .line 1176
    #@498
    .line 1177
    goto :goto_5

    #@499
    .line 1178
    :cond_35
    const-string v9, "NOT_LIMITED"

    .line 1179
    #@49b
    .line 1180
    :goto_5
    const-string v10, "mode"

    .line 1181
    #@49d
    .line 1182
    invoke-static {v0, v8, v10, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1183
    .line 1184
    #@4a0
    .line 1185
    invoke-static {v0, v8}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1186
    .line 1187
    #@4a3
    .line 1188
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1189
    .line 1190
    #@4a6
    .line 1191
    goto :goto_3

    #@4a7
    .line 1192
    :cond_36
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1193
    .line 1194
    #@4aa
    .line 1195
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1196
    .line 1197
    #@4ad
    .line 1198
    :cond_37
    invoke-virtual {v1}, Lax/xc/u5;->V1()Lax/xc/m9;

    .line 1199
    .line 1200
    #@4b0
    .line 1201
    move-result-object v3

    #@4b1
    .line 1202
    const-string v7, "name"

    .line 1203
    #@4b3
    .line 1204
    if-nez v3, :cond_38

    .line 1205
    #@4b5
    .line 1206
    goto/16 :goto_9

    .line 1207
    #@4b7
    .line 1208
    :cond_38
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1209
    .line 1210
    #@4ba
    .line 1211
    move-result-object v3

    #@4bb
    .line 1212
    :cond_39
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1213
    .line 1214
    #@4be
    .line 1215
    move-result v8

    #@4bf
    .line 1216
    if-eqz v8, :cond_3d

    .line 1217
    #@4c1
    .line 1218
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1219
    .line 1220
    #@4c4
    .line 1221
    move-result-object v8

    #@4c5
    .line 1222
    check-cast v8, Lax/xc/i6;

    .line 1223
    #@4c7
    .line 1224
    if-eqz v8, :cond_39

    .line 1225
    #@4c9
    .line 1226
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1227
    .line 1228
    #@4cc
    .line 1229
    const-string v9, "user_property {\n"

    .line 1230
    #@4ce
    .line 1231
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1232
    .line 1233
    #@4d1
    .line 1234
    invoke-virtual {v8}, Lax/xc/i6;->q()Z

    .line 1235
    .line 1236
    #@4d4
    .line 1237
    move-result v9

    #@4d5
    .line 1238
    const/4 v10, 0x0

    #@4d6
    .line 1239
    if-eqz v9, :cond_3a

    .line 1240
    #@4d8
    .line 1241
    invoke-virtual {v8}, Lax/xc/i6;->r()J

    .line 1242
    .line 1243
    #@4db
    .line 1244
    move-result-wide v11

    #@4dc
    .line 1245
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1246
    .line 1247
    #@4df
    .line 1248
    move-result-object v9

    #@4e0
    .line 1249
    goto :goto_7

    #@4e1
    .line 1250
    :cond_3a
    move-object v9, v10

    #@4e2
    .line 1251
    :goto_7
    const-string v11, "set_timestamp_millis"

    .line 1252
    #@4e4
    .line 1253
    invoke-static {v0, v6, v11, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1254
    .line 1255
    #@4e7
    .line 1256
    invoke-virtual {v8}, Lax/xc/i6;->s()Ljava/lang/String;

    .line 1257
    .line 1258
    #@4ea
    .line 1259
    move-result-object v9

    #@4eb
    .line 1260
    invoke-virtual {v5, v9}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 1261
    .line 1262
    #@4ee
    .line 1263
    move-result-object v9

    #@4ef
    .line 1264
    invoke-static {v0, v6, v7, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1265
    .line 1266
    #@4f2
    .line 1267
    invoke-virtual {v8}, Lax/xc/i6;->u()Ljava/lang/String;

    .line 1268
    .line 1269
    #@4f5
    .line 1270
    move-result-object v9

    #@4f6
    .line 1271
    const-string v11, "string_value"

    .line 1272
    #@4f8
    .line 1273
    invoke-static {v0, v6, v11, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1274
    .line 1275
    #@4fb
    .line 1276
    invoke-virtual {v8}, Lax/xc/i6;->v()Z

    .line 1277
    .line 1278
    #@4fe
    .line 1279
    move-result v9

    #@4ff
    .line 1280
    if-eqz v9, :cond_3b

    .line 1281
    #@501
    .line 1282
    invoke-virtual {v8}, Lax/xc/i6;->w()J

    .line 1283
    .line 1284
    #@504
    .line 1285
    move-result-wide v11

    #@505
    .line 1286
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1287
    .line 1288
    #@508
    .line 1289
    move-result-object v9

    #@509
    .line 1290
    goto :goto_8

    #@50a
    .line 1291
    :cond_3b
    move-object v9, v10

    #@50b
    .line 1292
    :goto_8
    const-string v11, "int_value"

    .line 1293
    #@50d
    .line 1294
    invoke-static {v0, v6, v11, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1295
    .line 1296
    #@510
    .line 1297
    invoke-virtual {v8}, Lax/xc/i6;->z()Z

    .line 1298
    .line 1299
    #@513
    .line 1300
    move-result v9

    #@514
    .line 1301
    if-eqz v9, :cond_3c

    .line 1302
    #@516
    .line 1303
    invoke-virtual {v8}, Lax/xc/i6;->A()D

    .line 1304
    .line 1305
    #@519
    .line 1306
    move-result-wide v8

    #@51a
    .line 1307
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1308
    .line 1309
    #@51d
    .line 1310
    move-result-object v10

    #@51e
    .line 1311
    :cond_3c
    const-string v8, "double_value"

    .line 1312
    #@520
    .line 1313
    invoke-static {v0, v6, v8, v10}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1314
    .line 1315
    #@523
    .line 1316
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1317
    .line 1318
    #@526
    .line 1319
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1320
    .line 1321
    #@529
    .line 1322
    goto :goto_6

    #@52a
    .line 1323
    :cond_3d
    :goto_9
    invoke-virtual {v1}, Lax/xc/u5;->I()Lax/xc/m9;

    .line 1324
    .line 1325
    #@52d
    .line 1326
    move-result-object v3

    #@52e
    .line 1327
    if-nez v3, :cond_3e

    .line 1328
    #@530
    .line 1329
    goto :goto_b

    #@531
    .line 1330
    :cond_3e
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1331
    .line 1332
    #@534
    .line 1333
    move-result-object v3

    #@535
    .line 1334
    :cond_3f
    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1335
    .line 1336
    #@538
    .line 1337
    move-result v8

    #@539
    .line 1338
    if-eqz v8, :cond_43

    .line 1339
    #@53b
    .line 1340
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1341
    .line 1342
    #@53e
    .line 1343
    move-result-object v8

    #@53f
    .line 1344
    check-cast v8, Lax/xc/a5;

    .line 1345
    #@541
    .line 1346
    if-eqz v8, :cond_3f

    .line 1347
    #@543
    .line 1348
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1349
    .line 1350
    #@546
    .line 1351
    const-string v9, "audience_membership {\n"

    .line 1352
    #@548
    .line 1353
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1354
    .line 1355
    #@54b
    .line 1356
    invoke-virtual {v8}, Lax/xc/a5;->q()Z

    .line 1357
    .line 1358
    #@54e
    .line 1359
    move-result v9

    #@54f
    .line 1360
    if-eqz v9, :cond_40

    .line 1361
    #@551
    .line 1362
    invoke-virtual {v8}, Lax/xc/a5;->r()I

    .line 1363
    .line 1364
    #@554
    .line 1365
    move-result v9

    #@555
    .line 1366
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1367
    .line 1368
    #@558
    .line 1369
    move-result-object v9

    #@559
    .line 1370
    const-string v10, "audience_id"

    .line 1371
    #@55b
    .line 1372
    invoke-static {v0, v6, v10, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1373
    .line 1374
    #@55e
    .line 1375
    :cond_40
    invoke-virtual {v8}, Lax/xc/a5;->v()Z

    .line 1376
    .line 1377
    #@561
    .line 1378
    move-result v9

    #@562
    .line 1379
    if-eqz v9, :cond_41

    .line 1380
    #@564
    .line 1381
    invoke-virtual {v8}, Lax/xc/a5;->w()Z

    .line 1382
    .line 1383
    #@567
    .line 1384
    move-result v9

    #@568
    .line 1385
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1386
    .line 1387
    #@56b
    .line 1388
    move-result-object v9

    #@56c
    .line 1389
    const-string v10, "new_audience"

    .line 1390
    #@56e
    .line 1391
    invoke-static {v0, v6, v10, v9}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    .line 1392
    .line 1393
    #@571
    .line 1394
    :cond_41
    invoke-virtual {v8}, Lax/xc/a5;->s()Lax/xc/z5;

    .line 1395
    .line 1396
    #@574
    .line 1397
    move-result-object v9

    #@575
    .line 1398
    const-string v10, "current_data"

    .line 1399
    #@577
    .line 1400
    invoke-static {v0, v10, v9}, Lax/bd/e9;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Lax/xc/z5;)V

    .line 1401
    .line 1402
    #@57a
    .line 1403
    invoke-virtual {v8}, Lax/xc/a5;->t()Z

    .line 1404
    .line 1405
    #@57d
    .line 1406
    move-result v9

    #@57e
    .line 1407
    if-eqz v9, :cond_42

    .line 1408
    #@580
    .line 1409
    invoke-virtual {v8}, Lax/xc/a5;->u()Lax/xc/z5;

    .line 1410
    .line 1411
    #@583
    .line 1412
    move-result-object v8

    #@584
    .line 1413
    const-string v9, "previous_data"

    .line 1414
    #@586
    .line 1415
    invoke-static {v0, v9, v8}, Lax/bd/e9;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Lax/xc/z5;)V

    .line 1416
    .line 1417
    #@589
    .line 1418
    :cond_42
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1419
    .line 1420
    #@58c
    .line 1421
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1422
    .line 1423
    #@58f
    .line 1424
    goto :goto_a

    #@590
    .line 1425
    :cond_43
    :goto_b
    invoke-virtual {v1}, Lax/xc/u5;->Q1()Ljava/util/List;

    .line 1426
    .line 1427
    #@593
    .line 1428
    move-result-object v1

    #@594
    .line 1429
    if-nez v1, :cond_44

    .line 1430
    #@596
    .line 1431
    goto :goto_d

    #@597
    .line 1432
    :cond_44
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1433
    .line 1434
    #@59a
    .line 1435
    move-result-object v1

    #@59b
    .line 1436
    :cond_45
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1437
    .line 1438
    #@59e
    .line 1439
    move-result v3

    #@59f
    .line 1440
    if-eqz v3, :cond_4a

    .line 1441
    #@5a1
    .line 1442
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1443
    .line 1444
    #@5a4
    .line 1445
    move-result-object v3

    #@5a5
    .line 1446
    check-cast v3, Lax/xc/k5;

    .line 1447
    #@5a7
    .line 1448
    if-eqz v3, :cond_45

    .line 1449
    #@5a9
    .line 1450
    invoke-static {v0, v6}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    .line 1451
    .line 1452
    #@5ac
    .line 1453
    const-string v8, "event {\n"

    .line 1454
    #@5ae
    .line 1455
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1456
    .line 1457
    #@5b1
    .line 1458
    invoke-virtual {v3}, Lax/xc/k5;->t()Ljava/lang/String;

    .line 1459
    .line 1460
    #@5b4
    .line 1461
    move-result-object v8

    #@5b5
    .line 1462
    invoke-virtual {v5, v8}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 1463
    .line 1464
    #@5b8
    .line 1465
    move-result-object v8

    #@5b9
    .line 1466
    invoke-static {v0, v6, v7, v8}, Lax/bd/e9;->A(Ljava/lang/StringBu
# ... truncated ...