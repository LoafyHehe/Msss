# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 10 methods • 1 annotations • max 6 registers

.class public final Lax/aa/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/aa/c$b;,
        Lax/aa/c$c;
    }
.end annotation


# static fields
.field public static final c:Lax/aa/c;

.field public static final d:Lax/aa/c;

.field public static final e:Lax/aa/c;

.field public static final f:Lax/aa/c;

.field public static final g:Lax/aa/c;


# instance fields
.field private a:Lax/aa/c$c;

.field private b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/aa/c;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v1, Lax/aa/c$c;->X:Lax/aa/c$c;

    .line 7
    #@7
    .line 8
    invoke-direct {v0, v1}, Lax/aa/c;->d(Lax/aa/c$c;)Lax/aa/c;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v0

    #@b
    .line 12
    sput-object v0, Lax/aa/c;->c:Lax/aa/c;

    .line 13
    #@d
    .line 14
    new-instance v0, Lax/aa/c;

    .line 15
    #@f
    .line 16
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 17
    .line 18
    #@12
    .line 19
    sget-object v1, Lax/aa/c$c;->Y:Lax/aa/c$c;

    .line 20
    #@14
    .line 21
    invoke-direct {v0, v1}, Lax/aa/c;->d(Lax/aa/c$c;)Lax/aa/c;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    sput-object v0, Lax/aa/c;->d:Lax/aa/c;

    .line 26
    #@1a
    .line 27
    new-instance v0, Lax/aa/c;

    .line 28
    #@1c
    .line 29
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 30
    .line 31
    #@1f
    .line 32
    sget-object v1, Lax/aa/c$c;->Z:Lax/aa/c$c;

    .line 33
    #@21
    .line 34
    invoke-direct {v0, v1}, Lax/aa/c;->d(Lax/aa/c$c;)Lax/aa/c;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v0

    #@25
    .line 38
    sput-object v0, Lax/aa/c;->e:Lax/aa/c;

    .line 39
    #@27
    .line 40
    new-instance v0, Lax/aa/c;

    .line 41
    #@29
    .line 42
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 43
    .line 44
    #@2c
    .line 45
    sget-object v1, Lax/aa/c$c;->n0:Lax/aa/c$c;

    .line 46
    #@2e
    .line 47
    invoke-direct {v0, v1}, Lax/aa/c;->d(Lax/aa/c$c;)Lax/aa/c;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v0

    #@32
    .line 51
    sput-object v0, Lax/aa/c;->f:Lax/aa/c;

    .line 52
    #@34
    .line 53
    new-instance v0, Lax/aa/c;

    .line 54
    #@36
    .line 55
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 56
    .line 57
    #@39
    .line 58
    sget-object v1, Lax/aa/c$c;->o0:Lax/aa/c$c;

    .line 59
    #@3b
    .line 60
    invoke-direct {v0, v1}, Lax/aa/c;->d(Lax/aa/c$c;)Lax/aa/c;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v0

    #@3f
    .line 64
    sput-object v0, Lax/aa/c;->g:Lax/aa/c;

    .line 65
    #@41
    .line 66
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

.method public static synthetic a(Lax/aa/c;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/aa/c;->b:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static b(Ljava/lang/String;)Lax/aa/c;
    .locals 2

    #@0
    .line 1
    if-eqz p0, :cond_0

    .line 2
    #@2
    .line 3
    new-instance v0, Lax/aa/c;

    .line 4
    #@4
    .line 5
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 6
    .line 7
    #@7
    .line 8
    sget-object v1, Lax/aa/c$c;->q:Lax/aa/c$c;

    .line 9
    #@9
    .line 10
    invoke-direct {v0, v1, p0}, Lax/aa/c;->e(Lax/aa/c$c;Ljava/lang/String;)Lax/aa/c;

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

.method private d(Lax/aa/c$c;)Lax/aa/c;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/c;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/c;->a:Lax/aa/c$c;

    .line 7
    #@7
    .line 8
    return-object v0
.end method

.method private e(Lax/aa/c$c;Ljava/lang/String;)Lax/aa/c;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/c;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/c;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p1, v0, Lax/aa/c;->a:Lax/aa/c$c;

    .line 7
    #@7
    .line 8
    iput-object p2, v0, Lax/aa/c;->b:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    return-object v0
.end method


# virtual methods
.method public c()Lax/aa/c$c;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/c;->a:Lax/aa/c$c;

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
    instance-of v2, p1, Lax/aa/c;

    .line 10
    #@a
    .line 11
    if-eqz v2, :cond_5

    .line 12
    #@c
    .line 13
    check-cast p1, Lax/aa/c;

    .line 14
    #@e
    .line 15
    iget-object v2, p0, Lax/aa/c;->a:Lax/aa/c$c;

    .line 16
    #@10
    .line 17
    iget-object v3, p1, Lax/aa/c;->a:Lax/aa/c$c;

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
    sget-object v3, Lax/aa/c$a;->a:[I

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
    iget-object v2, p0, Lax/aa/c;->b:Ljava/lang/String;

    .line 36
    #@24
    .line 37
    iget-object p1, p1, Lax/aa/c;->b:Ljava/lang/String;

    .line 38
    #@26
    .line 39
    if-eq v2, p1, :cond_4

    .line 40
    #@28
    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    return v0

    #@31
    .line 50
    :cond_5
    return v1

    #@32
    .line 51
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public hashCode()I
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/aa/c;->a:Lax/aa/c$c;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/aa/c;->b:Ljava/lang/String;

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
    sget-object v0, Lax/aa/c$b;->b:Lax/aa/c$b;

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
