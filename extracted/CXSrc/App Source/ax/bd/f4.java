# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 14 methods • 0 annotations • max 7 registers

.class public Lax/bd/f4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/h4;
.implements Lax/zo/a;
.implements Lax/wc/q0;


# instance fields
.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    #@0
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 18
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    #@5
    const/4 v1, 0x0

    #@6
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    #@9
    iput-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@b
    return-void
.end method

.method public constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    #@6
    iput-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@8
    return-void
.end method

.method public constructor <init>(Lax/mg/g;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    #@5
    .line 6
    iget-object p1, p1, Lax/mg/g;->c:Ljava/io/File;

    .line 7
    #@7
    .line 8
    const-string v1, "com.crashlytics.settings.json"

    .line 9
    #@9
    .line 10
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    iput-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 19
    iput-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    #@0
    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 21
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    #@5
    invoke-direct {v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    #@8
    iput-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    #@a
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 3

    #@0
    .line 1
    sget-object v0, Lax/wc/a0;->b:Lax/wc/z;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/bd/j0;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    #@5
    .line 6
    new-instance v1, Lax/wc/o;

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    check-cast v2, Lax/sc/w;

    .line 11
    #@b
    .line 12
    invoke-direct {v1, v2, v0}, Lax/wc/o;-><init>(Lax/sc/w;Ljava/util/concurrent/Executor;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-object v1
.end method

.method public b()Lax/bd/w1;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    throw v0
.end method

.method public c()Lax/bd/z2;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    throw v0
.end method

.method public d()Lax/a0/c;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    throw v0
.end method

.method public f()Landroid/content/Context;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    throw v0
.end method

.method public g()Lax/nc/c;
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    throw v0
.end method

.method public get()Ljava/lang/Object;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/oh/b;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/oh/b;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    new-instance v1, Lax/j1/a;

    .line 13
    #@d
    .line 14
    sget-object v2, Lax/lh/r;->q:Lax/lh/r;

    .line 15
    #@f
    .line 16
    invoke-direct {v1, v2}, Lax/j1/a;-><init>(Lax/wp/l;)V

    .line 17
    .line 18
    #@12
    .line 19
    new-instance v2, Lax/lh/s;

    .line 20
    #@14
    .line 21
    invoke-direct {v2, v0}, Lax/lh/s;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-static {v1, v2}, Lax/m1/e;->a(Lax/j1/a;Lax/wp/a;)Lax/m1/c;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v0

    #@1b
    .line 28
    return-object v0
.end method

.method public h()Lorg/json/JSONObject;
    .locals 6

    #@0
    .line 1
    const-string v0, "Error while closing settings cache file."

    .line 2
    #@2
    .line 3
    const-string v1, "FirebaseCrashlytics"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x3

    #@5
    .line 6
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    #@8
    .line 9
    move-result v2

    #@9
    .line 10
    const/4 v3, 0x0

    #@a
    .line 11
    if-eqz v2, :cond_0

    .line 12
    #@c
    .line 13
    const-string v2, "Checking for cached settings..."

    .line 14
    #@e
    .line 15
    invoke-static {v1, v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    #@11
    .line 18
    :cond_0
    :try_start_0
    iget-object v2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    check-cast v2, Ljava/io/File;

    .line 21
    #@15
    .line 22
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v4

    #@19
    .line 26
    if-eqz v4, :cond_1

    .line 27
    #@1b
    .line 28
    new-instance v4, Ljava/io/FileInputStream;

    .line 29
    #@1d
    .line 30
    invoke-direct {v4, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    #@20
    .line 33
    :try_start_1
    invoke-static {v4}, Lax/gg/g;->i(Ljava/io/FileInputStream;)Ljava/lang/String;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v2

    #@24
    .line 37
    new-instance v5, Lorg/json/JSONObject;

    .line 38
    #@26
    .line 39
    invoke-direct {v5, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    #@29
    .line 42
    move-object v3, v4

    #@2a
    .line 43
    goto :goto_0

    #@2b
    .line 44
    :catchall_0
    move-exception v1

    #@2c
    .line 45
    move-object v3, v4

    #@2d
    .line 46
    goto :goto_2

    #@2e
    .line 47
    :catch_0
    move-exception v2

    #@2f
    .line 48
    goto :goto_1

    #@30
    .line 49
    :catchall_1
    move-exception v1

    #@31
    .line 50
    goto :goto_2

    #@32
    .line 51
    :catch_1
    move-exception v2

    #@33
    .line 52
    move-object v4, v3

    #@34
    .line 53
    goto :goto_1

    #@35
    .line 54
    :cond_1
    :try_start_2
    const-string v2, "Settings file does not exist."

    .line 55
    #@37
    .line 56
    const/4 v4, 0x2

    #@38
    .line 57
    invoke-static {v1, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v4

    #@3c
    .line 61
    if-eqz v4, :cond_2

    .line 62
    #@3e
    .line 63
    invoke-static {v1, v2, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    .line 65
    #@41
    .line 66
    :cond_2
    move-object v5, v3

    #@42
    .line 67
    :goto_0
    invoke-static {v3, v0}, Lax/gg/g;->b(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    return-object v5

    #@46
    .line 71
    :goto_1
    :try_start_3
    const-string v5, "Failed to fetch cached settings"

    .line 72
    #@48
    .line 73
    invoke-static {v1, v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    .line 75
    #@4b
    .line 76
    invoke-static {v4, v0}, Lax/gg/g;->b(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 77
    .line 78
    #@4e
    .line 79
    return-object v3

    #@4f
    .line 80
    :goto_2
    invoke-static {v3, v0}, Lax/gg/g;->b(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    throw v1
.end method

.method public i()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 6
    #@6
    .line 7
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/bd/z2;->i()V

    .line 11
    .line 12
    #@c
    .line 13
    return-void
.end method
