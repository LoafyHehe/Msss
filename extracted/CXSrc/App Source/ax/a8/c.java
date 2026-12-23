# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 8 methods • 0 annotations • max 6 registers

.class public Lax/a8/c;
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
.method public c(Ljava/lang/String;Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFolder$CreateFolder;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$CreateFolder;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/c;->g()Ljava/lang/String;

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
    invoke-direct {v0, p1, p2, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$CreateFolder;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public d(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFolder$DeleteFolder;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$DeleteFolder;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/a8/c;->e(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-direct {v0, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$DeleteFolder;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public e(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a8/c;->g()Ljava/lang/String;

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

.method public f(Ljava/lang/String;)Ljava/lang/String;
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
    invoke-virtual {p0, p1}, Lax/a8/c;->e(Ljava/lang/String;)Ljava/lang/String;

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
    const-string p1, "/items"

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
    const-string v1, "/folders"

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

.method public h(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFolder$GetFolderItems;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$GetFolderItems;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/a8/c;->f(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-direct {v0, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$GetFolderItems;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public i(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsFolder$UpdateFolder;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$UpdateFolder;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1}, Lax/a8/c;->e(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-direct {v0, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsFolder$UpdateFolder;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method
