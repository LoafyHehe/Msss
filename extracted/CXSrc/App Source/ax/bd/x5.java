# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 1 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bd/x5;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic a(Lax/o8/a;)V
    .locals 5

    #@0
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    #@2
    const/16 v1, 0x17

    #@4
    if-le v0, v1, :cond_0

    #@6
    invoke-static {}, Ljava/util/concurrent/ForkJoinPool;->commonPool()Ljava/util/concurrent/ForkJoinPool;

    #@9
    move-result-object v0

    #@a
    if-ne p0, v0, :cond_0

    #@c
    goto :goto_1

    #@d
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/ThreadPoolExecutor;->isTerminated()Z

    #@10
    move-result v0

    #@11
    if-nez v0, :cond_3

    #@13
    invoke-virtual {p0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    #@16
    const/4 v1, 0x0

    #@17
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    #@19
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    #@1b
    const-wide/16 v3, 0x1

    #@1d
    invoke-virtual {p0, v3, v4, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    #@20
    move-result v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    #@21
    goto :goto_0

    #@22
    :catch_0
    nop

    #@23
    if-nez v1, :cond_1

    #@25
    invoke-virtual {p0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdownNow()Ljava/util/List;

    #@28
    const/4 v1, 0x1

    #@29
    goto :goto_0

    #@2a
    :cond_2
    if-eqz v1, :cond_3

    #@2c
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    #@2f
    move-result-object p0

    #@30
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    #@33
    :cond_3
    :goto_1
    return-void
.end method
