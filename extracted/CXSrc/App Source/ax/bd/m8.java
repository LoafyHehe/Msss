# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 7 registers

.class public final Lax/bd/m8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 5

    #@0
    .line 1
    invoke-static {p1}, Lax/jc/b;->n(Landroid/os/Parcel;)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v2

    #@9
    .line 10
    if-ge v2, v0, :cond_1

    .line 11
    #@b
    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 13
    .line 14
    #@e
    .line 15
    move-result v2

    #@f
    .line 16
    int-to-char v3, v2

    #@10
    .line 17
    const/4 v4, 0x1

    #@11
    .line 18
    if-eq v3, v4, :cond_0

    .line 19
    #@13
    .line 20
    invoke-static {p1, v2}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 21
    .line 22
    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    sget-object v1, Lax/bd/h8;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 25
    #@19
    .line 26
    invoke-static {p1, v2, v1}, Lax/jc/b;->f(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v1

    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_1
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 32
    .line 33
    #@21
    .line 34
    new-instance p1, Lax/bd/l8;

    .line 35
    #@23
    .line 36
    invoke-direct {p1, v1}, Lax/bd/l8;-><init>(Ljava/util/ArrayList;)V

    .line 37
    .line 38
    #@26
    .line 39
    return-object p1
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lax/bd/l8;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
