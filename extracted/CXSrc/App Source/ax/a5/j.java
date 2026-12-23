# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 14 methods • 0 annotations • max 22 registers

.class public final Lax/a5/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B

.field public static final b:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x4

    #@1
    .line 2
    new-array v1, v0, [B

    .line 3
    #@3
    .line 4
    fill-array-data v1, :array_0

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v1, Lax/a5/j;->a:[B

    .line 8
    #@8
    .line 9
    new-array v0, v0, [B

    .line 10
    #@a
    .line 11
    fill-array-data v0, :array_1

    .line 12
    .line 13
    #@d
    .line 14
    sput-object v0, Lax/a5/j;->b:[B

    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :array_0
    .array-data 1
        0x70t
        0x72t
        0x6ft
        0x0t
    .end array-data

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    #@16
    :array_1
    .array-data 1
        0x70t
        0x72t
        0x6dt
        0x0t
    .end array-data
.end method

.method public static a([Lax/a5/b;[B)[B
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    array-length v0, p0

    #@1
    .line 2
    const/4 v1, 0x0

    #@2
    .line 3
    const/4 v2, 0x0

    #@3
    .line 4
    const/4 v3, 0x0

    #@4
    .line 5
    :goto_0
    if-ge v2, v0, :cond_0

    .line 6
    #@6
    .line 7
    aget-object v4, p0, v2

    .line 8
    #@8
    .line 9
    iget-object v5, v4, Lax/a5/b;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    iget-object v6, v4, Lax/a5/b;->b:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    invoke-static {v5, v6, p1}, Lax/a5/j;->b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v5

    #@10
    .line 17
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 18
    #@12
    .line 19
    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v5

    #@16
    .line 23
    array-length v5, v5

    #@17
    .line 24
    add-int/lit8 v5, v5, 0x10

    .line 25
    #@19
    .line 26
    iget v6, v4, Lax/a5/b;->e:I

    .line 27
    #@1b
    .line 28
    mul-int/lit8 v6, v6, 0x2

    .line 29
    #@1d
    .line 30
    add-int/2addr v6, v5

    #@1e
    .line 31
    iget v5, v4, Lax/a5/b;->f:I

    .line 32
    #@20
    .line 33
    add-int/2addr v6, v5

    #@21
    .line 34
    iget v4, v4, Lax/a5/b;->g:I

    .line 35
    #@23
    .line 36
    mul-int/lit8 v4, v4, 0x2

    .line 37
    #@25
    .line 38
    add-int/lit8 v4, v4, 0x7

    .line 39
    #@27
    .line 40
    and-int/lit8 v4, v4, -0x8

    .line 41
    #@29
    .line 42
    div-int/lit8 v4, v4, 0x8

    .line 43
    #@2b
    .line 44
    add-int/2addr v4, v6

    #@2c
    .line 45
    add-int/2addr v3, v4

    #@2d
    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    #@2f
    .line 48
    goto :goto_0

    #@30
    .line 49
    :cond_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 50
    #@32
    .line 51
    invoke-direct {v0, v3}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 52
    .line 53
    #@35
    .line 54
    sget-object v2, Lax/a5/k;->c:[B

    .line 55
    #@37
    .line 56
    invoke-static {p1, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v2

    #@3b
    .line 60
    if-eqz v2, :cond_1

    .line 61
    #@3d
    .line 62
    array-length v2, p0

    #@3e
    .line 63
    :goto_1
    if-ge v1, v2, :cond_3

    .line 64
    #@40
    .line 65
    aget-object v4, p0, v1

    .line 66
    #@42
    .line 67
    iget-object v5, v4, Lax/a5/b;->a:Ljava/lang/String;

    .line 68
    #@44
    .line 69
    iget-object v6, v4, Lax/a5/b;->b:Ljava/lang/String;

    .line 70
    #@46
    .line 71
    invoke-static {v5, v6, p1}, Lax/a5/j;->b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v5

    #@4a
    .line 75
    invoke-static {v0, v4, v5}, Lax/a5/j;->k(Ljava/io/ByteArrayOutputStream;Lax/a5/b;Ljava/lang/String;)V

    .line 76
    .line 77
    #@4d
    .line 78
    invoke-static {v0, v4}, Lax/a5/j;->j(Ljava/io/ByteArrayOutputStream;Lax/a5/b;)V

    .line 79
    .line 80
    #@50
    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 82
    #@52
    .line 83
    goto :goto_1

    #@53
    .line 84
    :cond_1
    array-length v2, p0

    #@54
    .line 85
    const/4 v4, 0x0

    #@55
    .line 86
    :goto_2
    if-ge v4, v2, :cond_2

    .line 87
    #@57
    .line 88
    aget-object v5, p0, v4

    .line 89
    #@59
    .line 90
    iget-object v6, v5, Lax/a5/b;->a:Ljava/lang/String;

    .line 91
    #@5b
    .line 92
    iget-object v7, v5, Lax/a5/b;->b:Ljava/lang/String;

    .line 93
    #@5d
    .line 94
    invoke-static {v6, v7, p1}, Lax/a5/j;->b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v6

    #@61
    .line 98
    invoke-static {v0, v5, v6}, Lax/a5/j;->k(Ljava/io/ByteArrayOutputStream;Lax/a5/b;Ljava/lang/String;)V

    .line 99
    .line 100
    #@64
    .line 101
    add-int/lit8 v4, v4, 0x1

    .line 102
    #@66
    .line 103
    goto :goto_2

    #@67
    .line 104
    :cond_2
    array-length p1, p0

    #@68
    .line 105
    :goto_3
    if-ge v1, p1, :cond_3

    .line 106
    #@6a
    .line 107
    aget-object v2, p0, v1

    .line 108
    #@6c
    .line 109
    invoke-static {v0, v2}, Lax/a5/j;->j(Ljava/io/ByteArrayOutputStream;Lax/a5/b;)V

    .line 110
    .line 111
    #@6f
    .line 112
    add-int/lit8 v1, v1, 0x1

    .line 113
    #@71
    .line 114
    goto :goto_3

    #@72
    .line 115
    :cond_3
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 116
    .line 117
    #@75
    .line 118
    move-result p0

    #@76
    .line 119
    if-ne p0, v3, :cond_4

    .line 120
    #@78
    .line 121
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 122
    .line 123
    #@7b
    .line 124
    move-result-object p0

    #@7c
    .line 125
    return-object p0

    #@7d
    .line 126
    :cond_4
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 127
    .line 128
    #@80
    .line 129
    move-result p0

    #@81
    .line 130
    const-string p1, " expected="

    .line 131
    #@83
    .line 132
    const-string v0, "The bytes saved do not match expectation. actual="

    .line 133
    #@85
    .line 134
    invoke-static {v0, p0, v3, p1}, Lax/a5/i;->k(Ljava/lang/String;IILjava/lang/Object;)V

    .line 135
    .line 136
    #@88
    .line 137
    const/4 p0, 0x0

    #@89
    .line 138
    return-object p0
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    sget-object v0, Lax/a5/k;->e:[B

    .line 2
    #@2
    .line 3
    invoke-static {p2, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    sget-object v2, Lax/a5/k;->d:[B

    .line 8
    #@8
    .line 9
    const-string v3, "!"

    .line 10
    #@a
    .line 11
    const-string v4, ":"

    .line 12
    #@c
    .line 13
    if-eqz v1, :cond_0

    .line 14
    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :cond_0
    invoke-static {p2, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v1

    #@13
    .line 20
    if-eqz v1, :cond_1

    .line 21
    #@15
    .line 22
    :goto_0
    move-object v1, v4

    #@16
    .line 23
    goto :goto_1

    #@17
    .line 24
    :cond_1
    move-object v1, v3

    #@18
    .line 25
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v5

    #@1c
    .line 29
    if-gtz v5, :cond_3

    .line 30
    #@1e
    .line 31
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result p0

    #@22
    .line 35
    if-eqz p0, :cond_2

    .line 36
    #@24
    .line 37
    invoke-virtual {p1, v4, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p0

    #@28
    .line 41
    return-object p0

    #@29
    .line 42
    :cond_2
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    #@2c
    .line 45
    move-result p0

    #@2d
    .line 46
    if-eqz p0, :cond_b

    .line 47
    #@2f
    .line 48
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p0

    #@33
    .line 52
    return-object p0

    #@34
    .line 53
    :cond_3
    const-string v5, "classes.dex"

    .line 54
    #@36
    .line 55
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result v5

    #@3a
    .line 59
    if-eqz v5, :cond_4

    .line 60
    #@3c
    .line 61
    return-object p0

    #@3d
    .line 62
    :cond_4
    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    #@40
    .line 65
    move-result v5

    #@41
    .line 66
    if-nez v5, :cond_9

    .line 67
    #@43
    .line 68
    invoke-virtual {p1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v5

    #@47
    .line 72
    if-eqz v5, :cond_5

    .line 73
    #@49
    .line 74
    goto :goto_3

    #@4a
    .line 75
    :cond_5
    const-string v1, ".apk"

    .line 76
    #@4c
    .line 77
    invoke-virtual {p1, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    #@4f
    .line 80
    move-result v1

    #@50
    .line 81
    if-eqz v1, :cond_6

    .line 82
    #@52
    .line 83
    goto :goto_4

    #@53
    .line 84
    :cond_6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    #@55
    .line 86
    invoke-direct {v1, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    #@58
    .line 89
    invoke-static {p2, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result p0

    #@5c
    .line 93
    if-eqz p0, :cond_7

    .line 94
    #@5e
    .line 95
    goto :goto_2

    #@5f
    .line 96
    :cond_7
    invoke-static {p2, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 97
    .line 98
    #@62
    .line 99
    move-result p0

    #@63
    .line 100
    if-eqz p0, :cond_8

    .line 101
    #@65
    .line 102
    :goto_2
    move-object v3, v4

    #@66
    .line 103
    :cond_8
    invoke-static {v1, v3, p1}, Lax/a9/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object p0

    #@6a
    .line 107
    return-object p0

    #@6b
    .line 108
    :cond_9
    :goto_3
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    #@6e
    .line 111
    move-result p0

    #@6f
    .line 112
    if-eqz p0, :cond_a

    .line 113
    #@71
    .line 114
    invoke-virtual {p1, v4, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 115
    .line 116
    #@74
    .line 117
    move-result-object p0

    #@75
    .line 118
    return-object p0

    #@76
    .line 119
    :cond_a
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    #@79
    .line 122
    move-result p0

    #@7a
    .line 123
    if-eqz p0, :cond_b

    .line 124
    #@7c
    .line 125
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 126
    .line 127
    #@7f
    .line 128
    move-result-object p0

    #@80
    .line 129
    return-object p0

    #@81
    .line 130
    :cond_b
    :goto_4
    return-object p1
.end method

.method public static c(Ljava/io/ByteArrayInputStream;I)[I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    new-array v0, p1, [I

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    :goto_0
    if-ge v1, p1, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v3, 0x2

    #@7
    .line 8
    invoke-static {p0, v3}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 9
    .line 10
    #@a
    .line 11
    move-result-wide v3

    #@b
    .line 12
    long-to-int v4, v3

    #@c
    .line 13
    add-int/2addr v2, v4

    #@d
    .line 14
    aput v2, v0, v1

    .line 15
    #@f
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :cond_0
    return-object v0
.end method

.method public static d(Ljava/io/FileInputStream;[B[B[Lax/a5/b;)[Lax/a5/b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/a5/k;->f:[B

    .line 2
    #@2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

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
    const-string v3, "Unsupported meta version"

    .line 9
    #@9
    .line 10
    const-string v4, "Content found after the end of file"

    .line 11
    #@b
    .line 12
    const/4 v5, 0x4

    #@c
    .line 13
    if-eqz v1, :cond_3

    .line 14
    #@e
    .line 15
    sget-object v1, Lax/a5/k;->a:[B

    .line 16
    #@10
    .line 17
    invoke-static {v1, p2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result p2

    #@14
    .line 21
    if-nez p2, :cond_2

    .line 22
    #@16
    .line 23
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result p1

    #@1a
    .line 27
    if-eqz p1, :cond_1

    .line 28
    #@1c
    .line 29
    const/4 p1, 0x1

    #@1d
    .line 30
    invoke-static {p0, p1}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 31
    .line 32
    #@20
    .line 33
    move-result-wide p1

    #@21
    .line 34
    long-to-int p2, p1

    #@22
    .line 35
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 36
    .line 37
    #@25
    .line 38
    move-result-wide v0

    #@26
    .line 39
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 40
    .line 41
    #@29
    .line 42
    move-result-wide v5

    #@2a
    .line 43
    long-to-int p1, v5

    #@2b
    .line 44
    long-to-int v1, v0

    #@2c
    .line 45
    invoke-static {p0, p1, v1}, Lax/a5/c;->c(Ljava/io/FileInputStream;II)[B

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p1

    #@30
    .line 49
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    .line 50
    .line 51
    #@33
    .line 52
    move-result p0

    #@34
    .line 53
    if-gtz p0, :cond_0

    .line 54
    #@36
    .line 55
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 56
    #@38
    .line 57
    invoke-direct {p0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 58
    .line 59
    #@3b
    .line 60
    :try_start_0
    invoke-static {p0, p2, p3}, Lax/a5/j;->e(Ljava/io/ByteArrayInputStream;I[Lax/a5/b;)[Lax/a5/b;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@3f
    .line 64
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 65
    .line 66
    #@42
    .line 67
    return-object p1

    #@43
    .line 68
    :catchall_0
    move-exception p1

    #@44
    .line 69
    :try_start_1
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :catchall_1
    move-exception p0

    #@49
    .line 74
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    #@4c
    .line 77
    :goto_0
    throw p1

    #@4d
    .line 78
    :cond_0
    invoke-static {v4}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 79
    .line 80
    #@50
    .line 81
    return-object v2

    #@51
    .line 82
    :cond_1
    invoke-static {v3}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    return-object v2

    #@55
    .line 86
    :cond_2
    const-string p0, "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher"

    .line 87
    #@57
    .line 88
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    return-object v2

    #@5b
    .line 92
    :cond_3
    sget-object v0, Lax/a5/k;->g:[B

    .line 93
    #@5d
    .line 94
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 95
    .line 96
    #@60
    .line 97
    move-result p1

    #@61
    .line 98
    if-eqz p1, :cond_5

    .line 99
    #@63
    .line 100
    const/4 p1, 0x2

    #@64
    .line 101
    invoke-static {p0, p1}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 102
    .line 103
    #@67
    .line 104
    move-result-wide v0

    #@68
    .line 105
    long-to-int p1, v0

    #@69
    .line 106
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-wide v0

    #@6d
    .line 110
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 111
    .line 112
    #@70
    .line 113
    move-result-wide v5

    #@71
    .line 114
    long-to-int v3, v5

    #@72
    .line 115
    long-to-int v1, v0

    #@73
    .line 116
    invoke-static {p0, v3, v1}, Lax/a5/c;->c(Ljava/io/FileInputStream;II)[B

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v0

    #@77
    .line 120
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    .line 121
    .line 122
    #@7a
    .line 123
    move-result p0

    #@7b
    .line 124
    if-gtz p0, :cond_4

    .line 125
    #@7d
    .line 126
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 127
    #@7f
    .line 128
    invoke-direct {p0, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 129
    .line 130
    #@82
    .line 131
    :try_start_2
    invoke-static {p0, p2, p1, p3}, Lax/a5/j;->f(Ljava/io/ByteArrayInputStream;[BI[Lax/a5/b;)[Lax/a5/b;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    #@86
    .line 135
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 136
    .line 137
    #@89
    .line 138
    return-object p1

    #@8a
    .line 139
    :catchall_2
    move-exception p1

    #@8b
    .line 140
    :try_start_3
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 141
    .line 142
    #@8e
    .line 143
    goto :goto_1

    #@8f
    .line 144
    :catchall_3
    move-exception p0

    #@90
    .line 145
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    #@93
    .line 148
    :goto_1
    throw p1

    #@94
    .line 149
    :cond_4
    invoke-static {v4}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 150
    .line 151
    #@97
    .line 152
    return-object v2

    #@98
    .line 153
    :cond_5
    invoke-static {v3}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 154
    .line 155
    #@9b
    .line 156
    return-object v2
.end method

.method public static e(Ljava/io/ByteArrayInputStream;I[Lax/a5/b;)[Lax/a5/b;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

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
    if-nez v0, :cond_0

    .line 7
    #@7
    .line 8
    new-array p0, v1, [Lax/a5/b;

    .line 9
    #@9
    .line 10
    return-object p0

    #@a
    .line 11
    :cond_0
    array-length v0, p2

    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    if-ne p1, v0, :cond_4

    .line 14
    #@e
    .line 15
    new-array v0, p1, [Ljava/lang/String;

    .line 16
    #@10
    .line 17
    new-array v3, p1, [I

    .line 18
    #@12
    .line 19
    const/4 v4, 0x0

    #@13
    .line 20
    :goto_0
    if-ge v4, p1, :cond_1

    .line 21
    #@15
    .line 22
    const/4 v5, 0x2

    #@16
    .line 23
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 24
    .line 25
    #@19
    .line 26
    move-result-wide v6

    #@1a
    .line 27
    long-to-int v7, v6

    #@1b
    .line 28
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-wide v5

    #@1f
    .line 32
    long-to-int v6, v5

    #@20
    .line 33
    aput v6, v3, v4

    .line 34
    #@22
    .line 35
    new-instance v5, Ljava/lang/String;

    .line 36
    #@24
    .line 37
    invoke-static {p0, v7}, Lax/a5/c;->b(Ljava/io/InputStream;I)[B

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v6

    #@28
    .line 41
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 42
    #@2a
    .line 43
    invoke-direct {v5, v6, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 44
    .line 45
    #@2d
    .line 46
    aput-object v5, v0, v4

    .line 47
    #@2f
    .line 48
    add-int/lit8 v4, v4, 0x1

    .line 49
    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :cond_1
    :goto_1
    if-ge v1, p1, :cond_3

    .line 52
    #@34
    .line 53
    aget-object v4, p2, v1

    .line 54
    #@36
    .line 55
    iget-object v5, v4, Lax/a5/b;->b:Ljava/lang/String;

    .line 56
    #@38
    .line 57
    aget-object v6, v0, v1

    .line 58
    #@3a
    .line 59
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v5

    #@3e
    .line 63
    if-eqz v5, :cond_2

    .line 64
    #@40
    .line 65
    aget v5, v3, v1

    .line 66
    #@42
    .line 67
    iput v5, v4, Lax/a5/b;->e:I

    .line 68
    #@44
    .line 69
    invoke-static {p0, v5}, Lax/a5/j;->c(Ljava/io/ByteArrayInputStream;I)[I

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v5

    #@48
    .line 73
    iput-object v5, v4, Lax/a5/b;->h:[I

    .line 74
    #@4a
    .line 75
    add-int/lit8 v1, v1, 0x1

    .line 76
    #@4c
    .line 77
    goto :goto_1

    #@4d
    .line 78
    :cond_2
    const-string p0, "Order of dexfiles in metadata did not match baseline"

    .line 79
    #@4f
    .line 80
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    return-object v2

    #@53
    .line 84
    :cond_3
    return-object p2

    #@54
    .line 85
    :cond_4
    const-string p0, "Mismatched number of dex files found in metadata"

    .line 86
    #@56
    .line 87
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 88
    .line 89
    #@59
    .line 90
    return-object v2
.end method

.method public static f(Ljava/io/ByteArrayInputStream;[BI[Lax/a5/b;)[Lax/a5/b;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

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
    if-nez v0, :cond_0

    .line 7
    #@7
    .line 8
    new-array p0, v1, [Lax/a5/b;

    .line 9
    #@9
    .line 10
    return-object p0

    #@a
    .line 11
    :cond_0
    array-length v0, p3

    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    if-ne p2, v0, :cond_9

    .line 14
    #@e
    .line 15
    const/4 v0, 0x0

    #@f
    .line 16
    :goto_0
    if-ge v0, p2, :cond_8

    .line 17
    #@11
    .line 18
    const/4 v3, 0x2

    #@12
    .line 19
    invoke-static {p0, v3}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 20
    .line 21
    #@15
    .line 22
    invoke-static {p0, v3}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 23
    .line 24
    #@18
    .line 25
    move-result-wide v4

    #@19
    .line 26
    long-to-int v5, v4

    #@1a
    .line 27
    new-instance v4, Ljava/lang/String;

    .line 28
    #@1c
    .line 29
    invoke-static {p0, v5}, Lax/a5/c;->b(Ljava/io/InputStream;I)[B

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v5

    #@20
    .line 33
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 34
    #@22
    .line 35
    invoke-direct {v4, v5, v6}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 36
    .line 37
    #@25
    .line 38
    const/4 v5, 0x4

    #@26
    .line 39
    invoke-static {p0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 40
    .line 41
    #@29
    .line 42
    move-result-wide v5

    #@2a
    .line 43
    invoke-static {p0, v3}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-wide v7

    #@2e
    .line 47
    long-to-int v3, v7

    #@2f
    .line 48
    array-length v7, p3

    #@30
    .line 49
    if-gtz v7, :cond_2

    .line 50
    #@32
    .line 51
    :cond_1
    move-object v7, v2

    #@33
    .line 52
    goto :goto_3

    #@34
    .line 53
    :cond_2
    const-string v7, "!"

    .line 54
    #@36
    .line 55
    invoke-virtual {v4, v7}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 56
    .line 57
    #@39
    .line 58
    move-result v7

    #@3a
    .line 59
    if-gez v7, :cond_3

    .line 60
    #@3c
    .line 61
    const-string v7, ":"

    .line 62
    #@3e
    .line 63
    invoke-virtual {v4, v7}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 64
    .line 65
    #@41
    .line 66
    move-result v7

    #@42
    .line 67
    :cond_3
    if-lez v7, :cond_4

    .line 68
    #@44
    .line 69
    add-int/lit8 v7, v7, 0x1

    .line 70
    #@46
    .line 71
    invoke-virtual {v4, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 72
    .line 73
    #@49
    .line 74
    move-result-object v7

    #@4a
    .line 75
    goto :goto_1

    #@4b
    .line 76
    :cond_4
    move-object v7, v4

    #@4c
    .line 77
    :goto_1
    const/4 v8, 0x0

    #@4d
    .line 78
    :goto_2
    array-length v9, p3

    #@4e
    .line 79
    if-ge v8, v9, :cond_1

    .line 80
    #@50
    .line 81
    aget-object v9, p3, v8

    .line 82
    #@52
    .line 83
    iget-object v9, v9, Lax/a5/b;->b:Ljava/lang/String;

    .line 84
    #@54
    .line 85
    invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    #@57
    .line 88
    move-result v9

    #@58
    .line 89
    if-eqz v9, :cond_5

    .line 90
    #@5a
    .line 91
    aget-object v7, p3, v8

    .line 92
    #@5c
    .line 93
    goto :goto_3

    #@5d
    .line 94
    :cond_5
    add-int/lit8 v8, v8, 0x1

    .line 95
    #@5f
    .line 96
    goto :goto_2

    #@60
    .line 97
    :goto_3
    if-eqz v7, :cond_7

    .line 98
    #@62
    .line 99
    iput-wide v5, v7, Lax/a5/b;->d:J

    .line 100
    #@64
    .line 101
    invoke-static {p0, v3}, Lax/a5/j;->c(Ljava/io/ByteArrayInputStream;I)[I

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v4

    #@68
    .line 105
    sget-object v5, Lax/a5/k;->e:[B

    .line 106
    #@6a
    .line 107
    invoke-static {p1, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 108
    .line 109
    #@6d
    .line 110
    move-result v5

    #@6e
    .line 111
    if-eqz v5, :cond_6

    .line 112
    #@70
    .line 113
    iput v3, v7, Lax/a5/b;->e:I

    .line 114
    #@72
    .line 115
    iput-object v4, v7, Lax/a5/b;->h:[I

    .line 116
    #@74
    .line 117
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 118
    #@76
    .line 119
    goto :goto_0

    #@77
    .line 120
    :cond_7
    const-string p0, "Missing profile key: "

    .line 121
    #@79
    .line 122
    invoke-virtual {p0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object p0

    #@7d
    .line 126
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 127
    .line 128
    #@80
    .line 129
    return-object v2

    #@81
    .line 130
    :cond_8
    return-object p3

    #@82
    .line 131
    :cond_9
    const-string p0, "Mismatched number of dex files found in metadata"

    .line 132
    #@84
    .line 133
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 134
    .line 135
    #@87
    .line 136
    return-object v2
.end method

.method public static g(Ljava/io/FileInputStream;[BLjava/lang/String;)[Lax/a5/b;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/a5/k;->b:[B

    .line 2
    #@2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    const/4 v0, 0x0

    #@7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    #@9
    .line 10
    const/4 p1, 0x1

    #@a
    .line 11
    invoke-static {p0, p1}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 12
    .line 13
    #@d
    .line 14
    move-result-wide v1

    #@e
    .line 15
    long-to-int p1, v1

    #@f
    .line 16
    const/4 v1, 0x4

    #@10
    .line 17
    invoke-static {p0, v1}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 18
    .line 19
    #@13
    .line 20
    move-result-wide v2

    #@14
    .line 21
    invoke-static {p0, v1}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 22
    .line 23
    #@17
    .line 24
    move-result-wide v4

    #@18
    .line 25
    long-to-int v1, v4

    #@19
    .line 26
    long-to-int v3, v2

    #@1a
    .line 27
    invoke-static {p0, v1, v3}, Lax/a5/c;->c(Ljava/io/FileInputStream;II)[B

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v1

    #@1e
    .line 31
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result p0

    #@22
    .line 35
    if-gtz p0, :cond_0

    .line 36
    #@24
    .line 37
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 38
    #@26
    .line 39
    invoke-direct {p0, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 40
    .line 41
    #@29
    .line 42
    :try_start_0
    invoke-static {p0, p2, p1}, Lax/a5/j;->h(Ljava/io/ByteArrayInputStream;Ljava/lang/String;I)[Lax/a5/b;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@2d
    .line 46
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 47
    .line 48
    #@30
    .line 49
    return-object p1

    #@31
    .line 50
    :catchall_0
    move-exception p1

    #@32
    .line 51
    :try_start_1
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    .line 53
    #@35
    .line 54
    goto :goto_0

    #@36
    .line 55
    :catchall_1
    move-exception p0

    #@37
    .line 56
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    #@3a
    .line 59
    :goto_0
    throw p1

    #@3b
    .line 60
    :cond_0
    const-string p0, "Content found after the end of file"

    .line 61
    #@3d
    .line 62
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 63
    .line 64
    #@40
    .line 65
    return-object v0

    #@41
    .line 66
    :cond_1
    const-string p0, "Unsupported version"

    .line 67
    #@43
    .line 68
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 69
    .line 70
    #@46
    .line 71
    return-object v0
.end method

.method public static h(Ljava/io/ByteArrayInputStream;Ljava/lang/String;I)[Lax/a5/b;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    move/from16 v1, p2

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v2

    #@8
    .line 9
    const/4 v3, 0x0

    #@9
    .line 10
    if-nez v2, :cond_0

    .line 11
    #@b
    .line 12
    new-array v0, v3, [Lax/a5/b;

    .line 13
    #@d
    .line 14
    return-object v0

    #@e
    .line 15
    :cond_0
    new-array v2, v1, [Lax/a5/b;

    .line 16
    #@10
    .line 17
    const/4 v4, 0x0

    #@11
    .line 18
    :goto_0
    const/4 v5, 0x2

    #@12
    .line 19
    if-ge v4, v1, :cond_1

    .line 20
    #@14
    .line 21
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 22
    .line 23
    #@17
    .line 24
    move-result-wide v6

    #@18
    .line 25
    long-to-int v7, v6

    #@19
    .line 26
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-wide v5

    #@1d
    .line 30
    long-to-int v13, v5

    #@1e
    .line 31
    const/4 v5, 0x4

    #@1f
    .line 32
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 33
    .line 34
    #@22
    .line 35
    move-result-wide v8

    #@23
    .line 36
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 37
    .line 38
    #@26
    .line 39
    move-result-wide v11

    #@27
    .line 40
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-wide v5

    #@2b
    .line 44
    new-instance v10, Lax/a5/b;

    .line 45
    #@2d
    .line 46
    move-object v14, v10

    #@2e
    .line 47
    new-instance v10, Ljava/lang/String;

    .line 48
    #@30
    .line 49
    invoke-static {v0, v7}, Lax/a5/c;->b(Ljava/io/InputStream;I)[B

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v7

    #@34
    .line 53
    sget-object v15, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 54
    #@36
    .line 55
    invoke-direct {v10, v7, v15}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 56
    .line 57
    #@39
    .line 58
    long-to-int v7, v8

    #@3a
    .line 59
    long-to-int v15, v5

    #@3b
    .line 60
    new-array v5, v13, [I

    .line 61
    #@3d
    .line 62
    new-instance v17, Ljava/util/TreeMap;

    .line 63
    #@3f
    .line 64
    invoke-direct/range {v17 .. v17}, Ljava/util/TreeMap;-><init>()V

    .line 65
    .line 66
    #@42
    .line 67
    move-object/from16 v9, p1

    .line 68
    #@44
    .line 69
    move-object/from16 v16, v5

    .line 70
    #@46
    .line 71
    move-object v8, v14

    #@47
    .line 72
    move v14, v7

    #@48
    .line 73
    invoke-direct/range {v8 .. v17}, Lax/a5/b;-><init>(Ljava/lang/String;Ljava/lang/String;JIII[ILjava/util/TreeMap;)V

    .line 74
    .line 75
    #@4b
    .line 76
    move-object v14, v8

    #@4c
    .line 77
    aput-object v14, v2, v4

    .line 78
    #@4e
    .line 79
    add-int/lit8 v4, v4, 0x1

    .line 80
    #@50
    .line 81
    goto :goto_0

    #@51
    .line 82
    :cond_1
    const/4 v4, 0x0

    #@52
    .line 83
    :goto_1
    if-ge v4, v1, :cond_e

    .line 84
    #@54
    .line 85
    aget-object v6, v2, v4

    .line 86
    #@56
    .line 87
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 88
    .line 89
    #@59
    .line 90
    move-result v7

    #@5a
    .line 91
    iget v8, v6, Lax/a5/b;->f:I

    .line 92
    #@5c
    .line 93
    iget v9, v6, Lax/a5/b;->g:I

    .line 94
    #@5e
    .line 95
    iget-object v10, v6, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 96
    #@60
    .line 97
    sub-int/2addr v7, v8

    #@61
    .line 98
    const/4 v8, 0x0

    #@62
    .line 99
    :cond_2
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 100
    .line 101
    #@65
    .line 102
    move-result v11

    #@66
    .line 103
    const/4 v12, 0x7

    #@67
    .line 104
    if-le v11, v7, :cond_7

    .line 105
    #@69
    .line 106
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-wide v13

    #@6d
    .line 110
    long-to-int v11, v13

    #@6e
    .line 111
    add-int/2addr v8, v11

    #@6f
    .line 112
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object v11

    #@73
    .line 116
    const/4 v13, 0x1

    #@74
    .line 117
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v14

    #@78
    .line 121
    invoke-virtual {v10, v11, v14}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    #@7b
    .line 124
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 125
    .line 126
    #@7e
    .line 127
    move-result-wide v14

    #@7f
    .line 128
    long-to-int v11, v14

    #@80
    .line 129
    :goto_2
    if-lez v11, :cond_2

    .line 130
    #@82
    .line 131
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 132
    .line 133
    #@85
    .line 134
    invoke-static {v0, v13}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 135
    .line 136
    #@88
    .line 137
    move-result-wide v14

    #@89
    .line 138
    long-to-int v15, v14

    #@8a
    .line 139
    const/4 v14, 0x6

    #@8b
    .line 140
    if-ne v15, v14, :cond_4

    .line 141
    #@8d
    .line 142
    :cond_3
    :goto_3
    move/from16 v16, v4

    .line 143
    #@8f
    .line 144
    const/4 v14, 0x0

    #@90
    .line 145
    goto :goto_6

    #@91
    .line 146
    :cond_4
    if-ne v15, v12, :cond_5

    .line 147
    #@93
    .line 148
    goto :goto_3

    #@94
    .line 149
    :cond_5
    :goto_4
    if-lez v15, :cond_3

    .line 150
    #@96
    .line 151
    invoke-static {v0, v13}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 152
    .line 153
    #@99
    .line 154
    move/from16 v16, v4

    .line 155
    #@9b
    .line 156
    const/4 v14, 0x0

    #@9c
    .line 157
    invoke-static {v0, v13}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 158
    .line 159
    #@9f
    .line 160
    move-result-wide v3

    #@a0
    .line 161
    long-to-int v4, v3

    #@a1
    .line 162
    :goto_5
    if-lez v4, :cond_6

    .line 163
    #@a3
    .line 164
    invoke-static {v0, v5}, Lax/a5/c;->d(Ljava/io/InputStream;I)J

    .line 165
    .line 166
    #@a6
    .line 167
    add-int/lit8 v4, v4, -0x1

    .line 168
    #@a8
    .line 169
    goto :goto_5

    #@a9
    .line 170
    :cond_6
    add-int/lit8 v15, v15, -0x1

    .line 171
    #@ab
    .line 172
    move/from16 v4, v16

    .line 173
    #@ad
    .line 174
    const/4 v3, 0x0

    #@ae
    .line 175
    goto :goto_4

    #@af
    .line 176
    :goto_6
    add-int/lit8 v11, v11, -0x1

    .line 177
    #@b1
    .line 178
    move/from16 v4, v16

    .line 179
    #@b3
    .line 180
    const/4 v3, 0x0

    #@b4
    .line 181
    goto :goto_2

    #@b5
    .line 182
    :cond_7
    move/from16 v16, v4

    .line 183
    #@b7
    .line 184
    const/4 v14, 0x0

    #@b8
    .line 185
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 186
    .line 187
    #@bb
    .line 188
    move-result v3

    #@bc
    .line 189
    if-ne v3, v7, :cond_d

    .line 190
    #@be
    .line 191
    iget v3, v6, Lax/a5/b;->e:I

    .line 192
    #@c0
    .line 193
    invoke-static {v0, v3}, Lax/a5/j;->c(Ljava/io/ByteArrayInputStream;I)[I

    .line 194
    .line 195
    #@c3
    .line 196
    move-result-object v3

    #@c4
    .line 197
    iput-object v3, v6, Lax/a5/b;->h:[I

    .line 198
    #@c6
    .line 199
    mul-int/lit8 v3, v9, 0x2

    .line 200
    #@c8
    .line 201
    add-int/2addr v3, v12

    #@c9
    .line 202
    and-int/lit8 v3, v3, -0x8

    .line 203
    #@cb
    .line 204
    div-int/lit8 v3, v3, 0x8

    .line 205
    #@cd
    .line 206
    invoke-static {v0, v3}, Lax/a5/c;->b(Ljava/io/InputStream;I)[B

    .line 207
    .line 208
    #@d0
    .line 209
    move-result-object v3

    #@d1
    .line 210
    invoke-static {v3}, Ljava/util/BitSet;->valueOf([B)Ljava/util/BitSet;

    .line 211
    .line 212
    #@d4
    .line 213
    move-result-object v3

    #@d5
    .line 214
    const/4 v4, 0x0

    #@d6
    .line 215
    :goto_7
    if-ge v4, v9, :cond_c

    .line 216
    #@d8
    .line 217
    invoke-virtual {v3, v4}, Ljava/util/BitSet;->get(I)Z

    .line 218
    .line 219
    #@db
    .line 220
    move-result v6

    #@dc
    .line 221
    if-eqz v6, :cond_8

    .line 222
    #@de
    .line 223
    const/4 v6, 0x2

    #@df
    .line 224
    goto :goto_8

    #@e0
    .line 225
    :cond_8
    const/4 v6, 0x0

    #@e1
    .line 226
    :goto_8
    add-int v7, v4, v9

    .line 227
    #@e3
    .line 228
    invoke-virtual {v3, v7}, Ljava/util/BitSet;->get(I)Z

    .line 229
    .line 230
    #@e6
    .line 231
    move-result v7

    #@e7
    .line 232
    if-eqz v7, :cond_9

    .line 233
    #@e9
    .line 234
    or-int/lit8 v6, v6, 0x4

    .line 235
    #@eb
    .line 236
    :cond_9
    if-eqz v6, :cond_b

    .line 237
    #@ed
    .line 238
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    #@f0
    .line 241
    move-result-object v7

    #@f1
    .line 242
    invoke-virtual {v10, v7}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    #@f4
    .line 245
    move-result-object v7

    #@f5
    .line 246
    check-cast v7, Ljava/lang/Integer;

    .line 247
    #@f7
    .line 248
    if-nez v7, :cond_a

    .line 249
    #@f9
    .line 250
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    #@fc
    .line 253
    move-result-object v7

    #@fd
    .line 254
    :cond_a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    #@100
    .line 257
    move-result-object v8

    #@101
    .line 258
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 259
    .line 260
    #@104
    .line 261
    move-result v7

    #@105
    .line 262
    or-int/2addr v6, v7

    #@106
    .line 263
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 264
    .line 265
    #@109
    .line 266
    move-result-object v6

    #@10a
    .line 267
    invoke-virtual {v10, v8, v6}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    #@10d
    .line 270
    :cond_b
    add-int/lit8 v4, v4, 0x1

    .line 271
    #@10f
    .line 272
    goto :goto_7

    #@110
    .line 273
    :cond_c
    add-int/lit8 v4, v16, 0x1

    .line 274
    #@112
    .line 275
    const/4 v3, 0x0

    #@113
    .line 276
    goto/16 :goto_1

    .line 277
    #@115
    .line 278
    :cond_d
    const-string v0, "Read too much data during profile line parse"

    .line 279
    #@117
    .line 280
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 281
    .line 282
    #@11a
    .line 283
    const/4 v0, 0x0

    #@11b
    .line 284
    return-object v0

    #@11c
    .line 285
    :cond_e
    return-object v2
.end method

.method public static i(Ljava/io/ByteArrayOutputStream;[B[Lax/a5/b;)Z
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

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
    sget-object v3, Lax/a5/k;->a:[B

    .line 8
    #@8
    .line 9
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v4

    #@c
    .line 13
    const/4 v5, 0x4

    #@d
    .line 14
    const/4 v6, 0x0

    #@e
    .line 15
    const/4 v7, 0x1

    #@f
    .line 16
    if-eqz v4, :cond_10

    .line 17
    #@11
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    #@13
    .line 20
    const/4 v4, 0x3

    #@14
    .line 21
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    #@17
    .line 24
    new-instance v8, Ljava/util/ArrayList;

    .line 25
    #@19
    .line 26
    invoke-direct {v8, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    #@1c
    .line 29
    new-instance v9, Ljava/io/ByteArrayOutputStream;

    .line 30
    #@1e
    .line 31
    invoke-direct {v9}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 32
    .line 33
    #@21
    .line 34
    :try_start_0
    array-length v10, v2

    #@22
    .line 35
    invoke-static {v9, v10}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 36
    .line 37
    #@25
    .line 38
    const/4 v10, 0x2

    #@26
    .line 39
    const/4 v11, 0x0

    #@27
    .line 40
    const/4 v12, 0x2

    #@28
    .line 41
    :goto_0
    array-length v13, v2

    #@29
    .line 42
    if-ge v11, v13, :cond_0

    .line 43
    #@2b
    .line 44
    aget-object v13, v2, v11

    .line 45
    #@2d
    .line 46
    iget-wide v14, v13, Lax/a5/b;->c:J

    .line 47
    #@2f
    .line 48
    invoke-static {v9, v14, v15, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 49
    .line 50
    #@32
    .line 51
    iget-wide v14, v13, Lax/a5/b;->d:J

    .line 52
    #@34
    .line 53
    invoke-static {v9, v14, v15, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 54
    .line 55
    #@37
    .line 56
    iget v14, v13, Lax/a5/b;->g:I

    .line 57
    #@39
    .line 58
    int-to-long v14, v14

    #@3a
    .line 59
    invoke-static {v9, v14, v15, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 60
    .line 61
    #@3d
    .line 62
    iget-object v14, v13, Lax/a5/b;->a:Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    iget-object v13, v13, Lax/a5/b;->b:Ljava/lang/String;

    .line 65
    #@41
    .line 66
    invoke-static {v14, v13, v3}, Lax/a5/j;->b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v13

    #@45
    .line 70
    add-int/lit8 v12, v12, 0xe

    .line 71
    #@47
    .line 72
    sget-object v14, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 73
    #@49
    .line 74
    invoke-virtual {v13, v14}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v15

    #@4d
    .line 78
    array-length v15, v15

    #@4e
    .line 79
    invoke-static {v9, v15}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 80
    .line 81
    #@51
    .line 82
    add-int/2addr v12, v15

    #@52
    .line 83
    invoke-virtual {v13, v14}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v13

    #@56
    .line 87
    invoke-virtual {v9, v13}, Ljava/io/OutputStream;->write([B)V

    .line 88
    .line 89
    #@59
    .line 90
    add-int/lit8 v11, v11, 0x1

    .line 91
    #@5b
    .line 92
    goto :goto_0

    #@5c
    .line 93
    :goto_1
    move-object v1, v0

    #@5d
    .line 94
    goto/16 :goto_12

    .line 95
    #@5f
    .line 96
    :catchall_0
    move-exception v0

    #@60
    .line 97
    goto :goto_1

    #@61
    .line 98
    :cond_0
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v3

    #@65
    .line 102
    array-length v11, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@66
    .line 103
    const-string v13, ", does not match actual size "

    .line 104
    #@68
    .line 105
    const-string v14, "Expected size "

    .line 106
    #@6a
    .line 107
    if-ne v12, v11, :cond_f

    .line 108
    #@6c
    .line 109
    :try_start_1
    new-instance v11, Lax/a5/l;

    .line 110
    #@6e
    .line 111
    invoke-direct {v11, v7, v3, v6}, Lax/a5/l;-><init>(I[BZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    #@71
    .line 114
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 115
    .line 116
    #@74
    .line 117
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    #@77
    .line 120
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    .line 121
    #@79
    .line 122
    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 123
    .line 124
    #@7c
    .line 125
    const/4 v9, 0x0

    #@7d
    .line 126
    const/4 v11, 0x0

    #@7e
    .line 127
    :goto_2
    :try_start_2
    array-length v12, v2

    #@7f
    .line 128
    if-ge v9, v12, :cond_2

    .line 129
    #@81
    .line 130
    aget-object v12, v2, v9

    .line 131
    #@83
    .line 132
    invoke-static {v3, v9}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 133
    .line 134
    #@86
    .line 135
    add-int/lit8 v11, v11, 0x4

    .line 136
    #@88
    .line 137
    iget v15, v12, Lax/a5/b;->e:I

    .line 138
    #@8a
    .line 139
    invoke-static {v3, v15}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 140
    .line 141
    #@8d
    .line 142
    iget v15, v12, Lax/a5/b;->e:I

    .line 143
    #@8f
    .line 144
    mul-int/lit8 v15, v15, 0x2

    .line 145
    #@91
    .line 146
    add-int/2addr v11, v15

    #@92
    .line 147
    iget-object v12, v12, Lax/a5/b;->h:[I

    .line 148
    #@94
    .line 149
    array-length v15, v12

    #@95
    .line 150
    const/16 v17, 0x0

    .line 151
    #@97
    .line 152
    :goto_3
    if-ge v6, v15, :cond_1

    .line 153
    #@99
    .line 154
    aget v18, v12, v6

    .line 155
    #@9b
    .line 156
    const/16 p1, 0x2

    .line 157
    #@9d
    .line 158
    sub-int v10, v18, v17

    .line 159
    #@9f
    .line 160
    invoke-static {v3, v10}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 161
    .line 162
    #@a2
    .line 163
    add-int/lit8 v6, v6, 0x1

    .line 164
    #@a4
    .line 165
    move/from16 v17, v18

    .line 166
    #@a6
    .line 167
    const/4 v10, 0x2

    #@a7
    .line 168
    goto :goto_3

    #@a8
    .line 169
    :cond_1
    const/16 p1, 0x2

    .line 170
    #@aa
    .line 171
    add-int/lit8 v9, v9, 0x1

    .line 172
    #@ac
    .line 173
    const/4 v6, 0x0

    #@ad
    .line 174
    const/4 v10, 0x2

    #@ae
    .line 175
    goto :goto_2

    #@af
    .line 176
    :goto_4
    move-object v1, v0

    #@b0
    .line 177
    goto/16 :goto_10

    .line 178
    #@b2
    .line 179
    :catchall_1
    move-exception v0

    #@b3
    .line 180
    goto :goto_4

    #@b4
    .line 181
    :cond_2
    const/16 p1, 0x2

    .line 182
    #@b6
    .line 183
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 184
    .line 185
    #@b9
    .line 186
    move-result-object v6

    #@ba
    .line 187
    array-length v9, v6

    #@bb
    .line 188
    if-ne v11, v9, :cond_e

    .line 189
    #@bd
    .line 190
    new-instance v9, Lax/a5/l;

    .line 191
    #@bf
    .line 192
    invoke-direct {v9, v4, v6, v7}, Lax/a5/l;-><init>(I[BZ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 193
    .line 194
    #@c2
    .line 195
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 196
    .line 197
    #@c5
    .line 198
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    #@c8
    .line 201
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    .line 202
    #@ca
    .line 203
    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 204
    .line 205
    #@cd
    .line 206
    const/4 v6, 0x0

    #@ce
    .line 207
    const/4 v9, 0x0

    #@cf
    .line 208
    :goto_5
    :try_start_3
    array-length v10, v2

    #@d0
    .line 209
    if-ge v6, v10, :cond_4

    .line 210
    #@d2
    .line 211
    aget-object v10, v2, v6

    .line 212
    #@d4
    .line 213
    iget-object v11, v10, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 214
    #@d6
    .line 215
    invoke-virtual {v11}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 216
    .line 217
    #@d9
    .line 218
    move-result-object v11

    #@da
    .line 219
    invoke-interface {v11}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    #@dd
    .line 222
    move-result-object v11

    #@de
    .line 223
    const/4 v12, 0x0

    #@df
    .line 224
    :goto_6
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    #@e2
    .line 227
    move-result v15

    #@e3
    .line 228
    if-eqz v15, :cond_3

    .line 229
    #@e5
    .line 230
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    #@e8
    .line 233
    move-result-object v15

    #@e9
    .line 234
    check-cast v15, Ljava/util/Map$Entry;

    .line 235
    #@eb
    .line 236
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 237
    .line 238
    #@ee
    .line 239
    move-result-object v15

    #@ef
    .line 240
    check-cast v15, Ljava/lang/Integer;

    .line 241
    #@f1
    .line 242
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 243
    .line 244
    #@f4
    .line 245
    move-result v15

    #@f5
    .line 246
    or-int/2addr v12, v15

    #@f6
    .line 247
    goto :goto_6

    #@f7
    .line 248
    :cond_3
    new-instance v11, Ljava/io/ByteArrayOutputStream;

    .line 249
    #@f9
    .line 250
    invoke-direct {v11}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 251
    .line 252
    #@fc
    .line 253
    :try_start_4
    invoke-static {v11, v12, v10}, Lax/a5/j;->l(Ljava/io/ByteArrayOutputStream;ILax/a5/b;)V

    .line 254
    .line 255
    #@ff
    .line 256
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 257
    .line 258
    #@102
    .line 259
    move-result-object v15
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    #@103
    .line 260
    :try_start_5
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 261
    .line 262
    #@106
    .line 263
    new-instance v11, Ljava/io/ByteArrayOutputStream;

    .line 264
    #@108
    .line 265
    invoke-direct {v11}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 266
    .line 267
    #@10b
    .line 268
    :try_start_6
    invoke-static {v11, v10}, Lax/a5/j;->m(Ljava/io/ByteArrayOutputStream;Lax/a5/b;)V

    .line 269
    .line 270
    #@10e
    .line 271
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 272
    .line 273
    #@111
    .line 274
    move-result-object v10
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    #@112
    .line 275
    :try_start_7
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 276
    .line 277
    #@115
    .line 278
    invoke-static {v3, v6}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 279
    .line 280
    #@118
    .line 281
    array-length v11, v15

    #@119
    .line 282
    add-int/lit8 v11, v11, 0x2

    .line 283
    #@11b
    .line 284
    array-length v4, v10

    #@11c
    .line 285
    add-int/2addr v11, v4

    #@11d
    .line 286
    add-int/lit8 v9, v9, 0x6

    .line 287
    #@11f
    .line 288
    move-object/from16 v18, v8

    .line 289
    #@121
    .line 290
    int-to-long v7, v11

    #@122
    .line 291
    invoke-static {v3, v7, v8, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 292
    .line 293
    #@125
    .line 294
    invoke-static {v3, v12}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 295
    .line 296
    #@128
    .line 297
    invoke-virtual {v3, v15}, Ljava/io/OutputStream;->write([B)V

    .line 298
    .line 299
    #@12b
    .line 300
    invoke-virtual {v3, v10}, Ljava/io/OutputStream;->write([B)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 301
    .line 302
    #@12e
    .line 303
    add-int/2addr v9, v11

    #@12f
    .line 304
    add-int/lit8 v6, v6, 0x1

    .line 305
    #@131
    .line 306
    move-object/from16 v8, v18

    .line 307
    #@133
    .line 308
    const/4 v4, 0x3

    #@134
    .line 309
    const/4 v7, 0x1

    #@135
    .line 310
    goto :goto_5

    #@136
    .line 311
    :catchall_2
    move-exception v0

    #@137
    .line 312
    move-object v1, v0

    #@138
    .line 313
    goto/16 :goto_e

    .line 314
    #@13a
    .line 315
    :catchall_3
    move-exception v0

    #@13b
    .line 316
    move-object v1, v0

    #@13c
    .line 317
    :try_start_8
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 318
    .line 319
    #@13f
    .line 320
    goto :goto_7

    #@140
    .line 321
    :catchall_4
    move-exception v0

    #@141
    .line 322
    :try_start_9
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 323
    .line 324
    #@144
    .line 325
    :goto_7
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    #@145
    .line 326
    :catchall_5
    move-exception v0

    #@146
    .line 327
    move-object v1, v0

    #@147
    .line 328
    :try_start_a
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 329
    .line 330
    #@14a
    .line 331
    goto :goto_8

    #@14b
    .line 332
    :catchall_6
    move-exception v0

    #@14c
    .line 333
    :try_start_b
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 334
    .line 335
    #@14f
    .line 336
    :goto_8
    throw v1

    #@150
    .line 337
    :cond_4
    move-object/from16 v18, v8

    .line 338
    #@152
    .line 339
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 340
    .line 341
    #@155
    .line 342
    move-result-object v2

    #@156
    .line 343
    array-length v6, v2

    #@157
    .line 344
    if-ne v9, v6, :cond_d

    .line 345
    #@159
    .line 346
    new-instance v6, Lax/a5/l;

    .line 347
    #@15b
    .line 348
    const/4 v4, 0x1

    #@15c
    .line 349
    invoke-direct {v6, v5, v2, v4}, Lax/a5/l;-><init>(I[BZ)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 350
    .line 351
    #@15f
    .line 352
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 353
    .line 354
    #@162
    .line 355
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 356
    .line 357
    #@165
    .line 358
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 359
    .line 360
    #@168
    .line 361
    move-result v2

    #@169
    .line 362
    mul-int/lit8 v2, v2, 0x10

    .line 363
    #@16b
    .line 364
    int-to-long v2, v2

    #@16c
    .line 365
    const-wide/16 v6, 0xc

    .line 366
    #@16e
    .line 367
    add-long/2addr v6, v2

    #@16f
    .line 368
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 369
    .line 370
    #@172
    .line 371
    move-result v2

    #@173
    .line 372
    int-to-long v2, v2

    #@174
    .line 373
    invoke-static {v0, v2, v3, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 374
    .line 375
    #@177
    .line 376
    const/4 v2, 0x0

    #@178
    .line 377
    :goto_9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 378
    .line 379
    #@17b
    .line 380
    move-result v3

    #@17c
    .line 381
    if-ge v2, v3, :cond_b

    .line 382
    #@17e
    .line 383
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 384
    .line 385
    #@181
    .line 386
    move-result-object v3

    #@182
    .line 387
    check-cast v3, Lax/a5/l;

    .line 388
    #@184
    .line 389
    iget v8, v3, Lax/a5/l;->a:I

    .line 390
    #@186
    .line 391
    iget-object v9, v3, Lax/a5/l;->b:[B

    .line 392
    #@188
    .line 393
    const/4 v4, 0x1

    #@189
    .line 394
    const/4 v10, 0x2

    #@18a
    .line 395
    const/4 v11, 0x3

    #@18b
    .line 396
    if-eq v8, v4, :cond_9

    .line 397
    #@18d
    .line 398
    if-eq v8, v10, :cond_8

    .line 399
    #@18f
    .line 400
    if-eq v8, v11, :cond_7

    .line 401
    #@191
    .line 402
    if-eq v8, v5, :cond_6

    .line 403
    #@193
    .line 404
    const/4 v12, 0x5

    #@194
    .line 405
    if-ne v8, v12, :cond_5

    .line 406
    #@196
    .line 407
    const/4 v8, 0x4

    #@197
    .line 408
    goto :goto_a

    #@198
    .line 409
    :cond_5
    const/4 v0, 0x0

    #@199
    .line 410
    throw v0

    #@19a
    .line 411
    :cond_6
    const/4 v8, 0x3

    #@19b
    .line 412
    goto :goto_a

    #@19c
    .line 413
    :cond_7
    const/4 v8, 0x2

    #@19d
    .line 414
    goto :goto_a

    #@19e
    .line 415
    :cond_8
    const/4 v8, 0x1

    #@19f
    .line 416
    goto :goto_a

    #@1a0
    .line 417
    :cond_9
    const/4 v8, 0x0

    #@1a1
    .line 418
    :goto_a
    int-to-long v12, v8

    #@1a2
    .line 419
    invoke-static {v0, v12, v13, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 420
    .line 421
    #@1a5
    .line 422
    invoke-static {v0, v6, v7, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 423
    .line 424
    #@1a8
    .line 425
    iget-boolean v3, v3, Lax/a5/l;->c:Z

    .line 426
    #@1aa
    .line 427
    if-eqz v3, :cond_a

    .line 428
    #@1ac
    .line 429
    array-length v3, v9

    #@1ad
    .line 430
    int-to-long v12, v3

    #@1ae
    .line 431
    invoke-static {v9}, Lax/a5/c;->a([B)[B

    .line 432
    .line 433
    #@1b1
    .line 434
    move-result-object v3

    #@1b2
    .line 435
    move-object/from16 v8, v18

    .line 436
    #@1b4
    .line 437
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    #@1b7
    .line 440
    array-length v9, v3

    #@1b8
    .line 441
    int-to-long v14, v9

    #@1b9
    .line 442
    invoke-static {v0, v14, v15, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 443
    .line 444
    #@1bc
    .line 445
    invoke-static {v0, v12, v13, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 446
    .line 447
    #@1bf
    .line 448
    array-length v3, v3

    #@1c0
    .line 449
    :goto_b
    int-to-long v12, v3

    #@1c1
    .line 450
    add-long/2addr v6, v12

    #@1c2
    .line 451
    goto :goto_c

    #@1c3
    .line 452
    :cond_a
    move-object/from16 v8, v18

    .line 453
    #@1c5
    .line 454
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 455
    .line 456
    #@1c8
    .line 457
    array-length v3, v9

    #@1c9
    .line 458
    int-to-long v12, v3

    #@1ca
    .line 459
    invoke-static {v0, v12, v13, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 460
    .line 461
    #@1cd
    .line 462
    const-wide/16 v12, 0x0

    .line 463
    #@1cf
    .line 464
    invoke-static {v0, v12, v13, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 465
    .line 466
    #@1d2
    .line 467
    array-length v3, v9

    #@1d3
    .line 468
    goto :goto_b

    #@1d4
    .line 469
    :goto_c
    add-int/lit8 v2, v2, 0x1

    .line 470
    #@1d6
    .line 471
    move-object/from16 v18, v8

    .line 472
    #@1d8
    .line 473
    const/16 p1, 0x2

    .line 474
    #@1da
    .line 475
    goto :goto_9

    #@1db
    .line 476
    :cond_b
    move-object/from16 v8, v18

    .line 477
    #@1dd
    .line 478
    const/4 v6, 0x0

    #@1de
    .line 479
    :goto_d
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 480
    .line 481
    #@1e1
    .line 482
    move-result v1

    #@1e2
    .line 483
    if-ge v6, v1, :cond_c

    .line 484
    #@1e4
    .line 485
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 486
    .line 487
    #@1e7
    .line 488
    move-result-object v1

    #@1e8
    .line 489
    check-cast v1, [B

    .line 490
    #@1ea
    .line 491
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 492
    .line 493
    #@1ed
    .line 494
    add-int/lit8 v6, v6, 0x1

    .line 495
    #@1ef
    .line 496
    goto :goto_d

    #@1f0
    .line 497
    :cond_c
    const/4 v4, 0x1

    #@1f1
    .line 498
    goto/16 :goto_1a

    .line 499
    #@1f3
    .line 500
    :cond_d
    :try_start_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 501
    #@1f5
    .line 502
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 503
    .line 504
    #@1f8
    .line 505
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    #@1fb
    .line 508
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 509
    .line 510
    #@1fe
    .line 511
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    #@201
    .line 514
    array-length v1, v2

    #@202
    .line 515
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    #@205
    .line 518
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 519
    .line 520
    #@208
    .line 521
    move-result-object v0

    #@209
    .line 522
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 523
    #@20b
    .line 524
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 525
    .line 526
    #@20e
    .line 527
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    #@20f
    .line 528
    :goto_e
    :try_start_d
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 529
    .line 530
    #@212
    .line 531
    goto :goto_f

    #@213
    .line 532
    :catchall_7
    move-exception v0

    #@214
    .line 533
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 534
    .line 535
    #@217
    .line 536
    :goto_f
    throw v1

    #@218
    .line 537
    :cond_e
    :try_start_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 538
    #@21a
    .line 539
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 540
    .line 541
    #@21d
    .line 542
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 543
    .line 544
    #@220
    .line 545
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    #@223
    .line 548
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    #@226
    .line 551
    array-length v1, v6

    #@227
    .line 552
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    #@22a
    .line 555
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 556
    .line 557
    #@22d
    .line 558
    move-result-object v0

    #@22e
    .line 559
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 560
    #@230
    .line 561
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    #@233
    .line 564
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    #@234
    .line 565
    :goto_10
    :try_start_f
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 566
    .line 567
    #@237
    .line 568
    goto :goto_11

    #@238
    .line 569
    :catchall_8
    move-exception v0

    #@239
    .line 570
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 571
    .line 572
    #@23c
    .line 573
    :goto_11
    throw v1

    #@23d
    .line 574
    :cond_f
    :try_start_10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 575
    #@23f
    .line 576
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 577
    .line 578
    #@242
    .line 579
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    .line 581
    #@245
    .line 582
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    #@248
    .line 585
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 586
    .line 587
    #@24b
    .line 588
    array-length v1, v3

    #@24c
    .line 589
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    #@24f
    .line 592
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 593
    .line 594
    #@252
    .line 595
    move-result-object v0

    #@253
    .line 596
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 597
    #@255
    .line 598
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 599
    .line 600
    #@258
    .line 601
    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    #@259
    .line 602
    :goto_12
    :try_start_11
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 603
    .line 604
    #@25c
    .line 605
    goto :goto_13

    #@25d
    .line 606
    :catchall_9
    move-exception v0

    #@25e
    .line 607
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 608
    .line 609
    #@261
    .line 610
    :goto_13
    throw v1

    #@262
    .line 611
    :cond_10
    sget-object v3, Lax/a5/k;->b:[B

    .line 612
    #@264
    .line 613
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 614
    .line 615
    #@267
    .line 616
    move-result v6

    #@268
    .line 617
    if-eqz v6, :cond_11

    .line 618
    #@26a
    .line 619
    invoke-static {v2, v3}, Lax/a5/j;->a([Lax/a5/b;[B)[B

    .line 620
    .line 621
    #@26d
    .line 622
    move-result-object v1

    #@26e
    .line 623
    array-length v2, v2

    #@26f
    .line 624
    int-to-long v2, v2

    #@270
    .line 625
    const/4 v4, 0x1

    #@271
    .line 626
    invoke-static {v0, v2, v3, v4}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 627
    .line 628
    #@274
    .line 629
    array-length v2, v1

    #@275
    .line 630
    int-to-long v2, v2

    #@276
    .line 631
    invoke-static {v0, v2, v3, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 632
    .line 633
    #@279
    .line 634
    invoke-static {v1}, Lax/a5/c;->a([B)[B

    .line 635
    .line 636
    #@27c
    .line 637
    move-result-object v1

    #@27d
    .line 638
    array-length v2, v1

    #@27e
    .line 639
    int-to-long v2, v2

    #@27f
    .line 640
    invoke-static {v0, v2, v3, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 641
    .line 642
    #@282
    .line 643
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 644
    .line 645
    #@285
    .line 646
    return v4

    #@286
    .line 647
    :cond_11
    const/4 v4, 0x1

    #@287
    .line 648
    sget-object v3, Lax/a5/k;->d:[B

    .line 649
    #@289
    .line 650
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 651
    .line 652
    #@28c
    .line 653
    move-result v6

    #@28d
    .line 654
    if-eqz v6, :cond_14

    .line 655
    #@28f
    .line 656
    array-length v1, v2

    #@290
    .line 657
    int-to-long v6, v1

    #@291
    .line 658
    invoke-static {v0, v6, v7, v4}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 659
    .line 660
    #@294
    .line 661
    array-length v1, v2

    #@295
    .line 662
    const/4 v6, 0x0

    #@296
    .line 663
    :goto_14
    if-ge v6, v1, :cond_c

    .line 664
    #@298
    .line 665
    aget-object v7, v2, v6

    .line 666
    #@29a
    .line 667
    iget-object v8, v7, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 668
    #@29c
    .line 669
    invoke-virtual {v8}, Ljava/util/TreeMap;->size()I

    .line 670
    .line 671
    #@29f
    .line 672
    move-result v8

    #@2a0
    .line 673
    mul-int/lit8 v8, v8, 0x4

    .line 674
    #@2a2
    .line 675
    iget-object v9, v7, Lax/a5/b;->a:Ljava/lang/String;

    .line 676
    #@2a4
    .line 677
    iget-object v10, v7, Lax/a5/b;->b:Ljava/lang/String;

    .line 678
    #@2a6
    .line 679
    invoke-static {v9, v10, v3}, Lax/a5/j;->b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 680
    .line 681
    #@2a9
    .line 682
    move-result-object v9

    #@2aa
    .line 683
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 684
    #@2ac
    .line 685
    invoke-virtual {v9, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 686
    .line 687
    #@2af
    .line 688
    move-result-object v11

    #@2b0
    .line 689
    array-length v11, v11

    #@2b1
    .line 690
    invoke-static {v0, v11}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 691
    .line 692
    #@2b4
    .line 693
    iget-object v11, v7, Lax/a5/b;->h:[I

    .line 694
    #@2b6
    .line 695
    array-length v11, v11

    #@2b7
    .line 696
    invoke-static {v0, v11}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 697
    .line 698
    #@2ba
    .line 699
    int-to-long v11, v8

    #@2bb
    .line 700
    invoke-static {v0, v11, v12, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 701
    .line 702
    #@2be
    .line 703
    iget-wide v11, v7, Lax/a5/b;->c:J

    .line 704
    #@2c0
    .line 705
    invoke-static {v0, v11, v12, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 706
    .line 707
    #@2c3
    .line 708
    invoke-virtual {v9, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 709
    .line 710
    #@2c6
    .line 711
    move-result-object v8

    #@2c7
    .line 712
    invoke-virtual {v0, v8}, Ljava/io/OutputStream;->write([B)V

    .line 713
    .line 714
    #@2ca
    .line 715
    iget-object v8, v7, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 716
    #@2cc
    .line 717
    invoke-virtual {v8}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    .line 718
    .line 719
    #@2cf
    .line 720
    move-result-object v8

    #@2d0
    .line 721
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 722
    .line 723
    #@2d3
    .line 724
    move-result-object v8

    #@2d4
    .line 725
    :goto_15
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 726
    .line 727
    #@2d7
    .line 728
    move-result v9

    #@2d8
    .line 729
    if-eqz v9, :cond_12

    .line 730
    #@2da
    .line 731
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 732
    .line 733
    #@2dd
    .line 734
    move-result-object v9

    #@2de
    .line 735
    check-cast v9, Ljava/lang/Integer;

    .line 736
    #@2e0
    .line 737
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 738
    .line 739
    #@2e3
    .line 740
    move-result v9

    #@2e4
    .line 741
    invoke-static {v0, v9}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 742
    .line 743
    #@2e7
    .line 744
    const/4 v9, 0x0

    #@2e8
    .line 745
    invoke-static {v0, v9}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 746
    .line 747
    #@2eb
    .line 748
    goto :goto_15

    #@2ec
    .line 749
    :cond_12
    iget-object v7, v7, Lax/a5/b;->h:[I

    .line 750
    #@2ee
    .line 751
    array-length v8, v7

    #@2ef
    .line 752
    const/4 v9, 0x0

    #@2f0
    .line 753
    :goto_16
    if-ge v9, v8, :cond_13

    .line 754
    #@2f2
    .line 755
    aget v10, v7, v9

    .line 756
    #@2f4
    .line 757
    invoke-static {v0, v10}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 758
    .line 759
    #@2f7
    .line 760
    add-int/lit8 v9, v9, 0x1

    .line 761
    #@2f9
    .line 762
    goto :goto_16

    #@2fa
    .line 763
    :cond_13
    add-int/lit8 v6, v6, 0x1

    .line 764
    #@2fc
    .line 765
    goto :goto_14

    #@2fd
    .line 766
    :cond_14
    sget-object v3, Lax/a5/k;->c:[B

    .line 767
    #@2ff
    .line 768
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 769
    .line 770
    #@302
    .line 771
    move-result v6

    #@303
    .line 772
    if-eqz v6, :cond_15

    .line 773
    #@305
    .line 774
    invoke-static {v2, v3}, Lax/a5/j;->a([Lax/a5/b;[B)[B

    .line 775
    .line 776
    #@308
    .line 777
    move-result-object v1

    #@309
    .line 778
    array-length v2, v2

    #@30a
    .line 779
    int-to-long v2, v2

    #@30b
    .line 780
    const/4 v4, 0x1

    #@30c
    .line 781
    invoke-static {v0, v2, v3, v4}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 782
    .line 783
    #@30f
    .line 784
    array-length v2, v1

    #@310
    .line 785
    int-to-long v2, v2

    #@311
    .line 786
    invoke-static {v0, v2, v3, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 787
    .line 788
    #@314
    .line 789
    invoke-static {v1}, Lax/a5/c;->a([B)[B

    .line 790
    .line 791
    #@317
    .line 792
    move-result-object v1

    #@318
    .line 793
    array-length v2, v1

    #@319
    .line 794
    int-to-long v2, v2

    #@31a
    .line 795
    invoke-static {v0, v2, v3, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 796
    .line 797
    #@31d
    .line 798
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 799
    .line 800
    #@320
    .line 801
    return v4

    #@321
    .line 802
    :cond_15
    sget-object v3, Lax/a5/k;->e:[B

    .line 803
    #@323
    .line 804
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 805
    .line 806
    #@326
    .line 807
    move-result v1

    #@327
    .line 808
    if-eqz v1, :cond_18

    .line 809
    #@329
    .line 810
    array-length v1, v2

    #@32a
    .line 811
    invoke-static {v0, v1}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 812
    .line 813
    #@32d
    .line 814
    array-length v1, v2

    #@32e
    .line 815
    const/4 v9, 0x0

    #@32f
    .line 816
    :goto_17
    if-ge v9, v1, :cond_c

    .line 817
    #@331
    .line 818
    aget-object v6, v2, v9

    .line 819
    #@333
    .line 820
    iget-object v7, v6, Lax/a5/b;->a:Ljava/lang/String;

    .line 821
    #@335
    .line 822
    iget-object v8, v6, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 823
    #@337
    .line 824
    iget-object v10, v6, Lax/a5/b;->b:Ljava/lang/String;

    .line 825
    #@339
    .line 826
    invoke-static {v7, v10, v3}, Lax/a5/j;->b(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 827
    .line 828
    #@33c
    .line 829
    move-result-object v7

    #@33d
    .line 830
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 831
    #@33f
    .line 832
    invoke-virtual {v7, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 833
    .line 834
    #@342
    .line 835
    move-result-object v11

    #@343
    .line 836
    array-length v11, v11

    #@344
    .line 837
    invoke-static {v0, v11}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 838
    .line 839
    #@347
    .line 840
    invoke-virtual {v8}, Ljava/util/TreeMap;->size()I

    .line 841
    .line 842
    #@34a
    .line 843
    move-result v11

    #@34b
    .line 844
    invoke-static {v0, v11}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 845
    .line 846
    #@34e
    .line 847
    iget-object v11, v6, Lax/a5/b;->h:[I

    .line 848
    #@350
    .line 849
    array-length v11, v11

    #@351
    .line 850
    invoke-static {v0, v11}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 851
    .line 852
    #@354
    .line 853
    iget-wide v11, v6, Lax/a5/b;->c:J

    .line 854
    #@356
    .line 855
    invoke-static {v0, v11, v12, v5}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 856
    .line 857
    #@359
    .line 858
    invoke-virtual {v7, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 859
    .line 860
    #@35c
    .line 861
    move-result-object v7

    #@35d
    .line 862
    invoke-virtual {v0, v7}, Ljava/io/OutputStream;->write([B)V

    .line 863
    .line 864
    #@360
    .line 865
    invoke-virtual {v8}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    .line 866
    .line 867
    #@363
    .line 868
    move-result-object v7

    #@364
    .line 869
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 870
    .line 871
    #@367
    .line 872
    move-result-object v7

    #@368
    .line 873
    :goto_18
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 874
    .line 875
    #@36b
    .line 876
    move-result v8

    #@36c
    .line 877
    if-eqz v8, :cond_16

    .line 878
    #@36e
    .line 879
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 880
    .line 881
    #@371
    .line 882
    move-result-object v8

    #@372
    .line 883
    check-cast v8, Ljava/lang/Integer;

    .line 884
    #@374
    .line 885
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 886
    .line 887
    #@377
    .line 888
    move-result v8

    #@378
    .line 889
    invoke-static {v0, v8}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 890
    .line 891
    #@37b
    .line 892
    goto :goto_18

    #@37c
    .line 893
    :cond_16
    iget-object v6, v6, Lax/a5/b;->h:[I

    .line 894
    #@37e
    .line 895
    array-length v7, v6

    #@37f
    .line 896
    const/4 v8, 0x0

    #@380
    .line 897
    :goto_19
    if-ge v8, v7, :cond_17

    .line 898
    #@382
    .line 899
    aget v10, v6, v8

    .line 900
    #@384
    .line 901
    invoke-static {v0, v10}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 902
    .line 903
    #@387
    .line 904
    add-int/lit8 v8, v8, 0x1

    .line 905
    #@389
    .line 906
    goto :goto_19

    #@38a
    .line 907
    :cond_17
    add-int/lit8 v9, v9, 0x1

    .line 908
    #@38c
    .line 909
    goto :goto_17

    #@38d
    .line 910
    :goto_1a
    return v4

    #@38e
    .line 911
    :cond_18
    const/16 v16, 0x0

    .line 912
    #@390
    .line 913
    return v16
.end method

.method public static j(Ljava/io/ByteArrayOutputStream;Lax/a5/b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/a5/j;->m(Ljava/io/ByteArrayOutputStream;Lax/a5/b;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget v0, p1, Lax/a5/b;->g:I

    .line 5
    #@5
    .line 6
    iget-object v1, p1, Lax/a5/b;->h:[I

    .line 7
    #@7
    .line 8
    array-length v2, v1

    #@8
    .line 9
    const/4 v3, 0x0

    #@9
    .line 10
    const/4 v4, 0x0

    #@a
    .line 11
    :goto_0
    if-ge v3, v2, :cond_0

    .line 12
    #@c
    .line 13
    aget v5, v1, v3

    .line 14
    #@e
    .line 15
    sub-int v4, v5, v4

    .line 16
    #@10
    .line 17
    invoke-static {p0, v4}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 18
    .line 19
    #@13
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    #@15
    .line 22
    move v4, v5

    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    mul-int/lit8 v1, v0, 0x2

    .line 25
    #@19
    .line 26
    add-int/lit8 v1, v1, 0x7

    .line 27
    #@1b
    .line 28
    and-int/lit8 v1, v1, -0x8

    .line 29
    #@1d
    .line 30
    div-int/lit8 v1, v1, 0x8

    .line 31
    #@1f
    .line 32
    new-array v1, v1, [B

    .line 33
    #@21
    .line 34
    iget-object p1, p1, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 35
    #@23
    .line 36
    invoke-virtual {p1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p1

    #@27
    .line 40
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object p1

    #@2b
    .line 44
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v2

    #@2f
    .line 48
    if-eqz v2, :cond_3

    .line 49
    #@31
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v2

    #@35
    .line 54
    check-cast v2, Ljava/util/Map$Entry;

    .line 55
    #@37
    .line 56
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v3

    #@3b
    .line 60
    check-cast v3, Ljava/lang/Integer;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    #@40
    .line 65
    move-result v3

    #@41
    .line 66
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v2

    #@45
    .line 70
    check-cast v2, Ljava/lang/Integer;

    .line 71
    #@47
    .line 72
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    #@4a
    .line 75
    move-result v2

    #@4b
    .line 76
    and-int/lit8 v4, v2, 0x2

    .line 77
    #@4d
    .line 78
    const/4 v5, 0x1

    #@4e
    .line 79
    if-eqz v4, :cond_2

    .line 80
    #@50
    .line 81
    div-int/lit8 v4, v3, 0x8

    .line 82
    #@52
    .line 83
    aget-byte v6, v1, v4

    .line 84
    #@54
    .line 85
    rem-int/lit8 v7, v3, 0x8

    .line 86
    #@56
    .line 87
    shl-int v7, v5, v7

    .line 88
    #@58
    .line 89
    or-int/2addr v6, v7

    #@59
    .line 90
    int-to-byte v6, v6

    #@5a
    .line 91
    aput-byte v6, v1, v4

    .line 92
    #@5c
    .line 93
    :cond_2
    and-int/lit8 v2, v2, 0x4

    .line 94
    #@5e
    .line 95
    if-eqz v2, :cond_1

    .line 96
    #@60
    .line 97
    add-int/2addr v3, v0

    #@61
    .line 98
    div-int/lit8 v2, v3, 0x8

    .line 99
    #@63
    .line 100
    aget-byte v4, v1, v2

    .line 101
    #@65
    .line 102
    rem-int/lit8 v3, v3, 0x8

    .line 103
    #@67
    .line 104
    shl-int v3, v5, v3

    .line 105
    #@69
    .line 106
    or-int/2addr v3, v4

    #@6a
    .line 107
    int-to-byte v3, v3

    #@6b
    .line 108
    aput-byte v3, v1, v2

    .line 109
    #@6d
    .line 110
    goto :goto_1

    #@6e
    .line 111
    :cond_3
    invoke-virtual {p0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 112
    .line 113
    #@71
    .line 114
    return-void
.end method

.method public static k(Ljava/io/ByteArrayOutputStream;Lax/a5/b;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    #@2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    array-length v1, v1

    #@7
    .line 8
    invoke-static {p0, v1}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 9
    .line 10
    #@a
    .line 11
    iget v1, p1, Lax/a5/b;->e:I

    .line 12
    #@c
    .line 13
    invoke-static {p0, v1}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 14
    .line 15
    #@f
    .line 16
    iget v1, p1, Lax/a5/b;->f:I

    .line 17
    #@11
    .line 18
    int-to-long v1, v1

    #@12
    .line 19
    const/4 v3, 0x4

    #@13
    .line 20
    invoke-static {p0, v1, v2, v3}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-wide v1, p1, Lax/a5/b;->c:J

    .line 24
    #@18
    .line 25
    invoke-static {p0, v1, v2, v3}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget p1, p1, Lax/a5/b;->g:I

    .line 29
    #@1d
    .line 30
    int-to-long v1, p1

    #@1e
    .line 31
    invoke-static {p0, v1, v2, v3}, Lax/a5/c;->e(Ljava/io/OutputStream;JI)V

    .line 32
    .line 33
    #@21
    .line 34
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object p1

    #@25
    .line 38
    invoke-virtual {p0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method

.method public static l(Ljava/io/ByteArrayOutputStream;ILax/a5/b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget v0, p2, Lax/a5/b;->g:I

    .line 2
    #@2
    .line 3
    and-int/lit8 v1, p1, -0x2

    .line 4
    #@4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->bitCount(I)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    mul-int v1, v1, v0

    .line 10
    #@a
    .line 11
    add-int/lit8 v1, v1, 0x7

    .line 12
    #@c
    .line 13
    and-int/lit8 v1, v1, -0x8

    .line 14
    #@e
    .line 15
    div-int/lit8 v1, v1, 0x8

    .line 16
    #@10
    .line 17
    new-array v1, v1, [B

    .line 18
    #@12
    .line 19
    iget-object p2, p2, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 20
    #@14
    .line 21
    invoke-virtual {p2}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object p2

    #@18
    .line 25
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p2

    #@1c
    .line 29
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v2

    #@20
    .line 33
    if-eqz v2, :cond_4

    .line 34
    #@22
    .line 35
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v2

    #@26
    .line 39
    check-cast v2, Ljava/util/Map$Entry;

    .line 40
    #@28
    .line 41
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v3

    #@2c
    .line 45
    check-cast v3, Ljava/lang/Integer;

    .line 46
    #@2e
    .line 47
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v3

    #@32
    .line 51
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v2

    #@36
    .line 55
    check-cast v2, Ljava/lang/Integer;

    .line 56
    #@38
    .line 57
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v2

    #@3c
    .line 61
    const/4 v4, 0x1

    #@3d
    .line 62
    const/4 v5, 0x0

    #@3e
    .line 63
    const/4 v6, 0x1

    #@3f
    .line 64
    :goto_0
    const/4 v7, 0x4

    #@40
    .line 65
    if-gt v6, v7, :cond_0

    .line 66
    #@42
    .line 67
    if-ne v6, v4, :cond_1

    .line 68
    #@44
    .line 69
    :goto_1
    shl-int/lit8 v6, v6, 0x1

    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :cond_1
    and-int v7, v6, p1

    .line 73
    #@49
    .line 74
    if-nez v7, :cond_2

    .line 75
    #@4b
    .line 76
    goto :goto_1

    #@4c
    .line 77
    :cond_2
    and-int v7, v6, v2

    .line 78
    #@4e
    .line 79
    if-ne v7, v6, :cond_3

    .line 80
    #@50
    .line 81
    mul-int v7, v5, v0

    .line 82
    #@52
    .line 83
    add-int/2addr v7, v3

    #@53
    .line 84
    div-int/lit8 v8, v7, 0x8

    .line 85
    #@55
    .line 86
    aget-byte v9, v1, v8

    .line 87
    #@57
    .line 88
    rem-int/lit8 v7, v7, 0x8

    .line 89
    #@59
    .line 90
    shl-int v7, v4, v7

    .line 91
    #@5b
    .line 92
    or-int/2addr v7, v9

    #@5c
    .line 93
    int-to-byte v7, v7

    #@5d
    .line 94
    aput-byte v7, v1, v8

    .line 95
    #@5f
    .line 96
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 97
    #@61
    .line 98
    goto :goto_1

    #@62
    .line 99
    :cond_4
    invoke-virtual {p0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 100
    .line 101
    #@65
    .line 102
    return-void
.end method

.method public static m(Ljava/io/ByteArrayOutputStream;Lax/a5/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object p1, p1, Lax/a5/b;->i:Ljava/util/TreeMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    const/4 v0, 0x0

    #@b
    .line 12
    const/4 v1, 0x0

    #@c
    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    if-eqz v2, :cond_1

    .line 18
    #@12
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v2

    #@16
    .line 23
    check-cast v2, Ljava/util/Map$Entry;

    .line 24
    #@18
    .line 25
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v3

    #@1c
    .line 29
    check-cast v3, Ljava/lang/Integer;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result v3

    #@22
    .line 35
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v2

    #@26
    .line 39
    check-cast v2, Ljava/lang/Integer;

    .line 40
    #@28
    .line 41
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v2

    #@2c
    .line 45
    and-int/lit8 v2, v2, 0x1

    .line 46
    #@2e
    .line 47
    if-nez v2, :cond_0

    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_0
    sub-int v1, v3, v1

    .line 51
    #@33
    .line 52
    invoke-static {p0, v1}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 53
    .line 54
    #@36
    .line 55
    invoke-static {p0, v0}, Lax/a5/c;->f(Ljava/io/ByteArrayOutputStream;I)V

    .line 56
    .line 57
    #@39
    .line 58
    move v1, v3

    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :cond_1
    return-void
.end method
