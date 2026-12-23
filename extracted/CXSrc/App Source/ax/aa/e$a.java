# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 3 annotations • max 8 registers

.class public Lax/aa/e$a;
.super Lax/r9/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/r9/e<",
        "Lax/aa/e;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lax/aa/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/e$a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/e$a;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/aa/e$a;->b:Lax/aa/e$a;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/r9/e;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic s(Lax/pa/j;Z)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/i;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1, p2}, Lax/aa/e$a;->u(Lax/pa/j;Z)Lax/aa/e;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public bridge synthetic t(Ljava/lang/Object;Lax/pa/g;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    check-cast p1, Lax/aa/e;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lax/aa/e$a;->v(Lax/aa/e;Lax/pa/g;Z)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public u(Lax/pa/j;Z)Lax/aa/e;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/i;
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-nez p2, :cond_0

    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lax/r9/c;->h(Lax/pa/j;)V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lax/r9/a;->q(Lax/pa/j;)Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    move-object v1, v0

    #@c
    .line 13
    :goto_0
    if-nez v1, :cond_7

    .line 14
    #@e
    .line 15
    move-object v1, v0

    #@f
    .line 16
    move-object v2, v1

    #@10
    .line 17
    :goto_1
    invoke-virtual {p1}, Lax/pa/j;->v()Lax/pa/m;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v3

    #@14
    .line 21
    sget-object v4, Lax/pa/m;->x0:Lax/pa/m;

    .line 22
    #@16
    .line 23
    if-ne v3, v4, :cond_3

    .line 24
    #@18
    .line 25
    invoke-virtual {p1}, Lax/pa/j;->r()Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v3

    #@1c
    .line 29
    invoke-virtual {p1}, Lax/pa/j;->i0()Lax/pa/m;

    .line 30
    .line 31
    #@1f
    .line 32
    const-string v4, "template_id"

    .line 33
    #@21
    .line 34
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result v4

    #@25
    .line 38
    if-eqz v4, :cond_1

    .line 39
    #@27
    .line 40
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v1

    #@2b
    .line 44
    invoke-virtual {v1, p1}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v1

    #@2f
    .line 48
    check-cast v1, Ljava/lang/String;

    .line 49
    #@31
    .line 50
    goto :goto_1

    #@32
    .line 51
    :cond_1
    const-string v4, "fields"

    .line 52
    #@34
    .line 53
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    #@37
    .line 56
    move-result v3

    #@38
    .line 57
    if-eqz v3, :cond_2

    .line 58
    #@3a
    .line 59
    sget-object v2, Lax/aa/d$a;->b:Lax/aa/d$a;

    .line 60
    #@3c
    .line 61
    invoke-static {v2}, Lax/r9/d;->c(Lax/r9/c;)Lax/r9/c;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v2

    #@40
    .line 65
    invoke-virtual {v2, p1}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v2

    #@44
    .line 69
    check-cast v2, Ljava/util/List;

    .line 70
    #@46
    .line 71
    goto :goto_1

    #@47
    .line 72
    :cond_2
    invoke-static {p1}, Lax/r9/c;->o(Lax/pa/j;)V

    .line 73
    .line 74
    #@4a
    .line 75
    goto :goto_1

    #@4b
    .line 76
    :cond_3
    if-eqz v1, :cond_6

    .line 77
    #@4d
    .line 78
    if-eqz v2, :cond_5

    .line 79
    #@4f
    .line 80
    new-instance v0, Lax/aa/e;

    .line 81
    #@51
    .line 82
    invoke-direct {v0, v1, v2}, Lax/aa/e;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 83
    .line 84
    #@54
    .line 85
    if-nez p2, :cond_4

    .line 86
    #@56
    .line 87
    invoke-static {p1}, Lax/r9/c;->e(Lax/pa/j;)V

    .line 88
    .line 89
    #@59
    .line 90
    :cond_4
    invoke-virtual {v0}, Lax/aa/e;->a()Ljava/lang/String;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object p1

    #@5d
    .line 94
    invoke-static {v0, p1}, Lax/r9/b;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    #@60
    .line 97
    return-object v0

    #@61
    .line 98
    :cond_5
    const-string p2, "Required field \"fields\" missing."

    .line 99
    #@63
    .line 100
    invoke-static {p1, p2}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 101
    .line 102
    #@66
    .line 103
    return-object v0

    #@67
    .line 104
    :cond_6
    const-string p2, "Required field \"template_id\" missing."

    .line 105
    #@69
    .line 106
    invoke-static {p1, p2}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 107
    .line 108
    #@6c
    .line 109
    return-object v0

    #@6d
    .line 110
    :cond_7
    const-string p2, "No subtype found that matches tag: \""

    .line 111
    #@6f
    .line 112
    const-string v2, "\""

    .line 113
    #@71
    .line 114
    invoke-static {p2, v1, v2}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object p2

    #@75
    .line 118
    invoke-static {p1, p2}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 119
    .line 120
    #@78
    .line 121
    return-object v0
.end method

.method public v(Lax/aa/e;Lax/pa/g;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    if-nez p3, :cond_0

    .line 2
    #@2
    .line 3
    invoke-virtual {p2}, Lax/pa/g;->t0()V

    .line 4
    .line 5
    #@5
    .line 6
    :cond_0
    const-string v0, "template_id"

    .line 7
    #@7
    .line 8
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    iget-object v1, p1, Lax/aa/e;->a:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0, v1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 18
    .line 19
    #@13
    .line 20
    const-string v0, "fields"

    .line 21
    #@15
    .line 22
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    sget-object v0, Lax/aa/d$a;->b:Lax/aa/d$a;

    .line 26
    #@1a
    .line 27
    invoke-static {v0}, Lax/r9/d;->c(Lax/r9/c;)Lax/r9/c;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    iget-object p1, p1, Lax/aa/e;->b:Ljava/util/List;

    .line 32
    #@20
    .line 33
    invoke-virtual {v0, p1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 34
    .line 35
    #@23
    .line 36
    if-nez p3, :cond_1

    .line 37
    #@25
    .line 38
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 39
    .line 40
    #@28
    .line 41
    :cond_1
    return-void
.end method
