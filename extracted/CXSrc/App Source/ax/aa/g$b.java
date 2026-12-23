# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 3 annotations • max 5 registers

.class public Lax/aa/g$b;
.super Lax/r9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/r9/f<",
        "Lax/aa/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lax/aa/g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/g$b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/g$b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/aa/g$b;->b:Lax/aa/g$b;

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
    invoke-virtual {p0, p1}, Lax/aa/g$b;->s(Lax/pa/j;)Lax/aa/g;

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
    check-cast p1, Lax/aa/g;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2}, Lax/aa/g$b;->t(Lax/aa/g;Lax/pa/g;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public s(Lax/pa/j;)Lax/aa/g;
    .locals 3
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
    if-eqz v0, :cond_3

    .line 27
    #@1b
    .line 28
    const-string v2, "filter_some"

    .line 29
    #@1d
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v0

    #@21
    .line 34
    if-eqz v0, :cond_1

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
    invoke-static {v0}, Lax/r9/d;->c(Lax/r9/c;)Lax/r9/c;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    invoke-virtual {v0, p1}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v0

    #@32
    .line 51
    check-cast v0, Ljava/util/List;

    .line 52
    #@34
    .line 53
    invoke-static {v0}, Lax/aa/g;->b(Ljava/util/List;)Lax/aa/g;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v0

    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_1
    sget-object v0, Lax/aa/g;->c:Lax/aa/g;

    .line 59
    #@3b
    .line 60
    :goto_1
    if-nez v1, :cond_2

    .line 61
    #@3d
    .line 62
    invoke-static {p1}, Lax/r9/c;->n(Lax/pa/j;)V

    .line 63
    .line 64
    #@40
    .line 65
    invoke-static {p1}, Lax/r9/c;->e(Lax/pa/j;)V

    .line 66
    .line 67
    #@43
    .line 68
    :cond_2
    return-object v0

    #@44
    .line 69
    :cond_3
    const-string v0, "Required field missing: .tag"

    .line 70
    #@46
    .line 71
    invoke-static {p1, v0}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 72
    .line 73
    #@49
    .line 74
    const/4 p1, 0x0

    #@4a
    .line 75
    return-object p1
.end method

.method public t(Lax/aa/g;Lax/pa/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/aa/g$a;->a:[I

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/aa/g;->c()Lax/aa/g$c;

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
    if-eq v0, v1, :cond_0

    .line 15
    #@f
    .line 16
    const-string p1, "other"

    .line 17
    #@11
    .line 18
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    :cond_0
    invoke-virtual {p2}, Lax/pa/g;->t0()V

    .line 23
    .line 24
    #@18
    .line 25
    const-string v0, "filter_some"

    .line 26
    #@1a
    .line 27
    invoke-virtual {p0, v0, p2}, Lax/r9/a;->r(Ljava/lang/String;Lax/pa/g;)V

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    invoke-static {v0}, Lax/r9/d;->c(Lax/r9/c;)Lax/r9/c;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    invoke-static {p1}, Lax/aa/g;->a(Lax/aa/g;)Ljava/util/List;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object p1

    #@2c
    .line 45
    invoke-virtual {v0, p1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 49
    .line 50
    #@32
    .line 51
    return-void
.end method
