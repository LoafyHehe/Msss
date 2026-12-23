# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 14 registers

.class public final Lax/c1/f;
.super Landroid/view/inputmethod/InputConnectionWrapper;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lax/c1/d;


# direct methods
.method public constructor <init>(Landroid/view/inputmethod/InputConnection;Lax/c1/d;)V
    .locals 0

    #@0
    .line 1
    iput-object p2, p0, Lax/c1/f;->a:Lax/c1/d;

    .line 2
    #@2
    .line 3
    const/4 p2, 0x0

    #@3
    .line 4
    invoke-direct {p0, p1, p2}, Landroid/view/inputmethod/InputConnectionWrapper;-><init>(Landroid/view/inputmethod/InputConnection;Z)V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method


# virtual methods
.method public final performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 11

    #@0
    .line 1
    iget-object v0, p0, Lax/c1/f;->a:Lax/c1/d;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    if-nez p2, :cond_0

    .line 6
    #@6
    .line 7
    goto/16 :goto_8

    .line 8
    #@8
    .line 9
    :cond_0
    const-string v3, "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT"

    .line 10
    #@a
    .line 11
    invoke-static {v3, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v3

    #@e
    .line 15
    if-eqz v3, :cond_1

    .line 16
    #@10
    .line 17
    const/4 v3, 0x0

    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :cond_1
    const-string v3, "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT"

    .line 20
    #@14
    .line 21
    invoke-static {v3, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    #@17
    .line 24
    move-result v3

    #@18
    .line 25
    if-eqz v3, :cond_a

    .line 26
    #@1a
    .line 27
    const/4 v3, 0x1

    #@1b
    .line 28
    :goto_0
    const/4 v4, 0x0

    #@1c
    .line 29
    if-eqz v3, :cond_2

    .line 30
    #@1e
    .line 31
    :try_start_0
    const-string v5, "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER"

    .line 32
    #@20
    .line 33
    goto :goto_1

    #@21
    .line 34
    :catchall_0
    move-exception p1

    #@22
    .line 35
    move-object v5, v4

    #@23
    .line 36
    goto :goto_7

    #@24
    .line 37
    :cond_2
    const-string v5, "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER"

    .line 38
    #@26
    .line 39
    :goto_1
    invoke-virtual {p2, v5}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v5

    #@2a
    .line 43
    check-cast v5, Landroid/os/ResultReceiver;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    #@2c
    .line 45
    if-eqz v3, :cond_3

    .line 46
    #@2e
    .line 47
    :try_start_1
    const-string v6, "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI"

    .line 48
    #@30
    .line 49
    goto :goto_2

    #@31
    .line 50
    :catchall_1
    move-exception p1

    #@32
    .line 51
    goto :goto_7

    #@33
    .line 52
    :cond_3
    const-string v6, "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI"

    .line 53
    #@35
    .line 54
    :goto_2
    invoke-virtual {p2, v6}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object v6

    #@39
    .line 58
    check-cast v6, Landroid/net/Uri;

    .line 59
    #@3b
    .line 60
    if-eqz v3, :cond_4

    .line 61
    #@3d
    .line 62
    const-string v7, "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION"

    .line 63
    #@3f
    .line 64
    goto :goto_3

    #@40
    .line 65
    :cond_4
    const-string v7, "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION"

    .line 66
    #@42
    .line 67
    :goto_3
    invoke-virtual {p2, v7}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v7

    #@46
    .line 71
    check-cast v7, Landroid/content/ClipDescription;

    .line 72
    #@48
    .line 73
    if-eqz v3, :cond_5

    .line 74
    #@4a
    .line 75
    const-string v8, "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI"

    .line 76
    #@4c
    .line 77
    goto :goto_4

    #@4d
    .line 78
    :cond_5
    const-string v8, "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI"

    .line 79
    #@4f
    .line 80
    :goto_4
    invoke-virtual {p2, v8}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object v8

    #@53
    .line 84
    check-cast v8, Landroid/net/Uri;

    .line 85
    #@55
    .line 86
    if-eqz v3, :cond_6

    .line 87
    #@57
    .line 88
    const-string v9, "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS"

    .line 89
    #@59
    .line 90
    goto :goto_5

    #@5a
    .line 91
    :cond_6
    const-string v9, "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS"

    .line 92
    #@5c
    .line 93
    :goto_5
    invoke-virtual {p2, v9}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 94
    .line 95
    #@5f
    .line 96
    move-result v9

    #@60
    .line 97
    if-eqz v3, :cond_7

    .line 98
    #@62
    .line 99
    const-string v3, "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS"

    .line 100
    #@64
    .line 101
    goto :goto_6

    #@65
    .line 102
    :cond_7
    const-string v3, "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS"

    .line 103
    #@67
    .line 104
    :goto_6
    invoke-virtual {p2, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v3

    #@6b
    .line 108
    check-cast v3, Landroid/os/Bundle;

    .line 109
    #@6d
    .line 110
    if-eqz v6, :cond_8

    .line 111
    #@6f
    .line 112
    if-eqz v7, :cond_8

    .line 113
    #@71
    .line 114
    new-instance v10, Lax/c1/g;

    .line 115
    #@73
    .line 116
    invoke-direct {v10, v6, v7, v8}, Lax/c1/g;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    .line 117
    .line 118
    #@76
    .line 119
    invoke-virtual {v0, v10, v9, v3}, Lax/c1/d;->b(Lax/c1/g;ILandroid/os/Bundle;)Z

    .line 120
    .line 121
    #@79
    .line 122
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    #@7a
    .line 123
    :cond_8
    if-eqz v5, :cond_a

    .line 124
    #@7c
    .line 125
    invoke-virtual {v5, v2, v4}, Landroid/os/ResultReceiver;->send(ILandroid/os/Bundle;)V

    .line 126
    .line 127
    #@7f
    .line 128
    goto :goto_8

    #@80
    .line 129
    :goto_7
    if-eqz v5, :cond_9

    .line 130
    #@82
    .line 131
    invoke-virtual {v5, v2, v4}, Landroid/os/ResultReceiver;->send(ILandroid/os/Bundle;)V

    .line 132
    .line 133
    #@85
    .line 134
    :cond_9
    throw p1

    #@86
    .line 135
    :cond_a
    :goto_8
    if-eqz v2, :cond_b

    .line 136
    #@88
    .line 137
    return v1

    #@89
    .line 138
    :cond_b
    invoke-super {p0, p1, p2}, Landroid/view/inputmethod/InputConnectionWrapper;->performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 139
    .line 140
    #@8c
    .line 141
    move-result p1

    #@8d
    .line 142
    return p1
.end method
