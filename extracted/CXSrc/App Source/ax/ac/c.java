# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 7 registers

.class public final Lax/ac/c;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final X:J

.field public final Y:Ljava/util/concurrent/CountDownLatch;

.field public Z:Z

.field public final q:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lax/ac/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/ac/a;J)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/ac/c;->q:Ljava/lang/ref/WeakReference;

    .line 10
    #@a
    .line 11
    iput-wide p2, p0, Lax/ac/c;->X:J

    .line 12
    #@c
    .line 13
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 14
    #@e
    .line 15
    const/4 p2, 0x1

    #@f
    .line 16
    invoke-direct {p1, p2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 17
    .line 18
    #@12
    .line 19
    iput-object p1, p0, Lax/ac/c;->Y:Ljava/util/concurrent/CountDownLatch;

    .line 20
    #@14
    .line 21
    const/4 p1, 0x0

    #@15
    .line 22
    iput-boolean p1, p0, Lax/ac/c;->Z:Z

    .line 23
    #@17
    .line 24
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/ac/c;->q:Ljava/lang/ref/WeakReference;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    :try_start_0
    iget-object v2, p0, Lax/ac/c;->Y:Ljava/util/concurrent/CountDownLatch;

    .line 5
    #@5
    .line 6
    iget-wide v3, p0, Lax/ac/c;->X:J

    .line 7
    #@7
    .line 8
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    #@9
    .line 10
    invoke-virtual {v2, v3, v4, v5}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v2

    #@d
    .line 14
    if-nez v2, :cond_0

    .line 15
    #@f
    .line 16
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v2

    #@13
    .line 20
    check-cast v2, Lax/ac/a;

    .line 21
    #@15
    .line 22
    if-eqz v2, :cond_0

    .line 23
    #@17
    .line 24
    invoke-virtual {v2}, Lax/ac/a;->b()V

    .line 25
    .line 26
    #@1a
    .line 27
    iput-boolean v1, p0, Lax/ac/c;->Z:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    #@1c
    .line 29
    return-void

    #@1d
    .line 30
    :catch_0
    nop

    #@1e
    .line 31
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v0

    #@22
    .line 35
    check-cast v0, Lax/ac/a;

    .line 36
    #@24
    .line 37
    if-eqz v0, :cond_0

    .line 38
    #@26
    .line 39
    invoke-virtual {v0}, Lax/ac/a;->b()V

    .line 40
    .line 41
    #@29
    .line 42
    iput-boolean v1, p0, Lax/ac/c;->Z:Z

    .line 43
    #@2b
    .line 44
    :cond_0
    return-void
.end method
