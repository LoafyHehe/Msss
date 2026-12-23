# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 4 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bd/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;
.implements Lax/xg/d;


# static fields
.field public static final synthetic X:Lax/bd/r0;

.field public static final synthetic Y:Lax/bd/r0;

.field public static final synthetic Z:Lax/bd/r0;

.field public static final synthetic n0:Lax/bd/r0;

.field public static final synthetic o0:Lax/bd/r0;

.field public static final synthetic p0:Lax/bd/r0;

.field public static q0:Lax/a0/c;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/r0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/r0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/r0;->X:Lax/bd/r0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/r0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/r0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/r0;->Y:Lax/bd/r0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/r0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/r0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/r0;->Z:Lax/bd/r0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/r0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/r0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/r0;->n0:Lax/bd/r0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/r0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/r0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/r0;->o0:Lax/bd/r0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/r0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/r0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/r0;->p0:Lax/bd/r0;

    .line 48
    #@30
    .line 49
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/r0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static final b(Lax/jq/b;Lax/pp/c;)Ljava/lang/Object;
    .locals 4

    #@0
    .line 1
    instance-of v0, p1, Lax/jq/v;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    move-object v0, p1

    #@5
    .line 6
    check-cast v0, Lax/jq/v;

    .line 7
    #@7
    .line 8
    iget v1, v0, Lax/jq/v;->p0:I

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
    iput v1, v0, Lax/jq/v;->p0:I

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    new-instance v0, Lax/jq/v;

    .line 21
    #@15
    .line 22
    invoke-direct {v0, p1}, Lax/pp/c;-><init>(Lax/np/d;)V

    .line 23
    .line 24
    #@18
    .line 25
    :goto_0
    iget-object p1, v0, Lax/jq/v;->o0:Ljava/lang/Object;

    .line 26
    #@1a
    .line 27
    iget v1, v0, Lax/jq/v;->p0:I

    .line 28
    #@1c
    .line 29
    sget-object v2, Lax/kq/m;->a:Lax/kc/b;

    .line 30
    #@1e
    .line 31
    const/4 v3, 0x1

    #@1f
    .line 32
    if-eqz v1, :cond_2

    .line 33
    #@21
    .line 34
    if-ne v1, v3, :cond_1

    .line 35
    #@23
    .line 36
    iget-object p0, v0, Lax/jq/v;->n0:Lax/jq/u;

    .line 37
    #@25
    .line 38
    iget-object v0, v0, Lax/jq/v;->Z:Lax/xp/q;

    .line 39
    #@27
    .line 40
    :try_start_0
    invoke-static {p1}, Lax/jp/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lax/kq/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    #@2a
    .line 43
    goto :goto_2

    #@2b
    .line 44
    :catch_0
    move-exception p1

    #@2c
    .line 45
    goto :goto_1

    #@2d
    .line 46
    :cond_1
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    #@2f
    .line 48
    invoke-static {p0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    const/4 p0, 0x0

    #@33
    .line 52
    return-object p0

    #@34
    .line 53
    :cond_2
    invoke-static {p1}, Lax/jp/i;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    #@37
    .line 56
    new-instance p1, Lax/xp/q;

    .line 57
    #@39
    .line 58
    invoke-direct {p1}, Lax/xp/q;-><init>()V

    .line 59
    .line 60
    #@3c
    .line 61
    iput-object v2, p1, Lax/xp/q;->q:Ljava/lang/Object;

    .line 62
    #@3e
    .line 63
    new-instance v1, Lax/jq/u;

    .line 64
    #@40
    .line 65
    invoke-direct {v1, p1}, Lax/jq/u;-><init>(Lax/xp/q;)V

    .line 66
    .line 67
    #@43
    .line 68
    :try_start_1
    iput-object p1, v0, Lax/jq/v;->Z:Lax/xp/q;

    .line 69
    #@45
    .line 70
    iput-object v1, v0, Lax/jq/v;->n0:Lax/jq/u;

    .line 71
    #@47
    .line 72
    iput v3, v0, Lax/jq/v;->p0:I

    .line 73
    #@49
    .line 74
    invoke-interface {p0, v1, v0}, Lax/jq/b;->e(Lax/jq/c;Lax/pp/c;)Ljava/lang/Object;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object p0
    :try_end_1
    .catch Lax/kq/a; {:try_start_1 .. :try_end_1} :catch_1

    #@4d
    .line 78
    sget-object v0, Lax/op/a;->q:Lax/op/a;

    .line 79
    #@4f
    .line 80
    if-ne p0, v0, :cond_3

    .line 81
    #@51
    .line 82
    return-object v0

    #@52
    .line 83
    :cond_3
    move-object v0, p1

    #@53
    .line 84
    goto :goto_2

    #@54
    .line 85
    :catch_1
    move-exception p0

    #@55
    .line 86
    move-object v0, p1

    #@56
    .line 87
    move-object p1, p0

    #@57
    .line 88
    move-object p0, v1

    #@58
    .line 89
    :goto_1
    iget-object v1, p1, Lax/kq/a;->q:Lax/jq/c;

    .line 90
    #@5a
    .line 91
    if-ne v1, p0, :cond_5

    .line 92
    #@5c
    .line 93
    :goto_2
    iget-object p0, v0, Lax/xp/q;->q:Ljava/lang/Object;

    .line 94
    #@5e
    .line 95
    if-eq p0, v2, :cond_4

    .line 96
    #@60
    .line 97
    return-object p0

    #@61
    .line 98
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 99
    #@63
    .line 100
    const-string p1, "Expected at least one element"

    .line 101
    #@65
    .line 102
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    #@68
    .line 105
    throw p0

    #@69
    .line 106
    :cond_5
    throw p1
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/r0;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 7
    #@7
    .line 8
    sget-object v0, Lax/xc/gc;->X:Lax/xc/gc;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/xc/gc;->q:Lax/mf/u;

    .line 11
    #@b
    .line 12
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v0

    #@f
    .line 16
    check-cast v0, Lax/xc/hc;

    .line 17
    #@11
    .line 18
    invoke-interface {v0}, Lax/xc/hc;->d()Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v0

    #@15
    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v0

    #@19
    .line 26
    return-object v0

    #@1a
    .line 27
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 28
    #@1c
    .line 29
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 30
    #@1e
    .line 31
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v0

    #@22
    .line 35
    invoke-interface {v0}, Lax/xc/rb;->r()J

    .line 36
    .line 37
    #@25
    .line 38
    move-result-wide v0

    #@26
    .line 39
    long-to-int v1, v0

    #@27
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v0

    #@2b
    .line 44
    return-object v0

    #@2c
    .line 45
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 46
    #@2e
    .line 47
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 48
    #@30
    .line 49
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v0

    #@34
    .line 53
    invoke-interface {v0}, Lax/xc/rb;->e()J

    .line 54
    .line 55
    #@37
    .line 56
    move-result-wide v0

    #@38
    .line 57
    long-to-int v1, v0

    #@39
    .line 58
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-object v0

    #@3d
    .line 62
    return-object v0

    #@3e
    .line 63
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 64
    #@40
    .line 65
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 66
    #@42
    .line 67
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v0

    #@46
    .line 71
    invoke-interface {v0}, Lax/xc/rb;->u0()J

    .line 72
    .line 73
    #@49
    .line 74
    move-result-wide v0

    #@4a
    .line 75
    long-to-int v1, v0

    #@4b
    .line 76
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object v0

    #@4f
    .line 80
    return-object v0

    #@50
    .line 81
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 82
    #@52
    .line 83
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 84
    #@54
    .line 85
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v0

    #@58
    .line 89
    invoke-interface {v0}, Lax/xc/rb;->v0()J

    .line 90
    .line 91
    #@5b
    .line 92
    move-result-wide v0

    #@5c
    .line 93
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    #@5f
    .line 96
    move-result-object v0

    #@60
    .line 97
    return-object v0

    #@61
    .line 98
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 99
    #@63
    .line 100
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 101
    #@65
    .line 102
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 103
    .line 104
    #@68
    .line 105
    move-result-object v0

    #@69
    .line 106
    invoke-interface {v0}, Lax/xc/rb;->q0()J

    .line 107
    .line 108
    #@6c
    .line 109
    move-result-wide v0

    #@6d
    .line 110
    long-to-int v1, v0

    #@6e
    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    #@71
    .line 114
    move-result-object v0

    #@72
    .line 115
    return-object v0

    #@73
    .line 116
    nop

    #@74
    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
