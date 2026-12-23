# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 7 registers

.class public final Lax/bd/g0;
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
    const/4 v4, 0x2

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
    invoke-static {p1, v2}, Lax/jc/b;->a(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v1

    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_1
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 30
    .line 31
    #@1f
    .line 32
    new-instance p1, Lax/bd/f0;

    .line 33
    #@21
    .line 34
    invoke-direct {p1, v1}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 35
    .line 36
    #@24
    .line 37
    return-object p1
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lax/bd/f0;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
