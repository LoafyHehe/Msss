# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 5 registers

.class public final Lax/bd/q3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:B

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lax/bd/e4;Lax/bd/l9;)V
    .locals 1

    #@0
    const/4 v0, 0x0

    #@1
    iput-byte v0, p0, Lax/bd/q3;->a:B

    #@3
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    iput-object p2, p0, Lax/bd/q3;->b:Ljava/lang/Object;

    #@8
    iput-object p1, p0, Lax/bd/q3;->c:Ljava/lang/Object;

    #@a
    return-void
.end method

.method public synthetic constructor <init>(Lax/bd/u2;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iput-byte v0, p0, Lax/bd/q3;->a:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/q3;->b:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/q3;->c:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/q3;->a:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/q3;->c:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/bd/q3;->b:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    new-instance v0, Lax/xc/x9;

    .line 11
    #@b
    .line 12
    new-instance v3, Lax/bd/q2;

    .line 13
    #@d
    .line 14
    check-cast v2, Lax/bd/u2;

    .line 15
    #@f
    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    #@11
    .line 18
    invoke-direct {v3, v2, v1}, Lax/bd/q2;-><init>(Lax/bd/u2;Ljava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    const-string v1, "internal.remoteConfig"

    .line 22
    #@16
    .line 23
    invoke-direct {v0, v1}, Lax/xc/j;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    #@19
    .line 26
    new-instance v1, Lax/xc/b9;

    .line 27
    #@1b
    .line 28
    invoke-direct {v1, v0, v3}, Lax/xc/b9;-><init>(Lax/xc/x9;Lax/bd/q2;)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v2, v0, Lax/xc/j;->X:Ljava/util/HashMap;

    .line 32
    #@20
    .line 33
    const-string v3, "getValue"

    .line 34
    #@22
    .line 35
    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    return-object v0

    #@26
    .line 39
    :pswitch_0
    check-cast v1, Lax/bd/e4;

    .line 40
    #@28
    .line 41
    iget-object v0, v1, Lax/bd/e4;->e:Lax/bd/b9;

    .line 42
    #@2a
    .line 43
    invoke-virtual {v0}, Lax/bd/b9;->A()V

    .line 44
    .line 45
    #@2d
    .line 46
    check-cast v2, Lax/bd/l9;

    .line 47
    #@2f
    .line 48
    new-instance v1, Lax/bd/o;

    .line 49
    #@31
    .line 50
    iget-object v2, v2, Lax/bd/l9;->q:Ljava/lang/String;

    .line 51
    #@33
    .line 52
    invoke-virtual {v0, v2}, Lax/bd/b9;->p0(Ljava/lang/String;)Landroid/os/Bundle;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v0

    #@37
    .line 56
    invoke-direct {v1, v0}, Lax/bd/o;-><init>(Landroid/os/Bundle;)V

    .line 57
    .line 58
    #@3a
    .line 59
    return-object v1

    #@3b
    .line 60
    nop

    #@3c
    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
