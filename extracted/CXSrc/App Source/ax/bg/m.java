# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bg/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p4, p0, Lax/bg/m;->q:B

    #@2
    iput-object p1, p0, Lax/bg/m;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bg/m;->Y:Ljava/lang/Object;

    #@6
    iput-object p3, p0, Lax/bg/m;->Z:Ljava/lang/Object;

    #@8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@b
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    #@0
    .line 1
    iget-byte v0, p0, Lax/bg/m;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bg/m;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Landroidx/emoji2/text/EmojiCompatInitializer$b;

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/bg/m;->Y:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v1, Landroidx/emoji2/text/d$h;

    .line 13
    #@d
    .line 14
    iget-object v2, p0, Lax/bg/m;->Z:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    check-cast v2, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 17
    #@11
    .line 18
    :try_start_0
    iget-object v0, v0, Landroidx/emoji2/text/EmojiCompatInitializer$b;->a:Landroid/content/Context;

    .line 19
    #@13
    .line 20
    invoke-static {v0}, Landroidx/emoji2/text/a;->a(Landroid/content/Context;)Landroidx/emoji2/text/g;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    if-eqz v0, :cond_0

    .line 25
    #@19
    .line 26
    iget-object v3, v0, Landroidx/emoji2/text/d$b;->a:Landroidx/emoji2/text/d$g;

    .line 27
    #@1b
    .line 28
    check-cast v3, Landroidx/emoji2/text/g$b;

    .line 29
    #@1d
    .line 30
    iget-object v4, v3, Landroidx/emoji2/text/g$b;->c:Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@20
    .line 33
    :try_start_1
    iput-object v2, v3, Landroidx/emoji2/text/g$b;->e:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 34
    #@22
    .line 35
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@23
    .line 36
    :try_start_2
    iget-object v0, v0, Landroidx/emoji2/text/d$b;->a:Landroidx/emoji2/text/d$g;

    .line 37
    #@25
    .line 38
    new-instance v3, Landroidx/emoji2/text/e;

    .line 39
    #@27
    .line 40
    invoke-direct {v3, v1, v2}, Landroidx/emoji2/text/e;-><init>(Landroidx/emoji2/text/d$h;Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-interface {v0, v3}, Landroidx/emoji2/text/d$g;->a(Landroidx/emoji2/text/d$h;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    .line 45
    #@2d
    .line 46
    goto :goto_1

    #@2e
    .line 47
    :catchall_0
    move-exception v0

    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :catchall_1
    move-exception v0

    #@31
    .line 50
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    #@32
    .line 51
    :try_start_4
    throw v0

    #@33
    .line 52
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 53
    #@35
    .line 54
    const-string v3, "EmojiCompat font provider not available on this device."

    .line 55
    #@37
    .line 56
    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    #@3a
    .line 59
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    #@3b
    .line 60
    :goto_0
    invoke-virtual {v1, v0}, Landroidx/emoji2/text/d$h;->a(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {v2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 64
    .line 65
    #@41
    .line 66
    :goto_1
    return-void

    #@42
    .line 67
    :pswitch_0
    iget-object v0, p0, Lax/bg/m;->X:Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    check-cast v0, Lax/nc/b;

    .line 70
    #@46
    .line 71
    iget-object v1, p0, Lax/bg/m;->Y:Ljava/lang/Object;

    .line 72
    #@48
    .line 73
    check-cast v1, Ljava/lang/String;

    .line 74
    #@4a
    .line 75
    iget-object v2, p0, Lax/bg/m;->Z:Ljava/lang/Object;

    .line 76
    #@4c
    .line 77
    check-cast v2, Lcom/google/firebase/remoteconfig/internal/b;

    .line 78
    #@4e
    .line 79
    invoke-interface {v0, v1, v2}, Lax/nc/b;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    #@51
    .line 82
    return-void

    #@52
    .line 83
    :pswitch_1
    iget-object v0, p0, Lax/bg/m;->X:Ljava/lang/Object;

    .line 84
    #@54
    .line 85
    check-cast v0, Lax/n/e;

    .line 86
    #@56
    .line 87
    iget-object v1, p0, Lax/bg/m;->Y:Ljava/lang/Object;

    .line 88
    #@58
    .line 89
    check-cast v1, Lcom/alphainventor/filemanager/file/k;

    .line 90
    #@5a
    .line 91
    iget-object v2, p0, Lax/bg/m;->Z:Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    check-cast v2, Ljava/util/List;

    .line 94
    #@5e
    .line 95
    invoke-static {v0, v1, v2}, Lax/d7/q1;->N(Lax/n/e;Lcom/alphainventor/filemanager/file/k;Ljava/util/List;)V

    .line 96
    .line 97
    #@61
    .line 98
    return-void

    #@62
    .line 99
    :pswitch_2
    iget-object v0, p0, Lax/bg/m;->X:Ljava/lang/Object;

    .line 100
    #@64
    .line 101
    check-cast v0, Lax/bg/o;

    .line 102
    #@66
    .line 103
    iget-object v1, p0, Lax/bg/m;->Y:Ljava/lang/Object;

    .line 104
    #@68
    .line 105
    check-cast v1, Ljava/lang/Runnable;

    .line 106
    #@6a
    .line 107
    iget-object v2, p0, Lax/bg/m;->Z:Ljava/lang/Object;

    .line 108
    #@6c
    .line 109
    check-cast v2, Lax/bg/p$a;

    .line 110
    #@6e
    .line 111
    iget-object v0, v0, Lax/bg/o;->q:Ljava/util/concurrent/ExecutorService;

    .line 112
    #@70
    .line 113
    new-instance v3, Lax/ag/i;

    .line 114
    #@72
    .line 115
    const/4 v4, 0x1

    #@73
    .line 116
    invoke-direct {v3, v1, v2, v4}, Lax/ag/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 117
    .line 118
    #@76
    .line 119
    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 120
    .line 121
    #@79
    .line 122
    return-void

    #@7a
    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
