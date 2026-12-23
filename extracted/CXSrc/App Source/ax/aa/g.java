# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 10 methods • 1 annotations • max 6 registers

.class public final Lax/aa/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/aa/g$b;,
        Lax/aa/g$c;
    }
.end annotation


# static fields
.field public static final c:Lax/aa/g;


# instance fields
.field private a:Lax/aa/g$c;

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/aa/g;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/g;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v1, Lax/aa/g$c;->X:Lax/aa/g$c;

    .line 7
    #@7
    .line 8
    invoke-direct {v0, v1}, Lax/aa/g;->d(Lax/aa/g$c;)Lax/aa/g;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    sput-object v0, Lax/aa/g;->c:Lax/aa/g;

    .line 13
    #@d
    .line 14
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method

.method public static synthetic a(Lax/aa/g;)Ljava/util/List;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/aa/g;->b:Ljava/util/List;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static b(Ljava/util/List;)Lax/aa/g;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lax/aa/g;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-eqz p0, :cond_5

    .line 3
    #@3
    .line 4
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    .line 6
    #@6
    .line 7
    move-result v1

    #@7
    .line 8
    const/4 v2, 0x1

    #@8
    .line 9
    if-lt v1, v2, :cond_4

    .line 10
    #@a
    .line 11
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v1

    #@e
    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v3

    #@12
    .line 19
    if-eqz v3, :cond_3

    .line 20
    #@14
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v3

    #@18
    .line 25
    check-cast v3, Ljava/lang/String;

    .line 26
    #@1a
    .line 27
    if-eqz v3, :cond_2

    .line 28
    #@1c
    .line 29
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v4

    #@20
    .line 33
    if-lt v4, v2, :cond_1

    .line 34
    #@22
    .line 35
    const-string v4, "(/|ptid:).*"

    .line 36
    #@24
    .line 37
    invoke-static {v4, v3}, Ljava/util/regex/Pattern;->matches(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result v3

    #@28
    .line 41
    if-eqz v3, :cond_0

    .line 42
    #@2a
    .line 43
    goto :goto_0

    #@2b
    .line 44
    :cond_0
    const-string p0, "Stringan item in list does not match pattern"

    .line 45
    #@2d
    .line 46
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 47
    .line 48
    #@30
    .line 49
    return-object v0

    #@31
    .line 50
    :cond_1
    const-string p0, "Stringan item in list is shorter than 1"

    .line 51
    #@33
    .line 52
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    return-object v0

    #@37
    .line 56
    :cond_2
    const-string p0, "An item in list is null"

    .line 57
    #@39
    .line 58
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 59
    .line 60
    #@3c
    .line 61
    return-object v0

    #@3d
    .line 62
    :cond_3
    new-instance v0, Lax/aa/g;

    .line 63
    #@3f
    .line 64
    invoke-direct {v0}, Lax/aa/g;-><init>()V

    .line 65
    .line 66
    #@42
    .line 67
    sget-object v1, Lax/aa/g$c;->q:Lax/aa/g$c;

    .line 68
    #@44
    .line 69
    invoke-direct {v0, v1, p0}, Lax/aa/g;->e(Lax/aa/g$c;Ljava/util/List;)Lax/aa/g;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object p0

    #@48
    .line 73
    return-object p0

    #@49
    .line 74
    :cond_4
    const-string p0, "List has fewer than 1 items"

    .line 75
    #@4b
    .line 76
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 77
    .line 78
    #@4e
    .line 79
    return-object v0

    #@4f
    .line 80
    :cond_5
    const-string p0, "Value is null"

    .line 81
    #@51
    .line 82
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    return-object v0
.end method

.method private d(Lax/aa/g$c;)Lax/aa/g;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/g;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/g;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/g;->a:Lax/aa/g$c;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method private e(Lax/aa/g$c;Ljava/util/List;)Lax/aa/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/aa/g$c;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lax/aa/g;"
        }
    .end annotation

    #@0
    .line 1
    new-instance v0, Lax/aa/g;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/g;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/g;->a:Lax/aa/g$c;

    .line 7
    #@7
    .line 8
    iput-object p2, v0, Lax/aa/g;->b:Ljava/util/List;

    .line 9
    #@9
    .line 10
    return-object v0
.end method


# virtual methods
.method public c()Lax/aa/g$c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/g;->a:Lax/aa/g$c;

    .line 2
    #@2
    .line 3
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
    instance-of v2, p1, Lax/aa/g;

    .line 10
    #@a
    .line 11
    if-eqz v2, :cond_7

    .line 12
    #@c
    .line 13
    check-cast p1, Lax/aa/g;

    .line 14
    #@e
    .line 15
    iget-object v2, p0, Lax/aa/g;->a:Lax/aa/g$c;

    .line 16
    #@10
    .line 17
    iget-object v3, p1, Lax/aa/g;->a:Lax/aa/g$c;

    .line 18
    #@12
    .line 19
    if-eq v2, v3, :cond_2

    .line 20
    #@14
    .line 21
    return v1

    #@15
    .line 22
    :cond_2
    sget-object v3, Lax/aa/g$a;->a:[I

    .line 23
    #@17
    .line 24
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v2

    #@1b
    .line 28
    aget v2, v3, v2

    .line 29
    #@1d
    .line 30
    if-eq v2, v0, :cond_4

    .line 31
    #@1f
    .line 32
    const/4 p1, 0x2

    #@20
    .line 33
    if-eq v2, p1, :cond_3

    .line 34
    #@22
    .line 35
    return v1

    #@23
    .line 36
    :cond_3
    return v0

    #@24
    .line 37
    :cond_4
    iget-object v2, p0, Lax/aa/g;->b:Ljava/util/List;

    .line 38
    #@26
    .line 39
    iget-object p1, p1, Lax/aa/g;->b:Ljava/util/List;

    .line 40
    #@28
    .line 41
    if-eq v2, p1, :cond_6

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
    if-eqz p1, :cond_5

    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_5
    return v1

    #@32
    .line 51
    :cond_6
    :goto_0
    return v0

    #@33
    .line 52
    :cond_7
    return v1
.end method

.method public hashCode()I
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/g;->a:Lax/aa/g$c;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/aa/g;->b:Ljava/util/List;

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
    sget-object v0, Lax/aa/g$b;->b:Lax/aa/g$b;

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
