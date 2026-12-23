# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 4 methods • 0 annotations • max 4 registers

.class public final Lax/bd/q1;
.super Lax/ic/b;
.source "SourceFile"


# virtual methods
.method public final i()I
    .locals 1

    #@0
    .line 1
    const v0, 0xbdfcb8

    .line 2
    .line 3
    #@3
    .line 4
    return v0
.end method

.method public final synthetic r(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 2

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    const/4 p1, 0x0

    #@3
    .line 4
    return-object p1

    #@4
    .line 5
    :cond_0
    const-string v0, "com.google.android.gms.measurement.internal.IMeasurementService"

    .line 6
    #@6
    .line 7
    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    instance-of v1, v0, Lax/bd/e1;

    .line 12
    #@c
    .line 13
    if-eqz v1, :cond_1

    .line 14
    #@e
    .line 15
    check-cast v0, Lax/bd/e1;

    .line 16
    #@10
    .line 17
    return-object v0

    #@11
    .line 18
    :cond_1
    new-instance v0, Lax/bd/b1;

    .line 19
    #@13
    .line 20
    invoke-direct {v0, p1}, Lax/bd/b1;-><init>(Landroid/os/IBinder;)V

    .line 21
    .line 22
    #@16
    .line 23
    return-object v0
.end method

.method public final x()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    const-string v0, "com.google.android.gms.measurement.internal.IMeasurementService"

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public final y()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    const-string v0, "com.google.android.gms.measurement.START"

    .line 2
    #@2
    .line 3
    return-object v0
.end method
