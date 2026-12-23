# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 10 registers

.class public final Lax/bd/d8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 8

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
    const-wide/16 v2, 0x0

    .line 7
    #@7
    .line 8
    const/4 v4, 0x0

    #@8
    .line 9
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v5

    #@c
    .line 13
    if-ge v5, v0, :cond_3

    .line 14
    #@e
    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v5

    #@12
    .line 19
    int-to-char v6, v5

    #@13
    .line 20
    const/4 v7, 0x1

    #@14
    .line 21
    if-eq v6, v7, :cond_2

    .line 22
    #@16
    .line 23
    const/4 v7, 0x2

    #@17
    .line 24
    if-eq v6, v7, :cond_1

    .line 25
    #@19
    .line 26
    const/4 v7, 0x3

    #@1a
    .line 27
    if-eq v6, v7, :cond_0

    .line 28
    #@1c
    .line 29
    invoke-static {p1, v5}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 30
    .line 31
    #@1f
    .line 32
    goto :goto_0

    #@20
    .line 33
    :cond_0
    invoke-static {p1, v5}, Lax/jc/b;->j(Landroid/os/Parcel;I)I

    .line 34
    .line 35
    #@23
    .line 36
    move-result v1

    #@24
    .line 37
    goto :goto_0

    #@25
    .line 38
    :cond_1
    invoke-static {p1, v5}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 39
    .line 40
    #@28
    .line 41
    move-result-wide v2

    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_2
    invoke-static {p1, v5}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v4

    #@2e
    .line 47
    goto :goto_0

    #@2f
    .line 48
    :cond_3
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 49
    .line 50
    #@32
    .line 51
    new-instance p1, Lax/bd/c8;

    .line 52
    #@34
    .line 53
    invoke-direct {p1, v1, v4, v2, v3}, Lax/bd/c8;-><init>(ILjava/lang/String;J)V

    .line 54
    .line 55
    #@37
    .line 56
    return-object p1
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lax/bd/c8;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
