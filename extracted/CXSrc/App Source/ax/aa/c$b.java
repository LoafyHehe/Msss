# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 3 annotations • max 6 registers

.class Lax/aa/c$b;
.super Lax/r9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/r9/f<",
        "Lax/aa/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lax/aa/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/c$b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/c$b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/aa/c$b;->b:Lax/aa/c$b;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/r9/f;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lax/pa/j;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/i;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/aa/c$b;->s(Lax/pa/j;)Lax/aa/c;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public bridge synthetic k(Ljava/lang/Object;Lax/pa/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    check-cast p1, Lax/aa/c;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2}, Lax/aa/c$b;->t(Lax/aa/c;Lax/pa/g;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public s(Lax/pa/j;)Lax/aa/c;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/i;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Lax/pa/j;->v()Lax/pa/m;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    sget-object v1, Lax/pa/m;->z0:Lax/pa/m;

    .line 6
    #@6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lax/r9/c;->i(Lax/pa/j;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    invoke-virtual {p1}, Lax/pa/j;->i0()Lax/pa/m;

    .line 14
    .line 15
    #@f
    .line 16
    const/4 v1, 0x1

    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :cond_0
    invoke-static {p1}, Lax/r9/c;->h(Lax/pa/j;)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-static {p1}, Lax/r9/a;->q(Lax/pa/j;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    const/4 v1, 0x0

    #@19
    .line 26
    :goto_0
    if-eqz v0, :cond_7

    .line 27
    #@1b
    .line 28
    const-string v2, "malformed_path"

    .line 29
    #@1d
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v3

    #@21
    .line 34
    if-eqz v3, :cond_1

    .line 35
    #@23
    .line 36
    invoke-static {v2, p1}, Lax/r9/c;->f(Ljava/lang/String;Lax/pa/j;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    invoke-virtual {v0, p1}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    check-cast v0, Ljava/lang/String;

    .line 48
    #@30
    .line 49
    invoke-static {v0}, Lax/aa/c;->b(Ljava/lang/String;)Lax/aa/c;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v0

    #@34
    .line 53
    goto :goto_1

    #@35
    .line 54
    :cond_1
    const-string v2, "not_found"

    .line 55
    #@37
    .line 56
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v2

    #@3b
    .line 60
    if-eqz v2, :cond_2

    .line 61
    #@3d
    .line 62
    sget-object v0, Lax/aa/c;->c:Lax/aa/c;

    .line 63
    #@3f
    .line 64
    goto :goto_1

    #@40
    .line 65
    :cond_2
    const-string v2, "not_file"

    .line 66
    #@42
    .line 67
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    #@45
    .line 70
    move-result v2

    #@46
    .line 71
    if-eqz v2, :cond_3

    .line 72
    #@48
    .line 73
    sget-object v0, Lax/aa/c;->d:Lax/aa/c;

    .line 74
    #@4a
    .line 75
    goto :goto_1

    #@4b
    .line 76
    :cond_3
    const-string v2, "not_folder"

    .line 77
    #@4d
    .line 78
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    #@50
    .line 81
    move-result v2

    #@51
    .line 82
    if-eqz v2, :cond_4

    .line 83
    #@53
    .line 84
    sget-object v0, Lax/aa/c;->e:Lax/aa/c;

    .line 85
    #@55
    .line 86
    goto :goto_1

    #@56
    .line 87
    :cond_4
    const-string v2, "restricted_content"

    .line 88
    #@58
    .line 89
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result v0

    #@5c
    .line 93
    if-eqz v0, :cond_5

    .line 94
    #@5e
    .line 95
    sget-object v0, Lax/aa/c;->f:Lax/aa/c;

    .line 96
    #@60
    .line 97
    goto :goto_1

    #@61
    .line 98
    :cond_5
    sget-object v0, Lax/aa/c;->g:Lax/aa/c;

    .line 99
    #@63
    .line 100
    :goto_1
    if-nez v1, :cond_6

    .line 101
    #@65
    .line 102
    invoke-static {p1}, Lax/r9/c;->n(Lax/pa/j;)V

    .line 103
    .line 104
    #@68
    .line 105
    invoke-static {p1}, Lax/r9/c;->e(Lax/pa/j;)V

    .line 106
    .line 107
    #@6b
    .line 108
    :cond_6
    return-object v0

    #@6c
    .line 109
    :cond_7
    const-string v0, "Required field missing: .tag"

    .line 110
    #@6e
    .line 111
    invoke-static {p1, v0}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 112
    .line 113
    #@71
    .line 114
    const/4 p1, 0x0

    #@72
    .line 115
    return-object p1
.end method

.method public t(Lax/aa/c;Lax/pa/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/aa/c$a;->a:[I

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/aa/c;->c()Lax/aa/c$c;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    aget v0, v0, v1

    .line 12
    #@c
    .line 13
    const/4 v1, 0x1

    #@d
    .line 14
    if-eq v0, v1, :cond_4

    .line 15
    #@f
    .line 16
    const/4 p1, 0x2

    #@10
    .line 17
    if-eq v0, p1, :cond_3

    .line 18
    #@12
    .line 19
    const/4 p1, 0x3

    #@13
    .line 20
    if-eq v0, p1, :cond_2

    .line 21
    #@15
    .line 22
    const/4 p1, 0x4

    #@16
    .line 23
    if-eq v0, p1, :cond_1

    .line 24
    #@18
    .line 25
    const/4 p1, 0x5

    #@19
    .line 26
    if-eq v0, p1, :cond_0

    .line 27
    #@1b
    .line 28
    const-string p1, "other"

    .line 29
    #@1d
    .line 30
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    return-void

    #@21
    .line 34
    :cond_0
    const-string p1, "restricted_content"

    .line 35
    #@23
    .line 36
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    return-void

    #@27
    .line 40
    :cond_1
    const-string p1, "not_folder"

    .line 41
    #@29
    .line 42
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    return-void

    #@2d
    .line 46
    :cond_2
    const-string p1, "not_file"

    .line 47
    #@2f
    .line 48
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    return-void

    #@33
    .line 52
    :cond_3
    const-string p1, "not_found"

    .line 53
    #@35
    .line 54
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 55
    .line 56
    #@38
    .line 57
    return-void

    #@39
    .line 58
    :cond_4
    invoke-virtual {p2}, Lax/pa/g;->t0()V

    .line 59
    .line 60
    #@3c
    .line 61
    const-string v0, "malformed_path"

    .line 62
    #@3e
    .line 63
    invoke-virtual {p0, v0, p2}, Lax/r9/a;->r(Ljava/lang/String;Lax/pa/g;)V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 67
    .line 68
    #@44
    .line 69
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v0

    #@48
    .line 73
    invoke-static {p1}, Lax/aa/c;->a(Lax/aa/c;)Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object p1

    #@4c
    .line 77
    invoke-virtual {v0, p1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 81
    .line 82
    #@52
    .line 83
    return-void
.end method
