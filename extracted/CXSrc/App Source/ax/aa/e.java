# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 5 methods • 1 annotations • max 6 registers

.class public Lax/aa/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/aa/e$a;
    }
.end annotation


# instance fields
.field protected final a:Ljava/lang/String;

.field protected final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lax/aa/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lax/aa/d;",
            ">;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    if-eqz p1, :cond_5

    .line 6
    #@6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    const/4 v2, 0x1

    #@b
    .line 12
    if-lt v1, v2, :cond_4

    .line 13
    #@d
    .line 14
    const-string v1, "(/|ptid:).*"

    .line 15
    #@f
    .line 16
    invoke-static {v1, p1}, Ljava/util/regex/Pattern;->matches(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v1

    #@13
    .line 20
    if-eqz v1, :cond_3

    .line 21
    #@15
    .line 22
    iput-object p1, p0, Lax/aa/e;->a:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    if-eqz p2, :cond_2

    .line 25
    #@19
    .line 26
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object p1

    #@1d
    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v1

    #@21
    .line 34
    if-eqz v1, :cond_1

    .line 35
    #@23
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    #@26
    .line 39
    move-result-object v1

    #@27
    .line 40
    check-cast v1, Lax/aa/d;

    .line 41
    #@29
    .line 42
    if-eqz v1, :cond_0

    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_0
    const-string p1, "An item in list \'fields\' is null"

    .line 46
    #@2e
    .line 47
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 48
    .line 49
    #@31
    .line 50
    throw v0

    #@32
    .line 51
    :cond_1
    iput-object p2, p0, Lax/aa/e;->b:Ljava/util/List;

    .line 52
    #@34
    .line 53
    return-void

    #@35
    .line 54
    :cond_2
    const-string p1, "Required value for \'fields\' is null"

    .line 55
    #@37
    .line 56
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 57
    .line 58
    #@3a
    .line 59
    throw v0

    #@3b
    .line 60
    :cond_3
    const-string p1, "String \'templateId\' does not match pattern"

    .line 61
    #@3d
    .line 62
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 63
    .line 64
    #@40
    .line 65
    throw v0

    #@41
    .line 66
    :cond_4
    const-string p1, "String \'templateId\' is shorter than 1"

    .line 67
    #@43
    .line 68
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 69
    .line 70
    #@46
    .line 71
    throw v0

    #@47
    .line 72
    :cond_5
    const-string p1, "Required value for \'templateId\' is null"

    .line 73
    #@49
    .line 74
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 75
    .line 76
    #@4c
    .line 77
    throw v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Lax/aa/e$a;->b:Lax/aa/e$a;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    invoke-virtual {v0, p0, v1}, Lax/r9/c;->j(Ljava/lang/Object;Z)Ljava/lang/String;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    if-ne p1, p0, :cond_0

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
    if-nez p1, :cond_1

    .line 7
    #@7
    .line 8
    return v1

    #@8
    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v2

    #@c
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v3

    #@10
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    if-eqz v2, :cond_5

    .line 22
    #@16
    .line 23
    check-cast p1, Lax/aa/e;

    .line 24
    #@18
    .line 25
    iget-object v2, p0, Lax/aa/e;->a:Ljava/lang/String;

    .line 26
    #@1a
    .line 27
    iget-object v3, p1, Lax/aa/e;->a:Ljava/lang/String;

    .line 28
    #@1c
    .line 29
    if-eq v2, v3, :cond_2

    .line 30
    #@1e
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v2

    #@22
    .line 35
    if-eqz v2, :cond_3

    .line 36
    #@24
    .line 37
    :cond_2
    iget-object v2, p0, Lax/aa/e;->b:Ljava/util/List;

    .line 38
    #@26
    .line 39
    iget-object p1, p1, Lax/aa/e;->b:Ljava/util/List;

    .line 40
    #@28
    .line 41
    if-eq v2, p1, :cond_4

    .line 42
    #@2a
    .line 43
    invoke-interface {v2, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result p1

    #@2e
    .line 47
    if-eqz p1, :cond_3

    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_3
    return v1

    #@32
    .line 51
    :cond_4
    :goto_0
    return v0

    #@33
    .line 52
    :cond_5
    return v1
.end method

.method public hashCode()I
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/e;->a:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/aa/e;->b:Ljava/util/List;

    .line 4
    #@4
    .line 5
    const/4 v2, 0x2

    #@5
    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    const/4 v3, 0x0

    #@8
    .line 9
    aput-object v0, v2, v3

    .line 10
    #@a
    .line 11
    const/4 v0, 0x1

    #@b
    .line 12
    aput-object v1, v2, v0

    .line 13
    #@d
    .line 14
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Lax/aa/e$a;->b:Lax/aa/e$a;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-virtual {v0, p0, v1}, Lax/r9/c;->j(Ljava/lang/Object;Z)Ljava/lang/String;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    return-object v0
.end method
