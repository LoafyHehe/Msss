# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 17 methods • 0 annotations • max 12 registers

.class public Lax/ab/a;
.super Ljava/io/InputStream;
.source "SourceFile"

# interfaces
.implements Lj$/io/InputStreamRetargetInterface;


# instance fields
.field volatile X:Z

.field Y:Z

.field Z:Ljava/lang/Thread;

.field n0:Ljava/lang/Thread;

.field protected o0:[B

.field protected p0:I

.field q:Z

.field protected q0:I


# direct methods
.method public constructor <init>()V
    .locals 2

    #@0
    .line 24
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    #@3
    const/4 v0, 0x0

    #@4
    .line 25
    iput-boolean v0, p0, Lax/ab/a;->q:Z

    #@6
    .line 26
    iput-boolean v0, p0, Lax/ab/a;->X:Z

    #@8
    .line 27
    iput-boolean v0, p0, Lax/ab/a;->Y:Z

    #@a
    const/4 v1, -0x1

    #@b
    .line 28
    iput v1, p0, Lax/ab/a;->p0:I

    #@d
    .line 29
    iput v0, p0, Lax/ab/a;->q0:I

    #@f
    const/16 v0, 0x400

    #@11
    .line 30
    invoke-direct {p0, v0}, Lax/ab/a;->d(I)V

    #@14
    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    #@0
    .line 31
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    #@3
    const/4 v0, 0x0

    #@4
    .line 32
    iput-boolean v0, p0, Lax/ab/a;->q:Z

    #@6
    .line 33
    iput-boolean v0, p0, Lax/ab/a;->X:Z

    #@8
    .line 34
    iput-boolean v0, p0, Lax/ab/a;->Y:Z

    #@a
    const/4 v1, -0x1

    #@b
    .line 35
    iput v1, p0, Lax/ab/a;->p0:I

    #@d
    .line 36
    iput v0, p0, Lax/ab/a;->q0:I

    #@f
    .line 37
    invoke-direct {p0, p1}, Lax/ab/a;->d(I)V

    #@12
    return-void
.end method

.method public constructor <init>(Lax/ab/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    const/16 v0, 0x400

    #@2
    .line 23
    invoke-direct {p0, p1, v0}, Lax/ab/a;-><init>(Lax/ab/b;I)V

    #@5
    return-void
.end method

.method public constructor <init>(Lax/ab/b;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    iput-boolean v0, p0, Lax/ab/a;->q:Z

    .line 6
    #@6
    .line 7
    iput-boolean v0, p0, Lax/ab/a;->X:Z

    .line 8
    #@8
    .line 9
    iput-boolean v0, p0, Lax/ab/a;->Y:Z

    .line 10
    #@a
    .line 11
    const/4 v1, -0x1

    #@b
    .line 12
    iput v1, p0, Lax/ab/a;->p0:I

    .line 13
    #@d
    .line 14
    iput v0, p0, Lax/ab/a;->q0:I

    .line 15
    #@f
    .line 16
    invoke-direct {p0, p2}, Lax/ab/a;->d(I)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {p0, p1}, Lax/ab/a;->c(Lax/ab/b;)V

    .line 20
    .line 21
    #@15
    .line 22
    return-void
.end method

.method private a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    :goto_0
    iget v0, p0, Lax/ab/a;->p0:I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/ab/a;->q0:I

    .line 4
    #@4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    invoke-direct {p0}, Lax/ab/a;->b()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 11
    .line 12
    #@c
    .line 13
    const-wide/16 v0, 0x3e8

    .line 14
    #@e
    .line 15
    :try_start_0
    invoke-virtual {p0, v0, v1}, Ljava/lang/Object;->wait(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :catch_0
    invoke-static {}, Lax/ab/a;->v()V

    .line 20
    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_0
    return-void
.end method

.method private b()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-boolean v0, p0, Lax/ab/a;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    #@4
    .line 5
    iget-boolean v0, p0, Lax/ab/a;->q:Z

    .line 6
    #@6
    .line 7
    if-nez v0, :cond_2

    .line 8
    #@8
    .line 9
    iget-boolean v0, p0, Lax/ab/a;->X:Z

    .line 10
    #@a
    .line 11
    if-nez v0, :cond_2

    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/ab/a;->Z:Ljava/lang/Thread;

    .line 14
    #@e
    .line 15
    if-eqz v0, :cond_1

    .line 16
    #@10
    .line 17
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v0

    #@14
    .line 21
    if-eqz v0, :cond_0

    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    const-string v0, "Read end dead"

    .line 25
    #@19
    .line 26
    invoke-static {v0}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 27
    .line 28
    #@1c
    .line 29
    :cond_1
    :goto_0
    return-void

    #@1d
    .line 30
    :cond_2
    const-string v0, "Pipe closed"

    .line 31
    #@1f
    .line 32
    invoke-static {v0}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 33
    .line 34
    #@22
    .line 35
    return-void

    #@23
    .line 36
    :cond_3
    const-string v0, "Pipe not connected"

    .line 37
    #@25
    .line 38
    invoke-static {v0}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method

.method private d(I)V
    .locals 0

    #@0
    .line 1
    if-lez p1, :cond_0

    .line 2
    #@2
    .line 3
    new-array p1, p1, [B

    .line 4
    #@4
    .line 5
    iput-object p1, p0, Lax/ab/a;->o0:[B

    .line 6
    #@6
    .line 7
    return-void

    #@7
    .line 8
    :cond_0
    const-string p1, "Pipe Size <= 0"

    .line 9
    #@9
    .line 10
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method

.method public static v()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/InterruptedIOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 6
    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 9
    #@9
    .line 10
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    throw v0
.end method


# virtual methods
.method public declared-synchronized available()I
    .locals 3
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
    iget v0, p0, Lax/ab/a;->p0:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    #@3
    .line 4
    if-gez v0, :cond_0

    .line 5
    #@5
    .line 6
    monitor-exit p0

    #@6
    .line 7
    const/4 v0, 0x0

    #@7
    .line 8
    return v0

    #@8
    .line 9
    :cond_0
    :try_start_1
    iget v1, p0, Lax/ab/a;->q0:I

    .line 10
    #@a
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    #@c
    .line 13
    iget-object v0, p0, Lax/ab/a;->o0:[B

    .line 14
    #@e
    .line 15
    array-length v0, v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@f
    .line 16
    monitor-exit p0

    #@10
    .line 17
    return v0

    #@11
    .line 18
    :catchall_0
    move-exception v0

    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_1
    if-le v0, v1, :cond_2

    .line 21
    #@15
    .line 22
    sub-int/2addr v0, v1

    #@16
    .line 23
    monitor-exit p0

    #@17
    .line 24
    return v0

    #@18
    .line 25
    :cond_2
    :try_start_2
    iget-object v2, p0, Lax/ab/a;->o0:[B

    .line 26
    #@1a
    .line 27
    array-length v2, v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@1b
    .line 28
    add-int/2addr v0, v2

    #@1c
    .line 29
    sub-int/2addr v0, v1

    #@1d
    .line 30
    monitor-exit p0

    #@1e
    .line 31
    return v0

    #@1f
    .line 32
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@20
    .line 33
    throw v0
.end method

.method public c(Lax/ab/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1, p0}, Lax/ab/b;->a(Lax/ab/a;)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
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
    const/4 v0, 0x1

    #@1
    .line 2
    iput-boolean v0, p0, Lax/ab/a;->X:Z

    .line 3
    #@3
    .line 4
    monitor-enter p0

    #@4
    .line 5
    const/4 v0, -0x1

    #@5
    .line 6
    :try_start_0
    iput v0, p0, Lax/ab/a;->p0:I

    .line 7
    #@7
    .line 8
    monitor-exit p0

    #@8
    .line 9
    return-void

    #@9
    .line 10
    :catchall_0
    move-exception v0

    #@a
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@b
    .line 12
    throw v0
.end method

.method public declared-synchronized f(I)V
    .locals 4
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
    invoke-direct {p0}, Lax/ab/a;->b()V

    .line 3
    .line 4
    #@4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    iput-object v0, p0, Lax/ab/a;->n0:Ljava/lang/Thread;

    .line 10
    #@a
    .line 11
    iget v0, p0, Lax/ab/a;->p0:I

    .line 12
    #@c
    .line 13
    iget v1, p0, Lax/ab/a;->q0:I

    .line 14
    #@e
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    #@10
    .line 17
    invoke-direct {p0}, Lax/ab/a;->a()V

    .line 18
    .line 19
    #@13
    .line 20
    goto :goto_0

    #@14
    .line 21
    :catchall_0
    move-exception p1

    #@15
    .line 22
    goto :goto_1

    #@16
    .line 23
    :cond_0
    :goto_0
    iget v0, p0, Lax/ab/a;->p0:I

    .line 24
    #@18
    .line 25
    const/4 v1, 0x0

    #@19
    .line 26
    if-gez v0, :cond_1

    .line 27
    #@1b
    .line 28
    iput v1, p0, Lax/ab/a;->p0:I

    .line 29
    #@1d
    .line 30
    iput v1, p0, Lax/ab/a;->q0:I

    .line 31
    #@1f
    .line 32
    const/4 v0, 0x0

    #@20
    .line 33
    :cond_1
    iget-object v2, p0, Lax/ab/a;->o0:[B

    .line 34
    #@22
    .line 35
    add-int/lit8 v3, v0, 0x1

    .line 36
    #@24
    .line 37
    iput v3, p0, Lax/ab/a;->p0:I

    .line 38
    #@26
    .line 39
    and-int/lit16 p1, p1, 0xff

    .line 40
    #@28
    .line 41
    int-to-byte p1, p1

    #@29
    .line 42
    aput-byte p1, v2, v0

    .line 43
    #@2b
    .line 44
    array-length p1, v2

    #@2c
    .line 45
    if-lt v3, p1, :cond_2

    .line 46
    #@2e
    .line 47
    iput v1, p0, Lax/ab/a;->p0:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    #@30
    .line 49
    :cond_2
    monitor-exit p0

    #@31
    .line 50
    return-void

    #@32
    .line 51
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@33
    .line 52
    throw p1
.end method

.method public declared-synchronized n([BII)V
    .locals 4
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
    invoke-direct {p0}, Lax/ab/a;->b()V

    .line 3
    .line 4
    #@4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    iput-object v0, p0, Lax/ab/a;->n0:Ljava/lang/Thread;

    .line 10
    #@a
    .line 11
    :cond_0
    :goto_0
    if-lez p3, :cond_6

    .line 12
    #@c
    .line 13
    iget v0, p0, Lax/ab/a;->p0:I

    .line 14
    #@e
    .line 15
    iget v1, p0, Lax/ab/a;->q0:I

    .line 16
    #@10
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    #@12
    .line 19
    invoke-direct {p0}, Lax/ab/a;->a()V

    .line 20
    .line 21
    #@15
    .line 22
    goto :goto_1

    #@16
    .line 23
    :catchall_0
    move-exception p1

    #@17
    .line 24
    goto :goto_3

    #@18
    .line 25
    :cond_1
    :goto_1
    iget v0, p0, Lax/ab/a;->q0:I

    .line 26
    #@1a
    .line 27
    iget v1, p0, Lax/ab/a;->p0:I

    .line 28
    #@1c
    .line 29
    const/4 v2, 0x0

    #@1d
    .line 30
    if-ge v0, v1, :cond_3

    .line 31
    #@1f
    .line 32
    iget-object v0, p0, Lax/ab/a;->o0:[B

    .line 33
    #@21
    .line 34
    array-length v0, v0

    #@22
    .line 35
    :cond_2
    sub-int/2addr v0, v1

    #@23
    .line 36
    goto :goto_2

    #@24
    .line 37
    :cond_3
    if-ge v1, v0, :cond_4

    .line 38
    #@26
    .line 39
    const/4 v3, -0x1

    #@27
    .line 40
    if-ne v1, v3, :cond_2

    .line 41
    #@29
    .line 42
    iput v2, p0, Lax/ab/a;->q0:I

    .line 43
    #@2b
    .line 44
    iput v2, p0, Lax/ab/a;->p0:I

    .line 45
    #@2d
    .line 46
    iget-object v0, p0, Lax/ab/a;->o0:[B

    .line 47
    #@2f
    .line 48
    array-length v0, v0

    #@30
    .line 49
    const/4 v1, 0x0

    #@31
    .line 50
    goto :goto_2

    #@32
    .line 51
    :cond_4
    const/4 v0, 0x0

    #@33
    .line 52
    :goto_2
    if-le v0, p3, :cond_5

    .line 53
    #@35
    .line 54
    move v0, p3

    #@36
    .line 55
    :cond_5
    iget-object v3, p0, Lax/ab/a;->o0:[B

    .line 56
    #@38
    .line 57
    invoke-static {p1, p2, v3, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 58
    .line 59
    #@3b
    .line 60
    sub-int/2addr p3, v0

    #@3c
    .line 61
    add-int/2addr p2, v0

    #@3d
    .line 62
    iget v1, p0, Lax/ab/a;->p0:I

    .line 63
    #@3f
    .line 64
    add-int/2addr v1, v0

    #@40
    .line 65
    iput v1, p0, Lax/ab/a;->p0:I

    .line 66
    #@42
    .line 67
    iget-object v0, p0, Lax/ab/a;->o0:[B

    .line 68
    #@44
    .line 69
    array-length v0, v0

    #@45
    .line 70
    if-lt v1, v0, :cond_0

    .line 71
    #@47
    .line 72
    iput v2, p0, Lax/ab/a;->p0:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    #@49
    .line 74
    goto :goto_0

    #@4a
    .line 75
    :cond_6
    monitor-exit p0

    #@4b
    .line 76
    return-void

    #@4c
    .line 77
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@4d
    .line 78
    throw p1
.end method

.method public declared-synchronized r()V
    .locals 1

    #@0
    .line 1
    monitor-enter p0

    #@1
    .line 2
    const/4 v0, 0x1

    #@2
    .line 3
    :try_start_0
    iput-boolean v0, p0, Lax/ab/a;->q:Z

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    #@7
    .line 8
    monitor-exit p0

    #@8
    .line 9
    return-void

    #@9
    .line 10
    :catchall_0
    move-exception v0

    #@a
    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@b
    .line 12
    throw v0
.end method

.method public declared-synchronized read()I
    .locals 5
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
    iget-boolean v0, p0, Lax/ab/a;->Y:Z

    .line 3
    #@3
    .line 4
    if-eqz v0, :cond_9

    .line 5
    #@5
    .line 6
    iget-boolean v0, p0, Lax/ab/a;->X:Z

    .line 7
    #@7
    .line 8
    if-nez v0, :cond_8

    .line 9
    #@9
    .line 10
    iget-object v0, p0, Lax/ab/a;->n0:Ljava/lang/Thread;

    .line 11
    #@b
    .line 12
    if-eqz v0, :cond_1

    .line 13
    #@d
    .line 14
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    if-nez v0, :cond_1

    .line 19
    #@13
    .line 20
    iget-boolean v0, p0, Lax/ab/a;->q:Z

    .line 21
    #@15
    .line 22
    if-nez v0, :cond_1

    .line 23
    #@17
    .line 24
    iget v0, p0, Lax/ab/a;->p0:I

    .line 25
    #@19
    .line 26
    if-ltz v0, :cond_0

    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 30
    #@1e
    .line 31
    const-string v1, "Write end dead"

    .line 32
    #@20
    .line 33
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    throw v0

    #@24
    .line 37
    :catchall_0
    move-exception v0

    #@25
    .line 38
    goto :goto_3

    #@26
    .line 39
    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    iput-object v0, p0, Lax/ab/a;->Z:Ljava/lang/Thread;

    .line 44
    #@2c
    .line 45
    const/4 v0, 0x2

    #@2d
    .line 46
    :goto_1
    iget v1, p0, Lax/ab/a;->p0:I

    .line 47
    #@2f
    .line 48
    const/4 v2, -0x1

    #@30
    .line 49
    if-gez v1, :cond_5

    .line 50
    #@32
    .line 51
    iget-boolean v1, p0, Lax/ab/a;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    #@34
    .line 53
    if-eqz v1, :cond_2

    .line 54
    #@36
    .line 55
    monitor-exit p0

    #@37
    .line 56
    return v2

    #@38
    .line 57
    :cond_2
    :try_start_1
    iget-object v1, p0, Lax/ab/a;->n0:Ljava/lang/Thread;

    .line 58
    #@3a
    .line 59
    if-eqz v1, :cond_4

    .line 60
    #@3c
    .line 61
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v1

    #@40
    .line 65
    if-nez v1, :cond_4

    .line 66
    #@42
    .line 67
    add-int/lit8 v0, v0, -0x1

    .line 68
    #@44
    .line 69
    if-ltz v0, :cond_3

    .line 70
    #@46
    .line 71
    goto :goto_2

    #@47
    .line 72
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 73
    #@49
    .line 74
    const-string v1, "Pipe broken"

    .line 75
    #@4b
    .line 76
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    #@4e
    .line 79
    throw v0

    #@4f
    .line 80
    :cond_4
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    #@52
    .line 83
    const-wide/16 v1, 0x3e8

    .line 84
    #@54
    .line 85
    :try_start_2
    invoke-virtual {p0, v1, v2}, Ljava/lang/Object;->wait(J)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    .line 87
    #@57
    .line 88
    goto :goto_1

    #@58
    .line 89
    :catch_0
    :try_start_3
    invoke-static {}, Lax/ab/a;->v()V

    .line 90
    .line 91
    #@5b
    .line 92
    goto :goto_1

    #@5c
    .line 93
    :cond_5
    iget-object v0, p0, Lax/ab/a;->o0:[B

    .line 94
    #@5e
    .line 95
    iget v3, p0, Lax/ab/a;->q0:I

    .line 96
    #@60
    .line 97
    add-int/lit8 v4, v3, 0x1

    .line 98
    #@62
    .line 99
    iput v4, p0, Lax/ab/a;->q0:I

    .line 100
    #@64
    .line 101
    aget-byte v3, v0, v3

    .line 102
    #@66
    .line 103
    and-int/lit16 v3, v3, 0xff

    .line 104
    #@68
    .line 105
    array-length v0, v0

    #@69
    .line 106
    if-lt v4, v0, :cond_6

    .line 107
    #@6b
    .line 108
    const/4 v4, 0x0

    #@6c
    .line 109
    iput v4, p0, Lax/ab/a;->q0:I

    .line 110
    #@6e
    .line 111
    :cond_6
    if-ne v1, v4, :cond_7

    .line 112
    #@70
    .line 113
    iput v2, p0, Lax/ab/a;->p0:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 114
    #@72
    .line 115
    :cond_7
    monitor-exit p0

    #@73
    .line 116
    return v3

    #@74
    .line 117
    :cond_8
    :try_start_4
    new-instance v0, Ljava/io/IOException;

    .line 118
    #@76
    .line 119
    const-string v1, "Pipe closed"

    .line 120
    #@78
    .line 121
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    #@7b
    .line 124
    throw v0

    #@7c
    .line 125
    :cond_9
    new-instance v0, Ljava/io/IOException;

    .line 126
    #@7e
    .line 127
    const-string v1, "Pipe not connected"

    .line 128
    #@80
    .line 129
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    #@83
    .line 132
    throw v0

    #@84
    .line 133
    :goto_3
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@85
    .line 134
    throw v0
.end method

.method public declared-synchronized read([BII)I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    monitor-enter p0

    #@1
    if-eqz p1, :cond_8

    #@3
    if-ltz p2, :cond_7

    #@5
    if-ltz p3, :cond_7

    #@7
    .line 135
    :try_start_0
    array-length v0, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@8
    sub-int/2addr v0, p2

    #@9
    if-gt p3, v0, :cond_7

    #@b
    const/4 v0, 0x0

    #@c
    if-nez p3, :cond_0

    #@e
    .line 136
    monitor-exit p0

    #@f
    return v0

    #@10
    .line 137
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lax/ab/a;->read()I

    #@13
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@14
    const/4 v2, -0x1

    #@15
    if-gez v1, :cond_1

    #@17
    .line 138
    monitor-exit p0

    #@18
    return v2

    #@19
    :cond_1
    int-to-byte v1, v1

    #@1a
    .line 139
    :try_start_2
    aput-byte v1, p1, p2

    #@1c
    const/4 v1, 0x1

    #@1d
    const/4 v3, 0x1

    #@1e
    .line 140
    :cond_2
    :goto_0
    iget v4, p0, Lax/ab/a;->p0:I

    #@20
    if-ltz v4, :cond_6

    #@22
    if-le p3, v1, :cond_6

    #@24
    .line 141
    iget v5, p0, Lax/ab/a;->q0:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@26
    .line 142
    iget-object v6, p0, Lax/ab/a;->o0:[B

    #@28
    if-le v4, v5, :cond_3

    #@2a
    .line 143
    :try_start_3
    array-length v6, v6

    #@2b
    sub-int/2addr v6, v5

    #@2c
    sub-int/2addr v4, v5

    #@2d
    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    #@30
    move-result v4

    #@31
    goto :goto_1

    #@32
    :catchall_0
    move-exception p1

    #@33
    goto :goto_2

    #@34
    .line 144
    :cond_3
    array-length v4, v6

    #@35
    sub-int/2addr v4, v5

    #@36
    :goto_1
    add-int/lit8 v5, p3, -0x1

    #@38
    if-le v4, v5, :cond_4

    #@3a
    move v4, v5

    #@3b
    .line 145
    :cond_4
    iget-object v5, p0, Lax/ab/a;->o0:[B

    #@3d
    iget v6, p0, Lax/ab/a;->q0:I

    #@3f
    add-int v7, p2, v3

    #@41
    invoke-static {v5, v6, p1, v7, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    #@44
    .line 146
    iget v5, p0, Lax/ab/a;->q0:I

    #@46
    add-int/2addr v5, v4

    #@47
    iput v5, p0, Lax/ab/a;->q0:I

    #@49
    add-int/2addr v3, v4

    #@4a
    sub-int/2addr p3, v4

    #@4b
    .line 147
    iget-object v4, p0, Lax/ab/a;->o0:[B

    #@4d
    array-length v4, v4

    #@4e
    if-lt v5, v4, :cond_5

    #@50
    .line 148
    iput v0, p0, Lax/ab/a;->q0:I

    #@52
    const/4 v5, 0x0

    #@53
    .line 149
    :cond_5
    iget v4, p0, Lax/ab/a;->p0:I

    #@55
    if-ne v4, v5, :cond_2

    #@57
    .line 150
    iput v2, p0, Lax/ab/a;->p0:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@59
    goto :goto_0

    #@5a
    .line 151
    :cond_6
    monitor-exit p0

    #@5b
    return v3

    #@5c
    .line 152
    :cond_7
    :try_start_4
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    #@5e
    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    #@61
    throw p1

    #@62
    .line 153
    :cond_8
    new-instance p1, Ljava/lang/NullPointerException;

    #@64
    invoke-direct {p1}, Ljava/lang/NullPointerException;-><init>()V

    #@67
    throw p1

    #@68
    .line 154
    :goto_2
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@69
    throw p1
.end method

.method public synthetic transferTo(Ljava/io/OutputStream;)J
    .locals 2

    #@0
    .line 1
    invoke-static {p0, p1}, Lj$/io/DesugarInputStream;->transferTo(Ljava/io/InputStream;Ljava/io/OutputStream;)J

    #@3
    move-result-wide v0

    #@4
    return-wide v0
.end method
