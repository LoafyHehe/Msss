# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 8 registers

.class public final Lax/bd/w0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/w0;->a:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method

.method public static b(Ljava/lang/String;)Lax/bd/w0;
    .locals 2

    #@0
    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-nez v0, :cond_1

    .line 6
    #@6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v0

    #@a
    .line 11
    const/4 v1, 0x1

    #@b
    .line 12
    if-le v0, v1, :cond_0

    .line 13
    #@d
    .line 14
    goto :goto_0

    #@e
    .line 15
    :cond_0
    const/4 v0, 0x0

    #@f
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    #@12
    .line 19
    move-result p0

    #@13
    .line 20
    invoke-static {p0}, Lax/bd/l4;->e(C)Lax/bd/i4;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object p0

    #@17
    .line 24
    goto :goto_1

    #@18
    .line 25
    :cond_1
    :goto_0
    sget-object p0, Lax/bd/i4;->X:Lax/bd/i4;

    .line 26
    #@1a
    .line 27
    :goto_1
    new-instance v0, Lax/bd/w0;

    .line 28
    #@1c
    .line 29
    invoke-direct {v0, p0}, Lax/bd/w0;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    #@1f
    .line 32
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/w0;->a:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/sc/n;

    .line 4
    #@4
    .line 5
    iget-object v1, v0, Lax/sc/n;->a:Landroid/content/ContentResolver;

    .line 6
    #@6
    .line 7
    iget-object v2, v0, Lax/sc/n;->b:Landroid/net/Uri;

    .line 8
    #@8
    .line 9
    sget-object v3, Lax/sc/n;->h:[Ljava/lang/String;

    .line 10
    #@a
    .line 11
    const/4 v5, 0x0

    #@b
    .line 12
    const/4 v6, 0x0

    #@c
    .line 13
    const/4 v4, 0x0

    #@d
    .line 14
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    if-nez v1, :cond_0

    .line 19
    #@13
    .line 20
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 21
    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :cond_0
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v0

    #@1a
    .line 27
    if-nez v0, :cond_1

    .line 28
    #@1c
    .line 29
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    #@1e
    .line 31
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 32
    .line 33
    #@21
    .line 34
    return-object v0

    #@22
    .line 35
    :catchall_0
    move-exception v0

    #@23
    .line 36
    goto :goto_1

    #@24
    .line 37
    :cond_1
    const/16 v2, 0x100

    .line 38
    #@26
    .line 39
    if-gt v0, v2, :cond_2

    .line 40
    #@28
    .line 41
    :try_start_1
    new-instance v2, Lax/a0/a;

    .line 42
    #@2a
    .line 43
    invoke-direct {v2, v0}, Lax/a0/s;-><init>(I)V

    .line 44
    .line 45
    #@2d
    .line 46
    goto :goto_0

    #@2e
    .line 47
    :cond_2
    new-instance v2, Ljava/util/HashMap;

    .line 48
    #@30
    .line 49
    const/high16 v3, 0x3f800000    # 1.0f

    .line 50
    #@32
    .line 51
    invoke-direct {v2, v0, v3}, Ljava/util/HashMap;-><init>(IF)V

    .line 52
    .line 53
    #@35
    .line 54
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v0

    #@39
    .line 58
    if-eqz v0, :cond_3

    .line 59
    #@3b
    .line 60
    const/4 v0, 0x0

    #@3c
    .line 61
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    #@3f
    .line 64
    move-result-object v0

    #@40
    .line 65
    const/4 v3, 0x1

    #@41
    .line 66
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    #@44
    .line 69
    move-result-object v3

    #@45
    .line 70
    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    .line 72
    #@48
    .line 73
    goto :goto_0

    #@49
    .line 74
    :cond_3
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 75
    .line 76
    #@4c
    .line 77
    return-object v2

    #@4d
    .line 78
    :goto_1
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 79
    .line 80
    #@50
    .line 81
    throw v0
.end method
