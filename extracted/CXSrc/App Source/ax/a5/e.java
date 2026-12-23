# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 20 methods • 0 annotations • max 12 registers

.class public final synthetic Lax/a5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/k3/k$a$a;
.implements Lax/kg/a$a;
.implements Lax/la/a$a;
.implements Lax/p5/j$e;
.implements Lax/k3/r;
.implements Lax/m2/r$a;
.implements Lax/fh/e$a;
.implements Lax/ag/f;


# direct methods
.method public static i(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object p0

    #@12
    .line 19
    return-object p0
.end method

.method public static k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p0

    #@15
    .line 22
    return-object p0
.end method

.method public static synthetic l(Ljava/io/FileOutputStream;)Ljava/nio/channels/FileChannel;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    #@3
    move-result-object p0

    #@4
    invoke-static {p0}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    #@7
    move-result-object p0

    #@8
    return-object p0
.end method

.method public static synthetic m(Ljava/io/RandomAccessFile;)Ljava/nio/channels/FileChannel;
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    #@3
    move-result-object p0

    #@4
    invoke-static {p0}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    #@7
    move-result-object p0

    #@8
    return-object p0
.end method

.method public static synthetic n()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/w6/t;

    #@2
    invoke-direct {v0}, Lax/w6/t;-><init>()V

    #@5
    throw v0
.end method

.method public static synthetic o(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/io/IOException;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@d
    move-result-object p0

    #@e
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    #@11
    throw v0
.end method

.method public static synthetic p(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    #@2
    new-instance v1, Ljava/lang/StringBuilder;

    #@4
    invoke-direct {v1, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@7
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@a
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@d
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@10
    move-result-object p0

    #@11
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@14
    throw v0
.end method

.method public static synthetic q(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@e
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@11
    move-result-object p0

    #@12
    new-instance p1, Ljava/io/IOException;

    #@14
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    #@17
    throw p1
.end method

.method public static synthetic r(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    #@3
    move-result-object p0

    #@4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@6
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@9
    throw p1
.end method

.method public static synthetic s(Ljava/lang/Object;)Z
    .locals 0

    #@0
    .line 1
    if-eqz p0, :cond_0

    #@2
    const/4 p0, 0x1

    #@3
    return p0

    #@4
    :cond_0
    const/4 p0, 0x0

    #@5
    return p0
.end method


# virtual methods
.method public a(Lax/h4/q$a;)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public b(I)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public c()Ljava/lang/reflect/Constructor;
    .locals 1

    #@0
    .line 1
    invoke-static {}, Lax/k3/k;->c()Ljava/lang/reflect/Constructor;

    #@3
    move-result-object v0

    #@4
    return-object v0
.end method

.method public d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;->a(Lax/ag/b0;)Lax/zg/d;

    #@3
    move-result-object p1

    #@4
    return-object p1
.end method

.method public e(Landroid/util/JsonReader;)Ljava/lang/Object;
    .locals 10

    #@0
    .line 1
    invoke-virtual {p1}, Landroid/util/JsonReader;->beginObject()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    move-object v3, v1

    #@6
    .line 7
    move-object v4, v3

    #@7
    .line 8
    const/4 v2, 0x0

    #@8
    .line 9
    const/4 v5, 0x0

    #@9
    .line 10
    :goto_0
    invoke-virtual {p1}, Landroid/util/JsonReader;->hasNext()Z

    .line 11
    .line 12
    #@c
    .line 13
    move-result v6

    #@d
    .line 14
    const/4 v7, 0x1

    #@e
    .line 15
    if-eqz v6, :cond_5

    .line 16
    #@10
    .line 17
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v6

    #@14
    .line 21
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v8

    #@1b
    .line 28
    const/4 v9, -0x1

    #@1c
    .line 29
    sparse-switch v8, :sswitch_data_0

    .line 30
    .line 31
    #@1f
    .line 32
    :goto_1
    const/4 v7, -0x1

    #@20
    .line 33
    goto :goto_2

    #@21
    .line 34
    :sswitch_0
    const-string v7, "importance"

    .line 35
    #@23
    .line 36
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    #@26
    .line 39
    move-result v6

    #@27
    .line 40
    if-nez v6, :cond_0

    .line 41
    #@29
    .line 42
    goto :goto_1

    #@2a
    .line 43
    :cond_0
    const/4 v7, 0x2

    #@2b
    .line 44
    goto :goto_2

    #@2c
    .line 45
    :sswitch_1
    const-string v8, "name"

    .line 46
    #@2e
    .line 47
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    #@31
    .line 50
    move-result v6

    #@32
    .line 51
    if-nez v6, :cond_2

    .line 52
    #@34
    .line 53
    goto :goto_1

    #@35
    .line 54
    :sswitch_2
    const-string v7, "frames"

    .line 55
    #@37
    .line 56
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v6

    #@3b
    .line 60
    if-nez v6, :cond_1

    .line 61
    #@3d
    .line 62
    goto :goto_1

    #@3e
    .line 63
    :cond_1
    const/4 v7, 0x0

    #@3f
    .line 64
    :cond_2
    :goto_2
    packed-switch v7, :pswitch_data_0

    .line 65
    .line 66
    #@42
    .line 67
    invoke-virtual {p1}, Landroid/util/JsonReader;->skipValue()V

    .line 68
    .line 69
    #@45
    .line 70
    goto :goto_0

    #@46
    .line 71
    :pswitch_0
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextInt()I

    .line 72
    .line 73
    #@49
    .line 74
    move-result v5

    #@4a
    .line 75
    or-int/lit8 v2, v2, 0x1

    .line 76
    #@4c
    .line 77
    int-to-byte v2, v2

    #@4d
    .line 78
    goto :goto_0

    #@4e
    .line 79
    :pswitch_1
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v3

    #@52
    .line 83
    if-eqz v3, :cond_3

    .line 84
    #@54
    .line 85
    goto :goto_0

    #@55
    .line 86
    :cond_3
    const-string p1, "Null name"

    .line 87
    #@57
    .line 88
    invoke-static {p1}, Lax/d0/g;->i(Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    return-object v1

    #@5b
    .line 92
    :pswitch_2
    new-instance v4, Lax/g3/l;

    .line 93
    #@5d
    .line 94
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    #@60
    .line 97
    invoke-static {p1, v4}, Lax/kg/a;->b(Landroid/util/JsonReader;Lax/kg/a$a;)Ljava/util/List;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object v4

    #@64
    .line 101
    if-eqz v4, :cond_4

    .line 102
    #@66
    .line 103
    goto :goto_0

    #@67
    .line 104
    :cond_4
    const-string p1, "Null frames"

    .line 105
    #@69
    .line 106
    invoke-static {p1}, Lax/d0/g;->i(Ljava/lang/String;)V

    .line 107
    .line 108
    #@6c
    .line 109
    return-object v1

    #@6d
    .line 110
    :cond_5
    invoke-virtual {p1}, Landroid/util/JsonReader;->endObject()V

    .line 111
    .line 112
    #@70
    .line 113
    if-ne v2, v7, :cond_7

    .line 114
    #@72
    .line 115
    if-eqz v3, :cond_7

    .line 116
    #@74
    .line 117
    if-nez v4, :cond_6

    .line 118
    #@76
    .line 119
    goto :goto_3

    #@77
    .line 120
    :cond_6
    new-instance p1, Lax/jg/r;

    .line 121
    #@79
    .line 122
    invoke-direct {p1, v3, v5, v4}, Lax/jg/r;-><init>(Ljava/lang/String;ILjava/util/List;)V

    .line 123
    .line 124
    #@7c
    .line 125
    return-object p1

    #@7d
    .line 126
    :cond_7
    :goto_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 127
    #@7f
    .line 128
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    #@82
    .line 131
    if-nez v3, :cond_8

    .line 132
    #@84
    .line 133
    const-string v0, " name"

    .line 134
    #@86
    .line 135
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    #@89
    .line 138
    :cond_8
    and-int/lit8 v0, v2, 0x1

    .line 139
    #@8b
    .line 140
    if-nez v0, :cond_9

    .line 141
    #@8d
    .line 142
    const-string v0, " importance"

    .line 143
    #@8f
    .line 144
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    #@92
    .line 147
    :cond_9
    if-nez v4, :cond_a

    .line 148
    #@94
    .line 149
    const-string v0, " frames"

    .line 150
    #@96
    .line 151
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    #@99
    .line 154
    :cond_a
    const-string v0, "Missing required properties:"

    .line 155
    #@9b
    .line 156
    invoke-static {p1, v0}, Lax/c1/a;->e(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    #@9e
    .line 159
    move-result-object p1

    #@9f
    .line 160
    invoke-static {p1}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 161
    .line 162
    #@a2
    .line 163
    return-object v1

    #@a3
    .line 164
    nop

    #@a4
    .line 165
    :sswitch_data_0
    .sparse-switch
        -0x4b7d7b5a -> :sswitch_2
        0x337a8b -> :sswitch_1
        0x7eb2da74 -> :sswitch_0
    .end sparse-switch

    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    #@b2
    .line 179
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const-string v1, "android.hardware.type.television"

    .line 6
    #@6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    if-eqz v0, :cond_0

    .line 12
    #@c
    .line 13
    const-string p1, "tv"

    .line 14
    #@e
    .line 15
    return-object p1

    #@f
    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v0

    #@13
    .line 20
    const-string v1, "android.hardware.type.watch"

    .line 21
    #@15
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v0

    #@19
    .line 26
    if-eqz v0, :cond_1

    .line 27
    #@1b
    .line 28
    const-string p1, "watch"

    .line 29
    #@1d
    .line 30
    return-object p1

    #@1e
    .line 31
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 32
    #@20
    .line 33
    const/16 v1, 0x17

    .line 34
    #@22
    .line 35
    if-lt v0, v1, :cond_2

    .line 36
    #@24
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v1

    #@28
    .line 41
    const-string v2, "android.hardware.type.automotive"

    .line 42
    #@2a
    .line 43
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v1

    #@2e
    .line 47
    if-eqz v1, :cond_2

    .line 48
    #@30
    .line 49
    const-string p1, "auto"

    .line 50
    #@32
    .line 51
    return-object p1

    #@33
    .line 52
    :cond_2
    const/16 v1, 0x1a

    .line 53
    #@35
    .line 54
    if-lt v0, v1, :cond_3

    .line 55
    #@37
    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object p1

    #@3b
    .line 60
    const-string v0, "android.hardware.type.embedded"

    .line 61
    #@3d
    .line 62
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result p1

    #@41
    .line 66
    if-eqz p1, :cond_3

    .line 67
    #@43
    .line 68
    const-string p1, "embedded"

    .line 69
    #@45
    .line 70
    return-object p1

    #@46
    .line 71
    :cond_3
    const-string p1, ""

    .line 72
    #@48
    .line 73
    return-object p1
.end method

.method public g(Z)Lax/k3/r;
    .locals 0

    #@0
    .line 1
    return-object p0
.end method

.method public h(Landroid/net/Uri;Ljava/util/Map;)[Lax/k3/n;
    .locals 0

    #@0
    .line 1
    invoke-static {}, Lax/r4/e;->e()[Lax/k3/n;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/j2/d0$d;

    #@2
    invoke-interface {p1}, Lax/j2/d0$d;->h0()V

    #@5
    return-void
.end method

.method public j(Lax/p5/j$d;Lax/p5/j;)V
    .locals 0

    #@0
    .line 1
    invoke-interface {p1, p2}, Lax/p5/j$d;->g(Lax/p5/j;)V

    #@3
    return-void
.end method
