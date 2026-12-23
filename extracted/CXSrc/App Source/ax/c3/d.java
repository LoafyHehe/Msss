# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 9 methods • 0 annotations • max 16 registers

.class public final Lax/c3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/q0;


# instance fields
.field private final a:Lax/k3/r;

.field private b:Lax/k3/n;

.field private c:Lax/k3/o;


# direct methods
.method public constructor <init>(Lax/k3/r;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/d;->a:Lax/k3/r;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static synthetic g(Lax/k3/n;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    invoke-static {p0}, Lax/c3/d;->h(Lax/k3/n;)Ljava/lang/String;

    #@3
    move-result-object p0

    #@4
    return-object p0
.end method

.method private static synthetic h(Lax/k3/n;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    invoke-interface {p0}, Lax/k3/n;->d()Lax/k3/n;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object p0

    #@8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    return-object p0
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Lax/k3/n;

    .line 8
    #@8
    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, Lax/k3/n;->a(JJ)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public b(Lax/k3/g0;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Lax/k3/n;

    .line 8
    #@8
    .line 9
    iget-object v1, p0, Lax/c3/d;->c:Lax/k3/o;

    .line 10
    #@a
    .line 11
    invoke-static {v1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v1

    #@e
    .line 15
    check-cast v1, Lax/k3/o;

    .line 16
    #@10
    .line 17
    invoke-interface {v0, v1, p1}, Lax/k3/n;->j(Lax/k3/o;Lax/k3/g0;)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result p1

    #@14
    .line 21
    return p1
.end method

.method public c()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    invoke-interface {v0}, Lax/k3/n;->c()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v1, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 10
    #@a
    .line 11
    :cond_0
    iput-object v1, p0, Lax/c3/d;->c:Lax/k3/o;

    .line 12
    #@c
    .line 13
    return-void
.end method

.method public d()J
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d;->c:Lax/k3/o;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-interface {v0}, Lax/k3/o;->getPosition()J

    .line 6
    .line 7
    #@7
    .line 8
    move-result-wide v0

    #@8
    .line 9
    return-wide v0

    #@9
    .line 10
    :cond_0
    const-wide/16 v0, -0x1

    .line 11
    #@b
    .line 12
    return-wide v0
.end method

.method public e()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    goto :goto_0

    #@5
    .line 6
    :cond_0
    invoke-interface {v0}, Lax/k3/n;->d()Lax/k3/n;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v0

    #@9
    .line 10
    instance-of v1, v0, Lax/d4/d;

    .line 11
    #@b
    .line 12
    if-eqz v1, :cond_1

    .line 13
    #@d
    .line 14
    check-cast v0, Lax/d4/d;

    .line 15
    #@f
    .line 16
    invoke-virtual {v0}, Lax/d4/d;->m()V

    .line 17
    .line 18
    #@12
    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public f(Lax/j2/h;Landroid/net/Uri;Ljava/util/Map;JJLax/k3/p;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/j2/h;",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;JJ",
            "Lax/k3/p;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    new-instance v1, Lax/k3/j;

    .line 2
    #@2
    .line 3
    move-object v2, p1

    #@3
    .line 4
    move-wide v3, p4

    #@4
    .line 5
    move-wide v5, p6

    #@5
    .line 6
    invoke-direct/range {v1 .. v6}, Lax/k3/j;-><init>(Lax/j2/h;JJ)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v1, p0, Lax/c3/d;->c:Lax/k3/o;

    .line 10
    #@a
    .line 11
    iget-object p1, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 12
    #@c
    .line 13
    if-eqz p1, :cond_0

    .line 14
    #@e
    .line 15
    return-void

    #@f
    .line 16
    :cond_0
    iget-object p1, p0, Lax/c3/d;->a:Lax/k3/r;

    .line 17
    #@11
    .line 18
    invoke-interface {p1, p2, p3}, Lax/k3/r;->h(Landroid/net/Uri;Ljava/util/Map;)[Lax/k3/n;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p1

    #@15
    .line 22
    array-length p3, p1

    #@16
    .line 23
    invoke-static {p3}, Lax/nf/x;->q(I)Lax/nf/x$a;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p3

    #@1a
    .line 27
    array-length p4, p1

    #@1b
    .line 28
    const/4 p5, 0x0

    #@1c
    .line 29
    const/4 p6, 0x1

    #@1d
    .line 30
    if-ne p4, p6, :cond_1

    .line 31
    #@1f
    .line 32
    aget-object p1, p1, p5

    .line 33
    #@21
    .line 34
    iput-object p1, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 35
    #@23
    .line 36
    goto/16 :goto_7

    .line 37
    #@25
    .line 38
    :cond_1
    array-length p4, p1

    #@26
    .line 39
    const/4 p7, 0x0

    #@27
    .line 40
    :goto_0
    if-ge p7, p4, :cond_7

    .line 41
    #@29
    .line 42
    aget-object v0, p1, p7

    .line 43
    #@2b
    .line 44
    :try_start_0
    invoke-interface {v0, v1}, Lax/k3/n;->g(Lax/k3/o;)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v2

    #@2f
    .line 48
    if-eqz v2, :cond_2

    .line 49
    #@31
    .line 50
    iput-object v0, p0, Lax/c3/d;->b:Lax/k3/n;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    #@33
    .line 52
    invoke-static {p6}, Lax/m2/a;->g(Z)V

    .line 53
    .line 54
    #@36
    .line 55
    invoke-interface {v1}, Lax/k3/o;->j()V

    .line 56
    .line 57
    #@39
    .line 58
    goto :goto_6

    #@3a
    .line 59
    :catchall_0
    move-exception v0

    #@3b
    .line 60
    move-object p1, v0

    #@3c
    .line 61
    goto :goto_3

    #@3d
    .line 62
    :catch_0
    nop

    #@3e
    .line 63
    goto :goto_4

    #@3f
    .line 64
    :cond_2
    :try_start_1
    invoke-interface {v0}, Lax/k3/n;->k()Ljava/util/List;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v0

    #@43
    .line 68
    invoke-virtual {p3, v0}, Lax/nf/x$a;->j(Ljava/lang/Iterable;)Lax/nf/x$a;
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    #@46
    .line 71
    iget-object v0, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 72
    #@48
    .line 73
    if-nez v0, :cond_4

    .line 74
    #@4a
    .line 75
    invoke-interface {v1}, Lax/k3/o;->getPosition()J

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-wide v5

    #@4e
    .line 79
    cmp-long v0, v5, v3

    .line 80
    #@50
    .line 81
    if-nez v0, :cond_3

    .line 82
    #@52
    .line 83
    goto :goto_1

    #@53
    .line 84
    :cond_3
    const/4 v0, 0x0

    #@54
    .line 85
    goto :goto_2

    #@55
    .line 86
    :cond_4
    :goto_1
    const/4 v0, 0x1

    #@56
    .line 87
    :goto_2
    invoke-static {v0}, Lax/m2/a;->g(Z)V

    .line 88
    .line 89
    #@59
    .line 90
    invoke-interface {v1}, Lax/k3/o;->j()V

    .line 91
    .line 92
    #@5c
    .line 93
    goto :goto_5

    #@5d
    .line 94
    :goto_3
    iget-object p2, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 95
    #@5f
    .line 96
    if-nez p2, :cond_5

    .line 97
    #@61
    .line 98
    invoke-interface {v1}, Lax/k3/o;->getPosition()J

    .line 99
    .line 100
    #@64
    .line 101
    move-result-wide p2

    #@65
    .line 102
    cmp-long p4, p2, v3

    .line 103
    #@67
    .line 104
    if-nez p4, :cond_6

    .line 105
    #@69
    .line 106
    :cond_5
    const/4 p5, 0x1

    #@6a
    .line 107
    :cond_6
    invoke-static {p5}, Lax/m2/a;->g(Z)V

    .line 108
    .line 109
    #@6d
    .line 110
    invoke-interface {v1}, Lax/k3/o;->j()V

    .line 111
    .line 112
    #@70
    .line 113
    throw p1

    #@71
    .line 114
    :goto_4
    iget-object v0, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 115
    #@73
    .line 116
    if-nez v0, :cond_4

    .line 117
    #@75
    .line 118
    invoke-interface {v1}, Lax/k3/o;->getPosition()J

    .line 119
    .line 120
    #@78
    .line 121
    move-result-wide v5

    #@79
    .line 122
    cmp-long v0, v5, v3

    .line 123
    #@7b
    .line 124
    if-nez v0, :cond_3

    .line 125
    #@7d
    .line 126
    goto :goto_1

    #@7e
    .line 127
    :goto_5
    add-int/lit8 p7, p7, 0x1

    .line 128
    #@80
    .line 129
    goto :goto_0

    #@81
    .line 130
    :cond_7
    :goto_6
    iget-object p4, p0, Lax/c3/d;->b:Lax/k3/n;

    .line 131
    #@83
    .line 132
    if-eqz p4, :cond_8

    .line 133
    #@85
    .line 134
    move-object p1, p4

    #@86
    .line 135
    :goto_7
    invoke-interface {p1, p8}, Lax/k3/n;->b(Lax/k3/p;)V

    .line 136
    .line 137
    #@89
    .line 138
    return-void

    #@8a
    .line 139
    :cond_8
    new-instance p4, Lax/c3/o1;

    .line 140
    #@8c
    .line 141
    new-instance p6, Ljava/lang/StringBuilder;

    .line 142
    #@8e
    .line 143
    const-string p7, "None of the available extractors ("

    .line 144
    #@90
    .line 145
    invoke-direct {p6, p7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    #@93
    .line 148
    const-string p7, ", "

    .line 149
    #@95
    .line 150
    invoke-static {p7}, Lax/mf/g;->g(Ljava/lang/String;)Lax/mf/g;

    .line 151
    .line 152
    #@98
    .line 153
    move-result-object p7

    #@99
    .line 154
    invoke-static {p1}, Lax/nf/x;->u([Ljava/lang/Object;)Lax/nf/x;

    .line 155
    .line 156
    #@9c
    .line 157
    move-result-object p1

    #@9d
    .line 158
    new-instance p8, Lax/c3/c;

    .line 159
    #@9f
    .line 160
    invoke-direct {p8, p5}, Lax/c3/c;-><init>(B)V

    .line 161
    .line 162
    #@a2
    .line 163
    invoke-static {p1, p8}, Lax/nf/d0;->i(Ljava/util/List;Lax/mf/f;)Ljava/util/List;

    .line 164
    .line 165
    #@a5
    .line 166
    move-result-object p1

    #@a6
    .line 167
    invoke-virtual {p7, p1}, Lax/mf/g;->d(Ljava/lang/Iterable;)Ljava/lang/String;

    .line 168
    .line 169
    #@a9
    .line 170
    move-result-object p1

    #@aa
    .line 171
    invoke-virtual {p6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    #@ad
    .line 174
    const-string p1, ") could read the stream."

    .line 175
    #@af
    .line 176
    invoke-virtual {p6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    #@b2
    .line 179
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-object p1

    #@b6
    .line 183
    invoke-static {p2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object p2

    #@ba
    .line 187
    check-cast p2, Landroid/net/Uri;

    .line 188
    #@bc
    .line 189
    invoke-virtual {p3}, Lax/nf/x$a;->k()Lax/nf/x;

    .line 190
    .line 191
    #@bf
    .line 192
    move-result-object p3

    #@c0
    .line 193
    invoke-direct {p4, p1, p2, p3}, Lax/c3/o1;-><init>(Ljava/lang/String;Landroid/net/Uri;Ljava/util/List;)V

    .line 194
    .line 195
    #@c3
    .line 196
    throw p4
.end method
