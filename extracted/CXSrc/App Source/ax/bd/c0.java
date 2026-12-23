# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 4 methods • 0 annotations • max 14 registers

.class public final Lax/bd/c0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:J

.field public final e:J

.field public final f:Lax/bd/f0;


# direct methods
.method public constructor <init>(Lax/bd/d3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p3}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {p4}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object p3, p0, Lax/bd/c0;->a:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    iput-object p4, p0, Lax/bd/c0;->b:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    const/4 p4, 0x1

    #@e
    .line 15
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    if-ne p4, v0, :cond_0

    .line 20
    #@14
    .line 21
    const/4 p2, 0x0

    #@15
    .line 22
    :cond_0
    iput-object p2, p0, Lax/bd/c0;->c:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    iput-wide p5, p0, Lax/bd/c0;->d:J

    .line 25
    #@19
    .line 26
    iput-wide p7, p0, Lax/bd/c0;->e:J

    .line 27
    #@1b
    .line 28
    const-wide/16 v0, 0x0

    .line 29
    #@1d
    .line 30
    cmp-long p2, p7, v0

    .line 31
    #@1f
    .line 32
    if-eqz p2, :cond_1

    .line 33
    #@21
    .line 34
    cmp-long p2, p7, p5

    .line 35
    #@23
    .line 36
    if-lez p2, :cond_1

    .line 37
    #@25
    .line 38
    iget-object p2, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 39
    #@27
    .line 40
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 41
    .line 42
    #@2a
    .line 43
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 44
    #@2c
    .line 45
    invoke-static {p3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p3

    #@30
    .line 49
    const-string p4, "Event created with reverse previous/current timestamps. appId"

    .line 50
    #@32
    .line 51
    invoke-virtual {p2, p3, p4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    #@35
    .line 54
    :cond_1
    if-eqz p9, :cond_5

    .line 55
    #@37
    .line 56
    invoke-virtual {p9}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result p2

    #@3b
    .line 60
    if-nez p2, :cond_5

    .line 61
    #@3d
    .line 62
    new-instance p2, Landroid/os/Bundle;

    .line 63
    #@3f
    .line 64
    invoke-direct {p2, p9}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 65
    .line 66
    #@42
    .line 67
    invoke-virtual {p2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object p3

    #@46
    .line 71
    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object p3

    #@4a
    .line 75
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    #@4d
    .line 78
    move-result p4

    #@4e
    .line 79
    if-eqz p4, :cond_4

    .line 80
    #@50
    .line 81
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    #@53
    .line 84
    move-result-object p4

    #@54
    .line 85
    check-cast p4, Ljava/lang/String;

    .line 86
    #@56
    .line 87
    if-nez p4, :cond_2

    .line 88
    #@58
    .line 89
    iget-object p4, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 90
    #@5a
    .line 91
    invoke-static {p4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 92
    .line 93
    #@5d
    .line 94
    iget-object p4, p4, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 95
    #@5f
    .line 96
    const-string p5, "Param name can\'t be null"

    .line 97
    #@61
    .line 98
    invoke-virtual {p4, p5}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 99
    .line 100
    #@64
    .line 101
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    .line 102
    .line 103
    #@67
    .line 104
    goto :goto_0

    #@68
    .line 105
    :cond_2
    iget-object p5, p1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 106
    #@6a
    .line 107
    invoke-static {p5}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 108
    .line 109
    #@6d
    .line 110
    invoke-virtual {p2, p4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    #@70
    .line 113
    move-result-object p6

    #@71
    .line 114
    invoke-virtual {p5, p6, p4}, Lax/bd/j9;->p(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object p5

    #@75
    .line 118
    if-nez p5, :cond_3

    .line 119
    #@77
    .line 120
    iget-object p5, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 121
    #@79
    .line 122
    invoke-static {p5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 123
    .line 124
    #@7c
    .line 125
    iget-object p5, p5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 126
    #@7e
    .line 127
    iget-object p6, p1, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 128
    #@80
    .line 129
    invoke-virtual {p6, p4}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object p4

    #@84
    .line 133
    const-string p6, "Param value can\'t be null"

    .line 134
    #@86
    .line 135
    invoke-virtual {p5, p4, p6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    #@89
    .line 138
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    .line 139
    .line 140
    #@8c
    .line 141
    goto :goto_0

    #@8d
    .line 142
    :cond_3
    iget-object p6, p1, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 143
    #@8f
    .line 144
    invoke-static {p6}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 145
    .line 146
    #@92
    .line 147
    invoke-virtual {p6, p2, p4, p5}, Lax/bd/j9;->x(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 148
    .line 149
    #@95
    .line 150
    goto :goto_0

    #@96
    .line 151
    :cond_4
    new-instance p1, Lax/bd/f0;

    .line 152
    #@98
    .line 153
    invoke-direct {p1, p2}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 154
    .line 155
    #@9b
    .line 156
    goto :goto_1

    #@9c
    .line 157
    :cond_5
    new-instance p1, Lax/bd/f0;

    .line 158
    #@9e
    .line 159
    new-instance p2, Landroid/os/Bundle;

    .line 160
    #@a0
    .line 161
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 162
    .line 163
    #@a3
    .line 164
    invoke-direct {p1, p2}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 165
    .line 166
    #@a6
    .line 167
    :goto_1
    iput-object p1, p0, Lax/bd/c0;->f:Lax/bd/f0;

    .line 168
    #@a8
    .line 169
    return-void
.end method

.method public constructor <init>(Lax/bd/d3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLax/bd/f0;)V
    .locals 2

    #@0
    .line 170
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    invoke-static {p3}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@6
    .line 171
    invoke-static {p4}, Lax/ic/k;->d(Ljava/lang/String;)V

    #@9
    .line 172
    iput-object p3, p0, Lax/bd/c0;->a:Ljava/lang/String;

    #@b
    iput-object p4, p0, Lax/bd/c0;->b:Ljava/lang/String;

    #@d
    const/4 v0, 0x1

    #@e
    .line 173
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    #@11
    move-result v1

    #@12
    if-ne v0, v1, :cond_0

    #@14
    const/4 p2, 0x0

    #@15
    :cond_0
    iput-object p2, p0, Lax/bd/c0;->c:Ljava/lang/String;

    #@17
    iput-wide p5, p0, Lax/bd/c0;->d:J

    #@19
    iput-wide p7, p0, Lax/bd/c0;->e:J

    #@1b
    const-wide/16 v0, 0x0

    #@1d
    cmp-long p2, p7, v0

    #@1f
    if-eqz p2, :cond_1

    #@21
    cmp-long p2, p7, p5

    #@23
    if-lez p2, :cond_1

    #@25
    .line 174
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    #@27
    .line 175
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@2a
    .line 176
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    #@2c
    .line 177
    invoke-static {p3}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@2f
    move-result-object p2

    #@30
    invoke-static {p4}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@33
    move-result-object p3

    #@34
    const-string p4, "Event created with reverse previous/current timestamps. appId, name"

    #@36
    .line 178
    invoke-virtual {p1, p4, p2, p3}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@39
    :cond_1
    iput-object p9, p0, Lax/bd/c0;->f:Lax/bd/f0;

    #@3b
    return-void
.end method


# virtual methods
.method public final a(Lax/bd/d3;J)Lax/bd/c0;
    .locals 10

    #@0
    .line 1
    new-instance v0, Lax/bd/c0;

    .line 2
    #@2
    .line 3
    iget-object v2, p0, Lax/bd/c0;->c:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    iget-object v3, p0, Lax/bd/c0;->a:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget-object v4, p0, Lax/bd/c0;->b:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    iget-wide v5, p0, Lax/bd/c0;->d:J

    .line 10
    #@a
    .line 11
    iget-object v9, p0, Lax/bd/c0;->f:Lax/bd/f0;

    .line 12
    #@c
    .line 13
    move-object v1, p1

    #@d
    .line 14
    move-wide v7, p2

    #@e
    .line 15
    invoke-direct/range {v0 .. v9}, Lax/bd/c0;-><init>(Lax/bd/d3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLax/bd/f0;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/c0;->f:Lax/bd/f0;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    iget-object v1, p0, Lax/bd/c0;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v2

    #@e
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v2

    #@12
    .line 19
    iget-object v3, p0, Lax/bd/c0;->b:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v4

    #@18
    .line 25
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v4

    #@1c
    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v5

    #@20
    .line 33
    add-int/lit8 v2, v2, 0x16

    .line 34
    #@22
    .line 35
    add-int/2addr v2, v4

    #@23
    .line 36
    add-int/lit8 v2, v2, 0xa

    .line 37
    #@25
    .line 38
    add-int/2addr v2, v5

    #@26
    .line 39
    new-instance v4, Ljava/lang/StringBuilder;

    .line 40
    #@28
    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 42
    #@2a
    .line 43
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 44
    .line 45
    #@2d
    .line 46
    const-string v2, "Event{appId=\'"

    .line 47
    #@2f
    .line 48
    const-string v5, "\', name=\'"

    .line 49
    #@31
    .line 50
    invoke-static {v4, v2, v1, v5, v3}, Lax/ag/a0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    const-string v1, "\', params="

    .line 54
    #@36
    .line 55
    const-string v2, "}"

    .line 56
    #@38
    .line 57
    invoke-static {v4, v1, v0, v2}, Lax/ag/a0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v0

    #@3c
    .line 61
    return-object v0
.end method
