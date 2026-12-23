# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 12 registers

.class public final Lax/bd/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 10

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
    const-wide/16 v1, 0x0

    .line 6
    #@6
    .line 7
    const/4 v3, 0x0

    #@7
    .line 8
    move-wide v5, v1

    #@8
    .line 9
    move-wide v8, v5

    #@9
    .line 10
    const/4 v7, 0x0

    #@a
    .line 11
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-ge v1, v0, :cond_3

    .line 16
    #@10
    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    int-to-char v2, v1

    #@15
    .line 22
    const/4 v3, 0x1

    #@16
    .line 23
    if-eq v2, v3, :cond_2

    .line 24
    #@18
    .line 25
    const/4 v3, 0x2

    #@19
    .line 26
    if-eq v2, v3, :cond_1

    .line 27
    #@1b
    .line 28
    const/4 v3, 0x3

    #@1c
    .line 29
    if-eq v2, v3, :cond_0

    .line 30
    #@1e
    .line 31
    invoke-static {p1, v1}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 32
    .line 33
    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_0
    invoke-static {p1, v1}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 36
    .line 37
    #@25
    .line 38
    move-result-wide v1

    #@26
    .line 39
    move-wide v8, v1

    #@27
    .line 40
    goto :goto_0

    #@28
    .line 41
    :cond_1
    invoke-static {p1, v1}, Lax/jc/b;->j(Landroid/os/Parcel;I)I

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v1

    #@2c
    .line 45
    move v7, v1

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_2
    invoke-static {p1, v1}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 48
    .line 49
    #@31
    .line 50
    move-result-wide v1

    #@32
    .line 51
    move-wide v5, v1

    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :cond_3
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 54
    .line 55
    #@37
    .line 56
    new-instance v4, Lax/bd/f;

    .line 57
    #@39
    .line 58
    invoke-direct/range {v4 .. v9}, Lax/bd/f;-><init>(JIJ)V

    .line 59
    .line 60
    #@3c
    .line 61
    return-object v4
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lax/bd/f;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
