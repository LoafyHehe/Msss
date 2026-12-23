# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 1 methods • 0 annotations • max 3 registers

.class public final Lax/bd/i1;
.super Lax/xc/k0;
.source "SourceFile"

# interfaces
.implements Lax/bd/k1;


# virtual methods
.method public final A0(Lax/bd/l8;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Lax/xc/k0;->r()Landroid/os/Parcel;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-static {v0, p1}, Lax/xc/m0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0, v0}, Lax/xc/k0;->B1(Landroid/os/Parcel;)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method
