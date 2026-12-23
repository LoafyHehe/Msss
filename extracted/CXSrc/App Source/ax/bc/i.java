# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 13 registers

.class public final Lax/bc/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 11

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
    const/4 v2, 0x0

    #@6
    .line 7
    move-object v5, v1

    #@7
    .line 8
    move-object v6, v5

    #@8
    .line 9
    move-object v9, v6

    #@9
    .line 10
    move-object v10, v9

    #@a
    .line 11
    const/4 v4, 0x0

    #@b
    .line 12
    const/4 v7, 0x0

    #@c
    .line 13
    const/4 v8, 0x0

    #@d
    .line 14
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 15
    .line 16
    #@10
    .line 17
    move-result v2

    #@11
    .line 18
    if-ge v2, v0, :cond_1

    .line 19
    #@13
    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 21
    .line 22
    #@16
    .line 23
    move-result v2

    #@17
    .line 24
    int-to-char v3, v2

    #@18
    .line 25
    packed-switch v3, :pswitch_data_0

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-static {p1, v2}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 29
    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :pswitch_0
    invoke-static {p1, v2}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v10

    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :pswitch_1
    invoke-static {p1, v2}, Lax/jc/b;->d(Landroid/os/Parcel;I)Ljava/util/ArrayList;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v9

    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :pswitch_2
    invoke-static {p1, v2}, Lax/jc/b;->h(Landroid/os/Parcel;I)Z

    .line 43
    .line 44
    #@2c
    .line 45
    move-result v8

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :pswitch_3
    invoke-static {p1, v2}, Lax/jc/b;->h(Landroid/os/Parcel;I)Z

    .line 48
    .line 49
    #@31
    .line 50
    move-result v7

    #@32
    .line 51
    goto :goto_0

    #@33
    .line 52
    :pswitch_4
    invoke-static {p1, v2}, Lax/jc/b;->l(Landroid/os/Parcel;I)I

    .line 53
    .line 54
    #@36
    .line 55
    move-result v2

    #@37
    .line 56
    if-nez v2, :cond_0

    .line 57
    #@39
    .line 58
    move-object v6, v1

    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :cond_0
    const/16 v3, 0x8

    .line 61
    #@3d
    .line 62
    invoke-static {p1, v2, v3}, Lax/jc/b;->o(Landroid/os/Parcel;II)V

    .line 63
    .line 64
    #@40
    .line 65
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 66
    .line 67
    #@43
    .line 68
    move-result-wide v2

    #@44
    .line 69
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v2

    #@48
    .line 73
    move-object v6, v2

    #@49
    .line 74
    goto :goto_0

    #@4a
    .line 75
    :pswitch_5
    invoke-static {p1, v2}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object v5

    #@4e
    .line 79
    goto :goto_0

    #@4f
    .line 80
    :pswitch_6
    invoke-static {p1, v2}, Lax/jc/b;->j(Landroid/os/Parcel;I)I

    .line 81
    .line 82
    #@52
    .line 83
    move-result v4

    #@53
    .line 84
    goto :goto_0

    #@54
    .line 85
    :cond_1
    invoke-static {p1, v0}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 86
    .line 87
    #@57
    .line 88
    new-instance v3, Lcom/google/android/gms/auth/TokenData;

    .line 89
    #@59
    .line 90
    invoke-direct/range {v3 .. v10}, Lcom/google/android/gms/auth/TokenData;-><init>(ILjava/lang/String;Ljava/lang/Long;ZZLjava/util/ArrayList;Ljava/lang/String;)V

    .line 91
    .line 92
    #@5c
    .line 93
    return-object v3

    #@5d
    .line 94
    nop

    #@5e
    .line 95
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    new-array p1, p1, [Lcom/google/android/gms/auth/TokenData;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
