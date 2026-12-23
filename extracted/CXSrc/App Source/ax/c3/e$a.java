# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 6 methods • 2 annotations • max 16 registers

.class final Lax/c3/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/b1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Lax/c3/b1;

.field private b:Z

.field final synthetic c:Lax/c3/e;


# direct methods
.method public constructor <init>(Lax/c3/e;Lax/c3/b1;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/b1;->a()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public b(J)I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c3/e;->s()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    #@8
    .line 9
    const/4 p1, -0x3

    #@9
    .line 10
    return p1

    #@a
    .line 11
    :cond_0
    iget-object v0, p0, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 12
    #@c
    .line 13
    invoke-interface {v0, p1, p2}, Lax/c3/b1;->b(J)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result p1

    #@10
    .line 17
    return p1
.end method

.method public c(Lax/s2/p;Lax/p2/g;I)I
    .locals 12

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c3/e;->s()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    const/4 v1, -0x3

    #@7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    #@9
    .line 10
    return v1

    #@a
    .line 11
    :cond_0
    iget-boolean v0, p0, Lax/c3/e$a;->b:Z

    .line 12
    #@c
    .line 13
    const/4 v2, 0x4

    #@d
    .line 14
    const/4 v3, -0x4

    #@e
    .line 15
    if-eqz v0, :cond_1

    .line 16
    #@10
    .line 17
    invoke-virtual {p2, v2}, Lax/p2/a;->s(I)V

    .line 18
    .line 19
    #@13
    .line 20
    return v3

    #@14
    .line 21
    :cond_1
    iget-object v0, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 22
    #@16
    .line 23
    invoke-virtual {v0}, Lax/c3/e;->d()J

    .line 24
    .line 25
    #@19
    .line 26
    move-result-wide v4

    #@1a
    .line 27
    iget-object v0, p0, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 28
    #@1c
    .line 29
    invoke-interface {v0, p1, p2, p3}, Lax/c3/b1;->c(Lax/s2/p;Lax/p2/g;I)I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result p3

    #@20
    .line 33
    const/4 v0, -0x5

    #@21
    .line 34
    const-wide/high16 v6, -0x8000000000000000L

    .line 35
    #@23
    .line 36
    if-ne p3, v0, :cond_6

    .line 37
    #@25
    .line 38
    iget-object p2, p1, Lax/s2/p;->b:Lax/j2/s;

    .line 39
    #@27
    .line 40
    invoke-static {p2}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object p2

    #@2b
    .line 44
    check-cast p2, Lax/j2/s;

    .line 45
    #@2d
    .line 46
    iget p3, p2, Lax/j2/s;->J:I

    .line 47
    #@2f
    .line 48
    if-nez p3, :cond_2

    .line 49
    #@31
    .line 50
    iget v1, p2, Lax/j2/s;->K:I

    .line 51
    #@33
    .line 52
    if-eqz v1, :cond_5

    .line 53
    #@35
    .line 54
    :cond_2
    iget-object v1, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 55
    #@37
    .line 56
    iget-wide v2, v1, Lax/c3/e;->n0:J

    .line 57
    #@39
    .line 58
    const-wide/16 v4, 0x0

    .line 59
    #@3b
    .line 60
    const/4 v8, 0x0

    #@3c
    .line 61
    cmp-long v9, v2, v4

    .line 62
    #@3e
    .line 63
    if-eqz v9, :cond_3

    .line 64
    #@40
    .line 65
    const/4 p3, 0x0

    #@41
    .line 66
    :cond_3
    iget-wide v1, v1, Lax/c3/e;->o0:J

    .line 67
    #@43
    .line 68
    cmp-long v3, v1, v6

    .line 69
    #@45
    .line 70
    if-eqz v3, :cond_4

    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_4
    iget v8, p2, Lax/j2/s;->K:I

    .line 74
    #@4a
    .line 75
    :goto_0
    invoke-virtual {p2}, Lax/j2/s;->b()Lax/j2/s$b;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object p2

    #@4e
    .line 79
    invoke-virtual {p2, p3}, Lax/j2/s$b;->d0(I)Lax/j2/s$b;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object p2

    #@52
    .line 83
    invoke-virtual {p2, v8}, Lax/j2/s$b;->e0(I)Lax/j2/s$b;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object p2

    #@56
    .line 87
    invoke-virtual {p2}, Lax/j2/s$b;->P()Lax/j2/s;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object p2

    #@5a
    .line 91
    iput-object p2, p1, Lax/s2/p;->b:Lax/j2/s;

    .line 92
    #@5c
    .line 93
    :cond_5
    return v0

    #@5d
    .line 94
    :cond_6
    iget-object p1, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 95
    #@5f
    .line 96
    iget-wide v8, p1, Lax/c3/e;->o0:J

    .line 97
    #@61
    .line 98
    cmp-long p1, v8, v6

    .line 99
    #@63
    .line 100
    if-eqz p1, :cond_9

    .line 101
    #@65
    .line 102
    if-ne p3, v3, :cond_7

    .line 103
    #@67
    .line 104
    iget-wide v10, p2, Lax/p2/g;->o0:J

    .line 105
    #@69
    .line 106
    cmp-long p1, v10, v8

    .line 107
    #@6b
    .line 108
    if-gez p1, :cond_8

    .line 109
    #@6d
    .line 110
    :cond_7
    if-ne p3, v1, :cond_9

    .line 111
    #@6f
    .line 112
    cmp-long p1, v4, v6

    .line 113
    #@71
    .line 114
    if-nez p1, :cond_9

    .line 115
    #@73
    .line 116
    iget-boolean p1, p2, Lax/p2/g;->n0:Z

    .line 117
    #@75
    .line 118
    if-nez p1, :cond_9

    .line 119
    #@77
    .line 120
    :cond_8
    invoke-virtual {p2}, Lax/p2/g;->j()V

    .line 121
    .line 122
    #@7a
    .line 123
    invoke-virtual {p2, v2}, Lax/p2/a;->s(I)V

    .line 124
    .line 125
    #@7d
    .line 126
    const/4 p1, 0x1

    #@7e
    .line 127
    iput-boolean p1, p0, Lax/c3/e$a;->b:Z

    .line 128
    #@80
    .line 129
    return v3

    #@81
    .line 130
    :cond_9
    return p3
.end method

.method public d()V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-boolean v0, p0, Lax/c3/e$a;->b:Z

    .line 3
    #@3
    .line 4
    return-void
.end method

.method public isReady()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/e$a;->c:Lax/c3/e;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c3/e;->s()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    if-nez v0, :cond_0

    .line 8
    #@8
    .line 9
    iget-object v0, p0, Lax/c3/e$a;->a:Lax/c3/b1;

    .line 10
    #@a
    .line 11
    invoke-interface {v0}, Lax/c3/b1;->isReady()Z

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
    const/4 v0, 0x1

    #@11
    .line 18
    return v0

    #@12
    .line 19
    :cond_0
    const/4 v0, 0x0

    #@13
    .line 20
    return v0
.end method
