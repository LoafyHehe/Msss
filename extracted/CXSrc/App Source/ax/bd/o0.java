# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 13 methods • 0 annotations • max 7 registers

.class public synthetic Lax/bd/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/l0;


# static fields
.field public static final synthetic X:Lax/bd/o0;

.field public static final synthetic Y:Lax/bd/o0;

.field public static final synthetic Z:Lax/bd/o0;

.field public static final synthetic n0:Lax/bd/o0;

.field public static final synthetic o0:Lax/bd/o0;

.field public static final synthetic p0:Lax/bd/o0;

.field public static final synthetic q0:Lax/bd/o0;


# instance fields
.field public final synthetic q:B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Lax/bd/o0;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 5
    .line 6
    #@6
    .line 7
    sput-object v0, Lax/bd/o0;->X:Lax/bd/o0;

    .line 8
    #@8
    .line 9
    new-instance v0, Lax/bd/o0;

    .line 10
    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 13
    .line 14
    #@e
    .line 15
    sput-object v0, Lax/bd/o0;->Y:Lax/bd/o0;

    .line 16
    #@10
    .line 17
    new-instance v0, Lax/bd/o0;

    .line 18
    #@12
    .line 19
    const/4 v1, 0x2

    #@13
    .line 20
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 21
    .line 22
    #@16
    .line 23
    sput-object v0, Lax/bd/o0;->Z:Lax/bd/o0;

    .line 24
    #@18
    .line 25
    new-instance v0, Lax/bd/o0;

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x3

    #@1b
    .line 28
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 29
    .line 30
    #@1e
    .line 31
    sput-object v0, Lax/bd/o0;->n0:Lax/bd/o0;

    .line 32
    #@20
    .line 33
    new-instance v0, Lax/bd/o0;

    .line 34
    #@22
    .line 35
    const/4 v1, 0x4

    #@23
    .line 36
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 37
    .line 38
    #@26
    .line 39
    sput-object v0, Lax/bd/o0;->o0:Lax/bd/o0;

    .line 40
    #@28
    .line 41
    new-instance v0, Lax/bd/o0;

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x5

    #@2b
    .line 44
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 45
    .line 46
    #@2e
    .line 47
    sput-object v0, Lax/bd/o0;->p0:Lax/bd/o0;

    .line 48
    #@30
    .line 49
    new-instance v0, Lax/bd/o0;

    .line 50
    #@32
    .line 51
    const/4 v1, 0x6

    #@33
    .line 52
    invoke-direct {v0, v1}, Lax/bd/o0;-><init>(B)V

    .line 53
    .line 54
    #@36
    .line 55
    sput-object v0, Lax/bd/o0;->q0:Lax/bd/o0;

    .line 56
    #@38
    .line 57
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/o0;->q:B

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static b(III[I[I)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    #@6
    .line 7
    sub-int/2addr p2, p1

    #@7
    .line 8
    invoke-static {p3, p1, p4, p0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public static c([BII[BI)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    #@6
    .line 7
    sub-int/2addr p4, p2

    #@7
    .line 8
    invoke-static {p0, p2, p3, p1, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public static d([Ljava/lang/Object;I[Ljava/lang/Object;II)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    #@6
    .line 7
    sub-int/2addr p4, p3

    #@7
    .line 8
    invoke-static {p0, p3, p2, p1, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public static synthetic e(III[I[I)V
    .locals 2

    #@0
    .line 1
    and-int/lit8 v0, p2, 0x2

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    #@5
    .line 6
    const/4 p0, 0x0

    #@6
    .line 7
    :cond_0
    and-int/lit8 p2, p2, 0x8

    .line 8
    #@8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    #@a
    .line 11
    array-length p1, p3

    #@b
    .line 12
    :cond_1
    invoke-static {p0, v1, p1, p3, p4}, Lax/bd/o0;->b(III[I[I)V

    .line 13
    .line 14
    #@e
    .line 15
    return-void
.end method

.method public static synthetic f([Ljava/lang/Object;I[Ljava/lang/Object;II)V
    .locals 1

    #@0
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    #@2
    .line 3
    const/4 v0, 0x0

    #@3
    .line 4
    if-eqz p4, :cond_0

    .line 5
    #@5
    .line 6
    const/4 p1, 0x0

    #@6
    .line 7
    :cond_0
    invoke-static {p0, v0, p2, p1, p3}, Lax/bd/o0;->d([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method

.method public static g([Ljava/lang/Object;II)[Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    array-length v0, p0

    #@4
    .line 5
    invoke-static {p2, v0}, Lax/bd/o0;->h(II)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-static {p0, p1, p2}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object p0

    #@b
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    #@e
    .line 15
    return-object p0
.end method

.method public static final h(II)V
    .locals 3

    #@0
    .line 1
    if-gt p0, p1, :cond_0

    .line 2
    #@2
    .line 3
    return-void

    #@3
    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 5
    #@5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    #@7
    .line 8
    const-string v2, "toIndex ("

    .line 9
    #@9
    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    #@f
    .line 16
    const-string p0, ") is greater than size ("

    .line 17
    #@11
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    #@17
    .line 24
    const-string p0, ")."

    .line 25
    #@19
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p0

    #@20
    .line 33
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    throw v0
.end method

.method public static i([J)V
    .locals 4

    #@0
    .line 1
    array-length v0, p0

    #@1
    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    const-wide v2, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    invoke-static {p0, v1, v0, v2, v3}, Ljava/util/Arrays;->fill([JIIJ)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method

.method public static j([Ljava/lang/Object;)V
    .locals 3

    #@0
    .line 1
    array-length v0, p0

    #@1
    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    .line 4
    #@4
    .line 5
    const/4 v1, 0x0

    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    invoke-static {p0, v1, v0, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method

.method public static k(Lax/wp/p;Lax/gq/a;Lax/gq/a;)V
    .locals 0

    #@0
    .line 1
    :try_start_0
    check-cast p0, Lax/pp/a;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2}, Lax/pp/a;->j(Ljava/lang/Object;Lax/np/d;)Lax/np/d;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p0

    #@6
    .line 7
    invoke-static {p0}, Lax/bd/n0;->d(Lax/np/d;)Lax/np/d;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p0

    #@a
    .line 11
    sget-object p1, Lax/jp/m;->a:Lax/jp/m;

    .line 12
    #@c
    .line 13
    invoke-static {p1, p0}, Lax/lq/j;->a(Ljava/lang/Object;Lax/np/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :catchall_0
    move-exception p0

    #@11
    .line 18
    new-instance p1, Lax/jp/h$a;

    .line 19
    #@13
    .line 20
    invoke-direct {p1, p0}, Lax/jp/h$a;-><init>(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    #@16
    .line 23
    invoke-virtual {p2, p1}, Lax/gq/a;->f(Ljava/lang/Object;)V

    .line 24
    .line 25
    #@19
    .line 26
    throw p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/o0;->q:B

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
    sget-object v0, Lax/xc/ac;->X:Lax/xc/ac;

    .line 9
    #@9
    .line 10
    iget-object v0, v0, Lax/xc/ac;->q:Lax/mf/u;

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
    check-cast v0, Lax/xc/bc;

    .line 17
    #@11
    .line 18
    invoke-interface {v0}, Lax/xc/bc;->b()Z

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
    sget-object v0, Lax/xc/jc;->X:Lax/xc/jc;

    .line 30
    #@1e
    .line 31
    iget-object v0, v0, Lax/xc/jc;->q:Lax/mf/u;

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
    check-cast v0, Lax/xc/kc;

    .line 38
    #@26
    .line 39
    invoke-interface {v0}, Lax/xc/kc;->e()Z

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
    invoke-interface {v0}, Lax/xc/rb;->m()J

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-wide v0

    #@3b
    .line 60
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v0

    #@3f
    .line 64
    return-object v0

    #@40
    .line 65
    :pswitch_2
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 66
    #@42
    .line 67
    sget-object v0, Lax/xc/cd;->X:Lax/xc/cd;

    .line 68
    #@44
    .line 69
    invoke-virtual {v0}, Lax/xc/cd;->a()Lax/xc/dd;

    .line 70
    .line 71
    #@47
    .line 72
    move-result-object v0

    #@48
    .line 73
    invoke-interface {v0}, Lax/xc/dd;->c()J

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-wide v0

    #@4c
    .line 77
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v0

    #@50
    .line 81
    return-object v0

    #@51
    .line 82
    :pswitch_3
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 83
    #@53
    .line 84
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 85
    #@55
    .line 86
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object v0

    #@59
    .line 90
    invoke-interface {v0}, Lax/xc/rb;->s()J

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-wide v0

    #@5d
    .line 94
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v0

    #@61
    .line 98
    return-object v0

    #@62
    .line 99
    :pswitch_4
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 100
    #@64
    .line 101
    sget-object v0, Lax/xc/qb;->X:Lax/xc/qb;

    .line 102
    #@66
    .line 103
    invoke-virtual {v0}, Lax/xc/qb;->a()Lax/xc/rb;

    .line 104
    .line 105
    #@69
    .line 106
    move-result-object v0

    #@6a
    .line 107
    invoke-interface {v0}, Lax/xc/rb;->J()J

    .line 108
    .line 109
    #@6d
    .line 110
    move-result-wide v0

    #@6e
    .line 111
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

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
    :pswitch_5
    sget-object v0, Lax/bd/a1;->a:Ljava/util/List;

    .line 117
    #@75
    .line 118
    sget-object v0, Lax/xc/xd;->X:Lax/xc/xd;

    .line 119
    #@77
    .line 120
    iget-object v0, v0, Lax/xc/xd;->q:Lax/mf/u;

    .line 121
    #@79
    .line 122
    invoke-interface {v0}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 123
    .line 124
    #@7c
    .line 125
    move-result-object v0

    #@7d
    .line 126
    check-cast v0, Lax/xc/yd;

    .line 127
    #@7f
    .line 128
    invoke-interface {v0}, Lax/xc/yd;->a()Z

    .line 129
    .line 130
    #@82
    .line 131
    move-result v0

    #@83
    .line 132
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 133
    .line 134
    #@86
    .line 135
    move-result-object v0

    #@87
    .line 136
    return-object v0

    #@88
    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
