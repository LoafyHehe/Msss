# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 21 registers

.class public final Lax/bd/b3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p3, p0, Lax/bd/b3;->q:B

    #@2
    iput-object p2, p0, Lax/bd/b3;->X:Ljava/lang/Object;

    #@4
    iput-object p1, p0, Lax/bd/b3;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    iget-byte v1, v0, Lax/bd/b3;->q:B

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/b3;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    iget-object v3, v0, Lax/bd/b3;->Y:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    packed-switch v1, :pswitch_data_0

    .line 10
    .line 11
    #@b
    .line 12
    const-string v1, "creation_timestamp"

    .line 13
    #@d
    .line 14
    const-string v4, "app_id"

    .line 15
    #@f
    .line 16
    check-cast v3, Lax/bd/z5;

    .line 17
    #@11
    .line 18
    invoke-virtual {v3}, Lax/bd/x0;->i()V

    .line 19
    .line 20
    #@14
    .line 21
    invoke-virtual {v3}, Lax/bd/d1;->j()V

    .line 22
    .line 23
    #@17
    .line 24
    check-cast v2, Landroid/os/Bundle;

    .line 25
    #@19
    .line 26
    const-string v5, "name"

    .line 27
    #@1b
    .line 28
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v10

    #@1f
    .line 32
    invoke-static {v10}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object v3, v3, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 36
    #@24
    .line 37
    check-cast v3, Lax/bd/d3;

    .line 38
    #@26
    .line 39
    invoke-virtual {v3}, Lax/bd/d3;->a()Z

    .line 40
    .line 41
    #@29
    .line 42
    move-result v5

    #@2a
    .line 43
    if-nez v5, :cond_0

    .line 44
    #@2c
    .line 45
    iget-object v1, v3, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 46
    #@2e
    .line 47
    invoke-static {v1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 48
    .line 49
    #@31
    .line 50
    iget-object v1, v1, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 51
    #@33
    .line 52
    const-string v2, "Conditional property not cleared since app measurement is disabled"

    .line 53
    #@35
    .line 54
    invoke-virtual {v1, v2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 55
    .line 56
    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :cond_0
    new-instance v6, Lax/bd/f9;

    .line 59
    #@3b
    .line 60
    const-wide/16 v7, 0x0

    .line 61
    #@3d
    .line 62
    const/4 v9, 0x0

    #@3e
    .line 63
    const-string v11, ""

    .line 64
    #@40
    .line 65
    invoke-direct/range {v6 .. v11}, Lax/bd/f9;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    #@43
    .line 68
    :try_start_0
    iget-object v7, v3, Lax/bd/d3;->r0:Lax/bd/j9;

    .line 69
    #@45
    .line 70
    invoke-static {v7}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 71
    .line 72
    #@48
    .line 73
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    const-string v5, "expired_event_name"

    .line 77
    #@4d
    .line 78
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    #@50
    .line 81
    move-result-object v8

    #@51
    .line 82
    const-string v5, "expired_event_params"

    .line 83
    #@53
    .line 84
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v9

    #@57
    .line 88
    const-string v10, ""

    .line 89
    #@59
    .line 90
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 91
    .line 92
    #@5c
    .line 93
    move-result-wide v11

    #@5d
    .line 94
    const/4 v13, 0x1

    #@5e
    .line 95
    invoke-virtual/range {v7 .. v13}, Lax/bd/j9;->M(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)Lax/bd/h0;

    .line 96
    .line 97
    #@61
    .line 98
    move-result-object v18
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    #@62
    .line 99
    new-instance v5, Lax/bd/h;

    .line 100
    #@64
    .line 101
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v4

    #@68
    .line 105
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-wide v8

    #@6c
    .line 109
    const-string v1, "active"

    .line 110
    #@6e
    .line 111
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 112
    .line 113
    #@71
    .line 114
    move-result v10

    #@72
    .line 115
    const-string v1, "trigger_event_name"

    .line 116
    #@74
    .line 117
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    #@77
    .line 120
    move-result-object v11

    #@78
    .line 121
    const-string v1, "trigger_timeout"

    .line 122
    #@7a
    .line 123
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-wide v13

    #@7e
    .line 127
    const-string v1, "time_to_live"

    .line 128
    #@80
    .line 129
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 130
    .line 131
    #@83
    .line 132
    move-result-wide v16

    #@84
    .line 133
    const/4 v12, 0x0

    #@85
    .line 134
    const/4 v15, 0x0

    #@86
    .line 135
    move-object v7, v6

    #@87
    .line 136
    const-string v6, ""

    .line 137
    #@89
    .line 138
    move-object/from16 v19, v5

    .line 139
    #@8b
    .line 140
    move-object v5, v4

    #@8c
    .line 141
    move-object/from16 v4, v19

    .line 142
    #@8e
    .line 143
    invoke-direct/range {v4 .. v18}, Lax/bd/h;-><init>(Ljava/lang/String;Ljava/lang/String;Lax/bd/f9;JZLjava/lang/String;Lax/bd/h0;JLax/bd/h0;JLax/bd/h0;)V

    .line 144
    .line 145
    #@91
    .line 146
    invoke-virtual {v3}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 147
    .line 148
    #@94
    .line 149
    move-result-object v1

    #@95
    .line 150
    invoke-virtual {v1, v4}, Lax/bd/k7;->B(Lax/bd/h;)V

    .line 151
    .line 152
    #@98
    .line 153
    :catch_0
    :goto_0
    return-void

    #@99
    .line 154
    :pswitch_0
    check-cast v3, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 155
    #@9b
    .line 156
    iget-object v1, v3, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->e:Lax/bd/d3;

    .line 157
    #@9d
    .line 158
    invoke-virtual {v1}, Lax/bd/d3;->o()Lax/bd/k7;

    .line 159
    .line 160
    #@a0
    .line 161
    move-result-object v1

    #@a1
    .line 162
    check-cast v2, Lax/xc/i1;

    .line 163
    #@a3
    .line 164
    invoke-virtual {v1}, Lax/bd/x0;->i()V

    .line 165
    .line 166
    #@a6
    .line 167
    invoke-virtual {v1}, Lax/bd/d1;->j()V

    .line 168
    .line 169
    #@a9
    .line 170
    const/4 v3, 0x0

    #@aa
    .line 171
    invoke-virtual {v1, v3}, Lax/bd/k7;->y(Z)Lax/bd/l9;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object v4

    #@ae
    .line 175
    new-instance v5, Lax/bd/w6;

    .line 176
    #@b0
    .line 177
    invoke-direct {v5, v1, v4, v2, v3}, Lax/bd/w6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 178
    .line 179
    #@b3
    .line 180
    invoke-virtual {v1, v5}, Lax/bd/k7;->w(Ljava/lang/Runnable;)V

    .line 181
    .line 182
    #@b6
    .line 183
    return-void

    #@b7
    .line 184
    nop

    #@b8
    .line 185
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
