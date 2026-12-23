# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/a4/c;
.super Lax/t3/c;
.source "SourceFile"


# instance fields
.field private final a:Lax/m2/a0;

.field private final b:Lax/m2/z;

.field private c:Lax/m2/g0;


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Lax/t3/c;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/m2/a0;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Lax/m2/a0;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 10
    #@a
    .line 11
    new-instance v0, Lax/m2/z;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Lax/m2/z;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public b(Lax/t3/b;Ljava/nio/ByteBuffer;)Lax/j2/y;
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/a4/c;->c:Lax/m2/g0;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-wide v1, p1, Lax/t3/b;->s0:J

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/m2/g0;->f()J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v3

    #@a
    .line 11
    cmp-long v0, v1, v3

    .line 12
    #@c
    .line 13
    if-eqz v0, :cond_1

    .line 14
    #@e
    .line 15
    :cond_0
    new-instance v0, Lax/m2/g0;

    .line 16
    #@10
    .line 17
    iget-wide v1, p1, Lax/p2/g;->o0:J

    .line 18
    #@12
    .line 19
    invoke-direct {v0, v1, v2}, Lax/m2/g0;-><init>(J)V

    .line 20
    .line 21
    #@15
    .line 22
    iput-object v0, p0, Lax/a4/c;->c:Lax/m2/g0;

    .line 23
    #@17
    .line 24
    iget-wide v1, p1, Lax/p2/g;->o0:J

    .line 25
    #@19
    .line 26
    iget-wide v3, p1, Lax/t3/b;->s0:J

    .line 27
    #@1b
    .line 28
    sub-long/2addr v1, v3

    #@1c
    .line 29
    invoke-virtual {v0, v1, v2}, Lax/m2/g0;->a(J)J

    .line 30
    .line 31
    #@1f
    .line 32
    :cond_1
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->array()[B

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object p1

    #@23
    .line 36
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 37
    .line 38
    #@26
    .line 39
    move-result p2

    #@27
    .line 40
    iget-object v0, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 41
    #@29
    .line 42
    invoke-virtual {v0, p1, p2}, Lax/m2/a0;->Z([BI)V

    .line 43
    .line 44
    #@2c
    .line 45
    iget-object v0, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v0, p1, p2}, Lax/m2/z;->o([BI)V

    .line 48
    .line 49
    #@31
    .line 50
    iget-object p1, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 51
    #@33
    .line 52
    const/16 p2, 0x27

    .line 53
    #@35
    .line 54
    invoke-virtual {p1, p2}, Lax/m2/z;->r(I)V

    .line 55
    .line 56
    #@38
    .line 57
    iget-object p1, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 58
    #@3a
    .line 59
    const/4 p2, 0x1

    #@3b
    .line 60
    invoke-virtual {p1, p2}, Lax/m2/z;->h(I)I

    .line 61
    .line 62
    #@3e
    .line 63
    move-result p1

    #@3f
    .line 64
    int-to-long v0, p1

    #@40
    .line 65
    const/16 p1, 0x20

    .line 66
    #@42
    .line 67
    shl-long/2addr v0, p1

    #@43
    .line 68
    iget-object v2, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 69
    #@45
    .line 70
    invoke-virtual {v2, p1}, Lax/m2/z;->h(I)I

    .line 71
    .line 72
    #@48
    .line 73
    move-result p1

    #@49
    .line 74
    int-to-long v2, p1

    #@4a
    .line 75
    or-long/2addr v0, v2

    #@4b
    .line 76
    iget-object p1, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 77
    #@4d
    .line 78
    const/16 v2, 0x14

    .line 79
    #@4f
    .line 80
    invoke-virtual {p1, v2}, Lax/m2/z;->r(I)V

    .line 81
    .line 82
    #@52
    .line 83
    iget-object p1, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 84
    #@54
    .line 85
    const/16 v2, 0xc

    .line 86
    #@56
    .line 87
    invoke-virtual {p1, v2}, Lax/m2/z;->h(I)I

    .line 88
    .line 89
    #@59
    .line 90
    move-result p1

    #@5a
    .line 91
    iget-object v2, p0, Lax/a4/c;->b:Lax/m2/z;

    .line 92
    #@5c
    .line 93
    const/16 v3, 0x8

    .line 94
    #@5e
    .line 95
    invoke-virtual {v2, v3}, Lax/m2/z;->h(I)I

    .line 96
    .line 97
    #@61
    .line 98
    move-result v2

    #@62
    .line 99
    iget-object v3, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 100
    #@64
    .line 101
    const/16 v4, 0xe

    .line 102
    #@66
    .line 103
    invoke-virtual {v3, v4}, Lax/m2/a0;->c0(I)V

    .line 104
    .line 105
    #@69
    .line 106
    if-eqz v2, :cond_6

    .line 107
    #@6b
    .line 108
    const/16 v3, 0xff

    .line 109
    #@6d
    .line 110
    if-eq v2, v3, :cond_5

    .line 111
    #@6f
    .line 112
    const/4 p1, 0x4

    #@70
    .line 113
    if-eq v2, p1, :cond_4

    .line 114
    #@72
    .line 115
    const/4 p1, 0x5

    #@73
    .line 116
    if-eq v2, p1, :cond_3

    .line 117
    #@75
    .line 118
    const/4 p1, 0x6

    #@76
    .line 119
    if-eq v2, p1, :cond_2

    .line 120
    #@78
    .line 121
    const/4 p1, 0x0

    #@79
    .line 122
    goto :goto_0

    #@7a
    .line 123
    :cond_2
    iget-object p1, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 124
    #@7c
    .line 125
    iget-object v2, p0, Lax/a4/c;->c:Lax/m2/g0;

    .line 126
    #@7e
    .line 127
    invoke-static {p1, v0, v1, v2}, Lax/a4/g;->d(Lax/m2/a0;JLax/m2/g0;)Lax/a4/g;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object p1

    #@82
    .line 131
    goto :goto_0

    #@83
    .line 132
    :cond_3
    iget-object p1, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 133
    #@85
    .line 134
    iget-object v2, p0, Lax/a4/c;->c:Lax/m2/g0;

    .line 135
    #@87
    .line 136
    invoke-static {p1, v0, v1, v2}, Lax/a4/d;->d(Lax/m2/a0;JLax/m2/g0;)Lax/a4/d;

    .line 137
    .line 138
    #@8a
    .line 139
    move-result-object p1

    #@8b
    .line 140
    goto :goto_0

    #@8c
    .line 141
    :cond_4
    iget-object p1, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 142
    #@8e
    .line 143
    invoke-static {p1}, Lax/a4/f;->d(Lax/m2/a0;)Lax/a4/f;

    .line 144
    .line 145
    #@91
    .line 146
    move-result-object p1

    #@92
    .line 147
    goto :goto_0

    #@93
    .line 148
    :cond_5
    iget-object v2, p0, Lax/a4/c;->a:Lax/m2/a0;

    .line 149
    #@95
    .line 150
    invoke-static {v2, p1, v0, v1}, Lax/a4/a;->d(Lax/m2/a0;IJ)Lax/a4/a;

    .line 151
    .line 152
    #@98
    .line 153
    move-result-object p1

    #@99
    .line 154
    goto :goto_0

    #@9a
    .line 155
    :cond_6
    new-instance p1, Lax/a4/e;

    .line 156
    #@9c
    .line 157
    invoke-direct {p1}, Lax/a4/e;-><init>()V

    .line 158
    .line 159
    #@9f
    .line 160
    :goto_0
    const/4 v0, 0x0

    #@a0
    .line 161
    if-nez p1, :cond_7

    .line 162
    #@a2
    .line 163
    new-instance p1, Lax/j2/y;

    .line 164
    #@a4
    .line 165
    new-array p2, v0, [Lax/j2/y$a;

    .line 166
    #@a6
    .line 167
    invoke-direct {p1, p2}, Lax/j2/y;-><init>([Lax/j2/y$a;)V

    .line 168
    .line 169
    #@a9
    .line 170
    return-object p1

    #@aa
    .line 171
    :cond_7
    new-instance v1, Lax/j2/y;

    .line 172
    #@ac
    .line 173
    new-array p2, p2, [Lax/j2/y$a;

    .line 174
    #@ae
    .line 175
    aput-object p1, p2, v0

    .line 176
    #@b0
    .line 177
    invoke-direct {v1, p2}, Lax/j2/y;-><init>([Lax/j2/y$a;)V

    .line 178
    .line 179
    #@b3
    .line 180
    return-object v1
.end method
