# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bg/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/bg/d;->q:B

    #@2
    iput-object p1, p0, Lax/bg/d;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bg/d;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-byte v0, p0, Lax/bg/d;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bg/d;->Y:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bg/d;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    #@b
    .line 12
    check-cast v1, Ljava/lang/Runnable;

    .line 13
    #@d
    .line 14
    invoke-static {v2, v1}, Lax/d7/q1;->K(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/Runnable;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :pswitch_0
    check-cast v2, Ljava/util/concurrent/Callable;

    .line 19
    #@13
    .line 20
    check-cast v1, Lax/bg/p$a;

    .line 21
    #@15
    .line 22
    iget-object v0, v1, Lax/bg/p$a;->a:Lax/bg/p;

    .line 23
    #@17
    .line 24
    :try_start_0
    invoke-interface {v2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v1

    #@1b
    .line 28
    invoke-virtual {v0, v1}, Lax/c0/a;->o(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catch_0
    move-exception v1

    #@20
    .line 33
    invoke-virtual {v0, v1}, Lax/c0/a;->p(Ljava/lang/Throwable;)Z

    .line 34
    .line 35
    #@23
    .line 36
    :goto_0
    return-void

    #@24
    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
