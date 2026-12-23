# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 15 methods • 0 annotations • max 10 registers

.class public Lax/a8/b;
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
.method public c(Ljava/lang/String;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$CopyFile;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$CopyFile;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/a8/b;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p1, p2, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$CopyFile;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public d(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$DeleteFile;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DeleteFile;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/a8/b;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DeleteFile;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public e(Ljava/io/OutputStream;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadFile;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadFile;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p2}, Lax/a8/b;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p2, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadFile;-><init>(Ljava/lang/String;Ljava/io/OutputStream;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public f(Ljava/io/OutputStream;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadThumbnail;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadThumbnail;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p2}, Lax/a8/b;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p2, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$DownloadThumbnail;-><init>(Ljava/lang/String;Ljava/io/OutputStream;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public g(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 2
    #@2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    #@4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {p0, p1}, Lax/a8/b;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p1

    #@b
    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    #@e
    .line 15
    const-string p1, "/copy"

    .line 16
    #@10
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p1

    #@17
    .line 24
    const/4 v1, 0x0

    #@18
    .line 25
    new-array v1, v1, [Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    invoke-static {v0, p1, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object p1

    #@1e
    .line 31
    return-object p1
.end method

.method public h(Ljava/lang/String;)Ljava/lang/String;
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
    invoke-virtual {p0, p1}, Lax/a8/b;->i(Ljava/lang/String;)Ljava/lang/String;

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
    const-string p1, "/content"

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

.method public i(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/b;->l()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    const-string v1, "/"

    .line 8
    #@8
    .line 9
    invoke-static {v0, v1, p1}, Lax/c4/d;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    return-object p1
.end method

.method public j(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/a;->a()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    #@8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    #@e
    .line 15
    const-string v0, "/files/"

    .line 16
    #@10
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    #@13
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    #@16
    .line 23
    const-string p1, "/content"

    .line 24
    #@18
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object p1

    #@1f
    .line 32
    return-object p1
.end method

.method public k()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/a;->a()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    const-string v1, "/files/content"

    .line 8
    #@8
    .line 9
    invoke-static {v0, v1}, Lax/g3/l;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/a;->b()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    const-string v1, "/files"

    .line 8
    #@8
    .line 9
    invoke-static {v0, v1}, Lax/g3/l;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    return-object v0
.end method

.method public m(Ljava/lang/String;)Ljava/lang/String;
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
    invoke-virtual {p0, p1}, Lax/a8/b;->i(Ljava/lang/String;)Ljava/lang/String;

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
    const-string p1, "/thumbnail"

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

.method public n(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$UpdateFile;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$UpdateFile;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/a8/b;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    iget-object v2, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$UpdateFile;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public o(Ljava/io/InputStream;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$UploadNewVersion;
    .locals 2

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$UploadNewVersion;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p2}, Lax/a8/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p2

    #@6
    .line 7
    iget-object v1, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    invoke-direct {v0, p1, p2, v1}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$UploadNewVersion;-><init>(Ljava/io/InputStream;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public p(Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFile$UploadFile;
    .locals 6

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFile$UploadFile;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/b;->k()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v4

    #@6
    .line 7
    iget-object v5, p0, Lax/a8/a;->a:Lcom/box/androidsdk/content/models/BoxSession;

    .line 8
    #@8
    .line 9
    move-object v1, p1

    #@9
    .line 10
    move-object v2, p2

    #@a
    .line 11
    move-object v3, p3

    #@b
    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/box/androidsdk/content/requests/BoxRequestsFile$UploadFile;-><init>(Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 13
    .line 14
    #@e
    .line 15
    return-object v0
.end method
