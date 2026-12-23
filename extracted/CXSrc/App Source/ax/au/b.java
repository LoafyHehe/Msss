# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 19 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/au/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/ag/f;
.implements Lax/k3/r;
.implements Lax/fd/a;


# direct methods
.method public static bridge synthetic e(Ljava/lang/Object;)Landroid/app/NotificationChannel;
    .locals 0

    #@0
    .line 1
    check-cast p0, Landroid/app/NotificationChannel;

    #@2
    return-object p0
.end method

.method public static bridge synthetic f(Ljava/lang/Object;)Landroid/media/AudioFocusRequest;
    .locals 0

    #@0
    .line 1
    check-cast p0, Landroid/media/AudioFocusRequest;

    #@2
    return-object p0
.end method

.method public static i(Lax/pa/j;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-static {v0}, Lax/r9/d;->d(Lax/r9/c;)Lax/r9/c;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    invoke-virtual {v0, p0}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    return-object p0
.end method

.method public static synthetic j(II)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(I)V

    #@5
    const-string p0, "serialized size must be non-negative, was "

    #@7
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@d
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@10
    move-result-object p0

    #@11
    new-instance p1, Ljava/lang/IllegalStateException;

    #@13
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@16
    throw p1
.end method

.method public static synthetic k(IJ)V
    .locals 3

    #@0
    .line 1
    new-instance v0, Ljava/io/IOException;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    const-string v2, "Content-Length ("

    #@6
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@9
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    #@c
    const-string p1, ") and stream length ("

    #@e
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@11
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@14
    const-string p0, ") disagree"

    #@16
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@1c
    move-result-object p0

    #@1d
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    #@20
    throw v0
.end method

.method public static synthetic l(ILjava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@b
    move-result-object p0

    #@c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@e
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@11
    throw p1
.end method

.method public static synthetic m(Ljava/lang/Object;ILjava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@e
    move-result-object p0

    #@f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@11
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@14
    throw p1
.end method

.method public static synthetic n(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@d
    move-result-object p0

    #@e
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@11
    throw v0
.end method

.method public static synthetic o(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/gp/z0;

    #@2
    invoke-direct {v0, p0}, Lax/gp/z0;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic p(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/io/IOException;

    #@2
    invoke-direct {v0, p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    #@5
    throw v0
.end method

.method public static synthetic q(Ljava/lang/StringBuilder;I)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@3
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@6
    move-result-object p0

    #@7
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    #@9
    invoke-direct {p1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    #@c
    throw p1
.end method

.method public static synthetic r(Ljava/lang/StringBuilder;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@3
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@6
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@9
    move-result-object p0

    #@a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@c
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@f
    throw p1
.end method

.method public static synthetic s(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/RuntimeException;

    #@2
    invoke-direct {v0, p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    #@5
    throw v0
.end method


# virtual methods
.method public a(Lax/h4/q$a;)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public b(I)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public c(Lax/fd/i;)Ljava/lang/Object;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p1}, Lax/fd/i;->l()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    #@6
    .line 7
    invoke-virtual {p1}, Lax/fd/i;->i()Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    check-cast p1, Lax/gg/d0;

    .line 12
    #@c
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    #@e
    .line 15
    const-string v1, "Crashlytics report successfully enqueued to DataTransport: "

    .line 16
    #@10
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {p1}, Lax/gg/d0;->c()Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v1

    #@17
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    sget-object v1, Lax/dg/f;->a:Lax/dg/f;

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, v0}, Lax/dg/f;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-virtual {p1}, Lax/gg/d0;->b()Ljava/io/File;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p1

    #@27
    .line 40
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v0

    #@2b
    .line 44
    if-eqz v0, :cond_0

    .line 45
    #@2d
    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    #@2f
    .line 48
    const-string v2, "Deleted report file: "

    .line 49
    #@31
    .line 50
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object p1

    #@38
    .line 57
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    #@3b
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p1

    #@3f
    .line 64
    invoke-virtual {v1, p1}, Lax/dg/f;->b(Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    goto :goto_0

    #@43
    .line 68
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 69
    #@45
    .line 70
    const-string v2, "Crashlytics could not delete report file: "

    .line 71
    #@47
    .line 72
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object p1

    #@4e
    .line 79
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    #@51
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object p1

    #@55
    .line 86
    const/4 v0, 0x0

    #@56
    .line 87
    invoke-virtual {v1, p1, v0}, Lax/dg/f;->d(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 88
    .line 89
    #@59
    .line 90
    :goto_0
    const/4 p1, 0x1

    #@5a
    .line 91
    goto :goto_1

    #@5b
    .line 92
    :cond_1
    invoke-virtual {p1}, Lax/fd/i;->h()Ljava/lang/Exception;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object p1

    #@5f
    .line 96
    const-string v0, "FirebaseCrashlytics"

    .line 97
    #@61
    .line 98
    const-string v1, "Crashlytics report could not be enqueued to DataTransport"

    .line 99
    #@63
    .line 100
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 101
    .line 102
    #@66
    .line 103
    const/4 p1, 0x0

    #@67
    .line 104
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object p1

    #@6b
    .line 108
    return-object p1
.end method

.method public d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    sget-object p1, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->c:Lax/ag/t;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/ag/t;->get()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    check-cast p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 8
    #@8
    .line 9
    return-object p1
.end method

.method public g(Z)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public h(Landroid/net/Uri;Ljava/util/Map;)[Lax/k3/n;
    .locals 0

    #@0
    .line 1
    invoke-static {}, Lax/e4/g;->e()[Lax/k3/n;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method
