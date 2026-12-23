# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 1 methods • 0 annotations • max 5 registers

.class public Lax/bo/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/ClipData;)Ljava/lang/String;
    .locals 4

    #@0
    .line 1
    if-nez p0, :cond_0

    .line 2
    #@2
    .line 3
    const-string p0, ""

    .line 4
    #@4
    .line 5
    return-object p0

    #@5
    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    #@7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    #@a
    .line 11
    const/4 v1, 0x0

    #@b
    .line 12
    :goto_0
    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    .line 13
    .line 14
    #@e
    .line 15
    move-result v2

    #@f
    .line 16
    if-ge v1, v2, :cond_5

    .line 17
    #@11
    .line 18
    if-lez v1, :cond_1

    .line 19
    #@13
    .line 20
    const/16 v2, 0xa

    .line 21
    #@15
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    #@18
    .line 25
    :cond_1
    invoke-virtual {p0, v1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v2

    #@1c
    .line 29
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v3

    #@20
    .line 33
    if-eqz v3, :cond_2

    .line 34
    #@22
    .line 35
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v2

    #@26
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    #@29
    .line 42
    goto :goto_1

    #@2a
    .line 43
    :cond_2
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v3

    #@2e
    .line 47
    if-eqz v3, :cond_3

    .line 48
    #@30
    .line 49
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v2

    #@34
    .line 53
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v2

    #@38
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    #@3b
    .line 60
    goto :goto_1

    #@3c
    .line 61
    :cond_3
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getIntent()Landroid/content/Intent;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v3

    #@40
    .line 65
    if-eqz v3, :cond_4

    .line 66
    #@42
    .line 67
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getIntent()Landroid/content/Intent;

    .line 68
    .line 69
    #@45
    .line 70
    move-result-object v2

    #@46
    .line 71
    const/4 v3, 0x1

    #@47
    .line 72
    invoke-virtual {v2, v3}, Landroid/content/Intent;->toUri(I)Ljava/lang/String;

    .line 73
    .line 74
    #@4a
    .line 75
    move-result-object v2

    #@4b
    .line 76
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    #@4e
    .line 79
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 80
    #@50
    .line 81
    goto :goto_0

    #@51
    .line 82
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    #@54
    .line 85
    move-result-object p0

    #@55
    .line 86
    return-object p0
.end method
