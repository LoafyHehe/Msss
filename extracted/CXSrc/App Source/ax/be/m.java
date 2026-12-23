# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 15 registers

.class public final synthetic Lax/be/m;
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
    iput-byte p2, p0, Lax/be/m;->q:B

    #@2
    iput-object p1, p0, Lax/be/m;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    #@0
    .line 1
    iget-byte v0, p0, Lax/be/m;->q:B

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    iget-object v3, p0, Lax/be/m;->X:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    #@9
    .line 10
    check-cast v3, Lcom/jcraft/jsch/Channel;

    .line 11
    #@b
    .line 12
    invoke-virtual {v3}, Lcom/jcraft/jsch/Channel;->t()V

    .line 13
    .line 14
    #@e
    .line 15
    return-void

    #@f
    .line 16
    :pswitch_0
    check-cast v3, Landroidx/media3/ui/b;

    .line 17
    #@11
    .line 18
    invoke-static {v3}, Landroidx/media3/ui/b;->d(Landroidx/media3/ui/b;)V

    .line 19
    .line 20
    #@14
    .line 21
    return-void

    #@15
    .line 22
    :pswitch_1
    check-cast v3, Lax/u/b1;

    .line 23
    #@17
    .line 24
    invoke-virtual {v3, v2}, Lax/u/b1;->c(Z)V

    .line 25
    .line 26
    #@1a
    .line 27
    return-void

    #@1b
    .line 28
    :pswitch_2
    check-cast v3, Lax/q1/a;

    .line 29
    #@1d
    .line 30
    iget-object v0, v3, Lax/q1/a;->c:Lax/q1/a$a;

    .line 31
    #@1f
    .line 32
    iget-object v0, v0, Lax/q1/a$a;->a:Lax/q1/a;

    .line 33
    #@21
    .line 34
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 35
    .line 36
    #@24
    .line 37
    move-result-wide v3

    #@25
    .line 38
    iget-object v5, v0, Lax/q1/a;->b:Ljava/util/ArrayList;

    .line 39
    #@27
    .line 40
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-wide v6

    #@2b
    .line 44
    const/4 v8, 0x0

    #@2c
    .line 45
    :goto_0
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v9

    #@30
    .line 49
    if-ge v8, v9, :cond_3

    .line 50
    #@32
    .line 51
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v9

    #@36
    .line 55
    check-cast v9, Lax/q1/a$b;

    .line 56
    #@38
    .line 57
    if-nez v9, :cond_0

    .line 58
    #@3a
    .line 59
    goto :goto_2

    #@3b
    .line 60
    :cond_0
    iget-object v10, v0, Lax/q1/a;->a:Lax/a0/s;

    .line 61
    #@3d
    .line 62
    invoke-virtual {v10, v9}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v11

    #@41
    .line 66
    check-cast v11, Ljava/lang/Long;

    .line 67
    #@43
    .line 68
    if-nez v11, :cond_1

    .line 69
    #@45
    .line 70
    goto :goto_1

    #@46
    .line 71
    :cond_1
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 72
    .line 73
    #@49
    .line 74
    move-result-wide v11

    #@4a
    .line 75
    cmp-long v13, v11, v6

    .line 76
    #@4c
    .line 77
    if-gez v13, :cond_2

    .line 78
    #@4e
    .line 79
    invoke-virtual {v10, v9}, Lax/a0/s;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    #@51
    .line 82
    :goto_1
    invoke-interface {v9, v3, v4}, Lax/q1/a$b;->a(J)Z

    .line 83
    .line 84
    #@54
    .line 85
    :cond_2
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 86
    #@56
    .line 87
    goto :goto_0

    #@57
    .line 88
    :cond_3
    iget-boolean v3, v0, Lax/q1/a;->f:Z

    .line 89
    #@59
    .line 90
    if-eqz v3, :cond_7

    .line 91
    #@5b
    .line 92
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    #@5e
    .line 95
    move-result v3

    #@5f
    .line 96
    sub-int/2addr v3, v1

    #@60
    .line 97
    :goto_3
    if-ltz v3, :cond_5

    .line 98
    #@62
    .line 99
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    #@65
    .line 102
    move-result-object v1

    #@66
    .line 103
    if-nez v1, :cond_4

    .line 104
    #@68
    .line 105
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 106
    .line 107
    #@6b
    .line 108
    :cond_4
    add-int/lit8 v3, v3, -0x1

    .line 109
    #@6d
    .line 110
    goto :goto_3

    #@6e
    .line 111
    :cond_5
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 112
    .line 113
    #@71
    .line 114
    move-result v1

    #@72
    .line 115
    if-nez v1, :cond_6

    .line 116
    #@74
    .line 117
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 118
    #@76
    .line 119
    const/16 v3, 0x21

    .line 120
    #@78
    .line 121
    if-lt v1, v3, :cond_6

    .line 122
    #@7a
    .line 123
    iget-object v1, v0, Lax/q1/a;->h:Lax/q1/a$c;

    .line 124
    #@7c
    .line 125
    invoke-virtual {v1}, Lax/q1/a$c;->a()Z

    .line 126
    .line 127
    #@7f
    .line 128
    :cond_6
    iput-boolean v2, v0, Lax/q1/a;->f:Z

    .line 129
    #@81
    .line 130
    :cond_7
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 131
    .line 132
    #@84
    .line 133
    move-result v1

    #@85
    .line 134
    if-lez v1, :cond_8

    .line 135
    #@87
    .line 136
    iget-object v1, v0, Lax/q1/a;->e:Lax/q1/a$d;

    .line 137
    #@89
    .line 138
    iget-object v0, v0, Lax/q1/a;->d:Lax/be/m;

    .line 139
    #@8b
    .line 140
    iget-object v1, v1, Lax/q1/a$d;->a:Landroid/view/Choreographer;

    .line 141
    #@8d
    .line 142
    new-instance v2, Lax/q1/c;

    .line 143
    #@8f
    .line 144
    invoke-direct {v2, v0}, Lax/q1/c;-><init>(Lax/be/m;)V

    .line 145
    .line 146
    #@92
    .line 147
    invoke-virtual {v1, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 148
    .line 149
    #@95
    .line 150
    :cond_8
    return-void

    #@96
    .line 151
    :pswitch_3
    check-cast v3, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 152
    #@98
    .line 153
    invoke-virtual {v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->c1()V

    .line 154
    .line 155
    #@9b
    .line 156
    return-void

    #@9c
    .line 157
    :pswitch_4
    check-cast v3, Lax/i/k;

    .line 158
    #@9e
    .line 159
    invoke-static {v3}, Lax/i/k;->a(Lax/i/k;)V

    .line 160
    .line 161
    #@a1
    .line 162
    return-void

    #@a2
    .line 163
    :pswitch_5
    check-cast v3, Landroid/view/View;

    .line 164
    #@a4
    .line 165
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 166
    .line 167
    #@a7
    .line 168
    move-result-object v0

    #@a8
    .line 169
    const-class v2, Landroid/view/inputmethod/InputMethodManager;

    .line 170
    #@aa
    .line 171
    invoke-static {v0, v2}, Lax/n0/b;->d(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 172
    .line 173
    #@ad
    .line 174
    move-result-object v0

    #@ae
    .line 175
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 176
    #@b0
    .line 177
    invoke-virtual {v0, v3, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 178
    .line 179
    #@b3
    .line 180
    return-void

    #@b4
    .line 181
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
