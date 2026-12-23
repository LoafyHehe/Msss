# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 11 methods • 0 annotations • max 11 registers

.class public final synthetic Lax/bd/q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final synthetic X:Lax/bd/q0;

.field public static final synthetic Y:Lax/bd/q0;

.field public static final synthetic Z:Lax/bd/q0;

.field public static final synthetic n0:Lax/bd/q0;

.field public static final synthetic o0:Lax/bd/q0;

.field public static final synthetic p0:Lax/bd/q0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/q0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/q0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/q0;->X:Lax/bd/q0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/q0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/q0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/q0;->Y:Lax/bd/q0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/q0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/q0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/q0;->Z:Lax/bd/q0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/q0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/q0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/q0;->n0:Lax/bd/q0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/q0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/q0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/q0;->o0:Lax/bd/q0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/q0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/q0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/q0;->p0:Lax/bd/q0;

    .line 48
    #@30
    .line 49
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 8
    iput-byte p1, p0, Lax/bd/q0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/measurement/AppMeasurementReceiver;)V
    .locals 0

    #@0
    .line 1
    const/4 p1, 0x6

    #@1
    .line 2
    iput-byte p1, p0, Lax/bd/q0;->q:B

    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method

.method public static b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    #@6
    .line 7
    if-eq p0, p1, :cond_0

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/rp/b;->a:Lax/tp/a;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, p0, p1}, Lax/sp/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    #@d
    .line 14
    :cond_0
    return-void
.end method

.method public static c(Landroid/os/Bundle;Landroid/os/Bundle;)Z
    .locals 6

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    #@3
    .line 4
    return v0

    #@4
    .line 5
    :cond_0
    const/4 v1, 0x0

    #@5
    .line 6
    const-string v2, "android.media.browse.extra.PAGE_SIZE"

    .line 7
    #@7
    .line 8
    const-string v3, "android.media.browse.extra.PAGE"

    .line 9
    #@9
    .line 10
    const/4 v4, -0x1

    #@a
    .line 11
    if-nez p0, :cond_2

    .line 12
    #@c
    .line 13
    invoke-virtual {p1, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result p0

    #@10
    .line 17
    if-ne p0, v4, :cond_1

    .line 18
    #@12
    .line 19
    invoke-virtual {p1, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 20
    .line 21
    #@15
    .line 22
    move-result p0

    #@16
    .line 23
    if-ne p0, v4, :cond_1

    .line 24
    #@18
    .line 25
    return v0

    #@19
    .line 26
    :cond_1
    return v1

    #@1a
    .line 27
    :cond_2
    if-nez p1, :cond_4

    .line 28
    #@1c
    .line 29
    invoke-virtual {p0, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result p1

    #@20
    .line 33
    if-ne p1, v4, :cond_3

    .line 34
    #@22
    .line 35
    invoke-virtual {p0, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 36
    .line 37
    #@25
    .line 38
    move-result p0

    #@26
    .line 39
    if-ne p0, v4, :cond_3

    .line 40
    #@28
    .line 41
    return v0

    #@29
    .line 42
    :cond_3
    return v1

    #@2a
    .line 43
    :cond_4
    invoke-virtual {p0, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v5

    #@2e
    .line 47
    invoke-virtual {p1, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v3

    #@32
    .line 51
    if-ne v5, v3, :cond_5

    .line 52
    #@34
    .line 53
    invoke-virtual {p0, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 54
    .line 55
    #@37
    .line 56
    move-result p0

    #@38
    .line 57
    invoke-virtual {p1, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result p1

    #@3c
    .line 61
    if-ne p0, p1, :cond_5

    .line 62
    #@3e
    .line 63
    return v0

    #@3f
    .line 64
    :cond_5
    return v1
.end method

.method public static d(Landroid/content/Context;Ljava/lang/String;)I
    .locals 9

    #@0
    .line 1
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v2

    #@c
    .line 13
    invoke-virtual {p0, p1, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v0

    #@10
    .line 17
    const/4 v3, -0x1

    #@11
    .line 18
    if-ne v0, v3, :cond_0

    .line 19
    #@13
    .line 20
    goto :goto_1

    #@14
    .line 21
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    #@16
    .line 23
    const/16 v4, 0x17

    .line 24
    #@18
    .line 25
    if-lt v0, v4, :cond_1

    .line 26
    #@1a
    .line 27
    invoke-static {p1}, Lax/m0/g;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p1

    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_1
    const/4 p1, 0x0

    #@20
    .line 33
    :goto_0
    const/4 v5, 0x0

    #@21
    .line 34
    if-nez p1, :cond_2

    .line 35
    #@23
    .line 36
    goto :goto_5

    #@24
    .line 37
    :cond_2
    if-nez v2, :cond_5

    .line 38
    #@26
    .line 39
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v2

    #@2a
    .line 43
    invoke-virtual {v2, v1}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v2

    #@2e
    .line 47
    if-eqz v2, :cond_4

    .line 48
    #@30
    .line 49
    array-length v6, v2

    #@31
    .line 50
    if-gtz v6, :cond_3

    .line 51
    #@33
    .line 52
    goto :goto_1

    #@34
    .line 53
    :cond_3
    aget-object v2, v2, v5

    .line 54
    #@36
    .line 55
    goto :goto_2

    #@37
    .line 56
    :cond_4
    :goto_1
    return v3

    #@38
    .line 57
    :cond_5
    :goto_2
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v3

    #@3c
    .line 61
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v6

    #@40
    .line 65
    const/4 v7, 0x1

    #@41
    .line 66
    const-class v8, Landroid/app/AppOpsManager;

    .line 67
    #@43
    .line 68
    if-ne v3, v1, :cond_8

    .line 69
    #@45
    .line 70
    invoke-static {v6, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    #@48
    .line 73
    move-result v3

    #@49
    .line 74
    if-eqz v3, :cond_8

    .line 75
    #@4b
    .line 76
    const/16 v3, 0x1d

    .line 77
    #@4d
    .line 78
    if-lt v0, v3, :cond_7

    .line 79
    #@4f
    .line 80
    invoke-static {p0}, Lax/m0/h;->c(Landroid/content/Context;)Landroid/app/AppOpsManager;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v0

    #@53
    .line 84
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 85
    .line 86
    #@56
    .line 87
    move-result v3

    #@57
    .line 88
    invoke-static {v0, p1, v3, v2}, Lax/m0/h;->a(Landroid/app/AppOpsManager;Ljava/lang/String;ILjava/lang/String;)I

    .line 89
    .line 90
    #@5a
    .line 91
    move-result v2

    #@5b
    .line 92
    if-eqz v2, :cond_6

    .line 93
    #@5d
    .line 94
    goto :goto_4

    #@5e
    .line 95
    :cond_6
    invoke-static {p0}, Lax/m0/h;->b(Landroid/content/Context;)Ljava/lang/String;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object p0

    #@62
    .line 99
    invoke-static {v0, p1, v1, p0}, Lax/m0/h;->a(Landroid/app/AppOpsManager;Ljava/lang/String;ILjava/lang/String;)I

    .line 100
    .line 101
    #@65
    .line 102
    move-result v2

    #@66
    .line 103
    goto :goto_4

    #@67
    .line 104
    :cond_7
    if-lt v0, v4, :cond_9

    .line 105
    #@69
    .line 106
    invoke-static {p0, v8}, Lax/m0/g;->a(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-object p0

    #@6d
    .line 110
    check-cast p0, Landroid/app/AppOpsManager;

    .line 111
    #@6f
    .line 112
    invoke-static {p0, p1, v2}, Lax/m0/g;->c(Landroid/app/AppOpsManager;Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    #@72
    .line 115
    move-result v7

    #@73
    .line 116
    goto :goto_3

    #@74
    .line 117
    :cond_8
    if-lt v0, v4, :cond_9

    .line 118
    #@76
    .line 119
    invoke-static {p0, v8}, Lax/m0/g;->a(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object p0

    #@7a
    .line 123
    check-cast p0, Landroid/app/AppOpsManager;

    .line 124
    #@7c
    .line 125
    invoke-static {p0, p1, v2}, Lax/m0/g;->c(Landroid/app/AppOpsManager;Ljava/lang/String;Ljava/lang/String;)I

    .line 126
    .line 127
    #@7f
    .line 128
    move-result v7

    #@80
    .line 129
    :cond_9
    :goto_3
    move v2, v7

    #@81
    .line 130
    :goto_4
    if-nez v2, :cond_a

    .line 131
    #@83
    .line 132
    :goto_5
    return v5

    #@84
    .line 133
    :cond_a
    const/4 p0, -0x2

    #@85
    .line 134
    return p0
.end method

.method public static e(FFFF)F
    .locals 0

    #@0
    .line 1
    sub-float/2addr p2, p0

    #@1
    .line 2
    sub-float/2addr p3, p1

    #@2
    .line 3
    float-to-double p0, p2

    #@3
    .line 4
    float-to-double p2, p3

    #@4
    .line 5
    invoke-static {p0, p1, p2, p3}, Ljava/lang/Math;->hypot(DD)D

    .line 6
    .line 7
    #@7
    .line 8
    move-result-wide p0

    #@8
    .line 9
    double-to-float p0, p0

    #@9
    .line 10
    return p0
.end method

.method public static final f([Ljava/lang/Enum;)Lax/qp/b;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/qp/b;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p0}, Lax/qp/b;-><init>([Ljava/lang/Enum;)V

    .line 7
    .line 8
    #@8
    .line 9
    return-object v0
.end method

.method public static final g(III)I
    .locals 1

    #@0
    .line 1
    if-lez p2, :cond_4

    .line 2
    #@2
    .line 3
    if-lt p0, p1, :cond_0

    .line 4
    #@4
    .line 5
    goto :goto_3

    #@5
    .line 6
    :cond_0
    rem-int v0, p1, p2

    .line 7
    #@7
    .line 8
    if-ltz v0, :cond_1

    .line 9
    #@9
    .line 10
    goto :goto_0

    #@a
    .line 11
    :cond_1
    add-int/2addr v0, p2

    #@b
    .line 12
    :goto_0
    rem-int/2addr p0, p2

    #@c
    .line 13
    if-ltz p0, :cond_2

    .line 14
    #@e
    .line 15
    goto :goto_1

    #@f
    .line 16
    :cond_2
    add-int/2addr p0, p2

    #@10
    .line 17
    :goto_1
    sub-int/2addr v0, p0

    #@11
    .line 18
    rem-int/2addr v0, p2

    #@12
    .line 19
    if-ltz v0, :cond_3

    .line 20
    #@14
    .line 21
    goto :goto_2

    #@15
    .line 22
    :cond_3
    add-int/2addr v0, p2

    #@16
    .line 23
    :goto_2
    sub-int/2addr p1, v0

    #@17
    .line 24
    return p1

    #@18
    .line 25
    :cond_4
    if-gez p2, :cond_9

    .line 26
    #@1a
    .line 27
    if-gt p0, p1, :cond_5

    .line 28
    #@1c
    .line 29
    :goto_3
    return p1

    #@1d
    .line 30
    :cond_5
    neg-int p2, p2

    #@1e
    .line 31
    rem-int/2addr p0, p2

    #@1f
    .line 32
    if-ltz p0, :cond_6

    .line 33
    #@21
    .line 34
    goto :goto_4

    #@22
    .line 35
    :cond_6
    add-int/2addr p0, p2

    #@23
    .line 36
    :goto_4
    rem-int v0, p1, p2

    .line 37
    #@25
    .line 38
    if-ltz v0, :cond_7

    .line 39
    #@27
    .line 40
    goto :goto_5

    #@28
    .line 41
    :cond_7
    add-int/2addr v0, p2

    #@29
    .line 42
    :goto_5
    sub-int/2addr p0, v0

    #@2a
    .line 43
    rem-int/2addr p0, p2

    #@2b
    .line 44
    if-ltz p0, :cond_8

    .line 45
    #@2d
    .line 46
    goto :goto_6

    #@2e
    .line 47
    :cond_8
    add-int/2addr p0, p2

    #@2f
    .line 48
    :goto_6
    add-int/2addr p0, p1

    #@30
    .line 49
    return p0

    #@31
    .line 50
    :cond_9
    const-string p0, "Step is zero."

    .line 51
    #@33
    .line 52
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    const/4 p0, 0x0

    #@37
    .line 56
    return p0
.end method

.method public static h(FFF)F
    .locals 1

    #@0
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    #@2
    .line 3
    sub-float/2addr v0, p2

    #@3
    .line 4
    mul-float v0, v0, p0

    .line 5
    #@5
    .line 6
    mul-float p2, p2, p1

    .line 7
    #@7
    .line 8
    add-float/2addr p2, v0

    #@8
    .line 9
    return p2
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/q0;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 7
    #@7
    .line 8
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-interface {v0}, Lax/xc/rb;->a()J

    .line 15
    .line 16
    #@10
    .line 17
    move-result-wide v0

    #@11
    .line 18
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v0

    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 24
    #@18
    .line 25
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    invoke-interface {v0}, Lax/xc/rb;->s0()J

    .line 32
    .line 33
    #@21
    .line 34
    move-result-wide v0

    #@22
    .line 35
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v0

    #@26
    .line 39
    return-object v0

    #@27
    .line 40
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 41
    #@29
    .line 42
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v0

    #@2f
    .line 48
    invoke-interface {v0}, Lax/xc/rb;->u()J

    .line 49
    .line 50
    #@32
    .line 51
    move-result-wide v0

    #@33
    .line 52
    long-to-int v1, v0

    #@34
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v0

    #@38
    .line 57
    return-object v0

    #@39
    .line 58
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 59
    #@3b
    .line 60
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v0

    #@41
    .line 66
    invoke-interface {v0}, Lax/xc/rb;->V()J

    .line 67
    .line 68
    #@44
    .line 69
    move-result-wide v0

    #@45
    .line 70
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    #@48
    .line 73
    move-result-object v0

    #@49
    .line 74
    return-object v0

    #@4a
    .line 75
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 76
    #@4c
    .line 77
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object v0

    #@52
    .line 83
    invoke-interface {v0}, Lax/xc/rb;->Y()J

    .line 84
    .line 85
    #@55
    .line 86
    move-result-wide v0

    #@56
    .line 87
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v0

    #@5a
    .line 91
    return-object v0

    #@5b
    .line 92
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 93
    #@5d
    .line 94
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 95
    #@5f
    .line 96
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v0

    #@63
    .line 100
    invoke-interface {v0}, Lax/xc/rb;->M()J

    .line 101
    .line 102
    #@66
    .line 103
    move-result-wide v0

    #@67
    .line 104
    long-to-int v1, v0

    #@68
    .line 105
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v0

    #@6c
    .line 109
    return-object v0

    #@6d
    .line 110
    nop

    #@6e
    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
