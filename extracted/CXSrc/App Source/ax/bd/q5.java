# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 12 registers

.class public final synthetic Lax/bd/q5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/b6;


# instance fields
.field public final synthetic a:Lax/bd/z5;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:Lax/bd/h8;


# direct methods
.method public synthetic constructor <init>(Lax/bd/z5;Ljava/util/concurrent/atomic/AtomicReference;Lax/bd/h8;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/q5;->a:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/q5;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/q5;->c:Lax/bd/h8;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V
    .locals 6

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/q5;->a:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object p4, p0, Lax/bd/q5;->c:Lax/bd/h8;

    .line 7
    #@7
    .line 8
    const/16 p5, 0xc8

    .line 9
    #@9
    .line 10
    if-eq p2, p5, :cond_0

    .line 11
    #@b
    .line 12
    const/16 p5, 0xcc

    .line 13
    #@d
    .line 14
    if-eq p2, p5, :cond_0

    .line 15
    #@f
    .line 16
    const/16 p5, 0x130

    .line 17
    #@11
    .line 18
    if-ne p2, p5, :cond_1

    .line 19
    #@13
    .line 20
    const/16 p2, 0x130

    .line 21
    #@15
    .line 22
    :cond_0
    if-nez p3, :cond_1

    .line 23
    #@17
    .line 24
    iget-object p2, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 25
    #@19
    .line 26
    check-cast p2, Lax/bd/d3;

    .line 27
    #@1b
    .line 28
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 29
    #@1d
    .line 30
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 31
    .line 32
    #@20
    .line 33
    iget-object p2, p2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 34
    #@22
    .line 35
    iget-wide v0, p4, Lax/bd/h8;->q:J

    .line 36
    #@24
    .line 37
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p3

    #@28
    .line 41
    const-string p5, "[sgtm] Upload succeeded for row_id"

    .line 42
    #@2a
    .line 43
    invoke-virtual {p2, p3, p5}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    #@2d
    .line 46
    sget-object p2, Lax/bd/h6;->Y:Lax/bd/h6;

    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :cond_1
    iget-object p5, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 50
    #@32
    .line 51
    check-cast p5, Lax/bd/d3;

    .line 52
    #@34
    .line 53
    iget-object p5, p5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 54
    #@36
    .line 55
    invoke-static {p5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 56
    .line 57
    #@39
    .line 58
    iget-object p5, p5, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 59
    #@3b
    .line 60
    iget-wide v0, p4, Lax/bd/h8;->q:J

    .line 61
    #@3d
    .line 62
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v0

    #@41
    .line 66
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v1

    #@45
    .line 70
    const-string v2, "[sgtm] Upload failed for row_id. response, exception"

    .line 71
    #@47
    .line 72
    invoke-virtual {p5, v2, v0, v1, p3}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    #@4a
    .line 75
    sget-object p3, Lax/bd/a1;->u:Lax/bd/z0;

    .line 76
    #@4c
    .line 77
    const/4 p5, 0x0

    #@4d
    .line 78
    invoke-virtual {p3, p5}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object p3

    #@51
    .line 82
    check-cast p3, Ljava/lang/String;

    .line 83
    #@53
    .line 84
    const-string p5, ","

    .line 85
    #@55
    .line 86
    invoke-virtual {p3, p5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object p3

    #@59
    .line 90
    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object p3

    #@5d
    .line 94
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object p2

    #@61
    .line 98
    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 99
    .line 100
    #@64
    .line 101
    move-result p2

    #@65
    .line 102
    if-eqz p2, :cond_2

    .line 103
    #@67
    .line 104
    sget-object p2, Lax/bd/h6;->n0:Lax/bd/h6;

    .line 105
    #@69
    .line 106
    goto :goto_0

    #@6a
    .line 107
    :cond_2
    sget-object p2, Lax/bd/h6;->Z:Lax/bd/h6;

    .line 108
    #@6c
    .line 109
    :goto_0
    iget-object p3, p0, Lax/bd/q5;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 110
    #@6e
    .line 111
    iget-object p5, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 112
    #@70
    .line 113
    check-cast p5, Lax/bd/d3;

    .line 114
    #@72
    .line 115
    invoke-virtual {p5}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object p5

    #@76
    .line 119
    new-instance v0, Lax/bd/f;

    .line 120
    #@78
    .line 121
    iget-wide v1, p4, Lax/bd/h8;->q:J

    .line 122
    #@7a
    .line 123
    iget-byte v3, p2, Lax/bd/h6;->q:B

    .line 124
    #@7c
    .line 125
    iget-wide v4, p4, Lax/bd/h8;->o0:J

    .line 126
    #@7e
    .line 127
    invoke-direct/range {v0 .. v5}, Lax/bd/f;-><init>(JIJ)V

    .line 128
    .line 129
    #@81
    .line 130
    invoke-virtual {p5}, Lax/bd/x0;->i()V

    .line 131
    .line 132
    #@84
    .line 133
    invoke-virtual {p5}, Lax/bd/d1;->j()V

    .line 134
    .line 135
    #@87
    .line 136
    const/4 p4, 0x1

    #@88
    .line 137
    invoke-virtual {p5, p4}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 138
    .line 139
    #@8b
    .line 140
    move-result-object v3

    #@8c
    .line 141
    new-instance v4, Lax/bd/u3;

    .line 142
    #@8e
    .line 143
    invoke-direct {v4, p5, v3, v0, p4}, Lax/bd/u3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 144
    .line 145
    #@91
    .line 146
    invoke-virtual {p5, v4}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 147
    .line 148
    #@94
    .line 149
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 150
    #@96
    .line 151
    check-cast p1, Lax/bd/d3;

    .line 152
    #@98
    .line 153
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 154
    #@9a
    .line 155
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 156
    .line 157
    #@9d
    .line 158
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 159
    #@9f
    .line 160
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object p4

    #@a3
    .line 164
    const-string p5, "[sgtm] Updated status for row_id"

    .line 165
    #@a5
    .line 166
    invoke-virtual {p1, p5, p4, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 167
    .line 168
    #@a8
    .line 169
    monitor-enter p3

    #@a9
    .line 170
    :try_start_0
    invoke-virtual {p3, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 171
    .line 172
    #@ac
    .line 173
    invoke-virtual {p3}, Ljava/lang/Object;->notifyAll()V

    .line 174
    .line 175
    #@af
    .line 176
    monitor-exit p3

    #@b0
    .line 177
    return-void

    #@b1
    .line 178
    :catchall_0
    move-exception v0

    #@b2
    .line 179
    move-object p1, v0

    #@b3
    .line 180
    monitor-exit p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@b4
    .line 181
    throw p1
.end method
