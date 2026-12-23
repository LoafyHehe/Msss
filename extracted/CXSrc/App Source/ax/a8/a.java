# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 3 methods • 0 annotations • max 4 registers

.class public Lax/a8/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected a:Lcom/box/androidsdk/content/models/BoxSession;

.field protected b:Ljava/lang/String;

.field protected c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/box/androidsdk/content/models/BoxSession;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const-string v0, "https://api.box.com/2.0"

    .line 5
    #@5
    .line 6
    iput-object v0, p0, Lax/a8/a;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    const-string v0, "https://upload.box.com/api/2.0"

    .line 9
    #@9
    .line 10
    iput-object v0, p0, Lax/a8/a;->c:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lcom/box/androidsdk/content/models/BoxSession;->p()Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lcom/box/androidsdk/content/models/BoxSession;->p()Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v0

    #@10
    .line 17
    invoke-virtual {v0}, Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;->I()Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    if-eqz v0, :cond_0

    .line 22
    #@16
    .line 23
    iget-object v0, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 24
    #@18
    .line 25
    invoke-virtual {v0}, Lcom/box/androidsdk/content/models/BoxSession;->p()Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    invoke-virtual {v0}, Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;->I()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    const-string v1, "https://upload."

    .line 34
    #@22
    .line 35
    const-string v2, "/api/2.0"

    .line 36
    #@24
    .line 37
    invoke-static {v1, v0, v2}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    return-object v0

    #@29
    .line 42
    :cond_0
    iget-object v0, p0, Lax/a8/a;->c:Ljava/lang/String;

    .line 43
    #@2b
    .line 44
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lcom/box/androidsdk/content/models/BoxSession;->p()Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    #@a
    .line 11
    iget-object v0, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 12
    #@c
    .line 13
    invoke-virtual {v0}, Lcom/box/androidsdk/content/models/BoxSession;->p()Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v0

    #@10
    .line 17
    invoke-virtual {v0}, Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;->I()Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    if-eqz v0, :cond_0

    .line 22
    #@16
    .line 23
    iget-object v0, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 24
    #@18
    .line 25
    invoke-virtual {v0}, Lcom/box/androidsdk/content/models/BoxSession;->p()Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    invoke-virtual {v0}, Lcom/box/androidsdk/content/auth/BoxAuthentication$BoxAuthenticationInfo;->I()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    const-string v1, "https://api."

    .line 34
    #@22
    .line 35
    const-string v2, "/2.0"

    .line 36
    #@24
    .line 37
    invoke-static {v1, v0, v2}, Lax/y0/e;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    return-object v0

    #@29
    .line 42
    :cond_0
    iget-object v0, p0, Lax/a8/a;->b:Ljava/lang/String;

    .line 43
    #@2b
    .line 44
    return-object v0
.end method
