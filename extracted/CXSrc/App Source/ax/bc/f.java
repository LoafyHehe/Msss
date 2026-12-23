# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bc/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bc/g;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bc/f;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bc/f;->b:Landroid/os/Bundle;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/IBinder;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;,
            Ljava/io/IOException;,
            Lax/bc/a;
        }
    .end annotation

    #@0
    .line 1
    sget v0, Lax/sc/x0;->e:I

    .line 2
    #@2
    .line 3
    const/4 v0, 0x0

    #@3
    .line 4
    if-nez p1, :cond_0

    .line 5
    #@5
    .line 6
    move-object v2, v0

    #@6
    .line 7
    goto :goto_0

    #@7
    .line 8
    :cond_0
    const-string v1, "com.google.android.auth.IAuthManagerService"

    .line 9
    #@9
    .line 10
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v2

    #@d
    .line 14
    instance-of v3, v2, Lax/sc/r1;

    .line 15
    #@f
    .line 16
    if-eqz v3, :cond_1

    .line 17
    #@11
    .line 18
    check-cast v2, Lax/sc/r1;

    .line 19
    #@13
    .line 20
    goto :goto_0

    #@14
    .line 21
    :cond_1
    new-instance v2, Lax/sc/c0;

    .line 22
    #@16
    .line 23
    invoke-direct {v2, p1, v1}, Lax/sc/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 24
    .line 25
    #@19
    .line 26
    :goto_0
    iget-object p1, p0, Lax/bc/f;->a:Ljava/lang/String;

    .line 27
    #@1b
    .line 28
    iget-object v1, p0, Lax/bc/f;->b:Landroid/os/Bundle;

    .line 29
    #@1d
    .line 30
    invoke-interface {v2, v1, p1}, Lax/sc/r1;->s0(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object p1

    #@21
    .line 34
    if-eqz p1, :cond_3

    .line 35
    #@23
    .line 36
    const-string v1, "Error"

    .line 37
    #@25
    .line 38
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v1

    #@29
    .line 42
    const-string v2, "booleanResult"

    .line 43
    #@2b
    .line 44
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result p1

    #@2f
    .line 48
    if-eqz p1, :cond_2

    .line 49
    #@31
    .line 50
    return-object v0

    #@32
    .line 51
    :cond_2
    new-instance p1, Lax/bc/a;

    .line 52
    #@34
    .line 53
    invoke-direct {p1, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    #@37
    .line 56
    throw p1

    #@38
    .line 57
    :cond_3
    sget-object p1, Lax/bc/h;->c:Lax/lc/a;

    .line 58
    #@3a
    .line 59
    const/4 v1, 0x0

    #@3b
    .line 60
    new-array v1, v1, [Ljava/lang/Object;

    .line 61
    #@3d
    .line 62
    const-string v2, "Service call returned null."

    .line 63
    #@3f
    .line 64
    invoke-virtual {p1, v2, v1}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    #@42
    .line 67
    const-string p1, "Service unavailable."

    .line 68
    #@44
    .line 69
    invoke-static {p1}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 70
    .line 71
    #@47
    .line 72
    return-object v0
.end method
