# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 10 fields • 3 methods • 0 annotations • max 16 registers

.class public final Lax/bd/o4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final X:[Ljava/lang/String;

.field public static final Y:[Ljava/lang/String;

.field public static final synthetic Z:Lax/bd/o4;

.field public static final synthetic n0:Lax/bd/o4;

.field public static final synthetic o0:Lax/bd/o4;

.field public static final synthetic p0:Lax/bd/o4;

.field public static final synthetic q0:Lax/bd/o4;

.field public static final synthetic r0:Lax/bd/o4;

.field public static final synthetic s0:Lax/bd/o4;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 16

    #@0
    .line 1
    const-string v13, "session_number"

    .line 2
    #@2
    .line 3
    const-string v14, "session_id"

    .line 4
    #@4
    .line 5
    const-string v0, "firebase_last_notification"

    .line 6
    #@6
    .line 7
    const-string v1, "first_open_time"

    .line 8
    #@8
    .line 9
    const-string v2, "first_visit_time"

    .line 10
    #@a
    .line 11
    const-string v3, "last_deep_link_referrer"

    .line 12
    #@c
    .line 13
    const-string v4, "user_id"

    .line 14
    #@e
    .line 15
    const-string v5, "last_advertising_id_reset"

    .line 16
    #@10
    .line 17
    const-string v6, "first_open_after_install"

    .line 18
    #@12
    .line 19
    const-string v7, "lifetime_user_engagement"

    .line 20
    #@14
    .line 21
    const-string v8, "session_user_engagement"

    .line 22
    #@16
    .line 23
    const-string v9, "non_personalized_ads"

    .line 24
    #@18
    .line 25
    const-string v10, "ga_session_number"

    .line 26
    #@1a
    .line 27
    const-string v11, "ga_session_id"

    .line 28
    #@1c
    .line 29
    const-string v12, "last_gclid"

    .line 30
    #@1e
    .line 31
    filled-new-array/range {v0 .. v14}, [Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v0

    #@22
    .line 35
    sput-object v0, Lax/bd/o4;->X:[Ljava/lang/String;

    .line 36
    #@24
    .line 37
    const-string v14, "_sno"

    .line 38
    #@26
    .line 39
    const-string v15, "_sid"

    .line 40
    #@28
    .line 41
    const-string v1, "_ln"

    .line 42
    #@2a
    .line 43
    const-string v2, "_fot"

    .line 44
    #@2c
    .line 45
    const-string v3, "_fvt"

    .line 46
    #@2e
    .line 47
    const-string v4, "_ldl"

    .line 48
    #@30
    .line 49
    const-string v5, "_id"

    .line 50
    #@32
    .line 51
    const-string v6, "_lair"

    .line 52
    #@34
    .line 53
    const-string v7, "_fi"

    .line 54
    #@36
    .line 55
    const-string v8, "_lte"

    .line 56
    #@38
    .line 57
    const-string v9, "_se"

    .line 58
    #@3a
    .line 59
    const-string v10, "_npa"

    .line 60
    #@3c
    .line 61
    const-string v11, "_sno"

    .line 62
    #@3e
    .line 63
    const-string v12, "_sid"

    .line 64
    #@40
    .line 65
    const-string v13, "_lgclid"

    .line 66
    #@42
    .line 67
    filled-new-array/range {v1 .. v15}, [Ljava/lang/String;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v0

    #@46
    .line 71
    sput-object v0, Lax/bd/o4;->Y:[Ljava/lang/String;

    .line 72
    #@48
    .line 73
    new-instance v0, Lax/bd/o4;

    .line 74
    #@4a
    .line 75
    const/4 v1, 0x1

    #@4b
    .line 76
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 77
    .line 78
    #@4e
    .line 79
    sput-object v0, Lax/bd/o4;->Z:Lax/bd/o4;

    .line 80
    #@50
    .line 81
    new-instance v0, Lax/bd/o4;

    .line 82
    #@52
    .line 83
    const/4 v1, 0x2

    #@53
    .line 84
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 85
    .line 86
    #@56
    .line 87
    sput-object v0, Lax/bd/o4;->n0:Lax/bd/o4;

    .line 88
    #@58
    .line 89
    new-instance v0, Lax/bd/o4;

    .line 90
    #@5a
    .line 91
    const/4 v1, 0x3

    #@5b
    .line 92
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 93
    .line 94
    #@5e
    .line 95
    sput-object v0, Lax/bd/o4;->o0:Lax/bd/o4;

    .line 96
    #@60
    .line 97
    new-instance v0, Lax/bd/o4;

    .line 98
    #@62
    .line 99
    const/4 v1, 0x4

    #@63
    .line 100
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 101
    .line 102
    #@66
    .line 103
    sput-object v0, Lax/bd/o4;->p0:Lax/bd/o4;

    .line 104
    #@68
    .line 105
    new-instance v0, Lax/bd/o4;

    .line 106
    #@6a
    .line 107
    const/4 v1, 0x5

    #@6b
    .line 108
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 109
    .line 110
    #@6e
    .line 111
    sput-object v0, Lax/bd/o4;->q0:Lax/bd/o4;

    .line 112
    #@70
    .line 113
    new-instance v0, Lax/bd/o4;

    .line 114
    #@72
    .line 115
    const/4 v1, 0x6

    #@73
    .line 116
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 117
    .line 118
    #@76
    .line 119
    sput-object v0, Lax/bd/o4;->r0:Lax/bd/o4;

    .line 120
    #@78
    .line 121
    new-instance v0, Lax/bd/o4;

    .line 122
    #@7a
    .line 123
    const/4 v1, 0x7

    #@7b
    .line 124
    invoke-direct {v0, v1}, Lax/bd/o4;-><init>(B)V

    .line 125
    .line 126
    #@7e
    .line 127
    sput-object v0, Lax/bd/o4;->s0:Lax/bd/o4;

    .line 128
    #@80
    .line 129
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/o4;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/o4;->q:B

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
    sget-object v0, Lax/xc/fd;->X:Lax/xc/fd;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/xc/fd;->b()Lax/xc/gd;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    invoke-interface {v0}, Lax/xc/gd;->j()Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v0

    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :pswitch_0
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 24
    #@18
    .line 25
    sget-object v0, Lax/xc/jc;->X:Lax/xc/jc;

    .line 26
    #@1a
    .line 27
    iget-object v0, v0, Lax/xc/jc;->q:Lax/mf/u;

    .line 28
    #@1c
    .line 29
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    check-cast v0, Lax/xc/kc;

    .line 34
    #@22
    .line 35
    invoke-interface {v0}, Lax/xc/kc;->d()Z

    .line 36
    .line 37
    #@25
    .line 38
    move-result v0

    #@26
    .line 39
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    return-object v0

    #@2b
    .line 44
    :pswitch_1
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 45
    #@2d
    .line 46
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 47
    #@2f
    .line 48
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v0

    #@33
    .line 52
    invoke-interface {v0}, Lax/xc/rb;->U()Ljava/lang/String;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v0

    #@37
    .line 56
    return-object v0

    #@38
    .line 57
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 58
    #@3a
    .line 59
    sget-object v0, Lax/xc/cd;->X:Lax/xc/cd;

    .line 60
    #@3c
    .line 61
    invoke-virtual {v0}, Lax/xc/cd;->a()Lax/xc/dd;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v0

    #@40
    .line 65
    invoke-interface {v0}, Lax/xc/dd;->a()Z

    .line 66
    .line 67
    #@43
    .line 68
    move-result v0

    #@44
    .line 69
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v0

    #@48
    .line 73
    return-object v0

    #@49
    .line 74
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 75
    #@4b
    .line 76
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 77
    #@4d
    .line 78
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v0

    #@51
    .line 82
    invoke-interface {v0}, Lax/xc/rb;->N()J

    .line 83
    .line 84
    #@54
    .line 85
    move-result-wide v0

    #@55
    .line 86
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v0

    #@59
    .line 90
    return-object v0

    #@5a
    .line 91
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 92
    #@5c
    .line 93
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 94
    #@5e
    .line 95
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v0

    #@62
    .line 99
    invoke-interface {v0}, Lax/xc/rb;->k()Ljava/lang/String;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v0

    #@66
    .line 103
    return-object v0

    #@67
    .line 104
    :pswitch_5
    sget-object v0, Lax/xc/pc;->X:Lax/xc/pc;

    .line 105
    #@69
    .line 106
    iget-object v0, v0, Lax/xc/pc;->q:Lax/mf/u;

    .line 107
    #@6b
    .line 108
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object v0

    #@6f
    .line 112
    check-cast v0, Lax/xc/qc;

    .line 113
    #@71
    .line 114
    invoke-interface {v0}, Lax/xc/qc;->a()Z

    .line 115
    .line 116
    #@74
    .line 117
    move-result v0

    #@75
    .line 118
    new-instance v1, Ljava/lang/Boolean;

    .line 119
    #@77
    .line 120
    invoke-direct {v1, v0}, Ljava/lang/Boolean;-><init>(Z)V

    .line 121
    .line 122
    #@7a
    .line 123
    return-object v1

    #@7b
    .line 124
    nop

    #@7c
    .line 125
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
