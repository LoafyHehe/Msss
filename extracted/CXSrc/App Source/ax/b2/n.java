# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/b2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/a$b;


# instance fields
.field public final a:Landroidx/savedstate/a;

.field public b:Z

.field public c:Landroid/os/Bundle;

.field public final d:Lax/jp/j;


# direct methods
.method public constructor <init>(Landroidx/savedstate/a;Lax/b2/s;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/b2/n;->a:Landroidx/savedstate/a;

    .line 8
    #@8
    .line 9
    new-instance p1, Lax/b2/n$a;

    .line 10
    #@a
    .line 11
    invoke-direct {p1, p2}, Lax/b2/n$a;-><init>(Lax/b2/s;)V

    .line 12
    .line 13
    #@d
    .line 14
    new-instance p2, Lax/jp/j;

    .line 15
    #@f
    .line 16
    invoke-direct {p2, p1}, Lax/jp/j;-><init>(Lax/wp/a;)V

    .line 17
    .line 18
    #@12
    .line 19
    iput-object p2, p0, Lax/b2/n;->d:Lax/jp/j;

    .line 20
    #@14
    .line 21
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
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
    iget-object v1, p0, Lax/b2/n;->c:Landroid/os/Bundle;

    .line 7
    #@7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 11
    .line 12
    #@c
    .line 13
    :cond_0
    iget-object v1, p0, Lax/b2/n;->d:Lax/jp/j;

    .line 14
    #@e
    .line 15
    invoke-virtual {v1}, Lax/jp/j;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v1

    #@12
    .line 19
    check-cast v1, Lax/b2/o;

    .line 20
    #@14
    .line 21
    iget-object v1, v1, Lax/b2/o;->d:Ljava/util/LinkedHashMap;

    .line 22
    #@16
    .line 23
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v1

    #@1a
    .line 27
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v1

    #@1e
    .line 31
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v2

    #@22
    .line 35
    if-eqz v2, :cond_2

    .line 36
    #@24
    .line 37
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v2

    #@28
    .line 41
    check-cast v2, Ljava/util/Map$Entry;

    .line 42
    #@2a
    .line 43
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v3

    #@2e
    .line 47
    check-cast v3, Ljava/lang/String;

    .line 48
    #@30
    .line 49
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v2

    #@34
    .line 53
    check-cast v2, Landroidx/lifecycle/m;

    .line 54
    #@36
    .line 55
    iget-object v2, v2, Landroidx/lifecycle/m;->e:Landroidx/savedstate/a$b;

    .line 56
    #@38
    .line 57
    invoke-interface {v2}, Landroidx/savedstate/a$b;->a()Landroid/os/Bundle;

    .line 58
    .line 59
    #@3b
    .line 60
    move-result-object v2

    #@3c
    .line 61
    sget-object v4, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 62
    #@3e
    .line 63
    invoke-static {v2, v4}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    #@41
    .line 66
    move-result v4

    #@42
    .line 67
    if-nez v4, :cond_1

    .line 68
    #@44
    .line 69
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 70
    .line 71
    #@47
    .line 72
    goto :goto_0

    #@48
    .line 73
    :cond_2
    const/4 v1, 0x0

    #@49
    .line 74
    iput-boolean v1, p0, Lax/b2/n;->b:Z

    .line 75
    #@4b
    .line 76
    return-object v0
.end method

.method public final b()V
    .locals 3

    #@0
    .line 1
    iget-boolean v0, p0, Lax/b2/n;->b:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_2

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/b2/n;->a:Landroidx/savedstate/a;

    .line 6
    #@6
    .line 7
    const-string v1, "androidx.lifecycle.internal.SavedStateHandlesProvider"

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Landroidx/savedstate/a;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    new-instance v1, Landroid/os/Bundle;

    .line 14
    #@e
    .line 15
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v2, p0, Lax/b2/n;->c:Landroid/os/Bundle;

    .line 19
    #@13
    .line 20
    if-eqz v2, :cond_0

    .line 21
    #@15
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 23
    .line 24
    #@18
    .line 25
    :cond_0
    if-eqz v0, :cond_1

    .line 26
    #@1a
    .line 27
    invoke-virtual {v1, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 28
    .line 29
    #@1d
    .line 30
    :cond_1
    iput-object v1, p0, Lax/b2/n;->c:Landroid/os/Bundle;

    .line 31
    #@1f
    .line 32
    const/4 v0, 0x1

    #@20
    .line 33
    iput-boolean v0, p0, Lax/b2/n;->b:Z

    .line 34
    #@22
    .line 35
    iget-object v0, p0, Lax/b2/n;->d:Lax/jp/j;

    .line 36
    #@24
    .line 37
    invoke-virtual {v0}, Lax/jp/j;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    check-cast v0, Lax/b2/o;

    .line 42
    #@2a
    .line 43
    :cond_2
    return-void
.end method
