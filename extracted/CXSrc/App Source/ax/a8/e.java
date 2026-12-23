# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 6 methods • 0 annotations • max 6 registers

.class public Lax/a8/e;
.super Lax/a8/a;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/box/androidsdk/content/models/BoxSession;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/a8/a;-><init>(Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0, p1}, Lax/a8/e;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    const-string p1, "/avatar"

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p1

    #@15
    .line 22
    return-object p1
.end method

.method public d()Lcom/box/androidsdk/content/requests/BoxRequestsUser$GetUserInfo;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsUser$GetUserInfo;

    .line 2
    #@2
    .line 3
    const-string v1, "me"

    .line 4
    #@4
    .line 5
    invoke-virtual {p0, v1}, Lax/a8/e;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 10
    #@a
    .line 11
    invoke-direct {v0, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsUser$GetUserInfo;-><init>(Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-object v0
.end method

.method public e(Ljava/io/File;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadAvatar;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadAvatar;

    .line 8
    #@8
    .line 9
    invoke-virtual {p0, p2}, Lax/a8/e;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 14
    #@e
    .line 15
    invoke-direct {v0, p2, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadAvatar;-><init>(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 16
    .line 17
    #@11
    .line 18
    const-string p1, "large"

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, p1}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadAvatar;->I(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadAvatar;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    return-object p1

    #@18
    .line 25
    :cond_0
    new-instance p1, Ljava/io/FileNotFoundException;

    .line 26
    #@1a
    .line 27
    invoke-direct {p1}, Ljava/io/FileNotFoundException;-><init>()V

    .line 28
    .line 29
    #@1d
    .line 30
    throw p1
.end method

.method public f(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a8/e;->g()Ljava/lang/String;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const-string v1, "/"

    .line 6
    #@6
    .line 7
    invoke-static {v0, v1, p1}, Lax/c4/d;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    return-object p1
.end method

.method public g()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a8/a;->b()Ljava/lang/String;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const-string v1, "/users"

    .line 6
    #@6
    .line 7
    invoke-static {v0, v1}, Lax/g3/l;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    return-object v0
.end method
