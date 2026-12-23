# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 1 methods • 0 annotations • max 3 registers

.class public final Lax/bd/f1;
.super Lax/xc/k0;
.source "SourceFile"

# interfaces
.implements Lax/bd/h1;


# virtual methods
.method public final k1(Ljava/util/List;)V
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
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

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
