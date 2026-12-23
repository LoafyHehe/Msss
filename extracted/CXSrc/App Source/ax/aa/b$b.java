# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 6 methods • 3 annotations • max 7 registers

.class public Lax/aa/b$b;
.super Lax/r9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/aa/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/r9/f<",
        "Lax/aa/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lax/aa/b$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/aa/b$b;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/aa/b$b;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/aa/b$b;->b:Lax/aa/b$b;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/r9/f;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lax/pa/j;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/i;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1}, Lax/aa/b$b;->s(Lax/pa/j;)Lax/aa/b;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public bridge synthetic k(Ljava/lang/Object;Lax/pa/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    check-cast p1, Lax/aa/b;

    .line 2
    #@2
    .line 3
    invoke-virtual {p0, p1, p2}, Lax/aa/b$b;->t(Lax/aa/b;Lax/pa/g;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public s(Lax/pa/j;)Lax/aa/b;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/i;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Lax/pa/j;->v()Lax/pa/m;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    sget-object v1, Lax/pa/m;->z0:Lax/pa/m;

    .line 6
    #@6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    #@8
    .line 9
    invoke-static {p1}, Lax/r9/c;->i(Lax/pa/j;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    invoke-virtual {p1}, Lax/pa/j;->i0()Lax/pa/m;

    .line 14
    .line 15
    #@f
    .line 16
    const/4 v1, 0x1

    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :cond_0
    invoke-static {p1}, Lax/r9/c;->h(Lax/pa/j;)V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-static {p1}, Lax/r9/a;->q(Lax/pa/j;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    const/4 v1, 0x0

    #@19
    .line 26
    :goto_0
    const/4 v2, 0x0

    #@1a
    .line 27
    if-eqz v0, :cond_a

    .line 28
    #@1c
    .line 29
    const-string v3, "template_not_found"

    .line 30
    #@1e
    .line 31
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    #@21
    .line 34
    move-result v4

    #@22
    .line 35
    if-eqz v4, :cond_1

    .line 36
    #@24
    .line 37
    invoke-static {v3, p1}, Lax/r9/c;->f(Ljava/lang/String;Lax/pa/j;)V

    .line 38
    .line 39
    #@27
    .line 40
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v0

    #@2b
    .line 44
    invoke-virtual {v0, p1}, Lax/r9/c;->a(Lax/pa/j;)Ljava/lang/Object;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v0

    #@2f
    .line 48
    check-cast v0, Ljava/lang/String;

    .line 49
    #@31
    .line 50
    invoke-static {v0}, Lax/aa/b;->e(Ljava/lang/String;)Lax/aa/b;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v0

    #@35
    .line 54
    goto :goto_1

    #@36
    .line 55
    :cond_1
    const-string v3, "restricted_content"

    .line 56
    #@38
    .line 57
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v3

    #@3c
    .line 61
    if-eqz v3, :cond_2

    .line 62
    #@3e
    .line 63
    sget-object v0, Lax/aa/b;->d:Lax/aa/b;

    .line 64
    #@40
    .line 65
    goto :goto_1

    #@41
    .line 66
    :cond_2
    const-string v3, "other"

    .line 67
    #@43
    .line 68
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    #@46
    .line 71
    move-result v3

    #@47
    .line 72
    if-eqz v3, :cond_3

    .line 73
    #@49
    .line 74
    sget-object v0, Lax/aa/b;->e:Lax/aa/b;

    .line 75
    #@4b
    .line 76
    goto :goto_1

    #@4c
    .line 77
    :cond_3
    const-string v3, "path"

    .line 78
    #@4e
    .line 79
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    #@51
    .line 82
    move-result v4

    #@52
    .line 83
    if-eqz v4, :cond_4

    .line 84
    #@54
    .line 85
    invoke-static {v3, p1}, Lax/r9/c;->f(Ljava/lang/String;Lax/pa/j;)V

    .line 86
    .line 87
    #@57
    .line 88
    sget-object v0, Lax/aa/c$b;->b:Lax/aa/c$b;

    .line 89
    #@59
    .line 90
    invoke-virtual {v0, p1}, Lax/aa/c$b;->s(Lax/pa/j;)Lax/aa/c;

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-object v0

    #@5d
    .line 94
    invoke-static {v0}, Lax/aa/b;->c(Lax/aa/c;)Lax/aa/b;

    .line 95
    .line 96
    #@60
    .line 97
    move-result-object v0

    #@61
    .line 98
    goto :goto_1

    #@62
    .line 99
    :cond_4
    const-string v3, "unsupported_folder"

    .line 100
    #@64
    .line 101
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    #@67
    .line 104
    move-result v3

    #@68
    .line 105
    if-eqz v3, :cond_5

    .line 106
    #@6a
    .line 107
    sget-object v0, Lax/aa/b;->f:Lax/aa/b;

    .line 108
    #@6c
    .line 109
    goto :goto_1

    #@6d
    .line 110
    :cond_5
    const-string v3, "property_field_too_large"

    .line 111
    #@6f
    .line 112
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    #@72
    .line 115
    move-result v3

    #@73
    .line 116
    if-eqz v3, :cond_6

    .line 117
    #@75
    .line 118
    sget-object v0, Lax/aa/b;->g:Lax/aa/b;

    .line 119
    #@77
    .line 120
    goto :goto_1

    #@78
    .line 121
    :cond_6
    const-string v3, "does_not_fit_template"

    .line 122
    #@7a
    .line 123
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    #@7d
    .line 126
    move-result v3

    #@7e
    .line 127
    if-eqz v3, :cond_7

    .line 128
    #@80
    .line 129
    sget-object v0, Lax/aa/b;->h:Lax/aa/b;

    .line 130
    #@82
    .line 131
    goto :goto_1

    #@83
    .line 132
    :cond_7
    const-string v3, "duplicate_property_groups"

    .line 133
    #@85
    .line 134
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    #@88
    .line 137
    move-result v3

    #@89
    .line 138
    if-eqz v3, :cond_9

    .line 139
    #@8b
    .line 140
    sget-object v0, Lax/aa/b;->i:Lax/aa/b;

    .line 141
    #@8d
    .line 142
    :goto_1
    if-nez v1, :cond_8

    .line 143
    #@8f
    .line 144
    invoke-static {p1}, Lax/r9/c;->n(Lax/pa/j;)V

    .line 145
    .line 146
    #@92
    .line 147
    invoke-static {p1}, Lax/r9/c;->e(Lax/pa/j;)V

    .line 148
    .line 149
    #@95
    .line 150
    :cond_8
    return-object v0

    #@96
    .line 151
    :cond_9
    const-string v1, "Unknown tag: "

    .line 152
    #@98
    .line 153
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    #@9b
    .line 156
    move-result-object v0

    #@9c
    .line 157
    invoke-static {p1, v0}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 158
    .line 159
    #@9f
    .line 160
    return-object v2

    #@a0
    .line 161
    :cond_a
    const-string v0, "Required field missing: .tag"

    .line 162
    #@a2
    .line 163
    invoke-static {p1, v0}, Lax/ag/a0;->h(Lax/pa/j;Ljava/lang/String;)V

    .line 164
    .line 165
    #@a5
    .line 166
    return-object v2
.end method

.method public t(Lax/aa/b;Lax/pa/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lax/pa/f;
        }
    .end annotation

    #@0
    .line 1
    sget-object v0, Lax/aa/b$a;->a:[I

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/aa/b;->d()Lax/aa/b$c;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    aget v0, v0, v1

    .line 12
    #@c
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    #@f
    .line 16
    const-string p2, "Unrecognized tag: "

    .line 17
    #@11
    .line 18
    invoke-virtual {p1}, Lax/aa/b;->d()Lax/aa/b$c;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p1

    #@15
    .line 22
    invoke-static {p1, p2}, Lax/ag/a0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :pswitch_0
    const-string p1, "duplicate_property_groups"

    .line 27
    #@1b
    .line 28
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 29
    .line 30
    #@1e
    .line 31
    return-void

    #@1f
    .line 32
    :pswitch_1
    const-string p1, "does_not_fit_template"

    .line 33
    #@21
    .line 34
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 35
    .line 36
    #@24
    .line 37
    return-void

    #@25
    .line 38
    :pswitch_2
    const-string p1, "property_field_too_large"

    .line 39
    #@27
    .line 40
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 41
    .line 42
    #@2a
    .line 43
    return-void

    #@2b
    .line 44
    :pswitch_3
    const-string p1, "unsupported_folder"

    .line 45
    #@2d
    .line 46
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 47
    .line 48
    #@30
    .line 49
    return-void

    #@31
    .line 50
    :pswitch_4
    invoke-virtual {p2}, Lax/pa/g;->t0()V

    .line 51
    .line 52
    #@34
    .line 53
    const-string v0, "path"

    .line 54
    #@36
    .line 55
    invoke-virtual {p0, v0, p2}, Lax/r9/a;->r(Ljava/lang/String;Lax/pa/g;)V

    .line 56
    .line 57
    #@39
    .line 58
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 59
    .line 60
    #@3c
    .line 61
    sget-object v0, Lax/aa/c$b;->b:Lax/aa/c$b;

    .line 62
    #@3e
    .line 63
    invoke-static {p1}, Lax/aa/b;->b(Lax/aa/b;)Lax/aa/c;

    .line 64
    .line 65
    #@41
    .line 66
    move-result-object p1

    #@42
    .line 67
    invoke-virtual {v0, p1, p2}, Lax/aa/c$b;->t(Lax/aa/c;Lax/pa/g;)V

    .line 68
    .line 69
    #@45
    .line 70
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 71
    .line 72
    #@48
    .line 73
    return-void

    #@49
    .line 74
    :pswitch_5
    const-string p1, "other"

    .line 75
    #@4b
    .line 76
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 77
    .line 78
    #@4e
    .line 79
    return-void

    #@4f
    .line 80
    :pswitch_6
    const-string p1, "restricted_content"

    .line 81
    #@51
    .line 82
    invoke-virtual {p2, p1}, Lax/pa/g;->v0(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    return-void

    #@55
    .line 86
    :pswitch_7
    invoke-virtual {p2}, Lax/pa/g;->t0()V

    .line 87
    .line 88
    #@58
    .line 89
    const-string v0, "template_not_found"

    .line 90
    #@5a
    .line 91
    invoke-virtual {p0, v0, p2}, Lax/r9/a;->r(Ljava/lang/String;Lax/pa/g;)V

    .line 92
    .line 93
    #@5d
    .line 94
    invoke-virtual {p2, v0}, Lax/pa/g;->C(Ljava/lang/String;)V

    .line 95
    .line 96
    #@60
    .line 97
    invoke-static {}, Lax/r9/d;->f()Lax/r9/c;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object v0

    #@64
    .line 101
    invoke-static {p1}, Lax/aa/b;->a(Lax/aa/b;)Ljava/lang/String;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object p1

    #@68
    .line 105
    invoke-virtual {v0, p1, p2}, Lax/r9/c;->k(Ljava/lang/Object;Lax/pa/g;)V

    .line 106
    .line 107
    #@6b
    .line 108
    invoke-virtual {p2}, Lax/pa/g;->x()V

    .line 109
    .line 110
    #@6e
    .line 111
    return-void

    #@6f
    .line 112
    nop

    #@70
    .line 113
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
