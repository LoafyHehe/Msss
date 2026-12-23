# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 10 methods • 1 annotations • max 6 registers

.class public final Lax/aa/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/aa/f$b;,
        Lax/aa/f$c;
    }
.end annotation


# static fields
.field public static final c:Lax/aa/f;

.field public static final d:Lax/aa/f;


# instance fields
.field private a:Lax/aa/f$c;

.field private b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/aa/f;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/f;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v1, Lax/aa/f$c;->X:Lax/aa/f$c;

    .line 7
    #@7
    .line 8
    invoke-direct {v0, v1}, Lax/aa/f;->d(Lax/aa/f$c;)Lax/aa/f;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    sput-object v0, Lax/aa/f;->c:Lax/aa/f;

    .line 13
    #@d
    .line 14
    new-instance v0, Lax/aa/f;

    .line 15
    #@f
    .line 16
    invoke-direct {v0}, Lax/aa/f;-><init>()V

    .line 17
    .line 18
    #@12
    .line 19
    sget-object v1, Lax/aa/f$c;->Y:Lax/aa/f$c;

    .line 20
    #@14
    .line 21
    invoke-direct {v0, v1}, Lax/aa/f;->d(Lax/aa/f$c;)Lax/aa/f;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    sput-object v0, Lax/aa/f;->d:Lax/aa/f;

    .line 26
    #@1a
    .line 27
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

.method public static synthetic a(Lax/aa/f;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/aa/f;->b:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static c(Ljava/lang/String;)Lax/aa/f;
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-eqz p0, :cond_2

    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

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
    if-lt v1, v2, :cond_1

    .line 10
    #@a
    .line 11
    const-string v1, "(/|ptid:).*"

    .line 12
    #@c
    .line 13
    invoke-static {v1, p0}, Ljava/util/regex/Pattern;->matches(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v1

    #@10
    .line 17
    if-eqz v1, :cond_0

    .line 18
    #@12
    .line 19
    new-instance v0, Lax/aa/f;

    .line 20
    #@14
    .line 21
    invoke-direct {v0}, Lax/aa/f;-><init>()V

    .line 22
    .line 23
    #@17
    .line 24
    sget-object v1, Lax/aa/f$c;->q:Lax/aa/f$c;

    .line 25
    #@19
    .line 26
    invoke-direct {v0, v1, p0}, Lax/aa/f;->e(Lax/aa/f$c;Ljava/lang/String;)Lax/aa/f;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object p0

    #@1d
    .line 30
    return-object p0

    #@1e
    .line 31
    :cond_0
    const-string p0, "String does not match pattern"

    .line 32
    #@20
    .line 33
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    return-object v0

    #@24
    .line 37
    :cond_1
    const-string p0, "String is shorter than 1"

    .line 38
    #@26
    .line 39
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 40
    .line 41
    #@29
    .line 42
    return-object v0

    #@2a
    .line 43
    :cond_2
    const-string p0, "Value is null"

    .line 44
    #@2c
    .line 45
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 46
    .line 47
    #@2f
    .line 48
    return-object v0
.end method

.method private d(Lax/aa/f$c;)Lax/aa/f;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/f;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/f;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/f;->a:Lax/aa/f$c;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method private e(Lax/aa/f$c;Ljava/lang/String;)Lax/aa/f;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/f;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/f;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/f;->a:Lax/aa/f$c;

    .line 7
    #@7
    .line 8
    iput-object p2, v0, Lax/aa/f;->b:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    return-object v0
.end method


# virtual methods
.method public b()Lax/aa/f$c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/f;->a:Lax/aa/f$c;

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
    instance-of v2, p1, Lax/aa/f;

    .line 10
    #@a
    .line 11
    if-eqz v2, :cond_7

    .line 12
    #@c
    .line 13
    check-cast p1, Lax/aa/f;

    .line 14
    #@e
    .line 15
    iget-object v2, p0, Lax/aa/f;->a:Lax/aa/f$c;

    .line 16
    #@10
    .line 17
    iget-object v3, p1, Lax/aa/f;->a:Lax/aa/f$c;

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
    sget-object v3, Lax/aa/f$a;->a:[I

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
    const/4 p1, 0x3

    #@23
    .line 36
    if-eq v2, p1, :cond_3

    .line 37
    #@25
    .line 38
    return v1

    #@26
    .line 39
    :cond_3
    return v0

    #@27
    .line 40
    :cond_4
    iget-object v2, p0, Lax/aa/f;->b:Ljava/lang/String;

    .line 41
    #@29
    .line 42
    iget-object p1, p1, Lax/aa/f;->b:Ljava/lang/String;

    .line 43
    #@2b
    .line 44
    if-eq v2, p1, :cond_6

    .line 45
    #@2d
    .line 46
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    #@30
    .line 49
    move-result p1

    #@31
    .line 50
    if-eqz p1, :cond_5

    .line 51
    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :cond_5
    return v1

    #@35
    .line 54
    :cond_6
    :goto_0
    return v0

    #@36
    .line 55
    :cond_7
    return v1
.end method

.method public hashCode()I
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/f;->a:Lax/aa/f$c;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/aa/f;->b:Ljava/lang/String;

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
    sget-object v0, Lax/aa/f$b;->b:Lax/aa/f$b;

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
