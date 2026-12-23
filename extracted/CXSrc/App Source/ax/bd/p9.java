# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 4 methods • 0 annotations • max 12 registers

.class public final Lax/bd/p9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public final c:Lax/xc/z5;

.field public final d:Ljava/util/BitSet;

.field public final e:Ljava/util/BitSet;

.field public final f:Lax/a0/a;

.field public final g:Lax/a0/a;

.field public final synthetic h:Lax/bd/e;


# direct methods
.method public synthetic constructor <init>(Lax/bd/e;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/p9;->h:Lax/bd/e;

    #@5
    iput-object p2, p0, Lax/bd/p9;->a:Ljava/lang/String;

    #@7
    const/4 p1, 0x1

    #@8
    iput-boolean p1, p0, Lax/bd/p9;->b:Z

    #@a
    new-instance p1, Ljava/util/BitSet;

    #@c
    .line 70
    invoke-direct {p1}, Ljava/util/BitSet;-><init>()V

    #@f
    iput-object p1, p0, Lax/bd/p9;->d:Ljava/util/BitSet;

    #@11
    new-instance p1, Ljava/util/BitSet;

    #@13
    .line 71
    invoke-direct {p1}, Ljava/util/BitSet;-><init>()V

    #@16
    iput-object p1, p0, Lax/bd/p9;->e:Ljava/util/BitSet;

    #@18
    .line 72
    new-instance p1, Lax/a0/a;

    #@1a
    invoke-direct {p1}, Lax/a0/a;-><init>()V

    #@1d
    iput-object p1, p0, Lax/bd/p9;->f:Lax/a0/a;

    #@1f
    new-instance p1, Lax/a0/a;

    #@21
    .line 73
    invoke-direct {p1}, Lax/a0/a;-><init>()V

    #@24
    iput-object p1, p0, Lax/bd/p9;->g:Lax/a0/a;

    #@26
    return-void
.end method

.method public synthetic constructor <init>(Lax/bd/e;Ljava/lang/String;Lax/xc/z5;Ljava/util/BitSet;Ljava/util/BitSet;Lax/a0/a;Lax/a0/a;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/p9;->h:Lax/bd/e;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/p9;->a:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/p9;->d:Ljava/util/BitSet;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/p9;->e:Ljava/util/BitSet;

    .line 11
    #@b
    .line 12
    iput-object p6, p0, Lax/bd/p9;->f:Lax/a0/a;

    .line 13
    #@d
    .line 14
    new-instance p1, Lax/a0/a;

    .line 15
    #@f
    .line 16
    invoke-direct {p1}, Lax/a0/a;-><init>()V

    .line 17
    .line 18
    #@12
    .line 19
    iput-object p1, p0, Lax/bd/p9;->g:Lax/a0/a;

    .line 20
    #@14
    .line 21
    invoke-virtual {p7}, Lax/a0/a;->keySet()Ljava/util/Set;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object p1

    #@18
    .line 25
    check-cast p1, Lax/a0/a$c;

    .line 26
    #@1a
    .line 27
    invoke-virtual {p1}, Lax/a0/a$c;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p1

    #@1e
    .line 31
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result p2

    #@22
    .line 35
    if-eqz p2, :cond_0

    .line 36
    #@24
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p2

    #@28
    .line 41
    check-cast p2, Ljava/lang/Integer;

    .line 42
    #@2a
    .line 43
    new-instance p4, Ljava/util/ArrayList;

    .line 44
    #@2c
    .line 45
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {p7, p2}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p5

    #@33
    .line 52
    check-cast p5, Ljava/lang/Long;

    .line 53
    #@35
    .line 54
    invoke-virtual {p4, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    #@38
    .line 57
    iget-object p5, p0, Lax/bd/p9;->g:Lax/a0/a;

    .line 58
    #@3a
    .line 59
    invoke-virtual {p5, p2, p4}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :cond_0
    const/4 p1, 0x0

    #@3f
    .line 64
    iput-boolean p1, p0, Lax/bd/p9;->b:Z

    .line 65
    #@41
    .line 66
    iput-object p3, p0, Lax/bd/p9;->c:Lax/xc/z5;

    .line 67
    #@43
    .line 68
    return-void
.end method


# virtual methods
.method public final a(Lax/bd/c;)V
    .locals 10

    #@0
    .line 1
    invoke-virtual {p1}, Lax/bd/c;->a()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    iget-object v1, p1, Lax/bd/c;->c:Ljava/lang/Boolean;

    .line 6
    #@6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    #@8
    .line 9
    iget-object v1, p0, Lax/bd/p9;->e:Ljava/util/BitSet;

    .line 10
    #@a
    .line 11
    const/4 v2, 0x1

    #@b
    .line 12
    invoke-virtual {v1, v0, v2}, Ljava/util/BitSet;->set(IZ)V

    .line 13
    .line 14
    #@e
    .line 15
    :cond_0
    iget-object v1, p1, Lax/bd/c;->d:Ljava/lang/Boolean;

    .line 16
    #@10
    .line 17
    if-eqz v1, :cond_1

    .line 18
    #@12
    .line 19
    iget-object v2, p0, Lax/bd/p9;->d:Ljava/util/BitSet;

    .line 20
    #@14
    .line 21
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v1

    #@18
    .line 25
    invoke-virtual {v2, v0, v1}, Ljava/util/BitSet;->set(IZ)V

    .line 26
    .line 27
    #@1b
    .line 28
    :cond_1
    iget-object v1, p1, Lax/bd/c;->e:Ljava/lang/Long;

    .line 29
    #@1d
    .line 30
    const-wide/16 v2, 0x3e8

    .line 31
    #@1f
    .line 32
    if-eqz v1, :cond_3

    .line 33
    #@21
    .line 34
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v1

    #@25
    .line 38
    iget-object v4, p0, Lax/bd/p9;->f:Lax/a0/a;

    .line 39
    #@27
    .line 40
    invoke-virtual {v4, v1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v5

    #@2b
    .line 44
    check-cast v5, Ljava/lang/Long;

    .line 45
    #@2d
    .line 46
    iget-object v6, p1, Lax/bd/c;->e:Ljava/lang/Long;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    #@32
    .line 51
    move-result-wide v6

    #@33
    .line 52
    div-long/2addr v6, v2

    #@34
    .line 53
    if-eqz v5, :cond_2

    .line 54
    #@36
    .line 55
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 56
    .line 57
    #@39
    .line 58
    move-result-wide v8

    #@3a
    .line 59
    cmp-long v5, v6, v8

    .line 60
    #@3c
    .line 61
    if-lez v5, :cond_3

    .line 62
    #@3e
    .line 63
    :cond_2
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v5

    #@42
    .line 67
    invoke-virtual {v4, v1, v5}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    #@45
    .line 70
    :cond_3
    iget-object v1, p1, Lax/bd/c;->f:Ljava/lang/Long;

    .line 71
    #@47
    .line 72
    if-eqz v1, :cond_8

    .line 73
    #@49
    .line 74
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v0

    #@4d
    .line 78
    iget-object v1, p0, Lax/bd/p9;->g:Lax/a0/a;

    .line 79
    #@4f
    .line 80
    invoke-virtual {v1, v0}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v4

    #@53
    .line 84
    check-cast v4, Ljava/util/List;

    .line 85
    #@55
    .line 86
    if-nez v4, :cond_4

    .line 87
    #@57
    .line 88
    new-instance v4, Ljava/util/ArrayList;

    .line 89
    #@59
    .line 90
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    #@5c
    .line 93
    invoke-virtual {v1, v0, v4}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    #@5f
    .line 96
    :cond_4
    invoke-virtual {p1}, Lax/bd/c;->b()Z

    .line 97
    .line 98
    #@62
    .line 99
    move-result v0

    #@63
    .line 100
    if-eqz v0, :cond_5

    .line 101
    #@65
    .line 102
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 103
    .line 104
    #@68
    .line 105
    :cond_5
    invoke-static {}, Lax/xc/jc;->a()V

    .line 106
    .line 107
    #@6b
    .line 108
    iget-object v0, p0, Lax/bd/p9;->h:Lax/bd/e;

    .line 109
    #@6d
    .line 110
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 111
    #@6f
    .line 112
    check-cast v0, Lax/bd/d3;

    .line 113
    #@71
    .line 114
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 115
    #@73
    .line 116
    sget-object v5, Lax/bd/a1;->G0:Lax/bd/z0;

    .line 117
    #@75
    .line 118
    iget-object v6, p0, Lax/bd/p9;->a:Ljava/lang/String;

    .line 119
    #@77
    .line 120
    invoke-virtual {v1, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 121
    .line 122
    #@7a
    .line 123
    move-result v1

    #@7b
    .line 124
    if-eqz v1, :cond_6

    .line 125
    #@7d
    .line 126
    invoke-virtual {p1}, Lax/bd/c;->c()Z

    .line 127
    .line 128
    #@80
    .line 129
    move-result v1

    #@81
    .line 130
    if-eqz v1, :cond_6

    .line 131
    #@83
    .line 132
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 133
    .line 134
    #@86
    .line 135
    :cond_6
    invoke-static {}, Lax/xc/jc;->a()V

    .line 136
    .line 137
    #@89
    .line 138
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 139
    #@8b
    .line 140
    invoke-virtual {v0, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 141
    .line 142
    #@8e
    .line 143
    move-result v0

    #@8f
    .line 144
    iget-object p1, p1, Lax/bd/c;->f:Ljava/lang/Long;

    .line 145
    #@91
    .line 146
    if-eqz v0, :cond_7

    .line 147
    #@93
    .line 148
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 149
    .line 150
    #@96
    .line 151
    move-result-wide v0

    #@97
    .line 152
    div-long/2addr v0, v2

    #@98
    .line 153
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object p1

    #@9c
    .line 157
    invoke-interface {v4, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 158
    .line 159
    #@9f
    .line 160
    move-result v0

    #@a0
    .line 161
    if-nez v0, :cond_8

    .line 162
    #@a2
    .line 163
    invoke-interface {v4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    #@a5
    .line 166
    return-void

    #@a6
    .line 167
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 168
    .line 169
    #@a9
    .line 170
    move-result-wide v0

    #@aa
    .line 171
    div-long/2addr v0, v2

    #@ab
    .line 172
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 173
    .line 174
    #@ae
    .line 175
    move-result-object p1

    #@af
    .line 176
    invoke-interface {v4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    #@b2
    .line 179
    :cond_8
    return-void
.end method

.method public final b(I)Lax/xc/a5;
    .locals 8

    #@0
    .line 1
    invoke-static {}, Lax/xc/a5;->x()Lax/xc/z4;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v1, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 9
    #@9
    .line 10
    check-cast v1, Lax/xc/a5;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1, p1}, Lax/xc/a5;->y(I)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object p1, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 19
    #@13
    .line 20
    check-cast p1, Lax/xc/a5;

    .line 21
    #@15
    .line 22
    iget-boolean v1, p0, Lax/bd/p9;->b:Z

    .line 23
    #@17
    .line 24
    invoke-virtual {p1, v1}, Lax/xc/a5;->B(Z)V

    .line 25
    .line 26
    #@1a
    .line 27
    iget-object p1, p0, Lax/bd/p9;->c:Lax/xc/z5;

    .line 28
    #@1c
    .line 29
    if-eqz p1, :cond_0

    .line 30
    #@1e
    .line 31
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v1, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 35
    #@23
    .line 36
    check-cast v1, Lax/xc/a5;

    .line 37
    #@25
    .line 38
    invoke-virtual {v1, p1}, Lax/xc/a5;->A(Lax/xc/z5;)V

    .line 39
    .line 40
    #@28
    .line 41
    :cond_0
    invoke-static {}, Lax/xc/z5;->y()Lax/xc/y5;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object p1

    #@2c
    .line 45
    iget-object v1, p0, Lax/bd/p9;->d:Ljava/util/BitSet;

    .line 46
    #@2e
    .line 47
    invoke-static {v1}, Lax/bd/e9;->L(Ljava/util/BitSet;)Ljava/util/ArrayList;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v1

    #@32
    .line 51
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 52
    .line 53
    #@35
    .line 54
    iget-object v2, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 55
    #@37
    .line 56
    check-cast v2, Lax/xc/z5;

    .line 57
    #@39
    .line 58
    invoke-virtual {v2, v1}, Lax/xc/z5;->C(Ljava/util/List;)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v1, p0, Lax/bd/p9;->e:Ljava/util/BitSet;

    .line 62
    #@3e
    .line 63
    invoke-static {v1}, Lax/bd/e9;->L(Ljava/util/BitSet;)Ljava/util/ArrayList;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v1

    #@42
    .line 67
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 68
    .line 69
    #@45
    .line 70
    iget-object v2, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 71
    #@47
    .line 72
    check-cast v2, Lax/xc/z5;

    .line 73
    #@49
    .line 74
    invoke-virtual {v2, v1}, Lax/xc/z5;->A(Ljava/lang/Iterable;)V

    .line 75
    .line 76
    #@4c
    .line 77
    new-instance v1, Ljava/util/ArrayList;

    .line 78
    #@4e
    .line 79
    iget-object v2, p0, Lax/bd/p9;->f:Lax/a0/a;

    .line 80
    #@50
    .line 81
    iget v3, v2, Lax/a0/s;->Y:I

    .line 82
    #@52
    .line 83
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 84
    .line 85
    #@55
    .line 86
    invoke-virtual {v2}, Lax/a0/a;->keySet()Ljava/util/Set;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v3

    #@59
    .line 90
    check-cast v3, Lax/a0/a$c;

    .line 91
    #@5b
    .line 92
    invoke-virtual {v3}, Lax/a0/a$c;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v3

    #@5f
    .line 96
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    #@62
    .line 99
    move-result v4

    #@63
    .line 100
    if-eqz v4, :cond_2

    .line 101
    #@65
    .line 102
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v4

    #@69
    .line 106
    check-cast v4, Ljava/lang/Integer;

    .line 107
    #@6b
    .line 108
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    #@6e
    .line 111
    move-result v5

    #@6f
    .line 112
    invoke-virtual {v2, v4}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object v4

    #@73
    .line 116
    check-cast v4, Ljava/lang/Long;

    .line 117
    #@75
    .line 118
    if-eqz v4, :cond_1

    .line 119
    #@77
    .line 120
    invoke-static {}, Lax/xc/i5;->u()Lax/xc/h5;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v6

    #@7b
    .line 124
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 125
    .line 126
    #@7e
    .line 127
    iget-object v7, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 128
    #@80
    .line 129
    check-cast v7, Lax/xc/i5;

    .line 130
    #@82
    .line 131
    invoke-virtual {v7, v5}, Lax/xc/i5;->v(I)V

    .line 132
    .line 133
    #@85
    .line 134
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 135
    .line 136
    #@88
    .line 137
    move-result-wide v4

    #@89
    .line 138
    invoke-virtual {v6}, Lax/xc/c9;->g()V

    .line 139
    .line 140
    #@8c
    .line 141
    iget-object v7, v6, Lax/xc/c9;->X:Lax/xc/g9;

    .line 142
    #@8e
    .line 143
    check-cast v7, Lax/xc/i5;

    .line 144
    #@90
    .line 145
    invoke-virtual {v7, v4, v5}, Lax/xc/i5;->w(J)V

    .line 146
    .line 147
    #@93
    .line 148
    invoke-virtual {v6}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 149
    .line 150
    #@96
    .line 151
    move-result-object v4

    #@97
    .line 152
    check-cast v4, Lax/xc/i5;

    .line 153
    #@99
    .line 154
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    #@9c
    .line 157
    goto :goto_0

    #@9d
    .line 158
    :cond_2
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 159
    .line 160
    #@a0
    .line 161
    iget-object v2, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 162
    #@a2
    .line 163
    check-cast v2, Lax/xc/z5;

    .line 164
    #@a4
    .line 165
    invoke-virtual {v2, v1}, Lax/xc/z5;->E(Ljava/util/ArrayList;)V

    .line 166
    .line 167
    #@a7
    .line 168
    iget-object v1, p0, Lax/bd/p9;->g:Lax/a0/a;

    .line 169
    #@a9
    .line 170
    if-nez v1, :cond_3

    .line 171
    #@ab
    .line 172
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 173
    #@ad
    .line 174
    goto :goto_2

    #@ae
    .line 175
    :cond_3
    new-instance v2, Ljava/util/ArrayList;

    .line 176
    #@b0
    .line 177
    iget v3, v1, Lax/a0/s;->Y:I

    .line 178
    #@b2
    .line 179
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 180
    .line 181
    #@b5
    .line 182
    invoke-virtual {v1}, Lax/a0/a;->keySet()Ljava/util/Set;

    .line 183
    .line 184
    #@b8
    .line 185
    move-result-object v3

    #@b9
    .line 186
    check-cast v3, Lax/a0/a$c;

    .line 187
    #@bb
    .line 188
    invoke-virtual {v3}, Lax/a0/a$c;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object v3

    #@bf
    .line 192
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    #@c2
    .line 195
    move-result v4

    #@c3
    .line 196
    if-eqz v4, :cond_5

    .line 197
    #@c5
    .line 198
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    #@c8
    .line 201
    move-result-object v4

    #@c9
    .line 202
    check-cast v4, Ljava/lang/Integer;

    .line 203
    #@cb
    .line 204
    invoke-static {}, Lax/xc/b6;->v()Lax/xc/a6;

    .line 205
    .line 206
    #@ce
    .line 207
    move-result-object v5

    #@cf
    .line 208
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 209
    .line 210
    #@d2
    .line 211
    move-result v6

    #@d3
    .line 212
    invoke-virtual {v5}, Lax/xc/c9;->g()V

    .line 213
    .line 214
    #@d6
    .line 215
    iget-object v7, v5, Lax/xc/c9;->X:Lax/xc/g9;

    .line 216
    #@d8
    .line 217
    check-cast v7, Lax/xc/b6;

    .line 218
    #@da
    .line 219
    invoke-virtual {v7, v6}, Lax/xc/b6;->w(I)V

    .line 220
    .line 221
    #@dd
    .line 222
    invoke-virtual {v1, v4}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    #@e0
    .line 225
    move-result-object v4

    #@e1
    .line 226
    check-cast v4, Ljava/util/List;

    .line 227
    #@e3
    .line 228
    if-eqz v4, :cond_4

    .line 229
    #@e5
    .line 230
    invoke-static {v4}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 231
    .line 232
    #@e8
    .line 233
    invoke-virtual {v5}, Lax/xc/c9;->g()V

    .line 234
    .line 235
    #@eb
    .line 236
    iget-object v6, v5, Lax/xc/c9;->X:Lax/xc/g9;

    .line 237
    #@ed
    .line 238
    check-cast v6, Lax/xc/b6;

    .line 239
    #@ef
    .line 240
    invoke-virtual {v6, v4}, Lax/xc/b6;->x(Ljava/util/List;)V

    .line 241
    .line 242
    #@f2
    .line 243
    :cond_4
    invoke-virtual {v5}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 244
    .line 245
    #@f5
    .line 246
    move-result-object v4

    #@f6
    .line 247
    check-cast v4, Lax/xc/b6;

    .line 248
    #@f8
    .line 249
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    #@fb
    .line 252
    goto :goto_1

    #@fc
    .line 253
    :cond_5
    move-object v1, v2

    #@fd
    .line 254
    :goto_2
    invoke-virtual {p1}, Lax/xc/c9;->g()V

    .line 255
    .line 256
    #@100
    .line 257
    iget-object v2, p1, Lax/xc/c9;->X:Lax/xc/g9;

    .line 258
    #@102
    .line 259
    check-cast v2, Lax/xc/z5;

    .line 260
    #@104
    .line 261
    invoke-virtual {v2, v1}, Lax/xc/z5;->G(Ljava/lang/Iterable;)V

    .line 262
    .line 263
    #@107
    .line 264
    invoke-virtual {v0}, Lax/xc/c9;->g()V

    .line 265
    .line 266
    #@10a
    .line 267
    iget-object v1, v0, Lax/xc/c9;->X:Lax/xc/g9;

    .line 268
    #@10c
    .line 269
    check-cast v1, Lax/xc/a5;

    .line 270
    #@10e
    .line 271
    invoke-virtual {p1}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 272
    .line 273
    #@111
    .line 274
    move-result-object p1

    #@112
    .line 275
    check-cast p1, Lax/xc/z5;

    .line 276
    #@114
    .line 277
    invoke-virtual {v1, p1}, Lax/xc/a5;->z(Lax/xc/z5;)V

    .line 278
    .line 279
    #@117
    .line 280
    invoke-virtual {v0}, Lax/xc/c9;->i()Lax/xc/g9;

    .line 281
    .line 282
    #@11a
    .line 283
    move-result-object p1

    #@11b
    .line 284
    check-cast p1, Lax/xc/a5;

    .line 285
    #@11d
    .line 286
    return-object p1
.end method
