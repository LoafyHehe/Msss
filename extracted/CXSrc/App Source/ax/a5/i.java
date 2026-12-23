# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 15 methods • 0 annotations • max 6 registers

.class public final synthetic Lax/a5/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/j2/i;
.implements Lax/ls/g;


# direct methods
.method public static a(IIII)I
    .locals 0

    #@0
    .line 1
    invoke-static {p0}, Lax/xc/n8;->f(I)I

    .line 2
    .line 3
    #@3
    .line 4
    move-result p0

    #@4
    .line 5
    add-int/2addr p0, p1

    #@5
    .line 6
    add-int/2addr p0, p2

    #@6
    .line 7
    add-int/2addr p0, p3

    #@7
    .line 8
    return p0
.end method

.method public static bridge synthetic b(Landroid/content/res/Configuration;)I
    .locals 0

    #@0
    .line 1
    iget p0, p0, Landroid/content/res/Configuration;->colorMode:I

    #@2
    return p0
.end method

.method public static bridge synthetic c(Landroid/graphics/Insets;)I
    .locals 0

    #@0
    .line 1
    iget p0, p0, Landroid/graphics/Insets;->bottom:I

    #@2
    return p0
.end method

.method public static d(Ljava/lang/String;ILandroid/content/SharedPreferences;I)I
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    invoke-interface {p2, p0, p3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result p0

    #@10
    .line 17
    return p0
.end method

.method public static bridge synthetic e()Landroid/media/metrics/LogSessionId;
    .locals 1

    #@0
    .line 1
    sget-object v0, Landroid/media/metrics/LogSessionId;->LOG_SESSION_ID_NONE:Landroid/media/metrics/LogSessionId;

    #@2
    return-object v0
.end method

.method public static bridge synthetic f(Landroid/system/StructStat;)Landroid/system/StructTimespec;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Landroid/system/StructStat;->st_mtim:Landroid/system/StructTimespec;

    #@2
    return-object p0
.end method

.method public static g(Ljava/lang/String;)Lax/jm/b;
    .locals 1

    #@0
    .line 1
    invoke-static {}, Lax/jm/c;->h()Lax/jm/b;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    invoke-virtual {v0}, Lax/jm/b;->f()Lax/jm/b;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    invoke-virtual {v0, p0}, Lax/jm/b;->d(Ljava/lang/String;)Lax/jm/b;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p0

    #@c
    .line 13
    invoke-virtual {p0}, Lax/jm/b;->j()Lax/jm/b;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object p0

    #@10
    .line 17
    return-object p0
.end method

.method public static h(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    #@8
    .line 9
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    #@b
    .line 12
    return-object v0
.end method

.method public static synthetic i(Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    #@2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@5
    move-result-object p0

    #@6
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@9
    throw v0
.end method

.method public static synthetic j(Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/k9/j;

    #@2
    invoke-direct {v0, p0}, Lax/k9/j;-><init>(Ljava/lang/String;)V

    #@5
    throw v0
.end method

.method public static synthetic k(Ljava/lang/String;IILjava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    #@e
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@11
    move-result-object p0

    #@12
    new-instance p1, Ljava/lang/IllegalStateException;

    #@14
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@17
    throw p1
.end method

.method public static synthetic l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    #@2
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    #@5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@8
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@b
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@e
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@14
    move-result-object p0

    #@15
    new-instance p1, Ljava/lang/IllegalStateException;

    #@17
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@1a
    move-result-object p0

    #@1b
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    #@1e
    throw p1
.end method

.method public static synthetic m(Ljava/lang/StringBuilder;Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    #@3
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@6
    move-result-object p0

    #@7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    #@9
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    #@c
    throw p1
.end method

.method public static synthetic n(Ljava/lang/Throwable;)V
    .locals 3

    #@0
    .line 1
    new-instance v0, Lcom/jcraft/jsch/SftpException;

    #@2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    #@5
    move-result-object v1

    #@6
    const/4 v2, 0x4

    #@7
    invoke-direct {v0, v2, v1, p0}, Lcom/jcraft/jsch/SftpException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    #@a
    throw v0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 1
    return-void
.end method
