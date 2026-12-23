# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 1 annotations • max 6 registers

.class public final Lax/ad/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/ad/a$a;
    }
.end annotation


# instance fields
.field public final a:Lax/xc/y2;


# direct methods
.method public constructor <init>(Lax/xc/y2;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/ad/a;->a:Lax/xc/y2;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lax/ad/a$a;)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/ad/a;->a:Lax/xc/y2;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/xc/y2;->c:Ljava/util/ArrayList;

    .line 4
    #@4
    .line 5
    monitor-enter v1

    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    :goto_0
    :try_start_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v3

    #@a
    .line 11
    if-ge v2, v3, :cond_1

    .line 12
    #@c
    .line 13
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v3

    #@10
    .line 17
    check-cast v3, Landroid/util/Pair;

    .line 18
    #@12
    .line 19
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v3

    #@18
    .line 25
    if-eqz v3, :cond_0

    .line 26
    #@1a
    .line 27
    const-string p1, "FA"

    .line 28
    #@1c
    .line 29
    const-string v0, "OnEventListener already registered."

    .line 30
    #@1e
    .line 31
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    #@21
    .line 34
    monitor-exit v1

    #@22
    .line 35
    return-void

    #@23
    .line 36
    :catchall_0
    move-exception p1

    #@24
    .line 37
    goto :goto_1

    #@25
    .line 38
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 39
    #@27
    .line 40
    goto :goto_0

    #@28
    .line 41
    :cond_1
    new-instance v2, Lax/xc/s2;

    .line 42
    #@2a
    .line 43
    invoke-direct {v2, p1}, Lax/xc/s2;-><init>(Lax/bd/p4;)V

    .line 44
    .line 45
    #@2d
    .line 46
    new-instance v3, Landroid/util/Pair;

    .line 47
    #@2f
    .line 48
    invoke-direct {v3, p1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    #@35
    .line 54
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@36
    .line 55
    iget-object p1, v0, Lax/xc/y2;->f:Lax/xc/f1;

    .line 56
    #@38
    .line 57
    if-eqz p1, :cond_2

    .line 58
    #@3a
    .line 59
    :try_start_1
    iget-object p1, v0, Lax/xc/y2;->f:Lax/xc/f1;

    .line 60
    #@3c
    .line 61
    invoke-interface {p1, v2}, Lax/xc/f1;->registerOnMeasurementEventListener(Lax/xc/o1;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Landroid/os/BadParcelableException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Landroid/os/NetworkOnMainThreadException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    #@3f
    .line 64
    return-void

    #@40
    .line 65
    :catch_0
    const-string p1, "FA"

    .line 66
    #@42
    .line 67
    const-string v1, "Failed to register event listener on calling thread. Trying again on the dynamite thread."

    .line 68
    #@44
    .line 69
    invoke-static {p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    #@47
    .line 72
    :cond_2
    new-instance p1, Lax/xc/p2;

    .line 73
    #@49
    .line 74
    invoke-direct {p1, v0, v2}, Lax/xc/p2;-><init>(Lax/xc/y2;Lax/xc/s2;)V

    .line 75
    .line 76
    #@4c
    .line 77
    invoke-virtual {v0, p1}, Lax/xc/y2;->c(Lax/xc/r2;)V

    .line 78
    .line 79
    #@4f
    .line 80
    return-void

    #@50
    .line 81
    :goto_1
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@51
    .line 82
    throw p1
.end method
