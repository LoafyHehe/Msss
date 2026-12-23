# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/o2;
.super Lax/a0/k;
.source "SourceFile"


# instance fields
.field public final synthetic j:Lax/bd/u2;


# direct methods
.method public constructor <init>(Lax/bd/u2;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/o2;->j:Lax/bd/u2;

    .line 2
    #@2
    .line 3
    const/16 p1, 0x14

    .line 4
    #@4
    .line 5
    invoke-direct {p0, p1}, Lax/a0/k;-><init>(I)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v0, p0, Lax/bd/o2;->j:Lax/bd/u2;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Lax/bd/n8;->j()V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 12
    .line 13
    #@d
    .line 14
    iget-object v1, v0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 15
    #@f
    .line 16
    iget-object v1, v1, Lax/bd/b9;->Y:Lax/bd/v;

    .line 17
    #@11
    .line 18
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {v1, p1}, Lax/bd/v;->q0(Ljava/lang/String;)Lax/bd/q;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1

    #@18
    .line 25
    if-nez v1, :cond_0

    .line 26
    #@1a
    .line 27
    const/4 p1, 0x0

    #@1b
    .line 28
    return-object p1

    #@1c
    .line 29
    :cond_0
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 30
    #@1e
    .line 31
    check-cast v2, Lax/bd/d3;

    .line 32
    #@20
    .line 33
    iget-object v2, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 34
    #@22
    .line 35
    invoke-static {v2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 36
    .line 37
    #@25
    .line 38
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 39
    #@27
    .line 40
    const-string v3, "Populate EES config from database on cache miss. appId"

    .line 41
    #@29
    .line 42
    invoke-virtual {v2, p1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    #@2c
    .line 45
    iget-object v1, v1, Lax/bd/q;->a:[B

    .line 46
    #@2e
    .line 47
    invoke-virtual {v0, p1, v1}, Lax/bd/u2;->r(Ljava/lang/String;[B)Lax/xc/f4;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v1

    #@32
    .line 51
    invoke-virtual {v0, p1, v1}, Lax/bd/u2;->q(Ljava/lang/String;Lax/xc/f4;)V

    .line 52
    .line 53
    #@35
    .line 54
    iget-object v0, v0, Lax/bd/u2;->s0:Lax/bd/o2;

    .line 55
    #@37
    .line 56
    invoke-virtual {v0}, Lax/a0/k;->h()Ljava/util/Map;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v0

    #@3b
    .line 60
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p1

    #@3f
    .line 64
    check-cast p1, Lax/xc/s0;

    .line 65
    #@41
    .line 66
    return-object p1
.end method
