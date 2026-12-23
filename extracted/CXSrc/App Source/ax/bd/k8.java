# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 10 registers

.class public final Lax/bd/k8;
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
    :goto_0
    move-object v2, v1

    #@6
    .line 7
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v3

    #@a
    .line 11
    if-ge v3, v0, :cond_3

    .line 12
    #@c
    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v3

    #@10
    .line 17
    int-to-char v4, v3

    #@11
    .line 18
    const/4 v5, 0x1

    #@12
    .line 19
    if-eq v4, v5, :cond_0

    .line 20
    #@14
    .line 21
    invoke-static {p1, v3}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 22
    .line 23
    #@17
    .line 24
    goto :goto_1

    #@18
    .line 25
    :cond_0
    invoke-static {p1, v3}, Lax/jc/b;->l(Landroid/os/Parcel;I)I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v2

    #@1c
    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v3

    #@20
    .line 33
    if-nez v2, :cond_1

    .line 34
    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    .line 37
    #@25
    .line 38
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    #@28
    .line 41
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v5

    #@2c
    .line 45
    const/4 v6, 0x0

    #@2d
    .line 46
    :goto_2
    if-ge v6, v5, :cond_2

    .line 47
    #@2f
    .line 48
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 49
    .line 50
    #@32
    .line 51
    move-result v7

    #@33
    .line 52
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v7

    #@37
    .line 56
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    #@3a
    .line 59
    add-int/lit8 v6, v6, 0x1

    .line 60
    #@3c
    .line 61
    goto :goto_2

    #@3d
    .line 62
    :cond_2
    add-int/2addr v3, v2

    #@3e
    .line 63
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 64
    .line 65
    #@41
    .line 66
    move-object v2, v4

    #@42
    .line 67
    goto :goto_1

    #@43
    .line 68
    :cond_3
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 69
    .line 70
    #@46
    .line 71
    new-instance p1, Lax/bd/j8;

    .line 72
    #@48
    .line 73
    invoke-direct {p1, v2}, Lax/bd/j8;-><init>(Ljava/util/ArrayList;)V

    .line 74
    .line 75
    #@4b
    .line 76
    return-object p1
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lax/bd/j8;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
