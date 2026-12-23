# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 8 methods • 0 annotations • max 6 registers

.class public final Lax/bd/x8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/i9;
.implements Lax/fd/f;
.implements Lax/fd/e;
.implements Lax/fd/c;
.implements Lax/hc/i;


# instance fields
.field public final q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 5
    #@5
    .line 6
    const/4 v1, 0x1

    #@6
    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 8
    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    return-void
.end method

.method public synthetic constructor <init>(Lax/sc/b;Lax/sc/f;)V
    .locals 0

    #@0
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p2, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    #@5
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 13
    iput-object p1, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/sc/f;

    .line 4
    #@4
    .line 5
    check-cast p1, Lax/sc/e4;

    .line 6
    #@6
    .line 7
    check-cast p2, Lax/fd/j;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Lax/ic/b;->w()Landroid/os/IInterface;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    check-cast p1, Lax/sc/g4;

    .line 14
    #@e
    .line 15
    new-instance v1, Lax/sc/k4;

    .line 16
    #@10
    .line 17
    invoke-direct {v1, p2}, Lax/sc/k4;-><init>(Lax/fd/j;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p2

    #@17
    .line 24
    iget-object v2, p1, Lax/sc/a;->f:Ljava/lang/String;

    .line 25
    #@19
    .line 26
    invoke-virtual {p2, v2}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 27
    .line 28
    #@1c
    .line 29
    sget v2, Lax/sc/h;->a:I

    .line 30
    #@1e
    .line 31
    invoke-virtual {p2, v1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 32
    .line 33
    #@21
    .line 34
    const/4 v1, 0x1

    #@22
    .line 35
    invoke-virtual {p2, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 36
    .line 37
    #@25
    .line 38
    const/4 v1, 0x0

    #@26
    .line 39
    invoke-virtual {v0, p2, v1}, Lax/sc/f;->writeToParcel(Landroid/os/Parcel;I)V

    .line 40
    .line 41
    #@29
    .line 42
    const/4 v0, 0x2

    #@2a
    .line 43
    invoke-virtual {p1, p2, v0}, Lax/sc/a;->r(Landroid/os/Parcel;I)V

    .line 44
    .line 45
    #@2d
    .line 46
    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast p1, Ljava/util/concurrent/CountDownLatch;

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public c()V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Ljava/util/concurrent/CountDownLatch;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public e(Ljava/lang/Exception;)V
    .locals 0

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast p1, Ljava/util/concurrent/CountDownLatch;

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    iget-object v1, p0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v1, Lax/bd/b9;

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    #@a
    .line 11
    iget-object p1, v1, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 12
    #@c
    .line 13
    if-eqz p1, :cond_0

    .line 14
    #@e
    .line 15
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 16
    #@10
    .line 17
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object p1, p1, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 21
    #@15
    .line 22
    const-string p3, "AppId not known when logging event"

    .line 23
    #@17
    .line 24
    invoke-virtual {p1, p2, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    :cond_0
    return-void

    #@1b
    .line 28
    :cond_1
    invoke-virtual {v1}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v0

    #@1f
    .line 32
    new-instance v1, Lax/bd/v8;

    .line 33
    #@21
    .line 34
    invoke-direct {v1, p0, p1, p2, p3}, Lax/bd/v8;-><init>(Lax/bd/x8;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 35
    .line 36
    #@24
    .line 37
    invoke-virtual {v0, v1}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method
