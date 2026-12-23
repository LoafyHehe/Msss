# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 7 methods • 0 annotations • max 13 registers

.class public abstract Lax/bd/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/lang/Long;

.field public f:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/c;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput p2, p0, Lax/bd/c;->b:I

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public static d(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;
    .locals 0

    #@0
    .line 1
    if-nez p0, :cond_0

    .line 2
    #@2
    .line 3
    const/4 p0, 0x0

    #@3
    .line 4
    return-object p0

    #@4
    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result p0

    #@8
    .line 9
    if-eq p0, p1, :cond_1

    .line 10
    #@a
    .line 11
    const/4 p0, 0x1

    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_1
    const/4 p0, 0x0

    #@d
    .line 14
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p0

    #@11
    .line 18
    return-object p0
.end method

.method public static e(Ljava/lang/String;Lax/xc/m3;Lax/bd/w1;)Ljava/lang/Boolean;
    .locals 10

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    if-nez p0, :cond_0

    .line 6
    #@6
    .line 7
    goto/16 :goto_8

    .line 8
    #@8
    .line 9
    :cond_0
    invoke-virtual {p1}, Lax/xc/m3;->q()Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    if-eqz v1, :cond_f

    .line 14
    #@e
    .line 15
    invoke-virtual {p1}, Lax/xc/m3;->y()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v1

    #@12
    .line 19
    const/4 v2, 0x1

    #@13
    .line 20
    if-eq v1, v2, :cond_f

    .line 21
    #@15
    .line 22
    invoke-virtual {p1}, Lax/xc/m3;->y()I

    .line 23
    .line 24
    #@18
    .line 25
    move-result v1

    #@19
    .line 26
    const/4 v3, 0x7

    #@1a
    .line 27
    if-ne v1, v3, :cond_1

    .line 28
    #@1c
    .line 29
    invoke-virtual {p1}, Lax/xc/m3;->w()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v1

    #@20
    .line 33
    if-eqz v1, :cond_f

    .line 34
    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :cond_1
    invoke-virtual {p1}, Lax/xc/m3;->r()Z

    .line 37
    .line 38
    #@26
    .line 39
    move-result v1

    #@27
    .line 40
    if-nez v1, :cond_2

    .line 41
    #@29
    .line 42
    goto/16 :goto_8

    .line 43
    #@2b
    .line 44
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lax/xc/m3;->y()I

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v1

    #@2f
    .line 48
    invoke-virtual {p1}, Lax/xc/m3;->u()Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v4

    #@33
    .line 52
    const/4 v5, 0x2

    #@34
    .line 53
    if-nez v4, :cond_4

    .line 54
    #@36
    .line 55
    if-eq v1, v5, :cond_4

    .line 56
    #@38
    .line 57
    if-ne v1, v3, :cond_3

    .line 58
    #@3a
    .line 59
    goto :goto_1

    #@3b
    .line 60
    :cond_3
    invoke-virtual {p1}, Lax/xc/m3;->s()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v6

    #@3f
    .line 64
    sget-object v7, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 65
    #@41
    .line 66
    invoke-virtual {v6, v7}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v6

    #@45
    .line 70
    goto :goto_2

    #@46
    .line 71
    :cond_4
    :goto_1
    invoke-virtual {p1}, Lax/xc/m3;->s()Ljava/lang/String;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v6

    #@4a
    .line 75
    :goto_2
    invoke-virtual {p1}, Lax/xc/m3;->w()I

    .line 76
    .line 77
    #@4d
    .line 78
    move-result v7

    #@4e
    .line 79
    if-nez v7, :cond_5

    .line 80
    #@50
    .line 81
    move-object p1, v0

    #@51
    .line 82
    goto :goto_4

    #@52
    .line 83
    :cond_5
    invoke-virtual {p1}, Lax/xc/m3;->v()Lax/xc/m9;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object p1

    #@56
    .line 87
    if-nez v4, :cond_7

    .line 88
    #@58
    .line 89
    new-instance v7, Ljava/util/ArrayList;

    .line 90
    #@5a
    .line 91
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 92
    .line 93
    #@5d
    .line 94
    move-result v8

    #@5e
    .line 95
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 96
    .line 97
    #@61
    .line 98
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object p1

    #@65
    .line 102
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    #@68
    .line 105
    move-result v8

    #@69
    .line 106
    if-eqz v8, :cond_6

    .line 107
    #@6b
    .line 108
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v8

    #@6f
    .line 112
    check-cast v8, Ljava/lang/String;

    .line 113
    #@71
    .line 114
    sget-object v9, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 115
    #@73
    .line 116
    invoke-virtual {v8, v9}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v8

    #@77
    .line 120
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    #@7a
    .line 123
    goto :goto_3

    #@7b
    .line 124
    :cond_6
    invoke-static {v7}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-object p1

    #@7f
    .line 128
    :cond_7
    :goto_4
    if-ne v1, v5, :cond_8

    .line 129
    #@81
    .line 130
    move-object v7, v6

    #@82
    .line 131
    goto :goto_5

    #@83
    .line 132
    :cond_8
    move-object v7, v0

    #@84
    .line 133
    :goto_5
    if-ne v1, v3, :cond_9

    .line 134
    #@86
    .line 135
    if-eqz p1, :cond_f

    .line 136
    #@88
    .line 137
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 138
    .line 139
    #@8b
    .line 140
    move-result v3

    #@8c
    .line 141
    if-nez v3, :cond_f

    .line 142
    #@8e
    .line 143
    goto :goto_6

    #@8f
    .line 144
    :cond_9
    if-nez v6, :cond_a

    .line 145
    #@91
    .line 146
    goto :goto_8

    #@92
    .line 147
    :cond_a
    :goto_6
    if-nez v4, :cond_b

    .line 148
    #@94
    .line 149
    if-eq v1, v5, :cond_b

    .line 150
    #@96
    .line 151
    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 152
    #@98
    .line 153
    invoke-virtual {p0, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object p0

    #@9c
    .line 157
    :cond_b
    add-int/lit8 v1, v1, -0x1

    .line 158
    #@9e
    .line 159
    packed-switch v1, :pswitch_data_0

    .line 160
    .line 161
    #@a1
    .line 162
    goto :goto_8

    #@a2
    .line 163
    :pswitch_0
    if-nez p1, :cond_c

    .line 164
    #@a4
    .line 165
    goto :goto_8

    #@a5
    .line 166
    :cond_c
    invoke-interface {p1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 167
    .line 168
    #@a8
    .line 169
    move-result p0

    #@a9
    .line 170
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 171
    .line 172
    #@ac
    .line 173
    move-result-object p0

    #@ad
    .line 174
    return-object p0

    #@ae
    .line 175
    :pswitch_1
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    #@b1
    .line 178
    move-result p0

    #@b2
    .line 179
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 180
    .line 181
    #@b5
    .line 182
    move-result-object p0

    #@b6
    .line 183
    return-object p0

    #@b7
    .line 184
    :pswitch_2
    invoke-virtual {p0, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    #@ba
    .line 187
    move-result p0

    #@bb
    .line 188
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 189
    .line 190
    #@be
    .line 191
    move-result-object p0

    #@bf
    .line 192
    return-object p0

    #@c0
    .line 193
    :pswitch_3
    invoke-virtual {p0, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 194
    .line 195
    #@c3
    .line 196
    move-result p0

    #@c4
    .line 197
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 198
    .line 199
    #@c7
    .line 200
    move-result-object p0

    #@c8
    .line 201
    return-object p0

    #@c9
    .line 202
    :pswitch_4
    invoke-virtual {p0, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 203
    .line 204
    #@cc
    .line 205
    move-result p0

    #@cd
    .line 206
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object p0

    #@d1
    .line 210
    return-object p0

    #@d2
    .line 211
    :pswitch_5
    if-nez v7, :cond_d

    .line 212
    #@d4
    .line 213
    goto :goto_8

    #@d5
    .line 214
    :cond_d
    if-eq v2, v4, :cond_e

    .line 215
    #@d7
    .line 216
    const/16 p1, 0x42

    .line 217
    #@d9
    .line 218
    goto :goto_7

    #@da
    .line 219
    :cond_e
    const/4 p1, 0x0

    #@db
    .line 220
    :goto_7
    :try_start_0
    invoke-static {v7, p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 221
    .line 222
    #@de
    .line 223
    move-result-object p1

    #@df
    .line 224
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 225
    .line 226
    #@e2
    .line 227
    move-result-object p0

    #@e3
    .line 228
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 229
    .line 230
    #@e6
    .line 231
    move-result p0

    #@e7
    .line 232
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 233
    .line 234
    #@ea
    .line 235
    move-result-object p0
    :try_end_0
    .catch Ljava/util/regex/PatternSyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    #@eb
    .line 236
    return-object p0

    #@ec
    .line 237
    :catch_0
    nop

    #@ed
    .line 238
    if-eqz p2, :cond_f

    .line 239
    #@ef
    .line 240
    iget-object p0, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 241
    #@f1
    .line 242
    const-string p1, "Invalid regular expression in REGEXP audience filter. expression"

    .line 243
    #@f3
    .line 244
    invoke-virtual {p0, v7, p1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    #@f6
    .line 247
    :cond_f
    :goto_8
    return-object v0

    #@f7
    .line 248
    nop

    #@f8
    .line 249
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;
    .locals 8

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p1}, Lax/xc/h3;->q()Z

    .line 5
    .line 6
    #@6
    .line 7
    move-result v0

    #@7
    .line 8
    const/4 v1, 0x0

    #@8
    .line 9
    if-eqz v0, :cond_15

    .line 10
    #@a
    .line 11
    invoke-virtual {p1}, Lax/xc/h3;->A()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result v0

    #@e
    .line 15
    const/4 v2, 0x1

    #@f
    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    #@11
    .line 18
    goto/16 :goto_8

    .line 19
    #@13
    .line 20
    :cond_0
    invoke-virtual {p1}, Lax/xc/h3;->A()I

    .line 21
    .line 22
    #@16
    .line 23
    move-result v0

    #@17
    .line 24
    const/4 v3, 0x5

    #@18
    .line 25
    if-ne v0, v3, :cond_1

    .line 26
    #@1a
    .line 27
    invoke-virtual {p1}, Lax/xc/h3;->v()Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-eqz v0, :cond_15

    .line 32
    #@20
    .line 33
    invoke-virtual {p1}, Lax/xc/h3;->x()Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result v0

    #@24
    .line 37
    if-eqz v0, :cond_15

    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_1
    invoke-virtual {p1}, Lax/xc/h3;->t()Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v0

    #@2b
    .line 44
    if-nez v0, :cond_2

    .line 45
    #@2d
    .line 46
    goto/16 :goto_8

    .line 47
    #@2f
    .line 48
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lax/xc/h3;->A()I

    .line 49
    .line 50
    #@32
    .line 51
    move-result v0

    #@33
    .line 52
    invoke-virtual {p1}, Lax/xc/h3;->A()I

    .line 53
    .line 54
    #@36
    .line 55
    move-result v4

    #@37
    .line 56
    if-ne v4, v3, :cond_4

    .line 57
    #@39
    .line 58
    invoke-virtual {p1}, Lax/xc/h3;->w()Ljava/lang/String;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v4

    #@3d
    .line 62
    invoke-static {v4}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result v4

    #@41
    .line 66
    if-eqz v4, :cond_15

    .line 67
    #@43
    .line 68
    invoke-virtual {p1}, Lax/xc/h3;->y()Ljava/lang/String;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v4

    #@47
    .line 72
    invoke-static {v4}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    .line 73
    .line 74
    #@4a
    .line 75
    move-result v4

    #@4b
    .line 76
    if-nez v4, :cond_3

    .line 77
    #@4d
    .line 78
    goto/16 :goto_8

    .line 79
    #@4f
    .line 80
    :cond_3
    :try_start_0
    new-instance v4, Ljava/math/BigDecimal;

    .line 81
    #@51
    .line 82
    invoke-virtual {p1}, Lax/xc/h3;->w()Ljava/lang/String;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v5

    #@55
    .line 86
    invoke-direct {v4, v5}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    #@58
    .line 89
    new-instance v5, Ljava/math/BigDecimal;

    .line 90
    #@5a
    .line 91
    invoke-virtual {p1}, Lax/xc/h3;->y()Ljava/lang/String;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object p1

    #@5e
    .line 95
    invoke-direct {v5, p1}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    #@61
    .line 98
    move-object p1, v4

    #@62
    .line 99
    move-object v4, v1

    #@63
    .line 100
    goto :goto_1

    #@64
    .line 101
    :cond_4
    invoke-virtual {p1}, Lax/xc/h3;->u()Ljava/lang/String;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v4

    #@68
    .line 105
    invoke-static {v4}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    .line 106
    .line 107
    #@6b
    .line 108
    move-result v4

    #@6c
    .line 109
    if-nez v4, :cond_5

    .line 110
    #@6e
    .line 111
    goto/16 :goto_8

    .line 112
    #@70
    .line 113
    :cond_5
    :try_start_1
    new-instance v4, Ljava/math/BigDecimal;

    .line 114
    #@72
    .line 115
    invoke-virtual {p1}, Lax/xc/h3;->u()Ljava/lang/String;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object p1

    #@76
    .line 119
    invoke-direct {v4, p1}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 120
    .line 121
    #@79
    .line 122
    move-object p1, v1

    #@7a
    .line 123
    move-object v5, p1

    #@7b
    .line 124
    :goto_1
    if-ne v0, v3, :cond_6

    .line 125
    #@7d
    .line 126
    if-eqz p1, :cond_15

    .line 127
    #@7f
    .line 128
    goto :goto_2

    #@80
    .line 129
    :cond_6
    if-nez v4, :cond_7

    .line 130
    #@82
    .line 131
    goto/16 :goto_8

    .line 132
    #@84
    .line 133
    :cond_7
    :goto_2
    add-int/lit8 v0, v0, -0x1

    .line 134
    #@86
    .line 135
    const/4 v3, 0x0

    #@87
    .line 136
    if-eq v0, v2, :cond_12

    .line 137
    #@89
    .line 138
    const/4 v6, 0x2

    #@8a
    .line 139
    if-eq v0, v6, :cond_f

    .line 140
    #@8c
    .line 141
    const/4 v7, 0x3

    #@8d
    .line 142
    if-eq v0, v7, :cond_a

    .line 143
    #@8f
    .line 144
    const/4 p2, 0x4

    #@90
    .line 145
    if-eq v0, p2, :cond_8

    .line 146
    #@92
    .line 147
    goto/16 :goto_8

    .line 148
    #@94
    .line 149
    :cond_8
    if-eqz p1, :cond_15

    .line 150
    #@96
    .line 151
    invoke-virtual {p0, p1}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 152
    .line 153
    #@99
    .line 154
    move-result p1

    #@9a
    .line 155
    if-ltz p1, :cond_9

    .line 156
    #@9c
    .line 157
    invoke-virtual {p0, v5}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 158
    .line 159
    #@9f
    .line 160
    move-result p0

    #@a0
    .line 161
    if-gtz p0, :cond_9

    .line 162
    #@a2
    .line 163
    goto :goto_3

    #@a3
    .line 164
    :cond_9
    const/4 v2, 0x0

    #@a4
    .line 165
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 166
    .line 167
    #@a7
    .line 168
    move-result-object p0

    #@a8
    .line 169
    return-object p0

    #@a9
    .line 170
    :cond_a
    if-nez v4, :cond_b

    .line 171
    #@ab
    .line 172
    goto/16 :goto_8

    .line 173
    #@ad
    .line 174
    :cond_b
    const-wide/16 v0, 0x0

    .line 175
    #@af
    .line 176
    cmpl-double p1, p2, v0

    .line 177
    #@b1
    .line 178
    if-eqz p1, :cond_d

    .line 179
    #@b3
    .line 180
    new-instance p1, Ljava/math/BigDecimal;

    .line 181
    #@b5
    .line 182
    invoke-direct {p1, p2, p3}, Ljava/math/BigDecimal;-><init>(D)V

    .line 183
    .line 184
    #@b8
    .line 185
    new-instance v0, Ljava/math/BigDecimal;

    .line 186
    #@ba
    .line 187
    invoke-direct {v0, v6}, Ljava/math/BigDecimal;-><init>(I)V

    .line 188
    .line 189
    #@bd
    .line 190
    invoke-virtual {p1, v0}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 191
    .line 192
    #@c0
    .line 193
    move-result-object p1

    #@c1
    .line 194
    invoke-virtual {v4, p1}, Ljava/math/BigDecimal;->subtract(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 195
    .line 196
    #@c4
    .line 197
    move-result-object p1

    #@c5
    .line 198
    invoke-virtual {p0, p1}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 199
    .line 200
    #@c8
    .line 201
    move-result p1

    #@c9
    .line 202
    if-lez p1, :cond_c

    .line 203
    #@cb
    .line 204
    new-instance p1, Ljava/math/BigDecimal;

    .line 205
    #@cd
    .line 206
    invoke-direct {p1, p2, p3}, Ljava/math/BigDecimal;-><init>(D)V

    .line 207
    .line 208
    #@d0
    .line 209
    new-instance p2, Ljava/math/BigDecimal;

    .line 210
    #@d2
    .line 211
    invoke-direct {p2, v6}, Ljava/math/BigDecimal;-><init>(I)V

    .line 212
    .line 213
    #@d5
    .line 214
    invoke-virtual {p1, p2}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 215
    .line 216
    #@d8
    .line 217
    move-result-object p1

    #@d9
    .line 218
    invoke-virtual {v4, p1}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 219
    .line 220
    #@dc
    .line 221
    move-result-object p1

    #@dd
    .line 222
    invoke-virtual {p0, p1}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 223
    .line 224
    #@e0
    .line 225
    move-result p0

    #@e1
    .line 226
    if-gez p0, :cond_c

    .line 227
    #@e3
    .line 228
    goto :goto_4

    #@e4
    .line 229
    :cond_c
    const/4 v2, 0x0

    #@e5
    .line 230
    :goto_4
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 231
    .line 232
    #@e8
    .line 233
    move-result-object p0

    #@e9
    .line 234
    return-object p0

    #@ea
    .line 235
    :cond_d
    invoke-virtual {p0, v4}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 236
    .line 237
    #@ed
    .line 238
    move-result p0

    #@ee
    .line 239
    if-nez p0, :cond_e

    .line 240
    #@f0
    .line 241
    goto :goto_5

    #@f1
    .line 242
    :cond_e
    const/4 v2, 0x0

    #@f2
    .line 243
    :goto_5
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 244
    .line 245
    #@f5
    .line 246
    move-result-object p0

    #@f6
    .line 247
    return-object p0

    #@f7
    .line 248
    :cond_f
    if-nez v4, :cond_10

    .line 249
    #@f9
    .line 250
    goto :goto_8

    #@fa
    .line 251
    :cond_10
    invoke-virtual {p0, v4}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 252
    .line 253
    #@fd
    .line 254
    move-result p0

    #@fe
    .line 255
    if-lez p0, :cond_11

    .line 256
    #@100
    .line 257
    goto :goto_6

    #@101
    .line 258
    :cond_11
    const/4 v2, 0x0

    #@102
    .line 259
    :goto_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 260
    .line 261
    #@105
    .line 262
    move-result-object p0

    #@106
    .line 263
    return-object p0

    #@107
    .line 264
    :cond_12
    if-nez v4, :cond_13

    .line 265
    #@109
    .line 266
    goto :goto_8

    #@10a
    .line 267
    :cond_13
    invoke-virtual {p0, v4}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 268
    .line 269
    #@10d
    .line 270
    move-result p0

    #@10e
    .line 271
    if-gez p0, :cond_14

    .line 272
    #@110
    .line 273
    goto :goto_7

    #@111
    .line 274
    :cond_14
    const/4 v2, 0x0

    #@112
    .line 275
    :goto_7
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 276
    .line 277
    #@115
    .line 278
    move-result-object p0

    #@116
    .line 279
    return-object p0

    #@117
    .line 280
    :catch_0
    :cond_15
    :goto_8
    return-object v1
.end method


# virtual methods
.method public abstract a()I
.end method

.method public b()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method

.method public c()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    return v0
.end method
