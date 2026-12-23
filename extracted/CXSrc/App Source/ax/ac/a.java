# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 8 methods • 1 annotations • max 9 registers

.class public final Lax/ac/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/ac/a$a;
    }
.end annotation


# instance fields
.field public a:Lax/fc/b;

.field public b:Lax/rc/e;

.field public c:Z

.field public final d:Ljava/lang/Object;

.field public e:Lax/ac/c;

.field public final f:Landroid/content/Context;

.field public final g:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/ac/a;->d:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v0

    #@11
    .line 18
    if-eqz v0, :cond_0

    .line 19
    #@13
    .line 20
    move-object p1, v0

    #@14
    .line 21
    :cond_0
    iput-object p1, p0, Lax/ac/a;->f:Landroid/content/Context;

    .line 22
    #@16
    .line 23
    const/4 p1, 0x0

    #@17
    .line 24
    iput-boolean p1, p0, Lax/ac/a;->c:Z

    .line 25
    #@19
    .line 26
    const-wide/16 v0, -0x1

    .line 27
    #@1b
    .line 28
    iput-wide v0, p0, Lax/ac/a;->g:J

    .line 29
    #@1d
    .line 30
    return-void
.end method

.method public static a(Landroid/content/Context;)Lax/ac/a$a;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalStateException;,
            Lax/fc/h;,
            Lax/fc/i;
        }
    .end annotation

    #@0
    .line 1
    new-instance v0, Lax/ac/a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Lax/ac/a;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    #@5
    .line 6
    const/4 p0, 0x0

    #@6
    .line 7
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    #@9
    .line 10
    move-result-wide v1

    #@a
    .line 11
    invoke-virtual {v0}, Lax/ac/a;->c()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v0}, Lax/ac/a;->e()Lax/ac/a$a;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v3

    #@11
    .line 18
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 19
    .line 20
    #@14
    .line 21
    move-result-wide v4

    #@15
    .line 22
    sub-long/2addr v4, v1

    #@16
    .line 23
    invoke-static {v3, v4, v5, p0}, Lax/ac/a;->d(Lax/ac/a$a;JLjava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {v0}, Lax/ac/a;->b()V

    .line 27
    .line 28
    #@1c
    .line 29
    return-object v3

    #@1d
    .line 30
    :catchall_0
    move-exception v1

    #@1e
    .line 31
    const-wide/16 v2, -0x1

    .line 32
    #@20
    .line 33
    :try_start_1
    invoke-static {p0, v2, v3, v1}, Lax/ac/a;->d(Lax/ac/a$a;JLjava/lang/Throwable;)V

    .line 34
    .line 35
    #@23
    .line 36
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@24
    .line 37
    :catchall_1
    move-exception p0

    #@25
    .line 38
    invoke-virtual {v0}, Lax/ac/a;->b()V

    .line 39
    .line 40
    #@28
    .line 41
    throw p0
.end method

.method public static d(Lax/ac/a$a;JLjava/lang/Throwable;)V
    .locals 5

    #@0
    .line 1
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 2
    .line 3
    #@3
    .line 4
    move-result-wide v0

    #@4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    #@6
    .line 7
    cmpl-double v4, v0, v2

    .line 8
    #@8
    .line 9
    if-gtz v4, :cond_3

    .line 10
    #@a
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    #@c
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    #@f
    .line 16
    const-string v1, "app_context"

    .line 17
    #@11
    .line 18
    const-string v2, "1"

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    if-eqz p0, :cond_1

    .line 24
    #@18
    .line 25
    iget-boolean v1, p0, Lax/ac/a$a;->b:Z

    .line 26
    #@1a
    .line 27
    const/4 v3, 0x1

    #@1b
    .line 28
    if-eq v3, v1, :cond_0

    .line 29
    #@1d
    .line 30
    const-string v2, "0"

    .line 31
    #@1f
    .line 32
    :cond_0
    const-string v1, "limit_ad_tracking"

    .line 33
    #@21
    .line 34
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    #@24
    .line 37
    iget-object p0, p0, Lax/ac/a$a;->a:Ljava/lang/String;

    .line 38
    #@26
    .line 39
    if-eqz p0, :cond_1

    .line 40
    #@28
    .line 41
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    #@2b
    .line 44
    move-result p0

    #@2c
    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p0

    #@30
    .line 49
    const-string v1, "ad_id_size"

    .line 50
    #@32
    .line 51
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    :cond_1
    if-eqz p3, :cond_2

    .line 55
    #@37
    .line 56
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object p0

    #@3b
    .line 60
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p0

    #@3f
    .line 64
    const-string p3, "error"

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, p3, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    #@44
    .line 69
    :cond_2
    const-string p0, "tag"

    .line 70
    #@46
    .line 71
    const-string p3, "AdvertisingIdClient"

    .line 72
    #@48
    .line 73
    invoke-virtual {v0, p0, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    #@4b
    .line 76
    const-string p0, "time_spent"

    .line 77
    #@4d
    .line 78
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object p1

    #@51
    .line 82
    invoke-virtual {v0, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    #@54
    .line 85
    new-instance p0, Lax/ac/b;

    .line 86
    #@56
    .line 87
    invoke-direct {p0, v0}, Lax/ac/b;-><init>(Ljava/util/HashMap;)V

    .line 88
    .line 89
    #@59
    .line 90
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 91
    .line 92
    #@5c
    .line 93
    :cond_3
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    #@0
    .line 1
    const-string v0, "Calling this from your main thread can lead to deadlock"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->f(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    monitor-enter p0

    #@6
    .line 7
    :try_start_0
    iget-object v0, p0, Lax/ac/a;->f:Landroid/content/Context;

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/ac/a;->a:Lax/fc/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    #@c
    .line 13
    if-nez v0, :cond_0

    .line 14
    #@e
    .line 15
    goto :goto_1

    #@f
    .line 16
    :cond_0
    :try_start_1
    iget-boolean v0, p0, Lax/ac/a;->c:Z

    .line 17
    #@11
    .line 18
    if-eqz v0, :cond_1

    .line 19
    #@13
    .line 20
    invoke-static {}, Lax/mc/a;->a()Lax/mc/a;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    iget-object v1, p0, Lax/ac/a;->f:Landroid/content/Context;

    .line 25
    #@19
    .line 26
    iget-object v2, p0, Lax/ac/a;->a:Lax/fc/b;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v0, v1, v2}, Lax/mc/a;->b(Landroid/content/Context;Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catchall_0
    move-exception v0

    #@20
    .line 33
    :try_start_2
    const-string v1, "AdvertisingIdClient"

    .line 34
    #@22
    .line 35
    const-string v2, "AdvertisingIdClient unbindService failed."

    .line 36
    #@24
    .line 37
    invoke-static {v1, v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 38
    .line 39
    #@27
    .line 40
    :cond_1
    :goto_0
    const/4 v0, 0x0

    #@28
    .line 41
    iput-boolean v0, p0, Lax/ac/a;->c:Z

    .line 42
    #@2a
    .line 43
    const/4 v0, 0x0

    #@2b
    .line 44
    iput-object v0, p0, Lax/ac/a;->b:Lax/rc/e;

    .line 45
    #@2d
    .line 46
    iput-object v0, p0, Lax/ac/a;->a:Lax/fc/b;

    .line 47
    #@2f
    .line 48
    monitor-exit p0

    #@30
    .line 49
    return-void

    #@31
    .line 50
    :catchall_1
    move-exception v0

    #@32
    .line 51
    goto :goto_2

    #@33
    .line 52
    :cond_2
    :goto_1
    monitor-exit p0

    #@34
    .line 53
    return-void

    #@35
    .line 54
    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    #@36
    .line 55
    throw v0
.end method

.method public final c()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalStateException;,
            Lax/fc/h;,
            Lax/fc/i;
        }
    .end annotation

    #@0
    .line 1
    const-string v0, "Calling this from your main thread can lead to deadlock"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->f(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    monitor-enter p0

    #@6
    .line 7
    :try_start_0
    iget-boolean v0, p0, Lax/ac/a;->c:Z

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Lax/ac/a;->b()V

    .line 12
    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :catchall_0
    move-exception v0

    #@f
    .line 16
    goto/16 :goto_3

    .line 17
    #@11
    .line 18
    :cond_0
    :goto_0
    iget-object v2, p0, Lax/ac/a;->f:Landroid/content/Context;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    #@13
    .line 20
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    const-string v1, "com.android.vending"

    .line 25
    #@19
    .line 26
    const/4 v3, 0x0

    #@1a
    .line 27
    invoke-virtual {v0, v1, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    #@1d
    .line 30
    :try_start_2
    sget-object v0, Lax/fc/g;->b:Lax/fc/g;

    .line 31
    #@1f
    .line 32
    const v1, 0xbdfcb8

    .line 33
    .line 34
    #@22
    .line 35
    invoke-virtual {v0, v2, v1}, Lax/fc/g;->b(Landroid/content/Context;I)I

    .line 36
    .line 37
    #@25
    .line 38
    move-result v0

    #@26
    .line 39
    if-eqz v0, :cond_2

    .line 40
    #@28
    .line 41
    const/4 v1, 0x2

    #@29
    .line 42
    if-ne v0, v1, :cond_1

    .line 43
    #@2b
    .line 44
    goto :goto_1

    #@2c
    .line 45
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 46
    #@2e
    .line 47
    const-string v1, "Google Play services not available"

    .line 48
    #@30
    .line 49
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    #@33
    .line 52
    throw v0

    #@34
    .line 53
    :cond_2
    :goto_1
    new-instance v5, Lax/fc/b;

    .line 54
    #@36
    .line 55
    invoke-direct {v5}, Lax/fc/b;-><init>()V

    .line 56
    .line 57
    #@39
    .line 58
    new-instance v4, Landroid/content/Intent;

    .line 59
    #@3b
    .line 60
    const-string v0, "com.google.android.gms.ads.identifier.service.START"

    .line 61
    #@3d
    .line 62
    invoke-direct {v4, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    #@40
    .line 65
    const-string v0, "com.google.android.gms"

    .line 66
    #@42
    .line 67
    invoke-virtual {v4, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    .line 69
    #@45
    .line 70
    :try_start_3
    invoke-static {}, Lax/mc/a;->a()Lax/mc/a;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v1

    #@49
    .line 74
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v0

    #@4d
    .line 78
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v3

    #@51
    .line 82
    const/4 v7, 0x0

    #@52
    .line 83
    const/4 v6, 0x1

    #@53
    .line 84
    invoke-virtual/range {v1 .. v7}, Lax/mc/a;->c(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/content/ServiceConnection;ILjava/util/concurrent/Executor;)Z

    .line 85
    .line 86
    #@56
    .line 87
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    #@57
    .line 88
    if-eqz v0, :cond_4

    .line 89
    #@59
    .line 90
    :try_start_4
    iput-object v5, p0, Lax/ac/a;->a:Lax/fc/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 91
    #@5b
    .line 92
    :try_start_5
    invoke-virtual {v5}, Lax/fc/b;->b()Landroid/os/IBinder;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v0

    #@5f
    .line 96
    sget v1, Lax/rc/d;->e:I

    .line 97
    #@61
    .line 98
    const-string v1, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"

    .line 99
    #@63
    .line 100
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v1

    #@67
    .line 104
    instance-of v2, v1, Lax/rc/e;

    .line 105
    #@69
    .line 106
    if-eqz v2, :cond_3

    .line 107
    #@6b
    .line 108
    check-cast v1, Lax/rc/e;

    .line 109
    #@6d
    .line 110
    goto :goto_2

    #@6e
    .line 111
    :cond_3
    new-instance v1, Lax/rc/c;

    .line 112
    #@70
    .line 113
    invoke-direct {v1, v0}, Lax/rc/a;-><init>(Landroid/os/IBinder;)V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 114
    .line 115
    #@73
    .line 116
    :goto_2
    :try_start_6
    iput-object v1, p0, Lax/ac/a;->b:Lax/rc/e;

    .line 117
    #@75
    .line 118
    iput-boolean v6, p0, Lax/ac/a;->c:Z

    .line 119
    #@77
    .line 120
    monitor-exit p0

    #@78
    .line 121
    return-void

    #@79
    .line 122
    :catchall_1
    move-exception v0

    #@7a
    .line 123
    new-instance v1, Ljava/io/IOException;

    .line 124
    #@7c
    .line 125
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 126
    .line 127
    #@7f
    .line 128
    throw v1

    #@80
    .line 129
    :catch_0
    new-instance v0, Ljava/io/IOException;

    .line 130
    #@82
    .line 131
    const-string v1, "Interrupted exception"

    .line 132
    #@84
    .line 133
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    #@87
    .line 136
    throw v0

    #@88
    .line 137
    :cond_4
    new-instance v0, Ljava/io/IOException;

    .line 138
    #@8a
    .line 139
    const-string v1, "Connection failure"

    .line 140
    #@8c
    .line 141
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    #@8f
    .line 144
    throw v0

    #@90
    .line 145
    :catchall_2
    move-exception v0

    #@91
    .line 146
    new-instance v1, Ljava/io/IOException;

    .line 147
    #@93
    .line 148
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 149
    .line 150
    #@96
    .line 151
    throw v1

    #@97
    .line 152
    :catch_1
    new-instance v0, Lax/fc/h;

    .line 153
    #@99
    .line 154
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 155
    .line 156
    #@9c
    .line 157
    throw v0

    #@9d
    .line 158
    :goto_3
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    #@9e
    .line 159
    throw v0
.end method

.method public final e()Lax/ac/a$a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    const-string v0, "Calling this from your main thread can lead to deadlock"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->f(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    monitor-enter p0

    #@6
    .line 7
    :try_start_0
    iget-boolean v0, p0, Lax/ac/a;->c:Z

    .line 8
    #@8
    .line 9
    if-nez v0, :cond_2

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/ac/a;->d:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@d
    .line 14
    :try_start_1
    iget-object v1, p0, Lax/ac/a;->e:Lax/ac/c;

    .line 15
    #@f
    .line 16
    if-eqz v1, :cond_1

    .line 17
    #@11
    .line 18
    iget-boolean v1, v1, Lax/ac/c;->Z:Z

    .line 19
    #@13
    .line 20
    if-eqz v1, :cond_1

    .line 21
    #@15
    .line 22
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@16
    .line 23
    :try_start_2
    invoke-virtual {p0}, Lax/ac/a;->c()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    .line 25
    #@19
    .line 26
    :try_start_3
    iget-boolean v0, p0, Lax/ac/a;->c:Z

    .line 27
    #@1b
    .line 28
    if-eqz v0, :cond_0

    .line 29
    #@1d
    .line 30
    goto :goto_1

    #@1e
    .line 31
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 32
    #@20
    .line 33
    const-string v1, "AdvertisingIdClient cannot reconnect."

    .line 34
    #@22
    .line 35
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    #@25
    .line 38
    throw v0

    #@26
    .line 39
    :catchall_0
    move-exception v0

    #@27
    .line 40
    goto :goto_2

    #@28
    .line 41
    :catch_0
    move-exception v0

    #@29
    .line 42
    new-instance v1, Ljava/io/IOException;

    .line 43
    #@2b
    .line 44
    const-string v2, "AdvertisingIdClient cannot reconnect."

    .line 45
    #@2d
    .line 46
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    #@30
    .line 49
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    #@31
    .line 50
    :catchall_1
    move-exception v1

    #@32
    .line 51
    goto :goto_0

    #@33
    .line 52
    :cond_1
    :try_start_4
    new-instance v1, Ljava/io/IOException;

    .line 53
    #@35
    .line 54
    const-string v2, "AdvertisingIdClient is not connected."

    .line 55
    #@37
    .line 56
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    #@3a
    .line 59
    throw v1

    #@3b
    .line 60
    :goto_0
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    #@3c
    .line 61
    :try_start_5
    throw v1

    #@3d
    .line 62
    :cond_2
    :goto_1
    iget-object v0, p0, Lax/ac/a;->a:Lax/fc/b;

    .line 63
    #@3f
    .line 64
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 65
    .line 66
    #@42
    .line 67
    iget-object v0, p0, Lax/ac/a;->b:Lax/rc/e;

    .line 68
    #@44
    .line 69
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 70
    .line 71
    #@47
    .line 72
    :try_start_6
    new-instance v0, Lax/ac/a$a;

    .line 73
    #@49
    .line 74
    iget-object v1, p0, Lax/ac/a;->b:Lax/rc/e;

    .line 75
    #@4b
    .line 76
    invoke-interface {v1}, Lax/rc/e;->d()Ljava/lang/String;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object v1

    #@4f
    .line 80
    iget-object v2, p0, Lax/ac/a;->b:Lax/rc/e;

    .line 81
    #@51
    .line 82
    invoke-interface {v2}, Lax/rc/e;->c()Z

    .line 83
    .line 84
    #@54
    .line 85
    move-result v2

    #@55
    .line 86
    invoke-direct {v0, v1, v2}, Lax/ac/a$a;-><init>(Ljava/lang/String;Z)V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 87
    .line 88
    #@58
    .line 89
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    #@59
    .line 90
    invoke-virtual {p0}, Lax/ac/a;->f()V

    .line 91
    .line 92
    #@5c
    .line 93
    return-object v0

    #@5d
    .line 94
    :catch_1
    move-exception v0

    #@5e
    .line 95
    :try_start_8
    const-string v1, "AdvertisingIdClient"

    .line 96
    #@60
    .line 97
    const-string v2, "GMS remote exception "

    .line 98
    #@62
    .line 99
    invoke-static {v1, v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 100
    .line 101
    #@65
    .line 102
    new-instance v0, Ljava/io/IOException;

    .line 103
    #@67
    .line 104
    const-string v1, "Remote exception"

    .line 105
    #@69
    .line 106
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    #@6c
    .line 109
    throw v0

    #@6d
    .line 110
    :goto_2
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    #@6e
    .line 111
    throw v0
.end method

.method public final f()V
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/ac/a;->d:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    monitor-enter v0

    #@3
    .line 4
    :try_start_0
    iget-object v1, p0, Lax/ac/a;->e:Lax/ac/c;

    .line 5
    #@5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    #@7
    .line 8
    iget-object v1, v1, Lax/ac/c;->Y:Ljava/util/concurrent/CountDownLatch;

    .line 9
    #@9
    .line 10
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    #@c
    .line 13
    :try_start_1
    iget-object v1, p0, Lax/ac/a;->e:Lax/ac/c;

    .line 14
    #@e
    .line 15
    invoke-virtual {v1}, Ljava/lang/Thread;->join()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    .line 17
    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :catchall_0
    move-exception v1

    #@13
    .line 20
    goto :goto_1

    #@14
    .line 21
    :catch_0
    :cond_0
    :goto_0
    :try_start_2
    iget-wide v1, p0, Lax/ac/a;->g:J

    .line 22
    #@16
    .line 23
    const-wide/16 v3, 0x0

    .line 24
    #@18
    .line 25
    cmp-long v5, v1, v3

    .line 26
    #@1a
    .line 27
    if-lez v5, :cond_1

    .line 28
    #@1c
    .line 29
    new-instance v3, Lax/ac/c;

    .line 30
    #@1e
    .line 31
    invoke-direct {v3, p0, v1, v2}, Lax/ac/c;-><init>(Lax/ac/a;J)V

    .line 32
    .line 33
    #@21
    .line 34
    iput-object v3, p0, Lax/ac/a;->e:Lax/ac/c;

    .line 35
    #@23
    .line 36
    :cond_1
    monitor-exit v0

    #@24
    .line 37
    return-void

    #@25
    .line 38
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@26
    .line 39
    throw v1
.end method

.method public final finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Lax/ac/a;->b()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method
