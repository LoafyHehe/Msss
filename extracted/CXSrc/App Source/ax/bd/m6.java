# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 5 registers

.class public final Lax/bd/m6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/d1;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Lax/bd/k7;)V
    .locals 1

    #@0
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bd/m6;->q:B

    #@3
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bd/m6;->X:Lax/bd/d1;

    #@8
    return-void
.end method

.method public constructor <init>(Lax/bd/q6;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/m6;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/bd/m6;->X:Lax/bd/d1;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/m6;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/m6;->X:Lax/bd/d1;

    .line 4
    #@4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    #@7
    .line 8
    check-cast v1, Lax/bd/k7;

    .line 9
    #@9
    .line 10
    iget-object v0, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v0, Lax/bd/d3;

    .line 13
    #@d
    .line 14
    iget-object v2, v1, Lax/bd/k7;->Z:Lax/bd/e1;

    .line 15
    #@f
    .line 16
    if-nez v2, :cond_0

    .line 17
    #@11
    .line 18
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 19
    #@13
    .line 20
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 24
    #@18
    .line 25
    const-string v1, "Failed to send Dma consent settings to service"

    .line 26
    #@1a
    .line 27
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 28
    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_0
    const/4 v3, 0x0

    #@1f
    .line 32
    :try_start_0
    invoke-virtual {v1, v3}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v3

    #@23
    .line 36
    invoke-interface {v2, v3}, Lax/bd/e1;->l0(Lax/bd/l9;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {v1}, Lax/bd/k7;->v()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :catch_0
    move-exception v1

    #@2b
    .line 44
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 45
    #@2d
    .line 46
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 47
    .line 48
    #@30
    .line 49
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 50
    #@32
    .line 51
    const-string v2, "Failed to send Dma consent settings to the service"

    .line 52
    #@34
    .line 53
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    #@37
    .line 56
    :goto_0
    return-void

    #@38
    .line 57
    :pswitch_0
    check-cast v1, Lax/bd/q6;

    .line 58
    #@3a
    .line 59
    iget-object v0, v1, Lax/bd/q6;->s0:Lax/bd/j6;

    .line 60
    #@3c
    .line 61
    iput-object v0, v1, Lax/bd/q6;->n0:Lax/bd/j6;

    .line 62
    #@3e
    .line 63
    return-void

    #@3f
    .line 64
    nop

    #@40
    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
