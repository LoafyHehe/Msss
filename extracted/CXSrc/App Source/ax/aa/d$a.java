# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 3 annotations • max 8 registers

.class Lax/aa/d$a;
.super Lax/r9/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/r9/e<",
        "Lax/aa/d;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lax/aa/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/d$a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/d$a;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/aa/d$a;->b:Lax/aa/d$a;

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
    invoke-virtual {p0, p1, p2}, Lax/aa/d$a;->u(Lax/pa/j;Z)Lax/aa/d;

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
    check-cast p1, Lax/aa/d;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lax/aa/d$a;->v(Lax/aa/d;Lax/pa/g;Z)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public u(Lax/pa/j;Z)Lax/aa/d;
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
    const-string v4, "name"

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
    const-string v4, "value"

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
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v2

    #@3e
    .line 63
    invoke-virtual {v2, p1}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v2

    #@42
    .line 67
    check-cast v2, Ljava/lang/String;

    .line 68
    #@44
    .line 69
    goto :goto_1

    #@45
    .line 70
    :cond_2
    invoke-static {p1}, Lax/r9/c;->o(Lax/pa/j;)V

    .line 71
    .line 72
    #@48
    .line 73
    goto :goto_1

    #@49
    .line 74
    :cond_3
    if-eqz v1, :cond_6

    .line 75
    #@4b
    .line 76
    if-eqz v2, :cond_5

    .line 77
    #@4d
    .line 78
    new-instance v0, Lax/aa/d;

    .line 79
    #@4f
    .line 80
    invoke-direct {v0, v1, v2}, Lax/aa/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    if-nez p2, :cond_4

    .line 84
    #@54
    .line 85
    invoke-static {p1}, Lax/r9/c;->e(Lax/pa/j;)V

    .line 86
    .line 87
    #@57
    .line 88
    :cond_4
    invoke-virtual {v0}, Lax/aa/d;->a()Ljava/lang/String;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object p1

    #@5b
    .line 92
    invoke-static {v0, p1}, Lax/r9/b;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    #@5e
    .line 95
    return-object v0

    #@5f
    .line 96
    :cond_5
    const-string p2, "Required field \"value\" missing."

    .line 97
    #@61
    .line 98
    invoke-static {p1, p2}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 99
    .line 100
    #@64
    .line 101
    return-object v0

    #@65
    .line 102
    :cond_6
    const-string p2, "Required field \"name\" missing."

    .line 103
    #@67
    .line 104
    invoke-static {p1, p2}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 105
    .line 106
    #@6a
    .line 107
    return-object v0

    #@6b
    .line 108
    :cond_7
    const-string p2, "No subtype found that matches tag: \""

    .line 109
    #@6d
    .line 110
    const-string v2, "\""

    .line 111
    #@6f
    .line 112
    invoke-static {p2, v1, v2}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object p2

    #@73
    .line 116
    invoke-static {p1, p2}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 117
    .line 118
    #@76
    .line 119
    return-object v0
.end method

.method public v(Lax/aa/d;Lax/pa/g;Z)V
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
    const-string v0, "name"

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
    iget-object v1, p1, Lax/aa/d;->a:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0, v1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 18
    .line 19
    #@13
    .line 20
    const-string v0, "value"

    .line 21
    #@15
    .line 22
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    iget-object p1, p1, Lax/aa/d;->b:Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v0, p1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 32
    .line 33
    #@21
    .line 34
    if-nez p3, :cond_1

    .line 35
    #@23
    .line 36
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 37
    .line 38
    #@26
    .line 39
    :cond_1
    return-void
.end method
