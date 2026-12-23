# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 14 registers

.class public final Lax/bd/y8;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lax/xc/u5;

.field public b:Ljava/util/ArrayList;

.field public c:Ljava/util/ArrayList;

.field public d:J

.field public final synthetic e:Lax/bd/b9;


# direct methods
.method public synthetic constructor <init>(Lax/bd/b9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/y8;->e:Lax/bd/b9;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(JLax/xc/k5;)Z
    .locals 10

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    #@6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 11
    #@b
    .line 12
    :cond_0
    iget-object v0, p0, Lax/bd/y8;->b:Ljava/util/ArrayList;

    .line 13
    #@d
    .line 14
    if-nez v0, :cond_1

    .line 15
    #@f
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    #@11
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    #@14
    .line 21
    iput-object v0, p0, Lax/bd/y8;->b:Ljava/util/ArrayList;

    .line 22
    #@16
    .line 23
    :cond_1
    iget-object v0, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 24
    #@18
    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v0

    #@1c
    .line 29
    const/4 v1, 0x0

    #@1d
    .line 30
    if-nez v0, :cond_2

    .line 31
    #@1f
    .line 32
    iget-object v0, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 33
    #@21
    .line 34
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v0

    #@25
    .line 38
    check-cast v0, Lax/xc/k5;

    .line 39
    #@27
    .line 40
    invoke-virtual {v0}, Lax/xc/k5;->v()J

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-wide v2

    #@2b
    .line 44
    const-wide/16 v4, 0x3e8

    .line 45
    #@2d
    .line 46
    div-long/2addr v2, v4

    #@2e
    .line 47
    const-wide/16 v6, 0x3c

    .line 48
    #@30
    .line 49
    div-long/2addr v2, v6

    #@31
    .line 50
    div-long/2addr v2, v6

    #@32
    .line 51
    invoke-virtual {p3}, Lax/xc/k5;->v()J

    .line 52
    .line 53
    #@35
    .line 54
    move-result-wide v8

    #@36
    .line 55
    div-long/2addr v8, v4

    #@37
    .line 56
    div-long/2addr v8, v6

    #@38
    .line 57
    div-long/2addr v8, v6

    #@39
    .line 58
    cmp-long v0, v2, v8

    .line 59
    #@3b
    .line 60
    if-nez v0, :cond_5

    .line 61
    #@3d
    .line 62
    :cond_2
    iget-wide v2, p0, Lax/bd/y8;->d:J

    .line 63
    #@3f
    .line 64
    invoke-virtual {p3}, Lax/xc/g9;->a()I

    .line 65
    .line 66
    #@42
    .line 67
    move-result v0

    #@43
    .line 68
    int-to-long v4, v0

    #@44
    .line 69
    add-long/2addr v2, v4

    #@45
    .line 70
    iget-object v0, p0, Lax/bd/y8;->e:Lax/bd/b9;

    .line 71
    #@47
    .line 72
    invoke-virtual {v0}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v4

    #@4b
    .line 76
    sget-object v5, Lax/bd/a1;->f1:Lax/bd/z0;

    .line 77
    #@4d
    .line 78
    const/4 v6, 0x0

    #@4e
    .line 79
    invoke-virtual {v4, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 80
    .line 81
    #@51
    .line 82
    move-result v4

    #@52
    .line 83
    if-eqz v4, :cond_3

    .line 84
    #@54
    .line 85
    iget-object v4, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 86
    #@56
    .line 87
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 88
    .line 89
    #@59
    .line 90
    move-result v4

    #@5a
    .line 91
    if-nez v4, :cond_4

    .line 92
    #@5c
    .line 93
    invoke-virtual {v0}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 94
    .line 95
    #@5f
    .line 96
    sget-object v4, Lax/bd/a1;->j:Lax/bd/z0;

    .line 97
    #@61
    .line 98
    invoke-virtual {v4, v6}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v4

    #@65
    .line 102
    check-cast v4, Ljava/lang/Integer;

    .line 103
    #@67
    .line 104
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    #@6a
    .line 107
    move-result v4

    #@6b
    .line 108
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 109
    .line 110
    #@6e
    .line 111
    move-result v4

    #@6f
    .line 112
    int-to-long v4, v4

    #@70
    .line 113
    cmp-long v7, v2, v4

    .line 114
    #@72
    .line 115
    if-gez v7, :cond_5

    .line 116
    #@74
    .line 117
    goto :goto_0

    #@75
    .line 118
    :cond_3
    invoke-virtual {v0}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 119
    .line 120
    #@78
    .line 121
    sget-object v4, Lax/bd/a1;->j:Lax/bd/z0;

    .line 122
    #@7a
    .line 123
    invoke-virtual {v4, v6}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v4

    #@7e
    .line 127
    check-cast v4, Ljava/lang/Integer;

    .line 128
    #@80
    .line 129
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 130
    .line 131
    #@83
    .line 132
    move-result v4

    #@84
    .line 133
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 134
    .line 135
    #@87
    .line 136
    move-result v4

    #@88
    .line 137
    int-to-long v4, v4

    #@89
    .line 138
    cmp-long v7, v2, v4

    .line 139
    #@8b
    .line 140
    if-ltz v7, :cond_4

    .line 141
    #@8d
    .line 142
    goto :goto_1

    #@8e
    .line 143
    :cond_4
    :goto_0
    iput-wide v2, p0, Lax/bd/y8;->d:J

    .line 144
    #@90
    .line 145
    iget-object v2, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 146
    #@92
    .line 147
    invoke-virtual {v2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    #@95
    .line 150
    iget-object p3, p0, Lax/bd/y8;->b:Ljava/util/ArrayList;

    .line 151
    #@97
    .line 152
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object p1

    #@9b
    .line 156
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    #@9e
    .line 159
    iget-object p1, p0, Lax/bd/y8;->c:Ljava/util/ArrayList;

    .line 160
    #@a0
    .line 161
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 162
    .line 163
    #@a3
    .line 164
    move-result p1

    #@a4
    .line 165
    invoke-virtual {v0}, Lax/bd/b9;->e0()Lax/bd/l;

    .line 166
    .line 167
    #@a7
    .line 168
    sget-object p2, Lax/bd/a1;->k:Lax/bd/z0;

    .line 169
    #@a9
    .line 170
    invoke-virtual {p2, v6}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    #@ac
    .line 173
    move-result-object p2

    #@ad
    .line 174
    check-cast p2, Ljava/lang/Integer;

    .line 175
    #@af
    .line 176
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 177
    .line 178
    #@b2
    .line 179
    move-result p2

    #@b3
    .line 180
    const/4 p3, 0x1

    #@b4
    .line 181
    invoke-static {p3, p2}, Ljava/lang/Math;->max(II)I

    .line 182
    .line 183
    #@b7
    .line 184
    move-result p2

    #@b8
    .line 185
    if-lt p1, p2, :cond_6

    .line 186
    #@ba
    .line 187
    :cond_5
    :goto_1
    return v1

    #@bb
    .line 188
    :cond_6
    return p3
.end method
