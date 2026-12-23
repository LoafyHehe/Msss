# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 9 fields • 13 methods • 1 annotations • max 6 registers

.class public final Lax/aa/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/aa/b$b;,
        Lax/aa/b$c;
    }
.end annotation


# static fields
.field public static final d:Lax/aa/b;

.field public static final e:Lax/aa/b;

.field public static final f:Lax/aa/b;

.field public static final g:Lax/aa/b;

.field public static final h:Lax/aa/b;

.field public static final i:Lax/aa/b;


# instance fields
.field private a:Lax/aa/b$c;

.field private b:Ljava/lang/String;

.field private c:Lax/aa/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/aa/b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v1, Lax/aa/b$c;->X:Lax/aa/b$c;

    .line 7
    #@7
    .line 8
    invoke-direct {v0, v1}, Lax/aa/b;->f(Lax/aa/b$c;)Lax/aa/b;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    sput-object v0, Lax/aa/b;->d:Lax/aa/b;

    .line 13
    #@d
    .line 14
    new-instance v0, Lax/aa/b;

    .line 15
    #@f
    .line 16
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 17
    .line 18
    #@12
    .line 19
    sget-object v1, Lax/aa/b$c;->Y:Lax/aa/b$c;

    .line 20
    #@14
    .line 21
    invoke-direct {v0, v1}, Lax/aa/b;->f(Lax/aa/b$c;)Lax/aa/b;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    sput-object v0, Lax/aa/b;->e:Lax/aa/b;

    .line 26
    #@1a
    .line 27
    new-instance v0, Lax/aa/b;

    .line 28
    #@1c
    .line 29
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 30
    .line 31
    #@1f
    .line 32
    sget-object v1, Lax/aa/b$c;->n0:Lax/aa/b$c;

    .line 33
    #@21
    .line 34
    invoke-direct {v0, v1}, Lax/aa/b;->f(Lax/aa/b$c;)Lax/aa/b;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v0

    #@25
    .line 38
    sput-object v0, Lax/aa/b;->f:Lax/aa/b;

    .line 39
    #@27
    .line 40
    new-instance v0, Lax/aa/b;

    .line 41
    #@29
    .line 42
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 43
    .line 44
    #@2c
    .line 45
    sget-object v1, Lax/aa/b$c;->o0:Lax/aa/b$c;

    .line 46
    #@2e
    .line 47
    invoke-direct {v0, v1}, Lax/aa/b;->f(Lax/aa/b$c;)Lax/aa/b;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v0

    #@32
    .line 51
    sput-object v0, Lax/aa/b;->g:Lax/aa/b;

    .line 52
    #@34
    .line 53
    new-instance v0, Lax/aa/b;

    .line 54
    #@36
    .line 55
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 56
    .line 57
    #@39
    .line 58
    sget-object v1, Lax/aa/b$c;->p0:Lax/aa/b$c;

    .line 59
    #@3b
    .line 60
    invoke-direct {v0, v1}, Lax/aa/b;->f(Lax/aa/b$c;)Lax/aa/b;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v0

    #@3f
    .line 64
    sput-object v0, Lax/aa/b;->h:Lax/aa/b;

    .line 65
    #@41
    .line 66
    new-instance v0, Lax/aa/b;

    .line 67
    #@43
    .line 68
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 69
    .line 70
    #@46
    .line 71
    sget-object v1, Lax/aa/b$c;->q0:Lax/aa/b$c;

    .line 72
    #@48
    .line 73
    invoke-direct {v0, v1}, Lax/aa/b;->f(Lax/aa/b$c;)Lax/aa/b;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v0

    #@4c
    .line 77
    sput-object v0, Lax/aa/b;->i:Lax/aa/b;

    .line 78
    #@4e
    .line 79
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

.method public static synthetic a(Lax/aa/b;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/aa/b;->b:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lax/aa/b;)Lax/aa/c;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/aa/b;->c:Lax/aa/c;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static c(Lax/aa/c;)Lax/aa/b;
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_0

    .line 2
    #@2
    .line 3
    new-instance v0, Lax/aa/b;

    .line 4
    #@4
    .line 5
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/aa/b$c;->Z:Lax/aa/b$c;

    .line 9
    #@9
    .line 10
    invoke-direct {v0, v1, p0}, Lax/aa/b;->g(Lax/aa/b$c;Lax/aa/c;)Lax/aa/b;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p0

    #@d
    .line 14
    return-object p0

    #@e
    .line 15
    :cond_0
    const-string p0, "Value is null"

    .line 16
    #@10
    .line 17
    invoke-static {p0}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    const/4 p0, 0x0

    #@14
    .line 21
    return-object p0
.end method

.method public static e(Ljava/lang/String;)Lax/aa/b;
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
    new-instance v0, Lax/aa/b;

    .line 20
    #@14
    .line 21
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 22
    .line 23
    #@17
    .line 24
    sget-object v1, Lax/aa/b$c;->q:Lax/aa/b$c;

    .line 25
    #@19
    .line 26
    invoke-direct {v0, v1, p0}, Lax/aa/b;->h(Lax/aa/b$c;Ljava/lang/String;)Lax/aa/b;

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

.method private f(Lax/aa/b$c;)Lax/aa/b;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/b;->a:Lax/aa/b$c;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method private g(Lax/aa/b$c;Lax/aa/c;)Lax/aa/b;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/b;->a:Lax/aa/b$c;

    .line 7
    #@7
    .line 8
    iput-object p2, v0, Lax/aa/b;->c:Lax/aa/c;

    .line 9
    #@9
    .line 10
    return-object v0
.end method

.method private h(Lax/aa/b$c;Ljava/lang/String;)Lax/aa/b;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/b;->a:Lax/aa/b$c;

    .line 7
    #@7
    .line 8
    iput-object p2, v0, Lax/aa/b;->b:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    return-object v0
.end method


# virtual methods
.method public d()Lax/aa/b$c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/b;->a:Lax/aa/b$c;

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
    instance-of v2, p1, Lax/aa/b;

    .line 10
    #@a
    .line 11
    if-eqz v2, :cond_7

    .line 12
    #@c
    .line 13
    check-cast p1, Lax/aa/b;

    .line 14
    #@e
    .line 15
    iget-object v2, p0, Lax/aa/b;->a:Lax/aa/b$c;

    .line 16
    #@10
    .line 17
    iget-object v3, p1, Lax/aa/b;->a:Lax/aa/b$c;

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
    sget-object v3, Lax/aa/b$a;->a:[I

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
    packed-switch v2, :pswitch_data_0

    .line 31
    .line 32
    #@20
    .line 33
    return v1

    #@21
    .line 34
    :pswitch_0
    return v0

    #@22
    .line 35
    :pswitch_1
    iget-object v2, p0, Lax/aa/b;->c:Lax/aa/c;

    .line 36
    #@24
    .line 37
    iget-object p1, p1, Lax/aa/b;->c:Lax/aa/c;

    .line 38
    #@26
    .line 39
    if-eq v2, p1, :cond_4

    .line 40
    #@28
    .line 41
    invoke-virtual {v2, p1}, Lax/aa/c;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result p1

    #@2c
    .line 45
    if-eqz p1, :cond_3

    .line 46
    #@2e
    .line 47
    goto :goto_0

    #@2f
    .line 48
    :cond_3
    return v1

    #@30
    .line 49
    :cond_4
    :goto_0
    :pswitch_2
    return v0

    #@31
    .line 50
    :pswitch_3
    iget-object v2, p0, Lax/aa/b;->b:Ljava/lang/String;

    .line 51
    #@33
    .line 52
    iget-object p1, p1, Lax/aa/b;->b:Ljava/lang/String;

    .line 53
    #@35
    .line 54
    if-eq v2, p1, :cond_6

    .line 55
    #@37
    .line 56
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    #@3a
    .line 59
    move-result p1

    #@3b
    .line 60
    if-eqz p1, :cond_5

    .line 61
    #@3d
    .line 62
    goto :goto_1

    #@3e
    .line 63
    :cond_5
    return v1

    #@3f
    .line 64
    :cond_6
    :goto_1
    return v0

    #@40
    .line 65
    :cond_7
    return v1

    #@41
    .line 66
    nop

    #@42
    .line 67
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public hashCode()I
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/b;->a:Lax/aa/b$c;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/aa/b;->b:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/aa/b;->c:Lax/aa/c;

    .line 6
    #@6
    .line 7
    const/4 v3, 0x3

    #@7
    .line 8
    new-array v3, v3, [Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    const/4 v4, 0x0

    #@a
    .line 11
    aput-object v0, v3, v4

    .line 12
    #@c
    .line 13
    const/4 v0, 0x1

    #@d
    .line 14
    aput-object v1, v3, v0

    .line 15
    #@f
    .line 16
    const/4 v0, 0x2

    #@10
    .line 17
    aput-object v2, v3, v0

    .line 18
    #@12
    .line 19
    invoke-static {v3}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 20
    .line 21
    #@15
    .line 22
    move-result v0

    #@16
    .line 23
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v1

    #@1a
    .line 27
    mul-int/lit8 v1, v1, 0x1f

    .line 28
    #@1c
    .line 29
    add-int/2addr v1, v0

    #@1d
    .line 30
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    sget-object v0, Lax/aa/b$b;->b:Lax/aa/b$b;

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
