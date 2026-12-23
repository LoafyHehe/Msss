# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bg/n;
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
    iput-byte p3, p0, Lax/bg/n;->q:B

    #@2
    iput-object p1, p0, Lax/bg/n;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/bg/n;->Y:Ljava/lang/Object;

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
    iget-byte v0, p0, Lax/bg/n;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bg/n;->Y:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bg/n;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v2, Lax/x5/o;

    .line 11
    #@b
    .line 12
    check-cast v1, Lax/f6/p;

    .line 13
    #@d
    .line 14
    const/4 v0, 0x0

    #@e
    .line 15
    invoke-virtual {v2, v1, v0}, Lax/x5/o;->a(Lax/f6/p;Z)V

    .line 16
    .line 17
    #@11
    .line 18
    return-void

    #@12
    .line 19
    :pswitch_0
    check-cast v2, Lax/u2/i$a;

    .line 20
    #@14
    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    #@16
    .line 23
    invoke-static {v2, v1}, Lax/u2/i$a;->m(Lax/u2/i$a;Ljava/lang/String;)V

    .line 24
    .line 25
    #@19
    .line 26
    return-void

    #@1a
    .line 27
    :pswitch_1
    check-cast v2, Lax/gg/t;

    .line 28
    #@1c
    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    #@20
    .line 33
    invoke-virtual {v2, v1, v0}, Lax/gg/t;->b(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 34
    .line 35
    #@23
    .line 36
    return-void

    #@24
    .line 37
    :pswitch_2
    check-cast v2, Ljava/lang/Runnable;

    .line 38
    #@26
    .line 39
    check-cast v1, Lax/bg/p$a;

    .line 40
    #@28
    .line 41
    iget-object v0, v1, Lax/bg/p$a;->a:Lax/bg/p;

    .line 42
    #@2a
    .line 43
    :try_start_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 44
    .line 45
    #@2d
    .line 46
    const/4 v1, 0x0

    #@2e
    .line 47
    invoke-virtual {v0, v1}, Lax/c0/a;->o(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :catch_0
    move-exception v1

    #@33
    .line 52
    invoke-virtual {v0, v1}, Lax/c0/a;->p(Ljava/lang/Throwable;)Z

    .line 53
    .line 54
    #@36
    .line 55
    :goto_0
    return-void

    #@37
    .line 56
    nop

    #@38
    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
