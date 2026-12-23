# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 7 methods • 0 annotations • max 8 registers

.class public synthetic Lax/bd/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;
.implements Lax/wc/q0;


# static fields
.field public static final synthetic X:Lax/bd/n0;

.field public static final synthetic Y:Lax/bd/n0;

.field public static final synthetic Z:Lax/bd/n0;

.field public static final synthetic n0:Lax/bd/n0;

.field public static final synthetic o0:Lax/bd/n0;

.field public static final synthetic p0:Lax/bd/n0;

.field public static final synthetic q0:Lax/bd/n0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/n0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/n0;->X:Lax/bd/n0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/n0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/n0;->Y:Lax/bd/n0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/n0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/n0;->Z:Lax/bd/n0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/n0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/n0;->n0:Lax/bd/n0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/n0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/n0;->o0:Lax/bd/n0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/n0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/n0;->p0:Lax/bd/n0;

    .line 48
    #@30
    .line 49
    new-instance v0, Lax/bd/n0;

    .line 50
    #@32
    .line 51
    const/4 v1, 0x6

    #@33
    .line 52
    invoke-direct {v0, v1}, Lax/bd/n0;-><init>(B)V

    .line 53
    .line 54
    #@36
    .line 55
    sput-object v0, Lax/bd/n0;->q0:Lax/bd/n0;

    .line 56
    #@38
    .line 57
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/n0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static c()Ljava/util/Set;
    .locals 3

    #@0
    .line 1
    :try_start_0
    const-string v0, "android.text.EmojiConsistency"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    const-string v1, "getEmojiConsistencySet"

    .line 8
    #@8
    .line 9
    const/4 v2, 0x0

    #@9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v0

    #@11
    .line 18
    if-nez v0, :cond_0

    .line 19
    #@13
    .line 20
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 21
    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :cond_0
    check-cast v0, Ljava/util/Set;

    .line 24
    #@18
    .line 25
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v1

    #@1c
    .line 29
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v2

    #@20
    .line 33
    if-eqz v2, :cond_2

    .line 34
    #@22
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v2

    #@26
    .line 39
    instance-of v2, v2, [I

    .line 40
    #@28
    .line 41
    if-nez v2, :cond_1

    .line 42
    #@2a
    .line 43
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    #@2c
    .line 45
    :cond_2
    return-object v0

    #@2d
    .line 46
    :catchall_0
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 47
    #@2f
    .line 48
    return-object v0
.end method

.method public static d(Lax/np/d;)Lax/np/d;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    instance-of v0, p0, Lax/pp/c;

    .line 5
    #@5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    #@7
    .line 8
    move-object v0, p0

    #@8
    .line 9
    check-cast v0, Lax/pp/c;

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_0
    const/4 v0, 0x0

    #@c
    .line 13
    :goto_0
    if-eqz v0, :cond_2

    .line 14
    #@e
    .line 15
    invoke-virtual {v0}, Lax/pp/c;->p()Lax/np/d;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    if-nez v0, :cond_1

    .line 20
    #@14
    .line 21
    goto :goto_1

    #@15
    .line 22
    :cond_1
    return-object v0

    #@16
    .line 23
    :cond_2
    :goto_1
    return-object p0
.end method

.method public static final e(Lax/jq/c0;Lax/i1/o$d;Ljava/lang/Throwable;Lax/pp/c;)Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    instance-of v0, p3, Lax/jq/e;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    move-object v0, p3

    #@5
    .line 6
    check-cast v0, Lax/jq/e;

    .line 7
    #@7
    .line 8
    iget v1, v0, Lax/jq/e;->o0:I

    .line 9
    #@9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    #@b
    .line 12
    and-int v3, v1, v2

    .line 13
    #@d
    .line 14
    if-eqz v3, :cond_0

    .line 15
    #@f
    .line 16
    sub-int/2addr v1, v2

    #@10
    .line 17
    iput v1, v0, Lax/jq/e;->o0:I

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    new-instance v0, Lax/jq/e;

    .line 21
    #@15
    .line 22
    invoke-direct {v0, p3}, Lax/pp/c;-><init>(Lax/np/d;)V

    .line 23
    .line 24
    #@18
    .line 25
    :goto_0
    iget-object p3, v0, Lax/jq/e;->n0:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    iget v1, v0, Lax/jq/e;->o0:I

    .line 28
    #@1c
    .line 29
    const/4 v2, 0x1

    #@1d
    .line 30
    if-eqz v1, :cond_2

    .line 31
    #@1f
    .line 32
    if-ne v1, v2, :cond_1

    .line 33
    #@21
    .line 34
    iget-object p2, v0, Lax/jq/e;->Z:Ljava/lang/Throwable;

    .line 35
    #@23
    .line 36
    :try_start_0
    invoke-static {p3}, Lax/jp/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    #@26
    .line 39
    goto :goto_1

    #@27
    .line 40
    :catchall_0
    move-exception p0

    #@28
    .line 41
    goto :goto_2

    #@29
    .line 42
    :cond_1
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    #@2b
    .line 44
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 45
    .line 46
    #@2e
    .line 47
    const/4 p0, 0x0

    #@2f
    .line 48
    return-object p0

    #@30
    .line 49
    :cond_2
    invoke-static {p3}, Lax/jp/i;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    #@33
    .line 52
    :try_start_1
    iput-object p2, v0, Lax/jq/e;->Z:Ljava/lang/Throwable;

    .line 53
    #@35
    .line 54
    iput v2, v0, Lax/jq/e;->o0:I

    .line 55
    #@37
    .line 56
    invoke-virtual {p1, p0, p2, v0}, Lax/i1/o$d;->b(Ljava/lang/Object;Ljava/lang/Object;Lax/pp/c;)Ljava/lang/Object;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@3b
    .line 60
    sget-object p1, Lax/op/a;->q:Lax/op/a;

    .line 61
    #@3d
    .line 62
    if-ne p0, p1, :cond_3

    .line 63
    #@3f
    .line 64
    return-object p1

    #@40
    .line 65
    :cond_3
    :goto_1
    sget-object p0, Lax/jp/m;->a:Lax/jp/m;

    .line 66
    #@42
    .line 67
    return-object p0

    #@43
    .line 68
    :goto_2
    if-eqz p2, :cond_4

    .line 69
    #@45
    .line 70
    if-eq p2, p0, :cond_4

    .line 71
    #@47
    .line 72
    invoke-static {p0, p2}, Lax/bd/q0;->b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    #@4a
    .line 75
    :cond_4
    throw p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/n0;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    new-instance v0, Lax/wc/c;

    .line 7
    #@7
    .line 8
    invoke-direct {v0}, Lax/wc/c;-><init>()V

    .line 9
    .line 10
    #@a
    .line 11
    return-object v0

    #@b
    .line 12
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 13
    #@d
    .line 14
    sget-object v0, Lax/xc/fd;->X:Lax/xc/fd;

    .line 15
    #@f
    .line 16
    invoke-virtual {v0}, Lax/xc/fd;->b()Lax/xc/gd;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v0

    #@13
    .line 20
    invoke-interface {v0}, Lax/xc/gd;->g()Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v0

    #@17
    .line 24
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v0

    #@1b
    .line 28
    return-object v0

    #@1c
    .line 29
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 30
    #@1e
    .line 31
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 32
    #@20
    .line 33
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    invoke-interface {v0}, Lax/xc/rb;->p0()J

    .line 38
    .line 39
    #@27
    .line 40
    move-result-wide v0

    #@28
    .line 41
    long-to-int v1, v0

    #@29
    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    #@2c
    .line 45
    move-result-object v0

    #@2d
    .line 46
    return-object v0

    #@2e
    .line 47
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 48
    #@30
    .line 49
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 50
    #@32
    .line 51
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    invoke-interface {v0}, Lax/xc/rb;->j0()Ljava/lang/String;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v0

    #@3a
    .line 59
    return-object v0

    #@3b
    .line 60
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 61
    #@3d
    .line 62
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 63
    #@3f
    .line 64
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 65
    .line 66
    #@42
    .line 67
    move-result-object v0

    #@43
    .line 68
    invoke-interface {v0}, Lax/xc/rb;->f()Ljava/lang/String;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v0

    #@47
    .line 72
    return-object v0

    #@48
    .line 73
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 74
    #@4a
    .line 75
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 76
    #@4c
    .line 77
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v0

    #@50
    .line 81
    invoke-interface {v0}, Lax/xc/rb;->w()J

    .line 82
    .line 83
    #@53
    .line 84
    move-result-wide v0

    #@54
    .line 85
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v0

    #@58
    .line 89
    return-object v0

    #@59
    .line 90
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 91
    #@5b
    .line 92
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 93
    #@5d
    .line 94
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v0

    #@61
    .line 98
    invoke-interface {v0}, Lax/xc/rb;->w0()J

    .line 99
    .line 100
    #@64
    .line 101
    move-result-wide v0

    #@65
    .line 102
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v0

    #@69
    .line 106
    return-object v0

    #@6a
    .line 107
    :pswitch_6
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 108
    #@6c
    .line 109
    sget-object v0, Lax/xc/fd;->X:Lax/xc/fd;

    .line 110
    #@6e
    .line 111
    invoke-virtual {v0}, Lax/xc/fd;->b()Lax/xc/gd;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v0

    #@72
    .line 115
    invoke-interface {v0}, Lax/xc/gd;->e()Z

    .line 116
    .line 117
    #@75
    .line 118
    move-result v0

    #@76
    .line 119
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object v0

    #@7a
    .line 123
    return-object v0

    #@7b
    .line 124
    nop

    #@7c
    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lax/je/m;FF)V
    .locals 0

    #@0
    const/4 p0, 0x0

    #@1
    throw p0
.end method
