# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 3 methods • 0 annotations • max 4 registers

.class public final Lax/bd/f2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public c:Z

.field public d:Z

.field public final synthetic e:Lax/bd/k2;


# direct methods
.method public constructor <init>(Lax/bd/k2;Ljava/lang/String;Z)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/f2;->e:Lax/bd/k2;

    .line 5
    #@5
    .line 6
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/f2;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    iput-boolean p3, p0, Lax/bd/f2;->b:Z

    .line 12
    #@c
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 3

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/f2;->c:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 v0, 0x1

    #@5
    .line 6
    iput-boolean v0, p0, Lax/bd/f2;->c:Z

    .line 7
    #@7
    .line 8
    iget-boolean v0, p0, Lax/bd/f2;->b:Z

    .line 9
    #@9
    .line 10
    iget-object v1, p0, Lax/bd/f2;->e:Lax/bd/k2;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    iget-object v2, p0, Lax/bd/f2;->a:Ljava/lang/String;

    .line 17
    #@11
    .line 18
    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    #@14
    .line 21
    move-result v0

    #@15
    .line 22
    iput-boolean v0, p0, Lax/bd/f2;->d:Z

    .line 23
    #@17
    .line 24
    :cond_0
    iget-boolean v0, p0, Lax/bd/f2;->d:Z

    .line 25
    #@19
    .line 26
    return v0
.end method

.method public final b(Z)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f2;->e:Lax/bd/k2;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v0

    #@a
    .line 11
    iget-object v1, p0, Lax/bd/f2;->a:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    #@f
    .line 16
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 17
    .line 18
    #@12
    .line 19
    iput-boolean p1, p0, Lax/bd/f2;->d:Z

    .line 20
    #@14
    .line 21
    return-void
.end method
