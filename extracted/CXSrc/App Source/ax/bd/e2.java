# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 5 registers

.class public final Lax/bd/e2;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final a:Lax/bd/b9;

.field public b:Z

.field public c:Z


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/e2;->a:Lax/bd/b9;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e2;->a:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/b9;->l0()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v1

    #@10
    .line 17
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 18
    .line 19
    #@13
    .line 20
    iget-boolean v1, p0, Lax/bd/e2;->b:Z

    .line 21
    #@15
    .line 22
    if-nez v1, :cond_0

    .line 23
    #@17
    .line 24
    return-void

    #@18
    .line 25
    :cond_0
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v1

    #@1c
    .line 29
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 30
    #@1e
    .line 31
    const-string v2, "Unregistering connectivity change receiver"

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    const/4 v1, 0x0

    #@24
    .line 37
    iput-boolean v1, p0, Lax/bd/e2;->b:Z

    .line 38
    #@26
    .line 39
    iput-boolean v1, p0, Lax/bd/e2;->c:Z

    .line 40
    #@28
    .line 41
    iget-object v1, v0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 42
    #@2a
    .line 43
    iget-object v1, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 44
    #@2c
    .line 45
    :try_start_0
    invoke-virtual {v1, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    #@2f
    .line 48
    return-void

    #@30
    .line 49
    :catch_0
    move-exception v1

    #@31
    .line 50
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v0

    #@35
    .line 54
    iget-object v0, v0, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 55
    #@37
    .line 56
    const-string v2, "Failed to unregister the network broadcast receiver"

    .line 57
    #@39
    .line 58
    invoke-virtual {v0, v1, v2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    #@3c
    .line 61
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/e2;->a:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/bd/b9;->l0()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p2

    #@9
    .line 10
    invoke-virtual {p1}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 15
    #@f
    .line 16
    const-string v1, "NetworkBroadcastReceiver received action"

    .line 17
    #@11
    .line 18
    invoke-virtual {v0, p2, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    const-string v0, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 22
    #@16
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v0

    #@1a
    .line 27
    if-eqz v0, :cond_1

    .line 28
    #@1c
    .line 29
    iget-object p2, p1, Lax/bd/b9;->X:Lax/bd/b2;

    .line 30
    #@1e
    .line 31
    invoke-static {p2}, Lax/bd/b9;->T(Lax/bd/n8;)V

    .line 32
    .line 33
    #@21
    .line 34
    invoke-virtual {p2}, Lax/bd/b2;->m()Z

    .line 35
    .line 36
    #@24
    .line 37
    move-result p2

    #@25
    .line 38
    iget-boolean v0, p0, Lax/bd/e2;->c:Z

    .line 39
    #@27
    .line 40
    if-eq v0, p2, :cond_0

    .line 41
    #@29
    .line 42
    iput-boolean p2, p0, Lax/bd/e2;->c:Z

    .line 43
    #@2b
    .line 44
    invoke-virtual {p1}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object p1

    #@2f
    .line 48
    new-instance v0, Lax/bd/c2;

    .line 49
    #@31
    .line 50
    invoke-direct {v0, p0, p2}, Lax/bd/c2;-><init>(Lax/bd/e2;Z)V

    .line 51
    .line 52
    #@34
    .line 53
    invoke-virtual {p1, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 54
    .line 55
    #@37
    .line 56
    :cond_0
    return-void

    #@38
    .line 57
    :cond_1
    invoke-virtual {p1}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object p1

    #@3c
    .line 61
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 62
    #@3e
    .line 63
    const-string v0, "NetworkBroadcastReceiver received unknown action"

    .line 64
    #@40
    .line 65
    invoke-virtual {p1, p2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    return-void
.end method
