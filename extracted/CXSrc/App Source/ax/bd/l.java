# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 15 methods • 0 annotations • max 11 registers

.class public final Lax/bd/l;
.super Lax/bd/f4;
.source "SourceFile"


# instance fields
.field public X:Ljava/lang/Boolean;

.field public Y:Ljava/lang/String;

.field public Z:Lax/bd/k;

.field public n0:Ljava/lang/Boolean;


# virtual methods
.method public final j(Ljava/lang/String;)Z
    .locals 2

    #@0
    .line 1
    const-string v0, "gaia_collection_enabled"

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 4
    #@4
    .line 5
    invoke-interface {v1, p1, v0}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p1

    #@8
    .line 9
    const-string v0, "1"

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result p1

    #@e
    .line 15
    return p1
.end method

.method public final k(Ljava/lang/String;)Z
    .locals 2

    #@0
    .line 1
    const-string v0, "measurement.event_sampling_enabled"

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 4
    #@4
    .line 5
    invoke-interface {v1, p1, v0}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p1

    #@8
    .line 9
    const-string v0, "1"

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result p1

    #@e
    .line 15
    return p1
.end method

.method public final l()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/l;->X:Ljava/lang/Boolean;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const-string v0, "app_measurement_lite"

    .line 6
    #@6
    .line 7
    invoke-virtual {p0, v0}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    iput-object v0, p0, Lax/bd/l;->X:Ljava/lang/Boolean;

    .line 12
    #@c
    .line 13
    if-nez v0, :cond_0

    .line 14
    #@e
    .line 15
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    #@10
    .line 17
    iput-object v0, p0, Lax/bd/l;->X:Ljava/lang/Boolean;

    .line 18
    #@12
    .line 19
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v0

    #@16
    .line 23
    if-nez v0, :cond_2

    .line 24
    #@18
    .line 25
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    check-cast v0, Lax/bd/d3;

    .line 28
    #@1c
    .line 29
    iget-boolean v0, v0, Lax/bd/d3;->X:Z

    .line 30
    #@1e
    .line 31
    if-nez v0, :cond_1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_1
    const/4 v0, 0x0

    #@22
    .line 35
    return v0

    #@23
    .line 36
    :cond_2
    :goto_0
    const/4 v0, 0x1

    #@24
    .line 37
    return v0
.end method

.method public final m(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const-string v1, ""

    .line 6
    #@6
    .line 7
    :try_start_0
    const-string v2, "android.os.SystemProperties"

    .line 8
    #@8
    .line 9
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v2

    #@c
    .line 13
    const-string v3, "get"

    .line 14
    #@e
    .line 15
    const/4 v4, 0x2

    #@f
    .line 16
    new-array v5, v4, [Ljava/lang/Class;

    .line 17
    #@11
    .line 18
    const-class v6, Ljava/lang/String;

    .line 19
    #@13
    .line 20
    const/4 v7, 0x0

    #@14
    .line 21
    aput-object v6, v5, v7

    .line 22
    #@16
    .line 23
    const/4 v8, 0x1

    #@17
    .line 24
    aput-object v6, v5, v8

    .line 25
    #@19
    .line 26
    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v2

    #@1d
    .line 30
    new-array v3, v4, [Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    aput-object p1, v3, v7

    .line 33
    #@21
    .line 34
    aput-object v1, v3, v8

    .line 35
    #@23
    .line 36
    const/4 p1, 0x0

    #@24
    .line 37
    invoke-virtual {v2, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p1

    #@28
    .line 41
    check-cast p1, Ljava/lang/String;

    .line 42
    #@2a
    .line 43
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    #@2d
    .line 46
    return-object p1

    #@2e
    .line 47
    :catch_0
    move-exception p1

    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :catch_1
    move-exception p1

    #@31
    .line 50
    goto :goto_1

    #@32
    .line 51
    :catch_2
    move-exception p1

    #@33
    .line 52
    goto :goto_2

    #@34
    .line 53
    :catch_3
    move-exception p1

    #@35
    .line 54
    goto :goto_3

    #@36
    .line 55
    :goto_0
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 56
    #@38
    .line 57
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 58
    .line 59
    #@3b
    .line 60
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 61
    #@3d
    .line 62
    const-string v2, "SystemProperties.get() threw an exception"

    .line 63
    #@3f
    .line 64
    invoke-virtual {v0, p1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    goto :goto_4

    #@43
    .line 68
    :goto_1
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 69
    #@45
    .line 70
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 71
    .line 72
    #@48
    .line 73
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 74
    #@4a
    .line 75
    const-string v2, "Could not access SystemProperties.get()"

    .line 76
    #@4c
    .line 77
    invoke-virtual {v0, p1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    #@4f
    .line 80
    goto :goto_4

    #@50
    .line 81
    :goto_2
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 82
    #@52
    .line 83
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 84
    .line 85
    #@55
    .line 86
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 87
    #@57
    .line 88
    const-string v2, "Could not find SystemProperties.get() method"

    .line 89
    #@59
    .line 90
    invoke-virtual {v0, p1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    #@5c
    .line 93
    goto :goto_4

    #@5d
    .line 94
    :goto_3
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 95
    #@5f
    .line 96
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 97
    .line 98
    #@62
    .line 99
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 100
    #@64
    .line 101
    const-string v2, "Could not find SystemProperties class"

    .line 102
    #@66
    .line 103
    invoke-virtual {v0, p1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    #@69
    .line 106
    :goto_4
    return-object v1
.end method

.method public final n()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public final o(Ljava/lang/String;Lax/bd/z0;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    const/4 p1, 0x0

    #@7
    .line 8
    invoke-virtual {p2, p1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    #@d
    .line 14
    return-object p1

    #@e
    .line 15
    :cond_0
    iget-object v0, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 16
    #@10
    .line 17
    iget-object v1, p2, Lax/bd/z0;->a:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-interface {v0, p1, v1}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p1

    #@16
    .line 23
    invoke-virtual {p2, p1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    check-cast p1, Ljava/lang/String;

    .line 28
    #@1c
    .line 29
    return-object p1
.end method

.method public final p(Ljava/lang/String;Lax/bd/z0;)J
    .locals 4

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    check-cast p1, Ljava/lang/Long;

    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 15
    .line 16
    #@10
    .line 17
    move-result-wide p1

    #@11
    .line 18
    return-wide p1

    #@12
    .line 19
    :cond_0
    iget-object v0, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 20
    #@14
    .line 21
    iget-object v2, p2, Lax/bd/z0;->a:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-interface {v0, p1, v2}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-eqz v0, :cond_1

    .line 32
    #@20
    .line 33
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    check-cast p1, Ljava/lang/Long;

    .line 38
    #@26
    .line 39
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    #@29
    .line 42
    move-result-wide p1

    #@2a
    .line 43
    return-wide p1

    #@2b
    .line 44
    :cond_1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-wide v2

    #@2f
    .line 48
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p1

    #@33
    .line 52
    invoke-virtual {p2, p1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object p1

    #@37
    .line 56
    check-cast p1, Ljava/lang/Long;

    .line 57
    #@39
    .line 58
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@3d
    .line 62
    return-wide p1

    #@3e
    .line 63
    :catch_0
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p1

    #@42
    .line 67
    check-cast p1, Ljava/lang/Long;

    .line 68
    #@44
    .line 69
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 70
    .line 71
    #@47
    .line 72
    move-result-wide p1

    #@48
    .line 73
    return-wide p1
.end method

.method public final q(Ljava/lang/String;Lax/bd/z0;)I
    .locals 3

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    check-cast p1, Ljava/lang/Integer;

    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    #@10
    .line 17
    move-result p1

    #@11
    .line 18
    return p1

    #@12
    .line 19
    :cond_0
    iget-object v0, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 20
    #@14
    .line 21
    iget-object v2, p2, Lax/bd/z0;->a:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-interface {v0, p1, v2}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-eqz v0, :cond_1

    .line 32
    #@20
    .line 33
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    check-cast p1, Ljava/lang/Integer;

    .line 38
    #@26
    .line 39
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    #@29
    .line 42
    move-result p1

    #@2a
    .line 43
    return p1

    #@2b
    .line 44
    :cond_1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 45
    .line 46
    #@2e
    .line 47
    move-result p1

    #@2f
    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p1

    #@33
    .line 52
    invoke-virtual {p2, p1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object p1

    #@37
    .line 56
    check-cast p1, Ljava/lang/Integer;

    .line 57
    #@39
    .line 58
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    #@3c
    .line 61
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@3d
    .line 62
    return p1

    #@3e
    .line 63
    :catch_0
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p1

    #@42
    .line 67
    check-cast p1, Ljava/lang/Integer;

    .line 68
    #@44
    .line 69
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    #@47
    .line 72
    move-result p1

    #@48
    .line 73
    return p1
.end method

.method public final r(Ljava/lang/String;Lax/bd/z0;)D
    .locals 4

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    check-cast p1, Ljava/lang/Double;

    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 15
    .line 16
    #@10
    .line 17
    move-result-wide p1

    #@11
    .line 18
    return-wide p1

    #@12
    .line 19
    :cond_0
    iget-object v0, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 20
    #@14
    .line 21
    iget-object v2, p2, Lax/bd/z0;->a:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-interface {v0, p1, v2}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-eqz v0, :cond_1

    .line 32
    #@20
    .line 33
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    check-cast p1, Ljava/lang/Double;

    .line 38
    #@26
    .line 39
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 40
    .line 41
    #@29
    .line 42
    move-result-wide p1

    #@2a
    .line 43
    return-wide p1

    #@2b
    .line 44
    :cond_1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-wide v2

    #@2f
    .line 48
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p1

    #@33
    .line 52
    invoke-virtual {p2, p1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object p1

    #@37
    .line 56
    check-cast p1, Ljava/lang/Double;

    .line 57
    #@39
    .line 58
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@3d
    .line 62
    return-wide p1

    #@3e
    .line 63
    :catch_0
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p1

    #@42
    .line 67
    check-cast p1, Ljava/lang/Double;

    .line 68
    #@44
    .line 69
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 70
    .line 71
    #@47
    .line 72
    move-result-wide p1

    #@48
    .line 73
    return-wide p1
.end method

.method public final s(Ljava/lang/String;Lax/bd/z0;)Z
    .locals 3

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result p1

    #@11
    .line 18
    return p1

    #@12
    .line 19
    :cond_0
    iget-object v0, p0, Lax/bd/l;->Z:Lax/bd/k;

    .line 20
    #@14
    .line 21
    iget-object v2, p2, Lax/bd/z0;->a:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-interface {v0, p1, v2}, Lax/bd/k;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p1

    #@1a
    .line 27
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-eqz v0, :cond_1

    .line 32
    #@20
    .line 33
    invoke-virtual {p2, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p1

    #@24
    .line 37
    check-cast p1, Ljava/lang/Boolean;

    .line 38
    #@26
    .line 39
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result p1

    #@2a
    .line 43
    return p1

    #@2b
    .line 44
    :cond_1
    const-string v0, "1"

    .line 45
    #@2d
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    #@30
    .line 49
    move-result p1

    #@31
    .line 50
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object p1

    #@35
    .line 54
    invoke-virtual {p2, p1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p1

    #@39
    .line 58
    check-cast p1, Ljava/lang/Boolean;

    .line 59
    #@3b
    .line 60
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    #@3e
    .line 63
    move-result p1

    #@3f
    .line 64
    return p1
.end method

.method public final t()Landroid/os/Bundle;
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :try_start_0
    iget-object v2, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 7
    #@7
    .line 8
    iget-object v3, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 9
    #@9
    .line 10
    iget-object v4, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v2

    #@f
    .line 16
    if-nez v2, :cond_0

    .line 17
    #@11
    .line 18
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 19
    .line 20
    #@14
    .line 21
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 22
    #@16
    .line 23
    const-string v3, "Failed to load metadata: PackageManager is null"

    .line 24
    #@18
    .line 25
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    return-object v1

    #@1c
    .line 29
    :catch_0
    move-exception v2

    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_0
    invoke-static {v3}, Lax/oc/c;->a(Landroid/content/Context;)Lax/oc/b;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v2

    #@22
    .line 35
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v3

    #@26
    .line 39
    const/16 v5, 0x80

    .line 40
    #@28
    .line 41
    invoke-virtual {v2, v5, v3}, Lax/oc/b;->a(ILjava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v2

    #@2c
    .line 45
    if-nez v2, :cond_1

    .line 46
    #@2e
    .line 47
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 48
    .line 49
    #@31
    .line 50
    iget-object v2, v4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 51
    #@33
    .line 52
    const-string v3, "Failed to load metadata: ApplicationInfo is null"

    .line 53
    #@35
    .line 54
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 55
    .line 56
    #@38
    .line 57
    return-object v1

    #@39
    .line 58
    :cond_1
    iget-object v0, v2, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    #@3b
    .line 60
    return-object v0

    #@3c
    .line 61
    :goto_0
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 62
    #@3e
    .line 63
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 67
    #@43
    .line 68
    const-string v3, "Failed to load metadata: Package name not found"

    .line 69
    #@45
    .line 70
    invoke-virtual {v0, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    #@48
    .line 73
    return-object v1
.end method

.method public final u(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 3

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/l;->t()Landroid/os/Bundle;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    const/4 v1, 0x0

    #@8
    .line 9
    if-nez v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast p1, Lax/bd/d3;

    .line 14
    #@e
    .line 15
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 21
    #@15
    .line 22
    const-string v0, "Failed to load metadata: Metadata bundle is null"

    .line 23
    #@17
    .line 24
    invoke-virtual {p1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-object v1

    #@1b
    .line 28
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v2

    #@1f
    .line 32
    if-nez v2, :cond_1

    .line 33
    #@21
    .line 34
    return-object v1

    #@22
    .line 35
    :cond_1
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result p1

    #@26
    .line 39
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object p1

    #@2a
    .line 43
    return-object p1
.end method

.method public final v()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    const-string v0, "firebase_analytics_collection_deactivated"

    .line 9
    #@9
    .line 10
    invoke-virtual {p0, v0}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    if-eqz v0, :cond_0

    .line 15
    #@f
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v0

    #@13
    .line 20
    if-eqz v0, :cond_0

    .line 21
    #@15
    .line 22
    const/4 v0, 0x1

    #@16
    .line 23
    return v0

    #@17
    .line 24
    :cond_0
    const/4 v0, 0x0

    #@18
    .line 25
    return v0
.end method

.method public final w()Z
    .locals 1

    #@0
    .line 1
    const-string v0, "google_analytics_automatic_screen_reporting_enabled"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, v0}, Lax/bd/l;->u(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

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
    goto :goto_0

    #@f
    .line 16
    :cond_0
    const/4 v0, 0x0

    #@10
    .line 17
    return v0

    #@11
    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    #@12
    .line 19
    return v0
.end method

.method public final x(Ljava/lang/String;Z)Lax/bd/i4;
    .locals 4

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/l;->t()Landroid/os/Bundle;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    if-nez v1, :cond_0

    .line 13
    #@d
    .line 14
    iget-object v1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 15
    #@f
    .line 16
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 17
    .line 18
    #@12
    .line 19
    iget-object v1, v1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 20
    #@14
    .line 21
    const-string v2, "Failed to load metadata: Metadata bundle is null"

    .line 22
    #@16
    .line 23
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 24
    .line 25
    #@19
    .line 26
    const/4 v1, 0x0

    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_0
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v1

    #@1f
    .line 32
    :goto_0
    sget-object v2, Lax/bd/i4;->X:Lax/bd/i4;

    .line 33
    #@21
    .line 34
    if-nez v1, :cond_1

    .line 35
    #@23
    .line 36
    return-object v2

    #@24
    .line 37
    :cond_1
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    #@26
    .line 39
    invoke-virtual {v3, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v3

    #@2a
    .line 43
    if-eqz v3, :cond_2

    .line 44
    #@2c
    .line 45
    sget-object p1, Lax/bd/i4;->n0:Lax/bd/i4;

    .line 46
    #@2e
    .line 47
    return-object p1

    #@2f
    .line 48
    :cond_2
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    #@31
    .line 50
    invoke-virtual {v3, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    #@34
    .line 53
    move-result v3

    #@35
    .line 54
    if-eqz v3, :cond_3

    .line 55
    #@37
    .line 56
    sget-object p1, Lax/bd/i4;->Z:Lax/bd/i4;

    .line 57
    #@39
    .line 58
    return-object p1

    #@3a
    .line 59
    :cond_3
    if-eqz p2, :cond_4

    .line 60
    #@3c
    .line 61
    const-string p2, "eu_consent_policy"

    .line 62
    #@3e
    .line 63
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    #@41
    .line 66
    move-result p2

    #@42
    .line 67
    if-eqz p2, :cond_4

    .line 68
    #@44
    .line 69
    sget-object p1, Lax/bd/i4;->Y:Lax/bd/i4;

    .line 70
    #@46
    .line 71
    return-object p1

    #@47
    .line 72
    :cond_4
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 73
    #@49
    .line 74
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 78
    #@4e
    .line 79
    const-string v0, "Invalid manifest metadata for"

    .line 80
    #@50
    .line 81
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    #@53
    .line 84
    return-object v2
.end method
