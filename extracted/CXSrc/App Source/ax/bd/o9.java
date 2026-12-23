# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 0 annotations • max 8 registers

.class public final Lax/bd/o9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lax/bd/d3;


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/o9;->a:Lax/bd/d3;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/o9;->a:Lax/bd/d3;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 6
    #@6
    .line 7
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lax/bd/d3;->a()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v1

    #@10
    .line 17
    if-nez v1, :cond_3

    .line 18
    #@12
    .line 19
    invoke-virtual {p1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v1

    #@16
    .line 23
    if-eqz v1, :cond_0

    .line 24
    #@18
    .line 25
    const/4 p1, 0x0

    #@19
    .line 26
    goto :goto_1

    #@1a
    .line 27
    :cond_0
    const/4 v1, 0x1

    #@1b
    .line 28
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v3

    #@1f
    .line 32
    if-ne v1, v3, :cond_1

    .line 33
    #@21
    .line 34
    const-string p2, "auto"

    .line 35
    #@23
    .line 36
    :cond_1
    new-instance v1, Landroid/net/Uri$Builder;

    .line 37
    #@25
    .line 38
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 39
    .line 40
    #@28
    .line 41
    invoke-virtual {v1, p2}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object p2

    #@2f
    .line 48
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p2

    #@33
    .line 52
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    #@36
    .line 55
    move-result v3

    #@37
    .line 56
    if-eqz v3, :cond_2

    .line 57
    #@39
    .line 58
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v3

    #@3d
    .line 62
    check-cast v3, Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v4

    #@43
    .line 68
    invoke-virtual {v1, v3, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 69
    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :cond_2
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object p1

    #@4b
    .line 76
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object p1

    #@4f
    .line 80
    :goto_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    #@52
    .line 83
    move-result p2

    #@53
    .line 84
    if-nez p2, :cond_3

    .line 85
    #@55
    .line 86
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 87
    .line 88
    #@58
    .line 89
    iget-object p2, v2, Lax/bd/k2;->F0:Lax/bd/j2;

    .line 90
    #@5a
    .line 91
    invoke-virtual {p2, p1}, Lax/bd/j2;->b(Ljava/lang/String;)V

    .line 92
    .line 93
    #@5d
    .line 94
    iget-object p1, v2, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 95
    #@5f
    .line 96
    iget-object p2, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 97
    #@61
    .line 98
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    #@64
    .line 101
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 102
    .line 103
    #@67
    .line 104
    move-result-wide v0

    #@68
    .line 105
    invoke-virtual {p1, v0, v1}, Lax/bd/h2;->b(J)V

    .line 106
    .line 107
    #@6b
    .line 108
    :cond_3
    return-void
.end method

.method public final b()Z
    .locals 5

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/o9;->c()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-nez v0, :cond_0

    .line 6
    #@6
    .line 7
    goto :goto_0

    #@7
    .line 8
    :cond_0
    iget-object v0, p0, Lax/bd/o9;->a:Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v1, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    #@e
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    #@11
    .line 18
    move-result-wide v1

    #@12
    .line 19
    iget-object v3, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 20
    #@14
    .line 21
    invoke-static {v3}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v3, v3, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 25
    #@19
    .line 26
    invoke-virtual {v3}, Lax/bd/h2;->a()J

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-wide v3

    #@1d
    .line 30
    sub-long/2addr v1, v3

    #@1e
    .line 31
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 32
    #@20
    .line 33
    const/4 v3, 0x0

    #@21
    .line 34
    sget-object v4, Lax/bd/a1;->k0:Lax/bd/z0;

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, v3, v4}, Lax/bd/l;->p(Ljava/lang/String;Lax/bd/z0;)J

    .line 37
    .line 38
    #@26
    .line 39
    move-result-wide v3

    #@27
    .line 40
    cmp-long v0, v1, v3

    .line 41
    #@29
    .line 42
    if-lez v0, :cond_1

    .line 43
    #@2b
    .line 44
    const/4 v0, 0x1

    #@2c
    .line 45
    return v0

    #@2d
    .line 46
    :cond_1
    :goto_0
    const/4 v0, 0x0

    #@2e
    .line 47
    return v0
.end method

.method public final c()Z
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/o9;->a:Lax/bd/d3;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 4
    #@4
    .line 5
    invoke-static {v0}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v0, v0, Lax/bd/k2;->G0:Lax/bd/h2;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/bd/h2;->a()J

    .line 11
    .line 12
    #@c
    .line 13
    move-result-wide v0

    #@d
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    #@f
    .line 16
    cmp-long v4, v0, v2

    .line 17
    #@11
    .line 18
    if-lez v4, :cond_0

    .line 19
    #@13
    .line 20
    const/4 v0, 0x1

    #@14
    .line 21
    return v0

    #@15
    .line 22
    :cond_0
    const/4 v0, 0x0

    #@16
    .line 23
    return v0
.end method
