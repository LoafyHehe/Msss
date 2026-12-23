# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 4 methods • 0 annotations • max 7 registers

.class public final Lax/bd/x2;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final X:Z

.field public final Y:Ljava/lang/String;

.field public final synthetic Z:Lax/bd/z2;

.field public final q:J


# direct methods
.method public constructor <init>(Lax/bd/z2;Ljava/lang/Runnable;ZLjava/lang/String;)V
    .locals 2

    #@0
    .line 46
    iput-object p1, p0, Lax/bd/x2;->Z:Lax/bd/z2;

    #@2
    const/4 v0, 0x0

    #@3
    .line 47
    invoke-direct {p0, p2, v0}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/lang/Runnable;Ljava/lang/Object;)V

    #@6
    .line 48
    sget-object p2, Lax/bd/z2;->t0:Ljava/util/concurrent/atomic/AtomicLong;

    #@8
    .line 49
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    #@b
    move-result-wide v0

    #@c
    iput-wide v0, p0, Lax/bd/x2;->q:J

    #@e
    iput-object p4, p0, Lax/bd/x2;->Y:Ljava/lang/String;

    #@10
    iput-boolean p3, p0, Lax/bd/x2;->X:Z

    #@12
    const-wide p2, 0x7fffffffffffffffL

    #@17
    cmp-long p4, v0, p2

    #@19
    if-nez p4, :cond_0

    #@1b
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    #@1d
    check-cast p1, Lax/bd/d3;

    #@1f
    .line 50
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    #@21
    .line 51
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@24
    .line 52
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    #@26
    .line 53
    const-string p2, "Tasks index overflow"

    #@28
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    #@2b
    :cond_0
    return-void
.end method

.method public constructor <init>(Lax/bd/z2;Ljava/util/concurrent/Callable;Z)V
    .locals 3

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/x2;->Z:Lax/bd/z2;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object p2, Lax/bd/z2;->t0:Ljava/util/concurrent/atomic/AtomicLong;

    .line 7
    #@7
    .line 8
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 9
    .line 10
    #@a
    .line 11
    move-result-wide v0

    #@b
    .line 12
    iput-wide v0, p0, Lax/bd/x2;->q:J

    .line 13
    #@d
    .line 14
    const-string p2, "Task exception on worker thread"

    .line 15
    #@f
    .line 16
    iput-object p2, p0, Lax/bd/x2;->Y:Ljava/lang/String;

    .line 17
    #@11
    .line 18
    iput-boolean p3, p0, Lax/bd/x2;->X:Z

    .line 19
    #@13
    .line 20
    const-wide p2, 0x7fffffffffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    #@18
    .line 25
    cmp-long v2, v0, p2

    .line 26
    #@1a
    .line 27
    if-nez v2, :cond_0

    .line 28
    #@1c
    .line 29
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 30
    #@1e
    .line 31
    check-cast p1, Lax/bd/d3;

    .line 32
    #@20
    .line 33
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 34
    #@22
    .line 35
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 39
    #@27
    .line 40
    const-string p2, "Tasks index overflow"

    .line 41
    #@29
    .line 42
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    :cond_0
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 4

    #@0
    .line 1
    check-cast p1, Lax/bd/x2;

    .line 2
    #@2
    .line 3
    iget-boolean v0, p1, Lax/bd/x2;->X:Z

    .line 4
    #@4
    .line 5
    iget-boolean v1, p0, Lax/bd/x2;->X:Z

    .line 6
    #@6
    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    #@8
    .line 9
    if-nez v1, :cond_1

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    iget-wide v0, p1, Lax/bd/x2;->q:J

    .line 13
    #@d
    .line 14
    iget-wide v2, p0, Lax/bd/x2;->q:J

    .line 15
    #@f
    .line 16
    cmp-long p1, v2, v0

    .line 17
    #@11
    .line 18
    if-gez p1, :cond_2

    .line 19
    #@13
    .line 20
    :cond_1
    const/4 p1, -0x1

    #@14
    .line 21
    return p1

    #@15
    .line 22
    :cond_2
    if-lez p1, :cond_3

    .line 23
    #@17
    .line 24
    :goto_0
    const/4 p1, 0x1

    #@18
    .line 25
    return p1

    #@19
    .line 26
    :cond_3
    iget-object p1, p0, Lax/bd/x2;->Z:Lax/bd/z2;

    .line 27
    #@1b
    .line 28
    iget-object p1, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    check-cast p1, Lax/bd/d3;

    .line 31
    #@1f
    .line 32
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 33
    #@21
    .line 34
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 35
    .line 36
    #@24
    .line 37
    iget-object p1, p1, Lax/bd/w1;->p0:Lax/bd/u1;

    .line 38
    #@26
    .line 39
    const-string v0, "Two tasks share the same index. index"

    .line 40
    #@28
    .line 41
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v1

    #@2c
    .line 45
    invoke-virtual {p1, v1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    #@2f
    .line 48
    const/4 p1, 0x0

    #@30
    .line 49
    return p1
.end method

.method public final setException(Ljava/lang/Throwable;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/x2;->Z:Lax/bd/z2;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 10
    .line 11
    #@b
    .line 12
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 13
    #@d
    .line 14
    iget-object v1, p0, Lax/bd/x2;->Y:Ljava/lang/String;

    .line 15
    #@f
    .line 16
    invoke-virtual {v0, p1, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-super {p0, p1}, Ljava/util/concurrent/FutureTask;->setException(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    #@15
    .line 22
    return-void
.end method
