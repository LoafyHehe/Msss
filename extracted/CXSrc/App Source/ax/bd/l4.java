# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 18 methods • 0 annotations • max 10 registers

.class public final Lax/bd/l4;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Lax/bd/l4;


# instance fields
.field public final a:Ljava/util/EnumMap;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/l4;

    .line 2
    #@2
    .line 3
    const/16 v1, 0x64

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Lax/bd/l4;-><init>(I)V

    .line 6
    .line 7
    #@7
    .line 8
    sput-object v0, Lax/bd/l4;->c:Lax/bd/l4;

    .line 9
    #@9
    .line 10
    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/EnumMap;

    .line 5
    #@5
    .line 6
    const-class v1, Lax/bd/k4;

    .line 7
    #@7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 9
    .line 10
    #@a
    .line 11
    iput-object v0, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 12
    #@c
    .line 13
    sget-object v1, Lax/bd/k4;->X:Lax/bd/k4;

    .line 14
    #@e
    .line 15
    sget-object v2, Lax/bd/i4;->X:Lax/bd/i4;

    .line 16
    #@10
    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    sget-object v1, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 21
    #@15
    .line 22
    invoke-virtual {v0, v1, v2}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    iput p1, p0, Lax/bd/l4;->b:I

    .line 26
    #@1a
    .line 27
    return-void
.end method

.method public constructor <init>(Ljava/util/EnumMap;I)V
    .locals 2

    #@0
    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    new-instance v0, Ljava/util/EnumMap;

    #@5
    const-class v1, Lax/bd/k4;

    #@7
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    #@a
    iput-object v0, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    #@c
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/EnumMap;->putAll(Ljava/util/Map;)V

    #@f
    iput p2, p0, Lax/bd/l4;->b:I

    #@11
    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    const/16 v0, -0x1e

    .line 2
    #@2
    .line 3
    if-eq p0, v0, :cond_6

    .line 4
    #@4
    .line 5
    const/16 v0, -0x14

    .line 6
    #@6
    .line 7
    if-eq p0, v0, :cond_5

    .line 8
    #@8
    .line 9
    const/16 v0, -0xa

    .line 10
    #@a
    .line 11
    if-eq p0, v0, :cond_4

    .line 12
    #@c
    .line 13
    if-eqz p0, :cond_3

    .line 14
    #@e
    .line 15
    const/16 v0, 0x1e

    .line 16
    #@10
    .line 17
    if-eq p0, v0, :cond_2

    .line 18
    #@12
    .line 19
    const/16 v0, 0x5a

    .line 20
    #@14
    .line 21
    if-eq p0, v0, :cond_1

    .line 22
    #@16
    .line 23
    const/16 v0, 0x64

    .line 24
    #@18
    .line 25
    if-eq p0, v0, :cond_0

    .line 26
    #@1a
    .line 27
    const-string p0, "OTHER"

    .line 28
    #@1c
    .line 29
    return-object p0

    #@1d
    .line 30
    :cond_0
    const-string p0, "UNKNOWN"

    .line 31
    #@1f
    .line 32
    return-object p0

    #@20
    .line 33
    :cond_1
    const-string p0, "REMOTE_CONFIG"

    .line 34
    #@22
    .line 35
    return-object p0

    #@23
    .line 36
    :cond_2
    const-string p0, "1P_INIT"

    .line 37
    #@25
    .line 38
    return-object p0

    #@26
    .line 39
    :cond_3
    const-string p0, "1P_API"

    .line 40
    #@28
    .line 41
    return-object p0

    #@29
    .line 42
    :cond_4
    const-string p0, "MANIFEST"

    .line 43
    #@2b
    .line 44
    return-object p0

    #@2c
    .line 45
    :cond_5
    const-string p0, "API"

    .line 46
    #@2e
    .line 47
    return-object p0

    #@2f
    .line 48
    :cond_6
    const-string p0, "TCF"

    .line 49
    #@31
    .line 50
    return-object p0
.end method

.method public static b(ILandroid/os/Bundle;)Lax/bd/l4;
    .locals 6

    #@0
    .line 1
    if-nez p1, :cond_0

    .line 2
    #@2
    .line 3
    new-instance p1, Lax/bd/l4;

    .line 4
    #@4
    .line 5
    invoke-direct {p1, p0}, Lax/bd/l4;-><init>(I)V

    .line 6
    .line 7
    #@7
    .line 8
    return-object p1

    #@8
    .line 9
    :cond_0
    new-instance v0, Ljava/util/EnumMap;

    .line 10
    #@a
    .line 11
    const-class v1, Lax/bd/k4;

    .line 12
    #@c
    .line 13
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 14
    .line 15
    #@f
    .line 16
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 17
    #@11
    .line 18
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 19
    #@13
    .line 20
    array-length v2, v1

    #@14
    .line 21
    const/4 v3, 0x0

    #@15
    .line 22
    :goto_0
    if-ge v3, v2, :cond_1

    .line 23
    #@17
    .line 24
    aget-object v4, v1, v3

    .line 25
    #@19
    .line 26
    iget-object v5, v4, Lax/bd/k4;->q:Ljava/lang/String;

    .line 27
    #@1b
    .line 28
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v5

    #@1f
    .line 32
    invoke-static {v5}, Lax/bd/l4;->d(Ljava/lang/String;)Lax/bd/i4;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v5

    #@23
    .line 36
    invoke-virtual {v0, v4, v5}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    #@26
    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    #@28
    .line 41
    goto :goto_0

    #@29
    .line 42
    :cond_1
    new-instance p1, Lax/bd/l4;

    .line 43
    #@2b
    .line 44
    invoke-direct {p1, v0, p0}, Lax/bd/l4;-><init>(Ljava/util/EnumMap;I)V

    .line 45
    .line 46
    #@2e
    .line 47
    return-object p1
.end method

.method public static c(ILjava/lang/String;)Lax/bd/l4;
    .locals 7

    #@0
    .line 1
    new-instance v0, Ljava/util/EnumMap;

    .line 2
    #@2
    .line 3
    const-class v1, Lax/bd/k4;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 11
    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    :goto_0
    array-length v3, v1

    #@d
    .line 14
    if-ge v2, v3, :cond_2

    .line 15
    #@f
    .line 16
    if-nez p1, :cond_0

    .line 17
    #@11
    .line 18
    const-string v3, ""

    .line 19
    #@13
    .line 20
    goto :goto_1

    #@14
    .line 21
    :cond_0
    move-object v3, p1

    #@15
    .line 22
    :goto_1
    aget-object v4, v1, v2

    .line 23
    #@17
    .line 24
    add-int/lit8 v5, v2, 0x2

    .line 25
    #@19
    .line 26
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v6

    #@1d
    .line 30
    if-ge v5, v6, :cond_1

    .line 31
    #@1f
    .line 32
    invoke-virtual {v3, v5}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    #@22
    .line 35
    move-result v3

    #@23
    .line 36
    invoke-static {v3}, Lax/bd/l4;->e(C)Lax/bd/i4;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v3

    #@27
    .line 40
    invoke-virtual {v0, v4, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    goto :goto_2

    #@2b
    .line 44
    :cond_1
    sget-object v3, Lax/bd/i4;->X:Lax/bd/i4;

    .line 45
    #@2d
    .line 46
    invoke-virtual {v0, v4, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    #@30
    .line 49
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 50
    #@32
    .line 51
    goto :goto_0

    #@33
    .line 52
    :cond_2
    new-instance p1, Lax/bd/l4;

    .line 53
    #@35
    .line 54
    invoke-direct {p1, v0, p0}, Lax/bd/l4;-><init>(Ljava/util/EnumMap;I)V

    .line 55
    .line 56
    #@38
    .line 57
    return-object p1
.end method

.method public static d(Ljava/lang/String;)Lax/bd/i4;
    .locals 2

    #@0
    .line 1
    sget-object v0, Lax/bd/i4;->X:Lax/bd/i4;

    .line 2
    #@2
    .line 3
    if-nez p0, :cond_0

    .line 4
    #@4
    .line 5
    return-object v0

    #@5
    .line 6
    :cond_0
    const-string v1, "granted"

    .line 7
    #@7
    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    #@a
    .line 11
    move-result v1

    #@b
    .line 12
    if-eqz v1, :cond_1

    .line 13
    #@d
    .line 14
    sget-object p0, Lax/bd/i4;->n0:Lax/bd/i4;

    .line 15
    #@f
    .line 16
    return-object p0

    #@10
    .line 17
    :cond_1
    const-string v1, "denied"

    .line 18
    #@12
    .line 19
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result p0

    #@16
    .line 23
    if-eqz p0, :cond_2

    .line 24
    #@18
    .line 25
    sget-object p0, Lax/bd/i4;->Z:Lax/bd/i4;

    .line 26
    #@1a
    .line 27
    return-object p0

    #@1b
    .line 28
    :cond_2
    return-object v0
.end method

.method public static e(C)Lax/bd/i4;
    .locals 1

    #@0
    .line 1
    const/16 v0, 0x2b

    .line 2
    #@2
    .line 3
    if-eq p0, v0, :cond_2

    .line 4
    #@4
    .line 5
    const/16 v0, 0x30

    .line 6
    #@6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    #@8
    .line 9
    const/16 v0, 0x31

    .line 10
    #@a
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    #@c
    .line 13
    sget-object p0, Lax/bd/i4;->X:Lax/bd/i4;

    .line 14
    #@e
    .line 15
    return-object p0

    #@f
    .line 16
    :cond_0
    sget-object p0, Lax/bd/i4;->n0:Lax/bd/i4;

    .line 17
    #@11
    .line 18
    return-object p0

    #@12
    .line 19
    :cond_1
    sget-object p0, Lax/bd/i4;->Z:Lax/bd/i4;

    .line 20
    #@14
    .line 21
    return-object p0

    #@15
    .line 22
    :cond_2
    sget-object p0, Lax/bd/i4;->Y:Lax/bd/i4;

    .line 23
    #@17
    .line 24
    return-object p0
.end method

.method public static h(Lax/bd/i4;)C
    .locals 1

    #@0
    .line 1
    if-eqz p0, :cond_3

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p0

    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    if-eq p0, v0, :cond_2

    .line 9
    #@9
    .line 10
    const/4 v0, 0x2

    #@a
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    #@c
    .line 13
    const/4 v0, 0x3

    #@d
    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_0
    const/16 p0, 0x31

    .line 18
    #@12
    .line 19
    return p0

    #@13
    .line 20
    :cond_1
    const/16 p0, 0x30

    .line 21
    #@15
    .line 22
    return p0

    #@16
    .line 23
    :cond_2
    const/16 p0, 0x2b

    .line 24
    #@18
    .line 25
    return p0

    #@19
    .line 26
    :cond_3
    :goto_0
    const/16 p0, 0x2d

    .line 27
    #@1b
    .line 28
    return p0
.end method

.method public static l(II)Z
    .locals 2

    #@0
    .line 1
    const/16 v0, -0x1e

    .line 2
    #@2
    .line 3
    const/16 v1, -0x14

    .line 4
    #@4
    .line 5
    if-ne p0, v1, :cond_0

    .line 6
    #@6
    .line 7
    if-eq p1, v0, :cond_3

    .line 8
    #@8
    .line 9
    const/16 p0, -0x14

    .line 10
    #@a
    .line 11
    :cond_0
    if-ne p0, v0, :cond_1

    .line 12
    #@c
    .line 13
    if-eq p1, v1, :cond_3

    .line 14
    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :cond_1
    move v0, p0

    #@10
    .line 17
    :goto_0
    if-ne v0, p1, :cond_2

    .line 18
    #@12
    .line 19
    goto :goto_1

    #@13
    .line 20
    :cond_2
    if-lt p0, p1, :cond_3

    .line 21
    #@15
    .line 22
    const/4 p0, 0x0

    #@16
    .line 23
    return p0

    #@17
    .line 24
    :cond_3
    :goto_1
    const/4 p0, 0x1

    #@18
    .line 25
    return p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    #@0
    .line 1
    instance-of v0, p1, Lax/bd/l4;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-nez v0, :cond_0

    .line 5
    #@5
    .line 6
    goto :goto_1

    #@6
    .line 7
    :cond_0
    check-cast p1, Lax/bd/l4;

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/bd/j4;->X:Lax/bd/j4;

    .line 10
    #@a
    .line 11
    iget-object v0, v0, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 12
    #@c
    .line 13
    array-length v2, v0

    #@d
    .line 14
    const/4 v3, 0x0

    #@e
    .line 15
    :goto_0
    if-ge v3, v2, :cond_2

    .line 16
    #@10
    .line 17
    aget-object v4, v0, v3

    .line 18
    #@12
    .line 19
    iget-object v5, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 20
    #@14
    .line 21
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v5

    #@18
    .line 25
    iget-object v6, p1, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v6, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v4

    #@1e
    .line 31
    if-eq v5, v4, :cond_1

    .line 32
    #@20
    .line 33
    goto :goto_1

    #@21
    .line 34
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_2
    iget v0, p0, Lax/bd/l4;->b:I

    .line 38
    #@26
    .line 39
    iget p1, p1, Lax/bd/l4;->b:I

    .line 40
    #@28
    .line 41
    if-ne v0, p1, :cond_3

    .line 42
    #@2a
    .line 43
    const/4 p1, 0x1

    #@2b
    .line 44
    return p1

    #@2c
    .line 45
    :cond_3
    :goto_1
    return v1
.end method

.method public final f()Ljava/lang/String;
    .locals 7

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    const-string v1, "G1"

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 11
    #@b
    .line 12
    array-length v2, v1

    #@c
    .line 13
    const/4 v3, 0x0

    #@d
    .line 14
    :goto_0
    if-ge v3, v2, :cond_3

    .line 15
    #@f
    .line 16
    aget-object v4, v1, v3

    .line 17
    #@11
    .line 18
    iget-object v5, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 19
    #@13
    .line 20
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v4

    #@17
    .line 24
    check-cast v4, Lax/bd/i4;

    .line 25
    #@19
    .line 26
    const/16 v5, 0x2d

    .line 27
    #@1b
    .line 28
    if-eqz v4, :cond_2

    .line 29
    #@1d
    .line 30
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v4

    #@21
    .line 34
    if-eqz v4, :cond_2

    .line 35
    #@23
    .line 36
    const/4 v6, 0x1

    #@24
    .line 37
    if-eq v4, v6, :cond_1

    .line 38
    #@26
    .line 39
    const/4 v6, 0x2

    #@27
    .line 40
    if-eq v4, v6, :cond_0

    .line 41
    #@29
    .line 42
    const/4 v6, 0x3

    #@2a
    .line 43
    if-eq v4, v6, :cond_1

    .line 44
    #@2c
    .line 45
    goto :goto_1

    #@2d
    .line 46
    :cond_0
    const/16 v5, 0x30

    .line 47
    #@2f
    .line 48
    goto :goto_1

    #@30
    .line 49
    :cond_1
    const/16 v5, 0x31

    .line 50
    #@32
    .line 51
    :cond_2
    :goto_1
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    #@35
    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 55
    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v0

    #@3c
    .line 61
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    const-string v1, "G1"

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 11
    #@b
    .line 12
    array-length v2, v1

    #@c
    .line 13
    const/4 v3, 0x0

    #@d
    .line 14
    :goto_0
    if-ge v3, v2, :cond_0

    .line 15
    #@f
    .line 16
    aget-object v4, v1, v3

    .line 17
    #@11
    .line 18
    iget-object v5, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 19
    #@13
    .line 20
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v4

    #@17
    .line 24
    check-cast v4, Lax/bd/i4;

    .line 25
    #@19
    .line 26
    invoke-static {v4}, Lax/bd/l4;->h(Lax/bd/i4;)C

    .line 27
    .line 28
    #@1c
    .line 29
    move-result v4

    #@1d
    .line 30
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    #@20
    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 34
    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v0

    #@27
    .line 40
    return-object v0
.end method

.method public final hashCode()I
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    iget v1, p0, Lax/bd/l4;->b:I

    .line 12
    #@c
    .line 13
    mul-int/lit8 v1, v1, 0x11

    .line 14
    #@e
    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v2

    #@12
    .line 19
    if-eqz v2, :cond_0

    .line 20
    #@14
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v2

    #@18
    .line 25
    check-cast v2, Lax/bd/i4;

    .line 26
    #@1a
    .line 27
    mul-int/lit8 v1, v1, 0x1f

    .line 28
    #@1c
    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v2

    #@20
    .line 33
    add-int/2addr v1, v2

    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_0
    return v1
.end method

.method public final i(Lax/bd/k4;)Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    check-cast p1, Lax/bd/i4;

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/bd/i4;->Z:Lax/bd/i4;

    .line 10
    #@a
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    #@c
    .line 13
    const/4 p1, 0x0

    #@d
    .line 14
    return p1

    #@e
    .line 15
    :cond_0
    const/4 p1, 0x1

    #@f
    .line 16
    return p1
.end method

.method public final j(Lax/bd/l4;)Lax/bd/l4;
    .locals 8

    #@0
    .line 1
    new-instance v0, Ljava/util/EnumMap;

    .line 2
    #@2
    .line 3
    const-class v1, Lax/bd/k4;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 11
    #@b
    .line 12
    array-length v2, v1

    #@c
    .line 13
    const/4 v3, 0x0

    #@d
    .line 14
    :goto_0
    if-ge v3, v2, :cond_7

    .line 15
    #@f
    .line 16
    aget-object v4, v1, v3

    .line 17
    #@11
    .line 18
    iget-object v5, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 19
    #@13
    .line 20
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v5

    #@17
    .line 24
    check-cast v5, Lax/bd/i4;

    .line 25
    #@19
    .line 26
    iget-object v6, p1, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 27
    #@1b
    .line 28
    invoke-virtual {v6, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v6

    #@1f
    .line 32
    check-cast v6, Lax/bd/i4;

    .line 33
    #@21
    .line 34
    if-nez v5, :cond_0

    .line 35
    #@23
    .line 36
    goto :goto_1

    #@24
    .line 37
    :cond_0
    if-eqz v6, :cond_5

    .line 38
    #@26
    .line 39
    sget-object v7, Lax/bd/i4;->X:Lax/bd/i4;

    .line 40
    #@28
    .line 41
    if-ne v5, v7, :cond_1

    .line 42
    #@2a
    .line 43
    goto :goto_1

    #@2b
    .line 44
    :cond_1
    if-eq v6, v7, :cond_5

    .line 45
    #@2d
    .line 46
    sget-object v7, Lax/bd/i4;->Y:Lax/bd/i4;

    .line 47
    #@2f
    .line 48
    if-ne v5, v7, :cond_2

    .line 49
    #@31
    .line 50
    :goto_1
    move-object v5, v6

    #@32
    .line 51
    goto :goto_3

    #@33
    .line 52
    :cond_2
    if-eq v6, v7, :cond_5

    .line 53
    #@35
    .line 54
    sget-object v7, Lax/bd/i4;->Z:Lax/bd/i4;

    .line 55
    #@37
    .line 56
    if-eq v5, v7, :cond_4

    .line 57
    #@39
    .line 58
    if-ne v6, v7, :cond_3

    .line 59
    #@3b
    .line 60
    goto :goto_2

    #@3c
    .line 61
    :cond_3
    sget-object v5, Lax/bd/i4;->n0:Lax/bd/i4;

    .line 62
    #@3e
    .line 63
    goto :goto_3

    #@3f
    .line 64
    :cond_4
    :goto_2
    move-object v5, v7

    #@40
    .line 65
    :cond_5
    :goto_3
    if-eqz v5, :cond_6

    .line 66
    #@42
    .line 67
    invoke-virtual {v0, v4, v5}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    #@45
    .line 70
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_7
    new-instance p1, Lax/bd/l4;

    .line 74
    #@4a
    .line 75
    const/16 v1, 0x64

    .line 76
    #@4c
    .line 77
    invoke-direct {p1, v0, v1}, Lax/bd/l4;-><init>(Ljava/util/EnumMap;I)V

    .line 78
    .line 79
    #@4f
    .line 80
    return-object p1
.end method

.method public final k(Lax/bd/l4;)Lax/bd/l4;
    .locals 7

    #@0
    .line 1
    new-instance v0, Ljava/util/EnumMap;

    .line 2
    #@2
    .line 3
    const-class v1, Lax/bd/k4;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 11
    #@b
    .line 12
    array-length v2, v1

    #@c
    .line 13
    const/4 v3, 0x0

    #@d
    .line 14
    :goto_0
    if-ge v3, v2, :cond_2

    .line 15
    #@f
    .line 16
    aget-object v4, v1, v3

    .line 17
    #@11
    .line 18
    iget-object v5, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 19
    #@13
    .line 20
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v5

    #@17
    .line 24
    check-cast v5, Lax/bd/i4;

    .line 25
    #@19
    .line 26
    sget-object v6, Lax/bd/i4;->X:Lax/bd/i4;

    .line 27
    #@1b
    .line 28
    if-ne v5, v6, :cond_0

    .line 29
    #@1d
    .line 30
    iget-object v5, p1, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v5

    #@23
    .line 36
    check-cast v5, Lax/bd/i4;

    .line 37
    #@25
    .line 38
    :cond_0
    if-eqz v5, :cond_1

    .line 39
    #@27
    .line 40
    invoke-virtual {v0, v4, v5}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    #@2a
    .line 43
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 44
    #@2c
    .line 45
    goto :goto_0

    #@2d
    .line 46
    :cond_2
    new-instance p1, Lax/bd/l4;

    .line 47
    #@2f
    .line 48
    iget v1, p0, Lax/bd/l4;->b:I

    .line 49
    #@31
    .line 50
    invoke-direct {p1, v0, v1}, Lax/bd/l4;-><init>(Ljava/util/EnumMap;I)V

    .line 51
    .line 52
    #@34
    .line 53
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    const-string v1, "source="

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    iget v1, p0, Lax/bd/l4;->b:I

    .line 9
    #@9
    .line 10
    invoke-static {v1}, Lax/bd/l4;->a(I)Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    #@10
    .line 17
    sget-object v1, Lax/bd/j4;->X:Lax/bd/j4;

    .line 18
    #@12
    .line 19
    iget-object v1, v1, Lax/bd/j4;->q:[Lax/bd/k4;

    .line 20
    #@14
    .line 21
    array-length v2, v1

    #@15
    .line 22
    const/4 v3, 0x0

    #@16
    .line 23
    :goto_0
    if-ge v3, v2, :cond_1

    .line 24
    #@18
    .line 25
    aget-object v4, v1, v3

    .line 26
    #@1a
    .line 27
    const-string v5, ","

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object v5, v4, Lax/bd/k4;->q:Ljava/lang/String;

    .line 33
    #@21
    .line 34
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    #@24
    .line 37
    const-string v5, "="

    .line 38
    #@26
    .line 39
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    #@29
    .line 42
    iget-object v5, p0, Lax/bd/l4;->a:Ljava/util/EnumMap;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v4

    #@2f
    .line 48
    check-cast v4, Lax/bd/i4;

    .line 49
    #@31
    .line 50
    if-nez v4, :cond_0

    .line 51
    #@33
    .line 52
    sget-object v4, Lax/bd/i4;->X:Lax/bd/i4;

    .line 53
    #@35
    .line 54
    :cond_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    #@38
    .line 57
    add-int/lit8 v3, v3, 0x1

    .line 58
    #@3a
    .line 59
    goto :goto_0

    #@3b
    .line 60
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v0

    #@3f
    .line 64
    return-object v0
.end method
