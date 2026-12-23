# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 11 registers

.class public final synthetic Lax/c1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/y0/x;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c1/d;->a:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lax/y0/d1;)Lax/y0/d1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/d;->a:Ljava/lang/Object;

    #@2
    check-cast v0, Lax/y6/w1;

    #@4
    invoke-static {v0, p1, p2}, Lax/y6/w1;->a(Lax/y6/w1;Landroid/view/View;Lax/y0/d1;)Lax/y0/d1;

    #@7
    move-result-object p1

    #@8
    return-object p1
.end method

.method public b(Lax/c1/g;ILandroid/os/Bundle;)Z
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/d;->a:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/u/k;

    .line 4
    #@4
    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    #@6
    .line 7
    const/16 v2, 0x19

    .line 8
    #@8
    .line 9
    const/4 v3, 0x0

    #@9
    .line 10
    const/4 v4, 0x1

    #@a
    .line 11
    if-lt v1, v2, :cond_1

    .line 12
    #@c
    .line 13
    and-int/2addr p2, v4

    #@d
    .line 14
    if-eqz p2, :cond_1

    .line 15
    #@f
    .line 16
    :try_start_0
    iget-object p2, p1, Lax/c1/g;->a:Lax/c1/g$c;

    .line 17
    #@11
    .line 18
    invoke-interface {p2}, Lax/c1/g$c;->b()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    #@14
    .line 21
    iget-object p2, p1, Lax/c1/g;->a:Lax/c1/g$c;

    .line 22
    #@16
    .line 23
    invoke-interface {p2}, Lax/c1/g$c;->e()Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object p2

    #@1a
    .line 27
    check-cast p2, Landroid/os/Parcelable;

    .line 28
    #@1c
    .line 29
    if-nez p3, :cond_0

    .line 30
    #@1e
    .line 31
    new-instance p3, Landroid/os/Bundle;

    .line 32
    #@20
    .line 33
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 34
    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_0
    new-instance v2, Landroid/os/Bundle;

    .line 38
    #@26
    .line 39
    invoke-direct {v2, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 40
    .line 41
    #@29
    .line 42
    move-object p3, v2

    #@2a
    .line 43
    :goto_0
    const-string v2, "androidx.core.view.extra.INPUT_CONTENT_INFO"

    .line 44
    #@2c
    .line 45
    invoke-virtual {p3, v2, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 46
    .line 47
    #@2f
    .line 48
    goto :goto_1

    #@30
    .line 49
    :catch_0
    move-exception p1

    #@31
    .line 50
    const-string p2, "InputConnectionCompat"

    .line 51
    #@33
    .line 52
    const-string p3, "Can\'t insert content from IME; requestPermission() failed"

    .line 53
    #@35
    .line 54
    invoke-static {p2, p3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    #@38
    .line 57
    return v3

    #@39
    .line 58
    :cond_1
    :goto_1
    new-instance p2, Landroid/content/ClipData;

    .line 59
    #@3b
    .line 60
    iget-object p1, p1, Lax/c1/g;->a:Lax/c1/g$c;

    .line 61
    #@3d
    .line 62
    invoke-interface {p1}, Lax/c1/g$c;->c()Landroid/content/ClipDescription;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object v2

    #@41
    .line 66
    new-instance v5, Landroid/content/ClipData$Item;

    .line 67
    #@43
    .line 68
    invoke-interface {p1}, Lax/c1/g$c;->a()Landroid/net/Uri;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v6

    #@47
    .line 72
    invoke-direct {v5, v6}, Landroid/content/ClipData$Item;-><init>(Landroid/net/Uri;)V

    .line 73
    .line 74
    #@4a
    .line 75
    invoke-direct {p2, v2, v5}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 76
    .line 77
    #@4d
    .line 78
    const/16 v2, 0x1f

    .line 79
    #@4f
    .line 80
    const/4 v5, 0x2

    #@50
    .line 81
    if-lt v1, v2, :cond_2

    .line 82
    #@52
    .line 83
    new-instance v1, Lax/y0/d$a;

    .line 84
    #@54
    .line 85
    invoke-direct {v1, p2, v5}, Lax/y0/d$a;-><init>(Landroid/content/ClipData;I)V

    .line 86
    .line 87
    #@57
    .line 88
    goto :goto_2

    #@58
    .line 89
    :cond_2
    new-instance v1, Lax/y0/d$c;

    .line 90
    #@5a
    .line 91
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 92
    .line 93
    #@5d
    .line 94
    iput-object p2, v1, Lax/y0/d$c;->a:Landroid/content/ClipData;

    .line 95
    #@5f
    .line 96
    iput-byte v5, v1, Lax/y0/d$c;->b:B

    .line 97
    #@61
    .line 98
    :goto_2
    invoke-interface {p1}, Lax/c1/g$c;->d()Landroid/net/Uri;

    .line 99
    .line 100
    #@64
    .line 101
    move-result-object p1

    #@65
    .line 102
    invoke-interface {v1, p1}, Lax/y0/d$b;->a(Landroid/net/Uri;)V

    .line 103
    .line 104
    #@68
    .line 105
    invoke-interface {v1, p3}, Lax/y0/d$b;->setExtras(Landroid/os/Bundle;)V

    .line 106
    .line 107
    #@6b
    .line 108
    invoke-interface {v1}, Lax/y0/d$b;->build()Lax/y0/d;

    .line 109
    .line 110
    #@6e
    .line 111
    move-result-object p1

    #@6f
    .line 112
    invoke-static {v0, p1}, Lax/y0/l0;->o(Landroid/view/View;Lax/y0/d;)Lax/y0/d;

    .line 113
    .line 114
    #@72
    .line 115
    move-result-object p1

    #@73
    .line 116
    if-nez p1, :cond_3

    .line 117
    #@75
    .line 118
    return v4

    #@76
    .line 119
    :cond_3
    return v3
.end method
