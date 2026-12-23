# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/bd/m2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic X:Lax/bd/n2;

.field public final q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/n2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/m2;->X:Lax/bd/n2;

    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/m2;->q:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/m2;->X:Lax/bd/n2;

    .line 2
    #@2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    #@4
    .line 5
    :try_start_0
    sget v0, Lax/xc/o0;->e:I

    .line 6
    #@6
    .line 7
    const-string v0, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"

    .line 8
    #@8
    .line 9
    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    instance-of v2, v1, Lax/xc/p0;

    .line 14
    #@e
    .line 15
    if-eqz v2, :cond_0

    .line 16
    #@10
    .line 17
    check-cast v1, Lax/xc/p0;

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    new-instance v1, Lax/xc/n0;

    .line 21
    #@15
    .line 22
    invoke-direct {v1, p2, v0}, Lax/xc/k0;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    :goto_0
    iget-object p2, p1, Lax/bd/n2;->a:Lax/bd/d3;

    .line 26
    #@1a
    .line 27
    iget-object v0, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 28
    #@1c
    .line 29
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 33
    #@21
    .line 34
    const-string v2, "Install Referrer Service connected"

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    iget-object p2, p2, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 40
    #@28
    .line 41
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 42
    .line 43
    #@2b
    .line 44
    new-instance v0, Lax/bd/l2;

    .line 45
    #@2d
    .line 46
    invoke-direct {v0, p0, v1, p0}, Lax/bd/l2;-><init>(Lax/bd/m2;Lax/xc/p0;Lax/bd/m2;)V

    .line 47
    .line 48
    #@30
    .line 49
    invoke-virtual {p2, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    #@33
    .line 52
    return-void

    #@34
    .line 53
    :catch_0
    move-exception p2

    #@35
    .line 54
    iget-object p1, p1, Lax/bd/n2;->a:Lax/bd/d3;

    .line 55
    #@37
    .line 56
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 57
    #@39
    .line 58
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 62
    #@3e
    .line 63
    const-string v0, "Exception occurred while calling Install Referrer API"

    .line 64
    #@40
    .line 65
    invoke-virtual {p1, p2, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    return-void

    #@44
    .line 69
    :cond_1
    iget-object p1, p1, Lax/bd/n2;->a:Lax/bd/d3;

    .line 70
    #@46
    .line 71
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 72
    #@48
    .line 73
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 74
    .line 75
    #@4b
    .line 76
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 77
    #@4d
    .line 78
    const-string p2, "Install Referrer connection returned with null binder"

    .line 79
    #@4f
    .line 80
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/m2;->X:Lax/bd/n2;

    .line 2
    #@2
    .line 3
    iget-object p1, p1, Lax/bd/n2;->a:Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object p1, p1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 11
    #@b
    .line 12
    const-string v0, "Install Referrer Service disconnected"

    .line 13
    #@d
    .line 14
    invoke-virtual {p1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void
.end method
