# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 9 fields • 14 methods • 0 annotations • max 22 registers

.class public final synthetic Lax/bd/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;
.implements Lax/wc/q0;


# static fields
.field public static final synthetic X:Lax/bd/k0;

.field public static final synthetic Y:Lax/bd/k0;

.field public static final synthetic Z:Lax/bd/k0;

.field public static final synthetic n0:Lax/bd/k0;

.field public static final synthetic o0:Lax/bd/k0;

.field public static final synthetic p0:Lax/bd/k0;

.field public static final synthetic q0:Lax/bd/k0;

.field public static final synthetic r0:Lax/bd/k0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/k0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/k0;->X:Lax/bd/k0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/k0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/k0;->Y:Lax/bd/k0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/k0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/k0;->Z:Lax/bd/k0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/k0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/k0;->n0:Lax/bd/k0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/k0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/k0;->o0:Lax/bd/k0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/k0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/k0;->p0:Lax/bd/k0;

    .line 48
    #@30
    .line 49
    new-instance v0, Lax/bd/k0;

    .line 50
    #@32
    .line 51
    const/4 v1, 0x6

    #@33
    .line 52
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 53
    .line 54
    #@36
    .line 55
    sput-object v0, Lax/bd/k0;->q0:Lax/bd/k0;

    .line 56
    #@38
    .line 57
    new-instance v0, Lax/bd/k0;

    .line 58
    #@3a
    .line 59
    const/4 v1, 0x7

    #@3b
    .line 60
    invoke-direct {v0, v1}, Lax/bd/k0;-><init>(B)V

    .line 61
    .line 62
    #@3e
    .line 63
    sput-object v0, Lax/bd/k0;->r0:Lax/bd/k0;

    .line 64
    #@40
    .line 65
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/k0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static b(II)I
    .locals 1

    #@0
    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    mul-int v0, v0, p1

    .line 6
    #@6
    .line 7
    div-int/lit16 v0, v0, 0xff

    .line 8
    #@8
    .line 9
    invoke-static {p0, v0}, Lax/q0/a;->d(II)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result p0

    #@c
    .line 13
    return p0
.end method

.method public static c(ILandroid/view/View;)I
    .locals 2

    #@0
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p1

    #@10
    .line 17
    invoke-static {v1, p0, p1}, Lax/ge/b;->d(Landroid/content/Context;ILjava/lang/String;)Landroid/util/TypedValue;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object p0

    #@14
    .line 21
    iget p1, p0, Landroid/util/TypedValue;->resourceId:I

    .line 22
    #@16
    .line 23
    if-eqz p1, :cond_0

    .line 24
    #@18
    .line 25
    invoke-static {v0, p1}, Lax/n0/b;->b(Landroid/content/Context;I)I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result p0

    #@1c
    .line 29
    return p0

    #@1d
    .line 30
    :cond_0
    iget p0, p0, Landroid/util/TypedValue;->data:I

    .line 31
    #@1f
    .line 32
    return p0
.end method

.method public static d(Landroid/content/Context;II)I
    .locals 1

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/ge/b;->a(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    #@6
    .line 7
    iget v0, p1, Landroid/util/TypedValue;->resourceId:I

    .line 8
    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    invoke-static {p0, v0}, Lax/n0/b;->b(Landroid/content/Context;I)I

    .line 12
    .line 13
    #@d
    .line 14
    move-result p0

    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :cond_0
    iget p0, p1, Landroid/util/TypedValue;->data:I

    .line 17
    #@11
    .line 18
    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p0

    #@15
    .line 22
    goto :goto_1

    #@16
    .line 23
    :cond_1
    const/4 p0, 0x0

    #@17
    .line 24
    :goto_1
    if-eqz p0, :cond_2

    .line 25
    #@19
    .line 26
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result p0

    #@1d
    .line 30
    return p0

    #@1e
    .line 31
    :cond_2
    return p2
.end method

.method public static e(I)Z
    .locals 21

    #@0
    .line 1
    if-eqz p0, :cond_5

    .line 2
    #@2
    .line 3
    sget-object v1, Lax/q0/a;->a:Ljava/lang/ThreadLocal;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v2

    #@8
    .line 9
    check-cast v2, [D

    .line 10
    #@a
    .line 11
    const/4 v3, 0x3

    #@b
    .line 12
    if-nez v2, :cond_0

    .line 13
    #@d
    .line 14
    new-array v2, v3, [D

    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 17
    .line 18
    #@12
    .line 19
    :cond_0
    invoke-static/range {p0 .. p0}, Landroid/graphics/Color;->red(I)I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v1

    #@16
    .line 23
    invoke-static/range {p0 .. p0}, Landroid/graphics/Color;->green(I)I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v4

    #@1a
    .line 27
    invoke-static/range {p0 .. p0}, Landroid/graphics/Color;->blue(I)I

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v5

    #@1e
    .line 31
    array-length v6, v2

    #@1f
    .line 32
    if-ne v6, v3, :cond_4

    .line 33
    #@21
    .line 34
    int-to-double v6, v1

    #@22
    .line 35
    const-wide v8, 0x406fe00000000000L    # 255.0

    .line 36
    .line 37
    .line 38
    .line 39
    #@27
    .line 40
    div-double/2addr v6, v8

    #@28
    .line 41
    const-wide v10, 0x4003333333333333L    # 2.4

    .line 42
    .line 43
    .line 44
    .line 45
    #@2d
    .line 46
    const-wide v12, 0x3ff0e147ae147ae1L    # 1.055

    .line 47
    .line 48
    .line 49
    .line 50
    #@32
    .line 51
    const-wide v14, 0x3fac28f5c28f5c29L    # 0.055

    .line 52
    .line 53
    .line 54
    .line 55
    #@37
    .line 56
    const-wide v16, 0x4029d70a3d70a3d7L    # 12.92

    .line 57
    .line 58
    .line 59
    .line 60
    #@3c
    .line 61
    const-wide v18, 0x3fa4b5dcc63f1412L    # 0.04045

    .line 62
    .line 63
    .line 64
    .line 65
    #@41
    .line 66
    cmpg-double v1, v6, v18

    .line 67
    #@43
    .line 68
    if-gez v1, :cond_1

    .line 69
    #@45
    .line 70
    div-double v6, v6, v16

    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_1
    add-double/2addr v6, v14

    #@49
    .line 74
    div-double/2addr v6, v12

    #@4a
    .line 75
    invoke-static {v6, v7, v10, v11}, Ljava/lang/Math;->pow(DD)D

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-wide v6

    #@4e
    .line 79
    :goto_0
    int-to-double v3, v4

    #@4f
    .line 80
    div-double/2addr v3, v8

    #@50
    .line 81
    cmpg-double v1, v3, v18

    .line 82
    #@52
    .line 83
    if-gez v1, :cond_2

    .line 84
    #@54
    .line 85
    div-double v3, v3, v16

    .line 86
    #@56
    .line 87
    :goto_1
    const/16 v20, 0x0

    .line 88
    #@58
    .line 89
    goto :goto_2

    #@59
    .line 90
    :cond_2
    add-double/2addr v3, v14

    #@5a
    .line 91
    div-double/2addr v3, v12

    #@5b
    .line 92
    invoke-static {v3, v4, v10, v11}, Ljava/lang/Math;->pow(DD)D

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-wide v3

    #@5f
    .line 96
    goto :goto_1

    #@60
    .line 97
    :goto_2
    int-to-double v0, v5

    #@61
    .line 98
    div-double/2addr v0, v8

    #@62
    .line 99
    cmpg-double v5, v0, v18

    .line 100
    #@64
    .line 101
    if-gez v5, :cond_3

    .line 102
    #@66
    .line 103
    div-double v0, v0, v16

    .line 104
    #@68
    .line 105
    goto :goto_3

    #@69
    .line 106
    :cond_3
    add-double/2addr v0, v14

    #@6a
    .line 107
    div-double/2addr v0, v12

    #@6b
    .line 108
    invoke-static {v0, v1, v10, v11}, Ljava/lang/Math;->pow(DD)D

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-wide v0

    #@6f
    .line 112
    :goto_3
    const-wide v8, 0x3fda64c2f837b4a2L    # 0.4124

    .line 113
    .line 114
    .line 115
    .line 116
    #@74
    .line 117
    mul-double v8, v8, v6

    .line 118
    #@76
    .line 119
    const-wide v10, 0x3fd6e2eb1c432ca5L    # 0.3576

    .line 120
    .line 121
    .line 122
    .line 123
    #@7b
    .line 124
    mul-double v10, v10, v3

    .line 125
    #@7d
    .line 126
    add-double/2addr v10, v8

    #@7e
    .line 127
    const-wide v8, 0x3fc71a9fbe76c8b4L    # 0.1805

    .line 128
    .line 129
    .line 130
    .line 131
    #@83
    .line 132
    mul-double v8, v8, v0

    .line 133
    #@85
    .line 134
    add-double/2addr v8, v10

    #@86
    .line 135
    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    .line 136
    #@88
    .line 137
    mul-double v8, v8, v10

    .line 138
    #@8a
    .line 139
    aput-wide v8, v2, v20

    .line 140
    #@8c
    .line 141
    const-wide v8, 0x3fcb367a0f9096bcL    # 0.2126

    .line 142
    .line 143
    .line 144
    .line 145
    #@91
    .line 146
    mul-double v8, v8, v6

    .line 147
    #@93
    .line 148
    const-wide v12, 0x3fe6e2eb1c432ca5L    # 0.7152

    .line 149
    .line 150
    .line 151
    .line 152
    #@98
    .line 153
    mul-double v12, v12, v3

    .line 154
    #@9a
    .line 155
    add-double/2addr v12, v8

    #@9b
    .line 156
    const-wide v8, 0x3fb27bb2fec56d5dL    # 0.0722

    .line 157
    .line 158
    .line 159
    .line 160
    #@a0
    .line 161
    mul-double v8, v8, v0

    .line 162
    #@a2
    .line 163
    add-double/2addr v8, v12

    #@a3
    .line 164
    mul-double v8, v8, v10

    .line 165
    #@a5
    .line 166
    const/4 v5, 0x1

    #@a6
    .line 167
    aput-wide v8, v2, v5

    .line 168
    #@a8
    .line 169
    const-wide v12, 0x3f93c36113404ea5L    # 0.0193

    .line 170
    .line 171
    .line 172
    .line 173
    #@ad
    .line 174
    mul-double v6, v6, v12

    .line 175
    #@af
    .line 176
    const-wide v12, 0x3fbe83e425aee632L    # 0.1192

    .line 177
    .line 178
    .line 179
    .line 180
    #@b4
    .line 181
    mul-double v3, v3, v12

    .line 182
    #@b6
    .line 183
    add-double/2addr v3, v6

    #@b7
    .line 184
    const-wide v6, 0x3fee6a7ef9db22d1L    # 0.9505

    .line 185
    .line 186
    .line 187
    .line 188
    #@bc
    .line 189
    mul-double v0, v0, v6

    .line 190
    #@be
    .line 191
    add-double/2addr v0, v3

    #@bf
    .line 192
    mul-double v0, v0, v10

    .line 193
    #@c1
    .line 194
    const/4 v3, 0x2

    #@c2
    .line 195
    aput-wide v0, v2, v3

    .line 196
    #@c4
    .line 197
    div-double/2addr v8, v10

    #@c5
    .line 198
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 199
    #@c7
    .line 200
    cmpl-double v2, v8, v0

    .line 201
    #@c9
    .line 202
    if-lez v2, :cond_6

    .line 203
    #@cb
    .line 204
    return v5

    #@cc
    .line 205
    :cond_4
    const/16 v20, 0x0

    .line 206
    #@ce
    .line 207
    const-string v0, "outXyz must have a length of 3."

    .line 208
    #@d0
    .line 209
    invoke-static {v0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 210
    .line 211
    #@d3
    .line 212
    return v20

    #@d4
    .line 213
    :cond_5
    const/16 v20, 0x0

    .line 214
    #@d6
    .line 215
    :cond_6
    return v20
.end method

.method public static f(FII)I
    .locals 1

    #@0
    .line 1
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    int-to-float v0, v0

    #@5
    .line 6
    mul-float v0, v0, p0

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 9
    .line 10
    #@a
    .line 11
    move-result p0

    #@b
    .line 12
    invoke-static {p2, p0}, Lax/q0/a;->d(II)I

    .line 13
    .line 14
    #@e
    .line 15
    move-result p0

    #@f
    .line 16
    invoke-static {p0, p1}, Lax/q0/a;->b(II)I

    .line 17
    .line 18
    #@12
    .line 19
    move-result p0

    #@13
    .line 20
    return p0
.end method

.method public static final g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    if-nez p0, :cond_0

    .line 2
    #@2
    .line 3
    return-object p1

    #@3
    .line 4
    :cond_0
    instance-of v0, p0, Ljava/util/ArrayList;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    #@7
    .line 8
    move-object v0, p0

    #@8
    .line 9
    check-cast v0, Ljava/util/ArrayList;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    return-object p0

    #@e
    .line 15
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    #@10
    .line 17
    const/4 v1, 0x4

    #@11
    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    return-object v0
.end method

.method public static h(I)I
    .locals 6

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    const/4 v1, 0x2

    #@2
    .line 3
    const/4 v2, 0x3

    #@3
    .line 4
    filled-new-array {v0, v1, v2}, [I

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v1

    #@7
    .line 8
    const/4 v3, 0x0

    #@8
    .line 9
    :goto_0
    if-ge v3, v2, :cond_2

    .line 10
    #@a
    .line 11
    aget v4, v1, v3

    .line 12
    #@c
    .line 13
    add-int/lit8 v5, v4, -0x1

    .line 14
    #@e
    .line 15
    if-eqz v4, :cond_1

    .line 16
    #@10
    .line 17
    if-ne v5, p0, :cond_0

    .line 18
    #@12
    .line 19
    return v4

    #@13
    .line 20
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_1
    const/4 p0, 0x0

    #@17
    .line 24
    throw p0

    #@18
    .line 25
    :cond_2
    return v0
.end method

.method public static i(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-static {p0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v1

    #@b
    .line 12
    if-eqz v1, :cond_0

    .line 13
    #@d
    .line 14
    invoke-static {p0}, Lax/bd/v2;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p1

    #@11
    .line 18
    :cond_0
    const-string p0, "google_app_id"

    .line 19
    #@13
    .line 20
    const-string v1, "string"

    .line 21
    #@15
    .line 22
    invoke-virtual {v0, p0, v1, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    #@18
    .line 25
    move-result p0

    #@19
    .line 26
    const/4 p1, 0x0

    #@1a
    .line 27
    if-nez p0, :cond_1

    .line 28
    #@1c
    .line 29
    return-object p1

    #@1d
    .line 30
    :cond_1
    :try_start_0
    invoke-virtual {v0, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object p0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    #@21
    .line 34
    return-object p0

    #@22
    .line 35
    :catch_0
    return-object p1
.end method

.method public static j(Landroid/os/Bundle;Ljava/lang/Object;)V
    .locals 4

    #@0
    .line 1
    instance-of v0, p1, Ljava/lang/Double;

    .line 2
    #@2
    .line 3
    const-string v1, "value"

    .line 4
    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    check-cast p1, Ljava/lang/Double;

    .line 8
    #@8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 10
    .line 11
    #@b
    .line 12
    move-result-wide v2

    #@c
    .line 13
    invoke-virtual {p0, v1, v2, v3}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 14
    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :cond_0
    instance-of v0, p1, Ljava/lang/Long;

    .line 18
    #@12
    .line 19
    if-eqz v0, :cond_1

    .line 20
    #@14
    .line 21
    check-cast p1, Ljava/lang/Long;

    .line 22
    #@16
    .line 23
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    #@19
    .line 26
    move-result-wide v2

    #@1a
    .line 27
    invoke-virtual {p0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 28
    .line 29
    #@1d
    .line 30
    return-void

    #@1e
    .line 31
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p1

    #@22
    .line 35
    invoke-virtual {p0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    #@25
    .line 38
    return-void
.end method

.method public static k(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    if-nez p0, :cond_0

    .line 6
    #@6
    .line 7
    return-object p3

    #@7
    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p3

    #@b
    .line 12
    invoke-virtual {p2, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result p3

    #@f
    .line 16
    if-eqz p3, :cond_1

    .line 17
    #@11
    .line 18
    return-object p0

    #@12
    .line 19
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p2

    #@16
    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p0

    #@1a
    .line 27
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p0

    #@1e
    .line 31
    const-string p3, "\' expected ["

    .line 32
    #@20
    .line 33
    const-string v0, "] but was ["

    .line 34
    #@22
    .line 35
    const-string v1, "Invalid conditional user property field type. \'"

    .line 36
    #@24
    .line 37
    invoke-static {v1, p1, p3, p2, v0}, Lax/bd/y5;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p1

    #@28
    .line 41
    const-string p2, "]"

    .line 42
    #@2a
    .line 43
    invoke-static {p1, p0, p2}, Lax/a9/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object p0

    #@2e
    .line 47
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 48
    .line 49
    #@31
    .line 50
    const/4 p0, 0x0

    #@32
    .line 51
    return-object p0
.end method

.method public static l(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    array-length v0, p1

    #@1
    .line 2
    array-length v1, p2

    #@2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    const/4 v1, 0x0

    #@7
    .line 8
    :goto_0
    if-ge v1, v0, :cond_4

    .line 9
    #@9
    .line 10
    aget-object v2, p1, v1

    .line 11
    #@b
    .line 12
    if-nez p0, :cond_0

    .line 13
    #@d
    .line 14
    if-eqz v2, :cond_2

    .line 15
    #@f
    .line 16
    :cond_0
    if-nez p0, :cond_1

    .line 17
    #@11
    .line 18
    goto :goto_1

    #@12
    .line 19
    :cond_1
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v2

    #@16
    .line 23
    if-eqz v2, :cond_3

    .line 24
    #@18
    .line 25
    :cond_2
    aget-object p0, p2, v1

    .line 26
    #@1a
    .line 27
    return-object p0

    #@1b
    .line 28
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_4
    const/4 p0, 0x0

    #@1f
    .line 32
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/k0;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v0, Lax/wc/a0;->b:Lax/wc/z;

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/bd/j0;->e(Ljava/lang/Object;)V

    .line 9
    .line 10
    #@a
    .line 11
    new-instance v1, Lax/wc/r0;

    .line 12
    #@c
    .line 13
    invoke-direct {v1, v0}, Lax/wc/r0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 14
    .line 15
    #@f
    .line 16
    return-object v1

    #@10
    .line 17
    :pswitch_0
    sget-object v0, Lax/xc/rd;->X:Lax/xc/rd;

    .line 18
    #@12
    .line 19
    iget-object v0, v0, Lax/xc/rd;->q:Lax/mf/u;

    .line 20
    #@14
    .line 21
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    check-cast v0, Lax/xc/sd;

    .line 26
    #@1a
    .line 27
    invoke-interface {v0}, Lax/xc/sd;->a()Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    new-instance v1, Ljava/lang/Boolean;

    .line 32
    #@20
    .line 33
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 34
    .line 35
    #@23
    .line 36
    return-object v1

    #@24
    .line 37
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 38
    #@26
    .line 39
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 40
    #@28
    .line 41
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v0

    #@2c
    .line 45
    invoke-interface {v0}, Lax/xc/rb;->Z()J

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-wide v0

    #@30
    .line 49
    long-to-int v1, v0

    #@31
    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v0

    #@35
    .line 54
    return-object v0

    #@36
    .line 55
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 56
    #@38
    .line 57
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v0

    #@3e
    .line 63
    invoke-interface {v0}, Lax/xc/rb;->d()Z

    .line 64
    .line 65
    #@41
    .line 66
    move-result v0

    #@42
    .line 67
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v0

    #@46
    .line 71
    return-object v0

    #@47
    .line 72
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 73
    #@49
    .line 74
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 75
    #@4b
    .line 76
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object v0

    #@4f
    .line 80
    invoke-interface {v0}, Lax/xc/rb;->P()J

    .line 81
    .line 82
    #@52
    .line 83
    move-result-wide v0

    #@53
    .line 84
    long-to-int v1, v0

    #@54
    .line 85
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v0

    #@58
    .line 89
    return-object v0

    #@59
    .line 90
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 91
    #@5b
    .line 92
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v0

    #@61
    .line 98
    invoke-interface {v0}, Lax/xc/rb;->h()J

    .line 99
    .line 100
    #@64
    .line 101
    move-result-wide v0

    #@65
    .line 102
    long-to-int v1, v0

    #@66
    .line 103
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object v0

    #@6a
    .line 107
    return-object v0

    #@6b
    .line 108
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 109
    #@6d
    .line 110
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 111
    #@6f
    .line 112
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object v0

    #@73
    .line 116
    invoke-interface {v0}, Lax/xc/rb;->Q()J

    .line 117
    .line 118
    #@76
    .line 119
    move-result-wide v0

    #@77
    .line 120
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v0

    #@7b
    .line 124
    return-object v0

    #@7c
    .line 125
    :pswitch_6
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 126
    #@7e
    .line 127
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 128
    #@80
    .line 129
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v0

    #@84
    .line 133
    invoke-interface {v0}, Lax/xc/rb;->e0()Ljava/lang/String;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object v0

    #@88
    .line 137
    return-object v0

    #@89
    .line 138
    :pswitch_7
    sget-object v0, Lax/xc/xb;->X:Lax/xc/xb;

    .line 139
    #@8b
    .line 140
    iget-object v0, v0, Lax/xc/xb;->q:Lax/mf/u;

    .line 141
    #@8d
    .line 142
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 143
    .line 144
    #@90
    .line 145
    move-result-object v0

    #@91
    .line 146
    check-cast v0, Lax/xc/yb;

    .line 147
    #@93
    .line 148
    invoke-interface {v0}, Lax/xc/yb;->b()Z

    .line 149
    .line 150
    #@96
    .line 151
    move-result v0

    #@97
    .line 152
    new-instance v1, Ljava/lang/Boolean;

    .line 153
    #@99
    .line 154
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 155
    .line 156
    #@9c
    .line 157
    return-object v1

    #@9d
    .line 158
    nop

    #@9e
    .line 159
    :pswitch_data_0
    .packed-switch 0x0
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
