# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 1 methods • 0 annotations • max 4 registers

.class public abstract Lax/bd/g1;
.super Lax/xc/l0;
.source "SourceFile"

# interfaces
.implements Lax/bd/h1;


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
    sget-object p1, Lax/bd/c8;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 5
    #@5
    .line 6
    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    invoke-static {p2}, Lax/xc/m0;->d(Landroid/os/Parcel;)V

    .line 11
    .line 12
    #@c
    .line 13
    move-object p2, p0

    #@d
    .line 14
    check-cast p2, Lax/bd/s6;

    .line 15
    #@f
    .line 16
    invoke-virtual {p2, p1}, Lax/bd/s6;->k1(Ljava/util/List;)V

    .line 17
    .line 18
    #@12
    .line 19
    const/4 p1, 0x1

    #@13
    .line 20
    return p1

    #@14
    .line 21
    :cond_0
    const/4 p1, 0x0

    #@15
    .line 22
    return p1
.end method
