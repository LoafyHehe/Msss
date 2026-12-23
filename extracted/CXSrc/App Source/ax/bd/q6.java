# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 10 fields • 9 methods • 0 annotations • max 24 registers

.class public final Lax/bd/q6;
.super Lax/bd/d1;
.source "SourceFile"


# instance fields
.field public volatile Y:Lax/bd/j6;

.field public volatile Z:Lax/bd/j6;

.field public n0:Lax/bd/j6;

.field public final o0:Lj$/util/concurrent/ConcurrentHashMap;

.field public p0:Lax/xc/t1;

.field public volatile q0:Z

.field public volatile r0:Lax/bd/j6;

.field public s0:Lax/bd/j6;

.field public t0:Z

.field public final u0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/d1;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance p1, Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/q6;->u0:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    new-instance p1, Lj$/util/concurrent/ConcurrentHashMap;

    .line 12
    #@c
    .line 13
    invoke-direct {p1}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object p1, p0, Lax/bd/q6;->o0:Lj$/util/concurrent/ConcurrentHashMap;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public final l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method

.method public final m(Lax/bd/j6;ZJ)V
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
    iget-object v1, v0, Lax/bd/d3;->w0:Lax/bd/v0;

    .line 6
    #@6
    .line 7
    invoke-static {v1}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v2, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 11
    #@b
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    #@e
    .line 15
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 16
    .line 17
    #@11
    .line 18
    move-result-wide v2

    #@12
    .line 19
    invoke-virtual {v1, v2, v3}, Lax/bd/v0;->l(J)V

    .line 20
    .line 21
    #@15
    .line 22
    const/4 v1, 0x0

    #@16
    .line 23
    if-eqz p1, :cond_0

    .line 24
    #@18
    .line 25
    iget-boolean v2, p1, Lax/bd/j6;->d:Z

    .line 26
    #@1a
    .line 27
    if-eqz v2, :cond_0

    .line 28
    #@1c
    .line 29
    const/4 v2, 0x1

    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_0
    const/4 v2, 0x0

    #@1f
    .line 32
    :goto_0
    iget-object v0, v0, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 33
    #@21
    .line 34
    invoke-static {v0}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 35
    .line 36
    #@24
    .line 37
    iget-object v0, v0, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 38
    #@26
    .line 39
    invoke-virtual {v0, p3, p4, v2, p2}, Lax/bd/v7;->a(JZZ)Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result p2

    #@2a
    .line 43
    if-eqz p2, :cond_1

    .line 44
    #@2c
    .line 45
    if-eqz p1, :cond_1

    .line 46
    #@2e
    .line 47
    iput-boolean v1, p1, Lax/bd/j6;->d:Z

    .line 48
    #@30
    .line 49
    :cond_1
    return-void
.end method

.method public final n(Lax/xc/t1;)Lax/bd/j6;
    .locals 6

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p1, Lax/xc/t1;->q:I

    .line 5
    #@5
    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v0

    #@9
    .line 10
    iget-object v1, p0, Lax/bd/q6;->o0:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v2

    #@f
    .line 16
    check-cast v2, Lax/bd/j6;

    .line 17
    #@11
    .line 18
    if-nez v2, :cond_0

    .line 19
    #@13
    .line 20
    iget-object p1, p1, Lax/xc/t1;->X:Ljava/lang/String;

    .line 21
    #@15
    .line 22
    invoke-virtual {p0, p1}, Lax/bd/q6;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1

    #@19
    .line 26
    iget-object v2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    check-cast v2, Lax/bd/d3;

    .line 29
    #@1d
    .line 30
    new-instance v3, Lax/bd/j6;

    .line 31
    #@1f
    .line 32
    iget-object v2, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 33
    #@21
    .line 34
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 35
    .line 36
    #@24
    .line 37
    invoke-virtual {v2}, Lax/bd/j9;->g0()J

    .line 38
    .line 39
    #@27
    .line 40
    move-result-wide v4

    #@28
    .line 41
    const/4 v2, 0x0

    #@29
    .line 42
    invoke-direct {v3, v4, v5, v2, p1}, Lax/bd/j6;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {v1, v0, v3}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    #@2f
    .line 48
    move-object v2, v3

    #@30
    .line 49
    :cond_0
    iget-object p1, p0, Lax/bd/q6;->r0:Lax/bd/j6;

    .line 50
    #@32
    .line 51
    if-eqz p1, :cond_1

    .line 52
    #@34
    .line 53
    iget-object p1, p0, Lax/bd/q6;->r0:Lax/bd/j6;

    .line 54
    #@36
    .line 55
    return-object p1

    #@37
    .line 56
    :cond_1
    return-object v2
.end method

.method public final o(Z)Lax/bd/j6;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/d1;->j()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Lax/bd/x0;->i()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 8
    #@8
    .line 9
    if-nez p1, :cond_0

    .line 10
    #@a
    .line 11
    return-object v0

    #@b
    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    #@d
    .line 14
    return-object v0

    #@e
    .line 15
    :cond_1
    iget-object p1, p0, Lax/bd/q6;->s0:Lax/bd/j6;

    .line 16
    #@10
    .line 17
    return-object p1
.end method

.method public final p(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const-string p1, "Activity"

    .line 4
    #@4
    .line 5
    return-object p1

    #@5
    .line 6
    :cond_0
    const-string v0, "\\."

    .line 7
    #@7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    array-length v0, p1

    #@c
    .line 13
    if-lez v0, :cond_1

    .line 14
    #@e
    .line 15
    add-int/lit8 v0, v0, -0x1

    .line 16
    #@10
    .line 17
    aget-object p1, p1, v0

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_1
    const-string p1, ""

    .line 21
    #@15
    .line 22
    :goto_0
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v0, Lax/bd/d3;

    .line 25
    #@19
    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v1

    #@1d
    .line 30
    iget-object v2, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    #@22
    .line 35
    const/16 v2, 0x1f4

    .line 36
    #@24
    .line 37
    if-le v1, v2, :cond_2

    .line 38
    #@26
    .line 39
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 40
    #@28
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    #@2b
    .line 44
    const/4 v0, 0x0

    #@2c
    .line 45
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p1

    #@30
    .line 49
    :cond_2
    return-object p1
.end method

.method public final q(Lax/xc/t1;Landroid/os/Bundle;)V
    .locals 5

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
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/l;->w()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-nez v0, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    if-eqz p2, :cond_1

    .line 15
    #@f
    .line 16
    const-string v0, "com.google.app_measurement.screen_service"

    .line 17
    #@11
    .line 18
    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p2

    #@15
    .line 22
    if-eqz p2, :cond_1

    .line 23
    #@17
    .line 24
    new-instance v0, Lax/bd/j6;

    .line 25
    #@19
    .line 26
    const-string v1, "name"

    .line 27
    #@1b
    .line 28
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v1

    #@1f
    .line 32
    const-string v2, "referrer_name"

    .line 33
    #@21
    .line 34
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v2

    #@25
    .line 38
    const-string v3, "id"

    .line 39
    #@27
    .line 40
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-wide v3

    #@2b
    .line 44
    invoke-direct {v0, v3, v4, v1, v2}, Lax/bd/j6;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    #@2e
    .line 47
    iget p1, p1, Lax/xc/t1;->q:I

    .line 48
    #@30
    .line 49
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object p1

    #@34
    .line 53
    iget-object p2, p0, Lax/bd/q6;->o0:Lj$/util/concurrent/ConcurrentHashMap;

    .line 54
    #@36
    .line 55
    invoke-virtual {p2, p1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    #@39
    .line 58
    :cond_1
    :goto_0
    return-void
.end method

.method public final r(Ljava/lang/String;Lax/bd/j6;Z)V
    .locals 12

    #@0
    .line 1
    iget-object v2, p0, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 2
    #@2
    .line 3
    if-nez v2, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/q6;->Z:Lax/bd/j6;

    .line 6
    #@6
    .line 7
    :goto_0
    move-object v3, v2

    #@7
    .line 8
    goto :goto_1

    #@8
    .line 9
    :cond_0
    iget-object v2, p0, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :goto_1
    iget-object v2, p2, Lax/bd/j6;->b:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    if-nez v2, :cond_2

    .line 15
    #@f
    .line 16
    if-eqz p1, :cond_1

    .line 17
    #@11
    .line 18
    invoke-virtual/range {p0 .. p1}, Lax/bd/q6;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v2

    #@15
    .line 22
    :goto_2
    move-object v8, v2

    #@16
    .line 23
    goto :goto_3

    #@17
    .line 24
    :cond_1
    const/4 v2, 0x0

    #@18
    .line 25
    goto :goto_2

    #@19
    .line 26
    :goto_3
    new-instance v4, Lax/bd/j6;

    .line 27
    #@1b
    .line 28
    iget-object v5, p2, Lax/bd/j6;->a:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    iget-wide v6, p2, Lax/bd/j6;->c:J

    .line 31
    #@1f
    .line 32
    iget-boolean v11, p2, Lax/bd/j6;->e:Z

    .line 33
    #@21
    .line 34
    iget-wide v9, p2, Lax/bd/j6;->f:J

    .line 35
    #@23
    .line 36
    invoke-direct/range {v4 .. v11}, Lax/bd/j6;-><init>(Ljava/lang/String;JLjava/lang/String;JZ)V

    .line 37
    .line 38
    #@26
    .line 39
    move-object v2, v4

    #@27
    .line 40
    goto :goto_4

    #@28
    .line 41
    :cond_2
    move-object v2, p2

    #@29
    .line 42
    :goto_4
    iget-object v0, p0, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 43
    #@2b
    .line 44
    iput-object v0, p0, Lax/bd/q6;->Z:Lax/bd/j6;

    .line 45
    #@2d
    .line 46
    iput-object v2, p0, Lax/bd/q6;->Y:Lax/bd/j6;

    .line 47
    #@2f
    .line 48
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 49
    #@31
    .line 50
    check-cast v0, Lax/bd/d3;

    .line 51
    #@33
    .line 52
    iget-object v4, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 53
    #@35
    .line 54
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    #@38
    .line 57
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-wide v4

    #@3c
    .line 61
    iget-object v7, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 62
    #@3e
    .line 63
    invoke-static {v7}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 64
    .line 65
    #@41
    .line 66
    new-instance v0, Lax/bd/l6;

    .line 67
    #@43
    .line 68
    move-object v1, p0

    #@44
    .line 69
    move v6, p3

    #@45
    .line 70
    invoke-direct/range {v0 .. v6}, Lax/bd/l6;-><init>(Lax/bd/q6;Lax/bd/j6;Lax/bd/j6;JZ)V

    .line 71
    .line 72
    #@48
    .line 73
    invoke-virtual {v7, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 74
    .line 75
    #@4b
    .line 76
    return-void
.end method

.method public final s(Lax/bd/j6;Lax/bd/j6;JZLandroid/os/Bundle;)V
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v2, p2

    .line 6
    #@6
    .line 7
    move-wide/from16 v3, p3

    .line 8
    #@8
    .line 9
    move-object/from16 v5, p6

    .line 10
    #@a
    .line 11
    iget-boolean v6, v1, Lax/bd/j6;->e:Z

    .line 12
    #@c
    .line 13
    iget-object v7, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v7, Lax/bd/d3;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 18
    .line 19
    #@13
    .line 20
    const/4 v8, 0x0

    #@14
    .line 21
    const/4 v9, 0x1

    #@15
    .line 22
    if-eqz v2, :cond_0

    .line 23
    #@17
    .line 24
    iget-wide v10, v1, Lax/bd/j6;->c:J

    .line 25
    #@19
    .line 26
    iget-wide v12, v2, Lax/bd/j6;->c:J

    .line 27
    #@1b
    .line 28
    cmp-long v14, v12, v10

    .line 29
    #@1d
    .line 30
    if-nez v14, :cond_0

    .line 31
    #@1f
    .line 32
    iget-object v10, v2, Lax/bd/j6;->b:Ljava/lang/String;

    .line 33
    #@21
    .line 34
    iget-object v11, v1, Lax/bd/j6;->b:Ljava/lang/String;

    .line 35
    #@23
    .line 36
    invoke-static {v10, v11}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    #@26
    .line 39
    move-result v10

    #@27
    .line 40
    if-eqz v10, :cond_0

    .line 41
    #@29
    .line 42
    iget-object v10, v2, Lax/bd/j6;->a:Ljava/lang/String;

    .line 43
    #@2b
    .line 44
    iget-object v11, v1, Lax/bd/j6;->a:Ljava/lang/String;

    .line 45
    #@2d
    .line 46
    invoke-static {v10, v11}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    #@30
    .line 49
    move-result v10

    #@31
    .line 50
    if-nez v10, :cond_1

    .line 51
    #@33
    .line 52
    :cond_0
    const/4 v10, 0x1

    #@34
    .line 53
    goto :goto_0

    #@35
    .line 54
    :cond_1
    const/4 v10, 0x0

    #@36
    .line 55
    :goto_0
    if-eqz p5, :cond_2

    .line 56
    #@38
    .line 57
    iget-object v11, v0, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 58
    #@3a
    .line 59
    if-eqz v11, :cond_2

    .line 60
    #@3c
    .line 61
    const/4 v8, 0x1

    #@3d
    .line 62
    :cond_2
    if-eqz v10, :cond_c

    .line 63
    #@3f
    .line 64
    if-eqz v5, :cond_3

    .line 65
    #@41
    .line 66
    new-instance v10, Landroid/os/Bundle;

    .line 67
    #@43
    .line 68
    invoke-direct {v10, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 69
    .line 70
    #@46
    .line 71
    :goto_1
    move-object v14, v10

    #@47
    .line 72
    goto :goto_2

    #@48
    .line 73
    :cond_3
    new-instance v10, Landroid/os/Bundle;

    .line 74
    #@4a
    .line 75
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 76
    .line 77
    #@4d
    .line 78
    goto :goto_1

    #@4e
    .line 79
    :goto_2
    invoke-static {v1, v14, v9}, Lax/bd/j9;->b0(Lax/bd/j6;Landroid/os/Bundle;Z)V

    .line 80
    .line 81
    #@51
    .line 82
    if-eqz v2, :cond_6

    .line 83
    #@53
    .line 84
    iget-object v5, v2, Lax/bd/j6;->a:Ljava/lang/String;

    .line 85
    #@55
    .line 86
    if-eqz v5, :cond_4

    .line 87
    #@57
    .line 88
    const-string v10, "_pn"

    .line 89
    #@59
    .line 90
    invoke-virtual {v14, v10, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    #@5c
    .line 93
    :cond_4
    iget-object v5, v2, Lax/bd/j6;->b:Ljava/lang/String;

    .line 94
    #@5e
    .line 95
    if-eqz v5, :cond_5

    .line 96
    #@60
    .line 97
    const-string v10, "_pc"

    .line 98
    #@62
    .line 99
    invoke-virtual {v14, v10, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    #@65
    .line 102
    :cond_5
    iget-wide v10, v2, Lax/bd/j6;->c:J

    .line 103
    #@67
    .line 104
    const-string v2, "_pi"

    .line 105
    #@69
    .line 106
    invoke-virtual {v14, v2, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 107
    .line 108
    #@6c
    .line 109
    :cond_6
    const-wide/16 v10, 0x0

    .line 110
    #@6e
    .line 111
    if-eqz v8, :cond_7

    .line 112
    #@70
    .line 113
    iget-object v2, v7, Lax/bd/d3;->q0:Lax/bd/x7;

    .line 114
    #@72
    .line 115
    invoke-static {v2}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 116
    .line 117
    #@75
    .line 118
    iget-object v2, v2, Lax/bd/x7;->o0:Lax/bd/v7;

    .line 119
    #@77
    .line 120
    iget-wide v12, v2, Lax/bd/v7;->b:J

    .line 121
    #@79
    .line 122
    sub-long v12, v3, v12

    .line 123
    #@7b
    .line 124
    iput-wide v3, v2, Lax/bd/v7;->b:J

    .line 125
    #@7d
    .line 126
    cmp-long v2, v12, v10

    .line 127
    #@7f
    .line 128
    if-lez v2, :cond_7

    .line 129
    #@81
    .line 130
    iget-object v2, v7, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 131
    #@83
    .line 132
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 133
    .line 134
    #@86
    .line 135
    invoke-virtual {v2, v14, v12, v13}, Lax/bd/j9;->R(Landroid/os/Bundle;J)V

    .line 136
    .line 137
    #@89
    .line 138
    :cond_7
    iget-object v2, v7, Lax/bd/d3;->Z:Lax/bd/l;

    .line 139
    #@8b
    .line 140
    invoke-virtual {v2}, Lax/bd/l;->w()Z

    .line 141
    .line 142
    #@8e
    .line 143
    move-result v2

    #@8f
    .line 144
    if-nez v2, :cond_8

    .line 145
    #@91
    .line 146
    const-string v2, "_mst"

    .line 147
    #@93
    .line 148
    const-wide/16 v12, 0x1

    .line 149
    #@95
    .line 150
    invoke-virtual {v14, v2, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 151
    .line 152
    #@98
    .line 153
    :cond_8
    if-eq v9, v6, :cond_9

    .line 154
    #@9a
    .line 155
    const-string v2, "auto"

    .line 156
    #@9c
    .line 157
    :goto_3
    move-object v15, v2

    #@9d
    .line 158
    goto :goto_4

    #@9e
    .line 159
    :cond_9
    const-string v2, "app"

    .line 160
    #@a0
    .line 161
    goto :goto_3

    #@a1
    .line 162
    :goto_4
    iget-object v2, v7, Lax/bd/d3;->t0:Lax/nc/c;

    .line 163
    #@a3
    .line 164
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    #@a6
    .line 167
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 168
    .line 169
    #@a9
    .line 170
    move-result-wide v12

    #@aa
    .line 171
    if-eqz v6, :cond_b

    .line 172
    #@ac
    .line 173
    move-wide/from16 p5, v10

    .line 174
    #@ae
    .line 175
    iget-wide v10, v1, Lax/bd/j6;->f:J

    .line 176
    #@b0
    .line 177
    cmp-long v2, v10, p5

    .line 178
    #@b2
    .line 179
    if-nez v2, :cond_a

    .line 180
    #@b4
    .line 181
    goto :goto_5

    #@b5
    .line 182
    :cond_a
    move-wide v12, v10

    #@b6
    .line 183
    :cond_b
    :goto_5
    iget-object v11, v7, Lax/bd/d3;->v0:Lax/bd/z5;

    .line 184
    #@b8
    .line 185
    invoke-static {v11}, Lax/bd/d3;->l(Lax/bd/d1;)V

    .line 186
    .line 187
    #@bb
    .line 188
    const-string v16, "_vs"

    .line 189
    #@bd
    .line 190
    invoke-virtual/range {v11 .. v16}, Lax/bd/z5;->q(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 191
    .line 192
    #@c0
    .line 193
    :cond_c
    if-eqz v8, :cond_d

    .line 194
    #@c2
    .line 195
    iget-object v2, v0, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 196
    #@c4
    .line 197
    invoke-virtual {v0, v2, v9, v3, v4}, Lax/bd/q6;->m(Lax/bd/j6;ZJ)V

    .line 198
    .line 199
    #@c7
    .line 200
    :cond_d
    iput-object v1, v0, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 201
    #@c9
    .line 202
    if-eqz v6, :cond_e

    .line 203
    #@cb
    .line 204
    iput-object v1, v0, Lax/bd/q6;->s0:Lax/bd/j6;

    .line 205
    #@cd
    .line 206
    :cond_e
    invoke-virtual {v7}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v2

    #@d1
    .line 210
    invoke-virtual {v2}, Lax/bd/x0;->i()V

    .line 211
    .line 212
    #@d4
    .line 213
    invoke-virtual {v2}, Lax/bd/d1;->j()V

    .line 214
    .line 215
    #@d7
    .line 216
    new-instance v3, Lax/bd/r5;

    .line 217
    #@d9
    .line 218
    invoke-direct {v3, v2, v1}, Lax/bd/r5;-><init>(Lax/bd/k7;Lax/bd/j6;)V

    .line 219
    .line 220
    #@dc
    .line 221
    invoke-virtual {v2, v3}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 222
    .line 223
    #@df
    .line 224
    return-void
.end method
