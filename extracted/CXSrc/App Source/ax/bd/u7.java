# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/u7;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:Lax/bd/v7;


# direct methods
.method public constructor <init>(Lax/bd/v7;Lax/bd/h4;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/u7;->e:Lax/bd/v7;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u7;->e:Lax/bd/v7;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/v7;->d:Lax/bd/x7;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v1, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    check-cast v1, Lax/bd/d3;

    .line 11
    #@b
    .line 12
    iget-object v2, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 13
    #@d
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    #@10
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide v2

    #@14
    .line 21
    const/4 v4, 0x0

    #@15
    .line 22
    invoke-virtual {v0, v2, v3, v4, v4}, Lax/bd/v7;->a(JZZ)Z

    .line 23
    .line 24
    #@18
    .line 25
    iget-object v0, v1, Lax/bd/d3;->w0:Lax/bd/v0;

    .line 26
    #@1a
    .line 27
    invoke-static {v0}, Lax/bd/d3;->j(Lax/bd/x0;)V

    .line 28
    .line 29
    #@1d
    .line 30
    iget-object v1, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    #@22
    .line 35
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 36
    .line 37
    #@25
    .line 38
    move-result-wide v1

    #@26
    .line 39
    invoke-virtual {v0, v1, v2}, Lax/bd/v0;->l(J)V

    .line 40
    .line 41
    #@29
    .line 42
    return-void
.end method
