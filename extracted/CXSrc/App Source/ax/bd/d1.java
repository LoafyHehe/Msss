# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 0 annotations • max 3 registers

.class public abstract Lax/bd/d1;
.super Lax/bd/x0;
.source "SourceFile"


# instance fields
.field public X:Z


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/f4;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast p1, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget v0, p1, Lax/bd/d3;->J0:I

    .line 9
    #@9
    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    #@b
    .line 12
    iput v0, p1, Lax/bd/d3;->J0:I

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final j()V
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/d1;->X:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    return-void

    #@5
    .line 6
    :cond_0
    const-string v0, "Not initialized"

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public final k()V
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/d1;->X:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_1

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Lax/bd/d1;->l()Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    if-nez v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast v0, Lax/bd/d3;

    .line 14
    #@e
    .line 15
    iget-object v0, v0, Lax/bd/d3;->L0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 18
    .line 19
    #@13
    .line 20
    const/4 v0, 0x1

    #@14
    .line 21
    iput-boolean v0, p0, Lax/bd/d1;->X:Z

    .line 22
    #@16
    .line 23
    :cond_0
    return-void

    #@17
    .line 24
    :cond_1
    const-string v0, "Can\'t initialize twice"

    .line 25
    #@19
    .line 26
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void
.end method

.method public l()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method
