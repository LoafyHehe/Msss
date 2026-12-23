# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/ag/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/ag/j;->q:B

    #@2
    iput-object p1, p0, Lax/ag/j;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/ag/j;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-byte v0, p0, Lax/ag/j;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/ag/j;->X:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v0, Lax/v2/k$a;

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/ag/j;->Y:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v1, Lax/v2/k;

    .line 13
    #@d
    .line 14
    invoke-static {v0, v1}, Lax/v2/k$a;->f(Lax/v2/k$a;Lax/v2/k;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :pswitch_0
    iget-object v0, p0, Lax/ag/j;->X:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    check-cast v0, Lax/t2/y0;

    .line 21
    #@15
    .line 22
    iget-object v1, p0, Lax/ag/j;->Y:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    check-cast v1, Landroid/media/metrics/PlaybackErrorEvent;

    .line 25
    #@19
    .line 26
    invoke-static {v0, v1}, Lax/t2/y0;->z0(Lax/t2/y0;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void

    #@1d
    .line 30
    :pswitch_1
    iget-object v0, p0, Lax/ag/j;->X:Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    check-cast v0, Lax/i3/f0$a;

    .line 33
    #@21
    .line 34
    iget-object v1, p0, Lax/ag/j;->Y:Ljava/lang/Object;

    .line 35
    #@23
    .line 36
    check-cast v1, Lax/s2/b;

    .line 37
    #@25
    .line 38
    invoke-static {v0, v1}, Lax/i3/f0$a;->d(Lax/i3/f0$a;Lax/s2/b;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void

    #@29
    .line 42
    :pswitch_2
    iget-object v0, p0, Lax/ag/j;->X:Ljava/lang/Object;

    .line 43
    #@2b
    .line 44
    check-cast v0, Lax/gg/a0;

    .line 45
    #@2d
    .line 46
    const-string v1, "build"

    .line 47
    #@2f
    .line 48
    iget-object v2, p0, Lax/ag/j;->Y:Ljava/lang/Object;

    .line 49
    #@31
    .line 50
    check-cast v2, Ljava/lang/String;

    .line 51
    #@33
    .line 52
    iget-object v0, v0, Lax/gg/a0;->g:Lax/gg/t;

    .line 53
    #@35
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    #@38
    .line 57
    :try_start_0
    iget-object v3, v0, Lax/gg/t;->d:Lax/ig/o;

    .line 58
    #@3a
    .line 59
    iget-object v3, v3, Lax/ig/o;->d:Lax/ig/o$a;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v3, v1, v2}, Lax/ig/o$a;->a(Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    #@3f
    .line 64
    goto :goto_1

    #@40
    .line 65
    :catch_0
    move-exception v1

    #@41
    .line 66
    iget-object v0, v0, Lax/gg/t;->a:Landroid/content/Context;

    .line 67
    #@43
    .line 68
    if-eqz v0, :cond_1

    .line 69
    #@45
    .line 70
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v0

    #@49
    .line 74
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 75
    #@4b
    .line 76
    and-int/lit8 v0, v0, 0x2

    .line 77
    #@4d
    .line 78
    if-nez v0, :cond_0

    .line 79
    #@4f
    .line 80
    goto :goto_0

    #@50
    .line 81
    :cond_0
    throw v1

    #@51
    .line 82
    :cond_1
    :goto_0
    const-string v0, "Attempting to set custom attribute with null key, ignoring."

    .line 83
    #@53
    .line 84
    const/4 v1, 0x0

    #@54
    .line 85
    const-string v2, "FirebaseCrashlytics"

    .line 86
    #@56
    .line 87
    invoke-static {v2, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 88
    .line 89
    #@59
    .line 90
    :goto_1
    return-void

    #@5a
    .line 91
    :pswitch_3
    iget-object v0, p0, Lax/ag/j;->X:Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    check-cast v0, Lax/ag/u;

    .line 94
    #@5e
    .line 95
    iget-object v1, p0, Lax/ag/j;->Y:Ljava/lang/Object;

    .line 96
    #@60
    .line 97
    check-cast v1, Lax/yg/b;

    .line 98
    #@62
    .line 99
    monitor-enter v0

    #@63
    .line 100
    :try_start_1
    iget-object v2, v0, Lax/ag/u;->b:Ljava/util/Set;

    .line 101
    #@65
    .line 102
    if-nez v2, :cond_2

    .line 103
    #@67
    .line 104
    iget-object v2, v0, Lax/ag/u;->a:Ljava/util/Set;

    .line 105
    #@69
    .line 106
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    #@6c
    .line 109
    goto :goto_2

    #@6d
    .line 110
    :catchall_0
    move-exception v1

    #@6e
    .line 111
    goto :goto_3

    #@6f
    .line 112
    :cond_2
    iget-object v2, v0, Lax/ag/u;->b:Ljava/util/Set;

    .line 113
    #@71
    .line 114
    invoke-interface {v1}, Lax/yg/b;->get()Ljava/lang/Object;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object v1

    #@75
    .line 118
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 119
    .line 120
    #@78
    .line 121
    :goto_2
    monitor-exit v0

    #@79
    .line 122
    return-void

    #@7a
    .line 123
    :goto_3
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@7b
    .line 124
    throw v1

    #@7c
    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
