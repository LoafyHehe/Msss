# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 3 methods • 2 annotations • max 4 registers

.class Lax/a3/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/a3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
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


# virtual methods
.method public a(Lax/j2/s;)Z
    .locals 1

    #@0
    .line 1
    iget-object p1, p1, Lax/j2/s;->o:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    const-string v0, "application/id3"

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    if-nez v0, :cond_1

    .line 10
    #@a
    .line 11
    const-string v0, "application/x-emsg"

    .line 12
    #@c
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v0

    #@10
    .line 17
    if-nez v0, :cond_1

    .line 18
    #@12
    .line 19
    const-string v0, "application/x-scte35"

    .line 20
    #@14
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v0

    #@18
    .line 25
    if-nez v0, :cond_1

    .line 26
    #@1a
    .line 27
    const-string v0, "application/x-icy"

    .line 28
    #@1c
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    #@1f
    .line 32
    move-result v0

    #@20
    .line 33
    if-nez v0, :cond_1

    .line 34
    #@22
    .line 35
    const-string v0, "application/vnd.dvb.ait"

    .line 36
    #@24
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result p1

    #@28
    .line 41
    if-eqz p1, :cond_0

    .line 42
    #@2a
    .line 43
    goto :goto_0

    #@2b
    .line 44
    :cond_0
    const/4 p1, 0x0

    #@2c
    .line 45
    return p1

    #@2d
    .line 46
    :cond_1
    :goto_0
    const/4 p1, 0x1

    #@2e
    .line 47
    return p1
.end method

.method public b(Lax/j2/s;)Lax/t3/a;
    .locals 2

    #@0
    .line 1
    iget-object p1, p1, Lax/j2/s;->o:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    #@7
    .line 8
    move-result v0

    #@8
    .line 9
    const/4 v1, -0x1

    #@9
    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    #@c
    .line 13
    goto :goto_0

    #@d
    .line 14
    :sswitch_0
    const-string v0, "application/x-scte35"

    .line 15
    #@f
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v0

    #@13
    .line 20
    if-nez v0, :cond_0

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_0
    const/4 v1, 0x4

    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :sswitch_1
    const-string v0, "application/x-emsg"

    .line 26
    #@1a
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v0

    #@1e
    .line 31
    if-nez v0, :cond_1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_1
    const/4 v1, 0x3

    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :sswitch_2
    const-string v0, "application/id3"

    .line 37
    #@25
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result v0

    #@29
    .line 42
    if-nez v0, :cond_2

    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_2
    const/4 v1, 0x2

    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :sswitch_3
    const-string v0, "application/x-icy"

    .line 48
    #@30
    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    #@33
    .line 52
    move-result v0

    #@34
    .line 53
    if-nez v0, :cond_3

    .line 54
    #@36
    .line 55
    goto :goto_0

    #@37
    .line 56
    :cond_3
    const/4 v1, 0x1

    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :sswitch_4
    const-string v0, "application/vnd.dvb.ait"

    .line 59
    #@3b
    .line 60
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    #@3e
    .line 63
    move-result v0

    #@3f
    .line 64
    if-nez v0, :cond_4

    .line 65
    #@41
    .line 66
    goto :goto_0

    #@42
    .line 67
    :cond_4
    const/4 v1, 0x0

    #@43
    .line 68
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 69
    .line 70
    #@46
    .line 71
    goto :goto_1

    #@47
    .line 72
    :pswitch_0
    new-instance p1, Lax/a4/c;

    .line 73
    #@49
    .line 74
    invoke-direct {p1}, Lax/a4/c;-><init>()V

    .line 75
    .line 76
    #@4c
    .line 77
    return-object p1

    #@4d
    .line 78
    :pswitch_1
    new-instance p1, Lax/v3/b;

    .line 79
    #@4f
    .line 80
    invoke-direct {p1}, Lax/v3/b;-><init>()V

    .line 81
    .line 82
    #@52
    .line 83
    return-object p1

    #@53
    .line 84
    :pswitch_2
    new-instance p1, Lax/y3/g;

    .line 85
    #@55
    .line 86
    invoke-direct {p1}, Lax/y3/g;-><init>()V

    .line 87
    .line 88
    #@58
    .line 89
    return-object p1

    #@59
    .line 90
    :pswitch_3
    new-instance p1, Lax/x3/a;

    .line 91
    #@5b
    .line 92
    invoke-direct {p1}, Lax/x3/a;-><init>()V

    .line 93
    .line 94
    #@5e
    .line 95
    return-object p1

    #@5f
    .line 96
    :pswitch_4
    new-instance p1, Lax/u3/b;

    .line 97
    #@61
    .line 98
    invoke-direct {p1}, Lax/u3/b;-><init>()V

    .line 99
    .line 100
    #@64
    .line 101
    return-object p1

    #@65
    .line 102
    :cond_5
    :goto_1
    const-string v0, "Attempted to create decoder for unsupported MIME type: "

    .line 103
    #@67
    .line 104
    invoke-static {v0, p1}, Lax/y0/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object p1

    #@6b
    .line 108
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 109
    .line 110
    #@6e
    .line 111
    const/4 p1, 0x0

    #@6f
    .line 112
    return-object p1

    #@70
    .line 113
    :sswitch_data_0
    .sparse-switch
        -0x50bb4913 -> :sswitch_4
        -0x505c61b5 -> :sswitch_3
        -0x4a682ec7 -> :sswitch_2
        0x44ce7ed0 -> :sswitch_1
        0x62816bb7 -> :sswitch_0
    .end sparse-switch

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    #@86
    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
