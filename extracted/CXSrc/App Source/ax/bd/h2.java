# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 3 methods • 0 annotations • max 5 registers

.class public final Lax/bd/h2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public c:Z

.field public d:J

.field public final synthetic e:Lax/bd/k2;


# direct methods
.method public constructor <init>(Lax/bd/k2;Ljava/lang/String;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    iput-object p1, p0, Lax/bd/h2;->e:Lax/bd/k2;

    .line 8
    #@8
    .line 9
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 10
    .line 11
    #@b
    .line 12
    iput-object p2, p0, Lax/bd/h2;->a:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    long-to-int p1, p3

    #@e
    .line 15
    iput p1, p0, Lax/bd/h2;->b:I

    .line 16
    #@10
    .line 17
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 4

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/h2;->c:Z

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
    iput-boolean v0, p0, Lax/bd/h2;->c:Z

    .line 7
    #@7
    .line 8
    iget v0, p0, Lax/bd/h2;->b:I

    .line 9
    #@9
    .line 10
    int-to-long v0, v0

    #@a
    .line 11
    iget-object v2, p0, Lax/bd/h2;->e:Lax/bd/k2;

    .line 12
    #@c
    .line 13
    invoke-virtual {v2}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v2

    #@10
    .line 17
    iget-object v3, p0, Lax/bd/h2;->a:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-interface {v2, v3, v0, v1}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 20
    .line 21
    #@15
    .line 22
    move-result-wide v0

    #@16
    .line 23
    iput-wide v0, p0, Lax/bd/h2;->d:J

    .line 24
    #@18
    .line 25
    :cond_0
    iget-wide v0, p0, Lax/bd/h2;->d:J

    .line 26
    #@1a
    .line 27
    return-wide v0
.end method

.method public final b(J)V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/h2;->e:Lax/bd/k2;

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
    iget-object v1, p0, Lax/bd/h2;->a:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    invoke-interface {v0, v1, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    #@f
    .line 16
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 17
    .line 18
    #@12
    .line 19
    iput-wide p1, p0, Lax/bd/h2;->d:J

    .line 20
    #@14
    .line 21
    return-void
.end method
