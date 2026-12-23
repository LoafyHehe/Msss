# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 18 registers

.class public final Lax/bd/i8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 16

    #@0
    .line 1
    move-object/from16 v0, p1

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/jc/b;->n(Landroid/os/Parcel;)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    #@9
    .line 10
    const/4 v5, 0x0

    #@a
    .line 11
    move-object v9, v2

    #@b
    .line 12
    move-object v10, v9

    #@c
    .line 13
    move-object v11, v10

    #@d
    .line 14
    move-object v15, v11

    #@e
    .line 15
    move-wide v7, v3

    #@f
    .line 16
    move-wide v13, v7

    #@10
    .line 17
    const/4 v12, 0x0

    #@11
    .line 18
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 19
    .line 20
    #@14
    .line 21
    move-result v3

    #@15
    .line 22
    if-ge v3, v1, :cond_1

    .line 23
    #@17
    .line 24
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v3

    #@1b
    .line 28
    int-to-char v4, v3

    #@1c
    .line 29
    packed-switch v4, :pswitch_data_0

    .line 30
    .line 31
    #@1f
    .line 32
    invoke-static {v0, v3}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 33
    .line 34
    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :pswitch_0
    invoke-static {v0, v3}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v15

    #@27
    .line 40
    goto :goto_0

    #@28
    .line 41
    :pswitch_1
    invoke-static {v0, v3}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-wide v3

    #@2c
    .line 45
    move-wide v13, v3

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :pswitch_2
    invoke-static {v0, v3}, Lax/jc/b;->j(Landroid/os/Parcel;I)I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v3

    #@32
    .line 51
    move v12, v3

    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :pswitch_3
    invoke-static {v0, v3}, Lax/jc/b;->a(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v11

    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :pswitch_4
    invoke-static {v0, v3}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v10

    #@3d
    .line 62
    goto :goto_0

    #@3e
    .line 63
    :pswitch_5
    invoke-static {v0, v3}, Lax/jc/b;->l(Landroid/os/Parcel;I)I

    .line 64
    .line 65
    #@41
    .line 66
    move-result v3

    #@42
    .line 67
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 68
    .line 69
    #@45
    .line 70
    move-result v4

    #@46
    .line 71
    if-nez v3, :cond_0

    .line 72
    #@48
    .line 73
    move-object v9, v2

    #@49
    .line 74
    goto :goto_0

    #@4a
    .line 75
    :cond_0
    invoke-virtual {v0}, Landroid/os/Parcel;->createByteArray()[B

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object v5

    #@4e
    .line 79
    add-int/2addr v4, v3

    #@4f
    .line 80
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 81
    .line 82
    #@52
    .line 83
    move-object v9, v5

    #@53
    .line 84
    goto :goto_0

    #@54
    .line 85
    :pswitch_6
    invoke-static {v0, v3}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 86
    .line 87
    #@57
    .line 88
    move-result-wide v3

    #@58
    .line 89
    move-wide v7, v3

    #@59
    .line 90
    goto :goto_0

    #@5a
    .line 91
    :cond_1
    invoke-static {v0, v1}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 92
    .line 93
    #@5d
    .line 94
    new-instance v6, Lax/bd/h8;

    .line 95
    #@5f
    .line 96
    invoke-direct/range {v6 .. v15}, Lax/bd/h8;-><init>(J[BLjava/lang/String;Landroid/os/Bundle;IJLjava/lang/String;)V

    .line 97
    .line 98
    #@62
    .line 99
    return-object v6

    #@63
    .line 100
    nop

    #@64
    .line 101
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
    new-array p1, p1, [Lax/bd/h8;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
