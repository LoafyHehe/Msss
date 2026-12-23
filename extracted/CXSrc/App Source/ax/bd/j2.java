# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 4 registers

.class public final Lax/bd/j2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Z

.field public c:Ljava/lang/String;

.field public final synthetic d:Lax/bd/k2;


# direct methods
.method public constructor <init>(Lax/bd/k2;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/j2;->d:Lax/bd/k2;

    .line 5
    #@5
    .line 6
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p2, p0, Lax/bd/j2;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/j2;->b:Z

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
    iput-boolean v0, p0, Lax/bd/j2;->b:Z

    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/bd/j2;->d:Lax/bd/k2;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    const/4 v1, 0x0

    #@e
    .line 15
    iget-object v2, p0, Lax/bd/j2;->a:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v0

    #@14
    .line 21
    iput-object v0, p0, Lax/bd/j2;->c:Ljava/lang/String;

    .line 22
    #@16
    .line 23
    :cond_0
    iget-object v0, p0, Lax/bd/j2;->c:Ljava/lang/String;

    .line 24
    #@18
    .line 25
    return-object v0
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/j2;->d:Lax/bd/k2;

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
    iget-object v1, p0, Lax/bd/j2;->a:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    #@f
    .line 16
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 17
    .line 18
    #@12
    .line 19
    iput-object p1, p0, Lax/bd/j2;->c:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    return-void
.end method
