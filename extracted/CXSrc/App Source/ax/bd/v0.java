# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 7 methods • 0 annotations • max 9 registers

.class public final Lax/bd/v0;
.super Lax/bd/x0;
.source "SourceFile"


# instance fields
.field public final X:Lax/a0/a;

.field public final Y:Lax/a0/a;

.field public Z:J


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance p1, Lax/a0/a;

    .line 5
    #@5
    .line 6
    invoke-direct {p1}, Lax/a0/a;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/v0;->Y:Lax/a0/a;

    .line 10
    #@a
    .line 11
    new-instance p1, Lax/a0/a;

    .line 12
    #@c
    .line 13
    invoke-direct {p1}, Lax/a0/a;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object p1, p0, Lax/bd/v0;->X:Lax/a0/a;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public final j(JLjava/lang/String;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    #@6
    .line 7
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-nez v1, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 15
    #@f
    .line 16
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 17
    .line 18
    #@12
    .line 19
    new-instance v1, Lax/bd/a;

    .line 20
    #@14
    .line 21
    invoke-direct {v1, p0, p3, p1, p2}, Lax/bd/a;-><init>(Lax/bd/v0;Ljava/lang/String;J)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void

    #@1b
    .line 28
    :cond_1
    :goto_0
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 29
    #@1d
    .line 30
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 31
    .line 32
    #@20
    .line 33
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 34
    #@22
    .line 35
    const-string p2, "Ad unit id must be a non-empty string"

    .line 36
    #@24
    .line 37
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method

.method public final k(JLjava/lang/String;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    #@6
    .line 7
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-nez v1, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 15
    #@f
    .line 16
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 17
    .line 18
    #@12
    .line 19
    new-instance v1, Lax/bd/a0;

    .line 20
    #@14
    .line 21
    invoke-direct {v1, p0, p3, p1, p2}, Lax/bd/a0;-><init>(Lax/bd/v0;Ljava/lang/String;J)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void

    #@1b
    .line 28
    :cond_1
    :goto_0
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 29
    #@1d
    .line 30
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 31
    .line 32
    #@20
    .line 33
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 34
    #@22
    .line 35
    const-string p2, "Ad unit id must be a non-empty string"

    .line 36
    #@24
    .line 37
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method

.method public final l(J)V
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/d3;->u0:Lax/bd/q6;

    .line 6
    #@6
    .line 7
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 8
    .line 9
    #@9
    .line 10
    const/4 v1, 0x0

    #@a
    .line 11
    invoke-virtual {v0, v1}, Lax/bd/q6;->o(Z)Lax/bd/j6;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    iget-object v1, p0, Lax/bd/v0;->X:Lax/a0/a;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1}, Lax/a0/a;->keySet()Ljava/util/Set;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v2

    #@14
    .line 21
    check-cast v2, Lax/a0/a$c;

    .line 22
    #@16
    .line 23
    invoke-virtual {v2}, Lax/a0/a$c;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v2

    #@1a
    .line 27
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v3

    #@1e
    .line 31
    if-eqz v3, :cond_0

    .line 32
    #@20
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v3

    #@24
    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    #@26
    .line 39
    invoke-virtual {v1, v3}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v4

    #@2a
    .line 43
    check-cast v4, Ljava/lang/Long;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-wide v4

    #@30
    .line 49
    sub-long v4, p1, v4

    .line 50
    #@32
    .line 51
    invoke-virtual {p0, v3, v4, v5, v0}, Lax/bd/v0;->n(Ljava/lang/String;JLax/bd/j6;)V

    .line 52
    .line 53
    #@35
    .line 54
    goto :goto_0

    #@36
    .line 55
    :cond_0
    invoke-virtual {v1}, Lax/a0/s;->isEmpty()Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v1

    #@3a
    .line 59
    if-nez v1, :cond_1

    .line 60
    #@3c
    .line 61
    iget-wide v1, p0, Lax/bd/v0;->Z:J

    .line 62
    #@3e
    .line 63
    sub-long v1, p1, v1

    .line 64
    #@40
    .line 65
    invoke-virtual {p0, v1, v2, v0}, Lax/bd/v0;->m(JLax/bd/j6;)V

    .line 66
    .line 67
    #@43
    .line 68
    :cond_1
    invoke-virtual {p0, p1, p2}, Lax/bd/v0;->o(J)V

    .line 69
    .line 70
    #@46
    .line 71
    return-void
.end method

.method public final m(JLax/bd/j6;)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    if-nez p3, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 13
    #@d
    .line 14
    const-string p2, "Not logging ad exposure. No active activity"

    .line 15
    #@f
    .line 16
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    return-void

    #@13
    .line 20
    :cond_0
    const-wide/16 v1, 0x3e8

    .line 21
    #@15
    .line 22
    cmp-long v3, p1, v1

    .line 23
    #@17
    .line 24
    if-gez v3, :cond_1

    .line 25
    #@19
    .line 26
    iget-object p3, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 27
    #@1b
    .line 28
    invoke-static {p3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object p3, p3, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 32
    #@20
    .line 33
    const-string v0, "Not logging ad exposure. Less than 1000 ms. exposure"

    .line 34
    #@22
    .line 35
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p1

    #@26
    .line 39
    invoke-virtual {p3, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    #@29
    .line 42
    return-void

    #@2a
    .line 43
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 44
    #@2c
    .line 45
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    #@2f
    .line 48
    const-string v2, "_xt"

    .line 49
    #@31
    .line 50
    invoke-virtual {v1, v2, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 51
    .line 52
    #@34
    .line 53
    const/4 p1, 0x1

    #@35
    .line 54
    invoke-static {p3, v1, p1}, Lax/bd/j9;->b0(Lax/bd/j6;Landroid/os/Bundle;Z)V

    .line 55
    .line 56
    #@38
    .line 57
    iget-object p1, v0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 58
    #@3a
    .line 59
    invoke-static {p1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 60
    .line 61
    #@3d
    .line 62
    const-string p2, "am"

    .line 63
    #@3f
    .line 64
    const-string p3, "_xa"

    .line 65
    #@41
    .line 66
    invoke-virtual {p1, p2, p3, v1}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 67
    .line 68
    #@44
    .line 69
    return-void
.end method

.method public final n(Ljava/lang/String;JLax/bd/j6;)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    if-nez p4, :cond_0

    .line 6
    #@6
    .line 7
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 13
    #@d
    .line 14
    const-string p2, "Not logging ad unit exposure. No active activity"

    .line 15
    #@f
    .line 16
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    return-void

    #@13
    .line 20
    :cond_0
    const-wide/16 v1, 0x3e8

    .line 21
    #@15
    .line 22
    cmp-long v3, p2, v1

    .line 23
    #@17
    .line 24
    if-gez v3, :cond_1

    .line 25
    #@19
    .line 26
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 27
    #@1b
    .line 28
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 32
    #@20
    .line 33
    const-string p4, "Not logging ad unit exposure. Less than 1000 ms. exposure"

    .line 34
    #@22
    .line 35
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p2

    #@26
    .line 39
    invoke-virtual {p1, p2, p4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    #@29
    .line 42
    return-void

    #@2a
    .line 43
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 44
    #@2c
    .line 45
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    #@2f
    .line 48
    const-string v2, "_ai"

    .line 49
    #@31
    .line 50
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    const-string p1, "_xt"

    .line 54
    #@36
    .line 55
    invoke-virtual {v1, p1, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 56
    .line 57
    #@39
    .line 58
    const/4 p1, 0x1

    #@3a
    .line 59
    invoke-static {p4, v1, p1}, Lax/bd/j9;->b0(Lax/bd/j6;Landroid/os/Bundle;Z)V

    .line 60
    .line 61
    #@3d
    .line 62
    iget-object p1, v0, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 63
    #@3f
    .line 64
    invoke-static {p1}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 65
    .line 66
    #@42
    .line 67
    const-string p2, "am"

    .line 68
    #@44
    .line 69
    const-string p3, "_xu"

    .line 70
    #@46
    .line 71
    invoke-virtual {p1, p2, p3, v1}, Lax/bd/z5;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 72
    .line 73
    #@49
    .line 74
    return-void
.end method

.method public final o(J)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/v0;->X:Lax/a0/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/a0/a;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    check-cast v1, Lax/a0/a$c;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Lax/a0/a$c;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    if-eqz v2, :cond_0

    .line 18
    #@12
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v2

    #@16
    .line 23
    check-cast v2, Ljava/lang/String;

    .line 24
    #@18
    .line 25
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v3

    #@1c
    .line 29
    invoke-virtual {v0, v2, v3}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :cond_0
    invoke-virtual {v0}, Lax/a0/s;->isEmpty()Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result v0

    #@24
    .line 37
    if-nez v0, :cond_1

    .line 38
    #@26
    .line 39
    iput-wide p1, p0, Lax/bd/v0;->Z:J

    .line 40
    #@28
    .line 41
    :cond_1
    return-void
.end method
