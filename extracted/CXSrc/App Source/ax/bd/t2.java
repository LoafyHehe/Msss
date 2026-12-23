# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 7 registers

.class public final synthetic Lax/bd/t2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lax/bd/u2;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lax/bd/u2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/t2;->a:Lax/bd/u2;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/t2;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/t2;->a:Lax/bd/u2;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    iget-object v1, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 6
    #@6
    .line 7
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v2, p0, Lax/bd/t2;->b:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1, v2}, Lax/bd/v;->m0(Ljava/lang/String;)Lax/bd/d2;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    new-instance v3, Ljava/util/HashMap;

    .line 17
    #@11
    .line 18
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    #@14
    .line 21
    const-string v4, "platform"

    .line 22
    #@16
    .line 23
    const-string v5, "android"

    .line 24
    #@18
    .line 25
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    #@1b
    .line 28
    const-string v4, "package_name"

    .line 29
    #@1d
    .line 30
    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    #@20
    .line 33
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 34
    #@22
    .line 35
    check-cast v0, Lax/bd/d3;

    .line 36
    #@24
    .line 37
    iget-object v0, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 38
    #@26
    .line 39
    invoke-virtual {v0}, Lax/bd/l;->n()V

    .line 40
    .line 41
    #@29
    .line 42
    const-wide/32 v4, 0x1fbd0

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v0

    #@30
    .line 49
    const-string v2, "gmp_version"

    .line 50
    #@32
    .line 51
    invoke-virtual {v3, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    if-eqz v1, :cond_1

    .line 55
    #@37
    .line 56
    invoke-virtual {v1}, Lax/bd/d2;->N()Ljava/lang/String;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v0

    #@3b
    .line 60
    if-eqz v0, :cond_0

    .line 61
    #@3d
    .line 62
    const-string v2, "app_version"

    .line 63
    #@3f
    .line 64
    invoke-virtual {v3, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    #@42
    .line 67
    :cond_0
    invoke-virtual {v1}, Lax/bd/d2;->P()J

    .line 68
    .line 69
    #@45
    .line 70
    move-result-wide v4

    #@46
    .line 71
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v0

    #@4a
    .line 75
    const-string v2, "app_version_int"

    .line 76
    #@4c
    .line 77
    invoke-virtual {v3, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    #@4f
    .line 80
    invoke-virtual {v1}, Lax/bd/d2;->b()J

    .line 81
    .line 82
    #@52
    .line 83
    move-result-wide v0

    #@53
    .line 84
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v0

    #@57
    .line 88
    const-string v1, "dynamite_version"

    .line 89
    #@59
    .line 90
    invoke-virtual {v3, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    #@5c
    .line 93
    :cond_1
    return-object v3
.end method
