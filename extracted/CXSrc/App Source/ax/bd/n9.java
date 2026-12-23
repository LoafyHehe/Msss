# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/n9;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final a:Lax/bd/d3;


# direct methods
.method public constructor <init>(Lax/bd/d3;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/n9;->a:Lax/bd/d3;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/n9;->a:Lax/bd/d3;

    .line 2
    #@2
    .line 3
    if-nez p2, :cond_0

    .line 4
    #@4
    .line 5
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 11
    #@b
    .line 12
    const-string p2, "App receiver called with null intent"

    .line 13
    #@d
    .line 14
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    #@10
    .line 17
    return-void

    #@11
    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object p2

    #@15
    .line 22
    if-nez p2, :cond_1

    .line 23
    #@17
    .line 24
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 25
    #@19
    .line 26
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 30
    #@1e
    .line 31
    const-string p2, "App receiver called with null action"

    .line 32
    #@20
    .line 33
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 34
    .line 35
    #@23
    .line 36
    return-void

    #@24
    .line 37
    :cond_1
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    #@27
    .line 40
    move-result v0

    #@28
    .line 41
    const v1, -0x72ee9a21

    .line 42
    .line 43
    #@2b
    .line 44
    const/4 v2, 0x1

    #@2c
    .line 45
    if-eq v0, v1, :cond_3

    .line 46
    #@2e
    .line 47
    const v1, 0x4c497878    # 5.2814304E7f

    .line 48
    .line 49
    #@31
    .line 50
    if-eq v0, v1, :cond_2

    .line 51
    #@33
    .line 52
    goto :goto_0

    #@34
    .line 53
    :cond_2
    const-string v0, "com.google.android.gms.measurement.BATCHES_AVAILABLE"

    .line 54
    #@36
    .line 55
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    #@39
    .line 58
    move-result p2

    #@3a
    .line 59
    if-eqz p2, :cond_5

    .line 60
    #@3c
    .line 61
    iget-object p2, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 62
    #@3e
    .line 63
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 64
    .line 65
    #@41
    .line 66
    iget-object p2, p2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 67
    #@43
    .line 68
    const-string v0, "[sgtm] App Receiver notified batches are available"

    .line 69
    #@45
    .line 70
    invoke-virtual {p2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 71
    .line 72
    #@48
    .line 73
    iget-object p1, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 74
    #@4a
    .line 75
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 76
    .line 77
    #@4d
    .line 78
    new-instance p2, Lax/bd/f7;

    .line 79
    #@4f
    .line 80
    invoke-direct {p2, p0, v2}, Lax/bd/f7;-><init>(Ljava/lang/Object;B)V

    .line 81
    .line 82
    #@52
    .line 83
    invoke-virtual {p1, p2}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 84
    .line 85
    #@55
    .line 86
    return-void

    #@56
    .line 87
    :cond_3
    const-string v0, "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"

    .line 88
    #@58
    .line 89
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    #@5b
    .line 92
    move-result p2

    #@5c
    .line 93
    if-eqz p2, :cond_5

    .line 94
    #@5e
    .line 95
    invoke-static {}, Lax/xc/fd;->a()V

    .line 96
    .line 97
    #@61
    .line 98
    iget-object p2, p1, Lax/bd/d3;->Z:Lax/bd/l;

    .line 99
    #@63
    .line 100
    const/4 v0, 0x0

    #@64
    .line 101
    sget-object v1, Lax/bd/a1;->R0:Lax/bd/z0;

    .line 102
    #@66
    .line 103
    invoke-virtual {p2, v0, v1}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 104
    .line 105
    #@69
    .line 106
    move-result p2

    #@6a
    .line 107
    if-nez p2, :cond_4

    .line 108
    #@6c
    .line 109
    return-void

    #@6d
    .line 110
    :cond_4
    iget-object p2, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 111
    #@6f
    .line 112
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 113
    .line 114
    #@72
    .line 115
    iget-object p2, p2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 116
    #@74
    .line 117
    const-string v0, "App receiver notified triggers are available"

    .line 118
    #@76
    .line 119
    invoke-virtual {p2, v0}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 120
    .line 121
    #@79
    .line 122
    iget-object p2, p1, Lax/bd/d3;->p0:Lax/bd/z2;

    .line 123
    #@7b
    .line 124
    invoke-static {p2}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 125
    .line 126
    #@7e
    .line 127
    new-instance v0, Lax/bd/g7;

    .line 128
    #@80
    .line 129
    invoke-direct {v0, p1, v2}, Lax/bd/g7;-><init>(Ljava/lang/Object;B)V

    .line 130
    .line 131
    #@83
    .line 132
    invoke-virtual {p2, v0}, Lax/bd/z2;->r(Ljava/lang/Runnable;)V

    .line 133
    .line 134
    #@86
    .line 135
    return-void

    #@87
    .line 136
    :cond_5
    :goto_0
    iget-object p1, p1, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 137
    #@89
    .line 138
    invoke-static {p1}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 139
    .line 140
    #@8c
    .line 141
    iget-object p1, p1, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 142
    #@8e
    .line 143
    const-string p2, "App receiver called with unknown action"

    .line 144
    #@90
    .line 145
    invoke-virtual {p1, p2}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 146
    .line 147
    #@93
    .line 148
    return-void
.end method
