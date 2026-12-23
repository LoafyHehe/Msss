# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 10 methods • 0 annotations • max 18 registers

.class public Lax/bc/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Ljava/lang/String;

.field public static final b:Landroid/content/ComponentName;

.field public static final c:Lax/lc/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    const-string v0, "com.google.work"

    .line 2
    #@2
    .line 3
    const-string v1, "cn.google"

    .line 4
    #@4
    .line 5
    const-string v2, "com.google"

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
    sput-object v0, Lax/bc/h;->a:[Ljava/lang/String;

    .line 12
    #@c
    .line 13
    new-instance v0, Landroid/content/ComponentName;

    .line 14
    #@e
    .line 15
    const-string v1, "com.google.android.gms"

    .line 16
    #@10
    .line 17
    const-string v2, "com.google.android.gms.auth.GetToken"

    .line 18
    #@12
    .line 19
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    #@15
    .line 22
    sput-object v0, Lax/bc/h;->b:Landroid/content/ComponentName;

    .line 23
    #@17
    .line 24
    const-string v0, "GoogleAuthUtil"

    .line 25
    #@19
    .line 26
    filled-new-array {v0}, [Ljava/lang/String;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v0

    #@1d
    .line 30
    new-instance v1, Lax/lc/a;

    .line 31
    #@1f
    .line 32
    const-string v2, "Auth"

    .line 33
    #@21
    .line 34
    invoke-direct {v1, v2, v0}, Lax/lc/a;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 35
    .line 36
    #@24
    .line 37
    sput-object v1, Lax/bc/h;->c:Lax/lc/a;

    .line 38
    #@26
    .line 39
    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lax/bc/a;,
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    const-string v0, "Calling this from your main thread can lead to deadlock"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->f(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-static {p0}, Lax/bc/h;->f(Landroid/content/Context;)V

    .line 7
    .line 8
    #@8
    .line 9
    new-instance v0, Landroid/os/Bundle;

    .line 10
    #@a
    .line 11
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-static {p0, v0}, Lax/bc/h;->g(Landroid/content/Context;Landroid/os/Bundle;)V

    .line 15
    .line 16
    #@10
    .line 17
    invoke-static {p0}, Lax/sc/e0;->c(Landroid/content/Context;)V

    .line 18
    .line 19
    #@13
    .line 20
    sget-object v1, Lax/sc/b4;->X:Lax/sc/b4;

    .line 21
    #@15
    .line 22
    iget-object v1, v1, Lax/sc/b4;->q:Lax/sc/j0;

    .line 23
    #@17
    .line 24
    invoke-interface {v1}, Lax/sc/j0;->a()Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v1

    #@1b
    .line 28
    check-cast v1, Lax/sc/c4;

    .line 29
    #@1d
    .line 30
    invoke-interface {v1}, Lax/sc/c4;->d()Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v1

    #@21
    .line 34
    if-eqz v1, :cond_0

    .line 35
    #@23
    .line 36
    invoke-static {p0}, Lax/bc/h;->i(Landroid/content/Context;)Z

    .line 37
    .line 38
    #@26
    .line 39
    move-result v1

    #@27
    .line 40
    if-eqz v1, :cond_0

    .line 41
    #@29
    .line 42
    new-instance v1, Lax/sc/b;

    .line 43
    #@2b
    .line 44
    sget-object v2, Lax/sc/b;->k:Lax/gc/a;

    .line 45
    #@2d
    .line 46
    sget-object v3, Lax/gc/a$d;->c:Lax/gc/a$d$c;

    .line 47
    #@2f
    .line 48
    sget-object v4, Lax/gc/c$a;->c:Lax/gc/c$a;

    .line 49
    #@31
    .line 50
    invoke-direct {v1, p0, v2, v3, v4}, Lax/gc/c;-><init>(Landroid/content/Context;Lax/gc/a;Lax/gc/a$d;Lax/gc/c$a;)V

    .line 51
    .line 52
    #@34
    .line 53
    new-instance v2, Lax/sc/f;

    .line 54
    #@36
    .line 55
    invoke-direct {v2}, Lax/sc/f;-><init>()V

    .line 56
    .line 57
    #@39
    .line 58
    iput-object p1, v2, Lax/sc/f;->X:Ljava/lang/String;

    .line 59
    #@3b
    .line 60
    new-instance v3, Lax/hc/k$a;

    .line 61
    #@3d
    .line 62
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    #@40
    .line 65
    const/4 v4, 0x1

    #@41
    .line 66
    iput-boolean v4, v3, Lax/hc/k$a;->b:Z

    .line 67
    #@43
    .line 68
    const/4 v5, 0x0

    #@44
    .line 69
    iput-short v5, v3, Lax/hc/k$a;->d:S

    .line 70
    #@46
    .line 71
    new-array v6, v4, [Lax/fc/e;

    .line 72
    #@48
    .line 73
    sget-object v7, Lax/bc/d;->c:Lax/fc/e;

    .line 74
    #@4a
    .line 75
    aput-object v7, v6, v5

    .line 76
    #@4c
    .line 77
    iput-object v6, v3, Lax/hc/k$a;->c:[Lax/fc/e;

    .line 78
    #@4e
    .line 79
    new-instance v6, Lax/bd/x8;

    .line 80
    #@50
    .line 81
    invoke-direct {v6, v1, v2}, Lax/bd/x8;-><init>(Lax/sc/b;Lax/sc/f;)V

    .line 82
    .line 83
    #@53
    .line 84
    iput-object v6, v3, Lax/hc/k$a;->a:Lax/hc/i;

    .line 85
    #@55
    .line 86
    const/16 v2, 0x5e9

    .line 87
    #@57
    .line 88
    iput-short v2, v3, Lax/hc/k$a;->d:S

    .line 89
    #@59
    .line 90
    invoke-virtual {v3}, Lax/hc/k$a;->a()Lax/hc/i0;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v2

    #@5d
    .line 94
    invoke-virtual {v1, v4, v2}, Lax/gc/c;->b(ILax/hc/i0;)Lax/fd/c0;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v1

    #@61
    .line 98
    const-string v2, "clear token"

    .line 99
    #@63
    .line 100
    :try_start_0
    invoke-static {v1, v2}, Lax/bc/h;->e(Lax/fd/c0;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catch Lax/gc/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    #@66
    .line 103
    return-void

    #@67
    .line 104
    :catch_0
    move-exception v1

    #@68
    .line 105
    invoke-static {v1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object v1

    #@6c
    .line 109
    const/4 v3, 0x2

    #@6d
    .line 110
    new-array v3, v3, [Ljava/lang/Object;

    .line 111
    #@6f
    .line 112
    aput-object v2, v3, v5

    .line 113
    #@71
    .line 114
    aput-object v1, v3, v4

    .line 115
    #@73
    .line 116
    const-string v1, "%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s"

    .line 117
    #@75
    .line 118
    sget-object v2, Lax/bc/h;->c:Lax/lc/a;

    .line 119
    #@77
    .line 120
    invoke-virtual {v2, v1, v3}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 121
    .line 122
    #@7a
    .line 123
    :cond_0
    new-instance v1, Lax/bc/f;

    .line 124
    #@7c
    .line 125
    invoke-direct {v1, v0, p1}, Lax/bc/f;-><init>(Landroid/os/Bundle;Ljava/lang/String;)V

    .line 126
    .line 127
    #@7f
    .line 128
    sget-object p1, Lax/bc/h;->b:Landroid/content/ComponentName;

    .line 129
    #@81
    .line 130
    invoke-static {p0, p1, v1}, Lax/bc/h;->d(Landroid/content/Context;Landroid/content/ComponentName;Lax/bc/g;)Ljava/lang/Object;

    .line 131
    .line 132
    #@84
    .line 133
    return-void
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/google/android/gms/auth/UserRecoverableAuthException;,
            Lax/bc/a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/bc/h;->c:Lax/lc/a;

    .line 2
    #@2
    .line 3
    new-instance v1, Landroid/accounts/Account;

    .line 4
    #@4
    .line 5
    const-string v2, "com.google"

    .line 6
    #@6
    .line 7
    invoke-direct {v1, p1, v2}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    #@9
    .line 10
    new-instance p1, Landroid/os/Bundle;

    .line 11
    #@b
    .line 12
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-static {v1}, Lax/bc/h;->h(Landroid/accounts/Account;)V

    .line 16
    .line 17
    #@11
    .line 18
    const-string v2, "Calling this from your main thread can lead to deadlock"

    .line 19
    #@13
    .line 20
    invoke-static {v2}, Lax/ic/k;->f(Ljava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    const-string v2, "Scope cannot be empty or null."

    .line 24
    #@18
    .line 25
    invoke-static {p2, v2}, Lax/ic/k;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-static {v1}, Lax/bc/h;->h(Landroid/accounts/Account;)V

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-static {p0}, Lax/bc/h;->f(Landroid/content/Context;)V

    .line 32
    .line 33
    #@21
    .line 34
    new-instance v2, Landroid/os/Bundle;

    .line 35
    #@23
    .line 36
    invoke-direct {v2, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-static {p0, v2}, Lax/bc/h;->g(Landroid/content/Context;Landroid/os/Bundle;)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-static {p0}, Lax/sc/e0;->c(Landroid/content/Context;)V

    .line 43
    .line 44
    #@2c
    .line 45
    sget-object p1, Lax/sc/b4;->X:Lax/sc/b4;

    .line 46
    #@2e
    .line 47
    iget-object p1, p1, Lax/sc/b4;->q:Lax/sc/j0;

    .line 48
    #@30
    .line 49
    invoke-interface {p1}, Lax/sc/j0;->a()Ljava/lang/Object;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object p1

    #@34
    .line 53
    check-cast p1, Lax/sc/c4;

    .line 54
    #@36
    .line 55
    invoke-interface {p1}, Lax/sc/c4;->d()Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result p1

    #@3a
    .line 59
    if-eqz p1, :cond_1

    .line 60
    #@3c
    .line 61
    invoke-static {p0}, Lax/bc/h;->i(Landroid/content/Context;)Z

    .line 62
    .line 63
    #@3f
    .line 64
    move-result p1

    #@40
    .line 65
    if-eqz p1, :cond_1

    .line 66
    #@42
    .line 67
    new-instance p1, Lax/sc/b;

    .line 68
    #@44
    .line 69
    sget-object v3, Lax/sc/b;->k:Lax/gc/a;

    .line 70
    #@46
    .line 71
    sget-object v4, Lax/gc/a$d;->c:Lax/gc/a$d$c;

    .line 72
    #@48
    .line 73
    sget-object v5, Lax/gc/c$a;->c:Lax/gc/c$a;

    .line 74
    #@4a
    .line 75
    invoke-direct {p1, p0, v3, v4, v5}, Lax/gc/c;-><init>(Landroid/content/Context;Lax/gc/a;Lax/gc/a$d;Lax/gc/c$a;)V

    .line 76
    .line 77
    #@4d
    .line 78
    const-string v3, "Scope cannot be null!"

    .line 79
    #@4f
    .line 80
    invoke-static {p2, v3}, Lax/ic/k;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    new-instance v3, Lax/hc/k$a;

    .line 84
    #@54
    .line 85
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    #@57
    .line 88
    const/4 v4, 0x1

    #@58
    .line 89
    iput-boolean v4, v3, Lax/hc/k$a;->b:Z

    .line 90
    #@5a
    .line 91
    const/4 v5, 0x0

    #@5b
    .line 92
    iput-short v5, v3, Lax/hc/k$a;->d:S

    .line 93
    #@5d
    .line 94
    new-array v6, v4, [Lax/fc/e;

    .line 95
    #@5f
    .line 96
    sget-object v7, Lax/bc/d;->c:Lax/fc/e;

    .line 97
    #@61
    .line 98
    aput-object v7, v6, v5

    .line 99
    #@63
    .line 100
    iput-object v6, v3, Lax/hc/k$a;->c:[Lax/fc/e;

    .line 101
    #@65
    .line 102
    new-instance v6, Lax/sc/h4;

    .line 103
    #@67
    .line 104
    invoke-direct {v6, p1, v1, p2, v2}, Lax/sc/h4;-><init>(Lax/sc/b;Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 105
    .line 106
    #@6a
    .line 107
    iput-object v6, v3, Lax/hc/k$a;->a:Lax/hc/i;

    .line 108
    #@6c
    .line 109
    const/16 v6, 0x5e8

    .line 110
    #@6e
    .line 111
    iput-short v6, v3, Lax/hc/k$a;->d:S

    .line 112
    #@70
    .line 113
    invoke-virtual {v3}, Lax/hc/k$a;->a()Lax/hc/i0;

    .line 114
    .line 115
    #@73
    .line 116
    move-result-object v3

    #@74
    .line 117
    invoke-virtual {p1, v4, v3}, Lax/gc/c;->b(ILax/hc/i0;)Lax/fd/c0;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object p1

    #@78
    .line 121
    const-string v3, "token retrieval"

    .line 122
    #@7a
    .line 123
    :try_start_0
    invoke-static {p1, v3}, Lax/bc/h;->e(Lax/fd/c0;Ljava/lang/String;)Ljava/lang/Object;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object p1

    #@7e
    .line 127
    check-cast p1, Landroid/os/Bundle;

    .line 128
    #@80
    .line 129
    if-eqz p1, :cond_0

    .line 130
    #@82
    .line 131
    invoke-static {p0, p1}, Lax/bc/h;->c(Landroid/content/Context;Landroid/os/Bundle;)Lcom/google/android/gms/auth/TokenData;

    .line 132
    .line 133
    #@85
    .line 134
    move-result-object p0

    #@86
    .line 135
    goto :goto_1

    #@87
    .line 136
    :catch_0
    move-exception p1

    #@88
    .line 137
    goto :goto_0

    #@89
    .line 138
    :cond_0
    const-string p1, "Service call returned null."

    .line 139
    #@8b
    .line 140
    new-array v6, v5, [Ljava/lang/Object;

    .line 141
    #@8d
    .line 142
    invoke-virtual {v0, p1, v6}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 143
    .line 144
    #@90
    .line 145
    new-instance p1, Ljava/io/IOException;

    .line 146
    #@92
    .line 147
    const-string v6, "Service unavailable."

    .line 148
    #@94
    .line 149
    invoke-direct {p1, v6}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    #@97
    .line 152
    throw p1
    :try_end_0
    .catch Lax/gc/b; {:try_start_0 .. :try_end_0} :catch_0

    #@98
    .line 153
    :goto_0
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object p1

    #@9c
    .line 157
    const/4 v6, 0x2

    #@9d
    .line 158
    new-array v6, v6, [Ljava/lang/Object;

    .line 159
    #@9f
    .line 160
    aput-object v3, v6, v5

    .line 161
    #@a1
    .line 162
    aput-object p1, v6, v4

    .line 163
    #@a3
    .line 164
    const-string p1, "%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s"

    .line 165
    #@a5
    .line 166
    invoke-virtual {v0, p1, v6}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 167
    .line 168
    #@a8
    .line 169
    :cond_1
    new-instance p1, Lax/bc/e;

    .line 170
    #@aa
    .line 171
    invoke-direct {p1, v1, p2, v2, p0}, Lax/bc/e;-><init>(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;Landroid/content/Context;)V

    .line 172
    .line 173
    #@ad
    .line 174
    sget-object p2, Lax/bc/h;->b:Landroid/content/ComponentName;

    .line 175
    #@af
    .line 176
    invoke-static {p0, p2, p1}, Lax/bc/h;->d(Landroid/content/Context;Landroid/content/ComponentName;Lax/bc/g;)Ljava/lang/Object;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object p0

    #@b3
    .line 180
    check-cast p0, Lcom/google/android/gms/auth/TokenData;

    .line 181
    #@b5
    .line 182
    :goto_1
    iget-object p0, p0, Lcom/google/android/gms/auth/TokenData;->X:Ljava/lang/String;

    .line 183
    #@b7
    .line 184
    return-object p0
.end method

.method public static c(Landroid/content/Context;Landroid/os/Bundle;)Lcom/google/android/gms/auth/TokenData;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lax/bc/a;,
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    move-object/from16 v0, p1

    .line 2
    #@2
    .line 3
    const-class v1, Lcom/google/android/gms/auth/TokenData;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    #@a
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 12
    .line 13
    #@d
    .line 14
    :cond_0
    const-string v2, "tokenDetails"

    .line 15
    #@f
    .line 16
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v2

    #@13
    .line 20
    const/4 v3, 0x0

    #@14
    .line 21
    if-nez v2, :cond_1

    .line 22
    #@16
    .line 23
    move-object v1, v3

    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :cond_1
    if-eqz v1, :cond_2

    .line 26
    #@1a
    .line 27
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 28
    .line 29
    #@1d
    .line 30
    :cond_2
    const-string v1, "TokenData"

    .line 31
    #@1f
    .line 32
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v1

    #@23
    .line 36
    check-cast v1, Lcom/google/android/gms/auth/TokenData;

    .line 37
    #@25
    .line 38
    :goto_0
    if-eqz v1, :cond_3

    .line 39
    #@27
    .line 40
    return-object v1

    #@28
    .line 41
    :cond_3
    const-string v1, "Error"

    .line 42
    #@2a
    .line 43
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v1

    #@2e
    .line 47
    const-string v2, "userRecoveryIntent"

    .line 48
    #@30
    .line 49
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v2

    #@34
    .line 53
    check-cast v2, Landroid/content/Intent;

    .line 54
    #@36
    .line 55
    const-string v4, "userRecoveryPendingIntent"

    .line 56
    #@38
    .line 57
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v0

    #@3c
    .line 61
    check-cast v0, Landroid/app/PendingIntent;

    .line 62
    #@3e
    .line 63
    const/16 v4, 0x3d

    .line 64
    #@40
    .line 65
    new-array v5, v4, [I

    .line 66
    #@42
    .line 67
    sget-object v6, Lax/n1/t;->a:[I

    .line 68
    #@44
    .line 69
    const/4 v7, 0x0

    #@45
    .line 70
    invoke-static {v6, v7, v5, v7, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 71
    .line 72
    #@48
    .line 73
    array-length v4, v5

    #@49
    .line 74
    const/4 v6, 0x0

    #@4a
    .line 75
    :goto_1
    const-string v8, "BAD_REQUEST"

    .line 76
    #@4c
    .line 77
    const-string v9, "INVALID_SCOPE"

    .line 78
    #@4e
    .line 79
    const-string v10, "RESTRICTED_CLIENT"

    .line 80
    #@50
    .line 81
    const-string v11, "INVALID_AUDIENCE"

    .line 82
    #@52
    .line 83
    const-string v12, "UNREGISTERED_ON_API_CONSOLE"

    .line 84
    #@54
    .line 85
    const-string v13, "ALREADY_HAS_GMAIL"

    .line 86
    #@56
    .line 87
    if-ge v6, v4, :cond_5

    .line 88
    #@58
    .line 89
    aget v14, v5, v6

    .line 90
    #@5a
    .line 91
    packed-switch v14, :pswitch_data_0

    .line 92
    .line 93
    #@5d
    .line 94
    throw v3

    #@5e
    .line 95
    :pswitch_0
    const-string v15, "AppSuspended"

    .line 96
    #@60
    .line 97
    goto/16 :goto_2

    .line 98
    #@62
    .line 99
    :pswitch_1
    const-string v15, "AccountNotPresent"

    .line 100
    #@64
    .line 101
    goto/16 :goto_2

    .line 102
    #@66
    .line 103
    :pswitch_2
    const-string v15, "AuthBindingError"

    .line 104
    #@68
    .line 105
    goto/16 :goto_2

    .line 106
    #@6a
    .line 107
    :pswitch_3
    const-string v15, "AuthSecurityError"

    .line 108
    #@6c
    .line 109
    goto/16 :goto_2

    .line 110
    #@6e
    .line 111
    :pswitch_4
    const-string v15, "ProfileUpgradeError"

    .line 112
    #@70
    .line 113
    goto/16 :goto_2

    .line 114
    #@72
    .line 115
    :pswitch_5
    const-string v15, "GPlusInterstitial"

    .line 116
    #@74
    .line 117
    goto/16 :goto_2

    .line 118
    #@76
    .line 119
    :pswitch_6
    const-string v15, "GPlusInvalidChar"

    .line 120
    #@78
    .line 121
    goto/16 :goto_2

    .line 122
    #@7a
    .line 123
    :pswitch_7
    const-string v15, "GPlusNickname"

    .line 124
    #@7c
    .line 125
    goto/16 :goto_2

    .line 126
    #@7e
    .line 127
    :pswitch_8
    const-string v15, "GPlusOther"

    .line 128
    #@80
    .line 129
    goto/16 :goto_2

    .line 130
    #@82
    .line 131
    :pswitch_9
    const-string v15, "UsernameUnavailable"

    .line 132
    #@84
    .line 133
    goto/16 :goto_2

    .line 134
    #@86
    .line 135
    :pswitch_a
    const-string v15, "ServerError"

    .line 136
    #@88
    .line 137
    goto/16 :goto_2

    .line 138
    #@8a
    .line 139
    :pswitch_b
    const-string v15, "RequestDenied"

    .line 140
    #@8c
    .line 141
    goto/16 :goto_2

    .line 142
    #@8e
    .line 143
    :pswitch_c
    const-string v15, "NoGmail"

    .line 144
    #@90
    .line 145
    goto/16 :goto_2

    .line 146
    #@92
    .line 147
    :pswitch_d
    const-string v15, "NotLoggedIn"

    .line 148
    #@94
    .line 149
    goto/16 :goto_2

    .line 150
    #@96
    .line 151
    :pswitch_e
    const-string v15, "LoginFail"

    .line 152
    #@98
    .line 153
    goto/16 :goto_2

    .line 154
    #@9a
    .line 155
    :pswitch_f
    const-string v15, "ExistingUsername"

    .line 156
    #@9c
    .line 157
    goto/16 :goto_2

    .line 158
    #@9e
    .line 159
    :pswitch_10
    const-string v15, "DeletedGmail"

    .line 160
    #@a0
    .line 161
    goto/16 :goto_2

    .line 162
    #@a2
    .line 163
    :pswitch_11
    const-string v15, "BadUsername"

    .line 164
    #@a4
    .line 165
    goto/16 :goto_2

    .line 166
    #@a6
    .line 167
    :pswitch_12
    const-string v15, "BadRequest"

    .line 168
    #@a8
    .line 169
    goto/16 :goto_2

    .line 170
    #@aa
    .line 171
    :pswitch_13
    const-string v15, "WeakPassword"

    .line 172
    #@ac
    .line 173
    goto/16 :goto_2

    .line 174
    #@ae
    .line 175
    :pswitch_14
    move-object v15, v13

    #@af
    .line 176
    goto/16 :goto_2

    .line 177
    #@b1
    .line 178
    :pswitch_15
    const-string v15, "DeviceManagementRequiredOrSyncDisabled"

    .line 179
    #@b3
    .line 180
    goto/16 :goto_2

    .line 181
    #@b5
    .line 182
    :pswitch_16
    const-string v15, "DeviceManagementRequired"

    .line 183
    #@b7
    .line 184
    goto/16 :goto_2

    .line 185
    #@b9
    .line 186
    :pswitch_17
    const-string v15, "DeviceManagementScreenlockRequired"

    .line 187
    #@bb
    .line 188
    goto/16 :goto_2

    .line 189
    #@bd
    .line 190
    :pswitch_18
    const-string v15, "DeviceManagementDeactivated"

    .line 191
    #@bf
    .line 192
    goto/16 :goto_2

    .line 193
    #@c1
    .line 194
    :pswitch_19
    const-string v15, "DeviceManagementStaleSyncRequired"

    .line 195
    #@c3
    .line 196
    goto/16 :goto_2

    .line 197
    #@c5
    .line 198
    :pswitch_1a
    const-string v15, "DeviceManagementAdminPendingApproval"

    .line 199
    #@c7
    .line 200
    goto/16 :goto_2

    .line 201
    #@c9
    .line 202
    :pswitch_1b
    const-string v15, "DeviceManagementAdminBlocked"

    .line 203
    #@cb
    .line 204
    goto/16 :goto_2

    .line 205
    #@cd
    .line 206
    :pswitch_1c
    const-string v15, "DeviceManagementSyncDisabled"

    .line 207
    #@cf
    .line 208
    goto/16 :goto_2

    .line 209
    #@d1
    .line 210
    :pswitch_1d
    const-string v15, "DeviceManagementInternalError"

    .line 211
    #@d3
    .line 212
    goto/16 :goto_2

    .line 213
    #@d5
    .line 214
    :pswitch_1e
    const-string v15, "ThirdPartyDeviceManagementRequired"

    .line 215
    #@d7
    .line 216
    goto/16 :goto_2

    .line 217
    #@d9
    .line 218
    :pswitch_1f
    move-object v15, v12

    #@da
    .line 219
    goto/16 :goto_2

    .line 220
    #@dc
    .line 221
    :pswitch_20
    move-object v15, v11

    #@dd
    .line 222
    goto/16 :goto_2

    .line 223
    #@df
    .line 224
    :pswitch_21
    move-object v15, v10

    #@e0
    .line 225
    goto/16 :goto_2

    .line 226
    #@e2
    .line 227
    :pswitch_22
    const-string v15, "PermissionDenied"

    .line 228
    #@e4
    .line 229
    goto/16 :goto_2

    .line 230
    #@e6
    .line 231
    :pswitch_23
    const-string v15, "UserCancel"

    .line 232
    #@e8
    .line 233
    goto :goto_2

    #@e9
    .line 234
    :pswitch_24
    move-object v15, v9

    #@ea
    .line 235
    goto :goto_2

    #@eb
    .line 236
    :pswitch_25
    const-string v15, "NeedRemoteConsent"

    .line 237
    #@ed
    .line 238
    goto :goto_2

    #@ee
    .line 239
    :pswitch_26
    const-string v15, "NeedPermission"

    .line 240
    #@f0
    .line 241
    goto :goto_2

    #@f1
    .line 242
    :pswitch_27
    const-string v15, "ChallengeRequired"

    .line 243
    #@f3
    .line 244
    goto :goto_2

    #@f4
    .line 245
    :pswitch_28
    const-string v15, "ServiceDisabled"

    .line 246
    #@f6
    .line 247
    goto :goto_2

    #@f7
    .line 248
    :pswitch_29
    const-string v15, "AccountDeleted"

    .line 249
    #@f9
    .line 250
    goto :goto_2

    #@fa
    .line 251
    :pswitch_2a
    const-string v15, "CaptchaRequired"

    .line 252
    #@fc
    .line 253
    goto :goto_2

    #@fd
    .line 254
    :pswitch_2b
    const-string v15, "AccountDisabled"

    .line 255
    #@ff
    .line 256
    goto :goto_2

    #@100
    .line 257
    :pswitch_2c
    const-string v15, "TermsNotAgreed"

    .line 258
    #@102
    .line 259
    goto :goto_2

    #@103
    .line 260
    :pswitch_2d
    const-string v15, "NotVerified"

    .line 261
    #@105
    .line 262
    goto :goto_2

    #@106
    .line 263
    :pswitch_2e
    const-string v15, "Unknown"

    .line 264
    #@108
    .line 265
    goto :goto_2

    #@109
    .line 266
    :pswitch_2f
    const-string v15, "NeedsBrowser"

    .line 267
    #@10b
    .line 268
    goto :goto_2

    #@10c
    .line 269
    :pswitch_30
    const-string v15, "PostSignInFlowRequired"

    .line 270
    #@10e
    .line 271
    goto :goto_2

    #@10f
    .line 272
    :pswitch_31
    const-string v15, "InvalidSecondFactor"

    .line 273
    #@111
    .line 274
    goto :goto_2

    #@112
    .line 275
    :pswitch_32
    const-string v15, "EmptyConsumerPackageOrSig"

    .line 276
    #@114
    .line 277
    goto :goto_2

    #@115
    .line 278
    :pswitch_33
    move-object v15, v8

    #@116
    .line 279
    goto :goto_2

    #@117
    .line 280
    :pswitch_34
    const-string v15, "BadAuthentication"

    .line 281
    #@119
    .line 282
    goto :goto_2

    #@11a
    .line 283
    :pswitch_35
    const-string v15, "IllegalArgument"

    .line 284
    #@11c
    .line 285
    goto :goto_2

    #@11d
    .line 286
    :pswitch_36
    const-string v15, "InternalError"

    .line 287
    #@11f
    .line 288
    goto :goto_2

    #@120
    .line 289
    :pswitch_37
    const-string v15, "ServiceUnavailable"

    .line 290
    #@122
    .line 291
    goto :goto_2

    #@123
    .line 292
    :pswitch_38
    const-string v15, "NetworkError"

    .line 293
    #@125
    .line 294
    goto :goto_2

    #@126
    .line 295
    :pswitch_39
    const-string v15, "UNKNOWN_ERR"

    .line 296
    #@128
    .line 297
    goto :goto_2

    #@129
    .line 298
    :pswitch_3a
    const-string v15, "Ok"

    .line 299
    #@12b
    .line 300
    goto :goto_2

    #@12c
    .line 301
    :pswitch_3b
    const-string v15, "SocketTimeout"

    .line 302
    #@12e
    .line 303
    goto :goto_2

    #@12f
    .line 304
    :pswitch_3c
    const-string v15, "ClientLoginDisabled"

    .line 305
    #@131
    .line 306
    :goto_2
    invoke-virtual {v15, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    #@134
    .line 309
    move-result v15

    #@135
    .line 310
    if-eqz v15, :cond_4

    .line 311
    #@137
    .line 312
    goto :goto_3

    #@138
    .line 313
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 314
    #@13a
    .line 315
    goto/16 :goto_1

    .line 316
    #@13c
    .line 317
    :cond_5
    const/16 v14, 0xf

    .line 318
    #@13e
    .line 319
    :goto_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 320
    #@140
    .line 321
    const-string v5, "[GoogleAuthUtil] error status:"

    .line 322
    #@142
    .line 323
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    #@145
    .line 326
    packed-switch v14, :pswitch_data_1

    .line 327
    .line 328
    #@148
    .line 329
    const-string v8, "null"

    .line 330
    #@14a
    .line 331
    goto/16 :goto_4

    .line 332
    #@14c
    .line 333
    :pswitch_3d
    const-string v8, "APP_SUSPENDED"

    .line 334
    #@14e
    .line 335
    goto/16 :goto_4

    .line 336
    #@150
    .line 337
    :pswitch_3e
    const-string v8, "ACCOUNT_NOT_PRESENT"

    .line 338
    #@152
    .line 339
    goto/16 :goto_4

    .line 340
    #@154
    .line 341
    :pswitch_3f
    const-string v8, "AUTH_BINDING_ERROR"

    .line 342
    #@156
    .line 343
    goto/16 :goto_4

    .line 344
    #@158
    .line 345
    :pswitch_40
    const-string v8, "AUTH_SECURITY_ERROR"

    .line 346
    #@15a
    .line 347
    goto/16 :goto_4

    .line 348
    #@15c
    .line 349
    :pswitch_41
    const-string v8, "GPLUS_PROFILE_ERROR"

    .line 350
    #@15e
    .line 351
    goto/16 :goto_4

    .line 352
    #@160
    .line 353
    :pswitch_42
    const-string v8, "GPLUS_INTERSTITIAL"

    .line 354
    #@162
    .line 355
    goto/16 :goto_4

    .line 356
    #@164
    .line 357
    :pswitch_43
    const-string v8, "GPLUS_INVALID_CHAR"

    .line 358
    #@166
    .line 359
    goto/16 :goto_4

    .line 360
    #@168
    .line 361
    :pswitch_44
    const-string v8, "GPLUS_NICKNAME"

    .line 362
    #@16a
    .line 363
    goto/16 :goto_4

    .line 364
    #@16c
    .line 365
    :pswitch_45
    const-string v8, "GPLUS_OTHER"

    .line 366
    #@16e
    .line 367
    goto/16 :goto_4

    .line 368
    #@170
    .line 369
    :pswitch_46
    const-string v8, "USERNAME_UNAVAILABLE"

    .line 370
    #@172
    .line 371
    goto/16 :goto_4

    .line 372
    #@174
    .line 373
    :pswitch_47
    const-string v8, "SERVER_ERROR"

    .line 374
    #@176
    .line 375
    goto/16 :goto_4

    .line 376
    #@178
    .line 377
    :pswitch_48
    const-string v8, "REQUEST_DENIED"

    .line 378
    #@17a
    .line 379
    goto/16 :goto_4

    .line 380
    #@17c
    .line 381
    :pswitch_49
    const-string v8, "NO_GMAIL"

    .line 382
    #@17e
    .line 383
    goto/16 :goto_4

    .line 384
    #@180
    .line 385
    :pswitch_4a
    const-string v8, "NOT_LOGGED_IN"

    .line 386
    #@182
    .line 387
    goto/16 :goto_4

    .line 388
    #@184
    .line 389
    :pswitch_4b
    const-string v8, "LOGIN_FAIL"

    .line 390
    #@186
    .line 391
    goto/16 :goto_4

    .line 392
    #@188
    .line 393
    :pswitch_4c
    const-string v8, "EXISTING_USERNAME"

    .line 394
    #@18a
    .line 395
    goto/16 :goto_4

    .line 396
    #@18c
    .line 397
    :pswitch_4d
    const-string v8, "DELETED_GMAIL"

    .line 398
    #@18e
    .line 399
    goto/16 :goto_4

    .line 400
    #@190
    .line 401
    :pswitch_4e
    const-string v8, "BAD_USERNAME"

    .line 402
    #@192
    .line 403
    goto/16 :goto_4

    .line 404
    #@194
    .line 405
    :pswitch_4f
    const-string v8, "BAD_PASSWORD"

    .line 406
    #@196
    .line 407
    goto/16 :goto_4

    .line 408
    #@198
    .line 409
    :pswitch_50
    move-object v8, v13

    #@199
    .line 410
    goto/16 :goto_4

    .line 411
    #@19b
    .line 412
    :pswitch_51
    const-string v8, "DEVICE_MANAGEMENT_REQUIRED"

    .line 413
    #@19d
    .line 414
    goto/16 :goto_4

    .line 415
    #@19f
    .line 416
    :pswitch_52
    const-string v8, "DM_REQUIRED"

    .line 417
    #@1a1
    .line 418
    goto/16 :goto_4

    .line 419
    #@1a3
    .line 420
    :pswitch_53
    const-string v8, "DM_SCREENLOCK_REQUIRED"

    .line 421
    #@1a5
    .line 422
    goto/16 :goto_4

    .line 423
    #@1a7
    .line 424
    :pswitch_54
    const-string v8, "DM_DEACTIVATED"

    .line 425
    #@1a9
    .line 426
    goto/16 :goto_4

    .line 427
    #@1ab
    .line 428
    :pswitch_55
    const-string v8, "DM_STALE_SYNC_REQUIRED"

    .line 429
    #@1ad
    .line 430
    goto/16 :goto_4

    .line 431
    #@1af
    .line 432
    :pswitch_56
    const-string v8, "DM_ADMIN_PENDING_APPROVAL"

    .line 433
    #@1b1
    .line 434
    goto/16 :goto_4

    .line 435
    #@1b3
    .line 436
    :pswitch_57
    const-string v8, "DM_ADMIN_BLOCKED"

    .line 437
    #@1b5
    .line 438
    goto/16 :goto_4

    .line 439
    #@1b7
    .line 440
    :pswitch_58
    const-string v8, "DM_SYNC_DISABLED"

    .line 441
    #@1b9
    .line 442
    goto/16 :goto_4

    .line 443
    #@1bb
    .line 444
    :pswitch_59
    const-string v8, "DM_INTERNAL_ERROR"

    .line 445
    #@1bd
    .line 446
    goto/16 :goto_4

    .line 447
    #@1bf
    .line 448
    :pswitch_5a
    const-string v8, "THIRD_PARTY_DEVICE_MANAGEMENT_REQUIRED"

    .line 449
    #@1c1
    .line 450
    goto/16 :goto_4

    .line 451
    #@1c3
    .line 452
    :pswitch_5b
    move-object v8, v12

    #@1c4
    .line 453
    goto/16 :goto_4

    .line 454
    #@1c6
    .line 455
    :pswitch_5c
    move-object v8, v11

    #@1c7
    .line 456
    goto/16 :goto_4

    .line 457
    #@1c9
    .line 458
    :pswitch_5d
    move-object v8, v10

    #@1ca
    .line 459
    goto/16 :goto_4

    .line 460
    #@1cc
    .line 461
    :pswitch_5e
    const-string v8, "PERMISSION_DENIED"

    .line 462
    #@1ce
    .line 463
    goto/16 :goto_4

    .line 464
    #@1d0
    .line 465
    :pswitch_5f
    const-string v8, "USER_CANCEL"

    .line 466
    #@1d2
    .line 467
    goto :goto_4

    #@1d3
    .line 468
    :pswitch_60
    move-object v8, v9

    #@1d4
    .line 469
    goto :goto_4

    #@1d5
    .line 470
    :pswitch_61
    const-string v8, "NEED_REMOTE_CONSENT"

    .line 471
    #@1d7
    .line 472
    goto :goto_4

    #@1d8
    .line 473
    :pswitch_62
    const-string v8, "NEED_PERMISSION"

    .line 474
    #@1da
    .line 475
    goto :goto_4

    #@1db
    .line 476
    :pswitch_63
    const-string v8, "CHALLENGE_REQUIRED"

    .line 477
    #@1dd
    .line 478
    goto :goto_4

    #@1de
    .line 479
    :pswitch_64
    const-string v8, "SERVICE_DISABLED"

    .line 480
    #@1e0
    .line 481
    goto :goto_4

    #@1e1
    .line 482
    :pswitch_65
    const-string v8, "ACCOUNT_DELETED"

    .line 483
    #@1e3
    .line 484
    goto :goto_4

    #@1e4
    .line 485
    :pswitch_66
    const-string v8, "CAPTCHA"

    .line 486
    #@1e6
    .line 487
    goto :goto_4

    #@1e7
    .line 488
    :pswitch_67
    const-string v8, "ACCOUNT_DISABLED"

    .line 489
    #@1e9
    .line 490
    goto :goto_4

    #@1ea
    .line 491
    :pswitch_68
    const-string v8, "TERMS_NOT_AGREED"

    .line 492
    #@1ec
    .line 493
    goto :goto_4

    #@1ed
    .line 494
    :pswitch_69
    const-string v8, "NOT_VERIFIED"

    .line 495
    #@1ef
    .line 496
    goto :goto_4

    #@1f0
    .line 497
    :pswitch_6a
    const-string v8, "UNKNOWN"

    .line 498
    #@1f2
    .line 499
    goto :goto_4

    #@1f3
    .line 500
    :pswitch_6b
    const-string v8, "NEEDS_BROWSER"

    .line 501
    #@1f5
    .line 502
    goto :goto_4

    #@1f6
    .line 503
    :pswitch_6c
    const-string v8, "NEEDS_POST_SIGN_IN_FLOW"

    .line 504
    #@1f8
    .line 505
    goto :goto_4

    #@1f9
    .line 506
    :pswitch_6d
    const-string v8, "NEEDS_2F"

    .line 507
    #@1fb
    .line 508
    goto :goto_4

    #@1fc
    .line 509
    :pswitch_6e
    const-string v8, "EMPTY_CONSUMER_PKG_OR_SIG"

    .line 510
    #@1fe
    .line 511
    goto :goto_4

    #@1ff
    .line 512
    :pswitch_6f
    const-string v8, "BAD_TOKEN_REQUEST"

    .line 513
    #@201
    .line 514
    goto :goto_4

    #@202
    .line 515
    :pswitch_70
    const-string v8, "BAD_AUTHENTICATION"

    .line 516
    #@204
    .line 517
    goto :goto_4

    #@205
    .line 518
    :pswitch_71
    const-string v8, "ILLEGAL_ARGUMENT"

    .line 519
    #@207
    .line 520
    goto :goto_4

    #@208
    .line 521
    :pswitch_72
    const-string v8, "INTNERNAL_ERROR"

    .line 522
    #@20a
    .line 523
    goto :goto_4

    #@20b
    .line 524
    :pswitch_73
    const-string v8, "SERVICE_UNAVAILABLE"

    .line 525
    #@20d
    .line 526
    goto :goto_4

    #@20e
    .line 527
    :pswitch_74
    const-string v8, "NETWORK_ERROR"

    .line 528
    #@210
    .line 529
    goto :goto_4

    #@211
    .line 530
    :pswitch_75
    const-string v8, "UNKNOWN_ERROR"

    .line 531
    #@213
    .line 532
    goto :goto_4

    #@214
    .line 533
    :pswitch_76
    const-string v8, "SUCCESS"

    .line 534
    #@216
    .line 535
    goto :goto_4

    #@217
    .line 536
    :pswitch_77
    const-string v8, "SOCKET_TIMEOUT"

    .line 537
    #@219
    .line 538
    goto :goto_4

    #@21a
    .line 539
    :pswitch_78
    const-string v8, "CLIENT_LOGIN_DISABLED"

    .line 540
    #@21c
    .line 541
    :goto_4
    :pswitch_79
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    #@21f
    .line 544
    const-string v5, " with method:getTokenWithDetails"

    .line 545
    #@221
    .line 546
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    #@224
    .line 549
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 550
    .line 551
    #@227
    .line 552
    move-result-object v4

    #@228
    .line 553
    new-array v5, v7, [Ljava/lang/Object;

    .line 554
    #@22a
    .line 555
    sget-object v6, Lax/bc/h;->c:Lax/lc/a;

    .line 556
    #@22c
    .line 557
    invoke-virtual {v6, v4, v5}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 558
    .line 559
    #@22f
    .line 560
    iget-object v4, v6, Lax/lc/a;->a:Ljava/lang/String;

    .line 561
    #@231
    .line 562
    const/16 v5, 0x9

    .line 563
    #@233
    .line 564
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 565
    .line 566
    #@236
    .line 567
    move-result v5

    #@237
    .line 568
    if-nez v5, :cond_9

    .line 569
    #@239
    .line 570
    const/16 v5, 0x13

    .line 571
    #@23b
    .line 572
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 573
    .line 574
    #@23e
    .line 575
    move-result v5

    #@23f
    .line 576
    if-nez v5, :cond_9

    .line 577
    #@241
    .line 578
    const/16 v5, 0x17

    .line 579
    #@243
    .line 580
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 581
    .line 582
    #@246
    .line 583
    move-result v5

    #@247
    .line 584
    if-nez v5, :cond_9

    .line 585
    #@249
    .line 586
    const/16 v5, 0x18

    .line 587
    #@24b
    .line 588
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 589
    .line 590
    #@24e
    .line 591
    move-result v5

    #@24f
    .line 592
    if-nez v5, :cond_9

    .line 593
    #@251
    .line 594
    const/16 v5, 0xe

    .line 595
    #@253
    .line 596
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 597
    .line 598
    #@256
    .line 599
    move-result v5

    #@257
    .line 600
    if-nez v5, :cond_9

    .line 601
    #@259
    .line 602
    const/16 v5, 0x1a

    .line 603
    #@25b
    .line 604
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 605
    .line 606
    #@25e
    .line 607
    move-result v5

    #@25f
    .line 608
    if-nez v5, :cond_9

    .line 609
    #@261
    .line 610
    const/16 v5, 0x28

    .line 611
    #@263
    .line 612
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 613
    .line 614
    #@266
    .line 615
    move-result v5

    #@267
    .line 616
    if-nez v5, :cond_9

    .line 617
    #@269
    .line 618
    const/16 v5, 0x20

    .line 619
    #@26b
    .line 620
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 621
    .line 622
    #@26e
    .line 623
    move-result v5

    #@26f
    .line 624
    if-nez v5, :cond_9

    .line 625
    #@271
    .line 626
    const/16 v5, 0x21

    .line 627
    #@273
    .line 628
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 629
    .line 630
    #@276
    .line 631
    move-result v5

    #@277
    .line 632
    if-nez v5, :cond_9

    .line 633
    #@279
    .line 634
    const/16 v5, 0x22

    .line 635
    #@27b
    .line 636
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 637
    .line 638
    #@27e
    .line 639
    move-result v5

    #@27f
    .line 640
    if-nez v5, :cond_9

    .line 641
    #@281
    .line 642
    const/16 v5, 0x23

    .line 643
    #@283
    .line 644
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 645
    .line 646
    #@286
    .line 647
    move-result v5

    #@287
    .line 648
    if-nez v5, :cond_9

    .line 649
    #@289
    .line 650
    const/16 v5, 0x24

    .line 651
    #@28b
    .line 652
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 653
    .line 654
    #@28e
    .line 655
    move-result v5

    #@28f
    .line 656
    if-nez v5, :cond_9

    .line 657
    #@291
    .line 658
    const/16 v5, 0x25

    .line 659
    #@293
    .line 660
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 661
    .line 662
    #@296
    .line 663
    move-result v5

    #@297
    .line 664
    if-nez v5, :cond_9

    .line 665
    #@299
    .line 666
    const/16 v5, 0x27

    .line 667
    #@29b
    .line 668
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 669
    .line 670
    #@29e
    .line 671
    move-result v5

    #@29f
    .line 672
    if-nez v5, :cond_9

    .line 673
    #@2a1
    .line 674
    const/16 v5, 0x1f

    .line 675
    #@2a3
    .line 676
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 677
    .line 678
    #@2a6
    .line 679
    move-result v5

    #@2a7
    .line 680
    if-nez v5, :cond_9

    .line 681
    #@2a9
    .line 682
    const/16 v5, 0x26

    .line 683
    #@2ab
    .line 684
    invoke-static {v5, v14}, Lax/n1/t;->a(II)Z

    .line 685
    .line 686
    #@2ae
    .line 687
    move-result v5

    #@2af
    .line 688
    if-eqz v5, :cond_6

    .line 689
    #@2b1
    .line 690
    goto :goto_6

    #@2b2
    .line 691
    :cond_6
    const/4 v0, 0x5

    #@2b3
    .line 692
    invoke-static {v0, v14}, Lax/n1/t;->a(II)Z

    .line 693
    .line 694
    #@2b6
    .line 695
    move-result v0

    #@2b7
    .line 696
    if-nez v0, :cond_8

    .line 697
    #@2b9
    .line 698
    const/4 v0, 0x6

    #@2ba
    .line 699
    invoke-static {v0, v14}, Lax/n1/t;->a(II)Z

    .line 700
    .line 701
    #@2bd
    .line 702
    move-result v0

    #@2be
    .line 703
    if-nez v0, :cond_8

    .line 704
    #@2c0
    .line 705
    const/4 v0, 0x7

    #@2c1
    .line 706
    invoke-static {v0, v14}, Lax/n1/t;->a(II)Z

    .line 707
    .line 708
    #@2c4
    .line 709
    move-result v0

    #@2c5
    .line 710
    if-nez v0, :cond_8

    .line 711
    #@2c7
    .line 712
    const/16 v0, 0x3a

    .line 713
    #@2c9
    .line 714
    invoke-static {v0, v14}, Lax/n1/t;->a(II)Z

    .line 715
    .line 716
    #@2cc
    .line 717
    move-result v0

    #@2cd
    .line 718
    if-nez v0, :cond_8

    .line 719
    #@2cf
    .line 720
    const/16 v0, 0x3c

    .line 721
    #@2d1
    .line 722
    invoke-static {v0, v14}, Lax/n1/t;->a(II)Z

    .line 723
    .line 724
    #@2d4
    .line 725
    move-result v0

    #@2d5
    .line 726
    if-eqz v0, :cond_7

    .line 727
    #@2d7
    .line 728
    goto :goto_5

    #@2d8
    .line 729
    :cond_7
    new-instance v0, Lax/bc/a;

    .line 730
    #@2da
    .line 731
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 732
    .line 733
    #@2dd
    .line 734
    throw v0

    #@2de
    .line 735
    :cond_8
    :goto_5
    invoke-static {v1}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 736
    .line 737
    #@2e1
    .line 738
    return-object v3

    #@2e2
    .line 739
    :cond_9
    :goto_6
    invoke-static/range {p0 .. p0}, Lax/sc/e0;->c(Landroid/content/Context;)V

    .line 740
    .line 741
    #@2e5
    .line 742
    sget-object v3, Lax/sc/y3;->X:Lax/sc/y3;

    .line 743
    #@2e7
    .line 744
    invoke-virtual {v3}, Lax/sc/y3;->b()Lax/sc/z3;

    .line 745
    .line 746
    #@2ea
    .line 747
    move-result-object v3

    #@2eb
    .line 748
    invoke-interface {v3}, Lax/sc/z3;->a()Z

    .line 749
    .line 750
    #@2ee
    .line 751
    move-result v3

    #@2ef
    .line 752
    const/4 v5, 0x1

    #@2f0
    .line 753
    if-eqz v3, :cond_e

    .line 754
    #@2f2
    .line 755
    if-eqz v0, :cond_b

    .line 756
    #@2f4
    .line 757
    if-nez v2, :cond_a

    .line 758
    #@2f6
    .line 759
    goto :goto_7

    #@2f7
    .line 760
    :cond_a
    new-instance v0, Lcom/google/android/gms/auth/UserRecoverableAuthException;

    .line 761
    #@2f9
    .line 762
    const/4 v3, 0x2

    #@2fa
    .line 763
    invoke-direct {v0, v2, v3, v1}, Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Landroid/content/Intent;ILjava/lang/String;)V

    .line 764
    .line 765
    #@2fd
    .line 766
    throw v0

    #@2fe
    .line 767
    :cond_b
    :goto_7
    sget-object v3, Lax/fc/f;->d:Lax/fc/f;

    .line 768
    #@300
    .line 769
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 770
    .line 771
    #@303
    .line 772
    sget-object v3, Lax/fc/k;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 773
    #@305
    .line 774
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 775
    .line 776
    #@308
    .line 777
    move-result-object v3

    #@309
    .line 778
    const-string v8, "com.google.android.gms"

    .line 779
    #@30b
    .line 780
    invoke-virtual {v3, v8, v7}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 781
    .line 782
    #@30e
    .line 783
    move-result-object v3
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    #@30f
    .line 784
    iget v3, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 785
    #@311
    .line 786
    goto :goto_8

    #@312
    .line 787
    :catch_0
    const-string v3, "GooglePlayServicesUtil"

    .line 788
    #@314
    .line 789
    const-string v8, "Google Play services is missing."

    .line 790
    #@316
    .line 791
    invoke-static {v3, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 792
    .line 793
    #@319
    .line 794
    const/4 v3, 0x0

    #@31a
    .line 795
    :goto_8
    const v8, 0x7fffffff

    .line 796
    .line 797
    #@31d
    .line 798
    if-lt v3, v8, :cond_c

    .line 799
    #@31f
    .line 800
    if-nez v0, :cond_c

    .line 801
    #@321
    .line 802
    const-string v0, "Recovery PendingIntent is missing on current Gms version: 2147483647 for method: getTokenWithDetails. It should always be present on or above Gms version 2147483647. This indicates a bug in Gms implementation."

    .line 803
    #@323
    .line 804
    new-array v3, v7, [Ljava/lang/Object;

    .line 805
    #@325
    .line 806
    invoke-virtual {v6, v0, v3}, Lax/lc/a;->a(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 807
    .line 808
    #@328
    .line 809
    move-result-object v0

    #@329
    .line 810
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 811
    .line 812
    #@32c
    .line 813
    :cond_c
    if-nez v2, :cond_d

    .line 814
    #@32e
    .line 815
    const-string v0, "no recovery Intent found with status="

    .line 816
    #@330
    .line 817
    const-string v3, " for method=getTokenWithDetails. This shouldn\'t happen"

    .line 818
    #@332
    .line 819
    invoke-static {v0, v1, v3}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 820
    .line 821
    #@335
    .line 822
    move-result-object v0

    #@336
    .line 823
    new-array v3, v7, [Ljava/lang/Object;

    .line 824
    #@338
    .line 825
    invoke-virtual {v6, v0, v3}, Lax/lc/a;->a(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 826
    .line 827
    #@33b
    .line 828
    move-result-object v0

    #@33c
    .line 829
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 830
    .line 831
    #@33f
    .line 832
    :cond_d
    new-instance v0, Lcom/google/android/gms/auth/UserRecoverableAuthException;

    .line 833
    #@341
    .line 834
    invoke-direct {v0, v2, v5, v1}, Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Landroid/content/Intent;ILjava/lang/String;)V

    .line 835
    .line 836
    #@344
    .line 837
    throw v0

    #@345
    .line 838
    :cond_e
    new-instance v0, Lcom/google/android/gms/auth/UserRecoverableAuthException;

    .line 839
    #@347
    .line 840
    invoke-direct {v0, v2, v5, v1}, Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Landroid/content/Intent;ILjava/lang/String;)V

    .line 841
    .line 842
    #@34a
    .line 843
    throw v0

    #@34b
    .line 844
    nop

    #@34c
    .line 845
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    #@3ca
    .line 971
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_78
        :pswitch_77
        :pswitch_76
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_79
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
    .end packed-switch
.end method

.method public static d(Landroid/content/Context;Landroid/content/ComponentName;Lax/bc/g;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/bc/a;
        }
    .end annotation

    #@0
    .line 1
    const-string v0, "Error on service connection."

    .line 2
    #@2
    .line 3
    const-string v1, "GoogleAuthUtil"

    .line 4
    #@4
    .line 5
    new-instance v2, Lax/fc/b;

    .line 6
    #@6
    .line 7
    invoke-direct {v2}, Lax/fc/b;-><init>()V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-static {p0}, Lax/ic/g;->a(Landroid/content/Context;)Lax/ic/b1;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p0

    #@d
    .line 14
    const/4 v3, 0x0

    #@e
    .line 15
    :try_start_0
    new-instance v4, Lax/ic/y0;

    .line 16
    #@10
    .line 17
    invoke-direct {v4, p1}, Lax/ic/y0;-><init>(Landroid/content/ComponentName;)V

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {p0, v4, v2, v1, v3}, Lax/ic/b1;->c(Lax/ic/y0;Landroid/content/ServiceConnection;Ljava/lang/String;Ljava/util/concurrent/Executor;)Lax/fc/c;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v4

    #@17
    .line 24
    invoke-virtual {v4}, Lax/fc/c;->k()Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v4
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_3

    #@1b
    .line 28
    if-eqz v4, :cond_0

    .line 29
    #@1d
    .line 30
    :try_start_1
    invoke-virtual {v2}, Lax/fc/b;->a()Landroid/os/IBinder;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v3

    #@21
    .line 34
    invoke-interface {p2, v3}, Lax/bc/g;->a(Landroid/os/IBinder;)Ljava/lang/Object;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object p2
    :try_end_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@25
    .line 38
    new-instance v0, Lax/ic/y0;

    .line 39
    #@27
    .line 40
    invoke-direct {v0, p1}, Lax/ic/y0;-><init>(Landroid/content/ComponentName;)V

    .line 41
    .line 42
    #@2a
    .line 43
    invoke-virtual {p0, v0, v2}, Lax/ic/b1;->d(Lax/ic/y0;Landroid/content/ServiceConnection;)V

    .line 44
    .line 45
    #@2d
    .line 46
    return-object p2

    #@2e
    .line 47
    :catchall_0
    move-exception p2

    #@2f
    .line 48
    goto :goto_1

    #@30
    .line 49
    :catch_0
    move-exception p2

    #@31
    .line 50
    goto :goto_0

    #@32
    .line 51
    :catch_1
    move-exception p2

    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :catch_2
    move-exception p2

    #@35
    .line 54
    :goto_0
    :try_start_2
    invoke-static {v1, v0, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    #@38
    .line 57
    new-instance v1, Ljava/io/IOException;

    .line 58
    #@3a
    .line 59
    invoke-direct {v1, v0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    #@3d
    .line 62
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@3e
    .line 63
    :goto_1
    new-instance v0, Lax/ic/y0;

    .line 64
    #@40
    .line 65
    invoke-direct {v0, p1}, Lax/ic/y0;-><init>(Landroid/content/ComponentName;)V

    .line 66
    .line 67
    #@43
    .line 68
    invoke-virtual {p0, v0, v2}, Lax/ic/b1;->d(Lax/ic/y0;Landroid/content/ServiceConnection;)V

    .line 69
    .line 70
    #@46
    .line 71
    throw p2

    #@47
    .line 72
    :cond_0
    const-string p0, "Could not bind to service."

    .line 73
    #@49
    .line 74
    invoke-static {p0}, Lax/y0/e;->g(Ljava/lang/String;)V

    .line 75
    .line 76
    #@4c
    .line 77
    return-object v3

    #@4d
    .line 78
    :catch_3
    move-exception p0

    #@4e
    .line 79
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 80
    .line 81
    #@51
    .line 82
    move-result-object p1

    #@52
    .line 83
    new-instance p2, Ljava/lang/StringBuilder;

    .line 84
    #@54
    .line 85
    const-string v0, "SecurityException while bind to auth service: "

    .line 86
    #@56
    .line 87
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    #@59
    .line 90
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    #@5c
    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    #@5f
    .line 96
    move-result-object p1

    #@60
    .line 97
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    #@63
    .line 100
    const-string p1, "SecurityException while binding to Auth service."

    .line 101
    #@65
    .line 102
    invoke-static {p1, p0}, Lax/au/b;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 103
    .line 104
    #@68
    .line 105
    return-object v3
.end method

.method public static e(Lax/fd/c0;Ljava/lang/String;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/gc/b;
        }
    .end annotation

    #@0
    .line 1
    const-string v0, " to finish."

    .line 2
    #@2
    .line 3
    sget-object v1, Lax/bc/h;->c:Lax/lc/a;

    .line 4
    #@4
    .line 5
    const/4 v2, 0x0

    #@5
    .line 6
    const/4 v3, 0x0

    #@6
    .line 7
    :try_start_0
    invoke-static {p0}, Lax/fd/l;->a(Lax/fd/i;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    #@a
    .line 11
    return-object p0

    #@b
    .line 12
    :catch_0
    move-exception p0

    #@c
    .line 13
    const-string v4, "Canceled while waiting for the task of "

    .line 14
    #@e
    .line 15
    invoke-static {v4, p1, v0}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object p1

    #@12
    .line 19
    new-array v0, v3, [Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    invoke-virtual {v1, p1, v0}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-static {p1, p0}, Lax/au/b;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-object v2

    #@1b
    .line 28
    :catch_1
    move-exception p0

    #@1c
    .line 29
    const-string v4, "Interrupted while waiting for the task of "

    .line 30
    #@1e
    .line 31
    invoke-static {v4, p1, v0}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p1

    #@22
    .line 35
    new-array v0, v3, [Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    invoke-virtual {v1, p1, v0}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 38
    .line 39
    #@27
    .line 40
    invoke-static {p1, p0}, Lax/au/b;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    #@2a
    .line 43
    return-object v2

    #@2b
    .line 44
    :catch_2
    move-exception p0

    #@2c
    .line 45
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v0

    #@30
    .line 49
    instance-of v4, v0, Lax/gc/b;

    .line 50
    #@32
    .line 51
    if-nez v4, :cond_0

    .line 52
    #@34
    .line 53
    const-string v0, "Unable to get a result for "

    .line 54
    #@36
    .line 55
    const-string v4, " due to ExecutionException."

    .line 56
    #@38
    .line 57
    invoke-static {v0, p1, v4}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object p1

    #@3c
    .line 61
    new-array v0, v3, [Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    invoke-virtual {v1, p1, v0}, Lax/lc/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 64
    .line 65
    #@41
    .line 66
    invoke-static {p1, p0}, Lax/au/b;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    #@44
    .line 69
    return-object v2

    #@45
    .line 70
    :cond_0
    check-cast v0, Lax/gc/b;

    .line 71
    #@47
    .line 72
    throw v0
.end method

.method public static f(Landroid/content/Context;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lax/bc/a;
        }
    .end annotation

    #@0
    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    const v0, 0x802c80

    .line 6
    .line 7
    #@7
    .line 8
    invoke-static {p0, v0}, Lax/fc/k;->a(Landroid/content/Context;I)V
    :try_end_0
    .catch Lax/fc/i; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lax/fc/h; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lcom/google/android/gms/common/GooglePlayServicesIncorrectManifestValueException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    #@a
    .line 11
    return-void

    #@b
    .line 12
    :catch_0
    move-exception p0

    #@c
    .line 13
    new-instance v0, Lax/bc/a;

    .line 14
    #@e
    .line 15
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v1

    #@12
    .line 19
    invoke-direct {v0, v1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    #@15
    .line 22
    throw v0

    #@16
    .line 23
    :catch_1
    move-exception p0

    #@17
    .line 24
    new-instance v0, Lax/bc/c;

    .line 25
    #@19
    .line 26
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v1

    #@1d
    .line 30
    new-instance v2, Landroid/content/Intent;

    .line 31
    #@1f
    .line 32
    iget-object p0, p0, Lax/fc/i;->q:Landroid/content/Intent;

    .line 33
    #@21
    .line 34
    invoke-direct {v2, p0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 35
    .line 36
    #@24
    .line 37
    const/4 p0, 0x1

    #@25
    .line 38
    invoke-direct {v0, v2, p0, v1}, Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Landroid/content/Intent;ILjava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    throw v0
.end method

.method public static g(Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    const-string v0, "clientPackageName"

    .line 8
    #@8
    .line 9
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    #@b
    .line 12
    const-string v0, "androidPackageName"

    .line 13
    #@d
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v1

    #@15
    .line 22
    if-eqz v1, :cond_0

    .line 23
    #@17
    .line 24
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    :cond_0
    const-string p0, "service_connection_start_time_millis"

    .line 28
    #@1c
    .line 29
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-wide v0

    #@20
    .line 33
    invoke-virtual {p1, p0, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 34
    .line 35
    #@23
    .line 36
    return-void
.end method

.method public static h(Landroid/accounts/Account;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Landroid/accounts/Account;->name:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    if-nez v0, :cond_2

    .line 8
    #@8
    .line 9
    const/4 v0, 0x0

    #@9
    .line 10
    :goto_0
    const/4 v1, 0x3

    #@a
    .line 11
    if-ge v0, v1, :cond_1

    .line 12
    #@c
    .line 13
    sget-object v1, Lax/bc/h;->a:[Ljava/lang/String;

    .line 14
    #@e
    .line 15
    aget-object v1, v1, v0

    .line 16
    #@10
    .line 17
    iget-object v2, p0, Landroid/accounts/Account;->type:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    #@15
    .line 22
    move-result v1

    #@16
    .line 23
    if-eqz v1, :cond_0

    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 27
    #@1b
    .line 28
    goto :goto_0

    #@1c
    .line 29
    :cond_1
    const-string p0, "Account type not supported"

    .line 30
    #@1e
    .line 31
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 32
    .line 33
    #@21
    .line 34
    return-void

    #@22
    .line 35
    :cond_2
    const-string p0, "Account name cannot be empty!"

    .line 36
    #@24
    .line 37
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method

.method public static i(Landroid/content/Context;)Z
    .locals 2

    #@0
    .line 1
    sget-object v0, Lax/fc/f;->d:Lax/fc/f;

    .line 2
    #@2
    .line 3
    const v1, 0x1110e58

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p0, v1}, Lax/fc/g;->b(Landroid/content/Context;I)I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v0

    #@9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    #@b
    .line 12
    goto :goto_0

    #@c
    .line 13
    :cond_0
    sget-object v0, Lax/sc/b4;->X:Lax/sc/b4;

    .line 14
    #@e
    .line 15
    iget-object v0, v0, Lax/sc/b4;->q:Lax/sc/j0;

    .line 16
    #@10
    .line 17
    invoke-interface {v0}, Lax/sc/j0;->a()Ljava/lang/Object;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    check-cast v0, Lax/sc/c4;

    .line 22
    #@16
    .line 23
    invoke-interface {v0}, Lax/sc/c4;->a()Lax/sc/x3;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v0

    #@1a
    .line 27
    invoke-virtual {v0}, Lax/sc/x3;->k()Lax/sc/q1;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p0

    #@22
    .line 35
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 36
    #@24
    .line 37
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result v1

    #@2c
    .line 45
    if-eqz v1, :cond_2

    .line 46
    #@2e
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v1

    #@32
    .line 51
    check-cast v1, Ljava/lang/String;

    .line 52
    #@34
    .line 53
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    #@37
    .line 56
    move-result v1

    #@38
    .line 57
    if-eqz v1, :cond_1

    .line 58
    #@3a
    .line 59
    :goto_0
    const/4 p0, 0x0

    #@3b
    .line 60
    return p0

    #@3c
    .line 61
    :cond_2
    const/4 p0, 0x1

    #@3d
    .line 62
    return p0
.end method
