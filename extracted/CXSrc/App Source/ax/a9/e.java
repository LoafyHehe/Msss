# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 9 registers

.class public final Lax/a9/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/a9/e;->a:Landroid/content/Context;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method private static b(Ljava/lang/String;)Lax/a9/b;
    .locals 3

    #@0
    .line 1
    const-string v0, "Unable to instantiate GlideModule implementation for "

    .line 2
    #@2
    .line 3
    :try_start_0
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2

    #@6
    .line 7
    const/4 v1, 0x0

    #@7
    .line 8
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    #@b
    .line 12
    instance-of v0, p0, Lax/a9/b;

    .line 13
    #@d
    .line 14
    if-eqz v0, :cond_0

    .line 15
    #@f
    .line 16
    check-cast p0, Lax/a9/b;

    .line 17
    #@11
    .line 18
    return-object p0

    #@12
    .line 19
    :cond_0
    const-string v0, "Expected instanceof GlideModule, but found: "

    .line 20
    #@14
    .line 21
    invoke-static {p0, v0}, Lax/ak/a;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-object v1

    #@18
    .line 25
    :catch_0
    move-exception v2

    #@19
    .line 26
    invoke-static {v0, p0, v2}, Lax/a9/d;->h(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-object v1

    #@1d
    .line 30
    :catch_1
    move-exception v2

    #@1e
    .line 31
    invoke-static {v0, p0, v2}, Lax/a9/d;->h(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    #@21
    .line 34
    return-object v1

    #@22
    .line 35
    :catch_2
    move-exception p0

    #@23
    .line 36
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 37
    #@25
    .line 38
    const-string v1, "Unable to find GlideModule implementation"

    .line 39
    #@27
    .line 40
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    #@2a
    .line 43
    throw v0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lax/a9/b;",
            ">;"
        }
    .end annotation

    #@0
    .line 1
    const-string v0, "Got app info metadata: "

    .line 2
    #@2
    .line 3
    const-string v1, "ManifestParser"

    .line 4
    #@4
    .line 5
    const/4 v2, 0x3

    #@5
    .line 6
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    #@8
    .line 9
    move-result v3

    #@9
    .line 10
    if-eqz v3, :cond_0

    .line 11
    #@b
    .line 12
    const-string v3, "Loading Glide modules"

    .line 13
    #@d
    .line 14
    invoke-static {v1, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    #@10
    .line 17
    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    .line 18
    #@12
    .line 19
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    #@15
    .line 22
    :try_start_0
    iget-object v4, p0, Lax/a9/e;->a:Landroid/content/Context;

    .line 23
    #@17
    .line 24
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v4

    #@1b
    .line 28
    iget-object v5, p0, Lax/a9/e;->a:Landroid/content/Context;

    .line 29
    #@1d
    .line 30
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v5

    #@21
    .line 34
    const/16 v6, 0x80

    .line 35
    #@23
    .line 36
    invoke-virtual {v4, v5, v6}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v4

    #@27
    .line 40
    iget-object v5, v4, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 41
    #@29
    .line 42
    if-nez v5, :cond_1

    .line 43
    #@2b
    .line 44
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v0

    #@2f
    .line 48
    if-eqz v0, :cond_5

    .line 49
    #@31
    .line 50
    const-string v0, "Got null app info metadata"

    .line 51
    #@33
    .line 52
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    #@36
    .line 55
    return-object v3

    #@37
    .line 56
    :catch_0
    move-exception v0

    #@38
    .line 57
    goto :goto_1

    #@39
    .line 58
    :cond_1
    const/4 v5, 0x2

    #@3a
    .line 59
    invoke-static {v1, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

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
    new-instance v5, Ljava/lang/StringBuilder;

    .line 66
    #@42
    .line 67
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    iget-object v0, v4, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 71
    #@47
    .line 72
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    #@4d
    .line 78
    move-result-object v0

    #@4e
    .line 79
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    #@51
    .line 82
    :cond_2
    iget-object v0, v4, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 83
    #@53
    .line 84
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v0

    #@57
    .line 88
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    #@5a
    .line 91
    move-result-object v0

    #@5b
    .line 92
    :cond_3
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    #@5e
    .line 95
    move-result v5

    #@5f
    .line 96
    if-eqz v5, :cond_4

    .line 97
    #@61
    .line 98
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object v5

    #@65
    .line 102
    check-cast v5, Ljava/lang/String;

    .line 103
    #@67
    .line 104
    const-string v6, "GlideModule"

    .line 105
    #@69
    .line 106
    iget-object v7, v4, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 107
    #@6b
    .line 108
    invoke-virtual {v7, v5}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v7

    #@6f
    .line 112
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    #@72
    .line 115
    move-result v6

    #@73
    .line 116
    if-eqz v6, :cond_3

    .line 117
    #@75
    .line 118
    invoke-static {v5}, Lax/a9/e;->b(Ljava/lang/String;)Lax/a9/b;

    .line 119
    .line 120
    #@78
    .line 121
    move-result-object v6

    #@79
    .line 122
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    #@7c
    .line 125
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 126
    .line 127
    #@7f
    .line 128
    move-result v6

    #@80
    .line 129
    if-eqz v6, :cond_3

    .line 130
    #@82
    .line 131
    new-instance v6, Ljava/lang/StringBuilder;

    .line 132
    #@84
    .line 133
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    #@87
    .line 136
    const-string v7, "Loaded Glide module: "

    .line 137
    #@89
    .line 138
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    #@8c
    .line 141
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    #@8f
    .line 144
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    #@92
    .line 147
    move-result-object v5

    #@93
    .line 148
    invoke-static {v1, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 149
    .line 150
    #@96
    .line 151
    goto :goto_0

    #@97
    .line 152
    :cond_4
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 153
    .line 154
    #@9a
    .line 155
    move-result v0

    #@9b
    .line 156
    if-eqz v0, :cond_5

    .line 157
    #@9d
    .line 158
    const-string v0, "Finished loading Glide modules"

    .line 159
    #@9f
    .line 160
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 161
    .line 162
    #@a2
    .line 163
    :cond_5
    return-object v3

    #@a3
    .line 164
    :goto_1
    const-string v1, "Unable to find metadata to parse GlideModules"

    .line 165
    #@a5
    .line 166
    invoke-static {v1, v0}, Lax/au/b;->s(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 167
    .line 168
    #@a8
    .line 169
    const/4 v0, 0x0

    #@a9
    .line 170
    return-object v0
.end method
