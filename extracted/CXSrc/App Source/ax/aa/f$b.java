# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 3 annotations • max 6 registers

.class public Lax/aa/f$b;
.super Lax/r9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/r9/f<",
        "Lax/aa/f;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lax/aa/f$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/f$b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/f$b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/aa/f$b;->b:Lax/aa/f$b;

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
    invoke-virtual {p0, p1}, Lax/aa/f$b;->s(Lax/pa/j;)Lax/aa/f;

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
    check-cast p1, Lax/aa/f;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2}, Lax/aa/f$b;->t(Lax/aa/f;Lax/pa/g;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public s(Lax/pa/j;)Lax/aa/f;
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
    if-eqz v0, :cond_4

    .line 27
    #@1b
    .line 28
    const-string v2, "template_not_found"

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
    invoke-static {v0}, Lax/aa/f;->c(Ljava/lang/String;)Lax/aa/f;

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
    const-string v2, "restricted_content"

    .line 55
    #@37
    .line 56
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v0

    #@3b
    .line 60
    if-eqz v0, :cond_2

    .line 61
    #@3d
    .line 62
    sget-object v0, Lax/aa/f;->c:Lax/aa/f;

    .line 63
    #@3f
    .line 64
    goto :goto_1

    #@40
    .line 65
    :cond_2
    sget-object v0, Lax/aa/f;->d:Lax/aa/f;

    .line 66
    #@42
    .line 67
    :goto_1
    if-nez v1, :cond_3

    .line 68
    #@44
    .line 69
    invoke-static {p1}, Lax/r9/c;->n(Lax/pa/j;)V

    .line 70
    .line 71
    #@47
    .line 72
    invoke-static {p1}, Lax/r9/c;->e(Lax/pa/j;)V

    .line 73
    .line 74
    #@4a
    .line 75
    :cond_3
    return-object v0

    #@4b
    .line 76
    :cond_4
    const-string v0, "Required field missing: .tag"

    .line 77
    #@4d
    .line 78
    invoke-static {p1, v0}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 79
    .line 80
    #@50
    .line 81
    const/4 p1, 0x0

    #@51
    .line 82
    return-object p1
.end method

.method public t(Lax/aa/f;Lax/pa/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/aa/f$a;->a:[I

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/aa/f;->b()Lax/aa/f$c;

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
    if-eq v0, v1, :cond_1

    .line 15
    #@f
    .line 16
    const/4 p1, 0x2

    #@10
    .line 17
    if-eq v0, p1, :cond_0

    .line 18
    #@12
    .line 19
    const-string p1, "other"

    .line 20
    #@14
    .line 21
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void

    #@18
    .line 25
    :cond_0
    const-string p1, "restricted_content"

    .line 26
    #@1a
    .line 27
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 28
    .line 29
    #@1d
    .line 30
    return-void

    #@1e
    .line 31
    :cond_1
    invoke-virtual {p2}, Lax/pa/g;->t0()V

    .line 32
    .line 33
    #@21
    .line 34
    const-string v0, "template_not_found"

    .line 35
    #@23
    .line 36
    invoke-virtual {p0, v0, p2}, Lax/r9/a;->r(Ljava/lang/String;Lax/pa/g;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v0

    #@2d
    .line 46
    invoke-static {p1}, Lax/aa/f;->a(Lax/aa/f;)Ljava/lang/String;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object p1

    #@31
    .line 50
    invoke-virtual {v0, p1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 54
    .line 55
    #@37
    .line 56
    return-void
.end method
