# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 64 methods • 0 annotations • max 24 registers

.class public final Lax/bd/j9;
.super Lax/bd/g4;
.source "SourceFile"


# static fields
.field public static final r0:[Ljava/lang/String;

.field public static final s0:[Ljava/lang/String;


# instance fields
.field public Y:Ljava/security/SecureRandom;

.field public final Z:Ljava/util/concurrent/atomic/AtomicLong;

.field public n0:I

.field public o0:Lax/y4/a$a;

.field public p0:Ljava/lang/Boolean;

.field public q0:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    const-string v0, "google_"

    .line 2
    #@2
    .line 3
    const-string v1, "ga_"

    .line 4
    #@4
    .line 5
    const-string v2, "firebase_"

    .line 6
    #@6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    sput-object v0, Lax/bd/j9;->r0:[Ljava/lang/String;

    .line 12
    #@c
    .line 13
    const-string v0, "_err"

    .line 14
    #@e
    .line 15
    filled-new-array {v0}, [Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    sput-object v0, Lax/bd/j9;->s0:[Ljava/lang/String;

    .line 20
    #@14
    .line 21
    return-void
.end method

.method public constructor <init>(Lax/bd/d3;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/g4;-><init>(Lax/bd/d3;)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 p1, 0x0

    #@4
    .line 5
    iput-object p1, p0, Lax/bd/j9;->q0:Ljava/lang/Integer;

    .line 6
    #@6
    .line 7
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    #@8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    #@a
    .line 11
    invoke-direct {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 12
    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/j9;->Z:Ljava/util/concurrent/atomic/AtomicLong;

    .line 15
    #@f
    .line 16
    return-void
.end method

.method public static A([B)J
    .locals 8

    #@0
    .line 1
    invoke-static {p0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    array-length v0, p0

    #@4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    #@6
    .line 7
    if-lez v0, :cond_1

    .line 8
    #@8
    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 10
    #@a
    .line 11
    const/4 v3, 0x0

    #@b
    .line 12
    :goto_0
    if-ltz v0, :cond_0

    .line 13
    #@d
    .line 14
    array-length v4, p0

    #@e
    .line 15
    add-int/lit8 v4, v4, -0x8

    .line 16
    #@10
    .line 17
    if-lt v0, v4, :cond_0

    .line 18
    #@12
    .line 19
    aget-byte v4, p0, v0

    .line 20
    #@14
    .line 21
    int-to-long v4, v4

    #@15
    .line 22
    const-wide/16 v6, 0xff

    .line 23
    #@17
    .line 24
    and-long/2addr v4, v6

    #@18
    .line 25
    shl-long/2addr v4, v3

    #@19
    .line 26
    add-long/2addr v1, v4

    #@1a
    .line 27
    add-int/lit8 v3, v3, 0x8

    .line 28
    #@1c
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :cond_0
    return-wide v1

    #@20
    .line 33
    :cond_1
    invoke-static {}, Lax/bg/u;->k()V

    .line 34
    .line 35
    #@23
    .line 36
    return-wide v1
.end method

.method public static B(Landroid/content/Context;)Z
    .locals 2

    #@0
    .line 1
    invoke-static {p0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    #@5
    .line 6
    const/16 v1, 0x18

    .line 7
    #@7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    #@9
    .line 10
    const-string v0, "com.google.android.gms.measurement.AppMeasurementJobService"

    .line 11
    #@b
    .line 12
    invoke-static {p0, v0}, Lax/bd/j9;->C(Landroid/content/Context;Ljava/lang/String;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result p0

    #@f
    .line 16
    return p0

    #@10
    .line 17
    :cond_0
    const-string v0, "com.google.android.gms.measurement.AppMeasurementService"

    .line 18
    #@12
    .line 19
    invoke-static {p0, v0}, Lax/bd/j9;->C(Landroid/content/Context;Ljava/lang/String;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result p0

    #@16
    .line 23
    return p0
.end method

.method public static C(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 3
    .line 4
    #@4
    .line 5
    move-result-object v1

    #@5
    .line 6
    if-nez v1, :cond_0

    .line 7
    #@7
    .line 8
    goto :goto_0

    #@8
    .line 9
    :cond_0
    new-instance v2, Landroid/content/ComponentName;

    .line 10
    #@a
    .line 11
    invoke-direct {v2, p0, p1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-virtual {v1, v2, v0}, Landroid/content/pm/PackageManager;->getServiceInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ServiceInfo;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p0

    #@11
    .line 18
    if-eqz p0, :cond_1

    .line 19
    #@13
    .line 20
    iget-boolean p0, p0, Landroid/content/pm/ServiceInfo;->enabled:Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    #@15
    .line 22
    if-eqz p0, :cond_1

    .line 23
    #@17
    .line 24
    const/4 p0, 0x1

    #@18
    .line 25
    return p0

    #@19
    .line 26
    :catch_0
    :cond_1
    :goto_0
    return v0
.end method

.method public static E()I
    .locals 2

    #@0
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    #@2
    .line 3
    const/16 v1, 0x1e

    .line 4
    #@4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    invoke-static {v1}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    const/4 v1, 0x3

    #@b
    .line 12
    if-le v0, v1, :cond_0

    .line 13
    #@d
    .line 14
    const v0, 0xf4240

    .line 15
    .line 16
    #@10
    .line 17
    invoke-static {v0}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v0

    #@14
    .line 21
    return v0

    #@15
    .line 22
    :cond_0
    const/4 v0, 0x0

    #@16
    .line 23
    return v0
.end method

.method public static G(Ljava/lang/String;)Z
    .locals 2

    #@0
    .line 1
    sget-object v0, Lax/bd/a1;->s0:Lax/bd/z0;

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
    move-result-object v0

    #@7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    #@9
    .line 10
    const-string v1, "*"

    .line 11
    #@b
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    if-nez v1, :cond_1

    .line 17
    #@11
    .line 18
    const-string v1, ","

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v0

    #@1b
    .line 28
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result p0

    #@1f
    .line 32
    if-eqz p0, :cond_0

    .line 33
    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_0
    const/4 p0, 0x0

    #@23
    .line 36
    return p0

    #@24
    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x1

    #@25
    .line 38
    return p0
.end method

.method public static I(Ljava/lang/String;)Z
    .locals 1

    #@0
    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-nez v0, :cond_0

    .line 6
    #@6
    .line 7
    const-string v0, "_"

    .line 8
    #@8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result p0

    #@c
    .line 13
    if-eqz p0, :cond_0

    .line 14
    #@e
    .line 15
    const/4 p0, 0x1

    #@f
    .line 16
    return p0

    #@10
    .line 17
    :cond_0
    const/4 p0, 0x0

    #@11
    .line 18
    return p0
.end method

.method public static J(Ljava/lang/String;[Ljava/lang/String;)Z
    .locals 3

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
    const/4 v1, 0x0

    #@5
    .line 6
    :goto_0
    array-length v2, p1

    #@6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    #@8
    .line 9
    aget-object v2, p1, v1

    .line 10
    #@a
    .line 11
    invoke-static {p0, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v2

    #@e
    .line 15
    if-eqz v2, :cond_0

    .line 16
    #@10
    .line 17
    const/4 p0, 0x1

    #@11
    .line 18
    return p0

    #@12
    .line 19
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_1
    return v0
.end method

.method public static O(Landroid/os/Parcelable;)[B
    .locals 2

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
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    const/4 v1, 0x0

    #@9
    .line 10
    :try_start_0
    invoke-interface {p0, v0, v1}, Landroid/os/Parcelable;->writeToParcel(Landroid/os/Parcel;I)V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Landroid/os/Parcel;->marshall()[B

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@10
    .line 17
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 18
    .line 19
    #@13
    .line 20
    return-object p0

    #@14
    .line 21
    :catchall_0
    move-exception p0

    #@15
    .line 22
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 23
    .line 24
    #@18
    .line 25
    throw p0
.end method

.method public static Z(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 6

    #@0
    .line 1
    if-nez p0, :cond_0

    .line 2
    #@2
    .line 3
    new-instance p0, Ljava/util/ArrayList;

    .line 4
    #@4
    .line 5
    const/4 v0, 0x0

    #@5
    .line 6
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    .line 8
    #@8
    .line 9
    return-object p0

    #@9
    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    #@b
    .line 12
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p0

    #@16
    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v1

    #@1a
    .line 27
    if-eqz v1, :cond_5

    .line 28
    #@1c
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    check-cast v1, Lax/bd/h;

    .line 34
    #@22
    .line 35
    new-instance v2, Landroid/os/Bundle;

    .line 36
    #@24
    .line 37
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v3, v1, Lax/bd/h;->q:Ljava/lang/String;

    .line 41
    #@29
    .line 42
    const-string v4, "app_id"

    .line 43
    #@2b
    .line 44
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    #@2e
    .line 47
    iget-object v3, v1, Lax/bd/h;->X:Ljava/lang/String;

    .line 48
    #@30
    .line 49
    const-string v4, "origin"

    .line 50
    #@32
    .line 51
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    #@35
    .line 54
    iget-wide v3, v1, Lax/bd/h;->Z:J

    .line 55
    #@37
    .line 56
    const-string v5, "creation_timestamp"

    .line 57
    #@39
    .line 58
    invoke-virtual {v2, v5, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 59
    .line 60
    #@3c
    .line 61
    iget-object v3, v1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 62
    #@3e
    .line 63
    iget-object v3, v3, Lax/bd/f9;->X:Ljava/lang/String;

    .line 64
    #@40
    .line 65
    const-string v4, "name"

    .line 66
    #@42
    .line 67
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    iget-object v3, v1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 71
    #@47
    .line 72
    invoke-virtual {v3}, Lax/bd/f9;->k()Ljava/lang/Object;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v3

    #@4b
    .line 76
    invoke-static {v3}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-static {v2, v3}, Lax/bd/k0;->j(Landroid/os/Bundle;Ljava/lang/Object;)V

    .line 80
    .line 81
    #@51
    .line 82
    iget-boolean v3, v1, Lax/bd/h;->n0:Z

    .line 83
    #@53
    .line 84
    const-string v4, "active"

    .line 85
    #@55
    .line 86
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 87
    .line 88
    #@58
    .line 89
    iget-object v3, v1, Lax/bd/h;->o0:Ljava/lang/String;

    .line 90
    #@5a
    .line 91
    if-eqz v3, :cond_1

    .line 92
    #@5c
    .line 93
    const-string v4, "trigger_event_name"

    .line 94
    #@5e
    .line 95
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    #@61
    .line 98
    :cond_1
    iget-object v3, v1, Lax/bd/h;->p0:Lax/bd/h0;

    .line 99
    #@63
    .line 100
    if-eqz v3, :cond_2

    .line 101
    #@65
    .line 102
    const-string v4, "timed_out_event_name"

    .line 103
    #@67
    .line 104
    iget-object v5, v3, Lax/bd/h0;->q:Ljava/lang/String;

    .line 105
    #@69
    .line 106
    invoke-virtual {v2, v4, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    #@6c
    .line 109
    iget-object v3, v3, Lax/bd/h0;->X:Lax/bd/f0;

    .line 110
    #@6e
    .line 111
    if-eqz v3, :cond_2

    .line 112
    #@70
    .line 113
    const-string v4, "timed_out_event_params"

    .line 114
    #@72
    .line 115
    invoke-virtual {v3}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v3

    #@76
    .line 119
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 120
    .line 121
    #@79
    .line 122
    :cond_2
    iget-wide v3, v1, Lax/bd/h;->q0:J

    .line 123
    #@7b
    .line 124
    const-string v5, "trigger_timeout"

    .line 125
    #@7d
    .line 126
    invoke-virtual {v2, v5, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 127
    .line 128
    #@80
    .line 129
    iget-object v3, v1, Lax/bd/h;->r0:Lax/bd/h0;

    .line 130
    #@82
    .line 131
    if-eqz v3, :cond_3

    .line 132
    #@84
    .line 133
    const-string v4, "triggered_event_name"

    .line 134
    #@86
    .line 135
    iget-object v5, v3, Lax/bd/h0;->q:Ljava/lang/String;

    .line 136
    #@88
    .line 137
    invoke-virtual {v2, v4, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    #@8b
    .line 140
    iget-object v3, v3, Lax/bd/h0;->X:Lax/bd/f0;

    .line 141
    #@8d
    .line 142
    if-eqz v3, :cond_3

    .line 143
    #@8f
    .line 144
    const-string v4, "triggered_event_params"

    .line 145
    #@91
    .line 146
    invoke-virtual {v3}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 147
    .line 148
    #@94
    .line 149
    move-result-object v3

    #@95
    .line 150
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 151
    .line 152
    #@98
    .line 153
    :cond_3
    iget-object v3, v1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 154
    #@9a
    .line 155
    iget-wide v3, v3, Lax/bd/f9;->Y:J

    .line 156
    #@9c
    .line 157
    const-string v5, "triggered_timestamp"

    .line 158
    #@9e
    .line 159
    invoke-virtual {v2, v5, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 160
    .line 161
    #@a1
    .line 162
    iget-wide v3, v1, Lax/bd/h;->s0:J

    .line 163
    #@a3
    .line 164
    const-string v5, "time_to_live"

    .line 165
    #@a5
    .line 166
    invoke-virtual {v2, v5, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 167
    .line 168
    #@a8
    .line 169
    iget-object v1, v1, Lax/bd/h;->t0:Lax/bd/h0;

    .line 170
    #@aa
    .line 171
    if-eqz v1, :cond_4

    .line 172
    #@ac
    .line 173
    const-string v3, "expired_event_name"

    .line 174
    #@ae
    .line 175
    iget-object v4, v1, Lax/bd/h0;->q:Ljava/lang/String;

    .line 176
    #@b0
    .line 177
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    #@b3
    .line 180
    iget-object v1, v1, Lax/bd/h0;->X:Lax/bd/f0;

    .line 181
    #@b5
    .line 182
    if-eqz v1, :cond_4

    .line 183
    #@b7
    .line 184
    const-string v3, "expired_event_params"

    .line 185
    #@b9
    .line 186
    invoke-virtual {v1}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 187
    .line 188
    #@bc
    .line 189
    move-result-object v1

    #@bd
    .line 190
    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 191
    .line 192
    #@c0
    .line 193
    :cond_4
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    #@c3
    .line 196
    goto/16 :goto_0

    .line 197
    #@c5
    .line 198
    :cond_5
    return-object v0
.end method

.method public static a0(Landroid/content/Context;)Z
    .locals 4

    #@0
    .line 1
    invoke-static {p0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    if-nez v1, :cond_0

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    new-instance v2, Landroid/content/ComponentName;

    .line 13
    #@d
    .line 14
    const-string v3, "com.google.android.gms.measurement.AppMeasurementReceiver"

    .line 15
    #@f
    .line 16
    invoke-direct {v2, p0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v2, v0}, Landroid/content/pm/PackageManager;->getReceiverInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p0

    #@16
    .line 23
    if-eqz p0, :cond_1

    .line 24
    #@18
    .line 25
    iget-boolean p0, p0, Landroid/content/pm/ActivityInfo;->enabled:Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    #@1a
    .line 27
    if-eqz p0, :cond_1

    .line 28
    #@1c
    .line 29
    const/4 p0, 0x1

    #@1d
    .line 30
    return p0

    #@1e
    .line 31
    :catch_0
    :cond_1
    :goto_0
    return v0
.end method

.method public static b0(Lax/bd/j6;Landroid/os/Bundle;Z)V
    .locals 4

    #@0
    .line 1
    const-string v0, "_si"

    .line 2
    #@2
    .line 3
    const-string v1, "_sn"

    .line 4
    #@4
    .line 5
    const-string v2, "_sc"

    .line 6
    #@6
    .line 7
    if-eqz p1, :cond_4

    .line 8
    #@8
    .line 9
    if-eqz p0, :cond_4

    .line 10
    #@a
    .line 11
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v3

    #@e
    .line 15
    if-eqz v3, :cond_1

    .line 16
    #@10
    .line 17
    if-eqz p2, :cond_0

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    const/4 p2, 0x0

    #@14
    .line 21
    goto :goto_3

    #@15
    .line 22
    :cond_1
    :goto_0
    iget-object p2, p0, Lax/bd/j6;->a:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    if-eqz p2, :cond_2

    .line 25
    #@19
    .line 26
    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    #@1c
    .line 29
    goto :goto_1

    #@1d
    .line 30
    :cond_2
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    :goto_1
    iget-object p2, p0, Lax/bd/j6;->b:Ljava/lang/String;

    .line 34
    #@22
    .line 35
    if-eqz p2, :cond_3

    .line 36
    #@24
    .line 37
    invoke-virtual {p1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    goto :goto_2

    #@28
    .line 41
    :cond_3
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 42
    .line 43
    #@2b
    .line 44
    :goto_2
    iget-wide v1, p0, Lax/bd/j6;->c:J

    .line 45
    #@2d
    .line 46
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 47
    .line 48
    #@30
    .line 49
    return-void

    #@31
    .line 50
    :cond_4
    :goto_3
    if-eqz p1, :cond_5

    .line 51
    #@33
    .line 52
    if-nez p0, :cond_5

    .line 53
    #@35
    .line 54
    if-eqz p2, :cond_5

    .line 55
    #@37
    .line 56
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 57
    .line 58
    #@3a
    .line 59
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 63
    .line 64
    #@40
    .line 65
    :cond_5
    return-void
.end method

.method public static final d0(ILandroid/os/Bundle;)Z
    .locals 6

    #@0
    .line 1
    const-string v0, "_err"

    .line 2
    #@2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v1

    #@6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    #@8
    .line 9
    cmp-long v5, v1, v3

    .line 10
    #@a
    .line 11
    if-nez v5, :cond_0

    .line 12
    #@c
    .line 13
    int-to-long v1, p0

    #@d
    .line 14
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 15
    .line 16
    #@10
    .line 17
    const/4 p0, 0x1

    #@11
    .line 18
    return p0

    #@12
    .line 19
    :cond_0
    const/4 p0, 0x0

    #@13
    .line 20
    return p0
.end method

.method public static i0(Ljava/lang/String;)Z
    .locals 3

    #@0
    .line 1
    invoke-static {p0}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    const/16 v2, 0x5f

    .line 10
    #@a
    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    #@c
    .line 13
    const-string v1, "_ep"

    .line 14
    #@e
    .line 15
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result p0

    #@12
    .line 19
    if-eqz p0, :cond_0

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    return v0

    #@16
    .line 23
    :cond_1
    :goto_0
    const/4 p0, 0x1

    #@17
    .line 24
    return p0
.end method

.method public static n(Ljava/lang/String;IZ)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    if-nez p0, :cond_0

    .line 2
    #@2
    .line 3
    goto :goto_0

    #@3
    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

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
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->codePointCount(II)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    if-le v0, p1, :cond_2

    .line 14
    #@e
    .line 15
    if-eqz p2, :cond_1

    .line 16
    #@10
    .line 17
    invoke-virtual {p0, v1, p1}, Ljava/lang/String;->offsetByCodePoints(II)I

    .line 18
    .line 19
    #@13
    .line 20
    move-result p1

    #@14
    .line 21
    invoke-virtual {p0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object p0

    #@18
    .line 25
    const-string p1, "..."

    .line 26
    #@1a
    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p0

    #@1e
    .line 31
    return-object p0

    #@1f
    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x0

    #@20
    .line 33
    :cond_2
    return-object p0
.end method

.method public static s0(Ljava/lang/Object;)Z
    .locals 1

    #@0
    .line 1
    instance-of v0, p0, [Landroid/os/Parcelable;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_1

    .line 4
    #@4
    .line 5
    instance-of v0, p0, Ljava/util/ArrayList;

    .line 6
    #@6
    .line 7
    if-nez v0, :cond_1

    .line 8
    #@8
    .line 9
    instance-of p0, p0, Landroid/os/Bundle;

    .line 10
    #@a
    .line 11
    if-eqz p0, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :cond_0
    const/4 p0, 0x0

    #@e
    .line 15
    return p0

    #@f
    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    #@10
    .line 17
    return p0
.end method

.method public static y(Lax/bd/i9;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-static {p2, v0}, Lax/bd/j9;->d0(ILandroid/os/Bundle;)Z

    .line 7
    .line 8
    #@8
    .line 9
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    if-nez v1, :cond_0

    .line 14
    #@e
    .line 15
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v1

    #@12
    .line 19
    if-nez v1, :cond_0

    .line 20
    #@14
    .line 21
    invoke-virtual {v0, p3, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    :cond_0
    const/4 p3, 0x6

    #@18
    .line 25
    if-eq p2, p3, :cond_1

    .line 26
    #@1a
    .line 27
    const/4 p3, 0x7

    #@1b
    .line 28
    if-eq p2, p3, :cond_1

    .line 29
    #@1d
    .line 30
    const/4 p3, 0x2

    #@1e
    .line 31
    if-ne p2, p3, :cond_2

    .line 32
    #@20
    .line 33
    :cond_1
    int-to-long p2, p5

    #@21
    .line 34
    const-string p4, "_el"

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, p4, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 37
    .line 38
    #@26
    .line 39
    :cond_2
    const-string p2, "_err"

    .line 40
    #@28
    .line 41
    invoke-interface {p0, p1, p2, v0}, Lax/bd/i9;->k(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 42
    .line 43
    #@2b
    .line 44
    return-void
.end method

.method public static z()Ljava/security/MessageDigest;
    .locals 2

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :goto_0
    const/4 v1, 0x2

    #@2
    .line 3
    if-ge v0, v1, :cond_1

    .line 4
    #@4
    .line 5
    :try_start_0
    const-string v1, "MD5"

    .line 6
    #@6
    .line 7
    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    #@a
    .line 11
    if-nez v1, :cond_0

    .line 12
    #@c
    .line 13
    goto :goto_1

    #@d
    .line 14
    :cond_0
    return-object v1

    #@e
    .line 15
    :catch_0
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 16
    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :cond_1
    const/4 v0, 0x0

    #@12
    .line 19
    return-object v0
.end method


# virtual methods
.method public final D()Lax/y4/a;
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j9;->o0:Lax/y4/a$a;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_9

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    #@d
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    #@f
    .line 16
    const-string v2, "AdServicesInfo.version="

    .line 17
    #@11
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    #@16
    .line 23
    sget-object v3, Lax/w4/b;->a:Lax/w4/b;

    .line 24
    #@18
    .line 25
    const/4 v4, 0x0

    #@19
    .line 26
    const/16 v5, 0x21

    .line 27
    #@1b
    .line 28
    if-lt v2, v5, :cond_0

    .line 29
    #@1d
    .line 30
    invoke-virtual {v3}, Lax/w4/b;->a()I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v6

    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :cond_0
    const/4 v6, 0x0

    #@23
    .line 36
    :goto_0
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v1

    #@2a
    .line 43
    const-string v6, "MeasurementManager"

    .line 44
    #@2c
    .line 45
    invoke-static {v6, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    #@2f
    .line 48
    if-lt v2, v5, :cond_1

    .line 49
    #@31
    .line 50
    invoke-virtual {v3}, Lax/w4/b;->a()I

    .line 51
    .line 52
    #@34
    .line 53
    move-result v1

    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :cond_1
    const/4 v1, 0x0

    #@37
    .line 56
    :goto_1
    const/4 v3, 0x5

    #@38
    .line 57
    const/4 v5, 0x0

    #@39
    .line 58
    if-lt v1, v3, :cond_2

    .line 59
    #@3b
    .line 60
    new-instance v1, Lax/z4/d;

    .line 61
    #@3d
    .line 62
    invoke-direct {v1, v0}, Lax/z4/d;-><init>(Landroid/content/Context;)V

    .line 63
    .line 64
    #@40
    .line 65
    goto :goto_5

    #@41
    .line 66
    :cond_2
    sget-object v1, Lax/w4/a;->a:Lax/w4/a;

    .line 67
    #@43
    .line 68
    const/16 v3, 0x20

    .line 69
    #@45
    .line 70
    const/16 v7, 0x1f

    .line 71
    #@47
    .line 72
    if-eq v2, v7, :cond_4

    .line 73
    #@49
    .line 74
    if-ne v2, v3, :cond_3

    .line 75
    #@4b
    .line 76
    goto :goto_2

    #@4c
    .line 77
    :cond_3
    const/4 v2, 0x0

    #@4d
    .line 78
    goto :goto_3

    #@4e
    .line 79
    :cond_4
    :goto_2
    invoke-virtual {v1}, Lax/w4/a;->a()I

    .line 80
    .line 81
    #@51
    .line 82
    move-result v2

    #@52
    .line 83
    :goto_3
    const/16 v8, 0x9

    .line 84
    #@54
    .line 85
    if-lt v2, v8, :cond_7

    .line 86
    #@56
    .line 87
    new-instance v2, Lax/z4/b;

    .line 88
    #@58
    .line 89
    invoke-direct {v2, v0}, Lax/z4/b;-><init>(Landroid/content/Context;)V

    .line 90
    .line 91
    #@5b
    .line 92
    :try_start_0
    invoke-virtual {v2, v0}, Lax/z4/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    #@5f
    .line 96
    goto :goto_4

    #@60
    .line 97
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    #@62
    .line 99
    const-string v2, "Unable to find adservices code, check manifest for uses-library tag, versionS="

    .line 100
    #@64
    .line 101
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    #@67
    .line 104
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 105
    #@69
    .line 106
    if-eq v2, v7, :cond_5

    .line 107
    #@6b
    .line 108
    if-ne v2, v3, :cond_6

    .line 109
    #@6d
    .line 110
    :cond_5
    invoke-virtual {v1}, Lax/w4/a;->a()I

    .line 111
    .line 112
    #@70
    .line 113
    move-result v4

    #@71
    .line 114
    :cond_6
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    #@74
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v0

    #@78
    .line 121
    invoke-static {v6, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    #@7b
    .line 124
    move-object v0, v5

    #@7c
    .line 125
    :goto_4
    move-object v1, v0

    #@7d
    .line 126
    check-cast v1, Lax/ge/f;

    .line 127
    #@7f
    .line 128
    goto :goto_5

    #@80
    .line 129
    :cond_7
    move-object v1, v5

    #@81
    .line 130
    :goto_5
    if-eqz v1, :cond_8

    .line 131
    #@83
    .line 132
    new-instance v5, Lax/y4/a$a;

    .line 133
    #@85
    .line 134
    invoke-direct {v5, v1}, Lax/y4/a$a;-><init>(Lax/ge/f;)V

    .line 135
    .line 136
    #@88
    .line 137
    :cond_8
    iput-object v5, p0, Lax/bd/j9;->o0:Lax/y4/a$a;

    .line 138
    #@8a
    .line 139
    return-object v5

    #@8b
    .line 140
    :cond_9
    return-object v0
.end method

.method public final F()J
    .locals 12

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Lax/bd/d3;->q()Lax/bd/l1;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 13
    #@d
    .line 14
    invoke-virtual {v1}, Lax/bd/l1;->o()Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    invoke-static {v1}, Lax/bd/j9;->G(Ljava/lang/String;)Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v1

    #@15
    .line 22
    const-wide/16 v2, 0x0

    .line 23
    #@17
    .line 24
    if-nez v1, :cond_0

    .line 25
    #@19
    .line 26
    return-wide v2

    #@1a
    .line 27
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    #@1c
    .line 29
    const/4 v4, 0x0

    #@1d
    .line 30
    const/16 v5, 0x1e

    .line 31
    #@1f
    .line 32
    if-ge v1, v5, :cond_1

    .line 33
    #@21
    .line 34
    const-wide/16 v5, 0x4

    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_1
    invoke-static {v5}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 38
    .line 39
    #@27
    .line 40
    move-result v1

    #@28
    .line 41
    const/4 v5, 0x4

    #@29
    .line 42
    if-ge v1, v5, :cond_2

    .line 43
    #@2b
    .line 44
    const-wide/16 v5, 0x8

    .line 45
    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_2
    invoke-static {}, Lax/bd/j9;->E()I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v1

    #@32
    .line 51
    sget-object v5, Lax/bd/a1;->m0:Lax/bd/z0;

    .line 52
    #@34
    .line 53
    invoke-virtual {v5, v4}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v5

    #@38
    .line 57
    check-cast v5, Ljava/lang/Integer;

    .line 58
    #@3a
    .line 59
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v5

    #@3e
    .line 63
    if-ge v1, v5, :cond_3

    .line 64
    #@40
    .line 65
    const-wide/16 v5, 0x10

    .line 66
    #@42
    .line 67
    goto :goto_0

    #@43
    .line 68
    :cond_3
    move-wide v5, v2

    #@44
    .line 69
    :goto_0
    const-string v1, "android.permission.ACCESS_ADSERVICES_ATTRIBUTION"

    .line 70
    #@46
    .line 71
    invoke-virtual {p0, v1}, Lax/bd/j9;->H(Ljava/lang/String;)Z

    .line 72
    .line 73
    #@49
    .line 74
    move-result v1

    #@4a
    .line 75
    if-nez v1, :cond_4

    .line 76
    #@4c
    .line 77
    const-wide/16 v7, 0x2

    .line 78
    #@4e
    .line 79
    or-long/2addr v5, v7

    #@4f
    .line 80
    :cond_4
    cmp-long v1, v5, v2

    .line 81
    #@51
    .line 82
    if-nez v1, :cond_8

    .line 83
    #@53
    .line 84
    iget-object v1, p0, Lax/bd/j9;->p0:Ljava/lang/Boolean;

    .line 85
    #@55
    .line 86
    if-nez v1, :cond_7

    .line 87
    #@57
    .line 88
    invoke-virtual {p0}, Lax/bd/j9;->D()Lax/y4/a;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v1

    #@5b
    .line 92
    const/4 v7, 0x0

    #@5c
    .line 93
    if-nez v1, :cond_5

    .line 94
    #@5e
    .line 95
    goto :goto_5

    #@5f
    .line 96
    :cond_5
    invoke-virtual {v1}, Lax/y4/a;->a()Lax/rf/e;

    .line 97
    .line 98
    #@62
    .line 99
    move-result-object v1

    #@63
    .line 100
    :try_start_0
    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 101
    #@65
    .line 102
    const-wide/16 v9, 0x2710

    .line 103
    #@67
    .line 104
    invoke-interface {v1, v9, v10, v8}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v1

    #@6b
    .line 108
    check-cast v1, Ljava/lang/Integer;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_4

    .line 109
    #@6d
    .line 110
    if-eqz v1, :cond_6

    .line 111
    #@6f
    .line 112
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    #@72
    .line 115
    move-result v4

    #@73
    .line 116
    const/4 v8, 0x1

    #@74
    .line 117
    if-ne v4, v8, :cond_6

    .line 118
    #@76
    .line 119
    const/4 v7, 0x1

    #@77
    .line 120
    goto :goto_1

    #@78
    .line 121
    :catch_0
    move-exception v4

    #@79
    .line 122
    goto :goto_3

    #@7a
    .line 123
    :catch_1
    move-exception v4

    #@7b
    .line 124
    goto :goto_3

    #@7c
    .line 125
    :catch_2
    move-exception v4

    #@7d
    .line 126
    goto :goto_3

    #@7e
    .line 127
    :catch_3
    move-exception v4

    #@7f
    .line 128
    goto :goto_3

    #@80
    .line 129
    :cond_6
    :goto_1
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v4

    #@84
    .line 133
    iput-object v4, p0, Lax/bd/j9;->p0:Ljava/lang/Boolean;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_0

    .line 134
    #@86
    .line 135
    goto :goto_4

    #@87
    .line 136
    :catch_4
    move-exception v1

    #@88
    .line 137
    goto :goto_2

    #@89
    .line 138
    :catch_5
    move-exception v1

    #@8a
    .line 139
    goto :goto_2

    #@8b
    .line 140
    :catch_6
    move-exception v1

    #@8c
    .line 141
    goto :goto_2

    #@8d
    .line 142
    :catch_7
    move-exception v1

    #@8e
    .line 143
    :goto_2
    move-object v11, v4

    #@8f
    .line 144
    move-object v4, v1

    #@90
    .line 145
    move-object v1, v11

    #@91
    .line 146
    :goto_3
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 147
    .line 148
    #@94
    .line 149
    iget-object v7, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 150
    #@96
    .line 151
    const-string v8, "Measurement manager api exception"

    .line 152
    #@98
    .line 153
    invoke-virtual {v7, v4, v8}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    #@9b
    .line 156
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 157
    #@9d
    .line 158
    iput-object v4, p0, Lax/bd/j9;->p0:Ljava/lang/Boolean;

    .line 159
    #@9f
    .line 160
    :goto_4
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 161
    .line 162
    #@a2
    .line 163
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 164
    #@a4
    .line 165
    const-string v4, "Measurement manager api status result"

    .line 166
    #@a6
    .line 167
    invoke-virtual {v0, v1, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    #@a9
    .line 170
    :cond_7
    iget-object v0, p0, Lax/bd/j9;->p0:Ljava/lang/Boolean;

    .line 171
    #@ab
    .line 172
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    #@ae
    .line 175
    move-result v7

    #@af
    .line 176
    :goto_5
    if-nez v7, :cond_8

    .line 177
    #@b1
    .line 178
    const-wide/16 v5, 0x40

    .line 179
    #@b3
    .line 180
    :cond_8
    cmp-long v0, v5, v2

    .line 181
    #@b5
    .line 182
    if-nez v0, :cond_9

    .line 183
    #@b7
    .line 184
    const-wide/16 v0, 0x1

    .line 185
    #@b9
    .line 186
    return-wide v0

    #@ba
    .line 187
    :cond_9
    return-wide v5
.end method

.method public final H(Ljava/lang/String;)Z
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object v1, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 9
    #@9
    .line 10
    invoke-static {v1}, Lax/oc/c;->a(Landroid/content/Context;)Lax/oc/b;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    iget-object v1, v1, Lax/oc/b;->a:Landroid/content/Context;

    .line 15
    #@f
    .line 16
    invoke-virtual {v1, p1}, Landroid/content/Context;->checkCallingOrSelfPermission(Ljava/lang/String;)I

    .line 17
    .line 18
    #@12
    .line 19
    move-result v1

    #@13
    .line 20
    if-nez v1, :cond_0

    .line 21
    #@15
    .line 22
    const/4 p1, 0x1

    #@16
    .line 23
    return p1

    #@17
    .line 24
    :cond_0
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 25
    #@19
    .line 26
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object v0, v0, Lax/bd/w1;->v0:Lax/bd/u1;

    .line 30
    #@1e
    .line 31
    const-string v1, "Permission not granted"

    .line 32
    #@20
    .line 33
    invoke-virtual {v0, p1, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    const/4 p1, 0x0

    #@24
    .line 37
    return p1
.end method

.method public final K(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    #@0
    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p2

    #@4
    .line 5
    if-nez p2, :cond_0

    .line 6
    #@6
    .line 7
    const/4 p1, 0x1

    #@7
    .line 8
    return p1

    #@8
    .line 9
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result p2

    #@c
    .line 13
    if-eqz p2, :cond_1

    .line 14
    #@e
    .line 15
    const/4 p1, 0x0

    #@f
    .line 16
    return p1

    #@10
    .line 17
    :cond_1
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    check-cast p2, Lax/bd/d3;

    .line 20
    #@14
    .line 21
    iget-object p2, p2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 22
    #@16
    .line 23
    const-string v0, "debug.firebase.analytics.app"

    .line 24
    #@18
    .line 25
    invoke-virtual {p2, v0}, Lax/bd/l;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p2

    #@1c
    .line 29
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result p1

    #@20
    .line 33
    return p1
.end method

.method public final L(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 5

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    #@7
    .line 8
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v2

    #@13
    .line 20
    if-eqz v2, :cond_1

    .line 21
    #@15
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v2

    #@19
    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    #@1b
    .line 28
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v3

    #@1f
    .line 32
    invoke-virtual {p0, v3, v2}, Lax/bd/j9;->p(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v3

    #@23
    .line 36
    if-nez v3, :cond_0

    .line 37
    #@25
    .line 38
    iget-object v3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 39
    #@27
    .line 40
    check-cast v3, Lax/bd/d3;

    .line 41
    #@29
    .line 42
    iget-object v4, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 43
    #@2b
    .line 44
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 45
    .line 46
    #@2e
    .line 47
    iget-object v4, v4, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 48
    #@30
    .line 49
    iget-object v3, v3, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 50
    #@32
    .line 51
    invoke-virtual {v3, v2}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v2

    #@36
    .line 55
    const-string v3, "Param value can\'t be null"

    .line 56
    #@38
    .line 57
    invoke-virtual {v4, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    #@3b
    .line 60
    goto :goto_0

    #@3c
    .line 61
    :cond_0
    invoke-virtual {p0, v0, v2, v3}, Lax/bd/j9;->x(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 62
    .line 63
    #@3f
    .line 64
    goto :goto_0

    #@40
    .line 65
    :cond_1
    return-object v0
.end method

.method public final M(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)Lax/bd/h0;
    .locals 6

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
    const/4 v1, 0x0

    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    return-object v1

    #@8
    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lax/bd/j9;->o0(Ljava/lang/String;)I

    .line 10
    .line 11
    #@b
    .line 12
    move-result v0

    #@c
    .line 13
    if-nez v0, :cond_3

    .line 14
    #@e
    .line 15
    if-eqz p2, :cond_1

    .line 16
    #@10
    .line 17
    new-instance v0, Landroid/os/Bundle;

    .line 18
    #@12
    .line 19
    invoke-direct {v0, p2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 20
    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_1
    new-instance v0, Landroid/os/Bundle;

    .line 24
    #@18
    .line 25
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 26
    .line 27
    #@1b
    .line 28
    :goto_0
    const-string p2, "_o"

    .line 29
    #@1d
    .line 30
    invoke-virtual {v0, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p2

    #@24
    .line 37
    const/4 v1, 0x1

    #@25
    .line 38
    invoke-virtual {p0, p1, v0, p2, v1}, Lax/bd/j9;->q(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)Landroid/os/Bundle;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object p2

    #@29
    .line 42
    if-eqz p6, :cond_2

    .line 43
    #@2b
    .line 44
    invoke-virtual {p0, p2}, Lax/bd/j9;->L(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object p2

    #@2f
    .line 48
    :cond_2
    invoke-static {p2}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 49
    .line 50
    #@32
    .line 51
    new-instance v0, Lax/bd/h0;

    .line 52
    #@34
    .line 53
    new-instance v2, Lax/bd/f0;

    .line 54
    #@36
    .line 55
    invoke-direct {v2, p2}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 56
    .line 57
    #@39
    .line 58
    move-object v1, p1

    #@3a
    .line 59
    move-object v3, p3

    #@3b
    .line 60
    move-wide v4, p4

    #@3c
    .line 61
    invoke-direct/range {v0 .. v5}, Lax/bd/h0;-><init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V

    .line 62
    .line 63
    #@3f
    .line 64
    return-object v0

    #@40
    .line 65
    :cond_3
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 66
    #@42
    .line 67
    check-cast p2, Lax/bd/d3;

    .line 68
    #@44
    .line 69
    iget-object p3, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 70
    #@46
    .line 71
    invoke-static {p3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 72
    .line 73
    #@49
    .line 74
    iget-object p3, p3, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 75
    #@4b
    .line 76
    iget-object p2, p2, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 77
    #@4d
    .line 78
    invoke-virtual {p2, p1}, Lax/bd/p1;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object p1

    #@51
    .line 82
    const-string p2, "Invalid conditional property event name"

    .line 83
    #@53
    .line 84
    invoke-virtual {p3, p1, p2}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    #@56
    .line 87
    invoke-static {}, Lax/g3/l;->n()V

    .line 88
    .line 89
    #@59
    .line 90
    return-object v1
.end method

.method public final N(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    new-instance v1, Ljavax/security/auth/x500/X500Principal;

    .line 6
    #@6
    .line 7
    const-string v2, "CN=Android Debug,O=Android,C=US"

    .line 8
    #@8
    .line 9
    invoke-direct {v1, v2}, Ljavax/security/auth/x500/X500Principal;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    #@b
    .line 12
    :try_start_0
    invoke-static {p1}, Lax/oc/c;->a(Landroid/content/Context;)Lax/oc/b;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p1

    #@f
    .line 16
    const/16 v2, 0x40

    .line 17
    #@11
    .line 18
    invoke-virtual {p1, v2, p2}, Lax/oc/b;->b(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p1

    #@15
    .line 22
    if-eqz p1, :cond_0

    .line 23
    #@17
    .line 24
    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 25
    #@19
    .line 26
    if-eqz p1, :cond_0

    .line 27
    #@1b
    .line 28
    array-length p2, p1

    #@1c
    .line 29
    if-lez p2, :cond_0

    .line 30
    #@1e
    .line 31
    const/4 p2, 0x0

    #@1f
    .line 32
    aget-object p1, p1, p2

    .line 33
    #@21
    .line 34
    const-string p2, "X.509"

    .line 35
    #@23
    .line 36
    invoke-static {p2}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object p2

    #@27
    .line 40
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 41
    #@29
    .line 42
    invoke-virtual {p1}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object p1

    #@2d
    .line 46
    invoke-direct {v2, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 47
    .line 48
    #@30
    .line 49
    invoke-virtual {p2, v2}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object p1

    #@34
    .line 53
    check-cast p1, Ljava/security/cert/X509Certificate;

    .line 54
    #@36
    .line 55
    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getSubjectX500Principal()Ljavax/security/auth/x500/X500Principal;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object p1

    #@3a
    .line 59
    invoke-virtual {p1, v1}, Ljavax/security/auth/x500/X500Principal;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result p1
    :try_end_0
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    #@3e
    .line 63
    return p1

    #@3f
    .line 64
    :catch_0
    move-exception p1

    #@40
    .line 65
    goto :goto_0

    #@41
    .line 66
    :catch_1
    move-exception p1

    #@42
    .line 67
    goto :goto_1

    #@43
    .line 68
    :goto_0
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 69
    #@45
    .line 70
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 71
    .line 72
    #@48
    .line 73
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 74
    #@4a
    .line 75
    const-string v0, "Package name not found"

    .line 76
    #@4c
    .line 77
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    #@4f
    .line 80
    goto :goto_2

    #@50
    .line 81
    :goto_1
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 82
    #@52
    .line 83
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 84
    .line 85
    #@55
    .line 86
    iget-object p2, p2, Lax/bd/w1;->o0:Lax/bd/u1;

    .line 87
    #@57
    .line 88
    const-string v0, "Error obtaining certificate"

    .line 89
    #@59
    .line 90
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    #@5c
    .line 93
    :cond_0
    :goto_2
    const/4 p1, 0x1

    #@5d
    .line 94
    return p1
.end method

.method public final P(I)Z
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    iget-object v0, v0, Lax/bd/k7;->n0:Ljava/lang/Boolean;

    .line 10
    #@a
    .line 11
    invoke-virtual {p0}, Lax/bd/j9;->Q()I

    .line 12
    .line 13
    #@d
    .line 14
    move-result v1

    #@e
    .line 15
    div-int/lit16 p1, p1, 0x3e8

    .line 16
    #@10
    .line 17
    if-ge v1, p1, :cond_1

    .line 18
    #@12
    .line 19
    if-eqz v0, :cond_0

    .line 20
    #@14
    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result p1

    #@18
    .line 25
    if-nez p1, :cond_0

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_0
    const/4 p1, 0x0

    #@1c
    .line 29
    return p1

    #@1d
    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    #@1e
    .line 31
    return p1
.end method

.method public final Q()I
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j9;->q0:Ljava/lang/Integer;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    sget-object v1, Lax/fc/g;->b:Lax/fc/g;

    .line 10
    #@a
    .line 11
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 12
    #@c
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    #@f
    .line 16
    sget-object v1, Lax/fc/k;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    #@11
    .line 18
    const/4 v1, 0x0

    #@12
    .line 19
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    const-string v2, "com.google.android.gms"

    .line 24
    #@18
    .line 25
    invoke-virtual {v0, v2, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    #@1c
    .line 29
    iget v1, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 30
    #@1e
    .line 31
    goto :goto_0

    #@1f
    .line 32
    :catch_0
    const-string v0, "GooglePlayServicesUtil"

    .line 33
    #@21
    .line 34
    const-string v2, "Google Play services is missing."

    .line 35
    #@23
    .line 36
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    #@26
    .line 39
    :goto_0
    div-int/lit16 v1, v1, 0x3e8

    .line 40
    #@28
    .line 41
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v0

    #@2c
    .line 45
    iput-object v0, p0, Lax/bd/j9;->q0:Ljava/lang/Integer;

    .line 46
    #@2e
    .line 47
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v0

    #@32
    .line 51
    return v0
.end method

.method public final R(Landroid/os/Bundle;J)V
    .locals 6

    #@0
    .line 1
    const-string v0, "_et"

    .line 2
    #@2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v1

    #@6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    #@8
    .line 9
    cmp-long v5, v1, v3

    .line 10
    #@a
    .line 11
    if-eqz v5, :cond_0

    .line 12
    #@c
    .line 13
    iget-object v3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v3, Lax/bd/d3;

    .line 16
    #@10
    .line 17
    iget-object v3, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 18
    #@12
    .line 19
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 20
    .line 21
    #@15
    .line 22
    iget-object v3, v3, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 23
    #@17
    .line 24
    const-string v4, "Params already contained engagement"

    .line 25
    #@19
    .line 26
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v5

    #@1d
    .line 30
    invoke-virtual {v3, v5, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_0
    move-wide v1, v3

    #@22
    .line 35
    :goto_0
    add-long/2addr p2, v1

    #@23
    .line 36
    invoke-virtual {p1, v0, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 37
    .line 38
    #@26
    .line 39
    return-void
.end method

.method public final S(Ljava/lang/String;Lax/xc/i1;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "r"

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-interface {p2, v0}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catch_0
    move-exception p1

    #@f
    .line 16
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p2, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v0, "Error returning string value to wrapper"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public final T(Lax/xc/i1;J)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "r"

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 9
    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-interface {p1, v0}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catch_0
    move-exception p1

    #@f
    .line 16
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p2, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string p3, "Error returning long value to wrapper"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2, p1, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public final U(Lax/xc/i1;I)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "r"

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 9
    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-interface {p1, v0}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catch_0
    move-exception p1

    #@f
    .line 16
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p2, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v0, "Error returning int value to wrapper"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public final V(Lax/xc/i1;[B)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "r"

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 9
    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-interface {p1, v0}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catch_0
    move-exception p1

    #@f
    .line 16
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p2, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v0, "Error returning byte array to wrapper"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public final W(Lax/xc/i1;Z)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "r"

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 9
    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-interface {p1, v0}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catch_0
    move-exception p1

    #@f
    .line 16
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p2, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v0, "Error returning boolean value to wrapper"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public final X(Lax/xc/i1;Landroid/os/Bundle;)V
    .locals 1

    #@0
    .line 1
    :try_start_0
    invoke-interface {p1, p2}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    #@3
    .line 4
    return-void

    #@4
    .line 5
    :catch_0
    move-exception p1

    #@5
    .line 6
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast p2, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 11
    #@b
    .line 12
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 16
    #@10
    .line 17
    const-string v0, "Error returning bundle value to wrapper"

    .line 18
    #@12
    .line 19
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    #@15
    .line 22
    return-void
.end method

.method public final Y(Lax/xc/i1;Ljava/util/ArrayList;)V
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    const-string v1, "r"

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 9
    .line 10
    #@a
    .line 11
    :try_start_0
    invoke-interface {p1, v0}, Lax/xc/i1;->W0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    #@d
    .line 14
    return-void

    #@e
    .line 15
    :catch_0
    move-exception p1

    #@f
    .line 16
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    check-cast p2, Lax/bd/d3;

    .line 19
    #@13
    .line 20
    iget-object p2, p2, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 21
    #@15
    .line 22
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-object p2, p2, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 26
    #@1a
    .line 27
    const-string v0, "Error returning bundle list to wrapper"

    .line 28
    #@1c
    .line 29
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-void
.end method

.method public final c0()Ljava/lang/String;
    .locals 4

    #@0
    .line 1
    const/16 v0, 0x10

    .line 2
    #@2
    .line 3
    new-array v0, v0, [B

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Lax/bd/j9;->h0()Ljava/security/SecureRandom;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    invoke-virtual {v1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 10
    .line 11
    #@b
    .line 12
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 13
    #@d
    .line 14
    new-instance v2, Ljava/math/BigInteger;

    .line 15
    #@f
    .line 16
    const/4 v3, 0x1

    #@10
    .line 17
    invoke-direct {v2, v3, v0}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 18
    .line 19
    #@13
    .line 20
    new-array v0, v3, [Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    const/4 v3, 0x0

    #@16
    .line 23
    aput-object v2, v0, v3

    .line 24
    #@18
    .line 25
    const-string v2, "%032x"

    .line 26
    #@1a
    .line 27
    invoke-static {v1, v2, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    return-object v0
.end method

.method public final e0(ILjava/lang/Object;ZZ)Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    goto/16 :goto_2

    .line 4
    #@4
    .line 5
    :cond_0
    instance-of v0, p2, Ljava/lang/Long;

    .line 6
    #@6
    .line 7
    if-nez v0, :cond_e

    .line 8
    #@8
    .line 9
    instance-of v0, p2, Ljava/lang/Double;

    .line 10
    #@a
    .line 11
    if-eqz v0, :cond_1

    .line 12
    #@c
    .line 13
    return-object p2

    #@d
    .line 14
    :cond_1
    instance-of v0, p2, Ljava/lang/Integer;

    .line 15
    #@f
    .line 16
    if-eqz v0, :cond_2

    .line 17
    #@11
    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 19
    #@13
    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    #@16
    .line 23
    move-result p1

    #@17
    .line 24
    int-to-long p1, p1

    #@18
    .line 25
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p1

    #@1c
    .line 29
    return-object p1

    #@1d
    .line 30
    :cond_2
    instance-of v0, p2, Ljava/lang/Byte;

    .line 31
    #@1f
    .line 32
    if-eqz v0, :cond_3

    .line 33
    #@21
    .line 34
    check-cast p2, Ljava/lang/Byte;

    .line 35
    #@23
    .line 36
    invoke-virtual {p2}, Ljava/lang/Byte;->byteValue()B

    .line 37
    .line 38
    #@26
    .line 39
    move-result p1

    #@27
    .line 40
    int-to-long p1, p1

    #@28
    .line 41
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object p1

    #@2c
    .line 45
    return-object p1

    #@2d
    .line 46
    :cond_3
    instance-of v0, p2, Ljava/lang/Short;

    .line 47
    #@2f
    .line 48
    if-eqz v0, :cond_4

    .line 49
    #@31
    .line 50
    check-cast p2, Ljava/lang/Short;

    .line 51
    #@33
    .line 52
    invoke-virtual {p2}, Ljava/lang/Short;->shortValue()S

    .line 53
    .line 54
    #@36
    .line 55
    move-result p1

    #@37
    .line 56
    int-to-long p1, p1

    #@38
    .line 57
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object p1

    #@3c
    .line 61
    return-object p1

    #@3d
    .line 62
    :cond_4
    instance-of v0, p2, Ljava/lang/Boolean;

    .line 63
    #@3f
    .line 64
    if-eqz v0, :cond_6

    .line 65
    #@41
    .line 66
    check-cast p2, Ljava/lang/Boolean;

    .line 67
    #@43
    .line 68
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result p1

    #@47
    .line 72
    const/4 p2, 0x1

    #@48
    .line 73
    if-eq p2, p1, :cond_5

    .line 74
    #@4a
    .line 75
    const-wide/16 p1, 0x0

    .line 76
    #@4c
    .line 77
    goto :goto_0

    #@4d
    .line 78
    :cond_5
    const-wide/16 p1, 0x1

    .line 79
    #@4f
    .line 80
    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object p1

    #@53
    .line 84
    return-object p1

    #@54
    .line 85
    :cond_6
    instance-of v0, p2, Ljava/lang/Float;

    .line 86
    #@56
    .line 87
    if-eqz v0, :cond_7

    .line 88
    #@58
    .line 89
    check-cast p2, Ljava/lang/Float;

    .line 90
    #@5a
    .line 91
    invoke-virtual {p2}, Ljava/lang/Float;->doubleValue()D

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-wide p1

    #@5e
    .line 95
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object p1

    #@62
    .line 99
    return-object p1

    #@63
    .line 100
    :cond_7
    instance-of v0, p2, Ljava/lang/String;

    .line 101
    #@65
    .line 102
    if-nez v0, :cond_d

    .line 103
    #@67
    .line 104
    instance-of v0, p2, Ljava/lang/Character;

    .line 105
    #@69
    .line 106
    if-nez v0, :cond_d

    .line 107
    #@6b
    .line 108
    instance-of v0, p2, Ljava/lang/CharSequence;

    .line 109
    #@6d
    .line 110
    if-eqz v0, :cond_8

    .line 111
    #@6f
    .line 112
    goto :goto_3

    #@70
    .line 113
    :cond_8
    if-eqz p4, :cond_c

    .line 114
    #@72
    .line 115
    instance-of p1, p2, [Landroid/os/Bundle;

    .line 116
    #@74
    .line 117
    if-nez p1, :cond_9

    .line 118
    #@76
    .line 119
    instance-of p1, p2, [Landroid/os/Parcelable;

    .line 120
    #@78
    .line 121
    if-eqz p1, :cond_c

    .line 122
    #@7a
    .line 123
    :cond_9
    new-instance p1, Ljava/util/ArrayList;

    .line 124
    #@7c
    .line 125
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    #@7f
    .line 128
    check-cast p2, [Landroid/os/Parcelable;

    .line 129
    #@81
    .line 130
    array-length p3, p2

    #@82
    .line 131
    const/4 p4, 0x0

    #@83
    .line 132
    :goto_1
    if-ge p4, p3, :cond_b

    .line 133
    #@85
    .line 134
    aget-object v0, p2, p4

    .line 135
    #@87
    .line 136
    instance-of v1, v0, Landroid/os/Bundle;

    .line 137
    #@89
    .line 138
    if-eqz v1, :cond_a

    .line 139
    #@8b
    .line 140
    check-cast v0, Landroid/os/Bundle;

    .line 141
    #@8d
    .line 142
    invoke-virtual {p0, v0}, Lax/bd/j9;->L(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 143
    .line 144
    #@90
    .line 145
    move-result-object v0

    #@91
    .line 146
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 147
    .line 148
    #@94
    .line 149
    move-result v1

    #@95
    .line 150
    if-nez v1, :cond_a

    .line 151
    #@97
    .line 152
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    #@9a
    .line 155
    :cond_a
    add-int/lit8 p4, p4, 0x1

    .line 156
    #@9c
    .line 157
    goto :goto_1

    #@9d
    .line 158
    :cond_b
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 159
    .line 160
    #@a0
    .line 161
    move-result p2

    #@a1
    .line 162
    new-array p2, p2, [Landroid/os/Bundle;

    .line 163
    #@a3
    .line 164
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 165
    .line 166
    #@a6
    .line 167
    move-result-object p1

    #@a7
    .line 168
    return-object p1

    #@a8
    .line 169
    :cond_c
    :goto_2
    const/4 p1, 0x0

    #@a9
    .line 170
    return-object p1

    #@aa
    .line 171
    :cond_d
    :goto_3
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object p2

    #@ae
    .line 175
    invoke-static {p2, p1, p3}, Lax/bd/j9;->n(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 176
    .line 177
    #@b1
    .line 178
    move-result-object p1

    #@b2
    .line 179
    return-object p1

    #@b3
    .line 180
    :cond_e
    return-object p2
.end method

.method public final f0(Ljava/lang/String;)I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const-string v1, "_ldl"

    .line 6
    #@6
    .line 7
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-eqz v1, :cond_0

    .line 12
    #@c
    .line 13
    iget-object p1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 14
    #@e
    .line 15
    const/16 p1, 0x800

    .line 16
    #@10
    .line 17
    return p1

    #@11
    .line 18
    :cond_0
    const-string v1, "_id"

    .line 19
    #@13
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v1

    #@17
    .line 24
    if-eqz v1, :cond_1

    .line 25
    #@19
    .line 26
    iget-object p1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 27
    #@1b
    .line 28
    const/16 p1, 0x100

    .line 29
    #@1d
    .line 30
    return p1

    #@1e
    .line 31
    :cond_1
    const-string v1, "_lgclid"

    .line 32
    #@20
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    #@23
    .line 36
    move-result p1

    #@24
    .line 37
    if-eqz p1, :cond_2

    .line 38
    #@26
    .line 39
    iget-object p1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 40
    #@28
    .line 41
    const/16 p1, 0x64

    .line 42
    #@2a
    .line 43
    return p1

    #@2b
    .line 44
    :cond_2
    iget-object p1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 45
    #@2d
    .line 46
    const/16 p1, 0x24

    .line 47
    #@2f
    .line 48
    return p1
.end method

.method public final g0()J
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j9;->Z:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v1

    #@6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    #@8
    .line 9
    cmp-long v5, v1, v3

    .line 10
    #@a
    .line 11
    if-nez v5, :cond_0

    .line 12
    #@c
    .line 13
    monitor-enter v0

    #@d
    .line 14
    :try_start_0
    new-instance v1, Ljava/util/Random;

    .line 15
    #@f
    .line 16
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 17
    .line 18
    #@12
    .line 19
    move-result-wide v2

    #@13
    .line 20
    iget-object v4, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    check-cast v4, Lax/bd/d3;

    .line 23
    #@17
    .line 24
    iget-object v4, v4, Lax/bd/d3;->t0:Lax/nc/c;

    .line 25
    #@19
    .line 26
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-wide v4

    #@20
    .line 33
    xor-long/2addr v2, v4

    #@21
    .line 34
    invoke-direct {v1, v2, v3}, Ljava/util/Random;-><init>(J)V

    .line 35
    .line 36
    #@24
    .line 37
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    .line 38
    .line 39
    #@27
    .line 40
    move-result-wide v1

    #@28
    .line 41
    iget v3, p0, Lax/bd/j9;->n0:I

    .line 42
    #@2a
    .line 43
    add-int/lit8 v3, v3, 0x1

    .line 44
    #@2c
    .line 45
    iput v3, p0, Lax/bd/j9;->n0:I

    .line 46
    #@2e
    .line 47
    int-to-long v3, v3

    #@2f
    .line 48
    add-long/2addr v1, v3

    #@30
    .line 49
    monitor-exit v0

    #@31
    .line 50
    return-wide v1

    #@32
    .line 51
    :catchall_0
    move-exception v1

    #@33
    .line 52
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@34
    .line 53
    throw v1

    #@35
    .line 54
    :cond_0
    iget-object v0, p0, Lax/bd/j9;->Z:Ljava/util/concurrent/atomic/AtomicLong;

    .line 55
    #@37
    .line 56
    monitor-enter v0

    #@38
    .line 57
    const-wide/16 v1, -0x1

    .line 58
    #@3a
    .line 59
    const-wide/16 v3, 0x1

    .line 60
    #@3c
    .line 61
    :try_start_1
    invoke-virtual {v0, v1, v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->compareAndSet(JJ)Z

    .line 62
    .line 63
    #@3f
    .line 64
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 65
    .line 66
    #@42
    .line 67
    move-result-wide v1

    #@43
    .line 68
    monitor-exit v0

    #@44
    .line 69
    return-wide v1

    #@45
    .line 70
    :catchall_1
    move-exception v1

    #@46
    .line 71
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@47
    .line 72
    throw v1
.end method

.method public final h0()Ljava/security/SecureRandom;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/j9;->Y:Ljava/security/SecureRandom;

    .line 5
    #@5
    .line 6
    if-nez v0, :cond_0

    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/security/SecureRandom;

    .line 9
    #@9
    .line 10
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 11
    .line 12
    #@c
    .line 13
    iput-object v0, p0, Lax/bd/j9;->Y:Ljava/security/SecureRandom;

    .line 14
    #@e
    .line 15
    :cond_0
    return-object v0
.end method

.method public final j()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public final j0(Landroid/net/Uri;)Landroid/os/Bundle;
    .locals 17

    #@0
    .line 1
    move-object/from16 v0, p1

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_17

    .line 5
    #@5
    .line 6
    :try_start_0
    invoke-virtual {v0}, Landroid/net/Uri;->isHierarchical()Z

    .line 7
    .line 8
    #@8
    .line 9
    move-result v2
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    #@9
    .line 10
    const-string v3, "sfmc_id"

    .line 11
    #@b
    .line 12
    const-string v4, "srsltid"

    .line 13
    #@d
    .line 14
    const-string v5, "dclid"

    .line 15
    #@f
    .line 16
    const-string v6, "gbraid"

    .line 17
    #@11
    .line 18
    const-string v7, "gclid"

    .line 19
    #@13
    .line 20
    if-eqz v2, :cond_0

    .line 21
    #@15
    .line 22
    :try_start_1
    const-string v2, "utm_campaign"

    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v2

    #@1b
    .line 28
    const-string v8, "utm_source"

    .line 29
    #@1d
    .line 30
    invoke-virtual {v0, v8}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v8

    #@21
    .line 34
    const-string v9, "utm_medium"

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, v9}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v9

    #@27
    .line 40
    invoke-virtual {v0, v7}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v10

    #@2b
    .line 44
    invoke-virtual {v0, v6}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v11

    #@2f
    .line 48
    const-string v12, "utm_id"

    .line 49
    #@31
    .line 50
    invoke-virtual {v0, v12}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v12

    #@35
    .line 54
    invoke-virtual {v0, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v13

    #@39
    .line 58
    invoke-virtual {v0, v4}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v14

    #@3d
    .line 62
    invoke-virtual {v0, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v15
    :try_end_1
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_1 .. :try_end_1} :catch_0

    #@41
    .line 66
    goto :goto_0

    #@42
    .line 67
    :catch_0
    move-exception v0

    #@43
    .line 68
    move-object/from16 v2, p0

    .line 69
    #@45
    .line 70
    goto/16 :goto_4

    .line 71
    #@47
    .line 72
    :cond_0
    move-object v2, v1

    #@48
    .line 73
    move-object v8, v2

    #@49
    .line 74
    move-object v9, v8

    #@4a
    .line 75
    move-object v10, v9

    #@4b
    .line 76
    move-object v11, v10

    #@4c
    .line 77
    move-object v12, v11

    #@4d
    .line 78
    move-object v13, v12

    #@4e
    .line 79
    move-object v14, v13

    #@4f
    .line 80
    move-object v15, v14

    #@50
    .line 81
    :goto_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    #@53
    .line 84
    move-result v16

    #@54
    .line 85
    if-eqz v16, :cond_2

    .line 86
    #@56
    .line 87
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    #@59
    .line 90
    move-result v16

    #@5a
    .line 91
    if-eqz v16, :cond_2

    .line 92
    #@5c
    .line 93
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 94
    .line 95
    #@5f
    .line 96
    move-result v16

    #@60
    .line 97
    if-eqz v16, :cond_2

    .line 98
    #@62
    .line 99
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    #@65
    .line 102
    move-result v16

    #@66
    .line 103
    if-eqz v16, :cond_2

    .line 104
    #@68
    .line 105
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 106
    .line 107
    #@6b
    .line 108
    move-result v16

    #@6c
    .line 109
    if-eqz v16, :cond_2

    .line 110
    #@6e
    .line 111
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    #@71
    .line 114
    move-result v16

    #@72
    .line 115
    if-eqz v16, :cond_2

    .line 116
    #@74
    .line 117
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    #@77
    .line 120
    move-result v16

    #@78
    .line 121
    if-eqz v16, :cond_2

    .line 122
    #@7a
    .line 123
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    #@7d
    .line 126
    move-result v16

    #@7e
    .line 127
    if-eqz v16, :cond_2

    .line 128
    #@80
    .line 129
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    #@83
    .line 132
    move-result v16

    #@84
    .line 133
    if-nez v16, :cond_1

    .line 134
    #@86
    .line 135
    goto :goto_1

    #@87
    .line 136
    :cond_1
    return-object v1

    #@88
    .line 137
    :cond_2
    :goto_1
    new-instance v1, Landroid/os/Bundle;

    .line 138
    #@8a
    .line 139
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 140
    .line 141
    #@8d
    .line 142
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 143
    .line 144
    #@90
    .line 145
    move-result v16

    #@91
    .line 146
    if-nez v16, :cond_3

    .line 147
    #@93
    .line 148
    move-object/from16 v16, v3

    .line 149
    #@95
    .line 150
    const-string v3, "campaign"

    .line 151
    #@97
    .line 152
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    #@9a
    .line 155
    goto :goto_2

    #@9b
    .line 156
    :cond_3
    move-object/from16 v16, v3

    .line 157
    #@9d
    .line 158
    :goto_2
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    #@a0
    .line 161
    move-result v2

    #@a1
    .line 162
    if-nez v2, :cond_4

    .line 163
    #@a3
    .line 164
    const-string v2, "source"

    .line 165
    #@a5
    .line 166
    invoke-virtual {v1, v2, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    #@a8
    .line 169
    :cond_4
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 170
    .line 171
    #@ab
    .line 172
    move-result v2

    #@ac
    .line 173
    if-nez v2, :cond_5

    .line 174
    #@ae
    .line 175
    const-string v2, "medium"

    .line 176
    #@b0
    .line 177
    invoke-virtual {v1, v2, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    #@b3
    .line 180
    :cond_5
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    #@b6
    .line 183
    move-result v2

    #@b7
    .line 184
    if-nez v2, :cond_6

    .line 185
    #@b9
    .line 186
    invoke-virtual {v1, v7, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    #@bc
    .line 189
    :cond_6
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    #@bf
    .line 192
    move-result v2

    #@c0
    .line 193
    if-nez v2, :cond_7

    .line 194
    #@c2
    .line 195
    invoke-virtual {v1, v6, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    #@c5
    .line 198
    :cond_7
    const-string v2, "gad_source"

    .line 199
    #@c7
    .line 200
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    #@ca
    .line 203
    move-result-object v3

    #@cb
    .line 204
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 205
    .line 206
    #@ce
    .line 207
    move-result v6

    #@cf
    .line 208
    if-nez v6, :cond_8

    .line 209
    #@d1
    .line 210
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    #@d4
    .line 213
    :cond_8
    const-string v2, "utm_term"

    .line 214
    #@d6
    .line 215
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 216
    .line 217
    #@d9
    .line 218
    move-result-object v2

    #@da
    .line 219
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 220
    .line 221
    #@dd
    .line 222
    move-result v3

    #@de
    .line 223
    if-nez v3, :cond_9

    .line 224
    #@e0
    .line 225
    const-string v3, "term"

    .line 226
    #@e2
    .line 227
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 228
    .line 229
    #@e5
    .line 230
    :cond_9
    const-string v2, "utm_content"

    .line 231
    #@e7
    .line 232
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    #@ea
    .line 235
    move-result-object v2

    #@eb
    .line 236
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 237
    .line 238
    #@ee
    .line 239
    move-result v3

    #@ef
    .line 240
    if-nez v3, :cond_a

    .line 241
    #@f1
    .line 242
    const-string v3, "content"

    .line 243
    #@f3
    .line 244
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    #@f6
    .line 247
    :cond_a
    const-string v2, "aclid"

    .line 248
    #@f8
    .line 249
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    #@fb
    .line 252
    move-result-object v3

    #@fc
    .line 253
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 254
    .line 255
    #@ff
    .line 256
    move-result v6

    #@100
    .line 257
    if-nez v6, :cond_b

    .line 258
    #@102
    .line 259
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 260
    .line 261
    #@105
    .line 262
    :cond_b
    const-string v2, "cp1"

    .line 263
    #@107
    .line 264
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    #@10a
    .line 267
    move-result-object v3

    #@10b
    .line 268
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 269
    .line 270
    #@10e
    .line 271
    move-result v6

    #@10f
    .line 272
    if-nez v6, :cond_c

    .line 273
    #@111
    .line 274
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    .line 276
    #@114
    .line 277
    :cond_c
    const-string v2, "anid"

    .line 278
    #@116
    .line 279
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 280
    .line 281
    #@119
    .line 282
    move-result-object v3

    #@11a
    .line 283
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 284
    .line 285
    #@11d
    .line 286
    move-result v6

    #@11e
    .line 287
    if-nez v6, :cond_d

    .line 288
    #@120
    .line 289
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 290
    .line 291
    #@123
    .line 292
    :cond_d
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 293
    .line 294
    #@126
    .line 295
    move-result v2

    #@127
    .line 296
    if-nez v2, :cond_e

    .line 297
    #@129
    .line 298
    const-string v2, "campaign_id"

    .line 299
    #@12b
    .line 300
    invoke-virtual {v1, v2, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    #@12e
    .line 303
    :cond_e
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    #@131
    .line 306
    move-result v2

    #@132
    .line 307
    if-nez v2, :cond_f

    .line 308
    #@134
    .line 309
    invoke-virtual {v1, v5, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 310
    .line 311
    #@137
    .line 312
    :cond_f
    const-string v2, "utm_source_platform"

    .line 313
    #@139
    .line 314
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 315
    .line 316
    #@13c
    .line 317
    move-result-object v2

    #@13d
    .line 318
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 319
    .line 320
    #@140
    .line 321
    move-result v3

    #@141
    .line 322
    if-nez v3, :cond_10

    .line 323
    #@143
    .line 324
    const-string v3, "source_platform"

    .line 325
    #@145
    .line 326
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 327
    .line 328
    #@148
    .line 329
    :cond_10
    const-string v2, "utm_creative_format"

    .line 330
    #@14a
    .line 331
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    #@14d
    .line 334
    move-result-object v2

    #@14e
    .line 335
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 336
    .line 337
    #@151
    .line 338
    move-result v3

    #@152
    .line 339
    if-nez v3, :cond_11

    .line 340
    #@154
    .line 341
    const-string v3, "creative_format"

    .line 342
    #@156
    .line 343
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 344
    .line 345
    #@159
    .line 346
    :cond_11
    const-string v2, "utm_marketing_tactic"

    .line 347
    #@15b
    .line 348
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    #@15e
    .line 351
    move-result-object v2

    #@15f
    .line 352
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 353
    .line 354
    #@162
    .line 355
    move-result v3

    #@163
    .line 356
    if-nez v3, :cond_12

    .line 357
    #@165
    .line 358
    const-string v3, "marketing_tactic"

    .line 359
    #@167
    .line 360
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 361
    .line 362
    #@16a
    .line 363
    :cond_12
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 364
    .line 365
    #@16d
    .line 366
    move-result v2

    #@16e
    .line 367
    if-nez v2, :cond_13

    .line 368
    #@170
    .line 369
    invoke-virtual {v1, v4, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 370
    .line 371
    #@173
    .line 372
    :cond_13
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 373
    .line 374
    #@176
    .line 375
    move-result v2

    #@177
    .line 376
    if-nez v2, :cond_14

    .line 377
    #@179
    .line 378
    move-object/from16 v2, v16

    .line 379
    #@17b
    .line 380
    invoke-virtual {v1, v2, v15}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 381
    .line 382
    #@17e
    .line 383
    :cond_14
    invoke-virtual {v0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 384
    .line 385
    #@181
    .line 386
    move-result-object v2

    #@182
    .line 387
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 388
    .line 389
    #@185
    .line 390
    move-result-object v2

    #@186
    .line 391
    :cond_15
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 392
    .line 393
    #@189
    .line 394
    move-result v3

    #@18a
    .line 395
    if-eqz v3, :cond_16

    .line 396
    #@18c
    .line 397
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 398
    .line 399
    #@18f
    .line 400
    move-result-object v3

    #@190
    .line 401
    check-cast v3, Ljava/lang/String;

    .line 402
    #@192
    .line 403
    const-string v4, "gad_"

    .line 404
    #@194
    .line 405
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 406
    .line 407
    #@197
    .line 408
    move-result v4

    #@198
    .line 409
    if-eqz v4, :cond_15

    .line 410
    #@19a
    .line 411
    invoke-virtual {v0, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 412
    .line 413
    #@19d
    .line 414
    move-result-object v4

    #@19e
    .line 415
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 416
    .line 417
    #@1a1
    .line 418
    move-result v5

    #@1a2
    .line 419
    if-nez v5, :cond_15

    .line 420
    #@1a4
    .line 421
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 422
    .line 423
    #@1a7
    .line 424
    goto :goto_3

    #@1a8
    .line 425
    :cond_16
    return-object v1

    #@1a9
    .line 426
    :goto_4
    iget-object v3, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 427
    #@1ab
    .line 428
    check-cast v3, Lax/bd/d3;

    .line 429
    #@1ad
    .line 430
    iget-object v3, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 431
    #@1af
    .line 432
    invoke-static {v3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 433
    .line 434
    #@1b2
    .line 435
    iget-object v3, v3, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 436
    #@1b4
    .line 437
    const-string v4, "Install referrer url isn\'t a hierarchical URI"

    .line 438
    #@1b6
    .line 439
    invoke-virtual {v3, v0, v4}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 440
    .line 441
    #@1b9
    .line 442
    return-object v1

    #@1ba
    .line 443
    :cond_17
    move-object/from16 v2, p0

    .line 444
    #@1bc
    .line 445
    return-object v1
.end method

.method public final k0(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-nez p2, :cond_0

    .line 7
    #@7
    .line 8
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    const-string v0, "Name is required and can\'t be null. Type"

    .line 16
    #@10
    .line 17
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    return v1

    #@14
    .line 21
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    #@17
    .line 24
    move-result v2

    #@18
    .line 25
    if-nez v2, :cond_1

    .line 26
    #@1a
    .line 27
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 28
    #@1c
    .line 29
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 33
    #@21
    .line 34
    const-string v0, "Name is required and can\'t be empty. Type"

    .line 35
    #@23
    .line 36
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    return v1

    #@27
    .line 40
    :cond_1
    invoke-virtual {p2, v1}, Ljava/lang/String;->codePointAt(I)I

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v2

    #@2b
    .line 44
    invoke-static {v2}, Ljava/lang/Character;->isLetter(I)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v3

    #@2f
    .line 48
    if-nez v3, :cond_2

    .line 49
    #@31
    .line 50
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 51
    #@33
    .line 52
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 53
    .line 54
    #@36
    .line 55
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 56
    #@38
    .line 57
    const-string v2, "Name must start with a letter. Type, name"

    .line 58
    #@3a
    .line 59
    invoke-virtual {v0, v2, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    #@3d
    .line 62
    return v1

    #@3e
    .line 63
    :cond_2
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    #@41
    .line 66
    move-result v3

    #@42
    .line 67
    invoke-static {v2}, Ljava/lang/Character;->charCount(I)I

    .line 68
    .line 69
    #@45
    .line 70
    move-result v2

    #@46
    .line 71
    :goto_0
    if-ge v2, v3, :cond_5

    .line 72
    #@48
    .line 73
    invoke-virtual {p2, v2}, Ljava/lang/String;->codePointAt(I)I

    .line 74
    .line 75
    #@4b
    .line 76
    move-result v4

    #@4c
    .line 77
    const/16 v5, 0x5f

    .line 78
    #@4e
    .line 79
    if-eq v4, v5, :cond_4

    .line 80
    #@50
    .line 81
    invoke-static {v4}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    .line 82
    .line 83
    #@53
    .line 84
    move-result v5

    #@54
    .line 85
    if-eqz v5, :cond_3

    .line 86
    #@56
    .line 87
    goto :goto_1

    #@57
    .line 88
    :cond_3
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 89
    #@59
    .line 90
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 91
    .line 92
    #@5c
    .line 93
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 94
    #@5e
    .line 95
    const-string v2, "Name must consist of letters, digits or _ (underscores). Type, name"

    .line 96
    #@60
    .line 97
    invoke-virtual {v0, v2, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    #@63
    .line 100
    return v1

    #@64
    .line 101
    :cond_4
    :goto_1
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    .line 102
    .line 103
    #@67
    .line 104
    move-result v4

    #@68
    .line 105
    add-int/2addr v2, v4

    #@69
    .line 106
    goto :goto_0

    #@6a
    .line 107
    :cond_5
    const/4 p1, 0x1

    #@6b
    .line 108
    return p1
.end method

.method public final l0(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-nez p2, :cond_0

    .line 7
    #@7
    .line 8
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    const-string v0, "Name is required and can\'t be null. Type"

    .line 16
    #@10
    .line 17
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    return v1

    #@14
    .line 21
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    #@17
    .line 24
    move-result v2

    #@18
    .line 25
    if-nez v2, :cond_1

    .line 26
    #@1a
    .line 27
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 28
    #@1c
    .line 29
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 33
    #@21
    .line 34
    const-string v0, "Name is required and can\'t be empty. Type"

    .line 35
    #@23
    .line 36
    invoke-virtual {p2, p1, v0}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    return v1

    #@27
    .line 40
    :cond_1
    invoke-virtual {p2, v1}, Ljava/lang/String;->codePointAt(I)I

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v2

    #@2b
    .line 44
    invoke-static {v2}, Ljava/lang/Character;->isLetter(I)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v3

    #@2f
    .line 48
    const/16 v4, 0x5f

    .line 49
    #@31
    .line 50
    if-nez v3, :cond_3

    .line 51
    #@33
    .line 52
    if-ne v2, v4, :cond_2

    .line 53
    #@35
    .line 54
    const/16 v2, 0x5f

    .line 55
    #@37
    .line 56
    goto :goto_0

    #@38
    .line 57
    :cond_2
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 58
    #@3a
    .line 59
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 60
    .line 61
    #@3d
    .line 62
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 63
    #@3f
    .line 64
    const-string v2, "Name must start with a letter or _ (underscore). Type, name"

    .line 65
    #@41
    .line 66
    invoke-virtual {v0, v2, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    #@44
    .line 69
    return v1

    #@45
    .line 70
    :cond_3
    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    #@48
    .line 73
    move-result v3

    #@49
    .line 74
    invoke-static {v2}, Ljava/lang/Character;->charCount(I)I

    .line 75
    .line 76
    #@4c
    .line 77
    move-result v2

    #@4d
    .line 78
    :goto_1
    if-ge v2, v3, :cond_6

    .line 79
    #@4f
    .line 80
    invoke-virtual {p2, v2}, Ljava/lang/String;->codePointAt(I)I

    .line 81
    .line 82
    #@52
    .line 83
    move-result v5

    #@53
    .line 84
    if-eq v5, v4, :cond_5

    .line 85
    #@55
    .line 86
    invoke-static {v5}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    .line 87
    .line 88
    #@58
    .line 89
    move-result v6

    #@59
    .line 90
    if-eqz v6, :cond_4

    .line 91
    #@5b
    .line 92
    goto :goto_2

    #@5c
    .line 93
    :cond_4
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 94
    #@5e
    .line 95
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 96
    .line 97
    #@61
    .line 98
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 99
    #@63
    .line 100
    const-string v2, "Name must consist of letters, digits or _ (underscores). Type, name"

    .line 101
    #@65
    .line 102
    invoke-virtual {v0, v2, p1, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    #@68
    .line 105
    return v1

    #@69
    .line 106
    :cond_5
    :goto_2
    invoke-static {v5}, Ljava/lang/Character;->charCount(I)I

    .line 107
    .line 108
    #@6c
    .line 109
    move-result v5

    #@6d
    .line 110
    add-int/2addr v2, v5

    #@6e
    .line 111
    goto :goto_1

    #@6f
    .line 112
    :cond_6
    const/4 p1, 0x1

    #@70
    .line 113
    return p1
.end method

.method public final m(Ljava/lang/String;)Z
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v1

    #@8
    .line 9
    const/4 v2, 0x0

    #@9
    .line 10
    if-nez v1, :cond_1

    .line 11
    #@b
    .line 12
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 13
    .line 14
    #@e
    .line 15
    const-string v1, "^1:\\d+:android:[a-f0-9]+$"

    .line 16
    #@10
    .line 17
    invoke-virtual {p1, v1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    if-nez v1, :cond_0

    .line 22
    #@16
    .line 23
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 24
    #@18
    .line 25
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 26
    .line 27
    #@1b
    .line 28
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 29
    #@1d
    .line 30
    invoke-static {p1}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object p1

    #@21
    .line 34
    const-string v1, "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id"

    .line 35
    #@23
    .line 36
    invoke-virtual {v0, p1, v1}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    #@26
    .line 39
    return v2

    #@27
    .line 40
    :cond_0
    const/4 p1, 0x1

    #@28
    .line 41
    return p1

    #@29
    .line 42
    :cond_1
    iget-object p1, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 43
    #@2b
    .line 44
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 45
    .line 46
    #@2e
    .line 47
    iget-object p1, p1, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 48
    #@30
    .line 49
    const-string v0, "Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI"

    .line 50
    #@32
    .line 51
    invoke-virtual {p1, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 52
    .line 53
    #@35
    .line 54
    return v2
.end method

.method public final m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-nez p4, :cond_0

    .line 7
    #@7
    .line 8
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    const-string p3, "Name is required and can\'t be null. Type"

    .line 16
    #@10
    .line 17
    invoke-virtual {p2, p1, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    return v1

    #@14
    .line 21
    :cond_0
    const/4 v2, 0x0

    #@15
    .line 22
    :goto_0
    const/4 v3, 0x3

    #@16
    .line 23
    if-ge v2, v3, :cond_2

    .line 24
    #@18
    .line 25
    sget-object v3, Lax/bd/j9;->r0:[Ljava/lang/String;

    .line 26
    #@1a
    .line 27
    aget-object v3, v3, v2

    .line 28
    #@1c
    .line 29
    invoke-virtual {p4, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v3

    #@20
    .line 33
    if-eqz v3, :cond_1

    .line 34
    #@22
    .line 35
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 36
    #@24
    .line 37
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 41
    #@29
    .line 42
    const-string p3, "Name starts with reserved prefix. Type, name"

    .line 43
    #@2b
    .line 44
    invoke-virtual {p2, p3, p1, p4}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    #@2e
    .line 47
    return v1

    #@2f
    .line 48
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 49
    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :cond_2
    if-eqz p2, :cond_4

    .line 52
    #@34
    .line 53
    invoke-static {p4, p2}, Lax/bd/j9;->J(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 54
    .line 55
    #@37
    .line 56
    move-result p2

    #@38
    .line 57
    if-eqz p2, :cond_4

    .line 58
    #@3a
    .line 59
    if-eqz p3, :cond_3

    .line 60
    #@3c
    .line 61
    invoke-static {p4, p3}, Lax/bd/j9;->J(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 62
    .line 63
    #@3f
    .line 64
    move-result p2

    #@40
    .line 65
    if-nez p2, :cond_4

    .line 66
    #@42
    .line 67
    :cond_3
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 68
    #@44
    .line 69
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 70
    .line 71
    #@47
    .line 72
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 73
    #@49
    .line 74
    const-string p3, "Name is reserved. Type, name"

    .line 75
    #@4b
    .line 76
    invoke-virtual {p2, p3, p1, p4}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    #@4e
    .line 79
    return v1

    #@4f
    .line 80
    :cond_4
    const/4 p1, 0x1

    #@50
    .line 81
    return p1
.end method

.method public final n0(Ljava/lang/String;ILjava/lang/String;)Z
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    if-nez p3, :cond_0

    .line 7
    #@7
    .line 8
    iget-object p2, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object p2, p2, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    const-string p3, "Name is required and can\'t be null. Type"

    .line 16
    #@10
    .line 17
    invoke-virtual {p2, p1, p3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    return v1

    #@14
    .line 21
    :cond_0
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    #@17
    .line 24
    move-result v2

    #@18
    .line 25
    invoke-virtual {p3, v1, v2}, Ljava/lang/String;->codePointCount(II)I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v2

    #@1c
    .line 29
    if-le v2, p2, :cond_1

    .line 30
    #@1e
    .line 31
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 32
    #@20
    .line 33
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 34
    .line 35
    #@23
    .line 36
    iget-object v0, v0, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 37
    #@25
    .line 38
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object p2

    #@29
    .line 42
    const-string v2, "Name is too long. Type, maximum supported length, name"

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0, v2, p1, p2, p3}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    #@2e
    .line 47
    return v1

    #@2f
    .line 48
    :cond_1
    const/4 p1, 0x1

    #@30
    .line 49
    return p1
.end method

.method public final o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Landroid/os/Bundle;Ljava/util/List;ZZ)I
    .locals 12

    #@0
    .line 1
    move-object/from16 v3, p4

    .line 2
    #@2
    .line 3
    iget-object v4, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    move-object v6, v4

    #@5
    .line 6
    check-cast v6, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/f4;->i()V

    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p3}, Lax/bd/j9;->s0(Ljava/lang/Object;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v4

    #@e
    .line 15
    const-string v5, "param"

    .line 16
    #@10
    .line 17
    const/4 v7, 0x0

    #@11
    .line 18
    if-eqz v4, :cond_5

    .line 19
    #@13
    .line 20
    if-eqz p7, :cond_6

    .line 21
    #@15
    .line 22
    sget-object v4, Lax/bd/n4;->Z:[Ljava/lang/String;

    .line 23
    #@17
    .line 24
    invoke-static {p2, v4}, Lax/bd/j9;->J(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v4

    #@1b
    .line 28
    if-nez v4, :cond_0

    .line 29
    #@1d
    .line 30
    const/16 v1, 0x14

    .line 31
    #@1f
    .line 32
    return v1

    #@20
    .line 33
    :cond_0
    invoke-virtual {v6}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v4

    #@24
    .line 37
    invoke-virtual {v4}, Lax/bd/x0;->i()V

    .line 38
    .line 39
    #@27
    .line 40
    invoke-virtual {v4}, Lax/bd/d1;->j()V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {v4}, Lax/bd/k7;->p()Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v8

    #@2e
    .line 47
    if-nez v8, :cond_1

    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_1
    iget-object v4, v4, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 51
    #@33
    .line 52
    check-cast v4, Lax/bd/d3;

    .line 53
    #@35
    .line 54
    iget-object v4, v4, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 55
    #@37
    .line 56
    invoke-static {v4}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 57
    .line 58
    #@3a
    .line 59
    invoke-virtual {v4}, Lax/bd/j9;->Q()I

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v4

    #@3e
    .line 63
    const v8, 0x310c4

    .line 64
    .line 65
    #@41
    .line 66
    if-ge v4, v8, :cond_2

    .line 67
    #@43
    .line 68
    const/16 v1, 0x19

    .line 69
    #@45
    .line 70
    return v1

    #@46
    .line 71
    :cond_2
    :goto_0
    instance-of v4, p3, [Landroid/os/Parcelable;

    .line 72
    #@48
    .line 73
    if-eqz v4, :cond_3

    .line 74
    #@4a
    .line 75
    move-object v8, p3

    #@4b
    .line 76
    check-cast v8, [Landroid/os/Parcelable;

    .line 77
    #@4d
    .line 78
    array-length v8, v8

    #@4e
    .line 79
    goto :goto_1

    #@4f
    .line 80
    :cond_3
    instance-of v8, p3, Ljava/util/ArrayList;

    .line 81
    #@51
    .line 82
    if-eqz v8, :cond_5

    .line 83
    #@53
    .line 84
    move-object v8, p3

    #@54
    .line 85
    check-cast v8, Ljava/util/ArrayList;

    .line 86
    #@56
    .line 87
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    #@59
    .line 90
    move-result v8

    #@5a
    .line 91
    :goto_1
    const/16 v9, 0xc8

    .line 92
    #@5c
    .line 93
    if-le v8, v9, :cond_5

    .line 94
    #@5e
    .line 95
    iget-object v10, v6, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 96
    #@60
    .line 97
    invoke-static {v10}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 98
    .line 99
    #@63
    .line 100
    iget-object v10, v10, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 101
    #@65
    .line 102
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v8

    #@69
    .line 106
    const-string v11, "Parameter array is too long; discarded. Value kind, name, array length"

    .line 107
    #@6b
    .line 108
    invoke-virtual {v10, v11, v5, p2, v8}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    .line 110
    #@6e
    .line 111
    const/16 v8, 0x11

    .line 112
    #@70
    .line 113
    if-eqz v4, :cond_4

    .line 114
    #@72
    .line 115
    move-object v4, p3

    #@73
    .line 116
    check-cast v4, [Landroid/os/Parcelable;

    .line 117
    #@75
    .line 118
    array-length v10, v4

    #@76
    .line 119
    if-le v10, v9, :cond_7

    .line 120
    #@78
    .line 121
    invoke-static {v4, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 122
    .line 123
    #@7b
    .line 124
    move-result-object v4

    #@7c
    .line 125
    check-cast v4, [Landroid/os/Parcelable;

    .line 126
    #@7e
    .line 127
    invoke-virtual {v3, p2, v4}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 128
    .line 129
    #@81
    .line 130
    goto :goto_2

    #@82
    .line 131
    :cond_4
    instance-of v4, p3, Ljava/util/ArrayList;

    .line 132
    #@84
    .line 133
    if-eqz v4, :cond_7

    .line 134
    #@86
    .line 135
    move-object v4, p3

    #@87
    .line 136
    check-cast v4, Ljava/util/ArrayList;

    .line 137
    #@89
    .line 138
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    #@8c
    .line 141
    move-result v10

    #@8d
    .line 142
    if-le v10, v9, :cond_7

    .line 143
    #@8f
    .line 144
    new-instance v10, Ljava/util/ArrayList;

    .line 145
    #@91
    .line 146
    invoke-virtual {v4, v7, v9}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 147
    .line 148
    #@94
    .line 149
    move-result-object v4

    #@95
    .line 150
    invoke-direct {v10, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 151
    .line 152
    #@98
    .line 153
    invoke-virtual {v3, p2, v10}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 154
    .line 155
    #@9b
    .line 156
    goto :goto_2

    #@9c
    .line 157
    :cond_5
    const/4 v8, 0x0

    #@9d
    .line 158
    goto :goto_2

    #@9e
    .line 159
    :cond_6
    const/16 v1, 0x15

    .line 160
    #@a0
    .line 161
    return v1

    #@a1
    .line 162
    :cond_7
    :goto_2
    invoke-static {p1}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 163
    .line 164
    #@a4
    .line 165
    move-result v3

    #@a5
    .line 166
    const/16 v4, 0x1f4

    .line 167
    #@a7
    .line 168
    if-nez v3, :cond_9

    .line 169
    #@a9
    .line 170
    invoke-static {p2}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 171
    .line 172
    #@ac
    .line 173
    move-result v3

    #@ad
    .line 174
    if-eqz v3, :cond_8

    .line 175
    #@af
    .line 176
    goto :goto_3

    #@b0
    .line 177
    :cond_8
    iget-object v3, v6, Lax/bd/d3;->Z:Lax/bd/l;

    .line 178
    #@b2
    .line 179
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    #@b5
    .line 182
    goto :goto_4

    #@b6
    .line 183
    :cond_9
    :goto_3
    iget-object v3, v6, Lax/bd/d3;->Z:Lax/bd/l;

    .line 184
    #@b8
    .line 185
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    #@bb
    .line 188
    const/16 v3, 0x100

    .line 189
    #@bd
    .line 190
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 191
    .line 192
    #@c0
    .line 193
    move-result v4

    #@c1
    .line 194
    :goto_4
    invoke-virtual {p0, v5, p2, v4, p3}, Lax/bd/j9;->t0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Z

    .line 195
    .line 196
    #@c4
    .line 197
    move-result v3

    #@c5
    .line 198
    if-eqz v3, :cond_a

    .line 199
    #@c7
    .line 200
    goto/16 :goto_8

    .line 201
    #@c9
    .line 202
    :cond_a
    if-eqz p7, :cond_11

    .line 203
    #@cb
    .line 204
    instance-of v3, p3, Landroid/os/Bundle;

    .line 205
    #@cd
    .line 206
    if-eqz v3, :cond_b

    .line 207
    #@cf
    .line 208
    move-object v3, p3

    #@d0
    .line 209
    check-cast v3, Landroid/os/Bundle;

    .line 210
    #@d2
    .line 211
    move-object v0, p0

    #@d3
    .line 212
    move-object v1, p1

    #@d4
    .line 213
    move-object v2, p2

    #@d5
    .line 214
    move-object/from16 v4, p5

    .line 215
    #@d7
    .line 216
    move/from16 v5, p6

    .line 217
    #@d9
    .line 218
    invoke-virtual/range {v0 .. v5}, Lax/bd/j9;->u0(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)V

    .line 219
    .line 220
    #@dc
    .line 221
    return v8

    #@dd
    .line 222
    :cond_b
    instance-of v0, p3, [Landroid/os/Parcelable;

    .line 223
    #@df
    .line 224
    if-eqz v0, :cond_d

    .line 225
    #@e1
    .line 226
    move-object v9, p3

    #@e2
    .line 227
    check-cast v9, [Landroid/os/Parcelable;

    .line 228
    #@e4
    .line 229
    array-length v10, v9

    #@e5
    .line 230
    :goto_5
    if-ge v7, v10, :cond_10

    .line 231
    #@e7
    .line 232
    aget-object v0, v9, v7

    .line 233
    #@e9
    .line 234
    instance-of v1, v0, Landroid/os/Bundle;

    .line 235
    #@eb
    .line 236
    if-nez v1, :cond_c

    .line 237
    #@ed
    .line 238
    iget-object v1, v6, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 239
    #@ef
    .line 240
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 241
    .line 242
    #@f2
    .line 243
    iget-object v1, v1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 244
    #@f4
    .line 245
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    #@f7
    .line 248
    move-result-object v0

    #@f8
    .line 249
    const-string v3, "All Parcelable[] elements must be of type Bundle. Value type, name"

    .line 250
    #@fa
    .line 251
    invoke-virtual {v1, v3, v0, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 252
    .line 253
    #@fd
    .line 254
    goto :goto_9

    #@fe
    .line 255
    :cond_c
    move-object v3, v0

    #@ff
    .line 256
    check-cast v3, Landroid/os/Bundle;

    .line 257
    #@101
    .line 258
    move-object v0, p0

    #@102
    .line 259
    move-object v1, p1

    #@103
    .line 260
    move-object v2, p2

    #@104
    .line 261
    move-object/from16 v4, p5

    .line 262
    #@106
    .line 263
    move/from16 v5, p6

    .line 264
    #@108
    .line 265
    invoke-virtual/range {v0 .. v5}, Lax/bd/j9;->u0(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)V

    .line 266
    .line 267
    #@10b
    .line 268
    add-int/lit8 v7, v7, 0x1

    .line 269
    #@10d
    .line 270
    goto :goto_5

    #@10e
    .line 271
    :cond_d
    instance-of v0, p3, Ljava/util/ArrayList;

    .line 272
    #@110
    .line 273
    if-eqz v0, :cond_11

    .line 274
    #@112
    .line 275
    move-object v9, p3

    #@113
    .line 276
    check-cast v9, Ljava/util/ArrayList;

    .line 277
    #@115
    .line 278
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 279
    .line 280
    #@118
    .line 281
    move-result v10

    #@119
    .line 282
    :goto_6
    if-ge v7, v10, :cond_10

    .line 283
    #@11b
    .line 284
    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 285
    .line 286
    #@11e
    .line 287
    move-result-object v0

    #@11f
    .line 288
    instance-of v1, v0, Landroid/os/Bundle;

    .line 289
    #@121
    .line 290
    if-nez v1, :cond_f

    .line 291
    #@123
    .line 292
    iget-object v1, v6, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 293
    #@125
    .line 294
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 295
    .line 296
    #@128
    .line 297
    iget-object v1, v1, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 298
    #@12a
    .line 299
    if-eqz v0, :cond_e

    .line 300
    #@12c
    .line 301
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    #@12f
    .line 304
    move-result-object v0

    #@130
    .line 305
    goto :goto_7

    #@131
    .line 306
    :cond_e
    const-string v0, "null"

    .line 307
    #@133
    .line 308
    :goto_7
    const-string v3, "All ArrayList elements must be of type Bundle. Value type, name"

    .line 309
    #@135
    .line 310
    invoke-virtual {v1, v3, v0, p2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 311
    .line 312
    #@138
    .line 313
    goto :goto_9

    #@139
    .line 314
    :cond_f
    move-object v3, v0

    #@13a
    .line 315
    check-cast v3, Landroid/os/Bundle;

    .line 316
    #@13c
    .line 317
    move-object v0, p0

    #@13d
    .line 318
    move-object v1, p1

    #@13e
    .line 319
    move-object v2, p2

    #@13f
    .line 320
    move-object/from16 v4, p5

    .line 321
    #@141
    .line 322
    move/from16 v5, p6

    .line 323
    #@143
    .line 324
    invoke-virtual/range {v0 .. v5}, Lax/bd/j9;->u0(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)V

    .line 325
    .line 326
    #@146
    .line 327
    add-int/lit8 v7, v7, 0x1

    .line 328
    #@148
    .line 329
    goto :goto_6

    #@149
    .line 330
    :cond_10
    :goto_8
    return v8

    #@14a
    .line 331
    :cond_11
    :goto_9
    const/4 v0, 0x4

    #@14b
    .line 332
    return v0
.end method

.method public final o0(Ljava/lang/String;)I
    .locals 4

    #@0
    .line 1
    const-string v0, "event"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, v0, p1}, Lax/bd/j9;->l0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    const/4 v2, 0x2

    #@7
    .line 8
    if-nez v1, :cond_0

    .line 9
    #@9
    .line 10
    return v2

    #@a
    .line 11
    :cond_0
    sget-object v1, Lax/bd/m4;->X:[Ljava/lang/String;

    .line 12
    #@c
    .line 13
    sget-object v3, Lax/bd/m4;->Y:[Ljava/lang/String;

    .line 14
    #@e
    .line 15
    invoke-virtual {p0, v0, v1, v3, p1}, Lax/bd/j9;->m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v1

    #@12
    .line 19
    if-nez v1, :cond_1

    .line 20
    #@14
    .line 21
    const/16 p1, 0xd

    .line 22
    #@16
    .line 23
    return p1

    #@17
    .line 24
    :cond_1
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 25
    #@19
    .line 26
    check-cast v1, Lax/bd/d3;

    .line 27
    #@1b
    .line 28
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 29
    #@1d
    .line 30
    const/16 v1, 0x28

    .line 31
    #@1f
    .line 32
    invoke-virtual {p0, v0, v1, p1}, Lax/bd/j9;->n0(Ljava/lang/String;ILjava/lang/String;)Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result p1

    #@23
    .line 36
    if-nez p1, :cond_2

    .line 37
    #@25
    .line 38
    return v2

    #@26
    .line 39
    :cond_2
    const/4 p1, 0x0

    #@27
    .line 40
    return p1
.end method

.method public final p(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    const-string v1, "_ev"

    .line 6
    #@6
    .line 7
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    const/16 v2, 0x100

    .line 12
    #@c
    .line 13
    const/4 v3, 0x1

    #@d
    .line 14
    const/16 v4, 0x1f4

    .line 15
    #@f
    .line 16
    if-eqz v1, :cond_0

    .line 17
    #@11
    .line 18
    iget-object p2, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 19
    #@13
    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    #@16
    .line 23
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    #@19
    .line 26
    move-result p2

    #@1a
    .line 27
    invoke-virtual {p0, p2, p1, v3, v3}, Lax/bd/j9;->e0(ILjava/lang/Object;ZZ)Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p1

    #@1e
    .line 31
    return-object p1

    #@1f
    .line 32
    :cond_0
    invoke-static {p2}, Lax/bd/j9;->I(Ljava/lang/String;)Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result p2

    #@23
    .line 36
    if-eqz p2, :cond_1

    .line 37
    #@25
    .line 38
    iget-object p2, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 39
    #@27
    .line 40
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v4

    #@2e
    .line 47
    goto :goto_0

    #@2f
    .line 48
    :cond_1
    iget-object p2, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 49
    #@31
    .line 50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    #@34
    .line 53
    :goto_0
    const/4 p2, 0x0

    #@35
    .line 54
    invoke-virtual {p0, v4, p1, p2, v3}, Lax/bd/j9;->e0(ILjava/lang/Object;ZZ)Ljava/lang/Object;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p1

    #@39
    .line 58
    return-object p1
.end method

.method public final p0(Ljava/lang/String;)I
    .locals 4

    #@0
    .line 1
    const-string v0, "user property"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, v0, p1}, Lax/bd/j9;->l0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    const/4 v2, 0x6

    #@7
    .line 8
    if-nez v1, :cond_0

    .line 9
    #@9
    .line 10
    return v2

    #@a
    .line 11
    :cond_0
    sget-object v1, Lax/bd/o4;->X:[Ljava/lang/String;

    .line 12
    #@c
    .line 13
    const/4 v3, 0x0

    #@d
    .line 14
    invoke-virtual {p0, v0, v1, v3, p1}, Lax/bd/j9;->m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v1

    #@11
    .line 18
    if-nez v1, :cond_1

    .line 19
    #@13
    .line 20
    const/16 p1, 0xf

    .line 21
    #@15
    .line 22
    return p1

    #@16
    .line 23
    :cond_1
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    check-cast v1, Lax/bd/d3;

    .line 26
    #@1a
    .line 27
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 28
    #@1c
    .line 29
    const/16 v1, 0x18

    .line 30
    #@1e
    .line 31
    invoke-virtual {p0, v0, v1, p1}, Lax/bd/j9;->n0(Ljava/lang/String;ILjava/lang/String;)Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result p1

    #@22
    .line 35
    if-nez p1, :cond_2

    .line 36
    #@24
    .line 37
    return v2

    #@25
    .line 38
    :cond_2
    const/4 p1, 0x0

    #@26
    .line 39
    return p1
.end method

.method public final q(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)Landroid/os/Bundle;
    .locals 18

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
    move-object/from16 v8, p2

    .line 6
    #@6
    .line 7
    move-object/from16 v5, p3

    .line 8
    #@8
    .line 9
    sget-object v2, Lax/bd/m4;->n0:[Ljava/lang/String;

    .line 10
    #@a
    .line 11
    invoke-static {v1, v2}, Lax/bd/j9;->J(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v7

    #@e
    .line 15
    const/4 v9, 0x0

    #@f
    .line 16
    if-eqz v8, :cond_f

    .line 17
    #@11
    .line 18
    new-instance v4, Landroid/os/Bundle;

    .line 19
    #@13
    .line 20
    invoke-direct {v4, v8}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    move-object v10, v2

    #@19
    .line 26
    check-cast v10, Lax/bd/d3;

    .line 27
    #@1b
    .line 28
    iget-object v2, v10, Lax/bd/d3;->Z:Lax/bd/l;

    .line 29
    #@1d
    .line 30
    iget-object v11, v10, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 31
    #@1f
    .line 32
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 33
    #@21
    .line 34
    check-cast v2, Lax/bd/d3;

    .line 35
    #@23
    .line 36
    iget-object v2, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 37
    #@25
    .line 38
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 39
    .line 40
    #@28
    .line 41
    const v3, 0xc02a560

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {v2, v3}, Lax/bd/j9;->P(I)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v2

    #@2f
    .line 48
    if-eqz v2, :cond_0

    .line 49
    #@31
    .line 50
    const/16 v2, 0x64

    .line 51
    #@33
    .line 52
    const/16 v12, 0x64

    .line 53
    #@35
    .line 54
    goto :goto_0

    #@36
    .line 55
    :cond_0
    const/16 v2, 0x19

    .line 56
    #@38
    .line 57
    const/16 v12, 0x19

    .line 58
    #@3a
    .line 59
    :goto_0
    new-instance v2, Ljava/util/TreeSet;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v8}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v3

    #@40
    .line 65
    invoke-direct {v2, v3}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 66
    .line 67
    #@43
    .line 68
    invoke-virtual {v2}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v13

    #@47
    .line 72
    const/4 v14, 0x0

    #@48
    .line 73
    const/4 v15, 0x0

    #@49
    .line 74
    const/16 v16, 0x0

    .line 75
    #@4b
    .line 76
    :goto_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    #@4e
    .line 79
    move-result v2

    #@4f
    .line 80
    if-eqz v2, :cond_e

    .line 81
    #@51
    .line 82
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object v2

    #@55
    .line 86
    check-cast v2, Ljava/lang/String;

    .line 87
    #@57
    .line 88
    if-eqz v5, :cond_2

    .line 89
    #@59
    .line 90
    invoke-interface {v5, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 91
    .line 92
    #@5c
    .line 93
    move-result v3

    #@5d
    .line 94
    if-nez v3, :cond_1

    .line 95
    #@5f
    .line 96
    goto :goto_2

    #@60
    .line 97
    :cond_1
    const/4 v3, 0x0

    #@61
    .line 98
    goto :goto_4

    #@62
    .line 99
    :cond_2
    :goto_2
    if-nez p4, :cond_3

    .line 100
    #@64
    .line 101
    invoke-virtual {v0, v2}, Lax/bd/j9;->q0(Ljava/lang/String;)I

    .line 102
    .line 103
    #@67
    .line 104
    move-result v3

    #@68
    .line 105
    goto :goto_3

    #@69
    .line 106
    :cond_3
    const/4 v3, 0x0

    #@6a
    .line 107
    :goto_3
    if-nez v3, :cond_4

    .line 108
    #@6c
    .line 109
    invoke-virtual {v0, v2}, Lax/bd/j9;->r0(Ljava/lang/String;)I

    .line 110
    .line 111
    #@6f
    .line 112
    move-result v3

    #@70
    .line 113
    :cond_4
    :goto_4
    if-eqz v3, :cond_7

    .line 114
    #@72
    .line 115
    const/4 v6, 0x3

    #@73
    .line 116
    if-ne v3, v6, :cond_5

    .line 117
    #@75
    .line 118
    move-object v6, v2

    #@76
    .line 119
    goto :goto_5

    #@77
    .line 120
    :cond_5
    move-object v6, v9

    #@78
    .line 121
    :goto_5
    invoke-virtual {v0, v4, v3, v2, v6}, Lax/bd/j9;->u(Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/Object;)V

    .line 122
    .line 123
    #@7b
    .line 124
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 125
    .line 126
    #@7e
    .line 127
    :cond_6
    :goto_6
    move-object/from16 v17, v9

    .line 128
    #@80
    .line 129
    goto/16 :goto_b

    .line 130
    #@82
    .line 131
    :cond_7
    invoke-virtual {v8, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object v3

    #@86
    .line 135
    move/from16 v6, p4

    .line 136
    #@88
    .line 137
    invoke-virtual/range {v0 .. v7}, Lax/bd/j9;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Landroid/os/Bundle;Ljava/util/List;ZZ)I

    .line 138
    .line 139
    #@8b
    .line 140
    move-result v3

    #@8c
    .line 141
    const/16 v5, 0x11

    .line 142
    #@8e
    .line 143
    if-ne v3, v5, :cond_8

    .line 144
    #@90
    .line 145
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 146
    #@92
    .line 147
    invoke-virtual {v0, v4, v5, v2, v3}, Lax/bd/j9;->u(Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/Object;)V

    .line 148
    .line 149
    #@95
    .line 150
    goto :goto_8

    #@96
    .line 151
    :cond_8
    if-eqz v3, :cond_a

    .line 152
    #@98
    .line 153
    const-string v5, "_ev"

    .line 154
    #@9a
    .line 155
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    #@9d
    .line 158
    move-result v5

    #@9e
    .line 159
    if-nez v5, :cond_a

    .line 160
    #@a0
    .line 161
    const/16 v5, 0x15

    .line 162
    #@a2
    .line 163
    if-ne v3, v5, :cond_9

    .line 164
    #@a4
    .line 165
    move-object v5, v1

    #@a5
    .line 166
    goto :goto_7

    #@a6
    .line 167
    :cond_9
    move-object v5, v2

    #@a7
    .line 168
    :goto_7
    invoke-virtual {v8, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 169
    .line 170
    #@aa
    .line 171
    move-result-object v6

    #@ab
    .line 172
    invoke-virtual {v0, v4, v3, v5, v6}, Lax/bd/j9;->u(Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/Object;)V

    .line 173
    .line 174
    #@ae
    .line 175
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 176
    .line 177
    #@b1
    .line 178
    goto :goto_6

    #@b2
    .line 179
    :cond_a
    :goto_8
    invoke-static {v2}, Lax/bd/j9;->i0(Ljava/lang/String;)Z

    .line 180
    .line 181
    #@b5
    .line 182
    move-result v3

    #@b6
    .line 183
    if-eqz v3, :cond_6

    .line 184
    #@b8
    .line 185
    add-int/lit8 v15, v15, 0x1

    .line 186
    #@ba
    .line 187
    if-le v15, v12, :cond_d

    .line 188
    #@bc
    .line 189
    iget-object v3, v10, Lax/bd/d3;->Z:Lax/bd/l;

    .line 190
    #@be
    .line 191
    sget-object v5, Lax/bd/a1;->g1:Lax/bd/z0;

    .line 192
    #@c0
    .line 193
    invoke-virtual {v3, v9, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 194
    .line 195
    #@c3
    .line 196
    move-result v3

    #@c4
    .line 197
    if-eqz v3, :cond_c

    .line 198
    #@c6
    .line 199
    if-nez v16, :cond_b

    .line 200
    #@c8
    .line 201
    goto :goto_9

    #@c9
    .line 202
    :cond_b
    move-object/from16 v17, v9

    .line 203
    #@cb
    .line 204
    goto :goto_a

    #@cc
    .line 205
    :cond_c
    :goto_9
    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 206
    .line 207
    #@cf
    .line 208
    move-result-object v3

    #@d0
    .line 209
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 210
    .line 211
    #@d3
    .line 212
    move-result v3

    #@d4
    .line 213
    new-instance v5, Ljava/lang/StringBuilder;

    .line 214
    #@d6
    .line 215
    add-int/lit8 v3, v3, 0x25

    .line 216
    #@d8
    .line 217
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 218
    .line 219
    #@db
    .line 220
    const-string v3, "Event can\'t contain more than "

    .line 221
    #@dd
    .line 222
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    #@e0
    .line 225
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    #@e3
    .line 228
    const-string v3, " params"

    .line 229
    #@e5
    .line 230
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    #@e8
    .line 233
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    #@eb
    .line 236
    move-result-object v3

    #@ec
    .line 237
    iget-object v5, v10, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 238
    #@ee
    .line 239
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 240
    .line 241
    #@f1
    .line 242
    iget-object v5, v5, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 243
    #@f3
    .line 244
    invoke-virtual {v11, v1}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 245
    .line 246
    #@f6
    .line 247
    move-result-object v6

    #@f7
    .line 248
    move-object/from16 v17, v9

    .line 249
    #@f9
    .line 250
    invoke-virtual {v11, v8}, Lax/bd/p1;->e(Landroid/os/Bundle;)Ljava/lang/String;

    .line 251
    .line 252
    #@fc
    .line 253
    move-result-object v9

    #@fd
    .line 254
    invoke-virtual {v5, v3, v6, v9}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 255
    .line 256
    #@100
    .line 257
    :goto_a
    const/4 v3, 0x5

    #@101
    .line 258
    invoke-static {v3, v4}, Lax/bd/j9;->d0(ILandroid/os/Bundle;)Z

    .line 259
    .line 260
    #@104
    .line 261
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 262
    .line 263
    #@107
    .line 264
    const/16 v16, 0x1

    .line 265
    #@109
    .line 266
    :goto_b
    move-object/from16 v5, p3

    .line 267
    #@10b
    .line 268
    move-object/from16 v9, v17

    .line 269
    #@10d
    .line 270
    goto/16 :goto_1

    .line 271
    #@10f
    .line 272
    :cond_d
    move-object/from16 v5, p3

    .line 273
    #@111
    .line 274
    goto/16 :goto_1

    .line 275
    #@113
    .line 276
    :cond_e
    return-object v4

    #@114
    .line 277
    :cond_f
    move-object/from16 v17, v9

    .line 278
    #@116
    .line 279
    return-object v17
.end method

.method public final q0(Ljava/lang/String;)I
    .locals 3

    #@0
    .line 1
    const-string v0, "event param"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, v0, p1}, Lax/bd/j9;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    const/4 v2, 0x3

    #@7
    .line 8
    if-nez v1, :cond_0

    .line 9
    #@9
    .line 10
    return v2

    #@a
    .line 11
    :cond_0
    const/4 v1, 0x0

    #@b
    .line 12
    invoke-virtual {p0, v0, v1, v1, p1}, Lax/bd/j9;->m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    if-nez v1, :cond_1

    .line 17
    #@11
    .line 18
    const/16 p1, 0xe

    .line 19
    #@13
    .line 20
    return p1

    #@14
    .line 21
    :cond_1
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    check-cast v1, Lax/bd/d3;

    .line 24
    #@18
    .line 25
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 26
    #@1a
    .line 27
    const/16 v1, 0x28

    .line 28
    #@1c
    .line 29
    invoke-virtual {p0, v0, v1, p1}, Lax/bd/j9;->n0(Ljava/lang/String;ILjava/lang/String;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result p1

    #@20
    .line 33
    if-nez p1, :cond_2

    .line 34
    #@22
    .line 35
    return v2

    #@23
    .line 36
    :cond_2
    const/4 p1, 0x0

    #@24
    .line 37
    return p1
.end method

.method public final r(Lax/bd/x1;I)V
    .locals 10

    #@0
    .line 1
    new-instance v0, Ljava/util/TreeSet;

    .line 2
    #@2
    .line 3
    iget-object v1, p1, Lax/bd/x1;->d:Landroid/os/Bundle;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v2

    #@8
    .line 9
    invoke-direct {v0, v2}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    const/4 v2, 0x0

    #@10
    .line 17
    const/4 v3, 0x0

    #@11
    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v4

    #@15
    .line 22
    if-eqz v4, :cond_3

    .line 23
    #@17
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v4

    #@1b
    .line 28
    check-cast v4, Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    invoke-static {v4}, Lax/bd/j9;->i0(Ljava/lang/String;)Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v5

    #@21
    .line 34
    if-eqz v5, :cond_0

    .line 35
    #@23
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    #@25
    .line 38
    if-le v2, p2, :cond_0

    .line 39
    #@27
    .line 40
    iget-object v5, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 41
    #@29
    .line 42
    check-cast v5, Lax/bd/d3;

    .line 43
    #@2b
    .line 44
    iget-object v6, v5, Lax/bd/d3;->Z:Lax/bd/l;

    .line 45
    #@2d
    .line 46
    iget-object v7, v5, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 47
    #@2f
    .line 48
    const/4 v8, 0x0

    #@30
    .line 49
    sget-object v9, Lax/bd/a1;->g1:Lax/bd/z0;

    .line 50
    #@32
    .line 51
    invoke-virtual {v6, v8, v9}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 52
    .line 53
    #@35
    .line 54
    move-result v6

    #@36
    .line 55
    if-eqz v6, :cond_1

    .line 56
    #@38
    .line 57
    if-nez v3, :cond_2

    .line 58
    #@3a
    .line 59
    :cond_1
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object v3

    #@3e
    .line 63
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    #@41
    .line 66
    move-result v3

    #@42
    .line 67
    new-instance v6, Ljava/lang/StringBuilder;

    .line 68
    #@44
    .line 69
    add-int/lit8 v3, v3, 0x25

    .line 70
    #@46
    .line 71
    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 72
    .line 73
    #@49
    .line 74
    const-string v3, "Event can\'t contain more than "

    .line 75
    #@4b
    .line 76
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    #@4e
    .line 79
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    #@51
    .line 82
    const-string v3, " params"

    .line 83
    #@53
    .line 84
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    #@56
    .line 87
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    #@59
    .line 90
    move-result-object v3

    #@5a
    .line 91
    iget-object v5, v5, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 92
    #@5c
    .line 93
    invoke-static {v5}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 94
    .line 95
    #@5f
    .line 96
    iget-object v5, v5, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 97
    #@61
    .line 98
    iget-object v6, p1, Lax/bd/x1;->a:Ljava/lang/String;

    .line 99
    #@63
    .line 100
    invoke-virtual {v7, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v6

    #@67
    .line 104
    invoke-virtual {v7, v1}, Lax/bd/p1;->e(Landroid/os/Bundle;)Ljava/lang/String;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v7

    #@6b
    .line 108
    invoke-virtual {v5, v3, v6, v7}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    .line 110
    #@6e
    .line 111
    const/4 v3, 0x5

    #@6f
    .line 112
    invoke-static {v3, v1}, Lax/bd/j9;->d0(ILandroid/os/Bundle;)Z

    .line 113
    .line 114
    #@72
    .line 115
    :cond_2
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 116
    .line 117
    #@75
    .line 118
    const/4 v3, 0x1

    #@76
    .line 119
    goto :goto_0

    #@77
    .line 120
    :cond_3
    return-void
.end method

.method public final r0(Ljava/lang/String;)I
    .locals 3

    #@0
    .line 1
    const-string v0, "event param"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, v0, p1}, Lax/bd/j9;->l0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v1

    #@6
    .line 7
    const/4 v2, 0x3

    #@7
    .line 8
    if-nez v1, :cond_0

    .line 9
    #@9
    .line 10
    return v2

    #@a
    .line 11
    :cond_0
    const/4 v1, 0x0

    #@b
    .line 12
    invoke-virtual {p0, v0, v1, v1, p1}, Lax/bd/j9;->m0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    if-nez v1, :cond_1

    .line 17
    #@11
    .line 18
    const/16 p1, 0xe

    .line 19
    #@13
    .line 20
    return p1

    #@14
    .line 21
    :cond_1
    iget-object v1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 22
    #@16
    .line 23
    check-cast v1, Lax/bd/d3;

    .line 24
    #@18
    .line 25
    iget-object v1, v1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 26
    #@1a
    .line 27
    const/16 v1, 0x28

    .line 28
    #@1c
    .line 29
    invoke-virtual {p0, v0, v1, p1}, Lax/bd/j9;->n0(Ljava/lang/String;ILjava/lang/String;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result p1

    #@20
    .line 33
    if-nez p1, :cond_2

    .line 34
    #@22
    .line 35
    return v2

    #@23
    .line 36
    :cond_2
    const/4 p1, 0x0

    #@24
    .line 37
    return p1
.end method

.method public final s([Landroid/os/Parcelable;I)V
    .locals 13

    #@0
    .line 1
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    #@3
    .line 4
    array-length v0, p1

    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    :goto_0
    if-ge v2, v0, :cond_4

    .line 8
    #@8
    .line 9
    aget-object v3, p1, v2

    .line 10
    #@a
    .line 11
    check-cast v3, Landroid/os/Bundle;

    .line 12
    #@c
    .line 13
    new-instance v4, Ljava/util/TreeSet;

    .line 14
    #@e
    .line 15
    invoke-virtual {v3}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v5

    #@12
    .line 19
    invoke-direct {v4, v5}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v4}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v4

    #@19
    .line 26
    const/4 v5, 0x0

    #@1a
    .line 27
    const/4 v6, 0x0

    #@1b
    .line 28
    :cond_0
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v7

    #@1f
    .line 32
    if-eqz v7, :cond_3

    .line 33
    #@21
    .line 34
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v7

    #@25
    .line 38
    check-cast v7, Ljava/lang/String;

    .line 39
    #@27
    .line 40
    invoke-static {v7}, Lax/bd/j9;->i0(Ljava/lang/String;)Z

    .line 41
    .line 42
    #@2a
    .line 43
    move-result v8

    #@2b
    .line 44
    if-eqz v8, :cond_0

    .line 45
    #@2d
    .line 46
    sget-object v8, Lax/bd/n4;->n0:[Ljava/lang/String;

    .line 47
    #@2f
    .line 48
    invoke-static {v7, v8}, Lax/bd/j9;->J(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 49
    .line 50
    #@32
    .line 51
    move-result v8

    #@33
    .line 52
    if-nez v8, :cond_0

    .line 53
    #@35
    .line 54
    add-int/lit8 v5, v5, 0x1

    .line 55
    #@37
    .line 56
    if-le v5, p2, :cond_0

    .line 57
    #@39
    .line 58
    iget-object v8, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 59
    #@3b
    .line 60
    check-cast v8, Lax/bd/d3;

    .line 61
    #@3d
    .line 62
    iget-object v9, v8, Lax/bd/d3;->Z:Lax/bd/l;

    .line 63
    #@3f
    .line 64
    iget-object v10, v8, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 65
    #@41
    .line 66
    const/4 v11, 0x0

    #@42
    .line 67
    sget-object v12, Lax/bd/a1;->g1:Lax/bd/z0;

    .line 68
    #@44
    .line 69
    invoke-virtual {v9, v11, v12}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 70
    .line 71
    #@47
    .line 72
    move-result v9

    #@48
    .line 73
    if-eqz v9, :cond_1

    .line 74
    #@4a
    .line 75
    if-nez v6, :cond_2

    .line 76
    #@4c
    .line 77
    :cond_1
    iget-object v6, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 78
    #@4e
    .line 79
    invoke-static {v6}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 80
    .line 81
    #@51
    .line 82
    iget-object v6, v6, Lax/bd/w1;->q0:Lax/bd/u1;

    .line 83
    #@53
    .line 84
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v8

    #@57
    .line 88
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 89
    .line 90
    #@5a
    .line 91
    move-result v8

    #@5b
    .line 92
    new-instance v9, Ljava/lang/StringBuilder;

    .line 93
    #@5d
    .line 94
    add-int/lit8 v8, v8, 0x3c

    .line 95
    #@5f
    .line 96
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 97
    .line 98
    #@62
    .line 99
    const-string v8, "Param can\'t contain more than "

    .line 100
    #@64
    .line 101
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    #@67
    .line 104
    invoke-virtual {v9, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    #@6a
    .line 107
    const-string v8, " item-scoped custom parameters"

    .line 108
    #@6c
    .line 109
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    #@6f
    .line 112
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object v8

    #@73
    .line 116
    invoke-virtual {v10, v7}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v9

    #@77
    .line 120
    invoke-virtual {v10, v3}, Lax/bd/p1;->e(Landroid/os/Bundle;)Ljava/lang/String;

    .line 121
    .line 122
    #@7a
    .line 123
    move-result-object v10

    #@7b
    .line 124
    invoke-virtual {v6, v8, v9, v10}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    #@7e
    .line 127
    :cond_2
    const/16 v6, 0x1c

    .line 128
    #@80
    .line 129
    invoke-static {v6, v3}, Lax/bd/j9;->d0(ILandroid/os/Bundle;)Z

    .line 130
    .line 131
    #@83
    .line 132
    invoke-virtual {v3, v7}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 133
    .line 134
    #@86
    .line 135
    const/4 v6, 0x1

    #@87
    .line 136
    goto :goto_1

    #@88
    .line 137
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 138
    #@8a
    .line 139
    goto/16 :goto_0

    .line 140
    #@8c
    .line 141
    :cond_4
    return-void
.end method

.method public final t(Landroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 4

    #@0
    .line 1
    if-nez p2, :cond_0

    .line 2
    #@2
    .line 3
    goto :goto_1

    #@3
    .line 4
    :cond_0
    invoke-virtual {p2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    #@e
    .line 15
    move-result v1

    #@f
    .line 16
    if-eqz v1, :cond_2

    .line 17
    #@11
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v1

    #@15
    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    #@17
    .line 24
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v2

    #@1b
    .line 28
    if-nez v2, :cond_1

    .line 29
    #@1d
    .line 30
    iget-object v2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 31
    #@1f
    .line 32
    check-cast v2, Lax/bd/d3;

    .line 33
    #@21
    .line 34
    iget-object v2, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 35
    #@23
    .line 36
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v3

    #@2a
    .line 43
    invoke-virtual {v2, p1, v1, v3}, Lax/bd/j9;->x(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_2
    :goto_1
    return-void
.end method

.method public final t0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Z
    .locals 2

    #@0
    .line 1
    if-nez p4, :cond_0

    .line 2
    #@2
    .line 3
    goto :goto_1

    #@3
    .line 4
    :cond_0
    instance-of v0, p4, Ljava/lang/Long;

    .line 5
    #@5
    .line 6
    if-nez v0, :cond_4

    .line 7
    #@7
    .line 8
    instance-of v0, p4, Ljava/lang/Float;

    .line 9
    #@9
    .line 10
    if-nez v0, :cond_4

    .line 11
    #@b
    .line 12
    instance-of v0, p4, Ljava/lang/Integer;

    .line 13
    #@d
    .line 14
    if-nez v0, :cond_4

    .line 15
    #@f
    .line 16
    instance-of v0, p4, Ljava/lang/Byte;

    .line 17
    #@11
    .line 18
    if-nez v0, :cond_4

    .line 19
    #@13
    .line 20
    instance-of v0, p4, Ljava/lang/Short;

    .line 21
    #@15
    .line 22
    if-nez v0, :cond_4

    .line 23
    #@17
    .line 24
    instance-of v0, p4, Ljava/lang/Boolean;

    .line 25
    #@19
    .line 26
    if-nez v0, :cond_4

    .line 27
    #@1b
    .line 28
    instance-of v0, p4, Ljava/lang/Double;

    .line 29
    #@1d
    .line 30
    if-eqz v0, :cond_1

    .line 31
    #@1f
    .line 32
    goto :goto_1

    #@20
    .line 33
    :cond_1
    instance-of v0, p4, Ljava/lang/String;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x0

    #@23
    .line 36
    if-nez v0, :cond_3

    .line 37
    #@25
    .line 38
    instance-of v0, p4, Ljava/lang/Character;

    .line 39
    #@27
    .line 40
    if-nez v0, :cond_3

    .line 41
    #@29
    .line 42
    instance-of v0, p4, Ljava/lang/CharSequence;

    .line 43
    #@2b
    .line 44
    if-eqz v0, :cond_2

    .line 45
    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_2
    return v1

    #@2f
    .line 48
    :cond_3
    :goto_0
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object p4

    #@33
    .line 52
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    #@36
    .line 55
    move-result v0

    #@37
    .line 56
    invoke-virtual {p4, v1, v0}, Ljava/lang/String;->codePointCount(II)I

    .line 57
    .line 58
    #@3a
    .line 59
    move-result v0

    #@3b
    .line 60
    if-le v0, p3, :cond_4

    .line 61
    #@3d
    .line 62
    iget-object p3, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 63
    #@3f
    .line 64
    check-cast p3, Lax/bd/d3;

    .line 65
    #@41
    .line 66
    iget-object p3, p3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 67
    #@43
    .line 68
    invoke-static {p3}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 69
    .line 70
    #@46
    .line 71
    iget-object p3, p3, Lax/bd/w1;->t0:Lax/bd/u1;

    .line 72
    #@48
    .line 73
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    #@4b
    .line 76
    move-result p4

    #@4c
    .line 77
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object p4

    #@50
    .line 81
    const-string v0, "Value is too long; discarded. Value kind, name, value length"

    .line 82
    #@52
    .line 83
    invoke-virtual {p3, v0, p1, p2, p4}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    #@55
    .line 86
    return v1

    #@56
    .line 87
    :cond_4
    :goto_1
    const/4 p1, 0x1

    #@57
    .line 88
    return p1
.end method

.method public final u(Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/Object;)V
    .locals 2

    #@0
    .line 1
    invoke-static {p2, p1}, Lax/bd/j9;->d0(ILandroid/os/Bundle;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p2

    #@4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    #@6
    .line 7
    iget-object p2, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast p2, Lax/bd/d3;

    .line 10
    #@a
    .line 11
    iget-object p2, p2, Lax/bd/d3;->Z:Lax/bd/l;

    .line 12
    #@c
    .line 13
    const/16 p2, 0x28

    .line 14
    #@e
    .line 15
    const/4 v0, 0x1

    #@f
    .line 16
    invoke-static {p3, p2, v0}, Lax/bd/j9;->n(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object p2

    #@13
    .line 20
    const-string p3, "_ev"

    .line 21
    #@15
    .line 22
    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    if-eqz p4, :cond_1

    .line 26
    #@1a
    .line 27
    instance-of p2, p4, Ljava/lang/String;

    .line 28
    #@1c
    .line 29
    if-nez p2, :cond_0

    .line 30
    #@1e
    .line 31
    instance-of p2, p4, Ljava/lang/CharSequence;

    .line 32
    #@20
    .line 33
    if-eqz p2, :cond_1

    .line 34
    #@22
    .line 35
    :cond_0
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object p2

    #@26
    .line 39
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    #@29
    .line 42
    move-result p2

    #@2a
    .line 43
    const-string p3, "_el"

    .line 44
    #@2c
    .line 45
    int-to-long v0, p2

    #@2d
    .line 46
    invoke-virtual {p1, p3, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 47
    .line 48
    #@30
    .line 49
    :cond_1
    return-void
.end method

.method public final u0(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)V
    .locals 18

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
    move-object/from16 v4, p3

    .line 6
    #@6
    .line 7
    move-object/from16 v5, p4

    .line 8
    #@8
    .line 9
    iget-object v2, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 10
    #@a
    .line 11
    move-object v8, v2

    #@b
    .line 12
    check-cast v8, Lax/bd/d3;

    .line 13
    #@d
    .line 14
    iget-object v2, v8, Lax/bd/d3;->Z:Lax/bd/l;

    .line 15
    #@f
    .line 16
    iget-object v9, v8, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 17
    #@11
    .line 18
    iget-object v10, v8, Lax/bd/d3;->s0:Lax/bd/p1;

    .line 19
    #@13
    .line 20
    iget-object v2, v2, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    check-cast v2, Lax/bd/d3;

    .line 23
    #@17
    .line 24
    iget-object v2, v2, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 25
    #@19
    .line 26
    invoke-static {v2}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    const v11, 0xdc64e60

    .
# ... truncated ...