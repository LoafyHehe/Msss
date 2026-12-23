# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 0 annotations • max 18 registers

.class public final Lax/bd/g9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# direct methods
.method public static a(Lax/bd/f9;Landroid/os/Parcel;)V
    .locals 6

    #@0
    .line 1
    iget v0, p0, Lax/bd/f9;->q:I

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
    const/4 v2, 0x1

    #@9
    .line 10
    const/4 v3, 0x4

    #@a
    .line 11
    invoke-static {p1, v2, v3}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 v0, 0x2

    #@11
    .line 18
    iget-object v2, p0, Lax/bd/f9;->X:Ljava/lang/String;

    .line 19
    #@13
    .line 20
    invoke-static {p1, v0, v2}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-wide v4, p0, Lax/bd/f9;->Y:J

    .line 24
    #@18
    .line 25
    const/4 v0, 0x3

    #@19
    .line 26
    const/16 v2, 0x8

    .line 27
    #@1b
    .line 28
    invoke-static {p1, v0, v2}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-virtual {p1, v4, v5}, Landroid/os/Parcel;->writeLong(J)V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v0, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 35
    #@23
    .line 36
    if-nez v0, :cond_0

    .line 37
    #@25
    .line 38
    goto :goto_0

    #@26
    .line 39
    :cond_0
    invoke-static {p1, v3, v2}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-wide v3

    #@2d
    .line 46
    invoke-virtual {p1, v3, v4}, Landroid/os/Parcel;->writeLong(J)V

    .line 47
    .line 48
    #@30
    .line 49
    :goto_0
    const/4 v0, 0x6

    #@31
    .line 50
    iget-object v3, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    .line 51
    #@33
    .line 52
    invoke-static {p1, v0, v3}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    const/4 v0, 0x7

    #@37
    .line 56
    iget-object v3, p0, Lax/bd/f9;->o0:Ljava/lang/String;

    .line 57
    #@39
    .line 58
    invoke-static {p1, v0, v3}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object p0, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 62
    #@3e
    .line 63
    if-nez p0, :cond_1

    .line 64
    #@40
    .line 65
    goto :goto_1

    #@41
    .line 66
    :cond_1
    invoke-static {p1, v2, v2}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 67
    .line 68
    #@44
    .line 69
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 70
    .line 71
    #@47
    .line 72
    move-result-wide v2

    #@48
    .line 73
    invoke-virtual {p1, v2, v3}, Landroid/os/Parcel;->writeDouble(D)V

    .line 74
    .line 75
    #@4b
    .line 76
    :goto_1
    invoke-static {p1, v1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 77
    .line 78
    #@4e
    .line 79
    return-void
.end method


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
    move-object v8, v2

    #@b
    .line 12
    move-object v11, v8

    #@c
    .line 13
    move-object v12, v11

    #@d
    .line 14
    move-object v13, v12

    #@e
    .line 15
    move-object v14, v13

    #@f
    .line 16
    move-object v15, v14

    #@10
    .line 17
    move-wide v9, v3

    #@11
    .line 18
    const/4 v7, 0x0

    #@12
    .line 19
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v3

    #@16
    .line 23
    if-ge v3, v1, :cond_3

    .line 24
    #@18
    .line 25
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v3

    #@1c
    .line 29
    int-to-char v4, v3

    #@1d
    .line 30
    const/16 v5, 0x8

    .line 31
    #@1f
    .line 32
    packed-switch v4, :pswitch_data_0

    .line 33
    .line 34
    #@22
    .line 35
    invoke-static {v0, v3}, Lax/jc/b;->m(Landroid/os/Parcel;I)V

    .line 36
    .line 37
    #@25
    .line 38
    goto :goto_0

    #@26
    .line 39
    :pswitch_0
    invoke-static {v0, v3}, Lax/jc/b;->l(Landroid/os/Parcel;I)I

    .line 40
    .line 41
    #@29
    .line 42
    move-result v3

    #@2a
    .line 43
    if-nez v3, :cond_0

    .line 44
    #@2c
    .line 45
    move-object v15, v2

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_0
    invoke-static {v0, v3, v5}, Lax/jc/b;->o(Landroid/os/Parcel;II)V

    .line 48
    .line 49
    #@31
    .line 50
    invoke-virtual {v0}, Landroid/os/Parcel;->readDouble()D

    .line 51
    .line 52
    #@34
    .line 53
    move-result-wide v3

    #@35
    .line 54
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v3

    #@39
    .line 58
    move-object v15, v3

    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :pswitch_1
    invoke-static {v0, v3}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v14

    #@3f
    .line 64
    goto :goto_0

    #@40
    .line 65
    :pswitch_2
    invoke-static {v0, v3}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v13

    #@44
    .line 69
    goto :goto_0

    #@45
    .line 70
    :pswitch_3
    invoke-static {v0, v3}, Lax/jc/b;->l(Landroid/os/Parcel;I)I

    .line 71
    .line 72
    #@48
    .line 73
    move-result v3

    #@49
    .line 74
    if-nez v3, :cond_1

    .line 75
    #@4b
    .line 76
    move-object v12, v2

    #@4c
    .line 77
    goto :goto_0

    #@4d
    .line 78
    :cond_1
    const/4 v4, 0x4

    #@4e
    .line 79
    invoke-static {v0, v3, v4}, Lax/jc/b;->o(Landroid/os/Parcel;II)V

    .line 80
    .line 81
    #@51
    .line 82
    invoke-virtual {v0}, Landroid/os/Parcel;->readFloat()F

    .line 83
    .line 84
    #@54
    .line 85
    move-result v3

    #@55
    .line 86
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v3

    #@59
    .line 90
    move-object v12, v3

    #@5a
    .line 91
    goto :goto_0

    #@5b
    .line 92
    :pswitch_4
    invoke-static {v0, v3}, Lax/jc/b;->l(Landroid/os/Parcel;I)I

    .line 93
    .line 94
    #@5e
    .line 95
    move-result v3

    #@5f
    .line 96
    if-nez v3, :cond_2

    .line 97
    #@61
    .line 98
    move-object v11, v2

    #@62
    .line 99
    goto :goto_0

    #@63
    .line 100
    :cond_2
    invoke-static {v0, v3, v5}, Lax/jc/b;->o(Landroid/os/Parcel;II)V

    .line 101
    .line 102
    #@66
    .line 103
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 104
    .line 105
    #@69
    .line 106
    move-result-wide v3

    #@6a
    .line 107
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-object v3

    #@6e
    .line 111
    move-object v11, v3

    #@6f
    .line 112
    goto :goto_0

    #@70
    .line 113
    :pswitch_5
    invoke-static {v0, v3}, Lax/jc/b;->k(Landroid/os/Parcel;I)J

    .line 114
    .line 115
    #@73
    .line 116
    move-result-wide v3

    #@74
    .line 117
    move-wide v9, v3

    #@75
    .line 118
    goto :goto_0

    #@76
    .line 119
    :pswitch_6
    invoke-static {v0, v3}, Lax/jc/b;->c(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object v8

    #@7a
    .line 123
    goto :goto_0

    #@7b
    .line 124
    :pswitch_7
    invoke-static {v0, v3}, Lax/jc/b;->j(Landroid/os/Parcel;I)I

    .line 125
    .line 126
    #@7e
    .line 127
    move-result v3

    #@7f
    .line 128
    move v7, v3

    #@80
    .line 129
    goto :goto_0

    #@81
    .line 130
    :cond_3
    invoke-static {v0, v1}, Lax/jc/b;->g(Landroid/os/Parcel;I)V

    .line 131
    .line 132
    #@84
    .line 133
    new-instance v6, Lax/bd/f9;

    .line 134
    #@86
    .line 135
    invoke-direct/range {v6 .. v15}, Lax/bd/f9;-><init>(ILjava/lang/String;JLjava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V

    .line 136
    .line 137
    #@89
    .line 138
    return-object v6

    #@8a
    :pswitch_data_0
    .packed-switch 0x1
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
    new-array p1, p1, [Lax/bd/f9;

    .line 2
    #@2
    .line 3
    return-object p1
.end method
