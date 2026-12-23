# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 23 registers

.class public final Lax/bd/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 21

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
    move-object v7, v2

    #@b
    .line 12
    move-object v8, v7

    #@c
    .line 13
    move-object v9, v8

    #@d
    .line 14
    move-object v13, v9

    #@e
    .line 15
    move-object v14, v13

    #@f
    .line 16
    move-object/from16 v17, v14

    .line 17
    #@11
    .line 18
    move-object/from16 v20, v17

    .line 19
    #@13
    .line 20
    move-wide v10, v3

    #@14
    .line 21
    move-wide v15, v10

    #@15
    .line 22
    move-wide/from16 v18, v15

    .line 23
    #@17
    .line 24
    const/4 v12, 0x0

    #@18
    .line 25
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v2

    #@1c
    .line 29
    if-ge v2, v1, :cond_0

    .line 30
    #@1e
    .line 31
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result v2

    #@22
    .line 35
    int-to-char v3, v2

    #@23
    .line 36
    packed-switch v3, :pswitch_data_0

    .line 37
    .line 38
    #@26
    .line 39
    invoke-static {v0, v2}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 40
    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :pswitch_0
    sget-object v3, Lax/bd/h0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 44
    #@2c
    .line 45
    invoke-static {v0, v2, v3}, Lax/jc/b;->b(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v2

    #@30
    .line 49
    check-cast v2, Lax/bd/h0;

    .line 50
    #@32
    .line 51
    move-object/from16 v20, v2

    .line 52
    #@34
    .line 53
    goto :goto_0

    #@35
    .line 54
    :pswitch_1
    invoke-static {v0, v2}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 55
    .line 56
    #@38
    .line 57
    move-result-wide v2

    #@39
    .line 58
    move-wide/from16 v18, v2

    .line 59
    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :pswitch_2
    sget-object v3, Lax/bd/h0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 62
    #@3e
    .line 63
    invoke-static {v0, v2, v3}, Lax/jc/b;->b(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object v2

    #@42
    .line 67
    check-cast v2, Lax/bd/h0;

    .line 68
    #@44
    .line 69
    move-object/from16 v17, v2

    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :pswitch_3
    invoke-static {v0, v2}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-wide v2

    #@4b
    .line 76
    move-wide v15, v2

    #@4c
    .line 77
    goto :goto_0

    #@4d
    .line 78
    :pswitch_4
    sget-object v3, Lax/bd/h0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 79
    #@4f
    .line 80
    invoke-static {v0, v2, v3}, Lax/jc/b;->b(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v2

    #@53
    .line 84
    check-cast v2, Lax/bd/h0;

    .line 85
    #@55
    .line 86
    move-object v14, v2

    #@56
    .line 87
    goto :goto_0

    #@57
    .line 88
    :pswitch_5
    invoke-static {v0, v2}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v2

    #@5b
    .line 92
    move-object v13, v2

    #@5c
    .line 93
    goto :goto_0

    #@5d
    .line 94
    :pswitch_6
    invoke-static {v0, v2}, Lax/jc/b;->h(Landroid/os/Parcel;I)Z

    .line 95
    .line 96
    #@60
    .line 97
    move-result v2

    #@61
    .line 98
    move v12, v2

    #@62
    .line 99
    goto :goto_0

    #@63
    .line 100
    :pswitch_7
    invoke-static {v0, v2}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 101
    .line 102
    #@66
    .line 103
    move-result-wide v2

    #@67
    .line 104
    move-wide v10, v2

    #@68
    .line 105
    goto :goto_0

    #@69
    .line 106
    :pswitch_8
    sget-object v3, Lax/bd/f9;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 107
    #@6b
    .line 108
    invoke-static {v0, v2, v3}, Lax/jc/b;->b(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v2

    #@6f
    .line 112
    check-cast v2, Lax/bd/f9;

    .line 113
    #@71
    .line 114
    move-object v9, v2

    #@72
    .line 115
    goto :goto_0

    #@73
    .line 116
    :pswitch_9
    invoke-static {v0, v2}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v2

    #@77
    .line 120
    move-object v8, v2

    #@78
    .line 121
    goto :goto_0

    #@79
    .line 122
    :pswitch_a
    invoke-static {v0, v2}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v2

    #@7d
    .line 126
    move-object v7, v2

    #@7e
    .line 127
    goto :goto_0

    #@7f
    .line 128
    :cond_0
    invoke-static {v0, v1}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 129
    .line 130
    #@82
    .line 131
    new-instance v6, Lax/bd/h;

    .line 132
    #@84
    .line 133
    invoke-direct/range {v6 .. v20}, Lax/bd/h;-><init>(Ljava/lang/String;Ljava/lang/String;Lax/bd/f9;JZLjava/lang/String;Lax/bd/h0;JLax/bd/h0;JLax/bd/h0;)V

    .line 134
    .line 135
    #@87
    .line 136
    return-object v6

    #@88
    .line 137
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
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
    new-array p1, p1, [Lax/bd/h;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
