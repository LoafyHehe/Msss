# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 9 methods • 0 annotations • max 10 registers

.class public final Lax/bd/y7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Ljava/util/Map;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 7

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v1, Lax/bd/a8;->a:Lax/nf/x;

    .line 7
    #@7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v2

    #@b
    .line 12
    const/4 v3, 0x0

    #@c
    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    #@e
    .line 15
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v4

    #@12
    .line 19
    check-cast v4, Ljava/lang/String;

    .line 20
    #@14
    .line 21
    iget-object v5, p0, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 22
    #@16
    .line 23
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v6

    #@1a
    .line 27
    if-nez v6, :cond_0

    .line 28
    #@1c
    .line 29
    goto :goto_1

    #@1d
    .line 30
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v6

    #@21
    .line 34
    if-lez v6, :cond_1

    .line 35
    #@23
    .line 36
    const-string v6, ";"

    .line 37
    #@25
    .line 38
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    #@28
    .line 41
    :cond_1
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    #@2b
    .line 44
    const-string v6, "="

    .line 45
    #@2d
    .line 46
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    #@30
    .line 49
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v4

    #@34
    .line 53
    check-cast v4, Ljava/lang/String;

    .line 54
    #@36
    .line 55
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    #@39
    .line 58
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 59
    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v0

    #@40
    .line 65
    return-object v0
.end method

.method public final b()Landroid/os/Bundle;
    .locals 8

    #@0
    .line 1
    sget-object v0, Lax/bd/a1;->a1:Lax/bd/z0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-virtual {v0, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v2

    #@7
    .line 8
    check-cast v2, Ljava/lang/Boolean;

    .line 9
    #@9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v2

    #@d
    .line 14
    const-string v3, "EnableAdvertiserConsentMode"

    .line 15
    #@f
    .line 16
    const-string v4, "gdprApplies"

    .line 17
    #@11
    .line 18
    const-string v5, "1"

    .line 19
    #@13
    .line 20
    iget-object v6, p0, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 21
    #@15
    .line 22
    if-eqz v2, :cond_0

    .line 23
    #@17
    .line 24
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v2

    #@1b
    .line 28
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v2

    #@1f
    .line 32
    if-eqz v2, :cond_8

    .line 33
    #@21
    .line 34
    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v2

    #@25
    .line 38
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result v2

    #@29
    .line 42
    if-eqz v2, :cond_8

    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_0
    const-string v2, "GoogleConsent"

    .line 46
    #@2e
    .line 47
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v2

    #@32
    .line 51
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v2

    #@36
    .line 55
    if-eqz v2, :cond_8

    .line 56
    #@38
    .line 57
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v2

    #@3c
    .line 61
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    #@3f
    .line 64
    move-result v2

    #@40
    .line 65
    if-eqz v2, :cond_8

    .line 66
    #@42
    .line 67
    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v2

    #@46
    .line 71
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    #@49
    .line 74
    move-result v2

    #@4a
    .line 75
    if-eqz v2, :cond_8

    .line 76
    #@4c
    .line 77
    :goto_0
    invoke-virtual {v0, v1}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v0

    #@50
    .line 81
    check-cast v0, Ljava/lang/Boolean;

    .line 82
    #@52
    .line 83
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    #@55
    .line 86
    move-result v0

    #@56
    .line 87
    if-eqz v0, :cond_7

    .line 88
    #@58
    .line 89
    const-string v0, "Version"

    .line 90
    #@5a
    .line 91
    invoke-virtual {v6, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v0

    #@5e
    .line 95
    if-nez v0, :cond_1

    .line 96
    #@60
    .line 97
    invoke-virtual {p0}, Lax/bd/y7;->d()Landroid/os/Bundle;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object v0

    #@64
    .line 101
    return-object v0

    #@65
    .line 102
    :cond_1
    invoke-virtual {p0}, Lax/bd/y7;->e()I

    .line 103
    .line 104
    #@68
    .line 105
    move-result v0

    #@69
    .line 106
    if-gez v0, :cond_2

    .line 107
    #@6b
    .line 108
    goto/16 :goto_4

    .line 109
    #@6d
    .line 110
    :cond_2
    new-instance v0, Landroid/os/Bundle;

    .line 111
    #@6f
    .line 112
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 113
    .line 114
    #@72
    .line 115
    const-string v1, "AuthorizePurpose1"

    .line 116
    #@74
    .line 117
    invoke-virtual {v6, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v2

    #@78
    .line 121
    invoke-static {v2, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    #@7b
    .line 124
    move-result v2

    #@7c
    .line 125
    const-string v3, "granted"

    .line 126
    #@7e
    .line 127
    const-string v4, "denied"

    .line 128
    #@80
    .line 129
    const/4 v7, 0x1

    #@81
    .line 130
    if-eq v7, v2, :cond_3

    .line 131
    #@83
    .line 132
    move-object v2, v4

    #@84
    .line 133
    goto :goto_1

    #@85
    .line 134
    :cond_3
    move-object v2, v3

    #@86
    .line 135
    :goto_1
    const-string v7, "ad_storage"

    .line 136
    #@88
    .line 137
    invoke-virtual {v0, v7, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    #@8b
    .line 140
    const-string v2, "AuthorizePurpose3"

    .line 141
    #@8d
    .line 142
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    #@90
    .line 145
    move-result-object v2

    #@91
    .line 146
    invoke-static {v2, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    .line 148
    #@94
    .line 149
    move-result v2

    #@95
    .line 150
    if-eqz v2, :cond_4

    .line 151
    #@97
    .line 152
    const-string v2, "AuthorizePurpose4"

    .line 153
    #@99
    .line 154
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    #@9c
    .line 157
    move-result-object v2

    #@9d
    .line 158
    invoke-static {v2, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    #@a0
    .line 161
    move-result v2

    #@a1
    .line 162
    if-eqz v2, :cond_4

    .line 163
    #@a3
    .line 164
    move-object v2, v3

    #@a4
    .line 165
    goto :goto_2

    #@a5
    .line 166
    :cond_4
    move-object v2, v4

    #@a6
    .line 167
    :goto_2
    const-string v7, "ad_personalization"

    .line 168
    #@a8
    .line 169
    invoke-virtual {v0, v7, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    #@ab
    .line 172
    invoke-virtual {p0}, Lax/bd/y7;->e()I

    .line 173
    .line 174
    #@ae
    .line 175
    move-result v2

    #@af
    .line 176
    const/4 v7, 0x4

    #@b0
    .line 177
    if-lt v2, v7, :cond_6

    .line 178
    #@b2
    .line 179
    invoke-virtual {v6, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-object v1

    #@b6
    .line 183
    invoke-static {v1, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    .line 185
    #@b9
    .line 186
    move-result v1

    #@ba
    .line 187
    if-eqz v1, :cond_5

    .line 188
    #@bc
    .line 189
    const-string v1, "AuthorizePurpose7"

    .line 190
    #@be
    .line 191
    invoke-virtual {v6, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    #@c1
    .line 194
    move-result-object v1

    #@c2
    .line 195
    invoke-static {v1, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    .line 197
    #@c5
    .line 198
    move-result v1

    #@c6
    .line 199
    if-eqz v1, :cond_5

    .line 200
    #@c8
    .line 201
    goto :goto_3

    #@c9
    .line 202
    :cond_5
    move-object v3, v4

    #@ca
    .line 203
    :goto_3
    const-string v1, "ad_user_data"

    .line 204
    #@cc
    .line 205
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    #@cf
    .line 208
    :cond_6
    return-object v0

    #@d0
    .line 209
    :cond_7
    invoke-virtual {p0}, Lax/bd/y7;->d()Landroid/os/Bundle;

    .line 210
    .line 211
    #@d3
    .line 212
    move-result-object v0

    #@d4
    .line 213
    return-object v0

    #@d5
    .line 214
    :cond_8
    :goto_4
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 215
    #@d7
    .line 216
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    #@4
    .line 5
    const-string v2, "1"

    .line 6
    #@6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    const/4 v3, -0x1

    #@a
    .line 11
    :try_start_0
    const-string v4, "CmpSdkID"

    .line 12
    #@c
    .line 13
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v4

    #@10
    .line 17
    check-cast v4, Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v5

    #@16
    .line 23
    if-nez v5, :cond_0

    .line 24
    #@18
    .line 25
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :catch_0
    nop

    #@1e
    .line 31
    :cond_0
    :goto_0
    const/16 v4, 0x3f

    .line 32
    #@20
    .line 33
    const-string v5, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_"

    .line 34
    #@22
    .line 35
    if-ltz v3, :cond_1

    .line 36
    #@24
    .line 37
    const/16 v6, 0xfff

    .line 38
    #@26
    .line 39
    if-gt v3, v6, :cond_1

    .line 40
    #@28
    .line 41
    shr-int/lit8 v6, v3, 0x6

    .line 42
    #@2a
    .line 43
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v6

    #@2e
    .line 47
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    #@31
    .line 50
    and-int/2addr v3, v4

    #@32
    .line 51
    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    #@35
    .line 54
    move-result v3

    #@36
    .line 55
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    #@39
    .line 58
    goto :goto_1

    #@3a
    .line 59
    :cond_1
    const-string v3, "00"

    .line 60
    #@3c
    .line 61
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    #@3f
    .line 64
    :goto_1
    invoke-virtual {p0}, Lax/bd/y7;->e()I

    .line 65
    .line 66
    #@42
    .line 67
    move-result v3

    #@43
    .line 68
    if-ltz v3, :cond_2

    .line 69
    #@45
    .line 70
    if-gt v3, v4, :cond_2

    .line 71
    #@47
    .line 72
    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    .line 73
    .line 74
    #@4a
    .line 75
    move-result v3

    #@4b
    .line 76
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    #@4e
    .line 79
    goto :goto_2

    #@4f
    .line 80
    :cond_2
    const-string v3, "0"

    .line 81
    #@51
    .line 82
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    #@54
    .line 85
    :goto_2
    const-string v3, "gdprApplies"

    .line 86
    #@56
    .line 87
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v3

    #@5a
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    #@5d
    .line 94
    move-result v3

    #@5e
    .line 95
    const/4 v4, 0x1

    #@5f
    .line 96
    if-eq v4, v3, :cond_3

    .line 97
    #@61
    .line 98
    const/4 v3, 0x0

    #@62
    .line 99
    goto :goto_3

    #@63
    .line 100
    :cond_3
    const/4 v3, 0x2

    #@64
    .line 101
    :goto_3
    const-string v4, "EnableAdvertiserConsentMode"

    .line 102
    #@66
    .line 103
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object v0

    #@6a
    .line 107
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    #@6d
    .line 110
    move-result v0

    #@6e
    .line 111
    or-int/lit8 v2, v3, 0x4

    .line 112
    #@70
    .line 113
    if-eqz v0, :cond_4

    .line 114
    #@72
    .line 115
    or-int/lit8 v2, v3, 0xc

    .line 116
    #@74
    .line 117
    :cond_4
    invoke-virtual {v5, v2}, Ljava/lang/String;->charAt(I)C

    .line 118
    .line 119
    #@77
    .line 120
    move-result v0

    #@78
    .line 121
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    #@7b
    .line 124
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-object v0

    #@7f
    .line 128
    return-object v0
.end method

.method public final d()Landroid/os/Bundle;
    .locals 9

    #@0
    .line 1
    const-string v0, "1"

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 4
    #@4
    .line 5
    const-string v2, "GoogleConsent"

    .line 6
    #@6
    .line 7
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v2

    #@a
    .line 11
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v0

    #@e
    .line 15
    if-nez v0, :cond_0

    .line 16
    #@10
    .line 17
    goto/16 :goto_2

    .line 18
    #@12
    .line 19
    :cond_0
    invoke-virtual {p0}, Lax/bd/y7;->e()I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v0

    #@16
    .line 23
    if-ltz v0, :cond_7

    .line 24
    #@18
    .line 25
    const-string v2, "PurposeConsents"

    .line 26
    #@1a
    .line 27
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v1

    #@1e
    .line 31
    check-cast v1, Ljava/lang/String;

    .line 32
    #@20
    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result v2

    #@24
    .line 37
    if-nez v2, :cond_7

    .line 38
    #@26
    .line 39
    new-instance v2, Landroid/os/Bundle;

    .line 40
    #@28
    .line 41
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v3

    #@2f
    .line 48
    const/4 v4, 0x0

    #@30
    .line 49
    const-string v5, "denied"

    .line 50
    #@32
    .line 51
    const-string v6, "granted"

    .line 52
    #@34
    .line 53
    const/16 v7, 0x31

    .line 54
    #@36
    .line 55
    if-lez v3, :cond_2

    .line 56
    #@38
    .line 57
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v3

    #@3c
    .line 61
    if-ne v3, v7, :cond_1

    .line 62
    #@3e
    .line 63
    move-object v3, v6

    #@3f
    .line 64
    goto :goto_0

    #@40
    .line 65
    :cond_1
    move-object v3, v5

    #@41
    .line 66
    :goto_0
    const-string v8, "ad_storage"

    .line 67
    #@43
    .line 68
    invoke-virtual {v2, v8, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    #@46
    .line 71
    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    #@49
    .line 74
    move-result v3

    #@4a
    .line 75
    const/4 v8, 0x3

    #@4b
    .line 76
    if-le v3, v8, :cond_4

    .line 77
    #@4d
    .line 78
    const/4 v3, 0x2

    #@4e
    .line 79
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 80
    .line 81
    #@51
    .line 82
    move-result v3

    #@52
    .line 83
    if-ne v3, v7, :cond_3

    .line 84
    #@54
    .line 85
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 86
    .line 87
    #@57
    .line 88
    move-result v3

    #@58
    .line 89
    if-ne v3, v7, :cond_3

    .line 90
    #@5a
    .line 91
    move-object v3, v6

    #@5b
    .line 92
    goto :goto_1

    #@5c
    .line 93
    :cond_3
    move-object v3, v5

    #@5d
    .line 94
    :goto_1
    const-string v8, "ad_personalization"

    .line 95
    #@5f
    .line 96
    invoke-virtual {v2, v8, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    #@62
    .line 99
    :cond_4
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 100
    .line 101
    #@65
    .line 102
    move-result v3

    #@66
    .line 103
    const/4 v8, 0x6

    #@67
    .line 104
    if-le v3, v8, :cond_6

    .line 105
    #@69
    .line 106
    const/4 v3, 0x4

    #@6a
    .line 107
    if-lt v0, v3, :cond_6

    .line 108
    #@6c
    .line 109
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 110
    .line 111
    #@6f
    .line 112
    move-result v0

    #@70
    .line 113
    if-ne v0, v7, :cond_5

    .line 114
    #@72
    .line 115
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 116
    .line 117
    #@75
    .line 118
    move-result v0

    #@76
    .line 119
    if-ne v0, v7, :cond_5

    .line 120
    #@78
    .line 121
    move-object v5, v6

    #@79
    .line 122
    :cond_5
    const-string v0, "ad_user_data"

    .line 123
    #@7b
    .line 124
    invoke-virtual {v2, v0, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    #@7e
    .line 127
    :cond_6
    return-object v2

    #@7f
    .line 128
    :cond_7
    :goto_2
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 129
    #@81
    .line 130
    return-object v0
.end method

.method public final e()I
    .locals 2

    #@0
    .line 1
    :try_start_0
    iget-object v0, p0, Lax/bd/y7;->a:Ljava/util/HashMap;

    .line 2
    #@2
    .line 3
    const-string v1, "PolicyVersion"

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    #@a
    .line 11
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    if-nez v1, :cond_0

    .line 16
    #@10
    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@14
    .line 21
    return v0

    #@15
    .line 22
    :catch_0
    :cond_0
    const/4 v0, -0x1

    #@16
    .line 23
    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    #@0
    .line 1
    instance-of v0, p1, Lax/bd/y7;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 p1, 0x0

    #@5
    .line 6
    return p1

    #@6
    .line 7
    :cond_0
    check-cast p1, Lax/bd/y7;

    .line 8
    #@8
    .line 9
    invoke-virtual {p0}, Lax/bd/y7;->a()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    invoke-virtual {p1}, Lax/bd/y7;->a()Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p1

    #@10
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result p1

    #@14
    .line 21
    return p1
.end method

.method public final hashCode()I
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/y7;->a()Ljava/lang/String;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/y7;->a()Ljava/lang/String;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    return-object v0
.end method
