# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/b2/r;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/b2/r;->a:Ljava/util/LinkedHashMap;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/b2/r;->a:Ljava/util/LinkedHashMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-eqz v1, :cond_4

    .line 16
    #@10
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v1

    #@14
    .line 21
    check-cast v1, Lax/b2/q;

    .line 22
    #@16
    .line 23
    const/4 v2, 0x1

    #@17
    .line 24
    iput-boolean v2, v1, Lax/b2/q;->c:Z

    .line 25
    #@19
    .line 26
    iget-object v2, v1, Lax/b2/q;->a:Ljava/util/HashMap;

    .line 27
    #@1b
    .line 28
    if-eqz v2, :cond_1

    .line 29
    #@1d
    .line 30
    monitor-enter v2

    #@1e
    .line 31
    :try_start_0
    iget-object v3, v1, Lax/b2/q;->a:Ljava/util/HashMap;

    .line 32
    #@20
    .line 33
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v3

    #@24
    .line 37
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v3

    #@28
    .line 41
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v4

    #@2c
    .line 45
    if-eqz v4, :cond_0

    .line 46
    #@2e
    .line 47
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v4

    #@32
    .line 51
    invoke-static {v4}, Lax/b2/q;->a(Ljava/lang/Object;)V

    .line 52
    .line 53
    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :catchall_0
    move-exception v0

    #@37
    .line 56
    goto :goto_2

    #@38
    .line 57
    :cond_0
    monitor-exit v2

    #@39
    .line 58
    goto :goto_3

    #@3a
    .line 59
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@3b
    .line 60
    throw v0

    #@3c
    .line 61
    :cond_1
    :goto_3
    iget-object v2, v1, Lax/b2/q;->b:Ljava/util/LinkedHashSet;

    .line 62
    #@3e
    .line 63
    if-eqz v2, :cond_3

    .line 64
    #@40
    .line 65
    monitor-enter v2

    #@41
    .line 66
    :try_start_1
    iget-object v3, v1, Lax/b2/q;->b:Ljava/util/LinkedHashSet;

    .line 67
    #@43
    .line 68
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v3

    #@47
    .line 72
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    #@4a
    .line 75
    move-result v4

    #@4b
    .line 76
    if-eqz v4, :cond_2

    .line 77
    #@4d
    .line 78
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v4

    #@51
    .line 82
    check-cast v4, Ljava/io/Closeable;

    .line 83
    #@53
    .line 84
    invoke-static {v4}, Lax/b2/q;->a(Ljava/lang/Object;)V

    .line 85
    .line 86
    #@56
    .line 87
    goto :goto_4

    #@57
    .line 88
    :catchall_1
    move-exception v0

    #@58
    .line 89
    goto :goto_5

    #@59
    .line 90
    :cond_2
    monitor-exit v2

    #@5a
    .line 91
    goto :goto_6

    #@5b
    .line 92
    :goto_5
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@5c
    .line 93
    throw v0

    #@5d
    .line 94
    :cond_3
    :goto_6
    invoke-virtual {v1}, Lax/b2/q;->b()V

    .line 95
    .line 96
    #@60
    .line 97
    goto :goto_0

    #@61
    .line 98
    :cond_4
    iget-object v0, p0, Lax/b2/r;->a:Ljava/util/LinkedHashMap;

    .line 99
    #@63
    .line 100
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 101
    .line 102
    #@66
    .line 103
    return-void
.end method
