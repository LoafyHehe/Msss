# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 10 methods • 0 annotations • max 7 registers

.class public final Lax/bd/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/eg/a;
.implements Lax/f6/r;
.implements Lax/wc/q0;


# instance fields
.field public final X:Ljava/lang/Object;

.field public final synthetic q:B


# direct methods
.method public constructor <init>(B)V
    .locals 1

    #@0
    .line 1
    iput-byte p1, p0, Lax/bd/n;->q:B

    .line 2
    #@2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    new-instance p1, Ljava/util/EnumMap;

    .line 10
    #@a
    .line 11
    const-class v0, Lax/bd/k4;

    .line 12
    #@c
    .line 13
    invoke-direct {p1, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object p1, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 17
    #@11
    .line 18
    return-void

    #@12
    .line 19
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    #@15
    .line 22
    new-instance p1, Lax/ec/n;

    .line 23
    #@17
    .line 24
    invoke-direct {p1}, Lax/ec/n;-><init>()V

    .line 25
    .line 26
    #@1a
    .line 27
    iput-object p1, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 28
    #@1c
    .line 29
    return-void

    #@1d
    .line 30
    nop

    #@1e
    .line 31
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase_Impl;)V
    .locals 1

    #@0
    const/4 v0, 0x2

    #@1
    iput-byte v0, p0, Lax/bd/n;->q:B

    #@3
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    .line 35
    iput-object p1, p0, Lax/bd/n;->X:Ljava/lang/Object;

    #@8
    .line 36
    new-instance v0, Lax/f6/s;

    #@a
    .line 37
    invoke-direct {v0, p1}, Lax/e5/m;-><init>(Lax/e5/i;)V

    #@d
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;B)V
    .locals 0

    #@0
    .line 31
    iput-byte p2, p0, Lax/bd/n;->q:B

    #@2
    iput-object p1, p0, Lax/bd/n;->X:Ljava/lang/Object;

    #@4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@7
    return-void
.end method

.method public constructor <init>(Ljava/util/EnumMap;)V
    .locals 2

    #@0
    const/4 v0, 0x0

    #@1
    iput-byte v0, p0, Lax/bd/n;->q:B

    #@3
    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@6
    new-instance v0, Ljava/util/EnumMap;

    #@8
    const-class v1, Lax/bd/k4;

    #@a
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    #@d
    iput-object v0, p0, Lax/bd/n;->X:Ljava/lang/Object;

    #@f
    .line 33
    invoke-virtual {v0, p1}, Ljava/util/EnumMap;->putAll(Ljava/util/Map;)V

    #@12
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/c9;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/c9;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Landroid/app/Application;

    .line 8
    #@8
    .line 9
    new-instance v1, Lax/wc/f;

    .line 10
    #@a
    .line 11
    invoke-direct {v1, v0}, Lax/wc/f;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-object v1
.end method

.method public b(Landroid/os/Bundle;)V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/xf/a;

    .line 4
    #@4
    .line 5
    const-string v1, "clx"

    .line 6
    #@6
    .line 7
    const-string v2, "_ae"

    .line 8
    #@8
    .line 9
    invoke-interface {v0, v1, v2, p1}, Lax/xf/a;->e(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 10
    .line 11
    #@b
    .line 12
    return-void
.end method

.method public c(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    .line 4
    #@4
    .line 5
    const/4 v1, 0x1

    #@5
    .line 6
    const-string v2, "SELECT name FROM workname WHERE work_spec_id=?"

    .line 7
    #@7
    .line 8
    invoke-static {v1, v2}, Lax/e5/k;->c(ILjava/lang/String;)Lax/e5/k;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v2

    #@b
    .line 12
    if-nez p1, :cond_0

    .line 13
    #@d
    .line 14
    invoke-virtual {v2, v1}, Lax/e5/k;->j0(I)V

    .line 15
    .line 16
    #@10
    .line 17
    goto :goto_0

    #@11
    .line 18
    :cond_0
    invoke-virtual {v2, v1, p1}, Lax/e5/k;->u(ILjava/lang/String;)V

    .line 19
    .line 20
    #@14
    .line 21
    :goto_0
    invoke-virtual {v0}, Lax/e5/i;->b()V

    .line 22
    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v2}, Lax/e5/i;->k(Lax/i5/e;)Landroid/database/Cursor;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object p1

    #@1b
    .line 28
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    #@1d
    .line 30
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v1

    #@21
    .line 34
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    #@24
    .line 37
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    #@27
    .line 40
    move-result v1

    #@28
    .line 41
    if-eqz v1, :cond_2

    .line 42
    #@2a
    .line 43
    const/4 v1, 0x0

    #@2b
    .line 44
    invoke-interface {p1, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v3

    #@2f
    .line 48
    if-eqz v3, :cond_1

    .line 49
    #@31
    .line 50
    const/4 v1, 0x0

    #@32
    .line 51
    goto :goto_2

    #@33
    .line 52
    :cond_1
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v1

    #@37
    .line 56
    :goto_2
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    #@3a
    .line 59
    goto :goto_1

    #@3b
    .line 60
    :catchall_0
    move-exception v0

    #@3c
    .line 61
    goto :goto_3

    #@3d
    .line 62
    :cond_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 63
    .line 64
    #@40
    .line 65
    invoke-virtual {v2}, Lax/e5/k;->d()V

    .line 66
    .line 67
    #@43
    .line 68
    return-object v0

    #@44
    .line 69
    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 70
    .line 71
    #@47
    .line 72
    invoke-virtual {v2}, Lax/e5/k;->d()V

    .line 73
    .line 74
    #@4a
    .line 75
    throw v0
.end method

.method public d(Lax/bd/k4;I)V
    .locals 1

    #@0
    .line 1
    const/16 v0, -0x1e

    .line 2
    #@2
    .line 3
    if-eq p2, v0, :cond_3

    .line 4
    #@4
    .line 5
    const/16 v0, -0x14

    .line 6
    #@6
    .line 7
    if-eq p2, v0, :cond_2

    .line 8
    #@8
    .line 9
    const/16 v0, -0xa

    .line 10
    #@a
    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    #@c
    .line 13
    if-eqz p2, :cond_2

    .line 14
    #@e
    .line 15
    const/16 v0, 0x1e

    .line 16
    #@10
    .line 17
    if-eq p2, v0, :cond_0

    .line 18
    #@12
    .line 19
    sget-object p2, Lax/bd/m;->X:Lax/bd/m;

    .line 20
    #@14
    .line 21
    goto :goto_0

    #@15
    .line 22
    :cond_0
    sget-object p2, Lax/bd/m;->o0:Lax/bd/m;

    .line 23
    #@17
    .line 24
    goto :goto_0

    #@18
    .line 25
    :cond_1
    sget-object p2, Lax/bd/m;->n0:Lax/bd/m;

    .line 26
    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_2
    sget-object p2, Lax/bd/m;->p0:Lax/bd/m;

    .line 29
    #@1d
    .line 30
    goto :goto_0

    #@1e
    .line 31
    :cond_3
    sget-object p2, Lax/bd/m;->q0:Lax/bd/m;

    .line 32
    #@20
    .line 33
    :goto_0
    iget-object v0, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 34
    #@22
    .line 35
    check-cast v0, Ljava/util/EnumMap;

    .line 36
    #@24
    .line 37
    invoke-virtual {v0, p1, p2}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method

.method public e(Lax/bd/k4;Lax/bd/m;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Ljava/util/EnumMap;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, p1, p2}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    iget-byte v0, p0, Lax/bd/n;->q:B

    .line 2
    #@2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    #@5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v0

    #@9
    .line 10
    return-object v0

    #@a
    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    #@c
    .line 13
    const-string v1, "1"

    .line 14
    #@e
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    #@11
    .line 18
    invoke-static {}, Lax/bd/k4;->values()[Lax/bd/k4;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v1

    #@15
    .line 22
    array-length v2, v1

    #@16
    .line 23
    const/4 v3, 0x0

    #@17
    .line 24
    :goto_0
    if-ge v3, v2, :cond_1

    .line 25
    #@19
    .line 26
    aget-object v4, v1, v3

    .line 27
    #@1b
    .line 28
    iget-object v5, p0, Lax/bd/n;->X:Ljava/lang/Object;

    .line 29
    #@1d
    .line 30
    check-cast v5, Ljava/util/EnumMap;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v5, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    #@22
    .line 35
    move-result-object v4

    #@23
    .line 36
    check-cast v4, Lax/bd/m;

    .line 37
    #@25
    .line 38
    if-nez v4, :cond_0

    .line 39
    #@27
    .line 40
    sget-object v4, Lax/bd/m;->X:Lax/bd/m;

    .line 41
    #@29
    .line 42
    :cond_0
    iget-char v4, v4, Lax/bd/m;->q:C

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    #@2e
    .line 47
    add-int/lit8 v3, v3, 0x1

    .line 48
    #@30
    .line 49
    goto :goto_0

    #@31
    .line 50
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    #@34
    .line 53
    move-result-object v0

    #@35
    .line 54
    return-object v0

    #@36
    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
