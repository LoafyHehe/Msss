# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 7 methods • 0 annotations • max 29 registers

.class public final Lax/bd/a8;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lax/nf/x;


# direct methods
.method static constructor <clinit>()V
    .locals 25

    #@0
    .line 1
    const-string v10, "AuthorizePurpose7"

    .line 2
    #@2
    .line 3
    const-string v11, "PurposeDiagnostics"

    .line 4
    #@4
    .line 5
    const-string v0, "Purpose7"

    .line 6
    #@6
    .line 7
    const-string v1, "CmpSdkID"

    .line 8
    #@8
    .line 9
    const-string v2, "PublisherCC"

    .line 10
    #@a
    .line 11
    const-string v3, "PublisherRestrictions1"

    .line 12
    #@c
    .line 13
    const-string v4, "PublisherRestrictions3"

    .line 14
    #@e
    .line 15
    const-string v5, "PublisherRestrictions4"

    .line 16
    #@10
    .line 17
    const-string v6, "PublisherRestrictions7"

    .line 18
    #@12
    .line 19
    const-string v7, "AuthorizePurpose1"

    .line 20
    #@14
    .line 21
    const-string v8, "AuthorizePurpose3"

    .line 22
    #@16
    .line 23
    const-string v9, "AuthorizePurpose4"

    .line 24
    #@18
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v24

    #@1c
    .line 29
    const-string v22, "Purpose3"

    .line 30
    #@1e
    .line 31
    const-string v23, "Purpose4"

    .line 32
    #@20
    .line 33
    const-string v12, "Version"

    .line 34
    #@22
    .line 35
    const-string v13, "GoogleConsent"

    .line 36
    #@24
    .line 37
    const-string v14, "VendorConsent"

    .line 38
    #@26
    .line 39
    const-string v15, "VendorLegitimateInterest"

    .line 40
    #@28
    .line 41
    const-string v16, "gdprApplies"

    .line 42
    #@2a
    .line 43
    const-string v17, "EnableAdvertiserConsentMode"

    .line 44
    #@2c
    .line 45
    const-string v18, "PolicyVersion"

    .line 46
    #@2e
    .line 47
    const-string v19, "PurposeConsents"

    .line 48
    #@30
    .line 49
    const-string v20, "PurposeOneTreatment"

    .line 50
    #@32
    .line 51
    const-string v21, "Purpose1"

    .line 52
    #@34
    .line 53
    invoke-static/range {v12 .. v24}, Lax/nf/x;->G(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Lax/nf/x;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v0

    #@38
    .line 57
    sput-object v0, Lax/bd/a8;->a:Lax/nf/x;

    .line 58
    #@3a
    .line 59
    return-void
.end method

.method public static a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    const-string v0, ""

    .line 2
    #@2
    .line 3
    :try_start_0
    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    #@6
    .line 7
    return-object p0

    #@7
    .line 8
    :catch_0
    return-object v0
.end method

.method public static final b(Lax/xc/u7;Lax/nf/y;Lax/nf/y;Lax/nf/z;[CIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Z
    .locals 16

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move-object/from16 v1, p1

    .line 4
    #@4
    .line 5
    move-object/from16 v2, p2

    .line 6
    #@6
    .line 7
    move-object/from16 v3, p4

    .line 8
    #@8
    .line 9
    move-object/from16 v4, p9

    .line 10
    #@a
    .line 11
    move-object/from16 v5, p10

    .line 12
    #@c
    .line 13
    move/from16 v6, p11

    .line 14
    #@e
    .line 15
    move/from16 v7, p12

    .line 16
    #@10
    .line 17
    invoke-static {v0}, Lax/bd/a8;->c(Lax/xc/u7;)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v8

    #@14
    .line 21
    const/16 v9, 0x32

    .line 22
    #@16
    .line 23
    const/4 v10, 0x1

    #@17
    .line 24
    if-lez v8, :cond_1

    .line 25
    #@19
    .line 26
    move/from16 v11, p6

    .line 27
    #@1b
    .line 28
    if-ne v11, v10, :cond_0

    .line 29
    #@1d
    .line 30
    move/from16 v11, p5

    .line 31
    #@1f
    .line 32
    if-eq v11, v10, :cond_1

    .line 33
    #@21
    .line 34
    :cond_0
    aput-char v9, v3, v8

    .line 35
    #@23
    .line 36
    :cond_1
    sget-object v11, Lax/xc/v7;->n0:Lax/xc/v7;

    .line 37
    #@25
    .line 38
    invoke-virtual {v2, v0, v11}, Lax/nf/y;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v12

    #@29
    .line 42
    check-cast v12, Lax/xc/v7;

    .line 43
    #@2b
    .line 44
    sget-object v13, Lax/xc/v7;->X:Lax/xc/v7;

    .line 45
    #@2d
    .line 46
    if-ne v12, v13, :cond_2

    .line 47
    #@2f
    .line 48
    const/16 v0, 0x33

    .line 49
    #@31
    .line 50
    goto/16 :goto_2

    .line 51
    #@33
    .line 52
    :cond_2
    sget-object v12, Lax/xc/u7;->X:Lax/xc/u7;

    .line 53
    #@35
    .line 54
    if-ne v0, v12, :cond_4

    .line 55
    #@37
    .line 56
    move/from16 v12, p7

    .line 57
    #@39
    .line 58
    if-ne v12, v10, :cond_4

    .line 59
    #@3b
    .line 60
    move-object/from16 v12, p3

    .line 61
    #@3d
    .line 62
    move-object/from16 v13, p8

    .line 63
    #@3f
    .line 64
    invoke-virtual {v12, v13}, Lax/nf/v;->contains(Ljava/lang/Object;)Z

    .line 65
    .line 66
    #@42
    .line 67
    move-result v12

    #@43
    .line 68
    if-eqz v12, :cond_4

    .line 69
    #@45
    .line 70
    if-lez v8, :cond_3

    .line 71
    #@47
    .line 72
    aget-char v0, v3, v8

    .line 73
    #@49
    .line 74
    if-eq v0, v9, :cond_3

    .line 75
    #@4b
    .line 76
    const/16 v0, 0x31

    .line 77
    #@4d
    .line 78
    aput-char v0, v3, v8

    .line 79
    #@4f
    .line 80
    :cond_3
    return v10

    #@50
    .line 81
    :cond_4
    invoke-virtual {v1, v0}, Lax/nf/y;->containsKey(Ljava/lang/Object;)Z

    .line 82
    .line 83
    #@53
    .line 84
    move-result v12

    #@54
    .line 85
    const/16 v13, 0x30

    .line 86
    #@56
    .line 87
    if-nez v12, :cond_5

    .line 88
    #@58
    .line 89
    :goto_0
    const/16 v0, 0x30

    .line 90
    #@5a
    .line 91
    goto :goto_2

    #@5b
    .line 92
    :cond_5
    invoke-virtual {v1, v0}, Lax/nf/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v1

    #@5f
    .line 96
    check-cast v1, Lax/bd/z7;

    .line 97
    #@61
    .line 98
    if-nez v1, :cond_6

    .line 99
    #@63
    .line 100
    goto :goto_0

    #@64
    .line 101
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 102
    .line 103
    #@67
    .line 104
    move-result v1

    #@68
    .line 105
    const/16 v12, 0x38

    .line 106
    #@6a
    .line 107
    sget-object v14, Lax/xc/v7;->Z:Lax/xc/v7;

    .line 108
    #@6c
    .line 109
    if-eqz v1, :cond_d

    .line 110
    #@6e
    .line 111
    sget-object v15, Lax/xc/v7;->Y:Lax/xc/v7;

    .line 112
    #@70
    .line 113
    if-eq v1, v10, :cond_b

    .line 114
    #@72
    .line 115
    const/4 v10, 0x2

    #@73
    .line 116
    if-eq v1, v10, :cond_9

    .line 117
    #@75
    .line 118
    const/4 v10, 0x3

    #@76
    .line 119
    if-eq v1, v10, :cond_7

    .line 120
    #@78
    .line 121
    goto :goto_0

    #@79
    .line 122
    :cond_7
    invoke-virtual {v2, v0, v11}, Lax/nf/y;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v1

    #@7d
    .line 126
    check-cast v1, Lax/xc/v7;

    .line 127
    #@7f
    .line 128
    if-ne v1, v15, :cond_8

    .line 129
    #@81
    .line 130
    invoke-static {v0, v3, v4, v6}, Lax/bd/a8;->e(Lax/xc/u7;[CLjava/lang/String;Z)Z

    .line 131
    .line 132
    #@84
    .line 133
    move-result v0

    #@85
    .line 134
    return v0

    #@86
    .line 135
    :cond_8
    invoke-static {v0, v3, v5, v7}, Lax/bd/a8;->f(Lax/xc/u7;[CLjava/lang/String;Z)Z

    .line 136
    .line 137
    #@89
    .line 138
    move-result v0

    #@8a
    .line 139
    return v0

    #@8b
    .line 140
    :cond_9
    invoke-virtual {v2, v0, v11}, Lax/nf/y;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-object v1

    #@8f
    .line 144
    check-cast v1, Lax/xc/v7;

    .line 145
    #@91
    .line 146
    if-ne v1, v14, :cond_a

    .line 147
    #@93
    .line 148
    invoke-static {v0, v3, v5, v7}, Lax/bd/a8;->f(Lax/xc/u7;[CLjava/lang/String;Z)Z

    .line 149
    .line 150
    #@96
    .line 151
    move-result v0

    #@97
    .line 152
    return v0

    #@98
    .line 153
    :cond_a
    invoke-static {v0, v3, v4, v6}, Lax/bd/a8;->e(Lax/xc/u7;[CLjava/lang/String;Z)Z

    .line 154
    .line 155
    #@9b
    .line 156
    move-result v0

    #@9c
    .line 157
    return v0

    #@9d
    .line 158
    :cond_b
    invoke-virtual {v2, v0, v11}, Lax/nf/y;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    #@a0
    .line 161
    move-result-object v1

    #@a1
    .line 162
    check-cast v1, Lax/xc/v7;

    .line 163
    #@a3
    .line 164
    if-ne v1, v15, :cond_c

    .line 165
    #@a5
    .line 166
    :goto_1
    const/16 v0, 0x38

    .line 167
    #@a7
    .line 168
    goto :goto_2

    #@a8
    .line 169
    :cond_c
    invoke-static {v0, v3, v5, v7}, Lax/bd/a8;->f(Lax/xc/u7;[CLjava/lang/String;Z)Z

    .line 170
    .line 171
    #@ab
    .line 172
    move-result v0

    #@ac
    .line 173
    return v0

    #@ad
    .line 174
    :cond_d
    invoke-virtual {v2, v0, v11}, Lax/nf/y;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    #@b0
    .line 177
    move-result-object v1

    #@b1
    .line 178
    check-cast v1, Lax/xc/v7;

    .line 179
    #@b3
    .line 180
    if-ne v1, v14, :cond_f

    .line 181
    #@b5
    .line 182
    goto :goto_1

    #@b6
    .line 183
    :goto_2
    if-lez v8, :cond_e

    .line 184
    #@b8
    .line 185
    aget-char v1, v3, v8

    .line 186
    #@ba
    .line 187
    if-eq v1, v9, :cond_e

    .line 188
    #@bc
    .line 189
    aput-char v0, v3, v8

    .line 190
    #@be
    .line 191
    :cond_e
    const/4 v0, 0x0

    #@bf
    .line 192
    return v0

    #@c0
    .line 193
    :cond_f
    invoke-static {v0, v3, v4, v6}, Lax/bd/a8;->e(Lax/xc/u7;[CLjava/lang/String;Z)Z

    .line 194
    .line 195
    #@c3
    .line 196
    move-result v0

    #@c4
    .line 197
    return v0
.end method

.method public static final c(Lax/xc/u7;)I
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/xc/u7;->X:Lax/xc/u7;

    .line 2
    #@2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 p0, 0x1

    #@5
    .line 6
    return p0

    #@6
    .line 7
    :cond_0
    sget-object v0, Lax/xc/u7;->Z:Lax/xc/u7;

    .line 8
    #@8
    .line 9
    if-ne p0, v0, :cond_1

    .line 10
    #@a
    .line 11
    const/4 p0, 0x2

    #@b
    .line 12
    return p0

    #@c
    .line 13
    :cond_1
    sget-object v0, Lax/xc/u7;->n0:Lax/xc/u7;

    .line 14
    #@e
    .line 15
    if-ne p0, v0, :cond_2

    .line 16
    #@10
    .line 17
    const/4 p0, 0x3

    #@11
    .line 18
    return p0

    #@12
    .line 19
    :cond_2
    sget-object v0, Lax/xc/u7;->o0:Lax/xc/u7;

    .line 20
    #@14
    .line 21
    if-ne p0, v0, :cond_3

    .line 22
    #@16
    .line 23
    const/4 p0, 0x4

    #@17
    .line 24
    return p0

    #@18
    .line 25
    :cond_3
    const/4 p0, -0x1

    #@19
    .line 26
    return p0
.end method

.method public static final d(Lax/xc/u7;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    const-string v1, "0"

    .line 6
    #@6
    .line 7
    if-nez v0, :cond_0

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    if-lt v0, v2, :cond_0

    .line 18
    #@12
    .line 19
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v0

    #@16
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    #@18
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    #@1b
    .line 28
    move-result p1

    #@1c
    .line 29
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p1

    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_0
    move-object p1, v1

    #@22
    .line 35
    :goto_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result v0

    #@26
    .line 39
    if-nez v0, :cond_1

    .line 40
    #@28
    .line 41
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v0

    #@2c
    .line 45
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v2

    #@30
    .line 49
    if-lt v0, v2, :cond_1

    .line 50
    #@32
    .line 51
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 52
    .line 53
    #@35
    .line 54
    move-result p0

    #@36
    .line 55
    add-int/lit8 p0, p0, -0x1

    .line 56
    #@38
    .line 57
    invoke-virtual {p2, p0}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    #@3b
    .line 60
    move-result p0

    #@3c
    .line 61
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v1

    #@40
    .line 65
    :cond_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object p0

    #@44
    .line 69
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object p1

    #@48
    .line 73
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object p0

    #@4c
    .line 77
    return-object p0
.end method

.method public static final e(Lax/xc/u7;[CLjava/lang/String;Z)Z
    .locals 4

    #@0
    .line 1
    invoke-static {p0}, Lax/bd/a8;->c(Lax/xc/u7;)I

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
    const/16 v2, 0x32

    .line 7
    #@7
    .line 8
    if-nez p3, :cond_0

    .line 9
    #@9
    .line 10
    const/16 p0, 0x34

    .line 11
    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result p3

    #@10
    .line 17
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v3

    #@14
    .line 21
    if-ge p3, v3, :cond_2

    .line 22
    #@16
    .line 23
    const/16 p0, 0x30

    .line 24
    #@18
    .line 25
    :goto_0
    if-lez v0, :cond_1

    .line 26
    #@1a
    .line 27
    aget-char p2, p1, v0

    .line 28
    #@1c
    .line 29
    if-eq p2, v2, :cond_1

    .line 30
    #@1e
    .line 31
    aput-char p0, p1, v0

    .line 32
    #@20
    .line 33
    :cond_1
    return v1

    #@21
    .line 34
    :cond_2
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 35
    .line 36
    #@24
    .line 37
    move-result p0

    #@25
    .line 38
    add-int/lit8 p0, p0, -0x1

    .line 39
    #@27
    .line 40
    invoke-virtual {p2, p0}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    #@2a
    .line 43
    move-result p0

    #@2b
    .line 44
    const/16 p2, 0x31

    .line 45
    #@2d
    .line 46
    if-ne p0, p2, :cond_3

    .line 47
    #@2f
    .line 48
    const/4 v1, 0x1

    #@30
    .line 49
    :cond_3
    if-lez v0, :cond_5

    .line 50
    #@32
    .line 51
    aget-char p3, p1, v0

    .line 52
    #@34
    .line 53
    if-eq p3, v2, :cond_5

    .line 54
    #@36
    .line 55
    if-ne p0, p2, :cond_4

    .line 56
    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_4
    const/16 p2, 0x36

    .line 59
    #@3b
    .line 60
    :goto_1
    aput-char p2, p1, v0

    .line 61
    #@3d
    .line 62
    :cond_5
    return v1
.end method

.method public static final f(Lax/xc/u7;[CLjava/lang/String;Z)Z
    .locals 4

    #@0
    .line 1
    invoke-static {p0}, Lax/bd/a8;->c(Lax/xc/u7;)I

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
    const/16 v2, 0x32

    .line 7
    #@7
    .line 8
    if-nez p3, :cond_0

    .line 9
    #@9
    .line 10
    const/16 p0, 0x35

    .line 11
    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result p3

    #@10
    .line 17
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v3

    #@14
    .line 21
    if-ge p3, v3, :cond_2

    .line 22
    #@16
    .line 23
    const/16 p0, 0x30

    .line 24
    #@18
    .line 25
    :goto_0
    if-lez v0, :cond_1

    .line 26
    #@1a
    .line 27
    aget-char p2, p1, v0

    .line 28
    #@1c
    .line 29
    if-eq p2, v2, :cond_1

    .line 30
    #@1e
    .line 31
    aput-char p0, p1, v0

    .line 32
    #@20
    .line 33
    :cond_1
    return v1

    #@21
    .line 34
    :cond_2
    invoke-virtual {p0}, Lax/xc/u7;->a()I

    .line 35
    .line 36
    #@24
    .line 37
    move-result p0

    #@25
    .line 38
    add-int/lit8 p0, p0, -0x1

    .line 39
    #@27
    .line 40
    invoke-virtual {p2, p0}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    #@2a
    .line 43
    move-result p0

    #@2b
    .line 44
    const/16 p2, 0x31

    .line 45
    #@2d
    .line 46
    if-ne p0, p2, :cond_3

    .line 47
    #@2f
    .line 48
    const/4 v1, 0x1

    #@30
    .line 49
    :cond_3
    if-lez v0, :cond_5

    .line 50
    #@32
    .line 51
    aget-char p3, p1, v0

    .line 52
    #@34
    .line 53
    if-eq p3, v2, :cond_5

    .line 54
    #@36
    .line 55
    if-ne p0, p2, :cond_4

    .line 56
    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_4
    const/16 p2, 0x37

    .line 59
    #@3b
    .line 60
    :goto_1
    aput-char p2, p1, v0

    .line 61
    #@3d
    .line 62
    :cond_5
    return v1
.end method
