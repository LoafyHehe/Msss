# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/ag/i;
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
    iput-byte p3, p0, Lax/ag/i;->q:B

    #@2
    iput-object p1, p0, Lax/ag/i;->X:Ljava/lang/Object;

    #@4
    iput-object p2, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    #@6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    #@0
    .line 1
    iget-byte v0, p0, Lax/ag/i;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 8
    #@8
    .line 9
    check-cast v0, Lax/x5/b0;

    .line 10
    #@a
    .line 11
    iget-object v2, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    check-cast v2, Lax/h6/c;

    .line 14
    #@e
    .line 15
    iget-object v0, v0, Lax/x5/b0;->y0:Lax/h6/c;

    .line 16
    #@10
    .line 17
    iget-object v0, v0, Lax/h6/a;->q:Ljava/lang/Object;

    .line 18
    #@12
    .line 19
    instance-of v0, v0, Lax/h6/a$b;

    .line 20
    #@14
    .line 21
    if-eqz v0, :cond_0

    .line 22
    #@16
    .line 23
    invoke-virtual {v2, v1}, Lax/h6/a;->cancel(Z)Z

    .line 24
    .line 25
    #@19
    .line 26
    :cond_0
    return-void

    #@1a
    .line 27
    :pswitch_0
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 28
    #@1c
    .line 29
    check-cast v0, Landroidx/media3/ui/PlayerView;

    .line 30
    #@1e
    .line 31
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 32
    #@20
    .line 33
    check-cast v1, Landroid/graphics/Bitmap;

    .line 34
    #@22
    .line 35
    invoke-static {v0, v1}, Landroidx/media3/ui/PlayerView;->a(Landroidx/media3/ui/PlayerView;Landroid/graphics/Bitmap;)V

    .line 36
    .line 37
    #@25
    .line 38
    return-void

    #@26
    .line 39
    :pswitch_1
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 40
    #@28
    .line 41
    check-cast v0, Landroid/content/Context;

    .line 42
    #@2a
    .line 43
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 44
    #@2c
    .line 45
    check-cast v1, Lax/m2/i;

    .line 46
    #@2e
    .line 47
    invoke-static {v0, v1}, Lax/k2/d;->a(Landroid/content/Context;Lax/m2/i;)V

    .line 48
    .line 49
    #@31
    .line 50
    return-void

    #@32
    .line 51
    :pswitch_2
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 52
    #@34
    .line 53
    check-cast v0, Lax/j3/j;

    .line 54
    #@36
    .line 55
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 56
    #@38
    .line 57
    check-cast v1, Landroid/graphics/SurfaceTexture;

    .line 58
    #@3a
    .line 59
    invoke-static {v0, v1}, Lax/j3/j;->b(Lax/j3/j;Landroid/graphics/SurfaceTexture;)V

    .line 60
    .line 61
    #@3d
    .line 62
    return-void

    #@3e
    .line 63
    :pswitch_3
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 64
    #@40
    .line 65
    check-cast v0, Lax/ig/o;

    .line 66
    #@42
    .line 67
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 68
    #@44
    .line 69
    check-cast v1, Ljava/util/List;

    .line 70
    #@46
    .line 71
    iget-object v2, v0, Lax/ig/o;->a:Lax/ig/h;

    .line 72
    #@48
    .line 73
    iget-object v0, v0, Lax/ig/o;->c:Ljava/lang/String;

    .line 74
    #@4a
    .line 75
    invoke-virtual {v2, v0, v1}, Lax/ig/h;->i(Ljava/lang/String;Ljava/util/List;)V

    .line 76
    .line 77
    #@4d
    .line 78
    return-void

    #@4e
    .line 79
    :pswitch_4
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 80
    #@50
    .line 81
    check-cast v0, Lax/gg/a0;

    .line 82
    #@52
    .line 83
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 84
    #@54
    .line 85
    check-cast v1, Lax/og/g;

    .line 86
    #@56
    .line 87
    invoke-virtual {v0, v1}, Lax/gg/a0;->a(Lax/og/g;)V

    .line 88
    .line 89
    #@59
    .line 90
    return-void

    #@5a
    .line 91
    :pswitch_5
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 92
    #@5c
    .line 93
    check-cast v0, Lax/g6/u;

    .line 94
    #@5e
    .line 95
    iget-object v2, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 96
    #@60
    .line 97
    check-cast v2, Lax/h6/c;

    .line 98
    #@62
    .line 99
    iget-object v3, v0, Lax/g6/u;->q:Lax/h6/c;

    .line 100
    #@64
    .line 101
    iget-object v3, v3, Lax/h6/a;->q:Ljava/lang/Object;

    .line 102
    #@66
    .line 103
    instance-of v3, v3, Lax/h6/a$b;

    .line 104
    #@68
    .line 105
    if-nez v3, :cond_1

    .line 106
    #@6a
    .line 107
    iget-object v0, v0, Lax/g6/u;->Z:Landroidx/work/c;

    .line 108
    #@6c
    .line 109
    invoke-virtual {v0}, Landroidx/work/c;->a()Lax/h6/c;

    .line 110
    .line 111
    #@6f
    .line 112
    move-result-object v0

    #@70
    .line 113
    invoke-virtual {v2, v0}, Lax/h6/c;->k(Lax/rf/e;)Z

    .line 114
    .line 115
    #@73
    .line 116
    goto :goto_0

    #@74
    .line 117
    :cond_1
    invoke-virtual {v2, v1}, Lax/h6/a;->cancel(Z)Z

    .line 118
    .line 119
    #@77
    .line 120
    :goto_0
    return-void

    #@78
    .line 121
    :pswitch_6
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 122
    #@7a
    .line 123
    check-cast v0, Ljava/lang/Runnable;

    .line 124
    #@7c
    .line 125
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 126
    #@7e
    .line 127
    check-cast v1, Lax/bg/p$a;

    .line 128
    #@80
    .line 129
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    .line 131
    #@83
    .line 132
    goto :goto_1

    #@84
    .line 133
    :catch_0
    move-exception v0

    #@85
    .line 134
    iget-object v1, v1, Lax/bg/p$a;->a:Lax/bg/p;

    .line 135
    #@87
    .line 136
    invoke-virtual {v1, v0}, Lax/c0/a;->p(Ljava/lang/Throwable;)Z

    .line 137
    .line 138
    #@8a
    .line 139
    :goto_1
    return-void

    #@8b
    .line 140
    :pswitch_7
    iget-object v0, p0, Lax/ag/i;->X:Ljava/lang/Object;

    .line 141
    #@8d
    .line 142
    check-cast v0, Lax/ag/y;

    .line 143
    #@8f
    .line 144
    iget-object v1, p0, Lax/ag/i;->Y:Ljava/lang/Object;

    .line 145
    #@91
    .line 146
    check-cast v1, Lax/yg/b;

    .line 147
    #@93
    .line 148
    iget-object v2, v0, Lax/ag/y;->b:Lax/yg/b;

    .line 149
    #@95
    .line 150
    sget-object v3, Lax/ag/y;->d:Lax/ag/w;

    .line 151
    #@97
    .line 152
    if-ne v2, v3, :cond_2

    .line 153
    #@99
    .line 154
    monitor-enter v0

    #@9a
    .line 155
    :try_start_1
    iget-object v2, v0, Lax/ag/y;->a:Lax/yg/a$a;

    .line 156
    #@9c
    .line 157
    const/4 v3, 0x0

    #@9d
    .line 158
    iput-object v3, v0, Lax/ag/y;->a:Lax/yg/a$a;

    .line 159
    #@9f
    .line 160
    iput-object v1, v0, Lax/ag/y;->b:Lax/yg/b;

    .line 161
    #@a1
    .line 162
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@a2
    .line 163
    invoke-interface {v2, v1}, Lax/yg/a$a;->a(Lax/yg/b;)V

    .line 164
    .line 165
    #@a5
    .line 166
    goto :goto_2

    #@a6
    .line 167
    :catchall_0
    move-exception v1

    #@a7
    .line 168
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    #@a8
    .line 169
    throw v1

    #@a9
    .line 170
    :cond_2
    const-string v0, "provide() can be called only once."

    .line 171
    #@ab
    .line 172
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 173
    .line 174
    #@ae
    .line 175
    :goto_2
    return-void

    #@af
    .line 176
    nop

    #@b0
    .line 177
    :pswitch_data_0
    .packed-switch 0x0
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
