# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 10 fields • 6 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/bd/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/k;
.implements Lax/bd/l0;
.implements Lax/ag/f;


# static fields
.field public static final synthetic X:Lax/bd/j;

.field public static final synthetic Y:Lax/bd/j;

.field public static final synthetic Z:Lax/bd/j;

.field public static final synthetic n0:Lax/bd/j;

.field public static final synthetic o0:Lax/bd/j;

.field public static final synthetic p0:Lax/bd/j;

.field public static final synthetic q0:Lax/bd/j;

.field public static final synthetic r0:Lax/bd/j;

.field public static final synthetic s0:Lax/bd/j;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/j;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/j;->X:Lax/bd/j;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/j;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/j;->Y:Lax/bd/j;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/j;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/j;->Z:Lax/bd/j;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/j;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/j;->n0:Lax/bd/j;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/j;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/j;->o0:Lax/bd/j;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/j;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/j;->p0:Lax/bd/j;

    .line 48
    #@30
    .line 49
    new-instance v0, Lax/bd/j;

    .line 50
    #@32
    .line 51
    const/4 v1, 0x6

    #@33
    .line 52
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 53
    .line 54
    #@36
    .line 55
    sput-object v0, Lax/bd/j;->q0:Lax/bd/j;

    .line 56
    #@38
    .line 57
    new-instance v0, Lax/bd/j;

    .line 58
    #@3a
    .line 59
    const/4 v1, 0x7

    #@3b
    .line 60
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 61
    .line 62
    #@3e
    .line 63
    sput-object v0, Lax/bd/j;->r0:Lax/bd/j;

    .line 64
    #@40
    .line 65
    new-instance v0, Lax/bd/j;

    .line 66
    #@42
    .line 67
    const/16 v1, 0xa

    .line 68
    #@44
    .line 69
    invoke-direct {v0, v1}, Lax/bd/j;-><init>(B)V

    .line 70
    .line 71
    #@47
    .line 72
    sput-object v0, Lax/bd/j;->s0:Lax/bd/j;

    .line 73
    #@49
    .line 74
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/j;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static b(I)I
    .locals 5

    #@0
    .line 1
    const/4 v0, 0x6

    #@1
    .line 2
    new-array v1, v0, [I

    .line 3
    #@3
    .line 4
    fill-array-data v1, :array_0

    .line 5
    .line 6
    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    :goto_0
    if-ge v2, v0, :cond_2

    .line 9
    #@9
    .line 10
    aget v3, v1, v2

    .line 11
    #@b
    .line 12
    add-int/lit8 v4, v3, -0x1

    .line 13
    #@d
    .line 14
    if-eqz v3, :cond_1

    .line 15
    #@f
    .line 16
    if-ne v4, p0, :cond_0

    .line 17
    #@11
    .line 18
    return v3

    #@12
    .line 19
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_1
    const/4 p0, 0x0

    #@16
    .line 23
    throw p0

    #@17
    .line 24
    :cond_2
    const/4 p0, 0x1

    #@18
    .line 25
    return p0

    #@19
    .line 26
    nop

    #@1a
    .line 27
    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
    .end array-data
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/j;->q:B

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
    sget-object v0, Lax/xc/nb;->X:Lax/xc/nb;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/xc/nb;->q:Lax/mf/u;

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
    check-cast v0, Lax/xc/ob;

    .line 17
    #@11
    .line 18
    invoke-interface {v0}, Lax/xc/ob;->a()Z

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
    sget-object v0, Lax/xc/ae;->X:Lax/xc/ae;

    .line 30
    #@1e
    .line 31
    iget-object v0, v0, Lax/xc/ae;->q:Lax/mf/u;

    .line 32
    #@20
    .line 33
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    check-cast v0, Lax/xc/be;

    .line 38
    #@26
    .line 39
    invoke-interface {v0}, Lax/xc/be;->b()Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v0

    #@2a
    .line 43
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    return-object v0

    #@2f
    .line 48
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 49
    #@31
    .line 50
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 51
    #@33
    .line 52
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v0

    #@37
    .line 56
    invoke-interface {v0}, Lax/xc/rb;->R()Ljava/lang/String;

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-object v0

    #@3b
    .line 60
    return-object v0

    #@3c
    .line 61
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 62
    #@3e
    .line 63
    sget-object v0, Lax/xc/cd;->X:Lax/xc/cd;

    .line 64
    #@40
    .line 65
    invoke-virtual {v0}, Lax/xc/cd;->a()Lax/xc/dd;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v0

    #@44
    .line 69
    invoke-interface {v0}, Lax/xc/dd;->e()J

    .line 70
    .line 71
    #@47
    .line 72
    move-result-wide v0

    #@48
    .line 73
    long-to-int v1, v0

    #@49
    .line 74
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object v0

    #@4d
    .line 78
    return-object v0

    #@4e
    .line 79
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 80
    #@50
    .line 81
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 82
    #@52
    .line 83
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 84
    .line 85
    #@55
    .line 86
    move-result-object v0

    #@56
    .line 87
    invoke-interface {v0}, Lax/xc/rb;->q()J

    .line 88
    .line 89
    #@59
    .line 90
    move-result-wide v0

    #@5a
    .line 91
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 92
    .line 93
    #@5d
    .line 94
    move-result-object v0

    #@5e
    .line 95
    return-object v0

    #@5f
    .line 96
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 97
    #@61
    .line 98
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 99
    #@63
    .line 100
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 101
    .line 102
    #@66
    .line 103
    move-result-object v0

    #@67
    .line 104
    invoke-interface {v0}, Lax/xc/rb;->E()J

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-wide v0

    #@6b
    .line 108
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v0

    #@6f
    .line 112
    return-object v0

    #@70
    .line 113
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 114
    #@72
    .line 115
    sget-object v0, Lax/xc/ld;->X:Lax/xc/ld;

    .line 116
    #@74
    .line 117
    iget-object v0, v0, Lax/xc/ld;->q:Lax/mf/u;

    .line 118
    #@76
    .line 119
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object v0

    #@7a
    .line 123
    check-cast v0, Lax/xc/md;

    .line 124
    #@7c
    .line 125
    invoke-interface {v0}, Lax/xc/md;->a()Z

    .line 126
    .line 127
    #@7f
    .line 128
    move-result v0

    #@80
    .line 129
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    #@83
    .line 132
    move-result-object v0

    #@84
    .line 133
    return-object v0

    #@85
    .line 134
    nop

    #@86
    .line 135
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic d(Lax/ag/b0;)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    invoke-static {p1}, Lcom/google/firebase/analytics/connector/internal/AnalyticsConnectorRegistrar;->zza(Lax/ag/d;)Lax/xf/a;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public synthetic e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    const/4 p1, 0x0

    #@1
    .line 2
    return-object p1
.end method
