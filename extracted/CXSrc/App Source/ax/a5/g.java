# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 12 registers

.class public final synthetic Lax/a5/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 1
    iput-byte p2, p0, Lax/a5/g;->q:B

    #@2
    iput-object p1, p0, Lax/a5/g;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    #@0
    .line 1
    iget-byte v0, p0, Lax/a5/g;->q:B

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a5/g;->X:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    #@7
    .line 8
    check-cast v1, Lax/z5/d;

    .line 9
    #@9
    .line 10
    iget v0, v1, Lax/z5/d;->X:I

    .line 11
    #@b
    .line 12
    iget-object v2, v1, Lax/z5/d;->r0:Lax/i6/b$a;

    .line 13
    #@d
    .line 14
    iget-object v3, v1, Lax/z5/d;->q:Landroid/content/Context;

    .line 15
    #@f
    .line 16
    sget-object v4, Lax/z5/d;->v0:Ljava/lang/String;

    .line 17
    #@11
    .line 18
    iget-object v5, v1, Lax/z5/d;->Z:Lax/z5/e;

    .line 19
    #@13
    .line 20
    iget-object v6, v1, Lax/z5/d;->Y:Lax/f6/p;

    .line 21
    #@15
    .line 22
    iget-object v7, v6, Lax/f6/p;->a:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    iget-byte v8, v1, Lax/z5/d;->p0:B

    .line 25
    #@19
    .line 26
    const/4 v9, 0x2

    #@1a
    .line 27
    if-ge v8, v9, :cond_1

    .line 28
    #@1c
    .line 29
    iput-byte v9, v1, Lax/z5/d;->p0:B

    .line 30
    #@1e
    .line 31
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object v1

    #@22
    .line 35
    new-instance v8, Ljava/lang/StringBuilder;

    .line 36
    #@24
    .line 37
    const-string v9, "Stopping work for WorkSpec "

    .line 38
    #@26
    .line 39
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v8

    #@30
    .line 49
    invoke-virtual {v1, v4, v8}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    #@33
    .line 52
    sget-object v1, Lax/z5/b;->n0:Ljava/lang/String;

    .line 53
    #@35
    .line 54
    new-instance v1, Landroid/content/Intent;

    .line 55
    #@37
    .line 56
    const-class v8, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    .line 57
    #@39
    .line 58
    invoke-direct {v1, v3, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 59
    .line 60
    #@3c
    .line 61
    const-string v9, "ACTION_STOP_WORK"

    .line 62
    #@3e
    .line 63
    invoke-virtual {v1, v9}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 64
    .line 65
    #@41
    .line 66
    invoke-static {v1, v6}, Lax/z5/b;->e(Landroid/content/Intent;Lax/f6/p;)V

    .line 67
    .line 68
    #@44
    .line 69
    new-instance v9, Lax/z5/e$b;

    .line 70
    #@46
    .line 71
    invoke-direct {v9, v0, v1, v5}, Lax/z5/e$b;-><init>(ILandroid/content/Intent;Lax/z5/e;)V

    .line 72
    .line 73
    #@49
    .line 74
    invoke-virtual {v2, v9}, Lax/i6/b$a;->execute(Ljava/lang/Runnable;)V

    .line 75
    .line 76
    #@4c
    .line 77
    iget-object v1, v5, Lax/z5/e;->Z:Lax/x5/o;

    .line 78
    #@4e
    .line 79
    invoke-virtual {v1, v7}, Lax/x5/o;->f(Ljava/lang/String;)Z

    .line 80
    .line 81
    #@51
    .line 82
    move-result v1

    #@52
    .line 83
    if-eqz v1, :cond_0

    .line 84
    #@54
    .line 85
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 86
    .line 87
    #@57
    .line 88
    move-result-object v1

    #@58
    .line 89
    new-instance v9, Ljava/lang/StringBuilder;

    .line 90
    #@5a
    .line 91
    const-string v10, "WorkSpec "

    .line 92
    #@5c
    .line 93
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    #@5f
    .line 96
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    #@62
    .line 99
    const-string v7, " needs to be rescheduled"

    .line 100
    #@64
    .line 101
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    #@67
    .line 104
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v7

    #@6b
    .line 108
    invoke-virtual {v1, v4, v7}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    #@6e
    .line 111
    new-instance v1, Landroid/content/Intent;

    .line 112
    #@70
    .line 113
    invoke-direct {v1, v3, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 114
    .line 115
    #@73
    .line 116
    const-string v3, "ACTION_SCHEDULE_WORK"

    .line 117
    #@75
    .line 118
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 119
    .line 120
    #@78
    .line 121
    invoke-static {v1, v6}, Lax/z5/b;->e(Landroid/content/Intent;Lax/f6/p;)V

    .line 122
    .line 123
    #@7b
    .line 124
    new-instance v3, Lax/z5/e$b;

    .line 125
    #@7d
    .line 126
    invoke-direct {v3, v0, v1, v5}, Lax/z5/e$b;-><init>(ILandroid/content/Intent;Lax/z5/e;)V

    .line 127
    .line 128
    #@80
    .line 129
    invoke-virtual {v2, v3}, Lax/i6/b$a;->execute(Ljava/lang/Runnable;)V

    .line 130
    .line 131
    #@83
    .line 132
    goto :goto_0

    #@84
    .line 133
    :cond_0
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 134
    .line 135
    #@87
    .line 136
    move-result-object v0

    #@88
    .line 137
    new-instance v1, Ljava/lang/StringBuilder;

    .line 138
    #@8a
    .line 139
    const-string v2, "Processor does not have WorkSpec "

    .line 140
    #@8c
    .line 141
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    #@8f
    .line 144
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    #@92
    .line 147
    const-string v2, ". No need to reschedule"

    .line 148
    #@94
    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    #@97
    .line 152
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object v1

    #@9b
    .line 156
    invoke-virtual {v0, v4, v1}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    #@9e
    .line 159
    goto :goto_0

    #@9f
    .line 160
    :cond_1
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 161
    .line 162
    #@a2
    .line 163
    move-result-object v0

    #@a3
    .line 164
    new-instance v1, Ljava/lang/StringBuilder;

    .line 165
    #@a5
    .line 166
    const-string v2, "Already stopped work for "

    .line 167
    #@a7
    .line 168
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    #@aa
    .line 171
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    #@ad
    .line 174
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    #@b0
    .line 177
    move-result-object v1

    #@b1
    .line 178
    invoke-virtual {v0, v4, v1}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    #@b4
    .line 181
    :goto_0
    return-void

    #@b5
    .line 182
    :pswitch_0
    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 183
    #@b7
    .line 184
    sget-object v0, Lcom/google/android/material/button/MaterialButton;->R0:[I

    .line 185
    #@b9
    .line 186
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->e()V

    .line 187
    .line 188
    #@bc
    .line 189
    return-void

    #@bd
    .line 190
    :pswitch_1
    check-cast v1, Lcom/alphainventor/filemanager/service/SshAuthenticationService;

    .line 191
    #@bf
    .line 192
    invoke-static {v1}, Lcom/alphainventor/filemanager/service/SshAuthenticationService;->a(Lcom/alphainventor/filemanager/service/SshAuthenticationService;)V

    .line 193
    .line 194
    #@c2
    .line 195
    return-void

    #@c3
    .line 196
    :pswitch_2
    check-cast v1, Landroid/content/Context;

    .line 197
    #@c5
    .line 198
    new-instance v2, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 199
    #@c7
    .line 200
    new-instance v8, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 201
    #@c9
    .line 202
    invoke-direct {v8}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 203
    .line 204
    #@cc
    .line 205
    const/4 v3, 0x0

    #@cd
    .line 206
    const/4 v4, 0x1

    #@ce
    .line 207
    const-wide/16 v5, 0x0

    .line 208
    #@d0
    .line 209
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 210
    #@d2
    .line 211
    invoke-direct/range {v2 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    .line 212
    .line 213
    #@d5
    .line 214
    new-instance v0, Lax/a5/h;

    .line 215
    #@d7
    .line 216
    invoke-direct {v0, v1, v3}, Lax/a5/h;-><init>(Ljava/lang/Object;B)V

    .line 217
    .line 218
    #@da
    .line 219
    invoke-virtual {v2, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 220
    .line 221
    #@dd
    .line 222
    return-void

    #@de
    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
