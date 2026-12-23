# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bg/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Lax/eo/b;Ljava/lang/Runnable;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    iput-byte v0, p0, Lax/bg/e;->q:B

    #@3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p1, p0, Lax/bg/e;->Y:Ljava/lang/Object;

    #@8
    iput-object p2, p0, Lax/bg/e;->X:Ljava/lang/Object;

    #@a
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 2
    iput-byte p3, p0, Lax/bg/e;->q:B

    #@2
    iput-object p1, p0, Lax/bg/e;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bg/e;->Y:Ljava/lang/Object;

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
    iget-byte v0, p0, Lax/bg/e;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bg/e;->Y:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bg/e;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Lax/v2/k$a;

    .line 11
    #@b
    .line 12
    check-cast v1, Lax/v2/k;

    .line 13
    #@d
    .line 14
    invoke-static {v2, v1}, Lax/v2/k$a;->b(Lax/v2/k$a;Lax/v2/k;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :pswitch_0
    check-cast v2, Lax/m2/w;

    .line 19
    #@13
    .line 20
    check-cast v1, Landroid/content/Context;

    .line 21
    #@15
    .line 22
    invoke-static {v2, v1}, Lax/m2/w;->a(Lax/m2/w;Landroid/content/Context;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :pswitch_1
    check-cast v2, Lax/i3/f0$a;

    .line 27
    #@1b
    .line 28
    check-cast v1, Lax/s2/b;

    .line 29
    #@1d
    .line 30
    invoke-static {v2, v1}, Lax/i3/f0$a;->e(Lax/i3/f0$a;Lax/s2/b;)V

    .line 31
    .line 32
    #@20
    .line 33
    return-void

    #@21
    .line 34
    :pswitch_2
    check-cast v1, Lax/eo/b;

    .line 35
    #@23
    .line 36
    check-cast v2, Ljava/lang/Runnable;

    .line 37
    #@25
    .line 38
    invoke-static {v1, v2}, Lax/eo/b;->h(Lax/eo/b;Ljava/lang/Runnable;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void

    #@29
    .line 42
    :pswitch_3
    check-cast v2, Ljava/lang/Runnable;

    .line 43
    #@2b
    .line 44
    check-cast v1, Lax/bg/p$a;

    .line 45
    #@2d
    .line 46
    :try_start_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    #@30
    .line 49
    return-void

    #@31
    .line 50
    :catch_0
    move-exception v0

    #@32
    .line 51
    iget-object v1, v1, Lax/bg/p$a;->a:Lax/bg/p;

    .line 52
    #@34
    .line 53
    invoke-virtual {v1, v0}, Lax/c0/a;->p(Ljava/lang/Throwable;)Z

    .line 54
    .line 55
    #@37
    .line 56
    throw v0

    #@38
    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
