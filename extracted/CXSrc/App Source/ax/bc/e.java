# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bc/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bc/g;


# instance fields
.field public final synthetic a:Landroid/accounts/Account;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;Landroid/content/Context;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bc/e;->a:Landroid/accounts/Account;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bc/e;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bc/e;->c:Landroid/os/Bundle;

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bc/e;->d:Landroid/content/Context;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/IBinder;)Ljava/lang/Object;
    .locals 4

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
    iget-object p1, p0, Lax/bc/e;->a:Landroid/accounts/Account;

    .line 27
    #@1b
    .line 28
    iget-object v1, p0, Lax/bc/e;->b:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    iget-object v3, p0, Lax/bc/e;->c:Landroid/os/Bundle;

    .line 31
    #@1f
    .line 32
    invoke-interface {v2, p1, v1, v3}, Lax/sc/r1;->M(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object p1

    #@23
    .line 36
    if-eqz p1, :cond_2

    .line 37
    #@25
    .line 38
    iget-object v0, p0, Lax/bc/e;->d:Landroid/content/Context;

    .line 39
    #@27
    .line 40
    invoke-static {v0, p1}, Lax/bc/h;->c(Landroid/content/Context;Landroid/os/Bundle;)Lcom/google/android/gms/auth/TokenData;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object p1

    #@2b
    .line 44
    return-object p1

    #@2c
    .line 45
    :cond_2
    const-string p1, "Service call returned null"

    .line 46
    #@2e
    .line 47
    invoke-static {p1}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 48
    .line 49
    #@31
    .line 50
    return-object v0
.end method
