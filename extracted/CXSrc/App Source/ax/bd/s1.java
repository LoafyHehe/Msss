# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 24 registers

.class public final Lax/bd/s1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static d:Lax/bd/s1;


# instance fields
.field public final a:Lax/bd/d3;

.field public final b:Lax/kc/d;

.field public final c:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lax/bd/d3;)V
    .locals 4

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    #@5
    .line 6
    const-wide/16 v1, -0x1

    .line 7
    #@7
    .line 8
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 9
    .line 10
    #@a
    .line 11
    iput-object v0, p0, Lax/bd/s1;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 12
    #@c
    .line 13
    new-instance v0, Lax/ic/o;

    .line 14
    #@e
    .line 15
    const-string v1, "measurement:api"

    .line 16
    #@10
    .line 17
    invoke-direct {v0, v1}, Lax/ic/o;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    new-instance v1, Lax/kc/d;

    .line 21
    #@15
    .line 22
    sget-object v2, Lax/kc/d;->k:Lax/gc/a;

    .line 23
    #@17
    .line 24
    sget-object v3, Lax/gc/c$a;->c:Lax/gc/c$a;

    .line 25
    #@19
    .line 26
    invoke-direct {v1, p1, v2, v0, v3}, Lax/gc/c;-><init>(Landroid/content/Context;Lax/gc/a;Lax/gc/a$d;Lax/gc/c$a;)V

    .line 27
    .line 28
    #@1c
    .line 29
    iput-object v1, p0, Lax/bd/s1;->b:Lax/kc/d;

    .line 30
    #@1e
    .line 31
    iput-object p2, p0, Lax/bd/s1;->a:Lax/bd/d3;

    .line 32
    #@20
    .line 33
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(IIJJ)V
    .locals 17

    #@0
    .line 1
    move-object/from16 v1, p0

    .line 2
    #@2
    .line 3
    monitor-enter p0

    #@3
    .line 4
    :try_start_0
    iget-object v0, v1, Lax/bd/s1;->a:Lax/bd/d3;

    .line 5
    #@5
    .line 6
    iget-object v0, v0, Lax/bd/d3;->t0:Lax/nc/c;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    #@d
    .line 14
    move-result-wide v2

    #@e
    .line 15
    iget-object v0, v1, Lax/bd/s1;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide v4

    #@14
    .line 21
    const-wide/16 v6, -0x1

    .line 22
    #@16
    .line 23
    cmp-long v8, v4, v6

    .line 24
    #@18
    .line 25
    if-nez v8, :cond_0

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-wide v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@1f
    .line 32
    sub-long v4, v2, v4

    .line 33
    #@21
    .line 34
    const-wide/32 v6, 0x1b7740

    .line 35
    .line 36
    #@24
    .line 37
    cmp-long v0, v4, v6

    .line 38
    #@26
    .line 39
    if-gtz v0, :cond_1

    .line 40
    #@28
    .line 41
    monitor-exit p0

    #@29
    .line 42
    return-void

    #@2a
    .line 43
    :cond_1
    :goto_0
    :try_start_1
    iget-object v0, v1, Lax/bd/s1;->b:Lax/kc/d;

    .line 44
    #@2c
    .line 45
    new-instance v4, Lax/ic/n;

    .line 46
    #@2e
    .line 47
    new-instance v5, Lax/ic/i;

    .line 48
    #@30
    .line 49
    const/4 v14, 0x0

    #@31
    .line 50
    const/4 v15, 0x0

    #@32
    .line 51
    const v6, 0x8dcd

    .line 52
    .line 53
    #@35
    .line 54
    const/4 v8, 0x0

    #@36
    .line 55
    const/4 v13, 0x0

    #@37
    .line 56
    move/from16 v7, p1

    .line 57
    #@39
    .line 58
    move/from16 v16, p2

    .line 59
    #@3b
    .line 60
    move-wide/from16 v9, p3

    .line 61
    #@3d
    .line 62
    move-wide/from16 v11, p5

    .line 63
    #@3f
    .line 64
    invoke-direct/range {v5 .. v16}, Lax/ic/i;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 65
    .line 66
    #@42
    .line 67
    const/4 v6, 0x1

    #@43
    .line 68
    new-array v6, v6, [Lax/ic/i;

    .line 69
    #@45
    .line 70
    const/4 v7, 0x0

    #@46
    .line 71
    aput-object v5, v6, v7

    .line 72
    #@48
    .line 73
    invoke-static {v6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v5

    #@4c
    .line 77
    invoke-direct {v4, v7, v5}, Lax/ic/n;-><init>(ILjava/util/List;)V

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {v0, v4}, Lax/kc/d;->c(Lax/ic/n;)Lax/fd/c0;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v0

    #@53
    .line 84
    new-instance v4, Lax/bd/r1;

    .line 85
    #@55
    .line 86
    invoke-direct {v4, v1, v2, v3}, Lax/bd/r1;-><init>(Lax/bd/s1;J)V

    .line 87
    .line 88
    #@58
    .line 89
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    #@5b
    .line 92
    sget-object v2, Lax/fd/k;->a:Lax/fd/b0;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v0, v2, v4}, Lax/fd/c0;->d(Ljava/util/concurrent/Executor;Lax/fd/e;)Lax/fd/c0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    #@60
    .line 97
    monitor-exit p0

    #@61
    .line 98
    return-void

    #@62
    .line 99
    :catchall_0
    move-exception v0

    #@63
    .line 100
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@64
    .line 101
    throw v0
.end method
