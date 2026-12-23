# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 0 annotations • max 15 registers

.class public final Lax/bd/b2;
.super Lax/bd/n8;
.source "SourceFile"


# virtual methods
.method public final l()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public final m()Z
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/n8;->j()V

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
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 9
    #@9
    .line 10
    const-string v1, "connectivity"

    .line 11
    #@b
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 17
    #@11
    .line 18
    const/4 v1, 0x0

    #@12
    .line 19
    if-eqz v0, :cond_0

    .line 20
    #@14
    .line 21
    :try_start_0
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    #@18
    .line 25
    goto :goto_0

    #@19
    .line 26
    :catch_0
    nop

    #@1a
    .line 27
    :cond_0
    :goto_0
    if-eqz v1, :cond_1

    .line 28
    #@1c
    .line 29
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v0

    #@20
    .line 33
    if-eqz v0, :cond_1

    .line 34
    #@22
    .line 35
    const/4 v0, 0x1

    #@23
    .line 36
    return v0

    #@24
    .line 37
    :cond_1
    const/4 v0, 0x0

    #@25
    .line 38
    return v0
.end method

.method public final n(Ljava/lang/String;Lax/bd/o8;Lax/xc/s5;Lax/bd/y1;)V
    .locals 10

    #@0
    .line 1
    iget-object v0, p2, Lax/bd/o8;->a:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v1, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 11
    .line 12
    #@c
    .line 13
    :try_start_0
    new-instance v2, Ljava/net/URI;

    .line 14
    #@e
    .line 15
    invoke-direct {v2, v0}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    #@11
    .line 18
    invoke-virtual {v2}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v6

    #@15
    .line 22
    iget-object v2, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 23
    #@17
    .line 24
    invoke-virtual {v2}, Lax/bd/b9;->j0()Lax/bd/e9;

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-virtual {p3}, Lax/xc/x7;->e()[B

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v7

    #@1e
    .line 31
    iget-object p3, v1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 32
    #@20
    .line 33
    invoke-static {p3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 34
    .line 35
    #@23
    .line 36
    new-instance v3, Lax/bd/a2;

    .line 37
    #@25
    .line 38
    iget-object p2, p2, Lax/bd/o8;->b:Ljava/util/Map;

    .line 39
    #@27
    .line 40
    if-nez p2, :cond_0

    .line 41
    #@29
    .line 42
    sget-object p2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    #@2b
    .line 44
    :cond_0
    move-object v4, p0

    #@2c
    .line 45
    move-object v5, p1

    #@2d
    .line 46
    move-object v8, p2

    #@2e
    .line 47
    move-object v9, p4

    #@2f
    .line 48
    :try_start_1
    invoke-direct/range {v3 .. v9}, Lax/bd/a2;-><init>(Lax/bd/b2;Ljava/lang/String;Ljava/net/URL;[BLjava/util/Map;Lax/bd/y1;)V

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {p3, v3}, Lax/bd/z2;->u(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_1

    .line 52
    .line 53
    #@35
    .line 54
    return-void

    #@36
    .line 55
    :catch_0
    move-object v5, p1

    #@37
    .line 56
    :catch_1
    iget-object p1, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 57
    #@39
    .line 58
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 62
    #@3e
    .line 63
    invoke-static {v5}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p2

    #@42
    .line 67
    const-string p3, "Failed to parse URL. Not uploading MeasurementBatch. appId"

    .line 68
    #@44
    .line 69
    invoke-virtual {p1, p3, p2, v0}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    #@47
    .line 72
    return-void
.end method
