# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 0 annotations • max 12 registers

.class public final Lax/bd/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# direct methods
.method public static a(Lax/bd/h0;Landroid/os/Parcel;I)V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/h0;->q:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    const/16 v1, 0x4f45

    .line 4
    #@4
    .line 5
    invoke-static {p1, v1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    const/4 v2, 0x2

    #@9
    .line 10
    invoke-static {p1, v2, v0}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    const/4 v0, 0x3

    #@d
    .line 14
    iget-object v2, p0, Lax/bd/h0;->X:Lax/bd/f0;

    .line 15
    #@f
    .line 16
    invoke-static {p1, v0, v2, p2}, Lax/bd/m0;->l(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 17
    .line 18
    #@12
    .line 19
    const/4 p2, 0x4

    #@13
    .line 20
    iget-object v0, p0, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 21
    #@15
    .line 22
    invoke-static {p1, p2, v0}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-wide v2, p0, Lax/bd/h0;->Z:J

    .line 26
    #@1a
    .line 27
    const/16 p0, 0x8

    .line 28
    #@1c
    .line 29
    const/4 p2, 0x5

    #@1d
    .line 30
    invoke-static {p1, p2, p0}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {p1, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    #@23
    .line 36
    invoke-static {p1, v1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 37
    .line 38
    #@26
    .line 39
    return-void
.end method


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
    move-wide v8, v1

    #@8
    .line 9
    move-object v5, v3

    #@9
    .line 10
    move-object v6, v5

    #@a
    .line 11
    move-object v7, v6

    #@b
    .line 12
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    if-ge v1, v0, :cond_4

    .line 17
    #@11
    .line 18
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 19
    .line 20
    #@14
    .line 21
    move-result v1

    #@15
    .line 22
    int-to-char v2, v1

    #@16
    .line 23
    const/4 v3, 0x2

    #@17
    .line 24
    if-eq v2, v3, :cond_3

    .line 25
    #@19
    .line 26
    const/4 v3, 0x3

    #@1a
    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    #@1c
    .line 29
    const/4 v3, 0x4

    #@1d
    .line 30
    if-eq v2, v3, :cond_1

    .line 31
    #@1f
    .line 32
    const/4 v3, 0x5

    #@20
    .line 33
    if-eq v2, v3, :cond_0

    .line 34
    #@22
    .line 35
    invoke-static {p1, v1}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 36
    .line 37
    #@25
    .line 38
    goto :goto_0

    #@26
    .line 39
    :cond_0
    invoke-static {p1, v1}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 40
    .line 41
    #@29
    .line 42
    move-result-wide v1

    #@2a
    .line 43
    move-wide v8, v1

    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_1
    invoke-static {p1, v1}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v1

    #@30
    .line 49
    move-object v7, v1

    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :cond_2
    sget-object v2, Lax/bd/f0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 52
    #@34
    .line 53
    invoke-static {p1, v1, v2}, Lax/jc/b;->b(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v1

    #@38
    .line 57
    check-cast v1, Lax/bd/f0;

    .line 58
    #@3a
    .line 59
    move-object v6, v1

    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :cond_3
    invoke-static {p1, v1}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v1

    #@40
    .line 65
    move-object v5, v1

    #@41
    .line 66
    goto :goto_0

    #@42
    .line 67
    :cond_4
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 68
    .line 69
    #@45
    .line 70
    new-instance v4, Lax/bd/h0;

    .line 71
    #@47
    .line 72
    invoke-direct/range {v4 .. v9}, Lax/bd/h0;-><init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V

    .line 73
    .line 74
    #@4a
    .line 75
    return-object v4
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lax/bd/h0;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
