# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bg/a;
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
    iput-byte p3, p0, Lax/bg/a;->q:B

    #@2
    iput-object p1, p0, Lax/bg/a;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bg/a;->Y:Ljava/lang/Object;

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
    iget-byte v0, p0, Lax/bg/a;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bg/a;->Y:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bg/a;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Lax/u2/i$a;

    .line 11
    #@b
    .line 12
    check-cast v1, Ljava/lang/Exception;

    .line 13
    #@d
    .line 14
    invoke-static {v2, v1}, Lax/u2/i$a;->k(Lax/u2/i$a;Ljava/lang/Exception;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :pswitch_0
    check-cast v2, Lax/i3/f0$a;

    .line 19
    #@13
    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    #@15
    .line 22
    invoke-static {v2, v1}, Lax/i3/f0$a;->i(Lax/i3/f0$a;Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :pswitch_1
    check-cast v2, Lax/bg/b;

    .line 27
    #@1b
    .line 28
    check-cast v1, Ljava/lang/Runnable;

    .line 29
    #@1d
    .line 30
    iget-byte v0, v2, Lax/bg/b;->c:B

    .line 31
    #@1f
    .line 32
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object v0, v2, Lax/bg/b;->d:Landroid/os/StrictMode$ThreadPolicy;

    .line 36
    #@24
    .line 37
    if-eqz v0, :cond_0

    .line 38
    #@26
    .line 39
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 40
    .line 41
    #@29
    .line 42
    :cond_0
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 43
    .line 44
    #@2c
    .line 45
    return-void

    #@2d
    .line 46
    nop

    #@2e
    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
