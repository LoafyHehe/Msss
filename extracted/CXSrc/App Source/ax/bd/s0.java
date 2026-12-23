# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 13 fields • 13 methods • 0 annotations • max 8 registers

.class public final synthetic Lax/bd/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final synthetic X:Lax/bd/s0;

.field public static final synthetic Y:Lax/bd/s0;

.field public static final synthetic Z:Lax/bd/s0;

.field public static final synthetic n0:Lax/bd/s0;

.field public static final synthetic o0:Lax/bd/s0;

.field public static final synthetic p0:Lax/bd/s0;

.field public static final synthetic q0:Lax/bd/s0;

.field public static r0:Lax/bd/s0;

.field public static s0:Ljava/lang/Boolean;

.field public static t0:Ljava/lang/Boolean;

.field public static u0:Ljava/lang/Boolean;

.field public static v0:Ljava/lang/Boolean;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/s0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/s0;->X:Lax/bd/s0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/s0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/s0;->Y:Lax/bd/s0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/s0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/s0;->Z:Lax/bd/s0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/s0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/s0;->n0:Lax/bd/s0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/s0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/s0;->o0:Lax/bd/s0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/s0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/s0;->p0:Lax/bd/s0;

    .line 48
    #@30
    .line 49
    new-instance v0, Lax/bd/s0;

    .line 50
    #@32
    .line 51
    const/4 v1, 0x6

    #@33
    .line 52
    invoke-direct {v0, v1}, Lax/bd/s0;-><init>(B)V

    .line 53
    .line 54
    #@36
    .line 55
    sput-object v0, Lax/bd/s0;->q0:Lax/bd/s0;

    .line 56
    #@38
    .line 57
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/s0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static final b([B)Ljava/util/LinkedHashSet;
    .locals 7

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    array-length v1, p0

    #@9
    .line 10
    if-nez v1, :cond_0

    .line 11
    #@b
    .line 12
    return-object v0

    #@c
    .line 13
    :cond_0
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 14
    #@e
    .line 15
    invoke-direct {v1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 16
    .line 17
    #@11
    .line 18
    :try_start_0
    new-instance p0, Ljava/io/ObjectInputStream;

    .line 19
    #@13
    .line 20
    invoke-direct {p0, v1}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    .line 22
    #@16
    .line 23
    :try_start_1
    invoke-virtual {p0}, Ljava/io/ObjectInputStream;->readInt()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v2

    #@1a
    .line 27
    const/4 v3, 0x0

    #@1b
    .line 28
    :goto_0
    if-ge v3, v2, :cond_1

    .line 29
    #@1d
    .line 30
    invoke-virtual {p0}, Ljava/io/ObjectInputStream;->readUTF()Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v4

    #@21
    .line 34
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v4

    #@25
    .line 38
    invoke-virtual {p0}, Ljava/io/ObjectInputStream;->readBoolean()Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result v5

    #@29
    .line 42
    new-instance v6, Lax/w5/c$a;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    #@2e
    .line 47
    invoke-direct {v6, v4, v5}, Lax/w5/c$a;-><init>(Landroid/net/Uri;Z)V

    .line 48
    .line 49
    #@31
    .line 50
    invoke-interface {v0, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    #@34
    .line 53
    add-int/lit8 v3, v3, 0x1

    .line 54
    #@36
    .line 55
    goto :goto_0

    #@37
    .line 56
    :catchall_0
    move-exception v2

    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_1
    sget-object v2, Lax/jp/m;->a:Lax/jp/m;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    #@3b
    .line 60
    :try_start_2
    invoke-virtual {p0}, Ljava/io/ObjectInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 61
    .line 62
    #@3e
    .line 63
    goto :goto_3

    #@3f
    .line 64
    :catchall_1
    move-exception p0

    #@40
    .line 65
    goto :goto_4

    #@41
    .line 66
    :catch_0
    move-exception p0

    #@42
    .line 67
    goto :goto_2

    #@43
    .line 68
    :goto_1
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    #@44
    .line 69
    :catchall_2
    move-exception v3

    #@45
    .line 70
    :try_start_4
    invoke-static {p0, v2}, Lax/a0/c;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    #@48
    .line 73
    throw v3
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    #@49
    .line 74
    :goto_2
    :try_start_5
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 75
    .line 76
    #@4c
    .line 77
    :goto_3
    sget-object p0, Lax/jp/m;->a:Lax/jp/m;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 78
    #@4e
    .line 79
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V

    .line 80
    .line 81
    #@51
    .line 82
    return-object v0

    #@52
    .line 83
    :goto_4
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    #@53
    .line 84
    :catchall_3
    move-exception v0

    #@54
    .line 85
    invoke-static {v1, p0}, Lax/a0/c;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 86
    .line 87
    #@57
    .line 88
    throw v0
.end method

.method public static final c(Landroid/view/View;)V
    .locals 3

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/y0/r0;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x0

    #@6
    .line 7
    invoke-direct {v0, p0, v1}, Lax/y0/r0;-><init>(Landroid/view/View;Lax/np/d;)V

    .line 8
    .line 9
    #@9
    .line 10
    new-instance p0, Lax/dq/f;

    .line 11
    #@b
    .line 12
    invoke-direct {p0}, Lax/dq/g;-><init>()V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v0, p0, p0}, Lax/pp/a;->j(Ljava/lang/Object;Lax/np/d;)Lax/np/d;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    iput-object v0, p0, Lax/dq/f;->Z:Lax/np/d;

    .line 20
    #@14
    .line 21
    :cond_0
    invoke-virtual {p0}, Lax/dq/f;->hasNext()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v0

    #@18
    .line 25
    if-eqz v0, :cond_2

    .line 26
    #@1a
    .line 27
    invoke-virtual {p0}, Lax/dq/f;->next()Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    check-cast v0, Landroid/view/View;

    .line 32
    #@20
    .line 33
    const v1, 0x7f0a03cb

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v2

    #@27
    .line 40
    check-cast v2, Lax/f1/b;

    .line 41
    #@29
    .line 42
    if-nez v2, :cond_1

    .line 43
    #@2b
    .line 44
    new-instance v2, Lax/f1/b;

    .line 45
    #@2d
    .line 46
    invoke-direct {v2}, Lax/f1/b;-><init>()V

    .line 47
    .line 48
    #@30
    .line 49
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 50
    .line 51
    #@33
    .line 52
    :cond_1
    iget-object v0, v2, Lax/f1/b;->a:Ljava/util/ArrayList;

    .line 53
    #@35
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    #@38
    .line 57
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v1

    #@3c
    .line 61
    add-int/lit8 v1, v1, -0x1

    .line 62
    #@3e
    .line 63
    :goto_0
    const/4 v2, -0x1

    #@3f
    .line 64
    if-ge v2, v1, :cond_0

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v2

    #@45
    .line 70
    check-cast v2, Lax/f1/a;

    .line 71
    #@47
    .line 72
    invoke-interface {v2}, Lax/f1/a;->a()V

    .line 73
    .line 74
    #@4a
    .line 75
    add-int/lit8 v1, v1, -0x1

    .line 76
    #@4c
    .line 77
    goto :goto_0

    #@4d
    .line 78
    :cond_2
    return-void
.end method

.method public static final d(Lax/np/d;)Lax/gq/h;
    .locals 2

    #@0
    .line 1
    instance-of v0, p0, Lax/lq/i;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    new-instance v0, Lax/gq/h;

    .line 6
    #@6
    .line 7
    const/4 v1, 0x1

    #@7
    .line 8
    invoke-direct {v0, v1, p0}, Lax/gq/h;-><init>(ILax/np/d;)V

    .line 9
    .line 10
    #@a
    .line 11
    return-object v0

    #@b
    .line 12
    :cond_0
    move-object v0, p0

    #@c
    .line 13
    check-cast v0, Lax/lq/i;

    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Lax/lq/i;->o()Lax/gq/h;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    if-eqz v0, :cond_3

    .line 20
    #@14
    .line 21
    invoke-virtual {v0}, Lax/gq/h;->F()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v1

    #@18
    .line 25
    if-eqz v1, :cond_1

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_1
    const/4 v0, 0x0

    #@1c
    .line 29
    :goto_0
    if-nez v0, :cond_2

    .line 30
    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_2
    return-object v0

    #@20
    .line 33
    :cond_3
    :goto_1
    new-instance v0, Lax/gq/h;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x2

    #@23
    .line 36
    invoke-direct {v0, v1, p0}, Lax/gq/h;-><init>(ILax/np/d;)V

    .line 37
    .line 38
    #@26
    .line 39
    return-object v0
.end method

.method public static final e(Lax/np/f;Ljava/lang/Throwable;)V
    .locals 4

    #@0
    .line 1
    sget-object v0, Lax/lq/g;->a:Ljava/util/List;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_1

    .line 12
    #@c
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v1

    #@10
    .line 17
    check-cast v1, Lax/gq/z;

    .line 18
    #@12
    .line 19
    :try_start_0
    invoke-interface {v1, p1}, Lax/gq/z;->O(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :catchall_0
    move-exception v1

    #@17
    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    #@19
    .line 26
    move-object v2, p1

    #@1a
    .line 27
    goto :goto_1

    #@1b
    .line 28
    :cond_0
    new-instance v2, Ljava/lang/RuntimeException;

    .line 29
    #@1d
    .line 30
    const-string v3, "Exception while trying to handle coroutine exception"

    .line 31
    #@1f
    .line 32
    invoke-direct {v2, v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    #@22
    .line 35
    invoke-static {v2, p1}, Lax/bd/q0;->b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    #@25
    .line 38
    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v1

    #@29
    .line 42
    invoke-virtual {v1}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v3

    #@2d
    .line 46
    invoke-interface {v3, v1, v2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_1
    :try_start_1
    new-instance v0, Lax/lq/h;

    .line 51
    #@33
    .line 52
    invoke-direct {v0, p0}, Lax/lq/h;-><init>(Lax/np/f;)V

    .line 53
    .line 54
    #@36
    .line 55
    invoke-static {p1, v0}, Lax/bd/q0;->b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 56
    .line 57
    #@39
    .line 58
    :catchall_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object p0

    #@3d
    .line 62
    invoke-virtual {p0}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v0

    #@41
    .line 66
    invoke-interface {v0, p0, p1}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    #@44
    .line 69
    return-void
.end method

.method public static final f(I)Lax/w5/a;
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    const/4 v0, 0x1

    #@3
    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    #@5
    .line 6
    sget-object p0, Lax/w5/a;->X:Lax/w5/a;

    .line 7
    #@7
    .line 8
    return-object p0

    #@8
    .line 9
    :cond_0
    const-string v0, "Could not convert "

    .line 10
    #@a
    .line 11
    const-string v1, " to BackoffPolicy"

    .line 12
    #@c
    .line 13
    invoke-static {v0, p0, v1}, Lax/bg/u;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p0

    #@10
    .line 17
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    const/4 p0, 0x0

    #@14
    .line 21
    return-object p0

    #@15
    .line 22
    :cond_1
    sget-object p0, Lax/w5/a;->q:Lax/w5/a;

    .line 23
    #@17
    .line 24
    return-object p0
.end method

.method public static final g(I)Lax/w5/h;
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_5

    .line 2
    #@2
    .line 3
    const/4 v0, 0x1

    #@3
    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    #@5
    .line 6
    const/4 v0, 0x2

    #@6
    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    #@8
    .line 9
    const/4 v0, 0x3

    #@9
    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    #@b
    .line 12
    const/4 v0, 0x4

    #@c
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    #@e
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    #@10
    .line 17
    const/16 v1, 0x1e

    .line 18
    #@12
    .line 19
    if-lt v0, v1, :cond_0

    .line 20
    #@14
    .line 21
    const/4 v0, 0x5

    #@15
    .line 22
    if-ne p0, v0, :cond_0

    .line 23
    #@17
    .line 24
    sget-object p0, Lax/w5/h;->o0:Lax/w5/h;

    .line 25
    #@19
    .line 26
    return-object p0

    #@1a
    .line 27
    :cond_0
    const-string v0, "Could not convert "

    .line 28
    #@1c
    .line 29
    const-string v1, " to NetworkType"

    .line 30
    #@1e
    .line 31
    invoke-static {v0, p0, v1}, Lax/bg/u;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p0

    #@22
    .line 35
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    #@25
    .line 38
    const/4 p0, 0x0

    #@26
    .line 39
    return-object p0

    #@27
    .line 40
    :cond_1
    sget-object p0, Lax/w5/h;->n0:Lax/w5/h;

    .line 41
    #@29
    .line 42
    return-object p0

    #@2a
    .line 43
    :cond_2
    sget-object p0, Lax/w5/h;->Z:Lax/w5/h;

    .line 44
    #@2c
    .line 45
    return-object p0

    #@2d
    .line 46
    :cond_3
    sget-object p0, Lax/w5/h;->Y:Lax/w5/h;

    .line 47
    #@2f
    .line 48
    return-object p0

    #@30
    .line 49
    :cond_4
    sget-object p0, Lax/w5/h;->X:Lax/w5/h;

    .line 50
    #@32
    .line 51
    return-object p0

    #@33
    .line 52
    :cond_5
    sget-object p0, Lax/w5/h;->q:Lax/w5/h;

    .line 53
    #@35
    .line 54
    return-object p0
.end method

.method public static final h(I)Lax/w5/k;
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_1

    .line 2
    #@2
    .line 3
    const/4 v0, 0x1

    #@3
    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    #@5
    .line 6
    sget-object p0, Lax/w5/k;->X:Lax/w5/k;

    .line 7
    #@7
    .line 8
    return-object p0

    #@8
    .line 9
    :cond_0
    const-string v0, "Could not convert "

    .line 10
    #@a
    .line 11
    const-string v1, " to OutOfQuotaPolicy"

    .line 12
    #@c
    .line 13
    invoke-static {v0, p0, v1}, Lax/bg/u;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p0

    #@10
    .line 17
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    const/4 p0, 0x0

    #@14
    .line 21
    return-object p0

    #@15
    .line 22
    :cond_1
    sget-object p0, Lax/w5/k;->q:Lax/w5/k;

    .line 23
    #@17
    .line 24
    return-object p0
.end method

.method public static final i(I)Lax/w5/l;
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_5

    .line 2
    #@2
    .line 3
    const/4 v0, 0x1

    #@3
    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    #@5
    .line 6
    const/4 v0, 0x2

    #@6
    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    #@8
    .line 9
    const/4 v0, 0x3

    #@9
    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    #@b
    .line 12
    const/4 v0, 0x4

    #@c
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    #@e
    .line 15
    const/4 v0, 0x5

    #@f
    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    #@11
    .line 18
    sget-object p0, Lax/w5/l;->o0:Lax/w5/l;

    .line 19
    #@13
    .line 20
    return-object p0

    #@14
    .line 21
    :cond_0
    const-string v0, "Could not convert "

    .line 22
    #@16
    .line 23
    const-string v1, " to State"

    .line 24
    #@18
    .line 25
    invoke-static {v0, p0, v1}, Lax/bg/u;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p0

    #@1c
    .line 29
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    const/4 p0, 0x0

    #@20
    .line 33
    return-object p0

    #@21
    .line 34
    :cond_1
    sget-object p0, Lax/w5/l;->n0:Lax/w5/l;

    .line 35
    #@23
    .line 36
    return-object p0

    #@24
    .line 37
    :cond_2
    sget-object p0, Lax/w5/l;->Z:Lax/w5/l;

    .line 38
    #@26
    .line 39
    return-object p0

    #@27
    .line 40
    :cond_3
    sget-object p0, Lax/w5/l;->Y:Lax/w5/l;

    .line 41
    #@29
    .line 42
    return-object p0

    #@2a
    .line 43
    :cond_4
    sget-object p0, Lax/w5/l;->X:Lax/w5/l;

    .line 44
    #@2c
    .line 45
    return-object p0

    #@2d
    .line 46
    :cond_5
    sget-object p0, Lax/w5/l;->q:Lax/w5/l;

    .line 47
    #@2f
    .line 48
    return-object p0
.end method

.method public static j(Landroid/content/Context;)Z
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    sget-object v1, Lax/bd/s0;->s0:Ljava/lang/Boolean;

    .line 6
    #@6
    .line 7
    if-nez v1, :cond_0

    .line 8
    #@8
    .line 9
    const-string v1, "android.hardware.type.watch"

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v0

    #@e
    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v1

    #@12
    .line 19
    sput-object v1, Lax/bd/s0;->s0:Ljava/lang/Boolean;

    .line 20
    #@14
    .line 21
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v0

    #@18
    .line 25
    if-eqz v0, :cond_1

    .line 26
    #@1a
    .line 27
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    #@1c
    .line 29
    const/16 v1, 0x18

    .line 30
    #@1e
    .line 31
    if-lt v0, v1, :cond_3

    .line 32
    #@20
    .line 33
    :cond_1
    sget-object v0, Lax/bd/s0;->t0:Ljava/lang/Boolean;

    .line 34
    #@22
    .line 35
    if-nez v0, :cond_2

    .line 36
    #@24
    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p0

    #@28
    .line 41
    const-string v0, "cn.google"

    .line 42
    #@2a
    .line 43
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result p0

    #@2e
    .line 47
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v0

    #@32
    .line 51
    sput-object v0, Lax/bd/s0;->t0:Ljava/lang/Boolean;

    .line 52
    #@34
    .line 53
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    #@37
    .line 56
    move-result p0

    #@38
    .line 57
    if-eqz p0, :cond_4

    .line 58
    #@3a
    .line 59
    invoke-static {}, Lax/nc/e;->a()Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result p0

    #@3e
    .line 63
    if-eqz p0, :cond_3

    .line 64
    #@40
    .line 65
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 66
    #@42
    .line 67
    const/16 v0, 0x1e

    .line 68
    #@44
    .line 69
    if-lt p0, v0, :cond_4

    .line 70
    #@46
    .line 71
    :cond_3
    const/4 p0, 0x1

    #@47
    .line 72
    return p0

    #@48
    .line 73
    :cond_4
    const/4 p0, 0x0

    #@49
    .line 74
    return p0
.end method

.method public static final k(Lax/w5/l;)I
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 5
    .line 6
    #@6
    .line 7
    move-result p0

    #@7
    .line 8
    if-eqz p0, :cond_2

    .line 9
    #@9
    .line 10
    const/4 v0, 0x1

    #@a
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    #@c
    .line 13
    const/4 v0, 0x2

    #@d
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    #@f
    .line 16
    const/4 v0, 0x3

    #@10
    .line 17
    if-eq p0, v0, :cond_1

    .line 18
    #@12
    .line 19
    const/4 v0, 0x4

    #@13
    .line 20
    if-eq p0, v0, :cond_1

    .line 21
    #@15
    .line 22
    const/4 v0, 0x5

    #@16
    .line 23
    if-ne p0, v0, :cond_0

    .line 24
    #@18
    .line 25
    return v0

    #@19
    .line 26
    :cond_0
    new-instance p0, Lax/jp/f;

    .line 27
    #@1b
    .line 28
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 29
    .line 30
    #@1e
    .line 31
    throw p0

    #@1f
    .line 32
    :cond_1
    return v0

    #@20
    .line 33
    :cond_2
    const/4 p0, 0x0

    #@21
    .line 34
    return p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/s0;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v0, Lax/xc/sc;->X:Lax/xc/sc;

    .line 7
    #@7
    .line 8
    iget-object v0, v0, Lax/xc/sc;->q:Lax/mf/u;

    .line 9
    #@9
    .line 10
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    check-cast v0, Lax/xc/uc;

    .line 15
    #@f
    .line 16
    invoke-interface {v0}, Lax/xc/uc;->a()Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v0

    #@13
    .line 20
    new-instance v1, Ljava/lang/Boolean;

    .line 21
    #@15
    .line 22
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 23
    .line 24
    #@18
    .line 25
    return-object v1

    #@19
    .line 26
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 27
    #@1b
    .line 28
    sget-object v0, Lax/xc/od;->X:Lax/xc/od;

    .line 29
    #@1d
    .line 30
    iget-object v0, v0, Lax/xc/od;->q:Lax/mf/u;

    .line 31
    #@1f
    .line 32
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v0

    #@23
    .line 36
    check-cast v0, Lax/xc/pd;

    .line 37
    #@25
    .line 38
    invoke-interface {v0}, Lax/xc/pd;->b()Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result v0

    #@29
    .line 42
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v0

    #@2d
    .line 46
    return-object v0

    #@2e
    .line 47
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 48
    #@30
    .line 49
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 50
    #@32
    .line 51
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    invoke-interface {v0}, Lax/xc/rb;->z()J

    .line 56
    .line 57
    #@39
    .line 58
    move-result-wide v0

    #@3a
    .line 59
    long-to-int v1, v0

    #@3b
    .line 60
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v0

    #@3f
    .line 64
    return-object v0

    #@40
    .line 65
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 66
    #@42
    .line 67
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 68
    #@44
    .line 69
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v0

    #@48
    .line 73
    invoke-interface {v0}, Lax/xc/rb;->d0()J

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-wide v0

    #@4c
    .line 77
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v0

    #@50
    .line 81
    return-object v0

    #@51
    .line 82
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 83
    #@53
    .line 84
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 85
    #@55
    .line 86
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v0

    #@59
    .line 90
    invoke-interface {v0}, Lax/xc/rb;->p()J

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-wide v0

    #@5d
    .line 94
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v0

    #@61
    .line 98
    return-object v0

    #@62
    .line 99
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 100
    #@64
    .line 101
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 102
    #@66
    .line 103
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object v0

    #@6a
    .line 107
    invoke-interface {v0}, Lax/xc/rb;->o0()J

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-wide v0

    #@6e
    .line 111
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v0

    #@72
    .line 115
    return-object v0

    #@73
    .line 116
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 117
    #@75
    .line 118
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 119
    #@77
    .line 120
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v0

    #@7b
    .line 124
    invoke-interface {v0}, Lax/xc/rb;->x()J

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-wide v0

    #@7f
    .line 128
    long-to-int v1, v0

    #@80
    .line 129
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v0

    #@84
    .line 133
    return-object v0

    #@85
    .line 134
    nop

    #@86
    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
