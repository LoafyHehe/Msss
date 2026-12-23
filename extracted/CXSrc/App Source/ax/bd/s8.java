# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 11 registers

.class public final Lax/bd/s8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/y1;


# instance fields
.field public final synthetic X:Lax/bd/d9;

.field public final synthetic Y:Lax/bd/b9;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/b9;Ljava/lang/String;Lax/bd/d9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/s8;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/s8;->X:Lax/bd/d9;

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/s8;->Y:Lax/bd/b9;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V
    .locals 5

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/s8;->X:Lax/bd/d9;

    .line 2
    #@2
    .line 3
    iget-wide v0, p1, Lax/bd/d9;->a:J

    .line 4
    #@4
    .line 5
    iget-object p1, p0, Lax/bd/s8;->Y:Lax/bd/b9;

    .line 6
    #@6
    .line 7
    invoke-virtual {p1}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p5

    #@a
    .line 11
    invoke-virtual {p5}, Lax/bd/z2;->i()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Lax/bd/b9;->l0()V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 p5, 0x0

    #@11
    .line 18
    if-nez p4, :cond_0

    .line 19
    #@13
    .line 20
    :try_start_0
    new-array p4, p5, [B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :catchall_0
    move-exception p2

    #@17
    .line 24
    goto/16 :goto_2

    .line 25
    #@19
    .line 26
    :cond_0
    :goto_0
    const/16 v2, 0xc8

    .line 27
    #@1b
    .line 28
    iget-object v3, p0, Lax/bd/s8;->q:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    if-eq p2, v2, :cond_1

    .line 31
    #@1f
    .line 32
    const/16 v2, 0xcc

    .line 33
    #@21
    .line 34
    if-ne p2, v2, :cond_3

    .line 35
    #@23
    .line 36
    const/16 p2, 0xcc

    .line 37
    #@25
    .line 38
    :cond_1
    if-nez p3, :cond_3

    .line 39
    #@27
    .line 40
    :try_start_1
    iget-object p3, p1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 41
    #@29
    .line 42
    invoke-static {p3}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p4

    #@30
    .line 49
    invoke-virtual {p3, p4}, Lax/bd/v;->p(Ljava/lang/Long;)V

    .line 50
    .line 51
    #@33
    .line 52
    invoke-virtual {p1}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object p3

    #@37
    .line 56
    iget-object p3, p3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 57
    #@39
    .line 58
    const-string p4, "Successfully uploaded batch from upload queue. appId, status"

    .line 59
    #@3b
    .line 60
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p2

    #@3f
    .line 64
    invoke-virtual {p3, p4, v3, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    #@42
    .line 67
    iget-object p2, p1, Lax/bd/b9;->X:Lax/bd/b2;

    .line 68
    #@44
    .line 69
    invoke-static {p2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 70
    .line 71
    #@47
    .line 72
    invoke-virtual {p2}, Lax/bd/b2;->m()Z

    .line 73
    .line 74
    #@4a
    .line 75
    move-result p2

    #@4b
    .line 76
    if-eqz p2, :cond_2

    .line 77
    #@4d
    .line 78
    iget-object p2, p1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 79
    #@4f
    .line 80
    invoke-static {p2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 81
    .line 82
    #@52
    .line 83
    invoke-virtual {p2, v3}, Lax/bd/v;->o(Ljava/lang/String;)Z

    .line 84
    .line 85
    #@55
    .line 86
    move-result p2

    #@56
    .line 87
    if-eqz p2, :cond_2

    .line 88
    #@58
    .line 89
    invoke-virtual {p1, v3}, Lax/bd/b9;->t(Ljava/lang/String;)V

    .line 90
    .line 91
    #@5b
    .line 92
    goto :goto_1

    #@5c
    .line 93
    :cond_2
    invoke-virtual {p1}, Lax/bd/b9;->L()V

    .line 94
    .line 95
    #@5f
    .line 96
    goto :goto_1

    #@60
    .line 97
    :cond_3
    new-instance v2, Ljava/lang/String;

    .line 98
    #@62
    .line 99
    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 100
    #@64
    .line 101
    invoke-direct {v2, p4, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 102
    .line 103
    #@67
    .line 104
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 105
    .line 106
    #@6a
    .line 107
    move-result p4

    #@6b
    .line 108
    const/16 v4, 0x20

    .line 109
    #@6d
    .line 110
    invoke-static {v4, p4}, Ljava/lang/Math;->min(II)I

    .line 111
    .line 112
    #@70
    .line 113
    move-result p4

    #@71
    .line 114
    invoke-virtual {v2, p5, p4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object p4

    #@75
    .line 118
    invoke-virtual {p1}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 119
    .line 120
    #@78
    .line 121
    move-result-object v2

    #@79
    .line 122
    iget-object v2, v2, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 123
    #@7b
    .line 124
    const-string v4, "Network upload failed. Will retry later. appId, status, error"

    .line 125
    #@7d
    .line 126
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    #@80
    .line 129
    move-result-object p2

    #@81
    .line 130
    if-nez p3, :cond_4

    .line 131
    #@83
    .line 132
    move-object p3, p4

    #@84
    .line 133
    :cond_4
    invoke-virtual {v2, v4, v3, p2, p3}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    #@87
    .line 136
    iget-object p2, p1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 137
    #@89
    .line 138
    invoke-static {p2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 139
    .line 140
    #@8c
    .line 141
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 142
    .line 143
    #@8f
    .line 144
    move-result-object p3

    #@90
    .line 145
    invoke-virtual {p2, p3}, Lax/bd/v;->u(Ljava/lang/Long;)V

    .line 146
    .line 147
    #@93
    .line 148
    invoke-virtual {p1}, Lax/bd/b9;->L()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 149
    .line 150
    #@96
    .line 151
    :goto_1
    iput-boolean p5, p1, Lax/bd/b9;->D0:Z

    .line 152
    #@98
    .line 153
    invoke-virtual {p1}, Lax/bd/b9;->M()V

    .line 154
    .line 155
    #@9b
    .line 156
    return-void

    #@9c
    .line 157
    :goto_2
    iput-boolean p5, p1, Lax/bd/b9;->D0:Z

    .line 158
    #@9e
    .line 159
    invoke-virtual {p1}, Lax/bd/b9;->M()V

    .line 160
    .line 161
    #@a1
    .line 162
    throw p2
.end method
