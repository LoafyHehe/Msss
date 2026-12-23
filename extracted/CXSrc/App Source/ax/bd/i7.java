# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/i7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/j7;

.field public final synthetic q:Lax/fc/c;


# direct methods
.method public constructor <init>(Lax/bd/j7;Lax/fc/c;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/i7;->q:Lax/fc/c;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/i7;->X:Lax/bd/j7;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/i7;->X:Lax/bd/j7;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    iput-object v1, v0, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/bd/i7;->q:Lax/fc/c;

    .line 9
    #@9
    .line 10
    iget v2, v2, Lax/fc/c;->X:I

    .line 11
    #@b
    .line 12
    const/16 v3, 0x1e61

    .line 13
    #@d
    .line 14
    if-ne v2, v3, :cond_1

    .line 15
    #@f
    .line 16
    iget-object v2, v0, Lax/bd/k7;->p0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    #@11
    .line 18
    if-nez v2, :cond_0

    .line 19
    #@13
    .line 20
    const/4 v2, 0x1

    #@14
    .line 21
    invoke-static {v2}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(I)Ljava/util/concurrent/ScheduledExecutorService;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v2

    #@18
    .line 25
    iput-object v2, v0, Lax/bd/k7;->p0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 26
    #@1a
    .line 27
    :cond_0
    new-instance v0, Lax/bd/g7;

    .line 28
    #@1c
    .line 29
    const/4 v3, 0x0

    #@1d
    .line 30
    invoke-direct {v0, p0, v3}, Lax/bd/g7;-><init>(Ljava/lang/Object;B)V

    .line 31
    .line 32
    #@20
    .line 33
    sget-object v3, Lax/bd/a1;->a0:Lax/bd/z0;

    .line 34
    #@22
    .line 35
    invoke-virtual {v3, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v1

    #@26
    .line 39
    check-cast v1, Ljava/lang/Long;

    .line 40
    #@28
    .line 41
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-wide v3

    #@2c
    .line 45
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 46
    #@2e
    .line 47
    invoke-interface {v2, v0, v3, v4, v1}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 48
    .line 49
    #@31
    .line 50
    return-void

    #@32
    .line 51
    :cond_1
    invoke-virtual {v0}, Lax/bd/k7;->x()V

    .line 52
    .line 53
    #@35
    .line 54
    return-void
.end method
