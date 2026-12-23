# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/bd/d4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/e1;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Lax/bd/e4;Lax/bd/l9;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/d4;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/d4;->X:Lax/bd/e1;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/d4;->Y:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    return-void
.end method

.method public constructor <init>(Lax/bd/j7;Lax/bd/e1;)V
    .locals 1

    #@0
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bd/d4;->q:B

    #@3
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/d4;->X:Lax/bd/e1;

    #@8
    iput-object p1, p0, Lax/bd/d4;->Y:Ljava/lang/Object;

    #@a
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/d4;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/d4;->Y:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/bd/j7;

    .line 9
    #@9
    .line 10
    monitor-enter v0

    #@a
    .line 11
    const/4 v1, 0x0

    #@b
    .line 12
    :try_start_0
    iput-boolean v1, v0, Lax/bd/j7;->q:Z

    .line 13
    #@d
    .line 14
    iget-object v1, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 15
    #@f
    .line 16
    invoke-virtual {v1}, Lax/bd/k7;->z()Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v2

    #@13
    .line 20
    if-nez v2, :cond_0

    .line 21
    #@15
    .line 22
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v2, Lax/bd/d3;

    .line 25
    #@19
    .line 26
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 27
    #@1b
    .line 28
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v2, v2, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 32
    #@20
    .line 33
    const-string v3, "Connected to remote service"

    .line 34
    #@22
    .line 35
    invoke-virtual {v2, v3}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object v2, p0, Lax/bd/d4;->X:Lax/bd/e1;

    .line 39
    #@27
    .line 40
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 41
    .line 42
    #@2a
    .line 43
    iput-object v2, v1, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 44
    #@2c
    .line 45
    invoke-virtual {v1}, Lax/bd/k7;->v()V

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {v1}, Lax/bd/k7;->x()V

    .line 49
    .line 50
    #@32
    .line 51
    goto :goto_0

    #@33
    .line 52
    :catchall_0
    move-exception v1

    #@34
    .line 53
    goto :goto_1

    #@35
    .line 54
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@36
    .line 55
    iget-object v0, p0, Lax/bd/d4;->Y:Ljava/lang/Object;

    .line 56
    #@38
    .line 57
    check-cast v0, Lax/bd/j7;

    .line 58
    #@3a
    .line 59
    iget-object v0, v0, Lax/bd/j7;->Y:Lax/bd/k7;

    .line 60
    #@3c
    .line 61
    iget-object v1, v0, Lax/bd/k7;->p0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 62
    #@3e
    .line 63
    if-eqz v1, :cond_1

    .line 64
    #@40
    .line 65
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 66
    .line 67
    #@43
    .line 68
    const/4 v1, 0x0

    #@44
    .line 69
    iput-object v1, v0, Lax/bd/k7;->p0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 70
    #@46
    .line 71
    :cond_1
    return-void

    #@47
    .line 72
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@48
    .line 73
    throw v1

    #@49
    .line 74
    :pswitch_0
    iget-object v0, p0, Lax/bd/d4;->X:Lax/bd/e1;

    .line 75
    #@4b
    .line 76
    check-cast v0, Lax/bd/e4;

    .line 77
    #@4d
    .line 78
    iget-object v1, p0, Lax/bd/d4;->Y:Ljava/lang/Object;

    .line 79
    #@4f
    .line 80
    check-cast v1, Lax/bd/l9;

    .line 81
    #@51
    .line 82
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 83
    #@53
    .line 84
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 85
    .line 86
    #@56
    .line 87
    invoke-virtual {v0, v1}, Lax/bd/b9;->m0(Lax/bd/l9;)V

    .line 88
    .line 89
    #@59
    .line 90
    return-void

    #@5a
    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
