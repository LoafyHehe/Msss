# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 7 methods • 0 annotations • max 13 registers

.class public final Lax/bd/p2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/y1;
.implements Lax/jq/b;
.implements Lax/zo/a;
.implements Lax/fd/d;
.implements Lax/wc/q0;


# instance fields
.field public q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/wc/p0;

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/wc/p0;->a()Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    return-object v0

    #@b
    .line 12
    :cond_0
    invoke-static {}, Lax/bg/u;->k()V

    .line 13
    .line 14
    #@e
    .line 15
    const/4 v0, 0x0

    #@f
    .line 16
    return-object v0
.end method

.method public synthetic b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    move-object v1, v0

    #@3
    .line 4
    check-cast v1, Lax/bd/b9;

    .line 5
    #@5
    .line 6
    move-object v2, p1

    #@6
    .line 7
    move v3, p2

    #@7
    .line 8
    move-object v4, p3

    #@8
    .line 9
    move-object v5, p4

    #@9
    .line 10
    move-object v6, p5

    #@a
    .line 11
    invoke-virtual/range {v1 .. v6}, Lax/bd/b9;->z(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public d(Lax/fd/i;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/gq/h;

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Lax/fd/i;->h()Ljava/lang/Exception;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    if-nez v1, :cond_1

    .line 10
    #@a
    .line 11
    invoke-virtual {p1}, Lax/fd/i;->j()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_0

    .line 16
    #@10
    .line 17
    const/4 p1, 0x0

    #@11
    .line 18
    invoke-virtual {v0, p1}, Lax/gq/h;->q(Ljava/lang/Throwable;)Z

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    :cond_0
    invoke-virtual {p1}, Lax/fd/i;->i()Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1

    #@19
    .line 26
    invoke-virtual {v0, p1}, Lax/gq/h;->f(Ljava/lang/Object;)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void

    #@1d
    .line 30
    :cond_1
    new-instance p1, Lax/jp/h$a;

    .line 31
    #@1f
    .line 32
    invoke-direct {p1, v1}, Lax/jp/h$a;-><init>(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v0, p1}, Lax/gq/h;->f(Ljava/lang/Object;)V

    .line 36
    .line 37
    #@25
    .line 38
    return-void
.end method

.method public e(Lax/jq/c;Lax/pp/c;)Ljava/lang/Object;
    .locals 5

    #@0
    .line 1
    instance-of v0, p2, Lax/jq/a;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    move-object v0, p2

    #@5
    .line 6
    check-cast v0, Lax/jq/a;

    .line 7
    #@7
    .line 8
    iget v1, v0, Lax/jq/a;->p0:I

    .line 9
    #@9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    #@b
    .line 12
    and-int v3, v1, v2

    .line 13
    #@d
    .line 14
    if-eqz v3, :cond_0

    .line 15
    #@f
    .line 16
    sub-int/2addr v1, v2

    #@10
    .line 17
    iput v1, v0, Lax/jq/a;->p0:I

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    new-instance v0, Lax/jq/a;

    .line 21
    #@15
    .line 22
    invoke-direct {v0, p0, p2}, Lax/jq/a;-><init>(Lax/bd/p2;Lax/pp/c;)V

    .line 23
    .line 24
    #@18
    .line 25
    :goto_0
    iget-object p2, v0, Lax/jq/a;->n0:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    iget v1, v0, Lax/jq/a;->p0:I

    .line 28
    #@1c
    .line 29
    const/4 v2, 0x1

    #@1d
    .line 30
    if-eqz v1, :cond_2

    .line 31
    #@1f
    .line 32
    if-ne v1, v2, :cond_1

    .line 33
    #@21
    .line 34
    iget-object p1, v0, Lax/jq/a;->Z:Lax/kq/n;

    .line 35
    #@23
    .line 36
    :try_start_0
    invoke-static {p2}, Lax/jp/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    #@26
    .line 39
    goto :goto_2

    #@27
    .line 40
    :catchall_0
    move-exception p2

    #@28
    .line 41
    goto :goto_4

    #@29
    .line 42
    :cond_1
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    #@2b
    .line 44
    invoke-static {p1}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 45
    .line 46
    #@2e
    .line 47
    const/4 p1, 0x0

    #@2f
    .line 48
    return-object p1

    #@30
    .line 49
    :cond_2
    invoke-static {p2}, Lax/jp/i;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    #@33
    .line 52
    new-instance p2, Lax/kq/n;

    .line 53
    #@35
    .line 54
    invoke-interface {v0}, Lax/np/d;->a()Lax/np/f;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v1

    #@39
    .line 58
    invoke-direct {p2, p1, v1}, Lax/kq/n;-><init>(Lax/jq/c;Lax/np/f;)V

    .line 59
    .line 60
    #@3c
    .line 61
    :try_start_1
    iput-object p2, v0, Lax/jq/a;->Z:Lax/kq/n;

    .line 62
    #@3e
    .line 63
    iput v2, v0, Lax/jq/a;->p0:I

    .line 64
    #@40
    .line 65
    iget-object p1, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    .line 66
    #@42
    .line 67
    check-cast p1, Lax/wp/p;

    .line 68
    #@44
    .line 69
    invoke-interface {p1, p2, v0}, Lax/wp/p;->i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@48
    .line 73
    sget-object v0, Lax/op/a;->q:Lax/op/a;

    .line 74
    #@4a
    .line 75
    if-ne p1, v0, :cond_3

    .line 76
    #@4c
    .line 77
    goto :goto_1

    #@4d
    .line 78
    :cond_3
    :try_start_2
    sget-object p1, Lax/jp/m;->a:Lax/jp/m;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 79
    #@4f
    .line 80
    :goto_1
    if-ne p1, v0, :cond_4

    .line 81
    #@51
    .line 82
    return-object v0

    #@52
    .line 83
    :cond_4
    move-object p1, p2

    #@53
    .line 84
    :goto_2
    invoke-virtual {p1}, Lax/pp/c;->o()V

    .line 85
    .line 86
    #@56
    .line 87
    sget-object p1, Lax/jp/m;->a:Lax/jp/m;

    .line 88
    #@58
    .line 89
    return-object p1

    #@59
    .line 90
    :goto_3
    move-object v4, p2

    #@5a
    .line 91
    move-object p2, p1

    #@5b
    .line 92
    move-object p1, v4

    #@5c
    .line 93
    goto :goto_4

    #@5d
    .line 94
    :catchall_1
    move-exception p1

    #@5e
    .line 95
    goto :goto_3

    #@5f
    .line 96
    :goto_4
    invoke-virtual {p1}, Lax/pp/c;->o()V

    .line 97
    .line 98
    #@62
    .line 99
    throw p2
.end method

.method public f(ILjava/lang/String;Ljava/util/List;ZZ)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/u2;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    add-int/lit8 p1, p1, -0x1

    .line 10
    #@a
    .line 11
    const/4 v1, 0x3

    #@b
    .line 12
    const/4 v2, 0x1

    #@c
    .line 13
    if-eqz p1, :cond_7

    .line 14
    #@e
    .line 15
    if-eq p1, v2, :cond_4

    .line 16
    #@10
    .line 17
    if-eq p1, v1, :cond_3

    .line 18
    #@12
    .line 19
    const/4 v3, 0x4

    #@13
    .line 20
    if-eq p1, v3, :cond_0

    .line 21
    #@15
    .line 22
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 23
    #@17
    .line 24
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object p1, p1, Lax/bd/w1;->u0:Lax/bd/u1;

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_0
    if-eqz p4, :cond_1

    .line 31
    #@1f
    .line 32
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 33
    #@21
    .line 34
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 35
    .line 36
    #@24
    .line 37
    iget-object p1, p1, Lax/bd/w1;->s0:Lax/bd/u1;

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_1
    if-nez p5, :cond_2

    .line 41
    #@29
    .line 42
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 43
    #@2b
    .line 44
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 45
    .line 46
    #@2e
    .line 47
    iget-object p1, p1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_2
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 51
    #@33
    .line 52
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 53
    .line 54
    #@36
    .line 55
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 56
    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :cond_3
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 59
    #@3b
    .line 60
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 61
    .line 62
    #@3e
    .line 63
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 64
    #@40
    .line 65
    goto :goto_0

    #@41
    .line 66
    :cond_4
    if-eqz p4, :cond_5

    .line 67
    #@43
    .line 68
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 69
    #@45
    .line 70
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 71
    .line 72
    #@48
    .line 73
    iget-object p1, p1, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 74
    #@4a
    .line 75
    goto :goto_0

    #@4b
    .line 76
    :cond_5
    if-nez p5, :cond_6

    .line 77
    #@4d
    .line 78
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 79
    #@4f
    .line 80
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 81
    .line 82
    #@52
    .line 83
    iget-object p1, p1, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 84
    #@54
    .line 85
    goto :goto_0

    #@55
    .line 86
    :cond_6
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 87
    #@57
    .line 88
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 89
    .line 90
    #@5a
    .line 91
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 92
    #@5c
    .line 93
    goto :goto_0

    #@5d
    .line 94
    :cond_7
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 95
    #@5f
    .line 96
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 97
    .line 98
    #@62
    .line 99
    iget-object p1, p1, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 100
    #@64
    .line 101
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 102
    .line 103
    #@67
    .line 104
    move-result p4

    #@68
    .line 105
    const/4 p5, 0x0

    #@69
    .line 106
    if-eq p4, v2, :cond_a

    .line 107
    #@6b
    .line 108
    const/4 v0, 0x2

    #@6c
    .line 109
    if-eq p4, v0, :cond_9

    .line 110
    #@6e
    .line 111
    if-eq p4, v1, :cond_8

    .line 112
    #@70
    .line 113
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 114
    .line 115
    #@73
    .line 116
    return-void

    #@74
    .line 117
    :cond_8
    invoke-interface {p3, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object p4

    #@78
    .line 121
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    #@7b
    .line 124
    move-result-object p5

    #@7c
    .line 125
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object p3

    #@80
    .line 129
    invoke-virtual {p1, p2, p4, p5, p3}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    #@83
    .line 132
    return-void

    #@84
    .line 133
    :cond_9
    invoke-interface {p3, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object p4

    #@88
    .line 137
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    #@8b
    .line 140
    move-result-object p3

    #@8c
    .line 141
    invoke-virtual {p1, p2, p4, p3}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    #@8f
    .line 144
    return-void

    #@90
    .line 145
    :cond_a
    invoke-interface {p3, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    #@93
    .line 148
    move-result-object p3

    #@94
    .line 149
    invoke-virtual {p1, p3, p2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    #@97
    .line 152
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/p2;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/oh/b;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/oh/b;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Lax/tf/e;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    sget-object v1, Lax/lh/k0;->a:Lax/lh/k0;

    .line 13
    #@d
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-static {v0}, Lax/lh/k0;->a(Lax/tf/e;)Lax/lh/b;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    return-object v0
.end method
