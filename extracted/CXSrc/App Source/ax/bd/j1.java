# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 1 methods • 0 annotations • max 4 registers

.class public abstract Lax/bd/j1;
.super Lax/xc/l0;
.source "SourceFile"

# interfaces
.implements Lax/bd/k1;


# virtual methods
.method public final n(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    #@0
    .line 1
    const/4 p3, 0x2

    #@1
    .line 2
    if-ne p1, p3, :cond_0

    .line 3
    #@3
    .line 4
    sget-object p1, Lax/bd/l8;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 5
    #@5
    .line 6
    invoke-static {p2, p1}, Lax/xc/m0;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    check-cast p1, Lax/bd/l8;

    .line 11
    #@b
    .line 12
    invoke-static {p2}, Lax/xc/m0;->d(Landroid/os/Parcel;)V

    .line 13
    .line 14
    #@e
    .line 15
    move-object p2, p0

    #@f
    .line 16
    check-cast p2, Lax/bd/t6;

    .line 17
    #@11
    .line 18
    invoke-virtual {p2, p1}, Lax/bd/t6;->A0(Lax/bd/l8;)V

    .line 19
    .line 20
    #@14
    .line 21
    const/4 p1, 0x1

    #@15
    .line 22
    return p1

    #@16
    .line 23
    :cond_0
    const/4 p1, 0x0

    #@17
    .line 24
    return p1
.end method
