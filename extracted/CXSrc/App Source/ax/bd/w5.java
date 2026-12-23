# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 10 registers

.class public final synthetic Lax/bd/w5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lax/bd/z5;


# direct methods
.method public synthetic constructor <init>(Lax/bd/z5;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/w5;->q:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w5;->q:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v1, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v2, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 11
    #@b
    .line 12
    iget-object v3, v1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 13
    #@d
    .line 14
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 15
    .line 16
    #@10
    .line 17
    iget-object v4, v2, Lax/bd/k2;->C0:Lax/bd/f2;

    .line 18
    #@12
    .line 19
    invoke-virtual {v4}, Lax/bd/f2;->a()Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v5

    #@16
    .line 23
    if-nez v5, :cond_2

    .line 24
    #@18
    .line 25
    iget-object v2, v2, Lax/bd/k2;->D0:Lax/bd/h2;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v2}, Lax/bd/h2;->a()J

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-wide v5

    #@1e
    .line 31
    const-wide/16 v7, 0x1

    .line 32
    #@20
    .line 33
    add-long/2addr v7, v5

    #@21
    .line 34
    invoke-virtual {v2, v7, v8}, Lax/bd/h2;->b(J)V

    .line 35
    .line 36
    #@24
    .line 37
    const-wide/16 v7, 0x5

    .line 38
    #@26
    .line 39
    cmp-long v2, v5, v7

    .line 40
    #@28
    .line 41
    if-ltz v2, :cond_0

    .line 42
    #@2a
    .line 43
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 44
    .line 45
    #@2d
    .line 46
    iget-object v0, v3, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 47
    #@2f
    .line 48
    const-string v1, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries."

    .line 49
    #@31
    .line 50
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 51
    .line 52
    #@34
    .line 53
    const/4 v0, 0x1

    #@35
    .line 54
    invoke-virtual {v4, v0}, Lax/bd/f2;->b(Z)V

    .line 55
    .line 56
    #@38
    .line 57
    return-void

    #@39
    .line 58
    :cond_0
    iget-object v2, v0, Lax/bd/z5;->C0:Lax/bd/e5;

    .line 59
    #@3b
    .line 60
    if-nez v2, :cond_1

    .line 61
    #@3d
    .line 62
    new-instance v2, Lax/bd/e5;

    .line 63
    #@3f
    .line 64
    const/4 v3, 0x0

    #@40
    .line 65
    invoke-direct {v2, v0, v1, v3}, Lax/bd/e5;-><init>(Lax/bd/d1;Lax/bd/h4;B)V

    .line 66
    .line 67
    #@43
    .line 68
    iput-object v2, v0, Lax/bd/z5;->C0:Lax/bd/e5;

    .line 69
    #@45
    .line 70
    :cond_1
    const-wide/16 v0, 0x0

    .line 71
    #@47
    .line 72
    invoke-virtual {v2, v0, v1}, Lax/bd/y;->b(J)V

    .line 73
    .line 74
    #@4a
    .line 75
    return-void

    #@4b
    .line 76
    :cond_2
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 77
    .line 78
    #@4e
    .line 79
    iget-object v0, v3, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 80
    #@50
    .line 81
    const-string v1, "Deferred Deep Link already retrieved. Not fetching again."

    .line 82
    #@52
    .line 83
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 84
    .line 85
    #@55
    .line 86
    return-void
.end method
