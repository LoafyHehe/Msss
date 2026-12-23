# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 7 methods • 0 annotations • max 6 registers

.class public Lax/ab/b;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field private q:Lax/ab/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    #@0
    .line 8
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    #@3
    return-void
.end method

.method public constructor <init>(Lax/ab/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0, p1}, Lax/ab/b;->a(Lax/ab/a;)V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method


# virtual methods
.method public declared-synchronized a(Lax/ab/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    if-eqz p1, :cond_1

    .line 3
    #@3
    .line 4
    :try_start_0
    iget-object v0, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 5
    #@5
    .line 6
    if-nez v0, :cond_0

    .line 7
    #@7
    .line 8
    iget-boolean v0, p1, Lax/ab/a;->Y:Z

    .line 9
    #@9
    .line 10
    if-nez v0, :cond_0

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 13
    #@d
    .line 14
    const/4 v0, -0x1

    #@e
    .line 15
    iput v0, p1, Lax/ab/a;->p0:I

    .line 16
    #@10
    .line 17
    const/4 v0, 0x0

    #@11
    .line 18
    iput v0, p1, Lax/ab/a;->q0:I

    .line 19
    #@13
    .line 20
    const/4 v0, 0x1

    #@14
    .line 21
    iput-boolean v0, p1, Lax/ab/a;->Y:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    #@16
    .line 23
    monitor-exit p0

    #@17
    .line 24
    return-void

    #@18
    .line 25
    :catchall_0
    move-exception p1

    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :cond_0
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 28
    #@1c
    .line 29
    const-string v0, "Already connected"

    .line 30
    #@1e
    .line 31
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    #@21
    .line 34
    throw p1

    #@22
    .line 35
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    .line 36
    #@24
    .line 37
    invoke-direct {p1}, Ljava/lang/NullPointerException;-><init>()V

    .line 38
    .line 39
    #@27
    .line 40
    throw p1

    #@28
    .line 41
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@29
    .line 42
    throw p1
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/ab/a;->r()V

    .line 6
    .line 7
    #@7
    .line 8
    :cond_0
    return-void
.end method

.method public declared-synchronized flush()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    :try_start_0
    iget-object v0, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 3
    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    #@6
    .line 7
    :try_start_1
    iget-object v1, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 10
    .line 11
    #@b
    .line 12
    monitor-exit v0

    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :catchall_0
    move-exception v1

    #@e
    .line 15
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@f
    .line 16
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    #@10
    .line 17
    :catchall_1
    move-exception v0

    #@11
    .line 18
    goto :goto_1

    #@12
    .line 19
    :cond_0
    :goto_0
    monitor-exit p0

    #@13
    .line 20
    return-void

    #@14
    .line 21
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    #@15
    .line 22
    throw v0
.end method

.method public write(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 41
    iget-object v0, p0, Lax/ab/b;->q:Lax/ab/a;

    #@2
    if-eqz v0, :cond_0

    #@4
    .line 42
    invoke-virtual {v0, p1}, Lax/ab/a;->f(I)V

    #@7
    return-void

    #@8
    .line 43
    :cond_0
    const-string p1, "Pipe not connected"

    #@a
    invoke-static {p1}, Lax/y0/e;->g(Ljava/lang/String;)V

    #@d
    return-void
.end method

.method public write([BII)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    #@7
    .line 8
    if-ltz p2, :cond_1

    .line 9
    #@9
    .line 10
    array-length v0, p1

    #@a
    .line 11
    if-gt p2, v0, :cond_1

    .line 12
    #@c
    .line 13
    if-ltz p3, :cond_1

    .line 14
    #@e
    .line 15
    add-int v0, p2, p3

    .line 16
    #@10
    .line 17
    array-length v1, p1

    #@11
    .line 18
    if-gt v0, v1, :cond_1

    .line 19
    #@13
    .line 20
    if-ltz v0, :cond_1

    .line 21
    #@15
    .line 22
    if-nez p3, :cond_0

    .line 23
    #@17
    .line 24
    return-void

    #@18
    .line 25
    :cond_0
    iget-object v0, p0, Lax/ab/b;->q:Lax/ab/a;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v0, p1, p2, p3}, Lax/ab/a;->n([BII)V

    .line 28
    .line 29
    #@1d
    .line 30
    return-void

    #@1e
    .line 31
    :cond_1
    invoke-static {}, Lax/c1/b;->e()V

    .line 32
    .line 33
    #@21
    .line 34
    return-void

    #@22
    .line 35
    :cond_2
    const-string p1, "Pipe not connected"

    .line 36
    #@24
    .line 37
    invoke-static {p1}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method
