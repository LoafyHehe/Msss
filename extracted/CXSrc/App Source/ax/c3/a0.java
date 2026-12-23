# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 13 methods • 1 annotations • max 16 registers

.class public final Lax/c3/a0;
.super Lax/c3/p1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/a0$a;,
        Lax/c3/a0$b;
    }
.end annotation


# instance fields
.field private final m:Z

.field private final n:Lax/j2/i0$c;

.field private final o:Lax/j2/i0$b;

.field private p:Lax/c3/a0$a;

.field private q:Lax/c3/z;

.field private r:Z

.field private s:Z

.field private t:Z


# direct methods
.method public constructor <init>(Lax/c3/d0;Z)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/c3/p1;-><init>(Lax/c3/d0;)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x1

    #@4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    #@6
    .line 7
    invoke-interface {p1}, Lax/c3/d0;->k()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result p2

    #@a
    .line 11
    if-eqz p2, :cond_0

    .line 12
    #@c
    .line 13
    const/4 p2, 0x1

    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    const/4 p2, 0x0

    #@f
    .line 16
    :goto_0
    iput-boolean p2, p0, Lax/c3/a0;->m:Z

    .line 17
    #@11
    .line 18
    new-instance p2, Lax/j2/i0$c;

    .line 19
    #@13
    .line 20
    invoke-direct {p2}, Lax/j2/i0$c;-><init>()V

    .line 21
    .line 22
    #@16
    .line 23
    iput-object p2, p0, Lax/c3/a0;->n:Lax/j2/i0$c;

    .line 24
    #@18
    .line 25
    new-instance p2, Lax/j2/i0$b;

    .line 26
    #@1a
    .line 27
    invoke-direct {p2}, Lax/j2/i0$b;-><init>()V

    .line 28
    .line 29
    #@1d
    .line 30
    iput-object p2, p0, Lax/c3/a0;->o:Lax/j2/i0$b;

    .line 31
    #@1f
    .line 32
    invoke-interface {p1}, Lax/c3/d0;->n()Lax/j2/i0;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object p2

    #@23
    .line 36
    if-eqz p2, :cond_1

    .line 37
    #@25
    .line 38
    const/4 p1, 0x0

    #@26
    .line 39
    invoke-static {p2, p1, p1}, Lax/c3/a0$a;->v(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)Lax/c3/a0$a;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object p1

    #@2a
    .line 43
    iput-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 44
    #@2c
    .line 45
    iput-boolean v0, p0, Lax/c3/a0;->t:Z

    .line 46
    #@2e
    .line 47
    return-void

    #@2f
    .line 48
    :cond_1
    invoke-interface {p1}, Lax/c3/d0;->f()Lax/j2/v;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p1

    #@33
    .line 52
    invoke-static {p1}, Lax/c3/a0$a;->u(Lax/j2/v;)Lax/c3/a0$a;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object p1

    #@37
    .line 56
    iput-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 57
    #@39
    .line 58
    return-void
.end method

.method private V(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/c3/a0$a;->s(Lax/c3/a0$a;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 10
    #@a
    .line 11
    invoke-static {v0}, Lax/c3/a0$a;->s(Lax/c3/a0$a;)Ljava/lang/Object;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    if-eqz v0, :cond_0

    .line 20
    #@14
    .line 21
    sget-object p1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    :cond_0
    return-object p1
.end method

.method private W(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/c3/a0$a;->s(Lax/c3/a0$a;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v0

    #@e
    .line 15
    if-eqz v0, :cond_0

    .line 16
    #@10
    .line 17
    iget-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 18
    #@12
    .line 19
    invoke-static {p1}, Lax/c3/a0$a;->s(Lax/c3/a0$a;)Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p1

    #@16
    .line 23
    :cond_0
    return-object p1
.end method

.method private Y(J)Z
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/c3/z;->q:Lax/c3/d0$b;

    .line 6
    #@6
    .line 7
    iget-object v2, v2, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1, v2}, Lax/c3/a0$a;->b(Ljava/lang/Object;)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    const/4 v2, -0x1

    #@d
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    #@f
    .line 16
    const/4 p1, 0x0

    #@10
    .line 17
    return p1

    #@11
    .line 18
    :cond_0
    iget-object v2, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 19
    #@13
    .line 20
    iget-object v3, p0, Lax/c3/a0;->o:Lax/j2/i0$b;

    .line 21
    #@15
    .line 22
    invoke-virtual {v2, v1, v3}, Lax/j2/i0;->f(ILax/j2/i0$b;)Lax/j2/i0$b;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v1

    #@19
    .line 26
    iget-wide v1, v1, Lax/j2/i0$b;->d:J

    .line 27
    #@1b
    .line 28
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    #@20
    .line 33
    cmp-long v5, v1, v3

    .line 34
    #@22
    .line 35
    if-eqz v5, :cond_1

    .line 36
    #@24
    .line 37
    cmp-long v3, p1, v1

    .line 38
    #@26
    .line 39
    if-ltz v3, :cond_1

    .line 40
    #@28
    .line 41
    const-wide/16 p1, 0x1

    .line 42
    #@2a
    .line 43
    sub-long/2addr v1, p1

    #@2b
    .line 44
    const-wide/16 p1, 0x0

    .line 45
    #@2d
    .line 46
    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 47
    .line 48
    #@30
    .line 49
    move-result-wide p1

    #@31
    .line 50
    :cond_1
    invoke-virtual {v0, p1, p2}, Lax/c3/z;->w(J)V

    .line 51
    .line 52
    #@34
    .line 53
    const/4 p1, 0x1

    #@35
    .line 54
    return p1
.end method


# virtual methods
.method public C()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-boolean v0, p0, Lax/c3/a0;->s:Z

    .line 3
    #@3
    .line 4
    iput-boolean v0, p0, Lax/c3/a0;->r:Z

    .line 5
    #@5
    .line 6
    invoke-super {p0}, Lax/c3/h;->C()V

    .line 7
    .line 8
    #@8
    .line 9
    return-void
.end method

.method public K(Lax/c3/d0$b;)Lax/c3/d0$b;
    .locals 1

    #@0
    .line 1
    iget-object v0, p1, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, v0}, Lax/c3/a0;->V(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-virtual {p1, v0}, Lax/c3/d0$b;->a(Ljava/lang/Object;)Lax/c3/d0$b;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    return-object p1
.end method

.method public Q(Lax/j2/i0;)V
    .locals 14

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/a0;->s:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0, p1}, Lax/c3/a0$a;->t(Lax/j2/i0;)Lax/c3/a0$a;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    iput-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 12
    #@c
    .line 13
    iget-object p1, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 14
    #@e
    .line 15
    if-eqz p1, :cond_5

    .line 16
    #@10
    .line 17
    invoke-virtual {p1}, Lax/c3/z;->p()J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide v0

    #@14
    .line 21
    invoke-direct {p0, v0, v1}, Lax/c3/a0;->Y(J)Z

    .line 22
    .line 23
    #@17
    .line 24
    goto/16 :goto_3

    .line 25
    #@19
    .line 26
    :cond_0
    invoke-virtual {p1}, Lax/j2/i0;->q()Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v0

    #@1d
    .line 30
    if-eqz v0, :cond_2

    .line 31
    #@1f
    .line 32
    iget-boolean v0, p0, Lax/c3/a0;->t:Z

    .line 33
    #@21
    .line 34
    if-eqz v0, :cond_1

    .line 35
    #@23
    .line 36
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 37
    #@25
    .line 38
    invoke-virtual {v0, p1}, Lax/c3/a0$a;->t(Lax/j2/i0;)Lax/c3/a0$a;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object p1

    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_1
    sget-object v0, Lax/j2/i0$c;->q:Ljava/lang/Object;

    .line 44
    #@2c
    .line 45
    sget-object v1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 46
    #@2e
    .line 47
    invoke-static {p1, v0, v1}, Lax/c3/a0$a;->v(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)Lax/c3/a0$a;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object p1

    #@32
    .line 51
    :goto_0
    iput-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 52
    #@34
    .line 53
    goto/16 :goto_3

    .line 54
    #@36
    .line 55
    :cond_2
    iget-object v0, p0, Lax/c3/a0;->n:Lax/j2/i0$c;

    .line 56
    #@38
    .line 57
    const/4 v1, 0x0

    #@39
    .line 58
    invoke-virtual {p1, v1, v0}, Lax/j2/i0;->n(ILax/j2/i0$c;)Lax/j2/i0$c;

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v0, p0, Lax/c3/a0;->n:Lax/j2/i0$c;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v0}, Lax/j2/i0$c;->c()J

    .line 64
    .line 65
    #@41
    .line 66
    move-result-wide v2

    #@42
    .line 67
    iget-object v0, p0, Lax/c3/a0;->n:Lax/j2/i0$c;

    .line 68
    #@44
    .line 69
    iget-object v0, v0, Lax/j2/i0$c;->a:Ljava/lang/Object;

    .line 70
    #@46
    .line 71
    iget-object v4, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 72
    #@48
    .line 73
    if-eqz v4, :cond_3

    .line 74
    #@4a
    .line 75
    invoke-virtual {v4}, Lax/c3/z;->s()J

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-wide v4

    #@4e
    .line 79
    iget-object v6, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 80
    #@50
    .line 81
    iget-object v7, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 82
    #@52
    .line 83
    iget-object v7, v7, Lax/c3/z;->q:Lax/c3/d0$b;

    .line 84
    #@54
    .line 85
    iget-object v7, v7, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 86
    #@56
    .line 87
    iget-object v8, p0, Lax/c3/a0;->o:Lax/j2/i0$b;

    .line 88
    #@58
    .line 89
    invoke-virtual {v6, v7, v8}, Lax/c3/w;->h(Ljava/lang/Object;Lax/j2/i0$b;)Lax/j2/i0$b;

    .line 90
    .line 91
    #@5b
    .line 92
    iget-object v6, p0, Lax/c3/a0;->o:Lax/j2/i0$b;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v6}, Lax/j2/i0$b;->o()J

    .line 95
    .line 96
    #@60
    .line 97
    move-result-wide v6

    #@61
    .line 98
    add-long/2addr v6, v4

    #@62
    .line 99
    iget-object v4, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 100
    #@64
    .line 101
    iget-object v5, p0, Lax/c3/a0;->n:Lax/j2/i0$c;

    .line 102
    #@66
    .line 103
    invoke-virtual {v4, v1, v5}, Lax/j2/i0;->n(ILax/j2/i0$c;)Lax/j2/i0$c;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object v1

    #@6a
    .line 107
    invoke-virtual {v1}, Lax/j2/i0$c;->c()J

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-wide v4

    #@6e
    .line 111
    cmp-long v1, v6, v4

    .line 112
    #@70
    .line 113
    if-eqz v1, :cond_3

    .line 114
    #@72
    .line 115
    move-wide v12, v6

    #@73
    .line 116
    goto :goto_1

    #@74
    .line 117
    :cond_3
    move-wide v12, v2

    #@75
    .line 118
    :goto_1
    iget-object v9, p0, Lax/c3/a0;->n:Lax/j2/i0$c;

    .line 119
    #@77
    .line 120
    iget-object v10, p0, Lax/c3/a0;->o:Lax/j2/i0$b;

    .line 121
    #@79
    .line 122
    const/4 v11, 0x0

    #@7a
    .line 123
    move-object v8, p1

    #@7b
    .line 124
    invoke-virtual/range {v8 .. v13}, Lax/j2/i0;->j(Lax/j2/i0$c;Lax/j2/i0$b;IJ)Landroid/util/Pair;

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-object p1

    #@7f
    .line 128
    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 129
    #@81
    .line 130
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 131
    #@83
    .line 132
    check-cast p1, Ljava/lang/Long;

    .line 133
    #@85
    .line 134
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 135
    .line 136
    #@88
    .line 137
    move-result-wide v2

    #@89
    .line 138
    iget-boolean p1, p0, Lax/c3/a0;->t:Z

    .line 139
    #@8b
    .line 140
    if-eqz p1, :cond_4

    .line 141
    #@8d
    .line 142
    iget-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 143
    #@8f
    .line 144
    invoke-virtual {p1, v8}, Lax/c3/a0$a;->t(Lax/j2/i0;)Lax/c3/a0$a;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object p1

    #@93
    .line 148
    goto :goto_2

    #@94
    .line 149
    :cond_4
    invoke-static {v8, v0, v1}, Lax/c3/a0$a;->v(Lax/j2/i0;Ljava/lang/Object;Ljava/lang/Object;)Lax/c3/a0$a;

    .line 150
    .line 151
    #@97
    .line 152
    move-result-object p1

    #@98
    .line 153
    :goto_2
    iput-object p1, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 154
    #@9a
    .line 155
    iget-object p1, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 156
    #@9c
    .line 157
    if-eqz p1, :cond_5

    .line 158
    #@9e
    .line 159
    invoke-direct {p0, v2, v3}, Lax/c3/a0;->Y(J)Z

    .line 160
    .line 161
    #@a1
    .line 162
    move-result v0

    #@a2
    .line 163
    if-eqz v0, :cond_5

    .line 164
    #@a4
    .line 165
    iget-object p1, p1, Lax/c3/z;->q:Lax/c3/d0$b;

    .line 166
    #@a6
    .line 167
    iget-object v0, p1, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 168
    #@a8
    .line 169
    invoke-direct {p0, v0}, Lax/c3/a0;->W(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    #@ab
    .line 172
    move-result-object v0

    #@ac
    .line 173
    invoke-virtual {p1, v0}, Lax/c3/d0$b;->a(Ljava/lang/Object;)Lax/c3/d0$b;

    .line 174
    .line 175
    #@af
    .line 176
    move-result-object p1

    #@b0
    .line 177
    goto :goto_4

    #@b1
    .line 178
    :cond_5
    :goto_3
    const/4 p1, 0x0

    #@b2
    .line 179
    :goto_4
    const/4 v0, 0x1

    #@b3
    .line 180
    iput-boolean v0, p0, Lax/c3/a0;->t:Z

    .line 181
    #@b5
    .line 182
    iput-boolean v0, p0, Lax/c3/a0;->s:Z

    .line 183
    #@b7
    .line 184
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 185
    #@b9
    .line 186
    invoke-virtual {p0, v0}, Lax/c3/a;->B(Lax/j2/i0;)V

    .line 187
    .line 188
    #@bc
    .line 189
    if-eqz p1, :cond_6

    .line 190
    #@be
    .line 191
    iget-object v0, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 192
    #@c0
    .line 193
    invoke-static {v0}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-object v0

    #@c4
    .line 197
    check-cast v0, Lax/c3/z;

    .line 198
    #@c6
    .line 199
    invoke-virtual {v0, p1}, Lax/c3/z;->o(Lax/c3/d0$b;)V

    .line 200
    .line 201
    #@c9
    .line 202
    :cond_6
    return-void
.end method

.method public T()V
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/a0;->m:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 v0, 0x1

    #@5
    .line 6
    iput-boolean v0, p0, Lax/c3/a0;->r:Z

    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/c3/p1;->S()V

    .line 9
    .line 10
    #@a
    .line 11
    :cond_0
    return-void
.end method

.method public U(Lax/c3/d0$b;Lax/g3/b;J)Lax/c3/z;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/c3/z;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lax/c3/z;-><init>(Lax/c3/d0$b;Lax/g3/b;J)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object p2, p0, Lax/c3/p1;->k:Lax/c3/d0;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, p2}, Lax/c3/z;->y(Lax/c3/d0;)V

    .line 9
    .line 10
    #@a
    .line 11
    iget-boolean p2, p0, Lax/c3/a0;->s:Z

    .line 12
    #@c
    .line 13
    if-eqz p2, :cond_0

    .line 14
    #@e
    .line 15
    iget-object p2, p1, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    invoke-direct {p0, p2}, Lax/c3/a0;->W(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p2

    #@14
    .line 21
    invoke-virtual {p1, p2}, Lax/c3/d0$b;->a(Ljava/lang/Object;)Lax/c3/d0$b;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object p1

    #@18
    .line 25
    invoke-virtual {v0, p1}, Lax/c3/z;->o(Lax/c3/d0$b;)V

    .line 26
    .line 27
    #@1b
    .line 28
    return-object v0

    #@1c
    .line 29
    :cond_0
    iput-object v0, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 30
    #@1e
    .line 31
    iget-boolean p1, p0, Lax/c3/a0;->r:Z

    .line 32
    #@20
    .line 33
    if-nez p1, :cond_1

    .line 34
    #@22
    .line 35
    const/4 p1, 0x1

    #@23
    .line 36
    iput-boolean p1, p0, Lax/c3/a0;->r:Z

    .line 37
    #@25
    .line 38
    invoke-virtual {p0}, Lax/c3/p1;->S()V

    .line 39
    .line 40
    #@28
    .line 41
    :cond_1
    return-object v0
.end method

.method public X()Lax/j2/i0;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lax/c3/d0$b;Lax/g3/b;J)Lax/c3/c0;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lax/c3/a0;->U(Lax/c3/d0$b;Lax/g3/b;J)Lax/c3/z;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public p(Lax/c3/c0;)V
    .locals 1

    #@0
    .line 1
    move-object v0, p1

    #@1
    .line 2
    check-cast v0, Lax/c3/z;

    .line 3
    #@3
    .line 4
    invoke-virtual {v0}, Lax/c3/z;->x()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 8
    #@8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    #@a
    .line 11
    const/4 p1, 0x0

    #@b
    .line 12
    iput-object p1, p0, Lax/c3/a0;->q:Lax/c3/z;

    .line 13
    #@d
    .line 14
    :cond_0
    return-void
.end method

.method public q(Lax/j2/v;)V
    .locals 3

    #@0
    .line 1
    iget-boolean v0, p0, Lax/c3/a0;->t:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 6
    #@6
    .line 7
    new-instance v1, Lax/c3/j1;

    .line 8
    #@8
    .line 9
    iget-object v2, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 10
    #@a
    .line 11
    iget-object v2, v2, Lax/c3/w;->e:Lax/j2/i0;

    .line 12
    #@c
    .line 13
    invoke-direct {v1, v2, p1}, Lax/c3/j1;-><init>(Lax/j2/i0;Lax/j2/v;)V

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {v0, v1}, Lax/c3/a0$a;->t(Lax/j2/i0;)Lax/c3/a0$a;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v0

    #@13
    .line 20
    iput-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_0
    invoke-static {p1}, Lax/c3/a0$a;->u(Lax/j2/v;)Lax/c3/a0$a;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v0

    #@1a
    .line 27
    iput-object v0, p0, Lax/c3/a0;->p:Lax/c3/a0$a;

    .line 28
    #@1c
    .line 29
    :goto_0
    iget-object v0, p0, Lax/c3/p1;->k:Lax/c3/d0;

    .line 30
    #@1e
    .line 31
    invoke-interface {v0, p1}, Lax/c3/d0;->q(Lax/j2/v;)V

    .line 32
    .line 33
    #@21
    .line 34
    return-void
.end method
