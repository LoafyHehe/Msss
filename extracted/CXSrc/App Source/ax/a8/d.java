# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 0 annotations • max 5 registers

.class public Lax/a8/d;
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
.method public c(Ljava/lang/String;)Lcom/box/androidsdk/content/requests/BoxRequestsSearch$Search;
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/box/androidsdk/content/requests/BoxRequestsSearch$Search;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Lax/a8/d;->d()Ljava/lang/String;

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
    invoke-direct {v0, p1, v1, v2}, Lcom/box/androidsdk/content/requests/BoxRequestsSearch$Search;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/box/androidsdk/content/models/BoxSession;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public d()Ljava/lang/String;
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
    const-string v1, "/search"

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
